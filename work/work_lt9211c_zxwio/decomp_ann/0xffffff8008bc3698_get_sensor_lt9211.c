/* get_sensor_lt9211 @ 0xffffff8008bc3698/*get_sensor_lt9211*/ body ffffff8008bc3698-ffffff8008bc36ef */

uint get_sensor_lt9211(void)

{
  undefined8 uVar1;
  uint uVar2;
  
  printk(0xffffff8009a338c1/*<KERN_3>"======get_sensor_lt9211=====\n"*/);
  uVar2 = Mod_LT9211C_ChipID_Read();
  uVar1 = 0xffffff80099ecd41/*"Supported"*/;
  if ((uVar2 & 0xff) != 1) {
    uVar1 = 0xffffff8009a33907/*"Unsupported"*/;
  }
  printk(0xffffff8009a338e1/*<KERN_3>"======get_sensor_lt9211 : %s =====\n"*/,uVar1);
  return uVar2;
}


