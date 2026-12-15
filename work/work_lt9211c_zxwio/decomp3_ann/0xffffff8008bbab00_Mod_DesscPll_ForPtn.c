/* Mod_DesscPll_ForPtn @ 0xffffff8008bbab00/*Mod_DesscPll_ForPtn*/ body ffffff8008bbab00-ffffff8008bbaccf */

void Mod_DesscPll_ForPtn(long param_1)

{
  uint uVar1;
  int iVar2;
  uint uVar3;
  
  uVar3 = *(uint *)(param_1 + 0x14);
  printk((char *)0xffffff8009a321fe/*<KERN_3>"pclk_khz: %ld\n"*/,(ulong)uVar3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  if (uVar3 >> 3 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    HDMI_WriteI2C_Byte(0x2c,2);
    iVar2 = 0x10;
    uVar3 = uVar3 << 2;
  }
  else if (uVar3 >> 4 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    HDMI_WriteI2C_Byte(0x2c,1);
    iVar2 = 0x10;
    uVar3 = uVar3 << 1;
  }
  else if (uVar3 >> 5 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    iVar2 = 0x10;
  }
  else if (uVar3 >> 6 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,6);
    iVar2 = 8;
  }
  else if (uVar3 >> 7 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,5);
    iVar2 = 4;
  }
  else {
    HDMI_WriteI2C_Byte(0x2f,4);
    iVar2 = 2;
  }
  uVar3 = uVar3 * iVar2;
  uVar1 = uVar3 / 0x19 + (uVar3 / 25000) * -1000;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0x2d,0x7f);
  HDMI_WriteI2C_Byte(0x31,0);
  HDMI_WriteI2C_Byte(0x26,uVar3 / 25000 | 0xffffff80);
  HDMI_WriteI2C_Byte(0x27,uVar1 >> 2);
  HDMI_WriteI2C_Byte(0x28,uVar1 * 0x40);
  HDMI_WriteI2C_Byte(0x29,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(10);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}


