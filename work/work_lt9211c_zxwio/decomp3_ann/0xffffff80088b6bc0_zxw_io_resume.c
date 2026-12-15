/* zxw_io_resume @ 0xffffff80088b6bc0/*zxw_io_resume*/ body ffffff80088b6bc0-ffffff80088b6c77 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_resume(void)

{
  void *desc;
  void *desc_00;
  void *desc_01;
  void *desc_02;
  
  _active_state = 1;
  if (0 < (int)_camera1_reset_gpio) {
    gpio_to_desc(_camera1_reset_gpio);
    gpiod_set_raw_value_cansleep(desc,1);
  }
  if (0 < (int)_camera2_reset_gpio) {
    gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_00,1);
  }
  if (0 < (int)_camera3_reset_gpio) {
    gpio_to_desc(_camera3_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_01,1);
  }
  printk((char *)0xffffff80099bcd74/*<KERN_3>"set_usb_hub_switch usb_hub_switch : %d state : %d\r\n"*/,(ulong)_usb_hub_switch,1);
  if (0 < (int)_usb_hub_switch) {
    gpio_to_desc(_usb_hub_switch);
    gpiod_set_raw_value_cansleep(desc_02,1);
  }
  printk((char *)0xffffff80099bcee8/*<KERN_3>"==========zxw_io_resume================\n"*/);
  return 0;
}


