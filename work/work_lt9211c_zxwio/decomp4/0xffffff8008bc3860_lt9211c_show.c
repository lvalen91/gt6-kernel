/* lt9211c_show @ 0xffffff8008bc3860 body ffffff8008bc3860-ffffff8008bc39ab */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void lt9211c_show(undefined8 param_1,undefined8 param_2,char *param_3)

{
  byte bVar1;
  int iVar2;
  
  if (_signal_overflow_value == 0) {
    bVar1 = 1;
    if ((g_mstLt9211cVideoTiming[0x1c] < 0xd) &&
       ((1 << (ulong)(g_mstLt9211cVideoTiming[0x1c] & 0x1f) & 0x11c0U) != 0)) {
      bVar1 = Mod_LT9211C_TtlRx_VidChk();
    }
    signal_signal = bVar1;
    if (g_mstLt9211cVideoTiming[0x1c] == 0xc) {
      if (TtlRx_VidChk != '\0') {
        TtlRx_VidChk = '\0';
        printk((char *)0xffffff8009a3396c,0xffffff8009a33975);
        is_first_init = 0;
        iVar2 = printk((char *)0xffffff8009a33a1e);
        fresh_camera_param(iVar2);
      }
      if (TtlTx_VidChk == '\0') goto LAB_ffffff8008bc3980;
      TtlTx_VidChk = '\0';
    }
    else {
      if ((g_mstLt9211cVideoTiming[0x1c] != 7) ||
         (TtlRx_Deflection_VidChk == '\0' && TtlRx_VidChk == '\0')) goto LAB_ffffff8008bc3980;
      TtlRx_VidChk = '\0';
      TtlRx_Deflection_VidChk = '\0';
    }
    printk((char *)0xffffff8009a3396c,0xffffff8009a33975);
    is_first_init = 0;
    iVar2 = printk((char *)0xffffff8009a33a1e);
    fresh_camera_param(iVar2);
  }
  else {
    printk((char *)0xffffff8009a339ed);
    _signal_overflow_value = 0;
    signal_signal = 0x66;
  }
LAB_ffffff8008bc3980:
  sprintf(param_3,(char *)0xffffff8009ad0153,(ulong)signal_signal);
  strlen(param_3);
  return;
}


