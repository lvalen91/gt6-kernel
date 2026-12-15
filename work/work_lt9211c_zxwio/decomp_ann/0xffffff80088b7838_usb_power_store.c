/* usb_power_store @ 0xffffff80088b7838/*usb_power_store*/ body ffffff80088b7838-ffffff80088b78e3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 usb_power_store(undefined8 param_1,undefined8 param_2,char *param_3,undefined8 param_4)

{
  undefined8 uVar1;
  
  printk(0xffffff80099bd455/*<KERN_3>"usb_power_store usb_power_gpio : %d buf : %d"*/,_usb_power_gpio,*param_3);
  if (*param_3 == '1') {
    if (_usb_power_gpio < 1) {
      return param_4;
    }
    uVar1 = gpio_to_desc();
    gpiod_direction_output_raw(uVar1,1);
    uVar1 = 0xffffff80099bd49c/*<KERN_3>"set_usb_power_store 1"*/;
  }
  else if (*param_3 == '0') {
    if (_usb_power_gpio < 1) {
      return param_4;
    }
    uVar1 = gpio_to_desc();
    gpiod_direction_output_raw(uVar1,0);
    uVar1 = 0xffffff80099bd484/*<KERN_3>"set_usb_power_store 0"*/;
  }
  else {
    uVar1 = 0xffffff80099bd4b4/*<KERN_3>"set_usb_power_store value can ONLY be 0 or 1"*/;
  }
  printk(uVar1);
  return param_4;
}


