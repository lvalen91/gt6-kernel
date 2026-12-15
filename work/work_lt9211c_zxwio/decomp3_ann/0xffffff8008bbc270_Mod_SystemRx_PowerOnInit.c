/* Mod_SystemRx_PowerOnInit @ 0xffffff8008bbc270/*Mod_SystemRx_PowerOnInit*/ body ffffff8008bbc270-ffffff8008bbc2db */

void Mod_SystemRx_PowerOnInit(void)

{
  memset(&g_stmChipRx,0,0x10);
  memset(&g_stmVidChk,0,0x1c);
  memset(&g_stmRxVidTiming,0,0x1c);
  uRamffffff800a2df7a4 = 1;
  pcRamffffff800a2df7a8 = Mod_System_RxNotifyHandle;
  return;
}


