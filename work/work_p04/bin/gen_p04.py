#!/usr/bin/env python3
# Writes the step-04 (touch) TSV tables. usage: python3 -I gen_p04.py OUTDIR
import os, sys

OUT = sys.argv[1]
V = "re_drivers/inputs/vmlinux54.elf (sha256 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04)"
OV2 = "re_drivers/inputs/ov2.dts (sha256 522b373dd0fe8c4f195a091711aee910b6d49e035a9fc617943f5b873050dc9c)"
BASE = "re_drivers/inputs/base_dtb0.dts (sha256 d4c61006b64a2220406d4d3bbf0dcc422903f143c3fedac873633b9d186ce2d3)"
T13 = "captures/aucar_runtime/field_20261213_touch"
ID05 = T13 + "/05_goodix_id.txt (sha256 6e2d39cf7be42e38787bd9e32242def85dd6f900f7b4aab0394b8f780c8337b9)"
DM01 = T13 + "/01_dmesg_touch.txt (sha256 13492a123c6d5a1d01c9773526a71dc5ba0aa53a2534b0a8a2a9dd4c31a2daaa)"
G16 = "captures/aucar_runtime/field_20261212_display/16_goodix.txt"
P02 = "captures/aucar_runtime/field_20261211_probe_02"
IRQ24 = "captures/aucar_runtime/field_20261213_hwscan/hwscan/24_interrupts.txt"
ACK = "ACK 6.18 (git 58e1a36bc54cdd07a88ad6196c92340ba2797a9f, 6.18.39) HEAD:"
GDX = ACK + "drivers/input/touchscreen/goodix.c"
GDH = ACK + "drivers/input/touchscreen/goodix.h"
GFW = ACK + "drivers/input/touchscreen/goodix_fwupload.c"
GYM = ACK + "Documentation/devicetree/bindings/input/touchscreen/goodix.yaml"
TSC = ACK + "drivers/input/touchscreen.c"
SM = ACK + "arch/arm64/boot/dts/qcom/sm6125.dtsi"
ZXC = "re_drivers/linux-6.18/drivers/input/misc/zxw-io.c"
DTSI = "re_drivers/linux-6.18/arch/arm64/boot/dts/qcom/gt6-zxw-io.dtsi"
ZRE = "re_drivers/kernel/zxw_io/zxw_io_reconstructed.c"
XCK = "re_drivers/linux-6.18/drivers/input/misc/runtime_crosscheck_touch.tsv"
CLAIM_HDR = ["id", "claim", "label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)", "evidence", "command id"]


def w(name, header, rows):
    with open(os.path.join(OUT, name), "w") as f:
        f.write("\t".join(header) + "\n")
        for r in rows:
            assert len(r) == len(header), (name, r[0], len(r), len(header))
            for c in r:
                assert "\t" not in c and "\n" not in c, (name, r[0])
            f.write("\t".join(r) + "\n")


