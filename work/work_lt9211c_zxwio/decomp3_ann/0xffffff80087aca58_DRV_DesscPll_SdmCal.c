/* DRV_DesscPll_SdmCal @ 0xffffff80087aca58/*DRV_DesscPll_SdmCal*/ body ffffff80087aca58-ffffff80087acb2b */

int DRV_DesscPll_SdmCal(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\b','\0');
  WriteI2C_Byte('-','&',g_stPcrPara | 0x80);
  WriteI2C_Byte('-','-',uRamffffff800a2b0d4c);
  WriteI2C_Byte('-','1',uRamffffff800a2b0d4d);
  WriteI2C_Byte('-','\'',(uchar)((uint)uRamffffff800a2b0d48 >> 0x10));
  WriteI2C_Byte('-','(',(uchar)((uint)uRamffffff800a2b0d48 >> 8));
  WriteI2C_Byte('-',')',(uchar)uRamffffff800a2b0d48);
  bVar1 = ReadI2C_Byte('-','&');
  iVar2 = WriteI2C_Byte('-','&',bVar1 & 0x7f);
  return iVar2;
}


