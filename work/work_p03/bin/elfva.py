import sys, struct
# usage: elfva.py ELF cmd args ; cmds: str VA | ofm VA (dump of_device_id entries) | q VA n (qwords) | off VA
f=open(sys.argv[1],'rb'); d=f.read()
assert d[:4]==b'\x7fELF'
phoff=struct.unpack_from('<Q',d,0x20)[0]; phnum=struct.unpack_from('<H',d,0x38)[0]; phes=struct.unpack_from('<H',d,0x36)[0]
segs=[]
for i in range(phnum):
    t,fl,off,va,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,phoff+i*phes)
    if t==1: segs.append((va,off,fsz))
def v2o(va):
    for s,o,z in segs:
        if s<=va<s+z: return o+va-s
    return None
def cstr(va):
    o=v2o(va)
    if o is None: return None
    e=d.index(b'\0',o); return d[o:e].decode('latin1')
cmd=sys.argv[2]; va=int(sys.argv[3],16)
if cmd=='off': print(hex(v2o(va)))
elif cmd=='str': print(repr(cstr(va)))
elif cmd=='q':
    o=v2o(va)
    for i in range(int(sys.argv[4])): print(hex(va+8*i), hex(struct.unpack_from('<Q',d,o+8*i)[0]))
elif cmd=='ofm':
    # struct of_device_id: name[32], type[32], compatible[128], data ptr = 200 bytes
    o=v2o(va); i=0
    while True:
        e=d[o+200*i:o+200*(i+1)]
        name=e[:32].split(b'\0')[0]; typ=e[32:64].split(b'\0')[0]; comp=e[64:192].split(b'\0')[0]; data=struct.unpack_from('<Q',e,192)[0]
        print('entry',i,'va',hex(va+200*i),'fileoff',hex(o+200*i),'name',name,'type',typ,'compatible',comp,'data',hex(data))
        if not (name or typ or comp): break
        i+=1
elif cmd=='i2cid':
    # struct i2c_device_id: name[20], ulong driver_data = 24 bytes
    o=v2o(va); i=0
    while True:
        e=d[o+24*i:o+24*(i+1)]; n=e[:20].split(b'\0')[0]
        print('entry',i,'va',hex(va+24*i),'name',n,'data',hex(struct.unpack_from('<Q',e,16+0)[0] if False else struct.unpack_from('<Q',e,16)[0] ))
        if not n: break
        i+=1
