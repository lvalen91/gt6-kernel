/* Lt9211c_Drv_MipiRx_Input_Sel @ 0xffffff8008bbfc00/*Lt9211c_Drv_MipiRx_Input_Sel*/ body ffffff8008bbfc00-ffffff8008bbfc3f */

int Lt9211c_Drv_MipiRx_Input_Sel(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(4,0);
  HDMI_WriteI2C_Byte(0x21,0x46);
  iVar1 = printk((char *)0xffffff80099a0088/*<KERN_3>"Mipi DSI Input\n"*/);
  return iVar1;
}


