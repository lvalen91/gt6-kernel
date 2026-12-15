// ==== FUNC _start @ 00103000 (fileoff-ish base 00100000)

void _start(void)

{
  _start_main();
  return;
}


// ==== FUNC _start_main @ 00103014 (fileoff-ish base 00100000)

undefined4 _start_main(undefined8 param_1)

{
  undefined *puVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined4 uVar4;
  qword *local_28;
  qword *pqStack_20;
  qword *local_18;
  
  local_28 = &__DT_PREINIT_ARRAY;
  pqStack_20 = &__DT_INIT_ARRAY;
  local_18 = &__DT_FINI_ARRAY;
  puVar2 = (undefined8 *)__libc_init(param_1,0,PTR_main_00109280,&local_28);
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p\n","ais_conn_init",0x39,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_conn_init",puVar2);
  uVar4 = 0xffffffff;
  if (puVar2 == (undefined8 *)0x0) {
    lVar3 = 3;
  }
  else {
    lVar3 = 6;
    puVar2[0x17] = 0;
    puVar2[0x16] = 0;
    puVar2[0x19] = 0;
    puVar2[0x18] = 0;
    *(undefined4 *)(puVar2 + 0x19) = 0xffffffff;
    uVar4 = 0;
    puVar2[0x13] = 0;
    puVar2[0x12] = 0;
    puVar2[0x15] = 0;
    puVar2[0x14] = 0;
    puVar2[0xf] = 0;
    puVar2[0xe] = 0;
    puVar2[0x11] = 0;
    puVar2[0x10] = 0;
    puVar2[0xb] = 0;
    puVar2[10] = 0;
    puVar2[0xd] = 0;
    puVar2[0xc] = 0;
    puVar2[7] = 0;
    puVar2[6] = 0;
    puVar2[9] = 0;
    puVar2[8] = 0;
    puVar2[3] = 0;
    puVar2[2] = 0;
    puVar2[5] = 0;
    puVar2[4] = 0;
    puVar2[1] = 0;
    *puVar2 = 0;
    *(undefined4 *)puVar2 = 0;
  }
  ais_log(0xe,lVar3,"%s:%d %s X %s 0x%p %d\n","ais_conn_init",0x49,
          *(undefined8 *)(puVar1 + lVar3 * 8),"ais_conn_init",puVar2,uVar4);
  return uVar4;
}


// ==== FUNC ais_conn_init @ 00103058 (fileoff-ish base 00100000)

undefined4 ais_conn_init(undefined8 *param_1)

{
  undefined *puVar1;
  long lVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p\n","ais_conn_init",0x39,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_conn_init",param_1);
  uVar3 = 0xffffffff;
  if (param_1 == (undefined8 *)0x0) {
    lVar2 = 3;
  }
  else {
    lVar2 = 6;
    param_1[0x17] = 0;
    param_1[0x16] = 0;
    param_1[0x19] = 0;
    param_1[0x18] = 0;
    *(undefined4 *)(param_1 + 0x19) = 0xffffffff;
    uVar3 = 0;
    param_1[0x13] = 0;
    param_1[0x12] = 0;
    param_1[0x15] = 0;
    param_1[0x14] = 0;
    param_1[0xf] = 0;
    param_1[0xe] = 0;
    param_1[0x11] = 0;
    param_1[0x10] = 0;
    param_1[0xb] = 0;
    param_1[10] = 0;
    param_1[0xd] = 0;
    param_1[0xc] = 0;
    param_1[7] = 0;
    param_1[6] = 0;
    param_1[9] = 0;
    param_1[8] = 0;
    param_1[3] = 0;
    param_1[2] = 0;
    param_1[5] = 0;
    param_1[4] = 0;
    param_1[1] = 0;
    *param_1 = 0;
    *(undefined4 *)param_1 = 0;
  }
  ais_log(0xe,lVar2,"%s:%d %s X %s 0x%p %d\n","ais_conn_init",0x49,
          *(undefined8 *)(puVar1 + lVar2 * 8),"ais_conn_init",param_1,uVar3);
  return uVar3;
}


// ==== FUNC ais_conn_open @ 00103130 (fileoff-ish base 00100000)

undefined4 ais_conn_open(undefined8 *param_1,undefined4 param_2,undefined4 param_3)

{
  undefined *puVar1;
  long lVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xe,5,"%s:%d %s E %s 0x%p %d %d\n","ais_conn_open",0x59,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_conn_open",param_1,param_2,
          param_3);
  uVar3 = 0xffffffff;
  if (param_1 == (undefined8 *)0x0) {
    lVar2 = 3;
  }
  else {
    param_1[0x17] = 0;
    param_1[0x16] = 0;
    param_1[0x19] = 0;
    param_1[0x18] = 0;
    param_1[0x13] = 0;
    param_1[0x12] = 0;
    param_1[0x15] = 0;
    param_1[0x14] = 0;
    param_1[0xf] = 0;
    param_1[0xe] = 0;
    param_1[0x11] = 0;
    param_1[0x10] = 0;
    param_1[0xb] = 0;
    param_1[10] = 0;
    param_1[0xd] = 0;
    param_1[0xc] = 0;
    param_1[7] = 0;
    param_1[6] = 0;
    param_1[9] = 0;
    param_1[8] = 0;
    param_1[3] = 0;
    param_1[2] = 0;
    param_1[5] = 0;
    param_1[4] = 0;
    param_1[1] = 0;
    *param_1 = 0;
    *(undefined4 *)(param_1 + 0x19) = 0xffffffff;
    *(undefined4 *)((long)param_1 + 4) = param_2;
    *(undefined4 *)(param_1 + 1) = param_3;
    pthread_mutex_init((pthread_mutex_t *)((long)param_1 + 0xc),(pthread_mutexattr_t *)0x0);
    uVar3 = 0;
    lVar2 = 5;
    *(undefined4 *)((long)param_1 + 0xcc) = 0;
    *(undefined4 *)param_1 = 1;
  }
  ais_log(0xe,lVar2,"%s:%d %s X %s 0x%p %d %d %d\n","ais_conn_open",0x7d,
          *(undefined8 *)(puVar1 + lVar2 * 8),"ais_conn_open",param_1,param_2,param_3,uVar3);
  return uVar3;
}


// ==== FUNC ais_conn_close @ 00103240 (fileoff-ish base 00100000)

int ais_conn_close(int *param_1)

{
  pthread_mutex_t *__mutex;
  int iVar1;
  long lVar2;
  undefined *puVar3;
  long lVar4;
  int iVar5;
  ulong uVar6;
  uint uVar7;
  timespec local_58;
  long local_48;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  ais_log(0xe,5,"%s:%d %s E %s 0x%p\n","ais_conn_close",0x8b,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_conn_close",param_1);
  if (param_1 == (int *)0x0) {
    uVar6 = 3;
    iVar5 = -1;
  }
  else {
    param_1[0x30] = 1;
    if (param_1[0x32] < 0) {
      iVar5 = 0;
      iVar1 = *param_1;
    }
    else {
      shutdown(param_1[0x32],2);
      iVar5 = close(param_1[0x32]);
      param_1[0x32] = -1;
      iVar1 = *param_1;
    }
    if (iVar1 != 0) {
      local_58.tv_sec = 0;
      local_58.tv_nsec = 0;
      clock_gettime(0,&local_58);
      lVar4 = local_58.tv_nsec + 300000000;
      if (699999999 < local_58.tv_nsec) {
        local_58.tv_sec = local_58.tv_sec + 1;
        lVar4 = local_58.tv_nsec + -700000000;
      }
      local_58.tv_nsec = lVar4;
      __mutex = (pthread_mutex_t *)(param_1 + 3);
      pthread_mutex_timedlock(__mutex,&local_58);
      *param_1 = 0;
      pthread_mutex_unlock(__mutex);
      ais_conn_flush(param_1,0);
      pthread_mutex_destroy(__mutex);
      param_1[0x33] = 1;
    }
    uVar7 = 5;
    if (iVar5 != 0) {
      uVar7 = 3;
    }
    uVar6 = (ulong)uVar7;
  }
  ais_log(0xe,uVar6,"%s:%d %s X %s 0x%p %d\n","ais_conn_close",0xb4,
          *(undefined8 *)(puVar3 + uVar6 * 8),"ais_conn_close",param_1,iVar5);
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar5;
}


// ==== FUNC ais_conn_flush @ 001033e8 (fileoff-ish base 00100000)

undefined4 ais_conn_flush(long param_1,int param_2)

{
  int iVar1;
  undefined *puVar2;
  int iVar3;
  uint uVar4;
  long lVar5;
  int *piVar6;
  undefined4 uVar7;
  long lVar8;
  long lVar9;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  uVar4 = 3;
  ais_log(0xe,3,"%s:%d %s E %s 0x%p %d\n","ais_conn_flush",799,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x18),"ais_conn_flush",param_1,param_2);
  if (param_1 == 0) {
    uVar7 = 0xffffffff;
  }
  else {
    iVar3 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 0xc));
    if (iVar3 == 0) {
      uVar4 = *(uint *)(param_1 + 0x34);
      if (param_2 == 0) {
        uVar4 = (uint)(uVar4 == 0);
        *(uint *)(param_1 + 0x34) = uVar4;
      }
      piVar6 = (int *)(param_1 + (long)(int)uVar4 * 4 + 0x38);
      if (0 < *piVar6) {
        lVar8 = 0;
        lVar5 = (long)(int)uVar4;
        lVar9 = param_1 + 0x48;
        do {
          close(*(int *)(lVar9 + lVar5 * 0x40));
          lVar5 = (long)*(int *)(param_1 + 0x34);
          lVar8 = lVar8 + 1;
          lVar9 = lVar9 + 0x10;
          piVar6 = (int *)(param_1 + lVar5 * 4 + 0x38);
        } while (lVar8 < *piVar6);
      }
      *piVar6 = 0;
      ais_log(0xe,3,"%s:%d %s E %s 0x%p %d\n","ais_conn_flush",0x338,*(undefined8 *)(puVar2 + 0x18),
              "ais_conn_flush",param_1,
              *(undefined4 *)(param_1 + (long)*(int *)(param_1 + 0x34) * 4 + 0x38));
      uVar7 = 0;
      iVar1 = *(int *)(param_1 + 0xcc);
    }
    else {
      uVar7 = 0xfffffffe;
      iVar1 = *(int *)(param_1 + 0xcc);
    }
    if (iVar1 == 0) {
      pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 0xc));
    }
    uVar4 = 6;
    if (iVar3 != 0) {
      uVar4 = 3;
    }
  }
  ais_log(0xe,uVar4,"%s:%d %s X %s 0x%p %d %d\n","ais_conn_flush",0x343,
          *(undefined8 *)(puVar2 + (ulong)uVar4 * 8),"ais_conn_flush",param_1,param_2,uVar7);
  return uVar7;
}


// ==== FUNC ais_conn_copy @ 00103590 (fileoff-ish base 00100000)

int ais_conn_copy(undefined4 *param_1,undefined4 *param_2)

{
  int iVar1;
  
  *param_2 = *param_1;
  param_2[1] = param_1[1];
  param_2[2] = param_1[2];
  iVar1 = pthread_mutex_init((pthread_mutex_t *)(param_2 + 3),(pthread_mutexattr_t *)0x0);
  *(undefined8 *)(param_2 + 0xe) = 0;
  param_2[0xd] = 0;
  param_2[0x30] = 0;
  param_2[0x33] = 0;
  return iVar1;
}


// ==== FUNC ais_conn_accept @ 001035e8 (fileoff-ish base 00100000)

int ais_conn_accept(int *param_1,undefined4 *param_2,undefined4 param_3)

{
  pthread_mutex_t *__mutex;
  long lVar1;
  undefined *puVar2;
  int iVar3;
  int iVar4;
  int *piVar5;
  undefined4 *puVar6;
  ulong uVar7;
  size_t __maxlen;
  char *pcVar8;
  uint uVar9;
  char *__s;
  undefined8 uVar10;
  socklen_t local_e4;
  sockaddr local_e0;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 local_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined6 uStack_88;
  undefined2 local_82;
  undefined6 uStack_80;
  undefined8 uStack_7a;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  uStack_7a = 0;
  uStack_80 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_88 = 0;
  local_82 = 0;
  uStack_90 = 0;
  pcVar8 = "%s:%d %s E %s 0x%p 0x%p %d\n";
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  local_e0.sa_data[6] = '\0';
  local_e0.sa_data[7] = '\0';
  local_e0.sa_data[8] = '\0';
  local_e0.sa_data[9] = '\0';
  local_e0.sa_data[10] = '\0';
  local_e0.sa_data[0xb] = '\0';
  local_e0.sa_data[0xc] = '\0';
  local_e0.sa_data[0xd] = '\0';
  local_e0.sa_family = 0;
  local_e0.sa_data[0] = '\0';
  local_e0.sa_data[1] = '\0';
  local_e0.sa_data[2] = '\0';
  local_e0.sa_data[3] = '\0';
  local_e0.sa_data[4] = '\0';
  local_e0.sa_data[5] = '\0';
  uStack_c8 = 0;
  uStack_d0 = 0;
  local_e4 = 0;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p 0x%p %d\n","ais_conn_accept",0xdf,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_conn_accept",param_1,param_2,
          param_3);
  if (param_1 == (int *)0x0) {
    uVar7 = 3;
    iVar3 = -1;
    goto LAB_001037a0;
  }
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    iVar3 = -0xb;
    goto LAB_001037a0;
  }
  __mutex = (pthread_mutex_t *)(param_1 + 3);
  iVar3 = pthread_mutex_lock(__mutex);
  if (iVar3 == 0) {
    if (*param_1 == 1) {
      __s = (char *)((ulong)&local_e0 | 2);
      uStack_7a = 0;
      uStack_80 = 0;
      uStack_98 = 0;
      local_a0 = 0;
      uStack_88 = 0;
      local_82 = 0;
      uStack_90 = 0;
      uStack_b8 = 0;
      local_c0 = 0;
      uStack_a8 = 0;
      uStack_b0 = 0;
      local_e0.sa_data[6] = '\0';
      local_e0.sa_data[7] = '\0';
      local_e0.sa_data[8] = '\0';
      local_e0.sa_data[9] = '\0';
      local_e0.sa_data[10] = '\0';
      local_e0.sa_data[0xb] = '\0';
      local_e0.sa_data[0xc] = '\0';
      local_e0.sa_data[0xd] = '\0';
      uStack_c8 = 0;
      uStack_d0 = 0;
      local_e0.sa_family = 1;
      local_e0.sa_data[0] = '\0';
      local_e0.sa_data[1] = '\0';
      local_e0.sa_data[2] = '\0';
      local_e0.sa_data[3] = '\0';
      local_e0.sa_data[4] = '\0';
      local_e0.sa_data[5] = '\0';
      snprintf(__s,__maxlen,pcVar8);
      iVar4 = param_1[0x32];
      if (iVar4 < 0) {
        unlink(__s);
        iVar4 = socket(1,1,0);
        if (iVar4 < 0) {
          uVar10 = *(undefined8 *)(puVar2 + 0x18);
          puVar6 = (undefined4 *)__errno();
          ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d\n","ais_conn_accept",0x106,uVar10,"ais_conn_accept",
                  0x106,param_1,*puVar6);
          iVar3 = -4;
        }
        else {
          iVar3 = bind(iVar4,&local_e0,0x6e);
          if (iVar3 < 0) {
            uVar10 = *(undefined8 *)(puVar2 + 0x18);
            puVar6 = (undefined4 *)__errno();
            ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d\n","ais_conn_accept",0x10e,uVar10,
                    "ais_conn_accept",0x10e,param_1,iVar3,*puVar6);
            iVar3 = -5;
          }
          else {
            iVar3 = chmod(__s,0x1b6);
            if (-1 < iVar3) {
              listen(iVar4,param_1[2]);
              param_1[0x32] = iVar4;
              goto LAB_00103704;
            }
            uVar10 = *(undefined8 *)(puVar2 + 0x18);
            puVar6 = (undefined4 *)__errno();
            ais_log(0xe,3,"%s:%d %s E %s:%d %p %d %d\n","ais_conn_accept",0x115,uVar10,
                    "ais_conn_accept",0x115,param_1,iVar3,*puVar6);
            iVar3 = -6;
          }
        }
      }
      else {
        iVar3 = 0;
LAB_00103704:
        local_e4 = 0x6e;
        iVar4 = accept(iVar4,&local_e0,&local_e4);
        if ((iVar4 != -1) && (param_1[0x30] == 0)) {
          ais_conn_copy(param_1,param_2);
          param_2[0x32] = iVar4;
          *param_2 = 2;
          pthread_mutex_unlock(__mutex);
          uVar9 = 6;
          if (iVar3 != 0) {
            uVar9 = 3;
          }
          uVar7 = (ulong)uVar9;
          goto LAB_001037a0;
        }
        uVar10 = *(undefined8 *)(puVar2 + 0x18);
        piVar5 = (int *)__errno();
        iVar3 = *piVar5;
        pcVar8 = strerror(iVar3);
        ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d(%s) %d\n","ais_conn_accept",0x123,uVar10,
                "ais_conn_accept",0x123,param_1,iVar4,iVar3,pcVar8,param_1[0x30]);
        iVar3 = -7;
      }
    }
    else {
      iVar3 = -3;
    }
  }
  else {
    iVar3 = -2;
  }
  pthread_mutex_unlock(__mutex);
  uVar7 = 3;
