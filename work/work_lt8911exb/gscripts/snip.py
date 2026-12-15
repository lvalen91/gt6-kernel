import sys
tsv=sys.argv[1]; func=sys.argv[2]; lo=int(sys.argv[3],16); hi=int(sys.argv[4],16)
for l in open(tsv):
    c=l.rstrip('\n').split('\t')
    if len(c)<9 or c[1]!=func: continue
    a=int(c[7].split()[0],16)
    if not (lo<=a<=hi): continue
    if c[5]=='read': print('\t/* read 0x%s */ ... /* 0x%x */' % (c[4][2:], a)); continue
    print('\tLT8911EXB_IIC_Write_byte(%s, %s);\t/* 0x%x */' % (c[4], c[5], a))
