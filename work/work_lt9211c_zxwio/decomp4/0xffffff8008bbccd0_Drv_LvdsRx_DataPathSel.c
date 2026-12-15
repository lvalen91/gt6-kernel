/* Drv_LvdsRx_DataPathSel @ 0xffffff8008bbccd0 body ffffff8008bbccd0-ffffff8008bbcd23 */

void Drv_LvdsRx_DataPathSel(void)

{
  uint uVar1;
  byte bVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  bVar2 = g_mstLt9211cVideoTiming[0x2d];
  uVar3 = HDMI_ReadI2C_Byte(0x32);
  uVar1 = uVar3 | 1;
  if (bVar2 != 1) {
    uVar1 = uVar3 & 0xfffffffe;
  }
  HDMI_WriteI2C_Byte(0x32,uVar1);
  return;
}


