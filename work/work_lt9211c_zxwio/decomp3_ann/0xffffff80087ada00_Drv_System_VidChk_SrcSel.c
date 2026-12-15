/* Drv_System_VidChk_SrcSel @ 0xffffff80087ada00/*Drv_System_VidChk_SrcSel*/ body ffffff80087ada00-ffffff80087ada9f */

int Drv_System_VidChk_SrcSel(uchar param_1)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x86);
  bVar1 = ReadI2C_Byte('-',0x80);
  iVar2 = WriteI2C_Byte('-','?',bVar1 & 0xf8);
  switch(param_1) {
  case '\x04':
    WriteI2C_Byte('-','?','\x04');
  case '\x05':
    param_1 = '\x05';
  case '\0':
  case '\x01':
  case '\x02':
  case '\x03':
  case '\x06':
    iVar2 = WriteI2C_Byte('-','?',param_1);
    return iVar2;
  default:
    return iVar2;
  }
}


