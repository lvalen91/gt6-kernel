/* Drv_MipiRpt_ClkSel @ 0xffffff8008bbeab8/*Drv_MipiRpt_ClkSel*/ body ffffff8008bbeab8-ffffff8008bbeb03 */

void Drv_MipiRpt_ClkSel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0);
  return;
}


