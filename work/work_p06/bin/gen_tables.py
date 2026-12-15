import os, sys
OUT = sys.argv[1]
B = 're_drivers/inputs/base_dtb0.dts'
O = 're_drivers/inputs/ov2.dts'
V = 're_drivers/inputs/vmlinux54.elf'
H = 'captures/aucar_runtime/field_20261213_hwscan/hwscan'
G = 'captures/aucar_runtime/field_20261212_gap/05_thermal.txt'
A = 'ACK 6.18 git 58e1a36 HEAD:'
KC = 're_drivers/inputs/kernel_54.config'
CL = ['id', 'claim', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'evidence', 'command id']

def w(name, header, rows):
    with open(os.path.join(OUT, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            assert len(r) == len(header), (name, r)
            for c in r:
                assert '\t' not in c and '\n' not in c, (name, c)
            f.write('\t'.join(r) + '\n')

# ---------------- watchdog.tsv
w('watchdog.tsv', CL, [
 ['W.01', 'The stock DT has one APSS watchdog node: label wdog, path /soc/qcom,wdt@f017000, compatible "qcom,msm-watchdog", reg <0xf017000 0x1000>, reg-names "wdt-base".', 'RAW', B + ':3711-3714', 'C01'],
 ['W.02', 'interrupts = <0 3 0>, <0 4 0>: GIC SPI 3 and GIC SPI 4, trigger cell 0 (IRQ_TYPE_NONE) in the DT.', 'RAW', B + ':3715', 'C01'],
 ['W.03', 'qcom,bark-time = <0x3a98> = 15000 ms. qcom,pet-time = <0x2490> = 9360 ms.', 'RAW + CALC', B + ':3716-3717', 'C01'],
 ['W.04', 'Flags qcom,ipi-ping and qcom,wakeup-enable are present. qcom,scandump-sizes = <0x40000>.', 'RAW', B + ':3718-3720', 'C01'],
 ['W.05', 'The overlay ov2.dts does not change the watchdog node.', 'RAW (absence)', 'grep -n -i "wdt\\|watchdog" ' + O + ' exit 1 (work_p06/out/ABS.out A01)', 'A01'],
 ['W.06', 'Kernel config: CONFIG_QCOM_WATCHDOG_V2=y, CONFIG_QCOM_FORCE_WDOG_BITE_ON_PANIC=y, CONFIG_QCOM_WDOG_IPI_ENABLE not set, CONFIG_WATCHDOG not set.', 'RAW', KC + ':4743-4745, 2829', 'C06'],
 ['W.07', 'Driver msm_watchdog_v2: msm_watchdog_probe parses qcom,bark-time (pdata +0x2c), qcom,pet-time (+0x28), qcom,ipi-ping (+0x38), qcom,wakeup-enable (+0x39), qcom,scandump-sizes; irq index 0 -> +0x30 (bark), irq index 1 -> +0x34 (bite).', 'RAW', V + ' msm_watchdog_probe VA ffffff80085e34c4-ffffff80085e3588 (file off 0x563704-0x5637c8); kallsyms_54.map', 'V01'],
 ['W.08', 'Register map (offsets from wdt-base): WDT0_RST +0x4, WDT0_EN +0x8, WDT0_STS +0xc, WDT0_BARK_TIME +0x10, WDT0_BITE_TIME +0x14. The bite dump string names them "STS, CTL, BARK TIME, BITE TIME" in read order +0xc, +0x8, +0x10, +0x14.', 'RAW', V + ' msm_trigger_wdog_bite VA ffffff80085e3178 (file off 0x5633b8), format string VA ffffff800994b69b (file off 0x18cb8db)', 'V01'],
 ['W.09', 'Tick rate WDT_HZ = 32765 (global u32).', 'RAW', V + ' WDT_HZ VA ffffff800a0adfe0 (file off 0x1dcb6c0)', 'V02'],
 ['W.10', 'Init sequence in probe: BARK_TIME = WDT_HZ*bark_ms/1000; BITE_TIME = BARK_TIME + 3*WDT_HZ; EN = 3 when wakeup-enable is set, else 1; RST = 1.', 'RAW', V + ' msm_watchdog_probe VA ffffff80085e3c68-ffffff80085e3e14 (file off 0x563ea8-0x564054)', 'V01'],
 ['W.11', 'With the GT6 values: BARK_TIME = 491475 ticks (15.0 s), BITE_TIME = 589770 ticks (18.0 s), EN = 3.', 'CALC', 'W.03 + W.09 + W.10: 32765*15000/1000 = 491475; 491475 + 3*32765 = 589770', 'V01'],
 ['W.12', 'The pet thread watchdog_kthread reads WDT0_STS (+0xc), then writes 1 to WDT0_RST (+0x4). It sends keep_alive_response IPIs to online CPUs when pdata +0x38 (ipi-ping) is set.', 'RAW', V + ' watchdog_kthread VA ffffff80091ed690, ffffff80091ed7c8-ffffff80091ed87c (file off 0x116d8d0, 0x116da08-0x116dabc)', 'V03'],
 ['W.13', 'Bark IRQ: per-CPU request (__request_percpu_irq, handler wdog_ppi_bark) when the IRQ is a PPI, else request_irq with handler wdog_bark_handler. Both use the name "apps_wdog_bark". The driver does not request the bite IRQ (index 1).', 'RAW (bite: INFERENCE, no second request_irq call with +0x34 found in probe disassembly)', V + ' msm_watchdog_probe VA ffffff80085e3730-ffffff80085e37fc (file off 0x563970-0x563a3c)', 'V01'],
 ['W.14', 'Suspend: write RST = 1; when wakeup-enable is set, the WDT stays enabled. Resume with wakeup-enable: write RST = 1 only. Without wakeup-enable: suspend writes EN = 0; resume writes EN = 1 and RST = 1.', 'RAW', V + ' msm_watchdog_suspend VA ffffff80085e46c0, msm_watchdog_resume VA ffffff80085e4780 (file off 0x564900, 0x5649c0)', 'V01'],
 ['W.15', 'Runtime: driver msm_watchdog is bound to f017000.qcom,wdt.', 'RUNTIME', H + '/26_bound_drivers.txt:126; ' + H + '/25_platform_devices.txt:176', 'R04'],
 ['W.16', 'Runtime: IRQ "apps_wdog_bark" is mpm-gic hwirq 35 (= GIC SPI 3), type Edge, count 0 on all 8 CPUs.', 'RUNTIME', H + '/24_interrupts.txt:14', 'R03'],
 ['W.17', 'Runtime: no IRQ line with "bite" in /proc/interrupts.', 'RUNTIME (absence)', 'grep -n -i bite ' + H + '/24_interrupts.txt exit 1 (ABS.out A13)', 'A13'],
 ['W.18', 'Runtime: iomem has 0f017000-0f017fff : msm-watchdog.', 'RUNTIME', H + '/04_memory.txt:267', 'R05'],
 ['W.19', 'Upstream 6.18 qcom-wdt uses the same kpss register layout: RST 0x4, EN 0x8, STS 0xC, BARK_TIME 0x10, BITE_TIME 0x14.', 'DOC', A + 'drivers/watchdog/qcom-wdt.c:33-38', 'U00'],
 ['W.20', 'Upstream match_data_kpss: pretimeout = true, max_tick_count = 0xFFFFF. With sleep_clk 32764 Hz, max_timeout = 32 s; the default timeout is min(max_timeout, 30) = 30 s.', 'DOC + CALC', A + 'drivers/watchdog/qcom-wdt.c:190-194, 272, 284; ' + A + 'arch/arm64/boot/dts/qcom/sm6125.dtsi:29-34; 0xFFFFF/32764 = 32.0', 'U00'],
 ['W.21', 'Upstream qcom-wdt requests IRQ index 0 as "wdt_bark" (pretimeout) and needs one clock (devm_clk_get_enabled).', 'DOC', A + 'drivers/watchdog/qcom-wdt.c:232-262', 'U00'],
 ['W.22', 'Upstream sm6125.dtsi has no watchdog node at 0xf017000.', 'DOC (absence)', 'grep -n "f017000\\|watchdog\\|wdt" ack/arch_arm64_boot_dts_qcom_sm6125.dtsi exit 1 (ABS.out A02)', 'A02'],
 ['W.23', 'The upstream binding has no "qcom,apss-wdt-sm6125" compatible. The enum has qcom,apss-wdt-sm6115 with fallback qcom,kpss-wdt.', 'DOC (absence)', A + 'Documentation/devicetree/bindings/watchdog/qcom-wdt.yaml:16-46; grep -n sm6125 on qcom-wdt.yaml and qcom-wdt.c exit 1 (ABS.out A03)', 'A03'],
 ['W.24', 'Behaviour difference: upstream qcom-wdt has no wakeup-enable mode and no IPI ping. The stock WDT stays armed in suspend (EN = 3).', 'INFERENCE (basis W.14 and upstream driver text ' + A + 'drivers/watchdog/qcom-wdt.c)', 'W.14; W.19-W.21', 'V01 U00'],
 ['W.25', 'The bite IRQ trigger type (SPI 4) is not known from a runtime source. The stock DT gives IRQ_TYPE_NONE.', 'UNKNOWN', B + ':3715; ABS.out A13', 'A13'],
])

# ---------------- adc_channels.tsv
ach = ['id', 'channel id', 'DT label', 'pre-scaling', 'hw-settle (us)', 'ratiometric', 'stock scale function (vmlinux adc_chans_pmic5 index -> stock enum)', 'upstream ADC5 macro / upstream adc5_chans_pmic name and scale', 'file:line', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'command id']
T = V + ' adc_chans_pmic5 VA ffffff8009637f80 (file off 0x15b81c0), stride 32'
ADC = A + 'drivers/iio/adc/qcom-spmi-adc5.c'
HD = A + 'include/dt-bindings/iio/qcom,spmi-vadc.h'
rows = [
 ['C.00', '(node)', 'pm6125_vadc: vadc@3100, compatible "qcom,spmi-adc5", reg <0x3100 0x100>, interrupts <0 0x31 0 1> "eoc-int-en-set", qcom,adc-vdd-reference = <0x753> (1875), #io-channel-cells = 1, pinctrl-0 = camera_therm_default (no pins) + emmc_therm_default (gpio6 high-Z)', '-', '-', '-', 'match "qcom,spmi-adc5" -> data_pmic5: full_scale_code_volt 0x70e4, full_scale_code_cur 0x2710, decimation {250,420,840}, hw_settle {15,100,200,300,400,500,600,700,800,900,1,2,4,6,8,10}', 'upstream pm6125.dtsi pm6125_adc: adc@3100, compatible "qcom,spmi-adc5", reg <0x3100>, IRQ <0 0x31 0 EDGE_RISING>; no pinctrl; adc5_data_pmic full_scale_code_volt 0x70e4, full_scale_code_cur 0x2710', B + ':4546-4558, 4730-4743; ' + V + ' data_pmic5 VA ffffff8009637f40 (file off 0x15b8180), .compoundliteral VA ffffff800a18fe78/fe84 (file off 0x1ead558/0x1ead564); ' + A + 'arch/arm64/boot/dts/qcom/pm6125.dtsi:79-85; ' + ADC + ':765-766', 'RAW + DOC', 'C02 V05 U00'],
 ['C.01', '0x00', 'ref_gnd', '<1 1>', 'default', 'no', '5 = HW_CALIB_DEFAULT ("ref_gnd", pre idx 1, IIO type 0)', 'ADC5_REF_GND 0x00; "ref_gnd" SCALE_HW_CALIB_DEFAULT; already in upstream pm6125.dtsi channel@0', B + ':4560-4564; ' + HD + ':113; ' + ADC + ':521-522; ' + A + 'arch/arm64/boot/dts/qcom/pm6125.dtsi:87-91', 'RAW + DOC', 'C02 V04 U00'],
 ['C.02', '0x01', 'vref_1p25', '<1 1>', 'default', 'no', '5 = HW_CALIB_DEFAULT', 'ADC5_1P25VREF 0x01; "vref_1p25" SCALE_HW_CALIB_DEFAULT; in upstream pm6125.dtsi channel@1', B + ':4566-4570; ' + HD + ':114; ' + ADC + ':523-524; pm6125.dtsi:93-97', 'RAW + DOC', 'C02 V04 U00'],
 ['C.03', '0x06', 'die_temp', '<1 1>', 'default', 'no', '8 = HW_CALIB_PMIC_THERM (uV/2 - 273150 mC; IIO type 9 temp)', 'ADC5_DIE_TEMP 0x06; "die_temp" SCALE_HW_CALIB_PMIC_THERM (upstream enum value 9); in upstream pm6125.dtsi channel@6', B + ':4572-4576; ' + HD + ':120; ' + ADC + ':531-532; pm6125.dtsi:99-103; ' + V + ' qcom_vadc_hw_scale case 8 VA ffffff8008e8f26c', 'RAW + DOC', 'C02 V04 V07 U00'],
 ['C.04', '0x83', 'vph_pwr', '<1 3>', 'default', 'no', '5 = HW_CALIB_DEFAULT (table pre idx 3)', 'ADC5_VPH_PWR 0x83; "vph_pwr" SCALE_HW_CALIB_DEFAULT; in upstream pm6125.dtsi channel@83', B + ':4578-4582; ' + HD + ':117; ' + ADC + ':525-526; pm6125.dtsi:105-109', 'RAW + DOC', 'C02 V04 U00'],
 ['C.05', '0x85', 'vcoin', '<1 3>', 'default', 'no', '5 = HW_CALIB_DEFAULT', 'ADC5_VCOIN 0x85; "vcoin" SCALE_HW_CALIB_DEFAULT; in upstream pm6125.dtsi channel@85', B + ':4584-4588; ' + HD + ':119; ' + ADC + ':529-530; pm6125.dtsi:111-115', 'RAW + DOC', 'C02 V04 U00'],
 ['C.06', '0x4c', 'xo_therm', '<1 1>', '200 (0xc8; hw_settle index 2)', 'yes', '7 = HW_CALIB_XOTHERM (LUT adcmap_100k_104ef_104fb_1875_vref)', 'ADC5_XO_THERM_100K_PU 0x4c; "xo_therm" SCALE_HW_CALIB_XOTHERM; in upstream pm6125.dtsi channel@4c', B + ':4590-4596; ' + HD + ':164; ' + ADC + ':544-545; pm6125.dtsi:117-123', 'RAW + DOC', 'C02 V04 V07 U00'],
 ['C.07', '0x18', 'vadc_pm_gpio7', '<1 3>', 'default', 'no', 'none: adc_chans_pmic5[0x18] is all zero (no name, info_mask 0, scale 0)', 'ADC5_GPIO7 0x18 (1:1 mux; the 1/3 mux is ADC5_GPIO7_DIV3 0x98). Not in upstream adc5_chans_pmic', B + ':4598-4602; ' + V + ' VA ffffff8009638280 (file off 0x15b84c0) = 32 zero bytes; ' + HD + ':138, 204; ABS.out A08', 'RAW + DOC', 'C02 V04 A08'],
 ['C.08', '0x4d', 'rf_pa0_therm', '<1 1>', '200', 'yes', '6 = HW_CALIB_THERM_100K_PULLUP ("amux_thm1_pu2")', 'ADC5_AMUX_THM1_100K_PU 0x4d; "amux_thm1_100k_pu" SCALE_HW_CALIB_THERM_100K_PULLUP; not in upstream pm6125.dtsi (board dts adds it, e.g. laurel-sprout channel@4d)', B + ':4604-4610; ' + HD + ':165; ' + ADC + ':548-549; ' + A + 'arch/arm64/boot/dts/qcom/sm6125-xiaomi-laurel-sprout.dts:135-141', 'RAW + DOC', 'C02 V04 U00'],
 ['C.09', '0x4e', 'quiet_therm', '<1 1>', '200', 'yes', '6 = HW_CALIB_THERM_100K_PULLUP ("amux_thm2_pu2")', 'ADC5_AMUX_THM2_100K_PU 0x4e; "amux_thm2_100k_pu" SCALE_HW_CALIB_THERM_100K_PULLUP; board dts adds it', B + ':4612-4618; ' + HD + ':166; ' + ADC + ':550-551; laurel-sprout.dts:143-149', 'RAW + DOC', 'C02 V04 U00'],
 ['C.10', '0x52', 'camera_flash_therm', '<1 1>', '200', 'yes', '6 = HW_CALIB_THERM_100K_PULLUP ("gpio1_pu2")', 'ADC5_GPIO1_100K_PU 0x52; "gpio1_100k_pu" SCALE_HW_CALIB_THERM_100K_PULLUP; board dts adds it', B + ':4620-4626; ' + HD + ':170; ' + ADC + ':556-557; laurel-sprout.dts:151-157', 'RAW + DOC', 'C02 V04 U00'],
 ['C.11', '0x54', 'emmc_ufs_therm', '<1 1>', '200', 'yes', '6 = HW_CALIB_THERM_100K_PULLUP ("gpio3_pu2")', 'ADC5_GPIO3_100K_PU 0x54; "gpio3_100k_pu" SCALE_HW_CALIB_THERM_100K_PULLUP; board dts adds it', B + ':4628-4634; ' + HD + ':172; ' + ADC + ':560-561; laurel-sprout.dts:159-165', 'RAW + DOC', 'C02 V04 U00'],
 ['C.12', '0x95', 'spmi_gpio_vadc_3 (ov2 node Amux4@chan95)', '<1 3>', '200', 'no', '5 = HW_CALIB_DEFAULT; vendor table entry name "spmi_gpio_vadc_3", pre idx 3, IIO type 0 (voltage)', 'ADC5_GPIO4_DIV3 0x95. Not in upstream adc5_chans_pmic: upstream registers the channel with info_mask 0 (no read attribute) unless a table entry is added', O + ':5529-5541; ' + V + ' VA ffffff8009639220 (file off 0x15b9460); ' + HD + ':201; ' + ADC + ':862-864; ABS.out A08', 'RAW + DOC', 'C04 V04 A08'],
 ['C.13', 'all', 'qcom,decimation, qcom,avg-samples, qcom,cal-val, qcom,scale-fn-type, qcom,lut-index: not set on any channel', 'default', '-', '-', 'stock default decimation index 2 (840) when the property is absent; scale from the table when qcom,scale-fn-type is absent', 'upstream ADC5_DECIMATION_DEFAULT 2, VADC_DEF_AVG_SAMPLES 0, cal_val ADC5_TIMER_CAL', 'grep exit 1 (ABS.out A04); ' + V + ' adc_probe VA ffffff8008e8fba8, ffffff8008e8fde4 (file off 0xe0fde8, 0xe10024); ' + A + 'include/linux/iio/adc/qcom-vadc-common.h:25-26, 36; ' + ADC + ':687, 745, 757', 'RAW (absence) + DOC', 'A04 V06 U00'],
 ['C.14', 'scale enum', 'stock enum numbering (from qcom_vadc_hw_scale jump table): 5 default, 6 therm 100k (LUT), 7 XO therm (same LUT), 8 PMIC die temp (-273150), 9 current (full_scale_code_cur), 10 PM5 chg temp (377500 - v/4), 11 PM5 SMB temp (419400 - v*100/356), 12/13/14 batt therm 100k/30k/400k (lut_table_100/30/400), 15 other', '-', '-', '-', 'stock numbers 8-15 differ from upstream enum (upstream: 8 THERM_100K_PU_PM7, 9 PMIC_THERM, 10 PMIC_THERM_PM7, 11 PM5_CHG_TEMP, 12 PM5_SMB_TEMP). The GT6 DT sets no qcom,scale-fn-type, so the difference has no DT effect', 'upstream enum vadc_scale_fn_type', V + ' qcom_vadc_hw_scale VA ffffff8008e8f1a0 (file off 0xe0f3e0), jump table VA ffffff8009636f95 (file off 0x15b71d5); work_p06/out/A04_hw_scale_jumptable.out; ' + A + 'include/linux/iio/adc/qcom-vadc-common.h:109-124', 'RAW + DOC + INFERENCE (stock names from behaviour)', 'V07 U00'],
 ['C.15', 'LUT', 'adcmap_100k_104ef_104fb_1875_vref: 34 points, 1831000 uV/-40000 mC to 46000 uV/125000 mC; out-of-range result 125000', '-', '-', '-', 'equal to upstream table (upstream stores mV; values x1000 are equal)', 'upstream adcmap_100k_104ef_104fb_1875_vref', V + ' VA ffffff80096370b0 (file off 0x15b72f0); work_p06/out/A05_lut_1875.out, U02_lut_compare.out; ' + A + 'drivers/iio/adc/qcom-vadc-common.c:66-101', 'RAW + DOC + CALC', 'V08 U00'],
 ['C.16', 'runtime', 'IIO device iio:device0 name 1c40000.qcom,spmi:qcom,pm6125@0:vadc@3100; driver qcom-spmi-adc5.c bound; IRQ pm-adc5 count 838 on CPU0', '-', '-', '-', '-', '-', H + '/21_thermal_sensors.txt:52-53; ' + H + '/26_bound_drivers.txt:149; ' + H + '/24_interrupts.txt:27', 'RUNTIME', 'R01 R03 R04'],
 ['C.17', 'wiring', 'Which board net and part connect to each AMUX/GPIO thermistor input on the GT6 unit', '-', '-', '-', '-', '-', 'no schematic in scope', 'UNKNOWN', '-'],
]
w('adc_channels.tsv', ach, rows)

# ---------------- adc_thermal_zones.tsv
zh = ['id', 'zone', 'sensor / channel', 'trips (temperature mC, hysteresis, type)', 'cooling maps', 'governor / polling', 'file:line', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'command id']
w('adc_thermal_zones.tsv', zh, [
 ['Z.00', '(sensor node) pm6125_adc_tm: adc_tm@3500', 'compatible "qcom,adc-tm5", reg <0x3500 0x100>, IRQ <0 0x35 0 1> "thr-int-en", #thermal-sensor-cells 1, io-channels 0x4d 0x4e 0x4c; children rf_pa0_therm 0x4d, quiet_therm 0x4e, xo_therm 0x4c (ratiometric, 200 us)', '-', '-', 'driver ops adc_tm_ops = get_temp + set_trip_temp (HW thresholds)', B + ':4637-4665; ' + V + ' adc_tm_match_table VA ffffff80096077d0 (file off 0x1587a10), adc_tm_ops VA ffffff800a159398 (file off 0x1e76a78)', 'RAW', 'C02 V09'],
 ['Z.01', '(sensor node) pm6125_adc_tm_iio: adc_tm@3400', 'compatible "qcom,adc-tm5-iio", reg <0x3400 0x100>, no IRQ, #thermal-sensor-cells 1, io-channels 0x52 0x54; children camera_flash_therm 0x52, emmc_ufs_therm 0x54 (ratiometric, 200 us)', '-', '-', 'driver ops adc_tm_ops_iio = get_temp only (IIO read, no HW threshold)', B + ':4765-4786; ' + V + ' adc_tm_ops_iio VA ffffff800a1593c8 (file off 0x1e76aa8); adc_tm_probe of_device_is_compatible("qcom,adc-tm5-iio") VA ffffff8008c5302c (file off 0xbd326c)', 'RAW', 'C02 V09'],
 ['Z.02', 'rf-pa0-therm-adc', 'pm6125_adc_tm 0x4d (rf_pa0_therm)', '125000, 1000, passive (active-config0)', 'none', 'user_space; polling-delay 0; wake-capable-sensor', B + ':823-838', 'RAW', 'C03'],
 ['Z.03', 'quiet-therm-adc', 'pm6125_adc_tm 0x4e (quiet_therm)', '125000, 1000, passive', 'none', 'user_space; polling-delay 5000 ms', B + ':840-855', 'RAW', 'C03'],
 ['Z.04', 'xo-therm-adc', 'pm6125_adc_tm 0x4c (xo_therm)', '125000, 1000, passive', 'none', 'user_space; polling-delay 0', B + ':857-872', 'RAW', 'C03'],
 ['Z.05', 'camera-ftherm-adc', 'pm6125_adc_tm_iio 0x52 (camera_flash_therm)', '125000, 1000, passive', 'none', 'user_space; polling-delay 5000 ms', B + ':874-889', 'RAW', 'C03'],
 ['Z.06', 'emmc-ufs-therm-adc', 'pm6125_adc_tm_iio 0x54 (emmc_ufs_therm)', '125000, 1000, passive', 'none', 'user_space; polling-delay 5000 ms', B + ':891-906', 'RAW', 'C03'],
 ['Z.07', 'quiet-therm-step (disabled on GT6)', 'pm6125_adc_tm 0x4e', 'batt-trip0 45000/2000; gold-trip 46000/0; modem-trip0 46000/4000; batt-trip1 47000/2000; modem-trip1 48000/2000; skin-gpu-trip 48000/0; batt-trip2 49000/2000; modem-trip2 50000/2000; batt-trip3 51000/2000; silver-trip 52000/0; modem-trip3 52000/2000; cx-emer-trip 52000/4000; all passive', 'gold-trip -> CPU4-7 (0xffffffff, max-5); silver-trip -> CPU0-3 (0xffffffff, max-6); skin-gpu-trip -> msm_gpu (0xffffffff, max-3); modem-trip1/2/3 -> modem_pa 1/2/3; modem-trip0 -> modem_proc 1; modem-trip3 -> modem_proc 3; cx-emer-trip -> msm_gpu max, msm_cdsp_rm 4', 'step_wise; polling-delay-passive 2000 ms. ov2 fragment@14 sets status = "disabled"', B + ':2781-2957; ' + O + ':5543-5551; cooling phandles ' + B + ':18-268 (CPU0-7), 11882-11919 (msm_gpu), 14679-14688 (modem_pa, modem_proc), 4205-4210 (msm_cdsp_rm)', 'RAW + CALC (state offsets, see feeds F.02)', 'C03 C04 C05 V12'],
 ['Z.08', 'quiet-therm-step runtime', 'not registered', '-', '-', '-', 'grep -n quiet-therm-step on 21_thermal_sensors.txt and gap 05_thermal.txt exit 1 (ABS.out A14)', 'RUNTIME (absence)', 'A14'],
 ['Z.09', 'runtime zone set', 'thermal_zone1 rf-pa0-therm-adc, zone2 quiet-therm-adc, zone3 xo-therm-adc, zone4 camera-ftherm-adc, zone5 emmc-ufs-therm-adc; each has trip_point_0 = 125000 passive, mode enabled', '125000 passive', '-', '-', H + '/21_thermal_sensors.txt:4,15,26,37,45; ' + G + ':7-8,49-50,74-75,96-97,114-115', 'RUNTIME', 'R01 R02'],
 ['Z.10', 'upstream equivalent', 'Upstream qcom-spmi-adc-tm5 has 8 channels (reg 0-7) per adc-tm block, each with io-channels to the ADC. One adc-tm@3500 node can hold all 5 GT6 thermistors. Upstream has no "qcom,adc-tm5-iio" and no node at 0x3400', '-', '-', '-', A + 'drivers/thermal/qcom/qcom-spmi-adc-tm5.c:36, 796-808, 1046; ' + A + 'Documentation/devicetree/bindings/thermal/qcom-spmi-adc-tm5.yaml:59-68; ABS.out A10', 'DOC', 'U00 A10'],
])

# ---------------- temp_alarm.tsv
w('temp_alarm.tsv', CL, [
 ['T.01', 'Stock node pm6125_tz: qcom,temp-alarm@2400, compatible "qcom,spmi-temp-alarm", reg <0x2400 0x100>, interrupts <0 0x24 0 1> (SPMI periph 0x24, edge rising), #thermal-sensor-cells 0, qcom,temperature-threshold-set = <1>. No io-channels.', 'RAW', B + ':4673-4680', 'C02'],
 ['T.02', 'No thermal zone uses pm6125_tz (phandle 0x22b).', 'RAW (absence)', 'grep -n "thermal-sensors = <0x22b" ' + B + ' exit 1 (ABS.out A05)', 'A05'],
 ['T.03', 'The zone pm6125-tz (label pm6125_temp_alarm) uses thermal-sensors = <0x23 0x06>. Phandle 0x23 is tsens0 (tsens@4410000, "qcom,sm6150-tsens"). The zone reads TSENS sensor 6, not the PMIC temp alarm.', 'RAW', B + ':791-795, 2968-2976', 'C03 C05'],
 ['T.04', 'pm6125-tz trips: trip0 95000 passive, trip1 120000 passive, trip2 145000 passive, hysteresis 0; governor step_wise; polling 0; wake-capable-sensor.', 'RAW', B + ':791-821', 'C03'],
 ['T.05', 'ov2 fragment@0 adds cooling maps to pm6125-tz: trip0 -> CPU0..CPU7 with <0xfffffffd 0xfffffffd>; trip1 -> CPU1..CPU7 with <0xfffffffe 0xfffffffe>. CPU0 has no trip1 map.', 'RAW', O + ':10-96', 'C04'],
 ['T.06', 'Driver qpnp_tm_probe reads qcom,temperature-threshold-set, requests IRQ, runs qpnp_tm_init (register writes), then calls devm_thermal_zone_of_sensor_register; on failure it prints "failed to register sensor" and the probe fails.', 'RAW', V + ' qpnp_tm_probe VA ffffff8008c4d5a8-ffffff8008c4d7bc (file off 0xbcd7e8-0xbcd9fc)', 'V10'],
 ['T.07', 'Runtime: device 1c40000.qcom,spmi:qcom,pm6125@0:qcom,temp-alarm@2400 has no driver (drv= empty). No temp-alarm IRQ in /proc/interrupts.', 'RUNTIME', H + '/25_platform_devices.txt:38; grep -a on 24_interrupts.txt/26_bound_drivers.txt (ABS.out A06b)', 'A06b'],
 ['T.08', 'The temp-alarm probe fails at sensor registration because no zone references it. The HW init in qpnp_tm_init runs before that failure, so the HW thresholds stay set.', 'INFERENCE (basis T.02, T.06, T.07)', 'T.02; T.06; T.07', 'V10 A05 A06b'],
 ['T.09', 'Threshold maps in vmlinux (mC, stage1/2/3): gen1 set0 105/125/145, set1 110/130/150, set2 115/135/155, set3 120/140/160; gen2 set0 90/110/140, set1 95/115/145, set2 100/120/150, set3 105/125/155. gen2 is used when subtype = 9 and dig_major != 0.', 'RAW', V + ' temp_map_gen2_v1 VA ffffff8009605f48 (file off 0x1586188), temp_map_gen1 VA ffffff8009605fa8 (file off 0x15861e8); map select VA ffffff8008c4d70c (file off 0xbcd94c)', 'V10'],
 ['T.10', 'The PM6125 temp-alarm subtype and dig_major on the GT6 unit; therefore the active threshold map (gen1 set1 or gen2 set1).', 'UNKNOWN', 'no register dump in scope', '-'],
 ['T.11', 'Upstream pm6125.dtsi has pm6125_temp: temp-alarm@2400 with io-channels = <&pm6125_adc ADC5_DIE_TEMP>, io-channel-names "thermal", and zone pm6125-thermal (polling-delay-passive 100; trips 95000 passive, 115000 hot, 145000 critical). No change is necessary for 6.18.', 'DOC', A + 'arch/arm64/boot/dts/qcom/pm6125.dtsi:10-37, 70-77', 'U00'],
 ['T.12', 'Upstream qcom-spmi-temp-alarm gets the "thermal" IIO channel (die temp) and matches "qcom,spmi-temp-alarm".', 'DOC', A + 'drivers/thermal/qcom/qcom-spmi-temp-alarm.c:789, 890', 'U00'],
 ['T.13', 'Name conflict for step 7: stock "pm6125-tz" is a TSENS sensor 6 zone; upstream "pm6125-thermal" is the PMIC temp-alarm zone. They are different sensors.', 'INFERENCE (basis T.03, T.11)', 'T.03; T.11', 'C03 U00'],
])

# ---------------- runtime_values.tsv
rh = ['id', 'sensor / zone', 'value (mC unless noted)', 'capture', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'evidence', 'command id']
w('runtime_values.tsv', rh, [
 ['RV.00', 'capture time stamps', 'hwscan: device clock 2026-01-22T01:37:04Z (21_thermal_sensors.txt:2); gap: host_utc 2026-12-13T02:37:15Z (05_thermal.txt:1)', 'both', 'RUNTIME (provenance UNVERIFIED)', H + '/21_thermal_sensors.txt:2; ' + G + ':1', 'R01 R02'],
 ['RV.01', 'pm6125-tz (TSENS sensor 6)', '40600', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:3', 'R01'],
 ['RV.02', 'pm6125-tz (TSENS sensor 6)', '30600; trips 95000/120000/145000 passive', 'gap', 'RUNTIME', G + ':3-6', 'R02'],
 ['RV.03', 'rf-pa0-therm-adc (0x4d)', '33823', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:4', 'R01'],
 ['RV.04', 'rf-pa0-therm-adc (0x4d)', '24247; trip 125000 passive', 'gap', 'RUNTIME', G + ':7-8', 'R02'],
 ['RV.05', 'quiet-therm-adc (0x4e)', '34904', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:15', 'R01'],
 ['RV.06', 'quiet-therm-adc (0x4e)', '25182; trip 125000 passive', 'gap', 'RUNTIME', G + ':49-50', 'R02'],
 ['RV.07', 'xo-therm-adc (0x4c)', '34745', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:26', 'R01'],
 ['RV.08', 'xo-therm-adc (0x4c)', '25113; trip 125000 passive', 'gap', 'RUNTIME', G + ':74-75', 'R02'],
 ['RV.09', 'camera-ftherm-adc (0x52)', '119528', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:37', 'R01'],
 ['RV.10', 'camera-ftherm-adc (0x52)', '119420; trip 125000 passive', 'gap', 'RUNTIME', G + ':96-97', 'R02'],
 ['RV.11', 'emmc-ufs-therm-adc (0x54)', '34962', 'hwscan', 'RUNTIME', H + '/21_thermal_sensors.txt:45', 'R01'],
 ['RV.12', 'emmc-ufs-therm-adc (0x54)', '25536; trip 125000 passive', 'gap', 'RUNTIME', G + ':114-115', 'R02'],
 ['RV.13', 'camera-ftherm-adc input voltage', 'approximately 53.8 mV for 119528 mC (LUT points 62000 uV/115000 and 53000 uV/120000, linear)', 'hwscan', 'CALC', 'RV.09; work_p06/out/A05_lut_1875.out', 'V08'],
 ['RV.14', 'camera-ftherm-adc thermistor resistance', 'approximately 3.0 kOhm (100 kOhm pull-up, ratiometric to 1.875 V: 100k*0.0538/(1.875-0.0538))', 'hwscan', 'CALC', 'RV.13', 'V08'],
 ['RV.15', 'camera-ftherm-adc meaning', 'The input is near 0 V at both captures. The reading does not follow the other 4 thermistors (25-35 C). The pin state is not a 100 kOhm NTC at board temperature. An open input would read -40 C, not 119 C.', 'both', 'INFERENCE (basis RV.09-RV.14, LUT direction C.15; camera_therm_default has no pins, ' + B + ':4730-4735)', 'RV.09-RV.14', 'R01 R02 V08'],
 ['RV.16', 'ADC voltage channels (vph_pwr, vcoin, ref_gnd, vref_1p25, die_temp, 0x95, 0x18)', 'not captured', '-', 'UNKNOWN (NOT RUN: no in_voltage/in_temp read in the captures)', 'grep -n "in_voltage\\|in_temp\\|_raw\\|_input" ' + H + '/21_thermal_sensors.txt exit 1 (ABS.out A11)', 'A11'],
 ['RV.17', 'IRQ counts', 'pm-adc5 838 (CPU0); thr-int-en 0; apps_wdog_bark 0; tsens-upper-lower 0; tsens-critical 0', 'hwscan', 'RUNTIME', H + '/24_interrupts.txt:8-9,14,27-28', 'R03'],
 ['RV.18', 'cpufreq cooling devices', 'thermal-cpufreq-0..7 cur 0 max 8; thermal-devfreq-0 max 6; modem_pa max 3; modem_proc max 3; cdsp max 10', 'gap', 'RUNTIME', G + ':133-154', 'R02'],
])

# ---------------- upstream_618.tsv
uh = ['id', 'kind (HAVE/MISSING/ADD/LINE)', 'target', 'content', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'evidence', 'command id']
P = 'arch/arm64/boot/dts/qcom/pm6125.dtsi'
S = 'arch/arm64/boot/dts/qcom/sm6125.dtsi'
BD = '<GT6 board dts>'
up = [
 ['U.01', 'HAVE', P, 'pm6125_adc adc@3100 "qcom,spmi-adc5" with channels 0x00, 0x01, 0x06, 0x83, 0x85, 0x4c (same pre-scaling, settle and ratiometric as stock).', 'DOC', A + P + ':79-124', 'U00'],
 ['U.02', 'HAVE', P, 'pm6125_adc_tm adc-tm@3500 "qcom,spmi-adc-tm5", IRQ <0 0x35 0 EDGE_RISING>, #thermal-sensor-cells 1, status disabled, no channels.', 'DOC', A + P + ':126-134', 'U00'],
 ['U.03', 'HAVE', P, 'pm6125_temp temp-alarm@2400 with die-temp IIO channel and zone pm6125-thermal (95000 passive, 115000 hot, 145000 critical).', 'DOC', A + P + ':10-37, 70-77', 'U00'],
 ['U.04', 'HAVE', 'drivers', 'qcom-spmi-adc5.c (match "qcom,spmi-adc5"), qcom-spmi-adc-tm5.c (match "qcom,spmi-adc-tm5"), qcom-spmi-temp-alarm.c, qcom-wdt.c (match "qcom,kpss-wdt"). Kconfig: QCOM_SPMI_ADC5, QCOM_SPMI_ADC_TM5, QCOM_SPMI_TEMP_ALARM, QCOM_WDT, QCOM_TSENS.', 'DOC', A + 'drivers/iio/adc/qcom-spmi-adc5.c:808; drivers/thermal/qcom/qcom-spmi-adc-tm5.c:1046; drivers/thermal/qcom/qcom-spmi-temp-alarm.c:890; drivers/watchdog/qcom-wdt.c:334; drivers/iio/adc/Kconfig:1305; drivers/thermal/qcom/Kconfig:2,13,24; drivers/watchdog/Kconfig:884', 'U00 U01'],
 ['U.05', 'MISSING', S, 'No watchdog node, no tsens node, no thermal-zones in sm6125.dtsi.', 'DOC (absence)', 'ABS.out A02, A12', 'A02 A12'],
 ['U.06', 'MISSING', 'Documentation/devicetree/bindings/watchdog/qcom-wdt.yaml', 'No qcom,apss-wdt-sm6125 enum entry.', 'DOC (absence)', 'ABS.out A03', 'A03'],
 ['U.07', 'MISSING', 'drivers/iio/adc/qcom-spmi-adc5.c', 'No adc5_chans_pmic entry for ADC5_GPIO4_DIV3 (0x95) or ADC5_GPIO7 (0x18).', 'DOC (absence)', 'ABS.out A08', 'A08'],
 ['U.08', 'MISSING', P + ' / any', 'No node for the stock adc_tm@3400 ("qcom,adc-tm5-iio"). Not necessary: adc-tm@3500 has 8 channels.', 'DOC + INFERENCE (basis Z.10)', 'ABS.out A10; adc_thermal_zones.tsv Z.10', 'A10'],
 ['U.09', 'ADD', 'Documentation/devicetree/bindings/watchdog/qcom-wdt.yaml', 'Add "- qcom,apss-wdt-sm6125" after line 41 ("- qcom,apss-wdt-sm6115").', 'INFERENCE (basis U.06, binding list at :16-46)', A + 'Documentation/devicetree/bindings/watchdog/qcom-wdt.yaml:41', 'U00'],
 ['U.10', 'ADD', S, 'Watchdog node: insert in /soc after apps_smmu and before apcs_glb: mailbox@f111000 (address order).', 'INFERENCE (basis W.01-W.04, W.19-W.23; ' + A + S + ':1516)', 'watchdog.tsv', 'C01 U00'],
 ['U.10a', 'LINE', S, 'watchdog@f017000 {', 'RAW (address) + DOC (format)', B + ':3711-3715', 'C01'],
 ['U.10b', 'LINE', S, '    compatible = "qcom,apss-wdt-sm6125", "qcom,kpss-wdt";', 'INFERENCE (needs U.09)', 'U.09', '-'],
 ['U.10c', 'LINE', S, '    reg = <0x0f017000 0x1000>;', 'RAW', B + ':3713', 'C01'],
 ['U.10d', 'LINE', S, '    clocks = <&sleep_clk>;', 'DOC', A + S + ':29-34; binding required clocks ' + A + 'Documentation/devicetree/bindings/watchdog/qcom-wdt.yaml:84-87', 'U00'],
 ['U.10e', 'LINE', S, '    interrupts = <GIC_SPI 3 IRQ_TYPE_EDGE_RISING>,', 'RAW (SPI 3) + RUNTIME (Edge)', B + ':3715; ' + H + '/24_interrupts.txt:14', 'C01 R03'],
 ['U.10f', 'LINE', S, '                 <GIC_SPI 4 IRQ_TYPE_EDGE_RISING>;', 'RAW (SPI 4) + INFERENCE (trigger type, see W.25)', B + ':3715', 'C01'],
 ['U.10g', 'LINE', S, '};', '-', '-', '-'],
 ['U.11', 'ADD', BD, 'ADC channels for the 4 board thermistors and the 0x95 input. Use node names channel@<reg>.', 'INFERENCE (basis adc_channels.tsv C.08-C.12; format ' + A + 'arch/arm64/boot/dts/qcom/sm6125-xiaomi-laurel-sprout.dts:131-166)', 'adc_channels.tsv', 'C02 U00'],
 ['U.11a', 'LINE', BD, '&pm6125_adc {', '-', '-', '-'],
 ['U.11b', 'LINE', BD, '    pinctrl-names = "default";', 'RAW', B + ':4556', 'C02'],
 ['U.11c', 'LINE', BD, '    pinctrl-0 = <&emmc_ufs_therm_default>;', 'RAW (stock pinctrl-0 has camera_therm_default with no pins and emmc_therm_default gpio6)', B + ':4557, 4730-4743', 'C02'],
 ['U.11d', 'LINE', BD, '    channel@4d { reg = <ADC5_AMUX_THM1_100K_PU>; qcom,ratiometric; qcom,hw-settle-time = <200>; qcom,pre-scaling = <1 1>; label = "rf_pa0_therm"; };', 'RAW', B + ':4604-4610', 'C02'],
 ['U.11e', 'LINE', BD, '    channel@4e { reg = <ADC5_AMUX_THM2_100K_PU>; qcom,ratiometric; qcom,hw-settle-time = <200>; qcom,pre-scaling = <1 1>; label = "quiet_therm"; };', 'RAW', B + ':4612-4618', 'C02'],
 ['U.11f', 'LINE', BD, '    channel@52 { reg = <ADC5_GPIO1_100K_PU>; qcom,ratiometric; qcom,hw-settle-time = <200>; qcom,pre-scaling = <1 1>; label = "camera_flash_therm"; };', 'RAW', B + ':4620-4626', 'C02'],
 ['U.11g', 'LINE', BD, '    channel@54 { reg = <ADC5_GPIO3_100K_PU>; qcom,ratiometric; qcom,hw-settle-time = <200>; qcom,pre-scaling = <1 1>; label = "emmc_ufs_therm"; };', 'RAW', B + ':4628-4634', 'C02'],
 ['U.11h', 'LINE', BD, '    channel@95 { reg = <ADC5_GPIO4_DIV3>; qcom,hw-settle-time = <200>; qcom,pre-scaling = <1 3>; label = "spmi_gpio_vadc_3"; };', 'RAW (needs U.14 to be readable)', O + ':5534-5539', 'C04'],
 ['U.11i', 'LINE', BD, '};', '-', '-', '-'],
 ['U.12', 'ADD', BD, 'Do not add channel 0x18 (vadc_pm_gpio7): the stock kernel has no table entry for it, so the stock channel is not readable, and no consumer exists.', 'INFERENCE (basis C.07, ABS.out A09)', 'adc_channels.tsv C.07', 'V04 A09'],
 ['U.13a', 'LINE', BD, '&pm6125_gpios { emmc_ufs_therm_default: emmc-ufs-therm-default-state { pins = "gpio6"; function = PMIC_GPIO_FUNC_NORMAL; bias-high-impedance; }; };', 'RAW (pins, bias) + DOC (function line, laurel-sprout format)', B + ':4737-4743; ' + A + 'arch/arm64/boot/dts/qcom/sm6125-xiaomi-laurel-sprout.dts:200-204', 'C02 U00'],
 ['U.13b', 'LINE', BD, 'No pinctrl state for the camera_flash_therm input: the stock state camera_therm_default has no pins property. Upstream boards use PMIC gpio3 for this input; the GT6 pin is UNKNOWN.', 'RAW + DOC + UNKNOWN', B + ':4730-4735; ' + A + 'arch/arm64/boot/dts/qcom/sm6125-xiaomi-laurel-sprout.dts:194-198', 'C02 U00'],
 ['U.14', 'ADD', 'drivers/iio/adc/qcom-spmi-adc5.c', 'Line in adc5_chans_pmic[]: [ADC5_GPIO4_DIV3] = ADC5_CHAN_VOLT("gpio4_div3", 1, SCALE_HW_CALIB_DEFAULT) — only when a consumer must read 0x95. Prescale index 1 = 1/3 (same as vph_pwr).', 'INFERENCE (basis C.12; ' + ADC + ':525-526)', 'adc_channels.tsv C.12', 'V04 U00'],
 ['U.15', 'ADD', BD, 'adc-tm channels (all on adc-tm@3500).', 'INFERENCE (basis Z.10)', 'adc_thermal_zones.tsv', 'C02 U00'],
 ['U.15a', 'LINE', BD, '&pm6125_adc_tm {', '-', '-', '-'],
 ['U.15b', 'LINE', BD, '    status = "okay";', 'DOC', A + P + ':133', 'U00'],
 ['U.15c', 'LINE', BD, '    rf-pa0-therm@0 { reg = <0>; io-channels = <&pm6125_adc ADC5_AMUX_THM1_100K_PU>; qcom,ratiometric; qcom,hw-settle-time-us = <200>; };', 'RAW (channel, settle) + DOC (property names)', B + ':4648-4652; ' + A + 'drivers/thermal/qcom/qcom-spmi-adc-tm5.c:808, 850, 863', 'C02 U00'],
 ['U.15d', 'LINE', BD, '    quiet-therm@1 { reg = <1>; io-channels = <&pm6125_adc ADC5_AMUX_THM2_100K_PU>; qcom,ratiometric; qcom,hw-settle-time-us = <200>; };', 'RAW + DOC', B + ':4654-4658', 'C02'],
 ['U.15e', 'LINE', BD, '    xo-therm@2 { reg = <2>; io-channels = <&pm6125_adc ADC5_XO_THERM_100K_PU>; qcom,ratiometric; qcom,hw-settle-time-us = <200>; };', 'RAW + DOC', B + ':4660-4664', 'C02'],
 ['U.15f', 'LINE', BD, '    cam-flash-therm@3 { reg = <3>; io-channels = <&pm6125_adc ADC5_GPIO1_100K_PU>; qcom,ratiometric; qcom,hw-settle-time-us = <200>; };', 'RAW (stock adc_tm@3400 child) + INFERENCE (move to @3500)', B + ':4774-4778', 'C02'],
 ['U.15g', 'LINE', BD, '    emmc-ufs-therm@4 { reg = <4>; io-channels = <&pm6125_adc ADC5_GPIO3_100K_PU>; qcom,ratiometric; qcom,hw-settle-time-us = <200>; };', 'RAW + INFERENCE (move to @3500)', B + ':4780-4784', 'C02'],
 ['U.15h', 'LINE', BD, '};', '-', '-', '-'],
 ['U.16', 'ADD', BD, 'Thermal zones. Zone names must match ^[a-zA-Z][a-zA-Z0-9-]{1,10}-thermal$, so camera-ftherm-adc and emmc-ufs-therm-adc get new names.', 'DOC', A + 'Documentation/devicetree/bindings/thermal/thermal-zones.yaml:55', 'U00'],
 ['U.16a', 'LINE', BD, 'thermal-zones { rf-pa0-thermal { thermal-sensors = <&pm6125_adc_tm 0>; trips { active-config0 { temperature = <125000>; hysteresis = <1000>; type = "passive"; }; }; };', 'RAW (trip values, stock type passive)', B + ':823-838', 'C03'],
 ['U.16b', 'LINE', BD, '    quiet-thermal { thermal-sensors = <&pm6125_adc_tm 1>; trips { active-config0 { temperature = <125000>; hysteresis = <1000>; type = "passive"; }; }; };', 'RAW', B + ':840-855', 'C03'],
 ['U.16c', 'LINE', BD, '    xo-thermal { thermal-sensors = <&pm6125_adc_tm 2>; trips { active-config0 { temperature = <125000>; hysteresis = <1000>; type = "passive"; }; }; };', 'RAW', B + ':857-872', 'C03'],
 ['U.16d', 'LINE', BD, '    cam-flash-thermal { thermal-sensors = <&pm6125_adc_tm 3>; trips { active-config0 { temperature = <125000>; hysteresis = <1000>; type = "passive"; }; }; };', 'RAW + CAUTION (RV.09: 119.5 C at idle; do not use type critical)', B + ':874-889; runtime_values.tsv RV.09-RV.15', 'C03 R01'],
 ['U.16e', 'LINE', BD, '    emmc-ufs-thermal { thermal-sensors = <&pm6125_adc_tm 4>; trips { active-config0 { temperature = <125000>; hysteresis = <1000>; type = "passive"; }; }; }; };', 'RAW', B + ':891-906', 'C03'],
 ['U.17', 'MISSING', 'stock-only behaviour', 'Stock zone properties thermal-governor, wake-capable-sensor and polling-delay 5000 have no upstream DT equivalent in these zones; upstream adc-tm5 uses threshold IRQs.', 'RAW + INFERENCE (basis U.02, Z.10)', B + ':823-906', 'C03'],
 ['U.18', 'HAVE', 'kernel config 6.18', 'Needed symbols: CONFIG_WATCHDOG, CONFIG_QCOM_WDT, CONFIG_QCOM_SPMI_ADC5, CONFIG_QCOM_SPMI_ADC_TM5, CONFIG_QCOM_SPMI_TEMP_ALARM.', 'DOC + INFERENCE (basis U.04)', 'U.04', 'U01'],
]
w('upstream_618.tsv', uh, up)

# ---------------- feeds_next_items.tsv
fh = ['id', 'next step', 'item', 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)', 'evidence', 'command id']
w('feeds_next_items.tsv', fh, [
 ['F.01', 'step 7 tsens', 'Stock zone pm6125-tz reads TSENS0 sensor 6 (not the PMIC). Trips 95000/120000/145000 passive, step_wise. Port it as a TSENS sensor 6 zone, not as a temp-alarm zone.', 'RAW', B + ':791-821, 2968-2976; temp_alarm.tsv T.03-T.05', 'C03 C05'],
 ['F.02', 'step 7 cpufreq cooling', 'Stock thermal bind arithmetic: upper/lower 0xffffffff -> max_state (upper) or 0 (lower); value >= 0xfffffffe - max_state -> max_state + value - 0xfffffffe. So 0xfffffffe = max_state, 0xfffffffd = max_state - 1, 0xfffffff9 = max - 5, 0xfffffff8 = max - 6, 0xfffffffb = max - 3.', 'RAW + CALC', V + ' thermal_zone_bind_cooling_device VA ffffff8008c44bc4-ffffff8008c44c24 (file off 0xbc4e04-0xbc4e64); work_p06/out/V_tz_bind.dis', 'V12'],
 ['F.03', 'step 7 cpufreq cooling', 'pm6125-tz maps (ov2): trip0 95 C -> CPU0..CPU7 at max_state-1; trip1 120 C -> CPU1..CPU7 at max_state. Runtime max_state = 8 for each thermal-cpufreq-N, so trip0 = state 7 and trip1 = state 8.', 'RAW + RUNTIME + CALC', O + ':10-96; ' + G + ':134,145,148-153', 'C04 R02 V12'],
 ['F.04', 'step 7 skin/cpufreq', 'quiet-therm-step (skin zone with CPU/GPU/modem/CDSP maps on ADC 0x4e) is disabled by ov2 fragment@14 and absent at runtime. Do not port its cooling maps for GT6.', 'RAW + RUNTIME', O + ':5543-5551; ABS.out A14', 'C04 A14'],
 ['F.05', 'step 7 thermal', 'The 5 ADC zones have no cooling maps and use the user_space governor in stock. They do not drive cpufreq.', 'RAW', B + ':823-906', 'C03'],
 ['F.06', 'step 7 thermal (CAUTION)', 'camera-ftherm-adc reads 119.4-119.5 C at both captures. A "critical" trip at 125000 (as in upstream laurel-sprout/pdx201) gives only about 5.5 C margin and can cause an orderly shutdown on a false reading.', 'RUNTIME + CALC + DOC', 'runtime_values.tsv RV.09-RV.15; ' + A + 'arch/arm64/boot/dts/qcom/sm6125-xiaomi-laurel-sprout.dts:86-96', 'R01 R02 U00'],
 ['F.07', 'step 7 thermal', 'Upstream pm6125-thermal (temp-alarm + die temp) exists in pm6125.dtsi. Stock has no working temp-alarm zone (probe fails). Upstream zone has no cooling maps.', 'DOC + RUNTIME', 'temp_alarm.tsv T.07, T.11', 'A06b U00'],
 ['F.08', 'step 7 tsens', 'Upstream sm6125.dtsi has no tsens node and no thermal-zones. Step 7 must add them (stock tsens0 at 0x4410000, "qcom,sm6150-tsens", IRQs SPI 275 and SPI 190).', 'DOC (absence) + RAW', 'ABS.out A12; ' + B + ':2968-2976', 'A12 C05'],
 ['F.09', 'step 7 thermal', 'Runtime has zone lmh-dcvs-00 (75000, trip 95000). This is an LMh zone, not ADC. Lead only for step 7.', 'RUNTIME', H + '/21_thermal_sensors.txt:21; ' + G + ':55-56', 'R01 R02'],
 ['F.10', 'battery / charger', 'None. The DTs have no bat_therm, batt_therm, chg_temp, qpnp-qg or qpnp-smb5 node. Kernel config still has CONFIG_QPNP_QG=y and CONFIG_QPNP_SMB5=y (no DT user).', 'RAW (absence) + RAW', 'ABS.out A07; ' + KC + ':2641, 2645', 'A07 C06'],
 ['F.11', 'display', 'No display thermistor ADC channel. Display temperature zones in stock are TSENS (display-usr, display-step, display-lowf).', 'RAW (absence) + RUNTIME', 'ABS.out A07; ' + H + '/21_thermal_sensors.txt:14,36,44', 'A07 R01'],
 ['F.12', 'camera', 'One camera thermistor input: camera_flash_therm, ADC 0x52 (ADC5_GPIO1_100K_PU), zone camera-ftherm-adc. Stock pinctrl state has no pins; runtime value is abnormal (F.06).', 'RAW + RUNTIME', B + ':4620-4626, 4730-4735, 874-889', 'C02 C03 R01'],
 ['F.13', 'storage', 'emmc_ufs_therm, ADC 0x54 (ADC5_GPIO3_100K_PU), PMIC gpio6 high-Z, zone emmc-ufs-therm-adc.', 'RAW', B + ':4628-4634, 4737-4743, 891-906', 'C02 C03'],
 ['F.14', 'kernel config / userspace', 'Stock WDT runs in suspend (wakeup-enable) and is petted by a kernel thread every 9.36 s. Upstream qcom-wdt needs a userspace pet (or watchdog core handling when the HW runs at boot) and default timeout 30 s.', 'RAW + DOC', 'watchdog.tsv W.03, W.12, W.14, W.20; ' + A + 'drivers/watchdog/qcom-wdt.c:284-297', 'V01 V03 U00'],
 ['F.15', 'step 7 cpufreq', 'Unknown input 0x95 (spmi_gpio_vadc_3, 1/3 divider voltage) has no in-kernel consumer in stock. Its user and meaning are UNKNOWN.', 'RAW (absence) + UNKNOWN', 'work_p06/out/A07_string_xrefs.out (only adc_chans_pmic5 points to the string); A08_adrp_spmi_gpio_vadc_3.out (0 code refs)', 'V11'],
])

# ---------------- method.tsv
mh = ['command id', 'command', 'exit code', 'output path', 'note']
WP = 'work_p06'
w('method.tsv', mh, [
 ['KEY', 'path roots', '-', '-', 're_drivers/... and captures/... are relative to /Volumes/stuff/projects/GT6_capture_20261209. work_p06/... is relative to <SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/. Scripts in work_p06/bin (kdis.py, kv.py, dtsparse.py, adrpscan2.py copied from work_p05; adcchans.py, gen_tables.py new). All Python ran with python3 -I.'],
 ['KEY', 'labels', '-', '-', 'RAW = DT, config or vmlinux opened by this agent. RUNTIME = capture under captures/ (provenance UNVERIFIED). DOC = pristine ACK 6.18 tree, git 58e1a36bc54cdd07a88ad6196c92340ba2797a9f, read with limactl shell gt6-dev git show HEAD:<path> (the work tree has local edits; HEAD only). CALC = arithmetic. INFERENCE gives its basis. UNKNOWN = no evidence.'],
 ['KEY', 'input hashes', '-', '-', 'vmlinux54.elf 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04; kallsyms_54.map b7940a4f30b565f107f9ef64701077925fbb9eb71fc0e4ea68ec598dbad1b7dd; ov2.dts 522b373dd0fe8c4f195a091711aee910b6d49e035a9fc617943f5b873050dc9c; base_dtb0.dts d4c61006b64a2220406d4d3bbf0dcc422903f143c3fedac873633b9d186ce2d3; kernel_54.config fa6dbf8e167cb969535f1f889e56268d2665f79f75de2784f00bfefa37b52e63 (re_drivers/inputs/SHA256SUMS.tsv). Upstream exports: work_p06/ack/SHA256SUMS.tsv.'],
 ['KEY', 'vmlinux offsets', '-', '-', 'File offsets come from the ELF program headers (kv.v2o). For .text and .rodata, offset = VA - 0xffffff800807fdc0. For .data (WDT_HZ, adc_tm_ops, .compoundliteral) the delta is different; use the listed offset. Pointer tables use .rela.dyn R_AARCH64_RELATIVE addends (kv.ptr). List: work_p06/out/V00_offsets.out.'],
 ['C01', 'grep -n "msm-watchdog\\|qcom,wdt\\|kpss-wdt\\|qcom,bark-time\\|qcom,pet-time\\|qcom,ipi-ping\\|qcom,wakeup-enable\\|qcom,scandump" base_dtb0.dts ov2.dts; sed -n 3705,3725p base_dtb0.dts', '0', 'console', 'watchdog node lines 3711-3721'],
 ['C02', 'grep -n "spmi-adc5\\|adc-tm\\|adc_tm\\|vadc\\|spmi-temp-alarm\\|io-channels\\|thermal-sensors" base_dtb0.dts; sed -n 4520,4800p base_dtb0.dts; awk line list 4546-4790', '0', 'console', 'ADC, ADC-TM, temp-alarm, PMIC GPIO pinctrl nodes'],
 ['C03', 'sed -n 788,915p base_dtb0.dts; sed -n 2760,2960p base_dtb0.dts; grep -n "thermal-sensors = <0x24\\|<0x25\\|<0x22b" base_dtb0.dts', '0', 'console', 'thermal zones on ADC-TM and pm6125-tz'],
 ['C04', 'sed -n 1,130p ov2.dts; sed -n 5520,5560p ov2.dts; grep -n "fragment@" ov2.dts', '0', 'console', 'ov2 fragment@0 (pm6125-tz maps), @13 (chan 0x95), @14 (quiet-therm-step disabled)'],
 ['C05', 'for p in 0x0a..0x11 0x18 0x28 0x29 0x2a 0x23: grep -n "phandle = <p>;" base_dtb0.dts + awk parent node', '0', 'console', 'cooling and sensor phandle resolution'],
 ['C06', 'grep -n "WATCHDOG\\|WDOG\\|ADC\\|THERM\\|SPMI_TEMP\\|VADC\\|QPNP" kernel_54.config', '0', 'console', 'config lines'],
 ['R01', 'cat -n captures/aucar_runtime/field_20261213_hwscan/hwscan/21_thermal_sensors.txt', '0', 'console', 'zone temps and IIO name'],
 ['R02', 'cat -n captures/aucar_runtime/field_20261212_gap/05_thermal.txt', '0', 'console', 'zone temps, trips, cooling devices'],
 ['R03', 'grep -n -i "wdog\\|watchdog\\|bark\\|adc\\|eoc\\|thr\\|temp\\|alarm\\|tsens\\|spmi\\|pm6125" .../24_interrupts.txt', '0', 'console', '-'],
 ['R04', 'sed -n 120,160p .../26_bound_drivers.txt', '0', 'console', 'bound drivers'],
 ['R05', 'cat -n .../07_spmi_pmic.txt; grep -a -n 0f017000 .../04_memory.txt', '0', 'console', 'SPMI devices, iomem'],
 ['V01', 'python3 -I work_p06/bin/kdis.py vmlinux54.elf kallsyms_54.map <VA> <len> for msm_trigger_wdog_bite ffffff80085e3178 0x1d0, msm_watchdog_probe ffffff80085e3368 0xbf0, suspend/resume ffffff80085e46c0 0x1b0, wdog_bark_handler ffffff80085e4058 0xe8, wdog_disable ffffff80085e4498 0x100, keep_alive_response ffffff80085e4000 0x48', '0 (each)', 'work_p06/out/V_wdt_{trigger_bite,probe,suspend_resume,bark_handler,wdog_disable,keep_alive}.dis', '-'],
 ['V02', 'python3 -I -c (kv.u32 at ffffff800a0adfe0)', '0', 'console', 'WDT_HZ = 32765'],
 ['V03', 'python3 -I work_p06/bin/kdis.py ... ffffff80091ed530 0x400', '0', 'work_p06/out/V_wdt_kthread.dis', 'watchdog_kthread'],
 ['V04', 'python3 -I work_p06/bin/adcchans.py work_p06/bin ffffff8009637f80 192 32; python3 -I -c (raw entry 0x18)', '0', 'work_p06/out/A01_adc_chans_pmic5.out', 'struct adc5_channels {name ptr, prescale idx, type, info_mask, scale_fn}, 32 bytes'],
 ['V05', 'python3 -I -c (adc_match_table of_device_id stride 0xc8, compatible +0x40, data +0xc0; data_pmic5 fields; compoundliterals)', '0', 'work_p06/out/A02_adc_match_table.out, A03_adc_pmic5_tables.out', '-'],
 ['V06', 'python3 -I work_p06/bin/kdis.py ... ffffff8008e8f7a0 0x870', '0', 'work_p06/out/V_adc_probe.dis', 'adc_probe channel parse'],
 ['V07', 'python3 -I work_p06/bin/kdis.py ... ffffff8008e8f1a0 0x538; python3 -I -c (jump table bytes at ffffff8009636f95)', '0', 'work_p06/out/V_vadc_hw_scale.dis, A04_hw_scale_jumptable.out', 'scale cases 5-15'],
 ['V08', 'python3 -I -c (dump 34 x {s32,s32} at ffffff80096370b0 and ffffff8009607ba8); python3 -I -c (compare with upstream qcom-vadc-common.c:66-101)', '0', 'work_p06/out/A05_lut_1875.out, U01_upstream_lut.out, U02_lut_compare.out', 'first compare attempt failed with ValueError (parse); the second parse with regex ran with exit 0'],
 ['V09', 'python3 -I -c (adc_tm_match_table, qpnp_tm_match_table); python3 -I work_p06/bin/kdis.py ... ffffff8008c52960 0x8c8; python3 -I -c (adc_tm_ops, adc_tm_ops_iio)', '0', 'work_p06/out/A06_adc_tm_match.out, V_adc_tm_probe.dis', '-'],
 ['V10', 'python3 -I work_p06/bin/kdis.py ... ffffff8008c4d5a8 0x2e0 and ffffff8008c4d8b0 0x128; python3 -I -c (temp_map_gen2_v1, temp_map_gen1)', '0', 'work_p06/out/V_qpnp_tm_probe.dis, V_qpnp_tm_init.dis', '-'],
 ['V11', 'strings -t x vmlinux54.elf | grep -i "gpio_vadc\\|vadc_pm_gpio\\|camera_flash_therm\\|emmc_ufs_therm\\|quiet_therm\\|rf_pa0\\|xo_therm"; python3 -I -c (rela xrefs); python3 -I work_p06/bin/adrpscan2.py vmlinux54.elf kallsyms_54.map ffffff8009abc000 ffffff8009abc756 ffffff8009abc767', '0; 0; 0', 'work_p06/out/A07_string_xrefs.out, A08_adrp_spmi_gpio_vadc_3.out', 'only xo_therm and spmi_gpio_vadc_3 exist as strings; 0 code references to spmi_gpio_vadc_3'],
 ['V12', 'python3 -I work_p06/bin/kdis.py ... ffffff8008c44ad0 0x200', '0', 'work_p06/out/V_tz_bind.dis', 'thermal_zone_bind_cooling_device limits'],
 ['V13', 'python3 -I -c (kv.v2o for cited VAs)', '0', 'work_p06/out/V00_offsets.out', '-'],
 ['U00', 'limactl shell gt6-dev -- bash -lc "cd ~/kernel/trees/ack-6.18 && git show HEAD:<path>" for 16 files; git rev-parse HEAD', '0 (each)', 'work_p06/ack/*, work_p06/ack/SHA256SUMS.tsv', 'HEAD 58e1a36bc54cdd07a88ad6196c92340ba2797a9f; files: sm6125.dtsi, pm6125.dtsi, sm6125-sony-xperia-seine-pdx201.dts, sm6125-xiaomi-ginkgo.dts, sm6125-xiaomi-laurel-sprout.dts, qcom-spmi-adc5.c, qcom-vadc-common.c, qcom-vadc-common.h, qcom-spmi-adc-tm5.c, qcom-spmi-temp-alarm.c, qcom,spmi-vadc.h, qcom-wdt.c, qcom-wdt.yaml, qcom,spmi-vadc.yaml, qcom-spmi-adc-tm5.yaml, qcom,spmi-temp-alarm.yaml'],
 ['U01', 'limactl shell gt6-dev -- bash -lc "git show HEAD:Documentation/devicetree/bindings/thermal/thermal-zones.yaml | grep ...; git show HEAD:drivers/{iio/adc,thermal/qcom,watchdog}/Kconfig | grep config"', '0', 'console', 'thermal-zones.yaml:55 name pattern; Kconfig lines'],
 ['A01-A16', 'absence and check greps (commands, roots and exit codes in the output file)', 'see file', 'work_p06/out/ABS.out', 'A01 1, A02 1, A03 1, A04 1, A05 1, A06 0 (binary match only; superseded by A06b), A06b 0, A07 1, A08 1, A09 1, A10 1, A11 1, A12 1, A13 1, A14 1, A15 1, A16 0'],
 ['N01', 'zsh grep (ugrep) on 25_platform_devices.txt', '1', 'console', 'FAILED as a search: the file contains a non-text byte and ugrep skipped it. A06b with /usr/bin/grep -a replaces it.'],
 ['N02', 'zsh "for f in ...; set -- $f" loop for kdis.py', '1', 'console', 'FAILED: zsh did not split words. Re-run in bash -c (V01).'],
 ['NOTRUN', 'untrusted leads (docs/, hardware/, firmware/update13-2/extract/, /Volumes/stuff/cache/gt6/)', '-', '-', 'NOT RUN: not necessary for the claims in this step.'],
])
print('ok')