LAB_001037a0:
  ais_log(0xe,uVar7,"%s:%d %s X %s 0x%p 0x%p %d %d\n","ais_conn_accept",0x133,
          *(undefined8 *)(puVar2 + uVar7 * 8),"ais_conn_accept",param_1,param_2,param_3,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC snprintf @ 00103980 (fileoff-ish base 00100000)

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
  iVar2 = vsnprintf(__s,0x6c,"%s/ais_socket_%d",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_conn_send @ 00103a2c (fileoff-ish base 00100000)

undefined4 ais_conn_send(int *param_1,void *param_2,uint param_3)

{
  long lVar1;
  bool bVar2;
  undefined *puVar3;
  int iVar4;
  ssize_t sVar5;
  undefined4 *puVar6;
  ulong uVar7;
  uint uVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  undefined8 uVar11;
  iovec local_a0;
  msghdr local_90;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_90.msg_flags = 0;
  local_90._52_4_ = 0;
  local_90.msg_iovlen = 0;
  local_90.msg_iov = (iovec *)0x0;
  local_90.msg_controllen = 0;
  local_90.msg_control = (void *)0x0;
  local_90.msg_namelen = 0;
  local_90._12_4_ = 0;
  local_90.msg_name = (void *)0x0;
  local_a0.iov_base = (void *)0x0;
  local_a0.iov_len = 0;
  ais_log(0xe,8,"%s:%d %s E %s 0x%p 0x%p %d\n","ais_conn_send",0x1be,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x40),"ais_conn_send",param_1,param_2,
          param_3);
  uVar7 = 3;
  uVar9 = 0xffffffff;
  if (((param_1 == (int *)0x0) || (param_2 == (void *)0x0)) || (param_3 == 0)) goto LAB_00103b90;
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    uVar9 = 0xfffffff5;
    goto LAB_00103b90;
  }
  iVar4 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 3));
  if (iVar4 == 0) {
    if (*param_1 == 2) {
      local_a0.iov_len = (size_t)param_3;
      bVar2 = true;
      local_90.msg_iov = &local_a0;
      local_90.msg_namelen = 0;
      local_90._12_4_ = 0;
      local_90.msg_name = (void *)0x0;
      local_90.msg_iovlen = 1;
      local_90.msg_controllen = 0;
      local_90.msg_flags = 0;
      local_90._52_4_ = 0;
      local_90.msg_control = (void *)0x0;
      local_a0.iov_base = param_2;
      sVar5 = sendmsg(param_1[0x32],&local_90,0);
      if ((uint)sVar5 == param_3) {
        uVar9 = 0;
        uVar10 = 0;
        iVar4 = param_1[0x33];
        goto joined_r0x00103b70;
      }
      uVar11 = *(undefined8 *)(puVar3 + 0x18);
      puVar6 = (undefined4 *)__errno();
      ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d\n","ais_conn_send",0x1e6,uVar11,"ais_conn_send",0x1e6
              ,param_1,(uint)sVar5,*puVar6);
      uVar9 = 0xfffffffc;
      uVar10 = 0xfffffffc;
      iVar4 = param_1[0x33];
    }
    else {
      uVar9 = 0xfffffffd;
      uVar10 = 0xfffffffd;
      iVar4 = param_1[0x33];
    }
    bVar2 = false;
  }
  else {
    bVar2 = false;
    uVar9 = 0xfffffffe;
    uVar10 = 0xfffffffe;
    iVar4 = param_1[0x33];
  }
joined_r0x00103b70:
  if (iVar4 == 0) {
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
    uVar10 = uVar9;
  }
  uVar9 = 0;
  if (!bVar2) {
    uVar9 = uVar10;
  }
  uVar8 = 8;
  if (!bVar2) {
    uVar8 = 3;
  }
  uVar7 = (ulong)uVar8;
LAB_00103b90:
  ais_log(0xe,uVar7,"%s:%d %s X %s 0x%p 0x%p %d %d\n","ais_conn_send",0x1f5,
          *(undefined8 *)(puVar3 + uVar7 * 8),"ais_conn_send",param_1,param_2,param_3,uVar9);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
}


// ==== FUNC ais_conn_recv @ 00103c54 (fileoff-ish base 00100000)

undefined4 ais_conn_recv(int *param_1,void *param_2,uint *param_3)

{
  long lVar1;
  bool bVar2;
  undefined *puVar3;
  int iVar4;
  ssize_t sVar5;
  uint *puVar6;
  ulong uVar7;
  undefined8 uVar8;
  uint uVar9;
  undefined4 uVar10;
  uint uVar11;
  undefined4 uVar12;
  iovec local_b0;
  msghdr local_a0;
  long local_68;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  local_a0.msg_flags = 0;
  local_a0._52_4_ = 0;
  local_a0.msg_iovlen = 0;
  local_a0.msg_iov = (iovec *)0x0;
  local_a0.msg_controllen = 0;
  local_a0.msg_control = (void *)0x0;
  local_a0.msg_namelen = 0;
  local_a0._12_4_ = 0;
  local_a0.msg_name = (void *)0x0;
  local_b0.iov_base = (void *)0x0;
  local_b0.iov_len = 0;
  if (param_3 == (uint *)0x0) {
    uVar9 = 0;
  }
  else {
    uVar9 = *param_3;
  }
  puVar6 = param_3;
  ais_log(0xe,8,"%s:%d %s E %s 0x%p 0x%p 0x%p | %d\n","ais_conn_recv",0x20a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x40),"ais_conn_recv",param_1,param_2,
          param_3,uVar9);
  uVar10 = (undefined4)((ulong)puVar6 >> 0x20);
  if ((((param_1 == (int *)0x0) || (param_2 == (void *)0x0)) || (param_3 == (uint *)0x0)) ||
     (*param_3 == 0)) {
    uVar10 = 0xffffffff;
    uVar7 = 3;
    uVar8 = *(undefined8 *)(puVar3 + 0x18);
    goto joined_r0x00103d38;
  }
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    uVar10 = 0xfffffff5;
    uVar8 = *(undefined8 *)(puVar3 + 0x18);
    goto joined_r0x00103d38;
  }
  iVar4 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 3));
  if (iVar4 == 0) {
    if (*param_1 == 2) {
      local_b0.iov_len = (size_t)*param_3;
      local_a0.msg_iov = &local_b0;
      local_a0.msg_namelen = 0;
      local_a0._12_4_ = 0;
      local_a0.msg_name = (void *)0x0;
      local_a0.msg_iovlen = 1;
      local_a0.msg_controllen = 0;
      local_a0.msg_flags = 0;
      local_a0._52_4_ = 0;
      local_a0.msg_control = (void *)0x0;
      local_b0.iov_base = param_2;
      sVar5 = recvmsg(param_1[0x32],&local_a0,0);
      uVar11 = (uint)sVar5;
      if (((int)uVar11 < 1) || (param_1[0x30] != 0)) {
        uVar8 = *(undefined8 *)(puVar3 + 0x18);
        puVar6 = (uint *)__errno();
        uVar9 = *puVar6;
        ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d %d\n","ais_conn_recv",0x232,uVar8,"ais_conn_recv",
                0x232,param_1,CONCAT44(uVar10,uVar11),uVar9,param_1[0x30]);
        bVar2 = false;
        uVar12 = 0xfffffffc;
        iVar4 = param_1[0x33];
      }
      else {
        uVar12 = 0;
        bVar2 = true;
        *param_3 = uVar11;
        iVar4 = param_1[0x33];
      }
    }
    else {
      bVar2 = false;
      uVar12 = 0xfffffffd;
      iVar4 = param_1[0x33];
    }
    if (iVar4 != 0) goto LAB_00103e30;
LAB_00103e7c:
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
  }
  else {
    bVar2 = false;
    uVar12 = 0xfffffffe;
    iVar4 = param_1[0x33];
    if (iVar4 == 0) goto LAB_00103e7c;
LAB_00103e30:
    ais_log(0xe,3,"%s:%d %s %s:%d 0x%p  %d, ================mutex has destroy=============\n",
            "ais_conn_recv",0x23f,*(undefined8 *)(puVar3 + 0x18),"ais_conn_recv",0x23f,param_1,iVar4
            ,uVar9);
  }
  uVar10 = 0;
  if (!bVar2) {
    uVar10 = uVar12;
  }
  uVar9 = 8;
  if (!bVar2) {
    uVar9 = 3;
  }
  uVar7 = (ulong)uVar9;
  uVar8 = *(undefined8 *)(puVar3 + uVar7 * 8);
joined_r0x00103d38:
  if (param_3 == (uint *)0x0) {
    uVar9 = 0;
  }
  else {
    uVar9 = *param_3;
  }
  ais_log(0xe,uVar7,"%s:%d %s X %s 0x%p 0x%p 0x%p | %d %d\n","ais_conn_recv",0x246,uVar8,
          "ais_conn_recv",param_1,param_2,param_3,uVar9,uVar10);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar10;
}


// ==== FUNC ais_conn_import @ 00103f10 (fileoff-ish base 00100000)

undefined4 ais_conn_import(int *param_1,long *param_2,int param_3,undefined4 param_4)

{
  uint uVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  ssize_t sVar5;
  undefined4 *puVar6;
  undefined8 *puVar7;
  long lVar8;
  undefined4 uVar9;
  long lVar10;
  long *plVar11;
  ulong uVar12;
  ulong uVar13;
  undefined8 uVar14;
  undefined8 uVar15;
  iovec local_d0;
  msghdr local_c0;
  ulong local_88 [5];
  
  puVar3 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar2 = tpidr_el0;
  local_88[4] = *(long *)(lVar2 + 0x28);
  local_88[0] = 0;
  local_c0.msg_flags = 0;
  local_c0._52_4_ = 0;
  local_c0.msg_iovlen = 0;
  local_c0.msg_iov = (iovec *)0x0;
  local_c0.msg_controllen = 0;
  local_c0.msg_control = (ulong *)0x0;
  local_c0.msg_namelen = 0;
  local_c0._12_4_ = 0;
  local_c0.msg_name = (void *)0x0;
  local_d0.iov_base = (ulong *)0x0;
  local_d0.iov_len = 0;
  local_88[1] = 0;
  local_88[2] = 0;
  local_88[3] = 0;
  if (param_2 == (long *)0x0) {
    ais_log(0xe,6,"%s:%d %s E %s 0x%p 0x%p | 0x%p %d %d\n","ais_conn_import",0x2b7,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_conn_import",param_1,0,0,
            param_3,param_4);
    lVar8 = 0;
    puVar7 = (undefined8 *)(puVar3 + 0x18);
    uVar9 = 0xffffffff;
    lVar10 = 3;
    goto LAB_00104168;
  }
  plVar11 = param_2;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p 0x%p | 0x%p %d %d\n","ais_conn_import",0x2b7,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_conn_import",param_1,param_2,
          *param_2,param_3,param_4);
  puVar7 = (undefined8 *)(puVar3 + 0x18);
  uVar9 = 0xffffffff;
  lVar10 = 3;
  if (((param_1 != (int *)0x0) && (param_3 != 0)) && (*param_2 != 0)) {
    if (param_1[0x30] == 1) {
      puVar7 = (undefined8 *)(puVar3 + 0x18);
      uVar9 = 0xfffffff5;
      lVar10 = 3;
    }
    else {
      iVar4 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 3));
      if (iVar4 == 0) {
        if (*param_1 != 2) {
          uVar9 = 0xfffffffd;
          goto LAB_0010414c;
        }
        local_d0.iov_base = local_88;
        local_d0.iov_len = 8;
        local_c0.msg_control = local_88 + 1;
        local_c0.msg_iov = &local_d0;
        local_c0.msg_namelen = 0;
        local_c0._12_4_ = 0;
        local_c0.msg_name = (void *)0x0;
        local_c0.msg_iovlen = 1;
        local_c0.msg_controllen = 0x18;
        local_c0.msg_flags = 0;
        local_c0._52_4_ = 0;
        uVar14 = 0x18;
        uVar15 = 0x14;
        uVar9 = 0;
        ais_log(0xe,7,"%s:%d %s %s:%d %d %d %d %d\n","ais_conn_import",0x2dd,
                *(undefined8 *)(puVar3 + 0x38),"ais_conn_import",0x2db,
                (ulong)plVar11 & 0xffffffff00000000,8,0x18,0x14);
        sVar5 = recvmsg(param_1[0x32],&local_c0,0);
        if (((int)sVar5 == 8) && (param_1[0x30] == 0)) {
          uVar9 = 0xfffffffb;
          lVar10 = 3;
          if ((0xf < local_c0.msg_controllen) && (local_c0.msg_control != (ulong *)0x0)) {
            if ((((int)*(ulong *)((long)local_c0.msg_control + 8) == 1) &&
                (*(int *)((long)local_c0.msg_control + 0xc) == 1)) &&
               (*(ulong *)local_c0.msg_control == 0x14)) {
              uVar1 = (uint)*(ulong *)((long)local_c0.msg_control + 0x10);
              *param_2 = (long)(int)uVar1;
              uVar13 = (ulong)uVar1;
              uVar12 = local_88[0] & 0xffffffff;
              ais_log(0xe,7,"%s:%d %s %s:%d %d %d\n","ais_conn_import",0x2f6,
                      *(undefined8 *)(puVar3 + 0x38),"ais_conn_import",0x2f5,uVar12,uVar13,uVar14,
                      uVar15);
              if (uVar1 != 0) {
                lVar8 = (long)param_1[0xd];
                param_1[lVar8 * 0x10 + (long)param_1[lVar8 + 0xe] * 4 + 0x12] = (int)*param_2;
                param_1[lVar8 * 0x10 + (long)param_1[lVar8 + 0xe] * 4 + 0x13] = param_3;
                param_1[lVar8 + 0xe] = param_1[lVar8 + 0xe] + 1;
                iVar4 = param_1[(long)param_1[0xd] + 0xe];
                if (4 < iVar4) {
                  param_1[(long)param_1[0xd] + 0xe] = iVar4 + -1;
                  ais_log(0xe,3,"%s:%d %s %s:%d too many import\n","ais_conn_import",0x300,
                          *(undefined8 *)(puVar3 + 0x18),"ais_conn_import",0x300,uVar12,uVar13,
                          uVar14,uVar15);
                }
                uVar9 = 0;
                lVar10 = 6;
                goto LAB_00104150;
              }
              uVar9 = 0xfffffffa;
            }
            else {
              uVar9 = 0xfffffffb;
            }
            goto LAB_0010414c;
          }
        }
        else {
          uVar14 = *(undefined8 *)(puVar3 + 0x18);
          puVar6 = (undefined4 *)__errno();
          lVar10 = 3;
          ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d %d\n","ais_conn_import",0x2e2,uVar14,
                  "ais_conn_import",0x2e2,param_1,CONCAT44(uVar9,(int)sVar5),*puVar6,param_1[0x30]);
          uVar9 = 0xfffffffc;
        }
      }
      else {
        uVar9 = 0xfffffffe;
LAB_0010414c:
        lVar10 = 3;
      }
LAB_00104150:
      if (param_1[0x33] == 0) {
        pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
      }
      puVar7 = (undefined8 *)(puVar3 + lVar10 * 8);
    }
  }
  lVar8 = *param_2;
LAB_00104168:
  ais_log(0xe,lVar10,"%s:%d %s X %s 0x%p 0x%p | 0x%p %d %d %d\n","ais_conn_import",0x30e,*puVar7,
          "ais_conn_import",param_1,param_2,lVar8,param_3,param_4,uVar9);
  if (*(long *)(lVar2 + 0x28) != local_88[4]) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
}


