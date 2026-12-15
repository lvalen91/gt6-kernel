// ==== FUNC _start @ 00102000 (fileoff-ish base 00100000)

void _start(void)

{
  _start_main();
  return;
}


// ==== FUNC _start_main @ 00102014 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 _start_main(undefined8 param_1)

{
  bool bVar1;
  long lVar2;
  undefined *puVar3;
  undefined8 *puVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  char *pcVar8;
  int *piVar9;
  long lVar10;
  pthread_mutex_t *ppVar11;
  undefined8 uVar12;
  ulong uVar13;
  ulong uVar14;
  undefined8 *puVar15;
  ulong uVar16;
  uint uStack_1c4;
  undefined8 uStack_1c0;
  undefined8 uStack_1b8;
  uint uStack_1a8;
  undefined4 uStack_1a4;
  undefined4 uStack_1a0;
  undefined4 uStack_19c;
  undefined8 uStack_198;
  undefined8 uStack_190;
  undefined8 uStack_188;
  undefined8 uStack_180;
  undefined8 uStack_178;
  undefined8 uStack_170;
  undefined8 uStack_168;
  ulong auStack_160 [16];
  byte abStack_e0 [40];
  long lStack_b8;
  qword *local_28;
  qword *pqStack_20;
  qword *local_18;
  
  local_28 = &__DT_PREINIT_ARRAY;
  pqStack_20 = &__DT_INIT_ARRAY;
  local_18 = &__DT_FINI_ARRAY;
  __libc_init(param_1,0,PTR_main_00103240,&local_28);
  lVar2 = tpidr_el0;
  lStack_b8 = *(long *)(lVar2 + 0x28);
  abStack_e0[8] = 0;
  abStack_e0[9] = 0;
  abStack_e0[10] = 0;
  abStack_e0[0xb] = 0;
  abStack_e0[0xc] = 0;
  abStack_e0[0xd] = 0;
  abStack_e0[0xe] = 0;
  abStack_e0[0xf] = 0;
  abStack_e0[0] = 0;
  abStack_e0[1] = 0;
  abStack_e0[2] = 0;
  abStack_e0[3] = 0;
  abStack_e0[4] = 0;
  abStack_e0[5] = 0;
  abStack_e0[6] = 0;
  abStack_e0[7] = 0;
  abStack_e0[0x18] = 0;
  abStack_e0[0x19] = 0;
  abStack_e0[0x1a] = 0;
  abStack_e0[0x1b] = 0;
  abStack_e0[0x1c] = 0;
  abStack_e0[0x1d] = 0;
  abStack_e0[0x1e] = 0;
  abStack_e0[0x1f] = 0;
  abStack_e0[0x10] = 0;
  abStack_e0[0x11] = 0;
  abStack_e0[0x12] = 0;
  abStack_e0[0x13] = 0;
  abStack_e0[0x14] = 0;
  abStack_e0[0x15] = 0;
  abStack_e0[0x16] = 0;
  abStack_e0[0x17] = 0;
  uStack_1b8 = _UNK_00103038;
  uStack_1c0 = _DAT_00103030;
  uStack_1c4 = 0;
  auStack_160[0xe] = 0;
  auStack_160[0xb] = 0;
  auStack_160[10] = 0;
  auStack_160[0xd] = 0;
  auStack_160[0xc] = 0;
  auStack_160[7] = 0;
  auStack_160[6] = 0;
  auStack_160[9] = 0;
  auStack_160[8] = 0;
  auStack_160[5] = 0;
  auStack_160[4] = 0;
  auStack_160[1] = 0;
  auStack_160[0] = 0;
  auStack_160[3] = 0;
  auStack_160[2] = 0;
  iVar5 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104320,(pthread_mutexattr_t *)0x0);
  if (iVar5 != 0) {
    printf("failed to init pthread cam_mutex for car camera test, cam_idx = %d.\n",0);
    uVar12 = 0xffffffff;
    goto LAB_001020ec;
  }
  iVar5 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104348,(pthread_mutexattr_t *)0x0);
  if (iVar5 == 0) {
    iVar5 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104370,(pthread_mutexattr_t *)0x0);
    if (iVar5 != 0) {
      uVar12 = 2;
      lVar10 = 1;
      goto LAB_001021b4;
    }
    iVar5 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104398,(pthread_mutexattr_t *)0x0);
    if (iVar5 != 0) {
      uVar12 = 3;
      lVar10 = 2;
      goto LAB_001021b4;
    }
    iVar5 = pthread_mutex_init((pthread_mutex_t *)&DAT_001043c0,(pthread_mutexattr_t *)0x0);
    if (iVar5 != 0) {
      uVar12 = 4;
      lVar10 = 3;
      goto LAB_001021b4;
    }
    uStack_1c0 = CONCAT44(uStack_1c0._4_4_,1);
    lVar10 = fibo_carcam_init(&uStack_1c0);
    if (lVar10 != 0) {
      uVar6 = fibo_carcam_ioctl(lVar10,0,&uStack_1c4,4);
      if ((uVar6 == 0) && (uStack_1c4 != 0)) {
        DAT_001043e8 = 0;
        uVar6 = fibo_carcam_ioctl(lVar10,1,&DAT_001043e8,0x10);
        if (uVar6 == 0) {
          piVar9 = &DAT_001043f8;
          uVar16 = 0;
          do {
            uVar12 = DAT_00100a68;
            uVar13 = uVar16 + 1;
            if (uStack_1c4 <= uVar13) {
              if (uStack_1c4 == 0) goto LAB_00102480;
              uVar6 = 0;
              goto LAB_001023bc;
            }
            *piVar9 = (int)uVar13;
            uVar6 = fibo_carcam_ioctl(lVar10,1,piVar9,0x10);
            piVar9 = piVar9 + 4;
            uVar16 = uVar13;
          } while (uVar6 == 0);
          uVar16 = (ulong)((int)uVar13 - 1);
        }
        else {
          uVar13 = 0;
          uVar16 = 0xffffffff;
        }
        printf("failed to open camera for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n",
               uVar13 & 0xffffffff,(ulong)uVar6);
        uVar12 = 0xfffffffb;
        goto LAB_00102318;
      }
      printf("failed to query inputs for car camera test, inputs_num = %d, ccam_res = 0x%08x.\n",
             (ulong)uStack_1c4,(ulong)uVar6);
      uVar12 = 0xfffffffc;
      goto LAB_00102394;
    }
    puts("failed to init for car camera test.");
    uVar12 = 0xfffffffd;
    goto LAB_0010239c;
  }
  lVar10 = 0;
  uVar12 = 1;
