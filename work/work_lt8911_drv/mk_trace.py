import sys
out = sys.argv[1]
H = ["id", "driver_function", "item", "register_or_behaviour", "value", "source", "label", "note"]
rows = []
def r(fn, item, reg, val, src, label, note="-"):
    rows.append([fn, item, reg, val, src, label, note])

# ---- regmap / I2C
r("regmap", "I2C access", "8-bit reg, 8-bit val; write = 1 msg of 2 bytes; read = 2 msgs", "-", "spec_interfaces.tsv i2c write/read transaction; XBL compare_with_kernel.tsv 'I2C slave and transfer'", "RE-KERNEL", "regmap-i2c gives the same transfers.")
r("regmap", "page model", "selector reg 0xff, window 0x00-0xff, virtual reg = page<<8 | reg", "0xff", "spec_interfaces.tsv 'page model'; framarchy lt8911exb_range; upstream lontium-lt9211.c lt9211_range", "RE-KERNEL + FRAMARCHY + UPSTREAM-LT9211", "regmap reads 0xff before each page change (update_bits). The live chip readback matched.")
r("regmap", "cache", "REGCACHE_NONE", "-", "framarchy lt8911exb_regmap_config; FIFO and self-clearing regs (0xa62b FIFO R.178/R.179; 0x8713 bit 7 reads 0 after a 0x83 write)", "FRAMARCHY", "-")
# ---- probe
r("lt8911exb_read_chipid", "clock enable before ID read", "0x8108", "0x7f", "P.002 (XBL X.002)", "RE-KERNEL", "-")
r("lt8911exb_read_chipid", "chip ID read", "0x8100..0x8102", "expect 0x17 0x05 0xe0", "P.003-P.005; framarchy lt8911exb_read_chipid", "RE-KERNEL + FRAMARCHY", "Mismatch gives a warning only.")
r("lt8911exb_read_chipid", "retry", "2 tries, 20 ms between tries", "-", "spec_interfaces.tsv 'i2c test' (2 tries, msleep(20)); XBL X.000-X.012", "RE-KERNEL", "Pass condition is a good I2C read, not reg 0x02 > 0.")
r("lt8911exb_probe", "supplies", "vdd-supply, vcc-supply optional; enabled at probe, kept on", "-", "task facts (no regulator proof); spec_interfaces.tsv 'regulator supplies' (stock uses none)", "DESIGN", "Dummy regulator when absent.")
r("lt8911exb_probe", "reset GPIO", "reset-gpios optional, requested deasserted (GPIOD_OUT_LOW)", "-", "spec_interfaces.tsv 'reset GPIO' (stock gpio = -1, dead); task facts (TLMM 90/95/97/84 read low while bridge works)", "DESIGN", "Deasserted request keeps a running chip alive.")
r("lt8911exb_probe", "enable GPIO", "enable-gpios optional, requested active (GPIOD_OUT_HIGH)", "-", "XBL gpio_power_sequence.tsv G.24/G.25 (TLMM 95 high before probe, function UNKNOWN)", "DESIGN", "Not set in the board fragment.")
r("lt8911exb_parse_dt", "init mode", "lontium,init-mode: soft-reset (default) / handoff / gpio-reset; module param init_mode overrides", "-", "task requirement 2", "DESIGN", "-")
r("lt8911exb_parse_dt", "tx swing level", "lontium,tx-swing-level, default 6, range 0..12", "6", "spec_interfaces.tsv 'drive strength' (Level = EDPDriveStrength + 2, default 6); XBL compare_with_kernel.tsv 'TxSwing Level' (XBL Level 4)", "RE-KERNEL", "Kernel level 6 works on the unit after re-init.")
r("lt8911exb_probe", "gpio-reset needs reset-gpios", "probe returns -EINVAL", "-", "task requirement 2", "DESIGN", "-")
r("lt8911exb_dsi_register", "DSI lanes", "data-lanes on port@0 endpoint, default 4", "4", "ov2.dts:224 node qcom,mdss_dsi_td4330_truly_video (lane-0..3-state); R.061 (0xd000 = 0x00 = 4 lanes)", "DT-OV2 + RE-KERNEL", "-")
r("lt8911exb_dsi_register", "DSI format", "MIPI_DSI_FMT_RGB888", "-", "ov2.dts:224 qcom,mdss-dsi-bpp = <0x18>", "DT-OV2", "-")
r("lt8911exb_dsi_register", "DSI mode flags", "MIPI_DSI_MODE_VIDEO | MIPI_DSI_MODE_LPM; no BURST, no SYNC_PULSE, EoT on, continuous clock", "-", "ov2.dts:224 traffic-mode non_burst_sync_event, h-sync-pulse 0, tx-eot-append, on-command-state dsi_lp_mode; msm dsi_host.c line 749 (non-burst sync event when no BURST/SYNC_PULSE)", "DT-OV2", "framarchy uses BURST (other board).")
r("lt8911exb_probe", "AUX bus", "devm_of_dp_aux_populate_bus(); -ENODEV -> port@1 via devm_drm_of_get_bridge()", "-", "upstream parade-ps8640.c ps8640_probe/ps8640_bridge_link_panel; ti-sn65dsi86.c aux pattern", "UPSTREAM-PS8640/SN65DSI86", "-")
r("lt8911exb_attach", "AUX register", "drm_dp_aux_register() in attach, unregister in detach", "-", "upstream ti-sn65dsi86.c ti_sn_bridge_attach; parade-ps8640.c ps8640_bridge_attach", "UPSTREAM", "-")
r("lt8911exb_link_next", "bridge add + DSI attach", "devm_drm_bridge_add(); devm_mipi_dsi_attach()", "-", "upstream parade-ps8640.c ps8640_bridge_link_panel; lontium-lt9211.c lt9211_host_attach", "UPSTREAM", "-")
# ---- enable
r("lt8911exb_atomic_enable", "configure in atomic_enable", "all chip setup after DSI host video start", "-", "spec_interfaces.tsv 'entry point' (dsi_panel_post_enable); framarchy header comment", "RE-KERNEL + FRAMARCHY", "-")
r("lt8911exb_mode_to_timing", "timing from mode", "hfp/hs/hbp/vfp/vs/vbp/totals from drm_display_mode", "unit: 88 44 148 2200 / 4 5 36 1125", "spec_interfaces.tsv 'timing tables' (1920x1080 table); task facts (unit mode)", "RE-KERNEL", "-")
r("lt8911exb_mode_to_timing", "pixel clock", "pclk_10khz = mode->clock / 10, local copy per call", "14850 on the unit", "R.003 (stock scales the static table in place: defect fixed); spec_interfaces.tsv 'pclk unit'", "RE-KERNEL", "Fixes cumulative scaling.")
r("lt8911exb_mode_valid", "pixel clock range", "44000..176000 kHz", "-", "framarchy lt8911exb_mode_valid", "FRAMARCHY", "RE threshold 8800 (R.047/R.048) is inside this range.")
r("lt8911exb_mode_valid", "sync width limit", "hsync and vsync width <= 255", "-", "R.020, R.094, R.095 (single byte registers)", "RE-KERNEL", "-")
r("lt8911exb_mode_valid", "no interlace", "MODE_NO_INTERLACE", "-", "spec timing tables are progressive only", "DESIGN", "-")
r("lt8911exb_atomic_get_input_bus_fmts", "bus format", "MEDIA_BUS_FMT_RGB888_1X24", "-", "framarchy; ov2.dts:224 bpp 24", "FRAMARCHY + DT-OV2", "-")
# soft reset
for rid, reg, val in [("R.024","0x8108","0x7f"),("R.029","0x8105","0x06"),("R.101","0x8103","0x7b"),("R.102","0x8103","0xff"),("R.118","0x8109","0xfc"),("R.119","0x8109","0xfd"),("R.144","0x810a","0xfc"),("R.145","0x810a","0xfe")]:
    r("lt8911exb_soft_reset", "register level reset (pre-step)", reg, val, rid, "RE-KERNEL", "Same value as RE; issued once before the full sequence (order is a design choice).")
