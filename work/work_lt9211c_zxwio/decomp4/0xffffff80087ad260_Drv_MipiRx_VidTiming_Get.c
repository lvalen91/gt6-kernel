/* Drv_MipiRx_VidTiming_Get @ 0xffffff80087ad260 body ffffff80087ad260-ffffff80087ad2f7 */

undefined8 Drv_MipiRx_VidTiming_Get(void)

{
  undefined8 uVar1;
  
  Drv_MipiRx_SotGet();
  Drv_MipiRx_HsSettleSet();
  Drv_MipiRx_HactGet();
  if (((ushort)g_stMipiRxVidTiming_Get._2_2_ < 400) || ((ushort)g_stMipiRxVidTiming_Get._4_2_ < 400)
     ) {
    printk((char *)0xffffff800999ffec);
    uVar1 = 0;
  }
  else {
    printk((char *)0xffffff800999ffff);
    printk((char *)0xffffff80099a000c,(ulong)(ushort)g_stMipiRxVidTiming_Get._4_2_);
    printk((char *)0xffffff80099a0019,(ulong)g_stMipiRxVidTiming_Get[6]);
    printk((char *)0xffffff80099a0029,(ulong)g_stMipiRxVidTiming_Get[7]);
    uVar1 = 1;
  }
  return uVar1;
}


