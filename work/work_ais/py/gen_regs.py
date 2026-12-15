import sys, struct, hashlib
sys.path.insert(0, '<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_ais/py')
from elfva import load, va2off

ROOT = '<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/bk_fs/system/system/'
OUT = sys.argv[1]

def sha(p):
    return hashlib.sha256(open(ROOT + p, 'rb').read()).hexdigest()

# (backend, lib, table name, referencing function @VA, VA, count, slave8, addr_type, data_type)
TABLES = [
 ('xs9922b','lib64/libais_xs9922b.so','init_1080p_part1','xs9922b_sensor_init_1080p_setting@0x3180',0x1d9a0,0x15b,0x60,2,1),
 ('xs9922b','lib64/libais_xs9922b.so','init_1080p_part2','xs9922b_sensor_init_1080p_setting@0x3180',0x1e478,0x1eb,0x60,2,1),
 ('xs9922b','lib64/libais_xs9922b.so','init_720p_part1','xs9922b_sensor_init_720p_setting@0x3354',0x1f3d0,0x15b,0x60,2,1),
 ('xs9922b','lib64/libais_xs9922b.so','init_720p_part2','xs9922b_sensor_init_720p_setting@0x3354',0x1fea8,0x1fd,0x60,2,1),
 ('xs9922b','lib64/libais_xs9922b.so','start_stream','xs9922b_sensor_start_stream@0x26c0',0x20e90,0xc,0x60,2,1),
 ('xs9922b','lib64/libais_xs9922b.so','stop_stream','xs9922b_sensor_stop_stream@0x2944',0x20ef0,0x5,0x60,2,1),
 ('pr2000','lib64/libais_pr2000.so','init_setting_part1','pr2000_sensor_init_setting@0x153c',0x1cce0,1,0xb8,1,1),
 ('pr2000','lib64/libais_pr2000.so','init_setting_part2','pr2000_sensor_init_setting@0x153c',0x1cce8,1,0xb8,1,1),
]
# pr2000 per camera_status tables (start: 9 entries, stop: 4 entries)
pr_start = {1:0x42a0,2:0x4308,3:0x4510,4:0x43d8,5:0x44a8,6:0x4440,7:0x4578,8:0x4370}
pr_stop  = {1:0x42e8,2:0x4350,3:0x4558,4:0x4420,5:0x44f0,6:0x4488,7:0x45c0,8:0x43b8}
for k in range(1,9):
    TABLES.append(('pr2000','lib64/libais_pr2000.so','start_stream_camera_status_%d'%k,'pr2000_sensor_start_stream@0x1728',pr_start[k],9,0xb8,1,1))
for k in range(1,9):
    TABLES.append(('pr2000','lib64/libais_pr2000.so','stop_stream_camera_status_%d'%k,'pr2000_sensor_stop_stream@0x1940',pr_stop[k],4,0xb8,1,1))
TABLES += [
 ('lt8918','lib64/libais_lt8918.so','detect_probe_write','lt8918_sensor_detect_device@0x1380',0x1b9a8,2,0x40,1,1),
 ('lt8918','lib64/libais_lt8918.so','init_setting_part1','lt8918_sensor_init_setting@0x169c',0x1b9b8,1,0x40,1,1),
 ('lt8918','lib64/libais_lt8918.so','init_setting_part2','lt8918_sensor_init_setting@0x169c',0x1b9c0,1,0x40,1,1),
 ('lt8918','lib64/libais_lt8918.so','start_stream','lt8918_sensor_start_stream@0x1898',0x1b9c8,1,0x40,1,1),
 ('lt8918','lib64/libais_lt8918.so','stop_stream','lt8918_sensor_stop_stream@0x1a04',0x1b9d0,1,0x40,1,1),
]

