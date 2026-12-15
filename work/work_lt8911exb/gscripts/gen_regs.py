import re, sys
ext = sys.argv[1]; out = sys.argv[2]
rows = {}
cur = None
for l in open(ext):
    l = l.rstrip('\n')
    if l.startswith('== '): cur = l[3:]; rows.setdefault(cur, []); continue
    m = re.match(r'([0-9a-f]{16}) (WR|RD) reg=(\S+)(?: val=(\S+))?', l)
    if m: rows[cur].append((int(m.group(1),16), m.group(2), m.group(3), m.group(4)))
# manual value overrides (address -> (reg, value)), each verified in raw disassembly
OV = {
 0xffffff80087a4700: ('0x26', 'pcr_m = (u8)((u16)MIPI_Timing->pclk_10khz * postdiv / 2500); postdiv=8 if pclk_10khz<8800 else 4 (0x7a42f0/0x7a4314, umull 0xd1b71759 >>43 @0x7a4328-0x7a4338)'),
 0xffffff80087a4cb4: ('0x09', '0xfc'), 0xffffff80087a4ccc: ('0x09', '0xfd'),
 0xffffff80087a4d00: ('0x0c', '0x10'), 0xffffff80087a4d18: ('0x0c', '0x11'),
 0xffffff80087a5224: ('0xff', '0x85'),
 0xffffff80087a56dc: ('0x85', None),
 0xffffff80087a5828: ('0x2b', '0x80 | ((addr >> 16) & 0x0f)'), 0xffffff80087a5844: ('0x2b', '(u8)(addr >> 8)'),
 0xffffff80087a585c: ('0x2b', '(u8)addr'), 0xffffff80087a588c: ('0x2b', 'data'),
 0xffffff80087a5a38: ('0x2b', '0x90 | ((addr >> 16) & 0x0f)'), 0xffffff80087a5a54: ('0x2b', '(u8)(addr >> 8)'),
 0xffffff80087a5a6c: ('0x2b', '(u8)addr'),
 0xffffff80087a5ed8: ('0xff', '0x85'), 0xffffff80087a5f58: ('0x0c', '0x85'),
 0xffffff80087a60fc: ('0x82', None),
 0xffffff80087a6384: ('0xff', '0x85'), 0xffffff80087a64d4: ('0xff', '0x81'),
 0xffffff80087a6740: ('0x22', 'Swing_Setting1[Level]'), 0xffffff80087a6768: ('0x23', 'Swing_Setting2[Level]'),
 0xffffff80087a67c4: ('0x26', 'Swing_Setting1[Level]'), 0xffffff80087a67e4: ('0x27', 'Swing_Setting2[Level]'),
 0xffffff80087a6c54: ('0x85', None), 0xffffff80087a6d20: ('0xff', '0x85'), 0xffffff80087a6e80: ('0xff', '0x81'),
 0xffffff80087a6f84: ('0xff', '0xd0'),
 0xffffff80087a7158: ('0x82', None),
 0xffffff80087a74a0: ('0x00', None), 0xffffff80087a750c: ('0x01', None), 0xffffff80087a7568: ('0x02', None),
 0xffffff80087a7680: ('0xff', '0x81'),
}
T = 'MIPI_Timing->'
EXPR = {
 'LT8911EXB_MIPI_Video_Timing': {'0x0d': T+'vtotal / 256', '0x0e': '(u8)'+T+'vtotal', '0x0f': T+'vact / 256', '0x10': '(u8)'+T+'vact',
   '0x11': T+'htotal / 256', '0x12': '(u8)'+T+'htotal', '0x13': T+'hact / 256', '0x14': '(u8)'+T+'hact', '0x15': '(u8)'+T+'vs',
   '0x16': '(u8)'+T+'hs', '0x17': T+'vfp / 256', '0x18': '(u8)'+T+'vfp', '0x19': T+'hfp / 256', '0x1a': '(u8)'+T+'hfp'},
 'LT8911EXB_eDP_Video_cfg': {'0x05': T+'htotal / 256', '0x06': '(u8)'+T+'htotal', '0x07': '('+T+'hs + '+T+'hbp) / 256',
   '0x08': '(u8)('+T+'hs + '+T+'hbp)', '0x09': T+'hs / 256', '0x0a': '(u8)'+T+'hs', '0x0b': T+'hact / 256', '0x0c': '(u8)'+T+'hact',
   '0x0d': T+'vtotal / 256', '0x0e': '(u8)'+T+'vtotal', '0x11': '('+T+'vs + '+T+'vbp) / 256', '0x12': '(u8)('+T+'vs + '+T+'vbp)',
   '0x14': '(u8)'+T+'vs', '0x15': T+'vact / 256', '0x16': '(u8)'+T+'vact'},
}
# conditions: list of (func, lo, hi, text)
C = [
 ('LT8911EXB_init', 0xffffff80087a42ec, 0xffffff80087a42ec, 'MIPI_Timing->pclk_10khz <= 8799 (cmp 0x225f, b.gt @0x7a42d0)'),
 ('LT8911EXB_init', 0xffffff80087a4310, 0xffffff80087a4310, 'MIPI_Timing->pclk_10khz > 8799'),
 ('LT8911EXB_init', 0xffffff80087a4948, 0xffffff80087a4948, 'ini zxw_Config/PanelType != 12 (cmp w19,#0xc @0x7a492c)'),
 ('LT8911EXB_init', 0xffffff80087a4b08, 0xffffff80087a4b90, 'ini zxw_Config/PanelType != 12 (cmp w19,#0xc @0x7a4ae8)'),
 ('LT8911EXB_init', 0xffffff80087a4c4c, 0xffffff80087a4c4c, 'PLL poll loop i=0..4: msleep(5) @0x7a4bf8 then read; bit1 tested @0x7a4c70'),
 ('LT8911EXB_init', 0xffffff80087a4c98, 0xffffff80087a4d18, 'loop body when (reg 0x37 & 0x02)==0: printk "LT8911 tx pll unlocked", retry'),
 ('LT8911EXB_init', 0xffffff80087a4d74, 0xffffff80087a4de0, 'when (reg 0x37 & 0x02)!=0: printk "LT8911 tx pll locked", exit loop'),
 ('LT8911EX_link_train', 0xffffff80087a5dc4, 0xffffff80087a5dc4, 'ScrambleMode != 0; else value 0x02 (path @0x7a5f80)'),
 ('LT8911EXB_video_check', 0xffffff80087a51b8, 0xffffff80087a51b8, 'ScrambleMode != 0; else value 0x02 (path @0x7a5230)'),
 ('LT8911EXB_MainLoop', 0xffffff80087a6304, 0xffffff80087a6304, 'ScrambleMode != 0; else value 0x02 (path @0x7a63f0)'),
 ('LT8911_MainLoop', 0xffffff80087a6a40, 0xffffff80087a6a40, 'ScrambleMode != 0; else value 0x02 (path @0x7a6b30)'),
 ('LT8911EXB_video_check', 0xffffff80087a52a8, 0xffffff80087a52a8, 'after msleep(200) @0x7a5250'),
 ('LT8911EXB_video_check', 0xffffff80087a5328, 0xffffff80087a5328, 'only when reg 0x50 == 0x03 (else printk "mipi clk unstable")'),
 ('LT8911EXB_video_check', 0xffffff80087a547c, 0xffffff80087a54f8, 'only when reg 0x50 == 0x03'),
 ('DpcdRead', 0xffffff80087a5b08, 0xffffff80087a5b08, 'after msleep(50) @0x7a5ab0'),
 ('DpcdRead', 0xffffff80087a5bbc, 0xffffff80087a5c28, 'only when (reg 0x25 & 0x0f) != 0x0c (AUX reset path); return 0'),
 ('DpcdRead', 0xffffff80087a5b94, 0xffffff80087a5b94, 'only when (reg 0x25 & 0x0f) == 0x0c'),
 ('DpcdRead', 0xffffff80087a5ce8, 0xffffff80087a5d3c, 'only when (reg 0x25 & 0x0f) == 0x0c and reg 0x39 == 0x22; first read discarded, second read is the return value'),
 ('DpcdWrite', 0xffffff80087a5918, 0xffffff80087a5918, 'after msleep(20) @0x7a58c0; value discarded'),
 ('LT8911EXB_LinkTrainResultCheck', 0xffffff80087a7158, 0xffffff80087a7158, 'loop i=0..9; exit when bit5 set; msleep(100) per failed try @0x7a7108'),
 ('LT8911EXB_LinkTrainResultCheck', 0xffffff80087a71c8, 0xffffff80087a7298, 'only when bit5 set and (reg 0x82 & 0x1f) != 0x1e; msleep(50) @0x7a7258 and @0x7a727c'),
 ('LT8911EXB_LinkTrainResultCheck', 0xffffff80087a72ec, 0xffffff80087a7370, 'after bit5 set (both success and fail paths)'),
 ('LT8911EX_link_train_result', 0xffffff80087a60fc, 0xffffff80087a60fc, 'loop i=0..9; exit when bit5 set; else printk "link trian on going..." and msleep(100) @0x7a60ac'),
 ('LT8911EX_link_train_result', 0xffffff80087a61ac, 0xffffff80087a6230, 'after bit5 set'),
 ('LT8911EXB_MainLoop', 0xffffff80087a64d4, 0xffffff80087a6540, 'Vtotal_read in (vtotal-5, vtotal+5) and flag_mipi_on == 0; then flag_mipi_on=1, printk "PCR reset"'),
 ('LT8911EXB_MainLoop', 0xffffff80087a6560, 0xffffff80087a657c, 'Vtotal_read outside (vtotal-5, vtotal+5); then flag_mipi_on=0'),
 ('LT8911_MainLoop', 0xffffff80087a6e80, 0xffffff80087a6eec, 'Vtotal_read in (vtotal-5, vtotal+5) and flag_mipi_on == 0; then flag_mipi_on=1, printk "PCR reset"'),
 ('LT8911_MainLoop', 0xffffff80087a6f0c, 0xffffff80087a6f28, 'Vtotal_read outside (vtotal-5, vtotal+5); then flag_mipi_on=0'),
 ('lt8911exb_i2c_test', 0xffffff80087a744c, 0xffffff80087a7568, 'attempt loop 1..2; pass when reg 0x02 read > 0'),
 ('lt8911exb_i2c_test', 0xffffff80087a75e8, 0xffffff80087a769c, 'client == NULL path (unrolled, reads return -1)'),
]
PAGE_OV = {0xffffff80087a5ce8: '0xa6', 0xffffff80087a5d3c: '0xa6'}
EXTRA = [  # rows for alternate branch values not emitted by linear extractor (verified in raw listing)
 ('LT8911EX_link_train', 0xffffff80087a5f80, 'WR', '0xa1', '0x02', 'ScrambleMode == 0 (mov w8,#0x2 @0x7a5f80; write via 0x7a5dc4)'),
 ('LT8911EXB_video_check', 0xffffff80087a5230, 'WR', '0xa1', '0x02', 'ScrambleMode == 0 (mov w8,#0x2 @0x7a5230; write via 0x7a51b8)'),
 ('LT8911EXB_MainLoop', 0xffffff80087a63f0, 'WR', '0xa1', '0x02', 'ScrambleMode == 0 (path @0x7a63f0; write via 0x7a6304)'),
 ('LT8911_MainLoop', 0xffffff80087a6b30, 'WR', '0xa1', '0x02', 'ScrambleMode == 0 (path @0x7a6b30; write via 0x7a6a40)'),
]
def cond(f, a):
    for ff, lo, hi, t in C:
        if ff == f and lo <= a <= hi: return t
    return 'always (skipped when g_client == NULL)'
