/* zxw_io_report_event @ 0xffffff80088b5950/*zxw_io_report_event*/ body ffffff80088b5950-ffffff80088b5a03 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_io_report_event(undefined8 param_1,undefined8 param_2)

{
  byte bVar1;
  undefined8 uVar2;
  ulong auStack_48 [3];
  
  auStack_48[2] = ___stack_chk_guard;
  bVar1 = kasprintf(0x14000c0,(char *)0xffffff80099bcdcd/*"MODE=%s,STATE=%s"*/,param_1,param_2);
  auStack_48[1] = 0;
  auStack_48[0] = (ulong)bVar1;
  uVar2 = kobject_get_path(lRamffffff800a0f7140 + 0x10,0x14000c0);
  printk((char *)0xffffff80099bcdde/*<KERN_3>"%s\n path=%s\n"*/,(ulong)bVar1,uVar2);
  kobject_uevent_env(lRamffffff800a0f7140 + 0x10,2,auStack_48);
  if (___stack_chk_guard != auStack_48[2]) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


