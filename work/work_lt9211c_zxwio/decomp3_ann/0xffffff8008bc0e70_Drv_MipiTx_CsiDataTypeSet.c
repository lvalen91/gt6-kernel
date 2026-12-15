/* Drv_MipiTx_CsiDataTypeSet @ 0xffffff8008bc0e70/*Drv_MipiTx_CsiDataTypeSet*/ body ffffff8008bc0e70-ffffff8008bc0f1f */

void Drv_MipiTx_CsiDataTypeSet(undefined1 param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = 0x23;
  uVar1 = 0x11;
  switch(param_1) {
  case 0:
    break;
  default:
    goto LAB_ffffff8008bc0f14;
  case 2:
    uVar2 = 0x22;
    uVar1 = 2;
    break;
  case 3:
    uVar2 = 0x24;
    uVar1 = 0x25;
    break;
  case 6:
    uVar2 = 0x1e;
    uVar1 = 1;
    break;
  case 8:
    uVar2 = 0x1f;
    uVar1 = 0x31;
    break;
  case 10:
    uVar2 = 0x1a;
    uVar1 = 0x20;
    break;
  case 0xb:
    uVar2 = 0x19;
    uVar1 = 0x41;
  }
  HDMI_WriteI2C_Byte(0x88,uVar1);
  HDMI_WriteI2C_Byte(0x86,uVar2);
LAB_ffffff8008bc0f14:
  return;
}


