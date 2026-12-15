/* reset_camera2 @ 0xffffff80088b57e0/*reset_camera2*/ body ffffff80088b57e0-ffffff80088b5837 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void reset_camera2(void)

{
  undefined8 uVar1;
  
  if (0 < _camera2_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
    msleep(100);
    uVar1 = gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,1);
    msleep(100);
  }
  return;
}


