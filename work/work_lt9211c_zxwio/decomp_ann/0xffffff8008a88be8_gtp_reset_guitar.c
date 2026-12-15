/* gtp_reset_guitar @ 0xffffff8008a88be8/*gtp_reset_guitar*/ body ffffff8008a88be8-ffffff8008a88cb3 */

void gtp_reset_guitar(long param_1,undefined4 param_2)

{
  short sVar1;
  int iVar2;
  undefined8 uVar3;
  long lVar4;
  
  lVar4 = *(long *)(param_1 + 0xb8);
  iVar2 = zxw_get_touch_type();
  uVar3 = gpio_to_desc(*(undefined4 *)(lVar4 + 0xe4));
  gpiod_direction_output_raw(uVar3,iVar2 == 4);
  msleep(param_2);
  sVar1 = *(short *)(param_1 + 2);
  uVar3 = gpio_to_desc(*(undefined4 *)(lVar4 + 0xdc));
  gpiod_direction_output_raw(uVar3,sVar1 == 0x14);
  msleep(2);
  iVar2 = zxw_get_touch_type();
  uVar3 = gpio_to_desc(*(undefined4 *)(lVar4 + 0xe4));
  gpiod_direction_output_raw(uVar3,iVar2 != 4);
  msleep(6);
  uVar3 = gpio_to_desc(*(undefined4 *)(lVar4 + 0xdc));
  gpiod_direction_output_raw(uVar3,0);
  msleep(0x32);
  gpio_to_desc(*(undefined4 *)(lVar4 + 0xdc));
  gpiod_direction_input();
  msleep(10);
  return;
}


