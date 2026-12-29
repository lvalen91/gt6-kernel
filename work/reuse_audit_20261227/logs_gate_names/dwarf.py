# dwarf.py ELF NAMES...: each DWARF entry (function, variable) with an exact
# name of the lists: compile unit, tag, declaration file:line, address
import subprocess, sys, os, re, struct
elf = sys.argv[1]; names = []
for f in sys.argv[2:]: names += open(f).read().split()
B = os.path.expanduser("~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin/")
base = sorted({n.split(".")[0] for n in names})
suff = sorted({n.split(".")[1] for n in names if "." in n})
r = subprocess.run([B + "llvm-dwarfdump", "--show-parents"] + ["--name=" + n for n in base] + [elf], capture_output=True, text=True)
print("# llvm-dwarfdump exit %d %s" % (r.returncode, r.stderr[:200]))
cu = ""; ent = None; out = []
for l in r.stdout.splitlines():
    m = re.match(r"0x[0-9a-f]+:(\s*)(DW_TAG_\S+|NULL)", l)
    if m: ent = {"tag": m[2]}; out.append(ent); continue
    m = re.match(r"\s+(DW_AT_\S+)\s+\((.*)\)\s*$", l)
    if m and ent is not None: ent.setdefault(m[1], m[2].strip('"'))
cur = ""
short = lambda p: re.sub(r"^.*?/common/", "", p)
seen = set()
print("name\ttag\tdeclared at\tcompile unit\tlow_pc or location\tdeclaration only\tinline")
for e in out:
    if e["tag"] == "DW_TAG_compile_unit": cur = short(e.get("DW_AT_name", "?")); continue
    n = e.get("DW_AT_name", "")
    if n in base:
        row = (n, e["tag"], "%s:%s" % (short(e.get("DW_AT_decl_file", "?")), e.get("DW_AT_decl_line", "?")), cur,
               e.get("DW_AT_low_pc", e.get("DW_AT_location", "-")), "yes" if "DW_AT_declaration" in e else "no", e.get("DW_AT_inline", "-"))
        if row not in seen: seen.add(row); print(*row, sep="\t")
