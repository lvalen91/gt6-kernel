# more.py: CFI type values, other token pasting, kernels and modules that hold
# an exact name of the lists
import subprocess, os, re, struct, glob, collections, sys
H = os.path.expanduser("~"); B = H + "/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/"
G = H + "/gt6-gki-study/ack"; C = "58e1a36bc54cdd07a88ad6196c92340ba2797a9f"
V = H + "/gt6_work/kleaf/out/gki_gt6/dist/vmlinux"
D = glob.glob(H + "/gt6_work/kleaf/ws/out/bazel/output_user_root/*/sandbox/sandbox_stash/KernelBuild/1269/execroot/_main/out/android17-6.18/common")[0]
s51 = open("names51.txt").read().split(); s44 = open("names44.txt").read().split(); names = set(s51) | set(s44)
def run(*a, ok=(0,)):
    r = subprocess.run(a, capture_output=True, text=True)
    if r.returncode not in ok: print("FAILED", a[:3], r.returncode, r.stderr[:200])
    return r
print("## 1 CFI type symbols: value of the symbol and the type word before the function of the same name")
sy = collections.defaultdict(list)
for l in run(B + "llvm-nm", V).stdout.splitlines():
    p = l.split(); sy[p[-1]].append((int(p[0], 16) if len(p) == 3 else None, p[-2]))
secs = []
for l in run(B + "llvm-readelf", "-SW", V).stdout.splitlines():
    m = re.match(r"\s*\[\s*(\d+)\]\s+(\S+)\s+(\S+)\s+([0-9a-f]+)\s+([0-9a-f]+)\s+([0-9a-f]+)", l)
    if m: secs.append((m[2], m[3], int(m[4], 16), int(m[5], 16), int(m[6], 16)))
f = open(V, "rb")
def rd(a, n):
    for nm, ty, ad, off, sz in secs:
        if ad and ad <= a < ad + sz and ty != "NOBITS": f.seek(off + a - ad); return f.read(n)
for n in sorted(x for x in s51 if x.startswith("__kcfi")):
    fn = n[len("__kcfi_typeid_"):]; a = sy[fn][0][0]
    w = struct.unpack("<8I", rd(a - 32, 32))
    print(n, "value=%08x type=%s" % sy[n][0], "%s=%x" % (fn, a), "words before it: " + " ".join("%08x" % x for x in w), "MATCH" if sy[n][0][0] in w else "NO MATCH", sep="\t")
print("objects in fs/fuse and kernel/bpf with these type symbols:")
for o in sorted(glob.glob(D + "/fs/fuse/*.o") + [D + "/kernel/bpf/bpf_fuse.o"]):
    r = run(B + "llvm-nm", o)
    k = [l for l in r.stdout.splitlines() if l.split()[-1] in names and "__kcfi" in l]
    for l in k: print(os.path.relpath(o, D), l, sep="\t")
print("## 2 other token pasting with a fuse word")
for pat in (r"fuse_?##|##_?fuse|FUSE_?##|##_?FUSE", r"TRACE_DEFINE_ENUM\(\s*FUSE"):
    r = subprocess.run(["git", "-C", G, "grep", "-nIE", pat, C, "--", "."], capture_output=True, text=True)
    print("# %s: exit %d" % (pat, r.returncode)); print("\n".join(l.split(":", 1)[1][:180] for l in r.stdout.splitlines()))
r = subprocess.run(["git", "-C", G, "grep", "-nE", "FUSE_ACCESS|TRACE|include", C, "--", "drivers/nvmem/stm32-bsec-optee-ta.c"], capture_output=True, text=True); print("# STM32 file: exit %d" % r.returncode); print(r.stdout)
r = subprocess.run(["grep", "-E", "CONFIG_(NVMEM_STM32|ARCH_STM32)", H + "/gt6_work/kleaf/out/gki_gt6/dist/kernel_aarch64_dot_config", H + "/gt6_work/kleaf/out/gt6/dist/gt6_aarch64_dot_config"], capture_output=True, text=True); print("# STM32 options: exit %d\n%s" % (r.returncode, r.stdout.replace(H, "~")))
print("## 3 exact names in the modules")
for d in ("gki_gt6/dist", "gt6/dist"):
    kos = sorted(glob.glob(H + "/gt6_work/kleaf/out/" + d + "/*.ko")); hit = 0
    for k in kos:
        for l in run(B + "llvm-nm", k).stdout.splitlines():
            if l.split()[-1] in names: hit += 1; print(d, os.path.basename(k), l, sep="\t")
    print("# %s: %d modules, %d symbols with an exact name" % (d, len(kos), hit))
