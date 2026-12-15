// ==== FUNC __on_dlclose @ 00106000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_0010a000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00106010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC CameraQueueCreate @ 00106020 (fileoff-ish base 00100000)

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
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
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
                  "CameraQueueCreate",0x2ad,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
          CameraFree(5,puVar5);
          uVar4 = 2;
        }
        else {
          iVar10 = param_2[2];
          if (iVar10 - 1U < 2) {
            __errnum = pthread_mutex_init((pthread_mutex_t *)(puVar5 + 0xd),
                                          (pthread_mutexattr_t *)0x0);
            puVar3 = PTR_AIS_LOG_LVL_STR_0010a250;
            if (__errnum != 0) {
              uVar4 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18);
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
                      *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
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


// ==== FUNC CameraQueueDestroy @ 0010626c (fileoff-ish base 00100000)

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
                "CameraQueueDestroy",0x2ee,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),
                param_1);
      }
      if ((param_1[0xc] == 1) &&
         (iVar2 = pthread_mutex_destroy(__mutex), puVar1 = PTR_AIS_LOG_LVL_STR_0010a250, iVar2 != 0)
         ) {
        uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18);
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
              ,0x2e5,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      uVar3 = 0x1e;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDestroy",0x2e0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueClear @ 0010640c (fileoff-ish base 00100000)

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
    ais_log(0,3,pcVar2,"CameraQueueClear",uVar3,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18)
            ,param_1);
    uVar3 = 1;
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueClear",0x30c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueEnqueue @ 0010650c (fileoff-ish base 00100000)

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
                  "CameraQueueEnqueue",0x340,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x30));
          iVar2 = 0x2f;
        }
        else {
          lVar1 = *(long *)(param_1 + 6) + (ulong)(uint)(param_1[3] * param_1[1]);
          if (lVar1 == 0) {
            ais_log(0,3,"%s:%d %s possible memory corruption detected\n","CameraQueueEnqueue",0x35c,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueEnqueue",0x337,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueEnqueue",0x332,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDequeue @ 00106724 (fileoff-ish base 00100000)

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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDequeue",0x380,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDequeue",0x37b,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDropHead @ 00106900 (fileoff-ish base 00100000)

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
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
        uVar2 = uVar3;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDropHead",0x3c5,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
      uVar2 = 1;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDropHead",0x3c0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    uVar2 = 0x2c;
  }
  return uVar2;
}


// ==== FUNC CameraQueueGetCapacity @ 00106a50 (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      uVar1 = 0x2c;
    }
  }
  return uVar1;
}


// ==== FUNC CameraQueueGetAvailableEntries @ 00106ad0 (fileoff-ish base 00100000)

void CameraQueueGetAvailableEntries(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,1,param_2);
  return;
}


// ==== FUNC cameraQueueProtectedGetCounter @ 00106ae0 (fileoff-ish base 00100000)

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
            0x270,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    return 0x2c;
  }
  iVar2 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","cameraQueueProtectedGetCounter",0x275,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
    return 1;
  }
  if (param_2 == 3) {
    iVar2 = param_1[4] + -1;
  }
  else {
    if (param_2 == 2) {
      iVar2 = param_1[1] - param_1[2];
      if ((uint)param_1[2] <= (uint)param_1[1]) goto LAB_00106c1c;
      uVar3 = param_1[4];
    }
    else {
      if (param_2 != 1) {
        uVar5 = 0x27;
        uVar4 = 0x27;
        goto LAB_00106c34;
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
LAB_00106c1c:
  uVar4 = 0;
  uVar5 = 1;
  *param_3 = iVar2;
LAB_00106c34:
  iVar2 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","cameraQueueProtectedGetCounter",0x27e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
    uVar4 = uVar5;
  }
  return uVar4;
}


// ==== FUNC CameraQueueGetLength @ 00106c7c (fileoff-ish base 00100000)

void CameraQueueGetLength(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,2,param_2);
  return;
}


// ==== FUNC CameraQueueIsEmpty @ 00106c8c (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsEmpty",0x412,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueIsFull @ 00106da4 (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsFull",0x436,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueRemoveEntry @ 00106ecc (fileoff-ish base 00100000)

undefined8 CameraQueueRemoveEntry(void)

{
  return 0x14;
}


// ==== FUNC cameraQueueLockNone @ 00106ed8 (fileoff-ish base 00100000)

undefined8 cameraQueueLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueUnLockNone @ 00106ee4 (fileoff-ish base 00100000)

undefined8 cameraQueueUnLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueLockThread @ 00106ef0 (fileoff-ish base 00100000)

bool cameraQueueLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_lock(param_1);
  return iVar1 != 0;
}


// ==== FUNC cameraQueueUnLockThread @ 00106f14 (fileoff-ish base 00100000)

bool cameraQueueUnLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_unlock(param_1);
  return iVar1 != 0;
}


// ==== FUNC CameraGetTime @ 00106f38 (fileoff-ish base 00100000)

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


// ==== FUNC CameraGetSystemTime @ 00106fb4 (fileoff-ish base 00100000)

void CameraGetSystemTime(long *param_1)

{
  long lVar1;
  long local_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_30 = 0;
  MM_Time_GetCurrentTimeInMilliSecsFromEpoch(&local_30);
  *param_1 = local_30 * 1000000;
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC CameraDebugBreak @ 00107020 (fileoff-ish base 00100000)

void CameraDebugBreak(void)

{
  return;
}


// ==== FUNC CameraBusyWait @ 00107028 (fileoff-ish base 00100000)

void CameraBusyWait(uint param_1)

{
  long lVar1;
  uint uVar2;
  int *piVar3;
  char *pcVar4;
  ulong uVar5;
  char *pcVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  timespec local_48;
  timespec local_38;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  if (param_1 == 0) {
    uVar2 = sched_yield();
    uVar5 = (ulong)uVar2;
  }
  else {
    if (param_1 < 0x3b9ac619) {
      uVar2 = usleep((__useconds_t)(((ulong)param_1 + 999) / 1000));
      uVar5 = (ulong)uVar2;
      if (uVar2 != 0xffffffff) goto LAB_0010714c;
      uVar8 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18);
      piVar3 = (int *)__errno();
      pcVar4 = strerror(*piVar3);
      pcVar6 = "%s:%d %s usleep: %s\n";
      uVar7 = 0xa7;
    }
    else {
      local_38.tv_sec = (__time_t)(param_1 / 1000000000);
      local_38.tv_nsec = (ulong)param_1 + local_38.tv_sec * -1000000000;
      do {
        local_48.tv_sec = local_38.tv_sec;
        local_48.tv_nsec = local_38.tv_nsec;
        uVar2 = clock_nanosleep(1,0,&local_48,&local_38);
        uVar5 = (ulong)uVar2;
      } while (uVar2 == 4);
      if (uVar2 == 0) goto LAB_0010714c;
      uVar8 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18);
      pcVar4 = strerror(uVar2);
      pcVar6 = "%s:%d %s clock_nanosleep: %s\n";
      uVar7 = 0xbd;
    }
    uVar5 = ais_log(0,3,pcVar6,"CameraBusyWait",uVar7,uVar8,pcVar4);
  }
LAB_0010714c:
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar5);
  }
  return;
}


// ==== FUNC CameraSleep @ 00107174 (fileoff-ish base 00100000)

void CameraSleep(undefined4 param_1)

{
  MM_Timer_Sleep(param_1);
  return;
}


// ==== FUNC CameraCreateMutex @ 00107180 (fileoff-ish base 00100000)

bool CameraCreateMutex(long param_1)

{
  int iVar1;
  
  if (param_1 == 0) {
    return (bool)0x1d;
  }
  iVar1 = MM_CriticalSection_Create();
  return iVar1 != 0;
}


// ==== FUNC CameraCreateSpinLock @ 001071cc (fileoff-ish base 00100000)

bool CameraCreateSpinLock(long param_1)

{
  int iVar1;
  
  if (param_1 == 0) {
    return (bool)0x1d;
  }
  iVar1 = MM_CriticalSection_Create();
  return iVar1 != 0;
}


// ==== FUNC CameraDestroySpinLock @ 00107210 (fileoff-ish base 00100000)

void CameraDestroySpinLock(undefined8 *param_1)

{
  if (param_1 != (undefined8 *)0x0) {
    MM_CriticalSection_Release(*param_1);
    *param_1 = 0;
  }
  return;
}


