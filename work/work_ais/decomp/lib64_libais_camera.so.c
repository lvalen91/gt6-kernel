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


// ==== FUNC __cxx_global_array_dtor @ 00102020 (fileoff-ish base 00100000)

void __cxx_global_array_dtor(void)

{
  if (DAT_001053d8 != (void *)0x0) {
    android::RefBase::decStrong(DAT_001053d8);
  }
  if (DAT_001053d0 != (void *)0x0) {
    android::RefBase::decStrong(DAT_001053d0);
  }
  if (DAT_001053c8 != (void *)0x0) {
    android::RefBase::decStrong(DAT_001053c8);
  }
  if (DAT_001053c0 != (void *)0x0) {
    android::RefBase::decStrong(DAT_001053c0);
  }
  if (DAT_001053b8 == (void *)0x0) {
    return;
  }
  android::RefBase::decStrong(DAT_001053b8);
  return;
}


// ==== FUNC _GLOBAL__sub_I_ais_camera.cpp @ 001020b8 (fileoff-ish base 00100000)

void _GLOBAL__sub_I_ais_camera_cpp(void)

{
  DAT_001053d8 = 0;
  DAT_001053c0 = 0;
  DAT_001053b8 = 0;
  DAT_001053d0 = 0;
  DAT_001053c8 = 0;
  __cxa_atexit(__cxx_global_array_dtor,0,&PTR_LOOP_00104000);
  return;
}


// ==== FUNC set_camera_data_callback @ 001020e8 (fileoff-ish base 00100000)

void set_camera_data_callback(undefined8 param_1)

{
  *(undefined8 *)PTR_camera_data_callback_00104280 = param_1;
  return;
}


// ==== FUNC open_camera @ 001020fc (fileoff-ish base 00100000)

undefined8 open_camera(undefined4 param_1)

