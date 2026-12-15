/* Drv_MipiRptBta_Set @ 0xffffff8008bbf218/*Drv_MipiRptBta_Set*/ body ffffff8008bbf218-ffffff8008bbf26b */

void Drv_MipiRptBta_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc6,0xd0);
  HDMI_WriteI2C_Byte(0xca,0x21);
  HDMI_WriteI2C_Byte(0xcb,0x30);
  HDMI_WriteI2C_Byte(0xcd,0x1f);
  printk((char *)0xffffff8009a32c6b/*<KERN_3>"MIPI Repeater Output\n"*/);
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


