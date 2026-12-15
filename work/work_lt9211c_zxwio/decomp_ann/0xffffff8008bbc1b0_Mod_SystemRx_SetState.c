/* Mod_SystemRx_SetState @ 0xffffff8008bbc1b0/*Mod_SystemRx_SetState*/ body ffffff8008bbc1b0-ffffff8008bbc223 */

void Mod_SystemRx_SetState(char param_1)

{
  char cVar1;
  
  cVar1 = cRamffffff800a2df7a4;
  if (cRamffffff800a2df7a4 != param_1) {
    g_stmChipRx = 1;
    cRamffffff800a2df7a4 = param_1;
    printk(0xffffff8009a327f8/*<KERN_3>"RxState = 0x%02x\n"*/,param_1);
    if (cRamffffff800a2df7a4 == '\x06') {
      (*pcRamffffff800a2df7a8)(1);
    }
    if (cVar1 == '\x06') {
      (*pcRamffffff800a2df7a8)(2);
    }
  }
  return;
}


