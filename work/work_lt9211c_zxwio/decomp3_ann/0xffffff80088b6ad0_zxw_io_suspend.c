/* zxw_io_suspend @ 0xffffff80088b6ad0/*zxw_io_suspend*/ body ffffff80088b6ad0-ffffff80088b6bbb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_suspend(void)

{
  void *desc;
  void *desc_00;
  void *desc_01;
  void *desc_02;
  void *desc_03;
  void *desc_04;
  
  _active_state = 0;
  if (0 < (int)_led_blink_gpio) {
    gpio_to_desc(_led_blink_gpio);
    gpiod_set_raw_value_cansleep(desc,0);
  }
  if (0 < (int)_camera1_reset_gpio) {
    gpio_to_desc(_camera1_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_00,0);
  }
  if (0 < (int)_camera2_reset_gpio) {
    gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_01,0);
  }
  if (0 < (int)_camera3_reset_gpio) {
    gpio_to_desc(_camera3_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_02,0);
  }
  printk((char *)0xffffff80099bcd74/*<KERN_3>"set_usb_hub_switch usb_hub_switch : %d state : %d\r\n"*/,(ulong)_usb_hub_switch,0);
  if (0 < (int)_usb_hub_switch) {
    gpio_to_desc(_usb_hub_switch);
    gpiod_set_raw_value_cansleep(desc_03,0);
  }
  printk((char *)0xffffff80099bcebc/*<KERN_3>"==========zxw_io_suspend================\n"*/);
  if (0 < (int)_wakeup_status_gpio) {
    gpio_to_desc(_wakeup_status_gpio);
    gpiod_set_raw_value_cansleep(desc_04,0);
  }
  return 0;
}


