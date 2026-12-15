/* Drv_TtlTxMapping_Set @ 0xffffff8008bc3180 body ffffff8008bc3180-ffffff8008bc31b3 */

int Drv_TtlTxMapping_Set(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xa9,6);
  iVar1 = printk((char *)0xffffff8009a337ae);
  return iVar1;
}


