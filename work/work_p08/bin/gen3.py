# Writes runtime_state.tsv, upstream_618.tsv, feeds_next_items.tsv, method.tsv (step 08)
import sys, os
OUT = sys.argv[1]
DTS = 're_drivers/inputs/base_dtb0.dts'
HW = 'captures/aucar_runtime/field_20261213_hwscan/hwscan'
DM = 'captures/aucar_runtime/field_20261211_probe_05/14_dmesg.txt'
VM = 're_drivers/inputs/vmlinux54.elf'
ACK = 'ACK 6.18 git 58e1a36 HEAD:'
S6 = ACK + 'arch/arm64/boot/dts/qcom/sm6115.dtsi'
S5 = ACK + 'arch/arm64/boot/dts/qcom/sm6125.dtsi'
PAS = ACK + 'drivers/remoteproc/qcom_q6v5_pas.c'
L = 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)'

def w(name, header, rows):
    with open(os.path.join(OUT, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            assert len(r) == len(header), (name, r[0], len(r), len(header))
            for c in r:
                assert '\t' not in c and '\n' not in c, (name, r[0], c)
            f.write('\t'.join(r) + '\n')

# ---------------- runtime_state.tsv ----------------
H = ['id', 'item', 'value', L, 'evidence', 'command id']
rows = [
 ['RS.00', 'capture provenance', 'hwscan device clock 2026-01-22T01:37:01Z-01:37:11Z (provenance UNVERIFIED). Boot dmesg: Linux 4.14.190-perf #54 (14_dmesg.txt sha256 b53a9e44e0a139bb86406a55c5e85ff12e78366759475d08c2eb5a8cfbac0ec7). field_20261210_125956/dmesg.txt is build #60 and is not used.', 'RUNTIME', HW + '/28_remoteproc_subsys.txt:2; ' + DM + ':4; captures/aucar_runtime/field_20261210_125956/dmesg.txt:1', 'R05 R06'],
 ['RS.01', 'msm_subsys devices', 'subsys0 modem ONLINE fw=modem; subsys1 adsp ONLINE; subsys2 cdsp ONLINE; subsys3 ipa_fws ONLINE; subsys4 venus ONLINE; subsys5 a610_zap ONLINE. /sys/class/remoteproc is empty.', 'RUNTIME', HW + '/28_remoteproc_subsys.txt:3-9', 'R06'],
 ['RS.02', 'subsys-pil-tz bound devices', '5ae0000.qcom,venus, 6080000.qcom,mss, ab00000.qcom,lpass, b300000.qcom,turing, soc:qcom,ipa_fws, soc:qcom,kgsl-hyp', 'RUNTIME', HW + '/26_bound_drivers.txt:177; ' + HW + '/25_platform_devices.txt:101,130,163,166,262,264', 'R02 R03'],
 ['RS.03', 'cdsp boot (#54)', 'loading 0x53500000-0x55300000 at 8.0903 s; out of reset 8.2027 s; error handling up 8.2176 s; "Power/Clock ready interrupt" 8.2221 s; SSCTL up 9.0548 s', 'RUNTIME', DM + ':981,983-985,1025', 'R05'],
 ['RS.04', 'adsp boot', 'loading 0x55300000-0x57100000 at 8.0912 s; out of reset 8.3974 s; ready 8.4340 s; apr_audio_svc Up 8.4445 s; SSCTL 9.0552 s; "apr_adsp_up: Q6 is Up" 9.1116 s', 'RUNTIME', DM + ':982,990-994,1027,1039', 'R05'],
 ['RS.05', 'ipa_fws boot', 'loading 0x57100000-0x57105000 at 8.5923 s; out of reset 8.6216 s', 'RUNTIME', DM + ':999,1003', 'R05'],
 ['RS.06', 'a610_zap boot', 'loading 0xf4600000-0xf4601000 at 10.1190 s; out of reset 10.1377 s', 'RUNTIME', DM + ':1105-1106', 'R05'],
 ['RS.07', 'modem boot', '"Changing subsys fw_name to modem" 11.8558 s (subsystem_get from userspace); ueventd loads modem.mdt, .b02-.b05 from /devices/platform/soc/6080000.qcom,mss/firmware; loading 0x4b000000-0x52e00000 at 11.9212 s; out of reset 12.6746 s; ready 12.7068 s; QRTR readiness 12.7505 s; SSCTL 12.7703 s; rmt_storage opens modem_fs1/fs2/fsg 12.7706 s', 'RUNTIME', DM + ':1195,1202-1212,1203,1226,1232-1233,1240-1243', 'R05'],
 ['RS.08', 'venus boot', '"Changing subsys fw_name to venus" 21.0219 s; loading 0x52e00000-0x53300000 at 21.0369 s; out of reset 21.0982 s', 'RUNTIME', DM + ':1518-1528', 'R05'],
 ['RS.09', 'WLAN', 'icnss probed 0.6217 s; service-notifier msm/modem/wlan_pd indication 13.4936 s; icnss QMI server connected 13.4970 s; "WLAN FW is ready: 0xd87" 16.2356 s', 'RUNTIME', DM + ':345-347,1303-1305,1400', 'R05'],
 ['RS.10', 'probe-time warnings', '"qcom_glink_rpm soc:rpm-glink: failed to register early notif -22"; "msm_glink soc:qcom,glink: no qcom,glink-label for wdsp"; ipa3_smp2p_probe "fail to get smp2p clk resp bit -517" (two times, deferral)', 'RUNTIME', DM + ':175,177,319,323', 'R05'],
 ['RS.11', 'remoteproc IRQ counts', 'wdog: modem (hwirq 339) 0, adsp (428) 0, cdsp (297) 0. smp2p parents: 102 = 6, 425 = 15, 295 = 2. glink: 100 = 8366, 423 = 9769, 293 = 124, rpm 226 = 291968. smp2p children "error_ready_interrupt" count 1 each; modem/adsp/cdsp bit 2 (proxy-unvote) count 1 each.', 'RUNTIME', HW + '/24_interrupts.txt:12-19,112-125,138-139,152', 'R01'],
 ['RS.12', 'rpmsg channels bound', 'qcom_smd_qrtr: adsp, cdsp, modem IPCRTR; glink_ssr: adsp, cdsp, modem, rpm-glink; fastrpc: adsp, cdsp; cdsprm; apr_audio_svc; glink_pkt DS, DATA1, DATA4, DATA11, apr_apps2 (adsp and modem); rpmsg_chrdev on all edges', 'RUNTIME', HW + '/26_bound_drivers.txt:196-207', 'R03'],
 ['RS.13', 'loaders and helpers bound', 'adsp-loader, cdsp-loader, fastrpc, glink_pkt, icnss, ipa, memshare (+3 children), msm_cdsp_rm, msm_hvx_rm, msm_glink, msm_sharedmem, qcom-smem, qcom_apcs_ipc, qcom_glink_rpm, qcom_hwspinlock, qcom_smp2p (adsp, cdsp, modem), qmi-cooling-device, smp2p_sleepstate', 'RUNTIME', HW + '/26_bound_drivers.txt:15,25,40,43,49,52,58-59,102,109,111,121,148,151-153,155,157,174', 'R03'],
 ['RS.14', 'SSR userspace', 'avc denial for ssr_setup on /sys/devices/platform/soc/5ae0000.qcom,venus/subsys4/restart_level: a vendor script sets the restart level at boot. The value that it writes is UNKNOWN.', 'RUNTIME + UNKNOWN', DM + ':1169', 'R05'],
]
w('runtime_state.tsv', H, rows)

# ---------------- upstream_618.tsv ----------------
H = ['id', 'kind (HAVE/MISSING/ADD/LINE/DECIDE)', 'target', 'content (LINE: "\\t" = one tab of indent)', L, 'evidence', 'command id']
rows = [
 ['U.01', 'HAVE', 'arch/arm64/boot/dts/qcom/sm6125.dtsi', 'reserved-memory has all stock PIL regions with the same base/size: modem_mem 0x4b000000/0x7e00000, venus_mem 0x52e00000/0x500000, wlan_msa_mem 0x53300000/0x200000, cdsp_mem 0x53500000/0x1e00000, adsp_pil_mem 0x55300000/0x1e00000, ipa_fw_mem 0x57100000/0x10000, ipa_gsi_mem 0x57110000/0x5000, gpu_mem 0x57115000/0x2000, cdsp_sec_mem 0x5f800000/0x1e00000, smem_mem 0x46000000/0x200000. Extra upstream-only camera_mem 0x4ab00000/0x500000.', 'DOC + RAW', S5 + ':259-368; reserved_memory.tsv', 'U01 C01'],
 ['U.02', 'HAVE', 'arch/arm64/boot/dts/qcom/sm6125.dtsi', 'smem (hwlocks <&tcsr_mutex 3>), tcsr_mutex hwlock@340000, apcs_glb mailbox@f111000 (#mbox-cells 1), rpm remoteproc glink-edge, rpmcc (RPM_SMD_XO_CLK_SRC), rpmpd (SM6125_VDDCX / VDDMX only).', 'DOC', S5 + ':185-209,370-386,1516-1522; ' + ACK + 'drivers/clk/qcom/clk-smd-rpm.c:1168-1169; ' + ACK + 'drivers/pmdomain/qcom/rpmpd.c:883-895', 'U01'],
 ['U.03', 'MISSING', 'arch/arm64/boot/dts/qcom/sm6125.dtsi and 3 sm6125 board dts', 'No remoteproc_adsp/cdsp/mpss, no smp2p-* nodes, no rmtfs_mem, no firmware-name in any sm6125 board.', 'DOC (absence)', 'ABS.out A03 (only line 188 rpm glink-edge matched), A13 exit 1', 'A03 A13'],
 ['U.04', 'MISSING', 'drivers/remoteproc/qcom_q6v5_pas.c; bindings remoteproc', 'No "qcom,sm6125-*-pas" compatible in the driver or in qcom,sm6115-pas.yaml / qcom,pas-common.yaml.', 'DOC (absence)', 'ABS.out A04 exit 1', 'A04'],
 ['U.05', 'HAVE', 'drivers/remoteproc/qcom_q6v5_pas.c', 'Closest MPSS: "qcom,sm6115-mpss-pas" -> sc8180x_mpss_resource: modem.mdt, pas_id 4, crash_reason_smem 421, proxy_pd_names {"cx"}, load_state "modem", ssr_name "mpss", sysmon_name "modem", ssctl_id 0x12, auto_boot false. All ids equal the stock DT (pas 4, smem-id 0x1a5, ssctl 0x12).', 'DOC + RAW', PAS + ':1194-1207,1498; subsystems.tsv S.01', 'U01 C01'],
 ['U.06', 'HAVE', 'drivers/remoteproc/qcom_q6v5_pas.c', 'Closest CDSP: "qcom,sm6115-cdsp-pas" -> cdsp_resource_init: cdsp.mdt, pas_id 18, crash 601, ssr "cdsp", sysmon "cdsp", ssctl 0x17, auto_boot true, no proxy_pd_names. Ids equal stock (0x12, 0x259, 0x17). Difference: stock proxy-votes VDD_CX; cdsp_resource_init votes no power domain (qcom_pas_pds_attach returns 0 when pd_names is NULL).', 'DOC + RAW', PAS + ':497-504,954-962,1497; subsystems.tsv S.03', 'U01 C01'],
 ['U.07', 'HAVE', 'drivers/remoteproc/qcom_q6v5_pas.c', 'Closest ADSP: "qcom,sm6115-adsp-pas" -> adsp_resource_init: adsp.mdt, pas_id 1, crash 423, ssr "lpass", sysmon "adsp", ssctl 0x14, no proxy_pd_names. Ids equal stock. Difference: the sm6115 binding wants power-domains lcx + lmx (SM6115_VDD_LPI_CX/MX); sm6125 rpmpd has no LPI domains; stock ADSP votes VDD_CX only.', 'DOC + RAW', PAS + ':823-831,1496; ' + ACK + 'Documentation/devicetree/bindings/remoteproc/qcom,sm6115-pas.yaml:97-112; ' + ACK + 'include/dt-bindings/power/qcom-rpmpd.h:181-187; subsystems.tsv S.02', 'U01 C01'],
 ['U.08', 'HAVE', 'drivers/remoteproc/qcom_q6v5_pas.c', 'Candidate data with a single "cx" proxy domain and no QMP need: msm8996_adsp_resource (adsp.mdt, pas 1, crash 423, ssctl 0x14, proxy {"cx"}); sm8150_cdsp_resource (cdsp.mdt, pas 18, crash 601, ssctl 0x17, proxy {"cx"}, load_state "cdsp"). load_state is ignored when no qcom,qmp is present (qmp_get -ENODEV -> qmp NULL).', 'DOC', PAS + ':940-952,1027-1040; ' + ACK + 'drivers/remoteproc/qcom_q6v5.c:24-29,335-340', 'U01'],
 ['U.09', 'DECIDE', 'drivers/remoteproc/qcom_q6v5_pas.c + bindings', 'Option A: add "qcom,sm6125-adsp-pas" (data like msm8996_adsp_resource), "qcom,sm6125-cdsp-pas" (data like sm8150_cdsp_resource or a copy without load_state), "qcom,sm6125-mpss-pas" (sc8180x_mpss_resource), each with power-domains <&rpmpd SM6125_VDDCX> "cx". Option B: reuse the sm6115 compatibles (no driver change); then ADSP and CDSP get no CX proxy vote and the ADSP node fails the sm6115 binding (lcx/lmx).', 'INFERENCE (basis: U.05-U.08, stock proxy vdd_cx on all three)', 'U.05-U.08; subsystems.tsv S.01-S.03', 'U01 C01'],
 ['U.10', 'DECIDE', 'CX proxy level', 'Stock votes VDD_CX level 384 (RPM_SMD_LEVEL_TURBO) + 100 mA during boot (proxy, released on proxy-unvote IRQ or after 10 s). Upstream qcom_pas_pds_enable votes INT_MAX; sm6125 rpmpd clamps to max_state RPM_SMD_LEVEL_BINNING (512). The upstream vote is one level higher than stock.', 'RAW + DOC + INFERENCE (basis: rpmpd clamps to max_state)', DTS + ':3015,3020; ' + PAS + ':160; ' + ACK + 'drivers/pmdomain/qcom/rpmpd.c:892-895; ' + ACK + 'include/dt-bindings/power/qcom-rpmpd.h:210,213', 'C01 U01'],
 ['U.11', 'HAVE', 'interrupt numbers sm6125 vs sm6115', 'MPSS and CDSP use the same GIC SPIs as sm6115 (wdog 307/265, glink 68/261, smp2p 70/263). ADSP differs: stock wdog SPI 396 (sm6115 282), glink SPI 391 (277), smp2p SPI 393 (279). Stock ADSP reg 0xab00000 (sm6115 0x0a400000).', 'RAW + DOC', DTS + ':3028,3799,3823,4120,4152,4184,4319,4361,4409; ' + S6 + ':541,565,589,2064,2086,2709,2731,2851,2872', 'C01 U01'],
 ['U.12', 'HAVE', 'firmware file format', 'Upstream qcom_mdt_load loads split images: it requests "<name>.bNN" for each segment, so the stock modem.mdt/.bNN set works with firmware-name "<path>/modem.mdt". Stock images are MBN v6, SHA-384, RSA-2048 test-root signed (firmware_images.tsv).', 'DOC + RAW', ACK + 'drivers/soc/qcom/mdt_loader.c:83-84; firmware_images.tsv I.01-I.09', 'U01 F05'],
 ['U.13', 'DECIDE', 'board dts firmware-name', 'Stock DT firmware names are "modem", "adsp", "cdsp", "venus", "a610_zap", "ipa_fws". Upstream boards use a path, e.g. "qcom/sm6115/LENOVO/J606F/adsp.mbn". The GT6 path (e.g. "qcom/sm6125/<vendor>/<board>/") is an owner decision.', 'RAW + DOC', DTS + ':3018,3796,3820,5094,5114,11811; ' + ACK + 'arch/arm64/boot/dts/qcom/sm6115p-lenovo-j606f.dts:72,133,138,143', 'C01 U01'],
 ['U.14', 'MISSING', 'drivers/soc/qcom/qcom_pd_mapper.c', 'No "qcom,sm6125" in qcom_pdm_domains. sm6115_domains (adsp audio/root/sensor pd 74, cdsp root 76, mpss root gps + wlan pd 180) match the stock PDR instances 74 and 180. Add { .compatible = "qcom,sm6125", .data = sm6115_domains }.', 'DOC (absence) + INFERENCE (basis: qmi_services.tsv Q.02)', ACK + 'drivers/soc/qcom/qcom_pd_mapper.c:472-480,562-579; ABS.out A09 exit 1', 'U01 A09'],
 ['U.15', 'MISSING', 'drivers/thermal', 'No QMI TMD cooling driver and no CDSP RM cooling driver in 6.18. The stock modem/adsp/cdsp cooling devices have no 6.18 counterpart.', 'DOC (absence)', 'work_p08/out/U02_presence.out', 'U02'],
 ['U.16', 'ADD', 'kernel config (6.18)', 'CONFIG_QCOM_Q6V5_PAS, CONFIG_QCOM_SYSMON, CONFIG_QCOM_SMP2P, CONFIG_QCOM_SMEM, CONFIG_QCOM_APCS_IPC, CONFIG_RPMSG_QCOM_GLINK_SMEM, CONFIG_QRTR_SMD, CONFIG_QCOM_RMTFS_MEM, CONFIG_QCOM_PD_MAPPER. Userspace: rmtfs daemon (modem only).', 'DOC', 'work_p08/out/U04_kconfig.out; ' + ACK + 'drivers/remoteproc/Kconfig:216-228,257-262', 'U04'],
 ['U.17', 'DECIDE', 'rmtfs_mem address', 'See rmtfs.tsv T.09-T.10. Candidate reg <0x0 0x5d000000 0x0 0x202000> with qcom,use-guard-pages. Needs #include <dt-bindings/firmware/qcom,scm.h> in sm6125.dtsi (not in its include list).', 'CALC + INFERENCE (basis: rmtfs.tsv T.09-T.10)', S5 + ':6-13; rmtfs.tsv', 'U01 C01'],
 ['U.19', 'HAVE', 'syntax check of the LINE rows', 'All LINE blocks (L.SMP2P, L.RMTFS, L.RPROC, L.BOARD) were joined into one test DTS with stub labels (intc, rpmcc, rpmpd, apcs_glb, modem_mem, cdsp_mem, adsp_pil_mem) and stub macro values, preprocessed with cc -E and compiled with dtc: exit 0. This checks syntax only, not bindings (no dtbs_check).', 'CALC', 'work_p08/dtc/test.dts; work_p08/out/U06_dtc.out', 'U06'],
 ['U.18', 'HAVE (not used)', 'smp2p-mpss children', 'Stock "wlan" inbound entry has no consumer pattern in upstream sdm845/sc7180/sm6350 dtsi (no entry-name "wlan"). Upstream IPA uses ipa_smp2p_out "ipa-ap-to-modem" and ipa_smp2p_in "ipa-modem-to-ap" (entry "ipa").', 'DOC', 'work_p08/out/U05_smp2p_children.out', 'U05'],
]
# LINE rows: exact text for sm6125.dtsi
def block(prefix, where, lines, label, ev):
    out = []
    for i, t in enumerate(lines):
        out.append([prefix + '.%02d' % (i + 1), 'LINE', where, t.replace('\t', '\\t') if t else '(empty line)', label, ev, 'U01 C01'])
    return out

SMP2P = []
for name, lab, smem, spi, mbox, pid in [('adsp', 'adsp', '<443>, <429>', 393, 10, 2), ('cdsp', 'cdsp', '<94>, <432>', 263, 30, 5), ('mpss', 'modem', '<435>, <428>', 70, 14, 1)]:
    SMP2P += ['\tsmp2p-%s {' % name,
              '\t\tcompatible = "qcom,smp2p";',
              '\t\tqcom,smem = %s;' % smem,
              '',
              '\t\tinterrupts = <GIC_SPI %d IRQ_TYPE_EDGE_RISING>;' % spi,
              '',
              '\t\tmboxes = <&apcs_glb %d>;' % mbox,
              '',
              '\t\tqcom,local-pid = <0>;',
              '\t\tqcom,remote-pid = <%d>;' % pid,
              '',
              '\t\t%s_smp2p_out: master-kernel {' % lab,
              '\t\t\tqcom,entry-name = "master-kernel";',
              '\t\t\t#qcom,smem-state-cells = <1>;',
              '\t\t};',
              '',
              '\t\t%s_smp2p_in: slave-kernel {' % lab,
              '\t\t\tqcom,entry-name = "slave-kernel";',
              '',
              '\t\t\tinterrupt-controller;',
              '\t\t\t#interrupt-cells = <2>;',
              '\t\t};']
    if name == 'mpss':
        SMP2P += ['',
                  '\t\tipa_smp2p_out: ipa-ap-to-modem {',
                  '\t\t\tqcom,entry-name = "ipa";',
                  '\t\t\t#qcom,smem-state-cells = <1>;',
                  '\t\t};',
                  '',
                  '\t\tipa_smp2p_in: ipa-modem-to-ap {',
                  '\t\t\tqcom,entry-name = "ipa";',
                  '\t\t\tinterrupt-controller;',
                  '\t\t\t#interrupt-cells = <2>;',
                  '\t\t};']
    SMP2P += ['\t};', '']
rows += block('L.SMP2P', 'sm6125.dtsi root level, insert after smem node (HEAD line 374)', SMP2P,
              'RAW + DOC (values from stock DT, layout from sm6115.dtsi; ipa children from sc7180/sdm845 pattern)',
              DTS + ':4316-4439; ' + S6 + ':537-607; work_p08/out/U05_smp2p_children.out')

RMT = ['\t\trmtfs_mem: memory@5d000000 {',
       '\t\t\tcompatible = "qcom,rmtfs-mem";',
       '\t\t\treg = <0x0 0x5d000000 0x0 0x202000>;',
       '\t\t\tno-map;',
       '',
       '\t\t\tqcom,client-id = <1>;',
       '\t\t\tqcom,vmid = <QCOM_SCM_VMID_MSS_MSA>;',
       '\t\t\tqcom,use-guard-pages;',
       '\t\t};']
rows += block('L.RMTFS', 'sm6125.dtsi reserved-memory, insert after dfps_data_mem (HEAD line 342); base address = DECIDE (U.17)', RMT,
              'INFERENCE (basis: rmtfs.tsv T.01-T.03, T.09-T.10)', DTS + ':4806-4812; ' + S6 + ':527-534')

def rproc(lbl, addr, reg, compat, spi_wd, smp, nirq, names, pd, mem, glink_spi, glabel, gpid, gmbox):
    t = ['\t\t%s: remoteproc@%x {' % (lbl, addr),
         '\t\t\tcompatible = "%s";' % compat,
         '\t\t\treg = <0x%08x 0x%x>;' % (addr, reg),
         '',
         '\t\t\tinterrupts-extended = <&intc GIC_SPI %d IRQ_TYPE_EDGE_RISING>,' % spi_wd]
    bits = [0, 1, 2, 3] + ([7] if nirq == 6 else [])
    for j, b in enumerate(bits):
        end = ';' if j == len(bits) - 1 else ','
        t.append('\t\t\t\t\t      <&%s_smp2p_in %d IRQ_TYPE_EDGE_RISING>%s' % (smp, b, end))
    t += ['\t\t\tinterrupt-names = "wdog", "fatal", "ready", "handover",',
          '\t\t\t\t\t  "stop-ack"%s;' % (', "shutdown-ack"' if nirq == 6 else ''),
          '',
          '\t\t\tclocks = <&rpmcc RPM_SMD_XO_CLK_SRC>;',
          '\t\t\tclock-names = "xo";',
          '',
          '\t\t\tpower-domains = <&rpmpd SM6125_VDDCX>;',
          '\t\t\tpower-domain-names = "cx";',
          '',
          '\t\t\tmemory-region = <&%s>;' % mem,
          '',
          '\t\t\tqcom,smem-states = <&%s_smp2p_out 0>;' % smp,
          '\t\t\tqcom,smem-state-names = "stop";',
          '',
          '\t\t\tstatus = "disabled";',
          '',
          '\t\t\tglink-edge {',
          '\t\t\t\tinterrupts = <GIC_SPI %d IRQ_TYPE_EDGE_RISING>;' % glink_spi,
          '\t\t\t\tlabel = "%s";' % glabel,
          '\t\t\t\tqcom,remote-pid = <%d>;' % gpid,
          '\t\t\t\tmboxes = <&apcs_glb %d>;' % gmbox,
          '\t\t\t};',
          '\t\t};',
          '']
    return t
RP = rproc('remoteproc_mpss', 0x6080000, 0x100, 'qcom,sm6125-mpss-pas', 307, 'modem', 6, None, 'cx', 'modem_mem', 68, 'mpss', 1, 12)
RP += rproc('remoteproc_adsp', 0xab00000, 0x100, 'qcom,sm6125-adsp-pas', 396, 'adsp', 5, None, 'cx', 'adsp_pil_mem', 391, 'lpass', 2, 8)
RP += rproc('remoteproc_cdsp', 0xb300000, 0x100000, 'qcom,sm6125-cdsp-pas', 265, 'cdsp', 5, None, 'cx', 'cdsp_mem', 261, 'cdsp', 5, 28)
rows += block('L.RPROC', 'sm6125.dtsi soc@0, insert after dispcc clock-controller@5f00000 (ends HEAD line 1441), before apps_smmu (line 1443). Compatibles depend on U.09.', RP,
              'RAW + DOC + INFERENCE (compatible strings and "cx" domain for ADSP/CDSP: basis U.09)',
              DTS + ':3008-3033,3781-3827,4115-4224; ' + S6 + ':2060-2091,2705-2735,2847-2876; ' + S5 + ':199,206,1441-1443')
BRD = ['&remoteproc_adsp {', '\tfirmware-name = "qcom/sm6125/<vendor>/<board>/adsp.mdt";', '\tstatus = "okay";', '};', '',
       '&remoteproc_cdsp {', '\tfirmware-name = "qcom/sm6125/<vendor>/<board>/cdsp.mdt";', '\tstatus = "okay";', '};', '',
       '&remoteproc_mpss {', '\tfirmware-name = "qcom/sm6125/<vendor>/<board>/modem.mdt";', '\tstatus = "okay";', '};']
rows += block('L.BOARD', 'GT6 board dts (path = DECIDE U.13)', BRD, 'INFERENCE (basis: U.12, U.13)', ACK + 'arch/arm64/boot/dts/qcom/sm6115p-lenovo-j606f.dts:133-143')
w('upstream_618.tsv', H, rows)

# ---------------- feeds_next_items.tsv ----------------
H = ['id', 'next step', 'item', L, 'evidence', 'command id']
rows = [
 ['F.01', 'step 9 audio', 'ADSP must run before audio: stock boots it through qcom,msm-adsp-loader (qcom,adsp-state 0) and APR over glink adsp "apr_audio_svc" (qcom,msm-audio-apr, subsys-name apr_adsp). In 6.18 the apr node goes under remoteproc_adsp glink-edge (sm6115 pattern: qcom,apr-v2, qcom,domain APR_DOMAIN_ADSP).', 'RAW + DOC', DTS + ':4162-4165,14208-14211,14365-14369; ' + S6 + ':2736-2745', 'C01 U01'],
 ['F.02', 'step 9 audio', 'PDR: audio_pd and sensor_pd on adsp (instance 74). 6.18 needs qcom_pd_mapper with a sm6125 entry (upstream_618.tsv U.14). WDSP (WCD9340 CPE) uses glink over SPI (remote-pid 10) and cpe_9340.mdt (no signature); not a PAS image.', 'RAW + RUNTIME + DOC', 'qmi_services.tsv Q.02; subsystems.tsv S.08', 'C01 R05 U01'],
 ['F.03', 'step 9 audio', 'fastrpc: adsp shared-cb (SIDs 0x43, 0x44), adsp_mem (8 MiB CMA) for adsprpc, remote heap VMIDs 0x16/0x25. dsp_a.img holds adsp/ (31 files) and cdsp/ (18 files) shared objects for fastrpc.', 'RAW', DTS + ':4032-4095; firmware_images.tsv (dsp_a row)', 'C01 F03'],
 ['F.04', 'step 10 WLAN', 'WLAN firmware wlanmdsp.mbn (WLAN.HL.3.0.2-00854) runs in the modem wlan_pd. WLAN needs the modem (remoteproc_mpss), rmtfs, pd_mapper and wlan_msa_mem 0x53300000/0x200000. icnss supplies: vdd-cx-mx pm6125_l8 640000 uV, vdd-1.8-xo l16, vdd-1.3-rfa l17, vdd-3.3-ch0 l23 3000000-3312000 uV. CE IRQs SPI 358-369.', 'RAW + RUNTIME', 'subsystems.tsv S.07; runtime_state.tsv RS.09; firmware_images.tsv I.05', 'C01 R05 F05'],
 ['F.05', 'step 10 WLAN', 'bdwlan.* (32 board files) and bdwlan.bin are in modem_a.img:image. Which board file the unit uses is UNKNOWN. Bluetooth firmware (crbtfw/apbtfw .tlv, nv .bin) is in bluetooth_a.img.', 'RAW + UNKNOWN', 'work_p08/out/F01_modem_list.out; work_p08/out/F04_bt_x.out', 'F01 F04'],
 ['F.06', 'step 12 modem', 'Modem (Fibocom build MPSS.AT.4.3.1-00417, OEM string FIBOCOM): PAS id 4, 126 MiB at 0x4b000000, CX proxy, 6 IRQs, auto_boot false (stock starts it from userspace at 11.86 s). Needs rmtfs (client 1, 2 MiB, VMID MSS_MSA), qrtr, pd_mapper, IPA (ipa_fws PAS 15, smp2p "ipa" entries), memshare (no upstream driver: effect UNKNOWN).', 'RAW + RUNTIME + DOC', 'subsystems.tsv S.01, S.06; rmtfs.tsv; qmi_services.tsv Q.05, Q.08', 'C01 R05 U02'],
 ['F.07', 'step 12 modem', 'IPA: qcom,ipa@5800000 reg ipa-base 0x5800000 0x34000, gsi-base 0x5804000 0x2c000, IRQ SPI 257 (ipa) and 259 (gsi), qcom,ipa-hw-ver 0x10, qcom,ee 0. The 6.18 IPA driver loads ipa_fws itself (memory-region ipa_fw_mem); the IPA version that 0x10 maps to is UNKNOWN in this step.', 'RAW + UNKNOWN', DTS + ':5026-5067,5091-5097', 'C01'],
 ['F.08', 'step 13 GPU zap', 'a610_zap: PAS id 13, image span 0x830 bytes (one PT_LOAD at 0x5000), signed with the QCT Root CA 1 test root. Stock has no memory-region and loads to dynamic memory (0xf4600000). Upstream gpu_mem 0x57115000/0x2000 is large enough. Use zap-shader { memory-region = <&gpu_mem>; firmware-name = ".../a610_zap.mdt"; }.', 'RAW + RUNTIME + CALC + INFERENCE (zap-shader node: basis sm6115p-lenovo-j606f.dts:72)', 'subsystems.tsv S.05; firmware_images.tsv I.06; work_p08/out/F09_span.out; ' + ACK + 'arch/arm64/boot/dts/qcom/sm6115p-lenovo-j606f.dts:72', 'C01 F05 F09 U01'],
 ['F.09', 'step 14 venus', 'venus: PAS id 9, region 0x52e00000/0x500000, image span 0x4ff020 (ARM ELF, VIDEO.VE.5.4-00041). Proxy: venus_gdsc, videocc venus_ctl_core, venus_ahb, venus_ctl_axi; bus 304000 KBps on mas 63. Stock loads it only at first use (21.02 s).', 'RAW + RUNTIME', 'subsystems.tsv S.04; runtime_state.tsv RS.08; firmware_images.tsv I.04', 'C01 V05 R05 F05'],
 ['F.10', 'thermal (step 7 F.05-F.07)', 'QMI TMD cooling (modem pa/modem/modem_current/modem_skin/cpuv_restriction_cold; adsp and cdsp cpuv_restriction_cold) and CDSP RM cooling have no 6.18 driver. The gpu-cx-mon / *-cx-mon maps to modem_proc, modem_pa and msm_cdsp_rm cannot be ported as written. Closes step 07 F.07 (was NOT RUN).', 'RAW + DOC (absence)', 'qmi_services.tsv Q.03, Q.04; upstream_618.tsv U.15', 'C01 U02'],
 ['F.11', 'step 5 interconnect', 'The PIL nodes have no msm-bus vectors; the PAS bus vote (scm_pas_enable_bw) uses qcom,mas-crypto = mas-crypto-c0. Upstream qcom_q6v5 supports an interconnects path (icc_set_bw in prepare); none is needed to match stock.', 'RAW + DOC', DTS + ':3016,3787,3811; ' + VM + ' pil_auth_and_reset+0x6c VA ffffff80085f71e4 (off 0x577424) bl scm_pas_enable_bw; ' + ACK + 'drivers/remoteproc/qcom_q6v5.c:45-53,349; ABS.out A11 exit 1', 'C01 V03 A11 U01'],
 ['F.12', 'step 2 rails', 'All three Q6 PIL nodes proxy-vote VDD_CX = pm6125_s3_level (RPM rwcx) at level 384 + 100 mA. In 6.18 this is rpmpd SM6125_VDDCX.', 'RAW + DOC', 'subsystems.tsv S.01-S.03; upstream_618.tsv U.10', 'C01 U01'],
]
w('feeds_next_items.tsv', H, rows)

# ---------------- method.tsv ----------------
H = ['command id', 'command', 'exit code', 'output path', 'note']
WK = 'work_p08/out/'
rows = [
 ['KEY', 'path roots', '-', '-', 're_drivers/..., captures/..., firmware/... are relative to /Volumes/stuff/projects/GT6_capture_20261209. work_p08/... is relative to <SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/. vendor_fs/firmware is relative to the scratchpad. Scripts: work_p08/bin (kv.py, kdis.py from work_p07; disf.py, mdt.py, export.sh, gen1.py, gen2.py, gen3.py new). All Python ran with python3 -I.'],
 ['KEY', 'labels', '-', '-', 'RAW = DT, config, vmlinux or firmware file opened by this agent. RUNTIME = capture under captures/ (provenance UNVERIFIED). DOC = ACK 6.18 tree git 58e1a36bc54cdd07a88ad6196c92340ba2797a9f, read only with limactl shell gt6-dev -- bash -lc "cd ~/kernel/trees/ack-6.18 && git show HEAD:<path>" (the work tree has local changes; only HEAD was read). CALC = arithmetic. INFERENCE gives its basis. UNKNOWN = no evidence.'],
 ['KEY', 'input hashes', '-', '-', 'vmlinux54.elf 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04; base_dtb0.dts d4c61006b64a2220406d4d3bbf0dcc422903f143c3fedac873633b9d186ce2d3; ov2.dts 522b373dd0fe8c4f195a091711aee910b6d49e035a9fc617943f5b873050dc9c; kallsyms b7940a4f...; config fa6dbf8e... (re_drivers/inputs/SHA256SUMS.tsv). 14_dmesg.txt b53a9e44e0a139bb86406a55c5e85ff12e78366759475d08c2eb5a8cfbac0ec7. Partition hashes in ' + WK + 'F00_part_sha.out. Upstream exports: ' + WK + 'U01_export.out (sha256 per file).'],
 ['KEY', 'vmlinux offsets', '-', WK + 'V00_offsets.out', 'File offsets from ELF program headers (kv.v2o). Pointer tables (rpm_clk_trinket -> trinket_clks, video_cc_trinket_clocks) read through .rela.dyn R_AARCH64_RELATIVE addends (kv.ptr).'],
 ['KEY', 'LINE rows', '-', '-', 'upstream_618.tsv LINE content: the two characters "\\t" mean one tab of indent; "(empty line)" means a blank line.'],
 ['C01', 'grep -n -E "pil|subsys|smp2p|glink|rmtfs|rmt_storage|qcom,mss|pas-id|sysmon|ssctl|ipa_fw|wlan_msa|modem|adsp|cdsp|qmi" base_dtb0.dts; awk/sed line ranges 420-480, 556-566, 750-770, 3000-3060, 3058-3095, 3775-3830, 3990-4445, 4800-4815, 4990-5125, 11805-11820, 14200-14215, 14362-14372, 14660-14800, 14880-15075, 8380-8422', '0', WK + 'C01_grep.out', 'Line ranges were read on screen; all file:line citations point into base_dtb0.dts.'],
 ['C02', 'grep -n -i -E "pil|subsys|smp2p|glink|rmtfs|sharedmem|mss|lpass|turing|venus|ipa_fws|kgsl-hyp|reserved|region|icnss|modem|adsp|cdsp|qmi|memshare|target" ov2.dts; grep -n -E "target(-path)? =" ov2.dts', '0', WK + 'C02_ov2grep.out; ' + WK + 'C02_ov2targets.out', 'Hits are camera (cam_clk-supply) and audio (lpass clk ids) only. ov2 changes no remoteproc, smp2p, glink, rmtfs or reserved-memory node.'],
 ['C03', 'grep "phandle = <X>;" base_dtb0.dts for each phandle + awk to the enclosing node', '0', WK + 'C03_phandles.out', '39 phandles resolved.'],
 ['C04', 'grep -n -E "PIL|SUBSYS|SSR|SMP2P|GLINK|SMEM|QRTR|SYSMON|SHAREDMEM|UIO|...|MAILBOX|APCS" kernel_54.config', '0', WK + 'C04_config.out', '-'],
 ['C05', 'grep each reserved-region phandle as a reference (not "phandle =") in base_dtb0.dts', '0 (per-phandle exit 1 where NONE)', WK + 'C05_region_refs.out', '0x3c8, 0x3c9, 0x3ca, 0x3cb, 0x3cc, 0x3cd: no reference.'],
 ['V01', 'python3 -I: kv.ptr(rpm_clk_trinket) -> clks table 0xffffff800a091570; entries 0x83, 0x85, 0x86', '0', WK + 'V01_rpmcc.out', 'rpm_clk_trinket file off 0x14ff4c8.'],
 ['V02', 'grep kallsyms for pil_/subsys/smp2p/glink/rmt_storage/sharedmem/qrtr/sysmon/ssctl/ssr/mdt/pas_', '0', WK + 'V02_syms.out', '-'],
 ['V03', 'python3 -I disf.py (capstone, kdis.py) on 18 functions', '0', WK + 'V03_dislist.out; ' + WK + 'V_<function>.dis', 'pil_tz_driver_probe, __qcom_scm_pas_*, pil_*_trusted, pil_auth_and_reset, pil_make_proxy_vote, msm_sharedmem_probe, qcom_smp2p_probe, glink_probe, qcom_glink_smem_register, pil_desc_init, pil_boot, subsys_register. First run FAILED (macOS awk has no strtonum; then a relative kdis.py path); the third run succeeded.'],
 ['V04', 'LC_ALL=C grep -a -b -o "<property>\\0" vmlinux54.elf', '0 (gpio-force-stop: no match)', WK + 'V04_strings.out', '-'],
 ['V05', 'python3 -I: kv.ptr(video_cc_trinket_clocks + 8*i), i = 0..11', '0', WK + 'V05_videocc.out', 'Index 0xb is past the table end (garbage value).'],
 ['R01', 'grep -n -i subsystem terms in hwscan/24_interrupts.txt', '0', WK + 'R01_irq.out', '-'],
 ['R02', 'grep -a -n -i in hwscan/25_platform_devices.txt (file has NUL bytes; first grep without -a matched 1 line only)', '0', WK + 'R02_pdev.out', '-'],
 ['R03', 'grep -n -i in hwscan/26_bound_drivers.txt', '0', WK + 'R03_drivers.out', '-'],
 ['R04', 'grep in captures/aucar_runtime/field_20261210_125956/dmesg.txt', '0', WK + 'R04_dmesg_125956.out', 'Build #60, not #54: not used for claims.'],
 ['R05', 'find captures -iname "*dmesg*"; banner/#build scan; grep -a -n -i subsystem terms in field_20261211_probe_05/14_dmesg.txt (#54)', '0', WK + 'R05_dmesg54.out', '8 captures carry the #54 banner; 14_dmesg.txt was used.'],
 ['R06', 'cat -n hwscan/28_remoteproc_subsys.txt', '0', WK + 'R06_subsys.out', '05_fw_versions.txt read with cat -n on screen.'],
 ['F00', 'shasum -a 256 partbackup {modem_a,dsp_a,bluetooth_a,modemst1,modemst2,fsg}.img', '0', WK + 'F00_part_sha.out', 'Equal to firmware/partbackup_20261210/MANIFEST.tsv.'],
 ['F01', '7z l -slt modem_a.img', '0', WK + 'F01_modem_list.out', '351 files, 297 folders.'],
 ['F02', '7z x modem_a.img "image/*" "verinfo/*" -x!image/modem_pr -o work_p08/ext/modem_a', '0', WK + 'F02_modem_x.out', '91 MiB extracted (modem_pr carrier configs not extracted).'],
 ['F03', '7z x dsp_a.img -o work_p08/ext/dsp_a', '0', WK + 'F03_dsp_x.out', '-'],
 ['F04', '7z x bluetooth_a.img -o work_p08/ext/bluetooth_a', '2', WK + 'F04_bt_x.out', 'FAILED partly: "Open Errors: 1"; 10 files were extracted.'],
 ['F05', 'python3 -I mdt.py on 21 mdt/mbn/elf files (ELF phdrs, MBN header, SHA-256/384 segment check, DER certs with openssl x509)', '0', WK + 'F05_mdt.out; ' + WK + 'F05/certs/*.der', 'Only headers, hash segments and certificates were parsed. No DSP code was disassembled. For dual-signed TZ apps (cmnlib*, haventkn, rtic) the second chain order was not resolved (not in scope).'],
 ['F06', 'stat -f %z + shasum -a 256 per firmware file', '0', WK + 'F06_filesha.out', '-'],
 ['F07', 'compare runtime ls sizes (05_fw_versions.txt) with extracted sizes', '0', WK + 'F07_rt_size_cmp.out', '77 MATCH, 0 DIFF.'],
 ['F08', 'xxd -p -l 16 and byte counts of modemst1/modemst2/fsg', '0', WK + 'F08_efs_hdr.out', '-'],
 ['F09', 'python3 -I span calculation from F05 phdrs', '0', WK + 'F09_span.out', '-'],
 ['F10', 'LC_ALL=C grep -a -b -o "QC_IMAGE_VERSION_STRING=|IMAGE_VARIANT_STRING=|OEM_IMAGE_VERSION_STRING=" on image blobs', '0', WK + 'F10_verstr.out', 'a610_zap and ipa_fws: no match.'],
 ['U00', 'limactl ... git rev-parse HEAD; git status --porcelain | head; ls bindings and dts', '0', WK + 'U00_tree.out', 'HEAD 58e1a36; work tree has local changes (sm6125.dtsi modified); only HEAD content was used.'],
 ['U01', 'bash export.sh: git show HEAD:<path> for 24 files', '0 (all)', WK + 'U01_export.out; work_p08/ack/', 'qcom_q6v5_pas.c, qcom_q6v5.c, qcom_sysmon.c, smp2p.c, rmtfs_mem.c, qcom_glink_smem.c, mdt_loader.c, qcom_pd_mapper.c, rpmpd.c, clk-smd-rpm.c, sm6125.dtsi, sm6115.dtsi, 4 board dts, 5 bindings, 3 headers, remoteproc Kconfig. The first loop FAILED (zsh parse error near done); export.sh replaced it.'],
 ['U02', 'git cat-file -e HEAD:<path> for qcom_pd_mapper.c, pdr_interface.c, qmi-cooling.c, memshare.c, ...; git ls-tree drivers/thermal/qcom drivers/soc/qcom', '0 / 128 (absent)', WK + 'U02_presence.out', 'qmi-cooling.c and memshare.c: exit 128 (absent).'],
 ['U03', 'git grep IPA compatibles/versions and ath10k sm6115/sm6125', '0', WK + 'U03_ipa_ath10k.out', 'First pattern (compatible in ipa_main.c) gave no lines; versions listed from data/.'],
 ['U04', 'git grep "^config (QCOM_RMTFS_MEM|QCOM_PD_MAPPER|...)$"', '0', WK + 'U04_kconfig.out', '-'],
 ['U05', 'git grep -B1 entry-name "wlan"|"ipa" in sdm845/sm6350/sc7180 dtsi', '0', WK + 'U05_smp2p_children.out', 'Only "ipa" entries found.'],
 ['U06', 'cc -E -P -x assembler-with-cpp -nostdinc work_p08/dtc/test.dts; dtc -I dts -O dtb', '0', WK + 'U06_dtc.out; work_p08/dtc/test.dts', 'First dtc run FAILED (stub error: properties after subnodes in the stub root); fixed stub, second run exit 0.'],
 ['A01', 'grep -n -E "qcom,signal-aop|qcom,aop|qcom,qmp" base_dtb0.dts ov2.dts', '0', WK + 'ABS.out', 'Matched only qcom,qmp-phy-* (USB PHY). Replaced by A01b.'],
 ['A01b', 'grep -n -E "signal-aop" base_dtb0.dts ov2.dts', '1', WK + 'ABS.out', 'Absent.'],
 ['A02', 'grep -n -E "gpio-force-stop|gpio-shutdown-ack|qcom,gpio-err" base_dtb0.dts ov2.dts', '1', WK + 'ABS.out', 'Absent.'],
 ['A03', 'grep -n -E "smp2p|rmtfs|remoteproc@|-pas\\"|glink-edge \\{" sm6125.dtsi (HEAD export)', '0', WK + 'ABS.out', 'One hit: line 188 (rpm glink-edge). No smp2p, rmtfs, remoteproc@ or -pas.'],
 ['A04', 'grep -n -i sm6125 qcom_q6v5_pas.c, qcom,sm6115-pas.yaml, qcom,pas-common.yaml', '1', WK + 'ABS.out', 'Absent.'],
 ['A05', 'grep kallsyms pil_mss|q6v5_ | head', '0 (exit of head)', WK + 'ABS.out', 'Exit code not valid (pipe). Replaced by A05c.'],
 ['A05c', 'grep -c -E " (pil_mss_[a-z_]+|q6v5_[a-z_]+|pil_q6v5[a-z_]*)$" kallsyms_54.map', '1 (count 0)', WK + 'ABS.out', 'Absent.'],
 ['A06', 'grep memory-region in base_dtb0.dts:11808-11813 (kgsl-hyp)', '1', WK + 'ABS.out', 'Absent.'],
 ['A07', 'grep -r -a -l "Shared mem alloc client|rmtfs.*0x...|uio0/maps" captures/', '0', WK + 'ABS.out', 'Hits were 3 recovery .img files (kernel strings), not runtime values. Replaced by A07b.'],
 ['A07b', 'grep -r -a -l --include=*.txt *.log *.out "Shared mem alloc client|uio0/maps|/sys/class/uio/uio0" captures/', '1', WK + 'ABS.out', 'No rmtfs physical address in text captures.'],
 ['A08', 'grep -n -E "4ab00000|camera_mem" base_dtb0.dts', '1', WK + 'ABS.out', 'Absent.'],
 ['A09', 'grep -n -i sm6125 qcom_pd_mapper.c', '1', WK + 'ABS.out', 'Absent.'],
 ['A10', 'grep -n -E "qcom,rmtfs-mem|qcom,vmid|use-guard-pages" base_dtb0.dts', '1', WK + 'ABS.out', 'Absent.'],
 ['A11', 'grep interconnect|qcom,msm-bus in base_dtb0.dts:3008-3033,3781-3827', '1', WK + 'ABS.out', 'Absent.'],
 ['A12', 'grep sm6125 in qcom,smp2p.yaml and qcom,rmtfs-mem.yaml', '1', WK + 'ABS.out', 'Absent (generic bindings, no SoC list needed).'],
 ['A13', 'grep firmware-name|remoteproc|smp2p in 3 sm6125 board dts', '1', WK + 'ABS.out', 'Absent.'],
 ['NOTE', 'not run', '-', '-', 'No device access, no network, no VM writes. Not run: runtime rmtfs address read, IPA version mapping of qcom,ipa-hw-ver 0x10, content decode of modemst1/modemst2/fsg, hashes of runtime /vendor/firmware_mnt files.'],
]
w('method.tsv', H, rows)
print('ok')