{
  long lVar1;
  long lVar2;
  undefined *puVar3;
  undefined *puVar4;
  bool bVar5;
  int iVar6;
  uint uVar7;
  ulong uVar8;
  int iVar9;
  long lVar10;
  undefined8 uVar11;
  ulong uVar12;
  undefined8 *puVar13;
  undefined4 *puVar14;
  pthread_mutex_t *ppVar15;
  int *piVar16;
  long local_d0;
  uint local_c4;
  undefined4 local_c0;
  undefined4 local_bc;
  int iStack_b8;
  int iStack_b4;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  long local_78;
  
  lVar2 = tpidr_el0;
  local_78 = *(long *)(lVar2 + 0x28);
  local_c4 = 0;
  if (DAT_00105410 == '\x01') {
    uVar8 = __android_log_print(6,"zxw_ais_camera","%s. The camera is already turned on.\n",
                                "open_camera");
    uVar11 = 0;
    goto LAB_001022c4;
  }
  DAT_00105410 = 1;
  iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00105414,(pthread_mutexattr_t *)0x0);
  puVar3 = PTR_mutex_cam_idx_max_00104288;
  if (iVar6 == 0) {
    *(undefined4 *)PTR_mutex_cam_idx_max_00104288 = 0;
    __android_log_print(6,"zxw_ais_camera",
                        "success to init pthread cam_mutex for car camera test, cam_idx = %d.\n",0);
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_0010543c,(pthread_mutexattr_t *)0x0);
    uVar11 = 1;
    if (iVar6 != 0) goto LAB_00102280;
    *(undefined4 *)puVar3 = 1;
    __android_log_print(6,"zxw_ais_camera",
                        "success to init pthread cam_mutex for car camera test, cam_idx = %d.\n",1);
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00105464,(pthread_mutexattr_t *)0x0);
    uVar11 = 2;
    if (iVar6 != 0) goto LAB_00102280;
    *(undefined4 *)puVar3 = 2;
    __android_log_print(6,"zxw_ais_camera",
                        "success to init pthread cam_mutex for car camera test, cam_idx = %d.\n",2);
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_0010548c,(pthread_mutexattr_t *)0x0);
    uVar11 = 3;
    if (iVar6 != 0) goto LAB_00102280;
    *(undefined4 *)puVar3 = 3;
    __android_log_print(6,"zxw_ais_camera",
                        "success to init pthread cam_mutex for car camera test, cam_idx = %d.\n",3);
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_001054b4,(pthread_mutexattr_t *)0x0);
    uVar11 = 4;
    if (iVar6 != 0) goto LAB_00102280;
    *(undefined4 *)puVar3 = 4;
    __android_log_print(6,"zxw_ais_camera",
                        "success to init pthread cam_mutex for car camera test, cam_idx = %d.\n",4);
    PTR_carcam_event_callback_001053b0 = carcam_event_callback;
    DAT_001053a8 = param_1;
    DAT_001054e0 = fibo_carcam_init();
    if (DAT_001054e0 == 0) {
      uVar8 = __android_log_print(6,"zxw_ais_camera","failed to init for car camera test.\n");
      uVar11 = 0xfffffffd;
    }
    else {
      __android_log_print(6,"zxw_ais_camera",
                          "success to init for car camera test, ccam_hndl = %p.\n",DAT_001054e0);
      iVar6 = fibo_carcam_ioctl(DAT_001054e0,0,&local_c4,4);
      if ((iVar6 == 0) && (local_c4 != 0)) {
        uVar8 = __android_log_print(6,"zxw_ais_camera",
                                    "success to query inputs for car camera test, inputs_num = %d.\n"
                                    ,local_c4,0);
        if (local_c4 != 0) {
          uVar12 = 0;
          puVar14 = &DAT_001054e8;
          do {
            *puVar14 = (int)uVar12;
            __android_log_print(6,"zxw_ais_camera","start to open car camera, cam_idx = %d.\n",
                                uVar12 & 0xffffffff);
            iVar6 = fibo_carcam_ioctl(DAT_001054e0,1,puVar14,0x10);
            if (iVar6 != 0) {
              __android_log_print(6,"zxw_ais_camera",
                                  "failed to open camera for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
                                  ,uVar12 & 0xffffffff,iVar6);
              uVar11 = 0xfffffffb;
              goto LAB_0010268c;
            }
            uVar11 = *(undefined8 *)(puVar14 + 2);
            *(int *)PTR_opend_cam_idx_max_00104290 = (int)uVar12;
            uVar8 = __android_log_print(6,"zxw_ais_camera",
                                        "success to open camera for car camera test, cam_idx = %d, cam_hndl = %p.\n"
                                        ,uVar12 & 0xffffffff,uVar11);
            uVar11 = DAT_00101028;
            uVar12 = uVar12 + 1;
            puVar14 = puVar14 + 4;
          } while (uVar12 < local_c4);
          if (local_c4 != 0) {
            uVar12 = 0;
            puVar13 = &DAT_001054f0;
            do {
              local_80 = 0;
              local_c0 = (undefined4)uVar12;
              uStack_98 = 0;
              local_a0 = 0;
              uStack_88 = 0;
              uStack_90 = 0;
              uStack_a8 = 0;
              uStack_b0 = 0;
              local_bc = (undefined4)uVar11;
              iStack_b8 = (int)((ulong)uVar11 >> 0x20);
              iStack_b4 = 0;
              iVar6 = fibo_carcam_ioctl(DAT_001054e0,3,&local_c0,0x48);
              if (iVar6 != 0) {
                __android_log_print(6,"zxw_ais_camera",
                                    "failed to set camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
                                    ,uVar12 & 0xffffffff,iVar6);
                uVar11 = 0xfffffffa;
                goto LAB_0010268c;
              }
              uVar8 = __android_log_print(6,"zxw_ais_camera",
                                          "success to set camera resolution for car camera test, cam_idx = %d, cam_hndl = %p.\n"
                                          ,uVar12 & 0xffffffff,*puVar13);
              uVar12 = uVar12 + 1;
              puVar13 = puVar13 + 2;
            } while (uVar12 < local_c4);
            if (local_c4 != 0) {
              uVar12 = 0;
              piVar16 = &DAT_0010553c;
              puVar13 = &DAT_001054f0;
              do {
                local_c0 = (undefined4)uVar12;
                local_bc = 1;
                uStack_90 = 0;
                uStack_98 = 0;
                local_80 = 0;
                uStack_88 = 0;
                uStack_b0 = 0;
                iStack_b8 = 0;
                iStack_b4 = 0;
                local_a0 = 0;
                uStack_a8 = 0;
                iVar6 = fibo_carcam_ioctl(DAT_001054e0,4,&local_c0,0x48);
                if (iVar6 != 0) {
                  __android_log_print(6,"zxw_ais_camera",
                                      "failed to get camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
                                      ,uVar12 & 0xffffffff,iVar6);
                  uVar11 = 0xfffffff9;
                  goto LAB_0010268c;
                }
                lVar10 = *(long *)(PTR_g_surface_display_00104298 + uVar12 * 8);
                piVar16[-1] = iStack_b8;
                *piVar16 = iStack_b4;
                iVar6 = iStack_b8;
                iVar9 = iStack_b4;
                if ((lVar10 != 0) && (lVar10 = (&DAT_001053b8)[uVar12], lVar10 != 0)) {
                  lVar1 = lVar10 + 0x10;
                  local_d0 = lVar1;
                  (**(code **)(lVar10 + 0x38))(lVar1);
                  uVar11 = surface_display_init((sp *)&local_d0,piVar16[-1],*piVar16);
                  *(undefined8 *)(PTR_g_surface_display_00104298 + uVar12 * 8) = uVar11;
                  (**(code **)(lVar10 + 0x40))(lVar1);
                  iVar6 = piVar16[-1];
                  iVar9 = *piVar16;
                }
                __android_log_print(6,"zxw_ais_camera",
                                    "g_res_info[cam_idx].width %d, g_res_info[cam_idx].height %d\n",
                                    iVar6,iVar9);
                uVar8 = __android_log_print(6,"zxw_ais_camera",
                                            "success to get camera resolution for car camera test, cam_idx = %d, cam_hndl = %p, width = %d, height = %d.\n"
                                            ,uVar12 & 0xffffffff,*puVar13,iStack_b8,iStack_b4);
                puVar4 = PTR_started_cam_idx_max_001042a0;
                uVar12 = uVar12 + 1;
                piVar16 = piVar16 + 2;
                puVar13 = puVar13 + 2;
              } while (uVar12 < local_c4);
              if (local_c4 != 0) {
                uVar12 = 0;
                puVar13 = &DAT_001054f0;
                do {
                  iVar6 = fibo_carcam_ioctl(DAT_001054e0,5,puVar13,8);
                  if (iVar6 != 0) {
                    __android_log_print(6,"zxw_ais_camera",
                                        "failed to start stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
                                        ,uVar12 & 0xffffffff,*puVar13,iVar6);
                    uVar7 = *(uint *)puVar4;
                    uVar8 = (ulong)uVar7;
                    if ((int)uVar7 < 0) {
                      uVar11 = 0xfffffff8;
                    }
                    else {
                      ppVar15 = (pthread_mutex_t *)(&DAT_00105414 + uVar8 * 0x28);
                      puVar13 = &DAT_001054f0 + uVar8 * 2;
                      uVar11 = 0xfffffff8;
                      do {
                        pthread_mutex_lock(ppVar15);
                        iVar6 = fibo_carcam_ioctl(DAT_001054e0,6,puVar13,8);
                        if (iVar6 != 0) {
                          __android_log_print(6,"zxw_ais_camera",
                                              "failed to stop stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
                                              ,uVar8 & 0xffffffff,*puVar13,iVar6);
                        }
                        pthread_mutex_unlock(ppVar15);
                        puVar13 = puVar13 + -2;
                        ppVar15 = ppVar15 + -1;
                        bVar5 = 0 < (long)uVar8;
                        uVar8 = uVar8 - 1;
                      } while (bVar5);
                    }
LAB_0010268c:
                    uVar8 = (ulong)*(uint *)PTR_opend_cam_idx_max_00104290;
                    if (-1 < (int)*(uint *)PTR_opend_cam_idx_max_00104290) {
                      ppVar15 = (pthread_mutex_t *)(&DAT_00105414 + uVar8 * 0x28);
                      puVar13 = &DAT_001054f0 + uVar8 * 2;
                      do {
                        pthread_mutex_lock(ppVar15);
                        iVar6 = fibo_carcam_ioctl(DAT_001054e0,2,puVar13,8);
                        if (iVar6 != 0) {
                          __android_log_print(6,"zxw_ais_camera",
                                              "failed to close camera for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
                                              ,uVar8 & 0xffffffff,*puVar13,iVar6);
                        }
                        pthread_mutex_unlock(ppVar15);
                        puVar13 = puVar13 + -2;
                        ppVar15 = ppVar15 + -1;
                        bVar5 = 0 < (long)uVar8;
                        uVar8 = uVar8 - 1;
                      } while (bVar5);
                    }
                    goto LAB_00102524;
                  }
                  uVar11 = *puVar13;
                  *(int *)puVar4 = (int)uVar12;
                  uVar8 = __android_log_print(6,"zxw_ais_camera",
                                              "success to start stream for car camera test, cam_idx = %d, cam_hndl = %p.\n"
                                              ,uVar12 & 0xffffffff,uVar11);
                  uVar12 = uVar12 + 1;
                  puVar13 = puVar13 + 2;
                } while (uVar12 < local_c4);
              }
            }
          }
        }
        uVar11 = 0;
        DAT_00105410 = '\x01';
        goto LAB_001022c4;
      }
      __android_log_print(6,"zxw_ais_camera",
                          "failed to query inputs for car camera test, inputs_num = %d, ccam_res = 0x%08x.\n"
                          ,local_c4,iVar6);
      uVar11 = 0xfffffffc;
LAB_00102524:
      uVar8 = fibo_carcam_deinit(DAT_001054e0);
    }
  }
  else {
    uVar11 = 0;
LAB_00102280:
    uVar8 = __android_log_print(6,"zxw_ais_camera",
                                "failed to init pthread cam_mutex for car camera test, cam_idx = %d.\n"
                                ,uVar11);
    uVar11 = 0xffffffff;
  }
  if (-1 < (int)*(uint *)puVar3) {
    lVar10 = (ulong)*(uint *)puVar3 * 0x28;
    do {
      uVar7 = pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00105414 + lVar10));
      uVar8 = (ulong)uVar7;
      bVar5 = lVar10 != 0;
      lVar10 = lVar10 + -0x28;
    } while (bVar5);
  }
  DAT_00105410 = '\0';
LAB_001022c4:
  if (*(long *)(lVar2 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar8);
  }
  return uVar11;
}


// ==== FUNC carcam_event_callback @ 0010286c (fileoff-ish base 00100000)

/* carcam_event_callback(void*, ccam_event_t, void*, int) */

