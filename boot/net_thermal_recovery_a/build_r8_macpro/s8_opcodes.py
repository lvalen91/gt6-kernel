#!/usr/bin/env python3
"""Round 8, row S8: the opcodes that scsi_cmd_allowed() permits in a patched tree.

Usage: s8_opcodes.py TREE
"""
import re
import sys

tree = sys.argv[1]
vals = {}
for h in ("include/scsi/scsi_proto.h", "include/uapi/linux/cdrom.h"):
    for line in open(tree + "/" + h, encoding="utf-8"):
        m = re.match(r"#define\s+(\w+)\s+(0x[0-9a-fA-F]+)\b", line)
        if m:
            vals.setdefault(m.group(1), int(m.group(2), 16))
src = open(tree + "/drivers/scsi/scsi_ioctl.c", encoding="utf-8").read()
body = src[src.index("bool scsi_cmd_allowed("):src.index("EXPORT_SYMBOL(scsi_cmd_allowed)")]
print("capable() in the function: %d" % body.count("capable("))
read, write = body.split("/* Basic writing commands */")
ops = {}
for part, kind in ((read, "each open"), (write, "write open")):
    for n in re.findall(r"case (\w+):", part):
        ops.setdefault(vals[n], []).append((n, kind))
for v in sorted(ops):
    print("0x%02x\t%s" % (v, ", ".join("%s (%s)" % x for x in ops[v])))
print("--- commands that can reach a lock, a key or firmware")
for name, v in (("SECURITY PROTOCOL OUT", 0xb5), ("SECURITY PROTOCOL IN", 0xa2), ("WRITE BUFFER", 0x3b),
                ("SANITIZE", 0x48), ("PERSISTENT RESERVE OUT", 0x5f), ("FORMAT UNIT", 0x04),
                ("MODE SELECT(6)", 0x15), ("MODE SELECT(10)", 0x55), ("ATA PASS-THROUGH(16)", 0x85),
                ("ATA PASS-THROUGH(12)", 0xa1), ("SEND DIAGNOSTIC", 0x1d)):
    print("0x%02x\t%s\t%s" % (v, name, "PERMITTED as " + ops[v][0][0] + ", " + ops[v][0][1] if v in ops else "REFUSED"))
print("vendor opcodes 0xc0-0xff permitted: %d" % len([v for v in ops if v >= 0xc0]))
