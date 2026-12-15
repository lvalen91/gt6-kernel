#!/bin/zsh
awk -v a="$2" -v b="$3" '{x=substr($1,1,16)} x>=a && x<=b' $1 | cut -c11-110 | sed -E 's/<i2c_write>//; s/ +\/\/ =.*$//' | grep -v -E 'add	x2, sp, #0x[48]$|nf_conntrack|stack_chk'
