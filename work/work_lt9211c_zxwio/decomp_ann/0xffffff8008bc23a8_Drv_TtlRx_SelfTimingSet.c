/* Drv_TtlRx_SelfTimingSet @ 0xffffff8008bc23a8/*Drv_TtlRx_SelfTimingSet*/ body ffffff8008bc23a8-ffffff8008bc2847 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_SelfTimingSet(void)

{
  undefined2 uVar1;
  undefined2 uVar2;
  undefined2 uVar3;
  undefined2 uVar4;
  undefined2 uVar5;
  undefined2 uVar6;
  ushort uVar7;
  ushort uVar8;
  char cVar9;
  short sVar10;
  ushort uVar11;
  ushort uVar12;
  ushort uVar13;
  ushort uVar14;
  ushort uVar15;
  uint uVar16;
  ulong uVar17;
  undefined8 uVar18;
  int iVar19;
  undefined2 uStack_88;
  undefined2 uStack_86;
  undefined2 uStack_84;
  ushort uStack_82;
  ushort uStack_80;
  undefined2 uStack_7e;
  undefined2 uStack_7c;
  undefined2 uStack_7a;
  ushort uStack_78;
  ushort uStack_76;
  long lStack_68;
  
  cVar9 = cRamffffff800a2df84a;
  lStack_68 = ___stack_chk_guard;
  if (cRamffffff800a2df84a == '\n') {
    printk(0xffffff8009a33479/*<KERN_3>"self timing phase check:\n"*/);
    iVar19 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,iVar19);
      HDMI_WriteI2C_Byte(0xff,0x86);
      Ocm_Timer0_Delay1ms(100);
      sVar10 = HDMI_ReadI2C_Byte(0x62);
      uVar11 = HDMI_ReadI2C_Byte(99);
      uVar11 = uVar11 & 0xff | sVar10 << 8;
      sVar10 = HDMI_ReadI2C_Byte(0x60);
      uVar12 = HDMI_ReadI2C_Byte(0x61);
      uVar12 = uVar12 & 0xff | sVar10 << 8;
      sVar10 = HDMI_ReadI2C_Byte(0x5e);
      uVar13 = HDMI_ReadI2C_Byte(0x5f);
      uVar13 = uVar13 & 0xff | sVar10 << 8;
      sVar10 = HDMI_ReadI2C_Byte(0x5c);
      uVar14 = HDMI_ReadI2C_Byte(0x5d);
      uVar15 = uVar14 & 0xff | sVar10 << 8;
      printk(0xffffff8009a33495/*<KERN_3>"phase: 0x%02x\n"*/,iVar19);
      printk(0xffffff8009a334a6/*<KERN_3>"hact, htotal, vact, vtotal = %d %d %d %d\n"*/,uVar14 & 0xff | sVar10 << 8,uVar12,uVar13,uVar11);
      iVar19 = iVar19 + 1;
    } while (iVar19 != 10);
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,cVar9);
    HDMI_WriteI2C_Byte(0xff,0x86);
    Ocm_Timer0_Delay1ms(100);
    sVar10 = HDMI_ReadI2C_Byte(0x62);
    uVar11 = HDMI_ReadI2C_Byte(99);
    uVar11 = uVar11 & 0xff | sVar10 << 8;
    sVar10 = HDMI_ReadI2C_Byte(0x60);
    uVar12 = HDMI_ReadI2C_Byte(0x61);
    uVar12 = uVar12 & 0xff | sVar10 << 8;
    sVar10 = HDMI_ReadI2C_Byte(0x5e);
    uVar13 = HDMI_ReadI2C_Byte(0x5f);
    uVar13 = uVar13 & 0xff | sVar10 << 8;
    sVar10 = HDMI_ReadI2C_Byte(0x5c);
    uVar15 = HDMI_ReadI2C_Byte(0x5d);
    uVar15 = uVar15 & 0xff | sVar10 << 8;
    printk(0xffffff8009a334d2/*<KERN_3>"************timing set phase: 0x%02x\n"*/,cVar9);
  }
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar17 = HDMI_ReadI2C_Byte(0xbf);
  if ((uVar17 & 1) == 0) {
    uVar16 = HDMI_ReadI2C_Byte(0xbf);
    if ((uVar16 >> 1 & 1) == 0) {
      uVar16 = HDMI_ReadI2C_Byte(0xbf);
      if ((uVar16 >> 2 & 1) == 0) {
        uVar16 = HDMI_ReadI2C_Byte(0xbf);
        if ((uVar16 >> 3 & 1) == 0) {
          uVar18 = 0xffffff8009a33567/*<KERN_3>"No flag fit!\n"*/;
        }
        else {
          uVar15 = uVar15 - 4;
          uVar18 = 0xffffff8009a33549/*<KERN_3>"flag check:   16bit BT1120\n"*/;
        }
      }
      else {
        uVar15 = uVar15 - 4;
        uVar18 = 0xffffff8009a3352c/*<KERN_3>"flag check:   8bit BT1120\n"*/;
      }
    }
    else {
      uVar15 = uVar15 - 2;
      uVar18 = 0xffffff8009a33515/*<KERN_3>"flag check:   BT656\n"*/;
    }
  }
  else {
    uVar15 = uVar15 - 2;
    uVar18 = 0xffffff8009a334fa/*<KERN_3>"flag check:   BTA_T1004\n"*/;
  }
  printk(uVar18);
  printk(0xffffff8009a334a6/*<KERN_3>"hact, htotal, vact, vtotal = %d %d %d %d\n"*/,uVar15,uVar12,uVar13,uVar11);
  uVar8 = uRamffffff800a14de8a;
  uVar7 = uRamffffff800a14de88;
  uVar6 = uRamffffff800a14de86;
  uVar5 = uRamffffff800a14de84;
  uVar4 = uRamffffff800a14de82;
  uVar14 = uRamffffff800a14de7e;
  uVar3 = uRamffffff800a14de7c;
  uVar2 = uRamffffff800a14de7a;
  uVar1 = _g_stTtlRxResolution;
  if (cRamffffff800a2df84c == '\0') {
    if ((uRamffffff800a14de7e == uVar15) && (uRamffffff800a14de88 == uVar13)) {
      printk(0xffffff8009a33577/*<KERN_3>"uci fit = 0x%02x\n"*/,0);
      printk(0xffffff8009a3358b/*<KERN_3>"ucihact, ucivact = %d %d\n"*/,uRamffffff800a14de7e,uRamffffff800a14de88);
      uVar15 = uRamffffff800a14de8a;
      uVar13 = uRamffffff800a14de88;
      uVar6 = uRamffffff800a14de86;
      uVar5 = uRamffffff800a14de84;
      uVar4 = uRamffffff800a14de82;
      uVar12 = uRamffffff800a14de80;
      uVar11 = uRamffffff800a14de7e;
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
      printk(0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
      printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar1,uVar2,uVar3,uVar11,uVar12);
      printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar4,uVar5,uVar6,uVar13,uVar15);
      goto LAB_ffffff8008bc2810;
    }
  }
  else if (((cRamffffff800a2df84c == '\x01') && (uRamffffff800a14de80 == uVar12)) &&
          ((uRamffffff800a14de8a >> 1 == uVar11 ||
           ((ushort)((uRamffffff800a14de8a >> 1) + 1) == uVar11)))) {
    uStack_76 = uRamffffff800a14de8a;
    uStack_78 = uRamffffff800a14de88;
    uStack_7c = uRamffffff800a14de84;
    uStack_7e = uRamffffff800a14de82;
    uStack_7a = uRamffffff800a14de86;
    uStack_82 = uRamffffff800a14de7e;
    uStack_86 = uRamffffff800a14de7a;
    uStack_88 = _g_stTtlRxResolution;
    uStack_84 = uRamffffff800a14de7c;
    uStack_80 = uVar12;
    Drv_TtlRx_TimingSet(&uStack_88);
    printk(0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
    printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar1,uVar2,uVar3,uVar14,uVar12);
    printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar4,uVar5,uVar6,uVar7,uVar8);
    goto LAB_ffffff8008bc2810;
  }
  printk(0xffffff8009a335a7/*<KERN_3>"No timing fit!\n"*/);
LAB_ffffff8008bc2810:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


