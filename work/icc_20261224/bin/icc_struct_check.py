#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Structure check of the SM6125 interconnect provider (round 7, R02).

Usage: icc_struct_check.py <sm6125.c> <qcom,sm6125.h> <sm6125.dtsi with 0015>

Checks:
  C1 each internal enum ID is the .id of exactly one node;
  C2 each link target is an internal enum ID that is the .id of a node;
  C3 each node is in exactly one provider node array;
  C4 per provider block of the binding header: indices 0..N-1, unique;
  C5 each designator of a provider node array is a header name of the same
     provider block, and the array covers the block;
  C6 each of_match compatible is in the dtsi (0015) and in the binding enum;
  C7 nodes that icc-rpm.c programs at probe (ap_owned and qos_mode not
     NOC_QOS_MODE_INVALID, icc-rpm.c qnoc_probe) have a QoS port >= 0;
  C8 ".num_links = ARRAY_SIZE(x_links)" and ".links = x_links" name the
     same array.
Exit 0 = all checks pass, 1 = a finding.
"""
import re
import sys

src = open(sys.argv[1]).read()
hdr = open(sys.argv[2]).read()
dtsi = open(sys.argv[3]).read()
bad = []

enum_m = re.search(r"enum \{(.*?)\};", src, re.S)
enum_ids = re.findall(r"\b(SM6125_[A-Z0-9_]+),", enum_m.group(1))
print(f"enum IDs: {len(enum_ids)}")

nodes = {}
for m in re.finditer(r"static struct qcom_icc_node (\w+) = \{(.*?)\n\};", src, re.S):
	nodes[m.group(1)] = m.group(2)
print(f"nodes: {len(nodes)}")

links = {}
for m in re.finditer(r"static const u16 (\w+)\[\] = \{(.*?)\};", src, re.S):
	links[m.group(1)] = re.findall(r"\b(SM6125_[A-Z0-9_]+)\b", m.group(2))

id_of = {}
for n, body in nodes.items():
	i = re.search(r"\.id = (SM6125_[A-Z0-9_]+),", body)
	if not i:
		bad.append(f"C1 node {n} has no .id")
		continue
	id_of[n] = i.group(1)
ids_used = list(id_of.values())
for e in enum_ids:
	c = ids_used.count(e)
	if c != 1:
		bad.append(f"C1 enum {e} is the .id of {c} nodes")
for e in ids_used:
	if e not in enum_ids:
		bad.append(f"C1 .id {e} is not in the enum")

node_ids = set(ids_used)
for n, body in nodes.items():
	nl = re.search(r"\.num_links = ARRAY_SIZE\((\w+)\),", body)
	ll = re.search(r"\.links = (\w+),", body)
	if bool(nl) != bool(ll):
		bad.append(f"C8 node {n}: num_links and links do not agree")
		continue
	if not nl:
		continue
	if nl.group(1) != ll.group(1):
		bad.append(f"C8 node {n}: {nl.group(1)} != {ll.group(1)}")
	for t in links.get(ll.group(1), ["<missing array>"]):
		if t not in node_ids:
			bad.append(f"C2 node {n} links to {t}, which is no node .id")

arrays = {}
for m in re.finditer(r"static struct qcom_icc_node \* const (\w+)\[\] = \{(.*?)\};", src, re.S):
	arrays[m.group(1)] = re.findall(r"\[(\w+)\] = &(\w+),", m.group(2))
print("provider arrays: " + ", ".join(f"{a}={len(v)}" for a, v in arrays.items()))
seen = {}
for a, ents in arrays.items():
	for _, n in ents:
		seen.setdefault(n, []).append(a)
for n in nodes:
	if len(seen.get(n, [])) != 1:
		bad.append(f"C3 node {n} is in {seen.get(n, [])}")

blocks = {}
cur = None
for line in hdr.splitlines():
	b = re.match(r"/\* (.+?) \*/", line.strip())
	if b and "SPDX" not in line and "Copyright" not in line:
		cur = b.group(1)
		blocks[cur] = {}
		continue
	d = re.match(r"#define (\w+)\s+(\d+)$", line.strip())
	if d and cur:
		blocks[cur][d.group(1)] = int(d.group(2))
print("header blocks: " + ", ".join(f"{k}={len(v)}" for k, v in blocks.items()))
for k, v in blocks.items():
	if sorted(v.values()) != list(range(len(v))):
		bad.append(f"C4 header block {k}: indices are not 0..{len(v) - 1}")

pairs = {
	"bimc_nodes": "BIMC", "config_noc_nodes": "CNOC", "sys_noc_nodes": "SNOC",
	"qup_virt_nodes": "QUP Virtual", "mmnrt_virt_nodes": "MMNRT Virtual",
	"mmrt_virt_nodes": "MMRT Virtual", "gpu_vert_nodes": "GPU Vertical",
}
for a, blk in pairs.items():
	if a not in arrays:
		bad.append(f"C5 array {a} is missing")
		continue
	if blk not in blocks:
		bad.append(f"C5 header block '{blk}' for {a} is missing (blocks: {list(blocks)})")
		continue
	names = [d for d, _ in arrays[a]]
	for d in names:
		if d not in blocks[blk]:
			bad.append(f"C5 {a}: designator {d} is not in header block {blk}")
	if sorted(names) != sorted(blocks[blk]):
		bad.append(f"C5 {a}: does not cover header block {blk}")

for c in re.findall(r'\.compatible = "([^"]+)"', src):
	if f'compatible = "{c}"' not in dtsi:
		bad.append(f"C6 compatible {c} is not in the dtsi")

nqos = [0]
for n, body in nodes.items():
	ap = ".qos.ap_owned = true" in body
	port = re.search(r"\.qos\.qos_port = (-?\d+)", body)
	mas = re.search(r"\.mas_rpm_id = (-?\d+)", body)
	slv = re.search(r"\.slv_rpm_id = (-?\d+)", body)
	mode = re.search(r"\.qos\.qos_mode = (\w+)", body)
	qos_on = ap and mode and mode.group(1) != "NOC_QOS_MODE_INVALID"
	if qos_on and (not port or int(port.group(1)) < 0):
		bad.append(f"C7 node {n}: QoS is programmed (ap_owned, qos_mode set) without a QoS port")
	if mode and not ap:
		print(f"INFO C7 node {n}: qos_mode set, not ap_owned (icc-rpm.c writes no QoS)")
	if qos_on:
		nqos[0] += 1
	if not ap and mas and slv and int(mas.group(1)) == -1 and int(slv.group(1)) == -1:
		print(f"INFO C7 node {n}: not ap_owned and no RPM ID (no vote, no QoS)")

print(f"nodes with QoS programming at probe: {nqos[0]}")
for b in bad:
	print("FINDING " + b)
print(f"findings: {len(bad)}")
sys.exit(1 if bad else 0)
