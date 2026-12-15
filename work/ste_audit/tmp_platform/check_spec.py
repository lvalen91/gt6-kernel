#!/usr/bin/env python3
# Independent check from the task text: row count, column count per row, token preservation.
import glob, os, re, sys
ORIG = "/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_platform/orig"
PLAT = "/Volumes/stuff/projects/GT6-Kernel/re/platform"
TOK = re.compile(r"[0-9a-fA-Fx]{3,}|[A-Za-z0-9_./-]+\.(?:c|h|dts|dtsi|tsv|txt|img|efi|so|xml|yaml):[0-9]+")
fail = 0; n = 0
olist = sorted(os.path.relpath(p, ORIG) for p in glob.glob(ORIG + "/*/*.tsv"))
nlist = sorted(os.path.relpath(p, PLAT) for p in glob.glob(PLAT + "/*/*.tsv"))
if olist != nlist: print("FAILED file list differs"); fail += 1
for rel in olist:
    n += 1
    o = open(os.path.join(ORIG, rel), encoding="utf-8", newline="").read()
    w = open(os.path.join(PLAT, rel), encoding="utf-8", newline="").read()
    ol, wl = o.split("\n"), w.split("\n")
    if len(ol) != len(wl): print(f"FAILED {rel}: rows {len(ol)} -> {len(wl)}"); fail += 1; continue
    bad = [i + 1 for i, (a, b) in enumerate(zip(ol, wl)) if a.count("\t") != b.count("\t")]
    if bad: print(f"FAILED {rel}: column count differs on lines {bad}"); fail += 1
    if "\r" in w and "\r" not in o: print(f"FAILED {rel}: CR added"); fail += 1
    lost = sorted(set(m.group(0) for m in TOK.finditer(o)) - set(m.group(0) for m in TOK.finditer(w)))
    if lost: print(f"FAILED {rel}: lost tokens {lost}"); fail += 1
    else: print(f"OK {rel}: rows={len(ol) - (ol[-1] == '')} cols/row equal, tokens={len(set(m.group(0) for m in TOK.finditer(o)))} kept")
print(f"check_spec: files={n} FAILED={fail}")
sys.exit(1 if fail else 0)
