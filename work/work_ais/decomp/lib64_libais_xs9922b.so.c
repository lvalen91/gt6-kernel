// ==== FUNC __on_dlclose @ 00102000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00104000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00102010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC CameraSensorDevice_Open_xs9922b @ 00102020 (fileoff-ish base 00100000)

void CameraSensorDevice_Open_xs9922b(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  code *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = xs9922b_sensor_open_lib;
  ais_log(0,4,"%s:%d %s %s\n","CameraSensorDevice_Open_xs9922b",0x508,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x20),"CameraSensorDevice_Open_xs9922b");
  CameraSensorDevice_Open(param_1,param_2,&local_40);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC xs9922b_sensor_open_lib @ 001020c4 (fileoff-ish base 00100000)

void * xs9922b_sensor_open_lib(undefined8 param_1,undefined4 *param_2)

{
  void *__dest;
  
  __dest = calloc(1,0x18750);
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_open_lib",0x1fd,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_open_lib");
  if (__dest != (void *)0x0) {
    DAT_001083b0 = *param_2;
    memcpy(__dest,&DAT_001052a0,0x18700);
    *(undefined8 *)((long)__dest + 0x18740) = param_1;
    *(undefined4 *)((long)__dest + 0x18748) = 1;
    CameraCreateMutex((long)__dest + 0x18738);
  }
  return __dest;
}


// ==== FUNC xs9922b_sensor_close_lib @ 00102188 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_close_lib(void *param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_close_lib",0x212,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_close_lib");
  CameraDestroyMutex(*(undefined8 *)((long)param_1 + 0x18738));
  free(param_1);
  return 0;
}


// ==== FUNC xs9922b_sensor_set_platform_func_table @ 001021f8 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_set_platform_func_table(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_set_platform_func_table",0x438,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),
          "xs9922b_sensor_set_platform_func_table");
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


// ==== FUNC xs9922b_sensor_power_suspend @ 00102274 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_power_suspend(void)

{
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_power_suspend",0x21d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_power_suspend");
  return 0;
}


// ==== FUNC xs9922b_sensor_power_resume @ 001022c0 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_power_resume(void)

{
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_power_resume",0x226,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_power_resume");
  return 0;
}


// ==== FUNC xs9922b_sensor_detect_device @ 0010230c (fileoff-ish base 00100000)

ulong xs9922b_sensor_detect_device(long param_1)

{
  short sVar1;
  long lVar2;
  undefined *puVar3;
  ulong uVar4;
  ulong uVar5;
  undefined8 *local_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 local_50;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  sVar1 = *(short *)(param_1 + 0x3126);
  local_50 = 0;
  local_60 = 0;
  uStack_58 = 0;
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_detect_device",0x236,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_detect_device");
  local_68 = &local_50;
  local_60 = CONCAT62(local_60._2_6_,1);
  local_60 = CONCAT44(*(undefined4 *)(param_1 + 0x311c),(undefined4)local_60);
  uStack_58 = CONCAT44(uStack_58._4_4_,2);
  local_50 = CONCAT62(local_50._2_6_,*(undefined2 *)(param_1 + 0x3124));
  uVar4 = (**(code **)(param_1 + 0x18710))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_68)
  ;
  uVar5 = uVar4 & 0xffffffff;
  if ((int)uVar4 == 0) {
    ais_log(uVar4,4,"%s:%d %s Read id = 0x%x, Expect id = 0x%x\n","xs9922b_sensor_detect_device",
            0x24c,*(undefined8 *)(puVar3 + 0x20),local_50._2_2_,sVar1);
    if (local_50._2_2_ != sVar1) {
      ais_log(0,3,"%s:%d %s detect error, read chip id = 0x%x, expect = 0x%x\n",
              "xs9922b_sensor_detect_device",0x251,*(undefined8 *)(puVar3 + 0x18),local_50._2_2_,
              sVar1);
      uVar5 = 0xffffffff;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s %s read chip id error %d\n","xs9922b_sensor_detect_device",0x247,
            *(undefined8 *)(puVar3 + 0x18),"xs9922b_sensor_detect_device",uVar5);
  }
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


// ==== FUNC xs9922b_sensor_detect_device_channels @ 00102488 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_detect_device_channels(long param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_detect_device_channels",0x25e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),
          "xs9922b_sensor_detect_device_channels");
  *(uint *)(param_1 + 0x186f4) = *(uint *)(param_1 + 0x186f4) | 0xf;
  return 0;
}


