/* Mod_LT9211C_TtlRx_VidChk @ 0xffffff8008bbc108/*Mod_LT9211C_TtlRx_VidChk*/ body ffffff8008bbc108-ffffff8008bbc16b */

undefined8 Mod_LT9211C_TtlRx_VidChk(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,0x19);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  if ((~uVar1 & 0x60) == 0) {
    return 1;
  }
  printk((char *)0xffffff8009a327d0/*<KERN_3>"signal_value: %d\n"*/,0);
  return 0;
}


