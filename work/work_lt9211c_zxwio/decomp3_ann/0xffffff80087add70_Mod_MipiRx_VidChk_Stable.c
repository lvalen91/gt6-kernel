/* Mod_MipiRx_VidChk_Stable @ 0xffffff80087add70/*Mod_MipiRx_VidChk_Stable*/ body ffffff80087add70-ffffff80087addab */

byte Mod_MipiRx_VidChk_Stable(void)

{
  byte bVar1;
  
  WriteI2C_Byte('-',0xff,0x86);
  bVar1 = ReadI2C_Byte('-','@');
  return bVar1 & 1;
}


