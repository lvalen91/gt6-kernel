import sys, re, collections, os
S, L, OUT = sys.argv[1:]
rd = lambda p: [l.rstrip("\n").split("\t") for l in open(p, encoding="utf-8")]
desc = dict(r for r in rd(S + "/desc.tsv"))
sm = collections.defaultdict(list)
for r in rd(L + "/G04.out")[1:]: sm[r[1]].append(r)
dw = collections.defaultdict(list)
for r in rd(L + "/G05.out"):
    if len(r) > 5 and r[5] == "no" and r[1] in ("DW_TAG_subprogram", "DW_TAG_variable"): dw[r[0]].append((r[2], r[3]))
pf = collections.defaultdict(list)
for r in rd(L + "/G15.out")[1:]: pf[r[1]].append(r)
el = collections.defaultdict(list)
for l in open(L + "/G11.out", encoding="utf-8"):
    if l.startswith("## token"): break
    r = l.rstrip("\n").split("\t", 1)
    if len(r) == 2 and not r[0].startswith("#"): el[r[0]].append(r[1])
cmp_ = {r[0]: r for r in rd(L + "/G07_compare.tsv")[1:]}
UAPI = {}
for w in el:
    for h in el[w]:
        m = re.match(r"include/uapi/linux/fuse\.h:(\d+): %s\s*=\s*(\d+)" % w, h)
        if m: UAPI[w] = (m[1], m[2])
IND = {"fuse_file_write_iter_backing", "fuse_splice_write_backing", "fuse_passthrough_write_iter", "fuse_passthrough_splice_write"}
def obj(src): return src.rsplit(".", 1)[0] + ".o"
def same(n):
    b = n.split(".")[0]; k = re.sub(r"^(__kcfi_typeid_|__TRACE_SYSTEM_|TRACE_SYSTEM_)", "", b); h = el.get(k, []); t = "no second definition"
    if k == "FUSE_ACCESS": return t + "; the word FUSE_ACCESS is also a macro in the STM32 OTP driver (drivers/nvmem/stm32-bsec-optee-ta.c:44); a macro makes no symbol, and ARCH_STM32 is off (G12)"
    if k == "fuse_file_accessed": return "2 static functions, both in fs/fuse; no definition outside fs/fuse"
    if k == "fuse_file_lock": return t + "; also a structure name in include/uapi/linux/fuse.h:352 (not a symbol)"
    if k == "fuse_get_bpf_prog": return t + "; prototype in include/uapi/linux/android_fuse.h:110"
    if h: return t + "; other lines are FUSE documents, the FUSE UAPI header or FUSE selftests"
    return t + "; no line outside fs/fuse and kernel/bpf"
