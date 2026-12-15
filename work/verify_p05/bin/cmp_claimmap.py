import json,sys
N=json.load(open('dt.json')); ph={n['phandle'][0]:n for n in N}
stock=[n for n in N if 'qcom,bus-dev' in n]
Q={ # stock label -> qcm2290 .name  (name/function)
'mas-apps-proc':'mas_apps_proc','mas-snoc-bimc-rt':'mas_snoc_bimc_rt','mas-snoc-bimc-nrt':'mas_snoc_bimc_nrt','mas-snoc-bimc':'mas_snoc_bimc',
'mas-gpu-cdsp-bimc':'mas_gfx3d','mas-tcu-0':'mas_tcu_0','mas-snoc-cnoc':'mas_snoc_cnoc','mas-crypto-c0':'mas_crypto_core0',
'mas-qup-core-master-0':'mas_qup_core_0','mas-snoc-cfg':'mas_snoc_cfg','mas-anoc-snoc':'mas_anoc_snoc','mas-bimc-snoc':'mas_bimc_snoc',
'mas-qxm-mdp0':'mas_mdp0','mas-qxm-pimem':'mas_pimem','mas-qxm-venus0':'mas_video_p0','mas-qxm-venus-arm9':'mas_video_proc','mas-qxm-vfe0':'mas_camnoc_hf',
'mas-qhm-qdss-bam':'mas_qdss_bam','mas-qhm-qup0':'mas_qup_0','mas-qxm-ipa':'mas_ipa','mas-xm-dap':'mas_qdss_dap','mas-xm-qdss-etr':'mas_qdss_etr',
'mas-xm-sdc1':'mas_sdcc_1','mas-xm-sdc2':'mas_sdcc_2','mas-xm-usb3-0':'mas_usb3_0',
'slv-ebi':'slv_ebi1','slv-bimc-snoc':'slv_bimc_snoc','slv-qhs-bimc-cfg':'slv_bimc_cfg','slv-qhs-camera-nrt-throttle-cfg':'slv_camera_nrt_throttle_cfg',
'slv-qhs-camera-rt-throttle-cfg':'slv_camera_rt_throttle_cfg','slv-qhs-camera-ss-cfg':'slv_camera_cfg','slv-qhs-clk-ctl':'slv_clk_ctl','slv-qhs-crypto0-cfg':'slv_crypto_0_cfg',
'slv-qhs-display-throttle-cfg':'slv_display_throttle_cfg','slv-qhs-gpu-cfg':'slv_gpu_cfg','slv-qhs-imem-cfg':'slv_imem_cfg','slv-qhs-ipa-cfg':'slv_ipa_cfg','slv-qhs-lpass':'slv_lpass',
'slv-qhs-mesg-ram':'slv_message_ram','slv-qhs-pdm':'slv_pdm','slv-qhs-pimem-cfg':'slv_pimem_cfg','slv-qhs-pmic-arb':'slv_pmic_arb','slv-qhs-prng':'slv_prng','slv-qhs-qdss-cfg':'slv_qdss_cfg',
'slv-qhs-qm-cfg':'slv_qm_cfg','slv-qhs-qm-mpu-cfg':'slv_qm_mpu_cfg','slv-qhs-qup0':'slv_qup_0','slv-qhs-sdc1':'slv_sdcc_1','slv-qhs-sdc2':'slv_sdcc_2','slv-snoc-cfg':'slv_snoc_cfg',
'slv-qhs-tcsr':'slv_tcsr','slv-qhs-usb3':'slv_usb3','slv-qhs-venus-cfg':'slv_venus_cfg','slv-qhs-venus-throttle-cfg':'slv_venus_throttle_cfg','slv-qhs-vsense-ctrl-cfg':'slv_vsense_ctrl_cfg',
'slv-srvc-cnoc':'slv_service_cnoc','slv-qup-core-slave-0':'slv_qup_core_0','slv-qhs-apss':'slv_appss','slv-snoc-bimc-nrt':'slv_snoc_bimc_nrt','slv-snoc-bimc-rt':'slv_snoc_bimc_rt',
'slv-snoc-cnoc':'slv_snoc_cnoc','slv-qxs-imem':'slv_imem','slv-qxs-pimem':'slv_pimem','slv-snoc-bimc':'slv_snoc_bimc','slv-srvc-snoc':'slv_service_snoc','slv-xs-qdss-stm':'slv_qdss_stm',
'slv-xs-sys-tcu-cfg':'slv_tcu','slv-anoc-snoc':'slv_anoc_snoc'}
S={'mas-apps-proc':'apps_proc','mas-snoc-bimc-rt':'mas_snoc_bimc_rt','mas-snoc-bimc-nrt':'mas_snoc_bimc_nrt','mas-snoc-bimc':'mas_snoc_bimc','mas-gpu-cdsp-bimc':'qnm_gpu',
'mas-tcu-0':'tcu_0','mas-snoc-cnoc':'mas_snoc_cnoc','mas-crypto-c0':'crypto_c0','mas-qup-core-master-0':'qup0_core_master','mas-snoc-cfg':'qhm_snoc_cfg','mas-anoc-snoc':'mas_anoc_snoc',
'mas-bimc-snoc':'mas_bimc_snoc','mas-qxm-mdp0':'qxm_mdp0','mas-qxm-pimem':'qxm_pimem','mas-qxm-venus0':'qxm_venus0','mas-qxm-venus-arm9':'qxm_venus_cpu','mas-qxm-vfe0':'qnm_camera_rt',
'mas-qhm-qdss-bam':'qhm_qdss_bam','mas-qhm-qup0':'qhm_qup0','mas-qxm-ipa':'qxm_ipa','mas-xm-dap':'xm_dap','mas-xm-qdss-etr':'xm_qdss_etr','mas-xm-sdc1':'xm_sdc1','mas-xm-sdc2':'xm_sdc2',
'mas-xm-usb3-0':'xm_usb3_0','slv-ebi':'ebi','slv-bimc-snoc':'slv_bimc_snoc','slv-qup-core-slave-0':'qup0_core_slave','slv-snoc-cfg':'qhs_snoc_cfg','slv-srvc-cnoc':'srvc_cnoc',
'slv-snoc-bimc-nrt':'slv_snoc_bimc_nrt','slv-snoc-bimc-rt':'slv_snoc_bimc_rt','slv-qhs-apss':'qhs_apss','slv-snoc-cnoc':'slv_snoc_cnoc','slv-qxs-imem':'qxs_imem','slv-qxs-pimem':'qxs_pimem',
'slv-snoc-bimc':'slv_snoc_bimc','slv-srvc-snoc':'srvc_snoc','slv-xs-qdss-stm':'xs_qdss_stm','slv-xs-sys-tcu-cfg':'xs_sys_tcu_cfg','slv-anoc-snoc':'slv_anoc_snoc'}
for l in ['bimc-cfg','camera-nrt-throttle-cfg','camera-rt-throttle-cfg','camera-ss-cfg','clk-ctl','crypto0-cfg','display-throttle-cfg','gpu-cfg','imem-cfg','ipa-cfg','lpass','mesg-ram','pdm','pimem-cfg','pmic-arb','qdss-cfg','qm-cfg','qm-mpu-cfg','qup0','sdc1','sdc2','tcsr','usb3','venus-cfg','venus-throttle-cfg','vsense-ctrl-cfg']:
    S['slv-qhs-'+l]='qhs_'+l.replace('-','_')
