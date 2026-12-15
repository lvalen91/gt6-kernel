# convert Ghidra decompile (raw, decomp3) into cleaned C text for one function file
import sys,re,os;sys.path.insert(0,os.path.dirname(__file__));from kel import *
KL={'0':'KERN_EMERG','1':'KERN_ALERT','2':'KERN_CRIT','3':'KERN_ERR','4':'KERN_WARNING','5':'KERN_NOTICE','6':'KERN_INFO','7':'KERN_DEBUG','c':'KERN_CONT','d':'KERN_DEFAULT'}
def cstrlit(s):
    return '"'+s.decode('latin1').replace('\\','\\\\').replace('"','\\"').replace('\n','\\n').replace('\r','\\r').replace('\t','\\t')+'"'
def const(v):
    try: b=rd(v,400)
    except Exception: return None
    s=b.split(b'\0')[0]; pre=''
    if len(s)>=2 and s[0]==1 and chr(s[1]) in KL: pre=KL[chr(s[1])]+' '; s=s[2:]
    if (rd(v-1,1)==b'\0' or len(s)>=4) and v<0xffffff800a000000 and v>=0xffffff8009000000 and all(32<=c<127 or c in (9,10,13) for c in s):
        if pre and len(s)>=2 and s[0]==1: # double level
            pre+=KL.get(chr(s[1]),'')+' '; s=s[2:]
        return pre+cstrlit(s)
    n=sym(v)
    if '+' not in n: return '&'+n if not (0xffffff8008080000<=v<0xffffff8009200000) else n
    b,o=n.split('+'); o=int(o,16)
    if v>=0xffffff8009200000 and o<0x400 and b in ('g_stMipiRxResolution','g_szLt9211cStrRxFormat','g_szStrRxFormat','g_szStrTxFormat','ptn_timing','resolution','g_stLvdsRxVidTiming','g_stTtlRxResolution') or b.startswith('pattern_'):
        return '((u8 *)&%s + 0x%x)'%(b,o)
    return None
WID={'c':'u8','b':'u8','s':'u16','i':'s32','u':'u32','l':'s64','p':'void *','pc':'fnptr','pb':'u8 *','pu':'void *','uRam':'?'}
def gv(m):
    pfx=m.group(1); a=int(m.group(2),16)
    n=sym(a)
    if '+' in n: base,off=n.split('+'); off=int(off,16)
    else: base,off=n,0
    w={'c':8,'b':8,'s':16,'i':32,'l':64,'u':0,'p':64,'pc':64,'pb':64,'pu':64}.get(pfx,0)
    if off==0 and w: return base
    return 'GV%s(%s, 0x%x)'%(w if w else '', base, off)
def clean(t):
    t=re.sub(r'/\* WARNING: Globals starting with .*?\*/\n\n?','',t)
    t=re.sub(r'\n\s*\w+ = ___stack_chk_guard;','',t)
    t=re.sub(r'\n\s*if \(___stack_chk_guard != \w+\) \{\n\s*/\* WARNING: Subroutine does not return \*/\n\s*__stack_chk_fail\([^)]*\);\n\s*\}','',t)
    t=re.sub(r'\(char \*\)(0xffffff80[0-9a-f]{8})',r'\1',t)
    def rc(m):
        v=int(m.group(0),16); c=const(v)
        return c if c else m.group(0)
    t=re.sub(r'0xffffff80[0-9a-f]{8}',rc,t)
    t=re.sub(r'\b(pc|pb|pu|c|b|s|i|u|l|p)Ram(ffffff80[0-9a-f]{8})\b',gv,t)
    t=re.sub(r'\b([A-Za-z_]\w*)\._(\d+)_(\d+)_',lambda m:'GV%d(%s, %d)'%(8*int(m.group(3)),m.group(1),int(m.group(2))),t)
    def us(m):
        x=m.group(1)
        if x in NAME and ('_'+x) not in NAME: return x
        return m.group(0)
    t=re.sub(r'\b_([A-Za-z]\w*)',us,t)
    t=t.replace('___stack_chk_guard','__stack_chk_guard')
    for a,b in [('undefined1','u8'),('undefined2','u16'),('undefined4','u32'),('undefined8','u64'),('undefined ','u8 '),('ulong','unsigned long'),('uint','u32'),('ushort','u16'),('byte','u8')]:
        t=re.sub(r'\b'+a.strip()+r'\b',b.strip(),t)
    ESC={'0':0,'a':7,'b':8,'t':9,'n':10,'v':11,'f':12,'r':13,'\\':92,"'":39,'"':34}
    def ch(m):
        x=m.group(1)
        if x.startswith('\\x'): v=int(x[2:],16)
        elif x.startswith('\\'): v=ESC.get(x[1:],None)
        else: v=ord(x)
        return m.group(0) if v is None else '0x%x'%v
    t=re.sub(r"'(\\x[0-9a-fA-F]{1,2}|\\.|[^'\\])'",ch,t)
    t=re.sub(r'\n{3,}','\n\n',t)
    return t
if __name__=='__main__':
    print(clean(open(sys.argv[1]).read()))
