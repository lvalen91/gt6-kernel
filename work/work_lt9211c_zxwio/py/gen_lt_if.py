import sys,struct;sys.path.insert(0,'.');from kel import *
R=[]
def r(cat,name,val,detail,ev): R.append([cat,name,val,detail,ev])
# CSI driver
r('driver A','platform_driver lt9211c_driver','name "zxw_lt9211c_csi"','probe only (no remove); of_match lt9211c_of_match; pm lt9211c_dev_pm_ops','lt9211c_driver@0xffffff800a14de90: +0x0 probe=0xffffff8008bc3758 (RELA), +0x28 name, +0x50 of_match, +0x90 pm')
r('driver A','of_device_id lt9211c_of_match','compatible "zxw,lt9211c_csi"','one entry + sentinel','lt9211c_of_match@0xffffff80095ff5a0 +0x40')
r('driver A','init/exit','lt9211c_init -> __platform_driver_register; lt9211c_exit empty','device_initcall','lt9211c_init@0xffffff8009c5dfe8; __initcall_lt9211c_init6@0xffffff8009ce03a0; lt9211c_exit@0xffffff8009c8cb18')
r('pm','lt9211c_dev_pm_ops','SIMPLE_DEV_PM_OPS(lt9211c_suspend, lt9211c_resume)','suspend: reset GPIO low; resume: reset GPIO high + is_first_init=0 (no register write)','lt9211c_dev_pm_ops@0xffffff80095ff730 +0x10..+0x38; lt9211c_suspend@0xffffff8008bc36f0; lt9211c_resume@0xffffff8008bc3718')
r('dt property / gpio','lt9211-reset-gpio','of_get_named_gpio_flags(np,"lt9211-reset-gpio",0,NULL)','reset pulse: low, 100 ms, high, 50 ms (Mod_LT9211C_Reset); DTB node has "lt9211c-reset-gpio" instead -> lookup fails -> gpio = -1 -> no reset pulse','string@0xffffff8009a326e5 (file off 0x19b2925 = "lt9211-reset-gpio"); Mod_LT9211C_System_Init@0xffffff8008bbbe60; Mod_LT9211C_Reset@0xffffff8008bbbeb8 delays BL@0xffffff8008bbbefc(100) @0xffffff8008bbbf14(50)')
r('i2c','register access path A','HDMI_WriteI2C_Byte/HDMI_ReadI2C_Byte -> icci_smbus_*_byte_data(g_lt9211c_ctrl)','CCI (sensor_device_type==1 at s_ctrl+0x10) via msm_camera_cci_i2c_write/read, else msm_camera_qup_i2c_*; 8-bit register, 8-bit data; slave address = msm sensor slave_info from user space (not a kernel constant)','HDMI_WriteI2C_Byte@0xffffff8008bc3628; HDMI_ReadI2C_Byte@0xffffff8008bc35c0; icci_smbus_write_byte_data@0xffffff8008bb8e40 (s_ctrl+0xb60 sensor_i2c_client)')
r('hook','init_sensor_lt9211(s_ctrl)','sets g_lt9211c_ctrl','called once by msm_sensor_driver_probe when slave_info->sensor_id (+0xb2) == 0x3e1 (lt9211_probe_times guard)','BL@0xffffff8008bad118 (msm_sensor_driver_probe+0x580); lt9211_probe_times@0xffffff800a2df604')
r('hook','get_sensor_lt9211','returns Mod_LT9211C_ChipID_Read()','no caller found (BL/B/ADRP/RELA scan)','get_sensor_lt9211@0xffffff8008bc3698')
r('hook','lt9211_match (msm_sensor CU)','byte flag; when 1 and sensor_name=="lt9211", msm_sensor_match_id returns match','no store to lt9211_match found by ADRP page scan','LDRB at msm_sensor_match_id+0xd8 (0xffffff8008baf248); string "lt9211"@0xffffff8009a30aee')
r('chip id','Mod_LT9211C_ChipID_Read','page 0x81 regs 0x00,0x01,0x02 == 0x21,0x03,0xE0|0xE1','returns bool; printk "LT9211C Code Version: U2 ..."','Mod_LT9211C_ChipID_Read@0xffffff8008bbc070')
r('sysfs','/sys/lt9211','kobject_create_and_add("lt9211", NULL)','parent = /sys root','lt9211c_probe@0xffffff8008bc3758')
r('sysfs','/sys/lt9211/lt9211','0664 read: "%d\\n" signal_signal (1 ok/non-TTL, 0 no TTL video, 102 overflow); read also re-runs fresh_camera_param in modes 7/12 when TtlRx/TtlTx check flags are set','write: first char c=nop, r=reset flag, s<h><l>=poke page0x85 0xc4=0,0xc5=nibbles, v[n]=dummy 960x640@60 mode 12, 0=chip id, other=CSV setup (see csv rows)','dev_attr_lt9211@0xffffff800a14df40; lt9211c_show@0xffffff8008bc3860; lt9211c_store@0xffffff8008bc39b0')
r('sysfs','/sys/lt9211/lt9211_resolution','0664 read: "hact,vact,fps,lanes" (no newline)','write: exact "StreamOn"/"StreamOff" -> Mod_LT9211C_MipiTx_Enable(1/0) in chip_mode 1,4,7,12 (mask 0x1092); count copied into 100-byte stack buffer without bound','dev_attr_lt9211_resolution@0xffffff800a14df60; show@0xffffff8008bc5110; store@0xffffff8008bc51d0')
r('sysfs','/sys/lt9211/lt9211_status','0664 read: "%d" of chip-id check (1/0)','write: ignored, returns count','dev_attr_lt9211_status@0xffffff800a14df80; show@0xffffff8008bc52d8; store@0xffffff8008bc5318')
CSV=['hact (+0x06)','vact (+0x10)','hfp (+0x00)','hbp (+0x02, inferred)','hs (+0x04, inferred)','vfp (+0x0a)','vbp (+0x0c, inferred)','vs (+0x0e, inferred)','not read','ttlrx_c7_a (+0x18)','ttlrx_c7_b (+0x19)','pclk (+0x14, u32)','mipi_lanes (+0x1a)','chip_mode (+0x1c)']
for i,c in enumerate(CSV): r('csv token','token[%d]'%i,c,'all forms; decimal, parsed by inline atoi (no sign)','setup_camera_param@0xffffff8008bc3e28; ldr x19,[sp,#0x%x] then store (dis_setup_camera_param.txt)'%(8+8*i))
T7=['ttlrx_ddr_mode +0x1d','ttlrx_self_timing +0x1e','ttlrx_de_sync_mode +0x1f','ttlrx_interlace +0x20','csc_in +0x21','ttlrx_embedded_sync +0x22','ttlrx_mapping +0x23','mipitx +0x30','mipitx_port +0x31','mipitx_burst +0x32','csi_frame_cnt +0x33','csc_out +0x34','mipitx_format +0x35']
for i,c in enumerate(T7): r('csv token','token[%d] (chip_mode 7/12, 27 tokens)'%(14+i),c,'only when token count == 27 (cmp w20,#0x1b @0xffffff8008bc4590)','store sequence 0xffffff8008bc45f0..0xffffff8008bc50f0')
T1=['lvdsrx +0x24','+0x25','+0x26','+0x27','+0x28','csc_in +0x21','+0x29','+0x2a','+0x2b','+0x2c','+0x2d','+0x2e','+0x2f','mipitx +0x30','mipitx_port +0x31','mipitx_burst +0x32','csi_frame_cnt +0x33','csc_out +0x34','mipitx_format +0x35']
for i,c in enumerate(T1): r('csv token','token[%d] (chip_mode 1, 33 tokens)'%(14+i),c,'only when token count == 33 (cmp w20,#0x21 @0xffffff8008bc4a5c)','store sequence 0xffffff8008bc4abc..0xffffff8008bc50f0')
r('csv','derived','htotal=hfp+hbp+hs+hact; vtotal=vfp+vbp+vs+vact; frame_rate=pclk/htotal/vtotal','g_Lt9211cProbe=1 only for the complete 27/33-token forms; else fresh_camera_param prints "g_Lt9211cProbe=0" and does nothing','0xffffff8008bc4290, 0xffffff8008bc43b4, udiv @0xffffff8008bc4520/4528, strb g_Lt9211cProbe @0xffffff8008bc50f4')
r('csv','dummy (store "v")','960x640@60: hfp24 hbp10 hs60 htotal1054, vfp33 vbp10 vs2 vtotal685, pclk 43319400, lanes 1, chip_mode 12, port 2 (A&B), burst 1, format 6, csc_in 1, csc_out 1','g_Lt9211cProbe=1','constants at 0xffffff8008bc3e58..0xffffff8008bc3edc')
MODES=['LVDS Rx->LVDS Tx','LVDS Rx->MIPI Tx','LVDS Rx->TTL Tx','MIPI Rx->LVDS Tx','MIPI Rx->MIPI Tx','MIPI Rx->TTL Tx','TTL Rx->LVDS Tx','TTL Rx->MIPI Tx','TTL Rx->TTL Tx','MIPI repeater','MIPI level shift','pattern out','TTL Rx->MIPI Tx (same handlers as 7)']
for i,m in enumerate(MODES): r('chip_mode','%d'%i,m,'handlers called in fresh_camera_param loop until RxState(g_stmChipRx[4])==6 and TxState(g_stChipTx[2])==5; no timeout','switch @0xffffff8008bc3c5c in fresh_camera_param@0xffffff8008bc3bf0')
r('timing','lt9211c_show TTL check','page 0x86 reg 0x90=0x19, 5 ms, reg 0x98 bits5|6 both set -> 1','modes 6,7,8,12 (mask 0x11c0)','Mod_LT9211C_TtlRx_VidChk@0xffffff8008bbc108')
r('irq','none','no request_irq in range 0xffffff8008bb9c30..0xffffff8008bc5320','-','blscan call-target list (method M-XREF)')
r('regulator','none','no regulator_* call in range','-','same list')
r('chardev','none','no misc_register/cdev in range; mutexes lt9211c_i2c_operation/lt9211c_file_operation initialised but never locked','-','__mutex_init BLs in lt9211c_probe only')
# tables
def tbl(nm,a,n,sz):
    for i in range(n):
        v=struct.unpack('<10HBB',rd(a+i*sz,22))
        r('table',nm+'[%d]'%i,'hfp,hs,hbp,hact,htotal,vfp,vs,vbp,vact,vtotal,fps = '+','.join(str(x) for x in v[:11]),'Lontium order','@0x%x'%(a+i*sz))
