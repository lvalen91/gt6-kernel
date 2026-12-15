clk=[0,1024,32768,19200000]; pre=[1,3,5,6]; res=[6,9]
def ilog2(x): return x.bit_length()-1
def calc(period):
    minp=(10**9*((1<<res[0])-1))//clk[-1]
    if period<=minp: return None
    maxp=(10**9*(1<<9)*6*(1<<7))//1024
    period=min(period,maxp)
    best=(2**32-1,None)
    for i,r in enumerate(res):
        R=(1<<r)-1
        for cs in range(1,4):
            num=period*clk[cs]
            for di,p in enumerate(pre):
                den=10**9*p*R
                if num<den: continue
                m=min(ilog2(num//den),7)
                act=-(-(den*(1<<m))//clk[cs])
                err=(period-act)&0xffffffff
                if err<best[0]: best=(err,(r,clk[cs],p,m,act))
    return best[1]
for p in (100000,106458,106459,106496,110000):
    print(p,calc(p))
