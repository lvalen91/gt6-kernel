/* Mod_LT9211C_MipiTx_Enable @ 0xffffff8008bbbf28/*Mod_LT9211C_MipiTx_Enable*/ body ffffff8008bbbf28-ffffff8008bbc00f */

void Mod_LT9211C_MipiTx_Enable(char param_1)

{
  uint uVar1;
  undefined4 uVar2;
  undefined8 uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (param_1 == '\0') {
    uVar2 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar2);
    uVar3 = 0xffffff8009a3276c/*<KERN_3>"Disable MIPI Output PortA & B\n"*/;
  }
  else if (cRamffffff800a2df85d == '\x02') {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    uVar3 = 0xffffff8009a3274c/*<KERN_3>"Enable MIPI Output PortA & B\n"*/;
  }
  else if (cRamffffff800a2df85d == '\x01') {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    HDMI_WriteI2C_Byte(0x3c,0);
    uVar3 = 0xffffff8009a32730/*<KERN_3>"Enable MIPI Output PortB\n"*/;
  }
  else {
    if (cRamffffff800a2df85d != '\0') {
      return;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 1);
    uVar3 = 0xffffff8009a32714/*<KERN_3>"Enable MIPI Output PortA\n"*/;
  }
  printk(uVar3);
  return;
}