LAB_001021b4:
  printf("failed to init pthread cam_mutex for car camera test, cam_idx = %d.\n",uVar12);
  uVar12 = 0xffffffff;
  goto LAB_001021c4;
  while (uVar6 = uVar6 + 1, uVar6 < uStack_1c4) {
LAB_001023bc:
    uStack_168 = 0;
    uStack_180 = 0;
    uStack_188 = 0;
    uStack_170 = 0;
    uStack_178 = 0;
    uStack_190 = 0;
    uStack_198 = 0;
    uStack_1a4 = (undefined4)uVar12;
    uStack_1a0 = (undefined4)((ulong)uVar12 >> 0x20);
    uStack_19c = 0;
    uStack_1a8 = uVar6;
    uVar7 = fibo_carcam_ioctl(lVar10,3,&uStack_1a8,0x48);
    if (uVar7 != 0) {
      printf("failed to set camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
             ,(ulong)uVar6,(ulong)uVar7);
      uVar12 = 0xfffffffa;
      goto LAB_00102318;
    }
  }
  if (uStack_1c4 == 0) {
LAB_00102480:
    uVar13 = 0xffffffff;
LAB_00102484:
    auStack_160[0xe] = 0;
    auStack_160[0xb] = 0;
    auStack_160[10] = 0;
    auStack_160[0xd] = 0;
    auStack_160[0xc] = 0;
    auStack_160[7] = 0;
    auStack_160[6] = 0;
    auStack_160[9] = 0;
    auStack_160[8] = 0;
    auStack_160[5] = 0;
    auStack_160[1] = 0;
    auStack_160[3] = 0;
    auStack_160[2] = 0;
    auStack_160[4] = (ulong)uStack_1c4;
    auStack_160[0] = 1;
    iVar5 = pthread_create((pthread_t *)((ulong)auStack_160 | 8),(pthread_attr_t *)0x0,
                           frame_rate_mgr_thread,auStack_160);
    puVar3 = PTR_stdin_00103248;
    if (iVar5 < 0) {
      puts("failed to start frame rate manager thread for car camera test.");
      uVar12 = 0xfffffff7;
    }
    else if ((DAT_00104438 & 1) == 0) {
      do {
        printf("%sPlease input \'Q\' or \'q\' to quit this test: %s",&DAT_00100ea6,&DAT_00100ea6);
        abStack_e0[8] = 0;
        abStack_e0[9] = 0;
        abStack_e0[10] = 0;
        abStack_e0[0xb] = 0;
        abStack_e0[0xc] = 0;
        abStack_e0[0xd] = 0;
        abStack_e0[0xe] = 0;
        abStack_e0[0xf] = 0;
        abStack_e0[0] = 0;
        abStack_e0[1] = 0;
        abStack_e0[2] = 0;
        abStack_e0[3] = 0;
        abStack_e0[4] = 0;
        abStack_e0[5] = 0;
        abStack_e0[6] = 0;
        abStack_e0[7] = 0;
        abStack_e0[0x18] = 0;
        abStack_e0[0x19] = 0;
        abStack_e0[0x1a] = 0;
        abStack_e0[0x1b] = 0;
        abStack_e0[0x1c] = 0;
        abStack_e0[0x1d] = 0;
        abStack_e0[0x1e] = 0;
        abStack_e0[0x1f] = 0;
        abStack_e0[0x10] = 0;
        abStack_e0[0x11] = 0;
        abStack_e0[0x12] = 0;
        abStack_e0[0x13] = 0;
        abStack_e0[0x14] = 0;
        abStack_e0[0x15] = 0;
        abStack_e0[0x16] = 0;
        abStack_e0[0x17] = 0;
        pcVar8 = fgets((char *)abStack_e0,0x20,*(FILE **)puVar3);
        if ((pcVar8 != (char *)0x0) && ((abStack_e0[0] | 0x20) == 0x71)) {
          auStack_160[0] = auStack_160[0] & 0xffffffffffffff00;
          DAT_00104438 = 1;
          break;
        }
      } while (DAT_00104438 != 1);
      uVar12 = 0;
    }
    else {
      uVar12 = 0;
    }
  }
  else {
    uVar6 = 0;
    do {
      uStack_1a4 = 1;
      uStack_178 = 0;
      uStack_180 = 0;
      uStack_168 = 0;
      uStack_170 = 0;
      uStack_198 = 0;
      uStack_1a0 = 0;
      uStack_19c = 0;
      uStack_188 = 0;
      uStack_190 = 0;
      uStack_1a8 = uVar6;
      uVar7 = fibo_carcam_ioctl(lVar10,4,&uStack_1a8,0x48);
      if (uVar7 != 0) {
        printf("failed to get camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
               ,(ulong)uVar6,(ulong)uVar7);
        uVar12 = 0xfffffff9;
        goto LAB_00102318;
      }
      uVar6 = uVar6 + 1;
    } while (uVar6 < uStack_1c4);
    if (uStack_1c4 == 0) goto LAB_00102480;
    puVar15 = &DAT_001043f0;
    uVar6 = fibo_carcam_ioctl(lVar10,5,&DAT_001043f0,8);
    if (uVar6 == 0) {
      puVar4 = &DAT_00104400;
      uVar13 = 0;
      do {
        puVar15 = puVar4;
        uVar14 = uVar13 + 1;
        if (uStack_1c4 <= uVar14) goto LAB_00102484;
        uVar6 = fibo_carcam_ioctl(lVar10,5,puVar15,8);
        puVar4 = puVar15 + 2;
        uVar13 = uVar14;
      } while (uVar6 == 0);
      uVar13 = (ulong)((int)uVar14 - 1);
    }
    else {
      uVar14 = 0;
      uVar13 = 0xffffffff;
    }
    printf("failed to start stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
           ,uVar14 & 0xffffffff,*puVar15,(ulong)uVar6);
    uVar12 = 0xfffffff8;
  }
  if (-1 < (int)uVar13) {
    puVar15 = &DAT_001043f0 + (uVar13 & 0xffffffff) * 2;
    ppVar11 = (pthread_mutex_t *)(&DAT_00104320 + (uVar13 & 0xffffffff) * 0x28);
    uVar13 = uVar13 & 0xffffffff;
    do {
      pthread_mutex_lock(ppVar11);
      uVar6 = fibo_carcam_ioctl(lVar10,6,puVar15,8);
      if (uVar6 != 0) {
        printf("failed to stop stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
               ,uVar13 & 0xffffffff,*puVar15,(ulong)uVar6);
      }
      pthread_mutex_unlock(ppVar11);
      puVar15 = puVar15 + -2;
      ppVar11 = ppVar11 + -1;
      bVar1 = 0 < (long)uVar13;
      uVar13 = uVar13 - 1;
    } while (bVar1);
  }
