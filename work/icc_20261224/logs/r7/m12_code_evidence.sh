#!/bin/bash
# Round 7 ICC check (R02), step 12: save the ACK code lines that the decision on the
# consumer votes uses (git show HEAD:<path> of the clean ACK clone, HEAD 58e1a36bc54c),
# and the absence search for interconnect code in simplefb and sysfb.
set -uo pipefail
A=~/gt6-gki-study/ack
cd "$A"
echo "HEAD $(git rev-parse HEAD); status lines: $(git status --porcelain | wc -l)"
show() { echo "=== $1:$2-$3"; git show "HEAD:$1" | sed -n "$2,$3p" | nl -ba -v "$2"; }
show drivers/interconnect/core.c 290 299
show drivers/interconnect/core.c 377 381
show drivers/interconnect/core.c 1058 1082
show drivers/interconnect/core.c 1182 1222
show drivers/interconnect/core.c 1240 1241
show drivers/interconnect/qcom/icc-rpm.c 51 51
show drivers/interconnect/qcom/icc-rpm.c 378 384
show drivers/interconnect/qcom/icc-rpm.c 460 464
show drivers/interconnect/qcom/icc-rpm.c 586 597
show drivers/clk/qcom/clk-smd-rpm.c 190 197
show drivers/clk/qcom/clk-smd-rpm.c 564 571
show drivers/clk/qcom/clk-smd-rpm.c 1193 1198
show drivers/clk/qcom/clk-smd-rpm.c 1376 1383
show drivers/clk/qcom/clk-smd-rpm.c 1404 1406
show drivers/base/core.c 1681 1688
show drivers/base/dd.c 259 263
show drivers/of/property.c 1382 1382
show drivers/ufs/host/ufs-qcom.c 1471 1489
show drivers/usb/dwc3/dwc3-qcom-legacy.c 48 53
show drivers/usb/dwc3/dwc3-qcom-legacy.c 250 273
show drivers/usb/dwc3/dwc3-qcom-legacy.c 822 824
show drivers/tty/serial/qcom_geni_serial.c 1627 1632
echo "=== absence: git grep -n -i -E 'interconnect|icc_' -- drivers/video/fbdev/simplefb.c drivers/gpu/drm/sysfb/ drivers/firmware/sysfb.c"
git grep -n -i -E 'interconnect|icc_' HEAD -- drivers/video/fbdev/simplefb.c drivers/gpu/drm/sysfb/ drivers/firmware/sysfb.c
echo "git grep rc=$? (1 = no match)"
echo "=== absence: bwmon in sm6125.dtsi"
git grep -n bwmon HEAD -- arch/arm64/boot/dts/qcom/sm6125.dtsi
echo "git grep rc=$? (1 = no match)"
echo "m12 done"
