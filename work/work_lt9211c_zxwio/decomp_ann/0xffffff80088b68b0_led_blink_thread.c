/* led_blink_thread @ 0xffffff80088b68b0/*led_blink_thread*/ body ffffff80088b68b0-ffffff80088b6acf */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void led_blink_thread(void)

{
  byte bVar1;
  bool bVar2;
  int iVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  iVar3 = zxw_get_touch_type();
  printk(0xffffff80099bce75/*<KERN_3>"led_blink_thread  type = %d led_blink_gpio : %d led_update_gpio : %d"*/,iVar3,_led_blink_gpio,_led_update_gpio);
  if (iVar3 != 4) {
    do {
      uVar4 = gpio_to_desc(_led_blink_gpio);
      gpiod_set_raw_value_cansleep(uVar4,0);
      if (0 < _wakeup_status_gpio) {
        uVar4 = gpio_to_desc();
        gpiod_set_raw_value_cansleep(uVar4,0);
      }
      msleep(_led_delay);
      if (_active_state != 0) {
        uVar4 = gpio_to_desc(_led_blink_gpio);
        gpiod_set_raw_value_cansleep(uVar4,1);
        if (0 < _wakeup_status_gpio) {
          uVar4 = gpio_to_desc();
          gpiod_set_raw_value_cansleep(uVar4,1);
        }
      }
      msleep(_led_delay);
    } while( true );
  }
  do {
    bVar1 = led_blink_thread_led_status;
    _led_delay = 0x14;
    if ((0 < _led_blink_gpio) &&
       ((_led_blink_thread_val * -0x33333333 + 0x19999998U >> 2 | _led_blink_thread_val * 0x40000000
        ) < 0xccccccd)) {
      led_blink_thread_led_status = led_blink_thread_led_status ^ 1;
      uVar4 = gpio_to_desc();
      gpiod_set_raw_value_cansleep(uVar4,bVar1);
      if (_led_delay == 0) {
        uVar4 = gpio_to_desc(_led_blink_gpio);
        uVar5 = 0;
      }
      else {
        if (_led_delay != 99) goto LAB_ffffff80088b69c0;
        uVar4 = gpio_to_desc(_led_blink_gpio);
        uVar5 = 1;
      }
      gpiod_set_raw_value_cansleep(uVar4,uVar5);
    }
LAB_ffffff80088b69c0:
    if (0 < _led_update_gpio) {
      if ((_update_delay != 0) && (_update_delay == _led_delay)) {
        _led_blink_thread_update_status = ~(uint)led_blink_thread_led_status & 1;
      }
      if (_update_delay - 1U < 0x62) {
        iVar3 = 0;
        if (_update_delay != 0) {
          iVar3 = _led_blink_thread_val / _update_delay;
        }
        if (_led_blink_thread_val != iVar3 * _update_delay) goto LAB_ffffff80088b6930;
        bVar2 = _led_blink_thread_update_status == 0;
        _led_blink_thread_update_status = (uint)bVar2;
        uVar4 = gpio_to_desc();
        gpiod_set_raw_value_cansleep(uVar4,!bVar2);
      }
      if (_update_delay == 0) {
        uVar4 = gpio_to_desc(_led_update_gpio);
        uVar5 = 0;
      }
      else {
        if (_update_delay != 99) goto LAB_ffffff80088b6930;
        uVar4 = gpio_to_desc(_led_update_gpio);
        uVar5 = 1;
      }
      gpiod_set_raw_value_cansleep(uVar4,uVar5);
    }
LAB_ffffff80088b6930:
    _led_blink_thread_val = _led_blink_thread_val + 1;
    msleep(100);
  } while( true );
}


