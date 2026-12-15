#!/bin/bash
# Compile a test board DT (sm6125.dtsi + GT6 fragment) and validate it.
T=~/kernel/trees/ack-6.18
B=~/kernel/build-ack618-lt8911
D=$B/dtcheck
L=$B/dts_test_${1:-1}.log
export PATH=$B/venv/bin:$PATH
cd $T
cat > $D/gt6-test.dts <<'DTS'
/dts-v1/;
#include "sm6125.dtsi"
#include "gt6-lt8911exb-display.dtsi"
/ {
	model = "GT6-CAR test";
	compatible = "qcom,sm6125";
	chassis-type = "embedded";
};
/* enable the DRM path for the test, so the bridge node is checked */
&lt8911exb { status = "okay"; };
&i2c1 { status = "okay"; };
DTS
: > $L
echo "### CMD: cpp + dtc gt6-test.dts" >> $L
cpp -nostdinc -undef -D__DTS__ -x assembler-with-cpp -I arch/arm64/boot/dts/qcom -I include -I scripts/dtc/include-prefixes $D/gt6-test.dts -o $D/gt6-test.pp.dts >> $L 2>&1
$D/scripts/dtc/dtc -@ -I dts -O dtb -W no-unit_address_vs_reg -o $D/gt6-test.dtb $D/gt6-test.pp.dts >> $L 2>&1
echo "### EXIT: $?" >> $L
echo "### CMD: dt-validate (lontium,lt8911exb schema + full processed schema, filtered to the new nodes)" >> $L
dt-validate -s $D/Documentation/devicetree/bindings/processed-schema.json $D/gt6-test.dtb > $D/validate_all.txt 2>&1
echo "### EXIT: $?" >> $L
grep -iE "bridge@29|lt8911|framebuffer@5c000000|regulator-edp|panel|dsi@5e94000|memory@5c000000" $D/validate_all.txt >> $L
echo "### total validate lines: $(wc -l < $D/validate_all.txt)" >> $L
cat $L
