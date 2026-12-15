/* set_wakeup_state @ 0xffffff80088b5888/*set_wakeup_state*/ body ffffff80088b5888-ffffff80088b58c3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void set_wakeup_state(int param_1)

{
  void *desc;
  
  if (0 < (int)_wakeup_status_gpio) {
    gpio_to_desc(_wakeup_status_gpio);
    gpiod_set_raw_value_cansleep(desc,param_1);
  }
  return;
}


