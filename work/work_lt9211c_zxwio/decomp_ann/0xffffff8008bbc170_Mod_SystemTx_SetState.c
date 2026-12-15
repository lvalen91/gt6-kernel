/* Mod_SystemTx_SetState @ 0xffffff8008bbc170/*Mod_SystemTx_SetState*/ body ffffff8008bbc170-ffffff8008bbc1af */

void Mod_SystemTx_SetState(char param_1)

{
  if (cRamffffff800a2df79e != param_1) {
    g_stChipTx = 1;
    cRamffffff800a2df79e = param_1;
    printk(0xffffff8009a327e4/*<KERN_3>"TxState = 0x%02x\n"*/,param_1);
  }
  return;
}


