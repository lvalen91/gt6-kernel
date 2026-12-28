#!/usr/bin/env python3
"""Compare QEMU console logs of two rounds after removal of the timestamps.

Usage: qemu_compare.py DIR_OLD PREFIX_OLD DIR_NEW PREFIX_NEW
For each test: line counts, lines only in the old log, lines only in the new log
(as sorted multisets, so that a changed line order is not a difference).
"""
import collections
import os
import re
import sys

TESTS = ["bcb_net", "dummyhcd_gadget", "gadget_noudc", "restart_sbin_reboot",
         "restart_sigterm", "restart_gt6_reboot"]
TS = re.compile(r"^\[\s*\d+\.\d+\]\s?")
BAD = re.compile(r"Kernel panic|Oops|BUG:|WARNING: CPU|Call trace")


def load(path):
    with open(path, encoding="utf-8", errors="replace") as f:
        return [TS.sub("", l.rstrip("\n")) for l in f]


def main(argv):
    d_old, p_old, d_new, p_new = argv[1:5]
    for t in TESTS:
        a = load(os.path.join(d_old, "qemu_%s_%s.log" % (p_old, t)))
        b = load(os.path.join(d_new, "qemu_%s_%s.log" % (p_new, t)))
        ca, cb = collections.Counter(a), collections.Counter(b)
        only_a = sorted((ca - cb).elements())
        only_b = sorted((cb - ca).elements())
        bad = [l for l in b if BAD.search(l)]
        print("=== %s: lines %d -> %d; only old %d; only new %d; panic/Oops/BUG/WARNING/Call trace in new: %d"
              % (t, len(a), len(b), len(only_a), len(only_b), len(bad)))
        for l in only_a:
            print("-\t" + l)
        for l in only_b:
            print("+\t" + l)
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