# ---------------------------------------------------------------- stock_driver.tsv
stock = [
 ["S.01", "Driver: goodix_ts_driver (i2c_driver 0xffffff800a11eec8). probe = goodix_ts_probe 0xffffff8008a893a8, remove = goodix_ts_remove 0xffffff8008a89e08 (RELATIVE relocations at +0x10, +0x18). The only of_match entry is \"goodix,gt9xx\" (goodix_ts_dt_ids 0xffffff800a11efb0). goodix_ts_init 0xffffff8008a892b0 makes workqueue \"goodix_wq\" and calls i2c_register_driver. Version string \"V2.2<2014/01/14>\".", "RAW", V + " 0xffffff800a11eec8, 0xffffff800a11efb0, 0xffffff8008a892b0-0xffffff8008a89300, 0xffffff8008a893f8", "A03 A04 D01 X05"],
 ["S.02", "Probe gate on zxw_get_touch_type(): type 6 = virtual path (no I2C access; ranges from zxw_get_touch_width_height; return 0). Types 1, 4 and 101 continue. Type 4 needs client address 0x5d, else \"Touch Screen NOT KSW !!!\". Other types: \"Touch Screen Configed is NOT goodix!!!\", return 0. The unit has TouchType=1.", "RAW + RUNTIME", V + " 0xffffff8008a89414-0xffffff8008a89514, 0xffffff8008a898b4-0xffffff8008a898d0; " + DM01 + ":4", "D01 R02"],
 ["S.03", "DT properties read: tp-size (u32), touch-gpio (flags stored at ts+0xf8, number at ts+0xdc), reset-gpio (ts+0xe4), power-gpio (ts+0xe0), max-x, max-y. tp-size, max-x and max-y go to one stack word and are not kept: they are presence checks only (probe fails with -EINVAL when one is missing). ts+0xe0 (power-gpio) has no other access.", "RAW", V + " 0xffffff8008a895c4-0xffffff8008a8967c, 0xffffff8008a898e8-0xffffff8008a89914", "D01"],
 ["S.04", "GPIO setup: gpio_request(reset-gpio, \"GTP_RST_PORT\"), gpio_request(touch-gpio, \"GTP_INT_IRQ\"). Both lines go to input before the reset. No regulator call is in the driver code (0xffffff8008a88690-0xffffff8008a8d370).", "RAW", V + " 0xffffff8008a8969c-0xffffff8008a896f4; grep -ci regulator D01 output = 0", "D01"],
 ["S.05", "Power-on reset and address select gtp_reset_guitar(client, 20) 0xffffff8008a88be8, raw levels (gpiod_direction_output_raw, DT flags ignored): RST = (type==4); msleep(20); INT = (client->addr==0x14); msleep(2); RST = (type!=4); msleep(6); INT = 0; msleep(50); INT = input; msleep(10). For type 1 and address 0x14: RST low 20 ms, INT high, 2 ms, RST high, 6 ms, INT low 50 ms, INT input, 10 ms.", "RAW", V + " 0xffffff8008a88be8-0xffffff8008a88cb0; call at 0xffffff8008a89700 (w1 = 0x14 = 20 ms)", "D01 X03"],
 ["S.06", "After the reset, probe sets INT to input again. When INI ScreenChip == 23 it waits 500 ms. The unit has ScreenChip=0 (no wait).", "RAW + RUNTIME", V + " 0xffffff8008a89704-0xffffff8008a89724; " + DM01 + ":4", "D01 R02"],
 ["S.07", "I2C address: gtp_i2c_test reads 0x8047 (1 byte, 5 tries, 10 ms gap) at the DT address 0x14. On failure probe sets client->addr = 0x5d, prints \"client->addr:0x5D\" and tests again without a new reset. A second failure ends the probe. The unit logs address 0x14 and no 0x5d message.", "RAW + RUNTIME", V + " 0xffffff8008a89734-0xffffff8008a89764, 0xffffff8008a8a360-0xffffff8008a8a4b4; " + DM01 + ":19-25", "D01"],
 ["S.08", "Probe reads 6 bytes at 0x8140 (product ID and firmware version) into a stack buffer and does not keep or print them. gtp_read_version 0xffffff8008a89200 has one caller only: gup_update_proc+0x19c0.", "RAW", V + " 0xffffff8008a89768-0xffffff8008a8977c; BL scan", "D01 X03"],
 ["S.09", "Axis ranges: probe reads 0x8146-0x8149 (gtp_i2c_read_dbl_check). It uses these chip values (with rotation and size snap) only when INI PanelType == 80. Else abs_x_max = min and abs_y_max = max of zxw_get_touch_width_height() = 1080 and 1920 for this INI. The line \"x_low : 0x80 x_high : 0x7 y_low : 0x38 y_high : 0x4\" prints on both paths.", "RAW + RUNTIME + CALC", V + " 0xffffff8008a89784-0xffffff8008a89850, 0xffffff8008a899dc-0xffffff8008a89a34, 0xffffff8008a89c78-0xffffff8008a89dfc; " + DM01 + ":22; " + ZRE + " \"zxw_get_touch_width_height\"", "D01 R02 T01"],
 ["S.10", "Static buffer config (0xffffff800a11edce, 242 bytes) holds 0x80 0x47 and 240 zero bytes. Probe reads config[3..4] and config[5..6] as touchscreen_width/height (value 0, cleared again when >= 0x801) and config[8]&3 into ts+0x85. No other driver code reads ts+0x85. The dmesg line \"touchscreen_width = 0,touchscreen_height=0\" therefore shows this empty buffer, not INI TouchWidth/TouchHeight.", "RAW + RUNTIME", V + " 0xffffff8008a89a38-0xffffff8008a89a8c; config bytes A01; grep '#0x85]' D01 = one strb at 0xffffff8008a89a64; " + DM01 + ":23", "A01 D01 X12"],
 ["S.11", "No configuration write at probe or resume. No gtp_init_panel symbol exists. gtp_send_cfg 0xffffff8008a88f40 is a stub (mov w0,#2; ret) with two callers in gup_update_proc only. gtp_send_cfg_update 0xffffff8008a89148 writes config (242 bytes = 0x8047 + 240 bytes, max 5 tries; skipped when ts+0x8b or ts+0x8d != 0). Its one caller is gt91xx_config_write_proc+0xc4.", "RAW", V + " 0xffffff8008a88f40-0xffffff8008a88f44, 0xffffff8008a89148-0xffffff8008a891fc; BL callers 0xffffff8008a8aaf4, 0xffffff8008a8caac, 0xffffff8008a8cad8; kallsyms grep (gtp|goodix|gup|gt9) has no init_panel", "K01 D01 X03"],
 ["S.12", "Six config arrays are in .data (not .rodata): gtp_dat_gt11, gtp_dat_8_9, gtp_dat_8_9_1, gtp_dat_9_7, gtp_dat_10_1 (186 bytes each) and gtp_dat_7 (228 bytes), 0xffffff800a11e948-0xffffff800a11edce. No code references them: ADRP+ADD/LDR/STR/LDP/STP scan (64-instruction window) and ADR scan find no hit, and no .rela.dyn addend points into the range. They are unused data in build 54.", "RAW", V + " 0xffffff800a11e948-0xffffff800a11edce; scans X12 (40 ADRP to page 0xffffff800a11e000, hits only config/TmpValue), X14 (0 ADR hits), X02 (0 RELA addends)", "A01 X01 X02 X12 X14"],
 ["S.13", "IRQ: irq = gpiod_to_irq(touch-gpio); devm_request_threaded_irq(dev, irq, NULL, goodix_ts_irq_handler, flags, client->name \"gt9xx\", ts). flags = 64-bit load of ts+0xf8 OR 0x2080 (IRQF_SHARED | IRQF_ONESHOT). ts+0xf8 = of_gpio flags of touch-gpio = cell 0x2002, ts+0xfc = 0 (memset at probe, no write) -> 0x2082 = IRQF_TRIGGER_FALLING | IRQF_SHARED | IRQF_ONESHOT. client->irq from the DT interrupts property is not used.", "RAW + INFERENCE (flags = raw DT cell; basis: of_gpio_simple_xlate stores args[1]; runtime shows Edge) + RUNTIME", V + " 0xffffff8008a895e4-0xffffff8008a895f8, 0xffffff8008a89b18-0xffffff8008a89b60; " + OV2 + ":5737; " + IRQ24 + ":131 \"msmgpio  88 Edge      gt9xx\"", "D01 P01 R03"],
 ["S.14", "IRQ path: goodix_ts_irq_handler 0xffffff8008a8ab48 calls disable_irq_nosync and queues ts work on goodix_wq. goodix_ts_work_func 0xffffff8008a8a060 reads 0x814E (10 bytes), more points from 0x8158, 8 bytes per point (id, x LE16, y LE16, w LE16). A report with more than 5 points is dropped. It calls gtp_touch_key per slot 0..4, then writes 0x814E = 0 and enables the IRQ. If the IRQ request fails, an hrtimer polls (first 1 s, then 16 ms).", "RAW", V + " 0xffffff8008a8ab48-0xffffff8008a8abac, 0xffffff8008a8a14c-0xffffff8008a8a358, 0xffffff8008a8abb0-0xffffff8008a8abf8, 0xffffff8008a89bb4-0xffffff8008a89be8", "D01"],
 ["S.15", "Input device (gtp_request_input_dev 0xffffff8008a89e80): name = zxw_get_touch_dev_name() \"TouchScreenZXW\", phys \"input/ts\", bus 0x18, vendor 0xdead, product 0xbeef, version 0x28bb, 16 MT slots, INPUT_PROP_DIRECT, X 0..abs_x_max, Y 0..abs_y_max, TOUCH_MAJOR/WIDTH_MAJOR/TRACKING_ID 0..255, ORIENTATION 0..1.", "RAW + RUNTIME", V + " 0xffffff8008a89e80-0xffffff8008a89fc0; captures/aucar_runtime/field_20261212_display/08_touch_input.txt:23-33", "D01"],
 ["S.16", "Suspend and resume come only from the MSM DRM notifier: msm_drm_register_client(ts+0x90) with gsl_drm_notifier_callback 0xffffff8008a8a7e8. Display id 0 only. Event 2 with blank 1 calls goodix_ts_early_suspend. Event 1 with blank 0 calls goodix_ts_early_resume. No RELATIVE relocation points to these two functions (no PM ops).", "RAW", V + " 0xffffff8008a89ffc-0xffffff8008a8a04c, 0xffffff8008a8a7e8-0xffffff8008a8a848; X05", "D01 X05 X07"],
 ["S.17", "Suspend goodix_ts_early_suspend 0xffffff8008a8a608: ts+0x88 = 1; disable IRQ (or cancel the hrtimer); stop when dscreen_touch_hx != 0. Then reset-gpio (ts+0xe4) raw 0, msleep(5), write 0x8040 = 0x05 (5 tries, 10 ms gap), \"GTP enter sleep!\", msleep(58), msleep(20). The code drives RST low, not INT, before the sleep command.", "RAW", V + " 0xffffff8008a8a608-0xffffff8008a8a7dc", "D01"],
 ["S.18", "Runtime suspend: the first 0x8040 write fails (-107) because RST is low. gtp_i2c_write then calls gtp_reset_guitar(10) (two INT-output warnings, 50 ms apart). The next try passes and the log shows \"GTP enter sleep!\".", "RUNTIME", G16 + ":11-15, 21-25", "R04"],
 ["S.19", "Resume goodix_ts_early_resume 0xffffff8008a8a4c0: msleep(10); INT raw 1; msleep(5); gtp_i2c_test. Pass: INT raw 0, msleep(25), INT input, msleep(10). Fail: gtp_reset_guitar(20), up to 10 times. Then enable IRQ, ts+0x88 = 0. Resume never writes a configuration. Runtime: two \"tried to set a GPIO tied to an IRQ as output\" lines per resume.", "RAW + RUNTIME", V + " 0xffffff8008a8a4c0-0xffffff8008a8a600; " + DM01 + ":26-28", "D01"],
 ["S.20", "I2C errors: gtp_i2c_read and gtp_i2c_write try 5 times, print the register, then call gtp_reset_guitar(client, 10). With touch_type 6 gtp_i2c_read returns 0 without I2C access.", "RAW", V + " 0xffffff8008a88ab0-0xffffff8008a88bb0, 0xffffff8008a88d04-0xffffff8008a88dcc", "D01 X03"],
 ["S.21", "/proc/gt9xx_config: proc_create mode 0x1b6 (0666), ops config_proc_ops 0xffffff80095e6128 (read 0xffffff8008a8a850, write 0xffffff8008a8aa30 via RELATIVE relocations at 0xffffff80095e6138/0x...6140). Read: gtp_i2c_read of 0x8047 + 240 bytes, text \"0x%02X,\" per byte. Write: count must be <= 240, else -EFAULT. Data goes to config+2, then gtp_send_cfg_update writes all 240 bytes (0x8047-0x8136) whatever the count. The kernel does not calculate a checksum.", "RAW + RUNTIME", V + " 0xffffff8008a89aa4-0xffffff8008a89af4, 0xffffff8008a8a850-0xffffff8008a8aa24, 0xffffff8008a8aa30-0xffffff8008a8ab40; " + P02 + "/10_gt9xx_proc.txt:3-4 (-rw-rw-rw-, 240 values)", "D01 X05 A05"],
 ["S.22", "Firmware update: gup_update_proc 0xffffff8008a8b108 opens the path given in its argument (filp_open), checks the file and burns sections (gup_enter_update_mode, gup_burn_proc). It has no BL/B caller, no ADRP or ADR reference and no RELATIVE relocation: it cannot run in build 54. The driver has no request_firmware call and no automatic update.", "RAW", V + " 0xffffff8008a8b108-0xffffff8008a8b1ac; scans X03 (no caller), X13 (0 ADRP to page 0xffffff8008a8b000), X14 (0 ADR), X05 (no RELA addend)", "D01 X03 X05 X13 X14"],
 ["S.23", "No ESD, charger or glove function: no such symbol and no such string in the driver. The driver writes only 0x8040 (sleep), 0x814E (status clear) and 0x8047 (proc write). gup_* register writes (0x4180 and others) are unreachable (S.22).", "RAW", "grep -iE 'esd|charg|glove' D01 exit 1; kallsyms grep (esd|charger|glove) with (gtp|gt9|goodix) exit 1; MOVZ scan of D01", "D01 K01"],
 ["S.24", "Stock Kconfig symbol of this driver: UNKNOWN. CONFIG_TOUCHSCREEN_GOODIX and CONFIG_GTP are not set; CONFIG_FW_LOADER_USER_HELPER_FALLBACK=y in the stock kernel.", "RAW (config) + UNKNOWN (symbol)", "re_drivers/inputs/kernel_54.config (sha256 fa6dbf8e167cb969535f1f889e56268d2665f79f75de2784f00bfefa37b52e63) grep output C01, C02", "C01 C02"],
]
w("stock_driver.tsv", CLAIM_HDR, stock)

