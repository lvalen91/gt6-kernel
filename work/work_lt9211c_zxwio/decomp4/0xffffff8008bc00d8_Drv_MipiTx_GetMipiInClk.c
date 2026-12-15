/* Drv_MipiTx_GetMipiInClk @ 0xffffff8008bc00d8 body ffffff8008bc00d8-ffffff8008bc015f */

void Drv_MipiTx_GetMipiInClk(long param_1)

{
  uint uVar1;
  ulong uVar2;
  
  if (g_mstLt9211cVideoTiming[0x1c] == 4) {
    uVar1 = Drv_System_FmClk_Get(0x14);
  }
  else {
    uVar1 = 0;
  }
  if ((g_mstLt9211cVideoTiming[0x1c] < 0xd) &&
     ((1 << (ulong)(g_mstLt9211cVideoTiming[0x1c] & 0x1f) & 0x1082U) != 0)) {
    uVar2 = Drv_System_FmClk_Get(0x10);
    uVar1 = (uint)(uVar2 >> 1) & 0x7fffffff;
  }
  if ((uVar1 != 0) && (*(uint *)(param_1 + 0xc) != uVar1)) {
    *(uint *)(param_1 + 0xc) = uVar1;
  }
  return;
}


