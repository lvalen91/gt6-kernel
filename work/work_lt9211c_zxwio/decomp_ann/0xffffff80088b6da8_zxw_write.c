/* zxw_write @ 0xffffff80088b6da8/*zxw_write*/ body ffffff80088b6da8-ffffff80088b6eaf */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_write(undefined8 param_1,ulong param_2,undefined8 param_3)

{
  ulong uVar1;
  ulong uVar2;
  uint uVar3;
  undefined8 *puVar4;
  bool bVar5;
  long lVar6;
  uint uVar7;
  uint uVar8;
  ulong uVar9;
  uint uStack_2c;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  puVar4 = (undefined8 *)sp_el0;
  uStack_2c = 0xffffffff;
  uVar1 = (long)(param_2 << 8) >> 8;
  if (((*(byte *)((long)puVar4 + 0x6e) >> 5 & 1) != 0) ||
     (uVar9 = param_2, ((uint)*puVar4 >> 0x18 & 1) != 0)) {
    uVar9 = param_2 & uVar1;
  }
  bVar5 = 0xfffffffffffffffb < uVar9;
  uVar9 = uVar9 + 4;
  uVar2 = 0;
  if (!bVar5 || uVar9 == 0) {
    uVar2 = puVar4[8];
  }
  if (bVar5) {
    uVar9 = 0xffffffffffffffff;
  }
  if ((CARRY8(uVar9,~uVar2) || CARRY8(uVar9 + ~uVar2,(ulong)bVar5)) && uVar9 != uVar2 + !bVar5) {
    lVar6 = 4;
  }
  else {
    if ((param_2 & uVar1 & (puVar4[8] ^ 0xffffffffffffffff)) != 0) {
      param_2 = 0;
    }
    lVar6 = __arch_copy_from_user(&uStack_2c,param_2,4);
    if (lVar6 == 0) goto joined_r0xffffff80088b6e70/*zxw_write+0xc8*/;
  }
  memset((long)&lStack_28 - lVar6,0);
joined_r0xffffff80088b6e70/*zxw_write+0xc8*/:
  if ((int)uStack_2c < 0) {
    uVar7 = 0xffffffff;
    uVar3 = uStack_2c >> 0x1d & 3;
    uVar8 = 0xffffffff;
  }
  else {
    uVar8 = uStack_2c & 0xffff;
    uVar7 = uStack_2c >> 0x10 & 0x1fff;
    uVar3 = uStack_2c >> 0x1d;
  }
  serial_report_value(uVar3,uVar7,uVar8);
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_3;
}


