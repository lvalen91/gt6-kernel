/* Drv_TtlRx_TimingSel @ 0xffffff8008bc2288/*Drv_TtlRx_TimingSel*/ body ffffff8008bc2288-ffffff8008bc23a3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_TtlRx_TimingSel(ulong param_1)

{
  ushort uVar1;
  ushort uVar2;
  ushort uVar3;
  ushort uVar4;
  ushort uVar5;
  ushort uVar6;
  ushort uVar7;
  ushort uVar8;
  ushort uVar9;
  ushort uVar10;
  long lVar11;
  int iVar12;
  ushort uStack_88;
  ushort uStack_86;
  ushort uStack_84;
  ushort uStack_82;
  ushort uStack_80;
  ushort uStack_7e;
  ushort uStack_7c;
  ushort uStack_7a;
  ushort uStack_78;
  ushort uStack_76;
  long lStack_68;
  
  lVar11 = (param_1 & 0xff) * 0x16;
  lStack_68 = ___stack_chk_guard;
  uVar1 = *(ushort *)(lVar11 + -0x7ff5eb2176);
  uVar2 = *(ushort *)(lVar11 + -0x7ff5eb2178);
  uVar3 = *(ushort *)(lVar11 + -0x7ff5eb217c);
  uVar4 = *(ushort *)(lVar11 + -0x7ff5eb217e);
  uVar5 = *(ushort *)(lVar11 + -0x7ff5eb217a);
  uVar6 = *(ushort *)(lVar11 + -0x7ff5eb2180);
  uVar7 = *(ushort *)(lVar11 + -0x7ff5eb2182);
  uVar8 = *(ushort *)(lVar11 + -0x7ff5eb2186);
  uVar9 = *(ushort *)(&g_stTtlRxResolution + lVar11);
  uVar10 = *(ushort *)(lVar11 + -0x7ff5eb2184);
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
  printk((char *)0xffffff8009a33465/*<KERN_3>"self timing set:\n"*/);
  printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)uVar9,(ulong)uVar8,(ulong)uVar10,(ulong)uVar7,
         (ulong)uVar6);
  iVar12 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)uVar4,(ulong)uVar3,(ulong)uVar5,(ulong)uVar2,
                  (ulong)uVar1);
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar12);
  }
  return;
}


