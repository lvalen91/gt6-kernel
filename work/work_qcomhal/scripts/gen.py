import sys,re,os,hashlib,subprocess
V,W,OUT,CFG,KSYM=sys.argv[1:6]
cfg={}
for l in open(CFG):
    m=re.match(r'^(CONFIG_[A-Z0-9_]+)=(.*)',l)
    if m: cfg[m.group(1)]=m.group(2)
ks=set(l.split()[2] for l in open(KSYM) if len(l.split())>=3)
def prov(spec):
    out=[]
    for s in spec.split('+'):
        s=s.strip()
        if s.startswith('CONFIG_'): out.append(s+'='+cfg[s] if s in cfg else s+' NOT_SET')
        elif s.startswith('ksym:'):
            n=s[5:]; out.append('kallsyms '+n+(' PRESENT' if n in ks else ' ABSENT'))
        elif s: out.append(s)
    return '; '.join(out)
# members -> services
mem={}
for l in open(W+'/members.tsv'):
    f,c,s=l.rstrip('\n').split('\t'); 
    svcs=sorted(set(x.split('|',1)[1] for x in s.split(';')))
    mem[f]=svcs
def hal(f):
    s=mem.get(f)
    if not s: return 'NOT_IN_NEEDED_CLOSURE(dlopen/helper/unused)'
    return ','.join(s)
