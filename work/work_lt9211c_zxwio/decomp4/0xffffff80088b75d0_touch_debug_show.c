/* touch_debug_show @ 0xffffff80088b75d0 body ffffff80088b75d0-ffffff80088b75f7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 touch_debug_show(void)

{
  printk((char *)0xffffff80099bd2fc,(ulong)_touch_debug);
  return 0;
}


