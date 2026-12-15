/* Drv_MipiRx_DesscPll_Set @ 0xffffff80087acb30 body ffffff80087acb30-ffffff80087acc9b */

int Drv_MipiRx_DesscPll_Set(void)

{
  uint uVar1;
  char cVar2;
  int iVar3;
  int iVar4;
  uchar val;
  
  WriteI2C_Byte('-',0xff,0x82);
  WriteI2C_Byte('-','&',' ');
  WriteI2C_Byte('-','\'','@');
  printk((char *)0xffffff800999ff11,(ulong)(uint)g_stRxVidTiming._20_4_);
  if ((uint)g_stRxVidTiming._20_4_ >> 7 < 0x55f) {
    if ((uint)g_stRxVidTiming._20_4_ >> 6 < 0x55f) {
      val = '\x06';
      if ((uint)g_stRxVidTiming._20_4_ >> 5 < 0x55f) {
        val = '\a';
      }
      iVar4 = 8;
      if ((uint)g_stRxVidTiming._20_4_ >> 5 < 0x55f) {
        iVar4 = 0x10;
      }
    }
    else {
      iVar4 = 4;
      val = '\x05';
    }
  }
  else {
    iVar4 = 2;
    val = '\x04';
  }
  iVar3 = WriteI2C_Byte('-','/',val);
  uVar1 = g_stRxVidTiming._20_4_ * iVar4;
  cVar2 = (char)((uVar1 >> 3) / 0xc35);
  g_stPcrPara[8] = cVar2 + 1;
  g_stPcrPara[9] = cVar2 - 1;
  g_stPcrPara._4_4_ = (uVar1 / 0x19 + (uVar1 / 25000) * -1000) * 0x4000;
  g_stPcrPara._0_4_ = (uVar1 >> 3) / 0xc35;
  DRV_DesscPll_SdmCal(iVar3);
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\x03',0xfe);
  msleep(1);
  iVar4 = WriteI2C_Byte('-','\x03',0xff);
  return iVar4;
}