I='INFERENCE(upstream Linux knowledge)'
# rules: (kinds, regex, subsystem, provider, upstream, class, label)
R=[
 ('node|barename|sysfs|ioctl_name|ioc09',r'kgsl',' graphics','CONFIG_QCOM_KGSL+ksym:kgsl_ioctl','drm/msm Adreno a6xx GPU + Mesa freedreno/turnip; KGSL ABI absent upstream; blob libgsl/libGLESv2_adreno needs KGSL','a',I),
 ('node|ioctl_name|ioctlI|uapi_hdr',r'^/dev/ion$|^ION_IOC|ion\.h|ioctl_I$','graphics','CONFIG_ION+ksym:ion_ioctl','dma-buf heaps (/dev/dma_heap/*); ION removed upstream after v5.10; ABI differs','a',I),
 ('ioctlb',r'ioctl_b$','graphics','CONFIG_DMA_SHARED_BUFFER','dma-buf DMA_BUF_IOCTL_SYNC (_IOW(b,0,8)); same ABI upstream','a',I),
 ('node|sysfs|ioctld|debugfs',r'/dev/dri|ioctl_d$|/sys/class/drm|/sys/kernel/debug/dri','display','CONFIG_DRM_MSM+CONFIG_DRM_SDE_WB+CONFIG_DRM_SDE_RSC','drm/msm DPU/DSI (KMS core ABI same; SDE private properties/ioctls and sde-crtc sysfs absent upstream)','a',I),
 ('node|sysfs',r'/dev/graphics/fb|/dev/fb|/sys/class/graphics|/sys/devices/virtual/graphics|ioctlF','display','CONFIG_FB+CONFIG_FB_MSM','DRM fbdev emulation; msm fb sysfs nodes absent upstream','a',I),
 ('ioctlF',r'ioctl_F$','display','CONFIG_FB','fbdev FBIO* ioctls via DRM fbdev emulation','a',I),
 ('node|barename',r'mdss_rotator|msm_rotator','display','CONFIG_MSM_SDE_ROTATOR+ksym:sde_rotator_open','none upstream','c',I),
 ('node|barename|sysfs',r'hdcp','display','CONFIG_HDCP_QSEECOM+CONFIG_MSM_EXT_DISPLAY','drm HDCP helpers exist for DP/HDMI only; msm_hdcp char/sysfs absent upstream','c',I),
 ('node|sysfs',r'/sys/kernel/debug/mdp','display','CONFIG_DEBUG_FS (mdp debugfs of downstream SDE)','none upstream (debugfs layout differs)','c',I),
 ('node|sysfs|barename',r'hbtp','input','CONFIG_HBTP NOT_SET? (no HBTP CONFIG in kernel_54.config)','none upstream','c',I),
 ('node|sysfs',r'/sys/class/backlight|/sys/class/leds/lcd-backlight','display','CONFIG_BACKLIGHT_QCOM_SPMI_WLED+CONFIG_BACKLIGHT_CLASS_DEVICE','backlight class + qcom-wled (same sysfs ABI; lcd-backlight LED name is downstream)','a',I),
 ('ioctlV_priv|barename|node',r'ioctl_V_priv|msm_camera|v4l-subdev','camera','CONFIG_MSM_CAMERA+CONFIG_MSM_CAMERA_SENSOR','qcom camss (V4L2/media-controller); msm_camera private VIDIOC (nr>=192) absent upstream','c',I),
 ('node|ioctl|',r'^/dev/media|ioctl_\|$','camera','CONFIG_MEDIA_CONTROLLER','media controller (same ABI)','a',I),
 ('node|ioctlg|ioctl_name',r'^/dev/jpeg|ioctl_g$|MSM_JPEG','camera','CONFIG_MSM_JPEGDMA+ksym:msm_jpeg_ioctl','none upstream for msm_jpeg','c',I),
 ('node',r'/dev/video/q6_','audio','not found in kernel_54.config','none upstream','c',I),
 ('node|ioctlV',r'^/dev/video|ioctl_V$','video codec/camera','CONFIG_MSM_VIDC_V4L2+CONFIG_VIDEO_V4L2+ksym:msm_vidc_open','venus V4L2 stateful m2m (drivers/media/platform/qcom/venus); standard V4L2 ABI; msm_vidc private controls absent','a',I),
 ('node|ioctl_name',r'^/dev/snd/|SNDRV_|ioctl_U$|ioctl_C$','audio','CONFIG_SND+CONFIG_SND_COMPRESS_OFFLOAD+vendor/lib/modules/audio_machine_trinket.ko','ALSA ABI same; qcom q6dsp ASoC (sound/soc/qcom/qdsp6, APR) gives a different card/mixer layout','a',I),
 ('node|barename|ioctla_cal',r'msm_audio_cal|ioctl_a_cal','audio','vendor/lib/modules/audio_q6.ko (no CONFIG_ in kernel_54.config)','none upstream (ACDB cal via q6dsp topology/AudioReach)','c',I),
 ('node|barename',r'msm_rtac','audio','vendor/lib/modules/audio_q6.ko','none upstream','c',I),
 ('node|barename',r'avtimer','audio','vendor/lib/modules/audio_q6.ko+CONFIG_MSM_AVTIMER','none upstream','c',I),
 ('node|barename',r'wcd-dsp-glink|wcd_dsp','audio','vendor/lib/modules/audio_wglink.ko','none upstream','c',I),
 ('node|ioctla',r'^/dev/msm_(aac|amr|alac|ape|wma|evrc|qcelp|g711|multi_aac|pcm|mp3|cirrus)|ioctl_a$','audio','vendor/lib/modules/audio_native.ko','none upstream (msm audio native char devices)','c',I),
 ('node|ioctl_name',r'adsprpc|cdsprpc|sdsprpc|mdsprpc|FASTRPC|ioctl_R$','dsp rpc','CONFIG_MSM_ADSPRPC+ksym:fastrpc_device_ioctl','misc/fastrpc (/dev/fastrpc-adsp,-cdsp; ioctl magic R with different numbers); ABI differs','a',I),
 ('node|barename|sysfs',r'subsys_|/sys/bus/msm_subsys|/sys/kernel/boot_|ramdump','remoteproc/ssr','CONFIG_MSM_SUBSYSTEM_RESTART+CONFIG_MSM_PIL+ksym:subsys_device_open','remoteproc (qcom_q6v5_pas, /sys/class/remoteproc) + devcoredump; ABI differs','a',I),
 ('node|sysfs',r'/dev/mdm|/sys/bus/esoc','modem','CONFIG_ESOC','none upstream (esoc)','c',I),
 ('node|sysfs',r'mhi','modem','CONFIG_MHI_BUS+CONFIG_MSM_MHI','MHI bus (drivers/bus/mhi) + mhi_wwan_ctrl (/dev/wwan*); ABI differs','a',I),
 ('node',r'system_health_monitor','modem','not found in kernel_54.config','none upstream','c',I),
 ('netlink|ioctl0xc3',r'qrtr|QRTR|AF_QIPCRTR','ipc','CONFIG_QRTR+CONFIG_QRTR_SMD+ksym:qrtr_ioctl','QRTR (net/qrtr, AF_QIPCRTR=42); same socket ABI; upstream has in-kernel name server since v5.7','a',I),
 ('ioctl0xc3',r'ioctl_0xc3','ipc','CONFIG_IPC_ROUTER','none upstream (msm_ipc_router)','c',I),
 ('node',r'^/dev/smd|smdcntl|smd_','ipc','CONFIG_QCOM_GLINK_PKT+CONFIG_MSM_SMD','rpmsg_char (/dev/rpmsgN) / wwan; ABI differs','a',I),
 ('node',r'^/dev/qmi$','ipc','not found in kernel_54.config','UNKNOWN','UNKNOWN','UNKNOWN'),
 ('node|ioctl_name|ioctl0x97|barename',r'qseecom|QSEECOM|ioctl_0x97','security/TEE','CONFIG_QSEECOM+ksym:qseecom_ioctl','none upstream for /dev/qseecom userspace ABI (drivers/firmware/qcom/qcom_qseecom is in-kernel only)','c',I),
 ('node|ioctl_name|ioctl0x98|barename',r'smcinvoke|SMCINVOKE|ioctl_0x98','security/TEE','CONFIG_QCOM_SMCINVOKE+ksym:smcinvoke_ioctl','TEE subsystem QTEE driver (drivers/tee/qcomtee, /dev/tee*); ABI differs','a',I),
 ('node',r'^/dev/qce','security/TEE','CONFIG_CRYPTO_DEV_QCEDEV+ksym:qcedev_ioctl','crypto/qce via kernel crypto API / AF_ALG; no /dev/qce char ABI','c',I),
 ('node',r'icesdcc','storage/crypto','CONFIG_CRYPTO_DEV_QCOM_ICE','blk-crypto inline encryption + qcom ICE (no char device)','a',I),
 ('node|ioctl0xb3|ioctl_',r'rpmb|ioctl_0xb3','storage/crypto','CONFIG_MMC_BLOCK','MMC_IOC_CMD / rpmb (same ABI)','a',I),
 ('node',r'ufs-bsg','storage/crypto','CONFIG_SCSI_UFS_QCOM+CONFIG_SCSI_UFS_BSG','ufs-bsg (/dev/bsg/ufs-bsg*) upstream','a',I),
 ('node|ioctl0x12',r'^/dev/block|ioctl_0x12','storage/crypto','CONFIG_BLOCK','block ioctls (same ABI)','a',I),
 ('node|ioctl0xe9',r'nq-nci|/dev/ese|ioctl_0xe9','nfc/ese','CONFIG_NFC_NQ','nxp-nci (NFC netlink subsystem; no nq-nci char ABI)','c',I),
 ('node|ioctl_name|ioctl0xcf',r'/dev/ipa|IPA_IOC|IPA_IOCTL|ioctl_0xcf|odu_ipa','modem/data','CONFIG_IPA3+ksym:ipa3_ioctl','drivers/net/ipa (no /dev/ipa ioctl ABI)','c',I),
 ('node|ioctl_name|barename',r'wwan_ioctl|WAN_IOC|rmnet_ipa0','modem/data','CONFIG_RMNET_IPA3+ksym:ipa3_wan_ioctl','none upstream (rmnet_ipa wan ioctl)','c',I),
 ('ioctl_name|ioctl0x89',r'RMNET_IOCTL|ioctl_0x89','modem/data','CONFIG_RMNET+CONFIG_RMNET_IPA3','rmnet (netlink IFLA_RMNET) + standard SIOC*; private RMNET_IOCTL_EXTENDED absent','a',I),
 ('netlink',r'rmnet_','modem/data','CONFIG_RMNET','rmnet (drivers/net/ethernet/qualcomm/rmnet); rmnet_shs/rmnet_perf/offload modules absent upstream','a',I),
 ('netlink',r'^RTM_|NETLINK_ROUTE|GENL','network','CONFIG_NET','rtnetlink / genetlink (same ABI)','a',I),
 ('node',r'rmnet_ctrl|dpl_ctrl','usb','CONFIG_USB_F_GSI','none upstream (f_gsi)','c',I),
 ('node',r'/dev/at_usb|/dev/at_mdm','usb','CONFIG_USB_F_CDEV','none upstream (f_cdev); u_serial gadget /dev/ttyGS* exists','c',I),
 ('node|sysfs',r'/dev/diag|diagchar','modem/diag','CONFIG_DIAG_CHAR+ksym:diagchar_ioctl','none upstream (diag char driver)','c',I),
 ('node|sysfs',r'byte-cntr|mhi_qdss|coresight','debug/trace','CONFIG_CORESIGHT+CONFIG_CORESIGHT_BYTE_CNTR','coresight (sysfs differs; byte-cntr absent)','a',I),
 ('node',r'smem_log','ipc','CONFIG_MSM_SMEM_LOGGING','none upstream','c',I),
 ('node|ioctlp',r'^/dev/rtc|/dev/misc/rtc|ioctl_p$','power/thermal/perf','CONFIG_RTC_INTF_DEV+CONFIG_RTC_DRV_QPNP','rtc-pm8xxx; RTC ioctls same ABI','a',I),
 ('node|sysfs',r'/dev/uio|/sys/class/uio','storage/crypto','CONFIG_UIO_MSM_SHAREDMEM','qcom_rmtfs_mem (/dev/qcom_rmtfs_memN); ABI differs','a',I),
 ('netlink',r'nl80211','wlan','CONFIG_CFG80211','cfg80211/nl80211 (same ABI)','a',I),
 ('netlink|barename',r'cld80211','wlan','vendor/lib/modules/qca_cld3_wlan.ko+CONFIG_CNSS_GENL','none upstream (cld80211 genl family)','c',I),
 ('node|sysfs',r'^/dev/wlan$|/sys/module/wlan/|wlan_qct','wlan','vendor/lib/modules/qca_cld3_wlan.ko (no CONFIG_ in kernel_54.config)','none upstream (cld3 /dev/wlan control node and module params); ath10k_snoc needs no such node','c',I),
 ('node|sysfs|barename',r'icnss|cnss','wlan','vendor/lib/modules/qca_cld3_wlan.ko+CONFIG_ICNSS+CONFIG_CNSS_UTILS+ksym:icnss_get_soc_info','ath10k_snoc (WCN3990 class, QMI in kernel) for icnss; cld3 wlan char/params absent','a',I),
 ('node|sysfs',r'wil6210|/dev/wil','wlan','CONFIG_WIL6210','wil6210 upstream (same driver family)','a',I),
 ('node|sysfs',r'rfkill','bt','CONFIG_RFKILL','rfkill (same ABI)','a',I),
 ('node|ioctl0xbf',r'btpower|ioctl_0xbf','bt','CONFIG_MSM_BT_POWER+ksym:bluetooth_power','hci_qca serdev power control (no /dev/btpower)','a',I),
 ('node',r'ttyHS|ttyHSL','bt','CONFIG_SERIAL_MSM_GENI','qcom_geni_serial (tty ABI same; BT moves to kernel HCI hci_qca)','a',I),
 ('node|sysfs',r'/dev/radio|radio_iris','bt/fm','not found in kernel_54.config (radio-iris)','none upstream','c',I),
 ('sysfs',r'/sys/class/thermal|/sys/devices/virtual/thermal','power/thermal/perf','CONFIG_THERMAL+CONFIG_THERMAL_TSENS+CONFIG_QTI_THERMAL_LIMITS_DCVS','thermal sysfs (same ABI); tsens upstream','a',I),
 ('sysfs|barename',r'msm_thermal','power/thermal/perf','not found in kernel_54.config','none upstream','c',I),
 ('sysfs',r'msm_performance','power/thermal/perf','CONFIG_MSM_PERFORMANCE','none upstream','c',I),
 ('sysfs',r'core_ctl','power/thermal/perf','CONFIG_SCHED_CORE_CTL','none upstream','c',I),
 ('sysfs',r'/sys/devices/system/cpu','power/thermal/perf','CONFIG_CPU_FREQ+CONFIG_SCHED_WALT','cpufreq/cpuidle sysfs (same ABI); WALT tunables absent','a',I),
 ('sysfs',r'/sys/class/devfreq','power/thermal/perf','CONFIG_PM_DEVFREQ+CONFIG_QCOM_DEVFREQ_DEVBW','devfreq sysfs (same ABI); qcom bw governors absent','a',I),
 ('sysfs',r'/sys/power/wake','power/thermal/perf','CONFIG_PM_WAKELOCKS','PM wakelocks sysfs (same ABI)','a',I),
 ('sysfs',r'/sys/class/power_supply(?!/usb)','power/thermal/perf','CONFIG_POWER_SUPPLY+CONFIG_QPNP_SMB5+CONFIG_QPNP_QG','power_supply class (same ABI); PM6125 charger/fuel-gauge driver upstream: UNKNOWN','a',I),
 ('sysfs',r'/sys/devices/soc0|/sys/devices/system/soc','platform','CONFIG_QCOM_SOCINFO','socinfo (soc_device sysfs); downstream extra attrs absent','a',I),
 ('sysfs',r'/sys/class/leds','lights/vibrator','CONFIG_LEDS_CLASS+CONFIG_LEDS_QTI_TRI_LED+CONFIG_LEDS_QPNP_VIBRATOR_LDO','leds class + leds-qcom-lpg; vibrator LED class device is downstream','a',I),
 ('sysfs',r'/sys/kernel/debug','debug/trace','CONFIG_DEBUG_FS','debugfs (not in GKI user builds)','a',I),
 ('node',r'binder','ipc','CONFIG_ANDROID_BINDER_IPC+CONFIG_ANDROID_BINDERFS','binder (same ABI)','a',I),
 ('node|sysfs',r'/dev/input|/dev/uhid|/sys/devices/virtual/input|ioctlE','input','CONFIG_INPUT_EVDEV+CONFIG_UHID','evdev/uhid (same ABI)','a',I),
 ('ioctlE',r'ioctl_E$','input','CONFIG_INPUT_EVDEV','evdev EVIOC* (same ABI)','a',I),
 ('node',r'/dev/i2c','platform','CONFIG_I2C_CHARDEV','i2c-dev (same ABI)','a',I),
 ('ioctlT',r'ioctl_T$','platform','CONFIG_TTY','tty termios (same ABI)','a',I),
 ('sysfs',r'/sys/class/net|/sys/net','network','CONFIG_NET','net sysfs/procfs (same ABI)','a',I),
 ('node',r'/dev/usbmon|/dev/bus/usb','usb','CONFIG_USB','usbfs/usbmon (same ABI)','a',I),
 ('procfs|sysfs',r'ath_pktlog|/proc/debugdriver|/proc/debug/fwdump','wlan','vendor/lib/modules/qca_cld3_wlan.ko','none upstream (cld3 pktlog/fwdump procfs)','c',I),
 ('procfs',r'/proc/asound','audio','CONFIG_SND_PROC_FS','ALSA procfs (same ABI)','a',I),
 ('procfs',r'/proc/sys/net|/proc/net','network','CONFIG_NET+CONFIG_PROC_FS','net procfs (same ABI)','a',I),
 ('sysfs',r'/sys/class/video4linux','camera','CONFIG_VIDEO_V4L2','V4L2 sysfs (same ABI)','a',I),
 ('sysfs',r'dual_role_usb','usb','CONFIG_DUAL_ROLE_USB_INTF','typec class (/sys/class/typec); dual_role_usb class absent upstream','a',I),
 ('sysfs',r'msm_isense','power/thermal/perf','not found in kernel_54.config','none upstream','c',I),
 ('sysfs',r'/sys/class/power_supply/usb','usb','CONFIG_QPNP_SMB5+CONFIG_POWER_SUPPLY','power_supply/typec (usb psy attrs pd_active etc. are downstream)','a',I),
]
KEEP_DROP=re.compile(r'^/dev/(null|zero|u?random|kmsg|tty$|ptmx|std|socket|__properties__|shm|cpuset|%)')
rows=[];sha={}
def H(f):
    if f not in sha: sha[f]=hashlib.sha256(open(os.path.join(V,f),'rb').read()).hexdigest()
    return sha[f]
