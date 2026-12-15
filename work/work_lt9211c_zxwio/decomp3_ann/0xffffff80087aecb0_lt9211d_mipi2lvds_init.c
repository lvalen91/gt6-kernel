/* lt9211d_mipi2lvds_init @ 0xffffff80087aecb0/*lt9211d_mipi2lvds_init*/ body ffffff80087aecb0-ffffff80087aed4b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void lt9211d_mipi2lvds_init(void)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  int iVar4;
  
  if (_panel_chip_type == 0x17) {
    printk((char *)0xffffff80099a0203/*<KERN_3>"==============lt9211d_mipi2lvds_init============\n"*/);
    WriteI2C_Byte('-',0xff,0x81);
    bVar1 = ReadI2C_Byte('-','\0');
    bVar2 = ReadI2C_Byte('-','\x01');
    bVar3 = ReadI2C_Byte('-','\x02');
    iVar4 = printk((char *)0xffffff800999feee/*<KERN_3>"LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n"*/,(ulong)bVar1,(ulong)bVar2,(ulong)bVar3);
    Mod_MipiRx_Init(iVar4);
    Mod_LvdsTx_Init();
  }
  return;
}


