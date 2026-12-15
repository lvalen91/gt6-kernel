/* Drv_TtlRxDdrMode_Set @ 0xffffff8008bc17a0/*Drv_TtlRxDdrMode_Set*/ body ffffff8008bc17a0-ffffff8008bc17ef */

void Drv_TtlRxDdrMode_Set(void)

{
  uint uVar1;
  
  if (bRamffffff800a2df849 < 3) {
    uVar1 = (uint)bRamffffff800a2df849 << 3;
    TTLRX_DATARATE_MODE = (undefined1)(0x10100 >> (ulong)(uVar1 & 0x1f));
    TTLRX_HALF_CLOCK_MODE = (undefined1)(0x100 >> (ulong)(uVar1 & 0x1f));
    TTLRX_HALF_WIDTH_MODE = (undefined1)(0x10000 >> (ulong)(uVar1 & 0x1f));
  }
  return;
}


