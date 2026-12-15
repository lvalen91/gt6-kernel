// ==== FUNC __on_dlclose @ 00102000 (fileoff-ish base 00100000)

void __on_dlclose(void)

{
  __cxa_finalize(&PTR_LOOP_00104000);
  return;
}


// ==== FUNC __emutls_unregister_key @ 0010200c (fileoff-ish base 00100000)

void __emutls_unregister_key(void)

{
  return;
}


// ==== FUNC fibo_carcam_init @ 00102014 (fileoff-ish base 00100000)

CCAM_FD_S * fibo_carcam_init(int *param_1)

{
  long lVar1;
  int iVar2;
  int iVar3;
  char *pcVar4;
  undefined8 uVar5;
  CCAM_FD_S *__s;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  uStack_68 = 0;
  local_70 = 0;
  uStack_58 = 0;
  uStack_60 = 0;
  __android_log_print(4,&DAT_00101378,"%s called, ccam_init = %p.","fibo_carcam_init",param_1);
  if ((param_1 == (int *)0x0) || (*(long *)(param_1 + 2) == 0)) {
    pcVar4 = "invalid init param for initialize.\n";
  }
  else {
    local_70 = CONCAT44(0x400,(undefined4)local_70);
    iVar2 = ais_initialize(&local_70);
    if (iVar2 == 0) {
      __s = malloc(0x9e8);
      if (__s == (CCAM_FD_S *)0x0) {
        __android_log_print(6,&DAT_00101378,"failed to malloc memory.\n");
        ais_uninitialize();
      }
      else {
        memset(__s,0,0x9e8);
        *(undefined8 *)(__s + 0x74) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x6c) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x58) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x50) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x68) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x60) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x48) = 0xffffffffffffffff;
        *(undefined8 *)(__s + 0x40) = 0xffffffffffffffff;
        iVar2 = *param_1;
        iVar3 = get_inputs_num(__s,iVar2);
        if (iVar3 == 0) {
          __android_log_print(6,&DAT_00101378,"failed to get inputs number.\n");
        }
        *(int *)(__s + 0x38) = iVar2;
        *(int *)(__s + 0x3c) = iVar3;
        uVar5 = *(undefined8 *)(param_1 + 2);
        *(undefined4 *)__s = 0x4d414343;
        *(undefined8 *)(__s + 0x80) = uVar5;
        DAT_00106000 = __s;
        __android_log_print(4,&DAT_00101378,"%s called, fd = %p","fibo_carcam_init",__s);
      }
      goto LAB_001020b8;
    }
    pcVar4 = "failed to initialize ais.\n";
  }
  __android_log_print(6,&DAT_00101378,pcVar4);
  __s = (CCAM_FD_S *)0x0;
LAB_001020b8:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return __s;
}


// ==== FUNC get_inputs_num @ 001021b0 (fileoff-ish base 00100000)

/* get_inputs_num(CCAM_FD_S*, int) */

void get_inputs_num(CCAM_FD_S *param_1,int param_2)

{
  undefined4 uVar1;
  long lVar2;
  int iVar3;
  ulong uVar4;
  ulong uVar5;
  undefined4 *puVar6;
  uint local_56c;
  int local_568 [80];
  int local_428;
  int local_2e8;
  int local_1a8;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  if (param_2 < 0) {
    iVar3 = ais_query_inputs(0,0,&local_56c);
    if (iVar3 != 0) goto LAB_00102288;
    if (local_56c == 0) goto LAB_001022fc;
    uVar5 = 0;
    do {
      __android_log_print(4,&DAT_00101378,"success to get inputs number, i(%d), dev_idx(%d).\n",
                          uVar5 & 0xffffffff,param_2);
      *(int *)(param_1 + uVar5 * 4 + 0x40) = (int)uVar5;
      uVar4 = (ulong)local_56c;
      uVar5 = uVar5 + 1;
    } while (uVar5 < uVar4);
  }
  else {
    local_568[0] = param_2;
    local_428 = param_2;
    local_2e8 = param_2;
    local_1a8 = param_2;
    iVar3 = ais_query_inputs(local_568,4,&local_56c);
    if (iVar3 != 0) {
LAB_00102288:
      __android_log_print(6,&DAT_00101378,"failed to get inputs number, dev_idx(%d).\n",param_2);
      local_56c = 0;
      goto LAB_00102320;
    }
    if (local_56c == 0) {
LAB_001022fc:
      uVar4 = 0;
    }
    else {
      uVar5 = 0;
      puVar6 = (undefined4 *)((ulong)local_568 | 4);
      do {
        __android_log_print(4,&DAT_00101378,
                            "success to get inputs number, inputs_info[%d].desc(%d), inputs_info[%d].dev_idx(%d).\n"
                            ,uVar5 & 0xffffffff,*puVar6,uVar5 & 0xffffffff,puVar6[-1]);
        uVar1 = *puVar6;
        puVar6 = puVar6 + 0x50;
        *(undefined4 *)(param_1 + uVar5 * 4 + 0x40) = uVar1;
        uVar4 = (ulong)local_56c;
        uVar5 = uVar5 + 1;
      } while (uVar5 < uVar4);
    }
  }
  __android_log_print(4,&DAT_00101378,"success to get inputs number, inputs_num(%d), dev_idx(%d).\n"
                      ,uVar4,param_2);
LAB_00102320:
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_56c);
  }
  return;
}


// ==== FUNC fibo_carcam_ioctl @ 00102354 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 fibo_carcam_ioctl(CCAM_FD_S *param_1,int param_2,ccam_param_conf_t *param_3,int param_4)

