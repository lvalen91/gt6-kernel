// ==== FUNC __on_dlclose @ 00108000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00111000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 0010800c (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC CameraDeviceManagerInitialize @ 00108014 (fileoff-ish base 00100000)

int CameraDeviceManagerInitialize(undefined8 *param_1)

{
  int *piVar1;
  int *piVar2;
  uint uVar3;
  uint uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  long lVar7;
  undefined *puVar8;
  undefined *puVar9;
  int iVar10;
  int *piVar11;
  code *pcVar12;
  long lVar13;
  long lVar14;
  char *pcVar15;
  size_t __maxlen;
  char *pcVar16;
  char *pcVar17;
  undefined8 uVar18;
  long *plVar19;
  long lVar20;
  undefined8 uVar21;
  long lVar22;
  ulong uVar23;
  char local_b0 [72];
  long local_68;
  
  puVar8 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar7 = tpidr_el0;
  local_68 = *(long *)(lVar7 + 0x28);
  ais_log(0,6,"%s:%d %s Initializing CameraDeviceManager\n","CameraDeviceManagerInitialize",0x8a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30));
  if (param_1 == (undefined8 *)0x0) {
    iVar10 = 0x1d;
    goto LAB_0010841c;
  }
  *param_1 = 0;
  piVar11 = (int *)CameraAllocate(4,0x138);
  if (piVar11 == (int *)0x0) {
    ais_log(0,3,"%s:%d %s Failed to allocate context\n","CameraDeviceManagerInitialize",0x121,
            *(undefined8 *)(puVar8 + 0x18));
    iVar10 = 2;
    goto LAB_0010841c;
  }
  piVar1 = piVar11 + 2;
  iVar10 = CameraCreateMutex(piVar1);
  if (iVar10 == 0) {
    piVar2 = piVar11 + 4;
    std_memset(piVar2,0,0xc0);
    std_memset(piVar11 + 0x34,0,0x60);
    puVar9 = PTR_NUMBER_OF_STATIC_DEVICES_00111270;
    piVar11[0x4c] = 0;
    piVar11[0x4d] = 0;
    uVar3 = *(uint *)puVar9;
    *piVar11 = 1;
    if (0 < (int)uVar3) {
      uVar23 = 0;
      plVar19 = (long *)(PTR_g_StaticDevices_00111278 + 8);
      do {
        lVar20 = *plVar19;
        if ((lVar20 != 0) && (*piVar11 != 0)) {
          CameraLockMutex(*(undefined8 *)(piVar11 + 2));
          if ((uint)piVar11[0x4c] < 0xc) {
            *(long *)(piVar2 + (ulong)(uint)piVar11[0x4c] * 4) = plVar19[-1];
            uVar4 = piVar11[0x4c];
            *(long *)(piVar2 + (ulong)uVar4 * 4 + 2) = lVar20;
            piVar11[0x4c] = uVar4 + 1;
          }
          else {
            ais_log(0,3,"%s:%d %s Registered device list full; device registration failed!\n",
                    "CameraDeviceManagerRegisterDevice",0x17b,*(undefined8 *)(puVar8 + 0x18));
          }
          CameraUnlockMutex(*(undefined8 *)piVar1);
        }
        uVar23 = uVar23 + 1;
        plVar19 = plVar19 + 2;
      } while (uVar23 != uVar3);
    }
    lVar20 = dlopen("libais_config.so",0x102);
    if (lVar20 == 0) {
      uVar21 = *(undefined8 *)(puVar8 + 0x18);
      uVar18 = dlerror();
      ais_log(0,3,"%s:%d %s Failed to retrieve the global symbol table! Error: %s\n",
              "CameraDeviceManagerInitialize",0x111,uVar21,uVar18);
    }
    else {
      pcVar12 = (code *)dlsym(lVar20,"GetCameraConfigInterface");
      if (pcVar12 == (code *)0x0) {
        uVar21 = *(undefined8 *)(puVar8 + 0x18);
        uVar18 = dlerror();
        ais_log(0,3,"%s:%d %s Failed to retrieve symbol %s.! Error: %s\n",
                "CameraDeviceManagerInitialize",0x10a,uVar21,"GetCameraConfigInterface",uVar18);
LAB_001084b0:
        dlclose(lVar20);
        iVar10 = 1;
        goto LAB_001080a0;
      }
      lVar13 = (*pcVar12)();
      if (lVar13 != 0) {
        lVar13 = (**(code **)(lVar13 + 0x10))();
        if (lVar13 == 0) {
          ais_log(0,3,
                  "%s:%d %s Failed to retrieve driver information from the camera config interface.!\n"
                  ,"CameraDeviceManagerInitialize",0x100,*(undefined8 *)(puVar8 + 0x18));
          goto LAB_001084b0;
        }
        lVar22 = 0;
        lVar13 = lVar13 + 0x80;
        do {
          if (*(int *)(lVar13 + -0x80) == 0) break;
          pcVar16 = (char *)0x40;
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
          std_memset(local_b0,0);
          snprintf(local_b0,__maxlen,pcVar16);
          lVar14 = dlopen(local_b0,2);
          if (lVar14 == 0) {
            uVar21 = *(undefined8 *)(puVar8 + 0x18);
            pcVar15 = (char *)dlerror();
            pcVar16 = local_b0;
            uVar18 = 0x76;
            pcVar17 = "%s:%d %s DLL %s Failed To Load! Error: %s\n";
LAB_0010835c:
            ais_log(0,3,pcVar17,"CameraDeviceManagerRegisterDeviceFromLib",uVar18,uVar21,pcVar16,
                    pcVar15);
LAB_00108360:
            ais_log(0,3,"%s:%d %s Register dynamic device %s:%s failed!\n",
                    "CameraDeviceManagerInitialize",0xf9,*(undefined8 *)(puVar8 + 0x18),lVar13,
                    lVar13 + 0x40);
          }
          else {
            ais_log(0,5,"%s:%d %s Loaded shared object %s\n",
                    "CameraDeviceManagerRegisterDeviceFromLib",0x6b,*(undefined8 *)(puVar8 + 0x28),
                    local_b0);
            uVar3 = piVar11[0x4d];
            pcVar16 = (char *)(lVar13 + 0x40);
            piVar11[0x4d] = uVar3 + 1;
            *(long *)(piVar11 + (ulong)uVar3 * 2 + 0x34) = lVar14;
            lVar14 = dlsym(lVar14,pcVar16);
            if (lVar14 == 0) {
              uVar21 = *(undefined8 *)(puVar8 + 0x18);
              dlerror();
              pcVar15 = local_b0;
              uVar18 = 0x70;
              pcVar17 = "%s:%d %s Failed to find symbol %s in shared object %s! Error: %s\n";
              goto LAB_0010835c;
            }
            if (*piVar11 == 0) goto LAB_00108360;
            uVar5 = *(undefined4 *)(lVar13 + 0x80);
            uVar6 = *(undefined4 *)(lVar13 + -4);
            CameraLockMutex(*(undefined8 *)(piVar11 + 2));
            if (0xb < (uint)piVar11[0x4c]) {
              ais_log(0,3,"%s:%d %s Registered device list full; device registration failed!\n",
                      "CameraDeviceManagerRegisterDevice",0x17b,*(undefined8 *)(puVar8 + 0x18));
              CameraUnlockMutex(*(undefined8 *)piVar1);
              goto LAB_00108360;
            }
            *(ulong *)(piVar11 + (ulong)(uint)piVar11[0x4c] * 4 + 4) = CONCAT44(uVar6,uVar5);
            uVar3 = piVar11[0x4c];
            *(long *)(piVar11 + (ulong)uVar3 * 4 + 6) = lVar14;
            piVar11[0x4c] = uVar3 + 1;
            CameraUnlockMutex(*(undefined8 *)(piVar11 + 2));
          }
          lVar22 = lVar22 + 1;
          lVar13 = lVar13 + 0x234;
        } while (lVar22 != 6);
      }
      dlclose(lVar20);
    }
    iVar10 = 0;
    *param_1 = piVar11;
  }
  else {
LAB_001080a0:
    CameraFree(4,piVar11);
  }
