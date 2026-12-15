/* usb_power_show @ 0xffffff80088b77e8 body ffffff80088b77e8-ffffff80088b7833 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 usb_power_show(void)

{
  uint uVar1;
  uint uVar2;
  void *desc;
  
  uVar1 = _usb_power_gpio;
  if (_usb_power_gpio < 0x500) {
    gpio_to_desc(_usb_power_gpio);
    uVar2 = gpiod_get_raw_value_cansleep(desc);
    printk((char *)0xffffff80099bd425,(ulong)uVar1,(ulong)uVar2);
  }
  return 1;
}