def classify(kind,val):
    for kinds,rx,sub,pv,up,cl,lab in R:
        if re.search(rx,val): return sub.strip(),prov(pv),up,cl,lab
    return None
seen=set()
for l in open(W+'/hits_all.tsv'):
    p=l.rstrip('\n').split('\t')
    if p[0]=='file': continue
    f,h,kind,off,m,full=p
    if kind=='node' and KEEP_DROP.match(m): continue
    c=classify(kind,m)
    key=(f,kind,re.sub(r'\d+$','N',m))
    if key in seen: continue
    seen.add(key)
    if c is None:
        if kind in('procfs','uapi_hdr','sysfs','debugfs'):
            c=('other','UNMAPPED (generic kernel path)','UNKNOWN','UNKNOWN','UNKNOWN')
        else: continue
    sub,pv,up,cl,lab=c
    rows.append((sub,hal(f),f,kind+':'+m,pv,'%s sha256=%s off=%s str="%s"'%(f,h,off,full[:120].replace('"',"'")),up,cl,lab))
# ioctl consts
names={'b':'ioctlb','V':'ioctlV','d':'ioctld','R':'ioctlR','U':'ioctlU','C':'ioctlC','a':'ioctla','g':'ioctlg','|':'ioctl|','F':'ioctlF','E':'ioctlE','T':'ioctlT','p':'ioctlp','I':'ioctlI'}
agg={}
for l in open(W+'/ioctl_consts.tsv'):
    p=l.rstrip('\n').split('\t')
    if p[2]=='UNRESOLVED': continue
    f,site,val,d,t,nr,sz=p
    k=t
    if t=='V' and int(nr)>=192: k='V_priv'
    if t=='a' and 200<=int(nr)<=210: k='a_cal'
    agg.setdefault((f,k),[]).append((site,val,d,nr,sz))
