#!/system/bin/sh
# B: DPCD native read, 1 byte per transaction. Exact copy of DpcdRead (0xffffff80087a5948) and XBL fcn.000175c4.
. ./lt_common_fixed.sh
pg 0xac; AC00=$(rd 0x00); pg 0xa6; A62A=$(rd 0x2a); echo "snapshot ac:00=$AC00 a6:2a=$A62A"
dpcd_rd(){ a=$1
  pg 0xac; w 0x00 0x20
  pg 0xa6; w 0x2a 0x01; pg 0xa6
  w 0x2b $(printf 0x%02x $(( 0x90 | ((a>>16)&0xf) )))
  w 0x2b $(printf 0x%02x $(( (a>>8)&0xff )))
  w 0x2b $(printf 0x%02x $(( a&0xff )))
  w 0x2b 0x00
  w 0x2c 0x00
  sleep 0.05
  s=$(rd 0x25)
  if [ $(( s & 0x0f )) -eq $((0x0c)) ]; then
    q=$(rd 0x39)
    if [ $((q)) -eq $((0x22)) ]; then rd 0x2b >/dev/null; d=$(rd 0x2b); echo "$(printf 0x%04x $a) $d"
    else echo "$(printf 0x%04x $a) FAIL 25=$s 39=$q (code returns 0, no reset)"; fi
  else
    echo "$(printf 0x%04x $a) FAIL 25=$s (code: reset path 0x81:07=fe,ff 0a=fc,fe)"
    pg 0x81; w 0x07 0xfe; w 0x07 0xff; w 0x0a 0xfc; w 0x0a 0xfe
  fi; }
for a in $(seq 0 15); do dpcd_rd $a; done
for a in $(seq 1024 1035); do dpcd_rd $a; done
# restore
pg 0xac; w 0x00 $AC00; pg 0xa6; w 0x2a $A62A
safe_state