# ---------------------------------------------------------------- config_compare.tsv
cc_hdr = ["field (register, index in 186-byte block)", "live value", "stock value in vmlinux (.data arrays; none in .rodata)", "upstream meaning (goodix.c HEAD)", "label", "evidence", "command id"]
cc = [
 ["config version 0x8047 [0]", "0x64", "gt11 0x43; 8_9 0x42; 8_9_1 0x00; 9_7 0x00; 10_1 0x41; dat_7 0x00; config buffer 0x00", "ts->config[0]. Resume reads 0x8047; a different value or a read error gives reset + goodix_send_cfg(ts->config).", "RUNTIME + RAW + DOC", ID05 + ":4; A01; " + GDX + ":1497-1516", "R01 A01 A02 U00"],
 ["X max 0x8048-0x8049 [1..2] LE16", "0x0780 = 1920", "4096; 1920; 1920; 1536; 1200; 1024; config buffer 0", "RESOLUTION_LOC 1: ABS_MT_POSITION_X max = x_max - 1 = 1919.", "RUNTIME + DOC + CALC", ID05 + ":4; " + GDX + ":47, 1063-1067", "R01 A02 U00"],
 ["Y max 0x804A-0x804B [3..4] LE16", "0x0438 = 1080", "4096; 1200; 1200; 2048; 1920; 600; config buffer 0", "RESOLUTION_LOC+2: ABS_MT_POSITION_Y max = y_max - 1 = 1079.", "RUNTIME + DOC + CALC", ID05 + ":4; " + GDX + ":1064-1067", "R01 A02 U00"],
 ["touch number 0x804C [5]", "0x0a = 10", "10; 10; 10; 10; 10; 5", "MAX_CONTACTS_LOC 5: max_touch_num = min(cfg[5] & 0x0f, 10) = 10 MT slots.", "RUNTIME + DOC + CALC", ID05 + ":4; " + GDX + ":48, 1060-1061", "R01 A02 U00"],
 ["module_switch1 0x804D [6] bits 1:0", "0x3d -> bits 1:0 = 01", "0x3d; 0x35; 0x3c; 0x35; 0xf5; 0x34. Stock driver reads bits 1:0 of its empty buffer (0) into ts+0x85 and does not use it.", "TRIGGER_LOC 6: int_trigger_type = cfg[6] & 3 = 1 -> goodix_irq_flags[1] = IRQ_TYPE_EDGE_FALLING, | IRQF_ONESHOT. Same edge as stock runtime (falling).", "RUNTIME + DOC + CALC", ID05 + ":4; " + GDX + ":49, 119-124, 1059, 1254; " + IRQ24 + ":131", "R01 A02 U00 R03"],
 ["module_switch1 0x804D [6] bits 7:2 (X2Y and other bits)", "0x3d -> bits 7:2 = 001111", "see above", "Upstream goodix.c does not read these bits. Axis swap in upstream comes only from DT touchscreen-swapped-x-y. The X2Y bit position and meaning: UNKNOWN (no datasheet in evidence).", "DOC + UNKNOWN", GDX + " (grep 'config\\[' : only [0], [1..4], [5], [6], checksum, fresh); " + TSC + ":143", "U00"],
 ["module_switch2 0x804E [7]", "0x00", "0x20; 0x00; 0x00; 0x00; 0x00; 0x20", "Read only in the fw-upload path (bit 0 = have_key, goodix_prepare_bak_ref) when DT firmware-name is set. Not used for GT9271 without firmware-name.", "RUNTIME + DOC", ID05 + ":4; " + GFW + ":22, 269, 330-345", "R01 U00"],
 ["refresh 0x8056 [15]", "0x05", "0x05 in all six arrays", "Not read by upstream goodix.c. Meaning: UNKNOWN (no datasheet in evidence).", "RUNTIME + UNKNOWN", ID05 + ":4; A01", "R01 A01 U00"],
 ["driver/sensor numbers [27..29]", "0x90 0x30 0xaa", "per array (A01 +0x1b..+0x1d)", "Read only in the fw-upload path (bak_ref size). Not used here.", "RUNTIME + DOC", ID05 + ":4; " + GFW + ":23-25, 271-277", "R01 U00"],
 ["checksum 0x80FF [184]", "0xb7", "own checksums 0x0a, 0x16, 0x12, 0x10, 0x38 (all correct); dat_7 0x00 (228-byte layout)", "gt911_chip_data: 8-bit checksum = two's complement of sum of bytes 0..183. Calculated for live block = 0xb7: correct. goodix_read_config recalculates it into ts->config (same value 0xb7).", "RUNTIME + CALC + DOC", ID05 + ":4; A02 output; " + GDX + ":77-82, 577-588", "R01 A02 U00"],
 ["config_fresh 0x8100 [185]", "0x00", "0x01 in the five 186-byte arrays", "calc_config_checksum sets ts->config[185] = 1 in memory. The chip gets it only through goodix_send_cfg (resume mismatch or config file).", "RUNTIME + DOC", ID05 + ":4; " + GDX + ":587, 1286-1291, 1507-1513", "R01 A02 U00"],
 ["block length", "186 bytes (0x8047-0x8100); proc read shows 240 bytes, bytes 186-239 = 0", "186 (five arrays), 228 (gtp_dat_7), 242 (config buffer incl. 2 address bytes)", "Product ID \"9271\" -> gt911_chip_data, config_len 186 (GOODIX_CONFIG_911_LENGTH).", "RUNTIME + RAW + DOC", ID05 + ":3-4; A05; " + GDX + ":38-41, 77-82, 107", "R01 A01 A05 U00"],
 ["whole block", "identical in 3 captures (12-11, 12-12, 12-13)", "No array equals the live block. Nearest is gtp_dat_8_9: 59 bytes differ besides version, checksum and fresh. The arrays have no code reference (stock_driver.tsv S.12).", "Upstream keeps the chip block. It writes a block only from goodix_<id>_cfg.bin or on a resume version mismatch.", "RUNTIME + RAW + CALC", "A02 output; A05 output; " + P02 + "/10_gt9xx_proc.txt:4; " + G16 + ":3", "A02 A05 X12"],
]
w("config_compare.tsv", cc_hdr, cc)

