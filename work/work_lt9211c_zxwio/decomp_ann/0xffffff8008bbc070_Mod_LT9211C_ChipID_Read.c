/* Mod_LT9211C_ChipID_Read @ 0xffffff8008bbc070/*Mod_LT9211C_ChipID_Read*/ body ffffff8008bbc070-ffffff8008bbc107 */

bool Mod_LT9211C_ChipID_Read(void)

{
  char cVar1;
  char cVar2;
  byte bVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  cVar1 = HDMI_ReadI2C_Byte(0);
  cVar2 = HDMI_ReadI2C_Byte(1);
  bVar3 = HDMI_ReadI2C_Byte(2);
  printk(0xffffff8009a3278d/*<KERN_3>"LT9211C Code Version: U2, LT9211C Chip ID: 0x%02x 0x%02x 0x%02x\n"*/,cVar1,cVar2,bVar3);
  return (cVar1 == '!' && cVar2 == '\x03') && (bVar3 | 1) == 0xe1;
}