// ==== FUNC ais_event_queue_event_2_idx @ 00104304 (fileoff-ish base 00100000)

bool ais_event_queue_event_2_idx(int param_1)

{
  return param_1 != 2 && param_1 != 4;
}


// ==== FUNC ais_event_queue_init @ 00104320 (fileoff-ish base 00100000)

int ais_event_queue_init(byte *param_1,int param_2,int param_3,undefined8 param_4)

{
  pthread_cond_t *__cond;
  long lVar1;
  undefined *puVar2;
  bool bVar3;
  int iVar4;
  long lVar5;
  byte *pbVar6;
  ulong uVar7;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  local_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  local_80 = 0;
  ais_log(0x10,5,"%s:%d %s E %s 0x%p %d %d %p\n","ais_event_queue_init",0x9e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_event_queue_init",param_1,
          param_2,param_3,param_4);
  lVar5 = 3;
  iVar4 = -1;
  if (((0 < param_3) && (param_1 != (byte *)0x0)) && (0xfffffff5 < param_2 - 0xbU)) {
    if ((*param_1 & 1) == 0) {
      uVar7 = 0;
      pbVar6 = param_1 + 0x38;
      local_80 = 0;
      uStack_78 = 0;
      uStack_88 = 0;
      param_1[0x88] = 0;
      param_1[0x89] = 0;
      param_1[0x8a] = 0;
      param_1[0x8b] = 0;
      param_1[0x8c] = 0;
      param_1[0x8d] = 0;
      param_1[0x8e] = 0;
      param_1[0x8f] = 0;
      param_1[0x80] = 0;
      param_1[0x81] = 0;
      param_1[0x82] = 0;
      param_1[0x83] = 0;
      param_1[0x84] = 0;
      param_1[0x85] = 0;
      param_1[0x86] = 0;
      param_1[0x87] = 0;
      param_1[0x98] = 0;
      param_1[0x99] = 0;
      param_1[0x9a] = 0;
      param_1[0x9b] = 0;
      param_1[0x9c] = 0;
      param_1[0x9d] = 0;
      param_1[0x9e] = 0;
      param_1[0x9f] = 0;
      param_1[0x90] = 0;
      param_1[0x91] = 0;
      param_1[0x92] = 0;
      param_1[0x93] = 0;
      param_1[0x94] = 0;
      param_1[0x95] = 0;
      param_1[0x96] = 0;
      param_1[0x97] = 0;
      param_1[0xd8] = 0;
      param_1[0xd9] = 0;
      param_1[0xda] = 0;
      param_1[0xdb] = 0;
      param_1[0xdc] = 0;
      param_1[0xdd] = 0;
      param_1[0xde] = 0;
      param_1[0xdf] = 0;
      param_1[0xd0] = 0;
      param_1[0xd1] = 0;
      param_1[0xd2] = 0;
      param_1[0xd3] = 0;
      param_1[0xd4] = 0;
      param_1[0xd5] = 0;
      param_1[0xd6] = 0;
      param_1[0xd7] = 0;
      param_1[0xe8] = 0;
      param_1[0xe9] = 0;
      param_1[0xea] = 0;
      param_1[0xeb] = 0;
      param_1[0xec] = 0;
      param_1[0xed] = 0;
      param_1[0xee] = 0;
      param_1[0xef] = 0;
      param_1[0xe0] = 0;
      param_1[0xe1] = 0;
      param_1[0xe2] = 0;
      param_1[0xe3] = 0;
      param_1[0xe4] = 0;
      param_1[0xe5] = 0;
      param_1[0xe6] = 0;
      param_1[0xe7] = 0;
      param_1[0xb8] = 0;
      param_1[0xb9] = 0;
      param_1[0xba] = 0;
      param_1[0xbb] = 0;
      param_1[0xbc] = 0;
      param_1[0xbd] = 0;
      param_1[0xbe] = 0;
      param_1[0xbf] = 0;
      param_1[0xb0] = 0;
      param_1[0xb1] = 0;
      param_1[0xb2] = 0;
      param_1[0xb3] = 0;
      param_1[0xb4] = 0;
      param_1[0xb5] = 0;
      param_1[0xb6] = 0;
      param_1[0xb7] = 0;
      param_1[200] = 0;
      param_1[0xc9] = 0;
      param_1[0xca] = 0;
      param_1[0xcb] = 0;
      param_1[0xcc] = 0;
      param_1[0xcd] = 0;
      param_1[0xce] = 0;
      param_1[0xcf] = 0;
      param_1[0xc0] = 0;
      param_1[0xc1] = 0;
      param_1[0xc2] = 0;
      param_1[0xc3] = 0;
      param_1[0xc4] = 0;
      param_1[0xc5] = 0;
      param_1[0xc6] = 0;
      param_1[199] = 0;
      param_1[0xa8] = 0;
      param_1[0xa9] = 0;
      param_1[0xaa] = 0;
      param_1[0xab] = 0;
      param_1[0xac] = 0;
      param_1[0xad] = 0;
      param_1[0xae] = 0;
      param_1[0xaf] = 0;
      param_1[0xa0] = 0;
      param_1[0xa1] = 0;
      param_1[0xa2] = 0;
      param_1[0xa3] = 0;
      param_1[0xa4] = 0;
      param_1[0xa5] = 0;
      param_1[0xa6] = 0;
      param_1[0xa7] = 0;
      param_1[0x68] = 0;
      param_1[0x69] = 0;
      param_1[0x6a] = 0;
      param_1[0x6b] = 0;
      param_1[0x6c] = 0;
      param_1[0x6d] = 0;
      param_1[0x6e] = 0;
      param_1[0x6f] = 0;
      param_1[0x60] = 0;
      param_1[0x61] = 0;
      param_1[0x62] = 0;
      param_1[99] = 0;
      param_1[100] = 0;
      param_1[0x65] = 0;
      param_1[0x66] = 0;
      param_1[0x67] = 0;
      param_1[0x78] = 0;
      param_1[0x79] = 0;
      param_1[0x7a] = 0;
      param_1[0x7b] = 0;
      param_1[0x7c] = 0;
      param_1[0x7d] = 0;
      param_1[0x7e] = 0;
      param_1[0x7f] = 0;
      param_1[0x70] = 0;
      param_1[0x71] = 0;
      param_1[0x72] = 0;
      param_1[0x73] = 0;
      param_1[0x74] = 0;
      param_1[0x75] = 0;
      param_1[0x76] = 0;
      param_1[0x77] = 0;
      param_1[0x48] = 0;
      param_1[0x49] = 0;
      param_1[0x4a] = 0;
      param_1[0x4b] = 0;
      param_1[0x4c] = 0;
      param_1[0x4d] = 0;
      param_1[0x4e] = 0;
      param_1[0x4f] = 0;
      param_1[0x40] = 0;
      param_1[0x41] = 0;
      param_1[0x42] = 0;
      param_1[0x43] = 0;
      param_1[0x44] = 0;
      param_1[0x45] = 0;
      param_1[0x46] = 0;
      param_1[0x47] = 0;
      param_1[0x58] = 0;
      param_1[0x59] = 0;
      param_1[0x5a] = 0;
      param_1[0x5b] = 0;
      param_1[0x5c] = 0;
      param_1[0x5d] = 0;
      param_1[0x5e] = 0;
      param_1[0x5f] = 0;
      param_1[0x50] = 0;
      param_1[0x51] = 0;
      param_1[0x52] = 0;
      param_1[0x53] = 0;
      param_1[0x54] = 0;
      param_1[0x55] = 0;
      param_1[0x56] = 0;
      param_1[0x57] = 0;
      param_1[0x28] = 0;
      param_1[0x29] = 0;
      param_1[0x2a] = 0;
      param_1[0x2b] = 0;
      param_1[0x2c] = 0;
      param_1[0x2d] = 0;
      param_1[0x2e] = 0;
      param_1[0x2f] = 0;
      param_1[0x20] = 0;
      param_1[0x21] = 0;
      param_1[0x22] = 0;
      param_1[0x23] = 0;
      param_1[0x24] = 0;
      param_1[0x25] = 0;
      param_1[0x26] = 0;
      param_1[0x27] = 0;
      param_1[0x38] = 0;
      param_1[0x39] = 0;
      param_1[0x3a] = 0;
      param_1[0x3b] = 0;
      param_1[0x3c] = 0;
      param_1[0x3d] = 0;
      param_1[0x3e] = 0;
      param_1[0x3f] = 0;
      param_1[0x30] = 0;
      param_1[0x31] = 0;
      param_1[0x32] = 0;
      param_1[0x33] = 0;
      param_1[0x34] = 0;
      param_1[0x35] = 0;
      param_1[0x36] = 0;
      param_1[0x37] = 0;
      param_1[8] = 0;
      param_1[9] = 0;
      param_1[10] = 0;
      param_1[0xb] = 0;
      param_1[0xc] = 0;
      param_1[0xd] = 0;
      param_1[0xe] = 0;
      param_1[0xf] = 0;
      param_1[0] = 0;
      param_1[1] = 0;
      param_1[2] = 0;
      param_1[3] = 0;
      param_1[4] = 0;
      param_1[5] = 0;
      param_1[6] = 0;
      param_1[7] = 0;
      param_1[0x18] = 0;
      param_1[0x19] = 0;
      param_1[0x1a] = 0;
      param_1[0x1b] = 0;
      param_1[0x1c] = 0;
      param_1[0x1d] = 0;
      param_1[0x1e] = 0;
      param_1[0x1f] = 0;
      param_1[0x10] = 0;
      param_1[0x11] = 0;
      param_1[0x12] = 0;
      param_1[0x13] = 0;
      param_1[0x14] = 0;
      param_1[0x15] = 0;
      param_1[0x16] = 0;
      param_1[0x17] = 0;
      *(int *)(param_1 + 0x88) = param_2;
      *(undefined8 *)(param_1 + 0x90) = param_4;
      local_90 = CONCAT44(0xc,param_3);
      do {
        iVar4 = CameraQueueCreate(pbVar6,&local_90);
        if (iVar4 != 0) {
          iVar4 = -2;
          goto LAB_00104454;
        }
        uVar7 = uVar7 + 1;
        pbVar6 = pbVar6 + 8;
      } while ((long)uVar7 < (long)*(int *)(param_1 + 0x88));
      iVar4 = pthread_condattr_init((pthread_condattr_t *)&local_70);
      if (iVar4 == 0) {
        iVar4 = pthread_condattr_setclock((pthread_condattr_t *)&local_70,1);
        if (iVar4 == 0) {
          __cond = (pthread_cond_t *)(param_1 + 4);
          iVar4 = pthread_cond_init(__cond,(pthread_condattr_t *)&local_70);
          if (iVar4 == 0) {
            iVar4 = pthread_cond_init((pthread_cond_t *)(param_1 + 0xc0),
                                      (pthread_condattr_t *)&local_70);
            if (iVar4 == 0) {
              iVar4 = pthread_mutex_init((pthread_mutex_t *)(param_1 + 0x98),
                                         (pthread_mutexattr_t *)0x0);
              if (iVar4 == 0) {
                iVar4 = 0;
              }
              else {
                pthread_cond_destroy(__cond);
                pthread_cond_destroy((pthread_cond_t *)(param_1 + 0xc0));
                iVar4 = -4;
              }
              *param_1 = 1;
            }
            else {
              pthread_cond_destroy(__cond);
              iVar4 = -3;
            }
          }
          else {
            iVar4 = -7;
          }
        }
        else {
          iVar4 = -6;
        }
      }
      else {
        iVar4 = -5;
      }
LAB_00104454:
      if ((iVar4 != 0) && (0 < (int)uVar7)) {
        uVar7 = uVar7 & 0xffffffff;
        do {
          CameraQueueDestroy(*(undefined8 *)(param_1 + uVar7 * 8 + 0x30));
          bVar3 = uVar7 != 0;
          uVar7 = uVar7 - 1;
        } while (bVar3 && uVar7 != 0);
      }
      if (iVar4 != 0) {
        lVar5 = 3;
        goto LAB_0010448c;
      }
    }
    iVar4 = 0;
    lVar5 = 5;
  }
LAB_0010448c:
  ais_log(0x10,lVar5,"%s:%d %s X %s 0x%p %d %d %p %d\n","ais_event_queue_init",0xfc,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_event_queue_init",param_1,param_2,param_3,param_4
          ,iVar4);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


// ==== FUNC ais_event_queue_deinit @ 00104590 (fileoff-ish base 00100000)

int ais_event_queue_deinit(byte *param_1)

{
  pthread_mutex_t *__mutex;
  long lVar1;
  undefined *puVar2;
  int iVar3;
  int iVar4;
  long lVar5;
  timespec local_78;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(0x10,5,"%s:%d %s E %s 0x%p\n","ais_event_queue_deinit",0x10d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_event_queue_deinit",param_1);
  if (param_1 == (byte *)0x0) {
    lVar5 = 3;
    iVar3 = -1;
  }
  else {
    if ((*param_1 & 1) != 0) {
      if (*(int *)(param_1 + 0x88) < 1) {
        iVar3 = 0;
      }
      else {
        lVar5 = 0;
        do {
          iVar3 = CameraQueueDestroy(*(undefined8 *)(param_1 + lVar5 * 8 + 0x38));
          lVar5 = lVar5 + 1;
        } while (lVar5 < *(int *)(param_1 + 0x88));
      }
      __mutex = (pthread_mutex_t *)(param_1 + 0x98);
      *param_1 = 0;
      do {
        if ((param_1[1] & 1) == 0) break;
        local_78.tv_sec = 0;
        local_78.tv_nsec = 0;
        pthread_mutex_lock(__mutex);
        clock_gettime(0,&local_78);
        lVar5 = local_78.tv_nsec + 200000000;
        if (799999999 < local_78.tv_nsec) {
          local_78.tv_sec = local_78.tv_sec + 1;
          lVar5 = local_78.tv_nsec + -800000000;
        }
        local_78.tv_nsec = lVar5;
        iVar4 = pthread_cond_timedwait((pthread_cond_t *)(param_1 + 4),__mutex,&local_78);
        pthread_mutex_unlock(__mutex);
      } while (iVar4 != 0x6e);
      pthread_mutex_destroy(__mutex);
      pthread_cond_destroy((pthread_cond_t *)(param_1 + 0xc0));
      pthread_cond_destroy((pthread_cond_t *)(param_1 + 4));
      if (iVar3 != 0) {
        lVar5 = 3;
        goto LAB_0010470c;
      }
    }
    iVar3 = 0;
    lVar5 = 5;
  }
LAB_0010470c:
  ais_log(0x10,lVar5,"%s:%d %s X %s 0x%p %d\n","ais_event_queue_deinit",0x13d,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_event_queue_deinit",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_event_queue_enqueue @ 00104774 (fileoff-ish base 00100000)

int ais_event_queue_enqueue(byte *param_1,undefined4 *param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 uVar4;
  long lVar5;
  byte *pbVar6;
  char local_5c [4];
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  ais_log(0x10,6,"%s:%d %s E %s 0x%p 0x%p\n","ais_event_queue_enqueue",0x17a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_event_queue_enqueue",param_1,
          param_2);
  lVar5 = 3;
  iVar3 = -1;
  if ((param_1 != (byte *)0x0) && (param_2 != (undefined4 *)0x0)) {
    if ((*param_1 & 1) == 0) {
      lVar5 = 3;
      iVar3 = -2;
    }
    else {
      param_1[1] = 1;
      iVar3 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 0x98));
      if (iVar3 == 0) {
        local_5c[0] = '\0';
        ais_log(0x10,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_event_queue_push",0x40,
                *(undefined8 *)(puVar2 + 0x38),"ais_event_queue_push",param_1,param_2);
        lVar5 = 0;
        if (*(code **)(param_1 + 0x90) != (code *)0x0) {
          iVar3 = (**(code **)(param_1 + 0x90))(*param_2);
          if (*(int *)(param_1 + 0x88) <= iVar3) {
            iVar3 = 0;
          }
          lVar5 = (long)iVar3;
        }
        pbVar6 = param_1 + lVar5 * 8 + 0x38;
        iVar3 = CameraQueueIsFull(*(undefined8 *)pbVar6,local_5c);
        if (iVar3 == 0) {
          if (local_5c[0] != '\0') {
            CameraQueueDropHead(*(undefined8 *)pbVar6);
          }
          param_2[2] = *(undefined4 *)(param_1 + 0x8c);
          CameraQueueEnqueue(*(undefined8 *)pbVar6,param_2);
          uVar4 = *(undefined8 *)(puVar2 + 0x38);
          *(int *)(param_1 + 0x8c) = *(int *)(param_1 + 0x8c) + 1;
          ais_log(0x10,7,"%s:%d %s x %s 0x%p 0x%p %d\n","ais_event_queue_push",0x67,uVar4,
                  "ais_event_queue_push",param_1,param_2,0);
          pthread_cond_signal((pthread_cond_t *)(param_1 + 0xc0));
          lVar5 = 6;
        }
        else {
          lVar5 = 3;
          ais_log(0x10,3,"%s:%d %s x %s 0x%p 0x%p %d\n","ais_event_queue_push",0x67,
                  *(undefined8 *)(puVar2 + 0x18),"ais_event_queue_push",param_1,param_2,0xffffffff);
        }
        pthread_cond_signal((pthread_cond_t *)(param_1 + 4));
        pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 0x98));
        iVar3 = -(uint)(iVar3 != 0);
        param_1[1] = 0;
      }
      else {
        lVar5 = 3;
        iVar3 = -3;
        param_1[1] = 0;
      }
    }
  }
  ais_log(0x10,lVar5,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_event_queue_enqueue",0x1a1,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_event_queue_enqueue",param_1,param_2,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_event_queue_dequeue @ 001049d8 (fileoff-ish base 00100000)

undefined4 ais_event_queue_dequeue(byte *param_1,long param_2,uint param_3)

{
  pthread_mutex_t *__mutex;
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined4 uVar4;
  timespec local_68;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68.tv_sec = 0;
  local_68.tv_nsec = 0;
  ais_log(0x10,6,"%s:%d %s E %s 0x%p 0x%p %d\n","ais_event_queue_dequeue",0x1b5,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x30),"ais_event_queue_dequeue",param_1,
          param_2,param_3);
  uVar4 = 0xffffffff;
  if ((param_1 != (byte *)0x0) && (param_2 != 0)) {
    if ((*param_1 & 1) == 0) {
      uVar4 = 0xfffffffe;
    }
    else {
      __mutex = (pthread_mutex_t *)(param_1 + 0x98);
      iVar3 = pthread_mutex_lock(__mutex);
      if (iVar3 == 0) {
        iVar3 = ais_event_queue_pop(param_1,param_2);
        if (iVar3 == 0) {
          pthread_mutex_unlock(__mutex);
          uVar4 = 0;
        }
        else {
          local_68.tv_sec = 0;
          local_68.tv_nsec = 0;
          clock_gettime(1,&local_68);
          local_68.tv_sec = local_68.tv_sec + (ulong)param_3 / 1000;
          local_68.tv_nsec = local_68.tv_nsec + (ulong)((param_3 % 1000) * 1000000);
          if (999999999 < local_68.tv_nsec) {
            local_68.tv_sec = local_68.tv_sec + 1;
            local_68.tv_nsec = local_68.tv_nsec + -1000000000;
          }
          iVar3 = pthread_cond_timedwait((pthread_cond_t *)(param_1 + 0xc0),__mutex,&local_68);
          if (iVar3 == 0) {
            uVar4 = ais_event_queue_pop(param_1,param_2);
          }
          else {
            uVar4 = 0xfffffffc;
          }
          pthread_mutex_unlock(__mutex);
        }
      }
      else {
        uVar4 = 0xfffffffd;
      }
    }
  }
  ais_log(0x10,6,"%s:%d %s X %s 0x%p 0x%p %d %d\n","ais_event_queue_dequeue",0x1ec,
          *(undefined8 *)(puVar2 + 0x30),"ais_event_queue_dequeue",param_1,param_2,param_3,uVar4);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


// ==== FUNC ais_event_queue_pop @ 00104bb0 (fileoff-ish base 00100000)

undefined4 ais_event_queue_pop(long param_1,undefined8 param_2)

{
  undefined *puVar1;
  int iVar2;
  undefined4 uVar3;
  long lVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0x10,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_event_queue_pop",0x79,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x38),"ais_event_queue_pop",param_1,param_2
         );
  if (0 < *(int *)(param_1 + 0x88)) {
    lVar4 = 0;
    do {
      iVar2 = CameraQueueDequeue(*(undefined8 *)(param_1 + 0x38 + lVar4 * 8),param_2);
      if (iVar2 == 0) {
        uVar3 = 0;
        lVar4 = 7;
        goto LAB_00104c54;
      }
      lVar4 = lVar4 + 1;
    } while (lVar4 < *(int *)(param_1 + 0x88));
  }
  uVar3 = 0xffffffff;
  lVar4 = 6;
LAB_00104c54:
  ais_log(0x10,lVar4,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_event_queue_pop",0x86,
          *(undefined8 *)(puVar1 + lVar4 * 8),"ais_event_queue_pop",param_1,param_2,uVar3);
  return uVar3;
}


// ==== FUNC main @ 00104ca4 (fileoff-ish base 00100000)

int main(undefined8 param_1,undefined8 *param_2)

{
  long lVar1;
  undefined8 uVar2;
  undefined *puVar3;
  bool bVar4;
  int iVar5;
  int iVar6;
  char *pcVar7;
  size_t __maxlen;
  size_t __maxlen_00;
  size_t __maxlen_01;
  uint uVar8;
  undefined4 uVar9;
  uint uVar10;
  undefined8 *puVar11;
  char *pcVar12;
  long lVar13;
  long *plVar14;
  uint uVar15;
  ulong uVar16;
  undefined8 in_stack_fffffffffffffd80;
  long lVar17;
  undefined4 uVar20;
  undefined8 uVar18;
  int *piVar19;
  code *local_218;
  int local_210;
  int iStack_20c;
  undefined4 uStack_208;
  undefined4 uStack_204;
  undefined8 uStack_200;
  undefined8 local_1f8;
  int local_1ec;
  undefined8 local_1e8;
  undefined8 local_1e0;
  undefined8 uStack_1d8;
  undefined8 local_1d0;
  undefined8 uStack_1c8;
  undefined8 uStack_1c0;
  undefined8 uStack_1b8;
  undefined8 local_1b0;
  undefined8 uStack_1a8;
  undefined8 uStack_1a0;
  undefined8 uStack_198;
  undefined8 local_190;
  undefined8 uStack_188;
  undefined8 uStack_180;
  undefined8 uStack_178;
  undefined8 local_170;
  undefined8 uStack_168;
  undefined8 uStack_160;
  undefined8 uStack_158;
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
  undefined8 local_100;
  undefined8 uStack_f8;
  undefined8 uStack_f0;
  undefined8 uStack_e8;
  undefined8 local_e0;
  undefined8 uStack_d8;
  undefined8 uStack_d0;
  undefined4 uStack_c8;
  undefined4 local_c4;
  undefined4 uStack_c0;
  undefined8 uStack_bc;
  int local_b0;
  int iStack_ac;
  undefined4 uStack_a8;
  undefined4 uStack_a4;
  int local_a0;
  int local_9c;
  int iStack_98;
  undefined4 local_94;
  ulong local_88;
  
  uVar8 = (uint)((ulong)in_stack_fffffffffffffd80 >> 0x20);
  lVar1 = tpidr_el0;
  local_88 = *(ulong *)(lVar1 + 0x28);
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
  uStack_160 = 0;
  uStack_188 = 0;
  local_190 = 0;
  uStack_178 = 0;
  uStack_180 = 0;
  uStack_1a8 = 0;
  local_1b0 = 0;
  uStack_198 = 0;
  uStack_1a0 = 0;
  uStack_1c8 = 0;
  local_1d0 = 0;
  uStack_1b8 = 0;
  uStack_1c0 = 0;
  uStack_1d8 = 0;
  local_1e0 = 0;
  local_218 = ais_server_exit;
  iVar5 = fibo_sleep_mgr_init(&local_218);
  puVar3 = PTR_AIS_LOG_LVL_STR_00109288;
  if (iVar5 == 0) {
    pcVar12 = (char *)*param_2;
    if ((pcVar12 != (char *)0x0) && (pcVar7 = strrchr(pcVar12,0x2f), pcVar7 != (char *)0x0)) {
      pcVar12 = pcVar7 + 1;
    }
    ais_log_init(0,pcVar12);
    ais_log_kpi(0);
    lVar13 = 5;
    ais_log(0xb,5,"%s:%d %s AIS SERVER START %x\n",&DAT_00101f2b,0x8b1,
            *(undefined8 *)(puVar3 + 0x28),0x400);
    ais_log(0xb,5,"%s:%d %s E %s 0x%p\n","ais_server_singleton_acquire",0x187,
            *(undefined8 *)(puVar3 + 0x28),"ais_server_singleton_acquire",pcVar12);
    lVar17 = (ulong)uVar8 << 0x20;
    ais_log(0xb,5,"%s:%d %s X %s 0x%p %d\n","ais_server_singleton_acquire",0x1a6,
            *(undefined8 *)(puVar3 + 0x28),"ais_server_singleton_acquire",pcVar12,lVar17);
    uVar20 = (undefined4)((ulong)lVar17 >> 0x20);
    ais_server_init_client_ctxt(&DAT_0010a4c0);
    ais_server_init_client_ctxt(&DAT_0010a8a8);
    ais_server_init_client_ctxt(&DAT_0010ac90);
    ais_server_init_client_ctxt(&DAT_0010b078);
    ais_server_init_client_ctxt(&DAT_0010b460);
    ais_server_init_client_ctxt(&DAT_0010b848);
    ais_server_init_client_ctxt(&DAT_0010bc30);
    ais_server_init_client_ctxt(&DAT_0010c018);
    ais_server_init_client_ctxt(&DAT_0010c400);
    ais_server_init_client_ctxt(&DAT_0010c7e8);
    ais_server_init_client_ctxt(&DAT_0010cbd0);
    ais_server_init_client_ctxt(&DAT_0010cfb8);
    ais_server_init_client_ctxt(&DAT_0010d3a0);
    ais_server_init_client_ctxt(&DAT_0010d788);
    ais_server_init_client_ctxt(&DAT_0010db70);
    ais_server_init_client_ctxt(&DAT_0010df58);
    ais_server_init_client_ctxt(&DAT_0010e340);
    ais_server_init_client_ctxt(&DAT_0010e728);
    ais_server_init_client_ctxt(&DAT_0010eb10);
    ais_server_init_client_ctxt(&DAT_0010eef8);
    ais_server_init_client_ctxt(&DAT_0010f2e0);
    ais_server_init_client_ctxt(&DAT_0010f6c8);
    ais_server_init_client_ctxt(&DAT_0010fab0);
    ais_server_init_client_ctxt(&DAT_0010fe98);
    ais_server_init_client_ctxt(&DAT_00110280);
    ais_server_init_client_ctxt(&DAT_00110668);
    ais_server_init_client_ctxt(&DAT_00110a50);
    ais_server_init_client_ctxt(&DAT_00110e38);
    ais_server_init_client_ctxt(&DAT_00111220);
    ais_server_init_client_ctxt(&DAT_00111608);
    ais_server_init_client_ctxt(&DAT_001119f0);
    ais_server_init_client_ctxt(&DAT_00111dd8);
    ais_conn_init(&DAT_001121c0);
    ais_conn_init(&local_1e0);
    local_b0 = 0;
    iStack_ac = 0;
    local_210 = 0;
    iStack_20c = 0;
    uStack_108 = 0;
    local_110 = 0;
    uStack_f8 = 0;
    local_100 = 0;
    sigfillset((sigset_t *)&local_b0);
    sigdelset((sigset_t *)&local_b0,0x11);
    sigdelset((sigset_t *)&local_b0,0x1d);
    sigdelset((sigset_t *)&local_b0,0x17);
    sigdelset((sigset_t *)&local_b0,0x1c);
    sigdelset((sigset_t *)&local_b0,0x13);
    sigdelset((sigset_t *)&local_b0,0x14);
    sigdelset((sigset_t *)&local_b0,0x15);
    sigdelset((sigset_t *)&local_b0,0x16);
    sigdelset((sigset_t *)&local_b0,0x12);
    pthread_sigmask(0,(__sigset_t *)&local_b0,(__sigset_t *)0x0);
    pcVar12 = "%s:%d %s E %s \n";
    ais_log(0xb,5,"%s:%d %s E %s \n","ais_server_register_signal_handler",0x148,
            *(undefined8 *)(puVar3 + 0x28),"ais_server_register_signal_handler");
    snprintf((char *)&local_110,__maxlen,pcVar12,"ais_server_signal_thread");
    iVar5 = CameraCreateThread(1,0,ais_server_signal_thread,0,0,&local_110,&local_210);
    if (iVar5 != 0) {
      lVar13 = 3;
      ais_log(0xb,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_server_register_signal_handler",
              0x156,*(undefined8 *)(puVar3 + 0x18),iVar5);
    }
    ais_log(0xb,lVar13,"%s:%d %s X %s %d\n","ais_server_register_signal_handler",0x15a,
            *(undefined8 *)(puVar3 + lVar13 * 8),"ais_server_register_signal_handler",iVar5);
    iVar5 = ais_initialize(0);
    if (iVar5 == 0) {
      pcVar12 = "%s:%d %s E %s\n";
      uStack_108 = 0;
      local_110 = 0;
      uStack_f8 = 0;
      local_100 = 0;
      local_b0 = 0;
      iStack_ac = 0;
      ais_log(0xb,7,"%s:%d %s E %s\n","ais_server_create_health_thread",0x515,
              *(undefined8 *)(puVar3 + 0x38),"ais_server_create_health_thread");
      snprintf((char *)&local_110,__maxlen_00,pcVar12,"srv_health");
      iVar5 = CameraCreateThread(1,0,ais_server_health_thread,0,0,&local_110,&local_b0);
      if (iVar5 == 0) {
        ais_log(0xb,7,"%s:%d %s X %s %d\n","ais_server_create_health_thread",0x525,
                *(undefined8 *)(puVar3 + 0x38),"ais_server_create_health_thread",0);
        ais_log_kpi(1);
        uVar18 = CONCAT44(uVar20,0x1418);
        ais_log(0xb,5,"%s:%d %s %s:%d %d %d %d %d %d %d %d %d %d %d %d %d\n",&DAT_00101f2b,0x8ea,
                *(undefined8 *)(puVar3 + 0x28),&DAT_00101f2b,0x8de,uVar18,0x18,0x10,0x98,0x98,0x168,
                0x10,0x10,0x10,0x10,0x48,0x18);
        iVar5 = ais_conn_open(&DAT_001121c0,0,0x20);
        uVar2 = DAT_00102438;
        if (iVar5 == 0) {
          while (DAT_00112290 == 0) {
            iVar5 = ais_conn_accept(&DAT_001121c0,&local_1e0,0);
            if (iVar5 != 0) goto LAB_00105298;
            uStack_bc = 0;
            uStack_c0 = 0;
            uStack_d8 = 0;
            local_e0 = 0;
            uStack_c8 = 0;
            local_c4 = 0;
            uStack_d0 = 0;
            uStack_f8 = 0;
            local_100 = 0;
            uStack_e8 = 0;
            uStack_f0 = 0;
            uStack_108 = 0;
            local_110 = 0;
            property_get("sys.acc.state",&local_110,&DAT_0010228e);
            lVar13 = __strlen_chk(&local_110,0x5c);
            uVar20 = (undefined4)((ulong)uVar18 >> 0x20);
            if ((lVar13 != 0) && ((short)local_110 == 0x31)) {
              ais_log(0xb,5,"%s:%d %s ACC is ON.\n","ais_server_acc_on",0xe0,
                      *(undefined8 *)(puVar3 + 0x28));
              uStack_208 = 0;
              uStack_204 = 0;
              uStack_200 = 0;
              local_1f8 = 0;
              ais_log(0xb,5,"%s:%d %s E %s 0x%p\n","ais_server_create",0x59f,
                      *(undefined8 *)(puVar3 + 0x28),"ais_server_create",&local_1e0);
              ais_log(0xb,7,"%s:%d %s E %s\n","ais_server_alloc_client_ctxt",0x226,
                      *(undefined8 *)(puVar3 + 0x38),"ais_server_alloc_client_ctxt");
              pthread_mutex_lock((pthread_mutex_t *)&DAT_00112294);
              uVar16 = 0;
              plVar14 = &DAT_0010a4c0;
              do {
                if (*plVar14 == 0) {
                  ais_server_init_client_ctxt(plVar14);
                  lVar13 = 7;
                  *plVar14 = -1;
                  goto LAB_00105488;
                }
                uVar16 = uVar16 + 1;
                plVar14 = plVar14 + 0x7d;
              } while (uVar16 != 0x20);
              lVar13 = 4;
              uVar16 = 0xffffffff;
LAB_00105488:
              pthread_mutex_unlock((pthread_mutex_t *)&DAT_00112294);
              ais_log(0xb,lVar13,"%s:%d %s X %s %d\n","ais_server_alloc_client_ctxt",0x23a,
                      *(undefined8 *)(puVar3 + lVar13 * 8),"ais_server_alloc_client_ctxt",
                      uVar16 & 0xffffffff);
              uVar15 = (uint)uVar16;
              bVar4 = (int)uVar15 < 0;
              local_210 = uVar15 * 3 + 3;
              uVar8 = 3;
              if (bVar4) {
                local_210 = -1;
              }
              iStack_20c = 0;
              if (!bVar4) {
                iStack_20c = 3;
              }
              puVar11 = &DAT_0010a4c0 + (long)(int)uVar15 * 0x7d;
              if (bVar4) {
                puVar11 = (undefined8 *)0x0;
              }
              uVar10 = uVar15;
              ais_log(0xb,6,"%s:%d %s %s:%d %d %d %d\n","ais_server_create",0x5ae,
                      *(undefined8 *)(puVar3 + 0x30),"ais_server_create",0x5ae,
                      CONCAT44(uVar20,local_210),iStack_20c,uVar15);
              piVar19 = &local_210;
              uStack_a8 = 0;
              uStack_a4 = 0;
              local_b0 = 0;
              iStack_ac = 0;
              iStack_98 = 0;
              local_94 = 0;
              local_a0 = 0;
              local_9c = 0;
              ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_exchange",0x538,
                      *(undefined8 *)(puVar3 + 0x38),"ais_server_exchange",&local_1e0,piVar19);
              uVar20 = (undefined4)((ulong)piVar19 >> 0x20);
              local_1ec = 0x20;
              iVar6 = ais_conn_recv(&local_1e0,&local_b0,&local_1ec,0xfa);
              iVar5 = -1;
              if ((iVar6 == 0) && (local_1ec != 0)) {
                if (iStack_20c < iStack_ac) {
                  iStack_ac = iStack_20c;
                }
                local_9c = (int)uVar2;
                iStack_98 = (int)((ulong)uVar2 >> 0x20);
                local_b0 = local_210;
                if ((local_a0 == 0x400) ||
                   (ais_log(0xb,4,"%s:%d %s API version mismatch between Client and Server\n",
                            "ais_server_exchange",0x54d,*(undefined8 *)(puVar3 + 0x20)),
                   local_a0 == 0x400)) {
                  ais_log(0xb,4,
                          "%s:%d %s API version of Client is compatible with version of Server\n",
                          "ais_server_exchange",0x557,*(undefined8 *)(puVar3 + 0x20));
                }
                else {
                  ais_log(0xb,3,"%s:%d %s API version of Client is unsupported by Server\n",
                          "ais_server_exchange",0x552,*(undefined8 *)(puVar3 + 0x18));
                  iStack_98 = 4;
                }
                if (local_9c == 0x400) {
                  pcVar12 = "%s:%d %s API version of APP is compatible with version of Server\n";
                  ais_log(0xb,4,"%s:%d %s API version of APP is compatible with version of Server\n"
                          ,"ais_server_exchange",0x562,*(undefined8 *)(puVar3 + 0x20));
                  if (((int)uVar15 < 0) || (iStack_98 != 0)) goto LAB_00105754;
                  iStack_20c = iStack_ac;
                  uStack_208 = uStack_a8;
                  uStack_204 = uStack_a4;
                  local_1f8 = CONCAT44(local_94,(undefined4)local_1f8);
                  local_1e8 = 0;
                  puVar11[2] = CONCAT44(uStack_a4,uStack_a8);
                  puVar11[1] = CONCAT44(iStack_ac,local_210);
                  puVar11[4] = local_1f8;
                  puVar11[3] = uStack_200;
                  uStack_108 = 0;
                  local_110 = 0;
                  uStack_f8 = 0;
                  local_100 = 0;
                  snprintf((char *)&local_110,__maxlen_01,pcVar12,"srv_cr_conn_%d",
                           (ulong)(*(int *)(puVar11 + 1) + 1));
                  iVar5 = CameraCreateThread(1,0,ais_server_create_conns_thread,puVar11,0x4000,
                                             &local_110,&local_1e8);
                  uVar8 = 7;
                  if (iVar5 != 0) {
                    uVar8 = 3;
                  }
                  ais_log(0xb,(ulong)uVar8,"%s:%d %s X %s 0x%p %d\n","ais_server_create_conns",0x2ae
                          ,*(undefined8 *)(puVar3 + (ulong)uVar8 * 8),"ais_server_create_conns",
                          puVar11,CONCAT44(uVar20,iVar5));
                  if (iVar5 == 0) {
                    *(byte *)((long)puVar11 + 0x3e5) = local_1f8._4_1_ & 1;
                  }
                  else {
                    iStack_98 = 1;
                  }
                }
                else {
                  ais_log(0xb,3,"%s:%d %s API version of APP is unsupported by Server\n",
                          "ais_server_exchange",0x55d,*(undefined8 *)(puVar3 + 0x18));
LAB_00105754:
                  iStack_98 = 0x2f;
                }
                iVar5 = ais_conn_send(&local_1e0,&local_b0,0x20);
                if (iVar5 == 0) {
                  uVar8 = 7;
                  if (iStack_98 != 0) {
                    uVar8 = 3;
                  }
                  iVar5 = 0;
                  if (iStack_98 != 0) {
                    iVar5 = -3;
                  }
                }
                else {
                  iVar5 = -2;
                  uVar8 = 3;
                }
              }
              piVar19 = &local_210;
              iVar6 = iVar5;
              ais_log(0xb,uVar8,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_server_exchange",0x58d,
                      *(undefined8 *)(puVar3 + (ulong)uVar8 * 8),"ais_server_exchange",&local_1e0,
                      piVar19,iVar5,uVar10);
              if (iVar5 == 0) {
                uVar8 = (int)uVar15 >> 0x1f & 0xfffffffe;
LAB_00105304:
                uVar10 = 5;
                if ((int)uVar15 < 0) {
                  uVar10 = 3;
                }
                uVar16 = (ulong)uVar10;
              }
              else {
                if ((int)uVar15 < 0) {
                  uVar8 = 0xffffffff;
                  goto LAB_00105304;
                }
                ais_log(0xb,7,"%s:%d %s E %s %d\n","ais_server_free_client_ctxt",0x248,
                        *(undefined8 *)(puVar3 + 0x38),"ais_server_free_client_ctxt",
                        uVar16 & 0xffffffff,piVar19,iVar6);
                uVar20 = (undefined4)((ulong)piVar19 >> 0x20);
                if (uVar15 < 0x20) {
                  pthread_mutex_lock((pthread_mutex_t *)&DAT_00112294);
                  (&DAT_0010a4c0)[(long)(int)uVar15 * 0x7d] = 0;
                  pthread_mutex_unlock((pthread_mutex_t *)&DAT_00112294);
                  uVar9 = 0;
                  lVar13 = 7;
                }
                else {
                  uVar9 = 0xffffffff;
                  lVar13 = 3;
                }
                piVar19 = (int *)CONCAT44(uVar20,uVar9);
                ais_log(0xb,lVar13,"%s:%d %s X %s %d %d\n","ais_server_free_client_ctxt",0x259,
                        *(undefined8 *)(puVar3 + lVar13 * 8),"ais_server_free_client_ctxt",
                        uVar16 & 0xffffffff,piVar19,iVar6);
                uVar16 = 3;
                uVar8 = 0xffffffff;
              }
              uVar18 = CONCAT44((int)((ulong)piVar19 >> 0x20),uVar8);
              ais_log(0xb,uVar16,"%s:%d %s X %s 0x%p %d\n","ais_server_create",0x5cb,
                      *(undefined8 *)(puVar3 + uVar16 * 8),"ais_server_create",&local_1e0,uVar18,
                      iVar6);
              ais_conn_close(&local_1e0);
            }
          }
          iVar5 = 0;
LAB_00105298:
          if (DAT_00112290 == 0) {
            ais_log(0xb,3,"%s:%d %s sg_abort = %d\n",&DAT_00101f2b,0x902,
                    *(undefined8 *)(puVar3 + 0x18),0);
            ais_conn_close(&DAT_001121c0);
          }
          else {
            ais_log(0xb,3,"%s:%d %s sg_abort = %d\n",&DAT_00101f2b,0x906,
                    *(undefined8 *)(puVar3 + 0x18),DAT_00112290);
          }
        }
        else {
          iVar5 = -4;
        }
        ais_uninitialize();
        ais_log(0xb,0,"%s:%d %s finish ais_uninitialize\n",&DAT_00101f2b,0x90b,*(undefined8 *)puVar3
               );
      }
      else {
        ais_log(0xb,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_server_create_health_thread",
                0x521,*(undefined8 *)(puVar3 + 0x18),iVar5);
        ais_log(0xb,3,"%s:%d %s X %s %d\n","ais_server_create_health_thread",0x525,
                *(undefined8 *)(puVar3 + 0x18),"ais_server_create_health_thread",iVar5);
        iVar5 = -3;
      }
    }
    else {
      iVar5 = -2;
    }
    ais_log(0xb,5,"%s:%d %s E %s\n","ais_server_singleton_release",0x1b5,
            *(undefined8 *)(puVar3 + 0x28),"ais_server_singleton_release");
    ais_log(0xb,5,"%s:%d %s X %s %d\n","ais_server_singleton_release",0x1cf,
            *(undefined8 *)(puVar3 + 0x28),"ais_server_singleton_release",0);
    ais_log(0xb,0,"%s:%d %s AIS SERVER EXIT %d\n",&DAT_00101f2b,0x917,*(undefined8 *)puVar3,iVar5);
    ais_log_uninit();
    fibo_sleep_mgr_deinit();
  }
  else {
    ais_log(0xb,3,"%s:%d %s fibo_sleep_mgr_init failed, rc = 0x%08x, please contact FIBOCOM.\n",
            &DAT_00101f2b,0x89c,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x18),iVar5);
  }
  if (*(ulong *)(lVar1 + 0x28) != local_88) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar5;
}


