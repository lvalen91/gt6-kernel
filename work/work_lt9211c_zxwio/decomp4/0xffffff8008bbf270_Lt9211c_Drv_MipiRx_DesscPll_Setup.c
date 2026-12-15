/* Lt9211c_Drv_MipiRx_DesscPll_Setup @ 0xffffff8008bbf270 body ffffff8008bbf270-ffffff8008bbf467 */

void Lt9211c_Drv_MipiRx_DesscPll_Setup(void)

{
  char cVar1;
  undefined4 uVar2;
  uint uVar3;
  int iVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  HDMI_WriteI2C_Byte(0x27,0x40);
  printk((char *)0xffffff800999ff11,(ulong)(uint)g_stmRxVidTiming._20_4_);
  uVar2 = g_stmRxVidTiming._20_4_;
  if (((uint)g_stmRxVidTiming._20_4_ >> 8 < 0x55f) && ((uint)g_stmRxVidTiming._20_4_ >> 7 < 0x55f))
  {
    if ((uint)g_stmRxVidTiming._20_4_ >> 6 < 0x55f) {
      if ((uint)g_stmRxVidTiming._20_4_ >> 5 < 0x55f) {
        HDMI_WriteI2C_Byte(0x2f,7);
        if ((uint)uVar2 >> 4 < 0x55f) {
          HDMI_WriteI2C_Byte(0x2c,1);
        }
        iVar4 = 0x10;
      }
      else {
        HDMI_WriteI2C_Byte(0x2f,6);
        iVar4 = 8;
      }
    }
    else {
      HDMI_WriteI2C_Byte(0x2f,5);
      iVar4 = 4;
    }
  }
  else {
    HDMI_WriteI2C_Byte(0x2f,4);
    iVar4 = 2;
  }
  uVar3 = g_stmRxVidTiming._20_4_ * iVar4;
  cVar1 = (char)((uVar3 >> 3) / 0xc35);
  g_stMipiRxPcrPara[8] = cVar1 + 1;
  g_stMipiRxPcrPara[9] = cVar1 - 1;
  g_stMipiRxPcrPara._4_4_ = (uVar3 / 0x19 + (uVar3 / 25000) * -1000) * 0x4000;
  g_stMipiRxPcrPara._0_4_ = (uVar3 >> 3) / 0xc35;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,0);
  HDMI_WriteI2C_Byte(0x26,g_stMipiRxPcrPara[0] | 0xffffff80);
  HDMI_WriteI2C_Byte(0x2d,g_stMipiRxPcrPara[8]);
  HDMI_WriteI2C_Byte(0x31,g_stMipiRxPcrPara[9]);
  HDMI_WriteI2C_Byte(0x27,g_stMipiRxPcrPara._6_2_);
  HDMI_WriteI2C_Byte(0x28,(uint)g_stMipiRxPcrPara._4_4_ >> 8);
  HDMI_WriteI2C_Byte(0x29,g_stMipiRxPcrPara._4_4_);
  uVar3 = HDMI_ReadI2C_Byte(0x26);
  HDMI_WriteI2C_Byte(0x26,uVar3 & 0x7f);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}


