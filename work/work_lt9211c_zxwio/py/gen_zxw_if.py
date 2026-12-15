import sys,pickle;sys.path.insert(0,'.');from kel import *
calls,adr=pickle.load(open('xref.pkl','rb'))
lo,hi=0xffffff80088b57e0,0xffffff80088b7a50
R=[]
def r(cat,name,val,detail,ev): R.append([cat,name,val,detail,ev])
r('driver','platform_driver zxw_driver','name "zxw_io"','probe=zxw_io_probe; no remove; pm=zxw_io_dev_pm_ops; of_match_table=zxw_io_of_match','zxw_driver@0xffffff800a0f7280 +0x0 probe (RELA), +0x28 name ptr->0xffffff80099bcf13 "zxw_io", +0x50 of_match, +0x90 pm')
r('driver','of_device_id zxw_io_of_match','compatible "zxw,zxw_io"','single entry + sentinel','zxw_io_of_match@0xffffff80095bb170 +0x40 string')
r('driver','init','zxw_init -> __platform_driver_register(&zxw_driver)','device_initcall level 6','zxw_init@0xffffff8009c52e38; __initcall_zxw_init6@0xffffff8009cdfc18 RELA addend=zxw_init')
r('driver','exit','zxw_exit -> misc_deregister(&zxw_io_device)','platform driver is not unregistered','zxw_exit@0xffffff8009c8a048')
r('pm','zxw_io_dev_pm_ops','SIMPLE_DEV_PM_OPS(zxw_io_suspend, zxw_io_resume)','suspend/freeze/poweroff=zxw_io_suspend; resume/thaw/restore=zxw_io_resume','zxw_io_dev_pm_ops@0xffffff80095bb300 slots +0x10..+0x38 (RELA)')
r('pm','zxw_io_suspend','active_state=0; led-blink=0; camera1/2/3 reset=0; usb-hub-switch=0; wakeup_status=0','each GPIO only when value > 0','zxw_io_suspend@0xffffff80088b6ad0')
r('pm','zxw_io_resume','active_state=1; camera1/2/3 reset=1; usb-hub-switch=1','wakeup_status and led-blink not restored here','zxw_io_resume@0xffffff80088b6bc0')
r('chardev','/dev/zxw_io','misc device minor 255 (MISC_DYNAMIC_MINOR), name "zxw_io"','fops=zxw_fops: read, write, unlocked_ioctl, open, release; no compat_ioctl, no llseek, no owner','zxw_io_device@0xffffff800a0f7110: +0x0=0xff, +0x8 ptr "zxw_io" @0xffffff80099bcf13, +0x10=zxw_fops; misc_register call in zxw_io_probe@0xffffff80088b6ee0')
r('chardev','read','returns 4 bytes u32 (LE); blocks until touchkey_state!=0','word: bit31=1 release; bits30..16 = x; bits15..0 = y. Return 4; copy fault -> 0; touchkey_state cleared after copy. wait result ignored','zxw_read@0xffffff80088b6c78: prepare_to_wait_event(&get_key_value,..,TASK_INTERRUPTIBLE=1), __arch_copy_to_user(buf,&touchkey_value,4)')
r('chardev','read producer','setTouchKeyData(state,x,y)','state!=0: value=(x<<16)|y; state==0: value|=0x80000000 (skipped if already released); wake_up_interruptible_sync','setTouchKeyData@0xffffff80088b58c8: orr w12,w3,w2,lsl#16 @0xffffff80088b58fc; orr 0x80000000 @0xffffff80088b58f8; __wake_up_sync(q,1,1) @0xffffff80088b5944')
r('chardev','write','reads 4 bytes u32 (LE) from user; return = count','bit31=1: slot=bits30..29, x=y=-1 (release); else y=bits15..0, x=bits28..16, slot=bits31..29 -> serial_report_value(slot,x,y)','zxw_write@0xffffff80088b6da8: __arch_copy_from_user(&v,buf,4); bl serial_report_value@0xffffff8008a88fe0')
r('chardev','ioctl','no command decoded; all cmd return -ENOTTY (-25)','no argument struct; no _IOC numbers','zxw_ioctl@0xffffff80088b6eb0: printk "zxw_ioctl\\n"; mov return 0xffffffffffffffe7')
r('chardev','open/release','return 0','no state','zxw_open@0xffffff80088b6ed0, zxw_release@0xffffff80088b6ed8')
r('input','input device used by write path','g_ts->input_dev of Goodix gt9xx (name from zxw_get_touch_dev_name "TouchScreenZXW", phys "input/ts", bustype 0x18, vendor 0xdead, product 0xbeef, version 0x28bb)','zxw_io owns no input device; it injects into the gt9xx device','serial_report_value@0xffffff8008a88fe0 loads g_ts@0xffffff800a2c0f50 +0x10; gtp_request_input_dev+0xf0@0xffffff8008a89f70 calls zxw_get_touch_dev_name')
for a,code,val in [(0xffffff8008a89024,'EV_ABS ABS_MT_SLOT (3,0x2f)','slot'),(0xffffff8008a8903c,'EV_ABS ABS_MT_TRACKING_ID (3,0x39)','slot'),(0xffffff8008a89054,'EV_ABS ABS_MT_POSITION_X (3,0x35)','x (x<0 -> 1)'),(0xffffff8008a8906c,'EV_ABS ABS_MT_POSITION_Y (3,0x36)','y'),(0xffffff8008a89084,'EV_ABS ABS_MT_TOUCH_MAJOR (3,0x30)','1'),(0xffffff8008a89098,'EV_ABS ABS_MT_WIDTH_MAJOR (3,0x32)','1 (press path)'),(0xffffff8008a890b0,'EV_ABS ABS_MT_SLOT (3,0x2f)','slot (release path)'),(0xffffff8008a890c8,'EV_ABS ABS_MT_TRACKING_ID (3,0x39)','-1 (release path)'),(0xffffff8008a890e0,'EV_SYN SYN_REPORT (0,0)','0')]:
    r('input event','zxw_write -> serial_report_value',code,'value='+val,'input_event BL@0x%x (args from mov w1/w2/w3 before the BL)'%a)
