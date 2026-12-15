/* Mod_MipiTx_Digital_Config @ 0xffffff8008bba7d8/*Mod_MipiTx_Digital_Config*/ body ffffff8008bba7d8-ffffff8008bba87b */

int Mod_MipiTx_Digital_Config(void)

{
  int iVar1;
  
  Drv_MipiTx_LaneSet(uRamffffff800a2df775);
  Drv_MipiTx_PortCopy();
  Drv_MipiTx_PortDataEnable();
  Drv_MipiTx_DPHYClkData_Set();
  Drv_MipiTx_DPHYClkMode_Sel(g_stMipiTx);
  if (cRamffffff800a2df771 == '\x01') {
    Drv_MipiTx_HalfWrClkSrc_Sel(1);
    Drv_MipiTx_DPHYCSI8Lane_En(1);
  }
  Drv_MipiTx_PortSet(uRamffffff800a2df774);
  if (cRamffffff800a2df85c == '\0') {
    Drv_MipiTx_DsiDataTypeSet(bRamffffff800a2df772);
    Drv_MipiTx_DcsAutoMode();
  }
  else {
    Drv_MipiTx_CsiDataTypeSet();
    Drv_MipiTx_CsiFrameCntSet();
  }
  iVar1 = printk((char *)0xffffff8009a321e2/*<KERN_3>"MipiTx Output Format: %s\n"*/,
                 *(undefined8 *)(&g_szStrTxFormat + (ulong)bRamffffff800a2df772 * 8));
  return iVar1;
}


