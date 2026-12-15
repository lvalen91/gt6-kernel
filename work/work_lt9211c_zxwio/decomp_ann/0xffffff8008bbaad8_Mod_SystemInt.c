/* Mod_SystemInt @ 0xffffff8008bbaad8/*Mod_SystemInt*/ body ffffff8008bbaad8-ffffff8008bbaaff */

void Mod_SystemInt(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  return;
}


