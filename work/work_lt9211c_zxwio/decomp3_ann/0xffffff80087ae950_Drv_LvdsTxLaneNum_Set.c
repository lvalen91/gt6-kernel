/* Drv_LvdsTxLaneNum_Set @ 0xffffff80087ae950/*Drv_LvdsTxLaneNum_Set*/ body ffffff80087ae950-ffffff80087aea4f */

int Drv_LvdsTxLaneNum_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-','J','\x01');
  WriteI2C_Byte('-','K','\0');
  WriteI2C_Byte('-','L','\x10');
  WriteI2C_Byte('-','M',' ');
  WriteI2C_Byte('-','N','P');
  WriteI2C_Byte('-','O','0');
  WriteI2C_Byte('-','P','F');
  WriteI2C_Byte('-','Q','\x10');
  WriteI2C_Byte('-','R',' ');
  WriteI2C_Byte('-','S','P');
  WriteI2C_Byte('-','T','0');
  WriteI2C_Byte('-','U','\0');
  iVar1 = WriteI2C_Byte('-','V',' ');
  return iVar1;
}


