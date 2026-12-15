/* Mod_MipiTx_PtnTiming_Set @ 0xffffff8008bbb130/*Mod_MipiTx_PtnTiming_Set*/ body ffffff8008bbb130-ffffff8008bbb2d7 */

void Mod_MipiTx_PtnTiming_Set(long param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,1);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x30,3);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x25,0x11);
  HDMI_WriteI2C_Byte(0x26,4);
  HDMI_WriteI2C_Byte(0x11,0x77);
  HDMI_WriteI2C_Byte(0x12,0xff);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,0x10);
  HDMI_WriteI2C_Byte(0x86,0x40);
  uVar1 = (uint)*(ushort *)(param_1 + 4) + (uint)*(ushort *)(param_1 + 2);
  uVar2 = (uint)*(ushort *)(param_1 + 0xe) + (uint)*(ushort *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x1d,*(undefined1 *)(param_1 + 0x13));
  HDMI_WriteI2C_Byte(0x1e,*(undefined1 *)(param_1 + 0x12));
  HDMI_WriteI2C_Byte(0x19,*(undefined1 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x1a,*(undefined1 *)(param_1 + 0x10));
  HDMI_WriteI2C_Byte(0x15,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x16,uVar2);
  HDMI_WriteI2C_Byte(0x21,*(undefined1 *)(param_1 + 0xc));
  HDMI_WriteI2C_Byte(0x1b,*(undefined1 *)(param_1 + 9));
  HDMI_WriteI2C_Byte(0x1c,*(undefined1 *)(param_1 + 8));
  HDMI_WriteI2C_Byte(0x17,*(undefined1 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x18,*(undefined1 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x13,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x14,uVar1);
  HDMI_WriteI2C_Byte(0x1f,*(undefined1 *)(param_1 + 3));
  HDMI_WriteI2C_Byte(0x20,*(undefined1 *)(param_1 + 2));
  return;
}


