import re, collections
RE_ROOT='/Volumes/stuff/projects/GT6-Kernel/re'
ORIG_ROOT='/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_re/orig'

# ---------- C comment splitter (respects string and char literals) ----------
def split_c(src):
    """Return list of (kind, text, start_offset); kind in 'code','comment'."""
    out=[]; i=0; n=len(src); buf_start=0
    def flush(end):
        if end>buf_start: out.append(('code',src[buf_start:end],buf_start))
    while i<n:
        c=src[i]
        if c=='"' or c=="'":
            q=c; i+=1
            while i<n and src[i]!=q:
                if src[i]=='\\': i+=1
                elif src[i]=='\n': break
                i+=1
            i+=1; continue
        if c=='/' and i+1<n and src[i+1]=='/':
            flush(i); j=i
            while j<n and src[j]!='\n':
                if src[j]=='\\' and j+1<n and src[j+1]=='\n': j+=1
                j+=1
            out.append(('comment',src[i:j],i)); i=j; buf_start=i; continue
        if c=='/' and i+1<n and src[i+1]=='*':
            flush(i); j=src.find('*/',i+2); j=n if j<0 else j+2
            out.append(('comment',src[i:j],i)); i=j; buf_start=i; continue
        i+=1
    flush(n)
    return out

def strip_c(src):
    return ''.join(t for k,t,_ in split_c(src) if k=='code')

def comments(src):
    return [(src.count('\n',0,o)+1,t) for k,t,o in split_c(src) if k=='comment']

# ---------- protected tokens ----------
LABELS=r'RAW|RUNTIME|DOC|CALC|INFERENCE|UNKNOWN|NOT RUN|FAILED'
TOKEN_RES=[
 re.compile(r'\b[0-9a-fA-F]{64}\b'),                 # sha256
 re.compile(r'\b0[xX][0-9a-fA-F]+\b'),               # hex
 re.compile(r'[\w.+\-]*[/][\w.+\-/]*[\w](?::\d+(?:-\d+)?)?'),  # paths (+ :line)
 re.compile(r'\b[\w.\-]+\.\w+:\d+(?:-\d+)?\b'),      # file:line
 re.compile(r'(?<![\w.])\d+(?:\.\d+)*\b'),           # numbers
 re.compile(r'\b(?:'+LABELS+r')\b'),                 # labels
 re.compile(r'"[^"\n]*"'),                           # double-quoted
 re.compile(r'`[^`\n]*`'),                           # backtick-quoted
 re.compile(r"(?<![A-Za-z])'[^'\n]+'(?![A-Za-z])"),  # single-quoted
 re.compile(r'\b[A-Za-z_]\w*_\w*\b'),                # identifiers with _
 re.compile(r'\b\w+\(\)'),                           # func()
 re.compile(r'\b[A-Z][A-Z0-9]{2,}\b'),               # REGNAMES / acronyms
 re.compile(r'\b[a-z]+[A-Z]\w*\b'),                  # camelCase ids
]
def tokens(s):
    c=collections.Counter()
    for r in TOKEN_RES:
        for m in r.findall(s): c[m]+=1
    return c
def missing_tokens(old,new):
    return +(tokens(old)-tokens(new))

# ---------- simple STE lint ----------
BAD={ 'via':'through/with/by','utilize':'use','utilise':'use','utilizes':'use','ensure':'make sure','ensures':'make sure',
 'perform':'do','performs':'do','performed':'did/done','obtain':'get','obtained':'got/get','obtains':'gets','since':'because (cause)/after (time)',
 'e.g.':'for example','i.e.':'that is','etc.':'remove or list items','etc':'remove','whereas':'but','whilst':'while','thus':'because of this/as a result','hence':'because of this',
 'therefore':'because of this','however':'but','additionally':'also','furthermore':'also','moreover':'also','prior':'before',
 'subsequently':'then/after','subsequent':'next/after','currently':'now','require':'must have/necessary','requires':'must have/necessary','required':'necessary',
 'provide':'give/supply','provides':'gives/supplies','provided':'given/supplied','determine':'find/identify','determines':'finds','determined':'found',
 'exist':'is/are','exists':'is','existing':'that is there/current','whether':'if','regarding':'about','identical':'same','sufficient':'enough',
 'retrieve':'get','retrieves':'gets','acquire':'get','acquires':'gets','assume':'(state fact)','assumed':'(state fact)','appears':'seems -> state fact or "possibly"',
 'likely':'possibly/probably','respectively':'(rewrite in order)','approx.':'approximately','don\'t':'do not','doesn\'t':'does not','isn\'t':'is not','can\'t':'cannot',
 'won\'t':'will not','aren\'t':'are not','wasn\'t':'was not','didn\'t':'did not','it\'s':'it is','i.e':'that is','e.g':'for example','vs':'compared with','vs.':'compared with',
 'basically':'(remove)','simply':'(remove)','just':'only','actually':'(remove)','obviously':'(remove)','essentially':'(remove)','typically':'usually','commonly':'usually',
 'implement':'(technical name ok) else do','leverage':'use','attempt':'try','attempts':'tries','commence':'start','terminate':'stop','initiate':'start','sufficiently':'enough',
 'numerous':'many','various':'different/many','facilitate':'help','indicates':'shows (indicate is approved)','contains':'(approved)',
}
APPROVED_OK={'indicates','contains'}
WORD_RE=re.compile(r"[A-Za-z][A-Za-z'.]*[A-Za-z.]|[A-Za-z]")
def strip_protected(s):
    for r in TOKEN_RES[6:9]: s=r.sub(' Q ',s)
    s=re.sub(r'\([^()]*\)',' ',s)  # parenthetical citations
    return s
def lint(s):
    issues=[]
    t=strip_protected(s)
    for w in re.findall(r"[A-Za-z][A-Za-z'.]*",t):
        wl=w.lower().rstrip('.') if w.lower() not in ('e.g.','i.e.','etc.','vs.','approx.') else w.lower()
        if wl in BAD and wl not in APPROVED_OK: issues.append(f'word:{w}->{BAD[wl]}')
    for sent in re.split(r'(?<=[.;!?])\s+',t):
        n=len(re.findall(r'\b[A-Za-z]{2,}\b',sent))
        if n>25: issues.append(f'long:{n}w')
    if re.search(r'\b(?:is|are|was|were|been|be)\s+\w+ed\b',t): issues.append('passive?')
    return issues
