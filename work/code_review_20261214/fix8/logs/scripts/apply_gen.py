#!/usr/bin/env python3
"""String replacements in the generator files. Each pattern must match once.

usage: apply_gen.py <generator dir>
"""
import sys

G = sys.argv[1]
ED = {
    "gen_cam_tables.py": [
        ('''        # The text has the same limit as a comment from the spec TSV.
''',
         '''        # Limits of the text after "step N: ": 1 to 40 printable ASCII
        # characters, and no "*/" or "/*". A comment from the spec TSV (see
        # the computed steps of the LT8918 part) has the same limits. That
        # text is the part of the cell before the first ";", without the
        # "W " and cut to 40 characters.
'''),
        ('''WRITE = re.compile(r"W (0x[0-9a-f]{2})")
''',
         '''WRITE = re.compile(r"W (0x[0-9a-f]{2})")
# A computed cell: "W ", then printable ASCII text that starts and ends with
# a character that is not a space.
COMPUTED = re.compile(r"W [!-~](?:[ -~]*[!-~])?")
'''),
        ('''        if val.startswith("W "):
            # A row of comment_overrides.tsv replaces the text from the spec TSV.
            text = overrides.get(("lt8918", st))
            if text is None:
                text = "step %d: %s" % (st, val[2:].split(";")[0].strip()[:40])
            else:
''',
         '''        if val.startswith("W "):
            if not COMPUTED.fullmatch(val):
                die("bad computed cell at lt8918 step %d (%r)" % (st, val))
            # A row of comment_overrides.tsv replaces the text from the spec TSV.
            text = overrides.get(("lt8918", st))
            if text is None:
                ctext = val[2:].split(";")[0].strip()[:40]
                if ("*/" in ctext or "/*" in ctext
                        or not OVR_TEXT.fullmatch(ctext)):
                    die("bad comment text at lt8918 step %d (%r)" % (st, val))
                text = "step %d: %s" % (st, ctext)
            else:
'''),
    ],
    "patch_check.sh": [
        ('''#   The script refuses kernel/review/ and the paths with //, /./ or a /. end.
''',
         '''#   The script refuses kernel/review/, the paths with //, /./, .. or
#   build-ack618-, and a /. end.
'''),
        ('''	# Refuse the review root and the paths with //, /./ or a /. end.
''',
         '''	# The line above refuses the paths with .. or build-ack618-.
	# Refuse the review root and the paths with //, /./ or a /. end.
'''),
    ],
    "comment_overrides.tsv": [
        ('''(step 95: W 0x10 if FlagNormalMode; if not, W 0x0c)''',
         '''(step 95: W 0x10 if FlagNormalMode else 0x0c)'''),
    ],
}
ED["rebuild.sh"] = [(a.replace("\n\t#", "\n\t\t#") if a.startswith("\t") else a,
                     b.replace("\t#", "\t\t#") if b.startswith("\t") else b)
                    for a, b in ED["patch_check.sh"]]
ED["rebuild.sh"] = [("\t" + a if a.startswith("\t#") else a, b)
                    for a, b in ED["rebuild.sh"]]
for name, eds in ED.items():
    with open(G + "/" + name, newline="") as f:
        s = f.read()
    for a, b in eds:
        assert s.count(a) == 1, (name, a, s.count(a))
        s = s.replace(a, b)
    with open(G + "/" + name, "w", newline="") as f:
        f.write(s)
    print("%s: %d replacements" % (name, len(eds)))
