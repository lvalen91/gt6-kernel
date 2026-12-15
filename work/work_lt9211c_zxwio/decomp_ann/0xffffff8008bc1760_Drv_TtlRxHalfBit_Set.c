/* Drv_TtlRxHalfBit_Set @ 0xffffff8008bc1760/*Drv_TtlRxHalfBit_Set*/ body ffffff8008bc1760-ffffff8008bc179b */

void Drv_TtlRxHalfBit_Set(void)

{
  TTLRX_HALF_BIT_MODE =
       bRamffffff800a2df84f < 0x10 && (1 << (ulong)(bRamffffff800a2df84f & 0x1f) & 0xfc70U) != 0;
  return;
}


