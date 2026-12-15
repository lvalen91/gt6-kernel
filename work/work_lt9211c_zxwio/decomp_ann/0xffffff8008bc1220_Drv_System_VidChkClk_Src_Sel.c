/* Drv_System_VidChkClk_Src_Sel @ 0xffffff8008bc1220/*Drv_System_VidChkClk_Src_Sel*/ body ffffff8008bc1220-ffffff8008bc12c7 */

void Drv_System_VidChkClk_Src_Sel(undefined1 param_1)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar1 = HDMI_ReadI2C_Byte(0x80);
  HDMI_WriteI2C_Byte(0x80,uVar1 & 0xfffffffc);
  switch(param_1) {
  case 0:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    break;
  case 1:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 1;
    break;
  case 2:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 3;
    break;
  default:
    goto LAB_ffffff8008bc12bc;
  }
  HDMI_WriteI2C_Byte(0x80,uVar1);
LAB_ffffff8008bc12bc:
  return;
}


