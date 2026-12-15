/* zxw_io_probe @ 0xffffff80088b6ee0 body ffffff80088b6ee0-ffffff80088b7527 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_probe(long param_1)

{
  int iVar1;
  void *kobj;
  void *desc;
  void *desc_00;
  ulong uVar2;
  void *desc_01;
  void *desc_02;
  void *desc_03;
  void *desc_04;
  void *desc_05;
  void *desc_06;
  void *desc_07;
  void *desc_08;
  void *desc_09;
  void *desc_10;
  void *desc_11;
  void *desc_12;
  long extraout_x0;
  char *s;
  void *desc_13;
  
  kobject_create_and_add((char *)0xffffff80099bcf27,(void *)0x0);
  misc_register(&zxw_io_device);
  iVar1 = sysfs_create_file_ns(kobj,&dev_attr_uevent_point,(void *)0x0);
  if (((((iVar1 < 0) ||
        (iVar1 = sysfs_create_file_ns(kobj,&dev_attr_ts_debug,(void *)0x0), iVar1 < 0)) ||
       (iVar1 = sysfs_create_file_ns(kobj,&dev_attr_touch_type,(void *)0x0), iVar1 < 0)) ||
      ((iVar1 = sysfs_create_file_ns(kobj,&dev_attr_led_delay,(void *)0x0), iVar1 < 0 ||
       (iVar1 = sysfs_create_file_ns(kobj,&dev_attr_mic_detect,(void *)0x0), iVar1 < 0)))) ||
     ((iVar1 = sysfs_create_file_ns(kobj,&dev_attr_usb_power,(void *)0x0), iVar1 < 0 ||
      (iVar1 = sysfs_create_file_ns(kobj,&dev_attr_ota_verify,(void *)0x0), iVar1 < 0)))) {
LAB_ffffff80088b7434:
    if (_gt9xx_virtual_key_properties_kobj != 0) {
      kobject_del();
    }
    kobject_del(kobj);
  }
  else {
    _led_blink_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bcf32,0,(void *)0x0);
    if (_led_blink_gpio < 0x500) {
      gpio_to_desc(_led_blink_gpio);
      iVar1 = gpiod_direction_output_raw(desc,0);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bcf69);
        gpio_free(_led_blink_gpio);
        _led_blink_gpio = 0xffffffff;
      }
    }
    else {
      printk((char *)0xffffff80099bcf41);
    }
    _led_update_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bcf94,0,(void *)0x0);
    if (_led_update_gpio < 0x500) {
      gpio_to_desc(_led_update_gpio);
      iVar1 = gpiod_direction_output_raw(desc_00,0);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bcfcd);
        gpio_free(_led_update_gpio);
        _led_update_gpio = 0xffffffff;
      }
    }
    else {
      printk((char *)0xffffff80099bcfa4);
    }
    if ((0 < (int)_led_blink_gpio) &&
       (uVar2 = kthread_create_on_node(led_blink_thread,0,0xffffffff,0xffffff80099bcff9),
       uVar2 < 0xfffffffffffff001)) {
      wake_up_process();
    }
    _camera1_reset_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd00a,0,(void *)0x0);
    _camera2_reset_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd01d,0,(void *)0x0);
    _camera3_reset_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd030,0,(void *)0x0);
    if (0x4ff < _camera1_reset_gpio) {
      printk((char *)0xffffff80099bd043);
    }
    if (0x4ff < _camera2_reset_gpio) {
      printk((char *)0xffffff80099bd05c);
    }
    if (0x4ff < _camera3_reset_gpio) {
      printk((char *)0xffffff80099bd088);
    }
    if (0 < (int)_camera1_reset_gpio) {
      gpio_to_desc(_camera1_reset_gpio);
      iVar1 = gpiod_direction_output_raw(desc_01,1);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd0b4);
        gpio_free(_camera1_reset_gpio);
        _camera1_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera2_reset_gpio) {
      gpio_to_desc(_camera2_reset_gpio);
      iVar1 = gpiod_direction_output_raw(desc_02,1);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd0e3);
        gpio_free(_camera2_reset_gpio);
        _camera2_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera3_reset_gpio) {
      gpio_to_desc(_camera3_reset_gpio);
      iVar1 = gpiod_direction_output_raw(desc_03,1);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd0e3);
        gpio_free(_camera3_reset_gpio);
        _camera3_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera1_reset_gpio) {
      gpio_to_desc(_camera1_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_04,0);
      msleep(200);
      gpio_to_desc(_camera1_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_05,1);
      msleep(100);
    }
    if (0 < (int)_camera2_reset_gpio) {
      gpio_to_desc(_camera2_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_06,0);
      msleep(200);
      gpio_to_desc(_camera2_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_07,1);
      msleep(100);
    }
    if (0 < (int)_camera3_reset_gpio) {
      gpio_to_desc(_camera3_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_08,0);
      msleep(200);
      gpio_to_desc(_camera3_reset_gpio);
      gpiod_set_raw_value_cansleep(desc_09,1);
      msleep(100);
    }
    _usb_hub_switch =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd112,0,(void *)0x0);
    if (_usb_hub_switch < 0x500) {
      gpio_to_desc(_usb_hub_switch);
      iVar1 = gpiod_direction_output_raw(desc_10,0);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd149);
        gpio_free(_usb_hub_switch);
        _usb_hub_switch = 0xffffffff;
      }
    }
    else {
      printk((char *)0xffffff80099bd121);
    }
    _wakeup_status_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd174,0,(void *)0x0);
    if (_wakeup_status_gpio < 0x500) {
      gpio_to_desc(_wakeup_status_gpio);
      iVar1 = gpiod_direction_output_raw(desc_11,0);
      if (iVar1 == 0) goto LAB_ffffff80088b73a8;
      printk((char *)0xffffff80099bd1b3);
      gpio_free(_wakeup_status_gpio);
      _wakeup_status_gpio = 0xffffffff;
    }
    else {
      printk((char *)0xffffff80099bd187);
LAB_ffffff80088b73a8:
      if ((_wakeup_status_gpio < 0x500) && (0 < (int)_wakeup_status_gpio)) {
        gpio_to_desc(_wakeup_status_gpio);
        gpiod_set_raw_value_cansleep(desc_12,1);
      }
    }
    _usb_power_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd1e2,0,(void *)0x0);
    if (0x4ff < _usb_power_gpio) {
      printk((char *)0xffffff80099bd187,(ulong)_usb_power_gpio);
    }
    kobject_create_and_add((char *)0xffffff80099bd1f1,(void *)0x0);
    _gt9xx_virtual_key_properties_kobj = extraout_x0;
    if (extraout_x0 != 0) {
      iVar1 = sysfs_create_group();
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd202);
        goto LAB_ffffff80088b7434;
      }
      s = (char *)GetIniKeyString(0xffffff80099971bf,0xffffff80099bd227,&p_zxw_config_buffer);
      memset(&virtual_key_maps,0,300);
      uVar2 = strlen(s);
      memcpy(&virtual_key_maps,s,uVar2);
    }
    _mic_detect_gpio =
         of_get_named_gpio_flags
                   (*(void **)(param_1 + 0x288),(char *)0xffffff80099bd232,0,(void *)0x0);
    if (_mic_detect_gpio < 0x500) {
      gpio_to_desc(_mic_detect_gpio);
      iVar1 = gpiod_direction_input(desc_13);
      if (iVar1 != 0) {
        printk((char *)0xffffff80099bd26b);
        gpio_free(_mic_detect_gpio);
        _mic_detect_gpio = 0xffffffff;
      }
    }
    else {
      printk((char *)0xffffff80099bd242);
    }
    printk((char *)0xffffff80099bd297);
  }
  return 0;
}


