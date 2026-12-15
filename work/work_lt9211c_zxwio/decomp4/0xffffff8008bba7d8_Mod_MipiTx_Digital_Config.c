/* Mod_MipiTx_Digital_Config @ 0xffffff8008bba7d8 body ffffff8008bba7d8-ffffff8008bba87b */

int Mod_MipiTx_Digital_Config(void)

{
  int iVar1;
  
  Drv_MipiTx_LaneSet(g_stMipiTx[5]);
  Drv_MipiTx_PortCopy();
  Drv_MipiTx_PortDataEnable();
  Drv_MipiTx_DPHYClkData_Set();
  Drv_MipiTx_DPHYClkMode_Sel(g_stMipiTx[0]);
  if (g_stMipiTx[1] == 1) {
    Drv_MipiTx_HalfWrClkSrc_Sel(1);
    Drv_MipiTx_DPHYCSI8Lane_En(1);
  }
  Drv_MipiTx_PortSet(g_stMipiTx[4]);
  if (g_mstLt9211cVideoTiming[0x30] == 0) {
    Drv_MipiTx_DsiDataTypeSet(g_stMipiTx[2]);
    Drv_MipiTx_DcsAutoMode();
  }
  else {
    Drv_MipiTx_CsiDataTypeSet();
    Drv_MipiTx_CsiFrameCntSet();
  }
  iVar1 = printk((char *)0xffffff8009a321e2,
                 *(undefined8 *)(&g_szStrTxFormat + (ulong)g_stMipiTx[2] * 8));
  return iVar1;
}


