/* Drv_LvdsRx_ClkSel @ 0xffffff8008bbcc28/*Drv_LvdsRx_ClkSel*/ body ffffff8008bbcc28-ffffff8008bbcccf */

void Drv_LvdsRx_ClkSel(void)

{
  uint uVar1;
  undefined1 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0);
  uVar2 = 0;
  if (cRamffffff800a2df850 != '\0') {
    if (cRamffffff800a2df850 != '\x01') goto LAB_ffffff8008bbcc88;
    uVar2 = 0x20;
  }
  HDMI_WriteI2C_Byte(0x81,uVar2);
LAB_ffffff8008bbcc88:
  if (cRamffffff800a2df859 == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x81);
    HDMI_WriteI2C_Byte(0x81,uVar1 | 0x10);
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x32,3);
  return;
}


