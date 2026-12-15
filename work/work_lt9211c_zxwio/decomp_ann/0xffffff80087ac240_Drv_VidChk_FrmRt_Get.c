/* Drv_VidChk_FrmRt_Get @ 0xffffff80087ac240/*Drv_VidChk_FrmRt_Get*/ body ffffff80087ac240-ffffff80087ac2bf */

int Drv_VidChk_FrmRt_Get(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x43);
  uVar2 = ReadI2C_Byte(0x2d,0x44);
  uVar3 = ReadI2C_Byte(0x2d,0x45);
  return (int)(2.5e+07 / (float)((uVar1 & 0xff) << 0x10 | (uVar2 & 0xff) << 8 | uVar3 & 0xff) + 0.5)
  ;
}


