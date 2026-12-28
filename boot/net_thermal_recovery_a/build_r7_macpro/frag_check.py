#!/usr/bin/env python3
"""Compare each item of the config fragments with a final .config.

Usage: frag_check.py CONFIG FRAGMENT [FRAGMENT ...]
A later fragment overrides an earlier one (merge_config.sh order).
Prints one row per item: symbol, requested value, final value, EQ or DIFF.
"""
import re
import sys

SET_RE = re.compile(r"^(CONFIG_[A-Za-z0-9_]+)=(.*)$")
UNSET_RE = re.compile(r"^# (CONFIG_[A-Za-z0-9_]+) is not set$")


def parse(path):
    vals = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.rstrip("\n")
            m = SET_RE.match(line)
            if m:
                vals[m.group(1)] = m.group(2)
                continue
            m = UNSET_RE.match(line)
            if m:
                vals[m.group(1)] = "n"
    return vals


def main(argv):
    final = parse(argv[1])
    req = {}
    for frag in argv[2:]:
        req.update(parse(frag))
    ndiff = 0
    for sym in sorted(req):
        want = req[sym]
        got = final.get(sym, "absent")
        ok = want == got or (want == "n" and got == "absent")
        if not ok:
            ndiff += 1
        print("%s\t%s\t%s\t%s" % (sym, want, got, "EQ" if ok else "DIFF"))
    print("# %d items, %d DIFF" % (len(req), ndiff), file=sys.stderr)
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