{
  int iVar1;
  uint uVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  int iVar6;
  GraphicBuffer *pGVar7;
  long lVar8;
  long lVar9;
  size_t __len;
  char *pcVar10;
  undefined8 uVar11;
  undefined4 uVar12;
  undefined4 uVar13;
  long lVar14;
  CCAM_FD_S *pCVar15;
  void *pvVar16;
  uint uVar17;
  CCAM_FD_S *pCVar18;
  long lVar19;
  CCAM_FD_S *pCVar20;
  ulong uVar21;
  long lVar22;
  ulong local_d0;
  undefined8 uStack_c8;
  void *local_c0;
  uint local_b8;
  undefined4 uStack_b4;
  undefined2 local_b0;
  undefined1 uStack_ae;
  undefined1 uStack_ad;
  undefined4 uStack_ac;
  void *local_a8;
  long local_70;
  
  lVar3 = tpidr_el0;
  local_70 = *(long *)(lVar3 + 0x28);
  uVar2 = param_2 - 9;
  if (1 < uVar2) {
    __android_log_print(4,&DAT_00101378,
                        "%s called, handle = %p, cmd = %d, param = %p, param_size = %d.",
                        "fibo_carcam_ioctl",param_1,param_2,param_3,param_4);
  }
  if ((param_1 == (CCAM_FD_S *)0x0) || (*(int *)param_1 != 0x4d414343)) {
    __android_log_print(6,&DAT_00101378,"%s called, MODULE_VERIFY_FAILED","fibo_carcam_ioctl");
    uVar12 = 0x80000002;
    goto LAB_0010247c;
  }
  uVar12 = 0x80000008;
  switch(param_2) {
  case 0:
    if (param_4 == 4) {
      iVar6 = *(int *)(param_1 + 0x3c);
      if (iVar6 == 0) {
        iVar6 = get_inputs_num(param_1,*(int *)(param_1 + 0x38));
        *(int *)(param_1 + 0x3c) = iVar6;
      }
      *(int *)param_3 = iVar6;
      uVar12 = 0x80000001;
      if (*(int *)(param_1 + 0x3c) != 0) {
        uVar12 = 0;
      }
    }
    else {
LAB_001026e4:
      uVar12 = 0x80000007;
    }
    goto joined_r0x00102518;
  case 1:
    if (param_4 != 0x10) goto LAB_001026e4;
    iVar6 = *(int *)param_3;
    pCVar20 = param_1 + (long)iVar6 * 8 + 0x88;
    if (*(long *)pCVar20 == 0) {
      iVar1 = iVar6;
      if (-1 < *(int *)(param_1 + (long)iVar6 * 4 + 0x40)) {
        iVar1 = *(int *)(param_1 + (long)iVar6 * 4 + 0x40);
      }
      lVar14 = ais_open(iVar1);
      if (lVar14 != 0) {
        *(long *)pCVar20 = lVar14;
        __android_log_print(4,&DAT_00101378,
                            "success to open camera for input_idx(%d), qcarcam_hndl(%p).\n",iVar6,
                            lVar14);
        iVar6 = set_event_callback(param_1,iVar6,true);
        if (iVar6 != 0) goto LAB_001028f8;
        uVar12 = 0;
        *(undefined8 *)(param_3 + 8) = *(undefined8 *)(param_1 + (long)*(int *)param_3 * 8 + 0x88);
        break;
      }
      __android_log_print(6,&DAT_00101378,"failed to open camera for input_idx(%d).\n",iVar6);
      *(undefined8 *)pCVar20 = 0;
    }
    else {
      __android_log_print(6,&DAT_00101378,
                          "unexpected handler for open camera, input_idx(%d), qcarcam_hndl(%p).\n",
                          iVar6);
    }
    uVar12 = 0x80000009;
joined_r0x00102518:
    if (uVar2 < 2) goto LAB_0010247c;
    goto LAB_00103234;
  case 2:
    if (param_4 != 8) goto LAB_001026e4;
    lVar14 = *(long *)param_3;
    if (*(long *)(param_1 + 0x88) == lVar14) {
      uVar17 = 0;
    }
    else if (*(long *)(param_1 + 0x90) == lVar14) {
      uVar17 = 1;
    }
    else if (*(long *)(param_1 + 0x98) == lVar14) {
      uVar17 = 2;
    }
    else if (*(long *)(param_1 + 0xa0) == lVar14) {
      uVar17 = 3;
    }
    else {
      if (*(long *)(param_1 + 0xa8) != lVar14) break;
      uVar17 = 4;
    }
    iVar6 = set_event_callback(param_1,uVar17,false);
    if (iVar6 == 0) {
      param_1 = param_1 + (ulong)uVar17 * 8 + 0x88;
      if (*(long *)param_1 == 0) {
        pcVar10 = "unexpected handler for close camera, input_idx(%d), qcarcam_hndl(%p).\n";
        uVar11 = 0;
      }
      else {
        iVar6 = ais_close();
        if (iVar6 == 0) {
          *(undefined8 *)param_1 = 0;
          pcVar10 = "success to close camera for input_idx(%d).\n";
          goto LAB_001031f4;
        }
        uVar11 = *(undefined8 *)param_1;
        pcVar10 = "failed to close camera for input_idx(%d), qcarcam_hndl(%p).\n";
      }
      __android_log_print(6,&DAT_00101378,pcVar10,uVar17,uVar11);
      uVar12 = 0x8000000a;
    }
    else {
LAB_001028f8:
      uVar12 = 0x80000012;
    }
    break;
  case 3:
    if (param_4 != 0x48) goto LAB_001026e4;
    if (-1 < *(int *)param_3) {
      iVar6 = set_camera_params(param_1,*(int *)param_3,param_3);
      uVar13 = 0x80000015;
LAB_00102590:
      uVar12 = 0;
      if (iVar6 != 0) {
        uVar12 = uVar13;
      }
    }
    break;
  case 4:
    if (param_4 != 0x48) goto LAB_001026e4;
    if (-1 < *(int *)param_3) {
      iVar6 = get_camera_params(param_1,*(int *)param_3,param_3);
      uVar13 = 0x80000016;
      goto LAB_00102590;
    }
    break;
  case 5:
    if (param_4 != 8) goto LAB_001026e4;
    lVar14 = *(long *)param_3;
    if (*(long *)(param_1 + 0x88) == lVar14) {
      lVar14 = 0;
    }
    else if (*(long *)(param_1 + 0x90) == lVar14) {
      lVar14 = 1;
    }
    else if (*(long *)(param_1 + 0x98) == lVar14) {
      lVar14 = 2;
    }
    else if (*(long *)(param_1 + 0xa0) == lVar14) {
      lVar14 = 3;
    }
    else {
      if (*(long *)(param_1 + 0xa8) != lVar14) break;
      lVar14 = 4;
    }
    pCVar20 = param_1 + lVar14 * 8 + 0x54;
    iVar6 = *(int *)pCVar20;
    uVar17 = (uint)lVar14;
    if (iVar6 < 0) {
      if (*(int *)(param_1 + lVar14 * 8 + 0x58) < 0) {
        uStack_b4 = (undefined4)DAT_00100c40;
        local_b0 = (undefined2)((ulong)DAT_00100c40 >> 0x20);
        uStack_ae = (undefined1)((ulong)DAT_00100c40 >> 0x30);
        uStack_ad = (undefined1)((ulong)DAT_00100c40 >> 0x38);
        uStack_ac = 0;
        iVar6 = set_camera_params(param_1,uVar17,(ccam_param_conf_t *)&local_b8);
        if ((iVar6 == 0) &&
           (iVar6 = get_camera_params(param_1,uVar17,(ccam_param_conf_t *)&local_b8), iVar6 == 0)) {
          *(ulong *)pCVar20 = CONCAT44(uStack_ac,CONCAT13(uStack_ad,CONCAT12(uStack_ae,local_b0)));
        }
        iVar6 = *(int *)pCVar20;
        if (0 < iVar6) goto LAB_00102a08;
      }
LAB_00102998:
      if (*(int *)(param_1 + lVar14 * 8 + 0x58) < 1) {
        iVar6 = 0x780;
        *(undefined8 *)pCVar20 = DAT_00100c38;
      }
    }
    else if (iVar6 < 1) goto LAB_00102998;
LAB_00102a08:
    uVar11 = DAT_00100c30;
    pCVar20 = param_1 + lVar14 * 8 + 0x88;
    if (*(long *)pCVar20 == 0) {
      pcVar10 = "unexpected handler for init graphic buffers, input_idx(%d), qcarcam_hndl(%p).\n";
      goto LAB_00102db8;
    }
    *(undefined4 *)(param_1 + lVar14 * 0x18 + 0xb0) = 0x7080003;
    *(CCAM_FD_S **)(param_1 + lVar14 * 0x18 + 0xb8) = param_1 + lVar14 * 0x140 + 0x128;
    pCVar18 = param_1 + lVar14 * 0x18 + 0xc0;
    *(undefined8 *)pCVar18 = uVar11;
    pCVar15 = param_1 + lVar14 * 8 + 0x58;
    __android_log_print(6,&DAT_00101378,
                        "graphic buffers init for dev_idx = (%d), input_idx(%d), w(%d) - h(%d).\n",
                        *(undefined4 *)(param_1 + 0x38),lVar14,iVar6,*(int *)pCVar15);
    uVar4 = _UNK_00100c58;
    uVar11 = _DAT_00100c50;
    if (*(uint *)pCVar18 != 0) {
      uVar21 = 0;
      lVar19 = lVar14 * 0x60;
      lVar9 = lVar14 * 0x20 + 0x768;
      lVar22 = lVar14 * 0x140;
      do {
        iVar6 = *(int *)(param_1 + 0x38);
        pGVar7 = operator_new(0x108);
        uVar5 = s_<Unknown>_00101326._0_8_;
        if (iVar6 == 1) {
          uStack_b4 = 0;
          local_b0 = 0;
          uStack_ad = 0;
          uStack_ac = 0;
          local_b8 = 0x12;
          local_a8 = (void *)0x0;
          ((char *)((ulong)&local_b8 | 1))[8] = '>';
          *(undefined8 *)((ulong)&local_b8 | 1) = uVar5;
          uStack_ae = 0;
          android::GraphicBuffer::GraphicBuffer(pGVar7,0xf00,0x870,0x120,0x130,&local_b8);
          pvVar16 = *(void **)(param_1 + lVar9);
          android::RefBase::incStrong(pGVar7);
          if (pvVar16 != (void *)0x0) {
            android::RefBase::decStrong(pvVar16);
          }
          if (pvVar16 != *(void **)(param_1 + lVar9)) {
            android::sp_report_race();
          }
          *(GraphicBuffer **)(param_1 + lVar9) = pGVar7;
          if ((local_b8 & 1) != 0) {
            operator_delete(local_a8);
          }
          lVar8 = android::GraphicBuffer::getNativeBuffer();
          lVar8 = *(long *)(lVar8 + 0x60);
          *(undefined8 *)(param_1 + lVar22 + 0x170) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x168) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x160) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x158) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x150) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x148) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x130) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x128) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x140) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x138) = 0;
          *(undefined4 *)(param_1 + lVar22 + 0x170) = 1;
          *(undefined8 *)(param_1 + lVar22 + 0x130) = uVar4;
          *(undefined8 *)(param_1 + lVar22 + 0x128) = uVar11;
          __len = 0xfd2000;
          *(long *)(param_1 + lVar22 + 0x138) = (long)*(int *)(lVar8 + 0xc);
          iVar6 = *(int *)(lVar8 + 0xc);
          *(undefined4 *)(param_1 + lVar19 + 0x80c) = 0xfd2000;
        }
        else {
          iVar6 = *(int *)(param_1 + lVar14 * 8 + 0x54);
          iVar1 = *(int *)pCVar15;
          local_d0 = 0x12;
          local_c0 = (void *)0x0;
          ((char *)((ulong)&local_d0 | 1))[8] = '>';
          *(undefined8 *)((ulong)&local_d0 | 1) = uVar5;
          uStack_c8 = 0;
          android::GraphicBuffer::GraphicBuffer(pGVar7,iVar6,iVar1,0x120,0x130,&local_d0);
          pvVar16 = *(void **)(param_1 + lVar9);
          android::RefBase::incStrong(pGVar7);
          if (pvVar16 != (void *)0x0) {
            android::RefBase::decStrong(pvVar16);
          }
          if (pvVar16 != *(void **)(param_1 + lVar9)) {
            android::sp_report_race();
          }
          *(GraphicBuffer **)(param_1 + lVar9) = pGVar7;
          if ((local_d0 & 1) != 0) {
            operator_delete(local_c0);
          }
          lVar8 = android::GraphicBuffer::getNativeBuffer();
          lVar8 = *(long *)(lVar8 + 0x60);
          *(undefined8 *)(param_1 + lVar22 + 0x170) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x168) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x130) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x128) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x160) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x158) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x150) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x148) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x140) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x138) = 0;
          *(undefined4 *)(param_1 + lVar22 + 0x170) = 1;
          iVar1 = *(int *)(param_1 + lVar14 * 8 + 0x54);
          *(int *)(param_1 + lVar22 + 0x128) = iVar1;
          iVar6 = *(int *)pCVar15;
          iVar1 = iVar1 * 2;
          *(int *)(param_1 + lVar22 + 0x130) = iVar1;
          iVar1 = iVar6 * iVar1;
          *(int *)(param_1 + lVar22 + 300) = iVar6;
          *(int *)(param_1 + lVar22 + 0x134) = iVar1;
          __len = (size_t)iVar1;
          *(long *)(param_1 + lVar22 + 0x138) = (long)*(int *)(lVar8 + 0xc);
          iVar6 = *(int *)(lVar8 + 0xc);
          *(int *)(param_1 + lVar19 + 0x80c) = iVar1;
        }
        *(int *)(param_1 + lVar19 + 0x808) = iVar6;
        pvVar16 = mmap((void *)0x0,__len,3,1,iVar6,0);
        *(void **)(param_1 + lVar19 + 0x810) = pvVar16;
        *(undefined4 *)(param_1 + lVar19 + 0x818) = 1;
        uVar21 = uVar21 + 1;
        lVar19 = lVar19 + 0x18;
        lVar9 = lVar9 + 8;
        lVar22 = lVar22 + 0x50;
      } while (uVar21 < *(uint *)pCVar18);
    }
    iVar6 = ais_s_buffers(*(undefined8 *)pCVar20,param_1 + lVar14 * 0x18 + 0xb0);
    if (iVar6 == 0) {
      __android_log_print(4,&DAT_00101378,"success to init graphic buffers for input_idx(%d).\n",
                          lVar14);
      if (*(long *)pCVar20 == 0) {
        pcVar10 = "unexpected handler for start stream, input_idx(%d), qcarcam_hndl(%p).\n";
        uVar11 = 0;
      }
      else {
        iVar6 = ais_start();
        if (iVar6 == 0) {
          pcVar10 = "success to start stream for input_idx(%d).\n";
          goto LAB_001031f4;
        }
        uVar11 = *(undefined8 *)pCVar20;
        pcVar10 = "failed to start stream for input_idx(%d), qcarcam_hndl(%p).\n";
      }
      __android_log_print(6,&DAT_00101378,pcVar10,lVar14,uVar11);
      uVar12 = 0x8000000b;
    }
    else {
      __android_log_print(6,&DAT_00101378,"failed to init graphic buffers for input_idx(%d).\n",
                          lVar14);
      uVar12 = 0x80000011;
    }
    break;
  case 6:
    if (param_4 != 8) goto LAB_001026e4;
    lVar14 = *(long *)param_3;
    if (*(long *)(param_1 + 0x88) == lVar14) {
      lVar14 = 0;
    }
    else if (*(long *)(param_1 + 0x90) == lVar14) {
      lVar14 = 1;
    }
    else if (*(long *)(param_1 + 0x98) == lVar14) {
      lVar14 = 2;
    }
    else if (*(long *)(param_1 + 0xa0) == lVar14) {
      lVar14 = 3;
    }
    else {
      if (*(long *)(param_1 + 0xa8) != lVar14) break;
      lVar14 = 4;
    }
    pCVar20 = param_1 + lVar14 * 8 + 0x88;
    if (*(long *)pCVar20 == 0) {
      pcVar10 = "unexpected handler for stop stream, input_idx(%d), qcarcam_hndl(%p).\n";
      uVar11 = 0;
LAB_00102e74:
      __android_log_print(6,&DAT_00101378,pcVar10,lVar14,uVar11);
      uVar12 = 0x8000000c;
      break;
    }
    iVar6 = ais_stop();
    if (iVar6 != 0) {
      uVar11 = *(undefined8 *)pCVar20;
      pcVar10 = "failed to stop stream for input_idx(%d), qcarcam_hndl(%p).\n";
      goto LAB_00102e74;
    }
    __android_log_print(4,&DAT_00101378,"success to stop stream for input_idx(%d).\n",lVar14);
    if (*(long *)pCVar20 != 0) {
      if (*(uint *)(param_1 + lVar14 * 0x18 + 0xc0) != 0) {
        lVar9 = lVar14 * 0x20 + 0x768;
        uVar21 = 0;
        lVar22 = lVar14 * 0x60;
        lVar19 = lVar14 * 0x140 + 0x128;
        do {
          munmap(*(void **)(param_1 + lVar22 + 0x810),(long)*(int *)(param_1 + lVar22 + 0x80c));
          pCVar20 = param_1 + lVar19;
          *(undefined8 *)(param_1 + lVar22 + 0x818) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x810) = 0;
          *(undefined8 *)(param_1 + lVar22 + 0x808) = 0;
          *(undefined8 *)(pCVar20 + 0x38) = 0;
          *(undefined8 *)(pCVar20 + 0x30) = 0;
          *(undefined8 *)(pCVar20 + 0x48) = 0;
          *(undefined8 *)(pCVar20 + 0x40) = 0;
          *(undefined8 *)(pCVar20 + 0x18) = 0;
          *(undefined8 *)(pCVar20 + 0x10) = 0;
          *(undefined8 *)(pCVar20 + 0x28) = 0;
          *(undefined8 *)(pCVar20 + 0x20) = 0;
          *(undefined8 *)(pCVar20 + 8) = 0;
          *(undefined8 *)pCVar20 = 0;
          pvVar16 = *(void **)(param_1 + lVar9);
          if (pvVar16 != (void *)0x0) {
            android::RefBase::decStrong(pvVar16);
            if (pvVar16 != *(void **)(param_1 + lVar9)) {
              android::sp_report_race();
            }
            *(undefined8 *)(param_1 + lVar9) = 0;
          }
          pvVar16 = *(void **)(param_1 + lVar9);
          if (pvVar16 != (void *)0x0) {
            android::RefBase::decStrong(pvVar16);
          }
          if (pvVar16 != *(void **)(param_1 + lVar9)) {
            android::sp_report_race();
          }
          *(undefined8 *)(param_1 + lVar9) = 0;
          uVar21 = uVar21 + 1;
          lVar9 = lVar9 + 8;
          lVar19 = lVar19 + 0x50;
          lVar22 = lVar22 + 0x18;
        } while (uVar21 < *(uint *)(param_1 + lVar14 * 0x18 + 0xc0));
      }
      *(undefined8 *)(param_1 + lVar14 * 0x18 + 0xb0) = 0;
      *(undefined8 *)(param_1 + lVar14 * 0x18 + 0xb8) = 0;
      *(undefined8 *)(param_1 + lVar14 * 0x18 + 0xc0) = 0;
      __android_log_print(4,&DAT_00101378,"success to deinit graphic buffers for input_idx(%d).\n",
                          lVar14);
      uVar12 = 0;
      break;
    }
    pcVar10 = "unexpected handler for deinit graphic buffers, input_idx(%d), qcarcam_hndl(%p).\n";
