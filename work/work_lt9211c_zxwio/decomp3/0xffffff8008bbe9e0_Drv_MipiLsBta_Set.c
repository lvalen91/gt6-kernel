/* Drv_MipiLsBta_Set @ 0xffffff8008bbe9e0 body ffffff8008bbe9e0-ffffff8008bbea2b */

int Drv_MipiLsBta_Set(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc6,0xd0);
  HDMI_WriteI2C_Byte(0xca,0x23);
  HDMI_WriteI2C_Byte(0xcd,0x1f);
  iVar1 = printk((char *)0xffffff8009a32bec);
  return iVar1;
}


