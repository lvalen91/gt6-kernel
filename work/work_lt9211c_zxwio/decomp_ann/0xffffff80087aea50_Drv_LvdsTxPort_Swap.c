/* Drv_LvdsTxPort_Swap @ 0xffffff80087aea50/*Drv_LvdsTxPort_Swap*/ body ffffff80087aea50-ffffff80087aeaab */

void Drv_LvdsTxPort_Swap(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  WriteI2C_Byte(0x2d,0x4a,1);
  uVar1 = ReadI2C_Byte(0x2d,0x50);
  WriteI2C_Byte(0x2d,0x50,uVar1 | 0x40);
  return;
}


