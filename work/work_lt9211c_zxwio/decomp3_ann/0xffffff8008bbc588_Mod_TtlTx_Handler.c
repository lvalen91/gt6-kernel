/* Mod_TtlTx_Handler @ 0xffffff8008bbc588/*Mod_TtlTx_Handler*/ body ffffff8008bbc588-ffffff8008bbc5bf */

void Mod_TtlTx_Handler(void)

{
  if (2 < bRamffffff800a2df79e && cRamffffff800a2df79d == '\0') {
    Mod_SystemTx_SetState(2);
  }
  Mod_TtlTx_StateHandler();
  return;
}


