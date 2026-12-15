//==== FUNC entry @ 00001000

void entry(long param_1,char *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  
  if (param_1 != 0) {
    if ((((param_2 == (char *)0x0) || (*param_2 != 'I')) || (param_2[1] != 'B')) ||
       (param_2[2] != 'I')) {
      FUN_000010f4();
    }
    else {
      lVar2 = *(long *)(param_2 + 0x68);
      plVar1 = *(long **)(param_2 + 0x70);
      do {
        plVar3 = plVar1;
        if (lVar2 == 0) {
          FUN_000010f4();
          (**(code **)(*(long *)(param_2 + 0x60) + 0xc0))(PTR_DAT_000010d0,DAT_00056000);
          goto LAB_000010bc;
        }
        lVar2 = lVar2 + -1;
        plVar1 = plVar3 + 3;
      } while (*plVar3 != *(long *)PTR_DAT_000010c0);
      *(long *)PTR_DAT_000010c8 = plVar3[2];
    }
  }
LAB_000010bc:
  FUN_00001150(param_1,(long)param_2);
  return;
}


//==== FUNC FUN_000010d8 @ 000010d8

/* WARNING: Removing unreachable block (ram,0x000010ec) */

void FUN_000010d8(void)

{
                    /* WARNING: Do nothing block with infinite loop */
  do {
  } while( true );
}


//==== FUNC FUN_000010f4 @ 000010f4

void FUN_000010f4(void)

{
  DAT_00056000 = thunk_FUN_0000699c();
  return;
}


//==== FUNC thunk_FUN_0000699c @ 00001110

void thunk_FUN_0000699c(void)

{
                    /* WARNING: Could not recover jumptable at 0x000069b4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)((long)&PTR_LAB_000069b8 + *(long *)PTR_DAT_00006a60))();
  return;
}


//==== FUNC FUN_00001114 @ 00001114

long FUN_00001114(void)

{
  long lVar1;
  
  lVar1 = FUN_000014d4();
  if (-1 < lVar1) {
    FUN_00001484();
  }
  return lVar1;
}


//==== FUNC FUN_00001150 @ 00001150

long FUN_00001150(long param_1,long param_2)

{
  long lVar1;
  long local_28;
  
  if ((DAT_00029434 == 0) || (DAT_00029434 <= *(uint *)(param_2 + 8))) {
    FUN_0000123c(param_1,param_2);
    if (DAT_00029438 != '\0') {
      lVar1 = (**(code **)(DAT_000d0d18 + 0x98))(param_1,&DAT_000561d8,&local_28);
      if (lVar1 < 0) {
        FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
        FUN_00003764();
      }
      *(code **)(local_28 + 0x58) = FUN_00001114;
    }
    lVar1 = thunk_FUN_00001600();
    if (lVar1 < 0) {
      FUN_00001484();
    }
  }
  else {
    lVar1 = -0x7fffffffffffffe7;
  }
  return lVar1;
}


//==== FUNC FUN_0000123c @ 0000123c

ulong FUN_0000123c(long param_1,long param_2)

{
  uint uVar1;
  long lVar2;
  ulong uVar3;
  
  lVar2 = FUN_000051a8(param_1,param_2);
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = thunk_FUN_00005238();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005318(param_1,param_2);
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005358();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005438();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005554();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005640();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  lVar2 = FUN_00005808();
  if (lVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  uVar3 = FUN_00005eb4();
  if ((long)uVar3 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    uVar1 = FUN_00003764();
    return (ulong)uVar1;
  }
  return uVar3;
}


//==== FUNC FUN_00001484 @ 00001484

ulong FUN_00001484(void)

{
  uint uVar1;
  ulong uVar2;
  
  uVar2 = FUN_0000bf0c();
  if ((long)uVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    uVar1 = FUN_00003764();
    return (ulong)uVar1;
  }
  return uVar2;
}


//==== FUNC thunk_FUN_00001600 @ 000014d0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

long thunk_FUN_00001600(void)

{
  int iVar1;
  ulong uVar2;
  long lVar3;
  undefined8 uVar4;
  long lVar5;
  uint auStack_2a8 [18];
  int aiStack_260 [100];
  long lStack_d0;
  int iStack_c4;
  undefined8 auStack_c0 [2];
  long lStack_b0;
  undefined1 uStack_a0;
  undefined8 uStack_70;
  undefined4 uStack_68;
  undefined4 uStack_64;
  undefined4 uStack_60;
  undefined4 uStack_5c;
  undefined4 uStack_58;
  undefined4 uStack_54;
  undefined4 uStack_50;
  undefined4 uStack_4c;
  undefined4 uStack_48;
  undefined4 uStack_44;
  undefined4 uStack_40;
  undefined4 uStack_3c;
  long lStack_38;
  
  lStack_38 = DAT_00056000;
  uStack_40 = DAT_00029478;
  uStack_3c = DAT_0002947c;
  uStack_44 = DAT_00029474;
  uStack_70 = 0;
  iStack_c4 = 0;
  uStack_68 = DAT_00029490;
  uStack_64 = DAT_00029494;
  uStack_4c = DAT_0002948c;
  uStack_48 = DAT_00029470;
  uStack_54 = DAT_00029484;
  uStack_50 = DAT_00029488;
  uStack_58 = DAT_00029480;
  uStack_60 = DAT_00029498;
  uStack_5c = DAT_0002949c;
  FUN_00010d04(&DAT_000d0b00,0x1f0);
  FUN_00010d04(auStack_c0,0x50);
  (**(code **)(DAT_000d0d18 + 0x50))(0x201,8,FUN_000014dc,0,&DAT_000d0af0);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,&LAB_00001580,0,&DAT_00056028,&DAT_000d0af8);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,FUN_00001598,0,&uStack_58,&DAT_000d0cc0);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,FUN_000015cc,0,&uStack_68,&DAT_000d0cc8);
  iVar1 = FUN_00011018("EnableDisplayImageFv",&iStack_c4);
  if ((iVar1 == 0) && (iStack_c4 == 1)) {
    FUN_00011164(CONCAT44(DAT_0005610c,DAT_00056108),CONCAT44(DAT_00056114,DAT_00056110),L"ImageFv")
    ;
  }
  FUN_00002a88('\x01');
  FUN_0000d088(0,6,(uint *)0x0);
  uVar2 = FUN_0000c37c(auStack_c0,2);
  if ((int)uVar2 == 0) {
    FUN_00010d04(auStack_2a8,0x48);
    FUN_00010d04(&lStack_d0,8);
    lStack_d0 = 1;
    auStack_2a8[0] = 1;
    auStack_2a8[1] = 0;
    if ((lStack_b0 == 1) && (uVar2 = FUN_0000c7e0(0,&lStack_d0), (int)uVar2 == 0)) {
      FUN_00010d04(aiStack_260,400);
      uVar2 = FUN_0000c8c4(0,aiStack_260);
      if (((int)uVar2 == 0) && (aiStack_260[0] == 1)) {
        FUN_00001a98(0,(long)aiStack_260);
        FUN_0000d088(0,4,auStack_2a8);
      }
    }
    if (DAT_000d0c80 == 0 && DAT_000d0c78 == 0) {
      lVar5 = -0x7ffffffffffffff9;
    }
    else {
      DAT_000d0b44 = (undefined4)_DAT_00029450;
      DAT_000d0b34 = (undefined4)_DAT_00029440;
      DAT_000d0b38 = (undefined4)((ulong)_DAT_00029440 >> 0x20);
      DAT_000d0b3c = (undefined4)_UNK_00029448;
      DAT_000d0b40 = (undefined4)((ulong)_UNK_00029448 >> 0x20);
      DAT_000d0b08 = 0xffffffff00000001;
      DAT_000d0b18 = 0x24;
      DAT_000d0cb8 = uStack_a0;
      DAT_000d0b48 = (undefined4)((ulong)_DAT_00029450 >> 0x20);
      DAT_000d0b4c = (undefined4)_UNK_00029458;
      DAT_000d0b50 = (undefined4)((ulong)_UNK_00029458 >> 0x20);
      DAT_000d0b54 = 0;
      DAT_000d0b10 = &DAT_000d0b34;
      lVar5 = (**(code **)(DAT_000d0d18 + 0x148))
                        (&uStack_70,&DAT_00056168,&DAT_000562d0,&uStack_48,&PTR_FUN_000562e8,
                         &DAT_00056118,&DAT_00056308,&DAT_00056128,&DAT_00056330,&DAT_00056138,
                         &DAT_000cd328,0);
      if (lVar5 == 0) {
        lVar5 = FUN_0000316c("EnableDisplayThread",&DAT_000d0cd8);
        if (lVar5 == 0) {
          if (DAT_000d0cd8 != 0) {
            DAT_000d0ce0 = FUN_000058e4("DispInit");
            if (((DAT_000d0ce0 == (long *)0x0) || (DAT_000d0ce8 = FUN_00005778(), DAT_000d0ce8 == 0)
                ) || (uVar4 = FUN_00011038(1), (int)uVar4 != 0)) goto LAB_00001a20;
            FUN_000057e8();
            FUN_00005798();
          }
          lVar5 = 0;
        }
        else {
LAB_00001a20:
          lVar5 = 0;
          DAT_000d0cd8 = 0;
        }
        goto LAB_000019d8;
      }
    }
  }
  else {
    lVar5 = -0x7ffffffffffffff9;
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0af0);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event ExitBoot\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc0);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Active\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc8);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Idle\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0af8);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Active\n");
  }
  lVar3 = FUN_00002a88('\0');
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event LPM\n");
  }
LAB_000019d8:
  if (DAT_00056000 != lStack_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return lVar5;
}


//==== FUNC FUN_000014d4 @ 000014d4

undefined8 FUN_000014d4(void)

{
  return 0;
}


//==== FUNC FUN_000014dc @ 000014dc

void FUN_000014dc(void)

{
  long lVar1;
  
  lVar1 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc0);
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Active\n");
  }
  lVar1 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc8);
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Idle\n");
  }
  if ((DAT_000d0af8 != 0) && (lVar1 = (**(code **)(DAT_000d0d18 + 0x70))(), lVar1 != 0)) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event BlockIORefresh\n");
  }
  FUN_00002a88('\0');
  FUN_0000d564((ulong)DAT_000d0cd0);
  return;
}


//==== FUNC FUN_00001598 @ 00001598

void FUN_00001598(void)

{
  long lVar1;
  
  lVar1 = FUN_00002524(2,1);
  if (lVar1 == 0) {
    return;
  }
  FUN_00003660(0x80000000,
               (byte *)"DisplayDxe: EFI_DisplayPanelPowerControl() failed to turn on display!\n");
  return;
}


//==== FUNC FUN_000015cc @ 000015cc

void FUN_000015cc(void)

{
  long lVar1;
  
  lVar1 = FUN_00002524(2,0);
  if (lVar1 == 0) {
    return;
  }
  FUN_00003660(0x80000000,
               (byte *)"DisplayDxe: EFI_DisplayPanelPowerControl() failed to turn off display!\n");
  return;
}


//==== FUNC FUN_00001600 @ 00001600

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

long FUN_00001600(void)

{
  int iVar1;
  ulong uVar2;
  long lVar3;
  undefined8 uVar4;
  long lVar5;
  uint local_2a8 [18];
  int local_260 [100];
  long local_d0;
  int local_c4;
  undefined8 auStack_c0 [2];
  long local_b0;
  undefined1 local_a0;
  undefined8 local_70;
  undefined4 local_68;
  undefined4 uStack_64;
  undefined4 local_60;
  undefined4 uStack_5c;
  undefined4 local_58;
  undefined4 local_54;
  undefined4 uStack_50;
  undefined4 local_4c;
  undefined4 uStack_48;
  undefined4 local_44;
  undefined4 local_40;
  undefined4 uStack_3c;
  long local_38;
  
  local_38 = DAT_00056000;
  local_40 = DAT_00029478;
  uStack_3c = DAT_0002947c;
  local_44 = DAT_00029474;
  local_70 = 0;
  local_c4 = 0;
  local_68 = DAT_00029490;
  uStack_64 = DAT_00029494;
  local_4c = DAT_0002948c;
  uStack_48 = DAT_00029470;
  local_54 = DAT_00029484;
  uStack_50 = DAT_00029488;
  local_58 = DAT_00029480;
  local_60 = DAT_00029498;
  uStack_5c = DAT_0002949c;
  FUN_00010d04(&DAT_000d0b00,0x1f0);
  FUN_00010d04(auStack_c0,0x50);
  (**(code **)(DAT_000d0d18 + 0x50))(0x201,8,FUN_000014dc,0,&DAT_000d0af0);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,&LAB_00001580,0,&DAT_00056028,&DAT_000d0af8);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,FUN_00001598,0,&local_58,&DAT_000d0cc0);
  (**(code **)(DAT_000d0d18 + 0x170))(0x200,8,FUN_000015cc,0,&local_68,&DAT_000d0cc8);
  iVar1 = FUN_00011018("EnableDisplayImageFv",&local_c4);
  if ((iVar1 == 0) && (local_c4 == 1)) {
    FUN_00011164(CONCAT44(DAT_0005610c,DAT_00056108),CONCAT44(DAT_00056114,DAT_00056110),L"ImageFv")
    ;
  }
  FUN_00002a88('\x01');
  FUN_0000d088(0,6,(uint *)0x0);
  uVar2 = FUN_0000c37c(auStack_c0,2);
  if ((int)uVar2 == 0) {
    FUN_00010d04(local_2a8,0x48);
    FUN_00010d04(&local_d0,8);
    local_d0 = 1;
    local_2a8[0] = 1;
    local_2a8[1] = 0;
    if ((local_b0 == 1) && (uVar2 = FUN_0000c7e0(0,&local_d0), (int)uVar2 == 0)) {
      FUN_00010d04(local_260,400);
      uVar2 = FUN_0000c8c4(0,local_260);
      if (((int)uVar2 == 0) && (local_260[0] == 1)) {
        FUN_00001a98(0,(long)local_260);
        FUN_0000d088(0,4,local_2a8);
      }
    }
    if (DAT_000d0c80 == 0 && DAT_000d0c78 == 0) {
      lVar5 = -0x7ffffffffffffff9;
    }
    else {
      DAT_000d0b44 = (undefined4)_DAT_00029450;
      DAT_000d0b34 = (undefined4)_DAT_00029440;
      DAT_000d0b38 = (undefined4)((ulong)_DAT_00029440 >> 0x20);
      DAT_000d0b3c = (undefined4)_UNK_00029448;
      DAT_000d0b40 = (undefined4)((ulong)_UNK_00029448 >> 0x20);
      DAT_000d0b08 = 0xffffffff00000001;
      DAT_000d0b18 = 0x24;
      DAT_000d0cb8 = local_a0;
      DAT_000d0b48 = (undefined4)((ulong)_DAT_00029450 >> 0x20);
      DAT_000d0b4c = (undefined4)_UNK_00029458;
      DAT_000d0b50 = (undefined4)((ulong)_UNK_00029458 >> 0x20);
      DAT_000d0b54 = 0;
      DAT_000d0b10 = &DAT_000d0b34;
      lVar5 = (**(code **)(DAT_000d0d18 + 0x148))
                        (&local_70,&DAT_00056168,&DAT_000562d0,&uStack_48,&PTR_FUN_000562e8,
                         &DAT_00056118,&DAT_00056308,&DAT_00056128,&DAT_00056330,&DAT_00056138,
                         &DAT_000cd328,0);
      if (lVar5 == 0) {
        lVar5 = FUN_0000316c("EnableDisplayThread",&DAT_000d0cd8);
        if (lVar5 == 0) {
          if (DAT_000d0cd8 != 0) {
            DAT_000d0ce0 = FUN_000058e4("DispInit");
            if (((DAT_000d0ce0 == (long *)0x0) || (DAT_000d0ce8 = FUN_00005778(), DAT_000d0ce8 == 0)
                ) || (uVar4 = FUN_00011038(1), (int)uVar4 != 0)) goto LAB_00001a20;
            FUN_000057e8();
            FUN_00005798();
          }
          lVar5 = 0;
        }
        else {
LAB_00001a20:
          lVar5 = 0;
          DAT_000d0cd8 = 0;
        }
        goto LAB_000019d8;
      }
    }
  }
  else {
    lVar5 = -0x7ffffffffffffff9;
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0af0);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event ExitBoot\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc0);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Active\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0cc8);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Idle\n");
  }
  lVar3 = (**(code **)(DAT_000d0d18 + 0x70))(DAT_000d0af8);
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event UI_Active\n");
  }
  lVar3 = FUN_00002a88('\0');
  if (lVar3 != 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Failed to Close event LPM\n");
  }
LAB_000019d8:
  if (DAT_00056000 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return lVar5;
}


//==== FUNC FUN_00001a98 @ 00001a98

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_00001a98(uint param_1,long param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  ulong uVar5;
  uint uVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  int iVar10;
  long lVar11;
  ulong uVar12;
  ulong uVar13;
  uint local_88 [18];
  
  uVar6 = DAT_000293ec;
  uVar9 = 0x8000000000000002;
  if (param_2 != 0) {
    if (*(uint *)(param_2 + 4) == 0) {
      uVar9 = 0x800000000000000e;
    }
    else {
      if (param_1 == 2) {
        DAT_000d0ca0 = *(uint *)(param_2 + 8);
        if (*(uint *)(param_2 + 4) <= DAT_000d0ca0) {
          DAT_000d0ca0 = 0;
        }
      }
      else {
        if (param_1 != 0) {
          return 0x8000000000000002;
        }
        DAT_000d0c98 = 0;
      }
      uVar13 = (ulong)DAT_000293ec;
      uVar4 = (&DAT_000d0c98)[param_1];
      uVar12 = (ulong)param_1;
      FUN_00010d04(local_88,0x48);
      local_88[0] = uVar4;
      FUN_0000d088(param_1,3,local_88);
      uVar5 = (ulong)param_1;
      lVar11 = param_2 + (ulong)uVar4 * 0x18;
      if (5 < uVar6) {
        uVar13 = 0;
      }
      *(undefined4 *)(&DAT_000d0b58 + uVar5 * 0x24) = 0x1000;
      *(undefined4 *)(&DAT_000d0b64 + uVar5 * 0x24) = 1;
      iVar10 = *(int *)(lVar11 + 0x14);
      iVar2 = (&DAT_000294c0)[uVar13 * 2];
      iVar3 = (&DAT_000294c4)[uVar13 * 2];
      (&DAT_000d0b5c)[uVar5 * 9] = iVar10;
      (&DAT_000d0b60)[uVar5 * 9] = *(undefined4 *)(lVar11 + 0x18);
      if ((uint)(iVar3 * iVar2) < *(uint *)(lVar11 + 0x18) * *(uint *)(lVar11 + 0x14)) {
        iVar1 = iVar2;
        iVar10 = iVar3;
        if (*(uint *)(lVar11 + 0x18) <= *(uint *)(lVar11 + 0x14)) {
          iVar1 = iVar3;
          iVar10 = iVar2;
        }
        (&DAT_000d0b5c)[uVar5 * 9] = iVar10;
        (&DAT_000d0b60)[uVar5 * 9] = iVar1;
      }
      uVar8 = _UNK_00029468;
      uVar7 = _DAT_00029460;
      lVar11 = uVar12 * 0x24;
      uVar9 = 0;
      *(int *)(&DAT_000d0b68 + lVar11) = (int)_DAT_00029460;
      *(int *)(&DAT_000d0b78 + lVar11) = iVar10;
      iVar2 = (&DAT_000d0c78)[uVar12];
      *(int *)(&DAT_000d0b6c + lVar11) = (int)((ulong)uVar7 >> 0x20);
      *(int *)(&DAT_000d0b70 + lVar11) = (int)uVar8;
      *(int *)(&DAT_000d0b74 + lVar11) = (int)((ulong)uVar8 >> 0x20);
      (&DAT_000d0c78)[uVar12] = iVar2 + 1;
    }
  }
  return uVar9;
}


//==== FUNC FUN_00001c18 @ 00001c18

undefined8 FUN_00001c18(void)

{
  FUN_00001cf8(0x562e8,0);
  return 0;
}


//==== FUNC FUN_00001c40 @ 00001c40

undefined8 FUN_00001c40(long param_1,uint param_2,undefined8 *param_3,undefined8 *param_4)

{
  bool bVar1;
  undefined8 *puVar2;
  undefined8 uVar3;
  
  uVar3 = 0x8000000000000002;
  if ((((param_1 != 0) && (param_3 != (undefined8 *)0x0)) && (param_4 != (undefined8 *)0x0)) &&
     ((bVar1 = DAT_000d0c78 == 0, param_2 < (uint)(&DAT_000d0c78)[(ulong)bVar1 * 2] &&
      (puVar2 = (undefined8 *)FUN_000033ec(0x24), puVar2 != (undefined8 *)0x0)))) {
    thunk_FUN_0000398c(puVar2,(undefined8 *)
                              (&DAT_000d0b58 + (ulong)bVar1 * 0x48 + (ulong)param_2 * 0x24),0x24);
    uVar3 = 0;
    *param_4 = puVar2;
    *param_3 = 0x24;
  }
  return uVar3;
}


//==== FUNC FUN_00001cf8 @ 00001cf8

undefined8 FUN_00001cf8(long param_1,int param_2)

{
  undefined8 *puVar1;
  bool bVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  undefined8 uVar6;
  ulong uVar7;
  uint local_140 [18];
  uint local_f8 [2];
  undefined4 local_f0;
  int iStack_ec;
  undefined4 local_e8;
  ulong local_e0;
  int local_d8;
  undefined8 local_b0;
  undefined4 local_a8;
  long local_a0;
  char local_94 [4];
  undefined1 auStack_90 [32];
  ulong local_70;
  undefined4 local_50;
  long local_48;
  
  local_48 = DAT_00056000;
  if (param_1 == 0) {
    uVar6 = 0x8000000000000002;
    goto LAB_00001d50;
  }
  if (param_2 != 0) {
    uVar6 = 0x8000000000000003;
    goto LAB_00001d50;
  }
  lVar4 = FUN_00003108("Display Reserved",auStack_90);
  if (lVar4 != 0) {
    uVar6 = 0x8000000000000007;
    goto LAB_00001d50;
  }
  uVar6 = 0;
  if ((DAT_000d0b00 == '\x01' && DAT_000d0b30 == 0) || (1 < DAT_000d0cd8)) goto LAB_00001d50;
  if (DAT_000d0cd8 != 0) {
    FUN_00005980(DAT_000d0ce0);
    DAT_000d0cd8 = DAT_000d0cd8 + 1;
  }
  puVar1 = (undefined8 *)&DAT_000d0b58;
  if (DAT_000d0c78 == 0) {
    puVar1 = (undefined8 *)&DAT_000d0ba0;
  }
  DAT_000d0cd4 = local_50;
  uVar7 = (ulong)(uint)(*(int *)((long)puVar1 + 4) * *(int *)(puVar1 + 1) * 4);
  FUN_00010d04(local_70,uVar7);
  FUN_00001ff0(local_70,uVar7);
  FUN_00010d04(local_f8,0x48);
  iStack_ec = *(int *)((long)puVar1 + 4);
  local_e8 = *(undefined4 *)(puVar1 + 1);
  local_e0 = local_70;
  local_d8 = iStack_ec << 2;
  local_f0 = 6;
  if (DAT_000d0c78 == 0) {
    uVar5 = 2;
LAB_00001f44:
    FUN_0000d088(uVar5,2,(uint *)0x0);
    thunk_FUN_0000398c((undefined8 *)&DAT_000d0b34,puVar1,0x24);
    DAT_000d0b30 = 0;
    DAT_000d0b20 = local_70;
    DAT_000d0b08._4_4_ = 0;
    DAT_000d0b10 = &DAT_000d0b34;
    DAT_000d0b00 = '\x01';
    DAT_000d0b28 = uVar7;
    if ((DAT_000d10c4 == 0) && (uVar7 = FUN_00007b9c(), -1 < (int)uVar7)) {
      FUN_000081fc();
      FUN_00007ca4(DAT_000d10cc,DAT_000d10d0,(ulong)DAT_000d10d4,DAT_000d10d8,DAT_000d10dc);
    }
    thunk_FUN_0000aae4();
    FUN_0000844c();
    uVar6 = 0;
  }
  else {
    local_f8[0] = DAT_000d0c98;
    iVar3 = FUN_0000cde8(0,local_f8);
    if (iVar3 == 0) {
      FUN_00010d04(local_140,0x48);
      local_94[0] = '\0';
      local_a0 = 0;
      local_a8 = 0;
      local_b0 = 0;
      if (((((DAT_000293f0 == 0) ||
            (lVar4 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056148,0,&local_a0), lVar4 != 0)) ||
           (lVar4 = (**(code **)(local_a0 + 0x20))(local_94), lVar4 != 0)) ||
          (lVar4 = (**(code **)(local_a0 + 0x28))(0,&local_b0), lVar4 != 0)) ||
         ((bVar2 = false, local_94[0] != '\x01' && ((char)local_b0 != '\0')))) {
        bVar2 = true;
      }
      if (bVar2) {
        local_140[0] = 0x65;
      }
      else {
        local_140[0] = 0;
        FUN_00003660(0x80000000,
                     (byte *)
                     "DisplayDxe: Charger power status is not okay or at off mode charging, so turn off backlight!\n"
                    );
      }
      FUN_0000d088(0,0,local_140);
      uVar5 = 0;
      if (DAT_000d0c78 == 0) {
        uVar5 = 2;
      }
      goto LAB_00001f44;
    }
    uVar6 = 0x8000000000000007;
  }
  if (DAT_000d0cd8 != 0) {
    FUN_00005a18(DAT_000d0ce0);
    DAT_000d0cd8 = 0;
    FUN_00011038(0);
  }
LAB_00001d50:
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar6;
}


//==== FUNC FUN_00001ff0 @ 00001ff0

void FUN_00001ff0(ulong param_1,ulong param_2)

{
  if ((DAT_000d0cd4 | 0x10) == 0x12) {
    FUN_00003044(param_1,param_2 & 0xffffffff);
    return;
  }
  return;
}


//==== FUNC FUN_00002498 @ 00002498

void FUN_00002498(long param_1,long param_2,long param_3,long param_4,int param_5,ulong param_6,
                 long param_7,long param_8,long param_9,long param_10,long param_11)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  uint uVar3;
  
  puVar1 = (undefined8 *)(param_1 + param_7 * param_4 + param_11 * param_3);
  puVar2 = (undefined8 *)(param_2 + param_10 * param_9 + param_11 * param_8);
  for (uVar3 = 0; uVar3 < param_6; uVar3 = uVar3 + 1) {
    thunk_FUN_0000398c(puVar2,puVar1,(ulong)(uint)((int)param_11 * param_5));
    puVar2 = (undefined8 *)((long)puVar2 + param_10);
    puVar1 = (undefined8 *)((long)puVar1 + param_7);
  }
  return;
}


//==== FUNC FUN_00002524 @ 00002524

long FUN_00002524(uint param_1,uint param_2)

{
  char cVar1;
  char cVar2;
  char cVar3;
  undefined8 uVar4;
  long lVar5;
  ulong uVar6;
  char local_98 [72];
  
  if (2 < param_1 || 1 < param_2) {
    return -0x7ffffffffffffffe;
  }
  uVar4 = FUN_00010fd0(0);
  if ((int)uVar4 != 0) {
    FUN_00003660(0x80000000,
                 (byte *)"DisplayPanelPowerControl: Failed as concurrency is not supported!\n");
    return -0x7ffffffffffffffd;
  }
  FUN_00010d04(local_98,0x48);
  FUN_0000d2d0(0,5,(undefined8 *)local_98);
  cVar1 = local_98[0];
  FUN_00010d04(local_98,0x48);
  FUN_0000d2d0(2,5,(undefined8 *)local_98);
  cVar2 = local_98[0];
  FUN_00010d04(local_98,0x48);
  FUN_0000d2d0(0,4,(undefined8 *)local_98);
  cVar3 = local_98[0];
  FUN_00010d04(local_98,0x48);
  FUN_0000d2d0(2,4,(undefined8 *)local_98);
  if ((param_1 | 2) == 2) {
    if (cVar1 == '\x01') {
      if ((bool)cVar3 == (param_2 == 1)) goto LAB_00002658;
      lVar5 = FUN_0000272c(0,(uint)(param_2 == 1));
      goto LAB_0000265c;
    }
    if (param_1 == 2) goto LAB_00002658;
LAB_000026d4:
    lVar5 = -0x7ffffffffffffffd;
    goto LAB_00002704;
  }
LAB_00002658:
  lVar5 = 0;
LAB_0000265c:
  if ((param_1 - 1 < 2) && (lVar5 == 0)) {
    if (cVar2 == '\x01') {
      if ((bool)local_98[0] != (param_2 == 1)) {
        lVar5 = FUN_0000272c(2,(uint)(param_2 == 1));
        goto joined_r0x00002698;
      }
    }
    else if (param_1 != 2) goto LAB_000026d4;
    lVar5 = 0;
  }
joined_r0x00002698:
  if ((param_2 != 0) || (lVar5 != 0)) goto LAB_00002704;
  if ((param_1 == 0) && (local_98[0] == '\0')) {
LAB_000026ac:
    uVar6 = FUN_0000d494();
    if ((int)uVar6 != 0) {
      lVar5 = -0x7ffffffffffffff9;
      goto LAB_00002704;
    }
  }
  else if (param_1 == 1) {
    if (cVar3 == '\0') goto LAB_000026ac;
  }
  else if (param_1 == 2) goto LAB_000026ac;
  lVar5 = 0;
LAB_00002704:
  FUN_00011000(0);
  return lVar5;
}


//==== FUNC FUN_0000272c @ 0000272c

undefined8 FUN_0000272c(uint param_1,uint param_2)

{
  int iVar1;
  ulong uVar2;
  undefined8 uVar3;
  uint uVar4;
  ulong *puVar5;
  undefined8 auStack_2e8 [10];
  int local_298 [100];
  ulong local_108 [9];
  uint local_c0 [2];
  undefined8 auStack_b8 [8];
  uint local_78 [2];
  undefined8 auStack_70 [8];
  ulong local_28;
  
  FUN_00010d04(&local_28,8);
  FUN_00010d04(local_108,0x48);
  local_108[0] = (ulong)(param_2 & 0xff);
  local_28 = local_108[0];
  if ((param_2 & 0xff) == 1) {
    FUN_00010d04(local_298,400);
    FUN_00010d04(auStack_2e8,0x50);
    uVar2 = FUN_0000c37c(auStack_2e8,1);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c7e0(param_1,(long *)&local_28);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c8c4(param_1,local_298);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    if (local_298[0] == 0) {
      FUN_00010d04(&local_28,8);
      local_28 = 0;
      FUN_0000c7e0(param_1,(long *)&local_28);
      return 0x8000000000000007;
    }
    FUN_0000d088(param_1,4,(uint *)local_108);
    FUN_00010d04(local_78,0x48);
    FUN_00010d04(local_c0,0x48);
    if (7 < param_1) {
      return 0x8000000000000002;
    }
    uVar3 = FUN_0000d2d0(param_1,3,(undefined8 *)local_c0);
    if ((int)uVar3 != 0) {
      return 0x8000000000000007;
    }
    local_78[0] = local_c0[0];
    thunk_FUN_0000398c(auStack_70,auStack_b8,0x40);
    iVar1 = FUN_0000cde8(param_1,local_78);
    if (iVar1 != 0) {
      return 0x8000000000000007;
    }
    FUN_00010d04(local_c0,0x48);
    local_c0[0] = 0x65;
    uVar2 = FUN_0000d088(param_1,0,local_c0);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar4 = 2;
    puVar5 = (ulong *)0x0;
  }
  else {
    uVar2 = FUN_0000d3a4(param_1);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c7e0(param_1,(long *)&local_28);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar4 = 4;
    puVar5 = local_108;
  }
  uVar2 = FUN_0000d088(param_1,uVar4,(uint *)puVar5);
  if ((int)uVar2 == 0) {
    return 0;
  }
  return 0x8000000000000007;
}


//==== FUNC FUN_00002988 @ 00002988

undefined8 FUN_00002988(int param_1,uint param_2)

{
  undefined8 uVar1;
  ulong uVar2;
  uint local_68 [18];
  
  if (param_1 == 0) {
    if (100 < param_2) {
      return 0x8000000000000002;
    }
    uVar1 = FUN_00010fd0(0);
    if ((int)uVar1 == 0) {
      FUN_00010d04(local_68,0x48);
      local_68[0] = param_2;
      uVar2 = FUN_0000d088(0,0,local_68);
      uVar1 = 0;
      if ((int)uVar2 != 0) {
        uVar1 = 0x8000000000000007;
      }
      FUN_00011000(0);
      return uVar1;
    }
    FUN_00003660(0x80000000,
                 (byte *)
                 "DisplayBackLightBrightnessLevelControl: Failed as concurrency is not supported!\n"
                );
  }
  return 0x8000000000000003;
}


//==== FUNC FUN_00002a24 @ 00002a24

undefined8 FUN_00002a24(int param_1,undefined4 *param_2)

{
  undefined8 uVar1;
  undefined8 local_68 [9];
  
  if (param_1 == 0) {
    FUN_00010d04(local_68,0x48);
    uVar1 = FUN_0000d2d0(0,0,local_68);
    if ((int)uVar1 == 0) {
      uVar1 = 0;
      *param_2 = (undefined4)local_68[0];
    }
    else {
      uVar1 = 0x8000000000000007;
    }
  }
  else {
    uVar1 = 0x8000000000000003;
  }
  return uVar1;
}


//==== FUNC FUN_00002a88 @ 00002a88

void FUN_00002a88(char param_1)

{
  long lVar1;
  
  if (((DAT_000d0cf0 == (undefined8 *)0x0) &&
      (lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056158,0,&DAT_000d0cf0), lVar1 != 0)) ||
     (DAT_000d0cf0 == (undefined8 *)0x0)) {
    return;
  }
  if (param_1 == '\0') {
                    /* WARNING: Could not recover jumptable at 0x00002b28. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*(code *)DAT_000d0cf0[1])(FUN_00002b2c);
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00002adc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)*DAT_000d0cf0)(FUN_00002b2c,8);
  return;
}


//==== FUNC FUN_00002b2c @ 00002b2c

long FUN_00002b2c(char param_1,int param_2,undefined8 param_3,undefined8 param_4,long param_5)

{
  bool bVar1;
  long lVar2;
  uint uVar3;
  
  if (param_1 != '\x01') {
    return -0x7ffffffffffffffd;
  }
  if (param_5 == 0) {
    return -0x7ffffffffffffffd;
  }
  if (DAT_000293f4 != param_2) {
    return -0x7ffffffffffffffd;
  }
  bVar1 = FUN_00003898((long *)(param_5 + 0x20),(long *)&DAT_00056118);
  if (!bVar1) {
    return -0x7ffffffffffffffd;
  }
  if (*(int *)(param_5 + 0x30) == 0) {
    uVar3 = 1;
  }
  else {
    if (*(int *)(param_5 + 0x30) != 1) {
      lVar2 = -0x7ffffffffffffffd;
      goto LAB_00002bc8;
    }
    uVar3 = 0;
  }
  lVar2 = FUN_00002524(2,uVar3);
  if (lVar2 == 0) {
    return 0;
  }
LAB_00002bc8:
  FUN_00003660(0x80000000,(byte *)"Display_LowPowerModeHandler: LPM state = %d Error %r\r\n");
  return lVar2;
}


//==== FUNC FUN_00002d84 @ 00002d84

undefined8 FUN_00002d84(uint param_1,uint param_2)

{
  int iVar1;
  ulong uVar2;
  undefined8 uVar3;
  uint uVar4;
  ulong *puVar5;
  undefined8 auStack_2f0 [10];
  int local_2a0 [100];
  ulong local_110 [9];
  ulong local_c8;
  uint local_c0 [2];
  undefined8 auStack_b8 [8];
  uint local_78 [2];
  undefined8 auStack_70 [8];
  
  FUN_00010d04(&local_c8,8);
  FUN_00010d04(local_110,0x48);
  local_110[0] = (ulong)(param_2 & 0xff);
  local_c8 = local_110[0];
  if ((param_2 & 0xff) == 1) {
    FUN_00010d04(local_2a0,400);
    FUN_00010d04(auStack_2f0,0x50);
    uVar2 = FUN_0000c37c(auStack_2f0,1);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c7e0(param_1,(long *)&local_c8);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c8c4(param_1,local_2a0);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    if (local_2a0[0] == 0) {
      FUN_00010d04(&local_c8,8);
      local_c8 = 0;
      FUN_0000c7e0(param_1,(long *)&local_c8);
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000d088(param_1,4,(uint *)local_110);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    FUN_00010d04(local_78,0x48);
    FUN_00010d04(local_c0,0x48);
    uVar3 = FUN_0000d2d0(param_1,3,(undefined8 *)local_c0);
    if ((int)uVar3 != 0) {
      return 0x8000000000000007;
    }
    local_78[0] = local_c0[0];
    thunk_FUN_0000398c(auStack_70,auStack_b8,0x40);
    iVar1 = FUN_0000cde8(param_1,local_78);
    if (iVar1 != 0) {
      return 0x8000000000000007;
    }
    if (param_1 != 0) {
      return 0;
    }
    FUN_00010d04(local_c0,0x48);
    local_c0[0] = 0x65;
    uVar2 = FUN_0000d088(0,0,local_c0);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar4 = 2;
    puVar5 = (ulong *)0x0;
    param_1 = 0;
  }
  else {
    uVar2 = FUN_0000d3a4(param_1);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar2 = FUN_0000c7e0(param_1,(long *)&local_c8);
    if ((int)uVar2 != 0) {
      return 0x8000000000000007;
    }
    uVar4 = 4;
    puVar5 = local_110;
  }
  uVar2 = FUN_0000d088(param_1,uVar4,(uint *)puVar5);
  if ((int)uVar2 == 0) {
    return 0;
  }
  return 0x8000000000000007;
}


//==== FUNC FUN_00002fb4 @ 00002fb4

void FUN_00002fb4(ulong param_1,long param_2,undefined *param_3,long param_4)

{
  ulong uVar1;
  
  for (uVar1 = -param_4 & param_1; uVar1 < param_1 + param_2; uVar1 = uVar1 + param_4) {
    (*(code *)param_3)(uVar1);
  }
  FUN_00003640();
  FUN_00003648();
  return;
}


//==== FUNC FUN_00003004 @ 00003004

ulong FUN_00003004(ulong param_1,long param_2)

{
  uint uVar1;
  
  uVar1 = FUN_00003518();
  FUN_00002fb4(param_1,param_2,&LAB_000035fc,(ulong)uVar1);
  return param_1;
}


//==== FUNC FUN_00003044 @ 00003044

ulong FUN_00003044(ulong param_1,long param_2)

{
  uint uVar1;
  
  uVar1 = FUN_00003518();
  FUN_00002fb4(param_1,param_2,FUN_000035f4,(ulong)uVar1);
  return param_1;
}


//==== FUNC FUN_00003084 @ 00003084

ulong FUN_00003084(ulong param_1,long param_2)

{
  uint uVar1;
  
  uVar1 = FUN_00003518();
  FUN_00002fb4(param_1,param_2,FUN_000035ec,(ulong)uVar1);
  return param_1;
}


//==== FUNC FUN_000030c4 @ 000030c4

undefined8 FUN_000030c4(void)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = FUN_00016878();
  if (lVar1 == 0) {
    return 0x8000000000000006;
  }
                    /* WARNING: Could not recover jumptable at 0x000030f4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar2 = (**(code **)(lVar1 + 0x10))("UEFI Config Lib",0,&DAT_000d0cf8);
  return uVar2;
}


//==== FUNC FUN_00003108 @ 00003108

undefined8 FUN_00003108(undefined8 param_1,undefined8 param_2)

{
  undefined8 uVar1;
  
  if (DAT_000d0cf8 == 0) {
    FUN_000030c4();
    if (DAT_000d0cf8 == 0) {
      return 0x8000000000000006;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x00003150. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d0cf8 + 8))(param_1,param_2);
  return uVar1;
}


//==== FUNC FUN_0000316c @ 0000316c

undefined8 FUN_0000316c(undefined8 param_1,undefined8 param_2)

{
  undefined8 uVar1;
  
  if (DAT_000d0cf8 == 0) {
    FUN_000030c4();
    if (DAT_000d0cf8 == 0) {
      return 0x8000000000000006;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x000031b4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d0cf8 + 0x18))(param_1,param_2);
  return uVar1;
}


//==== FUNC FUN_000031d0 @ 000031d0

ulong FUN_000031d0(undefined4 param_1,ulong param_2,ulong param_3)

{
  long lVar1;
  ulong uVar2;
  ulong uVar3;
  ulong uVar4;
  ulong local_38;
  
  if ((param_3 - 1 & param_3) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 != 0) {
    if (param_3 < 0x1001) {
      lVar1 = (**(code **)(DAT_000d0d18 + 0x28))(0,param_1,param_2,&local_38);
      if (-1 < lVar1) {
        return local_38;
      }
    }
    else {
      uVar2 = param_3 >> 0xc;
      if ((param_3 & 0xfff) != 0) {
        uVar2 = uVar2 + 1;
      }
      if (uVar2 + param_2 <= param_2) {
        FUN_00003764();
        do {
                    /* WARNING: Do nothing block with infinite loop */
        } while( true );
      }
      lVar1 = (**(code **)(DAT_000d0d18 + 0x28))(0,param_1,uVar2 + param_2,&local_38);
      if (-1 < lVar1) {
        uVar4 = local_38 + (param_3 - 1) & -param_3;
        uVar3 = uVar4 - local_38 >> 0xc;
        if ((uVar4 - local_38 & 0xfff) != 0) {
          uVar3 = uVar3 + 1;
        }
        if ((uVar3 != 0) && (lVar1 = (**(code **)(DAT_000d0d18 + 0x30))(local_38,uVar3), lVar1 < 0))
        {
          FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
          FUN_00003764();
        }
        local_38 = uVar4 + param_2 * 0x1000;
        if (uVar2 == uVar3) {
          return uVar4;
        }
        lVar1 = (**(code **)(DAT_000d0d18 + 0x30))();
        if (lVar1 < 0) {
          FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
          FUN_00003764();
          return uVar4;
        }
        return uVar4;
      }
    }
  }
  return 0;
}


//==== FUNC FUN_0000337c @ 0000337c

void FUN_0000337c(ulong param_1,ulong param_2)

{
  FUN_000031d0(4,param_1,param_2);
  return;
}


//==== FUNC FUN_00003394 @ 00003394

void FUN_00003394(ulong param_1,ulong param_2)

{
  FUN_000031d0(0,param_1,param_2);
  return;
}


//==== FUNC FUN_000033ac @ 000033ac

undefined8 FUN_000033ac(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  undefined8 local_18;
  
  lVar1 = (**(code **)(DAT_000d0d18 + 0x40))(param_1,param_2,&local_18);
  if (lVar1 < 0) {
    local_18 = 0;
  }
  return local_18;
}


//==== FUNC FUN_000033ec @ 000033ec

void FUN_000033ec(undefined8 param_1)

{
  FUN_000033ac(4,param_1);
  return;
}


//==== FUNC FUN_000033fc @ 000033fc

void FUN_000033fc(undefined8 param_1,undefined1 *param_2)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)FUN_000033ac(param_1,param_2);
  if (puVar1 == (undefined8 *)0x0) {
    return;
  }
  FUN_000038e8(puVar1,param_2);
  return;
}


//==== FUNC FUN_00003430 @ 00003430

void FUN_00003430(undefined1 *param_1)

{
  FUN_000033fc(4,param_1);
  return;
}


//==== FUNC FUN_00003440 @ 00003440

undefined8 *
FUN_00003440(undefined8 param_1,undefined1 *param_2,undefined1 *param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)FUN_000033fc(param_1,param_3);
  if ((param_4 != (undefined8 *)0x0) && (puVar1 != (undefined8 *)0x0)) {
    if (param_3 <= param_2) {
      param_2 = param_3;
    }
    FUN_0000398c(puVar1,param_4,(ulong)param_2);
    FUN_000034a0();
  }
  return puVar1;
}


//==== FUNC FUN_000034a0 @ 000034a0

ulong FUN_000034a0(void)

{
  uint uVar1;
  ulong uVar2;
  
  uVar2 = (**(code **)(DAT_000d0d18 + 0x48))();
  if ((long)uVar2 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    uVar1 = FUN_00003764();
    return (ulong)uVar1;
  }
  return uVar2;
}


//==== FUNC FUN_000034f8 @ 000034f8

void FUN_000034f8(undefined1 *param_1,undefined1 *param_2,undefined8 *param_3)

{
  FUN_00003440(4,param_1,param_2,param_3);
  return;
}


//==== FUNC FUN_00003518 @ 00003518

int FUN_00003518(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00003538();
  return 4 << (ulong)((uint)uVar1 >> 0x10 & 0xf);
}


//==== FUNC FUN_00003538 @ 00003538

undefined8 FUN_00003538(void)

{
  undefined8 uVar1;
  
  uVar1 = ctr_el0;
  return uVar1;
}


//==== FUNC FUN_00003540 @ 00003540

bool FUN_00003540(void)

{
  ulong uVar1;
  
  uVar1 = daif;
  return (uVar1 & 0x80) == 0;
}


//==== FUNC FUN_00003550 @ 00003550

ulong FUN_00003550(void)

{
  long lVar1;
  ulong uVar2;
  
  lVar1 = currentel;
  do {
  } while (8 < lVar1);
  if (lVar1 == 8) {
    uVar2 = ttbr0_el2;
  }
  else {
    if (lVar1 == 0) {
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar2 = ttbr0_el1;
  }
  InstructionSynchronizationBarrier();
  return uVar2 & 0xffffffffffff;
}


//==== FUNC FUN_00003580 @ 00003580

undefined8 FUN_00003580(void)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = currentel;
  if (lVar1 < 9) {
    if (lVar1 == 8) {
      uVar2 = tcr_el2;
    }
    else {
      if (lVar1 == 0) {
        do {
                    /* WARNING: Do nothing block with infinite loop */
        } while( true );
      }
      uVar2 = tcr_el1;
    }
  }
  else {
    uVar2 = tcr_el3;
  }
  InstructionSynchronizationBarrier();
  return uVar2;
}


//==== FUNC FUN_000035b4 @ 000035b4

void FUN_000035b4(void)

{
  long lVar1;
  
  lVar1 = currentel;
  if (lVar1 < 9) {
    if (lVar1 == 8) {
      TLBI_ALLE2();
    }
    else {
      if (lVar1 == 0) {
        do {
                    /* WARNING: Do nothing block with infinite loop */
        } while( true );
      }
      TLBI_VMALLE1IS();
    }
  }
  else {
    TLBI_ALLE3();
  }
  DataSynchronizationBarrier(3,3,0);
  InstructionSynchronizationBarrier();
  return;
}


//==== FUNC FUN_000035ec @ 000035ec

void FUN_000035ec(undefined8 param_1)

{
  DC_IVAC(param_1);
  return;
}


//==== FUNC FUN_000035f4 @ 000035f4

void FUN_000035f4(undefined8 param_1)

{
  DC_CVAC(param_1);
  return;
}


//==== FUNC FUN_00003604 @ 00003604

ulong FUN_00003604(void)

{
  long lVar1;
  ulong uVar2;
  
  lVar1 = currentel;
  if (lVar1 < 9) {
    if (lVar1 == 8) {
      uVar2 = sctlr_el2;
    }
    else {
      if (lVar1 == 0) {
        do {
                    /* WARNING: Do nothing block with infinite loop */
        } while( true );
      }
      uVar2 = sctlr_el1;
    }
  }
  else {
    uVar2 = sctlr_el3;
  }
  return uVar2 & 1;
}


//==== FUNC FUN_00003638 @ 00003638

void FUN_00003638(void)

{
  DataMemoryBarrier(3,3);
  return;
}


//==== FUNC FUN_00003640 @ 00003640

void FUN_00003640(void)

{
  DataSynchronizationBarrier(3,3,0);
  return;
}


//==== FUNC FUN_00003648 @ 00003648

void FUN_00003648(void)

{
  InstructionSynchronizationBarrier();
  return;
}


//==== FUNC FUN_00003650 @ 00003650

undefined8 FUN_00003650(void)

{
  return 1;
}


//==== FUNC FUN_00003658 @ 00003658

undefined8 FUN_00003658(void)

{
  undefined8 uVar1;
  
  uVar1 = currentel;
  return uVar1;
}


//==== FUNC FUN_00003660 @ 00003660

void FUN_00003660(ulong param_1,byte *param_2)

{
  ulong uVar1;
  long alStack_668 [128];
  char acStack_228 [512];
  long local_28;
  
  local_28 = DAT_00056000;
  if (param_2 == (byte *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if ((DAT_00029404 & param_1) != 0) {
    FUN_00014b30(acStack_228,0x200,param_2,alStack_668 + 0x80);
    if ((param_1 & 0x80000402) != 0) {
      uVar1 = FUN_000044d8(acStack_228);
      FUN_00015f2c(acStack_228,uVar1);
    }
  }
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return;
}


//==== FUNC FUN_00003764 @ 00003764

undefined4 FUN_00003764(void)

{
  char cVar1;
  undefined4 uVar2;
  ulong uVar3;
  char acStack_238 [512];
  long local_38;
  
  local_38 = DAT_00056000;
  FUN_00003f58();
  cVar1 = FUN_00003f68();
  if (cVar1 == '\0') {
    FUN_00003f78();
  }
  else {
    FUN_00003f88(0x90000002,0x3000007);
  }
  FUN_00015fec();
  FUN_00016030();
  FUN_00014b70(acStack_238,0x200,(byte *)"ASSERT %a +%d: %a\n");
  uVar3 = FUN_000044d8(acStack_238);
  FUN_00015f2c(acStack_238,uVar3);
  FUN_00015fec();
  FUN_00015f2c(&DAT_00029a5d,1);
  FUN_00015fec();
  FUN_00014a98();
  uVar2 = FUN_00003f9c();
  if (DAT_00056000 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_00003844 @ 00003844

void FUN_00003844(undefined8 *param_1,undefined8 *param_2)

{
  if (param_1 == (undefined8 *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 != (undefined8 *)0x0) {
    FUN_00003d6c(param_1,param_2,0x10);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00003898 @ 00003898

bool FUN_00003898(long *param_1,long *param_2)

{
  bool bVar1;
  
  if (param_1 == (long *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 != (long *)0x0) {
    bVar1 = FUN_00003e20(param_1,param_2);
    return bVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000038e8 @ 000038e8

void FUN_000038e8(undefined8 *param_1,undefined1 *param_2)

{
  if (param_2 == (undefined1 *)0x0) {
    return;
  }
  if (param_1 == (undefined8 *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 <= (undefined1 *)-(long)param_1) {
    FUN_00003a24(param_1,param_2);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00003948 @ 00003948

void FUN_00003948(long *param_1,ulong param_2,undefined1 param_3)

{
  if (param_2 == 0) {
    return;
  }
  if (param_2 - 1 <= ~(ulong)param_1) {
    FUN_00003a2c(param_1,param_2,param_3);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_0000398c @ 0000398c

void FUN_0000398c(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  if (param_3 != 0) {
    if (~(ulong)param_1 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (~(ulong)param_2 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_1 != param_2) {
      FUN_00003d6c(param_1,param_2,param_3);
      return;
    }
  }
  return;
}


//==== FUNC FUN_00003a24 @ 00003a24

void FUN_00003a24(undefined8 *param_1,undefined1 *param_2)

{
  undefined1 *puVar1;
  undefined8 uVar2;
  ulong uVar3;
  bool bVar4;
  uint uVar5;
  undefined1 *puVar6;
  ulong uVar7;
  ulong uVar8;
  undefined8 *puVar9;
  undefined8 *puVar10;
  ulong uVar11;
  
  puVar1 = (undefined1 *)((long)param_1 + (long)param_2);
  if (IMAGE_DOS_HEADER_00000000.e_program + 0x20 < param_2) {
    uVar8 = (ulong)param_1 & 0xfffffffffffffff0;
    param_1[1] = 0;
    *param_1 = 0;
    if (IMAGE_DOS_HEADER_00000000.e_program + 0xbf < param_2) {
      uVar2 = dczid_el0;
      if (((uint)uVar2 >> 4 & 1) == 0) {
        uVar5 = (uint)uVar2 & 0xf;
        if (uVar5 == 4) {
          *(undefined8 *)(uVar8 + 0x18) = 0;
          *(undefined8 *)(uVar8 + 0x10) = 0;
          *(undefined8 *)(uVar8 + 0x28) = 0;
          *(undefined8 *)(uVar8 + 0x20) = 0;
          *(undefined8 *)(uVar8 + 0x38) = 0;
          *(undefined8 *)(uVar8 + 0x30) = 0;
          uVar8 = (ulong)param_1 & 0xffffffffffffffc0;
          *(undefined8 *)(uVar8 + 0x48) = 0;
          *(undefined8 *)(uVar8 + 0x40) = 0;
          *(undefined8 *)(uVar8 + 0x58) = 0;
          *(undefined8 *)(uVar8 + 0x50) = 0;
          *(undefined8 *)(uVar8 + 0x68) = 0;
          *(undefined8 *)(uVar8 + 0x60) = 0;
          *(undefined8 *)(uVar8 + 0x78) = 0;
          *(undefined8 *)(uVar8 + 0x70) = 0;
          puVar6 = puVar1 + (-0x100 - uVar8);
          puVar10 = (undefined8 *)(uVar8 + 0x80);
          do {
            puVar9 = puVar10;
            DC_ZVA(puVar9);
            bVar4 = (undefined1 *)0x3f < puVar6;
            puVar6 = puVar6 + -0x40;
            puVar10 = puVar9 + 8;
          } while (bVar4 && puVar6 != (undefined1 *)0x0);
          puVar9[9] = 0;
          puVar9[8] = 0;
          puVar9[0xb] = 0;
          puVar9[10] = 0;
          puVar9[0xd] = 0;
          puVar9[0xc] = 0;
          puVar9[0xf] = 0;
          puVar9[0xe] = 0;
          *(undefined8 *)(puVar1 + -0x38) = 0;
          *(undefined8 *)(puVar1 + -0x40) = 0;
          *(undefined8 *)(puVar1 + -0x28) = 0;
          *(undefined8 *)(puVar1 + -0x30) = 0;
          *(undefined8 *)(puVar1 + -0x18) = 0;
          *(undefined8 *)(puVar1 + -0x20) = 0;
          *(undefined8 *)(puVar1 + -8) = 0;
          *(undefined8 *)(puVar1 + -0x10) = 0;
          return;
        }
        if (uVar5 == 5) {
          *(undefined8 *)(uVar8 + 0x18) = 0;
          *(undefined8 *)(uVar8 + 0x10) = 0;
          *(undefined8 *)(uVar8 + 0x28) = 0;
          *(undefined8 *)(uVar8 + 0x20) = 0;
          *(undefined8 *)(uVar8 + 0x38) = 0;
          *(undefined8 *)(uVar8 + 0x30) = 0;
          *(undefined8 *)(uVar8 + 0x48) = 0;
          *(undefined8 *)(uVar8 + 0x40) = 0;
          *(undefined8 *)(uVar8 + 0x58) = 0;
          *(undefined8 *)(uVar8 + 0x50) = 0;
          *(undefined8 *)(uVar8 + 0x68) = 0;
          *(undefined8 *)(uVar8 + 0x60) = 0;
          *(undefined8 *)(uVar8 + 0x78) = 0;
          *(undefined8 *)(uVar8 + 0x70) = 0;
          uVar8 = (ulong)param_1 & 0xffffffffffffff80;
          puVar6 = puVar1 + (-0x100 - uVar8);
          do {
            uVar8 = uVar8 + 0x80;
            DC_ZVA(uVar8);
            bVar4 = (undefined1 *)0x7f < puVar6;
            puVar6 = puVar6 + -0x80;
          } while (bVar4 && puVar6 != (undefined1 *)0x0);
          *(undefined8 *)(puVar1 + -0x78) = 0;
          *(undefined8 *)(puVar1 + -0x80) = 0;
          *(undefined8 *)(puVar1 + -0x68) = 0;
          *(undefined8 *)(puVar1 + -0x70) = 0;
          *(undefined8 *)(puVar1 + -0x58) = 0;
          *(undefined8 *)(puVar1 + -0x60) = 0;
          *(undefined8 *)(puVar1 + -0x48) = 0;
          *(undefined8 *)(puVar1 + -0x50) = 0;
          *(undefined8 *)(puVar1 + -0x38) = 0;
          *(undefined8 *)(puVar1 + -0x40) = 0;
          *(undefined8 *)(puVar1 + -0x28) = 0;
          *(undefined8 *)(puVar1 + -0x30) = 0;
          *(undefined8 *)(puVar1 + -0x18) = 0;
          *(undefined8 *)(puVar1 + -0x20) = 0;
          *(undefined8 *)(puVar1 + -8) = 0;
          *(undefined8 *)(puVar1 + -0x10) = 0;
          return;
        }
        uVar11 = (ulong)(uint)(4 << (ulong)uVar5);
        if ((undefined1 *)(uVar11 + 0x40) <= param_2) {
          uVar7 = (uVar8 + uVar11) - (long)(uVar8 + 0x10);
          puVar10 = (undefined8 *)(uVar8 + uVar11 & (uVar11 - 1 ^ 0xffffffffffffffff));
          puVar9 = (undefined8 *)(uVar8 + 0x10);
          if (uVar7 != 0) {
            do {
              puVar9[1] = 0;
              *puVar9 = 0;
              puVar9[3] = 0;
              puVar9[2] = 0;
              puVar9[5] = 0;
              puVar9[4] = 0;
              puVar9[7] = 0;
              puVar9[6] = 0;
              bVar4 = 0x3f < uVar7;
              uVar7 = uVar7 - 0x40;
              puVar9 = puVar9 + 8;
            } while (bVar4 && uVar7 != 0);
          }
          uVar8 = ((long)puVar1 - (long)puVar10) - uVar11;
          uVar7 = (long)puVar1 - (long)puVar10;
          while (uVar3 = uVar8, uVar11 <= uVar7) {
            DC_ZVA(puVar10);
            puVar10 = (undefined8 *)((long)puVar10 + uVar11);
            uVar8 = uVar3 - uVar11;
            uVar7 = uVar3;
          }
          puVar6 = (undefined1 *)(uVar3 + uVar11);
          goto LAB_00003adc;
        }
      }
    }
    puVar6 = puVar1 + (-0x50 - uVar8);
    puVar9 = (undefined8 *)(uVar8 + 0x10);
    do {
      puVar10 = puVar9 + 8;
      puVar9[1] = 0;
      *puVar9 = 0;
      puVar9[3] = 0;
      puVar9[2] = 0;
      puVar9[5] = 0;
      puVar9[4] = 0;
      puVar9[7] = 0;
      puVar9[6] = 0;
LAB_00003adc:
      bVar4 = (undefined1 *)0x3f < puVar6;
      puVar6 = puVar6 + -0x40;
      puVar9 = puVar10;
    } while (bVar4 && puVar6 != (undefined1 *)0x0);
    *(undefined8 *)(puVar1 + -0x38) = 0;
    *(undefined8 *)(puVar1 + -0x40) = 0;
    *(undefined8 *)(puVar1 + -0x28) = 0;
    *(undefined8 *)(puVar1 + -0x30) = 0;
    *(undefined8 *)(puVar1 + -0x18) = 0;
    *(undefined8 *)(puVar1 + -0x20) = 0;
    *(undefined8 *)(puVar1 + -8) = 0;
    *(undefined8 *)(puVar1 + -0x10) = 0;
    return;
  }
  uVar5 = (uint)param_2;
  if ((undefined1 *)((long)&IMAGE_DOS_HEADER_00000000.e_ss + 1) < param_2) {
    param_1[1] = 0;
    *param_1 = 0;
    if ((uVar5 >> 6 & 1) != 0) {
      param_1[3] = 0;
      param_1[2] = 0;
      param_1[5] = 0;
      param_1[4] = 0;
      param_1[7] = 0;
      param_1[6] = 0;
      *(undefined8 *)(puVar1 + -0x18) = 0;
      *(undefined8 *)(puVar1 + -0x20) = 0;
      *(undefined8 *)(puVar1 + -8) = 0;
      *(undefined8 *)(puVar1 + -0x10) = 0;
      return;
    }
    *(undefined8 *)(puVar1 + -8) = 0;
    *(undefined8 *)(puVar1 + -0x10) = 0;
    if ((uVar5 >> 5 & 1) != 0) {
      param_1[3] = 0;
      param_1[2] = 0;
      *(undefined8 *)(puVar1 + -0x18) = 0;
      *(undefined8 *)(puVar1 + -0x20) = 0;
    }
    return;
  }
  if ((uVar5 >> 3 & 1) != 0) {
    *param_1 = 0;
    *(undefined8 *)(puVar1 + -8) = 0;
    return;
  }
  if ((uVar5 >> 2 & 1) != 0) {
    *(undefined4 *)param_1 = 0;
    *(undefined4 *)(puVar1 + -4) = 0;
    return;
  }
  if ((param_2 != (undefined1 *)0x0) && (*(undefined1 *)param_1 = 0, (uVar5 >> 1 & 1) != 0)) {
    *(undefined2 *)(puVar1 + -2) = 0;
  }
  return;
}


//==== FUNC FUN_00003a2c @ 00003a2c

void FUN_00003a2c(long *param_1,ulong param_2,undefined1 param_3)

{
  undefined8 uVar1;
  long lVar2;
  undefined4 uVar3;
  bool bVar4;
  uint uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  ulong uVar9;
  undefined8 *puVar10;
  undefined8 *puVar11;
  
  uVar3 = CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)));
  lVar2 = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,uVar3))));
  if (0x60 < param_2) {
    uVar8 = (ulong)param_1 & 0xfffffffffffffff0;
    param_1[1] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
    *param_1 = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    if (0xff < param_2 && lVar2 == 0) {
      uVar1 = dczid_el0;
      if (((uint)uVar1 >> 4 & 1) == 0) {
        uVar5 = (uint)uVar1 & 0xf;
        if (uVar5 == 4) {
          *(ulong *)(uVar8 + 0x18) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x10) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x28) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x20) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x38) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x30) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          uVar9 = (ulong)param_1 & 0xffffffffffffffc0;
          *(ulong *)(uVar9 + 0x48) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x40) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x58) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x50) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x68) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x60) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x78) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar9 + 0x70) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          uVar8 = (long)param_1 + (param_2 - uVar9) + -0x100;
          puVar11 = (undefined8 *)(uVar9 + 0x80);
          do {
            puVar10 = puVar11;
            DC_ZVA(puVar10);
            bVar4 = 0x3f < uVar8;
            uVar8 = uVar8 - 0x40;
            puVar11 = puVar10 + 8;
          } while (bVar4 && uVar8 != 0);
          puVar10[9] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
          puVar10[8] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
          puVar10[0xb] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
          puVar10[10] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13
                                                  (param_3,CONCAT12(param_3,CONCAT11(param_3,param_3
                                                                                    )))))));
          puVar10[0xd] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
          puVar10[0xc] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
          puVar10[0xf] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
          puVar10[0xe] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x38)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x40)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x28)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x30)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x18)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x20)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 8)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x10)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          return;
        }
        if (uVar5 == 5) {
          *(ulong *)(uVar8 + 0x18) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x10) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x28) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x20) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x38) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x30) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x48) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x40) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x58) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x50) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x68) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x60) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x78) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)(uVar8 + 0x70) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          uVar9 = (ulong)param_1 & 0xffffffffffffff80;
          uVar8 = (long)param_1 + (param_2 - uVar9) + -0x100;
          do {
            uVar9 = uVar9 + 0x80;
            DC_ZVA(uVar9);
            bVar4 = 0x7f < uVar8;
            uVar8 = uVar8 - 0x80;
          } while (bVar4 && uVar8 != 0);
          *(ulong *)((long)param_1 + (param_2 - 0x78)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x80)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x68)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x70)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x58)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x60)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x48)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x50)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x38)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x40)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x28)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x30)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x18)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x20)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 8)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          *(ulong *)((long)param_1 + (param_2 - 0x10)) =
               CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
          return;
        }
        uVar9 = (ulong)(uint)(4 << (ulong)uVar5);
        if (uVar9 + 0x40 <= param_2) {
          uVar7 = (uVar8 + uVar9) - (long)(uVar8 + 0x10);
          puVar11 = (undefined8 *)(uVar8 + uVar9 & (uVar9 - 1 ^ 0xffffffffffffffff));
          puVar10 = (undefined8 *)(uVar8 + 0x10);
          if (uVar7 != 0) {
            do {
              puVar10[1] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              *puVar10 = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[3] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[2] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[5] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[4] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[7] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              puVar10[6] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,
                                                  CONCAT13(param_3,CONCAT12(param_3,CONCAT11(param_3
                                                  ,param_3)))))));
              bVar4 = 0x3f < uVar7;
              uVar7 = uVar7 - 0x40;
              puVar10 = puVar10 + 8;
            } while (bVar4 && uVar7 != 0);
          }
          uVar7 = (long)param_1 + (param_2 - (long)puVar11);
          uVar8 = uVar7 - uVar9;
          while (uVar6 = uVar8, uVar9 <= uVar7) {
            DC_ZVA(puVar11);
            puVar11 = (undefined8 *)((long)puVar11 + uVar9);
            uVar8 = uVar6 - uVar9;
            uVar7 = uVar6;
          }
          uVar6 = uVar6 + uVar9;
          goto LAB_00003adc;
        }
      }
    }
    uVar6 = (long)param_1 + (param_2 - uVar8) + -0x50;
    puVar10 = (undefined8 *)(uVar8 + 0x10);
    do {
      puVar11 = puVar10 + 8;
      puVar10[1] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      *puVar10 = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[3] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[2] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[5] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[4] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[7] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      puVar10[6] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
LAB_00003adc:
      bVar4 = 0x3f < uVar6;
      uVar6 = uVar6 - 0x40;
      puVar10 = puVar11;
    } while (bVar4 && uVar6 != 0);
    *(ulong *)((long)param_1 + (param_2 - 0x38)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x40)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x28)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x30)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x18)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x20)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 8)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x10)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    return;
  }
  uVar5 = (uint)param_2;
  if (0xf < param_2) {
    param_1[1] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
    *param_1 = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    if ((uVar5 >> 6 & 1) != 0) {
      param_1[3] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[2] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[5] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[4] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[7] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[6] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      *(ulong *)((long)param_1 + (param_2 - 0x18)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
      *(ulong *)((long)param_1 + (param_2 - 0x20)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
      *(ulong *)((long)param_1 + (param_2 - 8)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
      *(ulong *)((long)param_1 + (param_2 - 0x10)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
      return;
    }
    *(ulong *)((long)param_1 + (param_2 - 8)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    *(ulong *)((long)param_1 + (param_2 - 0x10)) =
         CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    if ((uVar5 >> 5 & 1) != 0) {
      param_1[3] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      param_1[2] = CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(
                                                  param_3,CONCAT12(param_3,CONCAT11(param_3,param_3)
                                                                  ))))));
      *(ulong *)((long)param_1 + (param_2 - 0x18)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
      *(ulong *)((long)param_1 + (param_2 - 0x20)) =
           CONCAT17(param_3,CONCAT16(param_3,CONCAT15(param_3,CONCAT14(param_3,CONCAT13(param_3,
                                                  CONCAT12(param_3,CONCAT11(param_3,param_3)))))));
    }
    return;
  }
  if ((uVar5 >> 3 & 1) != 0) {
    *param_1 = lVar2;
    *(long *)((long)param_1 + (param_2 - 8)) = lVar2;
    return;
  }
  if ((uVar5 >> 2 & 1) != 0) {
    *(undefined4 *)param_1 = uVar3;
    *(undefined4 *)((long)param_1 + (param_2 - 4)) = uVar3;
    return;
  }
  if ((param_2 != 0) && (*(undefined1 *)param_1 = param_3, (uVar5 >> 1 & 1) != 0)) {
    *(ushort *)((long)param_1 + (param_2 - 2)) = CONCAT11(param_3,param_3);
  }
  return;
}


//==== FUNC FUN_00003d6c @ 00003d6c

void FUN_00003d6c(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined4 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  long lVar8;
  bool bVar9;
  ulong uVar10;
  undefined8 *puVar11;
  ulong uVar12;
  undefined8 *puVar13;
  undefined8 *puVar14;
  undefined8 uVar15;
  undefined8 uVar16;
  undefined8 uVar17;
  uint uVar18;
  undefined8 uVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  undefined8 uVar22;
  undefined8 uVar23;
  
  if (0x60 < param_3 && (ulong)((long)param_1 - (long)param_2) < param_3) {
    if (param_1 != param_2) {
      uVar10 = (long)param_1 + param_3;
      uVar12 = uVar10 & 0xf;
      uVar17 = *(undefined8 *)((long)param_2 + (param_3 - 8));
      lVar8 = param_3 - uVar12;
      uVar15 = *(undefined8 *)((long)param_2 + lVar8 + -0x10);
      uVar16 = *(undefined8 *)((long)param_2 + lVar8 + -8);
      *(undefined8 *)(uVar10 - 0x10) = *(undefined8 *)((long)param_2 + (param_3 - 0x10));
      *(undefined8 *)(uVar10 - 8) = uVar17;
      uVar17 = *(undefined8 *)((long)param_2 + lVar8 + -0x20);
      uVar19 = *(undefined8 *)((long)param_2 + lVar8 + -0x18);
      uVar20 = *(undefined8 *)((long)param_2 + lVar8 + -0x30);
      uVar21 = *(undefined8 *)((long)param_2 + lVar8 + -0x28);
      puVar13 = (undefined8 *)((long)param_2 + lVar8 + -0x40);
      uVar22 = *puVar13;
      uVar23 = *(undefined8 *)((long)param_2 + lVar8 + -0x38);
      puVar14 = (undefined8 *)(uVar10 - uVar12);
      uVar10 = (param_3 - uVar12) - 0x80;
      puVar11 = puVar14;
      if (0x7f < param_3 - uVar12 && uVar10 != 0) {
        do {
          puVar11[-2] = uVar15;
          puVar11[-1] = uVar16;
          uVar15 = puVar13[-2];
          uVar16 = puVar13[-1];
          puVar11[-4] = uVar17;
          puVar11[-3] = uVar19;
          uVar17 = puVar13[-4];
          uVar19 = puVar13[-3];
          puVar11[-6] = uVar20;
          puVar11[-5] = uVar21;
          uVar20 = puVar13[-6];
          uVar21 = puVar13[-5];
          puVar14 = puVar11 + -8;
          *puVar14 = uVar22;
          puVar11[-7] = uVar23;
          uVar22 = puVar13[-8];
          uVar23 = puVar13[-7];
          bVar9 = 0x3f < uVar10;
          uVar10 = uVar10 - 0x40;
          puVar13 = puVar13 + -8;
          puVar11 = puVar14;
        } while (bVar9 && uVar10 != 0);
      }
      uVar1 = param_2[6];
      uVar4 = param_2[7];
      puVar14[-2] = uVar15;
      puVar14[-1] = uVar16;
      uVar15 = param_2[4];
      uVar16 = param_2[5];
      puVar14[-4] = uVar17;
      puVar14[-3] = uVar19;
      uVar17 = param_2[2];
      uVar19 = param_2[3];
      puVar14[-6] = uVar20;
      puVar14[-5] = uVar21;
      uVar20 = *param_2;
      uVar21 = param_2[1];
      puVar14[-8] = uVar22;
      puVar14[-7] = uVar23;
      param_1[6] = uVar1;
      param_1[7] = uVar4;
      param_1[4] = uVar15;
      param_1[5] = uVar16;
      param_1[2] = uVar17;
      param_1[3] = uVar19;
      *param_1 = uVar20;
      param_1[1] = uVar21;
    }
    return;
  }
  Hint_Prefetch(param_2,0,0,0);
  if (param_3 < 0x11) {
    if (7 < param_3) {
      uVar15 = *(undefined8 *)((long)param_2 + (param_3 - 8));
      *param_1 = *param_2;
      *(undefined8 *)((long)param_1 + (param_3 - 8)) = uVar15;
      return;
    }
    if (((uint)param_3 >> 2 & 1) != 0) {
      uVar5 = *(undefined4 *)((long)param_2 + (param_3 - 4));
      *(undefined4 *)param_1 = *(undefined4 *)param_2;
      *(undefined4 *)((long)param_1 + (param_3 - 4)) = uVar5;
      return;
    }
    if (param_3 != 0) {
      uVar7 = *(undefined1 *)((long)param_2 + (param_3 - 1));
      uVar6 = *(undefined1 *)((long)param_2 + (param_3 >> 1));
      *(undefined1 *)param_1 = *(undefined1 *)param_2;
      *(undefined1 *)((long)param_1 + (param_3 >> 1)) = uVar6;
      *(undefined1 *)((long)param_1 + (param_3 - 1)) = uVar7;
    }
    return;
  }
  if (0x60 < param_3) {
    uVar12 = (ulong)param_1 & 0xf;
    puVar14 = (undefined8 *)((ulong)param_1 & 0xfffffffffffffff0);
    uVar17 = param_2[1];
    uVar15 = *(undefined8 *)((long)param_2 + (0x10 - uVar12));
    uVar16 = *(undefined8 *)((long)param_2 + (0x18 - uVar12));
    *param_1 = *param_2;
    param_1[1] = uVar17;
    uVar17 = *(undefined8 *)((long)param_2 + (0x20 - uVar12));
    uVar19 = *(undefined8 *)((long)param_2 + (0x28 - uVar12));
    uVar20 = *(undefined8 *)((long)param_2 + (0x30 - uVar12));
    uVar21 = *(undefined8 *)((long)param_2 + (0x38 - uVar12));
    puVar13 = (undefined8 *)((long)param_2 + (0x40 - uVar12));
    uVar22 = *puVar13;
    uVar23 = *(undefined8 *)((long)param_2 + (0x48 - uVar12));
    uVar10 = (param_3 + uVar12) - 0x90;
    puVar11 = puVar14;
    if (0x8f < param_3 + uVar12 && uVar10 != 0) {
      do {
        puVar11[2] = uVar15;
        puVar11[3] = uVar16;
        uVar15 = puVar13[2];
        uVar16 = puVar13[3];
        puVar11[4] = uVar17;
        puVar11[5] = uVar19;
        uVar17 = puVar13[4];
        uVar19 = puVar13[5];
        puVar11[6] = uVar20;
        puVar11[7] = uVar21;
        uVar20 = puVar13[6];
        uVar21 = puVar13[7];
        puVar14 = puVar11 + 8;
        *puVar14 = uVar22;
        puVar11[9] = uVar23;
        uVar22 = puVar13[8];
        uVar23 = puVar13[9];
        bVar9 = 0x3f < uVar10;
        uVar10 = uVar10 - 0x40;
        puVar13 = puVar13 + 8;
        puVar11 = puVar14;
      } while (bVar9 && uVar10 != 0);
    }
    uVar1 = *(undefined8 *)((long)param_2 + (param_3 - 0x40));
    uVar4 = *(undefined8 *)((long)param_2 + (param_3 - 0x38));
    puVar14[2] = uVar15;
    puVar14[3] = uVar16;
    uVar15 = *(undefined8 *)((long)param_2 + (param_3 - 0x30));
    uVar16 = *(undefined8 *)((long)param_2 + (param_3 - 0x28));
    puVar14[4] = uVar17;
    puVar14[5] = uVar19;
    uVar17 = *(undefined8 *)((long)param_2 + (param_3 - 0x20));
    uVar19 = *(undefined8 *)((long)param_2 + (param_3 - 0x18));
    puVar14[6] = uVar20;
    puVar14[7] = uVar21;
    uVar20 = *(undefined8 *)((long)param_2 + (param_3 - 0x10));
    uVar21 = *(undefined8 *)((long)param_2 + (param_3 - 8));
    puVar14[8] = uVar22;
    puVar14[9] = uVar23;
    *(undefined8 *)((long)param_1 + (param_3 - 0x40)) = uVar1;
    *(undefined8 *)((long)param_1 + (param_3 - 0x38)) = uVar4;
    *(undefined8 *)((long)param_1 + (param_3 - 0x30)) = uVar15;
    *(undefined8 *)((long)param_1 + (param_3 - 0x28)) = uVar16;
    *(undefined8 *)((long)param_1 + (param_3 - 0x20)) = uVar17;
    *(undefined8 *)((long)param_1 + (param_3 - 0x18)) = uVar19;
    *(undefined8 *)((long)param_1 + (param_3 - 0x10)) = uVar20;
    *(undefined8 *)((long)param_1 + (param_3 - 8)) = uVar21;
    return;
  }
  uVar18 = (uint)param_3 - 1;
  uVar15 = *param_2;
  uVar17 = param_2[1];
  if ((uVar18 >> 6 & 1) != 0) {
    uVar20 = param_2[2];
    uVar23 = param_2[3];
    uVar22 = param_2[4];
    uVar1 = param_2[5];
    uVar16 = param_2[6];
    uVar4 = param_2[7];
    uVar19 = *(undefined8 *)((long)param_2 + (param_3 - 0x20));
    uVar2 = *(undefined8 *)((long)param_2 + (param_3 - 0x18));
    uVar21 = *(undefined8 *)((long)param_2 + (param_3 - 0x10));
    uVar3 = *(undefined8 *)((long)param_2 + (param_3 - 8));
    *param_1 = uVar15;
    param_1[1] = uVar17;
    param_1[2] = uVar20;
    param_1[3] = uVar23;
    param_1[4] = uVar22;
    param_1[5] = uVar1;
    param_1[6] = uVar16;
    param_1[7] = uVar4;
    *(undefined8 *)((long)param_1 + (param_3 - 0x20)) = uVar19;
    *(undefined8 *)((long)param_1 + (param_3 - 0x18)) = uVar2;
    *(undefined8 *)((long)param_1 + (param_3 - 0x10)) = uVar21;
    *(undefined8 *)((long)param_1 + (param_3 - 8)) = uVar3;
    return;
  }
  uVar20 = *(undefined8 *)((long)param_2 + (param_3 - 0x10));
  uVar22 = *(undefined8 *)((long)param_2 + (param_3 - 8));
  if ((uVar18 >> 5 & 1) != 0) {
    uVar19 = param_2[3];
    uVar16 = *(undefined8 *)((long)param_2 + (param_3 - 0x20));
    uVar21 = *(undefined8 *)((long)param_2 + (param_3 - 0x18));
    param_1[2] = param_2[2];
    param_1[3] = uVar19;
    *(undefined8 *)((long)param_1 + (param_3 - 0x20)) = uVar16;
    *(undefined8 *)((long)param_1 + (param_3 - 0x18)) = uVar21;
  }
  *param_1 = uVar15;
  param_1[1] = uVar17;
  *(undefined8 *)((long)param_1 + (param_3 - 0x10)) = uVar20;
  *(undefined8 *)((long)param_1 + (param_3 - 8)) = uVar22;
  return;
}


//==== FUNC FUN_00003e20 @ 00003e20

bool FUN_00003e20(long *param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  
  lVar2 = 0;
  lVar1 = 0;
  if (param_2 != (long *)0x0) {
    lVar1 = *param_2;
    lVar2 = param_2[1];
  }
  return lVar1 == *param_1 && lVar2 == param_1[1];
}


//==== FUNC FUN_00003e40 @ 00003e40

void FUN_00003e40(void)

{
  long lVar1;
  
  if ((((DAT_000d0d00 == 0) && (DAT_000d0d18 != 0)) &&
      (*(code **)(DAT_000d0d18 + 0x140) != (code *)0x0)) &&
     (lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000561f8,0,&DAT_000d0d00), lVar1 < 0)) {
    DAT_000d0d00 = 0;
  }
  return;
}


//==== FUNC FUN_00003e9c @ 00003e9c

undefined8
FUN_00003e9c(uint param_1,undefined4 param_2,undefined4 param_3,undefined8 param_4,
            undefined8 param_5)

{
  uint uVar1;
  char cVar2;
  undefined8 uVar3;
  
  uVar1 = param_1 & 0xff;
  if ((((uVar1 == 1) && ((DAT_00029408 & 1) != 0)) ||
      ((cVar2 = FUN_00003f68(), uVar1 == 2 && (cVar2 != '\0')))) ||
     ((cVar2 = FUN_00003f78(), uVar1 == 3 && (cVar2 != '\0')))) {
    FUN_00003e40();
    if (DAT_000d0d00 != (undefined8 *)0x0) {
                    /* WARNING: Could not recover jumptable at 0x00003f3c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      uVar3 = (*(code *)*DAT_000d0d00)(param_1,param_2,param_3,param_4,param_5);
      return uVar3;
    }
  }
  return 0x8000000000000003;
}


//==== FUNC FUN_00003f58 @ 00003f58

ulong FUN_00003f58(void)

{
  return (ulong)(DAT_00029408 & 1);
}


//==== FUNC FUN_00003f68 @ 00003f68

byte FUN_00003f68(void)

{
  return DAT_00029408 >> 1 & 1;
}


//==== FUNC FUN_00003f78 @ 00003f78

byte FUN_00003f78(void)

{
  return DAT_00029408 >> 2 & 1;
}


//==== FUNC FUN_00003f88 @ 00003f88

void FUN_00003f88(uint param_1,undefined4 param_2)

{
  FUN_00003e9c(param_1,param_2,0,&DAT_00056018,0);
  return;
}


//==== FUNC FUN_00003f9c @ 00003f9c

/* WARNING: Removing unreachable block (ram,0x00003fb8) */

undefined4 FUN_00003f9c(void)

{
  FUN_00014a98();
  do {
  } while( true );
}


//==== FUNC FUN_00003fc4 @ 00003fc4

ulong FUN_00003fc4(short *param_1)

{
  ulong uVar1;
  
  if (param_1 == (short *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (((ulong)param_1 & 1) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = 0;
  while( true ) {
    if (*param_1 == 0) {
      return uVar1;
    }
    if ((DAT_00029400 != 0) && (DAT_00029400 <= uVar1)) break;
    param_1 = param_1 + 1;
    uVar1 = uVar1 + 1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00004060 @ 00004060

long FUN_00004060(short *param_1)

{
  ulong uVar1;
  
  uVar1 = FUN_00003fc4(param_1);
  return uVar1 * 2 + 2;
}


//==== FUNC FUN_0000407c @ 0000407c

long FUN_0000407c(ushort *param_1,ushort *param_2)

{
  ushort uVar1;
  long lVar2;
  
  lVar2 = FUN_00004060((short *)param_1);
  if (lVar2 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar2 = FUN_00004060((short *)param_2);
  if (lVar2 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  while( true ) {
    uVar1 = *param_1;
    if ((uVar1 == 0) || (uVar1 != *param_2)) break;
    param_1 = param_1 + 1;
    param_2 = param_2 + 1;
  }
  return (ulong)uVar1 - (ulong)*param_2;
}


//==== FUNC FUN_00004108 @ 00004108

long FUN_00004108(ushort *param_1,ushort *param_2,ulong param_3)

{
  ushort uVar1;
  ushort uVar2;
  long lVar3;
  
  if (param_3 == 0) {
    lVar3 = 0;
  }
  else {
    lVar3 = FUN_00004060((short *)param_1);
    if (lVar3 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    lVar3 = FUN_00004060((short *)param_2);
    if (lVar3 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if ((DAT_00029400 != 0) && (DAT_00029400 < param_3)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    while( true ) {
      uVar1 = *param_1;
      uVar2 = *param_2;
      if (((uVar1 == 0) || (uVar2 == 0)) || (param_3 < 2 || uVar1 != uVar2)) break;
      param_1 = param_1 + 1;
      param_2 = param_2 + 1;
      param_3 = param_3 - 1;
    }
    lVar3 = (ulong)uVar1 - (ulong)uVar2;
  }
  return lVar3;
}


//==== FUNC FUN_000041ec @ 000041ec

int FUN_000041ec(int param_1)

{
  int iVar1;
  
  iVar1 = param_1 + 0xffe0;
  if (0x19 < (param_1 - 0x61U & 0xffff)) {
    iVar1 = param_1;
  }
  return iVar1;
}


//==== FUNC FUN_00004208 @ 00004208

long FUN_00004208(uint param_1)

{
  long lVar1;
  
  if ((param_1 - 0x30 & 0xffff) < 10) {
    lVar1 = -0x30;
  }
  else {
    param_1 = FUN_000041ec(param_1);
    lVar1 = -0x37;
  }
  return lVar1 + (ulong)(param_1 & 0xffff);
}


//==== FUNC FUN_00004240 @ 00004240

bool FUN_00004240(ushort param_1)

{
  if ((ushort)(param_1 - 0x30) < 10) {
    return true;
  }
  return (ushort)((param_1 & 0xffdf) - 0x41) < 6;
}


//==== FUNC FUN_00004274 @ 00004274

bool FUN_00004274(char param_1)

{
  return (byte)(param_1 - 0x30U) < 10;
}


//==== FUNC FUN_00004288 @ 00004288

bool FUN_00004288(byte param_1)

{
  if ((byte)(param_1 - 0x30) < 10) {
    return true;
  }
  return (byte)((param_1 & 0xdf) + 0xbf) < 6;
}


//==== FUNC FUN_000042bc @ 000042bc

char * FUN_000042bc(ushort *param_1,char *param_2)

{
  ushort uVar1;
  long lVar2;
  ulong uVar3;
  char *pcVar4;
  
  if (param_2 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar2 = FUN_00004060((short *)param_1);
  if (lVar2 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar3 = FUN_00004060((short *)param_1);
  if ((ulong)((long)param_2 - (long)param_1) < uVar3) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar3 = FUN_00003fc4((short *)param_1);
  if ((ulong)((long)param_1 - (long)param_2) <= uVar3) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  pcVar4 = param_2;
  while( true ) {
    uVar1 = *param_1;
    if (uVar1 == 0) break;
    if (0xff < uVar1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    param_1 = param_1 + 1;
    *pcVar4 = (char)uVar1;
    pcVar4 = pcVar4 + 1;
  }
  *pcVar4 = '\0';
  lVar2 = FUN_000043f8(param_2);
  if (lVar2 != 0) {
    return param_2;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000043f8 @ 000043f8

long FUN_000043f8(char *param_1)

{
  ulong uVar1;
  
  uVar1 = FUN_000044d8(param_1);
  return uVar1 + 1;
}


//==== FUNC FUN_00004410 @ 00004410

char * FUN_00004410(char *param_1,char *param_2)

{
  ulong uVar1;
  char *pcVar2;
  
  if (param_1 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = FUN_000044d8(param_2);
  if ((ulong)((long)param_1 - (long)param_2) <= uVar1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = FUN_000044d8(param_2);
  if ((ulong)((long)param_2 - (long)param_1) <= uVar1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  pcVar2 = param_1;
  for (; *param_2 != '\0'; param_2 = param_2 + 1) {
    *pcVar2 = *param_2;
    pcVar2 = pcVar2 + 1;
  }
  *pcVar2 = '\0';
  return param_1;
}


//==== FUNC FUN_000044d8 @ 000044d8

ulong FUN_000044d8(char *param_1)

{
  ulong uVar1;
  
  if (param_1 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = 0;
  while( true ) {
    if (*param_1 == '\0') {
      return uVar1;
    }
    if ((DAT_000293fc != 0) && (DAT_000293fc <= uVar1)) break;
    param_1 = param_1 + 1;
    uVar1 = uVar1 + 1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00004554 @ 00004554

char * FUN_00004554(char *param_1,char *param_2,char *param_3)

{
  ulong uVar1;
  char *pcVar2;
  
  if (param_3 != (char *)0x0) {
    if (param_1 == (char *)0x0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar1 = FUN_000044d8(param_2);
    if ((ulong)((long)param_1 - (long)param_2) <= uVar1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_2 + -(long)param_1 < param_3) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    pcVar2 = param_1;
    if ((DAT_000293fc != 0) && ((char *)(ulong)DAT_000293fc < param_3)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    for (; (param_3 != (char *)0x0 && (*param_2 != '\0')); param_2 = param_2 + 1) {
      *pcVar2 = *param_2;
      param_3 = param_3 + -1;
      pcVar2 = pcVar2 + 1;
    }
    FUN_000038e8((undefined8 *)pcVar2,param_3);
  }
  return param_1;
}


//==== FUNC FUN_0000465c @ 0000465c

uint FUN_0000465c(byte param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = (uint)param_1;
  uVar1 = uVar2 + 0xe0;
  if (0x19 < (uVar2 - 0x61 & 0xff)) {
    uVar1 = uVar2;
  }
  return uVar1;
}


//==== FUNC FUN_00004678 @ 00004678

long FUN_00004678(uint param_1)

{
  long lVar1;
  
  if (((param_1 & 0xff) - 0x30 & 0xffff) < 10) {
    lVar1 = -0x30;
  }
  else {
    param_1 = FUN_0000465c((byte)param_1);
    lVar1 = -0x37;
  }
  return lVar1 + (ulong)(param_1 & 0xff);
}


//==== FUNC FUN_000046b4 @ 000046b4

long FUN_000046b4(byte *param_1,byte *param_2,ulong param_3)

{
  byte bVar1;
  byte bVar2;
  long lVar3;
  
  if (param_3 == 0) {
    lVar3 = 0;
  }
  else {
    lVar3 = FUN_000043f8((char *)param_1);
    if (lVar3 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    lVar3 = FUN_000043f8((char *)param_2);
    if (lVar3 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if ((DAT_000293fc != 0) && (DAT_000293fc < param_3)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    while( true ) {
      bVar1 = *param_1;
      bVar2 = *param_2;
      if (((bVar1 == 0) || (bVar2 == 0)) || (param_3 < 2 || bVar1 != bVar2)) break;
      param_1 = param_1 + 1;
      param_2 = param_2 + 1;
      param_3 = param_3 - 1;
    }
    lVar3 = (ulong)bVar1 - (ulong)bVar2;
  }
  return lVar3;
}


//==== FUNC FUN_00004798 @ 00004798

char * FUN_00004798(char *param_1,char *param_2)

{
  ulong uVar1;
  long lVar2;
  
  uVar1 = FUN_000044d8(param_1);
  FUN_00004410(param_1 + uVar1,param_2);
  lVar2 = FUN_000043f8(param_1);
  if (lVar2 != 0) {
    return param_1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000047f4 @ 000047f4

char * FUN_000047f4(char *param_1,char *param_2)

{
  char cVar1;
  char cVar2;
  long lVar3;
  char *pcVar4;
  char *pcVar5;
  
  lVar3 = FUN_000043f8(param_1);
  if (lVar3 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar3 = FUN_000043f8(param_2);
  if (lVar3 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (*param_2 != '\0') {
    while (cVar1 = *param_1, cVar1 != '\0') {
      pcVar5 = param_2;
      pcVar4 = param_1;
      while( true ) {
        pcVar4 = pcVar4 + 1;
        cVar2 = *pcVar5;
        if ((cVar1 == '\0') || (cVar1 != cVar2)) break;
        cVar1 = *pcVar4;
        pcVar5 = pcVar5 + 1;
      }
      pcVar5 = param_1;
      if (cVar2 != '\0') {
        pcVar5 = (char *)0x0;
      }
      if (cVar1 == '\0') {
        return pcVar5;
      }
      param_1 = param_1 + 1;
      if (cVar2 == '\0') {
        return pcVar5;
      }
    }
    param_1 = (char *)0x0;
  }
  return param_1;
}


//==== FUNC FUN_000048bc @ 000048bc

ulong FUN_000048bc(byte *param_1)

{
  ulong local_18;
  
  FUN_00004e00(param_1,(undefined8 *)0x0,&local_18);
  return local_18;
}


//==== FUNC FUN_000048e4 @ 000048e4

ulong FUN_000048e4(byte *param_1)

{
  ulong local_18;
  
  FUN_00004f60(param_1,(undefined8 *)0x0,&local_18);
  return local_18;
}


//==== FUNC FUN_0000490c @ 0000490c

ushort * FUN_0000490c(byte *param_1,ushort *param_2)

{
  long lVar1;
  ulong uVar2;
  ushort *puVar3;
  
  if (param_2 == (ushort *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar1 = FUN_000043f8((char *)param_1);
  if (lVar1 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar2 = FUN_000044d8((char *)param_1);
  if ((ulong)((long)param_2 - (long)param_1) <= uVar2) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar1 = FUN_000043f8((char *)param_1);
  if ((ulong)((long)param_1 - (long)param_2) < (ulong)(lVar1 << 1)) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  puVar3 = param_2;
  for (; *param_1 != 0; param_1 = param_1 + 1) {
    *puVar3 = (ushort)*param_1;
    puVar3 = puVar3 + 1;
  }
  *puVar3 = 0;
  lVar1 = FUN_00004060((short *)param_2);
  if (lVar1 != 0) {
    return param_2;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00004a24 @ 00004a24

ulong FUN_00004a24(short *param_1,ulong param_2)

{
  ulong uVar1;
  
  if (((ulong)param_1 & 1) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = 0;
  if ((param_1 != (short *)0x0) && (param_2 != 0)) {
    uVar1 = 0;
    while (*param_1 != 0) {
      if (param_2 - 1 <= uVar1) {
        return param_2;
      }
      uVar1 = uVar1 + 1;
      param_1 = param_1 + 1;
    }
  }
  return uVar1;
}


//==== FUNC FUN_00004a8c @ 00004a8c

undefined8 FUN_00004a8c(ushort *param_1,undefined8 *param_2)

{
  uint uVar1;
  long lVar2;
  undefined8 uVar3;
  uint local_38;
  ushort local_34;
  ushort local_32;
  undefined1 auStack_30 [2];
  undefined1 auStack_2e [6];
  long local_28;
  
  local_28 = DAT_00056000;
  if (((ulong)param_1 & 1) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_1 == (ushort *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 == (undefined8 *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar2 = FUN_00004c38(param_1,8,(long)&local_38,4);
  if ((-1 < lVar2) && (param_1[8] == 0x2d)) {
    local_38 = FUN_000050d8(local_38);
    lVar2 = FUN_00004c38(param_1 + 9,4,(ulong)&local_38 | 4,2);
    if ((-1 < lVar2) && (param_1[0xd] == 0x2d)) {
      uVar1 = FUN_00005108((uint)local_34);
      local_34 = (ushort)uVar1;
      lVar2 = FUN_00004c38(param_1 + 0xe,4,(ulong)&local_38 | 6,2);
      if ((-1 < lVar2) && (param_1[0x12] == 0x2d)) {
        uVar1 = FUN_00005108((uint)local_32);
        local_32 = (ushort)uVar1;
        lVar2 = FUN_00004c38(param_1 + 0x13,4,(long)auStack_30,2);
        if ((-1 < lVar2) &&
           ((param_1[0x17] == 0x2d &&
            (lVar2 = FUN_00004c38(param_1 + 0x18,0xc,(long)auStack_2e,6), -1 < lVar2)))) {
          FUN_00003844(param_2,(undefined8 *)&local_38);
          uVar3 = 0;
          goto LAB_00004bd8;
        }
      }
    }
  }
  uVar3 = 0x8000000000000003;
LAB_00004bd8:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar3;
}


//==== FUNC FUN_00004c38 @ 00004c38

undefined8 FUN_00004c38(ushort *param_1,ulong param_2,long param_3,ulong param_4)

{
  bool bVar1;
  long lVar2;
  undefined8 uVar3;
  ulong uVar4;
  ushort *puVar5;
  
  if (((ulong)param_1 & 1) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_1 == (ushort *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_3 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if ((DAT_00029400 != 0) && (DAT_00029400 < param_2)) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if ((param_2 & 1) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_4 < param_2 >> 1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar4 = 0;
  puVar5 = param_1;
  while ((uVar4 < param_2 && (bVar1 = FUN_00004240(*puVar5), bVar1))) {
    puVar5 = puVar5 + 1;
    uVar4 = uVar4 + 1;
  }
  if (uVar4 == param_2) {
    for (uVar4 = 0; uVar4 != param_2; uVar4 = uVar4 + 1) {
      lVar2 = FUN_00004208((uint)*param_1);
      if ((uVar4 & 1) == 0) {
        *(char *)(param_3 + (uVar4 >> 1)) = (char)((int)lVar2 << 4);
      }
      else {
        *(byte *)(param_3 + (uVar4 >> 1)) = *(byte *)(param_3 + (uVar4 >> 1)) | (byte)lVar2;
      }
      param_1 = param_1 + 1;
    }
    uVar3 = 0;
  }
  else {
    uVar3 = 0x8000000000000003;
  }
  return uVar3;
}


//==== FUNC FUN_00004dc4 @ 00004dc4

ulong FUN_00004dc4(char *param_1,ulong param_2)

{
  ulong uVar1;
  
  uVar1 = 0;
  if ((param_1 != (char *)0x0) && (param_2 != 0)) {
    uVar1 = 0;
    while (*param_1 != '\0') {
      if (param_2 - 1 <= uVar1) {
        return param_2;
      }
      uVar1 = uVar1 + 1;
      param_1 = param_1 + 1;
    }
  }
  return uVar1;
}


//==== FUNC FUN_00004e00 @ 00004e00

undefined8 FUN_00004e00(byte *param_1,undefined8 *param_2,ulong *param_3)

{
  byte *pbVar1;
  byte bVar2;
  bool bVar3;
  ulong uVar4;
  undefined8 uVar5;
  ulong uVar6;
  
  if (param_1 == (byte *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_3 == (ulong *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar6 = (ulong)DAT_000293fc;
  if ((DAT_000293fc != 0) &&
     (uVar4 = FUN_00004dc4((char *)param_1,(ulong)(DAT_000293fc + 1)), uVar6 < uVar4)) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = param_1;
  }
  for (; (bVar2 = *param_1, bVar2 == 9 || (bVar2 == 0x20)); param_1 = param_1 + 1) {
  }
  while (bVar2 == 0x30) {
    pbVar1 = param_1 + 1;
    param_1 = param_1 + 1;
    bVar2 = *pbVar1;
  }
  *param_3 = 0;
  do {
    bVar3 = FUN_00004274(*param_1);
    if (!bVar3) {
      if (param_2 == (undefined8 *)0x0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 0;
LAB_00004f40:
        *param_2 = param_1;
      }
      return uVar5;
    }
    bVar2 = *param_1;
    if ((0x2f - (ulong)bVar2) / 10 < *param_3) {
      uVar5 = 0x8000000000000003;
      *param_3 = 0xffffffffffffffff;
      if (param_2 == (undefined8 *)0x0) {
        return 0x8000000000000003;
      }
      goto LAB_00004f40;
    }
    param_1 = param_1 + 1;
    *param_3 = ((ulong)bVar2 + *param_3 * 10) - 0x30;
  } while( true );
}


//==== FUNC FUN_00004f60 @ 00004f60

undefined8 FUN_00004f60(byte *param_1,undefined8 *param_2,ulong *param_3)

{
  byte bVar1;
  bool bVar2;
  uint uVar3;
  ulong uVar4;
  long lVar5;
  undefined8 uVar6;
  byte *pbVar7;
  ulong uVar8;
  
  if (param_1 == (byte *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_3 == (ulong *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar8 = (ulong)DAT_000293fc;
  if ((DAT_000293fc != 0) &&
     (uVar4 = FUN_00004dc4((char *)param_1,(ulong)(DAT_000293fc + 1)), uVar8 < uVar4)) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = param_1;
  }
  do {
    do {
      pbVar7 = param_1 + 1;
      bVar1 = *param_1;
      param_1 = pbVar7;
    } while (bVar1 == 9);
  } while (bVar1 == 0x20);
  while (bVar1 == 0x30) {
    bVar1 = *pbVar7;
    pbVar7 = pbVar7 + 1;
  }
  uVar3 = FUN_0000465c(bVar1);
  if ((uVar3 & 0xff) == 0x58) {
    if (pbVar7[-2] != 0x30) {
      *param_3 = 0;
      return 0;
    }
  }
  else {
    pbVar7 = pbVar7 + -1;
  }
  *param_3 = 0;
  do {
    bVar2 = FUN_00004288(*pbVar7);
    if (!bVar2) {
      if (param_2 == (undefined8 *)0x0) {
        uVar6 = 0;
      }
      else {
        uVar6 = 0;
LAB_000050bc:
        *param_2 = pbVar7;
      }
      return uVar6;
    }
    uVar4 = *param_3;
    uVar8 = FUN_00004678((uint)*pbVar7);
    if ((uVar8 >> 4 ^ 0xfffffffffffffff) < uVar4) {
      uVar6 = 0x8000000000000003;
      *param_3 = 0xffffffffffffffff;
      if (param_2 == (undefined8 *)0x0) {
        return 0x8000000000000003;
      }
      goto LAB_000050bc;
    }
    uVar8 = *param_3;
    lVar5 = FUN_00004678((uint)*pbVar7);
    *param_3 = lVar5 + uVar8 * 0x10;
    pbVar7 = pbVar7 + 1;
  } while( true );
}


//==== FUNC FUN_000050d8 @ 000050d8

uint FUN_000050d8(uint param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_00005108(param_1);
  uVar2 = FUN_00005108(param_1 >> 0x10);
  return uVar2 & 0xffff | uVar1 << 0x10;
}


//==== FUNC FUN_00005108 @ 00005108

uint FUN_00005108(uint param_1)

{
  return ((param_1 & 0xff00ff00) >> 8 | (param_1 & 0xff00ff) << 8) & 0xffff;
}


//==== FUNC FUN_00005114 @ 00005114

ulong FUN_00005114(ulong param_1,ulong param_2)

{
  if (param_2 < 0x40) {
    return param_1 >> (param_2 & 0x3f);
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00005150 @ 00005150

undefined8 FUN_00005150(undefined8 param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_000050d8((uint)param_1);
  uVar2 = FUN_000050d8((uint)((ulong)param_1 >> 0x20));
  return CONCAT44(uVar1,uVar2);
}


//==== FUNC FUN_00005184 @ 00005184

ulong FUN_00005184(ulong param_1,uint param_2,int *param_3)

{
  int iVar1;
  ulong uVar2;
  
  if (param_3 != (int *)0x0) {
    iVar1 = 0;
    if ((ulong)param_2 != 0) {
      iVar1 = (int)(param_1 / param_2);
    }
    *param_3 = (int)param_1 - iVar1 * param_2;
  }
  uVar2 = 0;
  if ((ulong)param_2 != 0) {
    uVar2 = param_1 / param_2;
  }
  return uVar2;
}


//==== FUNC FUN_000051a8 @ 000051a8

undefined8 FUN_000051a8(long param_1,long param_2)

{
  DAT_000d0d08 = param_1;
  if (param_1 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  DAT_000d0d10 = param_2;
  if (param_2 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  DAT_000d0d18 = *(long *)(param_2 + 0x60);
  if (DAT_000d0d18 != 0) {
    return 0;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00005238 @ 00005238

undefined8 FUN_00005238(void)

{
  DAT_000d0d28 = (undefined8 *)
                 FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 4),
                              (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 4),DAT_000d0d28);
  if (DAT_000d0d28 != (undefined8 *)0x0) {
    DAT_000d0d30 = (undefined8 *)
                   FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 3),
                                (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 3),DAT_000d0d30);
    if ((DAT_000d0d30 != (undefined8 *)0x0) &&
       (DAT_000d0d38 = (undefined8 *)
                       FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 3),
                                    (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 3),DAT_000d0d38),
       DAT_000d0d38 != (undefined8 *)0x0)) {
      DAT_000d0d20 = DAT_000d0d20 + 0x10;
      return 0;
    }
    if (DAT_000d0d28 != (undefined8 *)0x0) {
      FUN_000034a0();
    }
  }
  if (DAT_000d0d30 != (undefined8 *)0x0) {
    FUN_000034a0();
  }
  if (DAT_000d0d38 != (undefined8 *)0x0) {
    FUN_000034a0();
  }
  return 0x8000000000000009;
}


//==== FUNC thunk_FUN_00005238 @ 00005314

undefined8 thunk_FUN_00005238(void)

{
  DAT_000d0d28 = (undefined8 *)
                 FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 4),
                              (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 4),DAT_000d0d28);
  if (DAT_000d0d28 != (undefined8 *)0x0) {
    DAT_000d0d30 = (undefined8 *)
                   FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 3),
                                (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 3),DAT_000d0d30);
    if ((DAT_000d0d30 != (undefined8 *)0x0) &&
       (DAT_000d0d38 = (undefined8 *)
                       FUN_000034f8((undefined1 *)((ulong)DAT_000d0d20 << 3),
                                    (undefined1 *)((ulong)(DAT_000d0d20 + 0x10) << 3),DAT_000d0d38),
       DAT_000d0d38 != (undefined8 *)0x0)) {
      DAT_000d0d20 = DAT_000d0d20 + 0x10;
      return 0;
    }
    if (DAT_000d0d28 != (undefined8 *)0x0) {
      FUN_000034a0();
    }
  }
  if (DAT_000d0d30 != (undefined8 *)0x0) {
    FUN_000034a0();
  }
  if (DAT_000d0d38 != (undefined8 *)0x0) {
    FUN_000034a0();
  }
  return 0x8000000000000009;
}


//==== FUNC FUN_00005318 @ 00005318

undefined8 FUN_00005318(undefined8 param_1,long param_2)

{
  DAT_000d0d40 = *(long *)(param_2 + 0x58);
  if (DAT_000d0d40 != 0) {
    return 0;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00005358 @ 00005358

undefined8 FUN_00005358(void)

{
  return 0;
}


//==== FUNC FUN_00005360 @ 00005360

undefined8 FUN_00005360(long *param_1,undefined8 *param_2)

{
  long lVar1;
  bool bVar2;
  ulong uVar3;
  long lVar4;
  
  lVar1 = DAT_000d0d10;
  if (param_1 == (long *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 == (undefined8 *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar3 = 0;
  lVar4 = 0x10;
  *param_2 = 0;
  while( true ) {
    if (*(ulong *)(lVar1 + 0x68) <= uVar3) {
      return 0x800000000000000e;
    }
    bVar2 = FUN_00003898(param_1,(long *)(*(long *)(lVar1 + 0x70) + lVar4 + -0x10));
    if (bVar2) break;
    uVar3 = uVar3 + 1;
    lVar4 = lVar4 + 0x18;
  }
  *param_2 = *(undefined8 *)(*(long *)(lVar1 + 0x70) + lVar4);
  return 0;
}


//==== FUNC FUN_00005438 @ 00005438

long FUN_00005438(void)

{
  long lVar1;
  
  lVar1 = FUN_00005360((long *)&DAT_000560e8,&DAT_000d0d48);
  if (lVar1 < 0) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  if (DAT_000d0d48 != 0) {
    return lVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000054c4 @ 000054c4

void FUN_000054c4(void)

{
  long lVar1;
  
  if (DAT_000d0d50 == 0) {
    lVar1 = FUN_00005360((long *)&DAT_000560f8,&DAT_000d0d50);
    if (lVar1 < 0) {
      FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
      FUN_00003764();
    }
    if (DAT_000d0d50 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  return;
}


//==== FUNC FUN_00005554 @ 00005554

undefined8 FUN_00005554(void)

{
  FUN_000054c4();
  return 0;
}


//==== FUNC FUN_0000556c @ 0000556c

short * FUN_0000556c(short param_1,short *param_2)

{
  if (param_2 == (short *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  while( true ) {
    if (*param_2 == -1) {
      return (short *)0x0;
    }
    if (*param_2 == param_1) break;
    param_2 = (short *)((long)param_2 + (ulong)(ushort)param_2[1]);
  }
  return param_2;
}


//==== FUNC FUN_000055c8 @ 000055c8

short * FUN_000055c8(long *param_1,short *param_2)

{
  bool bVar1;
  short *psVar2;
  
  while ((psVar2 = FUN_0000556c(4,param_2), psVar2 != (short *)0x0 &&
         (bVar1 = FUN_00003898(param_1,(long *)(psVar2 + 4)), !bVar1))) {
    param_2 = (short *)((long)psVar2 + (ulong)(ushort)psVar2[1]);
  }
  return psVar2;
}


//==== FUNC FUN_00005618 @ 00005618

void FUN_00005618(long *param_1)

{
  short *psVar1;
  
  psVar1 = (short *)FUN_000054c4();
  FUN_000055c8(param_1,psVar1);
  return;
}


//==== FUNC FUN_00005640 @ 00005640

undefined8 FUN_00005640(void)

{
  long lVar1;
  
  lVar1 = FUN_00003650();
  if (lVar1 == 0) {
    FUN_00003660(0x80000000,
                 (byte *)
                 "ARM Architectural Timer is not available in the CPU, hence this library cannot be used.\n"
                );
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (DAT_00029414 - 1U < 999999) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  lVar1 = thunk_FUN_00027bc0();
  if (lVar1 != 0) {
    return 0;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000056e4 @ 000056e4

undefined8 FUN_000056e4(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x000056f8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*(code *)**(undefined8 **)(DAT_000d0d60 + 0x28))();
  return uVar1;
}


//==== FUNC FUN_00005704 @ 00005704

undefined8 FUN_00005704(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0xfffffffd;
  }
                    /* WARNING: Could not recover jumptable at 0x00005718. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(*(long *)(DAT_000d0d60 + 0x28) + 0x10))();
  return uVar1;
}


//==== FUNC FUN_00005724 @ 00005724

undefined8 FUN_00005724(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0xfffffffd;
  }
                    /* WARNING: Could not recover jumptable at 0x00005738. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(*(long *)(DAT_000d0d60 + 0x28) + 0x20))();
  return uVar1;
}


//==== FUNC FUN_00005744 @ 00005744

uint FUN_00005744(void)

{
  uint uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0;
  }
  uVar1 = (**(code **)(*(long *)(DAT_000d0d60 + 0x28) + 0x28))();
  return uVar1 & 1;
}


//==== FUNC FUN_00005778 @ 00005778

undefined8 FUN_00005778(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x0000578c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*(code *)**(undefined8 **)(DAT_000d0d60 + 0x18))();
  return uVar1;
}


//==== FUNC FUN_00005798 @ 00005798

undefined8 FUN_00005798(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0xfffffffd;
  }
                    /* WARNING: Could not recover jumptable at 0x000057ac. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(*(long *)(DAT_000d0d60 + 0x18) + 8))();
  return uVar1;
}


//==== FUNC FUN_000057b8 @ 000057b8

void FUN_000057b8(int param_1)

{
  if (DAT_000d0d60 == 0) {
                    /* WARNING: Could not recover jumptable at 0x000057e4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (**(code **)(DAT_000d0d18 + 0xf8))(param_1 * 1000);
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x000057cc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*(long *)(DAT_000d0d60 + 0x18) + 0x50))();
  return;
}


//==== FUNC FUN_000057e8 @ 000057e8

undefined8 FUN_000057e8(void)

{
  undefined8 uVar1;
  
  if (DAT_000d0d60 == 0) {
    return 0xfffffffd;
  }
                    /* WARNING: Could not recover jumptable at 0x000057fc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(*(long *)(DAT_000d0d60 + 0x18) + 0x58))();
  return uVar1;
}


//==== FUNC FUN_00005808 @ 00005808

undefined8 FUN_00005808(void)

{
  long lVar1;
  
  if (DAT_000d0d60 == 0) {
    lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056208,0,&DAT_000d0d60);
    if ((lVar1 == 0) && (DAT_000d0d60 != 0)) {
      DAT_000d0d68 = *(undefined8 *)(DAT_000d0d60 + 8);
      DAT_000d0d70 = *(undefined8 *)(DAT_000d0d60 + 0x10);
      DAT_000d0d78 = *(undefined8 *)(DAT_000d0d60 + 0x18);
      DAT_000d0d80 = *(undefined8 *)(DAT_000d0d60 + 0x20);
      DAT_000d0d88 = *(undefined8 *)(DAT_000d0d60 + 0x28);
      DAT_000d0d90 = *(undefined8 *)(DAT_000d0d60 + 0x30);
      DAT_000d0d98 = *(undefined8 *)(DAT_000d0d60 + 0x38);
      DAT_000d0da0 = *(undefined8 *)(DAT_000d0d60 + 0x40);
    }
    else {
      FUN_0000588c();
    }
  }
  return 0;
}


//==== FUNC FUN_0000588c @ 0000588c

bool FUN_0000588c(void)

{
  if (DAT_000d0d60 == 0) {
    DAT_000d0d60 = FUN_000058c0();
  }
  return DAT_000d0d60 != 0;
}


//==== FUNC FUN_000058c0 @ 000058c0

undefined8 FUN_000058c0(void)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = FUN_00005618((long *)&DAT_00056348);
  uVar2 = 0;
  if (lVar1 != 0) {
    uVar2 = *(undefined8 *)(lVar1 + 0x18);
  }
  return uVar2;
}


//==== FUNC FUN_000058e4 @ 000058e4

long * FUN_000058e4(char *param_1)

{
  long lVar1;
  long *plVar2;
  ulong uVar3;
  
  if (param_1 != (char *)0x0) {
    uVar3 = 0;
    for (; (uVar3 < 8 && (*param_1 != '\0')); param_1 = param_1 + 1) {
      uVar3 = uVar3 + 1;
    }
  }
  lVar1 = FUN_000056e4();
  if (lVar1 == 0) {
    plVar2 = (long *)0x0;
  }
  else {
    plVar2 = (long *)FUN_000033ec(0x20);
    if (plVar2 != (long *)0x0) {
      FUN_00003948(plVar2,0x20,0);
      plVar2[1] = lVar1;
      *(undefined4 *)plVar2 = 0x6b636f4c;
    }
  }
  return plVar2;
}


//==== FUNC FUN_00005980 @ 00005980

void FUN_00005980(long param_1)

{
  ulong uVar1;
  uint uVar2;
  long lVar3;
  
  if (param_1 == 0) {
    return;
  }
  if ((*(byte *)(param_1 + 4) & 1) == 0) {
    FUN_00005704();
    return;
  }
  uVar2 = FUN_00005744();
  if ((uVar2 & 0xff) == 0) {
LAB_000059fc:
    FUN_00005704();
    *(undefined8 *)(param_1 + 0x10) = 1;
  }
  else {
    lVar3 = *(long *)(param_1 + 0x10);
    if (lVar3 == 0) {
      lVar3 = 1;
      *(undefined8 *)(param_1 + 0x10) = 1;
    }
    uVar1 = lVar3 + 1;
    *(ulong *)(param_1 + 0x10) = uVar1;
    if (*(uint *)(param_1 + 0x18) < uVar1) {
      *(int *)(param_1 + 0x18) = (int)uVar1;
    }
    else if (uVar1 < 2) goto LAB_000059fc;
    *(int *)(param_1 + 0x1c) = *(int *)(param_1 + 0x1c) + 1;
  }
  return;
}


//==== FUNC FUN_00005a18 @ 00005a18

void FUN_00005a18(long param_1)

{
  uint uVar1;
  long lVar2;
  
  if (param_1 == 0) {
    return;
  }
  if ((*(byte *)(param_1 + 4) & 1) != 0) {
    uVar1 = FUN_00005744();
    if ((uVar1 & 0xff) == 0) {
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (*(long *)(param_1 + 0x10) == 0) {
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    lVar2 = *(long *)(param_1 + 0x10) + -1;
    *(long *)(param_1 + 0x10) = lVar2;
    if (lVar2 != 0) {
      return;
    }
  }
  FUN_00005724();
  return;
}


//==== FUNC FUN_00005a80 @ 00005a80

void FUN_00005a80(long param_1,ulong *param_2,long *param_3)

{
  if (param_2 != (ulong *)0x0) {
    *param_2 = (param_1 - 0x10U) / 9;
  }
  if (param_3 != (long *)0x0) {
    *param_3 = 1L << (9 - (param_1 - 0x10U) % 9 & 0x3f);
  }
  return;
}


//==== FUNC FUN_00005b38 @ 00005b38

undefined8 FUN_00005b38(ulong *param_1,ulong param_2,ulong param_3,ulong param_4,ulong param_5)

{
  bool bVar1;
  ulong *puVar2;
  ulong local_70;
  ulong local_68;
  ulong *local_60;
  ulong local_58;
  ulong *local_50;
  uint local_44;
  ulong local_40;
  ulong local_38;
  ulong local_30;
  ulong local_28;
  ulong *local_20;
  undefined8 local_18;
  
  local_40 = param_5;
  local_38 = param_4;
  local_30 = param_3;
  local_28 = param_2;
  local_20 = param_1;
  if ((param_3 == 0) || ((param_3 & 0xfff) != 0)) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
    local_18 = 0x8000000000000002;
  }
  else {
    do {
      local_68 = local_30;
      puVar2 = FUN_00005f04(local_20,local_28,&local_70,&local_68,(long *)&local_60);
      if (puVar2 == (ulong *)0x0) {
        return 0x8000000000000009;
      }
      local_50 = puVar2;
      if (local_70 == 3) {
        local_44 = 3;
      }
      else {
        local_44 = 1;
      }
      do {
        bVar1 = FUN_00003540();
        FUN_000168a8();
        local_58 = *local_50;
        *local_50 = 0;
        FUN_00003640();
        FUN_00003044((ulong)local_50,8);
        FUN_000035b4();
        *local_50 = local_58;
        *local_50 = *local_50 & local_40;
        *local_50 = *local_50 | local_28 & 0xfffffffff000 | local_38 | (ulong)local_44;
        if (bVar1) {
          FUN_0001689c();
        }
        local_28 = local_28 + local_68;
        local_30 = local_30 - local_68;
        local_50 = local_50 + 1;
      } while (((local_70 == 3) || ((*local_50 & 3) != 3)) &&
              (local_68 <= local_30 && local_50 <= local_60));
      FUN_00003640();
      FUN_00003044((ulong)puVar2,(long)local_50 - (long)puVar2);
      FUN_000035b4();
    } while (local_30 != 0);
    local_18 = 0;
  }
  return local_18;
}


//==== FUNC FUN_00005dc8 @ 00005dc8

void FUN_00005dc8(ulong param_1,ulong param_2)

{
  long lVar1;
  ulong local_28;
  
  lVar1 = FUN_00003658();
  if (lVar1 == 4) {
    local_28 = 0x60000000000000;
  }
  else {
    local_28 = 0x40000000000000;
  }
  FUN_00005e38(param_1,param_2,local_28,0xffff000000000fff);
  return;
}


//==== FUNC FUN_00005e38 @ 00005e38

long FUN_00005e38(ulong param_1,ulong param_2,ulong param_3,ulong param_4)

{
  ulong *puVar1;
  long local_18;
  
  puVar1 = (ulong *)FUN_00003550();
  local_18 = FUN_00005b38(puVar1,param_1,param_2,param_3,param_4);
  if (-1 < local_18) {
    FUN_000035b4();
    local_18 = 0;
  }
  return local_18;
}


//==== FUNC FUN_00005eb4 @ 00005eb4

undefined8 FUN_00005eb4(void)

{
  FUN_00003044(0x67e4,(ulong)DAT_000068ec);
  return 0;
}


//==== FUNC FUN_00005f04 @ 00005f04

ulong * FUN_00005f04(ulong *param_1,ulong param_2,ulong *param_3,ulong *param_4,long *param_5)

{
  char cVar1;
  bool bVar2;
  ulong uVar3;
  long local_1b8;
  ulong local_100;
  ulong local_b8;
  ulong local_b0;
  ulong local_a0;
  ulong local_98;
  ulong local_90;
  long local_88;
  ulong *local_78;
  ulong *local_70;
  ulong *local_68;
  long local_60;
  ulong local_58;
  long *local_50;
  ulong *local_48;
  ulong *local_40;
  ulong local_38;
  ulong *local_30;
  ulong *local_28;
  
  local_70 = (ulong *)0x0;
  local_50 = param_5;
  local_48 = param_4;
  local_40 = param_3;
  local_38 = param_2;
  local_30 = param_1;
  if (((param_3 == (ulong *)0x0) || (param_4 == (ulong *)0x0)) || (param_5 == (long *)0x0)) {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
    local_28 = (ulong *)0x0;
  }
  else if ((param_2 & 0xfff) == 0) {
    if (((*param_4 & 0xfff) == 0) && (*param_4 != 0)) {
      uVar3 = FUN_00003580();
      FUN_00005a80(uVar3 & 0x3f,&local_58,&local_60);
      if (local_38 == 0) {
        local_88 = FUN_0001770c(*local_48);
      }
      else {
        local_88 = FUN_0001770c(local_38);
      }
      if (3 - (local_88 - 0xcU) / 9 < 2) {
        local_100 = 1;
      }
      else {
        local_100 = 3 - (local_88 - 0xcU) / 9;
      }
      local_90 = local_100;
      while (*local_48 < (ulong)(1L << ((3 - local_90) * 9 + 0xc & 0x3f))) {
        local_90 = local_90 + 1;
      }
      local_68 = local_30;
      for (local_a0 = local_58; local_a0 <= local_90; local_a0 = local_a0 + 1) {
        local_70 = local_68 + (local_38 >> ((3 - local_a0) * 9 + 0xc & 0x3f) & 0x1ff);
        if ((local_a0 == 3) || ((*local_70 & 3) != 3)) {
          if ((*local_70 & 3) == 1) {
            if (local_a0 != local_90) {
              local_b0 = *local_70 & 0xfff0000000000ffc;
              local_b8 = 0;
              if (((uint)local_b0 >> 5 & 1) != 0) {
                local_b8 = 0x8000000000000000;
              }
              uVar3 = local_38 >> ((3 - local_a0) * 9 + 0xc & 0x3f);
              if (local_a0 == 2) {
                local_b0 = local_b0 | 3;
              }
              else {
                local_b0 = local_b0 | 1;
              }
              local_68 = (ulong *)FUN_0000337c(1,0x1000);
              if (local_68 == (ulong *)0x0) {
                return (ulong *)0x0;
              }
              local_78 = local_68;
              for (local_98 = 0; local_98 < 0x200; local_98 = local_98 + 1) {
                *local_78 = local_b0 |
                            (uVar3 << ((3 - local_a0) * 9 + 0xc & 0x3f)) +
                            (local_98 << ((2 - local_a0) * 9 + 0xc & 0x3f));
                local_78 = local_78 + 1;
              }
              cVar1 = FUN_00006610(local_38,(long)local_70);
              if (cVar1 == '\0') {
                DAT_000d1080 = DAT_000d1080 + 1;
                FUN_00003660(0x80000000,(byte *)"WARN: Not BBM Safe Region: 0x%x\n");
                FUN_00003004((ulong)local_70,8);
                FUN_00003004((ulong)local_68,4);
                FUN_00003640();
                FUN_00006784(local_70,(ulong)local_68 & 0xfffffffff000 | local_b8 | 3);
              }
              else {
                bVar2 = FUN_00003540();
                FUN_000168a8();
                *local_70 = 0;
                FUN_00003640();
                FUN_000035b4();
                *local_70 = (ulong)local_68 & 0xfffffffff000 | local_b8 | 3;
                FUN_000035b4();
                if (bVar2) {
                  FUN_0001689c();
                }
              }
            }
          }
          else if (local_a0 != local_90) {
            local_68 = (ulong *)FUN_0000337c(1,0x1000);
            if (local_68 == (ulong *)0x0) {
              return (ulong *)0x0;
            }
            FUN_000038e8(local_68,entry);
            *local_70 = (ulong)local_68 & 0xfffffffff000 | 3;
          }
        }
        else {
          local_68 = (ulong *)(*local_70 & 0xfffffffff000);
          if (local_a0 == local_90) {
            local_90 = local_90 + 1;
          }
        }
      }
      *local_40 = local_90;
      *local_48 = 1L << ((3 - local_90) * 9 + 0xc & 0x3f);
      if (local_90 == local_58) {
        local_1b8 = local_60;
      }
      else {
        local_1b8 = 0x200;
      }
      *local_50 = (long)(local_68 + local_1b8 + -1);
      local_28 = local_70;
    }
    else {
      FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
      FUN_00003764();
      local_28 = (ulong *)0x0;
    }
  }
  else {
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
    local_28 = (ulong *)0x0;
  }
  return local_28;
}


//==== FUNC FUN_00006610 @ 00006610

undefined1 FUN_00006610(long param_1,long param_2)

{
  ulong uVar1;
  long local_58;
  long local_50;
  long local_48;
  code *local_30;
  long local_28;
  long local_20;
  undefined1 local_14;
  
  local_30 = FUN_00005f04;
  local_28 = param_2;
  local_20 = param_1;
  uVar1 = FUN_00003604();
  if ((char)uVar1 == '\0') {
    local_14 = 1;
  }
  else {
    if ((long)local_30 - local_20 < 0) {
      local_48 = -((long)local_30 - local_20);
    }
    else {
      local_48 = (long)local_30 - local_20;
    }
    if (local_48 < 0x200001) {
      local_14 = 0;
    }
    else {
      if ((long)&local_30 - local_20 < 0) {
        local_50 = -((long)&local_30 - local_20);
      }
      else {
        local_50 = (long)&local_30 - local_20;
      }
      if (local_50 < 0x200001) {
        local_14 = 0;
      }
      else {
        if (local_28 - local_20 < 0) {
          local_58 = -(local_28 - local_20);
        }
        else {
          local_58 = local_28 - local_20;
        }
        if (local_58 < 0x200001) {
          local_14 = 0;
        }
        else {
          local_14 = 1;
        }
      }
    }
  }
  return local_14;
}


//==== FUNC FUN_00006784 @ 00006784

void FUN_00006784(undefined8 *param_1,undefined8 param_2)

{
  ulong uVar1;
  
  uVar1 = FUN_00003604();
  if ((char)uVar1 == '\0') {
    *param_1 = param_2;
  }
  else {
    FUN_000067e4(param_1,param_2);
  }
  return;
}


//==== FUNC FUN_000067e4 @ 000067e4

void FUN_000067e4(undefined8 *param_1,undefined8 param_2)

{
  undefined8 uVar1;
  ulong uVar2;
  long lVar3;
  
  uVar1 = daif;
  uVar2 = daif;
  daif = uVar2 | 0x3c0;
  InstructionSynchronizationBarrier();
  DC_CIVAC(param_1);
  DataSynchronizationBarrier(2,3,0);
  lVar3 = currentel;
  if (lVar3 < 9) {
    if (lVar3 == 8) {
      uVar2 = sctlr_el2;
      sctlr_el2 = uVar2 & 0xffffffffffffeffa;
      InstructionSynchronizationBarrier();
      *param_1 = param_2;
      DataMemoryBarrier(3,3);
      DataSynchronizationBarrier(3,3,0);
      DC_IVAC(param_1);
      InstructionSynchronizationBarrier();
      TLBI_ALLE2();
      DataSynchronizationBarrier(3,3,0);
      InstructionSynchronizationBarrier();
      sctlr_el2 = uVar2 | 0x1005;
      InstructionSynchronizationBarrier();
    }
    else {
      if (lVar3 == 0) {
        do {
                    /* WARNING: Do nothing block with infinite loop */
        } while( true );
      }
      uVar2 = sctlr_el1;
      sctlr_el1 = uVar2 & 0xffffffffffffeffa;
      InstructionSynchronizationBarrier();
      *param_1 = param_2;
      DataMemoryBarrier(3,3);
      DataSynchronizationBarrier(3,3,0);
      DC_IVAC(param_1);
      InstructionSynchronizationBarrier();
      TLBI_VMALLE1IS();
      DataSynchronizationBarrier(3,3,0);
      InstructionSynchronizationBarrier();
      sctlr_el1 = uVar2 | 0x1005;
      InstructionSynchronizationBarrier();
    }
  }
  else {
    uVar2 = sctlr_el3;
    sctlr_el3 = uVar2 & 0xffffffffffffeffa;
    InstructionSynchronizationBarrier();
    *param_1 = param_2;
    DataMemoryBarrier(3,3);
    DataSynchronizationBarrier(3,3,0);
    DC_IVAC(param_1);
    InstructionSynchronizationBarrier();
    TLBI_ALLE3();
    DataSynchronizationBarrier(3,3,0);
    InstructionSynchronizationBarrier();
    sctlr_el3 = uVar2 | 0x1005;
    InstructionSynchronizationBarrier();
  }
  daif = uVar1;
  return;
}


//==== FUNC FUN_0000699c @ 0000699c

void FUN_0000699c(void)

{
                    /* WARNING: Could not recover jumptable at 0x000069b4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)((long)&PTR_LAB_000069b8 + *(long *)PTR_DAT_00006a60))();
  return;
}


//==== FUNC FUN_00006a80 @ 00006a80

void FUN_00006a80(void)

{
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  return;
}


//==== FUNC FUN_00006ba0 @ 00006ba0

void FUN_00006ba0(void)

{
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  return;
}


//==== FUNC FUN_00006cf0 @ 00006cf0

void FUN_00006cf0(void)

{
  ulong uVar1;
  undefined8 uVar2;
  byte bVar3;
  
  uVar1 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"PanelType");
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  if (*(int *)(DAT_000d1090 + 0x28) < 0x2260) {
    FUN_0000809c();
  }
  else {
    FUN_0000809c();
  }
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_00006a80();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  if ((int)uVar1 != 0xc) {
    FUN_0000809c();
  }
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  if ((int)uVar1 != 0xc) {
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
  }
  FUN_0000809c();
  bVar3 = 0;
  do {
    if (4 < bVar3) {
LAB_000072d8:
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      return;
    }
    FUN_00010d3c(5);
    uVar2 = FUN_00008018();
    if (((uint)uVar2 >> 1 & 1) != 0) {
      FUN_00003660(0x80000000,(byte *)"\r\nLT8911 tx pll locked");
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      FUN_0000809c();
      goto LAB_000072d8;
    }
    FUN_00003660(0x80000000,(byte *)"\r\nLT8911 tx pll unlocked");
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    bVar3 = bVar3 + 1;
  } while( true );
}


//==== FUNC FUN_000073f0 @ 000073f0

void FUN_000073f0(void)

{
  undefined8 uVar1;
  
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_00010d3c(200);
  uVar1 = FUN_00008018();
  if ((int)uVar1 == 3) {
    FUN_00008018();
    FUN_00008018();
    FUN_00008018();
    FUN_00003660(0x80000000,(byte *)"\r\nvideo check: mipi byteclk =  ");
    FUN_00003660(0x80000000,&DAT_0002ad2b);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"\r\nvideo check: mipi clk unstable");
  }
  FUN_00008018();
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\nvideo check: Vtotal =  ");
  FUN_00003660(0x80000000,&DAT_0002ad2b);
  FUN_0000809c();
  FUN_00008018();
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\nvideo check: Hact(word counter) =  ");
  FUN_00003660(0x80000000,&DAT_0002ad2b);
  FUN_00008018();
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\nvideo check: Vact =  ");
  FUN_00003660(0x80000000,&DAT_0002ad2b);
  return;
}


//==== FUNC FUN_000075c4 @ 000075c4

ulong FUN_000075c4(void)

{
  undefined8 uVar1;
  ulong uVar2;
  
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_00010d3c(0x32);
  uVar1 = FUN_00008018();
  if (((uint)uVar1 & 0xf) == 0xc) {
    uVar1 = FUN_00008018();
    if ((int)uVar1 == 0x22) {
      FUN_00008018();
      uVar2 = FUN_00008018();
      uVar2 = uVar2 & 0xffffffff;
      goto LAB_000076ec;
    }
  }
  else {
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
  }
  uVar2 = 0;
LAB_000076ec:
  FUN_00003660(0x80000000,(byte *)"\r\nreg check: DpcdValue2 = 0x%02x\n");
  return uVar2;
}


//==== FUNC FUN_00007714 @ 00007714

void FUN_00007714(void)

{
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  return;
}


//==== FUNC FUN_0000782c @ 0000782c

void FUN_0000782c(void)

{
  undefined8 uVar1;
  char *pcVar2;
  byte bVar3;
  
  FUN_0000809c();
  bVar3 = 0;
  while( true ) {
    if (9 < bVar3) {
      return;
    }
    uVar1 = FUN_00008018();
    if (((uint)uVar1 >> 5 & 1) != 0) break;
    FUN_00003660(0x80000000,(byte *)"\r\nlink trian on going...");
    FUN_00010d3c(100);
    bVar3 = bVar3 + 1;
  }
  if (((uint)uVar1 & 0x1f) == 0x1e) {
    pcVar2 = "\r\nLink train success, 0x82 = %02x";
  }
  else {
    pcVar2 = "\r\nLink train fail, 0x82 = %02x";
  }
  FUN_00003660(0x80000000,(byte *)pcVar2);
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\npanel link rate:  %02x");
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\npanel link count:  %02x");
  return;
}


//==== FUNC FUN_00007914 @ 00007914

void FUN_00007914(void)

{
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  FUN_0000809c();
  return;
}


//==== FUNC FUN_000079c0 @ 000079c0

void FUN_000079c0(void)

{
  undefined8 uVar1;
  char *pcVar2;
  
  FUN_0000809c();
  uVar1 = FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\nReg0xD087 =\t");
  FUN_00003660(0x80000000,(byte *)"  %02x");
  FUN_00003660(0x80000000,&DAT_0002ae78);
  if (((uint)uVar1 >> 4 & 1) == 0) {
    pcVar2 = "\r\nPCR Clock unstable";
  }
  else {
    pcVar2 = "\r\nPCR Clock stable";
  }
  FUN_00003660(0x80000000,(byte *)pcVar2);
  FUN_00003660(0x80000000,&DAT_0002ae78);
  return;
}


//==== FUNC FUN_00007a50 @ 00007a50

undefined8 FUN_00007a50(void)

{
  undefined8 uVar1;
  byte bVar2;
  
  FUN_0000809c();
  bVar2 = 0;
  while( true ) {
    if (9 < bVar2) {
      return 0xffffffff;
    }
    uVar1 = FUN_00008018();
    if (((uint)uVar1 >> 5 & 1) != 0) break;
    FUN_00010d3c(100);
    bVar2 = bVar2 + 1;
  }
  if (((uint)uVar1 & 0x1f) == 0x1e) {
    FUN_00003660(0x80000000,(byte *)"\r\nedp link train successed:  %02x");
    uVar1 = 0;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"\r\nedp link train failed:  %02x");
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_0000809c();
    FUN_00010d3c(0x32);
    FUN_0000809c();
    FUN_00010d3c(0x32);
    FUN_0000809c();
    uVar1 = 0xffffffff;
  }
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\npanel link rate:  %02x");
  FUN_00008018();
  FUN_00003660(0x80000000,(byte *)"\r\npanel link count: %02x ");
  return uVar1;
}


//==== FUNC FUN_00007b9c @ 00007b9c

ulong FUN_00007b9c(void)

{
  ulong uVar1;
  int iVar2;
  ulong unaff_x26;
  
  FUN_00008110(0x29);
  iVar2 = 0;
  do {
    if (1 < iVar2) {
LAB_00007c88:
      return unaff_x26 & 0xffffffff;
    }
    FUN_0000809c();
    FUN_0000809c();
    FUN_00008018();
    FUN_00003660(0x80000000,(byte *)"=============i2c_read 0x00 : 0x%02x=======================\n");
    FUN_00008018();
    FUN_00003660(0x80000000,(byte *)"=============i2c_read 0x01 : 0x%02x=======================\n");
    uVar1 = FUN_00008018();
    unaff_x26 = uVar1 & 0xffffffff;
    FUN_00003660(0x80000000,(byte *)"=============i2c_read 0x02 : 0x%02x=======================\n");
    if (0 < (int)uVar1) {
      unaff_x26 = 0;
      goto LAB_00007c88;
    }
    iVar2 = iVar2 + 1;
    FUN_00003660(0x80000000,(byte *)"i2c test failed attempt %d\n");
    FUN_00010d3c(0x14);
  } while( true );
}


//==== FUNC FUN_00007ca4 @ 00007ca4

undefined8 FUN_00007ca4(int param_1,int param_2,undefined8 param_3,int param_4,int param_5)

{
  int iVar1;
  ulong uVar2;
  undefined *puVar3;
  
  uVar2 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"PanelType");
  iVar1 = (int)uVar2;
  if (param_5 - 1U < 9) {
    DAT_000563aa = (undefined1)param_5;
  }
  if ((param_1 == 0x780) && (param_2 == 0x4b0)) {
    FUN_00010d3c(500);
    puVar3 = &DAT_000563b0;
    if (iVar1 != 0xc) {
      FUN_00010d3c(500);
      puVar3 = (undefined *)0x563dc;
      if (iVar1 != 0xd) {
        puVar3 = &DAT_00056408;
      }
    }
  }
  else {
    FUN_00010d3c(500);
    puVar3 = &DAT_00056434;
    if (iVar1 != 0x50) {
      puVar3 = &DAT_00056460;
    }
  }
  iVar1 = 0x3c;
  if (0xe < param_4) {
    iVar1 = param_4;
  }
  DAT_000d1090 = puVar3;
  *(int *)(puVar3 + 0x28) = (*(int *)(puVar3 + 0x28) * iVar1) / 0x3c;
  FUN_00008110(0x29);
  FUN_00006ba0();
  FUN_00006cf0();
  uVar2 = FUN_000075c4();
  DAT_000d1084 = (byte)uVar2 & 1;
  FUN_00003660(0x80000000,&DAT_0002b009);
  FUN_00003660(0x80000000,(byte *)"\r\nDPCD010Ah:%x,");
  DAT_000d1088 = (uint)(DAT_000d1084 != 0);
  FUN_00007714();
  FUN_00007914();
  FUN_00007a50();
  FUN_0000782c();
  FUN_000073f0();
  FUN_000079c0();
  uVar2 = FUN_000075c4();
  DAT_000d1085 = (undefined1)uVar2;
  FUN_00003660(0x80000000,(byte *)"===============init_lt8911exb==============\n");
  return 0;
}


//==== FUNC FUN_00007e28 @ 00007e28

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_00007e28(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00017e14(2,&DAT_000d1098);
  if ((int)uVar1 == 0) {
    DAT_000d10b4 = (undefined4)_UNK_0002b058;
    DAT_000d10bc = 0;
    DAT_000d10c0 = 0;
    DAT_000d10b8 = (undefined4)((ulong)_UNK_0002b058 >> 0x20);
    DAT_000d10ac = (undefined4)_DAT_0002b050;
    DAT_000d10b0 = (undefined4)((ulong)_DAT_0002b050 >> 0x20);
    DAT_000d10a8 = 0;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Failed to initialize I2C_2 %d\n");
    if ((DAT_000d1098 != 0) && (uVar1 = FUN_00017f18(), (int)uVar1 != 0)) {
      FUN_00003660(0x80000000,(byte *)"Failed to Deinitialize I2C %d\n");
    }
    uVar1 = 0xffffffff;
  }
  return uVar1;
}


//==== FUNC FUN_00007ee0 @ 00007ee0

undefined1 FUN_00007ee0(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00017ea8();
  if ((int)uVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"Read Failed %d %d\n");
  }
  return 0xff;
}


//==== FUNC FUN_00007f5c @ 00007f5c

void FUN_00007f5c(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00017ee0();
  if ((int)uVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"Write Failed %d %d\n");
  }
  return;
}


//==== FUNC FUN_00007fd0 @ 00007fd0

undefined1 FUN_00007fd0(uint param_1)

{
  undefined1 uVar1;
  
  DAT_000d10b0 = param_1 & 0xff;
  uVar1 = FUN_00007ee0();
  return uVar1;
}


//==== FUNC FUN_00007fe8 @ 00007fe8

undefined8 FUN_00007fe8(uint param_1)

{
  DAT_000d10b0 = param_1 & 0xff;
  FUN_00007f5c();
  return 0;
}


//==== FUNC FUN_00008018 @ 00008018

undefined8 FUN_00008018(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00017ea8();
  if ((int)uVar1 == 0) {
    uVar1 = 0xff;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Read Failed %d %d\n");
    uVar1 = 0xffffffff;
  }
  return uVar1;
}


//==== FUNC FUN_0000809c @ 0000809c

void FUN_0000809c(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00017ee0();
  if ((int)uVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"Write Failed %d %d\n");
  }
  return;
}


//==== FUNC FUN_00008110 @ 00008110

void FUN_00008110(uint param_1)

{
  DAT_000d10b0 = param_1 & 0xff;
  return;
}


//==== FUNC FUN_00008124 @ 00008124

void FUN_00008124(void)

{
  long lVar1;
  long local_18;
  
  local_18 = 0;
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_18);
  if (lVar1 == 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol success!\n");
    lVar1 = (**(code **)(local_18 + 8))(0x2007c560,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_18 + 0x20))(0x2001c560,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
  }
  else {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol failed!\n");
  }
  FUN_00003660(0x80000000,(byte *)"===============set_led_power=============%=\n");
  return;
}


//==== FUNC thunk_FUN_0000aae4 @ 000081f8

void thunk_FUN_0000aae4(void)

{
  if ((DAT_000d10e0 == 0x17) && (DAT_0005648c != -1)) {
    FUN_00003660(0x80000000,(byte *)"==============lt9211d_mipi2lvds_init============\n");
    FUN_0000a268();
    FUN_0000aaac();
    return;
  }
  return;
}


//==== FUNC FUN_000081fc @ 000081fc

void FUN_000081fc(void)

{
  long lVar1;
  long local_28;
  
  local_28 = 0;
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_28);
  if (lVar1 == 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol success!\n");
    lVar1 = (**(code **)(local_28 + 8))(0x2007c5a0,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_28 + 0x20))(0x2007c5a0,0);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_28 + 8))(0x2007c610,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_28 + 0x20))(0x2007c610,0);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_28 + 0x20))(0x2001c610,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    FUN_00010d3c(0x32);
    lVar1 = (**(code **)(local_28 + 0x20))(0x2001c5a0,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    FUN_00010d3c(0x32);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol failed!\n");
  }
  return;
}


//==== FUNC FUN_00008398 @ 00008398

void FUN_00008398(void)

{
  long lVar1;
  long local_18;
  
  local_18 = 0;
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_18);
  if (lVar1 == 0) {
    lVar1 = (**(code **)(local_18 + 8))(0x2007c5f0,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
    lVar1 = (**(code **)(local_18 + 0x20))(0x2001c5f0,1);
    if (lVar1 != 0) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
    }
  }
  else {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol failed!\n");
  }
  return;
}


//==== FUNC FUN_0000844c @ 0000844c

void FUN_0000844c(void)

{
  FUN_0000be34(DAT_000d10c4,DAT_000d10c8);
  return;
}


//==== FUNC FUN_00008460 @ 00008460

void FUN_00008460(undefined8 *param_1)

{
  uint uVar1;
  uint uVar2;
  undefined4 uVar3;
  bool bVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  ulong uVar9;
  undefined8 uVar10;
  undefined4 uVar11;
  undefined4 uVar12;
  int iVar13;
  int iVar14;
  int iVar15;
  uint uVar16;
  uint uVar17;
  undefined1 local_6c [4];
  byte local_68 [4];
  char local_64 [4];
  
  uVar5 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenChip");
  local_64[0] = (char)uVar5;
  uVar16 = (uint)uVar5;
  uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenBitDepth");
  bVar4 = (int)uVar6 == 0;
  uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"PanelType");
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenWidth");
  iVar14 = (int)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenHeight");
  iVar15 = (int)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"FrameRate");
  uVar11 = (undefined4)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"isLandScreen");
  uVar8 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"EDPDriveStrength");
  local_68[0] = 0;
  uVar3 = (undefined4)uVar8;
  uVar8 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenOrigin");
  uVar9 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"NDebug");
  uVar1 = uVar16 & 0xff;
  local_6c[0] = (undefined1)uVar9;
  DAT_000d10e0 = uVar1;
  FUN_00008124();
  if ((uVar16 & 0xfc) != 100) {
    uVar10 = FUN_00007e28();
    if ((int)uVar10 != 0) {
      return;
    }
    FUN_00010d3c(3000);
  }
  iVar13 = (int)uVar6;
  uVar17 = (uint)bVar4;
  if ((uVar5 & 0xff) != 0) {
    FUN_000081fc();
    FUN_00008398();
    uVar2 = uVar16 & 0xff;
    DAT_000d10c4 = uVar1;
    DAT_000d10c8 = iVar13;
    DAT_000d10cc = iVar14;
    DAT_000d10d0 = iVar15;
    DAT_000d10d4 = uVar17;
    DAT_000d10d8 = uVar11;
    DAT_000d10dc = uVar3;
    switch(uVar2) {
    case 1:
switchD_000085ec_caseD_1:
      FUN_00008c50(param_1,iVar13,iVar14,iVar15);
      break;
    case 2:
      goto switchD_000085ec_caseD_2;
    case 3:
switchD_000085ec_caseD_3:
      uVar12 = 0x702;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>768</HorizontalActive>\n <HorizontalFrontPorch>16</HorizontalFrontPorch>\n <HorizontalBackPorch>48</HorizontalBackPorch>\n <HorizontalSyncPulse>16</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1024</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>12</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n05 11\nff 78\n05 29\nff 78\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
LAB_000087b0:
      *(undefined4 *)(param_1 + 1) = uVar12;
      break;
    case 4:
switchD_000085ec_caseD_4:
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>768</HorizontalActive>\n <HorizontalFrontPorch>16</HorizontalFrontPorch>\n <HorizontalBackPorch>48</HorizontalBackPorch>\n <HorizontalSyncPulse>16</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1024</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>12</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 F0 5A 5A\n39 F1 5A 5A\n39 FC A5 A5\n39 D0 00 10\n39 B1 01 80\n39 B2 14 22 2F 04\n39 F2 02 10 10 40 10\n39 F3 01 97 20 22 80 07 25 18 22 00\n39 F4 02 02 1C 26 1D 02 03 03 03 1C 1C 03 00 0C 0C 03 02 03 06 06 13 14 01 15 01 04 D2 61 78 79 72 E3 F3 F0 00 00 01 01 28 04 03 28 01 D1 32\n39 F5 50 3E 3A 5F 7B B8 7F 0F 33 33 03 59 54 52 45 46 60 02 60 80 27 26 52 25 7A 1F\n39 EE 0B 00 29 00 0B 00 29 00\n39 EF 23 01 10 32 60 01 24 80\n39 F7 0E 0E 0A 0A 0F 0F 0B 0B 00 05 07 1B 1A 01 01 01 0C 0C 08 08 0D 0D 09 09 00 04 06 1B 1A 01 01 01\n39 BC 01 4E 0A\n39 E1..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xb04;
      break;
    case 5:
switchD_000085ec_caseD_5:
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1200</HorizontalActive>\n <HorizontalFrontPorch>60</HorizontalFrontPorch>\n <HorizontalBackPorch>56</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1600</VerticalActive>\n <VerticalFrontPorch>14</VerticalFrontPorch>\n <VerticalBackPorch>8</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n15 B0 00\n15 BA 8F\n15 BF 15\n15 C0 0B\n15 C1 1B\n15 C2 10\n15 C4 10\n15 B0 01\n15 C0 26\n15 C1 00\n15 C2 23\n15 C3 11\n15 C4 0C\n15 C5 08\n15 C6 0B\n15 C7 07\n15 C8 0A\n15 C9 06\n15 CA 09\n15 CB 05\n15 CC 01\n15 CD 0D\n15 CE 00\n15 CF 00\n15 D0 00\n15 D1 00\n15 D2 00\n15 D3 00\n15 D4 26\n15 D5 00\n15 D6 23\n15 D7 11\n15 D8 0C\n15 D9 08\n15 DA 0B\n15 DB 07\n15 DC 0A\n15 DD 06\n15 DE 09\n15 DF 05\n15 E0 01\n15 E1 0D\n15 E2 00\n15 E3 00\n15 E4 00\n15 E5 00\n15 E6 00\n15 E7 00\n15 B0 02\n15 C0 00\n15 C1 0F\n15 C2 17\n15 C3 23\n15 C4 23\n15 C5 21\n15 C6 20\n15 C7 1E\n15 C8 1D\n15 C9 1B\n15 CA 1C\n15..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xa8a;
      break;
    case 6:
switchD_000085ec_caseD_6:
      FUN_0000ac18(param_1,iVar13,iVar14,iVar15);
      break;
    case 7:
switchD_000085ec_caseD_7:
      uVar10 = FUN_0000ab2c((ulong)bVar4,iVar13);
      if (-1 < (int)uVar10) {
        if ((uVar16 & 0xff) == 7) {
          FUN_0000ad08(param_1,iVar13,iVar14,iVar15);
        }
        else {
          FUN_0000ac18(param_1,iVar13,iVar14,iVar15);
          local_64[0] = '\x06';
        }
        break;
      }
      switch(uVar16 & 0xff) {
      case 1:
        goto switchD_000085ec_caseD_1;
      case 2:
        goto switchD_00008a44_caseD_2;
      case 3:
        goto switchD_000085ec_caseD_3;
      case 4:
        goto switchD_000085ec_caseD_4;
      case 5:
        goto switchD_000085ec_caseD_5;
      case 6:
        goto switchD_000085ec_caseD_6;
      case 7:
        FUN_0000ad08(param_1,iVar13,iVar14,iVar15);
        break;
      default:
        goto switchD_000085ec_caseD_16;
      }
    case 8:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>720</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>4</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1600</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>12</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 F0 5A 59\n39 F1 A5 A6\n39 B0 65 00 00 56 33 33 33 33 21 00 00 77 00 00 0F\n39 B1 53 80 00 85 21 00 00 77 00 00 5F\n39 B2 37 09 08 8B 08 00 22 00 44 D9\n39 B3 23 1D 05 00 1C 1F 1E 0F 0D 13 11 00 00 00 00 00 00 00 00 00 00 00\n39 B4 23 1D 04 00 1C 1F 1E 0E 0C 12 10 00 00 00 00 00 00 00 00 00 00 00\n39 B6 28 28\n39 B7 01 01 09 0D 11 19 1D 15 00 25 21 00 00 00 00 02 F7 38\n39 B8 B4 52 02 CC\n39 BA 27 D3\n39 BD 43 0E 0E 4B 4B 28 1E\n39 C1 00 10 10 04 00 32 32 04\n39 C2 30 20\n39 C3 22 30\n39 C6 00 00 FF 00 00 FF 00 00\n39 C8 7C 69 5A 4E 4B 3C 40 29 42 40 ..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0x9c5;
      break;
    case 9:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>200</HorizontalFrontPorch>\n <HorizontalBackPorch>200</HorizontalBackPorch>\n <HorizontalSyncPulse>8</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x710;
      break;
    case 10:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>720</HorizontalActive>\n <HorizontalFrontPorch>60</HorizontalFrontPorch>\n <HorizontalBackPorch>60</HorizontalBackPorch>\n <HorizontalSyncPulse>4</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1280</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>12</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n05 01\nFF 78\n39 F0 5A 59\n39 F1 A5 A6\n39 B4 0E 24 01 1C 08 1D 0C 12 10 04 06 03 03 03 03 03 03 03 03 03 03 03\n39 B3 0F 24 01 1C 08 1D 0D 13 11 05 07 03 03 03 03 03 03 03 03 03 03 03\n39 B0 76 54 76 57 33 33 14 31 24 00 00 9C 00 00 09\n39 B1 53 A0 00 85 0A 00 00 80 00 00 5F\n39 B2 37 09 08 8B 08 00 22 00 44 D9\n39 B6 83 83\n39 B7 01 01 09 0D 11 19 1D 15 00 25 21 00 00 00 00 02 F7 38\n39 B8 B8 52 02 CC\n39 BA 27 D3\n39 BD 43 0E 0E 70 70 32 10\n39 C1 00 0F 0E 01 00 36 3A 08\n39 C3 02 31\n39 C6 00 00 FF 00 00 FF 00 00\n39 C7 45 2B 41 00 02\n39 C8 7C 63 53 ..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0x9b9;
      break;
    case 0xb:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>768</HorizontalActive>\n <HorizontalFrontPorch>80</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1024</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>22</VerticalBackPorch>\n <VerticalSyncPulse>9</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 B9 FF 83 94\n39 D5 07 06 07 06 05 04 05 04 03 02 03 02 01 00 01 00 19 19 18 18 18 18 18 18 18 18 18 18 18 18 21 20 23 22 18 18 19 19 18 18 18 18 18 18 18\n39 D6 00 01 00 01 02 03 02 03 04 05 04 05 06 07 06 07 19 19 18 18 18 18 18 18 18 18 18 18 18 18 22 23 20 21 19 19 18 18 18 18 18 18 18 18 18\n39 BA 23 42\n39 B6 40 40\n39 D3 00 04 00 01 07 18 00 32 10 07 00 07 32 15 0B 05 0B 00 00 00 00 00 47 03 09 09 47 00 00 00 0C 00 00 00 0A 00 01\n39 E0 03 09 0A 25 2B 39 0D 2A 05 09 0B 16 0D 0F 11 11 12 07 12 14 18 03 09 0A 22 2A 39 0D 2B 05 08 0A 15..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xa11;
      break;
    case 0xc:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>768</HorizontalActive>\n <HorizontalFrontPorch>20</HorizontalFrontPorch>\n <HorizontalBackPorch>20</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1024</VerticalActive>\n <VerticalFrontPorch>30</VerticalFrontPorch>\n <VerticalBackPorch>10</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n15 E0 00\n15 E1 93\n15 E2 65\n15 E3 F8\n15 E0 01\n15 00 01\n15 01 34\n15 03 11\n15 04 34\n15 0C 74\n15 17 00\n15 18 B1\n15 19 01\n15 1A 00\n15 1B B1\n15 1C 01\n15 1F 72\n15 20 2D\n15 21 2D\n15 22 0E\n15 37 19\n15 38 05\n15 39 08\n15 3A 12\n15 3C 90\n15 3D FF\n15 3E FF\n15 3F 7F\n15 40 05\n15 41 80\n15 42 9C\n15 43 1E\n15 44 0D\n15 45 28\n15 4B 04\n15 55 02\n15 56 01\n15 57 8D\n15 58 0A\n15 59 0A\n15 5A 30\n15 5B 19\n15 5D 7C\n15 5E 63\n15 5F 51\n15 60 44\n15 61 3E\n15 62 30\n15 63 33\n15 64 1D\n15 65 35\n15 66 34\n15 67 33\n15 68 52\n15 69 40\n15 6A 47\n15 6B 39\n15 6C 33\n15 6D 25\n15 6E 11\n15..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xdc8;
      break;
    case 0xd:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>8394icVideo</PanelName>\n<PanelDescription>8201ic video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1200</HorizontalActive>\n <HorizontalFrontPorch>6</HorizontalFrontPorch>\n <HorizontalBackPorch>5</HorizontalBackPorch>\n <HorizontalSyncPulse>5</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1920</VerticalActive>\n <VerticalFrontPorch>255</VerticalFrontPorch>\n <VerticalBackPorch>16</VerticalBackPorch>\n <VerticalSyncPulse>6</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n15 00 00\n39 FF 82 01 01\n15 00 80\n39 FF 82 01\n15 00 93\n15 C5 7A\n15 00 97\n15 C5 7A\n15 00 9E\n15 C5 0A\n15 00 9A\n15 C5 CD\n15 00 9C\n15 C5 CD\n15 00 B6\n39 C5 6B 6B\n15 00 B8\n39 C5 43 43\n15 00 00\n39 D8 32 32\n15 00 82\n15 C5 95\n15 00 83\n15 C5 07\n15 00 00\n39 E1 05 12 2A 3F 49 55 67 73 74 7F 7F 90 76 65 66 5B\n15 00 10\n39 E1 53 48 37 2D 26 10 07 00\n15 00 00\n39 E2 05 12 2A 3F 49 55 67 73 74 7F 7F 90 76 65 66 5B\n15 00 10\n39 E2 53 48 37 2D 26 10 07 00\n15 00 80\n15 A4 8C\n15 00 A0\n15 F3 10\n15 00 A1\n39 B3 04 B0\n15 00 A3\n39 B3 07 80\n15 00 A5\n39 B3 60 13\n15 00 D0..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0x138f;
      break;
    case 0xe:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>720</HorizontalActive>\n <HorizontalFrontPorch>32</HorizontalFrontPorch>\n <HorizontalBackPorch>26</HorizontalBackPorch>\n <HorizontalSyncPulse>12</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1920</VerticalActive>\n <VerticalFrontPorch>64</VerticalFrontPorch>\n <VerticalBackPorch>18</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 B9 83 10 2E\n15 E9 CD\n15 BB 01\n15 E9 00\n39 D1 67 2C FF 05\n39 BE 11 96 89\n39 D9 04 03 04\n39 B1 10 FA AF AF 33 33 B1 4D 2F 36 36 36 36 22 21 15 00\n39 B2 00 D0 27 80 00 14 40 2C 32 02 00 00 15 20 D7 00\n39 B4 98 A0 01 01 98 A0 68 50 01 C7 01 58 00 FF 00 FF\n39 BF FC 85 80\n39 D2 33 33\n39 D3 00 00 00 00 64 04 00 08 08 27 27 22 2F 15 15 04 04 32 10 13 00 13 32 10 1F 00 02 32 17 FD 00 10 00 00 20 30 01 55 21 38 01 55 0F\n39 E0 00 16 23 2B 2E 58 6A 6C 70 6A 7F 80 85 90 88 8B 95 A6 A6 52 5B 67 70 00 17 23 2B 31 58 68 6A 6C 64 78 7B 7B 85 7F 82 89..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xc6c;
      break;
    case 0xf:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>800</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>20</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1280</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x460000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n05 11\nFF 78\n05 29\nFF 3C\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n<BacklightType>1</BacklightType>\n<BacklightPmicControlType>2</BacklightPmicControlType>\n<DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x6ff;
      break;
    case 0x10:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>50</HorizontalFrontPorch>\n <HorizontalBackPorch>160</HorizontalBackPorch>\n <HorizontalSyncPulse>2</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>600</VerticalActive>\n <VerticalFrontPorch>12</VerticalFrontPorch>\n <VerticalBackPorch>23</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n<BacklightType>1</BacklightType>\n<BacklightPmicControlType>2</BacklightPmicControlType>\n<DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x6e7;
      break;
    case 0x11:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>720</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>35</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1280</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>16</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 B9 F1 12 87\n39 B2 40 03 78\n39 B3 10 10 28 28 03 FF 00 00 00 00\n15 B4 80\n39 B5 11 11\n39 B6 D0 D0\n39 B8 26 22 F0 63\n39 BA 33 81 05 F9 0E 0E 20 00 00 00 00 00 00 00 44 25 00 91 0A 00 00 01 4F 01 00 00 37\n15 BC 47\n39 BF 02 10 00 80 04\n39 C0 73 73 50 50 00 00 12 73 00\n39 C1 85 C0 32 32 77 F4 77 77 CC CC FF FF 11 11 00 00 32\n39 C7 10 00 0A 00 00 00 00 00 ED C7 00 A5\n39 C8 10 40 1E 03\n15 CC 0B\n39 E0 02 07 0B 29 30 38 41 36 06 0C 0D 13 15 13 14 11 18 00 07 0B 29 30 38 41 36 06 0C 0D 13 15 13 14 11 18\n39 E1 11 11 91 00 00 00 00\n39 E3 07 07 0B..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0xad7;
      break;
    case 0x12:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>720</HorizontalActive>\n <HorizontalFrontPorch>50</HorizontalFrontPorch>\n <HorizontalBackPorch>50</HorizontalBackPorch>\n <HorizontalSyncPulse>4</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1600</VerticalActive>\n <VerticalFrontPorch>16</VerticalFrontPorch>\n <VerticalBackPorch>16</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n39 F0 5A 59\n39 F1 A5 A6\n39 B0 65 00 00 56 33 33 33 33 21 00 00 77 00 00 0F\n39 B1 53 80 00 85 21 00 00 77 00 00 5F\n39 B2 37 09 08 8B 08 00 22 00 44 D9\n39 B3 23 1D 05 00 1C 1F 1E 0F 0D 13 11 00 00 00 00 00 00 00 00 00 00 00\n39 B4 23 1D 04 00 1C 1F 1E 0E 0C 12 10 00 00 00 00 00 00 00 00 00 00 00\n39 B6 42 42\n39 B7 01 01 09 0D 11 19 1D 15 00 25 21 00 00 00 00 02 F7 38\n39 B8 B4 52 02 CC\n39 BA 27 D3\n39 BD 43 0E 0E 4B 4B 28 1E\n39 C1 00 10 10 04 00 32 32 04\n39 C2 30 20\n39 C3 22 30\n39 C6 00 00 FF 00 00 FF 00 00\n39 C8 7C 69 5A 4E 4B 3C 40 29 42 40 ..." /* TRUNCATED STRING LITERAL */
      ;
      *(undefined4 *)(param_1 + 1) = 0x9c5;
      break;
    case 0x13:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>26</HorizontalFrontPorch>\n <HorizontalBackPorch>16</HorizontalBackPorch>\n <HorizontalSyncPulse>12</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>5</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x70d;
      break;
    case 0x14:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>120</HorizontalFrontPorch>\n <HorizontalBackPorch>120</HorizontalBackPorch>\n <HorizontalSyncPulse>8</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x710;
      break;
    case 0x15:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>160</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>600</VerticalActive>\n <VerticalFrontPorch>12</VerticalFrontPorch>\n <VerticalBackPorch>23</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n05 11\n05 29\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x71d;
      break;
    case 0x17:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      DAT_0005648c = FUN_00008f70();
      if (DAT_0005648c != -1) {
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1440</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>64</HorizontalBackPorch>\n <HorizontalSyncPulse>40</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1920</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>10</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x72e;
        break;
      }
    case 0x16:
    case 0x18:
    case 0x19:
    case 0x1a:
    case 0x1b:
    case 0x1c:
    case 0x1d:
    case 0x1e:
    case 0x1f:
    case 0x20:
    case 0x21:
    case 0x22:
    case 0x23:
    case 0x24:
    case 0x25:
    case 0x26:
switchD_000085ec_caseD_16:
      local_64[0] = '\x01';
      FUN_00008c50(param_1,iVar13,iVar14,iVar15);
      break;
    case 0x27:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      FUN_0000be60(param_1,iVar13);
      local_64[0] = '\'';
      break;
    default:
      switch(uVar2) {
      case 100:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920-</HorizontalActive>\n <HorizontalFrontPorch>36</HorizontalFrontPorch>\n <HorizontalBackPorch>36</HorizontalBackPorch>\n <HorizontalSyncPulse>36</HorizontalSyncPulse>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>32</VerticalFrontPorch>\n <VerticalBackPorch>8</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b7;
        break;
      case 0x65:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>24</VerticalFrontPorch>\n <VerticalBackPorch>8</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b6;
        break;
      case 0x66:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>24</VerticalFrontPorch>\n <VerticalBackPorch>8</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b6;
        break;
      case 0x67:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>30</HorizontalFrontPorch>\n <HorizontalBackPorch>32</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1920</VerticalActive>\n <VerticalFrontPorch>30</VerticalFrontPorch>\n <VerticalBackPorch>32</VerticalBackPorch>\n <VerticalSyncPulse>8</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x699;
        break;
      default:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        if (uVar2 != 0x56) goto switchD_000085ec_caseD_16;
        uVar12 = 0x6ec;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>2160</HorizontalActive>\n <HorizontalFrontPorch>24</HorizontalFrontPorch>\n <HorizontalBackPorch>120</HorizontalBackPorch>\n <HorizontalSyncPulse>16</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1440</VerticalActive>\n <VerticalFrontPorch>3</VerticalFrontPorch>\n <VerticalBackPorch>27</VerticalBackPorch>\n <VerticalSyncPulse>10</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x370000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        goto LAB_000087b0;
      }
    }
LAB_00008af4:
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: ChipType, %d, panel_type, %d\n");
    (**(code **)(DAT_000d0d40 + 0x58))(L"MipiConventerChip",&DAT_00056038,3,1,local_64);
    if ((iVar14 < iVar15) && ((int)uVar7 == 0)) {
      local_68[0] = 0;
    }
    else {
      local_68[0] = 3;
      if ((int)uVar7 != 0) {
        local_68[0] = 0;
      }
    }
    if ((int)uVar8 != 0) {
      local_68[0] = local_68[0] + 2;
    }
    local_68[0] = local_68[0] & 3;
    if (local_64[0] == 'g') {
      local_68[0] = 0;
    }
    (**(code **)(DAT_000d0d40 + 0x58))(L"ScreenRotation",&DAT_00056038,3,1,local_68);
    (**(code **)(DAT_000d0d40 + 0x58))(L"NDebug",&DAT_00056038,3,1,local_6c);
    FUN_00003660(0x80000000,(byte *)"NDebug : %d\n");
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: ChipType, %d, panel_type, %d isLandScreen, %d \n");
    return;
  }
  FUN_00008398();
  DAT_000d10c4 = uVar1;
  DAT_000d10c8 = iVar13;
  DAT_000d10cc = iVar14;
  DAT_000d10d0 = iVar15;
  DAT_000d10d4 = uVar17;
  DAT_000d10d8 = uVar11;
  DAT_000d10dc = uVar3;
  uVar6 = FUN_00007b9c();
  if (-1 < (int)uVar6) {
    local_64[0] = '\0';
    if (iVar15 == 0 && iVar14 == 0) {
      iVar15 = 0x438;
      iVar14 = 0x780;
    }
    else if ((iVar14 == 0x780) && (iVar15 == 0x4b0)) {
      if (iVar13 == 0xc) {
        uVar11 = 0x6ed;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>68</HorizontalFrontPorch>\n <HorizontalBackPorch>100</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1200</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>30</VerticalBackPorch>\n <VerticalSyncPulse>10</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
      }
      else if (iVar13 == 0xd) {
        uVar11 = 0x6ec;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>138</HorizontalFrontPorch>\n <HorizontalBackPorch>70</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1200</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>25</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
      }
      else {
        uVar11 = 0x6ea;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>48</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1200</VerticalActive>\n <VerticalFrontPorch>5</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
      }
      *(undefined4 *)(param_1 + 1) = uVar11;
      iVar14 = 0x780;
      iVar15 = 0x4b0;
      goto LAB_00008af4;
    }
    if (((iVar13 == 0x50) && (iVar14 == 0x780)) && (iVar15 == 0x438)) {
      iVar14 = 0x780;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>195</HorizontalFrontPorch>\n <HorizontalBackPorch>135</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>4</VerticalFrontPorch>\n <VerticalBackPorch>42</VerticalBackPorch>\n <VerticalSyncPulse>10</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      *(undefined4 *)(param_1 + 1) = 0x6ed;
    }
    goto LAB_00008af4;
  }
switchD_000085ec_caseD_2:
  uVar10 = FUN_00008ef4();
  if (-1 < (int)uVar10) {
    local_64[0] = '\x02';
    FUN_00008d70(param_1,iVar13,iVar14,iVar15);
    goto LAB_00008af4;
  }
  if ((uVar16 & 0xff) == 2) {
switchD_00008a44_caseD_2:
    FUN_00008d70(param_1,iVar13,iVar14,iVar15);
    goto LAB_00008af4;
  }
  if ((uVar16 & 0xff) != 1) {
    if ((uVar5 & 0xff) == 0) goto switchD_000085ec_caseD_7;
    goto switchD_000085ec_caseD_16;
  }
  goto switchD_000085ec_caseD_1;
}


//==== FUNC FUN_00008c50 @ 00008c50

void FUN_00008c50(undefined8 *param_1,int param_2,int param_3,int param_4)

{
  undefined4 uVar1;
  
  switch(param_2) {
  case 1:
    uVar1 = 0x8b9;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>200</HorizontalFrontPorch>\n <HorizontalBackPorch>50</HorizontalBackPorch>\n <HorizontalSyncPulse>130</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>45</VerticalBackPorch>\n <VerticalSyncPulse>8</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 04 00 00 00\n29 68 01 04 00 00 00\n29 6C 01 04 00 00 00\n29 70 01 04 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 01 00 A0 00\n29 54 04 82 00 32 00\n29 58 04 00 04 C8 00\n29 5C 04 08 00 2D 00\n29 60 04 00 03 14 00\n29 64 04 01 00 00 00\n29 A0 04 06 80 44 00\n29 A0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Ba..." /* TRUNCATED STRING LITERAL */
    ;
    break;
  case 2:
    uVar1 = 0x9e1;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>100</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>25</VerticalBackPorch>\n <VerticalSyncPulse>10</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 14 01 08 00 00 00\n29 3c 01 0c 00 0a 00\n29 64 01 0d 00 00 00\n29 68 01 0d 00 00 00\n29 6c 01 0d 00 00 00\n29 70 01 0d 00 00 00\n29 34 01 1f 00 00 00\n29 10 02 1f 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 00 01 f0 03\n29 54 04 14 00 64 00\n29 58 04 80 07 a0 00\n29 5c 04 0a 00 19 00\n29 60 04 38 04 0a 00\n29 64 04 01 00 00 00\n29 a0 04 06 80 44 00\n29 a0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 80 04 00 01 02 03\n29 84 04 04 07 05 08\n29 88 04 09 0a 0e 0f\n29 8c 04 0b 0c 0d 10\n29 90 04 16 17 11 12\n29 94 04 13 14 15 1b\n29 98 04 18 1..." /* TRUNCATED STRING LITERAL */
    ;
    break;
  case 3:
    uVar1 = 0x956;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1200</HorizontalActive>\n <HorizontalFrontPorch>100</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>14</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1600</VerticalActive>\n <VerticalFrontPorch>5</VerticalFrontPorch>\n <VerticalBackPorch>3</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 06 00 05 00\n29 14 01 04 00 00 00\n29 64 01 06 00 00 00\n29 68 01 06 00 00 00\n29 6C 01 06 00 00 00\n29 70 01 06 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 00 01 F0 03\n29 54 04 0E 00 28 00\n29 58 04 B0 04 14 00\n29 5C 04 02 00 03 00\n29 60 04 40 06 05 00\n29 64 04 01 00 00 00\n29 A0 04 2D 80 44 00\n29 A0 04 2D 80 04 00\nff 70\n29 04 05 04 00 00 00\n29 9C 04 33 04 00 00\nff 78\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 80 04 00 01 02 03\n2..." /* TRUNCATED STRING LITERAL */
    ;
    break;
  case 4:
    uVar1 = 0x8b9;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>130</HorizontalFrontPorch>\n <HorizontalBackPorch>54</HorizontalBackPorch>\n <HorizontalSyncPulse>136</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>10</VerticalBackPorch>\n <VerticalSyncPulse>8</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 02 00 00 00\n29 68 01 02 00 00 00\n29 6C 01 02 00 00 00\n29 70 01 02 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 01 01 F0 03\n29 54 04 0A 00 50 00\n29 58 04 00 04 2D 00\n29 5C 04 04 00 15 00\n29 60 04 00 03 08 00\n29 64 04 01 00 00 00\n29 A0 04 2D 80 44 00\n29 A0 04 2D 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Ba..." /* TRUNCATED STRING LITERAL */
    ;
    break;
  default:
    if ((param_3 == 0x500) && (param_4 == 800)) {
      uVar1 = 0x95c;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>64</HorizontalFrontPorch>\n <HorizontalBackPorch>60</HorizontalBackPorch>\n <HorizontalSyncPulse>4</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>800</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>4</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 03 00 00 00\n29 68 01 03 00 00 00\n29 6C 01 03 00 00 00\n29 70 01 03 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 01 00 A0 00\n29 54 04 04 00 3C 00\n29 58 04 00 05 40 00\n29 5C 04 04 00 04 00\n29 60 04 20 03 08 00\n29 64 04 01 00 00 00\n29 A0 04 06 80 44 00\n29 A0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 50 04 00 01 F0 03\n29 80 04 00 01 0..." /* TRUNCATED STRING LITERAL */
      ;
    }
    else if ((param_3 == 0x780) && (param_4 == 0x2d0)) {
      uVar1 = 0x944;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>44</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>5</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x280000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 06 00 05 00\n29 14 01 04 00 00 00\n29 64 01 06 00 00 00\n29 68 01 06 00 00 00\n29 6C 01 06 00 00 00\n29 70 01 06 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 01 01 A0 00\n29 54 04 18 00 28 00\n29 58 04 80 07 2C 00\n29 5C 04 03 00 05 00\n29 60 04 D0 02 08 00\n29 64 04 01 00 00 00\n29 A0 04 06 84 44 00\n29 A0 04 06 84 04 00\n29 04 05 04 00 00 00\n29 80 04 00 01 02 03\n29 84 04 04 07 05 08\n29 88 04 09 0A 0E 0F\n29 8C 04 0B 0C 0D 10\n29 90 04 16 17 11 12\n29 94 04 13 14 15 1B\n29 98 04 18 19 1A 0..." /* TRUNCATED STRING LITERAL */
      ;
    }
    else if ((param_3 == 0x578) && (param_4 == 0x41a)) {
      uVar1 = 0x8b4;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1400</HorizontalActive>\n <HorizontalFrontPorch>64</HorizontalFrontPorch>\n <HorizontalBackPorch>60</HorizontalBackPorch>\n <HorizontalSyncPulse>36</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1050</VerticalActive>\n <VerticalFrontPorch>13</VerticalFrontPorch>\n <VerticalBackPorch>10</VerticalBackPorch>\n <VerticalSyncPulse>7</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 08 00 06 00\n29 14 01 05 00 00 00\n29 64 01 07 00 00 00\n29 68 01 07 00 00 00\n29 6C 01 07 00 00 00\n29 70 01 07 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 00 00 F0 03\n29 54 04 24 00 3C 00\n29 58 04 78 05 40 00\n29 5C 04 07 00 0A 00\n29 60 04 1A 04 0D 00\n29 64 04 01 00 00 00\n29 A0 04 06 80 44 00\n29 A0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Bac..." /* TRUNCATED STRING LITERAL */
      ;
    }
    else if (param_2 == 0x12) {
      uVar1 = 0x961;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>130</HorizontalFrontPorch>\n <HorizontalBackPorch>54</HorizontalBackPorch>\n <HorizontalSyncPulse>136</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>20</VerticalFrontPorch>\n <VerticalBackPorch>10</VerticalBackPorch>\n <VerticalSyncPulse>8</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 02 00 00 00\n29 68 01 02 00 00 00\n29 6C 01 02 00 00 00\n29 70 01 02 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 01 01 F0 03\n29 54 04 0A 00 50 00\n29 58 04 00 04 2D 00\n29 5C 04 04 00 15 00\n29 60 04 00 03 08 00\n29 64 04 01 00 00 00\n29 A0 04 2D 80 44 00\n29 A0 04 2D 80 04 00\n29 04 05 04 00 00 00\n29 50 04 01 01 F0 03\n29 80 04 00 01 02 03\n29 84 04 04 07 05 08\n29 88 04 09 0A 0E 0F\n29 8C 04 0B 0C 0D 10\n29 90 04 16 17 11 12\n29 94 04 13 14 ..." /* TRUNCATED STRING LITERAL */
      ;
    }
    else {
      uVar1 = 0x95f;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 04 00 00 00\n29 68 01 04 00 00 00\n29 6C 01 04 00 00 00\n29 70 01 04 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 21 01 FA 03\n29 54 04 0A 00 50 00\n29 58 04 00 04 91 00\n29 5C 04 04 00 15 00\n29 60 04 00 03 08 00\n29 64 04 01 00 00 00\n29 A0 04 06 80 44 00\n29 A0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 50 04 20 01 FA 03\n29 80 04 00 0..." /* TRUNCATED STRING LITERAL */
      ;
    }
    break;
  case 6:
    uVar1 = 0x94a;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>72</HorizontalFrontPorch>\n <HorizontalBackPorch>78</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>800</VerticalActive>\n <VerticalFrontPorch>15</VerticalFrontPorch>\n <VerticalBackPorch>18</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 3C 01 06 00 05 00\n29 14 01 04 00 00 00\n29 64 01 04 00 00 00\n29 68 01 04 00 00 00\n29 6C 01 04 00 00 00\n29 70 01 04 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00 00 00\n29 04 02 01 00 00 00\n29 50 04 00 01 F0 03\n29 54 04 0A 00 4E 00\n29 58 04 00 05 48 00\n29 5C 04 05 00 12 00\n29 60 04 20 03 0F 00\n29 64 04 01 00 00 00\n29 A0 04 06 80 44 00\n29 A0 04 06 80 04 00\n29 04 05 04 00 00 00\n29 9C 04 31 00 00 00\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 80 04 00 01 02 03\n29 84 04 04 0..." /* TRUNCATED STRING LITERAL */
    ;
  }
  *(undefined4 *)(param_1 + 1) = uVar1;
  return;
}


//==== FUNC FUN_00008d70 @ 00008d70

void FUN_00008d70(undefined8 *param_1,int param_2,int param_3,int param_4)

{
  undefined4 uVar1;
  
  if (0 < param_3 && 0 < param_4) {
    if ((param_3 == 0x500) && (param_4 == 800)) {
      *(undefined4 *)(param_1 + 1) = 0x7dd;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>30</HorizontalFrontPorch>\n <HorizontalBackPorch>30</HorizontalBackPorch>\n <HorizontalSyncPulse>30</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>800</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>8</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 20\n29 22 35\n29 23 1E\n29 24 1E\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 08\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 4F\n29 56 92\n29 6B 32\n29 69 4B\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      return;
    }
    if ((param_3 == 0x500) && (param_4 == 0x1e0)) {
      *(undefined4 *)(param_1 + 1) = 0x7e0;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>170</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>40</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>480</VerticalActive>\n <VerticalFrontPorch>40</VerticalFrontPorch>\n <VerticalBackPorch>40</VerticalBackPorch>\n <VerticalSyncPulse>20</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x460000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 E0\n29 22 15\n29 23 AA\n29 24 28\n29 25 50\n29 26 00\n29 27 28\n29 28 14\n29 29 28\n29 34 80\n29 36 AA\n29 B5 A0\n29 5C FF\n29 13 4F\n29 56 92\n29 6B 32\n29 69 4B\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      return;
    }
    if ((param_3 == 0x400) && (param_4 == 600)) {
      if (param_2 == 0xf) {
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>160</HorizontalBackPorch>\n <HorizontalSyncPulse>24</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>600</VerticalActive>\n <VerticalFrontPorch>12</VerticalFrontPorch>\n <VerticalBackPorch>65</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x460000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 58\n29 22 24\n29 23 A0\n29 24 18\n29 25 A0\n29 26 00\n29 27 0C\n29 28 02\n29 29 41\n29 34 80\n29 36 A0\n29 B5 A0\n29 5C FF\n29 13 10\n29 56 92\n29 6B 32\n29 69 4B\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
        *(undefined4 *)(param_1 + 1) = 0x7e0;
        FUN_00003660(0x80000000,(byte *)"ScreenChip xmldata_icn6202_cheku_1024x600 : %s");
        return;
      }
      *(undefined4 *)(param_1 + 1) = 0x83d;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>125</HorizontalFrontPorch>\n <HorizontalBackPorch>55</HorizontalBackPorch>\n <HorizontalSyncPulse>5</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>600</VerticalActive>\n <VerticalFrontPorch>96</VerticalFrontPorch>\n <VerticalBackPorch>43</VerticalBackPorch>\n <VerticalSyncPulse>6</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 58\n29 22 24\n29 23 7D\n29 24 05\n29 25 37\n29 26 00\n29 27 60\n29 28 06\n29 29 2B\n29 34 80\n29 36 7D\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 31\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <Disp..." /* TRUNCATED STRING LITERAL */
      ;
      return;
    }
    if ((param_3 == 0x500) && (param_4 == 0x2d0)) {
      if (param_2 == 7) {
        uVar1 = 0x7db;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>72</HorizontalFrontPorch>\n <HorizontalBackPorch>88</HorizontalBackPorch>\n <HorizontalSyncPulse>20</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>35</VerticalFrontPorch>\n <VerticalBackPorch>23</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x460000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 D0\n29 22 25\n29 23 48\n29 24 58\n29 25 14\n29 26 00\n29 27 23\n29 28 03\n29 29 17\n29 34 80\n29 36 48\n29 B5 A0\n29 5C FF\n29 13 10\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
      }
      else if (param_2 == 0x10) {
        uVar1 = 0x83e;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>80</HorizontalFrontPorch>\n <HorizontalBackPorch>110</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>8</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 D0\n29 22 25\n29 23 50\n29 24 0A\n29 25 6E\n29 26 00\n29 27 0A\n29 28 08\n29 29 14\n29 34 80\n29 36 50\n29 B5 A0\n29 5C FF\n29 13 10\n29 56 92\n29 6B 32\n29 69 4C\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <Dis..." /* TRUNCATED STRING LITERAL */
        ;
      }
      else {
        uVar1 = 0x7dd;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>95</HorizontalFrontPorch>\n <HorizontalBackPorch>95</HorizontalBackPorch>\n <HorizontalSyncPulse>1</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>17</VerticalFrontPorch>\n <VerticalBackPorch>16</VerticalBackPorch>\n <VerticalSyncPulse>1</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 D0\n29 22 25\n29 23 5F\n29 24 01\n29 25 5F\n29 26 00\n29 27 11\n29 28 01\n29 29 10\n29 34 80\n29 36 5F\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 90\n29 6B 21\n29 69 25\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
        ;
      }
      goto LAB_00008e18;
    }
    if ((param_3 == 0x780) && (param_4 == 0x2d0)) {
      uVar1 = 0x7da;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>32</HorizontalFrontPorch>\n <HorizontalBackPorch>10</HorizontalBackPorch>\n <HorizontalSyncPulse>19</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>7</VerticalFrontPorch>\n <VerticalBackPorch>13</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 20\n29 24 13\n29 25 0A\n29 26 00\n29 27 07\n29 28 05\n29 29 0D\n29 34 80\n29 36 20\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
      ;
      goto LAB_00008e18;
    }
  }
  if (param_2 == 1) {
    uVar1 = 0x7de;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>38</HorizontalBackPorch>\n <HorizontalSyncPulse>90</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>24</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 00\n29 22 34\n29 23 A0\n29 24 5A\n29 25 26\n29 26 00\n29 27 08\n29 28 04\n29 29 15\n29 34 80\n29 36 A0\n29 B5 A0\n29 5C FF\n29 13 4F\n29 56 92\n29 6B 31\n29 69 37\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
  }
  else if (param_2 == 0x11) {
    uVar1 = 0x7e0;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>130</HorizontalFrontPorch>\n <HorizontalBackPorch>130</HorizontalBackPorch>\n <HorizontalSyncPulse>60</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>11</VerticalFrontPorch>\n <VerticalBackPorch>23</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 00\n29 22 34\n29 23 82\n29 24 3C\n29 25 82\n29 26 00\n29 27 0B\n29 28 04\n29 29 17\n29 34 80\n29 36 82\n29 B5 A0\n29 5C FF\n29 13 10\n29 56 92\n29 6B 32\n29 69 4B\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
  }
  else {
    uVar1 = 0x7de;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 7A C1\n29 20 00\n29 21 00\n29 22 34\n29 23 91\n29 24 0A\n29 25 50\n29 26 00\n29 27 08\n29 28 04\n29 29 15\n29 34 80\n29 36 91\n29 B5 A0\n29 5C FF\n29 13 4F\n29 56 92\n29 6B 32\n29 69 4B\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 5F\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
  }
LAB_00008e18:
  *(undefined4 *)(param_1 + 1) = uVar1;
  return;
}


//==== FUNC FUN_00008ef4 @ 00008ef4

undefined8 FUN_00008ef4(void)

{
  char cVar1;
  
  cVar1 = FUN_00007fd0(0x2d);
  FUN_00003660(0x80000000,(byte *)"InitICN6202:0x5A:0x00 = %02x\n");
  if (cVar1 != -0x3f) {
    cVar1 = FUN_00007fd0(0x2c);
    FUN_00003660(0x80000000,(byte *)"InitICN6202:0x58:0x00 = %02x\n");
    if (cVar1 != -0x3f) {
      return 0xffffffff;
    }
  }
  return 0;
}


//==== FUNC FUN_00008f70 @ 00008f70

undefined1 FUN_00008f70(void)

{
  undefined1 uVar1;
  
  FUN_00008fe0();
  uVar1 = FUN_00008ffc();
  FUN_00008ffc();
  FUN_00008ffc();
  FUN_00003660(0x80000000,(byte *)"LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n");
  return uVar1;
}


//==== FUNC FUN_00008fe0 @ 00008fe0

void FUN_00008fe0(void)

{
  FUN_00007fe8(0x2d);
  return;
}


//==== FUNC FUN_00008ffc @ 00008ffc

undefined1 FUN_00008ffc(void)

{
  undefined1 uVar1;
  
  uVar1 = FUN_00007fd0(0x2d);
  return uVar1;
}


//==== FUNC FUN_00009010 @ 00009010

int FUN_00009010(void)

{
  undefined1 uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  
  FUN_00008fe0();
  uVar1 = FUN_00008ffc();
  uVar2 = FUN_00008ffc();
  uVar3 = FUN_00008ffc();
  return (int)(DAT_00044ca0 / (float)CONCAT21(CONCAT11(uVar1,uVar2),uVar3) + 0.5);
}


//==== FUNC FUN_0000907c @ 0000907c

uint FUN_0000907c(undefined1 param_1)

{
  byte bVar1;
  uint uVar2;
  
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(0x50);
  FUN_00008fe0();
  switch(param_1) {
  case 0:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 1:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 2:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 3:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 4:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 5:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 6:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 7:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 8:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 9:
    bVar1 = FUN_00008ffc();
    uVar2 = (uint)bVar1;
    break;
  case 10:
    bVar1 = FUN_00008ffc();
    return bVar1 & 1;
  case 0xb:
    bVar1 = FUN_00008ffc();
    return bVar1 & 2;
  default:
    return 0;
  }
  bVar1 = FUN_00008ffc();
  return (uint)bVar1 | uVar2 << 8;
}


//==== FUNC FUN_000091e8 @ 000091e8

void FUN_000091e8(undefined2 *param_1)

{
  uint uVar1;
  int iVar2;
  
  uVar1 = FUN_0000907c(0);
  param_1[4] = (short)uVar1;
  uVar1 = FUN_0000907c(1);
  param_1[3] = (short)uVar1;
  uVar1 = FUN_0000907c(2);
  *param_1 = (short)uVar1;
  uVar1 = FUN_0000907c(3);
  param_1[1] = (short)uVar1;
  uVar1 = FUN_0000907c(4);
  param_1[2] = (short)uVar1;
  uVar1 = FUN_0000907c(5);
  param_1[9] = (short)uVar1;
  uVar1 = FUN_0000907c(6);
  param_1[8] = (short)uVar1;
  uVar1 = FUN_0000907c(7);
  param_1[5] = (short)uVar1;
  uVar1 = FUN_0000907c(8);
  param_1[6] = (short)uVar1;
  uVar1 = FUN_0000907c(9);
  param_1[7] = (short)uVar1;
  uVar1 = FUN_0000907c(10);
  *(char *)((long)param_1 + 0x19) = (char)uVar1;
  uVar1 = FUN_0000907c(0xb);
  *(char *)(param_1 + 0xd) = (char)uVar1;
  iVar2 = FUN_00009010();
  *(char *)(param_1 + 0xc) = (char)iVar2;
  return;
}


//==== FUNC FUN_0000929c @ 0000929c

void FUN_0000929c(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009338 @ 00009338

void FUN_00009338(void)

{
  int iVar1;
  
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"Mipi Rx PixClk: %ld\n");
  if ((DAT_000d1104 >> 8 < 0x55f) && (DAT_000d1104 >> 7 < 0x55f)) {
    if (DAT_000d1104 >> 6 < 0x55f) {
      if (DAT_000d1104 >> 5 < 0x55f) {
        FUN_00008fe0();
        iVar1 = 0x10;
      }
      else {
        FUN_00008fe0();
        iVar1 = 8;
      }
    }
    else {
      FUN_00008fe0();
      iVar1 = 4;
    }
  }
  else {
    FUN_00008fe0();
    iVar1 = 2;
  }
  DAT_000d10e4 = (DAT_000d1104 * iVar1) / 25000;
  DAT_000d10ec = (char)DAT_000d10e4 + '\x01';
  DAT_000d10ed = (char)DAT_000d10e4 + -1;
  DAT_000d10e8 = (((DAT_000d1104 * iVar1) / 0x19) % 1000) * 0x4000;
  FUN_0000929c();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(1);
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000947c @ 0000947c

bool FUN_0000947c(void)

{
  bool bVar1;
  byte bVar2;
  uint uVar3;
  
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  if (DAT_000d1104 >> 5 < 0x55f) {
    FUN_00008fe0();
    FUN_00008fe0();
  }
  else {
    FUN_00008fe0();
    FUN_00008fe0();
  }
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(10);
  uVar3 = 0;
  do {
    FUN_00010d3c(100);
    uVar3 = uVar3 + 1;
    FUN_00008ffc();
    FUN_00003660(0x80000000,(byte *)"PCR unstable M = 0x%02x\n");
    if (0x13 < uVar3) break;
    bVar2 = FUN_00008ffc();
  } while ((~bVar2 & 0x18) != 0);
  bVar2 = FUN_00008ffc();
  bVar1 = (~bVar2 & 0x18) != 0;
  if (bVar1) {
    FUN_00003660(0x80000000,(byte *)"LT9211 pcr unstable\n");
  }
  return !bVar1;
}


//==== FUNC FUN_000096b4 @ 000096b4

void FUN_000096b4(void)

{
  if (DAT_000d1115 - 0x11 < 0x3f) {
    FUN_00003660(0x80000000,(byte *)"Set Mipi Rx Settle: 0x%02x\n");
    FUN_00008fe0();
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Set Mipi Rx Settle: 0x0e\n");
    FUN_00008fe0();
  }
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009738 @ 00009738

void FUN_00009738(void)

{
  FUN_00008fe0();
  DAT_000d1115 = FUN_00008ffc();
  DAT_000d1119 = FUN_00008ffc();
  DAT_000d1116 = FUN_00008ffc();
  DAT_000d111a = FUN_00008ffc();
  DAT_000d1117 = FUN_00008ffc();
  DAT_000d111b = FUN_00008ffc();
  DAT_000d1118 = FUN_00008ffc();
  DAT_000d111c = FUN_00008ffc();
  FUN_00003660(0x80000000,(byte *)"Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n");
  FUN_00003660(0x80000000,(byte *)"Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n");
  return;
}


//==== FUNC FUN_00009800 @ 00009800

void FUN_00009800(void)

{
  undefined1 uVar1;
  undefined1 uVar2;
  byte bVar3;
  
  FUN_00008fe0();
  uVar1 = FUN_00008ffc();
  uVar2 = FUN_00008ffc();
  DAT_000d1110 = CONCAT11(uVar1,uVar2);
  bVar3 = FUN_00008ffc();
  DAT_000d1112 = bVar3 & 0xf;
  DAT_000d1113 = FUN_00008ffc();
  uVar1 = FUN_00008ffc();
  uVar2 = FUN_00008ffc();
  DAT_000d110e = CONCAT11(uVar1,uVar2);
  DAT_000d110c = DAT_000d110e;
  switch(DAT_000d1112) {
  case 1:
  case 0xe:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 2.5);
    break;
  case 2:
    DAT_000d110e = DAT_000d110e / 3;
    break;
  case 3:
  case 7:
    DAT_000d110e = DAT_000d110e >> 1;
    break;
  case 4:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 3.75);
    break;
  case 5:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 4.5);
    break;
  case 6:
  case 10:
    DAT_000d110e = DAT_000d110e / 3;
    break;
  case 8:
  case 9:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 2.25);
    break;
  case 0xb:
    break;
  case 0xc:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 1.25);
    break;
  case 0xd:
    DAT_000d110e = (ushort)(int)((double)DAT_000d110e / 1.5);
    break;
  default:
    DAT_000d110e = DAT_000d110e / 3;
  }
  return;
}


//==== FUNC FUN_00009948 @ 00009948

undefined8 FUN_00009948(void)

{
  undefined8 uVar1;
  
  FUN_00009738();
  FUN_000096b4();
  FUN_00009800();
  if ((DAT_000d110e < 400) || (DAT_000d1110 < 400)) {
    FUN_00003660(0x80000000,(byte *)"RX No Video Get\n");
    uVar1 = 0;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"hact = %d\n");
    FUN_00003660(0x80000000,(byte *)"vact = %d\n");
    FUN_00003660(0x80000000,(byte *)"fmt = 0x%02x\n");
    FUN_00003660(0x80000000,(byte *)"pa_lpn = 0x%02x\n");
    uVar1 = 1;
  }
  return uVar1;
}


//==== FUNC FUN_000099f4 @ 000099f4

void FUN_000099f4(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009ad0 @ 00009ad0

undefined8 FUN_00009ad0(void)

{
  uint uVar1;
  bool bVar2;
  bool bVar3;
  int iVar4;
  
  if ((DAT_000d110e == DAT_00056494) && (DAT_000d1110 == DAT_0005649e)) {
    iVar4 = FUN_00009010();
    DAT_000d1114 = (byte)iVar4;
    FUN_00003660(0x80000000,(byte *)"FrameRate = %bd\n");
    uVar1 = DAT_000564a2 + 3;
    bVar2 = false;
    bVar3 = false;
    if ((int)(DAT_000564a2 - 3) < (int)(uint)DAT_000d1114) {
      bVar3 = DAT_000d1114 <= uVar1;
      bVar2 = uVar1 == DAT_000d1114;
    }
    if (bVar3 && !bVar2) {
      DAT_000d10f4 = CONCAT22(DAT_00056494,DAT_00056492);
      DAT_000d10f0 = CONCAT22(DAT_00056490,DAT_0005648e);
      DAT_000d1102 = DAT_000564a0;
      DAT_000d1100 = DAT_0005649e;
      DAT_000d10f8 = CONCAT22(DAT_00056498,DAT_00056496);
      DAT_000d10fc = CONCAT22(DAT_0005649c,DAT_0005649a);
      DAT_000d1104 = ((uint)DAT_000564a0 * (uint)DAT_00056496 * (uint)DAT_000564a2) / 1000;
      FUN_000099f4();
      FUN_00003660(0x80000000,(byte *)"Video Timing Set %dx%d_%bd\n");
      return 1;
    }
  }
  return 0;
}


//==== FUNC FUN_00009c20 @ 00009c20

undefined8 FUN_00009c20(undefined1 param_1)

{
  undefined8 uVar1;
  
  uVar1 = 1;
  switch(param_1) {
  case 1:
  case 0xe:
    uVar1 = 7;
    break;
  case 2:
    uVar1 = 8;
    break;
  case 3:
    uVar1 = 6;
    break;
  case 4:
    uVar1 = 2;
    break;
  case 5:
    uVar1 = 3;
    break;
  case 6:
    uVar1 = 9;
    break;
  case 8:
    uVar1 = 0;
  }
  FUN_00003660(0x80000000,(byte *)"MipiRx Input Format: %s\n");
  return uVar1;
}


//==== FUNC FUN_00009cb0 @ 00009cb0

void FUN_00009cb0(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"Mipi DSI Input\n");
  return;
}


//==== FUNC FUN_00009cf0 @ 00009cf0

void FUN_00009cf0(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009d8c @ 00009d8c

void FUN_00009d8c(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009df8 @ 00009df8

void FUN_00009df8(void)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"MIPI Input PortA\n");
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009eec @ 00009eec

void FUN_00009eec(undefined1 param_1)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  switch(param_1) {
  case 0:
    FUN_00008ffc();
    break;
  case 1:
    FUN_00008ffc();
    break;
  case 2:
    FUN_00008ffc();
    break;
  case 3:
    FUN_00008ffc();
    break;
  default:
    return;
  }
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_00009f90 @ 00009f90

void FUN_00009f90(undefined1 param_1)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  switch(param_1) {
  case 0:
    break;
  case 1:
    break;
  case 2:
    break;
  case 3:
    break;
  case 4:
    FUN_00008fe0();
  case 5:
    break;
  case 6:
    break;
  default:
    return;
  }
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a044 @ 0000a044

void FUN_0000a044(undefined1 param_1)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  switch(param_1) {
  case 0:
    FUN_00008ffc();
    FUN_00008fe0();
    FUN_00008ffc();
    break;
  case 1:
    FUN_00008ffc();
    FUN_00008fe0();
    FUN_00008ffc();
    break;
  case 2:
    FUN_00008ffc();
    break;
  case 3:
    FUN_00008ffc();
    break;
  default:
    FUN_00008ffc();
  }
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a11c @ 0000a11c

void FUN_0000a11c(char param_1)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  if (param_1 == '\x01') {
    FUN_00008ffc();
  }
  else {
    if (param_1 != '\0') {
      return;
    }
    FUN_00008ffc();
  }
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a194 @ 0000a194

uint FUN_0000a194(void)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(5);
  FUN_00008fe0();
  bVar1 = FUN_00008ffc();
  bVar2 = FUN_00008ffc();
  bVar3 = FUN_00008ffc();
  FUN_00008ffc();
  FUN_00008fe0();
  return (uint)bVar3 | ((uint)bVar2 | (bVar1 & 0xf) << 8) << 8;
}


//==== FUNC FUN_0000a22c @ 0000a22c

void FUN_0000a22c(void)

{
  FUN_00009cb0();
  FUN_00009cf0();
  return;
}


//==== FUNC FUN_0000a240 @ 0000a240

byte FUN_0000a240(void)

{
  byte bVar1;
  
  FUN_00008fe0();
  bVar1 = FUN_00008ffc();
  return bVar1 & 1;
}


//==== FUNC FUN_0000a268 @ 0000a268

void FUN_0000a268(void)

{
  bool bVar1;
  byte bVar2;
  undefined8 uVar3;
  
  FUN_00009df8();
  FUN_00009d8c();
  FUN_00009eec(3);
  FUN_00009f90(5);
  FUN_0000a044(1);
  FUN_0000a22c();
  FUN_00010d3c(100);
  uVar3 = FUN_00009948();
  if (((uint)uVar3 & 0xff) == 1) {
    uVar3 = FUN_00009c20(DAT_000d1112);
    DAT_000d1121 = (undefined1)uVar3;
    uVar3 = FUN_00009ad0();
    if (((uint)uVar3 & 0xff) != 1) {
      FUN_00003660(0x80000000,(byte *)"No Video Timing Matched\n");
    }
  }
  FUN_00010d3c(100);
  FUN_00009338();
  bVar1 = FUN_0000947c();
  if (bVar1) {
    FUN_00003660(0x80000000,(byte *)"LT9211 pcr stable\n");
    FUN_00009eec(1);
    FUN_00009f90(1);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"LT9211 pcr stable error\n");
  }
  FUN_00010d3c(100);
  bVar2 = FUN_0000a240();
  if (bVar2 == 1) {
    FUN_00003660(0x80000000,(byte *)"Video Check Stable\n");
    return;
  }
  return;
}


//==== FUNC FUN_0000a36c @ 0000a36c

void FUN_0000a36c(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(2);
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"LVDS Tx Video Out\n");
  return;
}


//==== FUNC FUN_0000a3b4 @ 0000a3b4

void FUN_0000a3b4(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"LVDS Output PortA&B\n");
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a4e4 @ 0000a4e4

void FUN_0000a4e4(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a508 @ 0000a508

void FUN_0000a508(void)

{
  uint uVar1;
  
  uVar1 = DAT_000d1104 * 7;
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  FUN_00008fe0();
  if ((DAT_000d1104 >> 5 < 0x271) || (DAT_000d1104 >> 6 < 0x271)) {
    FUN_00008fe0();
  }
  else if (DAT_000d1104 >> 7 < 0x271) {
    FUN_00008fe0();
  }
  else if (DAT_000d1104 < 160000) {
    FUN_00008fe0();
  }
  else if (DAT_000d1104 < 320000) {
    FUN_00008fe0();
  }
  else {
    FUN_00008fe0();
  }
  FUN_00008fe0();
  if (uVar1 >> 0xb < 0x271) {
    if (uVar1 >> 10 < 0x271) {
      if (uVar1 < 320000) {
        if (uVar1 < 160000) {
          FUN_00008fe0();
        }
        else {
          FUN_00008fe0();
        }
      }
      else {
        FUN_00008fe0();
      }
    }
    else {
      FUN_00008fe0();
    }
  }
  else {
    FUN_00008fe0();
  }
  FUN_00008fe0();
  if (DAT_000d1104 < 0x249f1) {
    FUN_00008fe0();
  }
  else {
    FUN_00008fe0();
  }
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00003660(0x80000000,
               (byte *)
               "ulPclk_Khz: %ld, ucPreDiv: %bd, ucSericlkDiv: %bd, ucPixClkDiv: %.1f, ucDivSet: %bd\n"
              );
  return;
}


//==== FUNC FUN_0000a79c @ 0000a79c

bool FUN_0000a79c(void)

{
  bool bVar1;
  byte bVar2;
  uint uVar3;
  
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00010d3c(1);
  FUN_00008fe0();
  uVar3 = 0;
  do {
    FUN_00008fe0();
    FUN_00008fe0();
    FUN_00008fe0();
    FUN_00010d3c(0x14);
    uVar3 = uVar3 + 1;
    if (2 < uVar3) break;
    bVar2 = FUN_00008ffc();
  } while ((bVar2 & 1) == 0);
  bVar2 = FUN_00008ffc();
  bVar1 = (bVar2 >> 2 & 1) != 0;
  if (bVar1) {
    FUN_00003660(0x80000000,(byte *)"Tx Pll Lock\n");
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Tx Pll Unlocked\n");
  }
  return bVar1;
}


//==== FUNC FUN_0000a874 @ 0000a874

void FUN_0000a874(void)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a8b0 @ 0000a8b0

void FUN_0000a8b0(void)

{
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  FUN_00003660(0x80000000,(byte *)"Data Format: VESA\n");
  FUN_00003660(0x80000000,(byte *)"ColorSpace: RGB\n");
  FUN_00003660(0x80000000,(byte *)"ColorDepth: 8Bit\n");
  FUN_00008ffc();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000a950 @ 0000a950

void FUN_0000a950(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000aa10 @ 0000aa10

void FUN_0000aa10(void)

{
  FUN_00008fe0();
  FUN_00008fe0();
  FUN_00008ffc();
  FUN_00008fe0();
  return;
}


//==== FUNC FUN_0000aa64 @ 0000aa64

void FUN_0000aa64(void)

{
  DAT_000d1104 = FUN_0000a194();
  return;
}


//==== FUNC FUN_0000aa88 @ 0000aa88

void FUN_0000aa88(void)

{
  FUN_0000a874();
  FUN_0000a8b0();
  FUN_0000a950();
  FUN_0000aa10();
  FUN_0000a36c();
  FUN_00003660(0x80000000,(byte *)"Csc Set:    RGB\n");
  return;
}


//==== FUNC FUN_0000aaac @ 0000aaac

void FUN_0000aaac(void)

{
  FUN_0000a11c('\0');
  FUN_0000a3b4();
  FUN_0000aa64();
  FUN_0000a4e4();
  FUN_0000a508();
  FUN_0000a79c();
  FUN_000091e8((undefined2 *)&DAT_000d1124);
  FUN_0000aa88();
  return;
}


//==== FUNC FUN_0000aae4 @ 0000aae4

void FUN_0000aae4(void)

{
  if ((DAT_000d10e0 == 0x17) && (DAT_0005648c != -1)) {
    FUN_00003660(0x80000000,(byte *)"==============lt9211d_mipi2lvds_init============\n");
    FUN_0000a268();
    FUN_0000aaac();
    return;
  }
  return;
}


//==== FUNC FUN_0000ab2c @ 0000ab2c

undefined8 FUN_0000ab2c(undefined8 param_1,int param_2)

{
  bool bVar1;
  char cVar2;
  long lVar3;
  uint uVar4;
  
  cVar2 = FUN_00007fd0(0x2c);
  FUN_00003660(0x80000000,(byte *)0x4523f);
  if ((cVar2 == -0x56) || (cVar2 == 'U')) {
    bVar1 = false;
  }
  else {
    bVar1 = true;
  }
  uVar4 = 0x2d;
  cVar2 = FUN_00007fd0(0x2d);
  FUN_00003660(0x80000000,(byte *)"InitGM8775:0x5A:0x00 = %02x\n");
  if ((cVar2 != 'U') && (cVar2 != -0x56)) {
    if (bVar1) {
      return 0xffffffff;
    }
    uVar4 = 0x2c;
  }
  if (param_2 == 5) {
    for (lVar3 = 0; lVar3 != 0x22; lVar3 = lVar3 + 1) {
      FUN_00007fe8(uVar4);
    }
  }
  return 0;
}


//==== FUNC FUN_0000ac18 @ 0000ac18

void FUN_0000ac18(undefined8 *param_1,int param_2,int param_3,int param_4)

{
  int iVar1;
  int iVar2;
  char *pcVar3;
  undefined4 uVar4;
  
  iVar1 = 0x400;
  if (0 < param_3 && 0 < param_4) {
    iVar1 = param_3;
  }
  iVar2 = 0x300;
  if (0 < param_3 && 0 < param_4) {
    iVar2 = param_4;
  }
  if (param_2 == 5) {
    *(undefined4 *)(param_1 + 1) = 0x70d;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>55</HorizontalFrontPorch>\n <HorizontalBackPorch>40</HorizontalBackPorch>\n <HorizontalSyncPulse>15</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>4</VerticalFrontPorch>\n <VerticalBackPorch>3</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    return;
  }
  if ((iVar1 == 0x500) && (iVar2 == 0x1e0)) {
    *(undefined4 *)(param_1 + 1) = 0x849;
    *param_1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>70</HorizontalFrontPorch>\n <HorizontalBackPorch>60</HorizontalBackPorch>\n <HorizontalSyncPulse>3</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>480</VerticalActive>\n <VerticalFrontPorch>30</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x280000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 27 AA\n29 48 02\n29 B6 20\n29 01 00\n29 02 E0\n29 03 15\n29 04 46\n29 05 03\n29 06 3C\n29 07 00\n29 08 1E\n29 09 03\n29 0A 14\n29 0B 82\n29 0C 27\n29 0D 01\n29 0E 80\n29 0F 20\n29 10 20\n29 11 03\n29 12 1B\n29 13 03\n29 14 01\n29 15 23\n29 16 40\n29 17 1F\n29 18 01\n29 19 23\n29 1A 40\n29 1B 00\n29 1E 46\n29 51 30\n29 1F 10\n29 2A 01\n</DSIInitSequence>\n<DSI8BitSequence>\n29 13 03\n</DSI8BitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControl..." /* TRUNCATED STRING LITERAL */
    ;
    return;
  }
  if ((iVar1 == 0x400) && (iVar2 == 0x300)) {
    pcVar3 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>38</HorizontalBackPorch>\n <HorizontalSyncPulse>90</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>2</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>24</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n 29 27 AA\n 29 48 02\n 29 B6 20\n 29 01 00\n 29 02 00\n 29 03 34\n 29 04 A0\n 29 05 5A\n 29 06 26\n 29 07 00\n 29 08 08\n 29 09 04\n 29 0A 15\n 29 0B 82\n 29 0C 30\n 29 0D 01\n 29 0E 80\n 29 0F 20\n 29 10 20\n 29 11 03\n 29 12 1B\n 29 90 0A\n 29 13 00\n 29 14 01\n 29 15 23\n 29 16 40\n 29 17 00\n 29 18 01\n 29 19 23\n 29 1A 40\n 29 1B 00\n 29 1E 46\n 29 51 30\n 29 1F 10\n 29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmi..." /* TRUNCATED STRING LITERAL */
    ;
    if (param_2 != 1) {
      pcVar3 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 27 AA\n29 48 02\n29 B6 20\n29 01 00\n29 02 00\n29 03 34\n29 04 91\n29 05 0A\n29 06 50\n29 07 00\n29 08 08\n29 09 04\n29 0A 15\n29 0B 82\n29 0C 22\n29 0D 01\n29 0E 80\n29 0F 20\n29 10 20\n29 11 03\n29 12 1B\n29 13 00\n29 14 01\n29 15 23\n29 16 40\n29 17 1F\n29 18 01\n29 19 23\n29 1A 40\n29 1B 1F\n29 1E 46\n29 51 30\n29 1F 10\n29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 03\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicContro..." /* TRUNCATED STRING LITERAL */
      ;
    }
    uVar4 = 0x86d;
    if (param_2 != 1) {
      uVar4 = 0x84a;
    }
    *param_1 = pcVar3;
    *(undefined4 *)(param_1 + 1) = uVar4;
    return;
  }
  pcVar3 = 
  "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>2560</HorizontalActive>\n <HorizontalFrontPorch>90</HorizontalFrontPorch>\n <HorizontalBackPorch>70</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>12</VerticalFrontPorch>\n <VerticalBackPorch>6</VerticalBackPorch>\n <VerticalSyncPulse>3</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
  ;
  if (iVar1 != 0xa00 || iVar2 != 0x2d0) {
    pcVar3 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 27 AA\n29 48 02\n29 B6 20\n29 01 00\n29 02 00\n29 03 34\n29 04 91\n29 05 0A\n29 06 50\n29 07 00\n29 08 08\n29 09 04\n29 0A 15\n29 0B 82\n29 0C 22\n29 0D 01\n29 0E 80\n29 0F 20\n29 10 20\n29 11 03\n29 12 1B\n29 13 00\n29 14 01\n29 15 23\n29 16 40\n29 17 1F\n29 18 01\n29 19 23\n29 1A 40\n29 1B 1F\n29 1E 46\n29 51 30\n29 1F 10\n29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 03\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicContro..." /* TRUNCATED STRING LITERAL */
    ;
  }
  uVar4 = 0x70e;
  if (iVar1 != 0xa00 || iVar2 != 0x2d0) {
    uVar4 = 0x84a;
  }
  *param_1 = pcVar3;
  *(undefined4 *)(param_1 + 1) = uVar4;
  return;
}


//==== FUNC FUN_0000ad08 @ 0000ad08

void FUN_0000ad08(undefined8 *param_1,int param_2,int param_3,int param_4)

{
  char *pcVar1;
  undefined4 uVar2;
  
  pcVar1 = 
  "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>160</HorizontalFrontPorch>\n <HorizontalBackPorch>38</HorizontalBackPorch>\n <HorizontalSyncPulse>90</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>2</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>24</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n 29 27 AA\n 29 48 02\n 29 B6 20\n 29 01 00\n 29 02 00\n 29 03 34\n 29 04 A0\n 29 05 5A\n 29 06 26\n 29 07 00\n 29 08 08\n 29 09 04\n 29 0A 15\n 29 0B 82\n 29 0C 30\n 29 0D 01\n 29 0E 80\n 29 0F 20\n 29 10 20\n 29 11 03\n 29 12 1B\n 29 90 0A\n 29 13 00\n 29 14 01\n 29 15 23\n 29 16 40\n 29 17 00\n 29 18 01\n 29 19 23\n 29 1A 40\n 29 1B 00\n 29 1E 46\n 29 51 30\n 29 1F 10\n 29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmi..." /* TRUNCATED STRING LITERAL */
  ;
  if (param_2 != 1) {
    pcVar1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 27 AA\n29 48 02\n29 B6 20\n29 01 00\n29 02 00\n29 03 34\n29 04 91\n29 05 0A\n29 06 50\n29 07 00\n29 08 08\n29 09 04\n29 0A 15\n29 0B 82\n29 0C 22\n29 0D 01\n29 0E 80\n29 0F 20\n29 10 20\n29 11 03\n29 12 1B\n29 13 00\n29 14 01\n29 15 23\n29 16 40\n29 17 00\n29 18 01\n29 19 23\n29 1A 40\n29 1B 00\n29 1E 46\n29 51 30\n29 1F 10\n29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 03\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicContro..." /* TRUNCATED STRING LITERAL */
    ;
  }
  if ((0 < param_3 && 0 < param_4) && (param_3 != 0x400 || param_4 != 0x300)) {
    pcVar1 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<DSIInitSequence>\n29 27 AA\n29 48 02\n29 B6 20\n29 01 00\n29 02 00\n29 03 34\n29 04 91\n29 05 0A\n29 06 50\n29 07 00\n29 08 08\n29 09 04\n29 0A 15\n29 0B 82\n29 0C 22\n29 0D 01\n29 0E 80\n29 0F 20\n29 10 20\n29 11 03\n29 12 1B\n29 13 00\n29 14 01\n29 15 23\n29 16 40\n29 17 1F\n29 18 01\n29 19 23\n29 1A 40\n29 1B 1F\n29 1E 46\n29 51 30\n29 1F 10\n29 2A 01\n</DSIInitSequence>\n<DSITermSequence>\n 05 28\n 05 10\n</DSITermSequence>\n<DSI8BitSequence>\n29 13 03\n</DSI8BitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicContro..." /* TRUNCATED STRING LITERAL */
    ;
  }
  *param_1 = pcVar1;
  uVar2 = 0x86d;
  if ((0 < param_3 && 0 < param_4) && (param_3 != 0x400 || param_4 != 0x300) || param_2 != 1) {
    uVar2 = 0x84a;
  }
  *(undefined4 *)(param_1 + 1) = uVar2;
  return;
}


//==== FUNC FUN_0000ad7c @ 0000ad7c

void FUN_0000ad7c(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000ade8 @ 0000ade8

void FUN_0000ade8(void)

{
  FUN_00007fe8((uint)(DAT_000565b0 >> 1));
  return;
}


//==== FUNC FUN_0000ae08 @ 0000ae08

void FUN_0000ae08(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000ae68 @ 0000ae68

void FUN_0000ae68(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000aec4 @ 0000aec4

void FUN_0000aec4(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000af18 @ 0000af18

void FUN_0000af18(void)

{
  DAT_000565b0 = 0x92;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000af9c @ 0000af9c

void FUN_0000af9c(void)

{
  DAT_000565b0 = 0x92;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000b194 @ 0000b194

void FUN_0000b194(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  FUN_00010d3c(10);
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_00010d3c(10);
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000b1fc @ 0000b1fc

void FUN_0000b1fc(void)

{
  DAT_000565b0 = 0x92;
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000b470 @ 0000b470

void FUN_0000b470(int param_1,int param_2)

{
  if (DAT_000d1143 != '\x01') {
    return;
  }
  DAT_000565b0 = 0x94;
  FUN_0000ade8();
  if ((param_1 == 0x500) && (param_2 == 0x2d0)) {
    DAT_000d1145 = 4;
  }
  else {
    DAT_000d1145 = 0x10;
    if (param_2 != 0x438 || param_1 != 0x780) {
      DAT_000d1145 = 0;
    }
  }
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000b538 @ 0000b538

void FUN_0000b538(void)

{
  DAT_000565b0 = 0x90;
  FUN_0000ade8();
  if (DAT_000d1143 == '\x01') {
    DAT_000565b0 = 0x94;
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    FUN_0000ade8();
    return;
  }
  return;
}


//==== FUNC FUN_0000b608 @ 0000b608

void FUN_0000b608(int param_1,int param_2)

{
  FUN_0000ad7c();
  FUN_0000ae08();
  FUN_0000ae68();
  FUN_0000aec4();
  FUN_0000af18();
  FUN_0000af9c();
  FUN_0000b1fc();
  FUN_0000b538();
  FUN_0000b470(param_1,param_2);
  FUN_0000b194();
  return;
}


//==== FUNC FUN_0000b784 @ 0000b784

void FUN_0000b784(undefined4 param_1)

{
  char cVar1;
  ushort *puVar2;
  ushort *puVar3;
  uint uVar4;
  uint uVar5;
  
  puVar2 = &DAT_00056550;
  puVar3 = &DAT_0005654e;
  cVar1 = '\x01';
  switch(param_1) {
  case 0x2d:
    break;
  case 0x2e:
    puVar2 = &DAT_00056560;
    puVar3 = &DAT_0005655e;
    cVar1 = '\x02';
    break;
  case 0x2f:
    puVar2 = &DAT_00056570;
    puVar3 = &DAT_0005656e;
    cVar1 = '\x03';
    break;
  case 0x30:
    puVar2 = &DAT_00056580;
    puVar3 = &DAT_0005657e;
    cVar1 = '\x04';
    break;
  case 0x31:
    puVar2 = &DAT_00056590;
    puVar3 = &DAT_0005658e;
    cVar1 = '\x05';
    break;
  case 0x32:
    puVar2 = &DAT_000565a0;
    puVar3 = (ushort *)&DAT_0005659e;
    cVar1 = '\x06';
    break;
  case 0x33:
    puVar2 = &DAT_00056540;
    puVar3 = &DAT_0005653e;
    cVar1 = '\0';
    break;
  default:
    uVar4 = 0x2d0;
    uVar5 = 0x780;
    goto LAB_0000b848;
  }
  DAT_000d1140 = cVar1;
  uVar5 = (uint)*puVar3;
  uVar4 = (uint)*puVar2;
LAB_0000b848:
  FUN_00003660(0x80000000,
               (byte *)
               "\r\n========lt8912b_hdmi_init videoformat=%d, width=%d, height=%d, HBP=%d, HSYNC=%d, VSYNC=%d, VBP=%d ============\r\n"
              );
  DAT_000565b0 = 0x90;
  FUN_00010d3c(1000);
  FUN_0000b608(uVar5,uVar4);
  FUN_00010d3c(200);
  if (DAT_000d1140 == '\0') {
    FUN_00003660(0x80000000,
                 (byte *)"\r\n========lt8912b_hdmi_init:HDMI_WriteI2C_Byte(0xAB, 0x0F)\r\n");
    DAT_000565b0 = 0x90;
    FUN_0000b96c();
    FUN_0000ade8();
  }
  if (DAT_00056520 == DAT_000d1140) {
    if (DAT_000d1144 != '\0') {
      DAT_000565b0 = 0x92;
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      FUN_0000ade8();
      DAT_000565b0 = 0x90;
      FUN_0000ade8();
      FUN_00010d3c(10);
      FUN_0000ade8();
      return;
    }
  }
  else {
    DAT_00056520 = DAT_000d1140;
    if (DAT_000d1140 == -1) {
      return;
    }
    FUN_0000af9c();
    FUN_0000b1fc();
    FUN_0000b538();
    FUN_0000b194();
  }
  DAT_000565b0 = 0x92;
  FUN_0000ade8();
  return;
}


//==== FUNC FUN_0000b96c @ 0000b96c

int FUN_0000b96c(void)

{
  if (DAT_000d1148 == 1) {
    return DAT_000d14b0 + DAT_000d14ac * 2;
  }
  return 0;
}


//==== FUNC FUN_0000b998 @ 0000b998

undefined8 FUN_0000b998(void)

{
  ulong *puVar1;
  uint uVar2;
  int iVar3;
  ulong *puVar4;
  ulong uVar5;
  long lVar6;
  ulong *puVar7;
  int iVar8;
  byte *pbVar9;
  ulong *puVar10;
  undefined8 uVar11;
  int iVar12;
  double dVar13;
  byte *local_1a0;
  byte *pbStack_198;
  int local_168;
  int iStack_164;
  int local_160;
  int iStack_15c;
  int local_158;
  int iStack_154;
  int local_150;
  int iStack_14c;
  undefined4 local_148;
  undefined4 uStack_144;
  undefined4 local_140;
  uint local_13c;
  int local_138;
  uint local_134;
  ulong auStack_130 [25];
  long local_68;
  
  local_68 = DAT_00056000;
  FUN_000141f0((undefined1 *)auStack_130,0,200);
  puVar4 = (ulong *)FUN_0001304c((byte *)"zxw_Config",(byte *)"PanelTiming");
  if (puVar4 == (ulong *)&DAT_00044e60) {
    FUN_00003660(0x80000000,(byte *)"lt8912b resolution, buf is NULL. buf : %s failed!\n");
  }
  else {
    FUN_000141f0((undefined1 *)&local_168,0,0x38);
    FUN_000141f0((undefined1 *)auStack_130,0,200);
    uVar5 = FUN_000142a8(puVar4);
    FUN_0001432c((long)auStack_130,(long)puVar4,uVar5);
    FUN_000141f0((undefined1 *)&DAT_000d1150,0,0x328);
    lVar6 = FUN_000142a8(auStack_130);
    iVar12 = 0;
    puVar4 = (ulong *)((long)auStack_130 + lVar6);
    puVar10 = auStack_130;
    while (puVar10 < puVar4) {
      puVar7 = FUN_00014208(puVar10,0x2c,(long)puVar4 - (long)puVar10);
      puVar1 = puVar4;
      if (puVar7 != (ulong *)0x0) {
        puVar1 = puVar7;
      }
      if (iVar12 < 0x32) {
        lVar6 = (long)iVar12;
        iVar12 = iVar12 + 1;
        (&DAT_000d1158)[lVar6 * 2] = puVar10;
        (&DAT_000d1160)[lVar6 * 2] = puVar1;
      }
      if (puVar1 < puVar4) {
        puVar1 = (ulong *)((long)puVar1 + 1);
      }
      puVar10 = puVar1;
    }
    DAT_000d1150 = iVar12;
    if (0 < iVar12) {
      FUN_00003660(0x80000000,(byte *)"lt8912b resolution, number = %d\n");
      uVar11 = 0xffffffff;
      pbStack_198 = &DAT_00044e60;
      local_1a0 = &DAT_00044e60;
      for (lVar6 = 0; lVar6 < iVar12; lVar6 = lVar6 + 1) {
        DAT_000d1478 = local_1a0;
        DAT_000d1480 = pbStack_198;
        if (lVar6 < DAT_000d1150) {
          DAT_000d1480 = (byte *)(&DAT_000d1160)[lVar6 * 2];
          DAT_000d1478 = (byte *)(&DAT_000d1158)[lVar6 * 2];
        }
        iVar3 = thunk_FUN_00014310(DAT_000d1478,&DAT_00044e60);
        if (iVar3 == 0) goto LAB_0000bd70;
        iVar3 = (int)DAT_000d1480 - (int)DAT_000d1478;
        if (iVar3 == 0) {
LAB_0000bb7c:
          iVar8 = -1;
        }
        else {
          iVar8 = 0;
          pbVar9 = DAT_000d1478;
          while (0 < iVar3) {
            if (((DAT_000d1480 <= pbVar9) || (uVar2 = *pbVar9 - 0x30, 9 < uVar2)) || (9 < uVar2))
            goto LAB_0000bb7c;
            iVar8 = uVar2 + iVar8 * 10;
            pbVar9 = pbVar9 + 1;
            iVar3 = iVar3 + -1;
          }
        }
        *(int *)((long)auStack_130 + lVar6 * 4 + -0x38) = iVar8;
      }
      dVar13 = (double)NEON_ucvtf((ulong)local_13c);
      DAT_000d1488 = local_168;
      DAT_000d148c = iStack_164;
      DAT_000d1490 = local_158;
      DAT_000d1494 = iStack_15c;
      DAT_000d14a0 = local_150;
      DAT_000d14a4 = iStack_154;
      DAT_000d1498 = local_160;
      DAT_000d149c = iStack_14c;
      DAT_000d14a8 = local_148;
      DAT_000d14ac = uStack_144;
      DAT_000d14b4 = (int)((dVar13 / (double)(uint)(local_160 + local_168 + iStack_15c + local_158))
                           / (double)(uint)(iStack_154 + iStack_164 + local_150 + iStack_14c) + 0.5)
                     * 0x10000;
      DAT_000d14b0 = local_140;
      if (0x460000 < DAT_000d14b4 - 0x1e0000U) {
        FUN_00003660(0x80000000,(byte *)"lt8912b resolution, gMDPActiveTiming.RefreshRate = 0x%x\n")
        ;
        DAT_000d14b4 = 0x3c0000;
      }
      DAT_000d14b8 = local_138;
      if (3 < local_138 - 1U) {
        FUN_00003660(0x80000000,(byte *)"lt8912b resolution, gMDPActiveTiming.lane = %d\n");
        DAT_000d14b8 = 4;
      }
      DAT_000d14bc = local_134;
      if (1 < local_134) {
        FUN_00003660(0x80000000,(byte *)"lt8912b resolution, gMDPActiveTiming.MipiOrHdmi = %d\n");
        DAT_000d14bc = 1;
      }
      FUN_00003660(0x80000000,
                   (byte *)
                   "lt8912b resolution : Width=%d, Height=%d, HFP=%d, HBP=%d, HPW=%d, VFP=%d, VBP=%d, VPW=%d, DP=%d, HP=%d, VP=%d, Pclk=%d, lane=%d, MipiOrHdmi=%d, RefreshRate=0x%x\n"
                  );
      DAT_0005653e = (short)local_168;
      DAT_00056540 = (short)iStack_164;
      DAT_00056546 = (short)iStack_15c;
      DAT_0005654c = (short)local_150;
      uVar11 = 1;
      DAT_00056548 = (short)local_158;
      DAT_00056542 = (short)local_160 + (short)local_168 + (short)iStack_15c + (short)local_158;
      DAT_0005654a = (short)iStack_14c;
      DAT_00056544 = (short)iStack_154 + (short)iStack_164 + (short)local_150 + (short)iStack_14c;
      DAT_000d1148 = 1;
      goto LAB_0000bd70;
    }
    FUN_00003660(0x80000000,(byte *)"lt8912b resolution, fail.\n");
  }
  uVar11 = 0xffffffff;
LAB_0000bd70:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar11;
}


//==== FUNC FUN_0000bdac @ 0000bdac

void FUN_0000bdac(long param_1)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  
  uVar7 = DAT_000d14a4;
  uVar6 = DAT_000d14a0;
  uVar5 = DAT_000d149c;
  uVar4 = DAT_000d1498;
  uVar3 = DAT_000d1494;
  uVar2 = DAT_000d1490;
  uVar1 = DAT_000d148c;
  if (DAT_000d1148 == 1) {
    *(undefined4 *)(param_1 + 0x3c) = DAT_000d1488;
    *(undefined4 *)(param_1 + 0x4c) = uVar4;
    *(undefined4 *)(param_1 + 100) = uVar7;
    uVar4 = DAT_000d14b4;
    *(undefined4 *)(param_1 + 0x5c) = uVar5;
    *(undefined4 *)(param_1 + 0x60) = uVar6;
    uVar5 = DAT_000d14b8;
    *(undefined4 *)(param_1 + 0x40) = uVar1;
    *(undefined4 *)(param_1 + 0x44) = uVar2;
    *(undefined4 *)(param_1 + 0x180) = uVar4;
    *(undefined4 *)(param_1 + 0x48) = uVar3;
    *(undefined4 *)(param_1 + 0x1d4) = uVar5;
  }
  return;
}


//==== FUNC FUN_0000be34 @ 0000be34

undefined8 FUN_0000be34(int param_1,undefined4 param_2)

{
  if (param_1 == 0x27) {
    FUN_0000b784(param_2);
    return 1;
  }
  return 0;
}


//==== FUNC FUN_0000be60 @ 0000be60

void FUN_0000be60(undefined8 *param_1,undefined4 param_2)

{
  undefined4 uVar1;
  char *pcVar2;
  
  uVar1 = 0x6f3;
  pcVar2 = 
  "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>88</HorizontalFrontPorch>\n <HorizontalBackPorch>148</HorizontalBackPorch>\n <HorizontalSyncPulse>44</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>1080</VerticalActive>\n <VerticalFrontPorch>4</VerticalFrontPorch>\n <VerticalBackPorch>36</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
  ;
  switch(param_2) {
  case 0x2d:
    break;
  case 0x2e:
    uVar1 = 0x7ee;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>56</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>3</VerticalFrontPorch>\n <VerticalBackPorch>2</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIBitClockFrequency>540000000</DSIBitClockFrequency>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 1E\n29 24 0A\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 0A\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  case 0x2f:
    uVar1 = 0x7ef;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>48</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>3</VerticalFrontPorch>\n <VerticalBackPorch>14</VerticalBackPorch>\n <VerticalSyncPulse>6</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIBitClockFrequency>540000000</DSIBitClockFrequency>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 1E\n29 24 0A\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 0A\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  case 0x30:
    uVar1 = 0x7f1;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>110</HorizontalFrontPorch>\n <HorizontalBackPorch>220</HorizontalBackPorch>\n <HorizontalSyncPulse>40</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>5</VerticalFrontPorch>\n <VerticalBackPorch>20</VerticalBackPorch>\n <VerticalSyncPulse>5</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIBitClockFrequency>540000000</DSIBitClockFrequency>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 1E\n29 24 0A\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 0A\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  case 0x31:
    uVar1 = 0x7ee;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1280</HorizontalActive>\n <HorizontalFrontPorch>70</HorizontalFrontPorch>\n <HorizontalBackPorch>1</HorizontalBackPorch>\n <HorizontalSyncPulse>15</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>480</VerticalActive>\n <VerticalFrontPorch>12</VerticalFrontPorch>\n <VerticalBackPorch>1</VerticalBackPorch>\n <VerticalSyncPulse>1</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIBitClockFrequency>540000000</DSIBitClockFrequency>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 1E\n29 24 0A\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 0A\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  case 0x32:
    uVar1 = 0x7b8;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>800</HorizontalActive>\n <HorizontalFrontPorch>157</HorizontalFrontPorch>\n <HorizontalBackPorch>90</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>480</VerticalActive>\n <VerticalFrontPorch>10</VerticalFrontPorch>\n <VerticalBackPorch>33</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>1</DSITrafficMode>\n <DSILanes>2</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n29 7A C1\n29 20 80\n29 21 D0\n29 22 27\n29 23 1E\n29 24 0A\n29 25 1E\n29 26 00\n29 27 0A\n29 28 05\n29 29 0A\n29 34 80\n29 36 1E\n29 B5 A0\n29 5C FF\n29 13 5F\n29 56 92\n29 6B 12\n29 69 26\n29 B6 20\n29 51 20\n29 09 10\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  case 0x33:
    FUN_0000b998();
    uVar1 = 0x784;
    pcVar2 = 
    "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1920</HorizontalActive>\n <HorizontalFrontPorch>40</HorizontalFrontPorch>\n <HorizontalBackPorch>56</HorizontalBackPorch>\n <HorizontalSyncPulse>32</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>720</VerticalActive>\n <VerticalFrontPorch>3</VerticalFrontPorch>\n <VerticalBackPorch>4</VerticalBackPorch>\n <VerticalSyncPulse>2</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n <InvertDataPolarity>False</InvertDataPolarity>\n <InvertVsyncPolairty>False</InvertVsyncPolairty>\n <InvertHsyncPolarity>False</InvertHsyncPolarity>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>False</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIDisableEoTAfterHSXfer>True</DSIDisableEoTAfterHSXfer>\n</Group>\n<DSIInitSequence>\n</DSIInitSequence>\n<Group id=\'Backlight Configuration\'>\n <BacklightType>1</BacklightType>\n <BacklightPmicControlType>2</BacklightPmicControlType>\n <DisplayResetInfo>0 10 10000 10000 0</DisplayResetInfo>\n</Group>\n"
    ;
    break;
  default:
    goto switchD_0000be94_default;
  }
  *param_1 = pcVar2;
  *(undefined4 *)(param_1 + 1) = uVar1;
switchD_0000be94_default:
  return;
}


//==== FUNC FUN_0000bf0c @ 0000bf0c

undefined8 FUN_0000bf0c(void)

{
  undefined **ppuVar1;
  undefined **ppuVar2;
  
  ppuVar1 = (undefined **)PTR_LOOP_000565b8;
  if ((undefined **)PTR_LOOP_000565b8 != &PTR_LOOP_000565b8) {
    do {
      ppuVar2 = (undefined **)*ppuVar1;
      if (*(char *)((long)ppuVar1 + -4) == '\0') {
        (**(code **)(DAT_000d0d18 + 0x30))(ppuVar1[-4],ppuVar1[-2]);
        FUN_000179c8((long *)ppuVar1);
        FUN_000034a0();
      }
      ppuVar1 = ppuVar2;
    } while (ppuVar2 != &PTR_LOOP_000565b8);
  }
  return 0;
}


//==== FUNC FUN_0000bf88 @ 0000bf88

undefined * FUN_0000bf88(int param_1,undefined *param_2,ulong param_3)

{
  long lVar1;
  ulong *puVar2;
  undefined **ppuVar3;
  undefined **ppuVar4;
  undefined **ppuVar5;
  undefined *puVar6;
  ulong uVar7;
  ulong uVar8;
  undefined1 auStack_80 [24];
  undefined8 local_68;
  ulong local_48;
  
  if (param_2 != (undefined *)0x0) {
    uVar8 = param_3 - 1;
    local_48 = 0xffffffff;
    if ((uVar8 & param_3) != 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    ppuVar4 = &PTR_LOOP_000565b8;
    ppuVar3 = (undefined **)0x0;
    while (ppuVar4 = (undefined **)*ppuVar4, ppuVar4 != &PTR_LOOP_000565b8) {
      if (*(char *)((long)ppuVar4 + -4) == '\0') {
        ppuVar5 = ppuVar4 + -4;
        if ((*(int *)(ppuVar4 + -1) == param_1) && (((ulong)*ppuVar5 & uVar8) == 0)) {
          puVar6 = ppuVar4[-2];
          if (puVar6 == param_2) {
            *(undefined1 *)((long)ppuVar4 + -4) = 1;
            ppuVar4[-3] = *ppuVar5;
            DAT_000d14c8 = DAT_000d14c8 + (long)param_2 * -0x1000;
            return *ppuVar5;
          }
          if ((param_2 < puVar6) && ((ppuVar3 == (undefined **)0x0 || (puVar6 < ppuVar3[2])))) {
            ppuVar3 = ppuVar5;
          }
        }
      }
    }
    if (ppuVar3 != (undefined **)0x0) {
      *(undefined1 *)((long)ppuVar3 + 0x1c) = 1;
      ppuVar3[1] = *ppuVar3;
      DAT_000d14c8 = DAT_000d14c8 + (long)ppuVar3[2] * -0x1000;
      return *ppuVar3;
    }
    if (param_3 < 0x1001) {
      uVar8 = 0;
    }
    else {
      param_2 = param_2 + (param_3 >> 0xc);
      if ((param_3 & 0xfff) != 0) {
        param_2 = param_2 + 1;
      }
    }
    lVar1 = (**(code **)(DAT_000d0d18 + 0x28))(1,param_1,param_2,&local_48);
    if ((-1 < lVar1) ||
       (lVar1 = (**(code **)(DAT_000d0d18 + 0x28))(0,param_1,param_2,&local_48), -1 < lVar1)) {
      lVar1 = (**(code **)(DAT_000d0d48 + 0x38))(local_48,auStack_80);
      if (lVar1 < 0) {
        (**(code **)(DAT_000d0d18 + 0x30))(local_48,param_2);
      }
      else {
        uVar7 = (long)param_2 << 0xc;
        DAT_000d14c0 = local_68;
        lVar1 = (**(code **)(DAT_000d0d48 + 0x40))(local_48,uVar7,2);
        if (-1 < lVar1) {
          lVar1 = FUN_00005dc8(local_48,uVar7);
          if (lVar1 != 0) {
            FUN_00003660(0x80000000,(byte *)"XN: 0x%016lx--0x%016lx [Failed]\n");
          }
          FUN_00003084(local_48,uVar7);
          puVar2 = (ulong *)FUN_000033ec(0x30);
          if (puVar2 != (ulong *)0x0) {
            *puVar2 = local_48;
            *(undefined1 *)((long)puVar2 + 0x1c) = 1;
            *(int *)(puVar2 + 3) = param_1;
            puVar2[1] = local_48 + uVar8 & (uVar8 ^ 0xffffffffffffffff);
            puVar2[2] = (ulong)param_2;
            FUN_000178e0((long *)&PTR_LOOP_000565b8,(long *)(puVar2 + 4));
            return (undefined *)puVar2[1];
          }
          FUN_00003764();
          do {
                    /* WARNING: Do nothing block with infinite loop */
          } while( true );
        }
        (**(code **)(DAT_000d0d18 + 0x30))(local_48,param_2);
      }
    }
    FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
    FUN_00003764();
  }
  return (undefined *)0x0;
}


//==== FUNC thunk_FUN_0000c25c @ 0000c258

void thunk_FUN_0000c25c(undefined *param_1)

{
  undefined **ppuVar1;
  
  if (param_1 != (undefined *)0x0) {
    ppuVar1 = &PTR_LOOP_000565b8;
    do {
      ppuVar1 = (undefined **)*ppuVar1;
      if (ppuVar1 == &PTR_LOOP_000565b8) {
        return;
      }
    } while (ppuVar1[-3] != param_1);
    *(undefined1 *)((long)ppuVar1 + -4) = 0;
    DAT_000d14c8 = DAT_000d14c8 + (long)ppuVar1[-2] * 0x1000;
  }
  return;
}


//==== FUNC FUN_0000c25c @ 0000c25c

void FUN_0000c25c(undefined *param_1)

{
  undefined **ppuVar1;
  
  if (param_1 != (undefined *)0x0) {
    ppuVar1 = &PTR_LOOP_000565b8;
    do {
      ppuVar1 = (undefined **)*ppuVar1;
      if (ppuVar1 == &PTR_LOOP_000565b8) {
        return;
      }
    } while (ppuVar1[-3] != param_1);
    *(undefined1 *)((long)ppuVar1 + -4) = 0;
    DAT_000d14c8 = DAT_000d14c8 + (long)ppuVar1[-2] * 0x1000;
  }
  return;
}


//==== FUNC FUN_0000c2a0 @ 0000c2a0

void FUN_0000c2a0(int param_1,ulong param_2,ulong param_3)

{
  undefined *puVar1;
  
  if ((param_3 - 1 & param_3) != 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_3 < 0x1001) {
    param_3 = 0x1000;
  }
  puVar1 = (undefined *)(param_2 >> 0xc);
  if ((param_2 & 0xfff) != 0) {
    puVar1 = puVar1 + 1;
  }
  FUN_0000bf88(param_1,puVar1,param_3);
  return;
}


//==== FUNC FUN_0000c2f0 @ 0000c2f0

void FUN_0000c2f0(undefined *param_1)

{
  thunk_FUN_0000c25c(param_1);
  return;
}


//==== FUNC FUN_0000c2f8 @ 0000c2f8

void FUN_0000c2f8(int param_1,ulong param_2)

{
  uint uVar1;
  
  uVar1 = FUN_00003518();
  FUN_0000c2a0(param_1,param_2,(ulong)uVar1);
  return;
}


//==== FUNC FUN_0000c328 @ 0000c328

void FUN_0000c328(int param_1,undefined1 *param_2)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)FUN_0000c2f8(param_1,(ulong)param_2);
  if (puVar1 == (undefined8 *)0x0) {
    return;
  }
  FUN_000038e8(puVar1,param_2);
  return;
}


//==== FUNC FUN_0000c35c @ 0000c35c

void FUN_0000c35c(undefined1 *param_1)

{
  FUN_0000c328(4,param_1);
  return;
}


//==== FUNC thunk_FUN_0000c2f0 @ 0000c36c

void thunk_FUN_0000c2f0(undefined *param_1)

{
  thunk_FUN_0000c25c(param_1);
  return;
}


//==== FUNC FUN_0000c370 @ 0000c370

void FUN_0000c370(undefined *param_1)

{
  if (param_1 == (undefined *)0x0) {
    return;
  }
  thunk_FUN_0000c2f0(param_1);
  return;
}


//==== FUNC FUN_0000c37c @ 0000c37c

ulong FUN_0000c37c(undefined8 *param_1,uint param_2)

{
  int *piVar1;
  int iVar2;
  ulong uVar3;
  long lVar4;
  undefined8 uVar5;
  char *pcVar6;
  int *piVar7;
  ulong uVar8;
  undefined4 local_110 [2];
  ulong local_108 [3];
  uint auStack_f0 [2];
  undefined4 local_e8;
  undefined4 local_d8;
  int local_d4;
  long local_c8;
  undefined8 local_b8;
  long local_68;
  
  local_68 = DAT_00056000;
  FUN_00010d04(&DAT_000d14d0,0x28);
  DAT_000d14dc = 0;
  if (((DAT_000d4578 == 0) || (DAT_000d45a0 == 0)) || (DAT_000d4580 == 0)) {
    DAT_000d4578 = thunk_FUN_0000c35c(entry);
    DAT_000d4580 = thunk_FUN_0000c35c(entry);
    DAT_000d45a0 = thunk_FUN_0000c35c(IMAGE_DOS_HEADER_00000000.e_program + 0x40);
  }
  if (DAT_000d4588 == 0) {
    DAT_000d4588 = thunk_FUN_0000c35c(IMAGE_DOS_HEADER_00000000.e_program + 0x49);
  }
  if ((DAT_000d4590 == 0) || (DAT_000d4598 == 0)) {
    DAT_000d4590 = thunk_FUN_0000c35c(entry);
    DAT_000d4598 = thunk_FUN_0000c35c(entry);
  }
  uVar8 = 4;
  if (((DAT_000d4578 == 0) || (DAT_000d4580 == 0)) ||
     ((DAT_000d4590 == 0 || (((DAT_000d4598 == 0 || (DAT_000d45a0 == 0)) || (DAT_000d4588 == 0))))))
  goto LAB_0000c544;
  if (param_1 == (undefined8 *)0x0) {
    uVar8 = 2;
    goto LAB_0000c544;
  }
  if ((param_2 & 1) == 0) {
    FUN_00010d04(&DAT_000d14f8,0x3080);
  }
  FUN_00010d04(auStack_f0,0x88);
  uVar8 = FUN_0001980c(0,6,auStack_f0);
  if ((int)uVar8 == 0) {
    if (local_c8 == 1) goto LAB_0000c4ec;
    uVar3 = FUN_0001980c(0,5,auStack_f0);
    uVar8 = uVar3 & 0xffffffff;
    if ((int)uVar3 == 0) {
      DAT_000d14dc = local_d8;
      DAT_000d14e0 = local_d4;
      DAT_000d14e4 = local_e8;
      lVar4 = FUN_00012628();
      if (lVar4 != 1) {
        uVar8 = FUN_0000c7a0();
        iVar2 = local_d4;
        if ((int)uVar8 == 0) {
          FUN_00010d04(local_108,0x18);
          uVar8 = 0xffffffffffffffff;
          piVar1 = &DAT_0004c3d4;
          do {
            piVar7 = piVar1;
            uVar8 = uVar8 + 1;
            if (9 < uVar8) {
              FUN_0001096c(1,(byte *)
                             "MDPLib: MDPPlatformSetMdssBase - Chipset Family 0x%x not found, cannot continue!\n"
                          );
              pcVar6 = "MDPLib: MDPPlatformSetMdssBase() failed!\n";
              goto LAB_0000c654;
            }
            piVar1 = piVar7 + 2;
          } while (*piVar7 != iVar2);
          local_108[0] = (ulong)(uint)piVar7[1];
          FUN_0002618c((long *)local_108);
          uVar5 = FUN_00021fac((int *)0x0,7);
          if ((int)uVar5 == 0) {
            uVar5 = FUN_000111dc(&DAT_000d14d0);
            if ((int)uVar5 == 0) {
              uVar5 = FUN_0002609c();
              if ((int)uVar5 == 0) {
                *(undefined4 *)param_1 = DAT_000d14d0;
                *(undefined4 *)((long)param_1 + 4) = DAT_000d14d4;
                *(undefined4 *)(param_1 + 1) = DAT_000d14d8;
                if ((param_2 >> 1 & 1) == 0) {
                  uVar8 = 0;
                }
                else {
                  uVar8 = 0xffffffffffffffff;
                  piVar1 = &DAT_0004c424;
                  do {
                    piVar7 = piVar1;
                    uVar8 = uVar8 + 1;
                    if (9 < uVar8) {
                      FUN_0001096c(0,(byte *)
                                     "MDPLib: Failed to find MMU SID mask for this platform!\n");
                      uVar8 = 3;
                      goto LAB_0000c724;
                    }
                    piVar1 = piVar7 + 2;
                  } while (*piVar7 != local_d4);
                  uVar3 = FUN_00010c50(piVar7[1]);
                  uVar8 = uVar3 & 0xffffffff;
                  if ((int)uVar3 != 0) {
                    FUN_0001096c(0,(byte *)"MDPLib: Failed to setup MMU SIDs!\n");
                  }
                }
LAB_0000c724:
                FUN_00010d04(param_1 + 2,0x40);
                param_1[4] = 0;
                param_1[2] = 1;
                lVar4 = FUN_00021e58(local_110);
                if (lVar4 == 0) {
                  if (param_1[4] != 1) goto LAB_0000c544;
                }
                else {
                  DAT_000d214c = local_110[0];
                  param_1[4] = 1;
                }
                local_108[0] = local_108[0] & 0xffffffff00000000;
                uVar5 = FUN_000110c8(L"DISABLEDISPLAY",(undefined4 *)local_108);
                if (((int)uVar5 == 0) && ((int)local_108[0] != 0)) {
                  param_1[2] = 0;
                }
                goto LAB_0000c544;
              }
              pcVar6 = "MDPLib: HAL_MDP_TrafficCtrl_Init() failed!\n";
            }
            else {
              pcVar6 = "MDPLib: MDPInitHwPrivateInfo() failed!\n";
            }
          }
          else {
            pcVar6 = "MDPLib: HAL_MDP_Init() failed!\n";
          }
        }
        else {
          pcVar6 = "MDPLib: Failed to setup MDP core clocks!\n";
        }
LAB_0000c654:
        iVar2 = 0;
        goto LAB_0000c4d0;
      }
      goto LAB_0000c4ec;
    }
    pcVar6 = "MDPLib: Failed to detect platform ID!\n";
  }
  else {
    pcVar6 = "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_SW_RENDERER) failed!\n";
    iVar2 = 1;
LAB_0000c4d0:
    FUN_0001096c(iVar2,(byte *)pcVar6);
LAB_0000c4ec:
    *param_1 = 0;
    *(undefined4 *)(param_1 + 1) = 0;
    FUN_00010d04(param_1 + 2,0x40);
    param_1[4] = 0;
    param_1[2] = 1;
    FUN_00010d04(auStack_f0,0x88);
    local_b8 = 1;
    uVar3 = FUN_0001980c(0,6,auStack_f0);
    uVar8 = uVar3 & 0xffffffff;
    if ((int)uVar3 == 0) goto LAB_0000c544;
    pcVar6 = "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_SW_RENDERER) failed!\n";
  }
  FUN_0001096c(0,(byte *)pcVar6);
LAB_0000c544:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar8;
}


//==== FUNC FUN_0000c7a0 @ 0000c7a0

ulong FUN_0000c7a0(void)

{
  ulong uVar1;
  
  uVar1 = FUN_00013940(0,0);
  if ((int)uVar1 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDPSetupClocks() failed!\n");
  }
  return uVar1 & 0xffffffff;
}


//==== FUNC FUN_0000c7e0 @ 0000c7e0

ulong FUN_0000c7e0(int param_1,long *param_2)

{
  long lVar1;
  ulong uVar2;
  char *pcVar3;
  ulong uVar4;
  uint auStack_b0 [34];
  long local_28;
  
  local_28 = DAT_00056000;
  if (param_2 == (long *)0x0) {
    uVar4 = 2;
    goto LAB_0000c898;
  }
  lVar1 = FUN_00012628();
  if (lVar1 == 1) {
LAB_0000c854:
    uVar4 = 0;
  }
  else {
    if (*param_2 == 0) {
      FUN_00010d04(auStack_b0,0x88);
      uVar2 = FUN_0001980c(param_1,2,auStack_b0);
      uVar4 = uVar2 & 0xffffffff;
      if ((int)uVar2 == 0) goto LAB_0000c898;
      pcVar3 = "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_POWERDOWN) failed!\n";
    }
    else {
      if (*param_2 != 1) goto LAB_0000c854;
      FUN_00010d04(auStack_b0,0x88);
      uVar2 = FUN_0001980c(param_1,1,auStack_b0);
      uVar4 = uVar2 & 0xffffffff;
      if ((int)uVar2 == 0) goto LAB_0000c898;
      pcVar3 = "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_POWERUP) failed!\n";
    }
    FUN_0001096c(1,(byte *)pcVar3);
  }
LAB_0000c898:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar4;
}


//==== FUNC FUN_0000c8c4 @ 0000c8c4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong FUN_0000c8c4(uint param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  byte bVar4;
  undefined8 uVar5;
  ulong uVar6;
  char *pcVar7;
  long lVar8;
  int iVar9;
  undefined4 *puVar10;
  undefined8 uVar11;
  long lVar12;
  int iVar13;
  uint uVar14;
  uint uVar15;
  ulong uVar16;
  int *piVar17;
  undefined8 *puVar18;
  uint *puVar19;
  uint *puVar20;
  uint *local_680;
  uint *local_678;
  undefined8 *local_670;
  undefined4 local_63c;
  undefined4 local_638;
  undefined4 local_5cc;
  undefined4 local_500;
  long local_68;
  
  iVar13 = 0;
  uVar16 = 2;
  local_68 = DAT_00056000;
  if ((7 < param_1) || (param_2 == (undefined4 *)0x0)) goto LAB_0000cc68;
  uVar16 = (ulong)param_1;
  if (7 < param_1) {
    uVar16 = 0;
  }
  piVar17 = &DAT_000d14f8 + uVar16 * 0x184;
  if (param_1 == 2) {
    if (piVar17 == (int *)0x0) {
      FUN_0001096c(1,(byte *)"MDPDetectExtPlugin: Null pointer passed\n");
LAB_0000cc50:
      pcVar7 = "MDPLib: External monitor not detected!\n";
      iVar13 = 0;
LAB_0000cc5c:
      FUN_0001096c(iVar13,(byte *)pcVar7);
    }
    else {
      uVar11 = FUN_00021e7c();
      if ((int)uVar11 != 0) goto LAB_0000cc50;
      lVar8 = FUN_00021e98();
      uVar1 = DAT_000d214c;
      if (lVar8 == 0) {
        FUN_00021eec();
        goto LAB_0000cc50;
      }
      *piVar17 = 2;
      (&DAT_000d152c)[uVar16 * 0x184] = uVar1;
      FUN_00010d18(&DAT_000d1618 + uVar16 * 0x610,0xff,0x40);
      (&DAT_000d1500)[uVar16 * 0xc2] = 1;
      (&DAT_000d1520)[uVar16 * 0x184] = 1;
      puVar18 = (undefined8 *)(param_2 + 8);
      *param_2 = 1;
      for (uVar16 = 0; uVar16 < 0x10; uVar16 = uVar16 + 1) {
        FUN_00010d04(&local_678,0x610);
        local_678 = (uint *)CONCAT44(local_678._4_4_,2);
        local_5cc = (int)uVar16;
        uVar11 = FUN_00021eb4();
        if ((int)uVar11 != 0) break;
        *(int *)(puVar18 + -2) = (int)uVar16;
        *(undefined4 *)((long)puVar18 + -0xc) = local_63c;
        *(undefined4 *)(puVar18 + -1) = local_638;
        *puVar18 = 0;
        *(undefined4 *)((long)puVar18 + -4) = local_500;
        param_2[1] = param_2[1] + 1;
        FUN_0001096c(2,(byte *)"MDPDetect: index=%d w=%d h=%d frate=%x\n");
        puVar18 = puVar18 + 3;
      }
    }
    iVar13 = 0;
  }
  else {
    if (param_1 != 0) {
      iVar13 = 0;
LAB_0000ca30:
      uVar16 = 2;
      goto LAB_0000cc68;
    }
    uVar6 = FUN_0000d710(0,piVar17);
    if ((int)uVar6 != 0) {
      pcVar7 = "MDPLib: MDPDetectPanel() failed!\n";
      iVar13 = 1;
      goto LAB_0000cc5c;
    }
    uVar11 = (&DAT_000d1500)[uVar16 * 0xc2];
    *(undefined8 *)(param_2 + 8) = 0;
    param_2[4] = 0;
    *param_2 = (int)uVar11;
    param_2[1] = 1;
    puVar19 = &DAT_000d1534 + uVar16 * 0x184;
    param_2[5] = *puVar19;
    puVar20 = &DAT_000d1538 + uVar16 * 0x184;
    param_2[6] = *puVar20;
    iVar9 = (&DAT_000d152c)[uVar16 * 0x184];
    iVar13 = (&DAT_000d1660)[uVar16 * 0x184];
    if (iVar9 - 8U < 4) {
      param_2[7] = (&DAT_000d1678)[uVar16 * 0x184];
      if ((&DAT_000d1898)[uVar16 * 0xc2] == 1) {
        if (0xf < (uint)(&DAT_000d18ac)[uVar16 * 0x184]) goto LAB_0000ca30;
        FUN_00010d04(&local_678,0x10);
        FUN_00010d04(&local_680,8);
        FUN_00010d04((&DAT_000d1a48)[uVar16 * 0xc2],0x89);
        uVar15 = (&DAT_000d18c0)[uVar16 * 0x184];
        puVar10 = &DAT_000d1940 + uVar16 * 0x184;
        lVar8 = (ulong)(uint)(&DAT_000d18ac)[uVar16 * 0x184] * 0x30;
        lVar12 = (&DAT_000d1a48)[uVar16 * 0xc2];
        local_670 = &DAT_000d1930 + uVar16 * 0xc2;
        iVar9 = (&DAT_000d18b4)[uVar16 * 0x184];
        (&DAT_000d1940)[uVar16 * 0x184] = (&DAT_000d18a0)[uVar16 * 0x184];
        (&DAT_000d1948)[uVar16 * 0x184] = (&DAT_000d18a8)[uVar16 * 0x184];
        bVar4 = (&DAT_0004cf68)[lVar8];
        uVar11 = *(undefined8 *)(&DAT_0004cf78 + lVar8);
        (&DAT_000d18c8)[uVar16 * 0xc2] = *(undefined8 *)(&DAT_0004cf70 + lVar8);
        uVar3 = *(undefined4 *)(&DAT_0004cf80 + lVar8);
        uVar1 = *(undefined4 *)(&DAT_0004cf84 + lVar8);
        uVar2 = *(undefined4 *)(&DAT_0004cf88 + lVar8);
        (&DAT_000d18dc)[uVar16 * 0x184] = (uint)bVar4;
        (&DAT_000d1944)[uVar16 * 0x184] = (&DAT_000d18a4)[uVar16 * 0x184];
        local_678 = &DAT_000d18e8 + uVar16 * 0x184;
        (&DAT_000d18b8)[uVar16 * 0x184] = uVar3;
        (&DAT_000d1938)[uVar16 * 0xc2] = lVar12 + 5;
        (&DAT_000d18bc)[uVar16 * 0x184] = uVar1;
        (&DAT_000d18b0)[uVar16 * 0x184] = uVar2;
        (&DAT_000d18d0)[uVar16 * 0xc2] = uVar11;
        (&DAT_000d1930)[uVar16 * 0xc2] = puVar10;
        (&DAT_000d18f0)[uVar16 * 0x184] = uVar2;
        (&DAT_000d1920)[uVar16 * 0xc2] = puVar10;
        (&DAT_000d1918)[uVar16 * 0xc2] = 0;
        (&DAT_000d1984)[uVar16 * 0x184] = uVar15;
        (&DAT_000d1988)[uVar16 * 0x184] = iVar9;
        (&DAT_000d1950)[uVar16 * 0x184] = uVar3;
        (&DAT_000d1978)[uVar16 * 0x184] = uVar1;
        (&DAT_000d1958)[uVar16 * 0xc2] = uVar11;
        if ((uVar15 == 0) || (*puVar20 < uVar15)) {
          (&DAT_000d1984)[uVar16 * 0x184] = 0x10;
          FUN_0001096c(1,(byte *)
                         "MDPLib: MDPSetupDSCProperty: Slice Height not defined in XML, use default\n"
                      );
          puVar10 = *(undefined4 **)(local_678 + 0xe);
          iVar9 = puVar10[0x12];
        }
        if (*puVar19 <= iVar9 - 1U) {
          puVar10[0x12] = *puVar19 >> 1;
          FUN_0001096c(1,(byte *)
                         "MDPLib: MDPSetupDSCProperty: Slice Width not defined in XML, use default\n"
                      );
        }
        uVar5 = _UNK_0004bb38;
        uVar11 = _DAT_0004bb30;
        if ((&DAT_000d1520)[uVar16 * 0x184] == 2) {
          uVar15 = 1;
          local_678[8] = 0;
          local_678[9] = 0;
          *(undefined8 *)(local_678 + 6) = uVar5;
          *(undefined8 *)(local_678 + 4) = uVar11;
LAB_0000cd50:
          local_678[1] = *puVar20;
          *local_678 = *puVar19;
        }
        else {
          if ((&DAT_000d1520)[uVar16 * 0x184] == 1) {
            lVar8 = (&DAT_000d18c8)[uVar16 * 0xc2];
            local_678[6] = 0;
            local_678[7] = 0;
            local_678[8] = 0;
            local_678[9] = 0;
            if (lVar8 == 0) {
              uVar15 = 0;
              local_678[4] = 0;
              local_678[5] = 0;
            }
            else if ((&DAT_000d18dc)[uVar16 * 0x184] == 1) {
              local_678[4] = 0;
              local_678[5] = 0;
              uVar15 = 0;
              (&DAT_000d18e0)[uVar16 * 0x184] = 1;
            }
            else {
              uVar15 = 1;
              local_678[4] = 1;
              local_678[5] = 0;
            }
            goto LAB_0000cd50;
          }
          uVar15 = 0;
        }
        uVar14 = (&DAT_000d152c)[uVar16 * 0x184] - 8;
        if (uVar14 < 4) {
          local_678[0xb] = *(uint *)(&DAT_0004bb40 + (long)(int)uVar14 * 4);
        }
        local_680 = local_678;
        FUN_000233e4(0,(long *)&local_678);
        (&DAT_000d1928)[uVar16 * 0x184] = local_678[0x10];
        for (uVar14 = 1; uVar14 - 1 <= uVar15; uVar14 = uVar14 + 1) {
          FUN_00023168(uVar14,&local_680);
        }
      }
    }
    else if (iVar9 == 0x12) {
      uVar6 = FUN_00017f50();
      uVar16 = uVar6 & 0xffffffff;
      if ((int)uVar6 != 0) goto LAB_0000cc68;
      if ((*puVar19 == 0) && (*puVar20 == 0)) {
        FUN_00010d04(&local_678,0x610);
        uVar6 = FUN_00017f60();
        uVar16 = uVar6 & 0xffffffff;
        if ((int)uVar6 == 0) {
          param_2[5] = local_63c;
          param_2[6] = local_638;
        }
        goto LAB_0000cc68;
      }
    }
  }
  uVar16 = 0;
LAB_0000cc68:
  FUN_000123e0(iVar13);
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar16;
}


//==== FUNC FUN_0000cde8 @ 0000cde8

int FUN_0000cde8(uint param_1,uint *param_2)

{
  int iVar1;
  long lVar2;
  ulong uVar3;
  char *pcVar4;
  ulong uVar5;
  uint *puVar6;
  ulong uVar7;
  undefined *puVar8;
  uint local_f0 [2];
  undefined *local_e8;
  undefined4 local_e0;
  undefined4 uStack_dc;
  long local_68;
  
  iVar1 = 2;
  local_68 = DAT_00056000;
  if ((7 < param_1) || (param_2 == (uint *)0x0)) goto LAB_0000cf90;
  lVar2 = FUN_00012628();
  if (lVar2 != 1) {
    uVar5 = (ulong)param_1;
    if (7 < param_1) {
      uVar5 = 0;
    }
    puVar6 = &DAT_000d14f8 + uVar5 * 0x184;
    if ((&DAT_000d1500)[uVar5 * 0xc2] != 1) {
      iVar1 = 3;
      goto LAB_0000cf90;
    }
    if ((&DAT_000d1508)[uVar5 * 0xc2] != 1) {
      puVar8 = &DAT_000d1618 + uVar5 * 0x610;
      for (uVar7 = 0; uVar7 < 2; uVar7 = uVar7 + 1) {
        FUN_00010d04(local_f0,0x88);
        local_f0[0] = 0;
        uStack_dc = (undefined4)uVar7;
        local_e0 = 8;
        local_e8 = puVar8;
        uVar3 = FUN_0001980c(*puVar6,8,local_f0);
        if ((int)uVar3 != 0) {
          FUN_0001096c(1,(byte *)"DisplayDxe: Failed to configure list of GPIOs to %d\n");
          FUN_0001096c(1,(byte *)"DisplayDxe: MDPSetGPIOState Failed!\n");
          break;
        }
        puVar8 = puVar8 + 0x20;
      }
      iVar1 = FUN_0000dd7c(puVar6,param_2 + 2);
      if (iVar1 == 0) {
        uVar7 = FUN_0000dbf8((ulong)param_1,(ulong)*param_2,puVar6);
        iVar1 = (int)uVar7;
        if (iVar1 == 0) {
          iVar1 = FUN_0000f2fc(puVar6);
          if (iVar1 == 0) {
            (&DAT_000d15a4)[uVar5 * 0x184] = *param_2;
            thunk_FUN_0000398c((undefined8 *)(&DAT_000d15a8 + uVar5 * 0x610),
                               (undefined8 *)(param_2 + 2),0x40);
            if ((&DAT_000d1810)[uVar5 * 0xc2] == 1) {
              iVar1 = FUN_0000dc78(puVar6,4);
              if (iVar1 != 0) {
                FUN_0001096c(0,(byte *)
                               "DisplayDxe: MDPPanelSendCommandSequence() failed to send 8 bit sequence!\n"
                            );
              }
              iVar1 = FUN_0000dc78(puVar6,0);
              if (iVar1 != 0) {
                FUN_0001096c(1,(byte *)
                               "DisplayDxe: MDPPanelSendCommandSequence() failed to send INIT sequence!\n"
                            );
              }
              if (((&DAT_000d1898)[uVar5 * 0xc2] == 1) &&
                 (iVar1 = FUN_0000dc78(puVar6,3), iVar1 != 0)) {
                FUN_0001096c(1,(byte *)
                               "DisplayDxe: MDPPanelSendCommandSequence() failed to send INIT sequence!\n"
                            );
              }
            }
            goto LAB_0000ce38;
          }
          pcVar4 = "DisplayDxe: MDPStartPipe Failed!\n";
        }
        else {
          pcVar4 = "DisplayDxe: MDPPanelInit Failed!\n";
        }
      }
      else {
        pcVar4 = "DisplayDxe: MDPSetupPipe Failed!\n";
      }
      FUN_0001096c(1,(byte *)pcVar4);
      goto LAB_0000cf90;
    }
    (&DAT_000d15a4)[uVar5 * 0x184] = *param_2;
    thunk_FUN_0000398c((undefined8 *)(&DAT_000d15a8 + uVar5 * 0x610),(undefined8 *)(param_2 + 2),
                       0x40);
  }
LAB_0000ce38:
  iVar1 = 0;
LAB_0000cf90:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return iVar1;
}


//==== FUNC FUN_0000d088 @ 0000d088

ulong FUN_0000d088(uint param_1,uint param_2,uint *param_3)

{
  long lVar1;
  ulong uVar2;
  ulong uVar3;
  uint uVar4;
  uint local_d0 [3];
  undefined4 local_c4;
  int iStack_c0;
  undefined4 local_b8 [28];
  long local_48;
  
  uVar2 = 2;
  local_48 = DAT_00056000;
  if ((param_1 < 8) && (param_2 < 7)) {
    uVar3 = (ulong)param_1;
    switch(param_2) {
    case 0:
      uVar4 = *param_3;
      if ((100 < uVar4) &&
         (uVar4 = *(uint *)(&DAT_000d1ac0 + uVar3 * 0x610),
         99 < *(uint *)(&DAT_000d1ac0 + uVar3 * 0x610) - 1)) {
        uVar4 = DAT_000293e8;
      }
      FUN_00010d04(local_d0,0x88);
      lVar1 = uVar3 * 0x610;
      local_d0[0] = 1;
      local_d0[1] = 0;
      iStack_c0 = *(int *)(&DAT_000d1ac8 + lVar1);
      local_b8[0] = *(undefined4 *)(&DAT_000d1ad0 + lVar1);
      local_c4 = *(undefined4 *)(&DAT_000d1ac4 + lVar1);
      local_d0[2] = uVar4;
      if (iStack_c0 == 2) {
        thunk_FUN_0000398c((undefined8 *)local_b8,(undefined8 *)(uVar3 * 0x610 + 0xd1a78),0x28);
      }
      uVar2 = FUN_0001980c(param_1,4,local_d0);
      if ((int)uVar2 == 0) {
        (&DAT_000d15a0)[uVar3 * 0x184] = uVar4;
      }
      break;
    case 2:
      uVar2 = FUN_00010d7c(param_1);
      return uVar2;
    case 3:
      if (param_1 == 2) {
        uRam00000000000d21c4 = *param_3;
        uVar2 = FUN_00021eb4();
      }
      else if ((((param_1 == 0) && (DAT_000d152c == 0x12)) && (DAT_000d1534 == 0)) &&
              (DAT_000d1538 == 0)) {
        DAT_000d1aa8 = DAT_000d1aa8 | 0x8000000;
        uVar2 = FUN_00017f60();
      }
      else {
        uVar2 = 0;
      }
      if ((DAT_000d14e8 != (long *)0x0) &&
         (*(uint *)(*DAT_000d14e8 + 8) < (uint)(&DAT_000d1534)[uVar3 * 0x184])) {
        *(undefined4 *)(&DAT_000d151c + uVar3 * 0x610) = 2;
      }
      break;
    case 4:
      uVar2 = 0;
      (&DAT_000d1510)[uVar3 * 0xc2] = *(undefined8 *)param_3;
      break;
    case 6:
      FUN_00011ec0();
      uVar2 = 0;
    }
  }
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_0000d2d0 @ 0000d2d0

undefined8 FUN_0000d2d0(uint param_1,uint param_2,undefined8 *param_3)

{
  ulong uVar1;
  
  if ((param_1 < 8) && (param_2 < 6)) {
    uVar1 = (ulong)param_1;
    switch(param_2) {
    case 0:
      *(undefined4 *)param_3 = (&DAT_000d15a0)[uVar1 * 0x184];
      return 0;
    case 3:
      *(undefined4 *)param_3 = (&DAT_000d15a4)[uVar1 * 0x184];
      thunk_FUN_0000398c(param_3 + 1,(undefined8 *)(&DAT_000d15a8 + uVar1 * 0x610),0x40);
      return 0;
    case 4:
      *param_3 = (&DAT_000d1510)[uVar1 * 0xc2];
      return 0;
    case 5:
      *param_3 = (&DAT_000d1500)[uVar1 * 0xc2];
      return 0;
    }
  }
  return 2;
}


//==== FUNC FUN_0000d3a4 @ 0000d3a4

ulong FUN_0000d3a4(uint param_1)

{
  int iVar1;
  undefined8 uVar2;
  ulong uVar3;
  ulong uVar4;
  uint *puVar5;
  
  if (param_1 < 8) {
    puVar5 = &DAT_000d14f8 + (ulong)param_1 * 0x184;
    if ((&DAT_000d1508)[(ulong)param_1 * 0xc2] == 1) {
      uVar4 = 0;
    }
    else {
      if (((((&DAT_000d152c)[(ulong)param_1 * 0x184] & 0xfffffffe) == 8) &&
          ((&DAT_000d1810)[(ulong)param_1 * 0xc2] == 1)) &&
         (iVar1 = FUN_0000dc78(puVar5,1), iVar1 != 0)) {
        FUN_0001096c(1,(byte *)
                       "DisplayDxe: MDPPanelSendCommandSequence() failed to send TERM sequence!\n");
      }
      uVar2 = FUN_0000f4d8((long)puVar5);
      if ((int)uVar2 != 0) {
        FUN_0001096c(1,(byte *)"MDPLib: MDPPanelDeInit() failed! Status: %d\n");
      }
      uVar3 = FUN_0000dba0(puVar5);
      uVar4 = uVar3 & 0xffffffff;
      if ((int)uVar3 != 0) {
        FUN_0001096c(1,(byte *)"MDPLib: MDPPanelDeInit() failed! Status: %d\n");
      }
    }
  }
  else {
    uVar4 = 2;
  }
  return uVar4;
}


//==== FUNC FUN_0000d494 @ 0000d494

ulong FUN_0000d494(void)

{
  undefined8 uVar1;
  ulong uVar2;
  
  uVar1 = FUN_00013d60(0);
  if ((int)uVar1 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDP Disable Core Clock failed with Status(%d)!\n");
  }
  uVar1 = FUN_00013d60(1);
  if ((int)uVar1 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDP Disable Dsi0 Clock failed with Status(%d)!\n");
  }
  uVar1 = FUN_00013d60(2);
  if ((int)uVar1 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDP Disable Dsi1 Clock failed with Status(%d)!\n");
  }
  uVar1 = FUN_00013d60(3);
  if ((int)uVar1 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDP Disable HDMI Clock failed with Status(%d)!\n");
  }
  uVar2 = FUN_00013d60(4);
  if ((int)uVar2 != 0) {
    FUN_0001096c(1,(byte *)"MDPLib: MDP Disable DP Clock failed with Status(%d)!\n");
  }
  return uVar2 & 0xffffffff;
}


//==== FUNC FUN_0000d564 @ 0000d564

undefined8 FUN_0000d564(ulong param_1)

{
  ulong uVar1;
  long local_28;
  
  if ((DAT_000d1aa8._3_1_ & 1) != 0) {
    FUN_00010d04(&local_28,8);
    local_28 = 0;
    if (DAT_000d1510 == 1) {
      uVar1 = FUN_0000d3a4(0);
      if ((int)uVar1 != 0) {
        FUN_0001096c(1,(byte *)"MDPExitBoot: Display Primary DeInit failed with Status(%d)!\n");
      }
      uVar1 = FUN_0000c7e0(0,&local_28);
      if ((int)uVar1 != 0) {
        FUN_0001096c(1,(byte *)
                       "MDPExitBoot: Disable Display Primary Power failed with Status(%d)!\n");
      }
    }
    if (DAT_000d2130 == 1) {
      uVar1 = FUN_0000d3a4(2);
      if ((int)uVar1 != 0) {
        FUN_0001096c(1,(byte *)"MDPExitBoot: Display External DeInit failed with Status(%d)!\n");
      }
      uVar1 = FUN_0000c7e0(2,&local_28);
      if ((int)uVar1 != 0) {
        FUN_0001096c(1,(byte *)
                       "MDPExitBoot: Disable Display External Power failed with Status(%d)!\n");
      }
    }
    uVar1 = FUN_0000d494();
    if ((int)uVar1 != 0) {
      FUN_0001096c(1,(byte *)"MDPExitBoot: Turn off MDP clocks failed with Status(%d)!\n");
    }
  }
  if (DAT_000d4578 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d4578);
    DAT_000d4578 = (undefined *)0x0;
  }
  if (DAT_000d45a0 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d45a0);
    DAT_000d45a0 = (undefined *)0x0;
  }
  if (DAT_000d4580 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d4580);
    DAT_000d4580 = (undefined *)0x0;
  }
  if (DAT_000d4588 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d4588);
    DAT_000d4588 = (undefined *)0x0;
  }
  if (DAT_000d4590 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d4590);
    DAT_000d4590 = (undefined *)0x0;
  }
  if (DAT_000d4598 != (undefined *)0x0) {
    thunk_FUN_0000c370(DAT_000d4598);
    DAT_000d4598 = (undefined *)0x0;
  }
  if ((param_1 & 1) == 0) {
    FUN_0001096c(1,(byte *)"MDPExitBoot: MDP_DataPartitionExit\n");
    FUN_00011c14();
  }
  FUN_00013764();
  return 0;
}


//==== FUNC FUN_0000d710 @ 0000d710

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong FUN_0000d710(int param_1,int *param_2)

{
  bool bVar1;
  undefined8 uVar2;
  ulong uVar3;
  ulong uVar4;
  uint local_f0 [4];
  long local_e0;
  int local_d8;
  undefined4 local_c8;
  undefined8 local_b8;
  int local_a0;
  undefined1 local_9c;
  undefined4 local_98;
  long local_58;
  
  uVar4 = 4;
  local_58 = DAT_00056000;
  if ((((DAT_000d4578 == 0) || (DAT_000d4580 == 0)) || (DAT_000d4590 == 0)) ||
     ((DAT_000d45a0 == 0 || (DAT_000d4598 == 0)))) goto LAB_0000d830;
  uVar2 = FUN_0000f86c((byte *)s_InterfaceType_000565c8,0x8e,(byte *)"DSIInitSequence",0x10,
                       DAT_000d4578,0x1000);
  if ((((int)uVar2 != 1) &&
      ((uVar2 = FUN_0000f86c((byte *)s_InterfaceType_000565c8,0x8e,(byte *)"DSITermSequence",0x10,
                             DAT_000d4580,0x1000), (int)uVar2 != 1 &&
       (uVar2 = FUN_0000f86c((byte *)s_InterfaceType_000565c8,0x8e,(byte *)"I2CInitSequence",0x10,
                             DAT_000d4590,0x1000), (int)uVar2 != 1)))) &&
     (uVar2 = FUN_0000f86c((byte *)s_InterfaceType_000565c8,0x8e,(byte *)"I2CTermSequence",0x10,
                           DAT_000d4598,0x1000), (int)uVar2 != 1)) {
    uVar2 = FUN_0000f86c((byte *)s_InterfaceType_000565c8,0x8e,(byte *)"DSI8BitSequence",0x10,
                         DAT_000d45a0,0x80);
    uVar4 = 2;
    if ((param_2 == (int *)0x0) || ((int)uVar2 == 1)) goto LAB_0000d830;
    if ((*param_2 == param_1) && (*(long *)(param_2 + 2) == 1)) {
      uVar4 = 0;
      goto LAB_0000d830;
    }
    uVar3 = FUN_0001980c(param_1,0,(uint *)&local_e0);
    uVar4 = uVar3 & 0xffffffff;
    if ((int)uVar3 != 0) {
      FUN_0001096c(1,(byte *)
                     "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_GETPANELCONFIG) failed!\n");
      goto LAB_0000d830;
    }
    if ((local_e0 == 0) && (local_d8 == 0)) {
      FUN_0001096c(0,(byte *)"MDPLib: Platform configuration does not exist!\n");
    }
    else {
      uVar2 = FUN_0000f958(local_e0,local_d8,0x565c8,0x8e);
      if ((int)uVar2 != 0) {
        FUN_0001096c(0,(byte *)"DisplayDxe: Invalid or missing XML configuration!\n");
        uVar4 = 5;
        goto LAB_0000d830;
      }
      DAT_000d4728 = local_c8;
      DAT_000d45e8 = 1;
      if (DAT_000d45f4 - 8U < 4) {
        DAT_000d4b18 = DAT_000d45a0;
        DAT_000d4b00 = DAT_000d4578;
        DAT_000d4b08 = DAT_000d4580;
        DAT_000d4b10 = DAT_000d4588;
        DAT_000d4b20 = local_9c;
        DAT_000d4b24 = local_98;
        if (DAT_000d4b48 != 0) {
          DAT_000d4b58 = DAT_000d4590;
          DAT_000d4b60 = DAT_000d4598;
        }
        FUN_00010a48(local_f0,(uint *)&DAT_000d45b0);
        bVar1 = DAT_000d4960 == 1;
        *(undefined4 *)(((ulong)local_f0 | 4) + 4) = 0;
        local_f0[1] = 0xd45b4;
        if (bVar1) {
          if (((int)DAT_000d4968 == 0) || (DAT_000d4968._4_4_ == 0)) {
            FUN_0001096c(1,(byte *)"MDPDetectPanel: DSC major:%d minor:%d invalid, using default\n")
            ;
            DAT_000d4970 = 0;
            DAT_000d4968 = 0x100000001;
          }
        }
        DAT_000d45e8 = 1;
        if (local_f0[0] == 0) {
          _DAT_000d4ae0 = (ushort)DAT_000d4ae0_1 << 8;
          DAT_000d4ae4 = 1;
          DAT_000d47b0 = 0;
        }
        else if (local_f0[0] == 1) {
          _DAT_000d4ae0 = CONCAT11(DAT_000d4ae0_1,DAT_000d45b4);
          DAT_000d4ae4 = 1;
          DAT_000d47b0 = (uint)(DAT_000d45b4 != '\0');
        }
        else if ((DAT_000d45b4 == '\0') && (DAT_000d45b5 == '\x01')) {
          _DAT_000d4ae0 = 0x100;
          DAT_000d4ae4 = 3;
          DAT_000d45e8 = 2;
        }
        else if ((DAT_000d45b4 == '\x01') && (DAT_000d45b5 == '\0')) {
          _DAT_000d4ae0 = 1;
          DAT_000d4ae4 = 3;
          DAT_000d45e8 = 2;
        }
      }
      else if (DAT_000d45f4 == 0xe) {
        FUN_0000dc54(0xd45c0);
      }
      if ((DAT_000d45f4 == 0x12) || ((DAT_000d4600 != 0 && (DAT_000d45fc != 0)))) {
        FUN_00010d04(&local_e0,0x88);
        uVar4 = FUN_0001980c(0,5,(uint *)&local_e0);
        if (((int)uVar4 == 0) && (local_a0 != 0)) {
          DAT_000d45f8 = local_a0;
        }
        DAT_000d45a8 = &DAT_000d45c0;
        FUN_0000bdac(0xd45c0);
        FUN_0001096c(0,(byte *)"DisplayDxe: Resolution %dx%d (%d intf)\n");
        thunk_FUN_0000398c((undefined8 *)param_2,(undefined8 *)&DAT_000d45c0,0x610);
        *param_2 = param_1;
        param_2[2] = 1;
        param_2[3] = 0;
        FUN_00010d04(&local_e0,0x88);
        uVar4 = FUN_0001980c(param_1,6,(uint *)&local_e0);
        if ((int)uVar4 == 0) {
          *(undefined8 *)(param_2 + 4) = local_b8;
        }
        uVar4 = 0;
        param_2[0x16c] = param_2[0x16c] | DAT_0002941c;
        goto LAB_0000d830;
      }
      FUN_0001096c(1,(byte *)"DisplayDxe: Invalid mode detected for panel id %i!\n");
    }
  }
  uVar4 = 2;
LAB_0000d830:
  if (DAT_00056000 != local_58) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar4;
}


//==== FUNC FUN_0000dba0 @ 0000dba0

undefined8 FUN_0000dba0(uint *param_1)

{
  undefined8 uVar1;
  
  if (*param_1 == 2) {
    uVar1 = FUN_00021eec();
    return uVar1;
  }
  if (*param_1 == 0) {
    if (param_1[0xd] - 8 < 2) {
      FUN_0001c354(param_1);
      FUN_0001b290();
    }
    else if (param_1[0xd] == 0x12) {
      FUN_00017f70();
    }
  }
  return 0;
}


//==== FUNC FUN_0000dbf8 @ 0000dbf8

ulong FUN_0000dbf8(undefined8 param_1,undefined8 param_2,uint *param_3)

{
  uint uVar1;
  ulong uVar2;
  
  if (*param_3 == 2) {
    param_3[0x16c] = param_3[0x16c] | 0x8000000;
    uVar2 = FUN_00021ed0();
    return uVar2;
  }
  if (*param_3 == 0) {
    if (param_3[0xd] - 8 < 2) {
      uVar1 = FUN_0001c240(param_3);
      return (ulong)uVar1;
    }
    if (param_3[0xd] == 0x12) {
      uVar2 = FUN_00017f68();
      return uVar2;
    }
  }
  return 0;
}


//==== FUNC FUN_0000dc54 @ 0000dc54

undefined8 FUN_0000dc54(long param_1)

{
  if ((*(int *)(param_1 + 0x34) == 0xe) || (*(int *)(param_1 + 0x34) == 0x12)) {
    return 3;
  }
  return 0;
}


//==== FUNC FUN_0000dc78 @ 0000dc78

undefined4 FUN_0000dc78(uint *param_1,undefined4 param_2)

{
  undefined4 uVar1;
  
  if ((param_1[0xd] & 0xfffffffe) == 8) {
    uVar1 = FUN_0001bcdc(param_1,param_2);
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_0000dc94 @ 0000dc94

long FUN_0000dc94(uint param_1)

{
  if (param_1 < 8) {
    return *(long *)(DAT_000d14e8 + 8) + (ulong)param_1 * 0x10;
  }
  return 0;
}


//==== FUNC FUN_0000dcbc @ 0000dcbc

undefined4 FUN_0000dcbc(long param_1)

{
  bool bVar1;
  undefined8 uVar2;
  long lVar3;
  undefined4 uVar4;
  ulong uVar5;
  int iVar6;
  uint local_58 [2];
  
  uVar4 = 0;
  for (uVar5 = 0; (uint)uVar5 < *(uint *)(param_1 + 0x24); uVar5 = (ulong)((uint)uVar5 + 1)) {
    FUN_00010d04(local_58,4);
    lVar3 = param_1 + uVar5 * 0x18;
    bVar1 = 6 < *(uint *)(lVar3 + 0x100);
    local_58[0] = 0x80000000;
    if (bVar1) {
      local_58[0] = 0x10000;
    }
    iVar6 = 1;
    if (bVar1) {
      iVar6 = 2;
    }
    uVar2 = FUN_00022c1c(*(uint *)(lVar3 + 0xf0),local_58,iVar6,0);
    if ((int)uVar2 != 0) {
      FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_ControlPath_Commit failed!\n");
      uVar4 = 5;
    }
  }
  return uVar4;
}


//==== FUNC FUN_0000dd7c @ 0000dd7c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int FUN_0000dd7c(uint *param_1,uint *param_2)

{
  undefined4 *puVar1;
  ulong uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  float fVar6;
  float fVar7;
  float fVar8;
  int **ppiVar9;
  bool bVar10;
  bool bVar11;
  int iVar12;
  uint uVar13;
  long lVar14;
  long *plVar15;
  undefined8 uVar16;
  uint uVar17;
  uint *puVar18;
  ulong uVar19;
  uint uVar20;
  uint uVar21;
  ulong uVar22;
  uint *puVar23;
  ulong uVar24;
  uint uVar25;
  uint uVar26;
  int *piVar27;
  uint uVar28;
  uint uVar29;
  ulong uVar30;
  int iVar31;
  ulong uVar32;
  short sVar33;
  uint uVar34;
  float fVar35;
  float fVar36;
  float fVar37;
  long local_478;
  int local_470;
  undefined8 local_468;
  uint local_458;
  uint local_454;
  uint local_450;
  uint uStack_44c;
  undefined8 local_448;
  uint local_440;
  uint local_43c;
  uint local_438;
  uint local_434;
  undefined8 local_430;
  ulong local_428;
  ulong local_420;
  ulong local_418;
  ulong local_410;
  ulong local_408;
  undefined4 local_400;
  undefined4 local_3fc;
  undefined4 local_3f8;
  undefined4 local_3f4;
  int local_3f0;
  uint local_3ec;
  int local_3e8;
  uint local_3e4;
  uint local_3e0;
  uint local_3dc;
  int local_3d8;
  int local_3d4;
  int local_3d0;
  int local_3cc;
  uint local_3c8;
  uint local_3c4;
  uint local_3c0;
  uint local_3bc;
  short local_3b8;
  short local_3b6;
  short local_3b4;
  short local_3b2;
  undefined8 local_3b0;
  undefined8 local_3a8;
  ulong uStack_3a0;
  ulong local_398;
  undefined8 uStack_390;
  undefined8 local_388;
  undefined8 local_380;
  undefined4 local_378;
  uint local_374;
  undefined4 local_370;
  undefined8 local_368;
  int aiStack_2fc [51];
  char *local_230;
  char *pcStack_228;
  undefined8 *local_210;
  undefined8 *local_1f8;
  uint local_1f0;
  undefined8 *local_1d0;
  long *local_1c8;
  int local_1a8;
  uint local_1a4;
  uint local_1a0;
  undefined4 local_19c;
  long local_198;
  uint local_190;
  uint local_148;
  undefined4 local_144;
  uint local_140;
  uint local_13c;
  int *local_138;
  uint *local_130;
  uint local_118;
  uint local_114;
  undefined8 local_110;
  uint local_108;
  uint local_104;
  uint local_100;
  uint local_fc;
  undefined8 local_e8;
  int local_e0;
  long local_d8;
  uint local_d0;
  uint local_cc;
  uint local_c8;
  uint local_c4;
  undefined8 local_c0;
  uint local_b8;
  int local_b4;
  int iStack_b0;
  uint local_ac;
  uint local_a8;
  uint local_a4;
  undefined8 local_a0;
  int local_98;
  ulong local_90;
  uint local_88;
  
  lVar14 = DAT_000d14e8;
  if (param_1 == (uint *)0x0) {
    return 2;
  }
  if (param_2 == (uint *)0x0) {
    return 2;
  }
  uVar20 = *param_1;
  if (((7 < uVar20) || (0x27 < *param_2)) || ((0x7800fff000U >> ((ulong)*param_2 & 0x3f) & 1) != 0))
  {
    return 2;
  }
  uVar22 = 1;
  param_1[9] = 1;
  if (lVar14 == 0) goto LAB_0000decc;
  if (*(long *)(lVar14 + 8) == 0) {
    uVar22 = 1;
    goto LAB_0000decc;
  }
  lVar14 = FUN_0000dc94((&DAT_0004c640)[(ulong)uVar20 * 10]);
  plVar15 = (long *)FUN_0000dc94(*(uint *)(&DAT_0004c654 + (ulong)uVar20 * 0x28));
  if (*(uint *)(lVar14 + 8) < param_1[0xf]) {
    lVar14 = *plVar15;
joined_r0x0000deb0:
    if (lVar14 == 0) {
      return 4;
    }
LAB_0000deb4:
    uVar22 = 2;
  }
  else {
    if (param_1[10] == 1) {
      if ((*(long *)(param_1 + 0xe8) != 0) && (*(long *)(param_1 + 0xf4) != 0)) goto LAB_0000deb4;
    }
    else if (((*(byte *)(lVar14 + 0xc) & 1) == 0) ||
            ((*(byte *)((long)param_1 + 0x5b3) >> 1 & 1) == 0)) {
      lVar14 = *plVar15;
      goto joined_r0x0000deb0;
    }
    uVar22 = 1;
  }
  param_1[9] = (uint)uVar22;
LAB_0000decc:
  puVar23 = param_1 + 0x41;
  for (uVar24 = 0; uVar24 != uVar22; uVar24 = uVar24 + 1) {
    uVar32 = (ulong)*param_1;
    uVar19 = (ulong)param_1[0xd];
    if (7 < *param_1) {
      uVar32 = 0;
    }
    uVar30 = uVar24;
    if (1 < uVar24) {
      uVar30 = 0;
    }
    puVar1 = &DAT_0004c770;
    if (param_1[0x7c] != 0) {
      puVar1 = &DAT_0004c938;
    }
    puVar18 = &DAT_0004c630 + uVar32 * 10 + uVar30 * 5;
    if (0x12 < param_1[0xd]) {
      uVar19 = 0;
    }
    uVar20 = *puVar18;
    uVar26 = puVar1[uVar19 * 6 + uVar30 * 3];
    uVar13 = puVar18[2];
    uVar34 = puVar18[3];
    uVar17 = puVar18[4];
    puVar23[-5] = puVar18[1];
    puVar23[-4] = uVar20;
    puVar23[-3] = uVar13;
    puVar23[-2] = uVar34;
    puVar23[-1] = uVar26;
    *puVar23 = uVar17;
    puVar23 = puVar23 + 6;
  }
  uVar20 = param_1[10];
  puVar23 = param_1 + 0x40;
  for (uVar24 = 0; uVar24 != uVar20; uVar24 = uVar24 + 1) {
    uVar32 = (ulong)param_1[0xd];
    puVar1 = &DAT_0004c770;
    if (param_1[0x7c] != 0) {
      puVar1 = &DAT_0004c938;
    }
    if (0x12 < param_1[0xd]) {
      uVar32 = 0;
    }
    uVar19 = uVar24;
    if (1 < uVar24) {
      uVar19 = 0;
    }
    *puVar23 = puVar1[uVar32 * 6 + uVar19 * 3];
    puVar23 = puVar23 + 6;
  }
  if ((int)uVar22 == 1 && uVar20 == 2) {
    if (DAT_000d14f0 != 0) {
      param_1[0x47] = *(uint *)(DAT_000d14f0 + (ulong)param_1[0x41] * 4);
    }
    uVar13 = param_1[0x41];
    lVar14 = FUN_0000dc94(uVar13);
    uVar20 = 1;
    if (2 < uVar13) {
      uVar20 = 2;
    }
    if (((lVar14 == 0) || ((*(byte *)(lVar14 + 0xc) & 1) == 0)) ||
       ((*(byte *)((long)param_1 + 0x5b3) >> 1 & 1) == 0)) {
      FUN_0001096c(1,(byte *)
                     "SplitDisplayInit() failed: HW does not support ping-pong split (SplitMux ID = %d)\n"
                  );
      return 3;
    }
    FUN_00010d04(&local_230,8);
    FUN_00010d04(&local_478,0x18);
    local_478 = 1;
    local_468 = CONCAT44(param_1[0x46],(undefined4)local_468);
    local_230 = (char *)&local_478;
    uVar16 = FUN_00025f34(uVar20,&local_230);
    if ((int)uVar16 != 0) {
      FUN_0001096c(1,(byte *)
                     "SplitDisplayInit() failed to configure SplitMux ! (SplitMux ID = %d)\n");
      return 5;
    }
  }
  else if ((int)uVar22 == 2 && uVar20 == 1) {
    param_1[0x46] = param_1[0x40];
  }
  iVar12 = FUN_0000ee84((long)param_1);
  uVar24 = _UNK_0004c628;
  uVar22 = _DAT_0004c620;
  iVar31 = DAT_00029430;
  if (iVar12 == 0) {
    uVar32 = 0;
    while (uVar20 = (uint)uVar32, uVar20 < param_1[9]) {
      uVar13 = param_1[uVar32 * 6 + 0x3d];
      uVar19 = (ulong)uVar13;
      if (0x19 < uVar13) {
        uVar19 = 0;
      }
      FUN_00010d04(&local_1a8,0x60);
      uVar30 = (ulong)*param_2;
      local_1a4 = param_2[1];
      if (0x27 < *param_2) {
        uVar30 = 0;
      }
      local_1a0 = param_2[2];
      local_190 = param_2[6];
      local_1a8 = (&DAT_0004cb10)[uVar30 * 6];
      local_198 = *(long *)(param_2 + 4);
      FUN_00010d04(&local_118,0x20);
      if (iVar31 == 1) {
        uVar30 = (ulong)*param_1;
        if (7 < *param_1) {
          uVar30 = 0;
        }
        uVar2 = uVar32;
        if (1 < uVar20) {
          uVar2 = 0;
        }
        if (0x19 < (uint)(&DAT_0004c630)[uVar30 * 10 + uVar2 * 5] ||
            4 < (ulong)(uint)(&DAT_0004c630)[uVar30 * 10 + uVar2 * 5] - 1) goto LAB_0000e0d8;
        uVar17 = param_1[0xf];
        local_fc = param_1[0x10];
        uVar13 = param_2[1];
        uVar34 = param_2[2];
        local_104 = 0;
        local_108 = 0;
        local_100 = uVar17;
      }
      else {
LAB_0000e0d8:
        uVar34 = param_2[1];
        uVar26 = param_2[2];
        uVar17 = param_1[0xf];
        uVar3 = param_1[0x10];
        uVar5 = uVar17 - uVar34;
        uVar13 = uVar34;
        if (uVar17 < uVar34 || uVar5 == 0) {
          uVar13 = uVar17;
        }
        local_108 = uVar5 >> 1;
        if (uVar17 < uVar34 || uVar5 == 0) {
          local_108 = 0;
        }
        uVar34 = uVar3 - uVar26;
        local_fc = uVar26;
        if (uVar3 < uVar26 || uVar34 == 0) {
          local_fc = uVar3;
        }
        local_104 = uVar34 >> 1;
        if (uVar3 < uVar26 || uVar34 == 0) {
          local_104 = 0;
        }
        local_100 = uVar13;
        uVar34 = local_fc;
      }
      if (param_1[9] == 2) {
        uVar13 = uVar13 >> 1;
        local_100 = local_100 >> 1;
        local_118 = uVar13;
        if (param_1[(ulong)(uVar20 == 0) * 6 + 0x3e] <= param_1[uVar32 * 6 + 0x3e]) {
          local_118 = 0;
        }
        uVar26 = 0;
        if (param_1[(ulong)(uVar20 == 0) * 6 + 0x3e] <= param_1[uVar32 * 6 + 0x3e]) {
          local_108 = uVar17 >> 1;
          uVar26 = uVar13;
        }
        if (param_1[0xe] != 2) {
          local_118 = uVar26;
        }
      }
      else {
        local_118 = 0;
      }
      local_110 = (int **)CONCAT44(uVar34,uVar13);
      local_114 = 0;
      FUN_00010d04(&local_478,0x248);
      uVar34 = local_fc;
      uVar13 = local_100;
      ppiVar9 = local_110;
      iVar12 = (int)local_110;
      if ((int)local_110 == 0) {
LAB_0000e2dc:
        iVar12 = 2;
      }
      else {
        uVar17 = local_110._4_4_;
        if (((local_110._4_4_ == 0) || (local_100 == 0)) || (local_fc == 0)) goto LAB_0000e2dc;
        uVar26 = 0;
        if ((ulong)local_100 != 0) {
          uVar26 = (uint)((((ulong)local_110 & 0xffffffff) << 0x15) / (ulong)local_100);
        }
        uVar3 = *(uint *)(&UNK_0004cec0 + uVar19 * 4);
        uVar5 = 0;
        if ((ulong)local_fc != 0) {
          uVar5 = (uint)(((ulong)local_110._4_4_ << 0x15) / (ulong)local_fc);
        }
        uVar4 = param_1[9];
        uVar28 = (uVar26 - 0x200000 >> 1) + 0x4000;
        do {
          uVar29 = uVar28;
          uVar28 = uVar29 + 0x200000;
        } while ((int)uVar29 < 0);
        uVar28 = 0xffe00000;
        if (-0x200000 < (int)~uVar29) {
          uVar28 = ~uVar29;
        }
        uVar21 = (uVar5 - 0x200000 >> 1) + 0x4000;
        do {
          uVar25 = uVar21;
          uVar21 = uVar25 + 0x200000;
        } while ((int)uVar25 < 0);
        local_368 = 0;
        uVar21 = 0xffe00000;
        if (-0x200000 < (int)~uVar25) {
          uVar21 = ~uVar25;
        }
        bVar10 = uVar26 != 0x200000;
        bVar11 = uVar5 != 0x200000;
        local_430 = (ulong)(bVar10 || bVar11);
        local_3d8 = uVar29 - (uVar28 + uVar29 + 0x200000 & 0xffe00000);
        local_3d4 = uVar25 - (uVar21 + uVar25 + 0x200000 & 0xffe00000);
        local_428 = uVar22;
        local_410 = uVar24;
        local_420 = uVar24;
        local_418 = uVar22;
        local_3d0 = local_3d8;
        local_3cc = local_3d4;
        local_3c8 = uVar26;
        local_3c4 = uVar5;
        local_3c0 = uVar26;
        local_3bc = uVar5;
        if (bVar10 || bVar11) {
          uVar28 = ((int)(uVar26 - 0x200000) >> 1) + 0x4000;
          uVar29 = ((int)(uVar5 - 0x200000) >> 1) + 0x4000;
          uVar19 = FUN_0000f844((ulong)(((uVar28 & 0x80000000) - 0x8000 & uVar28) - 0x400000));
          sVar33 = (short)uVar19;
          uVar19 = FUN_0000f844((ulong)(((uVar29 & 0x80000000) - 0x8000 & uVar29) - 0x200000));
          local_3b6 = (short)uVar19;
        }
        else {
          local_3b6 = 0;
          sVar33 = 0;
        }
        local_3f0 = iVar12;
        local_3ec = uVar17;
        local_3e8 = iVar12;
        local_3e4 = uVar17;
        local_3b8 = 6 - sVar33;
        local_3e0 = uVar13;
        local_3b6 = 4 - local_3b6;
        local_3dc = uVar34;
        uVar28 = uVar26;
        if (uVar26 <= uVar5) {
          uVar28 = uVar5;
        }
        local_3b0 = 0;
        if (bVar10 || bVar11) {
          if (uVar26 < 0x200001 && uVar5 < 0x200001) {
            local_374 = 2;
            uStack_3a0 = 0;
            local_400 = 0;
            local_3a8 = 1;
            local_380 = 2;
            local_3f4 = 1;
          }
          else {
            if (uVar26 < 0x280001 && uVar5 < 0x280001) {
              uVar26 = 9;
              if (0x7fffff < uVar28) {
                uVar26 = 10;
              }
              uVar5 = 8;
              if (0x6fffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 7;
              if (0x5fffff < uVar28) {
                uVar26 = uVar5;
              }
              uVar5 = 6;
              if (0x4fffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 5;
              if (0x3fffff < uVar28) {
                uVar26 = uVar5;
              }
              uVar5 = 4;
              if (0x37ffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 3;
              if (0x2fffff < uVar28) {
                uVar26 = uVar5;
              }
              uVar5 = 2;
              if (0x27ffff < uVar28) {
                uVar5 = uVar26;
              }
              local_374 = 0;
              local_380 = CONCAT44(uVar5,2);
              uStack_3a0 = (ulong)(1 < uVar5);
              local_400 = 1;
            }
            else {
              uVar26 = 10;
              if (0x7fffff < uVar28) {
                uVar26 = 0xb;
              }
              uVar5 = 9;
              if (0x6fffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 8;
              if (0x5fffff < uVar28) {
                uVar26 = uVar5;
              }
              uVar5 = 7;
              if (0x4fffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 6;
              if (0x3fffff < uVar28) {
                uVar26 = uVar5;
              }
              uVar5 = 5;
              if (0x37ffff < uVar28) {
                uVar5 = uVar26;
              }
              uVar26 = 4;
              if (0x2fffff < uVar28) {
                uVar26 = uVar5;
              }
              local_400 = 2;
              uVar5 = 3;
              if (0x27ffff < uVar28) {
                uVar5 = uVar26;
              }
              local_380 = 0x200000002;
              local_374 = 2;
              if (0x1fffff < uVar28) {
                local_374 = uVar5;
              }
              uStack_3a0 = 1;
            }
            local_3a8 = 1;
            local_3f4 = 0;
          }
        }
        else {
          uStack_3a0 = 0;
          local_3a8 = 0;
          local_380 = 0;
          local_374 = 0;
          local_400 = 0;
          local_3f4 = 1;
        }
        local_398 = (ulong)(1 < local_374);
        local_408 = (ulong)(1 < uVar4);
        local_450 = local_118;
        uStack_44c = local_114;
        local_378 = 0;
        local_370 = 0;
        uStack_390 = 0;
        local_388 = 0;
        local_3f8 = 1;
        local_448 = ppiVar9;
        local_440 = local_108;
        local_43c = local_104;
        local_434 = uVar34;
        local_438 = uVar13;
        piVar27 = aiStack_2fc;
        for (lVar14 = 0; lVar14 != 4; lVar14 = lVar14 + 1) {
          piVar27[-7] = 0;
          piVar27[-6] = 0;
          piVar27[-9] = 0;
          piVar27[-8] = 0;
          piVar27[-3] = 0;
          piVar27[-2] = 0;
          piVar27[-1] = uVar17;
          *piVar27 = iVar12;
          piVar27[-5] = 0;
          piVar27[-4] = 0;
          piVar27 = piVar27 + 0x10;
        }
        local_3fc = local_400;
        local_3b4 = local_3b8;
        local_3b2 = local_3b6;
        FUN_00010d04(&local_230,0x88);
        local_230 = (char *)&local_1a8;
        pcStack_228 = (char *)&local_118;
        local_1c8 = &local_478;
        if (param_1[0xe] == 2) {
          FUN_00010d04(&local_a0,4);
          local_a0 = CONCAT44(local_a0._4_4_,3);
          local_210 = &local_a0;
        }
        uVar32 = FUN_00025224(param_1[uVar32 * 6 + 0x3d],uVar3,(long *)&local_230);
        if ((int)uVar32 == 0) {
          iVar12 = 0;
        }
        else {
          FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_SourcePipe_Setup failed!\n");
          iVar12 = 5;
        }
      }
      uVar32 = (ulong)(uVar20 + 1);
    }
    if (iVar12 == 0) {
      uVar20 = param_1[0x17] + param_1[0x18];
      if (uVar20 < 0x19) {
        iVar12 = 0;
        if (0x19 < param_1[0x19] + uVar20) {
          iVar12 = (param_1[0x19] + uVar20) - 0x19;
        }
        FUN_00010d04(&local_e8,0x10);
        uVar13 = param_1[0xf] >> (param_1[10] == 2);
        if (*(long *)(param_1 + 0xe8) != 0) {
          uVar34 = param_1[0xee];
          if (uVar34 != 0) {
            uVar17 = 0;
            if (uVar34 != 0) {
              uVar17 = uVar13 / uVar34;
            }
            uVar13 = uVar17;
          }
        }
        local_e8 = 1;
        iVar31 = param_1[0x12] + uVar13 + param_1[0x13] + param_1[0x11];
        local_e0 = iVar31 + iVar31 * (iVar12 + uVar20 + param_1[0x10]) + 1;
      }
      else {
        FUN_00010d04(&local_e8,0x10);
      }
      fVar8 = DAT_0004c614;
      fVar7 = DAT_0004c610;
      fVar6 = DAT_0004c60c;
      uVar20 = DAT_0002942c;
      uVar22 = 0;
      iVar12 = 0;
      while( true ) {
        uVar13 = param_1[10];
        uVar34 = (uint)uVar22;
        if (uVar13 <= uVar34) break;
        uVar24 = (ulong)param_1[0xd];
        puVar1 = &DAT_0004c770;
        if (param_1[0x7c] != 0) {
          puVar1 = &DAT_0004c938;
        }
        if (0x12 < param_1[0xd]) {
          uVar24 = 0;
        }
        uVar32 = uVar22;
        if (1 < uVar34) {
          uVar32 = 0;
        }
        if (param_1[uVar22 * 6 + 0x40] != 0) {
          FUN_00010d04(&local_230,0x70);
          local_230 = (char *)&local_478;
          FUN_00010d04(&local_478,0x78);
          uVar19 = (ulong)param_1[8];
          local_468 = (ulong)param_1[0x20];
          local_450 = param_1[0x13];
          local_458 = param_1[0xf];
          local_454 = param_1[0x10];
          if (0x27 < param_1[8]) {
            uVar19 = 0;
          }
          uStack_44c = param_1[0x12];
          iVar31 = (int)*(long *)(puVar1 + uVar24 * 6 + uVar32 * 3 + 1);
          local_478 = *(long *)(puVar1 + uVar24 * 6 + uVar32 * 3 + 1);
          local_470 = (&DAT_0004cb10)[uVar19 * 6];
          local_448 = (int **)CONCAT44(param_1[0x14],param_1[0x11]);
          local_43c = param_1[0x18];
          local_440 = param_1[0x19];
          local_438 = param_1[0x17];
          local_434 = param_1[0x15];
          local_430 = CONCAT44(param_1[0x1a],param_1[0x16]);
          local_428 = *(ulong *)(param_1 + 0x1b);
          uVar13 = uVar20;
          if (uVar20 == 0) {
            uVar13 = param_1[0x58];
          }
          local_1f0 = param_1[uVar22 * 6 + 0x41];
          local_420 = (ulong)CONCAT14(param_1[0x1f] != 0,uVar13);
          local_418 = (ulong)CONCAT14(param_1[0x1d] != 0,(uint)(param_1[0x1e] != 0));
          if (param_1[0xd] - 8 < 4) {
            if (param_1[10] == 2) {
              local_458 = local_458 >> 1;
            }
            uVar13 = local_458;
            if (*(long *)(param_1 + 0xe8) == 1) {
              uVar17 = param_1[0xee];
              if (uVar17 == 0) {
                iVar12 = 2;
              }
              else {
                uVar13 = 0;
                if (uVar17 != 0) {
                  uVar13 = local_458 / uVar17;
                }
              }
            }
          }
          else {
            uVar13 = local_458;
            if (param_1[0xd] == 0xd) {
              FUN_00010d04(&local_118,0x30);
              FUN_00010d04(&local_138,0x20);
              FUN_00010d04(&local_148,0x10);
              FUN_00010d04(&local_1a8,0x60);
              uVar24 = (ulong)param_1[8];
              if (0x27 < param_1[8]) {
                uVar24 = 0;
              }
              local_148 = local_434;
              local_144 = local_430._4_4_;
              local_118 = 3;
              local_1a8 = local_470;
              local_140 = local_458;
              local_13c = local_454;
              local_190 = (&DAT_0004cb00)[uVar24 * 6] * local_458 + 7 >> 3;
              local_1a4 = local_458;
              local_1a0 = local_454;
              lVar14 = thunk_FUN_0000c35c((undefined1 *)(ulong)(local_190 * local_454));
              if (lVar14 == 0) {
                iVar12 = 4;
                uVar13 = local_458;
              }
              else {
                local_130 = &local_148;
                local_138 = &local_1a8;
                local_110 = &local_138;
                *(long *)(param_1 + 0x180) = lVar14;
                local_198 = lVar14;
                uVar24 = FUN_00022d2c(1,&local_118);
                uVar13 = local_458;
                if ((int)uVar24 != 0) {
                  iVar12 = 5;
                }
              }
            }
          }
          local_458 = uVar13;
          if (uVar34 != 0) {
            local_88 = param_1[0xd1];
            local_210 = &local_a0;
            local_90 = (ulong)(param_1[0x16c] >> 0x19 & 1);
            local_a0 = 1;
            local_98 = iVar31;
          }
          if (iVar31 == 0) {
            local_1f8 = &local_e8;
          }
          if (iVar12 == 0) {
            if (iVar31 == 1) {
              FUN_00010d04(&local_c0,0x20);
              FUN_00010d04(&local_d8,0x18);
              local_a8 = param_1[0x10];
              fVar37 = (float)NEON_ucvtf((uint)*(ushort *)((long)param_1 + 0x182));
              local_b8 = param_1[0xce];
              fVar36 = (float)NEON_ucvtf((uint)*(ushort *)((long)param_1 + 0x376));
              local_c0 = *(undefined8 *)(param_1 + 0xcc);
              if (local_b8 == 0) {
                local_b8 = 1;
              }
              local_1d0 = &local_c0;
              fVar35 = (float)((local_a8 + param_1[0x18] + param_1[0x19]) - 1);
              local_1c8 = &local_d8;
              if ((int)fVar36 - 1U < 99) {
                fVar35 = fVar35 / (fVar36 / fVar8 + 1.0);
              }
              else if (*(long *)(param_1 + 0xd4) == 0) {
                fVar35 = fVar7;
              }
              local_ac = param_1[0xde];
              local_b4 = (int)(fVar6 / (fVar37 * (float)local_a8));
              iStack_b0 = (int)fVar35;
              local_a4 = param_1[0xe0];
              if (local_ac == 0) {
                local_ac = local_a8 + 1;
              }
              if ((uVar34 == 1) && ((param_1[0x16c] >> 0x19 & 1) == 0)) {
                local_c0 = 0;
              }
              uVar17 = param_1[0xda];
              uVar13 = 5;
              if (param_1[0xd9] != 0) {
                uVar13 = param_1[0xd9];
              }
              local_cc = 0;
              if (uVar13 <= local_a8 * 2) {
                local_cc = uVar13;
              }
              if ((uVar17 == 0) || (local_a8 < uVar17)) {
                local_c8 = 4;
              }
              else {
                local_c8 = 0;
                if (uVar17 != 0) {
                  local_c8 = local_a8 / uVar17;
                }
              }
              local_c4 = param_1[0xd8];
              local_d8 = *(long *)(param_1 + 0xd6);
              local_d0 = param_1[0xdf];
              if (local_c4 == 0) {
                local_c4 = param_1[0x18] + 1;
              }
              if ((param_1[9] == 2) && (param_1[10] == 2)) {
                uVar13 = param_1[0xd0];
                if ((int)uVar13 < 1) {
                  if ((uVar34 == 0) && (uVar13 != 0)) {
                    local_c4 = (local_c4 + local_c8) - uVar13;
                  }
                }
                else if (uVar34 == 1) {
                  local_c4 = local_c4 + local_c8 + uVar13;
                }
              }
            }
            uVar24 = FUN_00024110(param_1[uVar22 * 6 + 0x40],(long *)&local_230);
            iVar12 = 5;
            if ((int)uVar24 == 0) {
              FUN_00010d04(&local_1a8,0x10);
              local_1a4 = param_1[uVar22 * 6 + 0x40];
              local_19c = 0;
              local_1a8 = 4;
              FUN_00022324(&local_1a8,1);
              local_19c = 0x60;
              FUN_00022778(&local_1a8,1);
              iVar12 = 0;
            }
          }
        }
        uVar22 = (ulong)(uVar34 + 1);
      }
      if (iVar12 == 0) {
        for (uVar22 = 0; (uint)uVar22 < uVar13; uVar22 = (ulong)((uint)uVar22 + 1)) {
          if ((((param_1[0xd] & 0xfffffffc) == 8) && (iVar12 == 0)) &&
             (param_1[uVar22 * 6 + 0x40] != 0)) {
            if (*(long *)(param_1 + 0xe8) == 1) {
              FUN_00010d04(&local_230,0x10);
              FUN_00010d04(&local_478,0x40);
              if (param_1[0xed] < 0x10) {
                pcStack_228 = IMAGE_DOS_HEADER_00000000.e_magic + 1;
                local_230 = IMAGE_DOS_HEADER_00000000.e_magic + 1;
              }
              local_448 = (int **)&local_230;
              uVar16 = FUN_00024ab0(param_1[uVar22 * 6 + 0x41],&local_478);
              iVar12 = 0;
              if ((int)uVar16 != 0) {
                iVar12 = 5;
              }
              uVar16 = FUN_00024ab0(2,&local_478);
              if ((int)uVar16 != 0) {
                iVar12 = 5;
              }
            }
            else {
              iVar12 = 0;
            }
          }
          uVar13 = param_1[10];
        }
        if (iVar12 == 0) {
          for (uVar20 = 0; uVar20 < param_1[9]; uVar20 = uVar20 + 1) {
            FUN_00010d04(&local_478,4);
            uVar13 = FUN_0000f1ac(param_1,uVar20,0x11111);
            local_478 = CONCAT44(local_478._4_4_,uVar13);
            iVar31 = 1;
            if (6 < param_1[(ulong)uVar20 * 6 + 0x40]) {
              iVar31 = 2;
            }
            uVar16 = FUN_00022c1c(param_1[(ulong)uVar20 * 6 + 0x3c],(uint *)&local_478,iVar31,0);
            if ((int)uVar16 != 0) {
              FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_ControlPath_Commit failed!\n");
              iVar12 = 5;
            }
          }
        }
      }
    }
  }
  return iVar12;
}


//==== FUNC FUN_0000ee84 @ 0000ee84

undefined4 FUN_0000ee84(long param_1)

{
  uint uVar1;
  undefined4 *puVar2;
  ulong uVar3;
  int iVar4;
  undefined8 uVar5;
  long lVar6;
  long *plVar7;
  uint uVar8;
  long lVar9;
  uint uVar10;
  ulong uVar11;
  ulong uVar12;
  undefined4 local_24c;
  undefined4 local_248;
  undefined4 local_244;
  uint local_240;
  undefined8 local_238;
  undefined4 local_230;
  undefined8 local_210;
  undefined8 local_200;
  undefined4 local_1f8;
  undefined4 local_1e8;
  undefined4 local_190 [2];
  uint local_188;
  undefined4 uStack_184;
  undefined8 local_180;
  undefined1 auStack_178 [40];
  undefined4 local_150;
  undefined4 local_130 [2];
  long alStack_128 [10];
  uint *local_d8;
  undefined4 *puStack_d0;
  int local_c0;
  undefined4 uStack_bc;
  ulong local_b8;
  undefined4 local_b0;
  undefined4 local_a8 [2];
  undefined1 *local_a0;
  undefined8 *local_90;
  undefined4 *local_88;
  int *local_80;
  undefined4 *local_78;
  undefined4 *local_68;
  
  for (uVar11 = 0; (uint)uVar11 < *(uint *)(param_1 + 0x28); uVar11 = (ulong)((uint)uVar11 + 1)) {
    uVar10 = *(uint *)(param_1 + uVar11 * 0x18 + 0x100);
    if ((uVar10 != 0) && (uVar5 = FUN_000247cc(uVar10,0), (int)uVar5 != 0)) {
      FUN_0001096c(1,(byte *)"MDPLib: Failed to disable the interface failed!\n");
    }
  }
  local_24c = 0;
  uVar11 = 0;
  do {
    uVar10 = (uint)uVar11;
    if (*(uint *)(param_1 + 0x24) <= uVar10) {
      return local_24c;
    }
    iVar4 = *(int *)(param_1 + 0x1f0);
    uVar8 = *(uint *)(param_1 + 0x34);
    uVar12 = (ulong)uVar8;
    FUN_00010d04(&local_180,8);
    local_180 = 1;
    FUN_00010d04(auStack_178,0x48);
    lVar9 = param_1 + uVar11 * 0x18;
    local_150 = *(undefined4 *)(lVar9 + 0xf4);
    FUN_00010d04(local_a8,0x20);
    local_a0 = auStack_178;
    local_90 = &local_180;
    local_a8[0] = *(undefined4 *)(lVar9 + 0xf8);
    FUN_00010d04(&local_c0,0x18);
    if (*(int *)(lVar9 + 0x100) != 0) {
      puVar2 = &DAT_0004c770;
      if (iVar4 != 0) {
        puVar2 = &DAT_0004c938;
      }
      if (0x12 < uVar8) {
        uVar12 = 0;
      }
      uVar3 = uVar11;
      if (1 < uVar10) {
        uVar3 = 0;
      }
      uStack_bc = puVar2[uVar12 * 6 + uVar3 * 3 + 1];
      local_c0 = *(int *)(lVar9 + 0x100);
    }
    if (*(int *)(param_1 + 0x24) == 2) {
      uVar8 = *(uint *)(param_1 + 0x34);
      uVar12 = (ulong)uVar8;
      if (0x12 < uVar8) {
        uVar12 = 0;
      }
      local_b8 = (&DAT_0004d268)[uVar12];
      if (uVar8 - 9 < 2) {
        local_b8 = (ulong)*(uint *)(param_1 + 1000);
      }
      if (local_b8 == 1) {
        local_b0 = 1;
      }
      if (uVar10 != 1) goto LAB_0000f014;
      uVar8 = 1;
    }
    else {
LAB_0000f014:
      uVar8 = 0;
    }
    FUN_00010d04(&local_188,8);
    uStack_184 = *(undefined4 *)(param_1 + 0x40);
    local_188 = *(uint *)(param_1 + 0x3c) >> (*(int *)(param_1 + 0x24) == 2);
    FUN_00010d04(local_190,8);
    local_190[0] = 0;
    FUN_00010d04(&local_238,0xa8);
    local_238 = 1;
    local_230 = 0;
    local_210 = 1;
    local_200 = 1;
    local_1f8 = 0;
    local_1e8 = 0xff;
    FUN_00010d04(local_130,0x70);
    local_130[0] = *(undefined4 *)(lVar9 + 0xf8);
    local_d8 = &local_188;
    puStack_d0 = local_190;
    plVar7 = alStack_128;
    for (lVar6 = 0; lVar6 != 6; lVar6 = lVar6 + 1) {
      *plVar7 = (long)&local_238;
      plVar7 = plVar7 + 1;
    }
    FUN_00010d04(&local_248,0xc);
    if (*(long *)(param_1 + 0x3a0) != 0) {
      local_248 = *(undefined4 *)
                   (&DAT_0004cf28 + (ulong)*(uint *)(param_1 + uVar11 * 0x18 + 0x104) * 8);
    }
    local_240 = *(uint *)(param_1 + uVar11 * 0x18 + 0x104);
    if (local_b8 != 0) {
      local_244 = *(undefined4 *)(&DAT_0004cf2c + (ulong)local_240 * 8);
    }
    FUN_00010d04(&local_88,0x28);
    local_88 = local_a8;
    local_78 = local_130;
    local_68 = &local_248;
    if (*(int *)(lVar9 + 0x100) != 0) {
      local_80 = &local_c0;
    }
    uVar1 = uVar8 | 0x100;
    if (uVar10 != 1) {
      uVar1 = uVar8;
    }
    uVar5 = FUN_00022828(*(uint *)(param_1 + uVar11 * 0x18 + 0xf0),&local_88,uVar1);
    if ((int)uVar5 != 0) {
      FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_ControlPath_Setup failed!\n");
      local_24c = 5;
    }
    uVar11 = (ulong)(uVar10 + 1);
  } while( true );
}


//==== FUNC FUN_0000f1ac @ 0000f1ac

uint FUN_0000f1ac(uint *param_1,uint param_2,uint param_3)

{
  undefined4 *puVar1;
  uint uVar2;
  ulong uVar3;
  ulong uVar4;
  uint uVar5;
  ulong uVar6;
  
  if (param_1 != (uint *)0x0) {
    uVar2 = *param_1;
    uVar3 = (ulong)uVar2;
    if (param_2 < 2 && uVar2 < 8) {
      uVar4 = (ulong)param_1[0xd];
      uVar6 = (ulong)param_2;
      if (7 < uVar2) {
        uVar3 = 0;
      }
      if (1 < param_2) {
        uVar6 = 0;
      }
      if (((param_3 & 1) == 0) || (0x19 < (uint)(&DAT_0004c630)[uVar3 * 10 + uVar6 * 5])) {
        uVar2 = 0;
      }
      else {
        uVar2 = *(uint *)(&DAT_0004d4c0 + (ulong)(uint)(&DAT_0004c630)[uVar3 * 10 + uVar6 * 5] * 4);
      }
      if (((param_3 >> 4 & 1) != 0) && ((uint)(&DAT_0004c638)[uVar6 * 5 + uVar3 * 10] < 8)) {
        uVar2 = *(uint *)(&UNK_0004d528 + (ulong)(uint)(&DAT_0004c638)[uVar6 * 5 + uVar3 * 10] * 4)
                | uVar2;
      }
      uVar2 = uVar2 | (param_3 & 0x100) << 9;
      if (((param_3 >> 0xc & 1) != 0) && ((uint)(&DAT_0004c63c)[uVar6 * 5 + uVar3 * 10] < 6)) {
        uVar2 = *(uint *)(&UNK_0004d548 + (ulong)(uint)(&DAT_0004c63c)[uVar6 * 5 + uVar3 * 10] * 4)
                | uVar2;
      }
      if ((param_3 >> 0x10 & 1) == 0) {
        return uVar2;
      }
      if (0x12 < param_1[0xd]) {
        uVar4 = 0;
      }
      puVar1 = &DAT_0004c770;
      if (param_1[0x7c] != 0) {
        puVar1 = &DAT_0004c938;
      }
      uVar5 = 0x80000000;
      if (6 < (uint)puVar1[uVar4 * 6 + uVar6 * 3]) {
        uVar5 = 0x10000;
      }
      if (0xc < (uint)puVar1[uVar4 * 6 + uVar6 * 3]) {
        uVar5 = 0;
      }
      return uVar5 | uVar2;
    }
  }
  return 0;
}


//==== FUNC FUN_0000f2fc @ 0000f2fc

int FUN_0000f2fc(uint *param_1)

{
  undefined4 *puVar1;
  ulong uVar2;
  uint uVar3;
  int iVar4;
  undefined8 uVar5;
  char *pcVar6;
  ulong uVar7;
  uint uVar8;
  ulong uVar9;
  long alStack_e0 [9];
  undefined8 *local_98;
  undefined8 *local_90;
  ulong *puStack_88;
  ulong local_70;
  undefined8 local_68;
  
  if ((param_1 == (uint *)0x0) || (7 < *param_1)) {
    iVar4 = 2;
  }
  else {
    iVar4 = 0;
    uVar9 = 0;
    while (uVar8 = (uint)uVar9, uVar8 < param_1[10]) {
      uVar3 = param_1[uVar9 * 6 + 0x40];
      if (uVar3 != 0) {
        uVar7 = (ulong)param_1[0xd];
        puVar1 = &DAT_0004c770;
        if (param_1[0x7c] != 0) {
          puVar1 = &DAT_0004c938;
        }
        if (0x12 < param_1[0xd]) {
          uVar7 = 0;
        }
        uVar2 = uVar9;
        if (1 < uVar8) {
          uVar2 = 0;
        }
        if (puVar1[uVar7 * 6 + uVar2 * 3 + 1] == 1) {
          uVar5 = FUN_000247cc(uVar3,0);
          if ((int)uVar5 != 0) goto LAB_0000f420;
          FUN_00010d04(alStack_e0,0x70);
          FUN_00010d04(&local_68,8);
          local_68 = *(undefined8 *)(param_1 + 0xcc);
          local_98 = &local_68;
          uVar7 = FUN_00024110(param_1[uVar9 * 6 + 0x40],alStack_e0);
          if ((int)uVar7 == 0) {
            uVar3 = param_1[uVar9 * 6 + 0x40];
            FUN_00010d04(alStack_e0,0x70);
            FUN_00010d04(&local_68,8);
            FUN_00010d04(&local_70,8);
            puStack_88 = &local_70;
            local_70 = (ulong)(*(long *)(param_1 + 0xd4) == 0);
            local_68 = 1;
            local_90 = &local_68;
            uVar9 = FUN_00024110(uVar3,alStack_e0);
            iVar4 = 0;
            if ((int)uVar9 != 0) {
              iVar4 = 5;
            }
            goto LAB_0000f430;
          }
          pcVar6 = "MDPLib: SetupAutoRefresh failed!\n";
        }
        else {
          uVar5 = FUN_000247cc(uVar3,1);
          if ((int)uVar5 == 0) goto LAB_0000f430;
LAB_0000f420:
          pcVar6 = "MDPLib: HAL_MDP_Interface_Enable failed!\n";
        }
        FUN_0001096c(1,(byte *)pcVar6);
        iVar4 = 5;
      }
LAB_0000f430:
      uVar9 = (ulong)(uVar8 + 1);
    }
    if (iVar4 == 0) {
      iVar4 = FUN_0000dcbc((long)param_1);
    }
  }
  return iVar4;
}


//==== FUNC FUN_0000f4d8 @ 0000f4d8

undefined8 FUN_0000f4d8(long param_1)

{
  uint *puVar1;
  ulong uVar2;
  undefined8 uVar3;
  long lVar4;
  ulong uVar5;
  undefined1 auStack_d0 [8];
  undefined1 auStack_c8 [8];
  long alStack_c0 [10];
  undefined1 *local_70;
  undefined1 *puStack_68;
  
  if (param_1 == 0) {
    uVar3 = 2;
  }
  else {
    for (uVar5 = 0; (uint)uVar5 < *(uint *)(param_1 + 0x28); uVar5 = (ulong)((uint)uVar5 + 1)) {
      lVar4 = param_1 + uVar5 * 0x18;
      if (*(int *)(lVar4 + 0x100) != 0) {
        puVar1 = (uint *)(lVar4 + 0x100);
        FUN_00010d04(alStack_c0,0x70);
        FUN_00010d04(auStack_c8,8);
        FUN_00010d04(auStack_d0,8);
        local_70 = auStack_c8;
        puStack_68 = auStack_d0;
        uVar2 = FUN_00024110(*puVar1,alStack_c0);
        if ((int)uVar2 != 0) {
          FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_PingPong_Setup failed!\n");
        }
        uVar3 = FUN_000247cc(*puVar1,0);
        if ((int)uVar3 != 0) {
          FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_Interface_Enable failed!\n");
        }
      }
    }
    if (*(undefined **)(param_1 + 0x600) != (undefined *)0x0) {
      thunk_FUN_0000c370(*(undefined **)(param_1 + 0x600));
    }
    uVar3 = 0;
  }
  return uVar3;
}


//==== FUNC FUN_0000f5dc @ 0000f5dc

undefined4 FUN_0000f5dc(uint *param_1,undefined4 param_2,long param_3)

{
  undefined4 *puVar1;
  ulong uVar2;
  uint uVar3;
  undefined8 uVar4;
  ulong uVar5;
  int iVar6;
  uint uVar7;
  ulong uVar8;
  uint uVar9;
  undefined4 local_174;
  uint *local_170 [2];
  uint *local_160;
  uint local_148 [2];
  undefined1 *local_140;
  undefined8 *local_130;
  uint local_128 [24];
  undefined4 *local_c8;
  undefined4 local_b8 [2];
  undefined1 auStack_b0 [72];
  undefined8 local_68;
  
  if (param_1 == (uint *)0x0) {
    local_174 = 2;
  }
  else {
    local_174 = 0;
    uVar8 = 0;
    while (uVar7 = (uint)uVar8, uVar7 < param_1[9]) {
      uVar5 = (ulong)param_1[0xd];
      puVar1 = &DAT_0004c770;
      if (param_1[0x7c] != 0) {
        puVar1 = &DAT_0004c938;
      }
      if (0x12 < param_1[0xd]) {
        uVar5 = 0;
      }
      uVar2 = uVar8;
      if (1 < uVar7) {
        uVar2 = 0;
      }
      if (param_1[uVar8 * 6 + 0x40] != 0) {
        if (param_3 == 1) {
          FUN_00010d04(&local_68,8);
          local_68 = 1;
          FUN_00010d04(auStack_b0,0x48);
          FUN_00010d04(local_b8,8);
          local_b8[0] = param_2;
          FUN_00010d04(local_148,0x20);
          local_140 = auStack_b0;
          local_130 = &local_68;
          local_148[0] = param_1[uVar8 * 6 + 0x3e];
          FUN_00010d04(local_128,0x70);
          local_128[0] = param_1[uVar8 * 6 + 0x3e];
          local_c8 = local_b8;
          FUN_00010d04(local_170,0x28);
          local_170[0] = local_148;
          local_160 = local_128;
          uVar4 = FUN_00022828(param_1[uVar8 * 6 + 0x3c],local_170,0);
          if ((int)uVar4 != 0) {
            FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_ControlPath_Setup failed!\n");
            local_174 = 5;
          }
          uVar9 = (uint)(puVar1[uVar5 * 6 + uVar2 * 3 + 1] == 1);
        }
        else {
          FUN_0000ee84((long)param_1);
          uVar9 = 0;
        }
        FUN_00010d04(local_128,4);
        uVar3 = FUN_0000f1ac(param_1,uVar7,0x111);
        local_128[0] = local_128[0] | uVar3;
        iVar6 = 1;
        if (6 < param_1[uVar8 * 6 + 0x40]) {
          iVar6 = 2;
        }
        uVar4 = FUN_00022c1c(param_1[uVar8 * 6 + 0x3c],local_128,iVar6,uVar9);
        if ((int)uVar4 != 0) {
          FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_ControlPath_Commit failed!\n");
          local_174 = 5;
        }
        if (((param_3 == 1) && (puVar1[uVar5 * 6 + uVar2 * 3 + 1] == 0)) &&
           (uVar4 = FUN_000247cc(puVar1[uVar5 * 6 + uVar2 * 3],1), (int)uVar4 != 0)) {
          FUN_0001096c(1,(byte *)"MDPLib: HAL_MDP_Interface_Enable failed!\n");
          local_174 = 5;
        }
      }
      uVar8 = (ulong)(uVar7 + 1);
    }
  }
  return local_174;
}


//==== FUNC FUN_0000f844 @ 0000f844

ulong FUN_0000f844(ulong param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = (uint)param_1;
  if (uVar2 != 0) {
    if (0 < (int)uVar2) {
      return (ulong)-(uVar2 >> 0x15);
    }
    uVar1 = -uVar2 >> 0x15;
    if ((-uVar2 & 0x1fffff) != 0) {
      uVar1 = uVar1 + 1;
    }
    param_1 = (ulong)uVar1;
  }
  return param_1;
}


//==== FUNC FUN_0000f86c @ 0000f86c

undefined8
FUN_0000f86c(byte *param_1,ulong param_2,byte *param_3,int param_4,long param_5,undefined4 param_6)

{
  bool bVar1;
  undefined8 uVar2;
  byte *pbVar3;
  ulong uVar4;
  
  uVar2 = 1;
  if (((param_1 != (byte *)0x0) && (param_3 != (byte *)0x0)) && (param_5 != 0)) {
    uVar4 = 0xffffffffffffffff;
    do {
      pbVar3 = param_1;
      uVar4 = uVar4 + 1;
      if ((param_2 & 0xffffffff) <= uVar4) {
        return 1;
      }
      bVar1 = FUN_00014138(pbVar3,param_3,(uint)*(ushort *)(pbVar3 + 0x1c),param_4);
      param_1 = pbVar3 + 0x2e;
    } while (!bVar1);
    pbVar3[0x22] = (byte)param_5;
    uVar2 = 0;
    pbVar3[0x26] = (byte)((ulong)param_5 >> 0x20);
    pbVar3[0x29] = (byte)((ulong)param_5 >> 0x38);
    pbVar3[0x28] = (byte)((ulong)param_5 >> 0x30);
    pbVar3[0x27] = (byte)((ulong)param_5 >> 0x28);
    pbVar3[0x25] = (byte)((ulong)param_5 >> 0x18);
    pbVar3[0x24] = (byte)((ulong)param_5 >> 0x10);
    pbVar3[0x23] = (byte)((ulong)param_5 >> 8);
    pbVar3[0x2b] = (byte)((uint)param_6 >> 8);
    pbVar3[0x2a] = (byte)param_6;
  }
  return uVar2;
}


//==== FUNC FUN_0000f958 @ 0000f958

undefined8 FUN_0000f958(long param_1,int param_2,long param_3,undefined4 param_4)

{
  undefined8 uVar1;
  uint local_a0 [16];
  long local_60;
  int local_50;
  long local_48;
  undefined4 local_40;
  long local_28;
  
  uVar1 = 1;
  local_28 = DAT_00056000;
  if (((param_2 != 0) && (param_1 != 0)) && (param_3 != 0)) {
    local_a0[0] = 0;
    local_60 = param_1;
    local_50 = param_2;
    local_48 = param_3;
    local_40 = param_4;
    while ((0 < local_50 && (1 < local_a0[0] - 3))) {
      (*(code *)(&PTR_LAB_0004d570)[local_a0[0]])(local_a0);
    }
    uVar1 = 0;
  }
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar1;
}


//==== FUNC FUN_0000febc @ 0000febc

int FUN_0000febc(byte *param_1,uint param_2,int *param_3,byte *param_4,int param_5)

{
  int iVar1;
  bool bVar2;
  bool bVar3;
  uint uVar4;
  int iVar5;
  undefined8 uVar6;
  char *pcVar7;
  byte *pbVar8;
  byte local_64 [28];
  long local_48;
  
  local_48 = DAT_00056000;
  iVar5 = 0;
  if (param_1 == (byte *)0x0) goto LAB_0000ffb4;
  local_64[0] = 0;
  uVar6 = FUN_0001401c(&DAT_0004d5e0,param_1,param_2,param_5);
  if ((int)uVar6 == 0) {
    uVar6 = FUN_0001401c(&DAT_0004d5e8,param_1,param_2,param_5);
    if ((int)uVar6 == 0) {
      FUN_00014190((char *)local_64,"</",2);
      FUN_00014190((char *)local_64,(char *)param_1,param_2);
      pcVar7 = ">";
      uVar4 = 1;
      goto LAB_0000ff28;
    }
    FUN_00014190((char *)local_64,"-->",3);
    bVar2 = true;
  }
  else {
    pcVar7 = "?>";
    uVar4 = 2;
LAB_0000ff28:
    FUN_00014190((char *)local_64,pcVar7,uVar4);
    bVar2 = false;
  }
  uVar4 = FUN_00013ff4((char *)local_64);
  pbVar8 = param_4;
  for (; param_5 != 0; param_5 = param_5 + -1) {
    if ((*pbVar8 == local_64[0]) && (bVar3 = FUN_00014138(local_64,pbVar8,uVar4,param_5), bVar3)) {
      iVar1 = (int)pbVar8 - (int)param_4;
      iVar5 = uVar4 + iVar1;
      if (param_3 != (int *)0x0) {
        if (bVar2) {
          *param_3 = 0;
        }
        else {
          *param_3 = iVar1;
        }
      }
      goto LAB_0000ffb4;
    }
    pbVar8 = pbVar8 + 1;
  }
  iVar5 = 0;
LAB_0000ffb4:
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return iVar5;
}


//==== FUNC FUN_00010100 @ 00010100

int FUN_00010100(undefined1 *param_1,uint param_2,byte *param_3,int param_4)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  
  iVar3 = param_4;
  do {
    if (iVar3 < 1) {
      if (iVar3 == 0) {
        iVar3 = 0;
      }
      else {
LAB_00010198:
        iVar2 = FUN_00010858(param_3,iVar3,param_1,param_2);
LAB_000101ac:
        iVar3 = iVar3 - iVar2;
      }
      return param_4 - iVar3;
    }
    bVar1 = *param_3;
    if ((0x20 < bVar1) || ((1L << ((ulong)bVar1 & 0x3f) & 0x100002601U) == 0)) {
      if ((iVar3 < 3) || ((bVar1 != 0x30 || ((param_3[1] & 0xdf) != 0x58)))) goto LAB_00010198;
      iVar2 = FUN_00010704(param_3,iVar3,param_1,param_2);
      goto LAB_000101ac;
    }
    param_3 = param_3 + 1;
    iVar3 = iVar3 + -1;
  } while( true );
}


//==== FUNC FUN_000103a4 @ 000103a4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int FUN_000103a4(undefined1 *param_1,undefined8 param_2,long param_3,int param_4)

{
  uint uVar1;
  int iVar2;
  byte *pbVar3;
  undefined1 **ppuVar4;
  uint uVar5;
  long lVar6;
  long lVar7;
  undefined1 *puVar8;
  undefined1 *puVar9;
  undefined1 *local_60 [2];
  
  lVar7 = 0;
  iVar2 = param_4;
  while (0 < iVar2) {
    if (*(char *)(param_3 + lVar7) == '{') goto LAB_000103f8;
    lVar7 = lVar7 + 1;
    iVar2 = iVar2 + -1;
  }
  if (iVar2 == 0) {
    iVar2 = 0;
  }
  else {
LAB_000103f8:
    pbVar3 = (byte *)(param_3 + lVar7 + 1);
    uVar1 = FUN_00010704(pbVar3,(param_4 + -1) - (int)lVar7,param_1,4);
    lVar6 = 0;
    iVar2 = ((param_4 + -1) - uVar1) - (int)lVar7;
    puVar8 = param_1 + _DAT_0004d560;
    puVar9 = param_1 + _UNK_0004d568;
    uVar5 = (uint)(uVar1 != 0);
    if (uVar1 != 0) {
      pbVar3 = (byte *)(param_3 + (ulong)uVar1 + lVar7 + 1);
    }
    ppuVar4 = local_60;
    for (; lVar6 != 2; lVar6 = lVar6 + 1) {
      local_60[1] = puVar9;
      local_60[0] = puVar8;
      for (; (0 < iVar2 && (9 < *pbVar3 - 0x30)); pbVar3 = pbVar3 + 1) {
        iVar2 = iVar2 + -1;
      }
      uVar1 = FUN_00010704(pbVar3,iVar2,*ppuVar4,2);
      iVar2 = iVar2 - uVar1;
      if (uVar1 != 0) {
        uVar5 = uVar5 + 1;
        pbVar3 = pbVar3 + uVar1;
      }
      ppuVar4 = ppuVar4 + 1;
    }
    lVar7 = 0;
    puVar8 = param_1 + 8;
    while (lVar7 != 8) {
      for (; (0 < iVar2 && (9 < *pbVar3 - 0x30)); pbVar3 = pbVar3 + 1) {
        iVar2 = iVar2 + -1;
      }
      uVar1 = FUN_00010704(pbVar3,iVar2,puVar8,1);
      lVar7 = lVar7 + 1;
      iVar2 = iVar2 - uVar1;
      if (uVar1 != 0) {
        uVar5 = uVar5 + 1;
        pbVar3 = pbVar3 + uVar1;
      }
      puVar8 = puVar8 + 1;
    }
    if (uVar5 != 0xb) {
      return 0;
    }
  }
  return param_4 - iVar2;
}


//==== FUNC FUN_0001054c @ 0001054c

int FUN_0001054c(undefined1 *param_1,uint param_2,byte *param_3,int param_4)

{
  uint uVar1;
  int iVar2;
  uint uVar3;
  
  uVar3 = 0;
  iVar2 = param_4;
  while (uVar3 < param_2 && 0 < iVar2) {
    if ((*param_3 < 0x21) && ((1L << ((ulong)*param_3 & 0x3f) & 0x100002601U) != 0)) {
      param_3 = param_3 + 1;
      iVar2 = iVar2 + -1;
    }
    else {
      uVar1 = FUN_00010704(param_3,iVar2,param_1,4);
      if (uVar1 == 0) {
        param_3 = param_3 + iVar2;
        iVar2 = 0;
      }
      else {
        param_1 = param_1 + 4;
        uVar3 = uVar3 + 4;
        param_3 = param_3 + uVar1;
        iVar2 = iVar2 - uVar1;
      }
    }
  }
  return param_4 - iVar2;
}


//==== FUNC FUN_0001060c @ 0001060c

int FUN_0001060c(undefined1 *param_1,uint param_2,byte *param_3,int param_4)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  uint uVar4;
  
  uVar4 = 0;
  iVar3 = param_4;
  do {
    while( true ) {
      while( true ) {
        if (iVar3 < 1 || param_2 <= uVar4) {
          return param_4 - iVar3;
        }
        bVar1 = *param_3;
        if ((0x20 < bVar1) || ((1L << ((ulong)bVar1 & 0x3f) & 0x100002601U) == 0)) break;
        param_3 = param_3 + 1;
        iVar3 = iVar3 + -1;
      }
      if ((2 < iVar3) && ((bVar1 == 0x30 && ((param_3[1] & 0xdf) == 0x58)))) break;
      uVar2 = FUN_00010858(param_3,iVar3,param_1,4);
      if (uVar2 == 0) goto LAB_000106d4;
LAB_000106a8:
      param_1 = param_1 + 4;
      uVar4 = uVar4 + 4;
      param_3 = param_3 + uVar2;
      iVar3 = iVar3 - uVar2;
    }
    uVar2 = FUN_00010704(param_3,iVar3,param_1,4);
    if (uVar2 != 0) goto LAB_000106a8;
LAB_000106d4:
    param_3 = param_3 + iVar3;
    iVar3 = 0;
  } while( true );
}


//==== FUNC FUN_00010704 @ 00010704

int FUN_00010704(byte *param_1,int param_2,undefined1 *param_3,uint param_4)

{
  uint uVar1;
  byte bVar2;
  int iVar3;
  ulong uVar4;
  int iVar5;
  byte *pbVar6;
  uint *puVar7;
  uint uVar8;
  uint local_4;
  
  iVar3 = 0;
  do {
    bVar2 = *param_1;
    if (bVar2 < 0x21 && (1L << ((ulong)bVar2 & 0x3f) & 0x100000601U) != 0) {
      if (param_2 == 0) {
        iVar5 = 0;
        goto LAB_00010844;
      }
    }
    else if ((param_2 == 0) || (bVar2 != 0xd)) break;
    param_1 = param_1 + 1;
    iVar3 = iVar3 + 1;
  } while( true );
  iVar5 = param_2;
  if (param_2 < 3) {
    if (param_2 == 0) goto LAB_00010844;
  }
  else if (bVar2 == 0x30) {
    pbVar6 = param_1 + 2;
    iVar5 = param_2 + -2;
    if ((param_1[1] & 0xdf) != 0x58) {
      pbVar6 = param_1;
      iVar5 = param_2;
    }
    param_1 = pbVar6;
  }
  pbVar6 = param_1 + -1;
  while (((iVar3 < 8 && (iVar5 != 0)) &&
         (((int)(char)pbVar6[1] - 0x30U < 10 || (((int)(char)pbVar6[1] & 0xffffffdfU) - 0x41 < 6))))
        ) {
    iVar3 = iVar3 + 1;
    iVar5 = iVar5 + -1;
    pbVar6 = pbVar6 + 1;
  }
  if (iVar3 == 0) {
    return 0;
  }
  local_4 = 0;
  uVar8 = 0;
  do {
    bVar2 = *pbVar6;
    uVar1 = (int)(char)bVar2 + 0xd0;
    if ('9' < (char)bVar2) {
      uVar1 = ((int)(char)bVar2 & 0xdfU) + 0xc9;
    }
    local_4 = (uVar1 & 0xff) << (ulong)(uVar8 & 0x1f) | local_4;
    iVar3 = iVar3 + -1;
    uVar8 = uVar8 + 4;
    pbVar6 = pbVar6 + -1;
  } while (iVar3 != 0);
  puVar7 = &local_4;
  for (uVar4 = 0; uVar4 != param_4; uVar4 = uVar4 + 1) {
    *param_3 = (char)*puVar7;
    param_3 = param_3 + 1;
    puVar7 = (uint *)((long)puVar7 + 1);
  }
LAB_00010844:
  return param_2 - iVar5;
}


//==== FUNC FUN_00010858 @ 00010858

int FUN_00010858(byte *param_1,int param_2,undefined1 *param_3,uint param_4)

{
  byte bVar1;
  bool bVar2;
  int iVar3;
  ulong uVar4;
  int iVar5;
  int iVar6;
  int *piVar7;
  byte *pbVar8;
  int iVar9;
  int iVar10;
  int local_4;
  
  iVar3 = 0;
  do {
    bVar1 = *param_1;
    if (bVar1 < 0x21 && (1L << ((ulong)bVar1 & 0x3f) & 0x100000601U) != 0) {
      if (param_2 == 0) goto LAB_00010954;
    }
    else if ((param_2 == 0) || (bVar1 != 0xd)) {
      if (param_2 == 0) {
LAB_00010954:
        iVar6 = 0;
      }
      else {
        bVar2 = bVar1 == 0x2d;
        if (bVar2) {
          param_1 = param_1 + 1;
        }
        iVar5 = 1;
        if (bVar2) {
          iVar5 = -1;
        }
        iVar6 = param_2 - (uint)bVar2;
        pbVar8 = param_1 + -1;
        while (((iVar3 < 10 && (iVar6 != 0)) && (pbVar8[1] - 0x30 < 10))) {
          iVar3 = iVar3 + 1;
          iVar6 = iVar6 + -1;
          pbVar8 = pbVar8 + 1;
        }
        if (iVar3 == 0) {
          return 0;
        }
        iVar9 = 0;
        iVar10 = 1;
        do {
          iVar3 = iVar3 + -1;
          iVar9 = iVar9 + ((char)*pbVar8 + -0x30) * iVar10;
          iVar10 = iVar10 * 10;
          pbVar8 = pbVar8 + -1;
        } while (iVar3 != 0);
        local_4 = iVar9 * iVar5;
        piVar7 = &local_4;
        for (uVar4 = 0; uVar4 != param_4; uVar4 = uVar4 + 1) {
          *param_3 = (char)*piVar7;
          param_3 = param_3 + 1;
          piVar7 = (int *)((long)piVar7 + 1);
        }
      }
      return param_2 - iVar6;
    }
    param_1 = param_1 + 1;
    iVar3 = iVar3 + 1;
  } while( true );
}


//==== FUNC FUN_0001096c @ 0001096c

void FUN_0001096c(int param_1,byte *param_2)

{
  uint uVar1;
  uint uVar2;
  long alStack_4d0 [128];
  byte abStack_8c [100];
  long local_28;
  
  local_28 = DAT_00056000;
  uVar2 = 2;
  if (param_1 != 1) {
    uVar2 = 0x80000000;
  }
  uVar1 = 0x40;
  if (param_1 != 2) {
    uVar1 = uVar2;
  }
  FUN_00014b30(abStack_8c,100,param_2,alStack_4d0 + 0x80);
  if ((int)uVar1 < 0) {
    FUN_00003660((ulong)uVar1,abStack_8c);
  }
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return;
}


//==== FUNC FUN_00010a48 @ 00010a48

void FUN_00010a48(uint *param_1,uint *param_2)

{
  uint uVar1;
  
  if (((ulong)param_2 & 1) == 0) {
    if (((uint)param_2 >> 1 & 1) == 0) {
      uVar1 = *param_2;
    }
    else {
      uVar1 = *param_2;
    }
  }
  else {
    uVar1 = (uint)(byte)*param_2 | (uint)*(ushort *)((long)param_2 + 3) << 0x18;
  }
  *param_1 = uVar1;
  return;
}


//==== FUNC thunk_FUN_00003638 @ 00010a7c

void thunk_FUN_00003638(void)

{
  DataMemoryBarrier(3,3);
  return;
}


//==== FUNC FUN_00010a80 @ 00010a80

undefined8 FUN_00010a80(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  undefined8 uVar2;
  undefined4 local_28;
  undefined4 local_24;
  undefined4 uStack_20;
  undefined4 local_1c;
  long local_18;
  
  local_18 = DAT_00056000;
  local_1c = DAT_0004d608;
  local_24 = DAT_0004d600;
  uStack_20 = DAT_0004d604;
  local_28 = DAT_0004d5fc;
  lVar1 = (**(code **)(DAT_000d0d40 + 0x58))(L"UEFIDisplayInfo",&local_28,6,param_2,param_1);
  uVar2 = 0;
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,
                 (byte *)
                 "MDPSystem: Failed to update UEFI Environment variable (UEFIDisplayInfo)!\n");
    uVar2 = 5;
  }
  if (DAT_00056000 != local_18) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC thunk_FUN_0000398c @ 00010b1c

void thunk_FUN_0000398c(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  if (param_3 != 0) {
    if (~(ulong)param_1 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (~(ulong)param_2 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_1 != param_2) {
      FUN_00003d6c(param_1,param_2,param_3);
      return;
    }
  }
  return;
}


//==== FUNC FUN_00010b20 @ 00010b20

long FUN_00010b20(long param_1,undefined8 *param_2)

{
  long lVar1;
  undefined8 local_28;
  
  local_28 = 0;
  lVar1 = -0x7ffffffffffffffe;
  if (((param_1 != 0) && (param_2 != (undefined8 *)0x0)) &&
     (lVar1 = (**(code **)(DAT_000d0d40 + 0x48))(param_1,&DAT_00056038,0,&local_28,0),
     lVar1 == -0x7ffffffffffffffb)) {
    lVar1 = 0;
    *param_2 = local_28;
  }
  return lVar1;
}


//==== FUNC FUN_00010b9c @ 00010b9c

undefined8 FUN_00010b9c(long param_1,long param_2,long param_3)

{
  undefined8 uVar1;
  undefined4 local_14;
  
  local_14 = 0;
  if (((param_1 == 0) || (param_2 == 0)) || (param_3 == 0)) {
    FUN_00003660(0x80000000,(byte *)"MDPSystem: Null parameter\n");
    uVar1 = 0x8000000000000002;
  }
  else {
    uVar1 = (**(code **)(DAT_000d0d40 + 0x48))(param_1,&DAT_00056038,&local_14,param_3,param_2);
  }
  return uVar1;
}


//==== FUNC FUN_00010c0c @ 00010c0c

undefined8 FUN_00010c0c(long param_1,long param_2,undefined8 param_3,uint param_4)

{
  undefined8 uVar1;
  
  if ((param_1 == 0) || (param_2 == 0)) {
    return 0x8000000000000002;
  }
                    /* WARNING: Could not recover jumptable at 0x00010c40. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d0d40 + 0x58))(param_1,&DAT_00056038,param_4 & 1 | 6,param_3,param_2);
  return uVar1;
}


//==== FUNC FUN_00010c50 @ 00010c50

undefined8 FUN_00010c50(undefined4 param_1)

{
  int iVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 local_30;
  undefined8 *local_28;
  long local_18;
  
  local_18 = 0;
  local_30 = 0;
  local_28 = (undefined8 *)0x0;
  lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000562a8,0,&local_18);
  if ((((lVar2 != 0) || ((**(code **)(local_18 + 8))(&local_28), local_28 == (undefined8 *)0x0)) ||
      (iVar1 = (*(code *)*local_28)(&local_30), iVar1 != 0)) ||
     ((iVar1 = (*(code *)local_28[8])(local_30,0), iVar1 != 0 ||
      (uVar3 = (*(code *)local_28[2])(local_30,"\\_SB_.MDP",0,param_1), (int)uVar3 != 0)))) {
    uVar3 = 5;
  }
  return uVar3;
}


//==== FUNC FUN_00010d04 @ 00010d04

void FUN_00010d04(undefined8 param_1,undefined8 param_2)

{
                    /* WARNING: Could not recover jumptable at 0x00010d14. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(DAT_000d0d18 + 0x168))(param_1,param_2,0);
  return;
}


//==== FUNC FUN_00010d18 @ 00010d18

void FUN_00010d18(undefined8 param_1,undefined4 param_2,undefined8 param_3)

{
                    /* WARNING: Could not recover jumptable at 0x00010d30. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(DAT_000d0d18 + 0x168))(param_1,param_3,param_2);
  return;
}


//==== FUNC thunk_FUN_0000c35c @ 00010d34

void thunk_FUN_0000c35c(undefined1 *param_1)

{
  FUN_0000c328(4,param_1);
  return;
}


//==== FUNC thunk_FUN_0000c370 @ 00010d38

void thunk_FUN_0000c370(undefined *param_1)

{
  if (param_1 == (undefined *)0x0) {
    return;
  }
  thunk_FUN_0000c2f0(param_1);
  return;
}


//==== FUNC FUN_00010d3c @ 00010d3c

void FUN_00010d3c(int param_1)

{
  if (DAT_000d4bd0 == 1) {
    FUN_000057b8(param_1);
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00010d64. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(DAT_000d0d18 + 0xf8))(param_1 * 1000);
  return;
}


//==== FUNC FUN_00010d68 @ 00010d68

void FUN_00010d68(undefined4 param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00010d78. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(DAT_000d0d18 + 0xf8))(param_1);
  return;
}


//==== FUNC FUN_00010d7c @ 00010d7c

ulong FUN_00010d7c(uint param_1)

{
  undefined4 uVar1;
  uint uVar2;
  ulong uVar3;
  long lVar4;
  ulong uVar5;
  int iVar6;
  undefined4 local_1c8;
  undefined4 uStack_1c4;
  int local_1c0;
  undefined4 local_1b8;
  undefined4 uStack_1b4;
  undefined4 local_1b0;
  undefined4 uStack_1ac;
  undefined4 local_1a8;
  int local_1a4;
  uint uStack_1a0;
  uint local_19c;
  undefined4 uStack_198;
  int local_194;
  int local_190;
  undefined4 uStack_18c;
  undefined4 local_188;
  uint local_180;
  long local_17c;
  ulong local_174;
  undefined4 local_16c;
  byte local_13c [4];
  undefined1 auStack_138 [40];
  int local_110;
  uint auStack_f0 [2];
  undefined4 local_e8;
  undefined4 local_d8;
  int local_d4;
  int local_d0;
  long local_68;
  
  uVar5 = (ulong)param_1;
  if (7 < param_1) {
    uVar5 = 0;
  }
  local_68 = DAT_00056000;
  uVar1 = (&DAT_000d15a0)[uVar5 * 0x184];
  uVar3 = FUN_0001980c(param_1,5,auStack_f0);
  if ((int)uVar3 != 0) goto LAB_00010f6c;
  local_13c[0] = 0;
  FUN_00010d04(&local_1b8,0x78);
  FUN_00010d04(&local_1c8,0xc);
  lVar4 = FUN_00003108("Display Reserved",auStack_138);
  iVar6 = local_110;
  if (lVar4 != 0) {
    iVar6 = 0x800000;
  }
  FUN_00019468(local_13c);
  local_1b0 = local_d8;
  uStack_1ac = 0;
  local_1b8 = 0xaa0103;
  uStack_1b4 = local_e8;
  local_1a8 = (undefined4)*(undefined8 *)(&DAT_000d15b8 + uVar5 * 0x184);
  local_16c = 0;
  local_194 = (&DAT_000d15c0)[uVar5 * 0x184];
  local_19c = (&DAT_000d15ac)[uVar5 * 0x184];
  uStack_198 = (&DAT_000d15b0)[uVar5 * 0x184];
  local_180 = (uint)local_13c[0];
  uStack_1a0 = 0;
  if (local_19c != 0) {
    uStack_1a0 = (uint)(local_194 << 3) / local_19c;
  }
  local_1a4 = iVar6;
  if (param_1 == 0) {
    if ((&DAT_000d1668)[uVar5 * 0xc2] == 0) {
      if ((DAT_00029424 != 0) && (DAT_00029428 != 0)) {
        if (local_d4 == 0x43) {
          uVar2 = DAT_00029424 * 1000000;
          local_174 = (ulong)uVar2;
          if (uVar2 == 0) goto LAB_00010ef4;
          uVar3 = (ulong)(uVar2 >> 0xc);
          if ((uVar2 & 0xfc0) != 0) {
            uVar3 = uVar3 + 1;
          }
          local_17c = FUN_00003394(uVar3,(ulong)(uint)(DAT_00029428 << 10));
          if (local_17c == 0) {
            FUN_00003660(0x80000000,
                         (byte *)
                         "MDPAllocateReservedMemory() failed to allocate %d bytes (%d pages).\n");
            local_174 = 0;
            local_17c = 0;
            goto LAB_00010f08;
          }
          local_174 = uVar3 << 0xc;
        }
        else {
          local_174 = 0;
LAB_00010ef4:
          local_17c = 0;
        }
      }
      (&DAT_000d1668)[uVar5 * 0xc2] = local_174;
    }
LAB_00010f08:
    local_190 = local_d0;
    if ((&DAT_000d1aac)[uVar5 * 0x184] != 0) {
      local_190 = (&DAT_000d1aac)[uVar5 * 0x184];
    }
    uStack_18c = 1;
    local_188 = uVar1;
  }
  uVar3 = FUN_00010a80(&local_1b8,0x78);
  uStack_1c4 = (&DAT_000d15b8)[uVar5 * 0x184];
  local_1c0 = iVar6 + -0x100000;
  local_1c8 = 1;
  FUN_00012738(uStack_1c4,local_1c0);
  FUN_00010c0c(0x4d6e4,(long)&local_1c8,0xc,0);
LAB_00010f6c:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar3 & 0xffffffff;
}


//==== FUNC FUN_00010fd0 @ 00010fd0

undefined8 FUN_00010fd0(int param_1)

{
  if (param_1 != 0) {
    return 2;
  }
  if (DAT_000d4bd8 == 0) {
    DAT_000d4bd8 = 1;
    return 0;
  }
  return 5;
}


//==== FUNC FUN_00011000 @ 00011000

undefined8 FUN_00011000(undefined8 param_1)

{
  if ((int)param_1 == 0) {
    DAT_000d4bd8 = 0;
    return param_1;
  }
  return 2;
}


//==== FUNC FUN_00011018 @ 00011018

undefined4 FUN_00011018(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  undefined4 uVar2;
  
  lVar1 = FUN_0000316c(param_1,param_2);
  uVar2 = 0;
  if (lVar1 != 0) {
    uVar2 = 5;
  }
  return uVar2;
}


//==== FUNC FUN_00011038 @ 00011038

undefined8 FUN_00011038(undefined8 param_1)

{
  long lVar1;
  undefined8 uVar2;
  int local_14;
  
  local_14 = 0;
  lVar1 = FUN_0000316c("EnableDisplayThread",&local_14);
  uVar2 = 3;
  if ((lVar1 == 0) && (local_14 != 0)) {
    uVar2 = 0;
    DAT_000d4bd0 = param_1;
  }
  return uVar2;
}


//==== FUNC FUN_00011088 @ 00011088

undefined4 FUN_00011088(void)

{
  long lVar1;
  undefined4 uVar2;
  
  lVar1 = FUN_00011574();
  uVar2 = 0;
  if (lVar1 != 0) {
    uVar2 = 5;
  }
  return uVar2;
}


//==== FUNC FUN_000110a8 @ 000110a8

undefined4 FUN_000110a8(void)

{
  long lVar1;
  undefined4 uVar2;
  
  lVar1 = FUN_00011580();
  uVar2 = 0;
  if (lVar1 != 0) {
    uVar2 = 5;
  }
  return uVar2;
}


//==== FUNC FUN_000110c8 @ 000110c8

undefined8 FUN_000110c8(undefined8 param_1,undefined4 *param_2)

{
  long lVar1;
  undefined8 uVar2;
  ulong uVar3;
  undefined4 uVar4;
  byte local_68 [64];
  long local_28;
  
  local_28 = DAT_00056000;
  local_68[0x30] = 0;
  local_68[0x31] = 0;
  local_68[0x32] = 0;
  local_68[0x33] = 0;
  local_68[0x34] = 0;
  local_68[0x35] = 0;
  local_68[0x36] = 0;
  local_68[0x37] = 0;
  local_68[0x38] = 0;
  local_68[0x39] = 0;
  local_68[0x3a] = 0;
  local_68[0x3b] = 0;
  local_68[0x3c] = 0;
  local_68[0x3d] = 0;
  local_68[0x3e] = 0;
  local_68[0x3f] = 0;
  local_68[0x20] = 0;
  local_68[0x21] = 0;
  local_68[0x22] = 0;
  local_68[0x23] = 0;
  local_68[0x24] = 0;
  local_68[0x25] = 0;
  local_68[0x26] = 0;
  local_68[0x27] = 0;
  local_68[0x28] = 0;
  local_68[0x29] = 0;
  local_68[0x2a] = 0;
  local_68[0x2b] = 0;
  local_68[0x2c] = 0;
  local_68[0x2d] = 0;
  local_68[0x2e] = 0;
  local_68[0x2f] = 0;
  local_68[0x10] = 0;
  local_68[0x11] = 0;
  local_68[0x12] = 0;
  local_68[0x13] = 0;
  local_68[0x14] = 0;
  local_68[0x15] = 0;
  local_68[0x16] = 0;
  local_68[0x17] = 0;
  local_68[0x18] = 0;
  local_68[0x19] = 0;
  local_68[0x1a] = 0;
  local_68[0x1b] = 0;
  local_68[0x1c] = 0;
  local_68[0x1d] = 0;
  local_68[0x1e] = 0;
  local_68[0x1f] = 0;
  local_68[0] = 0;
  local_68[1] = 0;
  local_68[2] = 0;
  local_68[3] = 0;
  local_68[4] = 0;
  local_68[5] = 0;
  local_68[6] = 0;
  local_68[7] = 0;
  local_68[8] = 0;
  local_68[9] = 0;
  local_68[10] = 0;
  local_68[0xb] = 0;
  local_68[0xc] = 0;
  local_68[0xd] = 0;
  local_68[0xe] = 0;
  local_68[0xf] = 0;
  lVar1 = FUN_00011580();
  uVar4 = 0;
  uVar2 = 5;
  if (lVar1 == 0) {
    uVar3 = FUN_000048e4(local_68);
    uVar4 = (undefined4)uVar3;
    uVar2 = 0;
  }
  *param_2 = uVar4;
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_00011164 @ 00011164

long FUN_00011164(long param_1,undefined8 param_2,undefined8 param_3)

{
  ulong uVar1;
  long lVar2;
  long local_30;
  undefined8 uStack_28;
  long local_18;
  
  local_18 = 0;
  local_30 = param_1;
  uStack_28 = param_2;
  uVar1 = FUN_000164ac(&local_30);
  lVar2 = 0;
  if ((((uVar1 & 0xff) == 0) &&
      (lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000562b8,0,&local_18), lVar2 == 0)) &&
     (local_18 != 0)) {
    lVar2 = (**(code **)(local_18 + 8))(param_3);
  }
  return lVar2;
}


//==== FUNC FUN_000111dc @ 000111dc

undefined8 FUN_000111dc(uint *param_1)

{
  undefined8 uVar1;
  ulong uVar2;
  undefined *puVar3;
  undefined1 auStack_90 [112];
  
  uVar1 = FUN_00021f08(param_1,(long)auStack_90);
  if ((int)uVar1 == 0) {
    uVar2 = (ulong)param_1[1];
    if ((param_1[1] < 6) && ((0x2cUL >> (uVar2 & 0x3f) & 1) == 0)) {
      uVar1 = 0;
      puVar3 = (&PTR_LAB_0004d748)[uVar2];
      *(undefined **)(param_1 + 6) = (&PTR_PTR_0004d718)[uVar2];
      *(undefined **)(param_1 + 8) = puVar3;
    }
    else {
      uVar1 = 3;
    }
  }
  else {
    uVar1 = 7;
  }
  return uVar1;
}


//==== FUNC FUN_00011254 @ 00011254

ulong FUN_00011254(int param_1,uint *param_2,uint param_3)

{
  uint uVar1;
  ulong uVar2;
  undefined8 uVar3;
  
  uVar2 = 0x8000000000000002;
  if (param_1 == 4) {
    if ((param_2 != (uint *)0x0) && (param_3 != 0)) {
      uVar3 = FUN_0001c0a8((undefined8 *)param_2,param_3);
      uVar2 = 0;
      if ((int)uVar3 != 0) {
        uVar2 = 0x8000000000000003;
      }
    }
  }
  else if (param_1 == 1) {
    if ((param_2 != (uint *)0x0) && (param_3 - 1 < 0x100)) {
      uVar1 = FUN_00011088();
      if (uVar1 == 0) {
        uVar2 = 0;
      }
      else {
        uVar2 = (ulong)uVar1;
      }
    }
  }
  else if (param_1 == 0) {
    if ((param_2 != (uint *)0x0) && (param_3 == 8)) {
      uVar2 = FUN_00011968(param_2);
      return uVar2;
    }
  }
  else {
    uVar2 = 0x8000000000000003;
  }
  return uVar2;
}


//==== FUNC FUN_00011574 @ 00011574

undefined8 FUN_00011574(void)

{
  return 0x800000000000000e;
}


//==== FUNC FUN_00011580 @ 00011580

undefined8 FUN_00011580(void)

{
  return 0x800000000000000e;
}


//==== FUNC FUN_0001158c @ 0001158c

void FUN_0001158c(long param_1,int param_2,int param_3,int param_4,long *param_5)

{
  char *pcVar1;
  ulong uVar2;
  long lVar3;
  char *pcVar4;
  
  if (param_1 != 0) {
    pcVar1 = (char *)*param_5;
    if (param_2 == 0) {
      FUN_000116b0(pcVar1,0x100,";");
      pcVar1 = (char *)*param_5;
      pcVar4 = " msm_drm.dsi_display1=";
    }
    else {
      pcVar4 = " msm_drm.dsi_display0=";
    }
    FUN_000116b0(pcVar1,0x100,pcVar4);
    uVar2 = FUN_000044d8(pcVar4);
    lVar3 = *param_5;
    *param_5 = (long)(lVar3 + uVar2);
    FUN_000116b0((char *)(lVar3 + uVar2),0x100,(char *)(param_1 + 0x44));
    uVar2 = FUN_000044d8((char *)(param_1 + 0x44));
    lVar3 = *param_5;
    *param_5 = (long)(lVar3 + uVar2);
    if (param_3 != 0) {
      FUN_000116b0((char *)(lVar3 + uVar2),0x100,"config");
      lVar3 = *param_5;
      *param_5 = lVar3 + 6;
      *(char *)(lVar3 + 6) = (char)param_3 + '/';
      lVar3 = *param_5;
      *param_5 = lVar3 + 1;
      *(undefined1 *)(lVar3 + 1) = 0;
    }
    if (param_4 != 0) {
      FUN_000116b0((char *)*param_5,0x100,":timing");
      lVar3 = *param_5;
      *param_5 = lVar3 + 7;
      *(char *)(lVar3 + 7) = (char)param_4 + '/';
      lVar3 = *param_5;
      *param_5 = lVar3 + 1;
      *(undefined1 *)(lVar3 + 1) = 0;
    }
  }
  return;
}


//==== FUNC FUN_000116b0 @ 000116b0

void FUN_000116b0(char *param_1,uint param_2,char *param_3)

{
  uint uVar1;
  ulong uVar2;
  ulong uVar3;
  
  uVar2 = FUN_000044d8(param_3);
  uVar3 = FUN_000044d8(param_1);
  uVar1 = (int)uVar3 + 1;
  if ((param_2 <= uVar1) || (uVar1 = param_2 - uVar1, uVar1 == 0)) {
    return;
  }
  if ((uint)uVar2 <= uVar1) {
    uVar1 = (uint)uVar2;
  }
  FUN_00004554(param_1 + (uVar3 & 0xffffffff),param_3,(char *)(ulong)(uVar1 + 1));
  return;
}


//==== FUNC FUN_00011728 @ 00011728

long FUN_00011728(byte *param_1,long *param_2,uint *param_3,undefined4 *param_4,ulong param_5)

{
  bool bVar1;
  long lVar2;
  long lVar3;
  undefined *puVar4;
  ulong local_168;
  uint local_15c;
  ushort local_158 [130];
  int local_54;
  
  local_54 = 0;
  local_15c = 0;
  if (param_1 == (byte *)0x0) {
    return -0x7ffffffffffffffe;
  }
  if (param_2 == (long *)0x0) {
    return -0x7ffffffffffffffe;
  }
  if (param_3 == (uint *)0x0) {
    return -0x7ffffffffffffffe;
  }
  if (param_4 == (undefined4 *)0x0) {
    return -0x7ffffffffffffffe;
  }
  if ((*param_2 != 0) && (*param_3 == 0)) {
    return -0x7ffffffffffffffe;
  }
  if ((param_5 & 1) != 0) {
    local_158[0] = 0;
    local_158[1] = 0;
    local_158[2] = 0;
    local_158[3] = 0;
    lVar2 = FUN_00016138((long *)&DAT_00056108,param_1,param_2,(undefined8 *)local_158);
    if (lVar2 == 0) {
      *param_4 = local_158._0_4_;
      return 0;
    }
    return lVar2;
  }
  lVar2 = FUN_0000316c("EnablePlatPartition",&local_54);
  if ((lVar2 == 0) && (local_54 == 1)) {
    FUN_00016f6c((ushort *)L"plat");
    FUN_0000490c(param_1,local_158);
    bVar1 = FUN_000167c0();
    if (bVar1) {
      puVar4 = &DAT_00056068;
      lVar2 = FUN_000170ac(local_158,0x56068,0x56088,0,'\x01',0,&local_15c);
      if (lVar2 == 0) goto LAB_000118c8;
      puVar4 = &DAT_00056078;
    }
    else {
      bVar1 = FUN_000165dc();
      if (!bVar1) goto LAB_00011874;
      puVar4 = &DAT_000560a8;
    }
    lVar2 = FUN_000170ac(local_158,(long)puVar4,0x56088,0,'\x01',0,&local_15c);
    if (lVar2 == 0) {
LAB_000118c8:
      lVar2 = *param_2;
      if ((lVar2 == 0) || (*param_3 < local_15c)) {
        lVar3 = FUN_000033ec((ulong)local_15c);
        if (lVar3 == 0) {
          return -0x7ffffffffffffff7;
        }
        if (lVar2 != 0) {
          FUN_000034a0();
        }
        *param_2 = lVar3;
        *param_3 = local_15c;
        lVar2 = *param_2;
      }
      local_168 = (ulong)local_15c;
      lVar2 = FUN_00017314(local_158,(long)puVar4,0x56088,0,'\x01',0,(long *)&local_168,0,lVar2,
                           local_15c);
      if (lVar2 == 0) {
        *param_4 = (int)local_168;
        return 0;
      }
      return lVar2;
    }
  }
LAB_00011874:
  local_168 = 0;
  FUN_0000490c(param_1,local_158);
  lVar3 = FUN_000173c4(local_158,param_2,&local_168);
  lVar2 = -0x7fffffffffffffff;
  if (-1 < lVar3) {
    lVar2 = lVar3;
  }
  *param_4 = (int)local_168;
  return lVar2;
}


//==== FUNC FUN_00011968 @ 00011968

undefined8 FUN_00011968(uint *param_1)

{
  uint uVar1;
  uint uVar2;
  undefined8 *puVar3;
  uint uVar4;
  uint uVar5;
  undefined8 uVar6;
  ulong uVar7;
  undefined8 *puVar8;
  undefined8 *puVar9;
  long lVar10;
  char *pcVar11;
  ulong uVar12;
  uint local_68;
  int local_64;
  undefined8 *local_58;
  
  uVar6 = FUN_00018f98(param_1);
  if ((int)uVar6 != 0) {
    pcVar11 = "Display: Failed to validate device tree header\n";
LAB_000119cc:
    FUN_00003660(0x80000000,(byte *)pcVar11);
    return 0x800000000000000e;
  }
  uVar4 = thunk_FUN_000050d8(param_1[1]);
  uVar7 = FUN_00018970(param_1,param_1,uVar4 + 0x400);
  if ((int)uVar7 != 0) {
    pcVar11 = "Display: Failed to move/resize device tree buffer\n";
    goto LAB_000119cc;
  }
  local_68 = 0;
  uVar7 = FUN_0001810c(param_1,(ulong *)"/chosen");
  uVar4 = (uint)uVar7;
  if ((int)uVar4 < 0) {
    pcVar11 = "ERROR: Could not find chosen node ...\n";
LAB_00011b00:
    FUN_00003660(0x80000000,(byte *)pcVar11);
  }
  else {
    puVar8 = (undefined8 *)FUN_00018570((long)param_1,uVar4,(ulong *)"bootargs",&local_68);
    uVar5 = local_68;
    if ((puVar8 == (undefined8 *)0x0) || (uVar7 = (ulong)local_68, (int)local_68 < 1)) {
      pcVar11 = "Display: Could not get bootargs from device tree\n";
      goto LAB_00011b00;
    }
    local_58 = (undefined8 *)0x0;
    local_64 = 0;
    FUN_000126fc(&local_58,&local_64);
    puVar3 = local_58;
    if ((local_64 != 0) && (local_58 != (undefined8 *)0x0)) {
      uVar1 = local_64 + 1;
      uVar2 = uVar1 + uVar5;
      puVar9 = (undefined8 *)thunk_FUN_0000c35c((undefined1 *)(ulong)uVar2);
      if (puVar9 == (undefined8 *)0x0) {
        pcVar11 = "Display: Failed to allocate memory for display command line\n";
        goto LAB_00011b00;
      }
      uVar12 = (ulong)(uVar5 - 1);
      thunk_FUN_0000398c(puVar9,puVar8,uVar12);
      *(undefined1 *)((long)puVar9 + uVar12) = 0x20;
      thunk_FUN_0000398c((undefined8 *)((long)puVar9 + uVar7),puVar3,(ulong)uVar1);
      uVar7 = FUN_000186d0(param_1,uVar4,(ulong *)"bootargs",puVar9,uVar2);
      if ((int)uVar7 != 0) {
        FUN_00003660(0x80000000,
                     (byte *)
                     "Display: Failed to update display command line on device tree. Return code: %d\n"
                    );
      }
      thunk_FUN_0000c370((undefined *)puVar9);
    }
  }
  local_58 = (undefined8 *)((ulong)local_58 & 0xffffffff00000000);
  uVar7 = FUN_0001810c(param_1,(ulong *)"/reserved-memory/splash_region");
  uVar4 = (uint)uVar7;
  if ((int)uVar4 < 0) {
    pcVar11 = "Display: Could not get splash memory region node\n";
  }
  else {
    lVar10 = FUN_00018504((long)param_1,uVar4,(ulong *)&DAT_0004e054,(uint *)&local_58);
    uVar1 = DAT_000d4dd8;
    uVar5 = DAT_000d4dd4;
    if (lVar10 == 0) {
      pcVar11 = "Display: Could not find the splash reg property\n";
    }
    else {
      if ((uint)local_58 != 0x10) {
        FUN_00003660(0x80000000,
                     (byte *)
                     "Display: Splash memory node size mismatch in device tree. Expected: %d, Actual: %d\n"
                    );
        goto LAB_00011bd8;
      }
      *(undefined4 *)(lVar10 + 0xc) = 0;
      uVar5 = thunk_FUN_000050d8(uVar5);
      *(uint *)(lVar10 + 0x10) = uVar5;
      *(undefined4 *)(lVar10 + 0x14) = 0;
      uVar5 = thunk_FUN_000050d8(uVar1);
      *(uint *)(lVar10 + 0x18) = uVar5;
      uVar4 = FUN_00018f38((long)param_1,uVar4,(ulong *)&DAT_0004e054,(undefined8 *)(lVar10 + 0xc),
                           (uint)local_58);
      if (-1 < (int)uVar4) goto LAB_00011bd8;
      pcVar11 = "Display: Could not update splash mem device tree node\n";
    }
  }
  FUN_00003660(0x80000000,(byte *)pcVar11);
LAB_00011bd8:
  uVar6 = FUN_00018d78(param_1);
  if ((int)uVar6 != 0) {
    FUN_00003660(0x80000000,(byte *)"Display: Device tree write failed: %d\n");
  }
  return 0;
}


//==== FUNC thunk_FUN_000050d8 @ 00011c10

uint thunk_FUN_000050d8(uint param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_00005108(param_1);
  uVar2 = FUN_00005108(param_1 >> 0x10);
  return uVar2 & 0xffff | uVar1 << 0x10;
}


//==== FUNC FUN_00011c14 @ 00011c14

void FUN_00011c14(void)

{
  ulong uVar1;
  undefined4 uVar2;
  uint uVar3;
  uint uVar4;
  long lVar5;
  byte *pbVar6;
  long lVar7;
  ulong uVar8;
  uint uVar9;
  wchar16 *pwVar10;
  uint local_304;
  undefined4 uStack_300;
  undefined4 local_2fc;
  int local_2f8;
  uint uStack_2f4;
  char acStack_2ec [64];
  uint auStack_2ac [145];
  undefined1 *local_68;
  
  uVar2 = DAT_000d5608;
  lVar7 = DAT_000d5600;
  if (DAT_000d5600 != 0) {
    FUN_00010d04(&uStack_300,0x294);
    uVar8 = 0;
    uVar9 = 0x400;
    pwVar10 = u_DisplayPanelOverride_000cd360;
    local_304 = 0;
    uStack_300 = 0x48504444;
    local_2fc = 1;
    while( true ) {
      if ((7 < uVar8) || (*pwVar10 == L'\0')) goto LAB_00011e44;
      if (0x3fff < uVar9) break;
      local_68 = (undefined1 *)0x0;
      lVar5 = FUN_00010b20((long)pwVar10,&local_68);
      if (lVar5 == 0) {
        pbVar6 = (byte *)FUN_0000c35c(local_68);
        if (pbVar6 == (byte *)0x0) {
          FUN_00003660(0x80000000,
                       (byte *)"MDPDataPartition: Failed to allocate %d bytes for variable <%s>\n");
        }
        else {
          lVar5 = FUN_00010b9c((long)pwVar10,(long)pbVar6,(long)&local_68);
          if (lVar5 == 0) {
            uVar3 = (uint)local_68;
            if (((uint)local_68 != 0) && (pbVar6 != (byte *)0x0)) {
              uVar4 = FUN_00013804(pbVar6,(uint)local_68);
              uVar1 = (ulong)local_304;
              FUN_000042bc((ushort *)pwVar10,acStack_2ec + uVar1 * 0x50);
              auStack_2ac[uVar1 * 0x14] = uVar9;
              auStack_2ac[uVar1 * 0x14 + 1] = uVar3;
              auStack_2ac[uVar1 * 0x14 + 2] = uVar4 & 0xff;
              if (0x4000 - uVar9 < uVar3) {
                FUN_00003660(0x80000000,
                             (byte *)
                             "MDPDataPartition: Failed to save variable <%a>. Data size(%d) > Available(%d)\n"
                            );
              }
              else {
                lVar5 = (**(code **)(lVar7 + 0x10))(lVar7,uVar2,uVar9,uVar3,pbVar6);
                if (lVar5 == 0) {
                  uVar9 = uVar9 + uVar3 + 0x3f & 0xffffffc0;
                  local_304 = local_304 + 1;
                }
                else {
                  FUN_00003660(0x80000000,
                               (byte *)
                               "MDPDataPartition: Failed to write variable %d bytes to partition offset 0x%x. Reason: %r\n"
                              );
                }
              }
              FUN_0000c370(pbVar6);
            }
          }
          else {
            FUN_00003660(0x80000000,
                         (byte *)
                         "MDPDataPartition: Failed to get boot service variable <%s>. Reason %r\n");
            FUN_0000c370(pbVar6);
          }
        }
      }
      uVar8 = uVar8 + 1;
      pwVar10 = pwVar10 + 0x40;
    }
    FUN_00003660(0x80000000,
                 (byte *)
                 "MDPDataPartition: Failed to save all display variables. Ran out of space after %d variables\n"
                );
LAB_00011e44:
    local_2f8 = uVar9 - 0x400;
    uStack_2f4 = local_304;
    lVar7 = (**(code **)(lVar7 + 0x10))(lVar7,uVar2,0,0x294,&uStack_300);
    if (lVar7 < 0) {
      FUN_00003660(0x80000000,
                   (byte *)
                   "MDPDataPartition: Failed to write partition header to display partition. Reason: %r\n"
                  );
    }
    else if (lVar7 == 0) {
      return;
    }
  }
  FUN_00003660(0x80000000,
               (byte *)
               "MDPDataPartition: Failed to save display boot service variables. Reason: %r\n");
  return;
}


//==== FUNC FUN_00011ec0 @ 00011ec0

void FUN_00011ec0(void)

{
  int iVar1;
  ulong uVar2;
  long lVar3;
  char *pcVar4;
  char *pcVar5;
  uint uVar6;
  byte *pbVar7;
  undefined8 local_150;
  long local_148 [32];
  long local_48;
  
  local_48 = DAT_00056000;
  FUN_00010d04(&DAT_000d4be0,0x600);
  FUN_00010d04(local_148,0x88);
  uVar2 = FUN_0001980c(0,10,(uint *)local_148);
  if ((int)uVar2 == 0) {
    local_150 = local_150 & 0xffffffff00000000;
    if (local_148[0] != 0) {
      FUN_00010d04(&DAT_000d4ddc,0x400);
      uVar6 = (uint)local_150;
      while (*(int *)(local_148[0] + (ulong)uVar6 * 0xe0 + 0x40) != 0) {
        if (uVar6 == 0) {
          uVar6 = 0;
        }
        else {
          FUN_000116b0(&DAT_000d4ddc,0x400,",");
          uVar6 = (uint)local_150;
        }
        FUN_000116b0(&DAT_000d4ddc,0x400,(char *)(local_148[0] + (ulong)uVar6 * 0xe0));
        uVar6 = (uint)local_150 + 1;
        local_150 = CONCAT44(local_150._4_4_,uVar6);
      }
      DAT_000d4cc8 = local_148[0];
    }
    FUN_00010c0c(0x4e518,(long)&local_150,4,0);
    lVar3 = FUN_000043f8(&DAT_000d4ddc);
    FUN_00010c0c(0x4e54e,0xd4ddc,lVar3,0);
  }
  FUN_00010d04(local_148,0x100);
  local_150 = 0x100;
  iVar1 = FUN_000110a8();
  if (iVar1 == 0) {
    FUN_00003660(0x80000000,(byte *)"DisplayUtils: Panel override command: <%a>\n");
    pbVar7 = (byte *)((long)&local_150 + 7);
    do {
      pbVar7 = pbVar7 + 1;
    } while (*pbVar7 == 0x20);
    uVar2 = FUN_000044d8("none");
    lVar3 = FUN_000046b4(pbVar7,&DAT_0004e325,uVar2);
    if (lVar3 == 0) {
      DAT_000d4cc0 = 1;
      DAT_000d4cb8 = DAT_000d4cb8 | 0x480;
    }
    else {
      FUN_00010d04(&DAT_000d4be0,0xe0);
      pcVar4 = FUN_000047f4((char *)pbVar7,"prim:");
      if (pcVar4 == (char *)0x0) {
        pcVar4 = FUN_000047f4((char *)pbVar7,"sec:");
        if (pcVar4 == (char *)0x0) {
          pcVar4 = FUN_00013830((char *)pbVar7);
          if (pcVar4 == (char *)0x0) {
            uVar2 = FUN_000044d8((char *)pbVar7);
            iVar1 = (int)uVar2;
          }
          else {
            iVar1 = (int)pcVar4 - (int)pbVar7;
          }
          pcVar4 = (char *)((long)&IMAGE_DOS_HEADER_00000000.e_lfanew + 3);
          if (iVar1 < 0x40) {
            pcVar4 = (char *)(long)iVar1;
          }
          FUN_00004554(&DAT_000d4be0,(char *)pbVar7,pcVar4);
        }
      }
      else {
        pcVar4 = pcVar4 + 5;
        pcVar5 = FUN_00013830(pcVar4);
        if (pcVar5 == (char *)0x0) {
          uVar2 = FUN_000044d8(pcVar4);
          pcVar5 = pcVar4 + uVar2;
        }
        iVar1 = (int)pcVar5 - (int)pcVar4;
        pcVar5 = (char *)((long)&IMAGE_DOS_HEADER_00000000.e_lfanew + 3);
        if (iVar1 < 0x40) {
          pcVar5 = (char *)(long)iVar1;
        }
        FUN_00004554(&DAT_000d4be0,pcVar4,pcVar5);
        DAT_000d4c1f = 0;
      }
      DAT_000d4c20 = FUN_00013890(&DAT_000d4be0);
      if (DAT_000d4c20 == 0) {
        DAT_000d4cc0 = 0;
      }
      else {
        pcVar4 = FUN_000047f4((char *)pbVar7,"sec:");
        if (pcVar4 == (char *)0x0) {
          pcVar4 = (char *)0x0;
          DAT_000d4c38 = 0;
        }
        else {
          pcVar4 = pcVar4 + 4;
          pcVar5 = FUN_00013830(pcVar4);
          if (pcVar5 == (char *)0x0) {
            uVar2 = FUN_000044d8(pcVar4);
            pcVar5 = pcVar4 + uVar2;
          }
          iVar1 = (int)pcVar5 - (int)pcVar4;
          pcVar5 = (char *)((long)&IMAGE_DOS_HEADER_00000000.e_lfanew + 3);
          if (iVar1 < 0x40) {
            pcVar5 = (char *)(long)iVar1;
          }
          FUN_00004554(&DAT_000d4c38,pcVar4,pcVar5);
          DAT_000d4c77 = 0;
          DAT_000d4c78 = FUN_00013890(&DAT_000d4c38);
          DAT_000d4c80 = 0;
          pcVar5 = FUN_000047f4(pcVar4,":cfg");
          if (pcVar5 != (char *)0x0) {
            uVar2 = FUN_000048bc((byte *)(pcVar5 + 4));
            DAT_000d4c80 = (int)uVar2 + 1;
          }
        }
        DAT_000d4c28 = 0;
        pcVar5 = FUN_000047f4((char *)pbVar7,":cfg");
        if ((pcVar5 != (char *)0x0) && ((pcVar4 == (char *)0x0 || (pcVar5 < pcVar4)))) {
          uVar2 = FUN_000048bc((byte *)(pcVar5 + 4));
          DAT_000d4c28 = (int)uVar2 + 1;
        }
        pcVar5 = FUN_000047f4((char *)pbVar7,":timing");
        if ((pcVar5 != (char *)0x0) && ((pcVar4 == (char *)0x0 || (pcVar5 < pcVar4)))) {
          uVar2 = FUN_000048bc((byte *)(pcVar5 + 7));
          DAT_000d4c2c = (int)uVar2 + 1;
        }
        pcVar4 = FUN_000047f4((char *)pbVar7,":skip");
        if (pcVar4 != (char *)0x0) {
          DAT_000d4cb8 = DAT_000d4cb8 | 0x80;
        }
        pcVar4 = FUN_000047f4((char *)pbVar7,":cs1");
        if (pcVar4 != (char *)0x0) {
          DAT_000d4cb8 = DAT_000d4cb8 | 0x1000;
        }
        pcVar4 = FUN_000047f4((char *)pbVar7,":cs0");
        if (pcVar4 != (char *)0x0) {
          DAT_000d4cb8 = DAT_000d4cb8 | 0x2000;
        }
        pcVar4 = FUN_000047f4((char *)pbVar7,":disable");
        if (pcVar4 != (char *)0x0) {
          DAT_000d4cb8 = DAT_000d4cb8 & 0xffffcfff | 0x2000;
        }
        pcVar4 = FUN_000047f4((char *)pbVar7,":swap");
        if (pcVar4 != (char *)0x0) {
          DAT_000d4cb8 = DAT_000d4cb8 | 0x200;
        }
        DAT_000d4cb4 = 0;
        pcVar4 = FUN_000047f4((char *)pbVar7,":pll0");
        if (pcVar4 == (char *)0x0) {
          pcVar4 = FUN_000047f4((char *)pbVar7,":pll1");
          if (pcVar4 != (char *)0x0) {
            DAT_000d4cb4 = 2;
          }
        }
        else {
          DAT_000d4cb4 = 1;
        }
        DAT_000d4c90 = 0;
        pcVar4 = FUN_000047f4((char *)pbVar7,"#sim-hwte");
        if (pcVar4 == (char *)0x0) {
          pcVar4 = FUN_000047f4((char *)pbVar7,"#sim-swte");
          if (pcVar4 == (char *)0x0) {
            pcVar4 = FUN_000047f4((char *)pbVar7,"#sim");
            if (pcVar4 == (char *)0x0) {
              if (DAT_000d4c90 == 0) {
                DAT_000d4cc0 = 1;
                goto LAB_00012388;
              }
            }
            else {
              DAT_000d4c90 = 1;
            }
          }
          else {
            DAT_000d4c90 = 2;
          }
        }
        else {
          DAT_000d4c90 = 3;
        }
        DAT_000d4cc0 = 1;
        DAT_000d4cb8 = DAT_000d4cb8 & 0xffffcfff | 0x2000;
      }
    }
  }
LAB_00012388:
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return;
}


//==== FUNC FUN_000123c8 @ 000123c8

undefined * FUN_000123c8(void)

{
  undefined *puVar1;
  
  puVar1 = (undefined *)0x0;
  if (DAT_000d4cc0 != 0) {
    puVar1 = &DAT_000d4be0;
  }
  return puVar1;
}


//==== FUNC FUN_000123e0 @ 000123e0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_000123e0(int param_1)

{
  int iVar1;
  ulong uVar2;
  ulong uVar3;
  char *pcVar4;
  undefined8 local_c0;
  uint local_b8;
  long local_38;
  
  local_38 = DAT_00056000;
  FUN_00010d04(&DAT_000d4cd0,0x100);
  if (DAT_000d4cc8 == 0) {
    FUN_0001096c(2,(byte *)"DisplayDxe: DT info is null pointer\n");
  }
  else {
    uVar2 = 0;
    do {
      uVar3 = uVar2;
      iVar1 = *(int *)(DAT_000d4cc8 + uVar3 * 0xe0 + 0x40);
      if (iVar1 == 0) goto LAB_000124f4;
      uVar2 = (ulong)((int)uVar3 + 1);
    } while (iVar1 != param_1);
    DAT_000d4c20 = (char *)(DAT_000d4cc8 + uVar3 * 0xe0);
    FUN_00004554(&DAT_000d4be0,DAT_000d4c20,(char *)IMAGE_DOS_HEADER_00000000.e_program);
    if (DAT_000d4c28 == 0) {
      DAT_000d4c28 = *(int *)(DAT_000d4cc8 + uVar3 * 0xe0 + 200);
    }
    FUN_00010d04(&local_c0,0x88);
    local_c0 = (undefined *)CONCAT44(DAT_000d4c28,*(undefined4 *)(DAT_000d4c20 + 0x40));
    uVar2 = FUN_0001980c(0,0xb,(uint *)&local_c0);
    if ((int)uVar2 == 0) {
      DAT_000d4cb8 = DAT_000d4cb8 | local_b8;
      _DAT_000d4c30 = _DAT_000d4c30 | local_b8;
    }
    else {
      FUN_00003660(0x80000000,
                   (byte *)
                   "DisplayUtils: MDPPlatformConfigure(MDPPLATFORM_CONFIG_GETPANELSUPPORTFLAGS) failed with returned error %d\n"
                  );
    }
  }
LAB_000124f4:
  if ((DAT_000d4cb8._1_1_ >> 2 & 1) == 0) {
    if ((DAT_000d4c20 != (char *)0x0) && (DAT_000d4c2c == 0)) {
      DAT_000d4c2c = *(int *)(DAT_000d4c20 + 0xcc);
    }
    if ((DAT_000d4c30 >> 5 & 1) != 0) {
      DAT_000d1aa8 = DAT_000d1aa8 | 0x2000000;
    }
    local_c0 = &DAT_000d4cd0;
    FUN_0001158c((long)DAT_000d4c20,1,DAT_000d4c28,DAT_000d4c2c,&local_c0);
    FUN_0001158c(DAT_000d4c78,0,DAT_000d4c80,DAT_000d4c84,&local_c0);
    if (DAT_000d4c90 - 1U < 3) {
      pcVar4 = (&PTR_DAT_0004e588)[(int)(DAT_000d4c90 - 1U)];
      FUN_000116b0(&DAT_000d4cd0,0x100,"#override:");
      FUN_000116b0(&DAT_000d4cd0,0x100,pcVar4);
    }
  }
  uVar2 = FUN_000044d8(&DAT_000d4cd0);
  FUN_00010c0c(0x4e4a6,0xd4cd0,uVar2 + 1,0);
  if ((DAT_000d4cb8 >> 0xc & 1) == 0) {
    if ((DAT_000d4cb8 >> 0xd & 1) != 0) {
      DAT_000d1aa8 = DAT_000d1aa8 | 0x1000000;
    }
  }
  else {
    DAT_000d1aa8 = DAT_000d1aa8 & 0xfeffffff;
  }
  if (DAT_00056000 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return;
}


//==== FUNC FUN_00012628 @ 00012628

undefined8 FUN_00012628(void)

{
  ulong uVar1;
  undefined8 uVar2;
  uint local_b0;
  undefined4 uStack_ac;
  uint local_a8;
  long local_28;
  
  local_28 = DAT_00056000;
  if (DAT_000d4cc0 == 1) {
    if ((char)DAT_000d4cb8 < '\0') {
LAB_000126d0:
      uVar2 = 1;
      goto LAB_000126d4;
    }
    if (DAT_000d4c20 != 0) {
      FUN_00010d04(&local_b0,0x88);
      local_b0 = *(uint *)(DAT_000d4c20 + 0x40);
      uStack_ac = DAT_000d4c28;
      uVar1 = FUN_0001980c(0,0xb,&local_b0);
      if ((int)uVar1 == 0) {
        DAT_000d4cb8 = DAT_000d4cb8 | local_a8;
        if ((DAT_000d4cb8 >> 7 & 1) != 0) goto LAB_000126d0;
      }
      else {
        FUN_00003660(0x80000000,
                     (byte *)
                     "MDPLib: MDPPlatformConfigure(MDPPLATFORM_CONFIG_GETPANELSUPPORTFLAGS) failed! Returned %d\n"
                    );
      }
    }
  }
  uVar2 = 0;
LAB_000126d4:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_000126fc @ 000126fc

void FUN_000126fc(undefined8 *param_1,undefined4 *param_2)

{
  ulong uVar1;
  
  DAT_000d4dcf = 0;
  *param_1 = &DAT_000d4cd0;
  uVar1 = FUN_000044d8(&DAT_000d4cd0);
  *param_2 = (int)uVar1;
  return;
}


//==== FUNC FUN_00012738 @ 00012738

void FUN_00012738(undefined4 param_1,undefined4 param_2)

{
  DAT_000d4dd8 = param_2;
  DAT_000d4dd4 = param_1;
  return;
}


//==== FUNC FUN_0001274c @ 0001274c

long FUN_0001274c(char *param_1,uint param_2,byte *param_3)

{
  byte *pbVar1;
  byte *pbVar2;
  ulong uVar3;
  byte bVar4;
  byte bVar5;
  byte bVar6;
  ushort uVar7;
  uint uVar8;
  short sVar9;
  uint uVar10;
  long lVar11;
  uint *puVar12;
  long lVar13;
  byte *pbVar14;
  uint *puVar15;
  ulong uVar16;
  uint uVar17;
  uint uVar18;
  char *pcVar19;
  byte *pbVar20;
  uint uVar21;
  uint *puVar22;
  uint local_74;
  uint auStack_70 [2];
  long local_68;
  
  local_68 = 0;
  auStack_70[1] = 0;
  lVar11 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000561b8,0,&local_68);
  if ((lVar11 == 0) && (local_68 != 0)) {
    lVar11 = *(long *)(*(long *)(local_68 + 0x18) + 8);
    if ((*(int *)(lVar11 + 4) == 0) || (*(int *)(lVar11 + 8) == 0)) {
      FUN_00003660(0x80000000,
                   (byte *)"DisplayUtils: Invalid inputs of horizontal / vertical resolution.\r\n");
    }
    else if ((param_1 != (char *)0x0) && (param_2 != 0)) {
      if (param_2 < 0x36) {
        return -0x7ffffffffffffffe;
      }
      if (((*param_1 == 'B') && (param_1[1] == 'M')) && (*(int *)(param_1 + 0x1e) == 0)) {
        uVar7 = *(ushort *)(param_1 + 0x1c);
        if (0x20 < uVar7) {
          return -0x7ffffffffffffffd;
        }
        if ((1L << ((ulong)(byte)*(ushort *)(param_1 + 0x1c) & 0x3f) & 0x101000100U) == 0) {
          return -0x7ffffffffffffffd;
        }
        bVar5 = param_1[0x15];
        bVar6 = param_1[0x14];
        uVar10 = *(uint *)(param_1 + 0x12);
        uVar8 = *(uint *)(param_1 + 0x12);
        uVar21 = *(uint *)(param_1 + 0x16);
        uVar3 = (ulong)uVar8;
        if ((ulong)(uVar21 * uVar8 * (uint)uVar7 >> 3) <= (ulong)param_2 - 0x36) {
          uVar18 = uVar8 * (uVar7 >> 3) + 3 & 0xfffffffc;
          if ((int)uVar21 < 0) {
            uVar21 = -uVar21;
            uVar16 = (ulong)*(uint *)(param_1 + 10);
          }
          else {
            uVar17 = uVar18 * (uVar21 - 1);
            uVar18 = -uVar18;
            uVar16 = (ulong)*(uint *)(param_1 + 10) + (ulong)uVar17;
          }
          pcVar19 = param_1 + uVar16;
          lVar11 = uVar3 << 2;
          puVar12 = (uint *)FUN_000033ec((ulong)(uVar21 * (int)lVar11));
          if (puVar12 == (uint *)0x0) {
            return -0x7ffffffffffffff7;
          }
          local_74 = 0;
          auStack_70[0] = 0;
          FUN_00012b68(uVar8,uVar21,auStack_70,&local_74,param_3);
          pbVar20 = (byte *)(pcVar19 + 2);
          puVar22 = puVar12;
          for (uVar17 = 0; uVar17 != uVar21; uVar17 = uVar17 + 1) {
            sVar9 = *(short *)(param_1 + 0x1c);
            if (sVar9 == 0x18) {
              pbVar14 = pbVar20;
              puVar15 = puVar12;
              for (uVar16 = 0; uVar16 != uVar3; uVar16 = uVar16 + 1) {
                bVar4 = *pbVar14;
                pbVar1 = pbVar14 + -1;
                pbVar2 = pbVar14 + -2;
                pbVar14 = pbVar14 + 3;
                *puVar15 = (uint)bVar4 << 0x10 | (uint)*pbVar1 << 8 | (uint)*pbVar2;
                puVar15 = puVar15 + 1;
              }
            }
            else if (sVar9 == 0x20) {
              FUN_0000398c((undefined8 *)puVar12,(undefined8 *)pcVar19,(ulong)(uVar8 << 2));
            }
            else if (sVar9 == 8) {
              for (uVar16 = 0; uVar16 != uVar3; uVar16 = uVar16 + 1) {
                pbVar14 = (byte *)(param_1 + (ulong)(byte)pcVar19[uVar16] * 4 + 0x36);
                puVar12[uVar16] = (uint)pbVar14[2] << 0x10 | (uint)pbVar14[1] << 8 | (uint)*pbVar14;
              }
            }
            else {
              puVar15 = puVar12;
              for (uVar16 = 0; uVar16 != uVar8 << 2; uVar16 = uVar16 + 1) {
                *puVar15 = 0x5a;
                puVar15 = puVar15 + 1;
              }
            }
            puVar12 = puVar12 + ((ulong)(ushort)uVar10 |
                                ((ulong)bVar6 | ((ulong)bVar5 & 0x3f) << 8) << 0x10);
            pcVar19 = pcVar19 + (int)uVar18;
            pbVar20 = pbVar20 + (int)uVar18;
          }
          lVar13 = (**(code **)(local_68 + 0x10))
                             (local_68,auStack_70 + 1,0,0,0,0,0,uVar3,uVar21,0,puVar22,lVar11);
          if (lVar13 == 0) {
            lVar11 = (**(code **)(local_68 + 0x10))
                               (local_68,puVar22,2,0,0,auStack_70[0],local_74,uVar3,uVar21,lVar11);
            FUN_000034a0();
            return lVar11;
          }
          FUN_00003660(0x80000000,(byte *)"DisplayUtils: Blt(EfiBltVideoFill) failed.\r\n");
          return lVar13;
        }
      }
      goto LAB_00012904;
    }
    lVar11 = -0x7ffffffffffffffe;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"DisplayUtils: Cannot locate GraphicsOutput.\r\n");
LAB_00012904:
    lVar11 = -0x7ffffffffffffffd;
  }
  return lVar11;
}


//==== FUNC FUN_00012b68 @ 00012b68

void FUN_00012b68(uint param_1,uint param_2,uint *param_3,uint *param_4,byte *param_5)

{
  bool bVar1;
  bool bVar2;
  uint uVar3;
  uint uVar4;
  bool bVar5;
  long lVar6;
  char *pcVar7;
  uint uVar8;
  uint uVar9;
  long local_38;
  
  local_38 = 0;
  lVar6 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000561b8,0,&local_38);
  if ((lVar6 == 0) && (local_38 != 0)) {
    if ((param_3 != (uint *)0x0) && (param_4 != (uint *)0x0)) {
      lVar6 = *(long *)(*(long *)(local_38 + 0x18) + 8);
      uVar3 = *(uint *)(lVar6 + 4);
      if ((uVar3 != 0) && (uVar4 = *(uint *)(lVar6 + 8), uVar4 != 0)) {
        if ((param_5 == (byte *)0x0) || ((*param_5 & 1) == 0)) {
          uVar8 = uVar3 - param_1 >> 1;
          if (uVar3 < param_1 || uVar3 - param_1 == 0) {
            uVar8 = 0;
          }
          uVar9 = uVar4 - param_2 >> 1;
          if (uVar4 < param_2 || uVar4 - param_2 == 0) {
            uVar9 = 0;
          }
        }
        else {
          uVar8 = *(uint *)(param_5 + 4);
          uVar9 = *(uint *)(param_5 + 8);
        }
        bVar5 = -1 < (int)(uVar9 | uVar8);
        bVar1 = uVar8 <= uVar3 - 1;
        bVar2 = uVar9 <= uVar4 - 1;
        uVar3 = 0;
        if (bVar2 && (bVar1 && bVar5)) {
          uVar3 = uVar8;
        }
        uVar4 = 0;
        if (bVar2 && (bVar1 && bVar5)) {
          uVar4 = uVar9;
        }
        *param_3 = uVar3;
        *param_4 = uVar4;
        return;
      }
    }
    pcVar7 = "DisplayUtils: Invalid inputs of pPos and resolution.\r\n";
  }
  else {
    pcVar7 = "DisplayUtils: Cannot locate GraphicsOutput.\r\n";
  }
  FUN_00003660(0x80000000,(byte *)pcVar7);
  return;
}


//==== FUNC FUN_00012c80 @ 00012c80

long FUN_00012c80(void)

{
  long lVar1;
  char *pcVar2;
  uint local_74;
  undefined8 uStack_70;
  undefined8 local_68;
  wchar16 *local_58;
  undefined1 auStack_50 [8];
  long local_48;
  
  lVar1 = DAT_000d51e0;
  if (DAT_000d51e0 == 0) {
    local_68 = 0;
    local_74 = 2;
    local_58 = L"privdata2";
    lVar1 = FUN_00016aec(0x602,&uStack_70,(long)auStack_50,&local_74);
    if ((lVar1 < 0) || (local_74 != 1)) {
      pcVar2 = "GetBlkIOHandles error\n";
    }
    else {
      DAT_000d51e0 = FUN_000033ec(0x4000);
      if (DAT_000d51e0 != 0) {
        (**(code **)(local_48 + 0x18))
                  (local_48,**(undefined4 **)(local_48 + 8),0,0x4000,DAT_000d51e0);
        FUN_00003660(0x80000000,(byte *)"===Read_Privdata_Config exit=^=\n");
        return DAT_000d51e0;
      }
      pcVar2 = "====Read_Privdata_Config AllocatePool failed=====\n";
      DAT_000d51e0 = 0;
    }
    FUN_00003660(0x80000000,(byte *)pcVar2);
    lVar1 = 0;
  }
  return lVar1;
}


//==== FUNC FUN_00012d58 @ 00012d58

undefined1 * FUN_00012d58(char *param_1,char *param_2,char *param_3)

{
  byte bVar1;
  byte bVar2;
  long lVar3;
  int iVar4;
  ulong uVar5;
  char *pcVar6;
  ulong uVar7;
  long lVar8;
  char *pcVar9;
  long lVar10;
  int iVar11;
  undefined1 *puVar12;
  byte local_468 [1024];
  long local_68;
  
  local_68 = DAT_00056000;
  uVar5 = FUN_000044d8(param_3);
  bVar2 = 0;
  lVar10 = 0;
  do {
    lVar3 = (long)(int)lVar10;
    iVar4 = 0;
    do {
      do {
        iVar11 = iVar4;
        lVar10 = lVar3;
        if ((((int)uVar5 <= lVar10) || (bVar1 = param_3[lVar10], bVar1 == 0)) || (0x3ff < iVar11)) {
          puVar12 = &DAT_00044e60;
LAB_00012ecc:
          if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
            FUN_000010d8();
          }
          return puVar12;
        }
        local_468[iVar11] = bVar1;
        lVar3 = lVar10 + 1;
        iVar4 = iVar11 + 1;
      } while (bVar1 != 10);
      local_468[iVar11] = 0;
      pcVar6 = FUN_000047f4((char *)local_468,"=");
      if ((bool)(bVar2 & pcVar6 != (char *)0x0)) {
        pcVar9 = FUN_000047f4((char *)local_468,param_2);
        if (pcVar9 == (char *)0x0) break;
        if (local_468[0] == 0x2f) {
          if (local_468[1] == '/') break;
        }
        else if (local_468[0] == 0x23) break;
        puVar12 = &DAT_000d51e8;
        FUN_00004410(&DAT_000d51e8,pcVar6 + 1);
        goto LAB_00012ecc;
      }
      FUN_00004410(&DAT_000d51e8,"[");
      FUN_00004798(&DAT_000d51e8,param_1);
      FUN_00004798(&DAT_000d51e8,"]");
      uVar7 = FUN_000044d8(&DAT_000d51e8);
      lVar8 = FUN_000046b4(&DAT_000d51e8,local_468,uVar7);
      iVar4 = 0;
    } while (lVar8 != 0);
    lVar10 = lVar10 + 1;
    bVar2 = 1;
  } while( true );
}


//==== FUNC FUN_00012f08 @ 00012f08

ulong FUN_00012f08(char *param_1,char *param_2,char *param_3)

{
  byte bVar1;
  byte *pbVar2;
  byte *pbVar3;
  ulong uVar4;
  ulong uVar5;
  
  pbVar2 = FUN_00012d58(param_1,param_2,param_3);
  if (pbVar2 == (byte *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  do {
    pbVar3 = pbVar2 + 1;
    bVar1 = *pbVar2;
    pbVar2 = pbVar3;
  } while (bVar1 == 0x20);
  uVar5 = 0;
  while ((byte)(bVar1 - 0x30) < 10) {
    uVar4 = 0xffffffffffffffff;
    if ((0x1999999999999999 < uVar5) || (0x35 < bVar1 && uVar5 == 0x1999999999999999))
    goto LAB_00012f70;
    uVar5 = ((ulong)(uint)bVar1 + uVar5 * 10) - 0x30;
    bVar1 = *pbVar3;
    pbVar3 = pbVar3 + 1;
  }
  uVar4 = uVar5;
LAB_00012f70:
  return uVar4 & 0xffffffff;
}


//==== FUNC FUN_00012fa0 @ 00012fa0

ulong FUN_00012fa0(byte *param_1,byte *param_2)

{
  char *pcVar1;
  ulong uVar2;
  ushort auStack_230 [128];
  ushort auStack_130 [128];
  
  FUN_0000490c(param_1,auStack_130);
  FUN_0000490c(param_2,auStack_230);
  if ((DAT_000d55e8 == (char *)0x0) &&
     (DAT_000d55e8 = (char *)FUN_00012c80(), DAT_000d55e8 == (char *)0x0)) {
    FUN_00003660(0x80000000,(byte *)"config_data invalid\n");
    return 0;
  }
  pcVar1 = DAT_000d55e8;
  DAT_000d55e8[0x1ff] = '\0';
  uVar2 = FUN_00012f08((char *)param_1,(char *)param_2,pcVar1);
  FUN_00003660(0x80000000,(byte *)"section:%s,tag:%s,value:%d\n");
  return uVar2 & 0xffffffff;
}


//==== FUNC FUN_0001304c @ 0001304c

undefined1 * FUN_0001304c(byte *param_1,byte *param_2)

{
  char *pcVar1;
  undefined1 *puVar2;
  ushort auStack_230 [128];
  ushort auStack_130 [128];
  
  FUN_0000490c(param_1,auStack_130);
  FUN_0000490c(param_2,auStack_230);
  if ((DAT_000d55e8 == (char *)0x0) &&
     (DAT_000d55e8 = (char *)FUN_00012c80(), DAT_000d55e8 == (char *)0x0)) {
    FUN_00003660(0x80000000,(byte *)"config_data invalid\n");
    return (undefined1 *)0x0;
  }
  pcVar1 = DAT_000d55e8;
  DAT_000d55e8[0x1ff] = '\0';
  puVar2 = FUN_00012d58((char *)param_1,(char *)param_2,pcVar1);
  return puVar2;
}


//==== FUNC FUN_000130d4 @ 000130d4

char * FUN_000130d4(uint *param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  long lVar6;
  undefined8 uStack_a0;
  undefined8 local_98;
  wchar16 *local_88;
  undefined1 auStack_80 [8];
  long local_78;
  uint local_44;
  
  local_98 = 0;
  local_44 = 2;
  local_88 = L"privdata2";
  lVar6 = FUN_00016aec(0x602,&uStack_a0,(long)auStack_80,&local_44);
  if ((lVar6 < 0) || (local_44 != 1)) {
    FUN_00003660(0x80000000,(byte *)"GetBlkIOHandles error %d\n");
  }
  else {
    uVar1 = *(uint *)(*(long *)(local_78 + 8) + 0xc);
    if ((uVar1 != 0) && (uVar1 - 0x100 < 0xfff01)) {
      DAT_000d55f0 = (char *)FUN_000033ec(0x1000);
      if (DAT_000d55f0 != (char *)0x0) {
        uVar2 = 0;
        if (uVar1 != 0) {
          uVar2 = 0x100000 / uVar1;
        }
        (**(code **)(local_78 + 0x18))
                  (local_78,**(undefined4 **)(local_78 + 8),uVar2,0x1000,DAT_000d55f0);
        if ((*DAT_000d55f0 != 'B') || (DAT_000d55f0[1] != 'M')) {
          FUN_000034a0();
          DAT_000d55f0 = (char *)0x0;
          return (char *)0x0;
        }
        uVar3 = *(uint *)(DAT_000d55f0 + 0x16);
        uVar4 = *(uint *)(DAT_000d55f0 + 0x12);
        iVar5 = *(int *)(DAT_000d55f0 + 2);
        uVar1 = -uVar3;
        if (-1 < (int)uVar3) {
          uVar1 = uVar3;
        }
        FUN_00003660(0x80000000,
                     (byte *)
                     "====Read_Privdata_LogoImageWidth=%d,ImageHeight=%d,ImageSize=%d=====\n");
        FUN_000034a0();
        DAT_000d55f0 = (char *)0x0;
        if (0xffffca < iVar5 - 0x36U) {
          DAT_000d55f0 = (char *)0x0;
          return (char *)0x0;
        }
        if (0x800 < uVar4) {
          DAT_000d55f0 = (char *)0x0;
          return (char *)0x0;
        }
        if (0x800 < uVar1) {
          DAT_000d55f0 = (char *)0x0;
          return (char *)0x0;
        }
        uVar1 = *(uint *)(*(long *)(local_78 + 8) + 0xc);
        uVar3 = 0;
        if (uVar1 != 0) {
          uVar3 = ((iVar5 + uVar1) - 1) / uVar1;
        }
        uVar3 = uVar3 * uVar1;
        DAT_000d55f0 = (char *)FUN_000033ec((ulong)uVar3);
        if (DAT_000d55f0 != (char *)0x0) {
          (**(code **)(local_78 + 0x18))
                    (local_78,**(undefined4 **)(local_78 + 8),uVar2,(ulong)uVar3,DAT_000d55f0);
          *param_1 = uVar3;
          FUN_00003660(0x80000000,(byte *)"===Read_Privdata_Logo exit===\n");
          return DAT_000d55f0;
        }
      }
      FUN_00003660(0x80000000,(byte *)"====Read_Privdata_Logo AllocatePool failed=====\n");
    }
  }
  return (char *)0x0;
}


//==== FUNC FUN_00013314 @ 00013314

long FUN_00013314(int *param_1,byte *param_2)

{
  bool bVar1;
  uint uVar2;
  char *pcVar3;
  undefined1 uVar4;
  undefined1 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  undefined1 uVar8;
  uint uVar9;
  undefined2 uVar10;
  undefined4 uVar11;
  bool bVar12;
  long lVar13;
  char *pcVar14;
  ulong uVar15;
  ulong uVar16;
  long lVar17;
  long local_48;
  uint local_38;
  uint local_34;
  
  if (param_1 == (int *)0x0) {
    if ((DAT_000d55f8 == 0) &&
       (DAT_000d55f8 = FUN_00003430((undefined1 *)(IMAGE_DOS_HEADER_00000000.e_res2_10_ + 8)),
       DAT_000d55f8 == 0)) {
      FUN_00003660(0x80000000,
                   (byte *)
                   "Display_Utils_RenderSplashScreen: Unable to allocate memory for local BGRT table!\n"
                  );
      lVar13 = -0x7ffffffffffffff7;
    }
    else {
      local_38 = 0;
      local_34 = 0;
      FUN_00011018("EnableDisplayImageFv",&local_38);
      pcVar14 = FUN_000130d4(&local_34);
      if (pcVar14 == (char *)0x0) {
        uVar15 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenOrigin");
        uVar16 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenChip");
        local_48 = 0;
        lVar13 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000561b8,0,&local_48);
        lVar17 = *(long *)(*(long *)(local_48 + 0x18) + 8);
        local_34 = 0x1d4f8;
        bVar1 = *(uint *)(lVar17 + 4) <= *(uint *)(lVar17 + 8);
        bVar12 = (int)uVar16 == 0x56;
        pcVar14 = (char *)0xafe30;
        if (bVar12 || bVar1) {
          pcVar14 = (char *)0x57f4c;
        }
        pcVar3 = (char *)0x75444;
        if (bVar12 || bVar1) {
          pcVar3 = &DAT_0009293a;
        }
        if ((int)uVar15 != 0) {
          pcVar14 = pcVar3;
        }
        if (lVar13 != 0) {
          return lVar13;
        }
      }
      lVar13 = FUN_0001274c(pcVar14,local_34,param_2);
      if (lVar13 == 0) {
        uVar9 = *(uint *)(pcVar14 + 0x16);
        uVar2 = -uVar9;
        if (-1 < (int)uVar9) {
          uVar2 = uVar9;
        }
        FUN_00012b68(*(uint *)(pcVar14 + 0x12),uVar2,(uint *)(DAT_000d55f8 + 0x30),
                     (uint *)(DAT_000d55f8 + 0x34),param_2);
        lVar17 = DAT_000d55f8;
        *(char *)(DAT_000d55f8 + 0x28) = (char)pcVar14;
        *(undefined1 *)(lVar17 + 0x26) = 1;
        *(char *)(lVar17 + 0x2d) = (char)((ulong)pcVar14 >> 0x28);
        *(char *)(lVar17 + 0x2b) = (char)((ulong)pcVar14 >> 0x18);
        *(char *)(lVar17 + 0x2a) = (char)((ulong)pcVar14 >> 0x10);
        lVar13 = 0;
        *(char *)(lVar17 + 0x29) = (char)((ulong)pcVar14 >> 8);
        *(char *)(lVar17 + 0x2c) = (char)((ulong)pcVar14 >> 0x20);
        *(char *)(lVar17 + 0x2f) = (char)((ulong)pcVar14 >> 0x38);
        *(char *)(lVar17 + 0x2e) = (char)((ulong)pcVar14 >> 0x30);
      }
    }
  }
  else if (((*param_1 == 0x54524742) && ((short)param_1[9] == 1)) &&
          (*(char *)((long)param_1 + 0x27) == '\0')) {
    local_38 = 0;
    local_34 = 0;
    local_48 = 0;
    lVar17 = FUN_00011728((byte *)"logo2.bmp",&local_48,&local_38,&local_34,0);
    lVar13 = DAT_000d55f8;
    if (lVar17 == 0) {
      uVar9 = *(uint *)(local_48 + 0x16);
      uVar2 = -uVar9;
      if (-1 < (int)uVar9) {
        uVar2 = uVar9;
      }
      FUN_00012b68(*(uint *)(local_48 + 0x12),uVar2,(uint *)(param_1 + 0xc),(uint *)(param_1 + 0xd),
                   param_2);
      *(char *)(param_1 + 10) = (char)local_48;
      *(char *)((long)param_1 + 0x2b) = (char)((ulong)local_48 >> 0x18);
      *(char *)((long)param_1 + 0x2a) = (char)((ulong)local_48 >> 0x10);
      *(char *)(param_1 + 0xb) = (char)((ulong)local_48 >> 0x20);
      *(undefined1 *)((long)param_1 + 0x26) = 0;
      *(char *)((long)param_1 + 0x2d) = (char)((ulong)local_48 >> 0x28);
      *(char *)((long)param_1 + 0x29) = (char)((ulong)local_48 >> 8);
      *(char *)((long)param_1 + 0x2f) = (char)((ulong)local_48 >> 0x38);
      *(char *)((long)param_1 + 0x2e) = (char)((ulong)local_48 >> 0x30);
    }
    else if (DAT_000d55f8 == 0) {
      FUN_00003660(0x80000000,
                   (byte *)
                   "Display_Utils_RenderSplashScreen: No Logo was not loaded correctly.  BGRT cannot be updated!\n"
                  );
    }
    else {
      uVar4 = *(undefined1 *)(DAT_000d55f8 + 0x31);
      uVar5 = *(undefined1 *)(DAT_000d55f8 + 0x32);
      uVar6 = *(undefined1 *)(DAT_000d55f8 + 0x33);
      *(undefined1 *)(param_1 + 0xc) = *(undefined1 *)(DAT_000d55f8 + 0x30);
      *(undefined1 *)((long)param_1 + 0x33) = uVar6;
      *(undefined1 *)((long)param_1 + 0x32) = uVar5;
      *(undefined1 *)((long)param_1 + 0x31) = uVar4;
      uVar4 = *(undefined1 *)(lVar13 + 0x34);
      uVar5 = *(undefined1 *)(lVar13 + 0x36);
      uVar6 = *(undefined1 *)(lVar13 + 0x37);
      *(undefined1 *)((long)param_1 + 0x35) = *(undefined1 *)(lVar13 + 0x35);
      *(undefined1 *)(param_1 + 0xd) = uVar4;
      *(undefined1 *)((long)param_1 + 0x37) = uVar6;
      *(undefined1 *)((long)param_1 + 0x36) = uVar5;
      *(undefined1 *)((long)param_1 + 0x26) = *(undefined1 *)(lVar13 + 0x26);
      uVar5 = *(undefined1 *)(lVar13 + 0x2d);
      uVar4 = *(undefined1 *)(lVar13 + 0x2c);
      uVar6 = *(undefined1 *)(lVar13 + 0x2a);
      uVar10 = *(undefined2 *)(lVar13 + 0x2a);
      uVar11 = *(undefined4 *)(lVar13 + 0x28);
      uVar7 = *(undefined1 *)(lVar13 + 0x2e);
      uVar8 = *(undefined1 *)(lVar13 + 0x2f);
      *(char *)(param_1 + 10) = (char)*(undefined2 *)(lVar13 + 0x28);
      *(undefined1 *)((long)param_1 + 0x2d) = uVar5;
      *(char *)((long)param_1 + 0x2b) = (char)((ushort)uVar10 >> 8);
      *(undefined1 *)((long)param_1 + 0x2a) = uVar6;
      *(char *)((long)param_1 + 0x29) = (char)((uint)uVar11 >> 8);
      *(undefined1 *)(param_1 + 0xb) = uVar4;
      *(undefined1 *)((long)param_1 + 0x2f) = uVar8;
      *(undefined1 *)((long)param_1 + 0x2e) = uVar7;
    }
    lVar13 = 0;
  }
  else {
    FUN_00003660(0x80000000,
                 (byte *)"Display_Utils_RenderSplashScreen: BGRT table header corrupt or invalid!\n"
                );
    lVar13 = -0x7fffffffffffffff;
  }
  return lVar13;
}


//==== FUNC FUN_00013764 @ 00013764

void FUN_00013764(void)

{
  undefined8 uVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 auStack_2c8 [81];
  
  if (0x100000 < DAT_000d4dd8) {
    puVar3 = auStack_2c8;
    puVar2 = (undefined8 *)(ulong)(DAT_000d4dd4 + DAT_000d4dd8);
    FUN_00010d18(auStack_2c8,0,0x288);
    for (lVar4 = 0; lVar4 != 2; lVar4 = lVar4 + 1) {
      uVar1 = FUN_0001c01c((uint)lVar4,puVar3);
      if ((int)uVar1 == 0) {
        thunk_FUN_0000398c(puVar2,puVar3,0x144);
      }
      puVar3 = (undefined8 *)((long)puVar3 + 0x144);
      puVar2 = (undefined8 *)((long)puVar2 + 0x144);
    }
  }
  return;
}


//==== FUNC FUN_00013804 @ 00013804

int FUN_00013804(byte *param_1,uint param_2)

{
  int iVar1;
  ulong uVar2;
  
  iVar1 = 0;
  for (uVar2 = 0; uVar2 != param_2; uVar2 = uVar2 + 1) {
    iVar1 = iVar1 + (uint)*param_1;
    param_1 = param_1 + 1;
  }
  return -iVar1;
}


//==== FUNC FUN_00013830 @ 00013830

char * FUN_00013830(char *param_1)

{
  char *pcVar1;
  char *pcVar2;
  
  pcVar1 = FUN_000047f4(param_1,":");
  pcVar2 = FUN_000047f4(param_1,"#");
  if ((pcVar1 == (char *)0x0) || (pcVar2 == (char *)0x0)) {
    if ((pcVar1 == (char *)0x0) && (pcVar2 != (char *)0x0)) {
      pcVar1 = pcVar2;
    }
  }
  else {
    if (pcVar2 <= pcVar1) {
      pcVar1 = pcVar2;
    }
  }
  return pcVar1;
}


//==== FUNC FUN_00013890 @ 00013890

long FUN_00013890(byte *param_1)

{
  ulong uVar1;
  ulong uVar2;
  long lVar3;
  ulong uVar4;
  
  if ((param_1 != (byte *)0x0) && (DAT_000d4cc8 != 0)) {
    uVar1 = FUN_000044d8((char *)param_1);
    uVar4 = 0;
    while (*(int *)(DAT_000d4cc8 + uVar4 * 0xe0 + 0x40) != 0) {
      uVar2 = FUN_000044d8((char *)(DAT_000d4cc8 + uVar4 * 0xe0));
      if (((uVar1 & 0xffffffff) == uVar2) &&
         (lVar3 = FUN_000046b4((byte *)(DAT_000d4cc8 + uVar4 * 0xe0),param_1,uVar1 & 0xffffffff),
         lVar3 == 0)) {
        return DAT_000d4cc8 + uVar4 * 0xe0;
      }
      uVar4 = (ulong)((int)uVar4 + 1);
    }
  }
  return 0;
}


//==== FUNC FUN_00013940 @ 00013940

undefined8 FUN_00013940(undefined4 param_1,long param_2)

{
  char cVar1;
  undefined8 uVar2;
  long lVar3;
  char *pcVar4;
  long lVar5;
  uint uVar6;
  ulong uVar7;
  char *pcVar8;
  uint uVar9;
  long *plVar10;
  long local_88;
  char local_80 [40];
  char *local_58;
  long local_48;
  
  local_48 = DAT_00056000;
  if ((DAT_000d14e4 | 0x10) != 0x10) {
    lVar3 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056298,0,&local_88);
    if (lVar3 != 0) {
      uVar2 = 4;
      goto switchD_00013a24_caseD_3;
    }
    FUN_00013b8c((int *)&DAT_000d14d0);
    plVar10 = (long *)**(undefined8 **)
                        (*(long *)(&DAT_0004f1d0 + (ulong)DAT_000d14d0 * 8) +
                         (ulong)DAT_000d14d4 * 0x10 + 8);
    if (plVar10 != (long *)0x0) {
      uVar2 = 0;
      switch(param_1) {
      case 0:
        pcVar4 = (char *)plVar10[1];
        if (pcVar4 != (char *)0x0) {
          for (; *pcVar4 != '\0'; pcVar4 = pcVar4 + 0x38) {
            FUN_0001432c((long)local_80,(long)pcVar4,0x38);
            FUN_00013ba8(local_88,(long)local_80);
          }
        }
        FUN_00013c68('\x01');
        lVar5 = *plVar10;
        lVar3 = plVar10[2];
        if (lVar5 != 0) {
          uVar7 = 0;
          while( true ) {
            pcVar4 = (char *)(lVar5 + uVar7 * 0x24);
            if (*pcVar4 == '\0') break;
            FUN_00013cdc('\x01',local_88,pcVar4,*(uint *)(lVar5 + uVar7 * 0x24 + 0x20));
            lVar5 = *plVar10;
            uVar7 = (ulong)((int)uVar7 + 1);
          }
        }
        break;
      case 1:
        lVar3 = plVar10[3];
        break;
      case 2:
        lVar3 = plVar10[4];
        break;
      default:
        goto switchD_00013a24_caseD_3;
      case 4:
        lVar3 = plVar10[5];
        break;
      case 5:
        lVar3 = plVar10[6];
        break;
      case 6:
        lVar3 = plVar10[7];
      }
      if (lVar3 != 0) {
        uVar9 = 0;
        while (pcVar4 = (char *)(lVar3 + (ulong)uVar9 * 0x38), *pcVar4 != '\0') {
          FUN_0001432c((long)local_80,(long)pcVar4,0x38);
          if (local_58 == (char *)0x0) {
            if (param_2 != 0) {
              uVar6 = 0;
              while (local_58 = (char *)(param_2 + (ulong)uVar6 * 0x3c), *local_58 != '\0') {
                uVar7 = 0;
                pcVar4 = local_80;
                pcVar8 = local_58;
                while ((uVar7 < 0x1e && (cVar1 = *pcVar4, cVar1 == *pcVar8))) {
                  pcVar4 = pcVar4 + 1;
                  uVar7 = uVar7 + 1;
                  pcVar8 = pcVar8 + 1;
                  if (cVar1 == '\0') goto LAB_00013b2c;
                }
                uVar6 = uVar6 + 1;
              }
            }
            local_58 = (char *)0x0;
          }
LAB_00013b2c:
          FUN_00013ba8(local_88,(long)local_80);
          uVar9 = uVar9 + 1;
        }
      }
    }
  }
  uVar2 = 0;
switchD_00013a24_caseD_3:
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_00013b8c @ 00013b8c

void FUN_00013b8c(int *param_1)

{
  if (*param_1 == 0) {
    param_1[0] = 5;
    param_1[1] = 4;
    return;
  }
  return;
}


//==== FUNC FUN_00013ba8 @ 00013ba8

void FUN_00013ba8(long param_1,long param_2)

{
  long lVar1;
  undefined4 local_2c;
  undefined8 local_28;
  
  if ((param_1 != 0) && (param_2 != 0)) {
    lVar1 = (**(code **)(param_1 + 8))(param_1,param_2,&local_28);
    if (lVar1 == 0) {
      lVar1 = *(long *)(param_2 + 0x28);
      if (lVar1 == 0) {
        if (*(int *)(param_2 + 0x20) != 0) {
          local_2c = 0;
          (**(code **)(param_1 + 0x30))(param_1,local_28,*(int *)(param_2 + 0x20),2,&local_2c);
        }
      }
      else {
        (**(code **)(param_1 + 0x48))
                  (param_1,local_28,0,*(undefined4 *)(lVar1 + 0x20),*(undefined4 *)(lVar1 + 0x28),
                   *(undefined4 *)(lVar1 + 0x2c),*(undefined4 *)(lVar1 + 0x30),
                   *(undefined4 *)(lVar1 + 0x34));
      }
      (**(code **)(param_1 + 0x10))(param_1,local_28);
    }
    else {
      FUN_00003660(0x80000000,(byte *)"SetupClock: Clock \"%a\" not found!\n");
    }
  }
  return;
}


//==== FUNC FUN_00013c68 @ 00013c68

void FUN_00013c68(char param_1)

{
  long lVar1;
  undefined4 uVar2;
  
  lVar1 = FUN_00017c80("/clk/mmrt","UEFI_DISPLAY_DRIVER",0x40,0,0);
  if (lVar1 == 0) {
    FUN_00003660(0x80000000,(byte *)"mdss_bus_bandwidth_request : Error, hArb == NULL\n");
    return;
  }
  if (param_1 == '\x01') {
    uVar2 = 240000;
  }
  else {
    uVar2 = 0;
  }
  FUN_00017d2c(lVar1,uVar2);
  return;
}


//==== FUNC FUN_00013cdc @ 00013cdc

void FUN_00013cdc(char param_1,long param_2,undefined8 param_3,uint param_4)

{
  long lVar1;
  undefined8 local_28;
  
  lVar1 = (**(code **)(param_2 + 0x50))(param_2,param_3,&local_28);
  if (lVar1 == 0) {
    if (param_1 == '\0') {
      if ((param_4 & 1) == 0) {
        (**(code **)(param_2 + 0x60))(param_2,local_28);
      }
    }
    else if (param_1 == '\x01') {
      (**(code **)(param_2 + 0x58))(param_2,local_28);
    }
  }
  return;
}


//==== FUNC FUN_00013d60 @ 00013d60

undefined8 FUN_00013d60(int param_1)

{
  int iVar1;
  long lVar2;
  undefined8 uVar3;
  long lVar4;
  long *plVar5;
  long *plVar6;
  long lVar7;
  undefined8 local_58;
  long local_50;
  undefined4 local_44;
  
  lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056298,0,&local_50);
  if (lVar2 == 0) {
    FUN_00013b8c((int *)&DAT_000d14d0);
    plVar6 = (long *)**(undefined8 **)
                       (*(long *)(&DAT_0004f1d0 + (ulong)DAT_000d14d0 * 8) +
                        (ulong)DAT_000d14d4 * 0x10 + 8);
    if (plVar6 != (long *)0x0) {
      uVar3 = 0;
      switch(param_1) {
      case 0:
        plVar5 = plVar6 + 2;
        break;
      case 1:
        plVar5 = plVar6 + 3;
        break;
      case 2:
        plVar5 = plVar6 + 4;
        break;
      default:
        goto switchD_00013e04_caseD_3;
      case 4:
        plVar5 = plVar6 + 5;
        break;
      case 5:
        plVar5 = plVar6 + 6;
        break;
      case 6:
        plVar5 = plVar6 + 7;
      }
      lVar2 = *plVar5;
      if (lVar2 != 0) {
        iVar1 = FUN_00013fa8(lVar2);
        lVar2 = lVar2 + (long)iVar1 * 0x38;
        for (lVar7 = (long)iVar1; -1 < lVar7; lVar7 = lVar7 + -1) {
          if (((*(byte *)(lVar2 + 0x30) & 1) == 0) &&
             (lVar4 = (**(code **)(local_50 + 8))(local_50,lVar2,&local_58), lVar4 == 0)) {
            if (param_1 - 1U < 2) {
              local_44 = 0;
              (**(code **)(local_50 + 0x30))(local_50,local_58,19200000,3,&local_44);
            }
            (**(code **)(local_50 + 0x18))(local_50,local_58);
          }
          lVar2 = lVar2 + -0x38;
        }
      }
      if (param_1 == 0) {
        if (*plVar6 != 0) {
          lVar2 = 0;
          for (lVar7 = 0; *(char *)(*plVar6 + lVar7) != '\0'; lVar7 = lVar7 + 0x24) {
            lVar2 = lVar2 + 1;
          }
          lVar7 = lVar7 + -4;
          while (0 < lVar2) {
            FUN_00013cdc('\0',local_50,(uint *)(*plVar6 + lVar7) + -8,*(uint *)(*plVar6 + lVar7));
            lVar7 = lVar7 + -0x24;
            lVar2 = lVar2 + -1;
          }
          lVar2 = plVar6[1];
          if (lVar2 != 0) {
            iVar1 = FUN_00013fa8(lVar2);
            lVar2 = lVar2 + (long)iVar1 * 0x38;
            for (lVar7 = (long)iVar1; -1 < lVar7; lVar7 = lVar7 + -1) {
              if ((((*(byte *)(lVar2 + 0x30) & 1) == 0) &&
                  (lVar4 = (**(code **)(local_50 + 8))(local_50,lVar2,&local_58), lVar4 == 0)) &&
                 (lVar4 = (**(code **)(local_50 + 0x18))(local_50,local_58), lVar4 != 0)) {
                FUN_00003660(0x80000000,(byte *)"MDPLib: Clock \"%a\" cannot be disabled!\n");
              }
              lVar2 = lVar2 + -0x38;
            }
          }
        }
        FUN_00013c68('\0');
      }
    }
    uVar3 = 0;
  }
  else {
    FUN_00003660(0x80000000,(byte *)"MDPLib: Clock protocol failed!\n");
    uVar3 = 4;
  }
switchD_00013e04_caseD_3:
  return uVar3;
}


//==== FUNC FUN_00013fa8 @ 00013fa8

void FUN_00013fa8(long param_1)

{
  uint uVar1;
  
  if (param_1 != 0) {
    uVar1 = 0xffffffff;
    do {
      uVar1 = uVar1 + 1;
    } while (*(char *)(param_1 + (ulong)uVar1 * 0x38) != '\0');
  }
  return;
}


//==== FUNC FUN_00013fcc @ 00013fcc

undefined8 FUN_00013fcc(void)

{
  return *(undefined8 *)
          (*(long *)(*(long *)(&DAT_0004f1d0 + (ulong)DAT_000d14d0 * 8) + (ulong)DAT_000d14d4 * 0x10
                    + 8) + 8);
}


//==== FUNC FUN_00013ff4 @ 00013ff4

uint FUN_00013ff4(char *param_1)

{
  uint uVar1;
  
  uVar1 = 0;
  for (; (uVar1 < 0x1b && (*param_1 != '\0')); param_1 = param_1 + 1) {
    uVar1 = uVar1 + 1;
  }
  return uVar1;
}


//==== FUNC FUN_0001401c @ 0001401c

undefined8 FUN_0001401c(byte *param_1,byte *param_2,int param_3,int param_4)

{
  long lVar1;
  byte *pbVar2;
  
  if (param_4 < param_3) {
    return 0;
  }
  lVar1 = 0;
  for (pbVar2 = param_2; (lVar1 < param_3 && (((*pbVar2 ^ *param_1) & 0xdf) == 0));
      pbVar2 = pbVar2 + 1) {
    param_1 = param_1 + 1;
    lVar1 = lVar1 + 1;
  }
  if ((int)lVar1 != param_3) {
    return 0;
  }
  if (param_4 != param_3) {
    if (0x20 < param_2[param_3]) {
      return 0;
    }
    if ((1L << ((ulong)param_2[param_3] & 0x3f) & 0x100002601U) == 0) {
      return 0;
    }
  }
  return 1;
}


//==== FUNC FUN_000140a8 @ 000140a8

long FUN_000140a8(undefined8 *param_1,byte *param_2,int param_3)

{
  byte bVar1;
  long lVar2;
  
  while (0 < param_3) {
    if ((0x20 < *param_2) || ((1L << ((ulong)*param_2 & 0x3f) & 0x100002601U) == 0))
    goto LAB_000140e8;
    param_2 = param_2 + 1;
    param_3 = param_3 + -1;
  }
  if (param_3 == 0) {
    lVar2 = 0;
  }
  else {
LAB_000140e8:
    *param_1 = param_2;
    for (lVar2 = 0;
        (0 < param_3 &&
        ((bVar1 = param_2[lVar2], bVar1 - 0x30 < 10 || (bVar1 - 0x21 & 0xff) < 0xf ||
         ((byte)(bVar1 + 0xbf) < 0x3a)))); lVar2 = lVar2 + 1) {
      param_3 = param_3 + -1;
    }
  }
  return lVar2;
}


//==== FUNC FUN_00014138 @ 00014138

bool FUN_00014138(byte *param_1,byte *param_2,int param_3,int param_4)

{
  long lVar1;
  
  if (param_4 < param_3) {
    return false;
  }
  lVar1 = 0;
  for (; (lVar1 < param_3 && (((*param_2 ^ *param_1) & 0xdf) == 0)); param_2 = param_2 + 1) {
    param_1 = param_1 + 1;
    lVar1 = lVar1 + 1;
  }
  return (int)lVar1 == param_3;
}


//==== FUNC FUN_00014190 @ 00014190

void FUN_00014190(char *param_1,char *param_2,uint param_3)

{
  uint uVar1;
  ulong uVar2;
  uint uVar3;
  char *pcVar4;
  
  pcVar4 = param_1;
  for (uVar1 = 0; uVar1 < 0x1b; uVar1 = uVar1 + 1) {
    if (*pcVar4 == '\0') goto LAB_000141b8;
    pcVar4 = pcVar4 + 1;
  }
  uVar1 = 0;
LAB_000141b8:
  uVar3 = 0;
  uVar2 = (ulong)uVar1;
  for (; (uVar2 < 0x1b && uVar3 < param_3 && (*param_2 != '\0')); param_2 = param_2 + 1) {
    uVar3 = uVar3 + 1;
    param_1[uVar2] = *param_2;
    uVar2 = uVar2 + 1;
  }
  param_1[uVar2 & 0xffffffff] = '\0';
  return;
}


//==== FUNC FUN_000141f0 @ 000141f0

void FUN_000141f0(undefined1 *param_1,undefined1 param_2,long param_3)

{
  for (; param_3 != 0; param_3 = param_3 + -1) {
    *param_1 = param_2;
    param_1 = param_1 + 1;
  }
  return;
}


//==== FUNC FUN_00014208 @ 00014208

ulong * FUN_00014208(ulong *param_1,byte param_2,ulong param_3)

{
  ulong uVar1;
  
  for (; (param_3 != 0 && (((ulong)param_1 & 7) != 0)); param_1 = (ulong *)((long)param_1 + 1)) {
    if ((byte)*param_1 == param_2) goto LAB_00014238;
    param_3 = param_3 - 1;
  }
  if (param_3 != 0) {
LAB_00014238:
    if ((byte)*param_1 != param_2) {
      while ((7 < param_3 &&
             (uVar1 = *param_1 ^ (ulong)param_2 * 0x101010101010101,
             (uVar1 + 0xfefefefefefefeff & (uVar1 ^ 0xffffffffffffffff) & 0x8080808080808080) == 0))
            ) {
        param_1 = param_1 + 1;
        param_3 = param_3 - 8;
      }
      for (; (param_3 != 0 && ((byte)*param_1 != param_2)); param_1 = (ulong *)((long)param_1 + 1))
      {
        param_3 = param_3 - 1;
      }
    }
  }
  if (param_3 == 0) {
    param_1 = (ulong *)0x0;
  }
  return param_1;
}


//==== FUNC FUN_000142a8 @ 000142a8

long FUN_000142a8(ulong *param_1)

{
  byte *pbVar1;
  ulong *puVar2;
  ulong uVar3;
  
  for (puVar2 = param_1; ((ulong)puVar2 & 7) != 0; puVar2 = (ulong *)((long)puVar2 + 1)) {
    if ((char)*puVar2 == '\0') goto LAB_000142fc;
  }
  puVar2 = puVar2 + -1;
  do {
    puVar2 = puVar2 + 1;
    uVar3 = *puVar2;
  } while ((uVar3 + 0xfefefefefefefeff & (uVar3 ^ 0xffffffffffffffff) & 0x8080808080808080) == 0);
  while ((uVar3 & 0xff) != 0) {
    pbVar1 = (byte *)((long)puVar2 + 1);
    puVar2 = (ulong *)((long)puVar2 + 1);
    uVar3 = (ulong)*pbVar1;
  }
LAB_000142fc:
  return (long)puVar2 - (long)param_1;
}


//==== FUNC thunk_FUN_00014310 @ 00014304

int thunk_FUN_00014310(byte *param_1,byte *param_2)

{
  byte bVar1;
  
  while( true ) {
    bVar1 = *param_1;
    if (bVar1 == 0 || (uint)bVar1 != (uint)*param_2) break;
    param_1 = param_1 + 1;
    param_2 = param_2 + 1;
  }
  return (uint)bVar1 - (uint)*param_2;
}


//==== FUNC FUN_00014310 @ 00014310

int FUN_00014310(byte *param_1,byte *param_2)

{
  byte bVar1;
  
  while( true ) {
    bVar1 = *param_1;
    if (bVar1 == 0 || (uint)bVar1 != (uint)*param_2) break;
    param_1 = param_1 + 1;
    param_2 = param_2 + 1;
  }
  return (uint)bVar1 - (uint)*param_2;
}


//==== FUNC FUN_0001432c @ 0001432c

/* WARNING: Type propagation algorithm not settling */

void FUN_0001432c(long param_1,long param_2,ulong param_3)

{
  undefined1 *puVar1;
  undefined8 *puVar2;
  undefined1 *puVar3;
  undefined4 *puVar4;
  undefined8 uVar5;
  undefined1 uVar6;
  undefined1 uVar7;
  undefined1 uVar8;
  undefined1 uVar9;
  undefined1 uVar10;
  undefined1 uVar11;
  undefined1 uVar12;
  undefined1 uVar13;
  undefined8 uVar14;
  undefined8 uVar15;
  undefined8 uVar16;
  bool bVar17;
  undefined4 *puVar18;
  ulong uVar19;
  long lVar20;
  undefined4 *puVar21;
  undefined4 *puVar22;
  uint uVar23;
  long lVar24;
  ulong uVar25;
  long lVar26;
  ulong uVar27;
  ulong uVar28;
  long lVar29;
  undefined4 uVar30;
  ulong uVar31;
  long lVar32;
  
  lVar24 = 0;
  uVar27 = 2 - param_3;
  lVar26 = param_3 + 0xd;
  uVar28 = -param_3;
  lVar29 = param_3 + 0xe;
  uVar31 = -param_3;
  lVar32 = param_3 + 0xf;
  uVar19 = ~param_3;
  lVar20 = param_3 + 0x10;
  uVar25 = param_3;
  while( true ) {
    uVar28 = uVar28 + 1;
    puVar2 = (undefined8 *)(param_2 + lVar24);
    if ((uVar25 == 0) || (((ulong)puVar2 & 3) == 0)) break;
    uVar25 = uVar25 - 1;
    uVar27 = uVar27 + 1;
    lVar26 = lVar26 + -1;
    *(undefined1 *)(param_1 + lVar24) = *(undefined1 *)puVar2;
    lVar29 = lVar29 + -1;
    lVar24 = lVar24 + 1;
    uVar31 = uVar31 + 1;
    lVar32 = lVar32 + -1;
    uVar19 = uVar19 + 1;
    lVar20 = lVar20 + -1;
  }
  puVar3 = (undefined1 *)(param_1 + lVar24);
  uVar25 = param_3 - lVar24;
  if (((ulong)puVar3 & 3) == 0) {
    uVar27 = uVar19;
    if (uVar19 < 0xfffffffffffffff1) {
      uVar27 = 0xfffffffffffffff0;
    }
    lVar26 = 0;
    puVar21 = (undefined4 *)(param_1 + (uVar27 + lVar20 & 0xfffffffffffffff0) + lVar24);
    while (bVar17 = 0xf < uVar25, uVar25 = uVar25 - 0x10, bVar17) {
      puVar2 = (undefined8 *)(param_2 + lVar26 + lVar24);
      puVar18 = (undefined4 *)(param_1 + lVar26 + lVar24);
      uVar5 = puVar2[1];
      lVar26 = lVar26 + 0x10;
      uVar14 = *puVar2;
      puVar18[2] = (int)uVar5;
      puVar18[3] = (int)((ulong)uVar5 >> 0x20);
      *puVar18 = (int)uVar14;
      puVar18[1] = (int)((ulong)uVar14 >> 0x20);
    }
    uVar27 = uVar19;
    if (uVar19 < 0xfffffffffffffff1) {
      uVar27 = 0xfffffffffffffff0;
    }
    uVar23 = (uint)(param_3 - lVar24);
    if ((uVar23 >> 3 & 1) == 0) {
      puVar18 = (undefined4 *)(param_2 + (uVar27 + lVar20 & 0xfffffffffffffff0) + lVar24);
    }
    else {
      if (uVar19 < 0xfffffffffffffff1) {
        uVar19 = 0xfffffffffffffff0;
      }
      uVar27 = uVar19 + lVar20 & 0xfffffffffffffff0;
      puVar22 = (undefined4 *)(param_2 + uVar27 + lVar24);
      puVar4 = (undefined4 *)(param_1 + uVar27 + lVar24);
      uVar30 = puVar22[1];
      puVar21 = puVar4 + 2;
      puVar18 = puVar22 + 2;
      *puVar4 = *puVar22;
      puVar4[1] = uVar30;
    }
    if ((uVar23 >> 2 & 1) != 0) {
      *puVar21 = *puVar18;
      puVar18 = puVar18 + 1;
      puVar21 = puVar21 + 1;
    }
    puVar22 = puVar21;
    if ((uVar23 >> 1 & 1) != 0) {
      uVar12 = *(undefined1 *)puVar18;
      puVar22 = (undefined4 *)((long)puVar21 + 2);
      uVar13 = *(undefined1 *)((long)puVar18 + 1);
      puVar18 = (undefined4 *)((long)puVar18 + 2);
      *(undefined1 *)puVar21 = uVar12;
      *(undefined1 *)((long)puVar21 + 1) = uVar13;
    }
    if ((param_3 - lVar24 & 1) == 0) {
      return;
    }
    *(undefined1 *)puVar22 = *(undefined1 *)puVar18;
    return;
  }
  if (0x1f < uVar25) {
    uVar23 = (uint)puVar3 & 3;
    if (uVar23 == 1) {
      uVar12 = *(undefined1 *)((long)puVar2 + 2);
      uVar31 = uVar27;
      if (uVar27 < 0xfffffffffffffff0) {
        uVar31 = 0xffffffffffffffef;
      }
      uVar30 = *(undefined4 *)puVar2;
      puVar3[1] = *(undefined1 *)((long)puVar2 + 1);
      puVar3[2] = uVar12;
      *puVar3 = (char)uVar30;
      lVar29 = 0;
      puVar3 = (undefined1 *)(param_1 + (uVar31 + lVar26 & 0xfffffffffffffff0) + lVar24 + 3);
      for (uVar25 = uVar25 - 3; 0x10 < uVar25; uVar25 = uVar25 - 0x10) {
        lVar32 = param_2 + lVar29 + lVar24;
        lVar20 = param_1 + lVar29 + lVar24;
        uVar14 = *(undefined8 *)(lVar32 + 4);
        uVar15 = *(undefined8 *)(lVar32 + 8);
        lVar29 = lVar29 + 0x10;
        uVar5 = CONCAT44(*(undefined4 *)(lVar32 + 4),uVar30);
        uVar30 = *(undefined4 *)(lVar32 + 0x10);
        uVar16 = *(undefined8 *)(lVar32 + 0xc);
        *(int *)(lVar20 + 3) = (int)((ulong)uVar5 >> 0x18);
        *(int *)(lVar20 + 7) = (int)((ulong)uVar14 >> 0x18);
        *(int *)(lVar20 + 0xb) = (int)((ulong)uVar15 >> 0x18);
        *(int *)(lVar20 + 0xf) = (int)((ulong)uVar16 >> 0x18);
      }
      if (uVar27 < 0xfffffffffffffff0) {
        uVar27 = 0xffffffffffffffef;
      }
      uVar27 = uVar27 + lVar26 & 0xfffffffffffffff0;
      uVar25 = ((-3 - uVar27) + param_3) - lVar24;
      puVar2 = (undefined8 *)(param_2 + uVar27 + lVar24 + 3);
      uVar23 = (uint)uVar25;
      goto joined_r0x00014694;
    }
    if (uVar23 == 2) {
      uVar30 = *(undefined4 *)puVar2;
      uVar12 = *(undefined1 *)((long)puVar2 + 1);
      uVar27 = uVar28;
      if (uVar28 < 0xffffffffffffffef) {
        uVar27 = 0xffffffffffffffee;
      }
      *puVar3 = (char)uVar30;
      puVar3[1] = uVar12;
      lVar26 = 0;
      puVar3 = (undefined1 *)(param_1 + (uVar27 + lVar29 & 0xfffffffffffffff0) + lVar24 + 2);
      for (uVar25 = uVar25 - 2; 0x11 < uVar25; uVar25 = uVar25 - 0x10) {
        lVar32 = param_2 + lVar26 + lVar24;
        lVar20 = param_1 + lVar26 + lVar24;
        uVar14 = *(undefined8 *)(lVar32 + 4);
        uVar15 = *(undefined8 *)(lVar32 + 8);
        lVar26 = lVar26 + 0x10;
        uVar5 = CONCAT44(*(undefined4 *)(lVar32 + 4),uVar30);
        uVar30 = *(undefined4 *)(lVar32 + 0x10);
        uVar16 = *(undefined8 *)(lVar32 + 0xc);
        *(int *)(lVar20 + 2) = (int)((ulong)uVar5 >> 0x10);
        *(int *)(lVar20 + 6) = (int)((ulong)uVar14 >> 0x10);
        *(int *)(lVar20 + 10) = (int)((ulong)uVar15 >> 0x10);
        *(int *)(lVar20 + 0xe) = (int)((ulong)uVar16 >> 0x10);
      }
      if (uVar28 < 0xffffffffffffffef) {
        uVar28 = 0xffffffffffffffee;
      }
      uVar27 = uVar28 + lVar29 & 0xfffffffffffffff0;
      uVar25 = ((-2 - uVar27) + param_3) - lVar24;
      puVar2 = (undefined8 *)(param_2 + uVar27 + lVar24 + 2);
      uVar23 = (uint)uVar25;
      goto joined_r0x00014694;
    }
    if (uVar23 == 3) {
      uVar30 = *(undefined4 *)(param_2 + lVar24);
      uVar27 = uVar31;
      if (uVar31 < 0xffffffffffffffee) {
        uVar27 = 0xffffffffffffffed;
      }
      *(char *)(param_1 + lVar24) = (char)uVar30;
      lVar26 = 0;
      puVar3 = (undefined1 *)(param_1 + (uVar27 + lVar32 & 0xfffffffffffffff0) + lVar24 + 1);
      for (uVar25 = uVar25 - 1; 0x12 < uVar25; uVar25 = uVar25 - 0x10) {
        lVar29 = param_2 + lVar26 + lVar24;
        lVar20 = param_1 + lVar26 + lVar24;
        uVar14 = *(undefined8 *)(lVar29 + 4);
        uVar15 = *(undefined8 *)(lVar29 + 8);
        lVar26 = lVar26 + 0x10;
        uVar5 = CONCAT44(*(undefined4 *)(lVar29 + 4),uVar30);
        uVar30 = *(undefined4 *)(lVar29 + 0x10);
        uVar16 = *(undefined8 *)(lVar29 + 0xc);
        *(int *)(lVar20 + 1) = (int)((ulong)uVar5 >> 8);
        *(int *)(lVar20 + 5) = (int)((ulong)uVar14 >> 8);
        *(int *)(lVar20 + 9) = (int)((ulong)uVar15 >> 8);
        *(int *)(lVar20 + 0xd) = (int)((ulong)uVar16 >> 8);
      }
      if (uVar31 < 0xffffffffffffffee) {
        uVar31 = 0xffffffffffffffed;
      }
      uVar25 = ((~(uVar31 + lVar32) | 0xf) + param_3) - lVar24;
      puVar2 = (undefined8 *)(param_2 + (uVar31 + lVar32 & 0xfffffffffffffff0) + lVar24 + 1);
      uVar23 = (uint)uVar25;
      goto joined_r0x00014694;
    }
  }
  uVar23 = (uint)uVar25;
joined_r0x00014694:
  uVar30 = (undefined4)uVar25;
  if ((uVar23 >> 4 & 1) == 0) {
    puVar1 = puVar3;
  }
  else {
    uVar5 = *puVar2;
    uVar14 = *(undefined8 *)((long)puVar2 + 8);
    puVar1 = (undefined1 *)((long)puVar3 + 0x10);
    puVar2 = (undefined8 *)((long)puVar2 + 0x10);
    *puVar3 = (char)uVar5;
    *(char *)((long)puVar3 + 8) = (char)uVar14;
    *(char *)((long)puVar3 + 0xb) = (char)((ulong)uVar14 >> 0x18);
    *(char *)((long)puVar3 + 10) = (char)((ulong)uVar14 >> 0x10);
    *(char *)((long)puVar3 + 0xc) = (char)((ulong)uVar14 >> 0x20);
    *(char *)((long)puVar3 + 5) = (char)((ulong)uVar5 >> 0x28);
    *(char *)((long)puVar3 + 3) = (char)((ulong)uVar5 >> 0x18);
    *(char *)((long)puVar3 + 2) = (char)((ulong)uVar5 >> 0x10);
    *(char *)((long)puVar3 + 1) = (char)((ulong)uVar5 >> 8);
    *(char *)((long)puVar3 + 0xd) = (char)((ulong)uVar14 >> 0x28);
    *(char *)((long)puVar3 + 9) = (char)((ulong)uVar14 >> 8);
    *(char *)((long)puVar3 + 4) = (char)((ulong)uVar5 >> 0x20);
    *(char *)((long)puVar3 + 7) = (char)((ulong)uVar5 >> 0x38);
    *(char *)((long)puVar3 + 6) = (char)((ulong)uVar5 >> 0x30);
    *(char *)((long)puVar3 + 0xf) = (char)((ulong)uVar14 >> 0x38);
    *(char *)((long)puVar3 + 0xe) = (char)((ulong)uVar14 >> 0x30);
  }
  if (((uint)uVar30 >> 3 & 1) != 0) {
    uVar12 = *(undefined1 *)puVar2;
    uVar13 = *(undefined1 *)((long)puVar2 + 1);
    uVar10 = *(undefined1 *)((long)puVar2 + 2);
    uVar11 = *(undefined1 *)((long)puVar2 + 3);
    uVar6 = *(undefined1 *)((long)puVar2 + 4);
    uVar7 = *(undefined1 *)((long)puVar2 + 5);
    uVar8 = *(undefined1 *)((long)puVar2 + 6);
    uVar9 = *(undefined1 *)((long)puVar2 + 7);
    puVar2 = (undefined8 *)((long)puVar2 + 8);
    *puVar1 = uVar12;
    *(undefined1 *)((long)puVar1 + 1) = uVar13;
    *(undefined1 *)((long)puVar1 + 2) = uVar10;
    *(undefined1 *)((long)puVar1 + 3) = uVar11;
    *(undefined1 *)((long)puVar1 + 4) = uVar6;
    *(undefined1 *)((long)puVar1 + 5) = uVar7;
    *(undefined1 *)((long)puVar1 + 6) = uVar8;
    *(undefined1 *)((long)puVar1 + 7) = uVar9;
    puVar1 = (undefined1 *)((long)puVar1 + 8);
  }
  if (((uint)uVar30 >> 2 & 1) != 0) {
    uVar12 = *(undefined1 *)puVar2;
    uVar13 = *(undefined1 *)((long)puVar2 + 1);
    uVar10 = *(undefined1 *)((long)puVar2 + 2);
    uVar11 = *(undefined1 *)((long)puVar2 + 3);
    puVar2 = (undefined8 *)((long)puVar2 + 4);
    *puVar1 = uVar12;
    *(undefined1 *)((long)puVar1 + 1) = uVar13;
    *(undefined1 *)((long)puVar1 + 2) = uVar10;
    *(undefined1 *)((long)puVar1 + 3) = uVar11;
    puVar1 = (undefined1 *)((long)puVar1 + 4);
  }
  if (((uint)uVar30 >> 1 & 1) != 0) {
    uVar12 = *(undefined1 *)puVar2;
    uVar13 = *(undefined1 *)((long)puVar2 + 1);
    puVar2 = (undefined8 *)((long)puVar2 + 2);
    *puVar1 = uVar12;
    puVar1[1] = uVar13;
    puVar1 = puVar1 + 2;
  }
  if ((uVar25 & 1) != 0) {
    *puVar1 = *(undefined1 *)puVar2;
  }
  return;
}


//==== FUNC FUN_00014920 @ 00014920

bool FUN_00014920(char *param_1)

{
  if (param_1 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (*param_1 == '\x7f') {
    return param_1[1] == -1;
  }
  return false;
}


//==== FUNC FUN_00014970 @ 00014970

undefined2 FUN_00014970(long param_1)

{
  undefined2 uVar1;
  
  if (param_1 != 0) {
    uVar1 = FUN_00017a20((undefined2 *)(param_1 + 2));
    return uVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000149ac @ 000149ac

long FUN_000149ac(long param_1)

{
  ushort uVar1;
  
  if (param_1 != 0) {
    uVar1 = FUN_00014970(param_1);
    return param_1 + (ulong)uVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000149f4 @ 000149f4

undefined1 FUN_000149f4(undefined1 *param_1)

{
  if (param_1 != (undefined1 *)0x0) {
    return *param_1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00014a28 @ 00014a28

undefined1 FUN_00014a28(long param_1)

{
  if (param_1 != 0) {
    return *(undefined1 *)(param_1 + 1);
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00014a5c @ 00014a5c

bool FUN_00014a5c(char *param_1)

{
  if (param_1 != (char *)0x0) {
    return *param_1 == '\x7f';
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00014a98 @ 00014a98

/* WARNING: Removing unreachable block (ram,0x00014ac0) */

undefined4 FUN_00014a98(void)

{
  FUN_00016838((undefined4 *)(ulong)DAT_000293f8,0);
  do {
  } while( true );
}


//==== FUNC FUN_00014acc @ 00014acc

void FUN_00014acc(undefined1 *param_1,ulong param_2,byte *param_3,long *param_4)

{
  long local_30;
  long lStack_28;
  long local_20;
  long lStack_18;
  
  if (((ulong)param_1 & 1) == 0) {
    local_20 = param_4[2];
    lStack_18 = param_4[3];
    local_30 = *param_4;
    lStack_28 = param_4[1];
    FUN_00014c74(param_1,param_2 >> 1,0x40,param_3,&local_30,(ulong *)0x0);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00014b30 @ 00014b30

void FUN_00014b30(undefined1 *param_1,ulong param_2,byte *param_3,long *param_4)

{
  long local_30;
  long lStack_28;
  long local_20;
  long lStack_18;
  
  local_20 = param_4[2];
  lStack_18 = param_4[3];
  local_30 = *param_4;
  lStack_28 = param_4[1];
  FUN_00014c74(param_1,param_2,0,param_3,&local_30,(ulong *)0x0);
  return;
}


//==== FUNC FUN_00014b70 @ 00014b70

void FUN_00014b70(undefined1 *param_1,ulong param_2,byte *param_3)

{
  long alStack_460 [128];
  
  FUN_00014b30(param_1,param_2,param_3,alStack_460 + 0x80);
  return;
}


//==== FUNC FUN_00014be8 @ 00014be8

void FUN_00014be8(undefined1 *param_1,undefined1 *param_2,long param_3,undefined4 param_4,
                 long param_5)

{
  long lVar1;
  
  lVar1 = 0;
  for (; param_1 < param_2 && lVar1 < param_3; param_1 = param_1 + param_5) {
    *param_1 = (char)param_4;
    if (param_5 != 1) {
      param_1[1] = (char)((uint)param_4 >> 8);
    }
    lVar1 = lVar1 + 1;
  }
  return;
}


//==== FUNC FUN_00014c1c @ 00014c1c

char * FUN_00014c1c(char *param_1,ulong param_2,uint param_3)

{
  uint local_24;
  
  *param_1 = '\0';
  do {
    param_2 = FUN_0001774c(param_2,param_3,(int *)&local_24);
    param_1 = param_1 + 1;
    *param_1 = "0123456789ABCDEFSuccess"[local_24];
  } while (param_2 != 0);
  return param_1;
}


//==== FUNC FUN_00014c74 @ 00014c74

ulong FUN_00014c74(undefined1 *param_1,ulong param_2,ulong param_3,byte *param_4,long *param_5,
                  ulong *param_6)

{
  byte *pbVar1;
  char cVar2;
  ulong uVar3;
  char *pcVar4;
  undefined1 *puVar5;
  int iVar6;
  bool bVar7;
  char *pcVar8;
  ulong uVar9;
  uint uVar10;
  uint uVar11;
  ulong uVar12;
  int *piVar13;
  ulong uVar14;
  undefined2 *puVar15;
  ulong uVar16;
  ulong *puVar17;
  long lVar18;
  ulong uVar19;
  byte *pbVar20;
  ulong uVar21;
  undefined1 *local_108;
  ulong *local_f0;
  uint local_e0;
  ulong local_d8;
  ulong local_d0;
  ulong local_c8;
  int local_bc;
  undefined1 *local_b0;
  ulong local_a0;
  ulong local_98;
  ulong auStack_90 [5];
  long local_68;
  
  local_68 = DAT_00056000;
  uVar11 = (uint)param_3;
  if (param_2 == 0) {
    if ((param_4 == (byte *)0x0) && ((uVar11 >> 0xd & 1) != 0)) goto LAB_00014ce0;
  }
  else {
    if ((param_1 == (undefined1 *)0x0) && ((uVar11 >> 0xd & 1) == 0)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_4 == (byte *)0x0) {
LAB_00014ce0:
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  if ((uVar11 >> 6 & 1) == 0) {
    uVar21 = 1;
    if ((DAT_000293fc != 0) && (DAT_000293fc < param_2)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  else {
    uVar21 = 2;
    if ((DAT_00029400 != 0) && (DAT_00029400 < param_2)) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  if ((uVar11 >> 8 & 1) != 0) {
    uVar19 = (ulong)DAT_00029400;
    if (DAT_00029400 == 0) {
      local_d0 = 0xffff;
      lVar18 = 2;
      goto LAB_00014e78;
    }
    uVar10 = DAT_00029400 + 1;
    uVar3 = FUN_00004a24((short *)param_4,(ulong)uVar10);
    if (uVar19 < uVar3) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar3 = FUN_00004a24((short *)param_4,(ulong)uVar10);
    if (uVar3 <= uVar19) {
      lVar18 = 2;
      local_d0 = 0xffff;
      goto LAB_00014e78;
    }
LAB_00014e84:
    uVar3 = 0;
    goto LAB_00015e28;
  }
  uVar19 = (ulong)DAT_000293fc;
  if (DAT_000293fc == 0) {
    lVar18 = 1;
    local_d0 = 0xff;
  }
  else {
    uVar10 = DAT_000293fc + 1;
    uVar3 = FUN_00004dc4((char *)param_4,(ulong)uVar10);
    if (uVar19 < uVar3) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar3 = FUN_00004dc4((char *)param_4,(ulong)uVar10);
    if (uVar19 < uVar3) goto LAB_00014e84;
    lVar18 = 1;
    local_d0 = 0xff;
  }
LAB_00014e78:
  if ((uVar11 >> 0xd & 1) == 0) {
    if (param_2 == 0) goto LAB_00014e84;
LAB_00014e90:
    local_b0 = (undefined1 *)0x0;
    if (param_1 != (undefined1 *)0x0) {
      local_b0 = param_1 + uVar21 * (param_2 - 1);
    }
    local_108 = param_1;
  }
  else {
    if (param_2 != 0) goto LAB_00014e90;
    local_108 = (undefined1 *)0x0;
    local_b0 = (undefined1 *)0x0;
  }
  if (lVar18 == 1) {
    uVar11 = 0;
  }
  else {
    uVar11 = (uint)param_4[1] << 8;
  }
  uVar19 = 0;
  uVar11 = uVar11 | *param_4;
  puVar5 = local_108;
  local_f0 = param_6;
LAB_00015dd8:
  local_98 = local_d0 & (long)(int)uVar11;
  if ((local_98 != 0) && ((puVar5 < local_b0 || (puVar5 == (undefined1 *)0x0)))) {
    param_3 = param_3 & 0x2140;
    iVar6 = (int)local_98;
    if (iVar6 == 10) {
      pbVar20 = param_4 + lVar18;
      if (lVar18 == 1) {
        uVar11 = 0;
      }
      else {
        uVar11 = (uint)pbVar20[1] << 8;
      }
      local_98 = local_d0 & (uVar11 | *pbVar20);
      if (local_98 == 0xd) {
        local_d8 = 0;
        uVar3 = 0;
        local_bc = 0;
        bVar7 = false;
        local_c8 = 0;
        local_e0 = 0;
        pcVar4 = &DAT_0002b009;
        uVar9 = 1;
      }
      else {
        local_d8 = 0;
        uVar3 = 0;
        local_bc = 0;
        bVar7 = false;
        local_c8 = 0;
        local_e0 = 0;
        pcVar4 = &DAT_0002b009;
        uVar9 = 1;
        pbVar20 = param_4;
      }
    }
    else if (iVar6 == 0xd) {
      pbVar20 = param_4 + lVar18;
      if (lVar18 == 1) {
        uVar11 = 0;
      }
      else {
        uVar11 = (uint)pbVar20[1] << 8;
      }
      local_98 = local_d0 & (uVar11 | *pbVar20);
      if (local_98 == 10) {
        local_d8 = 0;
        uVar3 = 0;
        local_bc = 0;
        bVar7 = false;
        local_c8 = 0;
        local_e0 = 0;
        pcVar4 = &DAT_0002b009;
        uVar9 = 1;
      }
      else {
        local_d8 = 0;
        uVar3 = 0;
        local_bc = 0;
        bVar7 = false;
        local_c8 = 0;
        local_e0 = 0;
        pcVar4 = "\r";
        uVar9 = 1;
        pbVar20 = param_4;
      }
    }
    else {
      if (iVar6 == 0x25) {
        local_d8 = 0;
        uVar3 = 0;
        uVar9 = 1;
        puVar17 = local_f0;
LAB_00014f40:
        bVar7 = true;
switchD_0001507c_caseD_2f:
        pbVar20 = param_4;
        if (bVar7) {
          param_4 = pbVar20 + lVar18;
          if (lVar18 == 1) {
            uVar11 = 0;
          }
          else {
            uVar11 = (uint)param_4[1] << 8;
          }
          goto LAB_0001505c;
        }
        uVar12 = param_3;
        local_f0 = puVar17;
        switch(local_98) {
        case 0x62:
        case 0x65:
        case 0x66:
        case 0x68:
        case 0x69:
        case 0x6a:
        case 0x6b:
        case 0x6c:
        case 0x6d:
        case 0x6e:
        case 0x6f:
        case 0x71:
        case 0x76:
        case 0x77:
          goto switchD_000151cc_caseD_62;
        case 99:
          if (puVar17 == (ulong *)0x0) {
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              puVar17 = (ulong *)(param_5[1] + (long)iVar6);
            }
            else {
              puVar17 = (ulong *)*param_5;
              *param_5 = (long)(puVar17 + 1);
            }
            local_f0 = (ulong *)0x0;
          }
          else {
            local_f0 = puVar17 + 1;
          }
          local_bc = 0;
          bVar7 = false;
          local_a0 = (ulong)(ushort)*puVar17;
          local_e0 = 0;
          local_c8 = 0;
          pcVar4 = (char *)&local_a0;
          param_3 = param_3 | 0x400;
          break;
        case 100:
          goto switchD_000151cc_caseD_64;
        case 0x67:
          if (puVar17 == (ulong *)0x0) {
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              puVar17 = (ulong *)(param_5[1] + (long)iVar6);
            }
            else {
              puVar17 = (ulong *)*param_5;
              *param_5 = (long)(puVar17 + 1);
            }
            local_f0 = (ulong *)0x0;
          }
          else {
            local_f0 = puVar17 + 1;
          }
          puVar15 = (undefined2 *)*puVar17;
          if (puVar15 != (undefined2 *)0x0) {
            FUN_00017a74(puVar15);
            FUN_00017a20(puVar15 + 2);
            FUN_00017a20(puVar15 + 3);
            FUN_00015e7c();
            goto LAB_00015908;
          }
          local_bc = 0;
          bVar7 = false;
          local_c8 = 0;
          local_e0 = 0;
          pcVar4 = "<null guid>";
          break;
        case 0x70:
          param_3 = param_3 & 0xffffffffffffffc9 | 0x10;
LAB_000153b4:
          param_3 = param_3 | 0x20;
        case 0x78:
          param_3 = param_3 | 0x80;
switchD_000151cc_caseD_75:
          uVar12 = param_3 & 0xffffffffffffbffd | 0x4000;
          if ((param_3 & 0x80) != 0) {
            uVar12 = param_3;
          }
switchD_000151cc_caseD_64:
          uVar11 = (uint)uVar12;
          if ((uVar11 >> 4 & 1) == 0) {
            if (puVar17 != (ulong *)0x0) {
              uVar3 = (ulong)(int)*puVar17;
              goto LAB_000153e8;
            }
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              piVar13 = (int *)(param_5[1] + (long)iVar6);
            }
            else {
              piVar13 = (int *)*param_5;
              *param_5 = (long)(piVar13 + 2);
            }
            uVar3 = (ulong)*piVar13;
LAB_0001546c:
            local_f0 = (ulong *)0x0;
          }
          else {
            if (puVar17 == (ulong *)0x0) {
              iVar6 = (int)param_5[3];
              if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
                puVar17 = (ulong *)(param_5[1] + (long)iVar6);
              }
              else {
                puVar17 = (ulong *)*param_5;
                *param_5 = (long)(puVar17 + 1);
              }
              uVar3 = *puVar17;
              goto LAB_0001546c;
            }
            uVar3 = *puVar17;
LAB_000153e8:
            local_f0 = puVar17 + 1;
          }
          local_bc = (uVar11 & 4) << 3;
          if ((uVar12 & 2) != 0) {
            local_bc = 0x2b;
          }
          if ((uVar11 >> 7 & 1) == 0) {
            local_e0 = (uint)(uVar12 >> 3) & 1;
            if ((uVar12 & 8) != 0) {
              uVar9 = 1;
              uVar12 = uVar12 & 0xffffffffffffffdf;
            }
            if (((uint)uVar12 >> 0xe == 0) && ((long)uVar3 < 0)) {
              local_bc = 0x2d;
              uVar14 = -uVar3;
              uVar11 = 10;
            }
            else {
              uVar14 = uVar3 & 0xffffffff;
              if ((uVar12 & 0x4010) != 0x4000) {
                uVar14 = uVar3;
              }
              uVar11 = 10;
            }
          }
          else {
            local_e0 = 0;
            uVar14 = uVar3 & 0xffffffff;
            if (-1 < (long)uVar3 || (uVar12 & 0x10) != 0) {
              uVar14 = uVar3;
            }
            uVar11 = 0x10;
          }
          pcVar4 = FUN_00014c1c((char *)auStack_90,uVar14,uVar11);
          if (uVar14 == 0 && uVar9 == 0) {
            uVar3 = 0;
            pcVar4 = (char *)auStack_90;
            local_c8 = 0;
          }
          else {
            uVar3 = (long)pcVar4 - (long)auStack_90;
            local_c8 = 0;
            if (uVar3 % 3 != 0) {
              local_c8 = uVar3 % 3 ^ 3;
            }
            if ((local_e0 != 0) && (uVar3 != 0)) {
              uVar3 = (uVar3 - 1) / 3 + uVar3;
            }
          }
          param_3 = uVar12 | 0x1000;
          bVar7 = true;
          if (local_bc != 0) {
            uVar9 = uVar9 + 1;
            uVar3 = uVar3 + 1;
          }
          if ((uVar12 & 0xa21) == 0x220) {
            uVar9 = local_d8;
          }
          else {
          }
          break;
        case 0x72:
          if (puVar17 == (ulong *)0x0) {
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              puVar17 = (ulong *)(param_5[1] + (long)iVar6);
            }
            else {
              puVar17 = (ulong *)*param_5;
              *param_5 = (long)(puVar17 + 1);
            }
            local_f0 = (ulong *)0x0;
          }
          else {
            local_f0 = puVar17 + 1;
          }
          uVar12 = *puVar17;
          if ((long)uVar12 < 0) {
            if ((uVar12 & 0x7fffffffffffffff) - 1 < 0x21) {
              uVar12 = (uVar12 & 0x7fffffffffffffff) + 5;
              goto LAB_00015954;
            }
LAB_0001596c:
            pcVar4 = (char *)auStack_90;
            FUN_00015e7c();
          }
          else {
            if (5 < uVar12) goto LAB_0001596c;
LAB_00015954:
            pcVar4 = (&PTR_s_Success_0004f5b0_0x10_0004fb80)[uVar12];
            if ((ulong *)pcVar4 == auStack_90) goto LAB_0001596c;
          }
          local_bc = 0;
          bVar7 = false;
          local_e0 = 0;
          local_c8 = 0;
          break;
        case 0x73:
switchD_000151cc_caseD_73:
          uVar12 = param_3 | 0x400;
        case 0x61:
          if (puVar17 == (ulong *)0x0) {
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              puVar17 = (ulong *)(param_5[1] + (long)iVar6);
            }
            else {
              puVar17 = (ulong *)*param_5;
              *param_5 = (long)(puVar17 + 1);
            }
            local_f0 = (ulong *)0x0;
          }
          else {
            local_f0 = puVar17 + 1;
          }
          puVar17 = (ulong *)*puVar17;
          param_3 = uVar12 & 0xfffffffffffffbff;
          if (puVar17 != (ulong *)0x0) {
            param_3 = uVar12;
          }
          pcVar4 = "<null string>";
          if (puVar17 != (ulong *)0x0) {
            pcVar4 = (char *)puVar17;
          }
          if (((uint)param_3 >> 0xb & 1) == 0) {
            uVar9 = 0;
LAB_00015910:
            local_bc = 0;
            bVar7 = false;
            local_e0 = 0;
            local_c8 = 0;
          }
          else {
            local_bc = 0;
            bVar7 = false;
            local_e0 = 0;
            local_c8 = 0;
          }
          break;
        case 0x74:
          if (puVar17 == (ulong *)0x0) {
            iVar6 = (int)param_5[3];
            if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
              puVar17 = (ulong *)(param_5[1] + (long)iVar6);
            }
            else {
              puVar17 = (ulong *)*param_5;
              *param_5 = (long)(puVar17 + 1);
            }
            local_f0 = (ulong *)0x0;
          }
          else {
            local_f0 = puVar17 + 1;
          }
          if (*puVar17 != 0) {
            FUN_00015e7c();
LAB_00015908:
            pcVar4 = (char *)auStack_90;
            goto LAB_00015910;
          }
          local_bc = 0;
          bVar7 = false;
          local_c8 = 0;
          local_e0 = 0;
          pcVar4 = "<null time>";
          break;
        case 0x75:
          goto switchD_000151cc_caseD_75;
        default:
          if (local_98 == 10) {
            pbVar1 = pbVar20 + lVar18;
            if (lVar18 == 1) {
              uVar11 = 0;
            }
            else {
              uVar11 = (uint)pbVar1[1] << 8;
            }
            local_98 = local_d0 & (uVar11 | *pbVar1);
            if (local_98 == 0xd) {
              pbVar20 = pbVar1;
            }
            local_bc = 0;
            local_c8 = 0;
            pcVar4 = &DAT_0002b009;
            bVar7 = false;
            local_e0 = 0;
          }
          else if (local_98 == 0xd) {
            pbVar1 = pbVar20 + lVar18;
            if (lVar18 == 1) {
              uVar11 = 0;
            }
            else {
              uVar11 = (uint)pbVar1[1] << 8;
            }
            local_98 = local_d0 & (uVar11 | *pbVar1);
            if (local_98 == 10) {
              pcVar4 = &DAT_0002b009;
              pbVar20 = pbVar1;
            }
            else {
              pcVar4 = "\r";
            }
            local_bc = 0;
            local_c8 = 0;
            bVar7 = false;
            local_e0 = 0;
          }
          else {
            if (local_98 == 0x53) goto switchD_000151cc_caseD_73;
            if (local_98 == 0x58) goto LAB_000153b4;
switchD_000151cc_caseD_62:
            local_bc = 0;
            bVar7 = false;
            local_e0 = 0;
            local_c8 = 0;
            pcVar4 = (char *)&local_98;
            param_3 = param_3 | 0x400;
          }
        }
        goto LAB_000159d0;
      }
      uVar3 = 0;
      local_d8 = 0;
      bVar7 = false;
      local_bc = 0;
      local_e0 = 0;
      local_c8 = 0;
      pcVar4 = (char *)&local_98;
      param_3 = param_3 | 0x400;
      uVar9 = 1;
      pbVar20 = param_4;
    }
LAB_000159d0:
    uVar11 = 0xffff;
    if ((param_3 & 0x400) == 0) {
      uVar11 = 0xff;
    }
    uVar12 = param_3 >> 10 & 1;
    uVar10 = (uint)param_3;
    if ((uVar10 >> 0xc & 1) == 0) {
      uVar3 = 0;
      uVar12 = uVar12 + 1;
      pcVar8 = (char *)((long)pcVar4 + 1);
      do {
        if (pcVar8[-1] == '\0') {
          if ((param_3 & 0x400) == 0) goto LAB_00015a5c;
          cVar2 = *pcVar8;
          if ((cVar2 == '\0') || ((param_3 & 0x800) != 0 && uVar9 <= uVar3)) goto LAB_00015a5c;
        }
        else {
          if (((uVar10 >> 0xb & 1) != 0) && (uVar9 <= uVar3)) goto LAB_00015a5c;
          cVar2 = *pcVar8;
        }
        if ((CONCAT11(cVar2,pcVar8[-1]) & uVar11) == 0) goto LAB_00015a5c;
        uVar3 = uVar3 + 1;
        pcVar8 = pcVar8 + uVar12;
      } while( true );
    }
    uVar12 = ~uVar12;
LAB_00015a5c:
    uVar14 = uVar3;
    if (uVar3 <= uVar9) {
      uVar14 = uVar9;
    }
    if ((param_3 & 0x201) == 0x200) {
      uVar19 = uVar19 + (local_d8 - uVar14) * uVar21;
      if ((puVar5 != (undefined1 *)0x0) && ((uVar10 >> 0xd & 1) == 0)) {
        puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,local_d8 - uVar14,0x20,uVar21);
      }
    }
    if (bVar7) {
      if (((local_bc != 0) && (uVar19 = uVar19 + uVar21, (uVar10 >> 0xd & 1) == 0)) &&
         (puVar5 != (undefined1 *)0x0)) {
        puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,1,local_bc,uVar21);
      }
      uVar19 = uVar19 + (uVar14 - uVar3) * uVar21;
      if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
        puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,uVar14 - uVar3,0x30,uVar21);
      }
      if (local_bc != 0) goto LAB_00015bd8;
    }
    else {
      if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
        puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,uVar14 - uVar3,0x20,uVar21);
      }
      uVar19 = uVar19 + (uVar14 - uVar3) * uVar21;
      if (local_bc != 0) {
        uVar19 = uVar19 + uVar21;
        if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
          puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,1,local_bc,uVar21);
        }
LAB_00015bd8:
        uVar9 = 1;
        goto LAB_00015be8;
      }
    }
    uVar9 = 0;
LAB_00015be8:
    do {
      do {
        uVar16 = uVar9;
        if ((uVar3 <= uVar16) ||
           (((char)*(ulong *)pcVar4 == '\0' &&
            (((long)uVar12 < 2 || (*(char *)((long)pcVar4 + 1) == '\0')))))) {
          if ((param_3 & 0x201) == 0x201) {
            uVar19 = uVar19 + (local_d8 - uVar14) * uVar21;
            if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
              puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,local_d8 - uVar14,0x20,uVar21);
            }
          }
          param_4 = pbVar20 + lVar18;
          if (lVar18 == 1) {
            uVar11 = 0;
          }
          else {
            uVar11 = (uint)param_4[1] << 8;
          }
          uVar11 = uVar11 | *param_4;
          goto LAB_00015dd8;
        }
        uVar19 = uVar19 + uVar21;
        if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
          puVar5 = (undefined1 *)
                   FUN_00014be8(puVar5,local_b0,1,
                                CONCAT11(*(char *)((long)pcVar4 + 1),(char)*(ulong *)pcVar4) &
                                uVar11,uVar21);
        }
        pcVar4 = (char *)((long)pcVar4 + uVar12);
        uVar9 = uVar16 + 1;
      } while (local_e0 == 0);
      local_c8 = local_c8 + 1;
      if (local_c8 == 3) {
        uVar9 = uVar16 + 2;
        local_c8 = 0;
        if (uVar9 < uVar3) {
          uVar19 = uVar21 + uVar19;
          local_c8 = 0;
          if (((uVar10 >> 0xd & 1) == 0) && (puVar5 != (undefined1 *)0x0)) {
            puVar5 = (undefined1 *)FUN_00014be8(puVar5,local_b0,1,0x2c,uVar21);
            local_c8 = 0;
          }
        }
      }
    } while( true );
  }
  if (((uint)param_3 >> 0xd & 1) == 0) {
    if (puVar5 == (undefined1 *)0x0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    FUN_00014be8(puVar5,local_b0 + uVar21,1,0,uVar21);
    uVar3 = 0;
    if (uVar21 != 0) {
      uVar3 = ((long)puVar5 - (long)local_108) / (long)uVar21;
    }
  }
  else {
    uVar3 = 0;
    if (uVar21 != 0) {
      uVar3 = uVar19 / uVar21;
    }
  }
LAB_00015e28:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar3;
LAB_0001505c:
  local_98 = local_d0 & (uVar11 | *param_4);
  bVar7 = false;
  iVar6 = (int)local_98;
  switch(iVar6) {
  case 0x2a:
    if (((uint)param_3 >> 0xb & 1) == 0) {
      param_3 = param_3 | 0x200;
      if (puVar17 != (ulong *)0x0) {
        local_d8 = *puVar17;
        puVar17 = puVar17 + 1;
        goto LAB_00014f40;
      }
      iVar6 = (int)param_5[3];
      if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
        puVar17 = (ulong *)(param_5[1] + (long)iVar6);
      }
      else {
        puVar17 = (ulong *)*param_5;
        *param_5 = (long)(puVar17 + 1);
      }
      local_d8 = *puVar17;
      puVar17 = (ulong *)0x0;
      bVar7 = true;
    }
    else {
      if (puVar17 != (ulong *)0x0) {
        uVar9 = *puVar17;
        puVar17 = puVar17 + 1;
        goto LAB_00014f40;
      }
      iVar6 = (int)param_5[3];
      if ((iVar6 < 0) && (*(int *)(param_5 + 3) = iVar6 + 8, iVar6 + 8 < 1)) {
        puVar17 = (ulong *)(param_5[1] + (long)iVar6);
      }
      else {
        puVar17 = (ulong *)*param_5;
        *param_5 = (long)(puVar17 + 1);
      }
      uVar9 = *puVar17;
      puVar17 = (ulong *)0x0;
      bVar7 = true;
    }
    goto switchD_0001507c_caseD_2f;
  case 0x2b:
    break;
  case 0x2c:
    param_3 = param_3 | 8;
    goto LAB_00014f40;
  case 0x2d:
    param_3 = param_3 | 1;
    goto LAB_00014f40;
  case 0x2e:
    param_3 = param_3 | 0x800;
    goto LAB_00014f40;
  case 0x2f:
  case 0x3a:
  case 0x3b:
  case 0x3c:
  case 0x3d:
  case 0x3e:
  case 0x3f:
  case 0x40:
  case 0x41:
  case 0x42:
  case 0x43:
  case 0x44:
  case 0x45:
  case 0x46:
  case 0x47:
  case 0x48:
  case 0x49:
  case 0x4a:
  case 0x4b:
    goto switchD_0001507c_caseD_2f;
  case 0x30:
    param_3 = (ulong)((uint)param_3 >> 6 ^ 0xffffffff) & 0x20 | param_3;
  case 0x31:
  case 0x32:
  case 0x33:
  case 0x34:
  case 0x35:
  case 0x36:
  case 0x37:
  case 0x38:
  case 0x39:
    uVar3 = 0;
    while (local_98 - 0x30 < 10) {
      uVar3 = (local_98 - 0x30) + uVar3 * 10;
      if (lVar18 == 1) {
        uVar11 = 0;
      }
      else {
        uVar11 = (uint)pbVar20[lVar18 * 2 + 1] << 8;
      }
      local_98 = local_d0 & (uVar11 | pbVar20[lVar18 * 2]);
      pbVar20 = pbVar20 + lVar18;
    }
    uVar12 = uVar3;
    if ((param_3 & 0x800) != 0) {
      uVar9 = uVar3;
      uVar12 = local_d8;
    }
    local_d8 = uVar12;
    param_3 = (param_3 & 0x800) >> 2 ^ 0x200 | param_3;
    bVar7 = true;
    param_4 = pbVar20;
    goto switchD_0001507c_caseD_2f;
  default:
    if (iVar6 == 0) {
      uVar9 = 0;
      bVar7 = false;
      param_4 = pbVar20;
      goto switchD_0001507c_caseD_2f;
    }
    if (iVar6 == 0x20) {
      param_3 = param_3 | 4;
      goto LAB_00014f40;
    }
    if (iVar6 != 0x6c) goto switchD_0001507c_caseD_2f;
  case 0x4c:
    param_3 = param_3 | 0x10;
    goto LAB_00014f40;
  }
  param_3 = param_3 | 2;
  goto LAB_00014f40;
}


//==== FUNC FUN_00015e7c @ 00015e7c

void FUN_00015e7c(void)

{
  undefined1 *in_x0;
  ulong in_x1;
  ulong in_x2;
  byte *in_x3;
  long alStack_450 [128];
  
  FUN_00014c74(in_x0,in_x1,in_x2,in_x3,alStack_450 + 0x80,(ulong *)0x0);
  return;
}


//==== FUNC FUN_00015eec @ 00015eec

undefined8 FUN_00015eec(void)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = FUN_00016878();
  if (lVar1 == 0) {
    return 0x8000000000000007;
  }
                    /* WARNING: Could not recover jumptable at 0x00015f1c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar2 = (**(code **)(lVar1 + 0x10))("SerialPort Lib",0,&DAT_000d58a8);
  return uVar2;
}


//==== FUNC FUN_00015f2c @ 00015f2c

undefined8 FUN_00015f2c(undefined8 param_1,undefined8 param_2)

{
  undefined8 uVar1;
  
  if (DAT_000d58a8 == 0) {
    FUN_00015eec();
    if (DAT_000d58a8 == 0) {
      return 0;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x00015f74. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d58a8 + 0x10))(param_1,param_2);
  return uVar1;
}


//==== FUNC FUN_00015f8c @ 00015f8c

undefined8 FUN_00015f8c(undefined8 param_1,undefined8 param_2)

{
  undefined8 uVar1;
  
  if (DAT_000d58a8 == 0) {
    FUN_00015eec();
    if (DAT_000d58a8 == 0) {
      return 0;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x00015fd4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d58a8 + 0x30))(param_1,param_2);
  return uVar1;
}


//==== FUNC FUN_00015fec @ 00015fec

undefined8 FUN_00015fec(void)

{
  undefined8 uVar1;
  
  if (DAT_000d58a8 == 0) {
    FUN_00015eec();
    if (DAT_000d58a8 == 0) {
      return 0;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x0001601c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d58a8 + 0x28))();
  return uVar1;
}


//==== FUNC FUN_00016030 @ 00016030

void FUN_00016030(void)

{
  FUN_00015f8c(3,1);
  return;
}


//==== FUNC FUN_0001603c @ 0001603c

long FUN_0001603c(long *param_1,ushort *param_2)

{
  bool bVar1;
  long lVar2;
  ulong uVar3;
  ulong uVar4;
  long alStack_48 [2];
  long local_38;
  
  lVar2 = -1;
  local_38 = DAT_00056000;
  if ((param_1 != (long *)0x0) && (param_2 != (ushort *)0x0)) {
    uVar3 = FUN_00003fc4(L"Firmware Volume: ");
    lVar2 = FUN_00004108((ushort *)L"Firmware Volume: ",param_2,uVar3);
    if (lVar2 == 0) {
      for (uVar3 = 0; uVar4 = FUN_00003fc4(L"Firmware Volume: "), uVar3 < uVar4; uVar3 = uVar3 + 1)
      {
        param_2 = param_2 + 1;
      }
      uVar3 = FUN_00003fc4((short *)param_2);
      uVar4 = FUN_00003fc4(L"xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
      if ((uVar4 <= uVar3) && (lVar2 = FUN_00004a8c(param_2,alStack_48), -1 < lVar2)) {
        bVar1 = FUN_00003898(param_1,alStack_48);
        lVar2 = -(ulong)!bVar1;
        goto LAB_0001610c;
      }
    }
    lVar2 = -1;
  }
LAB_0001610c:
  if (DAT_00056000 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return lVar2;
}


//==== FUNC FUN_00016138 @ 00016138

long FUN_00016138(long *param_1,byte *param_2,long *param_3,undefined8 *param_4)

{
  ushort *puVar1;
  long lVar2;
  undefined8 uVar3;
  ulong uVar4;
  ushort *puVar5;
  ushort *puVar6;
  long lVar7;
  long lVar8;
  undefined8 local_98;
  undefined8 local_90;
  long local_88;
  long local_80;
  long local_78;
  ulong local_70;
  long local_68;
  
  local_68 = 0;
  lVar7 = -0x7ffffffffffffff7;
  local_80 = 0;
  local_78 = 0;
  lVar8 = -0x7ffffffffffffffe;
  local_98 = 0;
  local_90 = 0x58;
  if (((param_2 != (byte *)0x0) && (param_3 != (long *)0x0)) && (param_4 != (undefined8 *)0x0)) {
    lVar8 = FUN_00017648(0x561c8);
    if ((lVar8 == -0x7ffffffffffffff2) || (lVar8 == 0)) {
      lVar8 = (**(code **)(DAT_000d0d18 + 0x138))(2,&DAT_000561c8,0,&local_70,&local_68);
      if (lVar8 < 0) {
        FUN_00003660(0x80000000,(byte *)"Could not locate FV2 handles\n");
      }
      else {
        puVar6 = (ushort *)0x0;
        puVar5 = (ushort *)0x0;
        for (uVar4 = 0; uVar4 < local_70; uVar4 = uVar4 + 1) {
          local_88 = 0;
          local_80 = 0;
          lVar8 = (**(code **)(DAT_000d0d18 + 0x98))
                            (*(undefined8 *)(local_68 + uVar4 * 8),&DAT_00056188,&local_78);
          if (-1 < lVar8) {
            lVar8 = (**(code **)(local_78 + 8))(local_78,&local_80);
            if (-1 < lVar8) {
              if (local_80 != 0) {
                lVar8 = (**(code **)(local_80 + 0x40))(local_80,&DAT_000560b8,&local_98,puVar6);
                if (lVar8 == -0x7ffffffffffffffb) {
                  puVar5 = (ushort *)FUN_000033ec(local_98);
                  puVar6 = puVar5;
                  if (puVar5 == (ushort *)0x0) {
                    (**(code **)(local_80 + 0x10))();
                    lVar8 = lVar7;
                    goto LAB_0001642c;
                  }
                  lVar8 = (**(code **)(local_80 + 0x40))(local_80,&DAT_000560b8,&local_98,puVar5);
                }
                if (lVar8 < 0) {
                  (**(code **)(local_80 + 0x10))();
                }
                else if ((param_1 == (long *)0x0) ||
                        (lVar8 = FUN_0001603c(param_1,puVar5), lVar8 == 0)) {
                  lVar8 = FUN_000043f8((char *)param_2);
                  puVar1 = (ushort *)FUN_000033ec(lVar8 << 1);
                  if (puVar1 == (ushort *)0x0) {
                    return -0x7ffffffffffffff7;
                  }
                  FUN_0000490c(param_2,puVar1);
                  lVar8 = (**(code **)(local_80 + 8))(local_80,&local_88,puVar1,1,0);
                  if ((lVar8 < 0) || (local_88 == 0)) {
LAB_0001637c:
                    if (param_1 != (long *)0x0) goto LAB_00016498;
                  }
                  else {
                    lVar8 = (**(code **)(local_88 + 0x40))(local_88,&DAT_00056098,&local_90,0);
                    if (lVar8 == -0x7ffffffffffffffb) {
                      lVar2 = FUN_000033ec(local_90);
                      if (lVar2 != 0) {
                        lVar8 = (**(code **)(local_88 + 0x40))
                                          (local_88,&DAT_00056098,&local_90,lVar2);
                        goto joined_r0x00016374;
                      }
                    }
                    else {
                      lVar2 = 0;
joined_r0x00016374:
                      if (lVar8 < 0) goto LAB_0001637c;
                      if (lVar2 != 0) {
                        uVar3 = *(undefined8 *)(lVar2 + 8);
                        *param_4 = uVar3;
                        lVar8 = FUN_000033ec(uVar3);
                        *param_3 = lVar8;
                        if (lVar8 != 0) {
                          lVar8 = (**(code **)(local_88 + 0x20))(local_88,param_4,lVar8);
                          if (-1 < lVar8) {
                            return lVar8;
                          }
                          goto LAB_0001637c;
                        }
                      }
                    }
                    lVar8 = lVar7;
                    if (param_1 != (long *)0x0) {
LAB_00016498:
                      if (local_80 == 0) {
                        return lVar8;
                      }
                      (**(code **)(local_80 + 0x10))();
                      return lVar8;
                    }
                  }
                }
                else {
                  lVar8 = -0x7ffffffffffffff2;
                }
              }
            }
          }
LAB_0001642c:
        }
      }
    }
    else {
      FUN_00003660(0x80000000,(byte *)"Connect on FV2 handles failed!\n");
      lVar8 = -0x7ffffffffffffff2;
    }
  }
  return lVar8;
}


//==== FUNC FUN_000164ac @ 000164ac

undefined8 FUN_000164ac(long *param_1)

{
  char cVar1;
  bool bVar2;
  long lVar3;
  ulong uVar4;
  ulong local_50;
  long local_48;
  char *local_38;
  
  local_38 = (char *)0x0;
  local_48 = 0;
  if (param_1 != (long *)0x0) {
    lVar3 = (**(code **)(DAT_000d0d18 + 0x138))(2,&DAT_000561c8,0,&local_50,&local_48);
    if (lVar3 < 0) {
      FUN_00003660(0x80000000,(byte *)"Could not locate FV2 handles\n");
    }
    else {
      for (uVar4 = 0; uVar4 < local_50; uVar4 = uVar4 + 1) {
        lVar3 = (**(code **)(DAT_000d0d18 + 0x98))
                          (*(undefined8 *)(local_48 + uVar4 * 8),&DAT_00056168,&local_38);
        if (lVar3 != -0x7ffffffffffffffd) {
          while (bVar2 = FUN_00014a5c(local_38), !bVar2) {
            cVar1 = FUN_000149f4(local_38);
            if (((cVar1 == '\x04') && (cVar1 = FUN_00014a28((long)local_38), cVar1 == '\a')) &&
               (bVar2 = FUN_00003898((long *)(local_38 + 4),param_1), bVar2)) {
              return 1;
            }
            local_38 = (char *)FUN_000149ac((long)local_38);
          }
        }
      }
    }
  }
  return 0;
}


//==== FUNC FUN_000165dc @ 000165dc

bool FUN_000165dc(void)

{
  long lVar1;
  uint local_14;
  
  local_14 = 0x7fffffff;
  lVar1 = FUN_000166e4(&local_14);
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"ERROR: Failed to Get Shared Imem Boot Device type \n");
  }
  return local_14 == 8;
}


//==== FUNC FUN_00016624 @ 00016624

bool FUN_00016624(void)

{
  long lVar1;
  uint local_14;
  
  local_14 = 0x7fffffff;
  lVar1 = FUN_000166e4(&local_14);
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"ERROR: Failed to Get Shared Imem Boot Device type \n");
  }
  return local_14 == 1 || local_14 == 6;
}


//==== FUNC thunk_FUN_00016624 @ 0001667c

bool thunk_FUN_00016624(void)

{
  long lVar1;
  uint uStack_14;
  
  uStack_14 = 0x7fffffff;
  lVar1 = FUN_000166e4(&uStack_14);
  if (lVar1 != 0) {
    FUN_00003660(0x80000000,(byte *)"ERROR: Failed to Get Shared Imem Boot Device type \n");
  }
  return uStack_14 == 1 || uStack_14 == 6;
}


//==== FUNC FUN_00016680 @ 00016680

undefined8 FUN_00016680(int *param_1,int *param_2)

{
  int iVar1;
  undefined8 uVar2;
  int iVar3;
  int iVar4;
  
  uVar2 = 0x8000000000000002;
  if ((param_1 != (int *)0x0) && (param_2 != (int *)0x0)) {
    iVar4 = 0x7fffffff;
    *param_2 = 0x7fffffff;
    iVar1 = *param_1;
    iVar3 = 1;
    switch(iVar1) {
    case 0:
    case 2:
    case 3:
    case 4:
    case 5:
    case 6:
    case 7:
    case 8:
    case 9:
    case 10:
    case 0xb:
switchD_000166b8_caseD_0:
      iVar3 = iVar1;
    case 1:
      *param_2 = iVar3;
      iVar4 = iVar3;
      break;
    default:
      if (iVar1 == 0x7fffffff) goto switchD_000166b8_caseD_0;
    }
    uVar2 = 0x8000000000000003;
    if (iVar4 != 0x7fffffff) {
      uVar2 = 0;
    }
  }
  return uVar2;
}


//==== FUNC FUN_000166e4 @ 000166e4

long FUN_000166e4(uint *param_1)

{
  long lVar1;
  long lVar2;
  int *piVar3;
  int local_2c;
  uint local_28;
  uint local_24;
  
  local_28 = 0;
  local_24 = 0;
  local_2c = 0x7fffffff;
  if (param_1 == (uint *)0x0) {
    lVar2 = -0x7ffffffffffffffe;
  }
  else {
    lVar1 = FUN_0000316c("SharedIMEMBaseAddr",&local_24);
    lVar2 = -0x7ffffffffffffff2;
    if ((lVar1 == 0) && (piVar3 = (int *)(ulong)local_24, local_24 != 0)) {
      if (*piVar3 == -0x3e0724c0) {
        lVar2 = -0x7fffffffffffffe8;
        if (2 < (uint)piVar3[1]) {
          local_2c = piVar3[0x14];
          lVar2 = FUN_00016680(&local_2c,(int *)param_1);
          if (lVar2 == 0) {
            lVar2 = FUN_0000316c("OverRideSharedImemBootCfg",&local_28);
            if ((lVar2 == 0) && (local_28 < 0xc)) {
              lVar2 = 0;
              *param_1 = local_28;
            }
            else {
              lVar2 = 0;
            }
          }
        }
      }
      else {
        lVar2 = -0x7fffffffffffffe8;
      }
    }
  }
  return lVar2;
}


//==== FUNC FUN_000167c0 @ 000167c0

bool FUN_000167c0(void)

{
  bool bVar1;
  long lVar2;
  undefined8 local_20;
  uint local_14;
  
  local_14 = 0x7fffffff;
  local_20 = 0;
  lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000560c8,0,&local_20);
  if (lVar2 == 0) {
    bVar1 = true;
  }
  else {
    lVar2 = FUN_000166e4(&local_14);
    if (lVar2 != 0) {
      FUN_00003660(0x80000000,(byte *)"ERROR: Failed to Get Shared Imem Boot Device type \n");
    }
    bVar1 = local_14 == 5;
  }
  return bVar1;
}


//==== FUNC FUN_00016838 @ 00016838

undefined4 FUN_00016838(undefined4 *param_1,undefined4 param_2)

{
  if (((ulong)param_1 & 3) == 0) {
    *param_1 = param_2;
    return param_2;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00016878 @ 00016878

undefined8 FUN_00016878(void)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = FUN_00005618((long *)&DAT_000560d8);
  uVar2 = 0;
  if (lVar1 != 0) {
    uVar2 = *(undefined8 *)(lVar1 + 0x18);
  }
  return uVar2;
}


//==== FUNC FUN_0001689c @ 0001689c

void FUN_0001689c(void)

{
  ulong uVar1;
  
  uVar1 = daif;
  daif = uVar1 & 0xffffffffffffff3f;
  InstructionSynchronizationBarrier();
  return;
}


//==== FUNC FUN_000168a8 @ 000168a8

void FUN_000168a8(void)

{
  ulong uVar1;
  
  uVar1 = daif;
  daif = uVar1 | 0xc0;
  InstructionSynchronizationBarrier();
  return;
}


//==== FUNC FUN_000168b4 @ 000168b4

long FUN_000168b4(long param_1,byte *param_2)

{
  byte bVar1;
  ushort uVar2;
  long lVar3;
  long lVar4;
  ushort *puVar5;
  uint uVar6;
  undefined8 local_50;
  long local_48;
  ushort auStack_40 [16];
  
  local_48 = 0;
  lVar3 = (**(code **)(param_1 + 8))(param_1,&local_48);
  if (lVar3 == 0) {
    local_50 = 0;
    lVar3 = (**(code **)(local_48 + 0x40))(local_48,&DAT_00056048,&local_50,0);
    if (lVar3 == -0x7ffffffffffffffb) {
      lVar3 = FUN_000033ec(local_50);
      lVar4 = (**(code **)(local_48 + 0x40))(local_48,&DAT_00056048,&local_50,lVar3);
      if (lVar4 == 0) {
        if (lVar3 != 0) {
          puVar5 = auStack_40;
          for (uVar6 = 0; uVar6 < 0xf; uVar6 = uVar6 + 1) {
            bVar1 = *param_2;
            if (bVar1 == 0) break;
            uVar2 = bVar1 - 0x20;
            if (0x19 < bVar1 - 0x61) {
              uVar2 = (ushort)bVar1;
            }
            param_2 = param_2 + 1;
            *puVar5 = uVar2;
            puVar5 = puVar5 + 1;
          }
          *puVar5 = 0;
          for (lVar4 = 0x12; (int)lVar4 - 0x12U < 0xf; lVar4 = lVar4 + 1) {
            uVar2 = *(ushort *)(lVar3 + lVar4 * 2);
            if (uVar2 == 0) break;
            if (uVar2 - 0x61 < 0x1a) {
              *(ushort *)(lVar3 + lVar4 * 2) = uVar2 - 0x20;
            }
          }
          lVar3 = FUN_00004108((ushort *)(lVar3 + 0x24),auStack_40,0x10);
          FUN_000034a0();
          (**(code **)(local_48 + 0x10))();
          return (long)(int)lVar3;
        }
      }
      else {
        FUN_000034a0();
      }
    }
  }
  return 1;
}


//==== FUNC FUN_00016a04 @ 00016a04

long FUN_00016a04(ushort *param_1,ushort *param_2)

{
  uint uVar1;
  ushort uVar2;
  ushort uVar3;
  long lVar4;
  uint uVar5;
  
  lVar4 = -1;
  if ((param_1 != (ushort *)0x0) && (param_2 != (ushort *)0x0)) {
    lVar4 = FUN_00004060((short *)param_1);
    if (lVar4 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    lVar4 = FUN_00004060((short *)param_2);
    if (lVar4 == 0) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    lVar4 = FUN_00004060((short *)param_1);
    if ((lVar4 == 0) || (lVar4 = FUN_00004060((short *)param_2), lVar4 == 0)) {
      lVar4 = -1;
    }
    else {
      while( true ) {
        uVar2 = *param_1;
        uVar3 = *param_2;
        uVar5 = uVar3 - 0x20;
        uVar1 = uVar2 - 0x20;
        if (0x19 < uVar2 - 0x61) {
          uVar1 = (uint)uVar2;
        }
        if (0x19 < uVar3 - 0x61) {
          uVar5 = (uint)uVar3;
        }
        if ((uVar2 == 0) || (((uVar5 ^ uVar1) & 0xffff) != 0)) break;
        param_1 = param_1 + 1;
        param_2 = param_2 + 1;
      }
      lVar4 = (long)(int)((uVar1 & 0xffff) - (uVar5 & 0xffff));
    }
  }
  return lVar4;
}


//==== FUNC FUN_00016aec @ 00016aec

undefined8 FUN_00016aec(uint param_1,undefined8 *param_2,long param_3,uint *param_4)

{
  uint uVar1;
  uint uVar2;
  bool bVar3;
  long lVar4;
  char *pcVar5;
  undefined *puVar6;
  undefined8 uVar7;
  undefined8 *puVar8;
  ulong uVar9;
  char *pcVar10;
  ulong uVar11;
  char *pcVar12;
  uint local_a4;
  undefined1 auStack_a0 [8];
  long *local_98;
  long local_90;
  long local_88;
  char *local_80;
  ulong local_78;
  long local_70;
  long local_68;
  
  uVar7 = 0x8000000000000002;
  if ((param_3 != 0) && (param_4 != (uint *)0x0)) {
    uVar1 = param_1 | 3;
    if ((param_1 & 3) != 0) {
      uVar1 = param_1;
    }
    uVar2 = uVar1 | 0xc;
    if ((uVar1 & 0xc) != 0) {
      uVar2 = uVar1;
    }
    if ((uVar2 & 0x60) == 0) {
      puVar6 = &DAT_00056178;
    }
    else {
      puVar6 = &DAT_00056188;
    }
    (**(code **)(DAT_000d0d18 + 0x138))(2,puVar6,0,&local_78,&local_70);
    local_a4 = 0;
    for (uVar11 = 0; uVar11 < local_78; uVar11 = uVar11 + 1) {
      lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                        (*(undefined8 *)(local_70 + uVar11 * 8),&DAT_00056178,&local_68);
      if (lVar4 != -0x7ffffffffffffffd) {
        if (lVar4 < 0) {
          FUN_00003660(0x80000000,(byte *)"\nASSERT_EFI_ERROR (Status = %r)\n");
          FUN_00003764();
        }
        uVar1 = uVar2;
        if (*(char *)(*(long *)(local_68 + 8) + 4) == '\0') {
          uVar1 = uVar2 >> 1;
        }
        if ((uVar1 & 1) != 0) {
          if ((uVar2 & 0x19c) == 0) {
            pcVar10 = (char *)0x0;
            goto joined_r0x00016e3c;
          }
          lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                            (*(undefined8 *)(local_70 + uVar11 * 8),&DAT_00056168,&local_80);
          pcVar10 = local_80;
          if (-1 < lVar4) {
            if ((uVar2 & 0x180) != 0) {
              if (param_2 == (undefined8 *)0x0) {
                return 0x8000000000000002;
              }
              if ((((*local_80 != '\x01') || (local_80[1] != '\x04')) ||
                  (*(short *)(local_80 + 2) != 0x14)) ||
                 (((long *)*param_2 != (long *)0x0 &&
                  (bVar3 = FUN_00003898((long *)*param_2,(long *)(local_80 + 4)), !bVar3))))
              goto LAB_00016eb4;
            }
            uVar9 = 0;
            pcVar12 = pcVar10;
            while (bVar3 = FUN_00014920(pcVar12), !bVar3) {
              uVar9 = uVar9 + 1;
              pcVar5 = (char *)FUN_000149ac((long)pcVar12);
              pcVar10 = pcVar12;
              pcVar12 = pcVar5;
            }
            if ((((uVar2 >> 7 & 1) == 0) || (bVar3 = thunk_FUN_00016624(), uVar9 < 2)) || (bVar3)) {
              if (((*pcVar10 == '\x04') && (pcVar10[1] == '\x01')) &&
                 (*(short *)(pcVar10 + 2) == 0x2a)) {
                if ((((uVar2 >> 2 & 1) != 0) || (pcVar10[0x28] != '\x02')) &&
                   (((uVar2 >> 3 & 1) != 0 || (pcVar10[0x28] != '\x01')))) {
                  if ((uVar2 >> 4 & 1) != 0) {
                    if (param_2 == (undefined8 *)0x0) {
                      return 0x8000000000000002;
                    }
                    if (param_2[1] == 0) {
                      return 0x8000000000000002;
                    }
                    lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                                      (*(undefined8 *)(local_70 + uVar11 * 8),param_2[1],auStack_a0)
                    ;
                    if ((lVar4 < 0) &&
                       ((lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                                           (*(undefined8 *)(local_70 + uVar11 * 8),&DAT_00056058,
                                            &local_98), lVar4 != 0 ||
                        (bVar3 = FUN_00003898(local_98,(long *)param_2[1]), !bVar3))))
                    goto LAB_00016eb4;
                  }
joined_r0x00016e3c:
                  if ((uVar2 >> 5 & 1) != 0) {
                    lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                                      (*(undefined8 *)(local_70 + uVar11 * 8),&DAT_00056188,
                                       &local_88);
                    if (lVar4 != 0) goto LAB_00016eb4;
                    if ((uVar2 >> 6 & 1) != 0) {
                      if ((param_2 == (undefined8 *)0x0) || ((byte *)param_2[2] == (byte *)0x0)) {
                        return 0x8000000000000002;
                      }
                      lVar4 = FUN_000168b4(local_88,(byte *)param_2[2]);
                      if (lVar4 != 0) goto LAB_00016eb4;
                    }
                  }
                  if ((uVar2 >> 9 & 1) == 0) {
LAB_00016d00:
                    puVar8 = (undefined8 *)(param_3 + (ulong)local_a4 * 0x18);
                    local_a4 = local_a4 + 1;
                    *puVar8 = *(undefined8 *)(local_70 + uVar11 * 8);
                    puVar8[1] = local_68;
                    puVar8[2] = pcVar10;
                    if (*param_4 <= local_a4) break;
                  }
                  else {
                    lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                                      (*(undefined8 *)(local_70 + uVar11 * 8),&DAT_000561e8,
                                       &local_90);
                    if (lVar4 == 0) {
                      if ((uVar2 >> 10 & 1) == 0) {
                        lVar4 = FUN_0000407c((ushort *)(local_90 + 0x38),(ushort *)param_2[3]);
                      }
                      else {
                        lVar4 = FUN_00016a04((ushort *)(local_90 + 0x38),(ushort *)param_2[3]);
                      }
                      if (lVar4 == 0) goto LAB_00016d00;
                    }
                  }
                }
              }
              else if ((uVar2 >> 4 & 1) == 0) {
                pcVar10 = (char *)0x0;
                goto joined_r0x00016e3c;
              }
            }
          }
        }
      }
LAB_00016eb4:
    }
    *param_4 = local_a4;
    if (local_70 != 0) {
      FUN_000034a0();
    }
    uVar7 = 0;
  }
  return uVar7;
}


//==== FUNC FUN_00016f0c @ 00016f0c

undefined8 FUN_00016f0c(ushort *param_1)

{
  long lVar1;
  undefined8 uVar2;
  int local_14;
  
  local_14 = 0;
  lVar1 = FUN_00016a04(param_1,(ushort *)L"logfs");
  uVar2 = 0;
  if (lVar1 == 0) {
    lVar1 = FUN_0000316c("EnableLogFsSyncInRetail",&local_14);
    if ((lVar1 == 0) && (local_14 == 1)) {
      uVar2 = 0;
    }
    else {
      uVar2 = 1;
    }
  }
  return uVar2;
}


//==== FUNC FUN_00016f6c @ 00016f6c

/* WARNING: Removing unreachable block (ram,0x00016ffc) */
/* WARNING: Removing unreachable block (ram,0x00016fb4) */
/* WARNING: Removing unreachable block (ram,0x00017014) */

long FUN_00016f6c(ushort *param_1)

{
  uint uVar1;
  ulong uVar2;
  long lVar3;
  undefined1 auStack_40 [12];
  uint local_34;
  
  lVar3 = -0x7ffffffffffffffe;
  if ((param_1 != (ushort *)0x0) && (uVar2 = FUN_00016f0c(param_1), (uVar2 & 0xff) == 0)) {
    local_34 = 2;
    DAT_000d58b8 = 0;
    DAT_000d58b0 = 0;
    DAT_000d58c8 = (ushort *)0x0;
    DAT_000d58c0 = 0;
    uVar1 = 6;
    if (param_1 != (ushort *)0x0) {
      uVar1 = 0x606;
      DAT_000d58c8 = param_1;
    }
    lVar3 = FUN_00016aec(uVar1,&DAT_000d58b0,0xd58d0,&local_34);
    if ((-1 < lVar3) && (local_34 == 1)) {
      lVar3 = (**(code **)(DAT_000d0d18 + 0x98))(DAT_000d58d0,&DAT_00056188,auStack_40);
      if (lVar3 == 0) {
        lVar3 = 0;
      }
      else {
        lVar3 = (**(code **)(DAT_000d0d18 + 0x108))(DAT_000d58d0,0,0,1);
      }
    }
  }
  return lVar3;
}


//==== FUNC FUN_000170ac @ 000170ac

long FUN_000170ac(undefined8 param_1,long param_2,long param_3,long param_4,char param_5,
                 undefined8 param_6,undefined4 *param_7)

{
  long lVar1;
  long lVar2;
  undefined8 local_40;
  long local_38;
  
  lVar1 = FUN_000171bc(param_1,param_2,param_3,param_4,param_5,param_6,1,&local_38);
  if ((-1 < lVar1) && (local_38 != 0)) {
    local_40 = 0x150;
    lVar2 = FUN_000033ec(0x150);
    if (lVar2 == 0) {
      lVar1 = -0x7ffffffffffffff7;
    }
    else {
      lVar1 = (**(code **)(local_38 + 0x40))(local_38,&DAT_00056098,&local_40,lVar2);
      if (lVar1 == -0x7ffffffffffffffb) {
        FUN_000034a0();
        lVar2 = FUN_000033ec(local_40);
        if (lVar2 == 0) {
          FUN_00017bd0((byte *)"ERROR: Memory Allocation failed !\n");
          return -0x7ffffffffffffff7;
        }
        lVar1 = (**(code **)(local_38 + 0x40))(local_38,&DAT_00056098,&local_40,lVar2);
      }
      if (-1 < lVar1) {
        *param_7 = (int)*(undefined8 *)(lVar2 + 8);
      }
      FUN_000034a0();
    }
    if (local_38 != 0) {
      lVar1 = (**(code **)(local_38 + 0x10))();
    }
  }
  return lVar1;
}


//==== FUNC FUN_000171bc @ 000171bc

long FUN_000171bc(undefined8 param_1,long param_2,long param_3,long param_4,char param_5,
                 undefined8 param_6,undefined8 param_7,undefined8 *param_8)

{
  long lVar1;
  uint uVar2;
  uint local_44;
  long local_40;
  long local_38;
  
  local_44 = 2;
  if (((param_2 == 0) && (param_3 == 0)) && (param_4 == 0)) {
    return -0x7ffffffffffffffe;
  }
  uVar2 = 6;
  if (param_5 != '\x01') {
    uVar2 = 4;
  }
  if (param_2 != 0) {
    uVar2 = uVar2 | 0x100;
  }
  if (param_3 != 0) {
    uVar2 = uVar2 | 0x10;
  }
  if (param_4 != 0) {
    uVar2 = uVar2 | 0x600;
  }
  DAT_000d58b0 = param_2;
  DAT_000d58b8 = param_3;
  DAT_000d58c0 = param_6;
  DAT_000d58c8 = param_4;
  lVar1 = FUN_00016aec(uVar2,&DAT_000d58b0,0xd58d0,&local_44);
  if (-1 < lVar1) {
    if (local_44 == 0) {
      return -0x7ffffffffffffff4;
    }
    if (local_44 != 1) {
      return -0x7fffffffffffffff;
    }
  }
  lVar1 = (**(code **)(DAT_000d0d18 + 0x98))(DAT_000d58d0,&DAT_00056188,&local_38);
  if (((-1 < lVar1) && (lVar1 = (**(code **)(local_38 + 8))(local_38,&local_40), -1 < lVar1)) &&
     (local_40 != 0)) {
    lVar1 = (**(code **)(local_40 + 8))(local_40,param_8,param_1,param_7,0);
    if (lVar1 < 0) {
      *param_8 = 0;
    }
    if (local_40 != 0) {
      (**(code **)(local_40 + 0x10))();
    }
  }
  return lVar1;
}


//==== FUNC FUN_00017314 @ 00017314

long FUN_00017314(undefined8 param_1,long param_2,long param_3,long param_4,char param_5,
                 undefined8 param_6,long *param_7,long param_8,long param_9,uint param_10)

{
  long lVar1;
  long local_28;
  
  lVar1 = -0x7ffffffffffffffe;
  if ((((param_7 != (long *)0x0) && (param_9 != 0)) && (*param_7 != 0)) &&
     ((((ulong)(*param_7 + param_8) <= (ulong)param_10 &&
       (lVar1 = FUN_000171bc(param_1,param_2,param_3,param_4,param_5,param_6,1,&local_28),
       -1 < lVar1)) && (local_28 != 0)))) {
    lVar1 = (**(code **)(local_28 + 0x38))(local_28,param_8);
    if (-1 < lVar1) {
      lVar1 = (**(code **)(local_28 + 0x20))(local_28,param_7,param_9);
    }
    if (local_28 != 0) {
      lVar1 = (**(code **)(local_28 + 0x10))(local_28);
    }
  }
  return lVar1;
}


//==== FUNC FUN_000173c4 @ 000173c4

long FUN_000173c4(ushort *param_1,undefined8 *param_2,undefined8 *param_3)

{
  bool bVar1;
  ulong uVar2;
  long lVar3;
  long lVar4;
  ulong uVar5;
  undefined1 auStack_bc [4];
  undefined8 local_b8;
  ushort *local_b0;
  undefined1 auStack_a4 [4];
  undefined8 *local_a0;
  long local_98;
  undefined1 local_8c [4];
  ulong local_88;
  long local_80;
  undefined1 auStack_78 [16];
  long local_68;
  
  lVar4 = -0x7ffffffffffffffe;
  local_68 = DAT_00056000;
  local_80 = 0;
  local_a0 = (undefined8 *)0x0;
  local_98 = 0;
  local_b0 = (ushort *)0x0;
  if (((param_1 != (ushort *)0x0) && (param_2 != (undefined8 *)0x0)) &&
     (param_3 != (undefined8 *)0x0)) {
    uVar2 = FUN_00003fc4((short *)param_1);
    lVar4 = (**(code **)(DAT_000d0d18 + 0x138))(2,&DAT_000561c8,0,&local_88,&local_80);
    bVar1 = false;
    if ((-1 < lVar4) && (local_80 != 0)) {
      for (uVar5 = 0; uVar5 < local_88; uVar5 = uVar5 + 1) {
        lVar4 = (**(code **)(DAT_000d0d18 + 0x98))
                          (*(undefined8 *)(local_80 + uVar5 * 8),&DAT_000561c8,&local_98);
        if (-1 < lVar4) {
          lVar4 = (**(code **)(DAT_000d0d18 + 0x40))(4,*(undefined4 *)(local_98 + 0x30),&local_a0);
          if (lVar4 < 0) break;
          FUN_000038e8(local_a0,(undefined1 *)(ulong)*(uint *)(local_98 + 0x30));
          local_8c[0] = 2;
          while (lVar3 = (**(code **)(local_98 + 0x28))
                                   (local_98,local_a0,local_8c,auStack_78,auStack_a4,&local_b8),
                -1 < lVar3) {
            local_b8 = 0;
            local_b0 = (ushort *)0x0;
            lVar4 = (**(code **)(local_98 + 0x18))
                              (local_98,auStack_78,0x15,0,&local_b0,&local_b8,auStack_bc);
            if (-1 < lVar4) {
              lVar3 = FUN_00004108(param_1,local_b0,uVar2);
              if (lVar3 == 0) {
                *param_2 = 0;
                *param_3 = 0;
                lVar4 = (**(code **)(local_98 + 0x18))
                                  (local_98,auStack_78,0x19,0,param_2,param_3,auStack_bc);
                bVar1 = true;
                goto LAB_000175b0;
              }
              (**(code **)(DAT_000d0d18 + 0x48))(local_b0);
              local_b0 = (ushort *)0x0;
            }
          }
          (**(code **)(DAT_000d0d18 + 0x48))(local_a0);
          local_a0 = (undefined8 *)0x0;
        }
      }
      bVar1 = false;
    }
LAB_000175b0:
    if (local_b0 != (ushort *)0x0) {
      (**(code **)(DAT_000d0d18 + 0x48))();
      local_b0 = (ushort *)0x0;
    }
    if (local_a0 != (undefined8 *)0x0) {
      (**(code **)(DAT_000d0d18 + 0x48))();
      local_a0 = (undefined8 *)0x0;
    }
    if (local_80 != 0) {
      (**(code **)(DAT_000d0d18 + 0x48))();
      local_80 = 0;
    }
    lVar3 = -0x7ffffffffffffff2;
    if (bVar1) {
      lVar3 = 0;
    }
    if (-1 < lVar4) {
      lVar4 = lVar3;
    }
  }
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return lVar4;
}


//==== FUNC FUN_00017648 @ 00017648

long FUN_00017648(long param_1)

{
  long lVar1;
  ulong uVar2;
  ulong local_30;
  long local_28;
  
  local_28 = 0;
  if (param_1 == 0) {
    lVar1 = -0x7ffffffffffffffe;
  }
  else {
    lVar1 = (**(code **)(DAT_000d0d18 + 0x138))(2,param_1,0,&local_30,&local_28);
    if (-1 < lVar1) {
      if ((local_30 == 0) || (local_28 != 0)) {
        for (uVar2 = 0; uVar2 < local_30; uVar2 = uVar2 + 1) {
          (**(code **)(DAT_000d0d18 + 0x108))(*(undefined8 *)(local_28 + uVar2 * 8),0,0,1);
        }
        lVar1 = 0;
        if (local_28 != 0) {
          FUN_000034a0();
          lVar1 = 0;
        }
      }
      else {
        lVar1 = -0x7ffffffffffffffd;
      }
    }
  }
  return lVar1;
}


//==== FUNC thunk_FUN_00005150 @ 00017708

undefined8 thunk_FUN_00005150(undefined8 param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_000050d8((uint)param_1);
  uVar2 = FUN_000050d8((uint)((ulong)param_1 >> 0x20));
  return CONCAT44(uVar1,uVar2);
}


//==== FUNC FUN_0001770c @ 0001770c

long FUN_0001770c(ulong param_1)

{
  long lVar1;
  
  if (param_1 == 0) {
    lVar1 = -1;
  }
  else {
    lVar1 = 0;
    for (; (param_1 & 1) == 0; param_1 = FUN_00005114(param_1,1)) {
      lVar1 = lVar1 + 1;
    }
  }
  return lVar1;
}


//==== FUNC FUN_0001774c @ 0001774c

void FUN_0001774c(ulong param_1,uint param_2,int *param_3)

{
  if (param_2 != 0) {
    FUN_00005184(param_1,param_2,param_3);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_0001777c @ 0001777c

bool FUN_0001777c(long *param_1)

{
  bool bVar1;
  long *plVar2;
  ulong uVar3;
  
  if (param_1 == (long *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  plVar2 = (long *)*param_1;
  if (plVar2 == (long *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_1[1] == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (DAT_0002940c == 0) {
    bVar1 = true;
  }
  else {
    uVar3 = 1;
    for (; plVar2 != param_1 && uVar3 < DAT_0002940c; plVar2 = (long *)*plVar2) {
      uVar3 = uVar3 + 1;
    }
    bVar1 = uVar3 < DAT_0002940c;
  }
  return bVar1;
}


//==== FUNC FUN_0001782c @ 0001782c

bool FUN_0001782c(long *param_1,long *param_2)

{
  bool bVar1;
  ulong uVar2;
  long *plVar3;
  
  bVar1 = FUN_0001777c(param_1);
  if (!bVar1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 == (long *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar2 = 0;
  plVar3 = param_1;
  do {
    plVar3 = (long *)*plVar3;
    if ((DAT_0002940c != 0) && (uVar2 = uVar2 + 1, uVar2 == DAT_0002940c)) {
      return plVar3 == param_2;
    }
    if (plVar3 == param_2) {
      return true;
    }
  } while (plVar3 != param_1);
  return false;
}


//==== FUNC FUN_000178e0 @ 000178e0

long * FUN_000178e0(long *param_1,long *param_2)

{
  bool bVar1;
  undefined8 *puVar2;
  
  if (DAT_00029409 == '\0') {
    bVar1 = FUN_0001777c(param_1);
    if (!bVar1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  else {
    bVar1 = FUN_0001782c(param_1,param_2);
    if (bVar1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  *param_2 = (long)param_1;
  puVar2 = (undefined8 *)param_1[1];
  param_2[1] = (long)puVar2;
  *puVar2 = param_2;
  param_1[1] = (long)param_2;
  return param_1;
}


//==== FUNC FUN_00017978 @ 00017978

bool FUN_00017978(long *param_1)

{
  bool bVar1;
  
  bVar1 = FUN_0001777c(param_1);
  if (bVar1) {
    return (long *)*param_1 == param_1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000179c8 @ 000179c8

long FUN_000179c8(long *param_1)

{
  bool bVar1;
  
  bVar1 = FUN_00017978(param_1);
  if (bVar1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  *(long *)(*param_1 + 8) = param_1[1];
  *(long *)param_1[1] = *param_1;
  return *param_1;
}


//==== FUNC FUN_00017a20 @ 00017a20

undefined2 FUN_00017a20(undefined2 *param_1)

{
  if (param_1 != (undefined2 *)0x0) {
    return *param_1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00017a74 @ 00017a74

undefined4 FUN_00017a74(undefined2 *param_1)

{
  undefined2 uVar1;
  undefined2 uVar2;
  
  if (param_1 != (undefined2 *)0x0) {
    uVar1 = FUN_00017a20(param_1);
    uVar2 = FUN_00017a20(param_1 + 1);
    return CONCAT22(uVar2,uVar1);
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00017acc @ 00017acc

undefined8 FUN_00017acc(byte *param_1,long param_2,long *param_3)

{
  undefined8 uVar1;
  undefined1 *puVar2;
  undefined8 uVar3;
  long lVar4;
  ulong uVar5;
  long local_60;
  long lStack_58;
  long local_50;
  long lStack_48;
  
  if (param_1 == (byte *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar5 = (ulong)(DAT_00029410 + 1) << 1;
  puVar2 = (undefined1 *)FUN_000033ec(uVar5);
  if (puVar2 == (undefined1 *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  local_50 = param_3[2];
  lStack_48 = param_3[3];
  local_60 = *param_3;
  lStack_58 = param_3[1];
  uVar3 = FUN_00014acc(puVar2,uVar5,param_1,&local_60);
  lVar4 = (**(code **)(param_2 + 8))(param_2,puVar2);
  uVar1 = 0;
  if (-1 < lVar4) {
    uVar1 = uVar3;
  }
  FUN_000034a0();
  return uVar1;
}


//==== FUNC FUN_00017bd0 @ 00017bd0

void FUN_00017bd0(byte *param_1)

{
  long alStack_460 [128];
  
  if (param_1 != (byte *)0x0) {
    FUN_00017acc(param_1,*(long *)(DAT_000d0d10 + 0x40),alStack_460 + 0x80);
    return;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC thunk_FUN_00027bc0 @ 00017c7c

undefined8 thunk_FUN_00027bc0(void)

{
  undefined8 uVar1;
  
  uVar1 = cntfrq_el0;
  return uVar1;
}


//==== FUNC FUN_00017c80 @ 00017c80

undefined8
FUN_00017c80(undefined8 param_1,undefined8 param_2,undefined4 param_3,undefined4 param_4,
            undefined8 param_5)

{
  long lVar1;
  undefined8 local_48;
  long local_38;
  
  local_48 = 0;
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056218,0,&local_38,param_4);
  if (lVar1 == 0) {
    (**(code **)(local_38 + 0x10))(param_1,param_2,param_3,param_4,param_5,&local_48);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Locate NpaProtocol failed:%r\n");
  }
  return local_48;
}


//==== FUNC FUN_00017d2c @ 00017d2c

void FUN_00017d2c(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  long local_28;
  
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056218,0,&local_28);
  if (lVar1 == 0) {
    (**(code **)(local_28 + 0x28))(param_1,param_2);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Locate NpaProtocol failed:%r\n");
  }
  return;
}


//==== FUNC FUN_00017da8 @ 00017da8

void FUN_00017da8(undefined8 param_1)

{
  long lVar1;
  long local_18;
  
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056218,0,&local_18);
  if (lVar1 == 0) {
    (**(code **)(local_18 + 0x18))(param_1);
  }
  else {
    FUN_00003660(0x80000000,(byte *)"Locate NpaProtocol failed:%r\n");
  }
  return;
}


//==== FUNC FUN_00017e14 @ 00017e14

undefined8 FUN_00017e14(undefined4 param_1,undefined8 param_2)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056228,0,&DAT_000d5900);
  if ((lVar1 == 0) && (DAT_000d5900 != 0)) {
                    /* WARNING: Could not recover jumptable at 0x00017e7c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)(DAT_000d5900 + 8))(param_1,param_2);
    return uVar2;
  }
  FUN_00003660(0x80000000,(byte *)"Failed to get I2C protocol 0x%08x\n");
  return 1;
}


//==== FUNC FUN_00017ea8 @ 00017ea8

undefined8 FUN_00017ea8(void)

{
  undefined8 uVar1;
  
  if (DAT_000d5900 == 0) {
    FUN_00003660(0x80000000,(byte *)"I2C protocol handle is invalid\n");
    return 1;
  }
                    /* WARNING: Could not recover jumptable at 0x00017eb8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d5900 + 0x10))();
  return uVar1;
}


//==== FUNC FUN_00017ee0 @ 00017ee0

undefined8 FUN_00017ee0(void)

{
  undefined8 uVar1;
  
  if (DAT_000d5900 == 0) {
    FUN_00003660(0x80000000,(byte *)"I2C protocol handle is invalid\n");
    return 1;
  }
                    /* WARNING: Could not recover jumptable at 0x00017ef0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d5900 + 0x18))();
  return uVar1;
}


//==== FUNC FUN_00017f18 @ 00017f18

undefined8 FUN_00017f18(void)

{
  undefined8 uVar1;
  
  if (DAT_000d5900 == 0) {
    FUN_00003660(0x80000000,(byte *)"I2C protocol handle is invalid\n");
    return 1;
  }
                    /* WARNING: Could not recover jumptable at 0x00017f28. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(DAT_000d5900 + 0x28))();
  return uVar1;
}


//==== FUNC FUN_00017f50 @ 00017f50

undefined8 FUN_00017f50(void)

{
  return 5;
}


//==== FUNC FUN_00017f58 @ 00017f58

undefined8 FUN_00017f58(void)

{
  return 0;
}


//==== FUNC FUN_00017f60 @ 00017f60

undefined8 FUN_00017f60(void)

{
  return 5;
}


//==== FUNC FUN_00017f68 @ 00017f68

undefined8 FUN_00017f68(void)

{
  return 5;
}


//==== FUNC FUN_00017f70 @ 00017f70

undefined8 FUN_00017f70(void)

{
  return 5;
}


//==== FUNC FUN_00017f78 @ 00017f78

long FUN_00017f78(long param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
  return param_1 + (ulong)uVar1 + (long)param_2;
}


//==== FUNC thunk_FUN_000050d8 @ 00017fa8

uint thunk_FUN_000050d8(uint param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_00005108(param_1);
  uVar2 = FUN_00005108(param_1 >> 0x10);
  return uVar2 & 0xffff | uVar1 << 0x10;
}


//==== FUNC thunk_FUN_00005150 @ 00017fac

undefined8 thunk_FUN_00005150(undefined8 param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_000050d8((uint)param_1);
  uVar2 = FUN_000050d8((uint)((ulong)param_1 >> 0x20));
  return CONCAT44(uVar1,uVar2);
}


//==== FUNC FUN_00017fb0 @ 00017fb0

long FUN_00017fb0(long param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x10));
  return param_1 + (ulong)uVar1 + (long)param_2 * 0x10;
}


//==== FUNC FUN_00017fe0 @ 00017fe0

int FUN_00017fe0(long param_1)

{
  long lVar1;
  int iVar2;
  
  iVar2 = -1;
  do {
    iVar2 = iVar2 + 1;
    lVar1 = FUN_00017fb0(param_1,iVar2);
    lVar1 = thunk_FUN_00005150(*(undefined8 *)(lVar1 + 8));
  } while (lVar1 != 0);
  return iVar2;
}


//==== FUNC FUN_00018020 @ 00018020

ulong FUN_00018020(uint *param_1,uint param_2,ulong *param_3,int param_4)

{
  int iVar1;
  ulong uVar2;
  ulong *puVar3;
  long lVar4;
  uint local_44;
  
  uVar2 = FUN_00018f98(param_1);
  if ((int)uVar2 == 0) {
    local_44 = 0;
    uVar2 = (ulong)param_4;
    for (; -1 < (int)(param_2 | local_44);
        param_2 = FUN_00019224((long)param_1,param_2,(int *)&local_44)) {
      if ((((local_44 == 1) &&
           (puVar3 = (ulong *)FUN_00019030((long)param_1,param_2 + 4,param_4 + 1),
           puVar3 != (ulong *)0x0)) && (iVar1 = FUN_000185bc(puVar3,param_3,param_4), iVar1 == 0))
         && ((*(char *)((long)puVar3 + uVar2) == '\0' ||
             ((lVar4 = FUN_000185d4((ulong)param_3,'@',uVar2), lVar4 == 0 &&
              (*(char *)((long)puVar3 + uVar2) == '@')))))) goto LAB_000180e4;
    }
    if ((int)local_44 < 0) {
      uVar2 = 0xffffffff;
    }
    else {
LAB_000180e4:
      uVar2 = (ulong)param_2;
    }
  }
  return uVar2;
}


//==== FUNC thunk_FUN_000044d8 @ 00018108

ulong thunk_FUN_000044d8(char *param_1)

{
  ulong uVar1;
  
  if (param_1 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = 0;
  while( true ) {
    if (*param_1 == '\0') {
      return uVar1;
    }
    if ((DAT_000293fc != 0) && (DAT_000293fc <= uVar1)) break;
    param_1 = param_1 + 1;
    uVar1 = uVar1 + 1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_0001810c @ 0001810c

ulong FUN_0001810c(uint *param_1,ulong *param_2)

{
  char cVar1;
  ulong uVar2;
  ulong uVar3;
  ulong *puVar4;
  ulong *puVar5;
  ulong *puVar6;
  ulong uVar7;
  
  uVar2 = thunk_FUN_000044d8((char *)param_2);
  uVar3 = FUN_00018f98(param_1);
  uVar7 = uVar3 & 0xffffffff;
  if ((int)uVar3 == 0) {
    if ((char)*param_2 == '/') {
      uVar7 = 0;
      puVar6 = param_2;
    }
    else {
      puVar4 = (ulong *)FUN_00018214((char *)param_2,'/');
      puVar6 = (ulong *)((long)param_2 + uVar2);
      if (puVar4 != (ulong *)0x0) {
        puVar6 = puVar4;
      }
      puVar4 = (ulong *)FUN_0001823c((long)param_1,param_2,(int)puVar6 - (int)param_2);
      if (puVar4 == (ulong *)0x0) {
        return 0xfffffffb;
      }
      uVar7 = FUN_0001810c(param_1,puVar4);
      uVar7 = uVar7 & 0xffffffff;
    }
    do {
      cVar1 = (char)*puVar6;
      if (cVar1 == '\0') {
        return uVar7;
      }
      while (cVar1 == '/') {
        puVar6 = (ulong *)((long)puVar6 + 1);
        cVar1 = *(char *)puVar6;
      }
      if (cVar1 == '\0') {
        return uVar7;
      }
      puVar5 = (ulong *)FUN_00018214((char *)puVar6,'/');
      puVar4 = (ulong *)((long)param_2 + uVar2);
      if (puVar5 != (ulong *)0x0) {
        puVar4 = puVar5;
      }
      uVar3 = FUN_00018020(param_1,(uint)uVar7,puVar6,(int)puVar4 - (int)puVar6);
      uVar7 = uVar3 & 0xffffffff;
      puVar6 = puVar4;
    } while (-1 < (int)uVar3);
  }
  return uVar7;
}


//==== FUNC FUN_00018214 @ 00018214

void FUN_00018214(char *param_1,char param_2)

{
  char local_14 [4];
  
  local_14[1] = 0;
  local_14[0] = param_2;
  FUN_000047f4(param_1,local_14);
  return;
}


//==== FUNC FUN_0001823c @ 0001823c

long FUN_0001823c(long param_1,ulong *param_2,int param_3)

{
  ulong uVar1;
  long lVar2;
  
  uVar1 = FUN_0001810c((uint *)param_1,(ulong *)"/aliases");
  if ((int)(uint)uVar1 < 0) {
    return 0;
  }
  lVar2 = FUN_00018550(param_1,(uint)uVar1,param_2,param_3,(uint *)0x0);
  return lVar2;
}


//==== FUNC FUN_000182a4 @ 000182a4

long FUN_000182a4(long param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
  return param_1 + (ulong)uVar1 + (long)param_2;
}


//==== FUNC FUN_000182d4 @ 000182d4

uint FUN_000182d4(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = FUN_0001919c(param_1,param_2);
  if ((int)uVar1 < 0) {
    return uVar1;
  }
  uVar1 = FUN_00018314(param_1,uVar1);
  return uVar1;
}


//==== FUNC FUN_00018314 @ 00018314

uint FUN_00018314(long param_1,uint param_2)

{
  uint uVar1;
  uint local_24;
  
  while( true ) {
    uVar1 = FUN_0001909c(param_1,param_2,&local_24);
    if (uVar1 == 3) {
      return param_2;
    }
    if (uVar1 == 9) break;
    param_2 = local_24;
    if (uVar1 != 4) {
      return 0xffffffff;
    }
  }
  uVar1 = 0xfffffff5;
  if ((int)local_24 < 0) {
    uVar1 = local_24;
  }
  return uVar1;
}


//==== FUNC FUN_00018388 @ 00018388

uint FUN_00018388(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = FUN_000191e0(param_1,param_2);
  if ((int)uVar1 < 0) {
    return uVar1;
  }
  uVar1 = FUN_00018314(param_1,uVar1);
  return uVar1;
}


//==== FUNC FUN_000183c8 @ 000183c8

long FUN_000183c8(long param_1,uint param_2,uint *param_3)

{
  uint uVar1;
  long lVar2;
  
  uVar1 = FUN_000191e0(param_1,param_2);
  if ((int)uVar1 < 0) {
    if (param_3 == (uint *)0x0) {
      return 0;
    }
    lVar2 = 0;
  }
  else {
    lVar2 = FUN_000182a4(param_1,param_2);
    if (param_3 == (uint *)0x0) {
      return lVar2;
    }
    uVar1 = thunk_FUN_000050d8(*(uint *)(lVar2 + 4));
  }
  *param_3 = uVar1;
  return lVar2;
}


//==== FUNC FUN_00018434 @ 00018434

long FUN_00018434(long param_1,uint param_2,ulong *param_3,int param_4,uint *param_5)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  ulong *puVar4;
  ulong uVar5;
  long lVar6;
  
  uVar1 = FUN_000182d4(param_1,param_2);
  do {
    if ((int)uVar1 < 0) {
LAB_000184d4:
      if (param_5 != (uint *)0x0) {
        *param_5 = uVar1;
      }
      return 0;
    }
    lVar6 = FUN_000183c8(param_1,uVar1,param_5);
    if (lVar6 == 0) {
      uVar1 = 0xfffffff3;
      goto LAB_000184d4;
    }
    uVar2 = thunk_FUN_000050d8(*(uint *)(lVar6 + 8));
    puVar4 = (ulong *)FUN_00017f78(param_1,uVar2);
    uVar5 = thunk_FUN_000044d8((char *)puVar4);
    if ((uVar5 == (long)param_4) && (iVar3 = FUN_000185bc(puVar4,param_3,param_4), iVar3 == 0)) {
      return lVar6;
    }
    uVar1 = FUN_00018388(param_1,uVar1);
  } while( true );
}


//==== FUNC FUN_00018504 @ 00018504

void FUN_00018504(long param_1,uint param_2,ulong *param_3,uint *param_4)

{
  ulong uVar1;
  
  uVar1 = thunk_FUN_000044d8((char *)param_3);
  FUN_00018434(param_1,param_2,param_3,(int)uVar1,param_4);
  return;
}


//==== FUNC FUN_00018550 @ 00018550

long FUN_00018550(long param_1,uint param_2,ulong *param_3,int param_4,uint *param_5)

{
  long lVar1;
  long lVar2;
  
  lVar2 = FUN_00018434(param_1,param_2,param_3,param_4,param_5);
  lVar1 = lVar2 + 0xc;
  if (lVar2 == 0) {
    lVar1 = 0;
  }
  return lVar1;
}


//==== FUNC FUN_00018570 @ 00018570

void FUN_00018570(long param_1,uint param_2,ulong *param_3,uint *param_4)

{
  ulong uVar1;
  
  uVar1 = thunk_FUN_000044d8((char *)param_3);
  FUN_00018550(param_1,param_2,param_3,(int)uVar1,param_4);
  return;
}


//==== FUNC FUN_000185bc @ 000185bc

void FUN_000185bc(ulong *param_1,ulong *param_2,int param_3)

{
  FUN_00027c30(param_1,param_2,(long)param_3);
  return;
}


//==== FUNC FUN_000185d4 @ 000185d4

void FUN_000185d4(ulong param_1,char param_2,ulong param_3)

{
  FUN_00027bc8(param_1,param_3,param_2);
  return;
}


//==== FUNC FUN_000185e4 @ 000185e4

undefined8 FUN_000185e4(uint *param_1)

{
  bool bVar1;
  uint uVar2;
  undefined8 uVar3;
  
  uVar3 = FUN_00018f98(param_1);
  if ((int)uVar3 == 0) {
    uVar2 = thunk_FUN_000050d8(param_1[5]);
    if (uVar2 < 0x11) {
      uVar3 = 0xfffffff6;
    }
    else {
      uVar2 = thunk_FUN_000050d8(param_1[9]);
      bVar1 = FUN_00018b50((long)param_1,0x10,uVar2);
      if (bVar1) {
        uVar3 = 0xfffffff4;
      }
      else {
        uVar2 = thunk_FUN_000050d8(param_1[5]);
        if (0x11 < uVar2) {
          FUN_00018c10((long)param_1,0x11);
        }
        uVar3 = 0;
      }
    }
  }
  return uVar3;
}


//==== FUNC thunk_FUN_000044d8 @ 00018664

ulong thunk_FUN_000044d8(char *param_1)

{
  ulong uVar1;
  
  if (param_1 == (char *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  uVar1 = 0;
  while( true ) {
    if (*param_1 == '\0') {
      return uVar1;
    }
    if ((DAT_000293fc != 0) && (DAT_000293fc <= uVar1)) break;
    param_1 = param_1 + 1;
    uVar1 = uVar1 + 1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00018668 @ 00018668

undefined8 FUN_00018668(long param_1,long param_2,int param_3,int param_4)

{
  uint uVar1;
  undefined8 uVar2;
  
  uVar2 = FUN_00018e1c(param_1,param_2,param_3,param_4);
  if ((int)uVar2 == 0) {
    uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x24));
    FUN_00018c38(param_1,uVar1 + (param_4 - param_3));
    uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
    FUN_00018ee8(param_1,uVar1 + (param_4 - param_3));
    uVar2 = 0;
  }
  return uVar2;
}


//==== FUNC thunk_FUN_0000398c @ 000186cc

void thunk_FUN_0000398c(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  if (param_3 != 0) {
    if (~(ulong)param_1 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (~(ulong)param_2 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_1 != param_2) {
      FUN_00003d6c(param_1,param_2,param_3);
      return;
    }
  }
  return;
}


//==== FUNC FUN_000186d0 @ 000186d0

ulong FUN_000186d0(uint *param_1,uint param_2,ulong *param_3,undefined8 *param_4,uint param_5)

{
  uint uVar1;
  ulong uVar2;
  long lVar3;
  long local_50;
  uint local_44;
  
  uVar2 = FUN_000185e4(param_1);
  if ((int)uVar2 != 0) {
    return uVar2;
  }
  lVar3 = thunk_FUN_00018504((long)param_1,param_2,param_3,&local_44);
  local_50 = lVar3;
  if (lVar3 == 0) {
    uVar2 = (ulong)local_44;
  }
  else {
    uVar2 = FUN_00018668((long)param_1,lVar3 + 0xc,local_44 + 3 & 0xfffffffc,
                         param_5 + 3 & 0xfffffffc);
    if ((int)uVar2 == 0) {
      uVar1 = thunk_FUN_000050d8(param_5);
      *(uint *)(lVar3 + 4) = uVar1;
      goto LAB_0001878c;
    }
  }
  uVar1 = (uint)uVar2;
  lVar3 = local_50;
  if (uVar1 == 0xffffffff) {
    uVar1 = FUN_000187b8((long)param_1,param_2,param_3,param_5,&local_50);
    uVar2 = (ulong)uVar1;
    lVar3 = local_50;
  }
  if (uVar1 != 0) {
    return uVar2;
  }
  local_50 = lVar3;
LAB_0001878c:
  thunk_FUN_0000398c((undefined8 *)(lVar3 + 0xc),param_4,(long)(int)param_5);
  return 0;
}


//==== FUNC FUN_000187b8 @ 000187b8

uint FUN_000187b8(long param_1,uint param_2,ulong *param_3,uint param_4,long *param_5)

{
  ulong *puVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  ulong uVar7;
  ulong *puVar8;
  long lVar9;
  undefined8 uVar10;
  
  uVar3 = FUN_0001919c(param_1,param_2);
  if (-1 < (int)uVar3) {
    uVar4 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
    puVar1 = (ulong *)(param_1 + (ulong)uVar4);
    uVar7 = thunk_FUN_000044d8((char *)param_3);
    uVar4 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
    puVar8 = FUN_000192f4(puVar1,uVar4,param_3);
    if (puVar8 == (ulong *)0x0) {
      iVar2 = (int)uVar7 + 1;
      uVar6 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
      uVar4 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
      uVar5 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
      uVar10 = FUN_00018e1c(param_1,param_1 + (ulong)uVar4 + (ulong)uVar5,0,iVar2);
      uVar4 = (uint)uVar10;
      if (uVar4 == 0) {
        uVar4 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
        FUN_00018f10(param_1,uVar4 + iVar2);
        thunk_FUN_0000398c((undefined8 *)((long)puVar1 + (ulong)uVar6),param_3,(long)iVar2);
        uVar4 = uVar6;
      }
    }
    else {
      uVar4 = (int)puVar8 - (int)puVar1;
    }
    if ((int)uVar4 < 0) {
      uVar3 = uVar4;
    }
    else {
      lVar9 = FUN_00018940(param_1,uVar3);
      *param_5 = lVar9;
      uVar10 = FUN_00018668(param_1,lVar9,0,param_4 + 0xf & 0xfffffffc);
      uVar3 = (uint)uVar10;
      if (uVar3 == 0) {
        uVar6 = thunk_FUN_000050d8(3);
        *(uint *)*param_5 = uVar6;
        uVar4 = thunk_FUN_000050d8(uVar4);
        *(uint *)(*param_5 + 8) = uVar4;
        uVar4 = thunk_FUN_000050d8(param_4);
        *(uint *)(*param_5 + 4) = uVar4;
      }
    }
  }
  return uVar3;
}


//==== FUNC thunk_FUN_00018504 @ 00018938

void thunk_FUN_00018504(long param_1,uint param_2,ulong *param_3,uint *param_4)

{
  ulong uVar1;
  
  uVar1 = thunk_FUN_000044d8((char *)param_3);
  FUN_00018434(param_1,param_2,param_3,(int)uVar1,param_4);
  return;
}


//==== FUNC thunk_FUN_000050d8 @ 0001893c

uint thunk_FUN_000050d8(uint param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_00005108(param_1);
  uVar2 = FUN_00005108(param_1 >> 0x10);
  return uVar2 & 0xffff | uVar1 << 0x10;
}


//==== FUNC FUN_00018940 @ 00018940

long FUN_00018940(long param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
  return param_1 + (ulong)uVar1 + (long)param_2;
}


//==== FUNC FUN_00018970 @ 00018970

ulong FUN_00018970(uint *param_1,uint *param_2,uint param_3)

{
  uint *puVar1;
  int iVar2;
  bool bVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  ulong uVar7;
  ulong uVar8;
  uint *puVar9;
  uint local_44;
  
  uVar4 = thunk_FUN_000050d8(param_1[1]);
  uVar7 = FUN_00018f98(param_1);
  uVar8 = uVar7 & 0xffffffff;
  if ((int)uVar7 == 0) {
    iVar5 = FUN_00017fe0((long)param_1);
    uVar6 = thunk_FUN_000050d8(param_1[5]);
    if (uVar6 < 0x11) {
      uVar7 = 0;
      local_44 = 0;
      do {
        uVar6 = FUN_0001909c((long)param_1,(uint)uVar7,&local_44);
        uVar7 = (ulong)local_44;
      } while (uVar6 != 9);
      if ((int)local_44 < 0) {
        return uVar7;
      }
    }
    else {
      local_44 = thunk_FUN_000050d8(param_1[9]);
    }
    iVar2 = iVar5 * 0x10 + 0x10;
    bVar3 = FUN_00018b50((long)param_1,iVar2,local_44);
    if (bVar3) {
      iVar5 = iVar5 * 0x10 + local_44;
      uVar6 = thunk_FUN_000050d8(param_1[8]);
      iVar5 = iVar5 + uVar6 + 0x38;
      if (iVar5 <= (int)param_3) {
        puVar1 = (uint *)((long)param_1 + (ulong)uVar4);
        puVar9 = param_2;
        if ((puVar1 <= param_2 || (uint *)((long)param_2 + (long)iVar5) <= param_1) ||
           (puVar9 = puVar1,
           (ulong)((long)puVar1 + (long)iVar5) <= (ulong)((long)param_2 + (long)(int)param_3))) {
          FUN_00018c88((long)param_1,(long)puVar9,iVar2,local_44);
          thunk_FUN_0000398c((undefined8 *)param_2,(undefined8 *)puVar9,(long)iVar5);
          uVar4 = thunk_FUN_000050d8(0xd00dfeed);
          *param_2 = uVar4;
          FUN_00018c60((long)param_2,param_3);
          FUN_00018c10((long)param_2,0x11);
          uVar4 = thunk_FUN_000050d8(0x10);
          param_2[6] = uVar4;
          uVar4 = thunk_FUN_000050d8(param_1[7]);
          uVar4 = thunk_FUN_000050d8(uVar4);
          param_2[7] = uVar4;
          return 0;
        }
      }
      uVar8 = 0xfffffffd;
    }
    else {
      uVar7 = FUN_00019368(param_1,(undefined8 *)param_2,param_3);
      uVar8 = uVar7 & 0xffffffff;
      if ((int)uVar7 == 0) {
        FUN_00018c10((long)param_2,0x11);
        FUN_00018c38((long)param_2,local_44);
        FUN_00018c60((long)param_2,param_3);
        uVar8 = 0;
      }
    }
  }
  return uVar8;
}


//==== FUNC FUN_00018b50 @ 00018b50

bool FUN_00018b50(long param_1,int param_2,int param_3)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x10));
  if (0x27 < uVar1) {
    uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
    uVar2 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x10));
    if (uVar2 + param_2 <= uVar1) {
      uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
      uVar2 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
      if (uVar2 + param_3 <= uVar1) {
        uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 4));
        uVar2 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
        uVar3 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
        return uVar1 < uVar3 + uVar2;
      }
    }
  }
  return true;
}


//==== FUNC FUN_00018c10 @ 00018c10

void FUN_00018c10(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 0x14) = uVar1;
  return;
}


//==== FUNC FUN_00018c38 @ 00018c38

void FUN_00018c38(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 0x24) = uVar1;
  return;
}


//==== FUNC FUN_00018c60 @ 00018c60

void FUN_00018c60(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 4) = uVar1;
  return;
}


//==== FUNC FUN_00018c88 @ 00018c88

void FUN_00018c88(long param_1,long param_2,int param_3,uint param_4)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  uVar3 = param_3 + 0x28;
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x10));
  thunk_FUN_0000398c((undefined8 *)(param_2 + 0x28),(undefined8 *)(param_1 + (ulong)uVar1),
                     (long)param_3);
  uVar1 = thunk_FUN_000050d8(0x28);
  *(uint *)(param_2 + 0x10) = uVar1;
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
  thunk_FUN_0000398c((undefined8 *)(param_2 + (int)uVar3),(undefined8 *)(param_1 + (ulong)uVar1),
                     (long)(int)param_4);
  FUN_00018ec0(param_2,uVar3);
  FUN_00018c38(param_2,param_4);
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
  uVar2 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
  thunk_FUN_0000398c((undefined8 *)(param_2 + (int)(uVar3 + param_4)),
                     (undefined8 *)(param_1 + (ulong)uVar1),(ulong)uVar2);
  FUN_00018ee8(param_2,uVar3 + param_4);
  uVar3 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
  FUN_00018f10(param_2,uVar3);
  return;
}


//==== FUNC thunk_FUN_0000398c @ 00018d74

void thunk_FUN_0000398c(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  if (param_3 != 0) {
    if (~(ulong)param_1 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (~(ulong)param_2 < param_3 - 1) {
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    if (param_1 != param_2) {
      FUN_00003d6c(param_1,param_2,param_3);
      return;
    }
  }
  return;
}


//==== FUNC FUN_00018d78 @ 00018d78

undefined8 FUN_00018d78(uint *param_1)

{
  int iVar1;
  uint uVar2;
  undefined8 uVar3;
  
  uVar3 = FUN_000185e4(param_1);
  if ((int)uVar3 == 0) {
    iVar1 = FUN_00017fe0((long)param_1);
    uVar2 = thunk_FUN_000050d8(param_1[9]);
    FUN_00018c88((long)param_1,(long)param_1,iVar1 * 0x10 + 0x10,uVar2);
    uVar2 = FUN_00018de4((long)param_1);
    FUN_00018c60((long)param_1,uVar2);
    uVar3 = 0;
  }
  return uVar3;
}


//==== FUNC FUN_00018de4 @ 00018de4

int FUN_00018de4(long param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0xc));
  uVar2 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x20));
  return uVar2 + uVar1;
}


//==== FUNC FUN_00018e1c @ 00018e1c

undefined8 FUN_00018e1c(long param_1,long param_2,int param_3,int param_4)

{
  undefined8 *puVar1;
  int iVar2;
  uint uVar3;
  undefined8 uVar4;
  
  iVar2 = FUN_00018de4(param_1);
  uVar4 = 0xfffffffc;
  if (-1 < param_3) {
    puVar1 = (undefined8 *)(param_1 + iVar2);
    if ((undefined8 *)(param_2 + param_3) <= puVar1) {
      uVar3 = thunk_FUN_000050d8(*(uint *)(param_1 + 4));
      if (param_1 + (ulong)uVar3 < (ulong)((long)puVar1 + ((long)param_4 - (long)param_3))) {
        uVar4 = 0xfffffffd;
      }
      else {
        thunk_FUN_0000398c((undefined8 *)(param_2 + param_4),(undefined8 *)(param_2 + param_3),
                           (long)puVar1 - (param_3 + param_2));
        uVar4 = 0;
      }
    }
  }
  return uVar4;
}


//==== FUNC FUN_00018ec0 @ 00018ec0

void FUN_00018ec0(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 8) = uVar1;
  return;
}


//==== FUNC FUN_00018ee8 @ 00018ee8

void FUN_00018ee8(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 0xc) = uVar1;
  return;
}


//==== FUNC FUN_00018f10 @ 00018f10

void FUN_00018f10(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(param_2);
  *(uint *)(param_1 + 0x20) = uVar1;
  return;
}


//==== FUNC FUN_00018f38 @ 00018f38

uint FUN_00018f38(long param_1,uint param_2,ulong *param_3,undefined8 *param_4,uint param_5)

{
  undefined8 *puVar1;
  uint local_24;
  
  puVar1 = (undefined8 *)FUN_00018570(param_1,param_2,param_3,&local_24);
  if (puVar1 != (undefined8 *)0x0) {
    if (local_24 == param_5) {
      FUN_0000398c(puVar1,param_4,(long)(int)param_5);
      local_24 = 0;
    }
    else {
      local_24 = 0xfffffffd;
    }
  }
  return local_24;
}


//==== FUNC FUN_00018f98 @ 00018f98

undefined8 FUN_00018f98(uint *param_1)

{
  uint uVar1;
  
  uVar1 = thunk_FUN_000050d8(*param_1);
  if (uVar1 == 0xd00dfeed) {
    uVar1 = thunk_FUN_000050d8(param_1[5]);
    if ((uVar1 < 0x10) || (uVar1 = thunk_FUN_000050d8(param_1[6]), 0x11 < uVar1)) {
      return 0xfffffff6;
    }
  }
  else {
    uVar1 = thunk_FUN_000050d8(*param_1);
    if (uVar1 != 0x2ff20112) {
      return 0xfffffff7;
    }
    uVar1 = thunk_FUN_000050d8(param_1[9]);
    if (uVar1 == 0) {
      return 0xfffffff9;
    }
  }
  return 0;
}


//==== FUNC thunk_FUN_000050d8 @ 0001902c

uint thunk_FUN_000050d8(uint param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = FUN_00005108(param_1);
  uVar2 = FUN_00005108(param_1 >> 0x10);
  return uVar2 & 0xffff | uVar1 << 0x10;
}


//==== FUNC FUN_00019030 @ 00019030

long FUN_00019030(long param_1,uint param_2,uint param_3)

{
  uint uVar1;
  long lVar2;
  
  uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x14));
  if ((uVar1 < 0x11) ||
     ((!CARRY4(param_3,param_2) &&
      (uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 0x24)), param_3 + param_2 <= uVar1)))) {
    uVar1 = thunk_FUN_000050d8(*(uint *)(param_1 + 8));
    lVar2 = param_1 + (ulong)uVar1 + (long)(int)param_2;
  }
  else {
    lVar2 = 0;
  }
  return lVar2;
}


//==== FUNC FUN_0001909c @ 0001909c

uint FUN_0001909c(long param_1,uint param_2,uint *param_3)

{
  uint uVar1;
  uint uVar2;
  uint *puVar3;
  long lVar4;
  char *pcVar5;
  
  *param_3 = 0xfffffff8;
  puVar3 = (uint *)FUN_00019030(param_1,param_2,4);
  if (puVar3 != (uint *)0x0) {
    uVar1 = thunk_FUN_000050d8(*puVar3);
    *param_3 = 0xfffffff5;
    if (8 < uVar1 - 1) {
      return 9;
    }
    uVar2 = param_2 + 4;
    switch(uVar1) {
    case 1:
      do {
        pcVar5 = (char *)FUN_00019030(param_1,uVar2,1);
        if (pcVar5 == (char *)0x0) {
          return 9;
        }
        uVar2 = uVar2 + 1;
      } while (*pcVar5 != '\0');
      break;
    case 2:
    case 4:
    case 9:
      break;
    case 3:
      puVar3 = (uint *)FUN_00019030(param_1,uVar2,4);
      if (puVar3 == (uint *)0x0) {
        return 9;
      }
      uVar2 = thunk_FUN_000050d8(*puVar3);
      uVar2 = param_2 + uVar2 + 0xc;
      break;
    default:
      goto switchD_00019104_caseD_5;
    }
    lVar4 = FUN_00019030(param_1,param_2,uVar2 - param_2);
    if (lVar4 != 0) {
      *param_3 = uVar2 + 3 & 0xfffffffc;
      return uVar1;
    }
  }
switchD_00019104_caseD_5:
  return 9;
}


//==== FUNC FUN_0001919c @ 0001919c

uint FUN_0001919c(long param_1,uint param_2)

{
  uint uVar1;
  uint local_14;
  
  if ((param_2 & 0x80000003) == 0) {
    local_14 = param_2;
    uVar1 = FUN_0001909c(param_1,param_2,&local_14);
    if (uVar1 != 1) {
      local_14 = 0xfffffffc;
    }
  }
  else {
    local_14 = 0xfffffffc;
  }
  return local_14;
}


//==== FUNC FUN_000191e0 @ 000191e0

uint FUN_000191e0(long param_1,uint param_2)

{
  uint uVar1;
  uint local_14;
  
  if ((param_2 & 0x80000003) == 0) {
    local_14 = param_2;
    uVar1 = FUN_0001909c(param_1,param_2,&local_14);
    if (uVar1 != 3) {
      local_14 = 0xfffffffc;
    }
  }
  else {
    local_14 = 0xfffffffc;
  }
  return local_14;
}


//==== FUNC FUN_00019224 @ 00019224

uint FUN_00019224(long param_1,uint param_2,int *param_3)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint local_24;
  
  local_24 = 0;
  if ((-1 < (int)param_2) && (local_24 = FUN_0001919c(param_1,param_2), (int)local_24 < 0)) {
    return local_24;
  }
  do {
    while( true ) {
      uVar2 = local_24;
      uVar3 = FUN_0001909c(param_1,local_24,&local_24);
      if (uVar3 != 2) break;
      if ((param_3 != (int *)0x0) && (iVar1 = *param_3, *param_3 = iVar1 + -1, iVar1 < 1)) {
        return local_24;
      }
    }
    if (uVar3 == 1) {
      if (param_3 == (int *)0x0) {
        return uVar2;
      }
      *param_3 = *param_3 + 1;
      return uVar2;
    }
  } while (uVar3 != 9);
  if ((int)local_24 < 0) {
    if (param_3 != (int *)0x0) {
      return local_24;
    }
    if (local_24 != 0xfffffff8) {
      return local_24;
    }
  }
  return 0xffffffff;
}


//==== FUNC FUN_000192f4 @ 000192f4

ulong * FUN_000192f4(ulong *param_1,int param_2,ulong *param_3)

{
  ulong uVar1;
  long lVar2;
  ulong *puVar3;
  
  uVar1 = FUN_000044d8((char *)param_3);
  uVar1 = (long)((uVar1 << 0x20) + 0x100000000) >> 0x20;
  puVar3 = (ulong *)((long)param_1 + ((long)param_2 - uVar1));
  while( true ) {
    if (puVar3 < param_1) {
      return (ulong *)0x0;
    }
    lVar2 = FUN_00027c30(param_1,param_3,uVar1);
    if ((int)lVar2 == 0) break;
    param_1 = (ulong *)((long)param_1 + 1);
  }
  return param_1;
}


//==== FUNC FUN_00019368 @ 00019368

undefined8 FUN_00019368(uint *param_1,undefined8 *param_2,uint param_3)

{
  uint uVar1;
  undefined8 uVar2;
  
  uVar2 = FUN_00018f98(param_1);
  if ((int)uVar2 == 0) {
    uVar1 = thunk_FUN_000050d8(param_1[1]);
    if (param_3 < uVar1) {
      uVar2 = 0xfffffffd;
    }
    else {
      uVar1 = thunk_FUN_000050d8(param_1[1]);
      FUN_0000398c(param_2,(undefined8 *)param_1,(ulong)uVar1);
      uVar2 = 0;
    }
  }
  return uVar2;
}


//==== FUNC FUN_000193d0 @ 000193d0

undefined8 FUN_000193d0(int *param_1,int *param_2)

{
  undefined8 local_8;
  
  if ((*param_1 == -0x625a1f58) && (param_1[1] == -0x50613b1e)) {
    *param_2 = param_1[2];
    local_8 = 0;
  }
  else {
    local_8 = 0x800000000000000e;
  }
  return local_8;
}


//==== FUNC FUN_00019468 @ 00019468

long FUN_00019468(undefined1 *param_1)

{
  int local_40;
  uint local_3c;
  long local_30 [2];
  undefined1 *local_20;
  long local_18;
  
  local_30[0] = 0;
  local_40 = 0;
  if (param_1 == (undefined1 *)0x0) {
    local_18 = -0x7ffffffffffffffe;
  }
  else {
    local_20 = param_1;
    local_18 = FUN_00019604(local_30,&local_40);
    if (local_18 == 0) {
      if (local_30[0] == 0) {
        local_18 = -0x7ffffffffffffff2;
      }
      else {
        for (local_3c = 0; local_3c < *(uint *)(local_30[0] + 0x10); local_3c = local_3c + 1) {
          if ((*(int *)(local_30[0] + (ulong)local_3c * 0x48 + 0x44) == 1) &&
             (*(int *)(local_30[0] + (ulong)local_3c * 0x48 + 0x3c) == 0xe)) {
            *local_20 = *(undefined1 *)(local_30[0] + (ulong)local_3c * 0x48 + 0x50);
            return 0;
          }
        }
        local_18 = -0x7ffffffffffffff2;
      }
    }
  }
  return local_18;
}


//==== FUNC FUN_00019604 @ 00019604

long FUN_00019604(long *param_1,int *param_2)

{
  long lVar1;
  undefined4 local_34;
  long local_30;
  int *local_28;
  long *local_20;
  long local_18;
  
  local_34 = 0;
  local_28 = param_2;
  local_20 = param_1;
  lVar1 = FUN_00028108(0x192,&local_34);
  *local_20 = lVar1;
  if (*local_20 == 0) {
    FUN_00003660(0x80000000,(byte *)"WARNING: Unable to read memory partition table from SMEM\n");
    local_18 = -0x7ffffffffffffffa;
  }
  else {
    local_30 = FUN_000193d0((int *)*local_20,local_28);
    if (local_30 == 0) {
      if (*local_28 == 0) {
        FUN_00003f9c();
        local_18 = -0x7ffffffffffffffd;
      }
      else {
        local_18 = 0;
      }
    }
    else {
      local_18 = local_30;
    }
  }
  return local_18;
}


//==== FUNC FUN_00019700 @ 00019700

undefined8 FUN_00019700(uint param_1,long param_2)

{
  long lVar1;
  ulong uVar2;
  char *local_b0 [6];
  undefined1 auStack_80 [80];
  
  FUN_000141f0(auStack_80,0,0x50);
  local_b0[1] = "DisplayPrim";
  local_b0[0] = "/pmic/client/disp_prim";
  local_b0[3] = "DisplaySec";
  local_b0[2] = "/pmic/client/disp_sec";
  local_b0[5] = "DisplayExt";
  local_b0[4] = "/pmic/client/disp_ext_dp";
  if (param_1 < 8) {
    if (*(long *)(param_2 + (ulong)param_1 * 8) != 0) {
      return 0;
    }
    uVar2 = (ulong)param_1;
    lVar1 = FUN_00017c80(local_b0[uVar2 * 2],local_b0[uVar2 * 2 + 1],0x40,0,0);
    *(long *)(param_2 + uVar2 * 8) = lVar1;
    if (lVar1 != 0) {
      return 0;
    }
    FUN_00003660(0x80000000,
                 (byte *)"DisplayDxe: Failed to retrieve NPA Display Handle for Display ID %x.\n");
  }
  else {
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: Unsupported Display ID for power init.\n");
  }
  return 5;
}


//==== FUNC FUN_0001980c @ 0001980c

ulong FUN_0001980c(int param_1,int param_2,uint *param_3)

{
  uint uVar1;
  bool bVar2;
  int iVar3;
  long lVar4;
  long lVar5;
  ulong uVar6;
  char *pcVar7;
  undefined8 uVar8;
  undefined8 *puVar9;
  uint uVar10;
  ulong uVar11;
  uint *puVar12;
  byte *pbVar13;
  uint *puVar14;
  int iVar15;
  undefined1 *puVar16;
  uint local_9c;
  uint local_98;
  undefined4 uStack_94;
  byte local_8c [4];
  undefined8 local_88;
  uint local_80;
  undefined4 local_70;
  long local_68;
  
  local_68 = DAT_00056000;
  if ((DAT_000d5908 & 1) == 0) {
    FUN_00010d04(&DAT_000d5948,0x50);
    FUN_00010d04(&DAT_000d5998,0x78);
    FUN_00010d04(&DAT_000d5928,0x20);
    DAT_000d5908 = 1;
  }
  iVar3 = param_2;
  if (((DAT_000d5970 == 1) && (param_2 - 1U < 8)) &&
     (iVar3 = 0xc, (0xcbU >> (ulong)(param_2 - 1U & 0x1f) & 1) == 0)) {
    iVar3 = param_2;
  }
  if (DAT_000d5948 == 0) {
    lVar4 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056198,0,&local_88);
    if ((lVar4 == 0) &&
       (lVar4 = (**(code **)(CONCAT44(local_88._4_4_,(uint)local_88) + 8))
                          (CONCAT44(local_88._4_4_,(uint)local_88),&DAT_000d5950), lVar4 == 0)) {
      iVar15 = 0;
    }
    else {
      iVar15 = 5;
    }
    if (DAT_000d5950 == 0) {
      DAT_000d5950 = 0x10;
    }
    lVar4 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_000561a8,0,&local_98);
    if (lVar4 == 0) {
      lVar4 = (**(code **)(CONCAT44(uStack_94,local_98) + 0x18))
                        (CONCAT44(uStack_94,local_98),&DAT_000d5960);
      lVar5 = (**(code **)(CONCAT44(uStack_94,local_98) + 0x30))
                        (CONCAT44(uStack_94,local_98),&DAT_000d5964);
      if (((lVar5 == 0) && (iVar15 == 0)) && (lVar4 == 0)) {
        local_88._0_4_ = 0;
        DAT_000d5948 = 1;
        uVar8 = FUN_000110c8(L"DISPLAYID",(undefined4 *)&local_88);
        if (((int)uVar8 == 0) && ((uint)local_88 != 0)) {
          DAT_000d5978 = (uint)local_88;
        }
      }
    }
  }
  uVar6 = 0;
  switch(iVar3) {
  case 0:
    if (param_3 == (uint *)0x0) goto switchD_00019978_default;
    if (param_1 == 2) {
      if (DAT_00029420 == 1) {
        uVar8 = FUN_0001ace4();
        uVar6 = 0;
        *(undefined8 *)param_3 = uVar8;
        param_3[2] = 1;
        param_3[3] = 0;
        goto switchD_00019978_caseD_3;
      }
    }
    else if (param_1 == 0) {
      if ((DAT_000d5920 == 1) && (uVar8 = FUN_0001be30(), (int)uVar8 == 0)) {
        local_9c = 0;
        bVar2 = false;
        puVar14 = &DAT_000ce6a0;
        for (uVar6 = 0; uVar6 < 3; uVar6 = uVar6 + 1) {
          puVar12 = puVar14 + -0xe;
          local_98 = 8;
          uVar1 = *puVar14 & 1;
          if (local_9c != uVar1) {
            iVar3 = FUN_0001bdcc(uVar1);
            if (iVar3 != 0) {
              FUN_00003660(0x80000000,(byte *)"Display: DSIDriver_ConfigClockLane failed\n");
            }
            local_9c = uVar1;
          }
          FUN_0001bd50(puVar14[-6]);
          FUN_00010d04(local_8c,3);
          lVar4 = 0;
          pbVar13 = local_8c;
          for (; (lVar4 < 3 && (((char)*puVar12 != '\0' || (*(char *)((long)puVar12 + 1) != '\0'))))
              ; puVar12 = (uint *)((long)puVar12 + 10)) {
            uVar1 = 1;
            do {
              uVar10 = uVar1;
              FUN_00010d04(&local_88,(ulong)local_98);
              local_98 = 8;
              uVar11 = FUN_0001aee8((char)puVar14[-0x10],puVar12,2,&local_88,&local_98);
              if (puVar14[-0xf] <= uVar10) break;
              uVar1 = uVar10 + 1;
            } while (((int)uVar11 != 0) || (local_98 == 0));
            bVar2 = false;
            if ((puVar14[-0xf] < uVar10) || (local_98 == 0)) goto LAB_00019d48;
            lVar5 = FUN_00027c30(&local_88,(ulong *)((long)puVar12 + 2),(ulong)local_98);
            if (lVar5 != 0) {
              bVar2 = false;
              goto LAB_00019d48;
            }
            lVar4 = lVar4 + 1;
            bVar2 = true;
            *pbVar13 = (byte)local_88;
            pbVar13 = pbVar13 + 1;
          }
          if (bVar2) {
            DAT_000d5940 = puVar14[-1];
            uVar1 = (uint)local_8c[0] << 0x10 | (uint)local_8c[1] << 8 | (uint)local_8c[2];
            FUN_0001b290();
            DAT_000d5938 = uVar1;
            DAT_000d5968 = uVar1;
            uVar8 = FUN_0001a36c(0xd5928);
            if ((int)uVar8 != 0) {
              FUN_00003660(0x80000000,(byte *)"DisplayDxe: FindPanelIndex: No Panel Id=%d found\n");
            }
            goto LAB_0001a2d4;
          }
LAB_00019d48:
          puVar14 = puVar14 + 0x12;
        }
        FUN_0001b290();
      }
LAB_0001a2d4:
      uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenBitDepth");
      *(bool *)(param_3 + 0x11) = (int)uVar6 == 0;
      uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"FrameRate");
      param_3[0x12] = (uint)uVar6;
      uVar8 = FUN_0001a3b4((long *)&DAT_000d5928);
      if ((int)uVar8 != 0) {
        uVar6 = 0;
        param_3[2] = 0xa60;
        *(char **)param_3 =
             "<!-- fibo_pengyue: add CM546B1 lcd function xml config from pengyue for mantis 0064083 2020-12-02 start --> \n<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<!-- 29 80 04 00 01 02 03\n29 84 04 04 07 05 08\n29 88 04 09 0A 0E 0F\n29 8C 04 0B 0C 0D 10\n29 90 04 16 17 11 12\n29 94 04 13 14 15 1B\n29 98 04 18 19 1A 06 -->\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 02 00 00 00\n29 68 01 02 00 00 00\n29 6C 01 02 00 00 00\n29 70 01 02 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00..." /* TRUNCATED STRING LITERAL */
        ;
        goto switchD_00019978_caseD_3;
      }
      uVar6 = 0x20;
      puVar9 = (undefined8 *)&DAT_000d5928;
      goto LAB_00019adc;
    }
    break;
  case 1:
    if (param_1 == 2) {
      uVar6 = 0;
      if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
        uVar6 = FUN_0001acf8(2,0xd5998);
      }
      goto switchD_00019978_caseD_3;
    }
    if (param_1 == 0) {
      uVar6 = 0;
      if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
        uVar11 = (ulong)DAT_000d5944;
        if (*(code **)(&DAT_000cdf30 + uVar11 * 0x40) == (code *)0x0) {
          uVar6 = 0;
        }
        else {
          uVar6 = (**(code **)(&DAT_000cdf30 + uVar11 * 0x40))(0,&DAT_000d5998);
          uVar11 = (ulong)DAT_000d5944;
        }
        if (*(code **)(&DAT_000cdf48 + uVar11 * 0x40) != (code *)0x0) {
          uVar6 = (**(code **)(&DAT_000cdf48 + uVar11 * 0x40))(0,&DAT_000d5998,1);
        }
      }
      goto switchD_00019978_caseD_3;
    }
    break;
  case 2:
    if (param_1 == 2) {
      uVar6 = 0;
      if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
        uVar6 = FUN_0001ae80(2,0xd5998);
      }
      goto switchD_00019978_caseD_3;
    }
    if (param_1 == 0) {
      uVar6 = 0;
      if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
        uVar11 = (ulong)DAT_000d5944;
        if (*(code **)(&DAT_000cdf38 + uVar11 * 0x40) == (code *)0x0) {
          uVar6 = 0;
        }
        else {
          uVar6 = (**(code **)(&DAT_000cdf38 + uVar11 * 0x40))(0,&DAT_000d5998);
          uVar11 = (ulong)DAT_000d5944;
        }
        if (*(code **)(&DAT_000cdf48 + uVar11 * 0x40) != (code *)0x0) {
          uVar6 = (**(code **)(&DAT_000cdf48 + uVar11 * 0x40))(0,&DAT_000d5998,0);
        }
        DAT_000d5a08 = 0;
      }
      goto switchD_00019978_caseD_3;
    }
    break;
  case 3:
  case 0xc:
    goto switchD_00019978_caseD_3;
  case 4:
    if (param_3 == (uint *)0x0) goto switchD_00019978_default;
    if (param_1 == 2) {
LAB_00019edc:
      uVar6 = 3;
      goto switchD_00019978_caseD_3;
    }
    if (param_1 == 0) {
      uVar6 = 0;
      if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
        if (DAT_000d5a08 == 0) {
          if (*(code **)(&DAT_000cdf50 + (ulong)DAT_000d5944 * 0x40) == (code *)0x0) {
            uVar6 = 0;
          }
          else {
            uVar6 = (**(code **)(&DAT_000cdf50 + (ulong)DAT_000d5944 * 0x40))(0,&DAT_000d5998);
          }
          DAT_000d5a08 = 1;
        }
        else {
          uVar6 = 0;
        }
        if (*(code **)(&DAT_000cdf58 + (ulong)DAT_000d5944 * 0x40) != (code *)0x0) {
          uVar6 = (**(code **)(&DAT_000cdf58 + (ulong)DAT_000d5944 * 0x40))(0,param_3);
        }
      }
      goto switchD_00019978_caseD_3;
    }
    break;
  case 5:
    if (param_3 == (uint *)0x0) goto switchD_00019978_default;
    puVar9 = &DAT_000d5948;
    uVar6 = 0x50;
LAB_00019adc:
    thunk_FUN_0000398c((undefined8 *)param_3,puVar9,uVar6);
    break;
  case 6:
    if ((DAT_000d5910 & 1) == 0) {
      pcVar7 = FUN_000123c8();
      if (pcVar7 == (char *)0x0) {
LAB_00019f54:
        if (DAT_000d5970 != 1) {
LAB_0001a0fc:
          if ((DAT_000d5950 < 0x23) && ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) != 0)) {
            if (((int)DAT_000d5978 < 0) && ((DAT_000d5978 & 0x7fffffff) < 3)) {
              puVar16 = &DAT_000ce660 + (ulong)(DAT_000d5978 & 0x7fffffff) * 0x48;
              FUN_00003660(0x80000000,
                           (byte *)"DisplayDxe: Panel override enabled (Index: %d ID:0x%x)\n");
            }
            else if (DAT_000d5958 == 3) {
              puVar16 = (undefined1 *)0xce6a8;
            }
            else {
              puVar16 = &DAT_000ce660;
              DAT_000d5920 = 1;
            }
            DAT_000d5940 = *(uint *)(puVar16 + 0x3c);
            DAT_000d5938 = (uint)CONCAT11(puVar16[0x14],puVar16[0x1e]);
            DAT_000d5968 = DAT_000d5938;
            goto LAB_0001a1a8;
          }
        }
        DAT_000d5940 = 0;
      }
      else if ((*(uint *)(pcVar7 + 0xd8) & 0x480) == 0) {
        if (*(long *)(pcVar7 + 0x40) == 0) {
          uVar6 = FUN_000044d8(pcVar7);
          if ((int)uVar6 == 0) {
            DAT_000d5970 = 0;
            goto LAB_0001a0fc;
          }
          DAT_000d5940 = 0;
          DAT_000d5970 = 1;
        }
        else {
          uVar1 = *(uint *)(*(long *)(pcVar7 + 0x40) + 0x40);
          if (uVar1 == 0) goto LAB_00019f54;
          lVar4 = 9;
          puVar14 = &DAT_0005121c;
          do {
            lVar4 = lVar4 + -1;
            if (lVar4 < 0) goto LAB_00019f54;
            uVar10 = *puVar14;
            puVar14 = puVar14 + -0x38;
          } while (uVar1 != uVar10);
          if ((*(uint *)(pcVar7 + 0xd8) >> 7 & 1) == 0) {
            pcVar7 = "DisplayDxe: Panel override <%a>\n";
          }
          else {
            pcVar7 = "DisplayDxe: Panel override <%a> in skip mode\n";
            DAT_000d5970 = 1;
          }
          DAT_000d5940 = uVar1;
          FUN_00003660(0x80000000,(byte *)pcVar7);
        }
      }
      else {
        DAT_000d5970 = 1;
      }
LAB_0001a1a8:
      DAT_000d5910 = 1;
      uVar8 = FUN_0001a36c(0xd5928);
      if ((int)uVar8 != 0) {
        FUN_00003660(0x80000000,(byte *)"DisplayDxe: FindPanelIndex: No Panel Id=%d found\n");
      }
    }
    if (param_3 == (uint *)0x0) goto switchD_00019978_default;
    if (DAT_000d5970 == 1) {
      uVar6 = 0;
      param_3[10] = 1;
      param_3[0xb] = 0;
      goto switchD_00019978_caseD_3;
    }
    if (((DAT_000d5950 | 0x10) != 0x10) && (*(long *)(param_3 + 0xe) != 1 && DAT_00029418 != '\x01')
       ) {
      uVar6 = 0;
      DAT_000d5970 = 0;
      param_3[10] = 0;
      param_3[0xb] = 0;
      goto switchD_00019978_caseD_3;
    }
    param_3[10] = 1;
    param_3[0xb] = 0;
    DAT_000d5970 = 1;
    DAT_000d5980 = *(long *)(param_3 + 0xe);
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: SW renderer mode enabled!\n");
    break;
  case 7:
    if (param_3 == (uint *)0x0) goto switchD_00019978_default;
    DAT_000d5a04 = *param_3;
    if (DAT_000d5a04 == 0) {
      DAT_000d5a04 = 0x5a;
      *param_3 = 0x5a;
    }
    if (param_1 == 2) goto LAB_00019edc;
    if (param_1 == 0) {
      uVar6 = 0;
      if ((0x22 < DAT_000d5950) || ((1L << ((ulong)DAT_000d5950 & 0x3f) & 0x400000902U) == 0))
      goto switchD_00019978_caseD_3;
      if (*(code **)(&DAT_000cdf40 + (ulong)DAT_000d5944 * 0x40) != (code *)0x0) {
        uVar6 = (**(code **)(&DAT_000cdf40 + (ulong)DAT_000d5944 * 0x40))(param_3);
        goto switchD_00019978_caseD_3;
      }
    }
    break;
  case 8:
    if ((param_3 == (uint *)0x0) || (*(long *)(param_3 + 2) == 0)) goto switchD_00019978_default;
    if (*param_3 == 0) {
      lVar4 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_88);
      if (lVar4 != 0) {
        uVar6 = 4;
        goto switchD_00019978_caseD_3;
      }
      for (uVar6 = 0; (uint)uVar6 < param_3[4]; uVar6 = (ulong)((uint)uVar6 + 1)) {
        uVar1 = *(uint *)(*(long *)(param_3 + 2) + uVar6 * 4);
        if (uVar1 < 0x3ff) {
          uVar10 = param_3[5];
          lVar4 = (**(code **)(CONCAT44(local_88._4_4_,(uint)local_88) + 8))
                            ((uVar1 & 0x3ff) << 4 | 0x20004000,1);
          if (lVar4 != 0) {
            FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
          }
          lVar4 = (**(code **)(CONCAT44(local_88._4_4_,(uint)local_88) + 0x20))
                            ((*(uint *)(*(long *)(param_3 + 2) + uVar6 * 4) & 0x3ff) << 4 |
                             0x20004000,uVar10 != 0);
          if (lVar4 != 0) {
            FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error configuring TLMM GPIO%d\n");
          }
        }
      }
    }
    break;
  case 9:
    if (param_3 != (uint *)0x0) {
      puVar12 = &DAT_00050b1c;
      puVar14 = param_3;
      for (lVar4 = 0; puVar14 = puVar14 + 1, lVar4 != 8; lVar4 = lVar4 + 1) {
        *puVar14 = *puVar12;
        puVar12 = puVar12 + 0x38;
      }
      uVar6 = 0;
      *param_3 = 8;
      goto switchD_00019978_caseD_3;
    }
  default:
switchD_00019978_default:
    uVar6 = 2;
    goto switchD_00019978_caseD_3;
  case 10:
    if (param_3 != (uint *)0x0) {
      uVar6 = 0;
      *(char **)param_3 = "truly_td4330_fhd_cmd";
      goto switchD_00019978_caseD_3;
    }
    goto switchD_00019978_default;
  case 0xb:
    if (param_3 != (uint *)0x0) {
      lVar4 = 9;
      puVar14 = &DAT_0005121c;
      do {
        lVar4 = lVar4 + -1;
        if (lVar4 < 0) goto LAB_0001a23c;
        puVar12 = puVar14 + -0x38;
        uVar1 = *puVar14;
        puVar14 = puVar12;
      } while (*param_3 != uVar1);
      uVar11 = 0;
      if (param_3[1] - 1 < 3) {
        uVar11 = (ulong)(param_3[1] - 1);
      }
      uVar6 = 0;
      param_3[2] = puVar12[uVar11 + 0x5d];
      goto switchD_00019978_caseD_3;
    }
    goto switchD_00019978_default;
  case 0xd:
    if (param_3 != (uint *)0x0) {
      if (*param_3 < 3) {
        FUN_00010d04(&local_88,0x20);
        local_70 = (&DAT_000ce69c)[(ulong)*param_3 * 0x12];
        uVar8 = FUN_0001a36c((long)&local_88);
        if ((int)uVar8 != 0) {
          FUN_00003660(0x80000000,
                       (byte *)"DisplayDxe: GETPANELXMLINFO: FindPanelIndex: No Panel Id=%d found\n"
                      );
        }
        uVar8 = FUN_0001a3b4(&local_88);
        if ((int)uVar8 == 0) {
          *(ulong *)(param_3 + 2) = CONCAT44(local_88._4_4_,(uint)local_88);
        }
        else {
          local_80 = 0xa60;
          *(char **)(param_3 + 2) =
               "<!-- fibo_pengyue: add CM546B1 lcd function xml config from pengyue for mantis 0064083 2020-12-02 start --> \n<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <HorizontalActive>1024</HorizontalActive>\n <HorizontalFrontPorch>145</HorizontalFrontPorch>\n <HorizontalBackPorch>80</HorizontalBackPorch>\n <HorizontalSyncPulse>10</HorizontalSyncPulse>\n <HorizontalSyncSkew>0</HorizontalSyncSkew>\n <HorizontalLeftBorder>0</HorizontalLeftBorder>\n <HorizontalRightBorder>0</HorizontalRightBorder>\n <VerticalActive>768</VerticalActive>\n <VerticalFrontPorch>8</VerticalFrontPorch>\n <VerticalBackPorch>21</VerticalBackPorch>\n <VerticalSyncPulse>4</VerticalSyncPulse>\n <VerticalSyncSkew>0</VerticalSyncSkew>\n <VerticalTopBorder>0</VerticalTopBorder>\n <VerticalBottomBorder>0</VerticalBottomBorder>\n</Group>\n<Group id=\"Display Interface\">\n <InterfaceType>8</InterfaceType>\n <InterfaceColorFormat>3</InterfaceColorFormat>\n</Group>\n<Group id=\"DSI Interface\">\n <DSIChannelId>1</DSIChannelId>\n <DSIVirtualId>0</DSIVirtualId>\n <DSIColorFormat>36</DSIColorFormat>\n <DSITrafficMode>0</DSITrafficMode>\n <DSILanes>4</DSILanes>\n <DSILowPowerModeInBLLPEOF>True</DSILowPowerModeInBLLPEOF>\n <DSILowPowerModeInBLLP>True</DSILowPowerModeInBLLP>\n <DSIRefreshRate>0x3C0000</DSIRefreshRate>\n <DSIDynamicRefreshRates>0x3B0000 0x3B4000 0x3B8000 0x3BC000 0x3C0000</DSIDynamicRefreshRates>\n <DSICmdSwapInterface>False</DSICmdSwapInterface>\n <DSICmdUsingTrigger>False</DSICmdUsingTrigger>\n <DSIClockHSForceRequest>1</DSIClockHSForceRequest>\n <DSIControllerMapping>\n  00\n </DSIControllerMapping>\n</Group>\n\n<!-- 29 80 04 00 01 02 03\n29 84 04 04 07 05 08\n29 88 04 09 0A 0E 0F\n29 8C 04 0B 0C 0D 10\n29 90 04 16 17 11 12\n29 94 04 13 14 15 1B\n29 98 04 18 19 1A 06 -->\n<DSIInitSequence>\n29 3C 01 05 00 03 00\n29 14 01 03 00 00 00\n29 64 01 02 00 00 00\n29 68 01 02 00 00 00\n29 6C 01 02 00 00 00\n29 70 01 02 00 00 00\n29 34 01 1F 00 00 00\n29 10 02 1F 00 00 00\n29 04 01 01 00..." /* TRUNCATED STRING LITERAL */
          ;
        }
        uVar6 = 0;
        param_3[4] = local_80;
      }
      else {
        uVar6 = 5;
      }
      goto switchD_00019978_caseD_3;
    }
    goto switchD_00019978_default;
  }
LAB_0001a23c:
  uVar6 = 0;
switchD_00019978_caseD_3:
  if (DAT_00056000 != local_68) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar6;
}


//==== FUNC FUN_0001a36c @ 0001a36c

undefined8 FUN_0001a36c(long param_1)

{
  int *piVar1;
  uint uVar2;
  
  uVar2 = 0;
  piVar1 = &DAT_000cdf20;
  while( true ) {
    if (0x1c < uVar2) {
      return 4;
    }
    if (*piVar1 == *(int *)(param_1 + 0x18)) break;
    piVar1 = piVar1 + 0x10;
    uVar2 = uVar2 + 1;
  }
  *(uint *)(param_1 + 0x1c) = uVar2;
  return 0;
}


//==== FUNC FUN_0001a3b4 @ 0001a3b4

undefined8 FUN_0001a3b4(long *param_1)

{
  long lVar1;
  undefined8 uVar2;
  long local_28;
  uint local_18;
  undefined4 local_14;
  
  local_14 = 0;
  local_28 = 0;
  local_18 = 0;
  if (((param_1 == (long *)0x0) || (0x1c < *(uint *)((long)param_1 + 0x1c))) ||
     (*(byte **)(&DAT_000cdf28 + (ulong)*(uint *)((long)param_1 + 0x1c) * 0x40) == (byte *)0x0)) {
    uVar2 = 4;
  }
  else {
    lVar1 = FUN_00011728(*(byte **)(&DAT_000cdf28 + (ulong)*(uint *)((long)param_1 + 0x1c) * 0x40),
                         &local_28,&local_18,&local_14,0);
    uVar2 = 5;
    if ((lVar1 == 0) && (local_28 != 0)) {
      FUN_00008460(param_1);
      if (*param_1 == 0) {
        uVar2 = 0;
        *param_1 = local_28;
        *(undefined4 *)(param_1 + 1) = local_14;
      }
      else {
        uVar2 = 0;
      }
    }
  }
  return uVar2;
}


//==== FUNC FUN_0001a7d8 @ 0001a7d8

void FUN_0001a7d8(long param_1,uint *param_2,undefined4 param_3,undefined4 param_4,
                 undefined4 param_5)

{
  (**(code **)(param_1 + 0x20))((*param_2 & 0x3ff) << 4 | 0x20064000,param_3);
  FUN_00010d68(param_2[2]);
  (**(code **)(param_1 + 0x20))((*param_2 & 0x3ff) << 4 | 0x20064000,param_4);
  FUN_00010d68(param_2[3]);
                    /* WARNING: Could not recover jumptable at 0x0001a868. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 0x20))((*param_2 & 0x3ff) << 4 | 0x200e4000,param_5);
  return;
}


//==== FUNC FUN_0001a99c @ 0001a99c

undefined8 FUN_0001a99c(uint param_1,long param_2,long param_3)

{
  int iVar1;
  long lVar2;
  long lVar3;
  char *pcVar4;
  uint uVar5;
  long local_50 [3];
  char local_34 [4];
  
  local_50[2] = 0;
  local_50[0] = 0;
  local_50[1] = 0;
  lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056238,0,local_50 + 2);
  if (lVar2 == 0) {
    lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056278,0,local_50 + 1);
    if (lVar2 == 0) {
      lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056268,0,local_50);
      if (lVar2 == 0) {
        iVar1 = *(int *)(param_2 + (ulong)param_1 * 4 + 0x48);
        if (param_3 == 1) {
          if (iVar1 != 1) {
            return 0;
          }
          lVar2 = (**(code **)(local_50[0] + 0x30))(1,0x157c,0xffffea84,1);
          if (lVar2 != 0) {
            FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error to enable LCDB\n");
          }
          lVar2 = (**(code **)(local_50[0] + 0x18))(1,0,1);
          if (lVar2 != 0) {
            FUN_00003660(0x80000000,(byte *)"DisplayDxe: Error to enable LCDB\n");
          }
          lVar2 = local_50[0];
          uVar5 = 0;
          while( true ) {
            if (0x18 < uVar5) {
              return 0;
            }
            lVar3 = (**(code **)(lVar2 + 0x28))(1,local_34);
            if (lVar3 != 0) break;
            if (local_34[0] == '\x01') {
              return 0;
            }
            FUN_00010d3c(1);
            uVar5 = uVar5 + 1;
          }
          pcVar4 = "DisplayDxe: LCDB VregOK() failed\n";
        }
        else {
          if (iVar1 != 1) {
            return 0;
          }
          lVar2 = (**(code **)(local_50[0] + 0x18))(1,0,0);
          if (lVar2 == 0) {
            return 0;
          }
          pcVar4 = "DisplayDxe: Error to disable LCDB\n";
        }
      }
      else {
        pcVar4 = "DisplayDxe: Locate PMIC LCDB Protocol failed!\n";
      }
    }
    else {
      pcVar4 = "DisplayDxe: Locate PMIC AB Protocol failed!\n";
    }
  }
  else {
    pcVar4 = "DisplayDxe: Locate PMIC IBB Protocol failed!\n";
  }
  FUN_00003660(0x80000000,(byte *)pcVar4);
  return 0;
}


//==== FUNC FUN_0001ace4 @ 0001ace4

ulong FUN_0001ace4(void)

{
  return (ulong)(DAT_00029420 != 1);
}


//==== FUNC FUN_0001acf8 @ 0001acf8

ulong FUN_0001acf8(uint param_1,long param_2)

{
  ulong uVar1;
  long lVar2;
  ulong uVar3;
  long local_28;
  
  local_28 = 0;
  uVar1 = FUN_00019700(param_1,param_2);
  uVar3 = uVar1 & 0xffffffff;
  if ((int)uVar1 == 0) {
    lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_28);
    if (lVar2 == 0) {
      FUN_00017d2c(*(undefined8 *)(param_2 + (ulong)param_1 * 8),2);
      if (DAT_00029420 == 1) {
        FUN_00017d2c(*(undefined8 *)(param_2 + (ulong)param_1 * 8),2);
        lVar2 = (**(code **)(local_28 + 8))(0x200042b1,1);
        if (lVar2 == 0) {
          uVar3 = 0;
        }
        else {
          FUN_00003660(0x80000000,(byte *)"DP: failed to configure USB_DP_OE_N GPIO as output \n");
          uVar3 = 5;
        }
        lVar2 = (**(code **)(local_28 + 0x20))(0x200042b1,0);
        if (lVar2 != 0) {
          FUN_00003660(0x80000000,(byte *)"DP: failed to drive USB_DP_OE_N GPIO \n");
          uVar3 = 5;
        }
        lVar2 = (**(code **)(local_28 + 8))(0x200fc330,1);
        if (lVar2 != 0) {
          FUN_00003660(0x80000000,
                       (byte *)"DP: failed to configure USB_EURO_SEL_DC GPIO as output \n");
          uVar3 = 5;
        }
        lVar2 = (**(code **)(local_28 + 0x20))(0x200fc330,0);
        if (lVar2 != 0) {
          FUN_00003660(0x80000000,(byte *)"DP: failed to drive USB_EURO_SEL_DC GPIO \n");
          uVar3 = 5;
        }
      }
      else {
        uVar3 = 0;
      }
    }
    else {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: Locate TLMM protocol failed!\n");
      uVar3 = 4;
    }
  }
  else {
    FUN_00003660(0x80000000,
                 (byte *)
                 "DisplayDxe: Failed to initialize handle for External (HDMI) display NPA node.\n");
  }
  return uVar3;
}


//==== FUNC FUN_0001ae80 @ 0001ae80

undefined8 FUN_0001ae80(ulong param_1,long param_2)

{
  long lVar1;
  char *pcVar2;
  undefined8 local_18;
  
  local_18 = 0;
  if (*(long *)(param_2 + (param_1 & 0xffffffff) * 8) == 0) {
    pcVar2 = "DisplayDxe: NULL Handle for HDMI NPA node.\n";
  }
  else {
    lVar1 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056258,0,&local_18);
    if (lVar1 == 0) {
      return 0;
    }
    pcVar2 = "DisplayDxe: Locate TLMM protocol failed!\n";
  }
  FUN_00003660(0x80000000,(byte *)pcVar2);
  return 4;
}


//==== FUNC FUN_0001aee8 @ 0001aee8

ulong FUN_0001aee8(undefined1 param_1,undefined8 param_2,undefined4 param_3,undefined8 param_4,
                  uint *param_5)

{
  ulong uVar1;
  int local_c8 [4];
  undefined8 local_b8;
  undefined4 local_a8;
  undefined1 *local_a0;
  undefined1 local_98;
  int local_88 [4];
  undefined1 local_78;
  undefined4 local_74;
  undefined8 local_70;
  uint local_68;
  undefined8 local_60;
  uint local_58;
  undefined1 local_34;
  undefined1 local_33;
  
  FUN_00010d04(local_c8,0x40);
  FUN_00010d04(local_88,0x48);
  local_68 = *param_5;
  if (9 < local_68) {
    local_68 = 10;
  }
  if ((DAT_000d1aa0 >> 3 & 1) != 0) {
    local_34 = (undefined1)local_68;
    local_33 = 0;
    local_c8[0] = 0;
    local_b8 = 0;
    local_a0 = &local_34;
    local_98 = 0x37;
    local_a8 = 2;
    uVar1 = FUN_0001c640(DAT_000d5a28,local_c8);
    if ((int)uVar1 != 0) {
      FUN_0001096c(1,(byte *)"DisplayDxe: Failed to send max return size packet!\n");
    }
  }
  local_88[0] = 0;
  local_58 = 0;
  local_78 = param_1;
  local_74 = param_3;
  local_70 = param_2;
  local_60 = param_4;
  uVar1 = FUN_0001c6e4(DAT_000d5a28,local_88);
  if ((int)uVar1 == 0) {
    *param_5 = local_58;
  }
  else {
    uVar1 = 5;
  }
  return uVar1;
}


//==== FUNC FUN_0001aff8 @ 0001aff8

ulong FUN_0001aff8(char param_1,undefined8 param_2,undefined4 param_3)

{
  ulong uVar1;
  int local_70 [2];
  ulong local_68;
  undefined8 uStack_60;
  undefined4 local_50;
  undefined8 local_48;
  char local_40;
  
  FUN_00010d04(local_70,0x40);
  local_70[0] = 0;
  local_50 = 2;
  if (param_1 != '\x15') {
    local_50 = param_3;
  }
  local_68 = (ulong)(DAT_000d16f0 != 0);
  uStack_60 = 0;
  local_48 = param_2;
  local_40 = param_1;
  uVar1 = FUN_0001c640(DAT_000d5a28,local_70);
  if ((int)uVar1 != 0) {
    FUN_0001096c(0,(byte *)
                   "DisplayDxe: DSIDriver_Write: DSI_Display_ClientWrite failed! DSI Status: 0x%x\n"
                );
    uVar1 = 5;
  }
  return uVar1;
}


//==== FUNC FUN_0001b0a4 @ 0001b0a4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong FUN_0001b0a4(long param_1)

{
  byte bVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  long lVar4;
  undefined8 uVar5;
  ulong uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  ulong uVar9;
  uint local_e0 [2];
  undefined8 local_d8;
  undefined8 local_d0;
  undefined8 local_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 local_b0;
  long local_a8;
  long lStack_a0;
  undefined4 local_90;
  undefined4 local_88;
  undefined8 local_80;
  undefined4 local_78;
  undefined4 uStack_74;
  undefined4 local_70;
  undefined8 local_68;
  
  lVar4 = DAT_000d5a40;
  if ((*(byte *)(param_1 + 0x5b1) >> 2 & 1) == 0) {
    if ((DAT_000d5a40 == 0) &&
       (lVar4 = thunk_FUN_0000c35c(IMAGE_DOS_HEADER_00000000.e_program + 0x3c0), lVar4 == 0)) {
      FUN_0001096c(2,(byte *)"DixplayDxe: MDP_OSAL_CALLOC failed\n");
      return 4;
    }
    uVar7 = 2;
  }
  else {
    uVar7 = 0;
  }
  uVar3 = _UNK_00052108;
  uVar2 = _DAT_00052100;
  DAT_000d5a38 = 1;
  if (*(int *)(param_1 + 0x524) == 3) {
    DAT_000d5a38 = 2;
    DAT_000d5a10 = 1;
  }
  uVar9 = 0;
  while( true ) {
    if (DAT_000d5a38 <= (uint)uVar9) {
      if (*(long *)(param_1 + 0x598) == 0) {
        uVar9 = 0;
      }
      else {
        uVar6 = FUN_000276d8(param_1 + 0x580);
        uVar9 = uVar6 & 0xffffffff;
        if ((int)uVar6 != 0) {
          FUN_0001096c(0,(byte *)"DixplayDxe: I2CDriver_Init() failed eStatus=%d \n");
        }
      }
      return uVar9;
    }
    bVar1 = *(byte *)(param_1 + uVar9 + 0x520);
    if (1 < bVar1) break;
    uVar8 = 1;
    if (bVar1 != 0) {
      uVar8 = 2;
    }
    uVar5 = FUN_00013940(uVar8,0);
    if ((int)uVar5 != 0) {
      FUN_0001096c(2,(byte *)"DixplayDxe: DSIDriver_Init(MDP_CLOCKTYPE_DSI%d) failed\n");
    }
    FUN_00010d04(local_e0,0x80);
    local_e0[0] = (uint)bVar1;
    local_d8 = DAT_000d5a10;
    local_b0 = *(undefined8 *)(param_1 + 0x1e0);
    local_68 = *(undefined8 *)(param_1 + 0x1e8);
    local_80 = *(undefined8 *)(param_1 + 0x398);
    local_c8 = uVar3;
    local_78 = *(undefined4 *)(param_1 + 0x538);
    local_d0 = uVar2;
    uStack_74 = *(undefined4 *)(param_1 + 0x534);
    local_c0 = 0;
    uStack_b8 = 0;
    local_70 = *(undefined4 *)(param_1 + 0x530);
    local_90 = 0x400;
    local_a8 = lVar4;
    lStack_a0 = lVar4;
    local_88 = uVar7;
    uVar5 = FUN_0001c4c4(local_e0,&DAT_000d5a18 + uVar9);
    if ((int)uVar5 != 0) {
      return 5;
    }
    uVar9 = (ulong)((uint)uVar9 + 1);
  }
  FUN_0001096c(2,(byte *)"DixplayDxe: Invalid DSI Device ID %d\n");
  return 5;
}


//==== FUNC FUN_0001b290 @ 0001b290

void FUN_0001b290(void)

{
  int iVar1;
  undefined8 uVar2;
  uint uVar3;
  ulong uVar4;
  uint local_38;
  uint local_34;
  
  if (DAT_000d5a38 == 0) {
    DAT_000d5a38 = 1;
  }
  uVar4 = 0;
  do {
    if (1 < uVar4) {
LAB_0001b340:
      uVar3 = 0;
      while( true ) {
        if (DAT_000d5a38 <= uVar3) {
          return;
        }
        iVar1 = FUN_0001c528((uint)(&DAT_000d5a18)[uVar3],0);
        if (iVar1 != 0) break;
        uVar3 = uVar3 + 1;
      }
      FUN_0001096c(2,(byte *)"DixplayDxe: DSI_Device_Close() failed on device%d\n");
      return;
    }
    FUN_0001cf30((&DAT_000d5a28)[uVar4],&local_34,&local_38);
    if (local_38 != 0) {
      uVar2 = thunk_FUN_0001d4d0((&DAT_000d5a28)[uVar4]);
      if ((int)uVar2 != 0) {
        FUN_0001096c(2,(byte *)"DixplayDxe: DSI_Display_Close() failed on device%d\n");
        goto LAB_0001b340;
      }
      iVar1 = 1;
      if (local_34 != 0) {
        iVar1 = 2;
      }
      uVar2 = FUN_00013d60(iVar1);
      if ((int)uVar2 != 0) {
        FUN_0001096c(2,(byte *)"DixplayDxe: DSIDriver_Close(MDP_CLOCKTYPE_DSI%d) failed\n");
      }
    }
    uVar4 = uVar4 + 1;
  } while( true );
}


//==== FUNC FUN_0001b394 @ 0001b394

undefined4 FUN_0001b394(uint *param_1)

{
  uint uVar1;
  uint uVar2;
  char cVar3;
  int iVar4;
  undefined4 uVar5;
  int iVar6;
  undefined8 uVar7;
  long lVar8;
  undefined4 *puVar9;
  long lVar10;
  uint uVar11;
  ulong uVar12;
  float fVar13;
  uint local_730 [188];
  uint local_440 [4];
  int local_430;
  uint local_42c;
  int local_428;
  uint local_424;
  uint local_420;
  uint local_41c;
  undefined8 local_418;
  uint local_410;
  uint local_408;
  uint local_404;
  undefined8 local_400;
  uint local_3f8;
  uint local_3f4;
  int local_3f0;
  undefined8 auStack_3e8 [57];
  uint auStack_220 [4];
  undefined8 local_210;
  undefined8 local_208;
  undefined4 local_200;
  uint local_1e8;
  undefined4 local_1e0;
  int local_1dc;
  undefined4 local_1d8;
  undefined4 local_1d4;
  long local_1d0;
  undefined8 local_1c8;
  uint local_1c0;
  uint local_1bc;
  uint local_1b8;
  uint local_1b4;
  uint local_1b0;
  uint local_1ac;
  uint local_1a8;
  uint local_1a4;
  undefined4 local_1a0;
  undefined4 local_19c;
  undefined4 local_198;
  undefined8 local_190;
  undefined8 local_188;
  undefined8 local_180;
  undefined8 local_178;
  undefined8 local_170;
  undefined8 local_168;
  undefined4 local_160;
  uint local_15c;
  undefined4 local_158;
  undefined4 local_154;
  long local_150;
  undefined8 local_148;
  uint local_140;
  undefined8 local_138;
  uint local_130;
  undefined8 local_128;
  uint local_120;
  undefined8 local_118;
  uint local_110;
  undefined8 local_108;
  uint local_100;
  undefined8 local_f8;
  uint local_f0;
  undefined8 local_e8;
  uint local_e0;
  undefined8 local_d8;
  uint local_d0;
  undefined8 local_c8;
  uint local_c0;
  undefined8 local_b8;
  uint local_b0;
  undefined8 local_a8;
  uint local_a0;
  undefined8 local_98;
  uint local_90;
  undefined8 local_88;
  uint local_80;
  uint local_74;
  
  uVar12 = 0;
  while( true ) {
    if (DAT_000d5a38 <= (uint)uVar12) {
      uVar11 = param_1[0x80];
      if (uVar11 == 1) {
        FUN_00010d04(local_730,0x2f0);
        local_730[0] = 3;
        for (uVar12 = 0; (uint)uVar12 < DAT_000d5a38; uVar12 = (ulong)((uint)uVar12 + 1)) {
          cVar3 = FUN_0001c770((&DAT_000d5a28)[uVar12],0xe,local_730);
          if (cVar3 != '\0') {
            FUN_0001096c(1,(byte *)"DisplayDxe: Clock lane failed to enter HS pre-init\n");
          }
        }
      }
      if (*(long *)(param_1 + 0xc6) == 0) {
        uVar5 = FUN_0001ba30(0xd5a10,*(uint **)(param_1 + 0x150),param_1);
        if ((char)param_1[0x158] != '\0') {
          uVar5 = FUN_0001ba30(0xd5a10,*(uint **)(param_1 + 0x156),param_1);
        }
        if ((*(long *)(param_1 + 0xe8) == 1) && ((*(byte *)((long)param_1 + 0x5b3) >> 2 & 1) == 0))
        {
          FUN_0001bcdc(param_1,3);
        }
      }
      else {
        uVar5 = 0;
      }
      if ((*(long *)(param_1 + 0x166) != 0) &&
         (iVar6 = FUN_000278c4((long)(param_1 + 0x160),0), iVar6 != 0)) {
        FUN_0001096c(1,(byte *)"DisplayDxe: Failed to send I2C command \n");
      }
      if (uVar11 == 2) {
        FUN_00010d04(local_730,0x2f0);
        local_730[0] = 3;
        for (uVar12 = 0; (uint)uVar12 < DAT_000d5a38; uVar12 = (ulong)((uint)uVar12 + 1)) {
          cVar3 = FUN_0001c770((&DAT_000d5a28)[uVar12],0xe,local_730);
          if (cVar3 != '\0') {
            FUN_0001096c(1,(byte *)"DisplayDxe: Clock lane failed to enter HS post-init\n");
          }
        }
      }
      return uVar5;
    }
    FUN_00010d04(local_440,0x3d0);
    local_440[0] = param_1[0x72];
    local_440[1] = param_1[0x73];
    local_440[2] = param_1[0x74];
    local_424 = param_1[0x75];
    local_400 = *(undefined8 *)(param_1 + 0x7a);
    local_41c = param_1[0x71];
    local_420 = param_1[0x159] << 0x10;
    if (param_1[0x159] < 0x1e) {
      local_420 = param_1[0x60];
    }
    local_408 = param_1[0x14a];
    local_418 = *(undefined8 *)(param_1 + 0x82);
    local_410 = param_1[0xb7];
    local_404 = param_1[0x14b];
    thunk_FUN_0000398c(auStack_3e8,(undefined8 *)(param_1 + 0x61),0x40);
    if (7 < param_1[0x76]) {
      param_1[0x76] = 0;
      FUN_0001096c(2,(byte *)
                     "DixplayDxe: DSIDriver_SetMode() Incorrect Lane remap parameter, defalting to 0\n"
                  );
    }
    puVar9 = &DAT_000526dc;
    lVar10 = 0x88;
    for (lVar8 = 0; lVar8 != 4; lVar8 = lVar8 + 1) {
      if (lVar10 - 0x88U < (ulong)param_1[0x75]) {
        uVar11 = puVar9[(ulong)param_1[0x76] * 5];
      }
      else {
        uVar11 = 0;
      }
      local_440[lVar10] = uVar11;
      lVar10 = lVar10 + 1;
      puVar9 = puVar9 + 1;
    }
    if ((param_1[0xd] | 2) == 10) {
      local_1a4 = param_1[0x19];
      local_1ac = param_1[0x17];
      local_1a8 = param_1[0x18];
      local_1bc = param_1[0x11];
      local_1b8 = param_1[0x12];
      local_1b4 = param_1[0x13];
      local_1b0 = param_1[0x14];
      local_1c0 = param_1[0xb8];
      local_42c = param_1[0x1a] + param_1[0x10] + param_1[0x1b];
      local_428 = local_1a8 + local_1ac + local_1a4;
      local_430 = local_1b8 + local_1bc + local_1b4;
      local_440[3] = param_1[0x15] + param_1[0xf] + param_1[0x16];
      local_1c8 = 1;
      local_188 = *(undefined8 *)(param_1 + 0xbc);
      local_1a0 = 0;
      local_19c = 0;
      local_198 = 0;
      local_190 = *(undefined8 *)(param_1 + 0xba);
      local_178 = *(undefined8 *)(param_1 + 0xc0);
      local_180 = *(undefined8 *)(param_1 + 0xbe);
      local_168 = *(undefined8 *)(param_1 + 0xc4);
      local_170 = *(undefined8 *)(param_1 + 0xc2);
      if ((*(long *)(param_1 + 0xe8) != 0) && (uVar11 = param_1[0xee], uVar11 != 0)) {
        uVar2 = 0;
        if (uVar11 != 0) {
          uVar2 = local_440[3] / uVar11;
        }
        local_160 = 0;
        local_15c = param_1[0x10c];
        local_154 = 0;
        local_158 = 0;
        local_440[3] = uVar2;
        local_150 = *(long *)(param_1 + 0xe8);
      }
    }
    else {
      local_430 = param_1[0x12] + param_1[0x11] + param_1[0x13];
      local_428 = param_1[0x18] + param_1[0x17] + param_1[0x19];
      uVar11 = param_1[0xf];
      local_42c = param_1[0x10];
      local_1e8 = param_1[0xcf];
      uVar2 = uVar11 >> (DAT_000d5a10 == 1);
      if (*(long *)(param_1 + 0xe8) == 0) {
        local_3f0 = uVar2 * 3 + 1;
        local_440[3] = uVar11;
        local_3f8 = local_42c;
        local_3f4 = uVar2;
      }
      else {
        uVar1 = param_1[0xee];
        if (uVar1 == 0) {
          param_1[0xee] = 1;
          return 2;
        }
        local_440[3] = 0;
        if (uVar1 != 0) {
          local_440[3] = uVar11 / uVar1;
        }
        local_1e0 = 0;
        local_1d4 = 0;
        local_1d8 = 0;
        local_1d0 = *(long *)(param_1 + 0xe8);
        iVar6 = FUN_000207d4((float)(param_1[0xf1] * param_1[0xef]) * 0.125);
        fVar13 = (float)NEON_ucvtf(param_1[0xef]);
        iVar4 = FUN_000207d4((float)uVar2 / fVar13);
        local_3f8 = param_1[0x10];
        local_3f4 = FUN_000207d4((float)(uint)(iVar4 * iVar6) / 3.0);
        local_3f0 = param_1[0x10c] + 1;
        local_1dc = iVar6;
      }
    }
    local_148 = *(undefined8 *)(param_1 + 0x84);
    local_140 = param_1[0x86];
    local_138 = *(undefined8 *)(param_1 + 0x88);
    local_130 = param_1[0x8a];
    local_128 = *(undefined8 *)(param_1 + 0x8c);
    local_120 = param_1[0x8e];
    local_118 = *(undefined8 *)(param_1 + 0x90);
    local_110 = param_1[0x92];
    local_108 = *(undefined8 *)(param_1 + 0x94);
    local_100 = param_1[0x96];
    local_f8 = *(undefined8 *)(param_1 + 0x98);
    local_f0 = param_1[0x9a];
    local_e8 = *(undefined8 *)(param_1 + 0x9c);
    local_e0 = param_1[0x9e];
    local_d8 = *(undefined8 *)(param_1 + 0xa0);
    local_d0 = param_1[0xa2];
    local_c8 = *(undefined8 *)(param_1 + 0xa4);
    local_c0 = param_1[0xa6];
    local_b8 = *(undefined8 *)(param_1 + 0xa8);
    local_b0 = param_1[0xaa];
    local_a8 = *(undefined8 *)(param_1 + 0xac);
    local_a0 = param_1[0xae];
    local_98 = *(undefined8 *)(param_1 + 0xb0);
    local_90 = param_1[0xb2];
    local_88 = *(undefined8 *)(param_1 + 0xb4);
    local_80 = param_1[0xb6];
    if (DAT_000d5a10 == 1) {
      local_440[3] = local_440[3] >> 1;
    }
    local_74 = (uint)(DAT_000d5a10 == 1);
    local_200 = 0;
    local_210 = 1;
    local_208 = 0x300000000;
    uVar7 = FUN_0001c54c((&DAT_000d5a18)[uVar12],local_440,&DAT_000d5a28 + uVar12);
    if (((int)uVar7 != 0) ||
       (uVar7 = thunk_FUN_0001db0c((uint)(&DAT_000d5a18)[uVar12]), (int)uVar7 != 0)) break;
    if ((*(byte *)((long)param_1 + 0x5b3) & 1) == 0) {
      FUN_00010d04(local_730,0x2f0);
      local_730[0] = 1;
      cVar3 = FUN_0001c770((&DAT_000d5a28)[uVar12],0x16,local_730);
      if (cVar3 != '\0') {
        FUN_0001096c(1,(byte *)"DisplayDxe: Set DSI Scratch Register 1\n");
      }
    }
    uVar12 = (ulong)((uint)uVar12 + 1);
  }
  return 5;
}


//==== FUNC FUN_0001ba30 @ 0001ba30

undefined4 FUN_0001ba30(long param_1,uint *param_2,uint *param_3)

{
  char *pcVar1;
  char cVar2;
  byte bVar3;
  bool bVar4;
  undefined8 uVar5;
  ulong uVar6;
  uint uVar7;
  undefined4 uVar8;
  int iVar9;
  undefined4 uVar10;
  byte local_3a0 [752];
  uint local_b0;
  undefined4 local_ac;
  uint local_a0 [2];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  int local_80;
  byte *local_78;
  char local_70;
  
  uVar8 = 2;
  if ((param_1 != 0) && (param_3 != (uint *)0x0)) {
    if (param_2 == (uint *)0x0) {
      uVar8 = 0;
    }
    else {
      FUN_00010a48(&local_b0,param_2);
      *(int *)(((ulong)&local_b0 | 4) + 4) = (int)((ulong)(param_2 + 1) >> 0x20);
      local_ac = SUB84(param_2 + 1,0);
      FUN_00010d04(local_a0,0x40);
      bVar4 = false;
      local_a0[0] = param_3[0x73];
      uVar8 = 0;
      local_98 = 0;
      uStack_90 = 0;
      local_88 = 0;
      while (local_b0 != 0) {
        pcVar1 = (char *)CONCAT44(*(undefined4 *)(((ulong)&local_b0 | 4) + 4),local_ac);
        cVar2 = *pcVar1;
        if (cVar2 == -2) {
          if (local_b0 == 4) {
            uVar7 = (uint)(byte)pcVar1[1] << 0x10 | (uint)(byte)pcVar1[2] << 8 |
                    (uint)(byte)pcVar1[3];
          }
          else {
            uVar7 = 0;
          }
          FUN_0000f5dc(param_3,uVar7,1);
          if (param_3[0xd] == 9) {
            iVar9 = 0;
            for (uVar6 = 0; (uint)uVar6 < *(uint *)(param_1 + 0x28);
                uVar6 = (ulong)((uint)uVar6 + 1)) {
              uVar7 = iVar9 * 5;
              uVar10 = uVar8;
              do {
                FUN_00010d3c(5);
                FUN_00010d04(local_3a0,0x2f0);
                uVar5 = FUN_0001cc6c(*(undefined8 *)(param_1 + uVar6 * 8 + 0x18),0xf,
                                     (uint *)local_3a0);
                uVar8 = 5;
                if (((int)uVar5 == 0) && (uVar8 = uVar10, (local_3a0[0] >> 2 & 1) == 0)) break;
                iVar9 = iVar9 + 1;
                uVar7 = uVar7 + 5;
                uVar10 = uVar8;
              } while (uVar7 < 0x29);
            }
          }
          bVar4 = true;
        }
        else if (cVar2 == -1) {
          FUN_00010d3c((uint)(byte)pcVar1[1]);
        }
        else if (cVar2 == -3) {
          bVar3 = pcVar1[1];
          DAT_000ce738 = bVar3 & 3;
          if ((bVar3 & 3) == 0) {
            DAT_000ce738 = 1;
          }
        }
        else {
          local_80 = local_b0 - 1;
          local_78 = (byte *)(pcVar1 + 1);
          local_70 = cVar2;
          for (uVar7 = 0; uVar7 < *(uint *)(param_1 + 0x28); uVar7 = uVar7 + 1) {
            if (((1 << (ulong)(uVar7 & 0x1f) & (uint)DAT_000ce738) != 0) &&
               (uVar6 = FUN_0001c640(*(ulong *)(param_1 + (ulong)uVar7 * 8 + 0x18),(int *)local_a0),
               (int)uVar6 != 0)) {
              FUN_0001096c(1,(byte *)"DisplayDxe: Packet transmission failed CMD:%d Length:%d\n");
              break;
            }
          }
        }
        param_2 = (uint *)((long)param_2 + (ulong)(local_b0 + 4 & 0xff));
        FUN_00010a48(&local_b0,param_2);
        *(int *)(((ulong)&local_b0 | 4) + 4) = (int)((ulong)(param_2 + 1) >> 0x20);
        local_ac = SUB84(param_2 + 1,0);
      }
      if (bVar4) {
        FUN_0000f5dc(param_3,0,0);
      }
    }
  }
  return uVar8;
}


//==== FUNC FUN_0001bcdc @ 0001bcdc

undefined4 FUN_0001bcdc(uint *param_1,undefined4 param_2)

{
  undefined4 uVar1;
  uint *puVar2;
  undefined1 *puVar3;
  
  switch(param_2) {
  case 0:
    puVar2 = *(uint **)(param_1 + 0x150);
    break;
  case 1:
    puVar2 = *(uint **)(param_1 + 0x152);
    break;
  default:
    return 3;
  case 3:
    puVar3 = *(undefined1 **)(param_1 + 0x154);
    *puVar3 = 0x81;
    puVar3[1] = 0;
    puVar3[2] = 0;
    puVar3[3] = 0;
    puVar3[4] = 10;
    puVar2 = *(uint **)(param_1 + 0x154);
    break;
  case 4:
    puVar2 = *(uint **)(param_1 + 0x156);
  }
  uVar1 = FUN_0001ba30(0xd5a10,puVar2,param_1);
  return uVar1;
}


//==== FUNC FUN_0001bd50 @ 0001bd50

undefined4 FUN_0001bd50(uint param_1)

{
  char cVar1;
  undefined4 uVar2;
  uint auStack_310 [188];
  
  if (param_1 < 8) {
    FUN_00010d04(auStack_310,0x2f0);
    thunk_FUN_0000398c((undefined8 *)auStack_310,(undefined8 *)(&DAT_000526dc + (ulong)param_1 * 5),
                       0x14);
    cVar1 = FUN_0001c770(DAT_000d5a18,0x15,auStack_310);
    uVar2 = 0;
    if (cVar1 != '\0') {
      uVar2 = 5;
    }
  }
  else {
    uVar2 = 2;
  }
  return uVar2;
}


//==== FUNC FUN_0001bdcc @ 0001bdcc

undefined4 FUN_0001bdcc(uint param_1)

{
  char cVar1;
  undefined4 uVar2;
  uint local_310 [188];
  
  FUN_00010d04(local_310,0x2f0);
  local_310[0] = 4 - (param_1 & 1);
  cVar1 = FUN_0001c770(DAT_000d5a18,0xe,local_310);
  uVar2 = 0;
  if (cVar1 != '\0') {
    uVar2 = 5;
  }
  return uVar2;
}


//==== FUNC FUN_0001be30 @ 0001be30

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_0001be30(void)

{
  long lVar1;
  undefined8 uVar2;
  ulong uVar3;
  undefined4 *puVar4;
  undefined4 *puVar5;
  undefined1 auStack_600 [240];
  uint local_510 [4];
  undefined8 local_500;
  undefined8 local_4f8;
  undefined8 uStack_4f0;
  undefined8 local_4e8;
  undefined8 local_4e0;
  long lStack_4d8;
  undefined4 local_4d0;
  undefined4 local_4c0;
  uint local_4b8;
  undefined8 local_4b0;
  uint local_490 [7];
  undefined4 local_474;
  undefined4 local_46c;
  undefined4 auStack_270 [4];
  undefined8 local_260;
  undefined4 local_258;
  undefined4 local_254;
  undefined4 local_250;
  undefined4 local_c4;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined4 local_b0;
  long local_38;
  
  lVar1 = DAT_000d5a40;
  local_38 = DAT_00056000;
  FUN_0001432c((long)auStack_600,0x5277c,0xf0);
  if ((lVar1 == 0) &&
     (lVar1 = thunk_FUN_0000c35c(IMAGE_DOS_HEADER_00000000.e_program + 0x3c0), lVar1 == 0)) {
    FUN_0001096c(2,(byte *)"DixplayDxe: UncachedAllocateZeroPool failed\n");
    uVar2 = 4;
  }
  else {
    uVar2 = FUN_00013940(1,(long)auStack_600);
    if ((int)uVar2 == 0) {
      FUN_00010d04(local_510,0x80);
      local_510[0] = 0;
      local_4e0 = 0;
      local_4d0 = (undefined4)lVar1;
      local_4e8 = 0;
      local_4b8 = local_4b8 | 2;
      local_4f8 = _UNK_00052118;
      uStack_4f0 = 0;
      local_500 = _DAT_00052110;
      local_4c0 = 0x400;
      local_4b0 = 1;
      lStack_4d8 = lVar1;
      uVar2 = FUN_0001c4c4(local_510,(ulong *)&DAT_000d5a18);
      if ((int)uVar2 == 0) {
        FUN_00010d04(&local_c0,0x88);
        local_b0 = 10000;
        uStack_b8 = _UNK_00052128;
        local_c0 = _DAT_00052120;
        uVar3 = FUN_0001980c(0,7,(uint *)&local_c0);
        if ((int)uVar3 != 0) {
          FUN_0001096c(2,(byte *)
                         "DixplayDxe: MDPPlatformConfigure(MDPPLATFORM_CONFIG_RESETPANEL) failed\n")
          ;
        }
        FUN_00010d04(local_490,0x3d0);
        local_490[0] = 1;
        local_490[1] = 0;
        local_490[2] = 0x24;
        local_474 = 4;
        puVar4 = auStack_270;
        puVar5 = &DAT_000526dc;
        for (lVar1 = 0; lVar1 != 4; lVar1 = lVar1 + 1) {
          *puVar4 = *puVar5;
          puVar4 = puVar4 + 1;
          puVar5 = puVar5 + 1;
        }
        local_258 = 0;
        local_250 = 0;
        local_260 = 1;
        local_254 = 3;
        local_c4 = 1;
        local_46c = 110000000;
        uVar2 = FUN_0001c54c(DAT_000d5a18,local_490,&DAT_000d5a28);
        if (((int)uVar2 == 0) && (uVar2 = thunk_FUN_0001db0c((uint)DAT_000d5a18), (int)uVar2 == 0))
        goto LAB_0001bff0;
      }
      uVar2 = 5;
    }
  }
LAB_0001bff0:
  if (DAT_00056000 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_0001c01c @ 0001c01c

undefined8 FUN_0001c01c(uint param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  uint auStack_320 [54];
  undefined8 auStack_248 [67];
  
  uVar1 = 2;
  if ((param_1 < 2) && (param_2 != (undefined8 *)0x0)) {
    FUN_00010d04(auStack_320,0x2f0);
    uVar1 = FUN_0001cc6c((&DAT_000d5a28)[param_1],0x17,auStack_320);
    if ((int)uVar1 == 0) {
      FUN_0001e2bc(param_2,auStack_248,0x144);
      uVar1 = 0;
    }
    else {
      uVar1 = 5;
    }
  }
  return uVar1;
}


//==== FUNC FUN_0001c0a8 @ 0001c0a8

undefined8 FUN_0001c0a8(undefined8 *param_1,uint param_2)

{
  undefined8 uVar1;
  
  uVar1 = 2;
  if ((param_1 != (undefined8 *)0x0) && (param_2 != 0)) {
    if (0xf < param_2) {
      param_2 = 0x10;
    }
    FUN_0001e2bc((undefined8 *)&DAT_000d167c,param_1,(ulong)(param_2 << 2));
    uVar1 = 0;
  }
  return uVar1;
}


//==== FUNC FUN_0001c0f4 @ 0001c0f4

undefined8 FUN_0001c0f4(undefined8 *param_1,int *param_2)

{
  undefined8 uVar1;
  uint uVar2;
  int *piVar3;
  long lVar4;
  undefined8 uVar5;
  ulong uVar6;
  uint local_198 [3];
  undefined8 auStack_18c [39];
  
  if ((param_1 == (undefined8 *)0x0) || (param_2 == (int *)0x0)) {
    FUN_0001096c(1,(byte *)"DSIDriver_CalibratePLL no valid pllcodes buffer provided\n");
    uVar5 = 0;
  }
  else {
    uVar2 = 0xffffffff;
    for (piVar3 = &DAT_000d167c; (uVar2 + 1 < 0x10 && (*piVar3 != 0)); piVar3 = piVar3 + 1) {
      uVar2 = uVar2 + 1;
    }
    if (uVar2 < 0x10) {
      FUN_0001b394(&DAT_000d14f8);
      uVar5 = 5;
      for (lVar4 = 0; lVar4 != 2; lVar4 = lVar4 + 1) {
        FUN_0001e2b4(local_198,0x144);
        uVar1 = FUN_0001c01c((uint)lVar4,(undefined8 *)local_198);
        if (((int)uVar1 == 0) && (local_198[0] != 0)) {
          *param_2 = local_198[0] * 0xc;
          for (uVar6 = 0; (uint)uVar6 < local_198[0]; uVar6 = (ulong)((uint)uVar6 + 1)) {
            FUN_0001e2bc(param_1,(undefined8 *)((long)auStack_18c + uVar6 * 0x14),0xc);
            param_1 = (undefined8 *)((long)param_1 + 0xc);
          }
          uVar5 = 0;
        }
        param_2 = param_2 + 1;
      }
    }
    else {
      FUN_0001096c(1,(byte *)"DSIDriver_CalibratePLL dynamic refresh frequency number is invalid\n")
      ;
      uVar5 = 5;
    }
  }
  return uVar5;
}


//==== FUNC FUN_0001c240 @ 0001c240

undefined4 FUN_0001c240(uint *param_1)

{
  int iVar1;
  undefined4 uVar2;
  ulong uVar3;
  char *pcVar4;
  uint local_b0;
  uint local_ac;
  uint local_a8;
  uint local_a4;
  uint local_a0;
  uint uStack_9c;
  long local_28;
  
  local_28 = DAT_00056000;
  FUN_00010d04(&local_b0,0x88);
  uVar3 = FUN_0001b0a4((long)param_1);
  if ((int)uVar3 == 0) {
    local_b0 = param_1[0x16e];
    local_ac = param_1[0x15a];
    local_a4 = param_1[0x15b];
    local_a8 = param_1[0x15c];
    local_a0 = param_1[0x15d];
    uStack_9c = param_1[0x15e];
    if (3 < local_ac) {
      local_ac = 0;
    }
    if (local_a8 == 0) {
      local_a8 = 1000;
    }
    if (local_a4 == 0) {
      local_a4 = 10;
    }
    if (local_a0 == 0) {
      local_a0 = 10000;
    }
    uVar3 = FUN_0001980c(*param_1,7,&local_b0);
    if ((int)uVar3 != 0) {
      FUN_0001096c(2,(byte *)
                     "DixplayDxe: MDPPlatformConfigure(MDPPLATFORM_CONFIG_RESETPANEL) failed\n");
    }
    iVar1 = FUN_0001b394(param_1);
    uVar2 = 0;
    if (iVar1 == 0) goto LAB_0001c300;
    pcVar4 = "DixplayDxe: DSIDriver_SetMode() failed\n";
  }
  else {
    pcVar4 = "DixplayDxe: DSIDriver_Init() failed\n";
  }
  FUN_0001096c(2,(byte *)pcVar4);
  uVar2 = 5;
LAB_0001c300:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar2;
}


//==== FUNC FUN_0001c354 @ 0001c354

void FUN_0001c354(uint *param_1)

{
  char cVar1;
  int iVar2;
  undefined8 uVar3;
  uint uVar4;
  uint uVar5;
  uint auStack_640 [188];
  uint local_350 [188];
  
  if (param_1 != (uint *)0x0) {
    uVar5 = 0;
    for (uVar4 = 0; uVar4 < DAT_000d5a38; uVar4 = uVar4 + 1) {
      if (uVar4 == 0) {
        FUN_00010d04(local_350,0x2f0);
        while (((uVar3 = FUN_0001cc6c(DAT_000d5a28,0xf,local_350), (int)uVar3 == 0 && (uVar5 < 0x10)
                ) && (local_350[0] != 0))) {
          (**(code **)(DAT_000d0d18 + 0xf8))(1000);
          uVar5 = uVar5 + 1;
        }
        if (param_1[0xd] == 8) {
          FUN_00010d04(auStack_640,0x2f0);
          cVar1 = FUN_0001c770(DAT_000d5a28,2,auStack_640);
          if (cVar1 != '\0') {
            FUN_0001096c(2,(byte *)"DSI_Display_SetProperty(DSI_DISPLAY_PROPERTYID_LP11) Failed");
          }
          cVar1 = FUN_0001c770(DAT_000d5a28,0xd,auStack_640);
          if (cVar1 != '\0') {
            FUN_0001096c(2,(byte *)
                           "DSI_Display_SetProperty(DSI_DISPLAY_PROPERTYID_RESETCORE) Failed");
          }
        }
        if ((*(long *)(param_1 + 0xc6) == 0) &&
           (iVar2 = FUN_0001ba30(0xd5a10,*(uint **)(param_1 + 0x152),param_1), iVar2 != 0)) {
          FUN_0001096c(2,(byte *)"DixplayDxe: SendPanelXMLSequence() failed on device%d\n");
        }
      }
    }
    if (*(long *)(param_1 + 0x166) != 0) {
      FUN_00027864((long)(param_1 + 0x160));
    }
  }
  return;
}


//==== FUNC FUN_0001c4c4 @ 0001c4c4

undefined8 FUN_0001c4c4(uint *param_1,ulong *param_2)

{
  uint uVar1;
  undefined8 uVar2;
  
  *param_2 = 0;
  if (param_1 == (uint *)0x0) {
    uVar2 = 4;
  }
  else {
    uVar2 = FUN_0001cf68((int *)param_1);
    if ((((int)uVar2 == 3) || ((int)uVar2 == 0)) && (uVar2 = FUN_0001d0a0(param_1), (int)uVar2 == 0)
       ) {
      uVar1 = FUN_0001cf08(*param_1);
      uVar2 = 0;
      *param_2 = (ulong)uVar1;
    }
  }
  return uVar2;
}


//==== FUNC FUN_0001c528 @ 0001c528

void FUN_0001c528(uint param_1,ulong param_2)

{
  undefined8 uVar1;
  
  uVar1 = FUN_0001d204(param_1,param_2);
  if ((int)uVar1 == 10) {
    return;
  }
  FUN_0001d064();
  return;
}


//==== FUNC FUN_0001c54c @ 0001c54c

undefined8 FUN_0001c54c(long param_1,uint *param_2,ulong *param_3)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  undefined8 uVar4;
  ulong uVar5;
  ulong uVar6;
  
  if (param_2 == (uint *)0x0) {
    uVar4 = 4;
  }
  else if ((*(long *)(param_2 + 0x8c) == 0) && (*(long *)(param_2 + 0x9e) == 0)) {
    uVar4 = 1;
  }
  else {
    uVar3 = (uint)param_1;
    if ((param_2[0xf2] & 1) == 0) {
      iVar1 = FUN_0001e2d4(uVar3,(long)param_2);
      if (iVar1 == 0) {
        uVar2 = FUN_0001cf14(uVar3);
        uVar5 = (ulong)*param_2;
        uVar6 = (ulong)uVar2;
        if (1 < uVar2) {
          uVar6 = 0;
        }
        if (3 < *param_2) {
          uVar5 = 0;
        }
        (&DAT_000d5a48)[uVar6 * 0x334 + uVar5 * 0xbc + 0x45] = param_2[0x36];
        FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar5 * 0xbc + 0x66),
                     (undefined8 *)(param_2 + 0x36),0x144);
      }
      uVar4 = FUN_0001e370(uVar3,(long)param_2);
      if ((int)uVar4 != 0) {
        return uVar4;
      }
    }
    uVar4 = FUN_0001d290(uVar3,param_2);
    if ((int)uVar4 == 0) {
      uVar3 = FUN_0001cf20(param_1,*param_2);
      uVar4 = 0;
      *param_3 = (ulong)uVar3;
    }
  }
  return uVar4;
}


//==== FUNC thunk_FUN_0001d4d0 @ 0001c63c

undefined8 thunk_FUN_0001d4d0(ulong param_1)

{
  uint uVar1;
  ulong uVar2;
  uint uVar3;
  ulong uVar4;
  
  uVar1 = (uint)param_1 & 0xffff;
  uVar2 = (ulong)uVar1;
  uVar4 = param_1 >> 0x10 & 0xffff;
  uVar3 = (uint)uVar4;
  if (1 < uVar3) {
    uVar4 = 0;
  }
  if (3 < uVar1) {
    uVar2 = 0;
  }
  if ((&DAT_000d5a48)[uVar4 * 0x334 + uVar2 * 0xbc + 0xba] != 0) {
    (&DAT_000d5a54)[uVar4 * 0x334] = (&DAT_000d5a54)[uVar4 * 0x334] + -1;
  }
  (&DAT_000d5a58)[uVar4 * 0x334] = (&DAT_000d5a58)[uVar4 * 0x334] + -1;
  FUN_0001e80c(uVar3,2);
  FUN_0001e610(uVar3);
  FUN_0001e2b4(&DAT_000d5a48 + uVar4 * 0x334 + uVar2 * 0xbc + 0x2c,0x2f0);
  FUN_0001e750(uVar3,0);
  FUN_0001e538(uVar3 | 0x1a1a0000);
  return 0;
}


//==== FUNC FUN_0001c640 @ 0001c640

ulong FUN_0001c640(ulong param_1,int *param_2)

{
  ulong uVar1;
  ulong uVar2;
  int iVar3;
  uint uStack_38;
  uint local_34;
  
  if (param_2 == (int *)0x0) {
    uVar2 = 4;
  }
  else {
    FUN_0001cf30(param_1,&local_34,&uStack_38);
    iVar3 = 2 - (param_2[0xe] & 1U);
    while( true ) {
      uVar1 = FUN_0001d910(param_1,param_2);
      uVar2 = uVar1 & 0xffffffff;
      if (((int)uVar1 != 0xd) || (iVar3 = iVar3 + -1, iVar3 == 0)) break;
      FUN_0001096c(1,(byte *)"DSIDriver: Packet Timeout, Resending DSI Packet.\n");
    }
    FUN_0001e240(local_34,(uint *)(param_2 + 0xf));
  }
  return uVar2;
}


//==== FUNC FUN_0001c6e4 @ 0001c6e4

ulong FUN_0001c6e4(ulong param_1,int *param_2)

{
  uint *puVar1;
  ulong uVar2;
  ulong uVar3;
  uint local_28 [2];
  
  local_28[1] = 0;
  if (param_2 == (int *)0x0) {
    uVar3 = 4;
  }
  else {
    FUN_0001cf30(param_1,local_28,local_28 + 1);
    uVar2 = FUN_0001da38(param_1,param_2);
    uVar3 = uVar2 & 0xffffffff;
    puVar1 = (uint *)(param_2 + 0x10);
    FUN_0001e240(local_28[0],puVar1);
    FUN_0001e280(local_28[0],(uint *)(param_2 + 0x11));
    if ((int)uVar2 == 0) {
      *puVar1 = *puVar1 & 0xfffff87f;
    }
  }
  return uVar3;
}


//==== FUNC thunk_FUN_0001db0c @ 0001c76c

undefined8 thunk_FUN_0001db0c(uint param_1)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  uint uVar4;
  undefined8 *puVar5;
  uint *puVar6;
  ulong uVar7;
  ulong uStack_300;
  ulong uStack_2f8;
  undefined8 uStack_2f0;
  undefined8 uStack_2e8;
  ulong uStack_2e0;
  undefined8 uStack_2d8;
  undefined8 uStack_2d0;
  undefined8 uStack_2c8;
  undefined8 uStack_2c0;
  undefined8 uStack_2b8;
  undefined8 uStack_2b0;
  undefined8 uStack_2a8;
  undefined4 uStack_e0;
  undefined1 uStack_dc;
  undefined4 auStack_d8 [2];
  undefined8 auStack_d0 [2];
  long lStack_c0;
  undefined8 auStack_a8 [5];
  undefined8 auStack_80 [2];
  long lStack_70;
  undefined1 auStack_68 [8];
  
  uVar1 = param_1 & 0xe5e5ffff;
  uVar3 = (ulong)uVar1;
  if (1 < uVar1) {
    uVar3 = 0;
  }
  FUN_0001e750(uVar1,7);
  puVar5 = (undefined8 *)(&DAT_000d5dd0 + uVar3 * 0xcd0);
  uVar4 = 2;
  for (uVar7 = 0; uVar7 < 4; uVar7 = uVar7 + 1) {
    puVar6 = (uint *)(puVar5 + -0x5a);
    uVar2 = *puVar6;
    if (uVar2 != 0) {
      if ((uVar2 & 0xe) != 0) {
        uStack_e0 = *(undefined4 *)(puVar5 + -0x15);
        FUN_0001e2bc(&uStack_300,puVar5 + -0x59,0x220);
        FUN_0001e2bc(auStack_a8,(undefined8 *)((long)puVar5 + -0xa4),0x28);
        FUN_0001e2bc((undefined8 *)auStack_d8,puVar5 + -0xf,0x30);
        FUN_0001f08c(uVar1,(long)&uStack_300);
        FUN_0001e2bc(auStack_80,puVar5 + -3,0x18);
        if (lStack_70 != 0) {
          FUN_0001f010(uVar1,(long)auStack_80);
        }
        *puVar6 = *puVar6 & 0xfffffff0;
      }
      if ((uVar2 >> 4 & 1) != 0) {
        FUN_0001e2b4(&uStack_300,0x28);
        uStack_300 = CONCAT44(uStack_300._4_4_,*(undefined4 *)(puVar5 + -8));
        switch(*(undefined4 *)(puVar5 + -8)) {
        case 0:
          break;
        case 1:
          uStack_2f8 = puVar5[-7];
          break;
        case 2:
          uStack_2f8 = (ulong)*(uint *)(puVar5 + -7);
          break;
        case 3:
          uStack_2f8 = puVar5[-7];
          uStack_2f0 = puVar5[-6];
          break;
        case 4:
          uStack_2e8 = puVar5[-7];
          uStack_2f0 = puVar5[-6];
          break;
        default:
          return 1;
        }
        FUN_0001fca8(uVar1,(int *)&uStack_300);
        *puVar6 = *puVar6 & 0xffffffef;
      }
      if ((uVar2 >> 5 & 1) != 0) {
        uStack_2e8 = puVar5[-5];
        uStack_2f8 = 0;
        uStack_2f0 = 0;
        uStack_300 = (ulong)(*(int *)(puVar5 + -8) != 0);
        FUN_0001fe3c(uVar1,(long *)&uStack_300);
        *puVar6 = *puVar6 & 0xffffffdf;
      }
      if ((uVar2 >> 6 & 1) != 0) {
        auStack_d8[0] = *(undefined4 *)(puVar5 + -4);
        uStack_e0 = *(undefined4 *)(puVar5 + -9);
        uStack_dc = *(undefined1 *)((long)puVar5 + -0x44);
        FUN_0001e2bc(&uStack_300,puVar5 + -0x59,0x220);
        FUN_0001f78c(uVar1,(int *)&uStack_300);
        FUN_0001e2bc(auStack_d0,puVar5,0x18);
        if (lStack_c0 != 0) {
          FUN_0001f708(uVar1,(long)auStack_d0);
        }
        *puVar6 = *puVar6 & 0xffffffbf;
      }
      if (uVar4 < *(uint *)(puVar5 + -0x53)) {
        uVar4 = *(uint *)(puVar5 + -0x53);
      }
    }
    puVar5 = puVar5 + 0x5e;
  }
  puVar6 = &DAT_000d5a5c + uVar3 * 0x334;
  uVar2 = *puVar6;
  if ((uVar2 & 1) != 0) {
    FUN_0001e2b4(&uStack_300,0x68);
    FUN_0001e2b4(auStack_68,8);
    uStack_2f8 = (&DAT_000d5a78)[uVar3 * 0x19a];
    uStack_300 = (&DAT_000d5a70)[uVar3 * 0x19a];
    uStack_2e8 = (&DAT_000d5a88)[uVar3 * 0x19a];
    uStack_2f0 = (&DAT_000d5a80)[uVar3 * 0x19a];
    if ((&DAT_000d5a50)[uVar3 * 0x334] != 0) {
      uStack_2a8 = 1;
      uStack_2e0 = (ulong)((&DAT_000d6718)[uVar3 * 0x19a] == 0);
      if ((&DAT_000d5ae0)[uVar3 * 0x334] != 0) {
        uStack_2d8 = 1;
      }
      if ((&DAT_000d5ae4)[uVar3 * 0x334] != 0) {
        uStack_2d0 = 1;
      }
      if ((&DAT_000d5ae8)[uVar3 * 0x334] != 0) {
        uStack_2c8 = 1;
      }
      if ((&DAT_000d5aec)[uVar3 * 0x334] != 0) {
        uStack_2c0 = 1;
      }
      if ((&DAT_000d5a54)[uVar3 * 0x334] != 0) {
        uStack_2b0 = 1;
      }
      if ((&DAT_000d5a58)[uVar3 * 0x334] != 0) {
        uStack_2b8 = 1;
      }
    }
    FUN_0001efa4(uVar1,(long)auStack_68);
    FUN_0001ee2c(uVar1,(long *)&uStack_300);
    if ((&DAT_000d6718)[uVar3 * 0x19a] != 0) {
      FUN_0001ef20(uVar1,1);
    }
    *puVar6 = *puVar6 & 0xfffffffe;
  }
  if (((uVar2 >> 1 & 1) != 0) && (FUN_0001def0(uVar1), uVar4 != 0)) {
    FUN_0001e2c4(uVar4);
  }
  return 0;
}


//==== FUNC FUN_0001c770 @ 0001c770

undefined1 FUN_0001c770(undefined8 param_1,undefined4 param_2,uint *param_3)

{
  ulong uVar1;
  int iVar2;
  uint uVar3;
  int iVar4;
  uint uVar5;
  ulong uVar6;
  undefined8 uVar7;
  long lVar8;
  undefined1 uVar9;
  uint *puVar10;
  undefined1 auStack_d8 [4];
  undefined4 local_d4;
  uint local_b8;
  uint local_b4;
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  ulong local_90;
  undefined8 local_88;
  undefined8 local_80;
  char *local_78;
  undefined8 local_70;
  undefined8 local_68;
  undefined8 local_60;
  undefined8 local_58;
  long local_48;
  
  local_48 = DAT_00056000;
  local_b8 = 0;
  local_b4 = 0;
  if (param_3 == (uint *)0x0) {
    uVar9 = 4;
    goto switchD_0001c7e0_caseD_4;
  }
  FUN_0001cf30(param_1,&local_b4,&local_b8);
  uVar6 = (ulong)local_b8;
  uVar1 = (ulong)local_b4;
  uVar9 = 5;
  if (1 < local_b4) {
    uVar1 = 0;
  }
  if (3 < local_b8) {
    uVar6 = 0;
  }
  switch(param_2) {
  case 1:
    if ((&DAT_000d5b08)[uVar6 * 0xbc + uVar1 * 0x334] == 2) {
      FUN_0001e2bc((undefined8 *)(&DAT_000d5b08 + uVar6 * 0xbc + uVar1 * 0x334),
                   (undefined8 *)param_3,0x220);
      uVar9 = 0;
      (&DAT_000d5a48)[uVar1 * 0x334 + uVar6 * 0xbc + 0x2e] =
           (&DAT_000d5a48)[uVar1 * 0x334 + uVar6 * 0xbc + 0x2e] | 0x41;
      goto switchD_0001c7e0_caseD_4;
    }
    break;
  case 2:
    FUN_0001e2b4(&local_b0,0x68);
    local_58 = 1;
    uStack_a8 = (&DAT_000d5a78)[uVar1 * 0x19a];
    local_b0 = (&DAT_000d5a70)[uVar1 * 0x19a];
    uStack_98 = (&DAT_000d5a88)[uVar1 * 0x19a];
    local_a0 = (&DAT_000d5a80)[uVar1 * 0x19a];
    local_90 = (ulong)((&DAT_000d6718)[uVar1 * 0x19a] == 0);
    if ((&DAT_000d5ae0)[uVar1 * 0x334] != 0) {
      local_88 = 1;
    }
    if ((&DAT_000d5ae4)[uVar1 * 0x334] != 0) {
      local_80 = 1;
    }
    if ((&DAT_000d5ae8)[uVar1 * 0x334] != 0) {
      local_78 = IMAGE_DOS_HEADER_00000000.e_magic + 1;
    }
    if ((&DAT_000d5aec)[uVar1 * 0x334] != 0) {
      local_70 = 1;
    }
    if ((&DAT_000d5a58)[uVar1 * 0x334] != 0) {
      local_68 = 1;
    }
    if ((&DAT_000d5a54)[uVar1 * 0x334] != 0) {
      local_60 = 1;
    }
    FUN_0001ee2c(local_b4,&local_b0);
    if ((&DAT_000d6718)[uVar1 * 0x19a] != 0) {
      FUN_0001ef20(local_b4,1);
    }
    break;
  case 3:
    iVar2 = (param_3[4] + param_3[3]) * (param_3[6] + param_3[5]);
    iVar4 = FUN_0001dfb4(param_3[2]);
    uVar5 = 0;
    if ((iVar2 != 0) && (iVar4 != 0)) {
      uVar3 = iVar2 * iVar4;
      uVar5 = 0;
      if (uVar3 != 0) {
        uVar5 = (param_3[9] * param_3[7]) / uVar3;
      }
    }
    uVar9 = 0;
    param_3[8] = uVar5;
  default:
    goto switchD_0001c7e0_caseD_4;
  case 6:
    FUN_000206d8();
    break;
  case 7:
    uVar5 = FUN_0001dfb4(param_3[2]);
    FUN_0001e2b4(&local_b0,0x58);
    FUN_0001e2b4(auStack_d8,0x1c);
    local_b0 = CONCAT44(local_b0._4_4_,local_b4);
    uStack_a8 = CONCAT44(param_3[7],uVar5);
    uVar6 = FUN_0001e1bc((long)param_3,uVar5);
    local_b0 = CONCAT44((int)uVar6,(uint)local_b0);
    local_a0 = (ulong)local_a0._4_4_ << 0x20;
    local_78 = (char *)(param_3 + 0x88);
    local_80 = CONCAT44(local_80._4_4_,param_3[0xf]);
    FUN_0001d018((undefined4 *)(&DAT_000d5a60 + uVar1 * 0xcd0),(undefined4 *)&local_b0);
    uVar7 = FUN_0002070c();
    uVar9 = (int)uVar7 != 0;
    if ((bool)uVar9) {
      FUN_0001096c(1,(byte *)"DSIDriver: DSI%d Phy configuration failed.\n");
    }
    uVar7 = FUN_00020728();
    if ((int)uVar7 != 0) {
      uVar9 = 1;
      FUN_0001096c(1,(byte *)"DSIDriver: DSI%d Pll configuration failed.\n");
    }
    goto switchD_0001c7e0_caseD_4;
  case 10:
    uVar5 = FUN_0001cf58(*param_3);
    FUN_0001ff68(local_b4,(uint *)&local_b0);
    uVar5 = (uint)local_b0 | uVar5;
    goto LAB_0001ca94;
  case 0xb:
    uVar5 = FUN_0001cf58(*param_3);
    FUN_0001ff68(local_b4,(uint *)&local_b0);
    uVar5 = (uint)local_b0 & (uVar5 ^ 0xffffffff);
LAB_0001ca94:
    local_b0 = CONCAT44(local_b0._4_4_,uVar5);
    FUN_0001fef4(local_b4,uVar5);
    break;
  case 0xc:
    uVar5 = FUN_0001cf58(*param_3);
    FUN_00020074(local_b4,uVar5);
    break;
  case 0xd:
    FUN_0001e610(local_b4);
    break;
  case 0xe:
    FUN_0001e2b4(auStack_d8,8);
    FUN_0001e2b4(&local_b0,0x18);
    switch(*param_3) {
    case 1:
      local_b0 = 0x300000003;
      break;
    case 2:
      local_b0 = 0x500000005;
      FUN_0002079c();
      FUN_0001e2cc(0x5dc);
      local_b0 = 0x400000004;
      FUN_0002079c();
      local_b0 = 0x600000006;
      break;
    case 3:
      local_d4 = 1;
      goto LAB_0001cc2c;
    case 4:
      local_d4 = 2;
LAB_0001cc2c:
      FUN_0001efa4(local_b4,(long)auStack_d8);
    default:
      goto switchD_0001cafc_default;
    }
LAB_0001cc04:
    FUN_0002079c();
    break;
  case 0x10:
    if (*(long *)param_3 == 1) {
      FUN_0001e7ac(local_b4,param_3[2]);
    }
    else {
      FUN_0001e80c(local_b4,param_3[2]);
    }
    break;
  case 0x14:
    uVar7 = FUN_000206f0();
    if ((int)uVar7 != 0) {
      uVar9 = 0xd;
      goto switchD_0001c7e0_caseD_4;
    }
    break;
  case 0x15:
    FUN_0001e2b4(&local_b0,0x18);
    puVar10 = (uint *)&local_b0;
    for (lVar8 = 0; lVar8 != 4; lVar8 = lVar8 + 1) {
      *puVar10 = *param_3;
      param_3 = param_3 + 1;
      puVar10 = puVar10 + 1;
    }
    goto LAB_0001cc04;
  case 0x16:
    FUN_0001ef6c(local_b4,*param_3);
  }
switchD_0001cafc_default:
  uVar9 = 0;
switchD_0001c7e0_caseD_4:
  if (DAT_00056000 != local_48) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar9;
}


//==== FUNC FUN_0001cc6c @ 0001cc6c

/* WARNING: Type propagation algorithm not settling */

undefined8 FUN_0001cc6c(undefined8 param_1,undefined4 param_2,uint *param_3)

{
  ulong uVar1;
  ulong uVar2;
  uint uVar3;
  undefined8 uVar4;
  undefined4 uStack_50;
  uint local_4c;
  uint local_48;
  uint local_44;
  uint local_40 [6];
  long local_28;
  
  local_28 = DAT_00056000;
  local_48 = 0;
  local_44 = 0;
  if (param_3 == (uint *)0x0) {
    uVar4 = 4;
    goto switchD_0001ccc0_caseD_6;
  }
  FUN_0001cf30(param_1,&local_44,&local_48);
  uVar4 = 1;
  switch(param_2) {
  case 4:
    uVar4 = FUN_0001e240(local_44,param_3);
    break;
  case 5:
    uVar4 = FUN_0001e280(local_44,param_3);
    break;
  case 8:
    FUN_0001ffe8(local_44,local_40,&local_4c);
    FUN_00020074(local_44,local_40[0]);
    uVar3 = FUN_0001cf60(local_40[0]);
    uVar4 = 0;
    *param_3 = uVar3;
    break;
  case 9:
    FUN_0001ff68(local_44,local_40);
    FUN_0001ffe8(local_44,&local_4c,&uStack_50);
    local_4c = local_4c & local_40[0];
    FUN_00020074(local_44,local_4c);
    uVar3 = FUN_0001cf60(local_4c);
    uVar4 = 0;
    *param_3 = uVar3;
    break;
  case 10:
    FUN_0001ff68(local_44,local_40);
    uVar3 = FUN_0001cf60(local_40[0]);
    uVar4 = 0;
    *param_3 = uVar3;
    break;
  case 0xf:
    *param_3 = 0;
    FUN_0001e6f8(local_44,local_40);
    if ((local_40[0] & 1) != 0) {
      *param_3 = *param_3 | 1;
    }
    if ((local_40[0] >> 1 & 1) != 0) {
      *param_3 = *param_3 | 0x10;
    }
    if ((local_40[0] >> 2 & 1) != 0) {
      *param_3 = *param_3 | 4;
    }
    if ((local_40[0] >> 3 & 1) != 0) {
      *param_3 = *param_3 | 2;
    }
    if ((local_40[0] >> 4 & 1) != 0) {
      uVar3 = *param_3 | 0x20;
      goto LAB_0001ced8;
    }
    goto LAB_0001cedc;
  case 0x13:
    FUN_0001e2b4(local_40,0x18);
    FUN_0001e69c(local_44,&local_4c);
    uVar4 = FUN_000207b8();
    if ((int)uVar4 == 0) {
      local_4c = local_4c | local_40[0];
    }
    if (((local_4c & 0xf00) == 0xf00) || ((local_4c >> 0xc & 1) != 0)) {
      if (((local_4c & 0xf) == 0) || ((local_4c >> 4 & 1) == 0)) goto LAB_0001cedc;
      uVar3 = 2;
    }
    else {
      uVar3 = 1;
    }
LAB_0001ced8:
    *param_3 = uVar3;
    goto LAB_0001cedc;
  case 0x17:
    uVar1 = (ulong)local_48;
    uVar2 = (ulong)local_44;
    if (1 < local_44) {
      uVar2 = 0;
    }
    if (3 < local_48) {
      uVar1 = 0;
    }
    if (0xf < (&DAT_000d5b5c)[uVar1 * 0xbc + uVar2 * 0x334] - 1) {
      uVar4 = 10;
      break;
    }
    param_3[0x15] = (&DAT_000d5b5c)[uVar1 * 0xbc + uVar2 * 0x334];
    FUN_0001e2bc((undefined8 *)(param_3 + 0x36),
                 (undefined8 *)(&DAT_000d5be0 + uVar2 * 0xcd0 + uVar1 * 0x2f0),0x144);
LAB_0001cedc:
    uVar4 = 0;
  }
switchD_0001ccc0_caseD_6:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar4;
}


//==== FUNC FUN_0001cf08 @ 0001cf08

uint FUN_0001cf08(uint param_1)

{
  return param_1 | 0x1a1a0000;
}


//==== FUNC FUN_0001cf14 @ 0001cf14

uint FUN_0001cf14(uint param_1)

{
  return param_1 & 0xe5e5ffff;
}


//==== FUNC FUN_0001cf20 @ 0001cf20

uint FUN_0001cf20(long param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = 0;
  if (param_1 != 0) {
    uVar1 = param_2 | (int)param_1 << 0x10;
  }
  return uVar1;
}


//==== FUNC FUN_0001cf30 @ 0001cf30

undefined8 FUN_0001cf30(undefined8 param_1,uint *param_2,uint *param_3)

{
  undefined8 uVar1;
  
  uVar1 = 4;
  if ((param_2 != (uint *)0x0) && (param_3 != (uint *)0x0)) {
    uVar1 = 0;
    *param_3 = (uint)param_1 & 0xffff;
    *param_2 = (uint)((ulong)param_1 >> 0x10) & 0xffff;
  }
  return uVar1;
}


//==== FUNC FUN_0001cf58 @ 0001cf58

uint FUN_0001cf58(uint param_1)

{
  return param_1 & 0x1f;
}


//==== FUNC FUN_0001cf60 @ 0001cf60

uint FUN_0001cf60(uint param_1)

{
  return param_1 & 0x1f;
}


//==== FUNC FUN_0001cf68 @ 0001cf68

undefined8 FUN_0001cf68(int *param_1)

{
  bool bVar1;
  undefined4 auStack_78 [22];
  
  bVar1 = DAT_000d5a48 == 0;
  if (bVar1) {
    FUN_0001e2b4(&DAT_000d5a48,0x19a8);
  }
  if ((*(byte *)(param_1 + 0x16) & 1) == 0) {
    if (bVar1) {
      FUN_00020594();
      FUN_00020788();
    }
    FUN_0001e5a4(*param_1);
    FUN_0001e2b4(auStack_78,0x58);
    FUN_0001d018(param_1,auStack_78);
    FUN_0002070c();
    if (*(long *)(param_1 + 0xc) == 1) {
      FUN_0001e86c(*param_1);
    }
  }
  DAT_000d5a48 = DAT_000d5a48 + 1;
  return 0;
}


//==== FUNC FUN_0001d018 @ 0001d018

void FUN_0001d018(undefined4 *param_1,undefined4 *param_2)

{
  if ((param_1 != (undefined4 *)0x0) && (param_2 != (undefined4 *)0x0)) {
    *param_2 = *param_1;
    *(undefined8 *)(param_2 + 0x10) = *(undefined8 *)(param_1 + 0x1e);
    *(undefined8 *)(param_2 + 6) = *(undefined8 *)(param_1 + 0x18);
    param_2[8] = param_1[0x1a];
    param_2[9] = param_1[0x1b];
    param_2[10] = param_1[0x1c];
    param_2[0xb] = (uint)(*(long *)(param_1 + 2) == 1);
  }
  return;
}


//==== FUNC FUN_0001d064 @ 0001d064

undefined8 FUN_0001d064(void)

{
  if ((DAT_000d5a48 != 0) && (DAT_000d5a48 = DAT_000d5a48 + -1, DAT_000d5a48 == 0)) {
    FUN_0001e2b4(&DAT_000d5a48,0x19a8);
  }
  return 0;
}


//==== FUNC FUN_0001d0a0 @ 0001d0a0

undefined8 FUN_0001d0a0(uint *param_1)

{
  int iVar1;
  ulong uVar2;
  uint uVar3;
  int *piVar4;
  
  uVar2 = (ulong)*param_1;
  uVar3 = param_1[0x16];
  if (1 < *param_1) {
    uVar2 = 0;
  }
  if ((uVar3 >> 1 & 1) != 0) {
    if (param_1[0x14] == 0) {
      return 0xb;
    }
    if (*(long *)(param_1 + 0xe) == 0) {
      return 0xb;
    }
    (&DAT_000d66c0)[uVar2 * 0x19a] = *(long *)(param_1 + 0xe);
    (&DAT_000d66cc)[uVar2 * 0x334] = param_1[0x10];
    (&DAT_000d66d0)[uVar2 * 0x334] = param_1[0x14];
    uVar3 = param_1[0x16];
  }
  piVar4 = &DAT_000d5a50 + uVar2 * 0x334;
  iVar1 = *piVar4;
  *(uint *)(&DAT_000d5ab8 + uVar2 * 0xcd0) = uVar3;
  if (iVar1 == 0) {
    FUN_0001e2bc((undefined8 *)(&DAT_000d5a60 + uVar2 * 0xcd0),(undefined8 *)param_1,0x80);
    *piVar4 = 1;
    (&DAT_000d5a5c)[uVar2 * 0x334] = (&DAT_000d5a5c)[uVar2 * 0x334] | 1;
    return 0;
  }
  if (((&DAT_000d5a70)[uVar2 * 0x19a] != *(long *)(param_1 + 4)) ||
     ((&DAT_000d5a78)[uVar2 * 0x19a] != *(long *)(param_1 + 6))) {
    return 0xb;
  }
  if ((&DAT_000d5a80)[uVar2 * 0x19a] != *(long *)(param_1 + 8)) {
    uVar3 = (&DAT_000d5a5c)[uVar2 * 0x334];
    (&DAT_000d5a80)[uVar2 * 0x19a] = 0;
    (&DAT_000d5a5c)[uVar2 * 0x334] = uVar3 | 1;
  }
  if ((&DAT_000d5a88)[uVar2 * 0x19a] != *(long *)(param_1 + 10)) {
    uVar3 = (&DAT_000d5a5c)[uVar2 * 0x334];
    (&DAT_000d5a88)[uVar2 * 0x19a] = 0;
    (&DAT_000d5a5c)[uVar2 * 0x334] = uVar3 | 1;
  }
  *piVar4 = iVar1 + 1;
  return 0;
}


//==== FUNC FUN_0001d204 @ 0001d204

undefined8 FUN_0001d204(uint param_1,ulong param_2)

{
  uint uVar1;
  int iVar2;
  undefined8 uVar3;
  ulong uVar4;
  int *piVar5;
  long alStack_88 [13];
  
  uVar1 = param_1 & 0xe5e5ffff;
  uVar4 = (ulong)uVar1;
  if (1 < uVar1) {
    uVar4 = 0;
  }
  piVar5 = &DAT_000d5a50 + uVar4 * 0x334;
  iVar2 = *piVar5;
  *piVar5 = iVar2 + -1;
  if (iVar2 + -1 == 0) {
    if ((param_2 & 1) == 0) {
      FUN_0001e2b4(alStack_88,0x68);
      FUN_0001ee2c(uVar1,alStack_88);
      FUN_000206d8();
    }
    FUN_0001e2b4(piVar5,0xcd0);
    uVar3 = 0;
  }
  else {
    uVar3 = 9;
  }
  return uVar3;
}


//==== FUNC FUN_0001d290 @ 0001d290

undefined8 FUN_0001d290(uint param_1,uint *param_2)

{
  int iVar1;
  uint uVar2;
  undefined8 uVar3;
  uint uVar4;
  ulong uVar5;
  ulong uVar6;
  uint *puVar7;
  ulong uVar8;
  uint *puVar9;
  
  uVar6 = (ulong)(param_1 & 0xe5e5ffff);
  uVar8 = (ulong)*param_2;
  if (1 < (param_1 & 0xe5e5ffff)) {
    uVar6 = 0;
  }
  if (3 < *param_2) {
    uVar8 = 0;
  }
  if ((&DAT_000d5af8)[uVar8 * 0x5e + uVar6 * 0x19a] == 1) {
    uVar3 = 3;
  }
  else {
    puVar7 = param_2 + 0x88;
    puVar9 = &DAT_000d5ae0 + uVar6 * 0x334;
    (&DAT_000d6718)[uVar6 * 0x19a] = *(undefined8 *)(param_2 + 0x10);
    for (uVar5 = 0; uVar5 < 4; uVar5 = uVar5 + 1) {
      if (*puVar7 != *puVar9) {
        if (*puVar9 != 0) {
          return 5;
        }
        *puVar9 = *puVar7;
        (&DAT_000d5a5c)[uVar6 * 0x334] = (&DAT_000d5a5c)[uVar6 * 0x334] | 2;
      }
      puVar7 = puVar7 + 1;
      puVar9 = puVar9 + 1;
    }
    FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0x30),
                 (undefined8 *)param_2,0x220);
    puVar7 = &DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0x2e;
    uVar4 = *puVar7;
    *puVar7 = uVar4 | 1;
    if (*(long *)(param_2 + 0x9e) == 1) {
      (&DAT_000d5a54)[uVar6 * 0x334] = (&DAT_000d5a54)[uVar6 * 0x334] + 1;
      (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xb8] = param_2[0xa0];
      *puVar7 = uVar4 | 3;
      FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xb9),
                   (undefined8 *)(param_2 + 0xa1),0x28);
      *puVar7 = *puVar7 | 4;
      FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xc4),
                   (undefined8 *)(param_2 + 0xac),0x30);
      *puVar7 = *puVar7 | 8;
      FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xdc),
                   (undefined8 *)(param_2 + 0xb8),0x18);
    }
    if (*(long *)(param_2 + 0x8c) == 1) {
      iVar1 = (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xd2];
      (&DAT_000d5a58)[uVar6 * 0x334] = (&DAT_000d5a58)[uVar6 * 0x334] + 1;
      if (iVar1 == 0) {
        FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xd2),
                     (undefined8 *)(param_2 + 0x90),0x18);
        uVar4 = *puVar7 | 0x10;
        *puVar7 = uVar4;
      }
      else {
        uVar4 = *puVar7;
      }
      (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xd8] = param_2[0x8e];
      uVar2 = param_2[0x8f];
      *puVar7 = uVar4 | 0x20;
      (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xd0] = 1;
      *(undefined1 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xd1) = 0x39;
      (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xd9] = uVar2;
      (&DAT_000d5a48)[uVar6 * 0x334 + uVar8 * 0xbc + 0xda] = param_2[0x96];
      *puVar7 = uVar4 | 0x60;
      FUN_0001e2bc((undefined8 *)(&DAT_000d5a48 + uVar6 * 0x334 + uVar8 * 0xbc + 0xe2),
                   (undefined8 *)(param_2 + 0x98),0x18);
    }
    uVar3 = 0;
    (&DAT_000d5af8)[uVar8 * 0x5e + uVar6 * 0x19a] = 1;
  }
  return uVar3;
}


//==== FUNC FUN_0001d4d0 @ 0001d4d0

undefined8 FUN_0001d4d0(ulong param_1)

{
  uint uVar1;
  ulong uVar2;
  uint uVar3;
  ulong uVar4;
  
  uVar1 = (uint)param_1 & 0xffff;
  uVar2 = (ulong)uVar1;
  uVar4 = param_1 >> 0x10 & 0xffff;
  uVar3 = (uint)uVar4;
  if (1 < uVar3) {
    uVar4 = 0;
  }
  if (3 < uVar1) {
    uVar2 = 0;
  }
  if ((&DAT_000d5a48)[uVar4 * 0x334 + uVar2 * 0xbc + 0xba] != 0) {
    (&DAT_000d5a54)[uVar4 * 0x334] = (&DAT_000d5a54)[uVar4 * 0x334] + -1;
  }
  (&DAT_000d5a58)[uVar4 * 0x334] = (&DAT_000d5a58)[uVar4 * 0x334] + -1;
  FUN_0001e80c(uVar3,2);
  FUN_0001e610(uVar3);
  FUN_0001e2b4(&DAT_000d5a48 + uVar4 * 0x334 + uVar2 * 0xbc + 0x2c,0x2f0);
  FUN_0001e750(uVar3,0);
  FUN_0001e538(uVar3 | 0x1a1a0000);
  return 0;
}


//==== FUNC FUN_0001d588 @ 0001d588

undefined8 FUN_0001d588(ulong param_1,int *param_2,int *param_3)

{
  int iVar1;
  int iVar2;
  byte bVar3;
  uint uVar4;
  uint uVar5;
  long lVar6;
  int *piVar7;
  int *piVar8;
  uint *puVar9;
  uint uVar10;
  ulong uVar11;
  ulong uVar12;
  undefined8 uVar13;
  undefined4 local_cc;
  undefined8 local_c0;
  long local_b8;
  undefined4 local_b0;
  int iStack_ac;
  undefined *local_a8;
  undefined4 local_a0;
  int local_98 [2];
  ulong local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined *puStack_78;
  undefined2 local_70;
  byte local_6e;
  int local_68;
  uint local_64;
  
  if ((param_2 == (int *)0x0) && (param_3 == (int *)0x0)) {
    return 4;
  }
  uVar11 = param_1 >> 0x10 & 0xffff;
  local_68 = 0;
  local_64 = 0;
  uVar10 = (uint)uVar11;
  if (1 < uVar10) {
    uVar11 = 0;
  }
  FUN_0001fdd4(uVar10,&local_68);
  if (param_2 == (int *)0x0) {
    bVar3 = *(byte *)(param_3 + 4);
    piVar7 = param_3 + 5;
    piVar8 = param_3 + 6;
    puVar9 = (uint *)(param_3 + 0xf);
    uVar12 = 1;
    local_c0 = 1;
    param_2 = param_3;
  }
  else {
    local_c0 = *(undefined8 *)(param_2 + 6);
    piVar7 = param_2 + 8;
    piVar8 = param_2 + 10;
    bVar3 = *(byte *)(param_2 + 0xc);
    uVar12 = (ulong)(*(long *)(param_2 + 4) == 0);
    puVar9 = (uint *)(param_2 + 0xe);
  }
  lVar6 = *(long *)(param_2 + 2);
  uVar5 = *puVar9;
  iVar1 = *param_2;
  iVar2 = *piVar7;
  uVar13 = *(undefined8 *)piVar8;
  FUN_0001d7a0((uint)bVar3,iVar2,&local_64);
  if ((uVar5 & 1) == 0) {
    if (local_68 == 3) goto LAB_0001d680;
    uVar5 = 3;
  }
  else {
    if (local_68 == 4) goto LAB_0001d680;
    uVar5 = 4;
  }
  FUN_0001fd70(uVar10,uVar5);
LAB_0001d680:
  uVar4 = local_64;
  piVar7 = &DAT_000d66c8 + uVar11 * 0x334;
  uVar5 = (&DAT_000d66c8)[uVar11 * 0x334] + local_64;
  if (((byte)(&DAT_000d5ab8)[uVar11 * 0xcd0] >> 1 & 1) == 0) {
    if (0x40 < uVar5) {
      *piVar7 = 0;
      FUN_0001096c(0,(byte *)
                     "DSIDriver: DSI Write command is too long for FIFO (Use DMA backed packets).");
      return 0xe;
    }
    puStack_78 = &DAT_000d66d4 + uVar11 * 0xcd0;
    local_cc = 1;
  }
  else {
    if ((uint)(&DAT_000d66d0)[uVar11 * 0x334] < uVar5) {
      *piVar7 = 0;
      return 0xe;
    }
    local_cc = 0;
    puStack_78 = (undefined *)(&DAT_000d66c0)[uVar11 * 0x19a];
  }
  puStack_78 = puStack_78 + (uint)(&DAT_000d66c8)[uVar11 * 0x334];
  local_70 = (undefined2)iVar2;
  uStack_88 = local_c0;
  local_98[0] = iVar1;
  local_90 = uVar12;
  local_80 = uVar13;
  local_6e = bVar3;
  FUN_0001d7e8(local_98);
  iStack_ac = *piVar7 + uVar4;
  *piVar7 = iStack_ac;
  if (uVar12 != 0) {
    local_a8 = &DAT_000d66d4 + uVar11 * 0xcd0;
    local_b0 = (&DAT_000d66cc)[uVar11 * 0x334];
    local_a0 = local_cc;
    local_b8 = lVar6;
    FUN_0001e8a8(uVar10,&local_b8);
  }
  return 0;
}


//==== FUNC FUN_0001d7a0 @ 0001d7a0

void FUN_0001d7a0(uint param_1,int param_2,uint *param_3)

{
  uint uVar1;
  
  if ((param_1 & 0xff) == 9) {
    uVar1 = 4;
  }
  else {
    uVar1 = 4;
    if (((param_1 & 0xf) < 0xf) && ((1 << (ulong)(param_1 & 0xf) & 0x4600U) != 0)) {
      uVar1 = param_2 + 7U & 0xfffffffc;
    }
  }
  *param_3 = uVar1;
  return;
}


//==== FUNC FUN_0001d7e8 @ 0001d7e8

void FUN_0001d7e8(int *param_1)

{
  ushort uVar1;
  uint uVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  int iVar5;
  
  FUN_0001e2b4(*(undefined8 *)(param_1 + 8),4);
  uVar2 = (*(byte *)((long)param_1 + 0x2a) & 0xf) - 9;
  if ((uVar2 & 0xff) < 6) {
    iVar5 = *(int *)(&DAT_00052b60 + (long)(int)uVar2 * 4);
  }
  else {
    iVar5 = 0;
  }
  *(byte *)(*(long *)(param_1 + 8) + 3) = *(byte *)(*(long *)(param_1 + 8) + 3) | (byte)(iVar5 << 6)
  ;
  *(byte *)(*(long *)(param_1 + 8) + 3) =
       *(byte *)(*(long *)(param_1 + 8) + 3) | (byte)(param_1[2] << 7);
  *(byte *)(*(long *)(param_1 + 8) + 3) =
       (byte)((param_1[4] & 1U) << 5) | *(byte *)(*(long *)(param_1 + 8) + 3);
  *(byte *)(*(long *)(param_1 + 8) + 2) =
       *(byte *)(*(long *)(param_1 + 8) + 2) | (byte)(*param_1 << 6);
  *(byte *)(*(long *)(param_1 + 8) + 2) =
       *(byte *)(*(long *)(param_1 + 8) + 2) | *(byte *)((long)param_1 + 0x2a) & 0x3f;
  if (*(char *)((long)param_1 + 0x2a) == '\t') {
    *(undefined1 *)(*(long *)(param_1 + 8) + 1) = *(undefined1 *)((long)param_1 + 0x29);
    **(undefined1 **)(param_1 + 8) = (char)param_1[10];
  }
  else {
    uVar1 = *(ushort *)(param_1 + 10);
    if (iVar5 == 0) {
      if (uVar1 != 0) {
        puVar4 = *(undefined8 **)(param_1 + 6);
        puVar3 = *(undefined8 **)(param_1 + 8);
        goto LAB_0001d904;
      }
    }
    else {
      *(char *)(*(long *)(param_1 + 8) + 1) = (char)(uVar1 >> 8);
      **(undefined1 **)(param_1 + 8) = (char)param_1[10];
      uVar1 = *(ushort *)(param_1 + 10);
      if (uVar1 != 0) {
        puVar4 = *(undefined8 **)(param_1 + 6);
        puVar3 = (undefined8 *)(*(long *)(param_1 + 8) + 4);
LAB_0001d904:
        FUN_0001e2bc(puVar3,puVar4,(ulong)uVar1);
        return;
      }
    }
  }
  return;
}


//==== FUNC FUN_0001d910 @ 0001d910

undefined8 FUN_0001d910(ulong param_1,int *param_2)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  
  uVar1 = FUN_0001d588(param_1,param_2,(int *)0x0);
  if ((int)uVar1 == 0) {
    uVar3 = param_1 >> 0x10 & 0xffff;
    uVar2 = (uint)uVar3;
    if (1 < uVar2) {
      uVar3 = 0;
    }
    thunk_FUN_00003638();
    FUN_0001ed78(uVar2,1);
    uVar1 = 0;
    (&DAT_000d66c8)[uVar3 * 0x334] = 0;
    if ((*(byte *)(param_2 + 0xe) >> 1 & 1) == 0) {
      uVar1 = FUN_0001d99c(uVar2,1,0x411e);
      return uVar1;
    }
  }
  return uVar1;
}


//==== FUNC FUN_0001d99c @ 0001d99c

undefined8 FUN_0001d99c(int param_1,uint param_2,uint param_3)

{
  uint uVar1;
  undefined4 local_48;
  uint local_44;
  
  if (param_2 != 0) {
    local_48 = 0;
    local_44 = 0;
    uVar1 = 0xffffffff;
    do {
      uVar1 = uVar1 + 1;
      if (param_3 / 100 <= uVar1) {
        return 0xd;
      }
      FUN_0001e2cc(100);
      FUN_0001ffe8(param_1,&local_44,&local_48);
      local_44 = local_44 & param_2;
    } while (local_44 != param_2);
    FUN_00020074(param_1,param_2);
  }
  return 0;
}


//==== FUNC FUN_0001da38 @ 0001da38

undefined8 FUN_0001da38(ulong param_1,int *param_2)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  uint local_50 [2];
  undefined8 local_48;
  int local_40;
  int iStack_3c;
  int local_38;
  
  uVar1 = FUN_0001d588(param_1,(int *)0x0,param_2);
  if ((int)uVar1 == 0) {
    uVar3 = param_1 >> 0x10 & 0xffff;
    uVar2 = (uint)uVar3;
    if (1 < uVar2) {
      uVar3 = 0;
    }
    thunk_FUN_00003638();
    FUN_0001ed78(uVar2,1);
    uVar1 = 0;
    (&DAT_000d66c8)[uVar3 * 0x334] = 0;
    if ((*(byte *)(param_2 + 0xf) >> 1 & 1) == 0) {
      uVar1 = FUN_0001d99c(uVar2,0x10,0x411e);
      if ((int)uVar1 == 0) {
        FUN_0001e2b4(local_50,0x20);
        local_50[0] = param_2[8];
        local_48 = *(undefined8 *)(param_2 + 10);
        local_38 = param_2[0xf];
        FUN_0001eb48(uVar2,local_50);
        uVar1 = 0;
        param_2[0xc] = local_40;
        param_2[0xd] = iStack_3c;
      }
      else {
        uVar1 = 0xd;
      }
    }
  }
  return uVar1;
}


//==== FUNC FUN_0001db0c @ 0001db0c

undefined8 FUN_0001db0c(uint param_1)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  uint uVar4;
  undefined8 *puVar5;
  uint *puVar6;
  ulong uVar7;
  ulong local_300;
  ulong uStack_2f8;
  undefined8 local_2f0;
  undefined8 uStack_2e8;
  ulong local_2e0;
  undefined8 local_2d8;
  undefined8 local_2d0;
  undefined8 local_2c8;
  undefined8 local_2c0;
  undefined8 local_2b8;
  undefined8 local_2b0;
  undefined8 local_2a8;
  undefined4 local_e0;
  undefined1 local_dc;
  undefined4 local_d8 [2];
  undefined8 auStack_d0 [2];
  long local_c0;
  undefined8 auStack_a8 [5];
  undefined8 auStack_80 [2];
  long local_70;
  undefined1 auStack_68 [8];
  
  uVar1 = param_1 & 0xe5e5ffff;
  uVar3 = (ulong)uVar1;
  if (1 < uVar1) {
    uVar3 = 0;
  }
  FUN_0001e750(uVar1,7);
  puVar5 = (undefined8 *)(&DAT_000d5dd0 + uVar3 * 0xcd0);
  uVar4 = 2;
  for (uVar7 = 0; uVar7 < 4; uVar7 = uVar7 + 1) {
    puVar6 = (uint *)(puVar5 + -0x5a);
    uVar2 = *puVar6;
    if (uVar2 != 0) {
      if ((uVar2 & 0xe) != 0) {
        local_e0 = *(undefined4 *)(puVar5 + -0x15);
        FUN_0001e2bc(&local_300,puVar5 + -0x59,0x220);
        FUN_0001e2bc(auStack_a8,(undefined8 *)((long)puVar5 + -0xa4),0x28);
        FUN_0001e2bc((undefined8 *)local_d8,puVar5 + -0xf,0x30);
        FUN_0001f08c(uVar1,(long)&local_300);
        FUN_0001e2bc(auStack_80,puVar5 + -3,0x18);
        if (local_70 != 0) {
          FUN_0001f010(uVar1,(long)auStack_80);
        }
        *puVar6 = *puVar6 & 0xfffffff0;
      }
      if ((uVar2 >> 4 & 1) != 0) {
        FUN_0001e2b4(&local_300,0x28);
        local_300 = CONCAT44(local_300._4_4_,*(undefined4 *)(puVar5 + -8));
        switch(*(undefined4 *)(puVar5 + -8)) {
        case 0:
          break;
        case 1:
          uStack_2f8 = puVar5[-7];
          break;
        case 2:
          uStack_2f8 = (ulong)*(uint *)(puVar5 + -7);
          break;
        case 3:
          uStack_2f8 = puVar5[-7];
          local_2f0 = puVar5[-6];
          break;
        case 4:
          uStack_2e8 = puVar5[-7];
          local_2f0 = puVar5[-6];
          break;
        default:
          return 1;
        }
        FUN_0001fca8(uVar1,(int *)&local_300);
        *puVar6 = *puVar6 & 0xffffffef;
      }
      if ((uVar2 >> 5 & 1) != 0) {
        uStack_2e8 = puVar5[-5];
        uStack_2f8 = 0;
        local_2f0 = 0;
        local_300 = (ulong)(*(int *)(puVar5 + -8) != 0);
        FUN_0001fe3c(uVar1,(long *)&local_300);
        *puVar6 = *puVar6 & 0xffffffdf;
      }
      if ((uVar2 >> 6 & 1) != 0) {
        local_d8[0] = *(undefined4 *)(puVar5 + -4);
        local_e0 = *(undefined4 *)(puVar5 + -9);
        local_dc = *(undefined1 *)((long)puVar5 + -0x44);
        FUN_0001e2bc(&local_300,puVar5 + -0x59,0x220);
        FUN_0001f78c(uVar1,(int *)&local_300);
        FUN_0001e2bc(auStack_d0,puVar5,0x18);
        if (local_c0 != 0) {
          FUN_0001f708(uVar1,(long)auStack_d0);
        }
        *puVar6 = *puVar6 & 0xffffffbf;
      }
      if (uVar4 < *(uint *)(puVar5 + -0x53)) {
        uVar4 = *(uint *)(puVar5 + -0x53);
      }
    }
    puVar5 = puVar5 + 0x5e;
  }
  puVar6 = &DAT_000d5a5c + uVar3 * 0x334;
  uVar2 = *puVar6;
  if ((uVar2 & 1) != 0) {
    FUN_0001e2b4(&local_300,0x68);
    FUN_0001e2b4(auStack_68,8);
    uStack_2f8 = (&DAT_000d5a78)[uVar3 * 0x19a];
    local_300 = (&DAT_000d5a70)[uVar3 * 0x19a];
    uStack_2e8 = (&DAT_000d5a88)[uVar3 * 0x19a];
    local_2f0 = (&DAT_000d5a80)[uVar3 * 0x19a];
    if ((&DAT_000d5a50)[uVar3 * 0x334] != 0) {
      local_2a8 = 1;
      local_2e0 = (ulong)((&DAT_000d6718)[uVar3 * 0x19a] == 0);
      if ((&DAT_000d5ae0)[uVar3 * 0x334] != 0) {
        local_2d8 = 1;
      }
      if ((&DAT_000d5ae4)[uVar3 * 0x334] != 0) {
        local_2d0 = 1;
      }
      if ((&DAT_000d5ae8)[uVar3 * 0x334] != 0) {
        local_2c8 = 1;
      }
      if ((&DAT_000d5aec)[uVar3 * 0x334] != 0) {
        local_2c0 = 1;
      }
      if ((&DAT_000d5a54)[uVar3 * 0x334] != 0) {
        local_2b0 = 1;
      }
      if ((&DAT_000d5a58)[uVar3 * 0x334] != 0) {
        local_2b8 = 1;
      }
    }
    FUN_0001efa4(uVar1,(long)auStack_68);
    FUN_0001ee2c(uVar1,(long *)&local_300);
    if ((&DAT_000d6718)[uVar3 * 0x19a] != 0) {
      FUN_0001ef20(uVar1,1);
    }
    *puVar6 = *puVar6 & 0xfffffffe;
  }
  if (((uVar2 >> 1 & 1) != 0) && (FUN_0001def0(uVar1), uVar4 != 0)) {
    FUN_0001e2c4(uVar4);
  }
  return 0;
}


//==== FUNC FUN_0001def0 @ 0001def0

undefined8 FUN_0001def0(uint param_1)

{
  long lVar1;
  ulong uVar2;
  undefined4 *puVar3;
  undefined4 *puVar4;
  undefined4 auStack_50 [6];
  long local_38;
  
  local_38 = DAT_00056000;
  FUN_0001e2b4(auStack_50,0x18);
  uVar2 = (ulong)param_1;
  if (1 < param_1) {
    uVar2 = 0;
  }
  puVar3 = &DAT_000d5ae0 + uVar2 * 0x334;
  puVar4 = auStack_50;
  for (lVar1 = 0; lVar1 != 4; lVar1 = lVar1 + 1) {
    *puVar4 = *puVar3;
    puVar3 = puVar3 + 1;
    puVar4 = puVar4 + 1;
  }
  FUN_0002079c();
  lVar1 = DAT_00056000;
  (&DAT_000d5a5c)[uVar2 * 0x334] = (&DAT_000d5a5c)[uVar2 * 0x334] & 0xfffffffd;
  if (lVar1 != local_38) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return 0;
}


//==== FUNC FUN_0001dfb4 @ 0001dfb4

undefined4 FUN_0001dfb4(uint param_1)

{
  if (param_1 < 0x30) {
    return *(undefined4 *)(&DAT_00052b80 + (long)(int)param_1 * 4);
  }
  return 0;
}


//==== FUNC FUN_0001dfd4 @ 0001dfd4

undefined8 FUN_0001dfd4(undefined4 *param_1,long param_2)

{
  undefined4 uVar1;
  undefined4 uVar2;
  uint uVar3;
  ulong uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  ulong uVar7;
  undefined4 *puVar8;
  ulong uVar9;
  undefined4 local_a0 [8];
  undefined4 local_80 [2];
  undefined8 local_78;
  undefined4 local_70;
  undefined4 uStack_6c;
  long local_68;
  
  for (uVar7 = 0; (uVar7 < 0x10 && (*(int *)(param_2 + 0x58 + uVar7 * 4) != 0)); uVar7 = uVar7 + 1)
  {
  }
  *(int *)(param_2 + 0x54) = (int)uVar7;
  uVar3 = FUN_0001dfb4(*(uint *)(param_2 + 8));
  uVar1 = *(undefined4 *)(param_2 + 0x20);
  uVar2 = *(undefined4 *)(param_2 + 0x24);
  *(undefined4 *)(param_2 + 0x24) = 0;
  puVar8 = (undefined4 *)(param_2 + 0x98);
  for (uVar9 = 0; uVar9 != (uVar7 & 0xffffffff); uVar9 = uVar9 + 1) {
    *(undefined4 *)(param_2 + 0x20) = puVar8[-0x10];
    uVar4 = FUN_0001e1bc(param_2,uVar3);
    *puVar8 = (int)uVar4;
    puVar8 = puVar8 + 1;
  }
  *(undefined4 *)(param_2 + 0x20) = uVar1;
  *(undefined4 *)(param_2 + 0x24) = uVar2;
  if (*(int *)(param_2 + 0x54) == 0) {
    uVar6 = 10;
  }
  else {
    uVar1 = *param_1;
    FUN_0001e2b4(param_2 + 0xd8,0x144);
    FUN_0001e2b4(local_a0,0x1c);
    FUN_0001e2b4(local_80,0x20);
    uVar3 = *(uint *)(param_2 + 0x54);
    uVar6 = 0;
    puVar8 = (undefined4 *)(param_2 + 0xdc);
    *(uint *)(param_2 + 0xd8) = uVar3;
    for (uVar7 = 0; uVar7 < uVar3; uVar7 = uVar7 + 1) {
      FUN_00020744();
      param_1[1] = *(undefined4 *)(param_2 + 0x98 + uVar7 * 4);
      FUN_0001096c(1,(byte *)"uDynamicBitClkFreq[%d]=%d\n");
      local_70 = *(undefined4 *)(param_2 + 0x98 + uVar7 * 4);
      uStack_6c = *(undefined4 *)(param_2 + 0x3c);
      local_78 = *(undefined8 *)(param_2 + 0x40);
      local_80[0] = uVar1;
      local_68 = param_2 + 0x2f8;
      uVar5 = FUN_0002076c();
      if ((int)uVar5 != 0) {
        FUN_0001096c(1,(byte *)"DSI Phy timing setup failed.\n");
      }
      uVar5 = FUN_00020728();
      if ((int)uVar5 != 0) {
        FUN_0001096c(0,(byte *)"DSIDriver: DSI%d PLL cannot be locked (Freq:%dHz)!\n");
        uVar6 = 10;
      }
      *puVar8 = 1;
      puVar8[1] = local_a0[0];
      FUN_000207fc();
      uVar3 = *(uint *)(param_2 + 0x54);
      puVar8 = puVar8 + 5;
    }
    *(undefined4 *)(param_2 + 0x20) = *(undefined4 *)(param_2 + (ulong)(uVar3 - 1) * 4 + 0x58);
  }
  return uVar6;
}


//==== FUNC FUN_0001e1bc @ 0001e1bc

ulong FUN_0001e1bc(long param_1,uint param_2)

{
  uint uVar1;
  ulong uVar2;
  ulong uVar3;
  
  uVar2 = (ulong)*(uint *)(param_1 + 0x24);
  if (*(uint *)(param_1 + 0x24) == 0) {
    uVar1 = *(uint *)(param_1 + 0x20);
    if (uVar1 < 0x5f0001) {
      if (uVar1 >> 0x10 < 0xf) {
        uVar1 = 0xf0000;
      }
    }
    else {
      uVar1 = 0x5f0000;
    }
    if (*(int *)(param_1 + 0x1c) == 0) {
      uVar2 = 0;
    }
    else {
      uVar3 = (ulong)(uint)(*(int *)(param_1 + 0x1c) << 0x10);
      uVar2 = 0;
      if (uVar3 != 0) {
        uVar2 = ((ulong)uVar1 * (ulong)param_2 *
                 (ulong)(uint)(*(int *)(param_1 + 0x18) + *(int *)(param_1 + 0x14)) *
                (ulong)(uint)(*(int *)(param_1 + 0x10) + *(int *)(param_1 + 0xc))) / uVar3;
      }
    }
    uVar2 = uVar2 + (uVar2 * *(uint *)(param_1 + 0x34)) / 100 + 7 & 0xfffffffffffffff8;
  }
  return uVar2 & 0xffffffff;
}


//==== FUNC FUN_0001e240 @ 0001e240

undefined8 FUN_0001e240(int param_1,uint *param_2)

{
  undefined4 uStack_24;
  
  FUN_000200ec(param_1,param_2,&uStack_24);
  FUN_00020258(param_1,*param_2);
  return 0;
}


//==== FUNC FUN_0001e280 @ 0001e280

undefined8 FUN_0001e280(int param_1,uint *param_2)

{
  FUN_000203bc(param_1,param_2);
  FUN_000204b0(param_1,*param_2);
  return 0;
}


//==== FUNC FUN_0001e2b4 @ 0001e2b4

void FUN_0001e2b4(undefined8 param_1,ulong param_2)

{
  FUN_00010d04(param_1,param_2 & 0xffffffff);
  return;
}


//==== FUNC FUN_0001e2bc @ 0001e2bc

void FUN_0001e2bc(undefined8 *param_1,undefined8 *param_2,ulong param_3)

{
  thunk_FUN_0000398c(param_1,param_2,param_3 & 0xffffffff);
  return;
}


//==== FUNC FUN_0001e2c4 @ 0001e2c4

void FUN_0001e2c4(int param_1)

{
  FUN_00010d3c(param_1);
  return;
}


//==== FUNC FUN_0001e2cc @ 0001e2cc

void FUN_0001e2cc(undefined4 param_1)

{
  FUN_00010d68(param_1);
  return;
}


//==== FUNC FUN_0001e2d4 @ 0001e2d4

void FUN_0001e2d4(uint param_1,long param_2)

{
  undefined4 uVar1;
  uint uVar2;
  uint uVar3;
  ulong uVar4;
  uint local_88;
  undefined4 local_84;
  uint local_80;
  undefined4 uStack_7c;
  undefined4 local_78;
  uint local_5c;
  undefined4 uStack_58;
  long local_50;
  undefined8 uStack_48;
  
  uVar2 = FUN_0001cf14(param_1);
  uVar1 = *(undefined4 *)(param_2 + 0x1c);
  uVar3 = FUN_0001dfb4(*(uint *)(param_2 + 8));
  FUN_0001e2b4(&local_88,0x58);
  local_78 = 0;
  local_88 = uVar2;
  local_80 = uVar3;
  uStack_7c = uVar1;
  uVar4 = FUN_0001e1bc(param_2,uVar3);
  local_50 = param_2 + 0x2f8;
  uStack_58 = *(undefined4 *)(param_2 + 0x3c);
  uStack_48 = *(undefined8 *)(param_2 + 0x40);
  local_84 = (undefined4)uVar4;
  local_5c = (uint)(*(int *)(param_2 + 0x3cc) == 1);
  FUN_0001dfd4(&local_88,param_2);
  return;
}


//==== FUNC FUN_0001e370 @ 0001e370

undefined8 FUN_0001e370(uint param_1,long param_2)

{
  long *plVar1;
  uint uVar2;
  undefined4 uVar3;
  long *plVar4;
  ulong uVar5;
  undefined8 uVar6;
  long lVar7;
  undefined4 uVar8;
  long lVar9;
  undefined1 auStack_b8 [20];
  int local_a4;
  int iStack_a0;
  uint local_98;
  undefined4 local_94;
  uint local_90;
  undefined4 uStack_8c;
  undefined4 local_88;
  uint local_6c;
  undefined4 uStack_68;
  long local_60;
  undefined8 uStack_58;
  
  uVar2 = FUN_0001cf14(param_1);
  plVar4 = (long *)FUN_00013fcc();
  local_90 = FUN_0001dfb4(*(uint *)(param_2 + 8));
  if (((local_90 < 0x19) && ((1 << (ulong)(local_90 & 0x1f) & 0x1050000U) != 0)) ||
     (plVar4 != (long *)0x0)) {
    uVar3 = *(undefined4 *)(param_2 + 0x1c);
    FUN_0001e2b4(&local_98,0x58);
    FUN_0001e2b4(auStack_b8,0x1c);
    local_88 = 0;
    local_98 = uVar2;
    uStack_8c = uVar3;
    uVar5 = FUN_0001e1bc(param_2,local_90);
    local_60 = param_2 + 0x2f8;
    uStack_68 = *(undefined4 *)(param_2 + 0x3c);
    uStack_58 = *(undefined8 *)(param_2 + 0x40);
    local_94 = (undefined4)uVar5;
    local_6c = (uint)(*(int *)(param_2 + 0x3cc) == 1);
    uVar6 = FUN_00020728();
    if ((int)uVar6 == 0) {
      lVar9 = *(long *)(param_2 + 0x40);
      uVar6 = FUN_0002076c();
      if ((int)uVar6 != 0) {
        FUN_0001096c(1,(byte *)"DSI Phy timing setup failed.\n");
      }
      if (uVar2 == 0) {
        lVar7 = *plVar4;
        uVar3 = 1;
      }
      else {
        uVar3 = 2;
        plVar1 = plVar4 + 2;
        if (*(int *)(param_2 + 0x3cc) != 1) {
          plVar1 = plVar4 + 1;
        }
        lVar7 = *plVar1;
      }
      if (local_a4 != iStack_a0) {
        *(int *)(lVar7 + 0x68) = local_a4;
        *(int *)(lVar7 + 0x6c) = iStack_a0;
        *(int *)(lVar7 + 0x70) = iStack_a0 << 1;
      }
      if (*(int *)(param_2 + 0x38) != 0) {
        *(undefined4 *)(lVar7 + 0x20) = *(undefined4 *)(lVar7 + 0x24);
        *(undefined4 *)(lVar7 + 0x28) = *(undefined4 *)(param_2 + 0x38);
      }
      uVar8 = 1;
      if (lVar9 == 0) {
        uVar8 = 2;
      }
      *(undefined4 *)(lVar7 + 0xec) = uVar8;
      uVar6 = FUN_00013940(uVar3,lVar7);
      if ((int)uVar6 == 0) {
        return uVar6;
      }
      FUN_0001096c(0,(byte *)"DSIDriver: DSI%d clock source cannot be configured.\n");
    }
    else {
      FUN_0001096c(0,(byte *)"DSIDriver: DSI%d PLL cannot be locked (Freq:%dHz)!\n");
    }
    uVar6 = 10;
  }
  else {
    uVar6 = 1;
  }
  return uVar6;
}


//==== FUNC FUN_0001e538 @ 0001e538

undefined8 FUN_0001e538(uint param_1)

{
  uint uVar1;
  undefined8 uVar2;
  int iVar3;
  
  uVar1 = FUN_0001cf14(param_1);
  iVar3 = 1;
  if (uVar1 != 0) {
    iVar3 = 2;
  }
  uVar2 = FUN_00013d60(iVar3);
  if ((int)uVar2 != 0) {
    FUN_0001096c(1,(byte *)"DSIDriver: DSI%d clocks cannot be disabled.\n");
    uVar2 = 10;
  }
  return uVar2;
}


//==== FUNC FUN_0001e574 @ 0001e574

undefined8 FUN_0001e574(int param_1)

{
  if (param_1 == 0) {
    return 0;
  }
  if (param_1 == 1) {
    return 0x2000;
  }
  DAT_000d73f0 = 1;
  return 0;
}


//==== FUNC FUN_0001e5a4 @ 0001e5a4

void FUN_0001e5a4(int param_1)

{
  undefined *puVar1;
  
  puVar1 = &DAT_00094004;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar1 = &DAT_00096004;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  *(undefined4 *)(puVar1 + DAT_000d7c48) = 0;
  FUN_0001e610(param_1);
  FUN_0001fef4(param_1,0);
  FUN_00020074(param_1,0x1f);
  return;
}


//==== FUNC FUN_0001e610 @ 0001e610

void FUN_0001e610(int param_1)

{
  ulong uVar1;
  
  if (param_1 == 0) {
    uVar1 = 0;
  }
  else if (param_1 == 1) {
    uVar1 = 0x2000;
  }
  else {
    uVar1 = 0;
    DAT_000d73f0 = 1;
  }
  *(undefined4 *)((uVar1 | 0x94118) + DAT_000d7c48) = 1;
  *(undefined4 *)((uVar1 | 0x94118) + DAT_000d7c48) = 0;
  *(uint *)((uVar1 | 0x940bc) + DAT_000d7c48) =
       *(uint *)((uVar1 | 0x940bc) + DAT_000d7c48) & 0xfff00000 | 0x4ea60;
  *(undefined4 *)((uVar1 | 0x941ec) + DAT_000d7c48) = 1;
  *(undefined4 *)((uVar1 | 0x941ec) + DAT_000d7c48) = 0;
  return;
}


//==== FUNC FUN_0001e69c @ 0001e69c

void FUN_0001e69c(int param_1,undefined4 *param_2)

{
  undefined *puVar1;
  
  puVar1 = &DAT_000940a8;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar1 = &DAT_000960a8;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  if (param_2 == (undefined4 *)0x0) {
    DAT_000d73f0 = 2;
    return;
  }
  *param_2 = 0;
  if ((*(uint *)(puVar1 + DAT_000d7c48) >> 0x10 & 1) != 0) {
    *param_2 = 0x10000;
  }
  return;
}


//==== FUNC FUN_0001e6f8 @ 0001e6f8

void FUN_0001e6f8(int param_1,uint *param_2)

{
  undefined *puVar1;
  
  puVar1 = &DAT_00094008;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar1 = &DAT_00096008;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  if (param_2 == (uint *)0x0) {
    DAT_000d73f0 = 2;
    return;
  }
  *param_2 = 0;
  *param_2 = *(uint *)(puVar1 + DAT_000d7c48) & 0x7f;
  return;
}


//==== FUNC FUN_0001e750 @ 0001e750

void FUN_0001e750(int param_1,uint param_2)

{
  uint uVar1;
  undefined *puVar2;
  
  puVar2 = &DAT_0009411c;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar2 = &DAT_0009611c;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  uVar1 = -(param_2 & 1) & 0x200 | -(param_2 & 1) & 2 | (param_2 >> 1 & 1) << 2;
  if ((param_2 & 4) != 0) {
    uVar1 = uVar1 | 0x39;
  }
  *(uint *)(puVar2 + DAT_000d7c48) = uVar1;
  return;
}


//==== FUNC FUN_0001e7ac @ 0001e7ac

void FUN_0001e7ac(int param_1,int param_2)

{
  uint uVar1;
  uint uVar2;
  undefined *puVar3;
  
  puVar3 = &DAT_00094004;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar3 = &DAT_00096004;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  uVar2 = *(uint *)(puVar3 + DAT_000d7c48) | (uint)(param_2 == 2);
  uVar1 = uVar2 | 2;
  if (param_2 != 4) {
    uVar1 = uVar2;
  }
  uVar2 = uVar1 | 4;
  if (param_2 != 8) {
    uVar2 = uVar1;
  }
  *(uint *)(puVar3 + DAT_000d7c48) = uVar2;
  return;
}


//==== FUNC FUN_0001e80c @ 0001e80c

void FUN_0001e80c(int param_1,int param_2)

{
  uint uVar1;
  uint uVar2;
  undefined *puVar3;
  
  puVar3 = &DAT_00094004;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar3 = &DAT_00096004;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  uVar2 = *(uint *)(puVar3 + DAT_000d7c48) & 0xfffffffe;
  if (param_2 != 2) {
    uVar2 = *(uint *)(puVar3 + DAT_000d7c48);
  }
  uVar1 = uVar2 & 0xfffffffd;
  if (param_2 != 4) {
    uVar1 = uVar2;
  }
  uVar2 = uVar1 & 0xfffffffb;
  if (param_2 != 8) {
    uVar2 = uVar1;
  }
  *(uint *)(puVar3 + DAT_000d7c48) = uVar2;
  return;
}


//==== FUNC FUN_0001e86c @ 0001e86c

void FUN_0001e86c(int param_1)

{
  undefined *puVar1;
  
  puVar1 = &DAT_00094004;
  if (param_1 != 0) {
    if (param_1 == 1) {
      puVar1 = &DAT_00096004;
    }
    else {
      DAT_000d73f0 = 1;
    }
  }
  *(undefined4 *)(puVar1 + DAT_000d7c48) = 0x1f1;
  return;
}


//==== FUNC FUN_0001e8a8 @ 0001e8a8

void FUN_0001e8a8(int param_1,long *param_2)

{
  uint uVar1;
  ulong uVar2;
  ulong uVar3;
  undefined4 *puVar4;
  
  if (param_2 == (long *)0x0) {
    DAT_000d73f0 = 5;
    return;
  }
  if (param_1 == 0) {
    uVar2 = 0;
  }
  else if (param_1 == 1) {
    uVar2 = 0x2000;
  }
  else {
    uVar2 = 0;
    DAT_000d73f0 = 1;
  }
  *(uint *)((uVar2 | 0x9403c) + DAT_000d7c48) = (uint)(*param_2 != 1) << 0x1a | 0x10000000;
  *(undefined4 *)((uVar2 | 0x9404c) + DAT_000d7c48) = *(undefined4 *)((long)param_2 + 0xc);
  if ((*(byte *)(param_2 + 3) & 1) == 0) {
    *(int *)((uVar2 | 0x94048) + DAT_000d7c48) = (int)param_2[1];
    *(uint *)((uVar2 | 0x9415c) + DAT_000d7c48) =
         *(uint *)((uVar2 | 0x9415c) + DAT_000d7c48) & 0xfffcfff9;
    return;
  }
  puVar4 = (undefined4 *)param_2[2];
  uVar1 = *(int *)((long)param_2 + 0xc) + 3;
  *(uint *)((uVar2 | 0x9415c) + DAT_000d7c48) =
       *(uint *)((uVar2 | 0x9415c) + DAT_000d7c48) | 0x30006;
  for (uVar3 = 0; uVar3 != uVar1 >> 2; uVar3 = uVar3 + 1) {
    *(undefined4 *)((uVar2 | 0x9417c) + DAT_000d7c48) = *puVar4;
    puVar4 = puVar4 + 1;
  }
  if ((uVar1 >> 2 & 1) != 0) {
    *(undefined4 *)((uVar2 | 0x9417c) + DAT_000d7c48) = 0;
  }
  return;
}


//==== FUNC FUN_0001e9cc @ 0001e9cc

byte FUN_0001e9cc(byte *param_1)

{
  byte bVar1;
  long lVar2;
  undefined1 *puVar3;
  long lVar4;
  
  bVar1 = 0;
  puVar3 = &DAT_00052ca2;
  for (lVar2 = 0; lVar2 != 3; lVar2 = lVar2 + 1) {
    for (lVar4 = 0; lVar4 != 8; lVar4 = lVar4 + 1) {
      if ((1 << (ulong)((uint)lVar4 & 0x1f) & (uint)*param_1) != 0) {
        bVar1 = puVar3[lVar4] ^ bVar1;
      }
    }
    puVar3 = puVar3 + 8;
    param_1 = param_1 + 1;
  }
  return bVar1;
}


//==== FUNC FUN_0001ea2c @ 0001ea2c

undefined8 FUN_0001ea2c(long param_1,uint *param_2)

{
  byte *pbVar1;
  byte bVar2;
  undefined8 uVar3;
  
  pbVar1 = (byte *)(param_1 + (ulong)*param_2);
  if ((*pbVar1 < 0x23 && (1L << ((ulong)*pbVar1 & 0x3f) & 0x600060104U) != 0) &&
     (bVar2 = FUN_0001e9cc(pbVar1), bVar2 == pbVar1[3])) {
    uVar3 = 1;
  }
  else {
    uVar3 = 0;
  }
  return uVar3;
}


//==== FUNC FUN_0001ea98 @ 0001ea98

undefined8 FUN_0001ea98(long param_1,int *param_2,int *param_3,uint *param_4)

{
  byte *pbVar1;
  byte bVar2;
  long lVar3;
  
  lVar3 = (long)*param_2;
  while( true ) {
    if (lVar3 < 0) {
      return 0;
    }
    pbVar1 = (byte *)(param_1 + lVar3);
    if (((*pbVar1 == 0x1c || *pbVar1 == 0x1a) &&
        ((-5 - (int)lVar3) + *param_3 == (uint)*(ushort *)(pbVar1 + 1))) &&
       (bVar2 = FUN_0001e9cc(pbVar1), bVar2 == pbVar1[3])) break;
    lVar3 = lVar3 + -1;
  }
  *param_2 = (int)lVar3;
  *param_4 = (uint)*(ushort *)(pbVar1 + 1);
  return 1;
}


//==== FUNC FUN_0001eb48 @ 0001eb48

undefined8 FUN_0001eb48(int param_1,uint *param_2)

{
  undefined8 uVar1;
  long lVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  ulong uVar6;
  uint local_48 [4];
  uint local_38;
  uint local_34;
  uint local_30;
  uint local_2c;
  long local_28;
  
  local_28 = DAT_00056000;
  local_48[1] = 0;
  local_48[2] = 1;
  local_48[0] = 0;
  if (param_1 == 0) {
    uVar6 = 0;
  }
  else if (param_1 == 1) {
    uVar6 = 0x2000;
  }
  else {
    uVar6 = 0;
    DAT_000d73f0 = 1;
  }
  if (*(long *)(param_2 + 2) == 0) {
    uVar1 = 5;
    goto LAB_0001ed50;
  }
  if (*param_2 == 0) {
    uVar1 = 0x17;
    goto LAB_0001ed50;
  }
  FUN_000203bc(param_1,local_48 + 3);
  if ((local_48[3] != 0) && ((local_48[3] >> 6 & 1) == 0)) {
    uVar1 = 0;
    goto LAB_0001ed50;
  }
  uVar4 = *(uint *)((uVar6 | 0x94078) + DAT_000d7c48);
  uVar4 = (uVar4 & 0xff00ff00) >> 8 | (uVar4 & 0xff00ff) << 8;
  local_38 = uVar4 >> 0x10 | uVar4 << 0x10;
  uVar4 = *(uint *)((uVar6 | 0x94074) + DAT_000d7c48);
  uVar4 = (uVar4 & 0xff00ff00) >> 8 | (uVar4 & 0xff00ff) << 8;
  local_34 = uVar4 >> 0x10 | uVar4 << 0x10;
  uVar4 = *(uint *)((uVar6 | 0x94070) + DAT_000d7c48);
  uVar4 = (uVar4 & 0xff00ff00) >> 8 | (uVar4 & 0xff00ff) << 8;
  local_30 = uVar4 >> 0x10 | uVar4 << 0x10;
  uVar4 = *(uint *)((uVar6 | 0x9406c) + DAT_000d7c48);
  local_48[1] = 0xf;
  local_48[2] = 0xc;
  uVar4 = (uVar4 & 0xff00ff00) >> 8 | (uVar4 & 0xff00ff) << 8;
  local_2c = uVar4 >> 0x10 | uVar4 << 0x10;
  lVar2 = FUN_0001ea2c((long)&local_38,local_48 + 2);
  if (lVar2 == 0) {
    local_48[2] = 10;
    lVar2 = FUN_0001ea98((long)&local_38,(int *)(local_48 + 2),(int *)(local_48 + 1),local_48);
    if (lVar2 == 0) {
      uVar1 = 0x16;
      local_48[1] = 0;
      local_48[2] = 1;
    }
    else {
      if ((param_2[6] & 1) == 0) {
        local_48[2] = local_48[2] + 4;
        uVar4 = 0xd;
        local_48[1] = 0xd;
      }
      else {
        uVar4 = 0xf;
      }
      uVar3 = local_48[2];
      if (local_48[2] <= uVar4) goto LAB_0001ece4;
      uVar1 = 0;
    }
    param_2[4] = 0;
    param_2[5] = 0;
  }
  else {
    local_48[0] = 2;
    if ((param_2[6] & 1) == 0) {
      uVar4 = 0xe;
      local_48[1] = 0xe;
      local_48[2] = 0xd;
      uVar3 = 0xd;
    }
    else {
      uVar4 = 0xf;
      uVar3 = 0xc;
    }
LAB_0001ece4:
    uVar5 = *param_2;
    uVar4 = (uVar4 - uVar3) + 1;
    param_2[4] = uVar4;
    param_2[5] = local_48[0];
    if (uVar5 < uVar4) {
      uVar1 = 0x17;
      param_2[4] = uVar5;
      uVar4 = uVar5;
    }
    else {
      uVar1 = 0;
    }
    uVar6 = 0;
    while (uVar5 = (uint)uVar6, uVar5 < uVar4) {
      if (uVar5 < *param_2 && uVar3 < 0x10) {
        *(undefined1 *)(*(long *)(param_2 + 2) + uVar6) =
             *(undefined1 *)((long)local_48 + (ulong)uVar3 + 0x10);
        uVar4 = param_2[4];
      }
      uVar3 = uVar3 + 1;
      uVar6 = (ulong)(uVar5 + 1);
    }
  }
LAB_0001ed50:
  if (DAT_00056000 != local_28) {
                    /* WARNING: Subroutine does not return */
    FUN_000010d8();
  }
  return uVar1;
}


//==== FUNC FUN_0001ed78 @ 0001ed78

void FUN_0001ed78(int param_1,int param_2)

{
  ulong uVar1;
  
  if (param_1 == 0) {
    uVar1 = 0;
  }
  else if (param_1 == 1) {
    uVar1 = 0x2000;
  }
  else {
    uVar1 = 0;
    DAT_000d73f0 = 1;
  }
  if (param_2 == 3) {
    *(undefined4 *)((uVar1 | 0x94098) + DAT_000d7c48) = 1;
    return;
  }
  if (param_2 == 1) {
    *(undefined4 *)((uVar1 | 0x94090) + DAT_000d7c48) = 1;
    return;
  }
  DAT_000d73f0 = 1;
  return;
}


//==== FUNC FUN_0001ee00 @ 0001ee00

void FUN_0001ee00(uint *param_1)

{
  uint uVar1;
  
  uVar1 = *(uint *)(&DAT_00094000 + DAT_000d7c48);
  if (param_1 != (uint *)0x0) {
    *param_1 = uVar1 >> 0x1c;
    param_1[1] = uVar1 >> 0x10 & 0xfff;
    param_1[2] = uVar1 & 0xffff;
  }
  return;
}


//==== FUNC FUN_0001ee2c @ 0001ee2c

void FUN_0001ee2c(int param_1,long *param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if (param_2 == (long *)0x0) {
    DAT_000d73f0 = 5;
  }
  else {
    *(uint *)(&DAT_00094004 + lVar1 + DAT_000d7c48) =
         (uint)(*param_2 == 0) << 0x1c | (uint)(param_2[1] == 1) << 0x1a |
         (uint)(param_2[2] == 1) << 0x18 | (uint)(param_2[3] == 1) << 0x14 |
         (uint)(param_2[4] == 1) << 8 | (uint)(param_2[8] == 1) << 7 | (uint)(param_2[7] == 1) << 6
         | (uint)(param_2[6] == 1) << 5 | (uint)(param_2[5] == 1) << 4 |
         (uint)(param_2[9] == 1) << 2 | (uint)(param_2[10] == 1) << 1 | (uint)(param_2[0xb] == 1);
  }
  return;
}


//==== FUNC FUN_0001ef20 @ 0001ef20

void FUN_0001ef20(int param_1,long param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  *(uint *)(&DAT_000942d8 + lVar1 + DAT_000d7c48) =
       *(uint *)(&DAT_000942d8 + lVar1 + DAT_000d7c48) & 0xfffffffe | (uint)(param_2 == 1);
  return;
}


//==== FUNC FUN_0001ef6c @ 0001ef6c

void FUN_0001ef6c(int param_1,undefined4 param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  *(undefined4 *)(&DAT_000941f8 + lVar1 + DAT_000d7c48) = param_2;
  return;
}


//==== FUNC FUN_0001efa4 @ 0001efa4

void FUN_0001efa4(int param_1,long param_2)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  
  lVar3 = FUN_0001e574(param_1);
  if (param_2 == 0) {
    DAT_000d73f0 = 5;
  }
  else {
    uVar2 = *(uint *)(lVar3 + 0x940ac + DAT_000d7c48);
    uVar1 = uVar2;
    if (*(int *)(param_2 + 4) == 1) {
      uVar1 = uVar2 | 0x10000000;
    }
    uVar2 = uVar2 & 0xefffffff;
    if (*(int *)(param_2 + 4) != 2) {
      uVar2 = uVar1;
    }
    *(uint *)(DAT_000d7c48 + lVar3 + 0x940ac) = uVar2;
  }
  return;
}


//==== FUNC FUN_0001f010 @ 0001f010

void FUN_0001f010(int param_1,long param_2)

{
  uint uVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  long lVar5;
  
  lVar5 = FUN_0001e574(param_1);
  if (param_2 == 0) {
    DAT_000d73f0 = 5;
  }
  else {
    uVar1 = *(uint *)(param_2 + 0xc);
    uVar3 = *(uint *)(param_2 + 0x10);
    iVar2 = *(int *)(param_2 + 4);
    uVar4 = *(uint *)(param_2 + 8);
    *(undefined4 *)(&DAT_000942a4 + lVar5 + DAT_000d7c48) = 0;
    *(uint *)(&DAT_000942a0 + lVar5 + DAT_000d7c48) =
         (uVar4 & 3) << 6 | iVar2 << 0x10 | (uVar1 & 3) << 4 | uVar3 & 1 | 0xb00;
  }
  return;
}


//==== FUNC FUN_0001f08c @ 0001f08c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_0001f08c(int param_1,long param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  int iVar7;
  int iVar8;
  ushort uVar9;
  long lVar10;
  long lVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  uint uVar16;
  uint local_60;
  uint uStack_5c;
  uint uStack_58;
  uint uStack_54;
  uint local_50;
  
  lVar10 = FUN_0001e574(param_1);
  if (param_2 == 0) {
    DAT_000d73f0 = 5;
    return;
  }
  iVar1 = *(int *)(param_2 + 0xc);
  iVar2 = *(int *)(param_2 + 0x14);
  lVar11 = FUN_0001e574(param_1);
  iVar3 = *(int *)(param_2 + 600);
  iVar4 = *(int *)(param_2 + 0x268);
  iVar5 = *(int *)(param_2 + 0x260);
  iVar6 = *(int *)(param_2 + 0x26c);
  uVar16 = *(int *)(param_2 + 0x25c) + iVar3;
  iVar7 = *(int *)(param_2 + 0x270);
  uVar15 = *(uint *)(param_2 + 0x274);
  iVar8 = *(int *)(param_2 + 0x27c);
  uVar9 = *(ushort *)(param_2 + 0x278);
  uVar13 = *(uint *)(param_2 + 0x264);
  *(uint *)(&DAT_00094024 + lVar11 + DAT_000d7c48) =
       uVar16 & 0xffff | (iVar3 + iVar1 + *(int *)(param_2 + 0x25c)) * 0x10000;
  uVar14 = iVar6 + iVar4;
  *(uint *)(&DAT_00094028 + lVar11 + DAT_000d7c48) =
       uVar14 & 0xffff | (iVar4 + iVar2 + iVar6) * 0x10000;
  *(uint *)(&DAT_0009402c + lVar11 + DAT_000d7c48) =
       (uVar14 + iVar2 + iVar7) * 0x10000 - 0x10000 | iVar1 + uVar16 + iVar5 + 0xffff & 0xffff;
  *(uint *)(&DAT_00094030 + lVar11 + DAT_000d7c48) = uVar13 & 0xffff | (uVar13 + iVar3) * 0x10000;
  *(uint *)(&DAT_00094034 + lVar11 + DAT_000d7c48) = (uint)uVar9 | iVar8 << 0x10;
  *(uint *)(&DAT_00094038 + lVar11 + DAT_000d7c48) = uVar15 & 0xffff | (uVar15 + iVar4) * 0x10000;
  iVar1 = *(int *)(param_2 + 0x220);
  uVar16 = (uint)(*(long *)(param_2 + 0x228) == 1) << 0x1c |
           (uint)(*(long *)(param_2 + 0x230) == 1) << 0x18 |
           (uint)(*(long *)(param_2 + 0x238) == 1) << 0x14 |
           (uint)(*(long *)(param_2 + 0x240) == 1) << 0x10 |
           (uint)(*(long *)(param_2 + 0x248) == 1) << 0xf |
           (uint)(*(long *)(param_2 + 0x250) == 1) << 0xc;
  if (iVar1 == 2) {
    uVar16 = uVar16 | 0x200;
  }
  else if (iVar1 == 1) {
    uVar16 = uVar16 | 0x100;
  }
  else if (iVar1 != 0) {
    DAT_000d73f0 = 3;
    return;
  }
  FUN_0001e2b4(&local_60,0x18);
  switch(*(undefined4 *)(param_2 + 8)) {
  case 0x12:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    uVar15 = 0;
    uVar14 = 0;
    break;
  case 0x13:
    uVar14 = 0;
    uVar15 = 0x1000;
    goto LAB_0001f4fc;
  case 0x14:
    uVar14 = 0;
    uVar15 = 0x2000;
    goto LAB_0001f528;
  case 0x15:
    uVar14 = 0;
    uVar15 = 0x3000;
    goto LAB_0001f554;
  case 0x16:
    uVar14 = 0;
    uVar15 = 0x4000;
    goto LAB_0001f580;
  case 0x17:
    uVar14 = 0;
    uVar15 = 0x5000;
    goto LAB_0001f5ac;
  case 0x18:
    uVar15 = 0;
    uVar14 = 0x10;
    goto LAB_0001f5d8;
  case 0x19:
    uVar14 = 0x10;
    uVar15 = 0x1000;
    goto LAB_0001f604;
  case 0x1a:
    uVar14 = 0x10;
    uVar15 = 0x2000;
    goto LAB_0001f630;
  case 0x1b:
    uVar14 = 0x10;
    uVar15 = 0x3000;
    goto LAB_0001f65c;
  case 0x1c:
    uVar14 = 0x10;
    uVar15 = 0x4000;
    goto LAB_0001f688;
  case 0x1d:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    uVar14 = 0x10;
    uVar15 = 0x5000;
    break;
  default:
    uStack_58 = uStack_58 & 1;
    uVar14 = (local_60 & 7) << 4;
    uVar15 = (uStack_5c & 7) << 0xc;
    DAT_000d73f0 = 3;
    uVar13 = (uStack_54 & 1) << 4;
    uVar12 = (local_50 & 1) << 8;
    break;
  case 0x24:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    uVar15 = 0;
    uVar14 = 0x30;
    break;
  case 0x25:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    uVar14 = 0x30;
    uVar15 = 0x1000;
    break;
  case 0x26:
    uVar14 = 0x30;
    uVar15 = 0x2000;
LAB_0001f4fc:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x27:
    uVar14 = 0x30;
    uVar15 = 0x3000;
LAB_0001f528:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x28:
    uVar14 = 0x30;
    uVar15 = 0x4000;
LAB_0001f554:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x29:
    uVar14 = 0x30;
    uVar15 = 0x5000;
LAB_0001f580:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2a:
    uVar15 = 0;
    uVar14 = 0x40;
LAB_0001f5ac:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2b:
    uVar14 = 0x40;
    uVar15 = 0x1000;
LAB_0001f5d8:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2c:
    uVar14 = 0x40;
    uVar15 = 0x2000;
LAB_0001f604:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2d:
    uVar14 = 0x40;
    uVar15 = 0x3000;
LAB_0001f630:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2e:
    uVar14 = 0x40;
    uVar15 = 0x4000;
LAB_0001f65c:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
    break;
  case 0x2f:
    uVar14 = 0x40;
    uVar15 = 0x5000;
LAB_0001f688:
    uVar12 = 0;
    uVar13 = 0;
    uStack_58 = 0;
  }
  lVar10 = lVar10 + 0x94010;
  *(uint *)(lVar10 + DAT_000d7c48) = uVar14 | uVar16 | *(uint *)(param_2 + 4) & 3;
  *(uint *)(lVar10 + DAT_000d7c48 + 0x10) = uStack_58 | uVar15 | uVar13 | uVar12;
  *(uint *)(lVar10 + DAT_000d7c48 + 0xbc) =
       *(uint *)(lVar10 + DAT_000d7c48 + 0xbc) & 0xfffffffe | (uint)(*(long *)(param_2 + 0x28) != 1)
  ;
  return;
}


//==== FUNC FUN_0001f708 @ 0001f708

void FUN_0001f708(int param_1,long param_2)

{
  ushort uVar1;
  long lVar2;
  
  lVar2 = FUN_0001e574(param_1);
  if (param_2 == 0) {
    DAT_000d73f0 = 5;
  }
  else {
    uVar1 = *(ushort *)(param_2 + 4);
    lVar2 = lVar2 + 0x942a8;
    *(uint *)(lVar2 + DAT_000d7c48) =
         (*(uint *)(param_2 + 0xc) & 3) << 4 | (*(uint *)(param_2 + 8) & 3) << 6 |
         *(uint *)(param_2 + 0x10) & 1 | 0x3900;
    *(uint *)(lVar2 + DAT_000d7c48 + 4) = (uint)uVar1;
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 8) = 0;
  }
  return;
}


//==== FUNC FUN_0001f78c @ 0001f78c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_0001f78c(int param_1,int *param_2)

{
  uint uVar1;
  int iVar2;
  uint uVar3;
  byte bVar4;
  long lVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint local_40;
  uint uStack_3c;
  uint uStack_38;
  uint uStack_34;
  uint local_30;
  
  lVar5 = FUN_0001e574(param_1);
  if (param_2 == (int *)0x0) {
    DAT_000d73f0 = 5;
    return;
  }
  FUN_0001e2b4(&local_40,0x18);
  uVar9 = 0x50000;
  switch(param_2[2]) {
  case 0x12:
    local_40 = 6;
    break;
  case 0x13:
    local_40 = 6;
    goto LAB_0001f9f4;
  case 0x14:
    local_40 = 6;
    goto LAB_0001fa20;
  case 0x15:
    local_40 = 6;
    goto LAB_0001fa4c;
  case 0x16:
    local_40 = 6;
    goto LAB_0001fa78;
  case 0x17:
    local_40 = 6;
    goto LAB_0001faa4;
  case 0x18:
    local_40 = 7;
    goto LAB_0001fad0;
  case 0x19:
    local_40 = 7;
    goto LAB_0001faf8;
  case 0x1a:
    local_40 = 7;
    goto LAB_0001fb24;
  case 0x1b:
    local_40 = 7;
    goto LAB_0001fb50;
  case 0x1c:
    local_40 = 7;
    goto LAB_0001fb7c;
  case 0x1d:
    local_40 = 7;
    goto LAB_0001fba8;
  default:
    local_40 = local_40 & 0xf;
    uVar9 = (uStack_3c & 7) << 0x10;
    uVar8 = (uStack_38 & 1) << 4;
    DAT_000d73f0 = 3;
    uVar7 = (uStack_34 & 1) << 8;
    uVar6 = (local_30 & 1) << 0xc;
    goto LAB_0001fbb0;
  case 0x24:
    local_40 = 8;
    break;
  case 0x25:
    local_40 = 8;
LAB_0001f9f4:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x10000;
    goto LAB_0001fbb0;
  case 0x26:
    local_40 = 8;
LAB_0001fa20:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x20000;
    goto LAB_0001fbb0;
  case 0x27:
    local_40 = 8;
LAB_0001fa4c:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x30000;
    goto LAB_0001fbb0;
  case 0x28:
    local_40 = 8;
LAB_0001fa78:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x40000;
    goto LAB_0001fbb0;
  case 0x29:
    local_40 = 8;
LAB_0001faa4:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    goto LAB_0001fbb0;
  case 0x2a:
    local_40 = 9;
LAB_0001fad0:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0;
    goto LAB_0001fbb0;
  case 0x2b:
    local_40 = 9;
LAB_0001faf8:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x10000;
    goto LAB_0001fbb0;
  case 0x2c:
    local_40 = 9;
LAB_0001fb24:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x20000;
    goto LAB_0001fbb0;
  case 0x2d:
    local_40 = 9;
LAB_0001fb50:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x30000;
    goto LAB_0001fbb0;
  case 0x2e:
    local_40 = 9;
LAB_0001fb7c:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    uVar9 = 0x40000;
    goto LAB_0001fbb0;
  case 0x2f:
    local_40 = 9;
LAB_0001fba8:
    uVar6 = 0;
    uVar7 = 0;
    uVar8 = 0;
    goto LAB_0001fbb0;
  }
  uVar6 = 0;
  uVar7 = 0;
  uVar8 = 0;
  uVar9 = 0;
LAB_0001fbb0:
  uVar1 = param_2[0x88];
  if (*param_2 == 2) {
    iVar2 = param_2[0x14];
    uVar3 = param_2[1];
    bVar4 = *(byte *)(param_2 + 0x89);
    *(uint *)(lVar5 + 0x94040 + DAT_000d7c48 + 0x1c) =
         (uint)*(ushort *)(param_2 + 0x13) | param_2[0x12] << 0x10;
    *(uint *)(lVar5 + 0x94040 + DAT_000d7c48 + 0x18) =
         iVar2 << 0x10 | (uVar3 & 3) << 8 | bVar4 & 0x3f;
  }
  lVar5 = lVar5 + 0x94040;
  *(undefined4 *)(lVar5 + DAT_000d7c48 + 4) = 0x13c2c;
  *(uint *)(lVar5 + DAT_000d7c48) = local_40 | (uVar1 & 0xf) << 0x14 | uVar9 | uVar8 | uVar7 | uVar6
  ;
  *(uint *)(lVar5 + DAT_000d7c48 + 0x178) = *(uint *)(lVar5 + DAT_000d7c48 + 0x178) | 0x10000;
  *(uint *)(lVar5 + DAT_000d7c48 + 0x8c) =
       *(uint *)(lVar5 + DAT_000d7c48 + 0x8c) & 0xfffffffe | (uint)(*(long *)(param_2 + 10) != 1);
  uVar9 = 0;
  if (param_2[0x8a] != 0) {
    uVar9 = param_2[0x8a] & 0x3ffU | 0x1000;
  }
  *(uint *)(lVar5 + DAT_000d7c48 + 0x154) = uVar9;
  return;
}


//==== FUNC FUN_0001fca8 @ 0001fca8

void FUN_0001fca8(int param_1,int *param_2)

{
  int iVar1;
  int iVar2;
  ushort uVar3;
  long lVar4;
  uint uVar5;
  
  lVar4 = FUN_0001e574(param_1);
  if (param_2 == (int *)0x0) {
    DAT_000d73f0 = 5;
  }
  else {
    iVar1 = *param_2;
    if (iVar1 != 0) {
      if (iVar1 - 1U < 4) {
        iVar2 = param_2[6];
        uVar3 = *(ushort *)(param_2 + 7);
        uVar5 = param_2[4] << 0x14 | (param_2[2] & 1U) << 7 | (param_2[5] & 0xfffU) << 8 |
                param_2[8] & 0xfU;
        switch(iVar1) {
        case 2:
          uVar5 = uVar5 | 0x10;
          break;
        case 3:
          uVar5 = uVar5 | 0x20;
          break;
        case 4:
          uVar5 = uVar5 | 0x30;
        }
        *(uint *)(lVar4 + 0x94088 + DAT_000d7c48) = uVar5;
        *(uint *)(lVar4 + 0x94088 + DAT_000d7c48 + 4) = (uint)uVar3 | iVar2 << 0x10;
      }
      else {
        DAT_000d73f0 = 2;
      }
    }
  }
  return;
}


//==== FUNC FUN_0001fd70 @ 0001fd70

void FUN_0001fd70(int param_1,uint param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if (param_2 < 6) {
    *(uint *)(&DAT_00094084 + DAT_000d7c48 + lVar1) =
         *(uint *)(&DAT_00094084 + DAT_000d7c48 + lVar1) & 0xfffffff0 |
         *(uint *)(&DAT_000531c0 + (ulong)param_2 * 4) & 0xf;
  }
  else {
    DAT_000d73f0 = 2;
  }
  return;
}


//==== FUNC FUN_0001fdd4 @ 0001fdd4

void FUN_0001fdd4(int param_1,undefined4 *param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if ((*(uint *)(&DAT_00094084 + lVar1 + DAT_000d7c48) & 0xf) < 7) {
    *param_2 = *(undefined4 *)
                (&DAT_000531d8 + (ulong)(*(uint *)(&DAT_00094084 + lVar1 + DAT_000d7c48) & 0xf) * 4)
    ;
  }
  else {
    *param_2 = 0;
    DAT_000d73f0 = 2;
  }
  return;
}


//==== FUNC FUN_0001fe3c @ 0001fe3c

void FUN_0001fe3c(int param_1,long *param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if (param_2 == (long *)0x0) {
    DAT_000d73f0 = 5;
  }
  else {
    if (*(uint *)(param_2 + 3) < 4) {
      *(uint *)(&DAT_00094084 + lVar1 + DAT_000d7c48) =
           (uint)(param_2[2] == 1) << 0x18 | (uint)(param_2[1] == 1) << 0x1c |
           (uint)(*param_2 == 1) << 0x1f |
           (*(uint *)(&DAT_00052fb0 + (ulong)*(uint *)(param_2 + 3) * 4) & 7) << 4;
      FUN_0001fd70(param_1,*(uint *)((long)param_2 + 0x1c));
      return;
    }
    DAT_000d73f0 = 2;
  }
  return;
}


//==== FUNC FUN_0001fef4 @ 0001fef4

void FUN_0001fef4(int param_1,uint param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if ((param_2 & 0xffffffe0) == 0) {
    *(uint *)(&DAT_00094110 + lVar1 + DAT_000d7c48) =
         (param_2 >> 3 & 1) << 0x19 |
         (param_2 & 2) << 8 | (param_2 & 1) << 1 | (param_2 >> 2 & 1) << 0x11 |
         (param_2 >> 4 & 1) << 0x15;
  }
  else {
    DAT_000d73f0 = 3;
  }
  return;
}


//==== FUNC FUN_0001ff68 @ 0001ff68

void FUN_0001ff68(int param_1,uint *param_2)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = FUN_0001e574(param_1);
  if (param_2 == (uint *)0x0) {
    DAT_000d73f0 = 5;
  }
  else {
    uVar1 = *(uint *)(&DAT_00094110 + lVar2 + DAT_000d7c48);
    *param_2 = uVar1 >> 8 & 2 | uVar1 >> 1 & 1 | uVar1 >> 0xf & 4 | uVar1 >> 0x16 & 8 |
               uVar1 >> 0x11 & 0x10;
  }
  return;
}


//==== FUNC FUN_0001ffe8 @ 0001ffe8

void FUN_0001ffe8(int param_1,uint *param_2,undefined4 *param_3)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = FUN_0001e574(param_1);
  if ((param_2 == (uint *)0x0) || (param_3 == (undefined4 *)0x0)) {
    DAT_000d73f0 = 5;
  }
  else {
    *param_3 = 0;
    uVar1 = *(uint *)(&DAT_00094110 + lVar2 + DAT_000d7c48);
    *param_2 = uVar1 >> 7 & 2 | uVar1 & 1 | uVar1 >> 0xe & 4 | uVar1 >> 0x10 & 0x10 |
               uVar1 >> 0x15 & 8;
  }
  return;
}


//==== FUNC FUN_00020074 @ 00020074

void FUN_00020074(int param_1,uint param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  if ((param_2 & 0xffffffe0) != 0) {
    DAT_000d73f0 = 4;
  }
  *(uint *)(&DAT_00094110 + DAT_000d7c48 + lVar1) =
       param_2 & 1 | (param_2 >> 1 & 1) << 8 | (param_2 >> 2 & 1) << 0x10 |
       (param_2 >> 4 & 1) << 0x14 | (param_2 >> 3 & 1) << 0x18 |
       *(uint *)(&DAT_00094110 + DAT_000d7c48 + lVar1);
  return;
}


//==== FUNC FUN_000200ec @ 000200ec

void FUN_000200ec(int param_1,uint *param_2,undefined4 *param_3)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  long lVar5;
  
  lVar5 = FUN_0001e574(param_1);
  if ((param_2 == (uint *)0x0) || (param_3 == (undefined4 *)0x0)) {
    DAT_000d73f0 = 1;
  }
  else {
    *param_3 = 0;
    lVar5 = lVar5 + DAT_000d7c48;
    uVar1 = *(uint *)(&DAT_000940b4 + lVar5);
    uVar2 = *(uint *)(&DAT_0009400c + lVar5);
    uVar3 = *(uint *)(&DAT_000940c0 + lVar5);
    uVar4 = *(uint *)(&DAT_00094068 + lVar5);
    *param_2 = uVar1 >> 0xf & 2 | uVar1 & 0x10 | uVar1 >> 10 & 4 | uVar1 >> 5 & 8 | (uVar1 & 1) << 5
               | uVar2 >> 8 & 0x40 | uVar2 >> 0xb & 0x80 | uVar2 >> 0xe & 0x100 |
               uVar2 >> 0x11 & 0x200 | uVar2 >> 0x14 & 0x400 | (uVar2 & 8) << 8 | (uVar2 & 1) << 0xc
               | (uVar2 & 0x80) << 6 | (uVar2 & 0x400) << 4 | (uVar3 & 0x100) << 8 |
               (uVar3 & 1) << 0x11 | (uVar3 & 0x10) << 0xe | uVar4 >> 5 & 0x80000 |
               uVar4 >> 3 & 0x100000 | (uVar4 & 0x100000) << 1 | (uVar4 & 0x20000) << 5 |
               (uVar4 & 0x10000) << 7;
  }
  return;
}


//==== FUNC FUN_00020258 @ 00020258

void FUN_00020258(int param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  long lVar4;
  
  uVar2 = param_2 >> 8;
  lVar4 = FUN_0001e574(param_1);
  uVar3 = (param_2 & 0x40) << 8 | (param_2 >> 7 & 1) << 0x12 | (uVar2 & 1) << 0x16 |
          (param_2 >> 9 & 1) << 0x1a | (param_2 >> 10 & 1) << 0x1e | uVar2 & 8 | param_2 >> 0xc & 1
          | param_2 >> 6 & 0x80 | param_2 >> 4 & 0x400;
  uVar1 = (param_2 >> 1 & 1) << 0x10 | (param_2 >> 2 & 1) << 0xc |
          param_2 & 0x10 | (param_2 >> 3 & 1) << 8 | param_2 >> 5 & 1;
  if (uVar1 != 0) {
    *(uint *)(&DAT_000940b4 + lVar4 + DAT_000d7c48) = uVar1;
  }
  uVar1 = (param_2 & 0x80000) << 5 | (param_2 >> 0x14 & 1) << 0x17 | param_2 >> 1 & 0x100000 |
          param_2 >> 5 & 0x20000 | param_2 >> 7 & 0x10000;
  uVar2 = uVar2 & 0x100 | param_2 >> 0x11 & 1 | param_2 >> 0xe & 0x10;
  if (uVar3 != 0) {
    *(uint *)(&DAT_0009400c + DAT_000d7c48 + lVar4) = uVar3;
  }
  if (uVar2 != 0) {
    *(uint *)(&DAT_000940c0 + lVar4 + DAT_000d7c48) = uVar2;
  }
  if (uVar1 != 0) {
    *(uint *)(&DAT_00094068 + DAT_000d7c48 + lVar4) =
         *(uint *)(&DAT_00094068 + DAT_000d7c48 + lVar4) & uVar1;
    *(undefined4 *)(&DAT_00094068 + DAT_000d7c48 + lVar4) = 0;
  }
  return;
}


//==== FUNC FUN_000203bc @ 000203bc

void FUN_000203bc(int param_1,uint *param_2)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = FUN_0001e574(param_1);
  if (param_2 == (uint *)0x0) {
    DAT_000d73f0 = 2;
  }
  else {
    *param_2 = 0;
    uVar1 = *(uint *)(&DAT_00094068 + lVar2 + DAT_000d7c48);
    *param_2 = uVar1 & 0x80 | uVar1 >> 0xf & 1 | uVar1 >> 0xc & 2 | uVar1 >> 10 & 4 | uVar1 >> 8 & 8
               | uVar1 >> 6 & 0x10 | uVar1 >> 4 & 0x20 | uVar1 >> 2 & 0x40 | (uVar1 & 0x40) << 2 |
               (uVar1 & 0x20) << 4 | (uVar1 & 0x10) << 6 | (uVar1 & 8) << 8 | (uVar1 & 4) << 10 |
               (uVar1 & 2) << 0xc | (uVar1 & 1) << 0xe;
  }
  return;
}


//==== FUNC FUN_000204b0 @ 000204b0

void FUN_000204b0(int param_1,uint param_2)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = FUN_0001e574(param_1);
  uVar1 = (param_2 & 1) << 0xf | (param_2 >> 1 & 1) << 0xd | (param_2 >> 2 & 1) << 0xc |
          (param_2 >> 3 & 1) << 0xb | param_2 & 0x80 | (param_2 >> 4 & 1) << 10 |
          (param_2 & 0x20) << 4 | (param_2 & 0x40) << 2 | param_2 >> 2 & 0x40 | param_2 >> 4 & 0x20
          | param_2 >> 6 & 0x10 | param_2 >> 8 & 8 | param_2 >> 10 & 4 | param_2 >> 0xc & 2 |
          param_2 >> 0xe & 1;
  if (uVar1 != 0) {
    *(uint *)(&DAT_00094068 + DAT_000d7c48 + lVar2) =
         *(uint *)(&DAT_00094068 + DAT_000d7c48 + lVar2) & uVar1;
    *(undefined4 *)(&DAT_00094068 + DAT_000d7c48 + lVar2) = 0;
  }
  return;
}


//==== FUNC FUN_00020594 @ 00020594

void FUN_00020594(void)

{
  uint uVar1;
  uint local_20;
  int local_1c;
  
  FUN_0001ee00(&local_20);
  if ((local_20 == 2) && (local_1c == 3)) {
    uVar1 = *DAT_000d7c48 >> 0x10 & 0xfff;
    if ((*DAT_000d7c48 & 0xf0000000) == 0x50000000 && (uVar1 == 3 || uVar1 == 4)) {
      DAT_000d7438 = &UNK_00021ac8;
      DAT_000d7440 = &UNK_00021ad0;
      DAT_000d7448 = &LAB_00021ad8;
      DAT_000d7428 = FUN_0002134c;
      DAT_000d7418 = FUN_000208a8;
      DAT_000d7430 = &LAB_00021abc;
      DAT_000d7420 = FUN_000209cc;
      DAT_000d7410 = &LAB_000208a0;
      DAT_000d7408 = &LAB_0002089c;
      DAT_000d7400 = FUN_00020818;
      DAT_000d73f8 = &DAT_00021ac4;
    }
    else {
      DAT_000d73f8 = (undefined *)0x0;
      DAT_000d7438 = (undefined *)0x0;
      DAT_000d7440 = (undefined *)0x0;
      DAT_000d7400 = (code *)0x0;
      DAT_000d7408 = (undefined1 *)0x0;
      DAT_000d7410 = (undefined1 *)0x0;
      DAT_000d7420 = (code *)0x0;
      DAT_000d7430 = (undefined1 *)0x0;
      DAT_000d7418 = (code *)0x0;
      DAT_000d7428 = (code *)0x0;
      DAT_000d7448 = (undefined1 *)0x0;
    }
  }
  else {
    FUN_0001e2b4(&DAT_000d73f8,0x58);
    FUN_0001096c(0,(byte *)"HAL_DSI_PhyFxnsInit, Wrong version, maj=%d minor=%d\n");
  }
  return;
}


//==== FUNC FUN_000206d8 @ 000206d8

void FUN_000206d8(void)

{
  if (DAT_000d7400 == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x000206e8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_000d7400)();
  return;
}


//==== FUNC FUN_000206f0 @ 000206f0

undefined8 FUN_000206f0(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7410 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00020700. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7410)();
  return uVar1;
}


//==== FUNC FUN_0002070c @ 0002070c

undefined8 FUN_0002070c(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7418 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x0002071c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7418)();
  return uVar1;
}


//==== FUNC FUN_00020728 @ 00020728

undefined8 FUN_00020728(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7420 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00020738. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7420)();
  return uVar1;
}


//==== FUNC FUN_00020744 @ 00020744

undefined8 FUN_00020744(void)

{
  if (DAT_000d7408 != (code *)0x0) {
    (*DAT_000d7408)();
  }
  return 0;
}


//==== FUNC FUN_0002076c @ 0002076c

undefined8 FUN_0002076c(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7428 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x0002077c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7428)();
  return uVar1;
}


//==== FUNC FUN_00020788 @ 00020788

void FUN_00020788(void)

{
  if (DAT_000d73f8 == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00020794. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_000d73f8)();
  return;
}


//==== FUNC FUN_0002079c @ 0002079c

undefined8 FUN_0002079c(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7438 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x000207ac. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7438)();
  return uVar1;
}


//==== FUNC FUN_000207b8 @ 000207b8

undefined8 FUN_000207b8(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7440 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x000207c8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7440)();
  return uVar1;
}


//==== FUNC FUN_000207d4 @ 000207d4

int FUN_000207d4(float param_1)

{
  int iVar1;
  
  iVar1 = (int)param_1;
  if (0.0 < param_1 - (float)iVar1) {
    return iVar1 + 1;
  }
  if (param_1 - (float)iVar1 < 0.0) {
    iVar1 = iVar1 + -1;
  }
  return iVar1;
}


//==== FUNC FUN_000207fc @ 000207fc

undefined8 FUN_000207fc(void)

{
  undefined8 uVar1;
  
  if (DAT_000d7448 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x0002080c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_000d7448)();
  return uVar1;
}


//==== FUNC FUN_00020818 @ 00020818

void FUN_00020818(int param_1)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  FUN_00020860(param_1,0);
  *(undefined4 *)(&DAT_0009441c + lVar1 + DAT_000d7c48) = 0;
  return;
}


//==== FUNC FUN_00020860 @ 00020860

void FUN_00020860(int param_1,uint param_2)

{
  long lVar1;
  
  lVar1 = FUN_0001e574(param_1);
  *(uint *)(&DAT_00094448 + lVar1 + DAT_000d7c48) = param_2 & 1;
  return;
}


//==== FUNC FUN_000208a8 @ 000208a8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_000208a8(uint param_1,long param_2)

{
  undefined8 uVar1;
  long lVar2;
  undefined4 uVar3;
  undefined1 auStack_a0 [88];
  undefined8 local_48;
  undefined8 local_40;
  undefined8 local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  
  if (param_1 < 2) {
    lVar2 = FUN_0001e574(param_1);
    uVar3 = 0x3c;
    if (*(int *)(param_2 + 0x2c) != 1) {
      uVar3 = 0x1c;
    }
    *(undefined4 *)(&DAT_0009444c + lVar2 + DAT_000d7c48) = uVar3;
    *(undefined4 *)(&DAT_00094418 + lVar2 + DAT_000d7c48) = 1;
    FUN_0001e2b4(auStack_a0,0x80);
    local_40 = _UNK_00053238;
    local_48 = _DAT_00053230;
    local_28 = _UNK_00053248;
    local_38 = 0;
    uStack_30 = _DAT_00053240;
    FUN_00021b68(param_1,0);
    FUN_00021bf4(param_1,0,(uint *)&local_48);
    FUN_00021bf4(param_1,1,(uint *)&local_48);
    FUN_00021bf4(param_1,2,(uint *)&local_48);
    FUN_00021bf4(param_1,3,(uint *)&local_48);
    FUN_00021bf4(param_1,4,(uint *)&local_48);
    uVar1 = 0;
  }
  else {
    uVar1 = 0x2002;
  }
  return uVar1;
}


//==== FUNC FUN_000209cc @ 000209cc

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 FUN_000209cc(uint *param_1,int *param_2)

{
  uint uVar1;
  long lVar2;
  long lVar3;
  undefined4 uVar4;
  uint uVar5;
  uint uVar6;
  ulong uVar7;
  undefined4 *puVar8;
  uint uVar9;
  int iVar10;
  uint uVar11;
  float fVar12;
  float fVar13;
  float fVar14;
  float fVar15;
  float fVar16;
  undefined8 local_150;
  undefined8 uStack_148;
  undefined8 local_140;
  uint local_138;
  int local_134;
  int local_130;
  undefined8 local_128;
  long local_120;
  uint local_118;
  uint local_114;
  uint local_110;
  uint local_10c;
  undefined8 local_108;
  uint local_100;
  uint local_fc;
  uint uStack_f8;
  uint local_f4;
  uint local_f0;
  undefined4 local_ec;
  uint local_e8;
  uint local_e4;
  int local_e0;
  uint local_dc;
  uint local_d8;
  uint local_d4;
  uint local_d0;
  uint local_cc;
  undefined8 local_c8;
  undefined8 local_c0;
  undefined8 local_b8;
  undefined8 local_b0;
  undefined8 local_a8;
  undefined8 local_a0;
  undefined4 local_98;
  uint local_94;
  uint uStack_90;
  
  uVar9 = *param_1;
  if (1 < uVar9) {
    return 0x2002;
  }
  if (0x18 < param_1[2]) {
    return 0x2002;
  }
  if ((1 << (ulong)(param_1[2] & 0x1f) & 0x1050000U) == 0) {
    return 0x2002;
  }
  if (3 < param_1[3] - 1) {
    return 0x2002;
  }
  FUN_00020860(uVar9,0);
  lVar2 = FUN_0001e574(uVar9);
  *(undefined4 *)(lVar2 + 0x94420 + DAT_000d7c48) = 0x80;
  FUN_0001e2cc(1000);
  *(undefined4 *)(DAT_000d7c48 + lVar2 + 0x94420) = 0;
  FUN_0001e2b4(&local_150,200);
  if (param_1[2] == 0x10) {
    if (param_1[3] != 3) goto LAB_00020b18;
    uVar11 = 8;
    uVar1 = 3;
  }
  else if ((param_1[2] == 0x12) && (uVar11 = param_1[3] - 1, uVar11 < 4)) {
    uVar1 = *(uint *)(&DAT_000532b0 + (long)(int)uVar11 * 4);
    uVar11 = *(uint *)(&DAT_000532c0 + (long)(int)uVar11 * 4);
  }
  else {
LAB_00020b18:
    uVar1 = 1;
    uVar11 = 1;
  }
  param_2[5] = uVar1;
  param_2[6] = uVar11;
  uVar6 = param_1[1];
  local_134 = 0;
  local_130 = 0;
  fVar13 = (float)uVar6 / DAT_000532d0;
  local_140 = 0x100000001;
  local_128 = _DAT_00053250;
  local_120 = _UNK_00053258;
  uStack_148 = 1;
  local_150 = 1;
  uVar5 = 2;
  if (DAT_000532d4 <= fVar13) {
    uVar5 = 1;
    local_138 = FUN_000207d4(DAT_000532d8 / fVar13);
    uVar6 = param_1[1];
    fVar12 = 2.0;
    if ((int)local_140 != 1) {
      fVar12 = 1.0;
    }
  }
  else {
    fVar12 = 2.0;
    local_138 = 0xf;
  }
  *param_2 = local_138 * uVar5 * uVar6;
  param_2[1] = param_1[1];
  param_2[2] = param_1[1] >> 3;
  fVar14 = (float)NEON_ucvtf(param_1[1]);
  fVar15 = (float)NEON_ucvtf(param_1[3]);
  fVar16 = (float)NEON_ucvtf(param_1[2]);
  param_2[4] = (int)((fVar14 * fVar15) / fVar16);
  fVar14 = DAT_000532e0;
  fVar15 = (float)NEON_ucvtf(param_1[3]);
  fVar12 = ((((float)uVar1 / (float)uVar11) * (float)param_1[2]) / fVar15) / fVar12;
  fVar13 = fVar13 * (float)uVar5 * (float)local_138;
  if ((param_1[2] < 0x10) && (fVar12 <= 0.0)) {
    fVar12 = 0.0;
  }
  local_140 = CONCAT44((int)fVar12,(int)local_140);
  fVar15 = fVar13 / DAT_000532dc;
  fVar12 = 2.0;
  if (local_120 == 0) {
    fVar12 = 1.0;
  }
  fVar12 = fVar15 / fVar12;
  fVar16 = fVar12;
  if (fVar12 <= 0.0) {
    fVar16 = 0.0;
  }
  local_118 = (uint)fVar16;
  uVar7 = (ulong)local_118;
  uVar1 = FUN_0002132c((fVar12 - (float)uVar7) * DAT_000532e0);
  local_10c = 0;
  local_108 = 0;
  local_110 = 0;
  local_114 = uVar1;
  if (local_134 != 0) {
    local_110 = 0x130;
    local_10c = FUN_0002132c((fVar15 * fVar14 * DAT_000532e4 * DAT_000532e8) / DAT_000532ec);
    local_100 = 0x25;
  }
  local_fc = 0;
  uStack_f8 = 1;
  local_f4 = FUN_0002132c((((float)uVar1 * DAT_000532f0 + (float)uVar7) * DAT_000532f4) / 10.0);
  fVar14 = 0.0;
  uVar7 = 0;
  puVar8 = &DAT_0005333c;
  local_cc = 0x28;
  local_f0 = 0x5e;
  fVar12 = (fVar13 * 5.0) / 10.0;
  if (fVar12 <= 0.0) {
    fVar12 = 0.0;
  }
  local_e8 = (uint)fVar12;
  local_ec = 0x5f;
  for (; uVar7 < 3; uVar7 = uVar7 + 1) {
    fVar12 = (float)NEON_ucvtf(puVar8[-2]);
    if ((fVar12 <= fVar13) && (fVar12 = (float)NEON_ucvtf(puVar8[-1]), fVar13 <= fVar12)) {
      fVar14 = (float)NEON_ucvtf(*puVar8);
      local_cc = puVar8[1];
      fVar14 = fVar14 * DAT_000532f8;
      break;
    }
    puVar8 = puVar8 + 4;
  }
  local_dc = 3;
  local_e0 = local_130 * 2 + 0x10;
  fVar13 = (fVar14 / 10.0) * 5.0;
  if (fVar13 <= 0.0) {
    fVar13 = 0.0;
  }
  local_e4 = (uint)fVar13;
  if (uVar5 - 1 < 8) {
    local_d8 = (&DAT_00053370)[(int)(uVar5 - 1)];
  }
  else {
    local_d8 = 0;
  }
  local_d4 = 4;
  local_d0 = 5;
  local_c0 = _UNK_00053268;
  local_c8 = _DAT_00053260;
  local_b0 = _UNK_00053278;
  local_b8 = _DAT_00053270;
  uVar11 = *param_1;
  local_98 = 7;
  local_a0 = _UNK_00053288;
  uVar5 = param_1[0xb];
  local_94 = 1;
  uStack_90 = 2;
  local_a8 = _DAT_00053280;
  lVar2 = FUN_0001e574(uVar11);
  lVar2 = lVar2 + 0x94800;
  *(uint *)(lVar2 + DAT_000d7c48 + -0x3f0) = local_138 & 0xf | (local_140._4_4_ & 0xf) << 4;
  *(int *)(lVar2 + DAT_000d7c48 + -0x3ec) = (int)local_140;
  FUN_00021b68(uVar11,1);
  lVar3 = FUN_0001e574(uVar11);
  uVar1 = *(uint *)(&DAT_00094418 + DAT_000d7c48 + lVar3);
  if (uVar5 == 1) {
    uVar6 = uVar1 | 4;
    uVar4 = 3;
    uVar1 = uVar1 & 0xfffffffb;
    if (uVar11 != 0) {
      uVar4 = 0;
      uVar1 = uVar6;
    }
  }
  else if (uVar5 == 0) {
    uVar1 = uVar1 & 0xfffffffb;
    uVar4 = 1;
  }
  else {
    uVar4 = 0;
  }
  *(undefined4 *)(lVar3 + DAT_000d7c48 + 0x9481c) = uVar4;
  *(uint *)(&DAT_00094418 + DAT_000d7c48 + lVar3) = uVar1;
  if ((uVar11 == 0) || (uVar5 != 1)) {
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x28) = 0;
    uVar1 = *(uint *)(lVar2 + DAT_000d7c48 + 0x88);
    *(uint *)(lVar2 + DAT_000d7c48 + 0x88) =
         uVar1 & 0xffffffe0 | (local_fc & 3) << 3 | uVar1 & 1 | (uStack_f8 & 3) << 1;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xc0) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xc0) & 0xfffffffc | ((uint)local_120 & 1) << 1 |
         (uint)local_128 & 1;
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x2c) = 0x30;
    uVar1 = *(uint *)(lVar2 + DAT_000d7c48 + 0x30);
    *(uint *)(lVar2 + DAT_000d7c48 + 0x30) = uVar1 & 0xffffffc0 | uVar1 & 7 | (local_d4 & 7) << 3;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x3c) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0x3c) & 0xfffffff8 | local_d0 & 7;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x6c) = local_f0 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x70) = local_f0 >> 8 & 3;
    *(int *)(lVar2 + DAT_000d7c48 + 0xe8) = local_e0;
    *(undefined4 *)(lVar2 + DAT_000d7c48) = (undefined4)local_c8;
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 4) = local_c8._4_4_;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xf0) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xf0) & 0xffffffc0 | ((uint)local_c0 & 7) << 3 |
         local_c0._4_4_ & 7;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xf4) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xf4) & 0xffffffc0 | ((uint)local_b0 & 7) << 3 |
         (uint)local_a8 & 7;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xf8) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xf8) & 0xffffffc0 | (local_b0._4_4_ & 7) << 3 |
         local_a8._4_4_ & 7;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xfc) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xfc) & 0xffffffc0 | ((uint)local_b8 & 7) << 3 |
         local_b8._4_4_ & 7;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x100) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0x100) & 0xffffff00 | (local_a0._4_4_ & 0xf) << 4 |
         (uint)local_a0 & 0xf;
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x10) = local_98;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xc4) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0xc4) & 0xffffff00 | (local_94 & 0xf) << 4 |
         uStack_90 & 0xf;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x90) = local_118;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xb4) = local_114 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xb8) = local_114 >> 8 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xbc) = local_114 >> 0x10 & 0xf;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x7c) = local_f4 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x80) = local_f4 >> 8 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x84) = local_f4 >> 0x10 & 3;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x74) = local_e8 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x78) = local_e8 >> 8 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x48) = local_e4 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x4c) = local_e4 >> 8 & 3;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x104) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0x104) & 0xffffffc0 | (local_d8 & 3) << 4 | local_dc & 0xf
    ;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x58) =
         *(uint *)(lVar2 + DAT_000d7c48 + 0x58) & 0xffffffe0 | local_cc & 0x1f;
    if (local_134 != 1) goto LAB_000212a0;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x94) = ((uint)local_108 & 1) << 1 | 1;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x98) = local_100 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x9c) = local_100 >> 8 & 3;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xa0) = local_110 & 0xff;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xa4) = local_110 >> 8 & 0xff;
    lVar3 = 0xac;
    *(uint *)(lVar2 + DAT_000d7c48 + 0xa8) = local_10c & 0xff;
    uVar1 = local_10c >> 8 & 0xff;
  }
  else {
    uVar1 = 3;
    lVar3 = 0x108;
    *(int *)(lVar2 + DAT_000d7c48 + 0xe8) = local_e0;
  }
  *(uint *)(lVar2 + lVar3 + DAT_000d7c48) = uVar1;
LAB_000212a0:
  if ((uVar9 == 0) || (param_1[0xb] != 1)) {
    lVar2 = FUN_0001e574(uVar9);
    iVar10 = 0x96;
    *(undefined4 *)(lVar2 + 0x94800 + DAT_000d7c48 + 0x5c) = 0x10;
    *(undefined4 *)(lVar2 + 0x94800 + DAT_000d7c48 + -0x3b8) = 1;
    uVar9 = *(uint *)(DAT_000d7c48 + lVar2 + 0x948cc);
    while ((iVar10 != 0 && ((uVar9 & 1) == 0))) {
      FUN_0001e2cc(100);
      iVar10 = iVar10 + -1;
      uVar9 = *(uint *)(DAT_000d7c48 + lVar2 + 0x948cc);
    }
    uVar4 = 0x2015;
    if ((uVar9 & 1) != 0) {
      uVar4 = 0;
    }
  }
  else {
    uVar4 = 0;
  }
  return uVar4;
}


//==== FUNC FUN_0002132c @ 0002132c

int FUN_0002132c(float param_1)

{
  return (uint)(0.5 < param_1 - (float)(int)param_1) + (int)param_1;
}


//==== FUNC FUN_0002134c @ 0002134c

undefined8 FUN_0002134c(uint *param_1)

{
  uint uVar1;
  float fVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  uint uVar8;
  int iVar9;
  long lVar10;
  undefined8 uVar11;
  undefined4 uVar12;
  long *plVar13;
  undefined4 uVar14;
  undefined4 uVar15;
  float fVar16;
  float fVar17;
  float fVar18;
  float fVar19;
  float fVar20;
  float fVar21;
  float fVar22;
  double dVar23;
  uint local_104;
  uint local_100;
  uint local_fc;
  uint local_f0;
  ulong local_e8;
  uint local_e0;
  uint uStack_dc;
  uint local_d8;
  uint uStack_d4;
  uint local_d0;
  uint uStack_cc;
  uint local_c8;
  uint uStack_c4;
  int local_c0;
  undefined4 uStack_bc;
  undefined4 local_b8;
  undefined4 uStack_b4;
  uint local_b0;
  uint uStack_ac;
  long local_a8;
  
  if (*param_1 < 2) {
    FUN_0001e2b4(&local_e8,0x48);
    fVar20 = DAT_00053308;
    fVar22 = (float)NEON_ucvtf(param_1[4]);
    fVar22 = DAT_000532fc / fVar22;
    fVar18 = DAT_00053300;
    if (1000000 < param_1[5]) {
      fVar18 = DAT_000532fc / (float)param_1[5];
    }
    fVar16 = fVar18 * 1.5;
    fVar17 = fVar22 * 8.0;
    plVar13 = *(long **)(param_1 + 6);
    uVar7 = (uint)(fVar16 < fVar17) * 4;
    fVar19 = fVar22 * (float)(uVar7 + 6);
    if (plVar13[0xe] == 0) {
      if (DAT_00053308 <= fVar19) {
        fVar20 = 0.0;
        fVar21 = 0.0;
      }
      else {
        iVar6 = FUN_000207d4((DAT_0005330c / fVar22 - (float)uVar7) * 0.125);
        fVar21 = (float)iVar6;
        fVar20 = (fVar20 / fVar22 - (float)uVar7) * 0.125;
        if (fVar20 <= 0.0) {
          fVar20 = 0.0;
        }
        fVar20 = (float)(uint)(int)fVar20;
      }
      uVar3 = FUN_000207d4(fVar21 + (fVar20 - fVar21) * DAT_00053310);
      uVar3 = uVar3 & ((int)uVar3 >> 0x1f ^ 0xffffffffU);
    }
    else {
      uVar3 = *(uint *)(plVar13 + 0xf);
    }
    fVar20 = DAT_00053308;
    if (DAT_00053308 <= fVar19) {
      iVar6 = FUN_000207d4((DAT_0005330c / fVar22 - (float)uVar7) * 0.5);
      fVar19 = (float)iVar6;
      fVar20 = (fVar20 / fVar22 - (float)uVar7) * 0.5;
      if (fVar20 <= 0.0) {
        fVar20 = 0.0;
      }
      fVar20 = (float)(uint)(int)fVar20;
    }
    else {
      fVar20 = 0.0;
      fVar19 = 0.0;
    }
    fVar2 = DAT_00053310;
    fVar21 = DAT_00053304;
    uVar4 = FUN_000207d4(fVar19 + (fVar20 - fVar19) * DAT_00053310);
    uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
    fVar20 = fVar22 * (float)((uVar7 | uVar3 << 3) + uVar4 * 2);
    if (plVar13[10] == 0) {
      iVar9 = FUN_000207d4(((DAT_00053314 - fVar20) / fVar22 + -11.0) * 0.125);
      iVar6 = 0x1ff;
      if (iVar9 < 0x103) {
        iVar6 = 0xff;
      }
      local_f0 = FUN_000207d4((float)(iVar6 - (iVar9 + -3)) * fVar2 + (float)(iVar9 + -3));
      local_f0 = local_f0 & ((int)local_f0 >> 0x1f ^ 0xffffffffU);
    }
    else {
      local_f0 = *(uint *)(plVar13 + 0xb);
    }
    fVar21 = fVar22 * 12.0 + fVar21;
    if (plVar13[0xc] == 0) {
      iVar6 = FUN_000207d4((DAT_00053318 / fVar22 + 3.0) * 0.125);
      fVar19 = ((fVar21 + -20.0) / fVar22 + 3.0) * 0.125;
      if (fVar19 <= 0.0) {
        fVar19 = 0.0;
      }
      local_fc = FUN_000207d4((float)((int)fVar19 - iVar6) * fVar2 + (float)iVar6);
      local_fc = local_fc & ((int)local_fc >> 0x1f ^ 0xffffffffU);
    }
    else {
      local_fc = *(uint *)(plVar13 + 0xd);
    }
    if (plVar13[4] == 0) {
      fVar19 = fVar22 * 6.0 + DAT_00053320;
      iVar6 = FUN_000207d4(((fVar22 * 4.0 + DAT_0005331c) / fVar22 - (float)uVar7) * 0.125);
      fVar19 = (fVar19 / fVar22 - (float)uVar7) * 0.125;
      if (fVar19 <= 0.0) {
        fVar19 = 0.0;
      }
      uVar5 = FUN_000207d4((float)((int)fVar19 - iVar6) * fVar2 + (float)iVar6);
      uVar5 = uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU);
    }
    else {
      uVar5 = *(uint *)(plVar13 + 5);
    }
    if (*plVar13 == 0) {
      iVar6 = FUN_000207d4((((fVar22 * 10.0 + DAT_00053324) - fVar22 * (float)(uVar7 | uVar5 << 3))
                            / fVar22 + -11.0) * 0.125);
      local_100 = FUN_000207d4((float)(0x102 - iVar6) * fVar2 + (float)(iVar6 + -3));
      local_100 = local_100 & ((int)local_100 >> 0x1f ^ 0xffffffffU);
    }
    else {
      local_100 = *(uint *)(plVar13 + 1);
    }
    if (plVar13[6] == 0) {
      iVar6 = FUN_000207d4(((fVar22 * 4.0 + DAT_00053318) / fVar22 + 3.0) * 0.125);
      fVar19 = ((fVar21 + -20.0) / fVar22 + 3.0) * 0.125;
      if (fVar19 <= 0.0) {
        fVar19 = 0.0;
      }
      local_104 = FUN_000207d4((float)((int)fVar19 - iVar6) * fVar2 + (float)iVar6);
      local_104 = local_104 & ((int)local_104 >> 0x1f ^ 0xffffffffU);
    }
    else {
      local_104 = *(uint *)(plVar13 + 7);
    }
    if (plVar13[8] == 0) {
      if (fVar17 <= fVar16) {
        iVar6 = FUN_0002132c((fVar18 / fVar22) * 0.125);
        iVar6 = iVar6 + -1;
      }
      else {
        iVar6 = 0;
      }
    }
    else {
      iVar6 = (int)plVar13[9];
    }
    if (plVar13[2] == 0) {
      iVar9 = FUN_000207d4((DAT_00053328 / fVar22) * 0.125);
      uVar7 = FUN_000207d4((float)(0x100 - iVar9) * fVar2 + (float)(iVar9 + -1));
      uVar7 = uVar7 & ((int)uVar7 >> 0x1f ^ 0xffffffffU);
    }
    else {
      uVar7 = *(uint *)(plVar13 + 3);
    }
    if (plVar13[0x14] == 0) {
      uVar14 = 2;
    }
    else {
      uVar14 = (undefined4)plVar13[0x15];
    }
    if (plVar13[0x16] == 0) {
      uVar12 = 0;
    }
    else {
      uVar12 = (undefined4)plVar13[0x17];
    }
    if (plVar13[0x18] == 0) {
      uVar15 = 4;
    }
    else {
      uVar15 = (undefined4)plVar13[0x19];
    }
    if (plVar13[0x12] == 0) {
      iVar9 = FUN_000207d4((fVar22 * DAT_0005332c + DAT_00053318 + fVar22 * DAT_00053330) / fVar17);
      uVar8 = FUN_000207d4((float)(0x40 - iVar9) * fVar2 + (float)(iVar9 + -1));
      uVar8 = uVar8 & ((int)uVar8 >> 0x1f ^ 0xffffffffU);
    }
    else {
      uVar8 = *(uint *)(plVar13 + 0x13);
    }
    if (plVar13[0x10] == 0) {
      iVar9 = FUN_000207d4((fVar18 + fVar17 + fVar20 +
                                     fVar22 * (((float)(local_f0 + 3) * 8.0 + 11.0) -
                                              (float)(uVar4 << 1))) / fVar17);
      if (iVar9 < 0x41) {
        local_b0 = FUN_000207d4((float)(0x40 - iVar9) * fVar2 + (float)(iVar9 + -1));
        local_a8 = 0;
      }
      else {
        iVar9 = FUN_000207d4((float)(0x7f - iVar9) * fVar2 + (float)(iVar9 + -1));
        local_a8 = 1;
        dVar23 = (double)(iVar9 / 2);
        if (dVar23 <= 0.0) {
          dVar23 = 0.0;
        }
        local_b0 = (uint)dVar23;
      }
      local_b0 = local_b0 & ((int)local_b0 >> 0x1f ^ 0xffffffffU);
    }
    else {
      local_b0 = *(uint *)(plVar13 + 0x11);
      local_a8 = 0;
    }
    uStack_c4 = local_104;
    uStack_cc = local_100;
    uStack_dc = local_f0;
    local_e8 = (ulong)(fVar16 < fVar17);
    uStack_d4 = local_fc;
    uVar1 = *param_1;
    local_e0 = uVar4;
    local_d8 = uVar3;
    local_d0 = uVar7;
    local_c8 = uVar5;
    local_c0 = iVar6;
    uStack_bc = uVar12;
    local_b8 = uVar14;
    uStack_b4 = uVar15;
    uStack_ac = uVar8;
    lVar10 = FUN_0001e574(uVar1);
    FUN_00021d20(uVar1,0,(uint *)&local_e8);
    FUN_00021d20(uVar1,1,(uint *)&local_e8);
    FUN_00021d20(uVar1,2,(uint *)&local_e8);
    FUN_00021d20(uVar1,3,(uint *)&local_e8);
    FUN_00021d20(uVar1,4,(uint *)&local_e8);
    uVar11 = 0;
    *(uint *)(lVar10 + 0x940c4 + DAT_000d7c48) = local_b0 & 0x3f | (uStack_ac & 0x3f) << 8;
    *(uint *)(lVar10 + 0x940c4 + DAT_000d7c48 + 0xbc) = (uint)(local_a8 != 0);
  }
  else {
    uVar11 = 0x2002;
  }
  return uVar11;
}


//==== FUNC FUN_00021b68 @ 00021b68

void FUN_00021b68(int param_1,long param_2)

{
  long lVar1;
  undefined4 uVar2;
  uint local_30;
  int local_2c;
  
  lVar1 = FUN_0001e574(param_1);
  FUN_00021f08(&local_30,0);
  if ((local_30 == 3) && (local_2c == 3)) {
    uVar2 = 0xdf;
    if (param_2 == 0) {
      uVar2 = 0x5f;
    }
  }
  else {
    uVar2 = 0xff;
    if (param_2 == 0) {
      uVar2 = 0x7f;
    }
  }
  *(undefined4 *)(&DAT_0009441c + lVar1 + DAT_000d7c48) = uVar2;
  return;
}


//==== FUNC FUN_00021bf4 @ 00021bf4

void FUN_00021bf4(int param_1,uint param_2,uint *param_3)

{
  uint *puVar1;
  uint uVar2;
  bool bVar3;
  long lVar4;
  long lVar5;
  undefined4 uVar6;
  
  lVar4 = FUN_0001e574(param_1);
  lVar5 = FUN_00021ce4(param_2);
  bVar3 = param_2 == 4;
  puVar1 = param_3 + 3;
  if (!bVar3) {
    puVar1 = param_3 + 2;
  }
  lVar4 = lVar5 + lVar4 + 0x94508;
  uVar2 = *puVar1;
  *(uint *)(lVar4 + DAT_000d7c48 + 0x30) = *param_3 & 0xf | (param_3[1] & 0xf) << 4;
  uVar6 = 0;
  if (!bVar3) {
    uVar6 = 6;
  }
  *(undefined4 *)(lVar4 + DAT_000d7c48 + 0x34) = uVar6;
  *(undefined4 *)(lVar4 + DAT_000d7c48 + 0x5c) = 0x1d;
  *(uint *)(lVar4 + DAT_000d7c48 + 4) = (uint)bVar3 << 7 | 0xf;
  *(uint *)(lVar4 + DAT_000d7c48) =
       (param_3[4] & 7) << 5 | (param_3[5] & 7) << 1 | param_3[6] & 1 | (param_3[8] & 1) << 4;
  *(undefined4 *)(lVar4 + DAT_000d7c48 + 8) = 0;
  *(uint *)(lVar4 + DAT_000d7c48 + 0xc) = uVar2;
  return;
}


//==== FUNC FUN_00021ce4 @ 00021ce4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_00021ce4(uint param_1)

{
  undefined8 uVar1;
  undefined8 local_30 [6];
  
  local_30[1] = _UNK_00053298;
  local_30[0] = _DAT_00053290;
  local_30[3] = _UNK_000532a8;
  local_30[2] = _DAT_000532a0;
  local_30[4] = 0x200;
  if (param_1 < 5) {
    uVar1 = local_30[param_1];
  }
  else {
    uVar1 = 0;
  }
  return uVar1;
}


//==== FUNC FUN_00021d20 @ 00021d20

void FUN_00021d20(int param_1,uint param_2,uint *param_3)

{
  long lVar1;
  long lVar2;
  uint *puVar3;
  
  lVar1 = FUN_0001e574(param_1);
  lVar2 = FUN_00021ce4(param_2);
  lVar2 = lVar2 + lVar1;
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2) =
       *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2) & 0xffffff00 |
       *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2) & 0x3f | (param_3[2] & 3) << 6;
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 4) =
       *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 4) & 0xfffffffe | *param_3 & 1;
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x18) = param_3[6];
  if (param_2 == 4) {
    puVar3 = param_3 + 5;
    *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x1c) = param_3[3];
    *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x20) = param_3[4];
  }
  else {
    puVar3 = param_3 + 9;
    *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x1c) = param_3[7];
    *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x20) = param_3[8];
  }
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x24) = *puVar3;
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x28) = param_3[10];
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x2c) =
       param_3[0xc] & 7 | (param_3[0xb] & 7) << 4;
  *(uint *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x30) = param_3[0xd];
  *(undefined4 *)(&DAT_00094500 + DAT_000d7c48 + lVar2 + 0x34) = 0xa0;
  return;
}


//==== FUNC FUN_00021e58 @ 00021e58

ulong FUN_00021e58(undefined4 *param_1)

{
  bool bVar1;
  undefined4 uVar2;
  
  bVar1 = DAT_00029420 == 1;
  uVar2 = 0xe;
  if (!bVar1) {
    uVar2 = 0;
  }
  *param_1 = uVar2;
  return (ulong)bVar1;
}


//==== FUNC FUN_00021e7c @ 00021e7c

undefined8 FUN_00021e7c(void)

{
  undefined8 uVar1;
  
  if (DAT_00029420 == 1) {
    uVar1 = FUN_00017f50();
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_00021e98 @ 00021e98

undefined8 FUN_00021e98(void)

{
  undefined8 uVar1;
  
  if (DAT_00029420 == 1) {
    uVar1 = FUN_00017f58();
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_00021eb4 @ 00021eb4

undefined8 FUN_00021eb4(void)

{
  undefined8 uVar1;
  
  if (DAT_00029420 == 1) {
    uVar1 = FUN_00017f60();
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_00021ed0 @ 00021ed0

undefined8 FUN_00021ed0(void)

{
  undefined8 uVar1;
  
  if (DAT_00029420 == 1) {
    uVar1 = FUN_00017f68();
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_00021eec @ 00021eec

undefined8 FUN_00021eec(void)

{
  undefined8 uVar1;
  
  if (DAT_00029420 == 1) {
    uVar1 = FUN_00017f70();
    return uVar1;
  }
  return 0;
}


//==== FUNC FUN_00021f08 @ 00021f08

undefined8 FUN_00021f08(uint *param_1,long param_2)

{
  uint uVar1;
  
  uVar1 = *DAT_000d7c48;
  if (param_1 != (uint *)0x0) {
    *param_1 = uVar1 >> 0x1c;
    param_1[1] = uVar1 >> 0x10 & 0xfff;
    param_1[2] = uVar1 & 0xffff;
    if (param_2 != 0) {
      FUN_00021f4c((long)param_1,param_2,0);
    }
  }
  return 0;
}


//==== FUNC FUN_00021f4c @ 00021f4c

void FUN_00021f4c(long param_1,long param_2,long param_3)

{
  FUN_00026828(param_2,param_3);
  if ((param_1 == 0) || (*(int *)(param_1 + 4) != 4)) {
    return;
  }
  FUN_0002717c(param_2,param_3);
  return;
}


//==== FUNC FUN_00021fac @ 00021fac

undefined8 FUN_00021fac(int *param_1,uint param_2)

{
  uint uVar1;
  ulong uVar2;
  uint *puVar3;
  int local_48;
  int iStack_44;
  uint local_40 [4];
  
  local_40[2] = 0;
  local_40[0] = 0;
  local_40[1] = 0;
  FUN_00010d04(&DAT_000d74b8,0x2e0);
  DAT_000d7450 = &DAT_000d74b8;
  FUN_00021f08(local_40,0xd74b8);
  puVar3 = DAT_000d7450;
  DAT_000d7450[2] = local_40[2];
  puVar3[1] = local_40[1];
  *puVar3 = local_40[0];
  FUN_00021f4c((long)local_40,0,(long)puVar3);
  if (param_1 == (int *)0x0) {
    uVar2 = (ulong)DAT_000d7450[0xb2];
    puVar3 = DAT_000d7450;
  }
  else {
    local_48 = *param_1;
    iStack_44 = param_1[1];
    uVar1 = FUN_000221a8(&local_48);
    puVar3 = DAT_000d7450;
    uVar2 = (ulong)uVar1;
    DAT_000d7450[0xb2] = uVar1;
    if (param_1[2] != 0) {
      puVar3[0xb6] = param_1[2];
    }
  }
  *(uint *)(DAT_000d7c48 + 0x144) =
       (uint)(puVar3[0xb6] == 8) << 0xc | (uint)(puVar3[0xb5] == 3) << 10 | (puVar3[0xb3] & 3) << 8
       | puVar3[0xb4] & 1 | ((uint)uVar2 & 3) << 4;
  if ((param_2 >> 1 & 1) != 0) {
    *(undefined4 *)(DAT_000d7c48 + 0x1010) = 0;
  }
  if ((param_2 & 1) != 0) {
    *(undefined4 *)(DAT_000d7c48 + 0x1018) = 0xffffffff;
    *(undefined4 *)(DAT_000d7c48 + 0x1024) = 0xffffffff;
  }
  if ((param_2 >> 2 & 1) != 0) {
    for (uVar1 = 0; uVar1 < DAT_000d7450[0x12]; uVar1 = uVar1 + 1) {
      uVar2 = FUN_00026638(uVar1,1);
    }
  }
  if ((param_2 >> 3 & 1) != 0) {
    uVar2 = FUN_0002609c();
  }
  FUN_000221c8(uVar2,0,DAT_000d7450[0x60]);
  uVar1 = 0;
  while (uVar1 < DAT_000d7450[4]) {
    uVar1 = uVar1 + 1;
    FUN_00024ebc(uVar1,2,3);
  }
  for (uVar1 = 0; uVar1 < DAT_000d7450[0xc]; uVar1 = uVar1 + 1) {
    FUN_00023134();
  }
  uVar1 = 0;
  while (uVar1 < DAT_000d7450[0x18]) {
    uVar1 = uVar1 + 1;
    FUN_000265e4(uVar1,3);
  }
  return 0;
}


//==== FUNC FUN_000221a8 @ 000221a8

uint FUN_000221a8(int *param_1)

{
  uint uVar1;
  
  uVar1 = *param_1 - 0xd;
  if (3 < uVar1) {
    uVar1 = *(uint *)(DAT_000d7450 + 0x2c8);
  }
  return uVar1;
}


//==== FUNC FUN_000221c8 @ 000221c8

undefined8 FUN_000221c8(undefined8 param_1,uint param_2,uint param_3)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  
  uVar1 = param_3 << 0x1e;
  uVar3 = (param_2 & 1) << 4;
  uVar4 = (param_3 & 3) << 2;
  uVar2 = uVar1 | (param_2 & 1) << 0x1c | (param_3 & 3) << 10 | (param_2 & 1) << 8 |
          param_2 & 1 | (param_3 & 3) << 6 | uVar3 | uVar4;
  *(uint *)(DAT_000d7c48 + 0x12ac) = uVar2;
  *(uint *)(DAT_000d7c48 + 0x12b4) = uVar2;
  uVar2 = (param_2 & 1) << 0xc;
  uVar5 = (param_3 & 3) << 0xe;
  *(uint *)(DAT_000d7c48 + 0x12bc) =
       (param_3 & 3) << 0x16 | (param_3 & 3) << 0x12 | (param_2 & 1) << 0x10 | (param_3 & 3) << 0xe
       | param_2 & 1 | (param_2 & 1) << 0xc | (param_3 & 3) << 10 | (param_2 & 1) << 8 |
       (param_3 & 3) << 6 | uVar3 | uVar4 | *(uint *)(DAT_000d7c48 + 0x12bc) & 0xff100000;
  *(uint *)(DAT_000d7c48 + 0x13a8) =
       (param_3 & 3) << 0x1a | (param_2 & 1) << 0x18 | (param_3 & 3) << 0x16 | (param_2 & 1) << 0x14
       | (param_3 & 3) << 0x12 | (param_2 & 1) << 0x10 | uVar5 | uVar2 |
       *(uint *)(DAT_000d7c48 + 0x13a8) & 0xf00000ff;
  uVar3 = (param_2 & 1) << 0x10;
  *(uint *)(DAT_000d7c48 + 0x13b0) =
       uVar1 | (param_2 & 1) << 0x1c | (param_3 & 3) << 0x1a | (param_2 & 1) << 0x18 |
       (param_3 & 3) << 0x16 | (param_2 & 1) << 0x14 | (param_3 & 3) << 0x12 | uVar3 | uVar5 | uVar2
       | *(uint *)(DAT_000d7c48 + 0x13b0) & 0xff;
  *(uint *)(DAT_000d7c48 + 0x13b8) =
       uVar1 | (param_3 & 3) << 0x1a | (param_2 & 1) << 0x18 | (param_3 & 3) << 0x16 |
       (param_2 & 1) << 0x14 | (param_3 & 3) << 0x12 | uVar3 | uVar5 | uVar2 |
       *(uint *)(DAT_000d7c48 + 0x13b8) & 0x100000f0;
  return 0;
}


//==== FUNC FUN_00022324 @ 00022324

undefined8 FUN_00022324(int *param_1,int param_2)

{
  uint uVar1;
  int iVar2;
  uint local_34;
  uint local_28;
  uint local_24;
  
  local_24 = 0;
  local_28 = 0;
  local_34 = 0;
  for (iVar2 = 0; iVar2 != param_2; iVar2 = iVar2 + 1) {
    FUN_00022420(param_1,&local_24,&local_28,&local_34);
    param_1 = param_1 + 4;
  }
  if (local_24 != 0) {
    if (local_24 != *(uint *)(DAT_000d7c48 + 0x1010)) {
      *(uint *)(DAT_000d7c48 + 0x1010) = local_24 | *(uint *)(DAT_000d7c48 + 0x1010);
    }
  }
  if (local_28 != 0) {
    uVar1 = *(uint *)(DAT_000d7c48 + 0x101c) & 0xf33f33;
    if (local_28 != uVar1) {
      *(uint *)(DAT_000d7c48 + 0x101c) = local_28 | uVar1;
    }
  }
  if (local_34 != 0) {
    if ((*(uint *)(&DAT_000a8830 + DAT_000d7c48) & 1) != ~local_34) {
      *(uint *)(&DAT_000a8830 + DAT_000d7c48) =
           local_34 | *(uint *)(&DAT_000a8830 + DAT_000d7c48) & 1;
    }
  }
  return 0;
}


//==== FUNC FUN_00022420 @ 00022420

void FUN_00022420(int *param_1,uint *param_2,uint *param_3,uint *param_4)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  long lVar4;
  
  switch(*param_1) {
  case 1:
    switch(param_1[1]) {
    case 1:
      uVar2 = ((uint)param_1[3] >> 7 & 1) << 1;
      uVar1 = *param_3 & 0xfffffffc;
      uVar3 = uVar1 | uVar2;
      *param_3 = uVar1 | *param_3 & 1 | uVar2;
      uVar2 = (uint)param_1[3] >> 8 & 1;
      break;
    case 2:
      uVar1 = *param_3;
      uVar2 = ((uint)param_1[3] >> 7 & 1) << 5;
      uVar3 = uVar1 & 0xffffffc0 | uVar1 & 0xf | uVar2;
      *param_3 = uVar1 & 0xffffffc0 | uVar1 & 0x1f | uVar2;
      uVar2 = (uint)param_1[3] >> 4 & 0x10;
      break;
    case 3:
      uVar2 = *param_3;
      uVar1 = ((uint)param_1[3] >> 7 & 1) << 9;
      uVar3 = uVar2 & 0xfffffc00 | uVar2 & 0xff | uVar1;
      *param_3 = uVar2 & 0xfffffc00 | uVar2 & 0x1ff | uVar1;
      uVar2 = param_1[3] & 0x100;
      break;
    case 4:
      uVar2 = *param_3;
      uVar1 = ((uint)param_1[3] >> 7 & 1) << 0xb;
      uVar3 = uVar2 & 0xfffff000 | uVar2 & 0x3ff | uVar1;
      *param_3 = uVar2 & 0xfffff000 | uVar2 & 0x7ff | uVar1;
      uVar2 = (param_1[3] & 0x100U) << 2;
      break;
    default:
      goto switchD_0002243c_caseD_2;
    }
    *param_3 = uVar2 | uVar3;
    return;
  case 2:
  case 5:
  case 6:
  case 7:
  case 8:
  case 9:
    goto switchD_0002243c_caseD_2;
  case 3:
    if (param_1[1] == 2) {
      uVar2 = *param_3;
      uVar1 = ((uint)param_1[3] >> 7 & 1) << 0x11;
      uVar3 = uVar2 & 0xfffc0000 | uVar2 & 0xffff | uVar1;
      *param_3 = uVar2 & 0xfffc0000 | uVar2 & 0x1ffff | uVar1;
      uVar2 = (param_1[3] & 0x100U) << 8;
    }
    else {
      if (param_1[1] != 1) {
        return;
      }
      uVar2 = *param_3;
      uVar1 = ((uint)param_1[3] >> 7 & 1) << 0xd;
      uVar3 = uVar2 & 0xffffc000 | uVar2 & 0xfff | uVar1;
      *param_3 = uVar2 & 0xffffc000 | uVar2 & 0x1fff | uVar1;
      uVar2 = (param_1[3] & 0x100U) << 4;
    }
    *param_3 = uVar2 | uVar3;
    return;
  case 4:
    uVar3 = param_1[1];
    if (6 < uVar3) {
      if ((uVar3 - 8 < 4) && (*(int *)(&DAT_00053680 + (long)(int)(uVar3 - 8) * 4) != 3)) {
        if (*(int *)(&DAT_00053680 + (long)(int)(uVar3 - 8) * 4) != 1) {
          return;
        }
        uVar2 = 0xfffffffe;
        uVar3 = (uint)param_1[3] >> 1 & 1;
      }
      else {
        uVar2 = 0xffffffef;
        uVar3 = (param_1[3] & 2U) << 3;
        param_4 = param_2;
      }
      *param_4 = *param_4 & uVar2 | uVar3;
      return;
    }
    switch(uVar3) {
    case 1:
      uVar1 = *param_2;
      uVar2 = uVar1 & 0xffffff | ((uint)param_1[3] >> 5 & 1) << 0x18;
      uVar3 = uVar1 & 0xfc000000 | uVar2;
      *param_2 = uVar1 & 0xfe000000 | uVar2;
      uVar2 = (param_1[3] & 0x40U) << 0x13;
      break;
    case 2:
      uVar1 = *param_2;
      uVar2 = uVar1 & 0x3ffffff | ((uint)param_1[3] >> 5 & 1) << 0x1a;
      uVar3 = uVar1 & 0xf0000000 | uVar2;
      *param_2 = uVar1 & 0xf8000000 | uVar2;
      uVar2 = (param_1[3] & 0x40U) << 0x15;
      break;
    case 3:
      uVar1 = *param_2;
      uVar2 = uVar1 & 0xfffffff | ((uint)param_1[3] >> 5 & 1) << 0x1c;
      uVar3 = uVar1 & 0xc0000000 | uVar2;
      *param_2 = uVar1 & 0xe0000000 | uVar2;
      uVar2 = (param_1[3] & 0x40U) << 0x17;
      break;
    case 4:
      uVar3 = *param_2 & 0x3fffffff | ((uint)param_1[3] >> 5 & 1) << 0x1e;
      *param_2 = *param_2 & 0x80000000 | uVar3;
      uVar2 = (param_1[3] & 0x40U) << 0x19;
      break;
    default:
      goto switchD_0002243c_caseD_2;
    }
    *param_2 = uVar2 | uVar3;
    return;
  case 10:
    switch(param_1[1]) {
    case 1:
      uVar2 = 0xfffffeff;
      uVar3 = (uint)param_1[3] >> 1 & 0x100;
      break;
    case 2:
      uVar2 = 0xfffffdff;
      uVar3 = param_1[3] & 0x200;
      break;
    case 3:
      uVar2 = 0xfffffbff;
      uVar3 = (param_1[3] & 0x200U) << 1;
      break;
    case 4:
      uVar3 = (param_1[3] & 0x200U) << 2;
      uVar2 = 0xfffff7ff;
      break;
    default:
      goto switchD_0002243c_caseD_2;
    }
    *param_2 = *param_2 & uVar2 | uVar3;
    return;
  default:
    if (*param_1 == 0x10) {
      if (param_1[1] == 2) {
        uVar3 = 0xfffffff7;
        uVar2 = 8;
        lVar4 = 7;
      }
      else {
        if (param_1[1] != 1) {
          return;
        }
        uVar3 = 0xfffffffb;
        uVar2 = 4;
        lVar4 = 8;
      }
      *param_2 = (uint)param_1[3] >> lVar4 & uVar2 | *param_2 & uVar3;
    }
switchD_0002243c_caseD_2:
    return;
  }
}


//==== FUNC FUN_00022778 @ 00022778

undefined8 FUN_00022778(int *param_1,int param_2)

{
  int iVar1;
  uint local_34;
  uint local_28;
  uint local_24;
  
  local_24 = 0;
  local_28 = 0;
  local_34 = 0;
  for (iVar1 = 0; iVar1 != param_2; iVar1 = iVar1 + 1) {
    FUN_00022420(param_1,&local_24,&local_28,&local_34);
    param_1 = param_1 + 4;
  }
  if (local_24 != 0) {
    *(uint *)(DAT_000d7c48 + 0x1018) = local_24;
  }
  if (local_28 != 0) {
    *(uint *)(DAT_000d7c48 + 0x1024) = local_28;
  }
  if (local_34 != 0) {
    *(uint *)(&DAT_000a8838 + DAT_000d7c48) = local_34;
  }
  return 0;
}


//==== FUNC FUN_00022828 @ 00022828

undefined8 FUN_00022828(uint param_1,undefined8 *param_2,uint param_3)

{
  uint uVar1;
  bool bVar2;
  uint uVar3;
  long lVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  long lVar8;
  long lVar9;
  ulong uVar10;
  undefined1 *puVar11;
  uint uVar12;
  ulong uVar13;
  uint uVar14;
  uint uVar15;
  undefined4 *puVar16;
  undefined4 *puVar17;
  uint uVar18;
  int *piVar19;
  uint *puVar20;
  
  piVar19 = (int *)param_2[4];
  if (piVar19 != (int *)0x0) {
    lVar4 = FUN_00022cf8(param_1);
    if (*piVar19 != 0) {
      uVar12 = 1 << (ulong)(*piVar19 - 1U & 0x1f);
      if ((param_3 >> 8 & 1) != 0) {
        uVar12 = uVar12 | *(ushort *)(&LAB_000020e8 + lVar4 + DAT_000d7c48);
      }
      *(uint *)(&LAB_000020e8 + lVar4 + DAT_000d7c48) = uVar12;
      *(int *)(&DAT_00082800 + DAT_000d7c48 + (ulong)(*piVar19 * 4 - 4)) = piVar19[2] + -1;
    }
    if (piVar19[1] - 1U < 3) {
      uVar12 = 1 << (ulong)(piVar19[1] - 1U & 0x1f);
      if ((param_3 >> 8 & 1) != 0) {
        uVar12 = uVar12 | *(ushort *)(&LAB_000020e4 + lVar4 + DAT_000d7c48);
      }
      *(uint *)(&LAB_000020e4 + lVar4 + DAT_000d7c48) = uVar12;
      *(undefined4 *)
       (&DAT_00084004 + *(long *)(&DAT_000d7bd8 + (ulong)(uint)piVar19[1] * 8) + DAT_000d7c48) = 3;
    }
  }
  puVar20 = (uint *)*param_2;
  if (puVar20 != (uint *)0x0) {
    uVar13 = (ulong)*puVar20;
    if (7 < *puVar20) {
      uVar13 = 0;
    }
    lVar4 = FUN_00022cf8(param_1);
    lVar4 = lVar4 + DAT_000d7c48;
    uVar10 = (ulong)(uint)(&DAT_00053770)[uVar13];
    uVar12 = *(uint *)(lVar4 + 0x2000 + (ulong)(uint)(&DAT_00053750)[uVar13]);
    uVar14 = *(uint *)(lVar4 + 0x2040 + uVar10);
    uVar15 = *(uint *)(&LAB_00002070 + uVar10 + lVar4);
    if (*(uint **)(puVar20 + 6) != (uint *)0x0) {
      uVar12 = uVar12 & 0xfe000000 | uVar12 & 0xffffff | (**(uint **)(puVar20 + 6) & 1) << 0x18;
    }
    puVar16 = *(undefined4 **)(puVar20 + 2);
    if (puVar16 != (undefined4 *)0x0) {
      uVar15 = 0;
      uVar12 = uVar12 & 0x1000000;
      uVar18 = 0x100000;
      uVar3 = 0x10000;
      uVar5 = 0x1000;
      uVar6 = 0x100;
      uVar7 = 0x10;
      for (lVar8 = 1; puVar16 = puVar16 + 2, lVar8 != 9; lVar8 = lVar8 + 1) {
        bVar2 = lVar8 == 8;
        uVar1 = 0;
        if (!bVar2) {
          uVar1 = (uint)lVar8;
        }
        puVar17 = puVar16;
        for (lVar9 = 0; lVar9 != 2; lVar9 = lVar9 + 1) {
          switch(*puVar17) {
          case 1:
            uVar12 = uVar12 & 0xfffffff8 | uVar1 & 7;
            uVar14 = uVar14 & 0xfffffffe | (uint)bVar2;
            break;
          case 2:
            uVar12 = uVar12 & 0xffffffc7 | (uVar1 & 7) << 3;
            uVar14 = uVar14 & 0xfffffffb | (uint)bVar2 << 2;
            break;
          case 3:
            uVar12 = uVar12 & 0xfffffe3f | (uVar1 & 7) << 6;
            uVar14 = uVar14 & 0xffffffef | (uint)bVar2 << 4;
            break;
          case 4:
            uVar12 = uVar12 & 0xe3ffffff | (uVar1 & 7) << 0x1a;
            uVar14 = uVar14 & 0xffffffbf | (uint)bVar2 << 6;
            break;
          case 0xb:
            uVar12 = uVar12 & 0xffe3ffff | (uVar1 & 7) << 0x12;
            uVar14 = uVar14 & 0xfffeffff | (uint)bVar2 << 0x10;
            break;
          case 0xc:
            uVar12 = uVar12 & 0xff1fffff | (uVar1 & 7) << 0x15;
            uVar14 = uVar14 & 0xfffbffff | (uint)bVar2 << 0x12;
            break;
          case 0xd:
            uVar15 = uVar15 & 0xfffffff0 | (uint)lVar8;
            break;
          case 0xe:
            uVar15 = uVar15 & 0xffffff0f | uVar7;
            break;
          case 0x15:
            uVar15 = uVar15 & 0xfffff0ff | uVar6;
            break;
          case 0x16:
            uVar15 = uVar15 & 0xffff0fff | uVar5;
            break;
          case 0x17:
            uVar15 = uVar15 & 0xfff0ffff | uVar3;
            break;
          case 0x18:
            uVar15 = uVar15 & 0xff0fffff | uVar18;
          }
          puVar17 = puVar17 + 1;
        }
        uVar18 = uVar18 + 0x100000;
        uVar3 = uVar3 + 0x10000;
        uVar5 = uVar5 + 0x1000;
        uVar6 = uVar6 + 0x100;
        uVar7 = uVar7 + 0x10;
      }
    }
    *(uint *)((ulong)(uint)(&DAT_00053750)[uVar13] + lVar4 + 0x2000) = uVar12;
    *(uint *)(uVar10 + lVar4 + 0x2040) = uVar14;
    *(uint *)(&LAB_00002070 + uVar10 + lVar4) = uVar15;
  }
  puVar20 = (uint *)param_2[1];
  if (puVar20 != (uint *)0x0) {
    lVar4 = FUN_00022cf8(param_1);
    uVar12 = *puVar20;
    if (uVar12 < 7) {
      *(uint *)(&LAB_00002014 + lVar4 + DAT_000d7c48) = (puVar20[1] & 1) << 0x11;
      uVar14 = 2;
      if (uVar12 == 2) {
        uVar14 = 3;
      }
      if ((param_3 & 0x40) != 0) {
        uVar12 = uVar14;
      }
      uVar12 = 1 << (ulong)(uVar12 - 1 & 0x1f);
      if ((param_3 >> 8 & 1) == 0) {
        puVar11 = &LAB_000020f4;
        *(uint *)(&LAB_00002134 + lVar4 + DAT_000d7c48) = uVar12;
      }
      else {
        uVar12 = uVar12 | *(ushort *)(&LAB_000020f4 + lVar4 + DAT_000d7c48);
        puVar11 = &LAB_000020f4;
      }
    }
    else {
      if (uVar12 != 0xc) goto LAB_00022be4;
      uVar12 = 4;
      puVar11 = &LAB_000020ec;
    }
    *(uint *)(puVar11 + DAT_000d7c48 + lVar4) = uVar12;
  }
LAB_00022be4:
  puVar20 = (uint *)param_2[2];
  if (puVar20 != (uint *)0x0) {
    FUN_00024858(*puVar20,(long)puVar20,param_3);
  }
  return 0;
}


//==== FUNC FUN_00022c1c @ 00022c1c

undefined8 FUN_00022c1c(uint param_1,uint *param_2,int param_3,uint param_4)

{
  int iVar1;
  long lVar2;
  uint uVar3;
  
  lVar2 = FUN_00022cf8(param_1);
  uVar3 = *param_2;
  if ((uVar3 & 0x80010000) != 0) {
    if (*(int *)(&LAB_000020e8 + lVar2 + DAT_000d7c48) != 0) {
      *(int *)(&LAB_00002104 + lVar2 + DAT_000d7c48) =
           *(int *)(&LAB_000020e8 + lVar2 + DAT_000d7c48);
      uVar3 = uVar3 | 0x400000;
    }
    if (*(int *)(&LAB_000020e4 + lVar2 + DAT_000d7c48) != 0) {
      *(int *)(&LAB_00002100 + lVar2 + DAT_000d7c48) =
           *(int *)(&LAB_000020e4 + lVar2 + DAT_000d7c48);
      uVar3 = uVar3 | 0x800000;
    }
    iVar1 = *(int *)(&LAB_000020f4 + lVar2 + DAT_000d7c48);
    if (iVar1 != 0) {
      *(int *)(&LAB_00002110 + lVar2 + DAT_000d7c48) = iVar1;
      uVar3 = uVar3 | 0x40000000;
      *(int *)(&LAB_00002128 + lVar2 + DAT_000d7c48) = iVar1;
    }
    if (*(int *)(&LAB_000020ec + lVar2 + DAT_000d7c48) != 0) {
      *(int *)(&LAB_00002108 + lVar2 + DAT_000d7c48) =
           *(int *)(&LAB_000020ec + lVar2 + DAT_000d7c48);
    }
  }
  *(uint *)(&LAB_00002018 + lVar2 + DAT_000d7c48) = uVar3;
  if ((param_3 == 2) || ((param_4 & 1) != 0)) {
    *(undefined4 *)(&LAB_0000201c + lVar2 + DAT_000d7c48) = 1;
  }
  return 0;
}


//==== FUNC FUN_00022cf8 @ 00022cf8

undefined8 FUN_00022cf8(uint param_1)

{
  if ((param_1 == 0) || (8 < param_1 || *(uint *)(DAT_000d7450 + 0x2c) < param_1)) {
    return 0;
  }
  return (&DAT_000d7798)[param_1];
}


//==== FUNC FUN_00022d2c @ 00022d2c

ulong FUN_00022d2c(uint param_1,uint *param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  int iVar6;
  uint uVar7;
  ushort uVar8;
  ushort uVar9;
  uint uVar10;
  undefined4 uVar11;
  long lVar12;
  long lVar13;
  ulong uVar14;
  uint uVar15;
  uint *puVar16;
  ushort *puVar17;
  long *plVar18;
  undefined8 *puVar19;
  uint uVar20;
  uint local_84;
  uint local_80;
  uint local_7c;
  uint local_78;
  uint local_74;
  
  puVar19 = *(undefined8 **)(param_2 + 2);
  if (puVar19 == (undefined8 *)0x0) {
    uVar14 = 0;
    goto LAB_000230e4;
  }
  puVar16 = (uint *)*puVar19;
  uVar15 = param_2[1];
  if (puVar16 != (uint *)0x0) {
    uVar4 = *param_2;
    lVar12 = FUN_00023138(param_1);
    lVar13 = lVar12 + 0x66000;
    uVar7 = *(uint *)(lVar12 + 0x66004 + DAT_000d7c48);
    if ((puVar16[0x16] >> 2 & 1) == 0) {
      uVar20 = *puVar16;
      if (uVar20 - 1 < 0x1e) {
        local_78 = 0;
        local_74 = puVar16[4];
        local_7c = 0;
        uVar20 = (uint)(ushort)puVar16[6];
        local_84 = 0;
        local_80 = 0;
      }
      else if (uVar20 - 0x1f < 0xc) {
        local_7c = 0;
        local_74 = puVar16[4];
        local_80 = 0;
        local_78 = puVar16[8];
        local_84 = 0;
        uVar20 = (uint)(ushort)puVar16[6] | puVar16[10] << 0x10;
      }
      else {
        if (3 < uVar20 - 0x2b) goto LAB_0002302c;
        local_74 = puVar16[4];
        local_78 = puVar16[8];
        local_7c = puVar16[0xc];
        uVar20 = (uint)(ushort)puVar16[6] | puVar16[10] << 0x10;
        local_84 = (uint)(ushort)puVar16[0xe];
        local_80 = 0;
      }
    }
    else {
      local_74 = puVar16[4];
      if (*(int *)(DAT_000d7450 + 0x2a0) == 2) {
        local_78 = puVar16[0xc];
        local_7c = puVar16[8];
        local_80 = puVar16[0x10];
        local_84 = (uint)(ushort)puVar16[10] | puVar16[0x12] << 0x10;
        uVar20 = (uint)(ushort)puVar16[6] | puVar16[0xe] << 0x10;
      }
      else {
        local_7c = 0;
        local_78 = puVar16[8];
        local_80 = 0;
        local_84 = 0;
        uVar20 = (uint)(ushort)puVar16[6] | puVar16[10] << 0x10;
      }
    }
    uVar1 = *(uint *)(lVar13 + DAT_000d7c48) & 0x4000;
    uVar2 = puVar16[0x16] & 4;
    uVar3 = uVar7 & 0xfffffffe;
    if (uVar2 != 0) {
      uVar3 = uVar7 | 1;
    }
    if (((uVar4 | 1) == 3) && (uVar15 != 0)) {
      FUN_000261d0((ulong)uVar15,7,*puVar16);
    }
    uVar10 = FUN_000240a4(puVar16);
    uVar7 = *puVar16;
    uVar4 = uVar10 | uVar1 | 0x8000;
    if (0x16 < uVar7 - 0x18) {
      uVar4 = uVar10 & 0xffff7fff | uVar1;
    }
    uVar14 = (ulong)uVar7;
    if (0x2e < uVar7) {
      uVar14 = 0;
    }
    uVar11 = (&DAT_000cea18)[uVar14];
    if ((((byte)puVar16[0x16] >> 4 & 1) != 0) && (*(code **)(DAT_000d7450 + 0x1e0) != (code *)0x0))
    {
      uVar11 = (**(code **)(DAT_000d7450 + 0x1e0))((ulong)uVar7,uVar11);
    }
    uVar7 = puVar16[2];
    uVar1 = puVar16[1];
    *(uint *)(lVar13 + DAT_000d7c48 + 0xc) = local_74;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x10) = local_78;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x14) = local_7c;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x18) = local_80;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x1c) = uVar20;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x20) = local_84;
    *(uint *)(DAT_000d7c48 + lVar13) = uVar4;
    *(undefined4 *)(lVar13 + DAT_000d7c48 + 8) = uVar11;
    *(uint *)(DAT_000d7c48 + lVar12 + 0x66004) = uVar3;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x48) = uVar2 << 8;
    *(uint *)(lVar13 + DAT_000d7c48 + 0x2c0) = (uint)(ushort)uVar1 | uVar7 << 0x10;
  }
LAB_0002302c:
  puVar17 = (ushort *)puVar19[1];
  if (puVar17 != (ushort *)0x0) {
    lVar13 = FUN_00023138(param_1);
    iVar5 = *(int *)(puVar17 + 6);
    uVar8 = puVar17[4];
    uVar9 = *puVar17;
    iVar6 = *(int *)(puVar17 + 2);
    if (uVar15 != 0) {
      FUN_000261ac((ulong)uVar15,(long)puVar17);
    }
    *(uint *)(lVar13 + 0x66000 + DAT_000d7c48 + 0x74) = (uint)uVar8 | iVar5 << 0x10;
    *(uint *)(lVar13 + 0x66000 + DAT_000d7c48 + 0x2c4) = (uint)uVar9 | iVar6 << 0x10;
  }
  plVar18 = (long *)puVar19[2];
  if (plVar18 != (long *)0x0) {
    lVar13 = FUN_00023138(param_1);
    lVar13 = lVar13 + 0x66000;
    uVar15 = *(uint *)(lVar13 + DAT_000d7c48);
    if (*plVar18 == 0) {
      uVar15 = uVar15 & 0xffffbfff;
    }
    else {
      *(int *)(lVar13 + DAT_000d7c48 + 0x78) = (int)plVar18[1];
      uVar15 = uVar15 | 0x4000;
    }
    *(uint *)(DAT_000d7c48 + lVar13) = uVar15;
  }
  uVar15 = 0;
  if (puVar19[3] != 0) {
    uVar15 = 3;
  }
  uVar14 = (ulong)uVar15;
LAB_000230e4:
  if (*(undefined8 **)(param_2 + 10) == (undefined8 *)0x0) {
    return uVar14;
  }
  uVar14 = FUN_000262e4(param_2[1],*(undefined8 **)(param_2 + 10));
  return uVar14;
}


//==== FUNC FUN_00023134 @ 00023134

void FUN_00023134(void)

{
  return;
}


//==== FUNC FUN_00023138 @ 00023138

undefined8 FUN_00023138(uint param_1)

{
  if ((param_1 == 0) || (*(uint *)(DAT_000d7450 + 0x30) < param_1)) {
    return 0;
  }
  return (&DAT_000d77e0)[param_1];
}


//==== FUNC FUN_00023168 @ 00023168

undefined8 FUN_00023168(uint param_1,undefined8 *param_2)

{
  byte *pbVar1;
  long lVar2;
  byte *pbVar3;
  long lVar4;
  undefined *puVar5;
  long lVar6;
  uint *puVar7;
  
  puVar7 = (uint *)*param_2;
  if (puVar7 != (uint *)0x0) {
    FUN_00023b0c((long)puVar7);
    FUN_00023b54(0xd7bf8,puVar7);
    lVar2 = *(long *)(puVar7 + 0xe);
    if (param_1 - 1 < 6) {
      lVar6 = (&DAT_000d7b28)[param_1];
    }
    else {
      lVar6 = 0;
    }
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6) =
         (uint)DAT_000d7c00 & 1 | ((uint)DAT_000d7c08 & 1) << 1 | ((uint)DAT_000d7bf8 & 1) << 2;
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 4) =
         DAT_000d7c34 & 1 | (*(uint *)(lVar2 + 0x14) & 0xf) << 3 |
         (*(uint *)(lVar2 + 0x18) & 1) << 7 | (DAT_000d7c28 & 0x3ff) << 8 |
         (DAT_000d7c3c & 3) << 0x12 | (DAT_000d7c2c & 0xff) << 0x14 | 2;
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 8) =
         (uint)*(ushort *)(lVar2 + 0x3c) | *(int *)(lVar2 + 0x40) << 0x10;
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0xc) =
         (uint)*(ushort *)(lVar2 + 0x44) | *(int *)(lVar2 + 0x48) << 0x10;
    *(int *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x10) = *(int *)(lVar2 + 0x4c) << 0x10;
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x14) =
         *(uint *)(lVar2 + 0x50) & 0x3ff | *(int *)(lVar2 + 0x54) << 0x10;
    *(undefined4 *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x18) = *(undefined4 *)(lVar2 + 0x58);
    *(undefined4 *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x1c) = *(undefined4 *)(lVar2 + 0x60);
    *(undefined4 *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x20) = *(undefined4 *)(lVar2 + 0x5c);
    *(undefined4 *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x24) = *(undefined4 *)(lVar2 + 100);
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x28) =
         (uint)*(ushort *)(lVar2 + 0x6c) | *(int *)(lVar2 + 0x68) << 0x10;
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x2c) =
         (uint)*(ushort *)(lVar2 + 0x74) | *(int *)(lVar2 + 0x70) << 0x10;
    pbVar3 = (byte *)(lVar2 + 0xa6);
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x30) =
         *(uint *)(lVar2 + 0x78) & 0x1f | (*(uint *)(lVar2 + 0x7c) & 0x1f) << 5 |
         (DAT_000d7c30 & 0xff) << 10;
    *(undefined4 *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x34) = *(undefined4 *)(lVar2 + 0x80);
    *(uint *)(&DAT_00081000 + DAT_000d7c48 + lVar6 + 0x38) =
         *(uint *)(lVar2 + 0x84) & 0xf | (*(uint *)(lVar2 + 0x88) & 0x1f) << 4 |
         (*(uint *)(lVar2 + 0x8c) & 0x1f) << 9 | (*(uint *)(lVar2 + 0x90) & 0xf) << 0xe |
         (*(uint *)(lVar2 + 0x94) & 0xf) << 0x12;
    puVar5 = &DAT_00081074 + lVar6;
    for (lVar4 = 0; lVar4 != 0xf; lVar4 = lVar4 + 1) {
      *(uint *)(puVar5 + DAT_000d7c48) = (uint)*pbVar3;
      *(uint *)(puVar5 + DAT_000d7c48 + 0x3c) = (uint)pbVar3[0xf];
      pbVar1 = pbVar3 + 0x1e;
      pbVar3 = pbVar3 + 1;
      *(int *)(puVar5 + DAT_000d7c48 + 0x78) = (int)(char)*pbVar1;
      puVar5 = puVar5 + 4;
    }
    puVar5 = &DAT_0008103c + lVar6;
    pbVar3 = (byte *)(lVar2 + 0x98);
    for (lVar6 = 0; lVar6 != 0xe; lVar6 = lVar6 + 1) {
      *(uint *)(puVar5 + DAT_000d7c48) = (uint)*pbVar3;
      puVar5 = puVar5 + 4;
      pbVar3 = pbVar3 + 1;
    }
  }
  return 0;
}


//==== FUNC FUN_000233e4 @ 000233e4

undefined8 FUN_000233e4(undefined8 param_1,long *param_2)

{
  int *piVar1;
  undefined8 *puVar2;
  
  if (*param_2 != 0) {
    FUN_00023b0c(*param_2);
    FUN_00023b54(0xd7bf8,(uint *)*param_2);
  }
  puVar2 = (undefined8 *)param_2[1];
  if (puVar2 != (undefined8 *)0x0) {
    piVar1 = (int *)*puVar2;
    *(byte *)puVar2[1] = (byte)piVar1[1] | (byte)(*piVar1 << 4);
    *(undefined1 *)(puVar2[1] + 1) = 0;
    *(undefined1 *)(puVar2[1] + 2) = 0;
    *(byte *)(puVar2[1] + 3) = (byte)piVar1[5] | (byte)(piVar1[4] << 4);
    *(byte *)(puVar2[1] + 4) =
         (byte)((uint)piVar1[0xe] >> 8) & 3 | (byte)(piVar1[0xc] << 2) | (byte)(piVar1[10] << 3) |
         (byte)(*(long *)(piVar1 + 8) << 4) | (byte)(*(long *)(piVar1 + 6) << 5);
    *(char *)(puVar2[1] + 5) = (char)(piVar1[0xe] << 4);
    *(char *)(puVar2[1] + 6) = (char)((uint)piVar1[0xf] >> 8);
    *(char *)(puVar2[1] + 7) = (char)piVar1[0xf];
    *(char *)(puVar2[1] + 8) = (char)((uint)piVar1[0x10] >> 8);
    *(char *)(puVar2[1] + 9) = (char)piVar1[0x10];
    *(char *)(puVar2[1] + 10) = (char)((uint)piVar1[0x11] >> 8);
    *(char *)(puVar2[1] + 0xb) = (char)piVar1[0x11];
    *(char *)(puVar2[1] + 0xc) = (char)((uint)piVar1[0x12] >> 8);
    *(char *)(puVar2[1] + 0xd) = (char)piVar1[0x12];
    *(char *)(puVar2[1] + 0xe) = (char)((uint)piVar1[0x13] >> 8);
    *(char *)(puVar2[1] + 0xf) = (char)piVar1[0x13];
    *(char *)(puVar2[1] + 0x10) = (char)((uint)piVar1[0x14] >> 8);
    *(char *)(puVar2[1] + 0x11) = (char)piVar1[0x14];
    *(char *)(puVar2[1] + 0x12) = (char)((uint)piVar1[0x15] >> 8);
    *(char *)(puVar2[1] + 0x13) = (char)piVar1[0x15];
    *(undefined1 *)(puVar2[1] + 0x14) = 0;
    *(char *)(puVar2[1] + 0x15) = (char)piVar1[0x16];
    *(char *)(puVar2[1] + 0x16) = (char)((uint)piVar1[0x17] >> 8);
    *(char *)(puVar2[1] + 0x17) = (char)piVar1[0x17];
    *(char *)(puVar2[1] + 0x18) = (char)((uint)piVar1[0x18] >> 8);
    *(char *)(puVar2[1] + 0x19) = (char)piVar1[0x18];
    *(undefined1 *)(puVar2[1] + 0x1a) = 0;
    *(char *)(puVar2[1] + 0x1b) = (char)piVar1[0x19];
    *(char *)(puVar2[1] + 0x1c) = (char)((uint)piVar1[0x1a] >> 8);
    *(char *)(puVar2[1] + 0x1d) = (char)piVar1[0x1a];
    *(char *)(puVar2[1] + 0x1e) = (char)((uint)piVar1[0x1b] >> 8);
    *(char *)(puVar2[1] + 0x1f) = (char)piVar1[0x1b];
    *(char *)(puVar2[1] + 0x20) = (char)((uint)piVar1[0x1c] >> 8);
    *(char *)(puVar2[1] + 0x21) = (char)piVar1[0x1c];
    *(char *)(puVar2[1] + 0x22) = (char)((uint)piVar1[0x1d] >> 8);
    *(char *)(puVar2[1] + 0x23) = (char)piVar1[0x1d];
    *(char *)(puVar2[1] + 0x24) = (char)piVar1[0x1e];
    *(char *)(puVar2[1] + 0x25) = (char)piVar1[0x1f];
    *(char *)(puVar2[1] + 0x26) = (char)((uint)piVar1[0x20] >> 8);
    *(char *)(puVar2[1] + 0x27) = (char)piVar1[0x20];
    *(char *)(puVar2[1] + 0x28) = (char)piVar1[0x21];
    *(char *)(puVar2[1] + 0x29) = (char)piVar1[0x22];
    *(char *)(puVar2[1] + 0x2a) = (char)piVar1[0x23];
    *(byte *)(puVar2[1] + 0x2b) = (byte)piVar1[0x25] | (byte)(piVar1[0x24] << 4);
    *(char *)(puVar2[1] + 0x2c) = (char)piVar1[0x26];
    *(undefined1 *)(puVar2[1] + 0x2d) = *(undefined1 *)((long)piVar1 + 0x99);
    *(undefined1 *)(puVar2[1] + 0x2e) = *(undefined1 *)((long)piVar1 + 0x9a);
    *(undefined1 *)(puVar2[1] + 0x2f) = *(undefined1 *)((long)piVar1 + 0x9b);
    *(char *)(puVar2[1] + 0x30) = (char)piVar1[0x27];
    *(undefined1 *)(puVar2[1] + 0x31) = *(undefined1 *)((long)piVar1 + 0x9d);
    *(undefined1 *)(puVar2[1] + 0x32) = *(undefined1 *)((long)piVar1 + 0x9e);
    *(undefined1 *)(puVar2[1] + 0x33) = *(undefined1 *)((long)piVar1 + 0x9f);
    *(char *)(puVar2[1] + 0x34) = (char)piVar1[0x28];
    *(undefined1 *)(puVar2[1] + 0x35) = *(undefined1 *)((long)piVar1 + 0xa1);
    *(undefined1 *)(puVar2[1] + 0x36) = *(undefined1 *)((long)piVar1 + 0xa2);
    *(undefined1 *)(puVar2[1] + 0x37) = *(undefined1 *)((long)piVar1 + 0xa3);
    *(char *)(puVar2[1] + 0x38) = (char)piVar1[0x29];
    *(undefined1 *)(puVar2[1] + 0x39) = *(undefined1 *)((long)piVar1 + 0xa5);
    *(byte *)(puVar2[1] + 0x3a) =
         *(char *)((long)piVar1 + 0xa6) << 3 | *(byte *)((long)piVar1 + 0xb5) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x3b) =
         *(byte *)(piVar1 + 0x31) & 0x3f | *(char *)((long)piVar1 + 0xb5) << 6;
    *(byte *)(puVar2[1] + 0x3c) =
         *(char *)((long)piVar1 + 0xa7) << 3 | *(byte *)((long)piVar1 + 0xb6) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x3d) =
         *(byte *)((long)piVar1 + 0xc5) & 0x3f | *(char *)((long)piVar1 + 0xb6) << 6;
    *(byte *)(puVar2[1] + 0x3e) = (char)piVar1[0x2a] << 3 | *(byte *)((long)piVar1 + 0xb7) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x3f) =
         *(byte *)((long)piVar1 + 0xc6) & 0x3f | *(char *)((long)piVar1 + 0xb7) << 6;
    *(byte *)(puVar2[1] + 0x40) =
         *(char *)((long)piVar1 + 0xa9) << 3 | *(byte *)(piVar1 + 0x2e) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x41) = *(byte *)((long)piVar1 + 199) & 0x3f | (char)piVar1[0x2e] << 6;
    *(byte *)(puVar2[1] + 0x42) =
         *(char *)((long)piVar1 + 0xaa) << 3 | *(byte *)((long)piVar1 + 0xb9) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x43) =
         *(byte *)(piVar1 + 0x32) & 0x3f | *(char *)((long)piVar1 + 0xb9) << 6;
    *(byte *)(puVar2[1] + 0x44) =
         *(char *)((long)piVar1 + 0xab) << 3 | *(byte *)((long)piVar1 + 0xba) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x45) =
         *(byte *)((long)piVar1 + 0xc9) & 0x3f | *(char *)((long)piVar1 + 0xba) << 6;
    *(byte *)(puVar2[1] + 0x46) = (char)piVar1[0x2b] << 3 | *(byte *)((long)piVar1 + 0xbb) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x47) =
         *(byte *)((long)piVar1 + 0xca) & 0x3f | *(char *)((long)piVar1 + 0xbb) << 6;
    *(byte *)(puVar2[1] + 0x48) =
         *(char *)((long)piVar1 + 0xad) << 3 | *(byte *)(piVar1 + 0x2f) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x49) = *(byte *)((long)piVar1 + 0xcb) & 0x3f | (char)piVar1[0x2f] << 6;
    *(byte *)(puVar2[1] + 0x4a) =
         *(char *)((long)piVar1 + 0xae) << 3 | *(byte *)((long)piVar1 + 0xbd) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x4b) =
         *(byte *)(piVar1 + 0x33) & 0x3f | *(char *)((long)piVar1 + 0xbd) << 6;
    *(byte *)(puVar2[1] + 0x4c) =
         *(char *)((long)piVar1 + 0xaf) << 3 | *(byte *)((long)piVar1 + 0xbe) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x4d) =
         *(byte *)((long)piVar1 + 0xcd) & 0x3f | *(char *)((long)piVar1 + 0xbe) << 6;
    *(byte *)(puVar2[1] + 0x4e) = (char)piVar1[0x2c] << 3 | *(byte *)((long)piVar1 + 0xbf) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x4f) =
         *(byte *)((long)piVar1 + 0xce) & 0x3f | *(char *)((long)piVar1 + 0xbf) << 6;
    *(byte *)(puVar2[1] + 0x50) =
         *(char *)((long)piVar1 + 0xb1) << 3 | *(byte *)(piVar1 + 0x30) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x51) = *(byte *)((long)piVar1 + 0xcf) & 0x3f | (char)piVar1[0x30] << 6;
    *(byte *)(puVar2[1] + 0x52) =
         *(byte *)((long)piVar1 + 0xc1) >> 2 & 0x1f | *(char *)((long)piVar1 + 0xb2) << 3;
    *(byte *)(puVar2[1] + 0x53) =
         *(byte *)(piVar1 + 0x34) & 0x3f | *(char *)((long)piVar1 + 0xc1) << 6;
    *(byte *)(puVar2[1] + 0x54) =
         *(char *)((long)piVar1 + 0xb3) << 3 | *(byte *)((long)piVar1 + 0xc2) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x55) =
         *(byte *)((long)piVar1 + 0xd1) & 0x3f | *(char *)((long)piVar1 + 0xc2) << 6;
    *(byte *)(puVar2[1] + 0x56) = (char)piVar1[0x2d] << 3 | *(byte *)((long)piVar1 + 0xc3) >> 2 & 7;
    *(byte *)(puVar2[1] + 0x57) =
         *(byte *)((long)piVar1 + 0xd2) & 0x3f | *(char *)((long)piVar1 + 0xc3) << 6;
    *(undefined1 *)(puVar2[1] + 0x58) = 0;
    *(undefined1 *)(puVar2[1] + 0x59) = 0;
    *(undefined1 *)(puVar2[1] + 0x5a) = 0;
    *(undefined1 *)(puVar2[1] + 0x5b) = 0;
    *(undefined1 *)(puVar2[1] + 0x5c) = 0;
    *(undefined1 *)(puVar2[1] + 0x5d) = 0;
    *(undefined1 *)(puVar2[1] + 0x5e) = 0;
    *(undefined1 *)(puVar2[1] + 0x5f) = 0;
    *(undefined1 *)(puVar2[1] + 0x60) = 0;
    *(undefined1 *)(puVar2[1] + 0x61) = 0;
    *(undefined1 *)(puVar2[1] + 0x62) = 0;
    *(undefined1 *)(puVar2[1] + 99) = 0;
    *(undefined1 *)(puVar2[1] + 100) = 0;
    *(undefined1 *)(puVar2[1] + 0x65) = 0;
    *(undefined1 *)(puVar2[1] + 0x66) = 0;
    *(undefined1 *)(puVar2[1] + 0x67) = 0;
    *(undefined1 *)(puVar2[1] + 0x68) = 0;
    *(undefined1 *)(puVar2[1] + 0x69) = 0;
    *(undefined1 *)(puVar2[1] + 0x6a) = 0;
    *(undefined1 *)(puVar2[1] + 0x6b) = 0;
    *(undefined1 *)(puVar2[1] + 0x6c) = 0;
    *(undefined1 *)(puVar2[1] + 0x6d) = 0;
    *(undefined1 *)(puVar2[1] + 0x6e) = 0;
    *(undefined1 *)(puVar2[1] + 0x6f) = 0;
    *(undefined1 *)(puVar2[1] + 0x70) = 0;
    *(undefined1 *)(puVar2[1] + 0x71) = 0;
    *(undefined1 *)(puVar2[1] + 0x72) = 0;
    *(undefined1 *)(puVar2[1] + 0x73) = 0;
    *(undefined1 *)(puVar2[1] + 0x74) = 0;
    *(undefined1 *)(puVar2[1] + 0x75) = 0;
    *(undefined1 *)(puVar2[1] + 0x76) = 0;
    *(undefined1 *)(puVar2[1] + 0x77) = 0;
    *(undefined1 *)(puVar2[1] + 0x78) = 0;
    *(undefined1 *)(puVar2[1] + 0x79) = 0;
    *(undefined1 *)(puVar2[1] + 0x7a) = 0;
    *(undefined1 *)(puVar2[1] + 0x7b) = 0;
    *(undefined1 *)(puVar2[1] + 0x7c) = 0;
    *(undefined1 *)(puVar2[1] + 0x7d) = 0;
    *(undefined1 *)(puVar2[1] + 0x7e) = 0;
    *(undefined1 *)(puVar2[1] + 0x7f) = 0;
  }
  return 0;
}


//==== FUNC FUN_00023b0c @ 00023b0c

void FUN_00023b0c(long param_1)

{
  undefined8 uVar1;
  
  uVar1 = 1;
  if (*(long *)(param_1 + 0x10) != 1) {
    if (*(long *)(param_1 + 0x18) != 1) goto LAB_00023b38;
    uVar1 = 0;
  }
  DAT_000d7c00 = 1;
  DAT_000d7c08 = uVar1;
LAB_00023b38:
  if (*(int *)(param_1 + 0x2c) == 0) {
    DAT_000d7bf8 = 1;
    return;
  }
  return;
}


//==== FUNC FUN_00023b54 @ 00023b54

void FUN_00023b54(long param_1,uint *param_2)

{
  undefined *puVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  double dVar9;
  int iVar10;
  uint uVar11;
  int iVar12;
  undefined4 uVar13;
  long lVar14;
  uint uVar15;
  long lVar16;
  uint *puVar17;
  undefined1 *puVar18;
  uint uVar19;
  long lVar20;
  int iVar21;
  int iVar22;
  undefined1 *puVar23;
  undefined4 *puVar24;
  int iVar25;
  float fVar26;
  double dVar27;
  
  lVar14 = *(long *)(param_2 + 0xe);
  iVar12 = *(int *)(lVar14 + 0x38);
  *(int *)(param_1 + 0x2c) = iVar12;
  uVar11 = *(uint *)(lVar14 + 0x10);
  *(int *)(param_1 + 0x30) = iVar12 << 4;
  *(uint *)(param_1 + 0x20) = uVar11;
  if (*(long *)(param_2 + 0xc) != 0) {
    uVar15 = *(uint *)(lVar14 + 0x48);
    uVar19 = *(uint *)(lVar14 + 0x50);
    iVar12 = 0xfc;
    if (9 < uVar11) {
      iVar12 = 0x114;
    }
    iVar22 = 0;
    goto LAB_00023f54;
  }
  *(undefined8 *)(lVar14 + 0x20) = 1;
  uVar11 = *param_2;
  *(uint *)(lVar14 + 0x40) = uVar11;
  *(uint *)(lVar14 + 0x3c) = param_2[1];
  if ((*(int *)(lVar14 + 0x44) == 0) || (*(int *)(lVar14 + 0x48) == 0)) {
    *(undefined4 *)(lVar14 + 0x44) = 0x10;
    *(uint *)(lVar14 + 0x48) = uVar11 >> 1;
  }
  if (*(int *)(lVar14 + 0x10) == 10) {
    if (*(int *)(lVar14 + 0x38) == 8) {
      uVar11 = 4;
      *(undefined4 *)(param_1 + 0x3c) = 1;
      goto LAB_00023c20;
    }
LAB_00023c1c:
    uVar11 = 0;
  }
  else {
    if (*(int *)(lVar14 + 0x10) != 8) goto LAB_00023c1c;
    if (*(int *)(lVar14 + 0x38) == 8) {
      uVar11 = 3;
      *(undefined4 *)(param_1 + 0x3c) = 0;
    }
    else {
      if (*(int *)(lVar14 + 0x38) != 0xc) goto LAB_00023c1c;
      uVar11 = 2;
      *(undefined4 *)(param_1 + 0x3c) = 0;
    }
  }
LAB_00023c20:
  if ((*(long *)(param_1 + 8) == 1) && (*(long *)(param_1 + 0x10) == 0)) {
    uVar15 = *(uint *)(lVar14 + 0x40) >> 1;
  }
  else {
    uVar15 = *(uint *)(lVar14 + 0x40);
  }
  uVar19 = *(uint *)(lVar14 + 0x48);
  uVar5 = 0;
  if (uVar19 != 0) {
    uVar5 = uVar15 / uVar19;
  }
  lVar16 = 0;
  DAT_000d7c38 = uVar11;
  param_2[0x10] = uVar5 * uVar19;
  lVar20 = *(long *)(param_1 + 0x10);
  puVar1 = &UNK_00053798;
  if (*(int *)(lVar14 + 8) != 1) {
    puVar1 = &UNK_00053a7c;
  }
  puVar24 = (undefined4 *)(puVar1 + (ulong)uVar11 * 0x94);
  uVar2 = puVar24[1];
  uVar13 = puVar24[2];
  uVar3 = puVar24[3];
  *(undefined4 *)(lVar14 + 0x50) = *puVar24;
  *(undefined4 *)(lVar14 + 100) = uVar2;
  uVar2 = puVar24[4];
  uVar4 = puVar24[5];
  *(undefined4 *)(lVar14 + 0x70) = uVar13;
  uVar13 = puVar24[6];
  *(undefined4 *)(lVar14 + 0x78) = uVar3;
  *(undefined4 *)(lVar14 + 0x7c) = uVar2;
  puVar18 = (undefined1 *)(lVar14 + 0xa6);
  *(undefined4 *)(lVar14 + 0x88) = uVar4;
  *(undefined4 *)(lVar14 + 0x8c) = uVar13;
  puVar24 = puVar24 + 0x16;
  puVar23 = &DAT_00053d60;
  for (; lVar16 != 0xf; lVar16 = lVar16 + 1) {
    *puVar18 = (char)puVar24[-0xf];
    puVar18[0xf] = (char)*puVar24;
    puVar18[0x1e] = *puVar23;
    puVar18 = puVar18 + 1;
    puVar24 = puVar24 + 1;
    puVar23 = puVar23 + 1;
  }
  *(undefined8 *)(lVar14 + 0x80) = 0x600002000;
  *(undefined8 *)(lVar14 + 0x90) = 0x300000003;
  puVar17 = &DAT_00053d70;
  puVar18 = (undefined1 *)(lVar14 + 0x98);
  for (lVar16 = 0; lVar16 != 0xe; lVar16 = lVar16 + 1) {
    *puVar18 = (char)(*puVar17 >> 6);
    puVar17 = puVar17 + 1;
    puVar18 = puVar18 + 1;
  }
  uVar15 = *(uint *)(lVar14 + 0x48);
  iVar22 = *(int *)(lVar14 + 0x44);
  *(int *)(lVar14 + 0x14) = *(int *)(lVar14 + 0x10) + 1;
  fVar26 = (float)NEON_ucvtf(*(undefined4 *)(param_1 + 0x2c));
  iVar10 = (int)((fVar26 * (float)uVar15 + 7.0) * 0.125);
  *(int *)(lVar14 + 0x4c) = iVar10;
  dVar9 = DAT_00053790;
  iVar25 = *(int *)(param_1 + 0x20);
  iVar12 = iVar25 * 4 + 4;
  uVar11 = 0x40;
  if (iVar25 != 0xc) {
    uVar11 = 0x30;
  }
  iVar21 = (iVar12 + uVar11) * 3 + -6;
  if (*(int *)(param_1 + 0x18) == 0) {
    iVar21 = iVar12 + iVar25 * 8 + uVar11 * 3 + -2;
  }
  uVar19 = iVar22 * iVar10 * 8 - iVar21;
  for (; iVar21 != 0; iVar21 = iVar21 + -1) {
    uVar6 = 0;
    if (uVar11 != 0) {
      uVar6 = uVar19 / uVar11;
    }
    if (uVar19 == uVar6 * uVar11) break;
    uVar19 = uVar19 + 1;
  }
  uVar19 = *(uint *)(lVar14 + 0x50);
  iVar12 = *(int *)(lVar14 + 0x80);
  uVar6 = (uVar15 + 2) / 3;
  fVar26 = (float)NEON_ucvtf(*(undefined4 *)(param_1 + 0x2c));
  uVar11 = iVar12 - *(int *)(lVar14 + 0x70);
  dVar27 = (double)(uint)((iVar12 + iVar21) - *(int *)(lVar14 + 0x70)) * DAT_00053790;
  uVar7 = 0;
  if (uVar11 != 0) {
    uVar7 = (uint)(iVar12 << 3) / uVar11;
  }
  iVar25 = (int)(((double)(iVar22 - 1) + -1.0 + (double)(uint)(*(int *)(lVar14 + 100) << 0xb)) /
                (double)(iVar22 - 1));
  *(uint *)(lVar14 + 0x54) =
       (int)((fVar26 + -1.0 +
             (float)(uVar11 + *(int *)(lVar14 + 100) * uVar6 + (int)(fVar26 * (float)uVar19))) /
            fVar26) - uVar19;
  iVar10 = (int)(((double)(uVar6 * iVar22) + -1.0 + dVar27) / (double)(uVar6 * iVar22));
  *(int *)(lVar14 + 0x68) = iVar25;
  *(int *)(lVar14 + 0x6c) = iVar10;
  iVar22 = *(int *)(param_1 + 0x2c);
  uVar11 = uVar6 + 8;
  if (uVar7 - 8 <= uVar6) {
    uVar11 = uVar7;
  }
  *(uint *)(lVar14 + 0x58) = uVar11;
  uVar7 = (iVar12 + iVar21) - (uVar19 * (int)((double)(uint)(iVar22 << 4) + 0.5) + 8 >> 4);
  uVar8 = 0;
  if (uVar11 - 8 != 0) {
    uVar8 = uVar6 / (uVar11 - 8);
  }
  *(uint *)(lVar14 + 0x74) = uVar7;
  uVar11 = 0;
  if (iVar12 - uVar7 != 0) {
    uVar11 = (uint)(iVar12 << 3) / (iVar12 - uVar7);
  }
  *(uint *)(lVar14 + 0x60) = uVar8;
  if (uVar11 < 10) {
    iVar12 = 0;
  }
  else {
    iVar12 = (int)(((double)uVar7 * dVar9) /
                  ((double)(uVar11 - 9) * (double)(uint)(iVar25 + iVar10)));
  }
  *(int *)(lVar14 + 0x5c) = iVar12;
  uVar11 = *(uint *)(param_1 + 0x20);
  iVar12 = 0xfc;
  if (9 < uVar11) {
    iVar12 = 0x114;
  }
  if (uVar5 >> (ulong)(1 < uVar5 && lVar20 == 1) < 2) {
    iVar22 = 0;
  }
  else {
    iVar22 = iVar12;
  }
LAB_00023f54:
  *(int *)(param_1 + 0x34) =
       (int)(((double)uVar15 + -1.0 + (double)(iVar12 + uVar19 + iVar22 + 0x2f)) / (double)uVar15);
  *(uint *)(param_1 + 0x38) = uVar11 * 2 + -9;
  uVar11 = *(uint *)(lVar14 + 0x48) % 3;
  if (uVar11 == 0) {
    uVar13 = 2;
  }
  else if (uVar11 == 2) {
    uVar13 = 1;
  }
  else {
    if (uVar11 != 1) {
      return;
    }
    uVar13 = 0;
  }
  *(undefined4 *)(param_1 + 0x44) = uVar13;
  return;
}


//==== FUNC FUN_00023fe8 @ 00023fe8

uint FUN_00023fe8(uint *param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  
  uVar2 = *param_1;
  if (0x2e < uVar2) {
    return 0;
  }
  uVar3 = *(uint *)(&DAT_000ce95c + (ulong)uVar2 * 4);
  if (((param_1[0x16] >> 4 & 1) != 0) && (DAT_000d7450 != 0)) {
    uVar3 = uVar3 & 0x3fffffff | *(int *)(DAT_000d7450 + 0x29c) << 0x1e;
  }
  if ((param_1[0x16] >> 2 & 1) == 0) {
    if (uVar2 - 0x1f < 0xc) {
      uVar1 = uVar3 & 0xfc7fffff | 0x1000000;
      if (*(long *)(param_1 + 0xe) != 1 || 1 < uVar2 - 0x21) {
        uVar1 = uVar3;
      }
      return uVar1;
    }
    if (((uVar2 - 0x2b < 4) && (*(long *)(param_1 + 0x12) == 1)) && ((uVar2 | 2) == 0x2e)) {
      uVar3 = uVar3 & 0xfc7fffff | 0x1000000;
    }
  }
  else if (uVar2 - 0x1f < 0xc) {
    uVar2 = uVar3 & 0xfc7fffff | 0x1000000;
    if (*(long *)(param_1 + 0x14) != 1) {
      uVar2 = uVar3;
    }
    return uVar2;
  }
  return uVar3;
}


//==== FUNC FUN_000240a4 @ 000240a4

uint FUN_000240a4(uint *param_1)

{
  uint uVar1;
  
  uVar1 = FUN_00023fe8(param_1);
  if ((uVar1 & 0x4000) != 0) {
    uVar1 = uVar1 & 0xffdfbfff | 0x200000;
  }
  return uVar1;
}


//==== FUNC FUN_000240d0 @ 000240d0

undefined8 FUN_000240d0(long *param_1)

{
  undefined4 uVar1;
  
  if (*param_1 != 0) {
    if ((int)param_1[1] == 1) {
      uVar1 = 0;
      if (param_1[2] != 0) {
        uVar1 = 4;
      }
    }
    else {
      uVar1 = 0;
    }
    *(undefined4 *)(DAT_000d7c48 + 0x13f0) = uVar1;
  }
  return 0;
}


//==== FUNC FUN_00024110 @ 00024110

ulong FUN_00024110(uint param_1,long *param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  int iVar9;
  uint *puVar10;
  uint *puVar11;
  uint uVar12;
  int iVar13;
  uint uVar14;
  int iVar15;
  uint uVar16;
  int *piVar17;
  long *plVar18;
  int *piVar19;
  uint uVar20;
  uint uVar21;
  uint uVar22;
  undefined1 auStack_e8 [8];
  int local_e0;
  int iStack_dc;
  int aiStack_d8 [8];
  uint local_b8;
  undefined8 local_b0;
  undefined8 uStack_a8;
  uint local_94;
  
  if (*param_2 != 0) {
    if (param_1 < 7) {
      uVar6 = FUN_000247a8(param_1);
      uVar12 = 0;
      if ((int)param_2[8] != 0) {
        uVar12 = (int)param_2[8] + 0xfU & 0xf;
      }
      *(uint *)(&DAT_0006b25c + (uVar6 & 0xffffffff) + DAT_000d7c48) =
           uVar12 | *(uint *)(&DAT_0006b25c + (uVar6 & 0xffffffff) + DAT_000d7c48) & 0xfffffff0;
      piVar17 = (int *)*param_2;
      uVar12 = *(uint *)(param_2 + 5);
      if (*piVar17 == 0) {
        iVar9 = piVar17[1];
        lVar7 = FUN_000247a8(param_1);
        if (iVar9 == 9) {
          FUN_0001432c((long)aiStack_d8,(long)piVar17,0x78);
          uVar14 = local_b8 >> 1;
          local_b8 = uVar14;
          uVar20 = (uint)local_b0 >> 1;
          uVar21 = (uint)((ulong)local_b0 >> 0x21);
          uVar22 = (uint)uStack_a8 >> 1;
          local_b0 = CONCAT44(uVar21,uVar20);
          uStack_a8 = CONCAT44((uint)((ulong)uStack_a8 >> 0x21),uVar22);
          uVar16 = local_94 >> 1;
          local_94 = uVar16;
          piVar19 = aiStack_d8;
        }
        else {
          uVar20 = piVar17[10];
          uVar21 = piVar17[0xb];
          uVar22 = piVar17[0xc];
          uVar14 = piVar17[8];
          uVar16 = piVar17[0x11];
          piVar19 = piVar17;
        }
        iVar3 = piVar19[9];
        iVar13 = piVar19[0x13];
        iVar4 = piVar19[0xe];
        iVar1 = uVar14 + uVar16 + uVar22 + uVar20 + uVar21 + piVar19[0x12];
        iVar5 = piVar19[0x14];
        iVar15 = piVar19[0xf];
        iVar2 = piVar19[0x10];
        lVar8 = lVar7 + 0x6ba88;
        *(uint *)(lVar8 + DAT_000d7c48 + -0xa80) = uVar22 & 0xffff | iVar1 * 0x10000;
        *(int *)(lVar8 + DAT_000d7c48 + -0xa7c) =
             (iVar15 + iVar3 + iVar2 + iVar4 + iVar13 + iVar5) * iVar1;
        *(int *)(lVar8 + DAT_000d7c48 + -0xa74) = piVar19[0x10] * iVar1;
        iVar15 = (piVar19[0x10] + piVar19[0xf]) * iVar1;
        iVar13 = (piVar19[0x10] + piVar19[0xf] + piVar19[9] + piVar19[0x14] + piVar19[0x13]) * iVar1
                 + -1;
        if (piVar19[1] == 9) {
          iVar15 = piVar19[0xb] + iVar15 + piVar19[0xc];
          iVar13 = iVar13 - piVar19[10];
        }
        *(int *)(lVar8 + DAT_000d7c48 + -0xa6c) = iVar15;
        *(int *)(lVar8 + DAT_000d7c48 + -0xa64) = iVar13;
        if (piVar19[0x13] == 0 && piVar19[0x14] == 0) {
          iVar15 = 0;
          iVar13 = 0;
        }
        else {
          iVar15 = iVar15 + piVar19[0x13] * iVar1;
          iVar13 = iVar13 - piVar19[0x14] * iVar1;
        }
        *(int *)(lVar8 + DAT_000d7c48 + -0xa5c) = iVar15;
        *(int *)(lVar8 + DAT_000d7c48 + -0xa54) = iVar13;
        uVar20 = piVar19[0xc] + piVar19[0xb];
        iVar1 = piVar19[0x11] + uVar20 + piVar19[0x12] + piVar19[8] + -1;
        *(uint *)(lVar8 + DAT_000d7c48 + -0xa4c) = uVar20 & 0xffff | iVar1 * 0x10000;
        if (piVar19[0x12] == 0 && piVar19[0x11] == 0) {
          uVar20 = 0;
        }
        else {
          uVar20 = piVar19[0x11] + uVar20 & 0xffff | (iVar1 - piVar19[0x12]) * 0x10000;
        }
        *(uint *)(lVar8 + DAT_000d7c48 + -0xa48) = uVar20;
        *(int *)(lVar8 + DAT_000d7c48 + -0xa44) = piVar19[0x15];
        *(int *)(lVar8 + DAT_000d7c48 + -0xa40) = piVar19[0x16];
        *(int *)(lVar8 + DAT_000d7c48 + -0xa3c) = piVar19[0xd];
        *(uint *)(lVar8 + DAT_000d7c48 + -0xa38) =
             (piVar19[0x17] & 1U) << 2 | (piVar19[0x18] & 1U) << 1 | piVar19[0x19] & 1U;
        puVar10 = (uint *)(lVar8 + DAT_000d7c48 + -0x9f8);
        puVar11 = &DAT_000ceb9c;
        if (0x16 < piVar19[2] - 0x18U) {
          puVar11 = (uint *)(&DAT_000ceb90 + (ulong)(uint)piVar19[2] * 4);
        }
        *puVar10 = *puVar11 | *puVar10;
        *(undefined4 *)(lVar8 + DAT_000d7c48 + -0xa84) = 0x800000;
        if (iVar9 == 9) {
          *(uint *)(&DAT_0006b060 + DAT_000d7c48 + lVar7) =
               *(uint *)(&DAT_0006b060 + DAT_000d7c48) | 1;
        }
      }
      if ((uVar12 != 0) &&
         (FUN_000261d0((ulong)uVar12,param_1,piVar17[2]), piVar17[2] - 0x18U < 0x17)) {
        local_e0 = piVar17[8];
        iStack_dc = piVar17[9];
        FUN_000261ac((ulong)uVar12,(long)auStack_e8);
      }
    }
    else {
      *(int *)(&DAT_00066150 + DAT_000d7c48) = (int)param_2[8] + -1;
    }
  }
  plVar18 = (long *)param_2[1];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_000247a8(param_1);
    uVar20 = *(uint *)((long)plVar18 + 0xc);
    lVar8 = FUN_0002480c(uVar20);
    uVar12 = *(byte *)(plVar18 + 2) | 0x1000000;
    if (uVar20 != 0) {
      uVar12 = (uint)*(byte *)(plVar18 + 2);
    }
    uVar20 = uVar12 | 0x100;
    if (*plVar18 != 1) {
      uVar20 = uVar12;
    }
    *(uint *)(lVar7 + lVar8 + DAT_000d7c48 + 0x6b180) = uVar20;
  }
  if ((long *)param_2[4] != (long *)0x0) {
    FUN_000240d0((long *)param_2[4]);
  }
  plVar18 = (long *)param_2[7];
  if (((plVar18 != (long *)0x0) && (param_1 < 7)) && ((*(uint *)(DAT_000d7450 + 100) >> 6 & 1) != 0)
     ) {
    lVar7 = FUN_000247a8(param_1);
    if (*plVar18 == 0) {
      iVar9 = 0;
    }
    else {
      iVar9 = (int)plVar18[1];
    }
    *(int *)(lVar7 + 0x6ba88 + DAT_000d7c48 + -0x918) = iVar9;
    puVar11 = (uint *)(lVar7 + 0x6ba88 + DAT_000d7c48 + -0xa84);
    *puVar11 = *puVar11 & 0x7fffffff | (int)*plVar18 << 0x1f;
  }
  if ((undefined8 *)param_2[6] == (undefined8 *)0x0) {
    uVar6 = 0;
  }
  else {
    uVar6 = FUN_000262e4(*(uint *)(param_2 + 5),(undefined8 *)param_2[6]);
    uVar6 = uVar6 & 0xffffffff;
  }
  plVar18 = (long *)param_2[9];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_0002482c(param_1);
    lVar7 = lVar7 + 0x6ba88 + DAT_000d7c48;
    *(uint *)(lVar7 + 0x2c) = *(uint *)(lVar7 + 0x2c) & 0x7fffffff | (uint)(*plVar18 == 1) << 0x1f;
  }
  plVar18 = (long *)param_2[0xb];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_0002482c(param_1);
    *(uint *)(lVar7 + DAT_000d7c48 + 0x6ba84) = (uint)(*plVar18 == 1);
  }
  plVar18 = (long *)param_2[10];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_0002482c(param_1);
    uVar12 = *(uint *)(lVar7 + 0x6ba88 + DAT_000d7c48);
    *(uint *)(lVar7 + 0x6ba88 + DAT_000d7c48) =
         uVar12 & 0xfff00000 | uVar12 & 0x7ffff | (uint)(*plVar18 == 1) << 0x13;
  }
  plVar18 = (long *)param_2[0xc];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_0002482c(param_1);
    if (*plVar18 == 1) {
      uVar12 = *(ushort *)(plVar18 + 1) | 0x80000000;
    }
    else {
      uVar12 = 0;
    }
    lVar7 = lVar7 + 0x6ba88;
    *(uint *)(lVar7 + DAT_000d7c48 + 0x2c) = uVar12;
    *(uint *)(lVar7 + DAT_000d7c48) =
         *(uint *)(lVar7 + DAT_000d7c48) & 0xfff80000 | *(uint *)((long)plVar18 + 0xc) & 0x7ffff;
    *(uint *)(lVar7 + DAT_000d7c48 + 4) = (uint)*(ushort *)(plVar18 + 2);
    *(uint *)(lVar7 + DAT_000d7c48 + 0x1c) = (uint)*(ushort *)((long)plVar18 + 0x14);
    *(uint *)(lVar7 + DAT_000d7c48 + 0x20) = (uint)*(ushort *)(plVar18 + 3);
    *(undefined4 *)(lVar7 + DAT_000d7c48 + 0xc) = *(undefined4 *)((long)plVar18 + 0x1c);
  }
  plVar18 = (long *)param_2[0xd];
  if (plVar18 != (long *)0x0) {
    lVar7 = FUN_0002482c(param_1);
    lVar7 = lVar7 + 0x6ba88;
    uVar12 = *(uint *)(lVar7 + DAT_000d7c48) | 0x100000;
    if (*plVar18 != 1) {
      uVar12 = *(uint *)(lVar7 + DAT_000d7c48) & 0xffefffff;
    }
    *(uint *)(lVar7 + DAT_000d7c48) = uVar12;
    *(uint *)(lVar7 + DAT_000d7c48 + 0x14) =
         (uint)*(ushort *)(plVar18 + 2) | *(int *)((long)plVar18 + 0xc) << 0x10;
    *(uint *)(lVar7 + DAT_000d7c48 + 0x18) = (uint)*(ushort *)((long)plVar18 + 0x14);
    *(uint *)(&DAT_0006ba80 + DAT_000d7c48) = *(uint *)(plVar18 + 1) & 0xf;
  }
  return uVar6;
}


//==== FUNC FUN_000247a8 @ 000247a8

undefined8 FUN_000247a8(uint param_1)

{
  if (param_1 - 1 < 6) {
    return (&DAT_000d7858)[param_1];
  }
  return 0;
}


//==== FUNC FUN_000247cc @ 000247cc

undefined8 FUN_000247cc(uint param_1,undefined4 param_2)

{
  long lVar1;
  
  if (param_1 < 7) {
    lVar1 = FUN_000247a8(param_1);
    *(undefined4 *)(&DAT_0006b000 + lVar1 + DAT_000d7c48) = param_2;
  }
  return 0;
}


//==== FUNC FUN_0002480c @ 0002480c

undefined8 FUN_0002480c(uint param_1)

{
  if (param_1 < 4) {
    return *(undefined8 *)(&DAT_000d7af0 + (ulong)param_1 * 8);
  }
  return 0;
}


//==== FUNC FUN_0002482c @ 0002482c

long FUN_0002482c(uint param_1)

{
  if (param_1 - 2 < 5) {
    return (&DAT_000d7858)[param_1] - DAT_000d7868;
  }
  return 0;
}


//==== FUNC FUN_00024858 @ 00024858

undefined8 FUN_00024858(uint param_1,long param_2,int param_3)

{
  char *pcVar1;
  long lVar2;
  long lVar3;
  uint uVar4;
  uint uVar5;
  uint *puVar6;
  ulong uVar7;
  ulong uVar8;
  ushort *puVar9;
  long *plVar10;
  
  puVar9 = *(ushort **)(param_2 + 0x58);
  if (puVar9 != (ushort *)0x0) {
    lVar3 = FUN_00024a8c(param_1);
    pcVar1 = "vact = %d\n";
    lVar3 = lVar3 + 4;
    *(uint *)(pcVar1 + DAT_000d7c48 + lVar3 + 4) = (uint)*puVar9 | *(int *)(puVar9 + 2) << 0x10;
    *(uint *)(pcVar1 + DAT_000d7c48 + lVar3) =
         *(uint *)(pcVar1 + DAT_000d7c48 + lVar3) & 0x7fffffff | param_3 << 0x1f;
  }
  uVar7 = 0;
  for (uVar8 = 0; (uint)uVar8 < *(uint *)(DAT_000d7450 + 0x20); uVar8 = (ulong)((uint)uVar8 + 1)) {
    plVar10 = *(long **)(param_2 + uVar8 * 8 + 8);
    if (plVar10 != (long *)0x0) {
      lVar3 = FUN_00024a8c(param_1);
      uVar4 = *(uint *)("vact = %d\n" + DAT_000d7c48 + lVar3 + 4);
      uVar5 = (uint)plVar10[0x14];
      switch(uVar8) {
      case 0:
        uVar4 = uVar4 & 0xfffffffc | uVar4 & 1 | (uVar5 & 1) << 1;
        break;
      case 1:
        uVar4 = uVar4 & 0xfffffff8 | uVar4 & 3 | (uVar5 & 1) << 2;
        break;
      case 2:
        uVar4 = uVar4 & 0xfffffff0 | uVar4 & 7 | (uVar5 & 1) << 3;
        break;
      case 3:
        uVar4 = uVar4 & 0xffffffe0 | uVar4 & 0xf | (uVar5 & 1) << 4;
        break;
      case 4:
        uVar4 = uVar4 & 0xffffffc0 | uVar4 & 0x1f | (uVar5 & 1) << 5;
        break;
      case 5:
        uVar4 = uVar4 & 0xffffff80 | uVar4 & 0x3f | (uVar5 & 1) << 6;
        break;
      case 6:
        uVar4 = uVar4 & 0xffffff00 | uVar4 & 0x7f | (uVar5 & 1) << 7;
      }
      *(uint *)("vact = %d\n" + DAT_000d7c48 + lVar3 + 4) = uVar4;
      pcVar1 = "vact = %d\n";
      lVar3 = lVar3 + uVar7 + 4;
      lVar2 = lVar3 + 0x20;
      lVar3 = lVar3 + 0x24;
      uVar4 = *(uint *)(pcVar1 + DAT_000d7c48 + lVar2);
      uVar5 = *(uint *)(pcVar1 + DAT_000d7c48 + lVar3);
      if (*plVar10 == 1) {
        uVar5 = (uint)*(byte *)(plVar10 + 3) | uVar5 & 0xffffff00;
        uVar4 = uVar4 & 0xffffe000 |
                (*(uint *)(plVar10 + 4) & 1) << 0xb |
                uVar4 & 0xff | (*(uint *)(plVar10 + 1) & 3) << 8 |
                (*(uint *)(plVar10 + 5) & 1) << 10 | (*(uint *)(plVar10 + 6) & 1) << 0xc;
      }
      if (plVar10[7] == 1) {
        uVar4 = uVar4 & 0xffffffe0 |
                (*(uint *)(plVar10 + 0xb) & 1) << 3 |
                *(uint *)(plVar10 + 8) & 3 | (*(uint *)(plVar10 + 0xc) & 1) << 2 |
                (*(uint *)(plVar10 + 0xd) & 1) << 4;
        uVar5 = uVar5 & 0xff000000 | uVar5 & 0xffff | (*(uint *)(plVar10 + 10) & 0xff) << 0x10;
      }
      *(uint *)(pcVar1 + DAT_000d7c48 + lVar2) = uVar4;
      *(uint *)(pcVar1 + DAT_000d7c48 + lVar3) = uVar5;
    }
    uVar7 = (ulong)((int)uVar7 + 0x18);
  }
  puVar6 = *(uint **)(param_2 + 0x60);
  if (puVar6 != (uint *)0x0) {
    lVar3 = FUN_00024a8c(param_1);
    uVar4 = *puVar6;
    *(uint *)("vact = %d\n" + DAT_000d7c48 + lVar3 + 4 + 8) =
         uVar4 >> 4 & 0xff0 | uVar4 >> 0xc & 0xf | (uVar4 >> 4 & 0xf | (uVar4 & 0xff) << 4) << 0x10;
    *(uint *)("vact = %d\n" + DAT_000d7c48 + lVar3 + 4 + 0x10) =
         uVar4 >> 0xc & 0xff0 | uVar4 >> 0x14 & 0xf | uVar4 >> 7 & 0xff0000;
  }
  return 0;
}


//==== FUNC FUN_00024a8c @ 00024a8c

undefined8 FUN_00024a8c(uint param_1)

{
  if (param_1 - 1 < 7) {
    return (&DAT_000d7890)[param_1];
  }
  return 0;
}


//==== FUNC FUN_00024ab0 @ 00024ab0

undefined8 FUN_00024ab0(uint param_1,long *param_2)

{
  uint uVar1;
  uint uVar2;
  undefined8 uVar3;
  long lVar4;
  long lVar5;
  uint uVar6;
  undefined8 *puVar7;
  long *plVar8;
  uint local_c4;
  undefined8 local_c0;
  undefined4 local_b8;
  undefined4 local_b4;
  undefined4 local_b0;
  undefined4 local_ac;
  undefined4 uStack_a8;
  undefined4 local_a4;
  long alStack_a0 [9];
  undefined8 *local_58;
  undefined8 *local_50;
  undefined8 *local_48;
  undefined8 *local_40;
  undefined8 *local_38;
  
  if ((param_1 == 0) || (*(uint *)(DAT_000d7450 + 0x38) < param_1)) {
    uVar3 = 7;
  }
  else {
    if (param_2[3] != 0) {
      local_c4 = 0;
      FUN_00010d04(alStack_a0,0x70);
      FUN_00010d04(&local_c0,0x20);
      puVar7 = (undefined8 *)param_2[3];
      local_c0 = *puVar7;
      local_b8 = *(undefined4 *)(puVar7 + 1);
      local_a4 = *(undefined4 *)((long)puVar7 + 0x1c);
      local_b4 = *(undefined4 *)((long)puVar7 + 0xc);
      local_b0 = *(undefined4 *)(puVar7 + 2);
      local_ac = *(undefined4 *)((long)puVar7 + 0x14);
      uStack_a8 = *(undefined4 *)(puVar7 + 3);
      local_40 = &local_c0;
      uVar3 = FUN_00024e1c(param_1,&local_c4);
      if ((int)uVar3 == 0) {
        FUN_00024110(local_c4,alStack_a0);
      }
    }
    if (param_2[4] != 0) {
      local_c4 = 0;
      FUN_00010d04(alStack_a0,0x70);
      FUN_00010d04(&local_c0,0x18);
      puVar7 = (undefined8 *)param_2[4];
      local_ac = *(undefined4 *)((long)puVar7 + 0x14);
      local_b8 = *(undefined4 *)(puVar7 + 1);
      local_b4 = *(undefined4 *)((long)puVar7 + 0xc);
      local_c0 = *puVar7;
      local_b0 = *(undefined4 *)(puVar7 + 2);
      local_38 = &local_c0;
      uVar3 = FUN_00024e1c(param_1,&local_c4);
      if ((int)uVar3 == 0) {
        FUN_00024110(local_c4,alStack_a0);
      }
    }
    if (param_2[1] != 0) {
      local_c4 = 0;
      FUN_00010d04(alStack_a0,0x70);
      FUN_00010d04(&local_c0,8);
      local_c0 = *(undefined8 *)param_2[1];
      local_48 = &local_c0;
      uVar3 = FUN_00024e1c(param_1,&local_c4);
      if ((int)uVar3 == 0) {
        FUN_00024110(local_c4,alStack_a0);
      }
    }
    if (*param_2 != 0) {
      local_c4 = 0;
      FUN_00010d04(alStack_a0,0x70);
      FUN_00010d04(&local_c0,8);
      local_c0 = *(undefined8 *)*param_2;
      local_50 = &local_c0;
      uVar3 = FUN_00024e1c(param_1,&local_c4);
      if ((int)uVar3 == 0) {
        FUN_00024110(local_c4,alStack_a0);
      }
    }
    if (param_2[2] != 0) {
      local_c4 = 0;
      FUN_00010d04(alStack_a0,0x70);
      FUN_00010d04(&local_c0,8);
      local_c0 = *(undefined8 *)param_2[2];
      local_58 = &local_c0;
      uVar3 = FUN_00024e1c(param_1,&local_c4);
      if ((int)uVar3 == 0) {
        FUN_00024110(local_c4,alStack_a0);
      }
    }
    puVar7 = (undefined8 *)param_2[6];
    if (puVar7 != (undefined8 *)0x0) {
      lVar5 = puVar7[1];
      lVar4 = FUN_00024e88(param_1);
      *(uint *)(&DAT_000710c8 + lVar4 + DAT_000d7c48) = (uint)(lVar5 != 0) << 0x12 | 0x2c688;
      *(int *)(&DAT_000710a0 + lVar4 + DAT_000d7c48) = (int)*puVar7;
    }
    plVar8 = (long *)param_2[7];
    if (plVar8 == (long *)0x0) {
      uVar3 = 0;
    }
    else {
      lVar4 = FUN_00024e88(param_1);
      lVar4 = lVar4 + 0x740e0;
      uVar6 = *(uint *)(lVar4 + DAT_000d7c48);
      if (*plVar8 == 1) {
        uVar1 = *(uint *)((long)plVar8 + 0x14) & 3 | (*(uint *)(plVar8 + 3) & 3) << 2 |
                (*(uint *)((long)plVar8 + 0x1c) & 3) << 4;
        uVar2 = uVar1 | 0x100;
        if ((int)plVar8[4] != 1) {
          uVar2 = uVar1;
        }
        *(uint *)(lVar4 + DAT_000d7c48 + 4) = uVar2;
        if ((undefined4 *)plVar8[1] != (undefined4 *)0x0) {
          *(undefined4 *)(lVar4 + DAT_000d7c48 + 8) = *(undefined4 *)plVar8[1];
          *(undefined4 *)(lVar4 + DAT_000d7c48 + 0xc) = *(undefined4 *)(plVar8[1] + 4);
          *(undefined4 *)(lVar4 + DAT_000d7c48 + 0x10) = *(undefined4 *)(plVar8[1] + 8);
          *(undefined4 *)(lVar4 + DAT_000d7c48 + 0x14) = *(undefined4 *)(plVar8[1] + 0xc);
        }
        uVar6 = uVar6 | 1;
      }
      else {
        uVar6 = uVar6 & 0xfffffffe;
      }
      uVar3 = 0;
      *(uint *)(DAT_000d7c48 + lVar4) = uVar6;
    }
  }
  return uVar3;
}


//==== FUNC FUN_00024e1c @ 00024e1c

undefined8 FUN_00024e1c(int param_1,uint *param_2)

{
  int iVar1;
  uint uVar2;
  ulong uVar3;
  
  uVar3 = 1;
  while( true ) {
    uVar2 = (uint)uVar3;
    if (*(uint *)(DAT_000d7450 + 0x34) < uVar2) {
      return 0x1000;
    }
    iVar1 = 0;
    if ((*(uint *)(&DAT_0006b25c + (&DAT_000d7858)[uVar3] + DAT_000d7c48) & 0xf) < 6) {
      iVar1 = (*(uint *)(&DAT_0006b25c + (&DAT_000d7858)[uVar3] + DAT_000d7c48) & 0xf) + 1;
    }
    if (iVar1 == param_1) break;
    uVar3 = (ulong)(uVar2 + 1);
  }
  *param_2 = uVar2;
  return 0;
}


//==== FUNC FUN_00024e88 @ 00024e88

undefined8 FUN_00024e88(uint param_1)

{
  if (param_1 - 1 < 7) {
    return (&DAT_000d7910)[param_1];
  }
  return 0;
}


//==== FUNC FUN_00024eac @ 00024eac

undefined8 FUN_00024eac(ulong param_1)

{
  return (&DAT_000d7a20)[param_1 & 0xffffffff];
}


//==== FUNC FUN_00024ebc @ 00024ebc

void FUN_00024ebc(uint param_1,uint param_2,uint param_3)

{
  undefined8 uVar1;
  long lVar2;
  undefined1 auStack_148 [168];
  undefined8 local_a0;
  undefined4 local_78;
  
  uVar1 = FUN_00024f9c(param_1,param_2);
  if ((int)uVar1 == 0) {
    if ((param_3 >> 1 & 1) != 0) {
      FUN_00025058((ulong)param_1,param_2,1);
    }
    if ((param_2 == 2) && ((param_3 & 1) != 0)) {
      FUN_00010d04(auStack_148,0x118);
      local_a0 = 1;
      local_78 = 2;
      FUN_000272bc((ulong)param_1,(long)auStack_148);
    }
    if ((*(long *)(DAT_000d7450 + 0x2b8) == 1) &&
       (*(undefined4 **)(DAT_000d7450 + 0x2c0) != (undefined4 *)0x0)) {
      lVar2 = (&DAT_000d7950)[param_1];
      *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x5060) = **(undefined4 **)(DAT_000d7450 + 0x2c0);
      *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x5064) =
           *(undefined4 *)(*(long *)(DAT_000d7450 + 0x2c0) + 4);
    }
  }
  return;
}


//==== FUNC FUN_00024f9c @ 00024f9c

undefined8 FUN_00024f9c(uint param_1,uint param_2)

{
  int iVar1;
  int iVar2;
  
  if (param_1 - 1 < 0x19 && param_2 - 1 < 5) {
    if (param_2 == 3) {
      iVar2 = 0x15;
      if (4 < param_1 - 0x15) {
        iVar2 = 0xb;
      }
      iVar1 = *(int *)(DAT_000d7450 + 0x14);
    }
    else if (param_2 == 2) {
      iVar2 = 1;
      iVar1 = *(int *)(DAT_000d7450 + 0x10);
    }
    else if (param_2 == 1) {
      iVar1 = *(int *)(DAT_000d7450 + 0xc);
      iVar2 = 6;
    }
    else if ((param_2 | 1) == 5) {
      iVar2 = 0x10;
      iVar1 = *(int *)(DAT_000d7450 + 0x18);
    }
    else {
      iVar1 = 0;
      iVar2 = 0;
    }
    if (param_1 < (uint)(iVar2 + iVar1)) {
      return 0;
    }
  }
  return 7;
}


//==== FUNC FUN_00025058 @ 00025058

void FUN_00025058(ulong param_1,int param_2,uint param_3)

{
  ushort *puVar1;
  undefined8 *puVar2;
  long lVar3;
  ushort *puVar4;
  undefined4 *puVar5;
  undefined4 *puVar6;
  undefined4 *puVar7;
  
  if (((param_2 == 2) && (param_3 < 6)) && ((0x37U >> (ulong)(param_3 & 0x1f) & 1) != 0)) {
    puVar2 = *(undefined8 **)
              (DAT_000d7450 + *(long *)(&DAT_00053de0 + (long)(int)param_3 * 8) * 8 + 0xd0);
    puVar7 = (undefined4 *)*puVar2;
    if (((puVar7 != (undefined4 *)0x0) &&
        (puVar6 = (undefined4 *)puVar2[5], puVar6 != (undefined4 *)0x0)) &&
       ((puVar5 = (undefined4 *)puVar2[6], puVar5 != (undefined4 *)0x0 &&
        ((puVar4 = (ushort *)puVar2[7], puVar4 != (ushort *)0x0 &&
         (puVar1 = (ushort *)puVar2[8], puVar1 != (ushort *)0x0)))))) {
      lVar3 = (&DAT_000d7a20)[param_1 & 0xffffffff];
      *(undefined4 *)(&LAB_00006a04 + lVar3 + DAT_000d7c48) = *puVar7;
      *(undefined4 *)(&LAB_00006a08 + lVar3 + DAT_000d7c48) = puVar7[1];
      *(undefined4 *)(&DAT_00006a0c + lVar3 + DAT_000d7c48) = puVar7[2];
      *(undefined4 *)((long)&DAT_00006a10 + lVar3 + DAT_000d7c48) = puVar7[3];
      *(undefined4 *)((long)&DAT_00006a10 + lVar3 + DAT_000d7c48 + 4) = puVar7[4];
      *(undefined4 *)((long)&DAT_00006a18 + lVar3 + DAT_000d7c48) = *puVar6;
      *(undefined4 *)((long)&DAT_00006a18 + lVar3 + DAT_000d7c48 + 4) = puVar6[1];
      *(undefined4 *)((long)&DAT_00006a20 + lVar3 + DAT_000d7c48) = puVar6[2];
      *(undefined4 *)((long)&DAT_00006a20 + lVar3 + DAT_000d7c48 + 4) = *puVar5;
      *(undefined4 *)((long)&DAT_00006a28 + lVar3 + DAT_000d7c48) = puVar5[1];
      *(undefined4 *)((long)&DAT_00006a28 + lVar3 + DAT_000d7c48 + 4) = puVar5[2];
      *(uint *)((long)&DAT_00006a30 + lVar3 + DAT_000d7c48) = (uint)*puVar4;
      *(uint *)((long)&DAT_00006a30 + lVar3 + DAT_000d7c48 + 4) = (uint)puVar4[1];
      *(uint *)((long)&DAT_00006a38 + lVar3 + DAT_000d7c48) = (uint)puVar4[2];
      *(uint *)((long)&DAT_00006a38 + lVar3 + DAT_000d7c48 + 4) = (uint)*puVar1;
      *(uint *)((long)&DAT_00006a40 + lVar3 + DAT_000d7c48) = (uint)puVar1[1];
      *(uint *)((long)&DAT_00006a40 + lVar3 + DAT_000d7c48 + 4) = (uint)puVar1[2];
    }
  }
  return;
}


//==== FUNC FUN_00025224 @ 00025224

ulong FUN_00025224(uint param_1,uint param_2,long *param_3)

{
  ulong uVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  ushort uVar7;
  ushort uVar8;
  ushort uVar9;
  uint uVar10;
  bool bVar11;
  uint uVar12;
  undefined4 uVar13;
  ulong uVar14;
  ulong uVar15;
  long lVar16;
  ushort *puVar17;
  int *piVar18;
  uint uVar19;
  uint *puVar20;
  uint uVar21;
  uint *puVar22;
  long *plVar23;
  long lVar24;
  uint uVar25;
  long lVar26;
  long lVar27;
  long lVar28;
  uint *puVar29;
  long lVar30;
  uint uVar31;
  uint uVar32;
  uint local_128;
  uint local_124;
  uint local_11c;
  uint local_118;
  uint local_114;
  undefined1 auStack_110 [96];
  uint auStack_b0 [8];
  undefined4 local_90;
  undefined4 uStack_8c;
  undefined8 local_88;
  uint local_80 [8];
  
  uVar14 = FUN_00024f9c(param_1,param_2);
  if ((int)uVar14 != 0) goto LAB_00025c94;
  FUN_00010d04(auStack_b0,0x20);
  FUN_00010d04(auStack_110,0x60);
  if (param_2 == 4) {
    param_2 = *(uint *)(DAT_000d7450 + 0x288);
  }
  if ((long *)param_3[10] != (long *)0x0) {
    FUN_00025cb8(param_1,param_2,(long *)param_3[10],2);
  }
  puVar29 = (uint *)*param_3;
  if (puVar29 != (uint *)0x0) {
    lVar30 = (&DAT_000d7950)[param_1];
    uVar12 = *(uint *)(lVar30 + DAT_000d7c48 + 0x5024);
    uVar21 = param_1 - 0x15;
    local_11c = *(uint *)(lVar30 + DAT_000d7c48 + 0x5028);
    if (((byte)puVar29[0x16] >> 2 & 1) == 0) {
      uVar32 = *puVar29;
      if (uVar32 - 1 < 0x1e) {
        local_124 = 0;
        local_118 = 0;
        local_128 = 0;
        local_114 = puVar29[4];
        uVar32 = uVar12 & 0xffff | (uint)(ushort)puVar29[6] << 0x10;
        if (4 < uVar21) {
          uVar32 = (uint)(ushort)puVar29[6] | uVar12 & 0xffff0000;
        }
      }
      else if (uVar32 - 0x1f < 0xc) {
        local_118 = 0;
        local_114 = puVar29[4];
        local_124 = puVar29[8];
        uVar32 = (uint)(ushort)puVar29[6] | puVar29[10] << 0x10;
        local_128 = 0;
      }
      else {
        if (3 < uVar32 - 0x2b) goto LAB_000256e4;
        local_128 = 0;
        local_114 = puVar29[4];
        local_124 = puVar29[8];
        local_118 = puVar29[0xc];
        local_11c = (uint)(ushort)puVar29[0xe] | local_11c & 0xffff0000;
        uVar32 = (uint)(ushort)puVar29[6] | puVar29[10] << 0x10;
      }
    }
    else {
      local_114 = puVar29[4];
      if (*(int *)(DAT_000d7450 + 0x2a0) == 2) {
        local_124 = puVar29[0xc];
        local_118 = puVar29[8];
        local_128 = puVar29[0x10];
        if (uVar21 < 5) {
          uVar32 = uVar12 & 0xffff | (uint)(ushort)puVar29[6] << 0x10;
          local_11c = local_11c & 0xffff | puVar29[10] << 0x10;
        }
        else {
          local_11c = (uint)(ushort)puVar29[10] | puVar29[0x12] << 0x10;
          uVar32 = (uint)(ushort)puVar29[6] | puVar29[0xe] << 0x10;
        }
      }
      else {
        local_118 = 0;
        local_124 = puVar29[8];
        uVar32 = (uint)(ushort)puVar29[6] | puVar29[10] << 0x10;
        local_128 = 0;
      }
    }
    if (param_2 == 2) {
      uVar12 = *(uint *)(&LAB_00006a00 + (&DAT_000d7a20)[param_1] + DAT_000d7c48) | 3;
      if (0x16 < *puVar29 - 0x18) {
        uVar12 = *(uint *)(&LAB_00006a00 + (&DAT_000d7a20)[param_1] + DAT_000d7c48) & 0xfffffffe;
      }
      *(uint *)(&LAB_00006a00 + (&DAT_000d7a20)[param_1] + DAT_000d7c48) = uVar12;
      lVar30 = (&DAT_000d7950)[param_1];
    }
    uVar12 = FUN_00023fe8(puVar29);
    if (uVar21 < 5) {
      uVar19 = *(uint *)(lVar30 + DAT_000d7c48 + 0x5174);
    }
    else {
      uVar19 = *(uint *)(lVar30 + DAT_000d7c48 + 0x5030);
    }
    uVar2 = puVar29[0x16];
    uVar3 = *puVar29;
    uVar15 = (ulong)uVar3;
    uVar10 = (uVar2 & 1) << 0xb;
    if (param_2 != 3) {
      uVar10 = 0;
    }
    uVar31 = (uint)(uVar15 < 0x2f) << 0xf;
    uVar25 = *(uint *)(DAT_000d7c48 + lVar30 + 0x5038);
    if (uVar3 < 0x18) {
      uVar31 = 0;
    }
    if ((uVar2 >> 2 & 1) == 0) {
      uVar1 = uVar15;
      if (0x2e < uVar3) {
        uVar1 = 0;
      }
      uVar25 = uVar25 & 0xfffffffe;
      uVar13 = (&DAT_000cea18)[uVar1];
      if (((uVar2 >> 4 & 1) != 0) && (*(code **)(DAT_000d7450 + 0x1e0) != (code *)0x0)) {
        uVar13 = (**(code **)(DAT_000d7450 + 0x1e0))(uVar15,uVar13);
      }
    }
    else {
      uVar25 = uVar25 | 1;
      if (*(int *)(DAT_000d7450 + 0x2a0) == 2) {
        uVar1 = uVar15;
        if (0x2e < uVar3) {
          uVar1 = 0;
        }
        uVar13 = (&DAT_000cea18)[uVar1];
        if (*(code **)(DAT_000d7450 + 0x1e0) != (code *)0x0) {
          uVar13 = (**(code **)(DAT_000d7450 + 0x1e0))(uVar15,uVar13);
        }
      }
      else {
        uVar13 = *(undefined4 *)(&DAT_000cead4 + uVar15 * 4);
      }
    }
    uVar31 = uVar19 & 0x3c610000 | uVar12 & 0xffff7fff | uVar10 | uVar31;
    if (param_2 == 3) {
      if (uVar21 < 5) {
        lVar24 = 0x517c;
        lVar26 = 0x5178;
        lVar27 = 0x5174;
        lVar28 = 0x5020;
        lVar16 = 0x5018;
      }
      else {
        lVar24 = 0x5038;
        lVar26 = 0x5034;
        lVar27 = 0x5030;
        lVar28 = 0x501c;
        lVar16 = 0x5014;
      }
      *(uint *)(DAT_000d7c48 + lVar30 + lVar16) = local_114;
      *(uint *)(lVar28 + lVar30 + DAT_000d7c48) = local_118;
      *(uint *)(lVar27 + lVar30 + DAT_000d7c48) = uVar31;
      *(undefined4 *)(lVar26 + lVar30 + DAT_000d7c48) = uVar13;
      *(uint *)(lVar24 + lVar30 + DAT_000d7c48) = uVar25;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5024) = uVar32;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5028) = local_11c;
    }
    else if (param_2 != 4) {
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5014) = local_114;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5018) = local_124;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x501c) = local_118;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5020) = local_128;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5024) = uVar32;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5028) = local_11c;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x5030) = uVar31;
      *(undefined4 *)(lVar30 + DAT_000d7c48 + 0x5034) = uVar13;
      *(uint *)(DAT_000d7c48 + lVar30 + 0x5038) = uVar25;
    }
  }
LAB_000256e4:
  puVar17 = (ushort *)param_3[1];
  if (puVar17 != (ushort *)0x0) {
    uVar7 = puVar17[4];
    iVar4 = *(int *)(puVar17 + 6);
    uVar8 = puVar17[8];
    lVar30 = (&DAT_000d7950)[param_1];
    iVar5 = *(int *)(puVar17 + 10);
    uVar9 = puVar17[0xc];
    iVar6 = *(int *)(puVar17 + 0xe);
    if (param_1 - 0x15 < 5) {
      lVar16 = 0x5160;
      lVar24 = 0x5164;
      lVar26 = 0x516c;
      lVar27 = 0x5168;
    }
    else {
      if (param_2 == 4) goto LAB_00025794;
      lVar16 = 0x500c;
      lVar24 = 0x5010;
      lVar26 = 0x5000;
      lVar27 = 0x5008;
    }
    *(uint *)(lVar27 + lVar30 + DAT_000d7c48) = (uint)*puVar17 | *(int *)(puVar17 + 2) << 0x10;
    *(uint *)(lVar26 + lVar30 + DAT_000d7c48) = (uint)uVar7 | iVar4 << 0x10;
    *(uint *)(lVar24 + lVar30 + DAT_000d7c48) = (uint)uVar8 | iVar5 << 0x10;
    *(uint *)(lVar16 + lVar30 + DAT_000d7c48) = (uint)uVar9 | iVar6 << 0x10;
  }
LAB_00025794:
  if ((*param_3 != 0) || (param_3[1] != 0)) {
    FUN_00025d0c(param_1,param_2,(long)auStack_110,auStack_b0,1);
    lVar30 = param_3[0xd];
    local_80[4] = 0;
    local_80[5] = 0;
    local_80[6] = 0;
    local_80[7] = 0;
    uVar12 = *(uint *)(lVar30 + 0x24);
    lVar16 = (&DAT_000d7950)[param_1];
    local_80[2] = 0;
    local_80[3] = 0;
    local_88 = 0;
    local_80[0] = 0;
    local_80[1] = 0;
    _local_90 = 0;
    if (param_2 - 1 < 2) {
      uVar21 = *(uint *)((&DAT_000d7a20)[param_1] + 0x50b4 + DAT_000d7c48);
      if (1 < uVar12) {
        uVar21 = uVar21 & 0xfffffff0 | uVar12 + 0xf & 0xf;
      }
      if (*(uint *)(lVar30 + 0x20) < 2) {
        if (1 < uVar12) goto LAB_0002584c;
      }
      else {
        uVar21 = uVar21 & 0xfffff000 |
                 uVar21 & 0xff | (*(uint *)(lVar30 + 0x20) * 0x100 + 0xf00 >> 8 & 0xf) << 8;
LAB_0002584c:
        *(uint *)(DAT_000d7c48 + (&DAT_000d7a20)[param_1] + 0x50b4) = uVar21;
      }
      FUN_000274b0((ulong)param_1,param_2,lVar30 + 0x28);
    }
    puVar29 = local_80 + 4;
    puVar20 = local_80;
    puVar22 = &local_90;
    puVar17 = (ushort *)(lVar30 + 0x17c);
    for (lVar24 = 0; lVar24 != 4; lVar24 = lVar24 + 1) {
      uVar2 = (*(uint *)(puVar17 + -0x12) & 0xff) << 8;
      uVar12 = *puVar29 & 0xffff0000;
      uVar32 = uVar12 | *puVar29 & 0xff | uVar2;
      uVar31 = (uint)(byte)puVar17[-0x10];
      uVar7 = puVar17[-8];
      uVar3 = (*(uint *)(puVar17 + -10) & 0xff) << 8;
      uVar21 = *puVar20 & 0xffff0000;
      uVar19 = uVar21 | *puVar20 & 0xff | uVar3;
      *puVar29 = uVar32;
      *puVar29 = uVar31 | uVar12 | uVar2;
      iVar4 = *(int *)(puVar17 + -0xe);
      uVar12 = *(uint *)(puVar17 + -0xc);
      *puVar20 = uVar19;
      iVar5 = *(int *)(puVar17 + -6);
      uVar10 = *(uint *)(puVar17 + -4);
      uVar25 = (uint)(byte)uVar7;
      iVar6 = *(int *)(puVar17 + -2);
      uVar7 = *puVar17;
      *puVar20 = uVar25 | uVar21 | uVar3;
      *puVar29 = uVar31 | uVar32 & 0xffff00 | iVar4 << 0x18;
      *puVar20 = uVar25 | uVar19 & 0xffff00 | iVar5 << 0x18;
      *(short *)((long)puVar22 + 2) = (short)iVar6;
      *puVar29 = iVar4 << 0x18 | uVar31 | uVar2 | (uVar12 & 0xff) << 0x10;
      *puVar22 = (uint)uVar7 | iVar6 << 0x10;
      *puVar20 = iVar5 << 0x18 | uVar25 | uVar3 | (uVar10 & 0xff) << 0x10;
      puVar29 = puVar29 + 1;
      puVar20 = puVar20 + 1;
      puVar22 = puVar22 + 1;
      puVar17 = puVar17 + 0x20;
    }
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5100) = local_80[4];
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5104) = local_80[0];
    *(uint *)(FUN_00005108 + lVar16 + DAT_000d7c48) = local_90;
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5110) = local_80[5];
    *(uint *)(FUN_00005114 + lVar16 + DAT_000d7c48) = local_80[1];
    *(undefined4 *)(FUN_00005114 + lVar16 + DAT_000d7c48 + 4) = uStack_8c;
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5120) = local_80[7];
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5124) = local_80[3];
    *(undefined4 *)(lVar16 + DAT_000d7c48 + 0x5128) = local_88._4_4_;
    *(uint *)(lVar16 + DAT_000d7c48 + 0x5038) =
         *(uint *)(lVar16 + DAT_000d7c48 + 0x5038) | 0x80000000;
  }
  puVar29 = (uint *)param_3[3];
  if (puVar29 != (uint *)0x0) {
    lVar16 = (&DAT_000d7950)[param_1];
    bVar11 = 4 < param_1 - 0x15;
    lVar30 = 0x5174;
    if (bVar11) {
      lVar30 = 0x5030;
    }
    lVar30 = lVar16 + lVar30;
    uVar12 = *(uint *)(lVar30 + DAT_000d7c48);
    *(uint *)(lVar30 + DAT_000d7c48) =
         uVar12 & 0xff800000 | uVar12 & 0x3fffff | (*puVar29 & 1) << 0x16;
    lVar30 = 0x5180;
    if (bVar11) {
      lVar30 = 0x503c;
    }
    *(uint *)(lVar16 + lVar30 + DAT_000d7c48) = puVar29[3];
  }
  if ((uint *)param_3[6] != (uint *)0x0) {
    FUN_00025058((ulong)param_1,param_2,*(uint *)param_3[6]);
  }
  if ((uint *)param_3[4] != (uint *)0x0) {
    lVar30 = 0x517c;
    if (4 < param_1 - 0x15) {
      lVar30 = 0x5038;
    }
    uVar12 = *(uint *)((&DAT_000d7950)[param_1] + lVar30 + DAT_000d7c48);
    *(uint *)((&DAT_000d7950)[param_1] + lVar30 + DAT_000d7c48) =
         uVar12 & 0xffff8000 | uVar12 & 0x1fff | (*(uint *)param_3[4] & 3) << 0xd;
  }
  if ((long *)param_3[10] != (long *)0x0) {
    FUN_00025cb8(param_1,param_2,(long *)param_3[10],0);
  }
  if ((param_2 == 2) && (piVar18 = (int *)param_3[0xb], piVar18 != (int *)0x0)) {
    lVar30 = (&DAT_000d7950)[param_1];
    if (piVar18[1] == 0 && *piVar18 == 0) {
      uVar12 = 0;
    }
    else {
      uVar12 = 0x200000;
      *(uint *)(lVar30 + DAT_000d7c48 + 0x504c) =
           piVar18[1] * 0x100 + 0x700U & 0x700 | *piVar18 + 7U & 7;
    }
    lVar30 = lVar30 + DAT_000d7c48;
    *(uint *)(lVar30 + 0x5030) = *(uint *)(lVar30 + 0x5030) & 0xffdfffff | uVar12;
  }
  lVar30 = DAT_000d7c48;
  plVar23 = (long *)param_3[0x10];
  if (plVar23 != (long *)0x0) {
    if (*plVar23 == 1) {
      uVar12 = 1;
      lVar16 = (&DAT_000d7950)[param_1] + DAT_000d7c48;
      uVar21 = *(uint *)(*(long *)(DAT_000d7450 + 0x2a8) + (ulong)param_1 * 4);
      uVar32 = uVar21 - 0x15;
      if ((*(uint *)(lVar16 + 0x5170) & 1 << (uVar32 < 5) & 3) != 0) {
        if (param_1 - 0x15 < 5) {
          uVar12 = *(uint *)(lVar16 + 0x5164) & 0xffff0000;
          uVar19 = *(uint *)(lVar16 + 0x5160) & 0xffff0000;
        }
        else {
          uVar12 = *(uint *)(lVar16 + 0x5010);
          uVar19 = *(uint *)(lVar16 + 0x500c);
        }
        uVar12 = uVar12 >> 0x10;
        if (uVar32 < 5) {
          lVar16 = DAT_000d7c48 + (&DAT_000d7950)[uVar21];
          uVar21 = *(uint *)(lVar16 + 0x5164) & 0xffff0000;
          uVar32 = *(uint *)(lVar16 + 0x5160) & 0xffff0000;
        }
        else {
          lVar16 = DAT_000d7c48 + (&DAT_000d7950)[uVar21];
          uVar21 = *(uint *)(lVar16 + 0x5010);
          uVar32 = *(uint *)(lVar16 + 0x500c);
        }
        uVar10 = uVar21 >> 0x10;
        iVar4 = (uVar19 >> 0x10) + uVar12;
        if (uVar21 >> 0x10 <= uVar12) {
          uVar10 = uVar12;
          iVar4 = (uVar32 >> 0x10) + (uVar21 >> 0x10);
        }
        uVar12 = (uint)((uint)(iVar4 + *(int *)(DAT_000d7450 + 0x2b4)) < uVar10);
      }
      *(uint *)(plVar23 + 1) = uVar12;
    }
    else {
      uVar12 = *(uint *)(plVar23 + 1);
    }
    uVar19 = 1 << (param_1 - 0x15 < 5);
    uVar32 = *(uint *)(lVar30 + (&DAT_000d7950)[param_1] + 0x5170);
    uVar21 = uVar32 | uVar19;
    if (*plVar23 == 0) {
      uVar21 = uVar32 & (uVar19 ^ 0xffffffff);
    }
    *(uint *)(lVar30 + (&DAT_000d7950)[param_1] + 0x5170) =
         uVar32 & 0xfffffff8 | (uVar12 & 1) << 2 | uVar21 & 3;
  }
LAB_00025c94:
  return uVar14 & 0xffffffff;
}


//==== FUNC FUN_00025cb8 @ 00025cb8

void FUN_00025cb8(uint param_1,int param_2,long *param_3,uint param_4)

{
  uint uVar1;
  long lVar2;
  
  if (param_2 == 4) {
    return;
  }
  if ((param_4 >> 1 & 1) == 0) {
    if (param_4 != 0) {
      return;
    }
    lVar2 = *param_3;
  }
  else {
    lVar2 = *param_3;
    if ((param_4 != 0) && (lVar2 != 0)) {
      return;
    }
  }
  uVar1 = *(uint *)((&DAT_000d7950)[param_1] + DAT_000d7c48 + 0x5048);
  *(uint *)((&DAT_000d7950)[param_1] + DAT_000d7c48 + 0x5048) =
       uVar1 & 0xffffe000 | uVar1 & 0xfff | ((uint)lVar2 & 1) << 0xc;
  return;
}


//==== FUNC FUN_00025d0c @ 00025d0c

void FUN_00025d0c(uint param_1,int param_2,long param_3,uint *param_4,ulong param_5)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  
  if ((param_2 != 4) && (param_3 != 0)) {
    lVar1 = (&DAT_000d7950)[param_1] + DAT_000d7c48;
    if ((param_5 & 1) == 0) {
      if (((*(uint *)(lVar1 + 0x5038) & 1) == 0) || (*(int *)(DAT_000d7450 + 0x2a0) != 2)) {
        uVar3 = *(uint *)(lVar1 + 0x5030) >> 0x13 & 3;
        if (uVar3 == 0) {
          *(undefined4 *)(param_3 + 0x10) = *(undefined4 *)(lVar1 + 0x50a4);
          *(undefined4 *)(param_3 + 0x14) = 0;
          *(uint *)(param_3 + 0x18) = *(uint *)(lVar1 + 0x5024) & 0xffff;
        }
        else {
          *(undefined4 *)(param_3 + 0x10) = *(undefined4 *)(lVar1 + 0x50a4);
          *(undefined4 *)(param_3 + 0x14) = 0;
          *(undefined4 *)(param_3 + 0x20) = *(undefined4 *)(lVar1 + 0x50a8);
          *(undefined4 *)(param_3 + 0x24) = 0;
          if (uVar3 == 2) {
            uVar3 = *(uint *)(lVar1 + 0x5024);
            *(uint *)(param_3 + 0x18) = uVar3 & 0xffff;
            *(uint *)(param_3 + 0x28) = uVar3 >> 0x10;
          }
          else {
            *(undefined4 *)(param_3 + 0x30) = *(undefined4 *)(lVar1 + 0x50ac);
            *(undefined4 *)(param_3 + 0x34) = 0;
            uVar3 = *(uint *)(lVar1 + 0x5024);
            *(uint *)(param_3 + 0x18) = uVar3 & 0xffff;
            *(uint *)(param_3 + 0x28) = uVar3 >> 0x10;
            *(uint *)(param_3 + 0x38) = *(uint *)(lVar1 + 0x5028) & 0xffff;
          }
        }
      }
      else {
        *(undefined4 *)(param_3 + 0x10) = *(undefined4 *)(lVar1 + 0x50ac);
        *(undefined4 *)(param_3 + 0x14) = 0;
        *(uint *)(param_3 + 0x18) = *(uint *)(lVar1 + 0x5024) & 0xffff;
      }
    }
  }
  if (param_4 != (uint *)0x0) {
    param_4[2] = 0;
    param_4[3] = 0;
    *param_4 = 0;
    param_4[1] = 0;
    param_4[4] = 0;
    param_4[6] = 0;
    param_4[7] = 0;
    param_4[5] = 0;
    if (param_2 != 4) {
      if (param_1 - 0x15 < 5) {
        lVar1 = (&DAT_000d7950)[param_1] + DAT_000d7c48;
        uVar5 = *(uint *)(lVar1 + 0x5168);
        uVar3 = *(uint *)(lVar1 + 0x516c);
        uVar2 = *(uint *)(lVar1 + 0x5164);
        uVar4 = *(uint *)(lVar1 + 0x5160);
        *param_4 = uVar5 & 0xffff;
        param_4[1] = uVar5 >> 0x10;
        uVar5 = uVar4 & 0xffff0000;
      }
      else {
        lVar1 = (&DAT_000d7950)[param_1] + DAT_000d7c48;
        uVar5 = *(uint *)(lVar1 + 0x5008);
        uVar3 = *(uint *)(lVar1 + 0x5000);
        uVar2 = *(uint *)(lVar1 + 0x5010);
        uVar4 = *(uint *)(lVar1 + 0x500c);
        *param_4 = uVar5 & 0xffff;
        param_4[1] = uVar5 >> 0x10;
        uVar5 = uVar4;
      }
      param_4[2] = uVar3 & 0xffff;
      param_4[3] = uVar3 >> 0x10;
      param_4[4] = uVar2 & 0xffff;
      param_4[5] = uVar2 >> 0x10;
      param_4[6] = uVar4 & 0xffff;
      param_4[7] = uVar5 >> 0x10;
      return;
    }
  }
  return;
}


//==== FUNC FUN_00025f34 @ 00025f34

undefined8 FUN_00025f34(uint param_1,undefined8 *param_2)

{
  uint *puVar1;
  long lVar2;
  undefined4 uVar3;
  
  puVar1 = (uint *)*param_2;
  if (puVar1 != (uint *)0x0) {
    if (param_1 - 1 < 2) {
      lVar2 = *(long *)(&DAT_000d7b10 + (ulong)param_1 * 8);
    }
    else {
      lVar2 = 0;
    }
    uVar3 = 0;
    if (*(long *)puVar1 != 0) {
      uVar3 = 0x20;
    }
    *(undefined4 *)(lVar2 + DAT_000d7c48 + 0x1330) = uVar3;
    *(uint *)(lVar2 + DAT_000d7c48 + 0x1334) =
         (*puVar1 & 1) << 0x10 | (puVar1[2] & 1) << 0x11 | (puVar1[5] & 0xf) << 0x14 |
         (puVar1[4] & 0x1f) << 0x18;
  }
  return 0;
}


//==== FUNC FUN_00025fac @ 00025fac

undefined8 FUN_00025fac(long param_1,uint param_2)

{
  undefined8 uVar1;
  ulong uVar2;
  long *plVar3;
  uint uVar4;
  undefined8 *puVar5;
  uint uVar6;
  uint *puVar7;
  
  puVar5 = (undefined8 *)(param_1 + 0x18);
  for (uVar4 = 0; uVar4 < param_2; uVar4 = uVar4 + 1) {
    uVar1 = 7;
    uVar2 = (ulong)(*(int *)((long)puVar5 + -0x14) - 1);
    switch(uVar2) {
    case 0:
    case 1:
    case 2:
    case 3:
      puVar7 = (uint *)(DAT_000d7c48 + uVar2 * 0x2000 + 0x5130);
      break;
    default:
      goto switchD_00025ffc_caseD_4;
    case 8:
    case 9:
    case 10:
    case 0xb:
      puVar7 = (uint *)(DAT_000d7c48 + (ulong)(*(int *)((long)puVar5 + -0x14) - 9) * 0x2000 +
                       0x25130);
      break;
    case 0x13:
      puVar7 = (uint *)(DAT_000d7c48 + 0x66040);
      break;
    case 0x14:
      puVar7 = (uint *)(DAT_000d7c48 + 0xa8a30);
      break;
    case 0x15:
      puVar7 = (uint *)(&DAT_000a8b40 + DAT_000d7c48);
    }
    plVar3 = (long *)*puVar5;
    if (plVar3 != (long *)0x0) {
      if (*plVar3 == 1) {
        uVar6 = *(uint *)(plVar3 + 1);
        if (0xfe < uVar6) {
          uVar6 = 0xff;
        }
        if (uVar6 == 0) {
          uVar6 = 1;
        }
      }
      else {
        uVar6 = 0;
      }
      *puVar7 = uVar6 | (int)*plVar3 << 0x1f;
    }
    puVar5 = puVar5 + 5;
  }
  uVar1 = 0;
switchD_00025ffc_caseD_4:
  return uVar1;
}


//==== FUNC FUN_0002609c @ 0002609c

undefined8 FUN_0002609c(void)

{
  FUN_000260ec(1,*(uint *)(DAT_000d7450 + 0x10));
  FUN_000260ec(9,*(uint *)(DAT_000d7450 + 0x14));
  FUN_000260ec(0x14,*(uint *)(DAT_000d7450 + 0x28));
  return 0;
}


//==== FUNC FUN_000260ec @ 000260ec

void FUN_000260ec(uint param_1,uint param_2)

{
  uint uVar1;
  long *plVar2;
  undefined8 local_3e0;
  undefined8 local_3d8;
  undefined4 local_3d0 [2];
  undefined1 auStack_3c8 [16];
  long alStack_3b8 [113];
  
  FUN_000141f0(auStack_3c8,0,0x398);
  if (param_2 != 0) {
    local_3e0 = 0;
    local_3d8 = 0;
    local_3d0[0] = 0;
    plVar2 = alStack_3b8;
    for (uVar1 = 0; uVar1 != param_2; uVar1 = uVar1 + 1) {
      *(uint *)((long)plVar2 + -0xc) = param_1;
      *(uint *)(plVar2 + -1) = (uint)(param_1 < 0x12) << 1;
      param_1 = param_1 + 1;
      *plVar2 = (long)local_3d0;
      plVar2[1] = (long)&local_3e0;
      plVar2 = plVar2 + 5;
    }
    FUN_00025fac((long)auStack_3c8,param_2);
  }
  return;
}


//==== FUNC FUN_0002618c @ 0002618c

void FUN_0002618c(long *param_1)

{
  if (*param_1 != 0) {
    DAT_000d7c50 = param_1[1];
    DAT_000d7c48 = *param_1;
  }
  return;
}


//==== FUNC FUN_000261ac @ 000261ac

void FUN_000261ac(undefined8 param_1,long param_2)

{
  *(uint *)(&DAT_0007a330 + DAT_000d7c48) =
       (uint)*(ushort *)(param_2 + 8) | *(int *)(param_2 + 0xc) << 0x10;
  return;
}


//==== FUNC FUN_000261d0 @ 000261d0

undefined8 FUN_000261d0(undefined8 param_1,int param_2,uint param_3)

{
  undefined4 uVar1;
  uint uVar2;
  uint uVar3;
  undefined4 uVar4;
  
  uVar2 = *(uint *)(&DAT_0007a300 + DAT_000d7c48);
  if (param_3 - 0x18 < 0x17) {
    switch(*(uint *)(&DAT_000ce95c + (ulong)param_3 * 4) >> 0x17 & 7) {
    case 0:
      uVar3 = 0;
      uVar2 = uVar2 & 0xffffff7e | 0x80;
      break;
    case 1:
      uVar2 = uVar2 & 0xffffff78 | 0x83;
      uVar3 = 1;
      break;
    case 2:
      uVar2 = uVar2 & 0xffffff78 | 0x85;
      uVar3 = 0xff;
      break;
    case 3:
    case 4:
      uVar2 = uVar2 | 0x87;
      uVar3 = 3;
      break;
    default:
      return 5;
    }
    if (param_2 == 4) {
      uVar1 = 5;
      if (uVar3 == 0xff) {
        return 5;
      }
      uVar4 = 0x3ff0000;
      uVar3 = (uVar3 & 3) << 1 | 1;
    }
    else {
      uVar3 = 0;
      uVar4 = 0x3ff0000;
      uVar1 = 5;
    }
  }
  else {
    uVar1 = 0;
    uVar4 = 0;
    uVar3 = 0;
    uVar2 = uVar2 & 0xfffffffe;
  }
  *(undefined4 *)(&DAT_0007a200 + DAT_000d7c48) = uVar1;
  *(uint *)(&DAT_0007a300 + DAT_000d7c48) = uVar2;
  *(undefined4 *)(&DAT_0007a304 + DAT_000d7c48) = uVar4;
  *(uint *)(&DAT_0007a400 + DAT_000d7c48) = uVar3;
  return 0;
}


//==== FUNC FUN_000262e4 @ 000262e4

undefined8 FUN_000262e4(uint param_1,undefined8 *param_2)

{
  uint uVar1;
  undefined8 uVar2;
  
  if (((uint *)param_2[1] == (uint *)0x0) ||
     (uVar2 = FUN_00026384((ulong)param_1,(uint *)param_2[1]), (int)uVar2 == 0)) {
    if ((uint *)*param_2 != (uint *)0x0) {
      FUN_00026510((ulong)param_1,(uint *)*param_2);
    }
    if ((uint *)param_2[2] == (uint *)0x0) {
      uVar2 = 0;
    }
    else {
      uVar1 = *(uint *)param_2[2];
      if (uVar1 < 5) {
        uVar2 = 7;
      }
      else {
        uVar2 = 0;
        *(uint *)(&DAT_0007a300 + DAT_000d7c48) =
             *(uint *)(&DAT_0007a300 + DAT_000d7c48) & 0xfffffc00 |
             *(uint *)(&DAT_0007a300 + DAT_000d7c48) & 0xff | (uVar1 & 3) << 8;
        *(undefined4 *)(&DAT_0007a308 + DAT_000d7c48) = 0;
        *(undefined4 *)(&DAT_0007a30c + DAT_000d7c48) = 0;
      }
    }
  }
  return uVar2;
}


//==== FUNC FUN_00026384 @ 00026384

undefined8 FUN_00026384(undefined8 param_1,uint *param_2)

{
  uint uVar1;
  ushort *puVar2;
  ushort *puVar3;
  undefined8 *puVar4;
  undefined4 *puVar5;
  undefined4 *puVar6;
  undefined4 *puVar7;
  
  uVar1 = *param_2;
  if ((5 < uVar1) || ((0x37U >> (ulong)(uVar1 & 0x1f) & 1) == 0)) {
    return 1;
  }
  puVar4 = *(undefined8 **)
            (DAT_000d7450 + *(long *)(&DAT_00053ef0 + (long)(int)uVar1 * 8) * 8 + 0x100);
  puVar7 = (undefined4 *)*puVar4;
  if (((puVar7 != (undefined4 *)0x0) &&
      (((puVar6 = (undefined4 *)puVar4[5], puVar6 != (undefined4 *)0x0 &&
        (puVar5 = (undefined4 *)puVar4[6], puVar5 != (undefined4 *)0x0)) &&
       (puVar3 = (ushort *)puVar4[7], puVar3 != (ushort *)0x0)))) &&
     (puVar2 = (ushort *)puVar4[8], puVar2 != (ushort *)0x0)) {
    *(undefined4 *)(&DAT_0007a204 + DAT_000d7c48) = *puVar7;
    *(undefined4 *)(&DAT_0007a208 + DAT_000d7c48) = puVar7[1];
    *(undefined4 *)(&DAT_0007a20c + DAT_000d7c48) = puVar7[2];
    *(undefined4 *)(&DAT_0007a210 + DAT_000d7c48) = puVar7[3];
    *(undefined4 *)(&DAT_0007a214 + DAT_000d7c48) = puVar7[4];
    *(undefined4 *)(&DAT_0007a218 + DAT_000d7c48) = *puVar6;
    *(undefined4 *)(&DAT_0007a21c + DAT_000d7c48) = puVar6[1];
    *(undefined4 *)(&DAT_0007a220 + DAT_000d7c48) = puVar6[2];
    *(undefined4 *)(&DAT_0007a224 + DAT_000d7c48) = *puVar5;
    *(undefined4 *)(&DAT_0007a228 + DAT_000d7c48) = puVar5[1];
    *(undefined4 *)(&DAT_0007a22c + DAT_000d7c48) = puVar5[2];
    *(uint *)(&DAT_0007a230 + DAT_000d7c48) = (uint)*puVar3;
    *(uint *)(&DAT_0007a234 + DAT_000d7c48) = (uint)puVar3[1];
    *(uint *)(&DAT_0007a238 + DAT_000d7c48) = (uint)puVar3[2];
    *(uint *)(&DAT_0007a23c + DAT_000d7c48) = (uint)*puVar2;
    *(uint *)(&DAT_0007a240 + DAT_000d7c48) = (uint)puVar2[1];
    *(uint *)(&DAT_0007a244 + DAT_000d7c48) = (uint)puVar2[2];
  }
  return 0;
}


//==== FUNC FUN_00026510 @ 00026510

void FUN_00026510(undefined8 param_1,uint *param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  undefined4 uVar4;
  undefined *puVar5;
  uint uVar6;
  undefined *puVar7;
  undefined *puVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  
  uVar3 = *(uint *)(&DAT_0007a300 + DAT_000d7c48);
  uVar1 = *param_2;
  uVar2 = param_2[1];
  if (uVar2 == 3) {
    puVar5 = &DAT_0007a31c;
    puVar7 = &DAT_0007a320;
    puVar8 = &DAT_0007a324;
    uVar9 = 0xe40046;
    uVar10 = 0x1db01eb;
    uVar4 = 0xb0005;
LAB_00026588:
    *(undefined4 *)(puVar5 + DAT_000d7c48) = uVar4;
    *(undefined4 *)(puVar7 + DAT_000d7c48) = uVar10;
    *(undefined4 *)(puVar8 + DAT_000d7c48) = uVar9;
    uVar6 = *param_2;
  }
  else {
    uVar6 = uVar1;
    if (uVar2 == 2) {
      puVar5 = &DAT_0007a310;
      puVar7 = &DAT_0007a314;
      puVar8 = &DAT_0007a318;
      uVar9 = 0x100009e;
      uVar10 = 0x1cc;
      uVar4 = 0x16;
      goto LAB_00026588;
    }
  }
  if (uVar6 == 3) {
    puVar5 = &DAT_0007a32c;
    uVar9 = 0x60002;
  }
  else {
    if (uVar6 != 2) goto LAB_000265d8;
    puVar5 = &DAT_0007a328;
    uVar9 = 0x80004;
  }
  *(undefined4 *)(puVar5 + DAT_000d7c48) = uVar9;
LAB_000265d8:
  *(uint *)(&DAT_0007a300 + DAT_000d7c48) =
       uVar3 & 0xffffff80 | uVar3 & 7 | (uVar2 & 3) << 3 | (uVar1 & 3) << 5;
  return;
}


//==== FUNC FUN_000265e4 @ 000265e4

void FUN_000265e4(uint param_1,uint param_2)

{
  uint local_30 [4];
  
  if ((param_2 & 1) != 0) {
    local_30[2] = 1;
    FUN_00026384((ulong)param_1,local_30 + 2);
  }
  if ((param_2 >> 1 & 1) != 0) {
    local_30[0] = 0;
    local_30[1] = 0;
    FUN_00026510((ulong)param_1,local_30);
  }
  return;
}


//==== FUNC FUN_00026638 @ 00026638

undefined8 FUN_00026638(uint param_1,uint param_2)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  byte bVar5;
  long lVar6;
  
  lVar6 = FUN_000267fc(param_1);
  *(uint *)(&DAT_000b0004 + lVar6 + DAT_000d7c48) = (param_2 & 1 | (param_2 & 1) << 1) ^ 3;
  bVar5 = *(byte *)(DAT_000d7450 + 0x148);
  uVar2 = *(uint *)(DAT_000d7450 + 0x150);
  uVar3 = *(uint *)(DAT_000d7450 + 0x14c);
  uVar4 = *(uint *)(DAT_000d7450 + 0x154);
  lVar6 = FUN_000267fc(param_1);
  *(uint *)(&DAT_000b00d8 + lVar6 + DAT_000d7c48) = (uint)bVar5 | (uVar3 & 0xff) << 8;
  if (param_1 == 0) {
    if (uVar2 != 0) {
      uVar3 = uVar2 & 0xff | (uVar2 & 0xff) << 8;
      uVar2 = uVar2 << 0x18 | (uVar2 & 0xff) << 0x10 | uVar3;
      lVar1 = lVar6 + 0xb00b0;
      *(uint *)(lVar1 + DAT_000d7c48) = uVar2;
      *(uint *)(lVar1 + DAT_000d7c48 + 4) = uVar2;
      *(uint *)(lVar1 + DAT_000d7c48 + 8) = uVar2;
      *(uint *)(lVar1 + DAT_000d7c48 + 0xc) = uVar3;
    }
    if (uVar4 != 0) {
      lVar6 = lVar6 + 0xb00b0;
      uVar2 = uVar4 & 0xff | (uVar4 & 0xff) << 8;
      uVar3 = uVar4 << 0x18 | (uVar4 & 0xff) << 0x10 | uVar2;
      *(uint *)(lVar6 + DAT_000d7c48 + 0x10) = uVar3;
      *(uint *)(lVar6 + DAT_000d7c48 + 0x14) = uVar3;
      *(uint *)(lVar6 + DAT_000d7c48 + 0x18) = uVar3;
      *(uint *)(lVar6 + DAT_000d7c48 + 0x1c) = uVar2;
    }
  }
  else {
    if (uVar2 != 0) {
      *(uint *)(lVar6 + 0xb00b0 + DAT_000d7c48) = uVar2 & 0xff | (uVar2 & 0xff) << 8;
    }
    if (uVar4 != 0) {
      *(uint *)(lVar6 + DAT_000d7c48 + 0xb00c0) = uVar4 & 0xff | (uVar4 & 0xff) << 8;
    }
  }
  lVar6 = FUN_000267fc(param_1);
  *(undefined4 *)(lVar6 + 0xb00b0 + DAT_000d7c48 + 200) = 0x3fff;
  *(undefined4 *)(lVar6 + 0xb00b0 + DAT_000d7c48 + 0xcc) = 0x3fff3fff;
  lVar6 = FUN_000267fc(param_1);
  *(undefined4 *)(lVar6 + DAT_000d7c48 + 0xb0124) = 3;
  if (*(code **)(DAT_000d7450 + 0x1d0) != (code *)0x0) {
    (**(code **)(DAT_000d7450 + 0x1d0))(param_1);
  }
  return 0;
}


//==== FUNC FUN_000267fc @ 000267fc

undefined8 FUN_000267fc(uint param_1)

{
  if (param_1 < *(uint *)(DAT_000d7450 + 0x48)) {
    return (&DAT_000d7b90)[param_1];
  }
  return 0;
}


//==== FUNC FUN_00026828 @ 00026828

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_00026828(long param_1,long param_2)

{
  byte bVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  bool bVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  
  uVar5 = _UNK_00054098;
  uVar4 = _DAT_00054090;
  uVar3 = _UNK_00054088;
  uVar2 = _DAT_00054080;
  DAT_000d77a0 = 0;
  DAT_000d7798 = 0;
  DAT_000d77b0 = _UNK_00053f28;
  DAT_000d77a8 = _DAT_00053f20;
  DAT_000d77c0 = _UNK_00053f38;
  DAT_000d77b8 = _DAT_00053f30;
  DAT_000d77d0 = _UNK_00053f48;
  DAT_000d77d8 = 0;
  DAT_000d77c8 = _DAT_00053f40;
  DAT_000d77e8 = 0;
  DAT_000d77e0 = 0;
  DAT_000d77f8 = 0;
  DAT_000d77f0 = 0;
  DAT_000d7808 = 0;
  DAT_000d7800 = 0;
  DAT_000d7818 = 0;
  DAT_000d7820 = 0;
  DAT_000d7810 = 0;
  DAT_000d7830 = 0;
  DAT_000d7828 = 0;
  DAT_000d7840 = _UNK_00053f58;
  DAT_000d7838 = _DAT_00053f50;
  DAT_000d7850 = _UNK_00053f68;
  DAT_000d7848 = _DAT_00053f60;
  DAT_000d7860 = 0;
  DAT_000d7858 = 0;
  DAT_000d7870 = _UNK_00053f78;
  DAT_000d7868 = _DAT_00053f70;
  DAT_000d7880 = _UNK_00053f88;
  DAT_000d7888 = 0x2800;
  DAT_000d7878 = _DAT_00053f80;
  DAT_000d7898 = 0;
  DAT_000d7890 = 0;
  DAT_000d78a8 = _UNK_00053f98;
  DAT_000d78a0 = _DAT_00053f90;
  DAT_000d78b8 = _UNK_00053fa8;
  DAT_000d78b0 = _DAT_00053fa0;
  DAT_000d78c8 = _UNK_00053fb8;
  DAT_000d78c0 = _DAT_00053fb0;
  DAT_000d78d8 = _UNK_00053fc8;
  DAT_000d78d0 = _DAT_00053fc0;
  DAT_000d78e8 = _UNK_00053fd8;
  DAT_000d78e0 = _DAT_00053fd0;
  DAT_000d78f8 = _UNK_00053fe8;
  DAT_000d7900 = 0x90;
  DAT_000d78f0 = _DAT_00053fe0;
  DAT_000d7918 = 0;
  DAT_000d7910 = 0;
  DAT_000d7928 = _UNK_00053f78;
  DAT_000d7920 = _DAT_00053f70;
  DAT_000d7938 = _UNK_00053f88;
  DAT_000d7930 = _DAT_00053f80;
  DAT_000d7948 = _UNK_00053ff8;
  DAT_000d7940 = _DAT_00053ff0;
  DAT_000d7b30 = 0;
  DAT_000d7b28 = 0;
  DAT_000d7b40 = 0x400;
  DAT_000d7b38 = 0x400;
  DAT_000d7b50 = 0x400;
  DAT_000d7b58 = 0x400;
  DAT_000d7b48 = 0x400;
  DAT_000d7958 = 0;
  DAT_000d7950 = 0;
  DAT_000d7968 = _UNK_00053f58;
  DAT_000d7960 = _DAT_00053f50;
  DAT_000d7978 = _UNK_00053f68;
  DAT_000d7970 = _DAT_00053f60;
  DAT_000d7988 = 0;
  DAT_000d7980 = 0;
  DAT_000d7998 = 0;
  DAT_000d7990 = 0;
  DAT_000d79a8 = _UNK_00054008;
  DAT_000d79a0 = _DAT_00054000;
  DAT_000d79b8 = _UNK_00054018;
  DAT_000d79b0 = _DAT_00054010;
  DAT_000d79c8 = _UNK_00054028;
  DAT_000d79c0 = _DAT_00054020;
  DAT_000d79d8 = 0;
  DAT_000d79d0 = 0;
  DAT_000d79e8 = 0;
  DAT_000d79f0 = 0;
  DAT_000d79e0 = 0;
  DAT_000d7a28 = 0;
  DAT_000d7a20 = 0;
  DAT_000d7a38 = _UNK_00053f58;
  DAT_000d7a30 = _DAT_00053f50;
  DAT_000d7a48 = _UNK_00053f68;
  DAT_000d7a40 = _DAT_00053f60;
  DAT_000d7a58 = 0;
  DAT_000d7a50 = 0;
  DAT_000d7a68 = 0;
  DAT_000d7a60 = 0;
  DAT_000d7a78 = 0;
  DAT_000d7a70 = 0;
  DAT_000d7a88 = 0;
  DAT_000d7a80 = 0;
  DAT_000d7a98 = 0;
  DAT_000d7a90 = 0;
  DAT_000d7aa8 = 0;
  DAT_000d7aa0 = 0;
  DAT_000d7ab8 = 0;
  DAT_000d7ac0 = 0;
  DAT_000d7ab0 = 0;
  DAT_000d7b68 = _UNK_00054038;
  DAT_000d7b60 = _DAT_00054030;
  DAT_000d7b78 = _UNK_00054048;
  DAT_000d7b70 = _DAT_00054040;
  DAT_000d7b88 = 0;
  DAT_000d7b80 = 0;
  DAT_000d7b98 = _UNK_00054058;
  DAT_000d7b90 = _DAT_00054050;
  DAT_000d7ba8 = 0;
  DAT_000d7ba0 = 0;
  DAT_000d7bb8 = _UNK_00054068;
  DAT_000d7bb0 = _DAT_00054060;
  DAT_000d7bc8 = 0;
  DAT_000d7bd0 = 0;
  DAT_000d7bc0 = 0;
  DAT_000d7be8 = _UNK_00054078;
  DAT_000d7bf0 = 0x200;
  DAT_000d7be0 = _DAT_00054070;
  if (param_1 != 0) {
    *(int *)(param_1 + 0xc) = (int)_DAT_00054080;
    uVar7 = _UNK_000540a8;
    uVar6 = _DAT_000540a0;
    *(int *)(param_1 + 0x1c) = (int)uVar4;
    *(int *)(param_1 + 0x2c) = (int)uVar6;
    *(int *)(param_1 + 0x14) = (int)uVar3;
    *(int *)(param_1 + 0x18) = (int)((ulong)uVar3 >> 0x20);
    *(int *)(param_1 + 0x10) = (int)((ulong)uVar2 >> 0x20);
    bVar1 = DAT_0002941c._3_1_;
    *(int *)(param_1 + 0x20) = (int)((ulong)uVar4 >> 0x20);
    *(int *)(param_1 + 0x24) = (int)uVar5;
    *(int *)(param_1 + 0x28) = (int)((ulong)uVar5 >> 0x20);
    *(undefined4 *)(param_1 + 0x50) = 0xe;
    *(undefined4 *)(param_1 + 0x44) = 0;
    *(undefined4 *)(param_1 + 0x48) = 2;
    *(undefined4 *)(param_1 + 0x58) = 0;
    *(int *)(param_1 + 0x30) = (int)((ulong)uVar6 >> 0x20);
    *(int *)(param_1 + 0x34) = (int)uVar7;
    *(undefined4 *)(param_1 + 0x60) = 1;
    *(int *)(param_1 + 0x38) = (int)((ulong)uVar7 >> 0x20);
    if ((bVar1 >> 4 & 1) != 0) {
      *(undefined4 *)(param_1 + 100) = 0x40;
    }
  }
  uVar3 = _UNK_000540b8;
  uVar2 = _DAT_000540b0;
  if (param_2 != 0) {
    *(undefined ***)(param_2 + 0xe0) = &PTR_DAT_00053560;
    *(undefined ***)(param_2 + 0xd8) = &PTR_DAT_00053440;
    *(undefined ***)(param_2 + 0x110) = &PTR_DAT_000535a8;
    *(undefined ***)(param_2 + 0x108) = &PTR_DAT_00053488;
    *(undefined ***)(param_2 + 0xf8) = &PTR_DAT_000535f0;
    *(undefined ***)(param_2 + 0xf0) = &PTR_DAT_000534d0;
    *(undefined ***)(param_2 + 0x128) = &PTR_DAT_00053638;
    *(undefined **)(param_2 + 0x90) = &DAT_000cec4c;
    *(undefined4 *)(param_2 + 0x98) = 0xa8;
    *(undefined **)(param_2 + 0xa0) = &DAT_000ceeec;
    *(undefined4 *)(param_2 + 0xa8) = 0x60;
    *(undefined **)(param_2 + 0xb0) = &DAT_000cf06c;
    *(undefined4 *)(param_2 + 0xb8) = 0x60;
    *(undefined **)(param_2 + 0xc0) = &DAT_000cf1ec;
    *(undefined4 *)(param_2 + 200) = 0x50;
    *(undefined ***)(param_2 + 0x120) = &PTR_DAT_00053518;
    uVar5 = _UNK_000540c8;
    uVar4 = _DAT_000540c0;
    *(undefined8 *)(param_2 + 0x150) = uVar3;
    *(undefined4 *)(param_2 + 0x158) = 1;
    *(undefined **)(param_2 + 0x168) = &DAT_000cf4a0;
    *(undefined **)(param_2 + 0x170) = &DAT_000540f0;
    *(undefined8 *)(param_2 + 0x148) = uVar2;
    uVar3 = _UNK_000540d8;
    uVar2 = _DAT_000540d0;
    *(int *)(param_2 + 0x184) = (int)uVar4;
    *(int *)(param_2 + 0x188) = (int)((ulong)uVar4 >> 0x20);
    *(int *)(param_2 + 0x18c) = (int)uVar5;
    *(int *)(param_2 + 400) = (int)((ulong)uVar5 >> 0x20);
    uVar5 = _UNK_000540e8;
    uVar4 = _DAT_000540e0;
    *(int *)(param_2 + 0x194) = (int)uVar2;
    *(undefined4 *)(param_2 + 0x1a4) = 0x7f;
    *(int *)(param_2 + 0x198) = (int)((ulong)uVar2 >> 0x20);
    *(int *)(param_2 + 0x19c) = (int)uVar3;
    *(int *)(param_2 + 0x1a0) = (int)((ulong)uVar3 >> 0x20);
    *(int *)(param_2 + 0x1a8) = (int)uVar4;
    *(undefined4 *)(param_2 + 0x180) = 3;
    *(int *)(param_2 + 0x1ac) = (int)((ulong)uVar4 >> 0x20);
    *(int *)(param_2 + 0x1b0) = (int)uVar5;
    *(int *)(param_2 + 0x1b4) = (int)((ulong)uVar5 >> 0x20);
    *(undefined8 *)(param_2 + 0x200) = 0xcf32c;
    *(undefined8 *)(param_2 + 0x1f8) = 0;
    *(undefined8 *)(param_2 + 0x210) = 0xcf3fc;
    *(undefined8 *)(param_2 + 0x208) = 0;
    *(undefined8 *)(param_2 + 0x220) = 0;
    *(undefined8 *)(param_2 + 0x218) = 0;
    *(undefined8 *)(param_2 + 0x230) = 0;
    *(undefined8 *)(param_2 + 0x228) = 0;
    *(undefined8 *)(param_2 + 0x240) = 0;
    *(undefined **)(param_2 + 0x248) = &DAT_000cf460;
    *(undefined8 *)(param_2 + 0x238) = 0;
    *(undefined **)(param_2 + 0x270) = &DAT_000cf42c;
    bVar8 = *(int *)(param_2 + 4) != 0;
    uVar10 = 2;
    if (bVar8) {
      uVar10 = 3;
    }
    *(undefined4 *)(param_2 + 0x288) = 5;
    uVar9 = 4;
    if (bVar8) {
      uVar9 = 8;
    }
    *(undefined4 *)(param_2 + 0x28c) = 8;
    *(undefined4 *)(param_2 + 0x2cc) = 0;
    *(undefined4 *)(param_2 + 0x2d4) = 3;
    *(undefined4 *)(param_2 + 0x290) = 1;
    *(undefined4 *)(param_2 + 0x2d0) = 0;
    *(undefined4 **)(param_2 + 0x178) = &DAT_000cea18;
    *(undefined4 *)(param_2 + 0x2a0) = 2;
    *(undefined4 *)(param_2 + 0x2c8) = uVar10;
    *(undefined4 *)(param_2 + 0x2d8) = uVar9;
    *(undefined8 *)(param_2 + 0x268) = 0;
    *(undefined4 *)(param_2 + 0x29c) = 2;
  }
  return;
}


//==== FUNC FUN_0002717c @ 0002717c

void FUN_0002717c(long param_1,long param_2)

{
  if (param_1 != 0) {
    *(undefined4 *)(param_1 + 0x48) = 1;
  }
  if (param_2 != 0) {
    *(undefined8 *)(param_2 + 0x148) = 0xf0000000f;
  }
  return;
}


//==== FUNC FUN_00027198 @ 00027198

void FUN_00027198(long param_1,long param_2)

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
  ushort uVar11;
  ushort uVar12;
  uint uVar13;
  uint uVar14;
  
  if (*(long *)(param_2 + 0xe8) == 1) {
    uVar1 = *(ushort *)(param_2 + 0xf8);
    uVar2 = *(ushort *)(param_2 + 0xf6);
    uVar3 = *(ushort *)(param_2 + 0xf4);
    uVar13 = *(uint *)(param_2 + 0xfa);
    uVar14 = *(uint *)(param_2 + 0xfe);
    uVar4 = *(ushort *)(param_2 + 0x102);
    uVar5 = *(ushort *)(param_2 + 0x104);
    uVar6 = *(ushort *)(param_2 + 0x106);
    uVar7 = *(ushort *)(param_2 + 0x108);
    uVar8 = *(ushort *)(param_2 + 0x10a);
    uVar9 = *(ushort *)(param_2 + 0x10c);
    uVar10 = *(ushort *)(param_2 + 0x10e);
    uVar11 = *(ushort *)(param_2 + 0x110);
    uVar12 = *(ushort *)(param_2 + 0x112);
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a24) = *(uint *)(param_2 + 0xf0) & 0x1ff01ff;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a28) =
         (uVar1 & 0xf) << 9 | (uVar2 & 7) << 0xd | (uVar3 & 7) << 0x10;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a2c) = uVar13 & 0x3ff00ff;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a30) = uVar14 & 0x3ff03ff;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a34) =
         uVar4 & 0x3ff | (uVar5 & 0x3ff) << 10 | (uVar6 & 0x3ff) << 0x14;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a38) =
         uVar7 & 0x3ff | (uVar8 & 0x3ff) << 10 | (uVar9 & 0x3ff) << 0x14;
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a3c) =
         uVar10 & 0x3ff | (uVar11 & 0x3ff) << 10 | (uVar12 & 0x3ff) << 0x14;
  }
  return;
}


//==== FUNC FUN_000272bc @ 000272bc

void FUN_000272bc(ulong param_1,long param_2)

{
  long lVar1;
  
  lVar1 = FUN_00024eac(param_1);
  FUN_000272e0(lVar1,param_2);
  return;
}


//==== FUNC FUN_000272e0 @ 000272e0

void FUN_000272e0(long param_1,long param_2)

{
  long lVar1;
  uint uVar2;
  int iVar3;
  undefined4 *puVar4;
  ulong uVar5;
  long lVar6;
  long *plVar7;
  uint *puVar8;
  uint *puVar9;
  undefined **ppuVar10;
  long lVar11;
  ulong uVar12;
  uint *puVar13;
  uint local_64 [4];
  int iStack_54;
  undefined *local_50;
  long local_48;
  long local_40;
  long local_38;
  long local_30;
  long local_28 [4];
  long local_8;
  
  local_30 = 0;
  local_28[1] = *(long *)(param_2 + 0xb0);
  local_28[2] = *(long *)(param_2 + 0xb8);
  local_28[3] = *(long *)(param_2 + 0xc0);
  local_8 = *(long *)(param_2 + 200);
  local_28[0] = *(long *)(param_2 + 0xa8);
  local_40 = 0;
  local_38 = 0;
  local_50 = &DAT_000cf5f0;
  local_48 = 0;
  local_64[0] = *(uint *)(param_2 + 0xd0);
  local_64[1] = *(int *)(param_2 + 0xd4);
  local_64[2] = *(int *)(param_2 + 0xdc);
  local_64[3] = *(int *)(param_2 + 0xd8);
  iStack_54 = *(int *)(param_2 + 0xe0);
  if (*(long *)(param_2 + 0xa8) == 0) {
    if (local_28[1] != 0) goto LAB_00027338;
    if (local_28[2] != 0) goto LAB_00027358;
    if (local_28[3] == 0 && local_8 == 0) goto LAB_00027474;
  }
  else {
    if (local_28[1] != 0) {
LAB_00027338:
      uVar2 = *(int *)(param_2 + 0xd4) - 2;
      if (uVar2 < 9) {
        local_48 = (ulong)uVar2 * 0xf0 + 0xcf910;
      }
    }
    if (local_28[2] != 0) {
LAB_00027358:
      uVar2 = *(int *)(param_2 + 0xdc) - 2;
      if (uVar2 < 10) {
        local_40 = (ulong)uVar2 * 0xf0 + 0xd0180;
      }
    }
  }
  if ((local_28[3] != 0) && (uVar2 = *(int *)(param_2 + 0xd8) - 2, uVar2 < 9)) {
    local_38 = (ulong)uVar2 * 0xf0 + 0xcf910;
  }
  if ((local_8 != 0) && (uVar2 = *(int *)(param_2 + 0xe0) - 2, uVar2 < 10)) {
    local_30 = (ulong)uVar2 * 0xf0 + 0xd0180;
  }
  puVar8 = &DAT_00054148;
  puVar9 = local_64;
  ppuVar10 = &local_50;
  plVar7 = local_28;
  for (lVar6 = 0; lVar6 != 5; lVar6 = lVar6 + 1) {
    if ((*plVar7 != 0) && (1 < *puVar9)) {
      uVar12 = 0;
      puVar13 = puVar8;
      for (lVar11 = 0; lVar11 != 4; lVar11 = lVar11 + 1) {
        uVar2 = puVar13[-1];
        puVar4 = (undefined4 *)(param_1 + 0x5b00 + DAT_000d7c48 + (ulong)*puVar13);
        uVar5 = uVar12;
        for (iVar3 = 0; iVar3 != uVar2 * 4; iVar3 = iVar3 + 1) {
          lVar1 = uVar5 * 4;
          uVar5 = (ulong)((int)uVar5 + 1);
          *puVar4 = *(undefined4 *)(*ppuVar10 + lVar1);
          puVar4 = puVar4 + 1;
        }
        uVar12 = (ulong)((int)uVar12 + uVar2 * 4);
        puVar13 = puVar13 + 10;
      }
    }
    puVar8 = puVar8 + 2;
    puVar9 = puVar9 + 1;
    ppuVar10 = ppuVar10 + 1;
    plVar7 = plVar7 + 1;
  }
LAB_00027474:
  if (*(long *)(param_2 + 0xa0) != 0) {
    *(uint *)(param_1 + DAT_000d7c48 + 0x5a4c) = *(uint *)(param_1 + DAT_000d7c48 + 0x5a4c) | 1;
  }
  return;
}


//==== FUNC FUN_000274b0 @ 000274b0

void FUN_000274b0(ulong param_1,int param_2,long param_3)

{
  int iVar1;
  int iVar2;
  int iVar3;
  ushort uVar4;
  ushort uVar5;
  ushort uVar6;
  ushort uVar7;
  ushort uVar8;
  ushort uVar9;
  ushort uVar10;
  long lVar11;
  uint uVar12;
  
  if (param_2 != 2) {
    return;
  }
  lVar11 = FUN_00024eac(param_1);
  uVar12 = (uint)*(long *)(param_3 + 0x20) & 1;
  if (*(long *)(param_3 + 0x20) == 1) {
    uVar4 = *(ushort *)(param_3 + 0x98);
    uVar5 = *(ushort *)(param_3 + 0x9a);
    uVar6 = *(ushort *)(param_3 + 0x9c);
    uVar7 = *(ushort *)(param_3 + 0x9e);
    uVar8 = *(ushort *)(param_3 + 0x60);
    iVar1 = *(int *)(param_3 + 100);
    uVar9 = *(ushort *)(param_3 + 0x68);
    iVar2 = *(int *)(param_3 + 0x6c);
    uVar10 = *(ushort *)(param_3 + 0x70);
    iVar3 = *(int *)(param_3 + 0x74);
    uVar12 = (*(uint *)(param_3 + 0x28) & 1) << 4 | 1 | (*(uint *)(param_3 + 0xe8) & 1) << 8 |
             (*(uint *)(param_3 + 0x30) & 1) << 10 | (*(uint *)(param_3 + 0x38) & 1) << 0xc |
             (*(uint *)(param_3 + 0x40) & 1) << 0xe | (*(uint *)(param_3 + 0x50) & 3) << 0x10 |
             (*(uint *)(param_3 + 0x54) & 3) << 0x18 | (*(uint *)(param_3 + 0x58) & 3) << 0x1d |
             *(int *)(param_3 + 0x5c) << 0x1f;
    FUN_000272e0(lVar11,param_3);
    if (*(long *)(param_3 + 0xe8) == 1) {
      FUN_00027198(lVar11,param_3);
    }
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a90) = *(undefined4 *)(param_3 + 0x78);
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a94) = *(undefined4 *)(param_3 + 0x7c);
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a98) = *(undefined4 *)(param_3 + 0x80);
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a9c) = *(undefined4 *)(param_3 + 0x84);
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a10) = *(undefined4 *)(param_3 + 0x88);
    *(undefined4 *)(lVar11 + DAT_000d7c48 + 0x5a14) = *(undefined4 *)(param_3 + 0x8c);
    *(undefined4 *)(FUN_00005a18 + lVar11 + DAT_000d7c48) = *(undefined4 *)(param_3 + 0x90);
    *(undefined4 *)(FUN_00005a18 + lVar11 + DAT_000d7c48 + 4) = *(undefined4 *)(param_3 + 0x94);
    *(uint *)(lVar11 + DAT_000d7c48 + 0x5a20) =
         uVar4 & 0x7f | (uVar5 & 0x7f) << 8 | (uVar6 & 0x7f) << 0x10 | (uVar7 & 0x7f) << 0x18;
    *(uint *)(lVar11 + DAT_000d7c48 + 0x5a40) = (uint)uVar8 | iVar1 << 0x10;
    *(uint *)(lVar11 + DAT_000d7c48 + 0x5a44) = (uint)uVar9 | iVar2 << 0x10;
    *(uint *)(lVar11 + DAT_000d7c48 + 0x5a48) = (uint)uVar10 | iVar3 << 0x10;
  }
  *(uint *)(lVar11 + DAT_000d7c48 + 0x5a04) = uVar12;
  return;
}


//==== FUNC FUN_000276d8 @ 000276d8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_000276d8(long param_1)

{
  int iVar1;
  undefined4 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long lVar5;
  undefined8 uVar6;
  char *pcVar7;
  ulong uVar8;
  undefined8 local_58;
  
  local_58 = 0;
  if (param_1 == 0) {
    pcVar7 = "DisplayDxe: I2CDriver_Init() no resources \n";
  }
  else {
    if ((*(int *)(param_1 + 0x10) == 0) || (2 < *(uint *)(param_1 + 8))) {
      FUN_00003660(0x80000000,(byte *)"DisplayDxe: I2CDriver_Init() Invalid I2C configuration \n");
      return 2;
    }
    lVar5 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056228,0,&local_58);
    uVar4 = _UNK_000541f8;
    uVar3 = _DAT_000541f0;
    if (lVar5 == 0) {
      uVar8 = 0;
      while( true ) {
        if (*(uint *)(param_1 + 8) <= (uint)uVar8) {
          DAT_000d7c58 = 1;
          return 0;
        }
        FUN_00010d04(&DAT_000d7c60 + uVar8 * 6,0x30);
        uVar2 = *(undefined4 *)(param_1 + 0x10);
        (&DAT_000d7c84)[uVar8 * 0xc] = 0x9c4;
        (&DAT_000d7c68)[uVar8 * 0xc] = uVar2;
        uVar6 = FUN_00017e14(uVar2,&DAT_000d7c60 + uVar8 * 6);
        if ((int)uVar6 != 0) break;
        (&DAT_000d7c70)[uVar8 * 0xc] = *(undefined4 *)(param_1 + uVar8 * 4);
        iVar1 = 400;
        if (*(int *)(param_1 + 0xc) != 0) {
          iVar1 = *(int *)(param_1 + 0xc);
        }
        (&DAT_000d7c6c)[uVar8 * 0xc] = iVar1;
        (&DAT_000d7c74)[uVar8 * 0xc] = (int)uVar3;
        (&DAT_000d7c7c)[uVar8 * 0xc] = (int)uVar4;
        (&DAT_000d7c80)[uVar8 * 0xc] = (int)((ulong)uVar4 >> 0x20);
        (&DAT_000d7c78)[uVar8 * 0xc] = (int)((ulong)uVar3 >> 0x20);
        uVar8 = (ulong)((uint)uVar8 + 1);
      }
      FUN_00003660(0x80000000,
                   (byte *)"DisplayDxe: I2CDriver_Init() I2C Init(SlaveAddress=0x%x) failed \n");
      return 5;
    }
    pcVar7 = "DisplayDxe: I2CDriver_Init() failed to locate gQcomI2CProtocolGuid\n";
  }
  FUN_00003660(0x80000000,(byte *)pcVar7);
  return 4;
}


//==== FUNC FUN_00027864 @ 00027864

void FUN_00027864(long param_1)

{
  ulong uVar1;
  
  for (uVar1 = 0; (uint)uVar1 < *(uint *)(param_1 + 8); uVar1 = (ulong)((uint)uVar1 + 1)) {
    if ((&DAT_000d7c60)[uVar1 * 6] != 0) {
      FUN_00017f18();
    }
  }
  DAT_000d7c58 = 0;
  return;
}


//==== FUNC FUN_000278c4 @ 000278c4

int FUN_000278c4(long param_1,int param_2)

{
  uint *puVar1;
  long lVar2;
  undefined8 uVar3;
  int iVar4;
  uint *puVar5;
  char *pcVar6;
  uint uVar7;
  ulong uVar8;
  uint local_78 [4];
  ulong local_68;
  
  if (param_2 == 2) {
    pcVar6 = *(char **)(param_1 + 0x18);
    if (pcVar6 != (char *)0x0) {
      local_78[0] = 0;
      local_78[1] = 0;
      lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056228,0,local_78);
      iVar4 = 4;
      if ((lVar2 != 0) || (DAT_000d7c58 == 0)) goto LAB_00027b8c;
      iVar4 = 5;
      for (uVar8 = 0; (uint)uVar8 < *(uint *)(param_1 + 8); uVar8 = (ulong)((uint)uVar8 + 1)) {
        if (*pcVar6 == *(char *)(param_1 + uVar8 * 4)) {
          if ((&DAT_000d7c60)[uVar8 * 6] == 0) goto LAB_00027b8c;
          local_68 = local_68 & 0xffffffff00000000;
          uVar3 = FUN_00017ee0();
          if ((int)uVar3 != 0) {
            FUN_00003660(0x80000000,
                         (byte *)
                         "DisplayDxe: i2c_write failed on SlaveAddress=0x%x eI2cStatus=0x%x \n");
            iVar4 = 5;
            goto LAB_00027b8c;
          }
        }
      }
    }
  }
  else if (param_2 != 1) {
    if (param_2 != 0) {
      return 3;
    }
    puVar5 = *(uint **)(param_1 + 0x18);
    if (puVar5 != (uint *)0x0) {
      local_68 = 0;
      lVar2 = (**(code **)(DAT_000d0d18 + 0x140))(&DAT_00056228,0,&local_68);
      if ((lVar2 == 0) && (DAT_000d7c58 != 0)) {
        FUN_00010d04(local_78,0xc);
        FUN_00010a48(local_78,puVar5);
        iVar4 = 0;
        while( true ) {
          puVar1 = puVar5 + 1;
          *(int *)(((ulong)local_78 | 4) + 4) = (int)((ulong)puVar1 >> 0x20);
          local_78[1] = (int)puVar1;
          if (local_78[0] == 0) break;
          if ((char)*puVar1 == -1) {
            FUN_00010d3c((uint)*(byte *)((long)puVar5 + 5));
          }
          else {
            for (uVar7 = 0; uVar7 < *(uint *)(param_1 + 8); uVar7 = uVar7 + 1) {
              if ((char)*puVar1 == *(char *)(param_1 + (ulong)uVar7 * 4)) {
                if ((&DAT_000d7c60)[(ulong)uVar7 * 6] != 0) {
                  uVar3 = FUN_00017ee0();
                  if ((int)uVar3 == 0) goto LAB_00027980;
                  FUN_00003660(0x80000000,
                               (byte *)
                               "DisplayDxe: i2c_write failed on SlaveAddress=0x%x eI2cStatus=0x%x \n"
                              );
                }
                iVar4 = 5;
                break;
              }
LAB_00027980:
            }
          }
          puVar5 = (uint *)((long)puVar5 + (ulong)(local_78[0] + 4 & 0xff));
          FUN_00010a48(local_78,puVar5);
        }
        if (iVar4 == 0) {
          return 0;
        }
      }
      else {
        iVar4 = 4;
      }
LAB_00027b8c:
      FUN_00003660(0x80000000,
                   (byte *)
                   "DisplayDxe: I2CPanelSendCommandSequence() failed to send init sequence \n");
      return iVar4;
    }
  }
  return 0;
}


//==== FUNC FUN_00027bc0 @ 00027bc0

undefined8 FUN_00027bc0(void)

{
  undefined8 uVar1;
  
  uVar1 = cntfrq_el0;
  return uVar1;
}


//==== FUNC FUN_00027bc8 @ 00027bc8

char * FUN_00027bc8(ulong param_1,ulong param_2,char param_3)

{
  char *pcVar1;
  
  if (param_2 == 0) {
    return (char *)0x0;
  }
  if (param_1 == 0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 - 1 <= ~param_1) {
    pcVar1 = FUN_00027ce8(param_1,param_2,param_3);
    return pcVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00027c30 @ 00027c30

long FUN_00027c30(ulong *param_1,ulong *param_2,ulong param_3)

{
  long lVar1;
  
  if ((param_1 == param_2) || (param_3 == 0)) {
    return 0;
  }
  if (param_1 == (ulong *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_2 == (ulong *)0x0) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (~(ulong)param_1 < param_3 - 1) {
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  if (param_3 - 1 <= ~(ulong)param_2) {
    lVar1 = FUN_00027dc0(param_1,param_2,param_3);
    return lVar1;
  }
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00027ce8 @ 00027ce8

char * FUN_00027ce8(ulong param_1,ulong param_2,char param_3)

{
  bool bVar1;
  char *pcVar32;
  char *pcVar31;
  char *pcVar30;
  char *pcVar29;
  char *pcVar28;
  char *pcVar27;
  char *pcVar26;
  char *pcVar25;
  char *pcVar24;
  char *pcVar23;
  char *pcVar22;
  char *pcVar21;
  char *pcVar20;
  char *pcVar19;
  char *pcVar18;
  char *pcVar17;
  char *pcVar16;
  char *pcVar15;
  char *pcVar14;
  char *pcVar13;
  char *pcVar12;
  char *pcVar11;
  char *pcVar10;
  char *pcVar9;
  char *pcVar8;
  char *pcVar7;
  char *pcVar6;
  char *pcVar5;
  char *pcVar4;
  char *pcVar3;
  char *pcVar2;
  char *pcVar33;
  ulong uVar34;
  ulong uVar35;
  ulong uVar36;
  char cVar37;
  undefined1 auVar38 [16];
  
  if (param_2 == 0) {
    return (char *)0x0;
  }
  pcVar33 = (char *)(param_1 & 0xffffffffffffffe0);
  uVar34 = param_1 & 0x1f;
  uVar36 = param_2 & 0x1f;
  if (uVar34 == 0) {
LAB_00027d48:
    do {
      cVar37 = *pcVar33;
      pcVar3 = pcVar33 + 1;
      pcVar4 = pcVar33 + 2;
      pcVar5 = pcVar33 + 3;
      pcVar6 = pcVar33 + 4;
      pcVar7 = pcVar33 + 5;
      pcVar8 = pcVar33 + 6;
      pcVar9 = pcVar33 + 7;
      pcVar10 = pcVar33 + 8;
      pcVar11 = pcVar33 + 9;
      pcVar12 = pcVar33 + 10;
      pcVar13 = pcVar33 + 0xb;
      pcVar14 = pcVar33 + 0xc;
      pcVar15 = pcVar33 + 0xd;
      pcVar16 = pcVar33 + 0xe;
      pcVar17 = pcVar33 + 0xf;
      pcVar18 = pcVar33 + 0x10;
      pcVar19 = pcVar33 + 0x11;
      pcVar20 = pcVar33 + 0x12;
      pcVar21 = pcVar33 + 0x13;
      pcVar22 = pcVar33 + 0x14;
      pcVar23 = pcVar33 + 0x15;
      pcVar24 = pcVar33 + 0x16;
      pcVar25 = pcVar33 + 0x17;
      pcVar26 = pcVar33 + 0x18;
      pcVar27 = pcVar33 + 0x19;
      pcVar28 = pcVar33 + 0x1a;
      pcVar29 = pcVar33 + 0x1b;
      pcVar30 = pcVar33 + 0x1c;
      pcVar31 = pcVar33 + 0x1d;
      pcVar32 = pcVar33 + 0x1e;
      pcVar2 = pcVar33 + 0x1f;
      pcVar33 = pcVar33 + 0x20;
      bVar1 = 0x1f < param_2;
      param_2 = param_2 - 0x20;
      if (!bVar1 || param_2 == 0) break;
      auVar38._0_8_ =
           CONCAT17(-(*pcVar9 == param_3) | -(*pcVar25 == param_3),
                    CONCAT16(-(*pcVar8 == param_3) | -(*pcVar24 == param_3),
                             CONCAT15(-(*pcVar7 == param_3) | -(*pcVar23 == param_3),
                                      CONCAT14(-(*pcVar6 == param_3) | -(*pcVar22 == param_3),
                                               CONCAT13(-(*pcVar5 == param_3) |
                                                        -(*pcVar21 == param_3),
                                                        CONCAT12(-(*pcVar4 == param_3) |
                                                                 -(*pcVar20 == param_3),
                                                                 CONCAT11(-(*pcVar3 == param_3) |
                                                                          -(*pcVar19 == param_3),
                                                                          -(cVar37 == param_3) |
                                                                          -(*pcVar18 == param_3)))))
                                     )));
      auVar38[8] = -(*pcVar10 == param_3) | -(*pcVar26 == param_3);
      auVar38[9] = -(*pcVar11 == param_3) | -(*pcVar27 == param_3);
      auVar38[10] = -(*pcVar12 == param_3) | -(*pcVar28 == param_3);
      auVar38[0xb] = -(*pcVar13 == param_3) | -(*pcVar29 == param_3);
      auVar38[0xc] = -(*pcVar14 == param_3) | -(*pcVar30 == param_3);
      auVar38[0xd] = -(*pcVar15 == param_3) | -(*pcVar31 == param_3);
      auVar38[0xe] = -(*pcVar16 == param_3) | -(*pcVar32 == param_3);
      auVar38[0xf] = -(*pcVar17 == param_3) | -(*pcVar2 == param_3);
    } while (auVar38._0_8_ + auVar38._8_8_ == 0);
    uVar35 = CONCAT17((-(*pcVar30 == param_3) & 1U) + (-(*pcVar31 == param_3) & 4U) +
                      (-(*pcVar32 == param_3) & 0x10U) + (-(*pcVar2 == param_3) & 0x40U),
                      CONCAT16((-(*pcVar26 == param_3) & 1U) + (-(*pcVar27 == param_3) & 4U) +
                               (-(*pcVar28 == param_3) & 0x10U) + (-(*pcVar29 == param_3) & 0x40U),
                               CONCAT15((-(*pcVar22 == param_3) & 1U) +
                                        (-(*pcVar23 == param_3) & 4U) +
                                        (-(*pcVar24 == param_3) & 0x10U) +
                                        (-(*pcVar25 == param_3) & 0x40U),
                                        CONCAT14((-(*pcVar18 == param_3) & 1U) +
                                                 (-(*pcVar19 == param_3) & 4U) +
                                                 (-(*pcVar20 == param_3) & 0x10U) +
                                                 (-(*pcVar21 == param_3) & 0x40U),
                                                 CONCAT13((-(*pcVar14 == param_3) & 1U) +
                                                          (-(*pcVar15 == param_3) & 4U) +
                                                          (-(*pcVar16 == param_3) & 0x10U) +
                                                          (-(*pcVar17 == param_3) & 0x40U),
                                                          CONCAT12((-(*pcVar10 == param_3) & 1U) +
                                                                   (-(*pcVar11 == param_3) & 4U) +
                                                                   (-(*pcVar12 == param_3) & 0x10U)
                                                                   + (-(*pcVar13 == param_3) & 0x40U
                                                                     ),CONCAT11((-(*pcVar6 ==
                                                                                  param_3) & 1U) +
                                                                                (-(*pcVar7 ==
                                                                                  param_3) & 4U) +
                                                                                (-(*pcVar8 ==
                                                                                  param_3) & 0x10U)
                                                                                + (-(*pcVar9 ==
                                                                                    param_3) & 0x40U
                                                                                  ),(-(cVar37 ==
                                                                                      param_3) & 1U)
                                                                                    + (-(*pcVar3 ==
                                                                                        param_3) &
                                                                                      4U) + (-(*
                                                  pcVar4 == param_3) & 0x10U) +
                                                  (-(*pcVar5 == param_3) & 0x40U))))))));
    if (bVar1 && param_2 != 0) goto LAB_00027d9c;
  }
  else {
    cVar37 = *pcVar33;
    pcVar2 = pcVar33 + 1;
    pcVar3 = pcVar33 + 2;
    pcVar4 = pcVar33 + 3;
    pcVar5 = pcVar33 + 4;
    pcVar6 = pcVar33 + 5;
    pcVar7 = pcVar33 + 6;
    pcVar8 = pcVar33 + 7;
    pcVar9 = pcVar33 + 8;
    pcVar10 = pcVar33 + 9;
    pcVar11 = pcVar33 + 10;
    pcVar12 = pcVar33 + 0xb;
    pcVar13 = pcVar33 + 0xc;
    pcVar14 = pcVar33 + 0xd;
    pcVar15 = pcVar33 + 0xe;
    pcVar16 = pcVar33 + 0xf;
    pcVar17 = pcVar33 + 0x10;
    pcVar18 = pcVar33 + 0x11;
    pcVar19 = pcVar33 + 0x12;
    pcVar20 = pcVar33 + 0x13;
    pcVar21 = pcVar33 + 0x14;
    pcVar22 = pcVar33 + 0x15;
    pcVar23 = pcVar33 + 0x16;
    pcVar24 = pcVar33 + 0x17;
    pcVar25 = pcVar33 + 0x18;
    pcVar26 = pcVar33 + 0x19;
    pcVar27 = pcVar33 + 0x1a;
    pcVar28 = pcVar33 + 0x1b;
    pcVar29 = pcVar33 + 0x1c;
    pcVar30 = pcVar33 + 0x1d;
    pcVar31 = pcVar33 + 0x1e;
    pcVar32 = pcVar33 + 0x1f;
    pcVar33 = pcVar33 + 0x20;
    bVar1 = CARRY8(param_2,uVar34 - 0x20);
    param_2 = param_2 + (uVar34 - 0x20);
    uVar35 = (CONCAT17((-(*pcVar29 == param_3) & 1U) + (-(*pcVar30 == param_3) & 4U) +
                       (-(*pcVar31 == param_3) & 0x10U) + (-(*pcVar32 == param_3) & 0x40U),
                       CONCAT16((-(*pcVar25 == param_3) & 1U) + (-(*pcVar26 == param_3) & 4U) +
                                (-(*pcVar27 == param_3) & 0x10U) + (-(*pcVar28 == param_3) & 0x40U),
                                CONCAT15((-(*pcVar21 == param_3) & 1U) +
                                         (-(*pcVar22 == param_3) & 4U) +
                                         (-(*pcVar23 == param_3) & 0x10U) +
                                         (-(*pcVar24 == param_3) & 0x40U),
                                         CONCAT14((-(*pcVar17 == param_3) & 1U) +
                                                  (-(*pcVar18 == param_3) & 4U) +
                                                  (-(*pcVar19 == param_3) & 0x10U) +
                                                  (-(*pcVar20 == param_3) & 0x40U),
                                                  CONCAT13((-(*pcVar13 == param_3) & 1U) +
                                                           (-(*pcVar14 == param_3) & 4U) +
                                                           (-(*pcVar15 == param_3) & 0x10U) +
                                                           (-(*pcVar16 == param_3) & 0x40U),
                                                           CONCAT12((-(*pcVar9 == param_3) & 1U) +
                                                                    (-(*pcVar10 == param_3) & 4U) +
                                                                    (-(*pcVar11 == param_3) & 0x10U)
                                                                    + (-(*pcVar12 == param_3) &
                                                                      0x40U),CONCAT11((-(*pcVar5 ==
                                                                                        param_3) &
                                                                                      1U) + (-(*
                                                  pcVar6 == param_3) & 4U) +
                                                  (-(*pcVar7 == param_3) & 0x10U) +
                                                  (-(*pcVar8 == param_3) & 0x40U),
                                                  (-(cVar37 == param_3) & 1U) +
                                                  (-(*pcVar2 == param_3) & 4U) +
                                                  (-(*pcVar3 == param_3) & 0x10U) +
                                                  (-(*pcVar4 == param_3) & 0x40U)))))))) >>
             (uVar34 << 1)) << (uVar34 << 1);
    if (bVar1 && param_2 != 0) {
      if (uVar35 != 0) goto LAB_00027d9c;
      goto LAB_00027d48;
    }
  }
  uVar34 = ((uVar36 + uVar34 & 0x1f) - 0x20) * -2;
  uVar35 = (uVar35 << (uVar34 & 0x3f)) >> (uVar34 & 0x3f);
LAB_00027d9c:
  uVar34 = (uVar35 & 0xaaaaaaaaaaaaaaaa) >> 1 | (uVar35 & 0x5555555555555555) << 1;
  uVar34 = (uVar34 & 0xcccccccccccccccc) >> 2 | (uVar34 & 0x3333333333333333) << 2;
  uVar34 = (uVar34 & 0xf0f0f0f0f0f0f0f0) >> 4 | (uVar34 & 0xf0f0f0f0f0f0f0f) << 4;
  uVar34 = (uVar34 & 0xff00ff00ff00ff00) >> 8 | (uVar34 & 0xff00ff00ff00ff) << 8;
  uVar34 = (uVar34 & 0xffff0000ffff0000) >> 0x10 | (uVar34 & 0xffff0000ffff) << 0x10;
  uVar34 = uVar34 >> 0x20 | uVar34 << 0x20;
  pcVar2 = (char *)0x0;
  if (uVar34 != 0) {
    pcVar2 = pcVar33 + (((ulong)LZCOUNT(uVar34) >> 1) - 0x20);
  }
  return pcVar2;
}


//==== FUNC FUN_00027dc0 @ 00027dc0

long FUN_00027dc0(ulong *param_1,ulong *param_2,ulong param_3)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  ulong uVar4;
  ulong uVar5;
  
  if ((((ulong)param_1 ^ (ulong)param_2) & 7) != 0) {
    do {
      param_3 = param_3 - 1;
      uVar5 = *param_1;
      uVar2 = *param_2;
      param_1 = (ulong *)((long)param_1 + 1);
      param_2 = (ulong *)((long)param_2 + 1);
    } while (param_3 != 0 && (byte)uVar5 == (byte)uVar2);
    return (ulong)(byte)uVar5 - (ulong)(byte)uVar2;
  }
  uVar5 = (ulong)param_1 & 7;
  if (uVar5 != 0) {
    param_1 = (ulong *)((ulong)param_1 & 0xfffffffffffffff8);
    param_2 = (ulong *)((ulong)param_2 & 0xfffffffffffffff8);
    param_3 = param_3 + uVar5;
    uVar3 = 0xffffffffffffffff >> (uVar5 * -8 & 0x3f);
    uVar2 = *param_1 | uVar3;
    uVar3 = *param_2 | uVar3;
    uVar5 = param_3 + 7 >> 3;
    goto LAB_00027de4;
  }
  uVar5 = param_3 + 7 >> 3;
  do {
    uVar2 = *param_1;
    uVar3 = *param_2;
LAB_00027de4:
    param_2 = param_2 + 1;
    param_1 = param_1 + 1;
    uVar5 = uVar5 - 1;
    uVar4 = uVar2 ^ uVar3;
    uVar1 = uVar4;
    if (uVar5 == 0) {
      uVar1 = 0xffffffffffffffff;
    }
  } while (uVar1 == 0);
  if ((uVar5 == 0) && ((param_3 & 7) != 0)) {
    uVar5 = -1L << ((param_3 & 7) << 3);
    uVar2 = uVar2 & (uVar5 ^ 0xffffffffffffffff);
    uVar3 = uVar3 & (uVar5 ^ 0xffffffffffffffff);
    uVar4 = uVar4 | uVar5;
  }
  uVar5 = (uVar4 & 0xff00ff00ff00ff00) >> 8 | (uVar4 & 0xff00ff00ff00ff) << 8;
  uVar5 = (uVar5 & 0xffff0000ffff0000) >> 0x10 | (uVar5 & 0xffff0000ffff) << 0x10;
  uVar2 = (uVar2 & 0xff00ff00ff00ff00) >> 8 | (uVar2 & 0xff00ff00ff00ff) << 8;
  uVar2 = (uVar2 & 0xffff0000ffff0000) >> 0x10 | (uVar2 & 0xffff0000ffff) << 0x10;
  uVar3 = (uVar3 & 0xff00ff00ff00ff00) >> 8 | (uVar3 & 0xff00ff00ff00ff) << 8;
  uVar3 = (uVar3 & 0xffff0000ffff0000) >> 0x10 | (uVar3 & 0xffff0000ffff) << 0x10;
  uVar5 = LZCOUNT(uVar5 >> 0x20 | uVar5 << 0x20);
  return (((uVar2 >> 0x20 | uVar2 << 0x20) << (uVar5 & 0x3f)) >> 0x38) -
         (((uVar3 >> 0x20 | uVar3 << 0x20) << (uVar5 & 0x3f)) >> 0x38);
}


//==== FUNC FUN_00027ea0 @ 00027ea0

long FUN_00027ea0(uint param_1,undefined4 param_2)

{
  long lVar1;
  int iVar2;
  
  if (DAT_000d7ce8 == 3) {
    iVar2 = 3;
  }
  else {
    FUN_00027fa0();
    iVar2 = DAT_000d7ce8;
  }
  if (((iVar2 == 3) && (DAT_000d7ce0 != (undefined8 *)0x0)) &&
     ((code *)*DAT_000d7ce0 != (code *)0x0)) {
    if (param_1 < DAT_000d7cd8) {
      lVar1 = (*(code *)*DAT_000d7ce0)(param_1,param_2);
      if (lVar1 == 0) {
        FUN_00003660(0x80000000,
                     (byte *)"smem_alloc: SMEM allocation failed! smem_type=%d, buf_size=%d");
        return 0;
      }
      FUN_00003660(0x40,(byte *)
                        "smem_alloc: SMEM allocation success. smem_type=%d, buf_size=%d and offset = 0x%08X."
                  );
      return lVar1;
    }
    FUN_00003660(0x80000000,
                 (byte *)"smem_alloc: Trying to allocate smem item=%d which is >= max item=%d!");
  }
  else {
    FUN_00003660(0x80000000,
                 (byte *)"smem_alloc: SMEM is not initialized state=%d! smem_type=%d, buf_size=%d.")
    ;
  }
  return 0;
}


//==== FUNC FUN_00027fa0 @ 00027fa0

void FUN_00027fa0(void)

{
  ulong uVar1;
  
  if (DAT_000d7ce8 != 3) {
    FUN_00029268();
    DAT_000d7cc8 = FUN_0002922c();
    DAT_000d7cd0 = FUN_0002923c();
    DAT_000d7cc0 = DAT_000d7cc8;
    if (DAT_000d7cc8 == 0) {
      FUN_00003660(0x80000000,(byte *)"SMEM base addr=0x%08X, size=%d memory mapping failed.");
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    DAT_000d7cd8 = FUN_0002924c();
    if (*(int *)(DAT_000d7cc0 + 0xc0) != 1) {
      FUN_00003660(0x80000000,(byte *)"SMEM is not initialized by Boot.");
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    FUN_0002937c();
    DAT_000d7cd4 = *(uint *)(DAT_000d7cc0 + 0x5c);
    if ((DAT_000d7cd4 & 0xffff0000) == 0xb0000) {
      DAT_000d7ce0 = &PTR_FUN_00054ac0;
      FUN_0002875c();
    }
    else {
      DAT_000d7cd4 = 0xc0000;
      DAT_000d7ce0 = &PTR_LAB_00054bf8;
    }
    FUN_00028f20();
    thunk_FUN_00003638();
    DAT_000d7ce8 = 3;
    uVar1 = FUN_00028208(3,DAT_000d7cd4,0xffff0000);
    if ((uVar1 & 0xff) == 0) {
      FUN_00003660(0x80000000,(byte *)"smem_init: major version (%d) does not match all procs!");
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  return;
}


//==== FUNC FUN_00028108 @ 00028108

long FUN_00028108(uint param_1,undefined8 param_2)

{
  long lVar1;
  char *pcVar2;
  int iVar3;
  
  if (DAT_000d7ce8 == 3) {
    iVar3 = 3;
  }
  else {
    FUN_00027fa0();
    iVar3 = DAT_000d7ce8;
  }
  if (((iVar3 == 3) && (DAT_000d7ce0 != 0)) && (*(code **)(DAT_000d7ce0 + 8) != (code *)0x0)) {
    if (param_1 < DAT_000d7cd8) {
      lVar1 = (**(code **)(DAT_000d7ce0 + 8))(param_1,param_2);
      if (lVar1 == 0) {
        FUN_00003660(0x80000000,(byte *)"smem_get_addr: SMEM get addr failed! smem_type=%d");
        return 0;
      }
      FUN_00003660(0x40,(byte *)
                        "smem_get_addr: SMEM get addr success. smem_type=%d, buf_size=%d and offset = 0x%08X."
                  );
      return lVar1;
    }
    pcVar2 = "smem_get_addr: Trying to get addr smem item=%d which is >= max item=%d!";
  }
  else {
    pcVar2 = "smem_get_addr: SMEM is not initialized state=%d! smem_type=%d.";
  }
  FUN_00003660(0x80000000,(byte *)pcVar2);
  return 0;
}


//==== FUNC FUN_00028208 @ 00028208

undefined8 FUN_00028208(uint param_1,uint param_2,uint param_3)

{
  long lVar1;
  uint uVar2;
  long lVar3;
  undefined8 uVar4;
  ulong uVar5;
  
  if (param_1 == 3) {
    lVar3 = DAT_000d7cc0 + 0x40;
  }
  else {
    if (0x18 < param_1 - 0x6b) {
      return 0;
    }
    lVar3 = FUN_00027ea0(param_1,0x80);
    if (lVar3 == 0) {
      FUN_00003660(0x80000000,(byte *)"smem_version_set: Unable to allocate version array: type %d."
                  );
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
  }
  *(uint *)(lVar3 + 0x1c) = *(uint *)(lVar3 + 0x1c) | param_3 & param_2;
  thunk_FUN_00003638();
  uVar5 = 0;
  uVar4 = 1;
  while ((uint)uVar5 < 0x20) {
    lVar1 = uVar5 * 4;
    uVar5 = (ulong)((uint)uVar5 + 1);
    uVar2 = *(uint *)(lVar3 + lVar1) & param_3;
    if (uVar2 != 0 && uVar2 != (param_3 & param_2)) {
      uVar4 = 0;
      uVar5 = 0x21;
    }
  }
  return uVar4;
}


//==== FUNC thunk_FUN_00003638 @ 000282f0

void thunk_FUN_00003638(void)

{
  DataMemoryBarrier(3,3);
  return;
}


//==== FUNC FUN_000282f4 @ 000282f4

long FUN_000282f4(uint param_1,int param_2)

{
  uint *puVar1;
  undefined4 *puVar2;
  uint uVar3;
  uint uVar4;
  long lVar5;
  ulong uVar6;
  
  if (param_1 < 9) {
    lVar5 = FUN_0002863c(param_1,param_2);
    return lVar5;
  }
  if (param_1 < 0x1f2) {
    uVar3 = param_2 + 7U & 0xfffffff8;
    FUN_00029380();
    uVar6 = (ulong)param_1;
    if (*(int *)(DAT_000d0ae8 + uVar6 * 0x10) == 1) {
      lVar5 = DAT_000d0ae8 + uVar6 * 0x10;
      if ((uVar3 == *(uint *)(lVar5 + 8)) && (*(uint *)(lVar5 + 0xc) < 4)) {
        lVar5 = DAT_000d7cc0 + (ulong)*(uint *)(lVar5 + 4);
      }
      else {
        lVar5 = 0;
      }
    }
    else {
      puVar1 = (uint *)(DAT_000d0ae0 + 8);
      if (*puVar1 < uVar3) {
        lVar5 = 0;
      }
      else {
        uVar4 = *(uint *)(DAT_000d0ae0 + 4);
        *(uint *)(DAT_000d0ae0 + 4) = uVar4 + uVar3;
        *(uint *)(DAT_000d0ae0 + 8) = *puVar1 - uVar3;
        *(uint *)(DAT_000d0ae8 + uVar6 * 0x10 + 4) = uVar4;
        puVar2 = (undefined4 *)(DAT_000d0ae8 + uVar6 * 0x10);
        puVar2[2] = uVar3;
        *puVar2 = 1;
        lVar5 = DAT_000d7cc0 + (ulong)uVar4;
      }
      thunk_FUN_00003638();
    }
    FUN_00029384();
  }
  else {
    lVar5 = 0;
  }
  return lVar5;
}


//==== FUNC FUN_0002840c @ 0002840c

long FUN_0002840c(uint param_1,uint *param_2)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  ulong uVar4;
  uint *puVar5;
  
  if (param_1 < 9) {
    uVar2 = FUN_000286d8(param_1);
    *param_2 = uVar2;
    lVar3 = FUN_0002863c(param_1,uVar2);
    return lVar3;
  }
  if (0x1f1 < param_1) {
    FUN_00003660(0x80000000,(byte *)"Invalid SMEM memory type, %d, requested.");
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  FUN_00029380();
  uVar4 = (ulong)param_1;
  if (*(int *)(DAT_000d0ae8 + uVar4 * 0x10) == 1) {
    uVar2 = *(uint *)(DAT_000d0ae8 + uVar4 * 0x10 + 8);
    *param_2 = uVar2;
    lVar3 = DAT_000d0ae8 + uVar4 * 0x10;
    puVar5 = (uint *)(lVar3 + 0xc);
    if (*puVar5 < 4) {
      uVar1 = *(uint *)(lVar3 + 4);
      lVar3 = DAT_000d7cc0 + (ulong)uVar1;
      if (((lVar3 == 0) || (*puVar5 != 0)) ||
         (uVar1 < DAT_000d7cd0 && lVar3 + (ulong)uVar2 < DAT_000d7cc0 + (ulong)DAT_000d7cd0))
      goto LAB_000284d8;
    }
  }
  lVar3 = 0;
  *param_2 = 0;
LAB_000284d8:
  FUN_00029384();
  return lVar3;
}


//==== FUNC FUN_00028530 @ 00028530

undefined4 FUN_00028530(uint *param_1)

{
  uint uVar1;
  undefined4 uVar2;
  long lVar3;
  
  uVar1 = *param_1;
  if ((uVar1 == 0xffff || uVar1 < 9) || uVar1 == 9) {
    if ((uVar1 != 0xffff) && (uVar1 != 0)) {
      uVar2 = FUN_00028940(param_1);
      return uVar2;
    }
    uVar1 = param_1[2] + 7 & 0xfffffff8;
    lVar3 = FUN_000282f4(param_1[1],uVar1);
    if (lVar3 == 0) {
      uVar2 = 0xffffffff;
    }
    else {
      uVar2 = 0;
      *(long *)(param_1 + 4) = lVar3;
      param_1[2] = uVar1;
    }
  }
  else {
    uVar2 = 0xfffffffe;
  }
  return uVar2;
}


//==== FUNC FUN_0002863c @ 0002863c

long FUN_0002863c(int param_1,int param_2)

{
  long lVar1;
  int *piVar2;
  uint uVar3;
  int iVar4;
  int *piVar5;
  
  lVar1 = DAT_000d7cc0;
  if (param_1 == 4) {
    lVar1 = DAT_000d7cc0 + 0x20d0;
    if (param_2 != 8) {
      lVar1 = 0;
    }
    return lVar1;
  }
  iVar4 = 0;
  piVar2 = &DAT_00054a70;
  do {
    piVar5 = piVar2;
    if (iVar4 == 9) {
      if (piVar5[-1] != param_1) {
        return 0;
      }
      break;
    }
    iVar4 = iVar4 + 1;
    piVar2 = piVar5 + 2;
  } while (piVar5[-1] != param_1);
  if (*piVar5 == param_2) {
    uVar3 = FUN_00028800(param_1);
    return lVar1 + (ulong)uVar3;
  }
  return 0;
}


//==== FUNC FUN_000286d8 @ 000286d8

undefined4 FUN_000286d8(int param_1)

{
  undefined4 *puVar1;
  uint uVar2;
  
  puVar1 = &DAT_00054a70;
  for (uVar2 = 0; uVar2 < 9; uVar2 = uVar2 + 1) {
    if (puVar1[-1] == param_1) goto LAB_00028750;
    puVar1 = puVar1 + 2;
  }
  if (uVar2 == 9) {
    FUN_00003660(0x80000000,
                 (byte *)
                 "Assertion smem_legacy_info.smem_buf_data_tbl[buf_tbl_idx].tag != SMEM_INVALID failed"
                );
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
LAB_00028750:
  return *puVar1;
}


//==== FUNC thunk_FUN_00003638 @ 00028758

void thunk_FUN_00003638(void)

{
  DataMemoryBarrier(3,3);
  return;
}


//==== FUNC FUN_0002875c @ 0002875c

void FUN_0002875c(void)

{
  long lVar1;
  uint uVar2;
  
  lVar1 = DAT_000d7cc0;
  uVar2 = FUN_00028800(1);
  DAT_000d0ae0 = lVar1 + (ulong)uVar2;
  if (*(int *)(lVar1 + (ulong)uVar2) == 1) {
    FUN_00028800(8);
    FUN_000286d8(8);
    lVar1 = DAT_000d7cc0;
    uVar2 = FUN_00028800(2);
    DAT_000d0ae8 = lVar1 + (ulong)uVar2;
    return;
  }
  FUN_00003660(0x80000000,(byte *)"Can\'t initialize heap info");
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_00028800 @ 00028800

int FUN_00028800(int param_1)

{
  int iVar1;
  int iVar2;
  int *piVar3;
  
  iVar1 = 0;
  piVar3 = &DAT_00054a70;
  for (iVar2 = 0; iVar2 != 9; iVar2 = iVar2 + 1) {
    if (piVar3[-1] == param_1) {
      return iVar1;
    }
    iVar1 = *piVar3 + iVar1;
    piVar3 = piVar3 + 2;
  }
  if (piVar3[-1] == param_1) {
    return iVar1;
  }
  FUN_00003660(0x80000000,(byte *)"Invalid memory type %d");
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC FUN_000288ec @ 000288ec

undefined8 FUN_000288ec(undefined4 param_1,undefined4 *param_2)

{
  undefined8 uVar1;
  uint local_40;
  undefined4 local_3c;
  undefined4 local_38;
  undefined8 local_30;
  undefined4 local_28;
  
  local_38 = 0;
  local_30 = 0;
  local_28 = 0;
  local_40 = 0xffff;
  local_3c = param_1;
  uVar1 = FUN_00028ba0(&local_40);
  *param_2 = local_38;
  if ((int)uVar1 != 0) {
    local_30 = 0;
  }
  return local_30;
}


//==== FUNC FUN_00028940 @ 00028940

undefined4 FUN_00028940(uint *param_1)

{
  int iVar1;
  undefined2 *puVar2;
  long *plVar3;
  uint uVar4;
  uint uVar5;
  short sVar6;
  undefined8 uVar7;
  undefined4 uVar8;
  long lVar9;
  ulong uVar10;
  ulong uVar11;
  uint uVar12;
  uint uVar13;
  
  uVar4 = *param_1;
  if (((uVar4 == 0xffff || uVar4 < 9) || uVar4 == 9) && (param_1[1] < (uint)DAT_000d7cd8)) {
    uVar5 = param_1[2];
    if (uVar5 - 1 < DAT_000d7cd0) {
      plVar3 = (long *)&DAT_000d7cf0;
      if (uVar4 != 0xffff) {
        plVar3 = (long *)(&DAT_000d7cf0 + (ulong)uVar4 * 0x30);
      }
      if ((int)plVar3[1] == 0) {
        param_1[4] = 0;
        param_1[5] = 0;
        return 0xfffffffd;
      }
      uVar4 = uVar5 + 7 & 0xfffffff8;
      if ((plVar3 == (long *)0x0) || (-1 < (int)param_1[6])) {
        uVar12 = uVar4 + 0x10;
        uVar13 = uVar4;
      }
      else {
        uVar12 = *(uint *)((long)plVar3 + 0xc);
        uVar11 = (ulong)uVar12;
        uVar13 = 0;
        if (uVar12 != 0) {
          uVar13 = ((uVar5 - 1) + uVar12) / uVar12;
        }
        iVar1 = 0;
        if (uVar11 != 0) {
          iVar1 = (int)((uVar11 + 0xf) / uVar11);
        }
        uVar13 = uVar13 * uVar12;
        uVar12 = uVar13 + iVar1 * uVar12;
      }
      FUN_00029380();
      uVar7 = FUN_00028ba0(param_1);
      if ((int)uVar7 == 0) {
        FUN_00029384();
        uVar8 = 0;
        if (param_1[2] != uVar4) {
          uVar8 = 0xfffffffa;
        }
        return uVar8;
      }
      sVar6 = (short)uVar13 - (short)uVar5;
      if ((int)param_1[6] < 0) {
        uVar5 = *(uint *)((long)plVar3 + 0x14);
        if (uVar5 - (int)plVar3[3] < uVar12) goto LAB_00028ae0;
        lVar9 = *plVar3;
        uVar10 = (ulong)*(uint *)((long)plVar3 + 0xc);
        param_1[2] = uVar4;
        lVar9 = lVar9 + (ulong)uVar5;
        uVar11 = 0;
        if (uVar10 != 0) {
          uVar11 = (uVar10 + 0xf) / uVar10;
        }
        *(ulong *)(param_1 + 4) = lVar9 - (ulong)uVar12;
        puVar2 = (undefined2 *)(((uVar10 + 0xf) - uVar11 * uVar10) + lVar9 + (-0xf - uVar10));
        FUN_00028d58((int *)plVar3,*(int *)((long)plVar3 + 0x14) - uVar12);
        *puVar2 = 0xa5a5;
        uVar4 = param_1[1];
        *(uint *)(puVar2 + 2) = uVar13;
        puVar2[4] = sVar6;
        puVar2[1] = (short)uVar4;
        uVar11 = (ulong)*(uint *)((long)plVar3 + 0xc);
        sVar6 = 0;
        if (uVar11 != 0) {
          sVar6 = (short)((uVar11 + 0xf) / uVar11);
        }
        puVar2[5] = sVar6 * (short)*(uint *)((long)plVar3 + 0xc) + -0x10;
        iVar1 = *(int *)((long)plVar3 + 0x14) - uVar12;
        *(int *)((long)plVar3 + 0x14) = iVar1;
        *(int *)(*plVar3 + 0x10) = iVar1;
        *(int *)((long)plVar3 + 0x24) = *(int *)((long)plVar3 + 0x24) + 1;
      }
      else {
        uVar5 = *(uint *)(plVar3 + 2);
        if (*(int *)((long)plVar3 + 0x1c) - uVar5 < uVar12) {
LAB_00028ae0:
          FUN_00029384();
          return 0xfffffffd;
        }
        lVar9 = *plVar3;
        param_1[2] = uVar4;
        puVar2 = (undefined2 *)(lVar9 + (ulong)uVar5);
        *(undefined2 **)(param_1 + 4) = puVar2 + 8;
        FUN_00028d9c((int *)plVar3,(int)plVar3[2] + uVar12);
        *puVar2 = 0xa5a5;
        uVar4 = param_1[1];
        *(uint *)(puVar2 + 2) = uVar13;
        puVar2[4] = sVar6;
        puVar2[5] = 0;
        puVar2[1] = (short)uVar4;
        iVar1 = (int)plVar3[2] + uVar12;
        *(int *)(plVar3 + 2) = iVar1;
        *(int *)(*plVar3 + 0xc) = iVar1;
        *(int *)(plVar3 + 4) = (int)plVar3[4] + 1;
      }
      thunk_FUN_00003638();
      FUN_00029384();
      return 0;
    }
  }
  return 0xfffffffe;
}


//==== FUNC FUN_00028ba0 @ 00028ba0

undefined8 FUN_00028ba0(uint *param_1)

{
  ulong *puVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  ulong uVar6;
  undefined8 uVar7;
  ulong uVar8;
  ulong uVar9;
  uint local_3c;
  long local_38;
  
  uVar2 = *param_1;
  if ((uVar2 == 0xffff || uVar2 < 9) || uVar2 == 9) {
    puVar1 = (ulong *)&DAT_000d7cf0;
    if (uVar2 != 0xffff) {
      puVar1 = (ulong *)(&DAT_000d7cf0 + (ulong)uVar2 * 0x30);
    }
    if ((int)puVar1[1] == 0) {
      uVar7 = 0xfffffffc;
      param_1[4] = 0;
      param_1[5] = 0;
    }
    else {
      FUN_00029380();
      uVar2 = *(uint *)(*puVar1 + 0x10);
      *(uint *)((long)puVar1 + 0x14) = uVar2;
      uVar3 = *(uint *)(*puVar1 + 0xc);
      *(uint *)(puVar1 + 2) = uVar3;
      if ((uVar3 <= uVar2) && (!((uint)puVar1[1] < uVar3 || (uint)puVar1[1] < uVar2))) {
        FUN_00028d9c((int *)puVar1,uVar3);
        uVar9 = *puVar1;
        uVar6 = puVar1[2];
        local_3c = (int)puVar1[1] - 0x20;
        local_38 = (uVar9 & 0xffffffff) + 0x20;
        do {
          if ((uint)((int)uVar6 + (int)uVar9) <= (uint)local_38) {
            FUN_00028d58((int *)puVar1,*(uint *)((long)puVar1 + 0x14));
            uVar6 = (ulong)*(uint *)((long)puVar1 + 0xc);
            iVar4 = *(int *)((long)puVar1 + 0x14);
            iVar5 = 0;
            if (uVar6 != 0) {
              iVar5 = (int)((uVar6 + 0xf) / uVar6);
            }
            uVar6 = *puVar1;
            uVar2 = iVar5 * *(uint *)((long)puVar1 + 0xc) + 0xfff0;
            local_38 = (ulong)(((int)puVar1[1] + (int)uVar6) - (uVar2 & 0xffff)) - 0x10;
            goto LAB_00028d20;
          }
          uVar8 = FUN_00028ddc((long)puVar1,(long)param_1,&local_38,0,&local_3c,'\0');
        } while ((uVar8 & 0xff) == 0);
        goto LAB_00028d38;
      }
      FUN_00029384();
      FUN_00003660(0x80000000,(byte *)"Invalid SMEM heap pointers. Uncached: 0x%X, cached: 0x%X");
      uVar7 = 0xfffffffd;
    }
  }
  else {
    uVar7 = 0xfffffffe;
  }
LAB_00028d44:
  return uVar7;
  while (uVar9 = FUN_00028ddc((long)puVar1,(long)param_1,&local_38,uVar2,&local_3c,'\x01'),
        (uVar9 & 0xff) == 0) {
LAB_00028d20:
    if ((uint)local_38 < (uint)(iVar4 + (int)uVar6)) {
      FUN_00029384();
      uVar7 = 0xfffffffc;
      goto LAB_00028d44;
    }
  }
LAB_00028d38:
  FUN_00029384();
  return 0;
}


//==== FUNC FUN_00028d58 @ 00028d58

void FUN_00028d58(int *param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = param_1[7];
  if (param_2 < uVar1) {
    param_1[7] = uVar1 - ((0xfff - param_2) + uVar1 +
                          ((*param_1 - (int)DAT_000d7cc0) + param_2 & 0xfff) & 0xfffff000);
  }
  return;
}


//==== FUNC FUN_00028d9c @ 00028d9c

void FUN_00028d9c(int *param_1,uint param_2)

{
  uint uVar1;
  
  uVar1 = param_1[6];
  if (uVar1 < param_2) {
    param_1[6] = (((param_2 + 0xfff) - uVar1) + (uVar1 + (*param_1 - (int)DAT_000d7cc0) & 0xfff) &
                 0xfffff000) + uVar1;
  }
  return;
}


//==== FUNC FUN_00028ddc @ 00028ddc

undefined8
FUN_00028ddc(long param_1,long param_2,long *param_3,uint param_4,uint *param_5,char param_6)

{
  uint uVar1;
  ulong uVar2;
  uint uVar3;
  ushort uVar4;
  undefined8 uVar5;
  char *pcVar6;
  short *psVar7;
  
  psVar7 = (short *)*param_3;
  if (*psVar7 == -0x5a5b) {
    uVar3 = *(uint *)(psVar7 + 2);
    uVar4 = psVar7[1];
    if (*(uint *)(param_1 + 8) < uVar3) {
      pcVar6 = "Invalid SMEM item size:%d, Partition size:%d smem_type:0x%04X.";
    }
    else {
      uVar1 = uVar3 + (param_4 & 0xffff) + 0x10;
      if (*param_5 < uVar1) {
        pcVar6 = "Invalid SMEM item size. Total size: %d, remaining: %d";
        goto LAB_00028e40;
      }
      *param_5 = *param_5 - uVar1;
      if (*(uint *)(param_2 + 4) != (uint)uVar4) {
        uVar5 = 0;
LAB_00028f04:
        uVar2 = -(ulong)uVar1;
        if (param_6 == '\0') {
          uVar2 = (ulong)uVar1;
        }
        *param_3 = *param_3 + uVar2;
        return uVar5;
      }
      if (param_6 == '\0') {
        *(long *)(param_2 + 0x10) = *param_3 + 0x10;
        *(uint *)(param_2 + 0x18) = *(uint *)(param_2 + 0x18) & 0x7fffffff;
      }
      else {
        *(ulong *)(param_2 + 0x10) = *param_3 - (ulong)uVar3;
        *(uint *)(param_2 + 0x18) = *(uint *)(param_2 + 0x18) | 0x80000000;
      }
      if (*(ushort *)(*param_3 + 8) <= uVar3) {
        uVar5 = 1;
        *(uint *)(param_2 + 8) = (uVar3 + 7) - (uint)*(ushort *)(*param_3 + 8) & 0xfffffff8;
        goto LAB_00028f04;
      }
      pcVar6 = "Invalid padding data size:%d, size_item:%d smem_type:0x%04X.";
    }
    FUN_00003660(0x80000000,(byte *)pcVar6);
  }
  else {
    pcVar6 = "Invalid SMEM canary 0x%X at location 0x%X";
LAB_00028e40:
    FUN_00003660(0x80000000,(byte *)pcVar6);
  }
  return 0;
}


//==== FUNC FUN_00028f20 @ 00028f20

void FUN_00028f20(void)

{
  long lVar1;
  int *piVar2;
  int iVar3;
  uint uVar4;
  ushort uVar5;
  uint uVar6;
  long lVar7;
  undefined8 uVar8;
  uint uVar9;
  uint uVar10;
  long lVar11;
  uint *puVar12;
  undefined4 *puVar13;
  long lVar14;
  ulong uVar15;
  uint local_80 [8];
  
  puVar13 = &DAT_000d7cf8;
  for (lVar11 = 0; lVar7 = DAT_000d7cc0, lVar11 != 10; lVar11 = lVar11 + 1) {
    *puVar13 = 0;
    puVar13 = puVar13 + 0xc;
  }
  lVar11 = DAT_000d7cc0 + (ulong)DAT_000d7cd0;
  if (*(int *)(lVar11 + -0x1000) == 0x434f5424) {
    if (*(int *)(lVar11 + -0xffc) != 1) {
      FUN_00003660(0x80000000,(byte *)"Assertion SMEM_READ_SMEM_4(&toc->version) == 1 failed");
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar9 = *(uint *)(lVar11 + -0xff8);
    if (0x14 < uVar9) {
      FUN_00003660(0x80000000,
                   (byte *)
                   "Assertion SMEM_READ_SMEM_4(&toc->num_entries) <= SMEM_MAX_PARTITIONS failed");
      FUN_00003764();
      do {
                    /* WARNING: Do nothing block with infinite loop */
      } while( true );
    }
    uVar6 = DAT_000d7cd0 - 0x1000;
    lVar1 = lVar11 + -0xfe0;
    for (uVar15 = 0; (uint)uVar15 < uVar9; uVar15 = (ulong)((uint)uVar15 + 1)) {
      lVar14 = lVar1 + uVar15 * 0x30;
      uVar5 = *(ushort *)(lVar14 + 0xc);
      uVar9 = (uint)uVar5;
      uVar10 = (uint)*(ushort *)(lVar14 + 0xe);
      if (uVar9 == 0xfffe && uVar10 == 0xfffe) {
        uVar10 = 0;
LAB_00028ffc:
        if ((uVar10 != 0xffff) && (iVar3 = *(int *)(lVar1 + uVar15 * 0x30 + 4), iVar3 != 0)) {
          puVar12 = (uint *)(lVar1 + uVar15 * 0x30);
          uVar9 = *puVar12;
          piVar2 = (int *)(lVar7 + (ulong)uVar9);
          if (((ulong)piVar2 & 0xfff) != 0) {
            FUN_00003660(0x80000000,
                         (byte *)"Assertion ((unsigned int)hdr & SMEM_PAGE_ALIGN_MASK) == 0 failed")
            ;
            FUN_00003764();
            do {
                    /* WARNING: Do nothing block with infinite loop */
            } while( true );
          }
          if (*piVar2 != 0x54525024) {
            FUN_00003660(0x80000000,
                         (byte *)"Assertion hdr->identifier == SMEM_PARTITION_HEADER_ID failed");
            FUN_00003764();
            do {
                    /* WARNING: Do nothing block with infinite loop */
            } while( true );
          }
          if (uVar9 == 0) {
            FUN_00003660(0x80000000,(byte *)"Assertion partition_offset > 0 failed");
            FUN_00003764();
            do {
                    /* WARNING: Do nothing block with infinite loop */
            } while( true );
          }
          if (uVar6 <= uVar9) {
            FUN_00003660(0x80000000,
                         (byte *)"Assertion partition_offset < smem_size - SMEM_TOC_SIZE failed");
            FUN_00003764();
            do {
                    /* WARNING: Do nothing block with infinite loop */
            } while( true );
          }
          if (piVar2[2] == iVar3) {
            lVar14 = (ulong)uVar10 * 0x30;
            uVar4 = puVar12[4];
            *(int **)(&DAT_000d7cf0 + lVar14) = piVar2;
            (&DAT_000d7cf8)[(ulong)uVar10 * 0xc] = iVar3;
            *(uint *)(&DAT_000d7cfc + lVar14) = uVar4;
            *(uint *)(&DAT_000d7d08 + lVar14) = (uVar9 & 0xfff) + 0x101f & 0x3000;
            *(int *)(&DAT_000d7d0c + lVar14) = iVar3;
            *(undefined4 *)(&DAT_000d7d00 + lVar14) = 0x20;
            *(int *)(&DAT_000d7d04 + lVar14) = iVar3;
            FUN_000141f0(&DAT_000d7d10 + lVar14,0,0x10);
            local_80[1] = 0;
            local_80[0] = uVar10;
            uVar8 = FUN_00028ba0(local_80);
            if (((int)uVar8 != -4) && ((int)uVar8 != 0)) {
              FUN_00003660(0x80000000,(byte *)"SMEM Partition %d init failed with status 0x%x");
              FUN_00003764();
              do {
                    /* WARNING: Do nothing block with infinite loop */
              } while( true );
            }
          }
          else {
            FUN_00003660(0x80000000,
                         (byte *)
                         "Invalid partition size(%d). Actual partition size:%d,host0:0x%04X, host1:0x%04X."
                        );
          }
        }
      }
      else {
        if (uVar10 != 0) {
          uVar9 = 0xffff;
        }
        if (uVar5 != 0) {
          uVar10 = uVar9;
        }
        if (uVar10 < 10) goto LAB_00028ffc;
      }
      uVar9 = *(uint *)(lVar11 + -0xff8);
    }
  }
  return;
}


//==== FUNC FUN_0002922c @ 0002922c

undefined8 FUN_0002922c(void)

{
  return DAT_000d7ed8;
}


//==== FUNC FUN_0002923c @ 0002923c

undefined4 FUN_0002923c(void)

{
  return DAT_000d7ed0._4_4_;
}


//==== FUNC FUN_0002924c @ 0002924c

short FUN_0002924c(void)

{
  short sVar1;
  
  sVar1 = (short)DAT_000d7ee0;
  if ((short)DAT_000d7ee0 == 0) {
    sVar1 = 0x1f2;
  }
  return sVar1;
}


//==== FUNC FUN_00029268 @ 00029268

void FUN_00029268(void)

{
  undefined8 *puVar1;
  int iVar2;
  long lVar3;
  ulong *puVar4;
  int *piVar5;
  
  iVar2 = DAT_00054fe8;
  puVar4 = &DAT_000d7ee8;
  piVar5 = &DAT_00054fec;
  for (lVar3 = 0; lVar3 != 8; lVar3 = lVar3 + 1) {
    *puVar4 = (ulong)(uint)(*piVar5 + iVar2);
    puVar4 = puVar4 + 1;
    piVar5 = piVar5 + 1;
  }
  DAT_000d7f28 = (undefined4 *)(ulong)(uint)(DAT_0005500c + iVar2);
  DAT_000d7f30 = (undefined4 *)(ulong)(uint)(DAT_00055010 + iVar2);
  puVar1 = (undefined8 *)CONCAT44(*DAT_000d7f30,*DAT_000d7f28);
  if (puVar1 == (undefined8 *)0x0) {
    FUN_00003660(0x80000000,(byte *)"SMEM Target info addr=0x%08X memory mapping failed.");
    FUN_00003764();
    do {
                    /* WARNING: Do nothing block with infinite loop */
    } while( true );
  }
  DAT_000d7ed0 = *puVar1;
  DAT_000d7ee0 = puVar1[2];
  DAT_000d7ed8 = puVar1[1];
  if ((int)DAT_000d7ed0 == 0x49494953) {
    return;
  }
  FUN_00003660(0x80000000,(byte *)"SMEM Target info is not present.");
  FUN_00003764();
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


//==== FUNC thunk_FUN_00003638 @ 00029378

void thunk_FUN_00003638(void)

{
  DataMemoryBarrier(3,3);
  return;
}


//==== FUNC FUN_0002937c @ 0002937c

void FUN_0002937c(void)

{
  return;
}


//==== FUNC FUN_00029380 @ 00029380

void FUN_00029380(void)

{
  return;
}


//==== FUNC FUN_00029384 @ 00029384

void FUN_00029384(void)

{
  return;
}


