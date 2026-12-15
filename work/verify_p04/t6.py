XMAX,YMAX=1080,1920
def mirror_stock(cfg,mw=0,mh=0,origin=0):   # 0xffffff80088b6190-0x61e8
    w11=mw==0; w12=(cfg|6)==7; O=origin==1
    b16=O^(w11 and w12); w10=mh==0; w9=(cfg|5)==7
    return (0x10000 if b16 else 0)|int(O^(w10 and w9))
def swap_stock(cfg,ts=0): return 0 if cfg==9 else (ts if ts else int(cfg>3))   # 0x...5f34-5f54
def stock(x,y,cfg=6):                     # gtp_touch_key, PanelType!=0x50
    sw,mi=swap_stock(cfg),mirror_stock(cfg)
    if not((x|y)>=0 and (YMAX>=x or XMAX>=x) and (YMAX>=y or XMAX>=y)): return 'outside'
    if sw:                                  # 0x898-0x8c4
        if mi>=0x10000:
            t=YMAX-x; x = x if t<0 else t
        if mi&0xff: t=XMAX-y; nx = y if t<0 else t
        else: nx=y
        ny=x
    else:                                   # 0x90c-0x944
        nx = (x if XMAX-x<0 else XMAX-x) if mi>=0x10000 else x
        ny = (y if YMAX-y<0 else YMAX-y) if mi&0xff else y
    if nx>XMAX or ny>YMAX: return ('range-path',0,0)
    return (nx,ny)
def zxw(x,y,cfg=6):                       # zxw-io.c:467-491, 646-745
    swap = 0 if cfg==9 else int(cfg>3)
    origin1=False; mx=(cfg|6)==7; my=(cfg|5)==7
    mirror=(0x10000 if origin1!=mx else 0)|(1 if origin1!=my else 0)
    inside=(x|y)>=0 and (x<=YMAX or x<=XMAX) and (y<=YMAX or y<=XMAX)
    if not inside: return 'outside'
    if swap:
        if mirror&0x10000:
            t=YMAX-x
            if t>=0: x=t
        if mirror&0xff:
            t=XMAX-y; nx=t if t>=0 else y
        else: nx=y
        ny=x
    else:
        nx=(XMAX-x if XMAX-x>=0 else x) if mirror&0x10000 else x
        ny=(YMAX-y if YMAX-y>=0 else y) if mirror&0xff else y
    if nx>XMAX or ny>YMAX: return ('range-path',0,0)
    return (nx,ny)
print('cfg6 swap',swap_stock(6),'mirror %#x'%mirror_stock(6))
for p in [(0,0),(1919,1079),(960,540)]:
    print(p,'stock',stock(*p),'zxw',zxw(*p),'1080-y,x',(1080-p[1],p[0]))
print('cfg0:',[(p,stock(*p,cfg=0),zxw(*p,cfg=0)) for p in [(0,0),(1919,1079),(1081,5)]])