LAB_00102318:
  if (-1 < (int)uVar16) {
    ppVar11 = (pthread_mutex_t *)(&DAT_00104320 + (uVar16 & 0xffffffff) * 0x28);
    puVar15 = &DAT_001043f0 + (uVar16 & 0xffffffff) * 2;
    uVar16 = uVar16 & 0xffffffff;
    do {
      pthread_mutex_lock(ppVar11);
      uVar6 = fibo_carcam_ioctl(lVar10,2,puVar15,8);
      if (uVar6 != 0) {
        printf("failed to close camera for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
               ,uVar16 & 0xffffffff,*puVar15,(ulong)uVar6);
      }
      pthread_mutex_unlock(ppVar11);
      puVar15 = puVar15 + -2;
      ppVar11 = ppVar11 + -1;
      bVar1 = 0 < (long)uVar16;
      uVar16 = uVar16 - 1;
    } while (bVar1);
  }
LAB_00102394:
  fibo_carcam_deinit(lVar10);
LAB_0010239c:
  lVar10 = 4;
LAB_001021c4:
  pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + lVar10 * 0x28));
  if ((((lVar10 != 0) &&
       (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar10 + -1) * 0x28)),
       lVar10 + -1 != 0)) &&
      (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar10 + -2) * 0x28)),
      lVar10 + -2 != 0)) &&
     (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar10 + -3) * 0x28)),
     lVar10 + -3 != 0)) {
    pthread_mutex_destroy((pthread_mutex_t *)(lVar10 * 0x28 + 0x104280));
  }
