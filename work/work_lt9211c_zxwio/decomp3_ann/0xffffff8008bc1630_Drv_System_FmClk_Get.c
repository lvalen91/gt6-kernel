/* Drv_System_FmClk_Get @ 0xffffff8008bc1630/*Drv_System_FmClk_Get*/ body ffffff8008bc1630-ffffff8008bc16f3 */

uint Drv_System_FmClk_Get(uint param_1)

{
  char *fmt;
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,param_1);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  fmt = (char *)0xffffff8009a32f23/*<KERN_3>"System, FM CLOCK DET Stable\n"*/;
  if (((uVar1 ^ 0xffffffff) & 0x60) != 0) {
    fmt = (char *)0xffffff8009a32f42/*<KERN_3>"System, Frequency meter output clock status unStable\n"*/;
  }
  printk(fmt);
  HDMI_WriteI2C_Byte(0x90,param_1 | 0xffffff80);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  uVar2 = HDMI_ReadI2C_Byte(0x99);
  uVar3 = HDMI_ReadI2C_Byte(0x9a);
  uVar4 = HDMI_ReadI2C_Byte(0x90);
  HDMI_WriteI2C_Byte(0x90,uVar4 & 0x7f);
  return (uVar2 & 0xff) << 8 | (uVar1 & 0xf) << 0x10 | uVar3 & 0xff;
}


