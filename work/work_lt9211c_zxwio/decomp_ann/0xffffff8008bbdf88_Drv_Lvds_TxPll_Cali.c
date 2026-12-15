/* Drv_Lvds_TxPll_Cali @ 0xffffff8008bbdf88/*Drv_Lvds_TxPll_Cali*/ body ffffff8008bbdf88-ffffff8008bbe057 */

uint Drv_Lvds_TxPll_Cali(void)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  int iVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xc,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xc,0xff);
  iVar4 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(0x14);
    if (iVar4 == 2) break;
    iVar4 = iVar4 + 1;
    uVar3 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar3 & 1) == 0);
  uVar2 = HDMI_ReadI2C_Byte(0x39);
  uVar1 = 0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  if ((uVar2 & 4) != 0) {
    uVar1 = 0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  }
  printk(uVar1);
  return uVar2 >> 2 & 1;
}


