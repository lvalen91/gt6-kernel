/* Drv_TtlRxDig_Set @ 0xffffff8008bc17f0/*Drv_TtlRxDig_Set*/ body ffffff8008bc17f0-ffffff8008bc19ff */

void Drv_TtlRxDig_Set(void)

{
  char cVar1;
  uint uVar2;
  undefined4 uVar3;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xc1,0);
  HDMI_WriteI2C_Byte(0xc4,0);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xc6,0);
  uVar3 = 0x37;
  if (cRamffffff800a2df845 != '\x01' || cRamffffff800a2df844 != '\x01') {
    uVar3 = 7;
  }
  HDMI_WriteI2C_Byte(199,uVar3);
  HDMI_WriteI2C_Byte(200,4);
  HDMI_WriteI2C_Byte(0xe8,0);
  if (cRamffffff800a2df84e == '\x01') {
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 0x28);
    printk((char *)0xffffff8009a32f7a/*<KERN_3>"Sync Mode:    Embedded\n"*/);
    cVar1 = cRamffffff800a2df84c;
    uVar2 = HDMI_ReadI2C_Byte(200);
    if (cVar1 == '\x01') {
      HDMI_WriteI2C_Byte(200,uVar2 | 0xffffff80);
      uVar2 = HDMI_ReadI2C_Byte(200);
      uVar2 = uVar2 | 0x10;
      fmt = (char *)0xffffff8009a32f94/*<KERN_3>"Video Format:    I Format\n"*/;
    }
    else {
      uVar2 = uVar2 & 0x7f;
      fmt = (char *)0xffffff8009a32fb1/*<KERN_3>"Video Format:    P Format\n"*/;
    }
    HDMI_WriteI2C_Byte(200,uVar2);
    printk(fmt);
    if (TTLRX_HALF_BIT_MODE == '\x01') {
      uVar2 = HDMI_ReadI2C_Byte(200);
      HDMI_WriteI2C_Byte(200,uVar2 | 0x40);
    }
  }
  if ((TTLRX_DATARATE_MODE == '\x01') && (TTLRX_HALF_WIDTH_MODE == '\x01')) {
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 | 0xffffff80);
    uVar2 = HDMI_ReadI2C_Byte(0xc0);
    HDMI_WriteI2C_Byte(0xc0,uVar2 | 8);
    printk((char *)0xffffff8009a32fce/*<KERN_3>"DDR Half Width Mode:    Enable\n"*/);
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 & 0xffffffbf);
    printk((char *)0xffffff8009a32ff0/*<KERN_3>"DDR Trans Mode:    Low 12Bit First\n"*/);
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 | 0xd);
    printk((char *)0xffffff8009a33016/*<KERN_3>"DDR Input Mode:    12Bit Mode\n"*/);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7e);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}


