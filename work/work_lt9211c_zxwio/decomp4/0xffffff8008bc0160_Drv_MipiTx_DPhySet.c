/* Drv_MipiTx_DPhySet @ 0xffffff8008bc0160 body ffffff8008bc0160-ffffff8008bc033b */

void Drv_MipiTx_DPhySet(void)

{
  uint uVar1;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (g_mstLt9211cVideoTiming[0x31] == 2) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    fmt = (char *)0xffffff8009a32dca;
  }
  else if (g_mstLt9211cVideoTiming[0x31] == 1) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    HDMI_WriteI2C_Byte(0x3c,0);
    fmt = (char *)0xffffff8009a32db5;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x31] != 0) goto LAB_ffffff8008bc0210;
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 1);
    fmt = (char *)0xffffff8009a32da0;
  }
  printk(fmt);
LAB_ffffff8008bc0210:
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x53,0xee);
  if (449999 < g_stMipiTx._8_4_ - 0x100591) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x37,0x11);
    HDMI_WriteI2C_Byte(0x39,0x32);
    HDMI_WriteI2C_Byte(0x3a,0xc6);
    HDMI_WriteI2C_Byte(0x3b,0x21);
    HDMI_WriteI2C_Byte(0x46,0x4c);
    HDMI_WriteI2C_Byte(0x47,0x4c);
    HDMI_WriteI2C_Byte(0x48,0x48);
    HDMI_WriteI2C_Byte(0x49,0x4c);
    HDMI_WriteI2C_Byte(0x4a,0x4c);
    HDMI_WriteI2C_Byte(0x4b,0x4c);
    HDMI_WriteI2C_Byte(0x4c,0x4c);
    HDMI_WriteI2C_Byte(0x4d,0x48);
    HDMI_WriteI2C_Byte(0x4e,0x4c);
    HDMI_WriteI2C_Byte(0x4f,0x4c);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}


