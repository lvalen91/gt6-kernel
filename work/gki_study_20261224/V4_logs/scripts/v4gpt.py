import sys, struct, zlib, uuid, hashlib
SEC = 4096
for path in sys.argv[1:]:
    d = open(path, 'rb').read()
    h = d[SEC:SEC+92]
    sig, rev, hsz, hcrc, _, cur, bak, first, last, dguid, elba, n, esz, ecrc = struct.unpack('<8sIIIIQQQQ16sQIII', h)
    hh = bytearray(d[SEC:SEC+hsz]); hh[16:20] = b'\0\0\0\0'
    ents = d[elba*SEC: elba*SEC + n*esz]
    print('==', path, 'sha256', hashlib.sha256(d).hexdigest())
    print('sig', sig, 'hdr_crc_ok', zlib.crc32(bytes(hh)) == hcrc, 'ent_crc_ok', zlib.crc32(ents) == ecrc,
          'first_usable', first, 'last_usable', last, 'n_entries', n, 'entry_size', esz, 'entries_bytes_in_file', len(ents))
    used = []
    for i in range(n):
        e = ents[i*esz:(i+1)*esz]
        t = e[:16]
        if t == b'\0'*16:
            continue
        f, l = struct.unpack('<QQ', e[32:48])
        name = e[56:128].decode('utf-16-le').rstrip('\0')
        used.append((f, l, name, str(uuid.UUID(bytes_le=t))))
    used.sort()
    for f, l, name, t in used:
        print('%-16s first=%d last=%d bytes=%d type=%s' % (name, f, l, (l-f+1)*SEC, t))
    maxl = max(u[1] for u in used)
    print('used', len(used), 'free_entries', n-len(used), 'max_last_lba', maxl,
          'free_after_last_bytes', (last-maxl)*SEC, 'MiB', round((last-maxl)*SEC/2**20, 2))
