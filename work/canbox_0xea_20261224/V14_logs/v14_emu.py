#!/usr/bin/env python3
# Independent V14 re-derivation of CAN-box I2C writes. No prior-agent code reused.
import struct
from unicorn import *
from unicorn.arm_const import *

BASE = 0x08001000
IMG = open('/private/tmp/claude-501/s/379569653391/scratchpad/bin_in/dec.bin', 'rb').read()
STOP = 0x0800FFF0

u = Uc(UC_ARCH_ARM, UC_MODE_THUMB | UC_MODE_MCLASS)
u.mem_map(0x08000000, 0x20000)
u.mem_write(0x08000000, b'\xff' * 0x20000)
u.mem_write(BASE, IMG)
u.mem_write(STOP, b'\xfe\xe7')
u.mem_map(0x20000000, 0x10000)
u.mem_map(0x40000000, 0x30000)
u.mem_map(0xE0000000, 0x100000)
u.mem_map(0x1FFFF000, 0x1000)

# --- scatter-load: run startup copy/decompress routine 0x08001158..0x08001214 ---
u.mem_write(0x08001214, b'\xfe\xe7')
u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
u.emu_start(0x08001158 | 1, 0x08001214, count=5000000)
u.mem_write(0x08001214, IMG[0x214:0x216])

def rd(a, n):
    return bytes(u.mem_read(a, n))

# --- Direct decode of the three linear init tables (writers are unconditional loops) ---
def decode_pairs(addr, nbytes):
    t = rd(addr, nbytes)
    pairs = []
    page = None
    pagecount = {}
    for i in range(0, nbytes, 2):
        reg, val = t[i], t[i+1]
        if reg == 0xF0:
            page = val
        pairs.append((page, reg, val))
        if page is not None:
            pagecount[page] = pagecount.get(page, 0) + 1
    return pairs, pagecount

ea_pairs, ea_pc = decode_pairs(0x20000090, 0x5F0)
de_pairs, _ = decode_pairs(0x200007b9, 0x24)
ba_pairs, _ = decode_pairs(0x2000076c, 0x18)

print("EA pairs:", len(ea_pairs))
print("DE pairs:", len(de_pairs))
print("BA pairs:", len(ba_pairs))
print("EA page counts (page: writes-while-on-page incl F0 select):")
for p in sorted(ea_pc):
    print("   page 0x%02x : %d" % (p, ea_pc[p]))
print("sum page counts:", sum(ea_pc.values()))

# DE key registers
print("DE pairs dump:")
for pg, reg, val in de_pairs:
    print("   reg 0x%02x = 0x%02x" % (reg, val))

# --- Emulation capture for periodic functions (BC 35ms, EA refresh 5000ms) ---
cap = []
def hook_code(uu, addr, size, ud):
    if addr == 0x08004478:  # i2c_write(buf, len)
        buf = uu.reg_read(UC_ARM_REG_R0)
        n = uu.reg_read(UC_ARM_REG_R1)
        data = rd(buf, n) if 0 < n < 64 else b''
        cap.append(data)
        uu.reg_write(UC_ARM_REG_R0, 0)
        uu.reg_write(UC_ARM_REG_PC, uu.reg_read(UC_ARM_REG_LR) | 1)
    elif addr == 0x08004318:  # i2c_write2(addr,reg,buf,len)
        a = uu.reg_read(UC_ARM_REG_R0); reg = uu.reg_read(UC_ARM_REG_R1)
        buf = uu.reg_read(UC_ARM_REG_R2); n = uu.reg_read(UC_ARM_REG_R3)
        data = rd(buf, n) if 0 < n < 64 else b''
        cap.append(bytes([a & 0xff, reg & 0xff]) + data)
        uu.reg_write(UC_ARM_REG_R0, 0)
        uu.reg_write(UC_ARM_REG_PC, uu.reg_read(UC_ARM_REG_LR) | 1)

u.hook_add(UC_HOOK_CODE, hook_code)

def call(fn):
    u.reg_write(UC_ARM_REG_SP, 0x2000FF00)
    u.reg_write(UC_ARM_REG_LR, STOP | 1)
    u.emu_start(fn | 1, STOP, count=4000000)

def w8(a, v):
    u.mem_write(a, bytes([v & 0xff]))

# BC periodic per mode 0..9
print("\nBC_periodic (FUN_080034a8) per mode:")
for mode in range(10):
    cap.clear()
    w8(0x200007e0, mode)
    w8(0x2000133c + 8, 1)
    call(0x080034a8)
    tot = sum(len(d) for d in cap)
    devs = sorted(set(d[0] for d in cap if d))
    print("   mode %d: %d block(s), bytes/block=%s dev=%s" % (
        mode, len(cap), [len(d) for d in cap], ['0x%02x' % x for x in devs]))

# EA refresh 5000ms, flag=0
print("\nEA_refresh (FUN_08003584) flag=0:")
cap.clear()
w8(0x2000133c + 0xe, 0)
call(0x08003584)
# count individual register writes to 0xEA: the refresh builds a buffer then emits
# via i2c_write(buf,len). Count (reg,val) writes = sum over blocks of pairs after dev byte.
refresh_writes = 0
pages_seen = {}
curpage = None
print("   blocks captured:", len(cap))
for d in cap:
    print("     dev=0x%02x len=%d hex=%s" % (d[0] if d else -1, len(d), d.hex()))
# Reinterpret: each i2c_write for EA sends [dev, reg, val] (len 3) like init,
# so count writes and page distribution the same way.
for d in cap:
    if len(d) == 3:
        reg, val = d[1], d[2]
        if reg == 0xF0:
            curpage = val
        refresh_writes += 1
        if curpage is not None:
            pages_seen[curpage] = pages_seen.get(curpage, 0) + 1
print("   total refresh writes:", refresh_writes)
print("   refresh page counts:", {('0x%02x' % k): v for k, v in sorted(pages_seen.items())})
