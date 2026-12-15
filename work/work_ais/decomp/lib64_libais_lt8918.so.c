// ==== FUNC __on_dlclose @ 00101000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00102000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00101010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC CameraSensorDevice_Open_lt8918 @ 00101020 (fileoff-ish base 00100000)

void CameraSensorDevice_Open_lt8918(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  code *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = lt8918_sensor_open_lib;
  ais_log(0,4,"%s:%d %s %s\n","CameraSensorDevice_Open_lt8918",0x2bf,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x20),"CameraSensorDevice_Open_lt8918");
  printf("yezhe111 1 %s\n","CameraSensorDevice_Open_lt8918");
  CameraSensorDevice_Open(param_1,param_2,&local_40);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC lt8918_sensor_open_lib @ 001010d8 (fileoff-ish base 00100000)

void * lt8918_sensor_open_lib(undefined8 param_1,undefined4 *param_2)

{
  void *__dest;
  
  __dest = calloc(1,0x18750);
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_open_lib",0xf3,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_open_lib");
  printf("yezhe111 1 %s \n","lt8918_sensor_open_lib");
  if (__dest != (void *)0x0) {
    DAT_001063b8 = *param_2;
    memcpy(__dest,&DAT_001032a8,0x18700);
    *(undefined8 *)((long)__dest + 0x18740) = param_1;
    *(undefined4 *)((long)__dest + 0x18748) = 1;
    CameraCreateMutex((long)__dest + 0x18738);
    printf("yezhe111 111 %s %p\n","lt8918_sensor_open_lib",__dest);
  }
  printf("yezhe111 2 %s %p\n","lt8918_sensor_open_lib",__dest);
  return __dest;
}


// ==== FUNC lt8918_sensor_close_lib @ 001011e8 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_close_lib(void *param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_close_lib",0x10c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_close_lib");
  CameraDestroyMutex(*(undefined8 *)((long)param_1 + 0x18738));
  free(param_1);
  printf("yezhe111 1 %s \n","lt8918_sensor_close_lib");
  return 0;
}


// ==== FUNC lt8918_sensor_set_platform_func_table @ 0010126c (fileoff-ish base 00100000)

undefined8 lt8918_sensor_set_platform_func_table(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_set_platform_func_table",0x1ff,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),
          "lt8918_sensor_set_platform_func_table");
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


// ==== FUNC lt8918_sensor_power_suspend @ 001012e8 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_power_suspend(void)

{
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_power_suspend",0x118,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_power_suspend");
  return 0;
}


// ==== FUNC lt8918_sensor_power_resume @ 00101334 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_power_resume(void)

{
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_power_resume",0x121,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_power_resume");
  return 0;
}


// ==== FUNC lt8918_sensor_detect_device @ 00101380 (fileoff-ish base 00100000)

ulong lt8918_sensor_detect_device(long param_1)

