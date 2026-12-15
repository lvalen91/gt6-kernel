/* Drv_MipiRx_InputSel @ 0xffffff80087ad618/*Drv_MipiRx_InputSel*/ body ffffff80087ad618-ffffff80087ad66f */

int Drv_MipiRx_InputSel(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\x04','\0');
  WriteI2C_Byte('-','!','F');
  iVar1 = printk((char *)0xffffff80099a0088/*<KERN_3>"Mipi DSI Input\n"*/);
  return iVar1;
}


