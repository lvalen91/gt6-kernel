#!/bin/zsh
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_lt8911exb
$W/gscripts/r.sh $W/c04_disasm.txt $1 $2 | grep -v -E 'stp	x|ldp	x|ldur|stur	x8|mov	x1[12], sp|mov	w1[01], #0x1000|ldrh	w1[01]|add	x1, sp, #0x8|mov	w2, #0x2|stur	w(9|1[01]), \[sp, #0x(a|1a)\]|strh	w1[01]|str	x1[12], \[sp, #0x20\]|str	x9, \[sp, #0x10\]|add	x9, sp, #0x4$|ldr	x0, \[x8, #0x18\]|ldr	x8, \[x2[0-9], #0xcb8\]|ldr	x0, \[x2[0-9], #0xcb8\]|adrp	x9, 0xffffff800a0d6000|ldr	w9, \[x9, #0xbd4\]'
