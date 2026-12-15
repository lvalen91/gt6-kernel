/* zxw_io_suspend @ 0xffffff80088b6ad0 body ffffff80088b6ad0-ffffff80088b6bbb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_suspend(void)

{
  undefined8 uVar1;
  
  _active_state = 0;
  if (0 < _led_blink_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  if (0 < _camera1_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  if (0 < _camera2_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  if (0 < _camera3_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  printk(0xffffff80099bcd74,_usb_hub_switch,0);
  if (0 < _usb_hub_switch) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  printk(0xffffff80099bcebc);
  if (0 < _wakeup_status_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  return 0;
}


