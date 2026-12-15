/* Mod_SystemTx_SetState @ 0xffffff8008bbc170/*Mod_SystemTx_SetState*/ body ffffff8008bbc170-ffffff8008bbc1af */

ulong Mod_SystemTx_SetState(ulong param_1)

{
  uint uVar1;
  
  if ((uint)bRamffffff800a2df79e != ((uint)param_1 & 0xff)) {
    bRamffffff800a2df79e = (byte)param_1;
    g_stChipTx = 1;
    uVar1 = printk((char *)0xffffff8009a327e4/*<KERN_3>"TxState = 0x%02x\n"*/,(ulong)((uint)param_1 & 0xff));
    param_1 = (ulong)uVar1;
  }
  return param_1;
}


