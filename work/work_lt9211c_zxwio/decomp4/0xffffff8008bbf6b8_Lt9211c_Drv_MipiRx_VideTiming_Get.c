/* Lt9211c_Drv_MipiRx_VideTiming_Get @ 0xffffff8008bbf6b8 body ffffff8008bbf6b8-ffffff8008bbf943 */

undefined8 Lt9211c_Drv_MipiRx_VideTiming_Get(void)

{
  uint uVar1;
  byte bVar2;
  short sVar3;
  ushort uVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  undefined8 uVar8;
  double dVar9;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  g_stLt9211cMipiRxVidTiming_Get[9] = HDMI_ReadI2C_Byte(0x88);
  g_stLt9211cMipiRxVidTiming_Get[0xd] = HDMI_ReadI2C_Byte(0x89);
  g_stLt9211cMipiRxVidTiming_Get[10] = HDMI_ReadI2C_Byte(0x8a);
  g_stLt9211cMipiRxVidTiming_Get[0xe] = HDMI_ReadI2C_Byte(0x8b);
  g_stLt9211cMipiRxVidTiming_Get[0xb] = HDMI_ReadI2C_Byte(0x8c);
  g_stLt9211cMipiRxVidTiming_Get[0xf] = HDMI_ReadI2C_Byte(0x8d);
  g_stLt9211cMipiRxVidTiming_Get[0xc] = HDMI_ReadI2C_Byte(0x8e);
  g_stLt9211cMipiRxVidTiming_Get[0x10] = HDMI_ReadI2C_Byte(0x8f);
  printk((char *)0xffffff800999ff94,(ulong)g_stLt9211cMipiRxVidTiming_Get[9],
         (ulong)g_stLt9211cMipiRxVidTiming_Get[10],(ulong)g_stLt9211cMipiRxVidTiming_Get[0xb],
         (ulong)g_stLt9211cMipiRxVidTiming_Get[0xc]);
  printk((char *)0xffffff800999ffc0,(ulong)g_stLt9211cMipiRxVidTiming_Get[0xd],
         (ulong)g_stLt9211cMipiRxVidTiming_Get[0xe],(ulong)g_stLt9211cMipiRxVidTiming_Get[0xf],
         (ulong)g_stLt9211cMipiRxVidTiming_Get[0x10]);
  if (g_stLt9211cMipiRxVidTiming_Get[9] - 0x11 < 0x3f) {
    printk((char *)0xffffff800999ff5a,(ulong)(g_stLt9211cMipiRxVidTiming_Get[9] - 5));
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar5 = g_stLt9211cMipiRxVidTiming_Get[9] - 5;
  }
  else {
    printk((char *)0xffffff8009a32d3e);
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar5 = 3;
  }
  HDMI_WriteI2C_Byte(2,iVar5);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  sVar3 = HDMI_ReadI2C_Byte(0x85);
  uVar4 = HDMI_ReadI2C_Byte(0x86);
  g_stLt9211cMipiRxVidTiming_Get._4_2_ = uVar4 & 0xff | sVar3 << 8;
  bVar2 = HDMI_ReadI2C_Byte(0x84);
  g_stLt9211cMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  g_stLt9211cMipiRxVidTiming_Get[7] = HDMI_ReadI2C_Byte(0x9c);
  iVar5 = HDMI_ReadI2C_Byte(0x82);
  uVar6 = HDMI_ReadI2C_Byte(0x83);
  uVar6 = uVar6 & 0xff;
  uVar1 = iVar5 << 8;
  uVar7 = uVar6 | uVar1;
  g_stLt9211cMipiRxVidTiming_Get._0_2_ = SUB42(uVar7,0);
  switch(g_stLt9211cMipiRxVidTiming_Get[6]) {
  case 1:
  case 0xe:
    dVar9 = 2.5;
    break;
  default:
    uVar7 = (uVar6 | uVar1 & 0xffff) / 3;
    goto LAB_ffffff8008bbf8c4;
  case 3:
  case 7:
    uVar7 = uVar7 >> 1 & 0x7fff;
    goto LAB_ffffff8008bbf8c4;
  case 4:
    dVar9 = 3.75;
    break;
  case 5:
    dVar9 = 4.5;
    break;
  case 8:
    dVar9 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff8008bbf8c4;
  case 0xc:
    dVar9 = 1.25;
    break;
  case 0xd:
    dVar9 = 1.5;
  }
  uVar7 = (uint)((double)(uVar6 | uVar1 & 0xffff) / dVar9);
LAB_ffffff8008bbf8c4:
  g_stLt9211cMipiRxVidTiming_Get._2_2_ = SUB42(uVar7,0);
  if (((uVar7 & 0xffff) < 400) || ((ushort)g_stLt9211cMipiRxVidTiming_Get._4_2_ < 400)) {
    printk((char *)0xffffff800999ffec);
    uVar8 = 0;
  }
  else {
    printk((char *)0xffffff800999ffff,(ulong)(uVar7 & 0xffff));
    printk((char *)0xffffff80099a000c,(ulong)(ushort)g_stLt9211cMipiRxVidTiming_Get._4_2_);
    printk((char *)0xffffff80099a0019,(ulong)g_stLt9211cMipiRxVidTiming_Get[6]);
    printk((char *)0xffffff80099a0029,(ulong)g_stLt9211cMipiRxVidTiming_Get[7]);
    uVar8 = 1;
  }
  return uVar8;
}


