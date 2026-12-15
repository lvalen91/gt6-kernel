/* Drv_LVDSTxPhy_PowerOff @ 0xffffff80087ae198/*Drv_LVDSTxPhy_PowerOff*/ body ffffff80087ae198-ffffff80087ae1e3 */

int Drv_LVDSTxPhy_PowerOff(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x82);
  WriteI2C_Byte('-','6','\0');
  iVar1 = WriteI2C_Byte('-','7','\0');
  return iVar1;
}