ORDER = [
 ('runtime', 'LT8911EXB_eDP_Video_cfg', None, None),
 ('runtime', 'LT8911EXB_init', None, 0xffffff80087a4800),
 ('runtime', 'LT8911EXB_MIPI_Video_Timing', None, None),
 ('runtime', 'LT8911EXB_init', 0xffffff80087a4804, None),
 ('runtime', 'DpcdRead', None, None),
 ('runtime', 'LT8911EX_link_train', None, None),
 ('runtime', 'LT8911EX_TxSwingPreSet', None, None),
 ('runtime', 'LT8911EXB_LinkTrainResultCheck', None, None),
 ('runtime', 'LT8911EX_link_train_result', None, None),
 ('runtime', 'LT8911EXB_video_check', None, None),
 ('runtime', 'PCR_Status', None, None),
 ('probe', 'lt8911exb_i2c_test', None, None),
 ('sysfs1', 'test_lcd_1080p', None, None),
 ('sysfs0', 'test_lcd', None, None),
 ('nocaller', 'DpcdWrite', None, None),
 ('nocaller', 'LT8911EX_ChipID', None, None),
 ('nocaller', 'LT8911EXB_MainLoop', None, None),
 ('nocaller', 'LT8911_MainLoop', None, None),
]
CTX = {'runtime': 'R', 'probe': 'P', 'sysfs1': 'S1', 'sysfs0': 'S0', 'nocaller': 'N'}
o = open(out, 'w')
o.write('step\tfunction\ti2c_addr\tpage/bank\treg\tvalue or mask\tcondition\tevidence\tlabel\n')
# manual pre rows
pre = [
 ('R.000', 'dsi_panel_post_enable', '-', '-', '-', 'call init_lt8911exb(ScreenWidth, ScreenHeight, ScreenBitDepth!=0, FrameRate, EDPDriveStrength) from ini section zxw_Config', 'first_init == 0 (first call only clears first_init @0x7a1300)', '0xffffff80087a1388 (bl init_lt8911exb)', 'RAW'),
 ('R.001', 'init_lt8911exb', '-', '-', '-', 'return without action', 'lt8911_probe_success == 0', '0xffffff80087a8f20 (cbz w8)', 'RAW'),
 ('R.002', 'init_lt8911exb', '-', '-', '-', 'msleep(500); select MIPI_Timing table (see spec_interfaces.tsv)', 'always when probe succeeded', '0xffffff80087a8f5c / 0xffffff80087a8f70 / 0xffffff80087a8f80 (bl msleep, w0=0x1f4)', 'RAW'),
 ('R.003', 'init_lt8911exb', '-', '-', '-', 'MIPI_Timing->pclk_10khz = pclk_10khz * fps / 60 (fps = FrameRate if >= 15 else 60); in-place edit of .data table, cumulative per call', 'always', '0xffffff80087a8fa0-0xffffff80087a8fdc', 'RAW'),
 ('R.004', 'init_lt8911exb (inlined Reset_LT8911EXB)', '-', 'GPIO', 'chip_reset_gpio', '0, msleep(100), 1, msleep(100) (gpiod_set_raw_value)', 'chip_reset_gpio >= 0; .data value is -1 and no store to it exists, so the branch is not taken', '0xffffff80087a8fe0 (tbnz w0,#31), 0xffffff80087a8fec, 0xffffff80087a9008; data 0xffffff800a0d6bd0 = ff ff ff ff', 'RAW'),
]
for r in pre: o.write('\t'.join(r) + '\n')
cnt = {}
for ctx, f, lo, hi in ORDER:
    page = '?'
    lst = [r for r in rows.get(f, []) if (lo is None or r[0] >= lo) and (hi is None or r[0] <= hi)]
    ex = [(a, k, rg, v, c) for (ff, a, k, rg, v, c) in EXTRA if ff == f]
    items = [(a, k, rg, v, None) for (a, k, rg, v) in lst] + ex
    B=0xffffff8008000000
    KEY_OV = {B+0x7a547c: B+0x7a5329, B+0x7a54f8: B+0x7a532a, B+0x7a5f80: B+0x7a5dc5, B+0x7a5230: B+0x7a51b9,
              B+0x7a63f0: B+0x7a6305, B+0x7a6b30: B+0x7a6a41}
    items.sort(key=lambda x: KEY_OV.get(x[0], x[0]))
    for a, k, rg, v, c in items:
        if a in OV:
            rg2, v2 = OV[a]; rg = rg2; v = v2 if v2 is not None else v
        if v and v.startswith('VAR') and f in EXPR and rg in EXPR[f]: v = EXPR[f][rg]
        if k == 'RD': v = 'read'
        if v and v.startswith('VAR'): v = 'UNKNOWN: ' + v
        pg = 'page select' if (k == 'WR' and rg == '0xff') else PAGE_OV.get(a, page)
        if c: pg = '0x85'
        cnt[ctx] = cnt.get(ctx, 0) + 1
        step = '%s.%03d' % (CTX[ctx], cnt[ctx] + (5 if ctx == 'runtime' else 0))
        cd = c if c else cond(f, a)
        if ctx == 'sysfs1': cd = "sysfs store '1' (straight-line inline sequence); " + cd
        if ctx == 'sysfs0': cd = "sysfs store '0' (straight-line inline sequence); " + cd
        if ctx == 'nocaller': cd = 'function has no caller (see method C22); ' + cd
        if ctx == 'probe': cd = 'probe-time; ' + cd
        lab = 'RAW'
        if f in EXPR and rg in EXPR[f]: lab = 'RAW (field names from get_timing strings 0xffffff800999f9b7..fa3f)'
        o.write('\t'.join([step, f, '0x29 (DT reg; driver uses client->addr)', pg, rg, v, cd,
            ('0x%x (bl %s)' % (a, 'i2c_write' if k == 'WR' else 'i2c_transfer')) if not c else ('0x%x (mov w8,#0x2) then shared bl i2c_write' % a), lab]) + '\n')
        if k == 'WR' and rg == '0xff' and not c: page = v
