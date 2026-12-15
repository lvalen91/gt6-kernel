/* mic_detect_show @ 0xffffff80088b7758/*mic_detect_show*/ body ffffff80088b7758-ffffff80088b77af */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 mic_detect_show(undefined8 param_1,undefined8 param_2,undefined1 *param_3)

{
  int iVar1;
  void *desc;
  uint uVar2;
  
  uVar2 = 0x30;
  if (_mic_detect_gpio < 0x500) {
    gpio_to_desc(_mic_detect_gpio);
    iVar1 = gpiod_get_raw_value_cansleep(desc);
    uVar2 = 0x30;
    if (iVar1 == 0) {
      uVar2 = 0x31;
    }
  }
  *param_3 = (char)uVar2;
  printk((char *)0xffffff80099bd3d8/*"echo mic_detect_show = %c\n"*/,(ulong)uVar2);
  return 1;
}


