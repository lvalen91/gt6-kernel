# Writes firmware_images.tsv from work_p08/out/F05_mdt.out, F06_filesha.out, F10_verstr.out
import sys, os, re
OUT, WO = sys.argv[1], sys.argv[2]
L = 'label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)'
P = 'firmware/partbackup_20261210'
VF = 'vendor_fs/firmware (scratchpad copy of /vendor/firmware)'

# parse F05
img = {}; cur = None
for l in open(WO + '/F05_mdt.out'):
    m = re.match(r'=== (\S+) size=(\d+) sha256=(\w+)', l)
    if m:
        cur = m.group(1); img[cur] = dict(size=m.group(2), sha=m.group(3), ph=[], certs=[], subj=[]); continue
    d = img.get(cur)
    if d is None: continue
    m = re.match(r'\s+ELF(\d+) machine=(0x\w+) entry=(0x\w+) phnum=(\d+)', l)
    if m: d['elf'] = 'ELF%s machine %s entry %s phnum %s' % m.groups(); continue
    m = re.match(r'\s+ph(\d+) type=(0x\w+) off=0x\w+ vaddr=0x\w+ paddr=(0x\w+) filesz=(0x\w+) memsz=(0x\w+) flags=(0x\w+)', l)
    if m: d['ph'].append(m.groups()); continue
    if 'MBN hdr' in l: d['mbn'] = l.strip(); continue
    if 'hash table:' in l: d['ht'] = l.strip().replace('hash table: ', ''); continue
    if 'segment hash check' in l: d['hc'] = l.strip().replace('segment hash check: ', ''); continue
    if 'oem signature' in l: d['sig'] = l.strip(); continue
    if 'qti signature' in l: d['qsig'] = l.strip(); continue
    m = re.match(r'\s+(oem|qti) cert(\d) len=(\d+) sha256=(\w+)', l)
    if m: d['certs'].append(m.groups()); continue
    m = re.match(r'\s+subject=(.*)', l)
    if m: d['subj'].append(m.group(1).strip()); continue
    if 'no hash segment' in l: d['nohash'] = True
ver = {}
for l in open(WO + '/F10_verstr.out'):
    f, off, s = l.strip().split(':', 2)
    ver.setdefault(f, []).append('%s (@%s)' % (s, off))

SRC = {'modem.mdt': P + '/modem_a.img:image', 'adsp.mdt': P + '/modem_a.img:image', 'cdsp.mdt': P + '/modem_a.img:image',
       'venus.mdt': P + '/modem_a.img:image', 'cpe_9340.mdt': P + '/modem_a.img:image', 'wlanmdsp.mbn': P + '/modem_a.img:image',
       'a610_zap.mdt': VF, 'ipa_fws.mdt': VF, 'a610_zap.elf': VF, 'ipa_fws.elf': VF}
VERK = {'modem.mdt': 'modem.b', 'adsp.mdt': 'adsp.b', 'cdsp.mdt': 'cdsp.b', 'venus.mdt': 'venus.b', 'wlanmdsp.mbn': 'wlanmdsp.mbn'}
SWID = {'modem.mdt': '0x2', 'adsp.mdt': '0x4', 'cdsp.mdt': '0x17', 'venus.mdt': '0xe', 'wlanmdsp.mbn': '0x12', 'a610_zap.mdt': '0x14', 'ipa_fws.mdt': '0x1d', 'a610_zap.elf': '0x14', 'ipa_fws.elf': '0x1d'}
H = ['id', 'file', 'size (bytes)', 'sha256', 'segments', 'signature/cert chain subject', 'version string', L, 'evidence', 'command id']
rows = []; n = 0
for name in ['modem.mdt', 'adsp.mdt', 'cdsp.mdt', 'venus.mdt', 'wlanmdsp.mbn', 'a610_zap.mdt', 'ipa_fws.mdt', 'a610_zap.elf', 'ipa_fws.elf', 'cpe_9340.mdt']:
    d = img[name]; n += 1
    ld = [p for p in d['ph'] if p[1] == '0x1']
    nz = [i for i, p in enumerate(d['ph']) if int(p[3], 16) > 0]
    hs = [i for i, p in enumerate(d['ph']) if (int(p[5], 16) >> 24) & 7 == 2]
    seg = '%s; PT_LOAD %d; hash segment ph%s; non-empty segments ph%s' % (d['elf'], len(ld), ','.join(map(str, hs)) or ' none', ','.join('%02d' % i for i in nz))
    if 'nohash' in d:
        sig = 'no QCOM hash segment (no MBN header, no signature in the image)'
    else:
        root = [c for c in d['certs'] if c[1] == '2']
        sig = '%s; hash table %s; %s; check: %s; %s; OEM chain: leaf "%s"; CA "%s"; root "%s" (root cert sha256 %s); QTI chain none (qti_sig_size 0); v6 metadata word at +8 (sw_id) = %s' % (
            d['mbn'].replace('MBN hdr ', 'MBN header '), d['ht'], d['sig'], d['hc'], 'RSA-2048 rsassaPss (all 3 certs)',
            d['subj'][0], d['subj'][1], d['subj'][2], root[0][3] if root else '?', SWID.get(name, '?'))
    vk = VERK.get(name)
    vs = '; '.join(sum([v for k, v in ver.items() if vk and (k.startswith(vk))], [])) if vk else ''
    if not vs: vs = 'no QC_IMAGE_VERSION_STRING found (grep of .bNN)' if name in ('a610_zap.mdt', 'ipa_fws.mdt') else '-'
    lab = 'RAW' + (' + INFERENCE (sw_id field position; basis: MBN v6 metadata layout, not verified)' if 'nohash' not in d else '')
    rows.append(['I.%02d' % n, SRC[name] + '/' + name, d['size'], d['sha'], seg, sig, vs, lab,
                 'work_p08/out/F05_mdt.out; work_p08/out/F10_verstr.out; work_p08/out/F05/certs/' + name + '.oem.*.der', 'F02 F05 F10'])
