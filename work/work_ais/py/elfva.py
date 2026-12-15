import struct,sys
def load(path):
    d=open(path,'rb').read()
    assert d[:4]==b'\x7fELF'
    is64 = d[4]==2
    if is64:
        phoff=struct.unpack_from('<Q',d,0x20)[0]; phentsz,phnum=struct.unpack_from('<HH',d,0x36)
    else:
        phoff=struct.unpack_from('<I',d,0x1c)[0]; phentsz,phnum=struct.unpack_from('<HH',d,0x2a)
    segs=[]
    for i in range(phnum):
        o=phoff+i*phentsz
        if is64:
            t,fl,off,va,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,o)
        else:
            t,off,va,pa,fsz,msz,fl,al=struct.unpack_from('<IIIIIIII',d,o)
        if t==1: segs.append((va,off,fsz,msz))
    return d,segs
def va2off(segs,va):
    for v,o,fs,ms in segs:
        if v<=va<v+fs: return o+va-v
    return None
