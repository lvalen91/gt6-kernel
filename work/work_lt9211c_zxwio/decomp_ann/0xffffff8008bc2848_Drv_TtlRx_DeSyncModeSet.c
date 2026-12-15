/* Drv_TtlRx_DeSyncModeSet @ 0xffffff8008bc2848/*Drv_TtlRx_DeSyncModeSet*/ body ffffff8008bc2848-ffffff8008bc2baf */

void Drv_TtlRx_DeSyncModeSet(void)

{
  undefined2 uVar1;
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
  long lVar13;
  undefined8 uVar14;
  
  if (sRamffffff800a2df832 == sRamffffff800a14de7e) {
    lVar13 = 1;
    if (((sRamffffff800a2df83c == sRamffffff800a14de88) &&
        (sRamffffff800a2df834 == sRamffffff800a14de80)) &&
       (sRamffffff800a2df83e == sRamffffff800a14de8a)) {
      printk(0xffffff8009a33577/*<KERN_3>"uci fit = 0x%02x\n"*/,0);
      printk(0xffffff8009a3358b/*<KERN_3>"ucihact, ucivact = %d %d\n"*/,sRamffffff800a14de7e,sRamffffff800a14de88);
      lVar13 = 0;
    }
  }
  else {
    lVar13 = 1;
  }
  lVar13 = lVar13 * 0x16;
  uVar1 = *(undefined2 *)(lVar13 + -0x7ff5eb2176);
  uVar2 = *(ushort *)(lVar13 + -0x7ff5eb2182);
  uVar3 = *(ushort *)(lVar13 + -0x7ff5eb2184);
  uVar4 = *(ushort *)(&g_stTtlRxResolution + lVar13);
  uVar5 = *(ushort *)(lVar13 + -0x7ff5eb2186);
  uVar6 = *(ushort *)(lVar13 + -0x7ff5eb2180);
  uVar7 = *(ushort *)(lVar13 + -0x7ff5eb2178);
  uVar8 = *(ushort *)(lVar13 + -0x7ff5eb217a);
  uVar9 = *(ushort *)(lVar13 + -0x7ff5eb217e);
  uVar10 = *(ushort *)(lVar13 + -0x7ff5eb217c);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xd0,uVar2 >> 8);
  HDMI_WriteI2C_Byte(0xd1,uVar2);
  HDMI_WriteI2C_Byte(0xd2,uVar3 >> 8);
  HDMI_WriteI2C_Byte(0xd3,uVar3);
  HDMI_WriteI2C_Byte(0xd4,uVar4 >> 8);
  HDMI_WriteI2C_Byte(0xd5,uVar4);
  HDMI_WriteI2C_Byte(0xd6,uVar5 >> 8);
  HDMI_WriteI2C_Byte(0xd7,uVar5);
  HDMI_WriteI2C_Byte(0xd8,uVar6 >> 8);
  HDMI_WriteI2C_Byte(0xd9,uVar6);
  HDMI_WriteI2C_Byte(0xda,uVar7 >> 8);
  HDMI_WriteI2C_Byte(0xdb,uVar7);
  HDMI_WriteI2C_Byte(0xdc,uVar8 >> 8);
  HDMI_WriteI2C_Byte(0xdd,uVar8);
  HDMI_WriteI2C_Byte(0xde,uVar9 >> 8);
  HDMI_WriteI2C_Byte(0xdf,uVar9);
  HDMI_WriteI2C_Byte(0xe0,uVar10 >> 8);
  HDMI_WriteI2C_Byte(0xe1,uVar10);
  printk(0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
  printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar4,uVar5,uVar3,uVar2,uVar6);
  printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar9,uVar10,uVar8,uVar7,uVar1);
  if (cRamffffff800a2df84b == '\x02') {
    uVar11 = 0x40;
    uVar14 = 0xffffff8009a33644/*<KERN_3>"de mode enable, generate sync\n"*/;
  }
  else {
    if (cRamffffff800a2df84b != '\x01') goto LAB_ffffff8008bc2b60;
    Ocm_Timer0_Delay1ms(100);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar11 = HDMI_ReadI2C_Byte(0x4f);
    printk(0xffffff8009a335b9/*<KERN_3>"TTL input sync_polarity = 0x%02x\n"*/,uVar11 & 0xff);
    if ((uVar11 >> 2 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar12 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar12 & 0xfffffffe);
      printk(0xffffff8009a335dd/*<KERN_3>"sync mode enable, set hsync pol\n"*/);
    }
    if (((uVar11 & 0xff) >> 3 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar11 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffd);
      printk(0xffffff8009a33600/*<KERN_3>"sync mode enable, set vsync pol\n"*/);
    }
    HDMI_WriteI2C_Byte(0xff,0x85);
    uVar11 = HDMI_ReadI2C_Byte(199);
    HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffb);
    uVar11 = 0x80;
    uVar14 = 0xffffff8009a33623/*<KERN_3>"sync mode enable, generate de\n"*/;
  }
  uVar12 = HDMI_ReadI2C_Byte(199);
  HDMI_WriteI2C_Byte(199,uVar12 | uVar11);
  printk(uVar14);
LAB_ffffff8008bc2b60:
  if (cRamffffff800a2df84c == '\x01') {
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 | 0xffffff80;
  }
  else {
    if (cRamffffff800a2df84c != '\0') {
      return;
    }
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 & 0x7f;
  }
  HDMI_WriteI2C_Byte(200,uVar11);
  return;
}


