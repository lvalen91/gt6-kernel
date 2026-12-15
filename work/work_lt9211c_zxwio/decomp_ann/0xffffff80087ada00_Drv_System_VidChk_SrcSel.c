/* Drv_System_VidChk_SrcSel @ 0xffffff80087ada00/*Drv_System_VidChk_SrcSel*/ body ffffff80087ada00-ffffff80087ada9f */

void Drv_System_VidChk_SrcSel(uint param_1)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  uVar1 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x3f,uVar1 & 0xfffffff8);
  switch(param_1 & 0xff) {
  case 4:
    WriteI2C_Byte(0x2d,0x3f,4);
  case 5:
    param_1 = 5;
  case 0:
  case 1:
  case 2:
  case 3:
  case 6:
    WriteI2C_Byte(0x2d,0x3f,param_1);
    return;
  default:
    return;
  }
}


