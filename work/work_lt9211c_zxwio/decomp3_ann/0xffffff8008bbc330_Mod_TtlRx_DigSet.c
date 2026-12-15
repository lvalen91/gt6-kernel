/* Mod_TtlRx_DigSet @ 0xffffff8008bbc330/*Mod_TtlRx_DigSet*/ body ffffff8008bbc330-ffffff8008bbc34f */

void Mod_TtlRx_DigSet(void)

{
  Drv_TtlRxDdrMode_Set();
  Drv_TtlRxHalfBit_Set();
  Drv_TtlRxDig_Set();
  Drv_TtlRxMapping_Set();
  return;
}


