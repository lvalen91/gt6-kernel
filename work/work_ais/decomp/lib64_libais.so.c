// ==== FUNC __on_dlclose @ 00108000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00116000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00108010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC ais_engine_queue_event @ 00108020 (fileoff-ish base 00100000)

int ais_engine_queue_event(long param_1,undefined4 *param_2)

{
  int iVar1;
  
  ais_log(0,7,"%s:%d %s q_event %d\n","ais_engine_queue_event",0xaec,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),*param_2);
  iVar1 = CameraQueueEnqueue(*(undefined8 *)(param_1 + 0x38),param_2);
  if (iVar1 == 0) {
    CameraSetSignal(*(undefined8 *)(param_1 + 0x18));
  }
  return iVar1;
}


// ==== FUNC ais_initialize @ 00108098 (fileoff-ish base 00100000)

int ais_initialize(void)

{
  long lVar1;
  bool bVar2;
  char cVar3;
  int iVar4;
  time_t tVar5;
  size_t extraout_x1;
  size_t __maxlen;
  size_t extraout_x1_00;
  code *__format;
  char *pcVar6;
  undefined8 uVar7;
  bool bVar8;
  long lVar9;
  time_t local_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  if (DAT_001175f4 != '\0') {
    ais_log(0,3,"%s:%d %s Engine already initialized, should not happen\n","ais_initialize",0x158,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    iVar4 = 0xd;
    goto LAB_00108174;
  }
  local_98 = 0;
  tVar5 = time(&local_98);
  srand((uint)tVar5);
  std_memset(&DAT_00117640,0,0x400);
  cVar3 = CameraPlatformInit();
  if (cVar3 != '\x01') {
    iVar4 = 1;
    goto LAB_00108174;
  }
  iVar4 = CameraPlatformClockEnable();
  if (iVar4 == 0) {
    iVar4 = CameraCreateMutex(&DAT_00117600);
    if (iVar4 == 0) {
      iVar4 = CameraCreateMutex(&DAT_00117638);
      if (iVar4 == 0) {
        __format = (code *)0x20;
        uStack_88 = 0;
        local_90 = 0;
        uStack_78 = 0;
        uStack_80 = 0;
        DAT_00117620 = 0;
        std_memset(&local_90,0);
        local_90 = DAT_001025c0;
        uStack_88 = CONCAT44(uStack_88._4_4_,1);
        iVar4 = CameraQueueCreate(&DAT_00117628,&local_90);
        if (iVar4 != 0) {
          pcVar6 = "%s:%d %s Failed to create event queue: %d\n";
          ais_log(0,3,"%s:%d %s Failed to create event queue: %d\n","ais_initialize",0x111,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),iVar4);
          __format = (code *)pcVar6;
        }
        iVar4 = CameraQueueCreate(&DAT_00117630,&local_90);
        if (iVar4 == 0) {
          iVar4 = CameraCreateSignal(&DAT_00117608);
          if (iVar4 == 0) {
            lVar9 = 0;
            __maxlen = extraout_x1;
            bVar2 = true;
            do {
              bVar8 = bVar2;
              uStack_68 = 0;
              local_70 = 0;
              uStack_58 = 0;
              uStack_60 = 0;
              uStack_88 = 0;
              local_90 = 0;
              uStack_78 = 0;
              uStack_80 = 0;
              snprintf((char *)&local_90,__maxlen,(char *)__format);
              __format = ais_engine_event_handler;
              iVar4 = CameraCreateThread(3,0,ais_engine_event_handler,&DAT_001175f0,0x8000,&local_90
                                         ,&DAT_00117610 + lVar9);
              if (iVar4 != 0) {
                ais_log(0,3,"%s:%d %s CameraCreateThread failed\n","ais_initialize",0x12a,
                        *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
                iVar4 = 1;
                goto LAB_00108168;
              }
              lVar9 = 1;
              __maxlen = extraout_x1_00;
              bVar2 = false;
            } while (bVar8);
            iVar4 = CameraDeviceManagerInitialize(&DAT_00117a40);
            if (iVar4 == 0) {
              iVar4 = ais_resmgr_initialize(&DAT_00117a48);
              if (iVar4 == 0) {
                iVar4 = (*(code *)PTR_ais_config_csi_initialize_00117a60)
                                  (&DAT_001175f0,DAT_00117a40);
                bVar2 = iVar4 == 0;
                if (iVar4 == 0) {
                  iVar4 = (*(code *)PTR_ais_config_vfe_initialize_00117ab8)
                                    (&DAT_001175f0,DAT_00117a40);
                  bVar2 = iVar4 == 0;
                  if (iVar4 != 0) goto LAB_0010838c;
                  iVar4 = (*(code *)PTR_ais_config_ispif_initialize_00117b10)
                                    (&DAT_001175f0,DAT_00117a40);
                  bVar2 = iVar4 == 0;
                  if (iVar4 != 0) goto LAB_0010838c;
                  iVar4 = (*(code *)PTR_ais_config_input_initialize_00117b68)
                                    (&DAT_001175f0,DAT_00117a40);
                  if (iVar4 != 0) goto LAB_00108168;
                }
                else {
LAB_0010838c:
                  if (!bVar2) goto LAB_00108168;
                }
                iVar4 = ais_config_input_detect_all(DAT_00117a50);
                if (iVar4 == 0) {
                  iVar4 = (*DAT_00117a70)(DAT_00117a50);
                  if (((iVar4 == 0) && (iVar4 = (*DAT_00117ac8)(DAT_00117aa8), iVar4 == 0)) &&
                     (iVar4 = (*DAT_00117b20)(DAT_00117b00), iVar4 == 0)) {
                    (*DAT_00117b78)(DAT_00117b58);
                  }
                  CameraSensorI2C_PowerDown();
                  CameraPlatformClockDisable();
                  iVar4 = 0;
                  DAT_001175f4 = '\x01';
                  goto LAB_00108174;
                }
              }
            }
            goto LAB_00108168;
          }
          pcVar6 = "%s:%d %s Failed to create signal: %d\n";
          uVar7 = 0x118;
        }
        else {
          pcVar6 = "%s:%d %s Failed to create event queue: %d\n";
          uVar7 = 0x111;
        }
        ais_log(0,3,pcVar6,"ais_initialize",uVar7,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),iVar4);
        ais_deinit();
        goto LAB_00108174;
      }
    }
  }
LAB_00108168:
  ais_deinit();
LAB_00108174:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


// ==== FUNC snprintf @ 00108478 (fileoff-ish base 00100000)

/* snprintf(char*, unsigned long pass_object_size1, char const*, ...) */

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  long lVar1;
  int iVar2;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 local_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = &local_90;
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  local_88 = in_x5;
  uStack_80 = in_x6;
  local_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(__s,0x40,"engine_evnt_hndlr_%d",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_engine_event_handler @ 00108524 (fileoff-ish base 00100000)

undefined8 ais_engine_event_handler(long param_1)

{
  undefined4 *puVar1;
  long lVar2;
  uint uVar3;
  ulong uVar4;
  undefined4 uVar5;
  uint uVar6;
  char cVar7;
  undefined1 uVar8;
  long lVar9;
  undefined *puVar10;
  int iVar11;
  undefined4 *puVar12;
  char *pcVar13;
  undefined8 uVar14;
  undefined8 uVar15;
  undefined8 uVar16;
  uint uVar17;
  undefined8 uVar18;
  long lVar19;
  ulong uVar20;
  undefined1 *puVar21;
  uint uVar22;
  ulong uVar23;
  uint uVar24;
  ulong uVar25;
  ulong uVar26;
  ulong uVar27;
  long *plVar28;
  long lVar29;
  ulong uVar30;
  long lVar31;
  float fVar32;
  undefined4 uVar33;
  ulong local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 local_80;
  uint local_6c;
  long local_68;
  
  lVar9 = tpidr_el0;
  local_68 = *(long *)(lVar9 + 0x28);
  if (param_1 != 0) {
    puVar12 = (undefined4 *)CameraAllocate(0,0x48);
    puVar10 = PTR_AIS_LOG_LVL_STR_001162a8;
    if (puVar12 == (undefined4 *)0x0) {
      uVar18 = 2;
    }
    else {
      if (*(char *)(param_1 + 0x30) == '\0') {
        puVar1 = puVar12 + 4;
LAB_00108678:
        ais_log(0,7,"%s:%d %s %s: is awake; ready to work.\n","ais_engine_event_handler",0xb7c,
                *(undefined8 *)(puVar10 + 0x38),"ais_engine_event_handler");
        iVar11 = CameraQueueDequeue(*(undefined8 *)(param_1 + 0x38),puVar12);
        if (iVar11 != 0) {
          if (iVar11 != 0x2f) {
            ais_log(0,3,"%s:%d %s Failed to dequeue event (%d)\n","ais_engine_process_event",0xb0a,
                    *(undefined8 *)(puVar10 + 0x18),iVar11);
          }
          goto code_r0x00108644;
        }
        switch(*puVar12) {
        case 0:
          uVar30 = 0;
          plVar28 = &DAT_00117658;
          do {
            CameraLockMutex(DAT_00117638);
            if ((int)plVar28[-3] == 1) {
              *(int *)(plVar28 + -1) = (int)plVar28[-1] + 1;
              CameraUnlockMutex(DAT_00117638);
              lVar29 = *plVar28;
              if (lVar29 != 0) {
                CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                if (((*(int *)(lVar29 + 0x28) == 3) && (*(int *)(lVar29 + 0x3c) == puVar12[2])) &&
                   (*(int *)(lVar29 + 0x44) == puVar12[3])) {
                  CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                  ais_log(0,6,"%s:%d %s frame done: %llu, %d\n","ais_engine_process_event",0xb18,
                          *(undefined8 *)(puVar10 + 0x30),*(ulong *)(puVar12 + 8) / 1000,puVar12[6])
                  ;
                  if (*(char *)(lVar29 + 0xec) == '\0') goto LAB_00108e64;
                  CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                  uVar22 = 0xffffffff;
                  uVar30 = 0;
                  uVar6 = puVar12[6];
                  pcVar13 = (char *)(lVar29 + 0x968);
                  uVar23 = *(ulong *)(puVar12 + 8);
                  uVar20 = 0xffffffff;
                  goto LAB_00108af8;
                }
                CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                ais_relinquish_user_context(uVar30 & 0xffffffff);
              }
            }
            else {
              CameraUnlockMutex(DAT_00117638);
            }
            uVar30 = uVar30 + 1;
            plVar28 = plVar28 + 4;
          } while (uVar30 != 0x20);
          uVar33 = puVar12[2];
          uVar5 = puVar12[3];
          uVar15 = *(undefined8 *)(puVar10 + 0x18);
          pcVar13 = "%s:%d %s Can\'t find user context for frame done of vfe %d output %d\n";
          uVar18 = 0xb25;
          goto LAB_0010863c;
        case 2:
          uVar30 = 0;
          plVar28 = &DAT_00117658;
          do {
            CameraLockMutex(DAT_00117638);
            if ((int)plVar28[-3] == 1) {
              *(int *)(plVar28 + -1) = (int)plVar28[-1] + 1;
              CameraUnlockMutex(DAT_00117638);
              lVar29 = *plVar28;
              if (lVar29 != 0) {
                CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                if (((*(int *)(lVar29 + 0x38) == puVar12[2]) &&
                    (ais_log(0,5,"%s:%d %s CSID error for context %p\n","ais_usr_ctxt_csid_error",
                             0x957,*(undefined8 *)(puVar10 + 0x28),lVar29),
                    *(long *)(lVar29 + 0xa78) != 0)) && ((*(byte *)(lVar29 + 0xa80) >> 2 & 1) != 0))
                {
                  ais_log(0,5,"%s:%d %s Send error for context %p\n","ais_usr_ctxt_csid_error",0x95b
                          ,*(undefined8 *)(puVar10 + 0x28),lVar29);
                  (**(code **)(lVar29 + 0xa78))(*(undefined8 *)(lVar29 + 0x10),4,0);
                }
                CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                ais_relinquish_user_context(uVar30 & 0xffffffff);
              }
            }
            else {
              CameraUnlockMutex(DAT_00117638);
            }
            uVar30 = uVar30 + 1;
            plVar28 = plVar28 + 4;
          } while (uVar30 != 0x20);
          break;
        case 3:
          uVar30 = 0;
          plVar28 = &DAT_00117658;
          local_a0 = CONCAT44(local_a0._4_4_,*puVar1);
          do {
            CameraLockMutex(DAT_00117638);
            if ((int)plVar28[-3] == 1) {
              *(int *)(plVar28 + -1) = (int)plVar28[-1] + 1;
              CameraUnlockMutex(DAT_00117638);
              lVar29 = *plVar28;
              if (lVar29 != 0) {
                CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                if (((*(int *)(lVar29 + 0xc0) == puVar12[2]) &&
                    (*(int *)(lVar29 + 0xc4) == puVar12[3])) &&
                   ((*(long *)(lVar29 + 0xa78) != 0 && ((*(byte *)(lVar29 + 0xa80) >> 1 & 1) != 0)))
                   ) {
                  ais_log(0,5,"%s:%d %s Send input Status for context %p\n",
                          "ais_usr_ctxt_input_status",0x985,*(undefined8 *)(puVar10 + 0x28),lVar29);
                  (**(code **)(lVar29 + 0xa78))(*(undefined8 *)(lVar29 + 0x10),2,&local_a0);
                }
                CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                ais_relinquish_user_context(uVar30 & 0xffffffff);
              }
            }
            else {
              CameraUnlockMutex(DAT_00117638);
            }
            uVar30 = uVar30 + 1;
            plVar28 = plVar28 + 4;
          } while (uVar30 != 0x20);
          break;
        case 4:
          uVar30 = 0;
          plVar28 = &DAT_00117658;
          uStack_98 = 0;
          local_a0 = 0;
          local_88 = 0;
          uStack_90 = 0;
          do {
            CameraLockMutex(DAT_00117638);
            if ((int)plVar28[-3] == 1) {
              *(int *)(plVar28 + -1) = (int)plVar28[-1] + 1;
              CameraUnlockMutex(DAT_00117638);
              lVar29 = *plVar28;
              if (lVar29 != 0) {
                CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                if (((*(int *)(lVar29 + 0x28) == 3) && (*(int *)(lVar29 + 0x3c) == puVar12[2])) &&
                   (*(int *)(lVar29 + 0x40) == puVar12[3])) {
                  CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                  if (*(char *)(lVar29 + 0xec) == '\0') goto LAB_001093b8;
                  CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
                  iVar11 = ais_config_input_g_param(DAT_00117a50,lVar29,0xb,&local_a0);
                  if (iVar11 == 0) {
                    local_88 = *(undefined8 *)(puVar12 + 6);
                    uStack_90 = CONCAT44(puVar12[4],(undefined4)uStack_90);
                    if (*(int *)(lVar29 + 0x28) == 3) {
                      if (*(char *)(lVar29 + 0x968) == '\x01') {
                        if (*(char *)(lVar29 + 0x988) != '\x01') {
                          puVar21 = (undefined1 *)(lVar29 + 0x988);
                          uVar30 = 1;
                          goto LAB_0010932c;
                        }
                        if (*(char *)(lVar29 + 0x9a8) != '\x01') {
                          puVar21 = (undefined1 *)(lVar29 + 0x9a8);
                          uVar30 = 2;
                          goto LAB_0010932c;
                        }
                        if (*(char *)(lVar29 + 0x9c8) != '\x01') {
                          puVar21 = (undefined1 *)(lVar29 + 0x9c8);
                          uVar30 = 3;
                          goto LAB_0010932c;
                        }
                        if (*(char *)(lVar29 + 0x9e8) != '\x01') {
                          puVar21 = (undefined1 *)(lVar29 + 0x9e8);
                          uVar30 = 4;
                          goto LAB_0010932c;
                        }
                        if (*(char *)(lVar29 + 0xa08) != '\x01') {
                          puVar21 = (undefined1 *)(lVar29 + 0xa08);
                          uVar30 = 5;
                          goto LAB_0010932c;
                        }
                        uVar20 = *(ulong *)(lVar29 + 0x970);
                        uVar23 = *(ulong *)(lVar29 + 0x990);
                        uVar25 = *(ulong *)(lVar29 + 0x9b0);
                        uVar26 = *(ulong *)(lVar29 + 0x9d0);
                        uVar27 = *(ulong *)(lVar29 + 0x9f0);
                        uVar30 = uVar23;
                        if (uVar23 >= uVar20) {
                          uVar30 = uVar20;
                        }
                        pcVar13 = "%s:%d %s Overwrite [%d]: %llu, %llu, %d %d\n";
                        uVar4 = uVar25;
                        if (uVar30 <= uVar25) {
                          uVar4 = uVar30;
                        }
                        uVar22 = 2;
                        if (uVar30 <= uVar25) {
                          uVar22 = (uint)(uVar23 < uVar20);
                        }
                        uVar30 = uVar26;
                        if (uVar4 <= uVar26) {
                          uVar30 = uVar4;
                        }
                        uVar6 = 3;
                        if (uVar4 <= uVar26) {
                          uVar6 = uVar22;
                        }
                        uVar20 = uVar27;
                        if (uVar30 <= uVar27) {
                          uVar20 = uVar30;
                        }
                        uVar22 = 4;
                        if (uVar30 <= uVar27) {
                          uVar22 = uVar6;
                        }
                        uVar6 = 5;
                        if (uVar20 <= *(ulong *)(lVar29 + 0xa10)) {
                          uVar6 = uVar22;
                        }
                        uVar30 = (ulong)uVar6;
                        uVar18 = 0xa79;
                        lVar31 = lVar29 + uVar30 * 0x20;
                        *(undefined8 *)(lVar31 + 0x960) = uStack_98;
                        *(ulong *)(lVar31 + 0x958) = local_a0;
                        *(undefined8 *)(lVar31 + 0x970) = local_88;
                        *(undefined8 *)(lVar31 + 0x968) = uStack_90;
                        uVar20 = *(ulong *)(lVar31 + 0x970);
                        *(undefined1 *)(lVar31 + 0x968) = 1;
                        uVar23 = *(ulong *)(lVar31 + 0x960);
                        uVar15 = *(undefined8 *)(puVar10 + 0x30);
                        uVar33 = *(undefined4 *)(lVar31 + 0x96c);
                        uVar8 = *(undefined1 *)(lVar31 + 0x958);
                      }
                      else {
                        uVar30 = 0;
                        puVar21 = (undefined1 *)(lVar29 + 0x968);
LAB_0010932c:
                        lVar31 = lVar29 + uVar30 * 0x20;
                        *(undefined8 *)(lVar31 + 0x960) = uStack_98;
                        *(ulong *)(lVar31 + 0x958) = local_a0;
                        *(undefined8 *)(lVar31 + 0x970) = local_88;
                        *(undefined8 *)(lVar31 + 0x968) = uStack_90;
                        pcVar13 = "%s:%d %s Insert [%d]: %llu, %llu, %d %d\n";
                        *puVar21 = 1;
                        uVar15 = *(undefined8 *)(puVar10 + 0x30);
                        uVar20 = *(ulong *)(lVar31 + 0x970);
                        uVar23 = *(ulong *)(lVar31 + 0x960);
                        uVar18 = 0xa62;
                        uVar33 = *(undefined4 *)(lVar31 + 0x96c);
                        uVar8 = *(undefined1 *)(lVar31 + 0x958);
                      }
                      ais_log(0,6,pcVar13,"ais_usr_ctxt_field_info_insert",uVar18,uVar15,uVar30,
                              uVar20 / 1000,uVar23 / 1000,uVar33,uVar8);
                    }
                    else {
                      ais_log(0,5,
                              "%s:%d %s Don\'t insert field info into context %p in bad state %d\n",
                              "ais_usr_ctxt_field_info_insert",0xa54,*(undefined8 *)(puVar10 + 0x28)
                              ,lVar29);
                    }
                  }
                  else {
                    ais_log(0,3,"%s:%d %s ais_config_input_g_param failed: %d\n",
                            "ais_engine_process_event",0xb4e,*(undefined8 *)(puVar10 + 0x18),iVar11)
                    ;
                  }
                  goto LAB_001093b0;
                }
                CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
                ais_relinquish_user_context(uVar30 & 0xffffffff);
              }
            }
            else {
              CameraUnlockMutex(DAT_00117638);
            }
            uVar30 = uVar30 + 1;
            plVar28 = plVar28 + 4;
          } while (uVar30 != 0x20);
          uVar33 = puVar12[2];
          uVar5 = puVar12[3];
          uVar15 = *(undefined8 *)(puVar10 + 0x18);
          pcVar13 = "%s:%d %s Can\'t find user context for field query of vfe %d input %d\n";
          uVar18 = 0xb58;
LAB_0010863c:
          ais_log(0,3,pcVar13,"ais_engine_process_event",uVar18,uVar15,uVar33,uVar5);
        }
        goto code_r0x00108644;
      }
LAB_00108580:
      CameraFree(0,puVar12);
      uVar18 = 0;
    }
    ais_log(0,5,"%s:%d %s %s: terminating (%d) ...\n","ais_engine_event_handler",0xb94,
            *(undefined8 *)(puVar10 + 0x28),"ais_engine_event_handler",uVar18);
  }
  if (*(long *)(lVar9 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
LAB_00108af8:
  do {
    if ((*pcVar13 == '\x01') && (*(uint *)(pcVar13 + 4) <= uVar6)) {
      uVar25 = *(ulong *)(pcVar13 + 8);
      uVar17 = (uint)uVar20;
      *pcVar13 = '\0';
      if (uVar17 == 0xffffffff) {
LAB_00108ae4:
        uVar20 = uVar30 & 0xffffffff;
      }
      else {
        uVar20 = *(ulong *)(lVar29 + (long)(int)uVar17 * 0x20 + 0x970);
        uVar24 = (uint)uVar30;
        if (uVar22 == 0xffffffff) {
          uVar22 = uVar17;
          if (uVar20 <= uVar25) {
            uVar22 = uVar24;
            uVar24 = uVar17;
          }
          uVar20 = (ulong)uVar24;
        }
        else {
          uVar26 = *(ulong *)(lVar29 + (long)(int)uVar22 * 0x20 + 0x970);
          if ((uVar20 < uVar25) && (uVar25 < uVar26)) goto LAB_00108ae4;
          uVar3 = uVar22;
          if (uVar25 <= uVar26) {
            uVar3 = uVar17;
          }
          uVar20 = (ulong)uVar3;
          if (uVar25 <= uVar26) {
            uVar24 = uVar22;
          }
          uVar22 = uVar24;
        }
      }
    }
    uVar30 = uVar30 + 1;
    pcVar13 = pcVar13 + 0x20;
  } while (uVar30 != 6);
  if (((int)uVar20 == -1) || (uVar22 == 0xffffffff)) {
    uVar18 = *(undefined8 *)(puVar10 + 0x18);
    puVar12[0xc] = 0;
    ais_log(0,3,"%s:%d %s Not enough field info for current frame %d, %d:%d, %llu\n",
            "ais_usr_ctxt_calc_field",0xabb,uVar18,uVar6,uVar20,uVar22,uVar23);
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),0,*(undefined8 *)(lVar29 + 0x970),
            *(undefined8 *)(lVar29 + 0x960),*(undefined4 *)(lVar29 + 0x96c),
            *(undefined1 *)(lVar29 + 0x958));
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),1,*(undefined8 *)(lVar29 + 0x990),
            *(undefined8 *)(lVar29 + 0x980),*(undefined4 *)(lVar29 + 0x98c),
            *(undefined1 *)(lVar29 + 0x978));
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),2,*(undefined8 *)(lVar29 + 0x9b0),
            *(undefined8 *)(lVar29 + 0x9a0),*(undefined4 *)(lVar29 + 0x9ac),
            *(undefined1 *)(lVar29 + 0x998));
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),3,*(undefined8 *)(lVar29 + 0x9d0),
            *(undefined8 *)(lVar29 + 0x9c0),*(undefined4 *)(lVar29 + 0x9cc),
            *(undefined1 *)(lVar29 + 0x9b8));
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),4,*(undefined8 *)(lVar29 + 0x9f0),
            *(undefined8 *)(lVar29 + 0x9e0),*(undefined4 *)(lVar29 + 0x9ec),
            *(undefined1 *)(lVar29 + 0x9d8));
    ais_log(0,3,"%s:%d %s [%d]: %llu-%llu %d %d\n","ais_usr_ctxt_calc_field",0xac0,
            *(undefined8 *)(puVar10 + 0x18),5,*(undefined8 *)(lVar29 + 0xa10),
            *(undefined8 *)(lVar29 + 0xa00),*(undefined4 *)(lVar29 + 0xa0c),
            *(undefined1 *)(lVar29 + 0x9f8));
  }
  else {
    lVar19 = (long)(int)uVar22;
    lVar31 = lVar29 + (long)(int)uVar20 * 0x20;
    if (*(ulong *)(lVar31 + 0x970) <= *(ulong *)(lVar31 + 0x960)) {
      lVar2 = lVar29 + lVar19 * 0x20;
      uVar20 = *(ulong *)(lVar2 + 0x970);
      uVar30 = *(ulong *)(lVar2 + 0x960);
      if ((((uVar20 <= uVar30) && (*(ulong *)(lVar31 + 0x960) < uVar20)) && (uVar30 < uVar23)) &&
         ((uVar23 - *(ulong *)(lVar31 + 0x970) < 48000000 &&
          (cVar7 = *(char *)(lVar31 + 0x958), cVar7 != *(char *)(lVar29 + lVar19 * 0x20 + 0x958)))))
      {
        uVar33 = 3;
        if (cVar7 != '\0') {
          uVar33 = 4;
        }
        puVar12[0xc] = uVar33;
        goto LAB_00108e5c;
      }
    }
    puVar12[0xc] = 0;
    lVar19 = lVar29 + lVar19 * 0x20;
    ais_log(0,3,"%s:%d %s Trustless field info %llu-%llu-%llu-%llu: %d %d %llu %d\n",
            "ais_usr_ctxt_calc_field",0xad6,*(undefined8 *)(puVar10 + 0x18),
            *(undefined8 *)(lVar31 + 0x970),*(undefined8 *)(lVar31 + 0x960),
            *(undefined8 *)(lVar19 + 0x970),*(undefined8 *)(lVar19 + 0x960),
            *(char *)(lVar31 + 0x958),*(undefined1 *)(lVar19 + 0x958),uVar23,uVar6);
  }
LAB_00108e5c:
  CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
LAB_00108e64:
  local_6c = 0;
  lVar31 = *(long *)(lVar29 + 8);
  uVar30 = *(ulong *)(lVar29 + 0xa90);
  CameraLockMutex(*(undefined8 *)(lVar29 + 0x20));
  if (*(int *)(lVar29 + 0x28) == 3) {
    if (*(char *)(lVar29 + 0x2c) != '\0') {
      ais_log(0,0,"%s:%d %s VFE %d Output %d First Frame buffer %d\n",
              "ais_usr_ctxt_event_frame_done",0x9d1,*(undefined8 *)puVar10,puVar12[2],puVar12[3],
              puVar12[4]);
      *(undefined1 *)(lVar29 + 0x2c) = 0;
    }
    lVar19 = *(long *)(puVar12 + 8);
    *(long *)(lVar29 + 0xa90) = lVar19;
    if (*(ulong *)(lVar29 + 0xa88) < uVar30) {
      if (65999999 < lVar19 - uVar30) {
        ais_log(0,5,"%s:%d %s ctxt %p frame dropped\n","ais_usr_ctxt_event_frame_done",0x9e5,
                *(undefined8 *)(puVar10 + 0x28),lVar29);
      }
    }
    else {
      local_a0 = 0;
      CameraGetTime(&local_a0);
      *(ulong *)(lVar29 + 0xa98) = local_a0;
    }
    uVar22 = *(int *)(lVar29 + 0xaa0) + 1;
    *(uint *)(lVar29 + 0xaa0) = uVar22;
    if (0x149 < uVar22) {
      local_a0 = 0;
      CameraGetTime(&local_a0);
      lVar19 = *(long *)(lVar29 + 0xa98);
      uVar33 = *(undefined4 *)(lVar29 + 0xaa0);
      uVar18 = *(undefined8 *)(puVar10 + 0x28);
      *(undefined4 *)(lVar29 + 0xaa0) = 0;
      *(ulong *)(lVar29 + 0xa98) = local_a0;
      fVar32 = (float)NEON_ucvtf(uVar33);
      ais_log(0,5,"%s:%d %s ctxt %p FPS : %u\n","ais_usr_ctxt_event_frame_done",0x9fa,uVar18,lVar29,
              (int)(fVar32 / ((float)(local_a0 - lVar19) * 1e-09)));
    }
    pthread_mutex_lock((pthread_mutex_t *)(lVar29 + 0xa48));
    CameraQueueGetLength(*(undefined8 *)(lVar29 + 0xa70),&local_6c);
    if ((*(uint *)(lVar29 + 0x148) < local_6c) && (*(int *)(lVar29 + 0x14c) != 0)) {
      uVar22 = 0;
      do {
        local_80 = 0;
        uStack_98 = 0;
        local_a0 = 0;
        local_88 = 0;
        uStack_90 = 0;
        iVar11 = CameraQueueDequeue(*(undefined8 *)(lVar29 + 0xa70),&local_a0);
        if (iVar11 == 0) {
          uVar18 = ais_config_vfe_queue_buffer
                             (*(undefined8 *)(lVar31 + 0x568),lVar29,lVar29 + 0x158,
                              local_a0 & 0xffffffff);
          if ((int)uVar18 == 0) {
            uVar16 = *(undefined8 *)(puVar10 + 0x28);
            uVar15 = 5;
            pcVar13 = "%s:%d %s ctxt %p requeued frame %d to VFE\n";
            uVar14 = 0xa0e;
          }
          else {
            uVar16 = *(undefined8 *)(puVar10 + 0x18);
            uVar18 = 0;
            uVar15 = 3;
            pcVar13 = "%s:%d %s ctxt %p failed to requeue frame %d to VFE\n";
            uVar14 = 0xa12;
          }
          ais_log(uVar18,uVar15,pcVar13,"ais_usr_ctxt_event_frame_done",uVar14,uVar16,lVar29,
                  (undefined4)local_a0);
        }
        else {
          ais_log(0,3,"%s:%d %s ctxt %p failed to dequeue frame to requeue\n",
                  "ais_usr_ctxt_event_frame_done",0xa17,*(undefined8 *)(puVar10 + 0x18),lVar29);
        }
        uVar22 = uVar22 + 1;
      } while (uVar22 < *(uint *)(lVar29 + 0x14c));
    }
    CameraQueueEnqueue(*(undefined8 *)(lVar29 + 0xa70),puVar1);
    ais_config_set_buffer_state(lVar29 + 0x158,*puVar1,7);
    iVar11 = pthread_cond_signal((pthread_cond_t *)(lVar29 + 0xa18));
    if (iVar11 != 0) {
      uVar18 = *(undefined8 *)(puVar10 + 0x18);
      pcVar13 = strerror(iVar11);
      ais_log(0,3,"%s:%d %s %s: pthread_cond_signal failed: %s\n","ais_usr_ctxt_event_frame_done",
              0xa26,uVar18,"ais_usr_ctxt_event_frame_done",pcVar13);
    }
    pthread_mutex_unlock((pthread_mutex_t *)(lVar29 + 0xa48));
    if ((*(code **)(lVar29 + 0xa78) != (code *)0x0) && ((*(byte *)(lVar29 + 0xa80) & 1) != 0)) {
      (**(code **)(lVar29 + 0xa78))(*(undefined8 *)(lVar29 + 0x10),1,0);
    }
  }
  else {
    ais_log(0,5,"%s:%d %s VFE %d Output %d context %p in bad state %d\n",
            "ais_usr_ctxt_event_frame_done",0x9c9,*(undefined8 *)(puVar10 + 0x28),puVar12[2],
            puVar12[3],lVar29,*(int *)(lVar29 + 0x28));
  }
LAB_001093b0:
  CameraUnlockMutex(*(undefined8 *)(lVar29 + 0x20));
LAB_001093b8:
  ais_relinquish_user_context(*(undefined4 *)(lVar29 + 4));
code_r0x00108644:
  ais_log(0,7,"%s:%d %s %s: has nothing to do, going to sleep\n","ais_engine_event_handler",0xb88,
          *(undefined8 *)(puVar10 + 0x38),"ais_engine_event_handler");
  CameraWaitOnSignal(*(undefined8 *)(param_1 + 0x18),0xffffffff);
  if (*(char *)(param_1 + 0x30) != '\0') goto LAB_00108580;
  goto LAB_00108678;
}


// ==== FUNC ais_deinit @ 001093c8 (fileoff-ish base 00100000)

void ais_deinit(void)

