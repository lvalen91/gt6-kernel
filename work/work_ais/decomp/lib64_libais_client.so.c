// ==== FUNC __on_dlclose @ 00105000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_0010e000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 00105010 (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC ais_conn_init @ 00105020 (fileoff-ish base 00100000)

undefined4 ais_conn_init(undefined8 *param_1)

{
  undefined *puVar1;
  long lVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p\n","ais_conn_init",0x39,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30),"ais_conn_init",param_1);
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


// ==== FUNC ais_conn_open @ 001050f8 (fileoff-ish base 00100000)

undefined4 ais_conn_open(undefined8 *param_1,undefined4 param_2,undefined4 param_3)

{
  undefined *puVar1;
  long lVar2;
  undefined4 uVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(0xe,5,"%s:%d %s E %s 0x%p %d %d\n","ais_conn_open",0x59,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_conn_open",param_1,param_2,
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


// ==== FUNC ais_conn_close @ 00105208 (fileoff-ish base 00100000)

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
  
  puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  ais_log(0xe,5,"%s:%d %s E %s 0x%p\n","ais_conn_close",0x8b,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_conn_close",param_1);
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


// ==== FUNC ais_conn_flush @ 001053b0 (fileoff-ish base 00100000)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  uVar4 = 3;
  ais_log(0xe,3,"%s:%d %s E %s 0x%p %d\n","ais_conn_flush",799,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),"ais_conn_flush",param_1,param_2);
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


// ==== FUNC snprintf @ 00105558 (fileoff-ish base 00100000)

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


// ==== FUNC ais_conn_connect @ 00105604 (fileoff-ish base 00100000)

int ais_conn_connect(int *param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  int __fd;
  int iVar4;
  int iVar5;
  int *piVar6;
  undefined4 *puVar7;
  ulong uVar8;
  size_t __maxlen;
  char *__format;
  uint uVar9;
  undefined8 uVar10;
  int iVar11;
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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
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
  local_e0.sa_family = 0;
  local_e0.sa_data[0] = '\0';
  local_e0.sa_data[1] = '\0';
  local_e0.sa_data[2] = '\0';
  local_e0.sa_data[3] = '\0';
  local_e0.sa_data[4] = '\0';
  local_e0.sa_data[5] = '\0';
  uStack_c8 = 0;
  uStack_d0 = 0;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p\n","ais_conn_connect",0x144,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30),"ais_conn_connect",param_1);
  if (param_1 == (int *)0x0) {
    uVar8 = 3;
    iVar3 = -1;
    goto LAB_001058c8;
  }
  if (param_1[0x30] == 1) {
    uVar8 = 3;
    iVar3 = -0xb;
    goto LAB_001058c8;
  }
  iVar3 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 3));
  if (iVar3 == 0) {
    if (*param_1 == 1) {
      __format = (char *)0x0;
      __fd = socket(1,1,0);
      if (__fd < 0) {
        uVar10 = *(undefined8 *)(puVar2 + 0x18);
        puVar7 = (undefined4 *)__errno();
        ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d\n","ais_conn_connect",0x162,uVar10,"ais_conn_connect",
                0x162,param_1,*puVar7);
        iVar3 = -4;
      }
      else {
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
        snprintf((char *)((ulong)&local_e0 | 2),__maxlen,__format);
        ais_log(0xe,3,"%s:%d %s %s chmod\n\n","ais_conn_connect",0x16c,
                *(undefined8 *)(puVar2 + 0x18),"ais_conn_connect");
        iVar3 = chmod((char *)((ulong)&local_e0 | 2),0x1b6);
        if (param_1[0x30] == 0) {
          iVar11 = 0;
          do {
            iVar5 = 0;
            do {
              iVar3 = connect(__fd,&local_e0,0x6e);
              if (iVar3 == 0) goto LAB_00105898;
              ais_log(0xe,3,"%s:%d %s %s  connect rc = %d i = %d\n\n","ais_conn_connect",0x17d,
                      *(undefined8 *)(puVar2 + 0x18),"ais_conn_connect",iVar3,iVar5);
              iVar4 = usleep(25000);
              iVar5 = iVar5 + 1;
            } while (iVar5 != 100);
            piVar6 = (int *)__errno(iVar4);
            if ((*piVar6 != 0x6f) && (*piVar6 != 2)) {
              iVar3 = -6;
              goto LAB_00105764;
            }
            if (iVar11 == 200) {
              iVar3 = -5;
              goto LAB_00105764;
            }
            iVar11 = iVar11 + 1;
            iVar5 = usleep(10000);
          } while (param_1[0x30] == 0);
        }
        else {
          iVar5 = iVar3;
          if (iVar3 == 0) {
LAB_00105898:
            iVar3 = 0;
            param_1[0x32] = __fd;
            *param_1 = 2;
            goto LAB_001058a8;
          }
        }
        piVar6 = (int *)__errno(iVar5);
LAB_00105764:
        ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d\n","ais_conn_connect",0x199,
                *(undefined8 *)(puVar2 + 0x18),"ais_conn_connect",0x199,param_1,iVar3,*piVar6);
      }
    }
    else {
      iVar3 = -3;
    }
  }
  else {
    iVar3 = -2;
  }
LAB_001058a8:
  if (param_1[0x33] == 0) {
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
  }
  uVar9 = 6;
  if (iVar3 != 0) {
    uVar9 = 3;
  }
  uVar8 = (ulong)uVar9;
LAB_001058c8:
  ais_log(0xe,uVar8,"%s:%d %s X %s 0x%p %d\n","ais_conn_connect",0x1aa,
          *(undefined8 *)(puVar2 + uVar8 * 8),"ais_conn_connect",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_conn_send @ 00105940 (fileoff-ish base 00100000)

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
  
  puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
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
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x40),"ais_conn_send",param_1,param_2,
          param_3);
  uVar7 = 3;
  uVar9 = 0xffffffff;
  if (((param_1 == (int *)0x0) || (param_2 == (void *)0x0)) || (param_3 == 0)) goto LAB_00105aa4;
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    uVar9 = 0xfffffff5;
    goto LAB_00105aa4;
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
        goto joined_r0x00105a84;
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
joined_r0x00105a84:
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
LAB_00105aa4:
  ais_log(0xe,uVar7,"%s:%d %s X %s 0x%p 0x%p %d %d\n","ais_conn_send",0x1f5,
          *(undefined8 *)(puVar3 + uVar7 * 8),"ais_conn_send",param_1,param_2,param_3,uVar9);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
}


// ==== FUNC ais_conn_recv @ 00105b68 (fileoff-ish base 00100000)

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
  
  puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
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
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x40),"ais_conn_recv",param_1,param_2,
          param_3,uVar9);
  uVar10 = (undefined4)((ulong)puVar6 >> 0x20);
  if ((((param_1 == (int *)0x0) || (param_2 == (void *)0x0)) || (param_3 == (uint *)0x0)) ||
     (*param_3 == 0)) {
    uVar10 = 0xffffffff;
    uVar7 = 3;
    uVar8 = *(undefined8 *)(puVar3 + 0x18);
    goto joined_r0x00105c4c;
  }
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    uVar10 = 0xfffffff5;
    uVar8 = *(undefined8 *)(puVar3 + 0x18);
    goto joined_r0x00105c4c;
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
    if (iVar4 != 0) goto LAB_00105d44;
LAB_00105d90:
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
  }
  else {
    bVar2 = false;
    uVar12 = 0xfffffffe;
    iVar4 = param_1[0x33];
    if (iVar4 == 0) goto LAB_00105d90;
LAB_00105d44:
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
joined_r0x00105c4c:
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


// ==== FUNC ais_conn_export @ 00105e24 (fileoff-ish base 00100000)

undefined4 ais_conn_export(int *param_1,ulong param_2,int param_3)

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
  undefined8 uVar12;
  iovec local_c0;
  msghdr local_b0;
  ulong local_78;
  ulong local_70;
  undefined8 local_68;
  undefined8 local_60;
  long local_58;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_b0.msg_flags = 0;
  local_b0._52_4_ = 0;
  local_b0.msg_iovlen = 0;
  local_b0.msg_iov = (iovec *)0x0;
  local_b0.msg_controllen = 0;
  local_b0.msg_control = (ulong *)0x0;
  local_b0.msg_namelen = 0;
  local_b0._12_4_ = 0;
  local_b0.msg_name = (void *)0x0;
  local_c0.iov_base = (ulong *)0x0;
  local_c0.iov_len = 0;
  local_70 = 0;
  local_68 = 0;
  local_60 = 0;
  local_78 = param_2;
  ais_log(0xe,6,"%s:%d %s E %s 0x%p 0x%p %d\n","ais_conn_export",0x25c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30),"ais_conn_export",param_1,param_2,
          param_3);
  uVar7 = 3;
  uVar10 = 0xffffffff;
  if (((param_3 == 0) || (param_1 == (int *)0x0)) || (param_2 == 0)) goto LAB_00105ff0;
  if (param_1[0x30] == 1) {
    uVar7 = 3;
    uVar10 = 0xfffffff5;
    goto LAB_00105ff0;
  }
  iVar4 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 3));
  if (iVar4 == 0) {
    if (*param_1 == 2) {
      local_c0.iov_base = &local_78;
      local_b0.msg_iov = &local_c0;
      bVar2 = true;
      local_b0.msg_namelen = 0;
      local_b0._12_4_ = 0;
      local_b0.msg_name = (void *)0x0;
      local_c0.iov_len = 8;
      local_b0.msg_control = &local_70;
      local_b0.msg_iovlen = 1;
      local_b0.msg_controllen = 0x18;
      local_b0.msg_flags = 0;
      local_b0._52_4_ = 0;
      local_68 = 0x100000001;
      local_70 = 0x14;
      local_60 = CONCAT44(local_60._4_4_,(int)param_2);
      uVar9 = 0;
      uVar12 = 0x14;
      uVar10 = 0;
      ais_log(0xe,7,"%s:%d %s %s:%d %d %d %d %d\n","ais_conn_export",0x289,
              *(undefined8 *)(puVar3 + 0x38),"ais_conn_export",0x287,param_2 & 0xffffffff,8,0x18,
              0x14);
      sVar5 = sendmsg(param_1[0x32],&local_b0,0);
      if ((int)sVar5 == 8) {
        uVar10 = 0;
        uVar9 = 0;
        iVar4 = param_1[0x33];
        goto joined_r0x00105fcc;
      }
      uVar11 = *(undefined8 *)(puVar3 + 0x18);
      puVar6 = (undefined4 *)__errno();
      ais_log(0xe,3,"%s:%d %s %s:%d 0x%p %d %d\n","ais_conn_export",0x28e,uVar11,"ais_conn_export",
              0x28e,param_1,CONCAT44(uVar10,(int)sVar5),CONCAT44(uVar9,*puVar6),uVar12);
      uVar10 = 0xfffffffc;
      uVar9 = 0xfffffffc;
      iVar4 = param_1[0x33];
    }
    else {
      uVar10 = 0xfffffffd;
      uVar9 = 0xfffffffd;
      iVar4 = param_1[0x33];
    }
    bVar2 = false;
  }
  else {
    bVar2 = false;
    uVar10 = 0xfffffffe;
    uVar9 = 0xfffffffe;
    iVar4 = param_1[0x33];
  }
joined_r0x00105fcc:
  if (iVar4 == 0) {
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 3));
    uVar9 = uVar10;
  }
  uVar10 = 0;
  if (!bVar2) {
    uVar10 = uVar9;
  }
  uVar8 = 6;
  if (!bVar2) {
    uVar8 = 3;
  }
  uVar7 = (ulong)uVar8;
  param_2 = local_78;
LAB_00105ff0:
  ais_log(0xe,uVar7,"%s:%d %s X %s 0x%p 0x%p %d %d\n","ais_conn_export",0x29d,
          *(undefined8 *)(puVar3 + uVar7 * 8),"ais_conn_export",param_1,param_2,param_3,uVar10);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar10;
}


// ==== FUNC ais_event_queue_event_2_idx @ 001060b4 (fileoff-ish base 00100000)

bool ais_event_queue_event_2_idx(int param_1)

{
  return param_1 != 2 && param_1 != 4;
}


// ==== FUNC ais_event_queue_init @ 001060d0 (fileoff-ish base 00100000)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  local_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  local_80 = 0;
  ais_log(0x10,5,"%s:%d %s E %s 0x%p %d %d %p\n","ais_event_queue_init",0x9e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_event_queue_init",param_1,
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
          goto LAB_00106204;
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
LAB_00106204:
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
        goto LAB_0010623c;
      }
    }
    iVar4 = 0;
    lVar5 = 5;
  }
LAB_0010623c:
  ais_log(0x10,lVar5,"%s:%d %s X %s 0x%p %d %d %p %d\n","ais_event_queue_init",0xfc,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_event_queue_init",param_1,param_2,param_3,param_4
          ,iVar4);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


// ==== FUNC ais_event_queue_deinit @ 00106340 (fileoff-ish base 00100000)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(0x10,5,"%s:%d %s E %s 0x%p\n","ais_event_queue_deinit",0x10d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_event_queue_deinit",param_1);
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
        goto LAB_001064bc;
      }
    }
    iVar3 = 0;
    lVar5 = 5;
  }
LAB_001064bc:
  ais_log(0x10,lVar5,"%s:%d %s X %s 0x%p %d\n","ais_event_queue_deinit",0x13d,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_event_queue_deinit",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_event_queue_signal @ 00106524 (fileoff-ish base 00100000)

int ais_event_queue_signal(byte *param_1)

{
  undefined *puVar1;
  int iVar2;
  long lVar3;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(0x10,5,"%s:%d %s E %s 0x%p\n\n","ais_event_queue_signal",0x14d,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_event_queue_signal",param_1);
  if (param_1 == (byte *)0x0) {
    lVar3 = 3;
    iVar2 = -1;
    goto LAB_001065d0;
  }
  if ((*param_1 & 1) != 0) {
    iVar2 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + 0x98));
    if (iVar2 != 0) {
      lVar3 = 3;
      iVar2 = -2;
      goto LAB_001065d0;
    }
    iVar2 = pthread_cond_signal((pthread_cond_t *)(param_1 + 0xc0));
    pthread_mutex_unlock((pthread_mutex_t *)(param_1 + 0x98));
    if (iVar2 != 0) {
      lVar3 = 3;
      goto LAB_001065d0;
    }
  }
  iVar2 = 0;
  lVar3 = 5;
LAB_001065d0:
  ais_log(0x10,lVar3,"%s:%d %s X %s 0x%p %d\n","ais_event_queue_signal",0x169,
          *(undefined8 *)(puVar1 + lVar3 * 8),"ais_event_queue_signal",param_1,iVar2);
  return iVar2;
}


// ==== FUNC ais_event_queue_enqueue @ 00106618 (fileoff-ish base 00100000)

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
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  ais_log(0x10,6,"%s:%d %s E %s 0x%p 0x%p\n","ais_event_queue_enqueue",0x17a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30),"ais_event_queue_enqueue",param_1,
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


// ==== FUNC ais_event_queue_dequeue @ 0010687c (fileoff-ish base 00100000)

undefined4 ais_event_queue_dequeue(byte *param_1,long param_2,uint param_3)

