/* Mod_MipiTx_Handler @ 0xffffff8008bbaa98/*Mod_MipiTx_Handler*/ body ffffff8008bbaa98-ffffff8008bbaad7 */

void Mod_MipiTx_Handler(void)

{
  if (2 < bRamffffff800a2df79e && cRamffffff800a2df79d == '\0') {
    Drv_MipiTx_VideoSet(0);
    Mod_SystemTx_SetState(2);
  }
  Mod_MipiTx_StateHandler();
  return;
}


