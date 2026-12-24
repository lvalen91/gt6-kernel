import sys, struct, glob
xbl = open(sys.argv[1], 'rb').read(); root = sys.argv[2]
SEC = 4096
seen = {}
for g in sorted(glob.glob(root + '/lun*/gpt_main*.bin')):
    b = open(g, 'rb').read()
    elba, n, esz = struct.unpack('<QII', b[SEC+72:SEC+88])
    for i in range(n):
        e = b[elba*SEC+i*esz: elba*SEC+(i+1)*esz]
        if e[:16] == b'\0'*16: continue
        nm = g.split('/')[-2] + ':' + e[56:128].decode('utf-16-le').rstrip('\0')
        t = e[:16]
        offs = []; p = xbl.find(t)
        while p != -1: offs.append(hex(p)); p = xbl.find(t, p+1)
        if offs: print(nm, ' '.join(offs))