{
  ushort uVar1;
  long lVar2;
  undefined *puVar3;
  ulong uVar4;
  char *pcVar5;
  undefined8 uVar6;
  ulong uVar7;
  uint param2;
  undefined8 *local_78;
  undefined2 local_70;
  undefined2 uStack_6e;
  undefined4 uStack_6c;
  undefined4 uStack_68;
  undefined4 uStack_64;
  undefined8 local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00102218;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  uVar1 = *(ushort *)(param_1 + 0x3126);
  local_60 = 0;
  local_70 = 0;
  uStack_6e = 0;
  uStack_6c = 0;
  uStack_68 = 0;
  uStack_64 = 0;
  ais_log(0,3,"%s:%d %s simon ais %s\n","lt8918_sensor_detect_device",0x130,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x18),"lt8918_sensor_detect_device");
  uStack_6c = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_68 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  local_78 = (undefined8 *)&DAT_0011b9a8;
  local_70 = 2;
  uVar4 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_78)
  ;
  uVar7 = uVar4 & 0xffffffff;
  if ((int)uVar4 == 0) {
    pcVar5 = "%s:%d %s ais send probe to detect id %s success %d\n";
    uVar6 = 0x13f;
  }
  else {
    pcVar5 = "%s:%d %s ais send probe to detect id %s error %d\n";
    uVar4 = 0;
    uVar6 = 0x13d;
  }
  ais_log(uVar4,3,pcVar5,"lt8918_sensor_detect_device",uVar6,*(undefined8 *)(puVar3 + 0x18),
          "lt8918_sensor_detect_device",uVar7);
  printf("yezhe111 1 %s, %d \n","lt8918_sensor_detect_device",(uint)*(ushort *)(param_1 + 0x3126));
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_detect_device",0x143,*(undefined8 *)(puVar3 + 0x28),
          "lt8918_sensor_detect_device");
  printf("yezhe111 1 Read id = 0x%x, Expect id = 0x%x, reg_addr = 0x%x\n",0,(uint)uVar1,
         (uint)*(ushort *)(param_1 + 0x3124));
  local_78 = &local_60;
  uStack_6c = *(undefined4 *)(param_1 + 0x311c);
  local_70 = 1;
  uStack_68 = 2;
  local_60 = CONCAT62(local_60._2_6_,*(undefined2 *)(param_1 + 0x3124));
  uVar4 = (**(code **)(param_1 + 0x18710))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_78)
  ;
  if ((int)uVar4 == 0) {
    param2 = (uint)uVar1;
    ais_log(uVar4,4,"%s:%d %s Read id = 0x%x, Expect id = 0x%x\n","lt8918_sensor_detect_device",
            0x15b,*(undefined8 *)(puVar3 + 0x20),local_60._2_2_,uVar1);
    if (local_60._2_2_ == param2) {
      printf("yezhe111 2 Read id = 0x%x, Expect id = 0x%x\n",(uint)local_60._2_2_,param2);
      ais_log(0,3,"%s:%d %s %s OK, rc = %d\n","lt8918_sensor_detect_device",0x167,
              *(undefined8 *)(puVar3 + 0x18),"lt8918_sensor_detect_device",0);
      uVar4 = 0;
    }
    else {
      ais_log(0,3,"%s:%d %s detect error, read chip id = 0x%x, expect = 0x%x\n",
              "lt8918_sensor_detect_device",0x160,*(undefined8 *)(puVar3 + 0x18),local_60._2_2_,
              param2);
      uVar4 = 0xffffffff;
    }
  }
  else {
    uVar4 = uVar4 & 0xffffffff;
    ais_log(0,3,"%s:%d %s %s read chip id error %d\n","lt8918_sensor_detect_device",0x156,
            *(undefined8 *)(puVar3 + 0x18),"lt8918_sensor_detect_device",uVar4);
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC lt8918_sensor_detect_device_channels @ 00101630 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_detect_device_channels(long param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_detect_device_channels",0x173,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),
          "lt8918_sensor_detect_device_channels");
  *(uint *)(param_1 + 0x186f4) = *(uint *)(param_1 + 0x186f4) | 1;
  return 0;
}


// ==== FUNC lt8918_sensor_init_setting @ 0010169c (fileoff-ish base 00100000)

