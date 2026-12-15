/* touch_debug_show @ 0xffffff80088b75d0/*touch_debug_show*/ body ffffff80088b75d0-ffffff80088b75f7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 touch_debug_show(void)

{
  printk(0xffffff80099bd2fc/*<KERN_3>"echo touch_debug = %d\n"*/,_touch_debug);
  return 0;
}