LAB_0010841c:
  if (*(long *)(lVar7 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar10;
}


// ==== FUNC CameraDeviceManagerRegisterDevice @ 001084c4 (fileoff-ish base 00100000)

undefined8 CameraDeviceManagerRegisterDevice(int *param_1,undefined8 *param_2,long param_3)

{
  uint uVar1;
  undefined8 uVar2;
  
  uVar2 = 0x1d;
  if (((param_1 != (int *)0x0) && (param_2 != (undefined8 *)0x0)) && (param_3 != 0)) {
    if (*param_1 == 0) {
      uVar2 = 0xd;
    }
    else {
      CameraLockMutex(*(undefined8 *)(param_1 + 2));
      if ((uint)param_1[0x4c] < 0xc) {
        uVar2 = 0;
        *(undefined8 *)(param_1 + (ulong)(uint)param_1[0x4c] * 4 + 4) = *param_2;
        uVar1 = param_1[0x4c];
        *(long *)(param_1 + (ulong)uVar1 * 4 + 6) = param_3;
        param_1[0x4c] = uVar1 + 1;
      }
      else {
        ais_log(0,3,"%s:%d %s Registered device list full; device registration failed!\n",
                "CameraDeviceManagerRegisterDevice",0x17b,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
        uVar2 = 0x2f;
      }
      CameraUnlockMutex(*(undefined8 *)(param_1 + 2));
    }
  }
  return uVar2;
}


// ==== FUNC CameraDeviceManagerUninitialize @ 0010858c (fileoff-ish base 00100000)

undefined8 CameraDeviceManagerUninitialize(int *param_1)

{
  undefined *puVar1;
  int iVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long lVar5;
  
  if (param_1 == (int *)0x0) {
    uVar3 = 0x1d;
  }
  else if (*param_1 == 0) {
    uVar3 = 0xd;
  }
  else {
    iVar2 = *param_1 + -1;
    *param_1 = iVar2;
    puVar1 = PTR_AIS_LOG_LVL_STR_00111268;
    if (iVar2 == 0) {
      ais_log(0,6,"%s:%d %s Uninitializing CameraDeviceManager\n","CameraDeviceManagerUninitialize",
              0x138,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30));
      iVar2 = param_1[0x4d];
      if (0 < iVar2) {
        lVar5 = 0;
        do {
          if (*(long *)(param_1 + lVar5 * 2 + 0x34) != 0) {
            iVar2 = dlclose();
            if (iVar2 != 0) {
              uVar4 = *(undefined8 *)(puVar1 + 0x18);
              uVar3 = dlerror();
              ais_log(0,3,"%s:%d %s Free dynamic device library failed! Error: %s\n",
                      "CameraDeviceManagerUninitialize",0x143,uVar4,uVar3);
            }
            (param_1 + lVar5 * 2 + 0x34)[0] = 0;
            (param_1 + lVar5 * 2 + 0x34)[1] = 0;
            iVar2 = param_1[0x4d];
          }
          lVar5 = lVar5 + 1;
        } while (lVar5 < iVar2);
      }
      CameraDestroyMutex(*(undefined8 *)(param_1 + 2));
      param_1[2] = 0;
      param_1[3] = 0;
      CameraFree(4,param_1);
    }
    uVar3 = 0;
  }
  return uVar3;
}


// ==== FUNC CameraDeviceManagerRegisterDevices @ 001086a8 (fileoff-ish base 00100000)

undefined8 CameraDeviceManagerRegisterDevices(void)

{
  return 0;
}


// ==== FUNC CameraDeviceManagerClearDevices @ 001086b0 (fileoff-ish base 00100000)

undefined8 CameraDeviceManagerClearDevices(void)

{
  return 0;
}


// ==== FUNC CameraDeviceManagerGetAvailableDevices @ 001086b8 (fileoff-ish base 00100000)

undefined8
CameraDeviceManagerGetAvailableDevices
          (int *param_1,int param_2,long param_3,uint param_4,int *param_5)

{
  uint *puVar1;
  undefined8 uVar2;
  ulong uVar3;
  uint uVar4;
  ulong uVar5;
  long lVar6;
  int *piVar7;
  int iVar8;
  int iVar9;
  int iVar10;
  int iVar11;
  int iVar12;
  int iVar13;
  int iVar14;
  int iVar15;
  
  if (param_1 == (int *)0x0) {
    uVar2 = 0x1d;
  }
  else {
    uVar2 = 0x1d;
    if ((param_3 != 0 || param_4 == 0) && (param_5 != (int *)0x0)) {
      if (*param_1 == 0) {
        uVar2 = 0xd;
      }
      else {
        *param_5 = 0;
        CameraLockMutex(*(undefined8 *)(param_1 + 2));
        uVar4 = param_1[0x4c];
        uVar3 = (ulong)uVar4;
        if (uVar4 != 0) {
          puVar1 = (uint *)(param_1 + 0x4c);
          if (param_2 == 0) {
            if (param_3 == 0) {
              if ((uVar4 < 8) || ((param_5 < param_1 + 0x4d && (puVar1 < param_5 + 1)))) {
                iVar8 = *param_5;
                uVar3 = 0;
                do {
                  *param_5 = iVar8 + 1 + (int)uVar3;
                  uVar3 = uVar3 + 1;
                } while (uVar3 < *puVar1);
              }
              else {
                lVar6 = 0;
                iVar8 = 0;
                iVar9 = 0;
                iVar10 = 0;
                iVar11 = 0;
                iVar12 = 0;
                iVar13 = 0;
                iVar14 = 0;
                iVar15 = 0;
                do {
                  lVar6 = lVar6 + 8;
                  iVar8 = iVar8 + 1;
                  iVar9 = iVar9 + 1;
                  iVar10 = iVar10 + 1;
                  iVar11 = iVar11 + 1;
                  iVar12 = iVar12 + 1;
                  iVar13 = iVar13 + 1;
                  iVar14 = iVar14 + 1;
                  iVar15 = iVar15 + 1;
                } while (lVar6 != ((uVar3 - 1) - (uVar3 & 7)) + 1);
                iVar8 = *param_5 +
                        iVar8 + iVar12 + iVar9 + iVar13 + iVar10 + iVar14 + iVar11 + iVar15;
                *param_5 = iVar8;
                if ((uVar4 & 7) != 0) {
                  lVar6 = ~(uVar3 & 7) + uVar3;
                  do {
                    lVar6 = lVar6 + 1;
                    iVar8 = iVar8 + 1;
                  } while (lVar6 < (long)(uVar3 - 1));
                  *param_5 = iVar8;
                }
              }
            }
            else {
              uVar4 = 0;
              uVar3 = 0;
              piVar7 = param_1;
              do {
                piVar7 = piVar7 + 4;
                if (uVar4 < param_4) {
                  *(undefined8 *)(param_3 + (ulong)uVar4 * 8) = *(undefined8 *)piVar7;
                  uVar4 = uVar4 + 1;
                }
                uVar3 = uVar3 + 1;
                *param_5 = *param_5 + 1;
              } while (uVar3 < *puVar1);
            }
          }
          else {
            uVar4 = 0;
            uVar5 = 0;
            piVar7 = param_1 + 5;
            do {
              if (*piVar7 == param_2) {
                if ((param_3 != 0) && (uVar4 < param_4)) {
                  *(undefined8 *)(param_3 + (ulong)uVar4 * 8) = *(undefined8 *)(piVar7 + -1);
                  uVar4 = uVar4 + 1;
                }
                *param_5 = *param_5 + 1;
                uVar3 = (ulong)*puVar1;
              }
              uVar5 = uVar5 + 1;
              piVar7 = piVar7 + 4;
            } while (uVar5 < uVar3);
          }
        }
        CameraUnlockMutex(*(undefined8 *)(param_1 + 2));
        uVar2 = 0;
      }
    }
  }
  return uVar2;
}


// ==== FUNC CameraDeviceOpen @ 001088b0 (fileoff-ish base 00100000)

int CameraDeviceOpen(int *param_1,int param_2,long *param_3)

{
  long lVar1;
  int iVar2;
  int *piVar3;
  ulong uVar4;
  long local_50;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  if (param_1 == (int *)0x0) {
    iVar2 = 0x1d;
  }
  else {
    iVar2 = 0xd;
    if ((param_3 != (long *)0x0) && (*param_1 != 0)) {
      CameraLockMutex(*(undefined8 *)(param_1 + 2));
      *param_3 = 0;
      if (param_1[0x4c] != 0) {
        uVar4 = 0;
        piVar3 = param_1 + 6;
        do {
          if (piVar3[-2] == param_2) {
            local_50 = 0;
            iVar2 = (**(code **)piVar3)(&local_50,param_2);
            if (iVar2 == 0) {
              *(int **)(local_50 + 0x18) = param_1;
              *param_3 = local_50;
            }
            goto LAB_00108964;
          }
          uVar4 = uVar4 + 1;
          piVar3 = piVar3 + 4;
        } while (uVar4 != (uint)param_1[0x4c]);
      }
      iVar2 = 3;
LAB_00108964:
      CameraUnlockMutex(*(undefined8 *)(param_1 + 2));
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC CameraDeviceControl @ 0010899c (fileoff-ish base 00100000)

undefined8 CameraDeviceControl(undefined8 *param_1)

{
  undefined8 uVar1;
  
  if (param_1 == (undefined8 *)0x0) {
    return 0x2c;
  }
                    /* WARNING: Could not recover jumptable at 0x001089a4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*(code *)*param_1)();
  return uVar1;
}


// ==== FUNC CameraDeviceClose @ 001089b0 (fileoff-ish base 00100000)

undefined4 CameraDeviceClose(long param_1)

{
  undefined4 uVar1;
  long lVar2;
  
  if ((param_1 == 0) || (lVar2 = *(long *)(param_1 + 0x18), lVar2 == 0)) {
    uVar1 = 0x2c;
  }
  else {
    CameraLockMutex(*(undefined8 *)(lVar2 + 8));
    uVar1 = (**(code **)(param_1 + 8))(param_1);
    CameraUnlockMutex(*(undefined8 *)(lVar2 + 8));
  }
  return uVar1;
}


// ==== FUNC CameraDeviceRegisterEventNotifierHandle @ 00108a08 (fileoff-ish base 00100000)

undefined8 CameraDeviceRegisterEventNotifierHandle(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  
  if ((param_1 == 0) || (param_2 == (undefined8 *)0x0)) {
    return 0x2c;
  }
                    /* WARNING: Could not recover jumptable at 0x00108a1c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(param_1 + 0x10))(param_1,*param_2,param_2[1]);
  return uVar1;
}


// ==== FUNC CameraDeviceRegisterCallback @ 00108a28 (fileoff-ish base 00100000)

undefined8 CameraDeviceRegisterCallback(long param_1)

{
  undefined8 uVar1;
  
  if (param_1 == 0) {
    return 0x2c;
  }
                    /* WARNING: Could not recover jumptable at 0x00108a30. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (**(code **)(param_1 + 0x10))();
  return uVar1;
}


// ==== FUNC snprintf @ 00108a3c (fileoff-ish base 00100000)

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
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  puStack_60 = &local_90;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(__s,0x3f,"lib%s.so",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ispif_device_open @ 00108adc (fileoff-ish base 00100000)

undefined8 ispif_device_open(undefined8 *param_1)

{
  undefined *puVar1;
  int iVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 uVar5;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00111268;
  ais_log(0,5,"%s:%d %s ISPIF_device_OPEN\n","ispif_device_open",0x40,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
  if (param_1 == (undefined8 *)0x0) {
    uVar5 = 0x1d;
  }
  else {
    puVar3 = (undefined8 *)CameraAllocate(0xf,0x30);
    if (puVar3 != (undefined8 *)0x0) {
      std_memset(puVar3,0,0x30);
      ais_log(0,5,"%s:%d %s ISPIF_device_OPEN Get path\n","ispif_device_open",0x53,
              *(undefined8 *)(puVar1 + 0x28));
      lVar4 = CameraPlatformGetDevPath(1,0);
      if (lVar4 == 0) {
        ais_log(0,3,"%s:%d %s ISPIF subdev not available\n","ispif_device_open",0x62,
                *(undefined8 *)(puVar1 + 0x18));
      }
      else {
        ais_log(0,5,"%s:%d %s Path to ISPIf device = %s\n","ispif_device_open",0x57,
                *(undefined8 *)(puVar1 + 0x28),lVar4);
        iVar2 = __open_2(lVar4,0x802);
        *(int *)(puVar3 + 5) = iVar2;
        if (iVar2 < 1) {
          ais_log(0,3,"%s:%d %s cannot open \'%s\'\n","ispif_device_open",0x5a,
                  *(undefined8 *)(puVar1 + 0x18),lVar4);
          iVar2 = 0;
          *(undefined4 *)(puVar3 + 5) = 0;
        }
        ais_log(0,5,"%s:%d %s Path to ISPIf fd = %d\n","ispif_device_open",0x5e,
                *(undefined8 *)(puVar1 + 0x28),iVar2);
      }
      lVar4 = CameraAllocate(0x10,0x10);
      puVar3[4] = lVar4;
      if (lVar4 != 0) {
        *puVar3 = ispif_device_control;
        puVar3[1] = ispif_device_close;
        puVar3[2] = ispif_device_register_callback;
        *param_1 = puVar3;
        return 0;
      }
      if (*(int *)(puVar3 + 5) == 0) {
        ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_close",0x23c,
                *(undefined8 *)(puVar1 + 0x18));
      }
      else {
        close(*(int *)(puVar3 + 5));
        *(undefined4 *)(puVar3 + 5) = 0;
        if (puVar3[4] != 0) {
          CameraFree(0x10);
          puVar3[4] = 0;
        }
        CameraFree(0xf,puVar3);
      }
    }
    uVar5 = 2;
  }
  return uVar5;
}


// ==== FUNC ispif_device_close @ 00108ce4 (fileoff-ish base 00100000)

undefined8 ispif_device_close(long param_1)

{
  undefined8 uVar1;
  
  if (param_1 == 0) {
    uVar1 = 0x1d;
  }
  else if (*(int *)(param_1 + 0x28) == 0) {
    ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_close",0x23c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar1 = 0x2c;
  }
  else {
    close(*(int *)(param_1 + 0x28));
    *(undefined4 *)(param_1 + 0x28) = 0;
    if (*(long *)(param_1 + 0x20) != 0) {
      CameraFree(0x10);
      *(undefined8 *)(param_1 + 0x20) = 0;
    }
    CameraFree(0xf,param_1);
    uVar1 = 0;
  }
  return uVar1;
}


// ==== FUNC iface_util_convert_pack_mode @ 00108d70 (fileoff-ish base 00100000)

int iface_util_convert_pack_mode(int param_1)

{
  if (2 < param_1 - 1U) {
    param_1 = 0;
  }
  return param_1;
}


// ==== FUNC ispif_device_control @ 00108d80 (fileoff-ish base 00100000)

/* WARNING: Type propagation algorithm not settling */

undefined8
ispif_device_control
          (long param_1,undefined4 param_2,uint *param_3,int param_4,long param_5,int param_6,
          undefined4 *param_7)

{
  bool bVar1;
  uint uVar2;
  long lVar3;
  undefined *puVar4;
  int iVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  ulong uVar9;
  uint uVar10;
  ulong uVar11;
  long lVar12;
  uint *puVar13;
  undefined8 uVar14;
  undefined8 local_348;
  undefined4 *local_340;
  undefined8 local_338;
  undefined4 local_330;
  uint uStack_32c;
  uint uStack_328;
  uint uStack_324;
  uint auStack_320 [89];
  undefined4 auStack_1bc [89];
  long local_58;
  
  lVar3 = tpidr_el0;
  local_58 = *(long *)(lVar3 + 0x28);
  if (((param_1 == 0) || ((param_3 == (uint *)0x0 && (0 < param_4)))) ||
     ((param_5 == 0 && (0 < param_6)))) {
    uVar14 = 0x1d;
    goto LAB_00108dd8;
  }
  if (param_7 != (undefined4 *)0x0) {
    *param_7 = 0;
  }
  puVar4 = PTR_AIS_LOG_LVL_STR_00111268;
  switch(param_2) {
  case 500:
    ais_log(0,5,"%s:%d %s ISPIF_CMD_ID_POWER_ON\n","ispif_device_control",0x104,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    if (*(int *)(param_1 + 0x28) == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x108,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
      goto LAB_00108dd8;
    }
    auStack_320[0x3c] = 0;
    auStack_320[0x3d] = 0;
    auStack_320[0x3a] = 0;
    auStack_320[0x3b] = 0;
    auStack_320[0x38] = 0;
    auStack_320[0x39] = 0;
    auStack_320[0x36] = 0;
    auStack_320[0x37] = 0;
    auStack_320[0x34] = 0;
    auStack_320[0x35] = 0;
    auStack_320[0x32] = 0;
    auStack_320[0x33] = 0;
    auStack_320[0x30] = 0;
    auStack_320[0x31] = 0;
    auStack_320[0x2e] = 0;
    auStack_320[0x2f] = 0;
    auStack_320[0x2c] = 0;
    auStack_320[0x2d] = 0;
    auStack_320[0x2a] = 0;
    auStack_320[0x2b] = 0;
    auStack_320[0x28] = 0;
    auStack_320[0x29] = 0;
    auStack_320[0x26] = 0;
    auStack_320[0x27] = 0;
    auStack_320[0x24] = 0;
    auStack_320[0x25] = 0;
    auStack_320[0x22] = 0;
    auStack_320[0x23] = 0;
    auStack_320[0x20] = 0;
    auStack_320[0x21] = 0;
    auStack_320[0x1e] = 0;
    auStack_320[0x1f] = 0;
    auStack_320[0x1c] = 0;
    auStack_320[0x1d] = 0;
    auStack_320[0x1a] = 0;
    auStack_320[0x1b] = 0;
    auStack_320[0x18] = 0;
    auStack_320[0x19] = 0;
    auStack_320[0x16] = 0;
    auStack_320[0x17] = 0;
    auStack_320[0x14] = 0;
    auStack_320[0x15] = 0;
    auStack_320[0x12] = 0;
    auStack_320[0x13] = 0;
    auStack_320[0x10] = 0;
    auStack_320[0x11] = 0;
    auStack_320[0xe] = 0;
    auStack_320[0xf] = 0;
    auStack_320[0xc] = 0;
    auStack_320[0xd] = 0;
    auStack_320[10] = 0;
    auStack_320[0xb] = 0;
    auStack_320[8] = 0;
    auStack_320[9] = 0;
    auStack_320[6] = 0;
    auStack_320[7] = 0;
    auStack_320[0x50] = 0;
    auStack_320[0x51] = 0;
    auStack_320[0x4e] = 0;
    auStack_320[0x4f] = 0;
    auStack_320[0x54] = 0;
    auStack_320[0x55] = 0;
    auStack_320[0x52] = 0;
    auStack_320[0x53] = 0;
    auStack_320[0x48] = 0;
    auStack_320[0x49] = 0;
    auStack_320[0x46] = 0;
    auStack_320[0x47] = 0;
    auStack_320[0x4c] = 0;
    auStack_320[0x4d] = 0;
    auStack_320[0x4a] = 0;
    auStack_320[0x4b] = 0;
    auStack_320[0x40] = 0;
    auStack_320[0x41] = 0;
    auStack_320[0x3e] = 0;
    auStack_320[0x3f] = 0;
    auStack_320[0x44] = 0;
    auStack_320[0x45] = 0;
    auStack_320[0x42] = 0;
    auStack_320[0x43] = 0;
    auStack_320[4] = 0;
    auStack_320[5] = 0;
    auStack_320[2] = 0;
    auStack_320[3] = 0;
    auStack_320[0] = 0;
    auStack_320[1] = 0;
    uStack_328 = 0;
    uStack_324 = 0;
    auStack_320[0x56] = 0;
    auStack_320[0x57] = 0;
    local_330 = (undefined4)DAT_00104be8;
    uStack_32c = (uint)((ulong)DAT_00104be8 >> 0x20);
    iVar5 = ioctl(*(int *)(param_1 + 0x28),0xc17056c0,&local_330);
    if (-1 < iVar5) goto LAB_00109a00;
    uVar7 = *(undefined8 *)(puVar4 + 0x18);
    pcVar6 = "%s:%d %s %s: ISPIF_CMD_ID_POWER_ON failed: errorno = %d\n";
    uVar14 = 0x114;
    goto LAB_00109660;
  case 0x1f5:
    ais_log(0,5,"%s:%d %s ISPIF_CMD_ID_POWER_OFF\n","ispif_device_control",0x11c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    if (*(int *)(param_1 + 0x28) == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x121,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
    }
    else {
      auStack_320[0x53] = 0;
      auStack_320[0x51] = 0;
      auStack_320[0x52] = 0;
      auStack_320[0x4f] = 0;
      auStack_320[0x50] = 0;
      auStack_320[0x4d] = 0;
      auStack_320[0x4e] = 0;
      auStack_320[0x4b] = 0;
      auStack_320[0x4c] = 0;
      auStack_320[0x49] = 0;
      auStack_320[0x4a] = 0;
      auStack_320[0x47] = 0;
      auStack_320[0x48] = 0;
      auStack_320[0x45] = 0;
      auStack_320[0x46] = 0;
      auStack_320[0x43] = 0;
      auStack_320[0x44] = 0;
      auStack_320[0x41] = 0;
      auStack_320[0x42] = 0;
      auStack_320[0x3b] = 0;
      auStack_320[0x3c] = 0;
      auStack_320[0x39] = 0;
      auStack_320[0x3a] = 0;
      auStack_320[0x37] = 0;
      auStack_320[0x38] = 0;
      auStack_320[0x35] = 0;
      auStack_320[0x36] = 0;
      auStack_320[0x33] = 0;
      auStack_320[0x34] = 0;
      auStack_320[0x31] = 0;
      auStack_320[0x32] = 0;
      auStack_320[0x2f] = 0;
      auStack_320[0x30] = 0;
      auStack_320[0x2d] = 0;
      auStack_320[0x2e] = 0;
      auStack_320[0x2b] = 0;
      auStack_320[0x2c] = 0;
      auStack_320[0x29] = 0;
      auStack_320[0x2a] = 0;
      auStack_320[0x27] = 0;
      auStack_320[0x28] = 0;
      auStack_320[0x25] = 0;
      auStack_320[0x26] = 0;
      auStack_320[0x23] = 0;
      auStack_320[0x24] = 0;
      auStack_320[0x21] = 0;
      auStack_320[0x22] = 0;
      auStack_320[0x1f] = 0;
      auStack_320[0x20] = 0;
      auStack_320[0x1d] = 0;
      auStack_320[0x1e] = 0;
      auStack_320[0x1b] = 0;
      auStack_320[0x1c] = 0;
      auStack_320[0x19] = 0;
      auStack_320[0x1a] = 0;
      auStack_320[0x17] = 0;
      auStack_320[0x18] = 0;
      auStack_320[0x15] = 0;
      auStack_320[0x16] = 0;
      auStack_320[0x13] = 0;
      auStack_320[0x14] = 0;
      auStack_320[0x11] = 0;
      auStack_320[0x12] = 0;
      auStack_320[0xf] = 0;
      auStack_320[0x10] = 0;
      auStack_320[0xd] = 0;
      auStack_320[0xe] = 0;
      auStack_320[0xb] = 0;
      auStack_320[0xc] = 0;
      auStack_320[9] = 0;
      auStack_320[10] = 0;
      auStack_320[7] = 0;
      auStack_320[8] = 0;
      auStack_320[5] = 0;
      auStack_320[6] = 0;
      auStack_320[3] = 0;
      auStack_320[4] = 0;
      auStack_320[1] = 0;
      auStack_320[2] = 0;
      uStack_324 = 0;
      auStack_320[0] = 0;
      uStack_32c = 0;
      uStack_328 = 0;
      auStack_320[0x3f] = 0;
      auStack_320[0x40] = 0;
      auStack_320[0x3d] = 0;
      auStack_320[0x3e] = 0;
      auStack_320[0x56] = 0;
      auStack_320[0x57] = 0;
      auStack_320[0x54] = 0;
      auStack_320[0x55] = 0;
      local_330 = 8;
      iVar5 = ioctl(*(int *)(param_1 + 0x28),0xc17056c0,&local_330);
      if (-1 < iVar5) goto LAB_00109a00;
      ais_log(0,3,"%s:%d %s %s: ISPIF_CMD_ID_POWER_OFF failed: errorno = %d\n",
              "ispif_device_control",0x12d,*(undefined8 *)(puVar4 + 0x18),"ispif_device_control",
              iVar5);
      uVar14 = 1;
    }
    uVar8 = *(undefined8 *)(puVar4 + 0x18);
    pcVar6 = "%s:%d %s ISPIF_CMD_ID_POWER_OFF failed result=0x%x\n";
    uVar7 = 0x131;
    break;
  case 0x1f6:
    ais_log(0,5,"%s:%d %s ISPIF Driver Processing ISPIF_CMD_ID_RESET command.\n",
            "ispif_device_control",0x137,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    uVar14 = 0;
    if (*(int *)(param_1 + 0x28) == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x13b,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
      ais_log(0,3,"%s:%d %s ISPIF_CMD_ID_RESET failed result=0x%x\n","ispif_device_control",0x14d,
              *(undefined8 *)(puVar4 + 0x18),0x2c);
    }
    goto LAB_00108dd8;
  case 0x1f7:
    ais_log(0,5,"%s:%d %s ISPIF Driver Processing ISPIF_CMD_ID_INTF_CFG command.\n",
            "ispif_device_control",0x153,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    if (param_4 != 0x28) {
      ais_log(0,5,"%s:%d %s ISPIF Driver Processing size does not match.\n","ispif_device_control",
              0x156,*(undefined8 *)(puVar4 + 0x28));
LAB_00109498:
      uVar14 = 0xe;
      goto LAB_00108dd8;
    }
    iVar5 = *(int *)(param_1 + 0x28);
    if (iVar5 == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x15d,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
    }
    else {
      auStack_320[0x3d] = 0;
      auStack_320[0x3e] = 0;
      auStack_320[0x3b] = 0;
      auStack_320[0x3c] = 0;
      auStack_320[0x39] = 0;
      auStack_320[0x3a] = 0;
      auStack_320[0x37] = 0;
      auStack_320[0x38] = 0;
      auStack_320[0x35] = 0;
      auStack_320[0x36] = 0;
      auStack_320[0x33] = 0;
      auStack_320[0x34] = 0;
      auStack_320[0x31] = 0;
      auStack_320[0x32] = 0;
      auStack_320[0x2f] = 0;
      auStack_320[0x30] = 0;
      auStack_320[0x2d] = 0;
      auStack_320[0x2e] = 0;
      auStack_320[0x2b] = 0;
      auStack_320[0x2c] = 0;
      auStack_320[0x29] = 0;
      auStack_320[0x2a] = 0;
      auStack_320[0x27] = 0;
      auStack_320[0x28] = 0;
      auStack_320[0x25] = 0;
      auStack_320[0x26] = 0;
      auStack_320[0x23] = 0;
      auStack_320[0x24] = 0;
      auStack_320[0x21] = 0;
      auStack_320[0x22] = 0;
      auStack_320[0x1f] = 0;
      auStack_320[0x20] = 0;
      auStack_320[0x1d] = 0;
      auStack_320[0x1e] = 0;
      auStack_320[0x1b] = 0;
      auStack_320[0x1c] = 0;
      auStack_320[0x19] = 0;
      auStack_320[0x1a] = 0;
      auStack_320[0x17] = 0;
      auStack_320[0x18] = 0;
      auStack_320[0x15] = 0;
      auStack_320[0x16] = 0;
      auStack_320[0x13] = 0;
      auStack_320[0x14] = 0;
      auStack_320[0x11] = 0;
      auStack_320[0x12] = 0;
      auStack_320[0xf] = 0;
      auStack_320[0x10] = 0;
      auStack_320[0xd] = 0;
      auStack_320[0xe] = 0;
      auStack_320[0xb] = 0;
      auStack_320[0xc] = 0;
      auStack_320[9] = 0;
      auStack_320[10] = 0;
      auStack_320[7] = 0;
      auStack_320[8] = 0;
      auStack_320[0x51] = 0;
      auStack_320[0x52] = 0;
      auStack_320[0x4f] = 0;
      auStack_320[0x50] = 0;
      auStack_320[0x55] = 0;
      auStack_320[0x56] = 0;
      auStack_320[0x53] = 0;
      auStack_320[0x54] = 0;
      auStack_320[0x49] = 0;
      auStack_320[0x4a] = 0;
      auStack_320[0x47] = 0;
      auStack_320[0x48] = 0;
      auStack_320[0x4d] = 0;
      auStack_320[0x4e] = 0;
      auStack_320[0x4b] = 0;
      auStack_320[0x4c] = 0;
      auStack_320[0x41] = 0;
      auStack_320[0x42] = 0;
      auStack_320[0x3f] = 0;
      auStack_320[0x40] = 0;
      auStack_320[0x45] = 0;
      auStack_320[0x46] = 0;
      auStack_320[0x43] = 0;
      auStack_320[0x44] = 0;
      auStack_320[5] = 0;
      auStack_320[6] = 0;
      auStack_320[3] = 0;
      auStack_320[1] = 0;
      auStack_320[2] = 0;
      auStack_320[0] = 0;
      auStack_320[0x57] = 0;
      local_330 = (undefined4)DAT_00104bd8;
      uStack_32c = (uint)((ulong)DAT_00104bd8 >> 0x20);
      uStack_328 = *param_3;
      uStack_324 = 0;
      switch(param_3[6]) {
      case 1:
        break;
      case 2:
        uStack_324 = 1;
        break;
      default:
        uStack_324 = 5;
        break;
      case 4:
        uStack_324 = 2;
        break;
      case 8:
        uStack_324 = 3;
        break;
      case 0x10:
        uStack_324 = 4;
      }
      auStack_320[4] = param_3[1];
      uVar10 = 0;
      uVar11 = 0;
      do {
        if (*(char *)((long)param_3 + uVar11 + 8) != '\0') {
          auStack_320[(long)(int)uVar10 + 1] = (uint)uVar11;
          uVar10 = auStack_320[0] + 1;
          auStack_320[0] = uVar10;
        }
      } while ((uVar11 < 0xf) && (uVar11 = uVar11 + 1, (int)uVar10 < 3));
      iVar5 = ioctl(iVar5,0xc17056c0,&local_330);
      if (-1 < iVar5) goto LAB_00109a00;
      ais_log(0,3,"%s:%d %s %s: ISPIF_CMD_ID_INTF_CFG failed: errorno = %d\n","ispif_device_control"
              ,0x179,*(undefined8 *)(puVar4 + 0x18),"ispif_device_control",iVar5);
      uVar14 = 1;
    }
    uVar8 = *(undefined8 *)(puVar4 + 0x18);
    pcVar6 = "%s:%d %s ISPIF_CMD_ID_INTF_CFG failed result=0x%x\n";
    uVar7 = 0x17e;
    break;
  case 0x1f8:
    memset(&uStack_328,0,0x2cc);
    local_348 = 0xb;
    local_338 = 0x2d4;
    uStack_32c = *param_3;
    local_330 = 1;
    uStack_328 = 0;
    switch(param_3[6]) {
    case 1:
      break;
    case 2:
      uStack_328 = 1;
      break;
    default:
      uStack_328 = 5;
      break;
    case 4:
      uStack_328 = 2;
      break;
    case 8:
      uStack_328 = 3;
      break;
    case 0x10:
      uStack_328 = 4;
    }
    uVar9 = 0;
    uVar11 = 0;
    auStack_320[3] = param_3[1];
    do {
      if (*(char *)((long)param_3 + uVar11 + 8) != '\0') {
        auStack_320[(int)uVar9] = (uint)uVar11;
        uStack_324 = uStack_324 + 1;
        uVar9 = (ulong)uStack_324;
      }
    } while ((uVar11 < 0xf) && (uVar11 = uVar11 + 1, (int)uVar9 < 3));
    if (0 < (int)uVar9) {
      uVar11 = 0;
      puVar13 = auStack_320;
      do {
        uVar11 = uVar11 + 1;
        auStack_1bc[(ulong)*puVar13 * 3] = 0;
        puVar13 = puVar13 + 1;
      } while (uVar11 != uVar9);
    }
    local_340 = &local_330;
    iVar5 = ioctl(*(int *)(param_1 + 0x28),0xc01856c1,&local_348);
    if (-1 < iVar5) {
LAB_00109a00:
      uVar14 = 0;
      goto LAB_00108dd8;
    }
    uVar7 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
    pcVar6 = "%s:%d %s %s: ISPIF_CMD_ID_INTF_CFG failed: errorno = %d\n";
    uVar14 = 0x20b;
    goto LAB_00109660;
  case 0x1f9:
    ais_log(0,5,"%s:%d %s ISPIF Driver Processing ISPIF_CMD_ID_INTF_START command.\n",
            "ispif_device_control",0x184,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    if (param_4 != 0xc) goto LAB_00109498;
    iVar5 = *(int *)(param_1 + 0x28);
    if (iVar5 == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x18c,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
    }
    else {
      auStack_320[0x53] = 0;
      auStack_320[0x51] = 0;
      auStack_320[0x52] = 0;
      auStack_320[0x4f] = 0;
      auStack_320[0x50] = 0;
      auStack_320[0x4d] = 0;
      auStack_320[0x4e] = 0;
      auStack_320[0x4b] = 0;
      auStack_320[0x4c] = 0;
      auStack_320[0x49] = 0;
      auStack_320[0x4a] = 0;
      auStack_320[0x47] = 0;
      auStack_320[0x48] = 0;
      auStack_320[0x45] = 0;
      auStack_320[0x46] = 0;
      auStack_320[0x43] = 0;
      auStack_320[0x44] = 0;
      auStack_320[0x41] = 0;
      auStack_320[0x42] = 0;
      auStack_320[0x3b] = 0;
      auStack_320[0x3c] = 0;
      auStack_320[0x39] = 0;
      auStack_320[0x3a] = 0;
      auStack_320[0x37] = 0;
      auStack_320[0x38] = 0;
      auStack_320[0x35] = 0;
      auStack_320[0x36] = 0;
      auStack_320[0x33] = 0;
      auStack_320[0x34] = 0;
      auStack_320[0x31] = 0;
      auStack_320[0x32] = 0;
      auStack_320[0x2f] = 0;
      auStack_320[0x30] = 0;
      auStack_320[0x2d] = 0;
      auStack_320[0x2e] = 0;
      auStack_320[0x2b] = 0;
      auStack_320[0x2c] = 0;
      auStack_320[0x29] = 0;
      auStack_320[0x2a] = 0;
      auStack_320[0x27] = 0;
      auStack_320[0x28] = 0;
      auStack_320[0x25] = 0;
      auStack_320[0x26] = 0;
      auStack_320[0x23] = 0;
      auStack_320[0x24] = 0;
      auStack_320[0x21] = 0;
      auStack_320[0x22] = 0;
      auStack_320[0x1f] = 0;
      auStack_320[0x20] = 0;
      auStack_320[0x1d] = 0;
      auStack_320[0x1e] = 0;
      auStack_320[0x1b] = 0;
      auStack_320[0x1c] = 0;
      auStack_320[0x19] = 0;
      auStack_320[0x1a] = 0;
      auStack_320[0x17] = 0;
      auStack_320[0x18] = 0;
      auStack_320[0x15] = 0;
      auStack_320[0x16] = 0;
      auStack_320[0x13] = 0;
      auStack_320[0x14] = 0;
      auStack_320[0x11] = 0;
      auStack_320[0x12] = 0;
      auStack_320[0xf] = 0;
      auStack_320[0x10] = 0;
      auStack_320[0xd] = 0;
      auStack_320[0xe] = 0;
      auStack_320[0xb] = 0;
      auStack_320[0xc] = 0;
      auStack_320[9] = 0;
      auStack_320[10] = 0;
      auStack_320[7] = 0;
      auStack_320[8] = 0;
      auStack_320[5] = 0;
      auStack_320[6] = 0;
      auStack_320[3] = 0;
      auStack_320[4] = 0;
      auStack_320[1] = 0;
      auStack_320[2] = 0;
      uStack_324 = 0;
      auStack_320[0] = 0;
      uStack_328 = 0;
      auStack_320[0x3f] = 0;
      auStack_320[0x40] = 0;
      auStack_320[0x3d] = 0;
      auStack_320[0x3e] = 0;
      auStack_320[0x56] = 0;
      auStack_320[0x57] = 0;
      auStack_320[0x54] = 0;
      auStack_320[0x55] = 0;
      local_330 = 4;
      uVar10 = param_3[1];
      bVar1 = (uVar10 & 1) != 0;
      if (bVar1) {
        uStack_328 = *param_3;
        uStack_324 = (uint)DAT_00104bd0;
        auStack_320[0] = (uint)((ulong)DAT_00104bd0 >> 0x20);
        auStack_320[1] = param_3[2];
      }
      uStack_32c = (uint)bVar1;
      uVar11 = (ulong)bVar1;
      uVar14 = DAT_00104be0;
      if ((uVar10 >> 1 & 1) != 0) {
        uVar2 = *param_3;
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(undefined8 *)(lVar12 + 8) = 0x100000001;
        *(uint *)(lVar12 + 4) = uVar2;
        uStack_32c = bVar1 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x10) = param_3[2];
        uVar14 = DAT_00104be0;
      }
      uVar7 = DAT_00104bd8;
      DAT_00104be0 = uVar14;
      if ((uVar10 >> 2 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        *(undefined8 *)(lVar12 + 8) = uVar14;
        uStack_32c = (int)uVar11 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x10) = param_3[2];
        uVar7 = DAT_00104bd8;
      }
      uVar14 = DAT_00104bc0;
      DAT_00104bd8 = uVar7;
      if ((uVar10 >> 3 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        *(undefined8 *)(lVar12 + 8) = uVar7;
        uStack_32c = (int)uVar11 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x10) = param_3[2];
        uVar14 = DAT_00104bc0;
      }
      DAT_00104bc0 = uVar14;
      if ((uVar10 >> 4 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        *(undefined8 *)(lVar12 + 8) = uVar14;
        uStack_32c = (int)uVar11 + 1;
        *(uint *)(lVar12 + 0x10) = param_3[2];
      }
      iVar5 = ioctl(iVar5,0xc17056c0,&local_330);
      if (-1 < iVar5) goto LAB_00109a00;
      ais_log(0,3,"%s:%d %s %s: ISPIF_CMD_ID_INTF_START failed: errorno = %d\n",
              "ispif_device_control",0x1a9,*(undefined8 *)(puVar4 + 0x18),"ispif_device_control",
              iVar5);
      uVar14 = 1;
    }
    uVar8 = *(undefined8 *)(puVar4 + 0x18);
    pcVar6 = "%s:%d %s ISPIF_CMD_ID_INTF_START failed result=0x%x\n";
    uVar7 = 0x1ae;
    break;
  case 0x1fa:
    ais_log(0,5,"%s:%d %s ISPIF Driver Processing ISPIF_CMD_ID_INTF_STOP command.\n",
            "ispif_device_control",0x1b4,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
    if (param_4 != 0x14) goto LAB_00109498;
    iVar5 = *(int *)(param_1 + 0x28);
    if (iVar5 == 0) {
      ais_log(0,3,"%s:%d %s Invalid file ISPIF descriptor\n","ispif_device_control",0x1bd,
              *(undefined8 *)(puVar4 + 0x18));
      uVar14 = 0x2c;
    }
    else {
      auStack_320[0x53] = 0;
      auStack_320[0x51] = 0;
      auStack_320[0x52] = 0;
      auStack_320[0x4f] = 0;
      auStack_320[0x50] = 0;
      auStack_320[0x4d] = 0;
      auStack_320[0x4e] = 0;
      auStack_320[0x4b] = 0;
      auStack_320[0x4c] = 0;
      auStack_320[0x49] = 0;
      auStack_320[0x4a] = 0;
      auStack_320[0x47] = 0;
      auStack_320[0x48] = 0;
      auStack_320[0x45] = 0;
      auStack_320[0x46] = 0;
      auStack_320[0x3b] = 0;
      auStack_320[0x3c] = 0;
      auStack_320[0x39] = 0;
      auStack_320[0x3a] = 0;
      auStack_320[0x37] = 0;
      auStack_320[0x38] = 0;
      auStack_320[0x35] = 0;
      auStack_320[0x36] = 0;
      auStack_320[0x33] = 0;
      auStack_320[0x34] = 0;
      auStack_320[0x31] = 0;
      auStack_320[0x32] = 0;
      auStack_320[0x2f] = 0;
      auStack_320[0x30] = 0;
      auStack_320[0x2d] = 0;
      auStack_320[0x2e] = 0;
      auStack_320[0x2b] = 0;
      auStack_320[0x2c] = 0;
      auStack_320[0x29] = 0;
      auStack_320[0x2a] = 0;
      auStack_320[0x27] = 0;
      auStack_320[0x28] = 0;
      auStack_320[0x25] = 0;
      auStack_320[0x26] = 0;
      auStack_320[0x23] = 0;
      auStack_320[0x24] = 0;
      auStack_320[0x21] = 0;
      auStack_320[0x22] = 0;
      auStack_320[0x1f] = 0;
      auStack_320[0x20] = 0;
      auStack_320[0x1d] = 0;
      auStack_320[0x1e] = 0;
      auStack_320[0x1b] = 0;
      auStack_320[0x1c] = 0;
      auStack_320[0x19] = 0;
      auStack_320[0x1a] = 0;
      auStack_320[0x17] = 0;
      auStack_320[0x18] = 0;
      auStack_320[0x15] = 0;
      auStack_320[0x16] = 0;
      auStack_320[0x13] = 0;
      auStack_320[0x14] = 0;
      auStack_320[0x11] = 0;
      auStack_320[0x12] = 0;
      auStack_320[0xf] = 0;
      auStack_320[0x10] = 0;
      auStack_320[0xd] = 0;
      auStack_320[0xe] = 0;
      auStack_320[0xb] = 0;
      auStack_320[0xc] = 0;
      auStack_320[9] = 0;
      auStack_320[10] = 0;
      auStack_320[7] = 0;
      auStack_320[8] = 0;
      auStack_320[5] = 0;
      auStack_320[6] = 0;
      auStack_320[3] = 0;
      auStack_320[4] = 0;
      auStack_320[1] = 0;
      auStack_320[2] = 0;
      uStack_324 = 0;
      auStack_320[0] = 0;
      uStack_328 = 0;
      auStack_320[0x43] = 0;
      auStack_320[0x44] = 0;
      auStack_320[0x41] = 0;
      auStack_320[0x42] = 0;
      auStack_320[0x3f] = 0;
      auStack_320[0x40] = 0;
      auStack_320[0x3d] = 0;
      auStack_320[0x3e] = 0;
      auStack_320[0x56] = 0;
      auStack_320[0x57] = 0;
      auStack_320[0x54] = 0;
      auStack_320[0x55] = 0;
      local_330 = 6;
      if (param_3[1] == 0) {
        local_330 = 7;
      }
      uVar10 = param_3[2];
      bVar1 = (uVar10 & 1) != 0;
      if (bVar1) {
        uStack_328 = *param_3;
        auStack_320[4] = param_3[3];
        auStack_320[1] = param_3[4];
        uStack_324 = (uint)DAT_00104bd0;
        auStack_320[0] = (uint)((ulong)DAT_00104bd0 >> 0x20);
      }
      uStack_32c = (uint)bVar1;
      uVar11 = (ulong)bVar1;
      if ((uVar10 >> 1 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        uStack_32c = bVar1 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x1c) = param_3[3];
        uVar2 = param_3[4];
        *(undefined8 *)(lVar12 + 8) = 0x100000001;
        *(uint *)(lVar12 + 0x10) = uVar2;
      }
      if ((uVar10 >> 2 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        uVar14 = DAT_00104be0;
        uStack_32c = (int)uVar11 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x1c) = param_3[3];
        uVar2 = param_3[4];
        *(undefined8 *)(lVar12 + 8) = uVar14;
        *(uint *)(lVar12 + 0x10) = uVar2;
      }
      if ((uVar10 >> 3 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        uVar14 = DAT_00104bd8;
        uStack_32c = (int)uVar11 + 1;
        uVar11 = (ulong)uStack_32c;
        *(uint *)(lVar12 + 0x1c) = param_3[3];
        uVar2 = param_3[4];
        *(undefined8 *)(lVar12 + 8) = uVar14;
        *(uint *)(lVar12 + 0x10) = uVar2;
      }
      if ((uVar10 >> 4 & 1) != 0) {
        lVar12 = ((ulong)&local_330 | 4) + uVar11 * 0x24;
        *(uint *)(lVar12 + 4) = *param_3;
        uVar14 = DAT_00104bc0;
        uStack_32c = (int)uVar11 + 1;
        *(uint *)(lVar12 + 0x1c) = param_3[3];
        uVar10 = param_3[4];
        *(undefined8 *)(lVar12 + 8) = uVar14;
        *(uint *)(lVar12 + 0x10) = uVar10;
      }
      iVar5 = ioctl(iVar5,0xc17056c0,&local_330);
      if (-1 < iVar5) goto LAB_00109a00;
      ais_log(0,3,"%s:%d %s %s: ISPIF_CMD_ID_INTF_STOP failed: errorno = %d\n",
              "ispif_device_control",0x1da,*(undefined8 *)(puVar4 + 0x18),"ispif_device_control",
              iVar5);
      uVar14 = 1;
    }
    uVar8 = *(undefined8 *)(puVar4 + 0x18);
    pcVar6 = "%s:%d %s ISPIF_CMD_ID_INTF_STOP failed result=0x%x\n";
    uVar7 = 0x1de;
    break;
  default:
    ais_log(0,3,"%s:%d %s ispif_device_control unsupported command 0x%x\n","ispif_device_control",
            0x215,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),param_2);
    uVar14 = 0x14;
    goto LAB_00108dd8;
  case 0x1fe:
    auStack_320[0x3c] = 0;
    auStack_320[0x3d] = 0;
    auStack_320[0x3a] = 0;
    auStack_320[0x3b] = 0;
    auStack_320[0x38] = 0;
    auStack_320[0x39] = 0;
    auStack_320[0x36] = 0;
    auStack_320[0x37] = 0;
    auStack_320[0x34] = 0;
    auStack_320[0x35] = 0;
    auStack_320[0x32] = 0;
    auStack_320[0x33] = 0;
    auStack_320[0x30] = 0;
    auStack_320[0x31] = 0;
    auStack_320[0x2e] = 0;
    auStack_320[0x2f] = 0;
    auStack_320[0x2c] = 0;
    auStack_320[0x2d] = 0;
    auStack_320[0x2a] = 0;
    auStack_320[0x2b] = 0;
    auStack_320[0x28] = 0;
    auStack_320[0x29] = 0;
    auStack_320[0x26] = 0;
    auStack_320[0x27] = 0;
    auStack_320[0x24] = 0;
    auStack_320[0x25] = 0;
    auStack_320[0x22] = 0;
    auStack_320[0x23] = 0;
    auStack_320[0x20] = 0;
    auStack_320[0x21] = 0;
    auStack_320[0x1e] = 0;
    auStack_320[0x1f] = 0;
    auStack_320[0x1c] = 0;
    auStack_320[0x1d] = 0;
    auStack_320[0x1a] = 0;
    auStack_320[0x1b] = 0;
    auStack_320[0x18] = 0;
    auStack_320[0x19] = 0;
    auStack_320[0x16] = 0;
    auStack_320[0x17] = 0;
    auStack_320[0x14] = 0;
    auStack_320[0x15] = 0;
    auStack_320[0x12] = 0;
    auStack_320[0x13] = 0;
    auStack_320[0x10] = 0;
    auStack_320[0x11] = 0;
    auStack_320[0xe] = 0;
    auStack_320[0xf] = 0;
    auStack_320[0xc] = 0;
    auStack_320[0xd] = 0;
    auStack_320[10] = 0;
    auStack_320[0xb] = 0;
    auStack_320[8] = 0;
    auStack_320[9] = 0;
    auStack_320[6] = 0;
    auStack_320[7] = 0;
    auStack_320[0x50] = 0;
    auStack_320[0x51] = 0;
    auStack_320[0x4e] = 0;
    auStack_320[0x4f] = 0;
    auStack_320[0x54] = 0;
    auStack_320[0x55] = 0;
    auStack_320[0x52] = 0;
    auStack_320[0x53] = 0;
    auStack_320[0x48] = 0;
    auStack_320[0x49] = 0;
    auStack_320[0x46] = 0;
    auStack_320[0x47] = 0;
    auStack_320[0x4c] = 0;
    auStack_320[0x4d] = 0;
    auStack_320[0x4a] = 0;
    auStack_320[0x4b] = 0;
    auStack_320[0x40] = 0;
    auStack_320[0x41] = 0;
    auStack_320[0x3e] = 0;
    auStack_320[0x3f] = 0;
    auStack_320[0x44] = 0;
    auStack_320[0x45] = 0;
    auStack_320[0x42] = 0;
    auStack_320[0x43] = 0;
    auStack_320[4] = 0;
    auStack_320[5] = 0;
    auStack_320[2] = 0;
    auStack_320[3] = 0;
    auStack_320[0] = 0;
    auStack_320[1] = 0;
    uStack_328 = 0;
    uStack_324 = 0;
    auStack_320[0x56] = 0;
    auStack_320[0x57] = 0;
    local_330 = (undefined4)DAT_00104bc8;
    uStack_32c = (uint)((ulong)DAT_00104bc8 >> 0x20);
    iVar5 = ioctl(*(int *)(param_1 + 0x28),0xc17056c0,&local_330);
    if (-1 < iVar5) goto LAB_00109a00;
    uVar7 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
    pcVar6 = "%s:%d %s %s: ISPIF_CMD_ID_SET_VFE_INFO failed: errorno = %d\n";
    uVar14 = 0xfe;
LAB_00109660:
    ais_log(0,3,pcVar6,"ispif_device_control",uVar14,uVar7,"ispif_device_control",iVar5);
    uVar14 = 1;
    goto LAB_00108dd8;
  }
  ais_log(0,3,pcVar6,"ispif_device_control",uVar7,uVar8,uVar14);
LAB_00108dd8:
  if (*(long *)(lVar3 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar14;
}


// ==== FUNC ispif_device_register_callback @ 00109a68 (fileoff-ish base 00100000)

undefined4 ispif_device_register_callback(long param_1)

{
  undefined4 uVar1;
  
  uVar1 = 0x1d;
  if (param_1 != 0) {
    uVar1 = 0;
  }
  return uVar1;
}


// ==== FUNC mipi_csi2_get_lane_assign @ 00109a78 (fileoff-ish base 00100000)

undefined8 mipi_csi2_get_lane_assign(long param_1)

{
  if (*(char *)(param_1 + 0x184) != '\0') {
    ais_log(0,3,"%s:%d %s User defined mapping not supported\n","mipi_csi2_get_lane_assign",0xe9,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
  }
  return 0x4320;
}


// ==== FUNC mipi_csi2_device_open @ 00109ac0 (fileoff-ish base 00100000)

int mipi_csi2_device_open(undefined8 *param_1)

{
  undefined *puVar1;
  int iVar2;
  undefined8 uVar3;
  undefined8 *puVar4;
  long lVar5;
  ulong uVar6;
  int iVar7;
  
  uVar3 = compare();
  if ((int)uVar3 == 0) {
    ais_log(uVar3,3,"%s:%d %s failed for platform verification.\n","mipi_csi2_device_open",0x103,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    iVar7 = 0x29;
  }
  else if (param_1 == (undefined8 *)0x0) {
    iVar7 = 0x1d;
  }
  else {
    puVar4 = (undefined8 *)CameraAllocate(0x11,0x60);
    if (puVar4 == (undefined8 *)0x0) {
      iVar7 = 2;
    }
    else {
      std_memset(puVar4,0,0x60);
      puVar1 = PTR_AIS_LOG_LVL_STR_00111268;
      iVar7 = 0;
      uVar6 = 0;
      do {
        lVar5 = CameraPlatformGetDevPath(2,uVar6 & 0xffffffff);
        if (lVar5 == 0) {
          ais_log(0,3,"%s:%d %s CSID subdev not available\n","mipi_csi2_device_open",0x129,
                  *(undefined8 *)(puVar1 + 0x18));
LAB_00109c08:
          iVar7 = 1;
        }
        else {
          ais_log(0,5,"%s:%d %s Path to CSID device = %s \n\n","mipi_csi2_device_open",0x11f,
                  *(undefined8 *)(puVar1 + 0x28),lVar5);
          iVar2 = __open_2(lVar5,0x802);
          *(int *)((long)puVar4 + uVar6 * 4 + 0x20) = iVar2;
          if (iVar2 < 1) {
            ais_log(0,3,"%s:%d %s cannot open CSID \'%s\'\n","mipi_csi2_device_open",0x122,
                    *(undefined8 *)(puVar1 + 0x18),lVar5);
            *(undefined4 *)((long)puVar4 + uVar6 * 4 + 0x20) = 0;
            goto LAB_00109c08;
          }
        }
        lVar5 = CameraPlatformGetDevPath(3,uVar6 & 0xffffffff);
        if (lVar5 == 0) {
          ais_log(0,3,"%s:%d %s CSIPHY subdev not available\n","mipi_csi2_device_open",0x13a,
                  *(undefined8 *)(puVar1 + 0x18));
LAB_00109b60:
          iVar7 = 1;
        }
        else {
          ais_log(0,5,"%s:%d %s Path to CSIPHY device = %s \n\n","mipi_csi2_device_open",0x130,
                  *(undefined8 *)(puVar1 + 0x28),lVar5);
          iVar2 = __open_2(lVar5,0x802);
          *(int *)((long)puVar4 + uVar6 * 4 + 0x30) = iVar2;
          if (iVar2 < 1) {
            ais_log(0,3,"%s:%d %s cannot open CSIPHY \'%s\'\n","mipi_csi2_device_open",0x133,
                    *(undefined8 *)(puVar1 + 0x18),lVar5);
            *(undefined4 *)((long)puVar4 + uVar6 * 4 + 0x30) = 0;
            goto LAB_00109b60;
          }
        }
        uVar6 = uVar6 + 1;
      } while (uVar6 != 3);
      if (iVar7 == 0) {
        *puVar4 = mipi_csi2_device_control;
        puVar4[1] = mipi_csi2_device_close;
        puVar4[2] = mipi_csi2_device_register_callback;
        *param_1 = puVar4;
      }
      else {
        mipi_csi2_device_close(puVar4);
      }
    }
  }
  return iVar7;
}


// ==== FUNC mipi_csi2_device_close @ 00109d24 (fileoff-ish base 00100000)

undefined8 mipi_csi2_device_close(undefined8 *param_1)

{
  if (param_1 == (undefined8 *)0x0) {
    return 0x1d;
  }
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  if (*(int *)(param_1 + 4) != 0) {
    close(*(int *)(param_1 + 4));
  }
  if (*(int *)(param_1 + 6) != 0) {
    close(*(int *)(param_1 + 6));
  }
  if (*(int *)((long)param_1 + 0x24) != 0) {
    close(*(int *)((long)param_1 + 0x24));
  }
  if (*(int *)((long)param_1 + 0x34) != 0) {
    close(*(int *)((long)param_1 + 0x34));
  }
  if (*(int *)(param_1 + 5) != 0) {
    close(*(int *)(param_1 + 5));
  }
  if (*(int *)(param_1 + 7) != 0) {
    close(*(int *)(param_1 + 7));
  }
  if (*(int *)((long)param_1 + 0x2c) != 0) {
    close(*(int *)((long)param_1 + 0x2c));
  }
  if (*(int *)((long)param_1 + 0x3c) != 0) {
    close(*(int *)((long)param_1 + 0x3c));
  }
  CameraFree(0x11,param_1);
  return 0;
}


// ==== FUNC mipi_csi2_device_control @ 00109dc4 (fileoff-ish base 00100000)

undefined1
mipi_csi2_device_control
          (long param_1,undefined4 param_2,uint *param_3,int param_4,long param_5,int param_6,
          undefined4 *param_7)

{
  byte bVar1;
  undefined4 uVar2;
  long lVar3;
  ulong uVar4;
  undefined *puVar5;
  int iVar6;
  char *pcVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  ulong uVar10;
  uint uVar11;
  ulong uVar12;
  long lVar13;
  undefined1 uVar14;
  undefined4 *puVar15;
  undefined8 local_160;
  undefined8 *local_158;
  undefined8 local_150;
  undefined1 local_148 [2];
  undefined1 uStack_146;
  undefined1 uStack_145;
  undefined8 local_140;
  ulong uStack_138;
  ulong local_130 [7];
  undefined8 *apuStack_f8 [16];
  undefined8 uStack_78;
  undefined8 local_70;
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  if (((param_1 == 0) || ((param_3 == (uint *)0x0 && (0 < param_4)))) ||
     ((param_5 == 0 && (0 < param_6)))) {
    uVar14 = 0x1d;
    goto switchD_00109eac_caseD_2;
  }
  if (param_7 != (undefined4 *)0x0) {
    *param_7 = 0;
  }
  puVar5 = PTR_AIS_LOG_LVL_STR_00111268;
  ais_log(0,7,"%s:%d %s mipi_csi2_device_control()\n","mipi_csi2_device_control",0x1b5,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x38));
  uVar14 = 0;
  switch(param_2) {
  case 0:
    ais_log(0,5,"%s:%d %s MIPI CSI2 Driver Processing MIPI_CSI2_CMD_ID_OPEN_PORT command.\n",
            "mipi_csi2_device_control",0x1bd,*(undefined8 *)(puVar5 + 0x28));
    if (param_4 == 4) {
      uVar11 = *param_3;
      uVar10 = (ulong)uVar11;
      if (uVar11 < 4) {
        iVar6 = *(int *)(param_1 + uVar10 * 4 + 0x20);
        if ((iVar6 != 0) && (*(int *)(param_1 + 0x30 + uVar10 * 4) != 0)) {
          local_140 = 0;
          uStack_138 = 0;
          iVar6 = ioctl(iVar6,0xc01056c5,&local_140);
          if (iVar6 < 0) {
            uVar9 = *(undefined8 *)(puVar5 + 0x18);
            pcVar7 = "%s:%d %s %s: CSID_INIT failed: errorno = %d\n";
            uVar8 = 0x1de;
          }
          else {
            local_140 = 0;
            uStack_138 = 0;
            iVar6 = ioctl(*(int *)(param_1 + 0x30 + uVar10 * 4),0xc01056c4,&local_140);
            if (-1 < iVar6) goto LAB_0010a794;
            uVar9 = *(undefined8 *)(puVar5 + 0x18);
            pcVar7 = "%s:%d %s %s: CSIPHY_INIT failed: errorno = %d\n";
            uVar8 = 0x1ef;
          }
LAB_0010a6c4:
          ais_log(0,3,pcVar7,"mipi_csi2_device_control",uVar8,uVar9,"mipi_csi2_device_control",iVar6
                 );
          uVar14 = 1;
          goto switchD_00109eac_caseD_2;
        }
        uVar9 = *(undefined8 *)(puVar5 + 0x18);
        pcVar7 = "%s:%d %s %s port %d unopened\n";
        uVar8 = 0x1cf;
        uVar10 = (ulong)uVar11;
LAB_0010a698:
        ais_log(0,3,pcVar7,"mipi_csi2_device_control",uVar8,uVar9,"mipi_csi2_device_control",uVar10)
        ;
        uVar14 = 0xd;
        goto switchD_00109eac_caseD_2;
      }
      uVar9 = *(undefined8 *)(puVar5 + 0x18);
      uVar8 = 0x1c8;
LAB_0010a068:
      ais_log(0,3,"%s:%d %s %s Invalid port %d\n","mipi_csi2_device_control",uVar8,uVar9,
              "mipi_csi2_device_control",uVar10);
    }
    break;
  case 1:
    ais_log(0,5,"%s:%d %s MIPI CSI2 Driver Processing MIPI_CSI2_CMD_ID_CLOSE_PORT command.\n",
            "mipi_csi2_device_control",0x1fa,*(undefined8 *)(puVar5 + 0x28));
    if (param_4 == 0x10) {
      uVar11 = *param_3;
      uVar10 = (ulong)uVar11;
      if (uVar11 < 4) {
        iVar6 = *(int *)(param_1 + uVar10 * 4 + 0x20);
        if (iVar6 != 0) {
          local_160 = 0;
          local_158 = (undefined8 *)0x0;
          local_150 = local_150 & 0xffffffff00000000;
          lVar13 = *(long *)(param_3 + 2);
          uStack_138 = 0;
          local_140 = 3;
          iVar6 = ioctl(iVar6,0xc01056c5,&local_140);
          uVar14 = iVar6 < 0;
          if ((bool)uVar14) {
            ais_log(0,3,"%s:%d %s %s: CSID_RELEASE failed: errorno = %d\n",
                    "mipi_csi2_device_control",0x21c,*(undefined8 *)(puVar5 + 0x18),
                    "mipi_csi2_device_control",iVar6);
          }
          iVar6 = *(int *)(param_1 + uVar10 * 4 + 0x30);
          local_158 = (undefined8 *)0x0;
          local_160 = 2;
          local_150._0_4_ = CONCAT22((short)*(undefined4 *)(lVar13 + 0x1a4),(undefined2)local_150);
          if (*(char *)(lVar13 + 0x184) != '\0') {
            ais_log(0,3,"%s:%d %s User defined mapping not supported\n","mipi_csi2_get_lane_assign",
                    0xe9,*(undefined8 *)(puVar5 + 0x18));
          }
          local_158 = &local_150;
          local_150 = CONCAT62(local_150._2_6_,0x4320);
          iVar6 = ioctl(iVar6,0xc01056c4,&local_160);
          if (-1 < iVar6) goto switchD_00109eac_caseD_2;
          uVar9 = *(undefined8 *)(puVar5 + 0x18);
          pcVar7 = "%s:%d %s %s: CSIPHY_RELEASE failed: errorno = %d\n";
          uVar8 = 0x22a;
          goto LAB_0010a6c4;
        }
        uVar9 = *(undefined8 *)(puVar5 + 0x18);
        pcVar7 = "%s:%d %s %s Port not opened %d\n";
        uVar8 = 0x20a;
        uVar10 = (ulong)uVar11;
        goto LAB_0010a698;
      }
      uVar9 = *(undefined8 *)(puVar5 + 0x18);
      uVar8 = 0x204;
      goto LAB_0010a068;
    }
    break;
  case 2:
  case 3:
  case 4:
  case 5:
    goto switchD_00109eac_caseD_2;
  case 6:
    ais_log(0,6,"%s:%d %s MIPI CSI2 Driver Processing MIPI_CSI2_CMD_ID_CONFIG command.\n",
            "mipi_csi2_device_control",0x234,*(undefined8 *)(puVar5 + 0x30));
    if (param_4 == 0x10) {
      uVar11 = *param_3;
      uVar10 = (ulong)uVar11;
      if (uVar11 < 4) {
        if (*(int *)(param_1 + 0x20 + uVar10 * 4) == 0) {
          uVar9 = *(undefined8 *)(puVar5 + 0x18);
          pcVar7 = "%s:%d %s %s Port not opened %d\n";
          uVar8 = 0x244;
        }
        else {
          puVar15 = *(undefined4 **)(param_3 + 2);
          if (puVar15 != (undefined4 *)0x0) {
            local_160 = 1;
            local_140._0_2_ = CONCAT11((char)puVar15[0x68],*(undefined1 *)(puVar15 + 0x67));
            local_140._0_4_ = CONCAT22((short)puVar15[0x69],(undefined2)local_140);
            local_140._0_5_ = CONCAT14((char)*puVar15,(undefined4)local_140);
            local_140 = (ulong)CONCAT15((char)uVar11,(undefined5)local_140);
            local_130[0] = 0;
            uStack_138 = (ulong)(byte)puVar15[2] << 0x20;
            local_158 = &local_140;
            iVar6 = ioctl(*(int *)(param_1 + uVar10 * 4 + 0x30),0xc01056c4,&local_160);
            if (iVar6 < 0) {
              uVar9 = *(undefined8 *)(puVar5 + 0x18);
              uVar8 = 0x269;
            }
            else {
              iVar6 = *(int *)(param_1 + 0x20 + uVar10 * 4);
              local_150 = 0;
              _local_148 = 0;
              local_70 = 0;
              uStack_138 = 0;
              local_130[1] = 0;
              local_130[0] = 0;
              local_130[3] = 0;
              local_130[2] = 0;
              local_130[5] = 0;
              local_130[4] = 0;
              apuStack_f8[0] = (undefined8 *)0x0;
              local_130[6] = 0;
              apuStack_f8[2] = (undefined8 *)0x0;
              apuStack_f8[1] = (undefined8 *)0x0;
              apuStack_f8[4] = (undefined8 *)0x0;
              apuStack_f8[3] = (undefined8 *)0x0;
              apuStack_f8[6] = (undefined8 *)0x0;
              apuStack_f8[5] = (undefined8 *)0x0;
              apuStack_f8[8] = (undefined8 *)0x0;
              apuStack_f8[7] = (undefined8 *)0x0;
              apuStack_f8[10] = (undefined8 *)0x0;
              apuStack_f8[9] = (undefined8 *)0x0;
              apuStack_f8[0xc] = (undefined8 *)0x0;
              apuStack_f8[0xb] = (undefined8 *)0x0;
              apuStack_f8[0xe] = (undefined8 *)0x0;
              apuStack_f8[0xd] = (undefined8 *)0x0;
              uStack_78 = 0;
              apuStack_f8[0xf] = (undefined8 *)0x0;
              local_160 = 1;
              local_140 = (ulong)*(byte *)(puVar15 + 0x67);
              local_158 = &local_140;
              if (*(char *)(puVar15 + 0x61) != '\0') {
                ais_log(0,3,"%s:%d %s User defined mapping not supported\n",
                        "mipi_csi2_get_lane_assign",0xe9,*(undefined8 *)(puVar5 + 0x18));
              }
              uVar10 = local_140;
              local_140._0_4_ = CONCAT22(0x4320,(undefined2)local_140);
              uStack_138 = uStack_138 & 0xffffffff00000000;
              local_140._5_3_ = SUB83(uVar10,5);
              local_140._0_5_ = CONCAT14((char)*param_3,(undefined4)local_140);
              uVar10 = local_130[0] >> 8;
              local_130[0] = local_130[0] & 0xffffffffffffff00;
              uStack_78 = CONCAT71(uStack_78._1_7_,(char)puVar15[2]);
              uVar12 = (ulong)*(byte *)(puVar15 + 3);
              if (*(byte *)(puVar15 + 3) != 0) {
                apuStack_f8[0] = &local_150;
                uVar12 = 1;
                local_130[0] = CONCAT71((int7)uVar10,1);
                local_150 = (ulong)CONCAT52((int5)(local_150 >> 0x18),
                                            CONCAT11((char)puVar15[6],(char)puVar15[4])) << 8;
              }
              uVar10 = local_150;
              if (*(char *)(puVar15 + 0x14) != '\0') {
                local_150._0_4_ = CONCAT13(4,(undefined3)local_150);
                local_150._0_5_ = CONCAT14((char)puVar15[0x15],(undefined4)local_150);
                uVar2 = puVar15[0x17];
                uVar4 = uVar12 & 1;
                uVar11 = (int)uVar12 + 1;
                uVar12 = (ulong)uVar11;
                *(ulong *)(((ulong)local_130 | uVar4 << 3) + 0x38) = (ulong)&local_150 | 3;
                local_150._6_2_ = SUB82(uVar10,6);
                local_150._0_6_ = CONCAT15((char)uVar2,(undefined5)local_150);
                local_130[0] = CONCAT71(local_130[0]._1_7_,(char)uVar11);
              }
              uVar11 = (uint)uVar12;
              if (*(char *)(puVar15 + 0x25) != '\0') {
                local_150._0_7_ = CONCAT16(8,(uint6)local_150);
                local_150 = CONCAT17((char)puVar15[0x26],(undefined7)local_150);
                uVar2 = puVar15[0x28];
                uVar11 = uVar11 + 1;
                apuStack_f8[uVar12] = (undefined8 *)((ulong)&local_150 | 6);
                _local_148 = CONCAT31(stack0xfffffffffffffeb9,(char)uVar2);
                local_130[0] = CONCAT71(local_130[0]._1_7_,(char)uVar11);
              }
              if (*(char *)(puVar15 + 0x36) != '\0') {
                local_148 = (undefined1  [2])CONCAT11(0xc,local_148[0]);
                _local_148 = CONCAT12((char)puVar15[0x37],local_148);
                uVar2 = puVar15[0x39];
                apuStack_f8[uVar11] = (undefined8 *)(local_148 + 1);
                _local_148 = CONCAT13((char)uVar2,_local_148);
                local_130[0] = CONCAT71(local_130[0]._1_7_,(char)uVar11 + '\x01');
              }
              ais_log(0,3,
                      "%s:%d %s %s: simon 111 csid_cfg_cmd.cfg.csid_params->is_secure=%d,  csid_params.is_secure = %d.\n\n"
                      ,"mipi_csi2_device_control",0x290,*(undefined8 *)(puVar5 + 0x18),
                      "mipi_csi2_device_control",*(undefined1 *)((long)local_158 + 0xc9),
                      uStack_78._1_1_);
              iVar6 = ioctl(iVar6,0xc01056c5,&local_160);
              if (-1 < iVar6) goto LAB_0010a794;
              uVar9 = *(undefined8 *)(puVar5 + 0x18);
              uVar8 = 0x295;
            }
            ais_log(0,3,"%s:%d %s %s: CSI2_CMD_ID_CONFIG failed: errorno = %d\n",
                    "mipi_csi2_device_control",uVar8,uVar9,"mipi_csi2_device_control",iVar6);
            uVar14 = 1;
            ais_log(0,3,"%s:%d %s CSI2_CMD_ID_CONFIG failed result=0x%x\n",
                    "mipi_csi2_device_control",0x29a,*(undefined8 *)(puVar5 + 0x18),1);
            goto switchD_00109eac_caseD_2;
          }
          uVar9 = *(undefined8 *)(puVar5 + 0x18);
          pcVar7 = "%s:%d %s %s Port Config not set %d\n";
          uVar8 = 0x24c;
        }
        uVar10 = (ulong)uVar11;
        goto LAB_0010a698;
      }
      uVar9 = *(undefined8 *)(puVar5 + 0x18);
      uVar8 = 0x23e;
      uVar10 = (ulong)uVar11;
      goto LAB_0010a068;
    }
    break;
  case 7:
    ais_log(0,6,"%s:%d %s MIPI CSI2 Driver Processing MIPI_CSI2_CMD_ID_UPDATE_VC_DT command.\n",
            "mipi_csi2_device_control",0x2a4,*(undefined8 *)(puVar5 + 0x30));
    if (param_4 == 0x10) {
      uVar10 = (ulong)*param_3;
      if (*param_3 < 4) {
        iVar6 = *(int *)(param_1 + uVar10 * 4 + 0x20);
        if (iVar6 == 0) {
          uVar9 = *(undefined8 *)(puVar5 + 0x18);
          pcVar7 = "%s:%d %s %s Port not opened %d\n";
          uVar8 = 0x2b4;
        }
        else {
          lVar13 = *(long *)(param_3 + 2);
          if (lVar13 != 0) {
            local_158 = &local_140;
            local_150 = 0;
            local_70 = 0;
            _local_148 = 0;
            apuStack_f8[0xe] = (undefined8 *)0x0;
            apuStack_f8[0xd] = (undefined8 *)0x0;
            uStack_78 = 0;
            apuStack_f8[0xf] = (undefined8 *)0x0;
            apuStack_f8[10] = (undefined8 *)0x0;
            apuStack_f8[9] = (undefined8 *)0x0;
            apuStack_f8[0xc] = (undefined8 *)0x0;
            apuStack_f8[0xb] = (undefined8 *)0x0;
            apuStack_f8[6] = (undefined8 *)0x0;
            apuStack_f8[5] = (undefined8 *)0x0;
            apuStack_f8[8] = (undefined8 *)0x0;
            apuStack_f8[7] = (undefined8 *)0x0;
            apuStack_f8[2] = (undefined8 *)0x0;
            apuStack_f8[1] = (undefined8 *)0x0;
            apuStack_f8[4] = (undefined8 *)0x0;
            apuStack_f8[3] = (undefined8 *)0x0;
            local_130[5] = 0;
            local_130[4] = 0;
            apuStack_f8[0] = (undefined8 *)0x0;
            local_130[6] = 0;
            local_130[1] = 0;
            local_130[3] = 0;
            local_130[2] = 0;
            uStack_138 = 0;
            local_140 = 0;
            local_160 = 4;
            uVar10 = (ulong)*(byte *)(lVar13 + 0xc);
            bVar1 = *(byte *)(lVar13 + 0xc) != 0;
            if ((bool)bVar1) {
              apuStack_f8[0] = &local_150;
              uVar10 = 1;
              local_150 = (ulong)CONCAT11((char)*(undefined4 *)(lVar13 + 0x18),
                                          (char)*(undefined4 *)(lVar13 + 0x10)) << 8;
            }
            if (*(char *)(lVar13 + 0x50) != '\0') {
              local_150._0_4_ = CONCAT13(4,(undefined3)local_150);
              local_150._0_5_ = CONCAT14((char)*(undefined4 *)(lVar13 + 0x54),(undefined4)local_150)
              ;
              uVar2 = *(undefined4 *)(lVar13 + 0x5c);
              uVar12 = uVar10 & 1;
              uVar11 = (int)uVar10 + 1;
              uVar10 = (ulong)uVar11;
              *(ulong *)(((ulong)local_130 | uVar12 << 3) + 0x38) = (ulong)&local_150 | 3;
              local_150._0_6_ = CONCAT15((char)uVar2,(undefined5)local_150);
              local_150 = (ulong)(uint6)local_150;
              bVar1 = (byte)uVar11;
            }
            uVar11 = (uint)uVar10;
            if (*(char *)(lVar13 + 0x94) != '\0') {
              local_150._0_7_ = CONCAT16(8,(uint6)local_150);
              local_150 = CONCAT17((char)*(undefined4 *)(lVar13 + 0x98),(undefined7)local_150);
              _local_148 = *(uint *)(lVar13 + 0xa0);
              uVar11 = uVar11 + 1;
              apuStack_f8[uVar10] = (undefined8 *)((ulong)&local_150 | 6);
              _local_148 = _local_148 & 0xff;
              bVar1 = (byte)uVar11;
            }
            if (*(char *)(lVar13 + 0xd8) != '\0') {
              local_148 = (undefined1  [2])CONCAT11(0xc,local_148[0]);
              bVar1 = (char)uVar11 + 1;
              _local_148 = CONCAT12((char)*(undefined4 *)(lVar13 + 0xdc),local_148);
              uVar2 = *(undefined4 *)(lVar13 + 0xe4);
              apuStack_f8[uVar11] = (undefined8 *)(local_148 + 1);
              _local_148 = CONCAT13((char)uVar2,_local_148);
            }
            local_130[0] = (ulong)bVar1;
            iVar6 = ioctl(iVar6,0xc01056c5,&local_160);
            if (iVar6 < 0) {
              ais_log(0,3,"%s:%d %s %s: CSI2_CMD_ID_UPDATE_VC_DT failed: errorno = %d\n",
                      "mipi_csi2_device_control",0x2e0,*(undefined8 *)(puVar5 + 0x18),
                      "mipi_csi2_device_control",iVar6);
              ais_log(0,3,"%s:%d %s MIPI_CSI2_CMD_ID_SET_PROPERTY failed result=0x%x\n",
                      "mipi_csi2_device_control",0x2e3,*(undefined8 *)(puVar5 + 0x18));
              uVar14 = 1;
              goto switchD_00109eac_caseD_2;
            }
LAB_0010a794:
            uVar14 = 0;
            goto switchD_00109eac_caseD_2;
          }
          uVar9 = *(undefined8 *)(puVar5 + 0x18);
          pcVar7 = "%s:%d %s %s Port Config not set %d\n";
          uVar8 = 700;
        }
        goto LAB_0010a698;
      }
      uVar9 = *(undefined8 *)(puVar5 + 0x18);
      uVar8 = 0x2ae;
      goto LAB_0010a068;
    }
    break;
  default:
    ais_log(0,3,"%s:%d %s mipi_csi2_device_control unsupported command 0x%x\n",
            "mipi_csi2_device_control",0x3af,*(undefined8 *)(puVar5 + 0x18),param_2);
    uVar14 = 0x14;
    goto switchD_00109eac_caseD_2;
  }
  uVar14 = 0xe;
switchD_00109eac_caseD_2:
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar14;
}


// ==== FUNC mipi_csi2_device_register_callback @ 0010a7a0 (fileoff-ish base 00100000)

undefined8 mipi_csi2_device_register_callback(long param_1,undefined8 param_2,undefined8 param_3)

{
  if (param_1 == 0) {
    return 0x1d;
  }
  *(undefined8 *)(param_1 + 0x40) = param_2;
  *(undefined8 *)(param_1 + 0x48) = param_3;
  return 0;
}


// ==== FUNC vfe_device_open @ 0010a7bc (fileoff-ish base 00100000)

undefined4 vfe_device_open(undefined8 *param_1,int param_2)

{
  long lVar1;
  long lVar2;
  bool bVar3;
  int iVar4;
  undefined4 uVar5;
  undefined8 *puVar6;
  undefined8 uVar7;
  int *piVar8;
  ulong uVar9;
  uint uVar10;
  undefined *puVar11;
  long lVar12;
  uint *puVar13;
  long lVar14;
  uint local_a0;
  uint uStack_9c;
  undefined4 uStack_98;
  int iStack_94;
  undefined4 uStack_90;
  undefined4 uStack_8c;
  undefined4 uStack_88;
  undefined4 local_84;
  undefined8 local_80;
  long local_78;
  
  puVar11 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar2 = tpidr_el0;
  local_78 = *(long *)(lVar2 + 0x28);
  if (param_1 == (undefined8 *)0x0) {
    ais_log(0,3,"%s:%d %s Null param passed in for handle\n","vfe_device_open",0x1dd,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar5 = 0x1d;
    goto LAB_0010aaec;
  }
  bVar3 = param_2 == -0x5eae801f;
  uVar9 = (ulong)bVar3;
  if (*(int *)(&DAT_00112528 + uVar9 * 4) != 0) {
    ais_log(0,3,"%s:%d %s VFE%d driver already opened\n","vfe_device_open",0x244,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar9);
    *param_1 = 0;
    uVar5 = 0x2f;
    goto LAB_0010aaec;
  }
  ais_log(0,5,"%s:%d %s Open VFE%d device\n","vfe_device_open",0x1e9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),uVar9);
  puVar6 = (undefined8 *)CameraAllocate(0xd,0x4e0);
  if (puVar6 == (undefined8 *)0x0) {
    uVar5 = 2;
    goto LAB_0010aaec;
  }
  std_memset(puVar6,0,0x4e0);
  *(uint *)((long)puVar6 + 0x24) = (uint)bVar3;
  iVar4 = CameraPlatformGetFd(0,uVar9);
  piVar8 = (int *)(puVar6 + 4);
  *piVar8 = iVar4;
  if (iVar4 < 1) {
    ais_log(0,3,"%s:%d %s cannot get vfe %d fd %d\n","vfe_device_open",0x1fa,
            *(undefined8 *)(puVar11 + 0x18),(uint)bVar3,iVar4);
    *piVar8 = 0;
    ais_log(0,3,"%s:%d %s vfe %d subdev opened fd = %d\n","vfe_device_open",0x1ff,
            *(undefined8 *)(puVar11 + 0x18),bVar3,0);
  }
  else {
    ais_log(0,3,"%s:%d %s vfe %d subdev opened fd = %d\n","vfe_device_open",0x1ff,
            *(undefined8 *)(puVar11 + 0x18),bVar3,iVar4);
    uVar7 = DAT_00104bd0;
    bVar3 = false;
    lVar14 = 0;
    puVar13 = (uint *)((long)puVar6 + 0x2a4);
    lVar12 = 5;
    *puVar6 = vfe_device_control;
    puVar6[1] = vfe_device_close;
    puVar6[2] = vfe_device_register_callback;
    local_80 = 0;
    uStack_98 = 0;
    iStack_94 = 0;
    uStack_88 = 0;
    local_84 = 0;
    do {
      uVar10 = (int)lVar12 - 5;
      local_a0 = uVar10 | *(int *)((long)puVar6 + 0x24) << 4;
      uStack_9c = local_a0 | 0x10000;
      puVar13[-1] = local_a0;
      *puVar13 = uStack_9c;
      uStack_98 = CONCAT31(uStack_98._1_3_,4);
      uStack_90 = (undefined4)uVar7;
      uStack_8c = (undefined4)((ulong)uVar7 >> 0x20);
      iVar4 = ioctl(*(int *)(puVar6 + 4),0xc02856dd,&local_a0);
      if (iVar4 < 0) {
        ais_log(0,3,"%s:%d %s VIDIOC_MSM_ISP_REQUEST_BUF_VER2[%d] error = %d\n",
                "vfe_device_request_buffer_queues",0xe3,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar10,iVar4);
        bVar3 = true;
      }
      else {
        lVar1 = 4;
        if (lVar14 != 0) {
          lVar1 = lVar12;
        }
        piVar8[lVar1 + 2] = iStack_94;
      }
      puVar11 = PTR_AIS_LOG_LVL_STR_00111268;
      lVar14 = lVar14 + 1;
      lVar12 = lVar12 + 1;
      puVar13 = puVar13 + 0x24;
    } while (lVar14 != 4);
    if (bVar3) {
      ais_log(0,3,"%s:%d %s Failed to initialize vfe buffer queues from kernel\n","vfe_device_open",
              0x20b,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    }
    else {
      iStack_94 = 0;
      uStack_90 = 0;
      uStack_9c = 0;
      uStack_98 = 0;
      local_84 = 0;
      uStack_8c = 0;
      uStack_88 = 0;
      local_a0 = 0x1dff;
      iVar4 = ioctl(*piVar8,0x4020565a,&local_a0);
      puVar11 = PTR_AIS_LOG_LVL_STR_00111268;
      if (-1 < iVar4) {
        if (puVar6[0xc] == 0) {
          iVar4 = CameraCreateThread(3,0,vfe_event_thread_proc,piVar8,0,"VFE_IST_Proc");
          if (iVar4 != 0) {
            ais_log(0,3,"%s:%d %s Create vfe_worker_thread_proc thread failed for VFE %d\n",
                    "vfe_start_event_thread",0x26c,*(undefined8 *)(puVar11 + 0x18),
                    *(undefined4 *)((long)puVar6 + 0x24));
            ais_log(0,3,"%s:%d %s VFE%d: Failed to create VFE IST processing thread.\n",
                    "vfe_device_open",0x218,*(undefined8 *)(puVar11 + 0x18),
                    *(undefined4 *)((long)puVar6 + 0x24));
            goto LAB_0010aa94;
          }
        }
        else {
          ais_log(0,6,"%s:%d %s Thread already started for VFE %d\n","vfe_start_event_thread",0x271,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30),
                  *(undefined4 *)((long)puVar6 + 0x24));
        }
        *param_1 = puVar6;
        uVar7 = *(undefined8 *)(puVar11 + 0x28);
        lVar14 = (ulong)*(uint *)((long)puVar6 + 0x24) * 4;
        *(int *)(&DAT_00112528 + lVar14) = *(int *)(&DAT_00112528 + lVar14) + 1;
        ais_log(0,5,"%s:%d %s VFE%d: VFE device opened!\n","vfe_device_open",0x225,uVar7,
                *(undefined4 *)((long)puVar6 + 0x24));
        uVar5 = 0;
        goto LAB_0010aaec;
      }
      ais_log(0,3,"%s:%d %s Failed to %s_event - rc=%d\n","vfe_event_subscribe",0x13d,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"subscribe",iVar4);
    }
  }
LAB_0010aa94:
  ais_log(0,3,"%s:%d %s VFE%d: VFE open failed, clean up now.\n","vfe_device_open",0x22a,
          *(undefined8 *)(puVar11 + 0x18));
  *param_1 = 0;
  uVar5 = vfe_device_cleanup(puVar6);
  ais_log(0,3,"%s:%d %s VFE%d: VFE open failed, finished clean up.\n","vfe_device_open",0x231,
          *(undefined8 *)(puVar11 + 0x18));
LAB_0010aaec:
  if (*(long *)(lVar2 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


// ==== FUNC vfe_device_cleanup @ 0010ac9c (fileoff-ish base 00100000)

void vfe_device_cleanup(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 uVar4;
  undefined4 local_58;
  undefined8 local_54;
  undefined8 local_4c;
  undefined8 local_44;
  undefined4 local_3c;
  long local_38;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  if (param_1 == 0) {
    ais_log(0,3,"%s:%d %s Invalid device handle\n","vfe_device_cleanup",0x14e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    CameraFree(0xd,0);
    ais_log(0,3,"%s:%d %s Failed to cleanup VFE driver.\n","vfe_device_cleanup",0x198,
            *(undefined8 *)(puVar2 + 0x18));
    uVar4 = 0x2c;
  }
  else {
    if (*(int *)(param_1 + 0x20) != 0) {
      local_4c = 0;
      local_54 = 0;
      local_3c = 0;
      local_44 = 0;
      local_58 = 0x1dff;
      iVar3 = ioctl(*(int *)(param_1 + 0x20),0x4020565b,&local_58);
      if (iVar3 < 0) {
        ais_log(0,3,"%s:%d %s Failed to %s_event - rc=%d\n","vfe_event_subscribe",0x13d,
                *(undefined8 *)(puVar2 + 0x18),"unsubscribe",iVar3);
      }
      close(*(int *)(param_1 + 0x20));
      CameraPlatformClearFd(0,*(undefined4 *)(param_1 + 0x24));
    }
    CameraFree(0xd,param_1);
    ais_log(0,6,"%s:%d %s VFE driver cleanup successful.\n","vfe_device_cleanup",0x194,
            *(undefined8 *)(puVar2 + 0x30));
    uVar4 = 0;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}


// ==== FUNC idx_to_vfe_output_path @ 0010ae00 (fileoff-ish base 00100000)

int idx_to_vfe_output_path(int param_1)

{
  int iVar1;
  
  iVar1 = 4;
  if (param_1 != 0) {
    iVar1 = param_1 + 5;
  }
  return iVar1;
}


// ==== FUNC vfe_process_event @ 0010ae14 (fileoff-ish base 00100000)

void vfe_process_event(int *param_1)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  char *pcVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  code *pcVar7;
  uint uVar8;
  long lVar9;
  ulong local_c0;
  long lStack_b8;
  long local_b0;
  long lStack_a8;
  long local_a0;
  undefined8 uStack_98;
  ulong local_90;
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
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
  local_40 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  local_90 = 0;
  lStack_b8 = 0;
  local_c0 = 0;
  lStack_a8 = 0;
  local_b0 = 0;
  iVar3 = ioctl(*param_1,0x80885659,&local_c0);
  if (iVar3 < 0) {
    ais_log(0,3,"%s:%d %s %s - Invalid Event!\n","vfe_process_event",0x2ea,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"vfe_process_event");
    goto LAB_0010b0b8;
  }
  memset(param_1 + 0x14,0,0x230);
  param_1[0x16] = param_1[1];
  if ((uint)local_c0 < 0x8000100) {
    uVar8 = 0;
    uVar1 = (uint)local_c0;
  }
  else {
    uVar8 = (uint)local_c0 & 3;
    uVar1 = (uint)local_c0 & 0xffffff00;
    local_c0 = local_c0 & 0xffffffffffffff00;
  }
  if ((int)uVar1 < 0x8000100) {
    if (uVar1 == 0x8000009) {
      pcVar4 = "%s:%d %s VFE %d - ISP_EVENT_IOMMU_P_FAULT\n";
      uVar6 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
      uVar5 = 0x29f;
    }
    else {
      if (uVar1 != 0x800000a) {
LAB_0010afb0:
        ais_log(0,3,"%s:%d %s VFE %d - Unknown event %d\n","vfe_process_event",0x2de,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
        pcVar7 = *(code **)(param_1 + 0xc);
        goto joined_r0x0010afe0;
      }
      pcVar4 = "%s:%d %s VFE %d - ISP_EVENT_ERROR\n";
      uVar6 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
      uVar5 = 0x2a4;
    }
    ais_log(0,3,pcVar4,"vfe_process_event",uVar5,uVar6);
    pcVar7 = *(code **)(param_1 + 0xc);
  }
  else {
    if (uVar1 == 0x8000100) {
      param_1[0x14] = 4;
      lVar9 = local_b0 * 1000 + lStack_b8 * 1000000000;
      *(long *)(param_1 + 0x1e) = lVar9;
      *(long *)(param_1 + 0x22) = lStack_a8 * 1000000000 + local_a0 * 1000;
      *(long *)(param_1 + 0x20) = lVar9;
      iVar3 = 4;
      if ((local_90 & 0xf) != 0) {
        iVar3 = ((uint)local_90 & 0xf) + 5;
      }
      param_1[0x18] = iVar3;
      param_1[0x1a] = (int)uStack_88._4_1_;
    }
    else {
      if (uVar1 != 0x8000300) goto LAB_0010afb0;
      ais_log(0,6,"%s:%d %s VFE %d - ISP_EVENT_SOF\n","vfe_process_event",0x2a9,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30));
      param_1[0x14] = 0x18;
      *(long *)(param_1 + 0x1a) = lStack_a8 * 1000000000 + local_a0 * 1000;
      param_1[0x18] = uVar8;
    }
    param_1[0x19] = (int)uStack_98;
    pcVar7 = *(code **)(param_1 + 0xc);
  }
joined_r0x0010afe0:
  if (pcVar7 != (code *)0x0) {
    (*pcVar7)(*(undefined8 *)(param_1 + 0xe),param_1[0x14],0x228,param_1 + 0x16);
  }
LAB_0010b0b8:
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC vfe_event_thread_proc @ 0010b0e0 (fileoff-ish base 00100000)

void vfe_event_thread_proc(uint *param_1)

{
  char cVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  undefined8 uVar5;
  pollfd local_50;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  local_50.fd = 0;
  local_50.events = 0;
  local_50.revents = 0;
  if (param_1 == (uint *)0x0) {
    ais_log(0,3,"%s:%d %s vfe_worker_thread_proc thread has NULL context\n","vfe_event_thread_proc",
            0x304,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar5 = 0xffffffff;
  }
  else {
    local_50.events = 0;
    local_50.revents = 0;
    local_50.fd = *param_1;
    cVar1 = (char)param_1[0x12];
    while (cVar1 == '\0') {
      while( true ) {
        local_50.events = 0x43;
        iVar4 = poll(&local_50,1,-1);
        if (iVar4 < 1) break;
        vfe_process_event(param_1);
        if ((char)param_1[0x12] != '\0') goto LAB_0010b198;
      }
      ais_log(0,3,"%s:%d %s %s: poll failed %d\n","vfe_event_thread_proc",0x311,
              *(undefined8 *)(puVar3 + 0x18),"vfe_event_thread_proc",iVar4);
      cVar1 = (char)param_1[0x12];
    }
LAB_0010b198:
    ais_log(0,6,"%s:%d %s VFE %d Event thread is exiting...\n","vfe_event_thread_proc",0x318,
            *(undefined8 *)(puVar3 + 0x30),param_1[1]);
    uVar5 = 0;
  }
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar5);
  }
  return;
}


// ==== FUNC vfe_device_control @ 0010b220 (fileoff-ish base 00100000)

void vfe_device_control(long param_1,uint param_2,uint *param_3,int param_4,uint *param_5,
                       int param_6,undefined4 *param_7)

{
  undefined1 *puVar1;
  undefined4 *puVar2;
  ulong uVar3;
  bool bVar4;
  uint uVar5;
  uint uVar6;
  long lVar7;
  undefined *puVar8;
  int iVar9;
  undefined8 uVar10;
  char *pcVar11;
  undefined8 uVar12;
  uint uVar13;
  undefined4 uVar14;
  ulong uVar15;
  long lVar16;
  uint uVar17;
  long lVar18;
  uint *puVar19;
  long lVar20;
  undefined8 local_7c0;
  undefined8 uStack_7b8;
  undefined8 local_7b0;
  undefined4 uStack_7a8;
  undefined4 uStack_7a4;
  undefined4 uStack_7a0;
  undefined4 local_79c;
  undefined4 uStack_798;
  uint uStack_794;
  undefined4 uStack_790;
  undefined4 uStack_78c;
  undefined8 uStack_788;
  undefined8 local_780;
  undefined8 uStack_778;
  undefined8 uStack_770;
  undefined8 uStack_768;
  undefined8 local_760;
  undefined8 uStack_758;
  undefined8 uStack_750;
  undefined8 uStack_748;
  undefined8 local_740;
  undefined8 uStack_738;
  undefined8 uStack_730;
  undefined4 uStack_728;
  undefined4 local_724;
  undefined4 uStack_720;
  undefined8 uStack_71c;
  long local_68;
  
  lVar7 = tpidr_el0;
  local_68 = *(long *)(lVar7 + 0x28);
  if (((param_1 == 0) || ((param_3 == (uint *)0x0 && (0 < param_4)))) ||
     ((param_5 == (uint *)0x0 && (0 < param_6)))) {
    uVar10 = 0x1d;
    goto switchD_0010b324_caseD_3;
  }
  if (param_7 != (undefined4 *)0x0) {
    *param_7 = 0;
  }
  puVar8 = PTR_AIS_LOG_LVL_STR_00111268;
  ais_log(0,8,"%s:%d %s VFE%d: VFE Driver Processing %s command.\n","vfe_device_control",0x3ca,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x40),*(undefined4 *)(param_1 + 0x24),
          PTR_vfeCommandIDtoString_00111280 + (ulong)param_2 * 0x50);
  uVar10 = 0;
  switch(param_2) {
  case 1:
    local_7c0 = 1;
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc00856cf,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s smmu attach error = %d\n";
      uVar10 = 0x3e9;
LAB_0010baac:
      ais_log(0,3,pcVar11,"vfe_device_control",uVar10,uVar12,iVar9);
      uVar10 = 1;
      goto switchD_0010b324_caseD_3;
    }
    break;
  case 2:
    local_7c0 = 0x100000000;
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc00856cf,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s smmu detach error = %d\n";
      uVar10 = 0x3f7;
      goto LAB_0010baac;
    }
    break;
  case 3:
  case 0x15:
    goto switchD_0010b324_caseD_3;
  default:
    ais_log(0,3,"%s:%d %s VFE%d: VFE_DRV_IOCTL(%s)(%d): unexpect command(%d) arg\n",
            "vfe_device_control",0x5e5,*(undefined8 *)(puVar8 + 0x18),
            *(undefined4 *)(param_1 + 0x24),
            "vendor/fibocom/common/ais/SecurityLibs/../SecurityLibs/Core/CameraPlatform/vfe_device.c"
            ,0x5e5,param_2);
    uVar10 = 0x14;
    goto switchD_0010b324_caseD_3;
  case 5:
    local_79c = 0;
    uStack_798 = 0;
    uStack_7a0 = 0;
    uStack_7b8 = 0;
    local_7c0 = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    if (param_4 != 8) goto LAB_0010b784;
    uStack_798 = 0;
    uStack_7a0 = 0;
    uStack_7b8 = 0;
    local_7c0 = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    uVar13 = param_3[1];
    bVar4 = (uVar13 & 1) != 0;
    if (bVar4) {
      local_7c0 = CONCAT44(*(undefined4 *)(param_1 + 0x50),1);
    }
    uVar15 = (ulong)bVar4;
    if ((uVar13 >> 1 & 1) == 0) {
      if ((uVar13 >> 2 & 1) == 0) goto LAB_0010b964;
LAB_0010b9dc:
      uVar3 = uVar15 << 2;
      uVar17 = (int)uVar15 + 1;
      uVar15 = (ulong)uVar17;
      *(undefined4 *)(((ulong)&local_7c0 | uVar3) + 4) = *(undefined4 *)(param_1 + 0x170);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      if ((uVar13 >> 3 & 1) != 0) goto LAB_0010b9f8;
LAB_0010b968:
      if ((uVar13 >> 4 & 1) == 0) goto LAB_0010b96c;
LAB_0010ba14:
      lVar16 = uVar15 * 4;
      uVar17 = (int)uVar15 + 1;
      uVar15 = (ulong)uVar17;
      *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 800);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      if ((uVar13 >> 5 & 1) != 0) goto LAB_0010ba30;
LAB_0010b970:
      if ((uVar13 >> 6 & 1) == 0) goto LAB_0010b974;
LAB_0010ba4c:
      lVar16 = uVar15 * 4;
      uVar17 = (int)uVar15 + 1;
      uVar15 = (ulong)uVar17;
      *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 0x3b0);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
    }
    else {
      uVar3 = uVar15 << 2;
      uVar15 = (ulong)(bVar4 + 1);
      *(undefined4 *)(((ulong)&local_7c0 | uVar3) + 4) = *(undefined4 *)(param_1 + 0xe0);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)(bVar4 + 1));
      if ((uVar13 >> 2 & 1) != 0) goto LAB_0010b9dc;
LAB_0010b964:
      if ((uVar13 >> 3 & 1) == 0) goto LAB_0010b968;
LAB_0010b9f8:
      lVar16 = uVar15 * 4;
      uVar17 = (int)uVar15 + 1;
      uVar15 = (ulong)uVar17;
      *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 0x200);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      if ((uVar13 >> 4 & 1) != 0) goto LAB_0010ba14;
LAB_0010b96c:
      if ((uVar13 >> 5 & 1) == 0) goto LAB_0010b970;
LAB_0010ba30:
      lVar16 = uVar15 * 4;
      uVar17 = (int)uVar15 + 1;
      uVar15 = (ulong)uVar17;
      *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 800);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      if ((uVar13 >> 6 & 1) != 0) goto LAB_0010ba4c;
LAB_0010b974:
      uVar17 = (uint)uVar15;
    }
    if ((char)uVar13 < '\0') {
      uVar17 = (int)uVar15 + 1;
      *(undefined4 *)((long)&local_7c0 + uVar15 * 4 + 4) = *(undefined4 *)(param_1 + 0x440);
      local_7c0._1_7_ = (undefined7)((ulong)local_7c0 >> 8);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
    }
    if ((uVar13 >> 8 & 1) != 0) {
      *(undefined4 *)((long)&local_7c0 + (ulong)uVar17 * 4 + 4) = *(undefined4 *)(param_1 + 0x4d0);
      local_7c0._1_7_ = (undefined7)((ulong)local_7c0 >> 8);
      local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17 + '\x01');
    }
    local_79c = 1;
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc02c56c5,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s start stream failed = %d\n";
      uVar10 = 0x41a;
      goto LAB_0010baac;
    }
    break;
  case 8:
    lVar20 = (long)(int)param_3[3];
    lVar16 = param_1 + 0x2a0;
    puVar1 = (undefined1 *)(lVar16 + lVar20 * 0x90 + 0x70);
    uStack_71c = 0;
    uStack_720 = 0;
    uStack_738 = 0;
    local_740 = 0;
    uStack_728 = 0;
    local_724 = 0;
    uStack_730 = 0;
    uStack_758 = 0;
    local_760 = 0;
    uStack_748 = 0;
    uStack_750 = 0;
    uStack_778 = 0;
    local_780 = 0;
    uStack_768 = 0;
    uStack_770 = 0;
    uStack_798 = 0;
    uStack_794 = 0;
    uStack_7a0 = 0;
    local_79c = 0;
    uStack_788 = 0;
    uStack_790 = 0;
    uStack_78c = 0;
    uStack_7b8 = 0;
    local_7c0 = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    if (param_3[3] == 0) {
      *puVar1 = 0;
      *(uint *)(param_1 + 0x2b4) = param_3[1] << 1;
      uVar13 = param_3[1] << 1;
    }
    else {
      *puVar1 = 1;
      *(uint *)(lVar16 + lVar20 * 0x90 + 0x14) = param_3[1];
      uVar13 = param_3[1];
    }
    lVar18 = lVar16 + lVar20 * 0x90;
    *(uint *)(lVar18 + 0x1c) = uVar13;
    puVar2 = (undefined4 *)(lVar18 + 0xc);
    switch(param_3[5]) {
    case 2:
      uVar14 = 0x59565955;
      break;
    case 3:
      uVar14 = 0x59555956;
      break;
    case 4:
      uVar14 = 0x55595659;
      break;
    default:
      ais_log(0,3,"%s:%d %s unsupported output format = %d\n","convertUserFmtToKernelFmt",0x36a,
              *(undefined8 *)(puVar8 + 0x18));
      goto LAB_0010bb54;
    case 7:
    case 0x18:
    case 0x19:
      uVar14 = 0x59455247;
      break;
    case 10:
      uVar14 = 0x3231564e;
      break;
    case 0xb:
      uVar14 = 0x3132564e;
      break;
    case 0xc:
      uVar14 = 0x3432564e;
      break;
    case 0xd:
      uVar14 = 0x3234564e;
      break;
    case 0x1e:
      uVar14 = 0x4745504a;
      break;
    case 0x20:
      uVar14 = 0x54454d51;
    }
    *puVar2 = uVar14;
LAB_0010bb54:
    if (param_3[3] == 0) {
      *puVar2 = 0x59455247;
    }
    if (param_3[4] < 4) {
      uVar14 = *(undefined4 *)(&DAT_00105b64 + (long)(int)param_3[4] * 4);
    }
    else {
      uVar14 = 0;
    }
    lVar16 = lVar16 + lVar20 * 0x90;
    *(undefined4 *)(lVar16 + 0x10) = uVar14;
    *(undefined4 *)(lVar16 + 0x74) = 3;
    *(undefined1 *)(lVar16 + 0x7c) = 1;
    *(uint *)(lVar16 + 0x18) = param_3[2];
    uVar13 = param_3[2];
    *(undefined8 *)(lVar16 + 0x24) = 0;
    *(undefined1 *)(lVar16 + 0x2c) = 0;
    *(uint *)(lVar16 + 0x20) = uVar13;
    *(undefined1 *)(lVar16 + 0x2d) = *(undefined1 *)((long)param_3 + 2);
    local_7c0 = CONCAT62(local_7c0._2_6_,0x100);
    local_7c0 = CONCAT71(local_7c0._1_7_,*(undefined1 *)((long)param_3 + 2));
    uStack_71c = CONCAT44(param_3[6],param_3[4]);
    ais_log(0,4,"%s:%d %s input_pix_clk = %u\n\n","vfe_device_control",0x4e5,
            *(undefined8 *)(puVar8 + 0x20));
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc0ac56c7,&local_7c0);
    uVar10 = 0;
    if (-1 < iVar9) goto switchD_0010b324_caseD_3;
    uVar12 = *(undefined8 *)(puVar8 + 0x18);
    pcVar11 = "%s:%d %s %s: VFE_CMD_ID_ISP_INPUT_CFG error = %d\n";
    uVar10 = 0x4e8;
    goto LAB_0010bc40;
  case 10:
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc09056c4,param_1 + (long)(int)*param_3 * 0x90 + 0x2a0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s %s: VFE_CMD_ID_ISP_REQUEST_STREAM error = %d\n";
      uVar10 = 0x4f5;
      goto LAB_0010bc40;
    }
    break;
  case 0xb:
    local_7c0 = CONCAT44(local_7c0._4_4_,*(undefined4 *)(param_1 + (long)(int)*param_3 * 0x90 + 800)
                        );
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc00456c6,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s %s: VFE_CMD_ID_RELEASE_STREAM error = %d\n";
      uVar10 = 0x51b;
      goto LAB_0010bc40;
    }
    break;
  case 0xc:
    memset((void *)((long)&uStack_7b8 + 4),0,0x740);
    lVar16 = param_1 + (long)(int)*param_3 * 0x90;
    local_7b0 = CONCAT44(local_7b0._4_4_,*(undefined4 *)(lVar16 + 0x2a4));
    uStack_7b8 = CONCAT44(uStack_7b8._4_4_,*(undefined4 *)(lVar16 + 800));
    local_7c0 = CONCAT44(param_3[1],1);
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc74c56cd,&local_7c0);
    uVar10 = 0;
    if (-1 < iVar9) goto switchD_0010b324_caseD_3;
    uVar12 = *(undefined8 *)(puVar8 + 0x18);
    pcVar11 = "%s:%d %s %s: VFE_CMD_ID_ISP_UPDATE_STREAM error = %d\n";
    uVar10 = 0x50b;
LAB_0010bc40:
    ais_log(0,3,pcVar11,"vfe_device_control",uVar10,uVar12,"vfe_device_control",iVar9);
    uVar10 = 1;
    goto switchD_0010b324_caseD_3;
  case 0xd:
    local_7c0 = CONCAT44(local_7c0._4_4_,*(undefined4 *)(param_1 + (ulong)*param_3 * 4 + 0x28));
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc00456e0,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s flush queue to kernel failed\n";
      uVar10 = 0x5dd;
LAB_0010b76c:
      ais_log(0,3,pcVar11,"vfe_device_control",uVar10,uVar12);
      uVar10 = 1;
      goto switchD_0010b324_caseD_3;
    }
    break;
  case 0x1d:
    if (param_6 == 4) {
      uVar10 = 0;
      if (param_7 != (undefined4 *)0x0) {
        *param_7 = 4;
      }
      goto switchD_0010b324_caseD_3;
    }
    goto LAB_0010b784;
  case 0x1e:
    if (param_4 == 4) {
      uStack_798 = 0;
      uStack_7a0 = 0;
      uStack_7b8 = 0;
      local_7c0 = 0;
      uStack_7a8 = 0;
      uStack_7a4 = 0;
      local_7b0 = 0;
      uVar13 = *param_3;
      bVar4 = (uVar13 & 1) != 0;
      if (bVar4) {
        local_7c0 = CONCAT44(*(undefined4 *)(param_1 + 0x50),1);
      }
      uVar15 = (ulong)bVar4;
      if ((uVar13 >> 1 & 1) == 0) {
        if ((uVar13 >> 2 & 1) == 0) goto LAB_0010b808;
LAB_0010b89c:
        uVar3 = uVar15 << 2;
        uVar17 = (int)uVar15 + 1;
        uVar15 = (ulong)uVar17;
        *(undefined4 *)(((ulong)&local_7c0 | uVar3) + 4) = *(undefined4 *)(param_1 + 0x170);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
        if ((uVar13 >> 3 & 1) != 0) goto LAB_0010b8b8;
LAB_0010b80c:
        if ((uVar13 >> 4 & 1) == 0) goto LAB_0010b810;
LAB_0010b8d4:
        lVar16 = uVar15 * 4;
        uVar17 = (int)uVar15 + 1;
        uVar15 = (ulong)uVar17;
        *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 800);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
        if ((uVar13 >> 5 & 1) != 0) goto LAB_0010b8f0;
LAB_0010b814:
        if ((uVar13 >> 6 & 1) == 0) goto LAB_0010b818;
LAB_0010b90c:
        lVar16 = uVar15 * 4;
        uVar17 = (int)uVar15 + 1;
        uVar15 = (ulong)uVar17;
        *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 0x3b0);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      }
      else {
        uVar3 = uVar15 << 2;
        uVar15 = (ulong)(bVar4 + 1);
        *(undefined4 *)(((ulong)&local_7c0 | uVar3) + 4) = *(undefined4 *)(param_1 + 0xe0);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)(bVar4 + 1));
        if ((uVar13 >> 2 & 1) != 0) goto LAB_0010b89c;
LAB_0010b808:
        if ((uVar13 >> 3 & 1) == 0) goto LAB_0010b80c;
LAB_0010b8b8:
        lVar16 = uVar15 * 4;
        uVar17 = (int)uVar15 + 1;
        uVar15 = (ulong)uVar17;
        *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 0x200);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
        if ((uVar13 >> 4 & 1) != 0) goto LAB_0010b8d4;
LAB_0010b810:
        if ((uVar13 >> 5 & 1) == 0) goto LAB_0010b814;
LAB_0010b8f0:
        lVar16 = uVar15 * 4;
        uVar17 = (int)uVar15 + 1;
        uVar15 = (ulong)uVar17;
        *(undefined4 *)((long)&local_7c0 + lVar16 + 4) = *(undefined4 *)(param_1 + 800);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
        if ((uVar13 >> 6 & 1) != 0) goto LAB_0010b90c;
LAB_0010b818:
        uVar17 = (uint)uVar15;
      }
      if ((char)uVar13 < '\0') {
        uVar17 = (int)uVar15 + 1;
        *(undefined4 *)((long)&local_7c0 + uVar15 * 4 + 4) = *(undefined4 *)(param_1 + 0x440);
        local_7c0._1_7_ = (undefined7)((ulong)local_7c0 >> 8);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17);
      }
      if ((uVar13 >> 8 & 1) != 0) {
        *(undefined4 *)((long)&local_7c0 + (ulong)uVar17 * 4 + 4) = *(undefined4 *)(param_1 + 0x4d0)
        ;
        local_7c0._1_7_ = (undefined7)((ulong)local_7c0 >> 8);
        local_7c0 = CONCAT71(local_7c0._1_7_,(char)uVar17 + '\x01');
      }
      local_79c = 0;
      iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc02c56c5,&local_7c0);
      uVar10 = 0;
      if (-1 < iVar9) goto switchD_0010b324_caseD_3;
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s stop stream failed = %d\n";
      uVar10 = 0x441;
      goto LAB_0010baac;
    }
    goto LAB_0010b784;
  case 0x20:
    uStack_790 = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    uStack_798 = 0;
    uStack_794 = 0;
    uStack_7a0 = 0;
    local_79c = 0;
    uStack_7b8 = 0;
    local_7c0 = 0;
    if (param_4 == 0x50) {
      uStack_798 = 0;
      uStack_7a0 = 0;
      local_79c = 0;
      uStack_7a8 = 0;
      uStack_7a4 = 0;
      local_7b0 = 0;
      uStack_7b8 = 0;
      uVar13 = *param_3;
      uVar17 = param_3[1];
      uVar15 = 0;
      local_7c0 = CONCAT44(uVar17,*(undefined4 *)(param_1 + (ulong)uVar13 * 4 + 0x28));
      uStack_794 = 1;
      uVar5 = param_3[2];
      uVar6 = param_3[8];
      puVar19 = (uint *)&local_7b0;
      do {
        puVar19[-2] = uVar5;
        puVar19[-1] = 0;
        *puVar19 = uVar6;
        uVar15 = uVar15 + 1;
        puVar19 = puVar19 + 3;
      } while (uVar15 < uStack_794);
      uStack_790 = 1;
      ais_log(0,6,"%s:%d %s enqueue output %d buffer idx %d fd 0x%x\n","vfe_device_control",0x585,
              *(undefined8 *)(puVar8 + 0x30),(ulong)uVar13,uVar17,(undefined4)uStack_7b8);
      iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc03456c2,&local_7c0);
      uVar10 = 0;
      if (-1 < iVar9) goto switchD_0010b324_caseD_3;
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s queue buf to kernel failed\n";
      uVar10 = 0x589;
      goto LAB_0010b76c;
    }