{
  int iVar1;
  
  DAT_00117620 = 1;
  CameraSetSignal(DAT_00117608);
  CameraSetSignal(DAT_00117608);
  if (DAT_00117610 != 0) {
    CameraJoinThread(DAT_00117610,0);
    CameraReleaseThread(DAT_00117610);
  }
  if (DAT_00117618 != 0) {
    CameraJoinThread(DAT_00117618,0);
    CameraReleaseThread(DAT_00117618);
  }
  CameraDestroySignal(DAT_00117608);
  DAT_00117608 = 0;
  if (DAT_00117628 != 0) {
    CameraQueueDestroy();
  }
  if (DAT_00117630 != 0) {
    CameraQueueDestroy();
  }
  iVar1 = CameraPlatformClockEnable();
  if (iVar1 == 0) {
    if (DAT_00117a50 != 0) {
      (*DAT_00117a68)();
      DAT_00117a50 = 0;
    }
    if (DAT_00117aa8 != 0) {
      (*DAT_00117ac0)();
      DAT_00117aa8 = 0;
    }
    if (DAT_00117b00 != 0) {
      (*DAT_00117b18)();
      DAT_00117b00 = 0;
    }
    if (DAT_00117b58 != 0) {
      (*DAT_00117b70)();
      DAT_00117b58 = 0;
    }
    CameraPlatformClockDisable();
  }
  else {
    ais_log(0,3,"%s:%d %s CameraPlatformClockEnable failed before deinit, skip deinit\n",
            "ais_deinit",199,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
  }
  if (DAT_00117a48 != 0) {
    ais_resmgr_uninitialize();
    DAT_00117a48 = 0;
  }
  CameraDeviceManagerUninitialize(DAT_00117a40);
  DAT_00117a40 = 0;
  CameraDestroyMutex(DAT_00117600);
  CameraDestroyMutex(DAT_00117638);
  CameraPlatformDeinit();
  DAT_001175f4 = 0;
  return;
}


// ==== FUNC ais_uninitialize @ 00109568 (fileoff-ish base 00100000)

undefined8 ais_uninitialize(void)

{
  undefined8 uVar1;
  long lVar2;
  
  if (DAT_001175f4 == '\0') {
    ais_log(0,3,"%s:%d %s Engine already uninitialized, should not happen\n","ais_uninitialize",
            0x179,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar1 = 0xd;
  }
  else {
    lVar2 = 0;
    do {
      if (*(int *)((long)&DAT_00117640 + lVar2) != 0) {
        ais_close(*(undefined8 *)((long)&DAT_00117648 + lVar2));
      }
      lVar2 = lVar2 + 0x20;
    } while (lVar2 != 0x400);
    ais_deinit();
    uVar1 = 0;
  }
  return uVar1;
}


// ==== FUNC ais_close @ 00109604 (fileoff-ish base 00100000)

int ais_close(undefined8 param_1)

{
  uint uVar1;
  undefined *puVar2;
  int iVar3;
  int iVar4;
  long lVar5;
  ulong uVar6;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_close",0x4a1,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_close",param_1);
  lVar5 = ais_get_user_context(param_1);
  if (lVar5 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_close",0x4d0,*(undefined8 *)(puVar2 + 0x18),
            "ais_close",param_1);
    iVar3 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar5 + 0x20));
    iVar3 = *(int *)(lVar5 + 0x28);
    if (iVar3 - 3U < 2) {
      ais_log(0,5,"%s:%d %s %s closing handle %p in state %d.  Need to stop first.\n","ais_close",
              0x4ae,*(undefined8 *)(puVar2 + 0x28),"ais_close",param_1,iVar3);
      iVar3 = ais_stop(param_1);
      if (iVar3 != 0) {
        ais_log(0,3,"%s:%d %s %s failed to stop handle %p rc %d\n","ais_close",0x4b1,
                *(undefined8 *)(puVar2 + 0x18),"ais_close",param_1,iVar3);
      }
    }
    else {
      if (iVar3 == 0) {
        CameraUnlockMutex(*(undefined8 *)(lVar5 + 0x20));
        return 0;
      }
      iVar3 = 0;
    }
    ais_config_unmap_buffers(lVar5,lVar5 + 0x158);
    ais_config_unmap_buffers(lVar5,lVar5 + 0x358);
    ais_config_unmap_buffers(lVar5,lVar5 + 0x558);
    ais_config_unmap_buffers(lVar5,lVar5 + 0x758);
    *(undefined4 *)(lVar5 + 0x28) = 0;
    CameraUnlockMutex(*(undefined8 *)(lVar5 + 0x20));
    uVar1 = ((uint)param_1 >> 9 & 0x3f) - 1;
    uVar6 = (ulong)uVar1;
    if (uVar1 < 0x20) {
      CameraLockMutex(DAT_00117638);
      iVar4 = (&DAT_00117650)[uVar6 * 8];
      (&DAT_00117650)[uVar6 * 8] = iVar4 + -1;
      if (iVar4 + -1 == 0) {
        lVar5 = (&DAT_00117658)[uVar6 * 4];
        std_memset(&DAT_00117640 + uVar6 * 8,0,0x20);
        CameraUnlockMutex(DAT_00117638);
        if (lVar5 != 0) {
          ais_usr_context_destroy(lVar5);
        }
      }
      else {
        (&DAT_00117640)[uVar6 * 8] = 2;
        CameraUnlockMutex(DAT_00117638);
      }
    }
    CameraLockMutex(DAT_00117600);
    DAT_001175f8 = DAT_001175f8 + -1;
    if (DAT_001175f8 == 0) {
      iVar4 = (*DAT_00117a70)(DAT_00117a50);
      if (((iVar4 == 0) && (iVar4 = (*DAT_00117ac8)(DAT_00117aa8), iVar4 == 0)) &&
         (iVar4 = (*DAT_00117b20)(DAT_00117b00), iVar4 == 0)) {
        (*DAT_00117b78)(DAT_00117b58);
      }
      CameraSensorI2C_PowerDown();
      CameraPlatformClockDisable();
    }
    CameraUnlockMutex(DAT_00117600);
  }
  return iVar3;
}


// ==== FUNC ais_query_inputs @ 00109894 (fileoff-ish base 00100000)

undefined8 ais_query_inputs(undefined8 param_1,undefined4 param_2,long param_3)

{
  undefined *puVar1;
  undefined8 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter\n","ais_query_inputs",0x44f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_query_inputs");
  if (param_3 == 0) {
    ais_log(0,3,"%s:%d %s %s - bad ptr\n","ais_query_inputs",0x453,*(undefined8 *)(puVar1 + 0x18),
            "ais_query_inputs");
    return 0x1d;
  }
  uVar2 = ais_config_input_query(DAT_00117a50,param_1,param_2,param_3);
  return uVar2;
}


// ==== FUNC ais_open @ 00109950 (fileoff-ish base 00100000)

long ais_open(undefined4 param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  int __errnum;
  uint uVar4;
  undefined8 uVar5;
  undefined4 *puVar6;
  char *pcVar7;
  long lVar8;
  int *piVar9;
  uint uVar10;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(0,6,"%s:%d %s %s: enter\n","ais_open",0x469,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_open");
  if ((DAT_001175f4 == '\0') ||
     (uVar5 = ais_config_input_is_available(DAT_00117a50,param_1), (int)uVar5 != 0)) {
    ais_log(0,3,"%s:%d %s Invalid input id %d\n","ais_open",0x48c,*(undefined8 *)(puVar2 + 0x18),
            param_1);
    goto LAB_001099fc;
  }
  ais_log(uVar5,7,"%s:%d %s %s input id %d\n","ais_open",0x46d,*(undefined8 *)(puVar2 + 0x38),
          "ais_open",param_1);
  puVar6 = (undefined4 *)CameraAllocate(2,0xab0);
  if (puVar6 == (undefined4 *)0x0) {
    ais_log(0,3,"%s:%d %s Failed to allocate handle\n","ais_usr_context_create",0x317,
            *(undefined8 *)(puVar2 + 0x18));
    goto LAB_001099fc;
  }
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  uStack_80 = 0;
  std_memset(puVar6,0,0xab0);
  *puVar6 = 0xa1500000;
  std_memset(&local_90,0,0x20);
  uStack_88 = CONCAT44(uStack_88._4_4_,1);
  local_90 = DAT_001025b0;
  iVar3 = CameraQueueCreate(puVar6 + 0x29c,&local_90);
  puVar6[0x56] = 1;
  if (iVar3 == 0) {
    local_70 = 0;
    iVar3 = CameraCreateMutex(puVar6 + 8);
    if (iVar3 == 0) {
      iVar3 = pthread_condattr_init((pthread_condattr_t *)&local_70);
      if (iVar3 == 0) {
        iVar3 = pthread_condattr_setclock((pthread_condattr_t *)&local_70,1);
        if (iVar3 != 0) {
          uVar5 = *(undefined8 *)(puVar2 + 0x18);
          pcVar7 = strerror(iVar3);
          ais_log(0,3,"%s:%d %s %s: pthread_cond_attr_setclock failed: %s\n",
                  "ais_usr_context_init_mutex",0x2ac,uVar5,"ais_usr_context_init_mutex",pcVar7);
        }
        iVar3 = pthread_cond_init((pthread_cond_t *)(puVar6 + 0x286),(pthread_condattr_t *)&local_70
                                 );
        if (iVar3 == 0) {
          iVar3 = pthread_mutex_init((pthread_mutex_t *)(puVar6 + 0x292),(pthread_mutexattr_t *)0x0)
          ;
          if (iVar3 != 0) {
            pthread_cond_destroy((pthread_cond_t *)(puVar6 + 0x286));
          }
        }
        else {
          uVar5 = *(undefined8 *)(puVar2 + 0x18);
          pcVar7 = strerror(iVar3);
          ais_log(0,3,"%s:%d %s %s: pthread_cond_init(cond_buffer_done_q) failed: %s\n",
                  "ais_usr_context_init_mutex",0x2b1,uVar5,"ais_usr_context_init_mutex",pcVar7);
        }
        __errnum = pthread_condattr_destroy((pthread_condattr_t *)&local_70);
        if (__errnum != 0) {
          uVar5 = *(undefined8 *)(puVar2 + 0x18);
          pcVar7 = strerror(__errnum);
          ais_log(0,3,"%s:%d %s %s: pthread_condattr_destroy() failed: %s\n",
                  "ais_usr_context_init_mutex",700,uVar5,"ais_usr_context_init_mutex",pcVar7);
        }
        if (iVar3 == 0) goto LAB_00109c48;
      }
      else {
        uVar5 = *(undefined8 *)(puVar2 + 0x18);
        pcVar7 = strerror(iVar3);
        ais_log(0,3,"%s:%d %s %s: pthread_cond_attr_init failed: %s\n","ais_usr_context_init_mutex",
                0x2a5,uVar5,"ais_usr_context_init_mutex",pcVar7);
      }
      CameraDestroyMutex(*(undefined8 *)(puVar6 + 8));
    }
LAB_00109c48:
    uVar5 = ERRNO_TO_RESULT(iVar3);
    if ((int)uVar5 != 0) goto LAB_00109c54;
    ais_log(uVar5,5,"%s:%d %s %s %p\n","ais_usr_context_create",0x306,*(undefined8 *)(puVar2 + 0x28)
            ,"ais_usr_context_create",puVar6);
    puVar6[6] = param_1;
    ais_config_input_g_param(DAT_00117a50,puVar6,0,0);
    *(undefined **)(puVar6 + 2) = &DAT_001175f0;
    *(undefined8 *)(puVar6 + 0x52) = 0x100000001;
  }
  else {
LAB_00109c54:
    ais_log(0,3,"%s:%d %s Failed to create buffer done Q\n","ais_usr_context_create",0x311,
            *(undefined8 *)(puVar2 + 0x18));
    CameraFree(2,puVar6);
  }
  piVar9 = &DAT_00117640;
  CameraLockMutex(DAT_00117638);
  lVar8 = 0;
  uVar10 = 0x200;
  do {
    if (*piVar9 == 0) {
      *piVar9 = 1;
      *(undefined4 **)(piVar9 + 6) = puVar6;
      uVar4 = rand();
      *(ulong *)(piVar9 + 2) = (ulong)(uVar10 | uVar4 & 0xf81ff | 0xa1500000);
      puVar6[1] = (int)lVar8;
      lVar8 = *(long *)(piVar9 + 2);
      CameraUnlockMutex(DAT_00117638);
      if (lVar8 == 0) goto LAB_00109e00;
      ais_log(0,7,"%s:%d %s new handle %p for usrctxt %p input %d\n","ais_open",0x474,
              *(undefined8 *)(puVar2 + 0x38),lVar8,puVar6,param_1);
      *(long *)(puVar6 + 4) = lVar8;
      puVar6[10] = 1;
      CameraLockMutex(DAT_00117600);
      if (DAT_001175f8 == 0) {
        iVar3 = CameraPlatformClockEnable();
        CameraSensorI2C_PowerUp();
        if ((((iVar3 == 0) && (iVar3 = (*DAT_00117a78)(DAT_00117a50), iVar3 == 0)) &&
            (iVar3 = (*DAT_00117ad0)(DAT_00117aa8), iVar3 == 0)) &&
           (iVar3 = (*DAT_00117b28)(DAT_00117b00), iVar3 == 0)) {
          (*DAT_00117b80)(DAT_00117b58);
        }
      }
      DAT_001175f8 = DAT_001175f8 + 1;
      CameraUnlockMutex(DAT_00117600);
      goto LAB_00109a00;
    }
    lVar8 = lVar8 + 1;
    piVar9 = piVar9 + 8;
    uVar10 = uVar10 + 0x200;
  } while (lVar8 != 0x20);
  CameraUnlockMutex(DAT_00117638);
  ais_log(0,3,"%s:%d %s Exceed Max number of contexts (%d)\n","ais_assign_new_hndl",0x1d4,
          *(undefined8 *)(puVar2 + 0x18),0x20);
LAB_00109e00:
  ais_log(0,3,"%s:%d %s Failed to get new hndl\n","ais_open",0x485,*(undefined8 *)(puVar2 + 0x18));
  ais_usr_context_destroy(puVar6);
LAB_001099fc:
  lVar8 = 0;
LAB_00109a00:
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return lVar8;
}


// ==== FUNC ais_usr_context_destroy @ 00109e8c (fileoff-ish base 00100000)

void ais_usr_context_destroy(long param_1)

{
  undefined *puVar1;
  int iVar2;
  int iVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,5,"%s:%d %s %s %p\n","ais_usr_context_destroy",0x32a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28),"ais_usr_context_destroy",param_1);
  iVar2 = CameraQueueDestroy(*(undefined8 *)(param_1 + 0xa70));
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s  CameraQueueDestroy Failed usrctx %p result=%d\n",
            "ais_usr_context_destroy",0x32d,*(undefined8 *)(puVar1 + 0x18),param_1,iVar2);
  }
  iVar3 = pthread_cond_destroy((pthread_cond_t *)(param_1 + 0xa18));
  iVar2 = pthread_mutex_destroy((pthread_mutex_t *)(param_1 + 0xa48));
  if (iVar3 != 0) {
    iVar2 = iVar3;
  }
  CameraDestroyMutex(*(undefined8 *)(param_1 + 0x20));
  iVar2 = ERRNO_TO_RESULT(iVar2);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s  deinit_cond_mutex Failed usrctx %p result=%d\n","ais_usr_context_destroy"
            ,0x330,*(undefined8 *)(puVar1 + 0x18),param_1,iVar2);
  }
  CameraFree(2,param_1);
  return;
}


// ==== FUNC ais_get_user_context @ 00109f88 (fileoff-ish base 00100000)

undefined8 ais_get_user_context(ulong param_1)

{
  uint uVar1;
  undefined8 uVar2;
  ulong uVar3;
  
  if (DAT_001175f4 == '\0') {
    ais_log(0,3,"%s:%d %s AIS not initialized\n","ais_get_user_context",0x216,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
  }
  else if ((param_1 & 0xfff00000) == 0xa1500000) {
    uVar1 = ((uint)param_1 >> 9 & 0x3f) - 1;
    uVar3 = (ulong)uVar1;
    CameraLockMutex(DAT_00117638);
    uVar2 = DAT_00117638;
    if (((uVar1 < 0x20) && ((&DAT_00117648)[uVar3 * 4] == param_1)) &&
       ((&DAT_00117640)[uVar3 * 8] != 0)) {
      (&DAT_00117650)[uVar3 * 8] = (&DAT_00117650)[uVar3 * 8] + 1;
      CameraUnlockMutex(uVar2);
      return (&DAT_00117658)[uVar3 * 4];
    }
    ais_log(0,3,"%s:%d %s invalid hndl ptr %p\n","ais_get_user_context",0x22c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
    CameraUnlockMutex(DAT_00117638);
  }
  else {
    ais_log(0,3,"%s:%d %s invalid hndl ptr %p\n","ais_get_user_context",0x21b,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
  }
  return 0;
}


// ==== FUNC ais_stop @ 0010a0cc (fileoff-ish base 00100000)

int ais_stop(undefined8 param_1)

{
  undefined *puVar1;
  int iVar2;
  int iVar3;
  long lVar4;
  char *pcVar5;
  undefined8 uVar6;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_stop",0x76c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_stop",param_1);
  lVar4 = ais_get_user_context(param_1);
  if (lVar4 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_stop",0x793,*(undefined8 *)(puVar1 + 0x18),
            "ais_stop",param_1);
    return 0x2c;
  }
  CameraLockMutex(*(undefined8 *)(lVar4 + 0x20));
  if (1 < *(int *)(lVar4 + 0x28) - 3U) {
    ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_stop",0x77a,
            *(undefined8 *)(puVar1 + 0x18),"ais_stop",lVar4,*(int *)(lVar4 + 0x28));
    iVar3 = 0xd;
    goto LAB_0010a2fc;
  }
  CameraLockMutex(DAT_00117600);
  if (*(int *)(lVar4 + 0x28) == 2) {
    iVar2 = 0;
LAB_0010a2bc:
    ais_config_csi_close_port(DAT_00117aa8,lVar4);
    iVar3 = ais_resmgr_release(DAT_00117a48,lVar4);
    *(undefined4 *)(lVar4 + 0x28) = 1;
  }
  else {
    pthread_mutex_lock((pthread_mutex_t *)(lVar4 + 0xa48));
    *(undefined4 *)(lVar4 + 0x28) = 2;
    iVar2 = (*DAT_00117b40)(DAT_00117b00,lVar4);
    iVar3 = (*DAT_00117b98)(DAT_00117b58,lVar4);
    if (iVar2 != 0) {
      iVar3 = iVar2;
    }
    iVar2 = (*DAT_00117ae8)(DAT_00117aa8,lVar4);
    if (iVar3 != 0) {
      iVar2 = iVar3;
    }
    iVar3 = (*DAT_00117a90)(DAT_00117a50,lVar4);
    if (iVar2 != 0) {
      iVar3 = iVar2;
    }
    iVar2 = CameraQueueClear(*(undefined8 *)(lVar4 + 0xa70));
    if (iVar3 != 0) {
      iVar2 = iVar3;
    }
    iVar3 = pthread_cond_signal((pthread_cond_t *)(lVar4 + 0xa18));
    if (iVar3 != 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      pcVar5 = strerror(iVar3);
      ais_log(0,3,"%s:%d %s %s: pthread_cond_signal failed: %s\n","ais_usr_context_stop",0x3dd,uVar6
              ,"ais_usr_context_stop",pcVar5);
      iVar2 = ERRNO_TO_RESULT(iVar3);
    }
    pthread_mutex_unlock((pthread_mutex_t *)(lVar4 + 0xa48));
    if (*(int *)(lVar4 + 0x28) == 2) goto LAB_0010a2bc;
    iVar3 = 0;
  }
  if (iVar2 != 0) {
    iVar3 = iVar2;
  }
  CameraUnlockMutex(DAT_00117600);
LAB_0010a2fc:
  CameraUnlockMutex(*(undefined8 *)(lVar4 + 0x20));
  ais_relinquish_user_context(*(undefined4 *)(lVar4 + 4));
  return iVar3;
}


// ==== FUNC ais_g_param @ 0010a32c (fileoff-ish base 00100000)

undefined8 ais_g_param(undefined8 param_1,undefined4 param_2,undefined8 *param_3)

{
  undefined *puVar1;
  long lVar2;
  char *pcVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined4 uVar6;
  int iVar7;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_g_param",0x4e8,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_g_param",param_1);
  lVar2 = ais_get_user_context(param_1);
  if (lVar2 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_g_param",0x5bb,*(undefined8 *)(puVar1 + 0x18),
            "ais_g_param",param_1);
    return 0x2c;
  }
  if (param_3 == (undefined8 *)0x0) {
    ais_log(0,3,"%s:%d %s %s null pointer for param %d\n","ais_g_param",0x4ef,
            *(undefined8 *)(puVar1 + 0x18),"ais_g_param",param_2);
    uVar5 = 0x1d;
    goto LAB_0010a7b8;
  }
  switch(param_2) {
  case 1:
    uVar4 = *(undefined8 *)(lVar2 + 0xa78);
    goto LAB_0010a65c;
  case 2:
    uVar6 = *(undefined4 *)(lVar2 + 0xa80);
    goto LAB_0010a798;
  default:
    ais_log(0,3,"%s:%d %s %s unsupported param %d\n","ais_g_param",0x5b1,
            *(undefined8 *)(puVar1 + 0x18),"ais_g_param",param_2);
    uVar5 = 0x14;
    goto LAB_0010a7b8;
  case 4:
    iVar7 = *(int *)(lVar2 + 0x28);
    if (iVar7 - 1U < 2) {
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      if ((*(byte *)(lVar2 + 0xf8) >> 4 & 1) != 0) {
        ais_log(0,3,"%s:%d %s %s, width:%d, height:%d\n","ais_g_param",0x5a4,uVar4,"ais_g_param",
                *(undefined4 *)param_3,*(undefined4 *)((long)param_3 + 4));
        uVar5 = 0;
        *(undefined4 *)param_3 = *(undefined4 *)(lVar2 + 0xfc);
        *(undefined4 *)((long)param_3 + 4) = *(undefined4 *)(lVar2 + 0x100);
        goto LAB_0010a7b8;
      }
      pcVar3 = "%s:%d %s %s resolution param not set\n";
      uVar5 = 0x5aa;
LAB_0010a618:
      ais_log(0,3,pcVar3,"ais_g_param",uVar5,uVar4,"ais_g_param");
      uVar5 = 0xd;
      goto LAB_0010a7b8;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x59c;
    goto LAB_0010a748;
  case 5:
    if (*(int *)(lVar2 + 0x28) != 0) {
      if ((*(byte *)(lVar2 + 0xf8) >> 5 & 1) != 0) {
        uVar6 = *(undefined4 *)(lVar2 + 0x150);
LAB_0010a7b0:
        uVar5 = 0;
        *(undefined4 *)param_3 = uVar6;
        goto LAB_0010a7b8;
      }
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s Brightness param not set\n";
      uVar5 = 0x57a;
      goto LAB_0010a618;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x56d;
    break;
  case 6:
    if (*(int *)(lVar2 + 0x28) != 0) {
      if ((*(byte *)(lVar2 + 0xf8) >> 6 & 1) != 0) {
        uVar6 = *(undefined4 *)(lVar2 + 0x154);
        goto LAB_0010a7b0;
      }
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s Contrast param not set\n";
      uVar5 = 0x590;
      goto LAB_0010a618;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x583;
    break;
  case 9:
    if (*(int *)(lVar2 + 0x28) != 0) {
      if ((*(byte *)(lVar2 + 0xf9) >> 1 & 1) == 0) {
        uVar5 = 0;
        *(undefined4 *)param_3 = 0;
      }
      else {
        uVar5 = 0;
        *(undefined4 *)param_3 = *(undefined4 *)(lVar2 + 300);
        *(undefined1 *)((long)param_3 + 4) = *(undefined1 *)(lVar2 + 0x130);
        *(undefined4 *)(param_3 + 1) = *(undefined4 *)(lVar2 + 0x134);
      }
      goto LAB_0010a7b8;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x51b;
    break;
  case 0xf:
    if (-1 < *(char *)(lVar2 + 0xf9)) {
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s PRIVATE_DATA param not set\n";
      uVar5 = 0x538;
      goto LAB_0010a618;
    }
    uVar4 = *(undefined8 *)(lVar2 + 0x140);
LAB_0010a65c:
    uVar5 = 0;
    *param_3 = uVar4;
    goto LAB_0010a7b8;
  case 0x11:
    if (*(int *)(lVar2 + 0x28) == 0) {
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x500;
      break;
    }
    if ((*(byte *)(lVar2 + 0xfa) >> 1 & 1) == 0) {
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s Exposure param not set\n";
      uVar5 = 0x512;
      goto LAB_0010a618;
    }
    *(undefined4 *)((long)param_3 + 4) = *(undefined4 *)(lVar2 + 0x10c);
    *(undefined4 *)(param_3 + 1) = *(undefined4 *)(lVar2 + 0x110);
    uVar6 = *(undefined4 *)(lVar2 + 0x108);
LAB_0010a798:
    uVar5 = 0;
    *(undefined4 *)param_3 = uVar6;
    goto LAB_0010a7b8;
  case 0x12:
    if (*(int *)(lVar2 + 0x28) != 0) {
      if ((*(byte *)(lVar2 + 0xfa) >> 2 & 1) != 0) {
        uVar6 = *(undefined4 *)(lVar2 + 0x13c);
        goto LAB_0010a7b0;
      }
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s Hue param not set\n";
      uVar5 = 0x54d;
      goto LAB_0010a618;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x540;
    break;
  case 0x13:
    if (*(int *)(lVar2 + 0x28) != 0) {
      if ((*(byte *)(lVar2 + 0xfa) >> 3 & 1) != 0) {
        uVar6 = *(undefined4 *)(lVar2 + 0x138);
        goto LAB_0010a7b0;
      }
      uVar4 = *(undefined8 *)(puVar1 + 0x18);
      pcVar3 = "%s:%d %s %s Saturation param not set\n";
      uVar5 = 0x563;
      goto LAB_0010a618;
    }
    uVar4 = *(undefined8 *)(puVar1 + 0x18);
    uVar5 = 0x556;
  }
  iVar7 = 0;
LAB_0010a748:
  ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_g_param",uVar5,uVar4,
          "ais_g_param",lVar2,iVar7);
  uVar5 = 0xd;
LAB_0010a7b8:
  ais_relinquish_user_context(*(undefined4 *)(lVar2 + 4));
  return uVar5;
}


// ==== FUNC ais_s_param @ 0010a824 (fileoff-ish base 00100000)

int ais_s_param(undefined8 param_1,undefined4 param_2,float *param_3)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  char *pcVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  float fVar7;
  double dVar8;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_s_param",0x5d1,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_s_param",param_1);
  lVar3 = ais_get_user_context(param_1);
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_s_param",0x6c5,*(undefined8 *)(puVar1 + 0x18),
            "ais_s_param",param_1);
    return 0x2c;
  }
  if (param_3 == (float *)0x0) {
    ais_log(0,3,"%s:%d %s %s null pointer for param %d\n","ais_s_param",0x5d8,
            *(undefined8 *)(puVar1 + 0x18),"ais_s_param",param_2);
    iVar2 = 0x1d;
    goto LAB_0010ae50;
  }
  CameraLockMutex(*(undefined8 *)(lVar3 + 0x20));
  switch(param_2) {
  case 1:
    iVar2 = 0;
    *(undefined8 *)(lVar3 + 0xa78) = *(undefined8 *)param_3;
    break;
  case 2:
    iVar2 = 0;
    *(float *)(lVar3 + 0xa80) = *param_3;
    break;
  default:
    ais_log(0,3,"%s:%d %s %s unsupported param %d\n","ais_s_param",0x6b9,
            *(undefined8 *)(puVar1 + 0x18),"ais_s_param",param_2);
    iVar2 = 0x14;
    break;
  case 4:
    iVar2 = *(int *)(lVar3 + 0x28);
    if (iVar2 - 1U < 2) {
      uVar5 = *(undefined8 *)(puVar1 + 0x18);
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x10;
      ais_log(0,3,"%s:%d %s %s 1, width:%d, height:%d\n","ais_s_param",0x68c,uVar5,"ais_s_param",
              *param_3,param_3[1]);
      *(float *)(lVar3 + 0xfc) = *param_3;
      *(float *)(lVar3 + 0x100) = param_3[1];
      iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,7,0);
      ais_log(0,3,"%s:%d %s %s 2, width:%d, height:%d\n","ais_s_param",0x693,
              *(undefined8 *)(puVar1 + 0x18),"ais_s_param",*(undefined4 *)(lVar3 + 0xfc),
              *(undefined4 *)(lVar3 + 0x100));
      if (iVar2 == 0) {
        *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x10;
      }
    }
    else {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x683;
LAB_0010ad90:
      ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_s_param",uVar5,uVar6,
              "ais_s_param",lVar3,iVar2);
      iVar2 = 0xd;
    }
    break;
  case 5:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x605;
LAB_0010ad84:
      iVar2 = 0;
      goto LAB_0010ad90;
    }
    fVar7 = *param_3;
    if ((fVar7 < -1.0) || (1.0 < fVar7)) {
      dVar8 = (double)fVar7;
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      pcVar4 = "%s:%d %s %s usrctxt %p brightness param not in valid range %f\n";
      uVar5 = 0x60e;
LAB_0010ae38:
      ais_log(dVar8,0,3,pcVar4,"ais_s_param",uVar5,uVar6,"ais_s_param",lVar3);
      iVar2 = 0xe;
    }
    else {
      *(float *)(lVar3 + 0x150) = fVar7;
      iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,0xc,0);
      if (iVar2 == 0) {
        *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x20;
      }
    }
    break;
  case 6:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x624;
      goto LAB_0010ad84;
    }
    fVar7 = *param_3;
    if ((fVar7 < -1.0) || (1.0 < fVar7)) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      dVar8 = (double)fVar7;
      pcVar4 = "%s:%d %s %s usrctxt %p contrast param not in valid range %f\n";
      uVar5 = 0x62d;
      goto LAB_0010ae38;
    }
    *(float *)(lVar3 + 0x154) = fVar7;
    iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,0xd,0);
    if (iVar2 == 0) {
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x40;
    }
    break;
  case 9:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x69f;
      goto LAB_0010ad84;
    }
    *(float *)(lVar3 + 300) = *param_3;
    *(undefined1 *)(lVar3 + 0x130) = *(undefined1 *)(param_3 + 1);
    *(float *)(lVar3 + 0x134) = param_3[2];
    if ((*(int *)(lVar3 + 0x28) != 3) ||
       (iVar2 = ais_config_vfe_framedrop_update(DAT_00117b58,lVar3), iVar2 == 0)) {
      iVar2 = 0;
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x200;
    }
    break;
  case 0xf:
    iVar2 = 0;
    *(undefined8 *)(lVar3 + 0x140) = *(undefined8 *)param_3;
    *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x8000;
    break;
  case 0x11:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x5eb;
      goto LAB_0010ad84;
    }
    *(float *)(lVar3 + 0x10c) = param_3[1];
    *(float *)(lVar3 + 0x110) = param_3[2];
    *(float *)(lVar3 + 0x108) = *param_3;
    iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,8,0);
    if (iVar2 == 0) {
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x20000;
    }
    break;
  case 0x12:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x663;
      goto LAB_0010ad84;
    }
    fVar7 = *param_3;
    if ((fVar7 < -1.0) || (1.0 < fVar7)) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      dVar8 = (double)fVar7;
      pcVar4 = "%s:%d %s %s usrctxt %p hue param not in valid range %f\n";
      uVar5 = 0x66c;
      goto LAB_0010ae38;
    }
    *(float *)(lVar3 + 0x13c) = fVar7;
    iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,10,0);
    if (iVar2 == 0) {
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x40000;
    }
    break;
  case 0x13:
    if (*(int *)(lVar3 + 0x28) == 0) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      uVar5 = 0x644;
      goto LAB_0010ad84;
    }
    fVar7 = *param_3;
    if ((fVar7 < -1.0) || (1.0 < fVar7)) {
      uVar6 = *(undefined8 *)(puVar1 + 0x18);
      dVar8 = (double)fVar7;
      pcVar4 = "%s:%d %s %s usrctxt %p saturation param not in valid range %f\n";
      uVar5 = 0x64d;
      goto LAB_0010ae38;
    }
    *(float *)(lVar3 + 0x138) = fVar7;
    iVar2 = ais_config_input_s_param(DAT_00117a50,lVar3,9,0);
    if (iVar2 == 0) {
      *(uint *)(lVar3 + 0xf8) = *(uint *)(lVar3 + 0xf8) | 0x80000;
    }
  }
  CameraUnlockMutex(*(undefined8 *)(lVar3 + 0x20));
LAB_0010ae50:
  ais_relinquish_user_context(*(undefined4 *)(lVar3 + 4));
  return iVar2;
}


// ==== FUNC ais_s_buffers @ 0010ae78 (fileoff-ish base 00100000)

undefined4 ais_s_buffers(undefined8 param_1,long param_2)

{
  undefined *puVar1;
  undefined4 uVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_s_buffers",0x6da,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_s_buffers",param_1);
  lVar3 = ais_get_user_context(param_1);
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_s_buffers",0x70b,*(undefined8 *)(puVar1 + 0x18)
            ,"ais_s_buffers",param_1);
    uVar2 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar3 + 0x20));
    if (param_2 == 0) {
      ais_log(0,3,"%s:%d %s p_buffers is NULL\n","ais_s_buffers",0x6e4,
              *(undefined8 *)(puVar1 + 0x18));
      uVar2 = 0x1d;
    }
    else if (*(int *)(lVar3 + 0x28) - 1U < 2) {
      if (*(int *)(param_2 + 0x10) - 5U < 0xfffffffe) {
        ais_log(0,3,
                "%s:%d %s Invalid number of buffers set [%d] for user %p. Need in range [%d->%d]\n",
                "ais_s_buffers",0x6f1,*(undefined8 *)(puVar1 + 0x18),*(int *)(param_2 + 0x10),lVar3,
                3,4);
        uVar2 = 0xe;
      }
      else {
        if (*(int *)(lVar3 + 0x340) != 0) {
          ais_log(0,5,"%s:%d %s ais_s_buffers usrctxt %p unmap buffers\n","ais_s_buffers",0x6fb,
                  *(undefined8 *)(puVar1 + 0x28),lVar3);
          ais_config_unmap_buffers(lVar3,lVar3 + 0x158);
        }
        uVar2 = ais_config_map_buffers(lVar3,param_2,lVar3 + 0x158);
      }
    }
    else {
      ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_s_buffers",0x6eb,
              *(undefined8 *)(puVar1 + 0x18),"ais_s_buffers",lVar3,*(int *)(lVar3 + 0x28));
      uVar2 = 0xd;
    }
    CameraUnlockMutex(*(undefined8 *)(lVar3 + 0x20));
    ais_relinquish_user_context(*(undefined4 *)(lVar3 + 4));
  }
  return uVar2;
}


// ==== FUNC ais_start @ 0010b05c (fileoff-ish base 00100000)

int ais_start(undefined8 param_1)

