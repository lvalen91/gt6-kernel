/* fresh_camera_param @ 0xffffff8008bc3bf0/*fresh_camera_param*/ body ffffff8008bc3bf0-ffffff8008bc3d33 */

int fresh_camera_param(void)

{
  int iVar1;
  
  if ((g_Lt9211cProbe & 1) == 0) {
    iVar1 = printk((char *)0xffffff8009a33a5a/*<KERN_3>"%s param : g_Lt9211cProbe=%d\n"*/,0xffffff8009a33a7a/*"fresh_camera_param"*/,0);
  }
  else {
    Mod_LT9211C_Reset();
    if (cRamffffff800a2df848 != '\v') {
      Mod_SystemRx_PowerOnInit();
      Mod_SystemTx_PowerOnInit();
    }
    do {
      switch(cRamffffff800a2df848) {
      case '\0':
        Mod_LvdsRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case '\x01':
        Mod_LvdsRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case '\x02':
        Mod_LvdsRx_Handler();
        goto code_r0xffffff8008bc3cbc/*fresh_camera_param+0xcc*/;
      case '\x03':
        Mod_MipiRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case '\x04':
        Mod_MipiRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case '\x05':
        Mod_MipiRx_Handler();
        goto code_r0xffffff8008bc3cbc/*fresh_camera_param+0xcc*/;
      case '\x06':
        Mod_TtlRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case '\a':
      case '\f':
        Mod_TtlRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case '\b':
        Mod_TtlRx_Handler();
code_r0xffffff8008bc3cbc/*fresh_camera_param+0xcc*/:
        Mod_TtlTx_Handler();
        break;
      case '\t':
        Mod_MipiRpt_Handler();
        goto code_r0xffffff8008bc3cd0/*fresh_camera_param+0xe0*/;
      case '\n':
        Mod_MipiLs_Handler();
code_r0xffffff8008bc3cd0/*fresh_camera_param+0xe0*/:
        if (cRamffffff800a2df7a4 == '\x06') goto LAB_ffffff8008bc3d18;
        break;
      case '\v':
        Mod_ChipTx_PtnOut();
      default:
        goto LAB_ffffff8008bc3d18;
      }
    } while ((cRamffffff800a2df7a4 != '\x06') || (cRamffffff800a2df79e != '\x05'));
LAB_ffffff8008bc3d18:
    iVar1 = printk((char *)0xffffff8009a33a8d/*<KERN_3>"======fresh_camera_param end.=====\n"*/);
  }
  return iVar1;
}


