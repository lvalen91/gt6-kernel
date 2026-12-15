import sys,struct
sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_ais/py')
from elfva import *
R='<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/bk_fs/system/system/'
def rd(d,s,va,fmt): return struct.unpack_from(fmt,d,va2off(s,va))[0]
d,s=load(R+'lib64/libais_pr2000.so')
lanes=0x0202040204020202
print("pr2000 camera_status\twidth\theight\tline_len(+0x4134)\tframe_len(+0x4136)\tpixclk(+0x4138)\tf4144\tf4148\tlane_mask(+0x43a6)\tlane_cnt(+0x43a4)")
for i in range(8):
    print(i+1, rd(d,s,0xc58+4*i,'<i'), rd(d,s,0xc18+4*i,'<i'), rd(d,s,0xbe8+2*i,'<H'), rd(d,s,0xc08+2*i,'<H'), rd(d,s,0xc38+4*i,'<I'), rd(d,s,0xc78+4*i,'<f'), rd(d,s,0xc98+4*i,'<f'), hex(rd(d,s,0xbf8+2*i,'<H')), (lanes>>(8*i))&0xff, sep='\t')
d,s=load(R+'lib64/libais_lt8918.so')
print("lt8918 sys.lt8918.video\twidth\theight\tline_len\tframe_len\tpixclk\tf4144\tf4148")
for i in range(7):
    print(i+2, rd(d,s,0xce0+4*i,'<i'), rd(d,s,0xcc4+4*i,'<i'), rd(d,s,0xc50+2*i,'<H'), rd(d,s,0xc7c+2*i,'<H'), rd(d,s,0xc60+4*i,'<I'), rd(d,s,0xc8c+4*i,'<f'), rd(d,s,0xca8+4*i,'<f'), sep='\t')
d,s=load(R+'lib64/libais_xs9922b.so')
print("xs9922b 0x7d0:", struct.unpack_from('<ii',d,va2off(s,0x7d0)), "0x7d8:", struct.unpack_from('<ii',d,va2off(s,0x7d8)))
