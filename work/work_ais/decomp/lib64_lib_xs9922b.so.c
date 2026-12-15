// ==== FUNC __on_dlclose @ 00104000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00115000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00104010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC NiSdkClearEq @ 00104020 (fileoff-ish base 00100000)

void NiSdkClearEq(undefined8 param_1,undefined8 param_2)

{
  NiSdkConfigEq(param_1,param_2,0x1d,0,0);
  return;
}


// ==== FUNC NiSdkConfigEq @ 00104034 (fileoff-ish base 00100000)

void NiSdkConfigEq(byte param_1,byte param_2,uint param_3,byte param_4,uint param_5)

{
  uint uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined *puVar4;
  int iVar5;
  int iVar6;
  char *pcVar7;
  undefined2 uVar8;
  code *pcVar9;
  long lVar10;
  undefined *puVar11;
  undefined2 uVar12;
  undefined2 uVar13;
  undefined2 uVar14;
  
  puVar4 = PTR_gstNiCtx_00115208;
  if (param_3 < 0x17) {
    if (param_3 - 2 < 0x15) {
      lVar10 = *(long *)(&DAT_001032c0 + (long)(int)(param_3 - 2) * 8);
    }
    else {
      lVar10 = 0;
    }
    puVar11 = *(undefined **)
               (PTR_gauImageMapToEq_00115210 +
               lVar10 * 0x30 +
               (ulong)*(uint *)(PTR_gstNiCtx_00115208 +
                               (ulong)param_2 * 4 + (ulong)param_1 * 0x10 + 0x34c) * 0x120 + 0x10);
  }
  else {
    puVar11 = &DAT_0010324e;
  }
  uVar8 = 0;
  uVar2 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2e];
  uVar3 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2d];
  uVar14 = 0;
  uVar13 = 0;
  uVar12 = 0;
  param_5 = param_5 & 0xff;
  if ((param_5 != 0) && (puVar11 != (undefined *)0x0)) {
    uVar1 = (uint)param_4;
    uVar14 = *(undefined2 *)(puVar11 + (ulong)(param_5 + uVar1) * 2);
    uVar8 = *(undefined2 *)(puVar11 + (ulong)param_4 * 2);
    uVar13 = *(undefined2 *)(puVar11 + (ulong)(param_5 * 2 + uVar1) * 2);
    uVar12 = *(undefined2 *)(puVar11 + (ulong)(param_5 * 3 + uVar1) * 2);
  }
  iVar6 = (uint)param_2 * 0x10;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar9 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar9 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic write fuc!\n";
      goto LAB_00104188;
    }
  }
  else {
    iVar5 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(uVar3,uVar2,iVar6 + 0x4303,uVar8);
    if (((iVar5 != 0) && (pcVar9 = *(code **)(puVar4 + 0x48), pcVar9 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic write error!\n";
LAB_00104188:
      (*pcVar9)(pcVar7);
    }
  }
  if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
    pcVar9 = *(code **)(puVar4 + 0x48);
    if ((pcVar9 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic write fuc!\n";
      goto LAB_001041f4;
    }
  }
  else {
    iVar5 = (**(code **)(puVar4 + 0x30))(uVar3,uVar2,iVar6 + 0x4302,uVar14);
    if (((iVar5 != 0) && (pcVar9 = *(code **)(puVar4 + 0x48), pcVar9 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic write error!\n";
LAB_001041f4:
      (*pcVar9)(pcVar7);
    }
  }
  if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
    pcVar9 = *(code **)(puVar4 + 0x48);
    if ((pcVar9 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic write fuc!\n";
      goto LAB_00104260;
    }
  }
  else {
    iVar5 = (**(code **)(puVar4 + 0x30))(uVar3,uVar2,iVar6 + 0x4307,uVar13);
    if (((iVar5 != 0) && (pcVar9 = *(code **)(puVar4 + 0x48), pcVar9 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic write error!\n";
LAB_00104260:
      (*pcVar9)(pcVar7);
    }
  }
  if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
    pcVar9 = *(code **)(puVar4 + 0x48);
    if ((pcVar9 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001042d0;
    pcVar7 = "no iic write fuc!\n";
  }
  else {
    iVar6 = (**(code **)(puVar4 + 0x30))(uVar3,uVar2,iVar6 + 0x4306,uVar12);
    if (((iVar6 == 0) || (pcVar9 = *(code **)(puVar4 + 0x48), pcVar9 == (code *)0x0)) ||
       (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001042d0;
    pcVar7 = "iic write error!\n";
  }
  (*pcVar9)(pcVar7);
LAB_001042d0:
  puVar4[(ulong)param_2 + (ulong)param_1 * 4 + 0x3cc] = param_4;
  return;
}


// ==== FUNC NI_SDK_RecvCo485Buf @ 001042fc (fileoff-ish base 00100000)

undefined4 NI_SDK_RecvCo485Buf(byte param_1,uint param_2,long *param_3)

{
  undefined1 uVar1;
  undefined1 uVar2;
  uint uVar3;
  long lVar4;
  undefined *puVar5;
  undefined *puVar6;
  int iVar7;
  char *pcVar8;
  code *pcVar9;
  undefined4 uVar10;
  ulong uVar11;
  byte local_6c [4];
  long local_68;
  
  puVar5 = PTR_gstNiCtx_00115208;
  lVar4 = tpidr_el0;
  local_68 = *(long *)(lVar4 + 0x28);
  uVar10 = 0xe0228007;
  local_6c[0] = 0;
  if (*(int *)PTR_gstNiCtx_00115208 != 1) {
    uVar10 = 0xe0228008;
    goto LAB_00104538;
  }
  if ((param_3 == (long *)0x0) || (*param_3 == 0)) {
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
    }
    goto LAB_00104538;
  }
  if ((byte)PTR_gstNiCtx_00115208[0x2c] <= param_1) {
    uVar10 = 0xe0228001;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
    }
    goto LAB_00104538;
  }
  if (3 < (param_2 & 0xff)) {
    uVar10 = 0xe0228003;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
    }
    goto LAB_00104538;
  }
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
    (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
  }
  uVar3 = (param_2 & 0xff) << 0xc;
  uVar1 = puVar5[(ulong)param_1 * 2 + 0x2e];
  uVar2 = puVar5[(ulong)param_1 * 2 + 0x2d];
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar9 = *(code **)(puVar5 + 0x48);
    if ((pcVar9 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar8 = "no iic read fuc!\n";
      goto LAB_00104484;
    }
  }
  else {
    iVar7 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0x60e,local_6c);
    if (((iVar7 != 0) && (pcVar9 = *(code **)(puVar5 + 0x48), pcVar9 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar8 = "iic read error!\n";
LAB_00104484:
      (*pcVar9)(pcVar8);
    }
  }
  *(byte *)(param_3 + 1) = local_6c[0];
  puVar6 = PTR_genMsgLevel_00115218;
  if (local_6c[0] != 0) {
    uVar11 = 0;
    do {
      if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
        pcVar9 = *(code **)(puVar5 + 0x48);
        if (pcVar9 != (code *)0x0 && *(int *)puVar6 != 0) {
          pcVar8 = "no iic read fuc!\n";
          goto LAB_001044bc;
        }
      }
      else {
        iVar7 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0x60f,*param_3 + uVar11);
        if (((iVar7 != 0) && (pcVar9 = *(code **)(puVar5 + 0x48), pcVar9 != (code *)0x0)) &&
           (*(int *)puVar6 != 0)) {
          pcVar8 = "iic read error!\n";
LAB_001044bc:
          (*pcVar9)(pcVar8);
        }
      }
      uVar11 = uVar11 + 1;
    } while (uVar11 < local_6c[0]);
  }
  if (*(code **)(puVar5 + 0x58) != (code *)0x0) {
    (**(code **)(puVar5 + 0x58))();
  }
  uVar10 = 0;
LAB_00104538:
  if (*(long *)(lVar4 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar10;
}


// ==== FUNC NiSdkReadByte @ 00104574 (fileoff-ish base 00100000)

int NiSdkReadByte(void)

{
  undefined *puVar1;
  int iVar2;
  char *pcVar3;
  code *pcVar4;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
    iVar2 = -0x1fdd7ff9;
    pcVar4 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if (pcVar4 == (code *)0x0 || *(int *)PTR_genMsgLevel_00115218 == 0) {
      return -0x1fdd7ff9;
    }
    pcVar3 = "no iic read fuc!\n";
  }
  else {
    iVar2 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))();
    if (iVar2 == 0) {
      return 0;
    }
    pcVar4 = *(code **)(puVar1 + 0x48);
    if (pcVar4 == (code *)0x0) {
      return iVar2;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return iVar2;
    }
    pcVar3 = "iic read error!\n";
  }
  (*pcVar4)(pcVar3);
  return iVar2;
}


// ==== FUNC NI_SDK_SendCo485Buf @ 00104608 (fileoff-ish base 00100000)

undefined4 NI_SDK_SendCo485Buf(byte param_1,ulong param_2,long *param_3)

{
  uint uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined *puVar4;
  undefined *puVar5;
  int iVar6;
  char *pcVar7;
  code *pcVar8;
  uint uVar9;
  undefined4 uVar10;
  ulong uVar11;
  
  puVar4 = PTR_gstNiCtx_00115208;
  uVar10 = 0xe0228007;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if ((param_3 == (long *)0x0) || (*param_3 == 0)) {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
      }
    }
    else if (param_1 < (byte)PTR_gstNiCtx_00115208[0x2c]) {
      uVar1 = (uint)param_2 & 0xff;
      if (uVar1 < 4) {
        if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
        }
        puVar5 = PTR_genMsgLevel_00115218;
        if ((char)param_3[1] != '\0') {
          uVar11 = 0;
          uVar2 = puVar4[(ulong)param_1 * 2 + 0x2e];
          uVar3 = puVar4[(ulong)param_1 * 2 + 0x2d];
          do {
            if (*(int *)(puVar4 + (param_2 & 0xff) * 0xc + (ulong)param_1 * 0x30 + 0x360) - 9U < 0xe
               ) {
              uVar9 = (uint)*(byte *)(*param_3 + uVar11);
              uVar9 = (uVar9 & 0xaaaaaaaa) >> 1 | (uVar9 & 0x55555555) << 1;
              uVar9 = (uVar9 & 0xcccccccc) >> 2 | (uVar9 & 0x33333333) << 2;
              *(byte *)(*param_3 + uVar11) = (byte)(uVar9 >> 4) | (byte)((uVar9 & 0xf0f0f0f) << 4);
            }
            if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
              pcVar8 = *(code **)(puVar4 + 0x48);
              if ((pcVar8 != (code *)0x0) && (*(int *)puVar5 != 0)) {
                pcVar7 = "no iic write fuc!\n";
                goto LAB_00104764;
              }
            }
            else {
              iVar6 = (**(code **)(puVar4 + 0x30))
                                (uVar3,uVar2,uVar1 << 0xc | 0x60d,*(undefined1 *)(*param_3 + uVar11)
                                );
              if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar4 + 0x48), pcVar8 != (code *)0x0)) &&
                 (*(int *)puVar5 != 0)) {
                pcVar7 = "iic write error!\n";
LAB_00104764:
                (*pcVar8)(pcVar7);
              }
            }
            uVar11 = uVar11 + 1;
          } while (uVar11 < *(byte *)(param_3 + 1));
        }
        if (*(code **)(puVar4 + 0x58) != (code *)0x0) {
          (**(code **)(puVar4 + 0x58))();
        }
        uVar10 = 0;
      }
      else {
        uVar10 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
        }
      }
    }
    else {
      uVar10 = 0xe0228001;
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
    }
  }
  else {
    uVar10 = 0xe0228008;
  }
  return uVar10;
}


// ==== FUNC NiSdkWriteByte @ 00104820 (fileoff-ish base 00100000)

int NiSdkWriteByte(void)

{
  undefined *puVar1;
  int iVar2;
  char *pcVar3;
  code *pcVar4;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    iVar2 = -0x1fdd7ff9;
    pcVar4 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if (pcVar4 == (code *)0x0 || *(int *)PTR_genMsgLevel_00115218 == 0) {
      return -0x1fdd7ff9;
    }
    pcVar3 = "no iic write fuc!\n";
  }
  else {
    iVar2 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))();
    if (iVar2 == 0) {
      return 0;
    }
    pcVar4 = *(code **)(puVar1 + 0x48);
    if (pcVar4 == (code *)0x0) {
      return iVar2;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return iVar2;
    }
    pcVar3 = "iic write error!\n";
  }
  (*pcVar4)(pcVar3);
  return iVar2;
}


// ==== FUNC NI_SDK_AdaptPhaseEq @ 001048b4 (fileoff-ish base 00100000)

undefined8 NI_SDK_AdaptPhaseEq(ulong param_1,ulong param_2)

{
  undefined *puVar1;
  undefined8 uVar2;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (((uint)param_1 & 0xff) < (uint)(byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (((uint)param_2 & 0xff) < 4) {
        if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
        }
        if (*(int *)(puVar1 + (param_2 & 0xff) * 4 + (param_1 & 0xff) * 0x10 + 0x3bc) == 1) {
          NiSdkAdjustPhaseEq(param_1 & 0xffffffff,param_2 & 0xffffffff,
                             *(undefined4 *)
                              (puVar1 + (param_2 & 0xff) * 0xc + (param_1 & 0xff) * 0x30 + 0x364));
          if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
            (**(code **)(puVar1 + 0x58))();
          }
          uVar2 = 0;
        }
        else {
          if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
            (**(code **)(puVar1 + 0x58))();
          }
          uVar2 = 0xe022800a;
          if ((*(code **)(puVar1 + 0x48) != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0))
          {
            (**(code **)(puVar1 + 0x48))("video not congfig ok\n");
            uVar2 = 0xe022800a;
          }
        }
      }
      else {
        uVar2 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar2 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar2 = 0xe0228001;
    }
  }
  else {
    uVar2 = 0xe0228008;
  }
  return uVar2;
}


// ==== FUNC NiSdkAdjustPhaseEq @ 00104a14 (fileoff-ish base 00100000)

void NiSdkAdjustPhaseEq(ulong param_1,ulong param_2,uint param_3)

{
  uint *puVar1;
  undefined1 *puVar2;
  undefined1 *puVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  long lVar15;
  long lVar16;
  undefined *puVar17;
  int iVar18;
  int iVar19;
  char *pcVar20;
  uint uVar21;
  code *pcVar22;
  ulong uVar23;
  ulong uVar24;
  undefined1 uVar25;
  undefined1 uVar26;
  uint uVar27;
  ulong local_98 [2];
  undefined4 local_88;
  ulong local_80;
  int local_74;
  undefined8 local_70;
  long local_68;
  
  puVar17 = PTR_gstNiCtx_00115208;
  lVar15 = tpidr_el0;
  local_68 = *(long *)(lVar15 + 0x28);
  uVar23 = param_2 & 0xffffffff;
  local_70 = 0;
  local_74 = 0;
  lVar16 = (param_2 & 0xff) + (param_1 & 0xff) * 4;
  local_80 = 0;
  local_98[0] = 0;
  local_98[1] = 0;
  local_88 = 0;
  if (PTR_gstNiCtx_00115208[lVar16 + 0x3d0] != '\0') goto LAB_001057d4;
  uVar24 = param_1 & 0xffffffff;
  param_1 = param_1 & 0xff;
  puVar1 = (uint *)(PTR_u32PhaseEqFormatDict_00115220 + (ulong)param_3 * 0x10);
  uVar8 = *puVar1;
  uVar9 = puVar1[1];
  uVar7 = puVar1[2];
  uVar27 = puVar1[3];
  puVar2 = PTR_gstNiCtx_00115208 + param_1 * 2 + 0x2e;
  puVar3 = PTR_gstNiCtx_00115208 + param_1 * 2 + 0x2d;
  iVar19 = (int)param_2;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar22 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "no iic write fuc!\n";
      goto LAB_00104b24;
    }
  }
  else {
    iVar18 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(*puVar3,*puVar2,iVar19 << 0xc | 0xa60,4);
    if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "iic write error!\n";
LAB_00104b24:
      (*pcVar22)(pcVar20);
    }
  }
  uVar25 = *puVar2;
  uVar10 = iVar19 << 0xc;
  uVar26 = *puVar3;
  uVar4 = iVar19 << 0xc | 0xa5c;
  if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
    pcVar22 = *(code **)(puVar17 + 0x48);
    if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "no iic write fuc!\n";
      goto LAB_00104ba8;
    }
  }
  else {
    iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4,uVar27);
    if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "iic write error!\n";
LAB_00104ba8:
      (*pcVar22)(pcVar20);
    }
  }
  uVar11 = uVar10 | 0xa5d;
  if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
    pcVar22 = *(code **)(puVar17 + 0x48);
    if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "no iic write fuc!\n";
      goto LAB_00104c18;
    }
  }
  else {
    iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar27 >> 8);
    if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "iic write error!\n";
LAB_00104c18:
      (*pcVar22)(pcVar20);
    }
  }
  uVar12 = uVar10 | 0xa5e;
  if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
    pcVar22 = *(code **)(puVar17 + 0x48);
    if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "no iic write fuc!\n";
      goto LAB_00104c88;
    }
  }
  else {
    iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar12,uVar27 >> 0x10);
    if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "iic write error!\n";
LAB_00104c88:
      (*pcVar22)(pcVar20);
    }
  }
  uVar13 = uVar10 | 0xa5f;
  if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
    pcVar22 = *(code **)(puVar17 + 0x48);
    if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "no iic write fuc!\n";
      goto LAB_00104d08;
    }
  }
  else {
    iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar13,uVar27 >> 0x18);
    if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar20 = "iic write error!\n";
LAB_00104d08:
      (*pcVar22)(pcVar20);
    }
  }
  NiSdkGetLockStatus(uVar24,param_2 & 0xffffffff,&local_80);
  if ((local_80 & 0x10000) == 0) {
    NiSdkPhaseEqSet(uVar24,param_2 & 0xffffffff,param_3,uVar8);
    if (*(code **)(puVar17 + 0x40) != (code *)0x0) {
      (**(code **)(puVar17 + 0x40))(10);
    }
    NiSdkPhaseEqGetErr(uVar24,param_2 & 0xffffffff,(long)&local_70 + 4);
    uVar14 = uVar8 - local_70._4_4_;
    uVar5 = -uVar14;
    if (-1 < (int)uVar14) {
      uVar5 = uVar14;
    }
    if ((local_70._4_4_ <= uVar8 || param_3 - 0x17 < 0xfffffff2) && (0x50 < uVar5)) {
      uVar25 = *puVar2;
      uVar26 = *puVar3;
      uVar14 = uVar5 * uVar7 + uVar27;
      if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "no iic write fuc!\n";
          goto LAB_00104e00;
        }
      }
      else {
        iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00104e00:
          (*pcVar22)(pcVar20);
        }
      }
      if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "no iic write fuc!\n";
          goto LAB_00104e6c;
        }
      }
      else {
        iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar14 >> 8);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00104e6c:
          (*pcVar22)(pcVar20);
        }
      }
      if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "no iic write fuc!\n";
          goto LAB_00104ed8;
        }
      }
      else {
        iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar12,uVar14 >> 0x10);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00104ed8:
          (*pcVar22)(pcVar20);
        }
      }
      if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "no iic write fuc!\n";
          goto LAB_00104f54;
        }
      }
      else {
        iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar13,uVar14 >> 0x18);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00104f54:
          (*pcVar22)(pcVar20);
        }
      }
      if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "no iic write fuc!\n";
          goto LAB_00104fc0;
        }
      }
      else {
        iVar19 = (**(code **)(puVar17 + 0x30))(*puVar3,*puVar2,uVar10 | 0xa60,4);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00104fc0:
          (*pcVar22)(pcVar20);
        }
      }
      uVar7 = uVar27 - uVar5 * uVar7;
      if (*(code **)(puVar17 + 0x40) != (code *)0x0) {
        (**(code **)(puVar17 + 0x40))(10);
      }
      NiSdkPhaseEqGetErr(uVar24,uVar23,&local_70);
      uVar21 = uVar8 - (int)local_70;
      uVar6 = -uVar21;
      if (-1 < (int)uVar21) {
        uVar6 = uVar21;
      }
      if (uVar6 < 0x51) {
        uVar21 = 999;
        if (uVar5 <= uVar6) goto LAB_001052f8;
LAB_00105348:
        if (uVar6 < uVar21) {
          uVar25 = *puVar2;
          uVar26 = *puVar3;
          if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar17 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_00105554;
            }
          }
          else {
            iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4,uVar14);
            if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_00105554:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar17 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_00105628;
            }
          }
          else {
            iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar14 >> 8);
            if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_00105628:
              (*pcVar22)(pcVar20);
            }
          }
          pcVar22 = *(code **)(puVar17 + 0x30);
          uVar27 = uVar14;
          if (pcVar22 != (code *)0x0) goto LAB_001054f4;
LAB_00105634:
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105654;
          }
          goto LAB_00105658;
        }
        uVar25 = *puVar2;
        uVar26 = *puVar3;
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001055bc;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4,uVar7);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001055bc:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105690;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar7 >> 8);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105690:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001056fc;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar12,uVar7 >> 0x10);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001056fc:
            (*pcVar22)(pcVar20);
          }
        }
        pcVar22 = *(code **)(puVar17 + 0x30);
        if (pcVar22 == (code *)0x0) goto LAB_00105748;
LAB_00105718:
        iVar19 = (*pcVar22)(uVar26,uVar25,uVar13,uVar7 >> 0x18);
        if (((iVar19 == 0) || (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 == (code *)0x0)) ||
           (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010576c;
        pcVar20 = "iic write error!\n";
      }
      else {
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105088;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(*puVar3,*puVar2,uVar10 | 0xa60,0);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105088:
            (*pcVar22)(pcVar20);
          }
        }
        uVar25 = *puVar2;
        uVar26 = *puVar3;
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001050fc;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4,uVar7);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001050fc:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105168;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar7 >> 8);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105168:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001051d4;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar12,uVar7 >> 0x10);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001051d4:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105250;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar13,uVar7 >> 0x18);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105250:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001052b8;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(*puVar3,*puVar2,uVar10 | 0xa60,4);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001052b8:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x40) != (code *)0x0) {
          (**(code **)(puVar17 + 0x40))(10);
        }
        NiSdkPhaseEqGetErr(uVar24,uVar23,&local_74);
        uVar8 = uVar8 - local_74;
        uVar21 = -uVar8;
        if (-1 < (int)uVar8) {
          uVar21 = uVar8;
        }
        if (uVar6 < uVar5) goto LAB_00105348;
LAB_001052f8:
        if (uVar21 < uVar5) goto LAB_00105348;
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105410;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(*puVar3,*puVar2,uVar10 | 0xa60,4);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105410:
            (*pcVar22)(pcVar20);
          }
        }
        uVar25 = *puVar2;
        uVar26 = *puVar3;
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_00105480;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar4,uVar27);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_00105480:
            (*pcVar22)(pcVar20);
          }
        }
        if (*(code **)(puVar17 + 0x30) == (code *)0x0) {
          pcVar22 = *(code **)(puVar17 + 0x48);
          if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "no iic write fuc!\n";
            goto LAB_001054e8;
          }
        }
        else {
          iVar19 = (**(code **)(puVar17 + 0x30))(uVar26,uVar25,uVar11,uVar27 >> 8);
          if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar20 = "iic write error!\n";
LAB_001054e8:
            (*pcVar22)(pcVar20);
          }
        }
        pcVar22 = *(code **)(puVar17 + 0x30);
        if (pcVar22 == (code *)0x0) goto LAB_00105634;
LAB_001054f4:
        iVar19 = (*pcVar22)(uVar26,uVar25,uVar12,uVar27 >> 0x10);
        if (((iVar19 != 0) && (pcVar22 = *(code **)(puVar17 + 0x48), pcVar22 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar20 = "iic write error!\n";
LAB_00105654:
          (*pcVar22)(pcVar20);
        }
LAB_00105658:
        pcVar22 = *(code **)(puVar17 + 0x30);
        if (pcVar22 != (code *)0x0) {
          uVar7 = uVar27;
          goto LAB_00105718;
        }
LAB_00105748:
        pcVar22 = *(code **)(puVar17 + 0x48);
        if ((pcVar22 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010576c;
        pcVar20 = "no iic write fuc!\n";
      }
      (*pcVar22)(pcVar20);
    }
LAB_0010576c:
    if (param_3 == 9) {
      local_98[0] = local_98[0] & 0xffffffff00000000;
      puVar17[(param_2 & 0xff) * 0x14 + param_1 * 0x50 + 0x303] = 0xfc;
      NiSdkSetImgAttr(uVar24,uVar23,local_98,9);
    }
    puVar17[lVar16 + 0x3d0] = 1;
  }
  NiSdkPhaseEqSet(uVar24,uVar23,param_3,uVar9);
LAB_001057d4:
  if (*(long *)(lVar15 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NI_SDK_AdaptEqLevel @ 0010580c (fileoff-ish base 00100000)

undefined8 NI_SDK_AdaptEqLevel(ulong param_1,ulong param_2,undefined4 param_3,uint param_4)

{
  undefined *puVar1;
  undefined8 uVar2;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (((uint)param_1 & 0xff) < (uint)(byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (((uint)param_2 & 0xff) < 4) {
        if ((param_4 & 0xff) < 0x28) {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          if (*(int *)(puVar1 + (param_2 & 0xff) * 4 + (param_1 & 0xff) * 0x10 + 0x3bc) == 1) {
            NiSdkSetEqAuto(param_1 & 0xffffffff,param_2 & 0xffffffff,
                           *(undefined4 *)
                            (puVar1 + (param_2 & 0xff) * 0xc + (param_1 & 0xff) * 0x30 + 0x364),
                           param_3,param_4);
            if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
              (**(code **)(puVar1 + 0x58))();
            }
            uVar2 = 0;
          }
          else {
            if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
              (**(code **)(puVar1 + 0x58))();
            }
            uVar2 = 0xe022800a;
            if ((*(code **)(puVar1 + 0x48) != (code *)0x0) &&
               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              (**(code **)(puVar1 + 0x48))("video not congfig ok\n");
              uVar2 = 0xe022800a;
            }
          }
        }
        else {
          uVar2 = 0xe0228004;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8EqLevel param error\n");
            uVar2 = 0xe0228004;
          }
        }
      }
      else {
        uVar2 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar2 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar2 = 0xe0228001;
    }
  }
  else {
    uVar2 = 0xe0228008;
  }
  return uVar2;
}


// ==== FUNC NiSdkSetEqAuto @ 001059c0 (fileoff-ish base 00100000)

void NiSdkSetEqAuto(uint param_1,ulong param_2,int param_3,int param_4,ulong param_5)

{
  uint *puVar1;
  uint uVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  char cVar8;
  uint uVar9;
  long lVar10;
  undefined *puVar11;
  undefined *puVar12;
  int iVar13;
  int iVar14;
  char *pcVar15;
  code *pcVar16;
  ulong uVar17;
  uint uVar18;
  long lVar19;
  ulong uVar20;
  long lVar21;
  undefined1 *puVar22;
  uint uVar23;
  ulong uVar24;
  ulong uVar25;
  undefined1 *puVar26;
  ulong uVar27;
  uint local_6c;
  long local_68;
  
  puVar11 = PTR_gstNiCtx_00115208;
  lVar10 = tpidr_el0;
  uVar24 = param_2 & 0xffffffff;
  uVar25 = (ulong)param_1;
  local_68 = *(long *)(lVar10 + 0x28);
  if (param_4 == 1) {
    NiSdkConfigEq(uVar25,uVar24,0x1d,0,0);
    uVar20 = uVar25 & 0xff;
    lVar19 = (param_2 & 0xff) * 4 + (uVar25 & 0xff) * 0x10;
    uVar9 = param_3 - 2;
    local_6c = 0;
    if (uVar9 < 0x15) {
      lVar21 = *(long *)(&DAT_001032c0 + (long)(int)uVar9 * 8);
    }
    else {
      lVar21 = 0;
    }
    uVar2 = *(uint *)(PTR_gau32Eq2Thr_00115228 +
                     lVar21 * 4 + (ulong)*(uint *)(puVar11 + lVar19 + 0x34c) * 0x18);
    uVar18 = (uint)param_2 & 0xff;
    if (*(code **)(puVar11 + 0x30) == (code *)0x0) {
      pcVar16 = *(code **)(puVar11 + 0x48);
      if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar15 = "no iic write fuc!\n";
        goto LAB_00105b2c;
      }
    }
    else {
      iVar13 = (**(code **)(puVar11 + 0x30))
                         (puVar11[uVar20 * 2 + 0x2d],puVar11[uVar20 * 2 + 0x2e],
                          uVar18 << 0xc | 0x147,0);
      if (((iVar13 != 0) &&
          (pcVar16 = *(code **)(PTR_gstNiCtx_00115208 + 0x48), pcVar16 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar15 = "iic write error!\n";
LAB_00105b2c:
        (*pcVar16)(pcVar15);
      }
    }
    NiSdkGetLoss(param_1,uVar24,&local_6c);
    puVar12 = PTR_gstNiCtx_00115208;
    uVar23 = local_6c;
    if (uVar2 < local_6c) {
      iVar13 = uVar18 * 0x10;
      uVar3 = puVar11[uVar20 * 2 + 0x2e];
      uVar4 = puVar11[uVar20 * 2 + 0x2d];
      uVar5 = PTR_gau8Eq2PreSetVal_00115230[lVar21 * 4 + 1];
      uVar6 = PTR_gau8Eq2PreSetVal_00115230[lVar21 * 4 + 2];
      uVar7 = PTR_gau8Eq2PreSetVal_00115230[lVar21 * 4 + 3];
      if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
        pcVar16 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
        if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "no iic write fuc!\n";
          goto LAB_00105bf0;
        }
      }
      else {
        iVar14 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))
                           (uVar4,uVar3,iVar13 + 0x4303,PTR_gau8Eq2PreSetVal_00115230[lVar21 * 4]);
        if (((iVar14 != 0) && (pcVar16 = *(code **)(puVar12 + 0x48), pcVar16 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "iic write error!\n";
LAB_00105bf0:
          (*pcVar16)(pcVar15);
        }
      }
      if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
        pcVar16 = *(code **)(puVar12 + 0x48);
        if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "no iic write fuc!\n";
          goto LAB_00105c64;
        }
      }
      else {
        iVar14 = (**(code **)(puVar12 + 0x30))(uVar4,uVar3,iVar13 + 0x4302,uVar5);
        if (((iVar14 != 0) && (pcVar16 = *(code **)(puVar12 + 0x48), pcVar16 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "iic write error!\n";
LAB_00105c64:
          (*pcVar16)(pcVar15);
        }
      }
      if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
        pcVar16 = *(code **)(puVar12 + 0x48);
        if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "no iic write fuc!\n";
          goto LAB_00105cd0;
        }
      }
      else {
        iVar14 = (**(code **)(puVar12 + 0x30))(uVar4,uVar3,iVar13 + 0x4307,uVar6);
        if (((iVar14 != 0) && (pcVar16 = *(code **)(puVar12 + 0x48), pcVar16 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "iic write error!\n";
LAB_00105cd0:
          (*pcVar16)(pcVar15);
        }
      }
      if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
        pcVar16 = *(code **)(puVar12 + 0x48);
        if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "no iic write fuc!\n";
          goto LAB_00105d44;
        }
      }
      else {
        iVar13 = (**(code **)(puVar12 + 0x30))(uVar4,uVar3,iVar13 + 0x4306,uVar7);
        if (((iVar13 != 0) && (pcVar16 = *(code **)(puVar12 + 0x48), pcVar16 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar15 = "iic write error!\n";
LAB_00105d44:
          (*pcVar16)(pcVar15);
        }
      }
      if (*(code **)(puVar12 + 0x40) != (code *)0x0) {
        (**(code **)(puVar12 + 0x40))(1);
      }
      NiSdkGetLoss(uVar25,uVar24,&local_6c);
      uVar23 = local_6c + 0x2000;
      NiSdkConfigEq(uVar25,uVar24,0x1d,0,0);
    }
    uVar17 = (ulong)*(uint *)(puVar11 + lVar19 + 0x34c);
    if (uVar9 < 0x15) {
      lVar19 = *(long *)(&DAT_001032c0 + (long)(int)uVar9 * 8);
    }
    else {
      lVar19 = 0;
    }
    lVar21 = 0;
    do {
      uVar9 = *(uint *)(*(long *)(PTR_gauImageMapToEq_00115210 + lVar19 * 0x30 + uVar17 * 0x120 + 8)
                        + lVar21 * 4 + 4);
      if (uVar23 < uVar9) {
        uVar18 = (uint)lVar21;
        if (uVar9 - uVar23 <
            uVar23 - *(int *)(*(long *)(PTR_gauImageMapToEq_00115210 +
                                       lVar19 * 0x30 + uVar17 * 0x120 + 8) + lVar21 * 4)) {
          uVar18 = uVar18 + 1;
        }
        param_5 = (ulong)uVar18;
        goto LAB_00105e10;
      }
      lVar21 = lVar21 + 1;
    } while (lVar21 != 0x27);
    param_5 = 0x28;
  }
  else {
    uVar20 = (ulong)param_1 & 0xff;
    uVar17 = (ulong)*(uint *)(PTR_gstNiCtx_00115208 +
                             (param_2 & 0xff) * 4 + (ulong)(byte)param_1 * 0x10 + 0x34c);
  }
LAB_00105e10:
  puVar11 = PTR_gauImageMapToEq_00115210;
  uVar9 = param_3 - 2;
  if (uVar9 < 0x15) {
    lVar19 = *(long *)(&DAT_001032c0 + (long)(int)uVar9 * 8);
  }
  else {
    lVar19 = 0;
  }
  uVar27 = param_5 & 0xff;
  puVar1 = (uint *)(PTR_gstNiCtx_00115208 + (param_2 & 0xff) * 4 + uVar20 * 0x10 + 0x34c);
  uVar18 = (uint)param_2 << 0xc;
  puVar26 = PTR_gstNiCtx_00115208 + uVar20 * 2 + 0x2e;
  uVar3 = *puVar26;
  puVar22 = PTR_gstNiCtx_00115208 + uVar20 * 2 + 0x2d;
  uVar4 = *puVar22;
  cVar8 = *(char *)(*(long *)(PTR_gauImageMapToEq_00115210 + lVar19 * 0x30 + uVar17 * 0x120 + 0x18)
                   + uVar27);
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar16 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar16 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar15 = "no iic write fuc!\n";
      goto LAB_00105f18;
    }
  }
  else {
    iVar13 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))
                       (uVar4,uVar3,uVar18 | 0x102,
                        *(undefined1 *)
                         (*(long *)(PTR_gauImageMapToEq_00115210 +
                                   lVar19 * 0x30 + uVar17 * 0x120 + 0x20) + uVar27));
    if (((iVar13 != 0) &&
        (pcVar16 = *(code **)(PTR_gstNiCtx_00115208 + 0x48), pcVar16 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar15 = "iic write error!\n";
LAB_00105f18:
      (*pcVar16)(pcVar15);
    }
  }
  NiSdkWriteRegBit(uVar4,uVar3,uVar18 | 0x105,5,5,cVar8 == '\0');
  puVar12 = PTR_gstNiCtx_00115208;
  if (uVar9 < 0x15) {
    lVar19 = *(long *)(&DAT_001032c0 + (long)(int)uVar9 * 8);
  }
  else {
    lVar19 = 0;
  }
  uVar3 = *(undefined1 *)
           (*(long *)(puVar11 + lVar19 * 0x30 + (ulong)*puVar1 * 0x120 + 0x28) + uVar27);
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar16 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar16 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00105ffc;
    pcVar15 = "no iic write fuc!\n";
  }
  else {
    iVar13 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(*puVar22,*puVar26,uVar18 | 0x108,uVar3);
    if (((iVar13 == 0) || (pcVar16 = *(code **)(puVar12 + 0x48), pcVar16 == (code *)0x0)) ||
       (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00105ffc;
    pcVar15 = "iic write error!\n";
  }
  (*pcVar16)(pcVar15);
LAB_00105ffc:
  puVar12[(param_2 & 0xff) * 0x14 + uVar20 * 0x50 + 0x302] = uVar3;
  NiSdkConfigEq(uVar25,uVar24,param_3,param_5,0x28);
  if (*(long *)(lVar10 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NI_SDK_GetEqLevel @ 0010606c (fileoff-ish base 00100000)

undefined8 NI_SDK_GetEqLevel(byte param_1,byte param_2,undefined1 *param_3)

{
  undefined *puVar1;
  undefined8 uVar2;
  code *pcVar3;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (param_1 < (byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (param_2 < 4) {
        if (param_3 == (undefined1 *)0x0) {
          uVar2 = 0xe0228007;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
            uVar2 = 0xe0228007;
          }
        }
        else {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          *param_3 = puVar1[(ulong)param_2 + (ulong)param_1 * 4 + 0x3cc];
          pcVar3 = *(code **)(puVar1 + 0x58);
          if (pcVar3 != (code *)0x0) {
            (*pcVar3)();
          }
          uVar2 = 0;
        }
      }
      else {
        uVar2 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar2 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar2 = 0xe0228001;
    }
  }
  else {
    uVar2 = 0xe0228008;
  }
  return uVar2;
}


// ==== FUNC NI_SDK_SetFreeRun @ 001061a4 (fileoff-ish base 00100000)

undefined8 NI_SDK_SetFreeRun(ulong param_1,uint param_2,uint *param_3,int param_4)

{
  uint uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined *puVar4;
  undefined8 uVar5;
  
  puVar4 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (((uint)param_1 & 0xff) < (uint)(byte)PTR_gstNiCtx_00115208[0x2c]) {
      uVar1 = param_2 & 0xff;
      if (uVar1 < 4) {
        if (param_3 == (uint *)0x0) {
          uVar5 = 0xe0228007;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
            uVar5 = 0xe0228007;
          }
        }
        else if ((*param_3 < 8) && (param_3[1] < 0x1d)) {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          uVar2 = puVar4[(param_1 & 0xff) * 2 + 0x2e];
          uVar3 = puVar4[(param_1 & 0xff) * 2 + 0x2d];
          NiSdkSetFreeRun(param_1 & 0xffffffff,param_2,param_3,param_4);
          if (param_4 == 1) {
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0x158,1);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0xa60,0);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0xa88,0x20);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0x121,0x5a);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0x122,0x4b);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0x125,0x73);
            NiSdkWriteByte(uVar3,uVar2,uVar1 << 0xc | 0x126,0x4c);
            NiSdkSetVoBuffer(param_1 & 0xffffffff,param_2);
          }
          if (*(code **)(puVar4 + 0x58) != (code *)0x0) {
            (**(code **)(puVar4 + 0x58))();
          }
          uVar5 = 0;
        }
        else {
          uVar5 = 0xe0228004;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("stFreeRunAttr param error\n");
            uVar5 = 0xe0228004;
          }
        }
      }
      else {
        uVar5 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar5 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar5 = 0xe0228001;
    }
  }
  else {
    uVar5 = 0xe0228008;
  }
  return uVar5;
}


