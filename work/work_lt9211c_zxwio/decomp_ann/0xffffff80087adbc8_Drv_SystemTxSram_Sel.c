/* Drv_SystemTxSram_Sel @ 0xffffff80087adbc8/*Drv_SystemTxSram_Sel*/ body ffffff80087adbc8-ffffff80087adc53 */

void Drv_SystemTxSram_Sel(char param_1)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar1 & 0x3f);
  if (param_1 == '\x01') {
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 & 0xffffffbf;
  }
  else {
    if (param_1 != '\0') {
      return;
    }
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 | 0x40;
  }
  WriteI2C_Byte(0x2d,0x30,uVar1);
  return;
}


