import sys,re
# usage: cmpcfg.py 05_goodix_id.txt A01_cfg_arrays.out
live=None
for l in open(sys.argv[1]):
    if l.startswith('0x8047:'): live=bytes(int(x,16) for x in l.split(':')[1].split())
print('live len',len(live))
def ck(b,n):  # goodix 8-bit checksum over first n bytes
    return (-sum(b[:n]))&0xff
print('live checksum byte [184]=0x%02x calc(-sum[0:184])=0x%02x fresh[185]=0x%02x'%(live[184],ck(live,184),live[185]))
arrs={};cur=None
for l in open(sys.argv[2]):
    m=re.match(r'(\w+) va=0x([0-9a-f]+) len=(\d+)',l)
    if m: cur=m.group(1); arrs[cur]=b''; continue
    m=re.match(r'\s+\+[0-9a-f]+: (.*)',l)
    if m and cur: arrs[cur]+=bytes(int(x,16) for x in m.group(1).split())
for n,b in arrs.items():
    if len(b)<186: continue
    diff=[i for i in range(186) if b[i]!=live[i]]
    print('%-14s ver=0x%02x x=%d y=%d pts=%d sw1=0x%02x ck[184]=0x%02x calc=0x%02x fresh=0x%02x diffs_vs_live=%d (excl.ver/ck: %d)'%(n,b[0],b[1]|b[2]<<8,b[3]|b[4]<<8,b[5],b[6],b[184],ck(b,184),b[185],len(diff),len([i for i in diff if i not in (0,184,185)])))
print('live: ver=0x%02x x=%d y=%d pts=%d sw1=0x%02x sw2=0x%02x shake=0x%02x refresh(0x8056)=0x%02x'%(live[0],live[1]|live[2]<<8,live[3]|live[4]<<8,live[5],live[6],live[7],live[8],live[0xf]))
b=arrs['gtp_dat_8_9']
print('bytes differing live vs gtp_dat_8_9 (reg: live/stock):',' '.join('0x%04x:%02x/%02x'%(0x8047+i,live[i],b[i]) for i in range(186) if live[i]!=b[i]))
b=arrs['gtp_dat_8_9_1']
print('bytes differing live vs gtp_dat_8_9_1 (reg: live/stock):',' '.join('0x%04x:%02x/%02x'%(0x8047+i,live[i],b[i]) for i in range(186) if live[i]!=b[i]))
