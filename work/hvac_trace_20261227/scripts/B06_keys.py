import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from emu import *
def run(cmd, payload, mode=0, pre=None, n=80):
    f = Fw(); f.set_can_running(); f.w8(0x2000134b, mode)
    if pre: pre(f)
    f.can.clear(); f.uart.clear()
    f.send_cmd(cmd, payload, dispatch=True)
    f.drain(n)
    return f
which=sys.argv[1]
if which=='82':
    for mode in (0,1):
        for fan in ((1,0) if mode==0 else (None,)):
            for K in range(1,0x80):
                pre=(lambda f,fan=fan: f.w8(0x2000136a,fan)) if fan is not None else None
                f=run(0x82,[K,0],mode,pre)
                c=f.can_str(); u=[x for x in f.uart_str() if not x.startswith('2e 30')]
                if c or u: print('cmd82 mode=%d fan136a=%s K=%02x | CAN %s | UART(non-0x30) %s'%(mode,fan,K,' ; '.join(c),' ; '.join(u)))
elif which=='CB':
    for mode in (0,1):
        for K in range(0,0x100):
            f=run(0xCB,[K],mode)
            c=f.can_str(); u=f.uart_str()
            if c or u: print('cmdCB mode=%d K=%02x | CAN %s | UART %s'%(mode,K,' ; '.join(c),' ; '.join(u)))
elif which=='82form':
    # p1 form: [1,K] equals [K,0]?  and K|0x80
    for pl in ([1,0x0B],[0x0B,0],[0x8B,0],[0,0x0B],[2,0x0B]):
        f=run(0x82,pl,0); print('cmd82 payload=%s | CAN %s | UART %s'%(bytes(pl).hex(' '),' ; '.join(f.can_str()),' ; '.join(f.uart_str())))
