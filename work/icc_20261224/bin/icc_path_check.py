#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Path check for proposed interconnects properties (round 7, R02).

Usage: icc_path_check.py <sm6125.c> <src node> <dst node> [<src> <dst> ...]
Node names are the .name strings of sm6125.c. The script does a breadth-first
search over the .links arrays, as the interconnect core path_find() does, and
prints the path or "NO PATH". Exit 0 = every pair has a path.
"""
import collections
import re
import sys

src = open(sys.argv[1]).read()
links = {}
for m in re.finditer(r"static const u16 (\w+)\[\] = \{(.*?)\};", src, re.S):
	links[m.group(1)] = re.findall(r"\b(SM6125_[A-Z0-9_]+)\b", m.group(2))
name_of_id = {}
adj = {}
for m in re.finditer(r"static struct qcom_icc_node (\w+) = \{(.*?)\n\};", src, re.S):
	body = m.group(2)
	name = re.search(r'\.name = "([^"]+)"', body).group(1)
	nid = re.search(r"\.id = (SM6125_[A-Z0-9_]+),", body).group(1)
	name_of_id[nid] = name
	ll = re.search(r"\.links = (\w+),", body)
	adj[name] = links[ll.group(1)] if ll else []
adj = {n: [name_of_id[t] for t in ts] for n, ts in adj.items()}
rc = 0
pairs = sys.argv[2:]
for a, b in zip(pairs[0::2], pairs[1::2]):
	prev = {a: None}
	q = collections.deque([a])
	while q:
		n = q.popleft()
		if n == b:
			break
		for t in adj.get(n, []):
			if t not in prev:
				prev[t] = n
				q.append(t)
	if b not in prev:
		print(f"{a} -> {b}: NO PATH")
		rc = 1
		continue
	path = [b]
	while prev[path[-1]] is not None:
		path.append(prev[path[-1]])
	print(f"{a} -> {b}: " + " > ".join(reversed(path)))
sys.exit(rc)
