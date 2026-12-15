/* touch_debug_store @ 0xffffff80088b75f8/*touch_debug_store*/ body ffffff80088b75f8-ffffff80088b764b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 touch_debug_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  uint uVar1;
  
  uVar1 = 0;
  if (*param_3 - 0x30 < 10) {
    uVar1 = *param_3 - 0x30;
  }
  if (uVar1 != 9) {
    _touch_debug = uVar1;
    printk((char *)0xffffff80099bd315/*<KERN_3>"echo touch_debug = %d,count = %ld\n"*/,(ulong)*param_3,param_4);
  }
  return param_4;
}


