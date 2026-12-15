#!/usr/bin/env python3
# Generate spec_registers.tsv for pr2000, xs9922b, lt8918 from asm call extraction + data tables.
import sys, struct, csv
W = sys.argv[1]
OUT = sys.argv[2]
sys.path.insert(0, W + '/py')
import vm

HDR = ['step', 'function', 'i2c_addr', 'page', 'reg', 'value/mask', 'condition', 'evidence vmlinux address', 'label']
I2C = 'UNKNOWN(slave_info->slave_addr from userspace; not in vmlinux)'

calls = [l.rstrip('\n').split('\t') for l in open(W + '/calls_all.tsv')]

def fnrows(prefixes):
    return [c for c in calls if any(c[0] == p for p in prefixes)]

def h(v):
    return v

# ---------------------------------------------------------------- PR2000
def pr2000():
    rows = []
    step = [0]
    def add(fn, page, reg, val, cond, ev, label):
        step[0] += 1
        rows.append([str(step[0]), fn, I2C, page, reg, val, cond, ev, label])
    # 1) REG_INIT_ARRAY (written once by check_pr2000_signal when is_first_init==0)
    def table(name, cond, label, limit=None, ref=''):
        a = vm.addr(name); i = 0; page = '?'
        while True:
            if limit is not None and i >= limit:
                break
            r, v = vm.read(a + 2 * i, 2)
            if r == 0xff and v == 0xff and limit is None:
                add(name, '-', '0xff', '0xff', cond, '0x%x' % (a + 2 * i), 'table terminator {0xff,0xff} (i2c_write_array loop compare 0xffffff8008bb18d8 and 0xffffff8008bb18e8)')
                break
            if r == 0xff:
                page = '0x%02x' % v
                add(name, page, '0xff', '0x%02x' % v, cond, '0x%x' % (a + 2 * i), 'page select (0xff), see dump_reg_array strings page0:/page1: at 0xffffff8009a30fcc/0xffffff8009a30fd6')
            else:
                add(name, page, '0x%02x' % r, '0x%02x' % v, cond, '0x%x' % (a + 2 * i), label + ref)
            i += 1
    table('REG_INIT_ARRAY', 'check_pr2000_signal: is_first_init==0 (i2c_write_array call 0xffffff8008bb63e8; msleep(30) after)', 'init table entry; meaning UNKNOWN (no symbol/string)')
    sig = {1: ('NTSC_480I_25HZ', 'SIGNAL_NTSC'), 2: ('PAL_576I_25HZ', 'SIGNAL_PAL'), 3: ('AHD_720P_25HZ', 'SIGNAL_AHD_720P_25HZ'),
           4: ('AHD_1080P_25HZ', 'SIGNAL_AHD_1080P_25HZ'), 5: ('AHD_720P_60HZ', 'SIGNAL_AHD_720P_60HZ'), 6: ('AHD_1080P_30HZ', 'SIGNAL_AHD_1080P_30HZ'),
           7: ('AHD_720P_30HZ', 'SIGNAL_AHD_720P_30HZ'), 8: ('PAL60_480I_60HZ', 'SIGNAL_PAL60')}
    # 2) status / detection direct accesses
    seq = [
        ('get_pr2000_signal', '0xffffff8008bb601c', '0x00', '0xff', 'W 0x00', 'always (abort, return 0 when write rc<0)', 'page select page 0'),
        ('get_pr2000_signal', '0xffffff8008bb604c', '0x00', '0x01', 'R', 'after page select', 'signal-present byte: value 0 -> get_pr2000_signal returns 0 (no signal)'),
        ('get_pr2000_signal', '0xffffff8008bb60a0', '0x00', '0x00', 'R mask 0x07 and 0x30', 'when reg 0x01 != 0', 'detected standard: [2:0]=0->1 NTSC; 1->2 PAL; 2&[5:4]=0->3 720P25, =3->5 720P60, =1->7 720P30, =2->0; 3&[5:4]=0->4 1080P25, =1->6 1080P30, else 0; [2:0]>=4 -> 0'),
        ('check_pr2000_signal', '0xffffff8008bb6454', '0x00', '0xff', 'W 0x00', 'user_setting_signal==0 and detected!=signal_value (after msleep(30))', 'page select page 0'),
        ('check_pr2000_signal', '0xffffff8008bb6474', '0x00', '0x11', 'W 0x00', 'same as previous row', 'written 0 before re-detect; meaning UNKNOWN'),
        ('check_pr2000_signal', '0xffffff8008bb64a8', '0x00', '0xff', 'W 0x00', 'second get_pr2000_signal()!=0', 'page select page 0'),
        ('check_pr2000_signal', '0xffffff8008bb64c8', '0x00', '0x11', 'W 0x07', 'second get_pr2000_signal()!=0', 'written 7 after re-detect; meaning UNKNOWN'),
        ('pr2000_store', '0xffffff8008bb69d0', '0x00', '0xff', 'W 0x00', "sysfs pr2000 store 'c<d>' with count>1", 'page select page 0'),
        ('pr2000_store', '0xffffff8008bb6a00', '0x00', '0x14', 'W 0x23 if vin_channel==1 else 0x21', "sysfs pr2000 store 'c<d>'; vin_channel=buf[1]-'0'", "input select (string 'vin_channel : %d' 0xffffff8009a31895); bit meaning UNKNOWN"),
        ('pr2000_store', '0xffffff8008bb6bb0', 'current', 'g_reg_addr (set by store a<hh>)', 'W hex(buf[0..1])', "sysfs pr2000 store '<hh>' (first char not a/c/r/s/v/w)", 'raw debug write to current page'),
        ('pr2000_store', '0xffffff8008bb6c7c', '0x01', '0xff', 'W 0x01', "sysfs pr2000 store 'w<rr> <dd>'", 'page select page 1'),
        ('pr2000_store', '0xffffff8008bb6c9c', '0x01', 'hex(buf[1..2])', 'W hex(buf[4..5])', "sysfs pr2000 store 'w<rr> <dd>'", 'raw debug write page 1'),
        ('read_cbsh/camera_cbsh_show', '0xffffff8008bb178c / 0xffffff8008bb6d34', '0x01', '0xff', 'W 0x01', 'g_ctrl != NULL', 'page select page 1'),
        ('read_cbsh/camera_cbsh_show', '0xffffff8008bb17a8 / 0xffffff8008bb6d50', '0x01', '0x20..0x23', 'R 4 bytes (read_seq)', 'g_ctrl != NULL', 'cbsh value = r20<<24|r21<<16|r22<<8|r23 (rev at 0xffffff8008bb6d58); per-byte meaning UNKNOWN'),
        ('write_cbsh/camera_cbsh_store/fresh_camera_param/check_pr2000_signal', '0xffffff8008bb1860 0xffffff8008bb6ea0 0xffffff8008bb632c 0xffffff8008bb66bc', '-', '0xff', '0x01', 'g_cbsh!=0 and g_ctrl!=NULL (stack table {ff,01}{20,b3}{21,b2}{22,b1}{23,b0}{ff,ff})', 'page select page 1'),
        ('write_cbsh/camera_cbsh_store/fresh_camera_param/check_pr2000_signal', 'same', '0x01', '0x20', 'g_cbsh>>24', 'same', 'cbsh byte 3'),
        ('write_cbsh/camera_cbsh_store/fresh_camera_param/check_pr2000_signal', 'same', '0x01', '0x21', '(g_cbsh>>16)&0xff', 'same', 'cbsh byte 2'),
        ('write_cbsh/camera_cbsh_store/fresh_camera_param/check_pr2000_signal', 'same', '0x01', '0x22', '(g_cbsh>>8)&0xff', 'same', 'cbsh byte 1'),
        ('write_cbsh/camera_cbsh_store/fresh_camera_param/check_pr2000_signal', 'same', '0x01', '0x23', 'g_cbsh&0xff', 'same', 'cbsh byte 0'),
    ]
    for fn, ev, page, reg, val, cond, label in seq:
        add(fn, page, reg, val, cond, ev, label)
    # 3) mode tables
    for k in sorted(sig):
        name, s = sig[k]
        table(name, 'signal==%d (%s): check_pr2000_signal on change (user_setting_signal==0) or fresh_camera_param (user_setting_signal==%d or signal_value==%d)' % (k, s, k, k),
              'mode table entry for %s; meaning UNKNOWN (no symbol/string)' % s)
    # 4) unreferenced STOP_START tables (11 entries each, no terminator inside symbol)
    for name in ['AHD_720P_25HZ_STOP_START', 'AHD_720P_60HZ_STOP_START', 'AHD_1080P_25HZ_STOP_START', 'NTSC_480I_25HZ_STOP_START', 'PAL_576I_25HZ_STOP_START']:
        a = vm.addr(name)
        # size = next symbol - a
        nxt = min(x for x, n in vm.syms if x > a)
        table(name, 'NOT REFERENCED (no ADRP/ADD xref found, see method.tsv)', 'stop/start table entry; meaning UNKNOWN', limit=(nxt - a) // 2)
    # 5) dump_reg_array reads
    page = '?'
    for c in fnrows(['dump_reg_array']):
        fn, ev, t, w1, w2, w0 = c
        if t == 'icci_smbus_write_byte_data':
            page = w2
            add(fn, w2, w1, 'W ' + w2, "sysfs pr2000 store 's' (debug dump)", '0x' + ev, 'page select')
        elif t == 'icci_smbus_read_byte_data':
            add(fn, page, w1, 'R', "sysfs pr2000 store 's' (debug dump)", '0x' + ev, 'debug dump read (printk 0xffffff8009a30f3f)')
    return rows

# ---------------------------------------------------------------- LT8918
T = dict(hfp=20, hs=4, hbp=3, hact=800, htotal=827, vfp=6, vs=8, vbp=8, vact=480, vtotal=502)
RD = 0x228
def lt8918():
    rows = []
    step = [0]
    comp = {
        '0xffffff8008bb7400': ('0x10 if FlagNormalMode else 0x0c', 'clock-meter source select before Byte clock read (inferred from following reads + printk "Byte clock" 0xffffff8009a31a0d)'),
        '0xffffff8008bb7524': ('((ByteClk<<4)/25)-2; ByteClk=(((r30&0xf)<<16|r31<<8|r32)/1000+5)&0xff', 'TX PLL divider (value from measured Byte clock); exact field UNKNOWN'),
        '0xffffff8008bb7630': ('hs+hbp (default %d)' % (T['hs'] + T['hbp']), 'pattern timing'),
        '0xffffff8008bb7644': ('vs+vbp (default %d)' % (T['vs'] + T['vbp']), 'pattern timing'),
        '0xffffff8008bb7664': ('hact/256 (default 0x%02x)' % (T['hact'] // 256), 'pattern hact high'),
        '0xffffff8008bb7674': ('hact&0xff (default 0x%02x)' % (T['hact'] & 0xff), 'pattern hact low'),
        '0xffffff8008bb7694': ('vact/256 (default 0x%02x)' % (T['vact'] // 256), 'pattern vact high'),
        '0xffffff8008bb76a4': ('vact&0xff (default 0x%02x)' % (T['vact'] & 0xff), 'pattern vact low'),
        '0xffffff8008bb76c4': ('htotal/256 (default 0x%02x)' % (T['htotal'] // 256), 'pattern htotal high'),
        '0xffffff8008bb76d4': ('htotal&0xff (default 0x%02x)' % (T['htotal'] & 0xff), 'pattern htotal low'),
        '0xffffff8008bb76f4': ('vtotal/256 (default 0x%02x)' % (T['vtotal'] // 256), 'pattern vtotal high'),
        '0xffffff8008bb7704': ('vtotal&0xff (default 0x%02x)' % (T['vtotal'] & 0xff), 'pattern vtotal low'),
        '0xffffff8008bb7724': ('hs (default %d)' % T['hs'], 'pattern hsync width'),
        '0xffffff8008bb7734': ('vs (default %d)' % T['vs'], 'pattern vsync width'),
        '0xffffff8008bb78f0': ('B/12+8; B=(((r30&0xf)<<16|r31<<8|r32)/1000)&0xff', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7900': ('B/12+1', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7910': ('B/25', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7920': ('B/5', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7930': ('B/20+1', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7940': ('B/18+2', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7950': ('B/10+8', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7968': ('B/6+(B/18+2)+(B/20+1)+1', 'MIPI D-PHY timing (field UNKNOWN)'),
        '0xffffff8008bb7b30': ('(hs+hbp)/256 (default 0x%02x)' % ((T['hs'] + T['hbp']) // 256), 'input timing'),
        '0xffffff8008bb7b44': ('(hs+hbp)&0xff (default 0x%02x)' % ((T['hs'] + T['hbp']) & 0xff), 'input timing'),
        '0xffffff8008bb7b68': ('(vs+vbp)/256 (default 0x%02x)' % ((T['vs'] + T['vbp']) // 256), 'input timing'),
        '0xffffff8008bb7b7c': ('(vs+vbp)&0xff (default 0x%02x)' % ((T['vs'] + T['vbp']) & 0xff), 'input timing'),
        '0xffffff8008bb7b9c': ('hact/256 (default 0x%02x)' % (T['hact'] // 256), 'input hact high'),
        '0xffffff8008bb7bac': ('hact&0xff (default 0x%02x)' % (T['hact'] & 0xff), 'input hact low'),
        '0xffffff8008bb7bcc': ('vact/256 (default 0x%02x)' % (T['vact'] // 256), 'input vact high'),
        '0xffffff8008bb7bdc': ('vact&0xff (default 0x%02x)' % (T['vact'] & 0xff), 'input vact low'),
        '0xffffff8008bb7c2c': ('rd_dly>>8 (byte 1 of u16; default 0x%02x)' % (RD >> 8), "rd_dly high (printk 'rd_dly' 0xffffff8009a31a4f)"),
        '0xffffff8008bb7c3c': ('rd_dly&0xff (default 0x%02x)' % (RD & 0xff), 'rd_dly low'),
        '0xffffff8008bb7c74': ('vact/256 (default 0x%02x)' % (T['vact'] // 256), 'TX protocol vact high'),
        '0xffffff8008bb7c84': ('vact&0xff (default 0x%02x)' % (T['vact'] & 0xff), 'TX protocol vact low'),
        '0xffffff8008bb7cd4': ('hact/256 (default 0x%02x)' % (T['hact'] // 256), 'TX protocol hact high'),
        '0xffffff8008bb7ce4': ('hact&0xff (default 0x%02x)' % (T['hact'] & 0xff), 'TX protocol hact low'),
        '0xffffff8008bb7d2c': ('vs+vbp-1 (default %d)' % (T['vs'] + T['vbp'] - 1), 'TX protocol (field UNKNOWN)'),
    }
    fnlabel = {
        'vdLT8918L_I2c_Enable': 'I2C enable (function name)', 'vdInit_LT8918L_State': 'I2C enable (same writes as vdLT8918L_I2c_Enable)',
        'vdLT8918L_CheckID': "chip ID byte; expect 0x16 (reg 0x00) and 0x03 (reg 0x01) (cmp at 0xffffff8008bb7268 and 0xffffff8008bb7270; printk 'lt8918 Chip ID')",
        'vdLT8918L_DesscPll_Init': 'DESSC PLL init (function name); field UNKNOWN',
        'vdLT8918L_MLRX_Init': 'MLRX init (function name); field UNKNOWN',
        'vdLT8918L_Normal_Mode': 'reset pulse (same sequence as RX_Reset / TX_DPHY_Logic_Reset)',
        'vdLT8918L_RX_Reset': 'RX reset pulse (function name)', 'vdLT8918L_TX_DPHY_Logic_Reset': 'TX DPHY logic reset pulse (function name)',
        'vdLT8918L_Pattern_Mode': 'TX DPHY logic reset pulse (same as TX_DPHY_Logic_Reset)',
        'vdLT8918L_TxPll_Output_Config': 'TX PLL output config (function name); field UNKNOWN',
        'vdLT8918L_PtnData_Config': 'pattern generator config (function name); field UNKNOWN',
        'vdLT8918L_TxDPhy_Config': 'TX D-PHY config (function name); field UNKNOWN',
        'vdLT8918L_Input_Config': 'input config (function name); field UNKNOWN',
        'vdLT8918L_TxPrtcl_Config': 'TX protocol config (function name); field UNKNOWN',
        'vdLT8918L_Video_check': 'video check readback (function name)',
    }
    vc = {'0x42': 'sync_polarity (printk 0xffffff8009a31b2c)', '0x4a': 'hfp[11:8] (printk order 0xffffff8009a31a8a)', '0x4b': 'hfp[7:0]',
          '0x44': 'hs[11:8]', '0x45': 'hs[7:0]', '0x48': 'hbp[11:8]', '0x49': 'hbp[7:0]', '0x52': 'hact[11:8]', '0x53': 'hact[7:0]',
          '0x4e': 'htotal[11:8]', '0x4f': 'htotal[7:0]', '0x47': 'vfp (printk order 0xffffff8009a31aac)', '0x43': 'vs', '0x46': 'vbp',
          '0x50': 'vact[11:8]', '0x51': 'vact[7:0]', '0x4c': 'vtotal[11:8]', '0x4d': 'vtotal[7:0]'}
    cond = {
        'vdInit_LT8918L_State': "sysfs lt8918 store '0' or 'h...' (vdInit_LT8918L_State)",
        'vdLT8918L_CheckID': 'from vdInit_LT8918L_State',
        'vdLT8918L_MLRX_Init': 'Normal_Mode (FlagNormalMode==0)', 'vdLT8918L_Input_Config': 'Normal_Mode (FlagNormalMode==0)',
        'vdLT8918L_Normal_Mode': 'Normal_Mode (FlagNormalMode==0)', 'vdLT8918L_Video_check': "Normal_Mode, or sysfs lt8918 store '2'",
        'vdLT8918L_TxPll_Output_Config': 'Normal_Mode and Pattern_Mode', 'vdLT8918L_TxDPhy_Config': 'Normal_Mode and Pattern_Mode',
        'vdLT8918L_TxPrtcl_Config': 'Normal_Mode, Pattern_Mode, vdLT8918L_Loop',
        'vdLT8918L_DesscPll_Init': 'Pattern_Mode (FlagNormalMode==1)', 'vdLT8918L_PtnData_Config': 'Pattern_Mode (FlagNormalMode==1)',
        'vdLT8918L_Pattern_Mode': 'Pattern_Mode (FlagNormalMode==1)',
        'vdLT8918L_I2c_Enable': 'NOT CALLED by any BL (xref_calls.tsv); inlined copy in vdInit_LT8918L_State',
        'vdLT8918L_RX_Reset': 'NOT CALLED by any BL; inlined copy in Normal_Mode',
        'vdLT8918L_TX_DPHY_Logic_Reset': 'NOT CALLED by any BL; inlined copy in Normal_Mode/Pattern_Mode',
    }
    def add(fn, page, reg, val, c, ev, label):
        step[0] += 1
        rows.append([str(step[0]), fn, I2C, page, reg, val, c, ev, label])
    add('msm_sensor_match_id (lt8918_probe_setting)', '0x60', '0xff', '0x60', "sensor_name=='lt8918' and lt8918_match==0, before chip-ID read; i2c_write_table(addr BYTE, data BYTE, delay 60)", '0xffffff800a14cdf0', 'bank select (lt8918_probe_reg[0])')
    add('msm_sensor_match_id (lt8918_probe_setting)', '0x60', '0xee', '0x01', 'same', '0xffffff800a14cdf8', 'I2C enable (lt8918_probe_reg[1]; same as vdLT8918L_I2c_Enable)')
    order = ['vdLT8918L_I2c_Enable', 'vdInit_LT8918L_State', 'vdLT8918L_CheckID', 'vdLT8918L_MLRX_Init', 'vdLT8918L_Input_Config', 'vdLT8918L_Normal_Mode',
             'vdLT8918L_Video_check', 'vdLT8918L_TxPll_Output_Config', 'vdLT8918L_TxDPhy_Config', 'vdLT8918L_TxPrtcl_Config',
             'vdLT8918L_DesscPll_Init', 'vdLT8918L_PtnData_Config', 'vdLT8918L_Pattern_Mode', 'vdLT8918L_RX_Reset', 'vdLT8918L_TX_DPHY_Logic_Reset']
    for fn in order:
        page = '?'
        for c in fnrows([fn]):
            _, ev, t, w1, w2, w0 = c
            ev = '0x' + ev
            if t == 'msleep':
                add(fn, '-', '-', 'msleep(%d)' % int(w0, 16), cond.get(fn, ''), ev, 'delay ms')
                continue
            if t == 'icci_smbus_write_byte_data' and w1 == '0xff':
                page = w2
                add(fn, page, '0xff', w2, cond.get(fn, ''), ev, 'bank select (vdSet_Reg_Bank 0xffffff8008bb7138 pattern: msleep(10)+write 0xff)')
                continue
            if t == 'icci_smbus_write_byte_data':
                if ev in comp:
                    v, lab = comp[ev]
                else:
                    v, lab = w2, fnlabel.get(fn, '')
                add(fn, page, w1, 'W ' + v, cond.get(fn, ''), ev, lab)
            elif t == 'icci_smbus_read_byte_data':
                lab = fnlabel.get(fn, '')
                if fn == 'vdLT8918L_Video_check' and w1 in vc:
                    lab = vc[w1]
                if w1 in ('0x30', '0x31', '0x32'):
                    lab = 'clock meter result byte (([0x30]&0xf)<<16|[0x31]<<8|[0x32]); printed as clock value'
                add(fn, page, w1, 'R', cond.get(fn, ''), ev, lab)
    return rows

# ---------------------------------------------------------------- XS9922B
def xs9922b():
    rows = []
    step = [0]
    def add(fn, reg, val, c, ev, label):
        step[0] += 1
        rows.append([str(step[0]), fn, I2C, 'n/a (16-bit reg addr; addr_type WORD in xs9922b_i2c_write_array)', reg, val, c, ev, label])
    for ch, r in enumerate([0x0001, 0x1001, 0x2001, 0x3001]):
        ev = ['0xffffff8008bb9874', '0xffffff8008bb98a4', '0xffffff8008bb98d4', '0xffffff8008bb9904'][ch]
        add('xs9922b_show', '0x%04x' % r, 'R -> get_sensor_signal_type()', 'sysfs xs9922b show', ev,
            "channel %d status byte (printk 'reg 0x%04x'); code 0x40/0x80->1 .. 0x45/0x85->6, else 0 (get_sensor_signal_type 0xffffff8008bb9bd8); meaning of codes UNKNOWN" % (ch, r))
    add('xs9922b_store', '0x40f0', 'R', "sysfs xs9922b store '0'", '0xffffff8008bb9a28', 'debug read; meaning UNKNOWN')
    add('xs9922b_store', '0x40f1', 'R', "sysfs xs9922b store '0'", '0xffffff8008bb9abc', 'debug read; meaning UNKNOWN')
    add('xs9922b_store', '0x1000', 'R', "sysfs xs9922b store '3'", '0xffffff8008bb9aac', 'debug read; meaning UNKNOWN')
    add('xs9922b_store', '0x1e10', 'R', "sysfs xs9922b store '3'", '0xffffff8008bb9abc', 'debug read; meaning UNKNOWN')
    add('xs9922b_store', 'hex(buf[1..4])', 'R', "sysfs xs9922b store 'r<hhhh>'", '0xffffff8008bb9b90', "debug read (printk 'sensor_xs9922b read reg:%x, data:%x')")
    add('xs9922b_ioctl', 'arg.reg (u16)', 'R -> arg.val', 'ioctl 0x80017800', '0xffffff8008bb95a0', 'user register read')
    add('xs9922b_ioctl', 'arg.reg (u16)', 'W arg.val', 'ioctl 0x40017801', '0xffffff8008bb96f4', 'user register write')
    a = vm.addr('INIT0_REG_ARRAY'); i = 0
    while True:
        r, v, d = struct.unpack('<HBB', vm.read(a + 4 * i, 4))
        if r == 0xffff and v == 0xff:
            add('INIT0_REG_ARRAY', '0xffff', '0xff', "sysfs xs9922b store '2'", '0x%x' % (a + 4 * i), 'table terminator (reg 0xffff, val 0xff)')
            break
        add('INIT0_REG_ARRAY', '0x%04x' % r, 'W 0x%02x (entry delay byte=%d)' % (v, d), "sysfs xs9922b store '2' -> xs9922b_i2c_write_array (i2c_write_table, addr WORD, data BYTE, setting.delay 60)", '0x%x' % (a + 4 * i), 'init entry %d; meaning UNKNOWN (no symbol/string)' % i)
        i += 1
    return rows

for chip, fn in [('pr2000', pr2000), ('lt8918', lt8918), ('xs9922b', xs9922b)]:
    rows = fn()
    with open('%s/%s/spec_registers.tsv' % (OUT, chip), 'w', newline='') as f:
        w = csv.writer(f, delimiter='\t', lineterminator='\n')
        w.writerow(HDR)
        for r in rows:
            w.writerow(r)
    print(chip, len(rows))