{
  long lVar1;
  undefined *puVar2;
  code *pcVar3;
  int iVar4;
  long lVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  long lVar9;
  bool bVar10;
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_start",0x71f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_start",param_1);
  lVar5 = ais_get_user_context(param_1);
  if (lVar5 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_start",0x757,*(undefined8 *)(puVar2 + 0x18),
            "ais_start",param_1);
    iVar4 = 0x2c;
    goto LAB_0010b468;
  }
  CameraLockMutex(*(undefined8 *)(lVar5 + 0x20));
  if (*(int *)(lVar5 + 0x28) - 1U < 2) {
    if (*(int *)(lVar5 + 0x340) == 0) {
      uVar8 = *(undefined8 *)(puVar2 + 0x18);
      pcVar6 = "%s:%d %s %s usrctxt %p no buffers set\n";
      uVar7 = 0x734;
      goto LAB_0010b1dc;
    }
    CameraLockMutex(DAT_00117600);
    if (*(int *)(lVar5 + 0x28) == 2) {
LAB_0010b1f8:
      iVar4 = (*DAT_00117a80)(DAT_00117a50,lVar5);
      if (iVar4 == 0) {
        iVar4 = (*DAT_00117ad8)(DAT_00117aa8,lVar5);
        if (iVar4 == 0) {
          iVar4 = (*DAT_00117b30)(DAT_00117b00,lVar5);
          if (iVar4 == 0) {
            iVar4 = (*DAT_00117b88)(DAT_00117b58,lVar5);
            if (iVar4 == 0) {
              iVar4 = ais_config_vfe_queue_buffers(DAT_00117b58,lVar5);
              if (iVar4 == 0) {
                local_70 = 0;
                CameraGetTime(&local_70);
                bVar10 = true;
                *(undefined4 *)(lVar5 + 0xaa0) = 0;
                *(undefined1 *)(lVar5 + 0x2c) = 1;
                pcVar3 = DAT_00117ae0;
                *(undefined8 *)(lVar5 + 0xa88) = local_70;
                uVar7 = DAT_00117aa8;
                *(undefined8 *)(lVar5 + 0xa90) = local_70;
                iVar4 = (*pcVar3)(uVar7,lVar5);
                if (iVar4 == 0) {
                  iVar4 = (*DAT_00117b90)(DAT_00117b58,lVar5);
                  if (iVar4 == 0) {
                    iVar4 = (*DAT_00117b38)(DAT_00117b00,lVar5);
                    if (iVar4 == 0) {
                      iVar4 = (*DAT_00117a88)(DAT_00117a50,lVar5);
                      lVar9 = 3;
                      if (iVar4 == 0) {
                        *(undefined4 *)(lVar5 + 0x28) = 3;
                        goto LAB_0010b420;
                      }
                      bVar10 = false;
                    }
                    else {
                      bVar10 = false;
                      lVar9 = 2;
                    }
                  }
                  else {
                    bVar10 = false;
                    lVar9 = 1;
                  }
                }
                else {
                  lVar9 = 0;
                }
                (*(code *)(&DAT_00117a90)[(ulong)(uint)(&DAT_00105ec8)[lVar9] * 0xb])
                          ((&DAT_00117a50)[(ulong)(uint)(&DAT_00105ec8)[lVar9] * 0xb],lVar5);
                if (!bVar10) {
                  (*(code *)(&DAT_00117a90)[(ulong)(uint)(&DAT_00105ec8)[lVar9 + -1] * 0xb])
                            ((&DAT_00117a50)[(ulong)(uint)(&DAT_00105ec8)[lVar9 + -1] * 0xb],lVar5);
                  if (lVar9 + -1 != 0) {
                    (*(code *)(&DAT_00117a90)[(ulong)(uint)(&DAT_00105ec8)[lVar9 + -2] * 0xb])
                              ((&DAT_00117a50)[(ulong)(uint)(&DAT_00105ec8)[lVar9 + -2] * 0xb],lVar5
                              );
                    if (lVar9 + -2 != 0) {
                      (*(code *)(&DAT_00117a90)
                                [(ulong)*(uint *)(
                                                 "%s:%d %s Sensor Platform %d Event thread is exiting...\n"
                                                 + lVar9 * 4 + 0x2d) * 0xb])
                                ((&DAT_00117a50)
                                 [(ulong)*(uint *)(
                                                  "%s:%d %s Sensor Platform %d Event thread is exiting...\n"
                                                  + lVar9 * 4 + 0x2d) * 0xb],lVar5);
                    }
                  }
                }
                *(undefined1 *)(lVar5 + 0x2c) = 0;
                if (iVar4 == 0) goto LAB_0010b420;
              }
            }
          }
        }
      }
      if (*(int *)(lVar5 + 0x28) == 2) {
        ais_config_csi_close_port(DAT_00117aa8,lVar5);
        ais_resmgr_release(DAT_00117a48,lVar5);
        *(undefined4 *)(lVar5 + 0x28) = 1;
      }
    }
    else if (*(int *)(lVar5 + 0x28) == 1) {
      iVar4 = ais_resmgr_reserve(DAT_00117a48,lVar5);
      if (iVar4 == 0) {
        iVar4 = ais_config_csi_open_port(DAT_00117aa8,lVar5);
        if (iVar4 == 0) {
          *(undefined4 *)(lVar5 + 0x28) = 2;
          goto LAB_0010b1f8;
        }
        ais_resmgr_release(DAT_00117a48,lVar5);
      }
    }
    else {
      iVar4 = 0;
    }
LAB_0010b420:
    CameraUnlockMutex(DAT_00117600);
  }
  else {
    uVar8 = *(undefined8 *)(puVar2 + 0x18);
    pcVar6 = "%s:%d %s %s usrctxt %p in incorrect state %d\n";
    uVar7 = 0x72e;
LAB_0010b1dc:
    ais_log(0,3,pcVar6,"ais_start",uVar7,uVar8,"ais_start",lVar5);
    iVar4 = 0xd;
  }
  CameraUnlockMutex(*(undefined8 *)(lVar5 + 0x20));
  ais_relinquish_user_context(*(undefined4 *)(lVar5 + 4));
  if (iVar4 != 0) {
    ais_log(0,3,"%s:%d %s Failed to start usrctx %p rc=%d\n","ais_start",0x74f,
            *(undefined8 *)(puVar2 + 0x18),lVar5,iVar4);
  }
LAB_0010b468:
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


// ==== FUNC ais_pause @ 0010b4ac (fileoff-ish base 00100000)

int ais_pause(undefined8 param_1)

{
  undefined *puVar1;
  int iVar2;
  int __errnum;
  long lVar3;
  char *pcVar4;
  undefined8 uVar5;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_pause",0x7a7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_pause",param_1);
  lVar3 = ais_get_user_context(param_1);
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_pause",0x7c2,*(undefined8 *)(puVar1 + 0x18),
            "ais_pause",param_1);
    iVar2 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar3 + 0x20));
    if (*(int *)(lVar3 + 0x28) == 3) {
      CameraLockMutex(DAT_00117600);
      if (*(int *)(lVar3 + 0x28) == 3) {
        iVar2 = (*DAT_00117b40)(DAT_00117b00,lVar3);
        if (iVar2 != 0) {
          ais_log(0,3,"%s:%d %s failed to stop ispif\n","ais_usr_context_pause",0x3fc,
                  *(undefined8 *)(puVar1 + 0x18));
        }
        iVar2 = (*DAT_00117b98)(DAT_00117b58,lVar3);
        if (iVar2 == 0) {
          *(undefined4 *)(lVar3 + 0x28) = 4;
          pthread_mutex_lock((pthread_mutex_t *)(lVar3 + 0xa48));
          iVar2 = CameraQueueClear(*(undefined8 *)(lVar3 + 0xa70));
          __errnum = pthread_cond_signal((pthread_cond_t *)(lVar3 + 0xa18));
          if (__errnum != 0) {
            uVar5 = *(undefined8 *)(puVar1 + 0x18);
            pcVar4 = strerror(__errnum);
            ais_log(0,3,"%s:%d %s %s: pthread_cond_signal failed: %s\n","ais_usr_context_pause",
                    0x40e,uVar5,"ais_usr_context_pause",pcVar4);
            iVar2 = ERRNO_TO_RESULT(__errnum);
          }
          pthread_mutex_unlock((pthread_mutex_t *)(lVar3 + 0xa48));
        }
      }
      else {
        iVar2 = 0;
      }
      CameraUnlockMutex(DAT_00117600);
    }
    else {
      ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_pause",0x7b2,
              *(undefined8 *)(puVar1 + 0x18),"ais_pause",lVar3,*(int *)(lVar3 + 0x28));
      iVar2 = 0xd;
    }
    CameraUnlockMutex(*(undefined8 *)(lVar3 + 0x20));
    ais_relinquish_user_context(*(undefined4 *)(lVar3 + 4));
  }
  return iVar2;
}


// ==== FUNC ais_resume @ 0010b6bc (fileoff-ish base 00100000)

int ais_resume(undefined8 param_1)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_resume",0x7d7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_resume",param_1);
  lVar3 = ais_get_user_context(param_1);
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_resume",0x7f0,*(undefined8 *)(puVar1 + 0x18),
            "ais_resume",param_1);
    iVar2 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar3 + 0x20));
    if (*(int *)(lVar3 + 0x28) == 4) {
      CameraLockMutex(DAT_00117600);
      if (*(int *)(lVar3 + 0x28) == 4) {
        iVar2 = ais_config_vfe_queue_buffers(DAT_00117b58,lVar3);
        if (iVar2 == 0) {
          iVar2 = (*DAT_00117b90)(DAT_00117b58,lVar3);
          if (iVar2 == 0) {
            iVar2 = (*DAT_00117b38)(DAT_00117b00,lVar3);
            if (iVar2 == 0) {
              *(undefined4 *)(lVar3 + 0x28) = 3;
            }
          }
        }
      }
      else {
        iVar2 = 0;
      }
      CameraUnlockMutex(DAT_00117600);
    }
    else {
      iVar2 = 0xd;
    }
    CameraUnlockMutex(*(undefined8 *)(lVar3 + 0x20));
    ais_relinquish_user_context(*(undefined4 *)(lVar3 + 4));
  }
  return iVar2;
}


// ==== FUNC ais_get_frame @ 0010b814 (fileoff-ish base 00100000)

ulong ais_get_frame(undefined8 param_1,undefined4 *param_2,ulong param_3)

{
  pthread_mutex_t *__mutex;
  long lVar1;
  undefined *puVar2;
  int iVar3;
  uint __errnum;
  long lVar4;
  int *piVar5;
  ulong uVar6;
  char *pcVar7;
  ulong uVar8;
  undefined8 uVar9;
  undefined8 in_stack_ffffffffffffff60;
  undefined4 uVar11;
  ulong uVar10;
  char local_7c [4];
  timespec local_78;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  uVar11 = (undefined4)((ulong)in_stack_ffffffffffffff60 >> 0x20);
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  local_78.tv_sec = 0;
  local_78.tv_nsec = 0;
  local_7c[0] = '\x01';
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_get_frame",0x80e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_get_frame",param_1);
  lVar4 = ais_get_user_context(param_1);
  if (lVar4 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_get_frame",0x8a1,*(undefined8 *)(puVar2 + 0x18)
            ,"ais_get_frame",param_1);
    uVar6 = 0x2c;
    goto LAB_0010bc5c;
  }
  if (param_2 == (undefined4 *)0x0) {
    ais_log(0,3,"%s:%d %s p_frame_info is null\n","ais_get_frame",0x815,
            *(undefined8 *)(puVar2 + 0x18));
    ais_relinquish_user_context(*(undefined4 *)(lVar4 + 4));
    uVar6 = 0x1d;
    goto LAB_0010bc5c;
  }
  CameraLockMutex(*(undefined8 *)(lVar4 + 0x20));
  if (*(int *)(lVar4 + 0x28) != 3) {
    ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_get_frame",0x820,
            *(undefined8 *)(puVar2 + 0x18),"ais_get_frame",lVar4,
            CONCAT44(uVar11,*(int *)(lVar4 + 0x28)));
    CameraUnlockMutex(*(undefined8 *)(lVar4 + 0x20));
    ais_relinquish_user_context(*(undefined4 *)(lVar4 + 4));
    uVar6 = 0xd;
    goto LAB_0010bc5c;
  }
  CameraUnlockMutex(*(undefined8 *)(lVar4 + 0x20));
  if (param_3 - 1 < 0xfffffffffffffffd || param_3 == 0xfffffffffffffffe) {
    iVar3 = clock_gettime(1,&local_78);
    if (iVar3 != -1) {
      ais_log(0,7,"%s:%d %s %s: t.tv_sec %d t.tv_nsec %d: timeout %d ns \n","ais_get_frame",0x83e,
              *(undefined8 *)(puVar2 + 0x38),"ais_get_frame",param_3 / 1000000000,
              param_3 % 1000000000,param_3);
      local_78.tv_sec = local_78.tv_sec + param_3 / 1000000000;
      local_78.tv_nsec = local_78.tv_nsec + param_3 % 1000000000;
      if (999999999 < local_78.tv_nsec) {
        local_78.tv_sec = local_78.tv_sec + 1;
        local_78.tv_nsec = local_78.tv_nsec + -1000000000;
      }
      goto LAB_0010ba68;
    }
    uVar9 = *(undefined8 *)(puVar2 + 0x18);
    piVar5 = (int *)__errno();
    pcVar7 = strerror(*piVar5);
    ais_log(0,3,"%s:%d %s %s: clock_gettime failed: %s\n","ais_get_frame",0x831,uVar9,
            "ais_get_frame",pcVar7);
    uVar8 = ERRNO_TO_RESULT(*piVar5);
    uVar6 = uVar8 & 0xffffffff;
    if ((int)uVar8 == 0) goto LAB_0010ba68;
  }
  else {
LAB_0010ba68:
    __mutex = (pthread_mutex_t *)(lVar4 + 0xa48);
    pthread_mutex_lock(__mutex);
    do {
      if (*(int *)(lVar4 + 0x28) != 3) {
        ais_log(0,3,"%s:%d %s %s: abort called\n","ais_get_frame",0x853,
                *(undefined8 *)(puVar2 + 0x18),"ais_get_frame",0);
        uVar6 = 0x2f;
        local_7c[0] = '\x01';
LAB_0010bbb8:
        pthread_mutex_unlock(__mutex);
        goto LAB_0010bbc0;
      }
      uVar6 = CameraQueueIsEmpty(*(undefined8 *)(lVar4 + 0xa70),local_7c);
      uVar6 = uVar6 & 0xffffffff;
      if (local_7c[0] == '\0') goto LAB_0010bbb8;
      if (param_3 == 0) {
        __errnum = 0;
        uVar6 = 0x2f;
      }
      else if (param_3 == 0xffffffffffffffff) {
        __errnum = pthread_cond_wait((pthread_cond_t *)(lVar4 + 0xa18),__mutex);
      }
      else {
        __errnum = pthread_cond_timedwait((pthread_cond_t *)(lVar4 + 0xa18),__mutex,&local_78);
      }
      uVar10 = (ulong)__errnum;
      uVar8 = uVar6;
      ais_log(0,7,"%s:%d %s ais_get_frame usrctxt %p isEmpty %d result %d rc %d\n","ais_get_frame",
              0x874,*(undefined8 *)(puVar2 + 0x38),lVar4,local_7c[0],uVar10,uVar6);
    } while (((int)uVar6 == 0 && __errnum == 0) && (local_7c[0] != '\0'));
    pthread_mutex_unlock(__mutex);
    if (__errnum == 0) {
LAB_0010bbc0:
      if ((int)uVar6 == 0) {
        if (local_7c[0] == '\0') {
          uVar8 = CameraQueueDequeue(*(undefined8 *)(lVar4 + 0xa70),param_2);
          uVar6 = uVar8 & 0xffffffff;
          if ((int)uVar8 == 0) {
            uVar6 = ais_config_set_buffer_state(lVar4 + 0x158,*param_2,8);
            goto LAB_0010bb78;
          }
        }
        else {
          uVar6 = 0;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s %s: CameraQueueIsEmpty call failed: %d\n","ais_get_frame",0x883,
                *(undefined8 *)(puVar2 + 0x18),"ais_get_frame",uVar6);
      }
    }
    else {
      uVar9 = *(undefined8 *)(puVar2 + 0x18);
      pcVar7 = strerror(__errnum);
      ais_log(0,3,"%s:%d %s %s: pthread_cond_wait failed: %s\n","ais_get_frame",0x87d,uVar9,
              "ais_get_frame",pcVar7,uVar10,uVar8);
      uVar6 = ERRNO_TO_RESULT(__errnum);
LAB_0010bb78:
      uVar6 = uVar6 & 0xffffffff;
    }
    ais_log(0,7,"%s:%d %s ais_get_frame usrctxt %p rc=%d, idx=%d\n","ais_get_frame",0x89a,
            *(undefined8 *)(puVar2 + 0x38),lVar4,uVar6,*param_2);
  }
  ais_relinquish_user_context(*(undefined4 *)(lVar4 + 4));
LAB_0010bc5c:
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar6;
}


// ==== FUNC ERRNO_TO_RESULT @ 0010bcac (fileoff-ish base 00100000)

undefined8 ERRNO_TO_RESULT(undefined4 param_1)

{
  undefined8 uVar1;
  
  uVar1 = 1;
  switch(param_1) {
  case 0:
    return 0;
  case 1:
    return 0x29;
  case 2:
  case 9:
    return 0x2a;
  case 3:
  case 0x13:
    return 0x16;
  case 4:
    return 0x2e;
  case 6:
    return 0x27;
  case 7:
  case 0x17:
  case 0x1b:
  case 0x1c:
  case 0x22:
    return 0x33;
  case 8:
    return 0x11;
  case 10:
    return 0x18;
  case 0xb:
    return 0x32;
  case 0xc:
    return 2;
  case 0xd:
    return 0x15;
  case 0xe:
    return 0x1d;
  case 0x10:
  case 0x1a:
    return 0x20;
  case 0x11:
    return 0x1a;
  case 0x16:
    return 0xe;
  case 0x18:
  case 0x1f:
    return 0x2d;
  case 0x1e:
    return 0x31;
  case 0x5f:
    return 0x14;
  case 0x6e:
    uVar1 = 0xc;
  }
  return uVar1;
}


// ==== FUNC ais_release_frame @ 0010bdd0 (fileoff-ish base 00100000)

int ais_release_frame(undefined8 param_1,undefined4 param_2)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,6,"%s:%d %s %s: enter %p\n","ais_release_frame",0x8b6,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),"ais_release_frame",param_1);
  lVar3 = ais_get_user_context(param_1);
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s %s invalid hndl %p\n","ais_release_frame",0x8e6,
            *(undefined8 *)(puVar1 + 0x18),"ais_release_frame",param_1);
    iVar2 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar3 + 0x20));
    if (*(int *)(lVar3 + 0x28) == 3) {
      iVar2 = ais_config_get_buffer_state(lVar3 + 0x158,param_2);
      if (iVar2 == 8) {
        iVar2 = ais_config_vfe_queue_buffer(DAT_00117b58,lVar3,lVar3 + 0x158,param_2);
        if (iVar2 != 0) {
          ais_log(0,3,"%s:%d %s %s queue_buffer fail %u\n","ais_release_frame",0x8cf,
                  *(undefined8 *)(puVar1 + 0x18),"ais_release_frame",param_2);
        }
      }
      else {
        ais_log(0,3,"%s:%d %s %s this buffer has already been released %u\n","ais_release_frame",
                0x8dc,*(undefined8 *)(puVar1 + 0x18),"ais_release_frame",param_2);
        iVar2 = 0;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s %s usrctxt %p in incorrect state %d\n","ais_release_frame",0x8c1,
              *(undefined8 *)(puVar1 + 0x18),"ais_release_frame",lVar3,*(int *)(lVar3 + 0x28));
      iVar2 = 0xd;
    }
    CameraUnlockMutex(*(undefined8 *)(lVar3 + 0x20));
    ais_relinquish_user_context(*(undefined4 *)(lVar3 + 4));
  }
  return iVar2;
}


// ==== FUNC ais_relinquish_user_context @ 0010bf74 (fileoff-ish base 00100000)

void ais_relinquish_user_context(uint param_1)

{
  int iVar1;
  undefined8 uVar2;
  ulong uVar3;
  int *piVar4;
  long lVar5;
  
  if (0x1f < param_1) {
    return;
  }
  CameraLockMutex(DAT_00117638);
  uVar3 = (ulong)param_1;
  piVar4 = &DAT_00117640 + uVar3 * 8;
  if (*piVar4 != 0) {
    iVar1 = (&DAT_00117650)[uVar3 * 8];
    (&DAT_00117650)[uVar3 * 8] = iVar1 + -1;
    if ((*piVar4 == 2) && (iVar1 + -1 == 0)) {
      *piVar4 = 0;
      uVar2 = DAT_00117638;
      lVar5 = (&DAT_00117658)[uVar3 * 4];
      (&DAT_00117658)[uVar3 * 4] = 0;
      CameraUnlockMutex(uVar2);
      if (lVar5 == 0) {
        return;
      }
      ais_usr_context_destroy(lVar5);
      return;
    }
  }
  CameraUnlockMutex(DAT_00117638);
  return;
}


// ==== FUNC ais_config_input_initialize @ 0010c028 (fileoff-ish base 00100000)

int ais_config_input_initialize(long param_1,undefined8 param_2)

{
  undefined4 *puVar1;
  uint uVar2;
  long lVar3;
  undefined *puVar4;
  int iVar5;
  long *plVar6;
  long lVar7;
  char *pcVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  ulong uVar11;
  long lVar12;
  undefined4 *puVar13;
  long *plVar14;
  long *plVar15;
  ulong *puVar16;
  ulong uVar17;
  undefined8 local_a0;
  int local_98;
  uint local_94;
  ulong local_90 [6];
  
  lVar3 = tpidr_el0;
  local_90[5] = *(long *)(lVar3 + 0x28);
  local_90[4] = 0;
  local_90[1] = 0;
  local_90[0] = 0;
  local_90[3] = 0;
  local_90[2] = 0;
  local_94 = 0;
  if (param_1 == 0) {
    iVar5 = 0xe;
  }
  else {
    plVar6 = (long *)CameraAllocate(3,0xf680);
    if (plVar6 == (long *)0x0) {
      ais_log(0,3,"%s:%d %s Failed to allocate context\n","ais_config_input_initialize",0xf9,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      iVar5 = 2;
    }
    else {
      std_memset(plVar6,0,0xf680);
      lVar7 = CameraAllocate(3,0xc0);
      local_98 = 0x10;
      iVar5 = CameraPlatformGetChannelData(lVar7,&local_98);
      if (iVar5 == 0) {
        if (0 < local_98) {
          lVar12 = 0;
          puVar13 = (undefined4 *)(lVar7 + 4);
          plVar14 = plVar6 + 0x1ea8;
          do {
            lVar12 = lVar12 + 1;
            *(undefined4 *)((long)plVar14 + -4) = puVar13[-1];
            *(undefined4 *)plVar14 = *puVar13;
            puVar1 = puVar13 + 1;
            puVar13 = puVar13 + 3;
            *(undefined4 *)((long)plVar14 + 4) = *puVar1;
            plVar14 = (long *)((long)plVar14 + 0x14);
          } while (lVar12 < local_98);
        }
        *(int *)((long)plVar6 + 0xf67c) = local_98;
        CameraFree(3,lVar7);
        std_memset(local_90,0,0x28);
        iVar5 = CameraDeviceManagerGetAvailableDevices(param_2,2,local_90,5,&local_94);
        if (iVar5 == 0) {
          if ((int)local_94 < 6) {
            *(uint *)(plVar6 + 0x1ea7) = local_94;
            if (local_94 != 0) {
              uVar17 = 0;
              do {
                puVar4 = PTR_AIS_LOG_LVL_STR_001162a8;
                plVar14 = plVar6 + uVar17 * 0x621 + 2;
                uVar11 = local_90[uVar17];
                puVar16 = (ulong *)(plVar14 + 2);
                *puVar16 = uVar11;
                iVar5 = (int)local_90[uVar17];
                uVar2 = *(uint *)((long)plVar6 + 0xf67c);
                *(int *)plVar14 = iVar5;
                if (uVar2 != 0) {
                  uVar11 = 1;
                  plVar15 = plVar6 + 0x1ea9;
                  while( true ) {
                    if ((int)plVar15[-1] == iVar5) {
                      *(int *)plVar15 = (int)uVar17;
                    }
                    if (uVar2 <= uVar11) break;
                    iVar5 = (int)*plVar14;
                    plVar15 = (long *)((long)plVar15 + 0x14);
                    uVar11 = uVar11 + 1;
                  }
                  uVar11 = (ulong)(uint)*puVar16;
                }
                ais_log(0,5,"%s:%d %s Open sensor with ID: 0x%x ...\n","ais_config_input_initialize"
                        ,0x146,*(undefined8 *)(puVar4 + 0x28),uVar11);
                local_a0 = 0;
                iVar5 = CameraPlatformGetInputDeviceInterface((int)*plVar14,&local_a0);
                if (iVar5 == 0) {
                  uVar11 = *puVar16;
                  plVar14 = plVar6 + uVar17 * 0x621 + 3;
                  *(undefined4 *)(plVar6 + uVar17 * 0x621 + 0x620) = (undefined4)local_a0;
                  *(undefined4 *)((long)plVar6 + uVar17 * 0x3108 + 0x3104) = local_a0._4_4_;
                  iVar5 = CameraDeviceOpen(param_2,(uint)uVar11,plVar14);
                  if (iVar5 != 0) {
                    *plVar14 = 0;
                    pcVar8 = "%s:%d %s Could not open sensor with ID: 0x%x\n";
                    uVar2 = (uint)*puVar16;
                    uVar9 = 0x15e;
                    uVar10 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18);
                    goto LAB_0010c2d4;
                  }
                  iVar5 = CameraDeviceControl(*plVar14,0x54,0,0,0,0,0);
                  if (iVar5 == 0) {
                    iVar5 = CameraDeviceRegisterCallback
                                      (*plVar14,ais_config_input_device_callback,plVar6);
                    if (iVar5 != 0) {
                      pcVar8 = "%s:%d %s Could not set callback for sensor with ID: 0x%x\n";
                      uVar9 = 0x170;
                      goto LAB_0010c470;
                    }
                    *(undefined4 *)((long)plVar6 + uVar17 * 0x3108 + 0x310c) = 1;
                  }
                  else {
                    pcVar8 = "%s:%d %s Could not detect sensor with ID: 0x%x\n";
                    uVar9 = 0x168;
LAB_0010c470:
                    ais_log(0,3,pcVar8,"ais_config_input_initialize",uVar9,
                            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),(uint)*puVar16);
                  }
                }
                else {
                  uVar10 = *(undefined8 *)(puVar4 + 0x18);
                  uVar2 = (uint)*puVar16;
                  pcVar8 = "%s:%d %s Could not get sensor interface info for device ID : 0x%x\n";
                  uVar9 = 0x14d;
LAB_0010c2d4:
                  ais_log(0,3,pcVar8,"ais_config_input_initialize",uVar9,uVar10,uVar2);
                }
                uVar17 = uVar17 + 1;
              } while (uVar17 < local_94);
            }
            iVar5 = 0;
            *(long **)(param_1 + 0x460) = plVar6;
            *(code **)(param_1 + 0x478) = ais_config_input_uninitialize;
            *(code **)(param_1 + 0x480) = ais_config_input_power_suspend;
            *(code **)(param_1 + 0x488) = ais_config_input_power_resume;
            *(code **)(param_1 + 0x490) = ais_config_input;
            *(code **)(param_1 + 0x498) = ais_config_input_start;
            *(code **)(param_1 + 0x4a0) = ais_config_input_stop;
            *plVar6 = param_1;
            goto LAB_0010c248;
          }
          ais_log(0,3,"%s:%d %s Queried more inputs (%d) than can handle (%d)\n",
                  "ais_config_input_initialize",299,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),local_94,5);
          iVar5 = 0x23;
        }
        else {
          ais_log(0,3,"%s:%d %s Failed to get available input devices\n",
                  "ais_config_input_initialize",0x125,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
        }
      }
      else {
        ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_input_initialize",0x111,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),"ais_config_input_initialize",0
               );
        CameraFree(3,lVar7);
        iVar5 = 1;
      }
      CameraFree(3,plVar6);
    }
  }
LAB_0010c248:
  if (*(long *)(lVar3 + 0x28) != local_90[5]) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar5;
}


// ==== FUNC ais_config_input_device_callback @ 0010c4f0 (fileoff-ish base 00100000)

void ais_config_input_device_callback(long *param_1,int param_2,int param_3,int *param_4)

{
  long lVar1;
  undefined *puVar2;
  long lVar3;
  undefined8 uVar4;
  char *pcVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  long *plVar8;
  ulong uVar9;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  undefined8 local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  if (param_3 != 0x50) {
    ais_log(0,3,"%s:%d %s Received input callback with incorrect size=%d\n",
            "ais_config_input_device_callback",0x9e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_3);
    uVar4 = 0xe;
    goto LAB_0010c75c;
  }
  if (param_1 == (long *)0x0) {
    ais_log(0,3,"%s:%d %s Received input callback with null data\n",
            "ais_config_input_device_callback",0xa3,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar4 = 0x1d;
    goto LAB_0010c75c;
  }
  ais_log(0,7,"%s:%d %s Received %d\n","ais_config_input_device_callback",0xa7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),param_2);
  if (param_2 == 2) {
    uVar7 = *(undefined8 *)(puVar2 + 0x18);
    pcVar5 = "%s:%d %s Received INPUT_MSG_ID_FATAL_ERROR\n";
    uVar4 = 3;
    uVar6 = 0xd2;
LAB_0010c754:
    ais_log(0,uVar4,pcVar5,"ais_config_input_device_callback",uVar6,uVar7);
  }
  else {
    if (param_2 == 1) {
      uVar7 = *(undefined8 *)(puVar2 + 0x18);
      pcVar5 = "%s:%d %s Received INPUT_MSG_ID_MODE_CHANGE\n";
      uVar4 = 3;
      uVar6 = 0xcd;
      goto LAB_0010c754;
    }
    if (param_2 == 0) {
      local_50 = 0;
      uStack_68 = 0;
      local_70 = 0;
      uStack_58 = 0;
      uStack_60 = 0;
      uStack_88 = 0;
      local_90 = 0;
      uStack_78 = 0;
      uStack_80 = 0;
      if (param_4 == (int *)0x0) {
        uVar7 = *(undefined8 *)(puVar2 + 0x18);
        pcVar5 = "%s:%d %s Invalid imaging input message\n";
        uVar4 = 3;
        uVar6 = 0xc6;
      }
      else {
        uVar9 = 5;
        ais_log(0,5,"%s:%d %s LOCK_STATUS for source %d is %d for device-id 0x%x\n",
                "ais_config_input_device_callback",0xb4,*(undefined8 *)(puVar2 + 0x28),param_4[2],
                param_4[3],*param_4);
        local_90 = CONCAT44(local_90._4_4_,3);
        if (*(uint *)(param_1 + 0x1ea7) != 0) {
          uVar9 = 0;
          plVar8 = param_1 + 2;
          do {
            if ((int)*plVar8 == *param_4) goto LAB_0010c600;
            uVar9 = uVar9 + 1;
            plVar8 = plVar8 + 0x621;
          } while (*(uint *)(param_1 + 0x1ea7) != uVar9);
          uVar9 = 5;
        }
LAB_0010c600:
        lVar3 = *param_1;
        uStack_88 = CONCAT44(param_4[2],(int)uVar9);
        uStack_80 = CONCAT44(uStack_80._4_4_,(uint)(param_4[3] != 0));
        if ((lVar3 != 0) && (*(code **)(lVar3 + 0x5c0) != (code *)0x0)) {
          (**(code **)(lVar3 + 0x5c0))(lVar3,&local_90);
          goto LAB_0010c758;
        }
        uVar7 = *(undefined8 *)(puVar2 + 0x10);
        pcVar5 = "%s:%d %s No engine callback function\n";
        uVar4 = 2;
        uVar6 = 0xc1;
      }
      goto LAB_0010c754;
    }
    ais_log(0,3,"%s:%d %s Received unknown input msg id %d\n","ais_config_input_device_callback",
            0xd6,*(undefined8 *)(puVar2 + 0x18),param_2);
  }
LAB_0010c758:
  uVar4 = 0;
LAB_0010c75c:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}


// ==== FUNC ais_config_input_uninitialize @ 0010c78c (fileoff-ish base 00100000)

undefined8 ais_config_input_uninitialize(long param_1)

{
  uint uVar1;
  ulong uVar2;
  ulong uVar3;
  long *plVar4;
  
  uVar1 = *(uint *)(param_1 + 0xf538);
  uVar2 = (ulong)uVar1;
  if (uVar1 != 0) {
    uVar3 = 0;
    plVar4 = (long *)(param_1 + 0x18);
    do {
      if (*plVar4 != 0) {
        CameraDeviceClose();
        uVar2 = (ulong)*(uint *)(param_1 + 0xf538);
      }
      uVar3 = uVar3 + 1;
      plVar4 = plVar4 + 0x621;
    } while (uVar3 < uVar2);
  }
  CameraFree(3,param_1);
  return 0;
}


// ==== FUNC ais_config_input_power_suspend @ 0010c814 (fileoff-ish base 00100000)

undefined8 ais_config_input_power_suspend(long param_1)

{
  uint *puVar1;
  undefined *puVar2;
  int iVar3;
  ulong uVar4;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  puVar1 = (uint *)(param_1 + 0xf538);
  if (*puVar1 != 0) {
    uVar4 = 0;
    do {
      if (((*(long *)(param_1 + 0x18) != 0) && (*(int *)(param_1 + 0x310c) != 0)) &&
         (iVar3 = CameraDeviceControl(*(long *)(param_1 + 0x18),2,0,0,0,0,0), iVar3 != 0)) {
        ais_log(0,5,"%s:%d %s Could not detect channels for sensor with ID: 0x%x\n",
                "ais_config_input_power_suspend",0x1c4,*(undefined8 *)(puVar2 + 0x28),
                *(undefined4 *)(param_1 + 0x20));
      }
      uVar4 = uVar4 + 1;
      param_1 = param_1 + 0x3108;
    } while (uVar4 < *puVar1);
  }
  return 0;
}


// ==== FUNC ais_config_input_power_resume @ 0010c8f0 (fileoff-ish base 00100000)

undefined8 ais_config_input_power_resume(long param_1)

{
  uint *puVar1;
  undefined *puVar2;
  int iVar3;
  ulong uVar4;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  puVar1 = (uint *)(param_1 + 0xf538);
  if (*puVar1 != 0) {
    uVar4 = 0;
    do {
      if (((*(long *)(param_1 + 0x18) != 0) && (*(int *)(param_1 + 0x310c) != 0)) &&
         (iVar3 = CameraDeviceControl(*(long *)(param_1 + 0x18),3,0,0,0,0,0), iVar3 != 0)) {
        ais_log(0,5,"%s:%d %s Could not detect channels for sensor with ID: 0x%x\n",
                "ais_config_input_power_resume",0x1ea,*(undefined8 *)(puVar2 + 0x28),
                *(undefined4 *)(param_1 + 0x20));
      }
      uVar4 = uVar4 + 1;
      param_1 = param_1 + 0x3108;
    } while (uVar4 < *puVar1);
  }
  return 0;
}


// ==== FUNC ais_config_input @ 0010c9cc (fileoff-ish base 00100000)

ulong ais_config_input(long param_1,long param_2)

