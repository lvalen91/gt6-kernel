/* get_sensor_lt9211 @ 0xffffff8008bc3698/*get_sensor_lt9211*/ body ffffff8008bc3698-ffffff8008bc36ef */

uint get_sensor_lt9211(void)

{
  undefined8 uVar1;
  int iVar2;
  uint uVar3;
  
  iVar2 = printk((char *)0xffffff8009a338c1/*<KERN_3>"======get_sensor_lt9211=====\n"*/);
  uVar3 = Mod_LT9211C_ChipID_Read(iVar2);
  uVar1 = 0xffffff80099ecd41/*"Supported"*/;
  if ((uVar3 & 0xff) != 1) {
    uVar1 = 0xffffff8009a33907/*"Unsupported"*/;
  }
  printk((char *)0xffffff8009a338e1/*<KERN_3>"======get_sensor_lt9211 : %s =====\n"*/,uVar1);
  return uVar3;
}


