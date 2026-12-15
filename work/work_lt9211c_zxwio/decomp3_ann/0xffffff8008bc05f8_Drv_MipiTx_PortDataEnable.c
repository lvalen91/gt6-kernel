/* Drv_MipiTx_PortDataEnable @ 0xffffff8008bc05f8/*Drv_MipiTx_PortDataEnable*/ body ffffff8008bc05f8-ffffff8008bc070b */

void Drv_MipiTx_PortDataEnable(void)

{
  uint uVar1;
  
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


