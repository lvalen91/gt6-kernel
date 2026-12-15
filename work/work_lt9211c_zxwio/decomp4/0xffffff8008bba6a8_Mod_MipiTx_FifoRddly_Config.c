/* Mod_MipiTx_FifoRddly_Config @ 0xffffff8008bba6a8 body ffffff8008bba6a8-ffffff8008bba7d7 */

int Mod_MipiTx_FifoRddly_Config(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  undefined4 uVar4;
  bool bVar5;
  uint uVar6;
  uint uVar7;
  int iVar8;
  uint uVar9;
  uint uVar10;
  
  uVar4 = g_stMipiTx._12_4_;
  uVar9 = (uint)g_stMipiTx[4];
  bVar5 = g_stMipiTx[5] == 8;
  uVar3 = (uint)g_stMipiTx._8_4_ / 16000;
  uVar6 = Drv_MipiTx_Hss_Get();
  uVar7 = Drv_MipiTx_FSMHact_Get();
  uVar3 = (uVar3 & 0x1fff) * uVar9 << (ulong)(uVar9 == 1 && bVar5) & 0xffff;
  uVar10 = (uint)uVar4 / 1000 & 0xffff;
  uVar6 = uVar6 & 0xffff;
  iVar8 = (uint)((ushort)g_stmVidChk._4_2_ >> 1) + (uint)((ushort)g_stmVidChk._2_2_ >> 1);
  uVar9 = 0;
  if (uVar10 != 0) {
    uVar9 = (int)(uVar3 * iVar8) / (int)uVar10;
  }
  uVar1 = 0;
  if (uVar6 <= uVar9) {
    uVar1 = uVar9 - uVar6;
  }
  uVar9 = uVar1;
  if (g_stMipiTx[4] == 1) {
    uVar7 = uVar6 + (uVar7 & 0xffff);
    uVar2 = 0;
    if (uVar10 != 0) {
      uVar2 = ((iVar8 + (uint)((ushort)g_stmVidChk._6_2_ >> 1)) * uVar3) / uVar10;
    }
    uVar9 = 0;
    if (uVar7 <= uVar2) {
      uVar9 = uVar2 - uVar7;
    }
  }
  uVar7 = 0;
  if (g_stMipiTx[3] != 0) {
    uVar7 = 0x8000 / ((uint)g_stMipiTx[3] << 1);
  }
  uVar2 = 0;
  if (uVar10 != 0) {
    uVar2 = (((uint)((ushort)g_stmVidChk._4_2_ >> 1) +
             (uVar7 + ((ushort)g_stmVidChk._2_2_ >> 1) & 0xffff)) * uVar3) / uVar10;
  }
  if (uVar1 <= uVar9) {
    uVar1 = uVar9;
  }
  uVar1 = uVar1 + (uVar2 - uVar6) / 7;
  Drv_MipiTx_FifoDelay_Set(uVar1);
  iVar8 = printk((char *)0xffffff8009a321cd,(ulong)uVar1);
  return iVar8;
}


