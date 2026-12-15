/* zxw_io_probe @ 0xffffff80088b6ee0/*zxw_io_probe*/ body ffffff80088b6ee0-ffffff80088b7527 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_io_probe(long param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  ulong uVar4;
  
  uVar2 = kobject_create_and_add(0xffffff80099bcf27/*"touch_type"*/,0);
  misc_register(&zxw_io_device);
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_uevent_point,0);
  if (((((iVar1 < 0) || (iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_ts_debug,0), iVar1 < 0)) ||
       (iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_touch_type,0), iVar1 < 0)) ||
      ((iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_led_delay,0), iVar1 < 0 ||
       (iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_mic_detect,0), iVar1 < 0)))) ||
     ((iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_usb_power,0), iVar1 < 0 ||
      (iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_ota_verify,0), iVar1 < 0)))) {
LAB_ffffff80088b7434:
    if (_gt9xx_virtual_key_properties_kobj != 0) {
      kobject_del();
    }
    kobject_del(uVar2);
  }
  else {
    _led_blink_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bcf32/*"led-blink-gpio"*/,0,0);
    if (_led_blink_gpio < 0x500) {
      uVar3 = gpio_to_desc(_led_blink_gpio);
      iVar1 = gpiod_direction_output_raw(uVar3,0);
      if (iVar1 != 0) {
        printk(0xffffff80099bcf69/*<KERN_3>"set_direction for led-blink-gpio failed\n"*/);
        gpio_free(_led_blink_gpio);
        _led_blink_gpio = 0xffffffff;
      }
    }
    else {
      printk(0xffffff80099bcf41/*<KERN_3>"led_blink_gpio gpio %d not specified\n"*/);
    }
    _led_update_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bcf94/*"led-update-gpio"*/,0,0);
    if (_led_update_gpio < 0x500) {
      uVar3 = gpio_to_desc(_led_update_gpio);
      iVar1 = gpiod_direction_output_raw(uVar3,0);
      if (iVar1 != 0) {
        printk(0xffffff80099bcfcd/*<KERN_3>"set_direction for led-update-gpio failed\n"*/);
        gpio_free(_led_update_gpio);
        _led_update_gpio = 0xffffffff;
      }
    }
    else {
      printk(0xffffff80099bcfa4/*<KERN_3>"led_update_gpio gpio %d not specified\n"*/);
    }
    if ((0 < (int)_led_blink_gpio) &&
       (uVar4 = kthread_create_on_node(led_blink_thread,0,0xffffffff,0xffffff80099bcff9/*"led_blink_thread"*/),
       uVar4 < 0xfffffffffffff001)) {
      wake_up_process();
    }
    _camera1_reset_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd00a/*"camera1-reset-gpio"*/,0,0);
    _camera2_reset_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd01d/*"camera2-reset-gpio"*/,0,0);
    _camera3_reset_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd030/*"camera3-reset-gpio"*/,0,0);
    if (0x4ff < _camera1_reset_gpio) {
      printk(0xffffff80099bd043/*<KERN_3>"gpio %d not specified\n"*/);
    }
    if (0x4ff < _camera2_reset_gpio) {
      printk(0xffffff80099bd05c/*<KERN_3>"camera2_reset_gpio gpio %d not specified\n"*/);
    }
    if (0x4ff < _camera3_reset_gpio) {
      printk(0xffffff80099bd088/*<KERN_3>"camera3_reset_gpio gpio %d not specified\n"*/);
    }
    if (0 < (int)_camera1_reset_gpio) {
      uVar3 = gpio_to_desc();
      iVar1 = gpiod_direction_output_raw(uVar3,1);
      if (iVar1 != 0) {
        printk(0xffffff80099bd0b4/*<KERN_3>"set_direction for camera1-reset-gpio failed\n"*/);
        gpio_free(_camera1_reset_gpio);
        _camera1_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera2_reset_gpio) {
      uVar3 = gpio_to_desc();
      iVar1 = gpiod_direction_output_raw(uVar3,1);
      if (iVar1 != 0) {
        printk(0xffffff80099bd0e3/*<KERN_3>"set_direction for camera2-reset-gpio failed\n"*/);
        gpio_free(_camera2_reset_gpio);
        _camera2_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera3_reset_gpio) {
      uVar3 = gpio_to_desc();
      iVar1 = gpiod_direction_output_raw(uVar3,1);
      if (iVar1 != 0) {
        printk(0xffffff80099bd0e3/*<KERN_3>"set_direction for camera2-reset-gpio failed\n"*/);
        gpio_free(_camera3_reset_gpio);
        _camera3_reset_gpio = 0xffffffff;
      }
    }
    if (0 < (int)_camera1_reset_gpio) {
      uVar3 = gpio_to_desc();
      gpiod_set_raw_value_cansleep(uVar3,0);
      msleep(200);
      uVar3 = gpio_to_desc(_camera1_reset_gpio);
      gpiod_set_raw_value_cansleep(uVar3,1);
      msleep(100);
    }
    if (0 < (int)_camera2_reset_gpio) {
      uVar3 = gpio_to_desc();
      gpiod_set_raw_value_cansleep(uVar3,0);
      msleep(200);
      uVar3 = gpio_to_desc(_camera2_reset_gpio);
      gpiod_set_raw_value_cansleep(uVar3,1);
      msleep(100);
    }
    if (0 < (int)_camera3_reset_gpio) {
      uVar3 = gpio_to_desc();
      gpiod_set_raw_value_cansleep(uVar3,0);
      msleep(200);
      uVar3 = gpio_to_desc(_camera3_reset_gpio);
      gpiod_set_raw_value_cansleep(uVar3,1);
      msleep(100);
    }
    _usb_hub_switch =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd112/*"usb-hub-switch"*/,0,0);
    if (_usb_hub_switch < 0x500) {
      uVar3 = gpio_to_desc(_usb_hub_switch);
      iVar1 = gpiod_direction_output_raw(uVar3,0);
      if (iVar1 != 0) {
        printk(0xffffff80099bd149/*<KERN_3>"set_direction for usb_hub_switch failed\n"*/);
        gpio_free(_usb_hub_switch);
        _usb_hub_switch = 0xffffffff;
      }
    }
    else {
      printk(0xffffff80099bd121/*<KERN_3>"usb_hub_switch gpio %d not specified\n"*/);
    }
    _wakeup_status_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd174/*"wakeup_status_gpio"*/,0,0);
    if (_wakeup_status_gpio < 0x500) {
      uVar3 = gpio_to_desc(_wakeup_status_gpio);
      iVar1 = gpiod_direction_output_raw(uVar3,0);
      if (iVar1 == 0) goto LAB_ffffff80088b73a8;
      printk(0xffffff80099bd1b3/*<KERN_3>"set_direction for wakeup_status_gpio failed\n"*/);
      gpio_free(_wakeup_status_gpio);
      _wakeup_status_gpio = 0xffffffff;
    }
    else {
      printk(0xffffff80099bd187/*<KERN_3>"wakeup_status_gpio gpio %d not specified\n"*/);
LAB_ffffff80088b73a8:
      if ((_wakeup_status_gpio < 0x500) && (0 < (int)_wakeup_status_gpio)) {
        uVar3 = gpio_to_desc();
        gpiod_set_raw_value_cansleep(uVar3,1);
      }
    }
    _usb_power_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd1e2/*"usb_power_gpio"*/,0,0);
    if (0x4ff < _usb_power_gpio) {
      printk(0xffffff80099bd187/*<KERN_3>"wakeup_status_gpio gpio %d not specified\n"*/,_usb_power_gpio);
    }
    _gt9xx_virtual_key_properties_kobj = kobject_create_and_add(0xffffff80099bd1f1/*"board_properties"*/,0);
    if (_gt9xx_virtual_key_properties_kobj != 0) {
      iVar1 = sysfs_create_group(_gt9xx_virtual_key_properties_kobj,
                                 &gt9xx_virtual_key_properties_attr_group);
      if (iVar1 != 0) {
        printk(0xffffff80099bd202/*<KERN_3>"Create Virtual Key SYSFS Failed!!!"*/);
        goto LAB_ffffff80088b7434;
      }
      uVar2 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bd227/*"VirtualKey"*/,&p_zxw_config_buffer);
      memset(&virtual_key_maps,0,300);
      uVar3 = strlen(uVar2);
      memcpy(&virtual_key_maps,uVar2,uVar3);
    }
    _mic_detect_gpio =
         of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff80099bd232/*"mic-detect-gpio"*/,0,0);
    if (_mic_detect_gpio < 0x500) {
      gpio_to_desc(_mic_detect_gpio);
      iVar1 = gpiod_direction_input();
      if (iVar1 != 0) {
        printk(0xffffff80099bd26b/*<KERN_3>"set_direction for mic-detect-gpio failed\n"*/);
        gpio_free(_mic_detect_gpio);
        _mic_detect_gpio = 0xffffffff;
      }
    }
    else {
      printk(0xffffff80099bd242/*<KERN_3>"mic_detect_gpio gpio %d not specified\n"*/);
    }
    printk(0xffffff80099bd297/*<KERN_3>"==============zxw_io_probe=================\n"*/);
  }
  return 0;
}


