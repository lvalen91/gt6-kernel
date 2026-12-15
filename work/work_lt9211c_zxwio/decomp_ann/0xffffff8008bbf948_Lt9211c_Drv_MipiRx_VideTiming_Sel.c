/* Lt9211c_Drv_MipiRx_VideTiming_Sel @ 0xffffff8008bbf948/*Lt9211c_Drv_MipiRx_VideTiming_Sel*/ body ffffff8008bbf948-ffffff8008bbfa8b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Lt9211c_Drv_MipiRx_VideTiming_Sel(void)

{
  byte bVar1;
  short sVar2;
  short sVar3;
  undefined2 *puVar4;
  long lVar5;
  
  lVar5 = 0;
  puVar4 = (undefined2 *)0xffffff80095ff348/*"!"*/;
  do {
    sVar3 = sRamffffff800a2df800;
    sVar2 = sRamffffff800a2df7fe;
    if ((sRamffffff800a2df7fe == puVar4[-2]) && (sRamffffff800a2df800 == puVar4[3])) {
      bRamffffff800a2df804 = Drv_VideChk_FrmRt_Get();
      printk(0xffffff8009a32c9b/*<KERN_3>"FrameRate = %d\n"*/,bRamffffff800a2df804);
      bVar1 = *(byte *)(puVar4 + 5);
      if (((int)(bVar1 - 3) < (int)(uint)bRamffffff800a2df804) &&
         ((uint)bRamffffff800a2df804 < bVar1 + 3)) {
        uRamffffff800a2df7de = puVar4[4];
        uRamffffff800a2df7d8 = puVar4[1];
        uRamffffff800a2df7d6 = *puVar4;
        uRamffffff800a2df7d4 = puVar4[-1];
        uRamffffff800a2df7da = puVar4[2];
        uRamffffff800a2df7ce = puVar4[-4];
        _g_stmRxVidTiming = puVar4[-5];
        uRamffffff800a2df7d0 = puVar4[-3];
        sRamffffff800a2df7dc = sVar3;
        sRamffffff800a2df7d2 = sVar2;
        uRamffffff800a2df7e0 =
             ((uint)uRamffffff800a2df7de * (uint)bVar1 * (uint)uRamffffff800a2df7d4) / 1000;
        Lt9211c_Drv_MipiRx_VideTiming_Set();
        printk(0xffffff8009a32cad/*<KERN_3>"Video Timing Set %dx%d_%d\n"*/,sRamffffff800a2df7d2,sRamffffff800a2df7dc,bRamffffff800a2df804);
        return 1;
      }
    }
    lVar5 = lVar5 + 1;
    puVar4 = puVar4 + 0xb;
    if (lVar5 == 0x17) {
      return 0;
    }
  } while( true );
}


