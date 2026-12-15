/* Drv_Lvds_TxPll_Cali @ 0xffffff8008bbdf88/*Drv_Lvds_TxPll_Cali*/ body ffffff8008bbdf88-ffffff8008bbe057 */

uint Drv_Lvds_TxPll_Cali(void)

{
  char *fmt;
  uint uVar1;
  ulong uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xc,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xc,0xff);
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(0x14);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 1) == 0);
  uVar1 = HDMI_ReadI2C_Byte(0x39);
  fmt = (char *)0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  if ((uVar1 & 4) != 0) {
    fmt = (char *)0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  }
  printk(fmt);
  return uVar1 >> 2 & 1;
}


