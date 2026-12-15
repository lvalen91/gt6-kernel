/* set_wakeup_state @ 0xffffff80088b5888/*set_wakeup_state*/ body ffffff80088b5888-ffffff80088b58c3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void set_wakeup_state(undefined4 param_1)

{
  undefined8 uVar1;
  
  if (0 < _wakeup_status_gpio) {
    uVar1 = gpio_to_desc(_wakeup_status_gpio);
    gpiod_set_raw_value_cansleep(uVar1,param_1);
  }
  return;
}


