/* zxw_io_resume @ 0xffffff80088b6bc0 body ffffff80088b6bc0-ffffff80088b6c77 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_resume(void)

{
  undefined8 uVar1;
  
  _active_state = 1;
  if (0 < _camera1_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  if (0 < _camera2_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  if (0 < _camera3_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  printk(0xffffff80099bcd74,_usb_hub_switch,1);
  if (0 < _usb_hub_switch) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  printk(0xffffff80099bcee8);
  return 0;
}


