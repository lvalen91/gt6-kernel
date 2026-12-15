/* Drv_LvdsTx_VidTiming_Set @ 0xffffff80087ae738 body ffffff80087ae738-ffffff80087ae83b */

int Drv_LvdsTx_VidTiming_Set(void)

{
  int iVar1;
  byte bVar2;
  byte bVar3;
  int iVar4;
  
  msleep(100);
  WriteI2C_Byte('-',0xff,0x85);
  iVar1 = (uint)(ushort)g_stVidChk._4_2_ + (uint)(ushort)g_stVidChk._2_2_;
  iVar4 = (uint)(ushort)g_stVidChk._6_2_ + iVar1 + 4;
  bVar2 = g_stVidChk[0xe];
  bVar3 = g_stVidChk[0xc];
  WriteI2C_Byte('-','_','\0');
  WriteI2C_Byte('-','`','\0');
  WriteI2C_Byte('-','b',g_stVidChk[0x11]);
  WriteI2C_Byte('-','a',g_stVidChk[0x10]);
  WriteI2C_Byte('-','c',bVar2 + bVar3);
  WriteI2C_Byte('-','e',(uchar)((uint)iVar4 >> 8));
  WriteI2C_Byte('-','d',(uchar)iVar4);
  WriteI2C_Byte('-','g',(uchar)((uint)iVar1 >> 8));
  iVar4 = WriteI2C_Byte('-','f',(uchar)iVar1);
  return iVar4;
}


