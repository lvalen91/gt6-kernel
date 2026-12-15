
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


