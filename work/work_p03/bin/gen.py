import os
OUT = '/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/platform/02_display_rails'
VM = 'inputs/vmlinux54.elf (sha256 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04)'
DAL = 'scratchpad/re/gpio124/pe_021f06c.efi (DALSys.dll, sha256 93d45583a9386a9c963d1c70022cf5293f08a899a31c76b0aa9b0cfe4343f1e4, PE base 0, file offset = RVA)'
DXE = 'firmware/xbl_displaydxe/DisplayDxe.efi (sha256 450d9e03009da0d16821f616e20e3a72b94d1af50b16aba1da7b01ac4f85a8d2, = pe_03125b4.efi)'
HW = 'captures/aucar_runtime/field_20261213_hwscan/hwscan/'
DM = 'captures/aucar_runtime/field_20261211_probe_05/14_dmesg.txt (sha256 b53a9e44e0a139bb86406a55c5e85ff12e78366759475d08c2eb5a8cfbac0ec7)'
LD = 'captures/aucar_runtime/field_20261212_display/11_lt8911_dmesg_full.txt (sha256 1fba674e8137760860e4187abe42754d720930c2ca972b118b134f57710aa0bd)'

def w(name, header, rows):
    with open(os.path.join(OUT, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            assert len(r) == len(header), (name, r)
            for c in r:
                assert '\t' not in c and '\n' not in c, (name, c)
            f.write('\t'.join(r) + '\n')

# ---------------- supplies_dt.tsv ----------------
H = ['consumer node', 'supply name', 'provider (label -> PMIC rail, RPM type/id)', 'min', 'max', 'enable load uA', 'disable load uA', 'sleeps (ms)', 'enable order', 'runtime state', 'claim', 'label', 'evidence', 'command id']
S = [
 ['dsi_td4330_truly_video (panel, active display dsi_td4330_truly_vid_display)', 'qcom,panel-supply-entries', '&dsi_panel_pwr_supply (3 entries)', '-', '-', '-', '-', '-', 'entry reg 0, 1, 2', '-', 'The active panel takes its supply list from dsi_panel_pwr_supply. The display list selects dsi_td4330_truly_vid_display.', 'RAW + RUNTIME', 'inputs/ov2.dts:252, 4939-4972, 5015-5021; ' + HW + '30_sysinfo_misc.txt:27 (msm_drm.dsi_display0=dsi_td4330_truly_vid_display)', 'D01 D03 D09'],
 ['sde_dsi (soc:qcom,dsi-display) for the panel', 'vddio (panel-supply-entry@0)', 'vddio-supply = <&L12A> -> pm6125_l12, RPM ldoa id 0x0c', '1800000 uV', '1800000 uV', '62000', '80', 'post-on 20', '1', 'pm6125_l12 enabled, 1800000 uV, users=1', 'Panel entry 0 is vddio. The supply is PM6125 L12 (RPM SMD ldoa 12) at 1.8 V. The driver gets it on the sde_dsi device.', 'RAW + RUNTIME', 'inputs/ov2.dts:4944-4952, 5134; inputs/base_dtb0.dts:3436-3455; ' + HW + '08_regulators.txt:32', 'D03 D06 D09'],
 ['sde_dsi for the panel', 'lab (panel-supply-entry@1)', 'none in DT -> dummy regulator', '4600000 uV', '6000000 uV', '100000', '100', 'none', '2', 'regulator-dummy users=0', 'No lab-supply property exists. The kernel uses the dummy regulator.', 'RAW + RUNTIME', 'inputs/ov2.dts:4954-4961; A01 rc=1; ' + DM + ':734; ' + HW + '08_regulators.txt:3', 'D03 A01 D10 D09'],
 ['sde_dsi for the panel', 'ibb (panel-supply-entry@2)', 'none in DT -> dummy regulator', '4600000 uV', '6000000 uV', '100000', '100', 'post-on 20', '3', 'regulator-dummy users=0', 'No ibb-supply property exists. The kernel uses the dummy regulator. The 20 ms post-on sleep still runs.', 'RAW + RUNTIME', 'inputs/ov2.dts:4963-4971; A01 rc=1; ' + DM + ':735', 'D03 A01 D10'],
 ['mdss_dsi0 (qcom,mdss_dsi_ctrl0@5e94000, dsi-ctrl-hw-v2.3)', 'vdda-1p2 (ctrl-supply-entry@0)', 'vdda-1p2-supply = <0xdd> -> L18A pm6125_l18, RPM ldoa id 0x12', '1232000 uV', '1232000 uV', '21800', '0', 'none', '1 (only ctrl entry)', 'pm6125_l18 enabled, 1232000 uV, users=2', 'The DSI controller takes PM6125 L18 at 1.232 V and 21.8 mA.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:13470, 13479-13485, 3563-3581; ' + HW + '08_regulators.txt:39', 'D05 D06 D41 D09'],
 ['mdss_dsi0', 'refgen (core-supply-entry@0)', 'no refgen-supply property -> dummy', '0', '0', '0', '0', 'none', '1 (only core entry)', '-', 'The refgen entry has no provider. The kernel uses the dummy regulator.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:13493-13499; A02 rc=1; ' + DM + ':388', 'D41 A02 D10'],
 ['mdss_dsi_phy0 (qcom,mdss_dsi_phy0@5e94400, dsi-phy-v2.0)', 'vdda-0p9 (phy-supply-entry@0)', 'vdda-0p9-supply = <0x17> -> pm6125_s5_level (VDD_MX_LEVEL), RPM rwmx id 0, voltage-level mode', 'level 256 (0x100)', 'level 416 (0x1a0)', '0', '0', 'off-min level 16 (0x10)', '1 (only phy entry)', 'pm6125_s5_level enabled, 256, users=1', 'The DSI PHY votes the MX rail level. Level 256 is RPM NOM (INFERENCE: qcom rpm-smd level numbering).', 'RAW + RUNTIME; level name INFERENCE', 'inputs/base_dtb0.dts:13510, 13521-13528, 3113-3136; ' + HW + '08_regulators.txt:16', 'D05 D06 D41 D09'],
 ['mdss_dsi_phy0 (driver lookup)', 'gdsc', 'no gdsc-supply on the PHY node -> dummy', '-', '-', '-', '-', '-', '-', '-', 'The PHY driver asks for gdsc. It gets the dummy regulator.', 'RUNTIME', DM + ':386', 'D10'],
 ['mdss_dsi0_pll (qcom,mdss_dsi_pll@5e94400)', 'gdsc (platform-supply-entry@0)', 'gdsc-supply = <0xd6> -> mdss_core_gdsc', '0', '0', '0', '0', 'none', '1', 'mdss_core_gdsc enabled, users=2', 'The DSI PLL votes the MDSS core GDSC.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:13196, 13205-13211, 8512-8521; ' + HW + '08_regulators.txt:6', 'D05 D41 D09'],
 ['mdss_mdp (qcom,mdss_mdp@5e00000, qcom,sde-kms)', 'sde-vdd (platform-supply-entry@0)', 'sde-vdd-supply = <0xd6> -> mdss_core_gdsc', '0', '0', '0', '0', 'none', '1', 'mdss_core_gdsc enabled, users=2', 'The MDP votes the MDSS core GDSC.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:13254, 13374-13384; ' + HW + '08_regulators.txt:6', 'D05 D42 D09'],
 ['mdss_rotator (qcom,mdss_rotator@5e00000)', 'rot-vdd', 'rot-vdd-supply = <0xd6> -> mdss_core_gdsc', '-', '-', '-', '-', '-', '-', '-', 'The rotator votes the MDSS core GDSC.', 'RAW', 'inputs/base_dtb0.dts:13422-13423', 'D42'],
 ['mdss_core_gdsc (qcom,gdsc@5f03000)', '(provider)', 'GDSC register 0x5f03000; qcom,support-hw-trigger; proxy-supply = self; qcom,proxy-consumer-enable', '-', '-', '-', '-', '-', '-', 'enabled, users=2', 'The MDSS GDSC is the only display node with a proxy vote. The proxy vote ends at regulator_proxy_consumer_remove_all.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:8512-8521; D08 (only proxy hit 8519); ' + DM + ':814', 'D05 D08 D10'],
 ['other consumers of L18A (0xdd)', 'qcom,mipi-csi-vdd-supply / qcom,vddp-ref-clk-supply', 'L18A pm6125_l18', 'UFS: 1200000 uV', 'UFS: 1232000 uV', 'UFS max 100', '-', '-', '-', 'users=2', 'L18 is shared with CSID 0-3 and the UFS reference clock pad supply.', 'RAW', 'inputs/base_dtb0.dts:8755, 8776, 8797, 8818; inputs/ov2.dts:5707-5710', 'D39'],
 ['other consumers of pm6125_s5_level (0x17)', 'vdd_mx-supply / regulator-cdev-supply', 'pm6125_s5_level', '-', '-', '-', '-', '-', '-', '-', 'The MX level is shared with the GPU clock controller and the MX cooling device.', 'RAW', 'inputs/base_dtb0.dts:600, 3161', 'D04 D06 D39'],
 ['other consumers of L12A', 'cam_vio-supply', 'L12A pm6125_l12', '-', '-', '-', '-', '-', '-', '-', 'L12 is shared with camera@1 and camera@2 as cam_vio.', 'RAW', 'inputs/ov2.dts:5226, 5262', 'D02'],
]
w('supplies_dt.tsv', H, S)

# ---------------- rpm_regulators.tsv ----------------
H = ['regulator-name', 'DT label', 'resource-name', 'resource-id', 'regulator-type / hw-type', 'qcom,set', 'min', 'max', 'init', 'hpm-min-load uA', 'always-on / boot-on / proxy', 'runtime (08_regulators.txt)', 'switched or always-on', 'claim', 'label', 'evidence', 'command id']
R = [
 ['pm6125_l12', 'L12A / pm6125_l12 (phandle 0x217)', 'ldoa', '0x0c (12)', '0 / pmic5-ldo', '3', '1800000 uV', '1996000 uV', '1800000 uV', '10000', 'none / none / none', 'enabled 1800000 uV users=1 (line 32)', 'switched by kernel (consumer: panel vddio via sde_dsi; camera cam_vio)', 'L12 has no always-on flag. The kernel enables it for the panel vddio entry. INFERENCE: the cont-splash vote at 0xffffff8008790ca0 gives users=1.', 'RAW + RUNTIME + INFERENCE', 'inputs/base_dtb0.dts:3436-3455; A03 rc=1; ' + VM + ' dsi_display_cont_splash_config call dsi_pwr_enable_regulator(panel+0x480) at 0xffffff8008790c94-0xffffff8008790ca0', 'D06 A03 D09 D30 D31'],
 ['pm6125_l18', 'L18A / pm6125_l18 (phandle 0xdd)', 'ldoa', '0x12 (18)', '0 / pmic5-ldo', '3', '1200000 uV', '1264000 uV', '1200000 uV', '10000', 'none / none / none', 'enabled 1232000 uV users=2 (line 39)', 'switched by kernel; shared with UFS ref-clk and CSID, so on whenever UFS is on (INFERENCE)', 'The runtime voltage 1232000 uV equals the DSI vdda-1p2 request. The init value is 1200000 uV.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:3563-3581, 13482-13483; inputs/ov2.dts:5707-5710; ' + HW + '08_regulators.txt:39', 'D06 D41 D09 D39'],
 ['pm6125_s5_level', 'S5A_LEVEL / VDD_MX_LEVEL (phandle 0x17)', 'rwmx', '0x00', '1 (SMPS), qcom,use-voltage-level', '3 (active+sleep)', 'level 16', 'level 512', '-', '100000', 'none / none / none', 'enabled level 256 users=1 (line 16)', 'MX system rail; kernel votes a level only. INFERENCE: RPM keeps MX powered for the SoC.', 'The DSI PHY vote (min 256) matches the runtime level 256.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:3113-3136, 13524; ' + HW + '08_regulators.txt:16', 'D06 D09'],
 ['pm6125_s5_floor_level', 'S5A_FLOOR_LEVEL (phandle 0x20e)', 'rwmx', '0x00', '1, qcom,use-voltage-floor-level, qcom,always-send-voltage', '3', 'level 16', 'level 512', '-', '100000', 'none / none / none', 'disabled level 16 users=0 (line 17)', 'not used by display', 'No display node references 0x20e.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:3138-3147; ' + HW + '08_regulators.txt:17', 'D06 D09'],
 ['pm6125_s5_level_ao', 'S5A_LEVEL_AO (phandle 0x20f)', 'rwmx', '0x00', '1, qcom,use-voltage-level', '1 (active only)', 'level 16', 'level 512', '-', '100000', 'none / none / none', 'disabled level 16 users=0 (line 18)', 'not used by display', 'No display node references 0x20f.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:3149-3157; ' + HW + '08_regulators.txt:18', 'D06 D09'],
 ['pm6125_s5', '(no label)', 'rwmx', '0x00', '1', '3', '-', '-', '-', '100000', 'none', 'not registered', 'status disabled', 'The plain S5 voltage regulator node is disabled. Only level regulators exist for MX.', 'RAW', 'inputs/base_dtb0.dts:3121-3126', 'D06'],
 ['(XBL only) smpa5', '-', 'smpa', '5', 'SMPS (XBL ssmd key)', '-', '856000 uV (XBL request)', '-', '-', '-', '-', '-', 'XBL requests smpa 5 by uV. The kernel requests rwmx 0 by level. INFERENCE: both reach the same physical S5 (node name rpm-regulator-smpa5, label VDD_MX).', 'Different RPM resource and unit than the kernel.', 'RAW + INFERENCE', DAL + ' +0x394c8 -> +0x151e0 "smpa" id 5; inputs/base_dtb0.dts:3113-3117', 'X03 X16 D06'],
 ['all rpm-smd regulators', '-', '-', '-', '-', '-', '-', '-', '-', '-', 'no regulator-always-on, no regulator-boot-on in base or overlay', '-', '-', 'No RPM SMD regulator node has always-on or boot-on. The only proxy consumer flag in the DT is on mdss_core_gdsc.', 'RAW (absence)', 'A03: grep regulator-always-on|regulator-boot-on over inputs/base_dtb0.dts inputs/ov2.dts rc=1; D08: proxy-consumer grep, 1 hit base_dtb0.dts:8519', 'A03 D08'],
 ['rpm-smd regulator driver mode decode', '-', 'lsmd', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', 'rpm_vreg_ldo_get_mode returns NORMAL (2) for lsmd 1 or 7 and IDLE (4) for other values. rpm_vreg_ldo_set_load selects IDLE when load < hpm-min-load.', 'RAW', VM + ' rpm_vreg_ldo_get_mode 0xffffff800862ffc8-0xffffff800862fff8; rpm_vreg_ldo_set_load 0xffffff8008630020-0xffffff8008630088', 'D27'],
]
w('rpm_regulators.tsv', H, R)

# ---------------- xbl_disp_prim.tsv ----------------
H = ['item', 'decoded value', 'claim', 'label', 'evidence', 'command id']
X = [
 ['module that holds the PAM data', 'DALSys.dll (pe_021f06c.efi), DALSYS config', 'The PMIC NPA client and PAM tables are in the DALSys module, not in PmicDxe. PmicDxe holds only zero KVP templates.', 'RAW', DAL + ' string +0x3a234 DALSys.dll; scratchpad/re/gpio124/pe_03fe704.efi (sha256 04fb4498c38855d735687d846d997a453097912187a990a0f5edf692113cd051) +0x1ade0, +0x1ae00 templates with value 0', 'X01 X04 X12'],
 ['client resource /pmic/client/disp_prim', 'entry +0x20070: name ptr 0x937e, u32 2 (rails), u32 3 (modes), rail table ptr 0x135d8', 'The disp_prim client has 2 rails and 3 modes.', 'RAW', DAL + ' +0x20070-0x20087', 'X03 X13 X16'],
 ['node /node/pmic/client/disp_prim', 'entry +0x20088: deps ptr 0x1fee0, count 4: ldo18/vec (0x400), ldo18/vec (0x1400), smps5/vec (0x400), smps5/vec (0x1400)', 'The node depends on PMIC A ldo18 and smps5 vector resources.', 'RAW', DAL + ' +0x20088-0x200af, +0x1fee0-0x1ff37', 'X03 X16'],
 ['rail 0 of disp_prim', 'rail table +0x135d8: KVP ptr 0x14ec8, type 0 (LDO, key lsmd)', 'Rail 0 is /pmic/device/ldo/A/ldo18.', 'RAW (order); INFERENCE (rail-to-dep match by type and order)', DAL + ' +0x135d8-0x135e7; +0x1fee0', 'X03 X16'],
 ['rail 1 of disp_prim', 'rail table +0x135e8: KVP ptr 0x14f34, type 1 (SMPS, key ssmd)', 'Rail 1 is /pmic/device/smps/A/smps5.', 'RAW (order); INFERENCE (rail-to-dep match)', DAL + ' +0x135e8-0x135f7', 'X03 X16'],
 ['ldo18 mode 0', 'swen=0, lsmd=4, uv=1232000', 'Mode 0 is OFF at 1.232 V.', 'RAW', DAL + ' +0x14ec8-0x14eeb', 'X04 X16'],
 ['ldo18 mode 1', 'swen=1, lsmd=4, uv=1232000', 'Mode 1 is ON, LDO mode 4, 1.232 V.', 'RAW', DAL + ' +0x14eec-0x14f0f', 'X04 X16'],
 ['ldo18 mode 2', 'swen=1, lsmd=7, uv=1232000', 'Mode 2 is ON, LDO mode 7, 1.232 V.', 'RAW', DAL + ' +0x14f10-0x14f33', 'X04 X16'],
 ['smps5 mode 0', 'swen=0, ssmd=4, uv=856000', 'Mode 0 is OFF at 0.856 V.', 'RAW', DAL + ' +0x14f34-0x14f57', 'X04 X16'],
 ['smps5 mode 1', 'swen=1, ssmd=4, uv=856000', 'Mode 1 is ON, SMPS mode 4, 0.856 V.', 'RAW', DAL + ' +0x14f58-0x14f7b', 'X04 X16'],
 ['smps5 mode 2', 'swen=1, ssmd=7, uv=856000', 'Mode 2 is ON, SMPS mode 7, 0.856 V.', 'RAW', DAL + ' +0x14f7c-0x14f9f', 'X04 X16'],
 ['RPM resource of ldo18', '/pmic/device/ldo/A/ldo18/vec -> "ldoa" id 0x12', 'XBL ldo18 is RPM ldoa 18. The kernel L18A uses the same resource (ldoa, 0x12).', 'RAW', DAL + ' +0x394b8 -> +0x151d7; inputs/base_dtb0.dts:3565-3566', 'X03 X04 X16 D06'],
 ['RPM resource of smps5', '/pmic/device/smps/A/smps5/vec -> "smpa" id 5', 'XBL smps5 is RPM smpa 5. The kernel addresses MX as rwmx 0 by level.', 'RAW', DAL + ' +0x394c8 -> +0x151e0; inputs/base_dtb0.dts:3113-3117', 'X03 X16 D06'],
 ['mode value meaning', 'lsmd 4 = IDLE/LPM, lsmd 7 = NORMAL/HPM', 'The kernel RPM driver treats lsmd 7 as NORMAL and lsmd 4 as IDLE. The SMPS ssmd 4/7 meaning is taken as the same (INFERENCE, no SMPS decode).', 'RAW (LDO) + INFERENCE (SMPS)', VM + ' rpm_vreg_ldo_get_mode 0xffffff800862ffc8', 'D27'],
 ['DisplayDxe request', 'NPA client create at 0x1a484 (bl 0x19700); scalar request value 1 at 0x1a520-0x1a528 (bl 0x17d2c); then stall 10 ms at 0x1a52c-0x1a530', 'DisplayDxe requests value 1 on disp_prim and waits 10 ms.', 'RAW', DXE + ' 0x1a484, 0x1a520-0x1a530', 'X07'],
 ['selected mode', 'request 1 -> mode index 1: ldoa18 ON, lsmd 4, 1232000 uV; smpa5 ON, ssmd 4, 856000 uV', 'INFERENCE: the request value is the PAM mode index (3 modes, request values 0 and 1 in DisplayDxe).', 'INFERENCE', 'X07 + X16 rows above', 'X07 X16'],
 ['power-down request', 'table +0x18 handler 0x1a5dc: TLMM reset gpio cfg pull-down, TLMM 21 cfg, NPA complete request (bl 0x17da8)', 'The power-down path releases the disp_prim request. It runs only when MDPExitBoot powers down (default: no).', 'RAW', DXE + ' 0x1a5dc-0x1a6d4; firmware/xbl_displaydxe/gpio_power_sequence.tsv:47 (G.45)', 'X10 X15'],
 ['disp_ext_dp client', 'rail table +0x135b8: ldo (0x14df0) and smps (0x14e5c) with the same values as disp_prim', 'disp_ext_dp uses the same ldo18 / smps5 values.', 'RAW', DAL + ' +0x135b8-0x135d7, +0x20030-0x20068', 'X03 X16'],
 ['LCDB enable gate', 'FUN 0x1a99c: field = [arg1 + 0x48 + 4*display]; runs LCDB +/-5.5 V only when state == 1 and field == 1 (0x1aa68-0x1aa7c)', 'The LCDB step needs field +0x48 = 1 in the power struct.', 'RAW', DXE + ' 0x1a99c-0x1aab8', 'X06'],
 ['power struct of the gate', 'arg1 = 0xd5998 (0xd5920 + 0x78), passed at 0x19a10, 0x19a70, 0x19f94', 'The gate reads 0xd59e0 for display 0.', 'RAW', DXE + ' 0x19884-0x19888, 0x19a10, 0x19f8c-0x19fa0', 'X05 X08'],
 ['power struct init', '0x19864-0x1986c: 0x10d04(0xd5998, 0x78) = gBS->SetMem(buf, size, 0)', 'DisplayDxe fills the struct with zero one time.', 'RAW', DXE + ' 0x19864-0x1986c, 0x10d04-0x10d14 (gBS+0x168)', 'X11'],
 ['writes to 0xd59e0', 'none found', 'No adrp/add, ldr/str or base+0xc0 store reaches 0xd59e0 in DisplayDxe .text.', 'RAW (absence, search scope: DisplayDxe .text 0x1000-0x56000)', 'A06 (xref d59e0, rc 0, 0 hits); A07 (str [x2N,#0xc?] in FUN_1980c, rc 1); X08 (str #0x48 list, 0 hits on the struct)', 'A06 A07 X08'],
 ['LCDB result for Panel_truly_td4330_fhd_vid.xml branch', 'LCDB not enabled', 'INFERENCE: the field stays 0, so the LCDB branch does not run. The XML has no power key. Runtime SPMI shows only PM6125 SID 0 and SID 1.', 'INFERENCE', 'A06 A07 X14 (XML key grep); ' + HW + '07_spmi_pmic.txt:8-9 (sha256 cd2db8bcfba28f22b165450fe93b0a376878b5e0b49a9995af9ae61fee97839b)', 'A06 A07 X14 D23'],
 ['compare: L18 voltage', 'XBL ldoa18 1232000 uV; kernel DSI vdda-1p2 1232000 uV; runtime 1232000 uV', 'Same voltage in XBL, kernel DT and runtime.', 'RAW + RUNTIME', DAL + ' +0x14eec; inputs/base_dtb0.dts:13482-13483; ' + HW + '08_regulators.txt:39', 'X16 D41 D09'],
 ['compare: L18 mode', 'XBL lsmd 4 (IDLE); kernel load 21800 uA >= hpm-min-load 10000 uA -> NORMAL', 'The kernel asks a higher LDO mode than XBL.', 'RAW + INFERENCE (kernel path through set_load)', 'inputs/base_dtb0.dts:3569, 13484; ' + VM + ' 0xffffff8008630064-0xffffff8008630088', 'D27 D41'],
 ['compare: MX / S5', 'XBL smpa5 856000 uV ON; kernel rwmx level >= 256 (NOM)', 'Different RPM resource and unit. Equivalence of 856 mV and level 256 is UNKNOWN.', 'RAW + UNKNOWN', DAL + ' +0x14f58; inputs/base_dtb0.dts:13524', 'X16 D41'],
 ['compare: L12 (panel vddio)', 'XBL disp_prim has no L12; kernel enables L12 1.8 V', 'XBL does not request L12 through disp_prim. Who turns L12 on before the kernel is UNKNOWN.', 'RAW + UNKNOWN', DAL + ' +0x1fee0 deps (ldo18, smps5 only)', 'X16'],
]
w('xbl_disp_prim.tsv', H, X)

# ---------------- gpio_actions.tsv ----------------
H = ['gpio', 'stock kernel action / timing / address', 'XBL action / address', 'runtime level', 'decision for 6.18', 'label', 'evidence', 'command id']
G = [
 ['TLMM 84 (qcom,platform-LDO17285v-en-gpio_evk)',
  'Parse: of_get_named_gpio -> panel+0x4fc (0xffffff800879d3f4-0xffffff800879d410). Request label LDO285_gpio_evk (0xffffff800879e2b8-0xffffff800879e2cc). dsi_panel_power_on: gpiod_direction_output_raw(84, 1) at 0xffffff80087a0010-0xffffff80087a0024, after vddio (20 ms) + lab + ibb (20 ms) and pinctrl panel_active, before the reset sequence, no delay. Power-off (0xffffff80087a1580): not driven (only panel+0x4f8 is set 0). The non-evk property is absent: rc=-2.',
  'Power-up: ConfigGpio out, pull-up, 8 mA (0x1a54c), GpioOut HIGH (0x1a560), 10 ms after the disp_prim request.',
  'UNKNOWN level. Capture shows out, function 0, 8 mA, pull-up; requested by 400000.pinctrl:84. The number after out is the mux function, not the level.',
  'Drive HIGH from boot and keep HIGH. Use a regulator-fixed with gpio enable (enable-active-high, regulator-boot-on) or a gpio-hog output-high. INFERENCE: the name says it enables an external LDO.',
  'RAW (kernel, XBL) + RUNTIME + INFERENCE (decision)',
  'inputs/ov2.dts:261; A05 rc=1; ' + VM + ' (addresses in column 2, of_utils+0x68 = of_get_named_gpio via RELA at 0xffffff80095a97b0); ' + DM + ':399; firmware/xbl_displaydxe/gpio_power_sequence.tsv:7-8; ' + HW + '23_gpio_pinctrl.txt:88, 249; format decode ' + VM + ' msm_gpio_dbg_show 0xffffff800852caec-0xffffff800852cb38',
  'D17 D18 D19 D20 D21 D36 A05 D10 X15 D12 D14'],
 ['TLMM 90 (qcom,platform-reset-gpio)',
  'Parse panel+0x4ec (0xffffff800879d440-0xffffff800879d458). Request label reset_gpio. Power-on: pinctrl panel_active (gpio90 func gpio, 8 mA, bias-disable) at 0xffffff80087a00d0; direction_output(seq[0]=1) at 0xffffff80087a009c-0xffffff80087a00b4; loop set_raw_value + usleep_range(ms*1000, ms*1000+100) at 0xffffff80087a0148-0xffffff80087a0184: 1, 200 ms, 0, 200 ms, 1, 50 ms. Power-off: set 0 at 0xffffff80087a15ec-0xffffff80087a1600, then pinctrl panel_suspend (2 mA, pull-down).',
  'Detect: HIGH, 1000 us, LOW, 10 us, HIGH, 10 ms (G.14-G.17). SetMode XML reset: HIGH, 10 ms, LOW, 10 us, HIGH, 10 ms (G.30). LT8911 path: LOW (0x829c), then 97 LOW/HIGH, 50 ms, HIGH (0x8364), 50 ms (G.37-G.42).',
  'UNKNOWN level. Capture shows out, function 0, 8 mA, pull-up. This is the XBL configuration, not the kernel panel_active bias-disable.',
  'Use as the LT8911EXB reset line (active low, normal state HIGH). Do not pulse it at probe while the splash is live. INFERENCE: XBL pulses it just before init_lt8911exb.',
  'RAW + RUNTIME + INFERENCE (decision, bridge reset role)',
  'inputs/ov2.dts:249, 259; inputs/base_dtb0.dts:7617-7645; ' + VM + ' (column 2); ' + DM + ':400; firmware/xbl_displaydxe/gpio_power_sequence.tsv:16-19, 32, 39-44; firmware/xbl_displaydxe/compare_with_kernel.tsv:22; ' + HW + '23_gpio_pinctrl.txt:94, 255',
  'D01 D24 D17 D18 D19 D20 D21 D10 X15 D12'],
 ['TLMM 95',
  'No action. No DT property references it. Not requested at runtime.',
  'Chip select (ScreenChip 0): ConfigGpio out, pull-up, 8 mA (0x83f8), GpioOut HIGH (0x8424), after the 3000 ms delay and before the LT8911 I2C probe.',
  'UNKNOWN level. Capture shows out, function 0, 8 mA, pull-up (= XBL configuration); GPIO UNCLAIMED.',
  'Leave alone: do not reference it and do not reconfigure it. Function UNKNOWN. A gpio-hog output-high is an option only after a hardware check.',
  'RAW + RUNTIME + UNKNOWN (function)',
  'D32 (grep for 0x5f gpio refs, rc=1); firmware/xbl_displaydxe/gpio_power_sequence.tsv:26-27; ' + HW + '23_gpio_pinctrl.txt:99, 260',
  'D32 X15 D12'],
 ['TLMM 97 (qcom,platform-bklight-en-gpio)',
  'Parse panel+0x4b8 (0xffffff800879d8e4-0xffffff800879d8f4). Request label bklt_en_gpio. Power-on: direction_output 1 at 0xffffff80087a018c-0xffffff80087a01a0, after the reset sequence. Power-off: set 0 at 0xffffff80087a15bc-0xffffff80087a15d0. Error path: set 0 at 0xffffff80087a0254-0xffffff80087a0268.',
  'Power-up: out, pull-up, 8 mA, HIGH (0x1a574, 0x1a590). LT8911 path: LOW (0x82fc), HIGH (0x8330), 50 ms.',
  'UNKNOWN level. Capture shows out, function 0, 8 mA, pull-up; requested by 400000.pinctrl:97.',
  'Use as backlight enable (active high), for example enable-gpios of a pwm-backlight node. Detail goes to step 3.',
  'RAW + RUNTIME + INFERENCE (decision)',
  'inputs/ov2.dts:260; ' + VM + ' (column 2); firmware/xbl_displaydxe/gpio_power_sequence.tsv:9-10, 41-43; ' + HW + '23_gpio_pinctrl.txt:101, 262',
  'D17 D18 D19 D20 D21 X15 D12'],
 ['PM6125 GPIO2 (qcom,dp-power-pmic-gpio = <&pm6125_gpios 2 1>, Linux gpio 1272)',
  'dsi_display_dev_probe: of_get_named_gpio at 0xffffff8008791928-0xffffff8008791940, gpio_request "dppower" at 0xffffff80087923d0-0xffffff80087923dc, gpiod_direction_output_raw(1) at 0xffffff80087923fc-0xffffff8008792408. The raw call ignores the active-low flag. Pinctrl "default" = dp_power_default (gpio2 normal, output-low) applies before probe (INFERENCE: driver core default state).',
  'No call found. DisplayDxe uses the PMIC GPIO protocol only at 0x1a8e0 (device 1, index 5). The power-up and power-down handlers locate it but do not call it.',
  'HIGH. Capture shows out, normal, vin-0, pull-up 30 uA, push-pull, high (out_value); owner soc:qcom,dsi-display:1272. dmesg: dp_power=1272, request success.',
  'Drive HIGH at boot (gpio-hog output-high in pm6125_gpios, or regulator-fixed enable). Function UNKNOWN (name says DP power).',
  'RAW + RUNTIME + UNKNOWN (function)',
  'inputs/ov2.dts:5129-5137, 6183-6198; inputs/base_dtb0.dts:4719-4727; ' + VM + ' (column 2); ' + DM + ':405-406; ' + HW + '23_gpio_pinctrl.txt:142, 154; format decode ' + VM + ' pmic_gpio_config_dbg_show 0xffffff80085307d0-0xffffff80085307f8',
  'D03 D24 D22 D10 D12 D43 D25 X09 X07 X10'],
 ['TLMM 84 non-evk (qcom,platform-LDO17285v-en-gpio)',
  'Parsed into panel+0x4f8; absent in DT; rc=-2 logged. Power-on would set it 1 first; power-off sets it 0 first.',
  '-', '-', 'Nothing to do. The property is absent.', 'RAW + RUNTIME',
  'A05 rc=1; ' + DM + ':399; ' + VM + ' 0xffffff800879d38c-0xffffff800879d3f0, 0xffffff80087a15a4-0xffffff80087a15b8', 'A05 D10 D19 D20'],
 ['TLMM 21 (qcom,platform-te-gpio)',
  'Parsed as TE gpio; dmesg says invalid vsync source selection. Video mode does not use TE.',
  'ConfigGpio func 1, input, no pull, 2 mA (0x1a5a8).',
  'in, function 1, 2 mA, no pull (TE function).',
  'Not needed for the video-mode bridge path. Leave alone. INFERENCE.', 'RAW + RUNTIME + INFERENCE',
  'inputs/ov2.dts:5133; ' + DM + ':393; firmware/xbl_displaydxe/gpio_power_sequence.tsv:11; ' + HW + '23_gpio_pinctrl.txt:25', 'D03 D10 X15 D11'],
 ['TLMM 86, TLMM 87',
  'Not used by the display driver. 87 is the touch reset (owner 1-0014).',
  '86 HIGH (LED power, 0x81c0); 87 HIGH (touch reset, 0x1a5d0).',
  'out, function 0; 86 8 mA pull-up unclaimed; 87 2 mA pull-up claimed by 1-0014.',
  'Out of the display power path. Leave to the LED and touch items.', 'RAW + RUNTIME',
  'firmware/xbl_displaydxe/gpio_power_sequence.tsv:12-13, 22-23; ' + HW + '23_gpio_pinctrl.txt:90-91, 251-252', 'X15 D12'],
 ['capture format check (all TLMM rows)',
  'msm_gpio_dbg_show prints " %-8s: %-3s %d" with %d = (ctl_reg >> mux_bit) & 7. It reads only the CTL register.',
  '-',
  'gpio4/gpio5 show "in 0 2mA pull up" = the qupv3_se1_i2c_sleep state (function gpio, pull-up). This agrees with the decode.',
  'Do not use the hwscan TLMM capture as level evidence. A level capture needs /sys/kernel/debug/gpio of a newer kernel or a register read. NOT RUN.', 'RAW + RUNTIME',
  VM + ' 0xffffff800852cae8-0xffffff800852cb38, string 0xffffff8009929eee; ' + HW + '23_gpio_pinctrl.txt:8-9, 169-170; inputs/base_dtb0.dts:6211-6237', 'D14 D13 D44'],
]
w('gpio_actions.tsv', H, G)

# ---------------- power_sequence.tsv ----------------
H = ['step', 'stage', 'action', 'rail / gpio / value', 'delay / timing', 'claim', 'label', 'evidence', 'command id']
P = [
 ['P01', 'XBL DisplayDxe', 'MDPInit, then MDPPower(on); POWERUP runs for platform type 34 (in mask 0x400000902)', '-', '-', 'DisplayDxe starts power-up from the entry function.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:2-3', 'X15'],
 ['P02', 'XBL DisplayDxe', 'NPA client create "DisplayPrim" on /pmic/client/disp_prim', '-', '-', 'DisplayDxe opens the disp_prim client.', 'RAW', DXE + ' 0x1a484', 'X07'],
 ['P03', 'XBL DisplayDxe -> RPM', 'NPA request 1', 'RPM ldoa18 ON, lsmd 4, 1232000 uV; RPM smpa5 ON, ssmd 4, 856000 uV', '-', 'Request 1 selects PAM mode 1 (INFERENCE).', 'RAW + INFERENCE', DXE + ' 0x1a520-0x1a528; ' + DAL + ' +0x14eec, +0x14f58', 'X07 X16'],
 ['P04', 'XBL DisplayDxe', 'stall', '-', '10 ms', 'DisplayDxe waits 10 ms after the rail request.', 'RAW', DXE + ' 0x1a52c-0x1a530', 'X07'],
 ['P05', 'XBL DisplayDxe', 'TLMM 84 out pull-up 8 mA, HIGH', 'TLMM 84 = 1', '-', 'The LDO enable goes high.', 'RAW', DXE + ' 0x1a538-0x1a560', 'X07'],
 ['P06', 'XBL DisplayDxe', 'TLMM 97 out pull-up 8 mA, HIGH', 'TLMM 97 = 1', '-', 'The backlight enable goes high.', 'RAW', DXE + ' 0x1a564-0x1a590', 'X07'],
 ['P07', 'XBL DisplayDxe', 'TLMM 21 TE input; TLMM 87 HIGH', 'TLMM 21 func 1; TLMM 87 = 1', '-', 'TE input and touch reset release.', 'RAW', DXE + ' 0x1a594-0x1a5d0', 'X07'],
 ['P08', 'XBL DisplayDxe', 'LCDB enable step', 'not executed', '-', 'The LCDB gate field stays 0.', 'INFERENCE', 'xbl_disp_prim.tsv rows LCDB*', 'X06 A06 A07 X11'],
 ['P09', 'XBL DisplayDxe', 'DETECT: DSI init, reset TLMM 90', 'TLMM 90: 1, 0, 1', '1000 us after HIGH, 10 us after LOW, 10 ms after HIGH', 'First reset pulse.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:16-19', 'X15'],
 ['P10', 'XBL DisplayDxe', 'DSI DCS panel ID read, XML load, chip select', 'TLMM 86 = 1; I2C instance 2, 0x29, 100 kHz', '3000 ms after I2C open', 'LED power, I2C open, long wait.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:20-25', 'X15'],
 ['P11', 'XBL DisplayDxe', 'TLMM 95 out pull-up 8 mA, HIGH; LT8911EXB I2C probe', 'TLMM 95 = 1', '20 ms between 2 probe tries', 'TLMM 95 goes high before the bridge probe.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:26-28', 'X15'],
 ['P12', 'XBL DisplayDxe SetMode', 'framebuffer, XML reset of TLMM 90', 'TLMM 90: 1, 0, 1', '10 ms, 10 us, 10 ms', 'Second reset pulse from XML DisplayResetInfo.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:30-32', 'X15'],
 ['P13', 'XBL DisplayDxe SetMode', 'backlight: PMIC device 1 GPIO index 5 config; PWM duty 50 %', '-', '-', 'Backlight path. Detail goes to step 3.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:33-36', 'X15'],
 ['P14', 'XBL DisplayDxe SetMode', 'LT8911 path: probe, TLMM 90 LOW, TLMM 97 LOW, TLMM 97 HIGH, wait, TLMM 90 HIGH, wait', 'TLMM 90 = 0 -> 1; TLMM 97 = 0 -> 1', '50 ms after 97 HIGH; 50 ms after 90 HIGH', 'Bridge reset pulse before init.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:38-44', 'X15'],
 ['P15', 'XBL DisplayDxe SetMode', 'init_lt8911exb', 'I2C 0x29 register writes, eDP link training', '500 ms before the first write', 'The eDP video starts here.', 'RAW', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:45; firmware/xbl_displaydxe/compare_with_kernel.tsv:21', 'X15'],
 ['P16', 'XBL ExitBootServices', 'MDPExitBoot: no power-down by default', 'rails and GPIOs stay on', '-', 'XBL hands over a lit display.', 'RAW + INFERENCE (default flags)', 'firmware/xbl_displaydxe/gpio_power_sequence.tsv:47', 'X15'],
 ['K01', 'kernel 0.47 s', 'RPM SMD regulators register', 'pm6125_s5_level, pm6125_s5_level_ao brought into 16-16', '-', 'MX level regulators exist from early boot.', 'RUNTIME', DM + ':259, 261', 'D10'],
 ['K02', 'kernel 0.66 s', 'dsi_phy and dsi_ctrl probe', 'gdsc and refgen dummy', '-', 'PHY and controller probe without real gdsc/refgen supplies.', 'RUNTIME', DM + ':386-391', 'D10'],
 ['K03', 'kernel 0.66 s', 'dsi_display_dev_probe: parse panel GPIOs; request and drive PM6125 GPIO2 HIGH', 'gpio 1272 (PM6125 GPIO2) = 1 (raw)', '-', 'dp_power goes high at probe. The non-evk LDO gpio is absent.', 'RAW + RUNTIME', DM + ':392-406; ' + VM + ' 0xffffff80087923b8-0xffffff8008792408', 'D10 D22'],
 ['K04', 'kernel 1.69 s', 'dsi_display_bind: panel regulators get', 'vddio = L12A; lab, ibb = dummy', '-', 'The panel gets L12 and two dummy supplies.', 'RUNTIME', DM + ':734-736', 'D10'],
 ['K05', 'kernel bind / cont splash', 'dsi_display_cont_splash_config: GDSC vote, DSI clocks on, panel vregs on (no GPIO change)', 'mdss_core_gdsc; DSI ctrl L18 1232000 uV 21.8 mA and PHY S5 level >= 256 (INFERENCE: pre-clk callback); panel vddio L12 1.8 V 62 mA, post-on 20 ms; lab, ibb dummy, ibb post-on 20 ms', '20 ms + 20 ms', 'The kernel takes votes over the XBL rails. It does not touch TLMM 84/90/97.', 'RAW + RUNTIME + INFERENCE', VM + ' 0xffffff8008790a00-0xffffff8008790d94 (dsi_pwr_enable_regulator(panel+0x480) at 0xffffff8008790ca0); ' + HW + '08_regulators.txt:6, 16, 32, 39', 'D30 D31 D09'],
 ['K06', 'kernel 1.94 s', 'proxy consumer votes removed', 'mdss_core_gdsc proxy vote ends', '-', 'Normal consumers keep the GDSC on.', 'RUNTIME', DM + ':814; ' + HW + '08_regulators.txt:6', 'D10 D09'],
 ['K07', 'kernel ~14.8 s', 'first dsi_panel_post_enable: POST_ON cmds; first_init = 1 -> cleared, init_lt8911exb skipped', '-', '-', 'The bridge keeps the XBL setup after boot.', 'RAW + RUNTIME', VM + ' 0xffffff80087a12f4-0xffffff80087a1304, first_init 0xffffff800a0d6bcc = 1; ' + DM + ':1383', 'D21 D37 D10'],
 ['K08', 'kernel screen off', 'dsi_panel_disable only; no dsi_panel_power_off message in the capture', 'rails and GPIOs not changed (INFERENCE)', '-', 'The power-off print at 0xffffff80087a1618 is absent from the filtered dmesg.', 'RUNTIME + INFERENCE', LD + ':85-86', 'D29'],
 ['K09', 'kernel screen on (resume)', 'dsi_panel_power_on: vregs on, pinctrl panel_active, TLMM 84 = 1, TLMM 90 reset sequence, TLMM 97 = 1', 'vddio L12 (20 ms), lab, ibb (20 ms); TLMM 90: 1, 200 ms, 0, 200 ms, 1, 50 ms', '~490 ms total', 'The kernel order is rails, then LDO enable, then reset, then backlight enable.', 'RAW + RUNTIME', VM + ' 0xffffff800879ff70-0xffffff80087a02d4; ' + LD + ':94 (124.839999 s)', 'D17 D18 D29'],
 ['K10', 'kernel screen on', 'dsi_panel_enable (on cmds), then post_enable -> init_lt8911exb(ScreenWidth, ScreenHeight, BitDepth, FrameRate, EDPDriveStrength)', '-', 'enable 459 ms after the reset print; post_enable 977 ms after enable', 'The bridge init runs after the DSI on commands.', 'RAW + RUNTIME', VM + ' 0xffffff80087a1308-0xffffff80087a1388; ' + LD + ':96, 102-103', 'D21 D29'],
 ['K11', 'kernel power-off path (code)', 'dsi_panel_power_off: LDO non-evk 0, TLMM 97 = 0, disp_en 0, TLMM 90 = 0, mode gpio 0, pinctrl panel_suspend, vregs off', 'TLMM 84 not driven', '-', 'Power-off leaves TLMM 84 high.', 'RAW', VM + ' 0xffffff80087a15a4-0xffffff80087a1698', 'D20'],
]
w('power_sequence.tsv', H, P)

# ---------------- linux618_mapping.tsv ----------------
H = ['stock item', 'Linux 6.18 node / property (proposal)', 'value', 'claim', 'label', 'status', 'evidence', 'command id']
L = [
 ['RPM SMD regulators (qcom,rpm-smd-regulator-resource ldoa N)', '&rpm_requests { regulators { compatible = "qcom,rpm-pm6125-regulators"; ... } }', 'subnodes l12, l18 (names l1..l24, s1..s8 in the upstream PM6125 table)', 'Upstream SMD RPM regulator driver describes PM6125 rails by name.', 'INFERENCE (model knowledge of qcom_smd-regulator.c)', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:3204-3705 (stock nodes)', 'D06 D07'],
 ['pm6125_l18 (ldoa 18)', 'pm6125_l18: l18 { regulator-min-microvolt = <1232000>; regulator-max-microvolt = <1232000>; regulator-allow-set-load; }', '1232000 uV (XBL, kernel DSI, runtime agree)', 'L18 feeds DSI vdda, CSID and UFS ref-clk. Do not let it turn off while UFS runs.', 'RAW (values) + INFERENCE (node form)', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:3577-3579, 13482-13484; inputs/ov2.dts:5707-5710; ' + HW + '08_regulators.txt:39', 'D06 D41 D39 D09'],
 ['pm6125_l12 (ldoa 12)', 'pm6125_l12: l12 { regulator-min-microvolt = <1800000>; regulator-max-microvolt = <1800000>; }', '1800000 uV', 'L12 is the stock panel vddio and camera cam_vio. Put it on the bridge node as a supply, or mark it regulator-always-on until the bridge driver takes it.', 'RAW (values) + INFERENCE (consumer choice)', 'needs ACK-tree verification', 'inputs/ov2.dts:4944-4952, 5134, 5226; ' + HW + '08_regulators.txt:32', 'D03 D09'],
 ['mdss_dsi0 vdda-1p2-supply', '&mdss_dsi0 { vdda-supply = <&pm6125_l18>; }', '1.2 V class supply', 'The upstream DSI controller binding uses vdda-supply for the 1.2 V rail.', 'INFERENCE (model knowledge of dsi-controller-main.yaml)', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:13470', 'D05'],
 ['mdss_dsi0 refgen', 'no property', '-', 'Stock refgen resolves to dummy. Nothing to write.', 'RUNTIME + INFERENCE', 'needs ACK-tree verification', DM + ':388; A02 rc=1', 'D10 A02'],
 ['mdss_dsi_phy0 vdda-0p9 = pm6125_s5_level >= 256', '&mdss_dsi0_phy: power-domains = <&rpmpd SM6125_VDDMX>; required-opps = <&rpmpd_opp_nom>', 'MX level NOM (256)', 'Upstream SM6125 exposes MX through rpmpd, not a regulator. Whether the 14nm PHY also needs vcca-supply on SM6125 is UNKNOWN.', 'INFERENCE + UNKNOWN', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:13510, 13524, 3128-3136', 'D05 D06 D41'],
 ['mdss_core_gdsc', 'mdss node power-domains = <&dispcc MDSS_GDSC>', '-', 'The display clock controller provides the MDSS GDSC upstream. No proxy vote is needed if the splash handoff keeps it on.', 'INFERENCE', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:8512-8521', 'D05'],
 ['lab / ibb / LCDB', 'no node', '-', 'Stock kernel uses dummy lab/ibb. XBL does not enable LCDB. No PMI632 on SPMI.', 'RAW + RUNTIME + INFERENCE', '-', 'A01 rc=1; ' + DM + ':734-735; ' + HW + '07_spmi_pmic.txt:8-9', 'A01 D10 D23'],
 ['TLMM 84 LDO17285v-en', 'regulator-fixed (e.g. vreg_bridge_ldo) gpio = <&tlmm 84 GPIO_ACTIVE_HIGH>; enable-active-high; regulator-boot-on; or gpio-hog output-high', 'HIGH always', 'Stock kernel drives it high and never drives it low.', 'RAW + INFERENCE', 'needs hardware check of the rail', 'gpio_actions.tsv row TLMM 84', 'D17 D20'],
 ['TLMM 90 reset', 'LT8911EXB node reset-gpios = <&tlmm 90 GPIO_ACTIVE_LOW>', 'normal state HIGH', 'XBL pulses it before the bridge init.', 'INFERENCE', 'needs ACK-tree verification of the bridge binding', 'gpio_actions.tsv row TLMM 90', 'X15'],
 ['TLMM 97 backlight enable', 'pwm-backlight enable-gpios = <&tlmm 97 GPIO_ACTIVE_HIGH>', 'HIGH when the backlight is on', 'Stock kernel sets it after the reset sequence and clears it at power-off.', 'RAW + INFERENCE', 'step 3', 'gpio_actions.tsv row TLMM 97', 'D17 D20'],
 ['TLMM 95', 'no property', '-', 'Leave alone. Function UNKNOWN.', 'UNKNOWN', '-', 'gpio_actions.tsv row TLMM 95', 'D32'],
 ['PM6125 GPIO2 dp_power', '&pm6125_gpios { dp-power-hog { gpio-hog; gpios = <2 GPIO_ACTIVE_HIGH>; output-high; }; }', 'HIGH', 'Stock kernel drives it high at probe. Runtime shows high.', 'RAW + RUNTIME + INFERENCE', 'needs ACK-tree verification (pm6125 gpio cell numbering)', 'gpio_actions.tsv row PM6125 GPIO2', 'D22 D12'],
 ['LT8911EXB supplies', 'bridge node supply properties: UNKNOWN', '-', 'The stock node has no supply and no GPIO. The upstream status of an LT8911EXB driver and its supply names in 6.18 is UNKNOWN.', 'RAW (stock absence) + UNKNOWN (upstream)', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:5695-5700; A04 rc=1', 'D34 A04'],
 ['PM6125 regulator input supplies (vdd_* of the rpm node)', 'UNKNOWN', '-', 'The stock DT has no input supply map except parent-supply on L4 (= L7) and L15 (= L10).', 'RAW + UNKNOWN', 'needs ACK-tree verification', 'inputs/base_dtb0.dts:3281, 3513', 'D06'],
]
w('linux618_mapping.tsv', H, L)

# ---------------- feeds_next_items.tsv ----------------
H = ['next item', 'what this item gives', 'label', 'evidence', 'command id']
F = [
 ['step 3 backlight', 'TLMM 97 = bklight-en (kernel: 1 after reset, 0 at power-off; XBL: HIGH, then LOW/HIGH in the LT8911 path). PWM = &pm6125_pwm channel 0, period 100 us, levels 1..4095, default 102. XBL: PMIC device 1 GPIO index 5 config and PWM duty 50 % of 511.', 'RAW', 'inputs/ov2.dts:253-258, 260; gpio_actions.tsv TLMM 97; firmware/xbl_displaydxe/gpio_power_sequence.tsv:33-36', 'D01 X15'],
 ['step 6 ADC', 'Nothing found in this step. A display-rail ADC channel search was NOT RUN.', 'NOT RUN', '-', '-'],
 ['LT8911 driver supplies', 'Stock node lt8911exb@29 on i2c@4a84000 (qupv3_se1) has no supply and no GPIO. Power candidates: TLMM 84 LDO enable (HIGH), L12A 1.8 V (INFERENCE), PM6125 GPIO2 dp_power (HIGH, function UNKNOWN), TLMM 95 (XBL HIGH, function UNKNOWN). Reset candidate: TLMM 90. Kernel bridge init runs only from dsi_panel_post_enable and skips the first call.', 'RAW + INFERENCE + UNKNOWN', 'inputs/base_dtb0.dts:5695-5700; gpio_actions.tsv; power_sequence.tsv K07', 'D34 D21 D37'],
 ['GPU rails', 'pm6125_s5_level (MX) is shared by the DSI PHY and gpucc vdd_mx. An MX vote change for the GPU also changes the DSI PHY rail.', 'RAW', 'inputs/base_dtb0.dts:600, 13510', 'D39 D05'],
 ['camss rails', 'L18A 1.232 V (kernel request) is shared by DSI vdda and CSID 0-3 qcom,mipi-csi-vdd-supply. L12A 1.8 V is panel vddio and camera cam_vio.', 'RAW + RUNTIME', 'inputs/base_dtb0.dts:8755, 8776, 8797, 8818; inputs/ov2.dts:5226, 5262; ' + HW + '08_regulators.txt:32, 39', 'D39 D02 D09'],
 ['UFS / storage', 'L18A also feeds the UFS ref-clk pad (1.2-1.232 V, 100 uA). L18 must stay on while UFS is on.', 'RAW', 'inputs/ov2.dts:5707-5710', 'D39'],
 ['runtime GPIO level evidence', 'The hwscan TLMM lines show the mux function, not the level. The claim "TLMM 84/90/95/97 read low" has no support. A new level capture is required.', 'RAW + RUNTIME', 'gpio_actions.tsv last row', 'D14 D13 D44'],
]
w('feeds_next_items.tsv', H, F)

# ---------------- method.tsv ----------------
W = '<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_p02'
notes = {
 'D07': 'FAILED partly: zsh parsed echo === as a command (error "== not found"); the regulator part ran; replaced by D08',
 'D15': 'FAILED as a search: the pattern matched hex offsets, not string text; replaced by D16',
 'D16': 'first run FAILED (macOS grep has no -P); rerun with the same id and awk; output file holds the rerun',
 'X08': 'first run used a disassembly without skipdata (48 lines only) = FAILED; rerun with skipdata and the same id; output file holds the rerun',
 'D19': 'input file dsi_panel_get.dis made by: python3 -I bin/dis.py vmlinux54.elf kallsyms_54.map ffffff800879c358 0x1b88',
 'D21': 'input files drv_init.dis (ffffff800879e128 0x578) and post_enable.dis (ffffff80087a1270 0x160) made by bin/dis.py',
 'D22': 'input file dsi_all.dis made by bin/dis.py ffffff8008770000 0x40000',
 'X08b': '',
 'A01': 'absence: rc=1 = no match',
 'A02': 'absence: rc=1 = no match',
 'A03': 'absence: rc=1 = no match',
 'A04': 'absence: rc=1 = no match',
 'A05': 'absence: rc=1 = no match',
 'A06': 'absence: rc=0, 0 output lines = no reference to 0xd59e0..0xd59ec',
 'A07': 'absence: rc=1 = no match',
}
rows = []
seen = {}
for line in open(os.path.join(W, 'method_raw.tsv')):
    p = line.rstrip('\n').split('\t')
    if len(p) < 4:
        continue
    cid, cmd, rc, out = p[0], p[1], p[2], p[3]
    seen[cid] = seen.get(cid, 0) + 1
    note = notes.get(cid, '')
    if seen[cid] == 1 and cid in ('D16', 'X08'):
        note = 'first run: FAILED (see second row of this id)'
        rc = rc + ' (FAILED)'
    rows.append([cid, cmd.replace('\t', ' '), rc, out, note])
rows.append(['NOTE', 'All scripts are in ' + W + '/bin (run.sh, dis.py, pedis.py, pe.py, qd.py, relsym.py, kvpsearch.py, elfva.py)', '-', '-', 'run.sh saves stdout+stderr per id in ' + W + '/out'])
w('method.tsv', ['command id', 'command', 'exit code', 'output path', 'note'], rows)
print('ok')
