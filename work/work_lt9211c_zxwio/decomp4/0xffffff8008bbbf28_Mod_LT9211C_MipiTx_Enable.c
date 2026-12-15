/* Mod_LT9211C_MipiTx_Enable @ 0xffffff8008bbbf28 body ffffff8008bbbf28-ffffff8008bbc00f */

ulong Mod_LT9211C_MipiTx_Enable(char param_1)

{
  uint uVar1;
  undefined4 uVar2;
  ulong uVar3;
  char *fmt;
  
  uVar3 = HDMI_WriteI2C_Byte(0xff,0x82);
  if (param_1 == '\0') {
    uVar2 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar2);
    fmt = (char *)0xffffff8009a3276c;
  }
  else if (g_mstLt9211cVideoTiming[0x31] == 2) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    fmt = (char *)0xffffff8009a3274c;
  }
  else if (g_mstLt9211cVideoTiming[0x31] == 1) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    HDMI_WriteI2C_Byte(0x3c,0);
    fmt = (char *)0xffffff8009a32730;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x31] != 0) {
      return uVar3;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 1);
    fmt = (char *)0xffffff8009a32714;
  }
  uVar1 = printk(fmt);
  return (ulong)uVar1;
}


