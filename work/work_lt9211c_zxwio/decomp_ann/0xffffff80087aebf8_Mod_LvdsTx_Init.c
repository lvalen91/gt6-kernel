/* Mod_LvdsTx_Init @ 0xffffff80087aebf8/*Mod_LvdsTx_Init*/ body ffffff80087aebf8-ffffff80087aecab */

void Mod_LvdsTx_Init(void)

{
  uint uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar1 & 0x3f);
  uVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar1 | 0x40);
  Drv_LvdsTxPhy_Poweron();
  uRamffffff800a2b0d64 = Drv_System_FmClkGet(0x10);
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x30,0);
  Drv_LvdsTxPll_Config();
  Drv_LvdsTxPll_Cali();
  Drv_VidChkAll_Get(&g_stVidChk);
  Mod_LvdsTxDig_Set();
  return;
}


