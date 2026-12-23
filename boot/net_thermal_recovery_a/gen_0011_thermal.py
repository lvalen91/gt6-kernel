#!/usr/bin/env python3
# Make the sm6125.dtsi change of patch 0011 (tsens0, cpufreq-hw, cpu
# cooling cells, thermal zones). Source: re/platform/07_thermal_cpufreq/
# upstream_618.tsv U.05, U.10, U.12, U.13, U.16-U.20; DECISIONS.md D25-D28, D49.
# Usage: gen_0011_thermal.py <in sm6125.dtsi> <out sm6125.dtsi>
import re
import sys

src, dst = sys.argv[1], sys.argv[2]
s = open(src).read()


def once(old, new):
    global s
    if s.count(old) != 1:
        sys.exit("anchor count %d: %r" % (s.count(old), old[:60]))
    s = s.replace(old, new)


once("#include <dt-bindings/power/qcom-rpmpd.h>\n",
     "#include <dt-bindings/power/qcom-rpmpd.h>\n"
     "#include <dt-bindings/thermal/thermal.h>\n")

# cpu nodes: clocks, freq domain, cooling cells (U.12, U.13)
for n in range(8):
    dom = 0 if n < 4 else 1
    pat = re.compile(r"(\t\tcpu%d: cpu@[0-9]+ \{\n(?:.*\n)*?\t\t\tenable-method = \"psci\";\n)" % n)
    m = pat.search(s)
    if not m:
        sys.exit("cpu%d anchor" % n)
    add = ("\t\t\tclocks = <&cpufreq_hw %d>;\n"
           "\t\t\tqcom,freq-domain = <&cpufreq_hw %d>;\n"
           "\t\t\t#cooling-cells = <2>;\n") % (dom, dom)
    s = s[:m.end()] + add + s[m.end():]

# tsens0 after spmi_bus, before rpm_msg_ram (U.05, U.06)
once("\t\trpm_msg_ram: sram@45f0000 {",
     "\t\ttsens0: thermal-sensor@4411000 {\n"
     "\t\t\tcompatible = \"qcom,sm6125-tsens\", \"qcom,tsens-v2\";\n"
     "\t\t\treg = <0x04411000 0x1ff>,\n"
     "\t\t\t      <0x04410000 0x8>;\n"
     "\t\t\t#qcom,sensors = <16>;\n"
     "\t\t\tinterrupts = <GIC_SPI 275 IRQ_TYPE_LEVEL_HIGH>,\n"
     "\t\t\t\t     <GIC_SPI 190 IRQ_TYPE_LEVEL_HIGH>;\n"
     "\t\t\tinterrupt-names = \"uplow\", \"critical\";\n"
     "\t\t\t#thermal-sensor-cells = <1>;\n"
     "\t\t};\n\n"
     "\t\trpm_msg_ram: sram@45f0000 {")

# cpufreq_hw after intc (U.10, U.11)
once("\t\tintc: interrupt-controller@f200000 {\n"
     "\t\t\tcompatible = \"arm,gic-v3\";\n"
     "\t\t\treg = <0x0f200000 0x20000>,\n"
     "\t\t\t      <0x0f300000 0x100000>;\n"
     "\t\t\t#interrupt-cells = <3>;\n"
     "\t\t\tinterrupt-controller;\n"
     "\t\t\tinterrupts = <GIC_PPI 9 IRQ_TYPE_LEVEL_HIGH>;\n"
     "\t\t};\n",
     "\t\tintc: interrupt-controller@f200000 {\n"
     "\t\t\tcompatible = \"arm,gic-v3\";\n"
     "\t\t\treg = <0x0f200000 0x20000>,\n"
     "\t\t\t      <0x0f300000 0x100000>;\n"
     "\t\t\t#interrupt-cells = <3>;\n"
     "\t\t\tinterrupt-controller;\n"
     "\t\t\tinterrupts = <GIC_PPI 9 IRQ_TYPE_LEVEL_HIGH>;\n"
     "\t\t};\n\n"
     "\t\tcpufreq_hw: cpufreq@f521000 {\n"
     "\t\t\tcompatible = \"qcom,sm6125-cpufreq-hw\", \"qcom,cpufreq-hw\";\n"
     "\t\t\treg = <0x0f521000 0x1000>, <0x0f523000 0x1000>;\n"
     "\t\t\treg-names = \"freq-domain0\", \"freq-domain1\";\n"
     "\t\t\tclocks = <&rpmcc RPM_SMD_XO_CLK_SRC>, <&gcc GPLL0_OUT_EARLY>;\n"
     "\t\t\tclock-names = \"xo\", \"alternate\";\n"
     "\t\t\t#freq-domain-cells = <1>;\n"
     "\t\t\t#clock-cells = <1>;\n"
     "\t\t};\n")

