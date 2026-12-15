/* Drv_Csc_Set @ 0xffffff8008bbc5c0 body ffffff8008bbc5c0-ffffff8008bbc6eb */

ulong Drv_Csc_Set(ulong param_1)

{
  uint uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  char *fmt;
  
  if ((g_mstLt9211cVideoTiming[0x21] == 0) && (g_mstLt9211cVideoTiming[0x34] == 1)) {
    uVar2 = 0;
    uVar4 = 0x40;
    uVar3 = 0x10;
    fmt = (char *)0xffffff8009a3280c;
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 1) && (g_mstLt9211cVideoTiming[0x34] == 0)) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = (char *)0xffffff8009a32829;
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 1) && (g_mstLt9211cVideoTiming[0x34] == 7)) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = (char *)0xffffff8009a32846;
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 7) && (g_mstLt9211cVideoTiming[0x34] == 0)) {
    uVar3 = 0;
    uVar4 = 0;
    uVar2 = 0x10;
    fmt = (char *)0xffffff8009a32866;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x21] != 7) {
      return param_1;
    }
    if (g_mstLt9211cVideoTiming[0x34] != 1) {
      return param_1;
    }
    uVar3 = 0;
    uVar2 = 0;
    uVar4 = 0x40;
    fmt = (char *)0xffffff8009a32883;
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,uVar3);
  HDMI_WriteI2C_Byte(0x86,uVar4);
  HDMI_WriteI2C_Byte(0x87,uVar2);
  uVar1 = printk(fmt);
  return (ulong)uVar1;
}


