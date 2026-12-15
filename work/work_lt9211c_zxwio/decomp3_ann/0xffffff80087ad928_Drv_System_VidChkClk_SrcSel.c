/* Drv_System_VidChkClk_SrcSel @ 0xffffff80087ad928/*Drv_System_VidChkClk_SrcSel*/ body ffffff80087ad928-ffffff80087ad9fb */

int Drv_System_VidChkClk_SrcSel(undefined1 param_1)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x81);
  bVar1 = ReadI2C_Byte('-',0x80);
  iVar2 = WriteI2C_Byte('-',0x80,bVar1 & 0xfc);
  switch(param_1) {
  case 0:
    bVar1 = ReadI2C_Byte('-',0x80);
    break;
  case 1:
    bVar1 = ReadI2C_Byte('-',0x80);
    bVar1 = bVar1 | 1;
    break;
  case 2:
    bVar1 = ReadI2C_Byte('-',0x80);
    bVar1 = bVar1 | 2;
    break;
  case 3:
    bVar1 = ReadI2C_Byte('-',0x80);
    bVar1 = bVar1 | 3;
    break;
  default:
    goto LAB_ffffff80087ad9ec;
  }
  iVar2 = WriteI2C_Byte('-',0x80,bVar1);
LAB_ffffff80087ad9ec:
  return iVar2;
}