undefined8 carcam_event_callback(ulong param_1,int param_2,long param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  uint uVar4;
  undefined8 uVar5;
  ulong uVar6;
  long lVar7;
  ulong uVar8;
  long lVar9;
  long local_d0;
  ulong local_c8;
  long local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  ulong uStack_a8;
  void *local_a0;
  long local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  ulong local_78;
  void *local_70;
  long local_68;
  
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  if (DAT_001054f0 == param_3) {
    uVar4 = 0;
  }
  else if (DAT_00105500 == param_3) {
    uVar4 = 1;
  }
  else if (DAT_00105510 == param_3) {
    uVar4 = 2;
  }
  else if (DAT_00105520 == param_3) {
    uVar4 = 3;
  }
  else {
    uVar4 = 4;
    if (DAT_00105530 != param_3) {
      uVar4 = 0xffffffff;
    }
  }
  if ((((DAT_00105410 == '\x01') && (-1 < (int)uVar4)) && (param_2 != 4)) && (param_2 != 2)) {
    if (param_2 == 1) {
      pthread_mutex_lock((pthread_mutex_t *)(&DAT_00105414 + (ulong)uVar4 * 0x28));
      local_80 = 0;
      local_78 = 0;
      local_70 = (void *)0x0;
      uStack_88 = 500000000;
      local_90 = param_3;
      iVar3 = fibo_carcam_ioctl(param_1,9,&local_90,0x28);
      if (iVar3 == 0) {
        uVar8 = (ulong)uVar4;
        if ((DAT_00105560 & 1) == 0) {
          DAT_00105560 = 1;
          system("echo 1612800 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq");
        }
        uVar6 = (ulong)local_80._4_4_;
        iVar3 = (&DAT_00105538)[uVar8 * 2];
        *(uint *)(&DAT_00105574 + (long)(int)local_80 * 4) = local_80._4_4_;
        if ((iVar3 == 0x2d0) &&
           ((iVar3 = (&DAT_0010553c)[uVar8 * 2], iVar3 == 0x240 || (iVar3 == 0x1e0)))) {
          fibo_process_cvbs(local_70,0x2d0,iVar3,uVar6,&DAT_00105588);
        }
        else {
          DAT_00105588 = '\0';
        }
        if (*(code **)PTR_camera_data_callback_00104280 != (code *)0x0) {
          uStack_b8 = uStack_88;
          local_c0 = local_90;
          uStack_a8 = local_78;
          uStack_b0 = local_80;
          local_a0 = local_70;
          (**(code **)PTR_camera_data_callback_00104280)(&local_c0);
        }
        puVar2 = PTR_g_surface_display_00104298;
        if ((*(long *)(PTR_g_surface_display_00104298 + uVar8 * 8) == 0) &&
           (lVar9 = (&DAT_001053b8)[uVar8], lVar9 != 0)) {
          lVar7 = lVar9 + 0x10;
          local_d0 = lVar7;
          (**(code **)(lVar9 + 0x38))(lVar7);
          uVar5 = surface_display_init
                            ((sp *)&local_d0,(&DAT_00105538)[uVar8 * 2],(&DAT_0010553c)[uVar8 * 2]);
          *(undefined8 *)(puVar2 + uVar8 * 8) = uVar5;
          (**(code **)(lVar9 + 0x40))(lVar7);
        }
        if (DAT_00105588 == '\0') {
          lVar7 = (&DAT_001053b8)[uVar8];
          lVar9 = lVar7 + 0x10;
          local_d0 = 0;
          if (lVar7 == 0) {
            surface_display_show
                      ((sp *)&local_d0,*(surface_display_stuct **)(puVar2 + uVar8 * 8),local_70,
                       uVar6);
          }
          else {
            local_d0 = lVar9;
            (**(code **)(lVar7 + 0x38))(lVar9);
            surface_display_show
                      ((sp *)&local_d0,*(surface_display_stuct **)(puVar2 + uVar8 * 8),local_70,
                       uVar6);
            (**(code **)(lVar7 + 0x40))(lVar9);
          }
        }
        local_d0 = local_90;
        local_c8 = local_78 & 0xffffffff;
        iVar3 = fibo_carcam_ioctl(param_1,10,&local_d0,0x10);
        if (iVar3 != 0) {
          __android_log_print(6,"zxw_ais_camera",
                              "failed to release frame for cam_hndl = %p, frame_idx = %d.\n",
                              local_d0,local_c8 & 0xffffffff);
        }
      }
      else {
        __android_log_print(6,"zxw_ais_camera","failed to get frame for cam_hndl = %p.\n",local_90);
      }
      uVar4 = pthread_mutex_unlock((pthread_mutex_t *)(&DAT_00105414 + (ulong)uVar4 * 0x28));
      param_1 = (ulong)uVar4;
    }
    else {
      param_1 = __android_log_print(6,"zxw_ais_camera","received unsupported event: %d.\n");
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(param_1);
  }
  return 0;
}


// ==== FUNC surface_display_init @ 00102bc8 (fileoff-ish base 00100000)

/* surface_display_init(android::sp<ANativeWindow> const&, int, int) */

uint * surface_display_init(sp *param_1,int param_2,int param_3)

{
  uint uVar1;
  uint *puVar2;
  long lVar3;
  uint uVar4;
  
  puVar2 = malloc(0x18);
  if (puVar2 == (uint *)0x0) {
    __android_log_print(6,"zxw_ais_camera","surface_display_init malloc fail\n");
  }
  uVar1 = param_2 + 1U & 0xfffffffe;
  uVar4 = param_3 + 1U & 0xfffffffe;
  lVar3 = *(long *)param_1;
  *puVar2 = uVar1;
  puVar2[1] = uVar4;
  puVar2[2] = 0x11;
  if (lVar3 != 0) {
    (**(code **)(lVar3 + 0x28))(lVar3);
  }
  DAT_0010556c = 0;
  DAT_00105570 = 0;
  if ((param_2 == 0x2d0) && ((param_3 == 0x240 || (param_3 == 0x1e0)))) {
    uVar4 = uVar4 - 10;
    DAT_0010556c = 1;
    DAT_00105570 = 1;
  }
  (**(code **)(lVar3 + 0x98))(lVar3,0xd,4);
  (**(code **)(lVar3 + 0x98))(lVar3,0x1e,0x333);
  (**(code **)(lVar3 + 0x98))(lVar3,10,2);
  (**(code **)(lVar3 + 0x98))(lVar3,8,uVar1,uVar4);
  (**(code **)(lVar3 + 0x98))(lVar3,9,0x11);
  (**(code **)(lVar3 + 0x30))(lVar3);
  return puVar2;
}


// ==== FUNC close_camera @ 00102d0c (fileoff-ish base 00100000)

ulong close_camera(ulong param_1)

{
  bool bVar1;
  int iVar2;
  uint uVar3;
  char *pcVar4;
  ulong uVar5;
  long lVar6;
  pthread_mutex_t *ppVar7;
  undefined8 *puVar8;
  
  if (DAT_00105410 == '\x01') {
    DAT_00105410 = '\0';
    PTR_carcam_event_callback_001053b0 = (undefined *)0x0;
    if (DAT_00105560 == '\x01') {
      DAT_00105560 = '\0';
      system("echo 614400 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq");
    }
    uVar5 = (ulong)*(uint *)PTR_started_cam_idx_max_001042a0;
    if (-1 < (int)*(uint *)PTR_started_cam_idx_max_001042a0) {
      ppVar7 = (pthread_mutex_t *)(&DAT_00105414 + uVar5 * 0x28);
      puVar8 = &DAT_001054f0 + uVar5 * 2;
      do {
        pthread_mutex_lock(ppVar7);
        iVar2 = fibo_carcam_ioctl(DAT_001054e0,6,puVar8,8);
        if (iVar2 != 0) {
          __android_log_print(6,"zxw_ais_camera",
                              "failed to stop stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
                              ,uVar5 & 0xffffffff,*puVar8,iVar2);
        }
        pthread_mutex_unlock(ppVar7);
        puVar8 = puVar8 + -2;
        ppVar7 = ppVar7 + -1;
        bVar1 = 0 < (long)uVar5;
        uVar5 = uVar5 - 1;
      } while (bVar1);
    }
    uVar5 = (ulong)*(uint *)PTR_opend_cam_idx_max_00104290;
    if (-1 < (int)*(uint *)PTR_opend_cam_idx_max_00104290) {
      ppVar7 = (pthread_mutex_t *)(&DAT_00105414 + uVar5 * 0x28);
      puVar8 = &DAT_001054f0 + uVar5 * 2;
      do {
        pthread_mutex_lock(ppVar7);
        iVar2 = fibo_carcam_ioctl(DAT_001054e0,2,puVar8,8);
        if (iVar2 == 0) {
          pcVar4 = "success to close camera, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n";
        }
        else {
          pcVar4 = "failed to close camera, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n";
        }
        __android_log_print(6,"zxw_ais_camera",pcVar4,uVar5 & 0xffffffff,*puVar8,iVar2);
        pthread_mutex_unlock(ppVar7);
        puVar8 = puVar8 + -2;
        ppVar7 = ppVar7 + -1;
        bVar1 = 0 < (long)uVar5;
        uVar5 = uVar5 - 1;
      } while (bVar1);
    }
    param_1 = fibo_carcam_deinit(DAT_001054e0);
    if (-1 < (int)*(uint *)PTR_mutex_cam_idx_max_00104288) {
      lVar6 = (ulong)*(uint *)PTR_mutex_cam_idx_max_00104288 * 0x28;
      do {
        uVar3 = pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00105414 + lVar6));
        param_1 = (ulong)uVar3;
        bVar1 = lVar6 != 0;
        lVar6 = lVar6 + -0x28;
      } while (bVar1);
    }
    DAT_00105564 = 0;
  }
  return param_1;
}


