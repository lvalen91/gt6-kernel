/* lt9211c_status_show @ 0xffffff8008bc52d8/*lt9211c_status_show*/ body ffffff8008bc52d8-ffffff8008bc5313 */

void lt9211c_status_show(undefined8 param_1,undefined8 param_2,char *param_3)

{
  uint uVar1;
  
  uVar1 = Mod_LT9211C_ChipID_Read();
  sprintf(param_3,(char *)0xffffff80099da78c/*"%d"*/,(ulong)(uVar1 & 0xff));
  strlen(param_3);
  return;
}