LAB_0010b784:
    uVar10 = 0xe;
    goto switchD_0010b324_caseD_3;
  case 0x21:
    uStack_790 = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    uStack_798 = 0;
    uStack_794 = 0;
    uStack_7a0 = 0;
    local_79c = 0;
    uStack_7b8 = 0;
    local_7c0 = 0;
    if (param_6 != 0x50) goto LAB_0010b784;
    uStack_794 = 0;
    uStack_790 = 0;
    uStack_798 = 0;
    uStack_7a0 = 0;
    local_79c = 0;
    uStack_7a8 = 0;
    uStack_7a4 = 0;
    local_7b0 = 0;
    uStack_7b8 = 0;
    local_7c0 = CONCAT44(param_5[1],*(undefined4 *)(param_1 + (ulong)*param_5 * 4 + 0x28));
    iVar9 = ioctl(*(int *)(param_1 + 0x20),0xc03456d5,&local_7c0);
    if (iVar9 < 0) {
      uVar12 = *(undefined8 *)(puVar8 + 0x18);
      pcVar11 = "%s:%d %s dequeue buf to kernel failed\n\n";
      uVar10 = 0x59f;
      goto LAB_0010b76c;
    }
    break;
  case 0x22:
    if (param_4 != 4) goto LAB_0010b784;
  }
  uVar10 = 0;