LAB_00102db8:
    __android_log_print(6,&DAT_00101378,pcVar10,lVar14,0);
    uVar12 = 0x80000011;
    break;
  case 7:
    if (param_4 != 8) goto LAB_001026e4;
    lVar14 = *(long *)param_3;
    if (*(long *)(param_1 + 0x88) == lVar14) {
      uVar17 = 0;
    }
    else if (*(long *)(param_1 + 0x90) == lVar14) {
      uVar17 = 1;
    }
    else if (*(long *)(param_1 + 0x98) == lVar14) {
      uVar17 = 2;
    }
    else if (*(long *)(param_1 + 0xa0) == lVar14) {
      uVar17 = 3;
    }
    else {
      if (*(long *)(param_1 + 0xa8) != lVar14) break;
      uVar17 = 4;
    }
    if (*(long *)(param_1 + (ulong)uVar17 * 8 + 0x88) == 0) {
      pcVar10 = "unexpected handler for pause stream, input_idx(%d), qcarcam_hndl(%p).\n";
      uVar11 = 0;
LAB_00103020:
      __android_log_print(6,&DAT_00101378,pcVar10,uVar17,uVar11);
      uVar12 = 0x8000000d;
      break;
    }
    iVar6 = ais_pause();
    if (iVar6 != 0) {
      uVar11 = *(undefined8 *)(param_1 + (ulong)uVar17 * 8 + 0x88);
      pcVar10 = "failed to pause stream for input_idx(%d), qcarcam_hndl(%p).\n";
      goto LAB_00103020;
    }
    pcVar10 = "success to pause stream for input_idx(%d).\n";
