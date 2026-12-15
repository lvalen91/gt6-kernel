/* Drv_System_ActRx_Sel @ 0xffffff8008bc10c0/*Drv_System_ActRx_Sel*/ body ffffff8008bc10c0-ffffff8008bc119f */

void Drv_System_ActRx_Sel(undefined1 param_1)

{
  uint uVar1;
  undefined4 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x30);
  HDMI_WriteI2C_Byte(0x30,uVar1 & 0xfffffff8);
  switch(param_1) {
  case 0:
    uVar2 = HDMI_ReadI2C_Byte(0x30);
    HDMI_WriteI2C_Byte(0x30,uVar2);
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 & 0xffffffcf;
    break;
  case 1:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    HDMI_WriteI2C_Byte(0x30,uVar1 | 1);
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 0x10;
    break;
  case 2:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 3;
    break;
  default:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
  }
  HDMI_WriteI2C_Byte(0x30,uVar1);
  return;
}


