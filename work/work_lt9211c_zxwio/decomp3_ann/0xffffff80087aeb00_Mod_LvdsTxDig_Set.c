/* Mod_LvdsTxDig_Set @ 0xffffff80087aeb00/*Mod_LvdsTxDig_Set*/ body ffffff80087aeb00-ffffff80087aebf3 */

int Mod_LvdsTxDig_Set(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','o');
  iVar2 = WriteI2C_Byte('-','o',bVar1 | 0x90);
  Drv_LvdsTxVidFmt_Set(iVar2);
  Drv_LvdsTxLaneNum_Set();
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-','J','\x01');
  bVar1 = ReadI2C_Byte('-','P');
  WriteI2C_Byte('-','P',bVar1 | 0x40);
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\b','o');
  msleep(2);
  WriteI2C_Byte('-','\b','\x7f');
  printk((char *)0xffffff80099a010f/*<KERN_3>"LVDS Tx Video Out\n"*/);
  iVar2 = printk((char *)0xffffff80099a01f0/*<KERN_3>"Csc Set:    RGB\n"*/);
  return iVar2;
}


