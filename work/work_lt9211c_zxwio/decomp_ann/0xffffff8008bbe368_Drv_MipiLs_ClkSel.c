/* Drv_MipiLs_ClkSel @ 0xffffff8008bbe368/*Drv_MipiLs_ClkSel*/ body ffffff8008bbe368-ffffff8008bbe3b3 */

void Drv_MipiLs_ClkSel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0x20);
  return;
}


