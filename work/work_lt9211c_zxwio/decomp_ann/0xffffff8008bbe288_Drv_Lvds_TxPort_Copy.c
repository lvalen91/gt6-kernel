/* Drv_Lvds_TxPort_Copy @ 0xffffff8008bbe288/*Drv_Lvds_TxPort_Copy*/ body ffffff8008bbe288-ffffff8008bbe30b */

void Drv_Lvds_TxPort_Copy(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4a);
  HDMI_WriteI2C_Byte(0x4a,uVar1 & 0xffffffbf);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 & 0xffffffbf);
  printk(0xffffff8009a32b28/*<KERN_3>"Port A Copy\n"*/);
  return;
}