# ---------------------------------------------------------------- dt_nodes.tsv
dt = [
 ["N.01", "fragment@23 targets &qupv3_se2_i2c (i2c@4a88000, runtime i2c-1). status \"okay\", qcom,clk-freq-out = <0x186a0> = 100 kHz.", "RAW + RUNTIME", OV2 + ":5723-5728; " + DM01 + ":25", "P01"],
 ["N.02", "Node gt9xx@14: compatible \"goodix,gt9xx\", reg <0x14>, status \"ok\".", "RAW", OV2 + ":5730-5732, 5742", "P01"],
 ["N.03", "interrupt-parent <&tlmm>, interrupts <0x58 0x2008>: TLMM 88, type cell 0x2008 (low nibble 8 = level low; bit 13 extra). The stock driver does not use client->irq (it uses gpiod_to_irq of touch-gpio).", "RAW + INFERENCE (type decode; basis: two-cell xlate uses the sense mask 0xf)", OV2 + ":5733-5734; " + V + " 0xffffff8008a89b18-0xffffff8008a89b24", "P01 D01"],
 ["N.04", "touch-gpio = <&tlmm 0x58 0x2002>: TLMM 88. The flags cell 0x2002 becomes the IRQ trigger (falling) in the stock driver (stock_driver.tsv S.13).", "RAW", OV2 + ":5737", "P01 D01"],
 ["N.05", "reset-gpio = <&tlmm 0x57 0x01>: TLMM 87, flag 1 (active low). The stock driver ignores the flag and drives raw levels (low = reset).", "RAW", OV2 + ":5738; " + V + " 0xffffff8008a88c20", "P01 D01"],
 ["N.06", "max-x <0x600> (1536), max-y <0x800> (2048), tp-size <0x3ca> (970): the stock driver checks that they exist and does not use the values.", "RAW", OV2 + ":5739-5741; stock_driver.tsv S.03", "P01 D01"],
 ["N.07", "The node has no supply property, no power-gpio and no goodix,* property (only the compatible string).", "RAW", OV2 + ":5730-5743", "P01"],
 ["N.08", "pinctrl-names \"default\", pinctrl-0 = <&gt9xx_gpios>: pins gpio88 and gpio87, function gpio, drive-strength 2 (mA), bias-pull-up. No sleep state.", "RAW", OV2 + ":5735-5736, 6416; " + BASE + ":6114-6127", "P01 P02"],
 ["N.09", "The live DT has the same gt9xx@14 properties (tlmm phandle 0x9d).", "RUNTIME", P02 + "/08_dt_touch_nodes.txt:19-32", "R05"],
 ["N.10", "focaltech@38 (status ok) uses the same TLMM 88/87 lines. The fts driver stops (\"Touch Screen Configed is NOT focal!!!\"). himax_ts@48 is disabled.", "RAW + RUNTIME", OV2 + ":5745-5777; " + DM01 + ":9-11", "P01"],
 ["N.11", "Runtime pin state: gpio87 output, gpio88 input, both function 0, 2 mA, pull-up. The third field of this debugfs line is the mux function, not the level (msm_gpio_dbg_show: value = (ctl_reg >> mux_bit) & 7).", "RUNTIME + RAW", P02 + "/09_gpio_state.txt:5-6; " + V + " msm_gpio_dbg_show 0xffffff800852caec-0xffffff800852cb38", "R05 D03"],
 ["N.12", "XBL DisplayDxe sets TLMM 87 high before the kernel starts (touch reset released).", "DOC (prior project result)", "re_drivers/platform/02_display_rails/power_sequence.tsv \"TLMM 87 HIGH\"; gpio_actions.tsv \"87 HIGH (touch reset, 0x1a5d0)\"", "-"],
 ["N.13", "Supply rail of the GT9271 (AVDD28, VDDIO): UNKNOWN. No DT or driver evidence.", "UNKNOWN", "N.07; stock_driver.tsv S.04", "P01 D01"],
]
w("dt_nodes.tsv", CLAIM_HDR, dt)

