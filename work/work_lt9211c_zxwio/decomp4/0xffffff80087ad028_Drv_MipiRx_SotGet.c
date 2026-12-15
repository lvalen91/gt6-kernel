/* Drv_MipiRx_SotGet @ 0xffffff80087ad028 body ffffff80087ad028-ffffff80087ad113 */

int Drv_MipiRx_SotGet(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  g_stMipiRxVidTiming_Get[9] = ReadI2C_Byte('-',0x88);
  g_stMipiRxVidTiming_Get[0xd] = ReadI2C_Byte('-',0x89);
  g_stMipiRxVidTiming_Get[10] = ReadI2C_Byte('-',0x8a);
  g_stMipiRxVidTiming_Get[0xe] = ReadI2C_Byte('-',0x8b);
  g_stMipiRxVidTiming_Get[0xb] = ReadI2C_Byte('-',0x8c);
  g_stMipiRxVidTiming_Get[0xf] = ReadI2C_Byte('-',0x8d);
  g_stMipiRxVidTiming_Get[0xc] = ReadI2C_Byte('-',0x8e);
  g_stMipiRxVidTiming_Get[0x10] = ReadI2C_Byte('-',0x8f);
  printk((char *)0xffffff800999ff94,(ulong)g_stMipiRxVidTiming_Get[9],
         (ulong)g_stMipiRxVidTiming_Get[10],(ulong)g_stMipiRxVidTiming_Get[0xb],
         (ulong)g_stMipiRxVidTiming_Get[0xc]);
  iVar1 = printk((char *)0xffffff800999ffc0,(ulong)g_stMipiRxVidTiming_Get[0xd],
                 (ulong)g_stMipiRxVidTiming_Get[0xe],(ulong)g_stMipiRxVidTiming_Get[0xf],
                 (ulong)g_stMipiRxVidTiming_Get[0x10]);
  return iVar1;
}


