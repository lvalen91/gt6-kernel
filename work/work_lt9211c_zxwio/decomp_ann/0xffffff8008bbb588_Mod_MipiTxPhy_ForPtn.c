/* Mod_MipiTxPhy_ForPtn @ 0xffffff8008bbb588/*Mod_MipiTxPhy_ForPtn*/ body ffffff8008bbb588-ffffff8008bbb7ef */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_MipiTxPhy_ForPtn(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 0xffffff80);
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4a);
  HDMI_WriteI2C_Byte(0x4a,uVar1 | 0x40);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  if (449999 < _ulMipiDataRate - 0x100591U) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x37,0x11);
    HDMI_WriteI2C_Byte(0x39,0x32);
    HDMI_WriteI2C_Byte(0x3a,0xca);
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
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4b);
  HDMI_WriteI2C_Byte(0x4b,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x4c);
  HDMI_WriteI2C_Byte(0x4c,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4d);
  HDMI_WriteI2C_Byte(0x4d,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4e);
  HDMI_WriteI2C_Byte(0x4e,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4f);
  HDMI_WriteI2C_Byte(0x4f,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x51);
  HDMI_WriteI2C_Byte(0x51,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x52);
  HDMI_WriteI2C_Byte(0x52,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x53);
  HDMI_WriteI2C_Byte(0x53,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x54);
  HDMI_WriteI2C_Byte(0x54,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x55);
  HDMI_WriteI2C_Byte(0x55,uVar1 | 1);
  return;
}


