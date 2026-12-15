/* led_delay_show @ 0xffffff80088b76d0/*led_delay_show*/ body ffffff80088b76d0-ffffff80088b76f7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 led_delay_show(void)

{
  printk((char *)0xffffff80099bd396/*"echo led_delay = %d\n"*/,(ulong)_led_delay);
  return 0;
}


