/* Drv_MipiTx_VideoSet @ 0xffffff8008bc0020/*Drv_MipiTx_VideoSet*/ body ffffff8008bc0020-ffffff8008bc00d3 */

int Drv_MipiTx_VideoSet(char param_1)

{
  char cVar1;
  uint uVar2;
  int iVar3;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  cVar1 = cRamffffff800a2df85c;
  if (param_1 == '\x01') {
    uVar2 = HDMI_ReadI2C_Byte(0x89);
    if (cVar1 == '\0') {
      HDMI_WriteI2C_Byte(0x89,uVar2 | 0x10);
      fmt = (char *)0xffffff8009a32d5a/*<KERN_3>"Enable Mipi DSI Out\n"*/;
    }
    else {
      HDMI_WriteI2C_Byte(0x89,uVar2 | 0x20);
      fmt = (char *)0xffffff8009a32d71/*<KERN_3>"Enable Mipi CSI Out\n"*/;
    }
  }
  else {
    uVar2 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,uVar2 & 0xffffffcf);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0xbf);
    fmt = (char *)0xffffff8009a32d88/*<KERN_3>"Disable Mipi CSI Out\n"*/;
  }
  iVar3 = printk(fmt);
  return iVar3;
}


