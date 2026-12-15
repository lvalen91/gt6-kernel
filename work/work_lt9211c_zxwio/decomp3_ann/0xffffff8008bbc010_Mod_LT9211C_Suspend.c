/* Mod_LT9211C_Suspend @ 0xffffff8008bbc010/*Mod_LT9211C_Suspend*/ body ffffff8008bbc010-ffffff8008bbc03b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Suspend(void)

{
  void *desc;
  
  if (0 < (int)_lt9211c_reset_gpio) {
    gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(desc,0);
  }
  return;
}


