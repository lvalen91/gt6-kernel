// ==== FUNC __on_dlclose @ 00101000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00103000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00101010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC CameraSensorDevice_Open_pr2000 @ 00101020 (fileoff-ish base 00100000)

void CameraSensorDevice_Open_pr2000(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  code *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = pr2000_sensor_open_lib;
  ais_log(0,4,"%s:%d %s %s\n","CameraSensorDevice_Open_pr2000",0x386,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x20),"CameraSensorDevice_Open_pr2000");
  CameraSensorDevice_Open(param_1,param_2,&local_40);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC pr2000_sensor_open_lib @ 001010c4 (fileoff-ish base 00100000)

void * pr2000_sensor_open_lib(undefined8 param_1,undefined4 *param_2)

{
  void *__dest;
  
  __dest = calloc(1,0x18750);
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_open_lib",0x198,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_open_lib");
  if (__dest != (void *)0x0) {
    DAT_001076f0 = *param_2;
    memcpy(__dest,&DAT_001045e0,0x18700);
    *(undefined8 *)((long)__dest + 0x18740) = param_1;
    *(undefined4 *)((long)__dest + 0x18748) = 1;
    CameraCreateMutex((long)__dest + 0x18738);
  }
  return __dest;
}


// ==== FUNC pr2000_sensor_close_lib @ 00101188 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_close_lib(void *param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_close_lib",0x1b1,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_close_lib");
  CameraDestroyMutex(*(undefined8 *)((long)param_1 + 0x18738));
  free(param_1);
  return 0;
}


// ==== FUNC pr2000_sensor_set_platform_func_table @ 001011f8 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_set_platform_func_table(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_set_platform_func_table",0x2c3,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),
          "pr2000_sensor_set_platform_func_table");
  uVar6 = param_2[2];
  uVar3 = param_2[5];
  uVar2 = param_2[4];
  uVar1 = param_2[6];
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(undefined8 *)(param_1 + 0x18718) = param_2[3];
  *(undefined8 *)(param_1 + 0x18710) = uVar6;
  *(undefined8 *)(param_1 + 0x18728) = uVar3;
  *(undefined8 *)(param_1 + 0x18720) = uVar2;
  *(undefined8 *)(param_1 + 0x18730) = uVar1;
  *(undefined8 *)(param_1 + 0x18708) = uVar5;
  *(undefined8 *)(param_1 + 0x18700) = uVar4;
  return 0;
}


// ==== FUNC pr2000_sensor_power_suspend @ 00101274 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_power_suspend(void)

{
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_power_suspend",0x1bd,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_power_suspend");
  return 0;
}


// ==== FUNC pr2000_sensor_power_resume @ 001012c0 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_power_resume(void)

{
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_power_resume",0x1c6,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_power_resume");
  return 0;
}


// ==== FUNC pr2000_sensor_detect_device @ 0010130c (fileoff-ish base 00100000)

ulong pr2000_sensor_detect_device(long param_1)

{
  ushort uVar1;
  long lVar2;
  undefined *puVar3;
  ulong uVar4;
  undefined8 *local_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 local_50;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00103208;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  uVar1 = *(ushort *)(param_1 + 0x3126);
  local_50 = 0;
  local_60 = 0;
  uStack_58 = 0;
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_detect_device",0x1d7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_detect_device");
  local_68 = &local_50;
  local_60 = CONCAT62(local_60._2_6_,1);
  local_60 = CONCAT44(*(undefined4 *)(param_1 + 0x311c),(undefined4)local_60);
  uStack_58 = CONCAT44(uStack_58._4_4_,2);
  local_50 = CONCAT62(local_50._2_6_,*(undefined2 *)(param_1 + 0x3124));
  uVar4 = (**(code **)(param_1 + 0x18710))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_68)
  ;
  if ((int)uVar4 == 0) {
    ais_log(uVar4,4,"%s:%d %s Read id = 0x%x, Expect id = 0x%x\n","pr2000_sensor_detect_device",
            0x1ef,*(undefined8 *)(puVar3 + 0x20),local_50._2_2_,uVar1);
    if ((uint)local_50._2_2_ == (uint)uVar1) {
      printf("yezhe111 2 Read id = 0x%x, Expect id = 0x%x\n",(uint)local_50._2_2_,(uint)uVar1);
      ais_log(0,3,"%s:%d %s %s OK, rc = %d\n","pr2000_sensor_detect_device",0x1fb,
              *(undefined8 *)(puVar3 + 0x18),"pr2000_sensor_detect_device",0);
      uVar4 = 0;
    }
    else {
      ais_log(0,3,"%s:%d %s detect error, read chip id = 0x%x, expect = 0x%x\n",
              "pr2000_sensor_detect_device",500,*(undefined8 *)(puVar3 + 0x18),local_50._2_2_,
              (uint)uVar1);
      uVar4 = 0xffffffff;
    }
  }
  else {
    uVar4 = uVar4 & 0xffffffff;
    ais_log(0,3,"%s:%d %s %s read chip id error %d\n","pr2000_sensor_detect_device",0x1ea,
            *(undefined8 *)(puVar3 + 0x18),"pr2000_sensor_detect_device",uVar4);
  }
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC pr2000_sensor_detect_device_channels @ 001014d0 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_detect_device_channels(long param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_detect_device_channels",0x205,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),
          "pr2000_sensor_detect_device_channels");
  *(uint *)(param_1 + 0x186f4) = *(uint *)(param_1 + 0x186f4) | 1;
  return 0;
}


