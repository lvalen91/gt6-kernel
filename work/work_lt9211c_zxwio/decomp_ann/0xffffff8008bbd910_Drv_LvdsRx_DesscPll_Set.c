/* Drv_LvdsRx_DesscPll_Set @ 0xffffff8008bbd910/*Drv_LvdsRx_DesscPll_Set*/ body ffffff8008bbd910-ffffff8008bbda87 */

void Drv_LvdsRx_DesscPll_Set(void)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  undefined8 uVar4;
  ulong uVar5;
  int iVar6;
  
  uVar3 = Drv_System_FmClk_Get(0x1a);
  uVar5 = uVar3 & 0xffffffff;
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  if ((uint)(uVar5 >> 5) < 0x55f) {
    iVar6 = 0x10;
    uVar4 = 7;
  }
  else if ((uint)(uVar5 >> 6) < 0x55f) {
    iVar6 = 8;
    uVar4 = 6;
  }
  else if ((uint)(uVar5 >> 7) < 0x55f) {
    iVar6 = 4;
    uVar4 = 5;
  }
  else {
    if (0x55e < (uint)(uVar5 >> 8)) {
      iVar6 = 0;
      goto LAB_ffffff8008bbd9a4;
    }
    iVar6 = 2;
    uVar4 = 4;
  }
  HDMI_WriteI2C_Byte(0x2f,uVar4);
LAB_ffffff8008bbd9a4:
  uVar1 = iVar6 * (int)uVar3;
  uVar2 = uVar1 / 0x19 + (uVar1 / 25000) * -1000;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0x2d,0x7f);
  HDMI_WriteI2C_Byte(0x31,0);
  HDMI_WriteI2C_Byte(0x26,uVar1 / 25000 | 0xffffff80);
  HDMI_WriteI2C_Byte(0x27,uVar2 >> 2);
  HDMI_WriteI2C_Byte(0x28,uVar2 * 0x40);
  HDMI_WriteI2C_Byte(0x29,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar2 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar2 & 0xfffffffe);
  uVar2 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar2 | 1);
  Ocm_Timer0_Delay1ms(0x14);
  return;
}