{
  pthread_mutex_t *__mutex;
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined4 uVar4;
  timespec local_68;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68.tv_sec = 0;
  local_68.tv_nsec = 0;
  ais_log(0x10,6,"%s:%d %s E %s 0x%p 0x%p %d\n","ais_event_queue_dequeue",0x1b5,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30),"ais_event_queue_dequeue",param_1,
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


// ==== FUNC ais_event_queue_pop @ 00106a54 (fileoff-ish base 00100000)

undefined4 ais_event_queue_pop(long param_1,undefined8 param_2)

{
  undefined *puVar1;
  int iVar2;
  undefined4 uVar3;
  long lVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(0x10,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_event_queue_pop",0x79,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_event_queue_pop",param_1,param_2
         );
  if (0 < *(int *)(param_1 + 0x88)) {
    lVar4 = 0;
    do {
      iVar2 = CameraQueueDequeue(*(undefined8 *)(param_1 + 0x38 + lVar4 * 8),param_2);
      if (iVar2 == 0) {
        uVar3 = 0;
        lVar4 = 7;
        goto LAB_00106af8;
      }
      lVar4 = lVar4 + 1;
    } while (lVar4 < *(int *)(param_1 + 0x88));
  }
  uVar3 = 0xffffffff;
  lVar4 = 6;
LAB_00106af8:
  ais_log(0x10,lVar4,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_event_queue_pop",0x86,
          *(undefined8 *)(puVar1 + lVar4 * 8),"ais_event_queue_pop",param_1,param_2,uVar3);
  return uVar3;
}


// ==== FUNC ais_initialize @ 00106b48 (fileoff-ish base 00100000)

undefined8 ais_initialize(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  time_t tVar4;
  undefined8 uVar5;
  long lVar6;
  time_t local_50;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  pthread_mutex_lock((pthread_mutex_t *)&DAT_0010f870);
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  if ((DAT_0010f898 & 1) == 0) {
    memset(&DAT_0010f8a0,0,0x8100);
    local_50 = 0;
    tVar4 = time(&local_50);
    srand((uint)tVar4);
    DAT_001179a0 = rand();
    DAT_0010f588 = 0x400;
    ais_log_init(0,0);
    ais_log(10,5,"%s:%d %s AIS CLIENT START %x\n","ais_initialize",0x49b,
            *(undefined8 *)(puVar2 + 0x28),0x400);
    ais_log(10,5,"%s:%d %s %s:%d %d %d %d %d %d %d %d %d %d %d %d %d\n","ais_initialize",0x4a9,
            *(undefined8 *)(puVar2 + 0x28),"ais_initialize",0x49d,0x1418,0x18,0x10,0x98,0x98,0x168,
            0x10,0x10,0x10,0x10,0x48,0x18);
    if ((param_1 != 0) && (*(int *)(param_1 + 4) != 0)) {
      DAT_0010f588 = *(int *)(param_1 + 4);
    }
    iVar3 = ais_client_create(1);
    if (iVar3 < 0) {
      lVar6 = 3;
      uVar5 = 0x2f;
    }
    else {
      uVar5 = 0;
      lVar6 = 7;
      DAT_0010f898 = 1;
    }
  }
  else {
    ais_client_destroy(0);
    lVar6 = 3;
    uVar5 = 5;
  }
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_0010f870);
  ais_log(10,lVar6,"%s:%d %s X %s | %d\n","ais_initialize",0x4c3,*(undefined8 *)(puVar2 + lVar6 * 8)
          ,"ais_initialize",uVar5);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


// ==== FUNC ais_client_create @ 00106d30 (fileoff-ish base 00100000)

ulong ais_client_create(byte param_1)

{
  long lVar1;
  long lVar2;
  bool bVar3;
  undefined *puVar4;
  int iVar5;
  __pid_t _Var6;
  int iVar7;
  size_t __maxlen;
  size_t __maxlen_00;
  size_t __maxlen_01;
  code *__format;
  char *pcVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  ulong uVar11;
  long lVar12;
  undefined8 *puVar13;
  long *plVar14;
  uint *puVar15;
  long lVar16;
  undefined1 *puVar17;
  ulong uVar18;
  int local_174;
  undefined8 local_170;
  undefined8 uStack_168;
  undefined8 local_160;
  ulong local_158;
  char local_150 [216];
  long local_78;
  
  puVar4 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar2 = tpidr_el0;
  local_78 = *(long *)(lVar2 + 0x28);
  ais_log(10,5,"%s:%d %s E %s\n","ais_client_create",0x399,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_client_create");
  ais_log(10,7,"%s:%d %s E %s\n","ais_client_alloc",0xee,*(undefined8 *)(puVar4 + 0x38),
          "ais_client_alloc");
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001179a4);
  uVar11 = 0;
  puVar17 = &DAT_0010fca6;
  do {
    plVar14 = (long *)(puVar17 + -0x406);
    if (*plVar14 == 0) {
      lVar12 = 7;
      ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_init",0xad,*(undefined8 *)(puVar4 + 0x38),
              "ais_client_init",plVar14);
      ais_conn_init(puVar17 + -0x3de);
      pthread_mutex_init((pthread_mutex_t *)(puVar17 + -0x23e),(pthread_mutexattr_t *)0x0);
      ais_conn_init(puVar17 + -0x30e);
      pthread_mutex_init((pthread_mutex_t *)(puVar17 + -0x216),(pthread_mutexattr_t *)0x0);
      ais_conn_init(puVar17 + -0x1ee);
      *(undefined8 *)(puVar17 + -0x26) = 0;
      *(undefined8 *)(puVar17 + -0x2e) = 0;
      *(undefined8 *)(puVar17 + -0x116) = 0;
      *(undefined8 *)(puVar17 + -0x11e) = 0;
      *(undefined8 *)(puVar17 + -0x106) = 0;
      *(undefined8 *)(puVar17 + -0x10e) = 0;
      *(undefined8 *)(puVar17 + -0xf6) = 0;
      *(undefined8 *)(puVar17 + -0xfe) = 0;
      *(undefined8 *)(puVar17 + -0xe6) = 0;
      *(undefined8 *)(puVar17 + -0xee) = 0;
      *(undefined8 *)(puVar17 + -0xd6) = 0;
      *(undefined8 *)(puVar17 + -0xde) = 0;
      *(undefined8 *)(puVar17 + -0xc6) = 0;
      *(undefined8 *)(puVar17 + -0xce) = 0;
      *(undefined8 *)(puVar17 + -0xb6) = 0;
      *(undefined8 *)(puVar17 + -0xbe) = 0;
      *(undefined8 *)(puVar17 + -0xa6) = 0;
      *(undefined8 *)(puVar17 + -0xae) = 0;
      *(undefined8 *)(puVar17 + -0x96) = 0;
      *(undefined8 *)(puVar17 + -0x9e) = 0;
      *(undefined8 *)(puVar17 + -0x86) = 0;
      *(undefined8 *)(puVar17 + -0x8e) = 0;
      *(undefined8 *)(puVar17 + -0x76) = 0;
      *(undefined8 *)(puVar17 + -0x7e) = 0;
      *(undefined8 *)(puVar17 + -0x66) = 0;
      *(undefined8 *)(puVar17 + -0x6e) = 0;
      *(undefined8 *)(puVar17 + -0x56) = 0;
      *(undefined8 *)(puVar17 + -0x5e) = 0;
      *(undefined8 *)(puVar17 + -0x46) = 0;
      *(undefined8 *)(puVar17 + -0x4e) = 0;
      *(undefined8 *)(puVar17 + -0x36) = 0;
      *(undefined8 *)(puVar17 + -0x3e) = 0;
      puVar17[-0x1e] = 0;
      puVar17[-0x1d] = 0;
      *(undefined8 *)(puVar17 + -0xe) = 0;
      *(undefined8 *)(puVar17 + -0x16) = 0;
      *(undefined4 *)(puVar17 + -6) = 0;
      puVar17[-2] = 0;
      puVar17[-1] = 0;
      *puVar17 = 0;
      ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_init",199,*(undefined8 *)(puVar4 + 0x38),
              "ais_client_init",plVar14);
      *plVar14 = -1;
      goto LAB_00106efc;
    }
    uVar11 = uVar11 + 1;
    puVar17 = puVar17 + 0x408;
  } while (uVar11 != 0x20);
  lVar12 = 4;
  uVar11 = 0xffffffff;
LAB_00106efc:
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_001179a4);
  ais_log(10,lVar12,"%s:%d %s X %s %d\n","ais_client_alloc",0x102,
          *(undefined8 *)(puVar4 + lVar12 * 8),"ais_client_alloc",uVar11 & 0xffffffff);
  if ((int)uVar11 < 0) {
    iVar5 = 0;
    lVar12 = 3;
    goto LAB_00107690;
  }
  lVar12 = (uVar11 & 0xffffffff) * 0x408;
  puVar13 = &DAT_0010f8a0 + (uVar11 & 0xffffffff) * 0x81;
  (&DAT_0010fca5)[lVar12] = param_1 & 1;
  local_150[0xb8] = '\0';
  local_150[0xb9] = '\0';
  local_150[0xba] = '\0';
  local_150[0xbb] = '\0';
  local_150[0xbc] = '\0';
  local_150[0xbd] = '\0';
  local_150[0xbe] = '\0';
  local_150[0xbf] = '\0';
  local_150[0xb0] = '\0';
  local_150[0xb1] = '\0';
  local_150[0xb2] = '\0';
  local_150[0xb3] = '\0';
  local_150[0xb4] = '\0';
  local_150[0xb5] = '\0';
  local_150[0xb6] = '\0';
  local_150[0xb7] = '\0';
  local_150[200] = '\0';
  local_150[0xc9] = '\0';
  local_150[0xca] = '\0';
  local_150[0xcb] = '\0';
  local_150[0xcc] = '\0';
  local_150[0xcd] = '\0';
  local_150[0xce] = '\0';
  local_150[0xcf] = '\0';
  local_150[0xc0] = '\0';
  local_150[0xc1] = '\0';
  local_150[0xc2] = '\0';
  local_150[0xc3] = '\0';
  local_150[0xc4] = '\0';
  local_150[0xc5] = '\0';
  local_150[0xc6] = '\0';
  local_150[199] = '\0';
  local_150[0x98] = '\0';
  local_150[0x99] = '\0';
  local_150[0x9a] = '\0';
  local_150[0x9b] = '\0';
  local_150[0x9c] = '\0';
  local_150[0x9d] = '\0';
  local_150[0x9e] = '\0';
  local_150[0x9f] = '\0';
  local_150[0x90] = '\0';
  local_150[0x91] = '\0';
  local_150[0x92] = '\0';
  local_150[0x93] = '\0';
  local_150[0x94] = '\0';
  local_150[0x95] = '\0';
  local_150[0x96] = '\0';
  local_150[0x97] = '\0';
  local_150[0xa8] = '\0';
  local_150[0xa9] = '\0';
  local_150[0xaa] = '\0';
  local_150[0xab] = '\0';
  local_150[0xac] = '\0';
  local_150[0xad] = '\0';
  local_150[0xae] = '\0';
  local_150[0xaf] = '\0';
  local_150[0xa0] = '\0';
  local_150[0xa1] = '\0';
  local_150[0xa2] = '\0';
  local_150[0xa3] = '\0';
  local_150[0xa4] = '\0';
  local_150[0xa5] = '\0';
  local_150[0xa6] = '\0';
  local_150[0xa7] = '\0';
  uVar18 = uVar11 & 0xffffffff;
  local_150[0x78] = '\0';
  local_150[0x79] = '\0';
  local_150[0x7a] = '\0';
  local_150[0x7b] = '\0';
  local_150[0x7c] = '\0';
  local_150[0x7d] = '\0';
  local_150[0x7e] = '\0';
  local_150[0x7f] = '\0';
  local_150[0x70] = '\0';
  local_150[0x71] = '\0';
  local_150[0x72] = '\0';
  local_150[0x73] = '\0';
  local_150[0x74] = '\0';
  local_150[0x75] = '\0';
  local_150[0x76] = '\0';
  local_150[0x77] = '\0';
  local_150[0x88] = '\0';
  local_150[0x89] = '\0';
  local_150[0x8a] = '\0';
  local_150[0x8b] = '\0';
  local_150[0x8c] = '\0';
  local_150[0x8d] = '\0';
  local_150[0x8e] = '\0';
  local_150[0x8f] = '\0';
  local_150[0x80] = '\0';
  local_150[0x81] = '\0';
  local_150[0x82] = '\0';
  local_150[0x83] = '\0';
  local_150[0x84] = '\0';
  local_150[0x85] = '\0';
  local_150[0x86] = '\0';
  local_150[0x87] = '\0';
  local_150[0x68] = '\0';
  local_150[0x69] = '\0';
  local_150[0x6a] = '\0';
  local_150[0x6b] = '\0';
  local_150[0x6c] = '\0';
  local_150[0x6d] = '\0';
  local_150[0x6e] = '\0';
  local_150[0x6f] = '\0';
  local_150[0x60] = '\0';
  local_150[0x61] = '\0';
  local_150[0x62] = '\0';
  local_150[99] = '\0';
  local_150[100] = '\0';
  local_150[0x65] = '\0';
  local_150[0x66] = '\0';
  local_150[0x67] = '\0';
  local_150[0x48] = '\0';
  local_150[0x49] = '\0';
  local_150[0x4a] = '\0';
  local_150[0x4b] = '\0';
  local_150[0x4c] = '\0';
  local_150[0x4d] = '\0';
  local_150[0x4e] = '\0';
  local_150[0x4f] = '\0';
  local_150[0x40] = '\0';
  local_150[0x41] = '\0';
  local_150[0x42] = '\0';
  local_150[0x43] = '\0';
  local_150[0x44] = '\0';
  local_150[0x45] = '\0';
  local_150[0x46] = '\0';
  local_150[0x47] = '\0';
  local_150[0x58] = '\0';
  local_150[0x59] = '\0';
  local_150[0x5a] = '\0';
  local_150[0x5b] = '\0';
  local_150[0x5c] = '\0';
  local_150[0x5d] = '\0';
  local_150[0x5e] = '\0';
  local_150[0x5f] = '\0';
  local_150[0x50] = '\0';
  local_150[0x51] = '\0';
  local_150[0x52] = '\0';
  local_150[0x53] = '\0';
  local_150[0x54] = '\0';
  local_150[0x55] = '\0';
  local_150[0x56] = '\0';
  local_150[0x57] = '\0';
  local_150[0x28] = '\0';
  local_150[0x29] = '\0';
  local_150[0x2a] = '\0';
  local_150[0x2b] = '\0';
  local_150[0x2c] = '\0';
  local_150[0x2d] = '\0';
  local_150[0x2e] = '\0';
  local_150[0x2f] = '\0';
  local_150[0x20] = '\0';
  local_150[0x21] = '\0';
  local_150[0x22] = '\0';
  local_150[0x23] = '\0';
  local_150[0x24] = '\0';
  local_150[0x25] = '\0';
  local_150[0x26] = '\0';
  local_150[0x27] = '\0';
  local_150[0x38] = '\0';
  local_150[0x39] = '\0';
  local_150[0x3a] = '\0';
  local_150[0x3b] = '\0';
  local_150[0x3c] = '\0';
  local_150[0x3d] = '\0';
  local_150[0x3e] = '\0';
  local_150[0x3f] = '\0';
  local_150[0x30] = '\0';
  local_150[0x31] = '\0';
  local_150[0x32] = '\0';
  local_150[0x33] = '\0';
  local_150[0x34] = '\0';
  local_150[0x35] = '\0';
  local_150[0x36] = '\0';
  local_150[0x37] = '\0';
  local_150[8] = '\0';
  local_150[9] = '\0';
  local_150[10] = '\0';
  local_150[0xb] = '\0';
  local_150[0xc] = '\0';
  local_150[0xd] = '\0';
  local_150[0xe] = '\0';
  local_150[0xf] = '\0';
  local_150[0] = '\0';
  local_150[1] = '\0';
  local_150[2] = '\0';
  local_150[3] = '\0';
  local_150[4] = '\0';
  local_150[5] = '\0';
  local_150[6] = '\0';
  local_150[7] = '\0';
  local_150[0x18] = '\0';
  local_150[0x19] = '\0';
  local_150[0x1a] = '\0';
  local_150[0x1b] = '\0';
  local_150[0x1c] = '\0';
  local_150[0x1d] = '\0';
  local_150[0x1e] = '\0';
  local_150[0x1f] = '\0';
  local_150[0x10] = '\0';
  local_150[0x11] = '\0';
  local_150[0x12] = '\0';
  local_150[0x13] = '\0';
  local_150[0x14] = '\0';
  local_150[0x15] = '\0';
  local_150[0x16] = '\0';
  local_150[0x17] = '\0';
  uStack_168 = 0;
  local_170 = 0;
  local_158 = 0;
  local_160 = 0;
  local_174 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_exchange",0x341,*(undefined8 *)(puVar4 + 0x38),
          "ais_client_exchange",puVar13);
  iVar5 = ais_conn_open(local_150,0,1);
  if (iVar5 == 0) {
    iVar5 = ais_conn_connect(local_150);
    if (iVar5 != 0) {
      iVar5 = -2;
      goto LAB_00107048;
    }
    local_170 = DAT_00103868;
    _Var6 = getpid();
    uStack_168 = CONCAT44(_Var6,DAT_001179a0);
    local_160 = CONCAT44(0x400,DAT_0010f588);
    local_174 = 0x20;
    local_158 = (ulong)CONCAT14((&DAT_0010fca5)[lVar12],(int)local_158);
    iVar5 = ais_conn_send(local_150,&local_170,0x20);
    if (iVar5 != 0) {
      iVar5 = -3;
      goto LAB_00107048;
    }
    iVar7 = ais_conn_recv(local_150,&local_170,&local_174,0xfa);
    bVar3 = false;
    iVar5 = -4;
    lVar12 = 3;
    if ((iVar7 == 0) && (local_174 != 0)) {
      if ((int)local_158 == 0) {
        if (DAT_0010f588 != local_160._4_4_) {
          ais_log(10,4,
                  "%s:%d %s API version of Server(%x) is different but still compatible with that of APP(%x), please upgrade soon\n"
                  ,"ais_client_exchange",0x377,*(undefined8 *)(puVar4 + 0x20));
        }
        bVar3 = false;
        iVar5 = -6;
        lVar12 = 3;
        if ((-1 < (int)local_170) && (0 < local_170._4_4_)) {
          lVar12 = uVar18 * 0x408;
          *(undefined8 *)(lVar12 + 0x10f8b0) = uStack_168;
          *(undefined8 *)(&DAT_0010f8a8 + lVar12) = local_170;
          uVar9 = *(undefined8 *)(puVar4 + 0x30);
          *(ulong *)(lVar12 + 0x10f8c0) = local_158;
          *(undefined8 *)(lVar12 + 0x10f8b8) = local_160;
          ais_log(10,6,"%s:%d %s %s:%d %d %d\n","ais_client_exchange",0x382,uVar9,
                  "ais_client_exchange",0x382,(int)local_170,local_170._4_4_);
          iVar5 = 0;
          bVar3 = true;
          lVar12 = 7;
        }
      }
      else {
        ais_log(10,3,"%s:%d %s Connection exchange with server failed with result=%d\n",
                "ais_client_exchange",0x36a,*(undefined8 *)(puVar4 + 0x18));
        if ((int)local_158 == 4) {
          ais_log(10,3,"%s:%d %s Version mismatch error: ver_client=%x, ver_app=%x, ver_server=%x\n"
                  ,"ais_client_exchange",0x36f,*(undefined8 *)(puVar4 + 0x18),0x400,DAT_0010f588,
                  local_160._4_4_);
        }
        lVar12 = 3;
        bVar3 = false;
        iVar5 = -5;
      }
    }
  }
  else {
    iVar5 = -1;
LAB_00107048:
    bVar3 = false;
    lVar12 = 3;
  }
  ais_conn_close(local_150);
  iVar7 = iVar5;
  ais_log(10,lVar12,"%s:%d %s X %s 0x%p %d\n","ais_client_exchange",0x389,
          *(undefined8 *)(puVar4 + lVar12 * 8),"ais_client_exchange",puVar13,iVar5);
  if (bVar3) {
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_create_main_conn",0x14f,
            *(undefined8 *)(puVar4 + 0x38),"ais_client_create_main_conn",puVar13,iVar7);
    puVar15 = (uint *)(&DAT_0010f8a8 + uVar18 * 0x408);
    lVar12 = uVar18 * 0x408 + 0x10f8c8;
    iVar5 = ais_conn_open(lVar12,*puVar15 + 1,1);
    if (iVar5 == 0) {
      iVar5 = ais_conn_connect(lVar12);
      if (iVar5 != 0) goto LAB_001070f0;
      lVar12 = 7;
    }
    else {
      iVar5 = -1;
LAB_001070f0:
      ais_conn_close(lVar12);
      lVar12 = 3;
    }
    iVar7 = iVar5;
    ais_log(10,lVar12,"%s:%d %s X %s 0x%p %d\n","ais_client_create_main_conn",0x162,
            *(undefined8 *)(puVar4 + lVar12 * 8),"ais_client_create_main_conn",puVar13,iVar5);
    if (iVar5 == 0) {
      ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_create_event_conn",0x288,
              *(undefined8 *)(puVar4 + 0x38),"ais_client_create_event_conn",puVar13,iVar7);
      lVar12 = uVar18 * 0x408 + 0x10fab8;
      iVar5 = ais_conn_open(lVar12,*puVar15,1);
      if (iVar5 == 0) {
        iVar5 = ais_conn_connect(lVar12);
        if (iVar5 != 0) {
          iVar5 = -2;
          goto LAB_00107488;
        }
        lVar1 = uVar18 * 0x408 + 0x10fb88;
        iVar5 = ais_event_queue_init(lVar1,2,0x3c,PTR_ais_event_queue_event_2_idx_0010e238);
        if (iVar5 != 0) {
          iVar5 = -3;
          goto LAB_00107488;
        }
        pcVar8 = "%s:%d %s E %s 0x%p\n";
        local_150[8] = '\0';
        local_150[9] = '\0';
        local_150[10] = '\0';
        local_150[0xb] = '\0';
        local_150[0xc] = '\0';
        local_150[0xd] = '\0';
        local_150[0xe] = '\0';
        local_150[0xf] = '\0';
        local_150[0] = '\0';
        local_150[1] = '\0';
        local_150[2] = '\0';
        local_150[3] = '\0';
        local_150[4] = '\0';
        local_150[5] = '\0';
        local_150[6] = '\0';
        local_150[7] = '\0';
        local_150[0x18] = '\0';
        local_150[0x19] = '\0';
        local_150[0x1a] = '\0';
        local_150[0x1b] = '\0';
        local_150[0x1c] = '\0';
        local_150[0x1d] = '\0';
        local_150[0x1e] = '\0';
        local_150[0x1f] = '\0';
        local_150[0x10] = '\0';
        local_150[0x11] = '\0';
        local_150[0x12] = '\0';
        local_150[0x13] = '\0';
        local_150[0x14] = '\0';
        local_150[0x15] = '\0';
        local_150[0x16] = '\0';
        local_150[0x17] = '\0';
        ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_create_event_thread",0x217,
                *(undefined8 *)(puVar4 + 0x38),"ais_client_create_event_thread",puVar13);
        snprintf(local_150,__maxlen,pcVar8,"ais_c_evnt_recv_%d",(ulong)*puVar15);
        __format = ais_client_event_recv_thread;
        iVar5 = CameraCreateThread(1,0,ais_client_event_recv_thread,puVar13,0,local_150,
                                   &DAT_0010fc78 + uVar18 * 0x408);
        if (iVar5 == 0) {
          snprintf(local_150,__maxlen_00,(char *)__format,"ais_c_evnt_cb_%d",(ulong)*puVar15);
          iVar5 = CameraCreateThread(1,0,ais_client_event_cb_thread,puVar13,0,local_150,
                                     &DAT_0010fc80 + uVar18 * 0x408);
          if (iVar5 != 0) {
            uVar10 = *(undefined8 *)(puVar4 + 0x18);
            uVar9 = 0x235;
            goto LAB_0010743c;
          }
          lVar16 = 7;
        }
        else {
          uVar10 = *(undefined8 *)(puVar4 + 0x18);
          uVar9 = 0x223;
LAB_0010743c:
          lVar16 = 3;
          ais_log(10,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_client_create_event_thread",
                  uVar9,uVar10,iVar5);
        }
        iVar7 = iVar5;
        ais_log(10,lVar16,"%s:%d %s X %s 0x%p %d\n","ais_client_create_event_thread",0x23b,
                *(undefined8 *)(puVar4 + lVar16 * 8),"ais_client_create_event_thread",puVar13,iVar5)
        ;
        if (iVar5 != 0) {
          ais_event_queue_deinit(lVar1);
          iVar5 = -4;
          goto LAB_00107488;
        }
        lVar12 = 7;
        iVar5 = 0;
      }
      else {
        iVar5 = -1;
LAB_00107488:
        ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_destroy_event_thread",0x249,
                *(undefined8 *)(puVar4 + 0x38),"ais_client_destroy_event_thread",puVar13,iVar7);
        if (*(long *)(&DAT_0010fc78 + uVar18 * 0x408) != 0) {
          (&DAT_0010fc88)[uVar18 * 0x408] = 1;
        }
        if (*(long *)(&DAT_0010fc80 + uVar18 * 0x408) != 0) {
          (&DAT_0010fc89)[uVar18 * 0x408] = 1;
        }
        ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_destroy_event_thread",0x254,
                *(undefined8 *)(puVar4 + 0x38),"ais_client_destroy_event_thread",puVar13,iVar7);
        ais_conn_close(lVar12);
        lVar12 = 3;
      }
      iVar7 = iVar5;
      ais_log(10,lVar12,"%s:%d %s X %s 0x%p %d\n","ais_client_create_event_conn",0x2b0,
              *(undefined8 *)(puVar4 + lVar12 * 8),"ais_client_create_event_conn",puVar13,iVar5);
      if ((iVar5 == 0) && ((param_1 & 1) != 0)) {
        pcVar8 = "%s:%d %s E %s\n";
        (&DAT_0010fca4)[uVar18 * 0x408] = 0;
        local_150[8] = '\0';
        local_150[9] = '\0';
        local_150[10] = '\0';
        local_150[0xb] = '\0';
        local_150[0xc] = '\0';
        local_150[0xd] = '\0';
        local_150[0xe] = '\0';
        local_150[0xf] = '\0';
        local_150[0] = '\0';
        local_150[1] = '\0';
        local_150[2] = '\0';
        local_150[3] = '\0';
        local_150[4] = '\0';
        local_150[5] = '\0';
        local_150[6] = '\0';
        local_150[7] = '\0';
        local_150[0x18] = '\0';
        local_150[0x19] = '\0';
        local_150[0x1a] = '\0';
        local_150[0x1b] = '\0';
        local_150[0x1c] = '\0';
        local_150[0x1d] = '\0';
        local_150[0x1e] = '\0';
        local_150[0x1f] = '\0';
        local_150[0x10] = '\0';
        local_150[0x11] = '\0';
        local_150[0x12] = '\0';
        local_150[0x13] = '\0';
        local_150[0x14] = '\0';
        local_150[0x15] = '\0';
        local_150[0x16] = '\0';
        local_150[0x17] = '\0';
        DAT_0010f58c = (int)uVar11;
        ais_log(10,7,"%s:%d %s E %s\n","ais_client_create_health_thread",799,
                *(undefined8 *)(puVar4 + 0x38),"ais_client_create_health_thread");
        snprintf(local_150,__maxlen_01,pcVar8,"c_health");
        iVar5 = CameraCreateThread(1,0,ais_client_health_thread,0,0,local_150,&DAT_001179d0);
        if (iVar5 != 0) {
          ais_log(10,3,"%s:%d %s CameraCreateThread rc = %d\n","ais_client_create_health_thread",
                  0x32b,*(undefined8 *)(puVar4 + 0x18),iVar5);
          ais_log(10,3,"%s:%d %s X %s %d\n","ais_client_create_health_thread",0x32f,
                  *(undefined8 *)(puVar4 + 0x18),"ais_client_create_health_thread",iVar5);
          goto LAB_00107678;
        }
        ais_log(10,7,"%s:%d %s X %s %d\n","ais_client_create_health_thread",0x32f,
                *(undefined8 *)(puVar4 + 0x38),"ais_client_create_health_thread",0,iVar7);
        iVar5 = ais_health_signal(puVar13);
      }
      goto LAB_00107674;
    }
  }
  else {
LAB_00107674:
    if (iVar5 == 0) {
      lVar12 = 7;
      goto LAB_00107690;
    }
  }
