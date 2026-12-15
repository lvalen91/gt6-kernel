/* Drv_Lvds_TxVidFmt_Set @ 0xffffff8008bbe098/*Drv_Lvds_TxVidFmt_Set*/ body ffffff8008bbe098-ffffff8008bbe177 */

void Drv_Lvds_TxVidFmt_Set(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x6e);
  HDMI_WriteI2C_Byte(0x6e,uVar1 & 0xfffffff7);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x40);
  printk((char *)0xffffff8009a328f9/*<KERN_3>"Data Format: JEIDA\n"*/);
  printk((char *)0xffffff8009a32952/*<KERN_3>"ColorSpace: YUV422\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x85);
  printk((char *)0xffffff80099a01dc/*<KERN_3>"ColorDepth: 8Bit\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 4);
  printk((char *)0xffffff8009a32b12/*<KERN_3>"LvdsLaneNum: 5Lane\n"*/);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x40);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x28);
  HDMI_WriteI2C_Byte(0x68,0);
  return;
}


