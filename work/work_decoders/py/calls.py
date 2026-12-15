import sys,re
fn=None; regs={}
targets=('icci_smbus_write_byte_data','icci_smbus_read_byte_data','icci_smbus_read_bytes_data','xs9922b_read_byte_data','xs9922b_write_byte_data','msleep','i2c_write_array','xs9922b_i2c_write_array')
for line in open(sys.argv[1]):
    m=re.match(r'^([0-9a-f]+) <(\S+)>:',line)
    if m: fn=m.group(2); regs={}; continue
    m=re.match(r'^\s*([0-9a-f]+):\s+(\S+)\s*(.*)$',line)
    if not m: continue
    addr,op,args=m.groups()
    a=[x.strip() for x in args.split('//')[0].split(',')]
    if op=='mov' and len(a)==2 and re.match(r'[wx][0-9]+$',a[0]):
        r=a[0][1:]
        if a[1] in('wzr','xzr'): regs[r]='0x00'
        elif a[1].startswith('#'): regs[r]='0x%02x'%(int(a[1][1:],0)&0xffffffff)
        elif re.match(r'[wx][0-9]+$',a[1]): regs[r]=regs.get(a[1][1:],'computed')
        else: regs[r]='computed'
        continue
    if re.match(r'(ldr|ldrb|ldrh|add|sub|asr|lsr|lsl|csel|orr|and|udiv|sdiv|madd|msub|ubfx|sxtw|neg|mul|cinc|csinc)$',op) and a and re.match(r'[wx][0-9]+$',a[0]):
        regs[a[0][1:]]='computed'
    if op=='movk' and a and re.match(r'[wx][0-9]+$',a[0]):
        regs[a[0][1:]]='computed'
    if op=='bl':
        t=re.search(r'<(\S+)>',args).group(1)
        if t in targets:
            print('\t'.join([fn,addr,t,regs.get('1','?'),regs.get('2','?'),regs.get('0','?')]))
        regs={k:v for k,v in regs.items() if int(k)>=19 and int(k)<=28}
