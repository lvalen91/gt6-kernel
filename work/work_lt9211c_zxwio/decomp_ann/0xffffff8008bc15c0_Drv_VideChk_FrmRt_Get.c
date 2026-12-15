/* Drv_VideChk_FrmRt_Get @ 0xffffff8008bc15c0/*Drv_VideChk_FrmRt_Get*/ body ffffff8008bc15c0-ffffff8008bc162f */

int Drv_VideChk_FrmRt_Get(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x43);
  uVar2 = HDMI_ReadI2C_Byte(0x44);
  uVar3 = HDMI_ReadI2C_Byte(0x45);
  return (int)(2.5e+07 / (float)((uVar1 & 0xff) << 0x10 | (uVar2 & 0xff) << 8 | uVar3 & 0xff) + 0.5)
  ;
}