VARIANT={'qcm2290':{'mas-qxm-cpp':'mas_camnoc_sf'},'sm6115':{'mas-qxm-cpp':'qnm_camera_nrt','slv-qhs-tlmm-east':'qhs_tlmm'}}
FAB={'fab-bimc':'bimc','fab-config_noc':'cnoc','fab-sys_noc':'snoc','fab-qup_virt':'qup_virt','fab-mmnrt_virt':'mmnrt_virt','fab-mmrt_virt':'mmrt_virt','fab-gpu_vert':'gpu_vert'}
PROV={'qcm2290_bimc_nodes':'bimc','qcm2290_cnoc_nodes':'cnoc','qcm2290_snoc_nodes':'snoc','qcm2290_qup_virt_nodes':'qup_virt','qcm2290_mmnrt_virt_nodes':'mmnrt_virt','qcm2290_mmrt_virt_nodes':'mmrt_virt',
 'bimc_nodes':'bimc','config_noc_nodes':'cnoc','sys_noc_nodes':'snoc','clk_virt_nodes':'qup_virt','mmnrt_virt_nodes':'mmnrt_virt','mmrt_virt_nodes':'mmrt_virt'}
MODE={'fixed':'NOC_QOS_MODE_FIXED','bypass':'NOC_QOS_MODE_BYPASS',None:'NOC_QOS_MODE_INVALID'}
def g(n,k): v=n.get('qcom,'+k); return v[0] if isinstance(v,list) else v
def sv(n,M):
    fab=FAB[ph[n['qcom,bus-dev'][0]]['label'][0]]; isb=fab=='bimc'
    return {'provider':fab,'buswidth':g(n,'buswidth'),'channels':g(n,'agg-ports') or 1,
     'mas_rpm_id':g(n,'mas-rpm-id') if g(n,'mas-rpm-id') is not None else -1,'slv_rpm_id':g(n,'slv-rpm-id') if g(n,'slv-rpm-id') is not None else -1,
     'ap_owned':'qcom,ap-owned' in n,'qos_mode':MODE[g(n,'qos-mode')],'qos_port':g(n,'qport'),
     'prio_level':(g(n,'prio-lvl') or 0) if isb else 0,'areq_prio':(g(n,'prio-rd') or 0) if isb else (g(n,'prio') or 0),
     'urg_fwd_en':'qcom,forwarding' in n,'links':sorted(M.get(ph[p]['label'][0],'STOCKONLY:'+ph[p]['label'][0]) for p in n.get('qcom,connections',[]))}