# summary rows
extra = [
 ['Signing summary: modem, adsp, cdsp, venus and wlanmdsp chain to "Generated Test Root CA" (O=SecTools, OU=General Use Test Key (for testing only)), root sha256 f8ab2052...e861. a610_zap and ipa_fws chain to "QCT Root CA 1" (OU=General Use Test Key (for testing 13 only)), root sha256 94c14d58...7352. None of these seven images chains to a non-test root.', 'RAW', 'F05'],
 ['All seven PIL images pass the SHA-384 segment hash check against their hash table (zero mismatches). The QTI signature and QTI cert chain sizes are 0 (single OEM signature).', 'RAW', 'F05'],
 ['TZ accepted these test-root-signed images on this unit: cdsp, adsp, ipa_fws, a610_zap, modem and venus logged "Brought out of reset" in the #54 boot. INFERENCE: the PAS authentication on this unit trusts the QTI test roots. This says nothing about the XBL/ABL secure-boot fuse state.', 'RUNTIME + INFERENCE (basis: runtime_state.tsv RS.03-RS.08 and the signing summary above)', 'R05 F05'],
 ['modem OEM string "FIBOCOM" and variant "nicobar.gen.prodQ" (modem.b17); adsp/cdsp OEM string "ubuntu"; wlanmdsp variant "QCAHNALANDLQ". The ver_info.txt build ids match the image strings (MPSS.AT.4.3.1-00417-NICOBAR_GEN_PACK-1, ADSP.VT.5.4-00305-NICOBAR-1, CDSP.VT.2.4-00183-NICOBAR-1, VIDEO.VE.5.4-00041-PROD-1, WLAN.HL.3.0.2-00854-QCAHLSWMTPLZ-1).', 'RAW + RUNTIME', 'F10 F02 R07'],
 ['Runtime /vendor/firmware_mnt/image lists 77 files (first 80 lines of ls). All 77 have the same size as the files in partbackup modem_a.img:image. Content hashes of the runtime files were not captured.', 'RUNTIME + RAW', 'F07'],
 ['Partition hashes: modem_a.img 188743680 bytes sha256 5d57291802b38cc304da0fe50d15fc29e153494e4d53085a80670129667611e3 (FAT, 351 files); dsp_a.img 33554432 bytes a5c29f44e8a289eff7ef5db1eee7d2ddeadad814bd356d6e1556620e8314b8cc (ext4: adsp/ 31 files, cdsp/ 18 files incl. fastrpc_shell_0, fastrpc_shell_3, fastrpc_shell_unsigned_3); bluetooth_a.img 1048576 bytes 95ee153804f8b56e37615a4fa93971dd122762aff38479fb43c0413feada1d24 (FAT: crbtfw11/20/21.tlv, crnv11/20/21.bin, apbtfw10/11.tlv, apnv10/11.bin; 7z exit 2 "Open Errors: 1", 10 files extracted).', 'RAW', 'F00 F01 F02 F03 F04'],
 ['cpe_9340.mdt (WCD9340 codec DSP, ELF machine 0x5e) has no QCOM hash segment. It is not a PIL-TZ image.', 'RAW', 'F05'],
]
for i, (c, lab, cid) in enumerate(extra):
    n += 1
    ev = {'F05': 'work_p08/out/F05_mdt.out', 'R05': 'captures/aucar_runtime/field_20261211_probe_05/14_dmesg.txt:981-1003,1105-1106,1203-1233,1521-1528; work_p08/out/F05_mdt.out',
          'F10 F02 R07': 'work_p08/out/F10_verstr.out; modem_a.img:verinfo/ver_info.txt; captures/aucar_runtime/field_20261213_hwscan/hwscan/05_fw_versions.txt:3-27',
          'F07': 'work_p08/out/F07_rt_size_cmp.out; captures/aucar_runtime/field_20261213_hwscan/hwscan/05_fw_versions.txt:28-107',
          'F00 F01 F02 F03 F04': P + '/MANIFEST.tsv; work_p08/out/F00_part_sha.out, F01_modem_list.out, F03_dsp_x.out, F04_bt_x.out, F06_filesha.out'}
    e = ev.get(cid, ev.get(cid.split()[0], 'work_p08/out/F05_mdt.out'))
    if cid == 'R05 F05': e = ev['R05']
    rows.append(['I.%02d' % n, '(summary)', '-', '-', '-', c, '-', lab, e, cid])
# per-file rows
for l in open(WO + '/F06_filesha.out'):
    f, sz, sh = l.rstrip('\n').split('\t')
    n += 1
    m = re.search(r'/(modem|adsp|cdsp|venus|cpe_9340|a610_zap|ipa_fws)\.b(\d\d)$', f)
    seg = 'ph%s of %s.mdt' % (m.group(2), m.group(1)) if m else ('whole file' if not f.endswith('.mdt') else 'ELF header + phdrs + hash segment')
    rows.append(['I.%02d' % n, f.replace('vendor/firmware', VF), sz, sh, seg, '-', '-', 'RAW', 'work_p08/out/F06_filesha.out (stat -f %z; shasum -a 256)', 'F06'])
with open(os.path.join(OUT, 'firmware_images.tsv'), 'w') as fo:
    fo.write('\t'.join(H) + '\n')
    for r in rows:
        assert len(r) == len(H), r
        for c in r: assert '\t' not in c and '\n' not in c, r
        fo.write('\t'.join(r) + '\n')
print(len(rows))
