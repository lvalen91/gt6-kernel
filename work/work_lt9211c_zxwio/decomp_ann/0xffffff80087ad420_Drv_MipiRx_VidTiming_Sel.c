/* Drv_MipiRx_VidTiming_Sel @ 0xffffff80087ad420/*Drv_MipiRx_VidTiming_Sel*/ body ffffff80087ad420-ffffff80087ad57f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Drv_MipiRx_VidTiming_Sel(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  undefined8 uVar4;
  
  if ((sRamffffff800a2b0d6e == uRamffffff800a0d708c._2_2_) &&
     (sRamffffff800a2b0d70 == uRamffffff800a0d7096._2_2_)) {
    WriteI2C_Byte(0x2d,0xff,0x86);
    uVar1 = ReadI2C_Byte(0x2d,0x43);
    uVar2 = ReadI2C_Byte(0x2d,0x44);
    uVar3 = ReadI2C_Byte(0x2d,0x45);
    bRamffffff800a2b0d74 =
         (byte)(int)(2.5e+07 / (float)((uVar1 & 0xff) << 0x10 | (uVar2 & 0xff) << 8 | uVar3 & 0xff)
                    + 0.5);
    printk(0xffffff80099a003c/*<KERN_3>"FrameRate = %bd\n"*/);
    uVar4 = 0;
    if (((int)(bRamffffff800a0d709c - 3) < (int)(uint)bRamffffff800a2b0d74) &&
       ((uint)bRamffffff800a2b0d74 < bRamffffff800a0d709c + 3)) {
      uRamffffff800a2b0d5a = uRamffffff800a0d7092;
      uRamffffff800a2b0d62 = uRamffffff800a0d709a;
      uRamffffff800a2b0d58 = uRamffffff800a0d7090;
      _g_stRxVidTiming = _resolution;
      uRamffffff800a2b0d54 = uRamffffff800a0d708c;
      uRamffffff800a2b0d5e = uRamffffff800a0d7096;
      uRamffffff800a2b0d64 =
           ((uint)uRamffffff800a0d709a * (uint)bRamffffff800a0d709c * (uint)uRamffffff800a0d7090) /
           1000;
      Drv_MipiRx_VidTiming_Set(0);
      printk(0xffffff80099a004f/*<KERN_3>"Video Timing Set %dx%d_%bd\n"*/,uRamffffff800a2b0d54._2_2_,uRamffffff800a2b0d5e._2_2_,
             bRamffffff800a2b0d74);
      uVar4 = 1;
    }
  }
  else {
    uVar4 = 0;
  }
  return uVar4;
}