LAB_00107678:
  ais_client_free(uVar11 & 0xffffffff);
  lVar12 = 3;
  uVar11 = 0xffffffff;
LAB_00107690:
  ais_log(10,lVar12,"%s:%d %s X %s %d %d\n","ais_client_create",0x3d2,
          *(undefined8 *)(puVar4 + lVar12 * 8),"ais_client_create",uVar11 & 0xffffffff,iVar5);
  if (*(long *)(lVar2 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar11 & 0xffffffff;
}


// ==== FUNC ais_client_destroy @ 00107708 (fileoff-ish base 00100000)

int ais_client_destroy(uint param_1)

{
  long *plVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  uint uVar6;
  long lVar7;
  long lVar8;
  ulong uVar9;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(10,5,"%s:%d %s E %s %d\n","ais_client_destroy",0x3e3,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x28),"ais_client_destroy",param_1);
  if (0x1f < param_1) {
    lVar7 = 3;
    iVar3 = -1;
    goto LAB_00107b5c;
  }
  lVar7 = (ulong)param_1 * 0x408;
  plVar5 = &DAT_0010f8a0 + (ulong)param_1 * 0x81;
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001179a4);
  if ((&DAT_0010fca6)[lVar7] == '\0') {
    uVar9 = (ulong)param_1;
    (&DAT_0010fca6)[lVar7] = 1;
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_001179a4);
    if ((*plVar5 != 0) && (*plVar5 != -1)) {
      ais_close(*plVar5);
      *plVar5 = -1;
    }
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_destroy_event_conn",0x2be,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_event_conn",plVar5);
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_destroy_event_thread",0x249,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_event_thread",plVar5);
    if (*(long *)(&DAT_0010fc78 + uVar9 * 0x408) != 0) {
      (&DAT_0010fc88)[uVar9 * 0x408] = 1;
    }
    if (*(long *)(&DAT_0010fc80 + uVar9 * 0x408) != 0) {
      (&DAT_0010fc89)[uVar9 * 0x408] = 1;
    }
    plVar1 = (long *)(&DAT_0010fc80 + uVar9 * 0x408);
    ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_destroy_event_thread",0x254,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_event_thread",plVar5);
    ais_conn_close(uVar9 * 0x408 + 0x10fab8);
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_release_event_thread",0x262,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_release_event_thread",plVar5);
    lVar4 = *(long *)(&DAT_0010fc78 + uVar9 * 0x408);
    lVar7 = uVar9 * 0x408 + 0x10fb88;
    if (lVar4 != 0) {
      iVar3 = CameraJoinThread(lVar4,0);
      if (iVar3 != 0) {
        ais_log(10,3,"%s:%d %s CameraJoinThread failed\n","ais_client_release_event_thread",0x274,
                *(undefined8 *)(puVar2 + 0x18));
      }
      *(long *)(&DAT_0010fc78 + uVar9 * 0x408) = 0;
    }
    if (*plVar1 != 0) {
      iVar3 = ais_event_queue_signal(lVar7);
      if (iVar3 != 0) {
        ais_log(10,3,"%s:%d %s ais_event_queue_signal failed\n","ais_client_release_event_thread",
                0x26e,*(undefined8 *)(puVar2 + 0x18));
      }
      iVar3 = CameraJoinThread(*plVar1,0);
      if (iVar3 != 0) {
        ais_log(10,3,"%s:%d %s CameraJoinThread failed\n","ais_client_release_event_thread",0x274,
                *(undefined8 *)(puVar2 + 0x18));
      }
      *plVar1 = 0;
    }
    ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_release_event_thread",0x27a,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_release_event_thread",plVar5);
    ais_event_queue_deinit(lVar7);
    ais_log(10,7,"%s:%d %s X %s 0x%p %d\n","ais_client_destroy_event_conn",0x2c9,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_event_conn",plVar5,0);
    lVar7 = uVar9 * 0x408;
    (&DAT_0010fca5)[lVar7] = 0;
    (&DAT_0010fca0)[uVar9 * 0x102] = 0;
    (&DAT_0010fca4)[lVar7] = 0;
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_destroy_work_conn",0x1b0,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_work_conn",plVar5);
    if (*(int *)(&DAT_0010f8ac + lVar7) < 3) {
LAB_00107a9c:
      iVar3 = 0;
      lVar7 = 7;
    }
    else {
      lVar8 = 1;
      lVar4 = uVar9 * 0x408 + 0x10f998;
      do {
        iVar3 = ais_conn_close(lVar4);
        lVar8 = lVar8 + 1;
        lVar4 = lVar4 + 0xd0;
      } while (lVar8 < (long)*(int *)(&DAT_0010f8ac + lVar7) + -1);
      if (iVar3 == 0) goto LAB_00107a9c;
      lVar7 = 3;
    }
    ais_log(10,lVar7,"%s:%d %s X %s 0x%p %d\n","ais_client_destroy_work_conn",0x1b8,
            *(undefined8 *)(puVar2 + lVar7 * 8),"ais_client_destroy_work_conn",plVar5,iVar3);
    ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_destroy_main_conn",0x170,
            *(undefined8 *)(puVar2 + 0x38),"ais_client_destroy_main_conn",plVar5);
    iVar3 = ais_conn_close(uVar9 * 0x408 + 0x10f8c8);
    lVar7 = 3;
    uVar6 = 7;
    if (iVar3 != 0) {
      uVar6 = 3;
    }
    ais_log(10,(ulong)uVar6,"%s:%d %s X %s 0x%p %d\n","ais_client_destroy_main_conn",0x175,
            *(undefined8 *)(puVar2 + (ulong)uVar6 * 8),"ais_client_destroy_main_conn",plVar5,iVar3);
    iVar3 = ais_client_free(param_1);
    if (iVar3 != 0) goto LAB_00107b5c;
  }
  else {
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_001179a4);
  }
  iVar3 = 0;
  lVar7 = 7;
LAB_00107b5c:
  ais_log(10,lVar7,"%s:%d %s X %s %d %d\n","ais_client_destroy",0x410,
          *(undefined8 *)(puVar2 + lVar7 * 8),"ais_client_destroy",param_1,iVar3);
  return iVar3;
}


// ==== FUNC ais_uninitialize @ 00107bb4 (fileoff-ish base 00100000)

int ais_uninitialize(void)

{
  undefined *puVar1;
  int iVar2;
  uint uVar3;
  
  pthread_mutex_lock((pthread_mutex_t *)&DAT_0010f870);
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  if (DAT_0010f898 == '\x01') {
    DAT_0010f898 = '\0';
    ais_log(10,7,"%s:%d %s E %s\n","ais_uninitialize",0x4da,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_uninitialize");
    iVar2 = ais_client_destroy(DAT_0010f58c);
    uVar3 = 7;
    if (iVar2 != 0) {
      uVar3 = 3;
    }
    DAT_0010f58c = 0xffffffff;
    ais_log(10,(ulong)uVar3,"%s:%d %s X %s | %d\n","ais_uninitialize",0x4e0,
            *(undefined8 *)(puVar1 + (ulong)uVar3 * 8),"ais_uninitialize",iVar2);
    ais_log_uninit();
  }
  else {
    iVar2 = 0xd;
  }
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_0010f870);
  return iVar2;
}


// ==== FUNC ais_query_inputs @ 00107ca0 (fileoff-ish base 00100000)

int ais_query_inputs(void *param_1,uint param_2,uint *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 uVar4;
  long lVar5;
  undefined8 *puVar6;
  uint uVar7;
  undefined1 auStack_1480 [8];
  uint local_1478;
  uint uStack_1474;
  undefined1 auStack_146c [5120];
  uint local_6c;
  long local_68;
  
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  memset(auStack_1480,0,0x1418);
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  if (param_3 == (uint *)0x0) {
    ais_log(10,7,"%s:%d %s E %s 0x%p %d 0x%p | %d\n","ais_query_inputs",0x519,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_query_inputs",param_1,param_2,
            0,0);
    uVar7 = 0;
    puVar6 = (undefined8 *)(puVar2 + 0x18);
    iVar3 = 0xe;
    uVar4 = 3;
    goto LAB_00107e54;
  }
  ais_log(10,7,"%s:%d %s E %s 0x%p %d 0x%p | %d\n","ais_query_inputs",0x519,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_query_inputs",param_1,param_2,
          param_3,*param_3);
  lVar5 = (long)DAT_0010f58c;
  memset(auStack_1480,0,0x1418);
  local_1478 = (uint)(param_1 != (void *)0x0);
  uStack_1474 = param_2;
  if (param_1 == (void *)0x0) {
    iVar3 = ais_client_process_cmd(&DAT_0010f8a0 + lVar5 * 0x81,auStack_1480,0x1418,0x1418,0xfa);
    if (iVar3 == 0) goto LAB_00107e40;
LAB_00107e2c:
    puVar6 = (undefined8 *)(puVar2 + 0x18);
    uVar4 = 3;
  }
  else {
    __memcpy_chk(auStack_146c,param_1,(ulong)param_2 * 0x140,0x1404);
    iVar3 = ais_client_process_cmd(&DAT_0010f8a0 + lVar5 * 0x81,auStack_1480,0x1418,0x1418,0xfa);
    if (iVar3 != 0) goto LAB_00107e2c;
    memcpy(param_1,auStack_146c,(ulong)local_6c * 0x140);
LAB_00107e40:
    iVar3 = 0;
    puVar6 = (undefined8 *)(puVar2 + 0x38);
    uVar4 = 7;
    *param_3 = local_6c;
  }
  uVar7 = *param_3;
LAB_00107e54:
  ais_log(10,uVar4,"%s:%d %s X %s 0x%p %d 0x%p | %d %d\n","ais_query_inputs",0x53d,*puVar6,
          "ais_query_inputs",param_1,param_2,param_3,uVar7,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_client_process_cmd @ 00107ecc (fileoff-ish base 00100000)

uint ais_client_process_cmd
               (long *param_1,uint *param_2,undefined4 param_3,int param_4,undefined4 param_5)

{
  long *plVar1;
  long lVar2;
  undefined *puVar3;
  int iVar4;
  uint uVar5;
  ulong uVar6;
  long lVar7;
  uint uVar8;
  uint *puVar9;
  undefined4 uVar11;
  undefined8 uVar10;
  undefined4 uVar12;
  int local_74;
  uint local_70;
  int local_6c;
  long local_68;
  
  puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  uVar5 = *param_2;
  puVar9 = param_2;
  uVar12 = param_3;
  local_6c = param_4;
  ais_log(10,7,"%s:%d %s E %s 0x%p 0x%p %d %d\n","ais_client_process_cmd",0x426,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_client_process_cmd",param_1,
          param_2,param_3,param_4);
  uVar11 = (undefined4)((ulong)puVar9 >> 0x20);
  iVar4 = pthread_mutex_lock((pthread_mutex_t *)(param_1 + (ulong)(uVar5 == 10) * 5 + 0x39));
  if (iVar4 != 0) {
    uVar8 = 0x2a;
    goto LAB_00107fd0;
  }
  if ((*param_1 == -1) && ((0x10 < uVar5 || ((1 << (ulong)(uVar5 & 0x1f) & 0x10003U) == 0)))) {
    ais_log(10,4,"%s:%d %s %s:%d: client may have already exited before cmd %d\n\n",
            "ais_client_process_cmd",0x436,*(undefined8 *)(puVar3 + 0x20),"ais_client_process_cmd",
            0x436,uVar5,uVar12,param_4);
    uVar8 = 0xd;
    goto LAB_00107fd0;
  }
  plVar1 = param_1 + (ulong)(uVar5 == 10) * 0x1a + 5;
  iVar4 = ais_conn_send(plVar1,param_2,param_3);
  if (iVar4 == 0) {
    if (uVar5 != 5) {
LAB_00108128:
      iVar4 = ais_conn_recv(plVar1,param_2,&local_6c,param_5);
      uVar8 = 1;
      if ((iVar4 == 0) && (local_6c != 0)) {
        if (uVar5 == *param_2) {
          uVar8 = param_2[1];
        }
        else {
          ais_log(10,2,"%s:%d %s %s:%d %d %d\n","ais_client_process_cmd",0x46a,
                  *(undefined8 *)(puVar3 + 0x10),"ais_client_process_cmd",0x46a,
                  CONCAT44(uVar11,uVar5),*param_2);
          uVar8 = 0x18;
        }
      }
      goto LAB_00107fd0;
    }
    local_74 = 4;
    local_70 = 0;
    iVar4 = ais_conn_recv(plVar1,&local_70,&local_74,param_5);
    if ((iVar4 == 0) && (local_74 == 4)) {
      if (local_70 == param_2[8]) {
        uVar10 = CONCAT44(uVar11,local_70);
        ais_log(10,6,"%s:%d %s %s:%d %d\n","ais_client_process_cmd",0x453,
                *(undefined8 *)(puVar3 + 0x30),"ais_client_process_cmd",0x453,uVar10,uVar12,param_4)
        ;
        uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
        local_70 = 0;
        if (param_2[8] != 0) {
          uVar6 = 0;
          do {
            lVar7 = *(long *)(param_2 + 6) + uVar6 * 0x50;
            iVar4 = ais_conn_export(plVar1,*(undefined8 *)(lVar7 + 0x10),
                                    *(undefined4 *)(lVar7 + 0xc));
            uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
            if (iVar4 != 0) goto LAB_00107fcc;
            local_70 = local_70 + 1;
            uVar6 = (ulong)local_70;
          } while (local_70 < param_2[8]);
        }
        goto LAB_00108128;
      }
    }
  }
LAB_00107fcc:
  uVar8 = 1;
LAB_00107fd0:
  if (uVar5 == 2) {
    *param_1 = -1;
  }
  pthread_mutex_unlock((pthread_mutex_t *)(param_1 + (ulong)(uVar5 == 10) * 5 + 0x39));
  uVar5 = 7;
  if (uVar8 != 0) {
    uVar5 = 3;
  }
  ais_log(10,(ulong)uVar5,"%s:%d %s X %s 0x%p 0x%p %d %d %d\n","ais_client_process_cmd",0x47a,
          *(undefined8 *)(puVar3 + (ulong)uVar5 * 8),"ais_client_process_cmd",param_1,param_2,
          param_3,local_6c,uVar8);
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar8;
}


// ==== FUNC ais_open @ 001081d8 (fileoff-ish base 00100000)

void ais_open(undefined4 param_1)

{
  long lVar1;
  undefined *puVar2;
  uint uVar3;
  int iVar4;
  long lVar5;
  ulong uVar6;
  undefined8 *puVar7;
  long lVar8;
  int *piVar9;
  undefined8 in_stack_ffffffffffffff60;
  undefined8 uVar10;
  undefined4 uVar11;
  undefined4 uVar12;
  undefined4 uVar13;
  undefined8 local_80;
  undefined8 local_78;
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  uVar13 = (undefined4)((ulong)in_stack_ffffffffffffff60 >> 0x20);
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(10,7,"%s:%d %s E %s %d\n","ais_open",0x554,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_open",param_1);
  local_78 = 0;
  local_70 = 0;
  local_80 = 0;
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001179a4);
  if (DAT_0010f898 == '\x01') {
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_001179a4);
    local_78 = CONCAT44(local_78._4_4_,param_1);
    local_80 = DAT_00103878;
    uVar3 = ais_client_create(0);
    if (-1 < (int)uVar3) {
      uVar6 = (ulong)uVar3;
      puVar7 = &DAT_0010f8a0 + (ulong)uVar3 * 0x81;
      uVar12 = 0;
      uVar10 = CONCAT44(uVar13,1);
      uVar13 = param_1;
      ais_log(10,6,"%s:%d %s %s:%d 0x%x %d %d\n","ais_open",0x570,*(undefined8 *)(puVar2 + 0x30),
              "ais_open",0x56d,uVar10,0,param_1);
      iVar4 = ais_client_process_cmd(puVar7,&local_80,0x18,0x18,0xfa);
      if (iVar4 == 0) {
        lVar5 = 7;
        ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_create_work_conn",0x184,
                *(undefined8 *)(puVar2 + 0x38),"ais_client_create_work_conn",puVar7,uVar10,uVar12,
                uVar13);
        uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
        piVar9 = (int *)(&DAT_0010f8ac + uVar6 * 0x408);
        if (*piVar9 < 3) {
          iVar4 = 0;
        }
        else {
          lVar8 = 1;
          lVar5 = uVar6 * 0x408 + 0x10f998;
          do {
            iVar4 = ais_conn_open(lVar5,(int)lVar8 + *(int *)(&DAT_0010f8a8 + uVar6 * 0x408) + 1,2);
            if (iVar4 != 0) {
              iVar4 = -1;
LAB_00108430:
              uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
              if (2 < *piVar9) {
                lVar8 = 1;
                lVar5 = uVar6 * 0x408 + 0x10f998;
                do {
                  ais_conn_close(lVar5);
                  uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
                  lVar8 = lVar8 + 1;
                  lVar5 = lVar5 + 0xd0;
                } while (lVar8 < (long)*piVar9 + -1);
              }
              lVar5 = 3;
              goto LAB_00108478;
            }
            iVar4 = ais_conn_connect(lVar5);
            uVar11 = (undefined4)((ulong)uVar10 >> 0x20);
            if (iVar4 != 0) {
              iVar4 = -2;
              goto LAB_00108430;
            }
            lVar8 = lVar8 + 1;
            lVar5 = lVar5 + 0xd0;
          } while (lVar8 < (long)*piVar9 + -1);
          iVar4 = 0;
          lVar5 = 7;
        }
LAB_00108478:
        ais_log(10,lVar5,"%s:%d %s X %s 0x%p %d\n","ais_client_create_work_conn",0x1a1,
                *(undefined8 *)(puVar2 + lVar5 * 8),"ais_client_create_work_conn",puVar7,
                CONCAT44(uVar11,iVar4),uVar12,uVar13);
        if (iVar4 == 0) {
          lVar5 = 7;
          *puVar7 = local_70;
        }
        else {
          if (-1 < (int)uVar3) {
            ais_client_destroy(uVar3);
          }
          lVar5 = 7;
        }
      }
      else {
        lVar5 = 3;
        local_70 = 0;
      }
      goto LAB_00108308;
    }
  }
  lVar5 = 3;
LAB_00108308:
  ais_log(10,lVar5,"%s:%d %s X %s %d 0x%p active_clients %d\n","ais_open",0x589,
          *(undefined8 *)(puVar2 + lVar5 * 8),"ais_open",param_1,local_70,0);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_70);
  }
  return;
}


