/* Mod_MipiTx_TimingSet_ForPtn @ 0xffffff8008bbb7f0/*Mod_MipiTx_TimingSet_ForPtn*/ body ffffff8008bbb7f0-ffffff8008bbb8df */

void Mod_MipiTx_TimingSet_ForPtn(long param_1)

{
  uint uVar1;
  ushort uVar2;
  uint uVar3;
  uint uVar4;
  
  uVar4 = (uint)*(ushort *)(param_1 + 4) + (uint)*(ushort *)(param_1 + 2);
  uVar1 = (uint)*(ushort *)(param_1 + 0xe) + (uint)*(ushort *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x7e,*(undefined1 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x7f,*(undefined1 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x7c,*(undefined1 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x7d,*(undefined1 *)(param_1 + 0x10));
  uVar3 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar3 | uVar4 >> 8 & 0xfc);
  HDMI_WriteI2C_Byte(0x85,uVar4);
  HDMI_WriteI2C_Byte(0x80,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x81,uVar1);
  uVar2 = *(ushort *)(param_1 + 6);
  HDMI_WriteI2C_Byte(0x7a,uVar2 >> 10);
  HDMI_WriteI2C_Byte(0x7b,uVar2 >> 2);
  uVar4 = HDMI_ReadI2C_Byte(0x70);
  HDMI_WriteI2C_Byte(0x70,uVar4 & 0xfffffffc);
  return;
}


