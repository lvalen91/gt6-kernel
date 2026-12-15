/* Drv_VidChk_FrmRt_Get @ 0xffffff80087ac240  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_VidChk_FrmRt_Get(void)

{
  u8 bVar1;
  u8 bVar2;
  u8 bVar3;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar1 = ReadI2C_Byte(0x2d,0x43);
  bVar2 = ReadI2C_Byte(0x2d,0x44);
  bVar3 = ReadI2C_Byte(0x2d,0x45);
  return (int)(2.5e+07 / (float)((u32)bVar1 << 0x10 | (u32)bVar2 << 8 | (u32)bVar3) + 0.5);
}

/* Drv_VidChkSingle_Get @ 0xffffff80087ac2c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_VidChkSingle_Get(u8 param_1)

{
  u8 bVar1;
  u32 uVar2;
  uchar reg;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  switch(param_1) {
  case 0:
    bVar1 = ReadI2C_Byte(0x2d,0x60);
    uVar2 = (u32)bVar1;
    reg = 0x61;
    break;
  case 1:
    bVar1 = ReadI2C_Byte(0x2d,0x5c);
    uVar2 = (u32)bVar1;
    reg = 0x5d;
    break;
  case 2:
    bVar1 = ReadI2C_Byte(0x2d,0x58);
    uVar2 = (u32)bVar1;
    reg = 0x59;
    break;
  case 3:
    bVar1 = ReadI2C_Byte(0x2d,0x50);
    uVar2 = (u32)bVar1;
    reg = 0x51;
    break;
  case 4:
    bVar1 = ReadI2C_Byte(0x2d,0x54);
    uVar2 = (u32)bVar1;
    reg = 0x55;
    break;
  case 5:
    bVar1 = ReadI2C_Byte(0x2d,0x62);
    uVar2 = (u32)bVar1;
    reg = 0x63;
    break;
  case 6:
    bVar1 = ReadI2C_Byte(0x2d,0x5e);
    uVar2 = (u32)bVar1;
    reg = 0x5f;
    break;
  case 7:
    bVar1 = ReadI2C_Byte(0x2d,0x5a);
    uVar2 = (u32)bVar1;
    reg = 0x5b;
    break;
  case 8:
    bVar1 = ReadI2C_Byte(0x2d,0x52);
    uVar2 = (u32)bVar1;
    reg = 0x53;
    break;
  case 9:
    bVar1 = ReadI2C_Byte(0x2d,0x56);
    uVar2 = (u32)bVar1;
    reg = 0x57;
    break;
  case 10:
    bVar1 = ReadI2C_Byte(0x2d,0x4f);
    return bVar1 & 1;
  case 0xb:
    bVar1 = ReadI2C_Byte(0x2d,0x4f);
    return bVar1 & 2;
  default:
    return 0;
  }
  bVar1 = ReadI2C_Byte(0x2d,reg);
  return (u32)bVar1 | uVar2 << 8;
}

/* Drv_VidChkAll_Get @ 0xffffff80087ac4b0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_VidChkAll_Get(u16 *param_1)

{
  uchar uVar1;
  uchar uVar2;
  u8 bVar3;
  u8 bVar4;
  u8 bVar5;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x60);
  uVar2 = ReadI2C_Byte(0x2d,0x61);
  param_1[4] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x5c);
  uVar2 = ReadI2C_Byte(0x2d,0x5d);
  param_1[3] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x58);
  uVar2 = ReadI2C_Byte(0x2d,0x59);
  *param_1 = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x50);
  uVar2 = ReadI2C_Byte(0x2d,0x51);
  param_1[1] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x54);
  uVar2 = ReadI2C_Byte(0x2d,0x55);
  param_1[2] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x62);
  uVar2 = ReadI2C_Byte(0x2d,0x63);
  param_1[9] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x5e);
  uVar2 = ReadI2C_Byte(0x2d,0x5f);
  param_1[8] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x5a);
  uVar2 = ReadI2C_Byte(0x2d,0x5b);
  param_1[5] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x52);
  uVar2 = ReadI2C_Byte(0x2d,0x53);
  param_1[6] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x56);
  uVar2 = ReadI2C_Byte(0x2d,0x57);
  param_1[7] = CONCAT11(uVar1,uVar2);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar3 = ReadI2C_Byte(0x2d,0x4f);
  *(u8 *)((long)param_1 + 0x19) = bVar3 & 1;
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar3 = ReadI2C_Byte(0x2d,0x4f);
  *(u8 *)(param_1 + 0xd) = bVar3 & 2;
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar3 = ReadI2C_Byte(0x2d,0x43);
  bVar4 = ReadI2C_Byte(0x2d,0x44);
  bVar5 = ReadI2C_Byte(0x2d,0x45);
  *(char *)(param_1 + 0xc) =
       (char)(int)(2.5e+07 / (float)((u32)bVar3 << 0x10 | (u32)bVar4 << 8 | (u32)bVar5) + 0.5);
  return;
}

/* DRV_DesscPll_SdmCal @ 0xffffff80087aca58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int DRV_DesscPll_SdmCal(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x8,0x0);
  WriteI2C_Byte(0x2d,0x26,g_stPcrPara[0] | 0x80);
  WriteI2C_Byte(0x2d,0x2d,g_stPcrPara[8]);
  WriteI2C_Byte(0x2d,0x31,g_stPcrPara[9]);
  WriteI2C_Byte(0x2d,0x27,g_stPcrPara[6]);
  WriteI2C_Byte(0x2d,0x28,g_stPcrPara[5]);
  WriteI2C_Byte(0x2d,0x29,g_stPcrPara[4]);
  bVar1 = ReadI2C_Byte(0x2d,0x26);
  iVar2 = WriteI2C_Byte(0x2d,0x26,bVar1 & 0x7f);
  return iVar2;
}

/* Drv_MipiRx_DesscPll_Set @ 0xffffff80087acb30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_DesscPll_Set(void)

{
  u32 uVar1;
  char cVar2;
  int iVar3;
  int iVar4;
  uchar val;
  
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x26,0x20);
  WriteI2C_Byte(0x2d,0x27,0x40);
  printk(KERN_ERR "Mipi Rx PixClk: %ld\n",(unsigned long)(u32)GV32(g_stRxVidTiming, 20));
  if ((u32)GV32(g_stRxVidTiming, 20) >> 7 < 0x55f) {
    if ((u32)GV32(g_stRxVidTiming, 20) >> 6 < 0x55f) {
      val = 0x6;
      if ((u32)GV32(g_stRxVidTiming, 20) >> 5 < 0x55f) {
        val = 0x7;
      }
      iVar4 = 8;
      if ((u32)GV32(g_stRxVidTiming, 20) >> 5 < 0x55f) {
        iVar4 = 0x10;
      }
    }
    else {
      iVar4 = 4;
      val = 0x5;
    }
  }
  else {
    iVar4 = 2;
    val = 0x4;
  }
  iVar3 = WriteI2C_Byte(0x2d,0x2f,val);
  uVar1 = GV32(g_stRxVidTiming, 20) * iVar4;
  cVar2 = (char)((uVar1 >> 3) / 0xc35);
  g_stPcrPara[8] = cVar2 + 1;
  g_stPcrPara[9] = cVar2 - 1;
  GV32(g_stPcrPara, 4) = (uVar1 / 0x19 + (uVar1 / 25000) * -1000) * 0x4000;
  GV32(g_stPcrPara, 0) = (uVar1 >> 3) / 0xc35;
  DRV_DesscPll_SdmCal(iVar3);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x3,0xfe);
  msleep(1);
  iVar4 = WriteI2C_Byte(0x2d,0x3,0xff);
  return iVar4;
}

/* Drv_MipiRx_PcrCali @ 0xffffff80087acca0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiRx_PcrCali(void)

{
  bool bVar1;
  u8 bVar2;
  uchar val;
  int iVar3;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0xa,0x2);
  WriteI2C_Byte(0x2d,0x1e,0x51);
  WriteI2C_Byte(0x2d,0x23,0x80);
  WriteI2C_Byte(0x2d,0x24,0x70);
  WriteI2C_Byte(0x2d,0x25,0x80);
  WriteI2C_Byte(0x2d,0x2a,0x10);
  WriteI2C_Byte(0x2d,0x21,0x4f);
  WriteI2C_Byte(0x2d,0x22,0xf0);
  WriteI2C_Byte(0x2d,0x38,0x4);
  WriteI2C_Byte(0x2d,0x39,0x8);
  WriteI2C_Byte(0x2d,0x3a,0x10);
  WriteI2C_Byte(0x2d,0x3b,0x20);
  WriteI2C_Byte(0x2d,0x3f,0x4);
  WriteI2C_Byte(0x2d,0x40,0x8);
  WriteI2C_Byte(0x2d,0x41,0x10);
  WriteI2C_Byte(0x2d,0x42,0x20);
  WriteI2C_Byte(0x2d,0x2b,0xa0);
  val = 0x60;
  if (0x55e < (u32)GV32(g_stRxVidTiming, 20) >> 5) {
    val = 0x40;
  }
  WriteI2C_Byte(0x2d,0xc,val);
  WriteI2C_Byte(0x2d,0x1b,0x0);
  WriteI2C_Byte(0x2d,0x1c,val);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x9,0xdb);
  WriteI2C_Byte(0x2d,0x9,0xdf);
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x8,0x80);
  WriteI2C_Byte(0x2d,0x8,0x0);
  msleep(10);
  iVar3 = 0;
  do {
    msleep(100);
    bVar2 = ReadI2C_Byte(0x2d,0x94);
    printk(KERN_ERR "PCR unstable M = 0x%02x\n",(unsigned long)(bVar2 & 0x7f));
    if (iVar3 == 0x13) break;
    iVar3 = iVar3 + 1;
    bVar2 = ReadI2C_Byte(0x2d,0x87);
  } while ((~bVar2 & 0x18) != 0);
  bVar2 = ReadI2C_Byte(0x2d,0x87);
  bVar1 = (~bVar2 & 0x18) != 0;
  if (bVar1) {
    printk(KERN_ERR "LT9211 pcr unstable\n");
  }
  return !bVar1;
}

/* Drv_MipiRx_VidFmtUpdate @ 0xffffff80087acf40  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiRx_VidFmtUpdate(void)

{
  u8 bVar1;
  u8 bVar2;
  
  bVar1 = g_stMipiRxVidTiming_Get[6];
  WriteI2C_Byte(0x2d,0xff,0xd0);
  bVar2 = ReadI2C_Byte(0x2d,0x84);
  g_stMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  return bVar1 != (bVar2 & 0xf);
}

/* Drv_MipiRx_HsSettleSet @ 0xffffff80087acfa0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_HsSettleSet(void)

{
  int iVar1;
  uchar val;
  
  if (g_stMipiRxVidTiming_Get[9] - 0x11 < 0x3f) {
    printk(KERN_ERR "Set Mipi Rx Settle: 0x%02x\n",(unsigned long)(g_stMipiRxVidTiming_Get[9] - 5));
    WriteI2C_Byte(0x2d,0xff,0xd0);
    val = g_stMipiRxVidTiming_Get[9] - 10;
  }
  else {
    printk(KERN_ERR "Set Mipi Rx Settle: 0x0e\n");
    WriteI2C_Byte(0x2d,0xff,0xd0);
    val = 0x8;
  }
  iVar1 = WriteI2C_Byte(0x2d,0x2,val);
  return iVar1;
}

/* Drv_MipiRx_SotGet @ 0xffffff80087ad028  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_SotGet(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  g_stMipiRxVidTiming_Get[9] = ReadI2C_Byte(0x2d,0x88);
  g_stMipiRxVidTiming_Get[0xd] = ReadI2C_Byte(0x2d,0x89);
  g_stMipiRxVidTiming_Get[10] = ReadI2C_Byte(0x2d,0x8a);
  g_stMipiRxVidTiming_Get[0xe] = ReadI2C_Byte(0x2d,0x8b);
  g_stMipiRxVidTiming_Get[0xb] = ReadI2C_Byte(0x2d,0x8c);
  g_stMipiRxVidTiming_Get[0xf] = ReadI2C_Byte(0x2d,0x8d);
  g_stMipiRxVidTiming_Get[0xc] = ReadI2C_Byte(0x2d,0x8e);
  g_stMipiRxVidTiming_Get[0x10] = ReadI2C_Byte(0x2d,0x8f);
  printk(KERN_ERR "Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n",(unsigned long)g_stMipiRxVidTiming_Get[9],
         (unsigned long)g_stMipiRxVidTiming_Get[10],(unsigned long)g_stMipiRxVidTiming_Get[0xb],
         (unsigned long)g_stMipiRxVidTiming_Get[0xc]);
  iVar1 = printk(KERN_ERR "Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n",(unsigned long)g_stMipiRxVidTiming_Get[0xd],
                 (unsigned long)g_stMipiRxVidTiming_Get[0xe],(unsigned long)g_stMipiRxVidTiming_Get[0xf],
                 (unsigned long)g_stMipiRxVidTiming_Get[0x10]);
  return iVar1;
}

/* Drv_MipiRx_HactGet @ 0xffffff80087ad118  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRx_HactGet(void)

{
  u8 bVar1;
  u8 bVar2;
  uchar uVar3;
  u16 uVar4;
  double dVar5;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  bVar1 = ReadI2C_Byte(0x2d,0x85);
  bVar2 = ReadI2C_Byte(0x2d,0x86);
  g_stMipiRxVidTiming_Get[5] = bVar1;
  g_stMipiRxVidTiming_Get[4] = bVar2;
  bVar1 = ReadI2C_Byte(0x2d,0x84);
  g_stMipiRxVidTiming_Get[6] = bVar1 & 0xf;
  g_stMipiRxVidTiming_Get[7] = ReadI2C_Byte(0x2d,0x9c);
  uVar3 = ReadI2C_Byte(0x2d,0x82);
  g_stMipiRxVidTiming_Get[0] = ReadI2C_Byte(0x2d,0x83);
  uVar4 = CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]);
  g_stMipiRxVidTiming_Get[1] = uVar3;
  switch(g_stMipiRxVidTiming_Get[6]) {
  case 1:
  case 0xe:
    dVar5 = 2.5;
    break;
  default:
    GV16(g_stMipiRxVidTiming_Get, 2) = CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]) / 3;
    return;
  case 3:
  case 7:
    g_stMipiRxVidTiming_Get[2] = (char)(uVar4 >> 1);
    g_stMipiRxVidTiming_Get[3] = (char)((uVar4 >> 1) >> 8);
    return;
  case 4:
    dVar5 = 3.75;
    break;
  case 5:
    dVar5 = 4.5;
    break;
  case 8:
  case 9:
    dVar5 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff80087ad248;
  case 0xc:
    dVar5 = 1.25;
    break;
  case 0xd:
    dVar5 = 1.5;
  }
  uVar4 = (u16)(int)((double)CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]) / dVar5);
LAB_ffffff80087ad248:
  g_stMipiRxVidTiming_Get[2] = (char)uVar4;
  g_stMipiRxVidTiming_Get[3] = (char)(uVar4 >> 8);
  return;
}

/* Drv_MipiRx_VidTiming_Get @ 0xffffff80087ad260  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_MipiRx_VidTiming_Get(void)

{
  u64 uVar1;
  
  Drv_MipiRx_SotGet();
  Drv_MipiRx_HsSettleSet();
  Drv_MipiRx_HactGet();
  if (((u16)GV16(g_stMipiRxVidTiming_Get, 2) < 400) || ((u16)GV16(g_stMipiRxVidTiming_Get, 4) < 400)
     ) {
    printk(KERN_ERR "RX No Video Get\n");
    uVar1 = 0;
  }
  else {
    printk(KERN_ERR "hact = %d\n");
    printk(KERN_ERR "vact = %d\n",(unsigned long)(u16)GV16(g_stMipiRxVidTiming_Get, 4));
    printk(KERN_ERR "fmt = 0x%02x\n",(unsigned long)g_stMipiRxVidTiming_Get[6]);
    printk(KERN_ERR "pa_lpn = 0x%02x\n",(unsigned long)g_stMipiRxVidTiming_Get[7]);
    uVar1 = 1;
  }
  return uVar1;
}

/* Drv_MipiRx_VidTiming_Set @ 0xffffff80087ad2f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_VidTiming_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0xd,g_stRxVidTiming[0x13]);
  WriteI2C_Byte(0x2d,0xe,g_stRxVidTiming[0x12]);
  WriteI2C_Byte(0x2d,0xf,g_stRxVidTiming[0x11]);
  WriteI2C_Byte(0x2d,0x10,g_stRxVidTiming[0x10]);
  WriteI2C_Byte(0x2d,0x15,g_stRxVidTiming[0xc]);
  WriteI2C_Byte(0x2d,0x17,g_stRxVidTiming[0xb]);
  WriteI2C_Byte(0x2d,0x18,g_stRxVidTiming[10]);
  WriteI2C_Byte(0x2d,0x11,g_stRxVidTiming[9]);
  WriteI2C_Byte(0x2d,0x12,g_stRxVidTiming[8]);
  WriteI2C_Byte(0x2d,0x13,g_stRxVidTiming[7]);
  WriteI2C_Byte(0x2d,0x14,g_stRxVidTiming[6]);
  WriteI2C_Byte(0x2d,0x4c,g_stRxVidTiming[3]);
  WriteI2C_Byte(0x2d,0x16,g_stRxVidTiming[2]);
  WriteI2C_Byte(0x2d,0x19,g_stRxVidTiming[1]);
  iVar1 = WriteI2C_Byte(0x2d,0x1a,g_stRxVidTiming[0]);
  return iVar1;
}

/* Drv_MipiRx_VidTiming_Sel @ 0xffffff80087ad420  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_MipiRx_VidTiming_Sel(void)

{
  u8 bVar1;
  u8 bVar2;
  u8 bVar3;
  u64 uVar4;
  
  if ((GV16(g_stMipiRxVidTiming_Get, 2) == GV16(resolution, 0x6)) &&
     (GV16(g_stMipiRxVidTiming_Get, 4) == GV16(resolution, 0x10))) {
    WriteI2C_Byte(0x2d,0xff,0x86);
    bVar1 = ReadI2C_Byte(0x2d,0x43);
    bVar2 = ReadI2C_Byte(0x2d,0x44);
    bVar3 = ReadI2C_Byte(0x2d,0x45);
    g_stMipiRxVidTiming_Get[8] =
         (u8)(int)(2.5e+07 / (float)((u32)bVar1 << 0x10 | (u32)bVar2 << 8 | (u32)bVar3) + 0.5);
    printk(KERN_ERR "FrameRate = %bd\n");
    uVar4 = 0;
    if (((int)(GV8(resolution, 0x14) - 3) < (int)(u32)g_stMipiRxVidTiming_Get[8]) &&
       ((u32)g_stMipiRxVidTiming_Get[8] < GV8(resolution, 0x14) + 3)) {
      g_stRxVidTiming[10] = (u8)GV(resolution, 0xa);
      g_stRxVidTiming[0xb] = GV(resolution, 0xa)._1_1_;
      g_stRxVidTiming[0xc] = GV8(resolution, 0xc);
      g_stRxVidTiming[0xd] = GV8(resolution, 0xd);
      g_stRxVidTiming[0x12] = (u8)GV(resolution, 0x12);
      g_stRxVidTiming[0x13] = GV(resolution, 0x12)._1_1_;
      g_stRxVidTiming[8] = (u8)GV(resolution, 0x8);
      g_stRxVidTiming[9] = GV(resolution, 0x8)._1_1_;
      g_stRxVidTiming[0] = resolution;
      g_stRxVidTiming[1] = resolution_1;
      g_stRxVidTiming[2] = GV8(resolution, 0x2);
      g_stRxVidTiming[3] = GV8(resolution, 0x3);
      g_stRxVidTiming[4] = (u8)GV(resolution, 0x4);
      g_stRxVidTiming[5] = GV(resolution, 0x4)._1_1_;
      g_stRxVidTiming[6] = (u8)GV16(resolution, 0x6);
      g_stRxVidTiming[7] = GV16(resolution, 0x6)._1_1_;
      g_stRxVidTiming[0xe] = (u8)GV(resolution, 0xe);
      g_stRxVidTiming[0xf] = GV(resolution, 0xe)._1_1_;
      g_stRxVidTiming[0x10] = (u8)GV16(resolution, 0x10);
      g_stRxVidTiming[0x11] = GV16(resolution, 0x10)._1_1_;
      GV32(g_stRxVidTiming, 20) =
           ((u32)GV(resolution, 0x12) * (u32)GV8(resolution, 0x14) * (u32)GV(resolution, 0x8)) /
           1000;
      Drv_MipiRx_VidTiming_Set(0);
      printk(KERN_ERR "Video Timing Set %dx%d_%bd\n",(unsigned long)(u16)GV16(g_stRxVidTiming, 6),
             (unsigned long)(u16)GV16(g_stRxVidTiming, 16),(unsigned long)g_stMipiRxVidTiming_Get[8]);
      uVar4 = 1;
    }
  }
  else {
    uVar4 = 0;
  }
  return uVar4;
}

/* Drv_MipiRx_VidFmt_Get @ 0xffffff80087ad580  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_MipiRx_VidFmt_Get(u8 param_1)

{
  u64 uVar1;
  
  uVar1 = 1;
  switch(param_1) {
  case 1:
  case 0xe:
    uVar1 = 7;
    break;
  case 2:
    uVar1 = 8;
    break;
  case 3:
    uVar1 = 6;
    break;
  case 4:
    uVar1 = 2;
    break;
  case 5:
    uVar1 = 3;
    break;
  case 6:
    uVar1 = 9;
    break;
  case 8:
    uVar1 = 0;
  }
  printk(KERN_ERR "MipiRx Input Format: %s\n",*(u64 *)(&g_szStrRxFormat + (unsigned long)param_1 * 8));
  return uVar1;
}

/* Drv_MipiRx_InputSel @ 0xffffff80087ad618  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_InputSel(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x4,0x0);
  WriteI2C_Byte(0x2d,0x21,0x46);
  iVar1 = printk(KERN_ERR "Mipi DSI Input\n");
  return iVar1;
}

/* Drv_MipiRx_LaneSet @ 0xffffff80087ad670  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_LaneSet(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x3f,0x8);
  WriteI2C_Byte(0x2d,0x40,0x4);
  WriteI2C_Byte(0x2d,0x41,0x3);
  WriteI2C_Byte(0x2d,0x42,0x2);
  WriteI2C_Byte(0x2d,0x43,0x1);
  WriteI2C_Byte(0x2d,0x45,0x4);
  WriteI2C_Byte(0x2d,0x46,0x3);
  WriteI2C_Byte(0x2d,0x47,0x2);
  WriteI2C_Byte(0x2d,0x48,0x1);
  WriteI2C_Byte(0x2d,0x44,0x0);
  iVar1 = WriteI2C_Byte(0x2d,0x49,0x40);
  return iVar1;
}

/* Drv_MipiRxClk_Sel @ 0xffffff80087ad750  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRxClk_Sel(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0xe9,0x88);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x80,0x51);
  WriteI2C_Byte(0x2d,0x81,0x10);
  WriteI2C_Byte(0x2d,0xff,0x86);
  iVar1 = WriteI2C_Byte(0x2d,0x32,0x3);
  return iVar1;
}

/* Drv_MipiRx_PhyPowerOn @ 0xffffff80087ad7e0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiRx_PhyPowerOn(void)

{
  uchar val;
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  val = ReadI2C_Byte(0x2d,0x0);
  WriteI2C_Byte(0x2d,0x0,val);
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x1,0x11);
  WriteI2C_Byte(0x2d,0x1,0x91);
  WriteI2C_Byte(0x2d,0x2,0x0);
  WriteI2C_Byte(0x2d,0x3,0xcc);
  WriteI2C_Byte(0x2d,0x9,0x21);
  WriteI2C_Byte(0x2d,0x13,0xc);
  printk(KERN_ERR "MIPI Input PortA\n");
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x1,0x0);
  WriteI2C_Byte(0x2d,0x2,0xe);
  WriteI2C_Byte(0x2d,0x5,0x0);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x9,0xde);
  iVar1 = WriteI2C_Byte(0x2d,0x9,0xdf);
  return iVar1;
}

/* Drv_System_VidChkClk_SrcSel @ 0xffffff80087ad928  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_System_VidChkClk_SrcSel(u8 param_1)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  bVar1 = ReadI2C_Byte(0x2d,0x80);
  iVar2 = WriteI2C_Byte(0x2d,0x80,bVar1 & 0xfc);
  switch(param_1) {
  case 0:
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    break;
  case 1:
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    bVar1 = bVar1 | 1;
    break;
  case 2:
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    bVar1 = bVar1 | 2;
    break;
  case 3:
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    bVar1 = bVar1 | 3;
    break;
  default:
    goto LAB_ffffff80087ad9ec;
  }
  iVar2 = WriteI2C_Byte(0x2d,0x80,bVar1);
LAB_ffffff80087ad9ec:
  return iVar2;
}

/* Drv_System_VidChk_SrcSel @ 0xffffff80087ada00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_System_VidChk_SrcSel(uchar param_1)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar1 = ReadI2C_Byte(0x2d,0x80);
  iVar2 = WriteI2C_Byte(0x2d,0x3f,bVar1 & 0xf8);
  switch(param_1) {
  case 0x4:
    WriteI2C_Byte(0x2d,0x3f,0x4);
  case 0x5:
    param_1 = 0x5;
  case 0x0:
  case 0x1:
  case 0x2:
  case 0x3:
  case 0x6:
    iVar2 = WriteI2C_Byte(0x2d,0x3f,param_1);
    return iVar2;
  default:
    return iVar2;
  }
}

/* Drv_SystemActRx_Sel @ 0xffffff80087adaa0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_SystemActRx_Sel(u8 param_1)

{
  u8 bVar1;
  uchar val;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,bVar1 & 0xf8);
  switch(param_1) {
  case 0:
    val = ReadI2C_Byte(0x2d,0x30);
    WriteI2C_Byte(0x2d,0x30,val);
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 & 0xcf;
    break;
  case 1:
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    WriteI2C_Byte(0x2d,0x30,bVar1 | 1);
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 | 0x10;
    break;
  case 2:
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 | 2;
    break;
  case 3:
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 | 3;
    break;
  default:
    bVar1 = ReadI2C_Byte(0x2d,0x30);
  }
  iVar2 = WriteI2C_Byte(0x2d,0x30,bVar1);
  return iVar2;
}

/* Drv_SystemTxSram_Sel @ 0xffffff80087adbc8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_SystemTxSram_Sel(char param_1)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  iVar2 = WriteI2C_Byte(0x2d,0x30,bVar1 & 0x3f);
  if (param_1 == 0x1) {
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 & 0xbf;
  }
  else {
    if (param_1 != 0x0) {
      return iVar2;
    }
    bVar1 = ReadI2C_Byte(0x2d,0x30);
    bVar1 = bVar1 | 0x40;
  }
  iVar2 = WriteI2C_Byte(0x2d,0x30,bVar1);
  return iVar2;
}

/* Drv_System_FmClkGet @ 0xffffff80087adc58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_System_FmClkGet(u8 param_1)

{
  u8 bVar1;
  u8 bVar2;
  u8 bVar3;
  u8 bVar4;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  WriteI2C_Byte(0x2d,0x90,param_1);
  msleep(5);
  WriteI2C_Byte(0x2d,0x90,param_1 | 0x80);
  bVar1 = ReadI2C_Byte(0x2d,0x98);
  bVar2 = ReadI2C_Byte(0x2d,0x99);
  bVar3 = ReadI2C_Byte(0x2d,0x9a);
  bVar4 = ReadI2C_Byte(0x2d,0x90);
  WriteI2C_Byte(0x2d,0x90,bVar4 & 0x7f);
  return (bVar1 & 0xf) << 0x10 | (u32)bVar2 << 8 | (u32)bVar3;
}

/* Mod_MipiRxDig_Set @ 0xffffff80087add10  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRxDig_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x4,0x0);
  WriteI2C_Byte(0x2d,0x21,0x46);
  iVar1 = printk(KERN_ERR "Mipi DSI Input\n");
  Drv_MipiRx_LaneSet(iVar1);
  return;
}

/* Mod_MipiRx_VidChk_Stable @ 0xffffff80087add70  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u8 Mod_MipiRx_VidChk_Stable(void)

{
  u8 bVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar1 = ReadI2C_Byte(0x2d,0x40);
  return bVar1 & 1;
}

/* Mod_MipiRx_Init @ 0xffffff80087addb0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Mod_MipiRx_Init(void)

{
  u8 bVar1;
  char cVar2;
  int iVar3;
  u32 uVar4;
  
  Drv_MipiRx_PhyPowerOn();
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0xe9,0x88);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x80,0x51);
  WriteI2C_Byte(0x2d,0x81,0x10);
  WriteI2C_Byte(0x2d,0xff,0x86);
  WriteI2C_Byte(0x2d,0x32,0x3);
  WriteI2C_Byte(0x2d,0xff,0x81);
  bVar1 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x80,bVar1 & 0xfc);
  bVar1 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x80,bVar1 | 3);
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar1 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x3f,bVar1 & 0xf8);
  WriteI2C_Byte(0x2d,0x3f,0x5);
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,bVar1 & 0xf8);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,bVar1 | 1);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,bVar1 | 0x10);
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0x4,0x0);
  WriteI2C_Byte(0x2d,0x21,0x46);
  iVar3 = printk(KERN_ERR "Mipi DSI Input\n");
  Drv_MipiRx_LaneSet(iVar3);
  msleep(100);
  cVar2 = Drv_MipiRx_VidTiming_Get();
  if (cVar2 == 0x1) {
    bVar1 = 1;
    switch(g_stMipiRxVidTiming_Get[6]) {
    case 1:
    case 0xe:
      bVar1 = 7;
      break;
    case 2:
      bVar1 = 8;
      break;
    case 3:
      bVar1 = 6;
      break;
    case 4:
      bVar1 = 2;
      break;
    case 5:
      bVar1 = 3;
      break;
    case 6:
      bVar1 = 9;
      break;
    case 8:
      bVar1 = 0;
    }
    iVar3 = printk(KERN_ERR "MipiRx Input Format: %s\n",
                   *(u64 *)(&g_szStrRxFormat + (unsigned long)g_stMipiRxVidTiming_Get[6] * 8));
    g_stChipRx[3] = bVar1;
    cVar2 = Drv_MipiRx_VidTiming_Sel(iVar3);
    if (cVar2 != 0x1) {
      printk(KERN_ERR "No Video Timing Matched\n");
    }
  }
  msleep(100);
  Drv_MipiRx_DesscPll_Set();
  cVar2 = Drv_MipiRx_PcrCali();
  if (cVar2 == 0x1) {
    printk(KERN_ERR "LT9211 pcr stable\n");
    WriteI2C_Byte(0x2d,0xff,0x81);
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x80,bVar1 & 0xfc);
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x80,bVar1 | 1);
    WriteI2C_Byte(0x2d,0xff,0x86);
    bVar1 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x3f,bVar1 & 0xf8);
    WriteI2C_Byte(0x2d,0x3f,0x1);
  }
  else {
    printk(KERN_ERR "LT9211 pcr stable error\n");
  }
  msleep(100);
  WriteI2C_Byte(0x2d,0xff,0x86);
  bVar1 = ReadI2C_Byte(0x2d,0x40);
  uVar4 = (u32)bVar1;
  if ((bVar1 & 1) != 0) {
    uVar4 = printk(KERN_ERR "Video Check Stable\n");
  }
  return uVar4;
}

/* Drv_LvdsTxSw_Rst @ 0xffffff80087ae138  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxSw_Rst(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x8,0x6f);
  msleep(2);
  WriteI2C_Byte(0x2d,0x8,0x7f);
  iVar1 = printk(KERN_ERR "LVDS Tx Video Out\n");
  return iVar1;
}

/* Drv_LVDSTxPhy_PowerOff @ 0xffffff80087ae198  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LVDSTxPhy_PowerOff(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x36,0x0);
  iVar1 = WriteI2C_Byte(0x2d,0x37,0x0);
  return iVar1;
}

/* Drv_LvdsTxPhy_Poweron @ 0xffffff80087ae1e8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxPhy_Poweron(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x36,0x3);
  WriteI2C_Byte(0x2d,0x37,0x44);
  printk(KERN_ERR "LVDS Output PortA&B\n");
  WriteI2C_Byte(0x2d,0x38,0x14);
  WriteI2C_Byte(0x2d,0x39,0x31);
  WriteI2C_Byte(0x2d,0x3a,200);
  WriteI2C_Byte(0x2d,0x3b,0x0);
  WriteI2C_Byte(0x2d,0x3c,0xf);
  WriteI2C_Byte(0x2d,0x46,0x40);
  WriteI2C_Byte(0x2d,0x47,0x40);
  WriteI2C_Byte(0x2d,0x48,0x40);
  WriteI2C_Byte(0x2d,0x49,0x40);
  WriteI2C_Byte(0x2d,0x4a,0x40);
  WriteI2C_Byte(0x2d,0x4b,0x40);
  WriteI2C_Byte(0x2d,0x4c,0x40);
  WriteI2C_Byte(0x2d,0x4d,0x40);
  WriteI2C_Byte(0x2d,0x4e,0x40);
  WriteI2C_Byte(0x2d,0x4f,0x40);
  WriteI2C_Byte(0x2d,0x50,0x40);
  WriteI2C_Byte(0x2d,0x51,0x40);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x3,0xbf);
  iVar1 = WriteI2C_Byte(0x2d,0x3,0xff);
  return iVar1;
}

/* Drv_LvdsTxPll_RefPixClk_Set @ 0xffffff80087ae380  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxPll_RefPixClk_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x82);
  iVar1 = WriteI2C_Byte(0x2d,0x30,0x0);
  return iVar1;
}

/* Drv_LvdsTxPll_Config @ 0xffffff80087ae3c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxPll_Config(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u8 bVar4;
  int iVar5;
  uchar uVar6;
  u32 uVar7;
  u32 uVar8;
  float fVar9;
  
  uVar3 = GV32(g_stRxVidTiming, 20) * 7;
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar4 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,bVar4 | 1);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if ((u32)GV32(g_stRxVidTiming, 20) >> 6 < 0x271) {
    uVar7 = 1;
    uVar6 = 0x28;
  }
  else if ((u32)GV32(g_stRxVidTiming, 20) >> 7 < 0x271) {
    uVar7 = 2;
    uVar6 = 0x29;
  }
  else if ((u32)GV32(g_stRxVidTiming, 20) < 160000) {
    uVar7 = 4;
    uVar6 = 0x2a;
  }
  else {
    uVar6 = 0x2b;
    if (319999 < (u32)GV32(g_stRxVidTiming, 20)) {
      uVar6 = 0x2f;
    }
    uVar7 = 8;
    if (319999 < (u32)GV32(g_stRxVidTiming, 20)) {
      uVar7 = 0x10;
    }
  }
  WriteI2C_Byte(0x2d,0x31,uVar6);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if (uVar3 >> 0xb < 0x271) {
    if (uVar3 >> 10 < 0x271) {
      if (uVar3 >> 9 < 0x271) {
        uVar6 = 0x22;
        if (uVar3 >> 8 < 0x271) {
          uVar6 = 0x32;
        }
        uVar8 = 8;
        if (uVar3 >> 8 < 0x271) {
          uVar8 = 0x10;
        }
      }
      else {
        uVar8 = 4;
        uVar6 = 0x12;
      }
    }
    else {
      uVar6 = 0x2;
      uVar8 = 2;
    }
  }
  else {
    uVar8 = 1;
    uVar6 = 0x42;
  }
  WriteI2C_Byte(0x2d,0x32,uVar6);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if ((u32)GV32(g_stRxVidTiming, 20) < 0x249f1) {
    uVar1 = 0;
    if (GV32(g_stRxVidTiming, 20) * 7 != 0) {
      uVar1 = (uVar8 * (uVar3 >> 1)) / (u32)(GV32(g_stRxVidTiming, 20) * 7);
    }
    uVar2 = uVar1 & 0xff;
    fVar9 = (float)uVar2;
    if (uVar2 < 2) {
      uVar6 = 0x0;
    }
    else if (uVar2 == 2) {
      uVar6 = 0x1;
    }
    else {
      uVar6 = 0x2;
      if (1 < (uVar1 - 3 & 0xff)) {
        uVar6 = 0x3;
      }
    }
  }
  else {
    fVar9 = 3.5;
    uVar6 = 0x4;
  }
  WriteI2C_Byte(0x2d,0x33,uVar6);
  uVar1 = 0;
  if (uVar7 != 0) {
    uVar1 = (u32)GV32(g_stRxVidTiming, 20) / uVar7;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (uVar8 * (uVar3 >> 1)) / uVar1;
  }
  WriteI2C_Byte(0x2d,0x34,0x1);
  WriteI2C_Byte(0x2d,0x35,(uchar)uVar2);
  iVar5 = printk(KERN_ERR "ulPclk_Khz: %ld, ucPreDiv: %bd, ucSericlkDiv: %bd, ucPixClkDiv: %.1f, ucDivSet: %bd\n",(double)fVar9,(unsigned long)(u32)GV32(g_stRxVidTiming, 20),
                 (unsigned long)uVar7,(unsigned long)uVar8,(unsigned long)(uVar2 & 0xff));
  return iVar5;
}

/* Drv_LvdsTxPll_Cali @ 0xffffff80087ae638  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u8 Drv_LvdsTxPll_Cali(void)

{
  char *fmt;
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xc,0xfe);
  msleep(1);
  WriteI2C_Byte(0x2d,0xc,0xff);
  iVar2 = 0;
  do {
    WriteI2C_Byte(0x2d,0xff,0x87);
    WriteI2C_Byte(0x2d,0xf,0x0);
    WriteI2C_Byte(0x2d,0xf,0x1);
    msleep(0x14);
    if (iVar2 == 2) break;
    iVar2 = iVar2 + 1;
    bVar1 = ReadI2C_Byte(0x2d,0x39);
  } while ((bVar1 & 1) == 0);
  bVar1 = ReadI2C_Byte(0x2d,0x39);
  fmt = KERN_ERR "Tx Pll Unlocked\n";
  if ((bVar1 & 4) != 0) {
    fmt = KERN_ERR "Tx Pll Lock\n";
  }
  printk(fmt);
  return bVar1 >> 2 & 1;
}

/* Drv_LvdsTx_VidTiming_Set @ 0xffffff80087ae738  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTx_VidTiming_Set(void)

{
  int iVar1;
  u8 bVar2;
  u8 bVar3;
  int iVar4;
  
  msleep(100);
  WriteI2C_Byte(0x2d,0xff,0x85);
  iVar1 = (u32)(u16)GV16(g_stVidChk, 4) + (u32)(u16)GV16(g_stVidChk, 2);
  iVar4 = (u32)(u16)GV16(g_stVidChk, 6) + iVar1 + 4;
  bVar2 = g_stVidChk[0xe];
  bVar3 = g_stVidChk[0xc];
  WriteI2C_Byte(0x2d,0x5f,0x0);
  WriteI2C_Byte(0x2d,0x60,0x0);
  WriteI2C_Byte(0x2d,0x62,g_stVidChk[0x11]);
  WriteI2C_Byte(0x2d,0x61,g_stVidChk[0x10]);
  WriteI2C_Byte(0x2d,0x63,bVar2 + bVar3);
  WriteI2C_Byte(0x2d,0x65,(uchar)((u32)iVar4 >> 8));
  WriteI2C_Byte(0x2d,0x64,(uchar)iVar4);
  WriteI2C_Byte(0x2d,0x67,(uchar)((u32)iVar1 >> 8));
  iVar4 = WriteI2C_Byte(0x2d,0x66,(uchar)iVar1);
  return iVar4;
}

/* Drv_LvdsTxPort_Set @ 0xffffff80087ae840  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxPort_Set(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x6f);
  iVar2 = WriteI2C_Byte(0x2d,0x6f,bVar1 | 0x90);
  return iVar2;
}

/* Drv_LvdsTxVidFmt_Set @ 0xffffff80087ae890  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxVidFmt_Set(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x6e);
  WriteI2C_Byte(0x2d,0x6e,bVar1 & 0xf7);
  bVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,bVar1 & 0xbf);
  printk(KERN_ERR "Data Format: VESA\n");
  printk(KERN_ERR "ColorSpace: RGB\n");
  printk(KERN_ERR "ColorDepth: 8Bit\n");
  bVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,bVar1 | 4);
  iVar2 = WriteI2C_Byte(0x2d,0x68,0x0);
  return iVar2;
}

/* Drv_LvdsTxLaneNum_Set @ 0xffffff80087ae950  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxLaneNum_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x4a,0x1);
  WriteI2C_Byte(0x2d,0x4b,0x0);
  WriteI2C_Byte(0x2d,0x4c,0x10);
  WriteI2C_Byte(0x2d,0x4d,0x20);
  WriteI2C_Byte(0x2d,0x4e,0x50);
  WriteI2C_Byte(0x2d,0x4f,0x30);
  WriteI2C_Byte(0x2d,0x50,0x46);
  WriteI2C_Byte(0x2d,0x51,0x10);
  WriteI2C_Byte(0x2d,0x52,0x20);
  WriteI2C_Byte(0x2d,0x53,0x50);
  WriteI2C_Byte(0x2d,0x54,0x30);
  WriteI2C_Byte(0x2d,0x55,0x0);
  iVar1 = WriteI2C_Byte(0x2d,0x56,0x20);
  return iVar1;
}

/* Drv_LvdsTxPort_Swap @ 0xffffff80087aea50  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxPort_Swap(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x4a,0x1);
  bVar1 = ReadI2C_Byte(0x2d,0x50);
  iVar2 = WriteI2C_Byte(0x2d,0x50,bVar1 | 0x40);
  return iVar2;
}

/* Drv_LvdsTxPort_Copy @ 0xffffff80087aeab0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsTxPort_Copy(void)

{
  return;
}

/* Drv_LvdsTxCsc_Set @ 0xffffff80087aeab8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsTxCsc_Set(void)

{
  int iVar1;
  
  iVar1 = printk(KERN_ERR "Csc Set:    RGB\n");
  return iVar1;
}

/* Mod_LvdsTxPll_RefPixClk_Get @ 0xffffff80087aead8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsTxPll_RefPixClk_Get(void)

{
  u32 uVar1;
  
  uVar1 = Drv_System_FmClkGet(0x10);
  g_stRxVidTiming[0x14] = (u8)uVar1;
  g_stRxVidTiming[0x15] = SUB41(uVar1,1);
  g_stRxVidTiming[0x16] = SUB41(uVar1,2);
  g_stRxVidTiming[0x17] = SUB41(uVar1,3);
  return;
}

/* Mod_LvdsTxDig_Set @ 0xffffff80087aeb00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_LvdsTxDig_Set(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x6f);
  iVar2 = WriteI2C_Byte(0x2d,0x6f,bVar1 | 0x90);
  Drv_LvdsTxVidFmt_Set(iVar2);
  Drv_LvdsTxLaneNum_Set();
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x4a,0x1);
  bVar1 = ReadI2C_Byte(0x2d,0x50);
  WriteI2C_Byte(0x2d,0x50,bVar1 | 0x40);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x8,0x6f);
  msleep(2);
  WriteI2C_Byte(0x2d,0x8,0x7f);
  printk(KERN_ERR "LVDS Tx Video Out\n");
  iVar2 = printk(KERN_ERR "Csc Set:    RGB\n");
  return iVar2;
}

/* Mod_LvdsTx_Init @ 0xffffff80087aebf8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsTx_Init(void)

{
  u8 bVar1;
  int iVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,bVar1 & 0x3f);
  bVar1 = ReadI2C_Byte(0x2d,0x30);
  iVar2 = WriteI2C_Byte(0x2d,0x30,bVar1 | 0x40);
  Drv_LvdsTxPhy_Poweron(iVar2);
  GV32(g_stRxVidTiming, 20) = Drv_System_FmClkGet(0x10);
  WriteI2C_Byte(0x2d,0xff,0x82);
  iVar2 = WriteI2C_Byte(0x2d,0x30,0x0);
  Drv_LvdsTxPll_Config(iVar2);
  Drv_LvdsTxPll_Cali();
  Drv_VidChkAll_Get(g_stVidChk);
  Mod_LvdsTxDig_Set();
  return;
}
