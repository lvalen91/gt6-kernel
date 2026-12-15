/* Drv_MipiRx_VidTiming_Sel @ 0xffffff80087ad420 body ffffff80087ad420-ffffff80087ad57f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Drv_MipiRx_VidTiming_Sel(void)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  undefined8 uVar4;
  
  if ((g_stMipiRxVidTiming_Get._2_2_ == sRamffffff800a0d708e) &&
     (g_stMipiRxVidTiming_Get._4_2_ == sRamffffff800a0d7098)) {
    WriteI2C_Byte('-',0xff,0x86);
    bVar1 = ReadI2C_Byte('-','C');
    bVar2 = ReadI2C_Byte('-','D');
    bVar3 = ReadI2C_Byte('-','E');
    g_stMipiRxVidTiming_Get[8] =
         (byte)(int)(2.5e+07 / (float)((uint)bVar1 << 0x10 | (uint)bVar2 << 8 | (uint)bVar3) + 0.5);
    printk((char *)0xffffff80099a003c);
    uVar4 = 0;
    if (((int)(bRamffffff800a0d709c - 3) < (int)(uint)g_stMipiRxVidTiming_Get[8]) &&
       ((uint)g_stMipiRxVidTiming_Get[8] < bRamffffff800a0d709c + 3)) {
      g_stRxVidTiming[10] = (byte)uRamffffff800a0d7092;
      g_stRxVidTiming[0xb] = uRamffffff800a0d7092._1_1_;
      g_stRxVidTiming[0xc] = bRamffffff800a0d7094;
      g_stRxVidTiming[0xd] = bRamffffff800a0d7095;
      g_stRxVidTiming[0x12] = (undefined1)uRamffffff800a0d709a;
      g_stRxVidTiming[0x13] = uRamffffff800a0d709a._1_1_;
      g_stRxVidTiming[8] = (undefined1)uRamffffff800a0d7090;
      g_stRxVidTiming[9] = uRamffffff800a0d7090._1_1_;
      g_stRxVidTiming[0] = resolution;
      g_stRxVidTiming[1] = resolution_1;
      g_stRxVidTiming[2] = bRamffffff800a0d708a;
      g_stRxVidTiming[3] = bRamffffff800a0d708b;
      g_stRxVidTiming[4] = (byte)uRamffffff800a0d708c;
      g_stRxVidTiming[5] = uRamffffff800a0d708c._1_1_;
      g_stRxVidTiming[6] = (byte)sRamffffff800a0d708e;
      g_stRxVidTiming[7] = sRamffffff800a0d708e._1_1_;
      g_stRxVidTiming[0xe] = (byte)uRamffffff800a0d7096;
      g_stRxVidTiming[0xf] = uRamffffff800a0d7096._1_1_;
      g_stRxVidTiming[0x10] = (byte)sRamffffff800a0d7098;
      g_stRxVidTiming[0x11] = sRamffffff800a0d7098._1_1_;
      g_stRxVidTiming._20_4_ =
           ((uint)uRamffffff800a0d709a * (uint)bRamffffff800a0d709c * (uint)uRamffffff800a0d7090) /
           1000;
      Drv_MipiRx_VidTiming_Set(0);
      printk((char *)0xffffff80099a004f,(ulong)(ushort)g_stRxVidTiming._6_2_,
             (ulong)(ushort)g_stRxVidTiming._16_2_,(ulong)g_stMipiRxVidTiming_Get[8]);
      uVar4 = 1;
    }
  }
  else {
    uVar4 = 0;
  }
  return uVar4;
}