switchD_0010b324_caseD_3:
  if (*(long *)(lVar7 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar10);
  }
  return;
}


// ==== FUNC vfe_device_close @ 0010bc58 (fileoff-ish base 00100000)

ulong vfe_device_close(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  ulong uVar4;
  undefined8 uVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  ulong uVar9;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  if (param_1 == 0) {
    ais_log(0,3,"%s:%d %s Invalid device handle\n","vfe_device_close",0x1ad,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar9 = 0x2c;
  }
  else if (*(int *)(&DAT_00112528 + (ulong)*(uint *)(param_1 + 0x24) * 4) == 0) {
    ais_log(0,6,"%s:%d %s vfe_device already closed or not opened.\n","vfe_device_close",0x1b5,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30));
    uVar9 = 0x1a;
  }
  else {
    iVar3 = *(int *)(&DAT_00112528 + (ulong)*(uint *)(param_1 + 0x24) * 4) + -1;
    *(int *)(&DAT_00112528 + (ulong)*(uint *)(param_1 + 0x24) * 4) = iVar3;
    puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
    if (iVar3 == 0) {
      ais_log(0,6,"%s:%d %s VFE%d: In vfe_device_close.\n","vfe_device_close",0x1ba,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x30),*(undefined4 *)(param_1 + 0x24));
      if (*(long *)(param_1 + 0x60) == 0) {
        ais_log(0,3,"%s:%d %s VFE %d: IST processing thread handle is null.\n",
                "vfe_stop_event_thread",0x33a,*(undefined8 *)(puVar2 + 0x18),
                *(undefined4 *)(param_1 + 0x24));
        ais_log(0,3,"%s:%d %s VFE%d: VFE driver Failed to stop VEF IST Thread.\n","vfe_device_close"
                ,0x1bf,*(undefined8 *)(puVar2 + 0x18),*(undefined4 *)(param_1 + 0x24));
      }
      else {
        *(undefined1 *)(param_1 + 0x68) = 1;
        CameraReleaseThread();
        *(undefined8 *)(param_1 + 0x60) = 0;
      }
      uVar9 = 0;
      local_60 = 0;
      uStack_78 = 0;
      local_80 = 0;
      uStack_68 = 0;
      uStack_70 = 0;
      do {
        iVar3 = *(int *)(param_1 + 0x28 + uVar9 * 4);
        uStack_78 = CONCAT44(iVar3,(undefined4)uStack_78);
        if (iVar3 != 0) {
          iVar3 = ioctl(*(int *)(param_1 + 0x20),0xc01456c3,&local_80);
          if (iVar3 < 0) {
            uVar8 = *(undefined8 *)(puVar2 + 0x18);
            uVar5 = 3;
            uVar7 = 0x101;
            pcVar6 = "%s:%d %s VIDIOC_MSM_ISP_RELEASE_BUFQ[%d] error = %d\n";
          }
          else {
            *(undefined4 *)(param_1 + 0x28 + uVar9 * 4) = 0;
            uVar8 = *(undefined8 *)(puVar2 + 0x28);
            uVar5 = 5;
            uVar7 = 0x107;
            pcVar6 = "%s:%d %s VIDIOC_MSM_ISP_RELEASE_BUFQ[%d] success hdnl = 0x%08x\n";
            iVar3 = uStack_78._4_4_;
          }
          ais_log(0,uVar5,pcVar6,"vfe_device_release_buffer_queues",uVar7,uVar8,uVar9 & 0xffffffff,
                  iVar3);
        }
        uVar9 = uVar9 + 1;
      } while (uVar9 != 4);
      uVar4 = vfe_device_cleanup(param_1);
      uVar9 = uVar4 & 0xffffffff;
      if ((int)uVar4 == 0) {
        uVar8 = *(undefined8 *)(puVar2 + 0x28);
        pcVar6 = "%s:%d %s VFE: VFE driver closed successfully.\n";
        uVar5 = 5;
        uVar7 = 0x1c7;
      }
      else {
        uVar8 = *(undefined8 *)(puVar2 + 0x18);
        pcVar6 = "%s:%d %s VFE: Failed to close VFE driver.\n";
        uVar5 = 3;
        uVar7 = 0x1cb;
        uVar4 = 0;
      }
      ais_log(uVar4,uVar5,pcVar6,"vfe_device_close",uVar7,uVar8);
    }
    else {
      uVar9 = 0;
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
}


// ==== FUNC vfe_device_register_callback @ 0010bee0 (fileoff-ish base 00100000)

undefined8 vfe_device_register_callback(long param_1,undefined8 param_2,undefined8 param_3)

{
  if (param_1 == 0) {
    return 0x1d;
  }
  *(undefined8 *)(param_1 + 0x50) = param_2;
  *(undefined8 *)(param_1 + 0x58) = param_3;
  return 0;
}


// ==== FUNC ais_config_csi_initialize @ 0010befc (fileoff-ish base 00100000)

int ais_config_csi_initialize(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined *puVar2;
  int iVar3;
  long *plVar4;
  long lVar5;
  
  if (param_1 == 0) {
    iVar3 = 0xe;
  }
  else {
    plVar4 = (long *)CameraAllocate(3,0x70);
    if (plVar4 == (long *)0x0) {
      ais_log(0,3,"%s:%d %s Failed to allocate context\n","ais_config_csi_initialize",0x91,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      iVar3 = 2;
    }
    else {
      std_memset(plVar4,0,0x70);
      plVar1 = plVar4 + 1;
      iVar3 = CameraDeviceOpen(param_2,0xa1500c51,plVar1);
      puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
      ais_log(0,5,"%s:%d %s open mipiCsi2Handle %p\n","ais_config_csi_initialize",0x97,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),plVar4[1]);
      if (iVar3 == 0) {
        iVar3 = CameraDeviceRegisterCallback(plVar4[1],csi_device_callback,plVar4);
        if (iVar3 == 0) {
          *(undefined **)(param_1 + 0x4d0) = PTR_ais_config_csi_uninitialize_00111288;
          *(code **)(param_1 + 0x4d8) = ais_config_csi_power_suspend;
          *(code **)(param_1 + 0x4e0) = ais_config_csi_power_resume;
          *(undefined **)(param_1 + 0x4e8) = PTR_ais_config_csi_00111290;
          *(undefined **)(param_1 + 0x4f0) = PTR_ais_start_csi_00111298;
          puVar2 = PTR_ais_stop_csi_001112a0;
          *(long **)(param_1 + 0x4b8) = plVar4;
          *(undefined **)(param_1 + 0x4f8) = puVar2;
          *plVar4 = param_1;
          return 0;
        }
        ais_log(0,3,"%s:%d %s Registercallback mipicsi failed with rc %d \n",
                "ais_config_csi_initialize",0x9d,*(undefined8 *)(puVar2 + 0x18),iVar3);
        lVar5 = *plVar1;
      }
      else {
        ais_log(0,3,"%s:%d %s %s failed to open mipi device rc %d \n","ais_config_csi_initialize",
                0x98,*(undefined8 *)(puVar2 + 0x18),"ais_config_csi_initialize",iVar3);
        lVar5 = *plVar1;
      }
      if (lVar5 != 0) {
        ais_log(0,5,"%s:%d %s close mipiCsi2Handle %p\n","ais_config_csi_uninitialize",0xbc,
                *(undefined8 *)(puVar2 + 0x28));
        CameraDeviceClose(*plVar1);
        *plVar1 = 0;
      }
      CameraFree(3,plVar4);
    }
  }
  return iVar3;
}


// ==== FUNC csi_device_callback @ 0010c0f0 (fileoff-ish base 00100000)

undefined4 csi_device_callback(long *param_1,int param_2,int param_3,uint *param_4)

{
  long lVar1;
  undefined4 uVar2;
  undefined8 local_80;
  ulong uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  if (param_3 == 4) {
    if (param_1 == (long *)0x0) {
      ais_log(0,3,"%s:%d %s Received CSI %p callback %d with no payload\n","csi_device_callback",
              0x67,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),0);
      uVar2 = 0x1d;
    }
    else {
      uVar2 = 0;
      if (param_2 != 0) {
        if (param_2 == 1) {
          ais_log(0,3,"%s:%d %s Received CSID_MSG_ID_FATAL_ERROR\n","csi_device_callback",0x73,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
          local_40 = 0;
          uStack_58 = 0;
          local_60 = 0;
          uStack_48 = 0;
          uStack_50 = 0;
          uStack_68 = 0;
          uStack_70 = 0;
          local_80 = 2;
          uStack_78 = (ulong)*param_4;
          (**(code **)(*param_1 + 0x5c0))(*param_1,&local_80);
        }
        else {
          ais_log(0,3,"%s:%d %s Received unknown CSI msg id %d\n","csi_device_callback",0x7b,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),param_2);
        }
        uVar2 = 0;
      }
    }
  }
  else {
    ais_log(0,3,"%s:%d %s Received CSI callback with incorrect size=%d\n","csi_device_callback",0x62
            ,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),param_3);
    uVar2 = 0xe;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar2;
}


