/* Mod_MipiTx_ParaSet @ 0xffffff8008bba500/*Mod_MipiTx_ParaSet*/ body ffffff8008bba500-ffffff8008bba5f7 */

ulong Mod_MipiTx_ParaSet(void)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  
  uRamffffff800a2df774 = 1;
  uVar1 = 0xffffff8009a321a5/*"ENABLED"*/;
  if (cRamffffff800a2df85e != '\x01') {
    uVar1 = 0xffffff8009936039/*"DISABLED"*/;
  }
  uRamffffff800a2df772 = uRamffffff800a2df861;
  bRamffffff800a2df775 = bRamffffff800a2df846;
  g_stMipiTx = cRamffffff800a2df85e;
  printk((char *)0xffffff8009a3218c/*<KERN_3>"burst:%s, TxFormat:%d\n"*/,uVar1);
  bRamffffff800a2df773 = 0x12;
  switch(uRamffffff800a2df772) {
  case 0:
    break;
  default:
    bRamffffff800a2df773 = 0x18;
    break;
  case 2:
  case 6:
    bRamffffff800a2df773 = 0x10;
    break;
  case 4:
  case 0xb:
    bRamffffff800a2df773 = 0x1e;
    break;
  case 5:
    bRamffffff800a2df773 = 0x24;
    break;
  case 8:
    bRamffffff800a2df773 = 0x14;
  }
  uVar3 = Drv_MipiTx_GetMipiInClk(&g_stMipiTx);
  uVar2 = 0;
  if (bRamffffff800a2df775 != 0) {
    uVar2 = (iRamffffff800a2df77c * (uint)bRamffffff800a2df773 * 2) / (uint)bRamffffff800a2df775;
  }
  if (2700000 < uVar2) {
    uVar2 = printk((char *)0xffffff8009a321ad/*<KERN_3>"Over Maximum MIPITX Datarate\n"*/);
    uVar3 = (ulong)uVar2;
  }
  return uVar3;
}