LAB_001020ec:
  iVar5 = printf("car camera test finished, rc = %d.\n",uVar12);
  if (*(long *)(lVar2 + 0x28) != lStack_b8) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar5);
  }
  return uVar12;
}


// ==== FUNC main @ 00102058 (fileoff-ish base 00100000)

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int main(void)

{
  bool bVar1;
  long lVar2;
  undefined8 uVar3;
  undefined *puVar4;
  undefined8 *puVar5;
  int iVar6;
  int iVar7;
  uint uVar8;
  uint uVar9;
  char *pcVar10;
  int *piVar11;
  long lVar12;
  pthread_mutex_t *ppVar13;
  ulong uVar14;
  ulong uVar15;
  undefined8 *puVar16;
  ulong uVar17;
  uint local_194;
  undefined8 local_190;
  undefined8 uStack_188;
  uint local_178;
  undefined4 local_174;
  undefined4 uStack_170;
  undefined4 uStack_16c;
  undefined8 uStack_168;
  undefined8 uStack_160;
  undefined8 local_158;
  undefined8 uStack_150;
  undefined8 uStack_148;
  undefined8 uStack_140;
  undefined8 local_138;
  ulong local_130 [16];
  byte local_b0 [40];
  long local_88;
  
  lVar2 = tpidr_el0;
  local_88 = *(long *)(lVar2 + 0x28);
  local_b0[8] = 0;
  local_b0[9] = 0;
  local_b0[10] = 0;
  local_b0[0xb] = 0;
  local_b0[0xc] = 0;
  local_b0[0xd] = 0;
  local_b0[0xe] = 0;
  local_b0[0xf] = 0;
  local_b0[0] = 0;
  local_b0[1] = 0;
  local_b0[2] = 0;
  local_b0[3] = 0;
  local_b0[4] = 0;
  local_b0[5] = 0;
  local_b0[6] = 0;
  local_b0[7] = 0;
  local_b0[0x18] = 0;
  local_b0[0x19] = 0;
  local_b0[0x1a] = 0;
  local_b0[0x1b] = 0;
  local_b0[0x1c] = 0;
  local_b0[0x1d] = 0;
  local_b0[0x1e] = 0;
  local_b0[0x1f] = 0;
  local_b0[0x10] = 0;
  local_b0[0x11] = 0;
  local_b0[0x12] = 0;
  local_b0[0x13] = 0;
  local_b0[0x14] = 0;
  local_b0[0x15] = 0;
  local_b0[0x16] = 0;
  local_b0[0x17] = 0;
  uStack_188 = _UNK_00103038;
  local_190 = _DAT_00103030;
  local_194 = 0;
  local_130[0xe] = 0;
  local_130[0xb] = 0;
  local_130[10] = 0;
  local_130[0xd] = 0;
  local_130[0xc] = 0;
  local_130[7] = 0;
  local_130[6] = 0;
  local_130[9] = 0;
  local_130[8] = 0;
  local_130[5] = 0;
  local_130[4] = 0;
  local_130[1] = 0;
  local_130[0] = 0;
  local_130[3] = 0;
  local_130[2] = 0;
  iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104320,(pthread_mutexattr_t *)0x0);
  if (iVar6 != 0) {
    printf("failed to init pthread cam_mutex for car camera test, cam_idx = %d.\n",0);
    iVar6 = -1;
    goto LAB_001020ec;
  }
  iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104348,(pthread_mutexattr_t *)0x0);
  if (iVar6 == 0) {
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104370,(pthread_mutexattr_t *)0x0);
    if (iVar6 != 0) {
      iVar6 = 2;
      lVar12 = 1;
      goto LAB_001021b4;
    }
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_00104398,(pthread_mutexattr_t *)0x0);
    if (iVar6 != 0) {
      iVar6 = 3;
      lVar12 = 2;
      goto LAB_001021b4;
    }
    iVar6 = pthread_mutex_init((pthread_mutex_t *)&DAT_001043c0,(pthread_mutexattr_t *)0x0);
    if (iVar6 != 0) {
      iVar6 = 4;
      lVar12 = 3;
      goto LAB_001021b4;
    }
    local_190 = CONCAT44(local_190._4_4_,1);
    lVar12 = fibo_carcam_init(&local_190);
    if (lVar12 != 0) {
      uVar8 = fibo_carcam_ioctl(lVar12,0,&local_194,4);
      if ((uVar8 == 0) && (local_194 != 0)) {
        DAT_001043e8 = 0;
        uVar8 = fibo_carcam_ioctl(lVar12,1,&DAT_001043e8,0x10);
        if (uVar8 == 0) {
          piVar11 = &DAT_001043f8;
          uVar17 = 0;
          do {
            uVar3 = DAT_00100a68;
            uVar14 = uVar17 + 1;
            if (local_194 <= uVar14) {
              if (local_194 == 0) goto LAB_00102480;
              uVar8 = 0;
              goto LAB_001023bc;
            }
            *piVar11 = (int)uVar14;
            uVar8 = fibo_carcam_ioctl(lVar12,1,piVar11,0x10);
            piVar11 = piVar11 + 4;
            uVar17 = uVar14;
          } while (uVar8 == 0);
          uVar17 = (ulong)((int)uVar14 - 1);
        }
        else {
          uVar14 = 0;
          uVar17 = 0xffffffff;
        }
        printf("failed to open camera for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n",
               (int)uVar14,uVar8);
        iVar6 = -5;
        goto LAB_00102318;
      }
      printf("failed to query inputs for car camera test, inputs_num = %d, ccam_res = 0x%08x.\n",
             local_194,uVar8);
      iVar6 = -4;
      goto LAB_00102394;
    }
    puts("failed to init for car camera test.");
    iVar6 = -3;
    goto LAB_0010239c;
  }
  lVar12 = 0;
  iVar6 = 1;
