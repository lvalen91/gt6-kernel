/* Drv_LVDSTxPhy_PowerOff @ 0xffffff80087ae198/*Drv_LVDSTxPhy_PowerOff*/ body ffffff80087ae198-ffffff80087ae1e3 */

void Drv_LVDSTxPhy_PowerOff(void)

{
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x36,0);
  WriteI2C_Byte(0x2d,0x37,0);
  return;
}


