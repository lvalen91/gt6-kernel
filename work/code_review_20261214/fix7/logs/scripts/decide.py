import sys,re,collections,os
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
from loc import *
APPLY = len(sys.argv)>1 and sys.argv[1]=='--apply'
OUT='/Volumes/stuff/projects/GT6-Kernel/work/code_review_20261214/fix7/'
GEN_IN={'re/kernel/pr2000/spec_registers.tsv','re/kernel/lt8918/spec_registers.tsv','re/vendor/ais_camera/register_tables.tsv'}
P08={'re/platform/08_remoteprocs/'+f for f in ('subsystems.tsv','reserved_memory.tsv','smp2p_glink.tsv','rmtfs.tsv','firmware_images.tsv')}
A_RES={3,4,5,6,7,8,9,10,11,12,16,33,36,37,48,49,50,51,53,55,56,57,58,60,63,64,65,66,67,68,72,73,74,75,77,78,79,80,81,82,83,84,85,86,87,88,99,100,102,103,104,108,110,112,113,114,115,116,117,118,119,120,122,123,124,125,126,127,128,129,130,131,132,133}
A_FIRST={('re_changes.tsv',11):'The rewrite changed the code expression "panel_chip_type == 0x17" to "!= 0x17" and removed "unless".',
 ('re_changes.tsv',12):'"via" is in the bus selection expression "CCI (sensor_device_type==1 ...) via <function>, else <function>".',
 ('re_changes.tsv',88):'"via" is in the bus selection expression "CCI when s_ctrl->sensor_device_type==1, else QUP; via icci_smbus_*_byte_data(...)".',
 ('linux618_changes.tsv',5):'"via" is in the expression "-ENODEV -> port@1 via devm_drm_of_get_bridge()".',
 ('linux618_changes.tsv',26):'"via" is in the expression "DPCD 0x10a bit 0 via AUX -> ctx->scramble".',
 ('platform_changes.tsv',99):'"Else" is the branch word of a pseudo-code trace (assignments and calls: "When allow_bl_update == 0, store unset level. Else send DRM event and call c_conn->ops.set_backlight").',
 ('platform_changes.tsv',136):'"Else" starts the assignment branch "Else abs_x_max = min and abs_y_max = max of zxw_get_touch_width_height()". Only this fragment is reverted; the other changes of the cell are prose.'}
FRAG={('platform_changes.tsv',136):('In other cases, abs_x_max = min','Else abs_x_max = min')}
BORDER_C={('platform_changes.tsv',134):'Borderline. The old text is a sentence with a subject and a verb ("Type 4 needs client address 0x5d, else <log string>"). No code token changed.',
 ('platform_changes.tsv',140):'Borderline. The old text is a sentence ("count must be <= 240, else -EFAULT"). No code token changed. The other changes are word substitutions.',
 ('platform_changes.tsv',195):'Borderline. The old text is a sentence ("Init requires ... = 1, else <log string> and -ENODEV"). No code token changed.',
 ('platform_changes.tsv',7):'The "=" signs stand for the verb "is" in two prose statements ("Parent of L1/L2 = S6A"). They are not a formula.',
 ('platform_changes.tsv',166):'The "=" sign stands for the verb "is" in a prose statement ("resource id = the node rpm id").',
 ('platform_changes.tsv',80):'"~490 ms total" is a prose quantity. No program reads the cell.',
 ('residual_changes.tsv',13):'Prose sentence ("does not power down the display unless panel flag ..."). No operator or code operand in the changed words.',
 ('residual_changes.tsv',15):'Prose phrase ("bit 13 via override") in a sentence.',
 ('residual_changes.tsv',28):'Borderline. "(night when lamp on, else day)" has no operator and no code operand.',
 ('residual_changes.tsv',38):'Prose clause ("unless a table entry is added").',
 ('residual_changes.tsv',52):'Borderline. Full sentence with a subject and a verb ("It returns 4 when i2c_transfer returns 1, else the i2c_transfer value."). No operator.',
 ('residual_changes.tsv',89):'Prose clause ("meaning UNKNOWN unless stated.").',
 ('residual_changes.tsv',137):'Borderline. Full sentence ("It uses the detected mode, else the first usable mode (NTSC)."). No operator.',
 ('residual_changes.tsv',141):'Prose noun phrase ("ACDB cal via q6dsp") in the upstream_equivalent text.'}
