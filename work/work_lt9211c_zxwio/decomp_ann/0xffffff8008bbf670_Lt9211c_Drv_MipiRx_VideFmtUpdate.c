/* Lt9211c_Drv_MipiRx_VideFmtUpdate @ 0xffffff8008bbf670/*Lt9211c_Drv_MipiRx_VideFmtUpdate*/ body ffffff8008bbf670-ffffff8008bbf6b7 */

bool Lt9211c_Drv_MipiRx_VideFmtUpdate(void)

{
  byte bVar1;
  byte bVar2;
  
  bVar1 = bRamffffff800a2df802;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  bVar2 = HDMI_ReadI2C_Byte(0x84);
  bRamffffff800a2df802 = bVar2 & 0xf;
  return bVar1 != (bVar2 & 0xf);
}