// ==== FUNC NiSdkSetFreeRun @ 001063fc (fileoff-ish base 00100000)

void NiSdkSetFreeRun(byte param_1,int param_2,undefined4 *param_3,int param_4)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  undefined *puVar8;
  int iVar9;
  char *pcVar10;
  undefined1 uVar11;
  undefined8 uVar12;
  undefined8 uVar13;
  undefined8 uVar14;
  code *UNRECOVERED_JUMPTABLE;
  undefined4 uVar15;
  uint *puVar16;
  undefined1 *puVar17;
  uint uVar18;
  undefined1 *puVar19;
  
  puVar8 = PTR_gstNiCtx_00115208;
  puVar17 = PTR_gstNiCtx_00115208 + (ulong)param_1 * 2 + 0x2d;
  uVar6 = *puVar17;
  puVar19 = PTR_gstNiCtx_00115208 + (ulong)param_1 * 2 + 0x2e;
  uVar7 = *puVar19;
  if (*(int *)(PTR_gstNiCtx_00115208 + (ulong)param_1 * 4 + 8) == 0) {
    uVar1 = param_2 << 0xc;
    uVar18 = param_2 << 0xc | 0x504;
    NiSdkWriteRegBit(uVar6,uVar7,uVar18,4,6,*param_3);
    NiSdkWriteRegBit(uVar6,uVar7,uVar18,2,2,0);
    NiSdkWriteRegBit(uVar6,uVar7,uVar18,4,6,*param_3);
    uVar18 = param_3[1];
    if (uVar18 - 0x17 < 2) {
      uVar12 = 5;
      uVar13 = 6;
      uVar14 = 3;
    }
    else if (uVar18 - 0x19 < 4) {
      uVar12 = 5;
      uVar13 = 6;
      uVar14 = 1;
    }
    else {
      if (uVar18 < 0x17) {
        uVar11 = (&DAT_00103390)[(int)uVar18];
        UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x30);
        if (UNRECOVERED_JUMPTABLE == (code *)0x0) goto LAB_00106688;
LAB_00106640:
        iVar9 = (*UNRECOVERED_JUMPTABLE)(uVar6,uVar7,uVar1 | 0x503,uVar11);
        if (((iVar9 != 0) &&
            (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0
            )) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar10 = "iic write error!\n";
          goto LAB_001066a8;
        }
      }
      else {
        uVar11 = 0xff;
        UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x30);
        if (UNRECOVERED_JUMPTABLE != (code *)0x0) goto LAB_00106640;
LAB_00106688:
        UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
        if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar10 = "no iic write fuc!\n";
LAB_001066a8:
          (*UNRECOVERED_JUMPTABLE)(pcVar10);
        }
      }
      NiSdkWriteRegBit(uVar6,uVar7,uVar1 | 0x50e,5,6,0);
      uVar12 = 2;
      uVar13 = 4;
      uVar14 = 7;
    }
    NiSdkWriteRegBit(uVar6,uVar7,uVar1 | 0x50e,uVar12,uVar13,uVar14);
  }
  else if (*(int *)(PTR_gstNiCtx_00115208 + (ulong)param_1 * 4 + 8) == 1) {
    if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
      UNRECOVERED_JUMPTABLE = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "no iic write fuc!\n";
        goto LAB_0010658c;
      }
    }
    else {
      iVar9 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))
                        (uVar6,uVar7,param_2 << 0xc | 0xe11,*param_3);
      if (((iVar9 != 0) &&
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
         && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "iic write error!\n";
LAB_0010658c:
        (*UNRECOVERED_JUMPTABLE)(pcVar10);
      }
    }
    if (param_3[1] - 1 < 0x1c) {
      uVar11 = (&DAT_00103368)[(int)(param_3[1] - 1)];
      UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x30);
      if (UNRECOVERED_JUMPTABLE == (code *)0x0) goto LAB_001065fc;
LAB_001065b4:
      iVar9 = (*UNRECOVERED_JUMPTABLE)(uVar6,uVar7,param_2 << 0xc | 0xe12,uVar11);
      if (((iVar9 == 0) ||
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0))
         || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001066ec;
      pcVar10 = "iic write error!\n";
    }
    else {
      uVar11 = 1;
      UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x30);
      if (UNRECOVERED_JUMPTABLE != (code *)0x0) goto LAB_001065b4;
LAB_001065fc:
      UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
      if ((UNRECOVERED_JUMPTABLE == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0))
      goto LAB_001066ec;
      pcVar10 = "no iic write fuc!\n";
    }
    (*UNRECOVERED_JUMPTABLE)(pcVar10);
  }
LAB_001066ec:
  uVar18 = param_2 << 0xc;
  uVar15 = 0;
  if (param_4 != 0) {
    uVar15 = 3;
  }
  NiSdkWriteRegBit(uVar6,uVar7,uVar18 | 0x502,5,6,uVar15);
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106784;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar6,uVar7,uVar18 | 0xe10,param_4);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106784:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  uVar5 = param_3[1];
  uVar6 = *puVar19;
  puVar16 = (uint *)(PTR_gstNiVdpTestModeAttr_00115238 + (ulong)uVar5 * 0x18);
  uVar1 = *puVar16;
  uVar3 = puVar16[1];
  uVar2 = puVar16[2];
  uVar4 = puVar16[3];
  uVar7 = *puVar17;
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106824;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15a,uVar2);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106824:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106890;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15b,uVar2 >> 8 & 0x3f);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106890:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_001068fc;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15c,uVar4);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_001068fc:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106968;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15d,uVar4 >> 8 & 0x3f);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106968:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_001069d4;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15e,uVar1);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_001069d4:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106a40;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x15f,uVar1 >> 8 & 0x3f);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106a40:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106aac;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x160,uVar3);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106aac:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106b18;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x161,uVar3 >> 8 & 0x3f);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106b18:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106b84;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x162,0xeb);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106b84:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106bf8;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x163,0x80);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106bf8:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "no iic write fuc!\n";
      goto LAB_00106c64;
    }
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x164,0x80);
    if (((iVar9 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar10 = "iic write error!\n";
LAB_00106c64:
      (*UNRECOVERED_JUMPTABLE)(pcVar10);
    }
  }
  if (uVar5 - 0x17 < 6) {
    if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
      UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
      if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "no iic write fuc!\n";
        goto LAB_00106d34;
      }
    }
    else {
      iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x165,0xff);
      if (((iVar9 != 0) &&
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
         && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "iic write error!\n";
LAB_00106d34:
        (*UNRECOVERED_JUMPTABLE)(pcVar10);
      }
    }
    if (*(code **)(puVar8 + 0x30) == (code *)0x0) goto LAB_00106dcc;
    iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x166,uVar5 - 0x17);
joined_r0x00106da4:
    if (((iVar9 == 0) ||
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0))
       || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00106df0;
    pcVar10 = "iic write error!\n";
  }
  else {
    if (0x16 < uVar5) goto LAB_00106df0;
    if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
      UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
      if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "no iic write fuc!\n";
        goto LAB_00106d80;
      }
    }
    else {
      iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x165,(&DAT_00103390)[(int)uVar5]);
      if (((iVar9 != 0) &&
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
         && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "iic write error!\n";
LAB_00106d80:
        (*UNRECOVERED_JUMPTABLE)(pcVar10);
      }
    }
    if (*(code **)(puVar8 + 0x30) != (code *)0x0) {
      iVar9 = (**(code **)(puVar8 + 0x30))(uVar7,uVar6,uVar18 | 0x166,0xf);
      goto joined_r0x00106da4;
    }
LAB_00106dcc:
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if ((UNRECOVERED_JUMPTABLE == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0))
    goto LAB_00106df0;
    pcVar10 = "no iic write fuc!\n";
  }
  (*UNRECOVERED_JUMPTABLE)(pcVar10);
