/* Drv_MipiRx_InputSel @ 0xffffff80087ad618/*Drv_MipiRx_InputSel*/ body ffffff80087ad618-ffffff80087ad66f */

void Drv_MipiRx_InputSel(void)

{
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,4,0);
  WriteI2C_Byte(0x2d,0x21,0x46);
  printk(0xffffff80099a0088/*<KERN_3>"Mipi DSI Input\n"*/);
  return;
}


