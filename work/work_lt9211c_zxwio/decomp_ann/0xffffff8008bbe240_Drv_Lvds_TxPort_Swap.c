/* Drv_Lvds_TxPort_Swap @ 0xffffff8008bbe240/*Drv_Lvds_TxPort_Swap*/ body ffffff8008bbe240-ffffff8008bbe287 */

void Drv_Lvds_TxPort_Swap(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4a,1);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  return;
}


