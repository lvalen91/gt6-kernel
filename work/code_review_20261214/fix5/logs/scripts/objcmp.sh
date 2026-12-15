#!/bin/bash
# usage: objcmp.sh <object a> <object b> <tool prefix: "" or llvm->   (run in the VM)
# Compare two objects: full file, sections .text .rodata .data, file after strip-debug.
A=$1; B=$2; PF=$3
X=$(mktemp -d); trap 'rm -rf "$X"' EXIT
sha256sum "$A" "$B"
if cmp -s "$A" "$B"; then echo "FILE EQUAL"; else echo "FILE DIFFERENT ($(cmp -l "$A" "$B" | wc -l) bytes)"; fi
rc=0
for s in .text .rodata .data .init.text .exit.text; do
	"${PF}objcopy" -O binary --only-section=$s "$A" "$X/a.bin" && "${PF}objcopy" -O binary --only-section=$s "$B" "$X/b.bin" || { echo "SECTION $s objcopy FAILED"; rc=1; continue; }
	if cmp -s "$X/a.bin" "$X/b.bin"; then r=EQUAL; else r=DIFFERENT; rc=1; fi
	echo "SECTION $s $r size=$(stat -c %s "$X/a.bin") sha256 a=$(sha256sum < "$X/a.bin" | cut -c1-64) b=$(sha256sum < "$X/b.bin" | cut -c1-64)"
done
"${PF}strip" --strip-debug -o "$X/a.o" "$A"; "${PF}strip" --strip-debug -o "$X/b.o" "$B"
if cmp -s "$X/a.o" "$X/b.o"; then echo "STRIP-DEBUG FILE EQUAL"; else echo "STRIP-DEBUG FILE DIFFERENT"; rc=1; fi
"${PF}objdump" -dr "$A" | tail -n +3 > "$X/a.dis"; "${PF}objdump" -dr "$B" | tail -n +3 > "$X/b.dis"
if cmp -s "$X/a.dis" "$X/b.dis"; then echo "DISASSEMBLY WITH RELOCATIONS EQUAL ($(wc -l < "$X/a.dis") lines)"; else echo "DISASSEMBLY DIFFERENT"; rc=1; fi
echo "objcmp_result=$rc"
exit $rc