r("lt8911exb_full_init", "delay before setup", "msleep(500)", "500 ms", "R.002", "RE-KERNEL", "-")
# video cfg
vc = [("R.007","0xa82d","0x88"),("R.008","0xa805","htotal>>8"),("R.009","0xa806","htotal&0xff"),("R.010","0xa807","(hs+hbp)>>8"),("R.011","0xa808","(hs+hbp)&0xff"),("R.012","0xa809","hs>>8"),("R.013","0xa80a","hs&0xff"),("R.014","0xa80b","hact>>8"),("R.015","0xa80c","hact&0xff"),("R.016","0xa80d","vtotal>>8"),("R.017","0xa80e","vtotal&0xff"),("R.018","0xa811","(vs+vbp)>>8"),("R.019","0xa812","(vs+vbp)&0xff"),("R.020","0xa814","vs&0xff"),("R.021","0xa815","vact>>8"),("R.022","0xa816","vact&0xff")]
for rid, reg, val in vc:
    r("lt8911exb_edp_video_cfg", "eDP main stream attribute", reg, val, rid + " (XBL compare 'eDP_Video_cfg' IDENTICAL)", "RE-KERNEL", "-")
r("lt8911exb_edp_video_cfg", "page select 0xa8", "0xff", "0xa8", "R.006", "RE-KERNEL", "Done by regmap range.")
ci = [("R.024","0x8108","0x7f"),("R.025","0x8149","0xff"),("R.027","0x825a","0x0e"),("R.029","0x8105","0x06"),("R.030","0x8143","0x00"),("R.031","0x8144","0x1f"),("R.032","0x8145","0xf7"),("R.033","0x8146","0xf6"),("R.034","0x8149","0x7f"),("R.036","0x8212","0x33"),("R.038","0x8232","0x51"),("R.039","0x8235","0x22"),("R.040","0x823a","0x77"),("R.041","0x823b","0x77"),("R.042","0x824c","0x0c"),("R.043","0x824d","0x00"),("R.045","0x826a","0x40"),("R.046","0x826b","0x40"),
      ("R.047","0x826e","0x82 when pclk_10khz < 8800 (postdiv 8)"),("R.048","0x826e","0x81 when pclk_10khz >= 8800 (postdiv 4)"),
      ("R.050","0x85a9","0x31"),("R.051","0x85aa","0x17"),("R.052","0x85ab","0xba"),("R.053","0x85ac","0xe1"),("R.054","0x85ad","0x47"),("R.055","0x85ae","0x01"),("R.056","0x85ae","0x11"),("R.058","0x85c0","0x01"),("R.059","0x85b0","0x00")]