// ==== FUNC ais_server_exit @ 001059c0 (fileoff-ish base 00100000)

undefined8 ais_server_exit(void)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xb,5,"%s:%d %s E %s\n","ais_server_exit",0xf0,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_server_exit");
  DAT_00112290 = 1;
  ais_server_destroy(0,0);
  ais_server_destroy(1,0);
  ais_server_destroy(2,0);
  ais_server_destroy(3,0);
  ais_server_destroy(4,0);
  ais_server_destroy(5,0);
  ais_server_destroy(6,0);
  ais_server_destroy(7,0);
  ais_server_destroy(8,0);
  ais_server_destroy(9,0);
  ais_server_destroy(10,0);
  ais_server_destroy(0xb,0);
  ais_server_destroy(0xc,0);
  ais_server_destroy(0xd,0);
  ais_server_destroy(0xe,0);
  ais_server_destroy(0xf,0);
  ais_server_destroy(0x10,0);
  ais_server_destroy(0x11,0);
  ais_server_destroy(0x12,0);
  ais_server_destroy(0x13,0);
  ais_server_destroy(0x14,0);
  ais_server_destroy(0x15,0);
  ais_server_destroy(0x16,0);
  ais_server_destroy(0x17,0);
  ais_server_destroy(0x18,0);
  ais_server_destroy(0x19,0);
  ais_server_destroy(0x1a,0);
  ais_server_destroy(0x1b,0);
  ais_server_destroy(0x1c,0);
  ais_server_destroy(0x1d,0);
  ais_server_destroy(0x1e,0);
  ais_server_destroy(0x1f,0);
  ais_conn_close(&DAT_001121c0);
  ais_log(0xb,5,"%s:%d %s X %s\n","ais_server_exit",0xfb,*(undefined8 *)(puVar1 + 0x28),
          "ais_server_exit");
  return 0;
}


