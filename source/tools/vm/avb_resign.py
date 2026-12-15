#!/usr/bin/env python3
# VM variant of software/ota/update13_EAU/scripts/avb_resign.py (paths from $OTATOOLS / $AVB_KEYS; logic unchanged).
# Surgical single-descriptor replacement + re-sign of an AVB vbmeta image.
# Preserves ALL other descriptors (incl. recovery hash desc for which no image
# exists), all property descriptors, chain descriptors, flags and rollback index.
import sys, os
OT = os.environ.get("OTATOOLS", "/opt/otatools")
KEYS = os.environ.get("AVB_KEYS", OT + "/external/avb/test/data")
sys.path.insert(0, os.path.join(OT, "external/avb"))
import avbtool

def parse(path):
    avb = avbtool.Avb()
    ih = avbtool.ImageHandler(path, read_only=True)
    footer, header, descs, image_size = avb._parse_image(ih)
    return avb, footer, header, descs

def get_desc(descs, cls, pname):
    for d in descs:
        if isinstance(d, cls) and d.partition_name == pname:
            return d
    raise SystemExit("descriptor not found: %s %s" % (cls.__name__, pname))

mode = sys.argv[1]            # 'vbmeta' or 'vbmeta_system'
stock = sys.argv[2]           # stock vbmeta(_system).img
srcimg = sys.argv[3]          # new boot.img / new system_ext.img (with footer)
out = sys.argv[4]
pad = int(sys.argv[5])        # final padded size (8192 / 4096)

avb, _, hdr, descs = parse(stock)
_, _, _, srcdescs = parse(srcimg)

if mode == "vbmeta":
    alg = "SHA256_RSA4096"; key = KEYS + "/testkey_rsa4096.pem"
    rbi = hdr.rollback_index          # 0
    tgt = get_desc(descs, avbtool.AvbHashDescriptor, "boot")
    new = get_desc(srcdescs, avbtool.AvbHashDescriptor, "boot")
    print("boot image_size %d->%d" % (tgt.image_size, new.image_size))
    print("boot digest %s->%s" % (tgt.digest.hex(), new.digest.hex()))
    tgt.image_size = new.image_size
    tgt.digest = new.digest
    tgt.salt = new.salt
elif mode == "vbmeta_system":
    alg = "SHA256_RSA2048"; key = KEYS + "/testkey_rsa2048.pem"
    rbi = hdr.rollback_index          # 1659657600
    tgt = get_desc(descs, avbtool.AvbHashtreeDescriptor, "system_ext")
    new = get_desc(srcdescs, avbtool.AvbHashtreeDescriptor, "system_ext")
    print("system_ext image_size %d->%d root %s->%s" % (
        tgt.image_size, new.image_size, tgt.root_digest.hex(), new.root_digest.hex()))
    for f in ("image_size","tree_offset","tree_size","data_block_size","hash_block_size",
              "fec_num_roots","fec_offset","fec_size","root_digest","salt","hash_algorithm"):
        setattr(tgt, f, getattr(new, f))
else:
    raise SystemExit("mode?")

print("rollback_index=%d flags=%d alg=%s" % (rbi, hdr.flags, alg))
blob = avb._generate_vbmeta_blob(
    algorithm_name=alg, key_path=key, public_key_metadata_path=None,
    descriptors=descs,
    chain_partitions_use_ab=None, chain_partitions_do_not_use_ab=None,
    rollback_index=rbi, flags=hdr.flags,
    rollback_index_location=hdr.rollback_index_location,
    props=[], props_from_file=[], kernel_cmdlines=[],
    setup_rootfs_from_kernel=None, ht_desc_to_setup=None,
    include_descriptors_from_image=None,
    signing_helper=None, signing_helper_with_files=None,
    release_string=hdr.release_string, append_to_release_string=None,
    required_libavb_version_minor=hdr.required_libavb_version_minor)
if len(blob) > pad:
    raise SystemExit("blob %d exceeds pad %d" % (len(blob), pad))
blob = blob + b"\0" * (pad - len(blob))
with open(out, "wb") as f:
    f.write(blob)
print("wrote %s (%d bytes)" % (out, len(blob)))
