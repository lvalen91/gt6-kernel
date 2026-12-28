#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Compare the exports of two GKI vmlinux builds (plain GKI and GT6 GKI).

Checks:
  1. vmlinux.symvers: GT6 exports = plain exports + the symbols of the GT6
     symbol list that no plain GKI file (vmlinux or module) exports - the
     symbols that REMOVED_PATCH deletes from the ACK symbol lists (D73).
  2. vmlinux.symvers: the CRC of each common export is equal.
  3. llvm-nm __ksymtab_* entries of vmlinux: the same result as check 1.
  4. llvm-nm defined symbols of vmlinux, without the export bookkeeping
     symbols (__ksymtab_, __kstrtab_, __kstrtabns_, __crc_, __flags_,
     __export_symbol_) and the linker veneers (__CortexA53843419_). An added
     symbol is FAIL. Removed symbols are REVIEW: OUT.tsv.removed lists them.

Usage: check_exports.py LLVM_NM PLAIN_DIST GT6_DIST SYMBOL_LIST REMOVED_PATCH OUT.tsv
  A DIST folder must hold vmlinux, vmlinux.symvers and
  kernel_aarch64_Module.symvers.
Exit status: 0 if all checks pass, 1 if a check fails, 2 on a usage error,
3 if no check fails and removed symbols need a review.
"""
import os
import re
import subprocess
import sys

SKIP = re.compile(r"^(__ksymtab_|__kstrtab_|__kstrtabns_|__crc_|__flags_|"
                  r"__export_symbol_|__CortexA53843419_)")


def symvers(path):
    out = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            cols = line.rstrip("\n").split("\t")
            if len(cols) >= 4:
                out[cols[1]] = (cols[0], cols[3])
    return out


def nm(llvm_nm, path):
    res = subprocess.run([llvm_nm, "--defined-only", path], check=True,
                         capture_output=True, text=True).stdout
    names = set()
    for line in res.splitlines():
        parts = line.split()
        if len(parts) >= 3:
            names.add(parts[2])
    return names


def symbol_list(path):
    out = set()
    with open(path, encoding="utf-8") as f:
        for line in f:
            if line.startswith("  ") and line.strip():
                out.add(line.strip())
    return out


def patch_deletions(path):
    with open(path, encoding="utf-8") as f:
        return {line[1:].strip() for line in f if line.startswith("-  ")}


def main(argv):
    if len(argv) != 7:
        print(__doc__, file=sys.stderr)
        return 2
    llvm_nm, plain, gt6, list_path, patch_path, out_path = argv[1:]
    sv_p = symvers(os.path.join(plain, "vmlinux.symvers"))
    sv_g = symvers(os.path.join(gt6, "vmlinux.symvers"))
    sv_all = symvers(os.path.join(plain, "kernel_aarch64_Module.symvers"))
    lst = symbol_list(list_path)
    expect_removed = sorted(patch_deletions(patch_path))
    rows = []
    ok = True

    added = sorted(set(sv_g) - set(sv_p))
    removed = sorted(set(sv_p) - set(sv_g))
    expect = sorted(lst - set(sv_p) - set(sv_all))
    c1 = added == expect and removed == expect_removed
    ok &= c1
    rows.append(("1 vmlinux.symvers exports", "PASS" if c1 else "FAIL",
                 "plain=%d gt6=%d added=%d removed=%d expected added=%d removed=%d" %
                 (len(sv_p), len(sv_g), len(added), len(removed), len(expect),
                  len(expect_removed)),
                 "added: " + " ".join(added) + "; removed: " + " ".join(removed)))

    crc_diff = sorted(s for s in set(sv_p) & set(sv_g) if sv_p[s] != sv_g[s])
    c2 = not crc_diff
    ok &= c2
    rows.append(("2 CRC and export type of common exports", "PASS" if c2 else "FAIL",
                 "common=%d different=%d" % (len(set(sv_p) & set(sv_g)), len(crc_diff)),
                 " ".join(crc_diff[:50])))

    nm_p = nm(llvm_nm, os.path.join(plain, "vmlinux"))
    nm_g = nm(llvm_nm, os.path.join(gt6, "vmlinux"))
    ks_p = {s[len("__ksymtab_"):] for s in nm_p if s.startswith("__ksymtab_")}
    ks_g = {s[len("__ksymtab_"):] for s in nm_g if s.startswith("__ksymtab_")}
    k_added = sorted(ks_g - ks_p)
    k_removed = sorted(ks_p - ks_g)
    c3 = k_added == expect and k_removed == expect_removed and ks_p == set(sv_p) and ks_g == set(sv_g)
    ok &= c3
    rows.append(("3 vmlinux __ksymtab_ entries (llvm-nm)", "PASS" if c3 else "FAIL",
                 "plain=%d gt6=%d added=%d removed=%d ksymtab==symvers plain=%s gt6=%s" %
                 (len(ks_p), len(ks_g), len(k_added), len(k_removed),
                  ks_p == set(sv_p), ks_g == set(sv_g)),
                 "added: " + " ".join(k_added) + "; removed: " + " ".join(k_removed)))

    d_p = {s for s in nm_p if not SKIP.match(s)}
    d_g = {s for s in nm_g if not SKIP.match(s)}
    d_added = sorted(d_g - d_p)
    d_removed = sorted(d_p - d_g)
    ok &= not d_added
    review = bool(d_removed)
    with open(out_path + ".removed", "w", encoding="utf-8") as out:
        out.write("".join(s + "\n" for s in d_removed))
    rows.append(("4 vmlinux defined symbols without export bookkeeping",
                 "FAIL" if d_added else "REVIEW" if review else "PASS",
                 "plain=%d gt6=%d added=%d removed=%d" %
                 (len(d_p), len(d_g), len(d_added), len(d_removed)),
                 "added: " + " ".join(d_added) + "; removed: see " +
                 os.path.basename(out_path) + ".removed"))

    with open(out_path, "w", encoding="utf-8") as out:
        out.write("check\tresult\tcounts\tdetail\n")
        for r in rows:
            out.write("\t".join(r) + "\n")
    for r in rows:
        print("\t".join(r[:3]))
    return 1 if not ok else 3 if review else 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