for rid, reg, val in ci:
    r("lt8911exb_chip_init", "chip init part 1", reg, val, rid + " (XBL compare 'LT8911EXB_init part 1' IDENTICAL)", "RE-KERNEL", "-")
r("lt8911exb_chip_init", "MIPI RX lane count", "0xd000", "dsi_lanes % 4 (0x00 for 4 lanes)", "R.061 (0x00); framarchy (lanes % 4)", "RE-KERNEL + FRAMARCHY", "Unit: 4 lanes -> 0x00 = RE value.")
mr = [("R.062","0xd002","0x08"),("R.063","0xd008","0x00"),("R.064","0xd00c","0x80"),("R.065","0xd01c","0x80"),("R.066","0xd024","0x70"),("R.067","0xd031","0x0a"),("R.068","0xd025","0x90"),("R.069","0xd02a","0x3a"),("R.070","0xd021","0x4f"),("R.071","0xd022","0xff"),("R.072","0xd00a","0x02"),("R.073","0xd038","0x02"),("R.074","0xd039","0x04"),("R.075","0xd03a","0x08"),("R.076","0xd03b","0x10"),("R.077","0xd03f","0x04"),("R.078","0xd040","0x08"),("R.079","0xd041","0x10"),("R.080","0xd042","0x60"),("R.081","0xd01e","0x0a"),("R.082","0xd023","0xf0"),("R.083","0xd02b","0x80")]
for rid, reg, val in mr:
    r("lt8911exb_chip_init", "MIPI RX digital", reg, val, rid, "RE-KERNEL", "-")
