/* Mod_LT9211C_Resume @ 0xffffff8008bbc040/*Mod_LT9211C_Resume*/ body ffffff8008bbc040-ffffff8008bbc06b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Resume(void)

{
  undefined8 uVar1;
  
  if (0 < _lt9211c_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  return;
}


