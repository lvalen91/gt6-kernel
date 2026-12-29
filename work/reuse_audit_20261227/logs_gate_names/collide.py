# collide.py NAMES...: each exact name (without a compiler suffix) as a word in
# all files of ACK 58e1a36bc54c, outside fs/fuse and kernel/bpf
import subprocess, sys, os, re, collections
G = os.path.expanduser("~/gt6-gki-study/ack"); C = "58e1a36bc54cdd07a88ad6196c92340ba2797a9f"
names = []
for f in sys.argv[1:]: names += open(f).read().split()
def base(n):
    n = n.split(".")[0]
    for p in ("__kcfi_typeid_", "__TRACE_SYSTEM_", "TRACE_SYSTEM_"):
        if n.startswith(p): n = n[len(p):]
    return n
words = {}
for n in names: words.setdefault(base(n), []).append(n); words.setdefault(n.split(".")[0], []).append(n)
def grep(*a):
    r = subprocess.run(["git", "-C", G, "grep", *a], capture_output=True, text=True); return r.returncode, r.stdout.splitlines(), r.stderr.strip()
pat = [x for w in sorted(words) for x in ("-e", w)]
rc, inn, e = grep("-nIwF", *pat, C, "--", "fs/fuse", "kernel/bpf"); print("# control, inside fs/fuse and kernel/bpf: exit %d, %d lines %s" % (rc, len(inn), e))
rc, out, e = grep("-nIwF", *pat, C, "--", ".", ":!fs/fuse", ":!kernel/bpf"); print("# outside: exit %d, %d lines %s" % (rc, len(out), e))
hit = collections.defaultdict(list)
for l in out:
    _, p, ln, t = l.split(":", 3)
    for w in set(re.findall(r"\w+", t)) & set(words): hit[w].append("%s:%s: %s" % (p, ln, t.strip()[:150]))
for w in sorted(hit):
    for h in hit[w]: print(w, h, sep="\t")
print("# words with no line outside: %d of %d" % (len(set(words) - set(hit)), len(words)))
print("## token pasting: a fuse word as a macro argument, outside fs/fuse and kernel/bpf")
rc, o, e = grep("-nIE", r"\b[A-Za-z_]+\(\s*[^()]*\bfuse(_[a-z0-9_]+)?\s*[,)]", C, "--", "*.c", "*.h", "*.S", "*.rs", ":!fs/fuse", ":!kernel/bpf", ":!tools"); print("# exit %d, %d lines %s" % (rc, len(o), e))
for l in o: print(l.split(":", 1)[1][:200])