{
  long lVar1;
  uint uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  long lVar6;
  undefined *puVar7;
  ulong uVar8;
  char *pcVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  ulong uVar12;
  undefined8 local_68;
  undefined4 local_60;
  long local_58;
  
  lVar6 = tpidr_el0;
  local_58 = *(long *)(lVar6 + 0x28);
  if ((param_1 != 0) && (param_2 != 0)) {
    lVar1 = param_1 + 0x10;
    if ((*(uint *)(lVar1 + (ulong)*(uint *)(param_2 + 0xc0) * 0x3108 + 0x3100) >>
         (ulong)(*(uint *)(param_2 + 0xc4) & 0x1f) & 1) != 0) {
      local_68 = local_68 & 0xffffffff00000000;
      uVar8 = CameraDeviceControl(*(undefined8 *)
                                   (lVar1 + (ulong)*(uint *)(param_2 + 0xc0) * 0x3108 + 8),0x22,
                                  &local_68,4,0,0,0);
      uVar12 = uVar8 & 0xffffffff;
      if ((int)uVar8 == 0) {
        if ((*(byte *)(param_2 + 0xf8) >> 4 & 1) != 0) {
          local_68 = *(ulong *)(param_2 + 0xfc);
          local_60 = 0;
          uVar8 = ais_config_input_s_param(param_1,param_2,7,&local_68);
          uVar12 = uVar8 & 0xffffffff;
          ais_log(0,5,"%s:%d %s QCARCAM_PARAM_RESOLUTION is set to %dx%d\n","ais_config_input",0x29c
                  ,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28),local_68 & 0xffffffff,
                  local_68._4_4_);
          if ((int)uVar8 != 0) goto LAB_0010cb9c;
        }
        uVar2 = *(uint *)(param_2 + 0xc0);
        uVar4 = *(undefined4 *)(param_2 + 0xc4);
        local_60 = 0;
        local_68 = 0;
        std_memset(&local_68,0,0xc);
        uVar12 = CameraDeviceControl(*(undefined8 *)(lVar1 + (ulong)uVar2 * 0x3108 + 8),0x58,0,0,
                                     &local_68,0xc,0);
        puVar7 = PTR_AIS_LOG_LVL_STR_001162a8;
        if ((int)uVar12 == 0) {
          uVar10 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28);
          *(undefined4 *)(param_2 + 200) = (undefined4)local_68;
          *(undefined4 *)(param_2 + 0xcc) = local_68._4_4_;
          *(undefined4 *)(param_2 + 0xd0) = local_60;
          ais_log(uVar12,5,"%s:%d %s settle %d lanes %d mask 0x%x\n","ais_config_input",0x2a7,uVar10
                  ,local_60,local_68 & 0xffffffff,local_68._4_4_);
          uVar12 = ais_config_input_g_param(param_1,param_2,3,param_2 + 0xd4);
          uVar4 = *(undefined4 *)(param_2 + 0xd4);
          uVar5 = *(undefined4 *)(param_2 + 0xd8);
          uVar3 = *(undefined4 *)(param_2 + 0xdc);
          uVar11 = *(undefined8 *)(puVar7 + 0x28);
          pcVar9 = "%s:%d %s width %d height %d fps %d vc %d dt %d interlaced %d\n";
          uVar10 = 0x2b3;
        }
        else {
          ais_log(0,3,"%s:%d %s Error retrieving csi params for devId %d srcId %d result=%d\n",
                  "ais_config_input_g_param",0x3d7,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),(ulong)uVar2,uVar4,
                  (int)uVar12);
          uVar3 = *(undefined4 *)(param_2 + 0xcc);
          uVar4 = *(undefined4 *)(param_2 + 0xd0);
          uVar5 = *(undefined4 *)(param_2 + 200);
          uVar11 = *(undefined8 *)(puVar7 + 0x28);
          pcVar9 = "%s:%d %s settle %d lanes %d mask 0x%x\n";
          uVar10 = 0x2a7;
        }
        uVar12 = uVar12 & 0xffffffff;
        ais_log(0,5,pcVar9,"ais_config_input",uVar10,uVar11,uVar4,uVar5,uVar3);
      }
      goto LAB_0010cb9c;
    }
  }
  ais_log(0,3,"%s:%d %s Input %d not connected\n","ais_config_input",0x285,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),*(undefined4 *)(param_2 + 0x18));
  uVar12 = 0xe;
LAB_0010cb9c:
  if (*(long *)(lVar6 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar12;
}


// ==== FUNC ais_config_input_start @ 0010cc70 (fileoff-ish base 00100000)

int ais_config_input_start(long param_1,long param_2)

{
  char cVar1;
  uint uVar2;
  ulong uVar3;
  undefined *puVar4;
  int iVar5;
  long lVar6;
  
  puVar4 = PTR_AIS_LOG_LVL_STR_001162a8;
  uVar2 = *(uint *)(param_2 + 0xc0);
  uVar3 = (ulong)uVar2;
  iVar5 = *(int *)(param_2 + 0xc4);
  ais_log(0,3,"%s:%d %s 0801-03 devId = %d,srcId = %d\n","ais_config_input_start",0x2ca,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),uVar3,iVar5);
  param_1 = param_1 + 0x10;
  lVar6 = param_1 + uVar3 * 0x3108;
  if (*(int *)(lVar6 + 0x30fc) == 3) {
    if ((uVar2 == 1) || (uVar2 == 0 && iVar5 == 3)) {
      iVar5 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar3 * 0x3108 + 8),4,0,0,0,0,0);
      if (iVar5 != 0) {
        ais_log(0,3,"%s:%d %s Failed to start input device %d rc=%d\n","ais_config_input_start",
                0x2d2,*(undefined8 *)(puVar4 + 0x18),uVar3,iVar5);
        return iVar5;
      }
      *(undefined4 *)(lVar6 + 0x30fc) = 4;
    }
  }
  param_1 = param_1 + uVar3 * 0x3108;
  cVar1 = *(char *)(param_1 + 0x30f9) + '\x01';
  *(char *)(param_1 + 0x30f9) = cVar1;
  ais_log(0,6,"%s:%d %s input start refcnt %d\n","ais_config_input_start",0x2e1,
          *(undefined8 *)(puVar4 + 0x30),cVar1);
  return 0;
}


// ==== FUNC ais_config_input_stop @ 0010cdcc (fileoff-ish base 00100000)

int ais_config_input_stop(long param_1,long param_2)

{
  char *pcVar1;
  char cVar2;
  undefined *puVar3;
  int iVar4;
  long lVar5;
  ulong uVar6;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  uVar6 = (ulong)*(uint *)(param_2 + 0xc0);
  param_1 = param_1 + 0x10;
  pcVar1 = (char *)(param_1 + uVar6 * 0x3108 + 0x30f9);
  cVar2 = *pcVar1;
  if (cVar2 != '\0') {
    *pcVar1 = cVar2 + -1;
    ais_log(0,6,"%s:%d %s input stop CID: 0x%x ref %d\n","ais_config_input_stop",0x2fe,
            *(undefined8 *)(puVar3 + 0x30),*(undefined4 *)(param_2 + 0x30),cVar2 + -1);
    if (*pcVar1 != '\0') {
      return 0;
    }
    lVar5 = param_1 + uVar6 * 0x3108;
    if (*(int *)(lVar5 + 0x30fc) == 4) {
      ais_log(0,5,"%s:%d %s No active users stop device %d\n","ais_config_input_stop",0x303,
              *(undefined8 *)(puVar3 + 0x28),uVar6);
      iVar4 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar6 * 0x3108 + 8),5,0,0,0,0,0);
      if (iVar4 != 0) {
        ais_log(0,3,"%s:%d %s Failed to stop input device %d rc=%d\n","ais_config_input_stop",0x307,
                *(undefined8 *)(puVar3 + 0x18),uVar6,iVar4);
      }
      *(undefined4 *)(lVar5 + 0x30fc) = 3;
      return iVar4;
    }
  }
  return 0;
}


// ==== FUNC ais_config_input_detect_all @ 0010cf18 (fileoff-ish base 00100000)

undefined8 ais_config_input_detect_all(long param_1)

{
  long lVar1;
  long lVar2;
  undefined4 *puVar3;
  uint uVar4;
  int iVar5;
  undefined8 uVar6;
  ulong uVar7;
  int *piVar8;
  ulong uVar9;
  long lVar10;
  undefined *puVar11;
  int *piVar12;
  int *piVar13;
  long *plVar14;
  
  if (*(uint *)(param_1 + 0xf538) != 0) {
    uVar9 = 0;
    lVar1 = param_1 + 0x10;
    lVar2 = param_1 + 0xf53c;
    piVar13 = (int *)(param_1 + 0x1670);
    puVar11 = PTR_AIS_LOG_LVL_STR_001162a8;
    do {
      plVar14 = (long *)(lVar1 + uVar9 * 0x3108 + 8);
      if ((*plVar14 != 0) && (lVar10 = lVar1 + uVar9 * 0x3108, *(int *)(lVar10 + 0x30fc) == 1)) {
        puVar3 = (undefined4 *)(lVar1 + uVar9 * 0x3108 + 0x3100);
        uVar6 = CameraDeviceControl(*plVar14,0x55,0,0,puVar3,4,0);
        if ((int)uVar6 == 0) {
          ais_log(uVar6,6,"%s:%d %s src id enable mask = %x\n\n","ais_config_input_detect_all",0x215
                  ,*(undefined8 *)(puVar11 + 0x30),*puVar3);
          iVar5 = CameraDeviceControl(*plVar14,0x56,0,0,lVar1 + uVar9 * 0x3108 + 0x18,0x1648,0);
          if ((iVar5 == 0) &&
             (iVar5 = CameraDeviceControl(*plVar14,0x57,0,0,lVar1 + uVar9 * 0x3108 + 0x1660,0x1a84,0
                                         ), iVar5 == 0)) {
            piVar12 = (int *)(lVar1 + uVar9 * 0x3108);
            puVar3 = (undefined4 *)(lVar10 + 0x30fc);
            lVar10 = 0;
            *(undefined1 *)(piVar12 + 0xc3e) = 1;
            *puVar3 = 2;
            do {
              iVar5 = *piVar12;
              if (iVar5 == *(int *)(lVar2 + lVar10 * 0x14 + 4)) {
                uVar4 = piVar12[0xc38];
                if (uVar4 != 0) {
                  uVar7 = 0;
                  piVar8 = piVar13;
                  do {
                    if (*piVar8 == *(int *)(lVar2 + lVar10 * 0x14 + 8)) {
                      *(undefined1 *)(lVar2 + lVar10 * 0x14 + 0x10) = 1;
                      if (piVar12[0xc38] != (uint)uVar7) goto LAB_0010d0e4;
                      break;
                    }
                    uVar7 = uVar7 + 1;
                    piVar8 = piVar8 + 0x6a;
                  } while (uVar4 != uVar7);
                }
                ais_log(0,3,"%s:%d %s Cannot match dev %d src %d to sensor subchannels\n",
                        "ais_config_input_detect_all",0x240,
                        *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),iVar5,
                        *(undefined4 *)(lVar2 + lVar10 * 0x14 + 8));
              }
LAB_0010d0e4:
              lVar10 = lVar10 + 1;
            } while (lVar10 != 0x10);
            iVar5 = CameraDeviceControl(*plVar14,0,0,0,0,0,0);
            puVar11 = PTR_AIS_LOG_LVL_STR_001162a8;
            if (iVar5 == 0) {
              *puVar3 = 3;
              puVar11 = PTR_AIS_LOG_LVL_STR_001162a8;
            }
            else {
              ais_log(0,3,"%s:%d %s Failed to power on input device %d rc=%d\n",
                      "ais_config_input_detect_all",0x24a,
                      *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),uVar9 & 0xffffffff,iVar5)
              ;
            }
          }
        }
        else {
          ais_log(0,5,"%s:%d %s Could not detect channels for sensor with ID: 0x%x\n",
                  "ais_config_input_detect_all",0x212,*(undefined8 *)(puVar11 + 0x28),
                  *(undefined4 *)(lVar1 + uVar9 * 0x3108 + 0x10));
        }
      }
      uVar9 = uVar9 + 1;
      piVar13 = piVar13 + 0xc42;
    } while (uVar9 < *(uint *)(param_1 + 0xf538));
  }
  return 0;
}


// ==== FUNC ais_config_input_is_available @ 0010d1f4 (fileoff-ish base 00100000)

undefined1 ais_config_input_is_available(long param_1,int param_2)

{
  undefined *puVar1;
  ulong uVar2;
  char *pcVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  if (*(int *)(param_1 + 0xf67c) != 0) {
    pcVar3 = (char *)(param_1 + 0xf54c);
    uVar2 = 0;
    do {
      ais_log(0,3,"%s:%d %s input_id = %d, mapp_input_id = %d, available = %d\n\n",
              "ais_config_input_is_available",0x269,*(undefined8 *)(puVar1 + 0x18),param_2,
              *(undefined4 *)(pcVar3 + -0x10),*pcVar3);
      if (*(int *)(pcVar3 + -0x10) == param_2) {
        return *pcVar3 == '\0';
      }
      uVar2 = uVar2 + 1;
      pcVar3 = pcVar3 + 0x14;
    } while (uVar2 < *(uint *)(param_1 + 0xf67c));
  }
  return 0x16;
}


// ==== FUNC ais_config_input_s_param @ 0010d2cc (fileoff-ish base 00100000)

ulong ais_config_input_s_param(long param_1,long param_2,int param_3,undefined8 param_4)

{
  long lVar1;
  undefined *puVar2;
  uint uVar3;
  ulong uVar4;
  char *pcVar5;
  undefined8 uVar6;
  undefined4 uVar7;
  ulong uVar8;
  undefined4 local_d0;
  undefined4 local_cc;
  undefined4 uStack_c8;
  undefined4 uStack_c4;
  undefined4 uStack_c0;
  undefined4 uStack_bc;
  undefined4 uStack_b8;
  undefined4 uStack_b4;
  undefined4 uStack_b0;
  undefined4 uStack_ac;
  undefined4 local_a8;
  undefined4 uStack_a4;
  undefined4 uStack_a0;
  undefined4 uStack_9c;
  undefined4 local_98;
  undefined4 uStack_94;
  undefined4 uStack_90;
  undefined4 uStack_8c;
  undefined4 local_88;
  undefined4 uStack_84;
  undefined4 uStack_80;
  undefined4 uStack_7c;
  undefined4 local_78;
  undefined4 uStack_74;
  undefined4 uStack_70;
  undefined4 uStack_6c;
  undefined4 local_68;
  undefined4 uStack_64;
  undefined4 uStack_60;
  undefined4 uStack_5c;
  undefined8 local_58;
  undefined4 local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  if (param_3 - 6U < 8) {
    uVar4 = (ulong)*(uint *)(param_2 + 0xc0);
    uVar7 = *(undefined4 *)(param_2 + 0xc4);
    switch(param_3) {
    case 6:
      uVar4 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x22,param_4,4,0,
                                  0,0,param_3);
      if (*(long *)(lVar1 + 0x28) == local_48) {
        return uVar4;
      }
      goto LAB_0010d7bc;
    case 7:
      local_d0 = *(undefined4 *)(param_2 + 0xfc);
      local_cc = *(undefined4 *)(param_2 + 0x100);
      uStack_c8 = 0;
      ais_log(0,3,"%s:%d %s %s 1 width:%d, height:%d\n","ais_config_input_s_param",0x331,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),"ais_config_input_s_param",
              local_d0,local_cc);
      uVar8 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x3c,&local_d0,
                                  0xc,0,0,0);
      uVar8 = uVar8 & 0xffffffff;
      ais_log(0,3,"%s:%d %s %s 2 width:%d, height:%d\n","ais_config_input_s_param",0x335,
              *(undefined8 *)(puVar2 + 0x18),"ais_config_input_s_param",local_d0,local_cc);
      uVar6 = *(undefined8 *)(puVar2 + 0x18);
      *(undefined4 *)(param_2 + 0xfc) = local_d0;
      *(undefined4 *)(param_2 + 0x100) = local_cc;
      ais_log(0,3,"%s:%d %s %s 3 width:%d, height:%d\n","ais_config_input_s_param",0x338,uVar6,
              "ais_config_input_s_param",local_d0,local_cc);
      break;
    case 8:
      uStack_bc = *(undefined4 *)(param_2 + 0x108);
      local_d0 = *(undefined4 *)(param_2 + 0x110);
      uStack_c4 = 0;
      local_cc = 0;
      uStack_b4 = 0;
      uStack_b0 = 0;
      uStack_b8 = 0;
      local_58 = 0;
      uStack_5c = 0;
      uStack_64 = 0;
      uStack_60 = 0;
      uStack_6c = 0;
      local_68 = 0;
      uStack_74 = 0;
      uStack_70 = 0;
      uStack_7c = 0;
      local_78 = 0;
      uStack_84 = 0;
      uStack_80 = 0;
      uStack_8c = 0;
      local_88 = 0;
      uStack_94 = 0;
      uStack_90 = 0;
      uStack_9c = 0;
      local_98 = 0;
      uStack_a4 = 0;
      uStack_a0 = 0;
      uStack_ac = 0;
      local_a8 = 0;
      uStack_c8 = *(undefined4 *)(param_2 + 0x10c);
      local_50 = 0x11;
      uStack_c0 = uVar7;
      uVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x59,&local_d0,
                                  0x84,0,0,0,param_3);
      uVar8 = (ulong)uVar3;
      if (uVar3 != 0) {
        pcVar5 = 
        "%s:%d %s Error setting  AIS_INPUT_EXPOSURE_CONFIG for devID =%d, inputid=%d, result=%d\n";
        uVar7 = *(undefined4 *)(param_2 + 0x18);
        uVar6 = 0x34d;
LAB_0010d77c:
        ais_log(0,3,pcVar5,"ais_config_input_s_param",uVar6,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),uVar4,uVar7,(int)uVar8);
      }
      break;
    case 9:
      uStack_60 = 0;
      uStack_5c = 0;
      local_68 = 0;
      uStack_64 = 0;
      uStack_70 = 0;
      uStack_6c = 0;
      local_78 = 0;
      uStack_74 = 0;
      uStack_80 = 0;
      uStack_7c = 0;
      local_88 = 0;
      uStack_84 = 0;
      uStack_90 = 0;
      uStack_8c = 0;
      local_98 = 0;
      uStack_94 = 0;
      uStack_a0 = 0;
      uStack_9c = 0;
      local_a8 = 0;
      uStack_a4 = 0;
      uStack_b0 = 0;
      uStack_ac = 0;
      uStack_b8 = 0;
      uStack_b4 = 0;
      uStack_c0 = 0;
      uStack_bc = 0;
      uStack_c8 = 0;
      uStack_c4 = 0;
      local_d0 = *(undefined4 *)(param_2 + 0x138);
      local_58 = 0;
      local_50 = 0x13;
      local_cc = uVar7;
      uVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x59,&local_d0,
                                  0x84,0,0,0,param_3);
      uVar8 = (ulong)uVar3;
      if (uVar3 != 0) {
        pcVar5 = 
        "%s:%d %s Error setting  AIS_INPUT_CTRL_SATURATION_CONFIG for devID =%d, inputid=%d, result=%d\n"
        ;
        uVar7 = *(undefined4 *)(param_2 + 0x18);
        uVar6 = 0x37f;
        goto LAB_0010d77c;
      }
      break;
    case 10:
      uStack_60 = 0;
      uStack_5c = 0;
      local_68 = 0;
      uStack_64 = 0;
      uStack_70 = 0;
      uStack_6c = 0;
      local_78 = 0;
      uStack_74 = 0;
      uStack_80 = 0;
      uStack_7c = 0;
      local_88 = 0;
      uStack_84 = 0;
      uStack_90 = 0;
      uStack_8c = 0;
      local_98 = 0;
      uStack_94 = 0;
      uStack_a0 = 0;
      uStack_9c = 0;
      local_a8 = 0;
      uStack_a4 = 0;
      uStack_b0 = 0;
      uStack_ac = 0;
      uStack_b8 = 0;
      uStack_b4 = 0;
      uStack_c0 = 0;
      uStack_bc = 0;
      uStack_c8 = 0;
      uStack_c4 = 0;
      local_d0 = *(undefined4 *)(param_2 + 0x13c);
      local_58 = 0;
      local_50 = 0x12;
      local_cc = uVar7;
      uVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x59,&local_d0,
                                  0x84,0,0,0,param_3);
      uVar8 = (ulong)uVar3;
      if (uVar3 != 0) {
        pcVar5 = 
        "%s:%d %s Error setting  AIS_INPUT_CTRL_HUE_CONFIG for devID =%d, inputid=%d, result=%d\n";
        uVar7 = *(undefined4 *)(param_2 + 0x18);
        uVar6 = 0x38f;
        goto LAB_0010d77c;
      }
      break;
    case 0xb:
      goto code_r0x0010d36c;
    case 0xc:
      uStack_60 = 0;
      uStack_5c = 0;
      local_68 = 0;
      uStack_64 = 0;
      uStack_70 = 0;
      uStack_6c = 0;
      local_78 = 0;
      uStack_74 = 0;
      uStack_80 = 0;
      uStack_7c = 0;
      local_88 = 0;
      uStack_84 = 0;
      uStack_90 = 0;
      uStack_8c = 0;
      local_98 = 0;
      uStack_94 = 0;
      uStack_a0 = 0;
      uStack_9c = 0;
      local_a8 = 0;
      uStack_a4 = 0;
      uStack_b0 = 0;
      uStack_ac = 0;
      uStack_b8 = 0;
      uStack_b4 = 0;
      uStack_c0 = 0;
      uStack_bc = 0;
      uStack_c8 = 0;
      uStack_c4 = 0;
      local_d0 = *(undefined4 *)(param_2 + 0x150);
      local_58 = 0;
      local_50 = 5;
      local_cc = uVar7;
      uVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x59,&local_d0,
                                  0x84,0,0,0,param_3);
      uVar8 = (ulong)uVar3;
      if (uVar3 != 0) {
        pcVar5 = 
        "%s:%d %s Error setting  QCARCAM_PARAM_BRIGHTNESS for devID =%d, inputid=%d, result=%d\n";
        uVar7 = *(undefined4 *)(param_2 + 0x18);
        uVar6 = 0x35e;
        goto LAB_0010d77c;
      }
      break;
    case 0xd:
      uStack_60 = 0;
      uStack_5c = 0;
      local_68 = 0;
      uStack_64 = 0;
      uStack_70 = 0;
      uStack_6c = 0;
      local_78 = 0;
      uStack_74 = 0;
      uStack_80 = 0;
      uStack_7c = 0;
      local_88 = 0;
      uStack_84 = 0;
      uStack_90 = 0;
      uStack_8c = 0;
      local_98 = 0;
      uStack_94 = 0;
      uStack_a0 = 0;
      uStack_9c = 0;
      local_a8 = 0;
      uStack_a4 = 0;
      uStack_b0 = 0;
      uStack_ac = 0;
      uStack_b8 = 0;
      uStack_b4 = 0;
      uStack_c0 = 0;
      uStack_bc = 0;
      uStack_c8 = 0;
      uStack_c4 = 0;
      local_d0 = *(undefined4 *)(param_2 + 0x154);
      local_58 = 0;
      local_50 = 6;
      local_cc = uVar7;
      uVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar4 * 0x3108 + 0x18),0x59,&local_d0,
                                  0x84,0,0,0,param_3);
      uVar8 = (ulong)uVar3;
      if (uVar3 != 0) {
        pcVar5 = 
        "%s:%d %s Error setting  AIS_INPUT_CTRL_CONTRAST_CONFIG for devID =%d, inputid=%d, result=%d\n"
        ;
        uVar7 = *(undefined4 *)(param_2 + 0x18);
        uVar6 = 0x36e;
        goto LAB_0010d77c;
      }
    }
  }
  else {
code_r0x0010d36c:
    ais_log(0,3,"%s:%d %s %s unsupported CTRL_ID %d\n","ais_config_input_s_param",0x394,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),"ais_config_input_s_param");
    uVar8 = 0xe;
  }
  if (*(long *)(lVar1 + 0x28) == local_48) {
    return uVar8;
  }
LAB_0010d7bc:
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}


// ==== FUNC ais_config_input_g_param @ 0010d7c0 (fileoff-ish base 00100000)

ulong ais_config_input_g_param(long param_1,long param_2,undefined4 param_3,undefined8 *param_4)

{
  long lVar1;
  long lVar2;
  undefined *puVar3;
  uint uVar4;
  uint uVar5;
  ulong uVar6;
  char *pcVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  long lVar10;
  undefined1 *puVar11;
  undefined4 *puVar12;
  int iVar13;
  ulong uVar14;
  undefined8 local_68;
  undefined4 local_60;
  long local_58;
  
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  switch(param_3) {
  case 0:
    uVar6 = (ulong)*(uint *)(param_1 + 0xf67c);
    if (*(uint *)(param_1 + 0xf67c) != 0) {
      puVar12 = (undefined4 *)(param_1 + 0xf548);
      do {
        if (*(int *)(param_2 + 0x18) == puVar12[-3]) {
          uVar14 = 0;
          *(undefined4 *)(param_2 + 0xc0) = *puVar12;
          *(undefined4 *)(param_2 + 0xc4) = puVar12[-1];
          goto LAB_0010da68;
        }
        puVar12 = puVar12 + 5;
        uVar6 = uVar6 - 1;
      } while (uVar6 != 0);
    }
    uVar14 = 0;
    break;
  default:
    ais_log(0,3,"%s:%d %s %s unsupported CTRL_ID %d\n","ais_config_input_g_param",0x3fc,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),"ais_config_input_g_param");
    uVar14 = 0xe;
    break;
  case 2:
    uVar6 = (ulong)*(uint *)(param_2 + 0xc0);
    iVar13 = *(int *)(param_2 + 0xc4);
    local_60 = 0;
    local_68 = 0;
    std_memset(&local_68,0,0xc);
    uVar5 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar6 * 0x3108 + 0x18),0x58,0,0,&local_68,
                                0xc,0);
    uVar14 = (ulong)uVar5;
    if (uVar5 != 0) {
      pcVar7 = "%s:%d %s Error retrieving csi params for devId %d srcId %d result=%d\n";
      uVar8 = 0x3d7;
      uVar9 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18);
      goto LAB_0010da58;
    }
    *param_4 = local_68;
    *(undefined4 *)(param_4 + 1) = local_60;
    break;
  case 3:
    uVar5 = *(uint *)(param_2 + 0xc0);
    uVar6 = (ulong)uVar5;
    iVar13 = *(int *)(param_2 + 0xc4);
    lVar1 = param_1 + 0x10;
    lVar10 = lVar1 + uVar6 * 0x3108;
    uVar4 = CameraDeviceControl(*(undefined8 *)(lVar10 + 8),0x57,0,0,lVar10 + 0x1660,0x1a84,0);
    puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
    uVar14 = (ulong)uVar4;
    if (uVar4 == 0) {
      if (uVar5 < 5) {
        uVar5 = *(uint *)(lVar1 + uVar6 * 0x3108 + 0x30e0);
        uVar14 = (ulong)uVar5;
        if (uVar5 != 0) {
          puVar11 = (undefined1 *)(param_1 + uVar6 * 0x3108 + 0x1690);
          do {
            if (*(int *)(puVar11 + -0x20) == iVar13) {
              uVar14 = 0;
              *(undefined4 *)param_4 = *(undefined4 *)(puVar11 + -0x18);
              *(undefined4 *)((long)param_4 + 4) = *(undefined4 *)(puVar11 + -0x14);
              *(int *)(param_4 + 1) = (int)*(float *)(puVar11 + -0x10);
              *(undefined4 *)((long)param_4 + 0xc) = *(undefined4 *)(puVar11 + -0xc);
              *(undefined4 *)(param_4 + 2) = *(undefined4 *)(puVar11 + -8);
              *(undefined4 *)((long)param_4 + 0x14) = *(undefined4 *)(puVar11 + -0x1c);
              *(undefined1 *)(param_4 + 3) = *puVar11;
              *(undefined4 *)((long)param_4 + 0x1c) =
                   *(undefined4 *)(lVar1 + uVar6 * 0x3108 + 0x165c);
              goto LAB_0010da68;
            }
            puVar11 = puVar11 + 0x1a8;
            uVar14 = uVar14 - 1;
          } while (uVar14 != 0);
        }
        uVar14 = 0x16;
      }
      else {
        ais_log(0,3,"%s:%d %s Invalid input devId %d srcId %d\n","ais_config_get_mode_info",0x6e,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
        uVar14 = 0xe;
      }
    }
    uVar9 = *(undefined8 *)(puVar3 + 0x18);
    pcVar7 = "%s:%d %s Error retrieving input mode info for devId %d srcId %d result=%d\n";
    uVar8 = 0x3ef;
LAB_0010da58:
    ais_log(0,3,pcVar7,"ais_config_input_g_param",uVar8,uVar9,uVar6,iVar13,(int)uVar14);
    break;
  case 0xb:
    uVar6 = CameraDeviceControl(*(undefined8 *)
                                 (param_1 + (ulong)*(uint *)(param_2 + 0xc0) * 0x3108 + 0x18),0x3d,0
                                ,0,param_4,0x20,0);
    if (*(long *)(lVar2 + 0x28) == local_58) {
      return uVar6;
    }
    goto LAB_0010daf4;
  }
LAB_0010da68:
  if (*(long *)(lVar2 + 0x28) == local_58) {
    return uVar14;
  }
LAB_0010daf4:
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}


// ==== FUNC ais_config_input_get_interface @ 0010daf8 (fileoff-ish base 00100000)

undefined8 ais_config_input_get_interface(long param_1,int *param_2)

{
  int *piVar1;
  uint uVar2;
  uint uVar3;
  ulong uVar4;
  ulong uVar5;
  ulong uVar6;
  long lVar7;
  undefined1 *puVar8;
  
  if (*(uint *)(param_1 + 0xf67c) != 0) {
    uVar5 = 0;
    do {
      if (*param_2 == *(int *)(param_1 + 0xf53c + uVar5 * 0x14)) {
        lVar7 = param_1 + 0xf53c + uVar5 * 0x14;
        uVar2 = *(uint *)(lVar7 + 0xc);
        uVar6 = (ulong)uVar2;
        uVar3 = *(uint *)(param_1 + 0x10 + uVar6 * 0x3108 + 0x30e0);
        uVar4 = (ulong)uVar3;
        if (uVar3 != 0) {
          piVar1 = (int *)(lVar7 + 8);
          puVar8 = (undefined1 *)(param_1 + 0x1690 + uVar6 * 0x3108);
          do {
            if (*(int *)(puVar8 + -0x20) == *piVar1) {
              param_2[1] = uVar2;
              param_2[2] = *piVar1;
              lVar7 = param_1 + 0x10 + uVar6 * 0x3108;
              param_2[3] = *(int *)(puVar8 + -4);
              param_2[4] = *(int *)(lVar7 + 0x30f0);
              param_2[5] = *(int *)(lVar7 + 0x30f4);
              *(undefined1 *)(param_2 + 6) = *puVar8;
              return 0;
            }
            puVar8 = puVar8 + 0x1a8;
            uVar4 = uVar4 - 1;
          } while (uVar4 != 0);
        }
      }
      uVar5 = uVar5 + 1;
    } while (uVar5 != *(uint *)(param_1 + 0xf67c));
  }
  return 0x16;
}


// ==== FUNC ais_config_input_query @ 0010dbd4 (fileoff-ish base 00100000)

undefined8 ais_config_input_query(long param_1,long param_2,uint param_3,int *param_4)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  float fVar4;
  float fVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  undefined *puVar9;
  int iVar10;
  ulong uVar11;
  char *pcVar12;
  int iVar13;
  ulong uVar14;
  uint *puVar15;
  float *pfVar16;
  float *pfVar17;
  ulong uVar18;
  uint *puVar19;
  float fVar20;
  
  if (param_2 != 0) {
    puVar9 = PTR_AIS_LOG_LVL_STR_001162a8;
    if (*(int *)(param_1 + 0xf67c) == 0 || param_3 == 0) {
      uVar18 = 0;
    }
    else {
      lVar1 = param_1 + 0xf53c;
      uVar14 = 0;
      uVar18 = 0;
      lVar8 = param_1 + 0x10;
      do {
        if (*(char *)(lVar1 + uVar14 * 0x14 + 0x10) != '\0') {
          puVar15 = (uint *)(lVar1 + uVar14 * 0x14);
          puVar19 = (uint *)(param_2 + uVar18 * 0x140);
          puVar19[1] = *puVar15;
          ais_log(0,6,"%s:%d %s %d - input_desc=%d\n","ais_config_input_query",0x45d,
                  *(undefined8 *)(puVar9 + 0x30),uVar18);
          puVar9 = PTR_AIS_LOG_LVL_STR_001162a8;
          uVar2 = puVar15[3];
          uVar6 = (ulong)uVar2;
          uVar3 = *(uint *)(lVar8 + uVar6 * 0x3108 + 0x30e0);
          if (uVar3 != 0) {
            uVar11 = 0;
            pfVar17 = (float *)(param_1 + 0x1680 + uVar6 * 0x3108);
LAB_0010dd2c:
            if ((*(int *)(lVar8 + uVar6 * 0x3108 + uVar11 * 0x1a8 + 0x1660) !=
                 *(int *)(lVar1 + uVar14 * 0x14 + 8)) || (*puVar19 != uVar2)) goto LAB_0010dd1c;
            lVar7 = lVar8 + uVar6 * 0x3108 + (uVar11 & 0xffffffff) * 0x1a8;
            if (*(int *)(lVar7 + 0x1804) == 0) {
              uVar6 = 0;
            }
            else {
              uVar6 = 0;
              pfVar16 = (float *)(param_2 + 0xb0 + uVar18 * 0x140);
              do {
                fVar4 = pfVar17[-2];
                pfVar16[-2] = fVar4;
                pfVar16[-1] = pfVar17[-1];
                fVar20 = *pfVar17;
                *pfVar16 = fVar20;
                fVar5 = pfVar17[-3];
                *(float *)(param_2 + uVar18 * 0x140 + uVar6 * 4 + 0x124) = fVar5;
                ais_log((double)fVar20,0,6,"%s:%d %s \t\t mode[%d]: %dx%d fmt:0x%08x fps:%f\n",
                        "ais_config_input_query",0x471,*(undefined8 *)(puVar9 + 0x30),
                        uVar6 & 0xffffffff,fVar4,pfVar16[-1],fVar5);
                uVar6 = uVar6 + 1;
                pfVar16 = pfVar16 + 3;
                pfVar17 = pfVar17 + 8;
              } while (uVar6 < *(uint *)(lVar7 + 0x1804));
            }
            lVar7 = param_2 + uVar18 * 0x140;
            uVar18 = (ulong)((int)uVar18 + 1);
            *(int *)(lVar7 + 0x138) = (int)uVar6;
            *(int *)(lVar7 + 0x120) = (int)uVar6;
            *(undefined4 *)(lVar7 + 0x13c) = 0x400;
            puVar9 = PTR_AIS_LOG_LVL_STR_001162a8;
            ais_log(0,6,"%s:%d %s \t\t num_modes=%d\n","ais_config_input_query",0x477,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),uVar6 & 0xffffffff);
            goto LAB_0010deac;
          }
LAB_0010de3c:
        }
LAB_0010deac:
        uVar14 = uVar14 + 1;
      } while ((uVar14 < *(uint *)(param_1 + 0xf67c)) && ((uint)uVar18 < param_3));
    }
    iVar13 = (int)uVar18;
    ais_log(0,6,"%s:%d %s filled_size=%d\n","ais_config_input_query",0x47d,
            *(undefined8 *)(puVar9 + 0x30),uVar18);
    goto LAB_0010df90;
  }
  uVar2 = *(uint *)(param_1 + 0xf67c);
  uVar14 = (ulong)uVar2;
  if (uVar2 == 0) {
    iVar13 = 0;
  }
  else {
    if (uVar2 == 1) {
      uVar6 = 0;
      iVar13 = 0;
    }
    else {
      uVar6 = uVar14 & 0xfffffffe;
      iVar10 = 0;
      iVar13 = 0;
      uVar18 = uVar6;
      pcVar12 = (char *)(param_1 + 0xf560);
      do {
        if (pcVar12[-0x14] != '\0') {
          iVar10 = iVar10 + 1;
        }
        if (*pcVar12 != '\0') {
          iVar13 = iVar13 + 1;
        }
        uVar18 = uVar18 - 2;
        pcVar12 = pcVar12 + 0x28;
      } while (uVar18 != 0);
      iVar13 = iVar13 + iVar10;
      if (uVar6 == uVar14) goto LAB_0010df60;
    }
    lVar8 = uVar14 - uVar6;
    pcVar12 = (char *)(param_1 + uVar6 * 0x14 + 0xf54c);
    do {
      if (*pcVar12 != '\0') {
        iVar13 = iVar13 + 1;
      }
      lVar8 = lVar8 + -1;
      pcVar12 = pcVar12 + 0x14;
    } while (lVar8 != 0);
  }
