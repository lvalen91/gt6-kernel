/* zxw_read @ 0xffffff80088b6c78/*zxw_read*/ body ffffff80088b6c78-ffffff80088b6da7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_read(undefined8 param_1,ulong param_2)

{
  ulong uVar1;
  ulong uVar2;
  undefined8 *puVar3;
  bool bVar4;
  int iVar5;
  long lVar6;
  undefined8 uVar7;
  ulong uVar8;
  undefined1 auStack_60 [40];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (_touchkey_state == 0) {
    init_wait_entry(auStack_60,0);
    lVar6 = prepare_to_wait_event(&get_key_value,auStack_60,1);
    while (_touchkey_state == 0) {
      if (lVar6 != 0) goto LAB_ffffff80088b6d08;
      schedule();
      lVar6 = prepare_to_wait_event(&get_key_value,auStack_60,1);
    }
    finish_wait(&get_key_value,auStack_60);
  }
LAB_ffffff80088b6d08:
  puVar3 = (undefined8 *)sp_el0;
  uVar1 = (long)(param_2 << 8) >> 8;
  if (((*(byte *)((long)puVar3 + 0x6e) >> 5 & 1) != 0) ||
     (uVar8 = param_2, ((uint)*puVar3 >> 0x18 & 1) != 0)) {
    uVar8 = param_2 & uVar1;
  }
  bVar4 = 0xfffffffffffffffb < uVar8;
  uVar8 = uVar8 + 4;
  uVar2 = 0;
  if (!bVar4 || uVar8 == 0) {
    uVar2 = puVar3[8];
  }
  if (bVar4) {
    uVar8 = 0xffffffffffffffff;
  }
  if (!CARRY8(uVar8,~uVar2) && !CARRY8(uVar8 + ~uVar2,(ulong)bVar4) || uVar8 == uVar2 + !bVar4) {
    if ((param_2 & uVar1 & (puVar3[8] ^ 0xffffffffffffffff)) != 0) {
      param_2 = 0;
    }
    iVar5 = __arch_copy_to_user(param_2,&touchkey_value,4);
    if (iVar5 == 0) {
      uVar7 = 4;
      _touchkey_state = 0;
      goto LAB_ffffff80088b6d7c;
    }
  }
  uVar7 = 0;
LAB_ffffff80088b6d7c:
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar7);
  }
  return;
}


