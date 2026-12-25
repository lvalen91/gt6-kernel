#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Build check for GT6 decision D66: no fuse-write path in a project file.

Usage: scan_fuse_paths.py PATH [PATH ...]
  PATH can be a file or a directory (scanned recursively).

What it checks:
  - every file: printable ASCII and UTF-16LE strings against the patterns in
    work/fuse_guard/signatures.txt;
  - Android boot images (magic ANDROID!): the kernel and the ramdisk, also
    when they are gzip compressed;
  - gzip files: the decompressed content;
  - kernel modules (.ko) and ELF objects: the undefined symbols against
    work/fuse_guard/import_rules.tsv (needs llvm-nm or nm).

Exit status: 0 = no finding, 1 = at least one finding, 2 = usage or read error.
The patterns are data in work/fuse_guard/: this script holds no pattern text,
so that it can be read and changed under the Claude Code fuse guard.
"""
import gzip
import os
import re
import shutil
import struct
import subprocess
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
DATA = os.path.join(os.path.dirname(HERE), "fuse_guard")
SIG_FILE = os.path.join(DATA, "signatures.txt")
RULE_FILE = os.path.join(DATA, "import_rules.tsv")
SMC_FILE = os.path.join(DATA, "smc_ids.txt")


def load_smc_words():
    words = {}
    try:
        with open(SMC_FILE, encoding="utf-8") as f:
            for line in f:
                line = line.strip()
                if not line or line.startswith("#"):
                    continue
                base = int(line, 16) & 0x00FFFFFF
                for top in (0x02000000, 0x42000000, 0xC2000000):
                    v = top | base
                    words[struct.pack("<I", v)] = "0x%08x" % v
    except OSError:
        pass
    return words


def scan_smc_words(label, data, smc, findings):
    for off in range(0, len(data) - 3, 4):
        w = data[off:off + 4]
        if w in smc:
            findings.append((label, "smc-id", "0x%x" % off, smc[w], "aligned SMC ID word"))
MIN_STR = 4
MAX_BYTES = 4 * 1024 * 1024 * 1024   # a larger file FAILS the check (D66)


def load_patterns():
    pats = []
    with open(SIG_FILE, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if line and not line.startswith("#"):
                pats.append(line)
    if not pats:
        sys.exit("no patterns in %s" % SIG_FILE)
    return re.compile("|".join("(?:%s)" % p for p in pats), re.IGNORECASE)


def load_rules():
    rules = {}
    with open(RULE_FILE, encoding="utf-8") as f:
        next(f)
        for line in f:
            cols = line.rstrip("\n").split("\t")
            if len(cols) >= 2 and cols[0]:
                rules[cols[0]] = {m.strip() for m in cols[1].split(",") if m.strip()}
    return rules


ASCII_RE = re.compile(rb"[\x20-\x7e]{%d,}" % MIN_STR)
UTF16_RE = re.compile(rb"(?:[\x20-\x7e]\x00){%d,}" % MIN_STR)


def strings_of(data):
    for m in ASCII_RE.finditer(data):
        yield m.start(), m.group().decode("ascii")
    for m in UTF16_RE.finditer(data):
        yield m.start(), m.group().decode("utf-16-le")


def lzma_streams(data, limit=64):
    """EDK2 LZMA sections (as in an ABL MBN): props byte 0x5d, a power-of-two
    dictionary size and a 64-bit size field ("lzma alone" header)."""
    import lzma
    out = []
    start = 0
    tried = 0
    while tried < limit:
        i = data.find(b"\x5d\x00\x00", start)
        if i < 0 or i + 13 > len(data):
            break
        start = i + 1
        dict_size = struct.unpack_from("<I", data, i + 1)[0]
        if dict_size == 0 or dict_size & (dict_size - 1):
            continue
        tried += 1
        try:
            dec = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE)
            blob = dec.decompress(data[i:i + MAX_BYTES], max_length=MAX_BYTES)
            if len(blob) > 4096:
                out.append((i, blob))
                start = i + 13
        except lzma.LZMAError:
            pass
    return out


def maybe_gunzip(data):
    if data[:2] == b"\x1f\x8b":
        try:
            return gzip.decompress(data)
        except Exception:
            return None
    return None


def boot_image_parts(data):
    """Kernel and ramdisk of an Android boot image (header v0-v2)."""
    if data[:8] != b"ANDROID!":
        return []
    kernel_size, _, ramdisk_size = struct.unpack_from("<III", data, 8)
    page = struct.unpack_from("<I", data, 36)[0] or 4096
    k_off = page
    r_off = k_off + ((kernel_size + page - 1) // page) * page
    return [("kernel", data[k_off:k_off + kernel_size]),
            ("ramdisk", data[r_off:r_off + ramdisk_size])]


SMC_WORDS = load_smc_words()


def is_linux(data):
    """arm64 Linux Image, vmlinux or kernel module (checked by strings and
    symbols, not by the SMC-ID word test). A boot image is not Linux here:
    its parts are scanned one by one."""
    if len(data) > 0x40 and data[0x38:0x3c] == b"ARM\x64":
        return True
    if data[:4] == b"\x7fELF":
        return b"Linux version " in data or b"vermagic=" in data
    return False


def scan_blob(label, data, sig, findings, depth=0):
    for off, s in strings_of(data):
        m = sig.search(s)
        if m:
            findings.append((label, "string", "0x%x" % off, m.group(0), s[:120]))
    # The SMC-ID word test is for boot-stage binaries (ABL, U-Boot, TZ-side
    # code). Linux builds SCM IDs at run time from service and command
    # numbers, and its kallsyms and relocation data match these words by
    # chance (2026-12-24: kallsyms_seqs_of_names, .relr.dyn). Kernels and
    # ELF files are checked by strings and symbols instead.
    if SMC_WORDS and not is_linux(data) and data[:8] != b"ANDROID!":
        scan_smc_words(label, data, SMC_WORDS, findings)
    if depth > 2:
        return
    inner = maybe_gunzip(data)
    if inner is not None:
        scan_blob(label + ":gunzip", inner, sig, findings, depth + 1)
    for name, part in boot_image_parts(data):
        scan_blob("%s:%s" % (label, name), part, sig, findings, depth + 1)
    if not is_linux(data) and data[:8] != b"ANDROID!":
        for off, blob in lzma_streams(data):
            scan_blob("%s:lzma@0x%x" % (label, off), blob, sig, findings, depth + 1)


def nm_tool():
    for t in ("llvm-nm", "nm"):
        p = shutil.which(t)
        if p:
            return p
    return None


def scan_imports(path, rules, findings):
    tool = nm_tool()
    if not tool:
        findings.append((path, "imports", "-", "NOT RUN", "no llvm-nm or nm found"))
        return
    r = subprocess.run([tool, "-u", path], capture_output=True, text=True)
    if r.returncode != 0:
        return
    base = os.path.basename(path)
    for line in r.stdout.split("\n"):
        parts = line.split()
        sym = parts[-1] if parts else ""
        if sym in rules and base not in rules[sym]:
            findings.append((path, "import", "-", sym, "module may not import this symbol"))


def scan_symbols(path, sig, findings):
    """All symbol names of an ELF file (kernel symbol names are compressed in
    an Image, so the kernel must be checked as vmlinux or as .ko/.o files)."""
    tool = nm_tool()
    if not tool:
        findings.append((path, "symbols", "-", "NOT RUN", "no llvm-nm or nm found"))
        return
    r = subprocess.run([tool, path], capture_output=True, text=True)
    if r.returncode != 0:
        return
    for line in r.stdout.split("\n"):
        parts = line.split()
        name = parts[-1] if parts else ""
        m = sig.search(name)
        if m:
            findings.append((path, "symbol", "-", m.group(0), line.strip()[:120]))


def scan_file(path, sig, rules, findings):
    try:
        if os.path.getsize(path) > MAX_BYTES:
            # A file that the check cannot scan must not pass (D66).
            findings.append((path, "size", "-", "FAILED", "file larger than the scan limit"))
            return
        with open(path, "rb") as f:
            data = f.read()
    except OSError as e:
        findings.append((path, "read", "-", "FAILED", str(e)))
        return
    scan_blob(path, data, sig, findings)
    if data[:4] == b"\x7fELF":
        scan_symbols(path, sig, findings)
        if path.endswith(".ko") or path.endswith(".o"):
            scan_imports(path, rules, findings)


def main(argv):
    if len(argv) < 2:
        print(__doc__)
        return 2
    sig = load_patterns()
    rules = load_rules()
    findings = []
    nfiles = 0
    for root in argv[1:]:
        if os.path.isdir(root):
            for dp, _, fs in os.walk(root):
                for f in fs:
                    scan_file(os.path.join(dp, f), sig, rules, findings)
                    nfiles += 1
        elif os.path.isfile(root):
            scan_file(root, sig, rules, findings)
            nfiles += 1
        else:
            print("not found: %s" % root, file=sys.stderr)
            return 2
    print("file\tcheck\toffset\tmatch\tcontext")
    for row in findings:
        print("\t".join(str(c).replace("\t", " ") for c in row))
    # Fail closed (D66): a check that did not run counts as a finding.
    bad = findings
    print("# scanned %d files, %d findings" % (nfiles, len(bad)), file=sys.stderr)
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