// ==== FUNC ais_config_csi_uninitialize @ 0010c264 (fileoff-ish base 00100000)

undefined8 ais_config_csi_uninitialize(long param_1)

{
  if (param_1 != 0) {
    if (*(long *)(param_1 + 8) != 0) {
      ais_log(0,5,"%s:%d %s close mipiCsi2Handle %p\n","ais_config_csi_uninitialize",0xbc,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28));
      CameraDeviceClose(*(undefined8 *)(param_1 + 8));
      *(undefined8 *)(param_1 + 8) = 0;
    }
    CameraFree(3,param_1);
  }
  return 0;
}


// ==== FUNC ais_config_csi_power_suspend @ 0010c2d4 (fileoff-ish base 00100000)

undefined8 ais_config_csi_power_suspend(void)

{
  return 0;
}


// ==== FUNC ais_config_csi_power_resume @ 0010c2dc (fileoff-ish base 00100000)

undefined8 ais_config_csi_power_resume(void)

{
  return 0;
}


// ==== FUNC ais_config_csi @ 0010c2e4 (fileoff-ish base 00100000)

int ais_config_csi(undefined8 param_1,long param_2)

{
  uint uVar1;
  uint uVar2;
  undefined4 uVar3;
  long lVar4;
  uint uVar5;
  long lVar6;
  undefined *puVar7;
  int iVar8;
  long local_200;
  undefined8 uStack_1f8;
  undefined8 uStack_1f0;
  undefined8 uStack_1e8;
  undefined8 local_1e0;
  undefined8 uStack_1d8;
  undefined8 uStack_1d0;
  undefined8 uStack_1c8;
  undefined8 local_1c0;
  undefined8 uStack_1b8;
  undefined8 uStack_1b0;
  undefined8 uStack_1a8;
  undefined8 local_1a0;
  undefined8 uStack_198;
  undefined8 uStack_190;
  undefined8 uStack_188;
  undefined8 local_180;
  undefined8 uStack_178;
  undefined8 uStack_170;
  undefined8 uStack_168;
  undefined8 local_160;
  undefined8 uStack_158;
  undefined8 uStack_150;
  undefined8 uStack_148;
  undefined8 local_140;
  undefined8 uStack_138;
  undefined8 uStack_130;
  undefined8 uStack_128;
  undefined8 local_120;
  undefined8 uStack_118;
  undefined8 uStack_110;
  undefined8 uStack_108;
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
  uint5 local_80;
  undefined3 uStack_7b;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  long local_58;
  
  lVar6 = tpidr_el0;
  local_58 = *(long *)(lVar6 + 0x28);
  local_60 = 0;
  uStack_78 = 0;
  _local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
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
  uStack_118 = 0;
  local_120 = 0;
  uStack_108 = 0;
  uStack_110 = 0;
  uStack_138 = 0;
  local_140 = 0;
  uStack_128 = 0;
  uStack_130 = 0;
  uStack_158 = 0;
  local_160 = 0;
  uStack_148 = 0;
  uStack_150 = 0;
  uStack_178 = 0;
  local_180 = 0;
  uStack_168 = 0;
  uStack_170 = 0;
  uStack_198 = 0;
  local_1a0 = 0;
  uStack_188 = 0;
  uStack_190 = 0;
  uStack_1b8 = 0;
  local_1c0 = 0;
  uStack_1a8 = 0;
  uStack_1b0 = 0;
  uStack_1d8 = 0;
  local_1e0 = 0;
  uStack_1c8 = 0;
  uStack_1d0 = 0;
  uStack_1f8 = 0;
  local_200 = 0;
  uStack_1e8 = 0;
  uStack_1f0 = 0;
  uVar1 = *(uint *)(param_2 + 0xe0);
  if (uVar1 < 4) {
    uVar2 = *(uint *)(param_2 + 0x38);
    std_memset(&local_200,0,0x1a8);
    puVar7 = PTR_AIS_LOG_LVL_STR_00111268;
    uVar5 = (*(uint *)(param_2 + 0xe8) >> 0x10) - 8;
    if (((uVar5 & 0xff) < 7) && ((0x55U >> (ulong)(uVar5 & 0x1f) & 1) != 0)) {
      lVar4 = (ulong)uVar1 * 0x44;
      *(undefined4 *)((long)&uStack_1e8 + lVar4) =
           *(undefined4 *)(&DAT_00105b74 + (long)(char)uVar5 * 4);
      *(undefined4 *)((long)&uStack_1e8 + lVar4 + 4) = 3;
      uVar3 = *(undefined4 *)(param_2 + 0xe4);
      *(undefined1 *)((long)&uStack_1f8 + lVar4 + 4) = 1;
      *(undefined4 *)((long)&uStack_1f0 + lVar4) = uVar3;
      local_80 = (uint5)(uint)local_80;
      local_200 = (ulong)uVar2 << 0x20;
      uStack_1f8 = uStack_1f8 & 0xffffffff00000000;
      uStack_68._0_5_ = CONCAT14((char)*(undefined4 *)(param_2 + 200),(undefined4)uStack_68);
      local_60 = NEON_rev64(*(undefined8 *)(param_2 + 0xcc),4);
      iVar8 = ais_config_csi_set_config(param_1,&local_200,uVar2);
      if (iVar8 == 0) goto LAB_0010c464;
    }
    else {
      ais_log(0,3,"%s:%d %s unsupported color format %d\n","get_mipi_decode_type",0x55,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      *(undefined4 *)((long)&uStack_1e8 + (ulong)uVar1 * 0x44) = 0x7fffffff;
      ais_log(0,3,"%s:%d %s invalid fmt type %d\n","ais_config_csi",0x1bf,
              *(undefined8 *)(puVar7 + 0x18),*(undefined4 *)(param_2 + 0xe8));
      iVar8 = 0xe;
    }
    ais_log(0,3,"%s:%d %s Failed to configure csi %d\n","ais_config_csi",0x1d6,
            *(undefined8 *)(puVar7 + 0x18),iVar8);
  }
  else {
    ais_log(0,3,"%s:%d %s invalid vc=%d (cid=%d)\n","ais_config_csi",0x1b6,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar1,
            *(undefined4 *)(param_2 + 0x30));
    iVar8 = 0xe;
  }
LAB_0010c464:
  if (*(long *)(lVar6 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar8;
}


// ==== FUNC ais_start_csi @ 0010c508 (fileoff-ish base 00100000)

void ais_start_csi(undefined8 param_1,long param_2)

{
  ais_config_csi_start
            (param_1,*(undefined4 *)(param_2 + 0x38),1 << (ulong)(*(uint *)(param_2 + 0x30) & 0x1f))
  ;
  return;
}


// ==== FUNC ais_stop_csi @ 0010c51c (fileoff-ish base 00100000)

void ais_stop_csi(undefined8 param_1,long param_2)

{
  ais_config_csi_stop(param_1,*(undefined4 *)(param_2 + 0x38),
                      1 << (ulong)(*(uint *)(param_2 + 0x30) & 0x1f));
  return;
}


// ==== FUNC ais_config_csi_open_port @ 0010c530 (fileoff-ish base 00100000)

int ais_config_csi_open_port(long param_1,long param_2)

{
  long lVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  int *piVar5;
  uint local_50 [2];
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  lVar3 = param_1 + 0x10;
  local_50[0] = 0;
  uVar4 = (ulong)*(uint *)(param_2 + 0x38);
  piVar5 = (int *)(lVar3 + uVar4 * 0x18);
  if (*piVar5 == 1) {
    lVar3 = lVar3 + uVar4 * 0x18;
    iVar2 = 0;
    *(char *)(lVar3 + 4) = *(char *)(lVar3 + 4) + '\x01';
  }
  else {
    local_50[0] = *(uint *)(param_2 + 0x38);
    iVar2 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0,local_50,4,0,0,0);
    if (iVar2 == 0) {
      *piVar5 = 1;
      *(undefined1 *)(lVar3 + uVar4 * 0x18 + 4) = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_csi_open_port",0xec,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_csi_open_port",iVar2)
      ;
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_csi_close_port @ 0010c638 (fileoff-ish base 00100000)

int ais_config_csi_close_port(long param_1,long param_2)

{
  uint uVar1;
  long lVar2;
  undefined *puVar3;
  char cVar4;
  int iVar5;
  long lVar6;
  ulong uVar7;
  int *piVar8;
  ulong local_210;
  undefined8 *local_208;
  undefined8 local_200;
  undefined8 uStack_1f8;
  undefined8 uStack_1f0;
  undefined8 uStack_1e8;
  undefined8 local_1e0;
  undefined8 uStack_1d8;
  undefined8 uStack_1d0;
  undefined8 uStack_1c8;
  undefined8 local_1c0;
  undefined8 uStack_1b8;
  undefined8 uStack_1b0;
  undefined8 uStack_1a8;
  undefined8 local_1a0;
  undefined8 uStack_198;
  undefined8 uStack_190;
  undefined8 uStack_188;
  undefined8 local_180;
  undefined8 uStack_178;
  undefined8 uStack_170;
  undefined8 uStack_168;
  undefined8 local_160;
  undefined8 uStack_158;
  undefined8 uStack_150;
  undefined8 uStack_148;
  undefined8 local_140;
  undefined8 uStack_138;
  undefined8 uStack_130;
  undefined8 uStack_128;
  undefined8 local_120;
  undefined8 uStack_118;
  undefined8 uStack_110;
  undefined8 uStack_108;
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
  
  lVar2 = tpidr_el0;
  local_58 = *(long *)(lVar2 + 0x28);
  local_208 = &local_200;
  local_60 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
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
  uStack_118 = 0;
  local_120 = 0;
  uStack_108 = 0;
  uStack_110 = 0;
  uStack_138 = 0;
  local_140 = 0;
  uStack_128 = 0;
  uStack_130 = 0;
  uStack_158 = 0;
  local_160 = 0;
  uStack_148 = 0;
  uStack_150 = 0;
  uStack_178 = 0;
  local_180 = 0;
  uStack_168 = 0;
  uStack_170 = 0;
  uStack_198 = 0;
  local_1a0 = 0;
  uStack_188 = 0;
  uStack_190 = 0;
  uStack_1b8 = 0;
  local_1c0 = 0;
  uStack_1a8 = 0;
  uStack_1b0 = 0;
  uStack_1d8 = 0;
  local_1e0 = 0;
  uStack_1c8 = 0;
  uStack_1d0 = 0;
  uStack_1f8 = 0;
  local_200 = 0;
  uStack_1e8 = 0;
  uStack_1f0 = 0;
  uVar1 = *(uint *)(param_2 + 0x38);
  uVar7 = (ulong)uVar1;
  local_210 = (ulong)uVar1;
  piVar8 = (int *)(param_1 + 0x10 + uVar7 * 0x18);
  if (*piVar8 == 0) {
    ais_log(0,5,"%s:%d %s csi port %d already closed\n","ais_config_csi_close_port",0x120,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),uVar1);
    iVar5 = 0;
  }
  else {
    lVar6 = param_1 + 0x10 + uVar7 * 0x18;
    cVar4 = *(char *)(lVar6 + 4) + -1;
    *(char *)(lVar6 + 4) = cVar4;
    if ((cVar4 == '\0') &&
       (cVar4 = is_port_active(param_1,uVar7), puVar3 = PTR_AIS_LOG_LVL_STR_00111268, cVar4 == '\0')
       ) {
      ais_log(0,5,"%s:%d %s close csi port %d\n","ais_config_csi_close_port",0x114,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),uVar1);
      iVar5 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),1,&local_210,0x10,0,0,0);
      ais_log(0,5,"%s:%d %s close csi port %d done\n","ais_config_csi_close_port",0x119,
              *(undefined8 *)(puVar3 + 0x28),uVar1);
      *piVar8 = 0;
      if (iVar5 != 0) {
        ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_csi_close_port",0x123,
                *(undefined8 *)(puVar3 + 0x18),"ais_config_csi_close_port",iVar5);
      }
    }
    else {
      iVar5 = 0;
    }
  }
  if (*(long *)(lVar2 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar5;
}


// ==== FUNC is_port_active @ 0010c81c (fileoff-ish base 00100000)

bool is_port_active(long param_1,ulong param_2)

{
  param_2 = param_2 & 0xff;
  if (((((*(char *)(param_1 + param_2 * 0x18 + 0x15) == '\0') &&
        (*(char *)(param_1 + param_2 * 0x18 + 0x16) == '\0')) &&
       (*(char *)(param_1 + param_2 * 0x18 + 0x17) == '\0')) &&
      (((*(char *)(param_1 + param_2 * 0x18 + 0x18) == '\0' &&
        (*(char *)(param_1 + param_2 * 0x18 + 0x19) == '\0')) &&
       ((*(char *)(param_1 + param_2 * 0x18 + 0x1a) == '\0' &&
        ((*(char *)(param_1 + param_2 * 0x18 + 0x1b) == '\0' &&
         (*(char *)(param_1 + param_2 * 0x18 + 0x1c) == '\0')))))))) &&
     ((*(char *)(param_1 + param_2 * 0x18 + 0x1d) == '\0' &&
      (((((*(char *)(param_1 + param_2 * 0x18 + 0x1e) == '\0' &&
          (*(char *)(param_1 + param_2 * 0x18 + 0x1f) == '\0')) &&
         (*(char *)(param_1 + param_2 * 0x18 + 0x20) == '\0')) &&
        ((*(char *)(param_1 + param_2 * 0x18 + 0x21) == '\0' &&
         (*(char *)(param_1 + param_2 * 0x18 + 0x22) == '\0')))) &&
       (*(char *)(param_1 + param_2 * 0x18 + 0x23) == '\0')))))) {
    return *(char *)(param_1 + param_2 * 0x18 + 0x24) != '\0';
  }
  return true;
}


// ==== FUNC ais_config_csi_set_config @ 0010c930 (fileoff-ish base 00100000)

int ais_config_csi_set_config(long param_1,undefined8 param_2,uint param_3)

{
  long lVar1;
  char cVar2;
  int iVar3;
  undefined4 uVar4;
  ulong local_38;
  undefined8 uStack_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_38 = (ulong)param_3;
  uStack_30 = param_2;
  cVar2 = is_port_active(param_1,param_3);
  uVar4 = 6;
  if (cVar2 == '\x01') {
    uVar4 = 7;
  }
  iVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),uVar4,&local_38,0x10,0,0,0);
  if (iVar3 != 0) {
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_csi_set_config",0x144,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_csi_set_config",iVar3);
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_config_csi_start @ 0010c9f0 (fileoff-ish base 00100000)