// ==== FUNC CameraCreateSignal @ 00107248 (fileoff-ish base 00100000)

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
      goto LAB_001072fc;
    }
    iVar2 = pthread_mutex_init(__mutex,(pthread_mutexattr_t *)0x0);
    if (iVar2 == 0) {
      iVar2 = pthread_cond_init((pthread_cond_t *)(__mutex + 1),(pthread_condattr_t *)&local_40);
      if (iVar2 == 0) {
        *(undefined8 *)((long)__mutex + 0x58) = 0;
        *param_1 = &__mutex->__data;
        uVar3 = 0;
        goto LAB_001072fc;
      }
      pthread_mutex_destroy(__mutex);
    }
    MM_free(__mutex,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1d4);
    pthread_condattr_destroy((pthread_condattr_t *)&local_40);
  }
  uVar3 = 1;
LAB_001072fc:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC CameraAllocate @ 00107334 (fileoff-ish base 00100000)

void CameraAllocate(undefined8 param_1,undefined4 param_2)

{
  MM_malloc(param_2,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1cc);
  return;
}


// ==== FUNC CameraFree @ 0010734c (fileoff-ish base 00100000)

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


// ==== FUNC CameraResetSignal @ 00107370 (fileoff-ish base 00100000)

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


// ==== FUNC CameraWaitOnSignal @ 001073c4 (fileoff-ish base 00100000)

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
    goto LAB_00107504;
  }
  pthread_mutex_lock(param_1);
  if (param_2 == 0xffffffff) {
    if (*(int *)((long)param_1 + 0x58) != 0) goto LAB_001074dc;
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
        goto LAB_00107504;
      }
    }
    else {
LAB_001074dc:
      iVar4 = 0;
    }
    iVar3 = *(int *)((long)param_1 + 0x5c);
  }
  if ((iVar3 == 0) && (iVar4 != 0xc)) {
    *(int *)((long)param_1 + 0x58) = *(int *)((long)param_1 + 0x58) + -1;
  }
  iVar3 = pthread_mutex_unlock(param_1);
LAB_00107504:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return iVar4;
}


// ==== FUNC CameraSetSignal @ 0010755c (fileoff-ish base 00100000)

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


// ==== FUNC CameraDestroySignal @ 001075c0 (fileoff-ish base 00100000)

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


// ==== FUNC CameraOSServicesInitialize @ 00107610 (fileoff-ish base 00100000)

undefined8 CameraOSServicesInitialize(void)

{
  return 0;
}


// ==== FUNC CameraOSServicesUninitialize @ 0010761c (fileoff-ish base 00100000)

undefined8 CameraOSServicesUninitialize(void)

{
  return 0;
}


// ==== FUNC CameraAtomicIncrement @ 00107628 (fileoff-ish base 00100000)

int CameraAtomicIncrement(undefined8 param_1)

{
  int iVar1;
  
  iVar1 = __aarch64_ldadd4_acq_rel(1,param_1);
  return iVar1 + 1;
}


// ==== FUNC CameraAtomicDecrement @ 00107650 (fileoff-ish base 00100000)

int CameraAtomicDecrement(undefined8 param_1)

{
  int iVar1;
  
  iVar1 = __aarch64_ldadd4_acq_rel(0xffffffff,param_1);
  return iVar1 + -1;
}


// ==== FUNC CameraCreateThread @ 00107678 (fileoff-ish base 00100000)

bool CameraCreateThread(uint param_1)

{
  int iVar1;
  
  if (3 < param_1) {
    param_1 = 4;
  }
  iVar1 = MM_Thread_CreateEx(*(undefined4 *)(&DAT_00103bd4 + (ulong)param_1 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraReleaseThread @ 001076c0 (fileoff-ish base 00100000)

bool CameraReleaseThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Release();
  return iVar1 != 0;
}


// ==== FUNC CameraExitThread @ 001076e4 (fileoff-ish base 00100000)

bool CameraExitThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Exit();
  return iVar1 != 0;
}


// ==== FUNC CameraJoinThread @ 00107708 (fileoff-ish base 00100000)

bool CameraJoinThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Join();
  return iVar1 != 0;
}


// ==== FUNC CameraDetachThread @ 0010772c (fileoff-ish base 00100000)

undefined8 CameraDetachThread(void)

{
  return 1;
}


// ==== FUNC CameraSetThreadPriority @ 00107738 (fileoff-ish base 00100000)

bool CameraSetThreadPriority(undefined8 param_1,uint param_2)

