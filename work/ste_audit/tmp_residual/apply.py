import os,shutil,sys,collections
os.chdir('/Volumes/stuff/projects/GT6-Kernel')
T='work/ste_audit/tmp_residual'
sys.path.insert(0,T); from edits import E
I='re/vendor/qcom_hal_interfaces/interfaces.tsv'
bulk=[]
for n,l in enumerate(open(os.path.join(T,'orig',I) if os.path.exists(os.path.join(T,'orig',I)) else I,encoding='utf-8'),1):
    c=l.rstrip('\n').split('\t')
    if len(c)>6 and 'ACDB cal via q6dsp' in c[6]: bulk.append((I,n,6,'ACDB cal via q6dsp','ACDB cal through q6dsp','"through" replaces "via"'))
    if len(c)>8 and c[8].endswith('; constants decoded from disassembly'): bulk.append((I,n,8,'; constants decoded from disassembly','; constants found in disassembly','"found" replaces "decoded"'))
E=E+bulk
byf=collections.OrderedDict()
for e in E: byf.setdefault(e[0],[]).append(e)
log=[]; err=0
for f,es in byf.items():
    o=os.path.join(T,'orig',f)
    if not os.path.exists(o):
        os.makedirs(os.path.dirname(o),exist_ok=True); shutil.copy2(f,o)
    lines=open(o,encoding='utf-8',newline='').read().split('\n')
    for f_,n,col,old,new,rule in es:
        line=lines[n-1]
        if col is None:
            cell=line
        else:
            cells=line.split('\t'); cell=cells[col]
        k=cell.count(old)
        if k!=1: print('MISS',f,n,col,k,old); err+=1; continue
        cell2=cell.replace(old,new)
        if col is None: lines[n-1]=cell2
        else: cells[col]=cell2; lines[n-1]='\t'.join(cells)
        rid = f'L{n}' if col is None else f'L{n} ({line.split(chr(9))[0][:40]})'
        hdr = '-' if col is None else open(o,encoding='utf-8').readline().rstrip('\n').split('\t')[col]
        log.append('\t'.join([f,rid,hdr,old,new,rule]))
    open(f,'w',encoding='utf-8',newline='').write('\n'.join(lines))
L='work/ste_audit/residual_changes.tsv'
open(L,'w',encoding='utf-8').write('file\trow id or line\tcolumn\told\tnew\trule\n'+'\n'.join(log)+'\n')
print('edits',len(log),'files',len(byf),'errors',err)
sys.exit(1 if err else 0)
