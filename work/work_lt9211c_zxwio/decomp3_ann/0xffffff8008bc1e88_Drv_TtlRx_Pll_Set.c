/* Drv_TtlRx_Pll_Set @ 0xffffff8008bc1e88/*Drv_TtlRx_Pll_Set*/ body ffffff8008bc1e88-ffffff8008bc214b */

undefined8 Drv_TtlRx_Pll_Set(void)

{
  uint uVar1;
  uint uVar2;
  undefined8 uVar3;
  char cVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x1e,0x40);
  HDMI_WriteI2C_Byte(0x20,2);
  HDMI_WriteI2C_Byte(0x22,0);
  uVar1 = HDMI_ReadI2C_Byte(0x61);
  HDMI_WriteI2C_Byte(0x61,uVar1 | 2);
  if (TTLRX_DATARATE_MODE == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x61);
    HDMI_WriteI2C_Byte(0x61,uVar1 | 4);
    uVar1 = HDMI_ReadI2C_Byte(0x23);
    HDMI_WriteI2C_Byte(0x23,uVar1 | 0x10);
    if (TTLRX_HALF_CLOCK_MODE == '\x01') {
      printk((char *)0xffffff8009a333c3/*<KERN_3>"DDR Half Clock Mode:    Enable\n"*/);
    }
    if (TTLRX_HALF_WIDTH_MODE == '\x01') {
      uVar1 = HDMI_ReadI2C_Byte(0x23);
      HDMI_WriteI2C_Byte(0x23,uVar1 | 4);
      printk((char *)0xffffff8009a32fce/*<KERN_3>"DDR Half Width Mode:    Enable\n"*/);
    }
  }
  if (TTLRX_HALF_BIT_MODE == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x21);
    HDMI_WriteI2C_Byte(0x21,uVar1 | 1);
    printk((char *)0xffffff8009a333e5/*<KERN_3>"Half Bit Mode:    Enable\n"*/);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar1 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar1 & 0x7f);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar1 | 0xffffff80);
  Ocm_Timer0_Delay1ms(10);
  cVar4 = '\0';
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0x7f);
    Ocm_Timer0_Delay1ms(1);
    HDMI_WriteI2C_Byte(3,0xff);
    Ocm_Timer0_Delay1ms(5);
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x24,2);
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar1 = HDMI_ReadI2C_Byte(6);
    HDMI_WriteI2C_Byte(6,uVar1 | 1);
    Ocm_Timer0_Delay1ms(0x1e);
    uVar1 = HDMI_ReadI2C_Byte(0x31);
    if (((uVar1 ^ 0xffffffff) & 5) == 0) {
      printk((char *)0xffffff8009a33401/*<KERN_3>"Rx Pll Cal done and Lock\n"*/);
      uVar1 = HDMI_ReadI2C_Byte(0x30);
      uVar2 = HDMI_ReadI2C_Byte(0x2f);
      printk((char *)0xffffff8009a3341d/*<KERN_3>"vmax, vmin = 0x%02x 0x%02x\n"*/,(ulong)(uVar1 & 0x3f),(ulong)(uVar2 & 0x3f));
      uVar1 = HDMI_ReadI2C_Byte(0x32);
      printk((char *)0xffffff8009a3343b/*<KERN_3>"vcoset = 0x%02x\n"*/,(ulong)(uVar1 & 0x3f));
      uVar3 = 1;
      goto LAB_ffffff8008bc2108;
    }
    printk((char *)0xffffff8009a3344e/*<KERN_3>"Rx Pll Cal not done\n"*/);
    cVar4 = cVar4 + '\x01';
  } while (cVar4 != '\x05');
  uVar3 = 0;
LAB_ffffff8008bc2108:
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7e);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return uVar3;
}