// ==== FUNC ais_close @ 001084d4 (fileoff-ish base 00100000)

int ais_close(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 local_68;
  long local_60;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68 = 0;
  local_60 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_close",0x59e,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_close",param_1);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar6 = &DAT_0010f8a0;
  do {
    if (*plVar6 == param_1) {
      lVar4 = 8;
      goto LAB_001085a4;
    }
    uVar7 = uVar7 + 1;
    plVar6 = plVar6 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_001085a4:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar5 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_68 = DAT_00103850;
    local_60 = param_1;
    ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_close",0x5b0,*(undefined8 *)(puVar2 + 0x30),
            "ais_close",0x5ad,2,0,param_1);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_68,0x10,0x10,300);
    (&DAT_0010f8a0)[(uVar7 & 0xffffffff) * 0x81] = 0xffffffffffffffff;
    ais_client_destroy(uVar7 & 0xffffffff);
    uVar5 = 7;
    if (iVar3 != 0) {
      uVar5 = 3;
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p %d\n","ais_close",0x5ba,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_close",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_g_param @ 001086d8 (fileoff-ish base 00100000)

int ais_g_param(long param_1,uint param_2,undefined8 *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  undefined8 uVar6;
  ulong uVar7;
  uint uVar8;
  undefined8 *puVar9;
  undefined8 in_stack_fffffffffffffef0;
  undefined4 uVar10;
  undefined8 local_100;
  long lStack_f8;
  ulong local_f0;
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
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  uVar10 = (undefined4)((ulong)in_stack_fffffffffffffef0 >> 0x20);
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  local_78 = 0;
  uStack_80 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  local_b0 = 0;
  uStack_d8 = 0;
  local_e0 = 0;
  uStack_c8 = 0;
  local_d0 = 0;
  lStack_f8 = 0;
  local_100 = 0;
  uStack_e8 = 0;
  local_f0 = 0;
  uVar8 = param_2;
  puVar9 = param_3;
  ais_log(10,7,"%s:%d %s E %s 0x%p %d 0x%p\n","ais_g_param",0x5d2,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_g_param",param_1,param_2,param_3
         );
  if (param_3 == (undefined8 *)0x0) {
    lVar4 = 3;
    iVar3 = 0xe;
  }
  else {
    ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
            "ais_client_find",param_1,uVar8,puVar9);
    uVar7 = 0;
    plVar5 = &DAT_0010f8a0;
    do {
      if (*plVar5 == param_1) {
        lVar4 = 8;
        goto LAB_001087e4;
      }
      uVar7 = uVar7 + 1;
      plVar5 = plVar5 + 0x81;
    } while (uVar7 != 0x20);
    lVar4 = 3;
    uVar7 = 0xffffffff;
LAB_001087e4:
    ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
            *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7,puVar9);
    lVar4 = 3;
    if ((int)uVar7 < 0) {
      iVar3 = 0x2c;
    }
    else {
      uStack_88 = 0;
      local_90 = 0;
      local_78 = 0;
      uStack_80 = 0;
      uStack_a8 = 0;
      local_b0 = 0;
      uStack_98 = 0;
      local_a0 = 0;
      uVar7 = uVar7 & 0xffffffff;
      uStack_c8 = 0;
      local_d0 = 0;
      uStack_b8 = 0;
      local_c0 = 0;
      uStack_e8 = 0;
      uStack_d8 = 0;
      local_e0 = 0;
      uStack_70 = 0;
      local_100 = DAT_00103880;
      local_f0 = (ulong)param_2;
      lVar4 = param_1;
      lStack_f8 = param_1;
      ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_g_param",0x5ec,
              *(undefined8 *)(puVar2 + 0x30),"ais_g_param",0x5e8,3,
              (ulong)puVar9 & 0xffffffff00000000,param_1,param_2);
      uVar10 = (undefined4)((ulong)lVar4 >> 0x20);
      if (param_2 == 0xf) {
        uVar6 = *(undefined8 *)(uVar7 * 0x408 + 0x10fc98);
      }
      else {
        if (param_2 != 1) {
          iVar3 = ais_client_process_cmd(&DAT_0010f8a0 + uVar7 * 0x81,&local_100,0x98,0x98,0xfa);
          if (iVar3 == 0) {
            lVar4 = 7;
            param_3[9] = local_a0;
            param_3[8] = uStack_a8;
            param_3[0xb] = local_90;
            param_3[10] = uStack_98;
            param_3[0xd] = uStack_80;
            param_3[0xc] = uStack_88;
            param_3[0xf] = uStack_70;
            param_3[0xe] = local_78;
            param_3[1] = local_e0;
            *param_3 = uStack_e8;
            param_3[3] = local_d0;
            param_3[2] = uStack_d8;
            param_3[5] = local_c0;
            param_3[4] = uStack_c8;
            param_3[7] = local_b0;
            param_3[6] = uStack_b8;
          }
          else {
            lVar4 = 3;
          }
          goto LAB_0010892c;
        }
        uVar6 = *(undefined8 *)(uVar7 * 0x408 + 0x10fc90);
      }
      iVar3 = 0;
      lVar4 = 7;
      *param_3 = uVar6;
    }
  }
LAB_0010892c:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d 0x%p %d\n","ais_g_param",0x602,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_g_param",param_1,param_2,param_3,
          CONCAT44(uVar10,iVar3));
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_s_param @ 001089a0 (fileoff-ish base 00100000)

int ais_s_param(long param_1,uint param_2,undefined8 *param_3)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  ulong uVar6;
  uint uVar7;
  undefined8 *puVar8;
  undefined8 in_stack_fffffffffffffef0;
  undefined4 uVar9;
  undefined8 local_100;
  long lStack_f8;
  ulong local_f0;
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
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  uVar9 = (undefined4)((ulong)in_stack_fffffffffffffef0 >> 0x20);
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  local_78 = 0;
  uStack_80 = 0;
  uStack_98 = 0;
  local_a0 = 0;
  uStack_b8 = 0;
  local_c0 = 0;
  uStack_a8 = 0;
  uStack_b0 = 0;
  uStack_d8 = 0;
  local_e0 = 0;
  uStack_c8 = 0;
  uStack_d0 = 0;
  lStack_f8 = 0;
  local_100 = 0;
  uStack_e8 = 0;
  local_f0 = 0;
  uVar7 = param_2;
  puVar8 = param_3;
  ais_log(10,7,"%s:%d %s E %s 0x%p %d 0x%p\n","ais_s_param",0x619,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_s_param",param_1,param_2,param_3
         );
  if (param_3 == (undefined8 *)0x0) {
    lVar4 = 3;
    iVar3 = 0xe;
    goto LAB_00108be0;
  }
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1,uVar7,puVar8);
  uVar6 = 0;
  plVar5 = &DAT_0010f8a0;
  do {
    if (*plVar5 == param_1) {
      lVar4 = 8;
      goto LAB_00108aac;
    }
    uVar6 = uVar6 + 1;
    plVar5 = plVar5 + 0x81;
  } while (uVar6 != 0x20);
  lVar4 = 3;
  uVar6 = 0xffffffff;
LAB_00108aac:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar6,puVar8);
  if ((int)uVar6 < 0) {
    lVar4 = 3;
    iVar3 = 0x2c;
    goto LAB_00108be0;
  }
  local_a0 = param_3[9];
  uStack_a8 = param_3[8];
  local_90 = param_3[0xb];
  uStack_98 = param_3[10];
  uStack_80 = param_3[0xd];
  uStack_88 = param_3[0xc];
  uStack_70 = param_3[0xf];
  local_78 = param_3[0xe];
  local_f0 = (ulong)param_2;
  local_e0 = param_3[1];
  uStack_e8 = *param_3;
  uStack_d0 = param_3[3];
  uStack_d8 = param_3[2];
  local_100 = DAT_00103838;
  local_c0 = param_3[5];
  uStack_c8 = param_3[4];
  uStack_b0 = param_3[7];
  uStack_b8 = param_3[6];
  lVar4 = param_1;
  lStack_f8 = param_1;
  ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_s_param",0x634,*(undefined8 *)(puVar2 + 0x30)
          ,"ais_s_param",0x630,4,(ulong)puVar8 & 0xffffffff00000000,param_1,param_2);
  uVar9 = (undefined4)((ulong)lVar4 >> 0x20);
  if (param_2 == 1) {
    *(undefined8 *)((uVar6 & 0xffffffff) * 0x408 + 0x10fc90) = *param_3;
LAB_00108bac:
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar6 & 0xffffffff) * 0x81,&local_100,0x98,0x98,0xfa);
    if (iVar3 != 0) {
      lVar4 = 3;
      goto LAB_00108be0;
    }
  }
  else {
    if (param_2 != 0xf) goto LAB_00108bac;
    *(undefined8 *)((uVar6 & 0xffffffff) * 0x408 + 0x10fc98) = *param_3;
  }
  iVar3 = 0;
  lVar4 = 7;
LAB_00108be0:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d 0x%p %d\n","ais_s_param",0x646,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_s_param",param_1,param_2,param_3,
          CONCAT44(uVar9,iVar3));
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_s_buffers @ 00108c50 (fileoff-ish base 00100000)

int ais_s_buffers(long param_1,undefined8 *param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 *puVar8;
  undefined8 local_1d0;
  long lStack_1c8;
  undefined8 local_1c0;
  undefined8 *puStack_1b8;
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
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  local_70 = 0;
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
  uStack_160 = 0;
  uStack_188 = 0;
  local_190 = 0;
  uStack_178 = 0;
  uStack_180 = 0;
  uStack_1a8 = 0;
  local_1b0 = 0;
  uStack_198 = 0;
  uStack_1a0 = 0;
  lStack_1c8 = 0;
  local_1d0 = 0;
  puStack_1b8 = (undefined8 *)0x0;
  local_1c0 = 0;
  puVar8 = param_2;
  ais_log(10,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_s_buffers",0x65c,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_s_buffers",param_1,param_2);
  if ((param_2 == (undefined8 *)0x0) || (4 < *(uint *)(param_2 + 2))) {
    uVar5 = 3;
    iVar3 = 0xe;
  }
  else {
    ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
            "ais_client_find",param_1,puVar8);
    uVar7 = 0;
    plVar6 = &DAT_0010f8a0;
    do {
      if (*plVar6 == param_1) {
        lVar4 = 8;
        goto LAB_00108d7c;
      }
      uVar7 = uVar7 + 1;
      plVar6 = plVar6 + 0x81;
    } while (uVar7 != 0x20);
    lVar4 = 3;
    uVar7 = 0xffffffff;
LAB_00108d7c:
    ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
            *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,uVar7 & 0xffffffff);
    uVar5 = 3;
    if ((int)uVar7 < 0) {
      iVar3 = 0x2c;
    }
    else {
      puStack_1b8 = &uStack_1a8;
      local_1c0 = *param_2;
      local_d0 = 0;
      uStack_d8 = 0;
      uStack_e0 = 0;
      uStack_e8 = 0;
      local_f0 = 0;
      uStack_f8 = 0;
      uStack_100 = 0;
      uStack_108 = 0;
      local_110 = 0;
      uStack_118 = 0;
      uStack_120 = 0;
      uStack_128 = 0;
      local_130 = 0;
      uStack_138 = 0;
      uStack_140 = 0;
      uStack_148 = 0;
      local_1b0 = param_2[2];
      uStack_80 = 0;
      uStack_88 = 0;
      local_70 = 0;
      uStack_78 = 0;
      uStack_a0 = 0;
      uStack_a8 = 0;
      local_90 = 0;
      uStack_98 = 0;
      uStack_c0 = 0;
      uStack_c8 = 0;
      local_b0 = 0;
      uStack_b8 = 0;
      local_150 = 0;
      uStack_158 = 0;
      uStack_160 = 0;
      uStack_168 = 0;
      local_170 = 0;
      uStack_178 = 0;
      uStack_180 = 0;
      uStack_188 = 0;
      local_190 = 0;
      uStack_198 = 0;
      uStack_1a0 = 0;
      uStack_1a8 = 0;
      local_1d0 = DAT_00103888;
      lStack_1c8 = param_1;
      __memcpy_chk(puStack_1b8,param_2[1],(ulong)*(uint *)(param_2 + 2) * 0x50,0x140);
      iVar3 = ais_client_process_cmd
                        (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_1d0,0x168,0x168,0xfa);
      uVar5 = 7;
      if (iVar3 != 0) {
        uVar5 = 3;
      }
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_s_buffers",0x67a,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_s_buffers",param_1,param_2,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_start @ 00108ee0 (fileoff-ish base 00100000)

int ais_start(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 local_58;
  long local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  local_50 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_start",0x68f,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_start",param_1);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar6 = &DAT_0010f8a0;
  do {
    if (*plVar6 == param_1) {
      lVar4 = 8;
      goto LAB_00108fac;
    }
    uVar7 = uVar7 + 1;
    plVar6 = plVar6 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_00108fac:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar5 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_58 = DAT_00103840;
    local_50 = param_1;
    ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_start",0x6a1,*(undefined8 *)(puVar2 + 0x30),
            "ais_start",0x69e,6,0,param_1);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_58,0x10,0x10,500);
    uVar5 = 7;
    if (iVar3 != 0) {
      uVar5 = 3;
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p %d\n","ais_start",0x6a8,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_start",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_stop @ 001090cc (fileoff-ish base 00100000)

int ais_stop(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  uint uVar6;
  ulong uVar7;
  undefined8 local_58;
  long local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  local_50 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_stop",0x6bd,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_stop",param_1);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar5 = &DAT_0010f8a0;
  do {
    if (*plVar5 == param_1) {
      lVar4 = 8;
      goto LAB_00109198;
    }
    uVar7 = uVar7 + 1;
    plVar5 = plVar5 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_00109198:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar6 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_58 = DAT_00103870;
    local_50 = param_1;
    ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_stop",0x6cf,*(undefined8 *)(puVar2 + 0x30),
            "ais_stop",0x6cc,7,0,param_1);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_58,0x10,0x10,0xfa);
    uVar6 = 7;
    if (iVar3 != 0) {
      uVar6 = 3;
    }
  }
  ais_log(10,uVar6,"%s:%d %s X %s 0x%p %d\n","ais_stop",0x6d6,
          *(undefined8 *)(puVar2 + (ulong)uVar6 * 8),"ais_stop",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_pause @ 001092b0 (fileoff-ish base 00100000)

int ais_pause(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 local_58;
  long local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  local_50 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_pause",0x6eb,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_pause",param_1);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar6 = &DAT_0010f8a0;
  do {
    if (*plVar6 == param_1) {
      lVar4 = 8;
      goto LAB_0010937c;
    }
    uVar7 = uVar7 + 1;
    plVar6 = plVar6 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_0010937c:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar5 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_58 = DAT_00103860;
    local_50 = param_1;
    ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_pause",0x6fd,*(undefined8 *)(puVar2 + 0x30),
            "ais_pause",0x6fa,8,0,param_1);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_58,0x10,0x10,0xfa);
    uVar5 = 7;
    if (iVar3 != 0) {
      uVar5 = 3;
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p %d\n","ais_pause",0x704,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_pause",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_resume @ 0010949c (fileoff-ish base 00100000)

int ais_resume(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 local_58;
  long local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  local_58 = 0;
  local_50 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_resume",0x719,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_resume",param_1);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar6 = &DAT_0010f8a0;
  do {
    if (*plVar6 == param_1) {
      lVar4 = 8;
      goto LAB_00109568;
    }
    uVar7 = uVar7 + 1;
    plVar6 = plVar6 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_00109568:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar5 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_58 = DAT_00103848;
    local_50 = param_1;
    ais_log(10,6,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_resume",0x72b,*(undefined8 *)(puVar2 + 0x30),
            "ais_resume",0x728,9,0,param_1);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_58,0x10,0x10,0xfa);
    uVar5 = 7;
    if (iVar3 != 0) {
      uVar5 = 3;
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p %d\n","ais_resume",0x732,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_resume",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_get_frame @ 00109688 (fileoff-ish base 00100000)

int ais_get_frame(long param_1,undefined8 *param_2,ulong param_3,uint param_4)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  ulong uVar6;
  undefined8 *puVar7;
  ulong uVar8;
  ulong uVar9;
  undefined8 in_stack_ffffffffffffff38;
  undefined4 uVar10;
  undefined8 local_b0;
  long lStack_a8;
  ulong uStack_a0;
  ulong local_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  uVar10 = (undefined4)((ulong)in_stack_ffffffffffffff38 >> 0x20);
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  uStack_70 = 0;
  uStack_88 = 0;
  local_90 = 0;
  local_78 = 0;
  uStack_80 = 0;
  lStack_a8 = 0;
  local_b0 = 0;
  local_98 = 0;
  uStack_a0 = 0;
  uVar9 = (ulong)param_4;
  puVar7 = param_2;
  uVar8 = param_3;
  ais_log(10,7,"%s:%d %s E %s 0x%p 0x%p %lld 0x%x\n","ais_get_frame",0x74a,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_get_frame",param_1,param_2,
          param_3,uVar9);
  if (param_2 == (undefined8 *)0x0) {
    lVar4 = 3;
    iVar3 = 0xe;
  }
  else {
    ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
            "ais_client_find",param_1,puVar7,uVar8,uVar9);
    uVar6 = 0;
    plVar5 = &DAT_0010f8a0;
    do {
      if (*plVar5 == param_1) {
        lVar4 = 8;
        goto LAB_0010978c;
      }
      uVar6 = uVar6 + 1;
      plVar5 = plVar5 + 0x81;
    } while (uVar6 != 0x20);
    lVar4 = 3;
    uVar6 = 0xffffffff;
LAB_0010978c:
    ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
            *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,uVar6 & 0xffffffff,uVar8,
            uVar9);
    if ((int)uVar6 < 0) {
      lVar4 = 3;
      iVar3 = 0x2c;
    }
    else {
      local_90 = 0;
      uStack_70 = 0;
      local_78 = 0;
      uStack_80 = 0;
      uStack_88 = 0;
      local_b0 = DAT_00103858;
      local_98 = (ulong)param_4;
      uVar9 = param_3;
      lStack_a8 = param_1;
      uStack_a0 = param_3;
      ais_log(10,9,"%s:%d %s %s:%d 0x%x %d 0x%p %lld %d\n","ais_get_frame",0x766,
              *(undefined8 *)(puVar2 + 0x48),"ais_get_frame",0x761,10,uVar8 & 0xffffffff00000000,
              param_1,param_3,param_4);
      uVar10 = (undefined4)(uVar9 >> 0x20);
      iVar3 = ais_client_process_cmd
                        (&DAT_0010f8a0 + (uVar6 & 0xffffffff) * 0x81,&local_b0,0x48,0x48,0xfa);
      if (iVar3 == 0) {
        lVar4 = 7;
        param_2[1] = uStack_88;
        *param_2 = local_90;
        param_2[3] = local_78;
        param_2[2] = uStack_80;
        param_2[4] = uStack_70;
      }
      else {
        lVar4 = 3;
      }
    }
  }
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p 0x%p %lld 0x%x %d\n","ais_get_frame",0x773,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_get_frame",param_1,param_2,param_3,param_4,
          CONCAT44(uVar10,iVar3));
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_release_frame @ 001098e4 (fileoff-ish base 00100000)

