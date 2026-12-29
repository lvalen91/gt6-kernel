#!/usr/bin/env python3
"""Round 8, row S2: the interrupt masks of the A6xx GPU driver, from the patched source and
the generated register header of the build.

Usage: s2_mask.py TREE BUILD
Prints the value of A6XX_INT_MASK and A7XX_INT_MASK and tests bit 29 (SWFUSEVIOLATION).
"""
import glob
import re
import sys

tree, build = sys.argv[1:3]
hdr = glob.glob(build + "/drivers/gpu/drm/msm/generated/a6xx.xml.h")[0]
vals = {}
for line in open(hdr, encoding="utf-8"):
    m = re.match(r"#define (A6XX_RBBM_INT_0_MASK_\w+)\s+(0x[0-9a-f]+)", line)
    if m:
        vals[m.group(1)] = int(m.group(2), 16)
src = open(tree + "/drivers/gpu/drm/msm/adreno/a6xx_gpu.c", encoding="utf-8").read()
bit = vals["A6XX_RBBM_INT_0_MASK_SWFUSEVIOLATION"]
print("SWFUSEVIOLATION = 0x%08x" % bit)
rc = 0
for name in ("A6XX_INT_MASK", "A7XX_INT_MASK"):
    body = re.search(r"#define %s \((.*?)\)\n" % name, src, re.S).group(1)
    items = re.findall(r"A6XX_RBBM_INT_0_MASK_\w+", body)
    v = 0
    for i in items:
        v |= vals[i]
    print("%s = 0x%08x (%d items), SWFUSEVIOLATION %s" % (name, v, len(items), "SET" if v & bit else "not set"))
    rc |= 1 if v & bit else 0
sys.exit(rc)
