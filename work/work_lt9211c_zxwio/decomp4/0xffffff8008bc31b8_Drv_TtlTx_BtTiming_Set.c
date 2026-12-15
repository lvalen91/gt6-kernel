/* Drv_TtlTx_BtTiming_Set @ 0xffffff8008bc31b8 body ffffff8008bc31b8-ffffff8008bc32a7 */

int Drv_TtlTx_BtTiming_Set(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  
  uVar1 = (uint)(ushort)g_stmVidChk._14_2_ + (uint)(ushort)g_stmVidChk._12_2_;
  uVar2 = (uint)(ushort)g_stmVidChk._4_2_ + (uint)(ushort)g_stmVidChk._2_2_;
  HDMI_WriteI2C_Byte(0xb6,g_stmVidChk[9]);
  HDMI_WriteI2C_Byte(0xb7,g_stmVidChk[8]);
  HDMI_WriteI2C_Byte(0xb8,g_stmVidChk[7]);
  HDMI_WriteI2C_Byte(0xb9,g_stmVidChk[6]);
  HDMI_WriteI2C_Byte(0xba,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbb,uVar2);
  HDMI_WriteI2C_Byte(0xbc,g_stmVidChk[0x11]);
  HDMI_WriteI2C_Byte(0xbd,g_stmVidChk[0x10]);
  HDMI_WriteI2C_Byte(0xbe,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbf,uVar1);
  printk((char *)0xffffff8009a337d4,(ulong)(uVar2 & 0xffff),(ulong)(ushort)g_stmVidChk._6_2_,
         (ulong)(ushort)g_stmVidChk._8_2_);
  iVar3 = printk((char *)0xffffff8009a337f4,(ulong)(uVar1 & 0xffff),
                 (ulong)(ushort)g_stmVidChk._16_2_,(ulong)(ushort)g_stmVidChk._18_2_);
  return iVar3;
}


