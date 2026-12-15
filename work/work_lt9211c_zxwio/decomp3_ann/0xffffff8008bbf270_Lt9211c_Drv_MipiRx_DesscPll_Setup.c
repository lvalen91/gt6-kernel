/* Lt9211c_Drv_MipiRx_DesscPll_Setup @ 0xffffff8008bbf270/*Lt9211c_Drv_MipiRx_DesscPll_Setup*/ body ffffff8008bbf270-ffffff8008bbf467 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Lt9211c_Drv_MipiRx_DesscPll_Setup(void)

{
  uint uVar1;
  int iVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  HDMI_WriteI2C_Byte(0x27,0x40);
  printk((char *)0xffffff800999ff11/*<KERN_3>"Mipi Rx PixClk: %ld\n"*/,(ulong)uRamffffff800a2df7e0);
  uVar1 = uRamffffff800a2df7e0;
  if ((uRamffffff800a2df7e0 >> 8 < 0x55f) && (uRamffffff800a2df7e0 >> 7 < 0x55f)) {
    if (uRamffffff800a2df7e0 >> 6 < 0x55f) {
      if (uRamffffff800a2df7e0 >> 5 < 0x55f) {
        HDMI_WriteI2C_Byte(0x2f,7);
        if (uVar1 >> 4 < 0x55f) {
          HDMI_WriteI2C_Byte(0x2c,1);
        }
        iVar2 = 0x10;
      }
      else {
        HDMI_WriteI2C_Byte(0x2f,6);
        iVar2 = 8;
      }
    }
    else {
      HDMI_WriteI2C_Byte(0x2f,5);
      iVar2 = 4;
    }
  }
  else {
    HDMI_WriteI2C_Byte(0x2f,4);
    iVar2 = 2;
  }
  uVar1 = uRamffffff800a2df7e0 * iVar2;
  cRamffffff800a2df7f9 = (char)((uVar1 >> 3) / 0xc35);
  cRamffffff800a2df7f8 = cRamffffff800a2df7f9 + '\x01';
  cRamffffff800a2df7f9 = cRamffffff800a2df7f9 + -1;
  uRamffffff800a2df7f4 = (uVar1 / 0x19 + (uVar1 / 25000) * -1000) * 0x4000;
  _g_stMipiRxPcrPara = (uVar1 >> 3) / 0xc35;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,0);
  HDMI_WriteI2C_Byte(0x26,_g_stMipiRxPcrPara & 0xff | 0xffffff80);
  HDMI_WriteI2C_Byte(0x2d,cRamffffff800a2df7f8);
  HDMI_WriteI2C_Byte(0x31,cRamffffff800a2df7f9);
  HDMI_WriteI2C_Byte(0x27,uRamffffff800a2df7f4._2_2_);
  HDMI_WriteI2C_Byte(0x28,uRamffffff800a2df7f4 >> 8);
  HDMI_WriteI2C_Byte(0x29,uRamffffff800a2df7f4);
  uVar1 = HDMI_ReadI2C_Byte(0x26);
  HDMI_WriteI2C_Byte(0x26,uVar1 & 0x7f);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}


