/* touch_config_store @ 0xffffff80088b7688/*touch_config_store*/ body ffffff80088b7688-ffffff80088b76cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8
touch_config_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  _touch_config = *param_3 - 0x30;
  printk((char *)0xffffff80099bd366/*<KERN_3>"echo touch_config = %d,count = %ld\n"*/,(ulong)*param_3,param_4);
  return param_4;
}