LAB_00106df0:
  if (*(code **)(puVar8 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48);
    if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
      return;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return;
    }
    pcVar10 = "no iic write fuc!\n";
  }
  else {
    iVar9 = (**(code **)(puVar8 + 0x30))(*puVar17,*puVar19,uVar18 | 0x159,param_4);
    if (((iVar9 == 0) ||
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar8 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0))
       || (*(int *)PTR_genMsgLevel_00115218 == 0)) {
      return;
    }
    pcVar10 = "iic write error!\n";
  }
                    /* WARNING: Could not recover jumptable at 0x00106e7c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(pcVar10);
  return;
}


// ==== FUNC NiSdkSetVoBuffer @ 00106ea4 (fileoff-ish base 00100000)

void NiSdkSetVoBuffer(byte param_1,int param_2)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined *puVar3;
  int iVar4;
  char *pcVar5;
  code *UNRECOVERED_JUMPTABLE;
  
  puVar3 = PTR_gstNiCtx_00115208;
  uVar1 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2d];
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((UNRECOVERED_JUMPTABLE == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0))
    goto LAB_00106f3c;
    pcVar5 = "no iic write fuc!\n";
  }
  else {
    iVar4 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(uVar2,uVar1,param_2 << 0xc | 0x505,0);
    if (((iVar4 == 0) ||
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar3 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0))
       || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00106f3c;
    pcVar5 = "iic write error!\n";
  }
  (*UNRECOVERED_JUMPTABLE)(pcVar5);
LAB_00106f3c:
  if (*(code **)(puVar3 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(puVar3 + 0x48);
    if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
      return;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return;
    }
    pcVar5 = "no iic write fuc!\n";
  }
  else {
    iVar4 = (**(code **)(puVar3 + 0x30))(uVar2,uVar1,param_2 << 0xc | 0x506,0);
    if (((iVar4 == 0) ||
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar3 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0))
       || (*(int *)PTR_genMsgLevel_00115218 == 0)) {
      return;
    }
    pcVar5 = "iic write error!\n";
  }
                    /* WARNING: Could not recover jumptable at 0x00106fb4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(pcVar5);
  return;
}


// ==== FUNC NI_SDK_SetImgAttr @ 00106fcc (fileoff-ish base 00100000)

undefined8 NI_SDK_SetImgAttr(ulong param_1,ulong param_2,long param_3)

{
  undefined *puVar1;
  undefined8 uVar2;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (((uint)param_1 & 0xff) < (uint)(byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (((uint)param_2 & 0xff) < 4) {
        if (param_3 == 0) {
          uVar2 = 0xe0228007;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
            uVar2 = 0xe0228007;
          }
        }
        else if (*(byte *)(param_3 + 10) < 0x20) {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          if (*(int *)(puVar1 + (param_2 & 0xff) * 4 + (param_1 & 0xff) * 0x10 + 0x3bc) == 1) {
            NiSdkSetImgAttr(param_1 & 0xffffffff,param_2 & 0xffffffff,param_3,
                            *(undefined4 *)
                             (puVar1 + (param_2 & 0xff) * 0xc + (param_1 & 0xff) * 0x30 + 0x360));
            if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
              (**(code **)(puVar1 + 0x58))();
            }
            uVar2 = 0;
          }
          else {
            if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
              (**(code **)(puVar1 + 0x58))();
            }
            uVar2 = 0xe022800a;
            if ((*(code **)(puVar1 + 0x48) != (code *)0x0) &&
               (1 < *(uint *)PTR_genMsgLevel_00115218)) {
              (**(code **)(puVar1 + 0x48))("video not congfig ok\n");
              uVar2 = 0xe022800a;
            }
          }
        }
        else {
          uVar2 = 0xe0228004;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("stVideoColor param error");
            uVar2 = 0xe0228004;
          }
        }
      }
      else {
        uVar2 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar2 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar2 = 0xe0228001;
    }
  }
  else {
    uVar2 = 0xe0228008;
  }
  return uVar2;
}


// ==== FUNC NiSdkSetImgAttr @ 001071b0 (fileoff-ish base 00100000)

void NiSdkSetImgAttr(byte param_1,ulong param_2,int *param_3,int param_4)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  char cVar4;
  undefined1 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  undefined1 uVar8;
  undefined1 uVar9;
  undefined1 uVar10;
  undefined1 uVar11;
  uint uVar12;
  long lVar13;
  undefined *puVar14;
  int iVar15;
  char *pcVar16;
  undefined8 uVar17;
  undefined8 uVar18;
  undefined8 uVar19;
  ulong uVar20;
  code *pcVar21;
  
  puVar14 = PTR_gstNiCtx_00115208;
  uVar20 = (ulong)param_1;
  if (*param_3 == 1) {
    uVar5 = (undefined1)param_3[1];
    uVar1 = *(undefined1 *)((long)param_3 + 6);
    lVar13 = (param_2 & 0xff) * 0x14 + uVar20 * 0x50;
    uVar2 = *(undefined1 *)((long)param_3 + 5);
    uVar3 = *(undefined1 *)((long)param_3 + 7);
    cVar4 = *(char *)((long)param_3 + 10);
    PTR_gstNiCtx_00115208[lVar13 + 0x2ac] = 1;
    puVar14[lVar13 + 0x2ad] = *(undefined1 *)((long)param_3 + 1);
    puVar14[lVar13 + 0x2ae] = *(undefined1 *)((long)param_3 + 2);
    puVar14[lVar13 + 0x2af] = *(undefined1 *)((long)param_3 + 3);
    puVar14[lVar13 + 0x2b0] = (char)param_3[1];
    puVar14[lVar13 + 0x2b1] = *(undefined1 *)((long)param_3 + 5);
    puVar14[lVar13 + 0x2b2] = *(undefined1 *)((long)param_3 + 6);
    puVar14[lVar13 + 0x2b3] = *(undefined1 *)((long)param_3 + 7);
    puVar14[lVar13 + 0x2b4] = (char)param_3[2];
    puVar14[lVar13 + 0x2b5] = *(undefined1 *)((long)param_3 + 9);
    puVar14[lVar13 + 0x2b6] = *(undefined1 *)((long)param_3 + 10);
    puVar14[lVar13 + 0x2b7] = *(undefined1 *)((long)param_3 + 0xb);
  }
  else {
    lVar13 = (param_2 & 0xff) * 0x14 + uVar20 * 0x50;
    uVar5 = PTR_gstNiCtx_00115208[lVar13 + 0x300];
    uVar2 = PTR_gstNiCtx_00115208[lVar13 + 0x301];
    uVar1 = PTR_gstNiCtx_00115208[lVar13 + 0x302];
    uVar3 = PTR_gstNiCtx_00115208[lVar13 + 0x303];
    cVar4 = PTR_gstNiCtx_00115208[lVar13 + 0x306];
  }
  uVar6 = puVar14[(ulong)param_1 * 2 + 0x2e];
  uVar7 = puVar14[(ulong)param_1 * 2 + 0x2d];
  if (param_3[3] == 1) {
    uVar11 = (undefined1)param_3[4];
    uVar8 = *(undefined1 *)((long)param_3 + 0x11);
    lVar13 = (param_2 & 0xff) * 0x14 + uVar20 * 0x50;
    uVar9 = *(undefined1 *)((long)param_3 + 0x12);
    uVar10 = *(undefined1 *)((long)param_3 + 0x13);
    puVar14[lVar13 + 0x2b8] = 1;
    puVar14[lVar13 + 0x2b9] = *(undefined1 *)((long)param_3 + 0xd);
    puVar14[lVar13 + 0x2ba] = *(undefined1 *)((long)param_3 + 0xe);
    puVar14[lVar13 + 699] = *(undefined1 *)((long)param_3 + 0xf);
    puVar14[lVar13 + 700] = (char)param_3[4];
    puVar14[lVar13 + 0x2bd] = *(undefined1 *)((long)param_3 + 0x11);
    puVar14[lVar13 + 0x2be] = *(undefined1 *)((long)param_3 + 0x12);
    puVar14[lVar13 + 0x2bf] = *(undefined1 *)((long)param_3 + 0x13);
  }
  else {
    lVar13 = (param_2 & 0xff) * 0x14 + uVar20 * 0x50;
    uVar11 = puVar14[lVar13 + 0x30c];
    uVar8 = puVar14[lVar13 + 0x30d];
    uVar9 = puVar14[lVar13 + 0x30e];
    uVar10 = puVar14[lVar13 + 0x30f];
  }
  uVar12 = (int)param_2 << 0xc;
  pcVar21 = *(code **)(puVar14 + 0x30);
  if (param_4 - 0x17U < 6) {
    if (pcVar21 == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_00107410;
      }
    }
    else {
      iVar15 = (*pcVar21)(uVar7,uVar6,uVar12 | 0x306,uVar2);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_00107410:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_001074e8;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x307,uVar5);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_001074e8:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_001075c0;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x308,uVar1);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_001075c0:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_00107698;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x309,uVar3);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_00107698:
        (*pcVar21)(pcVar16);
      }
    }
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x30a,0,6,uVar8);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x30a,7,7,uVar11);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x30b,0,6,uVar10);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x30b,7,7,uVar9);
    if (cVar4 == '\0') {
      uVar12 = uVar12 | 0x33a;
      uVar17 = 4;
      uVar18 = 4;
LAB_0010788c:
      uVar19 = 0;
      goto LAB_00107914;
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_001078b4;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x339);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_001078b4:
        (*pcVar21)(pcVar16);
      }
    }
    uVar12 = uVar12 | 0x33a;
    uVar17 = 4;
    uVar18 = 4;
  }
  else {
    if (pcVar21 == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_0010747c;
      }
    }
    else {
      iVar15 = (*pcVar21)(uVar7,uVar6,uVar12 | 0x106,uVar2);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_0010747c:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_00107554;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x107,uVar5);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_00107554:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_0010762c;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x108,uVar1);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_0010762c:
        (*pcVar21)(pcVar16);
      }
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_00107788;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x109,uVar3);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_00107788:
        (*pcVar21)(pcVar16);
      }
    }
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x10a,0,6,uVar8);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x10a,7,7,uVar11);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x10b,0,6,uVar10);
    NiSdkWriteRegBit(uVar7,uVar6,uVar12 | 0x10b,7,7,uVar9);
    if (cVar4 == '\0') {
      uVar12 = uVar12 | 0x11c;
      uVar17 = 6;
      uVar18 = 6;
      goto LAB_0010788c;
    }
    if (*(code **)(puVar14 + 0x30) == (code *)0x0) {
      pcVar21 = *(code **)(puVar14 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "no iic write fuc!\n";
        goto LAB_001078f4;
      }
    }
    else {
      iVar15 = (**(code **)(puVar14 + 0x30))(uVar7,uVar6,uVar12 | 0x11d);
      if (((iVar15 != 0) && (pcVar21 = *(code **)(puVar14 + 0x48), pcVar21 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar16 = "iic write error!\n";
LAB_001078f4:
        (*pcVar21)(pcVar16);
      }
    }
    uVar12 = uVar12 | 0x11c;
    uVar17 = 6;
    uVar18 = 6;
  }
  uVar19 = 1;
LAB_00107914:
  NiSdkWriteRegBit(uVar7,uVar6,uVar12,uVar17,uVar18,uVar19);
  return;
}


// ==== FUNC NI_SDK_GetImgAttr @ 00107938 (fileoff-ish base 00100000)

undefined8 NI_SDK_GetImgAttr(byte param_1,byte param_2,int param_3,undefined1 *param_4)

{
  long lVar1;
  long lVar2;
  undefined *puVar3;
  undefined8 uVar4;
  undefined1 *puVar5;
  undefined1 uVar6;
  
  puVar3 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (param_1 < (byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (param_2 < 4) {
        if (param_4 == (undefined1 *)0x0) {
          uVar4 = 0xe0228007;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
            uVar4 = 0xe0228007;
          }
        }
        else {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          lVar1 = (ulong)param_2 * 0x14 + (ulong)param_1 * 0x50;
          if (param_3 == 1) {
            *param_4 = puVar3[lVar1 + 0x2ac];
            param_4[1] = puVar3[lVar1 + 0x2ad];
            lVar2 = lVar1 + 0x2ac;
            uVar6 = puVar3[lVar1 + 0x2ae];
            lVar1 = lVar1 + 0x2b0;
          }
          else {
            *param_4 = puVar3[lVar1 + 0x2fc];
            param_4[1] = puVar3[lVar1 + 0x2fd];
            lVar2 = lVar1 + 0x2fc;
            uVar6 = puVar3[lVar1 + 0x2fe];
            lVar1 = lVar1 + 0x300;
          }
          puVar5 = puVar3 + lVar1;
          param_4[2] = uVar6;
          param_4[3] = (puVar3 + lVar2)[3];
          param_4[4] = *puVar5;
          param_4[5] = puVar5[1];
          param_4[6] = puVar5[2];
          param_4[7] = puVar5[3];
          param_4[8] = puVar5[4];
          param_4[9] = puVar5[5];
          param_4[10] = puVar5[6];
          param_4[0xb] = puVar5[7];
          param_4[0xc] = puVar5[8];
          param_4[0xd] = puVar5[9];
          param_4[0xe] = puVar5[10];
          param_4[0xf] = puVar5[0xb];
          param_4[0x10] = puVar5[0xc];
          param_4[0x11] = puVar5[0xd];
          param_4[0x12] = puVar5[0xe];
          param_4[0x13] = puVar5[0xf];
          if (*(code **)(puVar3 + 0x58) != (code *)0x0) {
            (**(code **)(puVar3 + 0x58))();
          }
          uVar4 = 0;
        }
      }
      else {
        uVar4 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar4 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar4 = 0xe0228001;
    }
  }
  else {
    uVar4 = 0xe0228008;
  }
  return uVar4;
}


// ==== FUNC NI_SDK_GetVideoStatus @ 00107b4c (fileoff-ish base 00100000)

undefined8 NI_SDK_GetVideoStatus(byte param_1,byte param_2,undefined1 *param_3)

{
  long lVar1;
  undefined *puVar2;
  undefined8 uVar3;
  
  puVar2 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (param_1 < (byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (param_2 < 4) {
        if (param_3 == (undefined1 *)0x0) {
          uVar3 = 0xe0228007;
          if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
            uVar3 = 0xe0228007;
          }
        }
        else {
          if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
            (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
          }
          lVar1 = (ulong)param_2 * 0xc + (ulong)param_1 * 0x30;
          *param_3 = puVar2[lVar1 + 0x35c];
          param_3[1] = puVar2[lVar1 + 0x35d];
          param_3[2] = puVar2[lVar1 + 0x35e];
          param_3[3] = puVar2[lVar1 + 0x35f];
          param_3[4] = puVar2[lVar1 + 0x360];
          param_3[5] = puVar2[lVar1 + 0x361];
          param_3[6] = puVar2[lVar1 + 0x362];
          param_3[7] = puVar2[lVar1 + 0x363];
          param_3[8] = puVar2[lVar1 + 0x364];
          param_3[9] = puVar2[lVar1 + 0x365];
          param_3[10] = puVar2[lVar1 + 0x366];
          param_3[0xb] = puVar2[lVar1 + 0x367];
          if (*(code **)(puVar2 + 0x58) != (code *)0x0) {
            (**(code **)(puVar2 + 0x58))();
          }
          uVar3 = 0;
        }
      }
      else {
        uVar3 = 0xe0228003;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
          uVar3 = 0xe0228003;
        }
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar3 = 0xe0228001;
    }
  }
  else {
    uVar3 = 0xe0228008;
  }
  return uVar3;
}


// ==== FUNC NI_SDK_GetDevAttr @ 00107cec (fileoff-ish base 00100000)

undefined8 NI_SDK_GetDevAttr(byte param_1,undefined8 *param_2)

{
  undefined *puVar1;
  bool bVar2;
  undefined8 uVar3;
  ulong uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  int iVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  undefined8 uVar12;
  undefined8 uVar13;
  undefined8 uVar14;
  
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (param_1 < (byte)PTR_gstNiCtx_00115208[0x2c]) {
      if (param_2 == (undefined8 *)0x0) {
        uVar3 = 0xe0228007;
        if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
          uVar3 = 0xe0228007;
        }
      }
      else {
        if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
        }
        uVar4 = (ulong)param_1;
        puVar6 = (undefined8 *)(puVar1 + uVar4 * 0x24c + 0x60);
        if ((param_2 < puVar1 + uVar4 * 0x24c + 0x2ac) &&
           (puVar6 < (undefined8 *)((long)param_2 + 0x24cU))) {
          iVar7 = 0;
          puVar5 = param_2;
        }
        else {
          uVar3 = *puVar6;
          iVar7 = 0x248;
          param_2[1] = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x68);
          *param_2 = uVar3;
          puVar6 = (undefined8 *)(puVar1 + uVar4 * 0x24c + 0x2a8);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x70);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x88);
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x80);
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x98);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x90);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xa8);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xa0);
          param_2[3] = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x78);
          param_2[2] = uVar9;
          param_2[5] = uVar11;
          param_2[4] = uVar10;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xb8);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xb0);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 200);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xc0);
          param_2[7] = uVar8;
          param_2[6] = uVar3;
          param_2[9] = uVar14;
          param_2[8] = uVar13;
          param_2[0xb] = uVar10;
          param_2[10] = uVar9;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xd8);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xd0);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xe8);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xe0);
          param_2[0xd] = uVar12;
          param_2[0xc] = uVar11;
          param_2[0xf] = uVar8;
          param_2[0xe] = uVar3;
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x100);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x118);
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x110);
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xf8);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0xf0);
          param_2[0x15] = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x108);
          param_2[0x14] = uVar3;
          param_2[0x17] = uVar11;
          param_2[0x16] = uVar8;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x148);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x140);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x158);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x150);
          param_2[0x11] = uVar14;
          param_2[0x10] = uVar13;
          param_2[0x13] = uVar10;
          param_2[0x12] = uVar9;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x128);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x120);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x138);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x130);
          param_2[0x1d] = uVar8;
          param_2[0x1c] = uVar3;
          param_2[0x1f] = uVar12;
          param_2[0x1e] = uVar11;
          param_2[0x19] = uVar10;
          param_2[0x18] = uVar9;
          param_2[0x1b] = uVar14;
          param_2[0x1a] = uVar13;
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x160);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x178);
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x170);
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x188);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x180);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x198);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 400);
          param_2[0x21] = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x168);
          param_2[0x20] = uVar9;
          param_2[0x23] = uVar13;
          param_2[0x22] = uVar10;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1a8);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1a0);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1b8);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1b0);
          param_2[0x25] = uVar8;
          param_2[0x24] = uVar3;
          param_2[0x27] = uVar12;
          param_2[0x26] = uVar11;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1c8);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1c0);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1d8);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1d0);
          param_2[0x29] = uVar10;
          param_2[0x28] = uVar9;
          param_2[0x2b] = uVar14;
          param_2[0x2a] = uVar13;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1e8);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1e0);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1f8);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x1f0);
          param_2[0x2d] = uVar8;
          param_2[0x2c] = uVar3;
          param_2[0x2f] = uVar12;
          param_2[0x2e] = uVar11;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x208);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x200);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x218);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x210);
          param_2[0x31] = uVar10;
          param_2[0x30] = uVar9;
          param_2[0x33] = uVar14;
          param_2[0x32] = uVar13;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x228);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x220);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x238);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x230);
          param_2[0x35] = uVar8;
          param_2[0x34] = uVar3;
          param_2[0x37] = uVar12;
          param_2[0x36] = uVar11;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x248);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x240);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 600);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x250);
          param_2[0x39] = uVar10;
          param_2[0x38] = uVar9;
          param_2[0x3b] = uVar14;
          param_2[0x3a] = uVar13;
          uVar10 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x268);
          uVar9 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x260);
          uVar14 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x278);
          uVar13 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x270);
          param_2[0x3d] = uVar8;
          param_2[0x3c] = uVar3;
          param_2[0x3f] = uVar12;
          param_2[0x3e] = uVar11;
          uVar8 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x288);
          uVar3 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x280);
          uVar12 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x298);
          uVar11 = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x290);
          param_2[0x41] = uVar10;
          param_2[0x40] = uVar9;
          param_2[0x43] = uVar14;
          param_2[0x42] = uVar13;
          param_2[0x45] = uVar8;
          param_2[0x44] = uVar3;
          param_2[0x47] = uVar12;
          param_2[0x46] = uVar11;
          puVar5 = param_2 + 0x49;
          param_2[0x48] = *(undefined8 *)(puVar1 + uVar4 * 0x24c + 0x2a0);
        }
        iVar7 = iVar7 + -0x24c;
        do {
          bVar2 = iVar7 != -1;
          iVar7 = iVar7 + 1;
          *(undefined1 *)puVar5 = *(undefined1 *)puVar6;
          puVar5 = (undefined8 *)((long)puVar5 + 1);
          puVar6 = (undefined8 *)((long)puVar6 + 1);
        } while (bVar2);
        if (*(code **)(puVar1 + 0x58) != (code *)0x0) {
          (**(code **)(puVar1 + 0x58))();
        }
        uVar3 = 0;
      }
    }
    else {
      if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
      }
      uVar3 = 0xe0228001;
    }
  }
  else {
    uVar3 = 0xe0228008;
  }
  return uVar3;
}


// ==== FUNC NI_SDK_SetDevAttr @ 00107ecc (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 NI_SDK_SetDevAttr(byte param_1,uint *param_2)

{
  int iVar1;
  uint uVar2;
  undefined4 uVar3;
  int iVar4;
  int iVar5;
  uint uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  undefined1 uVar11;
  undefined1 uVar12;
  undefined1 uVar13;
  undefined1 uVar14;
  ushort uVar15;
  ushort uVar16;
  undefined2 uVar17;
  uint uVar18;
  long lVar19;
  undefined *puVar20;
  bool bVar21;
  int iVar22;
  int iVar23;
  char *pcVar24;
  undefined1 uVar25;
  undefined8 uVar26;
  undefined8 uVar27;
  code *pcVar28;
  uint *puVar29;
  uint uVar30;
  ulong uVar31;
  uint *puVar32;
  undefined1 *puVar33;
  undefined1 *puVar34;
  undefined4 uVar35;
  undefined8 uVar36;
  ulong uVar37;
  undefined4 *puVar38;
  long lVar39;
  int iVar40;
  long lVar41;
  uint uVar42;
  undefined1 auVar43 [16];
  undefined1 auVar44 [16];
  uint *local_170;
  long local_168;
  long local_160;
  long local_158;
  int local_150;
  byte bStack_14c;
  byte bStack_14b;
  undefined8 uStack_148;
  undefined8 local_140;
  undefined8 uStack_138;
  undefined8 local_130;
  undefined8 uStack_128;
  undefined8 local_120;
  undefined8 uStack_118;
  undefined8 local_110;
  undefined8 uStack_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 local_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  undefined8 uStack_d8;
  undefined8 local_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  long local_70;
  
  puVar20 = PTR_gstNiCtx_00115208;
  lVar19 = tpidr_el0;
  local_70 = *(long *)(lVar19 + 0x28);
  if (*(int *)PTR_gstNiCtx_00115208 != 1) {
    uVar35 = 0xe0228008;
    goto LAB_0010801c;
  }
  if ((byte)PTR_gstNiCtx_00115208[0x2c] <= param_1) {
    uVar35 = 0xe0228001;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
    }
    goto LAB_0010801c;
  }
  if (param_2 == (uint *)0x0) {
    uVar35 = 0xe0228007;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
      uVar35 = 0xe0228007;
    }
    goto LAB_0010801c;
  }
  if (*param_2 < 3) {
    if ((((param_2[0x4e] < 2) && (param_2[0x52] < 2)) && (param_2[0x56] < 2)) && (param_2[0x5a] < 2)
       ) {
      if (param_2[0x49] < 5) {
        if ((byte)param_2[0x4a] < 0x10) {
          if (*(byte *)((long)param_2 + 0x129) < 0x10) {
            if (3 < (byte)param_2[0x4a]) goto LAB_00108090;
            if (3 < *(byte *)((long)param_2 + 0x129)) goto LAB_001080c0;
            if (((param_2[0x5f] < 2) && (param_2[0x60] < 2)) &&
               ((param_2[0x61] < 2 && (param_2[0x62] < 2)))) {
              if (param_2[0x5d] < 2) {
                if (param_2[0x5e] < 2) {
                  if (param_2[0x65] < 2) {
                    if (param_2[0x66] < 2) {
                      if (param_2[0x6a] < 6) {
                        if (param_2[0x67] < 2) {
                          if ((byte)param_2[100] < 0x15) {
                            if (param_2[0xe] < 4) {
                              if (param_2[5] < 4) {
                                if (param_2[4] < 4) {
                                  if (param_2[6] < 4) {
                                    if (param_2[3] < 2) {
                                      if (param_2[7] < 4) {
                                        if (1 < param_2[8]) goto LAB_00108368;
                                        if (1 < param_2[0xb]) {
LAB_001083d4:
                                          pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "enVoClkEdge error\n";
                                            goto LAB_00108010;
                                          }
                                          goto LAB_00108014;
                                        }
                                        if (1 < param_2[10]) {
LAB_00108408:
                                          pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "enSdFormat error\n";
                                            goto LAB_00108010;
                                          }
                                          goto LAB_00108014;
                                        }
                                        if (3 < param_2[0x20]) goto LAB_001082a8;
                                        if (3 < param_2[0x17]) goto LAB_001082d8;
                                        if (3 < param_2[0x16]) goto LAB_00108308;
                                        if (3 < param_2[0x18]) goto LAB_00108338;
                                        if (1 < param_2[0x15]) goto LAB_00108368;
                                        if (3 < param_2[0x19]) goto LAB_00108398;
                                        if (1 < param_2[0x1a]) goto LAB_00108368;
                                        if (1 < param_2[0x1d]) goto LAB_001083d4;
                                        if (1 < param_2[0x1c]) goto LAB_00108408;
                                        if (3 < param_2[0x32]) goto LAB_001082a8;
                                        if (3 < param_2[0x29]) goto LAB_001082d8;
                                        if (3 < param_2[0x28]) goto LAB_00108308;
                                        if (3 < param_2[0x2a]) goto LAB_00108338;
                                        if (1 < param_2[0x27]) goto LAB_00108368;
                                        if (3 < param_2[0x2b]) goto LAB_00108398;
                                        if (1 < param_2[0x2c]) goto LAB_00108368;
                                        if (1 < param_2[0x2f]) goto LAB_001083d4;
                                        if (1 < param_2[0x2e]) goto LAB_00108408;
                                        if (3 < param_2[0x44]) goto LAB_001082a8;
                                        if (3 < param_2[0x3b]) goto LAB_001082d8;
                                        if (3 < param_2[0x3a]) goto LAB_00108308;
                                        if (3 < param_2[0x3c]) goto LAB_00108338;
                                        if (1 < param_2[0x39]) goto LAB_00108368;
                                        if (3 < param_2[0x3d]) goto LAB_00108398;
                                        if (1 < param_2[0x3e]) goto LAB_00108368;
                                        if (1 < param_2[0x41]) goto LAB_001083d4;
                                        if (1 < param_2[0x40]) goto LAB_00108408;
                                        if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0)
                                        {
                                          (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
                                        }
                                        uVar36 = _UNK_00102bc8;
                                        uVar26 = _DAT_00102bc0;
                                        uVar31 = (ulong)param_1;
                                        local_160 = 0;
                                        local_158 = 0;
                                        puVar33 = puVar20 + (ulong)param_1 * 2 + 0x2d;
                                        uVar11 = *puVar33;
                                        puVar34 = puVar20 + (ulong)param_1 * 2 + 0x2e;
                                        uVar12 = *puVar34;
                                        local_170 = (uint *)(puVar20 + uVar31 * 0x30 + 0x364);
                                        local_168 = 0;
                                        local_80 = 0;
                                        uStack_98 = 0;
                                        local_a0 = 0;
                                        uStack_88 = 0;
                                        local_90 = 0;
                                        uStack_b8 = 0;
                                        local_c0 = 0;
                                        uStack_a8 = 0;
                                        local_b0 = 0;
                                        uStack_d8 = 0;
                                        local_e0 = 0;
                                        uStack_c8 = 0;
                                        local_d0 = 0;
                                        uStack_f8 = 0;
                                        local_100 = 0;
                                        uStack_e8 = 0;
                                        local_f0 = 0;
                                        uStack_118 = 0;
                                        local_120 = 0;
                                        uStack_108 = 0;
                                        local_110 = 0;
                                        uStack_138 = 0;
                                        local_140 = 0;
                                        uStack_128 = 0;
                                        local_130 = 0;
                                        uStack_148 = 0;
                                        do {
                                          uVar18 = (int)local_168 << 0xc;
                                          if (*(int *)(puVar20 + (ulong)param_1 * 4 + 8) == 0) {
                                            uVar30 = *param_2;
                                            if (uVar30 == 0) {
                                              uVar30 = *(uint *)((long)param_2 + local_158 + 0x40);
                                              if (uVar30 == 0) {
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 != (code *)0x0) {
                                                  uVar27 = 8;
                                                  goto LAB_00109044;
                                                }
LAB_00109074:
                                                pcVar28 = *(code **)(puVar20 + 0x48);
                                                if ((pcVar28 != (code *)0x0) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "no iic write fuc!\n";
                                                  goto LAB_00109094;
                                                }
LAB_00109098:
                                                NiSdkWriteRegBit(uVar11,uVar12,uVar18 | 0x50e,2,4,2)
                                                ;
                                              }
                                              else if (uVar30 == 1) {
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 != (code *)0x0) {
                                                  uVar27 = 4;
                                                  goto LAB_001090cc;
                                                }
LAB_001090fc:
                                                pcVar28 = *(code **)(puVar20 + 0x48);
                                                if ((pcVar28 != (code *)0x0) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "no iic write fuc!\n";
                                                  goto LAB_0010911c;
                                                }
LAB_00109120:
                                                NiSdkWriteRegBit(uVar11,uVar12,uVar18 | 0x50e,2,4,0)
                                                ;
                                              }
                                              else {
                                                if (uVar30 != 2) {
                                                  uVar30 = uVar30 & 0xff;
                                                  pcVar24 = "Work Mode 1Mux Not Support This Clk";
                                                  goto LAB_0010914c;
                                                }
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 != (code *)0x0) {
                                                  uVar27 = 2;
                                                  goto LAB_00108f20;
                                                }
LAB_00109154:
                                                pcVar28 = *(code **)(puVar20 + 0x48);
                                                if ((pcVar28 != (code *)0x0) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "no iic write fuc!\n";
                                                  goto LAB_00109174;
                                                }
LAB_00109178:
                                                NiSdkWriteRegBit(uVar11,uVar12,uVar18 | 0x50e,2,4,1)
                                                ;
                                              }
                                            }
                                            else if (uVar30 == 1) {
                                              uVar30 = *(uint *)((long)param_2 + local_158 + 0x40);
                                              if (uVar30 == 0) {
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 == (code *)0x0) goto LAB_00109074;
                                                uVar27 = 4;
                                                goto LAB_00109044;
                                              }
                                              if (uVar30 == 1) {
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 == (code *)0x0) goto LAB_001090fc;
                                                uVar27 = 2;
                                                goto LAB_001090cc;
                                              }
                                              if (uVar30 == 2) {
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 == (code *)0x0) goto LAB_00109154;
                                                uVar27 = 1;
LAB_00108f20:
                                                iVar23 = (*pcVar28)(uVar11,uVar12,uVar18 | 0x802,
                                                                    uVar27);
                                                if (((iVar23 != 0) &&
                                                    (pcVar28 = *(code **)(puVar20 + 0x48),
                                                    pcVar28 != (code *)0x0)) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "iic write error!\n";
LAB_00109174:
                                                  (*pcVar28)(pcVar24);
                                                }
                                                goto LAB_00109178;
                                              }
                                              uVar30 = uVar30 & 0xff;
                                              pcVar24 = "Work Mode 2Mux Not Support This Clk";
LAB_0010914c:
                                              NiSdkPrintNum(uVar30,pcVar24);
                                            }
                                            else if (uVar30 == 2) {
                                              uVar30 = *(uint *)((long)param_2 + local_158 + 0x40);
                                              if (uVar30 != 0) {
                                                if (uVar30 != 1) {
                                                  uVar30 = uVar30 & 0xff;
                                                  pcVar24 = "Work Mode 4Mux Not Support This Clk";
                                                  goto LAB_0010914c;
                                                }
                                                pcVar28 = *(code **)(puVar20 + 0x30);
                                                if (pcVar28 == (code *)0x0) goto LAB_001090fc;
                                                uVar27 = 1;
LAB_001090cc:
                                                iVar23 = (*pcVar28)(uVar11,uVar12,uVar18 | 0x802,
                                                                    uVar27);
                                                if (((iVar23 != 0) &&
                                                    (pcVar28 = *(code **)(puVar20 + 0x48),
                                                    pcVar28 != (code *)0x0)) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "iic write error!\n";
LAB_0010911c:
                                                  (*pcVar28)(pcVar24);
                                                }
                                                goto LAB_00109120;
                                              }
                                              pcVar28 = *(code **)(puVar20 + 0x30);
                                              if (pcVar28 == (code *)0x0) goto LAB_00109074;
                                              uVar27 = 2;
LAB_00109044:
                                              iVar23 = (*pcVar28)(uVar11,uVar12,uVar18 | 0x802,
                                                                  uVar27);
                                              if (((iVar23 != 0) &&
                                                  (pcVar28 = *(code **)(puVar20 + 0x48),
                                                  pcVar28 != (code *)0x0)) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
LAB_00109094:
                                                (*pcVar28)(pcVar24);
                                              }
                                              goto LAB_00109098;
                                            }
                                          }
                                          uVar15 = *(ushort *)((long)param_2 + local_158 + 0x34);
                                          uVar3 = *(undefined4 *)((long)param_2 + local_158 + 0x38);
                                          iVar23 = *(int *)((long)param_2 + local_158 + 4);
                                          uVar35 = *(undefined4 *)((long)param_2 + local_158 + 8);
                                          iVar4 = *(int *)((long)param_2 + local_158 + 0x30);
                                          iVar5 = *(int *)((long)param_2 + local_158 + 0x3c);
                                          iVar40 = *(int *)((long)param_2 + local_158 + 0x10);
                                          uVar30 = *(uint *)((long)param_2 + local_158 + 0x14);
                                          uVar6 = *(uint *)((long)param_2 + local_158 + 0x40);
                                          auVar43 = *(undefined1 (*) [16])
                                                     ((long)param_2 + local_158 + 0x20);
                                          uVar7 = *(undefined4 *)((long)param_2 + local_160 + 0x1fc)
                                          ;
                                          iVar1 = *(int *)((long)param_2 + local_158 + 0x44);
                                          uVar2 = *(uint *)((long)param_2 + local_158 + 0x48);
                                          uVar8 = *(undefined4 *)((long)param_2 + local_160 + 0x200)
                                          ;
                                          uVar9 = *(undefined4 *)((long)param_2 + local_160 + 0x204)
                                          ;
                                          uVar10 = *(undefined4 *)
                                                    ((long)param_2 + local_160 + 0x208);
                                          uVar16 = *(ushort *)((long)param_2 + local_160 + 0x20c);
                                          uVar17 = *(undefined2 *)
                                                    ((long)param_2 + local_160 + 0x20e);
                                          uVar13 = *puVar34;
                                          uVar14 = *puVar33;
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_0010877c;
                                            }
                                          }
                                          else {
                                            iVar22 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x501,
                                                                *(uint *)((long)param_2 +
                                                                         local_158 + 0x18) |
                                                                *(int *)((long)param_2 +
                                                                        local_158 + 0x1c) << 2 |
                                                                *(int *)((long)param_2 +
                                                                        local_158 + 0xc) << 7);
                                            if (((iVar22 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_0010877c:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x502,0,4,
                                                           iVar40 << 2 | iVar23 << 4 | uVar30);
                                          if (uVar2 < 0x17) {
                                            uVar25 = (&DAT_00103390)[(int)uVar2];
                                          }
                                          else {
                                            uVar25 = 0xff;
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108828;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x503,uVar25)
                                            ;
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108828:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_0010889c;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x504,
                                                                iVar1 << 4 | 9);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_0010889c:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108908;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x505,uVar15)
                                            ;
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108908:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108980;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x506,
                                                                uVar15 >> 8 & 0xf | iVar4 << 7);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108980:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108a20;
                                            }
                                          }
                                          else {
                                            auVar44._8_8_ = uVar36;
                                            auVar44._0_8_ = uVar26;
                                            auVar43 = NEON_ushl(auVar43,auVar44,4);
                                            auVar44 = NEON_ext(auVar43,auVar43,8,1);
                                            uVar42 = CONCAT13(auVar43[3] | auVar44[3],
                                                              CONCAT12(auVar43[2] | auVar44[2],
                                                                       CONCAT11(auVar43[1] |
                                                                                auVar44[1],
                                                                                auVar43[0] |
                                                                                auVar44[0])));
                                            uVar30 = 0x42;
                                            if (5 < uVar2 - 0x17) {
                                              uVar30 = 2;
                                            }
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x507,
                                                                uVar30 | uVar42 | (uint)(CONCAT17(
                                                  auVar43[7] | auVar44[7],
                                                  CONCAT16(auVar43[6] | auVar44[6],
                                                           CONCAT15(auVar43[5] | auVar44[5],
                                                                    CONCAT14(auVar43[4] | auVar44[4]
                                                                             ,uVar42)))) >> 0x20));
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108a20:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108a8c;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x508,uVar35)
                                            ;
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108a8c:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108b00;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x509,
                                                                uVar6 | iVar5 << 2 | 0x30);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108b00:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x50e,0,1,uVar3);
                                          uVar30 = *local_170;
                                          if ((uVar30 < 9) || (uVar30 - 0x17 < 6)) {
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x60b,0,0,uVar7)
                                            ;
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x60b,4,4,uVar8)
                                            ;
                                            if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "no iic write fuc!\n";
                                                goto LAB_00108c58;
                                              }
                                            }
                                            else {
                                              iVar23 = (**(code **)(puVar20 + 0x30))
                                                                 (uVar14,uVar13,uVar18 | 0x627,0);
                                              if (((iVar23 != 0) &&
                                                  (pcVar28 = *(code **)(puVar20 + 0x48),
                                                  pcVar28 != (code *)0x0)) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
LAB_00108c58:
                                                (*pcVar28)(pcVar24);
                                              }
                                            }
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x640,0,0,0);
                                            uVar35 = uVar9;
LAB_00108c80:
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x616,7,7,uVar35
                                                            );
                                          }
                                          else if (uVar30 < 0x17) {
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x627,7,7,uVar7)
                                            ;
                                            if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "no iic write fuc!\n";
                                                goto LAB_00108f70;
                                              }
                                            }
                                            else {
                                              iVar23 = (**(code **)(puVar20 + 0x30))
                                                                 (uVar14,uVar13,uVar18 | 0x60b,0);
                                              if (((iVar23 != 0) &&
                                                  (pcVar28 = *(code **)(puVar20 + 0x48),
                                                  pcVar28 != (code *)0x0)) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
LAB_00108f70:
                                                (*pcVar28)(pcVar24);
                                              }
                                            }
                                            NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x640,0,0,uVar9)
                                            ;
                                            uVar35 = 0;
                                            if (0xe < uVar30) {
                                              NiSdkWriteRegBit(uVar14,uVar13,uVar18 | 0x640,1,1,
                                                               uVar9);
                                              uVar35 = 0;
                                            }
                                            goto LAB_00108c80;
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108d04;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x617,uVar10)
                                            ;
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108d04:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108d74;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x618,
                                                                (uint)uVar16 << 2);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108d74:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108de0;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x60a,uVar17)
                                            ;
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108de0:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00108e4c;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x801,3);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00108e4c:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_001085fc;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,uVar18 | 0x511,0);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_001085fc:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          local_170 = local_170 + 3;
                                          local_168 = local_168 + 1;
                                          local_158 = local_158 + 0x48;
                                          local_160 = local_160 + 0x14;
                                        } while (local_168 != 4);
                                        local_b0 = *(undefined8 *)(param_2 + 0x71);
                                        uStack_a8 = *(undefined8 *)(param_2 + 0x73);
                                        local_a0 = *(undefined8 *)(param_2 + 0x75);
                                        uStack_98 = *(undefined8 *)(param_2 + 0x77);
                                        uStack_88 = *(undefined8 *)(param_2 + 0x7b);
                                        local_90 = *(undefined8 *)(param_2 + 0x79);
                                        local_f0 = *(undefined8 *)(param_2 + 0x61);
                                        uStack_e8 = *(undefined8 *)(param_2 + 99);
                                        uStack_d8 = *(undefined8 *)(param_2 + 0x67);
                                        local_e0 = *(undefined8 *)(param_2 + 0x65);
                                        local_d0 = *(ulong *)(param_2 + 0x69);
                                        uStack_c8 = *(undefined8 *)(param_2 + 0x6b);
                                        uStack_b8 = *(undefined8 *)(param_2 + 0x6f);
                                        local_c0 = *(undefined8 *)(param_2 + 0x6d);
                                        local_130 = *(undefined8 *)(param_2 + 0x51);
                                        uStack_128 = *(undefined8 *)(param_2 + 0x53);
                                        uStack_118 = *(undefined8 *)(param_2 + 0x57);
                                        local_120 = *(undefined8 *)(param_2 + 0x55);
                                        local_80 = *(undefined8 *)(param_2 + 0x7d);
                                        uStack_f8 = *(undefined8 *)(param_2 + 0x5f);
                                        local_100 = *(undefined8 *)(param_2 + 0x5d);
                                        auVar43 = *(undefined1 (*) [16])(param_2 + 0x49);
                                        uStack_138 = *(undefined8 *)(param_2 + 0x4f);
                                        local_140 = *(undefined8 *)(param_2 + 0x4d);
                                        uStack_108 = SUB168(*(undefined1 (*) [16])(param_2 + 0x59),8
                                                           );
                                        local_110 = SUB168(*(undefined1 (*) [16])(param_2 + 0x59),0)
                                        ;
                                        uStack_148 = auVar43._8_8_;
                                        uVar13 = *puVar34;
                                        uVar14 = *puVar33;
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4362,3,3,1);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4361,5,7,2);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4111,0,0,1);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4112,0,0,1);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4102,0,0,1);
                                        local_150 = auVar43._0_4_;
                                        pcVar28 = *(code **)(puVar20 + 0x30);
                                        if (local_150 == 2) {
                                          if (pcVar28 == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109328;
                                            }
                                          }
                                          else {
                                            iVar23 = (*pcVar28)(uVar14,uVar13,0x400c,0x24);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109328:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_001093f8;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x400d,0xe9);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_001093f8:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_001094c8;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x400e,0);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_001094c8:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          pcVar28 = *(code **)(puVar20 + 0x30);
                                          if (pcVar28 != (code *)0x0) {
                                            uVar26 = 8;
                                            goto LAB_00109524;
                                          }
LAB_00109550:
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109570;
                                          }
                                        }
                                        else {
                                          if (pcVar28 == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109390;
                                            }
                                          }
                                          else {
                                            iVar23 = (*pcVar28)(uVar14,uVar13,0x400c,0x3f);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109390:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109460;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x400d,0xbe);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109460:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109508;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x400e,1);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109508:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          pcVar28 = *(code **)(puVar20 + 0x30);
                                          if (pcVar28 == (code *)0x0) goto LAB_00109550;
                                          uVar26 = 10;
LAB_00109524:
                                          iVar23 = (*pcVar28)(uVar14,uVar13,0x400f,uVar26);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109570:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_001095d8;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4014,4);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_001095d8:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4115,0,1,1);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4117,0,1,1);
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109678;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4022,0);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109678:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_001096e0;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4023,0x51);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_001096e0:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109748;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4025,0);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109748:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_001097b0;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4026,0x51);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_001097b0:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109818;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4027,0x29);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109818:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109880;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4028,0);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109880:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        switch(auVar43._0_8_ & 0xffffffff) {
                                        default:
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_0010990c;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4021,0xc);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_0010990c:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            uVar26 = 0;
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            uVar36 = 2;
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
LAB_00109aa4:
                                              (*pcVar28)(pcVar24);
                                              goto LAB_00109aa8;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4024,0xc);
                                            if (iVar23 == 0) {
LAB_00109aa8:
                                              uVar26 = 0;
LAB_00109aac:
                                              uVar36 = 2;
                                            }
                                            else {
                                              uVar26 = 0;
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar36 = 2;
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
                                                goto LAB_00109aa4;
                                              }
                                            }
                                          }
                                          break;
                                        case 1:
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109ad4;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4021,6);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109ad4:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            uVar36 = 2;
                                            if (pcVar28 != (code *)0x0) {
                                              uVar26 = 2;
                                              if (*(int *)PTR_genMsgLevel_00115218 == 0) break;
                                              pcVar24 = "no iic write fuc!\n";
LAB_00109ca4:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4024,6);
                                            if (iVar23 != 0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar36 = 2;
                                              if (pcVar28 != (code *)0x0) {
                                                uVar26 = 2;
                                                if (*(int *)PTR_genMsgLevel_00115218 != 0) {
                                                  pcVar24 = "iic write error!\n";
                                                  goto LAB_00109ca4;
                                                }
                                                break;
                                              }
                                            }
                                          }
                                          uVar36 = 2;
                                          uVar26 = 2;
                                          break;
                                        case 2:
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109b44;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4021,6);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109b44:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            uVar36 = 4;
                                            if (pcVar28 != (code *)0x0) {
                                              uVar26 = 4;
                                              if (*(int *)PTR_genMsgLevel_00115218 == 0) break;
                                              pcVar24 = "no iic write fuc!\n";
LAB_00109cdc:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4024,6);
                                            if (iVar23 != 0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar36 = 4;
                                              if (pcVar28 != (code *)0x0) {
                                                uVar26 = 4;
                                                if (*(int *)PTR_genMsgLevel_00115218 != 0) {
                                                  pcVar24 = "iic write error!\n";
                                                  goto LAB_00109cdc;
                                                }
                                                break;
                                              }
                                            }
                                          }
                                          uVar36 = 4;
                                          uVar26 = 4;
                                          break;
                                        case 3:
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109bb4;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4021,2);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109bb4:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            uVar26 = 5;
                                            uVar36 = 2;
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
LAB_00109d14:
                                              (*pcVar28)(pcVar24);
                                              uVar26 = 5;
                                              goto LAB_00109aac;
                                            }
                                          }
                                          else {
                                            uVar36 = 2;
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4024,2);
                                            if (iVar23 == 0) {
                                              uVar26 = 5;
                                            }
                                            else {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar26 = 5;
                                              uVar36 = 2;
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
                                                goto LAB_00109d14;
                                              }
                                            }
                                          }
                                          break;
                                        case 4:
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_00109c28;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4021,2);
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_00109c28:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            uVar26 = 10;
                                            uVar36 = 2;
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
LAB_00109d48:
                                              (*pcVar28)(pcVar24);
                                              uVar26 = 10;
                                              goto LAB_00109aac;
                                            }
                                          }
                                          else {
                                            uVar36 = 2;
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,0x4024,2);
                                            if (iVar23 == 0) {
                                              uVar26 = 10;
                                            }
                                            else {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar26 = 10;
                                              uVar36 = 2;
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
                                                goto LAB_00109d48;
                                              }
                                            }
                                          }
                                        }
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4027,4,7,uVar36);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4358,0,3,uVar26);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4358,4,7,uVar26);
                                        if ((int)local_100 == 1) {
                                          if ((int)local_e0 != 1) goto LAB_00109f30;
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4027,2,2,1);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4028,0,1,3);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4114,0,1,2);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4115,0,1,2);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4116,0,1,2);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4117,0,1,2);
                                        }
                                        else if (((int)local_100 == 0) && ((int)local_e0 == 0)) {
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4027,2,2,0);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4028,0,1,0);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4114,0,1,1);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4115,0,1,1);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4116,0,1,1);
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4117,0,1,1);
                                        }
                                        else {
LAB_00109f30:
                                          if ((*(code **)(puVar20 + 0x48) != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            (**(code **)(puVar20 + 0x48))
                                                      ("The clock of codec mode must be the same");
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_00109fc0;
                                          }
                                        }
                                        else {
                                          bStack_14c = auVar43[4];
                                          bStack_14b = auVar43[5];
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4407,
                                                              (uint)bStack_14b |
                                                              (uint)bStack_14c << 4);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_00109fc0:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_0010a038;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4408,
                                                              uStack_108._4_4_ << 2 |
                                                              (int)uStack_108 << 7 | local_100._4_4_
                                                             );
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_0010a038:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_0010a0c4;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4413,
                                                              (uint)uStack_e8._5_1_ << 6 |
                                                              (int)uStack_e8 << 7 |
                                                              local_e0._4_4_ << 3 |
                                                              (int)local_e0 << 2 | (uint)uStack_d8);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_0010a0c4:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_0010a12c;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar14,uVar13,0x4414,uStack_e8._4_1_);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_0010a12c:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        uVar35 = uStack_d8._4_4_;
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4359,2,2,uStack_d8._4_4_);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4359,5,5,uVar35);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4359,3,4,2);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4360,4,6,local_d0._4_4_);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4361,0,4,local_d0 & 0xff);
                                        NiSdkWriteRegBit(uVar14,uVar13,0x4362,3,3,1);
                                        lVar39 = 0;
                                        lVar41 = 0;
                                        uVar13 = *puVar34;
                                        uVar14 = *puVar33;
                                        do {
                                          iVar40 = (int)lVar41;
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4409,3 - iVar40,
                                                           3 - iVar40,
                                                           *(undefined4 *)
                                                            ((long)&uStack_f8 + lVar41 * 4));
                                          iVar23 = *(int *)((long)&local_140 + lVar39 + 4);
                                          if (iVar23 == 0) {
                                            if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "no iic write fuc!\n";
                                                goto LAB_0010a350;
                                              }
                                            }
                                            else {
                                              iVar23 = (**(code **)(puVar20 + 0x30))
                                                                 (uVar14,uVar13,
                                                                  iVar40 << 0xc | 0x705,
                                                                  (ulong)*(byte *)((long)&uStack_148
                                                                                  + lVar39 + 4) << 1
                                                                 );
                                              if (((iVar23 != 0) &&
                                                  (pcVar28 = *(code **)(puVar20 + 0x48),
                                                  pcVar28 != (code *)0x0)) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "iic write error!\n";
LAB_0010a350:
                                                (*pcVar28)(pcVar24);
                                              }
                                            }
                                            uVar35 = *(undefined4 *)((long)&uStack_148 + lVar39);
LAB_0010a35c:
                                            NiSdkWriteRegBit(uVar14,uVar13,iVar40 << 0xc | 0x701,7,7
                                                             ,uVar35);
                                          }
                                          else if (iVar23 == 1) {
                                            if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                              pcVar28 = *(code **)(puVar20 + 0x48);
                                              uVar35 = 0;
                                              if ((pcVar28 != (code *)0x0) &&
                                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                pcVar24 = "no iic write fuc!\n";
LAB_0010a324:
                                                (*pcVar28)(pcVar24);
                                                uVar35 = 0;
                                              }
                                            }
                                            else {
                                              iVar23 = (**(code **)(puVar20 + 0x30))
                                                                 (uVar14,uVar13,
                                                                  iVar40 << 0xc | 0x705,
                                                                  *(uint *)((long)&uStack_148 +
                                                                           lVar39) |
                                                                  *(int *)((long)&uStack_148 +
                                                                          lVar39 + 4) << 1 | 4);
                                              if (iVar23 == 0) {
                                                uVar35 = 0;
                                              }
                                              else {
                                                pcVar28 = *(code **)(puVar20 + 0x48);
                                                uVar35 = 0;
                                                if ((pcVar28 != (code *)0x0) &&
                                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                                  pcVar24 = "iic write error!\n";
                                                  goto LAB_0010a324;
                                                }
                                              }
                                            }
                                            goto LAB_0010a35c;
                                          }
                                          if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                            pcVar28 = *(code **)(puVar20 + 0x48);
                                            if ((pcVar28 != (code *)0x0) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "no iic write fuc!\n";
                                              goto LAB_0010a208;
                                            }
                                          }
                                          else {
                                            iVar23 = (**(code **)(puVar20 + 0x30))
                                                               (uVar14,uVar13,iVar40 << 0xc | 0x704,
                                                                *(undefined1 *)
                                                                 ((long)&local_140 + lVar39));
                                            if (((iVar23 != 0) &&
                                                (pcVar28 = *(code **)(puVar20 + 0x48),
                                                pcVar28 != (code *)0x0)) &&
                                               (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                              pcVar24 = "iic write error!\n";
LAB_0010a208:
                                              (*pcVar28)(pcVar24);
                                            }
                                          }
                                          lVar41 = lVar41 + 1;
                                          lVar39 = lVar39 + 0x10;
                                        } while (lVar41 != 4);
                                        uVar37 = 0;
                                        puVar38 = (undefined4 *)((long)&local_c0 + 4);
                                        do {
                                          iVar23 = (int)uVar37 + 3;
                                          NiSdkWriteRegBit(uVar14,uVar13,0x4350,iVar23,iVar23,
                                                           puVar38[-3]);
                                          switch(uVar37 & 0x7f) {
                                          case 0:
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4352,0,3,
                                                             *(undefined1 *)(puVar38 + -2));
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4355,0,3,
                                                             *(undefined1 *)((long)puVar38 + -7));
                                            uVar35 = puVar38[-1];
                                            uVar26 = 0x4350;
                                            uVar36 = 0;
                                            uVar27 = 0;
                                            break;
                                          case 1:
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4352,4,7,
                                                             *(undefined1 *)(puVar38 + -2));
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4355,4,7,
                                                             *(undefined1 *)((long)puVar38 + -7));
                                            uVar35 = puVar38[-1];
                                            uVar26 = 0x4350;
                                            uVar36 = 1;
                                            uVar27 = 1;
                                            break;
                                          case 2:
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4353,0,3,
                                                             *(undefined1 *)(puVar38 + -2));
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4356,0,3,
                                                             *(undefined1 *)((long)puVar38 + -7));
                                            uVar35 = puVar38[-1];
                                            uVar26 = 0x4350;
                                            uVar36 = 2;
                                            uVar27 = 2;
                                            break;
                                          case 3:
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4353,4,7,
                                                             *(undefined1 *)(puVar38 + -2));
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4356,4,7,
                                                             *(undefined1 *)((long)puVar38 + -7));
                                            uVar35 = *puVar38;
                                            uVar26 = 0x4351;
                                            uVar36 = 0;
                                            uVar27 = 1;
                                            break;
                                          default:
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4354,0,3,
                                                             *(undefined1 *)(puVar38 + -2));
                                            NiSdkWriteRegBit(uVar14,uVar13,0x4357,0,3,
                                                             *(undefined1 *)((long)puVar38 + -7));
                                            uVar35 = *puVar38;
                                            uVar26 = 0x4351;
                                            uVar36 = 2;
                                            uVar27 = 3;
                                          }
                                          NiSdkWriteRegBit(uVar14,uVar13,uVar26,uVar36,uVar27,uVar35
                                                          );
                                          uVar37 = uVar37 + 1;
                                          puVar38 = puVar38 + 4;
                                        } while (uVar37 != 5);
                                        if (*(code **)(puVar20 + 0x30) == (code *)0x0) {
                                          pcVar28 = *(code **)(puVar20 + 0x48);
                                          if ((pcVar28 != (code *)0x0) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "no iic write fuc!\n";
                                            goto LAB_0010a660;
                                          }
                                        }
                                        else {
                                          iVar23 = (**(code **)(puVar20 + 0x30))
                                                             (uVar11,uVar12,0x4500,*param_2);
                                          if (((iVar23 != 0) &&
                                              (pcVar28 = *(code **)(puVar20 + 0x48),
                                              pcVar28 != (code *)0x0)) &&
                                             (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                            pcVar24 = "iic write error!\n";
LAB_0010a660:
                                            (*pcVar28)(pcVar24);
                                          }
                                        }
                                        puVar29 = (uint *)(puVar20 + uVar31 * 0x24c + 0x60);
                                        if ((puVar29 < param_2 + 0x93) &&
                                           (param_2 < puVar20 + uVar31 * 0x24c + 0x2ac)) {
                                          iVar23 = 0;
                                          puVar32 = param_2;
                                        }
                                        else {
                                          uVar26 = *(undefined8 *)param_2;
                                          uVar36 = *(undefined8 *)(param_2 + 4);
                                          uVar27 = *(undefined8 *)(param_2 + 6);
                                          iVar23 = 0x248;
                                          puVar32 = param_2 + 0x92;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x68) =
                                               *(undefined8 *)(param_2 + 2);
                                          *(undefined8 *)puVar29 = uVar26;
                                          puVar29 = (uint *)(puVar20 + uVar31 * 0x24c + 0x2a8);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x78) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x70) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 8);
                                          uVar36 = *(undefined8 *)(param_2 + 0xc);
                                          uVar27 = *(undefined8 *)(param_2 + 0xe);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x88) =
                                               *(undefined8 *)(param_2 + 10);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x80) = uVar26;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x98) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x90) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 0x10);
                                          uVar36 = *(undefined8 *)(param_2 + 0x14);
                                          uVar27 = *(undefined8 *)(param_2 + 0x16);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xa8) =
                                               *(undefined8 *)(param_2 + 0x12);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xa0) = uVar26;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xb8) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xb0) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 0x18);
                                          uVar36 = *(undefined8 *)(param_2 + 0x1c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x1e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 200) =
                                               *(undefined8 *)(param_2 + 0x1a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xc0) = uVar26;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xd8) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xd0) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 0x20);
                                          uVar36 = *(undefined8 *)(param_2 + 0x24);
                                          uVar27 = *(undefined8 *)(param_2 + 0x26);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xe8) =
                                               *(undefined8 *)(param_2 + 0x22);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xe0) = uVar26;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xf8) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0xf0) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 0x28);
                                          uVar36 = *(undefined8 *)(param_2 + 0x2c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x2e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x108) =
                                               *(undefined8 *)(param_2 + 0x2a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x100) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x118) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x110) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x30);
                                          uVar36 = *(undefined8 *)(param_2 + 0x34);
                                          uVar27 = *(undefined8 *)(param_2 + 0x36);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x128) =
                                               *(undefined8 *)(param_2 + 0x32);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x120) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x138) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x130) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x38);
                                          uVar36 = *(undefined8 *)(param_2 + 0x3c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x3e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x148) =
                                               *(undefined8 *)(param_2 + 0x3a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x140) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x158) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x150) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x40);
                                          uVar36 = *(undefined8 *)(param_2 + 0x44);
                                          uVar27 = *(undefined8 *)(param_2 + 0x46);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x168) =
                                               *(undefined8 *)(param_2 + 0x42);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x160) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x178) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x170) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x48);
                                          uVar36 = *(undefined8 *)(param_2 + 0x4c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x4e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x188) =
                                               *(undefined8 *)(param_2 + 0x4a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x180) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x198) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 400) = uVar36;
                                          uVar26 = *(undefined8 *)(param_2 + 0x50);
                                          uVar36 = *(undefined8 *)(param_2 + 0x54);
                                          uVar27 = *(undefined8 *)(param_2 + 0x56);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1a8) =
                                               *(undefined8 *)(param_2 + 0x52);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1a0) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1b8) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1b0) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x58);
                                          uVar36 = *(undefined8 *)(param_2 + 0x5c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x5e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1c8) =
                                               *(undefined8 *)(param_2 + 0x5a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1c0) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1d8) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1d0) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x60);
                                          uVar36 = *(undefined8 *)(param_2 + 100);
                                          uVar27 = *(undefined8 *)(param_2 + 0x66);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1e8) =
                                               *(undefined8 *)(param_2 + 0x62);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1e0) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1f8) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x1f0) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x68);
                                          uVar36 = *(undefined8 *)(param_2 + 0x6c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x6e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x208) =
                                               *(undefined8 *)(param_2 + 0x6a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x200) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x218) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x210) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x70);
                                          uVar36 = *(undefined8 *)(param_2 + 0x74);
                                          uVar27 = *(undefined8 *)(param_2 + 0x76);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x228) =
                                               *(undefined8 *)(param_2 + 0x72);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x220) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x238) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x230) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x78);
                                          uVar36 = *(undefined8 *)(param_2 + 0x7c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x7e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x248) =
                                               *(undefined8 *)(param_2 + 0x7a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x240) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 600) = uVar27;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x250) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x80);
                                          uVar36 = *(undefined8 *)(param_2 + 0x84);
                                          uVar27 = *(undefined8 *)(param_2 + 0x86);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x268) =
                                               *(undefined8 *)(param_2 + 0x82);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x260) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x278) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x270) = uVar36
                                          ;
                                          uVar26 = *(undefined8 *)(param_2 + 0x88);
                                          uVar36 = *(undefined8 *)(param_2 + 0x8c);
                                          uVar27 = *(undefined8 *)(param_2 + 0x8e);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x288) =
                                               *(undefined8 *)(param_2 + 0x8a);
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x280) = uVar26
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x298) = uVar27
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x290) = uVar36
                                          ;
                                          *(undefined8 *)(puVar20 + uVar31 * 0x24c + 0x2a0) =
                                               *(undefined8 *)(param_2 + 0x90);
                                        }
                                        iVar23 = iVar23 + -0x24c;
                                        do {
                                          bVar21 = iVar23 != -1;
                                          iVar23 = iVar23 + 1;
                                          *(char *)puVar29 = (char)*puVar32;
                                          puVar29 = (uint *)((long)puVar29 + 1);
                                          puVar32 = (uint *)((long)puVar32 + 1);
                                        } while (bVar21);
                                        if (*(code **)(puVar20 + 0x58) != (code *)0x0) {
                                          (**(code **)(puVar20 + 0x58))();
                                        }
                                        uVar35 = 0;
                                        goto LAB_0010801c;
                                      }
LAB_00108398:
                                      pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                      if ((pcVar28 != (code *)0x0) &&
                                         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                        pcVar24 = "enSecondInputChn error\n";
                                        goto LAB_00108010;
                                      }
                                    }
                                    else {
LAB_00108368:
                                      pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                      if ((pcVar28 != (code *)0x0) &&
                                         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                        pcVar24 = "enNetraMode error\n";
                                        goto LAB_00108010;
                                      }
                                    }
                                  }
                                  else {
LAB_00108338:
                                    pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                    if ((pcVar28 != (code *)0x0) &&
                                       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                      pcVar24 = "enFirstInputChn error\n";
                                      goto LAB_00108010;
                                    }
                                  }
                                }
                                else {
LAB_00108308:
                                  pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                  if ((pcVar28 != (code *)0x0) &&
                                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                    pcVar24 = "enChnIdPos error\n";
                                    goto LAB_00108010;
                                  }
                                }
                              }
                              else {
LAB_001082d8:
                                pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                                if ((pcVar28 != (code *)0x0) &&
                                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                  pcVar24 = "enChnId error\n";
                                  goto LAB_00108010;
                                }
                              }
                            }
                            else {
LAB_001082a8:
                              pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                              if ((pcVar28 != (code *)0x0) &&
                                 (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                                pcVar24 = "enChnDataSrc error\n";
                                goto LAB_00108010;
                              }
                            }
                          }
                          else {
                            pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                            if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0))
                            {
                              pcVar24 = "u8DecOutpSel error\n";
                              goto LAB_00108010;
                            }
                          }
                        }
                        else {
                          pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                          if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                            pcVar24 = "enDecDataWidth error\n";
                            goto LAB_00108010;
                          }
                        }
                      }
                      else {
                        pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                        if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                          pcVar24 = "enAudDacSrc error\n";
                          goto LAB_00108010;
                        }
                      }
                    }
                    else {
                      pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                      if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                        pcVar24 = "enDecIntfMode error\n";
                        goto LAB_00108010;
                      }
                    }
                  }
                  else {
                    pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                    if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                      pcVar24 = "enDecClkMode error\n";
                      goto LAB_00108010;
                    }
                  }
                }
                else {
                  pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                  if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar24 = "enEncIntfMode error\n";
                    goto LAB_00108010;
                  }
                }
              }
              else {
                pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
                if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar24 = "enEncClkMode error\n";
                  goto LAB_00108010;
                }
              }
            }
            else {
              pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
              if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar24 = "aenEncSrc error\n";
                goto LAB_00108010;
              }
            }
          }
          else {
LAB_001080c0:
            pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
            if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar24 = "u8CasPos error\n";
              goto LAB_00108010;
            }
          }
        }
        else {
LAB_00108090:
          pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
          if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar24 = "u8CasNum error\n";
            goto LAB_00108010;
          }
        }
      }
      else {
        pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
        if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar24 = "enAudSamplerate error\n";
          goto LAB_00108010;
        }
      }
    }
    else {
      pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar24 = "enCoaudMode error\n";
        goto LAB_00108010;
      }
    }
  }
  else {
    pcVar28 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar28 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar24 = "workmode error\n";
LAB_00108010:
      (*pcVar28)(pcVar24);
    }
  }
LAB_00108014:
  uVar35 = 0xe0228004;
LAB_0010801c:
  if (*(long *)(lVar19 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar35;
}


// ==== FUNC NI_SDK_SetMsgLevel @ 0010a774 (fileoff-ish base 00100000)

undefined8 NI_SDK_SetMsgLevel(uint param_1)

{
  if (4 < param_1) {
    param_1 = 1;
  }
  *(uint *)PTR_genMsgLevel_00115218 = param_1;
  return 0;
}


// ==== FUNC NI_SDK_Register @ 0010a794 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 NI_SDK_Register(uint *param_1)

{
  uint uVar1;
  byte bVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  long lVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  undefined8 uVar12;
  undefined8 uVar13;
  undefined8 uVar14;
  undefined *puVar15;
  undefined *puVar16;
  bool bVar17;
  int iVar18;
  undefined4 uVar19;
  char *pcVar20;
  undefined1 *puVar21;
  code *pcVar22;
  ulong uVar23;
  undefined1 *puVar24;
  ulong uVar25;
  long lVar26;
  long lVar27;
  uint uVar28;
  long lVar29;
  long lVar30;
  long lVar31;
  long lVar32;
  undefined8 uVar33;
  undefined8 uVar34;
  undefined8 uVar35;
  undefined8 uVar36;
  undefined8 uVar37;
  undefined8 uVar38;
  undefined8 uVar39;
  undefined8 uVar40;
  char local_9c [4];
  char local_98 [4];
  byte local_94 [4];
  long local_90;
  
  puVar15 = PTR_gstNiCtx_00115208;
  lVar5 = tpidr_el0;
  local_90 = *(long *)(lVar5 + 0x28);
  local_98[0] = '\0';
  local_9c[0] = '\0';
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    uVar19 = 0;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (1 < *(uint *)PTR_genMsgLevel_00115218)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("xs9922 has registered\n");
      uVar19 = 0;
    }
  }
  else {
    uVar19 = 0xe0228004;
    if (param_1 == (uint *)0x0) {
      uVar19 = 0xe0228007;
    }
    else if (((((char)param_1[9] == '\x01') && (*param_1 < 2)) && (*(long *)(param_1 + 10) != 0)) &&
            (*(long *)(param_1 + 0xc) != 0)) {
      puVar24 = PTR_gstNiCtx_00115208 + 8;
      *puVar24 = (char)*param_1;
      if ((puVar15 + 9 < param_1 + 0x16) &&
         (puVar21 = (undefined1 *)((long)param_1 + 1), puVar21 < puVar15 + 0x60)) {
        iVar18 = 1;
      }
      else {
        uVar33 = *(undefined8 *)((long)param_1 + 1);
        puVar24 = puVar15 + 0x58;
        uVar36 = *(undefined8 *)((long)param_1 + 0x19);
        uVar35 = *(undefined8 *)((long)param_1 + 0x11);
        puVar21 = (undefined1 *)((long)param_1 + 0x51);
        uVar38 = *(undefined8 *)((long)param_1 + 0x29);
        uVar37 = *(undefined8 *)((long)param_1 + 0x21);
        iVar18 = 0x51;
        uVar40 = *(undefined8 *)((long)param_1 + 0x39);
        uVar39 = *(undefined8 *)((long)param_1 + 0x31);
        *(undefined8 *)(puVar15 + 0x11) = *(undefined8 *)((long)param_1 + 9);
        *(undefined8 *)(puVar15 + 9) = uVar33;
        uVar34 = *(undefined8 *)((long)param_1 + 0x49);
        uVar33 = *(undefined8 *)((long)param_1 + 0x41);
        *(undefined8 *)(puVar15 + 0x21) = uVar36;
        *(undefined8 *)(puVar15 + 0x19) = uVar35;
        *(undefined8 *)(puVar15 + 0x31) = uVar38;
        *(undefined8 *)(puVar15 + 0x29) = uVar37;
        *(undefined8 *)(puVar15 + 0x41) = uVar40;
        *(undefined8 *)(puVar15 + 0x39) = uVar39;
        *(undefined8 *)(puVar15 + 0x51) = uVar34;
        *(undefined8 *)(puVar15 + 0x49) = uVar33;
      }
      iVar18 = iVar18 + -0x58;
      do {
        puVar24 = puVar24 + 1;
        bVar17 = iVar18 != -1;
        iVar18 = iVar18 + 1;
        *puVar24 = *puVar21;
        puVar16 = PTR_genMsgLevel_00115218;
        puVar21 = puVar21 + 1;
      } while (bVar17);
      pcVar22 = *(code **)(puVar15 + 0x48);
      *(undefined4 *)PTR_genMsgLevel_00115218 = 3;
      if (pcVar22 != (code *)0x0) {
        (*pcVar22)("Ver:V1.2.0 Bulid:Apr 14 2025 15:30:18\n");
      }
      iVar18 = *(int *)(puVar15 + 0x28);
      bVar2 = puVar15[0x2c];
      uVar23 = (ulong)bVar2;
      *(undefined4 *)puVar16 = 1;
      if ((iVar18 == 1) && (bVar2 != 0)) {
        uVar25 = 0;
        puVar24 = puVar15 + 0x2e;
        do {
          uVar3 = *puVar24;
          uVar4 = puVar24[-1];
          if (*(code **)(puVar15 + 0x38) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic read fuc!\n";
              goto LAB_0010a9bc;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x38))(uVar4,uVar3,0x40f0,local_9c);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic read error!\n";
LAB_0010a9bc:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x38) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic read fuc!\n";
              goto LAB_0010aa0c;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x38))(uVar4,uVar3,0x40f1,local_98);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic read error!\n";
LAB_0010aa0c:
              (*pcVar22)(pcVar20);
            }
          }
          if ((local_9c[0] != -0x67) || (local_98[0] != '\"')) {
            if ((*(code **)(puVar15 + 0x48) != (code *)0x0) && (*(int *)puVar16 != 0)) {
              (**(code **)(puVar15 + 0x48))("the id of the xs9922 don\'t match\n");
            }
            NiSdkPrintNum(uVar25 & 0xffffffff,"AdCount = ");
            NiSdkPrintNum(uVar4,"I2cDev = ");
            NiSdkPrintNum(uVar3,"DevAddr = ");
            NiSdkPrintNum(local_9c[0],"u8RegId1 = ");
            NiSdkPrintNum(local_98[0],"u8RegId0 = ");
            uVar19 = 0xe0228001;
            goto LAB_0010a884;
          }
          uVar23 = (ulong)(byte)puVar15[0x2c];
          uVar25 = uVar25 + 1;
          puVar24 = puVar24 + 2;
        } while (uVar25 < uVar23);
      }
      puVar16 = PTR_genMsgLevel_00115218;
      uVar14 = DAT_00102c60;
      uVar13 = DAT_00102c58;
      uVar12 = DAT_00102c50;
      uVar11 = _UNK_00102c28;
      uVar10 = _DAT_00102c20;
      uVar9 = _UNK_00102c18;
      uVar8 = _DAT_00102c10;
      uVar7 = _UNK_00102be8;
      uVar6 = _DAT_00102be0;
      uVar40 = _UNK_00102bd8;
      uVar39 = _DAT_00102bd0;
      uVar38 = _UNK_00102bb8;
      uVar37 = _DAT_00102bb0;
      uVar36 = _UNK_00102b98;
      uVar35 = _DAT_00102b90;
      uVar34 = _UNK_00102b88;
      uVar33 = _DAT_00102b80;
      if ((int)uVar23 != 0) {
        uVar23 = 0;
        do {
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x60) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x68) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x78) = uVar38;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x70) = uVar37;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x88) = uVar9;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x80) = uVar8;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xd0) = uVar9;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 200) = uVar8;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x17c) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xc0) = uVar36;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xb8) = uVar35;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x182) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x18c) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x108) = uVar7;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x100) = uVar6;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x118) = uVar9;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x110) = uVar8;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x160) = uVar9;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x158) = uVar8;
          puVar15[uVar23 * 0x24c + 0x1a7] = 0;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x1a5) = 0;
          puVar15[uVar23 * 0x24c + 0x197] = 0;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x195) = 0;
          puVar15[uVar23 * 0x24c + 0x1b7] = 0;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x1b5) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1d0) = uVar11;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1c8) = uVar10;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x90) = 0;
          puVar15[uVar23 * 0x24c + 0x1c7] = 0;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x1c5) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1e0) = uVar40;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1d8) = uVar39;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1f1) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1f9) = 0;
          puVar15[uVar23 * 0x24c + 0x1f0] = 0x14;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x21c) = 0x80800000000;
          puVar15[uVar23 * 0x24c + 0x207] = 0;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x205) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x210) = 0x808;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x234) = uVar13;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x214) = uVar13;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x224) = uVar13;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x24c) = 0x80800000000;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x22c) = 0x80800000000;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x23c) = 0x80800000000;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x98) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x244) = uVar13;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0xa0) = 1;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xac) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x28c) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xa4) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0xb4) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xd8) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xe0) = uVar13;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0xe8) = 1;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0xfc) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xec) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0xf4) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x120) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x128) = uVar12;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x130) = 1;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x13c) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x134) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x144) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x150) = uVar34;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x148) = uVar33;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x168) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x170) = uVar14;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x178) = 1;
          *(undefined2 *)(puVar15 + uVar23 * 0x24c + 0x18a) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x198) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x1a0) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1a8) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x1b0) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1b8) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x1c0) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x1e8) = uVar13;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x200) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x208) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x268) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 600) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x260) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x278) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x270) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x280) = 0x70001;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x284) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x2a0) = 0;
          *(undefined8 *)(puVar15 + uVar23 * 0x24c + 0x298) = 0;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x2a8) = 0x70001;
          iVar18 = *(int *)(puVar15 + uVar23 * 4 + 8);
          puVar15[uVar23 * 0x24c + 0x194] = 8;
          puVar15[uVar23 * 0x24c + 0x1a4] = 8;
          puVar15[uVar23 * 0x24c + 0x1b4] = 8;
          puVar15[uVar23 * 0x24c + 0x1c4] = 8;
          puVar15[uVar23 * 0x24c + 0x204] = 8;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x254) = 1;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x26c) = 0x70001;
          *(undefined4 *)(puVar15 + uVar23 * 0x24c + 0x294) = 0x70001;
          pcVar22 = *(code **)(puVar15 + 0x30);
          uVar3 = puVar15[uVar23 * 2 + 0x2e];
          uVar4 = puVar15[uVar23 * 2 + 0x2d];
          if (iVar18 == 1) {
            if (pcVar22 != (code *)0x0) {
              iVar18 = (*pcVar22)(uVar4,uVar3,0x4f00,1);
              goto joined_r0x0010ad34;
            }
LAB_0010ad50:
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010ad64;
            }
          }
          else {
            if (pcVar22 == (code *)0x0) goto LAB_0010ad50;
            iVar18 = (*pcVar22)(uVar4,uVar3,0x4f00,0);
joined_r0x0010ad34:
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010ad64:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010adb4;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4080,7);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010adb4:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010ae04;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4119,1);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010ae04:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010ae54;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x803,0);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010ae54:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010aea4;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x1803,0);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010aea4:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010aef4;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x2803,0);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010aef4:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010af44;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x3803,0);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010af44:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010af94;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4020,0);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010af94:
              (*pcVar22)(pcVar20);
            }
          }
          uVar28 = 0;
          do {
            uVar1 = uVar28 << 0xc | 0x80e;
            if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
              pcVar22 = *(code **)(puVar15 + 0x48);
              if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
                pcVar20 = "no iic write fuc!\n";
                goto LAB_0010b008;
              }
            }
            else {
              iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,uVar1,0);
              if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0))
                 && (*(int *)puVar16 != 0)) {
                pcVar20 = "iic write error!\n";
LAB_0010b008:
                (*pcVar22)(pcVar20);
              }
            }
            if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
              pcVar22 = *(code **)(puVar15 + 0x48);
              if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
                pcVar20 = "no iic write fuc!\n";
                goto LAB_0010b058;
              }
            }
            else {
              iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,uVar1,0x20);
              if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0))
                 && (*(int *)puVar16 != 0)) {
                pcVar20 = "iic write error!\n";
LAB_0010b058:
                (*pcVar22)(pcVar20);
              }
            }
            if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
              pcVar22 = *(code **)(puVar15 + 0x48);
              if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
                pcVar20 = "no iic write fuc!\n";
                goto LAB_0010afa0;
              }
            }
            else {
              iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,uVar1,0x28);
              if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0))
                 && (*(int *)puVar16 != 0)) {
                pcVar20 = "iic write error!\n";
LAB_0010afa0:
                (*pcVar22)(pcVar20);
              }
            }
            bVar17 = uVar28 < 3;
            uVar28 = uVar28 + 1;
          } while (bVar17);
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b0f8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4020,3);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b0f8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b148;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x803,0xf);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b148:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b198;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x1803,0xf);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b198:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b1e8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x2803,0xf);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b1e8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b238;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x3803,0xf);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b238:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b288;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x800,0x16);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b288:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b2d8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x1800,0x16);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b2d8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b328;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x2800,0x16);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b328:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b378;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x3800,0x16);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b378:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b3c8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4205,0x36);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b3c8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b418;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4215,0x36);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b418:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b468;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4225,0x36);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b468:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b4b8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4235,0x36);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b4b8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x40) != (code *)0x0) {
            (**(code **)(puVar15 + 0x40))(10);
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b518;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4205,0x26);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b518:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b568;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4215,0x26);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b568:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b5b8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4225,0x26);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b5b8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b608;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x4235,0x26);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b608:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b658;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x800,0x17);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b658:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b6a8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x1800,0x17);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b6a8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010b6f8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x2800,0x17);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010b6f8:
              (*pcVar22)(pcVar20);
            }
          }
          if (*(code **)(puVar15 + 0x30) == (code *)0x0) {
            pcVar22 = *(code **)(puVar15 + 0x48);
            if ((pcVar22 != (code *)0x0) && (*(int *)puVar16 != 0)) {
              pcVar20 = "no iic write fuc!\n";
              goto LAB_0010aad8;
            }
          }
          else {
            iVar18 = (**(code **)(puVar15 + 0x30))(uVar4,uVar3,0x3800,0x17);
            if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)) &&
               (*(int *)puVar16 != 0)) {
              pcVar20 = "iic write error!\n";
LAB_0010aad8:
              (*pcVar22)(pcVar20);
            }
          }
          NiSdkDevInit(uVar23 & 0xffffffff);
          uVar23 = uVar23 + 1;
        } while (uVar23 < (byte)puVar15[0x2c]);
        if (puVar15[0x2c] != 0) {
          lVar26 = 0;
          lVar31 = 0;
          lVar29 = 0;
          uVar23 = 0;
          do {
            uVar25 = 0;
            uVar3 = puVar15[uVar23 * 2 + 0x2e];
            uVar4 = puVar15[uVar23 * 2 + 0x2d];
            lVar27 = lVar26;
            lVar30 = lVar29;
            lVar32 = lVar31;
            do {
              *(undefined4 *)(puVar15 + lVar30 * 4 + 0x34c) = 0;
              *(undefined4 *)(puVar15 + lVar32 + 0x364) = 0;
              *(undefined8 *)(puVar15 + lVar32 + 0x35c) = uVar13;
              puVar15[lVar30 + 0x3cc] = 0;
              *(undefined4 *)(puVar15 + lVar27 + 0x303) = 0;
              *(undefined2 *)(puVar15 + lVar27 + 0x300) = 0x8000;
              puVar15[lVar27 + 0x302] = 0x80;
              *(undefined4 *)(puVar15 + lVar32 + 0x38c) = 0;
              uVar19 = NiSdkGetBurstPower(uVar23 & 0xffffffff,uVar25 & 0xffffffff);
              pcVar22 = *(code **)(puVar15 + 0x38);
              uVar28 = (int)uVar25 << 0xc;
              *(undefined4 *)(puVar15 + lVar32 + 0x390) = uVar19;
              local_94[0] = 0;
              if (pcVar22 == (code *)0x0) {
                if ((*(code **)(puVar15 + 0x48) != (code *)0x0) &&
                   (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  (**(code **)(puVar15 + 0x48))("no iic read fuc!\n");
                }
LAB_0010b898:
                pcVar22 = *(code **)(puVar15 + 0x38);
                if (pcVar22 != (code *)0x0) goto LAB_0010b8a0;
LAB_0010b8f8:
                pcVar22 = *(code **)(puVar15 + 0x48);
                if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar20 = "no iic read fuc!\n";
LAB_0010b918:
                  (*pcVar22)(pcVar20);
                }
              }
              else {
                iVar18 = (*pcVar22)(uVar4,uVar3,uVar28,local_94);
                if (iVar18 == 0) {
                  puVar15[lVar32 + 0x394] = local_94[0] & 1;
                  pcVar22 = *(code **)(puVar15 + 0x38);
                }
                else {
                  if ((*(code **)(puVar15 + 0x48) == (code *)0x0) ||
                     (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010b898;
                  (**(code **)(puVar15 + 0x48))("iic read error!\n");
                  pcVar22 = *(code **)(puVar15 + 0x38);
                }
                if (pcVar22 == (code *)0x0) goto LAB_0010b8f8;
LAB_0010b8a0:
                iVar18 = (*pcVar22)(uVar4,uVar3,uVar28 | 0xb59,puVar15 + lVar32 + 0x395);
                if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)
                    ) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar20 = "iic read error!\n";
                  goto LAB_0010b918;
                }
              }
              if (*(code **)(puVar15 + 0x38) == (code *)0x0) {
                pcVar22 = *(code **)(puVar15 + 0x48);
                if ((pcVar22 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar20 = "no iic read fuc!\n";
                  goto LAB_0010b7b0;
                }
              }
              else {
                iVar18 = (**(code **)(puVar15 + 0x38))
                                   (uVar4,uVar3,uVar28 | 0xb5a,puVar15 + lVar32 + 0x396);
                if (((iVar18 != 0) && (pcVar22 = *(code **)(puVar15 + 0x48), pcVar22 != (code *)0x0)
                    ) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar20 = "iic read error!\n";
LAB_0010b7b0:
                  (*pcVar22)(pcVar20);
                }
              }
              uVar25 = uVar25 + 1;
              lVar30 = lVar30 + 1;
              lVar32 = lVar32 + 0xc;
              lVar27 = lVar27 + 0x14;
            } while (uVar25 != 4);
            uVar23 = uVar23 + 1;
            lVar29 = lVar29 + 4;
            lVar31 = lVar31 + 0x30;
            lVar26 = lVar26 + 0x50;
          } while (uVar23 < (byte)puVar15[0x2c]);
        }
      }
      uVar19 = 0;
      *(undefined4 *)puVar15 = 1;
    }
  }
LAB_0010a884:
  if (*(long *)(lVar5 + 0x28) != local_90) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar19;
}


// ==== FUNC NiSdkPrintNum @ 0010ba10 (fileoff-ish base 00100000)

void NiSdkPrintNum(ulong param_1,char *param_2)

{
  byte bVar1;
  long lVar2;
  byte bVar3;
  uint uVar4;
  char cVar5;
  byte *pbVar6;
  byte *pbVar7;
  uint uVar8;
  char *pcVar10;
  char *pcVar9;
  uint uVar11;
  char local_50 [40];
  long local_28;
  
  pcVar9 = local_50;
  lVar2 = tpidr_el0;
  local_28 = *(long *)(lVar2 + 0x28);
  cVar5 = *param_2;
  local_50[8] = '\0';
  local_50[9] = '\0';
  local_50[10] = '\0';
  local_50[0xb] = '\0';
  local_50[0xc] = '\0';
  local_50[0xd] = '\0';
  local_50[0xe] = '\0';
  local_50[0xf] = '\0';
  local_50[0] = '\0';
  local_50[1] = '\0';
  local_50[2] = '\0';
  local_50[3] = '\0';
  local_50[4] = '\0';
  local_50[5] = '\0';
  local_50[6] = '\0';
  local_50[7] = '\0';
  local_50[0x18] = '\0';
  local_50[0x19] = '\0';
  local_50[0x1a] = '\0';
  local_50[0x1b] = '\0';
  local_50[0x1c] = '\0';
  local_50[0x1d] = '\0';
  local_50[0x1e] = '\0';
  local_50[0x1f] = '\0';
  local_50[0x10] = '\0';
  local_50[0x11] = '\0';
  local_50[0x12] = '\0';
  local_50[0x13] = '\0';
  local_50[0x14] = '\0';
  local_50[0x15] = '\0';
  local_50[0x16] = '\0';
  local_50[0x17] = '\0';
  if (cVar5 != '\0') {
    pcVar10 = local_50;
    do {
      param_2 = param_2 + 1;
      pcVar9 = pcVar10 + 1;
      *pcVar10 = cVar5;
      cVar5 = *param_2;
      pcVar10 = pcVar9;
    } while (cVar5 != '\0');
  }
  pcVar9[0] = ' ';
  pcVar9[1] = '0';
  pcVar9[2] = 'x';
  uVar4 = (uint)param_1;
  if ((param_1 >> 0x1c & 0xf) == 0) {
    uVar11 = uVar4 >> 0x18;
    pbVar6 = (byte *)(pcVar9 + 3);
    if (uVar11 != 0) goto LAB_0010baa0;
    if (0xfffff < uVar4) {
      uVar11 = uVar4 >> 0x14;
      pbVar7 = pbVar6;
      goto LAB_0010bab8;
    }
    if (0xffff < uVar4) {
      uVar8 = uVar4 >> 0x10;
      goto LAB_0010bad0;
    }
    uVar11 = uVar4 >> 0xc & 0xf;
    pbVar7 = pbVar6;
    if (uVar11 != 0) goto LAB_0010bae8;
    uVar8 = uVar4 >> 8 & 0xf;
    if (uVar8 != 0) goto LAB_0010bb00;
    uVar11 = uVar4 >> 4 & 0xf;
    if (uVar11 != 0) goto LAB_0010bb18;
    if ((param_1 & 0xf) == 0) {
      pbVar7 = (byte *)(pcVar9 + 4);
      pcVar9[3] = '0';
      goto LAB_0010bb44;
    }
  }
  else {
    bVar1 = (byte)(param_1 >> 0x18) >> 4 | 0x30;
    if (4 < ((uint)(param_1 >> 0x1d) & 7)) {
      bVar1 = ((byte)(param_1 >> 0x1c) & 0xf) + 0x57;
    }
    pbVar6 = (byte *)(pcVar9 + 4);
    uVar11 = uVar4 >> 0x18 & 0xf;
    pcVar9[3] = bVar1;
LAB_0010baa0:
    bVar1 = (byte)uVar11 | 0x30;
    if (9 < uVar11) {
      bVar1 = (byte)uVar11 + 0x57;
    }
    uVar11 = uVar4 >> 0x14 & 0xf;
    *pbVar6 = bVar1;
    pbVar7 = pbVar6 + 1;
LAB_0010bab8:
    uVar8 = uVar4 >> 0x10 & 0xf;
    bVar1 = (byte)uVar11 | 0x30;
    if (9 < uVar11) {
      bVar1 = (byte)uVar11 + 0x57;
    }
    pbVar6 = pbVar7 + 1;
    *pbVar7 = bVar1;
LAB_0010bad0:
    bVar1 = (byte)uVar8 | 0x30;
    if (9 < uVar8) {
      bVar1 = (byte)uVar8 + 0x57;
    }
    uVar11 = uVar4 >> 0xc & 0xf;
    *pbVar6 = bVar1;
    pbVar7 = pbVar6 + 1;
LAB_0010bae8:
    uVar8 = uVar4 >> 8 & 0xf;
    bVar1 = (byte)uVar11 | 0x30;
    if (9 < uVar11) {
      bVar1 = (byte)uVar11 + 0x57;
    }
    pbVar6 = pbVar7 + 1;
    *pbVar7 = bVar1;
LAB_0010bb00:
    uVar11 = uVar4 >> 4 & 0xf;
    bVar1 = (byte)uVar8 | 0x30;
    if (9 < uVar8) {
      bVar1 = (byte)uVar8 + 0x57;
    }
    *pbVar6 = bVar1;
    pbVar7 = pbVar6 + 1;
LAB_0010bb18:
    bVar1 = (byte)uVar11 | 0x30;
    if (9 < uVar11) {
      bVar1 = (byte)uVar11 + 0x57;
    }
    pbVar6 = pbVar7 + 1;
    *pbVar7 = bVar1;
  }
  bVar3 = (byte)(uVar4 & 0xf);
  bVar1 = bVar3 | 0x30;
  if (9 < (uVar4 & 0xf)) {
    bVar1 = bVar3 + 0x57;
  }
  pbVar7 = pbVar6 + 1;
  *pbVar6 = bVar1;
LAB_0010bb44:
  pbVar7[0] = 10;
  pbVar7[1] = 0;
  if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
    (**(code **)(PTR_gstNiCtx_00115208 + 0x48))(local_50);
  }
  if (*(long *)(lVar2 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkDevInit @ 0010bbec (fileoff-ish base 00100000)

void NiSdkDevInit(ulong param_1)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  undefined1 uVar8;
  undefined1 uVar9;
  ushort uVar10;
  long lVar11;
  undefined *puVar12;
  undefined *puVar13;
  bool bVar14;
  int iVar15;
  int iVar16;
  char *pcVar17;
  code *pcVar18;
  undefined1 *puVar19;
  undefined1 *puVar20;
  ulong uVar21;
  uint uVar22;
  undefined8 uVar23;
  undefined8 *puVar24;
  undefined8 local_80;
  long local_78;
  
  puVar13 = PTR_genMsgLevel_00115218;
  puVar12 = PTR_gstNiCtx_00115208;
  uVar23 = DAT_00102c40;
  lVar11 = tpidr_el0;
  uVar21 = 0;
  local_78 = *(long *)(lVar11 + 0x28);
  puVar19 = PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 2 + 0x2e;
  uVar1 = *puVar19;
  puVar24 = (undefined8 *)(PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 0x24c + 0xa4);
  puVar20 = PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 2 + 0x2d;
  uVar2 = *puVar20;
  local_80 = 0;
  do {
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if (pcVar18 != (code *)0x0 && *(int *)puVar13 != 0) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bd38;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))
                         (*puVar20,*puVar19,
                          (*(ushort *)((long)puVar24 + -0xc) & 0xff) * 0x10 + 0x4200,0x3f);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bd38:
        (*pcVar18)(pcVar17);
      }
    }
    iVar15 = (int)uVar21;
    uVar22 = iVar15 << 0xc;
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bd8c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x100,0x35);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bd8c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bde0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x104,0x48);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bde0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010be30;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x300,0x3f);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010be30:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010be84;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x105,0xe1);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010be84:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bed8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x101,0x42);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bed8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bf2c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x102,0x40);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bf2c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bf80;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x116,0x3c);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bf80:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bfd4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x117,0x23);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bfd4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c028;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x333,9);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c028:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c07c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x337,0xd9);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c07c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c0d0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x338,10);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c0d0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c124;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x11c,0x32);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c124:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c178;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x149,1);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c178:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c1cc;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x1bf,0x4e);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c1cc:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c220;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x10e,0x78);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c220:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c274;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x10f,0x92);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c274:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c2c8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x110,0x70);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c2c8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c31c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x111,0x40);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c31c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c370;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x30d,0x78);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c370:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c3c4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x30f,0x70);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c3c4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c418;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x310,0x40);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c418:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c46c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x311,0x80);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c46c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c4c0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x314,0x66);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c4c0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c514;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x130,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c514:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c568;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x315,0x23);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c568:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c5bc;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb64,2);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c5bc:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c610;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x1e2,3);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c610:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c664;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb55,0x80);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c664:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c6b8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb56,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c6b8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c70c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb59,4);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c70c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c760;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb5a,1);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c760:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c7b4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb5c,7);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c7b4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c808;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb5e,5);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c808:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c85c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb4b,0x10);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c85c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c8b0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb4e,5);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c8b0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c904;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb51,0x21);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c904:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c958;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb15,3);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c958:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010c9ac;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb16,3);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010c9ac:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ca00;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb17,3);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ca00:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ca54;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb07,3);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ca54:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010caa8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb08,5);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010caa8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cafc;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xb1a,0x10);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cafc:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cb50;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x158,1);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cb50:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cba4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa88,0x20);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cba4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cbf8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa61,9);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cbf8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cc4c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa62,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cc4c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cca0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa63,0xe);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cca0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ccf4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa64,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ccf4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cd48;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa65,0xfc);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cd48:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cd9c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa67,0xe5);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cd9c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cdf0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa69,0xef);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cdf0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ce44;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa6b,0x1b);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ce44:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ce98;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa6d,0x2f);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ce98:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010ceec;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa6f,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010ceec:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cf40;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa71,0xc2);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cf40:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cf94;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa72,0xff);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cf94:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010cfe8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa73,0xd0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010cfe8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d03c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa74,0xff);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d03c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d090;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa75,0x29);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d090:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d0e4;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa77,0x57);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d0e4:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d138;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa78,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d138:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d18c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa79,0x10);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d18c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d1e0;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa7a,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d1e0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d234;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa7b,0xaa);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d234:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d288;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa7d,0xb2);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d288:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d2dc;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa7f,0x24);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d2dc:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d330;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa80,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d330:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d384;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa81,0x69);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d384:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d3d8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0xa82,0);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d3d8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d430;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,iVar15 * -9 + 0x4138,0x1e);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d430:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d484;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,iVar15 * -9 + 0x413b,0x1e);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d484:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d4d8;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,iVar15 * -9 + 0x4135,0x1e);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d4d8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d52c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x802,1);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d52c:
        (*pcVar18)(pcVar17);
      }
    }
    *(undefined4 *)(puVar24 + -7) = 1;
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d58c;
      }
    }
    else {
      iVar16 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x501,0x84);
      if (((iVar16 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d58c:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d5e0;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x502,iVar15 + 0xc);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d5e0:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d634;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x504,0x68);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d634:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010bc80;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,uVar22 | 0x501,0x84);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010bc80:
        (*pcVar18)(pcVar17);
      }
    }
    *puVar24 = uVar23;
    local_80 = 6;
    NiSdkSetFreeRun(param_1,uVar21 & 0xffffffff,&local_80,1);
    NiSdkWriteRegBit(uVar2,uVar1,uVar22 | 0x50e,0,1,*(undefined4 *)((long)puVar24 + -0xc));
    uVar21 = uVar21 + 1;
    puVar24 = puVar24 + 9;
  } while (uVar21 != 4);
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010d6e4;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4244,2);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010d6e4:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010d73c;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4340,0x65);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010d73c:
      (*pcVar18)(pcVar17);
    }
  }
  iVar15 = *(int *)(puVar12 + (param_1 & 0xff) * 4 + 8);
  if (iVar15 == 1) {
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d83c;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4030,0x15);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d83c:
        (*pcVar18)(pcVar17);
      }
    }
    uVar3 = *puVar20;
    uVar4 = *puVar19;
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d8f8;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar3,uVar4,0x4802,1);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d8f8:
        (*pcVar18)(pcVar17);
      }
    }
    if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
      pcVar18 = *(code **)(puVar12 + 0x48);
      if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
        pcVar17 = "no iic write fuc!\n";
        goto LAB_0010d9a8;
      }
    }
    else {
      iVar15 = (**(code **)(puVar12 + 0x30))(uVar3,uVar4,0x4800,1);
      if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
         (*(int *)puVar13 != 0)) {
        pcVar17 = "iic write error!\n";
LAB_0010d9a8:
        (*pcVar18)(pcVar17);
      }
    }
    uVar3 = puVar12[0x10];
    uVar4 = puVar12[0x14];
    uVar22 = *(uint *)(puVar12 + 0xc);
    uVar5 = puVar12[0x20];
    uVar6 = puVar12[0x18];
    uVar10 = *(ushort *)(puVar12 + 0x24);
    uVar7 = puVar12[0x1c];
    uVar8 = *puVar19;
    uVar9 = *puVar20;
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x80,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xfc,0xd59);
    if (uVar22 < 3) {
      NiSdkMipiWriteReg(uVar9,uVar8,0,0xe4,*(undefined4 *)(&DAT_00103384 + (long)(int)uVar22 * 4));
    }
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xf0,0x32);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xe0,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    if (uVar10 < 600) {
      if (uVar10 < 0xfa) {
        if (uVar10 < 0xdc) {
          if (uVar10 == 100) {
            uVar23 = 0x20;
          }
          else if (uVar10 == 200) {
            uVar23 = 0x44;
          }
          else {
LAB_0010dff0:
            uVar23 = 0x78;
            if ((*(code **)(puVar12 + 0x48) != (code *)0x0) && (*(int *)puVar13 != 0)) {
              (**(code **)(puVar12 + 0x48))("LaneFreq Must be a multiple of 100!\n");
              goto LAB_0010e010;
            }
          }
        }
        else if (uVar10 == 0xdc) {
          uVar23 = 6;
        }
        else {
          if (uVar10 != 0xf0) goto LAB_0010dff0;
          uVar23 = 0x26;
        }
      }
      else if (uVar10 < 300) {
        if (uVar10 == 0xfa) {
          uVar23 = 0x46;
        }
        else {
          if (uVar10 != 0x10e) goto LAB_0010dff0;
          uVar23 = 8;
        }
      }
      else if (uVar10 == 300) {
        uVar23 = 0x28;
      }
      else if (uVar10 == 400) {
        uVar23 = 0x4a;
      }
      else {
        if (uVar10 != 500) goto LAB_0010dff0;
        uVar23 = 0x2c;
      }
    }
    else if (uVar10 < 0x44c) {
      if (uVar10 < 800) {
        if (uVar10 == 600) {
          uVar23 = 0x2e;
        }
        else {
          if (uVar10 != 700) goto LAB_0010dff0;
          uVar23 = 0x30;
        }
      }
      else if (uVar10 == 800) {
        uVar23 = 0x32;
      }
      else if (uVar10 == 900) {
        uVar23 = 0x72;
      }
      else {
        if (uVar10 != 1000) goto LAB_0010dff0;
        uVar23 = 0x34;
      }
    }
    else if (uVar10 < 0x514) {
      if (uVar10 == 0x44c) {
        uVar23 = 0x74;
      }
      else {
        if (uVar10 != 0x4b0) goto LAB_0010dff0;
        uVar23 = 0x36;
      }
    }
    else if (uVar10 == 0x514) {
      uVar23 = 0x76;
    }
    else if (uVar10 == 0x578) {
      uVar23 = 0x38;
    }
    else {
      if (uVar10 != 0x5dc) goto LAB_0010dff0;
LAB_0010e010:
      uVar23 = 0x78;
    }
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10044);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar23);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10030);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10040);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10050);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10080);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10090);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10020);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x45);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10035);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar5);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10045);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar3);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10055);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar4);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10085);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar6);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,0x10095);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,0);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x118,uVar7);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0x114,2);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xe0,4);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xe0,5);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xe0,7);
    NiSdkMipiWriteReg(uVar9,uVar8,0,4,1);
    NiSdkMipiWriteReg(uVar9,uVar8,0,0xe8,1);
    uVar3 = *puVar19;
    uVar4 = *puVar20;
    NiSdkMipiWriteReg(uVar4,uVar3,0,4,0);
    if (*(code **)(puVar12 + 0x40) != (code *)0x0) {
      (**(code **)(puVar12 + 0x40))(1);
    }
    NiSdkMipiWriteReg(uVar4,uVar3,0,4,1);
    uVar22 = 0;
    do {
      if (*(int *)(puVar12 + (param_1 & 0xff) * 4 + 8) == 1) {
        if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
          pcVar18 = *(code **)(puVar12 + 0x48);
          if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
            pcVar17 = "no iic write fuc!\n";
            goto LAB_0010e73c;
          }
        }
        else {
          iVar15 = (**(code **)(puVar12 + 0x30))(*puVar20,*puVar19,(uVar22 & 0xff) << 0xc | 0xe08,1)
          ;
          if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
             (*(int *)puVar13 != 0)) {
            pcVar17 = "iic write error!\n";
LAB_0010e73c:
            (*pcVar18)(pcVar17);
          }
        }
        if (*(code **)(puVar12 + 0x40) != (code *)0x0) {
          (**(code **)(puVar12 + 0x40))(10);
        }
      }
      NiSdkWriteRegBit(uVar2,uVar1,(uVar22 & 0xff) << 0xc | 0x800,2,2,0);
      bVar14 = uVar22 < 3;
      uVar22 = uVar22 + 1;
    } while (bVar14);
    goto LAB_0010dea8;
  }
  if (iVar15 != 0) goto LAB_0010dea8;
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010d7e4;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x411a,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010d7e4:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010d8a0;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x411d,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010d8a0:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010d950;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4120,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010d950:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010db1c;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4123,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010db1c:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010db74;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4126,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010db74:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dbcc;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4129,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dbcc:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dc24;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x412c,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dc24:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dc7c;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x412f,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dc7c:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dcd4;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4132,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dcd4:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dd2c;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4135,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dd2c:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dd84;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4138,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dd84:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010dddc;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x413b,0x1e);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010dddc:
      (*pcVar18)(pcVar17);
    }
  }
  if (*(code **)(puVar12 + 0x30) == (code *)0x0) {
    pcVar18 = *(code **)(puVar12 + 0x48);
    if ((pcVar18 != (code *)0x0) && (*(int *)puVar13 != 0)) {
      pcVar17 = "no iic write fuc!\n";
      goto LAB_0010de34;
    }
  }
  else {
    iVar15 = (**(code **)(puVar12 + 0x30))(uVar2,uVar1,0x4030,0);
    if (((iVar15 != 0) && (pcVar18 = *(code **)(puVar12 + 0x48), pcVar18 != (code *)0x0)) &&
       (*(int *)puVar13 != 0)) {
      pcVar17 = "iic write error!\n";
LAB_0010de34:
      (*pcVar18)(pcVar17);
    }
  }
  NiSdkWriteRegBit(uVar2,uVar1,0x800,2,2,1);
  NiSdkWriteRegBit(uVar2,uVar1,0x1800,2,2,1);
  NiSdkWriteRegBit(uVar2,uVar1,0x2800,2,2,1);
  NiSdkWriteRegBit(uVar2,uVar1,0x3800,2,2,1);
LAB_0010dea8:
  if (*(code **)(puVar12 + 0x40) != (code *)0x0) {
    (**(code **)(puVar12 + 0x40))(1);
  }
  if (*(long *)(lVar11 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkGetBurstPower @ 0010e758 (fileoff-ish base 00100000)

uint NiSdkGetBurstPower(ulong param_1,int param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  uint uVar6;
  uint uVar7;
  long lVar8;
  undefined *puVar9;
  undefined *puVar10;
  bool bVar11;
  int iVar12;
  int iVar13;
  char *pcVar14;
  code *pcVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  byte local_78 [4];
  byte local_74 [4];
  byte local_70 [4];
  byte local_6c [4];
  long local_68;
  
  puVar10 = PTR_genMsgLevel_00115218;
  puVar9 = PTR_gstNiCtx_00115208;
  uVar6 = param_2 << 0xc;
  uVar1 = param_2 << 0xc | 0x147;
  lVar8 = tpidr_el0;
  local_68 = *(long *)(lVar8 + 0x28);
  local_6c[0] = 0;
  uVar4 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2e];
  local_70[0] = 0;
  uVar5 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2d];
  local_74[0] = 0;
  local_78[0] = 0;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar15 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar15 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_0010e818;
    }
  }
  else {
    iVar12 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(uVar5,uVar4,uVar1,0);
    if (((iVar12 != 0) && (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 != (code *)0x0)) &&
       (*(int *)puVar10 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_0010e818:
      (*pcVar15)(pcVar14);
    }
  }
  iVar12 = 0;
  uVar17 = 0;
  uVar16 = 0xffffffff;
  uVar18 = 0;
  do {
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar15 = *(code **)(puVar9 + 0x48);
      if (pcVar15 != (code *)0x0 && *(int *)puVar10 != 0) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_0010e8c8;
      }
    }
    else {
      iVar13 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0x12,local_6c);
      if (((iVar13 != 0) && (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 != (code *)0x0)) &&
         (*(int *)puVar10 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_0010e8c8:
        (*pcVar15)(pcVar14);
      }
    }
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar15 = *(code **)(puVar9 + 0x48);
      if ((pcVar15 != (code *)0x0) && (*(int *)puVar10 != 0)) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_0010e920;
      }
    }
    else {
      iVar13 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0x13,local_70);
      if (((iVar13 != 0) && (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 != (code *)0x0)) &&
         (*(int *)puVar10 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_0010e920:
        (*pcVar15)(pcVar14);
      }
    }
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar15 = *(code **)(puVar9 + 0x48);
      if ((pcVar15 != (code *)0x0) && (*(int *)puVar10 != 0)) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_0010e978;
      }
    }
    else {
      iVar13 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0x14,local_74);
      if (((iVar13 != 0) && (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 != (code *)0x0)) &&
         (*(int *)puVar10 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_0010e978:
        (*pcVar15)(pcVar14);
      }
    }
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar15 = *(code **)(puVar9 + 0x48);
      if ((pcVar15 != (code *)0x0) && (*(int *)puVar10 != 0)) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_0010e9d0;
      }
    }
    else {
      iVar13 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0x15,local_78);
      if (((iVar13 != 0) && (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 != (code *)0x0)) &&
         (*(int *)puVar10 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_0010e9d0:
        (*pcVar15)(pcVar14);
      }
    }
    uVar7 = (uint)local_78[0] << 0x18 | (uint)local_74[0] << 0x10 | (uint)local_70[0] << 8 |
            (uint)local_6c[0];
    uVar2 = uVar7;
    if (uVar16 <= uVar7) {
      uVar2 = uVar16;
    }
    uVar3 = uVar7;
    if (uVar7 <= uVar18) {
      uVar3 = uVar18;
    }
    if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
      (**(code **)(puVar9 + 0x40))(1);
    }
    bVar11 = uVar17 < 9;
    iVar12 = uVar7 + iVar12;
    uVar17 = uVar17 + 1;
    uVar16 = uVar2;
    uVar18 = uVar3;
  } while (bVar11);
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar15 = *(code **)(puVar9 + 0x48);
    if ((pcVar15 == (code *)0x0) || (*(int *)puVar10 == 0)) goto LAB_0010ea70;
    pcVar14 = "no iic write fuc!\n";
  }
  else {
    iVar13 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar1,0);
    if (((iVar13 == 0) || (pcVar15 = *(code **)(puVar9 + 0x48), pcVar15 == (code *)0x0)) ||
       (*(int *)puVar10 == 0)) goto LAB_0010ea70;
    pcVar14 = "iic write error!\n";
  }
  (*pcVar15)(pcVar14);
LAB_0010ea70:
  if (*(long *)(lVar8 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar12 - (uVar2 + uVar3) >> 3;
}


// ==== FUNC NiSdkReadRegBit @ 0010eab8 (fileoff-ish base 00100000)

void NiSdkReadRegBit(void)

{
  uint uVar1;
  long lVar2;
  undefined *puVar3;
  bool bVar4;
  int iVar5;
  char *pcVar6;
  uint in_w3;
  uint in_w4;
  byte *in_x5;
  char cVar7;
  long lVar8;
  code *pcVar9;
  byte bVar10;
  
  puVar3 = PTR_gstNiCtx_00115208;
  lVar2 = tpidr_el0;
  uVar1 = in_w3 & 0xff;
  lVar8 = *(long *)(lVar2 + 0x28);
  if ((in_w4 & 0xff) < uVar1) {
    pcVar9 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar9 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010ebdc;
    pcVar6 = "error start or end bit\n";
  }
  else {
    iVar5 = (in_w4 & 0xff) - uVar1;
    if (iVar5 < -1) {
      bVar10 = 0xff;
    }
    else if (iVar5 == -1) {
      bVar10 = 0;
    }
    else {
      iVar5 = ~(in_w4 & 0xff) + uVar1;
      cVar7 = '\x01';
      do {
        cVar7 = cVar7 * '\x02';
        bVar4 = iVar5 != -1;
        iVar5 = iVar5 + 1;
      } while (bVar4);
      bVar10 = cVar7 - 1;
    }
    if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
      pcVar9 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar9 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010ebdc;
      pcVar6 = "no iic read fuc!\n";
    }
    else {
      iVar5 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))();
      if (iVar5 == 0) {
        *in_x5 = 0U >> (ulong)(in_w3 & 0x1f) & bVar10;
        goto LAB_0010ebdc;
      }
      pcVar9 = *(code **)(puVar3 + 0x48);
      if ((pcVar9 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_0010ebdc;
      pcVar6 = "iic read error!\n";
    }
  }
  (*pcVar9)(pcVar6);
LAB_0010ebdc:
  if (*(long *)(lVar2 + 0x28) != lVar8) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NI_SDK_UnRegister @ 0010ec0c (fileoff-ish base 00100000)

undefined8 NI_SDK_UnRegister(void)

{
  undefined *puVar1;
  undefined *puVar2;
  bool bVar3;
  int iVar4;
  char *pcVar5;
  undefined8 uVar6;
  code *pcVar7;
  ulong uVar8;
  uint uVar9;
  
  puVar2 = PTR_genMsgLevel_00115218;
  puVar1 = PTR_gstNiCtx_00115208;
  if (*(int *)PTR_gstNiCtx_00115208 == 1) {
    if (PTR_gstNiCtx_00115208[0x2c] != '\0') {
      uVar8 = 0;
      do {
        NiSdkDevInit(uVar8 & 0xffffffff);
        uVar9 = 0;
        do {
          if (*(int *)(puVar1 + uVar8 * 4 + 8) == 1) {
            if (*(code **)(puVar1 + 0x30) == (code *)0x0) {
              pcVar7 = *(code **)(puVar1 + 0x48);
              if ((pcVar7 != (code *)0x0) && (*(int *)puVar2 != 0)) {
                pcVar5 = "no iic write fuc!\n";
                goto LAB_0010ed08;
              }
            }
            else {
              iVar4 = (**(code **)(puVar1 + 0x30))
                                (puVar1[uVar8 * 2 + 0x2d],puVar1[uVar8 * 2 + 0x2e],
                                 uVar9 << 0xc | 0xe08,0);
              if (((iVar4 != 0) && (pcVar7 = *(code **)(puVar1 + 0x48), pcVar7 != (code *)0x0)) &&
                 (*(int *)puVar2 != 0)) {
                pcVar5 = "iic write error!\n";
LAB_0010ed08:
                (*pcVar7)(pcVar5);
              }
            }
            if (*(code **)(puVar1 + 0x40) != (code *)0x0) {
              (**(code **)(puVar1 + 0x40))(10);
            }
          }
          bVar3 = uVar9 < 3;
          uVar9 = uVar9 + 1;
        } while (bVar3);
        uVar8 = uVar8 + 1;
      } while (uVar8 < (byte)puVar1[0x2c]);
    }
    memset(PTR_gstNiCtx_00115208,0,0x3d8);
    uVar6 = 0;
  }
  else {
    uVar6 = 1;
  }
  return uVar6;
}


// ==== FUNC NI_SDK_DetectThr @ 0010ed60 (fileoff-ish base 00100000)

undefined4 NI_SDK_DetectThr(ulong param_1,ulong param_2,int *param_3)

{
  uint uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  uint uVar6;
  long lVar7;
  byte bVar8;
  undefined *puVar9;
  undefined *puVar10;
  undefined *puVar11;
  undefined *puVar12;
  undefined *puVar13;
  undefined *puVar14;
  bool bVar15;
  int iVar16;
  int iVar17;
  undefined4 uVar18;
  char *pcVar19;
  undefined1 uVar20;
  code *pcVar21;
  ulong uVar22;
  undefined1 *puVar23;
  ulong uVar24;
  ulong uVar25;
  uint uVar26;
  long lVar27;
  uint uVar28;
  undefined1 *puVar29;
  int local_c8;
  int local_c4;
  int local_98;
  int local_94;
  undefined8 local_90;
  uint local_84 [5];
  byte local_70;
  byte local_6f;
  byte local_6e;
  byte local_6d;
  long local_68;
  
  puVar9 = PTR_gstNiCtx_00115208;
  lVar7 = tpidr_el0;
  local_68 = *(long *)(lVar7 + 0x28);
  local_90 = 0;
  local_94 = 0;
  if (*(int *)PTR_gstNiCtx_00115208 != 1) {
    uVar18 = 0xe0228008;
    goto LAB_0010ee04;
  }
  if ((uint)(byte)PTR_gstNiCtx_00115208[0x2c] <= ((uint)param_1 & 0xff)) {
    uVar18 = 0xe0228001;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8DevId error!\n");
    }
    goto LAB_0010ee04;
  }
  uVar25 = param_2 & 0xffffffff;
  uVar1 = (uint)param_2 & 0xff;
  if (3 < uVar1) {
    uVar18 = 0xe0228003;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("u8ChnId error!\n");
    }
    goto LAB_0010ee04;
  }
  if (param_3 == (int *)0x0) {
    uVar18 = 0xe0228007;
    if ((*(code **)(PTR_gstNiCtx_00115208 + 0x48) != (code *)0x0) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("null ptr!\n");
      uVar18 = 0xe0228007;
    }
    goto LAB_0010ee04;
  }
  if ((uint)param_3[2] < 3) {
    if ((uint)param_3[3] < 0x1e) {
      if ((uint)param_3[4] < 5) {
        if (*(code **)(PTR_gstNiCtx_00115208 + 0x50) != (code *)0x0) {
          (**(code **)(PTR_gstNiCtx_00115208 + 0x50))();
        }
        uVar24 = param_1 & 0xff;
        puVar29 = puVar9 + (param_1 & 0xff) * 2 + 0x2e;
        uVar2 = *puVar29;
        if (*param_3 == 1) {
          iVar17 = param_3[5];
          local_c8 = param_3[6];
          local_98 = param_3[1];
          uVar26 = param_3[3];
          iVar16 = param_3[4];
          local_c4 = param_3[7];
          *(int *)(puVar9 + (param_2 & 0xff) * 4 + uVar24 * 0x10 + 0x34c) = param_3[2];
          if (iVar17 != 1) goto LAB_0010efd0;
          bVar15 = false;
          uVar28 = 0x1d;
        }
        else {
          iVar16 = 0;
          local_98 = 0;
          uVar26 = 0x1d;
          local_c8 = 1;
          local_c4 = 1;
LAB_0010efd0:
          lVar27 = (param_2 & 0xff) * 0xc + uVar24 * 0x30;
          uVar28 = *(uint *)(puVar9 + lVar27 + 0x364);
          bVar15 = *(int *)(puVar9 + lVar27 + 0x35c) == 0;
        }
        param_2 = param_2 & 0xff;
        lVar27 = param_2 * 0xc + uVar24 * 0x30;
        puVar23 = puVar9 + (param_1 & 0xff) * 2 + 0x2d;
        uVar3 = *puVar23;
        if (iVar16 == *(int *)(puVar9 + lVar27 + 0x38c)) {
          local_84[0] = 0x1d;
          if (uVar26 != 0x1d) goto LAB_0010f124;
          if ((bVar15) && (NiSdkCheckAllLock(param_1 & 0xffffffff,uVar25,&local_94), local_94 == 1))
          {
            NiSdkGetSdVideoFmt(param_1 & 0xffffffff,uVar25,local_84);
            if ((local_84[0] == 0x1d) && (uVar28 < 0x17)) {
              local_84[0] = uVar28;
              NiSdkCheckCamSwitch(param_1 & 0xffffffff,uVar25,uVar28,local_84);
            }
            if (local_84[0] == 0x1d) goto LAB_0010f0f8;
            bVar8 = 0;
          }
          else {
LAB_0010f0f8:
            if (local_98 == 1) {
              bVar15 = false;
            }
            else if (local_98 == 0) {
              bVar15 = *(int *)(puVar9 + param_2 * 4 + uVar24 * 0x10 + 0x3bc) == 1;
            }
            else {
              bVar15 = true;
            }
            NiSdkReDetect(param_1 & 0xffffffff,uVar25,bVar15,local_84);
            bVar8 = 1;
          }
        }
        else {
          NiSdkSetLockMode(param_1 & 0xffffffff,uVar25,iVar16);
          *(int *)(puVar9 + lVar27 + 0x38c) = iVar16;
          local_84[0] = 0x1d;
          if (uVar26 == 0x1d) goto LAB_0010f0f8;
LAB_0010f124:
          bVar8 = 0;
          local_84[0] = uVar26;
        }
        uVar26 = local_84[0];
        bVar15 = local_84[0] != 0x1d;
        if ((bVar15 && uVar28 != local_84[0]) || ((bool)(bVar15 & bVar8))) {
          if (*(int *)(puVar9 + uVar24 * 4 + 8) == 1) {
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f1f8;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(*puVar23,*puVar29,uVar1 << 0xc | 0xe08,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f1f8:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
              (**(code **)(puVar9 + 0x40))(10);
            }
          }
          uVar4 = *puVar29;
          uVar5 = *puVar23;
          if (uVar26 - 0x17 < 6) {
            uVar6 = uVar1 << 0xc;
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f304;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x10c,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f304:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f3dc;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x305,0xe1);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f3dc:
                (*pcVar21)(pcVar19);
              }
            }
            NiSdkWriteRegBit(uVar5,uVar4,uVar6 | 0x507,6,6,1);
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f4d4;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x511,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f4d4:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f5b0;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x158,1);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f5b0:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f688;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0xa60,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f688:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f760;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0xa88,0x20);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f760:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f838;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x121,0x5a);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f838:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f910;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x122,0x4b);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f910:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fa08;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x125,0x73);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fa08:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fae0;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x126,0x4c);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fae0:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fbc0;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x524,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fbc0:
                (*pcVar21)(pcVar19);
              }
            }
            NiSdkSetVoBuffer(param_1 & 0xffffffff,uVar25);
          }
          else {
            if (uVar26 < 0x17) {
              uVar20 = (&DAT_00103390)[(int)uVar26];
            }
            else {
              uVar20 = 0xff;
            }
            uVar6 = uVar1 << 0xc;
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f370;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x10d,uVar20);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f370:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f468;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x10c,1);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f468:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f540;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x121,0x5a);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f540:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f61c;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x130,0x10);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f61c:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f6f4;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x1a9,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f6f4:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f7cc;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x1aa,4);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f7cc:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f8a4;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x156,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f8a4:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010f97c;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x157,8);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010f97c:
                (*pcVar21)(pcVar19);
              }
            }
            NiSdkWriteRegBit(uVar5,uVar4,uVar6 | 0x105,5,6,3);
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fa74;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x101,0x42);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fa74:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fb50;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x102,0x40);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fb50:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fbf8;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x116,0x3c);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fbf8:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fc64;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x117,0x23);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fc64:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010fcd0;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x801,1);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010fcd0:
                (*pcVar21)(pcVar19);
              }
            }
            if (uVar26 < 0x17) {
              if ((1 << (ulong)(uVar26 & 0x1f) & 0x206030U) != 0) {
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_0010fd5c;
                  }
                }
                else {
                  iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12d,0x3e);
                  if (((iVar16 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_0010fd5c:
                    (*pcVar21)(pcVar19);
                  }
                }
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) goto LAB_0010fef8;
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12f,0x4c);
                goto joined_r0x0010fd80;
              }
              if (uVar26 != 0x16) goto LAB_0010fdf8;
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_0010fe60;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12d,0x7e);
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_0010fe60:
                  (*pcVar21)(pcVar19);
                }
              }
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_001109b0;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12f,0x7c);
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_001109b0:
                  (*pcVar21)(pcVar19);
                }
              }
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_00110a24;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x1e2,1);
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_00110a24:
                  (*pcVar21)(pcVar19);
                }
              }
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                goto joined_r0x0010ff70;
              }
              iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x130,0x11);
joined_r0x0010ff40:
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0010ff8c:
                (*pcVar21)(pcVar19);
              }
            }
            else {
LAB_0010fdf8:
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_0010fecc;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12d,0x3f);
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_0010fecc:
                  (*pcVar21)(pcVar19);
                }
              }
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
LAB_0010fef8:
                pcVar21 = *(code **)(puVar9 + 0x48);
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_0010ff18;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x12f,0xcc);
joined_r0x0010fd80:
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_0010ff18:
                  (*pcVar21)(pcVar19);
                }
              }
              if (*(code **)(puVar9 + 0x30) != (code *)0x0) {
                iVar16 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x1e2,3);
                goto joined_r0x0010ff40;
              }
              pcVar21 = *(code **)(puVar9 + 0x48);
joined_r0x0010ff70:
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0010ff8c;
              }
            }
            if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
              (**(code **)(puVar9 + 0x40))(1);
            }
          }
          local_84[4] = 0;
          local_84[2] = 0;
          local_84[3] = 0;
          local_84[1] = 0;
          local_6f = PTR_gau8OffsetValue_00115240[(ulong)uVar26 * 2];
          lVar27 = param_2 * 0x14 + uVar24 * 0x50;
          local_6d = (PTR_gau8OffsetValue_00115240 + (ulong)uVar26 * 2)[1];
          local_70 = local_6f >> 7;
          local_6f = local_6f & 0x7f;
          local_6e = local_6d >> 7;
          local_6d = local_6d & 0x7f;
          puVar9[lVar27 + 0x30c] = local_70;
          puVar9[lVar27 + 0x30d] = local_6f;
          puVar9[lVar27 + 0x30e] = local_6e;
          puVar9[lVar27 + 0x30f] = local_6d;
          uVar22 = (ulong)uVar26;
          NiSdkSetImgAttr(param_1 & 0xffffffff,uVar25,local_84 + 1,uVar26);
          uVar4 = *puVar29;
          uVar5 = *puVar23;
          NiSdkWriteRegBit(uVar5,uVar4,0x4141 - uVar1,0,0,0);
          NiSdkWriteRegBit(uVar5,uVar4,0x4141 - uVar1,1,1,1);
          pcVar21 = *(code **)(puVar9 + 0x30);
          if (uVar26 - 0x17 < 6) {
            if (pcVar21 == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              bVar15 = false;
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
LAB_0011014c:
                (*pcVar21)(pcVar19);
                goto LAB_00110150;
              }
            }
            else {
              iVar16 = (*pcVar21)(uVar5,uVar4,uVar1 << 0xc | 0x61b,3);
              if (iVar16 == 0) {
LAB_00110150:
                bVar15 = false;
              }
              else {
                pcVar21 = *(code **)(puVar9 + 0x48);
                bVar15 = false;
                if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar19 = "iic write error!\n";
                  goto LAB_0011014c;
                }
              }
            }
LAB_0011018c:
            puVar12 = PTR_gau16CviSendAddr_00115250;
            puVar11 = PTR_gau8CviSendDict_00115248;
            puVar10 = PTR_genMsgLevel_00115218;
            lVar27 = 0;
            do {
              if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                pcVar21 = *(code **)(puVar9 + 0x48);
                if (pcVar21 != (code *)0x0 && *(int *)puVar10 != 0) {
                  pcVar19 = "no iic write fuc!\n";
                  goto LAB_001101cc;
                }
              }
              else {
                iVar16 = (**(code **)(puVar9 + 0x30))
                                   (uVar5,uVar4,
                                    (uint)*(ushort *)(puVar12 + lVar27 * 2) + uVar1 * 0x1000,
                                    puVar11[lVar27 + uVar22 * 10]);
                if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                   && (*(int *)puVar10 != 0)) {
                  pcVar19 = "iic write error!\n";
LAB_001101cc:
                  (*pcVar21)(pcVar19);
                }
              }
              puVar14 = PTR_gau16CviRecvAddr_00115260;
              puVar13 = PTR_gau8CviRecvDict_00115258;
              lVar27 = lVar27 + 1;
            } while (lVar27 != 10);
            if (bVar15) {
              lVar27 = 0;
              do {
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if (pcVar21 != (code *)0x0 && *(int *)puVar10 != 0) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_0011026c;
                  }
                }
                else {
                  iVar16 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,
                                      (uint)*(ushort *)(puVar14 + lVar27 * 2) + uVar1 * 0x1000,
                                      puVar13[lVar27 + uVar22 * 7]);
                  if (((iVar16 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)puVar10 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_0011026c:
                    (*pcVar21)(pcVar19);
                  }
                }
                lVar27 = lVar27 + 1;
              } while (lVar27 != 7);
            }
            else {
LAB_00110384:
              puVar12 = PTR_gau16AhdTviRecvAddr_00115280;
              puVar11 = PTR_gau8AhdTviRecvDict_00115278;
              puVar10 = PTR_genMsgLevel_00115218;
              if (0x16 < uVar26) goto LAB_001106fc;
              lVar27 = 0;
              do {
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if (pcVar21 != (code *)0x0 && *(int *)puVar10 != 0) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_001103d0;
                  }
                }
                else {
                  iVar16 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,
                                      (uint)*(ushort *)(puVar12 + lVar27 * 2) + uVar1 * 0x1000,
                                      puVar11[lVar27 + uVar22 * 0x1a]);
                  if (((iVar16 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)puVar10 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_001103d0:
                    (*pcVar21)(pcVar19);
                  }
                }
                lVar27 = lVar27 + 1;
              } while (lVar27 != 0x1a);
            }
            puVar11 = PTR_gau16NewCoAudioAddr_00115290;
            puVar10 = PTR_gau8NewCoAudioVal_00115288;
            if (uVar26 < 9) {
              lVar27 = 0;
              uVar4 = *puVar29;
              iVar16 = uVar1 * 0x1000;
              uVar5 = *puVar23;
              do {
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if (pcVar21 != (code *)0x0 && *(int *)PTR_genMsgLevel_00115218 != 0) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_00110488;
                  }
                }
                else {
                  iVar17 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,(uint)*(ushort *)(puVar11 + lVar27 * 2) + iVar16,
                                      puVar10[lVar27 + uVar22 * 9]);
                  if (((iVar17 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_00110488:
                    (*pcVar21)(pcVar19);
                  }
                }
                puVar13 = PTR_gau16OldCoAudioAddr_001152a0;
                puVar12 = PTR_gau8OldCoAudioVal_00115298;
                lVar27 = lVar27 + 1;
              } while (lVar27 != 9);
              if (uVar26 < 6) {
                uVar4 = *puVar29;
                uVar5 = *puVar23;
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_0011059c;
                  }
                }
                else {
                  iVar17 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,
                                      (uint)*(ushort *)PTR_gau16OldCoAudioAddr_001152a0 + iVar16,
                                      PTR_gau8OldCoAudioVal_00115298[uVar22 * 4]);
                  if (((iVar17 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_0011059c:
                    (*pcVar21)(pcVar19);
                  }
                }
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_00110610;
                  }
                }
                else {
                  iVar17 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,(uint)*(ushort *)(puVar13 + 2) + iVar16,
                                      puVar12[uVar22 * 4 + 1]);
                  if (((iVar17 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_00110610:
                    (*pcVar21)(pcVar19);
                  }
                }
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_00110684;
                  }
                }
                else {
                  iVar17 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,(uint)*(ushort *)(puVar13 + 4) + iVar16,
                                      puVar12[uVar22 * 4 + 2]);
                  if (((iVar17 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_00110684:
                    (*pcVar21)(pcVar19);
                  }
                }
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_001106f8;
                  }
                }
                else {
                  iVar16 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,(uint)*(ushort *)(puVar13 + 6) + iVar16,
                                      puVar12[uVar22 * 4 + 3]);
                  if (((iVar16 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_001106f8:
                    (*pcVar21)(pcVar19);
                  }
                }
              }
            }
          }
          else {
            if (pcVar21 == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_0011017c;
              }
            }
            else {
              iVar16 = (*pcVar21)(uVar5,uVar4,uVar1 << 0xc | 0x61b,0);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_0011017c:
                (*pcVar21)(pcVar19);
              }
            }
            puVar12 = PTR_gau16AhdTviSendAddr_00115270;
            puVar11 = PTR_gau8AhdTviSendDict_00115268;
            puVar10 = PTR_genMsgLevel_00115218;
            if (uVar26 < 9) {
              bVar15 = true;
              goto LAB_0011018c;
            }
            if (uVar26 < 0x17) {
              lVar27 = 0;
              do {
                if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
                  pcVar21 = *(code **)(puVar9 + 0x48);
                  if (pcVar21 != (code *)0x0 && *(int *)puVar10 != 0) {
                    pcVar19 = "no iic write fuc!\n";
                    goto LAB_0011031c;
                  }
                }
                else {
                  iVar16 = (**(code **)(puVar9 + 0x30))
                                     (uVar5,uVar4,
                                      (uint)*(ushort *)(puVar12 + lVar27 * 2) + uVar1 * 0x1000,
                                      puVar11[lVar27 + uVar22 * 0x19]);
                  if (((iVar16 != 0) &&
                      (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0)) &&
                     (*(int *)puVar10 != 0)) {
                    pcVar19 = "iic write error!\n";
LAB_0011031c:
                    (*pcVar21)(pcVar19);
                  }
                }
                lVar27 = lVar27 + 1;
              } while (lVar27 != 0x19);
              goto LAB_00110384;
            }
          }
LAB_001106fc:
          if (*(int *)(puVar9 + uVar24 * 4 + 8) == 1) {
            if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
              pcVar21 = *(code **)(puVar9 + 0x48);
              if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "no iic write fuc!\n";
                goto LAB_00110788;
              }
            }
            else {
              iVar16 = (**(code **)(puVar9 + 0x30))(*puVar23,*puVar29,uVar1 << 0xc | 0xe08,1);
              if (((iVar16 != 0) && (pcVar21 = *(code **)(puVar9 + 0x48), pcVar21 != (code *)0x0))
                 && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar19 = "iic write error!\n";
LAB_00110788:
                (*pcVar21)(pcVar19);
              }
            }
            if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
              (**(code **)(puVar9 + 0x40))(10);
            }
          }
          if ((local_c8 == 1) && (uVar26 < 0x17)) {
            NiSdkSetEqAuto(param_1 & 0xffffffff,uVar25,uVar26,1,0);
          }
          if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
            (**(code **)(puVar9 + 0x40))(10);
          }
          if (local_c4 == 1) {
            if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
              (**(code **)(puVar9 + 0x40))(0x32);
            }
            puVar9[param_2 + uVar24 * 4 + 0x3d0] = 0;
            NiSdkAdjustPhaseEq(param_1 & 0xffffffff,uVar25,uVar26);
          }
          local_90 = CONCAT44(uVar26,*(undefined4 *)
                                      (puVar9 + param_2 * 0x48 + uVar24 * 0x24c + 0xa4));
          NiSdkSetFreeRun(param_1 & 0xffffffff,uVar25,&local_90,0);
          bVar15 = true;
          *(undefined4 *)(puVar9 + param_2 * 4 + uVar24 * 0x10 + 0x3bc) = 1;
        }
        if ((uVar26 == 0x1d) && (uVar28 != 0x1d)) {
          local_90 = CONCAT44(*(undefined4 *)(puVar9 + param_2 * 0xc + uVar24 * 0x30 + 0x360),
                              *(undefined4 *)(puVar9 + param_2 * 0x48 + uVar24 * 0x24c + 0xa4));
          NiSdkSetFreeRun(param_1 & 0xffffffff,uVar25,&local_90,1);
          NiSdkDoLockClear(param_1 & 0xffffffff,uVar25);
          NiSdkSetVoBuffer(param_1 & 0xffffffff,uVar25);
          bVar15 = false;
        }
        lVar27 = param_2 * 0xc + uVar24 * 0x30;
        *(uint *)(puVar9 + lVar27 + 0x35c) = (uint)!bVar15;
        *(uint *)(puVar9 + lVar27 + 0x364) = uVar26;
        if ((bVar15) &&
           (*(uint *)(puVar9 + param_2 * 0xc + uVar24 * 0x30 + 0x360) = uVar26, uVar26 < 0x17)) {
          uVar18 = NiSdkGetBurstPower(param_1 & 0xffffffff,uVar25);
          lVar27 = param_2 * 0xc + uVar24 * 0x30;
          *(undefined4 *)(puVar9 + lVar27 + 0x390) = uVar18;
          NiSdkReadRegBit(uVar3,uVar2,uVar1 << 0xc,0,0,puVar9 + lVar27 + 0x394);
          NiSdkReadByte(uVar3,uVar2,uVar1 << 0xc | 0xb59,puVar9 + lVar27 + 0x395);
          NiSdkReadByte(uVar3,uVar2,uVar1 << 0xc | 0xb5a,puVar9 + lVar27 + 0x396);
        }
        if (*(code **)(puVar9 + 0x58) != (code *)0x0) {
          (**(code **)(puVar9 + 0x58))();
        }
        uVar18 = 0;
        goto LAB_0010ee04;
      }
      pcVar21 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar19 = "pstDetectOpt->enVideoProtocol param error\n";
        goto LAB_0010ef2c;
      }
    }
    else {
      pcVar21 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar19 = "pstDetectOpt->enVideoFormat param error\n";
        goto LAB_0010ef2c;
      }
    }
  }
  else {
    pcVar21 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar21 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar19 = "pstDetectOpt->enCableType param error\n";
LAB_0010ef2c:
      (*pcVar21)(pcVar19);
    }
  }
  uVar18 = 0xe0228004;
LAB_0010ee04:
  if (*(long *)(lVar7 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar18;
}


// ==== FUNC NiSdkSetLockMode @ 00110a5c (fileoff-ish base 00100000)

void NiSdkSetLockMode(byte param_1,int param_2,uint param_3)

{
  uint uVar1;
  
  if ((param_3 & 0xfffffffb) == 0) {
    uVar1 = 0;
  }
  else {
    if (2 < param_3 - 1) {
      return;
    }
    uVar1 = (param_3 - 1) * 2 | 1;
  }
  NiSdkWriteRegBit(PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2d],
                   PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2e],param_2 << 0xc | 0xb44,0,2,uVar1
                  );
  return;
}


// ==== FUNC NiSdkCheckAllLock @ 00110ab4 (fileoff-ish base 00100000)

void NiSdkCheckAllLock(ulong param_1,int param_2,uint *param_3)

{
  undefined1 uVar1;
  undefined1 uVar2;
  long lVar3;
  undefined *puVar4;
  int iVar5;
  char *pcVar6;
  uint uVar7;
  code *pcVar8;
  byte bVar9;
  byte bVar10;
  byte local_64 [4];
  byte local_60 [4];
  byte local_5c [4];
  long local_58;
  
  puVar4 = PTR_gstNiCtx_00115208;
  lVar3 = tpidr_el0;
  param_2 = param_2 << 0xc;
  local_58 = *(long *)(lVar3 + 0x28);
  local_64[0] = 0;
  uVar1 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2d];
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    bVar9 = 0;
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar6 = "no iic read fuc!\n";
LAB_00110b6c:
      (*pcVar8)(pcVar6);
      bVar9 = 0;
    }
  }
  else {
    iVar5 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))(uVar2,uVar1,param_2,local_64);
    if (iVar5 == 0) {
      bVar9 = local_64[0] >> 2 & 1;
    }
    else {
      pcVar8 = *(code **)(puVar4 + 0x48);
      bVar9 = 0;
      if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "iic read error!\n";
        goto LAB_00110b6c;
      }
    }
  }
  local_60[0] = 0;
  if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar4 + 0x48);
    bVar10 = 0;
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar6 = "no iic read fuc!\n";
LAB_00110bf0:
      (*pcVar8)(pcVar6);
      bVar10 = 0;
    }
  }
  else {
    iVar5 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2,local_60);
    if (iVar5 == 0) {
      bVar10 = local_60[0] >> 3 & 1;
    }
    else {
      pcVar8 = *(code **)(puVar4 + 0x48);
      bVar10 = 0;
      if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "iic read error!\n";
        goto LAB_00110bf0;
      }
    }
  }
  local_5c[0] = 0;
  if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar4 + 0x48);
    uVar7 = 0;
    if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00110c84;
    pcVar6 = "no iic read fuc!\n";
  }
  else {
    iVar5 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2,local_5c);
    if (iVar5 == 0) {
      uVar7 = local_5c[0] >> 1 & 1;
      goto LAB_00110c84;
    }
    pcVar8 = *(code **)(puVar4 + 0x48);
    uVar7 = 0;
    if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00110c84;
    pcVar6 = "iic read error!\n";
  }
  (*pcVar8)(pcVar6);
  uVar7 = 0;
LAB_00110c84:
  *param_3 = (bVar9 != 0 && bVar10 != 0) & uVar7;
  if (*(long *)(lVar3 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkGetSdVideoFmt @ 00110cd4 (fileoff-ish base 00100000)

void NiSdkGetSdVideoFmt(byte param_1,int param_2,int *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  char *pcVar4;
  code *pcVar5;
  byte local_3c [4];
  long local_38;
  
  puVar2 = PTR_gstNiCtx_00115208;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_3c[0] = 0;
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
    pcVar5 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar5 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar4 = "no iic read fuc!\n";
LAB_00110d78:
      (*pcVar5)(pcVar4);
    }
  }
  else {
    iVar3 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))
                      (PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2d],
                       PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2e],param_2 << 0xc | 2,local_3c)
    ;
    if (iVar3 == 0) {
      if ((local_3c[0] & 0xf) < 6) {
        iVar3 = (local_3c[0] & 0xf) + 0x17;
      }
      else {
        iVar3 = 0x1d;
      }
      goto LAB_00110d80;
    }
    pcVar5 = *(code **)(puVar2 + 0x48);
    if ((pcVar5 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar4 = "iic read error!\n";
      goto LAB_00110d78;
    }
  }
  iVar3 = 0x17;
LAB_00110d80:
  *param_3 = iVar3;
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkCheckCamSwitch @ 00110dd0 (fileoff-ish base 00100000)

void NiSdkCheckCamSwitch(ulong param_1,ulong param_2,uint param_3,uint *param_4)

{
  undefined1 uVar1;
  undefined1 uVar2;
  char cVar3;
  byte bVar4;
  uint uVar5;
  uint uVar6;
  long lVar7;
  long lVar8;
  undefined *puVar9;
  int iVar10;
  int iVar11;
  int iVar12;
  char *pcVar13;
  code *pcVar14;
  byte bVar15;
  char local_70 [4];
  byte local_6c [4];
  long local_68;
  
  puVar9 = PTR_gstNiCtx_00115208;
  lVar7 = tpidr_el0;
  local_68 = *(long *)(lVar7 + 0x28);
  local_70[0] = '\0';
  uVar1 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2d];
  if ((param_3 < 0xf) && ((0xe < param_3 || ((1 << (ulong)(param_3 & 0x1f) & 0x7e3fU) == 0)))) {
LAB_00110fa4:
    *param_4 = param_3;
  }
  else {
    lVar8 = (param_2 & 0xff) * 0xc + (param_1 & 0xff) * 0x30;
    iVar12 = *(int *)(PTR_gstNiCtx_00115208 + lVar8 + 0x390);
    cVar3 = PTR_gstNiCtx_00115208[lVar8 + 0x395];
    bVar4 = PTR_gstNiCtx_00115208[lVar8 + 0x394];
    iVar10 = NiSdkGetBurstPower(param_1,param_2 & 0xffffffff);
    uVar5 = (int)param_2 << 0xc;
    local_6c[0] = 0;
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar14 = *(code **)(puVar9 + 0x48);
      if ((pcVar14 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar13 = "no iic read fuc!\n";
LAB_00110eec:
        (*pcVar14)(pcVar13);
      }
LAB_00110ef4:
      bVar15 = 0;
      pcVar14 = *(code **)(puVar9 + 0x38);
      if (pcVar14 != (code *)0x0) goto LAB_00110efc;
LAB_00110f4c:
      pcVar14 = *(code **)(puVar9 + 0x48);
      if ((pcVar14 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar13 = "no iic read fuc!\n";
        goto LAB_00110f6c;
      }
    }
    else {
      iVar11 = (**(code **)(puVar9 + 0x38))(uVar2,uVar1,uVar5,local_6c);
      if (iVar11 != 0) {
        pcVar14 = *(code **)(puVar9 + 0x48);
        if ((pcVar14 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar13 = "iic read error!\n";
          goto LAB_00110eec;
        }
        goto LAB_00110ef4;
      }
      bVar15 = local_6c[0] & 1;
      pcVar14 = *(code **)(puVar9 + 0x38);
      if (pcVar14 == (code *)0x0) goto LAB_00110f4c;
LAB_00110efc:
      iVar11 = (*pcVar14)(uVar2,uVar1,uVar5 | 0xb59,local_70);
      if (((iVar11 != 0) && (pcVar14 = *(code **)(puVar9 + 0x48), pcVar14 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar13 = "iic read error!\n";
LAB_00110f6c:
        (*pcVar14)(pcVar13);
      }
    }
    if (bVar4 == bVar15) {
LAB_00110f98:
      if (cVar3 == local_70[0]) goto LAB_00110fa4;
    }
    else {
      uVar6 = 0;
      if (iVar10 + 1U != 0) {
        uVar6 = (uint)(iVar12 * 10) / (iVar10 + 1U);
      }
      if (uVar6 - 5 < 0x10) goto LAB_00110f98;
    }
    *param_4 = 0x1d;
    if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
      if ((*(code **)(puVar9 + 0x48) != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(puVar9 + 0x48))("no iic write fuc!\n");
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x30))(uVar2,uVar1,uVar5 | 0x10c,0);
      if (((iVar12 != 0) && (*(code **)(puVar9 + 0x48) != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(puVar9 + 0x48))("iic write error!\n");
      }
    }
  }
  if (*(long *)(lVar7 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkReDetect @ 0011105c (fileoff-ish base 00100000)

/* WARNING: Removing unreachable block (ram,0x00112764) */
/* WARNING: Removing unreachable block (ram,0x00111664) */
/* WARNING: Removing unreachable block (ram,0x001127b0) */