tbl('g_stMipiRxResolution',NAME['g_stMipiRxResolution'],23,22)
for nm in ['pattern_640x480_15Hz','pattern_640x480_60Hz','pattern_720x480_60Hz','pattern_1280x720_60Hz','pattern_1920x720_60Hz','pattern_1920x1080_30Hz','pattern_1920x1080_60Hz','pattern_1920x1080_90Hz','pattern_1920x1080_100Hz','pattern_2560x1440_60Hz','pattern_3840x2160_30Hz','pattern_720x288_50Hz','pattern_1024x600_60Hz','pattern_440x1920_60Hz','pattern_800x480_60Hz','pattern_800x480_60Hz_1','pattern_768x1024_50Hz']:
    tbl(nm,NAME[nm],1,22)
for nm,n in [('g_stTtlRxResolution',24),('g_stLvdsRxVidTiming',32),('ptn_timing',28)]:
    r('table',nm,rd(NAME[nm],n).hex(),'raw .data bytes','@0x%x'%NAME[nm])
a=NAME['g_szLt9211cStrRxFormat']; r('table','g_szLt9211cStrRxFormat[15]','|'.join(cstr(q(a+8*i)) for i in range(15)),'pointers via RELA','@0x%x'%a)
a=NAME['g_szStrTxFormat']; r('table','g_szStrTxFormat[11]','|'.join(cstr(q(a+8*i)) for i in range(11)),'pointers via RELA','@0x%x'%a)
# DSI driver
r('driver B','i2c_driver lt9211c_driver','name "lt9211c"','probe lt9211c_probe@0xffffff80087aed50, remove lt9211c_remove@0xffffff80087aedc0, of_match lt9211c_match','lt9211c_driver@0xffffff800a0d7118 +0x10 probe, +0x18 remove, +0x40 name ptr 0xffffff8009a33c05, +0x68 of_match (RELA)')
r('driver B','of_device_id lt9211c_match','compatible "zxw,lt9211c"','-','lt9211c_match@0xffffff80095aa108 +0x40')
r('driver B','init/exit','i2c_register_driver(NULL,&lt9211c_driver) / i2c_del_driver','device_initcall','lt9211c_driver_init@0xffffff8009c4d2e8; __initcall_lt9211c_driver_init6@0xffffff8009cdfb98; lt9211c_driver_exit@0xffffff8009c898c8')
r('driver B','probe condition','panel_chip_type == 0x17 else -1; i2c_check_functionality(I2C_FUNC_I2C) else -ENODEV','set_i2c_client(client) allocates 0x330 B devm (unused) and stores g_client','lt9211c_probe@0xffffff80087aed50; panel_chip_type@0xffffff800a2b0870')
r('cmdline','zxw.config_mipi_chip=','early_param; parse_chip_cmd_lines: panel_chip_type = simple_strtol(val,NULL,10)','0x17 (23) selects LT9211 DSI->LVDS path','__setup_parse_chip_cmd_lines {str "zxw.config_mipi_chip", fn parse_chip_cmd_lines@0xffffff8009c4d090, early=1}')
r('i2c','register access path B','WriteI2C_Byte(0x2d,reg,val) / ReadI2C_Byte(0x2d,reg)','7-bit address 0x2d (constant first argument; also DT reg=<0x2d>); client->addr overwritten on every call','WriteI2C_Byte@0xffffff80087abe48; ReadI2C_Byte@0xffffff80087abda0 (lt8911exb unit)')
r('hook','lt9211d_mipi2lvds_init','chip id read, Mod_MipiRx_Init (MIPI DSI Rx), Mod_LvdsTx_Init (LVDS Tx)','called from dsi_panel_post_enable+0x11c when first_init==0, after init_lt8911exb','BL@0xffffff80087a138c? see xref: dsi_panel_post_enable+0x11c')
r('table','resolution (DSI)','40,40,64,1440,1584,10,10,20,1920,1960,60','single expected DSI timing 1440x1920@60 for Drv_MipiRx_VidTiming_Sel','resolution@0xffffff800a0d7088 raw '+rd(NAME['resolution'],24).hex())
r('delays B','Mod_MipiRx_Init','msleep(100) x3','after lane set, after timing select, after PCR','msleep BLs in Mod_MipiRx_Init@0xffffff80087addb0 (spec_registers.tsv D1 rows)')
with open(sys.argv[1],'w') as f:
    f.write('category\tname\tvalue\tdetail\tevidence\n')
    for x in R: f.write('\t'.join(c.replace('\t',' ') for c in x)+'\n')
print(len(R))
