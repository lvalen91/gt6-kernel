/* Drv_System_TxSram_Sel @ 0xffffff8008bc11a0/*Drv_System_TxSram_Sel*/ body ffffff8008bc11a0-ffffff8008bc120f */

void Drv_System_TxSram_Sel(char param_1)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x30);
  HDMI_WriteI2C_Byte(0x30,uVar1 & 0x3f);
  if (param_1 == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 & 0xffffffbf;
  }
  else {
    if (param_1 != '\0') {
      return;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 0x40;
  }
  HDMI_WriteI2C_Byte(0x30,uVar1);
  return;
}


