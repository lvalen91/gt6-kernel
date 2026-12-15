/* Mod_SystemRx_SetState @ 0xffffff8008bbc1b0/*Mod_SystemRx_SetState*/ body ffffff8008bbc1b0-ffffff8008bbc223 */

ulong Mod_SystemRx_SetState(ulong param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = (uint)bRamffffff800a2df7a4;
  if (uVar2 != ((uint)param_1 & 0xff)) {
    bRamffffff800a2df7a4 = (byte)param_1;
    g_stmChipRx = 1;
    uVar1 = printk((char *)0xffffff8009a327f8/*<KERN_3>"RxState = 0x%02x\n"*/,(ulong)((uint)param_1 & 0xff));
    param_1 = (ulong)uVar1;
    if (bRamffffff800a2df7a4 == 6) {
      param_1 = (*pcRamffffff800a2df7a8)(1);
    }
    if (uVar2 == 6) {
      param_1 = (*pcRamffffff800a2df7a8)(2);
    }
  }
  return param_1;
}


