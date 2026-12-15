/* lt9211d_mipi2lvds_init @ 0xffffff80087aecb0/*lt9211d_mipi2lvds_init*/ body ffffff80087aecb0-ffffff80087aed4b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void lt9211d_mipi2lvds_init(void)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  
  if (_panel_chip_type == 0x17) {
    printk(0xffffff80099a0203/*<KERN_3>"==============lt9211d_mipi2lvds_init============\n"*/);
    WriteI2C_Byte(0x2d,0xff,0x81);
    uVar1 = ReadI2C_Byte(0x2d,0);
    uVar2 = ReadI2C_Byte(0x2d,1);
    uVar3 = ReadI2C_Byte(0x2d,2);
    printk(0xffffff800999feee/*<KERN_3>"LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n"*/,uVar1,uVar2,uVar3);
    Mod_MipiRx_Init();
    Mod_LvdsTx_Init();
  }
  return;
}