// ==== FUNC pr2000_sensor_init_setting @ 0010153c (fileoff-ish base 00100000)

int pr2000_sensor_init_setting(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_70;
  undefined2 local_68;
  undefined2 uStack_66;
  undefined4 uStack_64;
  undefined4 uStack_60;
  undefined4 uStack_5c;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00103208;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68 = 0;
  uStack_66 = 0;
  uStack_64 = 0;
  uStack_60 = 0;
  uStack_5c = 0;
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_init_setting",0x214,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_init_setting");
  local_70 = &DAT_0011cce0;
  local_68 = 1;
  uStack_64 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_60 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s\n","pr2000_sensor_init_setting",0x21b,
          *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_init_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_70)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","pr2000_sensor_init_setting",0x223,
            *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_init_setting",iVar3);
  }
  ais_log(0,3,"%s:%d %s simon ais %s pr2000_res_reg_array start\n","pr2000_sensor_init_setting",
          0x226,*(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_init_setting");
  local_70 = &DAT_0011cce8;
  local_68 = 1;
  uStack_64 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_60 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s pr2000_res_reg_array start\n","pr2000_sensor_init_setting",
          0x22d,*(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_init_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_70)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","pr2000_sensor_init_setting",0x234,
            *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_init_setting",iVar3);
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC pr2000_sensor_set_channel_mode @ 0010171c (fileoff-ish base 00100000)

undefined8 pr2000_sensor_set_channel_mode(void)

{
  return 0;
}


// ==== FUNC pr2000_sensor_start_stream @ 00101728 (fileoff-ish base 00100000)

int pr2000_sensor_start_stream(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_68;
  undefined2 local_60;
  undefined2 uStack_5e;
  undefined4 uStack_5c;
  undefined4 local_58;
  undefined4 uStack_54;
  undefined4 local_4c;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00103208;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_4c = 0;
  local_68 = (undefined *)0x0;
  local_60 = 0;
  uStack_5e = 0;
  uStack_5c = 0;
  local_58 = 0;
  uStack_54 = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","pr2000_sensor_start_stream",0x24c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_start_stream",
          *(undefined4 *)(param_1 + 0x18748));
  iVar3 = 0;
  if (*(int *)(param_1 + 0x18748) == 2) goto LAB_0010190c;
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  pr2000_sensor_read_setting(&local_4c);
  DAT_0011ccf0 = local_4c;
  *(undefined4 *)(param_1 + 0x18748) = 2;
  switch(local_4c) {
  case 1:
    local_68 = &DAT_001042a0;
    break;
  case 2:
    local_68 = &DAT_00104308;
    break;
  case 3:
    local_68 = &DAT_00104510;
    break;
  case 4:
    local_68 = &DAT_001043d8;
    break;
  case 5:
    local_68 = &DAT_001044a8;
    break;
  case 6:
    local_68 = &DAT_00104440;
    break;
  case 7:
    local_68 = &DAT_00104578;
    break;
  case 8:
    local_68 = &DAT_00104370;
    break;
  default:
    goto switchD_00101800_default;
  }
  local_60 = 9;
switchD_00101800_default:
  uStack_5c = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  local_58 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s, camera_status = %d\n","pr2000_sensor_start_stream",0x274,
          *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_start_stream");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_68)
  ;
  CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s %s error %d\n","pr2000_sensor_start_stream",0x27e,
            *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_start_stream",iVar3);
  }
LAB_0010190c:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC pr2000_sensor_stop_stream @ 00101940 (fileoff-ish base 00100000)

int pr2000_sensor_stop_stream(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_60;
  undefined2 local_58;
  undefined2 uStack_56;
  undefined4 uStack_54;
  undefined4 local_50;
  undefined4 uStack_4c;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00103208;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_60 = (undefined *)0x0;
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  local_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","pr2000_sensor_stop_stream",0x28b,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_stop_stream",
          *(undefined4 *)(param_1 + 0x18748));
  iVar3 = 0;
  if (*(int *)(param_1 + 0x18748) == 3) goto LAB_00101b14;
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  *(undefined4 *)(param_1 + 0x18748) = 3;
  switch(DAT_0011ccf0) {
  case 1:
    local_60 = &DAT_001042e8;
    break;
  case 2:
    local_60 = &DAT_00104350;
    break;
  case 3:
    local_60 = &DAT_00104558;
    break;
  case 4:
    local_60 = &DAT_00104420;
    break;
  case 5:
    local_60 = &DAT_001044f0;
    break;
  case 6:
    local_60 = &DAT_00104488;
    break;
  case 7:
    local_60 = &DAT_001045c0;
    break;
  case 8:
    local_60 = &DAT_001043b8;
    break;
  default:
    goto switchD_00101a08_default;
  }
  local_58 = 4;
switchD_00101a08_default:
  uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  local_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s, camera_status = %d\n","pr2000_sensor_stop_stream",0x2b2,
          *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_stop_stream");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_60)
  ;
  CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s %s error %d\n","pr2000_sensor_stop_stream",699,
            *(undefined8 *)(puVar2 + 0x18),"pr2000_sensor_stop_stream",iVar3);
  }
