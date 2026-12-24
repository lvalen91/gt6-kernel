import sys, struct, hashlib
for path in sys.argv[1:]:
    d = open(path, 'rb').read()
    print('==', path, 'sha256', hashlib.sha256(d).hexdigest())
    if d[:4] != b'\x7fELF':
        print('not ELF'); continue
    is64 = d[4] == 2
    if is64:
        phoff = struct.unpack('<Q', d[0x20:0x28])[0]; phentsize, phnum = struct.unpack('<HH', d[0x36:0x3a])
    else:
        phoff = struct.unpack('<I', d[0x1c:0x20])[0]; phentsize, phnum = struct.unpack('<HH', d[0x2a:0x2e])
    for i in range(phnum):
        p = d[phoff+i*phentsize: phoff+(i+1)*phentsize]
        if is64:
            ptype, pflags, off, va, pa, fsz = struct.unpack('<IIQQQQ', p[:40])
        else:
            ptype, off, va, pa, fsz, msz, pflags = struct.unpack('<IIIIIII', p[:28])
        if ((pflags >> 24) & 7) == 2:
            h = struct.unpack('<12I', d[off:off+48])
            print('hash_seg_off', hex(off), 'mbn_version', h[1], 'qti_metadata_size', h[10], 'oem_metadata_size', h[11])
            if h[1] != 6:
                print('not v6'); break
            mo = off + 48
            for nm, sz in (('qti', h[10]), ('oem', h[11])):
                if sz >= 120:
                    m = struct.unpack('<30I', d[mo:mo+120])
                    print(nm, 'meta_major', m[0], 'minor', m[1], 'sw_id', hex(m[2]), 'hw_id', hex(m[3]), 'oem_id', hex(m[4]),
                          'root_cert_index', m[28], 'anti_rollback_version', m[29], 'at_file_off', hex(mo+116))
                else:
                    print(nm, 'metadata size', sz)
                mo += sz
            break
    else:
        print('no hash segment')
