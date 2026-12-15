/* ota_verify_show @ 0xffffff80088b78e8/*ota_verify_show*/ body ffffff80088b78e8-ffffff80088b791f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 ota_verify_show(undefined8 param_1,undefined8 param_2,undefined1 *param_3)

{
  undefined1 uVar1;
  
  uVar1 = 0x30;
  if (_micron_ufs != 0) {
    uVar1 = 0x31;
  }
  *param_3 = uVar1;
  printk((char *)0xffffff80099bd4ee/*<KERN_3>"micron_ufs = %c\n"*/);
  return 1;
}


