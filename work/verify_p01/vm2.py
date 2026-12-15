import struct,sys
exec(open(sys.argv[2]).read().split('# T1')[0])
base=0xffffff8009618240; end=int(sys.argv[3],16)
hits=[]
for i in range((end-base)//8):
    va=base+8*i; r=rel.get(va); raw=struct.unpack_from('<Q',f,off(va))[0]
    s=cstr(r) if r else None
    if i>=0x28 and i<=0x30 or (s and '8008' in s) or s=='PM6125': print('idx %#x entryVA %x off %x raw %x rela_target %s %r'%(i,va,off(va),raw,hex(r) if r else None,s))
    if s=='PM8008': hits.append(i)
print('PM8008 indices',[hex(x) for x in hits],'entries',(end-base)//8)
