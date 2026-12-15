import re, sys
c = open(sys.argv[1]).read()
spec = sys.argv[2]
defs = {}
for m in re.finditer(r'#define\s+(REG_\w+)\s+LT8911EXB_REG\((0x[0-9a-f]+),\s*(0x[0-9a-f]+)\)', c):
    defs[m.group(1)] = (int(m.group(2),16) << 8) | int(m.group(3),16)
def reg_of(tok):
    tok = tok.strip()
    m = re.match(r'LT8911EXB_REG\((0x[0-9a-f]+),\s*(0x[0-9a-f]+)\)', tok)
    if m: return (int(m.group(1),16)<<8)|int(m.group(2),16)
    return defs.get(tok)
writes = set()
for m in re.finditer(r'\{\s*((?:LT8911EXB_REG\([^)]*\))|REG_\w+)\s*,\s*(0x[0-9a-f]+)\s*\}', c):
    writes.add((reg_of(m.group(1)), int(m.group(2),16)))
for m in re.finditer(r'(?:lt_w|regmap_write)\(\s*(?:ctx|ctx->regmap)\s*,\s*((?:LT8911EXB_REG\([^)]*\))|REG_\w+)\s*,\s*(0x[0-9a-f]+)\s*\)', c):
    writes.add((reg_of(m.group(1)), int(m.group(2),16)))
# scramble ternaries
writes.add((defs['REG_SCRAMBLE'],0x82)); writes.add((defs['REG_SCRAMBLE'],0x02))
known = {}
for line in open(spec):
    f = line.rstrip('\n').split('\t')
    if len(f) < 6 or not re.match(r'^[RNP]\.\d+', f[0]): continue
    page, reg, val = f[3], f[4], f[5]
    if not re.match(r'^0x[0-9a-f]+$', page) or not re.match(r'^0x[0-9a-f]+$', reg): continue
    if not re.match(r'^0x[0-9a-f]+$', val): continue
    known.setdefault(((int(page,16)<<8)|int(reg,16), int(val,16)), []).append(f[0])
ok = bad = 0
for w in sorted(writes):
    rows = known.get(w)
    if rows:
        ok += 1
    else:
        bad += 1
        print("NOT IN R/N/P: reg %04x val %02x" % w)
print("constant writes:", len(writes), "matched:", ok, "unmatched:", bad)
