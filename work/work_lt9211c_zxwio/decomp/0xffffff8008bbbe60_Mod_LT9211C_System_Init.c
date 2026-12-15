/* Mod_LT9211C_System_Init @ 0xffffff8008bbbe60 body ffffff8008bbbe60-ffffff8008bbbeb7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_System_Init(long param_1)

{
  _lt9211c_reset_gpio =
       of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff8009a326e5,0,0);
  if (0x4ff < _lt9211c_reset_gpio) {
    printk(0xffffff80099bd043,_lt9211c_reset_gpio);
    _lt9211c_reset_gpio = 0xffffffff;
  }
  return;
}