LAB_001031f4:
    __android_log_print(4,&DAT_00101378,pcVar10,uVar17);
    uVar12 = 0;
    break;
  case 8:
    if (param_4 != 8) goto LAB_001026e4;
    lVar14 = *(long *)param_3;
    if (*(long *)(param_1 + 0x88) == lVar14) {
      uVar17 = 0;
    }
    else if (*(long *)(param_1 + 0x90) == lVar14) {
      uVar17 = 1;
    }
    else if (*(long *)(param_1 + 0x98) == lVar14) {
      uVar17 = 2;
    }
    else if (*(long *)(param_1 + 0xa0) == lVar14) {
      uVar17 = 3;
    }
    else {
      if (*(long *)(param_1 + 0xa8) != lVar14) break;
      uVar17 = 4;
    }
    if (*(long *)(param_1 + (ulong)uVar17 * 8 + 0x88) == 0) {
      pcVar10 = "unexpected handler for resume stream, input_idx(%d), qcarcam_hndl(%p).\n";
      uVar11 = 0;
    }
    else {
      iVar6 = ais_resume();
      if (iVar6 == 0) {
        pcVar10 = "success to resume stream for input_idx(%d).\n";
        goto LAB_001031f4;
      }
      uVar11 = *(undefined8 *)(param_1 + (ulong)uVar17 * 8 + 0x88);
      pcVar10 = "failed to resume stream for input_idx(%d), qcarcam_hndl(%p).\n";
    }
    __android_log_print(6,&DAT_00101378,pcVar10,uVar17,uVar11);
    uVar12 = 0x8000000e;
    break;
  case 9:
    if (param_4 == 0x28) {
      lVar14 = *(long *)param_3;
      if (*(long *)(param_1 + 0x88) == lVar14) {
        lVar14 = 0;
      }
      else if (*(long *)(param_1 + 0x90) == lVar14) {
        lVar14 = 1;
      }
      else if (*(long *)(param_1 + 0x98) == lVar14) {
        lVar14 = 2;
      }
      else if (*(long *)(param_1 + 0xa0) == lVar14) {
        lVar14 = 3;
      }
      else {
        if (*(long *)(param_1 + 0xa8) != lVar14) goto LAB_0010247c;
        lVar14 = 4;
      }
      lVar9 = *(long *)(param_1 + lVar14 * 8 + 0x88);
      if (lVar9 == 0) {
        pcVar10 = "unexpected handler for get frame, input_idx(%d), qcarcam_hndl(%p).\n";
        uVar11 = 0;
      }
      else {
        iVar6 = ais_get_frame(lVar9,&local_b8,*(undefined8 *)(param_3 + 8),0);
        if (iVar6 == 0) {
          *(int *)(param_3 + 0x10) = (int)lVar14;
          *(uint *)(param_3 + 0x14) = CONCAT13(uStack_ad,CONCAT12(uStack_ae,local_b0));
          uVar12 = 0;
          *(uint *)(param_3 + 0x18) = local_b8;
          lVar14 = (long)(int)local_b8 * 0x18 + lVar14 * 0x60;
          *(undefined4 *)(param_3 + 0x1c) = *(undefined4 *)(param_1 + lVar14 + 0x80c);
          *(undefined8 *)(param_3 + 0x20) = *(undefined8 *)(param_1 + lVar14 + 0x810);
          goto LAB_0010247c;
        }
        uVar11 = *(undefined8 *)(param_1 + lVar14 * 8 + 0x88);
        pcVar10 = "failed to get frame for input_idx(%d), qcarcam_hndl(%p).\n";
      }
      __android_log_print(6,&DAT_00101378,pcVar10,lVar14,uVar11);
      uVar12 = 0x8000000f;
      goto LAB_0010247c;
    }
    goto LAB_00102794;
  case 10:
    if (param_4 == 0x10) {
      lVar14 = *(long *)param_3;
      if (*(long *)(param_1 + 0x88) == lVar14) {
        lVar14 = 0;
      }
      else if (*(long *)(param_1 + 0x90) == lVar14) {
        lVar14 = 1;
      }
      else if (*(long *)(param_1 + 0x98) == lVar14) {
        lVar14 = 2;
      }
      else if (*(long *)(param_1 + 0xa0) == lVar14) {
        lVar14 = 3;
      }
      else {
        if (*(long *)(param_1 + 0xa8) != lVar14) goto LAB_0010247c;
        lVar14 = 4;
      }
      lVar9 = *(long *)(param_1 + lVar14 * 8 + 0x88);
      if (lVar9 == 0) {
        pcVar10 = "unexpected handler for release frame, input_idx(%d), qcarcam_hndl(%p).\n";
        uVar11 = 0;
      }
      else {
        iVar6 = ais_release_frame(lVar9,*(undefined4 *)(param_3 + 8));
        if (iVar6 == 0) {
          uVar12 = 0;
          goto LAB_0010247c;
        }
        uVar11 = *(undefined8 *)(param_1 + lVar14 * 8 + 0x88);
        pcVar10 = "failed to release frame for input_idx(%d), qcarcam_hndl(%p).\n";
      }
      __android_log_print(6,&DAT_00101378,pcVar10,lVar14,uVar11);
      uVar12 = 0x80000010;
      goto LAB_0010247c;
    }
