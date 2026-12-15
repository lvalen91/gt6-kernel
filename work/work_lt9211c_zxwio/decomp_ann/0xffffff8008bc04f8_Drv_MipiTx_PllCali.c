/* Drv_MipiTx_PllCali @ 0xffffff8008bc04f8/*Drv_MipiTx_PllCali*/ body ffffff8008bc04f8-ffffff8008bc05f7 */

bool Drv_MipiTx_PllCali(void)

{
  undefined8 uVar1;
  bool bVar2;
  uint uVar3;
  int iVar4;
  
  Ocm_Timer0_Delay1ms(10);
  iVar4 = 0;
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
    if (iVar4 == 2) break;
    iVar4 = iVar4 + 1;
    uVar3 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar3 & 7) != 5);
  uVar3 = HDMI_ReadI2C_Byte(0x39);
  bVar2 = (uVar3 & 7) == 5;
  uVar1 = 0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  if (!bVar2) {
    uVar1 = 0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  }
  printk(uVar1);
  return bVar2;
}