int ais_config_csi_start(long param_1,uint param_2,uint param_3)

{
  long lVar1;
  long lVar2;
  undefined *puVar3;
  char cVar4;
  int iVar5;
  long lVar6;
  uint local_50;
  uint uStack_4c;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  local_50 = param_2;
  uStack_4c = param_3;
  ais_log(0,5,"%s:%d %s ais csi start cids 0x%x\n","ais_config_csi_start",0x153,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),param_3);
  iVar5 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),2,&local_50,8,0,0,0);
  cVar4 = is_port_active(param_1,(ulong)param_2);
  if (cVar4 == '\0') {
    ais_log(0,5,"%s:%d %s ais start PHY cids 0x%x\n","ais_config_csi_start",0x15c,
            *(undefined8 *)(puVar3 + 0x28),param_3);
    iVar5 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),4,&local_50,8,0,0,0);
  }
  if (iVar5 == 0) {
    lVar6 = 0;
    lVar1 = param_1 + (ulong)param_2 * 0x18 + 0x15;
    do {
      if ((param_3 >> (ulong)((uint)lVar6 & 0x1f) & 1) != 0) {
        *(char *)(lVar1 + lVar6) = *(char *)(lVar1 + lVar6) + '\x01';
      }
      lVar6 = lVar6 + 1;
    } while (lVar6 != 0x10);
  }
  else {
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_csi_start",0x171,
            *(undefined8 *)(puVar3 + 0x18),"ais_config_csi_start",iVar5);
  }
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar5;
}


// ==== FUNC ais_config_csi_stop @ 0010cb74 (fileoff-ish base 00100000)

int ais_config_csi_stop(long param_1,uint param_2,uint param_3)

{
  long lVar1;
  uint uVar2;
  long lVar3;
  undefined *puVar4;
  char cVar5;
  int iVar6;
  ulong uVar7;
  undefined8 local_70;
  long local_68;
  
  puVar4 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  local_70 = (ulong)param_2;
  ais_log(0,5,"%s:%d %s ais csi asked to stop cids 0x%x\n","ais_config_csi_stop",0x17f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),param_3);
  uVar7 = 0;
  lVar1 = param_1 + (ulong)param_2 * 0x18 + 0x15;
  do {
    uVar2 = 1 << (ulong)((uint)uVar7 & 0x1f);
    if ((uVar2 & param_3) != 0) {
      cVar5 = *(char *)(lVar1 + uVar7);
      *(char *)(lVar1 + uVar7) = cVar5 + -1;
      ais_log(0,7,"%s:%d %s ais csi stop cid 0x%d ref=%d\n","ais_config_csi_stop",0x188,
              *(undefined8 *)(puVar4 + 0x38),uVar7 & 0xffffffff,cVar5 + -1);
      if (*(char *)(lVar1 + uVar7) != '\0') {
        param_3 = param_3 & (uVar2 ^ 0xffffffff);
      }
    }
    uVar7 = uVar7 + 1;
  } while (uVar7 != 0x10);
  ais_log(0,5,"%s:%d %s ais csi will stop cids 0x%x\n","ais_config_csi_stop",0x191,
          *(undefined8 *)(puVar4 + 0x28),param_3);
  local_70 = CONCAT44(param_3,(undefined4)local_70);
  iVar6 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),3,&local_70,8,0,0,0);
  cVar5 = is_port_active(param_1,param_2);
  if (cVar5 == '\0') {
    iVar6 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),5,&local_70,8,0,0,0);
  }
  if (iVar6 != 0) {
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_csi_stop",0x1a3,
            *(undefined8 *)(puVar4 + 0x18),"ais_config_csi_stop",iVar6);
  }
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar6;
}


// ==== FUNC ais_config_buffers_initialize @ 0010cd58 (fileoff-ish base 00100000)

undefined8 ais_config_buffers_initialize(void)

{
  return 0;
}


// ==== FUNC ais_config_buffers_uninitialize @ 0010cd60 (fileoff-ish base 00100000)

undefined8 ais_config_buffers_uninitialize(void)

{
  return 0;
}


// ==== FUNC ais_config_map_buffers @ 0010cd68 (fileoff-ish base 00100000)

undefined8 ais_config_map_buffers(undefined8 param_1,undefined4 *param_2,long param_3)

{
  undefined8 *puVar1;
  undefined8 uVar2;
  long lVar3;
  int iVar4;
  ulong uVar5;
  undefined8 *puVar6;
  long lVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  undefined8 uVar12;
  undefined8 uVar13;
  
  *(undefined4 *)(param_3 + 4) = *param_2;
  iVar4 = param_2[4];
  if (0 < iVar4) {
    lVar7 = 0;
    uVar5 = 0;
    puVar6 = (undefined8 *)(param_3 + -8);
    do {
      *(int *)(puVar6 + 2) = (int)uVar5;
      puVar1 = (undefined8 *)(*(long *)(param_2 + 2) + lVar7);
      uVar2 = puVar1[2];
      uVar9 = puVar1[5];
      uVar8 = puVar1[4];
      uVar11 = puVar1[7];
      uVar10 = puVar1[6];
      uVar13 = puVar1[9];
      uVar12 = puVar1[8];
      puVar6[6] = puVar1[3];
      puVar6[5] = uVar2;
      puVar6[8] = uVar9;
      puVar6[7] = uVar8;
      puVar6[10] = uVar11;
      puVar6[9] = uVar10;
      puVar6[0xc] = uVar13;
      puVar6[0xb] = uVar12;
      uVar8 = puVar1[1];
      uVar2 = *puVar1;
      *(undefined4 *)((long)puVar6 + 0x84) = 1;
      puVar6[4] = uVar8;
      puVar6[3] = uVar2;
      uVar2 = *(undefined8 *)(*(long *)(param_2 + 2) + lVar7 + 0x10);
      puVar6[0xf] = uVar2;
      lVar3 = CameraSMMUMapCameraBuffer
                        (uVar2,puVar6[0xd],*(undefined4 *)(*(long *)(param_2 + 2) + lVar7 + 0xc));
      puVar6[0xe] = lVar3;
      if (lVar3 == 0) {
        ais_log(0,3,"%s:%d %s Failed to smmu map buffer idx %d for user %p\n",
                "ais_config_map_buffers",0x4a,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),
                uVar5 & 0xffffffff,param_1);
        if ((int)uVar5 != 0) {
          lVar7 = uVar5 + 1;
          do {
            CameraSMMUUnmapCameraBuffer(*puVar6);
            lVar7 = lVar7 + -1;
            puVar6 = puVar6 + -0xf;
          } while (1 < lVar7);
        }
        return 1;
      }
      iVar4 = param_2[4];
      uVar5 = uVar5 + 1;
      puVar6 = puVar6 + 0xf;
      lVar7 = lVar7 + 0x50;
    } while ((long)uVar5 < (long)iVar4);
  }
  *(int *)(param_3 + 0x1e8) = iVar4;
  ais_log(0,5,"%s:%d %s User %p mapped %d buffers\n","ais_config_map_buffers",0x59,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),param_1);
  return 0;
}


// ==== FUNC ais_config_unmap_buffers @ 0010cec8 (fileoff-ish base 00100000)

undefined8 ais_config_unmap_buffers(undefined8 param_1,long param_2)

{
  ulong uVar1;
  undefined8 *puVar2;
  
  if (*(int *)(param_2 + 0x1e8) != 0) {
    uVar1 = 0;
    puVar2 = (undefined8 *)(param_2 + 0x70);
    do {
      CameraSMMUUnmapCameraBuffer(*puVar2);
      uVar1 = uVar1 + 1;
      puVar2 = puVar2 + 0xf;
    } while (uVar1 < *(uint *)(param_2 + 0x1e8));
  }
  std_memset(param_2 + 8,0,0x1e0);
  *(undefined4 *)(param_2 + 0x1e8) = 0;
  return 0;
}


// ==== FUNC ais_config_get_available_buffer_list @ 0010cf2c (fileoff-ish base 00100000)

undefined8 ais_config_get_available_buffer_list(long param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  undefined8 uVar2;
  undefined4 *puVar3;
  
  if (param_2 == (undefined4 *)0x0) {
    ais_log(0,3,"%s:%d %s buffer_list_idx NULL ptr\n","ais_config_get_available_buffer_list",0x88,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar2 = 0x1d;
  }
  else {
    if (*(int *)(param_1 + 0x558) == 0) {
      puVar3 = (undefined4 *)(param_1 + 0x558);
      uVar1 = 2;
    }
    else {
      if (*(int *)(param_1 + 0x758) != 0) {
        ais_log(0,3,"%s:%d %s %s failed rc %d no buffer list available\n",
                "ais_config_get_available_buffer_list",0x98,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),
                "ais_config_get_available_buffer_list",1);
        return 1;
      }
      puVar3 = (undefined4 *)(param_1 + 0x758);
      uVar1 = 3;
    }
    ais_log(0,7,"%s:%d %s usr_ctxt %p get buffer_list_idx %d\n",
            "ais_config_get_available_buffer_list",0x90,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x38),param_1,uVar1);
    uVar2 = 0;
    *puVar3 = 1;
    *param_2 = uVar1;
  }
  return uVar2;
}


// ==== FUNC ais_config_free_buffer_list @ 0010d030 (fileoff-ish base 00100000)

undefined8 ais_config_free_buffer_list(long param_1,uint param_2)

{
  long lVar1;
  undefined8 uVar2;
  
  if (param_2 < 4) {
    lVar1 = param_1 + (ulong)param_2 * 0x200;
    if (*(int *)(lVar1 + 0x158) == 1) {
      ais_log(0,7,"%s:%d %s usr_ctxt %p free buffer list idx %d\n","ais_config_free_buffer_list",
              0xb3,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x38),param_1);
      uVar2 = 0;
      *(undefined4 *)(lVar1 + 0x158) = 0;
    }
    else {
      uVar2 = 1;
      ais_log(0,3,"%s:%d %s %s failed rc %d buffer list idx %d is not in use\n",
              "ais_config_free_buffer_list",0xb9,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_free_buffer_list",1,
              param_2);
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid buffer_list_idx\n","ais_config_free_buffer_list",0xad,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    uVar2 = 0xe;
  }
  return uVar2;
}


// ==== FUNC ais_config_get_buffer_state @ 0010d124 (fileoff-ish base 00100000)

undefined4 ais_config_get_buffer_state(long param_1,uint param_2)

{
  if (param_2 < *(uint *)(param_1 + 0x1e8)) {
    return *(undefined4 *)(param_1 + (ulong)param_2 * 0x78 + 0x7c);
  }
  ais_log(0,3,"%s:%d %s p_buffer_list %p : invalid buf_idx %u \n","ais_config_get_buffer_state",0xcc
          ,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
  return 0;
}


// ==== FUNC ais_config_set_buffer_state @ 0010d18c (fileoff-ish base 00100000)

undefined8 ais_config_set_buffer_state(long param_1,uint param_2,undefined4 param_3)

{
  if (param_2 < *(uint *)(param_1 + 0x1e8)) {
    *(undefined4 *)(param_1 + (ulong)param_2 * 0x78 + 0x7c) = param_3;
    return 0;
  }
  ais_log(0,3,"%s:%d %s p_buffer_list %p : invalid buf_idx %u \n","ais_config_set_buffer_state",0xe2
          ,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
  return 0xe;
}


// ==== FUNC ais_config_vfe_initialize @ 0010d1f8 (fileoff-ish base 00100000)

int ais_config_vfe_initialize(long param_1,undefined8 param_2)

{
  undefined4 uVar1;
  bool bVar2;
  undefined *puVar3;
  int iVar4;
  long *plVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  long *plVar9;
  int iVar10;
  ulong uVar11;
  long lVar12;
  
  if (param_1 == 0) {
    iVar4 = 0xe;
  }
  else {
    plVar5 = (long *)CameraAllocate(3,0x48);
    if (plVar5 == (long *)0x0) {
      ais_log(0,3,"%s:%d %s Failed to allocate context\n","ais_config_vfe_initialize",0xbe,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      iVar4 = 2;
    }
    else {
      std_memset(plVar5,0,0x48);
      puVar3 = PTR_AIS_LOG_LVL_STR_00111268;
      uVar11 = 0;
      plVar9 = plVar5 + 1;
      do {
        uVar1 = 0xa1517fe0;
        if (uVar11 != 0) {
          uVar1 = 0xa1517fe1;
        }
        iVar4 = CameraDeviceOpen(param_2,uVar1,plVar9);
        ais_log(0,5,"%s:%d %s open vfeHandle %p\n","ais_config_vfe_initialize",200,
                *(undefined8 *)(puVar3 + 0x28),*plVar9);
        iVar10 = (int)uVar11;
        if (iVar4 != 0) {
          ais_log(0,3,"%s:%d %s Open vfe%d failed with rc %d \n","ais_config_vfe_initialize",0xc9,
                  *(undefined8 *)(puVar3 + 0x18),uVar11 & 0xffffffff,iVar4);
        }
        uVar11 = uVar11 + 1;
        plVar9 = plVar9 + 4;
      } while (iVar4 == 0 && iVar10 == 0);
      if (iVar4 == 0) {
        lVar12 = 8;
        iVar10 = 0;
        do {
          iVar4 = CameraDeviceRegisterCallback
                            (*(undefined8 *)((long)plVar5 + lVar12),vfe_device_callback,plVar5);
          if (iVar4 != 0) {
            ais_log(0,3,"%s:%d %s Registercallback vfe%d failed with rc %d \n",
                    "ais_config_vfe_initialize",0xcf,*(undefined8 *)(puVar3 + 0x18),iVar10,iVar4);
          }
          iVar4 = CameraDeviceControl(*(undefined8 *)((long)plVar5 + lVar12),1,0,0,0,0,0);
          if (iVar4 == 0) {
            iVar4 = CameraDeviceControl(*(undefined8 *)((long)plVar5 + lVar12),3,0,0,0,0,0);
            if (iVar4 != 0) {
              uVar8 = *(undefined8 *)(puVar3 + 0x18);
              uVar7 = 0xd8;
              pcVar6 = "%s:%d %s Reset vfe%d failed with rc %d \n";
              goto LAB_0010d340;
            }
          }
          else {
            uVar8 = *(undefined8 *)(puVar3 + 0x18);
            uVar7 = 0xd3;
            pcVar6 = "%s:%d %s PowerON vfe%d failed with rc %d \n";
LAB_0010d340:
            ais_log(0,3,pcVar6,"ais_config_vfe_initialize",uVar7,uVar8,iVar10,iVar4);
          }
          lVar12 = lVar12 + 0x20;
          bVar2 = iVar10 == 0;
          iVar10 = iVar10 + 1;
        } while (iVar4 == 0 && bVar2);
        if (iVar4 == 0) {
          *(undefined **)(param_1 + 0x580) = PTR_ais_config_vfe_uninitialize_001112a8;
          *(code **)(param_1 + 0x588) = ais_config_vfe_power_suspend;
          *(code **)(param_1 + 0x590) = ais_config_vfe_power_resume;
          *(undefined **)(param_1 + 0x598) = PTR_ais_config_vfe_config_001112b0;
          *(undefined **)(param_1 + 0x5a0) = PTR_ais_config_vfe_start_001112b8;
          puVar3 = PTR_ais_config_vfe_stop_001112c0;
          *(long **)(param_1 + 0x568) = plVar5;
          *(undefined **)(param_1 + 0x5a8) = puVar3;
          *plVar5 = param_1;
          return 0;
        }
      }
      ais_config_vfe_uninitialize(plVar5);
    }
  }
  return iVar4;
}


// ==== FUNC vfe_device_callback @ 0010d4bc (fileoff-ish base 00100000)

int vfe_device_callback(long *param_1,int param_2,int param_3,undefined4 *param_4)

{
  undefined4 uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  undefined8 local_98;
  ulong local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 local_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 local_58;
  undefined8 local_50;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00111268;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  ais_log(0,7,"%s:%d %s Received VFE %p callback %d\n","vfe_device_callback",0x58,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x38),param_1,param_2);
  if (param_3 == 0x228) {
    if ((param_1 == (long *)0x0) || (param_4 == (undefined4 *)0x0)) {
      ais_log(0,3,"%s:%d %s Received VFE %p callback %d with no payload\n","vfe_device_callback",
              0x61,*(undefined8 *)(puVar3 + 0x18),param_1,param_2);
      iVar4 = 0x1d;
    }
    else {
      if (param_2 == 0x29) {
        ais_log(0,2,"%s:%d %s Received VFE overflow error\n","vfe_device_callback",0x8a,
                *(undefined8 *)(puVar3 + 0x10));
      }
      else {
        uVar1 = *param_4;
        if (param_2 == 0x18) {
          local_50 = 0;
          uStack_68 = 0;
          local_70 = 0;
          local_58 = 0;
          uStack_60 = 0;
          uStack_88 = 0;
          local_90 = 0;
          local_78 = 0;
          local_80 = 0;
          std_memset(&local_90,0,0x48);
          local_90 = CONCAT44(local_90._4_4_,4);
          uStack_88 = CONCAT44(param_4[2],uVar1);
          local_78 = *(undefined8 *)(param_4 + 4);
          local_80 = CONCAT44(local_80._4_4_,param_4[3]);
          ais_log(0,6,"%s:%d %s VFE %d Input %d Target frame id %d TS %llu\n","vfe_device_callback",
                  0x9e,*(undefined8 *)(puVar3 + 0x30),uVar1,param_4[2],param_4[3],local_78);
          iVar4 = (**(code **)(*param_1 + 0x5c0))(*param_1,&local_90);
          if (iVar4 != 0) {
            ais_log(0,3,"%s:%d %s Enqueue AIS_EVENT_SOF event failed: %d\n","vfe_device_callback",
                    0xa2,*(undefined8 *)(puVar3 + 0x18),iVar4);
          }
          goto LAB_0010d73c;
        }
        if (param_2 == 4) {
          local_50 = 0;
          uStack_68 = 0;
          local_70 = 0;
          local_58 = 0;
          uStack_60 = 0;
          uStack_88 = 0;
          local_90 = 0;
          local_78 = 0;
          local_80 = 0;
          std_memset(&local_90,0,0x48);
          local_90 = local_90 & 0xffffffff00000000;
          uStack_88 = CONCAT44(param_4[2],uVar1);
          local_80 = CONCAT44(local_80._4_4_,param_4[4]);
          local_78 = CONCAT44(local_78._4_4_,param_4[3]);
          local_70 = *(undefined8 *)(param_4 + 8);
          local_98 = 0;
          CameraGetTime(&local_98);
          local_58 = local_98;
          uStack_68 = *(undefined8 *)(param_4 + 0xc);
          ais_log(0,6,"%s:%d %s VFE %d Output %d Frame Done buffer %d\n","vfe_device_callback",0x84,
                  *(undefined8 *)(puVar3 + 0x30),uStack_88 & 0xffffffff,uStack_88._4_4_,
                  (undefined4)local_80);
          (**(code **)(*param_1 + 0x5c0))(*param_1,&local_90);
          iVar4 = 0;
          goto LAB_0010d73c;
        }
      }
      iVar4 = 0;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s Received VFE %p callback %d with wrong size\n","vfe_device_callback",0x5c,
            *(undefined8 *)(puVar3 + 0x18),param_1,param_2);
    iVar4 = 0xe;
  }
LAB_0010d73c:
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


// ==== FUNC ais_config_vfe_uninitialize @ 0010d76c (fileoff-ish base 00100000)

undefined4 ais_config_vfe_uninitialize(long param_1)

{
  undefined *puVar1;
  undefined4 uVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00111268;
  if (param_1 == 0) {
    uVar2 = 0;
  }
  else {
    if (*(long *)(param_1 + 8) == 0) {
      uVar2 = 0;
      lVar3 = *(long *)(param_1 + 0x28);
    }
    else {
      CameraDeviceControl(*(long *)(param_1 + 8),2,0,0,0,0,0);
      uVar2 = CameraDeviceClose(*(undefined8 *)(param_1 + 8));
      ais_log(0,5,"%s:%d %s close vfeHandle %p\n","ais_config_vfe_uninitialize",0x10a,
              *(undefined8 *)(puVar1 + 0x28),*(undefined8 *)(param_1 + 8));
      *(undefined8 *)(param_1 + 8) = 0;
      lVar3 = *(long *)(param_1 + 0x28);
    }
    if (lVar3 != 0) {
      CameraDeviceControl(lVar3,2,0,0,0,0,0);
      uVar2 = CameraDeviceClose(*(undefined8 *)(param_1 + 0x28));
      ais_log(0,5,"%s:%d %s close vfeHandle %p\n","ais_config_vfe_uninitialize",0x10a,
              *(undefined8 *)(puVar1 + 0x28),*(undefined8 *)(param_1 + 0x28));
      *(undefined8 *)(param_1 + 0x28) = 0;
    }
    CameraFree(3,param_1);
  }
  return uVar2;
}


// ==== FUNC ais_config_vfe_power_suspend @ 0010d87c (fileoff-ish base 00100000)

int ais_config_vfe_power_suspend(long param_1)

{
  bool bVar1;
  undefined *puVar2;
  int iVar3;
  int iVar4;
  undefined8 *puVar5;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
  puVar5 = (undefined8 *)(param_1 + 8);
  iVar4 = 0;
  do {
    iVar3 = CameraDeviceControl(*puVar5,2,0,0,0,0,0);
    if (iVar3 != 0) {
      ais_log(0,3,"%s:%d %s PowerOFF vfe%d failed with rc %d \n","ais_config_vfe_power_suspend",
              0x11f,*(undefined8 *)(puVar2 + 0x18),iVar4,iVar3);
    }
    puVar5 = puVar5 + 4;
    bVar1 = iVar4 == 0;
    iVar4 = iVar4 + 1;
  } while (iVar3 == 0 && bVar1);
  return iVar3;
}


// ==== FUNC ais_config_vfe_power_resume @ 0010d92c (fileoff-ish base 00100000)

int ais_config_vfe_power_resume(long param_1)

{
  bool bVar1;
  undefined *puVar2;
  int iVar3;
  int iVar4;
  char *pcVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  int iVar8;
  undefined8 *puVar9;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
  puVar9 = (undefined8 *)(param_1 + 8);
  iVar8 = 0;
  do {
    iVar3 = CameraDeviceControl(*puVar9,1,0,0,0,0,0);
    if (iVar3 == 0) {
      iVar4 = CameraDeviceControl(*puVar9,3,0,0,0,0,0);
      iVar3 = 0;
      if (iVar4 != 0) {
        uVar7 = *(undefined8 *)(puVar2 + 0x18);
        uVar6 = 0x135;
        pcVar5 = "%s:%d %s Reset vfe%d failed with rc %d \n";
        iVar3 = iVar4;
        goto LAB_0010d988;
      }
    }
    else {
      uVar7 = *(undefined8 *)(puVar2 + 0x18);
      uVar6 = 0x130;
      pcVar5 = "%s:%d %s PowerON vfe%d failed with rc %d \n";
LAB_0010d988:
      ais_log(0,3,pcVar5,"ais_config_vfe_power_resume",uVar6,uVar7,iVar8,iVar3);
    }
    puVar9 = puVar9 + 4;
    bVar1 = iVar8 != 0;
    iVar8 = iVar8 + 1;
    if (iVar3 != 0 || bVar1) {
      return iVar3;
    }
  } while( true );
}


// ==== FUNC ais_config_vfe_config @ 0010da28 (fileoff-ish base 00100000)

void ais_config_vfe_config(long param_1,long param_2)

{
  uint uVar1;
  int iVar2;
  long lVar3;
  undefined8 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined1 local_58;
  undefined1 uStack_57;
  undefined1 uStack_56;
  undefined1 uStack_55;
  undefined4 uStack_54;
  undefined4 uStack_50;
  undefined4 local_4c;
  undefined8 local_48;
  undefined4 local_40;
  long local_38;
  
  lVar3 = tpidr_el0;
  local_38 = *(long *)(lVar3 + 0x28);
  uStack_55 = 0;
  local_4c = 0;
  local_40 = 0;
  local_48 = 0;
  local_58 = (undefined1)*(undefined4 *)(param_2 + 0xe0);
  uStack_57 = (undefined1)*(undefined4 *)(param_2 + 0xe4);
  uStack_54 = (undefined4)*(undefined8 *)(param_2 + 0xd4);
  uStack_50 = (undefined4)((ulong)*(undefined8 *)(param_2 + 0xd4) >> 0x20);
  uStack_56 = (undefined1)*(undefined4 *)(param_2 + 0x30);
  uVar1 = *(uint *)(param_2 + 0xe8) - 2;
  if ((uVar1 & 0xffff) < 3) {
    uVar5 = *(undefined4 *)(&DAT_00105b90 + (long)(short)uVar1 * 4);
  }
  else {
    ais_log(0,3,"%s:%d %s unsupported color format %d\n","get_user_fmt",0x35e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),*(uint *)(param_2 + 0xe8) & 0xffff)
    ;
    uVar5 = 2;
  }
  uVar6 = *(undefined4 *)(param_2 + 0x40);
  iVar2 = *(int *)(param_2 + 0x44) + -5;
  if (2 < *(int *)(param_2 + 0x44) - 6U) {
    iVar2 = 0;
  }
  local_48 = CONCAT44(uVar5,iVar2);
  local_40 = *(undefined4 *)(param_2 + 0xf0);
  local_4c = uVar6;
  if (*(uint *)(param_2 + 0x3c) < 2) {
    param_1 = param_1 + 8;
    uVar4 = CameraDeviceControl(*(undefined8 *)(param_1 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20),8
                                ,&local_58,0x1c,0,0,0);
    if ((int)uVar4 != 0) goto LAB_0010dbb8;
    uVar6 = *(undefined4 *)(param_2 + 0x40);
    local_58 = (undefined1)uVar6;
    uStack_57 = (undefined1)((uint)uVar6 >> 8);
    uStack_56 = (undefined1)((uint)uVar6 >> 0x10);
    uStack_55 = (undefined1)((uint)uVar6 >> 0x18);
    if (*(uint *)(param_2 + 0x3c) < 2) {
      uVar4 = CameraDeviceControl(*(undefined8 *)(param_1 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20)
                                  ,10,&local_58,4,0,0,0);
      if ((int)uVar4 == 0) {
        uVar5 = *(undefined4 *)(param_2 + 0x40);
        local_58 = (undefined1)uVar5;
        uStack_57 = (undefined1)((uint)uVar5 >> 8);
        uStack_56 = (undefined1)((uint)uVar5 >> 0x10);
        uStack_55 = (undefined1)((uint)uVar5 >> 0x18);
        uStack_54 = 6;
        if (*(uint *)(param_2 + 0x3c) < 2) {
          uVar4 = CameraDeviceControl(*(undefined8 *)
                                       (param_1 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20),0xc,
                                      &local_58,4,0,0,0);
        }
        else {
          uVar4 = 0;
        }
      }
      goto LAB_0010dbb8;
    }
  }
  uVar4 = 0;
  local_58 = (undefined1)uVar6;
  uStack_57 = (undefined1)((uint)uVar6 >> 8);
  uStack_56 = (undefined1)((uint)uVar6 >> 0x10);
  uStack_55 = (undefined1)((uint)uVar6 >> 0x18);
  uStack_54 = 6;
LAB_0010dbb8:
  if (*(long *)(lVar3 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}


// ==== FUNC ais_config_vfe_start @ 0010dbe8 (fileoff-ish base 00100000)

int ais_config_vfe_start(long param_1,long param_2)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  undefined8 local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = 0;
  std_memset(&local_40,0,8);
  local_40 = CONCAT44(1 << (ulong)(*(uint *)(param_2 + 0x44) & 0x1f),(undefined4)local_40);
  uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  if (*(uint *)(param_2 + 0x3c) < 2) {
    iVar2 = CameraDeviceControl(*(undefined8 *)(param_1 + 8 + uVar3 * 0x20),5,&local_40,8,0,0,0);
    if (iVar2 == 0) {
      if (*(uint *)(param_2 + 0x40) < 5) {
        iVar2 = 0;
        *(undefined4 *)
         (param_1 + 8 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20 +
          (ulong)*(uint *)(param_2 + 0x40) * 4 + 8) = 2;
      }
      else {
        iVar2 = 0;
      }
      goto LAB_0010dcac;
    }
    uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  }
  else {
    iVar2 = 0xe;
  }
  ais_log(0,3,"%s:%d %s VFE_CMD_ID_START failed vfe%d rc %d \n","ais_config_vfe_start",0x40d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar3,iVar2);
LAB_0010dcac:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_vfe_stop @ 0010dd08 (fileoff-ish base 00100000)

int ais_config_vfe_stop(long param_1,long param_2)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  uint uVar4;
  int local_48 [2];
  undefined4 local_40 [2];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_48[0] = 0;
  std_memset(local_48,0,4);
  local_48[0] = 1 << (ulong)(*(uint *)(param_2 + 0x44) & 0x1f);
  uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  if (*(uint *)(param_2 + 0x3c) < 2) {
    param_1 = param_1 + 8;
    CameraDeviceControl(*(undefined8 *)(param_1 + uVar3 * 0x20),0x1e,local_48,4,0,0,0);
    local_40[0] = *(undefined4 *)(param_2 + 0x44);
    uVar4 = *(uint *)(param_2 + 0x3c);
    if (uVar4 < 2) {
      CameraDeviceControl(*(undefined8 *)(param_1 + (ulong)uVar4 * 0x20),0xd,local_40,4,0,0,0);
      uVar4 = *(uint *)(param_2 + 0x3c);
    }
    local_40[0] = *(undefined4 *)(param_2 + 0x40);
    if (1 < uVar4) {
      iVar2 = 0;
      goto LAB_0010de48;
    }
    iVar2 = CameraDeviceControl(*(undefined8 *)(param_1 + (ulong)uVar4 * 0x20),0xb,local_40,4,0,0,0)
    ;
    if (iVar2 == 0) goto LAB_0010de48;
    uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  }
  else {
    iVar2 = 0xe;
  }
  ais_log(0,3,"%s:%d %s VFE_CMD_ID_STOP failed vfe%d rc %d \n","ais_config_vfe_stop",0x451,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar3,iVar2);
LAB_0010de48:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_vfe_queue_buffers @ 0010de74 (fileoff-ish base 00100000)

int ais_config_vfe_queue_buffers(undefined8 param_1,long param_2)

{
  int iVar1;
  uint uVar2;
  
  if (*(int *)(param_2 + 0x340) == 0) {
    iVar1 = 0;
LAB_0010dee4:
    ais_log(0,3,"%s:%d %s %s:%d usrctxt %p : no avail buffer, please release \n",
            "ais_config_vfe_queue_buffers",0x2eb,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_vfe_queue_buffers",
            0x2eb,param_2);
  }
  else {
    uVar2 = 0;
    do {
      iVar1 = ais_config_vfe_queue_buffer(param_1,param_2,param_2 + 0x158,uVar2);
      if (iVar1 != 0) {
        if (uVar2 != 0) {
          return iVar1;
        }
        goto LAB_0010dee4;
      }
      uVar2 = uVar2 + 1;
    } while (uVar2 < *(uint *)(param_2 + 0x340));
    iVar1 = 0;
  }
  return iVar1;
}


// ==== FUNC ais_config_vfe_queue_buffer @ 0010df38 (fileoff-ish base 00100000)

int ais_config_vfe_queue_buffer(long param_1,long param_2,long param_3,uint param_4)

{
  long lVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  undefined8 local_a0;
  long lStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  long local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  uVar4 = (ulong)param_4;
  uStack_68 = 0;
  local_70 = 0;
  uStack_58 = 0;
  uStack_60 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  local_80 = 0;
  lStack_98 = 0;
  local_a0 = 0;
  if (param_4 < *(uint *)(param_3 + 0x1e8)) {
    std_memset(&local_a0,0,0x50);
    lVar3 = param_3 + uVar4 * 0x78;
    local_a0 = CONCAT44(*(undefined4 *)(lVar3 + 8),*(undefined4 *)(param_2 + 0x44));
    uStack_68 = *(undefined8 *)(lVar3 + 0x60);
    lStack_98 = *(long *)(lVar3 + 0x68);
    local_80 = lStack_98 + (ulong)*(uint *)(lVar3 + 0x1c);
    if (*(uint *)(param_2 + 0x3c) < 2) {
      iVar2 = CameraDeviceControl(*(undefined8 *)
                                   (param_1 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20 + 8),0x20,
                                  &local_a0,0x50,0,0,0);
      if (iVar2 == 0) {
        ais_config_set_buffer_state(param_3,uVar4,2);
        goto LAB_0010e08c;
      }
    }
    else {
      iVar2 = 0xe;
    }
    ais_log(0,3,"%s:%d %s VFE_CMD_ID_OUTPUT_BUFFER_ENQUEUE failed vfe%d rc %d \n",
            "ais_config_vfe_queue_buffer",0x321,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18)
            ,0,iVar2);
  }
  else {
    ais_log(0,3,"%s:%d %s Invalid buffer idx %d\n","ais_config_vfe_queue_buffer",0x30b,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar4);
    iVar2 = 0xe;
  }
LAB_0010e08c:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_vfe_framedrop_update @ 0010e0bc (fileoff-ish base 00100000)

int ais_config_vfe_framedrop_update(long param_1,long param_2)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  uint uVar4;
  byte bVar5;
  undefined4 local_48;
  uint local_44;
  uint uStack_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_48 = *(undefined4 *)(param_2 + 0x44);
  uVar4 = *(uint *)(param_2 + 300);
  if (uVar4 == 5) {
    bVar5 = *(byte *)(param_2 + 0x130);
    uVar4 = *(uint *)(param_2 + 0x134);
  }
  else {
    bVar5 = 1;
    if (uVar4 < 4) {
      bVar5 = (char)uVar4 + 1;
    }
    uVar4 = (uint)(uVar4 != 4);
  }
  _local_44 = CONCAT44(uVar4,(uint)bVar5);
  uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  if (*(uint *)(param_2 + 0x3c) < 2) {
    iVar2 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar3 * 0x20 + 8),0x14,&local_48,0xc,0,0,0
                               );
    if (iVar2 == 0) goto LAB_0010e194;
    uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  }
  else {
    iVar2 = 0xe;
  }
  ais_log(0,3,"%s:%d %s VFE_CMD_ID_FRAMEDROP_UPDATE failed vfe%d rc %d \n",
          "ais_config_vfe_framedrop_update",0x34c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar3,iVar2);
LAB_0010e194:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_vfe_flush_queue @ 0010e1c0 (fileoff-ish base 00100000)

void ais_config_vfe_flush_queue(long param_1,long param_2)

{
  long lVar1;
  undefined8 uVar2;
  undefined4 local_30 [2];
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_30[0] = *(undefined4 *)(param_2 + 0x44);
  if (*(uint *)(param_2 + 0x3c) < 2) {
    uVar2 = CameraDeviceControl(*(undefined8 *)
                                 (param_1 + (ulong)*(uint *)(param_2 + 0x3c) * 0x20 + 8),0xd,
                                local_30,4,0,0,0);
  }
  else {
    uVar2 = 0;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar2);
  }
  return;
}


// ==== FUNC ais_config_vfe_get_bufq_states @ 0010e240 (fileoff-ish base 00100000)

int ais_config_vfe_get_bufq_states(long param_1,long param_2,undefined4 *param_3,undefined8 param_4)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  undefined8 local_60;
  undefined8 local_58;
  undefined8 local_50;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_60 = 0;
  local_58 = 0;
  local_50 = 0;
  std_memset(&local_60,0,0x18);
  local_60 = CONCAT44(local_60._4_4_,*(undefined4 *)(param_2 + 0x44));
  uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  local_58 = param_4;
  if (*(uint *)(param_2 + 0x3c) < 2) {
    iVar2 = CameraDeviceControl(*(undefined8 *)(param_1 + uVar3 * 0x20 + 8),0x29,&local_60,0x18,0,0,
                                0);
    if (param_3 != (undefined4 *)0x0) {
      *param_3 = (undefined4)local_50;
    }
    if (iVar2 == 0) goto LAB_0010e318;
    uVar3 = (ulong)*(uint *)(param_2 + 0x3c);
  }
  else {
    iVar2 = 0xe;
  }
  ais_log(0,3,"%s:%d %s VFE_CMD_ID_GET_BUFFERQ_STATES failed vfe%d rc %d \n",
          "ais_config_vfe_get_bufq_states",0x46f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),uVar3,iVar2);
