/* DRV_DesscPll_SdmCal @ 0xffffff80087aca58/*DRV_DesscPll_SdmCal*/ body ffffff80087aca58-ffffff80087acb2b */

void DRV_DesscPll_SdmCal(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,8,0);
  WriteI2C_Byte(0x2d,0x26,g_stPcrPara | 0xffffff80);
  WriteI2C_Byte(0x2d,0x2d,uRamffffff800a2b0d4c);
  WriteI2C_Byte(0x2d,0x31,uRamffffff800a2b0d4d);
  WriteI2C_Byte(0x2d,0x27,uRamffffff800a2b0d48._2_2_);
  WriteI2C_Byte(0x2d,0x28,uRamffffff800a2b0d48 >> 8);
  WriteI2C_Byte(0x2d,0x29,uRamffffff800a2b0d48);
  uVar1 = ReadI2C_Byte(0x2d,0x26);
  WriteI2C_Byte(0x2d,0x26,uVar1 & 0x7f);
  return;
}


