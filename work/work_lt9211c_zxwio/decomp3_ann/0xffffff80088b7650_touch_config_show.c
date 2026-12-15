/* touch_config_show @ 0xffffff80088b7650/*touch_config_show*/ body ffffff80088b7650-ffffff80088b7687 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

long touch_config_show(void)

{
  printk((char *)0xffffff80099bd33a/*<KERN_3>"echo touch_config = %d touch_point =  %d\n"*/,(ulong)_touch_config,(ulong)_touch_point);
  return (long)(int)_touch_point;
}


