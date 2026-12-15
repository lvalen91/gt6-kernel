/* gtp_reset_guitar @ 0xffffff8008a88be8/*gtp_reset_guitar*/ body ffffff8008a88be8-ffffff8008a88cb3 */

void gtp_reset_guitar(long param_1,uint param_2)

{
  short sVar1;
  int iVar2;
  void *desc;
  void *desc_00;
  void *desc_01;
  void *desc_02;
  void *desc_03;
  long lVar3;
  
  lVar3 = *(long *)(param_1 + 0xb8);
  iVar2 = zxw_get_touch_type();
  gpio_to_desc(*(uint *)(lVar3 + 0xe4));
  gpiod_direction_output_raw(desc,(uint)(iVar2 == 4));
  msleep(param_2);
  sVar1 = *(short *)(param_1 + 2);
  gpio_to_desc(*(uint *)(lVar3 + 0xdc));
  gpiod_direction_output_raw(desc_00,(uint)(sVar1 == 0x14));
  msleep(2);
  iVar2 = zxw_get_touch_type();
  gpio_to_desc(*(uint *)(lVar3 + 0xe4));
  gpiod_direction_output_raw(desc_01,(uint)(iVar2 != 4));
  msleep(6);
  gpio_to_desc(*(uint *)(lVar3 + 0xdc));
  gpiod_direction_output_raw(desc_02,0);
  msleep(0x32);
  gpio_to_desc(*(uint *)(lVar3 + 0xdc));
  gpiod_direction_input(desc_03);
  msleep(10);
  return;
}


