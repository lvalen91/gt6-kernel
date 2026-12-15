/* Mod_MipiRx_VidChk_Stable @ 0xffffff80087add70/*Mod_MipiRx_VidChk_Stable*/ body ffffff80087add70-ffffff80087addab */

uint Mod_MipiRx_VidChk_Stable(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x40);
  return uVar1 & 1;
}


