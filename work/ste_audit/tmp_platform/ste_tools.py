#!/usr/bin/env python3
"""STE audit tools for re/platform/*.tsv.

  dump     FOLDER_OR_FILE...      print editable prose cells with line/col ids
  apply    FOLDER...              rebuild the named folders from orig/ + edits/*.tsv
  validate [FOLDER...]            compare orig/ with the live files (exit 1 on any FAILED)
  log      OUT.tsv                write the change log for all edits (orig vs live)

Edit file format (edits/<name>.tsv), tab separated, header line required:
  file  line  row_id  col  new  rule  flag
  file   = path relative to re/platform (e.g. 01_i2c_pmic/method.tsv)
  line   = 1-based line number (line 1 = header, never edit)
  row_id = exact text of column 1 of that line (safety check)
  col    = 1-based column number
  new    = full new cell text (no tab, no newline)
  rule   = rule(s) applied, e.g. "S1 word: via->through; S6 split >25 words"
  flag   = empty or "meaning-check"
"""
import collections, glob, os, re, sys

PLAT = "/Volumes/stuff/projects/GT6-Kernel/re/platform"
TMP = os.path.dirname(os.path.abspath(__file__))
ORIG = os.path.join(TMP, "orig")
EDITS = os.path.join(TMP, "edits")

TOKEN_RE = re.compile(r"[0-9a-fA-Fx]{3,}|[A-Za-z0-9_./-]+\.(?:c|h|dts|dtsi|tsv|txt|img|efi|so|xml|yaml):[0-9]+")
LABELS = ["RAW", "RUNTIME", "DOC", "CALC", "INFERENCE", "UNKNOWN", "NOT RUN", "FAILED", "CONFIRMED", "REFUTED"]
LABEL_RE = re.compile(r"\b(" + "|".join(re.escape(l) for l in LABELS) + r")\b")
QUOTE_RE = re.compile(r'"[^"]*"|`[^`]*`')
PROSE_RE = re.compile(r"[A-Za-z]{2,}[,;:]? +\(?[A-Za-z]{2,}")


def frozen_col(header, fname):
    h = header.strip().lower()
    base = os.path.basename(fname)
    if h.startswith(("command", "exit", "output", "label", "sha256", "file:line", "node_path", "cell-id",
                     "pas-id", "size", "base", "end (calc)", "line", "node text", "kind", "result",
                     "vote type", "ratiometric", "depends_on")):
        return True
    if base == "dt_nodes.tsv" and fname.startswith("01_") and h in ("property", "value"):
        return True
    if base == "consumers.tsv" and h == "status":
        return True
    return False


def read_rows(path):
    with open(path, encoding="utf-8", newline="") as f:
        data = f.read()
    lines = data.split("\n")
    trailing = lines and lines[-1] == ""
    if trailing:
        lines = lines[:-1]
    return [l.split("\t") for l in lines], trailing


def write_rows(path, rows, trailing):
    data = "\n".join("\t".join(r) for r in rows) + ("\n" if trailing else "")
    with open(path, "w", encoding="utf-8", newline="") as f:
        f.write(data)


def rel_files(args):
    out = []
    for a in args or sorted(os.listdir(ORIG)):
        a = a.rstrip("/")
        if a.endswith(".tsv"):
            out.append(a)
        else:
            out += sorted(os.path.relpath(p, ORIG) for p in glob.glob(os.path.join(ORIG, a, "*.tsv")))
    return out


def line_frozen(rel, rows, i, c):
    hdr = rows[0][c]
    if c == 0:
        return hdr.strip().lower() != "claim"
    if frozen_col(hdr, rel):
        return True
    # LINE rows in upstream_618.tsv: content is DT source text
    if os.path.basename(rel) == "upstream_618.tsv" and len(rows[i]) > 1 and rows[i][1].strip() == "LINE":
        return True
    return False