hdr = ['backend','table','slave_addr_8bit','slave_addr_7bit','addr_type','data_type','index','reg','value','delay','file','file_offset','va','sha256','evidence_note']
rows = []
cache = {}
for be, lib, name, fn, va, n, slv, at, dt in TABLES:
    if lib not in cache:
        cache[lib] = (load(ROOT + lib), sha(lib))
    (d, segs), h = cache[lib]
    off = va2off(segs, va)
    for i in range(n):
        r, v, dl = struct.unpack_from('<HHI', d, off + i * 8)
        rows.append([be, name, '0x%02x' % slv, '0x%02x' % (slv >> 1), str(at), str(dt), str(i),
                     '0x%04x' % r, '0x%02x' % v if v < 0x100 else '0x%04x' % v, str(dl),
                     lib, '0x%x' % (off + i * 8), '0x%x' % (va + i * 8), h,
                     'struct camera_i2c_reg_array{u16 reg,u16 data,u32 delay}; table ptr+count loaded in %s; count=%d' % (fn, n)])

# dynamic writes built in code (not tables)
xs = 'lib64/libais_xs9922b.so'; hx = sha(xs)
for src in range(4):
    base = src << 12
    for reg_lo, par in ((0x106,'QCARCAM_PARAM_CONTRAST(6): v=0x80 if x==0; x*128+0x7f if x>0; x*128+0x80 if x<0'),
                        (0x107,'QCARCAM_PARAM_BRIGHTNESS(5): v=x*127 if x>=0 else ((-x*128)^0xff)+1'),
                        (0x108,'QCARCAM_PARAM_SATURATION(0x13): same formula as CONTRAST'),
                        (0x109,'QCARCAM_PARAM_HUE(0x12): same formula as BRIGHTNESS')):
        rows.append(['xs9922b','param_config_src_id_%d' % src,'0x60','0x30','2','1','0',
                     '0x%04x' % (base + reg_lo),'computed','2',xs,'code 0x2dc8-0x317c','0x2dc8',hx,
                     'xs9922b_sensor_param_config@0x2dc8 switch(src_id) selects reg; delay field=2 (CONCAT62(0x20000/0x20080,...)); %s' % par])
rows.append(['xs9922b','detect_read_chip_id','0x60','0x30','2','2','0','0x40f0','expect 0x9999','0',xs,'0x73c4 (sensor_lib+0x3124/0x3126)','0x83c4',hx,
             'xs9922b_sensor_detect_device@0x230c reads 2 bytes via platform slot [2] (SlaveReadRegister)'])
pr = 'lib64/libais_pr2000.so'
rows.append(['pr2000','detect_read_chip_id','0xb8','0x5c','1','2','0','0x00fc','expect 0x2000','0',pr,'0x6704 (sensor_lib+0x3124/0x3126)','0x7704',sha(pr),
             'pr2000_sensor_detect_device@0x130c reads 2 bytes via platform slot [2]'])
lt = 'lib64/libais_lt8918.so'
rows.append(['lt8918','detect_read_chip_id','0x40','0x20','1','2','0','0x0000','expect 0x1603','0',lt,'0x53cc (sensor_lib+0x3124/0x3126)','0x63cc',sha(lt),
             'lt8918_sensor_detect_device@0x1380 reads 2 bytes via platform slot [2] after detect_probe_write'])
lx = 'lib64/lib_xs9922b.so'; hl = sha(lx)
seq = [(0x5004,0),(0x5005,0),(0x5006,0),(0x5007,0),(0x5004,0),(0x5005,0),(0x5006,0),(0x5007,1)]
for i,(r,v) in enumerate(seq):
    rows.append(['lib_xs9922b','reset_mipi','UNKNOWN (held by kernel xs9922b driver)','UNKNOWN','2 (u16 reg in ioctl arg)','1 (u8 in ioctl arg)',str(i),
                 '0x%04x' % r,'0x%02x' % v,'0',lx,'code 0x143e4-0x14518','0x143e4',hl,
                 'reset_mipi@0x143e4: ioctl(/dev/xs9922b0, 0x40017801, &u32) with u32=(val<<16)|reg'])

with open(OUT, 'w') as f:
    f.write('\t'.join(hdr) + '\n')
    for r in rows:
        f.write('\t'.join(r) + '\n')
print(len(rows), 'rows')
