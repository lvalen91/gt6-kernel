/* goodix_ts_early_resume @ 0xffffff8008a8a4c0/*goodix_ts_early_resume*/ body ffffff8008a8a4c0-ffffff8008a8a603 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 goodix_ts_early_resume(void)

{
  long lVar1;
  char cVar2;
  int iVar3;
  void *desc;
  undefined8 uVar4;
  void *desc_00;
  void *desc_01;
  char cVar5;
  
  lVar1 = _g_ts;
  iVar3 = printk((char *)0xffffff80099f0e1e/*<KERN_3>"GTP System resume."*/);
  iVar3 = zxw_get_touch_type(iVar3);
  if (iVar3 != 6) {
    msleep(10);
    if (_screen_touch_hx == 0) {
      cVar5 = '\x01';
      do {
        gpio_to_desc(*(uint *)(lVar1 + 0xdc));
        gpiod_direction_output_raw(desc,1);
        msleep(5);
        cVar2 = gtp_i2c_test(*(undefined8 *)(lVar1 + 8));
        if ('\0' < cVar2) {
          gpio_to_desc(*(uint *)(lVar1 + 0xdc));
          gpiod_direction_output_raw(desc_00,0);
          msleep(0x19);
          gpio_to_desc(*(uint *)(lVar1 + 0xdc));
          gpiod_direction_input(desc_01);
          msleep(10);
          iVar3 = *(int *)(lVar1 + 0x7c);
          goto joined_r0xffffff8008a8a5d0/*goodix_ts_early_resume+0x110*/;
        }
        gtp_reset_guitar(*(undefined8 *)(lVar1 + 8),0x14);
        cVar5 = cVar5 + '\x01';
      } while (cVar5 != '\v');
      printk((char *)0xffffff80099f0e33/*"<<-GTP-ERROR->> GTP wakeup sleep failed.\n"*/);
    }
    iVar3 = *(int *)(lVar1 + 0x7c);
joined_r0xffffff8008a8a5d0/*goodix_ts_early_resume+0x110*/:
    if (iVar3 == 0) {
      hrtimer_start_range_ns(lVar1 + 0x18,1000000000,0,1);
    }
    else {
      uVar4 = _raw_spin_lock_irqsave(lVar1);
      if (*(int *)(lVar1 + 0x78) != 0) {
        enable_irq(*(undefined4 *)(*(long *)(lVar1 + 8) + 0x318));
        *(undefined4 *)(lVar1 + 0x78) = 0;
      }
      _raw_spin_unlock_irqrestore(lVar1,uVar4);
    }
    *(undefined1 *)(lVar1 + 0x88) = 0;
  }
  return 0;
}


