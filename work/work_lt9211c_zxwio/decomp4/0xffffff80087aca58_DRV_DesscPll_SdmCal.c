/* DRV_DesscPll_SdmCal @ 0xffffff80087aca58 body ffffff80087aca58-ffffff80087acb2b */

int DRV_DesscPll_SdmCal(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\b','\0');
  WriteI2C_Byte('-','&',g_stPcrPara[0] | 0x80);
  WriteI2C_Byte('-','-',g_stPcrPara[8]);
  WriteI2C_Byte('-','1',g_stPcrPara[9]);
  WriteI2C_Byte('-','\'',g_stPcrPara[6]);
  WriteI2C_Byte('-','(',g_stPcrPara[5]);
  WriteI2C_Byte('-',')',g_stPcrPara[4]);
  bVar1 = ReadI2C_Byte('-','&');
  iVar2 = WriteI2C_Byte('-','&',bVar1 & 0x7f);
  return iVar2;
}