def uv(d):
    i=lambda k,df: int(d[k]) if k in d else df
    return {'provider':PROV[d['provider'][0]],'buswidth':int(d['buswidth']),'channels':i('channels',1),'mas_rpm_id':int(d['mas_rpm_id']),'slv_rpm_id':int(d['slv_rpm_id']),
     'ap_owned':d.get('qos.ap_owned')=='true','qos_mode':d.get('qos.qos_mode','NOC_QOS_MODE_INVALID'),'qos_port':i('qos.qos_port',None),
     'prio_level':i('qos.prio_level',0),'areq_prio':i('qos.areq_prio',0),'urg_fwd_en':d.get('qos.urg_fwd_en')=='true','links':sorted(d['links_names'])}
for drv,M in (('qcm2290',Q),('sm6115',S)):
  for var in (False,True):
    M2=dict(M); 
    if var: M2.update(VARIANT[drv])
    U={d['name']:d for d in json.load(open(drv+'.json')).values()}
    assert all(v in U for v in M2.values()), [v for v in M2.values() if v not in U]
    assert len(set(M2.values()))==len(M2)
    eq=tot=alleq=0; diffs=[]; perfield={}
    for n in stock:
        l=n['label'][0]
        if l not in M2: continue
        a,b=sv(n,M2),uv(U[M2[l]]); ne=[k for k in a if a[k]!=b[k]]
        tot+=len(a); eq+=len(a)-len(ne); alleq+= not ne
        for k in ne: perfield[k]=perfield.get(k,0)+1
        if ne: diffs.append((l,M2[l],[(k,a[k],b[k]) for k in ne]))
    print(f'== {drv} variant={var}: matched {len(M2)} of {len(stock)}; all-equal nodes {alleq}; fields equal {eq} of {tot}; {drv}-only {len(U)-len(M2)}; stock-only {len(stock)-len(M2)}')
    print('   mismatches per field',perfield)
    print('   stock-only:',sorted(set(x['label'][0] for x in stock)-set(M2)))
    print('   upstream-only:',sorted(set(U)-set(M2.values())))
    if var:
      for d in diffs: print('  ',d[0],'->',d[1],[(k,a if k!='links' else '..',b if k!='links' else '..') for k,a,b in d[2]])