void NiSdkReDetect(ulong param_1,uint param_2,int param_3,uint *param_4)

{
  uint uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  uint uVar6;
  uint uVar7;
  long lVar8;
  undefined *puVar9;
  bool bVar10;
  bool bVar11;
  int iVar12;
  int iVar13;
  char *pcVar14;
  uint uVar15;
  undefined1 *puVar16;
  code *pcVar17;
  undefined1 *puVar18;
  uint uVar19;
  undefined1 *puVar20;
  int iVar21;
  uint uVar22;
  long lVar23;
  uint uVar24;
  uint uVar25;
  uint uVar26;
  uint uVar27;
  uint uVar28;
  uint uVar29;
  uint uVar30;
  byte bVar31;
  uint uVar32;
  byte bVar33;
  uint uVar34;
  uint uVar35;
  long lVar36;
  uint local_c4;
  undefined1 local_c0 [4];
  uint local_bc;
  undefined8 local_b8;
  undefined8 local_b0;
  undefined8 local_a8;
  undefined8 local_a0;
  undefined2 local_98;
  undefined8 local_90;
  undefined2 local_88;
  undefined8 local_80;
  undefined2 local_78;
  long local_70;
  
  puVar9 = PTR_gstNiCtx_00115208;
  lVar8 = tpidr_el0;
  local_70 = *(long *)(lVar8 + 0x28);
  puVar20 = PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 2 + 0x2e;
  uVar2 = *puVar20;
  local_b8 = 0;
  local_bc = 0;
  local_c0[0] = 0;
  puVar16 = PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 2 + 0x2d;
  uVar3 = *puVar16;
  if (param_3 == 0) {
    NiSdkWriteRegBit(uVar3,uVar2,param_2 << 0xc | 0x10c,0,0,0);
  }
  else {
    NiSdkDoLockClear(param_1,param_2);
    if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
      (**(code **)(puVar9 + 0x40))(0xff);
      if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
        (**(code **)(puVar9 + 0x40))(0xff);
        if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
          (**(code **)(puVar9 + 0x40))(0xff);
        }
      }
    }
  }
  uVar35 = param_2 << 0xc | 0x800;
  uVar4 = *puVar20;
  uVar5 = *puVar16;
  uVar6 = param_2 << 0xc;
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_001111ac;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar35,0x1f);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_001111ac:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111220;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x805,7);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111220:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
    (**(code **)(puVar9 + 0x40))(1);
  }
  bVar33 = 0;
  bVar31 = 0;
  uVar32 = 0;
  do {
    local_80 = local_80 & 0xffffffffffffff00;
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      if (*(code **)(puVar9 + 0x48) != (code *)0x0 && *(int *)PTR_genMsgLevel_00115218 != 0) {
        (**(code **)(puVar9 + 0x48))("no iic read fuc!\n");
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0xb25,&local_80);
      if (iVar12 == 0) {
        bVar33 = (byte)local_80 & 1;
      }
      else if ((*(code **)(puVar9 + 0x48) != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)
              ) {
        (**(code **)(puVar9 + 0x48))("iic read error!\n");
      }
    }
    local_80 = local_80 & 0xffffffffffffff00;
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      if ((*(code **)(puVar9 + 0x48) != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        (**(code **)(puVar9 + 0x48))("no iic read fuc!\n");
      }
LAB_00111348:
      pcVar17 = *(code **)(puVar9 + 0x40);
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x38))(uVar5,uVar4,uVar6 | 0xb25,&local_80);
      if (iVar12 == 0) {
        bVar31 = (byte)local_80 >> 1 & 1;
        pcVar17 = *(code **)(puVar9 + 0x40);
      }
      else {
        if ((*(code **)(puVar9 + 0x48) == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0))
        goto LAB_00111348;
        (**(code **)(puVar9 + 0x48))("iic read error!\n");
        pcVar17 = *(code **)(puVar9 + 0x40);
      }
    }
    if (pcVar17 != (code *)0x0) {
      (*pcVar17)(1);
    }
    if (bVar33 == 1) {
      if (bVar31 == 0) {
        NiSdkWriteRegBit(uVar5,uVar4,uVar35,0,0,0);
        NiSdkWriteRegBit(uVar5,uVar4,uVar35,1,1,1);
        if (*(code **)(puVar9 + 0x30) != (code *)0x0) {
          iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x805,0xe);
          if (iVar12 != 0) goto LAB_00111454;
          break;
        }
LAB_00111478:
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) break;
        pcVar14 = "no iic write fuc!\n";
      }
      else {
        if (bVar31 != 1) break;
        NiSdkWriteRegBit(uVar5,uVar4,uVar35,0,0,1);
        NiSdkWriteRegBit(uVar5,uVar4,uVar35,1,1,0);
        if (*(code **)(puVar9 + 0x30) == (code *)0x0) goto LAB_00111478;
        iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x805,5);
        if (iVar12 == 0) break;