int ais_release_frame(long param_1,uint param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  long *plVar6;
  ulong uVar7;
  undefined8 local_70;
  long local_68;
  ulong local_60;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_70 = 0;
  local_68 = 0;
  local_60 = 0;
  ais_log(10,7,"%s:%d %s E %s 0x%p %d\n","ais_release_frame",0x789,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_release_frame",param_1,param_2);
  ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
          "ais_client_find",param_1);
  uVar7 = 0;
  plVar6 = &DAT_0010f8a0;
  do {
    if (*plVar6 == param_1) {
      lVar4 = 8;
      goto LAB_001099c0;
    }
    uVar7 = uVar7 + 1;
    plVar6 = plVar6 + 0x81;
  } while (uVar7 != 0x20);
  lVar4 = 3;
  uVar7 = 0xffffffff;
LAB_001099c0:
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,(int)uVar7);
  uVar5 = 3;
  if ((int)uVar7 < 0) {
    iVar3 = 0x2c;
  }
  else {
    local_70 = DAT_00103890;
    local_60 = (ulong)param_2;
    local_68 = param_1;
    ais_log(10,9,"%s:%d %s %s:%d 0x%x %d 0x%p %d\n","ais_release_frame",0x79d,
            *(undefined8 *)(puVar2 + 0x48),"ais_release_frame",0x799,0xb,0,param_1,param_2);
    iVar3 = ais_client_process_cmd
                      (&DAT_0010f8a0 + (uVar7 & 0xffffffff) * 0x81,&local_70,0x18,0x18,0xfa);
    uVar5 = 7;
    if (iVar3 != 0) {
      uVar5 = 3;
    }
  }
  ais_log(10,uVar5,"%s:%d %s X %s 0x%p %d %d\n","ais_release_frame",0x7a4,
          *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_release_frame",param_1,param_2,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_get_event @ 00109af0 (fileoff-ish base 00100000)

int ais_get_event(long param_1,undefined8 *param_2)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  long lVar4;
  long *plVar5;
  ulong uVar6;
  undefined8 *puVar7;
  undefined8 local_70;
  long lStack_68;
  undefined8 local_60;
  undefined8 local_58;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  lStack_68 = 0;
  local_70 = 0;
  local_58 = 0;
  local_60 = 0;
  puVar7 = param_2;
  ais_log(10,7,"%s:%d %s E %s 0x%p 0x%p\n","ais_get_event",0x7b2,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_get_event",param_1,param_2);
  if (param_2 == (undefined8 *)0x0) {
    lVar4 = 3;
    iVar3 = 0xe;
  }
  else {
    ais_log(10,8,"%s:%d %s E %s 0x%p\n","ais_client_find",0x135,*(undefined8 *)(puVar2 + 0x40),
            "ais_client_find",param_1,puVar7);
    uVar6 = 0;
    plVar5 = &DAT_0010f8a0;
    do {
      if (*plVar5 == param_1) {
        lVar4 = 8;
        goto LAB_00109bd8;
      }
      uVar6 = uVar6 + 1;
      plVar5 = plVar5 + 0x81;
    } while (uVar6 != 0x20);
    lVar4 = 3;
    uVar6 = 0xffffffff;
LAB_00109bd8:
    ais_log(10,lVar4,"%s:%d %s X %s 0x%p %d\n","ais_client_find",0x141,
            *(undefined8 *)(puVar2 + lVar4 * 8),"ais_client_find",param_1,uVar6 & 0xffffffff);
    if ((int)uVar6 < 0) {
      lVar4 = 3;
      iVar3 = 0x2c;
    }
    else {
      local_60 = 0;
      local_58 = 0;
      local_70 = DAT_00103890;
      lStack_68 = param_1;
      ais_log(10,9,"%s:%d %s %s:%d 0x%x %d 0x%p\n","ais_get_event",0x7ca,
              *(undefined8 *)(puVar2 + 0x48),"ais_get_event",0x7c7,0xb,0,param_1);
      iVar3 = ais_client_process_cmd
                        (&DAT_0010f8a0 + (uVar6 & 0xffffffff) * 0x81,&local_70,0x20,0x20,0xfa);
      if (iVar3 == 0) {
        lVar4 = 7;
        *param_2 = local_60;
        *(undefined4 *)(param_2 + 1) = (undefined4)local_58;
      }
      else {
        lVar4 = 3;
      }
    }
  }
  ais_log(10,lVar4,"%s:%d %s X %s 0x%p 0x%p %d\n","ais_get_event",0x7d7,
          *(undefined8 *)(puVar2 + lVar4 * 8),"ais_get_event",param_1,param_2,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_health_signal @ 00109d10 (fileoff-ish base 00100000)

int ais_health_signal(undefined8 param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  uint uVar4;
  undefined8 local_50;
  long local_48;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_health_signal",0x4f8,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_health_signal",param_1);
  local_50 = 0x10;
  iVar3 = ais_client_process_cmd(param_1,&local_50,8,8,0xfa);
  uVar4 = 7;
  if (iVar3 != 0) {
    uVar4 = 3;
  }
  ais_log(10,(ulong)uVar4,"%s:%d %s X %s 0x%p %d\n","ais_health_signal",0x501,
          *(undefined8 *)(puVar2 + (ulong)uVar4 * 8),"ais_health_signal",param_1,iVar3);
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ==== FUNC ais_client_free @ 00109e04 (fileoff-ish base 00100000)

undefined4 ais_client_free(int param_1)

{
  undefined *puVar1;
  long lVar2;
  undefined4 uVar3;
  long *plVar4;
  
  puVar1 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(10,7,"%s:%d %s E %s %d\n","ais_client_free",0x110,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_client_free",param_1);
  if (param_1 < 0x20) {
    pthread_mutex_lock((pthread_mutex_t *)&DAT_001179a4);
    plVar4 = &DAT_0010f8a0 + (long)param_1 * 0x81;
    if (*plVar4 != 0) {
      ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_uninit",0xd7,*(undefined8 *)(puVar1 + 0x38),
              "ais_client_uninit",plVar4);
      pthread_mutex_destroy((pthread_mutex_t *)((long)param_1 * 0x408 + 0x10fa68));
      pthread_mutex_destroy((pthread_mutex_t *)((long)param_1 * 0x408 + 0x10fa90));
      ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_uninit",0xde,*(undefined8 *)(puVar1 + 0x38),
              "ais_client_uninit",plVar4);
      *plVar4 = 0;
    }
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_001179a4);
    uVar3 = 0;
    lVar2 = 7;
  }
  else {
    uVar3 = 0xffffffff;
    lVar2 = 3;
  }
  ais_log(10,lVar2,"%s:%d %s X %s %d %d\n","ais_client_free",0x126,
          *(undefined8 *)(puVar1 + lVar2 * 8),"ais_client_free",param_1,uVar3);
  return uVar3;
}


// ==== FUNC snprintf @ 00109f68 (fileoff-ish base 00100000)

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


// ==== FUNC ais_client_event_recv_thread @ 0010a010 (fileoff-ish base 00100000)

undefined8 ais_client_event_recv_thread(long param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined4 local_6c;
  ulong local_68;
  undefined4 local_60;
  long local_58;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_60 = 0;
  local_68 = 0;
  local_6c = 0xc;
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_event_recv_thread",0x1ca,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_client_event_recv_thread",
          param_1);
  if (*(char *)(param_1 + 1000) == '\0') {
    do {
      while( true ) {
        local_6c = 0xc;
        iVar3 = ais_conn_recv(param_1 + 0x218,&local_68,&local_6c,0xfa);
        if (iVar3 != 0) break;
        ais_log(10,8,"%s:%d %s received event id: %d cnt: %d cb: %p\n",
                "ais_client_event_recv_thread",0x1d8,*(undefined8 *)(puVar2 + 0x40),
                local_68 & 0xffffffff,local_60,*(undefined8 *)(param_1 + 0x3f0));
        ais_event_queue_enqueue(param_1 + 0x2e8,&local_68);
        if (*(char *)(param_1 + 1000) != '\0') goto LAB_0010a08c;
      }
      usleep(100);
    } while (*(char *)(param_1 + 1000) == '\0');
  }
LAB_0010a08c:
  ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_event_recv_thread",0x1dd,
          *(undefined8 *)(puVar2 + 0x38),"ais_client_event_recv_thread",param_1);
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC ais_client_event_cb_thread @ 0010a17c (fileoff-ish base 00100000)

undefined8 ais_client_event_cb_thread(undefined8 *param_1)

