/* Mod_LvdsTxPll_RefPixClk_Get @ 0xffffff80087aead8 body ffffff80087aead8-ffffff80087aeafb */

void Mod_LvdsTxPll_RefPixClk_Get(void)

{
  undefined4 uVar1;
  
  uVar1 = Drv_System_FmClkGet(0x10);
  g_stRxVidTiming[0x14] = (byte)uVar1;
  g_stRxVidTiming[0x15] = SUB41(uVar1,1);
  g_stRxVidTiming[0x16] = SUB41(uVar1,2);
  g_stRxVidTiming[0x17] = SUB41(uVar1,3);
  return;
}


