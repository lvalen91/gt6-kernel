#!/bin/bash
# TEST ONLY: prepare the task 5 inputs in ~/kernel/review/qemu/img:
#  - unit Image, unit initramfs (copied from the project by limactl copy before)
#  - wrap initramfs: busybox + wrap_init.sh as /init + the unit /init as /gt6min_init
#  - boot stubs for kernel addresses 0x40080000 and 0x40200000
#  - virt DTB (1 CPU, 1 GiB, no -kernel) with /chosen bootargs and initrd set
set -e
I=~/kernel/review/qemu/img; H=~/kernel/review/sim-harness/image
cd $I
sha256sum Image initramfs.cpio initramfs.cpio.gz
rm -rf x && mkdir x && { (cd x && cpio -id --quiet < ../initramfs.cpio) || echo "cpio: device node not made (no root), other entries extracted"; }; sha256sum x/init
rm -rf wrap && mkdir -p wrap/bin && cp /bin/busybox wrap/bin/ && cp $H/wrap_init.sh wrap/init && chmod +x wrap/init && cp x/init wrap/gt6min_init
(cd wrap && find . | cpio -o -H newc --quiet | gzip -9 > ../wrap_initramfs.cpio.gz)
rm -rf bb && mkdir -p bb/bin && cp /bin/busybox bb/bin/ && printf '#!/bin/busybox sh\n/bin/busybox --install -s /bin\nmount -t proc p /proc\nmount -t sysfs s /sys\necho K03PROBE; grep -i "kernel code\\|kernel data\\|System RAM" /proc/iomem; dmesg | grep -i "Machine model\\|KASLR\\|Booting Linux\\|kaslr"; echo K03DONE\npoweroff -f\n' > bb/init && chmod +x bb/init && mkdir -p bb/proc bb/sys
(cd bb && find . | cpio -o -H newc --quiet | gzip -9 > ../bb_initramfs.cpio.gz)
test $(stat -c %s Image) = $((0x43b5200)) || { echo "Image size changed: update image_bytes in stub.S"; exit 1; }
for k in 40080000 40200000; do
  sed "s/kernel_addr:\t.quad 0x40080000/kernel_addr:\t.quad 0x$k/" $H/stub.S > stub_$k.S
  grep kernel_addr: stub_$k.S
  as -o stub_$k.o stub_$k.S && objcopy -O binary stub_$k.o stub_$k.bin && xxd stub_$k.bin
done
qemu-system-aarch64 -M virt,acpi=off,dumpdtb=virt1.dtb -cpu cortex-a57 -smp 1 -m 1024 -nographic -bios stub_40080000.bin
INITRD_SIZE=$(stat -c %s bb_initramfs.cpio.gz)
cp virt1.dtb k03.dtb
fdtput -t s k03.dtb /chosen bootargs "console=ttyAMA0 earlycon=pl011,0x9000000 loglevel=7 panic=5"
fdtput -t x k03.dtb /chosen linux,initrd-start 0x48200000
fdtput -t x k03.dtb /chosen linux,initrd-end $(printf "0x%x" $((0x48200000 + INITRD_SIZE)))
fdtget k03.dtb /chosen bootargs; fdtget -t x k03.dtb /chosen linux,initrd-start; fdtget -t x k03.dtb /chosen linux,initrd-end
fdtget -l virt1.dtb / | tr '\n' ' '; echo
