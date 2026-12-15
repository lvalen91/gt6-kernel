/* Drv_MipiRx_LaneSet @ 0xffffff80087ad670/*Drv_MipiRx_LaneSet*/ body ffffff80087ad670-ffffff80087ad74b */

int Drv_MipiRx_LaneSet(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x85);
  WriteI2C_Byte('-','?','\b');
  WriteI2C_Byte('-','@','\x04');
  WriteI2C_Byte('-','A','\x03');
  WriteI2C_Byte('-','B','\x02');
  WriteI2C_Byte('-','C','\x01');
  WriteI2C_Byte('-','E','\x04');
  WriteI2C_Byte('-','F','\x03');
  WriteI2C_Byte('-','G','\x02');
  WriteI2C_Byte('-','H','\x01');
  WriteI2C_Byte('-','D','\0');
  iVar1 = WriteI2C_Byte('-','I','@');
  return iVar1;
}


