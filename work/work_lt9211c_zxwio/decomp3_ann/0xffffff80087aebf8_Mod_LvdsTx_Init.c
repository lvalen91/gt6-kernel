/* Mod_LvdsTx_Init @ 0xffffff80087aebf8/*Mod_LvdsTx_Init*/ body ffffff80087aebf8-ffffff80087aecab */

void Mod_LvdsTx_Init(void)

{
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','0');
  WriteI2C_Byte('-','0',bVar1 & 0x3f);
  bVar1 = ReadI2C_Byte('-','0');
  iVar2 = WriteI2C_Byte('-','0',bVar1 | 0x40);
  Drv_LvdsTxPhy_Poweron(iVar2);
  uRamffffff800a2b0d64 = Drv_System_FmClkGet(0x10);
  WriteI2C_Byte('-',0xff,0x82);
  iVar2 = WriteI2C_Byte('-','0','\0');
  Drv_LvdsTxPll_Config(iVar2);
  Drv_LvdsTxPll_Cali();
  Drv_VidChkAll_Get(&g_stVidChk);
  Mod_LvdsTxDig_Set();
  return;
}


