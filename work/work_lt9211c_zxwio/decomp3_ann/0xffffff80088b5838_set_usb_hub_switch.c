/* set_usb_hub_switch @ 0xffffff80088b5838/*set_usb_hub_switch*/ body ffffff80088b5838-ffffff80088b5883 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void set_usb_hub_switch(uint param_1)

{
  void *desc;
  
  printk((char *)0xffffff80099bcd74/*<KERN_3>"set_usb_hub_switch usb_hub_switch : %d state : %d\r\n"*/,(ulong)_usb_hub_switch,(ulong)param_1);
  if (0 < (int)_usb_hub_switch) {
    gpio_to_desc(_usb_hub_switch);
    gpiod_set_raw_value_cansleep(desc,param_1);
  }
  return;
}


