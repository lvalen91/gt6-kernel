# select.py VMLINUX WORDS NAMES51 NAMES44: independent selection from readelf -s
import subprocess, sys, re, collections
elf, words, n51, n44 = sys.argv[1:]
T = "/clang-r596125/bin/"
import os
B = os.path.expanduser("~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/")
rows = [l.rstrip("\n").split("\t") for l in open(words)][1:]
W = collections.defaultdict(list)
for k, w in rows: W[k].append(w.lower())
s51 = set(open(n51).read().split()); s44 = set(open(n44).read().split())
r = subprocess.run([B + "llvm-readelf", "-sW", elf], capture_output=True, text=True); assert r.returncode == 0
syms = []
for l in r.stdout.splitlines():
    p = l.split()
    if len(p) >= 8 and p[0].endswith(":") and p[0][:-1].isdigit():
        syms.append((p[1], int(p[2], 0), p[3], p[4], p[6], p[7]))
print("# readelf symbols: %d, of type FILE: %d" % (len(syms), sum(s[2] == "FILE" for s in syms)))
inst = collections.defaultdict(list)
sel = set(); noact = set()
for a, sz, t, b, sec, n in syms:
    ln = n.lower()
    for g in W["ignore"]: ln = ln.replace(g, " ")
    o = any(w in ln for w in W["object"]); act = any(w in n.lower() for w in W["action"])
    if n in s51 or n in s44: inst[n].append((a, sz, t, b, sec))
    if o and act: sel.add(n)
    elif o: noact.add((n, t))
print("# selected (object and action word): %d; not in 44: %d; equal to the scanner list: %s" % (len(sel), len(sel - s44), sel - s44 == s51))
print("# only in own selection:", sorted(sel - s44 - s51)); print("# only in scanner list:", sorted(s51 - sel))
print("# names with an object word but no action word: %d" % len(noact))
print("# of the 44: present %d, absent %s" % (len(s44 & set(inst)), sorted(s44 - set(inst))))
print("# names with more than one instance:", {n: len(v) for n, v in inst.items() if len(v) > 1})
print("set\tname\tinstance\taddress\tsize\ttype\tbind\tsection")
for s, lab in ((s51, "51"), (s44, "44")):
    for n in sorted(s):
        for i, v in enumerate(inst.get(n, []), 1): print(lab, n, i, *v, sep="\t")
print("## object word, no action word")
for n, t in sorted(noact): print("-", n, t, sep="\t")