r('uevent','zxw_io_report_event(mode,state)','KOBJ_CHANGE (2) on /dev/zxw_io misc device kobject','env "MODE=%s,STATE=%s"; no caller found in vmlinux54','zxw_io_report_event@0xffffff80088b5950; kobject_uevent_env(misc.this_device(+0x30)->kobj(+0x10),2,envp)')
r('uevent','uevent_point store','KOBJ_CHANGE with env = written text (strcpy into 256-byte stack buffer, no length check)','same kobject as above','uevent_store@0xffffff80088b7538')
S=[('uevent_point','0664','uevent_show: buf="0", return 1','uevent_store: send uevent','0xffffff800a0f7330'),
   ('ts_debug','0664','touch_debug_show: printk only, return 0','touch_debug_store: touch_debug = buf[0]-\'0\' (0..8; \'9\' ignored; non-digit -> 0); value 8 = verbose touch logs','0xffffff800a0f7350'),
   ('touch_type','0664','touch_config_show: printk, return touch_point (buf untouched)','touch_config_store: touch_config = buf[0]-\'0\' (no range check)','0xffffff800a0f7370'),
   ('led_delay','0664','led_delay_show: printk, return 0','led_delay_store: digit d -> led_delay=d*100 ms, else 1000 ms','0xffffff800a0f7390'),
   ('mic_detect','0664','mic_detect_show: "1" if mic-detect-gpio reads 0, else "0"; return 1','mic_detect_store: printk only','0xffffff800a0f73b0'),
   ('usb_power','0664','usb_power_show: printk GPIO level, return 1, buf untouched','usb_power_store: \'1\'/\'0\' -> gpio_direction_output(usb_power_gpio,1/0)','0xffffff800a0f73d0'),
   ('ota_verify','0664','ota_verify_show: "1" if micron_ufs!=0 else "0"','ota_verify_store: return 0','0xffffff800a0f73f0')]