LAB_00111454:
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) break;
        pcVar14 = "iic write error!\n";
      }
      (*pcVar17)(pcVar14);
      break;
    }
    bVar11 = uVar32 < 9;
    uVar32 = uVar32 + 1;
  } while (bVar11);
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111508;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,uVar6 | 0x801,3);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111508:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111570;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,0xb50,8);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111570:
      (*pcVar17)(pcVar14);
    }
  }
  bVar11 = false;
  bVar33 = 0;
  uVar35 = 0x1d;
  uVar32 = 1;
  do {
    NiSdkGetLockStatus(param_1 & 0xffffffff,param_2,&local_b8);
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar17 = *(code **)(puVar9 + 0x48);
      if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_00111620;
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x38))(uVar3,uVar2,0,local_c0);
      if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_00111620:
        (*pcVar17)(pcVar14);
      }
    }
    puVar18 = (undefined1 *)((ulong)&local_b8 | 4);
    if ((local_b8 & 1) == 0) {
      if ((~local_b8._2_1_ & 0xe) == 0) {
        if (5 < local_b8._6_1_) {
          local_bc = 0x1d;
          puVar18 = (undefined1 *)((ulong)&local_b8 | 5);
          goto LAB_00111674;
        }
        local_c4 = local_b8._6_1_ + 0x17;
        local_bc = local_c4;
        break;
      }
      local_c4 = 0x1d;
      pcVar17 = *(code **)(puVar9 + 0x58);
      local_bc = local_c4;
    }
    else {
LAB_00111674:
      NiSdkHdRegToFmt(*puVar18,&local_bc);
      local_c4 = local_bc;
      if (local_bc == 0x1d) {
        pcVar17 = *(code **)(puVar9 + 0x58);
      }
      else if (local_bc == (uVar35 & 0xff)) {
        bVar33 = bVar33 + 1;
        if (1 < bVar33) break;
        pcVar17 = *(code **)(puVar9 + 0x58);
      }
      else {
        if (local_bc - 0xb < 3) {
          if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
            pcVar17 = *(code **)(puVar9 + 0x48);
            bVar11 = true;
            if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
              pcVar14 = "no iic write fuc!\n";
LAB_0011177c:
              (*pcVar17)(pcVar14);
              bVar11 = true;
            }
          }
          else {
            bVar11 = true;
            iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,0x4201,1);
            if (iVar12 != 0) {
              pcVar17 = *(code **)(puVar9 + 0x48);
              bVar11 = true;
              if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                pcVar14 = "iic write error!\n";
                goto LAB_0011177c;
              }
            }
          }
        }
        bVar33 = 0;
        pcVar17 = *(code **)(puVar9 + 0x58);
        uVar35 = local_c4;
      }
    }
    if (pcVar17 != (code *)0x0) {
      (*pcVar17)();
    }
    if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
      (**(code **)(puVar9 + 0x40))(10);
    }
    if (*(code **)(puVar9 + 0x50) != (code *)0x0) {
      (**(code **)(puVar9 + 0x50))();
    }
    bVar10 = uVar32 < 0x14;
    uVar32 = uVar32 + 1;
  } while (bVar10);
  if (bVar11) {
    if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
      pcVar17 = *(code **)(puVar9 + 0x48);
      if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "no iic write fuc!\n";
        goto LAB_00111810;
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,0x4201,0xb);
      if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "iic write error!\n";