// ==== FUNC ais_server_init_client_ctxt @ 00105bd4 (fileoff-ish base 00100000)

void ais_server_init_client_ctxt(void *param_1)

{
  undefined *puVar1;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_init_client_ctxt",0x1f8,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x38),"ais_server_init_client_ctxt",param_1
         );
  memset(param_1,0,1000);
  ais_conn_init((long)param_1 + 0x28);
  *(void **)((long)param_1 + 0x1c8) = param_1;
  *(undefined4 *)((long)param_1 + 0x1d0) = 0;
  *(undefined8 *)((long)param_1 + 0x1e8) = 0;
  *(undefined1 *)((long)param_1 + 0x1f8) = 0;
  ais_conn_init((long)param_1 + 0xf8);
  *(void **)((long)param_1 + 0x1d8) = param_1;
  *(undefined8 *)((long)param_1 + 0x1f0) = 0;
  *(undefined4 *)((long)param_1 + 0x1e0) = 1;
  *(undefined1 *)((long)param_1 + 0x1f9) = 0;
  ais_conn_init((long)param_1 + 0x200);
  *(undefined8 *)((long)param_1 + 0x3c0) = 0;
  *(undefined8 *)((long)param_1 + 0x2d8) = 0;
  *(undefined8 *)((long)param_1 + 0x2d0) = 0;
  *(undefined8 *)((long)param_1 + 0x2e8) = 0;
  *(undefined8 *)((long)param_1 + 0x2e0) = 0;
  *(undefined8 *)((long)param_1 + 0x2f8) = 0;
  *(undefined8 *)((long)param_1 + 0x2f0) = 0;
  *(undefined8 *)((long)param_1 + 0x308) = 0;
  *(undefined8 *)((long)param_1 + 0x300) = 0;
  *(undefined8 *)((long)param_1 + 0x318) = 0;
  *(undefined8 *)((long)param_1 + 0x310) = 0;
  *(undefined8 *)((long)param_1 + 0x328) = 0;
  *(undefined8 *)((long)param_1 + 800) = 0;
  *(undefined8 *)((long)param_1 + 0x338) = 0;
  *(undefined8 *)((long)param_1 + 0x330) = 0;
  *(undefined8 *)((long)param_1 + 0x348) = 0;
  *(undefined8 *)((long)param_1 + 0x340) = 0;
  *(undefined8 *)((long)param_1 + 0x358) = 0;
  *(undefined8 *)((long)param_1 + 0x350) = 0;
  *(undefined8 *)((long)param_1 + 0x368) = 0;
  *(undefined8 *)((long)param_1 + 0x360) = 0;
  *(undefined8 *)((long)param_1 + 0x378) = 0;
  *(undefined8 *)((long)param_1 + 0x370) = 0;
  *(undefined8 *)((long)param_1 + 0x388) = 0;
  *(undefined8 *)((long)param_1 + 0x380) = 0;
  *(undefined8 *)((long)param_1 + 0x398) = 0;
  *(undefined8 *)((long)param_1 + 0x390) = 0;
  *(undefined8 *)((long)param_1 + 0x3a8) = 0;
  *(undefined8 *)((long)param_1 + 0x3a0) = 0;
  *(undefined8 *)((long)param_1 + 0x3b8) = 0;
  *(undefined8 *)((long)param_1 + 0x3b0) = 0;
  *(undefined1 *)((long)param_1 + 0x3c8) = 0;
  *(undefined8 *)((long)param_1 + 0x3d8) = 0;
  *(undefined8 *)((long)param_1 + 0x3d0) = 0;
  *(undefined4 *)((long)param_1 + 0x3e0) = 0;
  *(undefined1 *)((long)param_1 + 0x3e4) = 0;
  *(undefined1 *)((long)param_1 + 0x3e5) = 0;
  *(undefined1 *)((long)param_1 + 0x3e6) = 0;
  ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_init_client_ctxt",0x216,
          *(undefined8 *)(puVar1 + 0x38),"ais_server_init_client_ctxt",param_1);
  return;
}


// ==== FUNC ais_server_destroy @ 00105ce8 (fileoff-ish base 00100000)

void ais_server_destroy(uint param_1,int param_2)

