/* Mod_LT9211C_Resume @ 0xffffff8008bbc040/*Mod_LT9211C_Resume*/ body ffffff8008bbc040-ffffff8008bbc06b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Resume(void)

{
  void *desc;
  
  if (0 < (int)_lt9211c_reset_gpio) {
    gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(desc,1);
  }
  return;
}