# ---------------------------------------------------------------- upstream_618.tsv
up = [
 ["U.01", "Compatible \"goodix,gt9271\" is in goodix_of_match and in the binding enum.", "DOC", GDX + ":1555; " + GYM + ":28", "U00"],
 ["U.02", "The driver selects chip data from the ID read at 0x8140, not from the compatible: \"9271\" -> gt911_chip_data (config 0x8047, 186 bytes, 8-bit checksum).", "DOC", GDX + ":77-82, 107, 241-252, 1078-1097 (goodix_read_version)", "U00"],
 ["U.03", "Binding properties: compatible, reg (0x5d or 0x14), interrupts, irq-gpios, reset-gpios, AVDD28-supply, VDDIO-supply, touchscreen-inverted-x/y, touchscreen-size-x/y, touchscreen-swapped-x-y. Required: compatible, reg. additionalProperties: false.", "DOC", GYM + ":15-64", "U00"],
 ["U.04", "Supplies: devm_regulator_get(\"AVDD28\") and (\"VDDIO\"). Without the properties the regulator core gives a dummy regulator.", "DOC + INFERENCE (dummy regulator; basis: regulator core behaviour, not read here)", GDX + ":973-979, 1335-1352", "U00"],
 ["U.05", "GPIOs: \"irq\" (GPIOD_IN) and \"reset\" (GPIOD_ASIS), both optional. With both: reset_controller_at_probe, load_cfg_from_disk and IRQ_PIN_ACCESS_GPIO are set.", "DOC", GDX + ":983-1027", "U00"],
 ["U.06", "Without both GPIOs: no reset at probe, the I2C test runs at the DT address only, suspend/resume only disable/enable the IRQ. Address 0x14 then depends on the INT level at power-on reset: UNKNOWN on this unit. Keep both GPIOs.", "DOC + UNKNOWN", GDX + ":1359-1381, 1438-1441, 1482-1485", "U00"],
 ["U.07", "Reset (goodix_reset_no_int_sync + goodix_int_sync): RST 0, 20 ms, INT = (addr == 0x14), 100 us-2 ms, RST 1, 6-10 ms, INT 0, 50 ms, INT input. Values are logical (gpiod_direction_output). Stock order and levels are the same (stock: 2 ms, 6 ms, +10 ms at end).", "DOC + RAW (compare)", GDX + ":749-806; stock_driver.tsv S.05", "U00 D01"],
 ["U.08", "For stock physical levels, both GPIOs need GPIO_ACTIVE_HIGH in the DT (stock: raw 0 = reset, raw 1 = run; XBL leaves TLMM 87 high).", "INFERENCE (basis: U.07, S.05, N.12)", "stock_driver.tsv S.05; dt_nodes.tsv N.12", "-"],
 ["U.09", "Configuration: probe reads 186 bytes from the chip. With both GPIOs it requests \"goodix_9271_cfg.bin\" (or goodix/<goodix,config-name>) with request_firmware_nowait. A found file is checked (length 186..240, checksum, fresh = 1) and written with goodix_send_cfg. A missing file gives configure_dev with the chip block and no write. goodix,config-name is not in the binding (additionalProperties false).", "DOC", GDX + ":1273-1302, 1388-1410, 637-669; " + GYM + ":60", "U00"],
 ["U.10", "Missing config file: request_firmware_nowait(uevent=true) sets FW_OPT_UEVENT, so the sysfs fallback runs only with force_sysfs_fallback. The build .config has CONFIG_FW_LOADER_USER_HELPER_FALLBACK not set: no wait.", "DOC + RAW (build config)", ACK + "drivers/base/firmware_loader/main.c:1257-1258, fallback.c:182-209; VM ~/kernel/build-ack618-lt8911/.config:1943-1944", "U04 U02"],
 ["U.11", "IRQ: client->irq (from the DT interrupts property) with goodix_irq_flags[cfg[6] & 3] | IRQF_ONESHOT. Live block -> IRQ_TYPE_EDGE_FALLING. The IRQ core applies the request trigger over the DT type. Without interrupts the driver polls every 17 ms.", "DOC + CALC", GDX + ":119-124, 544-552, 1059, 1226-1234, 1254; " + ACK + "kernel/irq/manage.c:1713-1720", "U00 U05"],
 ["U.12", "Suspend: free IRQ, INT 0, 5-6 ms, write 0x8040 = 0x05, 58 ms. Resume: INT 1, 2-5 ms, int_sync, compare 0x8047 with ts->config[0], on mismatch reset + send ts->config, request IRQ. The stock suspend drives RST low instead of INT (S.17).", "DOC", GDX + ":1428-1521", "U00"],
 ["U.13", "Input device: name \"Goodix Capacitive TouchScreen\", X 0..1919, Y 0..1079 for the live block, 10 slots (INPUT_MT_DIRECT | INPUT_MT_DROP_UNUSED), keys KEY_LEFTMETA and KEY_F1..F6. Contact: x = LE16 [1], y = LE16 [3], w = LE16 [5]; TOUCH_MAJOR = WIDTH_MAJOR = w (same layout as the stock work function).", "DOC + CALC", GDX + ":1146-1170, 1063-1067, 1216-1217, 404-417", "U00"],
 ["U.14", "touchscreen_parse_properties: no touchscreen-* property keeps the chip ranges and reports raw x/y (no invert, no swap).", "DOC", TSC + ":66-147, 192-201", "U00"],
 ["U.15", "Build: CONFIG_TOUCHSCREEN_GOODIX=m, CONFIG_PINCTRL_SM6125=y, CONFIG_I2C_QCOM_GENI=m.", "RAW (build config)", "VM ~/kernel/build-ack618-lt8911/.config:3609, 4369, 4026", "U02"],
 ["U.16", "Mainline labels: i2c2: i2c@4a88000 (status disabled, pinctrl qup_i2c2_default gpio6/gpio7 bias-disable); qupv3_id_0: geniqup@4ac0000; tlmm: pinctrl@500000 with #interrupt-cells <2>.", "DOC", SM + ":388, 399, 469-474, 851, 914-929", "U00"],
]
w("upstream_618.tsv", CLAIM_HDR, up)