LAB_001021b4:
  printf("failed to init pthread cam_mutex for car camera test, cam_idx = %d.\n",iVar6);
  iVar6 = -1;
  goto LAB_001021c4;
  while (uVar8 = uVar8 + 1, uVar8 < local_194) {
LAB_001023bc:
    local_138 = 0;
    uStack_150 = 0;
    local_158 = 0;
    uStack_140 = 0;
    uStack_148 = 0;
    uStack_160 = 0;
    uStack_168 = 0;
    local_174 = (undefined4)uVar3;
    uStack_170 = (undefined4)((ulong)uVar3 >> 0x20);
    uStack_16c = 0;
    local_178 = uVar8;
    uVar9 = fibo_carcam_ioctl(lVar12,3,&local_178,0x48);
    if (uVar9 != 0) {
      printf("failed to set camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
             ,uVar8,uVar9);
      iVar6 = -6;
      goto LAB_00102318;
    }
  }
  if (local_194 == 0) {
LAB_00102480:
    uVar14 = 0xffffffff;
LAB_00102484:
    local_130[0xe] = 0;
    local_130[0xb] = 0;
    local_130[10] = 0;
    local_130[0xd] = 0;
    local_130[0xc] = 0;
    local_130[7] = 0;
    local_130[6] = 0;
    local_130[9] = 0;
    local_130[8] = 0;
    local_130[5] = 0;
    local_130[1] = 0;
    local_130[3] = 0;
    local_130[2] = 0;
    local_130[4] = (ulong)local_194;
    local_130[0] = 1;
    iVar6 = pthread_create((pthread_t *)((ulong)local_130 | 8),(pthread_attr_t *)0x0,
                           frame_rate_mgr_thread,local_130);
    puVar4 = PTR_stdin_00103248;
    if (iVar6 < 0) {
      puts("failed to start frame rate manager thread for car camera test.");
      iVar6 = -9;
    }
    else if ((DAT_00104438 & 1) == 0) {
      do {
        printf("%sPlease input \'Q\' or \'q\' to quit this test: %s","","");
        local_b0[8] = 0;
        local_b0[9] = 0;
        local_b0[10] = 0;
        local_b0[0xb] = 0;
        local_b0[0xc] = 0;
        local_b0[0xd] = 0;
        local_b0[0xe] = 0;
        local_b0[0xf] = 0;
        local_b0[0] = 0;
        local_b0[1] = 0;
        local_b0[2] = 0;
        local_b0[3] = 0;
        local_b0[4] = 0;
        local_b0[5] = 0;
        local_b0[6] = 0;
        local_b0[7] = 0;
        local_b0[0x18] = 0;
        local_b0[0x19] = 0;
        local_b0[0x1a] = 0;
        local_b0[0x1b] = 0;
        local_b0[0x1c] = 0;
        local_b0[0x1d] = 0;
        local_b0[0x1e] = 0;
        local_b0[0x1f] = 0;
        local_b0[0x10] = 0;
        local_b0[0x11] = 0;
        local_b0[0x12] = 0;
        local_b0[0x13] = 0;
        local_b0[0x14] = 0;
        local_b0[0x15] = 0;
        local_b0[0x16] = 0;
        local_b0[0x17] = 0;
        pcVar10 = fgets((char *)local_b0,0x20,*(FILE **)puVar4);
        if ((pcVar10 != (char *)0x0) && ((local_b0[0] | 0x20) == 0x71)) {
          local_130[0] = local_130[0] & 0xffffffffffffff00;
          DAT_00104438 = 1;
          break;
        }
      } while (DAT_00104438 != 1);
      iVar6 = 0;
    }
    else {
      iVar6 = 0;
    }
  }
  else {
    uVar8 = 0;
    do {
      local_174 = 1;
      uStack_148 = 0;
      uStack_150 = 0;
      local_138 = 0;
      uStack_140 = 0;
      uStack_168 = 0;
      uStack_170 = 0;
      uStack_16c = 0;
      local_158 = 0;
      uStack_160 = 0;
      local_178 = uVar8;
      uVar9 = fibo_carcam_ioctl(lVar12,4,&local_178,0x48);
      if (uVar9 != 0) {
        printf("failed to get camera resolution for car camera test, cam_idx = %d, ccam_res = 0x%08x.\n"
               ,uVar8,uVar9);
        iVar6 = -7;
        goto LAB_00102318;
      }
      uVar8 = uVar8 + 1;
    } while (uVar8 < local_194);
    if (local_194 == 0) goto LAB_00102480;
    puVar16 = &DAT_001043f0;
    uVar8 = fibo_carcam_ioctl(lVar12,5,&DAT_001043f0,8);
    if (uVar8 == 0) {
      puVar5 = &DAT_00104400;
      uVar14 = 0;
      do {
        puVar16 = puVar5;
        uVar15 = uVar14 + 1;
        if (local_194 <= uVar15) goto LAB_00102484;
        uVar8 = fibo_carcam_ioctl(lVar12,5,puVar16,8);
        puVar5 = puVar16 + 2;
        uVar14 = uVar15;
      } while (uVar8 == 0);
      uVar14 = (ulong)((int)uVar15 - 1);
    }
    else {
      uVar15 = 0;
      uVar14 = 0xffffffff;
    }
    printf("failed to start stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
           ,(int)uVar15,(void *)*puVar16,uVar8);
    iVar6 = -8;
  }
  if (-1 < (int)uVar14) {
    puVar16 = &DAT_001043f0 + (uVar14 & 0xffffffff) * 2;
    ppVar13 = (pthread_mutex_t *)(&DAT_00104320 + (uVar14 & 0xffffffff) * 0x28);
    uVar14 = uVar14 & 0xffffffff;
    do {
      pthread_mutex_lock(ppVar13);
      uVar8 = fibo_carcam_ioctl(lVar12,6,puVar16,8);
      if (uVar8 != 0) {
        printf("failed to stop stream for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
               ,(int)uVar14,(void *)*puVar16,uVar8);
      }
      pthread_mutex_unlock(ppVar13);
      puVar16 = puVar16 + -2;
      ppVar13 = ppVar13 + -1;
      bVar1 = 0 < (long)uVar14;
      uVar14 = uVar14 - 1;
    } while (bVar1);
  }
