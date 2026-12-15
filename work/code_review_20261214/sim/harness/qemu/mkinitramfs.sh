#!/bin/bash
# TEST ONLY: build ~/kernel/review/qemu/initramfs.cpio.gz (busybox static + init.sh)
# and install the kernel and harness modules into ~/kernel/review/qemu/share/modules.
set -e
Q=~/kernel/review/qemu; H=~/kernel/review/sim-harness; B=~/kernel/review/build-sim
rm -rf $Q/rootfs && mkdir -p $Q/rootfs/{bin,sbin,dev,proc,sys,tmp,share,host,lib/modules}
cp /bin/busybox $Q/rootfs/bin/busybox
cp $H/qemu/init.sh $Q/rootfs/init && chmod +x $Q/rootfs/init
(cd $Q/rootfs && find . | cpio -o -H newc --quiet | gzip -9 > $Q/initramfs.cpio.gz)
rm -rf $Q/share/modules && mkdir -p $Q/share/{modules,tests,tools,results}
make -s -C ~/kernel/review/sim O=$B ARCH=arm64 INSTALL_MOD_PATH=$Q/share/modules modules_install
make -s -C $B M=$H/mod ARCH=arm64 INSTALL_MOD_PATH=$Q/share/modules modules_install
KREL=$(cat $B/include/config/kernel.release)
depmod -b $Q/share/modules $KREL
file /bin/busybox; ls -la $Q/initramfs.cpio.gz; find $Q/share/modules -name "*.ko" | wc -l; echo "krel=$KREL"
