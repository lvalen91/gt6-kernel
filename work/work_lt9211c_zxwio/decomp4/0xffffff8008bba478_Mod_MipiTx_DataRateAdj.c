/* Mod_MipiTx_DataRateAdj @ 0xffffff8008bba478 body ffffff8008bba478-ffffff8008bba4df */

void Mod_MipiTx_DataRateAdj(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  uVar3 = 0;
  if ((uint)g_stMipiTx[5] * (uint)g_stMipiTx[4] != 0) {
    uVar3 = (g_stMipiTx._12_4_ * (uint)g_stMipiTx[3] * 2) /
            ((uint)g_stMipiTx[5] * (uint)g_stMipiTx[4]);
  }
  uVar1 = 80000;
  if (g_stMipiTx[0] != 0) {
    uVar1 = 120000;
  }
  uVar2 = uVar1 + uVar3;
  if (uVar1 + uVar3 < 0x13881) {
    uVar2 = 80000;
  }
  if (2699999 < uVar2) {
    uVar2 = 2700000;
  }
  g_stMipiTx[8] = (char)uVar2;
  g_stMipiTx[9] = (char)(uVar2 >> 8);
  g_stMipiTx[10] = (char)(uVar2 >> 0x10);
  g_stMipiTx[0xb] = (char)(uVar2 >> 0x18);
  return;
}