// ==== FUNC xs9922b_sensor_init_setting @ 001024f4 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_init_setting(undefined8 param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  char local_b0 [104];
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_init_setting",0x2ef,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_init_setting");
  ais_log(0,3,"%s:%d %s %s\n","xs9922b_sensor_read_setting",0x338,*(undefined8 *)(puVar2 + 0x18),
          "xs9922b_sensor_read_setting");
  local_b0[0x54] = '\0';
  local_b0[0x55] = '\0';
  local_b0[0x56] = '\0';
  local_b0[0x57] = '\0';
  local_b0[0x58] = '\0';
  local_b0[0x59] = '\0';
  local_b0[0x5a] = '\0';
  local_b0[0x5b] = '\0';
  local_b0[0x50] = '\0';
  local_b0[0x51] = '\0';
  local_b0[0x52] = '\0';
  local_b0[0x53] = '\0';
  local_b0[0x38] = '\0';
  local_b0[0x39] = '\0';
  local_b0[0x3a] = '\0';
  local_b0[0x3b] = '\0';
  local_b0[0x3c] = '\0';
  local_b0[0x3d] = '\0';
  local_b0[0x3e] = '\0';
  local_b0[0x3f] = '\0';
  local_b0[0x30] = '\0';
  local_b0[0x31] = '\0';
  local_b0[0x32] = '\0';
  local_b0[0x33] = '\0';
  local_b0[0x34] = '\0';
  local_b0[0x35] = '\0';
  local_b0[0x36] = '\0';
  local_b0[0x37] = '\0';
  local_b0[0x48] = '\0';
  local_b0[0x49] = '\0';
  local_b0[0x4a] = '\0';
  local_b0[0x4b] = '\0';
  local_b0[0x4c] = '\0';
  local_b0[0x4d] = '\0';
  local_b0[0x4e] = '\0';
  local_b0[0x4f] = '\0';
  local_b0[0x40] = '\0';
  local_b0[0x41] = '\0';
  local_b0[0x42] = '\0';
  local_b0[0x43] = '\0';
  local_b0[0x44] = '\0';
  local_b0[0x45] = '\0';
  local_b0[0x46] = '\0';
  local_b0[0x47] = '\0';
  local_b0[0x18] = '\0';
  local_b0[0x19] = '\0';
  local_b0[0x1a] = '\0';
  local_b0[0x1b] = '\0';
  local_b0[0x1c] = '\0';
  local_b0[0x1d] = '\0';
  local_b0[0x1e] = '\0';
  local_b0[0x1f] = '\0';
  local_b0[0x10] = '\0';
  local_b0[0x11] = '\0';
  local_b0[0x12] = '\0';
  local_b0[0x13] = '\0';
  local_b0[0x14] = '\0';
  local_b0[0x15] = '\0';
  local_b0[0x16] = '\0';
  local_b0[0x17] = '\0';
  local_b0[0x28] = '\0';
  local_b0[0x29] = '\0';
  local_b0[0x2a] = '\0';
  local_b0[0x2b] = '\0';
  local_b0[0x2c] = '\0';
  local_b0[0x2d] = '\0';
  local_b0[0x2e] = '\0';
  local_b0[0x2f] = '\0';
  local_b0[0x20] = '\0';
  local_b0[0x21] = '\0';
  local_b0[0x22] = '\0';
  local_b0[0x23] = '\0';
  local_b0[0x24] = '\0';
  local_b0[0x25] = '\0';
  local_b0[0x26] = '\0';
  local_b0[0x27] = '\0';
  local_b0[8] = '\0';
  local_b0[9] = '\0';
  local_b0[10] = '\0';
  local_b0[0xb] = '\0';
  local_b0[0xc] = '\0';
  local_b0[0xd] = '\0';
  local_b0[0xe] = '\0';
  local_b0[0xf] = '\0';
  local_b0[0] = '\0';
  local_b0[1] = '\0';
  local_b0[2] = '\0';
  local_b0[3] = '\0';
  local_b0[4] = '\0';
  local_b0[5] = '\0';
  local_b0[6] = '\0';
  local_b0[7] = '\0';
  property_get("persist.camera.sensor360.resolution",local_b0,&DAT_00100adb);
  iVar3 = atoi(local_b0);
  ais_log(0,3,"%s:%d %s %s get resolution getprop: %d \n","xs9922b_sensor_read_setting",0x379,
          *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_read_setting",iVar3);
  DAT_00120f18 = 5;
  if (iVar3 != 0) {
    DAT_00120f18 = 1;
  }
  if (iVar3 == 0) {
    ais_log(0,3,"%s:%d %s yezhe111 %s 1080P\n","xs9922b_sensor_init_setting",799,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_setting");
    xs9922b_sensor_init_1080p_setting(param_1);
  }
  else {
    ais_log(0,3,"%s:%d %s yezhe %s 720P\n","xs9922b_sensor_init_setting",0x325,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_setting");
    xs9922b_sensor_init_720p_setting(param_1);
  }
  ais_log(0,3,"%s:%d %s ais xs9922b_sensor_read_setting error %d, res:%x\n",
          "xs9922b_sensor_init_setting",0x329,*(undefined8 *)(puVar2 + 0x18),0,1);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC xs9922b_sensor_set_channel_mode @ 001026b4 (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_set_channel_mode(void)

{
  return 0;
}


// ==== FUNC xs9922b_sensor_start_stream @ 001026c0 (fileoff-ish base 00100000)

int xs9922b_sensor_start_stream(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined *local_d8;
  undefined2 local_d0;
  undefined2 uStack_ce;
  undefined4 uStack_cc;
  undefined4 uStack_c8;
  undefined4 uStack_c4;
  char local_c0 [104];
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_d0 = 0;
  uStack_ce = 0;
  uStack_cc = 0;
  uStack_c8 = 0;
  uStack_c4 = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","xs9922b_sensor_start_stream",0x396,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_start_stream",
          *(undefined4 *)(param_1 + 0x18748));
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  if (*(int *)(param_1 + 0x18748) == 2) {
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    iVar3 = 0;
  }
  else {
    ais_log(0,3,"%s:%d %s %s\n","xs9922b_sensor_read_setting",0x338,*(undefined8 *)(puVar2 + 0x18),
            "xs9922b_sensor_read_setting");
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
    property_get("persist.camera.sensor360.resolution",local_c0,&DAT_00100adb);
    iVar3 = atoi(local_c0);
    ais_log(0,3,"%s:%d %s %s get resolution getprop: %d \n","xs9922b_sensor_read_setting",0x379,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_read_setting",iVar3);
    DAT_00120f18 = 5;
    if (iVar3 != 0) {
      DAT_00120f18 = 1;
    }
    if (iVar3 == 0) {
      ais_log(0,3,"%s:%d %s yezhe111 %s 1080P\n","xs9922b_sensor_start_stream",0x3cd,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_start_stream");
      xs9922b_sensor_init_1080p_setting(param_1);
    }
    else {
      ais_log(0,3,"%s:%d %s yezhe %s 720P\n","xs9922b_sensor_start_stream",0x3d3,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_start_stream");
      xs9922b_sensor_init_720p_setting(param_1);
    }
    *(undefined4 *)(param_1 + 0x18748) = 2;
    local_d8 = &DAT_00120e90;
    local_d0 = 0xc;
    uStack_cc = (undefined4)*(undefined8 *)(param_1 + 0x311c);
    uStack_c8 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
    ais_log(0,3,"%s:%d %s simon ais %s\n","xs9922b_sensor_start_stream",0x3e1,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_start_stream");
    iVar3 = (**(code **)(param_1 + 0x18718))
                      (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),
                       &local_d8);
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    if (iVar3 != 0) {
      ais_log(0,3,"%s:%d %s %s error %d\n","xs9922b_sensor_start_stream",0x3ea,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_start_stream",iVar3);
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC xs9922b_sensor_stop_stream @ 00102944 (fileoff-ish base 00100000)

int xs9922b_sensor_stop_stream(long param_1)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  uStack_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s state = %d\n","xs9922b_sensor_stop_stream",0x416,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_stop_stream",
          *(undefined4 *)(param_1 + 0x18748));
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  if (*(int *)(param_1 + 0x18748) == 3) {
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    iVar3 = 0;
  }
  else {
    *(undefined4 *)(param_1 + 0x18748) = 3;
    local_60 = &DAT_00120ef0;
    local_58 = 5;
    uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
    uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
    ais_log(0,3,"%s:%d %s simon ais %s\n","xs9922b_sensor_stop_stream",0x427,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_stop_stream");
    iVar3 = (**(code **)(param_1 + 0x18718))
                      (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),
                       &local_60);
    CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
    if (iVar3 != 0) {
      ais_log(0,3,"%s:%d %s %s error %d\n","xs9922b_sensor_stop_stream",0x430,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_stop_stream",iVar3);
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC xs9922b_sensor_config_resolution @ 00102abc (fileoff-ish base 00100000)

undefined8 xs9922b_sensor_config_resolution(long param_1,int param_2,int param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined4 uStack_68;
  undefined4 local_64;
  undefined4 uStack_60;
  undefined8 uStack_5c;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_config_resolution",0x4c9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_config_resolution");
  ais_log(0,3,"%s:%d %s %s width = %d, height = %d\n","xs9922b_sensor_config_resolution",0x4cb,
          *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution",param_2,param_3);
  if (param_3 == 0 && param_2 == 0) {
    ais_log(0,3,"%s:%d %s %s 1\n","xs9922b_sensor_config_resolution",0x4cf,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution");
    if (DAT_00120f18 == 0) {
      ais_log(0,3,"%s:%d %s %s\n","xs9922b_sensor_read_setting",0x338,*(undefined8 *)(puVar2 + 0x18)
              ,"xs9922b_sensor_read_setting");
      uStack_5c = 0;
      uStack_60 = 0;
      uStack_78 = 0;
      local_80 = 0;
      uStack_68 = 0;
      local_64 = 0;
      uStack_70 = 0;
      uStack_98 = 0;
      local_a0 = 0;
      uStack_88 = 0;
      uStack_90 = 0;
      uStack_a8 = 0;
      local_b0 = 0;
      property_get("persist.camera.sensor360.resolution",&local_b0,&DAT_00100adb);
      iVar3 = atoi((char *)&local_b0);
      ais_log(0,3,"%s:%d %s %s get resolution getprop: %d \n","xs9922b_sensor_read_setting",0x379,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_read_setting",iVar3);
      DAT_00120f18 = 5;
      if (iVar3 != 0) {
        DAT_00120f18 = 1;
      }
    }
    if (DAT_00120f18 != 5) {
      if (3 < DAT_00120f18 - 1U) {
        uVar4 = 0;
        goto LAB_00102d5c;
      }
      goto LAB_00102d24;
    }
LAB_00102bd0:
    ais_log(0,3,"%s:%d %s yezhe111 %s 1080P\n","xs9922b_sensor_config_resolution",0x4e6,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution");
    uVar5 = DAT_001007d0;
  }
  else {
    if ((param_2 == 0x780) && (param_3 == 0x438)) {
      ais_log(0,3,"%s:%d %s %s 2\n","xs9922b_sensor_config_resolution",0x4da,
              *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution");
      goto LAB_00102bd0;
    }
    if ((param_2 != 0x500) || (param_3 != 0x2d0)) {
      ais_log(0,3,"%s:%d %s %s set resoluton err, width = %d, height = %d\n",
              "xs9922b_sensor_config_resolution",0x4e0,*(undefined8 *)(puVar2 + 0x18),
              "xs9922b_sensor_config_resolution",param_2,param_3);
      uVar4 = 0xffffffff;
      goto LAB_00102d5c;
    }
    ais_log(0,3,"%s:%d %s %s 3\n","xs9922b_sensor_config_resolution",0x4dd,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution");
LAB_00102d24:
    ais_log(0,3,"%s:%d %s yezhe %s 720P\n","xs9922b_sensor_config_resolution",0x4ee,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution");
    uVar5 = DAT_001007d8;
  }
  uVar4 = 0;
  *(undefined8 *)(param_1 + 0x14) = uVar5;
LAB_00102d5c:
  ais_log(0,3,"%s:%d %s %s , width = %d, height = %d\n","xs9922b_sensor_config_resolution",0x4f6,
          *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_config_resolution",
          *(undefined4 *)(param_1 + 0x14),*(undefined4 *)(param_1 + 0x18));
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC xs9922b_sensor_param_config @ 00102dc8 (fileoff-ish base 00100000)

int xs9922b_sensor_param_config(long param_1,undefined4 param_2,undefined4 param_3,float *param_4)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  char *pcVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined2 uVar7;
  short sVar8;
  undefined2 uVar9;
  undefined2 uVar10;
  undefined2 uVar11;
  undefined2 *puVar12;
  float fVar13;
  undefined2 *local_90;
  undefined2 local_88;
  undefined2 uStack_86;
  undefined4 uStack_84;
  undefined4 uStack_80;
  undefined4 uStack_7c;
  undefined2 local_78;
  undefined1 auStack_76 [6];
  undefined2 local_70;
  undefined1 local_6e [6];
  undefined2 local_68;
  undefined1 auStack_66 [6];
  undefined2 local_60;
  undefined1 local_5e [6];
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_param_config",0x442,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_param_config");
  fVar13 = *param_4;
  ais_log((double)fVar13,0,3,"%s:%d %s %s  src_id = %d, nval = %f\n","xs9922b_sensor_param_config",
          0x448,*(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_param_config",param_3);
  local_88 = 0;
  uStack_86 = 0;
  uStack_84 = 0;
  uStack_80 = 0;
  uStack_7c = 0;
  switch(param_3) {
  default:
    uVar7 = 0x106;
    uVar9 = 0x107;
    uVar10 = 0x108;
    uVar11 = 0x109;
    break;
  case 1:
    uVar7 = 0x1106;
    uVar9 = 0x1107;
    uVar10 = 0x1108;
    uVar11 = 0x1109;
    break;
  case 2:
    uVar7 = 0x2106;
    uVar9 = 0x2107;
    uVar10 = 0x2108;
    uVar11 = 0x2109;
    break;
  case 3:
    uVar7 = 0x3106;
    uVar9 = 0x3107;
    uVar10 = 0x3108;
    uVar11 = 0x3109;
  }
  _local_60 = CONCAT62(0x20080,uVar7);
  iVar3 = 0;
  _local_68 = CONCAT62(0x20000,uVar9);
  _local_70 = CONCAT62(0x20080,uVar10);
  _local_78 = CONCAT62(0x20000,uVar11);
  switch(param_2) {
  case 5:
    if (0.0 <= fVar13) {
      sVar8 = (short)(int)(fVar13 * 127.0);
    }
    else {
      sVar8 = ((ushort)(int)(fVar13 * -128.0) ^ 0xff) + 1;
    }
    uVar6 = *(undefined8 *)(puVar2 + 0x18);
    puVar12 = &local_68;
    _local_68 = CONCAT44(2,CONCAT22(sVar8,uVar9));
    pcVar4 = "%s:%d %s QCARCAM_PARAM_BRIGHTNESS\n";
    uVar5 = 0x481;
    break;
  case 6:
    if (fVar13 <= 0.0) {
      if (fVar13 == 0.0) {
        sVar8 = 0x80;
      }
      else {
        sVar8 = (short)(int)(fVar13 * 128.0) + 0x80;
      }
    }
    else {
      sVar8 = (short)(int)(fVar13 * 128.0) + 0x7f;
    }
    uVar6 = *(undefined8 *)(puVar2 + 0x18);
    puVar12 = &local_60;
    _local_60 = CONCAT44(2,CONCAT22(sVar8,uVar7));
    pcVar4 = "%s:%d %s QCARCAM_PARAM_CONTRAST\n";
    uVar5 = 0x48c;
    break;
  default:
    goto code_r0x00103144;
  case 0x12:
    if (0.0 <= fVar13) {
      sVar8 = (short)(int)(fVar13 * 127.0);
    }
    else {
      sVar8 = ((ushort)(int)(fVar13 * -128.0) ^ 0xff) + 1;
    }
    puVar12 = &local_78;
    uVar6 = *(undefined8 *)(puVar2 + 0x18);
    pcVar4 = "%s:%d %s QCARCAM_PARAM_HUE\n";
    uVar5 = 0x4a0;
    _local_78 = CONCAT44(2,CONCAT22(sVar8,uVar11));
    break;
  case 0x13:
    if (fVar13 <= 0.0) {
      if (fVar13 == 0.0) {
        sVar8 = 0x80;
      }
      else {
        sVar8 = (short)(int)(fVar13 * 128.0) + 0x80;
      }
    }
    else {
      sVar8 = (short)(int)(fVar13 * 128.0) + 0x7f;
    }
    uVar6 = *(undefined8 *)(puVar2 + 0x18);
    puVar12 = &local_70;
    _local_70 = CONCAT44(2,CONCAT22(sVar8,uVar10));
    pcVar4 = "%s:%d %s QCARCAM_PARAM_SATURATION\n";
    uVar5 = 0x497;
  }
  ais_log(0,3,pcVar4,"xs9922b_sensor_param_config",uVar5,uVar6);
  CameraLockMutex(*(undefined8 *)(param_1 + 0x18738));
  local_88 = 1;
  uStack_84 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_80 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  local_90 = puVar12;
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_90)
  ;
  CameraUnlockMutex(*(undefined8 *)(param_1 + 0x18738));
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s %s error %d\n","xs9922b_sensor_param_config",0x4bd,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_param_config",iVar3);
  }
code_r0x00103144:
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC xs9922b_sensor_init_1080p_setting @ 00103180 (fileoff-ish base 00100000)

void xs9922b_sensor_init_1080p_setting(long param_1)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  uStack_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_init_1080p_setting",0x26f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_init_1080p_setting");
  local_60 = &DAT_0011d9a0;
  local_58 = 0x15b;
  uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s\n","xs9922b_sensor_init_1080p_setting",0x276,
          *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_1080p_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_60)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","xs9922b_sensor_init_1080p_setting",0x27e,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_1080p_setting",iVar3);
  }
  ais_log(0,3,"%s:%d %s simon ais %s xs9922b_res_reg_array start\n",
          "xs9922b_sensor_init_1080p_setting",0x281,*(undefined8 *)(puVar2 + 0x18),
          "xs9922b_sensor_init_1080p_setting");
  local_60 = &DAT_0011e478;
  local_58 = 0x1eb;
  uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s xs9922b_res_reg_array start\n",
          "xs9922b_sensor_init_1080p_setting",0x288,*(undefined8 *)(puVar2 + 0x18),
          "xs9922b_sensor_init_1080p_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_60)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","xs9922b_sensor_init_1080p_setting",0x28f,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_1080p_setting",iVar3);
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC xs9922b_sensor_init_720p_setting @ 00103354 (fileoff-ish base 00100000)

void xs9922b_sensor_init_720p_setting(long param_1)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00104218;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  uStack_56 = 0;
  uStack_54 = 0;
  uStack_50 = 0;
  uStack_4c = 0;
  ais_log(0,5,"%s:%d %s %s\n","xs9922b_sensor_init_720p_setting",0x29d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00104218 + 0x28),"xs9922b_sensor_init_720p_setting");
  local_60 = &DAT_0011f3d0;
  local_58 = 0x15b;
  uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s\n","xs9922b_sensor_init_720p_setting",0x2a4,
          *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_720p_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_60)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","xs9922b_sensor_init_720p_setting",0x2ac,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_720p_setting",iVar3);
  }
  ais_log(0,3,"%s:%d %s simon ais %s xs9922b_res_reg_array start\n",
          "xs9922b_sensor_init_720p_setting",0x2af,*(undefined8 *)(puVar2 + 0x18),
          "xs9922b_sensor_init_720p_setting");
  local_60 = &DAT_0011fea8;
  local_58 = 0x1fd;
  uStack_54 = (undefined4)*(undefined8 *)(param_1 + 0x311c);
  uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_1 + 0x311c) >> 0x20);
  ais_log(0,3,"%s:%d %s simon ais %s xs9922b_res_reg_array start\n",
          "xs9922b_sensor_init_720p_setting",0x2b6,*(undefined8 *)(puVar2 + 0x18),
          "xs9922b_sensor_init_720p_setting");
  iVar3 = (**(code **)(param_1 + 0x18718))
                    (*(undefined8 *)(param_1 + 0x18740),*(undefined2 *)(param_1 + 0x3114),&local_60)
  ;
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s ais %s error %d\n","xs9922b_sensor_init_720p_setting",0x2bd,
            *(undefined8 *)(puVar2 + 0x18),"xs9922b_sensor_init_720p_setting",iVar3);
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC FUN_00103530 @ 00103530 (fileoff-ish base 00100000)

void FUN_00103530(void)

{
  (*(code *)PTR_00104230)();
  return;
}