{
  undefined *puVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  long lVar5;
  uint uVar6;
  undefined4 uVar7;
  long *plVar8;
  long lVar9;
  ulong uVar10;
  int *piVar11;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xb,5,"%s:%d %s E %s %d\n","ais_server_destroy",0x5de,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_server_destroy",param_1);
  if (0x1f < param_1) {
    lVar5 = 3;
    iVar2 = -1;
    goto LAB_00106350;
  }
  lVar5 = (ulong)param_1 * 1000;
  plVar8 = &DAT_0010a4c0 + (ulong)param_1 * 0x7d;
  pthread_mutex_lock((pthread_mutex_t *)&DAT_00112294);
  if ((&DAT_0010a8a6)[lVar5] == '\0') {
    uVar10 = (ulong)param_1;
    (&DAT_0010a8a6)[lVar5] = 1;
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_00112294);
    if (((*plVar8 != 0) && (param_2 == 0)) && (*plVar8 != -1)) {
      iVar2 = ais_close(*plVar8);
      *plVar8 = -1;
      if (iVar2 != 0) {
        usleep(1000000);
      }
    }
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_event_conn",0x49a,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_event_conn",plVar8);
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_event_thread",0x435,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_event_thread",plVar8);
    if (*(long *)(&DAT_0010a880 + uVar10 * 1000) != 0) {
      (&DAT_0010a888)[uVar10 * 1000] = 1;
    }
    ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_destroy_event_thread",0x43d,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_event_thread",plVar8);
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_release_event_thread",0x449,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_release_event_thread",plVar8);
    lVar5 = *(long *)(&DAT_0010a880 + uVar10 * 1000);
    if (lVar5 != 0) {
      iVar2 = CameraJoinThread(lVar5,0);
      if (iVar2 != 0) {
        ais_log(0xb,3,"%s:%d %s CameraJoinThread failed\n","ais_server_release_event_thread",0x450,
                *(undefined8 *)(puVar1 + 0x18));
      }
      *(long *)(&DAT_0010a880 + uVar10 * 1000) = 0;
    }
    ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_release_event_thread",0x455,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_release_event_thread",plVar8);
    lVar5 = uVar10 * 1000;
    iVar2 = ais_conn_close(&DAT_0010a6c0 + lVar5);
    ais_event_queue_deinit(&DAT_0010a790 + lVar5);
    uVar6 = 7;
    if (iVar2 != 0) {
      uVar6 = 3;
    }
    iVar4 = iVar2;
    ais_log(0xb,(ulong)uVar6,"%s:%d %s X %s 0x%p %d\n","ais_server_destroy_event_conn",0x4b1,
            *(undefined8 *)(puVar1 + (ulong)uVar6 * 8),"ais_server_destroy_event_conn",plVar8,iVar2)
    ;
    (&DAT_0010a8a5)[lVar5] = 0;
    (&DAT_0010a8a0)[uVar10 * 0xfa] = 0;
    (&DAT_0010a8a4)[lVar5] = 0;
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_work_conn",0x39b,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_work_conn",plVar8);
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_work_thread",0x32f,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_work_thread",plVar8);
    piVar11 = (int *)(&DAT_0010a4cc + lVar5);
    iVar3 = *piVar11;
    if (2 < iVar3) {
      lVar5 = 0;
      do {
        if ((&DAT_0010a4c0)[uVar10 * 0x7d + lVar5 + 0x3e] != 0) {
          *(undefined1 *)((long)&DAT_0010a4c0 + lVar5 + uVar10 * 1000 + 0x1f9) = 1;
        }
        lVar5 = lVar5 + 1;
      } while ((ulong)(iVar3 - 1) - 1 != lVar5);
    }
    ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_destroy_work_thread",0x33a,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_work_thread",plVar8,iVar4);
    if (*piVar11 < 3) {
      iVar3 = 0;
    }
    else {
      lVar9 = 1;
      lVar5 = uVar10 * 1000 + 0x10a5b8;
      iVar4 = 0;
      do {
        iVar3 = ais_conn_close(lVar5);
        lVar9 = lVar9 + 1;
        lVar5 = lVar5 + 0xd0;
        if (iVar4 != 0 || iVar3 == 0) {
          iVar3 = iVar4;
        }
        iVar4 = iVar3;
      } while (lVar9 < (long)*piVar11 + -1);
    }
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_release_work_thread",0x348,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_release_work_thread",plVar8);
    iVar4 = *piVar11;
    if (2 < iVar4) {
      lVar5 = 0x3e;
      do {
        lVar9 = (&DAT_0010a4c0)[uVar10 * 0x7d + lVar5];
        if (lVar9 != 0) {
          iVar4 = CameraJoinThread(lVar9,0);
          if (iVar4 != 0) {
            ais_log(0xb,3,"%s:%d %s CameraJoinThread failed\n","ais_server_release_work_thread",
                    0x351,*(undefined8 *)(puVar1 + 0x18));
          }
          (&DAT_0010a4c0)[uVar10 * 0x7d + lVar5] = 0;
          iVar4 = *piVar11;
        }
        lVar9 = lVar5 + -0x3c;
        lVar5 = lVar5 + 1;
      } while (lVar9 < iVar4 + -1);
    }
    ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_release_work_thread",0x357,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_release_work_thread",plVar8);
    lVar5 = 3;
    uVar6 = 7;
    if (iVar3 != 0) {
      uVar6 = 3;
    }
    iVar4 = iVar3;
    ais_log(0xb,(ulong)uVar6,"%s:%d %s X %s 0x%p %d\n","ais_server_destroy_work_conn",0x3b4,
            *(undefined8 *)(puVar1 + (ulong)uVar6 * 8),"ais_server_destroy_work_conn",plVar8,iVar3);
    if (iVar2 != 0 || iVar3 == 0) {
      iVar3 = iVar2;
    }
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_main_conn",0x2f3,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_destroy_main_conn",plVar8,iVar4);
    lVar9 = uVar10 * 1000;
    iVar2 = ais_conn_close(lVar9 + 0x10a4e8);
    if (*(long *)(&DAT_0010a6a8 + lVar9) != 0) {
      (&DAT_0010a6b8)[uVar10 * 1000] = 1;
      *(undefined8 *)(&DAT_0010a6a8 + lVar9) = 0;
    }
    uVar6 = 7;
    if (iVar2 != 0) {
      uVar6 = 3;
    }
    iVar4 = iVar2;
    ais_log(0xb,(ulong)uVar6,"%s:%d %s X %s 0x%p %d\n","ais_server_destroy_main_conn",0x2fe,
            *(undefined8 *)(puVar1 + (ulong)uVar6 * 8),"ais_server_destroy_main_conn",plVar8,iVar2);
    if (iVar3 != 0 || iVar2 == 0) {
      iVar2 = iVar3;
    }
    ais_log(0xb,7,"%s:%d %s E %s %d\n","ais_server_free_client_ctxt",0x248,
            *(undefined8 *)(puVar1 + 0x38),"ais_server_free_client_ctxt",param_1,iVar4);
    if ((int)param_1 < 0x20) {
      pthread_mutex_lock((pthread_mutex_t *)&DAT_00112294);
      (&DAT_0010a4c0)[uVar10 * 0x7d] = 0;
      pthread_mutex_unlock((pthread_mutex_t *)&DAT_00112294);
      uVar7 = 0;
      lVar5 = 7;
    }
    else {
      uVar7 = 0xffffffff;
    }
    ais_log(0xb,lVar5,"%s:%d %s X %s %d %d\n","ais_server_free_client_ctxt",0x259,
            *(undefined8 *)(puVar1 + lVar5 * 8),"ais_server_free_client_ctxt",param_1,uVar7);
    lVar5 = 3;
    if (0x1f < (int)param_1 && iVar2 == 0) {
      iVar2 = -1;
      goto LAB_00106350;
    }
    if (iVar2 != 0) goto LAB_00106350;
  }
  else {
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_00112294);
  }
  iVar2 = 0;
  lVar5 = 5;
LAB_00106350:
  ais_log(0xb,lVar5,"%s:%d %s X %s %d %d\n","ais_server_destroy",0x627,
          *(undefined8 *)(puVar1 + lVar5 * 8),"ais_server_destroy",param_1,iVar2);
  return;
}


// ==== FUNC snprintf @ 001063a0 (fileoff-ish base 00100000)

