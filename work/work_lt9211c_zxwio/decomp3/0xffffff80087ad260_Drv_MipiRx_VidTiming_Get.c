/* Drv_MipiRx_VidTiming_Get @ 0xffffff80087ad260 body ffffff80087ad260-ffffff80087ad2f7 */

undefined8 Drv_MipiRx_VidTiming_Get(void)

{
  undefined8 uVar1;
  
  Drv_MipiRx_SotGet();
  Drv_MipiRx_HsSettleSet();
  Drv_MipiRx_HactGet();
  if ((uRamffffff800a2b0d6e < 400) || (uRamffffff800a2b0d70 < 400)) {
    printk((char *)0xffffff800999ffec);
    uVar1 = 0;
  }
  else {
    printk((char *)0xffffff800999ffff);
    printk((char *)0xffffff80099a000c,(ulong)uRamffffff800a2b0d70);
    printk((char *)0xffffff80099a0019,(ulong)bRamffffff800a2b0d72);
    printk((char *)0xffffff80099a0029,(ulong)bRamffffff800a2b0d73);
    uVar1 = 1;
  }
  return uVar1;
}


