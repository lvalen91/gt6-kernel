import struct,sys
exec(open(sys.argv[2]).read().split('# T1')[0])
inv={}
for k,v in rel.items(): inv.setdefault(v,[]).append(k)
pairs=[('i2c_pmic_probe',0xffffff80088b8318,0xffffff80095bb3c0),('pm8008_regulator_probe',0xffffff800862c548,0xffffff800958bff8),('pm8008_chip_probe',0xffffff800862d798,0xffffff800958c230),('qpnp_revid_probe',0xffffff8008d1e400,0xffffff80096180b0)]
for n,p,m in pairs:
    for slot in inv.get(p,[]):
        near=[(hex(s),hex(s-slot)) for s in range(slot,slot+0xa0,8) if rel.get(s)==m]
        print(n,'probe ptr slot',hex(slot),'match-table ptr in same struct',near)
