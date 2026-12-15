/* Drv_LvdsTxPort_Swap @ 0xffffff80087aea50/*Drv_LvdsTxPort_Swap*/ body ffffff80087aea50-ffffff80087aeaab */

int Drv_LvdsTxPort_Swap(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-','J','\x01');
  bVar1 = ReadI2C_Byte('-','P');
  iVar2 = WriteI2C_Byte('-','P',bVar1 | 0x40);
  return iVar2;
}


