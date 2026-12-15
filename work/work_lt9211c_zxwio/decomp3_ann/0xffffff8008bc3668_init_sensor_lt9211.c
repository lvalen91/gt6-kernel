/* init_sensor_lt9211 @ 0xffffff8008bc3668/*init_sensor_lt9211*/ body ffffff8008bc3668-ffffff8008bc3697 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int init_sensor_lt9211(undefined8 param_1)

{
  int iVar1;
  
  iVar1 = printk((char *)0xffffff8009a338a0/*<KERN_3>"======init_sensor_lt9211=====\n"*/);
  _g_lt9211c_ctrl = param_1;
  return iVar1;
}


