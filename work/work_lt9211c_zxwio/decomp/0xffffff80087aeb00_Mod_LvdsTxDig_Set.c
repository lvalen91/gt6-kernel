/* Mod_LvdsTxDig_Set @ 0xffffff80087aeb00 body ffffff80087aeb00-ffffff80087aebf3 */

void Mod_LvdsTxDig_Set(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,uVar1 | 0xffffff90);
  Drv_LvdsTxVidFmt_Set();
  Drv_LvdsTxLaneNum_Set();
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x4a,1);
  uVar1 = ReadI2C_Byte(0x2d,0x50);
  WriteI2C_Byte(0x2d,0x50,uVar1 | 0x40);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,8,0x6f);
  msleep(2);
  WriteI2C_Byte(0x2d,8,0x7f);
  printk(0xffffff80099a010f);
  printk(0xffffff80099a01f0);
  return;
}


