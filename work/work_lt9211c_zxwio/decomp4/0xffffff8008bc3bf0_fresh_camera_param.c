/* fresh_camera_param @ 0xffffff8008bc3bf0 body ffffff8008bc3bf0-ffffff8008bc3d33 */

int fresh_camera_param(void)

{
  int iVar1;
  
  if ((g_Lt9211cProbe & 1) == 0) {
    iVar1 = printk((char *)0xffffff8009a33a5a,0xffffff8009a33a7a,0);
  }
  else {
    Mod_LT9211C_Reset();
    if (g_mstLt9211cVideoTiming[0x1c] != 0xb) {
      Mod_SystemRx_PowerOnInit();
      Mod_SystemTx_PowerOnInit();
    }
    do {
      switch(g_mstLt9211cVideoTiming[0x1c]) {
      case 0:
        Mod_LvdsRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case 1:
        Mod_LvdsRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case 2:
        Mod_LvdsRx_Handler();
        goto code_r0xffffff8008bc3cbc;
      case 3:
        Mod_MipiRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case 4:
        Mod_MipiRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case 5:
        Mod_MipiRx_Handler();
        goto code_r0xffffff8008bc3cbc;
      case 6:
        Mod_TtlRx_Handler();
        Mod_LvdsTx_Handler();
        break;
      case 7:
      case 0xc:
        Mod_TtlRx_Handler();
        Mod_MipiTx_Handler();
        break;
      case 8:
        Mod_TtlRx_Handler();
code_r0xffffff8008bc3cbc:
        Mod_TtlTx_Handler();
        break;
      case 9:
        Mod_MipiRpt_Handler();
        goto code_r0xffffff8008bc3cd0;
      case 10:
        Mod_MipiLs_Handler();
code_r0xffffff8008bc3cd0:
        if (g_stmChipRx[4] == 6) goto LAB_ffffff8008bc3d18;
        break;
      case 0xb:
        Mod_ChipTx_PtnOut();
      default:
        goto LAB_ffffff8008bc3d18;
      }
    } while ((g_stmChipRx[4] != 6) || (cRamffffff800a2df79e != '\x05'));
LAB_ffffff8008bc3d18:
    iVar1 = printk((char *)0xffffff8009a33a8d);
  }
  return iVar1;
}


