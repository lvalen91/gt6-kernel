/* Mod_LT9211C_Reset @ 0xffffff8008bbbeb8/*Mod_LT9211C_Reset*/ body ffffff8008bbbeb8-ffffff8008bbbf23 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Mod_LT9211C_Reset(void)

{
  void *desc;
  void *desc_00;
  
  if (0 < (int)_lt9211c_reset_gpio) {
    printk((char *)0xffffff8009a326f7/*<KERN_3>"%s +++\n\n"*/,0xffffff8009a32702/*"Mod_LT9211C_Reset"*/);
    gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(desc,0);
    Ocm_Timer0_Delay1ms(100);
    gpio_to_desc(_lt9211c_reset_gpio);
    gpiod_set_raw_value_cansleep(desc_00,1);
    Ocm_Timer0_Delay1ms(0x32);
  }
  return;
}


