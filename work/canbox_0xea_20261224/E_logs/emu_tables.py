import struct, sys
from unicorn import *
from unicorn.arm_const import *

BASE = 0x08001000
IMG = open('/private/tmp/claude-501/s/379569653391/scratchpad/bin_in/dec.bin', 'rb').read()
STOP = 0x0800FFF0

class Emu:
    def __init__(self):
        u = Uc(UC_ARCH_ARM, UC_MODE_THUMB | UC_MODE_MCLASS)
        u.mem_map(0x08000000, 0x20000)
        u.mem_write(0x08000000, b'\xff' * 0x20000)
        u.mem_write(BASE, IMG)
        u.mem_write(STOP, b'\xfe\xe7')
        u.mem_map(0x20000000, 0x10000)
        u.mem_map(0x40000000, 0x30000)
        u.mem_map(0xE0000000, 0x100000)
        u.mem_map(0x1FFFF000, 0x1000)
        self.u = u
        self.hooks = {}
        u.hook_add(UC_HOOK_CODE, self._code)
    def _code(self, u, addr, size, ud):
        if addr in self.hooks:
            self.hooks[addr](self)
    def hook(self, addr, fn):
        self.hooks[addr] = fn
    def ret(self, val=0):
        u = self.u
        u.reg_write(UC_ARM_REG_R0, val)
        lr = u.reg_read(UC_ARM_REG_LR)
        u.reg_write(UC_ARM_REG_PC, lr | 1)
    def r(self, n):
        return self.u.reg_read([UC_ARM_REG_R0, UC_ARM_REG_R1, UC_ARM_REG_R2, UC_ARM_REG_R3][n])
    def rd(self, a, n): return bytes(self.u.mem_read(a, n))
    def w8(self, a, v): self.u.mem_write(a, bytes([v & 0xff]))
    def call(self, fn, *args, limit=4000000):
        u = self.u
        regs = [UC_ARM_REG_R0, UC_ARM_REG_R1, UC_ARM_REG_R2, UC_ARM_REG_R3]
        for i, a in enumerate(args):
            u.reg_write(regs[i], a & 0xffffffff)
        u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
        u.reg_write(UC_ARM_REG_LR, STOP | 1)
        u.emu_start(fn | 1, STOP, count=limit)
        return u.reg_read(UC_ARM_REG_R0)
    def scatter(self):
        u = self.u
        u.mem_write(0x08001214, b'\xfe\xe7')
        u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
        u.emu_start(0x08001158 | 1, 0x08001214, count=5000000)
        u.mem_write(0x08001214, IMG[0x214:0x216])

e = Emu()
e.scatter()

# Dump the three init tables from RAM after scatterload
tbl_ea = e.rd(0x20000090, 0x5F0)   # 760 pairs
tbl_de = e.rd(0x200007b9, 0x24)    # 18 pairs
tbl_ba = e.rd(0x2000076c, 0x18)    # 12 pairs

def find_lma(block):
    i = IMG.find(block)
    return (BASE + i) if i >= 0 else None

print("TABLE 0xEA len=%d pairs=%d LMA=%s" % (len(tbl_ea), len(tbl_ea)//2,
      hex(find_lma(tbl_ea)) if find_lma(tbl_ea) else "NOTFOUND"))
print("TABLE 0xDE len=%d pairs=%d LMA=%s" % (len(tbl_de), len(tbl_de)//2,
      hex(find_lma(tbl_de)) if find_lma(tbl_de) else "NOTFOUND"))
print("TABLE 0xBA len=%d pairs=%d LMA=%s" % (len(tbl_ba), len(tbl_ba)//2,
      hex(find_lma(tbl_ba)) if find_lma(tbl_ba) else "NOTFOUND"))

open('/private/tmp/claude-501/s/379569653391/scratchpad/out/tbl_ea.bin','wb').write(tbl_ea)
open('/private/tmp/claude-501/s/379569653391/scratchpad/out/tbl_de.bin','wb').write(tbl_de)
open('/private/tmp/claude-501/s/379569653391/scratchpad/out/tbl_ba.bin','wb').write(tbl_ba)

# ---- Hook I2C write helpers to capture live transactions per task ----
I2C_WR  = 0x08004478   # (buf, len) : buf[0]=8-bit dev addr, rest data
I2C_PRE = 0x080044e8   # bus op (no decode needed)
I2C_WR2 = 0x08004318   # (addr, reg, buf, len)
CAN_TX  = 0x0800259a

cap = []
def h_wr(em):
    buf, n = em.r(0), em.r(1)
    data = em.rd(buf, n) if 0 < n < 64 else b''
    cap.append(('I2C_WR', data.hex()))
    em.ret(0)
def h_wr2(em):
    a, reg, buf, n = em.r(0), em.r(1), em.r(2), em.r(3)
    data = em.rd(buf, n) if 0 < n < 64 else b''
    cap.append(('I2C_WR2', 'addr=%02x reg=%02x data=%s' % (a & 0xff, reg & 0xff, data.hex())))
    em.ret(0)
def h_can(em):
    m = em.r(1)
    raw = em.rd(m, 0x13)
    std = struct.unpack_from('<I', raw, 0)[0]
    dlc = raw[10]
    cap.append(('CAN_TX', '%03X [%d] %s' % (std, dlc, raw[11:11+8].hex())))
    em.ret(0)

e.hook(I2C_WR, h_wr)
e.hook(I2C_WR2, h_wr2)
e.hook(CAN_TX, h_can)

def run(name, fn, pre=None):
    cap.clear()
    if pre: pre()
    try:
        e.call(fn)
    except UcError as ex:
        print("%s: emu error %s (partial cap below)" % (name, ex))
    print("== %s : %d transactions ==" % (name, len(cap)))
    for t in cap:
        print("   ", t)

# Init chain (one-shot)
run('FUN_08003898_init0xEA', 0x08003898)
run('FUN_080039c4_init0xDE', 0x080039c4)
run('FUN_08003974_init0xBA', 0x08003974)

# 35 ms periodic task for each mode byte 0..9 at 0x200007e0, flag at 0x2000133c+8 != 0
for mode in range(0, 10):
    def pre(m=mode):
        e.w8(0x200007e0, m)
        e.w8(0x2000133c + 8, 1)
    run('FUN_080034a8_mode%d' % mode, 0x080034a8, pre)

# 5000 ms periodic task, both branches of flag 0x2000133c+0xe
for flag in (0, 1):
    def pre(f=flag):
        e.w8(0x2000133c + 0xe, f)
    run('FUN_08003584_flag%d' % flag, 0x08003584, pre)
