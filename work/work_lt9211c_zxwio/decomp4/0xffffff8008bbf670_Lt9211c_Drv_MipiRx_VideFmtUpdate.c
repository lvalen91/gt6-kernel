/* Lt9211c_Drv_MipiRx_VideFmtUpdate @ 0xffffff8008bbf670 body ffffff8008bbf670-ffffff8008bbf6b7 */

bool Lt9211c_Drv_MipiRx_VideFmtUpdate(void)

{
  byte bVar1;
  byte bVar2;
  
  bVar1 = g_stLt9211cMipiRxVidTiming_Get[6];
  HDMI_WriteI2C_Byte(0xff,0xd0);
  bVar2 = HDMI_ReadI2C_Byte(0x84);
  g_stLt9211cMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  return bVar1 != (bVar2 & 0xf);
}


