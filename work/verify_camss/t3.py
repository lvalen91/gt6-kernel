import re
L=open('/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/base_dtb0.dts').read().split('\n')
blk='\n'.join(L[9020:9088])
dt={}
for m in re.finditer(r'qcom,(i2c_\w+_mode) \{(.*?)\};',blk,re.S):
    dt[m[1]]={k.replace('-','_'):int(v,16) for k,v in re.findall(r'qcom,hw-([\w-]+) = <(0x[0-9a-f]+)>',m[2])}
src=open('up_cci.c').read().split('cci_v2_data = {')[1].split('};')[0]
up={}
for m in re.finditer(r'\.params\[(\w+)\] = \{(.*?)\}',src,re.S):
    up[m[1]]={k:int(v) for k,v in re.findall(r'\.(\w+) = (\d+)',m[2])}
for d,u in [('i2c_standard_mode','I2C_MODE_STANDARD'),('i2c_fast_mode','I2C_MODE_FAST'),('i2c_fast_plus_mode','I2C_MODE_FAST_PLUS')]:
    a,b=dt[d],up[u]
    for k in b: print(d,k,a.get(k),b[k],'OK' if a.get(k)==b[k] else 'MISMATCH')
    print(d,'extra dt keys',set(a)-set(b))
print('dt modes in range:',list(dt))