# ---------------------------------------------------------------- gt6_dt_node.tsv
node_lines = [
 ("&qupv3_id_0 {", "unchanged"),
 ("\tstatus = \"okay\";", "unchanged"),
 ("};", "unchanged"),
 ("", "-"),
 ("/* Vendor: qupv3_se2_i2c, \"qcom,clk-freq-out\" = 100 kHz */", "unchanged"),
 ("&i2c2 {", "unchanged"),
 ("\tclock-frequency = <100000>;", "unchanged; N.01"),
 ("\tstatus = \"okay\";", "unchanged"),
 ("", "-"),
 ("\t/* Goodix GT9271, product ID \"9271\", firmware 0x1020, 1920x1080, 10 points */", "CHANGED comment; RUNTIME 05_goodix_id.txt:3"),
 ("\tgt9xx_ts: touchscreen@14 {", "unchanged"),
 ("\t\tcompatible = \"goodix,gt9271\";", "CHANGED (was goodix,gt911); U.01"),
 ("\t\treg = <0x14>;", "unchanged; N.02"),
 ("\t\tinterrupt-parent = <&tlmm>;", "unchanged"),
 ("\t\tinterrupts = <88 IRQ_TYPE_EDGE_FALLING>;", "CHANGED (was IRQ_TYPE_LEVEL_LOW); config cfg[6]&3 = 1; U.11"),
 ("\t\t/* The goodix driver drives these lines with physical levels */", "unchanged"),
 ("\t\tirq-gpios = <&tlmm 88 GPIO_ACTIVE_HIGH>;", "unchanged; U.08"),
 ("\t\treset-gpios = <&tlmm 87 GPIO_ACTIVE_HIGH>;", "unchanged; U.08"),
 ("\t\tpinctrl-0 = <&gt6_ts_default>;", "unchanged; N.08"),
 ("\t\tpinctrl-names = \"default\";", "unchanged"),
 ("\t\t/* No AVDD28-supply/VDDIO-supply: rail UNKNOWN (dummy regulators) */", "ADDED comment; N.13"),
 ("\t\t/* No touchscreen-* properties: zxw-io needs the raw chip frame */", "ADDED comment; T.09"),
 ("\t};", "unchanged"),
 ("", "-"),
 ("\t/* fts_ts: touchscreen@38 node unchanged, status = \"disabled\" */", "unchanged (not repeated here)"),
 ("};", "unchanged"),
 ("", "-"),
 ("&tlmm {", "unchanged"),
 ("\t/* Vendor state \"gt9xx_gpios\" */", "unchanged"),
 ("\tgt6_ts_default: gt6-ts-default-state {", "unchanged"),
 ("\t\tpins = \"gpio87\", \"gpio88\";", "unchanged; N.08"),
 ("\t\tfunction = \"gpio\";", "unchanged"),
 ("\t\tdrive-strength = <2>;", "unchanged"),
 ("\t\tbias-pull-up;", "unchanged"),
 ("\t};", "unchanged"),
 ("};", "unchanged"),
]
with open(os.path.join(OUT, "gt6_dt_node.tsv"), "w") as f:
    f.write("line\tnode text (leading tabs written as \\t)\tstatus against " + DTSI + "\n")
    for i, (t, s) in enumerate(node_lines, 1):
        f.write("%d\t%s\t%s\n" % (i, t.replace("\t", "\\t"), s))