LAB_00111810:
        (*pcVar17)(pcVar14);
      }
    }
  }
  local_b0 = 0;
  local_a8 = 0;
  NiSdkGetLockStatus(param_1 & 0xffffffff,param_2,&local_b0);
  uVar35 = local_c4;
  if (local_c4 - 9 < 2) {
    uVar32 = (param_2 & 0xff) << 0xc;
    local_80 = local_80 & 0xffffffffffffff00;
    uVar2 = *puVar20;
    uVar3 = *puVar16;
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar17 = *(code **)(puVar9 + 0x48);
      if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "no iic read fuc!\n";
        goto LAB_001118bc;
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x38))(uVar3,uVar2,uVar32,&local_80);
      if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "iic read error!\n";
LAB_001118bc:
        (*pcVar17)(pcVar14);
      }
    }
    if ((local_b0 & 0x10000) == 0) goto LAB_001118cc;
    pcVar17 = *(code **)(puVar9 + 0x30);
    if (local_c4 == 9) {
      if (pcVar17 == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_00111f38;
        }
      }
      else {
        iVar12 = (*pcVar17)(uVar3,uVar2,0x10c,1);
        if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_00111f38:
          (*pcVar17)(pcVar14);
        }
      }
      if (*(code **)(puVar9 + 0x30) != (code *)0x0) {
        iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,0x10d,0x80);
        goto joined_r0x00111fa0;
      }