{
  long lVar1;
  undefined *puVar2;
  int iVar3;
  undefined8 uVar4;
  uint uVar5;
  undefined4 uVar6;
  ulong local_80;
  undefined4 local_78;
  undefined8 local_70;
  long local_68;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  lVar1 = tpidr_el0;
  local_68 = *(long *)(lVar1 + 0x28);
  ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_client_event_cb_thread",0x1ec,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_client_event_cb_thread",param_1)
  ;
  if (*(char *)((long)param_1 + 0x3e9) == '\0') {
    do {
      local_78 = 0;
      local_80 = 0;
      iVar3 = ais_event_queue_dequeue(param_1 + 0x5d,&local_80,100);
      if (iVar3 == 0) {
        uVar4 = param_1[0x7e];
        ais_log(10,8,"%s:%d %s callback event id: %d cnt: %d cb: %p\n","ais_client_event_cb_thread",
                0x1f9,*(undefined8 *)(puVar2 + 0x40),local_80 & 0xffffffff,local_78,uVar4);
        *(undefined1 *)((long)param_1 + 0x404) = 1;
        if ((int)local_80 == -0x5eaf3f12) {
          ais_log(10,7,"%s:%d %s E %s 0x%p\n","ais_health_signal",0x4f8,
                  *(undefined8 *)(puVar2 + 0x38),"ais_health_signal",param_1,uVar4);
          uVar6 = (undefined4)((ulong)uVar4 >> 0x20);
          local_70 = 0x10;
          iVar3 = ais_client_process_cmd(param_1,&local_70,8,8,0xfa);
          uVar5 = 7;
          if (iVar3 != 0) {
            uVar5 = 3;
          }
          ais_log(10,(ulong)uVar5,"%s:%d %s X %s 0x%p %d\n","ais_health_signal",0x501,
                  *(undefined8 *)(puVar2 + (ulong)uVar5 * 8),"ais_health_signal",param_1,
                  CONCAT44(uVar6,iVar3));
        }
        if ((code *)param_1[0x7e] != (code *)0x0) {
          (*(code *)param_1[0x7e])(*param_1,local_80 & 0xffffffff,(ulong)&local_80 | 4);
        }
      }
    } while (*(char *)((long)param_1 + 0x3e9) == '\0');
  }
  ais_log(10,7,"%s:%d %s X %s 0x%p\n","ais_client_event_cb_thread",0x208,
          *(undefined8 *)(puVar2 + 0x38),"ais_client_event_cb_thread",param_1);
  if (*(long *)(lVar1 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


// ==== FUNC ais_client_health_thread @ 0010a388 (fileoff-ish base 00100000)

undefined8 ais_client_health_thread(void)

{
  long lVar1;
  undefined *puVar2;
  pthread_t __th;
  long lVar3;
  ulong uVar4;
  long *plVar5;
  
  puVar2 = PTR_AIS_LOG_LVL_STR_0010e230;
  ais_log(10,7,"%s:%d %s E %s\n","ais_client_health_thread",0x2d9,
          *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x38),"ais_client_health_thread");
  __th = pthread_self();
  pthread_detach(__th);
  lVar3 = (long)DAT_0010f58c;
  lVar1 = lVar3 * 0x408;
  if ((&DAT_0010fca5)[lVar1] != '\0') {
    uVar4 = 0;
    do {
      while (usleep(200000), (&DAT_0010fca4)[lVar1] == '\0') {
        if (0x14 < (uint)(&DAT_0010fca0)[lVar3 * 0x102]) {
          uVar4 = 0;
          plVar5 = &DAT_0010f8a0;
          do {
            if ((*(char *)((long)plVar5 + 0x406) == '\0') && (*plVar5 != -1)) {
              ais_log(10,4,"%s:%d %s ===Health signal timeout===. context %d\n",
                      "ais_client_health_thread",0x2f4,*(undefined8 *)(puVar2 + 0x20),
                      uVar4 & 0xffffffff);
            }
            uVar4 = uVar4 + 1;
            plVar5 = plVar5 + 0x81;
          } while (uVar4 != 0x20);
        }
        (&DAT_0010fca0)[(uVar4 & 0xffffffff) * 0x102] =
             (&DAT_0010fca0)[(uVar4 & 0xffffffff) * 0x102] + 1;
        if ((&DAT_0010fca5)[lVar1] == '\0') goto LAB_0010a4c8;
      }
      (&DAT_0010fca4)[lVar1] = '\0';
      (&DAT_0010fca0)[lVar3 * 0x102] = 0;
    } while ((&DAT_0010fca5)[lVar1] != '\0');
  }
LAB_0010a4c8:
  ais_log(10,5,"%s:%d %s X %s\n","ais_client_health_thread",0x315,*(undefined8 *)(puVar2 + 0x28),
          "ais_client_health_thread");
  return 0;
}


// ==== FUNC qcarcam_initialize @ 0010a514 (fileoff-ish base 00100000)

void qcarcam_initialize(void)

{
  ais_initialize();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC camera_to_qcarcam_result @ 0010a530 (fileoff-ish base 00100000)

undefined4 camera_to_qcarcam_result(uint param_1)

{
  if (param_1 < 0x35) {
    return *(undefined4 *)(&DAT_00103898 + (long)(int)param_1 * 4);
  }
  return 1;
}


// ==== FUNC qcarcam_uninitialize @ 0010a554 (fileoff-ish base 00100000)

void qcarcam_uninitialize(void)

{
  ais_uninitialize();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_query_inputs @ 0010a570 (fileoff-ish base 00100000)

void qcarcam_query_inputs(void)

{
  ais_query_inputs();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_close @ 0010a594 (fileoff-ish base 00100000)

void qcarcam_close(void)

{
  ais_close();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_g_param @ 0010a5b0 (fileoff-ish base 00100000)

void qcarcam_g_param(void)

{
  ais_g_param();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_s_param @ 0010a5cc (fileoff-ish base 00100000)

void qcarcam_s_param(void)

{
  ais_s_param();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_s_buffers @ 0010a5e8 (fileoff-ish base 00100000)

void qcarcam_s_buffers(void)

{
  ais_s_buffers();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_start @ 0010a604 (fileoff-ish base 00100000)

void qcarcam_start(void)

{
  ais_start();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_stop @ 0010a620 (fileoff-ish base 00100000)

void qcarcam_stop(void)

{
  ais_stop();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_pause @ 0010a63c (fileoff-ish base 00100000)

void qcarcam_pause(void)

{
  ais_pause();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_resume @ 0010a658 (fileoff-ish base 00100000)

void qcarcam_resume(void)

{
  ais_resume();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_get_frame @ 0010a674 (fileoff-ish base 00100000)

void qcarcam_get_frame(void)

{
  ais_get_frame();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC qcarcam_release_frame @ 0010a690 (fileoff-ish base 00100000)

void qcarcam_release_frame(void)

{
  ais_release_frame();
  camera_to_qcarcam_result();
  return;
}


// ==== FUNC CameraGetTime @ 0010a6ac (fileoff-ish base 00100000)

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


// ==== FUNC CameraSleep @ 0010a728 (fileoff-ish base 00100000)

void CameraSleep(undefined4 param_1)

{
  MM_Timer_Sleep(param_1);
  return;
}


// ==== FUNC CameraCreateMutex @ 0010a734 (fileoff-ish base 00100000)

bool CameraCreateMutex(long param_1)

{
  int iVar1;
  
  if (param_1 == 0) {
    return (bool)0x1d;
  }
  iVar1 = MM_CriticalSection_Create();
  return iVar1 != 0;
}


// ==== FUNC CameraCreateSignal @ 0010a780 (fileoff-ish base 00100000)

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
      goto LAB_0010a834;
    }
    iVar2 = pthread_mutex_init(__mutex,(pthread_mutexattr_t *)0x0);
    if (iVar2 == 0) {
      iVar2 = pthread_cond_init((pthread_cond_t *)(__mutex + 1),(pthread_condattr_t *)&local_40);
      if (iVar2 == 0) {
        *(undefined8 *)((long)__mutex + 0x58) = 0;
        *param_1 = &__mutex->__data;
        uVar3 = 0;
        goto LAB_0010a834;
      }
      pthread_mutex_destroy(__mutex);
    }
    MM_free(__mutex,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1d4);
    pthread_condattr_destroy((pthread_condattr_t *)&local_40);
  }
  uVar3 = 1;
LAB_0010a834:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}


// ==== FUNC CameraAllocate @ 0010a86c (fileoff-ish base 00100000)

void CameraAllocate(undefined8 param_1,undefined4 param_2)

{
  MM_malloc(param_2,
            "vendor/fibocom/common/ais-code/CameraOSServices/CameraOSServicesMMOSAL/src/CameraOSServices.c"
            ,0x1cc);
  return;
}


// ==== FUNC CameraFree @ 0010a884 (fileoff-ish base 00100000)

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


// ==== FUNC CameraResetSignal @ 0010a8a8 (fileoff-ish base 00100000)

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


// ==== FUNC CameraWaitOnSignal @ 0010a8fc (fileoff-ish base 00100000)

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
    goto LAB_0010aa3c;
  }
  pthread_mutex_lock(param_1);
  if (param_2 == 0xffffffff) {
    if (*(int *)((long)param_1 + 0x58) != 0) goto LAB_0010aa14;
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
        goto LAB_0010aa3c;
      }
    }
    else {
LAB_0010aa14:
      iVar4 = 0;
    }
    iVar3 = *(int *)((long)param_1 + 0x5c);
  }
  if ((iVar3 == 0) && (iVar4 != 0xc)) {
    *(int *)((long)param_1 + 0x58) = *(int *)((long)param_1 + 0x58) + -1;
  }
  iVar3 = pthread_mutex_unlock(param_1);
LAB_0010aa3c:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return iVar4;
}


// ==== FUNC CameraSetSignal @ 0010aa94 (fileoff-ish base 00100000)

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


// ==== FUNC CameraDestroySignal @ 0010aaf8 (fileoff-ish base 00100000)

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


// ==== FUNC CameraCreateThread @ 0010ab48 (fileoff-ish base 00100000)

bool CameraCreateThread(uint param_1)

{
  int iVar1;
  
  if (3 < param_1) {
    param_1 = 4;
  }
  iVar1 = MM_Thread_CreateEx(*(undefined4 *)(&DAT_0010396c + (ulong)param_1 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraReleaseThread @ 0010ab90 (fileoff-ish base 00100000)

bool CameraReleaseThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Release();
  return iVar1 != 0;
}


// ==== FUNC CameraExitThread @ 0010abb4 (fileoff-ish base 00100000)

bool CameraExitThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Exit();
  return iVar1 != 0;
}


// ==== FUNC CameraJoinThread @ 0010abd8 (fileoff-ish base 00100000)

bool CameraJoinThread(void)

{
  int iVar1;
  
  iVar1 = MM_Thread_Join();
  return iVar1 != 0;
}


// ==== FUNC CameraDetachThread @ 0010abfc (fileoff-ish base 00100000)

undefined8 CameraDetachThread(void)

{
  return 1;
}


// ==== FUNC CameraSetThreadPriority @ 0010ac08 (fileoff-ish base 00100000)

bool CameraSetThreadPriority(undefined8 param_1,uint param_2)

{
  int iVar1;
  
  if (3 < param_2) {
    param_2 = 4;
  }
  iVar1 = MM_Thread_SetPriority(param_1,*(undefined4 *)(&DAT_0010396c + (ulong)param_2 * 4));
  return iVar1 != 0;
}


// ==== FUNC CameraTranslateThreadPriority @ 0010ac44 (fileoff-ish base 00100000)

undefined4 CameraTranslateThreadPriority(uint param_1)

{
  if (3 < param_1) {
    param_1 = 4;
  }
  return *(undefined4 *)(&DAT_0010396c + (ulong)param_1 * 4);
}


// ==== FUNC CameraQueueCreate @ 0010ac64 (fileoff-ish base 00100000)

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
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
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
                  "CameraQueueCreate",0x2ad,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
          CameraFree(5,puVar5);
          uVar4 = 2;
        }
        else {
          iVar10 = param_2[2];
          if (iVar10 - 1U < 2) {
            __errnum = pthread_mutex_init((pthread_mutex_t *)(puVar5 + 0xd),
                                          (pthread_mutexattr_t *)0x0);
            puVar3 = PTR_AIS_LOG_LVL_STR_0010e230;
            if (__errnum != 0) {
              uVar4 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18);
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
                      *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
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


// ==== FUNC CameraQueueDestroy @ 0010aeb0 (fileoff-ish base 00100000)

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
                "CameraQueueDestroy",0x2ee,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),
                param_1);
      }
      if ((param_1[0xc] == 1) &&
         (iVar2 = pthread_mutex_destroy(__mutex), puVar1 = PTR_AIS_LOG_LVL_STR_0010e230, iVar2 != 0)
         ) {
        uVar3 = *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18);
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
              ,0x2e5,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      uVar3 = 0x1e;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDestroy",0x2e0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueClear @ 0010b050 (fileoff-ish base 00100000)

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
    ais_log(0,3,pcVar2,"CameraQueueClear",uVar3,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18)
            ,param_1);
    uVar3 = 1;
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueClear",0x30c,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
    uVar3 = 0x2c;
  }
  return uVar3;
}


// ==== FUNC CameraQueueEnqueue @ 0010b150 (fileoff-ish base 00100000)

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
                  "CameraQueueEnqueue",0x340,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x30));
          iVar2 = 0x2f;
        }
        else {
          lVar1 = *(long *)(param_1 + 6) + (ulong)(uint)(param_1[3] * param_1[1]);
          if (lVar1 == 0) {
            ais_log(0,3,"%s:%d %s possible memory corruption detected\n","CameraQueueEnqueue",0x35c,
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueEnqueue",0x337,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueEnqueue",0x332,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDequeue @ 0010b368 (fileoff-ish base 00100000)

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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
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
                    *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1), iVar2 == 0)) {
          iVar2 = 1;
        }
      }
      else {
        ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDequeue",0x380,
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
        iVar2 = 1;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDequeue",0x37b,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      iVar2 = 0x2c;
    }
  }
  return iVar2;
}


// ==== FUNC CameraQueueDropHead @ 0010b544 (fileoff-ish base 00100000)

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
                *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
        uVar2 = uVar3;
      }
    }
    else {
      ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","CameraQueueDropHead",0x3c5,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
      uVar2 = 1;
    }
  }
  else {
    ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueDropHead",0x3c0,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
    uVar2 = 0x2c;
  }
  return uVar2;
}


// ==== FUNC CameraQueueGetCapacity @ 0010b694 (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      uVar1 = 0x2c;
    }
  }
  return uVar1;
}


// ==== FUNC CameraQueueGetAvailableEntries @ 0010b714 (fileoff-ish base 00100000)

void CameraQueueGetAvailableEntries(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,1,param_2);
  return;
}


// ==== FUNC cameraQueueProtectedGetCounter @ 0010b724 (fileoff-ish base 00100000)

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
            0x270,*(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
    return 0x2c;
  }
  iVar2 = (**(code **)(param_1 + 0x18))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to lock hQueue=0x%p\n","cameraQueueProtectedGetCounter",0x275,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
    return 1;
  }
  if (param_2 == 3) {
    iVar2 = param_1[4] + -1;
  }
  else {
    if (param_2 == 2) {
      iVar2 = param_1[1] - param_1[2];
      if ((uint)param_1[2] <= (uint)param_1[1]) goto LAB_0010b860;
      uVar3 = param_1[4];
    }
    else {
      if (param_2 != 1) {
        uVar5 = 0x27;
        uVar4 = 0x27;
        goto LAB_0010b878;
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
LAB_0010b860:
  uVar4 = 0;
  uVar5 = 1;
  *param_3 = iVar2;
LAB_0010b878:
  iVar2 = (**(code **)(param_1 + 0x1a))(param_1 + 0xd);
  if (iVar2 != 0) {
    ais_log(0,3,"%s:%d %s failed to unlock queue=0x%p\n","cameraQueueProtectedGetCounter",0x27e,
            *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
    uVar4 = uVar5;
  }
  return uVar4;
}


// ==== FUNC CameraQueueGetLength @ 0010b8c0 (fileoff-ish base 00100000)

void CameraQueueGetLength(undefined8 param_1,undefined8 param_2)

{
  cameraQueueProtectedGetCounter(param_1,2,param_2);
  return;
}


// ==== FUNC CameraQueueIsEmpty @ 0010b8d0 (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsEmpty",0x412,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueIsFull @ 0010b9e8 (fileoff-ish base 00100000)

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
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18),param_1);
      uVar2 = 1;
    }
    else {
      ais_log(0,3,"%s:%d %s invalid or destroyed queue handle\n","CameraQueueIsFull",0x436,
              *(undefined8 *)(PTR_AIS_LOG_LVL_STR_0010e230 + 0x18));
      uVar2 = 0x2c;
    }
  }
  return uVar2;
}


// ==== FUNC CameraQueueRemoveEntry @ 0010bb10 (fileoff-ish base 00100000)

undefined8 CameraQueueRemoveEntry(void)

{
  return 0x14;
}


// ==== FUNC cameraQueueLockNone @ 0010bb1c (fileoff-ish base 00100000)

undefined8 cameraQueueLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueUnLockNone @ 0010bb28 (fileoff-ish base 00100000)

undefined8 cameraQueueUnLockNone(void)

{
  return 0;
}


// ==== FUNC cameraQueueLockThread @ 0010bb34 (fileoff-ish base 00100000)

bool cameraQueueLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_lock(param_1);
  return iVar1 != 0;
}


// ==== FUNC cameraQueueUnLockThread @ 0010bb58 (fileoff-ish base 00100000)

bool cameraQueueUnLockThread(pthread_mutex_t *param_1)

{
  int iVar1;
  
  iVar1 = pthread_mutex_unlock(param_1);
  return iVar1 != 0;
}


// ==== FUNC ais_log_kmesg_printf @ 0010bb7c (fileoff-ish base 00100000)

ulong ais_log_kmesg_printf(char *param_1,undefined8 *param_2)

{
  long lVar1;
  int iVar2;
  uint uVar3;
  char *pcVar4;
  ulong uVar5;
  int *piVar6;
  iovec local_70;
  undefined8 uStack_60;
  undefined8 uStack_58;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  pcVar4 = param_1;
  if (DAT_00117e34 != 0) {
    pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e08);
    iVar2 = DAT_00117e30;
    uVar3 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e08);
    pcVar4 = (char *)(ulong)uVar3;
    if (iVar2 != 0) {
      pthread_mutex_lock((pthread_mutex_t *)&DAT_00117de0);
      local_70.iov_len = param_2[1];
      local_70.iov_base = (void *)*param_2;
      uStack_58 = param_2[3];
      uStack_60 = param_2[2];
      vsnprintf(&DAT_001179dc,0x401,param_1,&local_70);
      DAT_00117ddc = 0;
      local_70.iov_base = &DAT_001179dc;
      local_70.iov_len = __strlen_chk(&DAT_001179dc,0x45c);
      do {
        uVar5 = writev(DAT_001179d8,&local_70,1);
        if ((int)uVar5 != -1) break;
        piVar6 = (int *)__errno();
      } while (*piVar6 == 4);
      uVar3 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117de0);
      pcVar4 = (char *)(ulong)uVar3;
      goto LAB_0010bc60;
    }
  }
  uVar5 = 0xffffffff;
LAB_0010bc60:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(pcVar4);
  }
  return uVar5 & 0xffffffff;
}


// ==== FUNC ais_log_fd_printf @ 0010bc94 (fileoff-ish base 00100000)

int ais_log_fd_printf(long param_1,FILE *param_2,int param_3,char *param_4,undefined8 *param_5)

{
  long lVar1;
  uint param4;
  uint param5;
  int iVar2;
  int iVar3;
  long lVar4;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  timespec local_68;
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  local_68.tv_sec = 0;
  local_68.tv_nsec = 0;
  clock_gettime(1,&local_68);
  lVar4 = (local_68.tv_nsec / 1000000 + local_68.tv_sec * 1000) - *(long *)(param_1 + 0x228);
  param4 = getpid();
  param5 = gettid();
  fprintf(param_2,"%03lld.%03lld [%u:%u] ",lVar4 / 1000,lVar4 % 1000,param4,param5);
  uStack_88 = param_5[1];
  local_90 = *param_5;
  uStack_78 = param_5[3];
  uStack_80 = param_5[2];
  iVar2 = vfprintf(param_2,param_4,&local_90);
  iVar3 = iVar2;
  if (param_3 < 5) {
    iVar3 = fflush(param_2);
  }
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return iVar2;
}


// ==== FUNC ais_log_va @ 0010bdcc (fileoff-ish base 00100000)

void ais_log_va(long param_1,int param_2,int param_3,char *param_4,undefined8 *param_5)

{
  ushort uVar1;
  ushort uVar2;
  long lVar3;
  ushort uVar4;
  uint uVar5;
  ulong uVar6;
  undefined4 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  timespec local_a0;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  uVar1 = *(ushort *)(param_1 + 0x20);
  uVar2 = *(ushort *)(param_1 + (long)param_2 * 2 + 0x22);
  uVar4 = uVar1 | uVar2;
  if ((uVar4 >> 0xc & 1) == 0) {
    uVar6 = 0xffffffff;
  }
  else {
    uVar9 = param_5[1];
    uVar8 = *param_5;
    uVar11 = param_5[3];
    uVar10 = param_5[2];
    local_a0.tv_sec = 0;
    local_a0.tv_nsec = 0;
    clock_gettime(1,&local_a0);
    local_90 = uVar8;
    uStack_88 = uVar9;
    uStack_80 = uVar10;
    uStack_78 = uVar11;
    uVar5 = vsnprintf((char *)(param_1 + 0x248),0x400,param_4,&local_90);
    uVar6 = (ulong)uVar5;
  }
  if ((uVar4 >> 0xd & 1) != 0) {
    uStack_88 = param_5[1];
    local_90 = *param_5;
    uStack_78 = param_5[3];
    uStack_80 = param_5[2];
    uVar7 = 4;
    if (param_3 < 5) {
      uVar7 = 6;
    }
    uVar6 = __android_log_vprint(uVar7,param_1,param_4,&local_90);
  }
  uVar1 = uVar1 | uVar2;
  if ((uVar1 >> 0xe & 1) != 0) {
    uStack_88 = param_5[1];
    local_90 = *param_5;
    uStack_78 = param_5[3];
    uStack_80 = param_5[2];
    uVar6 = ais_log_fd_printf(param_1,*(undefined8 *)(param_1 + 0x750),param_3,param_4,&local_90);
  }
  if ((short)uVar1 < 0) {
    uStack_88 = param_5[1];
    local_90 = *param_5;
    uStack_78 = param_5[3];
    uStack_80 = param_5[2];
    uVar6 = ais_log_kmesg_printf(param_4,&local_90);
  }
  if (*(long *)(lVar3 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar6);
  }
  return;
}


// ==== FUNC ais_log_parse @ 0010bf38 (fileoff-ish base 00100000)

undefined8 ais_log_parse(long param_1,undefined *param_2,long param_3)