LAB_00102794:
    uVar12 = 0x80000007;
    goto LAB_0010247c;
  default:
    uVar12 = 0x80000006;
  }
  if (1 < uVar2) {
LAB_00103234:
    __android_log_print(4,&DAT_00101378,"%s called, cmd = %d, rc = 0x%08x","fibo_carcam_ioctl",
                        param_2,uVar12);
  }
LAB_0010247c:
  if (*(long *)(lVar3 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar12;
}


// ==== FUNC set_event_callback @ 0010329c (fileoff-ish base 00100000)

/* set_event_callback(CCAM_FD_S*, int, bool) */

void set_event_callback(CCAM_FD_S *param_1,int param_2,bool param_3)

{
  long lVar1;
  int iVar2;
  long lVar3;
  undefined8 uVar4;
  char *pcVar5;
  undefined4 uVar6;
  code *local_b8 [16];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  lVar3 = *(long *)(param_1 + (long)param_2 * 8 + 0x88);
  if (lVar3 == 0) {
    __android_log_print(6,&DAT_00101378,
                        "unexpected handler for set event callback, input_idx(%d), qcarcam_hndl(%p).\n"
                        ,param_2,0);
  }
  else {
    local_b8[0] = qcarcam_event_callback;
    if (!param_3) {
      local_b8[0] = (code *)0x0;
    }
    iVar2 = ais_s_param(lVar3,1,local_b8);
    if (iVar2 == 0) {
      uVar6 = 7;
      if (!param_3) {
        uVar6 = 0;
      }
      local_b8[0] = (code *)CONCAT44(local_b8[0]._4_4_,uVar6);
      iVar2 = ais_s_param(*(undefined8 *)(param_1 + (long)param_2 * 8 + 0x88),2,local_b8);
      if (iVar2 == 0) {
        __android_log_print(4,&DAT_00101378,"success to set event callback for input_idx(%d).\n",
                            param_2);
        uVar4 = 0;
        goto LAB_00103370;
      }
      pcVar5 = "failed to set event mask for input_idx(%d).\n";
    }
    else {
      pcVar5 = "failed to set event callback for input_idx(%d).\n";
    }
    __android_log_print(6,&DAT_00101378,pcVar5,param_2);
  }
  uVar4 = 0xffffffff;
LAB_00103370:
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}


// ==== FUNC set_camera_params @ 001033b4 (fileoff-ish base 00100000)

/* set_camera_params(CCAM_FD_S*, int, ccam_param_conf_t*) */

void set_camera_params(CCAM_FD_S *param_1,int param_2,ccam_param_conf_t *param_3)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  int iVar4;
  char *pcVar5;
  undefined8 uVar6;
  long lVar7;
  CCAM_FD_S *pCVar8;
  uint local_d8;
  uint uStack_d4;
  long local_58;
  
  lVar3 = tpidr_el0;
  local_58 = *(long *)(lVar3 + 0x28);
  pCVar8 = param_1 + (long)param_2 * 8 + 0x88;
  if (*(long *)pCVar8 == 0) {
    pcVar5 = "unexpected handler for set param, input_idx(%d), qcarcam_hndl(%p).\n";
    uVar6 = 0;
  }
  else {
    if (9 < *(uint *)(param_3 + 4)) {
      __android_log_print(6,&DAT_00101378,"unsupported param index to set, param_idx(%d).\n");
      uVar6 = 0xffffffff;
      goto LAB_00103608;
    }
    lVar7 = (long)param_2;
    uVar6 = 9;
    switch(*(uint *)(param_3 + 4)) {
    case 0:
      local_d8 = *(uint *)(param_3 + 8);
      uVar6 = 3;
      break;
    case 1:
      uVar1 = *(uint *)(param_3 + 8);
      uVar2 = *(uint *)(param_3 + 0xc);
      if ((int)(uVar1 | uVar2) < 0) {
        __android_log_print(6,&DAT_00101378,"invalid resolution for input_idx(%d), w(%d) - h(%d).\n"
                            ,param_2);
        uVar6 = 0xffffffff;
        goto LAB_00103608;
      }
      if (((uVar1 != *(uint *)(param_1 + lVar7 * 8 + 0x54)) ||
          (uVar2 != *(uint *)(param_1 + lVar7 * 8 + 0x58))) &&
         (((uVar1 | uVar2) != 0 ||
          (((int)*(uint *)(param_1 + lVar7 * 8 + 0x54) < 1 ||
           (*(int *)(param_1 + lVar7 * 8 + 0x58) < 1)))))) {
        uVar6 = 4;
        local_d8 = uVar1;
        uStack_d4 = uVar2;
        break;
      }
      pcVar5 = "nothing to do, just return success for input_idx(%d).\n";
      goto LAB_001035f8;
    case 3:
      uVar6 = 7;
      break;
    case 4:
      uVar6 = 8;
      break;
    case 5:
      uVar6 = 0x11;
      break;
    case 6:
      uVar6 = 5;
      local_d8 = *(uint *)(param_3 + 8);
      break;
    case 7:
      uVar6 = 6;
      local_d8 = *(uint *)(param_3 + 8);
      break;
    case 8:
      uVar6 = 0x13;
      local_d8 = *(uint *)(param_3 + 8);
      break;
    case 9:
      uVar6 = 0x12;
      local_d8 = *(uint *)(param_3 + 8);
    }
    iVar4 = ais_s_param(*(long *)pCVar8,uVar6,&local_d8);
    if (iVar4 == 0) {
      if (*(int *)(param_3 + 4) == 1) {
        iVar4 = *(int *)(param_3 + 8);
        if (iVar4 < 1) {
          if (((iVar4 == 0) && (*(int *)(param_3 + 0xc) == 0)) &&
             (iVar4 = ais_g_param(*(undefined8 *)pCVar8,uVar6,&local_d8), iVar4 == 0)) {
            *(ulong *)(param_1 + lVar7 * 8 + 0x54) = CONCAT44(uStack_d4,local_d8);
          }
        }
        else if (0 < *(int *)(param_3 + 0xc)) {
          *(int *)(param_1 + lVar7 * 8 + 0x54) = iVar4;
          *(undefined4 *)(param_1 + lVar7 * 8 + 0x58) = *(undefined4 *)(param_3 + 0xc);
        }
      }
      pcVar5 = "success to set param for input_idx(%d).\n";
LAB_001035f8:
      __android_log_print(4,&DAT_00101378,pcVar5,param_2);
      uVar6 = 0;
      goto LAB_00103608;
    }
    uVar6 = *(undefined8 *)pCVar8;
    pcVar5 = "failed to set param for input_idx(%d), qcarcam_hndl(%p).\n";
  }
  __android_log_print(6,&DAT_00101378,pcVar5,param_2,uVar6);
  uVar6 = 0xffffffff;
LAB_00103608:
  if (*(long *)(lVar3 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar6);
  }
  return;
}


