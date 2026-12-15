import sys,struct
d=open(sys.argv[1],'rb').read()
shoff=struct.unpack_from('<Q',d,0x28)[0]; shes,shnum,shstr=struct.unpack_from('<HHH',d,0x3a)
sh=[struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shes) for i in range(shnum)]
so=sh[shstr][4]
for i,s in enumerate(sh):
    n=d[so+s[0]:d.index(b'\0',so+s[0])].decode()
    print(i,n,'type',s[1],'addr',hex(s[3]),'off',hex(s[4]),'size',hex(s[5]),'entsize',s[9])