tok=re.compile(r'==|!=|<=|>=|->|<<|>>|&&|\|\||[=<>~^|&*+?]|0x[0-9a-fA-F]+|\b\d[\d.]*\b|\b[A-Za-z]+_[A-Za-z0-9_]*\b|\b[a-z]+[A-Z][A-Za-z0-9]*\b|\b\w+\(\)')
ALL=load()
T=[r for r in ALL if r['file'].endswith('.tsv') and r['file'].startswith(('re/','linux-6.18/')) and r['kind'] in('','tsv-cell')]
excl=collections.Counter()
for r in ALL:
    if r not in T:
        excl[(r['src'], r['kind'] or ('re/ C or H file' if r['file'].startswith('re/') else 'document (.md)'))]+=1
# residual group classes
grp={}
for r in T:
    if r['src']=='residual_changes.tsv':
        grp.setdefault((r['old'],r['new']),[]).append(r)
res_a={}
for k,v in grp.items():
    if v[0]['n'] in A_RES:
        for r in v: res_a[r['n']]=v[0]['n']
def reason_a(r):
    o=r['old']; kws=[w for w in ('else','Else','unless','returns','return','via','when') if re.search(r'\b%s\b'%w,o) and not re.search(r'\b%s\b'%w,r['new'])] or [w for w in ('else','Else') if re.search(r'\b%s\b'%w,o)]
    ops=sorted(set(tok.findall(o)))[:6]
    return 'The old text is a conditional expression or a formula. Branch word: %s. Code operands in the old text: %s.'%(', '.join('"%s"'%k for k in kws) or '-',' '.join(ops) or '(values and names)')
def classify(r):
    key=(r['src'],r['n'])
    cls=[];why=[]
    if key in A_FIRST: cls.append('a'); why.append(A_FIRST[key])
    elif r['src']=='residual_changes.tsv' and r['n'] in res_a: cls.append('a'); why.append(reason_a(r))
    if r['file'] in GEN_IN:
        cls.append('b'); why.append('Generator input file: gen_cam_tables.py and xcheck.py parse each row of this file with the csv module.')
    elif r['file'] in P08:
        s=locate(r)
        hdr=lines(r['file'])[0].split('\t')
        if s[2] is not None and (s[2]==0 or hdr[s[2]] in('evidence','file:line')):
            cls.append('b'); why.append('work/verify_p08/sample.py or sample2.py parses this column.')
    if not cls:
        if key in BORDER_C: why.append(BORDER_C[key])
        elif r['src']=='residual_changes.tsv':
            g=grp[(r['old'],r['new'])][0]
            why.append(BORDER_C.get(('residual_changes.tsv',g['n']),'Prose: a word or a sentence of a description changed (%s). No operator or code operand changed.'%r['rule'][:80]))
        else:
            a=collections.Counter(tok.findall(r['old'])); b=collections.Counter(tok.findall(r['new']))
            why.append('Prose: the sentence structure or a word changed. The code tokens of the old and the new text are equal (token compare).' if a==b else 'Prose.')
        return 'c',' '.join(why)
    return '+'.join(cls),' '.join(why)
# per cell processing
cells=collections.OrderedDict()
for r in T:
    s=locate(r)
    r['_cls'],r['_why']=classify(r)
    r['_loc']=s
    cells.setdefault((r['file'],s[1],s[2]),[]).append(r)