r("lt8911exb_chip_init", "PCR M", "0xd026", "((pclk_10khz & 0xffff) * postdiv / 2500) & 0xff; unit 23 (0x17)", "R.084", "RE-KERNEL", "-")
r("lt8911exb_chip_init", "PCR M test pattern bit", "0xd026", "pcr_m | 0x80 when test_pattern", "framarchy lt8911exb_setup rx[] 0xd026", "FRAMARCHY", "Only with module param test_pattern=1.")
tm = [("R.086","0xd00d","vtotal>>8"),("R.087","0xd00e","vtotal&0xff"),("R.088","0xd00f","vact>>8"),("R.089","0xd010","vact&0xff"),("R.090","0xd011","htotal>>8"),("R.091","0xd012","htotal&0xff"),("R.092","0xd013","hact>>8"),("R.093","0xd014","hact&0xff"),("R.094","0xd015","vs&0xff"),("R.095","0xd016","hs&0xff"),("R.096","0xd017","vfp>>8"),("R.097","0xd018","vfp&0xff"),("R.098","0xd019","hfp>>8"),("R.099","0xd01a","hfp&0xff")]
for rid, reg, val in tm:
    r("lt8911exb_mipi_video_timing", "MIPI RX timing", reg, val, rid, "RE-KERNEL", "-")
tp = [("R.101","0x8103","0x7b"),("R.102","0x8103","0xff"),("R.104","0x8719","0x31"),("R.105","0x871a","0x1b"),("R.106","0x871b","0x00"),("R.107","0x871c","0x00"),("R.109","0x8209","0x00"),("R.110","0x8202","0x42"),("R.111","0x8203","0x00"),("R.112","0x8203","0x01"),("R.113","0x820a","0x1b"),("R.114","0x8204","0x2a"),("R.116","0x870c","0x10"),("R.118","0x8109","0xfc"),("R.119","0x8109","0xfd"),("R.121","0x870c","0x11"),("R.123","0x8713","0x83"),("R.124","0x8714","0x41"),("R.125","0x8716","0x0a"),("R.126","0x8718","0x0a"),("R.127","0x8719","0x33")]
for rid, reg, val in tp:
    note = "-"
    if rid in ("R.109","R.123","R.124","R.125","R.126","R.127"):
        note = "Stock condition PanelType != 12. Unit PanelType 0 (XBL compare 'table select'), so always written."
    if rid == "R.123":
        note += " Reads back 0x03 (bit 7 self-clears)."
    r("lt8911exb_chip_init", "TX PLL setup", reg, val, rid + " (XBL compare 'LT8911EXB_init part 2' IDENTICAL)", "RE-KERNEL", note)
r("lt8911exb_chip_init", "TX PLL lock poll", "read 0x8737 bit 1, 5 tries, 5 ms before each", "-", "R.129 (XBL X.143)", "RE-KERNEL", "usleep_range(5000, 6000) replaces msleep(5) (checkpatch).")
for rid, reg, val in [("R.137","0x871a","0x36"),("R.139","0x820a","0x36"),("R.140","0x8204","0x3a")]:
    r("lt8911exb_chip_init", "TX PLL locked path", reg, val, rid, "RE-KERNEL", "-")
for rid, reg, val in [("R.131","0x8109","0xfc"),("R.132","0x8109","0xfd"),("R.134","0x870c","0x10"),("R.135","0x870c","0x11")]:
    r("lt8911exb_chip_init", "TX PLL retry path", reg, val, rid, "RE-KERNEL", "-")
for rid, reg, val in [("R.142","0x8107","0xfe"),("R.143","0x8107","0xff"),("R.144","0x810a","0xfc"),("R.145","0x810a","0xfe"),("R.147","0x8211","0x00"),("R.148","0x8213","0x10"),("R.149","0x8214","0x0c"),("R.150","0x8214","0x08"),("R.151","0x8213","0x20"),("R.153","0x820e","0x35")]:
    r("lt8911exb_chip_init", "TX PHY setup", reg, val, rid, "RE-KERNEL", "-")
r("lt8911exb_chip_init", "video source (normal)", "0xa827", "0x10", "R.155; SpacemiT line 729 (0x10 = MIPI video)", "RE-KERNEL", "-")
r("lt8911exb_chip_init", "video source (test pattern)", "0xa824 / 0xa825 / 0xa827", "0x50 / 0x70 / 0x50", "framarchy lt8911exb_setup; SpacemiT lines 720-722 (0x50 = pattern)", "FRAMARCHY + SPACEMIT", "Only with module param test_pattern=1.")
for rid, reg, val in [("R.156","0xa817","0x10"),("R.157","0xa818","0x20"),("R.159","0xa000","0x00"),("R.160","0xa001","0x80")]:
    r("lt8911exb_chip_init", "eDP TX digital", reg, val, rid, "RE-KERNEL", "framarchy uses other values (0xa000 = 0x08, 0xa001 = 0x00); the RE values are used.")