post = [
 ('X.001', 'lt8911exb_pm_suspend', '-', '-', '-', 'lt8911exb_active = 0; no I2C access; later i2c_write/i2c_read return -1', 'system suspend (dev_pm_ops.suspend)', '0xffffff80087a7754 (str wzr,[x8,#0xbd4])', 'RAW'),
 ('X.002', 'lt8911exb_pm_resume', '-', '-', '-', 'lt8911exb_active = 1; no I2C access; no re-init', 'system resume (dev_pm_ops.resume)', '0xffffff80087a7780 (str w9=1,[x8,#0xbd4])', 'RAW'),
 ('X.003', 'Reset_LT8911EXB', '-', 'GPIO', 'chip_reset_gpio', '0, msleep(100), 1, msleep(100)', 'chip_reset_gpio >= 0 (never true: .data -1); function has no caller', '0xffffff80087a6994, 0xffffff80087a69a0, 0xffffff80087a69bc', 'RAW'),
 ('X.004', 'lt8911exb_store', '-', 'GPIO', 'chip_reset_gpio', "inlined reset before test_lcd ('0') / test_lcd_1080p ('1')", 'chip_reset_gpio >= 0 (never true)', '0xffffff80087ab344, 0xffffff80087ab394', 'RAW'),
]
for r in post: o.write('\t'.join(r) + '\n')
o.close()
print(cnt)
