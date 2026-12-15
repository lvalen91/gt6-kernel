/* Drv_LvdsTx_VidTiming_Set @ 0xffffff80087ae738/*Drv_LvdsTx_VidTiming_Set*/ body ffffff80087ae738-ffffff80087ae83b */

int Drv_LvdsTx_VidTiming_Set(void)

{
  int iVar1;
  char cVar2;
  char cVar3;
  int iVar4;
  
  msleep(100);
  WriteI2C_Byte('-',0xff,0x85);
  iVar1 = (uint)uRamffffff800a2b0d88 + (uint)uRamffffff800a2b0d86;
  iVar4 = (uint)uRamffffff800a2b0d8a + iVar1 + 4;
  cVar2 = (char)uRamffffff800a2b0d92;
  cVar3 = (char)uRamffffff800a2b0d90;
  WriteI2C_Byte('-','_','\0');
  WriteI2C_Byte('-','`','\0');
  WriteI2C_Byte('-','b',uRamffffff800a2b0d95);
  WriteI2C_Byte('-','a',uRamffffff800a2b0d94);
  WriteI2C_Byte('-','c',cVar2 + cVar3);
  WriteI2C_Byte('-','e',(uchar)((uint)iVar4 >> 8));
  WriteI2C_Byte('-','d',(uchar)iVar4);
  WriteI2C_Byte('-','g',(uchar)((uint)iVar1 >> 8));
  iVar4 = WriteI2C_Byte('-','f',(uchar)iVar1);
  return iVar4;
}


