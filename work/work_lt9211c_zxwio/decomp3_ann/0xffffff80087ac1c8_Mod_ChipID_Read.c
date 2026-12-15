/* Mod_ChipID_Read @ 0xffffff80087ac1c8/*Mod_ChipID_Read*/ body ffffff80087ac1c8-ffffff80087ac23f */

int Mod_ChipID_Read(void)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  int iVar4;
  
  WriteI2C_Byte('-',0xff,0x81);
  bVar1 = ReadI2C_Byte('-','\0');
  bVar2 = ReadI2C_Byte('-','\x01');
  bVar3 = ReadI2C_Byte('-','\x02');
  iVar4 = printk((char *)0xffffff800999feee/*<KERN_3>"LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n"*/,(ulong)bVar1,(ulong)bVar2,(ulong)bVar3);
  return iVar4;
}