LAB_0010e318:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_config_ispif_initialize @ 0010e348 (fileoff-ish base 00100000)

int ais_config_ispif_initialize(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined *puVar2;
  int iVar3;
  long *plVar4;
  char *pcVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  if (param_1 == 0) {
    iVar3 = 0xe;
  }
  else {
    plVar4 = (long *)CameraAllocate(3,0x10);
    if (plVar4 == (long *)0x0) {
      ais_log(0,3,"%s:%d %s Failed to allocate context\n","ais_config_ispif_initialize",0xa2,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      iVar3 = 2;
    }
    else {
      std_memset(plVar4,0,0x10);
      plVar1 = plVar4 + 1;
      iVar3 = CameraDeviceOpen(param_2,0xa151591f,plVar1);
      puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
      ais_log(0,5,"%s:%d %s open ispifHandle %p\n","ais_config_ispif_initialize",0xa8,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x28),plVar4[1]);
      if (iVar3 == 0) {
        iVar3 = CameraDeviceRegisterCallback(plVar4[1],ispif_device_callback,plVar4);
        if (iVar3 == 0) {
          iVar3 = CameraDeviceControl(*plVar1,0x1fe,0,0,0,0,0);
          if (iVar3 != 0) {
            ais_log(0,3,"%s:%d %s %s failed ISPIF_CMD_ID_SET_VFE_INFO rc %d \n",
                    "ais_config_ispif_initialize",0xb4,*(undefined8 *)(puVar2 + 0x18),
                    "ais_config_ispif_initialize",iVar3);
          }
          iVar3 = CameraDeviceControl(*plVar1,500,0,0,0,0,0);
          if (iVar3 == 0) {
            *(undefined **)(param_1 + 0x528) = PTR_ais_config_ispif_uninitialize_001112c8;
            *(code **)(param_1 + 0x530) = ais_config_ispif_power_suspend;
            *(code **)(param_1 + 0x538) = ais_config_ispif_power_resume;
            *(undefined **)(param_1 + 0x540) = PTR_ais_config_ispif_001112d0;
            *(undefined **)(param_1 + 0x548) = PTR_ais_start_ispif_001112d8;
            puVar2 = PTR_ais_stop_ispif_001112e0;
            *(long **)(param_1 + 0x510) = plVar4;
            *(undefined **)(param_1 + 0x550) = puVar2;
            *plVar4 = param_1;
            return 0;
          }
          uVar7 = *(undefined8 *)(puVar2 + 0x18);
          pcVar5 = "%s:%d %s %s failed ISPIF_CMD_ID_POWER_ON rc %d \n";
          uVar6 = 0xb7;
        }
        else {
          uVar7 = *(undefined8 *)(puVar2 + 0x18);
          pcVar5 = "%s:%d %s %s failed to register ispif device callback rc %d \n";
          uVar6 = 0xae;
        }
      }
      else {
        uVar7 = *(undefined8 *)(puVar2 + 0x18);
        pcVar5 = "%s:%d %s %s failed to open ispif device rc %d \n";
        uVar6 = 0xa9;
      }
      ais_log(0,3,pcVar5,"ais_config_ispif_initialize",uVar6,uVar7,"ais_config_ispif_initialize",
              iVar3);
      ais_config_ispif_uninitialize(plVar4);
    }
  }
  return iVar3;
}


// ==== FUNC ispif_device_callback @ 0010e584 (fileoff-ish base 00100000)

undefined8 ispif_device_callback(long param_1,int param_2,int param_3)

{
  char *pcVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  
  if (param_3 != 4) {
    ais_log(0,3,"%s:%d %s Received ispif callback with incorrect size=%d\n","ispif_device_callback",
            0x71,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),param_3);
    return 0xe;
  }
  if (param_1 == 0) {
    ais_log(0,3,"%s:%d %s Received ispif callback with null data\n","ispif_device_callback",0x76,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
    return 0x1d;
  }
  if (param_2 == 0x3ea) {
    uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
    pcVar1 = "%s:%d %s Received ISPIF_MSG_ID_INTF_OVERFLOW\n";
    uVar2 = 0x88;
  }
  else if (param_2 == 0x3e9) {
    uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
    pcVar1 = "%s:%d %s Received ISPIF_MSG_ID_INTF_EOF\n";
    uVar2 = 0x83;
  }
  else {
    if (param_2 != 1000) {
      ais_log(0,3,"%s:%d %s Received unknown ispif msg id %d\n","ispif_device_callback",0x8c,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      return 0;
    }
    uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18);
    pcVar1 = "%s:%d %s Received ISPIF_MSG_ID_INTF_SOF\n";
    uVar2 = 0x7e;
  }
  ais_log(0,3,pcVar1,"ispif_device_callback",uVar2,uVar3);
  return 0;
}


// ==== FUNC ais_config_ispif_uninitialize @ 0010e6c8 (fileoff-ish base 00100000)

undefined8 ais_config_ispif_uninitialize(long param_1)

{
  undefined *puVar1;
  int iVar2;
  
  if (param_1 != 0) {
    if (*(long *)(param_1 + 8) != 0) {
      iVar2 = CameraDeviceControl(*(long *)(param_1 + 8),0x1f5,0,0,0,0,0);
      puVar1 = PTR_AIS_LOG_LVL_STR_00111268;
      if (iVar2 != 0) {
        ais_log(0,3,"%s:%d %s ISPIF power off failed\n","ais_config_ispif_uninitialize",0xd9,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18));
      }
      ais_log(0,5,"%s:%d %s close ispifHandle %p\n","ais_config_ispif_uninitialize",0xdb,
              *(undefined8 *)(puVar1 + 0x28),*(undefined8 *)(param_1 + 8));
      CameraDeviceClose(*(undefined8 *)(param_1 + 8));
      *(undefined8 *)(param_1 + 8) = 0;
    }
    CameraFree(3,param_1);
  }
  return 0;
}


// ==== FUNC ais_config_ispif_power_suspend @ 0010e780 (fileoff-ish base 00100000)

undefined8 ais_config_ispif_power_suspend(void)

{
  return 0;
}


// ==== FUNC ais_config_ispif_power_resume @ 0010e788 (fileoff-ish base 00100000)

void ais_config_ispif_power_resume(long param_1)

{
  CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f6,0,0,0,0,0);
  return;
}


// ==== FUNC ais_config_ispif @ 0010e7a8 (fileoff-ish base 00100000)

int ais_config_ispif(long param_1,long param_2)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  uint5 local_48;
  undefined3 uStack_43;
  undefined8 local_40;
  long local_38;
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
  local_40 = 0;
  uStack_58 = 0;
  local_60 = 0;
  _local_48 = 0;
  uStack_50 = 0;
  std_memset(&local_60,0,0x28);
  *(undefined1 *)((long)&uStack_58 + (ulong)*(uint *)(param_2 + 0x30)) = 1;
  local_48 = (uint5)(uint)local_48;
  local_40 = 0x100000001;
  uVar1 = *(uint *)(param_2 + 0x38);
  if (uVar1 < 4) {
    local_60 = CONCAT44(uVar1,(undefined4)local_60);
    if (*(uint *)(param_2 + 0x40) < 4) {
      _local_48 = CONCAT44(stack0xffffffffffffffbc,
                           *(undefined4 *)(&DAT_00105b54 + (long)(int)*(uint *)(param_2 + 0x40) * 4)
                          );
      iVar3 = *(int *)(param_2 + 0x3c);
      if ((iVar3 == 0) || (iVar3 == 1)) {
        local_60 = CONCAT44(uVar1,iVar3);
        CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f7,&local_60,0x28,0,0,0);
        iVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f8,&local_60,0x28,0,0,0);
        if (iVar3 != 0) {
          ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_config",0x10c,
                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_ispif_config",
                  iVar3);
        }
        goto LAB_0010e8f0;
      }
      local_60 = CONCAT44(uVar1,0x7fffffff);
    }
    else {
      _local_48 = CONCAT44(stack0xffffffffffffffbc,0x7fffffff);
    }
  }
  else {
    local_60 = CONCAT44(0x7fffffff,(undefined4)local_60);
  }
  iVar3 = 0xe;
LAB_0010e8f0:
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_start_ispif @ 0010e91c (fileoff-ish base 00100000)

int ais_start_ispif(long param_1,long param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 local_48;
  undefined4 local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_40 = 0;
  local_48 = 0;
  std_memset(&local_48,0,0xc);
  puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
  local_40 = *(undefined4 *)(param_2 + 0x30);
  if (*(uint *)(param_2 + 0x40) < 4) {
    iVar3 = *(int *)(param_2 + 0x3c);
    if ((iVar3 != 0) && (iVar3 != 1)) {
      local_48 = CONCAT44(*(undefined4 *)(&DAT_00105b54 + (long)(int)*(uint *)(param_2 + 0x40) * 4),
                          0x7fffffff);
      goto LAB_0010ea08;
    }
    local_48 = CONCAT44(*(undefined4 *)(&DAT_00105b54 + (long)(int)*(uint *)(param_2 + 0x40) * 4),
                        iVar3);
    iVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f9,&local_48,0xc,0,0,0);
    if (iVar3 == 0) goto LAB_0010ea34;
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_start",0x124,
            *(undefined8 *)(puVar2 + 0x18),"ais_config_ispif_start",iVar3);
  }
  else {
    local_48 = CONCAT44(0x7fffffff,(undefined4)local_48);
LAB_0010ea08:
    iVar3 = 0xe;
  }
  ais_log(0,3,"%s:%d %s Failed to start ispif rc %d\n","ais_start_ispif",0x178,
          *(undefined8 *)(puVar2 + 0x18),iVar3);
LAB_0010ea34:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_stop_ispif @ 0010ea60 (fileoff-ish base 00100000)

int ais_stop_ispif(long param_1,long param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  uint uVar4;
  undefined8 local_50;
  undefined8 local_48;
  undefined4 local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_50 = 0;
  local_48 = 0;
  local_40 = 0;
  std_memset(&local_50,0,0x14);
  puVar2 = PTR_AIS_LOG_LVL_STR_00111268;
  uVar4 = *(uint *)(param_2 + 0x38);
  if (3 < uVar4) {
    uVar4 = 0x7fffffff;
  }
  local_40 = *(undefined4 *)(param_2 + 0x30);
  if (*(uint *)(param_2 + 0x40) < 4) {
    local_48 = CONCAT44(uVar4,*(undefined4 *)
                               (&DAT_00105b54 + (long)(int)*(uint *)(param_2 + 0x40) * 4));
    iVar3 = *(int *)(param_2 + 0x3c);
    if ((iVar3 != 0) && (iVar3 != 1)) {
      local_50 = CONCAT44(local_50._4_4_,0x7fffffff);
      goto LAB_0010ebb4;
    }
    local_50 = CONCAT44(1,iVar3);
    iVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1fa,&local_50,0x14,0,0,0);
    if (iVar3 == 0) {
      iVar3 = 0;
      goto LAB_0010ebe0;
    }
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_stop",0x13b,
            *(undefined8 *)(puVar2 + 0x18),"ais_config_ispif_stop",iVar3);
    local_50 = local_50 & 0xffffffff;
    iVar3 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1fa,&local_50,0x14,0,0,0);
    if (iVar3 == 0) goto LAB_0010ebe0;
    ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_stop",0x13b,
            *(undefined8 *)(puVar2 + 0x18),"ais_config_ispif_stop",iVar3);
  }
  else {
    local_48 = CONCAT44(uVar4,0x7fffffff);
LAB_0010ebb4:
    iVar3 = 0xe;
  }
  ais_log(0,3,"%s:%d %s Failed to stop ispif rc %d\n","ais_stop_ispif",0x19b,
          *(undefined8 *)(puVar2 + 0x18),iVar3);
LAB_0010ebe0:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_config_ispif_config @ 0010ec14 (fileoff-ish base 00100000)

int ais_config_ispif_config(long param_1,long param_2)

{
  int iVar1;
  
  if (param_2 == 0) {
    iVar1 = 0x1d;
  }
  else {
    CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f7,param_2,0x28,0,0,0);
    iVar1 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f8,param_2,0x28,0,0,0);
    if (iVar1 == 0) {
      return 0;
    }
  }
  ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_config",0x10c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_ispif_config",iVar1);
  return iVar1;
}


// ==== FUNC ais_config_ispif_start @ 0010ecc0 (fileoff-ish base 00100000)

int ais_config_ispif_start(long param_1,long param_2)

{
  int iVar1;
  
  if (param_2 == 0) {
    iVar1 = 0x1d;
  }
  else {
    iVar1 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1f9,param_2,0xc,0,0,0);
    if (iVar1 == 0) {
      return 0;
    }
  }
  ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_start",0x124,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_ispif_start",iVar1);
  return iVar1;
}


// ==== FUNC ais_config_ispif_stop @ 0010ed44 (fileoff-ish base 00100000)

int ais_config_ispif_stop(long param_1,long param_2)

{
  int iVar1;
  
  if (param_2 == 0) {
    iVar1 = 0x1d;
  }
  else {
    iVar1 = CameraDeviceControl(*(undefined8 *)(param_1 + 8),0x1fa,param_2,0x14,0,0,0);
    if (iVar1 == 0) {
      return 0;
    }
  }
  ais_log(0,3,"%s:%d %s %s failed rc %d \n","ais_config_ispif_stop",0x13b,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00111268 + 0x18),"ais_config_ispif_stop",iVar1);
  return iVar1;
}


// ==== FUNC readFile @ 0010edc8 (fileoff-ish base 00100000)

void readFile(undefined8 param_1)

{
  char *pcVar1;
  long lVar2;
  int __fd;
  char *pcVar3;
  char acStack_438 [1024];
  long local_38;
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
  memset(acStack_438,0,0x400);
  __fd = __open_2(param_1,0);
  read(__fd,acStack_438,0x400);
  pcVar3 = strstr(acStack_438,"FIBOCOM");
  pcVar1 = "";
  if (pcVar3 != (char *)0x0) {
    pcVar1 = "FIBOCOM";
  }
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(pcVar1);
  }
  return;
}


// ==== FUNC compare @ 0010ee60 (fileoff-ish base 00100000)

bool compare(void)

{
  char *pcVar1;
  void *__ptr;
  char *__haystack;
  
  pcVar1 = (char *)decode("RklCT0NPTQ");
  __ptr = (void *)decode("L3N5cy9kZXZpY2VzL3NvYzAvaW1hZ2Vz");
  __haystack = (char *)readFile();
  free(pcVar1);
  free(__ptr);
  pcVar1 = strstr(__haystack,pcVar1);
  if (pcVar1 == (char *)0x0) {
    free(__haystack);
  }
  return pcVar1 != (char *)0x0;
}


// ==== FUNC decode @ 0010eedc (fileoff-ish base 00100000)

void decode(byte *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  int iVar6;
  void *pvVar7;
  long lVar8;
  long lVar9;
  int iVar10;
  
  iVar6 = __strlen_chk(param_1,0xffffffffffffffff);
  iVar10 = iVar6 + 3;
  if (-1 < iVar6) {
    iVar10 = iVar6;
  }
  iVar5 = iVar6 % 4;
  if (iVar5 == 3) {
    iVar10 = iVar6 + 3;
    if (-1 < iVar6) {
      iVar10 = iVar6;
    }
    iVar10 = (iVar10 >> 2) * 3 + 2;
  }
  else if (iVar5 == 2) {
    iVar10 = (iVar10 >> 2) * 3 + 1;
  }
  else if (iVar5 == 0) {
    iVar10 = iVar6 + 3;
    if (-1 < iVar6) {
      iVar10 = iVar6;
    }
    iVar10 = (iVar10 >> 2) * 3;
  }
  else {
    iVar10 = 0;
  }
  lVar9 = (long)iVar10;
  pvVar7 = malloc(lVar9 + 1);
  *(undefined1 *)((long)pvVar7 + lVar9) = 0;
  if (0 < iVar10) {
    lVar8 = 0;
    do {
      pbVar2 = (byte *)((long)pvVar7 + lVar8);
      lVar8 = lVar8 + 3;
      uVar3 = *(uint *)(&DAT_00105b9c + (ulong)param_1[1] * 4);
      *pbVar2 = (byte)(uVar3 >> 4) | (byte)(*(int *)(&DAT_00105b9c + (ulong)*param_1 * 4) << 2);
      uVar4 = *(uint *)(&DAT_00105b9c + (ulong)param_1[2] * 4);
      pbVar2[1] = (byte)(uVar4 >> 2) | (byte)(uVar3 << 4);
      pbVar1 = param_1 + 3;
      param_1 = param_1 + 4;
      pbVar2[2] = (byte)*(undefined4 *)(&DAT_00105b9c + (ulong)*pbVar1 * 4) & 0x3f |
                  (byte)(uVar4 << 6);
    } while (lVar8 < lVar9);
  }
  return;
}


// ==== FUNC encode @ 0010efec (fileoff-ish base 00100000)

void encode(long param_1)

{
  byte *pbVar1;
  char *pcVar2;
  byte bVar3;
  char cVar4;
  byte bVar5;
  int iVar6;
  int iVar7;
  void *pvVar8;
  long lVar9;
  byte *pbVar10;
  long lVar11;
  uint uVar12;
  
  iVar7 = __strlen_chk(param_1,0xffffffffffffffff);
  iVar6 = iVar7 % 3;
  uVar12 = (iVar7 / 3) * 4;
  if (iVar6 != 0) {
    if (iVar6 == 2) {
      uVar12 = uVar12 | 3;
    }
    else if (iVar6 == 1) {
      uVar12 = uVar12 | 2;
    }
    else {
      uVar12 = uVar12 + 4;
    }
  }
  lVar11 = (long)(int)uVar12;
  pvVar8 = malloc(lVar11 + 1);
  *(undefined1 *)((long)pvVar8 + lVar11) = 0;
  if ((int)uVar12 < 1) {
    uVar12 = 0;
  }
  else {
    lVar9 = 0;
    pbVar10 = (byte *)(param_1 + 1);
    do {
      bVar5 = pbVar10[-1];
      pcVar2 = (char *)((long)pvVar8 + lVar9);
      lVar9 = lVar9 + 4;
      *pcVar2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"[bVar5 >> 2];
      bVar3 = *pbVar10;
      pcVar2[1] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
                  [((ulong)bVar5 & 3) << 4 | (ulong)(bVar3 >> 4)];
      pbVar1 = pbVar10 + 1;
      pbVar10 = pbVar10 + 3;
      cVar4 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
              [(ulong)*pbVar1 & 0x3f];
      pcVar2[2] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
                  [((ulong)bVar3 & 0xf) << 2 | (ulong)(*pbVar1 >> 6)];
      pcVar2[3] = cVar4;
    } while (lVar9 < lVar11);
    uVar12 = uVar12 + 3 & 0xfffffffc;
  }
  if (iVar6 == 2) {
    *(undefined1 *)((long)pvVar8 + (long)(int)uVar12 + -1) = 0;
  }
  else if (iVar6 == 1) {
    *(undefined1 *)((long)pvVar8 + (long)(int)uVar12 + -2) = 0;
  }
  return;
}


// ==== FUNC fibo_sleep_mgr_init @ 0010f124 (fileoff-ish base 00100000)

