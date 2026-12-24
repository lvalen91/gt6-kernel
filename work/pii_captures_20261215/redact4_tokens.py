# SPDX-License-Identifier: GPL-2.0-only
"""Round 4 (owner 2026-12-23): remove the Play Store experiment-flag tokens.

Reads the tokens from the "experiment flags from file [<token>]" lines,
removes every occurrence of each token from the given files, and writes
file, line and count (never the value) to stdout as TSV.
"""
import re
import sys

PAT = re.compile(r"experiment flags from file \[([A-Za-z0-9_-]{43})\]")


def main(root, listfile):
    files = [f for f in open(listfile).read().split("\0") if f]
    tokens = set()
    for f in files:
        try:
            with open(f"{root}/{f}", encoding="utf-8", errors="surrogateescape") as h:
                for line in h:
                    tokens.update(PAT.findall(line))
        except (IsADirectoryError, FileNotFoundError):
            pass
    print(f"#tokens\t{len(tokens)}")
    for f in files:
        p = f"{root}/{f}"
        try:
            with open(p, encoding="utf-8", errors="surrogateescape") as h:
                lines = h.readlines()
        except (IsADirectoryError, FileNotFoundError):
            continue
        changed = False
        for i, line in enumerate(lines):
            n = sum(line.count(t) for t in tokens)
            if n:
                for t in tokens:
                    line = line.replace(t, "")
                lines[i] = line
                changed = True
                print(f"{f}\t{i + 1}\tACCOUNT-HASH\t{n}")
        if changed:
            with open(p, "w", encoding="utf-8", errors="surrogateescape") as h:
                h.writelines(lines)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
