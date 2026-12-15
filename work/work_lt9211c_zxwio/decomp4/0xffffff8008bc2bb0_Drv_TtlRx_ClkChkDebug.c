/* Drv_TtlRx_ClkChkDebug @ 0xffffff8008bc2bb0 body ffffff8008bc2bb0-ffffff8008bc2c8f */

int Drv_TtlRx_ClkChkDebug(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,0x19);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  if ((~uVar1 & 0x60) == 0) {
    printk((char *)0xffffff8009a33665);
  }
  else {
    printk((char *)0xffffff8009a33683);
    TtlRx_VidChk = 1;
  }
  HDMI_WriteI2C_Byte(0x90,0x99);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  uVar2 = HDMI_ReadI2C_Byte(0x99);
  uVar3 = HDMI_ReadI2C_Byte(0x9a);
  uVar4 = HDMI_ReadI2C_Byte(0x90);
  HDMI_WriteI2C_Byte(0x90,uVar4 & 0x7f);
  iVar5 = printk((char *)0xffffff8009a336ba,
                 (ulong)((uVar2 & 0xff) << 8 | (uVar1 & 0xf) << 0x10 | uVar3 & 0xff));
  return iVar5;
}


