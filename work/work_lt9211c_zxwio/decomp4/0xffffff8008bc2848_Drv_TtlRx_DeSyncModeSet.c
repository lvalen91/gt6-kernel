/* Drv_TtlRx_DeSyncModeSet @ 0xffffff8008bc2848 body ffffff8008bc2848-ffffff8008bc2baf */

ulong Drv_TtlRx_DeSyncModeSet(void)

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
  uint uVar11;
  uint uVar12;
  ulong uVar13;
  long lVar14;
  char *fmt;
  
  if (g_mstLt9211cVideoTiming._6_2_ == g_stTtlRxResolution._6_2_) {
    lVar14 = 1;
    if (((g_mstLt9211cVideoTiming._16_2_ == g_stTtlRxResolution._16_2_) &&
        (g_mstLt9211cVideoTiming._8_2_ == g_stTtlRxResolution._8_2_)) &&
       (g_mstLt9211cVideoTiming._18_2_ == g_stTtlRxResolution._18_2_)) {
      printk((char *)0xffffff8009a33577,0);
      printk((char *)0xffffff8009a3358b,(ulong)(ushort)g_stTtlRxResolution._6_2_,
             (ulong)(ushort)g_stTtlRxResolution._16_2_);
      lVar14 = 0;
    }
  }
  else {
    lVar14 = 1;
  }
  lVar14 = lVar14 * 0x16;
  uVar1 = *(ushort *)(g_stTtlRxResolution + lVar14 + 0x12);
  uVar2 = *(ushort *)(g_stTtlRxResolution + lVar14 + 6);
  uVar3 = *(ushort *)(g_stTtlRxResolution + lVar14 + 4);
  uVar4 = *(ushort *)(g_stTtlRxResolution + lVar14);
  uVar5 = *(ushort *)(g_stTtlRxResolution + lVar14 + 2);
  uVar6 = *(ushort *)(g_stTtlRxResolution + lVar14 + 8);
  uVar7 = *(ushort *)(g_stTtlRxResolution + lVar14 + 0x10);
  uVar8 = *(ushort *)(g_stTtlRxResolution + lVar14 + 0xe);
  uVar9 = *(ushort *)(g_stTtlRxResolution + lVar14 + 10);
  uVar10 = *(ushort *)(g_stTtlRxResolution + lVar14 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xd0,uVar2 >> 8);
  HDMI_WriteI2C_Byte(0xd1,(ulong)uVar2);
  HDMI_WriteI2C_Byte(0xd2,uVar3 >> 8);
  HDMI_WriteI2C_Byte(0xd3,(ulong)uVar3);
  HDMI_WriteI2C_Byte(0xd4,uVar4 >> 8);
  HDMI_WriteI2C_Byte(0xd5,(ulong)uVar4);
  HDMI_WriteI2C_Byte(0xd6,uVar5 >> 8);
  HDMI_WriteI2C_Byte(0xd7,(ulong)uVar5);
  HDMI_WriteI2C_Byte(0xd8,uVar6 >> 8);
  HDMI_WriteI2C_Byte(0xd9,(ulong)uVar6);
  HDMI_WriteI2C_Byte(0xda,uVar7 >> 8);
  HDMI_WriteI2C_Byte(0xdb,(ulong)uVar7);
  HDMI_WriteI2C_Byte(0xdc,uVar8 >> 8);
  HDMI_WriteI2C_Byte(0xdd,(ulong)uVar8);
  HDMI_WriteI2C_Byte(0xde,uVar9 >> 8);
  HDMI_WriteI2C_Byte(0xdf,(ulong)uVar9);
  HDMI_WriteI2C_Byte(0xe0,uVar10 >> 8);
  HDMI_WriteI2C_Byte(0xe1,(ulong)uVar10);
  printk((char *)0xffffff8009a33465);
  printk((char *)0xffffff8009a3245c,(ulong)uVar4,(ulong)uVar5,(ulong)uVar3,(ulong)uVar2,(ulong)uVar6
        );
  uVar11 = printk((char *)0xffffff8009a3248b,(ulong)uVar9,(ulong)uVar10,(ulong)uVar8,(ulong)uVar7,
                  (ulong)uVar1);
  if (g_mstLt9211cVideoTiming[0x1f] == 2) {
    uVar11 = 0x40;
    fmt = (char *)0xffffff8009a33644;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x1f] != 1) goto LAB_ffffff8008bc2b60;
    Ocm_Timer0_Delay1ms(100);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar11 = HDMI_ReadI2C_Byte(0x4f);
    printk((char *)0xffffff8009a335b9,(ulong)(uVar11 & 0xff));
    if ((uVar11 >> 2 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar12 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar12 & 0xfffffffe);
      printk((char *)0xffffff8009a335dd);
    }
    if (((uVar11 & 0xff) >> 3 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar11 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffd);
      printk((char *)0xffffff8009a33600);
    }
    HDMI_WriteI2C_Byte(0xff,0x85);
    uVar11 = HDMI_ReadI2C_Byte(199);
    HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffb);
    uVar11 = 0x80;
    fmt = (char *)0xffffff8009a33623;
  }
  uVar12 = HDMI_ReadI2C_Byte(199);
  HDMI_WriteI2C_Byte(199,uVar12 | uVar11);
  uVar11 = printk(fmt);
LAB_ffffff8008bc2b60:
  if (g_mstLt9211cVideoTiming[0x20] == 1) {
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 | 0xffffff80;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x20] != 0) {
      return (ulong)uVar11;
    }
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 & 0x7f;
  }
  uVar13 = HDMI_WriteI2C_Byte(200,uVar11);
  return uVar13;
}


