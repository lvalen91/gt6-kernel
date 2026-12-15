/* Drv_LvdsRxPort_Swap @ 0xffffff8008bbceb0/*Drv_LvdsRxPort_Swap*/ body ffffff8008bbceb0-ffffff8008bbcf17 */

void Drv_LvdsRxPort_Swap(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  if (cRamffffff800a2df851 == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x44);
    HDMI_WriteI2C_Byte(0x44,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x49);
    HDMI_WriteI2C_Byte(0x49,uVar1 & 0xffffffbf);
  }
  return;
}


