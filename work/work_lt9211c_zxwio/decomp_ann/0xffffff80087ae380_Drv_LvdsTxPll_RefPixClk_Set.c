/* Drv_LvdsTxPll_RefPixClk_Set @ 0xffffff80087ae380/*Drv_LvdsTxPll_RefPixClk_Set*/ body ffffff80087ae380-ffffff80087ae3bb */

void Drv_LvdsTxPll_RefPixClk_Set(void)

{
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x30,0);
  return;
}


