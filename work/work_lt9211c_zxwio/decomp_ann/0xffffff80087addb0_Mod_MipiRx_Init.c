/* Mod_MipiRx_Init @ 0xffffff80087addb0/*Mod_MipiRx_Init*/ body ffffff80087addb0-ffffff80087ae133 */

void Mod_MipiRx_Init(void)

{
  char cVar1;
  uint uVar2;
  ulong uVar3;
  undefined1 uVar4;
  
  Drv_MipiRx_PhyPowerOn();
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0xe9,0x88);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0x80,0x51);
  WriteI2C_Byte(0x2d,0x81,0x10);
  WriteI2C_Byte(0x2d,0xff,0x86);
  WriteI2C_Byte(0x2d,0x32,3);
  WriteI2C_Byte(0x2d,0xff,0x81);
  uVar2 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x80,uVar2 & 0xfffffffc);
  uVar2 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x80,uVar2 | 3);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar2 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x3f,uVar2 & 0xfffffff8);
  WriteI2C_Byte(0x2d,0x3f,5);
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar2 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar2 & 0xfffffff8);
  uVar2 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar2 | 1);
  uVar2 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar2 | 0x10);
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,4,0);
  WriteI2C_Byte(0x2d,0x21,0x46);
  printk(0xffffff80099a0088/*<KERN_3>"Mipi DSI Input\n"*/);
  Drv_MipiRx_LaneSet();
  msleep(100);
  cVar1 = Drv_MipiRx_VidTiming_Get();
  if (cVar1 == '\x01') {
    uVar4 = 1;
    switch(bRamffffff800a2b0d72) {
    case 1:
    case 0xe:
      uVar4 = 7;
      break;
    case 2:
      uVar4 = 8;
      break;
    case 3:
      uVar4 = 6;
      break;
    case 4:
      uVar4 = 2;
      break;
    case 5:
      uVar4 = 3;
      break;
    case 6:
      uVar4 = 9;
      break;
    case 8:
      uVar4 = 0;
    }
    printk(0xffffff80099a006d/*<KERN_3>"MipiRx Input Format: %s\n"*/,*(undefined8 *)(&g_szStrRxFormat + (ulong)bRamffffff800a2b0d72 * 8));
    uRamffffff800a2b0d81 = uVar4;
    cVar1 = Drv_MipiRx_VidTiming_Sel();
    if (cVar1 != '\x01') {
      printk(0xffffff80099a00ae/*<KERN_3>"No Video Timing Matched\n"*/);
    }
  }
  msleep(100);
  Drv_MipiRx_DesscPll_Set();
  cVar1 = Drv_MipiRx_PcrCali();
  if (cVar1 == '\x01') {
    printk(0xffffff80099a00c9/*<KERN_3>"LT9211 pcr stable\n"*/);
    WriteI2C_Byte(0x2d,0xff,0x81);
    uVar2 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x80,uVar2 & 0xfffffffc);
    uVar2 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x80,uVar2 | 1);
    WriteI2C_Byte(0x2d,0xff,0x86);
    uVar2 = ReadI2C_Byte(0x2d,0x80);
    WriteI2C_Byte(0x2d,0x3f,uVar2 & 0xfffffff8);
    WriteI2C_Byte(0x2d,0x3f,1);
  }
  else {
    printk(0xffffff80099a00de/*<KERN_3>"LT9211 pcr stable error\n"*/);
  }
  msleep(100);
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar3 = ReadI2C_Byte(0x2d,0x40);
  if ((uVar3 & 1) != 0) {
    printk(0xffffff80099a00f9/*<KERN_3>"Video Check Stable\n"*/);
  }
  return;
}


