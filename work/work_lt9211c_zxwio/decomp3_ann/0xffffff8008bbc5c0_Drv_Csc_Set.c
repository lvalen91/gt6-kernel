/* Drv_Csc_Set @ 0xffffff8008bbc5c0/*Drv_Csc_Set*/ body ffffff8008bbc5c0-ffffff8008bbc6eb */

ulong Drv_Csc_Set(ulong param_1)

{
  uint uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  char *fmt;
  
  if ((cRamffffff800a2df84d == '\0') && (cRamffffff800a2df860 == '\x01')) {
    uVar2 = 0;
    uVar4 = 0x40;
    uVar3 = 0x10;
    fmt = (char *)0xffffff8009a3280c/*<KERN_3>"Csc Set:    RGB to YUV422\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\x01') && (cRamffffff800a2df860 == '\0')) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = (char *)0xffffff8009a32829/*<KERN_3>"Csc Set:    YUV422 to RGB\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\x01') && (cRamffffff800a2df860 == '\a')) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = (char *)0xffffff8009a32846/*<KERN_3>"Csc Set:    YUV422 to YUV444\n"*/;
  }
  else if ((cRamffffff800a2df84d == '\a') && (cRamffffff800a2df860 == '\0')) {
    uVar3 = 0;
    uVar4 = 0;
    uVar2 = 0x10;
    fmt = (char *)0xffffff8009a32866/*<KERN_3>"Csc Set:    YUV444 to RGB\n"*/;
  }
  else {
    if (cRamffffff800a2df84d != '\a') {
      return param_1;
    }
    if (cRamffffff800a2df860 != '\x01') {
      return param_1;
    }
    uVar3 = 0;
    uVar2 = 0;
    uVar4 = 0x40;
    fmt = (char *)0xffffff8009a32883/*<KERN_3>"Csc Set:    YUV444 to YUV422\n"*/;
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,uVar3);
  HDMI_WriteI2C_Byte(0x86,uVar4);
  HDMI_WriteI2C_Byte(0x87,uVar2);
  uVar1 = printk(fmt);
  return (ulong)uVar1;
}