// ==== FUNC get_camera_params @ 00103638 (fileoff-ish base 00100000)

/* get_camera_params(CCAM_FD_S*, int, ccam_param_conf_t*) */

void get_camera_params(CCAM_FD_S *param_1,int param_2,ccam_param_conf_t *param_3)

{
  long lVar1;
  int iVar2;
  long lVar3;
  char *pcVar4;
  undefined8 uVar5;
  int local_c8;
  int iStack_c4;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  lVar3 = *(long *)(param_1 + (long)param_2 * 8 + 0x88);
  if (lVar3 == 0) {
    pcVar4 = "unexpected handler for get param, input_idx(%d), qcarcam_hndl(%p).\n";
    uVar5 = 0;
  }
  else {
    if (9 < *(uint *)(param_3 + 4)) {
      __android_log_print(6,&DAT_00101378,"unsupported param index to get, param_idx(%d).\n");
      uVar5 = 0xffffffff;
      goto LAB_0010374c;
    }
    iVar2 = ais_g_param(lVar3,*(undefined4 *)(&DAT_00101a20 + (long)(int)*(uint *)(param_3 + 4) * 4)
                        ,&local_c8);
    if (iVar2 == 0) {
      switch(*(undefined4 *)(param_3 + 4)) {
      case 0:
      case 6:
      case 7:
      case 8:
      case 9:
        *(int *)(param_3 + 8) = local_c8;
        break;
      case 1:
        *(int *)(param_3 + 8) = local_c8;
        *(int *)(param_3 + 0xc) = iStack_c4;
        if ((local_c8 != 0) && (iStack_c4 != 0)) {
          *(int *)(param_1 + (long)param_2 * 8 + 0x54) = local_c8;
          *(int *)(param_1 + (long)param_2 * 8 + 0x58) = iStack_c4;
        }
      }
      __android_log_print(4,&DAT_00101378,"success to get param for input_idx(%d).\n",param_2);
      uVar5 = 0;
      goto LAB_0010374c;
    }
    uVar5 = *(undefined8 *)(param_1 + (long)param_2 * 8 + 0x88);
    pcVar4 = "failed to get param for input_idx(%d), qcarcam_hndl(%p).\n";
  }
  __android_log_print(6,&DAT_00101378,pcVar4,param_2,uVar5);
  uVar5 = 0xffffffff;
LAB_0010374c:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar5);
  }
  return;
}


