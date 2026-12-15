#!/usr/bin/env python3
# VM variant of software/ota/update13_EAU/scripts/package_ota.py (paths from argv/env; logic unchanged).
# Assemble + whole-file-sign the A/B OTA zip using AOSP releasetools.
#   package_ota.py IN_META_DIR PAYLOAD_DIR OUTPUT_ZIP
#   IN_META_DIR: apex_info.pb care_map.pb META-INF/com/android/{metadata.pb,otacert}; PAYLOAD_DIR: payload.bin payload_properties.txt
#   env OTATOOLS (/opt/otatools), OTA_PB_DIR (regenerated ota_metadata_pb2), OTA_KEY (testkey prefix, default AOSP testkey)
import sys, os, zipfile
sys.dont_write_bytecode = True
OT = os.environ.get("OTATOOLS", "/opt/otatools")
in_meta, pdir, output_zip = sys.argv[1:4]
sys.path.insert(0, OT + "/releasetools_src")
sys.path.insert(0, os.environ["OTA_PB_DIR"])
import common, ota_utils, ota_metadata_pb2

common.OPTIONS.search_path = OT
META = in_meta + "/META-INF/com/android"
KEY = os.environ.get("OTA_KEY", OT + "/build/make/target/product/security/testkey")
input_zip = pdir + "/ota_input.zip"

# Build the input zip WITHOUT metadata/metadata.pb. payload.bin + payload_properties.txt STORED.
if os.path.exists(input_zip):
    os.remove(input_zip)
with zipfile.ZipFile(input_zip, "w", allowZip64=True) as z:
    common.ZipWrite(z, in_meta + "/apex_info.pb", "apex_info.pb", compress_type=zipfile.ZIP_STORED)
    common.ZipWrite(z, in_meta + "/care_map.pb", "care_map.pb", compress_type=zipfile.ZIP_STORED)
    common.ZipWrite(z, pdir + "/payload.bin", "payload.bin", compress_type=zipfile.ZIP_STORED)
    common.ZipWrite(z, pdir + "/payload_properties.txt", "payload_properties.txt", compress_type=zipfile.ZIP_STORED)
    common.ZipWrite(z, META + "/otacert", "META-INF/com/android/otacert", compress_type=zipfile.ZIP_STORED)

# Metadata proto from stock (same build identity); clear property_files for recompute.
md = ota_metadata_pb2.OtaMetadata()
md.ParseFromString(open(META + "/metadata.pb", "rb").read())
md.property_files.clear()
print("metadata type=%s pre-device=%s post-build=%s" % (
    md.type, list(md.precondition.device), list(md.postcondition.build)))

ota_utils.FinalizeMetadata(md, input_zip, output_zip, package_key=KEY)
os.remove(input_zip)
print("WROTE", output_zip, os.path.getsize(output_zip))