LAB_00101b14:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC pr2000_sensor_config_resolution @ 00101b48 (fileoff-ish base 00100000)

undefined8 pr2000_sensor_config_resolution(long param_1,undefined4 param_2,undefined4 param_3)

{
  uint uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  undefined4 uVar5;
  ulong uVar6;
  undefined4 uVar7;
  undefined2 uVar8;
  undefined2 uVar9;
  ulong uVar10;
  undefined2 uVar11;
  undefined1 uVar12;
  ulong uVar13;
  undefined4 uVar14;
  undefined4 uVar15;
  undefined4 local_5c;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00103208;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  local_5c = 0;
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_config_resolution",0x2ea,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_config_resolution");
  iVar4 = pr2000_sensor_read_setting(&local_5c);
  DAT_0011ccf0 = local_5c;
  ais_log(0,3,"%s:%d %s %s width = %d, height = %d\n","pr2000_sensor_config_resolution",0x2ed,
          *(undefined8 *)(puVar3 + 0x18),"pr2000_sensor_config_resolution",param_2,param_3);
  uVar1 = iVar4 - 1;
  uVar6 = (ulong)uVar1;
  if (uVar1 < 8) {
    uVar13 = -(ulong)(uVar1 >> 0x1f) & 0xfffffffc00000000 | uVar6 << 2;
    uVar10 = -(ulong)(uVar1 >> 0x1f) & 0xfffffffe00000000 | uVar6 << 1;
    uVar14 = *(undefined4 *)(&DAT_00100c78 + uVar13);
    uVar11 = *(undefined2 *)(&DAT_00100be8 + uVar10);
    uVar15 = *(undefined4 *)(&DAT_00100c98 + uVar13);
    uVar8 = *(undefined2 *)(&DAT_00100c08 + uVar10);
    uVar9 = *(undefined2 *)(&DAT_00100bf8 + uVar10);
    uVar7 = *(undefined4 *)(&DAT_00100c38 + uVar13);
    uVar5 = *(undefined4 *)(&DAT_00100c18 + uVar13);
    iVar4 = *(int *)(&DAT_00100c58 + uVar13);
    uVar12 = (undefined1)(0x202040204020202 >> ((uVar6 & 7) << 3));
  }
  else {
    uVar5 = 0;
    iVar4 = 0;
    uVar9 = 7;
    uVar12 = 2;
    uVar15 = 0x41f00000;
    uVar14 = 0x41c80000;
    uVar8 = 0x2ee;
    uVar7 = 0x46cf710;
    uVar11 = 0x7bc;
  }
  *(int *)(param_1 + 0x14) = iVar4;
  *(undefined4 *)(param_1 + 0x18) = uVar5;
  *(short *)(param_1 + 0x4132) = (short)uVar5;
  *(short *)(param_1 + 0x4130) = (short)(iVar4 << 1);
  *(undefined2 *)(param_1 + 0x4134) = uVar11;
  *(undefined2 *)(param_1 + 0x4136) = uVar8;
  *(undefined4 *)(param_1 + 0x4138) = uVar7;
  *(undefined4 *)(param_1 + 0x413c) = uVar7;
  *(undefined4 *)(param_1 + 0x4144) = uVar14;
  *(undefined4 *)(param_1 + 0x4148) = uVar15;
  *(undefined2 *)(param_1 + 0x43a6) = uVar9;
  *(undefined1 *)(param_1 + 0x43a4) = uVar12;
  ais_log(0,3,"%s:%d %s %s , width = %d, height = %d\n","pr2000_sensor_config_resolution",0x349,
          *(undefined8 *)(puVar3 + 0x18),"pr2000_sensor_config_resolution",iVar4,uVar5);
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC pr2000_sensor_param_config @ 00101d4c (fileoff-ish base 00100000)

