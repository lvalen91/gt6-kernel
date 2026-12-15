/* Drv_TtlRxHalfBit_Set @ 0xffffff8008bc1760 body ffffff8008bc1760-ffffff8008bc179b */

void Drv_TtlRxHalfBit_Set(void)

{
  TTLRX_HALF_BIT_MODE =
       g_mstLt9211cVideoTiming[0x23] < 0x10 &&
       (1 << (ulong)(g_mstLt9211cVideoTiming[0x23] & 0x1f) & 0xfc70U) != 0;
  return;
}


