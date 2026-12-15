/* Drv_MipiTx_PllSet @ 0xffffff8008bc0340/*Drv_MipiTx_PllSet*/ body ffffff8008bc0340-ffffff8008bc04f3 */

void Drv_MipiTx_PllSet(long param_1)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  int iVar4;
  
  uVar2 = *(uint *)(param_1 + 8);
  if (uRamffffff800a2df778 < 0x16e361) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 & 0xffffffef);
  }
  else {
    uVar2 = uVar2 >> 1;
  }
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uVar2 >> 10 < 0x271) {
    if (uVar2 >> 9 < 0x271) {
      if (uVar2 >> 8 < 0x271) {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        if (uVar2 >> 7 < 0x271) {
          uVar1 = uVar1 & 0xffffff8f | 0x30;
          iVar4 = 0x10;
        }
        else {
          uVar1 = uVar1 & 0xffffff8f | 0x20;
          iVar4 = 8;
        }
      }
      else {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        iVar4 = 4;
        uVar1 = uVar1 & 0xffffff8f | 0x10;
      }
    }
    else {
      uVar1 = HDMI_ReadI2C_Byte(0x32);
      iVar4 = 2;
      uVar1 = uVar1 & 0xffffff8f;
    }
  }
  else {
    uVar1 = HDMI_ReadI2C_Byte(0x32);
    iVar4 = 1;
    uVar1 = uVar1 & 0xffffff8f | 0x40;
  }
  HDMI_WriteI2C_Byte(0x32,uVar1);
  printk(0xffffff8009a32de3/*<KERN_3>"ulMipiDataRate:%ld, ulHalfPixClk:%ld, ulMpiTXPhyClk:%ld, ucBpp:%d, ucTxPortNum:0x%02x, ucTxLaneNum:0x%02x\n"*/,*(undefined4 *)(param_1 + 8),*(undefined4 *)(param_1 + 0xc),uVar2,
         *(undefined1 *)(param_1 + 3),*(undefined1 *)(param_1 + 4),*(undefined1 *)(param_1 + 5));
  uVar3 = (ulong)(iVar4 * uVar2 >> 3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  uVar2 = HDMI_ReadI2C_Byte(0x32);
  HDMI_WriteI2C_Byte(0x32,uVar2 & 0xfffffff3);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar3 / 0xc35);
  printk(0xffffff8009a32e50/*<KERN_3>"ucSericlkDiv N1:0x%02x, ucDivSet M2:0x%02x\n"*/,iVar4,uVar3 / 0xc35 & 0xff);
  return;
}


