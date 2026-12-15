/* Drv_LvdsTxVidFmt_Set @ 0xffffff80087ae890/*Drv_LvdsTxVidFmt_Set*/ body ffffff80087ae890-ffffff80087ae94b */

int Drv_LvdsTxVidFmt_Set(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','n');
  WriteI2C_Byte('-','n',bVar1 & 0xf7);
  bVar1 = ReadI2C_Byte('-','o');
  WriteI2C_Byte('-','o',bVar1 & 0xbf);
  printk((char *)0xffffff80099a01b4/*<KERN_3>"Data Format: VESA\n"*/);
  printk((char *)0xffffff80099a01c9/*<KERN_3>"ColorSpace: RGB\n"*/);
  printk((char *)0xffffff80099a01dc/*<KERN_3>"ColorDepth: 8Bit\n"*/);
  bVar1 = ReadI2C_Byte('-','o');
  WriteI2C_Byte('-','o',bVar1 | 4);
  iVar2 = WriteI2C_Byte('-','h','\0');
  return iVar2;
}


