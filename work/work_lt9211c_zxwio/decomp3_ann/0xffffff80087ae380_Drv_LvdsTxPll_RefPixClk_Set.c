/* Drv_LvdsTxPll_RefPixClk_Set @ 0xffffff80087ae380/*Drv_LvdsTxPll_RefPixClk_Set*/ body ffffff80087ae380-ffffff80087ae3bb */

int Drv_LvdsTxPll_RefPixClk_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x82);
  iVar1 = WriteI2C_Byte('-','0','\0');
  return iVar1;
}


