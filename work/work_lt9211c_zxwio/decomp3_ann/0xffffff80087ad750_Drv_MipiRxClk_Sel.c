/* Drv_MipiRxClk_Sel @ 0xffffff80087ad750/*Drv_MipiRxClk_Sel*/ body ffffff80087ad750-ffffff80087ad7df */

int Drv_MipiRxClk_Sel(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-',0xe9,0x88);
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-',0x80,'Q');
  WriteI2C_Byte('-',0x81,'\x10');
  WriteI2C_Byte('-',0xff,0x86);
  iVar1 = WriteI2C_Byte('-','2','\x03');
  return iVar1;
}


