/* Mod_MipiTx_StateJudge @ 0xffffff8008bbaa58/*Mod_MipiTx_StateJudge*/ body ffffff8008bbaa58-ffffff8008bbaa93 */

void Mod_MipiTx_StateJudge(void)

{
  if (2 < bRamffffff800a2df79e && cRamffffff800a2df79d == '\0') {
    Drv_MipiTx_VideoSet(0);
    Mod_SystemTx_SetState(2);
  }
  return;
}


