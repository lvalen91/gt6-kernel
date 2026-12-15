#!/bin/bash
# usage: up.sh path start end  -> HEAD:path lines with numbers
cd ~/kernel/trees/ack-6.18
echo "### git show HEAD:$1 lines $2-$3"
git show HEAD:"$1" | awk -v a="$2" -v b="$3" 'NR>=a && NR<=b {printf "%d: %s\n", NR, $0}'
