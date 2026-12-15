/* Drv_TtlRx_VidChkDebug @ 0xffffff8008bc2c90/*Drv_TtlRx_VidChkDebug*/ body ffffff8008bc2c90-ffffff8008bc30b3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_VidChkDebug(void)

{
  ushort uVar1;
  char cVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  short sVar6;
  ushort uVar7;
  short sVar8;
  ushort uVar9;
  short sVar10;
  ushort uVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  uint uVar19;
  uint uVar20;
  uint uVar21;
  ushort uVar22;
  ushort uVar23;
  ushort uVar24;
  int iVar25;
  
  cVar2 = cRamffffff800a2df84a;
  if (cRamffffff800a2df84a == '\n') {
    iVar25 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,iVar25);
      Ocm_Timer0_Delay1ms(10);
      HDMI_WriteI2C_Byte(0xff,0x86);
      uVar3 = HDMI_ReadI2C_Byte(0x4f);
      uVar12 = HDMI_ReadI2C_Byte(0x52);
      uVar13 = HDMI_ReadI2C_Byte(0x53);
      sVar6 = HDMI_ReadI2C_Byte(0x50);
      uVar7 = HDMI_ReadI2C_Byte(0x51);
      uVar22 = uVar7 & 0xff | sVar6 << 8;
      uVar4 = HDMI_ReadI2C_Byte(0x57);
      uVar5 = HDMI_ReadI2C_Byte(0x5b);
      sVar8 = HDMI_ReadI2C_Byte(0x54);
      uVar9 = HDMI_ReadI2C_Byte(0x55);
      uVar23 = uVar9 & 0xff | sVar8 << 8;
      sVar10 = HDMI_ReadI2C_Byte(0x58);
      uVar11 = HDMI_ReadI2C_Byte(0x59);
      uVar11 = uVar11 & 0xff;
      uVar1 = sVar10 << 8;
      uVar24 = uVar11 | uVar1;
      uVar14 = HDMI_ReadI2C_Byte(0x62);
      uVar15 = HDMI_ReadI2C_Byte(99);
      uVar16 = HDMI_ReadI2C_Byte(0x60);
      uVar17 = HDMI_ReadI2C_Byte(0x61);
      uVar18 = HDMI_ReadI2C_Byte(0x5e);
      uVar19 = HDMI_ReadI2C_Byte(0x5f);
      uVar20 = HDMI_ReadI2C_Byte(0x5c);
      uVar21 = HDMI_ReadI2C_Byte(0x5d);
      printk(0xffffff8009a33495/*<KERN_3>"phase: 0x%02x\n"*/,iVar25);
      printk(0xffffff8009a32222/*<KERN_3>"sync_polarity = 0x%02x\n"*/,uVar3);
      printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar11 | uVar1,uVar7 & 0xff | sVar6 << 8,uVar9 & 0xff | sVar8 << 8,
             uVar21 & 0xff | (uVar20 & 0xff) << 8,uVar17 & 0xff | (uVar16 & 0xff) << 8);
      printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar5,uVar13 & 0xff | (uVar12 & 0xff) << 8,uVar4,
             uVar19 & 0xff | (uVar18 & 0xff) << 8,uVar15 & 0xff | (uVar14 & 0xff) << 8);
      iVar25 = iVar25 + 1;
    } while (iVar25 != 10);
    if (uVar11 == 0 && uVar1 == 0) goto LAB_ffffff8008bc307c;
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,cVar2);
    Ocm_Timer0_Delay1ms(10);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar3 = HDMI_ReadI2C_Byte(0x4f);
    uVar12 = HDMI_ReadI2C_Byte(0x52);
    uVar13 = HDMI_ReadI2C_Byte(0x53);
    sVar6 = HDMI_ReadI2C_Byte(0x50);
    uVar7 = HDMI_ReadI2C_Byte(0x51);
    uVar22 = uVar7 & 0xff | sVar6 << 8;
    uVar4 = HDMI_ReadI2C_Byte(0x57);
    uVar5 = HDMI_ReadI2C_Byte(0x5b);
    sVar8 = HDMI_ReadI2C_Byte(0x54);
    uVar9 = HDMI_ReadI2C_Byte(0x55);
    uVar23 = uVar9 & 0xff | sVar8 << 8;
    sVar10 = HDMI_ReadI2C_Byte(0x58);
    uVar11 = HDMI_ReadI2C_Byte(0x59);
    uVar11 = uVar11 & 0xff;
    uVar1 = sVar10 << 8;
    uVar24 = uVar11 | uVar1;
    uVar14 = HDMI_ReadI2C_Byte(0x62);
    uVar15 = HDMI_ReadI2C_Byte(99);
    uVar16 = HDMI_ReadI2C_Byte(0x60);
    uVar17 = HDMI_ReadI2C_Byte(0x61);
    uVar18 = HDMI_ReadI2C_Byte(0x5e);
    uVar19 = HDMI_ReadI2C_Byte(0x5f);
    uVar20 = HDMI_ReadI2C_Byte(0x5c);
    uVar21 = HDMI_ReadI2C_Byte(0x5d);
    printk(0xffffff8009a336d3/*<KERN_3>"video check phase: 0x%02x\n"*/,cVar2);
    printk(0xffffff8009a336f0/*<KERN_3>"auto check: sync_polarity = 0x%02x\n"*/,uVar3);
    printk(0xffffff8009a33716/*<KERN_3>"auto check: hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar11 | uVar1,uVar7 & 0xff | sVar6 << 8,uVar9 & 0xff | sVar8 << 8,
           uVar21 & 0xff | (uVar20 & 0xff) << 8,uVar17 & 0xff | (uVar16 & 0xff) << 8);
    printk(0xffffff8009a33751/*<KERN_3>"auto check: vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar5,uVar13 & 0xff | (uVar12 & 0xff) << 8,uVar4,
           uVar19 & 0xff | (uVar18 & 0xff) << 8,uVar15 & 0xff | (uVar14 & 0xff) << 8);
    if (uVar11 == 0 && uVar1 == 0) goto LAB_ffffff8008bc307c;
  }
  if ((((uVar22 != 0) && ((uint)uVar24 < (uint)_g_mstLt9211cVideoTiming * 2)) && (uVar23 != 0)) &&
     (((uint)uVar22 < (uint)uRamffffff800a2df830 * 2 &&
      ((uint)uVar23 < (uint)uRamffffff800a2df82e * 2)))) {
    return;
  }
LAB_ffffff8008bc307c:
  printk(0xffffff8009a3378c/*<KERN_3>"TtlRx, Video Check Unlocked!!!\n"*/);
  TtlRx_Deflection_VidChk = 1;
  return;
}