LAB_0010df60:
  ais_log(0,6,"%s:%d %s counted_size=%d\n","ais_config_input_query",0x451,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30),iVar13);
LAB_0010df90:
  *param_4 = iVar13;
  return 0;
LAB_0010dd1c:
  uVar11 = uVar11 + 1;
  pfVar17 = pfVar17 + 0x6a;
  if (uVar11 == uVar3) goto LAB_0010de3c;
  goto LAB_0010dd2c;
}


// ==== FUNC ais_resmgr_initialize @ 0010dfbc (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 ais_resmgr_initialize(long *param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  long lVar7;
  undefined8 uVar8;
  
  if (param_1 == (long *)0x0) {
    uVar8 = 0xe;
  }
  else {
    *param_1 = 0;
    lVar7 = CameraAllocate(3,0x280);
    if (lVar7 == 0) {
      ais_log(0,3,"%s:%d %s Failed to allocate context\n","ais_resmgr_initialize",0x6a,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar8 = 2;
    }
    else {
      std_memset(lVar7,0,0x280);
      uVar1 = _DAT_00105f80;
      uVar6 = _UNK_00105f58;
      uVar5 = _DAT_00105f50;
      uVar4 = _UNK_00105f38;
      uVar3 = _DAT_00105f30;
      uVar8 = 0;
      *(undefined8 *)(lVar7 + 0xc) = _UNK_00105f88;
      *(undefined8 *)(lVar7 + 4) = uVar1;
      uVar2 = _UNK_00105ef8;
      uVar1 = _DAT_00105ef0;
      *(undefined8 *)(lVar7 + 0x4c) = uVar6;
      *(undefined8 *)(lVar7 + 0x44) = uVar5;
      *(undefined8 *)(lVar7 + 0x8c) = uVar4;
      *(undefined8 *)(lVar7 + 0x84) = uVar3;
      uVar4 = _UNK_00105f68;
      uVar3 = _DAT_00105f60;
      *(undefined8 *)(lVar7 + 0xcc) = uVar2;
      *(undefined8 *)(lVar7 + 0xc4) = uVar1;
      uVar6 = _UNK_00105f78;
      uVar5 = _DAT_00105f70;
      uVar2 = _UNK_00105f48;
      uVar1 = _DAT_00105f40;
      *(undefined8 *)(lVar7 + 0x10c) = uVar4;
      *(undefined8 *)(lVar7 + 0x104) = uVar3;
      *(undefined8 *)(lVar7 + 0x14c) = uVar2;
      *(undefined8 *)(lVar7 + 0x144) = uVar1;
      *(undefined8 *)(lVar7 + 0x18c) = uVar6;
      *(undefined8 *)(lVar7 + 0x184) = uVar5;
      uVar2 = _UNK_00105f08;
      uVar1 = _DAT_00105f00;
      *(undefined4 *)(lVar7 + 0x18) = 1;
      *(undefined4 *)(lVar7 + 0x58) = 1;
      *(undefined8 *)(lVar7 + 0x1cc) = uVar2;
      *(undefined8 *)(lVar7 + 0x1c4) = uVar1;
      uVar2 = _UNK_00105f18;
      uVar1 = _DAT_00105f10;
      *(undefined4 *)(lVar7 + 0x98) = 1;
      *(undefined4 *)(lVar7 + 0xd8) = 1;
      *(undefined8 *)(lVar7 + 0x20c) = uVar2;
      *(undefined8 *)(lVar7 + 0x204) = uVar1;
      uVar2 = _UNK_00105f28;
      uVar1 = _DAT_00105f20;
      *(undefined4 *)(lVar7 + 0x118) = 1;
      *(undefined4 *)(lVar7 + 0x158) = 1;
      *(undefined4 *)(lVar7 + 0x198) = 1;
      *(undefined4 *)(lVar7 + 0x1d8) = 1;
      *(undefined4 *)(lVar7 + 0x218) = 1;
      *(undefined8 *)(lVar7 + 0x24c) = uVar2;
      *(undefined8 *)(lVar7 + 0x244) = uVar1;
      *(undefined4 *)(lVar7 + 600) = 1;
      *param_1 = lVar7;
    }
  }
  return uVar8;
}


// ==== FUNC ais_resmgr_uninitialize @ 0010e0f8 (fileoff-ish base 00100000)

undefined8 ais_resmgr_uninitialize(undefined8 param_1)

{
  CameraFree(3,param_1);
  return 0;
}


// ==== FUNC ais_resmgr_reserve @ 0010e120 (fileoff-ish base 00100000)

void ais_resmgr_reserve(char *param_1,long param_2)

{
  uint *puVar1;
  char *pcVar2;
  long lVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  uint uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  undefined4 uVar11;
  undefined4 uVar12;
  long lVar13;
  undefined *puVar14;
  int iVar15;
  undefined8 uVar16;
  ulong uVar17;
  ulong uVar18;
  undefined4 *puVar19;
  long lVar20;
  undefined4 local_68;
  undefined8 local_64;
  undefined8 local_5c;
  undefined8 local_54;
  long local_48;
  
  lVar13 = tpidr_el0;
  local_48 = *(long *)(lVar13 + 0x28);
  local_5c = 0;
  local_68 = *(undefined4 *)(param_2 + 0x18);
  local_64 = 0;
  local_54 = 0;
  ais_config_input_get_interface(*(undefined8 *)(*(long *)(param_2 + 8) + 0x460),&local_68);
  if ((*param_1 == '\0') && (*(int *)(param_1 + 0xc) - 6U < 3)) {
    lVar20 = 0;
  }
  else if ((param_1[0x40] == '\0') && (*(int *)(param_1 + 0x4c) - 6U < 3)) {
    lVar20 = 1;
  }
  else if ((param_1[0x80] == '\0') && (*(int *)(param_1 + 0x8c) - 6U < 3)) {
    lVar20 = 2;
  }
  else if ((param_1[0xc0] == '\0') && (*(int *)(param_1 + 0xcc) - 6U < 3)) {
    lVar20 = 3;
  }
  else if ((param_1[0x100] == '\0') && (*(int *)(param_1 + 0x10c) - 6U < 3)) {
    lVar20 = 4;
  }
  else if ((param_1[0x140] == '\0') && (*(int *)(param_1 + 0x14c) - 6U < 3)) {
    lVar20 = 5;
  }
  else if ((param_1[0x180] == '\0') && (*(int *)(param_1 + 0x18c) - 6U < 3)) {
    lVar20 = 6;
  }
  else if ((param_1[0x1c0] == '\0') && (*(int *)(param_1 + 0x1cc) - 6U < 3)) {
    lVar20 = 7;
  }
  else if ((param_1[0x200] == '\0') && (*(int *)(param_1 + 0x20c) - 6U < 3)) {
    lVar20 = 8;
  }
  else {
    if ((param_1[0x240] != '\0') || (2 < *(int *)(param_1 + 0x24c) - 6U)) {
      ais_log(0,3,"%s:%d %s No VFE resource available\n","ais_resmgr_reserve",0xac,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar16 = 0x16;
      goto LAB_0010e43c;
    }
    lVar20 = 9;
  }
  pcVar2 = param_1 + lVar20 * 0x40;
  *(undefined4 *)(pcVar2 + 0x1c) = *(undefined4 *)(param_2 + 0x18);
  iVar15 = ais_config_input_get_interface(*(undefined8 *)(*(long *)(param_2 + 8) + 0x460));
  if (iVar15 == 0) {
    uVar17 = (ulong)*(uint *)(param_2 + 0xbc);
    *(long *)(pcVar2 + 0x38) = param_2;
    lVar3 = param_2 + uVar17 * 0x20;
    *pcVar2 = '\x01';
    *(undefined4 *)(lVar3 + 0x3c) = *(undefined4 *)(pcVar2 + 4);
    uVar5 = *(undefined4 *)(pcVar2 + 8);
    puVar1 = (uint *)(lVar3 + 0x54);
    *(undefined4 *)(lVar3 + 0x40) = uVar5;
    uVar6 = *(undefined4 *)(pcVar2 + 0xc);
    *(undefined4 *)(lVar3 + 0x58) = 0;
    *(undefined4 *)(lVar3 + 0x44) = uVar6;
    if (*(uint *)(pcVar2 + 0x18) != 0) {
      uVar18 = 0;
      do {
        uVar7 = *puVar1;
        uVar12 = *(undefined4 *)(param_1 + uVar18 * 4 + lVar20 * 0x40 + 0x10);
        uVar18 = uVar18 + 1;
        *puVar1 = uVar7 + 1;
        *(undefined4 *)(param_2 + uVar17 * 0x20 + (ulong)uVar7 * 4 + 0x48) = uVar12;
      } while (uVar18 < *(uint *)(pcVar2 + 0x18));
    }
    puVar14 = PTR_AIS_LOG_LVL_STR_001162a8;
    uVar8 = *(undefined4 *)(param_1 + lVar20 * 0x40 + 0x28);
    uVar7 = *puVar1;
    puVar19 = (undefined4 *)(param_2 + 0x30);
    *puVar19 = uVar8;
    uVar16 = *(undefined8 *)(puVar14 + 0x28);
    uVar9 = *(undefined4 *)(param_1 + lVar20 * 0x40 + 0x2c);
    *(undefined4 *)(param_2 + 0x38) = uVar9;
    uVar12 = puVar19[uVar17 * 8 + 6];
    uVar4 = puVar19[uVar17 * 8 + 7];
    uVar10 = *(undefined4 *)(param_1 + lVar20 * 0x40 + 0x30);
    *(int *)(param_2 + 0xbc) = *(int *)(param_2 + 0xbc) + 1;
    uVar11 = *(undefined4 *)(lVar3 + 0x3c);
    *(undefined4 *)(param_2 + 0x34) = uVar10;
    ais_log(0,5,
            "%s:%d %s vfe core %d interf %d out %d wm[0] %d wm[1] %d num_wm %d - dev %d src %d - cid %d csi 0x%x\n"
            ,"ais_resmgr_reserve",0xda,uVar16,uVar11,uVar5,uVar6,uVar12,uVar4,uVar7,
            *(undefined4 *)(param_2 + 0xc0),*(undefined4 *)(param_2 + 0xc4),uVar8,uVar9);
    uVar16 = 0;
  }
  else {
    ais_log(0,3,"%s:%d %s input %d currently not supported\n","ais_resmgr_reserve",0xe0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),*(undefined4 *)(param_2 + 0x18));
    uVar16 = 0x14;
  }
LAB_0010e43c:
  if (*(long *)(lVar13 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar16);
  }
  return;
}


// ==== FUNC ais_resmgr_release @ 0010e46c (fileoff-ish base 00100000)

undefined8 ais_resmgr_release(char *param_1,long param_2)