r("lt8911exb_full_init", "scrambler mode", "DPCD 0x10a bit 0 via AUX -> ctx->scramble", "-", "R.161-R.179; spec_interfaces.tsv 'ScrambleMode'", "RE-KERNEL", "On AUX failure: scramble = 0 (stock DpcdRead returns 0).")
lt = [("R.181/R.182","0x85a1","0x82 if scramble else 0x02"),("R.184","0xac00","0x60"),("R.186","0xa62a","0x00"),("R.188","0x8107","0xfe"),("R.189","0x8107","0xff"),("R.190","0x810a","0xfc"),("R.191","0x810a","0xfe"),("R.193","0x851a","0x02"),("R.195","0xac00","0x64"),("R.196","0xac01","0x0a"),("R.197","0xac0c","0x85"),("R.198","0xac0c","0xc5")]
for rid, reg, val in lt:
    note = "-"
    if rid == "R.193":
        note = "Fixed 2 eDP lanes (RE fixed value; framarchy register meaning 'edp_lanes'). Link rate found by hardware training."
    r("lt8911exb_link_train", "start link training", reg, val, rid + " (XBL compare 'link_train' IDENTICAL)", "RE-KERNEL", note)
for rid, reg, val in [("R.200","0x8222","swing1[level]"),("R.201","0x8223","swing2[level]"),("R.202","0x8224","0x80"),("R.203","0x8225","0x00"),("R.204","0x8226","swing1[level]"),("R.205","0x8227","swing2[level]"),("R.206","0x8228","0x80"),("R.207","0x8229","0x00")]:
    r("lt8911exb_tx_swing", "TX swing preset", reg, val, rid, "RE-KERNEL", "Level 6 -> 0x82/0x20. XBL level 4 -> 0x82/0x80 (XBL X.214-X.219).")
r("lt8911exb_tx_swing", "swing tables", "swing1 / swing2 (13 entries each)", "83 82 82 82 82 82 82 82 81 80 80 80 80 / 00 e0 c0 a0 80 40 20 00 00 e0 c0 a0 80", "lt8911exb_reconstructed.c:85-95; XBL 0x56390/0x5639d identical", "RE-KERNEL + XBL", "Swing_Setting2 tail bytes 13/14 (0x00) are not used; max level 12.")
r("lt8911exb_link_train_check", "link result poll", "read 0xac82; done = bit 5; ok = (val & 0x1f) == 0x1e; 10 tries x 100 ms", "-", "R.209", "RE-KERNEL", "-")
for rid, reg, val in [("R.211","0xac00","0x00"),("R.212","0xac01","0x0a"),("R.213","0xac14","0x80"),("R.214","0xac14","0x81"),("R.215","0xac14","0x84 (after 50 ms)"),("R.216","0xac14","0xc0 (after 50 ms)")]:
    r("lt8911exb_link_train_check", "retrain on failure", reg, val, rid, "RE-KERNEL", "-")
r("lt8911exb_link_train_result", "link result report", "poll 0xac82 (10 x 100 ms); log 0xac83 rate, 0xac84 lane count", "-", "R.219-R.222 (R.217/R.218 reads merged here)", "RE-KERNEL", "-")
vck = [("R.224","0x851d","0x00"),("R.225","0x8540","0xf7"),("R.226","0x8541","0x30"),("R.227/R.228","0x85a1","0x82 if scramble else 0x02"),("R.230","0x8109","0x7d"),("R.231","0x8109","0xfd")]
for rid, reg, val in vck:
    r("lt8911exb_video_check", "video check setup", reg, val, rid, "RE-KERNEL", "-")
