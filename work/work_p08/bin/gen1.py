# Writes subsystems.tsv, reserved_memory.tsv, smp2p_glink.tsv, rmtfs.tsv, qmi_services.tsv (step 08)
import sys, os
OUT = sys.argv[1]
DTS = 're_drivers/inputs/base_dtb0.dts'
HW = 'captures/aucar_runtime/field_20261213_hwscan/hwscan'
DM = 'captures/aucar_runtime/field_20261211_probe_05/14_dmesg.txt'
VM = 're_drivers/inputs/vmlinux54.elf'
ACK = 'ACK 6.18 git 58e1a36 HEAD:'

def w(name, header, rows):
    with open(os.path.join(OUT, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            assert len(r) == len(header), (name, r[0], len(r), len(header))
            for c in r:
                assert '\t' not in c and '\n' not in c, (name, r[0])
            f.write('\t'.join(r) + '\n')

L = 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)'

# ---------------- subsystems.tsv ----------------
H = ['id', 'subsystem (stock node path)', 'pas-id', 'firmware name', 'memory region base/size',
     'supplies/power domains', 'proxy clocks/votes', 'interrupts', 'smem states', 'sysmon/ssctl ids',
     'other loader parameters', 'file:line', L, 'command id']
rows = [
 ['S.01', 'modem MSS/MPSS: /soc/qcom,mss@6080000 (label pil_modem, phandle 0x20c); compatible "qcom,pil-tz-generic"; reg <0x6080000 0x100>',
  '0x04 (4)', '"modem" (modem.mdt + modem.bNN)',
  'memory-region <0x54> = pil_modem_mem modem_region@4b000000: base 0x4b000000 size 0x7e00000 (126 MiB), end 0x52e00000',
  'vdd_cx-supply <0x14> = pm6125_s3_level (VDD_CX_LEVEL, RPM resource rwcx id 0, qcom,use-voltage-level); qcom,proxy-reg-names "vdd_cx"; qcom,vdd_cx-uV-uA <0x180 0x186a0> = level 384 (RPM_SMD_LEVEL_TURBO), load 100000 uA',
  'clocks <0x13 0x83> = rpmcc index 0x83 = bi_tcxo_pil_mss_clk; clock-names "xo"; qcom,proxy-clock-names "xo"; qcom,proxy-timeout-ms 0x2710 (10000 ms); qcom,mas-crypto <0x53> = mas-crypto-c0 (no msm-bus vectors)',
  'interrupts-extended: wdog = wakegic <0 0x133 1> (GIC SPI 307, edge rising); err-fatal = modem_smp2p_in bit 0; proxy-unvote = bit 2; err-ready = bit 1; stop-ack = bit 3; shutdown-ack = bit 7 (smp2p cells flag 0x00)',
  'qcom,smem-states <0x56 0x00> = modem_smp2p_out (master-kernel) bit 0; name "qcom,force-stop"',
  'qcom,sysmon-id 0x00; qcom,ssctl-instance-id 0x12',
  'qcom,smem-id 0x1a5 (421, crash reason); qcom,minidump-id 0x03; qcom,aux-minidump-ids 0x04; qcom,complete-ramdump',
  DTS + ':3008-3033', 'RAW + DOC (TURBO name: ' + ACK + 'include/dt-bindings/power/qcom-rpmpd.h:210)', 'C01 C03 V01 U01'],
 ['S.02', 'ADSP (LPASS Q6): /soc/qcom,lpass@ab00000; compatible "qcom,pil-tz-generic"; reg <0xab00000 0x100>',
  '0x01 (1)', '"adsp" (adsp.mdt + adsp.b00-b27)',
  'memory-region <0x5b> = pil_adsp_mem pil_adsp_region@55300000: base 0x55300000 size 0x1e00000 (30 MiB), end 0x57100000',
  'vdd_cx-supply <0x14> = pm6125_s3_level (VDD_CX); proxy-reg "vdd_cx"; qcom,vdd_cx-uV-uA <0x180 0x186a0> (level 384, 100000 uA). No LPI CX/MX rail.',
  'clocks <0x13 0x85> = bi_tcxo_pil_lpass_clk; "xo"; proxy "xo"; proxy-timeout 10000 ms; qcom,mas-crypto mas-crypto-c0',
  'wdog = wakegic <0 0x18c 1> (GIC SPI 396, edge rising); err-fatal = adsp_smp2p_in bit 0; proxy-unvote = bit 2; err-ready = bit 1; stop-ack = bit 3; no shutdown-ack',
  'qcom,smem-states <0x5d 0x00> = adsp_smp2p_out bit 0; "qcom,force-stop"',
  'qcom,sysmon-id 0x01; qcom,ssctl-instance-id 0x14',
  'qcom,smem-id 0x1a7 (423); qcom,complete-ramdump; no qcom,minidump-id (runtime: "minidump-id not found for adsp")',
  DTS + ':3781-3803; ' + DM + ':351', 'RAW + RUNTIME', 'C01 C03 V01 R05'],
 ['S.03', 'CDSP (Turing Q6): /soc/qcom,turing@b300000; compatible "qcom,pil-tz-generic"; reg <0xb300000 0x100000>',
  '0x12 (18)', '"cdsp" (cdsp.mdt + cdsp.b00-b06,b08,b10)',
  'memory-region <0x5e> = pil_cdsp_mem cdsp_regions@53500000: base 0x53500000 size 0x1e00000 (30 MiB), end 0x55300000',
  'vdd_cx-supply <0x14> = pm6125_s3_level (VDD_CX); proxy-reg "vdd_cx"; qcom,vdd_cx-uV-uA <0x180 0x186a0>',
  'clocks <0x13 0x86> = bi_tcxo_pil_cdsp_clk; "xo"; proxy "xo"; proxy-timeout 10000 ms; qcom,mas-crypto mas-crypto-c0',
  'wdog = wakegic <0 0x109 1> (GIC SPI 265, edge rising); err-fatal = cdsp_smp2p_in bit 0; proxy-unvote = bit 2; err-ready = bit 1; stop-ack = bit 3',
  'qcom,smem-states <0x60 0x00> = cdsp_smp2p_out bit 0; "qcom,force-stop"',
  'qcom,sysmon-id 0x07; qcom,ssctl-instance-id 0x17',
  'qcom,smem-id 0x259 (601); qcom,complete-ramdump; no minidump-id (runtime line 352). Boot trigger: qcom,msm-cdsp-loader (qcom,proc-img-to-load "cdsp")',
  DTS + ':3805-3827,4027-4030; ' + DM + ':352', 'RAW + RUNTIME', 'C01 C03 V01 R05'],
 ['S.04', 'Venus (video ARM9): /soc/qcom,venus@5ae0000; compatible "qcom,pil-tz-generic"; reg <0x5ae0000 0x4000>',
  '0x09 (9)', '"venus" (venus.mdt + venus.b00-b04)',
  'memory-region <0x93> = pil_video_mem pil_video_region@52e00000: base 0x52e00000 size 0x500000 (5 MiB)',
  'vdd-supply <0x92> = venus_gdsc (qcom,gdsc@5b00814); qcom,proxy-reg-names "vdd"',
  'clocks videocc <0x19 0x09> video_cc_venus_ctl_core_clk ("core_clk"), <0x19 0x06> video_cc_venus_ahb_clk ("iface_clk"), <0x19 0x08> video_cc_venus_ctl_axi_clk ("bus_clk"); all three are proxy clocks; proxy-timeout 0x64 (100 ms); msm-bus "pil-venus" mas 0x3f (63) -> slv 0x200 (512), case1 ib 0x4a380 (304000 KBps)',
  'none (no interrupts property)', 'none', 'none',
  'qcom,mas-crypto mas-crypto-c0; no minidump-id (runtime line 356)',
  DTS + ':5099-5116; ' + DM + ':356', 'RAW + RUNTIME', 'C01 C03 V05 R05'],
 ['S.05', 'GPU zap shader: /soc/qcom,kgsl-hyp (label pil_gpu, phandle 0x355); compatible "qcom,pil-tz-generic"',
  '0x0d (13)', '"a610_zap" (vendor/firmware a610_zap.mdt + .b00-.b02; a610_zap.elf also present)',
  'no memory-region in the node. pil_gpu_mem gpu_region@57115000 (0x2000) exists but no node references phandle 0x3cd. Runtime load address 0xf4600000-0xf4601000 (dynamic DMA memory)',
  'none', 'none', 'none', 'none', 'none', 'none',
  DTS + ':11808-11813,14978-14983; ' + DM + ':1105-1106', 'RAW + RUNTIME', 'C01 C05 A06 R05'],
 ['S.06', 'IPA firmware: /soc/qcom,ipa_fws; compatible "qcom,pil-tz-generic"',
  '0x0f (15)', '"ipa_fws" (vendor/firmware ipa_fws.mdt + .b00-.b04; ipa_fws.elf also present)',
  'memory-region <0x91> = pil_ipa_fw_mem ips_fw_region@57100000: base 0x57100000 size 0x10000. Runtime load 0x57100000-0x57105000',
  'none', 'none', 'none', 'none', 'none',
  'qcom,pil-force-shutdown. ipa_gsi_region@57110000 (0x5000) has no referencing node',
  DTS + ':5091-5097,14964-14976; ' + DM + ':999,1003', 'RAW + RUNTIME', 'C01 C05 R05'],
 ['S.07', 'WLAN (WCN3990-class core, firmware runs under modem MSA): no PIL node. /soc/qcom,icnss@C800000 (compatible "qcom,icnss")',
  'none (no qcom,pas-id)', 'wlanmdsp.mbn in modem_a.img:image (loader UNKNOWN, see firmware_images.tsv)',
  'qcom,wlan-msa-fixed-region <0x1f0> = wlan_msa_mem wlan_msa_region@53300000 size 0x200000; qcom,wlan-msa-memory 0x100000',
  'vdd-cx-mx-supply <0x1f1> = pm6125_l8; vdd-1.8-xo <0x8d> = pm6125_l16; vdd-1.3-rfa <0x8b> = pm6125_l17; vdd-3.3-ch0 <0x8c> = pm6125_l23; qcom,vdd-cx-mx-config <640000 640000>; qcom,vdd-3.3-ch0-config <3000000 3312000>',
  'none',
  '12 CE interrupts GIC SPI 0x166-0x171 (358-369), trigger cell 0; smp2p_wlan_1_in (modem smp2p entry "wlan") bit 0 "qcom,smp2p-force-fatal-error", bit 1 "qcom,smp2p-early-crash-ind"',
  'none', 'none', 'reg membase 0xc800000 0x800000, smmu_iova_base 0xa0000000 0x10000000, smmu_iova_ipa 0xb0000000 0x10000; iommus <apps_smmu 0x80 0x1>',
  DTS + ':4350-4355,14745-14765', 'RAW', 'C01 C03'],
 ['S.08', 'WDSP (WCD9340 codec DSP): glink edge /soc/qcom,glink/wdsp, transport "spi", qcom,remote-pid 0x0a; no PIL-TZ node',
  'none', 'cpe_9340.mdt + 12 blobs (no hash segment, see firmware_images.tsv)', 'none', 'none', 'none', 'none', 'none', 'none',
  'runtime: "msm_glink ... no qcom,glink-label for wdsp"',
  DTS + ':4226-4266; ' + DM + ':177', 'RAW + RUNTIME', 'C01 R05'],
 ['S.09', 'Loader driver: CONFIG_MSM_PIL_SSR_GENERIC=y (subsys-pil-tz), CONFIG_MSM_PIL=y, CONFIG_MSM_SUBSYSTEM_RESTART=y. CONFIG_MSM_PIL_MSS_QDSP6V5 is not set: the modem boots through PAS (TZ), not through a self-authenticating MSS driver. CONFIG_REMOTEPROC is not set.',
  '-', '-', '-', '-', '-', '-', '-', '-', '-', 're_drivers/inputs/kernel_54.config:4688,4753-4757; ABS.out A05c (no pil_mss_/q6v5_ symbols, grep exit 1)', 'RAW', 'C04 A05c'],
 ['S.10', 'PAS SCM calls in vmlinux #54 (svc 2 = PIL): pil_init_image_trusted SMC 0x02000201 (PAS_INIT_IMAGE, arginfo 0x82); pil_mem_setup_trusted 0x02000202 (MEM_SETUP, arginfo 3); pil_auth_and_reset 0x02000205 (AUTH_AND_RESET); pil_shutdown_trusted 0x02000206 (SHUTDOWN). __qcom_scm_pas_* use svc 2 cmd 1/2/5/6/7 (7 = IS_SUPPORTED). The pas id comes from DT "qcom,pas-id".',
  '-', '-', '-', '-', 'pil_auth_and_reset calls enable_regulators, prepare_enable_clocks, scm_pas_enable_bw (bus vote on mas-crypto) before the SMC', '-', '-', '-', '-',
  VM + ' pil_init_image_trusted+0x120 VA ffffff80085f6dc0 (off 0x577000); pil_mem_setup_trusted+0x6c (off 0x577204); pil_auth_and_reset+0x14c (off 0x577504); pil_shutdown_trusted+0x1a8 (off 0x577950); __qcom_scm_pas_init_image (off 0xc5c010); pil_tz_driver_probe (off 0x576170) string "qcom,pas-id"',
  'RAW', 'V03'],
 ['S.11', 'Property names read by subsys-pil-tz / subsys_register in #54: "qcom,wdog", "qcom,err-fatal", "qcom,err-ready", "qcom,stop-ack", "qcom,shutdown-ack", "qcom,ramdump-disabled", "qcom,proxy-unvote" (pil_desc_init), "qcom,force-stop" (qcom,smem-states), "qcom,sysmon-id", "qcom,ssctl-instance-id", "qcom,signal-aop", "qcom,spss-scsr-bits". The stock DT has no qcom,signal-aop and no qcom,gpio-force-stop / gpio-shutdown-ack.',
  '-', '-', '-', '-', '-', '-', '-', '-', '-',
  VM + ' subsys_register (off 0x58d6a0), pil_tz_driver_probe (off 0x576170), pil_desc_init (off 0x575758); string file offsets in work_p08/out/V04_strings.out; ABS.out A01b exit 1, A02 exit 1',
  'RAW', 'V03 V04 A01b A02'],
 ['S.12', 'IRQ trigger: wdog cells use flag 1 (edge rising) on wakegic (#interrupt-cells 3, root interrupt-parent). smp2p child IRQs use flag 0. Runtime shows all of them as Edge.',
  '-', '-', '-', '-', '-', '-', '-', '-', '-',
  DTS + ':11,429-439; ' + HW + '/24_interrupts.txt:12,15,16,112-125', 'RAW + RUNTIME', 'C01 R01'],
]
w('subsystems.tsv', H, rows)

# ---------------- reserved_memory.tsv ----------------
H = ['id', 'region (stock label: node)', 'base', 'size', 'end (CALC)', 'stock compatible / flags', 'user in stock DT', 'runtime (#54 dmesg)', 'upstream sm6125.dtsi (HEAD)', L, 'evidence', 'command id']
RM = [
 ('R.01', 'hyp_region: hyp_region@45700000', '0x45700000', '0x600000', '0x45d00000', 'removed-dma-pool, no-map', 'none (phandle 0x3c8 unreferenced)', 'removed pool 6 MiB (line 27)', 'hyp_mem memory@45700000 same base/size (line 264-267)', '14894-14899'),
 ('R.02', 'xbl_aop_mem: xbl_aop_mem@45e00000', '0x45e00000', '0x140000', '0x45f40000', 'removed-dma-pool, no-map', 'none', 'removed pool 1 MiB (line 29)', 'same (269-272)', '14901-14906'),
 ('R.03', 'sec_apps_mem: sec_apps_region@45fff000', '0x45fff000', '0x1000', '0x46000000', 'removed-dma-pool, no-map', 'none', 'line 31', 'same (274-277)', '14908-14913'),
 ('R.04', 'smem_region: smem@46000000', '0x46000000', '0x200000', '0x46200000', 'removed-dma-pool, no-map', 'qcom,smem memory-region <0x7b>, hwlocks <tcsr_mutex 3>', 'line 33', 'smem_mem same (279-282); smem node 370-374 with hwlocks <&tcsr_mutex 3>', '14915-14920,4007-4012'),
 ('R.05', 'removed_region: removed_region@46200000', '0x46200000', '0x2d00000', '0x48f00000', 'removed-dma-pool, no-map', 'none', 'removed pool 45 MiB (line 35)', 'reserved_mem1 same (284-287)', '14922-14927'),
 ('R.06', '(no stock node)', '0x4ab00000', '0x500000', '0x4b000000', '-', '-', 'no node in #54 DT', 'camera_mem memory@4ab00000 exists upstream only (289-292). Stock DT has no region here (ABS A08 exit 1).', '-'),
 ('R.07', 'pil_modem_mem: modem_region@4b000000', '0x4b000000', '0x7e00000', '0x52e00000', 'removed-dma-pool, no-map', 'qcom,mss@6080000 memory-region <0x54>', 'removed pool 126 MiB (line 37); modem loads 0x4b000000-0x52e00000 (line 1203)', 'modem_mem same (294-297)', '14929-14934'),
 ('R.08', 'pil_video_mem: pil_video_region@52e00000', '0x52e00000', '0x500000', '0x53300000', 'removed-dma-pool, no-map', 'qcom,venus@5ae0000 <0x93>', 'line 39; venus loads 0x52e00000-0x53300000 (line 1521)', 'venus_mem same (299-302)', '14936-14941'),
 ('R.09', 'wlan_msa_mem: wlan_msa_region@53300000', '0x53300000', '0x200000', '0x53500000', 'removed-dma-pool, no-map', 'icnss qcom,wlan-msa-fixed-region <0x1f0>', 'line 41', 'wlan_msa_mem same (304-307)', '14943-14948,14752'),
 ('R.10', 'pil_cdsp_mem: cdsp_regions@53500000', '0x53500000', '0x1e00000', '0x55300000', 'removed-dma-pool, no-map', 'qcom,turing@b300000 <0x5e>', 'line 43; cdsp loads 0x53500000-0x55300000 (line 981)', 'cdsp_mem same (309-312)', '14950-14955'),
 ('R.11', 'pil_adsp_mem: pil_adsp_region@55300000', '0x55300000', '0x1e00000', '0x57100000', 'removed-dma-pool, no-map', 'qcom,lpass@ab00000 <0x5b>', 'line 45; adsp loads 0x55300000-0x57100000 (line 982)', 'adsp_pil_mem same (314-317). sm6125-xiaomi-ginkgo.dts deletes it and uses 0x2200000; GT6 needs 0x1e00000 (adsp image span = 0x1e00000, F09)', '14957-14962'),
 ('R.12', 'pil_ipa_fw_mem: ips_fw_region@57100000', '0x57100000', '0x10000', '0x57110000', 'removed-dma-pool, no-map', 'qcom,ipa_fws <0x91>', 'line 47; ipa_fws loads 0x57100000-0x57105000 (line 999)', 'ipa_fw_mem same (319-322)', '14964-14969'),
 ('R.13', 'pil_ipa_gsi_mem: ipa_gsi_region@57110000', '0x57110000', '0x5000', '0x57115000', 'removed-dma-pool, no-map', 'none (phandle 0x3cc unreferenced)', 'line 49', 'ipa_gsi_mem same (324-327)', '14971-14976'),
 ('R.14', 'pil_gpu_mem: gpu_region@57115000', '0x57115000', '0x2000', '0x57117000', 'removed-dma-pool, no-map', 'none (phandle 0x3cd unreferenced; zap loads to dynamic 0xf4600000)', 'line 51; a610_zap line 1105', 'gpu_mem same (329-332)', '14978-14983'),
 ('R.15', 'cont_splash_memory / disp_rdump_memory', '0x5c000000', '0xf00000', '0x5cf00000', 'no compatible, no no-map (label only); two nodes overlap', 'display', 'OVERLAP DETECTED warning (line 14)', 'cont_splash_mem no-map (334-337)', '15042-15058'),
 ('R.16', 'dfps_data_memory: dfps_data_region@5cf00000', '0x5cf00000', '0x100000', '0x5d000000', 'label only', 'display', '-', 'dfps_data_mem (339-342)', '15048-15052'),
 ('R.17', 'qseecom_mem: qseecom_region@5e400000', '0x5e400000', '0x1400000', '0x5f800000', 'shared-dma-pool, no-map', 'qseecom, ION heap 27', 'DMA pool 20 MiB (line 53)', 'qseecom_mem (349-352)', '14992-14997,4441-4445'),
 ('R.18', 'cdsp_sec_mem: cdsp_sec_regions@5f800000', '0x5f800000', '0x1e00000', '0x61600000', 'removed-dma-pool, no-map', 'ION heap 14 SECURE_CARVEOUT child cdsp (token 0x20000000)', 'removed pool 30 MiB (line 55)', 'cdsp_sec_mem same (344-347)', '14985-14990,8407-8415'),
 ('R.19', 'adsp_mem: adsp_region (dynamic)', 'runtime 0xf3800000', '0x800000', 'runtime 0xf4000000', 'shared-dma-pool, reusable (CMA), alignment 0x400000', 'qcom,msm-adsprpc-mem <0x7d> (fastrpc)', 'CMA 8 MiB at 0xf3800000 (lines 21-22)', 'adsp_mem memory@f3400000 fixed no-map (359-362): different base', '15017-15024,4032-4036'),
 ('R.20', 'sdsp_mem: sdsp_region (dynamic)', 'runtime 0xf3400000', '0x400000', 'runtime 0xf3800000', 'shared-dma-pool, reusable (CMA)', 'ION heap 22 DMA', 'CMA 4 MiB at 0xf3400000 (lines 23-24)', 'sdsp_mem memory@f3000000 fixed (354-357): different base', '15026-15033,8417-8421'),
 ('R.21', 'rmtfs (no reserved-memory node)', 'dynamic (UNKNOWN)', '0x200000 (+0x2000 guard)', '-', 'qcom,sharedmem-uio reg <0x0 0x200000>; base 0 = allocate at probe', '/soc/qcom,rmtfs_sharedmem@0', 'msm_sharedmem: Device created for client rmtfs (line 479); physical address not logged', 'none (no rmtfs node in sm6125.dtsi, ABS A03)', '4806-4812'),
 ('R.22', 'linux,cma (default CMA)', 'runtime 0xf4000000', '0x2000000', 'runtime 0xf6000000', 'shared-dma-pool reusable, linux,cma-default', 'kernel', 'CMA 32 MiB at 0xf4000000 (lines 19-20)', '-', '15060-15067'),
]
rows = []
for r in RM:
    ev = (DTS + ':' + r[9] + '; ' if r[9] != '-' else '') + DM + ' (sha256 b53a9e44e0a139bb86406a55c5e85ff12e78366759475d08c2eb5a8cfbac0ec7); ' + ACK + 'arch/arm64/boot/dts/qcom/sm6125.dtsi'
    lab = 'RAW + RUNTIME + DOC'
    if r[0] == 'R.06': lab = 'DOC + RAW (absence)'
    if r[0] == 'R.11': ev += '; sm6125-xiaomi-ginkgo.dts:16,44-47'
    rows.append([r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[7], r[8], lab, ev, 'C01 C05 R05 U01' + (' A08' if r[0] == 'R.06' else '') + (' A03' if r[0] == 'R.21' else '')])
rows.append(['R.23', 'CALC: modem 0x4b000000+0x7e00000 = 0x52e00000 = venus base; venus end 0x53300000 = wlan_msa base; wlan_msa end 0x53500000 = cdsp base; cdsp end 0x55300000 = adsp base; adsp end 0x57100000 = ipa_fw base. The PIL regions are contiguous 0x4b000000-0x57117000.', '-', '-', '-', '-', '-', '-', '-', 'CALC', DTS + ':14929-14983', 'C01'])
rows.append(['R.24', 'Firmware fit (CALC): modem.mdt PT_LOAD span 0x4b000000-0x52e00000 (0x7e00000); adsp 0x55300000-0x57100000 (0x1e00000); cdsp 0x53500000-0x55300000 (0x1e00000); venus span 0x4ff020 (relocatable, region 0x500000); ipa_fws span 0x41c0; a610_zap span 0x830. Each image fills or fits its stock region.', '-', '-', '-', '-', '-', '-', '-', 'RAW + CALC', 'work_p08/out/F09_span.out (from F05_mdt.out program headers)', 'F05 F09'])
w('reserved_memory.tsv', H, rows)

# ---------------- smp2p_glink.tsv ----------------
H = ['id', 'item', 'stock value', 'upstream sm6115.dtsi value (closest pattern)', 'match', L, 'evidence', 'command id']
S6 = ACK + 'arch/arm64/boot/dts/qcom/sm6115.dtsi'
rows = [
 ['P.01', 'smp2p-modem (/soc/qcom,smp2p-modem): qcom,smem / interrupt / mbox / pids', 'qcom,smem <0x1b3 0x1ac> = 435, 428; interrupts <0 0x46 1> = SPI 70 edge rising; mboxes <apcs_glb 0x0e> (bit 14); local-pid 0, remote-pid 1', 'smp2p-mpss: qcom,smem <435>, <428>; GIC_SPI 70 EDGE_RISING; mboxes <&apcs_glb 14>; local 0 remote 1', 'same', 'RAW + DOC', DTS + ':4316-4356; ' + S6 + ':585-607', 'C01 U01'],
 ['P.02', 'smp2p-modem children', 'master-kernel (out, phandle 0x56); slave-kernel (in, 0x55); entry "ipa" out (0x8f) and in (0x90); entry "wlan" in (0x1f2)', 'master-kernel, slave-kernel only', 'stock has 3 extra entries (ipa out/in, wlan in)', 'RAW + DOC', DTS + ':4324-4355; ' + S6 + ':596-606', 'C01 U01'],
 ['P.03', 'smp2p-adsp (/soc/qcom,smp2p-adsp)', 'qcom,smem <0x1bb 0x1ad> = 443, 429; interrupts <0 0x189 1> = SPI 393; mboxes <apcs_glb 0x0a> (bit 10); local 0 remote 2', 'smp2p-adsp: <443>, <429>; GIC_SPI 279; mbox 10; remote 2', 'smem ids and mbox same; IRQ differs (SPI 393 on sm6125 stock vs SPI 279 on sm6115)', 'RAW + DOC', DTS + ':4358-4404; ' + S6 + ':537-559', 'C01 U01'],
 ['P.04', 'smp2p-adsp children', 'master-kernel (0x5d), slave-kernel (0x5c), rdbg out/in (0x1a7/0x1a8), sleepstate out (entry "sleepstate", 0x83), sleepstate_see in (0x84)', 'master-kernel, slave-kernel only', 'stock has rdbg and sleepstate entries', 'RAW + DOC', DTS + ':4366-4403', 'C01 U01'],
 ['P.05', 'smp2p-cdsp (/soc/qcom,smp2p-cdsp)', 'qcom,smem <0x5e 0x1b0> = 94, 432; interrupts <0 0x107 1> = SPI 263; mboxes <apcs_glb 0x1e> (bit 30); local 0 remote 5', 'smp2p-cdsp: <94>, <432>; GIC_SPI 263; mbox 30; remote 5', 'same', 'RAW + DOC', DTS + ':4406-4439; ' + S6 + ':561-583', 'C01 U01'],
 ['P.06', 'smp2p-cdsp children', 'master-kernel (0x60), slave-kernel (0x5f), rdbg out/in (0x1a9/0x1aa)', 'master-kernel, slave-kernel', 'stock has rdbg entries', 'RAW + DOC', DTS + ':4414-4438', 'C01 U01'],
 ['P.07', 'smp2p inbound bit use (all three edges)', 'bit 0 err-fatal, bit 1 err-ready, bit 2 proxy-unvote, bit 3 stop-ack, bit 7 shutdown-ack (modem only); outbound master-kernel bit 0 force-stop', 'interrupts-extended: smp2p_in 0 fatal, 1 ready, 2 handover, 3 stop-ack, 7 shutdown-ack (mpss); smem-states <&x_smp2p_out 0> "stop"', 'same bits; names differ (proxy-unvote = handover, force-stop = stop)', 'RAW + DOC', DTS + ':3028-3031,3799-3802,3823-3826; ' + S6 + ':2064-2081,2709-2726,2851-2867', 'C01 U01'],
 ['P.08', 'smp2p runtime', 'mpm-gic 102 (SPI 70) smp2p count 6; 425 (SPI 393) count 15; 295 (SPI 263) count 2. smp2p child IRQs: modem 0/1/2/3/7, adsp 0/1/2/3, cdsp 0/1/2/3, smp2p_sleepstate 0, ipa_smp2p_clk_vote 0, wlanfw-err 0, wlanfw-early-crash-ind 1', '-', '-', 'RUNTIME + CALC (hwirq = SPI + 32)', HW + '/24_interrupts.txt:17-19,112-125,133,153-154', 'R01'],
 ['P.09', 'smp2p-sleepstate', 'qcom,smp2p-sleepstate: qcom,smem-states <sleepstate_smp2p_out 0>; interrupt-parent sleepstate_smp2p_in, interrupts <0 0>; runtime "got smp2p-sleepstate-in irq 207"', 'no upstream equivalent in sm6115.dtsi', 'stock only', 'RAW + RUNTIME', DTS + ':4308-4314; ' + DM + ':362', 'C01 R05'],
 ['P.10', 'glink edge modem (/soc/qcom,glink/modem)', 'qcom,remote-pid 1; transport "smem"; mboxes <apcs_glb 0x0c> (bit 12) "mpss_smem"; interrupts <0 0x44 1> = SPI 68; qcom,glink-label "mpss"', 'remoteproc_mpss glink-edge: GIC_SPI 68; label "mpss"; remote-pid 1; mbox 12', 'same', 'RAW + DOC', DTS + ':4115-4145; ' + S6 + ':2085-2090', 'C01 U01'],
 ['P.11', 'glink modem channels', 'IPCRTR (intents 0x800x5, 0x2000x3, 0x4400x2); fastrpcglink-apps-dsp; DS (at_mdm0); glink_ssr (notify adsp, cdsp); glinkpkt DATA40_CNTL (smdcntl8), DATA1 (smd7), DATA4 (smd8), DATA11 (smd11); runtime also apr_apps2 on modem', '-', '-', 'RAW + RUNTIME', DTS + ':4125-4144,4268-4305; ' + HW + '/26_bound_drivers.txt:197-207', 'C01 R03'],
 ['P.12', 'glink edge adsp (/soc/qcom,glink/adsp)', 'remote-pid 2; transport smem; mboxes <apcs_glb 0x08> (bit 8) "adsp_smem"; interrupts <0 0x187 1> = SPI 391; glink-label "lpass"', 'remoteproc_adsp glink-edge: GIC_SPI 277; label "lpass"; remote-pid 2; mbox 8', 'mbox, pid, label same; IRQ differs (SPI 391 vs 277)', 'RAW + DOC', DTS + ':4147-4177; ' + S6 + ':2730-2734', 'C01 U01'],
 ['P.13', 'glink adsp channels', 'IPCRTR; apr_audio_svc (intents 0x200 x 0x14); fastrpcglink-apps-dsp; glink_ssr; glinkpkt apr_apps2', '-', '-', 'RAW + RUNTIME', DTS + ':4157-4176,4277-4281; ' + HW + '/26_bound_drivers.txt:196-207', 'C01 R03'],
 ['P.14', 'glink edge cdsp (/soc/qcom,glink/cdsp)', 'remote-pid 5; transport smem; mboxes <apcs_glb 0x1c> (bit 28) "cdsp_smem"; interrupts <0 0x105 1> = SPI 261; glink-label "cdsp"', 'remoteproc_cdsp glink-edge: GIC_SPI 261; label "cdsp"; remote-pid 5; mbox 28', 'same', 'RAW + DOC', DTS + ':4179-4224; ' + S6 + ':2871-2875', 'C01 U01'],
 ['P.15', 'glink cdsp channels', 'IPCRTR; fastrpcglink-apps-dsp; cdsprmglink-apps-dsp (qcom,msm-cdsprm-rpmsg: msm_cdsp_rm qos-latency 44 us, maxhold 20 ms, #cooling-cells 2; msm_hvx_rm #cooling-cells 2); glink_ssr', 'fastrpc node with compute-cb 1..', '-', 'RAW + DOC', DTS + ':4189-4223; ' + S6 + ':2877-2900', 'C01 U01'],
 ['P.16', 'glink runtime interrupts', 'mpm-gic 100 (SPI 68) glink-native 8366; 423 (SPI 391) 9769; 293 (SPI 261) 124; 226 (SPI 194, rpm-glink) 291968', '-', '-', 'RUNTIME + CALC', HW + '/24_interrupts.txt:13,138,139,152', 'R01'],
 ['P.17', 'rpm-glink (/soc/rpm-glink)', 'compatible qcom,glink-rpm; interrupts <0 0xc2 1> = SPI 194; qcom,rpm-msg-ram rpm_msg_ram 0x45f0000 0x7000; mboxes <apcs_glb 0>; glink_ssr notify-edges modem/adsp/cdsp', 'sm6125.dtsi rpm remoteproc glink-edge exists (lines 185-198, mboxes <&apcs_glb 0>)', 'HAVE upstream', 'RAW + DOC', DTS + ':4097-4107,4014-4018; ' + ACK + 'arch/arm64/boot/dts/qcom/sm6125.dtsi:185-198', 'C01 U01'],
 ['P.18', 'APCS IPC mailbox', 'apcs_glb mailbox@0F111000 compatible "qcom,trinket-apcs-hmss-global", reg 0xf111000 0x1000, #mbox-cells 1; runtime bound to qcom_apcs_ipc', 'sm6125.dtsi apcs_glb mailbox@f111000 "qcom,sm6125-apcs-hmss-global", "qcom,msm8994-apcs-kpss-global"', 'HAVE upstream', 'RAW + RUNTIME + DOC', DTS + ':4020-4025; ' + HW + '/25_platform_devices.txt:178; ' + ACK + 'arch/arm64/boot/dts/qcom/sm6125.dtsi:1516-1522', 'C01 R02 U01'],
 ['P.19', 'SMEM and hwlock', 'qcom,smem memory-region smem_region (0x46000000 0x200000), hwlocks <tcsr_mutex 3>; tcsr_mutex syscon 0x340000 0x20000 (stride 0x1000)', 'sm6125.dtsi smem node (370-374) and tcsr_mutex hwlock@340000 (382-386)', 'HAVE upstream', 'RAW + DOC', DTS + ':3994-4012; ' + ACK + 'arch/arm64/boot/dts/qcom/sm6125.dtsi:370-386', 'C01 U01'],
 ['P.20', 'Driver behaviour #54', 'qcom_smp2p_probe reads "qcom,smem", "qcom,local-pid", "qcom,remote-pid", then mbox or "qcom,ipc"; glink_probe reads "qcom,glink-label", "transport" ("smem"/"spss"/"spi"); qcom_glink_smem_register reads "qcom,remote-pid"', 'upstream smp2p.c reads the same qcom,smem / local-pid / remote-pid / mbox (lines 554-579)', 'same properties', 'RAW + DOC', VM + ' qcom_smp2p_probe (off 0x559a20), glink_probe (off 0x5923f0); ' + ACK + 'drivers/soc/qcom/smp2p.c:554-579', 'V03 U01'],
 ['P.21', 'QRTR', 'CONFIG_QRTR=y, CONFIG_QRTR_SMD=y, CONFIG_QRTR_NODE_ID=1; runtime qcom_smd_qrtr bound to IPCRTR on adsp, cdsp, modem', '-', '-', 'RAW + RUNTIME', 're_drivers/inputs/kernel_54.config:1220-1222; ' + HW + '/26_bound_drivers.txt:206', 'C04 R03'],
]
w('smp2p_glink.tsv', H, rows)

# ---------------- rmtfs.tsv ----------------
H = ['id', 'claim', L, 'evidence', 'command id']
P = 'firmware/partbackup_20261210'
rows = [
 ['T.01', 'Stock rmtfs node: /soc/qcom,rmtfs_sharedmem@0, compatible "qcom,sharedmem-uio", reg <0x00 0x200000> (base 0, size 2 MiB), reg-names "rmtfs", qcom,client-id 1, qcom,guard-memory. There is no reserved-memory region for rmtfs.', 'RAW', DTS + ':4806-4812; ABS.out A10 exit 1', 'C01 A10'],
 ['T.02', 'msm_sharedmem_probe (#54): when the resource start is 0 it allocates the buffer with the DMA API. With qcom,guard-memory it allocates size + 0x2000 and moves the start up by 0x1000 (one 4 KiB guard page at each end).', 'RAW', VM + ' msm_sharedmem_probe+0x1e4 (off 0x9297a4) "add w8, w23, #2, lsl #12"; +0x2b4 (off 0x929874) "add x8, x8, #1, lsl #12"', 'V03'],
 ['T.03', 'For client-id 1 without qcom,vm-nav-path, the driver calls hyp_assign_phys: source VMID 3 (HLOS), destination VMIDs {3 HLOS, 0xf MSS_MSA}, permissions {6, 6} (RW).', 'RAW + DOC (VMID names: ' + ACK + 'include/dt-bindings/firmware/qcom,scm.h:12,21)', VM + ' msm_sharedmem_probe+0xf0 (off 0x9296b0) "cmp w9, #1"; +0x230 (off 0x9297f0) x8 = 0xf00000003, x9 = 0x600000006, w6 = 2, bl hyp_assign_phys', 'V03 U01'],
 ['T.04', 'Runtime: msm_sharedmem bound to 0.qcom,rmtfs_sharedmem; /dev/uio0 exists (major 507). The physical address is not in any capture.', 'RUNTIME + UNKNOWN (address)', HW + '/25_platform_devices.txt:3; ' + DM + ':479; captures/aucar_runtime/dev.txt:173; ABS.out A07b exit 1 (root captures/, *.txt *.log *.out)', 'R02 R05 A07b'],
 ['T.05', 'Userspace rmt_storage (#54): "Modem subsystem found on target", then after modem boot opens /boot/modem_fs1, /boot/modem_fs2, /boot/modem_fsg; "Received req_size: 2097152! avail: 2097152"; reads 512 bytes at offset 512 of modem_fs1; later writes 2097152 bytes alternately to modem_fs1 and modem_fs2.', 'RUNTIME', DM + ':1045-1046,1243-1252,2013-2015,2605-2607', 'R05'],
 ['T.06', 'Backing partitions: modemst1 (sdf2) 2097152 bytes sha256 7a3f8cc6cb8cd3e91b47c3f0060eccf1849125826f4dde0d730415ac8d1719d4; modemst2 (sdf3) 2097152 bytes e2e3645a86cbf58e5106af0598b7830e63860479f385c7fb5e3f437d36a061a6; fsg (sdf4) 2097152 bytes 3c7f0693268396fe067f97123505dcfa00204e1efc1d285e650792e8670d05d1.', 'RAW', P + '/MANIFEST.tsv (rows modemst1, modemst2, fsg); work_p08/out/F00_part_sha.out', 'F00'],
 ['T.07', 'EFS image headers (first 16 bytes): modemst1 10000000 03000000 d8010000 ...; modemst2 11000000 03000000 d8010000 ...; fsg 14000000 03000000 d8010000 00000000. Word 1 = 3 and word 2 = 0x1d8 in all three. Contents were not decoded.', 'RAW', 'work_p08/out/F08_efs_hdr.out (xxd -p -l 16)', 'F08'],
 ['T.08', 'Upstream qcom_rmtfs_mem: needs a reserved-memory node "qcom,rmtfs-mem" with a fixed reg, qcom,client-id (required), optional qcom,vmid list (driver adds HLOS itself), optional qcom,use-guard-pages (discards first and last 4 KiB).', 'DOC', ACK + 'drivers/soc/qcom/rmtfs_mem.c:188-190,207-210,239-272; ' + ACK + 'Documentation/devicetree/bindings/reserved-memory/qcom,rmtfs-mem.yaml', 'U01'],
 ['T.09', 'Stock-to-upstream mapping: qcom,client-id = <1>; qcom,vmid = <QCOM_SCM_VMID_MSS_MSA> (0xf; stock has no NAV VMID); qcom,use-guard-pages replaces qcom,guard-memory; reg size 0x202000 keeps 2 MiB usable after the guard pages.', 'INFERENCE (basis: T.01-T.03, T.05 req_size 2097152, T.08)', 'T.01-T.08', 'V03 U01'],
 ['T.10', 'rmtfs base address for 6.18: stock has no fixed address. 0x5d000000-0x5e400000 is not in any stock reserved region (dfps ends 0x5d000000, qseecom starts 0x5e400000). Whether the modem or TZ restricts the rmtfs address is UNKNOWN. Status: DECIDE.', 'CALC + UNKNOWN', 'reserved_memory.tsv R.16, R.17', 'C01'],
 ['T.11', 'Upstream sm6115.dtsi pattern: rmtfs_mem memory@89b01000 compatible "qcom,rmtfs-mem", reg size 0x200000, no-map, qcom,client-id 1, qcom,vmid <QCOM_SCM_VMID_MSS_MSA QCOM_SCM_VMID_NAV>. The upstream sm6125.dtsi has no rmtfs node.', 'DOC + DOC (absence)', S6 + ':527-534; ABS.out A03 (only rpm glink-edge line 188 matched)', 'U01 A03'],
 ['T.12', 'memshare (not rmtfs, modem-related): qcom,memshare clients: client-id 0 (label modem, size 0, allocate-boot-time; runtime name memshare_GPS), client-id 2 (FTM, size 0), client-id 1 (DIAG, 0x500000, allocate-on-request). Runtime: modem requested 5242880 bytes for client 1, result 0.', 'RAW + RUNTIME', DTS + ':449-475; ' + DM + ':348-350,1258-1259,1266', 'C01 R05'],
 ['T.13', 'Upstream 6.18 has no memshare driver (drivers/soc/qcom/memshare.c absent, git cat-file exit 128). Effect of a missing memshare on the Fibocom modem: UNKNOWN.', 'DOC (absence) + UNKNOWN', 'work_p08/out/U02_presence.out', 'U02'],
]
w('rmtfs.tsv', H, rows)

# ---------------- qmi_services.tsv ----------------
H = ['id', 'service / client', 'stock parameters', 'runtime', 'upstream 6.18 counterpart', L, 'evidence', 'command id']
rows = [
 ['Q.01', 'SSCTL (sysmon over QMI, CONFIG_MSM_SYSMON_QMI_COMM=y)', 'qcom,ssctl-instance-id: modem 0x12, adsp 0x14, cdsp 0x17; qcom,sysmon-id 0/1/7 (SMD sysmon ids, not used for QMI)', 'sysmon-qmi: SSCTL connection for cdsp (9.0548 s), adsp (9.0552 s), modem (12.7703 s)', 'qcom_sysmon via pas data ssctl_id: adsp_resource_init 0x14, cdsp_resource_init 0x17, sc8180x_mpss_resource 0x12; sysmon_name adsp/cdsp/modem', 'RAW + RUNTIME + DOC', DTS + ':3021-3022,3794-3795,3818-3819; ' + DM + ':1025,1027,1242; ' + ACK + 'drivers/remoteproc/qcom_q6v5_pas.c:823-831,954-962,1194-1207', 'C01 R05 U01'],
 ['Q.02', 'Service locator + service notifier (PDR), CONFIG_MSM_SERVICE_LOCATOR=y, CONFIG_MSM_SERVICE_NOTIFIER=y', 'fastrpc: qcom,fastrpc-adsp-audio-pdr, qcom,fastrpc-adsp-sensors-pdr; apr qcom,subsys-name "apr_adsp"', 'servloc initialized 9.098 s; service-notifier instance 74 (adsp, twice), instance 180 (modem); "Indication received from msm/modem/wlan_pd"', 'qcom_pd_mapper (in-kernel). sm6115_domains = adsp_audio_pd, adsp_root_pd, adsp_sensor_pd (instance 74), cdsp_root_pd (76), mpss_root_pd_gps, mpss_wlan_pd (180). No "qcom,sm6125" entry in the match table.', 'RAW + RUNTIME + DOC', DTS + ':4042-4043,14208-14211; ' + DM + ':1032-1038,1241,1303-1304; ' + ACK + 'drivers/soc/qcom/qcom_pd_mapper.c:254-358,472-480,562-579; ABS.out A09 exit 1', 'C01 R05 U01 A09'],
 ['Q.03', 'QMI TMD cooling (qcom,qmi-cooling-devices, CONFIG_QTI_QMI_COOLING_DEVICE=y)', 'modem qcom,instance-id 0: pa, modem, modem_current, modem_skin, cpuv_restriction_cold; adsp instance 1: cpuv_restriction_cold; cdsp instance 0x43: cpuv_restriction_cold. All #cooling-cells 2.', 'driver qmi-cooling-device bound to soc:qmi-tmd-devices; runtime max states from step 07 F.05 (modem_pa 3, modem_proc 3, modem_current 3, modem_skin 3, modem_vdd 1, adsp_vdd 1, cdsp_vdd 1)', 'No QMI TMD cooling driver in ACK 6.18 (drivers/thermal/qcom has no qmi-cooling.c; git cat-file exit 128). Closes step 07 F.07.', 'RAW + RUNTIME + DOC (absence)', DTS + ':14673-14729; ' + HW + '/25_platform_devices.txt:491; re_drivers/platform/07_thermal_cpufreq/feeds_next_items.tsv F.05; work_p08/out/U02_presence.out', 'C01 C04 R02 U02'],
 ['Q.04', 'CDSP request manager (not QMI: glink channel cdsprmglink-apps-dsp)', 'msm_cdsp_rm and msm_hvx_rm cooling devices (#cooling-cells 2)', 'msm_cdsp_rm probe at 8.2298 s after cdsp boot', 'no upstream driver found in drivers/soc/qcom or drivers/thermal/qcom file lists (U02 listing)', 'RAW + RUNTIME + DOC (absence)', DTS + ':4200-4218; ' + DM + ':986; work_p08/out/U02_presence.out', 'C01 R05 U02'],
 ['Q.05', 'IPA QMI (modem driver init)', 'rmnet-ipa3 qcom,rmnet-ipa-ssr; ipa qcom,ipa-hw-ver 0x10; smp2p ipa out/in', '"Sending QMI_IPA_INIT_MODEM_DRIVER_REQ_V01" 12.8809 s, response 12.8932 s', 'drivers/net/ipa (present); sm6125 IPA data/compatible not checked in this step', 'RAW + RUNTIME + DOC', DTS + ':5018-5067; ' + DM + ':1261,1265; work_p08/out/U02_presence.out', 'C01 R05 U02'],
 ['Q.06', 'WLAN firmware QMI (icnss_qmi, wlfw)', 'CONFIG_ICNSS=y, CONFIG_ICNSS_QMI=y', '"icnss_qmi: QMI Server Connected: state: 0x980" 13.4970 s; "WLAN FW is ready: 0xd87" 16.2356 s; firmware build version 30220356', 'ath10k snoc + qmi (present); WLAN step 10', 'RAW + RUNTIME + DOC', 're_drivers/inputs/kernel_54.config:4773-4775; ' + DM + ':1305,1400,1427; work_p08/out/U02_presence.out', 'C04 R05 U02'],
 ['Q.07', 'rmtfs QMI (userspace rmt_storage)', 'client-id 1 via sharedmem uio', 'open requests for /boot/modem_fs1, modem_fs2, modem_fsg 12.7706-12.7836 s', 'userspace rmtfs daemon + qcom_rmtfs_mem (rmtfs.tsv T.08)', 'RUNTIME + DOC', DM + ':1243-1248', 'R05 U01'],
 ['Q.08', 'memshare QMI (CONFIG_MEM_SHARE_QMI_SERVICE=y)', 'see rmtfs.tsv T.12', 'memshare_alloc client 1 size 5242880 result 0', 'no upstream driver (rmtfs.tsv T.13)', 'RAW + RUNTIME + DOC (absence)', 're_drivers/inputs/kernel_54.config:4807; ' + DM + ':1258-1266', 'C04 R05 U02'],
 ['Q.09', 'coresight remote ETM QMI', 'modem_etm0, turing_etm0, audio_etm0 (qcom,coresight-remote-etm)', 'connections to QMI instance 2 (modem), 13 (turing), 5 (audio)', 'not needed for boot (no action)', 'RUNTIME', DM + ':652,1026,1030,1257', 'R05'],
 ['Q.10', 'QRTR modem readiness', 'CONFIG_QRTR_NODE_ID=1', '"qrtr: Modem QMI Readiness RX cmd:0x2 node[0x0]" 12.7505 s', 'qrtr + qrtr-smd (upstream)', 'RAW + RUNTIME', 're_drivers/inputs/kernel_54.config:1221; ' + DM + ':1240', 'C04 R05'],
]
w('qmi_services.tsv', H, rows)
print('ok')
