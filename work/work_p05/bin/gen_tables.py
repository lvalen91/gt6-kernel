# Generates the 05_interconnect TSV tables from the extracted JSON/outputs (CALC step G01).
import json, re, os, sys
W = '<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_p05'
O = '/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/platform/05_interconnect'
B = 're_drivers/inputs/base_dtb0.dts'
RT = 'captures/aucar_runtime/field_20261211_probe_01/fdt_android.dts'
ACK = 'work_p05/ack/'
CLO = '/Volumes/stuff/cache/gt6/online_research_20261213/fetched/codelinaro_msm-5.15_r31_icc_trinket.c'
CLOH = '/Volumes/stuff/cache/gt6/online_research_20261213/fetched/codelinaro_msm-5.15_r31_dtb_icc_qcom,trinket.h'
J = json.load(open(W + '/out/N01_nodes.json'))
FAB = J['fab']; S = J['nodes']
SL = {r['label']: r for r in S}
CONS = json.load(open(W + '/out/C01_consumers.json'))
CONSR = {r['path']: r for r in json.load(open(W + '/out/C02_consumers_runtime.json'))}
U = json.load(open(W + '/out/U01_sm6115.json'))['nodes']
Q = json.load(open(W + '/out/U02_qcm2290.json'))['nodes']
Lj = json.load(open(W + '/out/L01_clo.json')); L = Lj['nodes']

