/* Drv_Lvds_TxPll_RefPixClk_Set @ 0xffffff8008bbdd28/*Drv_Lvds_TxPll_RefPixClk_Set*/ body ffffff8008bbdd28-ffffff8008bbdd4f */

void Drv_Lvds_TxPll_RefPixClk_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,0);
  return;
}


