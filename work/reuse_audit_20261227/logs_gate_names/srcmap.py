# srcmap.py VMLINUX INSTANCES: source file:line of each symbol instance from
# DWARF, and the content of the data objects (trace eval maps, alloc tags)
import subprocess, sys, os, struct, re
elf, inst = sys.argv[1:]
B = os.path.expanduser("~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/")
rows = [l.rstrip("\n").split("\t") for l in open(inst) if l.startswith(("51\t", "44\t"))]
sec = subprocess.run([B + "llvm-readelf", "-SW", elf], capture_output=True, text=True).stdout
S = []
for l in sec.splitlines():
    m = re.match(r"\s*\[\s*(\d+)\]\s+(\S+)\s+(\S+)\s+([0-9a-f]+)\s+([0-9a-f]+)\s+([0-9a-f]+)", l)
    if m: S.append((int(m[1]), m[2], m[3], int(m[4], 16), int(m[5], 16), int(m[6], 16)))
secname = {str(s[0]): s[1] for s in S}
f = open(elf, "rb")
def rd(va, n):
    for i, nm, ty, a, off, sz in S:
        if a and a <= va < a + sz and ty != "NOBITS":
            f.seek(off + va - a); return f.read(n)
    return None
def s(va):
    d = rd(va, 200)
    return d.split(b"\0")[0].decode("latin1") if d else None
def q(p): return struct.unpack("<Q", p)[0]
req = "\n".join(("DATA 0x" if r[5] == "OBJECT" else "CODE 0x") + r[3] for r in rows if r[7] != "ABS") + "\n"
r = subprocess.run([B + "llvm-symbolizer", "-e", elf, "--no-inlines", "--output-style=JSON"], input=req, capture_output=True, text=True)
assert r.returncode == 0, r.stderr
import json
js = [json.loads(l) for l in r.stdout.splitlines() if l.strip()]
it = iter(js)
short = lambda p: re.sub(r"^.*?/common/", "", p) if p else "?"
print("set\tname\tinst\taddress\tsize\ttype/bind/section\tDWARF name\tdefinition\tcontent")
for r in rows:
    lab, n, i, a, sz, ty, bi, se = r
    dn = where = c = ""
    if se != "ABS":
        j = next(it)
        if ty == "FUNC":
            y = j["Symbol"][0]; dn = y["FunctionName"]; where = "%s:%s" % (short(y.get("StartFileName")), y.get("StartLine"))
        else:
            y = j.get("Data", {}); dn = y.get("Name", "?"); where = "%s:%s" % (short(y.get("DeclFile", "")), y.get("DeclLine", "?"))
            va = int(a, 16)
            if "TRACE_SYSTEM" in n:
                p = q(rd(va, 8)) if not n.startswith("__") else va
                d = rd(p, 24); c = "eval map at %x: system=%r enum=%r value=%d" % (p, s(q(d[:8])), s(q(d[8:16])), struct.unpack("<Q", d[16:])[0])
            elif n.endswith("._alloc_tag"):
                d = rd(va, 40); flags, line = struct.unpack("<II", d[:8])
                c = "codetag flags=%d line=%d words=%s" % (flags, line, [s(q(d[k:k+8])) or hex(q(d[k:k+8])) for k in range(8, 40, 8)])
            elif rd(va, 8) is None: c = "no file data (NOBITS)"
            else:
                d = rd(va, int(sz)); c = "words=" + ",".join("%x" % q(d[k:k+8]) for k in range(0, len(d) - 7, 8))
    else: c = "absolute value, no address"
    print(lab, n, i, a, sz, "/".join((ty, bi, secname.get(se, se))), dn, where, c, sep="\t")
