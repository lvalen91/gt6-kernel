#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Compare the SM6125 interconnect data of three sources, field by field.

Sources:
  T = Qualcomm msm-5.15 drivers/interconnect/qcom/trinket.c (6d4a5e9218f1)
  S = stock unit DT re/inputs/base_dtb0.dts (/soc/ad-hoc-bus)
  D = the new driver linux-6.18/drivers/interconnect/qcom/sm6125.c (optional)

usage:
  icc_compare.py <project_root> <out_tsv> [--driver-file=<rel path>]
Run with python3 -I.
"""
import os
import re
import sys

ROOT = sys.argv[1]
OUT = sys.argv[2]
WITH_DRIVER = '--driver' in sys.argv

sys.path.insert(0, os.path.join(ROOT, 'work/work_p05/bin'))
import dtsparse  # noqa: E402  (RE step 5 parser, reused)

TRINKET = 'work/icc_20261224/src_msm515/drivers_interconnect_qcom_trinket.c'
RPMIDS = 'work/icc_20261224/src_msm515/drivers_interconnect_qcom_rpm-ids.h'
DTS = 're/inputs/base_dtb0.dts'
NODES_TSV = 're/platform/05_interconnect/nodes.tsv'
DRAFT_TSV = 're/platform/05_interconnect/sm6125_icc_draft.tsv'
DRIVER = 'linux-6.18/drivers/interconnect/qcom/sm6125.c'
HEADER = 'linux-6.18/include/dt-bindings/interconnect/qcom,sm6125.h'
for _a in sys.argv[3:]:
    if _a.startswith('--driver-file='):
        # negative control: check another copy of the driver
        DRIVER = _a.split('=', 1)[1]


def rd(rel):
    with open(os.path.join(ROOT, rel), encoding='utf-8') as f:
        return f.read().split('\n')


# ---------------------------------------------------------------- rpm-ids.h
def parse_rpmids():
    raw = {}
    for line in rd(RPMIDS):
        m = re.match(r'#define\s+(ICBID_\w+)\s+(\S+)', line)
        if m:
            raw[m.group(1)] = m.group(2)

    def res(k, depth=0):
        v = raw[k]
        if re.fullmatch(r'-?\d+', v):
            return int(v)
        return res(v, depth + 1)
    return {k: res(k) for k in raw}


# ---------------------------------------------------------------- trinket.c
def parse_trinket():
    ids = parse_rpmids()
    lines = rd(TRINKET)
    qos = {}
    nodes = {}
    cur = None
    kind = None
    for i, line in enumerate(lines, 1):
        m = re.match(r'static struct qcom_icc_qosbox (\w+) = \{', line)
        if m:
            cur = {'_line': i}
            kind = 'qos'
            qos[m.group(1)] = cur
            continue
        m = re.match(r'static struct qcom_icc_node (\w+) = \{', line)
        if m:
            cur = {'_line': i, '_links': []}
            kind = 'node'
            nodes[m.group(1)] = cur
            continue
        if line.startswith('};'):
            cur = None
            continue
        if cur is None:
            continue
        if kind == 'qos':
            m = re.search(r'\.offsets = \{ (0x[0-9A-Fa-f]+)', line)
            if m:
                cur['offset'] = (int(m.group(1), 16), i)
            m = re.search(r'\.regs = (icc_\w+_qos_regs)', line)
            if m:
                cur['regs'] = (m.group(1), i)
            for f in ('prio', 'urg_fwd', 'bke_enable'):
                m = re.search(r'\.%s = (\d+)' % f, line)
                if m:
                    cur[f] = (int(m.group(1)), i)
        else:
            m = re.search(r'\.(name|id|channels|buswidth|qosbox|'
                          r'mas_rpm_id|slv_rpm_id|num_links) = ([^,]+),', line)
            if m:
                k, v = m.group(1), m.group(2).strip()
                if k == 'name':
                    v = v.strip('"')
                elif k in ('channels', 'buswidth', 'num_links'):
                    v = int(v)
                elif k in ('mas_rpm_id', 'slv_rpm_id'):
                    v = ids[v] if v.startswith('ICBID') else int(v)
                elif k == 'qosbox':
                    v = v.lstrip('&')
                cur[k] = (v, i)
            if '.links' in line or (cur.get('_inlinks') and '}' not in line):
                cur['_inlinks'] = True
            if cur.get('_inlinks'):
                for t in re.findall(r'\b([A-Z][A-Z0-9_]+)\b', line):
                    cur['_links'].append((t, i))
                if '}' in line:
                    cur['_inlinks'] = False
    # provider membership from the *_nodes[] arrays
    prov = {}
    pcur = None
    for i, line in enumerate(lines, 1):
        m = re.match(r'static struct qcom_icc_node \*(\w+)_nodes\[\] = \{', line)
        if m:
            pcur = m.group(1)
            continue
        if pcur and line.startswith('};'):
            pcur = None
            continue
        if pcur:
            m = re.search(r'\[(\w+)\] = &(\w+),', line)
            if m:
                prov[m.group(2)] = (pcur, i)
    id2name = {v['id'][0]: k for k, v in nodes.items()}
    for k, v in nodes.items():
        v['links'] = ([id2name[t] for t, _ in v['_links']],
                      v['_links'][0][1] if v['_links'] else None)
        v['provider'] = prov.get(k, ('-', None))
        if 'qosbox' in v:
            q = qos[v['qosbox'][0]]
            v['qos'] = q
    return nodes


# ---------------------------------------------------------------- stock DT
def parse_stock():
    ns = dtsparse.parse(os.path.join(ROOT, DTS))
    bus = [n for n in ns if n['path'].endswith('/ad-hoc-bus')][0]
    kids = [n for n in ns if n['path'].startswith(bus['path'] + '/')]
    ph = {}
    for n in kids:
        if 'phandle' in n['props']:
            ph[dtsparse.cells(n['props']['phandle'][1])[0]] = n
    out = {}
    for n in kids:
        p = n['props']
        lab = dtsparse.strs(p['label'][1])[0]
        d = {'_line': n['line'], '_end': n['end']}

        def gi(k):
            if k in p:
                return (dtsparse.cells(p[k][1])[0], p[k][0])
            return None
        for k in ('cell-id', 'qcom,buswidth', 'qcom,agg-ports', 'qcom,qport',
                  'qcom,mas-rpm-id', 'qcom,slv-rpm-id', 'qcom,prio',
                  'qcom,prio-lvl', 'qcom,prio-rd', 'qcom,util-fact',
                  'qcom,base-offset', 'qcom,qos-off', 'qcom,bus-type'):
            v = gi(k)
            if v is not None:
                d[k] = v
        for k in ('qcom,ap-owned', 'qcom,forwarding', 'qcom,fab-dev',
                  'qcom,vert-dev', 'qcom,bypass-qos-prg'):
            if k in p:
                d[k] = (True, p[k][0])
        if 'qcom,qos-mode' in p:
            d['qcom,qos-mode'] = (dtsparse.strs(p['qcom,qos-mode'][1])[0],
                                  p['qcom,qos-mode'][0])
        if 'qcom,connections' in p:
            c = dtsparse.cells(p['qcom,connections'][1])
            d['links'] = ([dtsparse.strs(ph[x]['props']['label'][1])[0]
                           for x in c], p['qcom,connections'][0])
        if 'qcom,bus-dev' in p:
            b = dtsparse.cells(p['qcom,bus-dev'][1])[0]
            d['fabric'] = (dtsparse.strs(ph[b]['props']['label'][1])[0],
                           p['qcom,bus-dev'][0])
        if 'clocks' in p:
            d['clocks'] = (p['clocks'][1], p['clocks'][0])
        out[lab] = d
    return out


# ---------------------------------------------------------------- RE rows
def re_rows(rel, col):
    rows = {}
    for i, line in enumerate(rd(rel), 1):
        f = line.split('\t')
        if i > 1 and len(f) > col:
            rows[f[col]] = i
    return rows


# --------------------------------------------------------- name mapping T->S
def t2s(tname):
    special = {
        'apps_proc': 'mas-apps-proc',
        'qxm_gpu_cdsp_bimc': 'mas-gpu-cdsp-bimc',
        'tcu_0': 'mas-tcu-0',
        'crypto_c0': 'mas-crypto-c0',
        'qup_core_master_1': 'mas-qup-core-master-0',
        'qup_core_master_2': 'mas-qup-core-master-1',
        'qhm_snoc_cfg': 'mas-snoc-cfg',
        'qhm_tic': None,
        'qnm_gpu': 'mas-qnm-gpu',
        'ebi': 'slv-ebi',
        'qup_core_slave_1': 'slv-qup-core-slave-0',
        'qup_core_slave_2': 'slv-qup-core-slave-1',
        'qhs_snoc_cfg': 'slv-snoc-cfg',
        'srvc_cnoc': 'slv-srvc-cnoc',
        'srvc_snoc': 'slv-srvc-snoc',
        'qxs_gpu_cdsp_bimc': 'slv-gpu-cdsp-bimc',
    }
    if tname in special:
        return special[tname]
    if tname.startswith(('mas_', 'slv_')):
        return tname.replace('_', '-')
    if tname.startswith(('qhs_', 'qxs_', 'xs_')):
        return 'slv-' + tname.replace('_', '-')
    if tname.startswith(('qxm_', 'qhm_', 'xm_', 'qnm_')):
        return 'mas-' + tname.replace('_', '-')
    return None


# ---------------------------------------------------------------- driver
def parse_driver():
    lines = rd(DRIVER)
    nodes = {}
    arrays = {}
    descs = {}
    cur = None
    kind = None
    for i, line in enumerate(lines, 1):
        m = re.match(r'static const u16 (\w+)\[\] = \{', line)
        if m:
            cur = {'_line': i, 'items': []}
            kind = 'arr'
            arrays[m.group(1)] = cur
            continue
        m = re.match(r'static struct qcom_icc_node (\w+) = \{', line)
        if m:
            cur = {'_line': i}
            kind = 'node'
            nodes[m.group(1)] = cur
            continue
        m = re.match(r'static struct qcom_icc_node \* const (\w+)_nodes\[\] = \{',
                     line)
        if m:
            cur = {'_line': i, 'items': []}
            kind = 'prov'
            descs.setdefault(m.group(1), {})['nodes'] = cur
            continue
        m = re.match(r'static const struct qcom_icc_desc sm6125_(\w+) = \{', line)
        if m:
            cur = {'_line': i}
            kind = 'desc'
            descs.setdefault(m.group(1), {})['desc'] = cur
            continue
        if line.startswith('};'):
            cur = None
            continue
        if cur is None:
            continue
        if kind == 'arr':
            for t in re.findall(r'\b(SM6125_\w+)\b', line):
                cur['items'].append(t)
        elif kind == 'prov':
            m = re.search(r'\[(\w+)\] = &(\w+),', line)
            if m:
                cur['items'].append((m.group(1), m.group(2), i))
        else:
            m = re.search(r'\.([\w.]+) = ([^,]+),', line)
            if m:
                cur[m.group(1)] = (m.group(2).strip().strip('"'), i)
    id2name = {v['id'][0]: k for k, v in nodes.items() if 'id' in v}
    for v in nodes.values():
        if 'links' in v:
            arr = arrays[v['links'][0]]
            v['link_names'] = ([id2name[x] for x in arr['items']], arr['_line'])
    return nodes, descs


def header_index():
    idx = {}
    sect = None
    for i, line in enumerate(rd(HEADER), 1):
        m = re.match(r'/\* (.+) \*/', line.strip())
        if m:
            sect = m.group(1)
        m = re.match(r'#define\s+(\w+)\s+(\d+)', line)
        if m:
            idx.setdefault(sect, {})[m.group(1)] = (int(m.group(2)), i)
    return idx


# ------------------------------------------------------------------ tables
# driver node name -> trinket.c node name (names differ only for QUP core)
D2T = {
    'qup0_core_master': 'qup_core_master_1',
    'qup1_core_master': 'qup_core_master_2',
    'qup0_core_slave': 'qup_core_slave_1',
    'qup1_core_slave': 'qup_core_slave_2',
}
# driver provider (desc suffix) -> trinket.c provider, stock fabric label
PROV = {
    'bimc': ('bimc', 'fab-bimc'),
    'config_noc': ('config_noc', 'fab-config_noc'),
    'sys_noc': ('sys_noc', 'fab-sys_noc'),
    'qup_virt': ('qup_virt', 'fab-qup_virt'),
    'mmnrt_virt': ('mmnrt_virt', 'fab-mmnrt_virt'),
    'mmrt_virt': ('mmrt_virt', 'fab-mmrt_virt'),
    'gpu_vert': ('sys_noc', 'fab-gpu_vert'),
}
HSECT = {
    'bimc': 'BIMC', 'config_noc': 'CNOC', 'sys_noc': 'SNOC',
    'qup_virt': 'QUP Virtual', 'mmnrt_virt': 'MMNRT Virtual',
    'mmrt_virt': 'MMRT Virtual', 'gpu_vert': 'GPU Vertical',
}
# stock bus clocks per fabric: RE step 5 fabrics.tsv (vmlinux rpmcc table)
STOCK_BUSCLK = {
    'fab-bimc': ('RPM clk2 id 0', 'bimc_clk'),
    'fab-config_noc': ('RPM clk1 id 1', 'bus_1_clk'),
    'fab-sys_noc': ('RPM clk1 id 2', 'bus_2_clk'),
    'fab-qup_virt': ('RPM qup id 0', 'qup_clk'),
    'fab-mmnrt_virt': ('RPM mmxi id 0', 'mmaxi_0_clk'),
    'fab-mmrt_virt': ('RPM mmxi id 1', 'mmaxi_1_clk'),
    'fab-gpu_vert': ('none', 'none'),
}
STOCK_BUSTYPE = {1: 'QCOM_ICC_NOC', 2: 'QCOM_ICC_BIMC', 3: 'QCOM_ICC_QNOC'}
# reg-names order of /soc/ad-hoc-bus, re/inputs/base_dtb0.dts:12050-12051
STOCK_REG = {
    'fab-sys_noc': (0x1880000, 0x60200), 'fab-bimc': (0x4480000, 0x80000),
    'fab-config_noc': (0x1900000, 0x8200), 'fab-qup_virt': (0x1880000, 0x60200),
    'fab-gpu_vert': (0x1880000, 0x60200), 'fab-mmnrt_virt': (0x1880000, 0x60200),
    'fab-mmrt_virt': (0x1880000, 0x60200),
}
DTSI_PATCH = 'linux-6.18/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch'


def ival(v):
    if v is None:
        return None
    v = str(v)
    if v in ('true', 'false'):
        return v == 'true'
    try:
        return int(v, 0)
    except ValueError:
        return v


def main():
    T = parse_trinket()
    S = parse_stock()
    D, descs = parse_driver()
    H = header_index()
    nrow = re_rows(NODES_TSV, 0)
    drow = re_rows(DRAFT_TSV, 4)
    frow = re_rows('re/platform/05_interconnect/fabrics.tsv', 0)
    out = []
    hdr = ['id', 'provider (sm6125.c desc)', 'binding index', 'node (sm6125.c)',
           'trinket.c node', 'stock DT node', 'field', 'sm6125.c value',
           'sm6125.c line', 'trinket.c value', 'trinket.c line',
           'stock DT value', 'stock DT line', 're/platform/05 rows',
           'trinket.c vs stock DT', 'resolution', 'check', 'label']

    def add(prov, bidx, dn, tn, sn, field, dv, dl, tv, tl, sv, sl, rer,
            ts, res, chk, lab):
        def f(x):
            if x is None:
                return '-'
            if isinstance(x, bool):
                return 'true' if x else 'false'
            if isinstance(x, (list, tuple)):
                return ' '.join(str(y) for y in x)
            return str(x)
        out.append([prov, bidx, dn, tn or '-', sn or '-', field, f(dv),
                    ('%s:%s' % (DRIVER, dl)) if dl else '-', f(tv),
                    ('%s:%s' % (TRINKET, tl)) if tl else '-', f(sv),
                    ('%s:%s' % (DTS, sl)) if sl else '-', rer, ts, res, chk,
                    lab])

    def decide(field, dval, tval, sval, s_present, t_present, note=''):
        """Return (T vs S, resolution, check)."""
        if not t_present and not s_present:
            return ('-', 'design value', 'n/a')
        if not s_present:
            ts = 'NOT IN STOCK DT'
            res = 'trinket.c value used (no stock DT node)'
            exp = tval
        elif not t_present:
            ts = 'NOT IN trinket.c'
            res = 'stock DT value used'
            exp = sval
        elif tval == sval:
            ts = 'EQUAL'
            res = 'value used'
            exp = sval
        else:
            ts = 'CONFLICT'
            res = 'stock DT value used (unit evidence, AGENTS.md section 3)'
            exp = sval
        if note:
            res += '; ' + note
        chk = 'OK' if dval == exp else 'MISMATCH (expected %s)' % exp
        return ts, res, chk

    # ------------------------------------------------ provider level rows
    for pk, (tp, sfab) in PROV.items():
        de = descs[pk]['desc']
        sv = S[sfab]
        prow = 'fabrics.tsv:%s' % frow.get(sfab, '-')
        # type
        dt_ = de['type'][0]
        bt = sv.get('qcom,bus-type', (None, None))
        st = STOCK_BUSTYPE.get(bt[0])
        if pk == 'qup_virt':
            ts, res, chk = ('-', 'QCOM_ICC_QNOC as in qcm2290.c and sm6115.c; '
                            'no node of this provider has QoS, thus the type '
                            'has no effect (stock bus-type 1 = NOC)', 'OK')
        else:
            ts, res, chk = decide('type', dt_, None, st, True, False)
        add(pk, '-', '-', tp, sfab, 'type', dt_, de['type'][1], '-', None,
            '%s (bus-type %s)' % (st, bt[0]), bt[1], prow, ts, res, chk,
            'RAW (stock DT) + DOC (upstream icc-rpm.h enum)')
        # bus clock
        dbc = de.get('bus_clk_desc', ('none', None))
        sbc = STOCK_BUSCLK[sfab]
        dbcv = dbc[0].lstrip('&')
        chk = 'OK' if dbcv == sbc[1] else 'MISMATCH (expected %s)' % sbc[1]
        add(pk, '-', '-', tp, sfab, 'bus_clk_desc', dbcv, dbc[1], '-', None,
            sbc[0], sv.get('clocks', (None, sv['_line']))[1], prow,
            'NOT IN trinket.c (DT clocks)',
            'stock fabric clock -> upstream rpm_clk_resource '
            '(icc-rpm-clocks.c; QCOM_SMD_RPM_BUS_CLK "clk1", MEM_CLK "clk2", '
            'QUP_CLK "qup", MMAXI_CLK "mmxi" in smd-rpm.h)', chk,
            'RAW (stock DT, vmlinux rpmcc table via fabrics.tsv) + DOC')
        # qos offset
        dqo = ival(de.get('qos_offset', (None, None))[0])
        dqol = de.get('qos_offset', (None, None))[1]
        sbo = sv.get('qcom,base-offset', (None, None))
        if pk == 'bimc':
            exp = 0x8000
            sdesc = 'BIMC port base 0x8300 - M_BKE_REG_BASE 0x300 = 0x8000'
            tdesc = 'apps_proc offset 0x8300 (port 0)'
            res = 'CALC from the stock BIMC layout (qos_and_rpm.tsv Q.05)'
            chk = 'OK' if dqo == exp else 'MISMATCH'
            add(pk, '-', '-', tp, sfab, 'qos_offset', hex(dqo), dqol, tdesc,
                T['apps_proc']['qos']['offset'][1], sdesc, None,
                'qos_and_rpm.tsv Q.05', 'EQUAL', res, chk, 'RAW + CALC')
        elif sbo[0] is not None or pk == 'gpu_vert':
            exp = 0x15000
            chk = 'OK' if dqo == exp else 'MISMATCH'
            sdesc = hex(sbo[0]) if sbo[0] is not None else \
                'none (gpu_vert has bypass-qos-prg); SNOC base-offset 0x15000'
            add(pk, '-', '-', tp, sfab, 'qos_offset',
                hex(dqo) if dqo is not None else '-', dqol,
                'absolute offsets 0x15000 + port*0x1000', None, sdesc,
                sbo[1] or S['fab-sys_noc']['qcom,base-offset'][1], prow,
                'EQUAL', 'value used', chk, 'RAW + CALC')
        else:
            chk = 'OK' if dqo is None else 'MISMATCH'
            add(pk, '-', '-', tp, sfab, 'qos_offset', '-', None, '-', None,
                'none (bypass-qos-prg)', sv.get('qcom,bypass-qos-prg',
                                                (None, None))[1], prow,
                'EQUAL (absent)', 'no QoS programming on this provider', chk,
                'RAW')
        # regmap / reg size
        rc = de.get('regmap_cfg', (None, None))
        reg = STOCK_REG[sfab]
        if rc[0]:
            name = rc[0].lstrip('&')
            mx = None
            for i, line in enumerate(rd(DRIVER), 1):
                if line.startswith('static const struct regmap_config %s' % name):
                    j = i
                    while '};' not in rd(DRIVER)[j - 1]:
                        m = re.search(r'\.max_register\s*=\s*(0x[0-9a-f]+)',
                                      rd(DRIVER)[j - 1])
                        if m:
                            mx = (int(m.group(1), 16), j)
                        j += 1
            chk = 'OK' if mx[0] == reg[1] else 'MISMATCH'
            add(pk, '-', '-', tp, sfab, 'regmap max_register', hex(mx[0]),
                mx[1], 'no max_register (trinket.c:1360-1364)', 1360,
                'reg size %s' % hex(reg[1]), 12050, prow, 'NOT IN trinket.c',
                'stock reg size used (as qcm2290.c)', chk, 'RAW')
        else:
            add(pk, '-', '-', tp, sfab, 'regmap', 'none', None, '-', None,
                'reg %s/%s (shared SNOC window)' % (hex(reg[0]), hex(reg[1])),
                12050, prow, '-', 'no QoS node on this provider, thus no '
                'regmap (as qcm2290.c qup_virt)', 'OK', 'RAW + DOC')
        # ab_coeff
        dab = ival(de.get('ab_coeff', (None, None))[0])
        suf = sv.get('qcom,util-fact', (None, None))
        chk = 'OK' if dab == suf[0] else 'MISMATCH'
        add(pk, '-', '-', tp, sfab, 'ab_coeff', dab, de.get('ab_coeff',
                                                           (None, None))[1],
            'DT property qcom,util-factor (DT not available)', 1440, suf[0],
            suf[1], prow, 'NOT IN trinket.c',
            'stock qcom,util-fact used (equal to sm6115.c); upstream '
            'icc-rpm.c does not copy desc->ab_coeff (open item)', chk,
            'RAW + DOC')
        # keep_alive
        dka = de.get('keep_alive', ('false', None))
        add(pk, '-', '-', tp, sfab, 'keep_alive', dka[0], dka[1],
            'DT property qcom,keepalive (DT not available)', 1438, '-', None,
            prow, '-', 'as sm6115.c and qcm2290.c (true for each provider with '
            'a bus clock)', 'OK' if (dka[0] == 'true') == (sbc[1] != 'none')
            else 'MISMATCH', 'DOC')

    # ------------------------------------------------------- node rows
    for pk in PROV:
        items = descs[pk]['nodes']['items']
        sect = H[HSECT[pk]]
        for pos, (macro, dn, aline) in enumerate(items):
            dv = D[dn]
            tn = D2T.get(dn, dn)
            tv = T.get(tn)
            sn = t2s(tn) if tv else None
            sv = S.get(sn) if sn else None
            sq = sv
            if dn == 'qnm_gpu':
                sq = S['mas-qnm-gpu-qos']
            rows = []
            if sn:
                rows.append('nodes.tsv:%s' % nrow.get(sn, '-'))
                rows.append('sm6125_icc_draft.tsv:%s' % drow.get(sn, '-'))
            if dn == 'qnm_gpu':
                rows.append('nodes.tsv:%s (mas-qnm-gpu-qos)' %
                            nrow.get('mas-qnm-gpu-qos', '-'))
            rer = '; '.join(rows) if rows else '-'
            hv = sect.get(macro)
            # binding index
            chk = 'OK' if hv and hv[0] == pos else 'MISMATCH'
            add(pk, '%s=%s' % (macro, hv[0] if hv else '-'), dn, tn, sn,
                'binding index', pos, aline, '-', None, '-', None, rer, '-',
                'CALC: position in the provider array = header value '
                '(%s:%s)' % (HEADER, hv[1] if hv else '-'), chk, 'CALC')
            # provider membership
            tprov = tv['provider'] if tv else (None, None)
            sfab = sv['fabric'] if sv else (None, None)
            exp_tp, exp_sf = PROV[pk]
            if dn == 'qnm_gpu' or dn == 'qxs_gpu_cdsp_bimc':
                ts = 'CONFLICT'
                res = ('stock DT topology used: gpu_vert fabric without bus '
                       'clock (unit evidence); QoS port from '
                       'mas-qnm-gpu-qos/trinket.c')
            elif sv is None:
                ts, res = 'NOT IN STOCK DT', 'trinket.c provider used'
            else:
                ts = 'EQUAL' if (tprov[0] == exp_tp and sfab[0] == exp_sf) \
                    else 'CONFLICT'
                res = 'value used'
            chk = 'OK' if ((tv is None or tprov[0] == exp_tp or
                            dn in ('qnm_gpu', 'qxs_gpu_cdsp_bimc')) and
                           (sv is None or sfab[0] == exp_sf)) else 'MISMATCH'
            add(pk, '-', dn, tn, sn, 'provider', pk, aline, tprov[0],
                tprov[1], sfab[0], sfab[1], rer, ts, res, chk, 'RAW')
            # scalar fields
            for field, tk, sk in (('channels', 'channels', 'qcom,agg-ports'),
                                  ('buswidth', 'buswidth', 'qcom,buswidth'),
                                  ('mas_rpm_id', 'mas_rpm_id', 'qcom,mas-rpm-id'),
                                  ('slv_rpm_id', 'slv_rpm_id', 'qcom,slv-rpm-id')):
                d = dv.get(field, (None, None))
                dval = ival(d[0])
                t = tv.get(tk, (None, None)) if tv else (None, None)
                s = sv.get(sk, (None, None)) if sv else (None, None)
                sval = s[0]
                if sv is not None and sval is None and 'rpm' in field:
                    sval = -1
                ts, res, chk = decide(field, dval, t[0], sval, sv is not None,
                                      tv is not None)
                if 'rpm' in field and sv is not None and s[0] is None:
                    res += ' (absent in stock DT = -1, msm_bus_of_to_pdata)'
                if ('rpm' in field and ts == 'CONFLICT' and
                        'qcom,ap-owned' in sv):
                    res += ('; no effect on the bus: the node is AP-owned, '
                            'thus no RPM vote (icc-rpm.c:212)')
                add(pk, '-', dn, tn, sn, field, dval, d[1], t[0], t[1], sval,
                    s[1] or (sv['_line'] if sv else None), rer, ts, res, chk,
                    'RAW')
            # ap_owned
            d = dv.get('qos.ap_owned', ('false', None))
            dval = ival(d[0])
            s = sv.get('qcom,ap-owned', (False, None)) if sv else (None, None)
            sval = bool(s[0]) if sv else None
            tvote = None
            if tv:
                tvote = ('RPM vote' if (tv['mas_rpm_id'][0] != -1 or
                                        tv['slv_rpm_id'][0] != -1)
                         else 'no RPM vote')
            exp = sval if sv is not None else False
            chk = 'OK' if dval == exp else 'MISMATCH (expected %s)' % exp
            if sv is None:
                ts, res = 'NOT IN STOCK DT', 'false: no QoS and no RPM ID'
            else:
                svote = 'no RPM vote' if (sval or (
                    sv.get('qcom,mas-rpm-id', (None,))[0] is None and
                    sv.get('qcom,slv-rpm-id', (None,))[0] is None)) \
                    else 'RPM vote'
                ts = 'EQUAL' if svote == tvote else 'CONFLICT'
                res = ('stock DT value used: ap-owned nodes send no RPM vote '
                       'in the stock kernel (vmlinux msm_bus_commit_data '
                       '0xffffff80085fa8ac) and in icc-rpm.c:212')
            add(pk, '-', dn, tn, sn, 'ap_owned (effect: %s in stock)' % (
                'no RPM vote' if sval else 'RPM vote if ID') if sv else
                'ap_owned', dval, d[1], 'no field; %s' % tvote if tv else '-',
                tv['mas_rpm_id'][1] if tv else None,
                sval if sv is not None else '-', s[1] if sv else None, rer, ts,
                res, chk, 'RAW + INFERENCE (field +0xb0 = ap-owned; basis: '
                'qos_and_rpm.tsv Q.04 and the branch at 0xffffff80085fa8ac)')
            # QoS
            q = tv.get('qos', {}) if tv else {}
            isb = q.get('regs', ('',))[0] == 'icc_bimc_qos_regs'
            tport = None
            tpl = None
            if 'offset' in q:
                off, tpl = q['offset']
                tport = (off - 0x8300) // 0x4000 if isb else \
                    (off - 0x15000) // 0x1000
            d = dv.get('qos.qos_port', (None, None))
            s = sq.get('qcom,qport', (None, None)) if sq else (None, None)
            ts, res, chk = decide('qos_port', ival(d[0]), tport, s[0],
                                  sq is not None, tv is not None)
            if ival(d[0]) is None and tport is None and s[0] is None:
                ts, res, chk = 'EQUAL (absent)', 'no QoS port', 'OK'
            add(pk, '-', dn, tn, sn, 'qos_port', ival(d[0]), d[1],
                ('%s -> port %s' % (hex(q['offset'][0]), tport))
                if tport is not None else '-', tpl, s[0], s[1], rer, ts,
                res, chk, 'RAW + CALC (trinket.c offset -> port)')
            # mode
            d = dv.get('qos.qos_mode', ('NOC_QOS_MODE_INVALID', None))
            s = sq.get('qcom,qos-mode', (None, None)) if sq else (None, None)
            smode = {'fixed': 'NOC_QOS_MODE_FIXED',
                     'bypass': 'NOC_QOS_MODE_BYPASS',
                     None: 'NOC_QOS_MODE_INVALID'}[s[0]]
            if isb:
                tmode = 'NOC_QOS_MODE_FIXED' if q['bke_enable'][0] else \
                    'NOC_QOS_MODE_BYPASS'
                tml = q['bke_enable'][1]
            elif 'prio' in q:
                tmode = 'qnoc4: prio and urg_fwd (no mode)'
                tml = q['prio'][1]
            else:
                tmode = 'NOC_QOS_MODE_INVALID' if tv else None
                tml = None
            if sq is None:
                ts, res = 'NOT IN STOCK DT', 'no QoS (trinket.c has no qosbox)'
                exp = 'NOC_QOS_MODE_INVALID'
            elif tmode == smode:
                ts, res, exp = 'EQUAL', 'value used', smode
            elif tmode and tmode.startswith('qnoc4'):
                ts = 'EQUAL (QNOC)'
                res = ('stock mode used; for QCOM_ICC_QNOC the mode only '
                       'gates the programming (icc-rpm.c:589-591)')
                exp = smode
            else:
                ts, res, exp = 'CONFLICT', 'stock DT value used', smode
            chk = 'OK' if d[0] == exp else 'MISMATCH (expected %s)' % exp
            add(pk, '-', dn, tn, sn, 'qos_mode', d[0], d[1], tmode, tml,
                s[0] if sq else '-', s[1], rer, ts, res, chk, 'RAW')
            # priorities
            if isb or (sq and 'qcom,prio-lvl' in sq):
                for field, sk in (('prio_level', 'qcom,prio-lvl'),
                                  ('areq_prio', 'qcom,prio-rd')):
                    d = dv.get('qos.' + field, (None, None))
                    dval = ival(d[0]) if d[0] is not None else 0
                    s = sq.get(sk, (None, None))
                    sval = s[0] if s[0] is not None else 0
                    tval = q['prio'][0] if 'prio' in q else None
                    ts, res, chk = decide(field, dval, tval, sval, True,
                                          tv is not None)
                    if s[0] is None:
                        res += ' (absent in stock DT; bypass mode does not ' \
                            'write HEALTH registers)'
                    if field in ('prio_level', 'areq_prio') and dval > 3:
                        res += '; upstream mask is 2 bits (open item O.02)'
                    add(pk, '-', dn, tn, sn, field, dval, d[1], tval,
                        q['prio'][1] if 'prio' in q else None, sval, s[1],
                        rer, ts, res, chk, 'RAW')
            else:
                d = dv.get('qos.areq_prio', (None, None))
                dval = ival(d[0]) if d[0] is not None else 0
                s = sq.get('qcom,prio', (None, None)) if sq else (None, None)
                sval = s[0] if s[0] is not None else 0
                tval = q['prio'][0] if 'prio' in q else None
                if sq is None:
                    ts, res, chk = 'NOT IN STOCK DT', 'no QoS', 'OK'
                elif tval is None and s[0] is None:
                    ts, res = 'EQUAL (absent)', 'no QoS priority'
                    chk = 'OK' if dval == 0 else 'MISMATCH'
                else:
                    ts, res, chk = decide('areq_prio', dval, tval, sval, True,
                                          tv is not None)
                    if s[0] is None:
                        res += ' (absent in stock DT = 0)'
                add(pk, '-', dn, tn, sn, 'areq_prio', dval, d[1], tval,
                    q['prio'][1] if 'prio' in q else None,
                    s[0] if s[0] is not None else ('-' if sq is None else
                                                   'absent'),
                    s[1], rer, ts, res, chk, 'RAW')
                d = dv.get('qos.urg_fwd_en', ('false', None))
                dval = ival(d[0])
                s = sq.get('qcom,forwarding', (False, None)) if sq else \
                    (None, None)
                sval = bool(s[0]) if sq else None
                tval = bool(q['urg_fwd'][0]) if 'urg_fwd' in q else None
                if sq is None:
                    ts, res, chk = 'NOT IN STOCK DT', 'no QoS', \
                        'OK' if dval is False else 'MISMATCH'
                elif tval is None:
                    ts, res = 'NOT IN trinket.c', 'stock DT value used'
                    chk = 'OK' if dval == sval else 'MISMATCH'
                else:
                    ts, res, chk = decide('urg_fwd_en', dval, tval, sval,
                                          True, True)
                add(pk, '-', dn, tn, sn, 'urg_fwd_en', dval, d[1], tval,
                    q['urg_fwd'][1] if 'urg_fwd' in q else None, sval, s[1],
                    rer, ts, res, chk, 'RAW')
            # links
            dl = dv.get('link_names', ([], None))
            dmap = []
            for x in dl[0]:
                tx = D2T.get(x, x)
                dmap.append(t2s(tx) or tx)
            tl = [t2s(x) or x for x in tv['links'][0]] if tv else None
            sl = sv.get('links', ([], None)) if sv else (None, None)
            dset, tset = sorted(dmap), sorted(tl) if tl is not None else None
            sset = sorted(sl[0]) if sv else None
            if sv is None:
                ts = 'NOT IN STOCK DT'
                res = 'trinket.c links used'
                chk = 'OK' if dset == tset else 'MISMATCH'
            elif tset == sset:
                ts, res = 'EQUAL', 'links used'
                chk = 'OK' if dset == sset else 'MISMATCH'
            else:
                ts = 'CONFLICT'
                res = 'stock DT links used'
                chk = 'OK' if dset == sset else 'MISMATCH'
            add(pk, '-', dn, tn, sn, 'links (as stock labels)', dmap, dl[1],
                tl, tv['links'][1] if tv else None, sl[0] if sv else '-',
                sl[1], rer, ts, res, chk, 'RAW')
            # node clocks (stock only)
            if sv is not None and 'clocks' in sv:
                add(pk, '-', dn, tn, sn, 'node clock', 'not used', None,
                    'none', None, sv['clocks'][0], sv['clocks'][1], rer,
                    'NOT IN trinket.c',
                    'not mapped: rpmcc-sm6125 owns RPM_SMD_SNOC_PERIPH_CLK and '
                    'RPM_SMD_SNOC_LPASS_CLK (clk-smd-rpm.c:1187-1190); a node '
                    'bus_clk_desc on the same RPM resource gives a second '
                    'writer (open item O.04)', 'OK', 'RAW + INFERENCE')
    # stock nodes without a driver node
    used = set()
    for r in out:
        used.add(r[4])
    for sn, sv in S.items():
        if sn.startswith('fab-') or sn in used:
            continue
        add('-', '-', '-', '-', sn, 'node', 'merged into qnm_gpu' if
            sn == 'mas-qnm-gpu-qos' else 'not mapped', None, '-', None,
            'present', sv['_line'], 'nodes.tsv:%s' % nrow.get(sn, '-'),
            'NOT IN trinket.c', 'QoS-only node; its qport, mode and prio are '
            'in qnm_gpu (trinket.c qnm_gpu has the same QoS offset)'
            if sn == 'mas-qnm-gpu-qos' else 'UNKNOWN', 'OK', 'RAW')
    # DT nodes of patch 0015
    pl = rd(DTSI_PATCH)
    for i, line in enumerate(pl, 1):
        m = re.match(r'\+\t\t(\w+): interconnect@([0-9a-f]+) \{', line)
        if m:
            lab, addr = m.group(1), int(m.group(2), 16)
            comp = re.search(r'"(qcom,sm6125-\w+)"', pl[i]).group(1)
            reg = re.search(r'reg = <(0x[0-9a-f]+) (0x[0-9a-f]+)>', pl[i + 1])
            base, size = int(reg.group(1), 16), int(reg.group(2), 16)
            sfab = {'snoc': 'fab-sys_noc', 'cnoc': 'fab-config_noc',
                    'bimc': 'fab-bimc'}[lab]
            exp = STOCK_REG[sfab]
            chk = 'OK' if (base, size) == exp and addr == base else 'MISMATCH'
            add('DT ' + lab, '-', comp, '-', sfab, 'reg (0015 patch line %d)'
                % (i + 2), '%s %s' % (hex(base), hex(size)), None, '-', None,
                '%s %s' % (hex(exp[0]), hex(exp[1])), 12050,
                'fabrics.tsv:%s' % frow.get(sfab, '-'), 'NOT IN trinket.c',
                'stock DT reg used', chk, 'RAW')
    with open(OUT, 'w', encoding='utf-8') as f:
        f.write('\t'.join(hdr) + '\n')
        for n, r in enumerate(out, 1):
            f.write('V%04d\t' % n + '\t'.join(str(x) for x in r) + '\n')
    from collections import Counter
    print('driver nodes %d, trinket nodes %d, stock nodes %d (+7 fabrics), '
          'rows %d' % (len(D), len(T), len(S) - 7, len(out)))
    print('T vs S:', dict(Counter(r[13] for r in out)))
    print('check:', dict(Counter(r[15].split(' ')[0] for r in out)))


if __name__ == '__main__':
    main()
