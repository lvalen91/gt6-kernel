/* Mod_SystemRx_PowerOnInit @ 0xffffff8008bbc270 body ffffff8008bbc270-ffffff8008bbc2db */

void Mod_SystemRx_PowerOnInit(void)

{
  memset(g_stmChipRx,0,0x10);
  memset(g_stmVidChk,0,0x1c);
  memset(g_stmRxVidTiming,0,0x1c);
  g_stmChipRx[4] = 1;
  g_stmChipRx._8_8_ = Mod_System_RxNotifyHandle;
  return;
}


