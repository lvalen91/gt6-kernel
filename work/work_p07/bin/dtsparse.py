# line-based parser for dtc-decompiled DTS; returns list of nodes with path, line, props {name:(line,raw)}
import re,sys,json
def parse(path):
    nodes=[];stack=[]
    for i,l in enumerate(open(path,encoding='utf-8',errors='replace'),1):
        s=l.strip()
        m=re.match(r'^((?:[\w\-]+:\s*)*)([^\s=]+)\s*\{$',s)
        if m:
            name=m.group(2); lab=m.group(1)
            p=(stack[-1]['path'] if stack else '')
            path_=(p+'/'+name) if p not in ('','/') else ('/'+name if name!='/' else '/')
            if p=='' and name=='/': path_='/'
            n={'path':path_,'name':name,'label':lab,'line':i,'props':{},'end':None}
            nodes.append(n);stack.append(n);continue
        if s=='};':
            if stack: stack[-1]['end']=i; stack.pop()
            continue
        m=re.match(r'^([\w,#\-\.\+@]+)\s*(?:=\s*(.*))?;$',s)
        if m and stack:
            stack[-1]['props'][m.group(1)]=(i,m.group(2) if m.group(2) is not None else '')
    return nodes
def cells(raw):
    return [int(x,16) if x.startswith('0x') else int(x) for x in re.findall(r'0x[0-9a-fA-F]+|\b\d+\b',raw.split('<',1)[1].rsplit('>',1)[0])] if raw and '<' in raw else []
def strs(raw):
    return re.findall(r'"([^"]*)"',raw or '')
if __name__=='__main__':
    ns=parse(sys.argv[1]); print(len(ns))