def tsv(name, header, rows):
    with open(os.path.join(O, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            f.write('\t'.join(str(x).replace('\t', ' ').replace('\n', ' ') for x in r) + '\n')
    print(name, len(rows))

def h(x):
    return '' if x == '' or x is None else '0x%x' % x

# ---------- RPM clock tables ----------
RCK = {}
for l in open(W + '/out/R01_rpmclks.out'):
    p = l.rstrip('\n').split('\t')
    if p[0] == 'idx' and len(p) > 5 and p[3] != 'NULL':
        RCK[p[p.index('init.name') + 1]] = (p[p.index('res') + 1], p[p.index('clk_id') + 1], p[2], int(p[1]))
VCK = {}
for l in open(W + '/out/R02_voterclks.out'):
    p = l.rstrip('\n').split('\t')
    VCK[p[p.index('name') + 1]] = (p[p.index('parent') + 1], p[1])
RTC = {}
for l in open(W + '/out/R03_hwscan_busclk.out'):
    m = re.match(r'(\d+):\s+(\S+)\s+(\d+)\s+(\d+)\s+(\d+)', l)
    if m: RTC[m.group(2)] = (int(m.group(1)), m.group(5), m.group(3))

def clkdesc(c):
    # c like "bus_clk=<0x13 0x71>=bimc_msmbus_clk(parent bimc_clk)"
    out = []
    for part in c.split('; '):
        if not part: continue
        m = re.match(r'(\w+)=<0x13 (0x[0-9a-f]+)>=(\w+)(?:\(parent (\w+)\))?', part)
        if not m: out.append(part); continue
        cn, idx, nm, par = m.groups()
        root = par or nm
        res = RCK.get(root)
        rt = RTC.get(nm)
        out.append('%s=rpmcc[%s] %s%s -> RPM %s id %s%s' % (cn, idx, nm, (' (voter of %s)' % par) if par else '', res[0] if res else '?', res[1] if res else '?',
                   (' ; #54 rate %s Hz (22_clocks.txt:%d)' % (rt[1], rt[0])) if rt else ''))
    return ' | '.join(out)

BT = {1: 'NOC (msm_bus_noc_set_ops)', 2: 'BIMC (msm_bus_bimc_set_ops)', 3: 'QNOC (msm_bus_qnoc_set_ops)'}

# ---------- fabrics.tsv ----------
rows = []
for f in FAB:
    base, size = [int(x, 16) for x in f['reg'].split('/')]
    if f['bypass_qos'] == 'yes':
        qos = 'none: qcom,bypass-qos-prg (QoS not programmed)'
    elif f['bus_type'] == 2:
        qos = 'BIMC port n: BKE_EN 0x%x + n*0x4000; HEALTH0..3 0x%x..0x%x + n*0x4000' % (base + 0x8300, base + 0x8340, base + 0x834c)
    else:
        qos = 'QNOC port n: MCTL_LOW 0x%x + n*0x1000 (base-offset %s, qos-off %s)' % (base + int(f['base_offset'], 16) + 8, f['base_offset'], f['qos_off'])
    members = [r['label'] for r in S if r['fabric'] == f['label']]
    apn = sum(1 for r in S if r['fabric'] == f['label'] and r['ap_owned'] == 'yes')
    rows.append([f['label'], f['dtlabel'], f['cell_id'], h(f['cell_id']), f['kind'], '%d = %s' % (f['bus_type'], BT[f['bus_type']]),
                 f['base_name'], '0x%x' % base, '0x%x' % size, f['base_offset'] or '-', f['qos_off'] or '-', f['bypass_qos'], f['util_fact'] if f['util_fact'] != '' else '-',
                 clkdesc(f['clocks']) if f['clocks'] else 'none', qos, '%d nodes (%d ap-owned)' % (len(members), apn),
                 'RAW (DT) + RAW (vmlinux rpmcc table) + CALC (QoS address) + RUNTIME (rate)',
                 '%s:%d-%d; %s:12048-12052 (reg/reg-names); vmlinux trinket_clks 0xffffff800a091570; probe bus-type switch 0xffffff80085fbe7c-0xffffff80085fbeb8' % (B, f['line'], f['end'], B),
                 'P01 V01 V02 V03 R02'])
tsv('fabrics.tsv', ['fabric label', 'DT label', 'cell-id', 'cell-id hex', 'kind', 'qcom,bus-type (vmlinux ops)', 'qcom,base-name', 'reg base', 'reg size', 'qcom,base-offset', 'qcom,qos-off', 'bypass-qos-prg', 'qcom,util-fact', 'clocks (DT index -> rpmcc -> RPM resource; #54 runtime rate)', 'QoS register base (CALC)', 'members', 'label', 'evidence', 'command id'], rows)

# ---------- nodes.tsv ----------
FABBASE = {f['label']: f for f in FAB}
def qosaddr(r):
    f = FABBASE[r['fabric']]
    if r['qport'] == '' : return '-'
    if r['ap_owned'] != 'yes' or r['qos_mode'] == '' : return 'not programmed (ap-owned=%s, qos-mode=%s)' % (r['ap_owned'], r['qos_mode'] or 'absent')
    if f['bypass_qos'] == 'yes': return 'not programmed (fabric bypass-qos-prg)'
    base = int(f['reg'].split('/')[0], 16)
    if f['bus_type'] == 2:
        return 'BKE_EN 0x%x; HEALTH0 0x%x' % (base + 0x8300 + r['qport'] * 0x4000, base + 0x8340 + r['qport'] * 0x4000)
    return 'MCTL_LOW 0x%x' % (base + int(f['base_offset'], 16) + r['qport'] * int(f['qos_off'], 16) + 8)
rows = []
for r in S:
    rows.append([r['label'], r['dtlabel'], r['cell_id'], h(r['cell_id']), r['kind'], r['fabric'], r['buswidth'], r['agg_ports'],
                 r['mas_rpm_id'] if r['mas_rpm_id'] != '' else '-', r['slv_rpm_id'] if r['slv_rpm_id'] != '' else '-',
                 r['qport'] if r['qport'] != '' else '-', r['qos_mode'] or '-', r['prio'] if r['prio'] != '' else '-',
                 '/'.join(str(x) for x in (r['prio_lvl'], r['prio_rd'], r['prio_wr'])) if r['prio_lvl'] != '' else '-',
                 r['ap_owned'], r['forwarding'], clkdesc(r['clocks']) if r['clocks'] else '-', r['connections'] or '-', r['incoming'] or '-', qosaddr(r),
                 'RAW (DT); CALC (QoS address)', '%s:%d-%d' % (B, r['line'], r['end']), 'P01 P04 V04 V06 V07'])
tsv('nodes.tsv', ['node label', 'DT label', 'cell-id', 'cell-id hex', 'kind', 'fabric (qcom,bus-dev)', 'qcom,buswidth (bytes)', 'qcom,agg-ports', 'qcom,mas-rpm-id', 'qcom,slv-rpm-id', 'qcom,qport', 'qcom,qos-mode', 'qcom,prio', 'qcom,prio-lvl/rd/wr', 'qcom,ap-owned', 'qcom,forwarding', 'node clocks', 'qcom,connections (resolved: label(cell-id))', 'incoming links (resolved)', 'QoS register (CALC from vmlinux layout)', 'label', 'evidence', 'command id'], rows)

# ---------- consumers.tsv ----------
ADJ = {r['label']: [c.split('(')[0] for c in r['connections'].split()] for r in S}
def bfs(a, b):
    if a not in ADJ: return None
    prev = {a: None}; q = [a]
    while q:
        x = q.pop(0)
        if x == b:
            p = []
            while x: p.append(x); x = prev[x]
            return p[::-1]
        for y in ADJ.get(x, []):
            if y not in prev: prev[y] = x; q.append(y)
    return None
REL = [('mdss', 'display/mdss (LT8911/DSI path)'), ('kgsl', 'gpu'), ('gpubw', 'gpu'), ('cpp', 'camss'), ('vfe', 'camss'), ('jpeg', 'camss'), ('msm-cam', 'camss'),
       ('vidc', 'venus'), ('venus', 'venus'), ('ufs', 'ufs'), ('ssusb', 'usb'), ('qupv3', 'qup'), ('ipa', 'ipa'), ('turing', 'cdsp (mas-crypto only)'),
       ('lpass', 'adsp (mas-crypto only)'), ('mss', 'modem (mas-crypto only)'), ('apps-smmu', 'smmu (TBU votes for mdss/camss/cdsp)'), ('sdhci', 'sdhc'), ('sdcc', 'sdhc ICE')]
rows = []
for c in CONS:
    rel = 'no'
    for k, v in REL:
        if k in c['path']: rel = 'yes: ' + v; break
    rt = CONSR.get(c['path'])
    st = 'base=%s; runtime=%s%s' % (c['status'], rt['status'] if rt else '?', ('; parent=' + c['parent_status']) if c.get('parent_status') else '')
    note = ''
    if 'UNMAPPED' in c['usecases']: note = 'slave cell-id has no node in the stock ad-hoc-bus (vote cannot resolve). '
    if c.get('flags'): note += 'flags: ' + c['flags'] + '. '
    if c['kind'] == 'msm-cam bus-votes': note += 'no master/slave ids in the node; target path UNKNOWN. '
    if c['kind'] == 'vectors-bus-ids': note += 'ab/ib come from the GENI SE driver at runtime. '
    if c['kind'] == 'devbw src-dst-ports': note += 'devfreq devbw; opp-hz values are bandwidth levels of the devbw table. '
    lab = 'RAW (DT)' + ('; RUNTIME (merged DT, vectors equal)' if rt and rt['usecases'].split('(line')[0] == c['usecases'].split('(line')[0] else '')
    prs = sorted(set(re.findall(r'([\w\-]+)\(\d+\)->([\w\-]+)\(\d+\)', c['usecases'])))
    pth = []
    for a, b in prs:
        p = bfs(a, b)
        pth.append('%s->%s: %s' % (a, b, ' > '.join(p) if p else 'NO PATH'))
    rows.append([c['path'], c.get('name', '') or '-', c['kind'], st, rel, c['usecases'], ' ; '.join(pth) or '-', note or '-', lab,
                 '%s:%d (vector line %d)%s' % (B, c['line'], c['vec_line'], ('; %s:%d' % (RT, rt['line'])) if rt else ''), 'P02 P03'])
tsv('consumers.tsv', ['device node', 'qcom,msm-bus,name / label', 'vote type', 'status', 'relevant to this unit', 'master->slave pairs and usecases (ab/ib in KBps, names resolved from stock cell-ids)', 'graph path through stock qcom,connections (CALC, BFS)', 'note', 'label', 'evidence', 'command id'], rows)

# ---------- upstream mapping ----------
M6115 = {'mas-apps-proc': 'apps_proc', 'mas-snoc-bimc-rt': 'mas_snoc_bimc_rt', 'mas-snoc-bimc-nrt': 'mas_snoc_bimc_nrt', 'mas-snoc-bimc': 'mas_snoc_bimc',
         'mas-gpu-cdsp-bimc': 'qnm_gpu', 'mas-tcu-0': 'tcu_0', 'mas-snoc-cnoc': 'mas_snoc_cnoc', 'mas-crypto-c0': 'crypto_c0', 'mas-qup-core-master-0': 'qup0_core_master',
         'mas-snoc-cfg': 'qhm_snoc_cfg', 'mas-anoc-snoc': 'mas_anoc_snoc', 'mas-bimc-snoc': 'mas_bimc_snoc', 'mas-qxm-cpp': 'qnm_camera_nrt', 'mas-qxm-mdp0': 'qxm_mdp0',
         'mas-qxm-pimem': 'qxm_pimem', 'mas-qxm-venus0': 'qxm_venus0', 'mas-qxm-venus-arm9': 'qxm_venus_cpu', 'mas-qxm-vfe0': 'qnm_camera_rt', 'mas-qhm-qdss-bam': 'qhm_qdss_bam',
         'mas-qhm-qup0': 'qhm_qup0', 'mas-qxm-ipa': 'qxm_ipa', 'mas-xm-dap': 'xm_dap', 'mas-xm-qdss-etr': 'xm_qdss_etr', 'mas-xm-sdc1': 'xm_sdc1', 'mas-xm-sdc2': 'xm_sdc2',
         'mas-xm-usb3-0': 'xm_usb3_0', 'slv-ebi': 'ebi', 'slv-bimc-snoc': 'slv_bimc_snoc', 'slv-snoc-cfg': 'qhs_snoc_cfg', 'slv-srvc-cnoc': 'srvc_cnoc',
         'slv-qup-core-slave-0': 'qup0_core_slave', 'slv-qhs-apss': 'qhs_apss', 'slv-snoc-bimc-nrt': 'slv_snoc_bimc_nrt', 'slv-snoc-bimc-rt': 'slv_snoc_bimc_rt',
         'slv-snoc-cnoc': 'slv_snoc_cnoc', 'slv-qxs-imem': 'qxs_imem', 'slv-qxs-pimem': 'qxs_pimem', 'slv-snoc-bimc': 'slv_snoc_bimc', 'slv-srvc-snoc': 'srvc_snoc',
         'slv-xs-qdss-stm': 'xs_qdss_stm', 'slv-xs-sys-tcu-cfg': 'xs_sys_tcu_cfg', 'slv-anoc-snoc': 'slv_anoc_snoc', 'slv-qhs-tlmm-east': 'qhs_tlmm'}
U6115N = {v['name'].strip('"'): k for k, v in U.items()}
for s in SL:
    if s.startswith('slv-qhs-') and s not in M6115:
        n = 'qhs_' + s[8:].replace('-', '_')
        if n in U6115N: M6115[s] = n
MQCM = {'mas-apps-proc': 'mas_apps_proc', 'mas-snoc-bimc-rt': 'mas_snoc_bimc_rt', 'mas-snoc-bimc-nrt': 'mas_snoc_bimc_nrt', 'mas-snoc-bimc': 'mas_snoc_bimc',
        'mas-gpu-cdsp-bimc': 'mas_gfx3d', 'mas-tcu-0': 'mas_tcu_0', 'mas-snoc-cnoc': 'mas_snoc_cnoc', 'mas-crypto-c0': 'mas_crypto_core0', 'mas-qup-core-master-0': 'mas_qup_core_0',
        'mas-snoc-cfg': 'mas_snoc_cfg', 'mas-anoc-snoc': 'mas_anoc_snoc', 'mas-bimc-snoc': 'mas_bimc_snoc', 'mas-qxm-cpp': 'mas_camnoc_sf', 'mas-qxm-mdp0': 'mas_mdp0',
        'mas-qxm-pimem': 'mas_pimem', 'mas-qxm-venus0': 'mas_video_p0', 'mas-qxm-venus-arm9': 'mas_video_proc', 'mas-qxm-vfe0': 'mas_camnoc_hf', 'mas-qhm-qdss-bam': 'mas_qdss_bam',
        'mas-qhm-qup0': 'mas_qup_0', 'mas-qxm-ipa': 'mas_ipa', 'mas-xm-dap': 'mas_qdss_dap', 'mas-xm-qdss-etr': 'mas_qdss_etr', 'mas-xm-sdc1': 'mas_sdcc_1', 'mas-xm-sdc2': 'mas_sdcc_2',
        'mas-xm-usb3-0': 'mas_usb3_0', 'slv-ebi': 'slv_ebi1', 'slv-bimc-snoc': 'slv_bimc_snoc', 'slv-qhs-bimc-cfg': 'slv_bimc_cfg', 'slv-qhs-camera-nrt-throttle-cfg': 'slv_camera_nrt_throttle_cfg', 'slv-qhs-camera-rt-throttle-cfg': 'slv_camera_rt_throttle_cfg', 'slv-qhs-camera-ss-cfg': 'slv_camera_cfg',
        'slv-qhs-clk-ctl': 'slv_clk_ctl', 'slv-qhs-crypto0-cfg': 'slv_crypto_0_cfg', 'slv-qhs-display-throttle-cfg': 'slv_display_throttle_cfg', 'slv-qhs-gpu-cfg': 'slv_gpu_cfg',
        'slv-qhs-imem-cfg': 'slv_imem_cfg', 'slv-qhs-ipa-cfg': 'slv_ipa_cfg', 'slv-qhs-lpass': 'slv_lpass', 'slv-qhs-mesg-ram': 'slv_message_ram', 'slv-qhs-pdm': 'slv_pdm',
        'slv-qhs-pimem-cfg': 'slv_pimem_cfg', 'slv-qhs-pmic-arb': 'slv_pmic_arb', 'slv-qhs-prng': 'slv_prng', 'slv-qhs-qdss-cfg': 'slv_qdss_cfg', 'slv-qhs-qm-cfg': 'slv_qm_cfg',
        'slv-qhs-qm-mpu-cfg': 'slv_qm_mpu_cfg', 'slv-qhs-qup0': 'slv_qup_0', 'slv-qhs-sdc1': 'slv_sdcc_1', 'slv-qhs-sdc2': 'slv_sdcc_2', 'slv-snoc-cfg': 'slv_snoc_cfg',
        'slv-qhs-tcsr': 'slv_tcsr', 'slv-qhs-usb3': 'slv_usb3', 'slv-qhs-venus-cfg': 'slv_venus_cfg', 'slv-qhs-venus-throttle-cfg': 'slv_venus_throttle_cfg',
        'slv-qhs-vsense-ctrl-cfg': 'slv_vsense_ctrl_cfg', 'slv-srvc-cnoc': 'slv_service_cnoc', 'slv-qup-core-slave-0': 'slv_qup_core_0', 'slv-snoc-bimc-nrt': 'slv_snoc_bimc_nrt',
        'slv-snoc-bimc-rt': 'slv_snoc_bimc_rt', 'slv-qhs-apss': 'slv_appss', 'slv-snoc-cnoc': 'slv_snoc_cnoc', 'slv-qxs-imem': 'slv_imem', 'slv-qxs-pimem': 'slv_pimem',
        'slv-snoc-bimc': 'slv_snoc_bimc', 'slv-srvc-snoc': 'slv_service_snoc', 'slv-xs-qdss-stm': 'slv_qdss_stm', 'slv-xs-sys-tcu-cfg': 'slv_tcu', 'slv-anoc-snoc': 'slv_anoc_snoc'}
QN = {v['name'].strip('"'): k for k, v in Q.items()}
PROV6115 = {'bimc_nodes': 'fab-bimc', 'config_noc_nodes': 'fab-config_noc', 'sys_noc_nodes': 'fab-sys_noc', 'clk_virt_nodes': 'fab-qup_virt', 'mmnrt_virt_nodes': 'fab-mmnrt_virt', 'mmrt_virt_nodes': 'fab-mmrt_virt'}
PROVQCM = {'qcm2290_bimc_nodes': 'fab-bimc', 'qcm2290_cnoc_nodes': 'fab-config_noc', 'qcm2290_snoc_nodes': 'fab-sys_noc', 'qcm2290_qup_virt_nodes': 'fab-qup_virt', 'qcm2290_mmnrt_virt_nodes': 'fab-mmnrt_virt', 'qcm2290_mmrt_virt_nodes': 'fab-mmrt_virt'}
FABTYPE = {f['label']: f['bus_type'] for f in FAB}

def up_fields(n, prov):
    g = lambda k, d='': n.get(k, d)
    return {'provider': prov.get((n.get('provider_arrays') or ['?'])[0], '?'), 'buswidth': g('buswidth'), 'channels': g('channels', '(unset)'),
            'mas_rpm_id': g('mas_rpm_id', '(unset)'), 'slv_rpm_id': g('slv_rpm_id', '(unset)'), 'qos_port': g('qos.qos_port', '-'),
            'qos_mode': g('qos.qos_mode', 'INVALID(unset)').replace('NOC_QOS_MODE_INVALID', 'INVALID(unset)'), 'prio_level': g('qos.prio_level', '-'), 'areq_prio': g('qos.areq_prio', '-'),
            'ap_owned': 'yes' if g('qos.ap_owned') == 'true' else 'no', 'urg_fwd_en': 'yes' if g('qos.urg_fwd_en') == 'true' else 'no', 'links': n.get('links_resolved', [])}

def stock_expect(r):
    f = FABTYPE[r['fabric']]
    mode = {'fixed': 'NOC_QOS_MODE_FIXED', 'bypass': 'NOC_QOS_MODE_BYPASS', '': 'INVALID(unset)'}[r['qos_mode']]
    if f == 2:
        pl, ar = (str(r['prio_lvl']) if r['prio_lvl'] != '' else '-'), (str(r['prio_rd']) if r['prio_rd'] != '' else '-')
    else:
        pl, ar = '-', (str(r['prio']) if r['prio'] != '' else '-')
    return {'provider': r['fabric'], 'buswidth': str(r['buswidth']), 'channels': str(r['agg_ports']), 'mas_rpm_id': str(r['mas_rpm_id']) if r['mas_rpm_id'] != '' else '-1',
            'slv_rpm_id': str(r['slv_rpm_id']) if r['slv_rpm_id'] != '' else '-1', 'qos_port': str(r['qport']) if r['qport'] != '' else '-', 'qos_mode': mode,
            'prio_level': pl, 'areq_prio': ar, 'ap_owned': r['ap_owned'], 'urg_fwd_en': r['forwarding']}

def links_to_stock(links, upnodes, idmap, inv):
    out = []
    for l in links:
        var = idmap.get(l)
        nm = upnodes[var]['name'].strip('"') if var else l
        out.append(inv.get(nm, '(no stock node:' + nm + ')'))
    return sorted(out)

def compare(upnodes, mapping, prov, tag, srcfile):
    idmap = {v['id']: k for k, v in upnodes.items()}
    inv = {v: k for k, v in mapping.items()}
    names = {v['name'].strip('"'): k for k, v in upnodes.items()}
    rows = []; stats = {'matched': 0, 'fields_equal': 0, 'fields_total': 0}
    for r in S:
        st = stock_expect(r)
        un = mapping.get(r['label'])
        sl = sorted(c.split('(')[0] for c in r['connections'].split()) if r['connections'] else []
        if not un or un not in names:
            rows.append([r['label'], tag, '(no node)', 'ABSENT in %s' % tag, '-', 'stock-only node', 'RAW + DOC', '%s:%d; %s' % (B, r['line'], srcfile), 'P01 U01 U02 G01'])
            continue
        n = upnodes[names[un]]; uf = up_fields(n, prov); stats['matched'] += 1
        diffs = []; eq = 0
        for k in ('provider', 'buswidth', 'channels', 'mas_rpm_id', 'slv_rpm_id', 'qos_port', 'qos_mode', 'prio_level', 'areq_prio', 'ap_owned', 'urg_fwd_en'):
            a, b = st[k], uf[k]
            if k == 'channels' and b == '(unset)': b = '1'
            if k in ('mas_rpm_id', 'slv_rpm_id') and b == '(unset)': b = '-1'
            stats['fields_total'] += 1
            if a == b: eq += 1; stats['fields_equal'] += 1
            else: diffs.append('%s: stock=%s %s=%s' % (k, a, tag, b))
        ul = links_to_stock(uf['links'], upnodes, idmap, inv)
        stats['fields_total'] += 1
        if ul == sl: stats['fields_equal'] += 1
        else: diffs.append('links: stock=%s %s=%s' % (','.join(sl) or '-', tag, ','.join(ul) or '-'))
        rows.append([r['label'], tag, un, 'MATCH' if not diffs else 'DIFF (%d)' % len(diffs), '; '.join(diffs) or 'all compared fields equal',
                     'mapped by name/function', 'RAW + DOC + CALC', '%s:%d; %s:%d' % (B, r['line'], srcfile, n['line']), 'P01 U01 U02 G01'])
    used = set(mapping.get(r['label']) for r in S)
    for k, v in upnodes.items():
        nm = v['name'].strip('"')
        if nm not in used:
            rows.append(['(no stock node)', tag, nm, 'ABSENT in stock DT', '-', '%s-only node' % tag, 'DOC + RAW', '%s:%d; %s:12048-13183' % (srcfile, v['line'], B), 'P01 U01 U02 G01'])
    return rows, stats

r1, s1 = compare(U, M6115, PROV6115, 'sm6115', ACK + 'drivers_interconnect_qcom_sm6115.c')
r2, s2 = compare(Q, MQCM, PROVQCM, 'qcm2290', ACK + 'drivers_interconnect_qcom_qcm2290.c')
summ = []
for tag, st, rr in (('sm6115', s1, r1), ('qcm2290', s2, r2)):
    exact = sum(1 for x in rr if x[3] == 'MATCH')
    summ.append(['SUMMARY %s: stock nodes matched by name/function = %d of %d; nodes with all fields equal = %d; compared fields equal = %d of %d; %s-only nodes = %d; stock-only nodes = %d' % (
        tag, st['matched'], len(S), exact, st['fields_equal'], st['fields_total'], tag, sum(1 for x in rr if x[3] == 'ABSENT in stock DT'), sum(1 for x in rr if x[3].startswith('ABSENT in %s' % tag))),
        'CALC', 'gen_tables.py compare() over nodes.tsv and %s' % tag, 'G01'])
json.dump({'s1': s1, 's2': s2}, open(W + '/out/G01_stats.json', 'w'))
GEN = [
 ['provider model: stock bus-type 2 (BIMC) = upstream QCOM_ICC_BIMC; bus-type 3 (QNOC) = QCOM_ICC_QNOC; bus-type 1 (NOC) maps to upstream QCOM_ICC_NOC, but stock sets bypass-qos-prg on both bus-type 1 fabrics. Upstream sm6115 declares config_noc as QCOM_ICC_QNOC.', 'RAW + DOC', 'vmlinux 0xffffff80085fbe7c-0xffffff80085fbeb8; %sdrivers_interconnect_qcom_icc-rpm.h:22-26; %sdrivers_interconnect_qcom_sm6115.c:1287' % (ACK, ACK), 'V03 U01'],
 ['QNOC QoS: stock writes qcom,prio to MCTL_LOW bits[6:4] and qcom,forwarding to bit3 at base+0x15000+qport*0x1000+0x8. Upstream qcom_icc_set_qnoc_qos writes areq_prio to the same field and urg_fwd_en to bit3 at qos_offset+0x8+n*0x1000.', 'RAW + DOC', 'vmlinux msm_bus_noc_qos_init(qnoc) 0xffffff8008603084 (bfi #4,#3) and 0xffffff8008603578 (bfi #3,#1); %sdrivers_interconnect_qcom_icc-rpm.c:20-24,62-71' % ACK, 'V07 U01'],
 ['QNOC QoS extra: stock also programs limiter (LIMITBW +0x18) and regulator (+0x40/+0x48) registers per port. Upstream icc-rpm has no limiter or regulator support. All stock QNOC nodes use mode fixed or bypass (no limiter/regulator in DT).', 'RAW + DOC', 'vmlinux 0xffffff8008603120-0xffffff80086034f8; %s:12141-13183 (qos-mode values: fixed, bypass only); %sdrivers_interconnect_qcom_icc-rpm.c:1-200' % (B, ACK), 'V07 P01 U01'],
 ['BIMC QoS: stock HEALTH0..3 (0x8340..0x834c + n*0x4000) uses prio-lvl in bits[2:0] and prio-rd in bits[10:8]; BKE_EN 0x8300+n*0x4000 bit0. Upstream masks are PRIOLVL 0x3 and AREQPRIO 0x300 (2 bits each). Stock mas-tcu-0 prio 6 does not fit a 2-bit field.', 'RAW + DOC + CALC', 'vmlinux msm_bus_bimc_set_qos_prio 0xffffff8008601af4-0xffffff8008601d28; %s:12214-12229; %sdrivers_interconnect_qcom_icc-rpm.c:27-37' % (B, ACK), 'V06 U01'],
 ['ap-owned: stock programs QoS only for ap-owned nodes with a qos-mode, and the fabric must not have bypass-qos-prg. Upstream icc-rpm uses the same rule (qos.ap_owned and qos_mode != INVALID). Upstream sm6115.c sets no ap_owned flag; qcm2290.c sets it on 65 nodes.', 'RAW + DOC', 'vmlinux msm_bus_dev_init_qos 0xffffff80085fae8c-0xffffff80085faec4, 0xffffff80085fb2a8-0xffffff80085fb2c0; %sdrivers_interconnect_qcom_icc-rpm.c:589-591; grep -c "ap_owned = true" sm6115.c=0, qcm2290.c=65' % ACK, 'V05 U01'],
 ['RPM votes: stock non-ap-owned nodes send "bmas"/"bslv" requests with key "bw" (8 bytes). Upstream qcom_icc_rpm_set returns early for ap_owned nodes and uses RPM_BUS_MASTER_REQ 0x73616d62 / RPM_BUS_SLAVE_REQ 0x766c7362.', 'RAW + DOC', 'vmlinux msm_bus_rpm_commit_arb 0xffffff80085f9e98 (0x73616d62), 0xffffff80085f9f2c (0x766c7362); msm_bus_rpm_req 0xffffff80085fa040 (key 0x7762); %sdrivers_interconnect_qcom_icc-rpm.h:16-17; icc-rpm.c:212' % ACK, 'V08 U01'],
 ['ab_coeff: stock qcom,util-fact bimc 153, mmnrt 142, mmrt 139. Upstream sm6115 uses ab_coeff 153 (bimc), 142 (mmnrt), 139 (mmrt): equal.', 'RAW + DOC', '%s:12060,12121,12135; %sdrivers_interconnect_qcom_sm6115.c:1223,1372,1389' % (B, ACK), 'P01 U01'],
 ['qos_offset: stock base-offset 0x15000 on sys_noc/mmnrt/mmrt (base 0x1880000). Upstream sm6115 sys_noc/mmnrt/mmrt qos_offset 0x15000; bimc qos_offset 0x8000 equals the stock BIMC 0x8000 port base.', 'RAW + DOC', '%s:12096,12119,12133; %sdrivers_interconnect_qcom_sm6115.c:1222,1339,1371,1388' % (B, ACK), 'P01 V06 U01'],
 ['reg sizes: stock sys_noc 0x1880000/0x60200, config_noc 0x1900000/0x8200, bimc 0x4480000/0x80000. Upstream sm6115.dtsi uses snoc 0x5f080 and cnoc 0x6200; regmap max_register sm6115 snoc 0x5f080, cnoc 0x6200, bimc 0x80000.', 'RAW + DOC', '%s:12050; %sarch_arm64_boot_dts_qcom_sm6115.dtsi:941,970,1085; drivers_interconnect_qcom_sm6115.c:1211,1282,1327' % (B, ACK), 'P01 U01'],
 ['bus clocks: stock fabric clocks resolve to RPM bimc (clk2 id0), snoc (clk1 id2), cnoc (clk1 id1), qup (qup id0), mmnrt (mmxi id0), mmrt (mmxi id1). Upstream sm6115 bus_clk_desc: bimc_clk, bus_2_clk, bus_1_clk, qup_clk, mmaxi_0_clk, mmaxi_1_clk: equal. Upstream rpmcc-sm6125 already lists sm_qnoc_icc_clks.', 'RAW + DOC', 'out/R01_rpmclks.out; out/R02_voterclks.out; %sdrivers_interconnect_qcom_sm6115.c:1220,1293,1338,1353,1369,1386; drivers_clk_qcom_clk-smd-rpm.c:564-571,1193-1198' % ACK, 'V01 V02 U01'],
 ['intf clocks: stock ad-hoc-bus has no GCC AXI interface clocks; stock uses per-node RPM voter clocks (snoc_periph for qup/sdc/dap/crypto, snoc_lpass for ufs). Upstream sm6115 snoc needs cpu_axi, ufs_axi, usb_axi, ipa; cnoc needs usb_axi. Upstream gcc-sm6125.h has GCC_SYS_NOC_CPUSS_AHB_CLK 171, GCC_SYS_NOC_UFS_PHY_AXI_CLK 172, GCC_SYS_NOC_USB3_PRIM_AXI_CLK 173, GCC_CFG_NOC_USB3_PRIM_AXI_CLK 100.', 'RAW + DOC', '%s:12048-13183; %sdrivers_interconnect_qcom_sm6115.c:18-27; work_p05/ack/U03_gcc_noc_clks.out' % (B, ACK), 'P01 U01 U03'],
 ['GPU topology: stock uses a vertical fabric fab-gpu_vert (no clocks) with mas-qnm-gpu -> slv-gpu-cdsp-bimc -> mas-gpu-cdsp-bimc (BIMC qport 1, bypass) and a QoS-only node mas-qnm-gpu-qos (sys_noc qport 16, fixed prio 0, no links). Upstream sm6115 puts qnm_gpu directly on BIMC (qport 1, fixed, buswidth 32). Runtime prints "Skipping QOS init for 26" (mas-qnm-gpu).', 'RAW + DOC + RUNTIME', '%s:12103-12111,12200-12212,12593-12617,13173-13182; %sdrivers_interconnect_qcom_sm6115.c:191-204; captures/aucar_runtime/field_20261211_probe_05/14_dmesg.txt:304' % (B, ACK), 'P01 U01 R04'],
 ['dt-bindings: upstream sm6115.h and qcm2290.h use per-provider indexes (0..n) for #interconnect-cells. Stock cell-ids are global msm-bus ids. A sm6125 header needs new per-provider indexes (draft in sm6125_icc_draft.tsv column "binding index (CALC proposal)").', 'DOC + CALC', '%sinclude_dt-bindings_interconnect_qcom,sm6115.h:10-60' % ACK, 'U01 G01'],
 ['current upstream sm6125.dtsi: rpmcc node exists (compatible "qcom,rpmcc-sm6125"); no interconnect provider nodes and no interconnects properties.', 'DOC', '%sarch_arm64_boot_dts_qcom_sm6125.dtsi:195-200; grep -n interconnect (no match)' % ACK, 'U01'],
]
tsv('upstream_compare.tsv', ['stock node', 'upstream driver', 'upstream node', 'result', 'differences (stock value vs upstream value)', 'mapping basis', 'label', 'evidence', 'command id'],
    [[x[0], '-', '-', '-', '-', '-', x[1], x[2], x[3]] for x in summ] + [['GENERAL', '-', '-', '-', g[0], '-', g[1], g[2], g[3]] for g in GEN] + r1 + r2)

# ---------- draft ----------
PROVNAME = {'fab-bimc': 'bimc (QCOM_ICC_BIMC)', 'fab-config_noc': 'config_noc (stock bus-type 1 NOC, QoS bypass)', 'fab-sys_noc': 'sys_noc (QCOM_ICC_QNOC)',
            'fab-qup_virt': 'qup_virt (QCOM_ICC_QNOC, no regmap QoS)', 'fab-mmnrt_virt': 'mmnrt_virt (QCOM_ICC_QNOC)', 'fab-mmrt_virt': 'mmrt_virt (QCOM_ICC_QNOC)', 'fab-gpu_vert': 'gpu_vert (no upstream equivalent)'}
def var(l):
    return l.replace('-', '_')
idx = {}
rows = []
inv6115 = M6115
for r in S:
    st = stock_expect(r)
    i = idx.get(r['fabric'], 0); idx[r['fabric']] = i + 1
    links = ' '.join(var(c.split('(')[0]) for c in r['connections'].split()) if r['connections'] else '-'
    un = M6115.get(r['label'])
    macro = U[U6115N[un]]['id'].replace('SM6115_', 'SM6125_') if un and un in U6115N else ('SM6125_' + ('MASTER_' if r['kind'] == 'master' else 'SLAVE_') + r['label'][4:].upper().replace('-', '_'))
    notes = []
    if r['clocks']: notes.append('stock node clock: ' + clkdesc(r['clocks']))
    if r['fabric'] == 'fab-gpu_vert': notes.append('vertical fabric; needs a design choice (see upstream_compare GENERAL GPU row)')
    if r['label'] == 'mas-qnm-gpu-qos': notes.append('QoS-only node, no links; same mas-rpm-id 6 as mas-qnm-gpu')
    if r['label'] == 'mas-tcu-0': notes.append('prio 6 needs 3-bit PRIOLVL/AREQPRIO field; upstream mask is 2 bits')
    if FABTYPE[r['fabric']] == 1 and r['qport'] != '': notes.append('fabric bypass-qos-prg')
    if r['label'] == 'mas-qxm-mdp0': notes.append('display RT path; forwarding (urg_fwd_en) set')
    rows.append([PROVNAME[r['fabric']], i, macro, var(r['label']), r['label'], st['channels'], st['buswidth'], st['mas_rpm_id'], st['slv_rpm_id'],
                 'true' if r['ap_owned'] == 'yes' else 'false', st['qos_mode'], st['qos_port'], st['prio_level'], st['areq_prio'], 'true' if r['forwarding'] == 'yes' else 'false',
                 links, '; '.join(notes) or '-', 'RAW (values) + CALC (index, macro name)', '%s:%d-%d' % (B, r['line'], r['end']), 'P01 G01'])
tsv('sm6125_icc_draft.tsv', ['provider (stock fabric -> icc-rpm type)', 'binding index (CALC proposal, stock DT order)', 'id macro (proposal; sm6115 name when a sm6115 match exists)', '.name (proposal)', 'stock node label',
                             '.channels (agg-ports)', '.buswidth', '.mas_rpm_id', '.slv_rpm_id', '.qos.ap_owned', '.qos.qos_mode', '.qos.qos_port', '.qos.prio_level (BIMC: prio-lvl)', '.qos.areq_prio (BIMC: prio-rd; QNOC: qcom,prio)', '.qos.urg_fwd_en (qcom,forwarding)',
                             '.links (proposal names)', 'notes', 'label', 'evidence', 'command id'], rows)

# ---------- CLO compare ----------
CLOMAP = {'mas-apps-proc': 'apps_proc', 'mas-snoc-bimc-rt': 'mas_snoc_bimc_rt', 'mas-snoc-bimc-nrt': 'mas_snoc_bimc_nrt', 'mas-snoc-bimc': 'mas_snoc_bimc', 'mas-gpu-cdsp-bimc': 'qxm_gpu_cdsp_bimc',
          'mas-tcu-0': 'tcu_0', 'mas-snoc-cnoc': 'mas_snoc_cnoc', 'mas-crypto-c0': 'crypto_c0', 'mas-qup-core-master-0': 'qup_core_master_1', 'mas-qup-core-master-1': 'qup_core_master_2',
          'mas-snoc-cfg': 'qhm_snoc_cfg', 'mas-anoc-snoc': 'mas_anoc_snoc', 'mas-bimc-snoc': 'mas_bimc_snoc', 'mas-qnm-gpu': 'qnm_gpu', 'mas-qnm-gpu-qos': 'qnm_gpu',
          'slv-ebi': 'ebi', 'slv-bimc-snoc': 'slv_bimc_snoc', 'slv-snoc-cfg': 'qhs_snoc_cfg', 'slv-qup-core-slave-0': 'qup_core_slave_1', 'slv-qup-core-slave-1': 'qup_core_slave_2',
          'slv-snoc-bimc-nrt': 'slv_snoc_bimc_nrt', 'slv-snoc-bimc-rt': 'slv_snoc_bimc_rt', 'slv-snoc-cnoc': 'slv_snoc_cnoc', 'slv-snoc-bimc': 'slv_snoc_bimc', 'slv-anoc-snoc': 'slv_anoc_snoc',
          'slv-gpu-cdsp-bimc': 'qxs_gpu_cdsp_bimc'}
CLON = {v['name'].strip('"'): k for k, v in L.items()}
for r in S:
    if r['label'] not in CLOMAP:
        n = r['label'][4:].replace('-', '_')
        if n in CLON: CLOMAP[r['label']] = n
CLOPROV = {'bimc_nodes': 'fab-bimc', 'config_noc_nodes': 'fab-config_noc', 'mmnrt_virt_nodes': 'fab-mmnrt_virt', 'mmrt_virt_nodes': 'fab-mmrt_virt', 'qup_virt_nodes': 'fab-qup_virt', 'sys_noc_nodes': 'fab-sys_noc'}
cid2 = {L[k]['id']: L[k]['name'].strip('"') for k in L}
inv = {}
for k, v in CLOMAP.items(): inv.setdefault(v, k)
rows = []; agree = 0; tot = 0; nodes_full = 0
for r in S:
    cn = CLOMAP.get(r['label'])
    if not cn or cn not in CLON:
        rows.append([r['label'], '(no CLO node)', 'CONTRADICTION: stock node absent in CLO lead', '-', 'RAW + DOC (UNVERIFIED lead)', '%s:%d; %s' % (B, r['line'], CLO), 'P01 L01 G01']); continue
    n = L[CLON[cn]]; d = []; a = 0; t = 0
    # field checks
    checks = []
    checks.append(('provider', r['fabric'], CLOPROV.get(n.get('provider'), '?')))
    checks.append(('buswidth', str(r['buswidth']), n.get('buswidth')))
    checks.append(('channels', str(r['agg_ports']), n.get('channels')))
    checks.append(('mas_rpm_id present', 'yes' if r['mas_rpm_id'] != '' else 'no', 'no' if n.get('mas_rpm_id', '-1') == '-1' else 'yes(%s)' % n.get('mas_rpm_id')))
    checks.append(('slv_rpm_id present', 'yes' if r['slv_rpm_id'] != '' else 'no', 'no' if n.get('slv_rpm_id', '-1') == '-1' else 'yes(%s)' % n.get('slv_rpm_id')))
    qb = n.get('qos')
    if r['label'] == 'mas-qnm-gpu':
        qb = None
    f = FABBASE[r['fabric']]
    if r['qport'] != '' and r['qos_mode'] != '':
        exp_off = (0x8300 + r['qport'] * 0x4000) if f['bus_type'] == 2 else (int(f['base_offset'], 16) + r['qport'] * 0x1000)
        checks.append(('qos offset', '0x%x' % exp_off, qb['offsets'].lower() if qb else 'none'))
        if f['bus_type'] == 2:
            checks.append(('qos prio (prio-lvl)', str(r['prio_lvl']) if r['prio_lvl'] != '' else '0', qb.get('prio') if qb else 'none'))
            checks.append(('bke_enable (mode fixed=1, bypass=0)', '1' if r['qos_mode'] == 'fixed' else '0', qb.get('bke_enable') if qb else 'none'))
        else:
            checks.append(('qos prio (qcom,prio)', str(r['prio']) if r['prio'] != '' else '0', qb.get('prio') if qb else 'none'))
            checks.append(('urg_fwd (qcom,forwarding)', '1' if r['forwarding'] == 'yes' else '0', qb.get('urg_fwd', '0') if qb else 'none'))
    else:
        checks.append(('qos programmed', 'no', 'yes(%s)' % qb['offsets'] if qb else 'no'))
    sl = sorted(c.split('(')[0] for c in r['connections'].split()) if r['connections'] else []
    cl = sorted(inv.get(cid2.get(x, x), '(no stock node:%s)' % cid2.get(x, x)) for x in n.get('links', []))
    if r['label'] in ('mas-qnm-gpu-qos',):
        checks.append(('links', ','.join(sl) or '-', '(merged into qnm_gpu; not compared)'))
    else:
        checks.append(('links', ','.join(sl) or '-', ','.join(cl) or '-'))
    for k, sv, lv in checks:
        t += 1
        ok = (sv == lv) or (k.endswith('present') and lv.startswith(sv)) or (k == 'links' and 'not compared' in lv)
        if ok: a += 1
        else: d.append('%s: stock=%s CLO=%s' % (k, sv, lv))
    agree += a; tot += t
    if not d: nodes_full += 1
    rows.append([r['label'], cn, 'AGREE (%d/%d)' % (a, t) if not d else 'PARTIAL (%d/%d)' % (a, t), '; '.join(d) or 'all compared fields agree',
                 'RAW + DOC (UNVERIFIED lead) + CALC', '%s:%d-%d; %s:%d' % (B, r['line'], r['end'], CLO, n['line']), 'P01 L01 G01'])
used = set(CLOMAP.get(r['label']) for r in S)
for k, v in L.items():
    if v['name'].strip('"') not in used:
        rows.append(['(no stock node)', v['name'].strip('"'), 'CONTRADICTION: CLO-only node', 'links=%s' % ','.join(v.get('links', [])), 'DOC (UNVERIFIED lead) + RAW', '%s:%d; %s:12048-13183' % (CLO, v['line'], B), 'P01 L01 G01'])
rp = [r for r in S if CLOMAP.get(r['label']) in CLON]
pat = sum(1 for r in rp if ((L[CLON[CLOMAP[r['label']]]].get('mas_rpm_id', '-1') == '-1' and L[CLON[CLOMAP[r['label']]]].get('slv_rpm_id', '-1') == '-1') == (r['ap_owned'] == 'yes')))
head = [['PATTERN: CLO sets mas_rpm_id and slv_rpm_id to -1 exactly when the stock node is ap-owned for %d of %d matched stock nodes; the stock DT gives rpm ids on all 84 nodes.' % (pat, len(rp)), '-', '-', '-', 'CALC', 'gen_tables.py CLO compare', 'G01'],
        ['SUMMARY: stock nodes %d, CLO nodes %d; stock nodes with a CLO match %d; nodes with all compared fields equal %d; compared fields equal %d of %d. CLO rpm ids are ICBID symbols (rpm-ids.h not fetched): numeric values UNKNOWN; only presence compared.' % (
         len(S), len(L), sum(1 for x in rows if x[1] not in ('(no CLO node)',) and x[0] != '(no stock node)'), nodes_full, agree, tot), '-', '-', '-', 'CALC', 'gen_tables.py CLO compare', 'G01']]
json.dump({'agree': agree, 'tot': tot, 'full': nodes_full}, open(W + '/out/G01_clo_stats.json', 'w'))
tsv('clo_lead_compare.tsv', ['stock node', 'CLO 5.15 node', 'result', 'differences (stock vs CLO)', 'label', 'evidence', 'command id'], head + rows)
