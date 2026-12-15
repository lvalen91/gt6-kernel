/* Drv_TtlTxDig_Set @ 0xffffff8008bc32a8/*Drv_TtlTxDig_Set*/ body ffffff8008bc32a8-ffffff8008bc33cb */

void Drv_TtlTxDig_Set(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xa5,0);
  HDMI_WriteI2C_Byte(0xa8,0);
  HDMI_WriteI2C_Byte(0xa9,0);
  HDMI_WriteI2C_Byte(0xaf,0x3f);
  Drv_TtlTx_BtTiming_Set();
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 2);
  printk((char *)0xffffff8009a33814/*<KERN_3>"Sync Mode:    16Bit Embedded\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 1);
  printk((char *)0xffffff8009a33834/*<KERN_3>"Embedded Format:    BT1120\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 0x20);
  printk((char *)0xffffff8009a33852/*<KERN_3>"Vsync Polarity:    plus\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 0x10);
  printk((char *)0xffffff8009a3386d/*<KERN_3>"Hsync Polarity:    plus\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 & 0xfffffff7);
  printk((char *)0xffffff8009a32fb1/*<KERN_3>"Video Format:    P Format\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7d);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}