def cmd_dump(args):
    for rel in rel_files(args):
        rows, _ = read_rows(os.path.join(ORIG, rel))
        print(f"### FILE {rel}  ({len(rows)} lines)")
        print("    columns: " + " | ".join(f"C{c+1}={h}{' [FROZEN]' if frozen_col(h, rel) else ''}" for c, h in enumerate(rows[0])))
        for i in range(1, len(rows)):
            cells = []
            for c, v in enumerate(rows[i]):
                if line_frozen(rel, rows, i, c):
                    continue
                if PROSE_RE.search(v):
                    cells.append((c, v))
            if cells:
                print(f"L{i+1}\tid={rows[i][0]}")
                for c, v in cells:
                    print(f"  C{c+1}\t{v}")


def load_edits():
    edits = {}
    problems = []
    for ef in sorted(glob.glob(os.path.join(EDITS, "*.tsv"))):
        with open(ef, encoding="utf-8") as f:
            lines = f.read().split("\n")
        for n, l in enumerate(lines[1:], 2):
            if not l.strip():
                continue
            p = l.split("\t")
            if len(p) == 6:
                p.append("")
            if len(p) != 7:
                problems.append(f"{os.path.basename(ef)}:{n}: expected 7 fields, got {len(p)}")
                continue
            rel, line, rid, col, new, rule, flag = p
            key = (rel, int(line), int(col))
            if key in edits:
                problems.append(f"{os.path.basename(ef)}:{n}: duplicate edit {key}")
            edits[key] = dict(rid=rid, new=new, rule=rule, flag=flag.strip(), src=f"{os.path.basename(ef)}:{n}")
    return edits, problems


def cmd_apply(args):
    edits, problems = load_edits()
    files = set(rel_files(args))
    applied = 0
    for rel in sorted(files):
        rows, trailing = read_rows(os.path.join(ORIG, rel))
        for (erel, line, col), e in edits.items():
            if erel != rel:
                continue
            i, c = line - 1, col - 1
            if i < 1 or i >= len(rows) or c < 0 or c >= len(rows[i]):
                problems.append(f"{e['src']}: {rel} L{line} C{col} out of range")
                continue
            if rows[i][0] != e["rid"]:
                problems.append(f"{e['src']}: {rel} L{line} row id mismatch: file has {rows[i][0]!r}, edit has {e['rid']!r}")
                continue
            if line_frozen(rel, rows, i, c):
                problems.append(f"{e['src']}: {rel} L{line} C{col} is a FROZEN column ({rows[0][c]})")
                continue
            if "\t" in e["new"] or "\n" in e["new"] or "\r" in e["new"]:
                problems.append(f"{e['src']}: tab/newline in new text")
                continue
            if e["new"] == rows[i][c]:
                problems.append(f"{e['src']}: {rel} L{line} C{col} new text equals old text (no-op)")
                continue
            rows[i][c] = e["new"]
            applied += 1
        write_rows(os.path.join(PLAT, rel), rows, trailing)
    unknown = [k for k in edits if k[0] not in set(rel_files(None))]
    for k in unknown:
        problems.append(f"{edits[k]['src']}: unknown file {k[0]}")
    print(f"apply: files written={len(files)} edits applied={applied}")
    for p in problems:
        print("PROBLEM:", p)
    return 1 if problems else 0


