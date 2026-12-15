/* uevent_store @ 0xffffff80088b7538/*uevent_store*/ body ffffff80088b7538-ffffff80088b75cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 uevent_store(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  int iVar1;
  undefined1 auStack_148 [256];
  undefined1 *puStack_48;
  undefined8 uStack_40;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  strcpy(auStack_148,param_3);
  uStack_40 = 0;
  puStack_48 = auStack_148;
  kobject_uevent_env(lRamffffff800a0f7140 + 0x10,2,&puStack_48);
  iVar1 = printk((char *)0xffffff80099bd2d3/*<KERN_3>"touch uevent_store event : %s"*/,auStack_148);
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar1);
  }
  return param_4;
}


