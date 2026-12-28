#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Offline form of the VTS test vts_built_with_ddk_test (VSR 3.4.2).

The VTS test accepts a kernel module if sha256(name + author + license) of
its .modinfo is in kernel-modules.xml (the ACK modules) or if its .modinfo
has built_with=DDK. Several values of one tag are joined with a new line.
Source: AOSP test/vts-testcase/security/avb/vts_built_with_ddk_test.cpp
(ModinfoTags, ModuleHash, InspectModule).

Usage: check_built_with_ddk.py KERNEL_MODULES_XML OUT.tsv CLASS=DIR...
  CLASS is a label for the modules under DIR (for example ddk, vendor, gki).
Exit status: 0 if every module passes, 1 if not, 2 on a usage error.
"""
import hashlib
import os
import struct
import sys
import xml.etree.ElementTree as ET


def modinfo(path):
    """Return the .modinfo section of an ELF64 little-endian file."""
    with open(path, "rb") as f:
        data = f.read()
    if data[:4] != b"\x7fELF" or data[4] != 2 or data[5] != 1:
        raise ValueError("not an ELF64 little-endian file: " + path)
    shoff, = struct.unpack_from("<Q", data, 0x28)
    shentsize, shnum, shstrndx = struct.unpack_from("<HHH", data, 0x3a)

    def section(i):
        base = shoff + i * shentsize
        name, _type, _flags, _addr, off, size = struct.unpack_from(
            "<IIQQQQ", data, base)
        return name, off, size

    _n, stroff, _s = section(shstrndx)
    for i in range(shnum):
        name, off, size = section(i)
        end = data.index(b"\0", stroff + name)
        if data[stroff + name:end] == b".modinfo":
            return data[off:off + size]
    return b""


def tags(raw):
    """Parse the .modinfo data as ModinfoTags::ParseData does."""
    out = {}
    for chunk in raw.split(b"\0"):
        if not chunk or b"=" not in chunk:
            continue
        key, value = chunk.split(b"=", 1)
        out.setdefault(key.decode(), []).append(value.decode("utf-8", "replace"))
    return {k: "\n".join(v) for k, v in out.items()}


def main(argv):
    if len(argv) < 4:
        print(__doc__, file=sys.stderr)
        return 2
    xml_path, out_path = argv[1], argv[2]
    ack = {m.get("value") for m in ET.parse(xml_path).getroot().iter("module")}
    rows = []
    failed = 0
    for arg in argv[3:]:
        cls, top = arg.split("=", 1)
        for root, _dirs, files in os.walk(top):
            for fn in sorted(files):
                if not fn.endswith(".ko"):
                    continue
                path = os.path.join(root, fn)
                t = tags(modinfo(path))
                h = hashlib.sha256((t.get("name", "") + t.get("author", "") +
                                    t.get("license", "")).encode()).hexdigest()
                in_ack = h in ack
                ddk = t.get("built_with", "") == "DDK"
                result = "PASS" if (in_ack or ddk) else "FAIL"
                reason = ("ACK hash" if in_ack else "") + \
                         ("+" if in_ack and ddk else "") + \
                         ("built_with=DDK" if ddk else "")
                failed += result == "FAIL"
                rows.append((cls, os.path.relpath(path, top), t.get("name", ""),
                             t.get("built_with", ""), "yes" if in_ack else "no",
                             result, reason or "none", h))
    with open(out_path, "w", encoding="utf-8") as out:
        out.write("class\tmodule\tmodinfo name\tmodinfo built_with\t"
                  "sha256(name+author+license) in kernel-modules.xml\t"
                  "VTS rule result\tpass reason\tsha256(name+author+license)\n")
        for r in rows:
            out.write("\t".join(r) + "\n")
    print("modules=%d pass=%d fail=%d ack_list=%d" %
          (len(rows), len(rows) - failed, failed, len(ack)))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
