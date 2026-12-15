/* Drv_DesscPll_ForTtlTx @ 0xffffff8008bc3468/*Drv_DesscPll_ForTtlTx*/ body ffffff8008bc3468-ffffff8008bc35bb */

ulong Drv_DesscPll_ForTtlTx(void)

{
  uint uVar1;
  ulong uVar2;
  undefined8 uVar3;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  printk((char *)0xffffff8009a321fe/*<KERN_3>"pclk_khz: %ld\n"*/,(ulong)uVar1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x60);
  if (uVar1 < 0xabe1) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 7;
    uVar1 = uVar1 & 0xfffffff3;
  }
  else if (uVar1 < 0x157c1) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 6;
    uVar1 = uVar1 & 0xfffffff3 | 4;
  }
  else if (uVar1 < 0x2af81) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 5;
    uVar1 = uVar1 & 0xfffffff3 | 8;
  }
  else {
    if (0x55f00 < uVar1) goto LAB_ffffff8008bc3558;
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 4;
    uVar1 = uVar1 | 0xc;
  }
  HDMI_WriteI2C_Byte(0x27,uVar1);
  HDMI_WriteI2C_Byte(0x2e,0x8e);
  HDMI_WriteI2C_Byte(0x2f,uVar3);
LAB_ffffff8008bc3558:
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  Ocm_Timer0_Delay1ms(0x14);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar2 = HDMI_ReadI2C_Byte(0x2a);
  if ((uVar2 & 1) != 0) {
    uVar1 = printk((char *)0xffffff8009a33888/*<KERN_3>"TtlTx DesscPll: lock\n"*/);
    uVar2 = (ulong)uVar1;
  }
  return uVar2;
}


