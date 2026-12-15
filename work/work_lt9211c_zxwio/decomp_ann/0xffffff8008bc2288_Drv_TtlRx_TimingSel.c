/* Drv_TtlRx_TimingSel @ 0xffffff8008bc2288/*Drv_TtlRx_TimingSel*/ body ffffff8008bc2288-ffffff8008bc23a3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_TimingSel(ulong param_1)

{
  undefined2 uVar1;
  undefined2 uVar2;
  undefined2 uVar3;
  undefined2 uVar4;
  undefined2 uVar5;
  undefined2 uVar6;
  undefined2 uVar7;
  undefined2 uVar8;
  undefined2 uVar9;
  undefined2 uVar10;
  long lVar11;
  undefined2 uStack_88;
  undefined2 uStack_86;
  undefined2 uStack_84;
  undefined2 uStack_82;
  undefined2 uStack_80;
  undefined2 uStack_7e;
  undefined2 uStack_7c;
  undefined2 uStack_7a;
  undefined2 uStack_78;
  undefined2 uStack_76;
  long lStack_68;
  
  lVar11 = (param_1 & 0xff) * 0x16;
  lStack_68 = ___stack_chk_guard;
  uVar1 = *(undefined2 *)(lVar11 + -0x7ff5eb2176);
  uVar2 = *(undefined2 *)(lVar11 + -0x7ff5eb2178);
  uVar3 = *(undefined2 *)(lVar11 + -0x7ff5eb217c);
  uVar4 = *(undefined2 *)(lVar11 + -0x7ff5eb217e);
  uVar5 = *(undefined2 *)(lVar11 + -0x7ff5eb217a);
  uVar6 = *(undefined2 *)(lVar11 + -0x7ff5eb2180);
  uVar7 = *(undefined2 *)(lVar11 + -0x7ff5eb2182);
  uVar8 = *(undefined2 *)(lVar11 + -0x7ff5eb2186);
  uVar9 = *(undefined2 *)(&g_stTtlRxResolution + lVar11);
  uVar10 = *(undefined2 *)(lVar11 + -0x7ff5eb2184);
  uStack_88 = uVar9;
  uStack_86 = uVar8;
  uStack_84 = uVar10;
  uStack_82 = uVar7;
  uStack_80 = uVar6;
  uStack_7e = uVar4;
  uStack_7c = uVar3;
  uStack_7a = uVar5;
  uStack_78 = uVar2;
  uStack_76 = uVar1;
  Drv_TtlRx_TimingSet(&uStack_88);
  printk(0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
  printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar9,uVar8,uVar10,uVar7,uVar6);
  printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar4,uVar3,uVar5,uVar2,uVar1);
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


