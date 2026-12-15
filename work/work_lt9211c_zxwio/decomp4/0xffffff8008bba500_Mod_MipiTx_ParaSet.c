/* Mod_MipiTx_ParaSet @ 0xffffff8008bba500 body ffffff8008bba500-ffffff8008bba5f7 */

ulong Mod_MipiTx_ParaSet(void)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  
  g_stMipiTx[4] = 1;
  uVar1 = 0xffffff8009a321a5;
  if (g_mstLt9211cVideoTiming[0x32] != 1) {
    uVar1 = 0xffffff8009936039;
  }
  g_stMipiTx[2] = g_mstLt9211cVideoTiming[0x35];
  g_stMipiTx[5] = g_mstLt9211cVideoTiming[0x1a];
  g_stMipiTx[0] = g_mstLt9211cVideoTiming[0x32];
  printk((char *)0xffffff8009a3218c,uVar1);
  g_stMipiTx[3] = 0x12;
  switch(g_stMipiTx[2]) {
  case 0:
    break;
  default:
    g_stMipiTx[3] = 0x18;
    break;
  case 2:
  case 6:
    g_stMipiTx[3] = 0x10;
    break;
  case 4:
  case 0xb:
    g_stMipiTx[3] = 0x1e;
    break;
  case 5:
    g_stMipiTx[3] = 0x24;
    break;
  case 8:
    g_stMipiTx[3] = 0x14;
  }
  uVar3 = Drv_MipiTx_GetMipiInClk(g_stMipiTx);
  uVar2 = 0;
  if (g_stMipiTx[5] != 0) {
    uVar2 = (g_stMipiTx._12_4_ * (uint)g_stMipiTx[3] * 2) / (uint)g_stMipiTx[5];
  }
  if (2700000 < uVar2) {
    uVar2 = printk((char *)0xffffff8009a321ad);
    uVar3 = (ulong)uVar2;
  }
  return uVar3;
}


