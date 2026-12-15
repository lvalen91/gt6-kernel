/* Drv_LvdsTxPort_Set @ 0xffffff80087ae840/*Drv_LvdsTxPort_Set*/ body ffffff80087ae840-ffffff80087ae88f */

int Drv_LvdsTxPort_Set(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','o');
  iVar2 = WriteI2C_Byte('-','o',bVar1 | 0x90);
  return iVar2;
}


