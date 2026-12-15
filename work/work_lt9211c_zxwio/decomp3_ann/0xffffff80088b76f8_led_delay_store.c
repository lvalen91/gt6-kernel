/* led_delay_store @ 0xffffff80088b76f8/*led_delay_store*/ body ffffff80088b76f8-ffffff80088b7753 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 led_delay_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  _led_delay = 1000;
  if (*param_3 - 0x30 < 10) {
    _led_delay = (uint)*param_3 * 100 + -0x12c0;
  }
  printk((char *)0xffffff80099bd3ab/*"echo touch_type = %d,count = %ld\n"*/,(ulong)*param_3,param_4);
  return param_4;
}


