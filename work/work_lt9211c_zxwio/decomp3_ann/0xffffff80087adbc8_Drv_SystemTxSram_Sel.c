/* Drv_SystemTxSram_Sel @ 0xffffff80087adbc8/*Drv_SystemTxSram_Sel*/ body ffffff80087adbc8-ffffff80087adc53 */

int Drv_SystemTxSram_Sel(char param_1)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','0');
  iVar2 = WriteI2C_Byte('-','0',bVar1 & 0x3f);
  if (param_1 == '\x01') {
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 & 0xbf;
  }
  else {
    if (param_1 != '\0') {
      return iVar2;
    }
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 | 0x40;
  }
  iVar2 = WriteI2C_Byte('-','0',bVar1);
  return iVar2;
}


