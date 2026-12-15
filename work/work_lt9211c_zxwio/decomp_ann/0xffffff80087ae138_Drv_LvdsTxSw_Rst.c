/* Drv_LvdsTxSw_Rst @ 0xffffff80087ae138/*Drv_LvdsTxSw_Rst*/ body ffffff80087ae138-ffffff80087ae197 */

void Drv_LvdsTxSw_Rst(void)

{
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,8,0x6f);
  msleep(2);
  WriteI2C_Byte(0x2d,8,0x7f);
  printk(0xffffff80099a010f/*<KERN_3>"LVDS Tx Video Out\n"*/);
  return;
}