// ==== FUNC fibo_carcam_deinit @ 00103798 (fileoff-ish base 00100000)

undefined4 fibo_carcam_deinit(int *param_1)

{
  int iVar1;
  undefined4 uVar2;
  
  __android_log_print(4,&DAT_00101378,"%s called, handle = %p","fibo_carcam_deinit",param_1);
  if ((param_1 == (int *)0x0) || (*param_1 != 0x4d414343)) {
    __android_log_print(6,&DAT_00101378,"%s called, MODULE_VERIFY_FAILED","fibo_carcam_deinit");
    uVar2 = 0x80000002;
  }
  else {
    DAT_00106000 = 0;
    free(param_1);
    iVar1 = ais_uninitialize();
    if (iVar1 != 0) {
      __android_log_print(6,&DAT_00101378,"failed to uninitialize ais.\n");
    }
    __android_log_print(4,&DAT_00101378,"%s called, ais_result = 0x%08x","fibo_carcam_deinit",iVar1)
    ;
    uVar2 = 0;
    if (iVar1 != 0) {
      uVar2 = 0x80000001;
    }
  }
  return uVar2;
}


// ==== FUNC qcarcam_event_callback @ 00103880 (fileoff-ish base 00100000)

/* qcarcam_event_callback(void*, qcarcam_event_t, qcarcam_event_payload_t*) */