{
  ulong uVar1;
  long lVar2;
  ulong uVar3;
  long lVar4;
  
  if ((*param_1 == '\0') || (*(long *)(param_1 + 0x38) != param_2)) {
    if ((param_1[0x40] == '\0') || (*(long *)(param_1 + 0x78) != param_2)) {
      if ((param_1[0x80] == '\0') || (*(long *)(param_1 + 0xb8) != param_2)) {
        if ((param_1[0xc0] == '\0') || (*(long *)(param_1 + 0xf8) != param_2)) {
          if ((param_1[0x100] == '\0') || (*(long *)(param_1 + 0x138) != param_2)) {
            if ((param_1[0x140] == '\0') || (*(long *)(param_1 + 0x178) != param_2)) {
              if ((param_1[0x180] == '\0') || (*(long *)(param_1 + 0x1b8) != param_2)) {
                if ((param_1[0x1c0] == '\0') || (*(long *)(param_1 + 0x1f8) != param_2)) {
                  if ((param_1[0x200] == '\0') || (*(long *)(param_1 + 0x238) != param_2)) {
                    if ((param_1[0x240] == '\0') || (*(long *)(param_1 + 0x278) != param_2)) {
                      ais_log(0,3,"%s:%d %s Did not find input resource to free\n",
                              "ais_resmgr_release",0xfa,
                              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
                      return 0x16;
                    }
                    lVar2 = 9;
                  }
                  else {
                    lVar2 = 8;
                  }
                }
                else {
                  lVar2 = 7;
                }
              }
              else {
                lVar2 = 6;
              }
            }
            else {
              lVar2 = 5;
            }
          }
          else {
            lVar2 = 4;
          }
        }
        else {
          lVar2 = 3;
        }
      }
      else {
        lVar2 = 2;
      }
    }
    else {
      lVar2 = 1;
    }
  }
  else {
    lVar2 = 0;
  }
  uVar1 = (ulong)*(uint *)(param_2 + 0xbc);
  if (*(uint *)(param_2 + 0xbc) != 0) {
    uVar3 = 0;
    lVar4 = 0x58;
    do {
      if (1 < *(uint *)(param_2 + lVar4)) {
        ais_config_free_buffer_list(param_2);
        uVar1 = (ulong)*(uint *)(param_2 + 0xbc);
      }
      uVar3 = uVar3 + 1;
      lVar4 = lVar4 + 0x20;
    } while (uVar3 < uVar1);
  }
  std_memset(param_2 + 0x30,0,0x90);
  param_1 = param_1 + lVar2 * 0x40;
  *param_1 = '\0';
  param_1[0x38] = '\0';
  param_1[0x39] = '\0';
  param_1[0x3a] = '\0';
  param_1[0x3b] = '\0';
  param_1[0x3c] = '\0';
  param_1[0x3d] = '\0';
  param_1[0x3e] = '\0';
  param_1[0x3f] = '\0';
  return 0;
}


// ==== FUNC CameraQueueCreate @ 0010e64c (fileoff-ish base 00100000)

undefined8 CameraQueueCreate(undefined8 *param_1,int *param_2)

{
  int iVar1;
  int iVar2;
  undefined *puVar3;
  int __errnum;
  undefined8 uVar4;
  undefined4 *puVar5;
  long lVar6;
  char *pcVar7;
  code *pcVar8;
  code *pcVar9;
  int iVar10;
  
  uVar4 = 0xe;
  if ((param_1 != (undefined8 *)0x0) && (param_2 != (int *)0x0)) {
    if ((param_2[1] == 0) || ((*param_2 == 0 || (2 < (uint)param_2[2])))) {
      uVar4 = 0xe;
    }
    else {
      puVar5 = (undefined4 *)CameraAllocate(5,0x70);
      if (puVar5 == (undefined4 *)0x0) {
        ais_log(0,3,"%s:%d %s failed to allocate memory for queue\n","CameraQueueCreate",0x29d,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
        uVar4 = 2;
      }
      else {
        iVar1 = *param_2;
        iVar2 = param_2[1] * (iVar1 + 1);
        std_memset(puVar5,0,0x70);
        lVar6 = CameraAllocate(6,iVar2);
        *(long *)(puVar5 + 6) = lVar6;
        if (lVar6 == 0) {
          ais_log(0,3,"%s:%d %s failed to allocate memory for queue data array\n",
                  "CameraQueueCreate",0x2ad,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
          CameraFree(5,puVar5);
          uVar4 = 2;
        }
        else {
          iVar10 = param_2[2];
          if (iVar10 - 1U < 2) {
            __errnum = pthread_mutex_init((pthread_mutex_t *)(puVar5 + 0xd),
                                          (pthread_mutexattr_t *)0x0);
            puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
            if (__errnum != 0) {
              uVar4 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18);
              pcVar7 = strerror(__errnum);
              ais_log(0,3,"%s:%d %s pthread_mutex_init failed : %s\n","cameraQueueLockInit",0x15e,
                      uVar4,pcVar7);
              ais_log(0,3,"%s:%d %s failed to init lock type for queue\n","CameraQueueCreate",0x2b4,
                      *(undefined8 *)(puVar3 + 0x18));
              CameraFree(6,*(undefined8 *)(puVar5 + 6));
              CameraFree(5,puVar5);
              return 1;
            }
            pcVar8 = cameraQueueUnLockThread;
            pcVar9 = cameraQueueLockThread;
          }
          else {
            if (iVar10 != 0) {
              ais_log(0,3,"%s:%d %s Unimplemented locking mechanism : using no locks\n",
                      "cameraQueueLockInit",0x17c,
                      *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
              iVar10 = 0;
            }
            pcVar8 = cameraQueueUnLockNone;
            pcVar9 = cameraQueueLockNone;
          }
          puVar5[0xc] = iVar10;
          *(code **)(puVar5 + 0x18) = pcVar9;
          *(code **)(puVar5 + 0x1a) = pcVar8;
          std_memset(*(undefined8 *)(puVar5 + 6),0,iVar2);
          uVar4 = 0;
          puVar5[3] = param_2[1];
          puVar5[4] = iVar1 + 1;
          *(undefined8 *)(puVar5 + 8) = *(undefined8 *)(param_2 + 4);
          *(undefined8 *)(puVar5 + 10) = *(undefined8 *)(param_2 + 6);
          *puVar5 = 0x63616d71;
          *param_1 = puVar5;
        }
      }
    }
  }
  return uVar4;
}


// ==== FUNC CameraQueueDestroy @ 0010e898 (fileoff-ish base 00100000)

undefined8 CameraQueueDestroy(int *param_1)

{
  pthread_mutex_t *__mutex;
  undefined *puVar1;
  int iVar2;
  undefined8 uVar3;
  char *pcVar4;
  
  if (param_1 == (int *)0x0) {
    uVar3 = 0xe;
  }
  else if (*param_1 == 0x63616d71) {
    __mutex = (pthread_mutex_t *)(param_1 + 0xd);
    iVar2 = (**(code **)(param_1 + 0x18))(__mutex);
    if (iVar2 == 0) {
      *param_1 = 0;
      iVar2 = (**(code **)(param_1 + 0x1a))(__mutex);
      if (iVar2 != 0) {
        ais_log(0,3,"%s:%d %s pCameraQueue->pFcnUnLock failed ignored on 0x%p\n",
                "CameraQueueDestroy",0x2ee,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),
                param_1);
      }
      if ((param_1[0xc] == 1) &&
         (iVar2 = pthread_mutex_destroy(__mutex), puVar1 = PTR_AIS_LOG_LVL_STR_001162a8, iVar2 != 0)
         ) {
        uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18);
        pcVar4 = strerror(iVar2);
        ais_log(0,3,"%s:%d %s pthread_mutex_destroy failed : %s\n","cameraQueueLockDeInit",0x1a0,
                uVar3,pcVar4);
        ais_log(0,3,"%s:%d %s cameraQueueOSDeInit failed ignored on 0x%p\n","CameraQueueDestroy",
                0x2f2,*(undefined8 *)(puVar1 + 0x18),param_1);
      }
      CameraFree(6,*(undefined8 *)(param_1 + 6));
      CameraFree(5,param_1);
      uVar3 = 0;
    }
    else {
      ais_log(0,3,"%s:%d %s possible concurrent destory or memory corruption\n","CameraQueueDestroy"
              ,0x2e5,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar3 = 0x1e;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDestroy",0x2e0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueClear @ 0010ea38 (fileoff-ish base 00100000)

undefined8 CameraQueueClear(int *param_1)

{
  int iVar1;
  char *pcVar2;
  undefined8 uVar3;
  
  if (param_1 == (int *)0x0) {
    uVar3 = 0xe;
  }
  else if (*param_1 == 0x63616d71) {
    iVar1 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
    if (iVar1 == 0) {
      param_1[2] = 0;
      param_1[1] = 0;
      uVar3 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
      if ((int)uVar3 == 0) {
        return uVar3;
      }
      pcVar2 = "%s:%d %s failed to unlock queue=0x%p\n";
      uVar3 = 0x319;
    }
    else {
      pcVar2 = "%s:%d %s failed to lock hQueue=0x%p\n";
      uVar3 = 0x311;
    }
    ais_log(0,3,pcVar2,"CameraQueueClear",uVar3,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18)
            ,param_1);
    uVar3 = 1;
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueClear",0x30c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueEnqueue @ 0010eb38 (fileoff-ish base 00100000)

int CameraQueueEnqueue(int *param_1,long param_2)

{
  long lVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = 0xe;
  if ((param_1 != (int *)0x0) && (param_2 != 0)) {
    if (*param_1 == 0x63616d71) {
      iVar2 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
      if (iVar2 == 0) {
        iVar2 = 0;
        if (param_1[4] + -1 != param_1[1]) {
          iVar2 = param_1[1] + 1;
        }
        if (iVar2 == param_1[2]) {
          ais_log(0,6,"%s:%d %s caller needs to allocate more elements than created\n",
                  "CameraQueueEnqueue",0x340,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x30));
          iVar2 = 0x2f;
        }
        else {
          lVar1 = *(long *)(param_1 + 6) + (ulong)(uint)(param_1[3] * param_1[1]);
          if (lVar1 == 0) {
            ais_log(0,3,"%s:%d %s possible memory corruption detected\n","CameraQueueEnqueue",0x35c,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
            iVar2 = 0x1e;
          }
          else {
            if (*(code **)(param_1 + 8) == (code *)0x0) {
              std_memmove(lVar1,param_2);
            }
            else {
              (**(code **)(param_1 + 8))();
            }
            iVar2 = 0;
            iVar3 = 0;
            if (param_1[4] + -1 != param_1[1]) {
              iVar3 = param_1[1] + 1;
            }
            param_1[1] = iVar3;
            if (param_1[0xc] == 0) {
              iVar2 = 0;
              DataMemoryBarrier(3,3);
            }
          }
        }
        iVar3 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
        if ((iVar3 != 0) &&
           (ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","CameraQueueEnqueue",0x364,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueEnqueue",0x337,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueEnqueue",0x332,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDequeue @ 0010ed50 (fileoff-ish base 00100000)

int CameraQueueDequeue(int *param_1,long param_2)

{
  long lVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = 0xe;
  if ((param_1 != (int *)0x0) && (param_2 != 0)) {
    if (*param_1 == 0x63616d71) {
      iVar2 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
      if (iVar2 == 0) {
        if (param_1[2] == param_1[1]) {
          iVar2 = 0x2f;
        }
        else {
          lVar1 = *(long *)(param_1 + 6) + (ulong)(uint)(param_1[3] * param_1[2]);
          if (lVar1 == 0) {
            ais_log(0,3,"%s:%d %s possible memory corruption\n","CameraQueueDequeue",0x3a2,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
            iVar2 = 0x1e;
          }
          else {
            if (*(code **)(param_1 + 10) == (code *)0x0) {
              std_memmove(param_2,lVar1);
            }
            else {
              (**(code **)(param_1 + 10))();
            }
            iVar2 = 0;
            iVar3 = 0;
            if (param_1[4] + -1 != param_1[2]) {
              iVar3 = param_1[2] + 1;
            }
            param_1[2] = iVar3;
            if (param_1[0xc] == 0) {
              iVar2 = 0;
              DataMemoryBarrier(3,3);
            }
          }
        }
        iVar3 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
        if ((iVar3 != 0) &&
           (ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","CameraQueueDequeue",0x3aa,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDequeue",0x380,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDequeue",0x37b,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDropHead @ 0010ef2c (fileoff-ish base 00100000)

undefined8 CameraQueueDropHead(int *param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  
  if (param_1 == (int *)0x0) {
    uVar2 = 0xe;
  }
  else if (*param_1 == 0x63616d71) {
    iVar1 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
    if (iVar1 == 0) {
      if (param_1[2] == param_1[1]) {
        uVar3 = 0x2f;
        uVar2 = 0x2f;
      }
      else {
        uVar2 = 0;
        uVar3 = 1;
        iVar1 = 0;
        if (param_1[4] + -1 != param_1[2]) {
          iVar1 = param_1[2] + 1;
        }
        param_1[2] = iVar1;
      }
      iVar1 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
      if (iVar1 != 0) {
        ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","CameraQueueDropHead",0x3d9,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
        uVar2 = uVar3;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDropHead",0x3c5,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
      uVar2 = 1;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDropHead",0x3c0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar2 = 0x2c;
  }
  return uVar2;
}


// ==== FUNC CameraQueueGetCapacity @ 0010f07c (fileoff-ish base 00100000)

undefined8 CameraQueueGetCapacity(int *param_1,int *param_2)

{
  undefined8 uVar1;
  
  uVar1 = 0xe;
  if ((param_1 != (int *)0x0) && (param_2 != (int *)0x0)) {
    if (*param_1 == 0x63616d71) {
      uVar1 = 0;
      *param_2 = param_1[4] + -1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueGetCapacity",0x3ed,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar1 = 0x2c;
    }
  }
  return uVar1;
}


// ==== FUNC CameraQueueGetAvailableEntries @ 0010f0fc (fileoff-ish base 00100000)

void CameraQueueGetAvailableEntries(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,1,param_2);
  return;
}


// ==== FUNC cameraQueueProtectedGetCounter @ 0010f10c (fileoff-ish base 00100000)

undefined8 cameraQueueProtectedGetCounter(int *param_1,int param_2,int *param_3)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  if (param_1 == (int *)0x0) {
    return 0xe;
  }
  if (param_3 == (int *)0x0) {
    return 0xe;
  }
  if (*param_1 != 0x63616d71) {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","cameraQueueProtectedGetCounter",
            0x270,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    return 0x2c;
  }
  iVar2 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","cameraQueueProtectedGetCounter",0x275,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
    return 1;
  }
  if (param_2 == 3) {
    iVar2 = param_1[4] + -1;
  }
  else {
    if (param_2 == 2) {
      iVar2 = param_1[1] - param_1[2];
      if ((uint)param_1[2] <= (uint)param_1[1]) goto LAB_0010f248;
      uVar3 = param_1[4];
    }
    else {
      if (param_2 != 1) {
        uVar5 = 0x27;
        uVar4 = 0x27;
        goto LAB_0010f260;
      }
      iVar1 = param_1[4];
      if ((uint)param_1[2] <= (uint)param_1[1]) {
        iVar1 = 0;
      }
      iVar2 = param_1[2] + param_1[4];
      uVar3 = ~(iVar1 + param_1[1]);
    }
    iVar2 = iVar2 + uVar3;
  }
LAB_0010f248:
  uVar4 = 0;
  uVar5 = 1;
  *param_3 = iVar2;
LAB_0010f260:
  iVar2 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","cameraQueueProtectedGetCounter",0x27e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
    uVar4 = uVar5;
  }
  return uVar4;
}


// ==== FUNC CameraQueueGetLength @ 0010f2a8 (fileoff-ish base 00100000)

void CameraQueueGetLength(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,2,param_2);
  return;
}


// ==== FUNC CameraQueueIsEmpty @ 0010f2b8 (fileoff-ish base 00100000)

undefined8 CameraQueueIsEmpty(int *param_1,long param_2)

{
  int iVar1;
  undefined8 uVar2;
  char *pcVar3;
  
  uVar2 = 0xe;
  if ((param_1 != (int *)0x0) && (param_2 != 0)) {
    if (*param_1 == 0x63616d71) {
      iVar1 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
      if (iVar1 == 0) {
        *(bool *)param_2 = param_1[2] == param_1[1];
        uVar2 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
        if ((int)uVar2 == 0) {
          return uVar2;
        }
        pcVar3 = "%s:%d %s failed to unlock queue=0x%p\n";
        uVar2 = 0x421;
      }
      else {
        pcVar3 = "%s:%d %s failed to lock hQueue=0x%p\n";
        uVar2 = 0x417;
      }
      ais_log(0,3,pcVar3,"CameraQueueIsEmpty",uVar2,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsEmpty",0x412,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueIsFull @ 0010f3d0 (fileoff-ish base 00100000)

undefined8 CameraQueueIsFull(int *param_1,long param_2)

{
  int iVar1;
  undefined8 uVar2;
  char *pcVar3;
  
  uVar2 = 0xe;
  if ((param_1 != (int *)0x0) && (param_2 != 0)) {
    if (*param_1 == 0x63616d71) {
      iVar1 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
      if (iVar1 == 0) {
        iVar1 = 0;
        if (param_1[4] + -1 != param_1[1]) {
          iVar1 = param_1[1] + 1;
        }
        *(bool *)param_2 = iVar1 == param_1[2];
        uVar2 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
        if ((int)uVar2 == 0) {
          return uVar2;
        }
        pcVar3 = "%s:%d %s failed to unlock queue=0x%p\n";
        uVar2 = 0x445;
      }
      else {
        pcVar3 = "%s:%d %s failed to lock hQueue=0x%p\n";
        uVar2 = 0x43b;
      }
      ais_log(0,3,pcVar3,"CameraQueueIsFull",uVar2,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsFull",0x436,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueRemoveEntry @ 0010f4f8 (fileoff-ish base 00100000)

undefined8 CameraQueueRemoveEntry(void)

{
  return 0x14;
}


// ==== FUNC cameraQueueLockNone @ 0010f504 (fileoff-ish base 00100000)

undefined8 cameraQueueLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueUnLockNone @ 0010f510 (fileoff-ish base 00100000)

undefined8 cameraQueueUnLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueLockThread @ 0010f51c (fileoff-ish base 00100000)

bool cameraQueueLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_lock(param_1);
  return iVar1 != 0;
}


// ==== FUNC cameraQueueUnLockThread @ 0010f540 (fileoff-ish base 00100000)

bool cameraQueueUnLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_unlock(param_1);
  return iVar1 != 0;
}


// ==== FUNC CameraGetTime @ 0010f564 (fileoff-ish base 00100000)

void CameraGetTime(long *param_1)

{
  long lVar1;
  int iVar2;
  long local_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_30 = 0;
  iVar2 = MM_Time_GetTimeEx(&local_30);
  if (iVar2 == 0) {
    *param_1 = local_30 * 1000000;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2 == 0);
  }
  return;
}


// ==== FUNC CameraSleep @ 0010f5e0 (fileoff-ish base 00100000)

void CameraSleep(undefined4 param_1)

{
  MM_Timer_Sleep(param_1);
  return;
}


// ==== FUNC CameraCreateMutex @ 0010f5ec (fileoff-ish base 00100000)

bool CameraCreateMutex(long param_1)

{
  int iVar1;
  
  if (param_1 == 0) {
    return (bool)0x1d;
  }
  iVar1 = MM_CriticalSection_Create();
  return iVar1 != 0;
}


// ==== FUNC CameraCreateSignal @ 0010f638 (fileoff-ish base 00100000)

void CameraCreateSignal(undefined8 *param_1)

{
  long lVar1;
  int iVar2;
  undefined4 uVar3;
  pthread_mutex_t *__mutex;
  undefined8 local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = 0;
  if (param_1 != (undefined8 *)0x0) {
    pthread_condattr_init((pthread_condattr_t *)&local_40);
    pthread_condattr_setclock((pthread_condattr_t *)&local_40,1);
    __mutex = (pthread_mutex_t *)
              MM_malloc(0x60,
                        "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
                        ,0x1cc);
    if (__mutex == (pthread_mutex_t *)0x0) {
      pthread_condattr_destroy((pthread_condattr_t *)&local_40);
      uVar3 = 2;
      goto LAB_0010f6ec;
    }
    iVar2 = pthread_mutex_init(__mutex,(pthread_mutexattr_t *)0x0);
    if (iVar2 == 0) {
      iVar2 = pthread_cond_init((pthread_cond_t *)(__mutex + 1),(pthread_condattr_t *)&local_40);
      if (iVar2 == 0) {
        *(undefined8 *)((long)__mutex + 0x58) = 0;
        *param_1 = &__mutex->__data;
        uVar3 = 0;
        goto LAB_0010f6ec;
      }
      pthread_mutex_destroy(__mutex);
    }
    MM_free(__mutex,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1d4);
    pthread_condattr_destroy((pthread_condattr_t *)&local_40);
  }
  uVar3 = 1;
LAB_0010f6ec:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC CameraAllocate @ 0010f724 (fileoff-ish base 00100000)

void CameraAllocate(undefined8 param_1,undefined4 param_2)

{
  MM_malloc(param_2,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1cc);
  return;
}


// ==== FUNC CameraFree @ 0010f73c (fileoff-ish base 00100000)

void CameraFree(undefined8 param_1,long param_2)

{
  if (param_2 == 0) {
    return;
  }
  MM_free(param_2,
          "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
          ,0x1d4);
  return;
}


// ==== FUNC CameraResetSignal @ 0010f760 (fileoff-ish base 00100000)

undefined1 CameraResetSignal(pthread_mutex_t *param_1)

{
  undefined1 uVar1;
  int iVar2;
  
  if (param_1 == (pthread_mutex_t *)0x0) {
    uVar1 = 0x1d;
  }
  else {
    iVar2 = pthread_mutex_lock(param_1);
    if (iVar2 == 0) {
      *(undefined4 *)((long)param_1 + 0x58) = 0;
      iVar2 = pthread_mutex_unlock(param_1);
      uVar1 = iVar2 != 0;
    }
    else {
      uVar1 = 1;
    }
  }
  return uVar1;
}


// ==== FUNC CameraWaitOnSignal @ 0010f7b4 (fileoff-ish base 00100000)

int CameraWaitOnSignal(pthread_mutex_t *param_1,uint param_2)

{
  long lVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  timespec local_48;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  if (param_1 == (pthread_mutex_t *)0x0) {
    iVar4 = 0x1d;
    iVar3 = 0;
    goto LAB_0010f8f4;
  }
  pthread_mutex_lock(param_1);
  if (param_2 == 0xffffffff) {
    if (*(int *)((long)param_1 + 0x58) != 0) goto LAB_0010f8cc;
    do {
      iVar4 = pthread_cond_wait((pthread_cond_t *)(param_1 + 1),param_1);
    } while (*(int *)((long)param_1 + 0x58) == 0);
    iVar3 = *(int *)((long)param_1 + 0x5c);
  }
  else {
    local_48.tv_sec = 0;
    local_48.tv_nsec = 0;
    clock_gettime(1,&local_48);
    local_48.tv_sec = local_48.tv_sec + (ulong)param_2 / 1000;
    local_48.tv_nsec = local_48.tv_nsec + (ulong)((param_2 % 1000) * 1000000);
    if (999999999 < local_48.tv_nsec) {
      local_48.tv_sec = local_48.tv_sec + 1;
      local_48.tv_nsec = local_48.tv_nsec + -1000000000;
    }
    if (*(int *)((long)param_1 + 0x58) == 0) {
      do {
        iVar2 = pthread_cond_timedwait((pthread_cond_t *)(param_1 + 1),param_1,&local_48);
      } while (*(int *)((long)param_1 + 0x58) == 0 && iVar2 == 0);
      iVar4 = 0;
      iVar3 = iVar2;
      if ((iVar2 != 0) && (iVar4 = 0xc, iVar2 != 0x6e)) {
        iVar3 = pthread_mutex_unlock(param_1);
        iVar4 = 0;
      }
      if ((iVar2 != 0) && (iVar2 != 0x6e)) {
        iVar4 = 1;
        goto LAB_0010f8f4;
      }
    }
    else {
LAB_0010f8cc:
      iVar4 = 0;
    }
    iVar3 = *(int *)((long)param_1 + 0x5c);
  }
  if ((iVar3 == 0) && (iVar4 != 0xc)) {
    *(int *)((long)param_1 + 0x58) = *(int *)((long)param_1 + 0x58) + -1;
  }
  iVar3 = pthread_mutex_unlock(param_1);
LAB_0010f8f4:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return iVar4;
}


// ==== FUNC CameraSetSignal @ 0010f94c (fileoff-ish base 00100000)

undefined1 CameraSetSignal(pthread_mutex_t *param_1)

{
  undefined1 uVar1;
  int iVar2;
  
  if (param_1 == (pthread_mutex_t *)0x0) {
    uVar1 = 0x1d;
  }
  else {
    iVar2 = pthread_mutex_lock(param_1);
    if (iVar2 == 0) {
      *(int *)((long)param_1 + 0x58) = *(int *)((long)param_1 + 0x58) + 1;
      pthread_cond_signal((pthread_cond_t *)(param_1 + 1));
      iVar2 = pthread_mutex_unlock(param_1);
      uVar1 = iVar2 != 0;
    }
    else {
      uVar1 = 1;
    }
  }
  return uVar1;
}


// ==== FUNC CameraDestroySignal @ 0010f9b0 (fileoff-ish base 00100000)

void CameraDestroySignal(pthread_mutex_t *param_1)

{
  if (param_1 == (pthread_mutex_t *)0x0) {
    return;
  }
  pthread_cond_destroy((pthread_cond_t *)(param_1 + 1));
  pthread_mutex_destroy(param_1);
  MM_free(param_1,
          "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
          ,0x1d4);
  return;
}


// ==== FUNC CameraCreateThread @ 0010fa00 (fileoff-ish base 00100000)

bool CameraCreateThread(uint param_1)

{
  int iVar1;
  
  if (3 < param_1) {
    param_1 = 4;
  }
  iVar1 = MM_Thread_CreateEx(*(undefined4 *)(&DAT_00105f90 + (ulong)param_1 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraReleaseThread @ 0010fa48 (fileoff-ish base 00100000)

bool CameraReleaseThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Release();
  return iVar1 != 0;
}


// ==== FUNC CameraExitThread @ 0010fa6c (fileoff-ish base 00100000)

bool CameraExitThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Exit();
  return iVar1 != 0;
}


// ==== FUNC CameraJoinThread @ 0010fa90 (fileoff-ish base 00100000)

bool CameraJoinThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Join();
  return iVar1 != 0;
}


// ==== FUNC CameraDetachThread @ 0010fab4 (fileoff-ish base 00100000)

undefined8 CameraDetachThread(void)

{
  return 1;
}


// ==== FUNC CameraSetThreadPriority @ 0010fac0 (fileoff-ish base 00100000)

bool CameraSetThreadPriority(undefined8 param_1,uint param_2)

{
  int iVar1;
  
  if (3 < param_2) {
    param_2 = 4;
  }
  iVar1 = MM_Thread_SetPriority(param_1,*(undefined4 *)(&DAT_00105f90 + (ulong)param_2 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraTranslateThreadPriority @ 0010fafc (fileoff-ish base 00100000)

undefined4 CameraTranslateThreadPriority(uint param_1)

{
  if (3 < param_1) {
    param_1 = 4;
  }
  return *(undefined4 *)(&DAT_00105f90 + (ulong)param_1 * 4);
}


// ==== FUNC CameraSensorDevice_Open @ 0010fb1c (fileoff-ish base 00100000)

int CameraSensorDevice_Open(undefined8 *param_1,undefined4 param_2,undefined8 *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 *__s;
  long lVar4;
  undefined8 local_60;
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  if ((param_1 == (undefined8 *)0x0) || (param_3 == (undefined8 *)0x0)) {
    ais_log(0,3,"%s:%d %s null params\n","CameraSensorDevice_Open",0x91,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    iVar3 = 0x1d;
    goto LAB_0010fce4;
  }
  __s = (undefined8 *)CameraAllocate(10,0xed08);
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  if (__s == (undefined8 *)0x0) {
    iVar3 = 2;
  }
  else {
    memset(__s,0,0xed08);
    __s[0x1d9f] = *param_3;
    *(undefined4 *)(__s + 0x1da0) = param_2;
    *__s = CameraSensorDevice_Control;
    __s[1] = CameraSensorDevice_Close;
    __s[2] = CameraSensorDevice_RegisterCallback;
    __s[4] = 0;
    __s[5] = 0;
    local_60 = 0;
    CameraPlatformGetInputDeviceIndex(param_2,&local_60,(ulong)&local_60 | 4);
    lVar4 = (*(code *)__s[0x1d9f])(__s + 0x626,&local_60);
    __s[0x620] = lVar4;
    if (lVar4 == 0) {
      ais_log(0,3,"%s:%d %s [%s %s ERROR] Sensor Data Not Found. \n",
              "CameraSensorDevice_LoadSensorLibs",0xcf,*(undefined8 *)(puVar2 + 0x18),"sensor",
              "CameraSensorDevice_LoadSensorLibs");
      iVar3 = 0x14;
    }
    else {
      iVar3 = CCameraSensorDriver_Initialize(__s);
      if (iVar3 == 0) {
        *param_1 = __s;
        goto LAB_0010fcb8;
      }
      if (__s[0x620] != 0) {
        (**(code **)(__s[0x620] + 8))();
      }
      __s[0x620] = 0;
    }
    *param_1 = 0;
    CCameraSensorDriver_Uninitialize(__s);
    if (__s[0x620] != 0) {
      (**(code **)(__s[0x620] + 8))();
    }
    __s[0x620] = 0;
    CameraFree(10,__s);
  }
LAB_0010fcb8:
  ais_log(0,3,"%s:%d %s Open device 0x%x return %d\n","CameraSensorDevice_Open",0xb2,
          *(undefined8 *)(puVar2 + 0x18),param_2,iVar3);
LAB_0010fce4:
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC CameraSensorDevice_Control @ 0010fd1c (fileoff-ish base 00100000)

undefined8
CameraSensorDevice_Control
          (long param_1,undefined4 param_2,long param_3,int param_4,long param_5,int param_6,
          undefined8 param_7)

{
  undefined8 uVar1;
  
  if (((param_1 == 0) || ((param_3 == 0 && (param_4 != 0)))) || ((param_5 == 0 && (param_6 != 0))))
  {
    uVar1 = 0x1d;
  }
  else {
    uVar1 = 0x14;
    switch(param_2) {
    case 0:
      uVar1 = CCameraSensorDriver_PowerOn(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 1:
      uVar1 = CCameraSensorDriver_PowerOff(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 2:
      uVar1 = CCameraSensorDriver_PowerSuspend(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 3:
      uVar1 = CCameraSensorDriver_PowerResume(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 4:
      uVar1 = CCameraSensorDriver_OutputStart(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 5:
      uVar1 = CCameraSensorDriver_OutputStop(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 6:
      uVar1 = CCameraSensorDriver_Reset(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 7:
      uVar1 = CCameraSensorDriver_GetInfoChromatix(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x22:
      uVar1 = CCameraSensorDriver_ConfigMode(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x3c:
      uVar1 = CCameraSensorDriver_ConfigResolution(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x3d:
      uVar1 = CCameraSensorDriver_QueryField(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x54:
      uVar1 = CCameraSensorDriver_Detect(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x55:
      uVar1 = CCameraSensorDriver_DetectChannels(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x56:
      uVar1 = CCameraSensorDriver_Info_Channels(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x57:
      uVar1 = CCameraSensorDriver_Info_Subchannels(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x58:
      uVar1 = CCameraSensorDriver_Info_Csi_Params(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    case 0x59:
      uVar1 = CCameraSensorDriver_ConfigParam(param_1,param_3,param_4,param_5,param_6,param_7);
      return uVar1;
    }
  }
  return uVar1;
}


// ==== FUNC CameraSensorDevice_Close @ 0010ff48 (fileoff-ish base 00100000)

undefined8 CameraSensorDevice_Close(long param_1)

{
  if (param_1 == 0) {
    return 0x1d;
  }
  CCameraSensorDriver_Uninitialize();
  if (*(long *)(param_1 + 0x3100) != 0) {
    (**(code **)(*(long *)(param_1 + 0x3100) + 8))();
  }
  *(undefined8 *)(param_1 + 0x3100) = 0;
  CameraFree(10,param_1);
  return 0;
}


// ==== FUNC CameraSensorDevice_RegisterCallback @ 0010ffa4 (fileoff-ish base 00100000)

undefined8 CameraSensorDevice_RegisterCallback(long param_1,undefined8 param_2,undefined8 param_3)

{
  if (param_1 == 0) {
    return 0x1d;
  }
  *(undefined8 *)(param_1 + 0x20) = param_2;
  *(undefined8 *)(param_1 + 0x28) = param_3;
  return 0;
}


// ==== FUNC CCameraSensorDriver_Initialize @ 0010ffc4 (fileoff-ish base 00100000)

undefined4 CCameraSensorDriver_Initialize(long param_1)

{
  undefined *puVar1;
  char cVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Initialize",0x104,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_Initialize");
  if (param_1 == 0) {
    uVar3 = 0x1d;
  }
  else {
    cVar2 = SensorDriver_Interface_Initialize
                      (param_1 + 0x3130,*(undefined8 *)(param_1 + 0x3100),
                       *(undefined8 *)(param_1 + 0x3108));
    if (cVar2 == '\0') {
      uVar3 = 0x14;
    }
    else {
      *(long *)(param_1 + 0xecf0) = param_1;
      uVar3 = CCameraSensorDriver_PowerOn_Internal(param_1);
      ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Initialize",0x122,
              *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Initialize",uVar3);
    }
  }
  return uVar3;
}


// ==== FUNC CCameraSensorDriver_PowerOn_Internal @ 001100a4 (fileoff-ish base 00100000)

bool CCameraSensorDriver_PowerOn_Internal(long param_1)

{
  undefined *puVar1;
  bool bVar2;
  char cVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerOn_Internal",0x46d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_PowerOn_Internal");
  if (*(int *)(param_1 + 0x30) == 0) {
    cVar3 = (**(code **)(param_1 + 0xeb98))(param_1 + 0x3130);
    bVar2 = cVar3 == '\0';
    if (bVar2) {
      ais_log(0,3,"%s:%d %s Failed to power on sensor\n","CCameraSensorDriver_PowerOn_Internal",
              0x47f,*(undefined8 *)(puVar1 + 0x18));
    }
    else {
      *(undefined4 *)(param_1 + 0x30) = 1;
    }
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerOn_Internal",0x489
            ,*(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerOn_Internal",bVar2);
  }
  else {
    ais_log(0,5,"%s:%d %s Sensor already powered on\n","CCameraSensorDriver_PowerOn_Internal",0x478,
            *(undefined8 *)(puVar1 + 0x28));
    bVar2 = false;
  }
  return bVar2;
}


// ==== FUNC CCameraSensorDriver_Uninitialize @ 001101d0 (fileoff-ish base 00100000)

undefined4 CCameraSensorDriver_Uninitialize(long param_1)

{
  undefined *puVar1;
  char cVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Uninitialize",0x134,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_Uninitialize");
  if (param_1 == 0) {
    uVar3 = 0x1d;
  }
  else {
    CCameraSensorDriver_PowerOff(param_1);
    cVar2 = SensorDriver_Interface_UnInitialize(param_1 + 0x3130);
    uVar3 = 0x14;
    if (cVar2 != '\0') {
      uVar3 = 0;
    }
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Uninitialize",0x14a,
            *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Uninitialize",uVar3);
  }
  return uVar3;
}


// ==== FUNC CCameraSensorDriver_PowerOff @ 00110298 (fileoff-ish base 00100000)

undefined1 CCameraSensorDriver_PowerOff(long param_1)

{
  undefined *puVar1;
  undefined1 uVar2;
  char cVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerOff",0x196,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_PowerOff");
  if (param_1 == 0) {
    uVar2 = 0x1d;
  }
  else {
    ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerOff_Internal",0x49d,
            *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerOff_Internal");
    if (*(int *)(param_1 + 0x30) == 0) {
      ais_log(0,5,"%s:%d %s Sensor already powered off\n","CCameraSensorDriver_PowerOff_Internal",
              0x4a9,*(undefined8 *)(puVar1 + 0x28));
      uVar2 = false;
    }
    else {
      cVar3 = (**(code **)(param_1 + 0xeba0))(param_1 + 0x3130);
      uVar2 = cVar3 == '\0';
      if ((bool)uVar2) {
        ais_log(0,3,"%s:%d %s Failed to power off sensor\n","CCameraSensorDriver_PowerOff_Internal",
                0x4b0,*(undefined8 *)(puVar1 + 0x18));
      }
      *(undefined4 *)(param_1 + 0x30) = 0;
      ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerOff_Internal",
              0x4b7,*(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerOff_Internal",
              uVar2);
    }
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerOff",0x1a7,
            *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerOff",uVar2);
  }
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_PowerOn @ 00110430 (fileoff-ish base 00100000)

undefined8 CCameraSensorDriver_PowerOn(long param_1)

{
  undefined *puVar1;
  char cVar2;
  int iVar3;
  char *pcVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerOn",0x163,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_PowerOn");
  iVar3 = CCameraSensorDriver_PowerOn_Internal(param_1);
  if (iVar3 == 0) {
    cVar2 = (**(code **)(param_1 + 0xebc0))(param_1 + 0x3130);
    if (cVar2 != '\0') {
      *(undefined4 *)(param_1 + 0x30) = 2;
      ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerOn",0x182,
              *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerOn",0);
      return 0;
    }
    uVar6 = *(undefined8 *)(puVar1 + 0x18);
    pcVar4 = "%s:%d %s [%s %s ERROR] InitializeRegisters Failed\n";
    uVar5 = 0x17b;
  }
  else {
    uVar6 = *(undefined8 *)(puVar1 + 0x18);
    pcVar4 = "%s:%d %s [%s %s ERROR] PowerOnInternal Failed, result %d\n";
    uVar5 = 0x175;
  }
  ais_log(0,3,pcVar4,"CCameraSensorDriver_PowerOn",uVar5,uVar6,"sensor",
          "CCameraSensorDriver_PowerOn");
  return 0x14;
}


// ==== FUNC CCameraSensorDriver_PowerSuspend @ 0011056c (fileoff-ish base 00100000)

bool CCameraSensorDriver_PowerSuspend(long param_1)

{
  undefined *puVar1;
  bool bVar2;
  char cVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerSuspend",0x1bb,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_PowerSuspend");
  cVar3 = (**(code **)(param_1 + 0xeba8))(param_1 + 0x3130);
  bVar2 = cVar3 == '\0';
  if (bVar2) {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] PowerSuspend Failed\n","CCameraSensorDriver_PowerSuspend",
            0x1bf,*(undefined8 *)(puVar1 + 0x18),"sensor","CCameraSensorDriver_PowerSuspend");
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerSuspend",0x1c3,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerSuspend",bVar2);
  return bVar2;
}


// ==== FUNC CCameraSensorDriver_PowerResume @ 0011065c (fileoff-ish base 00100000)

bool CCameraSensorDriver_PowerResume(long param_1)

{
  undefined *puVar1;
  bool bVar2;
  char cVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_PowerResume",0x1d7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_PowerResume");
  cVar3 = (**(code **)(param_1 + 0xebb0))(param_1 + 0x3130);
  bVar2 = cVar3 == '\0';
  if (bVar2) {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] PowerResume Failed\n","CCameraSensorDriver_PowerResume",
            0x1db,*(undefined8 *)(puVar1 + 0x18),"sensor","CCameraSensorDriver_PowerResume");
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_PowerResume",0x1df,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_PowerResume",bVar2);
  return bVar2;
}


// ==== FUNC CCameraSensorDriver_Detect @ 0011074c (fileoff-ish base 00100000)

undefined4 CCameraSensorDriver_Detect(long param_1)

{
  undefined *puVar1;
  char cVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Detect",0x1f9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","CCameraSensorDriver_Detect"
         );
  if (*(int *)(param_1 + 0x30) == 0) {
    ais_log(0,3,"%s:%d %s Sensor not powered on\n","CCameraSensorDriver_Detect",0x1fd,
            *(undefined8 *)(puVar1 + 0x18));
    uVar3 = 0xd;
  }
  else {
    cVar2 = (**(code **)(param_1 + 0xeb88))(param_1 + 0x3130);
    if (cVar2 == '\0') {
      ais_log(0,3,"%s:%d %s [%s %s ERROR] Sensor Detection Failed, Return Unsupported\n",
              "CCameraSensorDriver_Detect",0x209,*(undefined8 *)(puVar1 + 0x18),"sensor",
              "CCameraSensorDriver_Detect");
      uVar3 = 0x14;
    }
    else {
      ais_log(0,6,"%s:%d %s [%s %s DEBUG] Sensor Detection Success\n","CCameraSensorDriver_Detect",
              0x204,*(undefined8 *)(puVar1 + 0x30),"sensor","CCameraSensorDriver_Detect");
      uVar3 = 0;
    }
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Detect",0x20d,
            *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Detect",uVar3);
  }
  return uVar3;
}


// ==== FUNC CCameraSensorDriver_DetectChannels @ 001108a4 (fileoff-ish base 00100000)

undefined4
CCameraSensorDriver_DetectChannels
          (long param_1,undefined8 param_2,undefined8 param_3,undefined4 *param_4,int param_5)

{
  uint uVar1;
  undefined *puVar2;
  char cVar3;
  long lVar4;
  undefined4 uVar5;
  ulong uVar6;
  ulong uVar7;
  undefined4 *puVar8;
  undefined4 *puVar9;
  undefined4 uVar10;
  undefined4 uVar11;
  undefined4 uVar12;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_DetectChannels",0x225,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_DetectChannels");
  if (*(int *)(param_1 + 0x30) == 0) {
    ais_log(0,3,"%s:%d %s Sensor not powered on\n","CCameraSensorDriver_DetectChannels",0x229,
            *(undefined8 *)(puVar2 + 0x18));
    uVar5 = 0xd;
  }
  else {
    cVar3 = (**(code **)(param_1 + 0xeb90))((long *)(param_1 + 0x3130));
    if (cVar3 == '\0') {
      ais_log(0,3,"%s:%d %s [%s %s ERROR] Sensor Detection Failed, Return Unsupported\n",
              "CCameraSensorDriver_DetectChannels",0x23b,*(undefined8 *)(puVar2 + 0x18),"sensor",
              "CCameraSensorDriver_DetectChannels");
      uVar5 = 0x14;
    }
    else {
      ais_log(0,6,"%s:%d %s [%s %s DEBUG] Sensor Channels Detection Success\n",
              "CCameraSensorDriver_DetectChannels",0x230,*(undefined8 *)(puVar2 + 0x30),"sensor",
              "CCameraSensorDriver_DetectChannels");
      if ((param_4 != (undefined4 *)0x0) && (param_5 == 4)) {
        *param_4 = *(undefined4 *)(*(long *)(param_1 + 0x3130) + 0x186f4);
      }
      ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_InitializeData",0x4fd,
              *(undefined8 *)(puVar2 + 0x38),"sensor","CCameraSensorDriver_InitializeData");
      lVar4 = *(long *)(param_1 + 0x3130);
      *(undefined4 *)(param_1 + 0x1678) = *(undefined4 *)(lVar4 + 0x413c);
      uVar1 = *(uint *)(lVar4 + 0x1650);
      *(uint *)(param_1 + 0x1674) = uVar1;
      memcpy((void *)(param_1 + 0x34),(void *)(lVar4 + 0x10),(ulong)uVar1 * 0x164);
      uVar1 = *(uint *)(*(long *)(param_1 + 0x3130) + 0x30d4);
      *(uint *)(param_1 + 0x30fc) = uVar1;
      memcpy((void *)(param_1 + 0x167c),(void *)(*(long *)(param_1 + 0x3130) + 0x1654),
             (ulong)uVar1 * 0x1a8);
      ais_log(0,5,"%s:%d %s Subchannels %d\n","CameraSensorDriver_DumpChannelData",0x4c0,
              *(undefined8 *)(puVar2 + 0x28),*(undefined4 *)(param_1 + 0x30fc));
      if (*(int *)(param_1 + 0x30fc) != 0) {
        uVar6 = 0;
        puVar8 = (undefined4 *)(param_1 + 0x1698);
        do {
          lVar4 = param_1 + uVar6 * 0x1a8;
          ais_log(0,5,"%s:%d %s   [%d]: src_id=%d, num_modes=%d\n",
                  "CameraSensorDriver_DumpChannelData",0x4c6,*(undefined8 *)(puVar2 + 0x28),
                  uVar6 & 0xffffffff,*(undefined4 *)(lVar4 + 0x167c),*(undefined4 *)(lVar4 + 0x1820)
                 );
          if (*(int *)(lVar4 + 0x1820) != 0) {
            uVar7 = 0;
            puVar9 = puVar8;
            do {
              ais_log((double)(float)puVar9[-3],0,5,
                      "%s:%d %s     (%d): vc/dt/cid=%d/%d/%d, fmt=%d, res=%d x %d, fps=%f\n",
                      "CameraSensorDriver_DumpChannelData",0x4d1,*(undefined8 *)(puVar2 + 0x28),
                      uVar7 & 0xffffffff,puVar9[-2],puVar9[-1],*puVar9,puVar9[-6],puVar9[-5],
                      puVar9[-4]);
              uVar7 = uVar7 + 1;
              puVar9 = puVar9 + 8;
            } while (uVar7 < *(uint *)(lVar4 + 0x1820));
          }
          uVar6 = uVar6 + 1;
          puVar8 = puVar8 + 0x6a;
        } while (uVar6 < *(uint *)(param_1 + 0x30fc));
      }
      ais_log(0,5,"%s:%d %s channels %d\n","CameraSensorDriver_DumpChannelData",0x4d5,
              *(undefined8 *)(puVar2 + 0x28),*(undefined4 *)(param_1 + 0x1674));
      if (*(int *)(param_1 + 0x1674) != 0) {
        uVar6 = 0;
        puVar8 = (undefined4 *)(param_1 + 0x5c);
        do {
          lVar4 = param_1 + uVar6 * 0x164;
          uVar5 = *(undefined4 *)(lVar4 + 0x34);
          uVar11 = *(undefined4 *)(lVar4 + 0x38);
          uVar10 = *(undefined4 *)(lVar4 + 0x4c);
          uVar12 = *(undefined4 *)(lVar4 + 0x3c);
          ais_log((double)*(float *)(lVar4 + 0x40),0,5,
                  "%s:%d %s   [%d]: sub=%d vc/dt/cid=%d/%d/%d, fmt=%d, res=%d x %d, fps=%f\n",
                  "CameraSensorDriver_DumpChannelData",0x4e1,*(undefined8 *)(puVar2 + 0x28),
                  uVar6 & 0xffffffff,*(undefined4 *)(lVar4 + 0x194),*(undefined4 *)(lVar4 + 0x44),
                  *(undefined4 *)(lVar4 + 0x48),uVar10,uVar5,uVar11,uVar12);
          if (*(int *)(lVar4 + 0x194) != 0) {
            uVar7 = 0;
            puVar9 = puVar8;
            do {
              ais_log(0,5,"%s:%d %s     (%d): src_id=%d, offset=%d x %d\n",
                      "CameraSensorDriver_DumpChannelData",0x4e8,*(undefined8 *)(puVar2 + 0x28),
                      uVar7 & 0xffffffff,puVar9[-2],puVar9[-1],*puVar9,uVar10,uVar5,uVar11,uVar12);
              uVar7 = uVar7 + 1;
              puVar9 = puVar9 + 5;
            } while (uVar7 < *(uint *)(lVar4 + 0x194));
          }
          uVar6 = uVar6 + 1;
          puVar8 = puVar8 + 0x59;
        } while (uVar6 < *(uint *)(param_1 + 0x1674));
      }
      ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_InitializeData",0x50d
              ,*(undefined8 *)(puVar2 + 0x38),"sensor","CCameraSensorDriver_InitializeData",0);
      uVar5 = 0;
    }
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_DetectChannels",0x23f,
            *(undefined8 *)(puVar2 + 0x38),"sensor","CCameraSensorDriver_DetectChannels",uVar5);
  }
  return uVar5;
}


// ==== FUNC CCameraSensorDriver_OutputStart @ 00110d38 (fileoff-ish base 00100000)

int CCameraSensorDriver_OutputStart(long param_1)

{
  undefined *puVar1;
  int iVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_OutputStart",0x252,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_OutputStart");
  if (*(int *)(param_1 + 0x30) == 2) {
    iVar2 = (**(code **)(param_1 + 0xebd8))(param_1 + 0x3130);
    if (iVar2 == 0) {
      *(undefined4 *)(param_1 + 0x30) = 3;
    }
    else {
      ais_log(0,3,"%s:%d %s [%s %s ERROR] sensor failed to start streaming\n",
              "CCameraSensorDriver_OutputStart",0x265,*(undefined8 *)(puVar1 + 0x18),"sensor",
              "CCameraSensorDriver_OutputStart");
    }
  }
  else {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] sensor already streaming\n",
            "CCameraSensorDriver_OutputStart",0x26a,*(undefined8 *)(puVar1 + 0x18),"sensor",
            "CCameraSensorDriver_OutputStart");
    iVar2 = 0x1a;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_OutputStart",0x26f,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_OutputStart",iVar2);
  return iVar2;
}


// ==== FUNC CCameraSensorDriver_OutputStop @ 00110e78 (fileoff-ish base 00100000)

undefined4 CCameraSensorDriver_OutputStop(long param_1)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_OutputStop",0x282,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_OutputStop");
  if (*(int *)(param_1 + 0x30) == 3) {
    (**(code **)(param_1 + 0xebe0))(param_1 + 0x3130);
    uVar2 = 0;
    *(undefined4 *)(param_1 + 0x30) = 2;
  }
  else {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] sensor already not streaming\n",
            "CCameraSensorDriver_OutputStop",0x295,*(undefined8 *)(puVar1 + 0x18),"sensor",
            "CCameraSensorDriver_OutputStop");
    uVar2 = 0x1a;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_OutputStop",0x29f,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_OutputStop",uVar2);
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_Reset @ 00110f80 (fileoff-ish base 00100000)

undefined8 CCameraSensorDriver_Reset(undefined8 param_1)

{
  undefined *puVar1;
  undefined8 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Reset",0x2b3,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","CCameraSensorDriver_Reset")
  ;
  uVar2 = CCameraSensorDriver_PowerOff(param_1);
  if (((int)uVar2 == 0) && (uVar2 = CCameraSensorDriver_PowerOn(param_1), (int)uVar2 == 0)) {
    ais_log(uVar2,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Reset",0x2c7,
            *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Reset",0);
    uVar2 = 0;
  }
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_Info_Channels @ 00111030 (fileoff-ish base 00100000)

undefined4
CCameraSensorDriver_Info_Channels
          (long param_1,undefined8 param_2,undefined8 param_3,void *param_4,int param_5,
          undefined4 *param_6)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Info_Channels",0x2db,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_Info_Channels");
  if (param_6 != (undefined4 *)0x0) {
    *param_6 = 0x1648;
  }
  if (param_4 == (void *)0x0) {
    uVar2 = 0x14;
  }
  else if (param_5 == 0x1648) {
    memcpy(param_4,(void *)(param_1 + 0x34),0x1648);
    uVar2 = 0;
  }
  else {
    uVar2 = 0xe;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Info_Channels",0x2f4,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Info_Channels",uVar2);
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_Info_Subchannels @ 00111128 (fileoff-ish base 00100000)

undefined4
CCameraSensorDriver_Info_Subchannels
          (long param_1,undefined8 param_2,undefined8 param_3,void *param_4,int param_5,
          undefined4 *param_6)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Info_Subchannels",0x309,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_Info_Subchannels");
  if (param_6 != (undefined4 *)0x0) {
    *param_6 = 0x1a84;
  }
  uVar2 = 0;
  if (param_4 != (void *)0x0) {
    if (param_5 == 0x1a84) {
      memcpy(param_4,(void *)(param_1 + 0x167c),0x1a84);
      uVar2 = 0;
    }
    else {
      uVar2 = 0xe;
    }
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Info_Subchannels",0x322,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Info_Subchannels",uVar2);
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_Info_Csi_Params @ 0011121c (fileoff-ish base 00100000)

undefined4
CCameraSensorDriver_Info_Csi_Params
          (long param_1,undefined8 param_2,undefined8 param_3,uint *param_4,int param_5,
          undefined4 *param_6)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_Info_Csi_Params",0x336,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_Info_Csi_Params");
  if (param_6 != (undefined4 *)0x0) {
    *param_6 = 0xc;
  }
  if (param_4 == (uint *)0x0) {
    uVar2 = 0;
  }
  else if (param_5 == 0xc) {
    *param_4 = (uint)*(byte *)(*(long *)(param_1 + 0x3130) + 0x43a4);
    param_4[1] = (uint)*(ushort *)(*(long *)(param_1 + 0x3130) + 0x43a6);
    uVar2 = 0;
    param_4[2] = (uint)*(byte *)(*(long *)(param_1 + 0x3130) + 0x43a5);
  }
  else {
    uVar2 = 0xe;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_Info_Csi_Params",0x352,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_Info_Csi_Params",uVar2);
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_GetInfoChromatix @ 00111330 (fileoff-ish base 00100000)

undefined4
CCameraSensorDriver_GetInfoChromatix
          (long param_1,long param_2,int param_3,long *param_4,undefined8 param_5,
          undefined4 *param_6)

{
  short sVar1;
  short sVar2;
  undefined *puVar3;
  short *psVar4;
  long lVar5;
  undefined4 uVar6;
  long lVar7;
  long lVar8;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_GetInfoChromatix",0x366,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_GetInfoChromatix");
  if (param_1 == 0) {
    return 0x1d;
  }
  if (param_6 == (undefined4 *)0x0) {
    uVar6 = 0xe;
    goto LAB_0011140c;
  }
  uVar6 = 0;
  *param_6 = 8;
  if (((param_3 != 0x14) || (param_2 == 0)) || (param_4 == (long *)0x0)) goto LAB_0011140c;
  switch(*(undefined4 *)(param_2 + 0xc)) {
  case 0:
    lVar5 = *(long *)(*(long *)(param_1 + 0x3130) + 0x30d8);
    if (lVar5 != 0) {
      uVar6 = 0;
      *param_4 = lVar5;
      goto LAB_0011140c;
    }
    break;
  case 1:
    psVar4 = *(short **)(*(long *)(param_1 + 0x3130) + 0x30e0);
    if (psVar4 != (short *)0x0) {
      sVar1 = *(short *)(param_2 + 0x10);
      sVar2 = *psVar4;
LAB_001114a0:
      uVar6 = 0;
      if (sVar1 != sVar2) {
        uVar6 = 0xe;
      }
      *param_4 = (long)psVar4;
      goto LAB_0011140c;
    }
    break;
  case 2:
    psVar4 = *(short **)(*(long *)(param_1 + 0x3130) + 0x30e8);
    if (psVar4 != (short *)0x0) {
      sVar1 = *(short *)(param_2 + 0x10);
      sVar2 = psVar4[0x16];
      goto LAB_001114a0;
    }
    break;
  case 3:
    lVar5 = *(long *)(param_1 + 0x3130);
    uVar6 = 0;
    lVar8 = *(long *)(lVar5 + 0x30e0);
    lVar7 = *(long *)(lVar5 + 0x30d8);
    param_4[2] = *(long *)(lVar5 + 0x30e8);
    param_4[1] = lVar8;
    *param_4 = lVar7;
    goto LAB_0011140c;
  default:
    uVar6 = 0x14;
    goto LAB_0011140c;
  }
  uVar6 = 0;
LAB_0011140c:
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_GetInfoChromatix",0x3b3,
          *(undefined8 *)(puVar3 + 0x38),"sensor","CCameraSensorDriver_GetInfoChromatix",uVar6);
  return uVar6;
}


// ==== FUNC CCameraSensorDriver_ConfigMode @ 001114e4 (fileoff-ish base 00100000)

undefined4 CCameraSensorDriver_ConfigMode(long param_1,undefined4 *param_2,int param_3)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_ConfigMode",0x3c7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_ConfigMode");
  uVar2 = 0xe;
  if ((param_2 != (undefined4 *)0x0) && (param_3 == 4)) {
    uVar2 = (**(code **)(param_1 + 0xebc8))(param_1 + 0x3130,*param_2);
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_ConfigMode",0x3d2,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_ConfigMode",uVar2);
  return uVar2;
}


// ==== FUNC CCameraSensorDriver_ConfigResolution @ 001115c4 (fileoff-ish base 00100000)

int CCameraSensorDriver_ConfigResolution(long param_1,undefined4 *param_2,int param_3)

{
  long *plVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined *puVar4;
  undefined8 uVar5;
  int iVar6;
  
  puVar4 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_ConfigResolution",0x3e6,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_ConfigResolution");
  ais_log(0,3,"%s:%d %s %s width:%d, height:%d\n","CCameraSensorDriver_ConfigResolution",0x3e9,
          *(undefined8 *)(puVar4 + 0x18),"CCameraSensorDriver_ConfigResolution",
          *(undefined4 *)(param_1 + 0x1684),*(undefined4 *)(param_1 + 0x1688));
  iVar6 = 0xe;
  if ((param_2 != (undefined4 *)0x0) && (param_3 == 0xc)) {
    plVar1 = (long *)(param_1 + 0x3130);
    uVar5 = (**(code **)(param_1 + 0xebe8))(plVar1,param_2);
    iVar6 = (int)uVar5;
    if (iVar6 == 0) {
      uVar2 = *(undefined4 *)(*plVar1 + 0x18);
      param_2[1] = uVar2;
      uVar3 = *(undefined4 *)(*plVar1 + 0x14);
      *param_2 = uVar3;
      ais_log(uVar5,3,"%s:%d %s %s, height:%d, width:%d\n","CCameraSensorDriver_ConfigResolution",
              0x3f8,*(undefined8 *)(puVar4 + 0x18),"CCameraSensorDriver_ConfigResolution",uVar2,
              uVar3);
    }
    else {
      ais_log(0,3,"%s:%d %s Failed to set Resolution\n","CCameraSensorDriver_ConfigResolution",0x3f1
              ,*(undefined8 *)(puVar4 + 0x18));
    }
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_ConfigResolution",0x401,
          *(undefined8 *)(puVar4 + 0x38),"sensor","CCameraSensorDriver_ConfigResolution",iVar6);
  return iVar6;
}


// ==== FUNC CCameraSensorDriver_QueryField @ 00111748 (fileoff-ish base 00100000)

int CCameraSensorDriver_QueryField
              (long param_1,undefined8 param_2,undefined8 param_3,undefined1 *param_4,int param_5)

{
  undefined *puVar1;
  undefined8 uVar2;
  int iVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_QueryField",0x415,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "CCameraSensorDriver_QueryField");
  iVar3 = 0xe;
  if ((param_4 != (undefined1 *)0x0) && (param_5 != 0x10)) {
    uVar2 = (**(code **)(param_1 + 0xebf0))(param_1 + 0x3130,param_4);
    iVar3 = (int)uVar2;
    if (iVar3 == 0) {
      ais_log(uVar2,5,"%s:%d %s Get Field type: %d %llu\n","CCameraSensorDriver_QueryField",0x421,
              *(undefined8 *)(puVar1 + 0x28),*param_4,*(undefined8 *)(param_4 + 8));
    }
    else {
      ais_log(0,3,"%s:%d %s Failed to get Field type\n","CCameraSensorDriver_QueryField",0x41d,
              *(undefined8 *)(puVar1 + 0x18));
    }
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_QueryField",0x429,
          *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_QueryField",iVar3);
  return iVar3;
}


// ==== FUNC CCameraSensorDriver_ConfigParam @ 0011187c (fileoff-ish base 00100000)

int CCameraSensorDriver_ConfigParam(long param_1,long param_2,int param_3)

{
  undefined *puVar1;
  int iVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  if (((param_1 == 0) || (param_2 == 0)) || (param_3 != 0x84)) {
    ais_log(0,3,"%s:%d %s Invalid input\n","CCameraSensorDriver_ConfigParam",0x444,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    iVar2 = 0x1d;
  }
  else {
    ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","CCameraSensorDriver_ConfigParam",0x448,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
            "CCameraSensorDriver_ConfigParam");
    if (*(int *)(param_1 + 0x30) == 0) {
      ais_log(0,3,"%s:%d %s Sensor not powered on\n","CCameraSensorDriver_ConfigParam",1099,
              *(undefined8 *)(puVar1 + 0x18));
      iVar2 = 0xd;
    }
    else {
      iVar2 = (**(code **)(param_1 + 0xec38))(param_1 + 0x3130,param_2);
      if (iVar2 != 0) {
        ais_log(0,3,"%s:%d %s Failed to config param result = %d\n",
                "CCameraSensorDriver_ConfigParam",0x452,*(undefined8 *)(puVar1 + 0x18),iVar2);
      }
      ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","CCameraSensorDriver_ConfigParam",0x455,
              *(undefined8 *)(puVar1 + 0x38),"sensor","CCameraSensorDriver_ConfigParam",iVar2);
    }
  }
  return iVar2;
}


// ==== FUNC SensorDriver_StartStream @ 001119e4 (fileoff-ish base 00100000)

bool SensorDriver_StartStream(long *param_1)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_StartStream",0x420,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_StartStream");
  lVar3 = *param_1;
  if ((*(char *)(lVar3 + 0x186f0) == '\0') || (*(code **)(lVar3 + 0x186c8) == (code *)0x0)) {
    iVar2 = sensor_slave_write_i2c_setting(param_1,*(undefined1 *)(lVar3 + 0x3114),lVar3 + 0x34b8);
    if ((code *)param_1[0x13a3] != (code *)0x0) {
      (*(code *)param_1[0x13a3])(param_1 + 0xefd,0);
    }
  }
  else {
    iVar2 = (**(code **)(lVar3 + 0x186c8))(lVar3,0xff);
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_StartStream",0x43b,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_StartStream");
  return iVar2 != 0;
}


// ==== FUNC SensorDriver_StopStream @ 00111af4 (fileoff-ish base 00100000)

bool SensorDriver_StopStream(long *param_1)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_StopStream",0x44d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_StopStream");
  lVar3 = *param_1;
  if ((*(char *)(lVar3 + 0x186f0) == '\0') || (*(code **)(lVar3 + 0x186d0) == (code *)0x0)) {
    iVar2 = sensor_write_i2c_setting(param_1,lVar3 + 0x34d0);
  }
  else {
    iVar2 = (**(code **)(lVar3 + 0x186d0))(lVar3,0xff);
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_StopStream",0x461,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_StopStream");
  return iVar2 != 0;
}


// ==== FUNC SensorDriver_Interface_Initialize @ 00111bcc (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint SensorDriver_Interface_Initialize(long *param_1,long param_2)

{
  long lVar1;
  undefined *puVar2;
  long lVar3;
  uint uVar4;
  long *plVar5;
  undefined4 uVar6;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined *puStack_70;
  undefined *puStack_68;
  undefined *local_60;
  undefined *puStack_58;
  undefined *local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_Interface_Initialize",0x826,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_Interface_Initialize");
  std_memset(param_1,0,0xbbc8);
  *param_1 = param_2;
  if ((*(char *)(param_2 + 0x186f0) != '\0') && (*(long *)(param_2 + 0x18680) != 0)) {
    ais_log(0,6,"%s:%d %s [%s %s LOG  ] Custom probe\n","SensorDriver_Interface_Initialize",0x82e,
            *(undefined8 *)(puVar2 + 0x30),"sensor","SensorDriver_Interface_Initialize");
    uStack_78 = _UNK_00116010;
    local_80 = _DAT_00116008;
    puStack_68 = PTR_SensorDriver_SlaveWriteRegisters_00116020;
    puStack_70 = PTR_SensorDriver_SlaveReadRegister_00116018;
    puStack_58 = PTR_SensorDriver_SetupGpioInterrupt_00116030;
    local_60 = PTR_SensorDriver_ExecutePowerSetting_00116028;
    local_50 = PTR_SensorDriver_StatusInformation_00116038;
    (**(code **)(*param_1 + 0x18680))(*param_1,&local_80);
    param_2 = *param_1;
  }
  std_strlcpy((long)param_1 + 0xb97a,param_2 + 0x30f0,0x32);
  std_strlcpy((long)param_1 + 0xb9ac,(long)param_1 + 0xb97a,0x32);
  plVar5 = param_1 + 0x1729;
  ais_log(0,6,"%s:%d %s [%s %s DEBUG] szManufacturerName        = %s\n",
          "SensorDriver_Interface_Initialize",0x83e,*(undefined8 *)(puVar2 + 0x30),"sensor",
          "SensorDriver_Interface_Initialize",plVar5);
  param_1[0x174d] = (long)SensorDriver_PowerOn;
  param_1[0x174e] = (long)SensorDriver_PowerOff;
  param_1[0x174f] = (long)SensorDriver_PowerSuspend;
  param_1[0x1750] = (long)SensorDriver_PowerResume;
  param_1[0x174b] = (long)SensorDriver_DetectDevice;
  param_1[0x174c] = (long)SensorDriver_DetectDeviceChannels;
  param_1[0x1752] = (long)SensorDriver_InitializeRegisters;
  param_1[0x1753] = (long)SensorDriver_SetSensorMode;
  param_1[0x1755] = (long)SensorDriver_StartStream;
  param_1[0x1756] = (long)SensorDriver_StopStream;
  param_1[0x1757] = (long)SensorDriver_ConfigResolution;
  param_1[0x1758] = (long)SensorDriver_QueryField;
  param_1[0x1761] = (long)SensorDriver_ConfigParam;
  lVar3 = SensorPlatformInit(*param_1);
  param_1[2] = lVar3;
  if (lVar3 == 0) {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] Platform Initialization failed\n",
            "SensorDriver_Interface_Initialize",0x86b,*(undefined8 *)(puVar2 + 0x18),"sensor",
            "SensorDriver_Interface_Initialize",plVar5);
    uVar6 = (undefined4)((ulong)plVar5 >> 0x20);
    ais_log(0,3,"%s:%d %s [%s %s ERROR] Initialization failed\n","SensorDriver_Interface_Initialize"
            ,0x875,*(undefined8 *)(puVar2 + 0x18),"sensor","SensorDriver_Interface_Initialize");
  }
  else {
    ais_log(0,6,"%s:%d %s [%s %s LOG  ] Success\n","SensorDriver_Interface_Initialize",0x871,
            *(undefined8 *)(puVar2 + 0x30),"sensor","SensorDriver_Interface_Initialize",plVar5);
    uVar6 = (undefined4)((ulong)plVar5 >> 0x20);
  }
  uVar4 = (uint)(lVar3 != 0);
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- result %d\n","SensorDriver_Interface_Initialize",0x878,
          *(undefined8 *)(puVar2 + 0x38),"sensor","SensorDriver_Interface_Initialize",
          CONCAT44(uVar6,uVar4));
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC SensorDriver_SlaveReadRegister @ 00111edc (fileoff-ish base 00100000)

int SensorDriver_SlaveReadRegister(long param_1,undefined4 param_2,long *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 local_60;
  undefined8 local_58;
  undefined8 local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_60 = 0;
  local_58 = 0;
  local_50 = 0;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_SlaveReadRegister",0x124,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_SlaveReadRegister");
  std_memset(&local_60,0,0x18);
  local_58 = CONCAT44((int)param_3[2],(undefined4)local_58);
  local_60 = CONCAT44(*(undefined4 *)((long)param_3 + 0xc),(undefined4)local_60);
  local_60 = CONCAT62(local_60._2_6_,*(undefined2 *)*param_3);
  local_50 = CONCAT44(*(undefined4 *)((undefined2 *)*param_3 + 2),2);
  iVar3 = sensor_slave_read_i2c(*(undefined8 *)(param_1 + 0x10),param_2,&local_60);
  if (iVar3 == 0) {
    *(undefined2 *)(*param_3 + 2) = (undefined2)local_58;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_SlaveReadRegister",0x134,
          *(undefined8 *)(puVar2 + 0x38),"sensor","SensorDriver_SlaveReadRegister");
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC SensorDriver_SlaveWriteRegisters @ 0011200c (fileoff-ish base 00100000)

undefined4 SensorDriver_SlaveWriteRegisters(long param_1,undefined4 param_2,undefined8 param_3)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_SlaveWriteRegisters",0x13f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_SlaveWriteRegisters");
  uVar2 = sensor_slave_write_i2c_setting(*(undefined8 *)(param_1 + 0x10),param_2,param_3);
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_SlaveWriteRegisters",0x143,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_SlaveWriteRegisters");
  return uVar2;
}


// ==== FUNC SensorDriver_ExecutePowerSetting @ 001120c8 (fileoff-ish base 00100000)

undefined4 SensorDriver_ExecutePowerSetting(long param_1,undefined8 param_2,undefined4 param_3)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_ExecutePowerSetting",0x14e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_ExecutePowerSetting");
  uVar2 = sensor_execute_power_setting(*(undefined8 *)(param_1 + 0x10),param_2,param_3);
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_ExecutePowerSetting",0x152,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_ExecutePowerSetting");
  return uVar2;
}


// ==== FUNC SensorDriver_SetupGpioInterrupt @ 00112184 (fileoff-ish base 00100000)

undefined4
SensorDriver_SetupGpioInterrupt
          (long param_1,undefined4 param_2,undefined8 param_3,undefined8 param_4)

{
  undefined *puVar1;
  undefined4 uVar2;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_SetupGpioInterrupt",0x15d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_SetupGpioInterrupt");
  uVar2 = sensor_setup_gpio_interrupt(*(undefined8 *)(param_1 + 0x10),param_2,param_3,param_4);
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_SetupGpioInterrupt",0x161,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_SetupGpioInterrupt");
  return uVar2;
}


// ==== FUNC SensorDriver_StatusInformation @ 00112250 (fileoff-ish base 00100000)

undefined8 SensorDriver_StatusInformation(long param_1,undefined8 *param_2)

{
  long lVar1;
  undefined *puVar2;
  undefined8 uVar3;
  long lVar4;
  ulong local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 local_48;
  long local_38;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  lVar4 = *(long *)(param_1 + 0xbbc0);
  uStack_58 = 0;
  local_60 = 0;
  local_48 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_StatusInformation",0x16f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_StatusInformation");
  if ((param_2 == (undefined8 *)0x0) || (lVar4 == 0)) {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] Invalid Sensor or Port status context\n",
            "SensorDriver_StatusInformation",0x173,*(undefined8 *)(puVar2 + 0x18),"sensor",
            "SensorDriver_StatusInformation");
    uVar3 = 1;
  }
  else {
    std_memset(&local_90,0,0x50);
    local_60 = param_2[5];
    uStack_68 = param_2[4];
    uStack_50 = param_2[7];
    uStack_58 = param_2[6];
    local_48 = param_2[8];
    local_80 = param_2[1];
    uStack_88 = *param_2;
    uStack_70 = param_2[3];
    uStack_78 = param_2[2];
    local_90 = (ulong)*(uint *)(lVar4 + 0xed00);
    if (*(code **)(lVar4 + 0x20) != (code *)0x0) {
      (**(code **)(lVar4 + 0x20))(*(undefined8 *)(lVar4 + 0x28),0,0x50,&local_90);
    }
    uVar3 = 0;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_StatusInformation",0x188,
          *(undefined8 *)(puVar2 + 0x38),"sensor","SensorDriver_StatusInformation");
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar3;
}


