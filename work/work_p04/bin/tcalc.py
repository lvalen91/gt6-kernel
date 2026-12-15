# Model of stock gtp_touch_key (0xffffff8008a88690) + zxw_get_touch_swap/mirror for given INI and touch_config.
# INI from 01_dmesg_touch.txt:4 cmdline: TouchType=1, ScreenOrigin=0, ScreenWidth=1920, ScreenHeight=1080, PanelType=0;
# TouchSwap/TouchMirrorWidth/TouchMirrorHeight/TouchWidth/TouchHeight absent -> 0.
INI=dict(TouchType=1,TouchSwap=0,TouchMirrorWidth=0,TouchMirrorHeight=0,ScreenOrigin=0,TouchWidth=0,TouchHeight=0,ScreenWidth=1920,ScreenHeight=1080,PanelType=0)
initialized = bool(INI['TouchType'] or INI['TouchWidth'] or INI['TouchHeight'])
tw = INI['TouchWidth'] or min(INI['ScreenWidth'],INI['ScreenHeight'])
th = INI['TouchHeight'] or max(INI['ScreenWidth'],INI['ScreenHeight'])
xmax,ymax=min(tw,th),max(tw,th)   # goodix_ts_probe 0xffffff8008a899dc-0xffffff8008a89a34
def swap(cfg):
    if not initialized: return 1
    if cfg==9: return 0
    return INI['TouchSwap'] or int(cfg>3)
def mirror(cfg):
    if cfg==9: return 0
    o1=INI['ScreenOrigin']==1
    mx=(INI['TouchMirrorWidth']==0) and ((cfg|6)==7)
    my=(INI['TouchMirrorHeight']==0) and ((cfg|5)==7)
    return (0x10000 if o1!=mx else 0)|(1 if o1!=my else 0)
def touch(x,y,cfg):
    inside=(x|y)>=0 and (x<=ymax or x<=xmax) and (y<=ymax or y<=xmax)
    if not inside: return ('offscreen-key',x,y)
    s,m=swap(cfg),mirror(cfg)
    if s:
        if m>=0x10000:
            t=ymax-x; x = x if t<0 else t
        if m&0xff:
            t=xmax-y; nx = y if t<0 else t
        else: nx=y
        ny=x
    else:
        if m>=0x10000:
            t=xmax-x; nx = x if t<0 else t
        else: nx=x
        if m&0xff:
            t=ymax-y; ny = y if t<0 else t
        else: ny=y
    if nx>xmax or ny>ymax: return ('out-of-range: key word + ABS_MT_ORIENTATION, reports 0,0',nx,ny)
    return ('report',nx,ny)
print('abs_x_max=%d abs_y_max=%d initialized=%d'%(xmax,ymax,initialized))
pts=[(0,0),(1919,0),(0,1079),(1919,1079),(960,540),(1920,1080)]
for cfg in (0,6):
    print('touch_config=%d swap=%d mirror=0x%x'%(cfg,swap(cfg),mirror(cfg)))
    for p in pts: print('  raw',p,'->',touch(p[0],p[1],cfg))
