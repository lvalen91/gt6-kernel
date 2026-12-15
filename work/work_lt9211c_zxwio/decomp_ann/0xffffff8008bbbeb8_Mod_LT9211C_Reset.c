/* Mod_LT9211C_Reset @ 0xffffff8008bbbeb8/*Mod_LT9211C_Reset*/ body ffffff8008bbbeb8-ffffff8008bbbf23 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Reset(void)

{
  undefined8 uVar1;
  
  if (0 < _lt9211c_reset_gpio) {
    printk(0xffffff8009a326f7/*<KERN_3>"%s +++\n\n"*/,0xffffff8009a32702/*"Mod_LT9211C_Reset"*/);
    uVar1 = gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,0);
    Ocm_Timer0_Delay1ms(100);
    uVar1 = gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,1);
    Ocm_Timer0_Delay1ms(0x32);
  }
  return;
}