void qcarcam_event_callback(long param_1,int param_2)

{
  long lVar1;
  undefined8 uVar2;
  code *UNRECOVERED_JUMPTABLE;
  
  lVar1 = DAT_00106000;
  if (DAT_00106000 == 0) {
    __android_log_print(6,&DAT_00101378,
                        "qcarcam_event_callback: invalid gobal car camera handler.\n");
    return;
  }
  if ((((*(long *)(DAT_00106000 + 0x88) != param_1) && (*(long *)(DAT_00106000 + 0x90) != param_1))
      && (*(long *)(DAT_00106000 + 0x98) != param_1)) &&
     ((*(long *)(DAT_00106000 + 0xa0) != param_1 && (*(long *)(DAT_00106000 + 0xa8) != param_1)))) {
    __android_log_print(6,&DAT_00101378,
                        "qcarcam_event_callback: can not found input index for qcarcam_hndl(%p).\n",
                        param_1);
    return;
  }
  if (param_2 == 4) {
    if (*(long *)(DAT_00106000 + 0x80) == 0) {
      return;
    }
    __android_log_print(4,&DAT_00101378,
                        "qcarcam_event_callback: send CCAM_EVENT_SERVER_ERROR to qcarcam_hndl: %p.\n"
                        ,param_1);
    UNRECOVERED_JUMPTABLE = *(code **)(lVar1 + 0x80);
    uVar2 = 4;
  }
  else if (param_2 == 2) {
    if (*(long *)(DAT_00106000 + 0x80) == 0) {
      return;
    }
    __android_log_print(4,&DAT_00101378,
                        "qcarcam_event_callback: send CCAM_EVENT_INPUT_SIGNAL to qcarcam_hndl: %p.\n"
                        ,param_1);
    UNRECOVERED_JUMPTABLE = *(code **)(lVar1 + 0x80);
    uVar2 = 2;
  }
  else {
    if (param_2 != 1) {
      __android_log_print(6,&DAT_00101378,
                          "qcarcam_event_callback: received unsupported event: %d.\n");
      return;
    }
    UNRECOVERED_JUMPTABLE = *(code **)(DAT_00106000 + 0x80);
    if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
      return;
    }
    uVar2 = 1;
  }
                    /* WARNING: Could not recover jumptable at 0x001039b8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(lVar1,uVar2,param_1,8);
  return;
}


// ==== FUNC FUN_001039f0 @ 001039f0 (fileoff-ish base 00100000)

void FUN_001039f0(void)

{
  (*(code *)PTR_00105250)();
  return;
}


