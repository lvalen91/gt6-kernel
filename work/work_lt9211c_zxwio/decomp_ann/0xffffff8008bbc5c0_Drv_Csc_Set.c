/* Drv_Csc_Set @ 0xffffff8008bbc5c0/*Drv_Csc_Set*/ body ffffff8008bbc5c0-ffffff8008bbc6eb */

void Drv_Csc_Set(void)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  
  if ((cRamffffff800a2df84d == '\0') && (cRamffffff800a2df860 == '\x01')) {
    uVar1 = 0;
    uVar3 = 0x40;
    uVar2 = 0x10;
    uVar4 = 0xffffff8009a3280c/*<KERN_3>"Csc Set:    RGB to YUV422\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\x01') && (cRamffffff800a2df860 == '\0')) {
    uVar2 = 0;
    uVar1 = 0x10;
    uVar3 = 4;
    uVar4 = 0xffffff8009a32829/*<KERN_3>"Csc Set:    YUV422 to RGB\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\x01') && (cRamffffff800a2df860 == '\a')) {
    uVar2 = 0;
    uVar1 = 0x10;
    uVar3 = 4;
    uVar4 = 0xffffff8009a32846/*<KERN_3>"Csc Set:    YUV422 to YUV444\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\a') && (cRamffffff800a2df860 == '\0')) {
    uVar2 = 0;
    uVar3 = 0;
    uVar1 = 0x10;
    uVar4 = 0xffffff8009a32866/*<KERN_3>"Csc Set:    YUV444 to RGB\n"*/;
  }
  else {
    if (cRamffffff800a2df84d != '\a') {
      return;
    }
    if (cRamffffff800a2df860 != '\x01') {
      return;
    }
    uVar2 = 0;
    uVar1 = 0;
    uVar3 = 0x40;
    uVar4 = 0xffffff8009a32883/*<KERN_3>"Csc Set:    YUV444 to YUV422\n"*/;
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,uVar2);
  HDMI_WriteI2C_Byte(0x86,uVar3);
  HDMI_WriteI2C_Byte(0x87,uVar1);
  printk(uVar4);
  return;
}


