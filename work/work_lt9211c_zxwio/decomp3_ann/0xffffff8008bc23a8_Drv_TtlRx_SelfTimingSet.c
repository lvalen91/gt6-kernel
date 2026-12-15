/* Drv_TtlRx_SelfTimingSet @ 0xffffff8008bc23a8/*Drv_TtlRx_SelfTimingSet*/ body ffffff8008bc23a8-ffffff8008bc2847 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_SelfTimingSet(void)

{
  ushort uVar1;
  ushort uVar2;
  ushort uVar3;
  ushort uVar4;
  ushort uVar5;
  ushort uVar6;
  ushort uVar7;
  ushort uVar8;
  ushort uVar9;
  ushort uVar10;
  byte bVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  int iVar16;
  uint uVar17;
  char *fmt;
  ulong uVar18;
  ushort uStack_88;
  ushort uStack_86;
  ushort uStack_84;
  ushort uStack_82;
  ushort uStack_80;
  ushort uStack_7e;
  ushort uStack_7c;
  ushort uStack_7a;
  ushort uStack_78;
  ushort uStack_76;
  long lStack_68;
  
  bVar11 = bRamffffff800a2df84a;
  lStack_68 = ___stack_chk_guard;
  uVar18 = (ulong)bRamffffff800a2df84a;
  if (bRamffffff800a2df84a == 10) {
    printk((char *)0xffffff8009a33479/*<KERN_3>"self timing phase check:\n"*/);
    uVar18 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,uVar18);
      HDMI_WriteI2C_Byte(0xff,0x86);
      Ocm_Timer0_Delay1ms(100);
      uVar12 = HDMI_ReadI2C_Byte(0x62);
      uVar13 = HDMI_ReadI2C_Byte(99);
      uVar12 = uVar13 & 0xff | (uVar12 & 0xff) << 8;
      uVar13 = HDMI_ReadI2C_Byte(0x60);
      uVar14 = HDMI_ReadI2C_Byte(0x61);
      uVar13 = uVar14 & 0xff | (uVar13 & 0xff) << 8;
      uVar14 = HDMI_ReadI2C_Byte(0x5e);
      uVar15 = HDMI_ReadI2C_Byte(0x5f);
      uVar14 = uVar15 & 0xff | (uVar14 & 0xff) << 8;
      iVar16 = HDMI_ReadI2C_Byte(0x5c);
      uVar17 = HDMI_ReadI2C_Byte(0x5d);
      uVar15 = uVar17 & 0xff | iVar16 << 8;
      printk((char *)0xffffff8009a33495/*<KERN_3>"phase: 0x%02x\n"*/,uVar18);
      printk((char *)0xffffff8009a334a6/*<KERN_3>"hact, htotal, vact, vtotal = %d %d %d %d\n"*/,(ulong)(uVar17 & 0xff | iVar16 << 8 & 0xffffU),(ulong)uVar13
             ,(ulong)uVar14,(ulong)uVar12);
      uVar17 = (int)uVar18 + 1;
      uVar18 = (ulong)uVar17;
    } while (uVar17 != 10);
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,bVar11);
    HDMI_WriteI2C_Byte(0xff,0x86);
    Ocm_Timer0_Delay1ms(100);
    uVar12 = HDMI_ReadI2C_Byte(0x62);
    uVar13 = HDMI_ReadI2C_Byte(99);
    uVar12 = uVar13 & 0xff | (uVar12 & 0xff) << 8;
    uVar13 = HDMI_ReadI2C_Byte(0x60);
    uVar14 = HDMI_ReadI2C_Byte(0x61);
    uVar13 = uVar14 & 0xff | (uVar13 & 0xff) << 8;
    uVar14 = HDMI_ReadI2C_Byte(0x5e);
    uVar15 = HDMI_ReadI2C_Byte(0x5f);
    uVar14 = uVar15 & 0xff | (uVar14 & 0xff) << 8;
    iVar16 = HDMI_ReadI2C_Byte(0x5c);
    uVar15 = HDMI_ReadI2C_Byte(0x5d);
    uVar15 = uVar15 & 0xff | iVar16 << 8;
    printk((char *)0xffffff8009a334d2/*<KERN_3>"************timing set phase: 0x%02x\n"*/,uVar18);
  }
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar18 = HDMI_ReadI2C_Byte(0xbf);
  if ((uVar18 & 1) == 0) {
    uVar17 = HDMI_ReadI2C_Byte(0xbf);
    if ((uVar17 >> 1 & 1) == 0) {
      uVar17 = HDMI_ReadI2C_Byte(0xbf);
      if ((uVar17 >> 2 & 1) == 0) {
        uVar17 = HDMI_ReadI2C_Byte(0xbf);
        if ((uVar17 >> 3 & 1) == 0) {
          fmt = (char *)0xffffff8009a33567/*<KERN_3>"No flag fit!\n"*/;
        }
        else {
          uVar15 = uVar15 - 4;
          fmt = (char *)0xffffff8009a33549/*<KERN_3>"flag check:   16bit BT1120\n"*/;
        }
      }
      else {
        uVar15 = uVar15 - 4;
        fmt = (char *)0xffffff8009a3352c/*<KERN_3>"flag check:   8bit BT1120\n"*/;
      }
    }
    else {
      uVar15 = uVar15 - 2;
      fmt = (char *)0xffffff8009a33515/*<KERN_3>"flag check:   BT656\n"*/;
    }
  }
  else {
    uVar15 = uVar15 - 2;
    fmt = (char *)0xffffff8009a334fa/*<KERN_3>"flag check:   BTA_T1004\n"*/;
  }
  printk(fmt);
  printk((char *)0xffffff8009a334a6/*<KERN_3>"hact, htotal, vact, vtotal = %d %d %d %d\n"*/,(ulong)(uVar15 & 0xffff),(ulong)uVar13,(ulong)uVar14,
         (ulong)uVar12);
  uVar9 = uRamffffff800a14de8a;
  uVar8 = uRamffffff800a14de88;
  uVar7 = uRamffffff800a14de86;
  uVar6 = uRamffffff800a14de84;
  uVar5 = uRamffffff800a14de82;
  uVar4 = uRamffffff800a14de7e;
  uVar3 = uRamffffff800a14de7c;
  uVar2 = uRamffffff800a14de7a;
  uVar1 = _g_stTtlRxResolution;
  if (cRamffffff800a2df84c == '\0') {
    if (((uint)uRamffffff800a14de7e == (uVar15 & 0xffff)) && (uRamffffff800a14de88 == uVar14)) {
      printk((char *)0xffffff8009a33577/*<KERN_3>"uci fit = 0x%02x\n"*/,0);
      printk((char *)0xffffff8009a3358b/*<KERN_3>"ucihact, ucivact = %d %d\n"*/,(ulong)uRamffffff800a14de7e,(ulong)uRamffffff800a14de88);
      uVar10 = uRamffffff800a14de8a;
      uVar9 = uRamffffff800a14de88;
      uVar8 = uRamffffff800a14de86;
      uVar7 = uRamffffff800a14de84;
      uVar6 = uRamffffff800a14de82;
      uVar5 = uRamffffff800a14de80;
      uVar4 = uRamffffff800a14de7e;
      uVar3 = uRamffffff800a14de7c;
      uVar2 = uRamffffff800a14de7a;
      uVar1 = _g_stTtlRxResolution;
      uStack_76 = uRamffffff800a14de8a;
      uStack_78 = uRamffffff800a14de88;
      uStack_7c = uRamffffff800a14de84;
      uStack_7e = uRamffffff800a14de82;
      uStack_7a = uRamffffff800a14de86;
      uStack_80 = uRamffffff800a14de80;
      uStack_82 = uRamffffff800a14de7e;
      uStack_86 = uRamffffff800a14de7a;
      uStack_88 = _g_stTtlRxResolution;
      uStack_84 = uRamffffff800a14de7c;
      Drv_TtlRx_TimingSet(&uStack_88);
      printk((char *)0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
      printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)uVar1,(ulong)uVar2,(ulong)uVar3,(ulong)uVar4,
             (ulong)uVar5);
      iVar16 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)uVar6,(ulong)uVar7,(ulong)uVar8,(ulong)uVar9
                      ,(ulong)uVar10);
      goto LAB_ffffff8008bc2810;
    }
  }
  else if (((cRamffffff800a2df84c == '\x01') && (uRamffffff800a14de80 == uVar13)) &&
          ((uRamffffff800a14de8a >> 1 == uVar12 || ((uRamffffff800a14de8a >> 1) + 1 == uVar12)))) {
    uStack_76 = uRamffffff800a14de8a;
    uStack_78 = uRamffffff800a14de88;
    uStack_7c = uRamffffff800a14de84;
    uStack_7e = uRamffffff800a14de82;
    uStack_7a = uRamffffff800a14de86;
    uStack_80 = (ushort)uVar13;
    uStack_82 = uRamffffff800a14de7e;
    uStack_86 = uRamffffff800a14de7a;
    uStack_88 = _g_stTtlRxResolution;
    uStack_84 = uRamffffff800a14de7c;
    Drv_TtlRx_TimingSet(&uStack_88);
    printk((char *)0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
    printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)uVar1,(ulong)uVar2,(ulong)uVar3,(ulong)uVar4,
           (ulong)uVar13);
    iVar16 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)uVar5,(ulong)uVar6,(ulong)uVar7,(ulong)uVar8,
                    (ulong)uVar9);
    goto LAB_ffffff8008bc2810;
  }
  iVar16 = printk((char *)0xffffff8009a335a7/*<KERN_3>"No timing fit!\n"*/);
LAB_ffffff8008bc2810:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar16);
  }
  return;
}