# thermal zones (U.16-U.20). Each zone has a critical trip at 115 C;
# the cpu zones also have a passive trip (D49).
CPUS_ALL = ["cpu%d" % i for i in range(8)]
zones = [
    # name, hw_id, passive temp, cooled cpus
    ("aoss0", 0, None, []),
    ("cdsp", 1, None, []),
    ("wlan", 2, None, []),
    ("camera", 3, None, []),
    ("video", 4, None, []),
    ("cpuss0", 6, 95000, CPUS_ALL),
    ("cpuss1", 7, 110000, ["cpu5", "cpu7"]),
    ("cpuss2", 8, 110000, ["cpu4", "cpu6"]),
    ("cpu4", 9, 110000, ["cpu4"]),
    ("cpu5", 10, 110000, ["cpu5"]),
    ("cpu6", 11, 110000, ["cpu6"]),
    ("cpu7", 12, 110000, ["cpu7"]),
    ("mdm-core", 13, None, []),
    ("display", 14, None, []),
    ("gpu", 15, None, []),
]
lab = lambda z: z.replace("-", "_")
tz = ["\tthermal-zones {\n"]
for name, hw, ptemp, cpus in zones:
    t = []
    t.append("\t\t%s-thermal {\n" % name)
    t.append("\t\t\tpolling-delay-passive = <100>;\n")
    t.append("\t\t\tpolling-delay = <1000>;\n")
    t.append("\t\t\tthermal-sensors = <&tsens0 %d>;\n\n" % hw)
    t.append("\t\t\ttrips {\n")
    if ptemp:
        t.append("\t\t\t\t%s_alert0: trip-point0 {\n" % lab(name))
        t.append("\t\t\t\t\ttemperature = <%d>;\n" % ptemp)
        t.append("\t\t\t\t\thysteresis = <2000>;\n")
        t.append("\t\t\t\t\ttype = \"passive\";\n")
        t.append("\t\t\t\t};\n\n")
    t.append("\t\t\t\t%s_crit: %s-crit {\n" % (lab(name), name))
    t.append("\t\t\t\t\ttemperature = <115000>;\n")
    t.append("\t\t\t\t\thysteresis = <0>;\n")
    t.append("\t\t\t\t\ttype = \"critical\";\n")
    t.append("\t\t\t\t};\n")
    t.append("\t\t\t};\n")
    if ptemp:
        t.append("\n\t\t\tcooling-maps {\n")
        t.append("\t\t\t\tmap0 {\n")
        t.append("\t\t\t\t\ttrip = <&%s_alert0>;\n" % lab(name))
        devs = ["<&%s THERMAL_NO_LIMIT THERMAL_NO_LIMIT>" % c for c in cpus]
        t.append("\t\t\t\t\tcooling-device = " + (",\n\t\t\t\t\t\t\t ".join(devs)) + ";\n")
        t.append("\t\t\t\t};\n")
        t.append("\t\t\t};\n")
    t.append("\t\t};\n")
    tz.append("".join(t))
tz_block = "\n".join(tz) + "\t};\n\n"
once("\ttimer {\n\t\tcompatible = \"arm,armv8-timer\";",
     tz_block + "\ttimer {\n\t\tcompatible = \"arm,armv8-timer\";")

open(dst, "w").write(s)