void fibo_sleep_mgr_init(long *param_1)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  size_t extraout_x1;
  size_t extraout_x1_00;
  size_t __maxlen;
  char *__format;
  undefined8 local_68;
  char local_60 [40];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  __format = "********  ais_server started.";
  local_60[8] = '\0';
  local_60[9] = '\0';
  local_60[10] = '\0';
  local_60[0xb] = '\0';
  local_60[0xc] = '\0';
  local_60[0xd] = '\0';
  local_60[0xe] = '\0';
  local_60[0xf] = '\0';
  local_60[0] = '\0';
  local_60[1] = '\0';
  local_60[2] = '\0';
  local_60[3] = '\0';
  local_60[4] = '\0';
  local_60[5] = '\0';
  local_60[6] = '\0';
  local_60[7] = '\0';
  local_60[0x18] = '\0';
  local_60[0x19] = '\0';
  local_60[0x1a] = '\0';
  local_60[0x1b] = '\0';
  local_60[0x1c] = '\0';
  local_60[0x1d] = '\0';
  local_60[0x1e] = '\0';
  local_60[0x1f] = '\0';
  local_60[0x10] = '\0';
  local_60[0x11] = '\0';
  local_60[0x12] = '\0';
  local_60[0x13] = '\0';
  local_60[0x14] = '\0';
  local_60[0x15] = '\0';
  local_60[0x16] = '\0';
  local_60[0x17] = '\0';
  local_68 = 0;
  __android_log_print(4,"fibo_proprietary");
  __maxlen = extraout_x1;
  if ((DAT_00cefd39 & 1) == 0) {
    iVar2 = compare();
    if (iVar2 == 0) {
      __android_log_print(6,"fibo_proprietary","ERROR: device is not authorized.");
      uVar3 = 0x80000001;
      goto LAB_0010f218;
    }
    DAT_00cefd39 = 1;
    __maxlen = extraout_x1_00;
  }
  uVar3 = 0x80000002;
  if ((param_1 != (long *)0x0) && (*param_1 != 0)) {
    DAT_00112530 = *param_1;
    snprintf(local_60,__maxlen,__format);
    uVar3 = CameraCreateThread(1,0,ais_server_sleep_detect_thread,0,0,local_60,&local_68);
    if ((int)uVar3 != 0) {
      __android_log_print(6,"fibo_proprietary","CameraCreateThread %s rc = %d",local_60,
                          uVar3 & 0xffffffff);
      uVar3 = 0x80000003;
    }
  }
LAB_0010f218:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC snprintf @ 0010f240 (fileoff-ish base 00100000)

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
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  puStack_60 = &local_90;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(__s,0x20,"ais_server_sleep_detect_thread",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_server_sleep_detect_thread @ 0010f2e0 (fileoff-ish base 00100000)

undefined8 ais_server_sleep_detect_thread(void)

{
  pthread_t __th;
  ulong uVar1;
  
  __th = pthread_self();
  pthread_detach(__th);
  __android_log_print(4,"fibo_proprietary","ENTER %s","ais_server_sleep_detect_thread");
  uVar1 = ais_server_wait_sleep_status_to_change(1);
  if ((uVar1 & 1) != 0) {
    __android_log_print(4,"fibo_proprietary","********  ais_server will sleep now.\n");
    DAT_00112538 = 1;
    if (DAT_00112530 != (code *)0x0) {
      (*DAT_00112530)();
    }
  }
  __android_log_print(4,"fibo_proprietary","EXIT %s","ais_server_sleep_detect_thread");
  return 0;
}


// ==== FUNC fibo_sleep_mgr_deinit @ 0010f384 (fileoff-ish base 00100000)

undefined8 fibo_sleep_mgr_deinit(ulong param_1)

{
  long lVar1;
  uint uVar2;
  char *local_38;
  undefined8 uStack_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  if ((DAT_00112538 == '\x01') &&
     (param_1 = ais_server_wait_sleep_status_to_change(0), (param_1 & 1) != 0)) {
    local_38 = "/system/bin/ais_server";
    uStack_30 = 0;
    __android_log_print(4,"fibo_proprietary","********  ais_server wake up from sleep.\n");
    uVar2 = execv("/system/bin/ais_server",&local_38);
    param_1 = (ulong)uVar2;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(param_1);
  }
  return 0;
}


// ==== FUNC ais_server_wait_sleep_status_to_change @ 0010f414 (fileoff-ish base 00100000)

void ais_server_wait_sleep_status_to_change(uint param_1)

{
  long lVar1;
  bool bVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  uint uVar6;
  long lVar7;
  ulong uVar8;
  int *piVar9;
  FILE *pFVar10;
  char *pcVar11;
  size_t __n;
  ulong uVar12;
  undefined8 uVar13;
  char *pcVar14;
  bool bVar15;
  bool bVar16;
  long local_8270;
  long lStack_8268;
  undefined7 local_8260;
  undefined1 uStack_8259;
  undefined7 uStack_8258;
  undefined1 uStack_8251;
  undefined8 local_8250;
  undefined8 uStack_8248;
  undefined8 uStack_8240;
  undefined8 uStack_8238;
  undefined8 local_8230;
  undefined8 uStack_8228;
  undefined8 uStack_8220;
  undefined8 uStack_8218;
  undefined8 local_8210;
  undefined8 uStack_8208;
  undefined8 uStack_8200;
  undefined8 uStack_81f8;
  undefined8 local_81f0;
  undefined8 uStack_81e8;
  undefined8 uStack_81e0;
  undefined8 uStack_81d8;
  undefined8 local_81d0;
  undefined8 uStack_81c8;
  undefined8 uStack_81c0;
  undefined8 uStack_81b8;
  undefined8 local_81b0;
  undefined8 uStack_81a8;
  undefined8 uStack_81a0;
  undefined8 uStack_8198;
  undefined8 local_8190;
  undefined8 uStack_8188;
  undefined8 uStack_8180;
  undefined8 uStack_8178;
  undefined8 local_8170;
  undefined8 uStack_8168;
  undefined8 uStack_8160;
  undefined8 uStack_8158;
  undefined8 local_8150;
  undefined8 uStack_8148;
  undefined8 uStack_8140;
  undefined8 uStack_8138;
  undefined8 local_8130;
  undefined8 uStack_8128;
  undefined8 uStack_8120;
  undefined8 uStack_8118;
  undefined8 local_8110;
  undefined8 uStack_8108;
  undefined8 uStack_8100;
  undefined8 uStack_80f8;
  undefined8 local_80f0;
  undefined8 uStack_80e8;
  undefined8 uStack_80e0;
  undefined8 uStack_80d8;
  undefined8 local_80d0;
  undefined8 uStack_80c8;
  undefined8 uStack_80c0;
  undefined8 uStack_80b8;
  undefined8 local_80b0;
  undefined8 uStack_80a8;
  undefined8 uStack_80a0;
  undefined8 uStack_8098;
  undefined8 local_8090;
  undefined8 uStack_8088;
  undefined8 uStack_8080;
  undefined8 uStack_8078;
  undefined8 local_8070;
  undefined8 uStack_8068;
  undefined8 local_8060;
  undefined8 uStack_8058;
  undefined8 uStack_8050;
  undefined8 uStack_8048;
  undefined8 local_8040;
  undefined8 uStack_8038;
  undefined8 uStack_8030;
  undefined4 uStack_8028;
  undefined4 local_8024;
  undefined4 uStack_8020;
  undefined8 uStack_801c;
  long local_70;
  
  lVar1 = tpidr_el0;
  local_70 = *(long *)(lVar1 + 0x28);
  uStack_801c = 0;
  uStack_8020 = 0;
  uStack_8038 = 0;
  local_8040 = 0;
  uStack_8028 = 0;
  local_8024 = 0;
  uStack_8030 = 0;
  uStack_8058 = 0;
  local_8060 = 0;
  uStack_8048 = 0;
  uStack_8050 = 0;
  uStack_8068 = 0;
  local_8070 = 0;
  property_get("ro.build.version.release",&local_8070,&DAT_0010461b);
  lVar7 = __strlen_chk(&local_8070,0x5c);
  if (lVar7 != 0) {
    if ((short)local_8070 == 0x3331 && local_8070._2_1_ == '\0') {
      uVar8 = __android_log_print(4,"fibo_proprietary","ENTER %s",
                                  "ais_server_wait_sleep_status_to_change_A13");
      if ((param_1 & 1) != 0) {
        bVar15 = false;
        iVar3 = 0;
        do {
          iVar4 = get_acc_status(uVar8);
          if (bVar15) {
            if (iVar4 == 1) goto LAB_0010f9d8;
            iVar4 = get_acc_status();
            if (iVar4 == 0) {
              if (0x12 < iVar3) {
                pcVar11 = "********  acc status is also OFF, restart ais_server now.\n";
                goto LAB_0010f9fc;
              }
              iVar3 = iVar3 + 1;
            }
          }
          else if (iVar4 == 0) {
            __android_log_print(4,"fibo_proprietary",
                                "********  acc status turn OFF, waiting for a moment.\n");
            bVar15 = true;
          }
          uVar6 = usleep(500000);
          uVar8 = (ulong)uVar6;
        } while( true );
      }
      while (iVar3 = get_acc_status(uVar8), iVar3 != 1) {
        uVar6 = usleep(500000);
        uVar8 = (ulong)uVar6;
      }
      goto LAB_0010fa04;
    }
  }
  __android_log_print(4,"fibo_proprietary","ENTER %s","ais_server_wait_sleep_status_to_change_A10");
  iVar3 = inotify_init();
  if (iVar3 < 0) {
    piVar9 = (int *)__errno();
    pcVar11 = strerror(*piVar9);
    pcVar14 = "inotify_init failed errno = %s";
  }
  else {
    iVar4 = inotify_add_watch(iVar3,"/sys/power/wake_lock",2);
    if (-1 < iVar4) {
      memset(&local_8070,0,0x8000);
      bVar15 = false;
      bVar16 = false;
      bVar2 = false;
      do {
        uVar8 = read(iVar3,&local_8070,0x8000);
        if ((long)uVar8 < 0) {
          piVar9 = (int *)__errno();
          do {
            pcVar11 = strerror(*piVar9);
            __android_log_print(6,"fibo_proprietary","read failed errno = %s",pcVar11);
            usleep(500000);
            uVar8 = read(iVar3,&local_8070,0x8000);
          } while ((long)uVar8 < 0);
        }
        if (0 < (long)uVar8) {
          if ((param_1 & 1) == 0) {
            lVar7 = 0;
            uVar12 = uVar8;
            do {
              if (((*(byte *)((long)&local_8070 + lVar7 + 4) >> 1 & 1) != 0) &&
                 (*(int *)((long)&local_8070 + lVar7) == iVar4)) {
                pFVar10 = fopen("/sys/power/wake_lock","r");
                uVar12 = 0;
                if (pFVar10 != (FILE *)0x0) {
                  uStack_8088 = 0;
                  local_8090 = 0;
                  uStack_8078 = 0;
                  uStack_8080 = 0;
                  uStack_80a8 = 0;
                  local_80b0 = 0;
                  uStack_8098 = 0;
                  uStack_80a0 = 0;
                  uStack_80c8 = 0;
                  local_80d0 = 0;
                  uStack_80b8 = 0;
                  uStack_80c0 = 0;
                  uStack_80e8 = 0;
                  local_80f0 = 0;
                  uStack_80d8 = 0;
                  uStack_80e0 = 0;
                  uStack_8108 = 0;
                  local_8110 = 0;
                  uStack_80f8 = 0;
                  uStack_8100 = 0;
                  uStack_8128 = 0;
                  local_8130 = 0;
                  uStack_8118 = 0;
                  uStack_8120 = 0;
                  uStack_8148 = 0;
                  local_8150 = 0;
                  uStack_8138 = 0;
                  uStack_8140 = 0;
                  uStack_8168 = 0;
                  local_8170 = 0;
                  uStack_8158 = 0;
                  uStack_8160 = 0;
                  uStack_8188 = 0;
                  local_8190 = 0;
                  uStack_8178 = 0;
                  uStack_8180 = 0;
                  uStack_81a8 = 0;
                  local_81b0 = 0;
                  uStack_8198 = 0;
                  uStack_81a0 = 0;
                  uStack_81c8 = 0;
                  local_81d0 = 0;
                  uStack_81b8 = 0;
                  uStack_81c0 = 0;
                  uStack_81e8 = 0;
                  local_81f0 = 0;
                  uStack_81d8 = 0;
                  uStack_81e0 = 0;
                  uStack_8208 = 0;
                  local_8210 = 0;
                  uStack_81f8 = 0;
                  uStack_8200 = 0;
                  uStack_8228 = 0;
                  local_8230 = 0;
                  uStack_8218 = 0;
                  uStack_8220 = 0;
                  uStack_8248 = 0;
                  local_8250 = 0;
                  uStack_8238 = 0;
                  uStack_8240 = 0;
                  lStack_8268 = 0;
                  local_8270 = 0;
                  uStack_8258 = 0;
                  uStack_8251 = 0;
                  local_8260 = 0;
                  uStack_8259 = 0;
                  pcVar11 = fgets_unlocked((char *)&local_8270,0x200,pFVar10);
                  if ((pcVar11 != (char *)0x0) &&
                     (pcVar11 = strstr((char *)&local_8270,"PowerManagerService.Display"),
                     pcVar11 != (char *)0x0)) {
                    bVar15 = true;
                  }
                  uVar6 = fclose(pFVar10);
                  uVar12 = (ulong)uVar6;
                }
              }
              if (bVar15) break;
              uVar12 = get_acc_status(uVar12);
              if ((int)uVar12 == 1) goto LAB_0010f99c;
              lVar7 = lVar7 + (ulong)*(uint *)((long)&uStack_8068 + lVar7 + 4) + 0x10;
            } while (lVar7 < (long)uVar8);
          }
          else {
            lVar7 = 0;
            uVar12 = uVar8;
            do {
              if (((*(byte *)((long)&local_8070 + lVar7 + 4) >> 1 & 1) != 0) &&
                 (*(int *)((long)&local_8070 + lVar7) == iVar4)) {
                pFVar10 = fopen("/sys/power/wake_lock","r");
                uVar12 = 0;
                if (pFVar10 != (FILE *)0x0) {
                  uStack_8088 = 0;
                  local_8090 = 0;
                  uStack_8078 = 0;
                  uStack_8080 = 0;
                  uStack_80a8 = 0;
                  local_80b0 = 0;
                  uStack_8098 = 0;
                  uStack_80a0 = 0;
                  uStack_80c8 = 0;
                  local_80d0 = 0;
                  uStack_80b8 = 0;
                  uStack_80c0 = 0;
                  uStack_80e8 = 0;
                  local_80f0 = 0;
                  uStack_80d8 = 0;
                  uStack_80e0 = 0;
                  uStack_8108 = 0;
                  local_8110 = 0;
                  uStack_80f8 = 0;
                  uStack_8100 = 0;
                  uStack_8128 = 0;
                  local_8130 = 0;
                  uStack_8118 = 0;
                  uStack_8120 = 0;
                  uStack_8148 = 0;
                  local_8150 = 0;
                  uStack_8138 = 0;
                  uStack_8140 = 0;
                  uStack_8168 = 0;
                  local_8170 = 0;
                  uStack_8158 = 0;
                  uStack_8160 = 0;
                  uStack_8188 = 0;
                  local_8190 = 0;
                  uStack_8178 = 0;
                  uStack_8180 = 0;
                  uStack_81a8 = 0;
                  local_81b0 = 0;
                  uStack_8198 = 0;
                  uStack_81a0 = 0;
                  uStack_81c8 = 0;
                  local_81d0 = 0;
                  uStack_81b8 = 0;
                  uStack_81c0 = 0;
                  uStack_81e8 = 0;
                  local_81f0 = 0;
                  uStack_81d8 = 0;
                  uStack_81e0 = 0;
                  uStack_8208 = 0;
                  local_8210 = 0;
                  uStack_81f8 = 0;
                  uStack_8200 = 0;
                  uStack_8228 = 0;
                  local_8230 = 0;
                  uStack_8218 = 0;
                  uStack_8220 = 0;
                  uStack_8248 = 0;
                  local_8250 = 0;
                  uStack_8238 = 0;
                  uStack_8240 = 0;
                  lStack_8268 = 0;
                  local_8270 = 0;
                  uStack_8258 = 0;
                  uStack_8251 = 0;
                  local_8260 = 0;
                  uStack_8259 = 0;
                  pcVar11 = fgets_unlocked((char *)&local_8270,0x200,pFVar10);
                  if (pcVar11 != (char *)0x0) {
                    __n = __strlen_chk(&DAT_00103f75,2);
                    iVar5 = strncmp((char *)&local_8270,"\n",__n);
                    if (iVar5 == 0) {
                      bVar15 = true;
                    }
                    else if (!bVar15) {
                      if (bVar2) {
                        pcVar11 = strstr((char *)&local_8270,"PowerManagerService.Display");
                        if (pcVar11 != (char *)0x0) {
                          __android_log_print(4,"fibo_proprietary",
                                              "********  wake_lock not empty, restart after wakeup.\n"
                                             );
                          bVar15 = true;
                        }
                      }
                      else if ((local_8270 == 0x6e614d7265776f50 &&
                               lStack_8268 == 0x7672655372656761) &&
                               (CONCAT17(uStack_8259,local_8260) == 0x656b61572e656369 &&
                               CONCAT71(uStack_8258,uStack_8259) == 0xa736b636f4c65)) {
                        __android_log_print(4,"fibo_proprietary",
                                            "********  wake_lock not empty, waiting for a moment.\n"
                                           );
                        bVar2 = true;
                      }
                    }
                  }
                  uVar6 = fclose(pFVar10);
                  uVar12 = (ulong)uVar6;
                }
              }
              if (bVar15) break;
              uVar12 = get_acc_status(uVar12);
              if (bVar16) {
                if ((int)uVar12 == 1) {
                  __android_log_print(4,"fibo_proprietary",
                                      "********  acc status turn ON, restart after wakeup.\n");
                  goto LAB_0010f99c;
                }
              }
              else if ((int)uVar12 == 0) {
                uVar12 = __android_log_print(4,"fibo_proprietary",
                                             "********  acc status turn OFF, waiting for a moment.\n"
                                            );
                bVar16 = true;
              }
              lVar7 = lVar7 + (ulong)*(uint *)((long)&uStack_8068 + lVar7 + 4) + 0x10;
            } while (lVar7 < (long)uVar8);
          }
        }
        if (bVar15) goto LAB_0010f99c;
        usleep(500000);
      } while( true );
    }
    piVar9 = (int *)__errno();
    pcVar11 = strerror(*piVar9);
    pcVar14 = "inotify_add_watch failed errno = %s";
  }
  __android_log_print(6,"fibo_proprietary",pcVar14,pcVar11);
  uVar13 = 0;
  goto LAB_0010fa28;
LAB_0010f99c:
  inotify_rm_watch(iVar3,iVar4);
  close(iVar3);
  __android_log_print(4,"fibo_proprietary","EXIT %s","ais_server_wait_sleep_status_to_change_A10");
  goto LAB_0010fa24;
LAB_0010f9d8:
  pcVar11 = "********  acc status turn ON, restart after wakeup.\n";
LAB_0010f9fc:
  __android_log_print(4,"fibo_proprietary",pcVar11);
LAB_0010fa04:
  __android_log_print(4,"fibo_proprietary","EXIT %s","ais_server_wait_sleep_status_to_change_A13");
LAB_0010fa24:
  uVar13 = 1;
LAB_0010fa28:
  if (*(long *)(lVar1 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar13);
  }
  return;
}


// ==== FUNC copy_data2 @ 0010fa60 (fileoff-ish base 00100000)

void copy_data2(void *param_1,int param_2,byte *param_3,int param_4,int param_5,int param_6)

{
  void *pvVar1;
  undefined *puVar2;
  byte *pbVar3;
  undefined1 *puVar4;
  byte *pbVar5;
  int iVar6;
  long lVar7;
  byte *pbVar8;
  int iVar9;
  size_t __n;
  byte *pbVar10;
  long lVar11;
  byte *pbVar12;
  byte *pbVar13;
  byte *pbVar14;
  long lVar15;
  
  lVar11 = (long)param_4;
  pbVar12 = param_3 + lVar11;
  __n = (size_t)param_5;
  pbVar14 = pbVar12 + lVar11;
  pbVar13 = pbVar14 + lVar11;
  memcpy(param_1,param_3,__n);
  puVar2 = PTR_arry_cropTbl_001112e8;
  lVar15 = (long)param_2;
  puVar4 = (undefined1 *)((long)param_1 + lVar15);
  if (param_6 < 3) {
    pbVar10 = param_3;
  }
  else {
    lVar7 = lVar11 * 2;
    if (param_5 < 1) {
      iVar9 = 0;
      do {
        pbVar10 = pbVar12;
        param_3 = param_3 + lVar7;
        pvVar1 = (void *)((long)param_1 + lVar15 * 2);
        iVar9 = iVar9 + 2;
        memcpy((void *)((long)param_1 + lVar15 * 2),param_3,__n);
        pbVar12 = pbVar13;
        param_1 = pvVar1;
        pbVar13 = pbVar13 + lVar7;
      } while (iVar9 < param_6 + -2);
      puVar4 = (undefined1 *)((long)pvVar1 + lVar15);
      pbVar13 = param_3 + lVar11 * 3;
      pbVar12 = param_3 + lVar11;
      pbVar14 = param_3 + lVar7;
    }
    else {
      iVar9 = 0;
      pbVar5 = param_3;
      pbVar3 = pbVar12;
      pbVar8 = param_3;
      do {
        param_3 = pbVar14;
        pbVar12 = pbVar13;
        pbVar10 = pbVar3;
        lVar11 = 0;
        iVar6 = param_5 + 1;
        do {
          iVar6 = iVar6 + -1;
          puVar4[lVar11] =
               puVar2[(long)((int)((((uint)pbVar10[lVar11] * 2 - (uint)pbVar5[lVar11]) -
                                   (uint)pbVar12[lVar11]) +
                                   ((uint)param_3[lVar11] + (uint)pbVar8[lVar11]) * 4 + 4) >> 3) +
                      0x400];
          lVar11 = lVar11 + 1;
        } while (1 < iVar6);
        pbVar14 = param_3 + lVar7;
        pbVar13 = pbVar12 + lVar7;
        iVar9 = iVar9 + 2;
        memcpy(puVar4 + lVar15,param_3,__n);
        puVar4 = puVar4 + lVar15 + lVar15;
        pbVar5 = pbVar10;
        pbVar3 = pbVar12;
        pbVar8 = param_3;
      } while (iVar9 < param_6 + -2);
    }
  }
  puVar2 = PTR_arry_cropTbl_001112e8;
  if (0 < param_5) {
    param_5 = param_5 + 1;
    do {
      param_5 = param_5 + -1;
      *puVar4 = puVar2[(long)((int)((((uint)*pbVar12 * 2 - (uint)*pbVar10) - (uint)*pbVar13) +
                                    ((uint)*pbVar14 + (uint)*param_3) * 4 + 4) >> 3) + 0x400];
      puVar4 = puVar4 + 1;
      param_3 = param_3 + 1;
      pbVar10 = pbVar10 + 1;
      pbVar12 = pbVar12 + 1;
      pbVar13 = pbVar13 + 1;
      pbVar14 = pbVar14 + 1;
    } while (1 < param_5);
  }
  return;
}


// ==== FUNC copy_data @ 0010fcb0 (fileoff-ish base 00100000)

undefined8 copy_data(undefined8 param_1,int param_2,int param_3)

{
  int iVar1;
  undefined *puVar2;
  size_t __n;
  int iVar3;
  int iVar4;
  bool bVar5;
  long lVar6;
  undefined *__dest;
  size_t sVar7;
  int iVar8;
  ulong uVar9;
  
  iVar3 = param_3 << 1;
  iVar4 = param_2 * 2;
  if (0 < param_3) {
    sVar7 = (size_t)iVar4;
    __n = sVar7;
    if ((long)sVar7 < 2) {
      __n = 1;
    }
    if (param_2 < 1) {
      lVar6 = 0;
      do {
        lVar6 = lVar6 + 1;
      } while (lVar6 < iVar3);
    }
    else {
      iVar8 = 0;
      uVar9 = 0;
      __dest = &DAT_00112539;
      do {
        bVar5 = (uVar9 & 1) != 0;
        iVar1 = iVar8;
        if (bVar5) {
          iVar1 = param_2 * -2 + iVar8;
        }
        puVar2 = &DAT_00506d39;
        if (bVar5) {
          puVar2 = &DAT_008fb539;
        }
        if (iVar1 < 0) {
          iVar1 = iVar1 + 1;
        }
        memcpy(__dest,puVar2 + (iVar1 >> 1),__n);
        uVar9 = uVar9 + 1;
        iVar8 = iVar8 + iVar4;
        __dest = __dest + sVar7;
      } while ((long)uVar9 < (long)iVar3);
    }
  }
  copy_data2(param_1,iVar4,&DAT_00112539,iVar4,iVar4,iVar3);
  return 0;
}


// ==== FUNC fibo_process_cvbs @ 0010fdb8 (fileoff-ish base 00100000)

int fibo_process_cvbs(undefined8 param_1,int param_2,uint param_3,ulong param_4,undefined1 *param_5)

{
  int iVar1;
  undefined *puVar2;
  size_t __n;
  bool bVar3;
  int iVar4;
  ulong uVar5;
  undefined *__dest;
  int iVar6;
  size_t sVar7;
  ulong uVar8;
  
  iVar4 = DAT_00112520;
  if (DAT_00112520 != -2) {
    if (DAT_00112520 == -1) {
      iVar4 = compare();
      if (iVar4 == 0) {
        iVar4 = compare();
        if (iVar4 == 0) {
          puts("fibo cvbs init platform failed!");
          __android_log_print(6,"fibo_proprietary","fibo cvbs init platform failed");
          DAT_00112520 = 0xfffffffe;
          return -1;
        }
      }
      else {
        puts("fibo cvbs init platform!");
        __android_log_print(6,"fibo_proprietary","fibo cvbs init platform!");
      }
      DAT_00112520 = 1;
    }
    if ((param_3 == 0x240) || (param_3 == 0x1e0)) {
      iVar4 = param_2 * 2;
      if ((param_4 & 1) == 0) {
        __memcpy_chk(&DAT_00506d39,param_1,(long)(int)(iVar4 * param_3),&DAT_003f4800);
        *param_5 = 1;
        return 0;
      }
      __memcpy_chk(&DAT_008fb539,param_1,(long)(int)(iVar4 * param_3),&DAT_003f4800);
      sVar7 = (size_t)iVar4;
      *param_5 = 0;
      __n = sVar7;
      if ((long)sVar7 < 2) {
        __n = 1;
      }
      uVar5 = (ulong)(param_3 & 0xfffe);
      if (param_2 < 1) {
        uVar8 = 0;
        do {
          uVar8 = uVar8 + 1;
        } while (uVar8 < uVar5);
      }
      else {
        iVar6 = 0;
        uVar8 = 0;
        __dest = &DAT_00112539;
        do {
          bVar3 = (uVar8 & 1) != 0;
          iVar1 = iVar6;
          if (bVar3) {
            iVar1 = param_2 * -2 + iVar6;
          }
          puVar2 = &DAT_00506d39;
          if (bVar3) {
            puVar2 = &DAT_008fb539;
          }
          if (iVar1 < 0) {
            iVar1 = iVar1 + 1;
          }
          memcpy(__dest,puVar2 + (iVar1 >> 1),__n);
          uVar8 = uVar8 + 1;
          iVar6 = iVar6 + iVar4;
          __dest = __dest + sVar7;
        } while (uVar8 < uVar5);
      }
      copy_data2(param_1,iVar4,&DAT_00112539,iVar4,iVar4,uVar5);
    }
    iVar4 = 0;
  }
  return iVar4;
}


// ==== FUNC get_acc_status @ 0010ffb4 (fileoff-ish base 00100000)

void get_acc_status(void)

{
  long lVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined4 uStack_48;
  undefined4 local_44;
  undefined4 uStack_40;
  undefined8 uStack_3c;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  uStack_3c = 0;
  uStack_40 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  local_44 = 0;
  uStack_50 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  property_get("sys.acc.state",&local_90,&DAT_0010461b);
  lVar2 = __strlen_chk(&local_90,0x5c);
  if ((lVar2 == 0) || ((short)local_90 != 0x30)) {
    lVar2 = __strlen_chk(&local_90,0x5c);
    if ((lVar2 == 0) || ((short)local_90 != 0x31)) {
      uVar3 = 0xffffffff;
    }
    else {
      uVar3 = 1;
    }
  }
  else {
    uVar3 = 0;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC FUN_00110070 @ 00110070 (fileoff-ish base 00100000)

void FUN_00110070(void)

{
  (*(code *)PTR_00111300)();
  return;
}


