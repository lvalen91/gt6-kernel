/* Lt9211c_Drv_MipiRx_VideTiming_Get @ 0xffffff8008bbf6b8/*Lt9211c_Drv_MipiRx_VideTiming_Get*/ body ffffff8008bbf6b8-ffffff8008bbf943 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Lt9211c_Drv_MipiRx_VideTiming_Get(void)

{
  uint uVar1;
  short sVar2;
  ushort uVar3;
  int iVar4;
  uint uVar5;
  uint uVar6;
  undefined8 uVar7;
  double dVar8;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  bRamffffff800a2df805 = HDMI_ReadI2C_Byte(0x88);
  bRamffffff800a2df809 = HDMI_ReadI2C_Byte(0x89);
  bRamffffff800a2df806 = HDMI_ReadI2C_Byte(0x8a);
  bRamffffff800a2df80a = HDMI_ReadI2C_Byte(0x8b);
  bRamffffff800a2df807 = HDMI_ReadI2C_Byte(0x8c);
  bRamffffff800a2df80b = HDMI_ReadI2C_Byte(0x8d);
  bRamffffff800a2df808 = HDMI_ReadI2C_Byte(0x8e);
  bRamffffff800a2df80c = HDMI_ReadI2C_Byte(0x8f);
  printk((char *)0xffffff800999ff94/*<KERN_3>"Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,(ulong)bRamffffff800a2df805,(ulong)bRamffffff800a2df806,
         (ulong)bRamffffff800a2df807,(ulong)bRamffffff800a2df808);
  printk((char *)0xffffff800999ffc0/*<KERN_3>"Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,(ulong)bRamffffff800a2df809,(ulong)bRamffffff800a2df80a,
         (ulong)bRamffffff800a2df80b,(ulong)bRamffffff800a2df80c);
  if (bRamffffff800a2df805 - 0x11 < 0x3f) {
    printk((char *)0xffffff800999ff5a/*<KERN_3>"Set Mipi Rx Settle: 0x%02x\n"*/,(ulong)(bRamffffff800a2df805 - 5));
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar4 = bRamffffff800a2df805 - 5;
  }
  else {
    printk((char *)0xffffff8009a32d3e/*<KERN_3>"Set Mipi Rx Settle: 0x03\n"*/);
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar4 = 3;
  }
  HDMI_WriteI2C_Byte(2,iVar4);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  sVar2 = HDMI_ReadI2C_Byte(0x85);
  uVar3 = HDMI_ReadI2C_Byte(0x86);
  uRamffffff800a2df800 = uVar3 & 0xff | sVar2 << 8;
  bRamffffff800a2df802 = HDMI_ReadI2C_Byte(0x84);
  bRamffffff800a2df802 = bRamffffff800a2df802 & 0xf;
  bRamffffff800a2df803 = HDMI_ReadI2C_Byte(0x9c);
  iVar4 = HDMI_ReadI2C_Byte(0x82);
  uVar5 = HDMI_ReadI2C_Byte(0x83);
  uVar5 = uVar5 & 0xff;
  uVar1 = iVar4 << 8;
  uVar6 = uVar5 | uVar1;
  _g_stLt9211cMipiRxVidTiming_Get = (undefined2)uVar6;
  switch(bRamffffff800a2df802) {
  case 1:
  case 0xe:
    dVar8 = 2.5;
    break;
  default:
    uVar6 = (uVar5 | uVar1 & 0xffff) / 3;
    goto LAB_ffffff8008bbf8c4;
  case 3:
  case 7:
    uVar6 = uVar6 >> 1 & 0x7fff;
    goto LAB_ffffff8008bbf8c4;
  case 4:
    dVar8 = 3.75;
    break;
  case 5:
    dVar8 = 4.5;
    break;
  case 8:
    dVar8 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff8008bbf8c4;
  case 0xc:
    dVar8 = 1.25;
    break;
  case 0xd:
    dVar8 = 1.5;
  }
  uVar6 = (uint)((double)(uVar5 | uVar1 & 0xffff) / dVar8);
LAB_ffffff8008bbf8c4:
  uRamffffff800a2df7fe = (undefined2)uVar6;
  if (((uVar6 & 0xffff) < 400) || (uRamffffff800a2df800 < 400)) {
    printk((char *)0xffffff800999ffec/*<KERN_3>"RX No Video Get\n"*/);
    uVar7 = 0;
  }
  else {
    printk((char *)0xffffff800999ffff/*<KERN_3>"hact = %d\n"*/,(ulong)(uVar6 & 0xffff));
    printk((char *)0xffffff80099a000c/*<KERN_3>"vact = %d\n"*/,(ulong)uRamffffff800a2df800);
    printk((char *)0xffffff80099a0019/*<KERN_3>"fmt = 0x%02x\n"*/,(ulong)bRamffffff800a2df802);
    printk((char *)0xffffff80099a0029/*<KERN_3>"pa_lpn = 0x%02x\n"*/,(ulong)bRamffffff800a2df803);
    uVar7 = 1;
  }
  return uVar7;
}


