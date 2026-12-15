/* Mod_ChipID_Read @ 0xffffff80087ac1c8/*Mod_ChipID_Read*/ body ffffff80087ac1c8-ffffff80087ac23f */

void Mod_ChipID_Read(void)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  uVar1 = ReadI2C_Byte(0x2d,0);
  uVar2 = ReadI2C_Byte(0x2d,1);
  uVar3 = ReadI2C_Byte(0x2d,2);
  printk(0xffffff800999feee/*<KERN_3>"LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n"*/,uVar1,uVar2,uVar3);
  return;
}


