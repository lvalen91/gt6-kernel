# perfunc.py VMLINUX SRCMAP: for each function instance of the lists, the direct
# call targets, the count of indirect calls and the special instructions
import subprocess, sys, os, re, collections
elf, sm = sys.argv[1:]
B = os.path.expanduser("~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/")
print("set\tname\tinst\taddress\tsize\tindirect calls\tspecial instructions\tstore exclusive or barrier\tdirect call targets")
for l in open(sm):
    c = l.rstrip("\n").split("\t")
    if len(c) < 8 or not c[5].startswith("FUNC"): continue
    a, sz = int(c[3], 16), int(c[4])
    r = subprocess.run([B + "llvm-objdump", "-d", "--no-show-raw-insn", "--start-address=%#x" % a, "--stop-address=%#x" % (a + sz), elf], capture_output=True, text=True); assert r.returncode == 0
    T = set(); ind = 0; sp = collections.Counter(); ba = collections.Counter(); n = 0
    for x in r.stdout.splitlines():
        m = re.match(r"\s*([0-9a-f]+):\s+(\S+)\s*(.*)$", x)
        if not m: continue
        n += 1; op, ar = m[2], m[3].split("//")[0].strip()
        t = re.search(r"<([^>+]+)(\+0x[0-9a-f]+)?>", m[3])
        if op in ("bl", "b") and t and t[1] != c[1]: T.add(t[1])
        elif op in ("bl", "b") and not t: T.add("? " + ar)
        if op in ("blr", "br"): ind += 1
        if op in ("smc", "hvc", "svc", "msr", "sys", "dc", "at", "tlbi", "hlt", "dsb"): sp[op + " " + ar.split(",")[0]] += 1
        if op == "dmb": ba[op + " " + ar] += 1
    assert n == sz // 4, (c[1], n, sz)
    j = lambda C: ", ".join("%s x%d" % k for k in sorted(C.items())) or "-"
    print(c[0], c[1], c[2], c[3], sz, ind, j(sp), j(ba), " ".join(sorted(T)) or "-", sep="\t")
