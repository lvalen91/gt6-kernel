#!/usr/bin/env python3
"""V10: independent FV walk + GUID xref classification (producer/consumer).

Usage: v10_fv_producers.py <guids.tsv> <fv.bin> [fv_start]
For each FFS file with a PE32 section, find each GUID (16 raw bytes), map it to
an RVA, disassemble the PE code with capstone, find adrp/add (or adr) loads of
that RVA, and report the boot-services slot of the next indirect call (blr).
"""
import struct
import sys
import uuid

import capstone

BS = {
    0x80: "InstallProtocolInterface", 0x88: "ReinstallProtocolInterface",
    0x90: "UninstallProtocolInterface", 0x98: "HandleProtocol",
    0xa8: "RegisterProtocolNotify", 0xb0: "LocateHandle",
    0xb8: "LocateDevicePath", 0x118: "OpenProtocol", 0x120: "CloseProtocol",
    0x128: "OpenProtocolInformation", 0x138: "LocateHandleBuffer",
    0x140: "LocateProtocol", 0x148: "InstallMultipleProtocolInterfaces",
    0x150: "UninstallMultipleProtocolInterfaces", 0xc0: "InstallConfigurationTable",
}
PRODUCE = {"InstallProtocolInterface", "InstallMultipleProtocolInterfaces",
           "ReinstallProtocolInterface"}


def guid_bytes(s):
    return uuid.UUID(s).bytes_le


def walk_fv(d, fv):
    hlen = struct.unpack_from("<H", d, fv + 0x30)[0]
    flen = struct.unpack_from("<Q", d, fv + 0x20)[0]
    off = fv + hlen
    end = fv + flen
    while off + 24 <= end:
        hdr = d[off:off + 24]
        if hdr == b"\xff" * 24:
            break
        size = int.from_bytes(hdr[20:23], "little")
        attr = hdr[19]
        hl = 24
        if attr & 0x01 and size == 0:  # large file
            size = struct.unpack_from("<Q", d, off + 24)[0]
            hl = 32
        if size < hl:
            break
        yield off, str(uuid.UUID(bytes_le=bytes(hdr[:16]))), hdr[18], d[off + hl:off + size]
        off = (off + size + 7) & ~7


def sections(body, base):
    o = 0
    while o + 4 <= len(body):
        sz = int.from_bytes(body[o:o + 3], "little")
        t = body[o + 3]
        hl = 4
        if sz == 0xffffff:
            sz = struct.unpack_from("<I", body, o + 4)[0]
            hl = 8
        if sz < hl:
            break
        yield t, base + o + hl, body[o + hl:o + sz]
        o = (o + sz + 3) & ~3


def pe_layout(img):
    if img[:2] == b"VZ":  # TE image
        return None
    pe = struct.unpack_from("<I", img, 0x3c)[0]
    if img[pe:pe + 4] != b"PE\0\0":
        return None
    nsec = struct.unpack_from("<H", img, pe + 6)[0]
    optsz = struct.unpack_from("<H", img, pe + 20)[0]
    st = pe + 24 + optsz
    secs = []
    for i in range(nsec):
        s = st + 40 * i
        name = img[s:s + 8].rstrip(b"\0").decode("latin1")
        vsz, va, rsz, rptr, _, _, _, _, ch = struct.unpack_from("<IIIIIIHHI", img, s + 8)
        secs.append((name, va, vsz, rptr, rsz, ch))
    return secs


def file_to_rva(secs, fo):
    for name, va, vsz, rptr, rsz, ch in secs:
        if rptr <= fo < rptr + rsz:
            return va + fo - rptr
    return None


def analyse(img, gb, md):
    secs = pe_layout(img)
    if not secs:
        return []
    rvas = []
    i = img.find(gb)
    while i >= 0:
        r = file_to_rva(secs, i)
        if r is not None:
            rvas.append(r)
        i = img.find(gb, i + 1)
    out = []
    for name, va, vsz, rptr, rsz, ch in secs:
        if not ch & 0x20000000:  # execute
            continue
        code = img[rptr:rptr + rsz]
        ins = list(md.disasm(code, va))
        page = {}
        for k, x in enumerate(ins):
            if x.id == 0:  # skipdata pseudo-instruction
                continue
            if x.mnemonic == "adrp":
                page[x.operands[0].reg] = x.operands[1].imm
                continue
            tgt = None
            if x.mnemonic == "add" and len(x.operands) == 3 and x.operands[2].type == capstone.arm64.ARM64_OP_IMM:
                b = page.get(x.operands[1].reg)
                if b is not None:
                    tgt = b + x.operands[2].imm
            elif x.mnemonic == "adr":
                tgt = x.operands[1].imm
            if tgt is None or tgt not in rvas:
                continue
            slot = "none"
            for j in range(k + 1, min(len(ins), k + 40)):
                y = ins[j]
                if y.mnemonic == "blr":
                    reg = y.operands[0].reg
                    # trace back to the ldr that set reg
                    for z in reversed(ins[max(0, k - 30):j]):
                        if z.mnemonic == "ldr" and z.operands[0].reg == reg and z.operands[1].type == capstone.arm64.ARM64_OP_MEM:
                            slot = BS.get(z.operands[1].mem.disp, "other+0x%x" % z.operands[1].mem.disp)
                            break
                    else:
                        slot = "blr-unknown"
                    break
                if y.mnemonic in ("bl", "b") and y.operands[0].type == capstone.arm64.ARM64_OP_IMM:
                    slot = "direct-bl@0x%x" % y.operands[0].imm
                    break
                if y.mnemonic == "ret":
                    break
            out.append((x.address, slot))
    return out


def main():
    gl = [l.rstrip("\n").split("\t") for l in open(sys.argv[1]) if l.strip()]
    d = open(sys.argv[2], "rb").read()
    fv = int(sys.argv[3], 0) if len(sys.argv) > 3 else 8
    md = capstone.Cs(capstone.CS_ARCH_ARM64, capstone.CS_MODE_ARM)
    md.detail = True
    md.skipdata = True  # do not stop at data words inside .text
    files = []
    for off, fg, ft, body in walk_fv(d, fv):
        ui, pe, peoff = fg, None, None
        for t, so, sb in sections(body, off + 24):
            if t == 0x15:
                ui = sb.decode("utf-16-le", "replace").rstrip("\0")
            elif t == 0x10:
                pe, peoff = sb, so
        files.append((off, ui, pe, peoff))
    print("ffs_files=%d pe_files=%d" % (len(files), sum(1 for f in files if f[2])))
    print("protocol\tdriver\tffs_off\tguid_file_offsets\txref_rva:call\tverdict")
    for pname, g in gl:
        gb = guid_bytes(g)
        total = 0
        for off, ui, pe, peoff in files:
            if not pe or gb not in pe:
                continue
            fos = []
            i = pe.find(gb)
            while i >= 0:
                fos.append("0x%x" % (peoff + i))
                i = pe.find(gb, i + 1)
            total += 1
            xr = analyse(pe, gb, md)
            calls = {s for _, s in xr}
            v = "PRODUCER" if calls & PRODUCE else ("CONSUMER" if xr else "NO-CODE-XREF")
            print("%s\t%s\t0x%x\t%s\t%s\t%s" % (pname, ui, off, ",".join(fos),
                  ",".join("0x%x:%s" % a for a in xr) or "-", v))
        if total == 0:
            print("%s\t-\t-\t0 hits\t-\tABSENT" % pname)


if __name__ == "__main__":
    main()