int lt8918_sensor_init_setting(long param_1)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00102218;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68 = 0;
  uStack_66 = 0;
  uStack_64 = 0;
  uStack_60 = 0;
  uStack_5c = 0;
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_init_setting",0x182,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_init_setting");
  printf("yezhe111 1 %s\n","lt8918_sensor_init_setting");
  local_70 = &DAT_0011b9b8;
  local_68 = 1;
  uStack_64 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_60 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s\n","lt8918_sensor_init_setting",0x18a,
          *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_init_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_70)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","lt8918_sensor_init_setting",0x192,
            *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_init_setting",iVar3);
  }
  ais_log(0,3,"%s:%d %s simon ais %s lt8918_res_reg_array start\n","lt8918_sensor_init_setting",
          0x195,*(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_init_setting");
  local_70 = &DAT_0011b9c0;
  local_68 = 1;
  uStack_64 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_60 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s lt8918_res_reg_array start\n","lt8918_sensor_init_setting",
          0x19c,*(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_init_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_70)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","lt8918_sensor_init_setting",0x1a3,
            *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_init_setting",iVar3);
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC lt8918_sensor_set_channel_mode @ 0010188c (fileoff-ish base 00100000)

undefined8 lt8918_sensor_set_channel_mode(void)

{
  return 0;
}


// ==== FUNC lt8918_sensor_start_stream @ 00101898 (fileoff-ish base 00100000)

int lt8918_sensor_start_stream(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_60;
  undefined2 local_58;
  undefined2 uStack_56;
  undefined4 uStack_54;
  undefined4 uStack_50;
  undefined4 uStack_4c;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00102218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  uStack_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","lt8918_sensor_start_stream",0x1bb,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_start_stream",
          *(undefined4 *)(param_1 + 0x18748));
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  iVar3 = 0;
  if (*(int *)(param_1 + 0x18748) != 2) {
    *(undefined4 *)(param_1 + 0x18748) = 2;
    local_60 = &DAT_0011b9c8;
    local_58 = 1;
    uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
    uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
    ais_log(0,3,"%s:%d %s simon ais %s\n","lt8918_sensor_start_stream",0x1c9,
            *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_start_stream");
    iVar3 = (**(code **)(param_1 + 0x18718))
                      (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),
                       &local_60);
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    if (iVar3 != 0) {
      ais_log(0,3,"%s:%d %s %s error %d\n","lt8918_sensor_start_stream",0x1d3,
              *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_start_stream",iVar3);
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC lt8918_sensor_stop_stream @ 00101a04 (fileoff-ish base 00100000)

int lt8918_sensor_stop_stream(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_60;
  undefined2 local_58;
  undefined2 uStack_56;
  undefined4 uStack_54;
  undefined4 uStack_50;
  undefined4 uStack_4c;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00102218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  uStack_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","lt8918_sensor_stop_stream",0x1e0,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_stop_stream",
          *(undefined4 *)(param_1 + 0x18748));
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  iVar3 = 0;
  if (*(int *)(param_1 + 0x18748) != 3) {
    *(undefined4 *)(param_1 + 0x18748) = 3;
    local_60 = &DAT_0011b9d0;
    local_58 = 1;
    uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
    uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
    ais_log(0,3,"%s:%d %s simon ais %s\n","lt8918_sensor_stop_stream",0x1ee,
            *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_stop_stream");
    iVar3 = (**(code **)(param_1 + 0x18718))
                      (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),
                       &local_60);
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    if (iVar3 != 0) {
      ais_log(0,3,"%s:%d %s %s error %d\n","lt8918_sensor_stop_stream",0x1f7,
              *(undefined8 *)(puVar2 + 0x18),"lt8918_sensor_stop_stream",iVar3);
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC lt8918_sensor_config_resolution @ 00101b70 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_config_resolution(long param_1,undefined4 param_2,undefined4 param_3)

{
  uint uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  undefined8 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined2 uVar8;
  ulong uVar9;
  undefined2 uVar10;
  ulong uVar11;
  undefined4 uVar12;
  undefined4 uVar13;
  char local_c0 [104];
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00102218;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_config_resolution",0x233,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_config_resolution");
  local_c0[0x54] = '\0';
  local_c0[0x55] = '\0';
  local_c0[0x56] = '\0';
  local_c0[0x57] = '\0';
  local_c0[0x58] = '\0';
  local_c0[0x59] = '\0';
  local_c0[0x5a] = '\0';
  local_c0[0x5b] = '\0';
  local_c0[0x50] = '\0';
  local_c0[0x51] = '\0';
  local_c0[0x52] = '\0';
  local_c0[0x53] = '\0';
  local_c0[0x38] = '\0';
  local_c0[0x39] = '\0';
  local_c0[0x3a] = '\0';
  local_c0[0x3b] = '\0';
  local_c0[0x3c] = '\0';
  local_c0[0x3d] = '\0';
  local_c0[0x3e] = '\0';
  local_c0[0x3f] = '\0';
  local_c0[0x30] = '\0';
  local_c0[0x31] = '\0';
  local_c0[0x32] = '\0';
  local_c0[0x33] = '\0';
  local_c0[0x34] = '\0';
  local_c0[0x35] = '\0';
  local_c0[0x36] = '\0';
  local_c0[0x37] = '\0';
  local_c0[0x48] = '\0';
  local_c0[0x49] = '\0';
  local_c0[0x4a] = '\0';
  local_c0[0x4b] = '\0';
  local_c0[0x4c] = '\0';
  local_c0[0x4d] = '\0';
  local_c0[0x4e] = '\0';
  local_c0[0x4f] = '\0';
  local_c0[0x40] = '\0';
  local_c0[0x41] = '\0';
  local_c0[0x42] = '\0';
  local_c0[0x43] = '\0';
  local_c0[0x44] = '\0';
  local_c0[0x45] = '\0';
  local_c0[0x46] = '\0';
  local_c0[0x47] = '\0';
  local_c0[0x18] = '\0';
  local_c0[0x19] = '\0';
  local_c0[0x1a] = '\0';
  local_c0[0x1b] = '\0';
  local_c0[0x1c] = '\0';
  local_c0[0x1d] = '\0';
  local_c0[0x1e] = '\0';
  local_c0[0x1f] = '\0';
  local_c0[0x10] = '\0';
  local_c0[0x11] = '\0';
  local_c0[0x12] = '\0';
  local_c0[0x13] = '\0';
  local_c0[0x14] = '\0';
  local_c0[0x15] = '\0';
  local_c0[0x16] = '\0';
  local_c0[0x17] = '\0';
  local_c0[0x28] = '\0';
  local_c0[0x29] = '\0';
  local_c0[0x2a] = '\0';
  local_c0[0x2b] = '\0';
  local_c0[0x2c] = '\0';
  local_c0[0x2d] = '\0';
  local_c0[0x2e] = '\0';
  local_c0[0x2f] = '\0';
  local_c0[0x20] = '\0';
  local_c0[0x21] = '\0';
  local_c0[0x22] = '\0';
  local_c0[0x23] = '\0';
  local_c0[0x24] = '\0';
  local_c0[0x25] = '\0';
  local_c0[0x26] = '\0';
  local_c0[0x27] = '\0';
  local_c0[8] = '\0';
  local_c0[9] = '\0';
  local_c0[10] = '\0';
  local_c0[0xb] = '\0';
  local_c0[0xc] = '\0';
  local_c0[0xd] = '\0';
  local_c0[0xe] = '\0';
  local_c0[0xf] = '\0';
  local_c0[0] = '\0';
  local_c0[1] = '\0';
  local_c0[2] = '\0';
  local_c0[3] = '\0';
  local_c0[4] = '\0';
  local_c0[5] = '\0';
  local_c0[6] = '\0';
  local_c0[7] = '\0';
  property_get("sys.lt8918.video",local_c0,&DAT_001009b3);
  iVar4 = atoi(local_c0);
  ais_log(0,3,"%s:%d %s %s width = %d, height = %d\n","lt8918_sensor_config_resolution",0x238,
          *(undefined8 *)(puVar3 + 0x18),"lt8918_sensor_config_resolution",param_2,param_3);
  uVar1 = iVar4 - 2;
  if (uVar1 < 7) {
    uVar9 = -(ulong)(uVar1 >> 0x1f) & 0xfffffffe00000000 | (ulong)uVar1 << 1;
    uVar11 = -(ulong)(uVar1 >> 0x1f) & 0xfffffffc00000000 | (ulong)uVar1 << 2;
    uVar10 = *(undefined2 *)(&DAT_00100c50 + uVar9);
    uVar7 = *(undefined4 *)(&DAT_00100c60 + uVar11);
    iVar4 = *(int *)(&DAT_00100ce0 + uVar11);
    uVar8 = *(undefined2 *)(&DAT_00100c7c + uVar9);
    uVar13 = *(undefined4 *)(&DAT_00100c8c + uVar11);
    uVar12 = *(undefined4 *)(&DAT_00100ca8 + uVar11);
    uVar6 = *(undefined4 *)(&DAT_00100cc4 + uVar11);
  }
  else {
    iVar4 = 800;
    uVar6 = 0x1e0;
    uVar12 = 0x41f00000;
    uVar13 = 0x41c80000;
    uVar8 = 0x2ee;
    uVar7 = 0x18f9c00;
    uVar10 = 0x7bc;
  }
  *(undefined2 *)(param_1 + 0x4136) = uVar8;
  *(undefined4 *)(param_1 + 0x4138) = uVar7;
  *(undefined4 *)(param_1 + 0x413c) = uVar7;
  *(int *)(param_1 + 0x14) = iVar4;
  *(undefined4 *)(param_1 + 0x18) = uVar6;
  *(short *)(param_1 + 0x4132) = (short)uVar6;
  *(short *)(param_1 + 0x4130) = (short)(iVar4 << 1);
  *(undefined2 *)(param_1 + 0x4134) = uVar10;
  *(undefined4 *)(param_1 + 0x4144) = uVar13;
  *(undefined4 *)(param_1 + 0x4148) = uVar12;
  *(undefined2 *)(param_1 + 0x43a6) = 7;
  *(undefined1 *)(param_1 + 0x43a4) = 2;
  uVar5 = *(undefined8 *)(puVar3 + 0x18);
  *(int *)(param_1 + 0x33cc) = iVar4;
  *(undefined4 *)(param_1 + 0x33d0) = uVar6;
  ais_log(0,3,"%s:%d %s %s , width = %d, height = %d\n","lt8918_sensor_config_resolution",0x294,
          uVar5,"lt8918_sensor_config_resolution",iVar4,uVar6);
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC lt8918_sensor_param_config @ 00101d74 (fileoff-ish base 00100000)

undefined8 lt8918_sensor_param_config(void)

{
  ais_log(0,5,"%s:%d %s %s\n","lt8918_sensor_param_config",0x209,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00102218 + 0x28),"lt8918_sensor_param_config");
  return 0;
}


// ==== FUNC FUN_00101dc0 @ 00101dc0 (fileoff-ish base 00100000)

void FUN_00101dc0(void)

{
  (*(code *)PTR_00102230)();
  return;
}


