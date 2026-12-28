#!/usr/bin/env python3
"""Print the CONFIG symbols that differ between two .config files.

Usage: symdiff.py OLD NEW
One row per symbol: name, old value, new value ("n" = is not set, "absent" = not in the file).
"""
import re
import sys

SET = re.compile(r"^(CONFIG_[A-Za-z0-9_]+)=(.*)$")
UNSET = re.compile(r"^# (CONFIG_[A-Za-z0-9_]+) is not set$")


def parse(path):
    vals = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.rstrip("\n")
            m = SET.match(line)
            if m:
                vals[m.group(1)] = m.group(2)
                continue
            m = UNSET.match(line)
            if m:
                vals[m.group(1)] = "n"
    return vals


def main(argv):
    old, new = parse(argv[1]), parse(argv[2])
    for sym in sorted(set(old) | set(new)):
        a, b = old.get(sym, "absent"), new.get(sym, "absent")
        if a != b:
            print("%s\t%s\t%s" % (sym, a, b))
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