// ==== FUNC SensorDriver_PowerOn @ 001123c4 (fileoff-ish base 00100000)

bool SensorDriver_PowerOn(long *param_1)

{
  undefined *puVar1;
  int iVar2;
  code *pcVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_PowerOn",0x2b7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_PowerOn");
  if ((*(char *)(*param_1 + 0x186f0) == '\0') ||
     (pcVar3 = *(code **)(*param_1 + 0x18688), pcVar3 == (code *)0x0)) {
    iVar2 = sensor_power_up(param_1[2]);
  }
  else {
    iVar2 = (*pcVar3)();
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_PowerOn",0x2c8,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_PowerOn");
  return iVar2 == 0;
}


// ==== FUNC SensorDriver_PowerOff @ 00112490 (fileoff-ish base 00100000)

bool SensorDriver_PowerOff(long *param_1)

{
  undefined *puVar1;
  int iVar2;
  code *pcVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_PowerOff",0x2d9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_PowerOff");
  if ((*(char *)(*param_1 + 0x186f0) == '\0') ||
     (pcVar3 = *(code **)(*param_1 + 0x18690), pcVar3 == (code *)0x0)) {
    iVar2 = sensor_power_down(param_1[2]);
  }
  else {
    iVar2 = (*pcVar3)();
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_PowerOff",0x2e8,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_PowerOff");
  return iVar2 == 0;
}


// ==== FUNC SensorDriver_PowerSuspend @ 0011255c (fileoff-ish base 00100000)

bool SensorDriver_PowerSuspend(long *param_1)

{
  undefined *puVar1;
  bool bVar2;
  int iVar3;
  code *pcVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_PowerSuspend",0x2f9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_PowerSuspend")
  ;
  if (((*(char *)(*param_1 + 0x186f0) == '\0') ||
      (pcVar4 = *(code **)(*param_1 + 0x18698), pcVar4 == (code *)0x0)) ||
     (iVar3 = (*pcVar4)(), iVar3 == 0)) {
    iVar3 = sensor_power_suspend(param_1[2]);
    bVar2 = iVar3 == 0;
  }
  else {
    bVar2 = false;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_PowerSuspend",0x309,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_PowerSuspend");
  return bVar2;
}


// ==== FUNC SensorDriver_PowerResume @ 00112630 (fileoff-ish base 00100000)

bool SensorDriver_PowerResume(long *param_1)

{
  undefined *puVar1;
  uint uVar2;
  int iVar3;
  code *pcVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_PowerResume",0x31a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_PowerResume");
  uVar2 = sensor_power_resume(param_1[2]);
  if (uVar2 == 0) {
    if ((*(char *)(*param_1 + 0x186f0) == '\0') ||
       (pcVar4 = *(code **)(*param_1 + 100000), pcVar4 == (code *)0x0)) {
      uVar2 = 0;
    }
    else {
      iVar3 = (*pcVar4)();
      uVar2 = (uint)(iVar3 != 0);
    }
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_PowerResume",0x32c,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_PowerResume");
  return uVar2 == 0;
}


// ==== FUNC SensorDriver_DetectDevice @ 00112714 (fileoff-ish base 00100000)

bool SensorDriver_DetectDevice(long *param_1)

{
  undefined1 uVar1;
  undefined2 uVar2;
  ushort uVar3;
  long lVar4;
  undefined *puVar5;
  bool bVar6;
  int iVar7;
  long lVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  undefined8 local_60;
  undefined8 local_58;
  undefined8 local_50;
  long local_48;
  
  puVar5 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar4 = tpidr_el0;
  local_48 = *(long *)(lVar4 + 0x28);
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_DetectDevice",0x33e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_DetectDevice")
  ;
  lVar8 = *param_1;
  if ((*(char *)(lVar8 + 0x186f0) == '\0') || (*(code **)(lVar8 + 0x186a8) == (code *)0x0)) {
    local_60 = 0;
    local_58 = 0;
    local_50 = 0;
    uVar1 = *(undefined1 *)(lVar8 + 0x3114);
    uVar2 = *(undefined2 *)(lVar8 + 0x3124);
    uVar3 = *(ushort *)(lVar8 + 0x3126);
    std_memset(&local_60,0,0x18);
    local_60 = CONCAT62(local_60._2_6_,uVar2);
    local_60 = CONCAT44(*(undefined4 *)(*param_1 + 0x311c),(undefined4)local_60);
    local_58 = CONCAT44(*(undefined4 *)(*param_1 + 0x3120),(undefined4)local_58);
    local_50 = DAT_001025b8;
    uVar10 = (uint)uVar3;
    uVar11 = uVar10;
    ais_log(0,6,"%s:%d %s [%s %s DEBUG] SlaveAddr = 0x%x RegAddr = 0x%x  ModelId = 0x%x\n",
            "SensorDriver_DetectDevice",0x357,*(undefined8 *)(puVar5 + 0x30),"sensor",
            "SensorDriver_DetectDevice",uVar1,uVar2,uVar10);
    if (param_1[1] != 0) {
      uVar9 = (uint)*(ushort *)(param_1[1] + 0x2b8);
      if (uVar9 != 0) {
        CameraPlatform_WaitMicroSeconds(uVar9 * 1000);
      }
    }
    sensor_slave_read_i2c(param_1[2],uVar1,&local_60);
    ais_log(0,3,"%s:%d %s [%s %s ERROR] ReadBack 0x%x, Expected 0x%x\n","SensorDriver_DetectDevice",
            0x361,*(undefined8 *)(puVar5 + 0x18),"sensor","SensorDriver_DetectDevice",
            (ushort)local_58,uVar10,uVar11);
    if ((ushort)local_58 == uVar3) {
      ais_log(0,6,"%s:%d %s [%s %s LOG  ] ModelID = 0x%x Detected\n","SensorDriver_DetectDevice",
              0x366,*(undefined8 *)(puVar5 + 0x30),"sensor","SensorDriver_DetectDevice",
              (ushort)local_58,uVar10,uVar11);
      bVar6 = true;
    }
    else {
      ais_log(0,3,
              "%s:%d %s [%s %s ERROR] Failed to Detect Sensor with Reference ID 0x%x, read back 0x%x\n"
              ,"SensorDriver_DetectDevice",0x36a,*(undefined8 *)(puVar5 + 0x18),"sensor",
              "SensorDriver_DetectDevice",uVar3,(ushort)local_58,uVar11);
      bVar6 = false;
    }
  }
  else {
    iVar7 = (**(code **)(lVar8 + 0x186a8))();
    bVar6 = iVar7 == 0;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- bResult %d\n","SensorDriver_DetectDevice",0x36e,
          *(undefined8 *)(puVar5 + 0x38),"sensor","SensorDriver_DetectDevice",bVar6);
  if (*(long *)(lVar4 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return bVar6;
}


// ==== FUNC SensorDriver_DetectDeviceChannels @ 0011298c (fileoff-ish base 00100000)

bool SensorDriver_DetectDeviceChannels(long *param_1)

{
  bool bVar1;
  int iVar2;
  code *pcVar3;
  
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_DetectDeviceChannels",0x381,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_DetectDeviceChannels");
  if ((*(char *)(*param_1 + 0x186f0) == '\0') ||
     (pcVar3 = *(code **)(*param_1 + 0x186b0), pcVar3 == (code *)0x0)) {
    bVar1 = true;
  }
  else {
    iVar2 = (*pcVar3)();
    bVar1 = iVar2 == 0;
  }
  return bVar1;
}


// ==== FUNC SensorDriver_InitializeRegisters @ 00112a20 (fileoff-ish base 00100000)

bool SensorDriver_InitializeRegisters(long *param_1)

{
  undefined1 uVar1;
  undefined *puVar2;
  bool bVar3;
  int iVar4;
  long lVar5;
  ulong uVar6;
  long lVar7;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_InitializeRegisters",0x3a2,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_InitializeRegisters");
  lVar5 = *param_1;
  if ((*(char *)(lVar5 + 0x186f0) == '\0') || (*(code **)(lVar5 + 0x186b8) == (code *)0x0)) {
    if (*(int *)(lVar5 + 0x3fe8) == 0) {
      bVar3 = true;
    }
    else {
      uVar6 = 0;
      bVar3 = true;
      lVar7 = 0x3eb0;
      uVar1 = *(undefined1 *)(lVar5 + 0x3114);
      do {
        ais_log(0,6,"%s:%d %s [%s %s DEBUG] Array[%d] \n","SensorDriver_InitializeRegisters",0x3b2,
                *(undefined8 *)(puVar2 + 0x30),"sensor","SensorDriver_InitializeRegisters",
                (int)uVar6);
        iVar4 = sensor_slave_write_i2c_setting(param_1,uVar1,*param_1 + lVar7);
        if (iVar4 != 0) {
          bVar3 = false;
        }
        uVar6 = uVar6 + 1;
        lVar7 = lVar7 + 0x18;
      } while (uVar6 < *(uint *)(*param_1 + 0x3fe8));
    }
  }
  else {
    iVar4 = (**(code **)(lVar5 + 0x186b8))();
    bVar3 = iVar4 == 0;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_InitializeRegisters",0x3bb,
          *(undefined8 *)(puVar2 + 0x38),"sensor","SensorDriver_InitializeRegisters");
  return bVar3;
}


// ==== FUNC SensorDriver_SetSensorMode @ 00112ba8 (fileoff-ish base 00100000)

undefined1 SensorDriver_SetSensorMode(long *param_1,uint param_2)

{
  undefined *puVar1;
  undefined1 uVar2;
  int iVar3;
  long lVar4;
  undefined8 uVar5;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_SetSensorMode",0x3cf,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_SetSensorMode"
         );
  ais_log(0,6,"%s:%d %s [%s %s DEBUG] mode = %d\n","SensorDriver_SetSensorMode",0x3d1,
          *(undefined8 *)(puVar1 + 0x30),"sensor","SensorDriver_SetSensorMode",param_2);
  if (param_2 < 0xd) {
    lVar4 = *param_1;
    *(uint *)((long)param_1 + 0x6fb4) = param_2;
    if ((*(char *)(lVar4 + 0x186f0) == '\0') || (*(code **)(lVar4 + 0x186c0) == (code *)0x0)) {
      uVar5 = sensor_slave_write_i2c_setting
                        (param_1,*(undefined2 *)(lVar4 + 0x3114),
                         lVar4 + (ulong)param_2 * 0x18 + 0x3ff0);
      if ((int)uVar5 == 0) {
        ais_log(uVar5,6,"%s:%d %s [%s %s DEBUG] Mode%d done\n","SensorDriver_SetSensorMode",0x3ed,
                *(undefined8 *)(puVar1 + 0x30),"sensor","SensorDriver_SetSensorMode",param_2);
        uVar2 = 0;
      }
      else {
        ais_log(0,3,"%s:%d %s [%s %s ERROR] Mode%d failure\n","SensorDriver_SetSensorMode",0x3f1,
                *(undefined8 *)(puVar1 + 0x18),"sensor","SensorDriver_SetSensorMode",param_2);
        uVar2 = 1;
      }
    }
    else {
      iVar3 = (**(code **)(lVar4 + 0x186c0))(lVar4,0xff,param_2);
      uVar2 = iVar3 != 0;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s [%s %s ERROR] invalid mode %d\n","SensorDriver_SetSensorMode",0x3d5,
            *(undefined8 *)(puVar1 + 0x18),"sensor","SensorDriver_SetSensorMode",param_2);
    uVar2 = 0xe;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- bResult %d\n","SensorDriver_SetSensorMode",0x3f7,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_SetSensorMode",uVar2);
  return uVar2;
}


// ==== FUNC SensorDriver_ConfigResolution @ 00112dac (fileoff-ish base 00100000)

bool SensorDriver_ConfigResolution(long *param_1,undefined4 *param_2)

{
  undefined *puVar1;
  bool bVar2;
  int iVar3;
  long lVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_ConfigResolution",0x473,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_ConfigResolution");
  lVar4 = *param_1;
  if ((*(char *)(lVar4 + 0x186f0) == '\0') || (*(code **)(lVar4 + 0x186d8) == (code *)0x0)) {
    bVar2 = true;
  }
  else {
    iVar3 = (**(code **)(lVar4 + 0x186d8))(lVar4,*param_2,param_2[1]);
    bVar2 = iVar3 != 0;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_ConfigResolution",0x481,
          *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_ConfigResolution");
  return bVar2;
}


// ==== FUNC SensorDriver_QueryField @ 00112e84 (fileoff-ish base 00100000)

undefined8 SensorDriver_QueryField(long *param_1,undefined1 *param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  undefined8 uVar5;
  undefined8 local_48;
  undefined1 local_3c [4];
  long local_38;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_3c[0] = 0;
  local_48 = 0;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_QueryField",0x495,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","SensorDriver_QueryField");
  lVar4 = *param_1;
  if (((*(char *)(lVar4 + 0x186f0) == '\0') || (*(code **)(lVar4 + 0x186e0) == (code *)0x0)) ||
     (iVar3 = (**(code **)(lVar4 + 0x186e0))(lVar4,local_3c,&local_48), iVar3 != 0)) {
    uVar5 = 1;
  }
  else {
    uVar5 = 0;
    *param_2 = local_3c[0];
    *(undefined8 *)(param_2 + 8) = local_48;
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_QueryField",0x4a4,
          *(undefined8 *)(puVar2 + 0x38),"sensor","SensorDriver_QueryField");
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


// ==== FUNC SensorDriver_ConfigParam @ 00112fa0 (fileoff-ish base 00100000)

void SensorDriver_ConfigParam(long *param_1,float *param_2)

{
  long lVar1;
  undefined *puVar2;
  undefined8 uVar3;
  long lVar4;
  char *pcVar5;
  char *pcVar6;
  undefined8 uVar7;
  code *pcVar8;
  float fVar9;
  float fVar10;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  float local_50;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  uVar3 = 1;
  if ((param_1 == (long *)0x0) || (param_2 == (float *)0x0)) goto code_r0x00113204;
  uVar3 = 0;
  switch(param_2[0x20]) {
  case 7.00649e-45:
    lVar4 = *param_1;
    if (((*(char *)(lVar4 + 0x186f0) == '\0') ||
        (pcVar8 = *(code **)(lVar4 + 0x186e8), pcVar8 == (code *)0x0)) ||
       ((*(byte *)(lVar4 + 0x46dc) >> 1 & 1) == 0)) {
LAB_001131c4:
      pcVar5 = "%s:%d %s [%s %s ERROR] Color param not supported\n";
      pcVar6 = "SensorDriver_ConfigColorParam";
      uVar3 = 0x512;
LAB_001131f0:
      uVar7 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18);
LAB_001131f4:
      ais_log(0,3,pcVar5,pcVar6,uVar3,uVar7,"sensor",pcVar6);
      uVar3 = 0x14;
      goto code_r0x00113204;
    }
    fVar9 = param_2[1];
    uVar3 = 5;
    break;
  case 8.40779e-45:
    lVar4 = *param_1;
    if (((*(char *)(lVar4 + 0x186f0) == '\0') ||
        (pcVar8 = *(code **)(lVar4 + 0x186e8), pcVar8 == (code *)0x0)) ||
       ((*(byte *)(lVar4 + 0x46dc) >> 1 & 1) == 0)) goto LAB_001131c4;
    fVar9 = param_2[1];
    uVar3 = 6;
    break;
  default:
    goto code_r0x00113204;
  case 2.38221e-44:
    local_50 = 0.0;
    uStack_68 = 0;
    local_70 = 0;
    uStack_58 = 0;
    uStack_60 = 0;
    std_memset(&local_70,0,0x24);
    puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
    local_50 = param_2[5];
    if (local_50 == 1.4013e-45) {
      fVar9 = *param_2;
      fVar10 = param_2[2];
      ais_log((double)fVar9,(double)fVar10,0,5,"%s:%d %s [%s ] Manual exposure gain=%f, time=%f\n",
              "SensorDriver_ConfigExposure",0x4c6,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28),"sensor");
      lVar4 = *param_1;
      if ((*(code **)(lVar4 + 0x4698) != (code *)0x0) && ((*(byte *)(lVar4 + 0x46dc) & 1) != 0)) {
        (**(code **)(lVar4 + 0x4698))(fVar9,fVar10,lVar4,param_2[1],&local_70);
        goto LAB_00113298;
      }
      uVar7 = *(undefined8 *)(puVar2 + 0x18);
      pcVar5 = "%s:%d %s [%s %s ERROR] Manual exposure calculation not supported\n";
      pcVar6 = "SensorDriver_ConfigExposure";
      uVar3 = 0x4d4;
      goto LAB_001131f4;
    }
LAB_00113298:
    lVar4 = *param_1;
    if (((*(char *)(lVar4 + 0x186f0) == '\0') || (*(code **)(lVar4 + 0x186e8) == (code *)0x0)) ||
       ((*(byte *)(lVar4 + 0x46dc) & 1) == 0)) {
      pcVar5 = "%s:%d %s [%s %s ERROR] Exposure control not supported\n";
      pcVar6 = "SensorDriver_ConfigExposure";
      uVar3 = 0x4e9;
      goto LAB_001131f0;
    }
    uVar3 = (**(code **)(lVar4 + 0x186e8))(lVar4,param_2[0x20],param_2[4],&local_70);
    if ((int)uVar3 == 0) goto code_r0x00113204;
    pcVar5 = "%s:%d %s [%s %s ERROR] Failed to set exposure configuration\n";
    pcVar6 = "SensorDriver_ConfigExposure";
    uVar3 = 0x4e3;
    goto LAB_00113270;
  case 2.52234e-44:
    lVar4 = *param_1;
    if (((*(char *)(lVar4 + 0x186f0) == '\0') ||
        (pcVar8 = *(code **)(lVar4 + 0x186e8), pcVar8 == (code *)0x0)) ||
       ((*(byte *)(lVar4 + 0x46dc) >> 1 & 1) == 0)) goto LAB_001131c4;
    fVar9 = param_2[1];
    uVar3 = 0x12;
    break;
  case 2.66247e-44:
    lVar4 = *param_1;
    if (((*(char *)(lVar4 + 0x186f0) == '\0') ||
        (pcVar8 = *(code **)(lVar4 + 0x186e8), pcVar8 == (code *)0x0)) ||
       ((*(byte *)(lVar4 + 0x46dc) >> 1 & 1) == 0)) goto LAB_001131c4;
    fVar9 = param_2[1];
    uVar3 = 0x13;
  }
  uVar3 = (*pcVar8)(lVar4,uVar3,fVar9,param_2);
  if ((int)uVar3 != 0) {
    pcVar5 = "%s:%d %s [%s %s ERROR] Failed to set color param\n";
    pcVar6 = "SensorDriver_ConfigColorParam";
    uVar3 = 0x50c;
LAB_00113270:
    ais_log(0,3,pcVar5,pcVar6,uVar3,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),"sensor",
            pcVar6);
    uVar3 = 1;
  }
code_r0x00113204:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC SensorDriver_Interface_UnInitialize @ 00113344 (fileoff-ish base 00100000)

bool SensorDriver_Interface_UnInitialize(undefined8 *param_1)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","SensorDriver_Interface_UnInitialize",0x889,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "SensorDriver_Interface_UnInitialize");
  if (param_1 != (undefined8 *)0x0) {
    *param_1 = 0;
    SensorPlatformDeinit(param_1[2]);
    std_memset(param_1,0,0xbbc8);
    ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","SensorDriver_Interface_UnInitialize",0x895,
            *(undefined8 *)(puVar1 + 0x38),"sensor","SensorDriver_Interface_UnInitialize");
  }
  return param_1 != (undefined8 *)0x0;
}


// ==== FUNC SensorPlatformInit @ 001133fc (fileoff-ish base 00100000)

long * SensorPlatformInit(long param_1)

