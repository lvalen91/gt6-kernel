/* Drv_MipiTx_PllCali @ 0xffffff8008bc04f8/*Drv_MipiTx_PllCali*/ body ffffff8008bc04f8-ffffff8008bc05f7 */

bool Drv_MipiTx_PllCali(void)

{
  char *fmt;
  bool bVar1;
  uint uVar2;
  int iVar3;
  
  Ocm_Timer0_Delay1ms(10);
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0x78);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0xf9);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(5);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 7) != 5);
  uVar2 = HDMI_ReadI2C_Byte(0x39);
  bVar1 = (uVar2 & 7) == 5;
  fmt = (char *)0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  if (!bVar1) {
    fmt = (char *)0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  }
  printk(fmt);
  return bVar1;
}


