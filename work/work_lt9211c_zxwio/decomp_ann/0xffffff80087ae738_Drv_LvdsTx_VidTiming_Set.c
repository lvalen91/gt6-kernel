/* Drv_LvdsTx_VidTiming_Set @ 0xffffff80087ae738/*Drv_LvdsTx_VidTiming_Set*/ body ffffff80087ae738-ffffff80087ae83b */

void Drv_LvdsTx_VidTiming_Set(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  
  msleep(100);
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar2 = (uint)uRamffffff800a2b0d88 + (uint)uRamffffff800a2b0d86;
  uVar1 = uRamffffff800a2b0d8a + uVar2 + 4;
  uVar3 = (uint)uRamffffff800a2b0d90;
  uVar4 = (uint)uRamffffff800a2b0d92;
  WriteI2C_Byte(0x2d,0x5f,0);
  WriteI2C_Byte(0x2d,0x60,0);
  WriteI2C_Byte(0x2d,0x62,uRamffffff800a2b0d95);
  WriteI2C_Byte(0x2d,0x61,uRamffffff800a2b0d94);
  WriteI2C_Byte(0x2d,99,uVar4 + uVar3);
  WriteI2C_Byte(0x2d,0x65,uVar1 >> 8 & 0xff);
  WriteI2C_Byte(0x2d,100,uVar1);
  WriteI2C_Byte(0x2d,0x67,uVar2 >> 8);
  WriteI2C_Byte(0x2d,0x66,uVar2);
  return;
}


