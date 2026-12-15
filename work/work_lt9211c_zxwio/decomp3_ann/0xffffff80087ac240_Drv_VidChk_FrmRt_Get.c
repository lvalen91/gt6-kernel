/* Drv_VidChk_FrmRt_Get @ 0xffffff80087ac240/*Drv_VidChk_FrmRt_Get*/ body ffffff80087ac240-ffffff80087ac2bf */

int Drv_VidChk_FrmRt_Get(void)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  
  WriteI2C_Byte('-',0xff,0x86);
  bVar1 = ReadI2C_Byte('-','C');
  bVar2 = ReadI2C_Byte('-','D');
  bVar3 = ReadI2C_Byte('-','E');
  return (int)(2.5e+07 / (float)((uint)bVar1 << 0x10 | (uint)bVar2 << 8 | (uint)bVar3) + 0.5);
}