LAB_00111fc8:
      pcVar17 = *(code **)(puVar9 + 0x48);
      if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "no iic write fuc!\n";
        goto LAB_00111fe8;
      }
    }
    else {
      if (pcVar17 == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_00111f80;
        }
      }
      else {
        iVar12 = (*pcVar17)(uVar3,uVar2,0x10c,1);
        if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_00111f80:
          (*pcVar17)(pcVar14);
        }
      }
      if (*(code **)(puVar9 + 0x30) == (code *)0x0) goto LAB_00111fc8;
      iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,0x10d,0x81);
joined_r0x00111fa0:
      if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "iic write error!\n";
LAB_00111fe8:
        (*pcVar17)(pcVar14);
      }
    }
    lVar23 = 0;
    do {
      iVar21 = (int)lVar23;
      iVar12 = iVar21 * 4;
      uVar4 = *puVar20;
      uVar5 = *puVar16;
      uVar34 = iVar12 + 0x169U | uVar32;
      NiSdkWriteRegBit(uVar5,uVar4,uVar34,0,0,1);
      NiSdkWriteRegBit(uVar5,uVar4,uVar34,1,3,lVar23 + 0x2e7U >> 0x10 & 0xffffffff);
      if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_001120e0;
        }
      }
      else {
        iVar13 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,iVar12 + 0x16aU | uVar32,iVar21 + -0x19);
        if (((iVar13 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_001120e0:
          (*pcVar17)(pcVar14);
        }
      }
      if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_00112150;
        }
      }
      else {
        iVar13 = (**(code **)(puVar9 + 0x30))
                           (uVar5,uVar4,iVar21 + 0x1d1U | uVar32,(uint)(lVar23 + 0x2e7U) >> 8 & 0xf)
        ;
        if (((iVar13 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_00112150:
          (*pcVar17)(pcVar14);
        }
      }
      if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_001121bc;
        }
      }
      else {
        iVar13 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,iVar12 + 0x16bU | uVar32,200);
        if (((iVar13 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_001121bc:
          (*pcVar17)(pcVar14);
        }
      }
      if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic write fuc!\n";
          goto LAB_00112228;
        }
      }
      else {
        iVar12 = (**(code **)(puVar9 + 0x30))(uVar5,uVar4,iVar12 + 0x16cU | uVar32,0);
        if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
           (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic write error!\n";
LAB_00112228:
          (*pcVar17)(pcVar14);
        }
      }
      lVar36 = 0;
      local_78 = 0;
      local_80 = 0;
      local_88 = 0;
      uVar4 = *puVar20;
      iVar21 = iVar21 * 3;
      uVar5 = *puVar16;
      local_90 = 0;
      local_98 = 0;
      local_a0 = 0;
      do {
        do {
          do {
            do {
              if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
                pcVar17 = *(code **)(puVar9 + 0x48);
                if (pcVar17 != (code *)0x0 && *(int *)PTR_genMsgLevel_00115218 != 0) {
                  pcVar14 = "no iic read fuc!\n";
                  goto LAB_001122dc;
                }
              }
              else {
                iVar12 = (**(code **)(puVar9 + 0x38))
                                   (uVar5,uVar4,iVar21 + 0x18U | uVar32,(long)&local_80 + lVar36);
                if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar14 = "iic read error!\n";
LAB_001122dc:
                  (*pcVar17)(pcVar14);
                }
              }
              if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
                pcVar17 = *(code **)(puVar9 + 0x48);
                if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar14 = "no iic read fuc!\n";
                  goto LAB_00112344;
                }
              }
              else {
                iVar12 = (**(code **)(puVar9 + 0x38))
                                   (uVar5,uVar4,iVar21 + 0x19U | uVar32,(long)&local_90 + lVar36);
                if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar14 = "iic read error!\n";
LAB_00112344:
                  (*pcVar17)(pcVar14);
                }
              }
              if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
                pcVar17 = *(code **)(puVar9 + 0x48);
                if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar14 = "no iic read fuc!\n";
                  goto LAB_001123ac;
                }
              }
              else {
                iVar12 = (**(code **)(puVar9 + 0x38))
                                   (uVar5,uVar4,iVar21 + 0x1aU | uVar32,(long)&local_a0 + lVar36);
                if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0))
                   && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
                  pcVar14 = "iic read error!\n";
LAB_001123ac:
                  (*pcVar17)(pcVar14);
                }
              }
              lVar36 = lVar36 + 1;
            } while (lVar36 != 10);
            lVar36 = 0;
            uVar19 = (uint)local_80._1_1_;
            uVar15 = (uint)(byte)local_80;
            uVar34 = uVar19;
            if (local_80._1_1_ <= (byte)local_80) {
              uVar34 = uVar15;
            }
            uVar1 = uVar19;
            if ((byte)local_80 <= local_80._1_1_) {
              uVar1 = uVar15;
            }
            uVar7 = (uint)local_80._2_1_;
            if (local_80._2_1_ <= uVar34) {
              uVar7 = uVar34;
            }
            uVar34 = (uint)local_80._3_1_;
            if (local_80._3_1_ <= uVar7) {
              uVar34 = uVar7;
            }
            uVar7 = (uint)local_80._4_1_;
            if (local_80._4_1_ <= uVar34) {
              uVar7 = uVar34;
            }
            uVar34 = (uint)local_80._5_1_;
            if (local_80._5_1_ <= uVar7) {
              uVar34 = uVar7;
            }
            uVar7 = (uint)local_80._6_1_;
            if (local_80._6_1_ <= uVar34) {
              uVar7 = uVar34;
            }
            uVar34 = (uint)local_80._7_1_;
            if (local_80._7_1_ <= uVar7) {
              uVar34 = uVar7;
            }
            uVar7 = (uint)(byte)local_78;
            if ((byte)local_78 <= uVar34) {
              uVar7 = uVar34;
            }
            uVar34 = (uint)local_78._1_1_;
            if (local_78._1_1_ <= uVar7) {
              uVar34 = uVar7;
            }
            uVar22 = (uint)local_80._2_1_;
            uVar7 = uVar22;
            if (uVar1 <= uVar22) {
              uVar7 = uVar1;
            }
            uVar24 = (uint)local_80._3_1_;
            uVar1 = uVar24;
            if (uVar7 <= uVar24) {
              uVar1 = uVar7;
            }
            uVar25 = (uint)local_80._4_1_;
            uVar7 = uVar25;
            if (uVar1 <= uVar25) {
              uVar7 = uVar1;
            }
            uVar26 = (uint)local_80._5_1_;
            uVar1 = uVar26;
            if (uVar7 <= uVar26) {
              uVar1 = uVar7;
            }
            uVar27 = (uint)local_80._6_1_;
            uVar7 = uVar27;
            if (uVar1 <= uVar27) {
              uVar7 = uVar1;
            }
            uVar28 = (uint)local_80._7_1_;
            uVar1 = uVar28;
            if (uVar7 <= uVar28) {
              uVar1 = uVar7;
            }
            uVar29 = (uint)(byte)local_78;
            uVar7 = uVar29;
            if (uVar1 <= uVar29) {
              uVar7 = uVar1;
            }
            uVar30 = (uint)local_78._1_1_;
            uVar1 = uVar30;
            if (uVar7 <= uVar30) {
              uVar1 = uVar7;
            }
            uVar7 = 0;
            if (uVar1 + 1 != 0) {
              uVar7 = (uVar34 * 10) / (uVar1 + 1);
            }
          } while (0x18 < uVar7);
          uVar34 = (uint)local_90._1_1_;
          if (local_90._1_1_ <= (byte)local_90) {
            uVar34 = (uint)(byte)local_90;
          }
          uVar1 = (uint)local_90._1_1_;
          if ((byte)local_90 <= local_90._1_1_) {
            uVar1 = (uint)(byte)local_90;
          }
          uVar7 = (uint)local_90._2_1_;
          if (local_90._2_1_ <= uVar34) {
            uVar7 = uVar34;
          }
          uVar34 = (uint)local_90._3_1_;
          if (local_90._3_1_ <= uVar7) {
            uVar34 = uVar7;
          }
          uVar7 = (uint)local_90._4_1_;
          if (local_90._4_1_ <= uVar34) {
            uVar7 = uVar34;
          }
          uVar34 = (uint)local_90._5_1_;
          if (local_90._5_1_ <= uVar7) {
            uVar34 = uVar7;
          }
          uVar7 = (uint)local_90._6_1_;
          if (local_90._6_1_ <= uVar34) {
            uVar7 = uVar34;
          }
          uVar34 = (uint)local_90._7_1_;
          if (local_90._7_1_ <= uVar7) {
            uVar34 = uVar7;
          }
          uVar7 = (uint)(byte)local_88;
          if ((byte)local_88 <= uVar34) {
            uVar7 = uVar34;
          }
          uVar34 = (uint)local_88._1_1_;
          if (local_88._1_1_ <= uVar7) {
            uVar34 = uVar7;
          }
          uVar7 = (uint)local_90._2_1_;
          if (uVar1 <= local_90._2_1_) {
            uVar7 = uVar1;
          }
          uVar1 = (uint)local_90._3_1_;
          if (uVar7 <= local_90._3_1_) {
            uVar1 = uVar7;
          }
          uVar7 = (uint)local_90._4_1_;
          if (uVar1 <= local_90._4_1_) {
            uVar7 = uVar1;
          }
          uVar1 = (uint)local_90._5_1_;
          if (uVar7 <= local_90._5_1_) {
            uVar1 = uVar7;
          }
          uVar7 = (uint)local_90._6_1_;
          if (uVar1 <= local_90._6_1_) {
            uVar7 = uVar1;
          }
          uVar1 = (uint)local_90._7_1_;
          if (uVar7 <= local_90._7_1_) {
            uVar1 = uVar7;
          }
          uVar7 = (uint)(byte)local_88;
          if (uVar1 <= (byte)local_88) {
            uVar7 = uVar1;
          }
          lVar36 = 0;
          uVar1 = (uint)local_88._1_1_;
          if (uVar7 <= local_88._1_1_) {
            uVar1 = uVar7;
          }
          uVar7 = 0;
          if (uVar1 + 1 != 0) {
            uVar7 = (uVar34 * 10) / (uVar1 + 1);
          }
        } while (0x18 < uVar7);
        uVar34 = (uint)local_a0._1_1_;
        if (local_a0._1_1_ <= (byte)local_a0) {
          uVar34 = (uint)(byte)local_a0;
        }
        uVar1 = (uint)local_a0._1_1_;
        if ((byte)local_a0 <= local_a0._1_1_) {
          uVar1 = (uint)(byte)local_a0;
        }
        uVar7 = (uint)local_a0._2_1_;
        if (local_a0._2_1_ <= uVar34) {
          uVar7 = uVar34;
        }
        uVar34 = (uint)local_a0._3_1_;
        if (local_a0._3_1_ <= uVar7) {
          uVar34 = uVar7;
        }
        uVar7 = (uint)local_a0._4_1_;
        if (local_a0._4_1_ <= uVar34) {
          uVar7 = uVar34;
        }
        uVar34 = (uint)local_a0._5_1_;
        if (local_a0._5_1_ <= uVar7) {
          uVar34 = uVar7;
        }
        uVar7 = (uint)local_a0._6_1_;
        if (local_a0._6_1_ <= uVar34) {
          uVar7 = uVar34;
        }
        uVar34 = (uint)local_a0._7_1_;
        if (local_a0._7_1_ <= uVar7) {
          uVar34 = uVar7;
        }
        uVar7 = (uint)(byte)local_98;
        if ((byte)local_98 <= uVar34) {
          uVar7 = uVar34;
        }
        uVar34 = (uint)local_98._1_1_;
        if (local_98._1_1_ <= uVar7) {
          uVar34 = uVar7;
        }
        uVar7 = (uint)local_a0._2_1_;
        if (uVar1 <= local_a0._2_1_) {
          uVar7 = uVar1;
        }
        uVar1 = (uint)local_a0._3_1_;
        if (uVar7 <= local_a0._3_1_) {
          uVar1 = uVar7;
        }
        uVar7 = (uint)local_a0._4_1_;
        if (uVar1 <= local_a0._4_1_) {
          uVar7 = uVar1;
        }
        uVar1 = (uint)local_a0._5_1_;
        if (uVar7 <= local_a0._5_1_) {
          uVar1 = uVar7;
        }
        uVar7 = (uint)local_a0._6_1_;
        if (uVar1 <= local_a0._6_1_) {
          uVar7 = uVar1;
        }
        uVar1 = (uint)local_a0._7_1_;
        if (uVar7 <= local_a0._7_1_) {
          uVar1 = uVar7;
        }
        uVar7 = (uint)(byte)local_98;
        if (uVar1 <= (byte)local_98) {
          uVar7 = uVar1;
        }
        lVar36 = 0;
        uVar1 = (uint)local_98._1_1_;
        if (uVar7 <= local_98._1_1_) {
          uVar1 = uVar7;
        }
        uVar7 = 0;
        if (uVar1 + 1 != 0) {
          uVar7 = (uVar34 * 10) / (uVar1 + 1);
        }
      } while (0x18 < uVar7);
      *(char *)((long)&local_a8 + lVar23) =
           (char)((uVar19 + uVar15 + uVar22 + uVar24 + uVar25 + uVar26 + uVar27 + uVar28 + uVar29 +
                   uVar30 & 0xffff) / 10);
      lVar23 = lVar23 + 1;
    } while (lVar23 != 3);
    if ((((byte)local_a8 < 0x32) && (local_a8._2_1_ < 0x32)) && (100 < local_a8._1_1_)) {
      if ((local_b0._2_1_ >> 1 & 1) == 0) {
        pcVar17 = *(code **)(puVar9 + 0x30);
        if (pcVar17 != (code *)0x0) goto LAB_00112714;
LAB_001126d4:
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001118cc;
        pcVar14 = "no iic write fuc!\n";
        goto LAB_00112754;
      }
      if ((local_c4 == 0xf) || (local_c4 == 9)) {
        uVar35 = 0x13;
        local_bc = 0x13;
        goto LAB_001118cc;
      }
      uVar35 = 0x14;
      local_bc = 0x14;
    }
    else {
      pcVar17 = *(code **)(puVar9 + 0x30);
      if (pcVar17 == (code *)0x0) goto LAB_001126d4;
LAB_00112714:
      iVar12 = (*pcVar17)(uVar3,uVar2,uVar32 | 0x10c,0);
      if (((iVar12 == 0) || (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 == (code *)0x0)) ||
         (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001118cc;
      pcVar14 = "iic write error!\n";
LAB_00112754:
      (*pcVar17)(pcVar14);
    }
  }
  else {
LAB_001118cc:
  }
  if ((((local_b0 & 1) != 0) || (5 < local_c4 - 9)) || ((local_b0 & 0xc0000) == 0))
  goto LAB_00111ed8;
  local_80 = 0;
  uVar2 = *puVar20;
  uVar3 = *puVar16;
  local_90 = CONCAT44(local_90._4_4_,local_c4);
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111a18;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb4e,0x3f);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111a18:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111a8c;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb50,0x3f);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111a8c:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111b00;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb51,0x52);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111b00:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
    (**(code **)(puVar9 + 0x40))(0x28);
  }
  uVar35 = 0;
  uVar32 = uVar6 | 0xb5a;
  uVar34 = 0;
  do {
    local_a0 = local_a0 & 0xffffffffffffff00;
    if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
      pcVar17 = *(code **)(puVar9 + 0x48);
      if (pcVar17 != (code *)0x0 && *(int *)PTR_genMsgLevel_00115218 != 0) {
        pcVar14 = "no iic read fuc!\n";
LAB_00111bc4:
        (*pcVar17)(pcVar14);
      }
    }
    else {
      iVar12 = (**(code **)(puVar9 + 0x38))(uVar3,uVar2,uVar32,&local_a0);
      if (iVar12 == 0) {
        if ((local_a0 & 1) != 0) {
          bVar33 = 1;
          goto LAB_00111c04;
        }
      }
      else {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "iic read error!\n";
          goto LAB_00111bc4;
        }
      }
    }
    NiSdkConfigEq(param_1 & 0xffffffff,param_2,0x1d,uVar35 | local_c4 - 0xb < 0xfffffffe,0xe);
    if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
      (**(code **)(puVar9 + 0x40))(0x28);
    }
    bVar11 = uVar34 < 5;
    uVar35 = uVar35 + 2;
    uVar34 = uVar34 + 1;
  } while (bVar11);
  bVar33 = 0;
LAB_00111c04:
  local_a0 = local_a0 & 0xffffffffffffff00;
  if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic read fuc!\n";
LAB_00111c6c:
      (*pcVar17)(pcVar14);
    }
LAB_00111c70:
    if (bVar33 != 0) {
LAB_00111c74:
      NiSdkGetLockStatus(param_1 & 0xffffffff,param_2,&local_80);
      NiSdkHdRegToFmt(local_80._5_1_,&local_90);
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x38))(uVar3,uVar2,uVar32,&local_a0);
    if (iVar12 != 0) {
      pcVar17 = *(code **)(puVar9 + 0x48);
      if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar14 = "iic read error!\n";
        goto LAB_00111c6c;
      }
      goto LAB_00111c70;
    }
    bVar33 = (byte)local_a0 & 1;
    if ((local_a0 & 1) != 0) goto LAB_00111c74;
  }
  if (*(code **)(puVar9 + 0x40) != (code *)0x0) {
    (**(code **)(puVar9 + 0x40))(5);
  }
  if (bVar33 == 0) {
    uVar35 = 1;
    do {
      local_a0 = local_a0 & 0xffffffffffffff00;
      if (*(code **)(puVar9 + 0x38) == (code *)0x0) {
        pcVar17 = *(code **)(puVar9 + 0x48);
        if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
          pcVar14 = "no iic read fuc!\n";
LAB_00111d8c:
          (*pcVar17)(pcVar14);
        }
LAB_00111d9c:
        bVar33 = 1;
        pcVar17 = *(code **)(puVar9 + 0x40);
      }
      else {
        iVar12 = (**(code **)(puVar9 + 0x38))(uVar3,uVar2,uVar32,&local_a0);
        if (iVar12 != 0) {
          pcVar17 = *(code **)(puVar9 + 0x48);
          if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
            pcVar14 = "iic read error!\n";
            goto LAB_00111d8c;
          }
          goto LAB_00111d9c;
        }
        if ((local_a0 & 1) == 0) goto LAB_00111d9c;
        NiSdkGetLockStatus(param_1 & 0xffffffff,param_2,&local_80);
        NiSdkHdRegToFmt(local_80._5_1_,&local_90);
        bVar33 = 0;
        pcVar17 = *(code **)(puVar9 + 0x40);
      }
      if (pcVar17 != (code *)0x0) {
        (*pcVar17)(5);
      }
      bVar11 = uVar35 < 0xe;
      uVar35 = uVar35 + 1;
    } while ((bool)(bVar33 & bVar11));
  }
  NiSdkConfigEq(param_1 & 0xffffffff,param_2,0x1d,0,0);
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111e00;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb4e,6);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111e00:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111e68;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb50,7);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111e68:
      (*pcVar17)(pcVar14);
    }
  }
  if (*(code **)(puVar9 + 0x30) == (code *)0x0) {
    pcVar17 = *(code **)(puVar9 + 0x48);
    if ((pcVar17 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "no iic write fuc!\n";
      goto LAB_00111ed0;
    }
  }
  else {
    iVar12 = (**(code **)(puVar9 + 0x30))(uVar3,uVar2,uVar6 | 0xb51,0x21);
    if (((iVar12 != 0) && (pcVar17 = *(code **)(puVar9 + 0x48), pcVar17 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar14 = "iic write error!\n";
LAB_00111ed0:
      (*pcVar17)(pcVar14);
    }
  }
  uVar35 = (uint)local_90;
LAB_00111ed8:
  *param_4 = uVar35;
  if (*(long *)(lVar8 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkDoLockClear @ 001127b8 (fileoff-ish base 00100000)

void NiSdkDoLockClear(ulong param_1,ulong param_2)

{
  long lVar1;
  int *piVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  uint uVar5;
  uint uVar6;
  undefined *puVar7;
  int iVar8;
  char *pcVar9;
  code *pcVar10;
  undefined1 *puVar11;
  undefined1 *puVar12;
  
  puVar7 = PTR_gstNiCtx_00115208;
  lVar1 = (param_1 & 0xff) * 2;
  piVar2 = (int *)(PTR_gstNiCtx_00115208 + (param_1 & 0xff) * 4 + 8);
  puVar11 = PTR_gstNiCtx_00115208 + lVar1 + 0x2d;
  uVar3 = *puVar11;
  puVar12 = PTR_gstNiCtx_00115208 + lVar1 + 0x2e;
  uVar4 = *puVar12;
  if (*piVar2 == 1) {
    if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
      pcVar10 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar9 = "no iic write fuc!\n";
        goto LAB_00112878;
      }
    }
    else {
      iVar8 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(uVar3,uVar4,(int)param_2 << 0xc | 0xe08,0)
      ;
      if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar9 = "iic write error!\n";
LAB_00112878:
        (*pcVar10)(pcVar9);
      }
    }
    if (*(code **)(puVar7 + 0x40) != (code *)0x0) {
      (**(code **)(puVar7 + 0x40))(10);
    }
  }
  *(undefined4 *)(puVar7 + (param_2 & 0xff) * 4 + (param_1 & 0xff) * 0x10 + 0x3bc) = 0;
  NiSdkConfigEq(param_1 & 0xffffffff,param_2 & 0xffffffff,0x1d,0,0);
  uVar5 = (int)param_2 << 0xc;
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_0011291c;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x102,0x40);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_0011291c:
      (*pcVar10)(pcVar9);
    }
  }
  NiSdkWriteRegBit(uVar3,uVar4,uVar5 | 0x105,5,5,1);
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_001129a8;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x108,0x80);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_001129a8:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x40) != (code *)0x0) {
    (**(code **)(puVar7 + 0x40))(1);
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112a24;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x80d,0);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112a24:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112a90;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x148,0);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112a90:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112afc;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x158,1);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112afc:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112b68;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0xa60,0);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112b68:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112bd4;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0xa88,0x20);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112bd4:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112c40;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x121,0x5a);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112c40:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112cac;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x122,0x4b);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112cac:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112d18;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar3,uVar4,uVar5 | 0x125,0x73);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112d18:
      (*pcVar10)(pcVar9);
    }
  }
  NiSdkWriteRegBit(uVar3,uVar4,uVar5 | 0x10c,0,0,0);
  if (*(code **)(puVar7 + 0x40) != (code *)0x0) {
    (**(code **)(puVar7 + 0x40))(1);
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112dd4;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))
                      (*puVar11,*puVar12,
                       (*(ushort *)
                         (puVar7 + (param_2 & 0xff) * 0x48 + (param_1 & 0xff) * 0x24c + 0x98) & 0xff
                       ) * 0x10 + 0x4200,0x3f);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112dd4:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112e40;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(*puVar11,*puVar12,uVar5 | 0xa60,0);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112e40:
      (*pcVar10)(pcVar9);
    }
  }
  uVar3 = *puVar12;
  uVar4 = *puVar11;
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112eb8;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar4,uVar3,uVar5 | 0x803,3);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112eb8:
      (*pcVar10)(pcVar9);
    }
  }
  uVar6 = uVar5 | 0x80e;
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112f28;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar4,uVar3,uVar6,0xf);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112f28:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x40) != (code *)0x0) {
    (**(code **)(puVar7 + 0x40))(10);
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00112fa0;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar4,uVar3,uVar5 | 0x803,0xf);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00112fa0:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00113008;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar4,uVar3,uVar6,0x3f);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00113008:
      (*pcVar10)(pcVar9);
    }
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "no iic write fuc!\n";
      goto LAB_00113070;
    }
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(uVar4,uVar3,uVar6,0x3f);
    if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar9 = "iic write error!\n";