/* snprintf(char*, unsigned long pass_object_size1, char const*, ...) */

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  long lVar1;
  int iVar2;
  char *in_x3;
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
  iVar2 = vsnprintf(__s,0x20,in_x3,&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC ais_server_signal_thread @ 00106448 (fileoff-ish base 00100000)

undefined8 ais_server_signal_thread(void)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  pthread_t __th;
  int local_54;
  ulong local_50;
  ulong local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(ulong *)(lVar1 + 0x28);
  local_50 = 0;
  local_54 = 0;
  __th = pthread_self();
  pthread_detach(__th);
  sigfillset((sigset_t *)&local_50);
  sigdelset((sigset_t *)&local_50,0x11);
  sigdelset((sigset_t *)&local_50,0x1d);
  sigdelset((sigset_t *)&local_50,0x17);
  sigdelset((sigset_t *)&local_50,0x1c);
  sigdelset((sigset_t *)&local_50,0x13);
  sigdelset((sigset_t *)&local_50,0x14);
  sigdelset((sigset_t *)&local_50,0x15);
  sigdelset((sigset_t *)&local_50,0x16);
  sigdelset((sigset_t *)&local_50,0x12);
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  ais_log(0xb,5,"%s:%d %s ENTER %s\n","ais_server_signal_thread",0x112,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_server_signal_thread");
  while( true ) {
    while( true ) {
      iVar3 = sigwait((sigset_t *)&local_50,&local_54);
      if (iVar3 == 0) break;
      ais_log(0xb,3,"%s:%d %s sigwait failed rc=%d\n","ais_server_signal_thread",299,
              *(undefined8 *)(puVar2 + 0x18),iVar3);
    }
    if (local_54 != 0xd) break;
    ais_log(0xb,0,"%s:%d %s receive the signal SIGPIPE\n","ais_server_signal_thread",0x11f,
            *(undefined8 *)puVar2);
  }
  ais_log(0xb,0,"%s:%d %s receive the signal %d\n","ais_server_signal_thread",0x124,
          *(undefined8 *)puVar2);
  ais_server_exit();
  ais_log(0xb,0,"%s:%d %s EXIT %s\n","ais_server_signal_thread",0x12f,*(undefined8 *)puVar2,
          "ais_server_signal_thread");
  if (*(ulong *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC ais_server_health_thread @ 00106618 (fileoff-ish base 00100000)

undefined8 ais_server_health_thread(void)

{
  int *piVar1;
  int iVar2;
  long lVar3;
  long lVar4;
  undefined *puVar5;
  pthread_t __th;
  ulong uVar6;
  long *plVar7;
  ulong uVar8;
  undefined4 local_78;
  undefined8 local_74;
  long local_68;
  
  puVar5 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar4 = tpidr_el0;
  local_68 = *(long *)(lVar4 + 0x28);
  ais_log(0xb,5,"%s:%d %s E %s\n","ais_server_health_thread",0x4c1,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_server_health_thread");
  __th = pthread_self();
  pthread_detach(__th);
  if (DAT_00112290 == 0) {
    uVar6 = 0;
    do {
      do {
        if ((&DAT_0010a8a5)[uVar6 * 1000] != '\0') {
          local_74 = 0;
          local_78 = 0xa150c0ee;
          ais_log(0xb,8,"%s:%d %s health msg cb event cnt: %d\n","ais_server_health_event_cb",0x3cc,
                  *(undefined8 *)(puVar5 + 0x40),0);
          lVar3 = uVar6 * 1000;
          ais_event_queue_enqueue(&DAT_0010a790 + lVar3,&local_78);
          if ((&DAT_0010a8a4)[lVar3] == '\0') {
            piVar1 = &DAT_0010a8a0 + uVar6 * 0xfa;
            if (((uint)(&DAT_0010a8a0)[uVar6 * 0xfa] < 0x15) ||
               ((&DAT_0010a8a6)[uVar6 * 1000] != '\0')) {
              *piVar1 = (&DAT_0010a8a0)[uVar6 * 0xfa] + 1;
            }
            else {
              lVar3 = uVar6 * 1000;
              iVar2 = (&DAT_0010a4d0)[uVar6 * 0xfa];
              (&DAT_0010a888)[lVar3] = 1;
              (&DAT_0010a6b8)[lVar3] = 1;
              (&DAT_0010a6b9)[lVar3] = 1;
              ais_log(0xb,4,"%s:%d %s Health signal timeout. Closing contexts from %d:%d\n",
                      "ais_server_health_thread",0x4e7,*(undefined8 *)(puVar5 + 0x20),
                      (&DAT_0010a4d4)[uVar6 * 0xfa],iVar2);
              uVar8 = 0;
              plVar7 = &DAT_0010a4c0;
              *piVar1 = *piVar1 + 1;
              do {
                if ((((uVar6 != uVar8) && (*(char *)((long)plVar7 + 0x3e6) == '\0')) &&
                    ((int)plVar7[2] == (&DAT_0010a4d0)[uVar6 * 0xfa])) &&
                   (((*(int *)((long)plVar7 + 0x14) == (&DAT_0010a4d4)[uVar6 * 0xfa] &&
                     (*plVar7 != 0)) && (*plVar7 != -1)))) {
                  ais_log(0xb,4,"%s:%d %s Health signal timeout. Closing context %d\n",
                          "ais_server_health_thread",0x4f8,*(undefined8 *)(puVar5 + 0x20),
                          uVar8 & 0xffffffff);
                  ais_server_destroy(uVar8 & 0xffffffff,1);
                }
                uVar8 = uVar8 + 1;
                plVar7 = plVar7 + 0x7d;
              } while (uVar8 != 0x20);
            }
          }
          else {
            (&DAT_0010a8a4)[lVar3] = 0;
            (&DAT_0010a8a0)[uVar6 * 0xfa] = 0;
          }
        }
        uVar6 = uVar6 + 1;
      } while (uVar6 != 0x20);
      if (DAT_00112290 == 0) {
        usleep(200000);
      }
      uVar6 = 0;
    } while (DAT_00112290 == 0);
  }
  ais_log(0xb,5,"%s:%d %s X %s %d\n","ais_server_health_thread",0x50b,*(undefined8 *)(puVar5 + 0x28)
          ,"ais_server_health_thread");
  if (*(long *)(lVar4 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC ais_server_create_conns_thread @ 001068c0 (fileoff-ish base 00100000)

int ais_server_create_conns_thread(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  pthread_t __th;
  size_t __maxlen;
  long lVar4;
  size_t __maxlen_00;
  char *pcVar5;
  uint uVar6;
  int iVar7;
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
  char local_80 [40];
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  __th = pthread_self();
  pthread_detach(__th);
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  local_80[8] = '\0';
  local_80[9] = '\0';
  local_80[10] = '\0';
  local_80[0xb] = '\0';
  local_80[0xc] = '\0';
  local_80[0xd] = '\0';
  local_80[0xe] = '\0';
  local_80[0xf] = '\0';
  local_80[0] = '\0';
  local_80[1] = '\0';
  local_80[2] = '\0';
  local_80[3] = '\0';
  local_80[4] = '\0';
  local_80[5] = '\0';
  local_80[6] = '\0';
  local_80[7] = '\0';
  local_80[0x18] = '\0';
  local_80[0x19] = '\0';
  local_80[0x1a] = '\0';
  local_80[0x1b] = '\0';
  local_80[0x1c] = '\0';
  local_80[0x1d] = '\0';
  local_80[0x1e] = '\0';
  local_80[0x1f] = '\0';
  local_80[0x10] = '\0';
  local_80[0x11] = '\0';
  local_80[0x12] = '\0';
  local_80[0x13] = '\0';
  local_80[0x14] = '\0';
  local_80[0x15] = '\0';
  local_80[0x16] = '\0';
  local_80[0x17] = '\0';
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
  uStack_e8 = 0;
  local_f0 = 0;
  uStack_108 = 0;
  local_110 = 0;
  uStack_f8 = 0;
  local_100 = 0;
  uStack_128 = 0;
  local_130 = 0;
  uStack_118 = 0;
  local_120 = 0;
  uStack_148 = 0;
  local_150 = 0;
  uStack_138 = 0;
  local_140 = 0;
  ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_create_main_conn",0x2be,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x38),"ais_server_create_main_conn",param_1
         );
  iVar3 = ais_conn_open(&local_150,*(int *)(param_1 + 8) + 1,1);
  if (iVar3 == 0) {
    pcVar5 = (char *)0x1;
    iVar3 = ais_conn_accept(&local_150,param_1 + 0x28);
    if (iVar3 != 0) {
      iVar3 = -2;
      goto LAB_00106a00;
    }
    ais_conn_close(&local_150);
    snprintf(local_80,__maxlen,pcVar5,"srv_cmd_%d",(ulong)(*(int *)(param_1 + 8) + 1));
    iVar3 = CameraCreateThread(1,0,ais_server_cmd_thread,param_1 + 0x1c8,0x4000,local_80,
                               param_1 + 0x1e8);
    if (iVar3 != 0) {
      ais_log(0xb,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_server_create_main_conn",0x2da,
              *(undefined8 *)(puVar2 + 0x18),iVar3);
      goto LAB_00106a00;
    }
    lVar4 = 7;
  }
  else {
    iVar3 = -1;
LAB_00106a00:
    ais_conn_close(param_1 + 0x28);
    lVar4 = 3;
  }
  iVar7 = iVar3;
  ais_log(0xb,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_server_create_main_conn",0x2e4,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_server_create_main_conn",param_1,iVar3);
  if (iVar3 != 0) goto LAB_00106c08;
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
  ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_create_event_conn",0x464,
          *(undefined8 *)(puVar2 + 0x38),"ais_server_create_event_conn",param_1,iVar7);
  iVar3 = ais_conn_open(&local_150,*(undefined4 *)(param_1 + 8),1);
  if (iVar3 == 0) {
    iVar3 = ais_conn_accept(&local_150,param_1 + 0x200,1);
    if (iVar3 != 0) {
      iVar3 = -2;
      goto LAB_00106bcc;
    }
    ais_conn_close(&local_150);
    iVar3 = ais_event_queue_init(param_1 + 0x2d0,2,0x3c,PTR_ais_event_queue_event_2_idx_00109290);
    if (iVar3 != 0) {
      iVar3 = -3;
      goto LAB_00106bcc;
    }
    pcVar5 = "%s:%d %s E %s 0x%p\n";
    local_80[8] = '\0';
    local_80[9] = '\0';
    local_80[10] = '\0';
    local_80[0xb] = '\0';
    local_80[0xc] = '\0';
    local_80[0xd] = '\0';
    local_80[0xe] = '\0';
    local_80[0xf] = '\0';
    local_80[0] = '\0';
    local_80[1] = '\0';
    local_80[2] = '\0';
    local_80[3] = '\0';
    local_80[4] = '\0';
    local_80[5] = '\0';
    local_80[6] = '\0';
    local_80[7] = '\0';
    local_80[0x18] = '\0';
    local_80[0x19] = '\0';
    local_80[0x1a] = '\0';
    local_80[0x1b] = '\0';
    local_80[0x1c] = '\0';
    local_80[0x1d] = '\0';
    local_80[0x1e] = '\0';
    local_80[0x1f] = '\0';
    local_80[0x10] = '\0';
    local_80[0x11] = '\0';
    local_80[0x12] = '\0';
    local_80[0x13] = '\0';
    local_80[0x14] = '\0';
    local_80[0x15] = '\0';
    local_80[0x16] = '\0';
    local_80[0x17] = '\0';
    ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_create_event_thread",0x419,
            *(undefined8 *)(puVar2 + 0x38),"ais_server_create_event_thread",param_1);
    snprintf(local_80,__maxlen_00,pcVar5,"srv_evnt_snd_%d",(ulong)*(uint *)(param_1 + 8));
    iVar3 = CameraCreateThread(1,0,ais_server_event_send_thread,param_1,0,local_80,param_1 + 0x3c0);
    if (iVar3 != 0) {
      ais_log(0xb,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_server_create_event_thread",0x425,
              *(undefined8 *)(puVar2 + 0x18),iVar3);
      ais_log(0xb,3,"%s:%d %s X %s 0x%p %d\n","ais_server_create_event_thread",0x429,
              *(undefined8 *)(puVar2 + 0x18),"ais_server_create_event_thread",param_1,iVar3);
      ais_event_queue_deinit(param_1 + 0x2d0);
      goto LAB_00106bcc;
    }
    lVar4 = 7;
    ais_log(0xb,7,"%s:%d %s X %s 0x%p %d\n","ais_server_create_event_thread",0x429,
            *(undefined8 *)(puVar2 + 0x38),"ais_server_create_event_thread",param_1,0);
  }
  else {
    iVar3 = -1;
LAB_00106bcc:
    ais_conn_close(param_1 + 0x200);
    lVar4 = 3;
  }
  ais_log(0xb,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_server_create_event_conn",0x48b,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_server_create_event_conn",param_1,iVar3);
LAB_00106c08:
  uVar6 = 7;
  if (iVar3 != 0) {
    uVar6 = 3;
  }
  ais_log(0xb,(ulong)uVar6,"%s:%d %s X %s 0x%p %d\n","ais_server_create_conns_thread",0x293,
          *(undefined8 *)(puVar2 + (ulong)uVar6 * 8),"ais_server_create_conns_thread",param_1,iVar3)
  ;
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_server_cmd_thread @ 00106cb4 (fileoff-ish base 00100000)

undefined8 ais_server_cmd_thread(undefined8 *param_1)

{
  uint uVar1;
  int iVar2;
  long lVar3;
  undefined *puVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  pthread_t __th;
  ulong uVar8;
  ulong uVar9;
  size_t extraout_x1;
  size_t __maxlen;
  size_t extraout_x1_00;
  size_t extraout_x1_01;
  char *pcVar10;
  code *pcVar11;
  char *pcVar12;
  undefined8 uVar13;
  undefined8 uVar14;
  undefined8 uVar15;
  char *pcVar16;
  ulong *puVar17;
  ulong *puVar18;
  ulong *puVar19;
  long lVar20;
  long lVar21;
  uint uVar22;
  ulong *puVar23;
  undefined8 in_stack_ffffffffffffe9d0;
  undefined4 uVar26;
  uint *puVar24;
  uint *puVar25;
  undefined8 uVar27;
  undefined8 in_stack_ffffffffffffe9e0;
  undefined4 uVar28;
  ulong in_stack_ffffffffffffe9e8;
  undefined4 uVar29;
  undefined4 local_158c;
  uint local_1588;
  uint local_1584;
  int local_1580;
  uint uStack_157c;
  undefined8 local_1578;
  code *local_1570;
  uint local_1568 [2];
  undefined1 auStack_1560 [5100];
  undefined1 auStack_174 [4];
  ulong local_170 [26];
  char local_a0 [40];
  long local_78;
  
  uVar26 = (undefined4)((ulong)in_stack_ffffffffffffe9d0 >> 0x20);
  lVar3 = tpidr_el0;
  local_78 = *(long *)(lVar3 + 0x28);
  puVar18 = (ulong *)*param_1;
  uVar1 = *(uint *)(param_1 + 1);
  memset(&local_1588,0,0x1418);
  puVar4 = PTR_AIS_LOG_LVL_STR_00109288;
  local_158c = 0;
  uVar14 = CONCAT44(uVar26,uVar1);
  ais_log(0xb,5,"%s:%d %s E %s 0x%p %d\n","ais_server_cmd_thread",0x84c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x28),"ais_server_cmd_thread",puVar18,
          uVar14);
  if (uVar1 == 0) {
    __th = pthread_self();
    pthread_detach(__th);
  }
  if (DAT_00112290 == 0) {
    puVar17 = puVar18 + (long)(int)uVar1 * 0x1a + 5;
    while (*(char *)((long)puVar18 + (ulong)uVar1 + 0x1f8) == '\0') {
      local_158c = 0x1418;
      iVar6 = ais_conn_recv(puVar18 + (ulong)uVar1 * 0x1a + 5,&local_1588,&local_158c,0xfa);
      uVar5 = local_1588;
      if (0 < iVar6) goto LAB_00106eac;
      if (iVar6 < 0) break;
      puVar24 = &local_1588;
      uVar14 = CONCAT44((int)((ulong)uVar14 >> 0x20),uVar1);
      puVar25 = puVar24;
      ais_log(0xb,7,"%s:%d %s E %s 0x%p %d 0x%p\n","ais_server_process_cmd",0x7dd,
              *(undefined8 *)(puVar4 + 0x38),"ais_server_process_cmd",puVar18,uVar14,puVar24);
      uVar28 = (undefined4)((ulong)in_stack_ffffffffffffe9e0 >> 0x20);
      uVar29 = (undefined4)(in_stack_ffffffffffffe9e8 >> 0x20);
      uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
      switch(local_1588) {
      case 0:
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_query_inputs",0x636,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_query_inputs",puVar18,puVar24,puVar25);
        in_stack_ffffffffffffe9e8 = CONCAT44(uVar29,uStack_157c);
        uVar14 = CONCAT44(uVar28,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d %d %d 0x%x\n","ais_server_query_inputs",0x63c,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_query_inputs",0x638,local_1588,uVar13,
                uVar14,in_stack_ffffffffffffe9e8);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        if ((local_1580 != 0) && (0x10 < uStack_157c)) {
          uStack_157c = 0x10;
        }
        lVar20 = 0;
        if (local_1580 != 0) {
          lVar20 = (long)&local_1578 + 4;
        }
        local_1584 = ais_query_inputs(lVar20,uStack_157c,auStack_174);
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        pcVar12 = "ais_server_query_inputs";
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        local_1578 = CONCAT44(local_1578._4_4_,0x400);
        uVar13 = 0x654;
        pcVar10 = "ais_server_query_inputs";
        uVar27 = CONCAT44(uVar26,local_1584);
        goto LAB_001078dc;
      case 1:
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_open",0x664,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_open",puVar18,puVar24,puVar25);
        uVar15 = CONCAT44(uVar28,local_1580);
        uVar14 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d %d\n","ais_server_open",0x669,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_open",0x666,local_1588,uVar14,uVar15);
        uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
        uVar8 = ais_open(local_1580);
        if (uVar8 == 0) {
          uVar9 = 3;
        }
        else {
          uVar9 = 7;
          *puVar18 = uVar8;
          local_1578 = uVar8;
        }
        local_1584 = (uint)(uVar8 == 0);
        uVar13 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_open";
        pcVar10 = "%s:%d %s X %s 0x%p 0x%p %d\n";
        uVar14 = 0x67b;
        pcVar16 = "ais_server_open";
        puVar25 = &local_1588;
        puVar24 = (uint *)CONCAT44(uVar26,local_1584);
        goto LAB_00107da4;
      case 2:
        pcVar10 = "ais_server_close";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_close",0x68a,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_close",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_close",0x68f,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_close",0x68c,local_1588,uVar13,uVar14);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_close(CONCAT44(uStack_157c,local_1580));
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        *puVar18 = 0xffffffffffffffff;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_close";
        uVar13 = 0x697;
        break;
      case 3:
        pcVar10 = "ais_server_g_param";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_g_param",0x6a6,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_g_param",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        in_stack_ffffffffffffe9e8 = CONCAT44(uVar29,(int)local_1578);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_server_g_param",0x6ac,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_g_param",0x6a8,local_1588,uVar13,uVar14,
                in_stack_ffffffffffffe9e8);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_g_param(CONCAT44(uStack_157c,local_1580),local_1578 & 0xffffffff,
                                 &local_1570);
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_g_param";
        uVar13 = 0x6b3;
        break;
      case 4:
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_s_param",0x6c2,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_s_param",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        in_stack_ffffffffffffe9e8 = CONCAT44(uVar29,(int)local_1578);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_server_s_param",0x6c8,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_s_param",0x6c4,local_1588,uVar13,uVar14,
                in_stack_ffffffffffffe9e8);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        if ((int)local_1578 == 1) {
          local_1570 = ais_server_event_cb;
        }
        uVar7 = ais_s_param(CONCAT44(uStack_157c,local_1580),local_1578 & 0xffffffff,&local_1570);
        uVar22 = 7;
        if (uVar7 != 0) {
          uVar22 = 3;
        }
        puVar24 = &local_1588;
        local_1584 = uVar7;
        ais_log(0xb,(ulong)uVar22,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_server_s_param",0x6d4,
                *(undefined8 *)(puVar4 + (ulong)uVar22 * 8),"ais_server_s_param",puVar18,puVar24,
                CONCAT44(uVar26,uVar7),uVar14,in_stack_ffffffffffffe9e8);
        uVar26 = (undefined4)((ulong)puVar24 >> 0x20);
        uVar28 = (undefined4)((ulong)uVar14 >> 0x20);
        goto LAB_001078e4;
      case 5:
        local_170[0] = local_170[0] & 0xffffffff00000000;
        uVar14 = CONCAT44(uVar26,uVar1);
        ais_log(0xb,7,"%s:%d %s E %s 0x%p %d 0x%p\n","ais_server_s_buffers",0x6e5,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_s_buffers",puVar18,uVar14,puVar24);
        uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
        uVar28 = (undefined4)((ulong)in_stack_ffffffffffffe9e0 >> 0x20);
        if (local_1568[0] < 5) {
          local_170[0] = CONCAT44(local_170[0]._4_4_,local_1568[0]);
          iVar6 = ais_conn_send(puVar17,local_170,4);
          uVar28 = (undefined4)((ulong)in_stack_ffffffffffffe9e0 >> 0x20);
          if (iVar6 != 0) {
            uVar7 = 1;
            goto LAB_00107d20;
          }
          uVar14 = CONCAT44(uVar26,local_1568[0]);
          local_1570 = (code *)auStack_1560;
          ais_log(0xb,6,"%s:%d %s %s:%d %d\n","ais_server_s_buffers",0x6fa,
                  *(undefined8 *)(puVar4 + 0x30),"ais_server_s_buffers",0x6fa,uVar14,puVar24);
          uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
          uVar28 = (undefined4)((ulong)in_stack_ffffffffffffe9e0 >> 0x20);
          local_170[0] = local_170[0] & 0xffffffff00000000;
          if (local_1568[0] != 0) {
            uVar7 = 0;
            do {
              iVar6 = ais_conn_import(puVar17,local_1570 + (long)(int)uVar7 * 0x50 + 0x10,
                                      *(undefined4 *)(local_1570 + (long)(int)uVar7 * 0x50 + 0xc),
                                      1000);
              uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
              uVar28 = (undefined4)((ulong)in_stack_ffffffffffffe9e0 >> 0x20);
              if (iVar6 != 0) {
                ais_log(0xb,3,"%s:%d %s ais_conn_import error ret = %d\n","ais_server_s_buffers",
                        0x702,*(undefined8 *)(puVar4 + 0x18),iVar6);
                uVar7 = 0x10;
                goto LAB_00107d20;
              }
              uVar7 = (int)local_170[0] + 1;
              local_170[0] = CONCAT44(local_170[0]._4_4_,uVar7);
            } while (uVar7 < local_1568[0]);
          }
          uVar7 = ais_s_buffers(CONCAT44(uStack_157c,local_1580),&local_1578);
          uVar22 = 7;
          if (uVar7 != 0) {
            uVar22 = 3;
          }
          uVar9 = (ulong)uVar22;
          ais_conn_flush(puVar17,-(uint)(uVar7 != 0));
        }
        else {
          uVar7 = 0x33;
LAB_00107d20:
          uVar9 = 3;
        }
        uVar13 = *(undefined8 *)(puVar4 + uVar9 * 8);
        puVar24 = &local_1588;
        pcVar12 = "ais_server_s_buffers";
        pcVar10 = "%s:%d %s X %s 0x%p %d 0x%p %d\n";
        uVar14 = 0x710;
        pcVar16 = "ais_server_s_buffers";
        uVar15 = CONCAT44(uVar28,uVar7);
        puVar25 = (uint *)CONCAT44(uVar26,uVar1);
        local_1584 = uVar7;
LAB_00107da4:
        uVar7 = local_1584;
        ais_log(0xb,uVar9,pcVar10,pcVar12,uVar14,uVar13,pcVar16,puVar18,puVar25,puVar24,uVar15);
        uVar26 = (undefined4)((ulong)puVar25 >> 0x20);
        uVar28 = (undefined4)((ulong)uVar15 >> 0x20);
        goto LAB_001078e4;
      case 6:
        pcVar10 = "ais_server_start";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_start",0x71f,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_start",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_start",0x724,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_start",0x721,local_1588,uVar13,uVar14);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_start(CONCAT44(uStack_157c,local_1580));
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_start";
        uVar13 = 0x72b;
        break;
      case 7:
        pcVar10 = "ais_server_stop";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_stop",0x73a,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_stop",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_stop",0x73f,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_stop",0x73c,local_1588,uVar13,uVar14);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_stop(CONCAT44(uStack_157c,local_1580));
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_stop";
        uVar13 = 0x746;
        break;
      case 8:
        pcVar10 = "ais_server_pause";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_pause",0x755,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_pause",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,7,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_pause",0x75a,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_pause",0x757,local_1588,uVar13,uVar14);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_pause(CONCAT44(uStack_157c,local_1580));
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_pause";
        uVar13 = 0x761;
        break;
      case 9:
        pcVar10 = "ais_server_resume";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_resume",0x770,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_resume",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_resume",0x775,
                *(undefined8 *)(puVar4 + 0x30),"ais_server_resume",0x772,local_1588,uVar13,uVar14);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_resume(CONCAT44(uStack_157c,local_1580));
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_resume";
        uVar13 = 0x77c;
        break;
      case 10:
        pcVar10 = "ais_server_get_frame";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_get_frame",0x78b,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_get_frame",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        in_stack_ffffffffffffe9e8 = local_1578;
        ais_log(0xb,9,"%s:%d %s %s:%d 0x%x %d 0x%p %lld %d\n","ais_server_get_frame",0x792,
                *(undefined8 *)(puVar4 + 0x48),"ais_server_get_frame",0x78d,local_1588,uVar13,uVar14
                ,local_1578,local_1570._0_4_);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_get_frame(CONCAT44(uStack_157c,local_1580),local_1568,local_1578,
                                   (ulong)local_1570 & 0xffffffff);
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_get_frame";
        uVar13 = 0x799;
        break;
      case 0xb:
        pcVar10 = "ais_server_release_frame";
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_release_frame",0x7a8,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_release_frame",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        in_stack_ffffffffffffe9e8 = CONCAT44(uVar29,(int)local_1578);
        uVar13 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,9,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_server_release_frame",0x7ae,
                *(undefined8 *)(puVar4 + 0x48),"ais_server_release_frame",0x7aa,local_1588,uVar13,
                uVar14,in_stack_ffffffffffffe9e8);
        uVar26 = (undefined4)((ulong)uVar13 >> 0x20);
        local_1584 = ais_release_frame(CONCAT44(uStack_157c,local_1580),local_1578 & 0xffffffff);
        uVar7 = 7;
        if (local_1584 != 0) {
          uVar7 = 3;
        }
        uVar9 = (ulong)uVar7;
        uVar15 = *(undefined8 *)(puVar4 + uVar9 * 8);
        pcVar12 = "ais_server_release_frame";
        uVar13 = 0x7b5;
        break;
      case 0xc:
        ais_log(0xb,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_server_get_event",0x7bf,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_get_event",puVar18,puVar24,puVar25);
        uVar14 = CONCAT44(uStack_157c,local_1580);
        uVar9 = CONCAT44((int)((ulong)puVar25 >> 0x20),local_1584);
        ais_log(0xb,9,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_server_get_event",0x7c4,
                *(undefined8 *)(puVar4 + 0x48),"ais_server_get_event",0x7c1,local_1588,uVar9,uVar14)
        ;
        uVar28 = (undefined4)((ulong)uVar14 >> 0x20);
        local_1584 = 0;
        ais_log(0xb,7,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_server_get_event",0x7cb,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_get_event",puVar18,puVar24,
                uVar9 & 0xffffffff00000000);
        uVar26 = (undefined4)((ulong)puVar24 >> 0x20);
        uVar7 = 0;
        goto LAB_001078e4;
      default:
        uVar14 = CONCAT44(uVar26,local_1588);
        ais_log(0xb,3,"%s:%d %s %s:%d unsupported cmd id 0x%x\n","ais_server_process_cmd",0x81b,
                *(undefined8 *)(puVar4 + 0x18),"ais_server_process_cmd",0x81b,uVar14,puVar25);
        uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
        uVar7 = 0x14;
        local_1584 = 0x14;
        goto LAB_001078e4;
      case 0x10:
        uVar7 = 0;
        *(undefined1 *)((long)puVar18 + 0x3e5) = 1;
        goto LAB_001078e4;
      }
      uVar27 = CONCAT44(uVar26,local_1584);
