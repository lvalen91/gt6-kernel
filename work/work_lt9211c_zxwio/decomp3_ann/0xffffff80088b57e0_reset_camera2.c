/* reset_camera2 @ 0xffffff80088b57e0/*reset_camera2*/ body ffffff80088b57e0-ffffff80088b5837 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void reset_camera2(void)

{
  void *desc;
  void *desc_00;
  
  if (0 < (int)_camera2_reset_gpio) {
    gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(desc,0);
    msleep(100);
    gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_00,1);
    msleep(100);
  }
  return;
}


