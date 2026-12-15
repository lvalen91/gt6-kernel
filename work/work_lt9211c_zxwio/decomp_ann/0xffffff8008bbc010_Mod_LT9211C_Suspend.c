/* Mod_LT9211C_Suspend @ 0xffffff8008bbc010/*Mod_LT9211C_Suspend*/ body ffffff8008bbc010-ffffff8008bbc03b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Suspend(void)

{
  undefined8 uVar1;
  
  if (0 < _lt9211c_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  return;
}


