# src.py DWARF_TABLE NAMES: print the source of each function or object at its
# DWARF line, from the pristine ACK commit (git show)
import subprocess, sys, os, functools
G = os.path.expanduser("~/gt6-gki-study/ack"); C = "58e1a36bc54cdd07a88ad6196c92340ba2797a9f"
@functools.lru_cache(None)
def src(p):
    r = subprocess.run(["git", "-C", G, "show", C + ":" + p], capture_output=True, text=True); assert r.returncode == 0, p
    return r.stdout.split("\n")
names = open(sys.argv[2]).read().split(); base = {n.split(".")[0] for n in names}; done = set()
for l in open(sys.argv[1]):
    c = l.rstrip("\n").split("\t")
    if len(c) < 6 or c[0] not in base or c[5] == "yes" or c[1] == "DW_TAG_structure_type": continue
    f, ln = c[2].rsplit(":", 1)
    if (c[0], c[2]) in done or not ln.isdigit(): continue
    done.add((c[0], c[2])); L = src(f); i = int(ln) - 1
    if "trace" in f: print("=== %s %s: %s" % (c[0], c[2], L[i])); continue
    s = i
    while s > 0 and L[s - 1].strip() and not L[s - 1].startswith(("}", "#", "\t", " ", "/*")): s -= 1
    e = i
    while not (L[e].startswith("}") or (L[e].rstrip().endswith(";") and not L[e].startswith(("\t", " ")) and "{" not in L[e])): e += 1
    print("=== %s %s" % (c[0], c[2])); print("\n".join("%d\t%s" % (k + 1, L[k]) for k in range(s, e + 1)))