undefined8 pr2000_sensor_param_config(void)

{
  ais_log(0,5,"%s:%d %s %s\n","pr2000_sensor_param_config",0x2cd,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x28),"pr2000_sensor_param_config");
  return 0;
}


// ==== FUNC pr2000_sensor_read_setting @ 00101d98 (fileoff-ish base 00100000)

int pr2000_sensor_read_setting(int *param_1)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  int iVar4;
  ssize_t sVar5;
  ulong uVar6;
  byte *pbVar7;
  ulong uVar8;
  byte local_70 [16];
  char local_60 [8];
  char acStack_58 [8];
  char acStack_50 [8];
  char acStack_48 [8];
  undefined1 local_40;
  long local_38;
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
  local_40 = 0;
  local_70[8] = 0;
  local_70[9] = 0;
  local_70[0] = 0;
  local_70[1] = 0;
  local_70[2] = 0;
  local_70[3] = 0;
  local_70[4] = 0;
  local_70[5] = 0;
  local_70[6] = 0;
  local_70[7] = 0;
  acStack_58 = (char  [8])s__sys_camera_status_camera_status_00100a7b._8_8_;
  local_60 = (char  [8])s__sys_camera_status_camera_status_00100a7b._0_8_;
  acStack_48 = (char  [8])s__sys_camera_status_camera_status_00100a7b._24_8_;
  acStack_50 = (char  [8])s__sys_camera_status_camera_status_00100a7b._16_8_;
  iVar3 = __open_2(local_60,0);
  if (iVar3 < 0) {
    ais_log(0,3,"%s:%d %s open file %s failed!\n\n","get_camera_status",0x35e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00103208 + 0x18),local_60);
  }
  sVar5 = read(iVar3,local_70,10);
  iVar4 = (int)sVar5;
  if (iVar4 < 1) {
    iVar4 = 0;
  }
  else {
    if (iVar4 == 1) {
      iVar4 = 0;
      uVar6 = 0;
    }
    else {
      uVar6 = (ulong)(iVar4 - 1);
      iVar4 = 0;
      pbVar7 = local_70;
      uVar8 = uVar6;
      do {
        uVar1 = *pbVar7 - 0x30;
        if (8 < uVar1) {
          uVar1 = 0;
        }
        uVar8 = uVar8 - 1;
        iVar4 = uVar1 + iVar4 * 10;
        pbVar7 = pbVar7 + 1;
      } while (uVar8 != 0);
    }
    uVar1 = local_70[uVar6] - 0x30;
    if (8 < uVar1) {
      uVar1 = 0;
    }
    iVar4 = uVar1 + iVar4;
  }
  iVar3 = close(iVar3);
  *param_1 = iVar4;
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return iVar4;
}


// ==== FUNC FUN_00101ee0 @ 00101ee0 (fileoff-ish base 00100000)

void FUN_00101ee0(void)

{
  (*(code *)PTR_00103220)();
  return;
}