LAB_00102318:
  if (-1 < (int)uVar17) {
    ppVar13 = (pthread_mutex_t *)(&DAT_00104320 + (uVar17 & 0xffffffff) * 0x28);
    puVar16 = &DAT_001043f0 + (uVar17 & 0xffffffff) * 2;
    uVar17 = uVar17 & 0xffffffff;
    do {
      pthread_mutex_lock(ppVar13);
      uVar8 = fibo_carcam_ioctl(lVar12,2,puVar16,8);
      if (uVar8 != 0) {
        printf("failed to close camera for car camera test, cam_idx = %d, cam_hndl = %p, ccam_res = 0x%08x.\n"
               ,(int)uVar17,(void *)*puVar16,uVar8);
      }
      pthread_mutex_unlock(ppVar13);
      puVar16 = puVar16 + -2;
      ppVar13 = ppVar13 + -1;
      bVar1 = 0 < (long)uVar17;
      uVar17 = uVar17 - 1;
    } while (bVar1);
  }
LAB_00102394:
  fibo_carcam_deinit(lVar12);
LAB_0010239c:
  lVar12 = 4;
LAB_001021c4:
  pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + lVar12 * 0x28));
  if ((((lVar12 != 0) &&
       (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar12 + -1) * 0x28)),
       lVar12 + -1 != 0)) &&
      (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar12 + -2) * 0x28)),
      lVar12 + -2 != 0)) &&
     (pthread_mutex_destroy((pthread_mutex_t *)(&DAT_00104320 + (lVar12 + -3) * 0x28)),
     lVar12 + -3 != 0)) {
    pthread_mutex_destroy((pthread_mutex_t *)(lVar12 * 0x28 + 0x104280));
  }
