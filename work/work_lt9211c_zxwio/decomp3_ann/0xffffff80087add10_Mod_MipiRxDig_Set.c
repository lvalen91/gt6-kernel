/* Mod_MipiRxDig_Set @ 0xffffff80087add10/*Mod_MipiRxDig_Set*/ body ffffff80087add10-ffffff80087add6b */

void Mod_MipiRxDig_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\x04','\0');
  WriteI2C_Byte('-','!','F');
  iVar1 = printk((char *)0xffffff80099a0088/*<KERN_3>"Mipi DSI Input\n"*/);
  Drv_MipiRx_LaneSet(iVar1);
  return;
}


