/* set_usb_hub_switch @ 0xffffff80088b5838/*set_usb_hub_switch*/ body ffffff80088b5838-ffffff80088b5883 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void set_usb_hub_switch(undefined4 param_1)

{
  undefined8 uVar1;
  
  printk(0xffffff80099bcd74/*<KERN_3>"set_usb_hub_switch usb_hub_switch : %d state : %d\r\n"*/,_usb_hub_switch,param_1);
  if (0 < _usb_hub_switch) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,param_1);
  }
  return;
}


