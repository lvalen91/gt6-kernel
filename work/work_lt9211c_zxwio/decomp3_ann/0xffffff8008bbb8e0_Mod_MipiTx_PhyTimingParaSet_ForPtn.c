/* Mod_MipiTx_PhyTimingParaSet_ForPtn @ 0xffffff8008bbb8e0/*Mod_MipiTx_PhyTimingParaSet_ForPtn*/ body ffffff8008bbb8e0-ffffff8008bbbb2b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_MipiTx_PhyTimingParaSet_ForPtn(void)

{
  uint uVar1;
  char cVar2;
  uint uVar3;
  uint uVar4;
  ulong uVar5;
  uint uVar6;
  uint uVar7;
  int iVar8;
  int iVar9;
  ulong uVar10;
  ulong uVar11;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  cVar2 = b1MipiClockburst;
  uVar3 = HDMI_ReadI2C_Byte(0x89);
  uVar4 = uVar3 & 0x7f;
  if (cVar2 != '\0') {
    uVar4 = uVar3 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x89,uVar4);
  uVar5 = Drv_System_FmClk_Get(9);
  uVar10 = uVar5 & 0xffffffff;
  printk((char *)0xffffff8009a32570/*<KERN_3>"ulMipiDataRate: %ld, ulrdbyteclk: %ld\n"*/,(ulong)_ulMipiDataRate,uVar10 / 1000);
  iVar8 = (int)(uVar10 / 1000);
  iVar9 = (int)(uVar10 / 1000);
  uVar1 = (iVar9 + iVar8 * 2) * 2;
  uVar4 = uVar1 / 100 + 1;
  uVar7 = (uint)(iVar8 * 8 - iVar9) / 100;
  uVar3 = uVar7 + 4;
  uVar7 = uVar7 + 7;
  if (b1MipiClockburst == '\0') {
    uVar11 = (ulong)uVar1 / 0x19;
    uVar10 = (uVar5 & 0xffffffff) / 10000;
  }
  else {
    uVar6 = 5;
    if (_ulMipiDataRate < 0x1cfde1) {
      uVar6 = uVar1 / 0x19;
    }
    uVar11 = (ulong)uVar6;
    uVar10 = (ulong)((uVar1 / 100 & 0xff) + (uVar4 & 0xff) + (uVar6 & 0xff) + 2);
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x8a,uVar10);
  HDMI_WriteI2C_Byte(0xa4,uVar4);
  HDMI_WriteI2C_Byte(0xa5,(ulong)uVar1 / 100);
  HDMI_WriteI2C_Byte(0xa6,uVar3);
  HDMI_WriteI2C_Byte(0xa7,uVar11);
  HDMI_WriteI2C_Byte(0xa9,uVar7);
  printk((char *)0xffffff8009a32599/*<KERN_3>"ck_post (0xD4A9) = 0x%02x\n"*/,(ulong)(uVar7 & 0xff));
  printk((char *)0xffffff8009a325b6/*<KERN_3>"ck_zero (0xD4A7) = 0x%02x\n"*/,(ulong)((uint)uVar11 & 0xff));
  printk((char *)0xffffff8009a325d3/*<KERN_3>"hs_lpx  (0xD4A4) = 0x%02x\n"*/,(ulong)(uVar4 & 0xff));
  printk((char *)0xffffff8009a325f0/*<KERN_3>"hs_prep (0xD4A5) = 0x%02x\n"*/,(ulong)(uVar1 / 100 & 0xff));
  uVar3 = uVar3 & 0xff;
  printk((char *)0xffffff8009a3260d/*<KERN_3>"hs_trail(0xD4A6) = 0x%02x\n"*/,(ulong)uVar3);
  uVar4 = (uint)uVar10 & 0xff;
  printk((char *)0xffffff8009a3262a/*<KERN_3>"hs_rqst (0xD48A) = 0x%02x\n"*/,(ulong)uVar4);
  uVar7 = uVar3 + uVar4 + ((uint)uVar10 & 0xff) * 2 + 9 >> 1;
  if (b1MipiClockburst != '\x01') {
    uVar7 = uVar4 + (uVar3 + 0xd >> 1);
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 & 0xfffffffc);
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 | uVar7 + 0x14 >> 8);
  HDMI_WriteI2C_Byte(0x85,uVar7 + 0x14);
  return;
}


