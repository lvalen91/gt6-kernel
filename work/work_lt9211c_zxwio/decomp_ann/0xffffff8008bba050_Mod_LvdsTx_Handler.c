/* Mod_LvdsTx_Handler @ 0xffffff8008bba050/*Mod_LvdsTx_Handler*/ body ffffff8008bba050-ffffff8008bba087 */

void Mod_LvdsTx_Handler(void)

{
  if (2 < bRamffffff800a2df79e && cRamffffff800a2df79d == '\0') {
    Mod_SystemTx_SetState(2);
  }
  Mod_LvdsTx_StateHandler();
  return;
}


