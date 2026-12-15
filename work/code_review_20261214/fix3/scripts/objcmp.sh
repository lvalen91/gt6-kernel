#!/bin/bash
# usage: objcmp.sh <object before> <object after> <tool prefix: "" or "llvm-">
# Compare two objects. Remove the debug sections. Then compare the content of
# each section, the symbols and the relocations.
A=$1; B=$2; P=$3
X=$(mktemp -d); trap 'rm -rf "$X"' EXIT
if cmp -s "$A" "$B"; then echo "FILE EQUAL"; else echo "FILE DIFFERENT"; fi
"${P}objcopy" --strip-debug "$A" "$X/a.o"; "${P}objcopy" --strip-debug "$B" "$X/b.o"
if cmp -s "$X/a.o" "$X/b.o"; then echo "STRIP-DEBUG FILE EQUAL"; else echo "STRIP-DEBUG FILE DIFFERENT"; fi
echo "sections after strip-debug: $("${P}readelf" -SW "$X/a.o" | grep -c '^ *\[ *[0-9]')"
"${P}objdump" -s "$X/a.o" | tail -n +3 > "$X/a.s"; "${P}objdump" -s "$X/b.o" | tail -n +3 > "$X/b.s"
"${P}objdump" -s -j .strtab "$X/a.o" > /dev/null 2>&1
echo "section content dump lines: $(wc -l < "$X/a.s") and $(wc -l < "$X/b.s")"
if cmp -s "$X/a.s" "$X/b.s"; then echo "SECTION CONTENT (objdump -s) EQUAL"; else echo "SECTION CONTENT (objdump -s) DIFFERENT"; diff "$X/a.s" "$X/b.s" | head -20; fi
"${P}objdump" -d -r "$X/a.o" | tail -n +3 > "$X/a.d"; "${P}objdump" -d -r "$X/b.o" | tail -n +3 > "$X/b.d"
if cmp -s "$X/a.d" "$X/b.d"; then echo "DISASSEMBLY WITH RELOCATIONS EQUAL ($(wc -l < "$X/a.d") lines)"; else echo "DISASSEMBLY DIFFERENT"; diff "$X/a.d" "$X/b.d" | head -20; fi
echo "symbol table differences:"
diff <("${P}readelf" -sW "$X/a.o") <("${P}readelf" -sW "$X/b.o")
echo "symbol diff exit=$?"
echo "relocation differences (readelf -rW):"
diff <("${P}readelf" -rW "$X/a.o") <("${P}readelf" -rW "$X/b.o") | head -20
echo "relocation diff exit=${PIPESTATUS[0]}"
