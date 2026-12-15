#!/bin/bash
# TEST ONLY. Make the QEMU virt test DTBs in ~/kernel/review/qemu/dtb.
# 1. Dump the virt DTB of the QEMU command line that run_qemu.sh uses.
# 2. Append each variant fragment and compile with dtc -@.
set -e
D=~/kernel/review/sim-harness/dt; O=~/kernel/review/qemu/dtb
mkdir -p $O
qemu-system-aarch64 -M virt,dumpdtb=$O/virt_base.dtb -cpu cortex-a57 -smp 4 -m 3072 -nographic \
  -device virtio-9p-pci,fsdev=f0,mount_tag=share -fsdev local,id=f0,path=/tmp,security_model=none
dtc -I dtb -O dts -o $O/virt_base.dts $O/virt_base.dtb 2>/dev/null
for v in nominal minimal bad; do
  { cat $O/virt_base.dts; echo "#include \"gt6sim_$v.dtsi\""; } > $O/virt_$v.dts
  cpp -nostdinc -undef -x assembler-with-cpp -I $D $O/virt_$v.dts | grep -v "^#" > $O/virt_$v.pp.dts
  dtc -@ -I dts -O dtb -o $O/virt_$v.dtb $O/virt_$v.pp.dts
  echo "dtb $v: $(stat -c %s $O/virt_$v.dtb) bytes"
done
