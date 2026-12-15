/* Mod_MipiTxDig_Set_ForPtn @ 0xffffff8008bbbc60/*Mod_MipiTxDig_Set_ForPtn*/ body ffffff8008bbbc60-ffffff8008bbbd63 */

int Mod_MipiTxDig_Set_ForPtn(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  HDMI_WriteI2C_Byte(0xab,0x60);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  HDMI_WriteI2C_Byte(0x82,0);
  HDMI_WriteI2C_Byte(0x83,0xfc);
  HDMI_WriteI2C_Byte(0x87,9);
  uVar1 = HDMI_ReadI2C_Byte(0x82);
  uVar2 = HDMI_ReadI2C_Byte(0x83);
  printk((char *)0xffffff8009a32647/*<KERN_3>"readdly = 0x%02x%02x\n"*/,(ulong)(uVar1 & 0xff),(ulong)(uVar2 & 0xff));
  HDMI_WriteI2C_Byte(0x86,0x1e);
  HDMI_WriteI2C_Byte(0x88,1);
  uVar1 = HDMI_ReadI2C_Byte(0x89);
  HDMI_WriteI2C_Byte(0x89,uVar1 | 0x20);
  if (ucTxLaneNum != 4) {
    uVar1 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,ucTxLaneNum | uVar1);
  }
  iVar3 = printk((char *)0xffffff8009a3265f/*<KERN_3>"Mipi CSI Out\n"*/);
  return iVar3;
}


