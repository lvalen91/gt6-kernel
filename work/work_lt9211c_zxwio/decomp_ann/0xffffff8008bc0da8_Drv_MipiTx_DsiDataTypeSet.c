/* Drv_MipiTx_DsiDataTypeSet @ 0xffffff8008bc0da8/*Drv_MipiTx_DsiDataTypeSet*/ body ffffff8008bc0da8-ffffff8008bc0e6f */

void Drv_MipiTx_DsiDataTypeSet(undefined1 param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = 0x1e;
  uVar1 = 0x10;
  switch(param_1) {
  case 0:
    break;
  case 1:
    uVar2 = 0x2e;
    uVar1 = 0x22;
    break;
  case 2:
    uVar1 = 0;
    uVar2 = 0xe;
    break;
  default:
    uVar2 = 0x3e;
    uVar1 = 0x21;
    break;
  case 4:
    uVar2 = 0xd;
    uVar1 = 0x41;
    break;
  case 6:
    uVar2 = 0x2c;
    uVar1 = 1;
    break;
  case 8:
    uVar2 = 0xc;
    uVar1 = 0x24;
    break;
  case 9:
    uVar2 = 0x1c;
    uVar1 = 0x23;
    break;
  case 10:
    uVar2 = 0x3d;
    uVar1 = 0x20;
    break;
  case 0xb:
    goto code_r0xffffff8008bc0e64/*Drv_MipiTx_DsiDataTypeSet+0xbc*/;
  }
  HDMI_WriteI2C_Byte(0x88,uVar1);
  HDMI_WriteI2C_Byte(0x86,uVar2);
code_r0xffffff8008bc0e64/*Drv_MipiTx_DsiDataTypeSet+0xbc*/:
  return;
}


