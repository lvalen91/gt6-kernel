#!/bin/bash
W=$1; shift
for p in "$@"; do
  f=$W/ack/$(echo $p | tr / _)
  limactl shell gt6-dev -- bash -lc "cd ~/kernel/trees/ack-6.18 && git show HEAD:$p" > $f 2>&1
  rc=$?
  echo "$rc $(wc -l < $f) $(shasum -a 256 $f | cut -c1-64) $p"
done
