/* goodix_ts_early_suspend @ 0xffffff8008a8a608/*goodix_ts_early_suspend*/ body ffffff8008a8a608-ffffff8008a8a7e3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 goodix_ts_early_suspend(void)

{
  long lVar1;
  char cVar2;
  int iVar3;
  undefined8 uVar4;
  char *fmt;
  void *desc;
  undefined2 uStack_2c;
  undefined1 uStack_2a;
  long lStack_28;
  
  lVar1 = _g_ts;
  lStack_28 = ___stack_chk_guard;
  iVar3 = printk((char *)0xffffff80099f0e5d/*<KERN_3>"GTP System suspend."*/);
  iVar3 = zxw_get_touch_type(iVar3);
  if (iVar3 == 6) goto LAB_ffffff8008a8a79c;
  *(undefined1 *)(lVar1 + 0x88) = 1;
  if (*(int *)(lVar1 + 0x7c) == 0) {
    hrtimer_cancel(lVar1 + 0x18);
  }
  else {
    uVar4 = _raw_spin_lock_irqsave(lVar1);
    if (*(int *)(lVar1 + 0x78) == 0) {
      *(undefined4 *)(lVar1 + 0x78) = 1;
      disable_irq_nosync(*(undefined4 *)(*(long *)(lVar1 + 8) + 0x318));
    }
    _raw_spin_unlock_irqrestore(lVar1,uVar4);
  }
  if (_screen_touch_hx == 0) {
    uStack_2a = 5;
    uStack_2c = 0x4080;
    gpio_to_desc(*(uint *)(lVar1 + 0xe4));
    gpiod_direction_output_raw(desc,0);
    msleep(5);
    cVar2 = gtp_i2c_write(*(undefined8 *)(lVar1 + 8),&uStack_2c,3);
    if ('\0' < cVar2) {
LAB_ffffff8008a8a780:
      fmt = (char *)0xffffff80099f0e8f/*<KERN_3>"GTP enter sleep!"*/;
      goto LAB_ffffff8008a8a788;
    }
    msleep(10);
    cVar2 = gtp_i2c_write(*(undefined8 *)(lVar1 + 8),&uStack_2c,3);
    if ('\0' < cVar2) goto LAB_ffffff8008a8a780;
    msleep(10);
    cVar2 = gtp_i2c_write(*(undefined8 *)(lVar1 + 8),&uStack_2c,3);
    if ('\0' < cVar2) goto LAB_ffffff8008a8a780;
    msleep(10);
    cVar2 = gtp_i2c_write(*(undefined8 *)(lVar1 + 8),&uStack_2c,3);
    if ('\0' < cVar2) goto LAB_ffffff8008a8a780;
    msleep(10);
    cVar2 = gtp_i2c_write(*(undefined8 *)(lVar1 + 8),&uStack_2c,3);
    if ('\0' < cVar2) goto LAB_ffffff8008a8a780;
    msleep(10);
    printk((char *)0xffffff80099f0ea2/*"<<-GTP-ERROR->> GTP send sleep cmd failed.\n"*/);
    if (cVar2 < '\0') goto LAB_ffffff8008a8a6a0;
  }
  else {
LAB_ffffff8008a8a6a0:
    fmt = (char *)0xffffff80099f0e73/*<KERN_3>"GTP early suspend failed."*/;
LAB_ffffff8008a8a788:
    printk(fmt);
  }
  msleep(0x3a);
  msleep(0x14);
LAB_ffffff8008a8a79c:
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