r("lt8911exb_video_check", "measure wait", "msleep(200)", "200 ms", "R.233 condition (msleep(200) @0x7a5250)", "RE-KERNEL", "framarchy uses 30 ms; RE value used.")
r("lt8911exb_video_check", "measurements", "0x8550 == 0x03 -> byte clock 0x854d..0x854f; vtotal 0x8576/0x8577; hact (0xd082/0xd083)/3; vact 0xd085/0xd086", "-", "R.233-R.243", "RE-KERNEL", "-")
r("lt8911exb_pcr_status", "PCR status", "read 0xd087 bit 4", "-", "R.244-R.245", "RE-KERNEL", "-")
# handoff
r("lt8911exb_handoff", "check TX PLL", "read 0x8737 bit 1", "-", "R.129 / XBL X.143", "RE-KERNEL", "-")
r("lt8911exb_handoff", "check link training", "read 0xac82: bit 5 set and (val & 0x1f) == 0x1e", "-", "R.209 / XBL X.223", "RE-KERNEL", "-")
r("lt8911exb_handoff", "keep scrambler mode", "read 0x85a1 bit 7", "-", "R.181/R.182 and XBL X.195/X.196 (XBL writes 0x82 or 0x02)", "INFERENCE", "Readback of a register that XBL wrote. Avoids an AUX access before the decision.")
r("lt8911exb_handoff", "check video", "video check; measured vtotal within +-5 (exclusive) of mode vtotal", "-", "N.021-N.023 (MainLoop vtotal window); R.223-R.243", "RE-KERNEL", "-")
for rid, reg, val in [("N.024 (= R.101)","0x8103","0x7b"),("N.025 (= R.102)","0x8103","0xff"),("N.027 (= R.007)","0xa82d","0x88")]:
    r("lt8911exb_pcr_reset", "PCR reset after DSI restart", reg, val, rid, "RE-KERNEL", "Stock MainLoop has no caller (N rows); the values equal live R rows.")
