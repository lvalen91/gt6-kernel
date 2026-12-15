/* Drv_Lvds_TxSw_Rst @ 0xffffff8008bbdb28/*Drv_Lvds_TxSw_Rst*/ body ffffff8008bbdb28-ffffff8008bbdb6f */

int Drv_Lvds_TxSw_Rst(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x6f);
  Ocm_Timer0_Delay1ms(2);
  HDMI_WriteI2C_Byte(8,0x7f);
  iVar1 = printk((char *)0xffffff80099a010f/*<KERN_3>"LVDS Tx Video Out\n"*/);
  return iVar1;
}


