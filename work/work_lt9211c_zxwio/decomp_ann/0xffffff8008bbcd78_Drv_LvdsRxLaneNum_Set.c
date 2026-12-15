/* Drv_LvdsRxLaneNum_Set @ 0xffffff8008bbcd78/*Drv_LvdsRxLaneNum_Set*/ body ffffff8008bbcd78-ffffff8008bbceab */

void Drv_LvdsRxLaneNum_Set(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x40,0);
  HDMI_WriteI2C_Byte(0x41,1);
  HDMI_WriteI2C_Byte(0x42,3);
  HDMI_WriteI2C_Byte(0x43,4);
  HDMI_WriteI2C_Byte(0x44,5);
  if (cRamffffff800a2df852 == '\x01') {
    HDMI_WriteI2C_Byte(0x45,1);
    HDMI_WriteI2C_Byte(0x46,2);
    HDMI_WriteI2C_Byte(0x47,3);
    HDMI_WriteI2C_Byte(0x48,4);
    uVar1 = 0x45;
  }
  else {
    if (cRamffffff800a2df852 != '\0') {
      return;
    }
    HDMI_WriteI2C_Byte(0x45,0);
    HDMI_WriteI2C_Byte(0x46,1);
    HDMI_WriteI2C_Byte(0x47,3);
    HDMI_WriteI2C_Byte(0x48,4);
    HDMI_WriteI2C_Byte(0x49,0x45);
    if (cRamffffff800a2df850 != '\x01') {
      return;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x44);
    HDMI_WriteI2C_Byte(0x44,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x49);
    uVar1 = uVar1 & 0xffffffbf;
  }
  HDMI_WriteI2C_Byte(0x49,uVar1);
  return;
}


