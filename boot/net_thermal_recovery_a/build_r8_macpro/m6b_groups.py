#!/usr/bin/env python3
"""Round 8: put each symbol that symdiff.py reports as "was on, now off" in a group.

Usage: m6b_groups.py SYMDIFF_TSV CONFIG_NEW FRAGMENT
Groups: named in the fragment; platform name in the symbol; subsystem prefix; other.
"""
import collections
import re
import sys

rows = [l.rstrip("\n").split("\t") for l in open(sys.argv[1], encoding="utf-8")]
frag = set(re.findall(r"^# (CONFIG_\w+) is not set$", open(sys.argv[3], encoding="utf-8").read(), re.M))
on = [r for r in rows if r[1] not in ("n", "absent") and r[2] in ("n", "absent")]
other_way = [r for r in rows if r not in on and not (r[1] == "n" and r[2] == "absent")]
VENDOR = re.compile(r"(?:^|_)(ACTIONS|OWL|S500|S700|S900|AIROHA|EN7581|AN7583|ALPINE|APPLE|ARTPEC\w*|AXIADO|BCM\w*|BRCM\w*|BRCMSTB\w*|IPROC|RASPBERRYPI\w*|CLK_RASPBERRYPI|BERLIN\w*|BITMAIN|BM1880|BLAIZE\w*|CIX|SKY1|EXYNOS\w*|SAMSUNG|S3C\w*|S5P\w*|HISI\w*|HI3\w*|HI6\w*|HIX5HD2|HNS\w*|KIRIN\w*|STUB_CLK_HI\w*|INTEL_SOCFPGA|SOCFPGA\w*|STRATIX10\w*|AGILEX\w*|K3|TI_\w*|TI|OMAP\w*|DAVINCI\w*|KEYSTONE\w*|AM654|J721E|CADENCE\w*|CDNS\w*|KEEMBAY|LAN969X|SPARX5\w*|OCELOT|LG1K|MA35\w*|NUVOTON|MEDIATEK\w*|MTK\w*|MT\d\w*|MESON\w*|AMLOGIC\w*|GXBB|AXG|G12A|MICROCHIP|MCHP\w*|MMP\w*|PXA\w*|MVEBU\w*|ARMADA\w*|MARVELL\w*|MV\w*|NPCM\w*|WPCM\w*|IMX\w*|MXC\w*|MXS\w*|LAYERSCAPE\w*|FSL\w*|S32\w*|QORIQ|NXP|VF610\w*|LS\w*|PENSANDO|REALTEK|RTD\w*|RENESAS\w*|RCAR\w*|RZ\w*|SH_\w*|R8A\w*|R9A\w*|R7S\w*|ROCKCHIP\w*|RK\w*|SEATTLE|SOPHGO\w*|CV18\w*|SPRD\w*|UMS\w*|STM32\w*|SUNXI\w*|SUN\w*|AXP20X\w*|SYNQUACER\w*|SNI_\w*|SOCIONEXT\w*|TEGRA\w*|NVIDIA\w*|TESLA\w*|THUNDER\w*|CAVIUM\w*|OCTEON\w*|UNIPHIER\w*|VEXPRESS\w*|VISCONTI\w*|TOSHIBA_VISCONTI|TMPV770X|XGENE\w*|ZYNQ\w*|XILINX\w*|XLNX\w*|ARASAN|BEAGLEPLAY|CHROME\w*|CROS_EC\w*)(?:_|$)")
groups = collections.defaultdict(list)
for s, a, b in on:
    n = s[len("CONFIG_"):]
    if s in frag:
        g = "1 named in the fragment"
    elif re.search(r"QCOM|MSM|SM6125|SDM|SC7|SC8|SM8|QCS|QCM|X1E|APQ|WCD|WSA|QDSP|LPASS|ATH1|ADRENO|SPMI|GENI|QUP", n):
        g = "2 Qualcomm related"
    elif VENDOR.search(n):
        g = "3 name of another platform"
    else:
        g = "4 other: " + n.split("_")[0]
    groups[g].append(n)
print("# %d rows: %d on->off, %d n->absent, %d other" % (
    len(rows), len(on), len(rows) - len(on) - len(other_way), len(other_way)))
for g in sorted(groups):
    print("%s\t%d\t%s" % (g, len(groups[g]), " ".join(groups[g])))
for r in other_way:
    print("other\t" + "\t".join(r))
