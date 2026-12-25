# LT8911EXB helpers. Bus i2c-0, 7-bit addr 0x29. Mode b on every i2cset. NOT RUN on the unit.
B=0; A=0x29
w(){ i2cset -f -y $B $A $1 $2 b || { echo "WRITE FAIL $1 $2"; exit 1; }; }
rd(){ i2cget -f -y $B $A $1; }
pg(){ w 0xff $1; }
safe_state(){ pg 0x81; echo "chipid $(rd 0x00) $(rd 0x01) $(rd 0x02) (expect 0x17 0x05 0xe0)"; pg 0xd0; echo "entry page d0: $(rd 0x00) $(rd 0x01) $(rd 0x02) (expect 0x00 0x01 0x08)"; }
