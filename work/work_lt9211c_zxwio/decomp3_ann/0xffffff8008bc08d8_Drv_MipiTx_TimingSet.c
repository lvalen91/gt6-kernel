/* Drv_MipiTx_TimingSet @ 0xffffff8008bc08d8/*Drv_MipiTx_TimingSet*/ body ffffff8008bc08d8-ffffff8008bc09b3 */

void Drv_MipiTx_TimingSet(long param_1)

{
  uint uVar1;
  uint uVar2;
  ushort uVar3;
  uint uVar4;
  
  uVar1 = (uint)*(ushort *)(param_1 + 4) + (uint)*(ushort *)(param_1 + 2);
  uVar2 = (uint)*(ushort *)(param_1 + 0xe) + (uint)*(ushort *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x7e,*(undefined1 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x7f,*(undefined1 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x7c,*(undefined1 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x7d,*(undefined1 *)(param_1 + 0x10));
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 | uVar1 >> 8 & 0xfc);
  HDMI_WriteI2C_Byte(0x85,uVar1);
  HDMI_WriteI2C_Byte(0x80,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x81,uVar2);
  uVar3 = *(ushort *)(param_1 + 6);
  HDMI_WriteI2C_Byte(0x7a,uVar3 >> 10);
  HDMI_WriteI2C_Byte(0x7b,uVar3 >> 2);
  return;
}