{
  int *piVar1;
  undefined2 uVar2;
  short sVar3;
  short sVar4;
  long lVar5;
  bool bVar6;
  undefined *puVar7;
  int iVar8;
  uint uVar9;
  long *plVar10;
  long lVar11;
  long lVar12;
  undefined4 *puVar13;
  undefined4 uVar14;
  undefined2 *puVar15;
  undefined8 uVar16;
  long lVar17;
  undefined8 *puVar18;
  long lVar19;
  ulong uVar20;
  undefined8 local_150;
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
  long local_80;
  long local_70;
  
  lVar5 = tpidr_el0;
  local_70 = *(long *)(lVar5 + 0x28);
  uVar14 = *(undefined4 *)(param_1 + 0x3110);
  plVar10 = (long *)CameraAllocate(0xc,0x1a0);
  puVar7 = PTR_AIS_LOG_LVL_STR_001162a8;
  if (plVar10 == (long *)0x0) {
    ais_log(0,3,"%s:%d %s sensor %d failed to allocate sensorplatform context\n",
            "SensorPlatformInit",0x19c,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),uVar14);
    ais_log(0,3,"%s:%d %s %s:%d INIT faile ,release !\n","SensorPlatformInit",0x20f,
            *(undefined8 *)(puVar7 + 0x18),"SensorPlatformInit",0x20f);
    plVar10 = (long *)0x0;
    uVar16 = 2;
    goto LAB_00113880;
  }
  iVar8 = CameraPlatform_GetCsidCore(uVar14);
  ais_log(0,5,"%s:%d %s SensorPlatform init camera_id %d csidCoreIdx %i\n","SensorPlatformInit",
          0x17c,*(undefined8 *)(puVar7 + 0x28),uVar14,iVar8);
  if (iVar8 < 0) {
    ais_log(0,3,"%s:%d %s camera_id %d invalid csidCoreIdx %i\n","SensorPlatformInit",0x180,
            *(undefined8 *)(puVar7 + 0x18),uVar14,iVar8);
LAB_00113840:
    ais_log(0,3,"%s:%d %s %s:%d INIT faile ,release !\n","SensorPlatformInit",0x20f,
            *(undefined8 *)(puVar7 + 0x18),"SensorPlatformInit",0x20f);
    uVar16 = 1;
  }
  else {
    lVar11 = CameraPlatformGetDevPath(4,iVar8);
    plVar10[1] = 0;
    *plVar10 = 0;
    plVar10[3] = 0;
    plVar10[2] = 0;
    plVar10[5] = 0;
    plVar10[4] = 0;
    plVar10[7] = 0;
    plVar10[6] = 0;
    plVar10[9] = 0;
    plVar10[8] = 0;
    plVar10[0xb] = 0;
    plVar10[10] = 0;
    plVar10[0xd] = 0;
    plVar10[0xc] = 0;
    plVar10[0xf] = 0;
    plVar10[0xe] = 0;
    plVar10[0x11] = 0;
    plVar10[0x10] = 0;
    plVar10[0x13] = 0;
    plVar10[0x12] = 0;
    plVar10[0x15] = 0;
    plVar10[0x14] = 0;
    plVar10[0x17] = 0;
    plVar10[0x16] = 0;
    plVar10[0x19] = 0;
    plVar10[0x18] = 0;
    plVar10[0x1b] = 0;
    plVar10[0x1a] = 0;
    plVar10[0x1d] = 0;
    plVar10[0x1c] = 0;
    plVar10[0x1f] = 0;
    plVar10[0x1e] = 0;
    plVar10[0x21] = 0;
    plVar10[0x20] = 0;
    plVar10[0x23] = 0;
    plVar10[0x22] = 0;
    plVar10[0x25] = 0;
    plVar10[0x24] = 0;
    plVar10[0x27] = 0;
    plVar10[0x26] = 0;
    plVar10[0x29] = 0;
    plVar10[0x28] = 0;
    plVar10[0x2b] = 0;
    plVar10[0x2a] = 0;
    plVar10[0x2d] = 0;
    plVar10[0x2c] = 0;
    plVar10[0x2f] = 0;
    plVar10[0x2e] = 0;
    plVar10[0x31] = 0;
    plVar10[0x30] = 0;
    plVar10[0x33] = 0;
    plVar10[0x32] = 0;
    *(undefined4 *)(plVar10 + 0x2e) = uVar14;
    *plVar10 = param_1;
    if (lVar11 == 0) {
      ais_log(0,3,"%s:%d %s sensor %d subdev not available\n","SensorPlatformInit",0x195,
              *(undefined8 *)(puVar7 + 0x18),uVar14);
      goto LAB_00113840;
    }
    iVar8 = __open_2(lVar11,0x802);
    *(int *)(plVar10 + 1) = iVar8;
    if (iVar8 < 1) {
      ais_log(0,3,"%s:%d %s cannot open \'%s\'\n","SensorPlatformInit",399,
              *(undefined8 *)(puVar7 + 0x18),lVar11);
      goto LAB_00113840;
    }
    piVar1 = (int *)(param_1 + 0x186f8);
    lVar11 = param_1 + 0x30f0;
    ais_log(0,3,"%s:%d %s SensorPlatformInit result =  %d\n","SensorPlatformInit",0x1a3,
            *(undefined8 *)(puVar7 + 0x18),0);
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
    local_150 = 0;
    lVar12 = CameraAllocate(0,0xac8);
    plVar10[0x2f] = lVar12;
    lVar12 = CameraAllocate(0,(uint)*(ushort *)(param_1 + 0x3250) * 0x68);
    plVar10[0x30] = lVar12;
    lVar12 = CameraAllocate(0,(uint)*(ushort *)(param_1 + 0x3378) * 0x68);
    lVar17 = plVar10[0x2f];
    plVar10[0x31] = lVar12;
    if (((lVar17 == 0) || (lVar19 = plVar10[0x30], lVar19 == 0)) || (lVar12 == 0)) {
      ais_log(0,3,"%s:%d %s failed to malloc structs for %s\n","SensorPlatformInit",0x1b5,
              *(undefined8 *)(puVar7 + 0x18),lVar11);
      bVar6 = false;
      uVar16 = 2;
      if (*piVar1 != 0) goto LAB_00113ac0;
LAB_00113b04:
      if (bVar6) {
LAB_00113b08:
        uVar16 = 0;
        goto LAB_00113880;
      }
    }
    else {
      __strlcpy_chk(lVar17,lVar11,0x20,0x20);
      uVar9 = CameraPlatform_GetCsidCore(*(undefined4 *)(param_1 + 0x3110));
      if (uVar9 < 4) {
        *(uint *)(lVar17 + 0xa0) = uVar9;
        uVar9 = *(uint *)(param_1 + 0x3118);
        if (3 < uVar9) {
          ais_log(0,3,"%s:%d %s Invalid i2c_freq_mode = %d\n","sensor_sdk_util_get_i2c_freq_mode",
                  0x114,*(undefined8 *)(puVar7 + 0x18));
          uVar9 = 4;
        }
        *(uint *)(lVar17 + 0xa8) = uVar9;
        *(undefined2 *)(lVar17 + 0xa4) = *(undefined2 *)(param_1 + 0x3114);
        iVar8 = *(int *)(param_1 + 0x311c);
        if (2 < iVar8 - 1U) {
          ais_log(0,5,"%s:%d %s Invalid addr_type = %d\n","sensor_sdk_util_get_kernel_i2c_addr_type"
                  ,0x7c,*(undefined8 *)(puVar7 + 0x28));
          iVar8 = 5;
        }
        *(int *)(lVar17 + 0xac) = iVar8;
        *(undefined2 *)(lVar17 + 0xb0) = *(undefined2 *)(param_1 + 0x3124);
        *(undefined2 *)(lVar17 + 0xb2) = *(undefined2 *)(param_1 + 0x3126);
        uVar2 = *(undefined2 *)(param_1 + 0x3128);
        *(long *)(lVar17 + 0x5b0) = lVar19;
        *(undefined2 *)(lVar17 + 0xb4) = uVar2;
        sVar3 = *(short *)(param_1 + 0x3250);
        *(long *)(lVar17 + 0xaa0) = lVar12;
        *(short *)(lVar17 + 0x5b8) = sVar3;
        sVar4 = *(short *)(param_1 + 0x3378);
        *(short *)(lVar17 + 0xaa8) = sVar4;
        if (sVar3 != 0) {
          puVar18 = (undefined8 *)(lVar19 + 8);
          uVar20 = 0;
          puVar15 = (undefined2 *)(param_1 + 0x3140);
          do {
            uVar9 = *(uint *)(puVar15 + -8);
            if ((uVar9 < 5) && ((0x17U >> (ulong)(uVar9 & 0x1f) & 1) != 0)) {
              uVar14 = *(undefined4 *)(&DAT_00106014 + (long)(int)uVar9 * 4);
            }
            else {
              ais_log(0,3,"%s:%d %s Invalid seq_type = %d\n",
                      "sensor_sdk_util_get_kernel_power_seq_type",0xa6,
                      *(undefined8 *)(puVar7 + 0x18));
              uVar14 = 0xffffffff;
            }
            *(undefined4 *)(puVar18 + -1) = uVar14;
            uVar20 = uVar20 + 1;
            *(undefined2 *)((long)puVar18 + -4) = puVar15[-6];
            *puVar18 = *(undefined8 *)(puVar15 + -4);
            *(undefined2 *)(puVar18 + 1) = *puVar15;
            puVar18 = puVar18 + 0xd;
            puVar15 = puVar15 + 0xc;
          } while (uVar20 < *(ushort *)(lVar17 + 0x5b8));
          sVar4 = *(short *)(lVar17 + 0xaa8);
        }
        if (sVar4 != 0) {
          uVar20 = 0;
          puVar18 = (undefined8 *)(lVar12 + 8);
          puVar15 = (undefined2 *)(param_1 + 0x3268);
          do {
            uVar9 = *(uint *)(puVar15 + -8);
            if ((uVar9 < 5) && ((0x17U >> (ulong)(uVar9 & 0x1f) & 1) != 0)) {
              uVar14 = *(undefined4 *)(&DAT_00106014 + (long)(int)uVar9 * 4);
            }
            else {
              ais_log(0,3,"%s:%d %s Invalid seq_type = %d\n",
                      "sensor_sdk_util_get_kernel_power_seq_type",0xa6,
                      *(undefined8 *)(puVar7 + 0x18));
              uVar14 = 0xffffffff;
            }
            *(undefined4 *)(puVar18 + -1) = uVar14;
            uVar20 = uVar20 + 1;
            *(undefined2 *)((long)puVar18 + -4) = puVar15[-6];
            *puVar18 = *(undefined8 *)(puVar15 + -4);
            *(undefined2 *)(puVar18 + 1) = *puVar15;
            puVar18 = puVar18 + 0xd;
            puVar15 = puVar15 + 0xc;
          } while (uVar20 < *(ushort *)(lVar17 + 0xaa8));
        }
        *(undefined1 *)(lVar17 + 0xab0) = *(undefined1 *)(param_1 + 0x3380);
      }
      else {
        ais_log(0,3,"%s:%d %s Invalid camera_id = %d\n","translate_sensor_slave_info",0x136,
                *(undefined8 *)(puVar7 + 0x18),*(undefined4 *)(param_1 + 0x3110));
      }
      *(uint *)(plVar10[0x2f] + 0xac0) = (uint)(*(int *)(param_1 + 0x3388) != 0);
      if (*piVar1 == 0) {
LAB_00113a54:
        uVar16 = 0;
        bVar6 = true;
        iVar8 = *piVar1;
      }
      else {
        ais_log(0,3,"%s:%d %s madayi222 %s probe = %d, %d\n","SensorPlatformInit",0x1c8,
                *(undefined8 *)(puVar7 + 0x18),"SensorPlatformInit",*piVar1,
                *(undefined4 *)(param_1 + 0x3120));
        local_80 = plVar10[0x2f];
        uStack_148 = 0;
        local_150 = 0;
        uStack_138 = 0;
        local_140 = 0;
        uStack_128 = 0;
        local_130 = 0;
        uStack_118 = 0;
        local_120 = 0;
        uStack_108 = 0;
        local_110 = 0;
        uStack_f8 = 0;
        local_100 = 0;
        uStack_e8 = 0;
        local_f0 = 0;
        uStack_d8 = 0;
        local_e0 = 0;
        uStack_c8 = 0;
        local_d0 = 0;
        uStack_b8 = 0;
        local_c0 = 0;
        uStack_a8 = 0;
        local_b0 = 0;
        uStack_98 = 0;
        local_a0 = 0;
        uStack_88 = 0;
        local_90 = 0;
        iVar8 = ioctl((int)plVar10[1],0xc0d856ca,&local_150);
        if (-1 < iVar8) goto LAB_00113a54;
        uVar16 = *(undefined8 *)(puVar7 + 0x18);
        puVar13 = (undefined4 *)__errno();
        ais_log(0,3,"%s:%d %s [%s] CFG_SINIT_PROBE [0x%x] failed %d, errno = %d\n",
                "SensorPlatformInit",0x1d0,uVar16,lVar11,0xc0d856ca,iVar8,*puVar13);
        bVar6 = false;
        uVar16 = 1;
        iVar8 = *piVar1;
      }
      if (iVar8 == 0) goto LAB_00113b04;
LAB_00113ac0:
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
      local_150 = 1;
      iVar8 = ioctl((int)plVar10[1],0xc0d856ca,&local_150);
      if (-1 < iVar8) goto LAB_00113b04;
      ais_log(0,3,"%s:%d %s [%s] CFG_SINIT_PROBE_DONE [0x%x] failed %d\n","SensorPlatformInit",0x1fb
              ,*(undefined8 *)(puVar7 + 0x18),lVar11,0xc0d856ca,iVar8);
      if (bVar6) goto LAB_00113b08;
    }
    ais_log(0,3,"%s:%d %s %s:%d INIT faile ,release !\n","SensorPlatformInit",0x201,
            *(undefined8 *)(puVar7 + 0x18),"SensorPlatformInit",0x201);
    if (plVar10[0x2f] != 0) {
      CameraFree(0);
    }
    if (plVar10[0x30] != 0) {
      CameraFree(0);
    }
    if (plVar10[0x31] != 0) {
      CameraFree(0);
    }
    ais_log(0,3,"%s:%d %s %s:%d INIT faile ,release !\n","SensorPlatformInit",0x20f,
            *(undefined8 *)(puVar7 + 0x18),"SensorPlatformInit",0x20f);
  }
  CameraFree(0xc,plVar10);
  plVar10 = (long *)0x0;
LAB_00113880:
  ais_log(0,3,"%s:%d %s SensorPlatformInit end result =  %d\n","SensorPlatformInit",0x216,
          *(undefined8 *)(puVar7 + 0x18),uVar16);
  if (*(long *)(lVar5 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return plVar10;
}


// ==== FUNC SensorPlatformDeinit @ 00113bdc (fileoff-ish base 00100000)

void SensorPlatformDeinit(long param_1)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  if (param_1 == 0) {
    return;
  }
  if (*(long *)(param_1 + 400) == 0) {
    ais_log(0,3,"%s:%d %s Sensor Platform %d: IST processing thread handle is null.\n",
            "sensor_stop_event_thread",0x22d,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18),
            *(undefined4 *)(param_1 + 0xc));
    ais_log(0,3,"%s:%d %s Sensor Platform Failed to stop event Thread for %d.\n",
            "SensorPlatformDeinit",0x243,*(undefined8 *)(puVar1 + 0x18),
            *(undefined4 *)(param_1 + 0xc));
  }
  else {
    *(undefined1 *)(param_1 + 0x198) = 1;
    CameraReleaseThread();
    *(undefined8 *)(param_1 + 400) = 0;
  }
  close(*(int *)(param_1 + 8));
  if (*(long *)(param_1 + 0x178) != 0) {
    CameraFree(0);
  }
  if (*(long *)(param_1 + 0x180) != 0) {
    CameraFree(0);
  }
  if (*(long *)(param_1 + 0x188) != 0) {
    CameraFree(0);
  }
  CameraFree(0xc,param_1);
  return;
}


// ==== FUNC sensor_setup_gpio_interrupt @ 00113cbc (fileoff-ish base 00100000)

int sensor_setup_gpio_interrupt(long param_1,size_t param_2,char *param_3,undefined8 param_4)

{
  uint uVar1;
  int iVar2;
  char *pcVar3;
  long lVar4;
  long lVar5;
  
  pcVar3 = (char *)(param_1 + 0x28);
  if (*pcVar3 == '\0') {
    lVar5 = 0;
  }
  else {
    pcVar3 = (char *)(param_1 + 0x98);
    if (*pcVar3 == '\0') {
      lVar5 = 1;
    }
    else {
      if (*(char *)(param_1 + 0x108) != '\0') {
        return 1;
      }
      pcVar3 = (char *)(param_1 + 0x108);
      lVar5 = 2;
    }
  }
  uVar1 = *(uint *)(param_1 + 0xc);
  lVar4 = param_1 + 0x20 + lVar5 * 0x70;
  *pcVar3 = '\x01';
  *(undefined8 *)(lVar4 + 0x60) = param_4;
  *(long *)(lVar4 + 0x68) = param_1;
  *(char **)(lVar4 + 0x58) = param_3;
  snprintf((char *)(lVar4 + 0x18),param_2,param_3,param_4,(ulong)uVar1);
  iVar2 = CameraCreateThread(0,0,sensor_platform_intr_poll_thread,lVar4,0,(char *)(lVar4 + 0x18),
                             lVar4 + 0x10);
  CameraSetThreadPriority(*(undefined8 *)(lVar4 + 0x10),3);
  if (iVar2 != 0) {
    *(undefined1 *)(param_1 + 0x20 + lVar5 * 0x70 + 8) = 0;
  }
  return iVar2;
}


// ==== FUNC sensor_platform_intr_poll_thread @ 00113da0 (fileoff-ish base 00100000)

void sensor_platform_intr_poll_thread(long param_1)

{
  char cVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  undefined8 uVar5;
  long lVar6;
  pollfd local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  local_60.fd = 0;
  local_60.events = 0;
  local_60.revents = 0;
  if ((param_1 == 0) || (lVar6 = *(long *)(param_1 + 0x68), lVar6 == 0)) {
    ais_log(0,3,"%s:%d %s sensor event thread has NULL context\n","sensor_platform_intr_poll_thread"
            ,0x2a4,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x18));
    uVar5 = 0xffffffff;
  }
  else {
    *(undefined8 *)(lVar6 + 400) = *(undefined8 *)(param_1 + 0x10);
    *(undefined1 *)(lVar6 + 0x198) = 0;
    ais_log(0,3,"%s:%d %s %s: I\'m running for instance ...\n","sensor_platform_intr_poll_thread",
            0x2aa,*(undefined8 *)(puVar3 + 0x18),"sensor_platform_intr_poll_thread");
    local_60.fd = *(int *)(lVar6 + 8);
    cVar1 = *(char *)(lVar6 + 0x198);
    while (cVar1 == '\0') {
      local_60.events = 0x43;
      iVar4 = poll(&local_60,1,-1);
      if (iVar4 < 1) {
        ais_log(0,3,"%s:%d %s %s: poll failed %d\n","sensor_platform_intr_poll_thread",0x2b3,
                *(undefined8 *)(puVar3 + 0x18),"sensor_platform_intr_poll_thread",iVar4);
      }
      cVar1 = *(char *)(lVar6 + 0x198);
    }
    *(undefined1 *)(param_1 + 8) = 0;
    ais_log(0,6,"%s:%d %s Sensor Platform %d Event thread is exiting...\n",
            "sensor_platform_intr_poll_thread",0x2ba,*(undefined8 *)(puVar3 + 0x30),
            *(undefined4 *)(lVar6 + 0xc));
    uVar5 = 0;
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar5);
  }
  return;
}


// ==== FUNC snprintf @ 00113f28 (fileoff-ish base 00100000)

/* snprintf(char*, unsigned long pass_object_size1, char const*, ...) */

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  long lVar1;
  int iVar2;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 local_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = &local_90;
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  local_88 = in_x5;
  uStack_80 = in_x6;
  local_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(__s,0x40,"sensor_platform_intr_poll_thread_%d",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC sensor_power_up @ 00113fd4 (fileoff-ish base 00100000)

undefined8 sensor_power_up(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  int *piVar4;
  char *pcVar5;
  undefined8 uVar6;
  undefined4 uVar7;
  undefined8 local_f0;
  undefined8 uStack_e8;
  undefined8 uStack_e0;
  undefined8 uStack_d8;
  undefined8 local_d0;
  undefined8 uStack_c8;
  undefined8 uStack_c0;
  undefined8 uStack_b8;
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  long local_38;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_a8 = 0;
  local_b0 = 0;
  uStack_98 = 0;
  uStack_a0 = 0;
  uStack_c8 = 0;
  local_d0 = 0;
  uStack_b8 = 0;
  uStack_c0 = 0;
  uStack_e8 = 0;
  local_f0 = 0;
  uStack_d8 = 0;
  uStack_e0 = 0;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","sensor_power_up",0x309,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","sensor_power_up");
  uVar7 = *(undefined4 *)(param_1 + 8);
  local_f0 = CONCAT44(local_f0._4_4_,5);
  ais_log(0,3,"%s:%d %s %s:%d, VIDIOC_MSM_SENSOR_CFG sensor fd = %d\n","sensor_power_up",0x30c,
          *(undefined8 *)(puVar2 + 0x18),"sensor_power_up",0x30c,uVar7);
  iVar3 = ioctl(*(int *)(param_1 + 8),0xc0b856c1,&local_f0);
  if (iVar3 < 0) {
    uVar6 = *(undefined8 *)(puVar2 + 0x18);
    piVar4 = (int *)__errno();
    pcVar5 = strerror(*piVar4);
    ais_log(0,3,"%s:%d %s VIDIOC_MSM_SENSOR_CFG power_up failed with %s:%d\n","sensor_power_up",
            0x30f,uVar6,pcVar5,*piVar4,uVar7);
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","sensor_power_up",0x313,*(undefined8 *)(puVar2 + 0x38),
          "sensor","sensor_power_up",uVar7);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC sensor_power_down @ 00114148 (fileoff-ish base 00100000)

undefined8 sensor_power_down(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 local_f0;
  undefined8 uStack_e8;
  undefined8 uStack_e0;
  undefined8 uStack_d8;
  undefined8 local_d0;
  undefined8 uStack_c8;
  undefined8 uStack_c0;
  undefined8 uStack_b8;
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  long local_38;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_a8 = 0;
  local_b0 = 0;
  uStack_98 = 0;
  uStack_a0 = 0;
  uStack_c8 = 0;
  local_d0 = 0;
  uStack_b8 = 0;
  uStack_c0 = 0;
  uStack_e8 = 0;
  local_f0 = 0;
  uStack_d8 = 0;
  uStack_e0 = 0;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","sensor_power_down",0x322,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","sensor_power_down");
  local_f0 = CONCAT44(local_f0._4_4_,6);
  iVar3 = ioctl(*(int *)(param_1 + 8),0xc0b856c1,&local_f0);
  if (iVar3 < 0) {
    ais_log(0,3,"%s:%d %s failed\n","sensor_power_down",0x327,*(undefined8 *)(puVar2 + 0x18));
  }
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","sensor_power_down",0x32b,
          *(undefined8 *)(puVar2 + 0x38),"sensor","sensor_power_down");
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC sensor_execute_power_setting @ 0011426c (fileoff-ish base 00100000)

undefined8 sensor_execute_power_setting(void)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","sensor_execute_power_setting",0x33b,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor",
          "sensor_execute_power_setting");
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","sensor_execute_power_setting",0x33d,
          *(undefined8 *)(puVar1 + 0x38),"sensor","sensor_execute_power_setting");
  return 0;
}


// ==== FUNC sensor_slave_write_i2c_setting @ 00114300 (fileoff-ish base 00100000)

void sensor_slave_write_i2c_setting(long param_1,undefined2 param_2,long *param_3)

{
  ushort uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  int *piVar5;
  char *pcVar6;
  int iVar7;
  undefined8 uVar8;
  ulong uVar9;
  long lVar10;
  undefined2 *puVar11;
  long local_130;
  undefined8 local_128;
  undefined8 local_120;
  undefined8 local_118;
  undefined8 local_110;
  long *plStack_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 uStack_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  undefined8 uStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  iVar4 = *(int *)((long)param_3 + 0xc);
  local_60 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  lVar10 = *param_3;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  uStack_90 = 0;
  uVar1 = *(ushort *)(param_3 + 1);
  uVar9 = (ulong)uVar1;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  uStack_d8 = 0;
  local_e0 = 0;
  uStack_c8 = 0;
  uStack_d0 = 0;
  uStack_f8 = 0;
  local_100 = 0;
  uStack_e8 = 0;
  uStack_f0 = 0;
  plStack_108 = (long *)0x0;
  local_110 = 0;
  local_120 = 0;
  local_118 = 0;
  local_128 = (ulong)uVar1;
  local_130 = lVar10;
  if (2 < iVar4 - 1U) {
    ais_log(0,5,"%s:%d %s Invalid addr_type = %d\n","sensor_sdk_util_get_kernel_i2c_addr_type",0x7c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28));
    iVar4 = 5;
  }
  iVar7 = (int)param_3[2];
  local_128 = CONCAT44(iVar4,(undefined4)local_128);
  if (2 < iVar7 - 1U) {
    ais_log(0,5,"%s:%d %s Invalid data_type = %d\n","sensor_sdk_util_get_kernel_i2c_data_type",0x8f,
            *(undefined8 *)(puVar3 + 0x28),iVar7);
    iVar7 = 9;
  }
  local_120._0_6_ = CONCAT24(*(undefined2 *)((long)param_3 + 0x14),iVar7);
  local_118 = CONCAT62(local_118._2_6_,param_2);
  ais_log(0,5,"%s:%d %s slave %x reg array size %d\n","sensor_slave_write_i2c_setting",0x377,
          *(undefined8 *)(puVar3 + 0x28),param_2,uVar1);
  if (uVar1 != 0) {
    puVar11 = (undefined2 *)(lVar10 + 2);
    do {
      ais_log(0,7,"%s:%d %s addr %x data %x delay = %d\n","sensor_slave_write_i2c_setting",0x37d,
              *(undefined8 *)(puVar3 + 0x38),puVar11[-1],*puVar11,*(undefined4 *)(puVar11 + 1));
      puVar11 = puVar11 + 4;
      uVar9 = uVar9 - 1;
    } while (uVar9 != 0);
  }
  plStack_108 = &local_130;
  local_110 = CONCAT44(local_110._4_4_,3);
  iVar4 = ioctl(*(int *)(param_1 + 8),0xc0b856c1,&local_110);
  if (iVar4 < 0) {
    uVar8 = *(undefined8 *)(puVar3 + 0x18);
    piVar5 = (int *)__errno();
    pcVar6 = strerror(*piVar5);
    ais_log(0,3,"%s:%d %s VIDIOC_MSM_SENSOR_CFG slave_write_i2c failed with %s(%d)\n",
            "sensor_slave_write_i2c_setting",0x385,uVar8,pcVar6,*piVar5);
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar4 < 0);
  }
  return;
}


// ==== FUNC sensor_slave_read_i2c @ 00114520 (fileoff-ish base 00100000)

void sensor_slave_read_i2c(long param_1,undefined2 param_2,undefined2 *param_3)

{
  undefined2 uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  int *piVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined2 local_120;
  undefined2 local_11e;
  int local_11c;
  int local_118;
  uint local_114;
  undefined8 local_110;
  undefined2 *puStack_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 uStack_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  undefined8 uStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  local_11c = *(int *)(param_3 + 2);
  local_60 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uVar1 = *param_3;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  uStack_90 = 0;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  uStack_d8 = 0;
  local_e0 = 0;
  uStack_c8 = 0;
  uStack_d0 = 0;
  uStack_f8 = 0;
  local_100 = 0;
  uStack_e8 = 0;
  uStack_f0 = 0;
  puStack_108 = (undefined2 *)0x0;
  local_110 = 0;
  local_114 = 0;
  local_11e = uVar1;
  if (2 < local_11c - 1U) {
    ais_log(0,5,"%s:%d %s Invalid addr_type = %d\n","sensor_sdk_util_get_kernel_i2c_addr_type",0x7c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28));
    local_11c = 5;
  }
  local_118 = *(int *)(param_3 + 6);
  if (2 < local_118 - 1U) {
    ais_log(0,5,"%s:%d %s Invalid data_type = %d\n","sensor_sdk_util_get_kernel_i2c_data_type",0x8f,
            *(undefined8 *)(puVar3 + 0x28),local_118);
    local_118 = 9;
  }
  local_120 = param_2;
  ais_log(0,7,"%s:%d %s read (%x) addr %x\n","sensor_slave_read_i2c",0x39d,
          *(undefined8 *)(puVar3 + 0x38),param_2,uVar1);
  puStack_108 = &local_120;
  local_110 = CONCAT44(local_110._4_4_,1);
  iVar4 = ioctl(*(int *)(param_1 + 8),0xc0b856c1,&local_110);
  if (iVar4 < 0) {
    uVar7 = *(undefined8 *)(puVar3 + 0x18);
    piVar5 = (int *)__errno();
    pcVar6 = strerror(*piVar5);
    ais_log(0,3,"%s:%d %s VIDIOC_MSM_SENSOR_CFG  slave_read_i2c failed with %s(%d)\n",
            "sensor_slave_read_i2c",0x3a3,uVar7,pcVar6,*piVar5);
  }
  else {
    param_3[4] = (undefined2)local_114;
    ais_log(0,7,"%s:%d %s read (%x) addr %x data %x\n","sensor_slave_read_i2c",0x3a9,
            *(undefined8 *)(puVar3 + 0x38),local_120,local_11e,local_114 & 0xffff);
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar4 < 0);
  }
  return;
}


// ==== FUNC sensor_write_i2c_setting @ 00114718 (fileoff-ish base 00100000)

void sensor_write_i2c_setting(long param_1,long *param_2)

{
  ushort uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  int iVar5;
  ulong uVar6;
  long lVar7;
  undefined2 *puVar8;
  long local_128;
  undefined8 local_120;
  undefined8 local_118;
  undefined8 local_110;
  long *plStack_108;
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 uStack_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  undefined8 uStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_001162a8;
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  iVar4 = *(int *)((long)param_2 + 0xc);
  local_60 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  lVar7 = *param_2;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  uStack_90 = 0;
  uVar1 = *(ushort *)(param_2 + 1);
  uVar6 = (ulong)uVar1;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  uStack_d8 = 0;
  local_e0 = 0;
  uStack_c8 = 0;
  uStack_d0 = 0;
  uStack_f8 = 0;
  local_100 = 0;
  uStack_e8 = 0;
  uStack_f0 = 0;
  plStack_108 = (long *)0x0;
  local_110 = 0;
  local_118 = 0;
  local_120 = (ulong)uVar1;
  local_128 = lVar7;
  if (2 < iVar4 - 1U) {
    ais_log(0,5,"%s:%d %s Invalid addr_type = %d\n","sensor_sdk_util_get_kernel_i2c_addr_type",0x7c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x28));
    iVar4 = 5;
  }
  iVar5 = (int)param_2[2];
  local_120 = CONCAT44(iVar4,(undefined4)local_120);
  if (2 < iVar5 - 1U) {
    ais_log(0,5,"%s:%d %s Invalid data_type = %d\n","sensor_sdk_util_get_kernel_i2c_data_type",0x8f,
            *(undefined8 *)(puVar3 + 0x28),iVar5);
    iVar5 = 9;
  }
  local_118._0_6_ = CONCAT24(*(undefined2 *)((long)param_2 + 0x14),iVar5);
  ais_log(0,5,"%s:%d %s reg array size %d\n","sensor_write_i2c_setting",0x3bd,
          *(undefined8 *)(puVar3 + 0x28),uVar1);
  if (uVar1 != 0) {
    puVar8 = (undefined2 *)(lVar7 + 2);
    do {
      ais_log(0,7,"%s:%d %s addr %x data %x delay = %d\n","sensor_write_i2c_setting",0x3c3,
              *(undefined8 *)(puVar3 + 0x38),puVar8[-1],*puVar8,*(undefined4 *)(puVar8 + 1));
      puVar8 = puVar8 + 4;
      uVar6 = uVar6 - 1;
    } while (uVar6 != 0);
  }
  plStack_108 = &local_128;
  local_110 = CONCAT44(local_110._4_4_,2);
  iVar4 = ioctl(*(int *)(param_1 + 8),0xc0b856c1,&local_110);
  if (iVar4 < 0) {
    ais_log(0,3,"%s:%d %s failed\n","sensor_write_i2c_setting",0x3ca,*(undefined8 *)(puVar3 + 0x18))
    ;
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar4 < 0);
  }
  return;
}


// ==== FUNC sensor_power_resume @ 00114914 (fileoff-ish base 00100000)

undefined8 sensor_power_resume(void)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","sensor_power_resume",0x403,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","sensor_power_resume");
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","sensor_power_resume",0x40e,
          *(undefined8 *)(puVar1 + 0x38),"sensor","sensor_power_resume");
  return 0;
}


// ==== FUNC sensor_power_suspend @ 001149a8 (fileoff-ish base 00100000)

undefined8 sensor_power_suspend(void)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_001162a8;
  ais_log(0,7,"%s:%d %s [%s %s ENTRY] ++ \n","sensor_power_suspend",0x41d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_001162a8 + 0x38),"sensor","sensor_power_suspend");
  ais_log(0,7,"%s:%d %s [%s %s EXIT ] -- \n","sensor_power_suspend",0x428,
          *(undefined8 *)(puVar1 + 0x38),"sensor","sensor_power_suspend");
  return 0;
}


// ==== FUNC init_have_lse_atomics @ 00114a3c (fileoff-ish base 00100000)

void init_have_lse_atomics(void)

{
  uint uVar1;
  int iVar2;
  undefined8 uVar3;
  uint uVar4;
  char acStack_6c [92];
  
  uVar3 = getauxval(0x10);
  if (((uint)uVar3 >> 8 & 1) == 0) {
    DAT_00117bb8 = 0;
    return;
  }
  iVar2 = __system_property_get("ro.arch",acStack_6c);
  uVar1 = (uint)((ulong)uVar3 >> 8);
  if (iVar2 < 1) {
    uVar4 = uVar1 & 1;
  }
  else {
    iVar2 = strncmp(acStack_6c,"exynos9810",10);
    uVar4 = 0;
    if (iVar2 != 0) {
      uVar4 = uVar1 & 1;
    }
  }
  DAT_00117bb8 = uVar4 != 0;
  return;
}


// ==== FUNC FUN_00114ae0 @ 00114ae0 (fileoff-ish base 00100000)

void FUN_00114ae0(void)

{
  (*(code *)PTR_001162c0)();
  return;
}