// ==== FUNC adjust_colors @ 00102f0c (fileoff-ish base 00100000)

void adjust_colors(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4,
                  undefined4 param_5,undefined4 param_6)

{
  long lVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 local_70;
  undefined8 local_6c;
  undefined8 uStack_64;
  undefined8 local_5c;
  undefined8 uStack_54;
  undefined8 local_4c;
  undefined8 uStack_44;
  undefined8 local_3c;
  undefined8 uStack_34;
  undefined4 local_2c;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  if (DAT_00105410 != '\x01') goto LAB_00103018;
  local_2c = 0;
  uStack_34 = 0;
  local_3c = 0;
  uStack_44 = 0;
  local_4c = 0;
  uStack_54 = 0;
  local_5c = 0;
  uStack_64 = 0;
  local_6c = 0;
  uVar3 = 6;
  switch(param_6) {
  case 0:
    break;
  case 1:
    uVar3 = 7;
    param_1 = param_2;
    break;
  case 2:
    uVar3 = 8;
    param_1 = param_3;
    break;
  case 3:
    uVar3 = 9;
    param_1 = param_4;
    break;
  default:
    goto switchD_00102f80_default;
  }
  local_6c = CONCAT44(param_1,uVar3);
switchD_00102f80_default:
  local_70 = param_5;
  iVar2 = fibo_carcam_ioctl(DAT_001054e0,3,&local_70,0x48);
  if (iVar2 == 0) {
    __android_log_print(6,"zxw_ais_camera","success to set camera brightness , cam_idx = %d\n",
                        param_5);
  }
  else {
    __android_log_print(6,"zxw_ais_camera",
                        "failed to set camera brightness , cam_idx = %d, ccam_res = 0x%08x.\n",
                        param_5,iVar2);
  }
LAB_00103018:
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC set_camera_left_right_mirror @ 00103040 (fileoff-ish base 00100000)

void set_camera_left_right_mirror(undefined1 param_1)

{
  DAT_00105568 = param_1;
  return;
}


// ==== FUNC set_surface @ 00103050 (fileoff-ish base 00100000)

void set_surface(android *param_1,undefined8 param_2,_JNIEnv *param_3,int param_4)

{
  long *plVar1;
  int iVar2;
  int iVar3;
  long lVar4;
  undefined *puVar5;
  undefined8 uVar6;
  char *pcVar7;
  long lVar8;
  void *pvVar9;
  long lVar10;
  long *local_60;
  long local_58;
  
  lVar4 = tpidr_el0;
  local_58 = *(long *)(lVar4 + 0x28);
  pcVar7 = "set_surface, index %d";
  __android_log_print(6,"zxw_ais_camera");
  if (param_3 == (_JNIEnv *)0x0) {
    pcVar7 = "surface is invalid";
  }
  else {
    if (4 < param_4) {
      __android_log_print(6,"zxw_ais_camera","set_surface failed, index must < %d",5);
      goto LAB_00103210;
    }
    android::android_view_Surface_getSurface(param_1,param_3,(_jobject *)pcVar7);
    plVar1 = &DAT_001053b8 + param_4;
    pvVar9 = (void *)*plVar1;
    if (pvVar9 != (void *)0x0) {
      android::RefBase::decStrong(pvVar9);
    }
    if (pvVar9 != (void *)*plVar1) {
      android::sp_report_race();
    }
    *plVar1 = (long)local_60;
    if ((local_60 == (long *)0x0) ||
       (android::Surface::getIGraphicBufferProducer(), local_60 == (long *)0x0)) {
      pcVar7 = "set surface failed!";
    }
    else {
      lVar10 = (long)param_4;
      android::RefBase::decStrong((void *)((long)local_60 + *(long *)(*local_60 + -0x18)));
      puVar5 = PTR_g_surface_display_00104298;
      iVar2 = (&DAT_00105538)[lVar10 * 2];
      if (iVar2 != 0) {
        iVar3 = (&DAT_0010553c)[lVar10 * 2];
        if (iVar3 != 0) {
          if (*(void **)(PTR_g_surface_display_00104298 + lVar10 * 8) != (void *)0x0) {
            free(*(void **)(PTR_g_surface_display_00104298 + lVar10 * 8));
          }
          lVar8 = *plVar1;
          plVar1 = (long *)(lVar8 + 0x10);
          local_60 = (long *)0x0;
          if (lVar8 == 0) {
            uVar6 = surface_display_init((sp *)&local_60,iVar2,iVar3);
            *(undefined8 *)(puVar5 + lVar10 * 8) = uVar6;
          }
          else {
            local_60 = plVar1;
            (**(code **)(lVar8 + 0x38))(plVar1);
            uVar6 = surface_display_init
                              ((sp *)&local_60,(&DAT_00105538)[lVar10 * 2],
                               (&DAT_0010553c)[lVar10 * 2]);
            *(undefined8 *)(puVar5 + lVar10 * 8) = uVar6;
            (**(code **)(lVar8 + 0x40))(plVar1);
          }
        }
      }
      pcVar7 = "set surface success!";
    }
  }
  __android_log_print(6,"zxw_ais_camera",pcVar7);
LAB_00103210:
  if (*(long *)(lVar4 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC delete_surface @ 00103244 (fileoff-ish base 00100000)

void delete_surface(int param_1)

{
  long *plVar1;
  undefined *puVar2;
  int iVar3;
  void *pvVar4;
  long lVar5;
  
  __android_log_print(6,"zxw_ais_camera","delete_surface, index %d",param_1);
  if (4 < param_1) {
    __android_log_print(6,"zxw_ais_camera","delete_surface failed, index must < %d",5);
    return;
  }
  lVar5 = (long)param_1;
  if (DAT_00105410 == '\x01') {
    pthread_mutex_lock((pthread_mutex_t *)(&DAT_00105414 + lVar5 * 0x28));
    iVar3 = fibo_carcam_ioctl(DAT_001054e0,6,&DAT_001054f0 + lVar5 * 2,8);
    if (iVar3 != 0) {
      __android_log_print(6,"zxw_ais_camera",
                          "failed to stop stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
                          ,param_1,(&DAT_001054f0)[lVar5 * 2],iVar3);
    }
    pthread_mutex_unlock((pthread_mutex_t *)(&DAT_00105414 + lVar5 * 0x28));
  }
  puVar2 = PTR_g_surface_display_00104298;
  if (*(void **)(PTR_g_surface_display_00104298 + lVar5 * 8) != (void *)0x0) {
    free(*(void **)(PTR_g_surface_display_00104298 + lVar5 * 8));
  }
  plVar1 = &DAT_001053b8 + lVar5;
  *(undefined8 *)(puVar2 + lVar5 * 8) = 0;
  pvVar4 = (void *)*plVar1;
  if (pvVar4 != (void *)0x0) {
    android::RefBase::decStrong(pvVar4);
  }
  if (pvVar4 != (void *)*plVar1) {
    android::sp_report_race();
  }
  *plVar1 = 0;
  return;
}


// ==== FUNC get_frame_count @ 00103394 (fileoff-ish base 00100000)

undefined4 get_frame_count(uint param_1)

{
  if (param_1 < 5) {
    return *(undefined4 *)(&DAT_00105574 + (ulong)param_1 * 4);
  }
  return 0xffffffff;
}


// ==== FUNC set_sensor_output_fmt @ 001033b8 (fileoff-ish base 00100000)

void set_sensor_output_fmt(undefined4 param_1)

{
  __android_log_print(6,"zxw_ais_camera","set_sensor_output_fmt  fmt : %d",param_1);
  DAT_00105564 = param_1;
  return;
}


// ==== FUNC surface_display_show @ 00103400 (fileoff-ish base 00100000)

/* surface_display_show(android::sp<ANativeWindow> const&, surface_display_stuct*, void*, unsigned
   long) */

undefined8
surface_display_show(sp *param_1,surface_display_stuct *param_2,void *param_3,ulong param_4)

{
  byte *pbVar1;
  int iVar2;
  byte bVar3;
  byte bVar4;
  char cVar5;
  char cVar6;
  byte bVar7;
  byte bVar8;
  char cVar9;
  char cVar10;
  byte bVar11;
  byte bVar12;
  byte bVar13;
  long lVar14;
  undefined *puVar15;
  int iVar16;
  int iVar17;
  int iVar18;
  int iVar19;
  char *pcVar20;
  char *pcVar21;
  byte *pbVar22;
  char *pcVar23;
  byte *pbVar24;
  int iVar25;
  uint uVar26;
  int iVar27;
  int iVar28;
  int iVar29;
  int iVar30;
  int iVar31;
  long lVar32;
  GraphicBufferMapper *this;
  undefined8 uVar33;
  char *pcVar34;
  byte *pbVar35;
  char *pcVar36;
  byte *pbVar37;
  void *local_88;
  undefined8 local_80;
  char *local_78;
  long local_70;
  long local_68;
  
  lVar14 = tpidr_el0;
  local_68 = *(long *)(lVar14 + 0x28);
  lVar32 = *(long *)param_1;
  if (lVar32 == 0) {
    uVar33 = 0xffffffff;
    goto LAB_001034e4;
  }
  (**(code **)(lVar32 + 0x28))(lVar32);
  local_78 = (char *)0x0;
  local_70 = 0;
  if (((param_2 == (surface_display_stuct *)0x0) || (param_3 == (void *)0x0)) ||
     (*(long *)param_1 == 0)) {
LAB_001034cc:
    uVar33 = 0xffffffff;
  }
  else {
    pthread_mutex_lock((pthread_mutex_t *)PTR_sLock_001042a8);
    puVar15 = PTR_sInstance_001042b0;
    this = *(GraphicBufferMapper **)PTR_sInstance_001042b0;
    if (this == (GraphicBufferMapper *)0x0) {
      this = operator_new(0x10);
      android::GraphicBufferMapper::GraphicBufferMapper(this);
      *(GraphicBufferMapper **)puVar15 = this;
    }
    pthread_mutex_unlock((pthread_mutex_t *)PTR_sLock_001042a8);
    iVar16 = (**(code **)(lVar32 + 0x78))(lVar32,&local_70);
    if (iVar16 != 0) {
      __android_log_print(6,"zxw_ais_camera","Surface::dequeueBuffer returned error");
      goto LAB_001034cc;
    }
    local_80 = *(undefined8 *)(local_70 + 0x38);
    local_88 = (void *)0x0;
    android::GraphicBufferMapper::lock
              ((native_handle *)this,(uint)*(undefined8 *)(local_70 + 0x60),(Rect *)0x30,&local_88,
               (int *)&local_78,(int *)0x0);
    iVar16 = *(int *)param_2;
    iVar28 = *(int *)(param_2 + 4);
    iVar2 = *(int *)(local_70 + 0x40);
    if (DAT_00105564 == 1) {
      if (DAT_00105568 == '\0') {
        yuyv_to_nv12(param_3,local_78,iVar16,iVar28,iVar2);
      }
      else if (0 < iVar28) {
        iVar19 = iVar16 * 4;
        iVar29 = iVar2 * iVar28;
        iVar25 = 0;
        iVar27 = 0;
        iVar30 = iVar2;
        iVar31 = iVar19;
        iVar17 = iVar16 * 2;
        do {
          if (0 < iVar16) {
            iVar18 = 0;
            pcVar21 = (char *)((long)param_3 + (long)iVar17 + -2);
            pcVar34 = (char *)((long)param_3 + (long)iVar31 + -2);
            pcVar20 = local_78 + (long)iVar29 + 1;
            pcVar23 = local_78 + (long)iVar30 + 1;
            pcVar36 = local_78 + (long)iVar25 + 1;
            do {
              bVar3 = pcVar21[1];
              iVar18 = iVar18 + 4;
              bVar7 = pcVar21[-1];
              bVar4 = pcVar34[1];
              bVar8 = pcVar34[-1];
              cVar5 = *pcVar21;
              cVar9 = pcVar21[-2];
              cVar6 = *pcVar34;
              cVar10 = pcVar34[-2];
              pcVar21 = pcVar21 + -4;
              pcVar34 = pcVar34 + -4;
              pcVar36[-1] = cVar5;
              *pcVar36 = cVar9;
              pcVar23[-1] = cVar6;
              *pcVar23 = cVar10;
              pcVar20[-1] = (char)((uint)bVar4 + (uint)bVar3 >> 1);
              *pcVar20 = (char)((uint)bVar8 + (uint)bVar7 >> 1);
              pcVar20 = pcVar20 + 2;
              pcVar23 = pcVar23 + 2;
              pcVar36 = pcVar36 + 2;
            } while (iVar18 < iVar16 * 2);
          }
          iVar27 = iVar27 + 2;
          iVar17 = iVar17 + iVar19;
          iVar31 = iVar31 + iVar19;
          iVar25 = iVar25 + iVar2 * 2;
          iVar30 = iVar30 + iVar2 * 2;
          iVar29 = iVar29 + iVar2;
        } while (iVar27 < iVar28);
      }
    }
    else if (DAT_00105568 == '\0') {
      uyvy_to_nv12(param_3,local_78,iVar16,iVar28,iVar2);
    }
    else {
      uVar26 = 8;
      if (DAT_0010556c == '\0') {
        uVar26 = 0;
      }
      iVar27 = -2;
      if (DAT_00105570 == '\0') {
        iVar27 = 0;
      }
      iVar27 = iVar27 + iVar28;
      if ((int)uVar26 < iVar27) {
        iVar28 = -8;
        if (DAT_0010556c == '\0') {
          iVar28 = 0;
        }
        iVar29 = iVar16 * 2;
        iVar25 = 0;
        iVar17 = iVar29 * (uVar26 | 1);
        iVar31 = iVar29 * (uVar26 | 2);
        iVar30 = (iVar27 + iVar28) * iVar2;
        iVar28 = iVar2;
        do {
          if (0 < iVar16) {
            iVar19 = 0;
            pbVar22 = (byte *)((long)param_3 + (long)iVar17 + -2);
            pbVar35 = (byte *)((long)param_3 + (long)iVar31 + -2);
            pcVar21 = local_78 + (long)iVar30 + 1;
            pbVar24 = (byte *)(local_78 + (long)iVar28 + 1);
            pbVar37 = (byte *)(local_78 + (long)iVar25 + 1);
            do {
              pbVar1 = pbVar22 + 1;
              iVar19 = iVar19 + 4;
              bVar3 = *pbVar22;
              bVar8 = pbVar22[-2];
              bVar4 = *pbVar35;
              bVar11 = pbVar35[-2];
              bVar12 = pbVar22[-1];
              pbVar22 = pbVar22 + -4;
              bVar7 = pbVar35[1];
              bVar13 = pbVar35[-1];
              pbVar37[-1] = *pbVar1;
              pbVar35 = pbVar35 + -4;
              *pbVar37 = bVar12;
              pbVar24[-1] = bVar7;
              *pbVar24 = bVar13;
              pcVar21[-1] = (char)((uint)bVar4 + (uint)bVar3 >> 1);
              *pcVar21 = (char)((uint)bVar11 + (uint)bVar8 >> 1);
              pcVar21 = pcVar21 + 2;
              pbVar24 = pbVar24 + 2;
              pbVar37 = pbVar37 + 2;
            } while (iVar19 < iVar29);
          }
          uVar26 = uVar26 + 2;
          iVar17 = iVar17 + iVar16 * 4;
          iVar31 = iVar31 + iVar16 * 4;
          iVar25 = iVar25 + iVar2 * 2;
          iVar28 = iVar28 + iVar2 * 2;
          iVar30 = iVar30 + iVar2;
        } while ((int)uVar26 < iVar27);
      }
    }
    iVar16 = (**(code **)(lVar32 + 0xb0))(lVar32,local_70,0xffffffff);
    if (iVar16 != 0) {
      __android_log_print(6,"zxw_ais_camera","Surface::queueBuffer returned error");
    }
    android::GraphicBufferMapper::unlock((native_handle *)this);
    uVar33 = 0;
  }
  (**(code **)(lVar32 + 0x30))(lVar32);
LAB_001034e4:
  if (*(long *)(lVar14 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar33;
}


// ==== FUNC yuyv_to_nv12 @ 001037d0 (fileoff-ish base 00100000)

/* yuyv_to_nv12(char*, char*, int, int, int) */

void yuyv_to_nv12(char *param_1,char *param_2,int param_3,int param_4,int param_5)

{
  uint uVar1;
  char *pcVar2;
  char *pcVar3;
  byte bVar4;
  char cVar5;
  byte bVar6;
  byte bVar7;
  char cVar8;
  char cVar9;
  byte bVar10;
  long lVar11;
  char *pcVar12;
  int iVar13;
  int iVar14;
  int iVar15;
  int iVar16;
  int iVar17;
  char *pcVar18;
  char *pcVar19;
  long lVar20;
  ulong uVar21;
  
  if (0 < param_4) {
    iVar16 = param_5 * param_4;
    iVar13 = 0;
    iVar14 = 0;
    iVar15 = 0;
    iVar17 = param_5;
    uVar1 = param_3 * 2;
    do {
      if (0 < param_3) {
        lVar11 = 0;
        lVar20 = (ulong)uVar1 << 0x20;
        pcVar12 = param_2 + (long)iVar16 + 1;
        pcVar18 = param_2 + (long)iVar17 + 1;
        pcVar19 = param_2 + (long)iVar13 + 1;
        do {
          uVar21 = lVar20 >> 0x20;
          pcVar2 = param_1 + lVar11 + iVar14;
          pcVar3 = param_1 + lVar11 + (int)uVar1;
          lVar11 = lVar11 + 4;
          lVar20 = lVar20 + 0x400000000;
          bVar10 = param_1[uVar21 | 1];
          bVar4 = pcVar2[1];
          cVar5 = pcVar2[2];
          bVar6 = pcVar2[3];
          bVar7 = pcVar3[3];
          cVar8 = *pcVar3;
          cVar9 = pcVar3[2];
          pcVar19[-1] = *pcVar2;
          *pcVar19 = cVar5;
          pcVar18[-1] = cVar8;
          *pcVar18 = cVar9;
          pcVar12[-1] = (char)((uint)bVar7 + (uint)bVar6 >> 1);
          *pcVar12 = (char)((uint)bVar10 + (uint)bVar4 >> 1);
          pcVar12 = pcVar12 + 2;
          pcVar18 = pcVar18 + 2;
          pcVar19 = pcVar19 + 2;
        } while ((int)lVar11 < param_3 * 2);
      }
      iVar15 = iVar15 + 2;
      iVar14 = iVar14 + param_3 * 4;
      uVar1 = uVar1 + param_3 * 4;
      iVar13 = iVar13 + param_5 * 2;
      iVar17 = iVar17 + param_5 * 2;
      iVar16 = iVar16 + param_5;
    } while (iVar15 < param_4);
  }
  return;
}


// ==== FUNC uyvy_to_nv12 @ 001038f8 (fileoff-ish base 00100000)

/* uyvy_to_nv12(char*, char*, int, int, int) */

void uyvy_to_nv12(char *param_1,char *param_2,int param_3,int param_4,int param_5)

{
  byte *pbVar1;
  byte bVar2;
  byte bVar3;
  byte bVar4;
  byte bVar5;
  char cVar6;
  byte bVar7;
  byte bVar8;
  uint uVar9;
  uint uVar10;
  long lVar11;
  char *pcVar12;
  uint uVar13;
  int iVar14;
  int iVar15;
  int iVar16;
  int iVar17;
  byte *pbVar18;
  long lVar19;
  char *pcVar20;
  long lVar21;
  ulong uVar22;
  
  uVar13 = 8;
  if (DAT_0010556c == '\0') {
    uVar13 = 0;
  }
  iVar14 = -2;
  if (DAT_00105570 == '\0') {
    iVar14 = 0;
  }
  if ((int)uVar13 < iVar14 + param_4) {
    iVar16 = -8;
    if (DAT_0010556c == '\0') {
      iVar16 = 0;
    }
    iVar15 = 0;
    iVar17 = (iVar16 + iVar14 + param_4) * param_5;
    uVar9 = uVar13 * param_3 * 2;
    uVar10 = (uVar13 | 1) * param_3 * 2;
    iVar16 = param_5;
    do {
      if (0 < param_3) {
        lVar11 = 0;
        pcVar12 = param_2 + (long)iVar17 + 1;
        lVar19 = (ulong)uVar9 << 0x20;
        lVar21 = (ulong)uVar10 << 0x20;
        pbVar18 = (byte *)(param_2 + (long)iVar16 + 1);
        pcVar20 = param_2 + (long)iVar15 + 1;
        do {
          uVar22 = lVar19 >> 0x20;
          pbVar1 = (byte *)(param_1 + lVar11 + (long)(int)uVar10 + 2);
          bVar4 = param_1[lVar11 + (int)uVar9];
          bVar8 = pbVar1[-2];
          bVar2 = *pbVar1;
          bVar5 = param_1[uVar22 | 2];
          lVar11 = lVar11 + 4;
          cVar6 = param_1[uVar22 | 3];
          bVar7 = param_1[lVar21 >> 0x20 | 1];
          lVar19 = lVar19 + 0x400000000;
          bVar3 = pbVar1[1];
          pcVar20[-1] = param_1[uVar22 | 1];
          *pcVar20 = cVar6;
          pbVar18[-1] = bVar7;
          lVar21 = lVar21 + 0x400000000;
          *pbVar18 = bVar3;
          *pcVar12 = (char)((uint)bVar8 + (uint)bVar4 >> 1);
          pcVar12[-1] = (char)((uint)bVar2 + (uint)bVar5 >> 1);
          pcVar12 = pcVar12 + 2;
          pbVar18 = pbVar18 + 2;
          pcVar20 = pcVar20 + 2;
        } while ((int)lVar11 < param_3 * 2);
      }
      uVar13 = uVar13 + 2;
      uVar9 = uVar9 + param_3 * 4;
      uVar10 = uVar10 + param_3 * 4;
      iVar15 = iVar15 + param_5 * 2;
      iVar16 = iVar16 + param_5 * 2;
      iVar17 = iVar17 + param_5;
    } while ((int)uVar13 < iVar14 + param_4);
  }
  return;
}


// ==== FUNC yuyv_to_nv12_bk @ 00103a9c (fileoff-ish base 00100000)

/* yuyv_to_nv12_bk(char*, char*, int, int, unsigned long) */

void yuyv_to_nv12_bk(char *param_1,char *param_2,int param_3,int param_4,ulong param_5)

{
  ulong uVar1;
  int iVar2;
  uint uVar3;
  bool bVar4;
  char *pcVar12;
  char *pcVar11;
  char *pcVar10;
  char *pcVar9;
  char *pcVar8;
  char *pcVar7;
  char *pcVar6;
  char *pcVar5;
  ulong uVar13;
  ulong uVar14;
  long lVar15;
  int iVar16;
  long lVar17;
  uint uVar18;
  long lVar19;
  char *pcVar20;
  long lVar21;
  long lVar22;
  long lVar23;
  long lVar24;
  ulong uVar25;
  long lVar26;
  char cVar27;
  char cVar28;
  char cVar29;
  char cVar30;
  char cVar31;
  char cVar32;
  char cVar33;
  char cVar34;
  char cVar35;
  char cVar36;
  char cVar37;
  char cVar38;
  char cVar39;
  char cVar40;
  char cVar41;
  char cVar42;
  char cVar43;
  char cVar44;
  char cVar45;
  char cVar46;
  char cVar47;
  char cVar48;
  char cVar49;
  char cVar50;
  char cVar51;
  char cVar52;
  char cVar53;
  char cVar54;
  char cVar55;
  char cVar56;
  char cVar57;
  char cVar58;
  char cVar59;
  char cVar60;
  char cVar61;
  char cVar62;
  char cVar63;
  char cVar64;
  char cVar65;
  char cVar66;
  char cVar67;
  char cVar68;
  char cVar69;
  char cVar70;
  char cVar71;
  char cVar72;
  char cVar73;
  char cVar74;
  char cVar75;
  char cVar76;
  char cVar77;
  char cVar78;
  char cVar79;
  char cVar80;
  char cVar81;
  char cVar82;
  char cVar83;
  char cVar84;
  char cVar85;
  char cVar86;
  char cVar87;
  char cVar88;
  char cVar89;
  
  if (param_1 == (char *)0x0) {
    return;
  }
  if (param_2 == (char *)0x0) {
    return;
  }
  iVar2 = param_4 * param_3;
  if (iVar2 < 1) goto LAB_00103b40;
  iVar16 = iVar2 * 2;
  if (iVar16 < 3) {
    iVar16 = 2;
  }
  uVar3 = iVar16 - 1;
  uVar18 = (uVar3 >> 1) + 1;
  uVar14 = (ulong)uVar18;
  if ((uVar3 < 0x10) || (param_2 < param_1 + uVar14 * 2 && param_1 + 1 < param_2 + uVar14)) {
    lVar19 = 0;
    lVar17 = 0;
  }
  else {
    if (uVar3 < 0x40) {
      lVar15 = 0;
    }
    else {
      pcVar12 = param_2 + 0x10;
      uVar13 = 0x20;
      if ((uVar18 & 0x1f) != 0) {
        uVar13 = uVar14 & 0x1f;
      }
      lVar17 = uVar14 - uVar13;
      pcVar20 = param_1 + 0x21;
      uVar25 = uVar14;
      do {
        cVar27 = *pcVar20;
        cVar28 = pcVar20[2];
        cVar29 = pcVar20[4];
        cVar30 = pcVar20[6];
        cVar31 = pcVar20[8];
        cVar32 = pcVar20[10];
        cVar33 = pcVar20[0xc];
        cVar34 = pcVar20[0xe];
        cVar35 = pcVar20[0x10];
        cVar36 = pcVar20[0x12];
        cVar37 = pcVar20[0x14];
        cVar38 = pcVar20[0x16];
        cVar39 = pcVar20[0x18];
        cVar40 = pcVar20[0x1a];
        cVar41 = pcVar20[0x1c];
        cVar42 = pcVar20[0x1e];
        uVar25 = uVar25 - 0x20;
        cVar43 = pcVar20[-0x20];
        cVar44 = pcVar20[-0x1e];
        cVar45 = pcVar20[-0x1c];
        cVar46 = pcVar20[-0x1a];
        cVar47 = pcVar20[-0x18];
        cVar48 = pcVar20[-0x16];
        cVar49 = pcVar20[-0x14];
        cVar50 = pcVar20[-0x12];
        *(ulong *)(pcVar12 + -8) =
             CONCAT17(pcVar20[-2],
                      CONCAT16(pcVar20[-4],
                               CONCAT15(pcVar20[-6],
                                        CONCAT14(pcVar20[-8],
                                                 CONCAT13(pcVar20[-10],
                                                          CONCAT12(pcVar20[-0xc],
                                                                   CONCAT11(pcVar20[-0xe],
                                                                            pcVar20[-0x10])))))));
        *(ulong *)(pcVar12 + -0x10) =
             CONCAT17(cVar50,CONCAT16(cVar49,CONCAT15(cVar48,CONCAT14(cVar47,CONCAT13(cVar46,
                                                  CONCAT12(cVar45,CONCAT11(cVar44,cVar43)))))));
        *(ulong *)(pcVar12 + 8) =
             CONCAT17(cVar42,CONCAT16(cVar41,CONCAT15(cVar40,CONCAT14(cVar39,CONCAT13(cVar38,
                                                  CONCAT12(cVar37,CONCAT11(cVar36,cVar35)))))));
        *(ulong *)pcVar12 =
             CONCAT17(cVar34,CONCAT16(cVar33,CONCAT15(cVar32,CONCAT14(cVar31,CONCAT13(cVar30,
                                                  CONCAT12(cVar29,CONCAT11(cVar28,cVar27)))))));
        pcVar12 = pcVar12 + 0x20;
        pcVar20 = pcVar20 + 0x40;
      } while (uVar13 != uVar25);
      lVar15 = lVar17;
      if (uVar13 < 9) {
        lVar19 = lVar17 * 2;
        goto LAB_00103b20;
      }
    }
    uVar13 = 8;
    if ((uVar18 & 7) != 0) {
      uVar13 = uVar14 & 7;
    }
    lVar17 = uVar14 - uVar13;
    lVar19 = lVar17 * 2;
    pcVar12 = param_1 + lVar15 * 2 + 1;
    lVar21 = (uVar13 + lVar15) - uVar14;
    pcVar20 = param_2 + lVar15;
    do {
      cVar27 = *pcVar12;
      pcVar5 = pcVar12 + 2;
      pcVar6 = pcVar12 + 4;
      pcVar7 = pcVar12 + 6;
      pcVar8 = pcVar12 + 8;
      pcVar9 = pcVar12 + 10;
      pcVar10 = pcVar12 + 0xc;
      pcVar11 = pcVar12 + 0xe;
      pcVar12 = pcVar12 + 0x10;
      lVar21 = lVar21 + 8;
      *(ulong *)pcVar20 =
           CONCAT17(*pcVar11,CONCAT16(*pcVar10,CONCAT15(*pcVar9,CONCAT14(*pcVar8,CONCAT13(*pcVar7,
                                                  CONCAT12(*pcVar6,CONCAT11(*pcVar5,cVar27)))))));
      pcVar20 = pcVar20 + 8;
    } while (lVar21 != 0);
  }
LAB_00103b20:
  lVar15 = lVar17 - uVar14;
  pcVar12 = param_1 + lVar19 + 1;
  pcVar20 = param_2 + lVar17;
  do {
    bVar4 = lVar15 != -1;
    lVar15 = lVar15 + 1;
    *pcVar20 = *pcVar12;
    pcVar12 = pcVar12 + 2;
    pcVar20 = pcVar20 + 1;
  } while (bVar4);
LAB_00103b40:
  if (0 < param_4) {
    uVar3 = param_3 * 2;
    lVar17 = 0;
    lVar21 = (long)(int)uVar3 + -2;
    uVar14 = 0;
    uVar18 = 0;
    lVar19 = 0;
    uVar13 = -(ulong)((param_3 & 0x7fffffffU) >> 0x1e) & 0xfffffffe00000000 | (ulong)uVar3 << 1;
    lVar15 = lVar21;
    do {
      lVar22 = (uVar14 | 1) * (long)(int)uVar3;
      if ((int)(uVar3 * (int)uVar14 | 1) < lVar22) {
        lVar24 = (long)(int)lVar19;
        lVar26 = (long)(param_3 * 4 * (int)lVar17);
        uVar25 = (lVar21 + uVar13 * lVar17) - lVar26;
        lVar23 = (long)(int)(uVar18 | 1);
        lVar19 = lVar24;
        if ((0x7f < uVar25) &&
           ((param_1 + (uVar25 & 0xfffffffffffffffc) + lVar26 + 3 <= param_2 + lVar24 + iVar2 ||
            (param_2 + (uVar25 >> 1 & 0x7ffffffffffffffe) + lVar24 + (long)iVar2 + 2 <=
             param_1 + lVar26)))) {
          uVar25 = (uVar25 >> 2) + 1;
          uVar1 = 0x20;
          if ((uVar25 & 0x1f) != 0) {
            uVar1 = uVar25 & 0x1f;
          }
          lVar26 = ~((ulong)(lVar15 - (int)uVar18) >> 2) + uVar1;
          lVar23 = lVar23 + (uVar25 - uVar1) * 4;
          lVar19 = lVar24 + (uVar25 - uVar1) * 2;
          pcVar12 = param_2 + lVar24 + (long)iVar2 + 0x20;
          pcVar20 = param_1 + (long)(int)uVar18 + 0x40;
          do {
            cVar27 = *pcVar20;
            cVar28 = pcVar20[4];
            cVar43 = pcVar20[6];
            cVar29 = pcVar20[8];
            cVar44 = pcVar20[10];
            cVar30 = pcVar20[0xc];
            cVar45 = pcVar20[0xe];
            cVar31 = pcVar20[0x10];
            cVar46 = pcVar20[0x12];
            cVar32 = pcVar20[0x14];
            cVar47 = pcVar20[0x16];
            cVar33 = pcVar20[0x18];
            cVar48 = pcVar20[0x1a];
            cVar34 = pcVar20[0x1c];
            cVar49 = pcVar20[0x1e];
            cVar35 = pcVar20[0x20];
            cVar50 = pcVar20[0x22];
            cVar36 = pcVar20[0x24];
            cVar51 = pcVar20[0x26];
            cVar37 = pcVar20[0x28];
            cVar52 = pcVar20[0x2a];
            cVar38 = pcVar20[0x2c];
            cVar53 = pcVar20[0x2e];
            cVar39 = pcVar20[0x30];
            cVar54 = pcVar20[0x32];
            cVar40 = pcVar20[0x34];
            cVar55 = pcVar20[0x36];
            cVar41 = pcVar20[0x38];
            cVar56 = pcVar20[0x3a];
            cVar42 = pcVar20[0x3c];
            cVar57 = pcVar20[0x3e];
            lVar26 = lVar26 + 0x20;
            cVar58 = pcVar20[-0x40];
            cVar74 = pcVar20[-0x3e];
            cVar59 = pcVar20[-0x3c];
            cVar75 = pcVar20[-0x3a];
            cVar60 = pcVar20[-0x38];
            cVar76 = pcVar20[-0x36];
            cVar61 = pcVar20[-0x34];
            cVar77 = pcVar20[-0x32];
            cVar62 = pcVar20[-0x30];
            cVar78 = pcVar20[-0x2e];
            cVar63 = pcVar20[-0x2c];
            cVar79 = pcVar20[-0x2a];
            cVar64 = pcVar20[-0x28];
            cVar80 = pcVar20[-0x26];
            cVar65 = pcVar20[-0x24];
            cVar81 = pcVar20[-0x22];
            cVar66 = pcVar20[-0x20];
            cVar82 = pcVar20[-0x1e];
            cVar67 = pcVar20[-0x1c];
            cVar83 = pcVar20[-0x1a];
            cVar68 = pcVar20[-0x18];
            cVar84 = pcVar20[-0x16];
            cVar69 = pcVar20[-0x14];
            cVar85 = pcVar20[-0x12];
            cVar70 = pcVar20[-0x10];
            cVar86 = pcVar20[-0xe];
            cVar71 = pcVar20[-0xc];
            cVar87 = pcVar20[-10];
            cVar72 = pcVar20[-8];
            cVar88 = pcVar20[-6];
            cVar73 = pcVar20[-4];
            cVar89 = pcVar20[-2];
            *pcVar12 = pcVar20[2];
            pcVar12[1] = cVar27;
            pcVar12[2] = cVar43;
            pcVar12[3] = cVar28;
            pcVar12[4] = cVar44;
            pcVar12[5] = cVar29;
            pcVar12[6] = cVar45;
            pcVar12[7] = cVar30;
            pcVar12[8] = cVar46;
            pcVar12[9] = cVar31;
            pcVar12[10] = cVar47;
            pcVar12[0xb] = cVar32;
            pcVar12[0xc] = cVar48;
            pcVar12[0xd] = cVar33;
            pcVar12[0xe] = cVar49;
            pcVar12[0xf] = cVar34;
            pcVar12[0x10] = cVar50;
            pcVar12[0x11] = cVar35;
            pcVar12[0x12] = cVar51;
            pcVar12[0x13] = cVar36;
            pcVar12[0x14] = cVar52;
            pcVar12[0x15] = cVar37;
            pcVar12[0x16] = cVar53;
            pcVar12[0x17] = cVar38;
            pcVar12[0x18] = cVar54;
            pcVar12[0x19] = cVar39;
            pcVar12[0x1a] = cVar55;
            pcVar12[0x1b] = cVar40;
            pcVar12[0x1c] = cVar56;
            pcVar12[0x1d] = cVar41;
            pcVar12[0x1e] = cVar57;
            pcVar12[0x1f] = cVar42;
            pcVar12[-0x20] = cVar74;
            pcVar12[-0x1f] = cVar58;
            pcVar12[-0x1e] = cVar75;
            pcVar12[-0x1d] = cVar59;
            pcVar12[-0x1c] = cVar76;
            pcVar12[-0x1b] = cVar60;
            pcVar12[-0x1a] = cVar77;
            pcVar12[-0x19] = cVar61;
            pcVar12[-0x18] = cVar78;
            pcVar12[-0x17] = cVar62;
            pcVar12[-0x16] = cVar79;
            pcVar12[-0x15] = cVar63;
            pcVar12[-0x14] = cVar80;
            pcVar12[-0x13] = cVar64;
            pcVar12[-0x12] = cVar81;
            pcVar12[-0x11] = cVar65;
            pcVar12[-0x10] = cVar82;
            pcVar12[-0xf] = cVar66;
            pcVar12[-0xe] = cVar83;
            pcVar12[-0xd] = cVar67;
            pcVar12[-0xc] = cVar84;
            pcVar12[-0xb] = cVar68;
            pcVar12[-10] = cVar85;
            pcVar12[-9] = cVar69;
            pcVar12[-8] = cVar86;
            pcVar12[-7] = cVar70;
            pcVar12[-6] = cVar87;
            pcVar12[-5] = cVar71;
            pcVar12[-4] = cVar88;
            pcVar12[-3] = cVar72;
            pcVar12[-2] = cVar89;
            pcVar12[-1] = cVar73;
            pcVar12 = pcVar12 + 0x40;
            pcVar20 = pcVar20 + 0x80;
          } while (lVar26 != 0);
        }
        do {
          lVar24 = lVar23 + -1;
          lVar26 = lVar19 + (long)iVar2 + 1;
          lVar19 = lVar19 + 2;
          lVar23 = lVar23 + 4;
          param_2[lVar26] = param_1[lVar24];
          (param_2 + lVar26)[-1] = (param_1 + lVar24)[2];
        } while (lVar23 < lVar22);
      }
      uVar14 = uVar14 + 2;
      uVar18 = uVar18 + param_3 * 4;
      lVar17 = lVar17 + 1;
      lVar15 = lVar15 + uVar13;
    } while (uVar14 < (uint)param_4);
  }
  return;
}


// ==== FUNC FUN_00103d70 @ 00103d70 (fileoff-ish base 00100000)

void FUN_00103d70(void)

{
  (*(code *)PTR_001042c8)();
  return;
}


