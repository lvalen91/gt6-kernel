/* Mod_Lvds_TxDig_Set @ 0xffffff8008bb9ea0/*Mod_Lvds_TxDig_Set*/ body ffffff8008bb9ea0-ffffff8008bb9ec7 */

void Mod_Lvds_TxDig_Set(void)

{
  Drv_Lvds_TxPort_Set();
  Drv_Lvds_TxVidFmt_Set();
  Drv_Lvds_TxLaneNum_Set();
  Drv_Lvds_TxPort_Swap();
  Drv_Lvds_TxPort_Copy();
  Drv_Lvds_TxSw_Rst();
  return;
}


