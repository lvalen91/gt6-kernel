import sys, struct, uuid, hashlib, glob
xbl = sys.argv[1]; root = sys.argv[2]
d = open(xbl, 'rb').read()
print('xbl', xbl, 'len', len(d), 'sha256', hashlib.sha256(d).hexdigest())
names = {}
SEC = 4096
for g in sorted(glob.glob(root + '/lun*/gpt_main*.bin')):
    b = open(g, 'rb').read()
    elba, n, esz = struct.unpack('<QII', b[SEC+72:SEC+88])
    for i in range(n):
        e = b[elba*SEC+i*esz: elba*SEC+(i+1)*esz]
        if e[:16] == b'\0'*16: continue
        nm = e[56:128].decode('utf-16-le').rstrip('\0')
        names.setdefault(e[:16], []).append(g.split('/')[-2] + ':' + nm)
for off in range(0x54700, 0x54800, 16):
    s = d[off:off+16]
    print(hex(off), str(uuid.UUID(bytes_le=s)), s.hex(), ','.join(names.get(s, ['-'])))