LAB_001020ec:
  iVar7 = printf("car camera test finished, rc = %d.\n",iVar6);
  if (*(long *)(lVar2 + 0x28) != local_88) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar7);
  }
  return iVar6;
}


// ==== FUNC carcam_event_callback @ 00102690 (fileoff-ish base 00100000)

/* carcam_event_callback(void*, ccam_event_t, void*, int) */

undefined8 carcam_event_callback(ulong param_1,int param_2,void *param_3)

{
  long lVar1;
  int iVar2;
  uint uVar3;
  size_t __maxlen;
  void **__format;
  void *local_f8;
  ulong local_f0;
  void *local_e8;
  undefined8 uStack_e0;
  undefined8 local_d8;
  undefined8 local_d0;
  uchar *local_c8;
  char local_c0 [136];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  if (DAT_001043f0 == param_3) {
    uVar3 = 0;
  }
  else if (DAT_00104400 == param_3) {
    uVar3 = 1;
  }
  else if (DAT_00104410 == param_3) {
    uVar3 = 2;
  }
  else if (DAT_00104420 == param_3) {
    uVar3 = 3;
  }
  else {
    uVar3 = 4;
    if (DAT_00104430 != param_3) {
      uVar3 = 0xffffffff;
    }
  }
  if (((((DAT_00104438 & 1) == 0) && (-1 < (int)uVar3)) && (param_2 != 4)) && (param_2 != 2)) {
    if (param_2 == 1) {
      pthread_mutex_lock((pthread_mutex_t *)(&DAT_00104320 + (ulong)uVar3 * 0x28));
      __format = &local_e8;
      local_d8 = 0;
      local_d0 = 0;
      local_c8 = (uchar *)0x0;
      uStack_e0 = 500000000;
      local_e8 = param_3;
      iVar2 = fibo_carcam_ioctl(param_1,9,__format,0x28);
      if (iVar2 == 0) {
        local_c0[0x68] = '\0';
        local_c0[0x69] = '\0';
        local_c0[0x6a] = '\0';
        local_c0[0x6b] = '\0';
        local_c0[0x6c] = '\0';
        local_c0[0x6d] = '\0';
        local_c0[0x6e] = '\0';
        local_c0[0x6f] = '\0';
        local_c0[0x60] = '\0';
        local_c0[0x61] = '\0';
        local_c0[0x62] = '\0';
        local_c0[99] = '\0';
        local_c0[100] = '\0';
        local_c0[0x65] = '\0';
        local_c0[0x66] = '\0';
        local_c0[0x67] = '\0';
        local_c0[0x78] = '\0';
        local_c0[0x79] = '\0';
        local_c0[0x7a] = '\0';
        local_c0[0x7b] = '\0';
        local_c0[0x7c] = '\0';
        local_c0[0x7d] = '\0';
        local_c0[0x7e] = '\0';
        local_c0[0x7f] = '\0';
        local_c0[0x70] = '\0';
        local_c0[0x71] = '\0';
        local_c0[0x72] = '\0';
        local_c0[0x73] = '\0';
        local_c0[0x74] = '\0';
        local_c0[0x75] = '\0';
        local_c0[0x76] = '\0';
        local_c0[0x77] = '\0';
        local_c0[0x58] = '\0';
        local_c0[0x59] = '\0';
        local_c0[0x5a] = '\0';
        local_c0[0x5b] = '\0';
        local_c0[0x5c] = '\0';
        local_c0[0x5d] = '\0';
        local_c0[0x5e] = '\0';
        local_c0[0x5f] = '\0';
        local_c0[0x50] = '\0';
        local_c0[0x51] = '\0';
        local_c0[0x52] = '\0';
        local_c0[0x53] = '\0';
        local_c0[0x54] = '\0';
        local_c0[0x55] = '\0';
        local_c0[0x56] = '\0';
        local_c0[0x57] = '\0';
        (&DAT_0010443c)[(int)local_d8] = local_d8._4_4_;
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
        if (local_d8._4_4_ * -0x3d70a3d7 + 0x51eb851U < 0xa3d70a3) {
          snprintf(local_c0,__maxlen,(char *)__format);
          carcam_dump_frame(local_c0,local_c8,local_d0._4_4_);
        }
        local_f8 = local_e8;
        local_f0 = local_d0 & 0xffffffff;
        iVar2 = fibo_carcam_ioctl(param_1,10,&local_f8,0x10);
        if (iVar2 != 0) {
          printf("failed to release frame for cam_hndl = %p, frame_idx = %d.\n",local_f8,
                 (int)local_f0);
        }
      }
      else {
        printf("failed to get frame for cam_hndl = %p.\n",local_e8);
      }
      uVar3 = pthread_mutex_unlock((pthread_mutex_t *)(&DAT_00104320 + (ulong)uVar3 * 0x28));
      param_1 = (ulong)uVar3;
    }
    else {
      uVar3 = printf("received unsupported event: %d.\n",param_2);
      param_1 = (ulong)uVar3;
    }
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(param_1);
  }
  return 0;
}


