#!/bin/bash
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_ais
SYS=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/bk_fs/system/system
AH=/opt/homebrew/Cellar/ghidra/12.2/libexec/support/analyzeHeadless
for f in "$@"; do
  n=$(echo $f|tr / _)
  $AH $W/gproj p_$n -import $SYS/$f -overwrite -scriptPath $W/ghidra_scripts -postScript DecompAll.java $W/dbg/$n.syms $W/decomp/$n.c -deleteProject > $W/decomp/$n.log 2>&1
  echo "$f rc=$?"
done
