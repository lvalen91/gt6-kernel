/* Mod_LT9211C_System_Init @ 0xffffff8008bbbe60/*Mod_LT9211C_System_Init*/ body ffffff8008bbbe60-ffffff8008bbbeb7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong Mod_LT9211C_System_Init(long param_1)

{
  uint uVar1;
  ulong uVar2;
  
  _lt9211c_reset_gpio =
       of_get_named_gpio_flags(*(void **)(param_1 + 0x288),(char *)0xffffff8009a326e5/*"lt9211-reset-gpio"*/,0,(void *)0x0)
  ;
  uVar2 = (ulong)_lt9211c_reset_gpio;
  if (0x4ff < _lt9211c_reset_gpio) {
    uVar1 = printk((char *)0xffffff80099bd043/*<KERN_3>"gpio %d not specified\n"*/,uVar2);
    uVar2 = (ulong)uVar1;
    _lt9211c_reset_gpio = 0xffffffff;
  }
  return uVar2;
}