LAB_001078dc:
      uVar7 = local_1584;
      puVar24 = &local_1588;
      ais_log(0xb,uVar9,"%s:%d %s X %s 0x%p 0x%p %d\n",pcVar12,uVar13,uVar15,pcVar10,puVar18,puVar24
              ,uVar27,uVar14);
      uVar26 = (undefined4)((ulong)puVar24 >> 0x20);
      uVar28 = (undefined4)((ulong)uVar14 >> 0x20);
LAB_001078e4:
      puVar24 = &local_1588;
      uVar22 = 7;
      if (uVar7 != 0) {
        uVar22 = 3;
      }
      in_stack_ffffffffffffe9e0 = CONCAT44(uVar28,-(uint)(uVar7 != 0));
      uVar14 = CONCAT44(uVar26,uVar1);
      ais_log(0xb,(ulong)uVar22,"%s:%d %s X %s 0x%p %d 0x%p %d\n","ais_server_process_cmd",0x824,
              *(undefined8 *)(puVar4 + (ulong)uVar22 * 8),"ais_server_process_cmd",puVar18,uVar14,
              puVar24,in_stack_ffffffffffffe9e0);
      if (uVar5 != local_1588) {
        puVar24 = (uint *)(ulong)local_1588;
        uVar14 = CONCAT44((int)((ulong)uVar14 >> 0x20),uVar5);
        ais_log(0xb,2,"%s:%d %s %s:%d %d %d\n","ais_server_cmd_thread",0x867,
                *(undefined8 *)(puVar4 + 0x10),"ais_server_cmd_thread",0x867,uVar14,puVar24,
                in_stack_ffffffffffffe9e0);
      }
      iVar6 = ais_conn_send(puVar18 + (ulong)uVar1 * 0x1a + 5,&local_1588,local_158c);
      if ((iVar6 != 0) || (local_1588 == 2)) break;
      if ((local_1588 == 1) && (local_1584 == 0)) {
        local_170[0x17] = 0;
        local_170[0x16] = 0;
        local_170[0x19] = 0;
        local_170[0x18] = 0;
        local_170[0x13] = 0;
        local_170[0x12] = 0;
        local_170[0x15] = 0;
        local_170[0x14] = 0;
        local_170[0xf] = 0;
        local_170[0xe] = 0;
        local_170[0x11] = 0;
        local_170[0x10] = 0;
        local_170[0xb] = 0;
        local_170[10] = 0;
        local_170[0xd] = 0;
        local_170[0xc] = 0;
        local_170[7] = 0;
        local_170[6] = 0;
        local_170[9] = 0;
        local_170[8] = 0;
        local_170[3] = 0;
        local_170[2] = 0;
        local_170[5] = 0;
        local_170[4] = 0;
        local_170[1] = 0;
        local_170[0] = 0;
        ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_create_work_conn",0x367,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_create_work_conn",puVar18,uVar14,puVar24,
                in_stack_ffffffffffffe9e0);
        if (2 < *(int *)((long)puVar18 + 0xc)) {
          lVar20 = 1;
          puVar19 = puVar18 + 0x1f;
          do {
            iVar6 = ais_conn_open(local_170,(int)lVar20 + (int)puVar18[1] + 1,2);
            if (iVar6 != 0) {
              iVar6 = -1;
              goto LAB_00107c14;
            }
            iVar6 = ais_conn_accept(local_170,puVar19,1);
            if (iVar6 != 0) {
              iVar6 = -2;
              goto LAB_00107c14;
            }
            lVar20 = lVar20 + 1;
            ais_conn_close(local_170);
            puVar19 = puVar19 + 0x1a;
          } while (lVar20 < (long)*(int *)((long)puVar18 + 0xc) + -1);
        }
        pcVar10 = "%s:%d %s E %s 0x%p\n";
        local_a0[8] = '\0';
        local_a0[9] = '\0';
        local_a0[10] = '\0';
        local_a0[0xb] = '\0';
        local_a0[0xc] = '\0';
        local_a0[0xd] = '\0';
        local_a0[0xe] = '\0';
        local_a0[0xf] = '\0';
        local_a0[0] = '\0';
        local_a0[1] = '\0';
        local_a0[2] = '\0';
        local_a0[3] = '\0';
        local_a0[4] = '\0';
        local_a0[5] = '\0';
        local_a0[6] = '\0';
        local_a0[7] = '\0';
        local_a0[0x18] = '\0';
        local_a0[0x19] = '\0';
        local_a0[0x1a] = '\0';
        local_a0[0x1b] = '\0';
        local_a0[0x1c] = '\0';
        local_a0[0x1d] = '\0';
        local_a0[0x1e] = '\0';
        local_a0[0x1f] = '\0';
        local_a0[0x10] = '\0';
        local_a0[0x11] = '\0';
        local_a0[0x12] = '\0';
        local_a0[0x13] = '\0';
        local_a0[0x14] = '\0';
        local_a0[0x15] = '\0';
        local_a0[0x16] = '\0';
        local_a0[0x17] = '\0';
        lVar20 = 7;
        ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_create_work_thread",0x30e,
                *(undefined8 *)(puVar4 + 0x38),"ais_server_create_work_thread",puVar18);
        uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
        if (2 < *(int *)((long)puVar18 + 0xc)) {
          lVar21 = 2;
          __maxlen = extraout_x1;
          puVar19 = puVar18 + 0x3e;
          puVar23 = puVar18 + 0x3b;
          do {
            snprintf(local_a0,__maxlen,pcVar10,"srv_cmd_%d",
                     (ulong)(uint)((int)lVar21 + (int)puVar18[1]));
            pcVar11 = ais_server_cmd_thread;
            iVar6 = CameraCreateThread(1,0,ais_server_cmd_thread,puVar23,0x4000,local_a0,puVar19);
            uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
            if (iVar6 == 0) {
              __maxlen = extraout_x1_00;
              pcVar10 = (char *)pcVar11;
              if ((long)*(int *)((long)puVar18 + 0xc) + -1 <= lVar21) {
                iVar6 = 0;
                lVar20 = 7;
                goto LAB_00107bdc;
              }
            }
            else {
              pcVar10 = "%s:%d %s CameraCreateThread rc = %d\n";
              lVar20 = 3;
              ais_log(0xb,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_server_create_work_thread",
                      0x31c,*(undefined8 *)(puVar4 + 0x18),iVar6);
              uVar26 = (undefined4)((ulong)uVar14 >> 0x20);
              __maxlen = extraout_x1_01;
              if ((long)*(int *)((long)puVar18 + 0xc) + -1 <= lVar21) goto LAB_00107bdc;
            }
            puVar19 = puVar19 + 1;
            puVar23 = puVar23 + 2;
            lVar21 = lVar21 + 1;
          } while( true );
        }
        iVar6 = 0;
LAB_00107bdc:
        uVar14 = CONCAT44(uVar26,iVar6);
        ais_log(0xb,lVar20,"%s:%d %s X %s 0x%p %d\n","ais_server_create_work_thread",0x321,
                *(undefined8 *)(puVar4 + lVar20 * 8),"ais_server_create_work_thread",puVar18,uVar14)
        ;
        if (iVar6 == 0) {
          lVar20 = 7;
        }
        else {
LAB_00107c14:
          ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_destroy_work_thread",0x32f,
                  *(undefined8 *)(puVar4 + 0x38),"ais_server_destroy_work_thread",puVar18,uVar14);
          iVar2 = *(int *)((long)puVar18 + 0xc);
          if (2 < iVar2) {
            lVar20 = 0;
            do {
              if (puVar18[lVar20 + 0x3e] != 0) {
                *(undefined1 *)((long)puVar18 + lVar20 + 0x1f9) = 1;
              }
              lVar20 = lVar20 + 1;
            } while ((ulong)(iVar2 - 1) - 1 != lVar20);
          }
          ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_destroy_work_thread",0x33a,
                  *(undefined8 *)(puVar4 + 0x38),"ais_server_destroy_work_thread",puVar18,uVar14);
          if (*(int *)((long)puVar18 + 0xc) < 3) {
            lVar20 = 3;
          }
          else {
            lVar20 = 1;
            puVar19 = puVar18 + 0x1f;
            do {
              ais_conn_close(puVar19);
              lVar20 = lVar20 + 1;
              puVar19 = puVar19 + 0x1a;
            } while (lVar20 < (long)*(int *)((long)puVar18 + 0xc) + -1);
            lVar20 = 3;
          }
        }
        uVar14 = CONCAT44((int)((ulong)uVar14 >> 0x20),iVar6);
        ais_log(0xb,lVar20,"%s:%d %s X %s 0x%p %d\n","ais_server_create_work_conn",0x38b,
                *(undefined8 *)(puVar4 + lVar20 * 8),"ais_server_create_work_conn",puVar18,uVar14);
        if (iVar6 != 0) break;
      }
      *(undefined1 *)((long)puVar18 + 0x3e4) = 1;
LAB_00106eac:
      if (DAT_00112290 != 0) break;
    }
  }
  if (uVar1 == 0) {
    ais_server_destroy((int)((ulong)(puVar18 + -0x21498) >> 3) * 0x26e978d5,0);
  }
  ais_log(0xb,5,"%s:%d %s X %s 0x%p %d\n","ais_server_cmd_thread",0x888,
          *(undefined8 *)(puVar4 + 0x28),"ais_server_cmd_thread",puVar18,uVar1);
  if (*(long *)(lVar3 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC ais_server_event_cb @ 00107e98 (fileoff-ish base 00100000)

void ais_server_event_cb(long param_1,undefined4 param_2,uint *param_3)

{
  long lVar1;
  undefined *puVar2;
  long lVar3;
  long *plVar4;
  int iVar5;
  ulong uVar6;
  int iVar7;
  undefined4 local_68;
  ulong local_64;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  ais_log(0xb,8,"%s:%d %s E %s 0x%p\n","ais_server_find",0x268,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x40),"ais_server_find",param_1);
  uVar6 = 0;
  plVar4 = &DAT_0010a4c0;
  do {
    if (*plVar4 == param_1) {
      lVar3 = 8;
      goto LAB_00107f40;
    }
    uVar6 = uVar6 + 1;
    plVar4 = plVar4 + 0x7d;
  } while (uVar6 != 0x20);
  lVar3 = 3;
  uVar6 = 0xffffffff;
LAB_00107f40:
  iVar5 = (int)uVar6;
  iVar7 = iVar5;
  ais_log(0xb,lVar3,"%s:%d %s X %s 0x%p %d\n","ais_server_find",0x274,
          *(undefined8 *)(puVar2 + lVar3 * 8),"ais_server_find",param_1,iVar5);
  if (-1 < iVar5) {
    local_64 = 0;
    if (param_3 != (uint *)0x0) {
      local_64 = (ulong)*param_3;
    }
    local_68 = param_2;
    ais_log(0xb,8,"%s:%d %s callback event id: %d cnt: %d\n","ais_server_event_cb",1000,
            *(undefined8 *)(puVar2 + 0x40),param_2,0,iVar7);
    ais_event_queue_enqueue(&DAT_0010a790 + (uVar6 & 0xffffffff) * 1000,&local_68);
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUNC ais_server_event_send_thread @ 00107ff8 (fileoff-ish base 00100000)

undefined8 ais_server_event_send_thread(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  ulong local_68;
  undefined4 local_60;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_00109288;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  ais_log(0xb,7,"%s:%d %s E %s 0x%p\n","ais_server_event_send_thread",0x3f9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_00109288 + 0x38),"ais_server_event_send_thread",
          param_1);
  if (DAT_00112290 == 0) {
    do {
      if (*(char *)(param_1 + 0x3c8) != '\0') break;
      local_60 = 0;
      local_68 = 0;
      iVar3 = ais_event_queue_dequeue(param_1 + 0x2d0,&local_68,100);
      if (iVar3 == 0) {
        ais_log(0xb,8,"%s:%d %s sent event id: %d cnt: %d\n","ais_server_event_send_thread",0x405,
                *(undefined8 *)(puVar2 + 0x40),local_68 & 0xffffffff,local_60);
        ais_conn_send(param_1 + 0x200,&local_68,0xc);
      }
    } while (DAT_00112290 == 0);
  }
  ais_log(0xb,7,"%s:%d %s X %s 0x%p\n","ais_server_event_send_thread",0x40a,
          *(undefined8 *)(puVar2 + 0x38),"ais_server_event_send_thread",param_1);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC FUN_00108150 @ 00108150 (fileoff-ish base 00100000)

void FUN_00108150(void)

{
  (*(code *)PTR_001092a8)();
  return;
}


