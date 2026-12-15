/* Drv_LvdsTxVidFmt_Set @ 0xffffff80087ae890/*Drv_LvdsTxVidFmt_Set*/ body ffffff80087ae890-ffffff80087ae94b */

void Drv_LvdsTxVidFmt_Set(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x6e);
  WriteI2C_Byte(0x2d,0x6e,uVar1 & 0xfffffff7);
  uVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,uVar1 & 0xffffffbf);
  printk(0xffffff80099a01b4/*<KERN_3>"Data Format: VESA\n"*/);
  printk(0xffffff80099a01c9/*<KERN_3>"ColorSpace: RGB\n"*/);
  printk(0xffffff80099a01dc/*<KERN_3>"ColorDepth: 8Bit\n"*/);
  uVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,uVar1 | 4);
  WriteI2C_Byte(0x2d,0x68,0);
  return;
}


