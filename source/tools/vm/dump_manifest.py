import sys, os, struct
sys.dont_write_bytecode = True
sys.path.insert(0, os.environ.get("OTA_PB_DIR", os.path.join(os.environ.get("GT6", os.environ.get("REPO_ROOT", os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "..")))), "software/ota/update13_EAU/scripts/pb")))
import update_metadata_pb2 as um
OPT={0:"REPLACE",1:"REPLACE_BZ",8:"REPLACE_XZ"}
def opname(t):
    return um.InstallOperation.Type.Name(t) if hasattr(um.InstallOperation,"Type") else str(t)
f=open(sys.argv[1],"rb"); magic=f.read(4); assert magic==b"CrAU",magic
ver=struct.unpack(">Q",f.read(8))[0]; mlen=struct.unpack(">Q",f.read(8))[0]; sl=struct.unpack(">I",f.read(4))[0]
man=um.DeltaArchiveManifest(); man.ParseFromString(f.read(mlen))
print("payload_version",ver,"manifest_len",mlen,"max_timestamp",man.max_timestamp)
alltypes=set()
for p in man.partitions:
    tset=sorted({op.type for op in p.operations})
    for t in tset: alltypes.add(t)
    print("PART %-14s size=%d version=%r ops=%d optypes=%s postinstall=%s" % (
        p.partition_name, p.new_partition_info.size, p.version, len(p.operations),
        [opname(t) for t in tset], (p.HasField("run_postinstall") and p.run_postinstall) if p.HasField else p.run_postinstall))
print("ALL_OP_TYPES:", sorted(opname(t) for t in alltypes))
