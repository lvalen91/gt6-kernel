/* Drv_LvdsRxPort_Set @ 0xffffff8008bbcd28/*Drv_LvdsRxPort_Set*/ body ffffff8008bbcd28-ffffff8008bbcd77 */

void Drv_LvdsRxPort_Set(void)

{
  uint uVar1;
  char cVar2;
  uint uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  cVar2 = cRamffffff800a2df850;
  uVar3 = HDMI_ReadI2C_Byte(0x10);
  uVar1 = uVar3 & 0x7f;
  if (cVar2 != '\x02') {
    uVar1 = uVar3 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x10,uVar1);
  return;
}


