/* usb_power_store @ 0xffffff80088b7838 body ffffff80088b7838-ffffff80088b78e3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 usb_power_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  void *desc;
  char *fmt;
  void *desc_00;
  
  printk((char *)0xffffff80099bd455,(ulong)_usb_power_gpio,(ulong)*param_3);
  if (*param_3 == 0x31) {
    if ((int)_usb_power_gpio < 1) {
      return param_4;
    }
    gpio_to_desc(_usb_power_gpio);
    gpiod_direction_output_raw(desc_00,1);
    fmt = (char *)0xffffff80099bd49c;
  }
  else if (*param_3 == 0x30) {
    if ((int)_usb_power_gpio < 1) {
      return param_4;
    }
    gpio_to_desc(_usb_power_gpio);
    gpiod_direction_output_raw(desc,0);
    fmt = (char *)0xffffff80099bd484;
  }
  else {
    fmt = (char *)0xffffff80099bd4b4;
  }
  printk(fmt);
  return param_4;
}