{
  long lVar1;
  int iVar2;
  int iVar3;
  FILE *__stream;
  long lVar4;
  byte *__ptr;
  size_t sVar5;
  char *pcVar6;
  byte *pbVar7;
  uchar *param7;
  uint uVar8;
  uchar *param6;
  uchar *param5;
  undefined8 uVar9;
  byte *__s;
  int local_180;
  undefined4 local_17c;
  undefined8 local_178;
  char local_170 [256];
  long local_70;
  
  lVar1 = tpidr_el0;
  local_70 = *(long *)(lVar1 + 0x28);
  local_178 = 0;
  local_17c = 0;
  local_170[8] = '\0';
  local_170[9] = '\0';
  local_170[10] = '\0';
  local_170[0xb] = '\0';
  local_170[0xc] = '\0';
  local_170[0xd] = '\0';
  local_170[0xe] = '\0';
  local_170[0xf] = '\0';
  local_170[0] = '\0';
  local_170[1] = '\0';
  local_170[2] = '\0';
  local_170[3] = '\0';
  local_170[4] = '\0';
  local_170[5] = '\0';
  local_170[6] = '\0';
  local_170[7] = '\0';
  local_170[0x18] = '\0';
  local_170[0x19] = '\0';
  local_170[0x1a] = '\0';
  local_170[0x1b] = '\0';
  local_170[0x1c] = '\0';
  local_170[0x1d] = '\0';
  local_170[0x1e] = '\0';
  local_170[0x1f] = '\0';
  local_170[0x10] = '\0';
  local_170[0x11] = '\0';
  local_170[0x12] = '\0';
  local_170[0x13] = '\0';
  local_170[0x14] = '\0';
  local_170[0x15] = '\0';
  local_170[0x16] = '\0';
  local_170[0x17] = '\0';
  local_170[0x28] = '\0';
  local_170[0x29] = '\0';
  local_170[0x2a] = '\0';
  local_170[0x2b] = '\0';
  local_170[0x2c] = '\0';
  local_170[0x2d] = '\0';
  local_170[0x2e] = '\0';
  local_170[0x2f] = '\0';
  local_170[0x20] = '\0';
  local_170[0x21] = '\0';
  local_170[0x22] = '\0';
  local_170[0x23] = '\0';
  local_170[0x24] = '\0';
  local_170[0x25] = '\0';
  local_170[0x26] = '\0';
  local_170[0x27] = '\0';
  local_170[0x38] = '\0';
  local_170[0x39] = '\0';
  local_170[0x3a] = '\0';
  local_170[0x3b] = '\0';
  local_170[0x3c] = '\0';
  local_170[0x3d] = '\0';
  local_170[0x3e] = '\0';
  local_170[0x3f] = '\0';
  local_170[0x30] = '\0';
  local_170[0x31] = '\0';
  local_170[0x32] = '\0';
  local_170[0x33] = '\0';
  local_170[0x34] = '\0';
  local_170[0x35] = '\0';
  local_170[0x36] = '\0';
  local_170[0x37] = '\0';
  local_170[0x48] = '\0';
  local_170[0x49] = '\0';
  local_170[0x4a] = '\0';
  local_170[0x4b] = '\0';
  local_170[0x4c] = '\0';
  local_170[0x4d] = '\0';
  local_170[0x4e] = '\0';
  local_170[0x4f] = '\0';
  local_170[0x40] = '\0';
  local_170[0x41] = '\0';
  local_170[0x42] = '\0';
  local_170[0x43] = '\0';
  local_170[0x44] = '\0';
  local_170[0x45] = '\0';
  local_170[0x46] = '\0';
  local_170[0x47] = '\0';
  local_170[0x58] = '\0';
  local_170[0x59] = '\0';
  local_170[0x5a] = '\0';
  local_170[0x5b] = '\0';
  local_170[0x5c] = '\0';
  local_170[0x5d] = '\0';
  local_170[0x5e] = '\0';
  local_170[0x5f] = '\0';
  local_170[0x50] = '\0';
  local_170[0x51] = '\0';
  local_170[0x52] = '\0';
  local_170[0x53] = '\0';
  local_170[0x54] = '\0';
  local_170[0x55] = '\0';
  local_170[0x56] = '\0';
  local_170[0x57] = '\0';
  local_170[0x68] = '\0';
  local_170[0x69] = '\0';
  local_170[0x6a] = '\0';
  local_170[0x6b] = '\0';
  local_170[0x6c] = '\0';
  local_170[0x6d] = '\0';
  local_170[0x6e] = '\0';
  local_170[0x6f] = '\0';
  local_170[0x60] = '\0';
  local_170[0x61] = '\0';
  local_170[0x62] = '\0';
  local_170[99] = '\0';
  local_170[100] = '\0';
  local_170[0x65] = '\0';
  local_170[0x66] = '\0';
  local_170[0x67] = '\0';
  local_170[0x78] = '\0';
  local_170[0x79] = '\0';
  local_170[0x7a] = '\0';
  local_170[0x7b] = '\0';
  local_170[0x7c] = '\0';
  local_170[0x7d] = '\0';
  local_170[0x7e] = '\0';
  local_170[0x7f] = '\0';
  local_170[0x70] = '\0';
  local_170[0x71] = '\0';
  local_170[0x72] = '\0';
  local_170[0x73] = '\0';
  local_170[0x74] = '\0';
  local_170[0x75] = '\0';
  local_170[0x76] = '\0';
  local_170[0x77] = '\0';
  local_170[0x88] = '\0';
  local_170[0x89] = '\0';
  local_170[0x8a] = '\0';
  local_170[0x8b] = '\0';
  local_170[0x8c] = '\0';
  local_170[0x8d] = '\0';
  local_170[0x8e] = '\0';
  local_170[0x8f] = '\0';
  local_170[0x80] = '\0';
  local_170[0x81] = '\0';
  local_170[0x82] = '\0';
  local_170[0x83] = '\0';
  local_170[0x84] = '\0';
  local_170[0x85] = '\0';
  local_170[0x86] = '\0';
  local_170[0x87] = '\0';
  local_170[0x98] = '\0';
  local_170[0x99] = '\0';
  local_170[0x9a] = '\0';
  local_170[0x9b] = '\0';
  local_170[0x9c] = '\0';
  local_170[0x9d] = '\0';
  local_170[0x9e] = '\0';
  local_170[0x9f] = '\0';
  local_170[0x90] = '\0';
  local_170[0x91] = '\0';
  local_170[0x92] = '\0';
  local_170[0x93] = '\0';
  local_170[0x94] = '\0';
  local_170[0x95] = '\0';
  local_170[0x96] = '\0';
  local_170[0x97] = '\0';
  local_170[0xa8] = '\0';
  local_170[0xa9] = '\0';
  local_170[0xaa] = '\0';
  local_170[0xab] = '\0';
  local_170[0xac] = '\0';
  local_170[0xad] = '\0';
  local_170[0xae] = '\0';
  local_170[0xaf] = '\0';
  local_170[0xa0] = '\0';
  local_170[0xa1] = '\0';
  local_170[0xa2] = '\0';
  local_170[0xa3] = '\0';
  local_170[0xa4] = '\0';
  local_170[0xa5] = '\0';
  local_170[0xa6] = '\0';
  local_170[0xa7] = '\0';
  local_170[0xb8] = '\0';
  local_170[0xb9] = '\0';
  local_170[0xba] = '\0';
  local_170[0xbb] = '\0';
  local_170[0xbc] = '\0';
  local_170[0xbd] = '\0';
  local_170[0xbe] = '\0';
  local_170[0xbf] = '\0';
  local_170[0xb0] = '\0';
  local_170[0xb1] = '\0';
  local_170[0xb2] = '\0';
  local_170[0xb3] = '\0';
  local_170[0xb4] = '\0';
  local_170[0xb5] = '\0';
  local_170[0xb6] = '\0';
  local_170[0xb7] = '\0';
  local_170[200] = '\0';
  local_170[0xc9] = '\0';
  local_170[0xca] = '\0';
  local_170[0xcb] = '\0';
  local_170[0xcc] = '\0';
  local_170[0xcd] = '\0';
  local_170[0xce] = '\0';
  local_170[0xcf] = '\0';
  local_170[0xc0] = '\0';
  local_170[0xc1] = '\0';
  local_170[0xc2] = '\0';
  local_170[0xc3] = '\0';
  local_170[0xc4] = '\0';
  local_170[0xc5] = '\0';
  local_170[0xc6] = '\0';
  local_170[199] = '\0';
  local_170[0xd8] = '\0';
  local_170[0xd9] = '\0';
  local_170[0xda] = '\0';
  local_170[0xdb] = '\0';
  local_170[0xdc] = '\0';
  local_170[0xdd] = '\0';
  local_170[0xde] = '\0';
  local_170[0xdf] = '\0';
  local_170[0xd0] = '\0';
  local_170[0xd1] = '\0';
  local_170[0xd2] = '\0';
  local_170[0xd3] = '\0';
  local_170[0xd4] = '\0';
  local_170[0xd5] = '\0';
  local_170[0xd6] = '\0';
  local_170[0xd7] = '\0';
  local_170[0xe8] = '\0';
  local_170[0xe9] = '\0';
  local_170[0xea] = '\0';
  local_170[0xeb] = '\0';
  local_170[0xec] = '\0';
  local_170[0xed] = '\0';
  local_170[0xee] = '\0';
  local_170[0xef] = '\0';
  local_170[0xe0] = '\0';
  local_170[0xe1] = '\0';
  local_170[0xe2] = '\0';
  local_170[0xe3] = '\0';
  local_170[0xe4] = '\0';
  local_170[0xe5] = '\0';
  local_170[0xe6] = '\0';
  local_170[0xe7] = '\0';
  local_170[0xf8] = '\0';
  local_170[0xf9] = '\0';
  local_170[0xfa] = '\0';
  local_170[0xfb] = '\0';
  local_170[0xfc] = '\0';
  local_170[0xfd] = '\0';
  local_170[0xfe] = '\0';
  local_170[0xff] = '\0';
  local_170[0xf0] = '\0';
  local_170[0xf1] = '\0';
  local_170[0xf2] = '\0';
  local_170[0xf3] = '\0';
  local_170[0xf4] = '\0';
  local_170[0xf5] = '\0';
  local_170[0xf6] = '\0';
  local_170[0xf7] = '\0';
  if (param_2 == (undefined *)0x0) {
    if (param_3 == 0) {
      param_2 = &DAT_00102840;
      goto LAB_0010c014;
    }
    param_2 = &DAT_00102840;
  }
  else if (param_3 == 0) {
LAB_0010c014:
    snprintf(local_170,0x100,(char *)0x100,"%s%s%s",param_2,&DAT_00102842,"ais_log.conf");
    goto LAB_0010c034;
  }
  snprintf(local_170,0x100,(char *)0x100,"%s%s%s_%s%s",param_2,&DAT_00102842,"ais_log",param_3,
           ".conf");
LAB_0010c034:
  __stream = fopen(local_170,"rb");
  if (__stream == (FILE *)0x0) {
    uVar9 = 0xffffffff;
    iVar3 = 0;
  }
  else {
    fseek(__stream,0,2);
    lVar4 = ftell(__stream);
    local_180 = (int)lVar4;
    if ((local_180 < 0x100000) && (__ptr = malloc((long)(local_180 + 1)), __ptr != (byte *)0x0)) {
      fseek(__stream,0,0);
      sVar5 = fread(__ptr,1,(long)local_180,__stream);
      iVar3 = (int)sVar5;
      if (iVar3 < local_180) {
        uVar9 = 0xfffffffd;
      }
      else {
        __ptr[local_180] = 0;
        if (0 < (long)(sVar5 << 0x20)) {
          param5 = (uchar *)((ulong)&local_17c | 1);
          param6 = (uchar *)((ulong)&local_17c | 2);
          param7 = (uchar *)((ulong)&local_17c | 3);
          __s = __ptr;
          do {
            pcVar6 = strchr((char *)__s,10);
            pbVar7 = __ptr + iVar3;
            if (pcVar6 != (char *)0x0) {
              pbVar7 = (byte *)(pcVar6 + 1);
              *pcVar6 = '\0';
            }
            if ((0x23 < *__s) || ((1L << ((ulong)*__s & 0x3f) & 0x800002401U) == 0)) {
              pcVar6 = strchr((char *)__s,0x23);
              if (pcVar6 != (char *)0x0) {
                *pcVar6 = '\0';
              }
              iVar2 = strncmp((char *)__s,"MODULE",6);
              if (iVar2 == 0) {
                local_178 = local_178 & 0xffffffff;
                local_17c = 0;
                iVar2 = sscanf((char *)__s,"MODULE_%d=%d%c%c%c%c",(int *)((long)&local_178 + 4),
                               (int *)&local_178,(uchar *)&local_17c,param5,param6,param7);
                uVar8 = local_17c & 0xff ^ 0x20;
                if (0x19 < (local_17c & 0xff) - 0x61) {
                  uVar8 = local_17c & 0xff;
                }
                if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c298 */
                    /* WARNING: Treating indirect jump as call */
                  uVar9 = (*(code *)(&UNK_0010c2a4 + (ulong)(byte)(&DAT_001039d6)[uVar8 - 0x43] * 4)
                          )();
                  return uVar9;
                }
                uVar8 = local_17c._1_1_ ^ 0x20;
                if (0x19 < local_17c._1_1_ - 0x61) {
                  uVar8 = (uint)local_17c._1_1_;
                }
                if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c3c4 */
                    /* WARNING: Treating indirect jump as call */
                  uVar9 = (*(code *)(&UNK_0010c3d0 + (ulong)(byte)(&DAT_001039e7)[uVar8 - 0x43] * 4)
                          )();
                  return uVar9;
                }
                uVar8 = local_17c._2_1_ ^ 0x20;
                if (0x19 < local_17c._2_1_ - 0x61) {
                  uVar8 = (uint)local_17c._2_1_;
                }
                if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c42c */
                    /* WARNING: Treating indirect jump as call */
                  uVar9 = (*(code *)(&UNK_0010c438 + (ulong)(byte)(&DAT_001039f8)[uVar8 - 0x43] * 4)
                          )();
                  return uVar9;
                }
                uVar8 = local_17c._3_1_ ^ 0x20;
                if (0x19 < local_17c._3_1_ - 0x61) {
                  uVar8 = (uint)local_17c._3_1_;
                }
                if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c494 */
                    /* WARNING: Treating indirect jump as call */
                  uVar9 = (*(code *)(&UNK_0010c4a0 + (ulong)(byte)(&DAT_00103a09)[uVar8 - 0x43] * 4)
                          )(iVar2);
                  return uVar9;
                }
                if (local_178._4_4_ < 0x100) {
                  *(short *)(param_1 + (long)local_178._4_4_ * 2 + 0x22) = (short)local_178;
                }
              }
              else {
                iVar2 = strncmp((char *)__s,"GLOBAL",6);
                if (iVar2 == 0) {
                  local_17c = 0;
                  iVar2 = sscanf((char *)__s,"GLOBAL=%d%c%c%c%c",(int *)&local_178,
                                 (uchar *)&local_17c,param5,param6,param7);
                  uVar8 = local_17c & 0xff ^ 0x20;
                  if (0x19 < (local_17c & 0xff) - 0x61) {
                    uVar8 = local_17c & 0xff;
                  }
                  if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c304 */
                    /* WARNING: Treating indirect jump as call */
                    uVar9 = (*(code *)(&UNK_0010c310 +
                                      (ulong)(byte)(&DAT_00103980)[uVar8 - 0x43] * 4))();
                    return uVar9;
                  }
                  uVar8 = local_17c._1_1_ ^ 0x20;
                  if (0x19 < local_17c._1_1_ - 0x61) {
                    uVar8 = (uint)local_17c._1_1_;
                  }
                  if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c560 */
                    /* WARNING: Treating indirect jump as call */
                    uVar9 = (*(code *)(&UNK_0010c56c +
                                      (ulong)(byte)(&DAT_00103991)[uVar8 - 0x43] * 4))();
                    return uVar9;
                  }
                  uVar8 = local_17c._2_1_ ^ 0x20;
                  if (0x19 < local_17c._2_1_ - 0x61) {
                    uVar8 = (uint)local_17c._2_1_;
                  }
                  if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c5c8 */
                    /* WARNING: Treating indirect jump as call */
                    uVar9 = (*(code *)(&UNK_0010c5d4 +
                                      (ulong)(byte)(&DAT_001039a2)[uVar8 - 0x43] * 4))();
                    return uVar9;
                  }
                  uVar8 = local_17c._3_1_ ^ 0x20;
                  if (0x19 < local_17c._3_1_ - 0x61) {
                    uVar8 = (uint)local_17c._3_1_;
                  }
                  if (uVar8 - 0x43 < 0x11) {
                    /* WARNING: Could not emulate address calculation at 0x0010c630 */
                    /* WARNING: Treating indirect jump as call */
                    uVar9 = (*(code *)(&UNK_0010c110 +
                                      (ulong)*(ushort *)(&DAT_001039b4 + (ulong)(uVar8 - 0x43) * 2)
                                      * 4))(iVar2);
                    return uVar9;
                  }
                  *(short *)(param_1 + 0x20) = (short)local_178;
                }
                else {
                  iVar2 = strncmp((char *)__s,"MEM_SIZE",8);
                  if (iVar2 == 0) {
                    local_180 = 0;
                    sscanf((char *)__s,"MEM_SIZE=%d",&local_180);
                    if (0 < local_180) {
                      *(int *)(param_1 + 0x238) = local_180;
                    }
                  }
                  else {
                    iVar2 = strncmp((char *)__s,"OS_SIZE",7);
                    if (iVar2 == 0) {
                      local_180 = 0;
                      sscanf((char *)__s,"OS_SIZE=%d",&local_180);
                      if (0 < local_180) {
                        *(int *)(param_1 + 0x648) = local_180;
                      }
                    }
                    else {
                      iVar2 = strncmp((char *)__s,"FILE_PATH",9);
                      if (iVar2 == 0) {
                        snprintf((char *)(param_1 + 0x64c),0x100,(char *)0x100,&DAT_0010297f,
                                 __s + 10);
                      }
                      else {
                        iVar2 = strncmp((char *)__s,"FILE_SIZE",9);
                        if (iVar2 == 0) {
                          local_180 = 0;
                          sscanf((char *)__s,"FILE_SIZE=%d",&local_180);
                          if (0 < local_180) {
                            *(int *)(param_1 + 0x74c) = local_180;
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            __s = pbVar7;
          } while ((long)pbVar7 - (long)__ptr < (long)iVar3);
        }
        lVar4 = 0;
        do {
          if ((*(ushort *)(param_1 + 0x22 + lVar4) >> 0xe & 1) != 0) {
            *(undefined1 *)(param_1 + 0x758) = 1;
          }
          lVar4 = lVar4 + 2;
        } while (lVar4 != 0x200);
        uVar9 = 0;
      }
      free(__ptr);
    }
    else {
      uVar9 = 0xfffffffe;
    }
    iVar3 = fclose(__stream);
  }
  if (*(long *)(lVar1 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar3);
  }
  return uVar9;
}


// ==== FUNC snprintf @ 0010c6dc (fileoff-ish base 00100000)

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


// ==== FUNC ais_log_init @ 0010c78c (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 ais_log_init(undefined8 param_1,long param_2)

{
  ushort uVar1;
  long lVar2;
  ushort uVar3;
  int iVar4;
  undefined8 uVar5;
  ulong uVar6;
  ulong uVar7;
  timespec local_58;
  long local_48;
  
  lVar2 = tpidr_el0;
  local_48 = *(long *)(lVar2 + 0x28);
  pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e38);
  if (DAT_001185c0 == '\0') {
    local_58.tv_sec = 0;
    local_58.tv_nsec = 0;
    memset(&DAT_00117e60,0,0x760);
    snprintf(&DAT_00117e60,0x20,(char *)0x20,&DAT_0010297f,"AIS-LOG");
    clock_gettime(1,&local_58);
    DAT_00118088 = local_58.tv_nsec / 1000000 + local_58.tv_sec * 1000;
    DAT_00118098 = 0x20000;
    DAT_001184a8 = 0x20000;
    if (param_2 == 0) {
      snprintf(&DAT_001184ac,0x100,(char *)0x100,&DAT_0010297f,"./ais_log.txt");
    }
    else {
      snprintf(&DAT_001184ac,0x100,(char *)0x100,"%s%s%s","/data/",param_2,&DAT_0010362f);
    }
    DAT_001185ac = 0x8000000;
    DAT_00117e80 = 0x2004;
    uRam0000000000117e8a = 0x2004200420042004;
    _DAT_00117e82 = 0x2004200420042004;
    uRam0000000000117e9a = 0x2004200420042004;
    _DAT_00117e92 = 0x2004200420042004;
    uRam0000000000117eaa = 0x2004200420042004;
    _DAT_00117ea2 = 0x2004200420042004;
    uRam0000000000117eba = 0x2004200420042004;
    _DAT_00117eb2 = 0x2004200420042004;
    uRam0000000000117eca = 0x2004200420042004;
    _DAT_00117ec2 = 0x2004200420042004;
    uRam0000000000117eda = 0x2004200420042004;
    _DAT_00117ed2 = 0x2004200420042004;
    uRam0000000000117eea = 0x2004200420042004;
    _DAT_00117ee2 = 0x2004200420042004;
    uRam0000000000117efa = 0x2004200420042004;
    _DAT_00117ef2 = 0x2004200420042004;
    uRam0000000000117f0a = 0x2004200420042004;
    _DAT_00117f02 = 0x2004200420042004;
    uRam0000000000117f1a = 0x2004200420042004;
    _DAT_00117f12 = 0x2004200420042004;
    uRam0000000000117f2a = 0x2004200420042004;
    _DAT_00117f22 = 0x2004200420042004;
    uRam0000000000117f3a = 0x2004200420042004;
    _DAT_00117f32 = 0x2004200420042004;
    uRam0000000000117f4a = 0x2004200420042004;
    _DAT_00117f42 = 0x2004200420042004;
    uRam0000000000117f5a = 0x2004200420042004;
    _DAT_00117f52 = 0x2004200420042004;
    uRam0000000000117f6a = 0x2004200420042004;
    _DAT_00117f62 = 0x2004200420042004;
    uRam0000000000117f7a = 0x2004200420042004;
    _DAT_00117f72 = 0x2004200420042004;
    uRam0000000000117f8a = 0x2004200420042004;
    _DAT_00117f82 = 0x2004200420042004;
    uRam0000000000117f9a = 0x2004200420042004;
    _DAT_00117f92 = 0x2004200420042004;
    uRam0000000000117faa = 0x2004200420042004;
    _DAT_00117fa2 = 0x2004200420042004;
    uRam0000000000117fba = 0x2004200420042004;
    _DAT_00117fb2 = 0x2004200420042004;
    uRam0000000000117fca = 0x2004200420042004;
    _DAT_00117fc2 = 0x2004200420042004;
    uRam0000000000117fda = 0x2004200420042004;
    _DAT_00117fd2 = 0x2004200420042004;
    uRam0000000000117fea = 0x2004200420042004;
    _DAT_00117fe2 = 0x2004200420042004;
    uRam0000000000117ffa = 0x2004200420042004;
    _DAT_00117ff2 = 0x2004200420042004;
    uRam000000000011800a = 0x2004200420042004;
    _DAT_00118002 = 0x2004200420042004;
    uRam000000000011801a = 0x2004200420042004;
    _DAT_00118012 = 0x2004200420042004;
    uRam000000000011802a = 0x2004200420042004;
    _DAT_00118022 = 0x2004200420042004;
    uRam000000000011803a = 0x2004200420042004;
    _DAT_00118032 = 0x2004200420042004;
    uRam000000000011804a = 0x2004200420042004;
    _DAT_00118042 = 0x2004200420042004;
    uRam000000000011805a = 0x2004200420042004;
    _DAT_00118052 = 0x2004200420042004;
    uRam000000000011806a = 0x2004200420042004;
    _DAT_00118062 = 0x2004200420042004;
    uRam000000000011807a = 0x2004200420042004;
    _DAT_00118072 = 0x2004200420042004;
    if (param_2 != 0) {
      snprintf(&DAT_00117e60,0x20,(char *)0x20,&DAT_0010297f,param_2);
    }
    ais_log_parse(&DAT_00117e60,param_1,param_2);
    uVar3 = DAT_00117e80;
    uVar1 = DAT_00117e80 & 0xefff;
    if ((((DAT_00117e80 >> 0xe & 1) == 0) && (DAT_00117e80 = uVar1, DAT_001185b8 == '\0')) ||
       (DAT_00117e80 = uVar1, DAT_001185b0 = fopen(&DAT_001184ac,"a"), DAT_001185b0 != (FILE *)0x0))
    {
      uVar5 = 0;
    }
    else {
      uVar5 = 0xffffffff;
      uVar6 = _DAT_00117e92 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117e92 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117e92 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117e9a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117e9a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117e9a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117ea2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ea2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117ea2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117eaa & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117eaa >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117eaa =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117eb2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117eb2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117eb2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117eba & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117eba >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117eba =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117ec2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ec2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117ec2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117eca & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117eca >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117eca =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117e82 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117e82 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117e82 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117e8a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117e8a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117e8a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f12 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f12 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f12 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f1a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f1a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f1a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f22 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f22 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f22 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f2a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f2a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f2a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      DAT_00117e80 = DAT_00117e80 & 0xbfff;
      uVar7 = _DAT_00117ee2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ee2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117ee2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117eea & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117eea >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117eea =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117f32 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f32 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117f32 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117f3a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f3a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117f3a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f02 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f02 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f02 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f0a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f0a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f0a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117ef2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ef2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117ef2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117efa & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117efa >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117efa =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f52 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f52 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f52 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117f5a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f5a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117f5a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117ed2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ed2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117ed2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117eda & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117eda >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117eda =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f82 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f82 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f82 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f8a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f8a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f8a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117f92 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f92 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117f92 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f9a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f9a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f9a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f42 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f42 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f42 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117f4a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f4a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117f4a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f62 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f62 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f62 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117f6a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f6a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117f6a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118062 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118062 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118062 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam000000000011806a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam000000000011806a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam000000000011806a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118072 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118072 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118072 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam000000000011807a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam000000000011807a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam000000000011807a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117fa2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fa2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117fa2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117faa & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117faa >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117faa =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117fb2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fb2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117fb2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117fba & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117fba >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117fba =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117fc2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fc2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117fc2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117fca & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117fca >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117fca =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117fd2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117fd2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117fd2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117fda & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117fda >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117fda =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117fe2 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fe2 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117fe2 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam0000000000117fea & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam0000000000117fea >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam0000000000117fea =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00117ff2 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ff2 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00117ff2 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117ffa & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117ffa >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117ffa =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118002 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118002 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118002 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam000000000011800a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam000000000011800a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam000000000011800a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118012 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118012 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118012 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam000000000011801a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam000000000011801a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam000000000011801a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00118022 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118022 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00118022 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = uRam000000000011802a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam000000000011802a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam000000000011802a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118032 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118032 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118032 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = uRam000000000011803a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam000000000011803a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam000000000011803a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar7 = _DAT_00118042 & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118042 >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      _DAT_00118042 =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar7 = uRam000000000011804a & 0xffffffffffffbfff;
      uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                       CONCAT22((short)(uRam000000000011804a >> 0x10),(short)uVar7)) &
              0xffffffffbfffffff;
      uRam000000000011804a =
           CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00118052 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118052 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00118052 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam000000000011805a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam000000000011805a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam000000000011805a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = _DAT_00117f72 & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f72 >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      _DAT_00117f72 =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
      uVar6 = uRam0000000000117f7a & 0xffffffffffffbfff;
      uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                       CONCAT22((short)(uRam0000000000117f7a >> 0x10),(short)uVar6)) &
              0xffffffffbfffffff;
      uRam0000000000117f7a =
           CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
           0xbfffbfffffffffff;
    }
    if ((short)uVar3 < 0) {
      DAT_001179d8 = __open_2("/dev/kmsg",0x80001);
      if (DAT_001179d8 < 0) {
        uVar5 = 0xffffffff;
        uVar6 = _DAT_00117e92 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117e92 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117e92 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117e9a & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117e9a >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117e9a =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117ea2 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ea2 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117ea2 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117eaa & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117eaa >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117eaa =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117eb2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117eb2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117eb2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117eba & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117eba >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117eba =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        _DAT_00117e30 = _DAT_00117e30 & 0xffffffff;
        uVar6 = _DAT_00117ec2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ec2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117ec2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117eca & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117eca >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117eca =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        DAT_00117e80 = DAT_00117e80 & 0x7fff;
        uVar6 = _DAT_00117ed2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ed2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117ed2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117eda & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117eda >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117eda =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117e82 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117e82 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117e82 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117e8a & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117e8a >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117e8a =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117ee2 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117ee2 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117ee2 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117eea & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117eea >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117eea =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117ef2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ef2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117ef2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117efa & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117efa >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117efa =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117f12 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f12 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117f12 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f1a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f1a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f1a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117f02 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f02 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117f02 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f0a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f0a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f0a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117f22 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f22 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117f22 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117f2a & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f2a >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117f2a =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f42 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f42 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f42 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f4a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f4a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f4a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f32 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f32 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f32 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f3a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f3a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f3a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f52 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f52 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f52 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f5a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f5a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f5a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117f62 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117f62 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117f62 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f6a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f6a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f6a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f72 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f72 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f72 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f7a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f7a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f7a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f82 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f82 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f82 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f8a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f8a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f8a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117f92 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117f92 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117f92 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117f9a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117f9a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117f9a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117fa2 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117fa2 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117fa2 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117faa & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117faa >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117faa =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117fb2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fb2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117fb2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117fba & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117fba >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117fba =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117fc2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fc2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117fc2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117fca & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117fca >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117fca =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00117fd2 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00117fd2 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00117fd2 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117fda & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117fda >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117fda =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117fe2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117fe2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117fe2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam0000000000117fea & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam0000000000117fea >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam0000000000117fea =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00117ff2 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00117ff2 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00117ff2 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = uRam0000000000117ffa & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam0000000000117ffa >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam0000000000117ffa =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00118002 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118002 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00118002 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011800a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011800a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011800a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00118012 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118012 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00118012 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011801a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011801a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011801a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00118022 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118022 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00118022 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011802a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011802a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011802a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00118032 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118032 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00118032 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = uRam000000000011803a & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),
                         CONCAT22((short)(uRam000000000011803a >> 0x10),(short)uVar6)) &
                0xffffffff7fffffff;
        uRam000000000011803a =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00118042 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118042 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00118042 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011804a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011804a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011804a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00118052 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118052 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00118052 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011805a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011805a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011805a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar6 = _DAT_00118062 & 0xffffffffffff7fff;
        uVar7 = CONCAT44((int)(uVar6 >> 0x20),CONCAT22((short)(_DAT_00118062 >> 0x10),(short)uVar6))
                & 0xffffffff7fffffff;
        _DAT_00118062 =
             CONCAT26((short)(uVar7 >> 0x30),CONCAT24((short)(uVar6 >> 0x20),(int)uVar7)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011806a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011806a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011806a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = _DAT_00118072 & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),CONCAT22((short)(_DAT_00118072 >> 0x10),(short)uVar7))
                & 0xffffffff7fffffff;
        _DAT_00118072 =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
        uVar7 = uRam000000000011807a & 0xffffffffffff7fff;
        uVar6 = CONCAT44((int)(uVar7 >> 0x20),
                         CONCAT22((short)(uRam000000000011807a >> 0x10),(short)uVar7)) &
                0xffffffff7fffffff;
        uRam000000000011807a =
             CONCAT26((short)(uVar6 >> 0x30),CONCAT24((short)(uVar7 >> 0x20),(int)uVar6)) &
             0x7fff7fffffffffff;
      }
      else {
        pthread_mutex_init((pthread_mutex_t *)&DAT_00117de0,(pthread_mutexattr_t *)0x0);
        pthread_mutex_init((pthread_mutex_t *)&DAT_00117e08,(pthread_mutexattr_t *)0x0);
        uVar5 = 0;
        _DAT_00117e30 = 0x100000001;
      }
      pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e08);
      if (DAT_00117e30 == 0) {
        _DAT_00117e30 = CONCAT44(DAT_00117e34,1);
      }
      pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e08);
    }
    DAT_001185c0 = '\x01';
  }
  else {
    uVar5 = 0;
  }
  iVar4 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e38);
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar4);
  }
  return uVar5;
}


