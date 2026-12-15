/* Drv_TtlTx_BtTiming_Set @ 0xffffff8008bc31b8/*Drv_TtlTx_BtTiming_Set*/ body ffffff8008bc31b8-ffffff8008bc32a7 */

void Drv_TtlTx_BtTiming_Set(void)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = (uint)uRamffffff800a2df7be + (uint)uRamffffff800a2df7bc;
  uVar2 = (uint)uRamffffff800a2df7b4 + (uint)uRamffffff800a2df7b2;
  HDMI_WriteI2C_Byte(0xb6,uRamffffff800a2df7b8._1_1_);
  HDMI_WriteI2C_Byte(0xb7,(undefined1)uRamffffff800a2df7b8);
  HDMI_WriteI2C_Byte(0xb8,uRamffffff800a2df7b6._1_1_);
  HDMI_WriteI2C_Byte(0xb9,(undefined1)uRamffffff800a2df7b6);
  HDMI_WriteI2C_Byte(0xba,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbb,uVar2);
  HDMI_WriteI2C_Byte(0xbc,uRamffffff800a2df7c0._1_1_);
  HDMI_WriteI2C_Byte(0xbd,(undefined1)uRamffffff800a2df7c0);
  HDMI_WriteI2C_Byte(0xbe,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbf,uVar1);
  printk(0xffffff8009a337d4/*<KERN_3>"hss, hact, htotal = %d %d %d\n"*/,uVar2 & 0xffff,uRamffffff800a2df7b6,uRamffffff800a2df7b8);
  printk(0xffffff8009a337f4/*<KERN_3>"vss, vact, vtotal = %d %d %d\n"*/,uVar1 & 0xffff,uRamffffff800a2df7c0,uRamffffff800a2df7c2);
  return;
}


