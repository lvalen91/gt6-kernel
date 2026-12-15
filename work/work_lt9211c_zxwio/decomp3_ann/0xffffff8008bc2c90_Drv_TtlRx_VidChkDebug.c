/* Drv_TtlRx_VidChkDebug @ 0xffffff8008bc2c90/*Drv_TtlRx_VidChkDebug*/ body ffffff8008bc2c90-ffffff8008bc30b3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int Drv_TtlRx_VidChkDebug(void)

{
  byte bVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  int iVar9;
  uint uVar10;
  int iVar11;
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
  uint uVar22;
  uint uVar23;
  uint uVar24;
  ulong uVar25;
  
  bVar1 = bRamffffff800a2df84a;
  uVar25 = (ulong)bRamffffff800a2df84a;
  if (bRamffffff800a2df84a == 10) {
    uVar25 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,uVar25);
      Ocm_Timer0_Delay1ms(10);
      HDMI_WriteI2C_Byte(0xff,0x86);
      uVar2 = HDMI_ReadI2C_Byte(0x4f);
      uVar3 = HDMI_ReadI2C_Byte(0x52);
      uVar4 = HDMI_ReadI2C_Byte(0x53);
      iVar5 = HDMI_ReadI2C_Byte(0x50);
      uVar6 = HDMI_ReadI2C_Byte(0x51);
      uVar22 = uVar6 & 0xff | iVar5 << 8;
      uVar7 = HDMI_ReadI2C_Byte(0x57);
      uVar8 = HDMI_ReadI2C_Byte(0x5b);
      iVar9 = HDMI_ReadI2C_Byte(0x54);
      uVar10 = HDMI_ReadI2C_Byte(0x55);
      uVar23 = uVar10 & 0xff | iVar9 << 8;
      iVar11 = HDMI_ReadI2C_Byte(0x58);
      uVar12 = HDMI_ReadI2C_Byte(0x59);
      uVar12 = uVar12 & 0xff;
      uVar21 = iVar11 << 8;
      uVar24 = uVar12 | uVar21;
      uVar13 = HDMI_ReadI2C_Byte(0x62);
      uVar14 = HDMI_ReadI2C_Byte(99);
      uVar15 = HDMI_ReadI2C_Byte(0x60);
      uVar16 = HDMI_ReadI2C_Byte(0x61);
      uVar17 = HDMI_ReadI2C_Byte(0x5e);
      uVar18 = HDMI_ReadI2C_Byte(0x5f);
      uVar19 = HDMI_ReadI2C_Byte(0x5c);
      uVar20 = HDMI_ReadI2C_Byte(0x5d);
      printk((char *)0xffffff8009a33495/*<KERN_3>"phase: 0x%02x\n"*/,uVar25);
      printk((char *)0xffffff8009a32222/*<KERN_3>"sync_polarity = 0x%02x\n"*/,(ulong)(uVar2 & 0xff));
      printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)(uVar12 | uVar21 & 0xffff),
             (ulong)(uVar6 & 0xff | iVar5 << 8 & 0xffffU),
             (ulong)(uVar10 & 0xff | iVar9 << 8 & 0xffffU),
             (ulong)(uVar20 & 0xff | (uVar19 & 0xff) << 8),
             (ulong)(uVar16 & 0xff | (uVar15 & 0xff) << 8));
      iVar5 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)(uVar8 & 0xff),
                     (ulong)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(ulong)(uVar7 & 0xff),
                     (ulong)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                     (ulong)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
      uVar2 = (int)uVar25 + 1;
      uVar25 = (ulong)uVar2;
    } while (uVar2 != 10);
    if (uVar12 == 0 && (uVar21 & 0xffff) == 0) goto LAB_ffffff8008bc307c;
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,bVar1);
    Ocm_Timer0_Delay1ms(10);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar21 = HDMI_ReadI2C_Byte(0x4f);
    uVar3 = HDMI_ReadI2C_Byte(0x52);
    uVar4 = HDMI_ReadI2C_Byte(0x53);
    iVar5 = HDMI_ReadI2C_Byte(0x50);
    uVar6 = HDMI_ReadI2C_Byte(0x51);
    uVar22 = uVar6 & 0xff | iVar5 << 8;
    uVar7 = HDMI_ReadI2C_Byte(0x57);
    uVar8 = HDMI_ReadI2C_Byte(0x5b);
    iVar9 = HDMI_ReadI2C_Byte(0x54);
    uVar10 = HDMI_ReadI2C_Byte(0x55);
    uVar23 = uVar10 & 0xff | iVar9 << 8;
    iVar11 = HDMI_ReadI2C_Byte(0x58);
    uVar2 = HDMI_ReadI2C_Byte(0x59);
    uVar2 = uVar2 & 0xff;
    uVar12 = iVar11 << 8;
    uVar24 = uVar2 | uVar12;
    uVar13 = HDMI_ReadI2C_Byte(0x62);
    uVar14 = HDMI_ReadI2C_Byte(99);
    uVar15 = HDMI_ReadI2C_Byte(0x60);
    uVar16 = HDMI_ReadI2C_Byte(0x61);
    uVar17 = HDMI_ReadI2C_Byte(0x5e);
    uVar18 = HDMI_ReadI2C_Byte(0x5f);
    uVar19 = HDMI_ReadI2C_Byte(0x5c);
    uVar20 = HDMI_ReadI2C_Byte(0x5d);
    printk((char *)0xffffff8009a336d3/*<KERN_3>"video check phase: 0x%02x\n"*/,uVar25);
    printk((char *)0xffffff8009a336f0/*<KERN_3>"auto check: sync_polarity = 0x%02x\n"*/,(ulong)(uVar21 & 0xff));
    printk((char *)0xffffff8009a33716/*<KERN_3>"auto check: hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)(uVar2 | uVar12 & 0xffff),
           (ulong)(uVar6 & 0xff | iVar5 << 8 & 0xffffU),
           (ulong)(uVar10 & 0xff | iVar9 << 8 & 0xffffU),
           (ulong)(uVar20 & 0xff | (uVar19 & 0xff) << 8),
           (ulong)(uVar16 & 0xff | (uVar15 & 0xff) << 8));
    iVar5 = printk((char *)0xffffff8009a33751/*<KERN_3>"auto check: vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)(uVar8 & 0xff),
                   (ulong)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(ulong)(uVar7 & 0xff),
                   (ulong)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                   (ulong)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
    if (uVar2 == 0 && (uVar12 & 0xffff) == 0) goto LAB_ffffff8008bc307c;
  }
  if (((((uVar22 & 0xffff) != 0) && ((uVar24 & 0xffff) < (uint)_g_mstLt9211cVideoTiming * 2)) &&
      ((uVar23 & 0xffff) != 0)) &&
     (((uVar22 & 0xffff) < (uint)uRamffffff800a2df830 * 2 &&
      ((uVar23 & 0xffff) < (uint)uRamffffff800a2df82e * 2)))) {
    return iVar5;
  }
LAB_ffffff8008bc307c:
  iVar5 = printk((char *)0xffffff8009a3378c/*<KERN_3>"TtlRx, Video Check Unlocked!!!\n"*/);
  TtlRx_Deflection_VidChk = 1;
  return iVar5;
}


