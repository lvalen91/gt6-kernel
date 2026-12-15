/* led_blink_thread @ 0xffffff80088b68b0/*led_blink_thread*/ body ffffff80088b68b0-ffffff80088b6acf */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void led_blink_thread(void)

{
  bool bVar1;
  uint uVar2;
  void *extraout_x0;
  void *pvVar3;
  void *desc;
  void *extraout_x0_00;
  void *extraout_x0_01;
  void *desc_00;
  void *extraout_x0_02;
  void *desc_01;
  void *desc_02;
  void *desc_03;
  void *desc_04;
  int iVar4;
  
  uVar2 = zxw_get_touch_type();
  printk((char *)0xffffff80099bce75/*<KERN_3>"led_blink_thread  type = %d led_blink_gpio : %d led_update_gpio : %d"*/,(ulong)uVar2,(ulong)_led_blink_gpio,(ulong)_led_update_gpio);
  if (uVar2 != 4) {
    do {
      gpio_to_desc(_led_blink_gpio);
      gpiod_set_raw_value_cansleep(desc_01,0);
      if (0 < (int)_wakeup_status_gpio) {
        gpio_to_desc(_wakeup_status_gpio);
        gpiod_set_raw_value_cansleep(desc_02,0);
      }
      msleep(_led_delay);
      if (_active_state != 0) {
        gpio_to_desc(_led_blink_gpio);
        gpiod_set_raw_value_cansleep(desc_03,1);
        if (0 < (int)_wakeup_status_gpio) {
          gpio_to_desc(_wakeup_status_gpio);
          gpiod_set_raw_value_cansleep(desc_04,1);
        }
      }
      msleep(_led_delay);
    } while( true );
  }
  do {
    _led_delay = 0x14;
    if ((0 < (int)_led_blink_gpio) &&
       ((_led_blink_thread_val * -0x33333333 + 0x19999998U >> 2 | _led_blink_thread_val * 0x40000000
        ) < 0xccccccd)) {
      uVar2 = (uint)led_blink_thread_led_status;
      led_blink_thread_led_status = led_blink_thread_led_status ^ 1;
      gpio_to_desc(_led_blink_gpio);
      gpiod_set_raw_value_cansleep(desc,uVar2);
      if (_led_delay == 0) {
        gpio_to_desc(_led_blink_gpio);
        iVar4 = 0;
        pvVar3 = extraout_x0_01;
      }
      else {
        if (_led_delay != 99) goto LAB_ffffff80088b69c0;
        gpio_to_desc(_led_blink_gpio);
        iVar4 = 1;
        pvVar3 = extraout_x0_00;
      }
      gpiod_set_raw_value_cansleep(pvVar3,iVar4);
    }
LAB_ffffff80088b69c0:
    if (0 < (int)_led_update_gpio) {
      if ((_update_delay != 0) && (_update_delay == _led_delay)) {
        _led_blink_thread_update_status = ~(uint)led_blink_thread_led_status & 1;
      }
      if (_update_delay - 1U < 0x62) {
        iVar4 = 0;
        if (_update_delay != 0) {
          iVar4 = _led_blink_thread_val / _update_delay;
        }
        if (_led_blink_thread_val != iVar4 * _update_delay) goto LAB_ffffff80088b6930;
        bVar1 = _led_blink_thread_update_status == 0;
        _led_blink_thread_update_status = (uint)bVar1;
        gpio_to_desc(_led_update_gpio);
        gpiod_set_raw_value_cansleep(desc_00,(uint)!bVar1);
      }
      if (_update_delay == 0) {
        gpio_to_desc(_led_update_gpio);
        iVar4 = 0;
        pvVar3 = extraout_x0;
      }
      else {
        if (_update_delay != 99) goto LAB_ffffff80088b6930;
        gpio_to_desc(_led_update_gpio);
        iVar4 = 1;
        pvVar3 = extraout_x0_02;
      }
      gpiod_set_raw_value_cansleep(pvVar3,iVar4);
    }
LAB_ffffff80088b6930:
    _led_blink_thread_val = _led_blink_thread_val + 1;
    msleep(100);
  } while( true );
}


