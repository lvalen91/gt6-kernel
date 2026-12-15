/* Mod_MipiTx_FifoRddly_Config @ 0xffffff8008bba6a8/*Mod_MipiTx_FifoRddly_Config*/ body ffffff8008bba6a8-ffffff8008bba7d7 */

void Mod_MipiTx_FifoRddly_Config(void)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  bool bVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  
  uVar9 = uRamffffff800a2df77c;
  uVar8 = (uint)bRamffffff800a2df774;
  bVar5 = cRamffffff800a2df775 == '\b';
  uVar4 = uRamffffff800a2df778 / 16000;
  uVar6 = Drv_MipiTx_Hss_Get();
  uVar7 = Drv_MipiTx_FSMHact_Get();
  uVar4 = (uVar4 & 0x1fff) * uVar8 << (ulong)(uVar8 == 1 && bVar5) & 0xffff;
  uVar8 = uVar9 / 1000 & 0xffff;
  uVar6 = uVar6 & 0xffff;
  iVar1 = (uint)(uRamffffff800a2df7b4 >> 1) + (uint)(uRamffffff800a2df7b2 >> 1);
  uVar9 = 0;
  if (uVar8 != 0) {
    uVar9 = (int)(uVar4 * iVar1) / (int)uVar8;
  }
  uVar2 = 0;
  if (uVar6 <= uVar9) {
    uVar2 = uVar9 - uVar6;
  }
  uVar9 = uVar2;
  if (bRamffffff800a2df774 == 1) {
    uVar7 = uVar6 + (uVar7 & 0xffff);
    uVar3 = 0;
    if (uVar8 != 0) {
      uVar3 = ((iVar1 + (uint)(uRamffffff800a2df7b6 >> 1)) * uVar4) / uVar8;
    }
    uVar9 = 0;
    if (uVar7 <= uVar3) {
      uVar9 = uVar3 - uVar7;
    }
  }
  uVar7 = 0;
  if (bRamffffff800a2df773 != 0) {
    uVar7 = 0x8000 / ((uint)bRamffffff800a2df773 << 1);
  }
  uVar3 = 0;
  if (uVar8 != 0) {
    uVar3 = (((uint)(uRamffffff800a2df7b4 >> 1) + (uVar7 + (uRamffffff800a2df7b2 >> 1) & 0xffff)) *
            uVar4) / uVar8;
  }
  if (uVar2 <= uVar9) {
    uVar2 = uVar9;
  }
  iVar1 = uVar2 + (uVar3 - uVar6) / 7;
  Drv_MipiTx_FifoDelay_Set(iVar1);
  printk(0xffffff8009a321cd/*<KERN_3>"rddly is 0x%04lx;\n"*/,iVar1);
  return;
}


