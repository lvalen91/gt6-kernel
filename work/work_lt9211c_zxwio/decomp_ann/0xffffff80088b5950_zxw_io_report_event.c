/* zxw_io_report_event @ 0xffffff80088b5950/*zxw_io_report_event*/ body ffffff80088b5950-ffffff80088b5a03 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_io_report_event(undefined8 param_1,undefined8 param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uStack_48;
  undefined8 uStack_40;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  uVar1 = kasprintf(0x14000c0,0xffffff80099bcdcd/*"MODE=%s,STATE=%s"*/,param_1,param_2);
  uStack_40 = 0;
  uStack_48 = uVar1;
  uVar2 = kobject_get_path(lRamffffff800a0f7140 + 0x10,0x14000c0);
  printk(0xffffff80099bcdde/*<KERN_3>"%s\n path=%s\n"*/,uVar1,uVar2);
  kobject_uevent_env(lRamffffff800a0f7140 + 0x10,2,&uStack_48);
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


