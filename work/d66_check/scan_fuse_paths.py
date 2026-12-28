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
  - gzip, xz and bzip2 data: the unpacked content. Packed data that the check
    cannot unpack (damaged, lz4 or zstd) is a finding;
  - kernel modules (.ko) and ELF objects: the undefined symbols against
    work/fuse_guard/import_rules.tsv (needs llvm-nm or nm).
  - vmlinux, .ko and .o files: the symbol gate. Each symbol name that has an
    object word and an action word of symbol_gate_words.tsv fails, unless
    symbol_gate_filesystem.tsv or symbol_gate_allow.tsv has the exact name.
A symbol tool error is a finding.

Exit status: 0 = no finding, 1 = at least one finding, 2 = usage or read error.
The patterns are data in work/fuse_guard/: this script holds no pattern text,
so that it can be read and changed under the Claude Code fuse guard.
"""
import bz2
import lzma
import os
import re
import shutil
import struct
import subprocess
import sys
import zlib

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
    except OSError as e:
        sys.exit("SMC ID list not readable: %s" % e)
    if not words:
        sys.exit("no SMC IDs in %s" % SMC_FILE)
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


def gunzip(data):
    """All gzip members at the start of data. Data after the last member (for
    example an appended DTB) stays in the outer file, which is also scanned."""
    out = []
    while data[:2] == b"\x1f\x8b":
        d = zlib.decompressobj(31)
        out.append(d.decompress(data))
        if not d.eof:
            raise ValueError("gzip data ends too early")
        data = d.unused_data.lstrip(b"\0")
    return b"".join(out)


def unsupported(data):
    raise ValueError("this check cannot unpack the format")


# Magic number at the start of a file or of a boot image part.
PACKED = (
    (b"\x1f\x8b", "gunzip", gunzip),
    (b"\xfd7zXZ\x00", "unxz", lzma.decompress),
    (b"BZh", "bunzip2", bz2.decompress),
    (b"\x02\x21\x4c\x18", "lz4-legacy", unsupported),
    (b"\x04\x22\x4d\x18", "lz4", unsupported),
    (b"\x28\xb5\x2f\xfd", "zstd", unsupported),
)


def unpack(data):
    """(format, content, error) of packed data, or (None, None, None)."""
    for magic, name, func in PACKED:
        if data.startswith(magic):
            try:
                return name, func(data), None
            except (ValueError, OSError, EOFError, zlib.error, lzma.LZMAError) as e:
                return name, None, str(e)
    return None, None, None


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
    fmt, inner, error = unpack(data)
    if depth > 2:
        if fmt:
            findings.append((label, fmt, "0x0", "FAILED", "packed data is nested too deep"))
        return
    if error is not None:
        # Data that the check cannot read must not pass (D66).
        findings.append((label, fmt, "0x0", "FAILED", error))
    elif fmt:
        scan_blob("%s:%s" % (label, fmt), inner, sig, findings, depth + 1)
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
        findings.append((path, "imports", "-", "FAILED", nm_error(r)))
        return
    base = os.path.basename(path)
    for line in r.stdout.split("\n"):
        parts = line.split()
        sym = parts[-1] if parts else ""
        if sym in rules and base not in rules[sym]:
            findings.append((path, "import", "-", sym, "module may not import this symbol"))


def nm_error(r):
    text = " ".join(r.stderr.split())
    return ("symbol tool exit %d: %s" % (r.returncode, text))[:200]


def read_rows(name):
    """Data rows of a TSV file in this folder, without the header row. A
    missing or empty file stops the check with an error (D66)."""
    path = os.path.join(HERE, name)
    with open(path, encoding="utf-8") as f:
        rows = [line.rstrip("\n").split("\t") for line in f]
    if not rows:
        sys.exit("no header in %s" % path)
    return [r for r in rows[1:] if r[0]]


class SymbolGate:
    """Select each kernel symbol whose name has an object word and an action
    word (symbol_gate_words.tsv). A selected name fails the check, unless it
    is an exact name of the Linux FUSE file system (symbol_gate_filesystem.tsv)
    or an exact name with a reason, evidence and an owner approval
    (symbol_gate_allow.tsv)."""

    def __init__(self):
        words = {"object": [], "action": [], "ignore": []}
        for row in read_rows("symbol_gate_words.tsv"):
            words[row[0]].append(re.escape(row[1]))
        if not all(words.values()):
            sys.exit("symbol_gate_words.tsv: a word list is empty")
        self.obj, self.act, self.ign = (
            re.compile("|".join(words[k]), re.IGNORECASE)
            for k in ("object", "action", "ignore"))
        self.known = {row[0] for row in read_rows("symbol_gate_filesystem.tsv")}
        for row in read_rows("symbol_gate_allow.tsv"):
            if len(row) != 4 or not all(c.strip() for c in row):
                sys.exit("symbol_gate_allow.tsv: incomplete row for %s" % row[0])
            self.known.add(row[0])

    def selects(self, name):
        # The ignored words hold an object word by chance (for example "otp").
        return (self.act.search(name) is not None
                and self.obj.search(self.ign.sub(" ", name)) is not None
                and name not in self.known)


def scan_symbols(path, sig, findings, gate=None):
    """All symbol names of an ELF file (kernel symbol names are compressed in
    an Image, so the kernel must be checked as vmlinux or as .ko/.o files).
    gate: the SymbolGate for a kernel file, None for other files."""
    tool = nm_tool()
    if not tool:
        findings.append((path, "symbols", "-", "NOT RUN", "no llvm-nm or nm found"))
        return
    r = subprocess.run([tool, path], capture_output=True, text=True)
    if r.returncode != 0:
        findings.append((path, "symbols", "-", "FAILED", nm_error(r)))
        return
    if gate and not r.stdout.strip():
        findings.append((path, "symbol-gate", "-", "FAILED", "kernel file has no symbols"))
        return
    for line in r.stdout.split("\n"):
        parts = line.split()
        name = parts[-1] if parts else ""
        m = sig.search(name)
        if m:
            findings.append((path, "symbol", "-", m.group(0), line.strip()[:120]))
        if gate and gate.selects(name):
            findings.append((path, "symbol-gate", "-", name, "name is not reviewed"))


def scan_file(path, sig, rules, findings, gate):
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
        is_object = path.endswith(".ko") or path.endswith(".o")
        scan_symbols(path, sig, findings, gate if is_object or is_linux(data) else None)
        if is_object:
            scan_imports(path, rules, findings)


def main(argv):
    if len(argv) < 2:
        print(__doc__)
        return 2
    sig = load_patterns()
    rules = load_rules()
    gate = SymbolGate()
    findings = []
    nfiles = 0
    for root in argv[1:]:
        if os.path.isdir(root):
            for dp, _, fs in os.walk(root):
                for f in fs:
                    scan_file(os.path.join(dp, f), sig, rules, findings, gate)
                    nfiles += 1
        elif os.path.isfile(root):
            scan_file(root, sig, rules, findings, gate)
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