// ==== FUNC frame_rate_mgr_thread @ 001028a0 (fileoff-ish base 00100000)

/* frame_rate_mgr_thread(void*) */

undefined8 frame_rate_mgr_thread(void *param_1)

{
  ulong uVar1;
  long lVar2;
  bool bVar3;
  int iVar4;
  pthread_t __th;
  uint uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  int *piVar9;
  timespec local_78;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  __th = pthread_self();
  pthread_detach(__th);
  local_78.tv_sec = 0;
  local_78.tv_nsec = 0;
  iVar4 = clock_gettime(1,&local_78);
  if (iVar4 == -1) {
    iVar4 = puts("failed to get clock time.");
  }
  else {
    *(ulong *)((long)param_1 + 0x10) = (ulong)local_78.tv_nsec / 1000000 + local_78.tv_sec * 1000;
  }
  if (*(char *)param_1 != '\0') {
    bVar3 = false;
    do {
      local_78.tv_sec = 0;
      local_78.tv_nsec = 0;
      iVar4 = clock_gettime(1,&local_78);
      if (iVar4 == -1) {
        puts("failed to get clock time.");
        uVar5 = *(uint *)((long)param_1 + 0x20);
      }
      else {
        *(ulong *)((long)param_1 + 0x18) =
             (ulong)local_78.tv_nsec / 1000000 + local_78.tv_sec * 1000;
        uVar5 = *(uint *)((long)param_1 + 0x20);
      }
      if (uVar5 != 0) {
        uVar8 = 0;
        piVar9 = (int *)((long)param_1 + 0x24);
        do {
          iVar4 = (&DAT_0010443c)[uVar8];
          if (*piVar9 == 0) {
            *piVar9 = 1;
            piVar9[1] = iVar4;
          }
          else {
            uVar6 = (long)iVar4 - (long)piVar9[1];
            piVar9[2] = (int)uVar6;
            uVar7 = (ulong)(*(long *)((long)param_1 + 0x18) - *(long *)((long)param_1 + 0x10)) /
                    1000;
            uVar1 = 0;
            if (uVar7 != 0) {
              uVar1 = uVar6 / uVar7;
            }
            piVar9[3] = (int)(float)uVar1;
            printf("\n\tAverage FPS: %.2f, input_idx: %d.",(double)uVar1,(int)uVar8);
            bVar3 = true;
            piVar9[1] = (&DAT_0010443c)[uVar8];
            uVar5 = *(uint *)((long)param_1 + 0x20);
          }
          uVar8 = uVar8 + 1;
          piVar9 = piVar9 + 4;
        } while (uVar8 < uVar5);
      }
      local_78.tv_sec = 0;
      local_78.tv_nsec = 0;
      iVar4 = clock_gettime(1,&local_78);
      if (iVar4 == -1) {
        puts("failed to get clock time.");
      }
      else {
        *(ulong *)((long)param_1 + 0x10) =
             (ulong)local_78.tv_nsec / 1000000 + local_78.tv_sec * 1000;
      }
      if (bVar3) {
        printf("\n\n%sPlease input \'Q\' or \'q\' to quit this test: %s","","");
      }
      fflush(*(FILE **)PTR_stdout_00103250);
      iVar4 = usleep(10000000);
    } while (*(char *)param_1 != '\0');
  }
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar4);
  }
  return 0;
}


// ==== FUNC snprintf @ 00102af8 (fileoff-ish base 00100000)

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
  iVar2 = vsnprintf(__s,0x80,"/data/vendor/camera/frame_%02d_%010d.raw",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


// ==== FUNC carcam_dump_frame @ 00102ba4 (fileoff-ish base 00100000)

/* carcam_dump_frame(char const*, unsigned char const*, int) */

char * carcam_dump_frame(char *param_1,uchar *param_2,int param_3)

{
  uint uVar1;
  FILE *__s;
  size_t param2;
  
  if ((((param_1 == (char *)0x0) || (param_2 == (uchar *)0x0)) || (param_3 < 1)) ||
     (__s = fopen(param_1,"w+"), param_1 = (char *)0x0, __s == (FILE *)0x0)) {
    return param_1;
  }
  param2 = fwrite(param_2,1,(ulong)(uint)param_3,__s);
  if (param2 != (uint)param_3) {
    printf("frame to write(%d) is not equal as bytes writed(%zu).\n",param_3,param2);
  }
  uVar1 = fclose(__s);
  return (char *)(ulong)uVar1;
}


// ==== FUNC FUN_00102c50 @ 00102c50 (fileoff-ish base 00100000)

void FUN_00102c50(void)

{
  (*(code *)PTR_00103268)();
  return;
}


