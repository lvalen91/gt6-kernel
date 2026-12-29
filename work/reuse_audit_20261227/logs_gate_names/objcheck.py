# objcheck.py VMLINUX OBJDIR OUTPREFIX NAMES... : (1) compare the code of each
# FUSE object with vmlinux, word by word (relocated words: the call target is
# compared by name); (2) list the undefined symbols of each object;
# (3) list the calls and the special instructions in the vmlinux code of
# each object
import subprocess, sys, os, re, struct, collections, bisect
elf, D, outp = sys.argv[1:4]; names = set()
for f in sys.argv[4:]: names |= set(open(f).read().split())
B = os.path.expanduser("~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/")
def run(*a):
    r = subprocess.run([B + a[0], *a[1:]], capture_output=True, text=True)
    assert r.returncode == 0, (a, r.stderr); return r.stdout
def sections(p):
    S = {}
    for l in run("llvm-readelf", "-SW", p).splitlines():
        m = re.match(r"\s*\[\s*(\d+)\]\s+(\S+)\s+(\S+)\s+([0-9a-f]+)\s+([0-9a-f]+)\s+([0-9a-f]+)", l)
        if m: S[int(m[1])] = (m[2], m[3], int(m[4], 16), int(m[5], 16), int(m[6], 16))
    return S
def symbols(p):
    o = []
    for l in run("llvm-readelf", "-sW", p).splitlines():
        q = l.split()
        if len(q) >= 8 and q[0].endswith(":") and q[0][:-1].isdigit(): o.append((q[7], int(q[1], 16), int(q[2], 0), q[3], q[4], q[6]))
    return o
VS = sections(elf); V = symbols(elf); vf = open(elf, "rb").read()
byname = collections.defaultdict(list); byaddr = collections.defaultdict(list)
for s in V:
    byname[s[0]].append(s)
    if s[3] in ("FUNC", "NOTYPE") and s[1] and not s[0].startswith("$"): byaddr[s[1]].append(s[0])
def vrd(a, n):
    for nm, ty, ad, off, sz in VS.values():
        if ad and ad <= a < ad + sz and ty != "NOBITS": return vf[off + a - ad:off + a - ad + n]
def target(w, pc):
    if w >> 26 in (0x25, 0x05):
        i = w & 0x3ffffff; i -= (i & 0x2000000) << 1; return pc + 4 * i
objs = sorted(os.path.join("fs/fuse", f) for f in os.listdir(D + "/fs/fuse") if f.endswith(".o") and not f.startswith("built")) + ["kernel/bpf/bpf_fuse.o"]
cmp_ = open(outp + "_compare.tsv", "w"); und = open(outp + "_undefined.tsv", "w"); cal = open(outp + "_calls.tsv", "w"); spe = open(outp + "_special.tsv", "w")
print("object\tlisted names defined\tfunctions\tequal\tcalls compared\tcalls equal\tnot equal (detail)", file=cmp_)
print("object\tundefined symbol", file=und); print("object\tcall target\tcalls\tcallers", file=cal); print("object\tfunction\taddress\tinstruction", file=spe)
ranges = {}
for o in objs:
    p = D + "/" + o; S = sections(p); Y = symbols(p); d = open(p, "rb").read()
    rel = collections.defaultdict(dict); cur = None
    for l in run("llvm-readelf", "-rW", p).splitlines():
        m = re.match(r"Relocation section '\.rela(\S+)'", l)
        if m: cur = m[1]; continue
        m = re.match(r"([0-9a-f]{16})\s+[0-9a-f]{16}\s+(R_AARCH64_\S+)\s*(?:[0-9a-f]{16}\s+)?(.*)$", l)
        if m: rel[cur].setdefault(int(m[1], 16) & ~3, []).append((m[2], m[3].strip()))
    nf = ne = nc = nce = 0; bad = []; rng = []
    for n, a, sz, ty, bi, se in Y:
        if ty != "FUNC" or not sz or not se.isdigit(): continue
        nm, _, _, off, _ = S[int(se)]; nf += 1; code = d[off + a:off + a + sz]; R = rel.get(nm, {}); best = None
        for c in byname.get(n, []):
            if c[3] != "FUNC": continue
            vb = vrd(c[1], sz); diff = []; k = kc = 0
            if vb is None or len(vb) < sz: continue
            for i in range(0, sz - 3, 4):
                x = struct.unpack_from("<I", code, i)[0]; y = struct.unpack_from("<I", vb, i)[0]
                if (a + i) in R:
                    for t, sy in R[a + i]:
                        if t in ("R_AARCH64_CALL26", "R_AARCH64_JUMP26"):
                            k += 1; b = sy.split(" + ")[0]; tg = target(y, c[1] + i)
                            if b in byaddr.get(tg, []) or b.startswith(".") : kc += 1
                            else: diff.append("%s+%x: %s is %s" % (n, i, b, byaddr.get(tg)))
                elif x != y: diff.append("%s+%x" % (n, i))
            if c[2] != sz: diff.append("%s size %d/%d" % (n, sz, c[2]))
            if best is None or len(diff) < len(best[1]): best = (c, diff, k, kc)
        if best is None: bad.append(n + ": not in vmlinux"); continue
        rng.append((n, best[0][1], best[0][2])); nc += best[2]; nce += best[3]
        if best[1]: bad += best[1][:3]
        else: ne += 1
    df = sorted({y[0] for y in Y if y[5] != "UND"} & names)
    print(o, len(df), nf, ne, nc, nce, "; ".join(bad[:12]) or "-", sep="\t", file=cmp_)
    for u in sorted({y[0] for y in Y if y[5] == "UND" and y[0]}): print(o, u, sep="\t", file=und)
    C = collections.defaultdict(set); N = collections.Counter()
    for n, a, sz in rng:
        txt = run("llvm-objdump", "-d", "--no-show-raw-insn", "--start-address=%#x" % a, "--stop-address=%#x" % (a + sz), elf)
        for l in txt.splitlines():
            m = re.match(r"\s*([0-9a-f]+):\s+(\S+)\s*(.*)$", l)
            if not m: continue
            op, ar = m[2], m[3]
            t = re.search(r"<([^>+]+)(\+0x[0-9a-f]+)?>", ar)
            if op in ("bl", "b") and t and t[1] != n: N[t[1]] += 1; C[t[1]].add(n)
            elif op in ("bl", "b") and not t: N["?"] += 1; C["?"].add(n)
            elif op in ("blr", "br"): N["(indirect %s)" % op] += 1; C["(indirect %s)" % op].add(n)
            if op in ("smc", "hvc", "svc", "msr", "sys", "dc", "at", "tlbi", "hlt") or (op == "dmb" and "osh" in ar) or op == "dsb" or op == "<unknown>":
                print(o, n, m[1], op + " " + ar.split("//")[0].strip(), sep="\t", file=spe)
    for t, k in sorted(N.items()): print(o, t, k, ",".join(sorted(C[t])[:6]) + (" ..." if len(C[t]) > 6 else ""), sep="\t", file=cal)
print("objects", len(objs))
