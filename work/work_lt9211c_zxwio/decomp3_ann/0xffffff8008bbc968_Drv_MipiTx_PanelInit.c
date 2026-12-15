/* Drv_MipiTx_PanelInit @ 0xffffff8008bbc968/*Drv_MipiTx_PanelInit*/ body ffffff8008bbc968-ffffff8008bbca1b */

int Drv_MipiTx_PanelInit(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa2,1);
  HDMI_WriteI2C_Byte(0xab,0);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  HDMI_WriteI2C_Byte(0xa3,4);
  HDMI_WriteI2C_Byte(0x9a,0xc2);
  HDMI_WriteI2C_Byte(0x9b,0x46);
  HDMI_WriteI2C_Byte(0x9c,2);
  HDMI_WriteI2C_Byte(0x9d,0x50);
  HDMI_WriteI2C_Byte(0x9e,0x10);
  HDMI_WriteI2C_Byte(0x9f,0x50);
  Ocm_Timer0_Delay1ms(5);
  iVar1 = printk((char *)0xffffff8009a328a3/*<KERN_3>"Finish initial panel\n"*/);
  return iVar1;
}


