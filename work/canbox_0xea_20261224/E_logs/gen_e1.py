import struct
from unicorn import *
from unicorn.arm_const import *

BASE = 0x08001000
IMG = open('/private/tmp/claude-501/s/379569653391/scratchpad/bin_in/dec.bin', 'rb').read()
STOP = 0x0800FFF0
OUT = '/Volumes/stuff/projects/GT6-Kernel/work/canbox_0xea_20261224/E1_pairs.tsv'

class Emu:
    def __init__(self):
        u = Uc(UC_ARCH_ARM, UC_MODE_THUMB | UC_MODE_MCLASS)
        u.mem_map(0x08000000, 0x20000); u.mem_write(0x08000000, b'\xff'*0x20000)
        u.mem_write(BASE, IMG); u.mem_write(STOP, b'\xfe\xe7')
        u.mem_map(0x20000000, 0x10000); u.mem_map(0x40000000, 0x30000)
        u.mem_map(0xE0000000, 0x100000); u.mem_map(0x1FFFF000, 0x1000)
        self.u = u; self.hooks = {}
        u.hook_add(UC_HOOK_CODE, lambda uu,a,s,d: self.hooks.get(a, lambda e:None)(self))
    def hook(self, a, fn): self.hooks[a] = fn
    def ret(self, v=0):
        self.u.reg_write(UC_ARM_REG_R0, v)
        self.u.reg_write(UC_ARM_REG_PC, self.u.reg_read(UC_ARM_REG_LR) | 1)
    def r(self, n): return self.u.reg_read([UC_ARM_REG_R0,UC_ARM_REG_R1,UC_ARM_REG_R2,UC_ARM_REG_R3][n])
    def rd(self, a, n): return bytes(self.u.mem_read(a, n))
    def w8(self, a, v): self.u.mem_write(a, bytes([v & 0xff]))
    def call(self, fn, limit=4000000):
        self.u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
        self.u.reg_write(UC_ARM_REG_LR, STOP | 1)
        self.u.emu_start(fn | 1, STOP, count=limit)
    def scatter(self):
        self.u.mem_write(0x08001214, b'\xfe\xe7')
        self.u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
        self.u.emu_start(0x08001158 | 1, 0x08001214, count=5000000)
        self.u.mem_write(0x08001214, IMG[0x214:0x216])

e = Emu(); e.scatter()
cap = []
def h_wr(em):
    buf, n = em.r(0), em.r(1); data = em.rd(buf, n) if 0 < n < 64 else b''
    cap.append(('WR', data)); em.ret(0)
def h_wr2(em):
    a, reg, buf, n = em.r(0), em.r(1), em.r(2), em.r(3); data = em.rd(buf, n) if 0 < n < 64 else b''
    cap.append(('WR2', bytes([a & 0xff, reg & 0xff]) + data)); em.ret(0)
e.hook(0x08004478, h_wr); e.hook(0x08004318, h_wr2)

def run(fn, pre=None):
    cap.clear()
    if pre: pre()
    e.call(fn)
    return list(cap)

rows = []
# columns: section, device_8bit, device_7bit, phase_ms, idx, page_F0, reg, val, extra
def emit(section, dev8, phase, txs):
    dev7 = '0x%02x' % (dev8 >> 1)
    page = ''
    idx = 0
    for kind, data in txs:
        if kind == 'WR':
            if len(data) == 3:
                d, reg, val = data[0], data[1], data[2]
                if reg == 0xF0:
                    page = '0x%02x' % val
                    rows.append([section, '0x%02x'%d, '0x%02x'%(d>>1), phase, str(idx), page, '0xF0', '0x%02x'%val, 'page-select'])
                else:
                    rows.append([section, '0x%02x'%d, '0x%02x'%(d>>1), phase, str(idx), page, '0x%02x'%reg, '0x%02x'%val, ''])
            else:
                rows.append([section, '0x%02x'%data[0], '0x%02x'%(data[0]>>1), phase, str(idx), '', '0x%02x'%data[1], data[2:].hex(), 'multibyte reg+data'])
        else:  # WR2
            rows.append([section, '0x%02x'%data[0], '0x%02x'%(data[0]>>1), phase, str(idx), '', '0x%02x'%data[1], data[2:].hex(), 'WR2(addr,reg,buf)'])
        idx += 1

emit('EA_init',  0xEA, 'once',  run(0x08003898))
emit('DE_init',  0xDE, 'once',  run(0x080039c4))
emit('BA_init',  0xBA, 'once',  run(0x08003974))
for m in range(0, 10):
    emit('BC_periodic_mode%d' % m, 0xBC, '35', run(0x080034a8, (lambda mm: lambda: (e.w8(0x200007e0, mm), e.w8(0x2000133c+8, 1)))(m)))
emit('EA_refresh', 0xEA, '5000', run(0x08003584, lambda: e.w8(0x2000133c+0xe, 0)))

with open(OUT, 'w') as f:
    f.write('# GT6 CAN-box firmware I2C register writes (simplecanupdate_decoded_0x08001000.bin, sha256 1f7b8570994d57569e5dd496578a9c1e04c9006ad10b080620aebb1205f8fa2e)\n')
    f.write('# Device addresses are 8-bit I2C write addresses on the STM32F105 bit-banged bus (PB6 SCL, PB7 SDA; FACTS F070).\n')
    f.write('# Pairs are the live transactions captured by emulation of the firmware scatter-load plus the named task (unicorn; E2_commands.tsv cmd E1).\n')
    f.write('# Writer functions (file offset = LMA - 0x08001000): EA_init FUN_08003898 (0x2898); DE_init FUN_080039c4 (0x29c4); BA_init FUN_08003974 (0x2974); BC_periodic FUN_080034a8 (0x24a8, every 35 ms); EA_refresh FUN_08003584 (0x2584, every 5000 ms).\n')
    f.write('# Static tables (scatter-loaded .data): EA at RAM 0x20000090 (0x5F0 bytes); DE at RAM 0x200007b9 (0x24 bytes); BA at RAM 0x2000076c (0x18 bytes). Flash .data is packed (only the first 254 bytes of the EA table match the flash image at LMA 0x0800c443).\n')
    f.write('\t'.join(['section','device_8bit','device_7bit','phase_ms','idx','page_F0','reg','val','note']) + '\n')
    for r in rows:
        f.write('\t'.join(r) + '\n')

# counts summary printed to stdout
from collections import Counter
c = Counter(r[0] for r in rows)
print('rows', len(rows))
for k in ['EA_init','DE_init','BA_init'] + ['BC_periodic_mode%d'%m for m in range(10)] + ['EA_refresh']:
    print(k, c.get(k, 0))
