#!/system/bin/sh
# C1: recipe C (INFERENCE) reduced to: 1 I2C-over-AUX write (offset 0) + N single-byte reads; r() renamed rd() (mksh alias).
. ./lt_common_fixed.sh
N=${1:-1}
pg 0xac; AC00=$(rd 0x00); pg 0xa6; A62A=$(rd 0x2a); echo "snapshot ac:00=$AC00 a6:2a=$A62A"
aux(){ # $1=byte0 $2=len-1 [$3=data]
  pg 0xac; w 0x00 0x20; pg 0xa6; w 0x2a 0x01; pg 0xa6
  w 0x2b $1; w 0x2b 0x00; w 0x2b 0x50; w 0x2b $2; [ -n "$3" ] && w 0x2b $3; w 0x2c 0x00; sleep 0.05
  s=$(rd 0x25); q=$(rd 0x39); echo "st25=$s st39=$q"; }
aux 0x40 0x00 0x00
i=0; while [ $i -lt $N ]; do aux 0x50 0x00; a=$(rd 0x2b); b=$(rd 0x2b); echo "edid[$i] first=$a data=$b"; i=$((i+1)); done
pg 0xac; w 0x00 $AC00; pg 0xa6; w 0x2a $A62A
safe_state
