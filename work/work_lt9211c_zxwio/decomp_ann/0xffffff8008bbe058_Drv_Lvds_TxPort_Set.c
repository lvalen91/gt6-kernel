/* Drv_Lvds_TxPort_Set @ 0xffffff8008bbe058/*Drv_Lvds_TxPort_Set*/ body ffffff8008bbe058-ffffff8008bbe093 */

void Drv_Lvds_TxPort_Set(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0xffffff80);
  return;
}