r("lt8911exb_handoff", "after PCR reset", "video check again + PCR status; failure -> soft-reset fallback with log", "-", "R.223-R.245; task requirement 2", "RE-KERNEL + DESIGN", "-")
r("lt8911exb_gpio_reset", "reset pulse", "assert reset, 50 ms, release, 50 ms", "50 ms / 50 ms", "XBL gpio_power_sequence.tsv G.37-G.42 (TLMM 90 low ... 50 ms ... high, 50 ms)", "XBL", "Stock kernel would use 100/100 ms (R.004) but never runs it.")
# AUX
r("lt8911exb_aux_xfer", "AUX setup", "0xac00 = 0x20; 0xa62a = 0x01", "-", "R.162, R.164 (XBL X.261/X.263 after training, display stays up)", "RE-KERNEL + XBL", "-")
r("lt8911exb_aux_xfer", "AUX request header", "0xa62b = request<<4 | addr[19:16]", "0x90 native read, 0x80 native write, 0x50/0x10 I2C read, 0x40/0x00 I2C write", "R.166 (0x90); N.002 (0x80); SpacemiT lt8911exb_read_edid (0x40, 0x50, 0x10)", "RE-KERNEL + SPACEMIT", "Matches DP AUX request codes (DP_AUX_* << 4).")
r("lt8911exb_aux_xfer", "AUX address and length", "0xa62b = addr[15:8], addr[7:0], size-1", "-", "R.167-R.169; SpacemiT (0x0f for 16 bytes)", "RE-KERNEL + SPACEMIT", "-")
r("lt8911exb_aux_xfer", "AUX write payload", "0xa62b = data bytes", "-", "N.006", "RE-KERNEL", "Up to 16 bytes (DP max).")
r("lt8911exb_aux_xfer", "AUX start", "0xa62c", "0x00", "R.170 / N.007", "RE-KERNEL", "-")
r("lt8911exb_aux_xfer", "AUX wait", "50 ms read, 20 ms write", "-", "R.171 (msleep(50)); N.008 (msleep(20))", "RE-KERNEL", "Slow EDID read (about 0.5 s).")
r("lt8911exb_aux_xfer", "AUX done check", "(0xa625 & 0x0f) == 0x0c else AUX reset + -ETIMEDOUT", "-", "R.171, R.173-R.177", "RE-KERNEL", "-")
r("lt8911exb_aux_reset", "AUX reset", "0x8107 fe/ff, 0x810a fc/fe", "-", "R.174-R.177", "RE-KERNEL", "-")
r("lt8911exb_aux_xfer", "AUX reply info", "read 0xa639 (log only)", "-", "R.172 (stock expects 0x22 for 1-byte native read); SpacemiT (0x31 for I2C read)", "RE-KERNEL + SPACEMIT", "Meaning UNKNOWN; not used as a gate.")
r("lt8911exb_aux_xfer", "AUX reply header", "first FIFO byte; msg->reply = byte >> 4", "-", "R.178 (first 0xa62b read discarded); SpacemiT (first byte discarded)", "INFERENCE", "DP spec reply header layout.")
r("lt8911exb_aux_xfer", "AUX read payload", "next size bytes of 0xa62b", "-", "R.179; SpacemiT 16-byte loop", "RE-KERNEL + SPACEMIT", "-")
r("lt8911exb_aux_xfer", "address-only transfer", "ACK without bus traffic", "-", "no RE or reference row (FIFO always has a length byte)", "DESIGN", "Risk: no I2C STOP on the AUX bus.")
r("lt8911exb_aux_xfer", "unsupported request", "I2C write-status-update -> -EOPNOTSUPP", "-", "no RE row", "DESIGN", "-")
# debug
r("module param", "test_pattern", "bool, 0444", "-", "framarchy test_pattern", "FRAMARCHY", "-")
r("lt8911exb_regs_show", "debugfs dump", "pages 0x81 0x82 0x85 0x87 0xa0 0xa6 0xa8 0xac 0xd0, regs 0x00-0xfe; 0xa62b skipped", "-", "task requirement 4; spec_interfaces.tsv 'page model' (page list)", "DESIGN", "0xa62b read pops the AUX FIFO.")
# defects fixed
r("-", "stock defect: pclk scaling", "no in-place change of a static table", "-", "R.003; spec_interfaces.tsv 'pclk scaling'", "RE-KERNEL", "Fixed.")
r("-", "stock defect: NULL timing", "timing is a local struct from the mode; no global pointer", "-", "spec_interfaces.tsv 'sysfs read' (MIPI_Timing NULL deref)", "RE-KERNEL", "Fixed. No sysfs node.")
r("-", "stock defect: buffer leak", "regmap I2C, no kmalloc per write", "-", "spec_interfaces.tsv 'write buffer'", "RE-KERNEL", "Fixed.")
r("-", "stock defect: kobject leak", "no global kobject", "-", "spec_interfaces.tsv 'kobject leak'", "RE-KERNEL", "Fixed.")
r("-", "omitted: DpcdRead(0x202) after init", "not done", "-", "XBL compare 'call order in init' (value not used)", "XBL", "No effect on chip state.")
r("-", "omitted: framarchy extra DPCD writes 0x10a/0x102 before training", "not done", "-", "framarchy lt8911exb_link_train; RE R.180-R.198 has none", "RE-KERNEL", "RE sequence is used.")
# board DT
r("gt6-lt8911exb-display.dtsi", "simple-framebuffer", "reg 0x5c000000 size 0x7e9000, 1920x1080, stride 7680, x8r8g8b8", "-", "splash_framebuffer.tsv (framebuffer base, size used, stride, format rows)", "XBL", "-")
r("gt6-lt8911exb-display.dtsi", "splash reserved memory", "&cont_splash_mem reg 0x5c000000 size 0xf00000 no-map", "-", "splash_framebuffer.tsv 'DisplaySplashBufferInfo'; sm6125.dtsi cont_splash_mem", "XBL + UPSTREAM", "Overrides the existing node; no second node (overlap).")
r("gt6-lt8911exb-display.dtsi", "bridge node", "&i2c1 (i2c@4a84000) bridge@29, status disabled", "0x29", "spec_interfaces.tsv 'slave address'/'bus'; sm6125.dtsi line 897 label i2c1", "RE-KERNEL + UPSTREAM", "-")
r("gt6-lt8911exb-display.dtsi", "I2C speed", "clock-frequency 100000", "100 kHz", "spec_interfaces.tsv 'bus' (qcom,clk-freq-out 100000); XBL compare (100 kHz)", "RE-KERNEL + XBL", "-")
r("gt6-lt8911exb-display.dtsi", "init mode on the unit", "lontium,init-mode = handoff", "-", "XBL compare 'run gate' (XBL trains the link); task facts", "DESIGN", "Fallback to soft-reset is automatic.")
r("gt6-lt8911exb-display.dtsi", "eDP panel", "aux-bus/panel compatible edp-panel, no-hpd, always-on fixed supply", "-", "task requirement 3; XBL G.05/G.06 (TLMM 84 high, effect UNKNOWN)", "DESIGN", "-")

with open(out, "w") as f:
    f.write("\t".join(H) + "\n")
    for i, row in enumerate(rows, 1):
        f.write("\t".join(["D.%03d" % i] + row) + "\n")
print(len(rows))
