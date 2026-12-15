/* Mod_MipiRx_Init @ 0xffffff80087addb0 body ffffff80087addb0-ffffff80087ae133 */

uint Mod_MipiRx_Init(void)

{
  byte bVar1;
  char cVar2;
  int iVar3;
  uint uVar4;
  
  Drv_MipiRx_PhyPowerOn();
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-',0xe9,0x88);
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-',0x80,'Q');
  WriteI2C_Byte('-',0x81,'\x10');
  WriteI2C_Byte('-',0xff,0x86);
  WriteI2C_Byte('-','2','\x03');
  WriteI2C_Byte('-',0xff,0x81);
  bVar1 = ReadI2C_Byte('-',0x80);
  WriteI2C_Byte('-',0x80,bVar1 & 0xfc);
  bVar1 = ReadI2C_Byte('-',0x80);
  WriteI2C_Byte('-',0x80,bVar1 | 3);
  WriteI2C_Byte('-',0xff,0x86);
  bVar1 = ReadI2C_Byte('-',0x80);
  WriteI2C_Byte('-','?',bVar1 & 0xf8);
  WriteI2C_Byte('-','?','\x05');
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','0');
  WriteI2C_Byte('-','0',bVar1 & 0xf8);
  bVar1 = ReadI2C_Byte('-','0');
  WriteI2C_Byte('-','0',bVar1 | 1);
  bVar1 = ReadI2C_Byte('-','0');
  WriteI2C_Byte('-','0',bVar1 | 0x10);
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\x04','\0');
  WriteI2C_Byte('-','!','F');
  iVar3 = printk((char *)0xffffff80099a0088);
  Drv_MipiRx_LaneSet(iVar3);
  msleep(100);
  cVar2 = Drv_MipiRx_VidTiming_Get();
  if (cVar2 == '\x01') {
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
    iVar3 = printk((char *)0xffffff80099a006d,
                   *(undefined8 *)(&g_szStrRxFormat + (ulong)g_stMipiRxVidTiming_Get[6] * 8));
    g_stChipRx[3] = bVar1;
    cVar2 = Drv_MipiRx_VidTiming_Sel(iVar3);
    if (cVar2 != '\x01') {
      printk((char *)0xffffff80099a00ae);
    }
  }
  msleep(100);
  Drv_MipiRx_DesscPll_Set();
  cVar2 = Drv_MipiRx_PcrCali();
  if (cVar2 == '\x01') {
    printk((char *)0xffffff80099a00c9);
    WriteI2C_Byte('-',0xff,0x81);
    bVar1 = ReadI2C_Byte('-',0x80);
    WriteI2C_Byte('-',0x80,bVar1 & 0xfc);
    bVar1 = ReadI2C_Byte('-',0x80);
    WriteI2C_Byte('-',0x80,bVar1 | 1);
    WriteI2C_Byte('-',0xff,0x86);
    bVar1 = ReadI2C_Byte('-',0x80);
    WriteI2C_Byte('-','?',bVar1 & 0xf8);
    WriteI2C_Byte('-','?','\x01');
  }
  else {
    printk((char *)0xffffff80099a00de);
  }
  msleep(100);
  WriteI2C_Byte('-',0xff,0x86);
  bVar1 = ReadI2C_Byte('-','@');
  uVar4 = (uint)bVar1;
  if ((bVar1 & 1) != 0) {
    uVar4 = printk((char *)0xffffff80099a00f9);
  }
  return uVar4;
}