// ==== FUNC ais_log_uninit @ 0010cd34 (fileoff-ish base 00100000)

undefined8 ais_log_uninit(void)

{
  ushort uVar1;
  
  pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e38);
  uVar1 = DAT_00117e80;
  if (DAT_001185c0 != '\0') {
    DAT_001185c0 = '\0';
    if (((DAT_00117e80 >> 0xc & 1) != 0) && (DAT_00118090 != (void *)0x0)) {
      free(DAT_00118090);
      DAT_00118090 = (void *)0x0;
    }
    if (((uVar1 >> 0xe & 1) != 0) && (DAT_001185b0 != (FILE *)0x0)) {
      fclose(DAT_001185b0);
      DAT_001185b0 = (FILE *)0x0;
    }
    if ((short)uVar1 < 0) {
      pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e08);
      if (DAT_00117e30 != 0) {
        DAT_00117e30 = 0;
      }
      pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e08);
      if (0 < DAT_001179d8) {
        close(DAT_001179d8);
      }
    }
    if (0 < DAT_001185c4) {
      close(DAT_001185c4);
      DAT_001185c4 = 0;
    }
  }
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e38);
  return 0;
}


// ==== FUNC ais_log_set_level @ 0010ce18 (fileoff-ish base 00100000)

undefined8 ais_log_set_level(uint param_1,ushort param_2)

{
  if (0x100 < param_1) {
    return 0xffffffff;
  }
  if (DAT_001185c0 == '\0') {
    return 0xfffffffe;
  }
  if (param_1 == 0x100) {
    DAT_00117e80 = DAT_00117e80 & 0xf000 | param_2;
    return 0;
  }
  *(ushort *)(&DAT_00117e82 + (ulong)param_1 * 2) =
       *(ushort *)(&DAT_00117e82 + (ulong)param_1 * 2) & 0xf000 | param_2;
  return 0;
}


// ==== FUNC ais_log_unsafe @ 0010ce88 (fileoff-ish base 00100000)

void ais_log_unsafe(uint param_1,int param_2,undefined8 param_3,undefined8 param_4,
                   undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  undefined8 uVar2;
  long lVar3;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  if (param_1 < 0x100) {
    if (DAT_001185c0 == '\0') {
      uVar2 = 0xfffffffe;
    }
    else if (((int)(DAT_00117e80 & 0xfff) < param_2) &&
            ((int)(*(ushort *)(&DAT_00117e82 + (ulong)param_1 * 2) & 0xfff) < param_2)) {
      uVar2 = 0xfffffffd;
    }
    else {
      ppuStack_68 = &local_70;
      puStack_60 = auStack_a0;
      uStack_58 = 0xffffff80ffffffd8;
      local_70 = (undefined1 *)register0x00000008;
      uVar2 = ais_log_va(&DAT_00117e60,(ulong)param_1,param_2,param_3,&local_70);
    }
  }
  else {
    uVar2 = 0xffffffff;
  }
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar2);
  }
  return;
}


// ==== FUNC ais_log @ 0010cf9c (fileoff-ish base 00100000)

undefined4
ais_log(ulong param_1,int param_2,undefined8 param_3,undefined8 param_4,undefined8 param_5,
       undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  undefined4 uVar2;
  uint uVar3;
  long lVar4;
  undefined1 auStack_d0 [8];
  undefined8 local_c8;
  undefined8 uStack_c0;
  undefined8 local_b8;
  undefined8 uStack_b0;
  undefined8 local_a8;
  undefined1 *local_a0;
  undefined1 **ppuStack_98;
  undefined1 *puStack_90;
  undefined8 uStack_88;
  
  lVar1 = tpidr_el0;
  lVar4 = *(long *)(lVar1 + 0x28);
  if ((uint)param_1 < 0x100) {
    if (DAT_001185c0 == '\0') {
      uVar2 = 0xfffffffe;
    }
    else if ((int)(DAT_00117e80 & 0xfff) < param_2) {
      uVar2 = 0xfffffffd;
      if (param_2 <= (int)(*(ushort *)(&DAT_00117e82 + (param_1 & 0xffffffff) * 2) & 0xfff)) {
        uVar2 = 0;
      }
    }
    else {
      uVar2 = 0;
    }
  }
  else {
    uVar2 = 0xffffffff;
  }
  local_c8 = param_4;
  uStack_c0 = param_5;
  local_b8 = param_6;
  uStack_b0 = param_7;
  local_a8 = param_8;
  if (param_2 < 5) {
    pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e38);
    uStack_88 = 0xffffff80ffffffd8;
    local_a0 = (undefined1 *)register0x00000008;
    ppuStack_98 = &local_a0;
    puStack_90 = auStack_d0;
    uVar2 = ais_log_va(&DAT_00117e60,param_1 & 0xffffffff,param_2,param_3,&local_a0);
    uVar3 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e38);
    param_1 = (ulong)uVar3;
  }
  if (*(long *)(lVar1 + 0x28) != lVar4) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(param_1);
  }
  return uVar2;
}


// ==== FUNC ais_log_flush_unsafe @ 0010d114 (fileoff-ish base 00100000)

undefined8 ais_log_flush_unsafe(void)

{
  ushort uVar1;
  
  uVar1 = DAT_00117e80;
  if ((DAT_00117e80 >> 0xe & 1) != 0) {
    fflush(DAT_001185b0);
  }
  if ((short)uVar1 < 0) {
    fflush(*(FILE **)PTR_stdout_0010e240);
  }
  return 0;
}


// ==== FUNC ais_log_flush @ 0010d168 (fileoff-ish base 00100000)

undefined8 ais_log_flush(void)

{
  ushort uVar1;
  
  pthread_mutex_lock((pthread_mutex_t *)&DAT_00117e38);
  uVar1 = DAT_00117e80;
  if ((DAT_00117e80 >> 0xe & 1) != 0) {
    fflush(DAT_001185b0);
  }
  if ((short)uVar1 < 0) {
    fflush(*(FILE **)PTR_stdout_0010e240);
  }
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_00117e38);
  return 0;
}


// ==== FUNC ais_log_kpi @ 0010d1d4 (fileoff-ish base 00100000)

ulong ais_log_kpi(uint param_1)

{
  uint uVar1;
  ulong uVar2;
  size_t sVar3;
  
  uVar2 = __open_2("/sys/kernel/debug/bootkpi/kpi_values",1);
  DAT_001185c4 = (int)uVar2;
  if ((param_1 < 10) && (DAT_001185c4 != 0)) {
    sVar3 = strlen(s_DRIVER_Camera_Init_0010f5f0 + (ulong)param_1 * 0x40);
    uVar2 = __write_chk(uVar2 & 0xffffffff,s_DRIVER_Camera_Init_0010f5f0 + (ulong)param_1 * 0x40,
                        sVar3 + 1,0xffffffffffffffff);
  }
  if (0 < DAT_001185c4) {
    uVar1 = close(DAT_001185c4);
    uVar2 = (ulong)uVar1;
    DAT_001185c4 = 0;
  }
  return uVar2;
}


// ==== FUNC init_have_lse_atomics @ 0010d26c (fileoff-ish base 00100000)

void init_have_lse_atomics(void)

{
  uint uVar1;
  int iVar2;
  undefined8 uVar3;
  uint uVar4;
  char acStack_6c [92];
  
  uVar3 = getauxval(0x10);
  if (((uint)uVar3 >> 8 & 1) == 0) {
    DAT_001185c8 = 0;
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
  DAT_001185c8 = uVar4 != 0;
  return;
}


// ==== FUNC FUN_0010d310 @ 0010d310 (fileoff-ish base 00100000)

void FUN_0010d310(void)

{
  (*(code *)PTR_0010e258)();
  return;
}