LAB_00113070:
      (*pcVar10)(pcVar9);
    }
  }
  if (*piVar2 != 1) {
    return;
  }
  if (*(code **)(puVar7 + 0x30) == (code *)0x0) {
    pcVar10 = *(code **)(puVar7 + 0x48);
    if ((pcVar10 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001130ec;
    pcVar9 = "no iic write fuc!\n";
  }
  else {
    iVar8 = (**(code **)(puVar7 + 0x30))(*puVar11,*puVar12,uVar5 | 0xe08,1);
    if (((iVar8 == 0) || (pcVar10 = *(code **)(puVar7 + 0x48), pcVar10 == (code *)0x0)) ||
       (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_001130ec;
    pcVar9 = "iic write error!\n";
  }
  (*pcVar10)(pcVar9);
LAB_001130ec:
  if (*(code **)(puVar7 + 0x40) == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00113114. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(puVar7 + 0x40))(10);
  return;
}


// ==== FUNC NiSdkGetLockStatus @ 00113138 (fileoff-ish base 00100000)

void NiSdkGetLockStatus(ulong param_1,int param_2,long param_3)

{
  undefined1 uVar1;
  undefined1 uVar2;
  uint uVar3;
  long lVar4;
  undefined *puVar5;
  int iVar6;
  char *pcVar7;
  code *pcVar8;
  byte local_60 [8];
  long local_58;
  
  puVar5 = PTR_gstNiCtx_00115208;
  lVar4 = tpidr_el0;
  uVar3 = param_2 << 0xc;
  local_58 = *(long *)(lVar4 + 0x28);
  local_60[0] = 0;
  uVar1 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2d];
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_001131ec;
    }
  }
  else {
    iVar6 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))(uVar2,uVar1,uVar3 | 0xb0c,param_3);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_001131ec:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_00113258;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0xb59,param_3 + 1);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_00113258:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_001132c0;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3,param_3 + 2);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_001132c0:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_00113328;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 3,param_3 + 3);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_00113328:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_00113394;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0xb0b,param_3 + 4);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_00113394:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_00113400;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0x1c8,param_3 + 7);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_00113400:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_0011346c;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 9,local_60);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_0011346c:
      (*pcVar8)(pcVar7);
    }
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_001134dc;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 10,(undefined1 *)(param_3 + 5));
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_001134dc:
      (*pcVar8)(pcVar7);
    }
  }
  if ((~local_60[0] & 0xc) != 0) {
    *(undefined1 *)(param_3 + 6) = 0xf;
    goto LAB_00113570;
  }
  if (*(code **)(puVar5 + 0x38) == (code *)0x0) {
    pcVar8 = *(code **)(puVar5 + 0x48);
    if ((pcVar8 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "no iic read fuc!\n";
      goto LAB_00113564;
    }
  }
  else {
    iVar6 = (**(code **)(puVar5 + 0x38))(uVar2,uVar1,uVar3 | 0xb,param_3 + 6);
    if (((iVar6 != 0) && (pcVar8 = *(code **)(puVar5 + 0x48), pcVar8 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar7 = "iic read error!\n";
LAB_00113564:
      (*pcVar8)(pcVar7);
    }
  }
  *(undefined1 *)(param_3 + 5) = 0xff;
LAB_00113570:
  if (*(long *)(lVar4 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkPhaseEqSet @ 001135a4 (fileoff-ish base 00100000)

void NiSdkPhaseEqSet(byte param_1,int param_2,uint param_3,uint param_4)

{
  undefined1 uVar1;
  undefined1 uVar2;
  uint uVar3;
  undefined *puVar4;
  int iVar5;
  char *pcVar6;
  code *UNRECOVERED_JUMPTABLE;
  uint uVar7;
  
  puVar4 = PTR_gstNiCtx_00115208;
  uVar3 = param_2 << 0xc;
  uVar1 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(ulong)param_1 * 2 + 0x2d];
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    UNRECOVERED_JUMPTABLE = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar6 = "no iic write fuc!\n";
      goto LAB_00113644;
    }
  }
  else {
    iVar5 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(uVar2,uVar1,uVar3 | 0x148,0);
    if (((iVar5 != 0) &&
        (UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
       && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar6 = "iic write error!\n";
LAB_00113644:
      (*UNRECOVERED_JUMPTABLE)(pcVar6);
    }
  }
  if (param_3 < 9) {
    if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
      UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48);
      if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "no iic write fuc!\n";
        goto LAB_00113708;
      }
    }
    else {
      iVar5 = (**(code **)(puVar4 + 0x30))(uVar2,uVar1,uVar3 | 0x1a9,param_4);
      if (((iVar5 != 0) &&
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
         && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "iic write error!\n";
LAB_00113708:
        (*UNRECOVERED_JUMPTABLE)(pcVar6);
      }
    }
    UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x30);
    if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
LAB_00113788:
      UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48);
      if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
        return;
      }
      if (*(int *)PTR_genMsgLevel_00115218 == 0) {
        return;
      }
      pcVar6 = "no iic write fuc!\n";
      goto LAB_001137a8;
    }
    uVar7 = 0x1aa;
  }
  else {
    if (0x16 < param_3) {
      return;
    }
    if (*(code **)(puVar4 + 0x30) == (code *)0x0) {
      UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48);
      if ((UNRECOVERED_JUMPTABLE != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "no iic write fuc!\n";
        goto LAB_0011373c;
      }
    }
    else {
      iVar5 = (**(code **)(puVar4 + 0x30))(uVar2,uVar1,uVar3 | 0x156,param_4);
      if (((iVar5 != 0) &&
          (UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48), UNRECOVERED_JUMPTABLE != (code *)0x0))
         && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar6 = "iic write error!\n";
LAB_0011373c:
        (*UNRECOVERED_JUMPTABLE)(pcVar6);
      }
    }
    UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x30);
    if (UNRECOVERED_JUMPTABLE == (code *)0x0) goto LAB_00113788;
    uVar7 = 0x157;
  }
  iVar5 = (*UNRECOVERED_JUMPTABLE)(uVar2,uVar1,uVar3 | uVar7,param_4 >> 8);
  if (((iVar5 == 0) ||
      (UNRECOVERED_JUMPTABLE = *(code **)(puVar4 + 0x48), UNRECOVERED_JUMPTABLE == (code *)0x0)) ||
     (*(int *)PTR_genMsgLevel_00115218 == 0)) {
    return;
  }
  pcVar6 = "iic write error!\n";
LAB_001137a8:
                    /* WARNING: Could not recover jumptable at 0x001137bc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(pcVar6);
  return;
}


// ==== FUNC NiSdkPhaseEqGetErr @ 001137d8 (fileoff-ish base 00100000)

void NiSdkPhaseEqGetErr(ulong param_1,int param_2,uint *param_3)

{
  undefined1 uVar1;
  undefined1 uVar2;
  long lVar3;
  undefined *puVar4;
  undefined *puVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  int iVar8;
  char *pcVar9;
  code *pcVar10;
  int iVar11;
  uint uVar12;
  undefined1 local_70 [4];
  undefined1 local_6c [4];
  long local_68;
  
  puVar5 = PTR_genMsgLevel_00115218;
  puVar4 = PTR_gstNiCtx_00115208;
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  uVar12 = 0;
  iVar11 = 10;
  local_6c[0] = 0;
  local_70[0] = 0;
  uVar1 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(param_1 & 0xff) * 2 + 0x2d];
  do {
    if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
      pcVar10 = *(code **)(puVar4 + 0x48);
      if (pcVar10 != (code *)0x0 && *(int *)puVar5 != 0) {
        pcVar9 = "no iic read fuc!\n";
        goto LAB_001138b8;
      }
    }
    else {
      iVar8 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2 << 0xc | 0x16,local_6c);
      if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar4 + 0x48), pcVar10 != (code *)0x0)) &&
         (*(int *)puVar5 != 0)) {
        pcVar9 = "iic read error!\n";
LAB_001138b8:
        (*pcVar10)(pcVar9);
      }
    }
    if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
      pcVar10 = *(code **)(puVar4 + 0x48);
      if ((pcVar10 != (code *)0x0) && (*(int *)puVar5 != 0)) {
        pcVar9 = "no iic read fuc!\n";
        goto LAB_00113910;
      }
    }
    else {
      iVar8 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2 << 0xc | 0x17,local_70);
      if (((iVar8 != 0) && (pcVar10 = *(code **)(puVar4 + 0x48), pcVar10 != (code *)0x0)) &&
         (*(int *)puVar5 != 0)) {
        pcVar9 = "iic read error!\n";
LAB_00113910:
        (*pcVar10)(pcVar9);
      }
    }
    uVar7 = local_6c[0];
    uVar6 = local_70[0];
    if (*(code **)(puVar4 + 0x40) != (code *)0x0) {
      (**(code **)(puVar4 + 0x40))(1);
    }
    iVar11 = iVar11 + -1;
    uVar12 = CONCAT11(uVar6,uVar7) + uVar12;
    if (iVar11 == 0) {
      *param_3 = uVar12 / 10;
      if (*(long *)(lVar3 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
        __stack_chk_fail();
      }
      return;
    }
  } while( true );
}


// ==== FUNC NiSdkGetLoss @ 00113984 (fileoff-ish base 00100000)

void NiSdkGetLoss(undefined4 param_1,int param_2,uint *param_3)

{
  undefined1 uVar1;
  undefined1 uVar2;
  long lVar3;
  undefined *puVar4;
  undefined1 uVar5;
  undefined1 uVar6;
  byte bVar7;
  bool bVar8;
  int iVar9;
  char *pcVar10;
  code *pcVar11;
  byte bVar12;
  uint uVar13;
  uint uVar14;
  byte bVar15;
  int local_74;
  undefined1 local_70 [4];
  undefined1 local_6c [4];
  long local_68;
  
  puVar4 = PTR_gstNiCtx_00115208;
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  bVar15 = 0;
  uVar13 = 0;
  local_6c[0] = 0;
  local_70[0] = 0;
  local_74 = 0;
  uVar1 = PTR_gstNiCtx_00115208[(ulong)(byte)param_1 * 2 + 0x2e];
  uVar2 = PTR_gstNiCtx_00115208[(ulong)(byte)param_1 * 2 + 0x2d];
  uVar14 = 0;
  do {
    NiSdkCheckAllLock(param_1,param_2,&local_74);
    bVar7 = bVar15;
    if (local_74 == 0) {
      bVar12 = bVar15;
      if (bVar15 < 0x66) {
        bVar12 = 0x65;
      }
      do {
        bVar7 = bVar12 + 1;
        if (100 < bVar15) break;
        NiSdkCheckAllLock(param_1,param_2,&local_74);
        if (*(code **)(puVar4 + 0x40) != (code *)0x0) {
          (**(code **)(puVar4 + 0x40))(1);
        }
        bVar15 = bVar15 + 1;
        bVar7 = bVar15;
      } while (local_74 == 0);
    }
    bVar15 = bVar7;
    if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
      pcVar11 = *(code **)(puVar4 + 0x48);
      if ((pcVar11 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "no iic read fuc!\n";
        goto LAB_00113af4;
      }
    }
    else {
      iVar9 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2 << 0xc | 4,local_6c);
      if (((iVar9 != 0) && (pcVar11 = *(code **)(puVar4 + 0x48), pcVar11 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "iic read error!\n";
LAB_00113af4:
        (*pcVar11)(pcVar10);
      }
    }
    if (*(code **)(puVar4 + 0x38) == (code *)0x0) {
      pcVar11 = *(code **)(puVar4 + 0x48);
      if ((pcVar11 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "no iic read fuc!\n";
        goto LAB_00113b5c;
      }
    }
    else {
      iVar9 = (**(code **)(puVar4 + 0x38))(uVar2,uVar1,param_2 << 0xc | 5,local_70);
      if (((iVar9 != 0) && (pcVar11 = *(code **)(puVar4 + 0x48), pcVar11 != (code *)0x0)) &&
         (*(int *)PTR_genMsgLevel_00115218 != 0)) {
        pcVar10 = "iic read error!\n";
LAB_00113b5c:
        (*pcVar11)(pcVar10);
      }
    }
    uVar6 = local_6c[0];
    uVar5 = local_70[0];
    if (*(code **)(puVar4 + 0x40) != (code *)0x0) {
      (**(code **)(puVar4 + 0x40))(10);
    }
    bVar8 = 8 < uVar14;
    uVar13 = CONCAT11(uVar5,uVar6) + uVar13;
    uVar14 = uVar14 + 1;
    if (bVar8) {
      *param_3 = uVar13 / 10;
      if (*(long *)(lVar3 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
        __stack_chk_fail();
      }
      return;
    }
  } while( true );
}


// ==== FUNC NiSdkWriteRegBit @ 00113bd0 (fileoff-ish base 00100000)

void NiSdkWriteRegBit(undefined4 param_1,undefined4 param_2,undefined4 param_3,uint param_4,
                     uint param_5,uint param_6)

{
  long lVar1;
  undefined *puVar2;
  bool bVar3;
  int iVar4;
  char *pcVar5;
  int iVar6;
  uint uVar7;
  code *pcVar8;
  uint uVar9;
  int iVar10;
  byte local_6c [4];
  long local_68;
  
  puVar2 = PTR_gstNiCtx_00115208;
  lVar1 = tpidr_el0;
  uVar9 = param_4 & 0xff;
  param_5 = param_5 & 0xff;
  local_68 = *(long *)(lVar1 + 0x28);
  local_6c[0] = 0;
  if (param_5 < uVar9) {
    pcVar8 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
    pcVar5 = "error start or end bit\n";
  }
  else {
    if (-2 < (int)(param_5 - uVar9)) {
      uVar7 = 0;
      if (param_5 - uVar9 != -1) {
        iVar4 = ~param_5 + uVar9;
        iVar6 = 1;
        do {
          iVar6 = iVar6 * 2;
          bVar3 = iVar4 != -1;
          iVar4 = iVar4 + 1;
        } while (bVar3);
        uVar7 = iVar6 - 1U & 0xff;
      }
      if (uVar7 < (param_6 & 0xff)) {
        pcVar8 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
        if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
        pcVar5 = "error value\n";
        goto LAB_00113d24;
      }
    }
    if (*(code **)(PTR_gstNiCtx_00115208 + 0x38) == (code *)0x0) {
      pcVar8 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
      if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
      pcVar5 = "no iic read fuc!\n";
    }
    else {
      iVar4 = (**(code **)(PTR_gstNiCtx_00115208 + 0x38))(param_1,param_2,param_3,local_6c);
      if (iVar4 == 0) {
        if ((param_4 & 0xff) == 0) {
          uVar9 = 0;
        }
        else {
          iVar4 = 1;
          do {
            uVar9 = uVar9 - 1;
            iVar4 = iVar4 * 2;
          } while (uVar9 != 0);
          uVar9 = iVar4 - 1;
        }
        iVar4 = param_5 + 1;
        iVar6 = 1;
        do {
          iVar10 = iVar6;
          iVar4 = iVar4 + -1;
          iVar6 = iVar10 * 2;
        } while (iVar4 != 0);
        if (*(code **)(puVar2 + 0x30) == (code *)0x0) {
          pcVar8 = *(code **)(puVar2 + 0x48);
          if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
          pcVar5 = "no iic write fuc!\n";
        }
        else {
          iVar4 = (**(code **)(puVar2 + 0x30))
                            (param_1,param_2,param_3,
                             (uVar9 | iVar10 * -2) & (uint)local_6c[0] |
                             (param_6 & 0xff) << (ulong)(param_4 & 0x1f));
          if (((iVar4 == 0) || (pcVar8 = *(code **)(puVar2 + 0x48), pcVar8 == (code *)0x0)) ||
             (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
          pcVar5 = "iic write error!\n";
        }
      }
      else {
        pcVar8 = *(code **)(puVar2 + 0x48);
        if ((pcVar8 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113d28;
        pcVar5 = "iic read error!\n";
      }
    }
  }
LAB_00113d24:
  (*pcVar8)(pcVar5);
LAB_00113d28:
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC NiSdkMipiWriteReg @ 00113e18 (fileoff-ish base 00100000)

int NiSdkMipiWriteReg(undefined4 param_1,undefined4 param_2,int param_3,int param_4,uint param_5)

{
  undefined *puVar1;
  int iVar2;
  char *pcVar3;
  code *pcVar4;
  
  puVar1 = PTR_gstNiCtx_00115208;
  param_4 = param_4 + param_3 * 0x1000;
  if ((param_4 + 0x5000U & 3) != 0) {
    if (*(code **)(PTR_gstNiCtx_00115208 + 0x48) == (code *)0x0 ||
        *(int *)PTR_genMsgLevel_00115218 == 0) {
      return 0;
    }
    (**(code **)(PTR_gstNiCtx_00115208 + 0x48))("invalid mipi reg addr\n");
    return 0;
  }
  if (*(code **)(PTR_gstNiCtx_00115208 + 0x30) == (code *)0x0) {
    pcVar4 = *(code **)(PTR_gstNiCtx_00115208 + 0x48);
    if ((pcVar4 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar3 = "no iic write fuc!\n";
      goto LAB_00113ef8;
    }
  }
  else {
    iVar2 = (**(code **)(PTR_gstNiCtx_00115208 + 0x30))(param_1,param_2,param_4 + 0x5000U,0);
    if (((iVar2 != 0) && (pcVar4 = *(code **)(puVar1 + 0x48), pcVar4 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar3 = "iic write error!\n";
LAB_00113ef8:
      (*pcVar4)(pcVar3);
    }
  }
  if (*(code **)(puVar1 + 0x30) == (code *)0x0) {
    pcVar4 = *(code **)(puVar1 + 0x48);
    if ((pcVar4 != (code *)0x0) && (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar3 = "no iic write fuc!\n";
      goto LAB_00113f60;
    }
  }
  else {
    iVar2 = (**(code **)(puVar1 + 0x30))(param_1,param_2,param_4 + 0x5001,param_5 >> 0x10);
    if (((iVar2 != 0) && (pcVar4 = *(code **)(puVar1 + 0x48), pcVar4 != (code *)0x0)) &&
       (*(int *)PTR_genMsgLevel_00115218 != 0)) {
      pcVar3 = "iic write error!\n";
LAB_00113f60:
      (*pcVar4)(pcVar3);
    }
  }
  if (*(code **)(puVar1 + 0x30) == (code *)0x0) {
    pcVar4 = *(code **)(puVar1 + 0x48);
    if ((pcVar4 == (code *)0x0) || (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113fcc;
    pcVar3 = "no iic write fuc!\n";
  }
  else {
    iVar2 = (**(code **)(puVar1 + 0x30))(param_1,param_2,param_4 + 0x5002,param_5 >> 8);
    if (((iVar2 == 0) || (pcVar4 = *(code **)(puVar1 + 0x48), pcVar4 == (code *)0x0)) ||
       (*(int *)PTR_genMsgLevel_00115218 == 0)) goto LAB_00113fcc;
    pcVar3 = "iic write error!\n";
  }
  (*pcVar4)(pcVar3);
LAB_00113fcc:
  if (*(code **)(puVar1 + 0x30) == (code *)0x0) {
    pcVar4 = *(code **)(puVar1 + 0x48);
    iVar2 = -0x1fdd7ff9;
    if (pcVar4 == (code *)0x0) {
      return -0x1fdd7ff9;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return -0x1fdd7ff9;
    }
    pcVar3 = "no iic write fuc!\n";
  }
  else {
    iVar2 = (**(code **)(puVar1 + 0x30))(param_1,param_2,param_4 + 0x5003,param_5);
    if (iVar2 == 0) {
      return 0;
    }
    pcVar4 = *(code **)(puVar1 + 0x48);
    if (pcVar4 == (code *)0x0) {
      return iVar2;
    }
    if (*(int *)PTR_genMsgLevel_00115218 == 0) {
      return iVar2;
    }
    pcVar3 = "iic write error!\n";
  }
  (*pcVar4)(pcVar3);
  return iVar2;
}


// ==== FUNC NiSdkHdRegToFmt @ 0011405c (fileoff-ish base 00100000)

void NiSdkHdRegToFmt(undefined1 param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  
  uVar1 = 0;
  switch(param_1) {
  case 0:
    goto code_r0x001140e8;
  case 1:
    *param_2 = 1;
    return;
  case 2:
    *param_2 = 2;
    return;
  case 3:
    *param_2 = 3;
    return;
  case 4:
    *param_2 = 4;
    return;
  case 5:
    *param_2 = 5;
    return;
  default:
    uVar1 = 0x1d;
code_r0x001140e8:
    *param_2 = uVar1;
    return;
  case 0x40:
    *param_2 = 9;
    return;
  case 0x41:
    *param_2 = 10;
    return;
  case 0x42:
    *param_2 = 0xb;
    return;
  case 0x43:
    *param_2 = 0xc;
    return;
  case 0x44:
    *param_2 = 0xd;
    return;
  case 0x45:
    *param_2 = 0xe;
    return;
  case 0x80:
    *param_2 = 0xf;
    return;
  case 0x81:
    *param_2 = 0x10;
    return;
  case 0x82:
    *param_2 = 0x11;
    return;
  case 0x83:
    *param_2 = 0x12;
    return;
  case 0x84:
    *param_2 = 0x15;
    return;
  case 0x85:
    *param_2 = 0x16;
    return;
  }
}


// ==== FUNC iic_write_byte @ 001141b0 (fileoff-ish base 00100000)

void iic_write_byte(undefined8 param_1,undefined8 param_2,undefined2 param_3,undefined1 param_4)

{
  long lVar1;
  int iVar2;
  undefined4 local_2c;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_2c = (uint)CONCAT12(param_4,param_3);
  iVar2 = ioctl(DAT_00119970,0x40017801,&local_2c);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2);
  }
  return;
}


// ==== FUNC iic_read_byte @ 0011421c (fileoff-ish base 00100000)

void iic_read_byte(undefined8 param_1,undefined8 param_2,ushort param_3,undefined1 *param_4)

{
  long lVar1;
  int iVar2;
  undefined4 local_2c;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_2c = (uint)param_3;
  iVar2 = ioctl(DAT_00119970,0x80017800,&local_2c);
  if (-1 < iVar2) {
    *param_4 = local_2c._2_1_;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC camera_sleep @ 00114294 (fileoff-ish base 00100000)

int camera_sleep(uint param_1)

{
  int iVar1;
  
  iVar1 = usleep((param_1 & 0xff) * 1000);
  return iVar1;
}


// ==== FUNC camera_printf @ 001142a8 (fileoff-ish base 00100000)

void camera_printf(undefined8 param_1)

{
  __android_log_print(3,"XS9922",&DAT_00102e09,param_1);
  return;
}


// ==== FUNC camera_get_lock @ 001142c8 (fileoff-ish base 00100000)

void camera_get_lock(void)

{
  int iVar1;
  
  if ((DAT_00119974 == 0) ||
     (iVar1 = pthread_mutex_lock((pthread_mutex_t *)&DAT_00119978), iVar1 == 0)) {
    return;
  }
  __android_log_print(3,"XS9922","lock error!\n");
  return;
}


// ==== FUNC camera_release_lock @ 0011431c (fileoff-ish base 00100000)

ulong camera_release_lock(ulong param_1)

{
  uint uVar1;
  
  if (DAT_00119974 == 0) {
    return param_1;
  }
  uVar1 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00119978);
  return (ulong)uVar1;
}


// ==== FUNC init_camera_io @ 0011433c (fileoff-ish base 00100000)

void init_camera_io(void)

{
  int iVar1;
  
  DAT_00119970 = __open_2("/dev/xs9922b0",2);
  if (DAT_00119970 < 0) {
    __android_log_print(6,0,"error open ioctl\n");
  }
  iVar1 = pthread_mutex_init((pthread_mutex_t *)&DAT_00119978,(pthread_mutexattr_t *)0x0);
  DAT_00119974 = (uint)(iVar1 == 0);
  return;
}


// ==== FUNC release_camera_io @ 001143a4 (fileoff-ish base 00100000)

int release_camera_io(void)

{
  int iVar1;
  
  if (0 < DAT_00119970) {
    close(DAT_00119970);
  }
  iVar1 = pthread_mutex_destroy((pthread_mutex_t *)&DAT_00119978);
  DAT_00119974 = 0;
  return iVar1;
}


// ==== FUNC reset_mipi @ 001143e4 (fileoff-ish base 00100000)

void reset_mipi(void)

{
  long lVar1;
  int iVar2;
  undefined4 local_4c;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_4c = 0x5004;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5005;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5006;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5007;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5004;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5005;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x5006;
  ioctl(DAT_00119970,0x40017801,&local_4c);
  local_4c = 0x15007;
  iVar2 = ioctl(DAT_00119970,0x40017801,&local_4c);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2);
  }
  return;
}


// ==== FUNC run_register_mipi @ 00114518 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 run_register_mipi(void)

{
  long lVar1;
  undefined4 uVar2;
  timeval local_a0;
  timeval local_90;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 local_68;
  undefined8 local_60;
  undefined *local_58;
  undefined *puStack_50;
  undefined *local_48;
  undefined *puStack_40;
  undefined *local_38;
  undefined *puStack_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_60 = 0x60000100000001;
  local_90.tv_sec = 0;
  local_90.tv_usec = 0;
  local_68 = 0x5dc00000001;
  local_a0.tv_sec = 0;
  local_a0.tv_usec = 0;
  local_58 = PTR_iic_write_byte_001152a8;
  puStack_50 = PTR_iic_read_byte_001152b0;
  uStack_78 = _UNK_00102bf8;
  local_80 = _DAT_00102bf0;
  local_48 = PTR_camera_sleep_001152b8;
  puStack_40 = PTR_camera_printf_001152c0;
  local_70 = DAT_00102c48;
  local_38 = PTR_camera_get_lock_001152c8;
  puStack_30 = PTR_camera_release_lock_001152d0;
  gettimeofday(&local_90,(__timezone_ptr_t)0x0);
  uVar2 = NI_SDK_Register(&local_80);
  gettimeofday(&local_a0,(__timezone_ptr_t)0x0);
  __android_log_print(3,"XS9922","u32DetectTime %d\n",
                      ((int)local_a0.tv_usec - (int)local_90.tv_usec) +
                      ((int)local_a0.tv_sec - (int)local_90.tv_sec) * 1000000);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar2;
}


// ==== FUNC detect_camera @ 00114644 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void detect_camera(ulong param_1)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  timeval local_2f0;
  timeval local_2e0;
  undefined8 local_2d0;
  undefined8 uStack_2c8;
  undefined8 uStack_2c0;
  undefined8 uStack_2b8;
  undefined8 local_2a8;
  undefined4 local_2a0;
  undefined1 auStack_298 [592];
  long local_48;
  
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  local_2a8 = 0;
  local_2a0 = 0;
  local_2e0.tv_sec = 0;
  local_2e0.tv_usec = 0;
  local_2f0.tv_sec = 0;
  local_2f0.tv_usec = 0;
  memset(auStack_298,0,0x24c);
  uStack_2c8 = _UNK_00102c08;
  local_2d0 = _DAT_00102c00;
  uStack_2b8 = _UNK_00102ba8;
  uStack_2c0 = _DAT_00102ba0;
  gettimeofday(&local_2e0,(__timezone_ptr_t)0x0);
  NI_SDK_DetectThr(0,param_1 & 0xffffffff,&local_2d0);
  gettimeofday(&local_2f0,(__timezone_ptr_t)0x0);
  __android_log_print(3,"XS9922","u32DetectTime %d\n",
                      ((int)local_2f0.tv_usec - (int)local_2e0.tv_usec) +
                      ((int)local_2f0.tv_sec - (int)local_2e0.tv_sec) * 1000000);
  iVar3 = NI_SDK_GetVideoStatus(0,param_1 & 0xffffffff,&local_2a8);
  if (iVar3 != 0) {
    __android_log_print(3,"XS9922","GetVideoStatus error\n");
  }
  uVar1 = (uint)param_1 & 0xff;
  __android_log_print(3,"XS9922","u8DevId %d u8ChnId %d bVideoLost         = %d\n",0,uVar1,
                      local_2a8 & 0xffffffff);
  __android_log_print(3,"XS9922","u8DevId %d u8ChnId %d enVideoInFormat    = %d\n",0,uVar1,local_2a0
                     );
  __android_log_print(3,"XS9922","u8DevId %d u8ChnId %d enVideoOutFormat   = %d\n",0,uVar1,
                      local_2a8._4_4_);
  if (local_2a8._4_4_ != (byte)PTR_gu8VideoOutFmt_001152d8[param_1 & 0xff]) {
    PTR_gu8VideoOutFmt_001152d8[param_1 & 0xff] = (char)(local_2a8 >> 0x20);
    NI_SDK_GetDevAttr(0,auStack_298);
  }
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_2a8,local_2a0);
  }
  return;
}


// ==== FUNC FUN_00114810 @ 00114810 (fileoff-ish base 00100000)

void FUN_00114810(void)

{
  (*(code *)PTR_001152f0)();
  return;
}


