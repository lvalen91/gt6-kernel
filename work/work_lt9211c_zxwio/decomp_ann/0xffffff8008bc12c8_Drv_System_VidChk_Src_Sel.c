/* Drv_System_VidChk_Src_Sel @ 0xffffff8008bc12c8/*Drv_System_VidChk_Src_Sel*/ body ffffff8008bc12c8-ffffff8008bc1347 */

void Drv_System_VidChk_Src_Sel(uint param_1)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x80);
  HDMI_WriteI2C_Byte(0x3f,uVar1 & 0xfffffff8);
  switch(param_1 & 0xff) {
  case 4:
    HDMI_WriteI2C_Byte(0x3f,4);
  case 5:
    param_1 = 5;
  case 0:
  case 1:
  case 2:
  case 3:
  case 6:
    HDMI_WriteI2C_Byte(0x3f,param_1);
    return;
  default:
    return;
  }
}


