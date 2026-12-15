/* Drv_LvdsRx_DataPathSel @ 0xffffff8008bbccd0/*Drv_LvdsRx_DataPathSel*/ body ffffff8008bbccd0-ffffff8008bbcd23 */

void Drv_LvdsRx_DataPathSel(void)

{
  uint uVar1;
  char cVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  cVar2 = cRamffffff800a2df859;
  uVar3 = HDMI_ReadI2C_Byte(0x32);
  uVar1 = uVar3 | 1;
  if (cVar2 != '\x01') {
    uVar1 = uVar3 & 0xfffffffe;
  }
  HDMI_WriteI2C_Byte(0x32,uVar1);
  return;
}


