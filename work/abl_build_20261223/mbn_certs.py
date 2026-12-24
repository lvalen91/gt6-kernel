#!/usr/bin/env python3
"""Print the MBN hash-segment header and the certificate chain of a signed Qualcomm ELF.

Usage: mbn_certs.py <image> [<cert_out_prefix>]
"""
import hashlib
import struct
import subprocess
import sys


def phdrs(d):
    cls = d[4]
    if cls == 1:
        phoff, = struct.unpack_from('<I', d, 0x1c)
        phentsize, phnum = struct.unpack_from('<HH', d, 0x2a)
        for i in range(phnum):
            t, off, va, pa, fsz, msz, fl, al = struct.unpack_from('<8I', d, phoff + i * phentsize)
            yield t, off, va, pa, fsz, msz, fl, al
    else:
        phoff, = struct.unpack_from('<Q', d, 0x20)
        phentsize, phnum = struct.unpack_from('<HH', d, 0x36)
        for i in range(phnum):
            t, fl, off, va, pa, fsz, msz, al = struct.unpack_from('<IIQQQQQQ', d, phoff + i * phentsize)
            yield t, off, va, pa, fsz, msz, fl, al


def main():
    path = sys.argv[1]
    prefix = sys.argv[2] if len(sys.argv) > 2 else None
    d = open(path, 'rb').read()
    print('file', path, 'sha256', hashlib.sha256(d).hexdigest(), 'elfclass', d[4] * 32)
    hs = None
    for p in phdrs(d):
        t, off, va, pa, fsz, msz, fl, al = p
        print('phdr type=%#x off=%#x va=%#x fsz=%#x msz=%#x flags=%#x' % (t, off, va, fsz, msz, fl))
        if (fl >> 24) & 7 == 2:
            hs = (off, fsz)
    if hs is None:
        print('no hash segment')
        return
    off, fsz = hs
    h = d[off:off + fsz]
    ver, = struct.unpack_from('<I', h, 4)
    if ver in (5, 6, 7):
        f = struct.unpack_from('<12I', h, 0)
        names = ['image_id', 'version', 'qti_sig_size', 'qti_cert_chain_size', 'image_size', 'code_size',
                 'sig_ptr', 'sig_size', 'cert_chain_ptr', 'cert_chain_size', 'qti_metadata_size', 'oem_metadata_size']
        hdr_len = 0x28 if ver == 5 else 0x30
        if ver == 5:
            f = f[:10]
            names = names[:10]
        for n, v in zip(names, f):
            print('  %s=%#x' % (n, v))
        meta = 0 if ver == 5 else f[10] + f[11]
        code_off = hdr_len + meta
        hashes = h[code_off:code_off + f[5]]
        sig_off = code_off + f[5]
        # The chain is read at sig_off + sig_size. This is the OEM chain only
        # when qti_sig_size is 0. If qti_sig_size > 0 (for example tz_a.bin),
        # the QTI signature and chain come first, and this reads the QTI chain
        # (audit fix 2026-12-23).
        cert_off = sig_off + f[7]
        chain = h[cert_off:cert_off + f[9]]
        if ver != 5:
            print('  qti_metadata', h[hdr_len:hdr_len + f[10]].hex())
            print('  oem_metadata', h[hdr_len + f[10]:hdr_len + f[10] + f[11]].hex())
        print('  hash_table_entries', len(hashes) // 48 if f[5] % 48 == 0 else 'n/a', '(sha384 if 48 byte)')
    else:
        print('  unknown mbn version', ver)
        return
    i = 0
    n = 0
    while i < len(chain) and chain[i] == 0x30 and chain[i + 1] == 0x82:
        ln = (chain[i + 2] << 8) | chain[i + 3]
        der = chain[i:i + 4 + ln]
        subj = subprocess.run(['openssl', 'x509', '-inform', 'der', '-noout', '-subject', '-issuer'],
                              input=der, capture_output=True).stdout.decode().strip().replace('\n', ' | ')
        print('  cert%d len=%d sha256=%s sha384=%s %s' % (n, len(der), hashlib.sha256(der).hexdigest(),
                                                       hashlib.sha384(der).hexdigest(), subj))
        if prefix:
            open('%s%d.der' % (prefix, n), 'wb').write(der)
        i += 4 + ln
        n += 1


if __name__ == '__main__':
    main()
