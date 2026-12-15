/* Mod_MipiTx_FifoRddly_Config @ 0xffffff8008bba6a8/*Mod_MipiTx_FifoRddly_Config*/ body ffffff8008bba6a8-ffffff8008bba7d7 */

int Mod_MipiTx_FifoRddly_Config(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  bool bVar4;
  uint uVar5;
  uint uVar6;
  int iVar7;
  uint uVar8;
  uint uVar9;
  
  uVar9 = uRamffffff800a2df77c;
  uVar8 = (uint)bRamffffff800a2df774;
  bVar4 = cRamffffff800a2df775 == '\b';
  uVar3 = uRamffffff800a2df778 / 16000;
  uVar5 = Drv_MipiTx_Hss_Get();
  uVar6 = Drv_MipiTx_FSMHact_Get();
  uVar3 = (uVar3 & 0x1fff) * uVar8 << (ulong)(uVar8 == 1 && bVar4) & 0xffff;
  uVar8 = uVar9 / 1000 & 0xffff;
  uVar5 = uVar5 & 0xffff;
  iVar7 = (uint)(uRamffffff800a2df7b4 >> 1) + (uint)(uRamffffff800a2df7b2 >> 1);
  uVar9 = 0;
  if (uVar8 != 0) {
    uVar9 = (int)(uVar3 * iVar7) / (int)uVar8;
  }
  uVar1 = 0;
  if (uVar5 <= uVar9) {
    uVar1 = uVar9 - uVar5;
  }
  uVar9 = uVar1;
  if (bRamffffff800a2df774 == 1) {
    uVar6 = uVar5 + (uVar6 & 0xffff);
    uVar2 = 0;
    if (uVar8 != 0) {
      uVar2 = ((iVar7 + (uint)(uRamffffff800a2df7b6 >> 1)) * uVar3) / uVar8;
    }
    uVar9 = 0;
    if (uVar6 <= uVar2) {
      uVar9 = uVar2 - uVar6;
    }
  }
  uVar6 = 0;
  if (bRamffffff800a2df773 != 0) {
    uVar6 = 0x8000 / ((uint)bRamffffff800a2df773 << 1);
  }
  uVar2 = 0;
  if (uVar8 != 0) {
    uVar2 = (((uint)(uRamffffff800a2df7b4 >> 1) + (uVar6 + (uRamffffff800a2df7b2 >> 1) & 0xffff)) *
            uVar3) / uVar8;
  }
  if (uVar1 <= uVar9) {
    uVar1 = uVar9;
  }
  uVar1 = uVar1 + (uVar2 - uVar5) / 7;
  Drv_MipiTx_FifoDelay_Set(uVar1);
  iVar7 = printk((char *)0xffffff8009a321cd/*<KERN_3>"rddly is 0x%04lx;\n"*/,(ulong)uVar1);
  return iVar7;
}


