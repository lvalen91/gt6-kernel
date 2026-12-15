/* Drv_LvdsRxPort_Set @ 0xffffff8008bbcd28 body ffffff8008bbcd28-ffffff8008bbcd77 */

void Drv_LvdsRxPort_Set(void)

{
  uint uVar1;
  byte bVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  bVar2 = g_mstLt9211cVideoTiming[0x24];
  uVar3 = HDMI_ReadI2C_Byte(0x10);
  uVar1 = uVar3 & 0x7f;
  if (bVar2 != 2) {
    uVar1 = uVar3 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x10,uVar1);
  return;
}