# ---------------------------------------------------------------- changes_needed.tsv
ch_hdr = ["id", "file", "change", "reason", "label", "evidence", "command id"]
ch = [
 ["CH.01", DTSI, "gt9xx_ts: compatible \"goodix,gt911\" -> \"goodix,gt9271\".", "The chip reports ID \"9271\". The compatible exists in HEAD. Driver behaviour does not change (chip data comes from the ID).", "RUNTIME + DOC", ID05 + ":3; upstream_618.tsv U.01, U.02", "R01 U00"],
 ["CH.02", DTSI, "gt9xx_ts: interrupts <88 IRQ_TYPE_LEVEL_LOW> -> <88 IRQ_TYPE_EDGE_FALLING>.", "The driver requests EDGE_FALLING (cfg[6] & 3 = 1). The stock IRQ is falling edge. The IRQ core sets the request type anyway, so the change removes a DT/driver mismatch only.", "CALC + DOC + RUNTIME", "config_compare.tsv module_switch1; upstream_618.tsv U.11; " + IRQ24 + ":131", "A02 U05 R03"],
 ["CH.03", DTSI, "gt9xx_ts comment (\"Vendor node: goodix,gt9xx, max-x 1536, max-y 2048 ...\"): state the chip (GT9271, 1920x1080, 10 points) and that the vendor max-x/max-y/tp-size were presence checks only.", "Documentation accuracy.", "RAW + RUNTIME", "stock_driver.tsv S.03; " + ID05 + ":3-4", "D01 R01"],
 ["CH.04", DTSI, "No change: keep irq-gpios/reset-gpios GPIO_ACTIVE_HIGH, pinctrl gt6_ts_default (gpio87/88, gpio, 2 mA, pull-up), i2c2 100 kHz.", "Matches the stock physical levels and the stock pin state.", "INFERENCE (basis: U.07, U.08, N.08)", "upstream_618.tsv U.07-U.08; dt_nodes.tsv N.01, N.08", "-"],
 ["CH.05", DTSI, "No change: do not add touchscreen-size-*, touchscreen-inverted-* or touchscreen-swapped-x-y to gt9xx_ts.", "zxw-io applies the stock transform to the raw chip frame. A DT transform would apply a second one.", "CALC", "transform_check.tsv T.09", "T01"],
 ["CH.06", "rootfs (/lib/firmware or vendor firmware path)", "Do not install goodix_9271_cfg.bin.", "Stock never writes a configuration at probe. With the file present the driver writes it at each probe.", "RAW + DOC", "stock_driver.tsv S.11; upstream_618.tsv U.09", "D01 U00"],
 ["CH.07", ZXC, "No change for the transform.", "zxw_io_gt_touch, zxw_io_touch_swap and zxw_io_touch_mirror give the stock result for the GT9271 raw frame.", "CALC", "transform_check.tsv T.08", "T01"],
 ["CH.08", XCK, "Correct the row \"Stock boot: touchscreen_width = 0, touchscreen_height = 0 (INI TouchWidth/TouchHeight absent); userspace writes touch_type '5' and touch_config '6'\": the width/height line shows the empty gt9xx config buffer bytes [3..6]. \"echo touch_type = 53\" is printed by led_delay_store (led_delay = 500 ms). \"echo touch_config = 54\" is printed by touch_config_store (file /sys/touch_type/touch_type, touch_config = 6).", "Source of the two dmesg strings and of the width/height values.", "RAW", V + " led_delay_store+0x18 0xffffff80088b7710 -> string 0xffffff80099bd3ab; touch_config_store+0x14 0xffffff80088b769c -> 0xffffff80099bd366; stock_driver.tsv S.10; " + ZRE + " \"led_delay_store\"", "X08 X09 D01"],
 ["CH.09", XCK, "Row \"The GT9271 holds a configuration with checksum ...\": replace \"The meaning of module_switch1 bits stays UNKNOWN\" with \"bits 1:0 = 1 = falling edge (upstream goodix.c TRIGGER_LOC); other bits UNKNOWN\".", "Upstream definition of the trigger bits.", "DOC + CALC", "config_compare.tsv module_switch1", "U00 A02"],
 ["CH.10", "board power DT (not this dtsi)", "Add AVDD28-supply/VDDIO-supply only after the rail is known.", "Rail UNKNOWN.", "UNKNOWN", "dt_nodes.tsv N.13", "-"],
]
w("changes_needed.tsv", ch_hdr, ch)

