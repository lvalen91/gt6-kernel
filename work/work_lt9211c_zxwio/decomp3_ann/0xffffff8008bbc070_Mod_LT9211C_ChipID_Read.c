/* Mod_LT9211C_ChipID_Read @ 0xffffff8008bbc070/*Mod_LT9211C_ChipID_Read*/ body ffffff8008bbc070-ffffff8008bbc107 */

bool Mod_LT9211C_ChipID_Read(void)

{
  byte bVar1;
  uint uVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar2 = HDMI_ReadI2C_Byte(0);
  uVar3 = HDMI_ReadI2C_Byte(1);
  bVar1 = HDMI_ReadI2C_Byte(2);
  printk((char *)0xffffff8009a3278d/*<KERN_3>"LT9211C Code Version: U2, LT9211C Chip ID: 0x%02x 0x%02x 0x%02x\n"*/,(ulong)(uVar2 & 0xff),(ulong)(uVar3 & 0xff),(ulong)bVar1);
  return ((uVar2 & 0xff) == 0x21 && (uVar3 & 0xff) == 3) && (bVar1 | 1) == 0xe1;
}


