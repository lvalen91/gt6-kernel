#!/bin/bash
# Build sm6125.dtsi + gt6-camera-inputs.dtsi with the nodes enabled and validate.
B=~/kernel/build-ack618-lt8911; T=~/kernel/trees/ack-6.18; X=$B/camtest; mkdir -p $X
cat > $T/arch/arm64/boot/dts/qcom/gt6-camtest.dts <<'DTS'
/dts-v1/;
#include "sm6125.dtsi"
#include "gt6-camera-inputs.dtsi"
/ {
	model = "GT6 camera input test";
	compatible = "qcom,sm6125";
	chassis-type = "embedded";
};
&{/i2c-cci-master1} { status = "okay"; };
&{/i2c-cci-master0} { status = "okay"; };
&pr2000 { status = "okay"; };
&lt8918 { status = "okay"; };
DTS
cd $T
cpp -nostdinc -undef -D__DTS__ -x assembler-with-cpp -I include -I arch/arm64/boot/dts/qcom -I scripts/dtc/include-prefixes arch/arm64/boot/dts/qcom/gt6-camtest.dts -o $X/gt6-camtest.pre.dts
$B/scripts/dtc/dtc -@ -I dts -O dtb -Wno-unique_unit_address -o $X/gt6-camtest.dtb $X/gt6-camtest.pre.dts 2>&1 | grep -i "cci-master\|pr2000\|lt8918\|5c\b\|bridge@20\|video-decoder\|gt6_pr2000\|error" ; echo dtc_exit=${PIPESTATUS[0]}
rm -f $T/arch/arm64/boot/dts/qcom/gt6-camtest.dts
S=$B/dtcheck/Documentation/devicetree/bindings/processed-schema.json
ls -la $S
$B/venv/bin/dt-validate -s $S $X/gt6-camtest.dtb 2>&1 | grep -i "cci-master\|pr2000\|lt8918\|video-decoder\|bridge@20\|gt6-pr2000" ; echo validate_done
