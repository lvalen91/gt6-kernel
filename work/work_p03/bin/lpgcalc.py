# replicate stock qpnp-lpg (4.14) period search and ACK 6.18 lpg_calc_freq for given periods
import sys
NS=10**9
def stock(period):
    sizes=[6,9]; clks=[1024,32768,19200000]; pre=[1,3,5,6]; exps=range(8)
    best=None; minclk=2**64; minper=2**64; cfgs={}
    for n,sz in enumerate(sizes):
        pcp=period>>sz
        for i in range(len(clks)-1,-1,-1):
            for j in range(4):
                for m in exps:
                    cp=(1<<m)*pre[j]*(NS//clks[i])
                    dlt=abs(pcp-cp)
                    if dlt<minclk:
                        minclk=dlt; cfgs[n]=dict(clk=clks[i],prediv=pre[j],exp=m,size=sz,best=cp)
        if n in cfgs:
            cfgs[n]['best']*=1<<sz
            pd=minclk<<sz
            if pd<minper: minper=pd; best=dict(cfgs[n])
    for n in (1,):
        if best['size']>=sizes[n]: break
        st=sizes[n]-best['size']
        if best['exp']>=st: best['size']=sizes[n]; best['exp']-=st
    return best
def up618(period):
    clks=[0,1024,32768,19200000]; pre=[1,3,5,6]; res=[6,9]
    best=None; be=2**64
    for i,r in enumerate(res):
        resolution=(1<<r)-1
        for cs in range(1,len(clks)):
            num=period*clks[cs]
            for dv in range(4):
                den=NS*pre[dv]*resolution
                if num<den: continue
                m=(num//den).bit_length()-1
                m=min(m,7)
                act=-(-(den*(1<<m))//clks[cs])
                err=period-act
                if err<be: be=err; best=dict(clk=clks[cs],prediv=pre[dv],exp=m,size=r,period_ns=act,hw_period_ns=round((1<<r)*pre[dv]*(1<<m)*NS/clks[cs]))
    return best
for p in map(int,sys.argv[1:]):
    s=stock(p); print('stock',p,s,'hw_period_ns',round((1<<s['size'])*s['prediv']*(1<<s['exp'])*NS/s['clk']))
    print('6.18 ',p,up618(p))
