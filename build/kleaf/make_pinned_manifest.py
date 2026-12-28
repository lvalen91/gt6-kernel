#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Make the pinned repo manifest of the GT6 Kleaf workspace.

The kernel manifest (kernel/manifest, branch common-android17-6.18) gives a
branch for each project. The kernel superproject (kernel/superproject, same
branch) records the exact commit of each project. This script reads
default.xml at one manifest commit and the gitlinks of one superproject
commit. It writes a manifest in which each project has revision=<commit>,
upstream=<branch> and dest-branch=<branch>, the same form as
"repo manifest -r". It removes the <superproject> element, so that repo
uses the pinned commits and not the superproject head.

Usage:
  make_pinned_manifest.py --manifest-git DIR --manifest-commit SHA \
      --superproject-git DIR --superproject-commit SHA -o OUT.xml
"""
import argparse
import subprocess
import sys
import xml.etree.ElementTree as ET


def git(repo, *args):
    return subprocess.run(["git", "-C", repo, *args], check=True,
                          capture_output=True, text=True).stdout


def gitlinks(repo, commit):
    links = {}
    for line in git(repo, "ls-tree", "-r", commit).splitlines():
        meta, path = line.split("\t", 1)
        _mode, kind, sha = meta.split()
        if kind == "commit":
            links[path] = sha
    return links


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--manifest-git", required=True)
    ap.add_argument("--manifest-commit", required=True)
    ap.add_argument("--superproject-git", required=True)
    ap.add_argument("--superproject-commit", required=True)
    ap.add_argument("-o", "--output", required=True)
    args = ap.parse_args()

    manifest_sha = git(args.manifest_git, "rev-parse",
                       args.manifest_commit + "^{commit}").strip()
    super_sha = git(args.superproject_git, "rev-parse",
                    args.superproject_commit + "^{commit}").strip()
    text = git(args.manifest_git, "show", manifest_sha + ":default.xml")
    parser = ET.XMLParser(target=ET.TreeBuilder(insert_comments=True))
    root = ET.fromstring(text, parser=parser)

    default = root.find("default")
    default_rev = default.get("revision") if default is not None else None
    for sp in root.findall("superproject"):
        root.remove(sp)

    links = gitlinks(args.superproject_git, super_sha)
    missing = []
    seen = set()
    for proj in root.findall("project"):
        path = proj.get("path") or proj.get("name")
        seen.add(path)
        sha = links.get(path)
        if sha is None:
            missing.append(path)
            continue
        branch = proj.get("revision") or default_rev
        proj.set("revision", sha)
        proj.set("upstream", branch)
        proj.set("dest-branch", branch)

    extra = sorted(set(links) - seen)
    if missing:
        print("ERROR: no superproject commit for: " + " ".join(missing),
              file=sys.stderr)
        return 1
    if extra:
        print("ERROR: superproject gitlinks not in the manifest: " +
              " ".join(extra), file=sys.stderr)
        return 1

    root.insert(0, ET.Comment(
        " GT6 pinned Kleaf manifest. Source: kernel/manifest " +
        manifest_sha + " default.xml (branch common-android17-6.18); "
        "revisions from kernel/superproject " + super_sha +
        ". Made by build/kleaf/make_pinned_manifest.py. "))
    ET.indent(root, space="  ")
    body = ET.tostring(root, encoding="unicode")
    with open(args.output, "w", encoding="utf-8") as out:
        out.write('<?xml version="1.0" encoding="UTF-8"?>\n')
        out.write(body)
        out.write("\n")
    print("projects pinned: %d" % len(seen))
    return 0


if __name__ == "__main__":
    sys.exit(main())