# ---------------------------------------------------------------- transform_check.tsv
tc = [
 ["T.01", "Inputs: INI TouchType=1, ScreenOrigin=0, ScreenWidth=1920, ScreenHeight=1080, PanelType=0; TouchSwap, TouchMirrorWidth, TouchMirrorHeight, TouchWidth, TouchHeight absent (= 0). Userspace sets touch_config = 6 at about 30 s (file /sys/touch_type/touch_type). The value '5' goes to led_delay, not to the touch path.", "RUNTIME + RAW + INFERENCE (absent key = 0; basis: GetIniKeyInt -> zxw_ini_atoi in zxw_io RE)", DM01 + ":4, 30-31; " + V + " 0xffffff80088b769c, 0xffffff80088b7710; " + ZRE + " \"GetIniKeyInt\"", "R02 X09"],
 ["T.02", "Stock ranges: abs_x_max = 1080, abs_y_max = 1920 (PanelType != 80 path). The live TouchScreenZXW ranges are X 0..1080, Y 0..1920.", "RAW + RUNTIME + CALC", "stock_driver.tsv S.09; captures/aucar_runtime/field_20261212_display/08_touch_input.txt:28-29", "D01 T01"],
 ["T.03", "touch_config 6: swap = TouchSwap ? TouchSwap : (6 > 3) = 1. mirror: origin1 = 0; mx = (6|6)==7 = 0; my = (6|5)==7 = 1 -> mirror = 0x00001 (Y bit only).", "CALC (functions from zxw_io RE)", ZRE + " \"zxw_get_touch_swap\", \"zxw_get_touch_mirror\"; T01 output", "T01"],
 ["T.04", "Stock gtp_touch_key math (gtp_touch_key 0xffffff8008a88690): inside test 0xffffff8008a8874c-0xffffff8008a8877c ((x|y) >= 0, x <= max(xmax,ymax), y <= max(xmax,ymax)). Swap branch 0xffffff8008a88898-0xffffff8008a888c4: x' = mirror bit16 ? ymax - x (when >= 0) : x; nx = mirror bit0 ? xmax - y (when >= 0) : y; ny = x'. No-swap branch 0xffffff8008a8890c-0xffffff8008a88944. Range test 0xffffff8008a88948-0xffffff8008a889c0 (nx > xmax or ny > ymax -> key word, ABS_MT_ORIENTATION, report 0,0). Report 0xffffff8008a889c4-0xffffff8008a88a38.", "RAW", V + " 0xffffff8008a88690-0xffffff8008a88a7c", "D01"],
 ["T.05", "Result for touch_config 6: X_out = 1080 - y_raw, Y_out = x_raw. Raw (0,0) -> (1080,0); (1919,0) -> (1080,1919); (0,1079) -> (1,0); (1919,1079) -> (1,1919); (960,540) -> (540,960).", "CALC", "T01 output (tcalc.py models T.04)", "T01"],
 ["T.06", "GT9271 raw frame: x 0..1919, y 0..1079 (upstream ABS max = 1920-1, 1080-1; stock reads the same LE16 fields). Output X 1..1080, Y 0..1919: inside 0..1080 x 0..1920. No point takes the out-of-range path.", "CALC + DOC", "config_compare.tsv X/Y max; upstream_618.tsv U.13; T01 output", "T01 U00"],
 ["T.07", "Before userspace writes touch_config (touch_config 0): swap 0, mirror 0, X_out = x_raw. Points with x_raw > 1080 take the out-of-range path (key word + report 0,0). Stock and zxw-io (devm_kzalloc, touch_config 0) behave the same.", "CALC + RAW", "T01 output; " + ZXC + ":1724, 1335-1346", "T01"],
 ["T.08", "zxw-io.c zxw_io_gt_touch (inside test, swap/mirror branches, range test) and zxw_io_touch_swap/zxw_io_touch_mirror give the same results as T.04 and T.03. The vendor limit of 5 contacts is kept (zxw_io_gt_frame).", "CALC (line compare)", ZXC + ":466-491, 645-751, 755-766", "-"],
 ["T.09", "Parity needs the raw chip frame at the zxw-io input: no touchscreen-* property on gt9xx_ts (touchscreen_report_pos then reports x/y unchanged).", "DOC + CALC", TSC + ":66-147, 192-201; " + DTSI + " gt9xx_ts (no touchscreen-* property)", "U00"],
 ["T.10", "Geometry: (x, y) -> (1080 - y, x) turns the 1920x1080 landscape chip frame into a 1080x1920 portrait frame (rotation by 90 degrees). The match to display pixels depends on the Android display setup (cmdline ro.sf.hwrotation=270): UNKNOWN until a getevent test with known touch points. Parity with stock: CALC.", "CALC + UNKNOWN", DM01 + ":4", "T01"],
]
w("transform_check.tsv", CLAIM_HDR, tc)

# ---------------------------------------------------------------- feeds_next_items.tsv
fn_hdr = ["next item", "what this item gives", "label", "evidence", "command id"]
fn = [
 ["6.18 board DT (gt6-zxw-io.dtsi)", "Node text in gt6_dt_node.tsv: compatible goodix,gt9271, reg 0x14, interrupts TLMM 88 IRQ_TYPE_EDGE_FALLING, irq-gpios TLMM 88 and reset-gpios TLMM 87 GPIO_ACTIVE_HIGH, pinctrl gt6_ts_default, i2c2 100 kHz.", "DOC + CALC + RUNTIME", "gt6_dt_node.tsv; changes_needed.tsv CH.01-CH.05", "-"],
 ["rootfs / vendor image", "Do not ship goodix_9271_cfg.bin.", "DOC", "changes_needed.tsv CH.06", "-"],
 ["runtime test on 6.18 (read-only)", "Check dmesg \"ID 9271, version: 1020\", /proc/interrupts (TLMM 88 Edge, name \"gt9xx\" or client name), and getevent on TouchScreenZXW at four known corners after echo 6 > /sys/touch_type/touch_type. Expected values: transform_check.tsv T.05.", "NOT RUN", "transform_check.tsv T.05, T.10", "-"],
 ["runtime capture on stock (read-only)", "getevent -lt on TouchScreenZXW with touches at the four screen corners. This gives the stock reference for T.10.", "NOT RUN", "transform_check.tsv T.10", "-"],
 ["power rails item", "GT9271 supply rail (AVDD28/VDDIO): UNKNOWN. Needs schematic or a rail-switch test.", "UNKNOWN", "dt_nodes.tsv N.13", "-"],
 ["I2C bus item (qup_i2c2)", "Stock gpio6/gpio7 show pull-up; mainline qup_i2c2_default has bias-disable. External pull-up presence: UNKNOWN.", "RUNTIME + DOC + UNKNOWN", P02 + "/09_gpio_state.txt:3-4; " + SM + ":469-474", "R05 U00"],
 ["runtime_crosscheck_touch.tsv owner", "Two corrections (dmesg string sources, module_switch1 bits 1:0).", "RAW + DOC", "changes_needed.tsv CH.08, CH.09", "-"],
]
w("feeds_next_items.tsv", fn_hdr, fn)
print("ok")
