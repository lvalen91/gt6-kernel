/* Drv_LvdsTxSw_Rst @ 0xffffff80087ae138/*Drv_LvdsTxSw_Rst*/ body ffffff80087ae138-ffffff80087ae197 */

int Drv_LvdsTxSw_Rst(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\b','o');
  msleep(2);
  WriteI2C_Byte('-','\b','\x7f');
  iVar1 = printk((char *)0xffffff80099a010f/*<KERN_3>"LVDS Tx Video Out\n"*/);
  return iVar1;
}