dec=[];rev=[];edits={}
for (f,ln,ci),rs in cells.items():
    if ln is None or ci is None:
        for r in rs:
            r['_state']='NOT FOUND: '+r['_loc'][0]; r['_dec']='not reverted (the audit row has no usable line or column)' if r['_cls']!='c' else 'keep'
        continue
    cur=lines(f)[ln-1].split('\t')[ci]
    orig=cur
    res=[r for r in rs if r['src']=='residual_changes.tsv']; first=[r for r in rs if r['src']!='residual_changes.tsv']
    for r in reversed(res):
        k=cur.count(r['new'])
        r['_state']='EQUAL (the NEW text occurs %d time(s) in the current cell)'%k if k else 'NOT EQUAL (the NEW text is not in the current cell)'
        if r['_cls']=='c': r['_dec']='keep'; continue
        if k==1:
            cur=cur.replace(r['new'],r['old']); r['_dec']='reverted'
            rev.append((r,r['new'],r['old']))
        else: r['_dec']='not reverted (state check failed)'
    for r in first:
        key=(r['src'],r['n'])
        # expected current text of a first-pass row: its NEW text with the later residual rows that stay
        exp=r['new']
        kept=[x for x in res if x.get('_dec')!='reverted']
        for x in kept:
            if exp.count(x['old'])==1: exp=exp.replace(x['old'],x['new'])
        if cur==r['new']: r['_state']='EQUAL (cell = NEW text%s)'%(' after the revert of the later residual rows' if cur!=orig else '')
        elif cur==exp: r['_state']='EQUAL through the later residual rows that stay (cell = NEW text + residual changes)'
        else: r['_state']='NOT EQUAL'
        if r['_cls']=='c': r['_dec']='keep'; continue
        if key in FRAG:
            a,b=FRAG[key]
            if cur.count(a)==1 and b in r['old']:
                cur=cur.replace(a,b); r['_dec']='reverted (fragment only)'; rev.append((r,a,b))
            else: r['_dec']='not reverted (state check failed)'
        elif cur==r['new']:
            cur=r['old']; r['_dec']='reverted'; rev.append((r,r['new'],r['old']))
        elif cur==exp:
            # keep the residual prose changes that stay: old text + kept residual changes
            tgt=r['old']; ok=True
            for x in kept:
                if tgt.count(x['old'])==1: tgt=tgt.replace(x['old'],x['new'])
                else: ok=False
            if ok: r['_dec']='reverted (the later residual prose change of the cell stays)'; rev.append((r,cur,tgt)); cur=tgt
            else: r['_dec']='not reverted (a later residual row changed the cell)'
        else: r['_dec']='not reverted (state check failed)'
    if cur!=orig: edits[(f,ln,ci)]=(orig,cur)
# output
def w(path,hdr,rows):
    with open(path,'w',newline='') as fo:
        fo.write('\t'.join(hdr)+'\n')
        for row in rows:
            assert all('\t' not in str(c) and '\n' not in str(c) for c in row),row
            fo.write('\t'.join(str(c) for c in row)+'\n')
cnt=collections.Counter((r['_cls'],r['_dec'].split(' (')[0]) for r in T)
for k,v in sorted(cnt.items()): print(v,k)
print('excluded',dict(excl))
print('cells to change',len(edits),'files',len({k[0] for k in edits}),'revert rows',len(rev))
for r in T:
    if r['_cls']!='c' and not r['_dec'].startswith('reverted') or r['_state'].startswith(('NOT','NO ')): print('PROBLEM',r['src'],r['n'],r['file'],r['row'],r['_cls'],r['_dec'],r['_state'])
if APPLY:
    w(OUT+'decisions.tsv',['audit file','audit line','target file','row id or line','column','class (a/b/c)','decision','state check (current cell and NEW text)','reason'],
      [(r['src'],r['n'],r['file'],r['row'],r['col'],r['_cls'],r['_dec'],r['_state'],r['_why']) for r in T])
    w('/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/revert_rule_1_1.tsv',['file','row id or line','column','reverted from (STE text)','reverted to (old text)','class a/b','reason'],
      [(r['file'],'L%d (%s; %s:%d)'%(r['_loc'][1],r['row'],r['src'],r['n']),r['col'],a,b,r['_cls'],r['_why']) for r,a,b in rev])
    byf=collections.defaultdict(list)
    for (f,ln,ci),(o,c) in edits.items(): byf[f].append((ln,ci,o,c))
    for f,es in byf.items():
        L=lines(f)
        for ln,ci,o,c in es:
            cs=L[ln-1].split('\t'); assert cs[ci]==o; cs[ci]=c; L[ln-1]='\t'.join(cs)
        with open(P+f,'w',newline='',encoding='utf-8') as fo: fo.write('\n'.join(L))
    w(OUT+'logs/A3_changed_cells.tsv',['file','line','column index (1 = first)','cell before','cell after'],[(f,ln,ci+1,o,c) for (f,ln,ci),(o,c) in edits.items()])
    print('APPLIED',len(byf),'files')