for n,m,sh,st,a in S:
    r('sysfs','/sys/touch_type/'+n,'mode '+m,sh+'; '+st,'dev_attr_%s@%s (name ptr, mode u16 +0x8, show +0x10, store +0x18 via RELA); sysfs_create_file_ns in zxw_io_probe'%(n,a))
r('sysfs','/sys/touch_type','kobject_create_and_add("touch_type", NULL)','parent = /sys root','zxw_io_probe@0xffffff80088b6ee0, string @0xffffff80099bcf27')
r('sysfs','/sys/board_properties/virtualkeys.TouchScreenZXW','mode 0444, show=gt9xx_virtual_keys_register','text = INI [zxw_Config] VirtualKey (copied into 300-byte buffer without bound)','gt9xx_virtual_keys_attr@0xffffff800a0f7450; group@0xffffff800a0f7410')
r('sysfs','/sys/board_properties/virtual_exchange','mode 0444, show "%d\\n" gt9xx_key_exchange_enable (init 1); store sscanf %d -> enable=(v!=0)','store unusable for non-root because mode 0444','gt9xx_key_virtual_exchange_attr@0xffffff800a0f7470')
G=[('led-blink-gpio','output low at probe; blink thread','0xffffff80099bcf32','led_blink_gpio@0xffffff800a0f70d0'),
   ('led-update-gpio','output low at probe; blink thread (type 4)','0xffffff80099bcf94','led_update_gpio@0xffffff800a0f70cc'),
   ('camera1-reset-gpio','output high; pulse low 200 ms, high, wait 100 ms','0xffffff80099bd00a','camera1_reset_gpio@0xffffff800a0f70d4'),
   ('camera2-reset-gpio','output high; pulse low 200 ms, high, wait 100 ms; reset_camera2(): low 100 ms, high 100 ms','0xffffff80099bd01d','camera2_reset_gpio@0xffffff800a0f70d8'),
   ('camera3-reset-gpio','output high; pulse low 200 ms, high, wait 100 ms','0xffffff80099bd030','camera3_reset_gpio@0xffffff800a0f70dc'),
   ('usb-hub-switch','output low at probe; set_usb_hub_switch(state); suspend 0, resume 1','0xffffff80099bd112','usb_hub_switch@0xffffff800a0f70e8'),
   ('wakeup_status_gpio','output low, then high at probe; set_wakeup_state(); blink thread mirrors LED','0xffffff80099bd174','wakeup_status_gpio@0xffffff800a0f70ec'),
   ('usb_power_gpio','not configured at probe; sysfs usb_power store sets output','0xffffff80099bd1e2','usb_power_gpio@0xffffff800a0f70f0'),
   ('mic-detect-gpio','input; sysfs mic_detect','0xffffff80099bd232','mic_detect_gpio@0xffffff800a0f70c8')]
for p,u,s,v in G:
    r('dt property / gpio',p,'of_get_named_gpio_flags(np,"%s",0,NULL)'%p,u+'; DT flags cell ignored (flags=NULL); validity check gpio_is_valid (<1280)',  'string@%s; variable %s; zxw_io_probe@0xffffff80088b6ee0'%(s,v))
