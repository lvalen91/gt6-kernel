import sys
from capstone import *
f=open(sys.argv[1],'rb').read()
md=Cs(CS_ARCH_ARM64,CS_MODE_ARM)
a=int(sys.argv[2],16); b=int(sys.argv[3],16)
for i in md.disasm(f[a:b],a):
    print('%#x: %s  %s %s'%(i.address,i.bytes.hex(' '),i.mnemonic,i.op_str))
