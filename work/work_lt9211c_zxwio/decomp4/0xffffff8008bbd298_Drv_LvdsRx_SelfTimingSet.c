/* Drv_LvdsRx_SelfTimingSet @ 0xffffff8008bbd298 body ffffff8008bbd298-ffffff8008bbd387 */

int Drv_LvdsRx_SelfTimingSet(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  HDMI_WriteI2C_Byte(0x20,g_stLvdsRxVidTiming[1]);
  HDMI_WriteI2C_Byte(0x21,g_stLvdsRxVidTiming[0]);
  HDMI_WriteI2C_Byte(0x22,g_stLvdsRxVidTiming[3]);
  HDMI_WriteI2C_Byte(0x23,g_stLvdsRxVidTiming[2]);
  HDMI_WriteI2C_Byte(0x24,g_stLvdsRxVidTiming[9]);
  HDMI_WriteI2C_Byte(0x25,g_stLvdsRxVidTiming[8]);
  HDMI_WriteI2C_Byte(0x26,g_stLvdsRxVidTiming[0xb]);
  HDMI_WriteI2C_Byte(0x27,g_stLvdsRxVidTiming[10]);
  HDMI_WriteI2C_Byte(0x28,g_stLvdsRxVidTiming[0xd]);
  HDMI_WriteI2C_Byte(0x29,g_stLvdsRxVidTiming[0xc]);
  printk((char *)0xffffff8009a32a40);
  printk((char *)0xffffff8009a3245c,(ulong)(ushort)g_stLvdsRxVidTiming._0_2_,
         (ulong)(ushort)g_stLvdsRxVidTiming._2_2_,(ulong)(ushort)g_stLvdsRxVidTiming._4_2_,
         (ulong)(ushort)g_stLvdsRxVidTiming._6_2_,(ulong)(ushort)g_stLvdsRxVidTiming._8_2_);
  iVar1 = printk((char *)0xffffff8009a3248b,(ulong)(ushort)g_stLvdsRxVidTiming._10_2_,
                 (ulong)(ushort)g_stLvdsRxVidTiming._12_2_,(ulong)(ushort)g_stLvdsRxVidTiming._14_2_
                 ,(ulong)(ushort)g_stLvdsRxVidTiming._16_2_,
                 (ulong)(ushort)g_stLvdsRxVidTiming._18_2_);
  return iVar1;
}