for (f,k),lst in sorted(agg.items()):
    tag='ioctl_'+k
    c=classify('ioctl',tag)
    if c is None: c=('other','UNKNOWN (ioctl type %s not mapped)'%k,'UNKNOWN','UNKNOWN','UNKNOWN')
    sub,pv,up,cl,lab=c
    lst=sorted(set(lst),key=lambda x:int(x[3]))
    ev='%s sha256=%s ioctl@plt call sites(vaddr): '%(f,H(f))+' '.join('%s:%s(%s,nr=%s,sz=%s)'%(a,b,c_,d_,e) for a,b,c_,d_,e in lst[:40])
    rows.append((sub,hal(f),f,'ioctl:type=%s nrs=%s'%(k,','.join(sorted(set(x[3] for x in lst),key=int))),pv,ev,up,cl,lab+'; constants decoded from disassembly' ))
for l in open(W+'/kgsl_consts.tsv'):
    pass
kl=[l.split('\t') for l in open(W+'/kgsl_consts.tsv')]
if kl:
    f=kl[0][0]
    rows.append(('graphics',hal(f),f,'ioctl:type=0x09(KGSL) nrs=%s'%','.join(str(int(x[2],16)&0xff) for x in kl),prov('CONFIG_QCOM_KGSL+ksym:kgsl_ioctl'),'%s sha256=%s immediate mov/movk pairs (vaddr): '%(f,H(f))+' '.join(x[1]+':'+x[2] for x in kl),'drm/msm + Mesa freedreno/turnip; KGSL ioctl ABI absent upstream','a',I+'; constants are mov/movk immediates with type byte 0x09, not bound to call sites (libgsl calls ioctl via wrapper)'))
rows.sort(key=lambda r:(r[0],r[3],r[2]))
with open(OUT+'/interfaces.tsv','w') as o:
    o.write('subsystem\thal\tbinary\tinterface\tkernel_provider_CONFIG\tevidence\tupstream_equivalent\tclass\tlabel\n')
    for r in rows: o.write('\t'.join(x.replace('\t',' ').replace('\n',' ') for x in r)+'\n')
print(len(rows))
