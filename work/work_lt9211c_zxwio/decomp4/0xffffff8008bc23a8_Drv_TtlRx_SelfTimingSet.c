/* Drv_TtlRx_SelfTimingSet @ 0xffffff8008bc23a8 body ffffff8008bc23a8-ffffff8008bc2847 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_SelfTimingSet(void)

{
  undefined2 uVar1;
  undefined2 uVar2;
  undefined2 uVar3;
  undefined2 uVar4;
  undefined2 uVar5;
  undefined2 uVar6;
  undefined2 uVar7;
  undefined2 uVar8;
  undefined2 uVar9;
  undefined2 uVar10;
  byte bVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  int iVar16;
  uint uVar17;
  char *fmt;
  ulong uVar18;
  byte abStack_88 [2];
  byte abStack_86 [2];
  byte abStack_84 [2];
  byte abStack_82 [2];
  byte abStack_80 [2];
  byte abStack_7e [2];
  byte abStack_7c [2];
  byte abStack_7a [2];
  byte abStack_78 [2];
  byte abStack_76 [14];
  long lStack_68;
  
  bVar11 = g_mstLt9211cVideoTiming[0x1e];
  lStack_68 = ___stack_chk_guard;
  uVar18 = (ulong)g_mstLt9211cVideoTiming[0x1e];
  if (g_mstLt9211cVideoTiming[0x1e] == 10) {
    printk((char *)0xffffff8009a33479);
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
      printk((char *)0xffffff8009a33495,uVar18);
      printk((char *)0xffffff8009a334a6,(ulong)(uVar17 & 0xff | iVar16 << 8 & 0xffffU),(ulong)uVar13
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
    printk((char *)0xffffff8009a334d2,uVar18);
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
          fmt = (char *)0xffffff8009a33567;
        }
        else {
          uVar15 = uVar15 - 4;
          fmt = (char *)0xffffff8009a33549;
        }
      }
      else {
        uVar15 = uVar15 - 4;
        fmt = (char *)0xffffff8009a3352c;
      }
    }
    else {
      uVar15 = uVar15 - 2;
      fmt = (char *)0xffffff8009a33515;
    }
  }
  else {
    uVar15 = uVar15 - 2;
    fmt = (char *)0xffffff8009a334fa;
  }
  printk(fmt);
  printk((char *)0xffffff8009a334a6,(ulong)(uVar15 & 0xffff),(ulong)uVar13,(ulong)uVar14,
         (ulong)uVar12);
  uVar9 = g_stTtlRxResolution._18_2_;
  uVar8 = g_stTtlRxResolution._16_2_;
  uVar7 = g_stTtlRxResolution._14_2_;
  uVar6 = g_stTtlRxResolution._12_2_;
  uVar5 = g_stTtlRxResolution._10_2_;
  uVar4 = g_stTtlRxResolution._6_2_;
  uVar3 = g_stTtlRxResolution._4_2_;
  uVar2 = g_stTtlRxResolution._2_2_;
  uVar1 = g_stTtlRxResolution._0_2_;
  if (g_mstLt9211cVideoTiming[0x20] == 0) {
    if (((uint)(ushort)g_stTtlRxResolution._6_2_ == (uVar15 & 0xffff)) &&
       ((ushort)g_stTtlRxResolution._16_2_ == uVar14)) {
      printk((char *)0xffffff8009a33577,0);
      printk((char *)0xffffff8009a3358b,(ulong)(ushort)g_stTtlRxResolution._6_2_,
             (ulong)(ushort)g_stTtlRxResolution._16_2_);
      uVar10 = g_stTtlRxResolution._18_2_;
      uVar9 = g_stTtlRxResolution._16_2_;
      uVar8 = g_stTtlRxResolution._14_2_;
      uVar7 = g_stTtlRxResolution._12_2_;
      uVar6 = g_stTtlRxResolution._10_2_;
      uVar5 = g_stTtlRxResolution._8_2_;
      uVar4 = g_stTtlRxResolution._6_2_;
      uVar3 = g_stTtlRxResolution._4_2_;
      uVar2 = g_stTtlRxResolution._2_2_;
      uVar1 = g_stTtlRxResolution._0_2_;
      abStack_76[0] = g_stTtlRxResolution[0x12];
      abStack_76[1] = g_stTtlRxResolution[0x13];
      abStack_78[0] = g_stTtlRxResolution[0x10];
      abStack_78[1] = g_stTtlRxResolution[0x11];
      abStack_7c[0] = g_stTtlRxResolution[0xc];
      abStack_7c[1] = g_stTtlRxResolution[0xd];
      abStack_7e[0] = g_stTtlRxResolution[10];
      abStack_7e[1] = g_stTtlRxResolution[0xb];
      abStack_7a[0] = g_stTtlRxResolution[0xe];
      abStack_7a[1] = g_stTtlRxResolution[0xf];
      abStack_80[0] = g_stTtlRxResolution[8];
      abStack_80[1] = g_stTtlRxResolution[9];
      abStack_82[0] = g_stTtlRxResolution[6];
      abStack_82[1] = g_stTtlRxResolution[7];
      abStack_86[0] = g_stTtlRxResolution[2];
      abStack_86[1] = g_stTtlRxResolution[3];
      abStack_88[0] = g_stTtlRxResolution[0];
      abStack_88[1] = g_stTtlRxResolution[1];
      abStack_84[0] = g_stTtlRxResolution[4];
      abStack_84[1] = g_stTtlRxResolution[5];
      Drv_TtlRx_TimingSet(abStack_88);
      printk((char *)0xffffff8009a33465);
      printk((char *)0xffffff8009a3245c,(ulong)(ushort)uVar1,(ulong)(ushort)uVar2,
             (ulong)(ushort)uVar3,(ulong)(ushort)uVar4,(ulong)(ushort)uVar5);
      iVar16 = printk((char *)0xffffff8009a3248b,(ulong)(ushort)uVar6,(ulong)(ushort)uVar7,
                      (ulong)(ushort)uVar8,(ulong)(ushort)uVar9,(ulong)(ushort)uVar10);
      goto LAB_ffffff8008bc2810;
    }
  }
  else if (((g_mstLt9211cVideoTiming[0x20] == 1) && ((ushort)g_stTtlRxResolution._8_2_ == uVar13))
          && (((ushort)g_stTtlRxResolution._18_2_ >> 1 == uVar12 ||
              (((ushort)g_stTtlRxResolution._18_2_ >> 1) + 1 == uVar12)))) {
    abStack_76[0] = g_stTtlRxResolution[0x12];
    abStack_76[1] = g_stTtlRxResolution[0x13];
    abStack_78[0] = g_stTtlRxResolution[0x10];
    abStack_78[1] = g_stTtlRxResolution[0x11];
    abStack_7c[0] = g_stTtlRxResolution[0xc];
    abStack_7c[1] = g_stTtlRxResolution[0xd];
    abStack_7e[0] = g_stTtlRxResolution[10];
    abStack_7e[1] = g_stTtlRxResolution[0xb];
    abStack_7a[0] = g_stTtlRxResolution[0xe];
    abStack_7a[1] = g_stTtlRxResolution[0xf];
    abStack_80 = SUB42(uVar13,0);
    abStack_82[0] = g_stTtlRxResolution[6];
    abStack_82[1] = g_stTtlRxResolution[7];
    abStack_86[0] = g_stTtlRxResolution[2];
    abStack_86[1] = g_stTtlRxResolution[3];
    abStack_88[0] = g_stTtlRxResolution[0];
    abStack_88[1] = g_stTtlRxResolution[1];
    abStack_84[0] = g_stTtlRxResolution[4];
    abStack_84[1] = g_stTtlRxResolution[5];
    Drv_TtlRx_TimingSet(abStack_88);
    printk((char *)0xffffff8009a33465);
    printk((char *)0xffffff8009a3245c,(ulong)(ushort)uVar1,(ulong)(ushort)uVar2,(ulong)(ushort)uVar3
           ,(ulong)(ushort)uVar4,(ulong)uVar13);
    iVar16 = printk((char *)0xffffff8009a3248b,(ulong)(ushort)uVar5,(ulong)(ushort)uVar6,
                    (ulong)(ushort)uVar7,(ulong)(ushort)uVar8,(ulong)(ushort)uVar9);
    goto LAB_ffffff8008bc2810;
  }
  iVar16 = printk((char *)0xffffff8009a335a7);
LAB_ffffff8008bc2810:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar16);
  }
  return;
}


