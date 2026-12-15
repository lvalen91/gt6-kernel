/* Drv_System_VidChkClk_SrcSel @ 0xffffff80087ad928/*Drv_System_VidChkClk_SrcSel*/ body ffffff80087ad928-ffffff80087ad9fb */

void Drv_System_VidChkClk_SrcSel(undefined1 param_1)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  uVar1 = ReadI2C_Byte(0x2d,0x80);
  WriteI2C_Byte(0x2d,0x80,uVar1 & 0xfffffffc);
  switch(param_1) {
  case 0:
    uVar1 = ReadI2C_Byte(0x2d,0x80);
    break;
  case 1:
    uVar1 = ReadI2C_Byte(0x2d,0x80);
    uVar1 = uVar1 | 1;
    break;
  case 2:
    uVar1 = ReadI2C_Byte(0x2d,0x80);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = ReadI2C_Byte(0x2d,0x80);
    uVar1 = uVar1 | 3;
    break;
  default:
    goto LAB_ffffff80087ad9ec;
  }
  WriteI2C_Byte(0x2d,0x80,uVar1);
LAB_ffffff80087ad9ec:
  return;
}