def row(n):
    I = sm.get(n, []); b = n.split(".")[0]; ids = "G02,G03,G04,G05,G07,G08,G11,G12"; lab = "RAW"
    inst = "%d: %s" % (len(I), ", ".join("0x" + r[3] for r in I)) if I else "0 (inlined in this vmlinux; 1 in the round 7a kernel, G13)"
    code = "no. "
    if n.startswith("__kcfi_typeid_"):
        fn = n[len("__kcfi_typeid_"):]; src = dw[fn][0][0] + " (the function)"
        inst = "1: absolute value 0x" + I[0][3][-8:]
        return [n, inst, src, "compiler (CFI type symbol of an address-taken function, include/linux/cfi_types.h:13-15); in " + ("fs/fuse/inode.o" if fn == "fuse_write_inode" else "fs/fuse/dir.o"),
                "Number: the CFI type value of %s. It has no code and no memory." % fn, "no. It is a constant without code. The value is equal to the type word before the function (G12).", same(n), "FILE SYSTEM", lab, "G02,G03,G05,G11,G12,G17"]
    if "TRACE_SYSTEM_" in n:
        w = n.split("TRACE_SYSTEM_")[1]; m = re.search(r"system='(\w+)' enum='(\w+)' value=(\d+)", I[0][8]); assert m and m[1] == "fuse" and m[2] == w and UAPI[w][1] == m[3], (n, I)
        what = ("Name table entry (24 bytes): system \"fuse\", text \"%s\", value %s. The value is the FUSE request code of include/uapi/linux/fuse.h:%s." if n.startswith("__") else "Pointer (8 bytes) to the name table entry with the text \"%s\" and the value %s (include/uapi/linux/fuse.h:%s).") % (w, m[3], UAPI[w][0])
        return [n, inst, dw[n][0][0] + " (object fs/fuse/trace.o)", "TRACE_DEFINE_ENUM (include/trace/stages/init.h:14-24) from the list OPCODES in fs/fuse/fuse_trace.h:10-61", what,
                "no. It is a data object of the trace system. The content was read from vmlinux (G04).", same(n), "FILE SYSTEM", lab, "G02,G03,G04,G05,G10,G11,G12"]
    if "._alloc_tag" in n:
        c = sm[b + "._alloc_tag"][0][8]; m = re.search(r"line=(\d+) words=\['0x0', '(\w+)', '([^']+)', '0x([0-9a-f]+)'\]", c); assert m and m[2] == b and m[4] == sm[b + "._alloc_tag_cntr"][0][3], c
        what = "Record (40 bytes) of the memory allocation at %s:%s in the function %s." % (m[3], m[1], b) if n.endswith("tag") else "Per-CPU counter (16 bytes) of the allocation record %s._alloc_tag. The record points to it." % b
        return [n, inst, "%s:%s" % (m[3], m[1]), "DEFINE_ALLOC_TAG (include/linux/alloc_tag.h:%s) in the function %s" % ("119" if n.endswith("tag") else "118", b), what,
                "no. It is a data object of the memory allocation profiler. The content was read from vmlinux (G04).", same(n), "FILE SYSTEM", lab, "G02,G03,G04,G08,G11,G12,G17"]
    D = dw[b] if b in dw else []
    src = "; ".join(sorted({d[0] for d in D})); o = sorted({obj(d[1]) for d in D}); assert src and all(cmp_[x][2] == cmp_[x][3] for x in o), n
    made = "variable" if I and I[0][5].startswith("OBJECT") else "function"
    if n == "bpf_prog_type_fuse_attr": made = "variable with the macro __ATTR_RO (include/linux/sysfs.h:241)"
    if n == "fuse_prog_ops": made = "variable; BPF_PROG_TYPE(..., fuse, ...) in include/linux/bpf_types.h:89 declares it"
    if n.endswith("._rs"): made = "printk_ratelimited (include/linux/printk.h:699-701) in the function " + b
    if made.startswith("function"):
        P = pf[n]; calls = sorted({c for p in P for c in p[8].split() if c != "-"}); ind = sum(int(p[5]) for p in P)
        assert all(p[6] == "-" for p in P), n
        if P: code += "No SMC, HVC or system register instruction. Direct calls: %s. Indirect calls: %d." % (", ".join(calls) or "none", ind)
        else: code += "The code is in its caller in fs/fuse/dev_uring.o."
        code += " The object %s imports no SCM, SMC, MMIO, nvmem or regmap symbol (G07)." % ", ".join(o)
        if n in IND: code += " LIMIT: it sends the data to a backing file, as a generic file write. A hardware effect is possible only in the driver of that file (G14)."
        ids += ",G15,G16"
    else: code += "It is a data object (content in G04)."
    if n in sm and len(I) > 0 and n in N44: ids = ids.replace("G08", "G09").replace("G02,", "")
    if n in N44: ids = ids.replace("G08", "G09").replace("G02,", "") + ",G13"
    return [n, inst, src, made, desc[n], code, same(n), "FILE SYSTEM", lab, ids]
N44 = set(open(S + "/names44.txt").read().split())
H = ["name", "instances", "source file:line", "made by (function/macro)", "what it does", "writes to hardware (yes/no/UNKNOWN) with evidence", "same name elsewhere", "verdict (FILE SYSTEM / DANGEROUS / NOT PROVEN)", "label (RAW/INFERENCE/UNKNOWN)", "command id"]
for lst, out in (("names51.txt", OUT), ("names44.txt", L + "/accepted_names.tsv")):
    rows = [row(n) for n in open(S + "/" + lst).read().split()]
    with open(out, "w", encoding="utf-8") as f:
        for r in [H] + rows: assert len(r) == 10 and not any("\t" in c for c in r); f.write("\t".join(r) + "\n")
    print(out, len(rows), collections.Counter(r[7] for r in rows))