r('irq','none','no request_irq / devm_request_irq call in CU','-','call-target list of 0xffffff80088b57e0..0xffffff80088b7a50 (blscan) has no *irq* target')
r('regulator','none','no regulator_get call in CU','-','same call-target list')
r('kthread','led_blink_thread','kthread_create_on_node(led_blink_thread,NULL,-1,"led_blink_thread") when led_blink_gpio>0','type!=4: LED on/off every led_delay ms (default 1000) while active_state; type==4: 100 ms tick, LED toggles each 20 ticks, update LED by update_delay (no writer found)','zxw_io_probe; led_blink_thread@0xffffff80088b68b0')
r('cmdline','zxw.config_addr=','early_param; parse_boot_cmd_lines strcpy -> p_zxw_config_buffer (4096 B)','INI text, records separated by "@", section [zxw_Config]','__setup_parse_boot_cmd_lines@0xffffff8009cdea18 {str,fn,early=1}; parse_boot_cmd_lines@0xffffff8009c52e10')
r('cmdline','ZXWNoDebug=','zxw_debug_init sets zxw_no_debug 1/0','no caller of zxw_debug_init found (BL/B/ADRP/RELA scan)','zxw_debug_init@0xffffff8008084538; zxw_no_debug@0xffffff800a1ff004 read by panic_prep_restart+0xc, param_setup_earlycon+0x20, of_setup_earlycon+0x40, msm_geni_serial_earlycon_setup+0x38')
K=[('TouchType','zxw_get_touch_type / zxw_get_touch_initialized'),('TouchWidth','width_height / initialized'),('TouchHeight','width_height / initialized'),('TouchSwap','zxw_get_touch_swap'),('TouchMirrorWidth','zxw_get_touch_mirror'),('TouchMirrorHeight','zxw_get_touch_mirror'),('ScreenOrigin','zxw_get_touch_mirror'),('ScreenWidth','width_height (default 1280)'),('ScreenHeight','width_height (default 720)'),('isLandScreen','zxw_get_touch_rotation'),('ScreenRotation','zxw_get_touch_rotation (deg/90 %4)'),('rotation_support','zxw_get_touch_rotation'),('VirtualKey','zxw_io_probe -> virtual_key_maps')]
for k,u in K: r('ini key','[zxw_Config] '+k,'GetIniKeyString/GetIniKeyInt',u,'key string in .rodata referenced from the named function (see zxw_io_reconstructed.c)')
r('data','zxw_width','int @0xffffff800a0d6948 (.data D)','written = panel h-active by dsi_panel_get_mode','STR at dsi_panel_get_mode+0x594 (0xffffff800879eefc)')
r('data','zxw_height','int @0xffffff800a0d694c (.data D)','written = panel v-active by dsi_panel_get_mode','STR at dsi_panel_get_mode+0x72c (0xffffff800879f094)')
r('data','zxw_camera_config','@0xffffff800a2df590 (.bss B), msm camera code','not in zxw_io CU','refs msm_close+0x54, msm_sensor_driver_probe+0x1140, msm_sensor_driver_create_v4l_subdev+0x2c, msm_sensor_driver_parse+0x3e8')
# exported functions and users
EX=['reset_camera2','set_usb_hub_switch','set_wakeup_state','setTouchKeyData','zxw_io_report_event','GetIniKeyString','GetIniKeyInt','GetIniStringbyKey','zxw_get_touch_dev_name','zxw_get_touch_initialized','zxw_get_touch_swap','zxw_get_touch_mirror','zxw_get_touch_width_height','zxw_set_touch_type','zxw_set_touch_point','zxw_get_touch_type','zxw_get_touch_debug','zxw_get_touch_config','zxw_get_touch_rotation','zxw_io_suspend','zxw_io_resume','led_blink_thread']
SEM={'zxw_get_touch_dev_name':'returns "TouchScreenZXW"','zxw_get_touch_swap':'1 if not initialized; 0 if touch_config==9; else TouchSwap or (touch_config>3)','zxw_get_touch_mirror':'(mirror_x<<16)|mirror_y','zxw_get_touch_width_height':'(w<<16)|h; default 0x04380780 when not initialized','zxw_set_touch_type':'sets touch_type only when 0 (gt9xx passes 1, fts passes 2)','zxw_set_touch_point':'touch_point=(x<<16)|y from gtp_touch_key when touch_config==9','zxw_get_touch_type':'1 if not initialized else INI TouchType (cached)','zxw_get_touch_debug':'touch_debug (8 = verbose)','zxw_get_touch_config':'touch_config','zxw_get_touch_rotation':'0..3 quarter turns'}
for n in EX:
    t=NAME[n]
    ext=['%s@0x%x'%(sym(s),s) for s,d,k in calls if d==t and not lo<=s<hi]
    r('exported symbol (global, no __ksymtab)',n,'@0x%x'%t,SEM.get(n,''),'callers: '+(' '.join(ext) if ext else 'none outside CU (BL/B scan)'))
with open(sys.argv[1],'w') as f:
    f.write('category\tname\tvalue\tdetail\tevidence\n')
    for x in R: f.write('\t'.join(c.replace('\t',' ') for c in x)+'\n')
print(len(R))
