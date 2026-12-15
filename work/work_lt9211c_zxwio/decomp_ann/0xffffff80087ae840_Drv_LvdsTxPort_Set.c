/* Drv_LvdsTxPort_Set @ 0xffffff80087ae840/*Drv_LvdsTxPort_Set*/ body ffffff80087ae840-ffffff80087ae88f */

void Drv_LvdsTxPort_Set(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,uVar1 | 0xffffff90);
  return;
}