{
  int iVar1;
  
  if (3 < param_2) {
    param_2 = 4;
  }
  iVar1 = MM_Thread_SetPriority(param_1,*(undefined4 *)(&DAT_00103bd4 + (ulong)param_2 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraTranslateThreadPriority @ 00107774 (fileoff-ish base 00100000)

undefined4 CameraTranslateThreadPriority(uint param_1)

{
  if (3 < param_1) {
    param_1 = 4;
  }
  return *(undefined4 *)(&DAT_00103bd4 + (ulong)param_1 * 4);
}


// ==== FUNC CameraBuildAbsPathName @ 00107794 (fileoff-ish base 00100000)

undefined8 CameraBuildAbsPathName(char *param_1,int param_2,char *param_3)

{
  char cVar1;
  undefined8 uVar2;
  char *pcVar3;
  char *pcVar4;
  
  uVar2 = 0;
  if (((param_1 != (char *)0x0) && (param_2 != 0)) && (param_3 != (char *)0x0)) {
    pcVar4 = param_1;
    do {
      cVar1 = *param_3;
      if (cVar1 == '\0') {
        uVar2 = 1;
        goto LAB_001077e0;
      }
      param_2 = param_2 + -1;
      param_3 = param_3 + 1;
      pcVar3 = pcVar4 + 1;
      *pcVar4 = cVar1;
      pcVar4 = pcVar3;
    } while (param_2 != 0);
    uVar2 = 0;
    pcVar4 = pcVar3 + -(ulong)(param_1 < pcVar3);
LAB_001077e0:
    *pcVar4 = '\0';
  }
  return uVar2;
}


// ==== FUNC CameraOpenFile @ 001077e8 (fileoff-ish base 00100000)

undefined8 CameraOpenFile(undefined8 *param_1,char *param_2)

{
  undefined8 uVar1;
  FILE *pFVar2;
  int *piVar3;
  char *pcVar4;
  
  uVar1 = 0xe;
  if ((param_1 != (undefined8 *)0x0) && (param_2 != (char *)0x0)) {
    pFVar2 = fopen(param_2,"rb");
    uVar1 = 0;
    *(undefined4 *)(param_1 + 1) = 0;
    param_1[2] = 0;
    *param_1 = pFVar2;
    if (pFVar2 == (FILE *)0x0) {
      uVar1 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28);
      piVar3 = (int *)__errno(0);
      pcVar4 = strerror(*piVar3);
      ais_log(0,5,"%s:%d %s %s: %s, %s\n","CameraOpenFile",0x26a,uVar1,"CameraOpenFile",param_2,
              pcVar4);
      uVar1 = 1;
    }
  }
  return uVar1;
}


// ==== FUNC CameraCloseFile @ 0010789c (fileoff-ish base 00100000)

undefined8 CameraCloseFile(undefined8 *param_1)

{
  undefined8 uVar1;
  
  if (param_1 == (undefined8 *)0x0) {
    uVar1 = 0xe;
  }
  else {
    uVar1 = 0;
    if ((FILE *)*param_1 != (FILE *)0x0) {
      fclose((FILE *)*param_1);
      uVar1 = 0;
      *param_1 = 0;
    }
  }
  return uVar1;
}


// ==== FUNC CameraReadFileSegment @ 001078e0 (fileoff-ish base 00100000)

undefined4 CameraReadFileSegment(undefined8 *param_1,void *param_2,uint *param_3)

{
  size_t sVar1;
  undefined4 uVar2;
  
  uVar2 = 0xe;
  if (((param_1 != (undefined8 *)0x0) && (param_2 != (void *)0x0)) && (param_3 != (uint *)0x0)) {
    if (*param_3 == 0) {
      uVar2 = 0xe;
    }
    else if ((FILE *)*param_1 == (FILE *)0x0) {
      uVar2 = 0xd;
    }
    else {
      sVar1 = fread(param_2,1,(ulong)*param_3,(FILE *)*param_1);
      uVar2 = 0x2f;
      if ((uint)sVar1 != 0) {
        uVar2 = 0;
      }
      *param_3 = (uint)sVar1;
    }
  }
  return uVar2;
}


// ==== FUNC CameraReadFile @ 00107958 (fileoff-ish base 00100000)

undefined4 CameraReadFile(char *param_1,undefined8 *param_2,uint param_3)

{
  FILE *__stream;
  size_t sVar1;
  int *piVar2;
  char *pcVar3;
  undefined4 uVar4;
  undefined8 uVar5;
  
  if (param_1 == (char *)0x0) {
    uVar4 = 0xe;
  }
  else {
    __stream = fopen(param_1,"rb");
    if (__stream == (FILE *)0x0) {
      uVar5 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28);
      piVar2 = (int *)__errno();
      pcVar3 = strerror(*piVar2);
      ais_log(0,5,"%s:%d %s %s: %s, %s\n","CameraOpenFile",0x26a,uVar5,"CameraOpenFile",param_1,
              pcVar3);
      uVar4 = 1;
    }
    else {
      uVar4 = 0xe;
      if ((param_3 != 0) && ((void *)*param_2 != (void *)0x0)) {
        sVar1 = fread((void *)*param_2,1,(ulong)param_3,__stream);
        uVar4 = 0x2f;
        if ((int)sVar1 != 0) {
          uVar4 = 0;
        }
      }
      fclose(__stream);
    }
  }
  return uVar4;
}


// ==== FUNC CameraSensorI2C_Init @ 00107a40 (fileoff-ish base 00100000)

void CameraSensorI2C_Init(void)

{
  CameraSensor_ConstructCCII2C(&DAT_0010b490);
                    /* WARNING: Could not recover jumptable at 0x00107a70. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_0010b490)();
  return;
}


// ==== FUNC CameraSensorI2C_DeInit @ 00107a74 (fileoff-ish base 00100000)

undefined4 CameraSensorI2C_DeInit(void)

{
  undefined4 uVar1;
  
  if (DAT_0010b4a8 == (code *)0x0) {
    uVar1 = 0;
  }
  else {
    uVar1 = (*DAT_0010b4a8)();
    std_memset(&DAT_0010b490,0,0x38);
  }
  return uVar1;
}


// ==== FUNC CameraSensorI2C_PowerUp @ 00107ac8 (fileoff-ish base 00100000)

undefined8 CameraSensorI2C_PowerUp(void)

{
  undefined8 uVar1;
  
  if (DAT_0010b498 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00107ad8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_0010b498)();
  return uVar1;
}


// ==== FUNC CameraSensorI2C_PowerDown @ 00107ae4 (fileoff-ish base 00100000)

undefined8 CameraSensorI2C_PowerDown(void)

{
  undefined8 uVar1;
  
  if (DAT_0010b4a0 == (code *)0x0) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00107af4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_0010b4a0)();
  return uVar1;
}


// ==== FUNC CameraSensorI2C_Write @ 00107b00 (fileoff-ish base 00100000)

undefined8 CameraSensorI2C_Write(long param_1)

{
  undefined8 uVar1;
  
  if ((param_1 == 0) || (DAT_0010b4b0 == (code *)0x0)) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00107b14. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_0010b4b0)();
  return uVar1;
}


// ==== FUNC CameraSensorI2C_Read @ 00107b20 (fileoff-ish base 00100000)

undefined8 CameraSensorI2C_Read(long param_1)

{
  undefined8 uVar1;
  
  if ((param_1 == 0) || (DAT_0010b4b8 == (code *)0x0)) {
    return 0;
  }
                    /* WARNING: Could not recover jumptable at 0x00107b34. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  uVar1 = (*DAT_0010b4b8)();
  return uVar1;
}


// ==== FUNC CameraSensorI2C_SetClockFrequency @ 00107b40 (fileoff-ish base 00100000)

void CameraSensorI2C_SetClockFrequency(void)

{
  ais_log(0,3,"%s:%d %s %s UNSUPPORTED API\n","CameraSensorI2C_SetClockFrequency",0x11d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),"CameraSensorI2C_SetClockFrequency");
  return;
}


// ==== FUNC CameraPrintVFERegisters @ 00107b74 (fileoff-ish base 00100000)

void CameraPrintVFERegisters(void)

{
  return;
}


// ==== FUNC CameraPrintCSIPHYRegisters @ 00107b7c (fileoff-ish base 00100000)

void CameraPrintCSIPHYRegisters(void)

{
  return;
}


// ==== FUNC CameraSensor_ConstructCCII2C @ 00107b84 (fileoff-ish base 00100000)

void CameraSensor_ConstructCCII2C(undefined8 *param_1)

{
  ais_log(0,5,"%s:%d %s %s\n","CameraSensor_ConstructCCII2C",0x2d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28),"CameraSensor_ConstructCCII2C");
  *param_1 = CameraSensorCCII2C_Init;
  param_1[1] = CameraSensorCCII2C_PowerUp;
  param_1[2] = CameraSensorCCII2C_PowerDown;
  param_1[3] = CameraSensorCCII2C_Deinit;
  param_1[4] = CameraSensorCCII2C_Write;
  param_1[5] = CameraSensorCCII2C_Read;
  param_1[6] = CameraSensorCCII2C_SetClockFrequency;
  return;
}


// ==== FUNC CameraSensorCCII2C_Init @ 00107c20 (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_Init(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_PowerUp @ 00107c2c (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_PowerUp(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_PowerDown @ 00107c38 (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_PowerDown(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_Deinit @ 00107c44 (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_Deinit(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_Write @ 00107c50 (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_Write(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_Read @ 00107c5c (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_Read(void)

{
  return 1;
}


// ==== FUNC CameraSensorCCII2C_SetClockFrequency @ 00107c68 (fileoff-ish base 00100000)

undefined8 CameraSensorCCII2C_SetClockFrequency(void)

{
  return 1;
}


// ==== FUNC CameraPrintISPIFRegisters @ 00107c74 (fileoff-ish base 00100000)

void CameraPrintISPIFRegisters(void)

{
  return;
}


// ==== FUNC CameraPlatform_GetCsidCore @ 00107c7c (fileoff-ish base 00100000)

ulong CameraPlatform_GetCsidCore(uint param_1)

{
  ulong uVar1;
  
  if ((param_1 < 6) && (DAT_0010be58 != 0)) {
    uVar1 = (ulong)*(byte *)(DAT_0010be58 + (ulong)param_1 * 0x234 + 8);
  }
  else {
    ais_log(0,3,"%s:%d %s Board not initialized, returning -1\n","CameraPlatform_GetCsidCore",0x79,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    uVar1 = 0xffffffff;
  }
  return uVar1;
}


// ==== FUNC CameraPlatformReadHWVersion @ 00107ce8 (fileoff-ish base 00100000)

bool CameraPlatformReadHWVersion(void)

{
  long lVar1;
  bool bVar2;
  int __fd;
  uint uVar3;
  ulong uVar4;
  ssize_t sVar5;
  long lVar6;
  char local_80 [8];
  char cStack_78;
  char acStack_77 [7];
  char cStack_70;
  char acStack_6f [15];
  char local_60 [40];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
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
  cStack_78 = s__sys_devices_soc0_soc_id_00103893[8];
  local_80 = (char  [8])s__sys_devices_soc0_soc_id_00103893._0_8_;
  acStack_6f._0_8_ = s__sys_devices_soc0_soc_id_00103893._17_8_;
  acStack_77 = (char  [7])s__sys_devices_soc0_soc_id_00103893._9_7_;
  cStack_70 = s__sys_devices_soc0_soc_id_00103893[0x10];
  uVar4 = __open_2(local_80,0);
  __fd = (int)uVar4;
  if (__fd < 1) {
    bVar2 = false;
  }
  else {
    sVar5 = read(__fd,local_60,0x1f);
    bVar2 = (int)sVar5 == -1;
    if (bVar2) {
      ais_log(0,3,"%s:%d %s Unable to read soc_id\n","CameraPlatformReadHWVersion",0x93,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    }
    else {
      lVar6 = strtol(local_60,(char **)0x0,0);
      DAT_0010be80 = (undefined4)lVar6;
      ais_log(0,4,"%s:%d %s read chipId %d\n","CameraPlatformReadHWVersion",0x98,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x20));
    }
    bVar2 = !bVar2;
    uVar3 = close(__fd);
    uVar4 = (ulong)uVar3;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return bVar2;
}


// ==== FUNC CameraPlatformReadPlatformId @ 00107e18 (fileoff-ish base 00100000)

undefined8 CameraPlatformReadPlatformId(void)

{
  long lVar1;
  undefined *puVar2;
  int __fd;
  int iVar3;
  ssize_t sVar4;
  undefined8 uVar5;
  char local_90 [8];
  char acStack_88 [8];
  char acStack_80 [8];
  char acStack_78 [6];
  char local_72 [2];
  char acStack_70 [16];
  char local_60 [40];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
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
  acStack_88 = (char  [8])s__sys_devices_soc0_platform_subty_00103822._8_8_;
  local_90 = (char  [8])s__sys_devices_soc0_platform_subty_00103822._0_8_;
  acStack_78 = (char  [6])s__sys_devices_soc0_platform_subty_00103822._24_6_;
  acStack_80 = (char  [8])s__sys_devices_soc0_platform_subty_00103822._16_8_;
  local_72 = (char  [2])s__sys_devices_soc0_platform_subty_00103822._30_2_;
  acStack_70._0_6_ = s__sys_devices_soc0_platform_subty_00103822._32_6_;
  __fd = __open_2(local_90,0);
  puVar2 = PTR_AIS_LOG_LVL_STR_0010a250;
  if (__fd < 1) {
LAB_00107f10:
    uVar5 = 0;
    iVar3 = -1;
  }
  else {
    sVar4 = read(__fd,local_60,0x1f);
    if ((int)sVar4 == -1) {
      ais_log(0,3,"%s:%d %s Unable to read platform_subtype_id\n","CameraPlatformReadPlatformId",
              0xb6,*(undefined8 *)(puVar2 + 0x18));
      close(__fd);
      goto LAB_00107f10;
    }
    iVar3 = atoi(local_60);
    close(__fd);
    uVar5 = 1;
    if (iVar3 == 0) {
      DAT_0010be88 = 1;
      ais_log(0,4,"%s:%d %s %s: platform type %d\n","CameraPlatformReadPlatformId",0xc6,
              *(undefined8 *)(puVar2 + 0x20),"CameraPlatformReadPlatformId",1);
      goto LAB_00107f4c;
    }
  }
  ais_log(0,3,"%s:%d %s %s: unsupported platform type %d\n","CameraPlatformReadPlatformId",0xca,
          *(undefined8 *)(puVar2 + 0x18),"CameraPlatformReadPlatformId",iVar3);
  DAT_0010be88 = 0;
LAB_00107f4c:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


// ==== FUNC CameraPlatformGetDevPath @ 00107f7c (fileoff-ish base 00100000)

undefined * CameraPlatformGetDevPath(int param_1,int param_2)

{
  long lVar1;
  
  lVar1 = 0;
  while ((*(int *)((long)&DAT_0010b4cc + lVar1) != param_1 ||
         (*(int *)((long)&DAT_0010b4d0 + lVar1) != param_2))) {
    lVar1 = lVar1 + 0x4c;
    if (lVar1 == 0x980) {
      return (undefined *)0x0;
    }
  }
  return &DAT_0010b4d4 + lVar1;
}


// ==== FUNC CameraPlatformGetFd @ 00107fcc (fileoff-ish base 00100000)

undefined4 CameraPlatformGetFd(int param_1,int param_2)

{
  long lVar1;
  
  lVar1 = 0;
  while ((*(int *)((long)&DAT_0010b4cc + lVar1) != param_1 ||
         (*(int *)((long)&DAT_0010b4d0 + lVar1) != param_2))) {
    lVar1 = lVar1 + 0x4c;
    if (lVar1 == 0x980) {
      return 0;
    }
  }
  return *(undefined4 *)((long)&DAT_0010b514 + lVar1);
}


// ==== FUNC CameraPlatformClearFd @ 0010801c (fileoff-ish base 00100000)

void CameraPlatformClearFd(int param_1,int param_2)

{
  long lVar1;
  
  lVar1 = 0;
  while ((*(int *)((long)&DAT_0010b4cc + lVar1) != param_1 ||
         (*(int *)((long)&DAT_0010b4d0 + lVar1) != param_2))) {
    lVar1 = lVar1 + 0x4c;
    if (lVar1 == 0x980) {
      return;
    }
  }
  *(undefined4 *)((long)&DAT_0010b514 + lVar1) = 0;
  return;
}


// ==== FUNC CameraRegisterWithSleep @ 00108064 (fileoff-ish base 00100000)

void CameraRegisterWithSleep(void)

{
  return;
}


// ==== FUNC CameraDeregisterWithSleep @ 0010806c (fileoff-ish base 00100000)

void CameraDeregisterWithSleep(void)

{
  return;
}


// ==== FUNC CameraPermitSleep @ 00108074 (fileoff-ish base 00100000)

void CameraPermitSleep(void)

{
  return;
}


// ==== FUNC CameraProhibitSleep @ 0010807c (fileoff-ish base 00100000)

void CameraProhibitSleep(void)

{
  return;
}


// ==== FUNC CameraPlatformRegisterCCIEventCallback @ 00108084 (fileoff-ish base 00100000)

undefined8 CameraPlatformRegisterCCIEventCallback(void)

{
  return 1;
}


// ==== FUNC CameraPlatform_WaitMicroSeconds @ 00108090 (fileoff-ish base 00100000)

void CameraPlatform_WaitMicroSeconds(void)

{
  return;
}


// ==== FUNC CameraSensorGPIOConfigCamera @ 00108098 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIOConfigCamera(void)

{
  return 1;
}


// ==== FUNC CameraSensorGPIOUnConfigCamera @ 001080a4 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIOUnConfigCamera(void)

{
  return 1;
}


// ==== FUNC CameraSensorGPIO_In @ 001080b0 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_In(void)

{
  return 1;
}


// ==== FUNC CameraSensorGPIO_Out @ 001080bc (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_Out(void)

{
  return 1;
}


// ==== FUNC CameraSensorCLKConfigMclk @ 001080c8 (fileoff-ish base 00100000)

undefined8 CameraSensorCLKConfigMclk(void)

{
  return 1;
}


// ==== FUNC CameraSensorCLKUnConfigMclk @ 001080d4 (fileoff-ish base 00100000)

undefined8 CameraSensorCLKUnConfigMclk(void)

{
  return 1;
}


// ==== FUNC CameraPlatformInit @ 001080e0 (fileoff-ish base 00100000)

uint CameraPlatformInit(void)

{
  long lVar1;
  uint uVar2;
  int iVar3;
  uint uVar4;
  int iVar5;
  int iVar6;
  int *piVar7;
  code *pcVar8;
  long lVar9;
  char *pcVar10;
  undefined8 uVar11;
  undefined8 uVar12;
  char *pcVar13;
  undefined4 uVar14;
  undefined8 *puVar15;
  undefined *puVar16;
  int local_294;
  uint local_290 [9];
  int local_26c;
  undefined4 local_260;
  char local_190 [32];
  undefined8 local_170;
  undefined8 uStack_168;
  undefined3 local_160;
  undefined5 uStack_15d;
  undefined3 uStack_158;
  undefined5 uStack_155;
  undefined8 local_150;
  undefined8 uStack_148;
  undefined8 uStack_140;
  undefined8 uStack_138;
  undefined8 local_130;
  undefined8 uStack_128;
  undefined8 uStack_120;
  undefined8 uStack_118;
  undefined8 local_110;
  undefined8 uStack_108;
  undefined8 uStack_100;
  undefined8 uStack_f8;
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
  undefined8 uStack_80;
  undefined8 uStack_78;
  long local_70;
  
  lVar1 = tpidr_el0;
  local_70 = *(long *)(lVar1 + 0x28);
  if (DAT_0010b4c8 != '\0') {
    ais_log(0,3,"%s:%d %s CameraPlatform already initialized\n","CameraPlatformInit",0x323,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18));
    uVar4 = 0;
    goto LAB_00108838;
  }
  std_memset(&DAT_0010b4c8,0,0x9c8);
  iVar3 = CameraOSServicesInitialize(0);
  uVar4 = 0;
  if ((iVar3 == 0) && (uVar4 = CameraPlatformReadHWVersion(), (uVar4 & 0xff) == 1)) {
    uVar4 = CameraPlatformReadPlatformId();
    puVar16 = PTR_AIS_LOG_LVL_STR_0010a250;
    if ((uVar4 & 0xff) == 1) {
      uStack_88 = 0;
      local_90 = 0;
      uStack_78 = 0;
      uStack_80 = 0;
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
      uStack_108 = 0;
      local_110 = 0;
      uStack_f8 = 0;
      uStack_100 = 0;
      uStack_128 = 0;
      local_130 = 0;
      uStack_118 = 0;
      uStack_120 = 0;
      uStack_148 = 0;
      local_150 = 0;
      uStack_138 = 0;
      uStack_140 = 0;
      uStack_168 = 0;
      local_170 = 0;
      uStack_158 = 0;
      uStack_155 = 0;
      local_160 = 0;
      uStack_15d = 0;
      local_190[8] = '\0';
      local_190[9] = '\0';
      local_190[10] = '\0';
      local_190[0xb] = '\0';
      local_190[0xc] = '\0';
      local_190[0xd] = '\0';
      local_190[0xe] = '\0';
      local_190[0xf] = '\0';
      local_190[0] = '\0';
      local_190[1] = '\0';
      local_190[2] = '\0';
      local_190[3] = '\0';
      local_190[4] = '\0';
      local_190[5] = '\0';
      local_190[6] = '\0';
      local_190[7] = '\0';
      local_190[0x18] = '\0';
      local_190[0x19] = '\0';
      local_190[0x1a] = '\0';
      local_190[0x1b] = '\0';
      local_190[0x1c] = '\0';
      local_190[0x1d] = '\0';
      local_190[0x1e] = '\0';
      local_190[0x1f] = '\0';
      local_190[0x10] = '\0';
      local_190[0x11] = '\0';
      local_190[0x12] = '\0';
      local_190[0x13] = '\0';
      local_190[0x14] = '\0';
      local_190[0x15] = '\0';
      local_190[0x16] = '\0';
      local_190[0x17] = '\0';
      ais_log(0,5,"%s:%d %s %s: E\n","CameraPlatformLoadDevPaths",0x109,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28),"CameraPlatformLoadDevPaths");
      snprintf(local_190,0x20,(char *)0x20,"/dev/media%d",0);
      iVar3 = __open_2(local_190,0x802);
      if (-1 < iVar3) {
        puVar15 = (undefined8 *)((ulong)local_290 | 4);
        uVar4 = 0;
        local_294 = 0;
        do {
          while( true ) {
            uVar4 = uVar4 + 1;
            iVar5 = ioctl(iVar3,0xc1007c00,&local_170);
            if (iVar5 < 0) {
              uVar11 = *(undefined8 *)(puVar16 + 0x18);
              piVar7 = (int *)__errno();
              pcVar10 = strerror(*piVar7);
              ais_log(0,3,"%s:%d %s Error: ioctl media_dev failed: %s\n\n",
                      "CameraPlatformLoadDevPaths",0x116,uVar11,pcVar10);
              close(iVar3);
              goto LAB_001086e8;
            }
            if (CONCAT53(uStack_15d,local_160) == 0x666e6f635f6d736d &&
                CONCAT35(uStack_158,uStack_15d) == 0x6769666e6f635f) break;
            close(iVar3);
            snprintf(local_190,0x20,(char *)0x20,"/dev/media%d",(ulong)uVar4);
            iVar3 = __open_2(local_190,0x802);
            if (iVar3 < 0) goto LAB_00108680;
          }
          local_290[0] = 0x80000000;
          *(undefined8 *)((long)puVar15 + 0xf4) = 0;
          *(undefined8 *)((long)puVar15 + 0xec) = 0;
          puVar15[0x1b] = 0;
          puVar15[0x1a] = 0;
          puVar15[0x1d] = 0;
          puVar15[0x1c] = 0;
          puVar15[0x17] = 0;
          puVar15[0x16] = 0;
          puVar15[0x19] = 0;
          puVar15[0x18] = 0;
          puVar15[0x13] = 0;
          puVar15[0x12] = 0;
          puVar15[0x15] = 0;
          puVar15[0x14] = 0;
          puVar15[0xf] = 0;
          puVar15[0xe] = 0;
          puVar15[0x11] = 0;
          puVar15[0x10] = 0;
          puVar15[0xb] = 0;
          puVar15[10] = 0;
          puVar15[0xd] = 0;
          puVar15[0xc] = 0;
          puVar15[7] = 0;
          puVar15[6] = 0;
          puVar15[9] = 0;
          puVar15[8] = 0;
          puVar15[3] = 0;
          puVar15[2] = 0;
          puVar15[5] = 0;
          puVar15[4] = 0;
          puVar15[1] = 0;
          *puVar15 = 0;
          while( true ) {
            iVar5 = ioctl(iVar3,0xc1007c01,local_290);
            uVar2 = local_290[0];
            if (iVar5 < 0) break;
            ais_log(0,5,"%s:%d %s entity name %s type 0x%x\n","CameraPlatformLoadDevPaths",0x12e,
                    *(undefined8 *)(puVar16 + 0x28),puVar15,local_26c);
            if (local_26c - 0x10f00U < 0xe) {
              lVar9 = (long)DAT_0010be4c;
              uVar14 = 2;
              switch(local_26c) {
              case 0x10f00:
                uVar14 = 3;
                break;
              default:
                goto code_r0x00108410;
              case 0x10f02:
                (&DAT_0010b4cc)[lVar9 * 0x13] = 1;
                snprintf(&DAT_0010b4d4 + lVar9 * 0x4c,0x40,(char *)0x40,"/dev/%s",puVar15);
                DAT_0010be4c = DAT_0010be4c + 1;
                goto LAB_0010834c;
              case 0x10f03:
                pcVar10 = &DAT_0010b4d4 + lVar9 * 0x4c;
                (&DAT_0010b4cc)[lVar9 * 0x13] = 0;
                (&DAT_0010b4d0)[lVar9 * 0x13] = local_294;
                snprintf(pcVar10,0x40,(char *)0x40,"/dev/%s",puVar15);
                iVar5 = __open_2(pcVar10,0x802);
                puVar16 = PTR_AIS_LOG_LVL_STR_0010a250;
                if (iVar5 < 1) {
                  ais_log(0,3,"%s:%d %s %s: cannot open \'%s\'\n","CameraPlatformLoadDevPaths",0x149
                          ,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),
                          "CameraPlatformLoadDevPaths",pcVar10);
                  local_294 = local_294 + 1;
                  goto LAB_0010834c;
                }
                (&DAT_0010b514)[lVar9 * 0x13] = iVar5;
                local_294 = local_294 + 1;
                goto LAB_0010856c;
              case 0x10f06:
                uVar14 = 4;
                break;
              case 0x10f0d:
                break;
              }
              pcVar10 = &DAT_0010b4d4 + lVar9 * 0x4c;
              (&DAT_0010b4cc)[lVar9 * 0x13] = uVar14;
              snprintf(pcVar10,0x40,(char *)0x40,"/dev/%s",puVar15);
              iVar5 = __open_2(pcVar10,2);
              puVar16 = PTR_AIS_LOG_LVL_STR_0010a250;
              if (iVar5 < 0) {
                ais_log(0,3,"%s:%d %s Open subdev failed: %s\n","CameraPlatformLoadDevPaths",0x163,
                        *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),pcVar10);
              }
              else {
                iVar6 = ioctl(iVar5,0xc00456c3,&DAT_0010b4d0 + lVar9 * 0x13);
                puVar16 = PTR_AIS_LOG_LVL_STR_0010a250;
                if (iVar6 < 0) {
                  ais_log(0,3,"%s:%d %s %s get subdev id failed rc %d\n",
                          "CameraPlatformLoadDevPaths",0x168,
                          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),pcVar10,iVar6);
                  close(iVar5);
                }
                else {
                  close(iVar5);
LAB_0010856c:
                  DAT_0010be4c = DAT_0010be4c + 1;
                  puVar16 = PTR_AIS_LOG_LVL_STR_0010a250;
                }
              }
            }
            else {
code_r0x00108410:
              ais_log(0,3,"%s:%d %s Unknown: %s - entity.type = 0x%x, group_id = 0x%x\n",
                      "CameraPlatformLoadDevPaths",0x17f,*(undefined8 *)(puVar16 + 0x18),puVar15,
                      local_26c,local_260);
            }
LAB_0010834c:
            local_290[0] = uVar2 | 0x80000000;
            *(undefined8 *)((long)puVar15 + 0xf4) = 0;
            *(undefined8 *)((long)puVar15 + 0xec) = 0;
            puVar15[0x1b] = 0;
            puVar15[0x1a] = 0;
            puVar15[0x1d] = 0;
            puVar15[0x1c] = 0;
            puVar15[0x17] = 0;
            puVar15[0x16] = 0;
            puVar15[0x19] = 0;
            puVar15[0x18] = 0;
            puVar15[0x13] = 0;
            puVar15[0x12] = 0;
            puVar15[0x15] = 0;
            puVar15[0x14] = 0;
            puVar15[0xf] = 0;
            puVar15[0xe] = 0;
            puVar15[0x11] = 0;
            puVar15[0x10] = 0;
            puVar15[0xb] = 0;
            puVar15[10] = 0;
            puVar15[0xd] = 0;
            puVar15[0xc] = 0;
            puVar15[7] = 0;
            puVar15[6] = 0;
            puVar15[9] = 0;
            puVar15[8] = 0;
            puVar15[3] = 0;
            puVar15[2] = 0;
            puVar15[5] = 0;
            puVar15[4] = 0;
            puVar15[1] = 0;
            *puVar15 = 0;
          }
          ais_log(0,5,"%s:%d %s Done enumerating media entities\n\n","CameraPlatformLoadDevPaths",
                  0x127,*(undefined8 *)(puVar16 + 0x28));
          close(iVar3);
          close(iVar3);
          snprintf(local_190,0x20,(char *)0x20,"/dev/media%d",(ulong)uVar4);
          iVar3 = __open_2(local_190,0x802);
        } while (-1 < iVar3);
      }
LAB_00108680:
      ais_log(0,5,"%s:%d %s Done discovering media devices\n\n","CameraPlatformLoadDevPaths",0x10f,
              *(undefined8 *)(puVar16 + 0x28));
LAB_001086e8:
      DAT_0010be50 = dlopen("libais_config.so",0x102);
      if (DAT_0010be50 == 0) {
        uVar12 = *(undefined8 *)(puVar16 + 0x18);
        lVar9 = dlerror();
        pcVar10 = "%s:%d %s %s: \'%s\' loading failed \'%s\'\n";
        uVar11 = 0x414;
LAB_001087c8:
        ais_log(0,3,pcVar10,"CameraPlatformLoadConfigLib",uVar11,uVar12,
                "CameraPlatformLoadConfigLib","libais_config.so",lVar9);
      }
      else {
        pcVar8 = (code *)dlsym(DAT_0010be50,"GetCameraConfigInterface");
        if (pcVar8 == (code *)0x0) {
          uVar12 = *(undefined8 *)(puVar16 + 0x18);
          lVar9 = dlerror();
          pcVar10 = "%s:%d %s %s: \'%s\' interface not found \'%s\'\n";
          uVar11 = 0x41a;
          goto LAB_001087c8;
        }
        puVar15 = (undefined8 *)(*pcVar8)();
        if (puVar15 == (undefined8 *)0x0) {
          uVar12 = *(undefined8 *)(puVar16 + 0x18);
          pcVar10 = "%s:%d %s %s: %s returns NULL\n";
          pcVar13 = "GetCameraConfigInterface";
          uVar11 = 0x421;
LAB_001087f8:
          ais_log(0,3,pcVar10,"CameraPlatformLoadConfigLib",uVar11,uVar12,
                  "CameraPlatformLoadConfigLib",pcVar13);
        }
        else {
          if ((code *)*puVar15 == (code *)0x0) {
            uVar12 = *(undefined8 *)(puVar16 + 0x18);
            pcVar10 = "%s:%d %s \'%s\' bad interface\n";
            uVar11 = 0x425;
          }
          else {
            iVar3 = (*(code *)*puVar15)();
            if (iVar3 == 0) {
              if ((code *)puVar15[3] == (code *)0x0) {
                uVar12 = *(undefined8 *)(puVar16 + 0x18);
                pcVar10 = "%s:%d %s %s: \'%s\' bad interface\n";
                pcVar13 = "libais_config.so";
                uVar11 = 0x42d;
              }
              else {
                iVar3 = (*(code *)puVar15[3])();
                if (iVar3 == 0x301) {
                  if ((code *)puVar15[2] == (code *)0x0) {
                    uVar12 = *(undefined8 *)(puVar16 + 0x18);
                    pcVar10 = "%s:%d %s %s: \'%s\' bad interface\n";
                    pcVar13 = "libais_config.so";
                    uVar11 = 0x436;
                  }
                  else {
                    DAT_0010be58 = (*(code *)puVar15[2])();
                    if (DAT_0010be58 == 0) {
                      uVar12 = *(undefined8 *)(puVar16 + 0x18);
                      pcVar10 = "%s:%d %s %s: \'%s\' GetCameraBoardInfo failed\n";
                      pcVar13 = "libais_config.so";
                      uVar11 = 0x43b;
                    }
                    else if ((code *)puVar15[4] == (code *)0x0) {
                      uVar12 = *(undefined8 *)(puVar16 + 0x18);
                      pcVar10 = "%s:%d %s %s: \'%s\' bad interface\n";
                      pcVar13 = "libais_config.so";
                      uVar11 = 0x43f;
                    }
                    else {
                      iVar3 = (*(code *)puVar15[4])(&DAT_0010be70,&DAT_0010be78);
                      if (iVar3 == 0) {
                        if ((DAT_0010be70 != 0) && (0 < DAT_0010be78)) {
                          pcVar8 = (code *)dlsym(DAT_0010be50,"GetCameraConfigPowerInterface");
                          if ((pcVar8 != (code *)0x0) &&
                             (DAT_0010be68 = (*pcVar8)(), DAT_0010be68 != 0)) {
                            ais_log(0,5,"%s:%d %s %s: \'%s\' supports Power Interface\n",
                                    "CameraPlatformLoadConfigLib",0x45f,
                                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28),
                                    "CameraPlatformLoadConfigLib","libais_config.so");
                          }
                          pcVar8 = (code *)dlsym(DAT_0010be50,"GetCameraConfigInitDeinitInterface");
                          if ((pcVar8 != (code *)0x0) &&
                             (DAT_0010be60 = (*pcVar8)(), DAT_0010be60 != 0)) {
                            ais_log(0,5,"%s:%d %s %s: \'%s\' supports InitDeinit Interface\n",
                                    "CameraPlatformLoadConfigLib",0x46c,
                                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28),
                                    "CameraPlatformLoadConfigLib","libais_config.so");
                          }
                          ais_log(0,5,"%s:%d %s %s: \'%s\' loaded successfully\n",
                                  "CameraPlatformLoadConfigLib",0x471,
                                  *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x28),
                                  "CameraPlatformLoadConfigLib","libais_config.so");
                          uVar4 = CameraSensorI2C_Init();
                          if (((uVar4 & 0xff) == 1) &&
                             (uVar4 = CameraPMEMInit(), (uVar4 & 0xff) == 1)) {
                            uVar4 = 1;
                            DAT_0010b4c8 = '\x01';
                            goto LAB_00108838;
                          }
                          goto LAB_00108834;
                        }
                        pcVar10 = "%s:%d %s %s: \'%s\' GetCameraChannelInfo(0x%p, %d) bad data\n";
                        uVar11 = 0x449;
                        uVar12 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18);
                        lVar9 = DAT_0010be70;
                        goto LAB_001087c8;
                      }
                      uVar12 = *(undefined8 *)(puVar16 + 0x18);
                      pcVar10 = "%s:%d %s %s: \'%s\' GetCameraChannelInfo failed\n";
                      pcVar13 = "libais_config.so";
                      uVar11 = 0x444;
                    }
                  }
                }
                else {
                  uVar12 = *(undefined8 *)(puVar16 + 0x18);
                  pcVar10 = "%s:%d %s %s: \'%s\' runtime version mismatch\n";
                  pcVar13 = "libais_config.so";
                  uVar11 = 0x432;
                }
              }
              goto LAB_001087f8;
            }
            uVar12 = *(undefined8 *)(puVar16 + 0x18);
            pcVar10 = "%s:%d %s \'%s\' CameraConfigInit failed\n";
            uVar11 = 0x429;
          }
          ais_log(0,3,pcVar10,"CameraPlatformLoadConfigLib",uVar11,uVar12,"libais_config.so");
        }
      }
      uVar4 = 0;
    }
  }
LAB_00108834:
  CameraPlatformDeinit();
LAB_00108838:
  if (*(long *)(lVar1 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC CameraSensorGPIO_Init @ 00108b3c (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_Init(void)

{
  return 1;
}


// ==== FUNC CameraPlatformDeinit @ 00108b48 (fileoff-ish base 00100000)

int CameraPlatformDeinit(void)

{
  char cVar1;
  int iVar2;
  
  cVar1 = CameraSensorI2C_DeInit();
  if (cVar1 == '\0') {
    ais_log(0,3,"%s:%d %s CameraSensorI2C_DeInit failed with %d\n","CameraPlatformDeinit",0x376,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),0);
  }
  cVar1 = CameraPMEMDeinit();
  if (cVar1 == '\0') {
    ais_log(0,3,"%s:%d %s CameraPMEMDeinit failed with %d\n","CameraPlatformDeinit",0x37c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),0);
  }
  DAT_0010be58 = 0;
  DAT_0010be68 = 0;
  DAT_0010be70 = 0;
  DAT_0010be78 = 0;
  if (DAT_0010be50 != 0) {
    if (DAT_0010be60 != 0) {
      (**(code **)(DAT_0010be60 + 8))();
    }
    dlclose(DAT_0010be50);
    DAT_0010be50 = 0;
  }
  DAT_0010be60 = 0;
  CameraOSServicesUninitialize();
  iVar2 = 0;
  if (DAT_0010be7c != 0) {
    iVar2 = close(DAT_0010be7c);
    DAT_0010be7c = 0;
  }
  DAT_0010b4c8 = 0;
  return iVar2;
}


// ==== FUNC CameraSensorGPIO_DeInit @ 00108c4c (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_DeInit(void)

{
  return 1;
}


// ==== FUNC CameraPlatformGetVirtualAddress @ 00108c58 (fileoff-ish base 00100000)

undefined8 CameraPlatformGetVirtualAddress(undefined4 param_1)

{
  ais_log(0,3,"%s:%d %s %s: unsupported %d\n","CameraPlatformGetVirtualAddress",0x3a4,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),"CameraPlatformGetVirtualAddress",
          param_1);
  return 0;
}


// ==== FUNC CameraPlatformGetInputDeviceInterface @ 00108ca8 (fileoff-ish base 00100000)

undefined8 CameraPlatformGetInputDeviceInterface(int param_1,uint *param_2)

{
  byte bVar1;
  long lVar2;
  
  if ((param_2 == (uint *)0x0) || (DAT_0010be58 == (int *)0x0)) {
    return 1;
  }
  if (*DAT_0010be58 == param_1) {
    lVar2 = 0;
  }
  else if (DAT_0010be58[0x8d] == param_1) {
    lVar2 = 1;
  }
  else if (DAT_0010be58[0x11a] == param_1) {
    lVar2 = 2;
  }
  else if (DAT_0010be58[0x1a7] == param_1) {
    lVar2 = 3;
  }
  else if (DAT_0010be58[0x234] == param_1) {
    lVar2 = 4;
  }
  else {
    if (DAT_0010be58[0x2c1] != param_1) {
      return 0;
    }
    lVar2 = 5;
  }
  bVar1 = *(byte *)(DAT_0010be58 + lVar2 * 0x8d + 2);
  *param_2 = (uint)bVar1;
  param_2[1] = (uint)bVar1;
  return 0;
}


// ==== FUNC CameraPlatformGetInputDeviceIndex @ 00108d58 (fileoff-ish base 00100000)

undefined8 CameraPlatformGetInputDeviceIndex(int param_1,uint *param_2,int *param_3)

{
  uint uVar1;
  
  if (((param_3 == (int *)0x0) || (param_2 == (uint *)0x0)) || (DAT_0010be58 == (int *)0x0)) {
    return 1;
  }
  if (*DAT_0010be58 == param_1) {
    uVar1 = 0;
  }
  else if (DAT_0010be58[0x8d] == param_1) {
    uVar1 = 1;
  }
  else if (DAT_0010be58[0x11a] == param_1) {
    uVar1 = 2;
  }
  else if (DAT_0010be58[0x1a7] == param_1) {
    uVar1 = 3;
  }
  else if (DAT_0010be58[0x234] == param_1) {
    uVar1 = 4;
  }
  else {
    if (DAT_0010be58[0x2c1] != param_1) {
      return 0;
    }
    uVar1 = 5;
  }
  *param_2 = uVar1;
  *param_3 = DAT_0010be58[(ulong)uVar1 * 0x8d + 1];
  return 0;
}


// ==== FUNC CameraPlatformGetSensorBoardType @ 00108e14 (fileoff-ish base 00100000)

long CameraPlatformGetSensorBoardType(uint param_1)

{
  long lVar1;
  
  lVar1 = DAT_0010be58 + (ulong)param_1 * 0x234;
  if (DAT_0010be58 == 0 || 5 < param_1) {
    lVar1 = 0;
  }
  return lVar1;
}


// ==== FUNC CameraSensorGPIO_GetIntrPinInfo @ 00108e38 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_GetIntrPinInfo(uint param_1,int param_2,undefined8 *param_3)

{
  undefined8 uVar1;
  ulong uVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  if (param_3 == (undefined8 *)0x0) {
    return 0;
  }
  uVar1 = 0;
  if ((param_1 < 6) && (DAT_0010be58 != 0)) {
    uVar2 = (ulong)param_1;
    lVar4 = DAT_0010be58 + uVar2 * 0x234;
    if (*(int *)(lVar4 + 0x1a4) == param_2) {
      puVar3 = (undefined8 *)(lVar4 + 0x1a4);
    }
    else {
      lVar4 = DAT_0010be58 + uVar2 * 0x234;
      if (*(int *)(lVar4 + 0x1c4) == param_2) {
        puVar3 = (undefined8 *)(lVar4 + 0x1c4);
      }
      else {
        lVar4 = DAT_0010be58 + uVar2 * 0x234;
        if (*(int *)(lVar4 + 0x1e4) != param_2) {
          return 0;
        }
        puVar3 = (undefined8 *)(lVar4 + 0x1e4);
      }
    }
    uVar7 = *puVar3;
    uVar6 = puVar3[3];
    uVar5 = puVar3[2];
    uVar1 = 1;
    param_3[1] = puVar3[1];
    *param_3 = uVar7;
    param_3[3] = uVar6;
    param_3[2] = uVar5;
  }
  return uVar1;
}


// ==== FUNC CameraPlatformGetChannelData @ 00108ec8 (fileoff-ish base 00100000)

undefined8 CameraPlatformGetChannelData(long param_1,int *param_2)

{
  undefined8 uVar1;
  long lVar2;
  undefined4 *puVar3;
  long lVar4;
  
  if ((param_1 == 0) || (param_2 == (int *)0x0)) {
    ais_log(0,3,"%s:%d %s %s: null parameter(s)\n","CameraPlatformGetChannelData",0x49e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),"CameraPlatformGetChannelData");
    uVar1 = 0xfffffffe;
  }
  else if (((DAT_0010be50 == 0) || (DAT_0010be70 == 0)) || (DAT_0010be78 < 1)) {
    ais_log(0,3,"%s:%d %s %s: bad state\n","CameraPlatformGetChannelData",0x4a3,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),"CameraPlatformGetChannelData");
    uVar1 = 0xfffffffd;
  }
  else if (*param_2 < DAT_0010be78) {
    ais_log(0,3,"%s:%d %s %s: need more data\n","CameraPlatformGetChannelData",0x4a8,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),"CameraPlatformGetChannelData");
    uVar1 = 0xfffffffc;
  }
  else {
    lVar2 = 0;
    puVar3 = (undefined4 *)(param_1 + 4);
    lVar4 = 1;
    while( true ) {
      puVar3[-1] = *(undefined4 *)(DAT_0010be70 + lVar2);
      *puVar3 = *(undefined4 *)(DAT_0010be70 + lVar2 + 4);
      puVar3[1] = *(undefined4 *)(DAT_0010be70 + lVar2 + 8);
      if (DAT_0010be78 <= lVar4) break;
      lVar2 = lVar2 + 0x14;
      puVar3 = puVar3 + 3;
      lVar4 = lVar4 + 1;
    }
    uVar1 = 0;
    *param_2 = DAT_0010be78;
  }
  return uVar1;
}


// ==== FUNC CameraDevmanRegister @ 00109028 (fileoff-ish base 00100000)

void CameraDevmanRegister(void)

{
  return;
}


// ==== FUNC CameraDevmanDeregister @ 00109030 (fileoff-ish base 00100000)

void CameraDevmanDeregister(void)

{
  return;
}


// ==== FUNC CameraDevmanSetPerfLevel @ 00109038 (fileoff-ish base 00100000)

void CameraDevmanSetPerfLevel(void)

{
  return;
}


// ==== FUNC CameraPlatform_GetChipId @ 00109040 (fileoff-ish base 00100000)

undefined4 CameraPlatform_GetChipId(void)

{
  return DAT_0010be80;
}


// ==== FUNC CameraPlatform_GetPlatformId @ 00109050 (fileoff-ish base 00100000)

undefined4 CameraPlatform_GetPlatformId(void)

{
  return DAT_0010be88;
}


// ==== FUNC CameraPlatform_GetVFEMaxClockInfo @ 00109060 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 CameraPlatform_GetVFEMaxClockInfo(undefined8 *param_1)

{
  undefined8 uVar1;
  
  uVar1 = _DAT_00103c00;
  param_1[1] = _UNK_00103c08;
  *param_1 = uVar1;
  return 0;
}


// ==== FUNC CameraPlatform_GetCPPMaxClockInfo @ 0010907c (fileoff-ish base 00100000)

undefined8 CameraPlatform_GetCPPMaxClockInfo(void)

{
  return 0;
}


// ==== FUNC CameraPlatform_GetNumberOfVFE @ 00109088 (fileoff-ish base 00100000)

undefined8 CameraPlatform_GetNumberOfVFE(void)

{
  return 1;
}


// ==== FUNC CameraSMMUMapCameraBuffer @ 00109094 (fileoff-ish base 00100000)

void CameraSMMUMapCameraBuffer(void)

{
  return;
}


// ==== FUNC CameraSMMUUnmapCameraBuffer @ 0010909c (fileoff-ish base 00100000)

void CameraSMMUUnmapCameraBuffer(void)

{
  return;
}


// ==== FUNC CameraSMMUMalloc @ 001090a4 (fileoff-ish base 00100000)

void CameraSMMUMalloc(undefined4 param_1)

{
  CameraAllocate(0,param_1);
  return;
}


// ==== FUNC CameraSMMUFree @ 001090b4 (fileoff-ish base 00100000)

void CameraSMMUFree(undefined8 param_1)

{
  CameraFree(0,param_1);
  return;
}


// ==== FUNC CameraSMMUGetDeviceAddress @ 001090c4 (fileoff-ish base 00100000)

void CameraSMMUGetDeviceAddress(void)

{
  return;
}


// ==== FUNC CameraSMMUGetPhysicalAddress @ 001090cc (fileoff-ish base 00100000)

void CameraSMMUGetPhysicalAddress(void)

{
  return;
}


// ==== FUNC CameraPlatformSMMU_Deinit @ 001090d4 (fileoff-ish base 00100000)

void CameraPlatformSMMU_Deinit(void)

{
  return;
}


// ==== FUNC vfe_execute_bracketing_callback @ 001090dc (fileoff-ish base 00100000)

void vfe_execute_bracketing_callback(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x001090e8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}


// ==== FUNC CameraPlatform_GetChipVersion @ 001090f0 (fileoff-ish base 00100000)

undefined8 CameraPlatform_GetChipVersion(void)

{
  return 0;
}


// ==== FUNC CameraPlatform_GetOrientation @ 001090fc (fileoff-ish base 00100000)

void CameraPlatform_GetOrientation(void)

{
  DAT_0010be90 = 0;
  return;
}


// ==== FUNC CameraPlatform_GetMasterIndex @ 00109110 (fileoff-ish base 00100000)

undefined8 CameraPlatform_GetMasterIndex(void)

{
  return 0;
}


// ==== FUNC CameraPlatform_Check_AXI_Recovery_Test_Registry @ 0010911c (fileoff-ish base 00100000)

undefined8 CameraPlatform_Check_AXI_Recovery_Test_Registry(void)

{
  return 0;
}


// ==== FUNC CameraPeripheralDeviceQueue_GetQueueType @ 00109128 (fileoff-ish base 00100000)

undefined8 CameraPeripheralDeviceQueue_GetQueueType(void)

{
  ais_log(0,3,"%s:%d %s %s - UNSUPPORTED API\n","CameraPeripheralDeviceQueue_GetQueueType",0x5e5,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010a250 + 0x18),
          "CameraPeripheralDeviceQueue_GetQueueType");
  return 0;
}


// ==== FUNC CameraSensorGPIO_ConfigCameraCCI @ 00109174 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_ConfigCameraCCI(void)

{
  return 1;
}


// ==== FUNC CameraSensorGPIO_UnConfigCameraCCI @ 00109180 (fileoff-ish base 00100000)

undefined8 CameraSensorGPIO_UnConfigCameraCCI(void)

{
  return 1;
}


// ==== FUNC CameraPlatformClockEnable @ 0010918c (fileoff-ish base 00100000)

undefined8 CameraPlatformClockEnable(void)

{
  return 0;
}


// ==== FUNC CameraPlatformClockDisable @ 00109198 (fileoff-ish base 00100000)

undefined8 CameraPlatformClockDisable(void)

{
  return 0;
}


// ==== FUNC snprintf @ 001091a4 (fileoff-ish base 00100000)

/* snprintf(char*, unsigned long pass_object_size1, char const*, ...) */

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  long lVar1;
  int iVar2;
  undefined8 in_x3;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 in_d0;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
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
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = __vsnprintf_chk((int)__s,__format,0,__maxlen,in_x3,&local_70,in_x6,in_x7,in_d0);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC CameraSensor_PowerOn @ 00109254 (fileoff-ish base 00100000)

undefined8 CameraSensor_PowerOn(void)

{
  return 1;
}


// ==== FUNC CameraSensorPowerOn @ 00109260 (fileoff-ish base 00100000)

undefined8 CameraSensorPowerOn(void)

{
  return 1;
}


// ==== FUNC CameraSensor_PowerOff @ 0010926c (fileoff-ish base 00100000)

undefined8 CameraSensor_PowerOff(void)

{
  return 1;
}


// ==== FUNC CameraSensorPowerOff @ 00109278 (fileoff-ish base 00100000)

undefined8 CameraSensorPowerOff(void)

{
  return 1;
}


// ==== FUNC CameraSensor_Webcam_PowerOn @ 00109284 (fileoff-ish base 00100000)

undefined8 CameraSensor_Webcam_PowerOn(void)

{
  return 1;
}


// ==== FUNC CameraSensor_Webcam_PowerOff @ 00109290 (fileoff-ish base 00100000)

undefined8 CameraSensor_Webcam_PowerOff(void)

{
  return 1;
}


// ==== FUNC CameraPMEMInit @ 0010929c (fileoff-ish base 00100000)

undefined8 CameraPMEMInit(void)

{
  return 1;
}


// ==== FUNC CameraPMEMDeinit @ 001092a8 (fileoff-ish base 00100000)

undefined8 CameraPMEMDeinit(void)

{
  return 1;
}


// ==== FUNC CameraPMEMMalloc @ 001092b4 (fileoff-ish base 00100000)

void CameraPMEMMalloc(undefined4 param_1)

{
  CameraAllocate(0,param_1);
  return;
}


// ==== FUNC CameraPMEMFree @ 001092c4 (fileoff-ish base 00100000)

void CameraPMEMFree(undefined8 param_1)

{
  CameraFree(0,param_1);
  return;
}


// ==== FUNC CameraPMEMMallocExt @ 001092d4 (fileoff-ish base 00100000)

void CameraPMEMMallocExt(undefined4 param_1)

{
  CameraAllocate(0,param_1);
  return;
}


// ==== FUNC CameraPMEMFreeExt @ 001092e4 (fileoff-ish base 00100000)

void CameraPMEMFreeExt(undefined8 param_1)

{
  CameraFree(0,param_1);
  return;
}


// ==== FUNC CameraPMEMGetPhysicalAddress @ 001092f4 (fileoff-ish base 00100000)

void CameraPMEMGetPhysicalAddress(void)

{
  return;
}


// ==== FUNC CameraPrintCSIDRegisters @ 001092fc (fileoff-ish base 00100000)

void CameraPrintCSIDRegisters(void)

{
  return;
}


// ==== FUNC __aarch64_ldadd4_acq_rel @ 00109310 (fileoff-ish base 00100000)

int __aarch64_ldadd4_acq_rel(int param_1,int *param_2)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  
  if (DAT_0010be98 != '\0') {
    LOAcquire();
    iVar3 = *param_2;
    *param_2 = iVar3 + param_1;
    LORelease();
    return iVar3;
  }
  do {
    iVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = iVar3 + param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return iVar3;
}


// ==== FUNC init_have_lse_atomics @ 00109340 (fileoff-ish base 00100000)

void init_have_lse_atomics(void)

{
  uint uVar1;
  int iVar2;
  undefined8 uVar3;
  uint uVar4;
  char acStack_6c [92];
  
  uVar3 = getauxval(0x10);
  if (((uint)uVar3 >> 8 & 1) == 0) {
    DAT_0010be98 = 0;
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
  DAT_0010be98 = uVar4 != 0;
  return;
}


// ==== FUNC FUN_001093e0 @ 001093e0 (fileoff-ish base 00100000)

void FUN_001093e0(void)

{
  (*(code *)PTR_0010a268)();
  return;
}


