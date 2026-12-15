/* Drv_TtlRx_TimingSet @ 0xffffff8008bc2150/*Drv_TtlRx_TimingSet*/ body ffffff8008bc2150-ffffff8008bc2287 */

void Drv_TtlRx_TimingSet(undefined1 *param_1)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xd0,param_1[7]);
  HDMI_WriteI2C_Byte(0xd1,param_1[6]);
  HDMI_WriteI2C_Byte(0xd2,param_1[5]);
  HDMI_WriteI2C_Byte(0xd3,param_1[4]);
  HDMI_WriteI2C_Byte(0xd4,param_1[1]);
  HDMI_WriteI2C_Byte(0xd5,*param_1);
  HDMI_WriteI2C_Byte(0xd6,param_1[3]);
  HDMI_WriteI2C_Byte(0xd7,param_1[2]);
  HDMI_WriteI2C_Byte(0xd8,param_1[9]);
  HDMI_WriteI2C_Byte(0xd9,param_1[8]);
  HDMI_WriteI2C_Byte(0xda,param_1[0x11]);
  HDMI_WriteI2C_Byte(0xdb,param_1[0x10]);
  HDMI_WriteI2C_Byte(0xdc,param_1[0xf]);
  HDMI_WriteI2C_Byte(0xdd,param_1[0xe]);
  HDMI_WriteI2C_Byte(0xde,param_1[0xb]);
  HDMI_WriteI2C_Byte(0xdf,param_1[10]);
  HDMI_WriteI2C_Byte(0xe0,param_1[0xd]);
  HDMI_WriteI2C_Byte(0xe1,param_1[0xc]);
  if ((cRamffffff800a2df84c == '\x01') && (*(short *)(param_1 + 0x10) == 0x438)) {
    HDMI_WriteI2C_Byte(0xe6,3);
    HDMI_WriteI2C_Byte(0xe7,0x8c);
  }
  return;
}