def cmd_validate(args):
    fails = 0
    checked = 0
    for rel in rel_files(args):
        orows, otr = read_rows(os.path.join(ORIG, rel))
        nrows, ntr = read_rows(os.path.join(PLAT, rel))
        checked += 1
        msgs = []
        if len(orows) != len(nrows) or otr != ntr:
            msgs.append(f"row count {len(orows)} -> {len(nrows)} (trailing newline {otr}->{ntr})")
        else:
            for i, (o, n) in enumerate(zip(orows, nrows)):
                if len(o) != len(n):
                    msgs.append(f"L{i+1}: column count {len(o)} -> {len(n)}")
                    continue
                if i == 0:
                    if o != n:
                        msgs.append("header changed")
                    continue
                if o[0] != n[0] and orows[0][0].strip().lower() != "claim":
                    msgs.append(f"L{i+1}: row id changed {o[0]!r} -> {n[0]!r}")
                for c, (ov, nv) in enumerate(zip(o, n)):
                    if ov == nv:
                        continue
                    if line_frozen(rel, orows, i, c):
                        msgs.append(f"L{i+1} C{c+1}: FROZEN column changed")
                    # per-cell: tokens that contain a digit (numbers, hex, file:line)
                    ot = collections.Counter(t for t in TOKEN_RE.findall(ov) if re.search(r"\d", t))
                    nt = collections.Counter(t for t in TOKEN_RE.findall(nv) if re.search(r"\d", t))
                    lost = ot - nt
                    if lost:
                        msgs.append(f"L{i+1} C{c+1}: lost numeric/hex tokens {dict(lost)}")
                    od = collections.Counter(re.findall(r"\d+", ov))
                    nd = collections.Counter(re.findall(r"\d+", nv))
                    if od - nd:
                        msgs.append(f"L{i+1} C{c+1}: lost digit runs {dict(od - nd)}")
                    ol = collections.Counter(LABEL_RE.findall(ov))
                    nl = collections.Counter(LABEL_RE.findall(nv))
                    if ol != nl:
                        msgs.append(f"L{i+1} C{c+1}: label words changed {dict(ol)} -> {dict(nl)}")
                    for q in QUOTE_RE.findall(ov):
                        if q not in nv:
                            msgs.append(f"L{i+1} C{c+1}: quoted text lost {q}")
                    opaths = set(re.findall(r"[A-Za-z0-9_.-]*/[A-Za-z0-9_./-]+|[A-Za-z0-9_-]+\.[a-z]{1,5}\b", ov))
                    for pth in opaths:
                        pth = pth.rstrip(".")
                        if pth.lower() in ("e.g", "i.e") or "/" not in pth and not re.search(r"\.(c|h|dts|dtsi|tsv|txt|img|efi|so|xml|yaml|mbn|mdt|b\d\d|bin|elf|map|config|py|out|md|ko|sh|log|json)$", pth):
                            continue
                        if pth not in nv:
                            msgs.append(f"L{i+1} C{c+1}: path/file name lost {pth}")
        # file level: required token check (every token of old file present in new file)
        with open(os.path.join(ORIG, rel), encoding="utf-8") as f:
            od = f.read()
        with open(os.path.join(PLAT, rel), encoding="utf-8") as f:
            nd = f.read()
        otoks = set(m.group(0) for m in TOKEN_RE.finditer(od))
        ntoks = set(m.group(0) for m in TOKEN_RE.finditer(nd))
        lost = sorted(otoks - ntoks)
        if lost:
            msgs.append(f"file-level token loss: {lost}")
        if msgs:
            fails += 1
            for m in msgs:
                print(f"FAILED {rel}: {m}")
    print(f"validate: files checked={checked} files FAILED={fails}")
    return 1 if fails else 0


def cmd_log(args):
    out = args[0]
    edits, _ = load_edits()
    n = 0
    with open(out, "w", encoding="utf-8") as f:
        f.write("file\trow id\tcolumn\told text\tnew text\trule applied\n")
        for (rel, line, col) in sorted(edits):
            e = edits[(rel, line, col)]
            orows, _ = read_rows(os.path.join(ORIG, rel))
            nrows, _ = read_rows(os.path.join(PLAT, rel))
            old, new = orows[line - 1][col - 1], nrows[line - 1][col - 1]
            if old == new:
                continue
            rule = e["rule"] + ("; meaning-check" if e["flag"] == "meaning-check" else "")
            rid = f"line {line}" if orows[0][0].strip().lower() == "claim" else f"{orows[line-1][0]} (line {line})"
            f.write(f"re/platform/{rel}\t{rid}\tC{col} {orows[0][col-1]}\t{old}\t{new}\t{rule}\n")
            n += 1
    print(f"log: rows written={n}")
    return 0


if __name__ == "__main__":
    cmd, rest = sys.argv[1], sys.argv[2:]
    sys.exit({"dump": cmd_dump, "apply": cmd_apply, "validate": cmd_validate, "log": cmd_log}[cmd](rest) or 0)
