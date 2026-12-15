/* Drv_System_FmClk_Get @ 0xffffff8008bc1630/*Drv_System_FmClk_Get*/ body ffffff8008bc1630-ffffff8008bc16f3 */

uint Drv_System_FmClk_Get(uint param_1)

{
  undefined8 uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,param_1);
  Ocm_Timer0_Delay1ms(5);
  uVar2 = HDMI_ReadI2C_Byte(0x98);
  uVar1 = 0xffffff8009a32f23/*<KERN_3>"System, FM CLOCK DET Stable\n"*/;
  if (((uVar2 ^ 0xffffffff) & 0x60) != 0) {
    uVar1 = 0xffffff8009a32f42/*<KERN_3>"System, Frequency meter output clock status unStable\n"*/;
  }
  printk(uVar1);
  HDMI_WriteI2C_Byte(0x90,param_1 | 0xffffff80);
  uVar2 = HDMI_ReadI2C_Byte(0x98);
  uVar3 = HDMI_ReadI2C_Byte(0x99);
  uVar4 = HDMI_ReadI2C_Byte(0x9a);
  uVar5 = HDMI_ReadI2C_Byte(0x90);
  HDMI_WriteI2C_Byte(0x90,uVar5 & 0x7f);
  return (uVar3 & 0xff) << 8 | (uVar2 & 0xf) << 0x10 | uVar4 & 0xff;
}


