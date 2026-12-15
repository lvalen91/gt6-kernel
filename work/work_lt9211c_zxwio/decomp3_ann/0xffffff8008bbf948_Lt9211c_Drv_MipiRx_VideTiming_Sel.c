/* Lt9211c_Drv_MipiRx_VideTiming_Sel @ 0xffffff8008bbf948/*Lt9211c_Drv_MipiRx_VideTiming_Sel*/ body ffffff8008bbf948-ffffff8008bbfa8b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Lt9211c_Drv_MipiRx_VideTiming_Sel(ulong param_1)

{
  byte bVar1;
  ushort uVar2;
  ushort uVar3;
  uint uVar4;
  undefined2 *puVar5;
  long lVar6;
  
  lVar6 = 0;
  puVar5 = (undefined2 *)0xffffff80095ff348/*"!"*/;
  do {
    uVar3 = uRamffffff800a2df800;
    uVar2 = uRamffffff800a2df7fe;
    if ((uRamffffff800a2df7fe == puVar5[-2]) && (uRamffffff800a2df800 == puVar5[3])) {
      bRamffffff800a2df804 = Drv_VideChk_FrmRt_Get(param_1);
      uVar4 = printk((char *)0xffffff8009a32c9b/*<KERN_3>"FrameRate = %d\n"*/,(ulong)bRamffffff800a2df804);
      param_1 = (ulong)uVar4;
      bVar1 = *(byte *)(puVar5 + 5);
      if (((int)(bVar1 - 3) < (int)(uint)bRamffffff800a2df804) &&
         ((uint)bRamffffff800a2df804 < bVar1 + 3)) {
        uRamffffff800a2df7de = puVar5[4];
        uRamffffff800a2df7d8 = puVar5[1];
        uRamffffff800a2df7d6 = *puVar5;
        uRamffffff800a2df7d4 = puVar5[-1];
        uRamffffff800a2df7da = puVar5[2];
        uRamffffff800a2df7ce = puVar5[-4];
        _g_stmRxVidTiming = puVar5[-5];
        uRamffffff800a2df7d0 = puVar5[-3];
        uRamffffff800a2df7dc = uVar3;
        uRamffffff800a2df7d2 = uVar2;
        uRamffffff800a2df7e0 =
             ((uint)uRamffffff800a2df7de * (uint)bVar1 * (uint)uRamffffff800a2df7d4) / 1000;
        Lt9211c_Drv_MipiRx_VideTiming_Set();
        printk((char *)0xffffff8009a32cad/*<KERN_3>"Video Timing Set %dx%d_%d\n"*/,(ulong)uRamffffff800a2df7d2,(ulong)uRamffffff800a2df7dc,
               (ulong)bRamffffff800a2df804);
        return 1;
      }
    }
    lVar6 = lVar6 + 1;
    puVar5 = puVar5 + 0xb;
    if (lVar6 == 0x17) {
      return 0;
    }
  } while( true );
}


