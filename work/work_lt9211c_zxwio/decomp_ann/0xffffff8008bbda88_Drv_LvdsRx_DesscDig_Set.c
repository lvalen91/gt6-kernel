/* Drv_LvdsRx_DesscDig_Set @ 0xffffff8008bbda88/*Drv_LvdsRx_DesscDig_Set*/ body ffffff8008bbda88-ffffff8008bbdb27 */

void Drv_LvdsRx_DesscDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,8);
  HDMI_WriteI2C_Byte(0x20,0xb);
  HDMI_WriteI2C_Byte(0xff,0xd9);
  HDMI_WriteI2C_Byte(0xc0,1);
  HDMI_WriteI2C_Byte(0xff,0xd8);
  HDMI_WriteI2C_Byte(0x32,5);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(8,0x1f);
  HDMI_WriteI2C_Byte(0x80,1);
  return;
}


