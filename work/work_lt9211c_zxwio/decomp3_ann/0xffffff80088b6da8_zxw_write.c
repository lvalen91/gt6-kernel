/* zxw_write @ 0xffffff80088b6da8/*zxw_write*/ body ffffff80088b6da8-ffffff80088b6eaf */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_write(undefined8 param_1,ulong param_2,undefined8 param_3)

{
  ulong uVar1;
  uint uVar2;
  undefined8 *puVar3;
  bool bVar4;
  ulong uVar5;
  uint uVar6;
  uint uVar7;
  ulong uVar8;
  uint uStack_2c;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  puVar3 = (undefined8 *)sp_el0;
  uStack_2c = 0xffffffff;
  uVar5 = (long)(param_2 << 8) >> 8;
  if (((*(byte *)((long)puVar3 + 0x6e) >> 5 & 1) != 0) ||
     (uVar8 = param_2, ((uint)*puVar3 >> 0x18 & 1) != 0)) {
    uVar8 = param_2 & uVar5;
  }
  bVar4 = 0xfffffffffffffffb < uVar8;
  uVar8 = uVar8 + 4;
  uVar1 = 0;
  if (!bVar4 || uVar8 == 0) {
    uVar1 = puVar3[8];
  }
  if (bVar4) {
    uVar8 = 0xffffffffffffffff;
  }
  if ((CARRY8(uVar8,~uVar1) || CARRY8(uVar8 + ~uVar1,(ulong)bVar4)) && uVar8 != uVar1 + !bVar4) {
    uVar5 = 4;
  }
  else {
    if ((param_2 & uVar5 & (puVar3[8] ^ 0xffffffffffffffff)) != 0) {
      param_2 = 0;
    }
    uVar5 = __arch_copy_from_user(&uStack_2c,param_2,4);
    if (uVar5 == 0) goto joined_r0xffffff80088b6e70/*zxw_write+0xc8*/;
  }
  memset((void *)((long)&lStack_28 - uVar5),0,uVar5);
joined_r0xffffff80088b6e70/*zxw_write+0xc8*/:
  if ((int)uStack_2c < 0) {
    uVar6 = 0xffffffff;
    uVar2 = uStack_2c >> 0x1d & 3;
    uVar7 = 0xffffffff;
  }
  else {
    uVar7 = uStack_2c & 0xffff;
    uVar6 = uStack_2c >> 0x10 & 0x1fff;
    uVar2 = uStack_2c >> 0x1d;
  }
  serial_report_value(uVar2,uVar6,uVar7);
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_3;
}


