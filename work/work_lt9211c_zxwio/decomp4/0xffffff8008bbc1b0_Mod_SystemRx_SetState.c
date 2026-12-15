/* Mod_SystemRx_SetState @ 0xffffff8008bbc1b0 body ffffff8008bbc1b0-ffffff8008bbc223 */

ulong Mod_SystemRx_SetState(ulong param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = (uint)g_stmChipRx[4];
  if (uVar2 != ((uint)param_1 & 0xff)) {
    g_stmChipRx[4] = (byte)param_1;
    g_stmChipRx[0] = 1;
    uVar1 = printk((char *)0xffffff8009a327f8,(ulong)((uint)param_1 & 0xff));
    param_1 = (ulong)uVar1;
    if (g_stmChipRx[4] == 6) {
      param_1 = (*(code *)g_stmChipRx._8_8_)(1);
    }
    if (uVar2 == 6) {
      param_1 = (*(code *)g_stmChipRx._8_8_)(2);
    }
  }
  return param_1;
}


