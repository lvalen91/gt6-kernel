// ===== msm_csiphy_subdev_ioctl @ ffffff8008b9ad10

void msm_csiphy_subdev_ioctl(long param_1,int param_2,int *param_3)

{
  ulong uVar1;
  byte bVar2;
  undefined2 uVar3;
  uint uVar4;
  undefined8 *puVar5;
  ushort uVar6;
  byte bVar7;
  bool bVar8;
  int iVar9;
  uint uVar10;
  uint uVar11;
  int iVar12;
  uint uVar13;
  long lVar14;
  ulong uVar15;
  undefined *puVar16;
  char *pcVar17;
  undefined1 uVar18;
  ulong uVar19;
  long lVar20;
  uint *puVar21;
  undefined4 *puVar22;
  int iVar23;
  undefined4 uVar24;
  ulong uVar25;
  long *plVar26;
  uint uVar27;
  undefined8 uVar28;
  int *piVar29;
  long *plVar30;
  uint uVar31;
  int iVar32;
  byte local_448;
  byte local_447;
  ushort local_446;
  byte local_444;
  byte local_443;
  char local_43c;
  ulong local_438;
  int iStack_430;
  undefined1 auStack_42c [956];
  long local_70;
  
  local_70 = __stack_chk_guard;
  plVar26 = *(long **)(param_1 + 0xe8);
  if (plVar26 == (long *)0x0) {
    printk(&DAT_ffffff8009a2c0b2,s_msm_csiphy_subdev_ioctl_ffffff8009a2c44f,0x86a);
    lVar14 = -0x16;
    goto LAB_ffffff8008b9b134;
  }
  mutex_lock(plVar26 + 0x55);
  switch(param_2) {
  case -0x3ff7a937:
  case -0x3ff7a923:
LAB_ffffff8008b9ad8c:
    iVar9 = msm_csiphy_release(plVar26,param_3);
    goto LAB_ffffff8008b9b128;
  case -0x3ff7a936:
  case -0x3ff7a935:
  case -0x3ff7a934:
  case -0x3ff7a933:
  case -0x3ff7a932:
  case -0x3ff7a931:
  case -0x3ff7a930:
  case -0x3ff7a92f:
  case -0x3ff7a92e:
  case -0x3ff7a92d:
  case -0x3ff7a92c:
  case -0x3ff7a92b:
  case -0x3ff7a92a:
  case -0x3ff7a929:
  case -0x3ff7a928:
  case -0x3ff7a927:
  case -0x3ff7a926:
  case -0x3ff7a925:
  case -0x3ff7a924:
switchD_ffffff8008b9ad80_caseD_c00856ca:
    iVar9 = ___ratelimit(&msm_csiphy_subdev_ioctl__rs,s_msm_csiphy_subdev_ioctl_ffffff8009a2c44f);
    if (iVar9 != 0) {
      printk(&DAT_ffffff8009a2c467,s_msm_csiphy_subdev_ioctl_ffffff8009a2c44f);
    }
    break;
  case -0x3ff7a922:
    if (((plVar26[0x5b] != 0) && (*(int *)((long)plVar26 + 0x544) != 0)) &&
       ((int)plVar26[0xac] == 0)) {
      lVar14 = plVar26[0x52];
      uVar28 = 1;
      *(undefined4 *)(plVar26 + 0xac) = 1;
LAB_ffffff8008b9ae68:
      iVar9 = msm_camera_enable_irq(lVar14,uVar28);
      goto LAB_ffffff8008b9b128;
    }
    break;
  case -0x3ff7a921:
    if ((plVar26[0x5b] != 0) && (*(int *)((long)plVar26 + 0x544) != 0)) {
      lVar14 = plVar26[0x52];
      uVar28 = 0;
      *(undefined4 *)(plVar26 + 0xac) = 0;
      goto LAB_ffffff8008b9ae68;
    }
    break;
  default:
    if (param_2 != -0x3fefa93c) {
      if (param_2 == -0x3ffba93d) {
        if (param_3 == (int *)0x0) {
          printk(&DAT_ffffff8009a2c0b2,s_msm_csiphy_get_subdev_id_ffffff8009a2c480,0x85b);
          iVar9 = -0x16;
        }
        else {
          iVar9 = 0;
          *param_3 = *(int *)(*plVar26 + 8);
        }
        goto LAB_ffffff8008b9b128;
      }
      goto switchD_ffffff8008b9ad80_caseD_c00856ca;
    }
    if (param_3 == (int *)0x0) {
      puVar16 = &DAT_ffffff8009a2c499;
      pcVar17 = s_msm_csiphy_cmd_ffffff8009a2c4b0;
LAB_ffffff8008b9afbc:
      printk(puVar16,pcVar17);
      iVar9 = -0x16;
      goto LAB_ffffff8008b9b128;
    }
    iVar9 = *param_3;
    if (iVar9 == 2) {
      uVar19 = *(ulong *)(param_3 + 2);
      puVar5 = (undefined8 *)sp_el0;
      uVar15 = (long)(uVar19 << 8) >> 8;
      if (((*(byte *)((long)puVar5 + 0x6e) >> 5 & 1) != 0) ||
         (uVar25 = uVar19, ((uint)*puVar5 >> 0x18 & 1) != 0)) {
        uVar25 = uVar19 & uVar15;
      }
      bVar8 = 0xfffffffffffffffb < uVar25;
      uVar25 = uVar25 + 4;
      uVar1 = 0;
      if (!bVar8 || uVar25 == 0) {
        uVar1 = puVar5[8];
      }
      if (bVar8) {
        uVar25 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar25,~uVar1) || CARRY8(uVar25 + ~uVar1,(ulong)bVar8)) &&
          uVar25 != uVar1 + !bVar8) {
        lVar14 = 4;
      }
      else {
        if ((uVar19 & uVar15 & (puVar5[8] ^ 0xffffffffffffffff)) != 0) {
          uVar19 = 0;
        }
        lVar14 = __arch_copy_from_user(&iStack_430,uVar19,4);
        if (lVar14 == 0) {
          param_3 = &iStack_430;
          goto LAB_ffffff8008b9ad8c;
        }
      }
      memset(auStack_42c + -lVar14,0);
      uVar28 = 0x847;
LAB_ffffff8008b9c6e0:
      printk(&DAT_ffffff8009a2aaa9,s_msm_csiphy_cmd_ffffff8009a2c4b0,uVar28);
      iVar9 = -0xe;
    }
    else {
      if (iVar9 != 1) {
        if (iVar9 != 0) {
          printk(&DAT_ffffff8009a2aaa9,s_msm_csiphy_cmd_ffffff8009a2c4b0,0x84e);
          break;
        }
        iVar12 = *(int *)((long)plVar26 + 0x544);
        iVar9 = 0;
        *(undefined4 *)((long)plVar26 + 0x564) = 0;
        *(int *)((long)plVar26 + 0x544) = iVar12 + 1;
        if (iVar12 == 0) {
          if ((int)plVar26[0x5a] == 0) {
            printk(&DAT_ffffff8009a2c4cf,s_msm_csiphy_init_ffffff8009a2c4bf,0);
          }
          iVar9 = cam_config_ahb_clk(0,0,0,1);
          if (iVar9 < 0) {
            *(int *)((long)plVar26 + 0x544) = *(int *)((long)plVar26 + 0x544) + -1;
          }
          else {
            plVar30 = plVar26 + 0xae;
            iVar9 = msm_camera_config_vreg
                              (*plVar26 + 0x10,plVar26[0xad],(int)plVar26[0xb3],0,0,plVar30,1);
            if (iVar9 < 0) {
              printk(&DAT_ffffff8009a2c4ee,s_msm_csiphy_init_ffffff8009a2c4bf,0x6de);
            }
            else {
              iVar9 = msm_camera_enable_vreg
                                (*plVar26 + 0x10,plVar26[0xad],(int)plVar26[0xb3],0,0,plVar30,1);
              if (iVar9 < 0) {
                printk(&DAT_ffffff8009a2c511,s_msm_csiphy_init_ffffff8009a2c4bf,0x6e7);
              }
              else {
                iVar9 = msm_camera_clk_enable
                                  (*plVar26 + 0x10,plVar26 + 0x70,plVar26 + 0x60,(int)plVar26[0x5f],
                                   1);
                if (-1 < iVar9) {
                  if (*(char *)((long)plVar26 + 0x59c) == '\0') {
                    if (*(char *)((long)plVar26 + 0x55c) == '\x01') {
                      msm_camera_io_w(1,plVar26[0x53] + (ulong)*(uint *)(plVar26[0x5b] + 0x1f8));
                      usleep_range(5000,8000);
                      puVar21 = (uint *)(plVar26[0x5b] + 0x1f8);
                    }
                    else {
                      msm_camera_io_w(1,plVar26[0x53] + (ulong)*(uint *)(plVar26[0x5b] + 0x2c));
                      usleep_range(5000,8000);
                      puVar21 = (uint *)(plVar26[0x5b] + 0x2c);
                    }
                  }
                  else {
                    msm_camera_io_w(1,plVar26[0x53] + (ulong)*(uint *)(plVar26[0x5b] + 0x34));
                    usleep_range(5000,8000);
                    puVar21 = (uint *)(plVar26[0x5b] + 0x34);
                  }
                  msm_camera_io_w(0,plVar26[0x53] + (ulong)*puVar21);
                  iVar12 = *(int *)((long)plVar26 + 0x2cc);
                  if (iVar12 == 0x10) {
                    iVar12 = msm_camera_io_r(plVar26[0x53] + (ulong)*(uint *)(plVar26[0x5b] + 0x38))
                    ;
                  }
                  iVar9 = 0;
                  *(int *)(plVar26 + 0x59) = iVar12;
                  *(undefined4 *)(plVar26 + 0xac) = 0;
                  *(undefined4 *)(plVar26 + 0x5a) = 0;
                  *(undefined4 *)(plVar26 + 0xb4) = 0;
                  plVar26[0xb5] = 0;
                  goto LAB_ffffff8008b9b128;
                }
                printk(&DAT_ffffff8009a2c534,s_msm_csiphy_init_ffffff8009a2c4bf);
                *(int *)((long)plVar26 + 0x544) = *(int *)((long)plVar26 + 0x544) + -1;
                msm_camera_enable_vreg
                          (*plVar26 + 0x10,plVar26[0xad],(int)plVar26[0xb3],0,0,plVar30,0);
              }
              msm_camera_config_vreg(*plVar26 + 0x10,plVar26[0xad],(int)plVar26[0xb3],0,0,plVar30,0)
              ;
            }
            iVar12 = cam_config_ahb_clk(0,0,0,0);
            if (-1 < iVar12) goto LAB_ffffff8008b9b128;
          }
          printk(&DAT_ffffff8009a2a2a5,s_msm_csiphy_init_ffffff8009a2c4bf);
        }
        goto LAB_ffffff8008b9b128;
      }
      uVar19 = *(ulong *)(param_3 + 2);
      puVar5 = (undefined8 *)sp_el0;
      uVar15 = (long)(uVar19 << 8) >> 8;
      if (((*(byte *)((long)puVar5 + 0x6e) >> 5 & 1) != 0) ||
         (uVar25 = uVar19, ((uint)*puVar5 >> 0x18 & 1) != 0)) {
        uVar25 = uVar19 & uVar15;
      }
      bVar8 = 0xffffffffffffffe7 < uVar25;
      uVar25 = uVar25 + 0x18;
      uVar1 = 0;
      if (!bVar8 || uVar25 == 0) {
        uVar1 = puVar5[8];
      }
      if (bVar8) {
        uVar25 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar25,~uVar1) || CARRY8(uVar25 + ~uVar1,(ulong)bVar8)) &&
          uVar25 != uVar1 + !bVar8) {
        lVar14 = 0x18;
LAB_ffffff8008b9c6c4:
        memset(auStack_42c + (-4 - lVar14),0);
        uVar28 = 0x839;
        goto LAB_ffffff8008b9c6e0;
      }
      if ((uVar19 & uVar15 & (puVar5[8] ^ 0xffffffffffffffff)) != 0) {
        uVar19 = 0;
      }
      lVar14 = __arch_copy_from_user(&local_448,uVar19,0x18);
      if (lVar14 != 0) goto LAB_ffffff8008b9c6c4;
      if ((int)plVar26[0xac] == 1) {
        *(undefined4 *)(plVar26 + 0xac) = 0;
        msm_camera_enable_irq(plVar26[0x52],0);
      }
      bVar7 = local_448;
      lVar14 = plVar26[0x53];
      if (lVar14 == 0) {
        puVar16 = (undefined *)0xffffff8009a2c554;
LAB_ffffff8008b9b170:
        pcVar17 = s_msm_csiphy_lane_config_ffffff8009a2c56b;
        goto LAB_ffffff8008b9afbc;
      }
      lVar20 = *plVar26;
      bVar2 = *(byte *)(lVar20 + 8);
      uVar6 = *(ushort *)((long)plVar26 + (ulong)bVar2 * 2 + 0x548) | local_446;
      uVar10 = (uint)uVar6;
      *(ushort *)((long)plVar26 + (ulong)bVar2 * 2 + 0x548) = uVar6;
      uVar27 = (uint)local_448;
      if (uVar27 - 1 < 4) {
        uVar15 = msm_camera_clk_set_rate
                           (lVar20 + 0x10,plVar26[(ulong)*(uint *)((long)plVar26 + 0x554) + 0x60],
                            (int)plVar26[0xab]);
        if ((long)uVar15 < 0) {
          printk(&DAT_ffffff8009a2c5a1);
          iVar9 = -0x16;
        }
        else {
          if (uVar15 != 0) {
            if ((long)uVar15 < (long)(ulong)*(uint *)(plVar26 + 0xab)) {
              iVar9 = 0;
              if (uVar15 != 0) {
                iVar9 = (int)(*(uint *)(plVar26 + 0xab) / uVar15);
              }
              bVar2 = 0;
              if (iVar9 != 0) {
                bVar2 = (byte)((int)(uint)local_447 / iVar9);
              }
              local_447 = bVar2;
            }
          }
          if (*(char *)((long)plVar26 + 0x59c) == '\0') {
            uVar11 = *(uint *)(plVar26 + 0x59);
            if (((0xf < uVar11) && (plVar26[0x54] != 0)) && ((uVar11 == 0x3421 || (uVar11 < 0x500)))
               ) {
              uVar11 = msm_camera_io_r();
              if ((local_444 == 0) || ((~local_446 & 0x18) != 0)) {
                uVar11 = uVar11 & 0xfffffff0 | (uint)local_443;
              }
              else {
                uVar11 = uVar11 & 0xffffff0f | (uint)local_443 << 4;
              }
              msm_camera_io_w(uVar11,plVar26[0x54]);
              DataSynchronizationBarrier(3,3,0);
            }
            *(char *)(plVar26 + 0xa8) = local_43c;
            if (*(char *)((long)plVar26 + 0x55c) == '\x01') {
              if (local_43c == '\x01') {
                msm_camera_clk_enable(*plVar26 + 0x10,plVar26 + 0xa2,plVar26 + 0xa0,2,1);
                lVar14 = plVar26[0x53];
                if (*(uint *)((long)plVar26 + 0x2cc) < 0x500) {
                  uVar27 = 0;
                  uVar10 = local_446 & 7;
                  if ((local_446 & 7) != 0) {
                    uVar13 = 0x20 - (int)LZCOUNT(uVar10);
                    uVar11 = 1;
                    do {
                      uVar31 = uVar10 & 1;
                      uVar13 = uVar13 - 1;
                      uVar4 = uVar11 & 0x1f;
                      uVar11 = uVar11 + 2;
                      uVar10 = uVar10 >> 1;
                      uVar27 = uVar31 << (ulong)uVar4 & 0xffff | uVar27;
                    } while ((uVar13 & 0xffff) != 0);
                  }
                  msm_camera_io_w(uVar27,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x70));
                  msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x7c),
                                  lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x78));
                  if ((local_446 & 7) != 0) {
                    uVar15 = 0;
                    uVar10 = local_446 & 7;
                    do {
                      if ((uVar10 & 1) != 0) {
                        lVar20 = (uVar15 & 0xff) * 0x200;
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 300),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x128) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x134),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x130) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x14c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x148) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x154),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x150) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x9c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x98) + lVar20);
                        msm_camera_io_w(0,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xa0) + lVar20);
                        msm_camera_io_w(local_447,
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xa8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xb4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xb0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xbc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xb8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xc4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xc0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xcc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 200) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xd4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xd0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xdc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xd8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xe4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xe0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xec),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xe8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x104),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x100) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x10c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x108) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x114),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x110) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x11c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x118) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x124),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x120) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x134),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x130) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x13c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x138) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x15c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x158) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x164),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x160) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x16c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x168) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x184),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x180) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x84),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x80) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x8c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x88) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x94),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x90) + lVar20);
                        if (((int)plVar26[0x59] == 0x35) &&
                           ((ulong)local_448 * 2000000000 < local_438)) {
                          uVar24 = 0x40;
                        }
                        else {
                          uVar24 = *(undefined4 *)(plVar26[0x5b] + 0x144);
                        }
                        msm_camera_io_w(uVar24,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x140) +
                                               lVar20);
                      }
                      uVar15 = (ulong)((int)uVar15 + 1);
                      uVar27 = uVar10 >> 1;
                      uVar10 = uVar10 >> 1;
                    } while (uVar27 != 0);
                  }
                  uVar24 = 2;
                  if (local_444 != 1) {
                    uVar24 = 6;
                  }
                  msm_camera_io_w(uVar24,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 400));
                }
                else {
                  uVar27 = 0;
                  uVar10 = local_446 & 7;
                  if ((local_446 & 7) != 0) {
                    uVar13 = 0x20 - (int)LZCOUNT(uVar10);
                    uVar11 = 1;
                    do {
                      uVar31 = uVar10 & 1;
                      uVar13 = uVar13 - 1;
                      uVar4 = uVar11 & 0x1f;
                      uVar11 = uVar11 + 2;
                      uVar10 = uVar10 >> 1;
                      uVar27 = uVar31 << (ulong)uVar4 & 0xffff | uVar27;
                    } while ((uVar13 & 0xffff) != 0);
                  }
                  msm_camera_io_w(uVar27,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x70));
                  msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x7c),
                                  lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x78));
                  msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x2b4),
                                  lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x2b0));
                  if ((local_446 & 7) != 0) {
                    uVar15 = 0;
                    uVar10 = local_446 & 7;
                    do {
                      if ((uVar10 & 1) != 0) {
                        lVar20 = (uVar15 & 0xff) * 0x200;
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x134),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x130) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x14c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x148) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x154),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x150) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x9c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x98) + lVar20);
                        msm_camera_io_w(local_447,
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xa8) + lVar20);
                        msm_camera_io_w(0,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xa0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xb4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xb0) + lVar20);
                        msm_camera_io_w(0,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x270) + lVar20)
                        ;
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xbc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xb8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xc4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xc0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xcc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 200) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xd4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xd0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xdc),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xd8) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0xe4),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0xe0) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x114),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x110) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x13c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x138) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x144),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x140) + lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x27c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x278) + lVar20);
                      }
                      uVar15 = (ulong)((int)uVar15 + 1);
                      uVar27 = uVar10 >> 1;
                      uVar10 = uVar10 >> 1;
                    } while (uVar27 != 0);
                  }
                }
                usleep_range(10,0xf);
                msm_csiphy_cphy_irq_config(plVar26);
                uVar18 = 0x14;
              }
              else {
                if ((*(uint *)((long)plVar26 + 0x2cc) == 0x3421) ||
                   (*(uint *)((long)plVar26 + 0x2cc) < 0x500)) {
                  msm_csiphy_2phase_lane_config(plVar26,&local_448);
                }
                else {
                  lVar14 = plVar26[0x53];
                  uVar13 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x70));
                  uVar27 = 0;
                  uVar10 = 0;
                  uVar11 = 1;
                  do {
                    uVar31 = uVar11 & local_446 & 0x1f;
                    if (uVar11 == 2) {
                      uVar10 = uVar10 - 1;
                      if (uVar31 != 0) {
                        uVar15 = 0x700;
                        uVar27 = 0x80;
                        goto LAB_ffffff8008b9b824;
                      }
                    }
                    else if (uVar31 != 0) {
                      uVar27 = 1 << (ulong)((uVar27 & 0xf) << 1);
                      uVar15 = (ulong)(uVar10 << 9);
LAB_ffffff8008b9b824:
                      uVar13 = uVar27 | uVar13;
                      msm_camera_io_w(local_447,
                                      lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x208) +
                                      (uVar15 & 0xffff));
                    }
                    uVar10 = uVar10 + 1;
                    uVar11 = uVar11 << 1;
                    uVar27 = uVar10 & 0xffff;
                  } while (uVar27 < 4);
                  msm_camera_io_w(uVar13,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x70));
                  lVar20 = plVar26[0x5b];
                  if (local_444 == 1) {
                    memcpy(&iStack_430,lVar20 + 0x2d0,0x3c0);
                    lVar14 = 0;
                    piVar29 = (int *)((ulong)&iStack_430 | 4);
                    do {
                      if (piVar29[-1] == 0 && *piVar29 == 0) break;
                      msm_camera_io_w(*piVar29,plVar26[0x53] + (ulong)(uint)piVar29[-1]);
                      lVar14 = lVar14 + 1;
                      piVar29 = piVar29 + 2;
                    } while (lVar14 != 0x78);
                  }
                  else {
                    msm_camera_io_w(*(undefined4 *)(lVar20 + 0x7c),
                                    lVar14 + (ulong)*(uint *)(lVar20 + 0x78));
                    msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x194),
                                    lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 400));
                    msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x294),
                                    lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x290));
                    msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x2a4),
                                    lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x2a0));
                    uVar10 = 0;
                    uVar27 = 1;
                    do {
                      uVar11 = uVar10 - 1;
                      if ((uVar27 & local_446 & 0x1f) == 0) {
                        if (uVar27 != 2) {
                          uVar11 = uVar10;
                        }
                      }
                      else {
                        uVar15 = 0x700;
                        if (uVar27 != 2) {
                          uVar15 = (ulong)(uVar10 << 9) & 0xfe00;
                        }
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x284),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x280) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x28c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x288) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x234),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x230) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x224),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x220) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x24c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x248) + uVar15);
                        lVar20 = plVar26[0x5b];
                        if (uVar27 == 2) {
                          msm_camera_io_w(*(undefined4 *)(lVar20 + 700),
                                          lVar14 + (ulong)*(uint *)(lVar20 + 0x2b8));
                          puVar22 = (undefined4 *)(plVar26[0x5b] + 0x2c4);
                          lVar20 = lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x2c0);
                        }
                        else {
                          msm_camera_io_w(*(undefined4 *)(lVar20 + 0x29c),
                                          lVar14 + (ulong)*(uint *)(lVar20 + 0x298) + uVar15);
                          puVar22 = (undefined4 *)(plVar26[0x5b] + 0x2cc);
                          lVar20 = lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x2c8) + uVar15;
                          uVar11 = uVar10;
                        }
                        msm_camera_io_w(*puVar22,lVar20);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x204),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x200) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x21c),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x218) + uVar15);
                        msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x2ac),
                                        lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x2a8) + uVar15);
                      }
                      uVar10 = uVar11 + 1;
                      uVar27 = uVar27 << 1;
                    } while ((uVar10 & 0xffff) < 4);
                  }
                  msm_csiphy_cphy_irq_config(plVar26);
                }
                uVar18 = 0xb;
              }
              iVar9 = 0;
              *(undefined1 *)((long)plVar26 + 0x55d) = uVar18;
            }
            else {
              msm_camera_io_w(1,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x58));
              msm_camera_io_w(1,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x5c));
              if (*(uint *)(plVar26 + 0x59) < 0x10) {
                msm_camera_io_w(uVar10 << 2 | 3,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x30));
                msm_camera_io_w(0x10,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x18));
                msm_camera_io_w(local_447,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x1c));
                iVar9 = 0x24;
                msm_camera_io_w(0x24,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x40));
                puVar21 = (uint *)(plVar26[0x5b] + 0x4c);
              }
              else {
                msm_camera_io_w(uVar10 << 1 | 1,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x30));
                puVar21 = (uint *)(plVar26[0x5b] + 0x2c);
                iVar9 = (uint)local_444 << (ulong)(*(uint *)(plVar26[0x5b] + 0x54) & 0x1f);
              }
              msm_camera_io_w(iVar9,lVar14 + (ulong)*puVar21);
              uVar10 = uVar10 & 0x1f;
              if ((uVar6 & 0x1f) == 0) {
                iVar9 = 0;
              }
              else {
                iVar12 = 0;
                uVar13 = 0;
                uVar11 = 0;
                do {
                  iVar32 = iVar12 << 2;
                  iVar23 = iVar12 << 6;
                  uVar31 = uVar10;
                  while ((uVar31 & 1) == 0) {
                    iVar9 = 0;
                    iVar12 = iVar12 + 1;
                    uVar10 = uVar31 >> 1;
                    iVar32 = iVar32 + 4;
                    iVar23 = iVar23 + 0x40;
                    uVar31 = uVar31 >> 1;
                    if (uVar10 == 0) goto LAB_ffffff8008b9b128;
                  }
                  lVar20 = (long)iVar23;
                  msm_camera_io_w(0x10,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 4) + lVar20);
                  msm_camera_io_w(local_447,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 8) + lVar20);
                  msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x44),
                                  lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x48) + (long)iVar32);
                  msm_camera_io_w(*(undefined4 *)(plVar26[0x5b] + 0x44),
                                  lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x50) + (long)iVar32);
                  if ((int)plVar26[0xaa] == 1) {
                    if (iVar12 < 2) {
                      uVar10 = 4;
                      if (iVar12 != 1) {
                        uVar10 = uVar13;
                      }
                    }
                    else {
                      if (uVar11 != bVar7 && (int)uVar27 <= (int)uVar11) {
                        puVar16 = &DAT_ffffff8009a2c5ed;
                        goto LAB_ffffff8008b9b170;
                      }
                      uVar10 = (bVar7 - uVar11) * 0x10 | 8;
                    }
                    uVar13 = 4;
                    if ((((local_446 ^ 0xffff) & 0x18) != 0 || local_444 != 1) || uVar11 != 0) {
                      uVar13 = uVar10;
                    }
                    msm_camera_io_w(uVar13,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x28) + lVar20)
                    ;
                    msm_camera_io_w(0x17,lVar14 + (ulong)*(uint *)(plVar26[0x5b] + 0x24) + lVar20);
                    uVar11 = uVar11 + 1;
                  }
                  iVar9 = 0;
                  iVar12 = iVar12 + 1;
                  uVar10 = uVar31 >> 1;
                } while (uVar31 >> 1 != 0);
              }
            }
          }
          else {
            if (plVar26[0x54] == 0) {
              puVar16 = &DAT_ffffff8009a2c61b;
LAB_ffffff8008b9b410:
              printk(puVar16,s_msm_csiphy_snps_lane_config_ffffff8009a2c637);
              iVar9 = -0x16;
LAB_ffffff8008b9c02c:
              printk(&DAT_ffffff8009a2c5bf,s_msm_csiphy_lane_config_ffffff8009a2c56b,0x515);
            }
            else {
              lVar14 = plVar26[0x53];
              uVar10 = msm_camera_io_r();
              local_446 = local_446 & 0x3f;
              if (local_446 == 0x13) {
                if ((int)plVar26[0xb4] == 3) {
                  uVar24 = 4;
LAB_ffffff8008b9be1c:
                  *(undefined4 *)(plVar26 + 0xb4) = uVar24;
                }
                else {
                  if ((int)plVar26[0xb4] == 0) {
                    uVar24 = 2;
                    goto LAB_ffffff8008b9be1c;
                  }
                  if (plVar26[0xb5] == local_438) goto LAB_ffffff8008b9c4bc;
                  printk(&DAT_ffffff8009a2c653);
                }
                uVar28 = 2;
                uVar27 = 1;
                uVar10 = uVar10 & 0xfffffff0 | (uint)local_443;
LAB_ffffff8008b9be54:
                msm_camera_io_w(uVar10,plVar26[0x54]);
                DataSynchronizationBarrier(3,3,0);
                if (1 < uVar27) {
LAB_ffffff8008b9bf18:
                  iVar9 = msm_csiphy_snps_2_lane_config(plVar26,&local_448,2,uVar28);
                  if (-1 < iVar9) {
                    plVar30 = plVar26 + 0x5b;
                    lVar20 = plVar26[0x53];
                    uVar3 = *(undefined2 *)(plVar26[0x5b] + 0x6e4);
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0));
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 4);
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 8);
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 0xc);
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e8));
                    msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e8) + 4);
                    if (uVar27 < 2) {
                      if (uVar27 != 0) goto LAB_ffffff8008b9bfd0;
                      uVar28 = 0xf;
                      msm_camera_io_w(0xf,lVar14 + (ulong)*(uint *)(*plVar30 + 0x6d0));
                      msm_camera_io_w(*(undefined4 *)(*plVar30 + 0x744),
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x740));
                      msm_camera_io_w(*(int *)(*plVar30 + 0x744) == 0,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x740) + 0x800);
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x760));
                      msm_camera_io_w(uVar10 | 0x20,lVar14 + (ulong)*(uint *)(*plVar30 + 0x760));
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x760) + 0x800);
                      msm_camera_io_w(uVar10 | 0x20,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x760) + 0x800);
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x768));
                      msm_camera_io_w(uVar10 | 0x20,lVar14 + (ulong)*(uint *)(*plVar30 + 0x768));
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x768) + 0x800);
                      msm_camera_io_w(uVar10 | 0x20,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x768) + 0x800);
                      uVar10 = *(uint *)(*plVar30 + 0x774);
                      msm_camera_io_w(uVar10,lVar14 + (ulong)*(uint *)(*plVar30 + 0x770));
                      msm_camera_io_w(uVar10 | 8,lVar14 + (ulong)*(uint *)(*plVar30 + 0x770) + 0x800
                                     );
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x700) + 0x800);
                      msm_camera_io_w(uVar10 | 3,lVar14 + (ulong)*(uint *)(*plVar30 + 0x700) + 0x800
                                     );
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x708) + 0x800);
                      msm_camera_io_w(uVar10 & 0xfffffffc | 2,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x708) + 0x800);
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x758));
                      msm_camera_io_w(uVar10 | 4,lVar14 + (ulong)*(uint *)(*plVar30 + 0x758));
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x758) + 0x800);
                      msm_camera_io_w(uVar10 & 0xfffffff3 | 0x88,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x758) + 0x800);
                      uVar10 = msm_camera_io_r(lVar14 + (ulong)*(uint *)(*plVar30 + 0x748) + 0x800);
                      msm_camera_io_w(uVar10 | 0x80,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x748) + 0x800);
                      msm_camera_io_w(*(undefined4 *)(*plVar30 + 0x754),
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x750) + 0x800);
                      uVar10 = *(uint *)(*plVar30 + 0x6bc);
                      msm_camera_io_w(uVar10 & 0xfffffffe,
                                      lVar14 + (ulong)*(uint *)(*plVar30 + 0x6b8));
                      uVar10 = uVar10 | 1;
                      puVar21 = (uint *)(*plVar30 + 0x6b8);
                    }
                    else {
                      uVar10 = 0xc;
                      uVar28 = 0xc;
                      puVar21 = (uint *)(*plVar30 + 0x6d0);
                    }
                    goto LAB_ffffff8008b9c308;
                  }
                  uVar28 = 0x197;
LAB_ffffff8008b9c020:
                  printk(&DAT_ffffff8009a2c5bf,s_msm_csiphy_snps_lane_config_ffffff8009a2c637,uVar28
                        );
                  goto LAB_ffffff8008b9c02c;
                }
                iVar9 = msm_csiphy_snps_2_lane_config(plVar26,&local_448,1,uVar28);
                if (iVar9 < 0) {
                  uVar28 = 0x18d;
                  goto LAB_ffffff8008b9c020;
                }
                if (uVar27 == 0) goto LAB_ffffff8008b9bf18;
                lVar20 = plVar26[0x53];
                uVar3 = *(undefined2 *)(plVar26[0x5b] + 0x6e4);
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0));
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 4);
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 8);
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e0) + 0xc);
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e8));
                msm_camera_io_w(uVar3,lVar20 + (ulong)*(uint *)(plVar26[0x5b] + 0x6e8) + 4);
LAB_ffffff8008b9bfd0:
                uVar10 = 3;
                uVar28 = 3;
                puVar21 = (uint *)(plVar26[0x5b] + 0x6d0);
LAB_ffffff8008b9c308:
                plVar30 = plVar26 + 0x5b;
                msm_camera_io_w(uVar10,lVar14 + (ulong)*puVar21);
                msm_camera_io_w(uVar28,lVar14 + (ulong)*(uint *)(*plVar30 + 0x6c0));
                if (uVar27 < 2) {
                  if (uVar27 == 0) {
                    uVar28 = 3;
                  }
                  else {
                    uVar28 = 1;
                  }
                }
                else {
                  uVar28 = 2;
                }
                msm_camera_io_w(uVar28,lVar14 + (ulong)*(uint *)(*plVar30 + 0x6c8));
                if (uVar27 < 2) {
                  if (uVar27 == 0) {
                    uVar28 = 3;
                  }
                  else {
                    uVar28 = 1;
                  }
                }
                else {
                  uVar28 = 2;
                }
                msm_camera_io_w(uVar28,lVar14 + (ulong)*(uint *)(*plVar30 + 0x6d8));
                if (uVar27 < 2) {
                  if (uVar27 == 0) {
                    uVar28 = 0xf;
                  }
                  else {
                    uVar28 = 5;
                  }
                }
                else {
                  uVar28 = 10;
                }
                msm_camera_io_w(uVar28,lVar14 + (ulong)*(uint *)(*plVar30 + 0x6a0));
                lVar20 = lVar14 + (ulong)(1 < uVar27) * 0x800;
                uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                if ((uVar10 | 0x10) != uVar10) {
                  usleep_range(100,0x96);
                  uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                  if ((uVar10 | 0x10) != uVar10) {
                    usleep_range(100,0x96);
                    uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                    if ((uVar10 | 0x10) != uVar10) {
                      usleep_range(100,0x96);
                      uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                      if ((uVar10 | 0x10) != uVar10) {
                        usleep_range(100,0x96);
                        uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                        if ((uVar10 | 0x10) != uVar10) {
                          usleep_range(100,0x96);
                          uVar10 = msm_camera_io_r(lVar20 + (ulong)*(uint *)(*plVar30 + 0x730));
                          if ((uVar10 | 0x10) != uVar10) {
                            usleep_range(100,0x96);
                            puVar16 = &DAT_ffffff8009a2c693;
                            goto LAB_ffffff8008b9b410;
                          }
                        }
                      }
                    }
                  }
                }
                msm_camera_io_w(*(undefined4 *)(*plVar30 + 0x6d4),
                                lVar14 + (ulong)*(uint *)(*plVar30 + 0x6d0));
              }
              else {
                if (local_446 != 0x1f) {
                  if (local_446 != 0x2c) {
                    puVar16 = &DAT_ffffff8009a2c66c;
                    goto LAB_ffffff8008b9b410;
                  }
                  if ((int)plVar26[0xb4] == 2) {
                    uVar24 = 4;
LAB_ffffff8008b9bddc:
                    *(undefined4 *)(plVar26 + 0xb4) = uVar24;
                  }
                  else {
                    if ((int)plVar26[0xb4] == 0) {
                      uVar24 = 3;
                      goto LAB_ffffff8008b9bddc;
                    }
                    if (plVar26[0xb5] == local_438) goto LAB_ffffff8008b9c4bc;
                    printk(&DAT_ffffff8009a2c653);
                  }
                  uVar10 = uVar10 & 0xffffff0f;
                  uVar27 = 2;
                  uVar28 = 2;
LAB_ffffff8008b9be10:
                  uVar10 = uVar10 | (uint)local_443 << 4;
                  goto LAB_ffffff8008b9be54;
                }
                if ((int)plVar26[0xb4] == 0) {
LAB_ffffff8008b9b3e8:
                  uVar27 = 0;
                  uVar28 = 4;
                  *(undefined4 *)(plVar26 + 0xb4) = 1;
                  uVar10 = uVar10 & 0xffffff00 | (uint)local_443;
                  goto LAB_ffffff8008b9be10;
                }
                if (plVar26[0xb5] != local_438) {
                  printk(&DAT_ffffff8009a2c653);
                  goto LAB_ffffff8008b9b3e8;
                }
              }
LAB_ffffff8008b9c4bc:
              iVar9 = 0;
            }
            *(undefined1 *)((long)plVar26 + 0x55d) = 4;
            *(undefined1 *)((long)plVar26 + 0x5a4) = 2;
          }
        }
      }
      else {
        printk(&DAT_ffffff8009a2c582,s_msm_csiphy_lane_config_ffffff8009a2c56b,local_448);
        iVar9 = 0;
      }
    }
    goto LAB_ffffff8008b9b128;
  }
  iVar9 = -0x203;
LAB_ffffff8008b9b128:
  mutex_unlock(plVar26 + 0x55);
  lVar14 = (long)iVar9;
LAB_ffffff8008b9b134:
  if (__stack_chk_guard != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(lVar14);
  }
  return;
}


// ===== msm_cci_probe @ ffffff8008b8fcf8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 msm_cci_probe(long param_1)

{
  long *plVar1;
  uint uVar2;
  byte bVar3;
  int iVar4;
  undefined4 uVar5;
  long *plVar6;
  long lVar7;
  undefined4 *puVar8;
  uint *puVar9;
  undefined8 uVar10;
  ulong *puVar11;
  uint *puVar12;
  bool bVar13;
  undefined4 *puVar14;
  undefined8 uVar15;
  ulong uVar16;
  ulong uVar17;
  undefined4 uStack_6c;
  long lStack_68;
  
  lStack_68 = __stack_chk_guard;
  plVar6 = (long *)kmem_cache_alloc_trace(DAT_ffffff8009add648,0x14080c0,0x5d8);
  if (plVar6 == (long *)0x0) {
    printk(0xffffff8009a2a13d,0xffffff8009a2a155);
    uVar15 = 0xfffffff4;
    goto LAB_ffffff8008b904a4;
  }
  plVar1 = plVar6 + 1;
  v4l2_subdev_init(plVar1,&msm_cci_subdev_ops);
  snprintf(plVar6 + 0x19,0x20,0xffffff8009a2a135);
  lVar7 = *(long *)(param_1 + 0x288);
  plVar6[0x1e] = (long)plVar6;
  *(long **)(param_1 + 0xa8) = plVar1;
  if (lVar7 != 0) {
    of_property_read_variable_u32_array(lVar7,0xffffff80099374c2,param_1 + 8,1,0);
  }
  iVar4 = msm_camera_get_clk_info_and_rates
                    (param_1,plVar6 + 0x5a,plVar6 + 0x58,plVar6 + 0x59,plVar6 + 0x57,plVar6 + 0x56);
  if (iVar4 < 0) {
    printk(0xffffff8009a2a163,0xffffff8009a2a155);
    kfree(plVar6);
    uVar15 = 0xfffffff2;
    goto LAB_ffffff8008b904a4;
  }
  *(undefined1 *)((long)plVar6 + 0x2a4) = 0;
  lVar7 = msm_camera_get_reg_base(param_1,0xffffff8009a2a139,1);
  plVar6[0x53] = lVar7;
  if (lVar7 == 0) {
    uVar15 = 0xffffff8009a2a187;
LAB_ffffff8008b902e0:
    printk(uVar15,0xffffff8009a2a155);
    uVar15 = 0xffffffed;
  }
  else {
    lVar7 = msm_camera_get_irq(param_1,0xffffff8009a2a139);
    plVar6[0x52] = lVar7;
    if (lVar7 == 0) {
      uVar15 = 0xffffff8009a2a19f;
      goto LAB_ffffff8008b902e0;
    }
    iVar4 = msm_camera_register_irq(param_1,lVar7,msm_cci_irq,1,0xffffff8009a2a139,plVar6);
    if (iVar4 < 0) {
      printk(0xffffff8009a2a1b7,0xffffff8009a2a155);
      uVar15 = 0xfffffff0;
    }
    else {
      msm_camera_enable_irq(plVar6[0x52],0);
      *plVar6 = param_1;
      plVar6[0x17] = (long)&msm_cci_internal_ops;
      *(uint *)((long)plVar6 + 0xa4) = *(uint *)((long)plVar6 + 0xa4) | 4;
      media_entity_pads_init(plVar1,0,0);
      plVar6[5] = (long)(plVar6 + 0x19);
      *(undefined4 *)((long)plVar6 + 0x34) = 0x10f0a;
      *(undefined4 *)(plVar6 + 0x28) = 0x20006;
      msm_sd_register(plVar1);
      *plVar6 = param_1;
      *(undefined4 *)(plVar6 + 99) = 0;
      __mutex_init(plVar6 + 0x65,0xffffff8009a2ab35,&msm_cci_init_cci_params___key);
      *(undefined4 *)(plVar6 + 0x69) = 0;
      __init_waitqueue_head(plVar6 + 0x6a,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      __mutex_init(plVar6 + 0x6d,0xffffff8009a2ab5c,&msm_cci_init_cci_params___key_76);
      *(undefined4 *)(plVar6 + 0x75) = 0;
      __init_waitqueue_head(plVar6 + 0x76,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      *(undefined4 *)(plVar6 + 0x7e) = 0;
      __mutex_init(plVar6 + 0x71,0xffffff8009a2ab5c,&msm_cci_init_cci_params___key_76);
      *(undefined4 *)(plVar6 + 0x79) = 0;
      __init_waitqueue_head(plVar6 + 0x7a,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      *(undefined8 *)((long)plVar6 + 0x3f4) = 0;
      __mutex_init(plVar6 + 0x81,0xffffff8009a2ab35,&msm_cci_init_cci_params___key);
      *(undefined4 *)(plVar6 + 0x85) = 0;
      __init_waitqueue_head(plVar6 + 0x86,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      __mutex_init(plVar6 + 0x89,0xffffff8009a2ab5c,&msm_cci_init_cci_params___key_76);
      *(undefined4 *)(plVar6 + 0x91) = 0;
      __init_waitqueue_head(plVar6 + 0x92,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      *(undefined4 *)(plVar6 + 0x9a) = 0;
      __mutex_init(plVar6 + 0x8d,0xffffff8009a2ab5c,&msm_cci_init_cci_params___key_76);
      *(undefined4 *)(plVar6 + 0x95) = 0;
      __init_waitqueue_head(plVar6 + 0x96,s__x_>wait_ffffff80098ec351,&__init_completion___key);
      *(undefined4 *)((long)plVar6 + 0x4d4) = 0;
      uVar15 = *(undefined8 *)(*plVar6 + 0x288);
      lVar7 = 0;
      puVar8 = (undefined4 *)((long)plVar6 + 0x4f4);
      uStack_6c = 0;
      do {
        uVar10 = 0xffffff8009a2abca;
        if (((uint)lVar7 & 0xff) < 4) {
          uVar10 = *(undefined8 *)(lVar7 * 8 + -0x7ff6a05c78);
        }
        uVar10 = of_find_node_by_name(uVar15,uVar10);
        iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2abdf,&uStack_6c,1,0);
        if (iVar4 < 0) {
LAB_ffffff8008b901d8:
          *(undefined8 *)(puVar8 + -5) = 0xe700cc00ae00c9;
          *(undefined8 *)(puVar8 + -3) = 0x60000e300a20016;
          *(undefined1 *)(puVar8 + -1) = 3;
          *puVar8 = 37500000;
        }
        else {
          *(short *)(puVar8 + -5) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2abed,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)((long)puVar8 + -0x12) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2abfa,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)(puVar8 + -4) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac0a,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)((long)puVar8 + -0xe) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac1a,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)(puVar8 + -3) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac2a,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)((long)puVar8 + -10) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac3a,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(short *)(puVar8 + -2) = (short)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac47,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(char *)((long)puVar8 + -6) = (char)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac5e,&uStack_6c,1,0);
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          *(char *)((long)puVar8 + -5) = (char)uStack_6c;
          iVar4 = of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac6d,&uStack_6c,1,0);
          uVar5 = uStack_6c;
          if (iVar4 < 0) goto LAB_ffffff8008b901d8;
          uStack_6c = 0;
          *(char *)(puVar8 + -1) = (char)uVar5;
          of_property_read_variable_u32_array(uVar10,0xffffff8009a2ac79,&uStack_6c,1,0);
          *puVar8 = uStack_6c;
        }
        lVar7 = lVar7 + 1;
        puVar8 = puVar8 + 6;
      } while (lVar7 != 4);
      uVar15 = *(undefined8 *)(*plVar6 + 0x288);
      bVar3 = of_count_phandle_with_args(uVar15,0xffffff8009a61f18,0xffffff800992bd6f);
      *(byte *)(plVar6 + 0xa9) = bVar3;
      if (bVar3 == 0) {
        uVar10 = 0x76e;
        uVar15 = 0xffffff8009a2ac8a;
LAB_ffffff8008b9032c:
        printk(uVar15,0xffffff8009a2aca0,uVar10);
      }
      else {
        uVar16 = (ulong)bVar3;
        puVar8 = (undefined4 *)__kmalloc(uVar16 * 0x18,0x14080c0);
        plVar6[0xa8] = (long)puVar8;
        if (puVar8 == (undefined4 *)0x0) {
          uVar10 = 0x775;
          uVar15 = 0xffffff8009a2acb9;
          goto LAB_ffffff8008b9032c;
        }
        if (bVar3 == 0) {
          bVar13 = true;
        }
        else {
          uVar17 = 0;
          puVar14 = puVar8;
          do {
            uVar5 = of_get_named_gpio_flags(uVar15,0xffffff8009a61f18,uVar17 & 0xffffffff,0);
            uVar17 = uVar17 + 1;
            *puVar14 = uVar5;
            puVar14 = puVar14 + 6;
          } while (uVar17 != uVar16);
          bVar13 = false;
        }
        puVar9 = (uint *)__kmalloc(uVar16 << 2,0x14080c0);
        if (puVar9 == (uint *)0x0) {
LAB_ffffff8008b90408:
          kfree(plVar6[0xa8]);
          plVar6[0xa8] = 0;
          *(undefined1 *)(plVar6 + 0xa9) = 0;
        }
        else {
          iVar4 = of_property_read_variable_u32_array(uVar15,0xffffff8009a2acc9,puVar9,uVar16,0);
          if (iVar4 < 0) {
            uVar10 = 0x788;
LAB_ffffff8008b903e8:
            printk(0xffffff8009a2acb9,0xffffff8009a2aca0,uVar10);
            kfree(puVar9);
            goto LAB_ffffff8008b90408;
          }
          if (!bVar13) {
            uVar17 = 0;
            puVar11 = (ulong *)(puVar8 + 2);
            puVar12 = puVar9;
            do {
              uVar17 = uVar17 + 1;
              *puVar11 = (ulong)*puVar12;
              puVar11 = puVar11 + 3;
              puVar12 = puVar12 + 1;
            } while (uVar17 != uVar16);
            uVar17 = 0;
            puVar8 = puVar8 + 4;
            uVar10 = 0x797;
            do {
              iVar4 = of_property_read_string_helper
                                (uVar15,0xffffff8009a2acdd,puVar8,1,uVar17 & 0xffffffff);
              if (iVar4 < 0) goto LAB_ffffff8008b903e8;
              uVar17 = uVar17 + 1;
              puVar8 = puVar8 + 6;
            } while (uVar17 != uVar16);
          }
          kfree(puVar9);
        }
      }
      iVar4 = msm_camera_get_dt_vreg_data
                        (*(undefined8 *)(*plVar6 + 0x288),plVar6 + 0xb0,plVar6 + 0xb6);
      if (iVar4 < 0) {
        printk(0xffffff8009a2a1cf,0xffffff8009a2a155);
      }
      else {
        uVar2 = *(uint *)(plVar6 + 0xb6);
        if (uVar2 < 6) {
          iVar4 = of_platform_populate(*(undefined8 *)(param_1 + 0x288),0,0,param_1 + 0x10);
          if (iVar4 != 0) {
            printk(0xffffff8009a2a220,0xffffff8009a2a155,iVar4);
          }
          *(undefined4 *)(plVar6 + 0x55) = 1;
          _g_cci_subdev = plVar1;
          lVar7 = __alloc_workqueue_key(&DAT_ffffff80099076bc,0xe000a,1,0,0,0xffffff8009a2a248);
          plVar6[0xb7] = lVar7;
          if (lVar7 == 0) {
            printk(0xffffff8009a2a253);
          }
          lVar7 = __alloc_workqueue_key(&DAT_ffffff80099076bc,0xe000a,1,0,0,0xffffff8009a2a248);
          plVar6[0xb8] = lVar7;
          if (lVar7 == 0) {
            printk(0xffffff8009a2a253);
          }
          uVar15 = 0;
          goto LAB_ffffff8008b904a4;
        }
        printk(0xffffff8009a2a1f7,0xffffff8009a2a155,uVar2,5);
        kfree(plVar6[0xb0]);
      }
      uVar15 = 0xfffffff2;
    }
    msm_camera_put_reg_base(param_1,plVar6[0x53],0xffffff8009a2a139,1);
  }
  kfree(plVar6);
LAB_ffffff8008b904a4:
  if (__stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar15;
}


// ===== msm_cci_config @ ffffff8008b90970

int msm_cci_config(long *param_1,int *param_2)

{
  bool bVar1;
  long *plVar2;
  uint uVar3;
  char cVar4;
  ushort uVar5;
  ushort uVar6;
  ushort uVar7;
  uint uVar8;
  int iVar9;
  int iVar10;
  undefined4 uVar11;
  uint uVar12;
  undefined *puVar13;
  char *pcVar14;
  undefined8 uVar15;
  long *plVar16;
  undefined8 uVar17;
  undefined4 uVar18;
  long lVar19;
  long lVar20;
  long *plVar21;
  uint uVar22;
  uint uVar23;
  ulong uVar24;
  uint uVar25;
  ushort uVar26;
  uint uVar27;
  ulong uVar28;
  long lVar29;
  ulong uVar30;
  uint uVar31;
  
  iVar9 = 0;
  switch(param_2[4]) {
  case 0:
    plVar16 = (long *)param_1[0x1d];
    if ((param_2 != (int *)0x0) && (plVar16 != (long *)0x0)) {
      iVar9 = cam_config_ahb_clk(0,0,2,1);
      if (iVar9 < 0) {
        puVar13 = &DAT_ffffff8009a2a2a5;
      }
      else {
        cVar4 = *(char *)((long)plVar16 + 0x2a4);
        *(char *)((long)plVar16 + 0x2a4) = cVar4 + '\x01';
        if (cVar4 != '\0') {
          uVar27 = *(uint *)(*(long *)(param_2 + 2) + 0x10);
          uVar28 = (ulong)uVar27;
          if (uVar27 < 2) {
            mutex_lock(plVar16 + uVar28 * 0x1c + 0x65);
            mutex_lock(plVar16 + uVar28 * 0x1c + 0x6d);
            mutex_lock(plVar16 + uVar28 * 0x1c + 0x71);
            flush_workqueue(plVar16[uVar28 + 0xb7]);
            lVar19 = plVar16[0x53];
            uVar11 = 0x3f1;
            if (uVar27 != 0) {
              uVar11 = 0x3f001;
            }
            *(undefined4 *)(plVar16 + uVar28 * 0x1c + 0x69) = 0;
            *(undefined4 *)(plVar16 + uVar28 * 0x1c + 0x75) = 0;
            *(undefined4 *)(plVar16 + uVar28 * 0x1c + 0x79) = 0;
            *(undefined1 *)((long)plVar16 + uVar28 * 0xe0 + 0x326) = 1;
            msm_camera_io_w_mb(uVar11,lVar19 + 4);
            iVar9 = wait_for_completion_timeout(plVar16 + uVar28 * 0x1c + 0x69,0x32);
            if (iVar9 < 1) {
              printk(&DAT_ffffff8009a2a2c3,s_msm_cci_init_ffffff8009a2a298,0x556);
            }
            mutex_unlock(plVar16 + uVar28 * 0x1c + 0x71);
            mutex_unlock(plVar16 + uVar28 * 0x1c + 0x6d);
            mutex_unlock(plVar16 + uVar28 * 0x1c + 0x65);
            iVar9 = 0;
          }
          else {
            iVar9 = 0;
          }
          break;
        }
        uVar28 = devm_pinctrl_get(*plVar16 + 0x10);
        plVar16[0xaa] = uVar28;
        if ((uVar28 == 0) || (0xfffffffffffff000 < uVar28)) {
          uVar15 = 0x4b9;
          puVar13 = &DAT_ffffff8009a2a44b;
LAB_ffffff8008b91384:
          printk(puVar13,s_msm_cci_pinctrl_init_ffffff8009a2a478,uVar15);
          printk(&DAT_ffffff8009a2a2db,s_msm_cci_init_ffffff8009a2a298,0x562);
          *(undefined1 *)(plVar16 + 0xae) = 0;
        }
        else {
          uVar28 = pinctrl_lookup_state(uVar28,s_cci_default_ffffff8009a2a48d);
          plVar16[0xab] = uVar28;
          if ((uVar28 == 0) || (0xfffffffffffff000 < uVar28)) {
            uVar15 = 0x4c1;
            puVar13 = &DAT_ffffff8009a2a499;
            goto LAB_ffffff8008b91384;
          }
          uVar28 = pinctrl_lookup_state(plVar16[0xaa],s_cci_suspend_ffffff8009a2a4c9);
          plVar16[0xac] = uVar28;
          if ((uVar28 == 0) || (0xfffffffffffff000 < uVar28)) {
            uVar15 = 0x4c9;
            puVar13 = &DAT_ffffff8009a2a4d5;
            goto LAB_ffffff8008b91384;
          }
          *(undefined1 *)(plVar16 + 0xae) = 1;
        }
        iVar9 = msm_camera_request_gpio_table(plVar16[0xa8],(char)plVar16[0xa9],1);
        if (((char)plVar16[0xae] != '\0') &&
           (iVar10 = pinctrl_select_state(plVar16[0xaa],plVar16[0xab]), iVar10 != 0)) {
          printk(&DAT_ffffff8009a2a305,s_msm_cci_init_ffffff8009a2a298,0x56e);
        }
        if (-1 < iVar9) {
          plVar2 = plVar16 + 0xb1;
          iVar9 = msm_camera_config_vreg
                            (*plVar16 + 0x10,plVar16[0xb0],(int)plVar16[0xb6],0,0,plVar2,1);
          if (iVar9 < 0) {
            printk(&DAT_ffffff8009a2a32d,s_msm_cci_init_ffffff8009a2a298,0x578);
          }
          else {
            iVar9 = msm_camera_enable_vreg
                              (*plVar16 + 0x10,plVar16[0xb0],(int)plVar16[0xb6],0,0,plVar2,1);
            if (iVar9 < 0) {
              printk(&DAT_ffffff8009a2a34d,s_msm_cci_init_ffffff8009a2a298,0x57f);
            }
            else {
              if (*(uint *)(*(long *)(param_2 + 2) + 0xc) < 4) {
                uVar27 = *(uint *)((long)plVar16 +
                                  (ulong)*(uint *)(*(long *)(param_2 + 2) + 0xc) * 0x18 + 0x4f4);
                uVar12 = of_property_match_string
                                   (*(undefined8 *)(*plVar16 + 0x288),s_clock_names_ffffff8009952a45
                                    ,s_cci_src_clk_ffffff8009a2a53d);
                if ((int)uVar12 < 0) {
                  plVar21 = (long *)plVar16[0x59];
                  *(undefined4 *)((long)plVar16 + 0x574) = 0x1333;
                }
                else {
                  if (uVar27 != 0) {
                    if (plVar16[0x57] != 0) {
                      uVar28 = 0;
                      uVar30 = 1;
                      do {
                        if (*(uint *)(*(long *)(plVar16[0x59] + uVar28 * 8) + (ulong)uVar12 * 4) ==
                            uVar27) {
                          plVar21 = (long *)(plVar16[0x59] + uVar28 * 8);
                          *(uint *)(plVar16 + 0xaf) = uVar27;
                          *(uint *)((long)plVar16 + 0x574) =
                               (((uint)((ulong)uVar27 * 0x10624dd3 >> 0x20) & 0x1fffffc0) << 2) /
                               1000;
                          goto LAB_ffffff8008b91628;
                        }
                        bVar1 = uVar30 < (ulong)plVar16[0x57];
                        uVar28 = uVar30;
                        uVar30 = (ulong)((int)uVar30 + 1);
                      } while (bVar1);
                    }
                    goto LAB_ffffff8008b917e8;
                  }
                  plVar21 = (long *)plVar16[0x59];
                  uVar27 = *(uint *)(*plVar21 + (ulong)uVar12 * 4);
                  if (uVar27 == 0) {
                    printk(&DAT_ffffff8009a2a549,s_msm_cci_cycles_per_ms_ffffff8009a2a56e,0x4d7,
                           0x1333);
                    plVar21 = (long *)plVar16[0x59];
                    *(undefined4 *)((long)plVar16 + 0x574) = 0x1333;
                  }
                  else {
                    *(uint *)((long)plVar16 + 0x574) =
                         (((uint)((ulong)uVar27 * 0x10624dd3 >> 0x20) & 0x1fffffc0) << 2) / 1000;
                  }
                }
LAB_ffffff8008b91628:
                lVar19 = *plVar21;
                if (lVar19 != 0) {
                  if (plVar16[0x56] == 0) {
                    uVar28 = 0;
                  }
                  else {
                    uVar24 = 0;
                    uVar30 = 1;
                    do {
                      *(ulong *)(plVar16[0x5a] + uVar24 * 0x18 + 8) =
                           (ulong)*(uint *)(lVar19 + uVar24 * 4);
                      uVar24 = uVar30 & 0xff;
                      uVar28 = plVar16[0x56];
                      uVar30 = (ulong)((int)uVar30 + 1);
                    } while (uVar24 < uVar28);
                  }
                  iVar9 = msm_camera_clk_enable
                                    (*plVar16 + 0x10,plVar16[0x5a],plVar16[0x58],uVar28,1);
                  if (-1 < iVar9) {
                    *(undefined4 *)(plVar16 + 0x69) = 0;
                    *(undefined4 *)(plVar16 + 0x75) = 0;
                    *(undefined4 *)(plVar16 + 0x79) = 0;
                    iVar9 = msm_camera_enable_irq(plVar16[0x52],1);
                    if (iVar9 < 0) {
                      printk(&DAT_ffffff8009a2a386,s_msm_cci_init_ffffff8009a2a298);
                    }
                    uVar11 = msm_camera_io_r_mb(plVar16[0x53]);
                    *(undefined4 *)(plVar16 + 0x54) = uVar11;
                    printk(&DAT_ffffff8009a2a39f,s_msm_cci_init_ffffff8009a2a298,0x5a0,uVar11);
                    uVar27 = *(uint *)(plVar16 + 0x54);
                    *(undefined2 *)((long)plVar16 + 0x5b4) = 10;
                    if (0x800 < uVar27 >> 0x11) {
                      *(undefined2 *)((long)plVar16 + 0x5b4) = 0x10b;
                    }
                    uVar11 = 0x80;
                    if (uVar27 < 0x10060000) {
                      uVar11 = 0x40;
                    }
                    uVar18 = 0x20;
                    if (uVar27 < 0x10060000) {
                      uVar18 = 0x10;
                    }
                    *(undefined4 *)(plVar16 + 0x5b) = uVar11;
                    *(undefined4 *)(plVar16 + 0x5f) = uVar11;
                    *(undefined4 *)(plVar16 + 0x5d) = uVar18;
                    *(undefined4 *)(plVar16 + 0x61) = uVar18;
                    *(undefined1 *)((long)plVar16 + 0x326) = 1;
                    msm_camera_io_w_mb(0xf73f3f7,plVar16[0x53] + 4);
                    msm_camera_io_w_mb(1,plVar16[0x53] + 4);
                    iVar10 = wait_for_completion_timeout(plVar16 + 0x69,0x32);
                    if (iVar10 < 1) {
                      printk(&DAT_ffffff8009a2a3bb,s_msm_cci_init_ffffff8009a2a298,0x5cf);
                      iVar9 = -0x6e;
                      if (iVar10 != 0) {
                        iVar9 = iVar10;
                      }
                    }
                    else {
                      plVar16[0x9b] = 0x400000004;
                      msm_camera_io_w_mb(0x7fff7ff7,plVar16[0x53] + 0xc04);
                      msm_camera_io_w_mb(0x7fff7ff7,plVar16[0x53] + 0xc08);
                      msm_camera_io_w_mb(1,plVar16[0x53] + 0xc00);
                      if ((plVar16[0xb7] != 0) && (flush_workqueue(), plVar16[0xb8] != 0)) {
                        flush_workqueue();
                        iVar9 = 0;
                        *(undefined4 *)(plVar16 + 0x55) = 0;
                        break;
                      }
                      printk(&DAT_ffffff8009a2a3e1);
                      iVar9 = -0xc;
                    }
                    msm_camera_enable_irq(plVar16[0x52],0);
                    msm_camera_clk_enable
                              (*plVar16 + 0x10,plVar16[0x5a],plVar16[0x58],(int)plVar16[0x56],0);
                    goto LAB_ffffff8008b917fc;
                  }
                }
              }
              else {
                printk(&DAT_ffffff8009a2a505,s_msm_cci_get_clk_rates_ffffff8009a2a527,0x4eb);
              }
LAB_ffffff8008b917e8:
              printk(&DAT_ffffff8009a2a36d,s_msm_cci_init_ffffff8009a2a298);
            }
LAB_ffffff8008b917fc:
            msm_camera_config_vreg(*plVar16 + 0x10,plVar16[0xb0],(int)plVar16[0xb6],0,0,plVar2,0);
          }
          if (((char)plVar16[0xae] != '\0') &&
             (iVar10 = pinctrl_select_state(plVar16[0xaa],plVar16[0xac]), iVar10 != 0)) {
            printk(&DAT_ffffff8009a2a3fd,s_msm_cci_init_ffffff8009a2a298,0x5f6);
          }
          msm_camera_request_gpio_table(plVar16[0xa8],(char)plVar16[0xa9],0);
        }
        *(char *)((long)plVar16 + 0x2a4) = *(char *)((long)plVar16 + 0x2a4) + -1;
        iVar10 = cam_config_ahb_clk(0,0,2,0);
        if (-1 < iVar10) break;
        puVar13 = &DAT_ffffff8009a2a426;
      }
      printk(puVar13,s_msm_cci_init_ffffff8009a2a298);
      break;
    }
    puVar13 = &DAT_ffffff8009a2a270;
    uVar15 = 0x52a;
    pcVar14 = s_msm_cci_init_ffffff8009a2a298;
    goto LAB_ffffff8008b90c1c;
  case 1:
    plVar16 = (long *)param_1[0x1d];
    if (*(char *)((long)plVar16 + 0x2a4) == '\0' || (int)plVar16[0x55] != 0) {
      printk(&DAT_ffffff8009a2a584,s_msm_cci_release_ffffff8009a2a5ae);
      iVar9 = -0x16;
    }
    else {
      cVar4 = *(char *)((long)plVar16 + 0x2a4) + -1;
      *(char *)((long)plVar16 + 0x2a4) = cVar4;
      if (cVar4 == '\0') {
        if (plVar16[0xb7] != 0) {
          flush_workqueue();
        }
        if (plVar16[0xb8] != 0) {
          flush_workqueue();
        }
        msm_camera_enable_irq(plVar16[0x52],0);
        msm_camera_clk_enable(*plVar16 + 0x10,plVar16[0x5a],plVar16[0x58],(int)plVar16[0x56],0);
        iVar9 = msm_camera_enable_vreg
                          (*plVar16 + 0x10,plVar16[0xb0],(int)plVar16[0xb6],0,0,plVar16 + 0xb1,0);
        if (iVar9 < 0) {
          printk(&DAT_ffffff8009a2a5be,s_msm_cci_release_ffffff8009a2a5ae,0x61f);
        }
        iVar9 = msm_camera_config_vreg
                          (*plVar16 + 0x10,plVar16[0xb0],(int)plVar16[0xb6],0,0,plVar16 + 0xb1,0);
        if (iVar9 < 0) {
          printk(&DAT_ffffff8009a2a5df,s_msm_cci_release_ffffff8009a2a5ae,0x624);
        }
        if (((char)plVar16[0xae] != '\0') &&
           (iVar9 = pinctrl_select_state(plVar16[0xaa],plVar16[0xac]), iVar9 != 0)) {
          printk(&DAT_ffffff8009a2a305,s_msm_cci_release_ffffff8009a2a5ae,0x62b);
        }
        *(undefined1 *)(plVar16 + 0xae) = 0;
        msm_camera_request_gpio_table(plVar16[0xa8],(char)plVar16[0xa9],0);
        plVar16[0x9b] = 0x400000004;
        *(undefined4 *)(plVar16 + 0x55) = 1;
        *(undefined8 *)((long)plVar16 + 0x574) = 0;
      }
      else {
        iVar9 = 0;
      }
    }
    iVar10 = cam_config_ahb_clk(0,0,2,0);
    if (iVar10 < 0) {
      printk(&DAT_ffffff8009a2a426,s_msm_cci_release_ffffff8009a2a5ae);
    }
    break;
  default:
    iVar9 = -0x203;
    break;
  case 4:
    plVar16 = (long *)param_1[0x1d];
    if ((param_2 != (int *)0x0) && (plVar16 != (long *)0x0)) {
      lVar19 = *(long *)(param_2 + 6);
      iVar9 = 0;
      plVar16[0xb9] = lVar19;
      *(byte *)(plVar16 + 0xba) = (byte)~(byte)((ulong)lVar19 >> 0x18) >> 7;
      break;
    }
    puVar13 = &DAT_ffffff8009a2a270;
    uVar15 = 0x514;
    pcVar14 = s_msm_cci_i2c_set_sync_prms_ffffff8009a2aad5;
    goto LAB_ffffff8008b90c1c;
  case 5:
    if ((param_1 != (long *)0x0) && (param_2 != (int *)0x0)) {
      lVar19 = *(long *)(param_2 + 2);
      if (lVar19 == 0) {
        iVar9 = 0x3f3;
        puVar13 = (undefined *)0xffffff8009a2a633;
      }
      else {
        if (param_1[0x1d] == 0) {
          puVar13 = &DAT_ffffff8009a2a64a;
          pcVar14 = s_msm_cci_i2c_read_bytes_ffffff8009a2a61c;
          iVar9 = 0x3f8;
          goto LAB_ffffff8008b90e78;
        }
        iVar9 = *(int *)(param_1[0x1d] + 0x2a8);
        if (iVar9 == 0) {
          if (*(uint *)(lVar19 + 0x10) < 2) {
            uVar26 = *(ushort *)(param_2 + 10);
            uVar27 = (uint)uVar26;
            if ((uVar27 - 1 >> 0xd & 7) == 0) {
              uVar5 = 0xc;
              if (uVar27 < 0xd) {
                uVar5 = uVar26;
              }
              *(ushort *)(param_2 + 10) = uVar5;
              uVar12 = *(uint *)(lVar19 + 0x10);
              while (uVar12 < 2) {
                lVar29 = param_1[0x1d];
                lVar19 = lVar29 + 0x318 + (ulong)uVar12 * 0xe0 + 0x70;
                mutex_lock(lVar19);
                iVar9 = msm_cci_set_clk_param(lVar29,param_2);
                if (iVar9 < 0) {
                  printk(&DAT_ffffff8009a2a6fc,s_msm_cci_i2c_read_ffffff8009a2a6eb,0x353,iVar9);
                  goto LAB_ffffff8008b919a8;
                }
                uVar28 = (ulong)uVar12;
                iVar9 = msm_cci_validate_queue
                                  (lVar29,*(int *)(lVar29 + uVar28 * 0x20 + 0x2e8) + -1,uVar28,1);
                if (iVar9 < 0) {
                  printk(&DAT_ffffff8009a2a72a,s_msm_cci_i2c_read_ffffff8009a2a6eb,0x361,iVar9);
LAB_ffffff8008b919a0:
                  mutex_unlock(lVar19);
                  goto LAB_ffffff8008b919a8;
                }
                lVar20 = *(long *)(param_2 + 2);
                uVar5 = *(ushort *)(lVar20 + 0x1c);
                if (uVar5 < 4) {
                  if (*(long *)(param_2 + 8) == 0) {
                    puVar13 = &DAT_ffffff8009a2a773;
                    uVar15 = 0x36d;
                    goto LAB_ffffff8008b91324;
                  }
                  if (lVar29 == 0) {
                    printk(&DAT_ffffff8009a2a847,s_msm_cci_write_i2c_queue_ffffff8009a2a857,0x10b);
LAB_ffffff8008b9199c:
                    iVar9 = -0x16;
                    goto LAB_ffffff8008b919a0;
                  }
                  uVar6 = *(ushort *)(lVar20 + 0x14);
                  uVar7 = *(ushort *)(lVar20 + 0x1e);
                  iVar9 = msm_cci_validate_queue(lVar29,1,uVar28,1);
                  if (iVar9 < 0) {
LAB_ffffff8008b918f8:
                    printk(&DAT_ffffff8009a2a847,s_msm_cci_write_i2c_queue_ffffff8009a2a857,0x112);
                    goto LAB_ffffff8008b919a0;
                  }
                  uVar30 = (ulong)(uVar12 << 9 | 0x100);
                  msm_camera_io_w_mb((uint)uVar5 << 0x10 | (uint)uVar6 << 4 | (uint)uVar7 << 0x12 |
                                     1,*(long *)(lVar29 + 0x298) + uVar30 + 0x310);
                  iVar9 = msm_cci_validate_queue(lVar29,1,uVar12,1);
                  if (iVar9 < 0) goto LAB_ffffff8008b918f8;
                  msm_camera_io_w_mb(6,*(long *)(lVar29 + 0x298) + uVar30 + 0x310);
                  uVar3 = param_2[7];
                  if (uVar3 < 5) {
                    uVar31 = uVar3 << 4 | 0xb;
                    if (uVar3 != 0) {
                      uVar22 = 0;
                      uVar23 = 0;
                      uVar25 = uVar3 << 3;
                      do {
                        uVar8 = uVar22 & 0x1f;
                        uVar23 = uVar23 + 1;
                        uVar22 = uVar22 + 8;
                        uVar31 = ((uint)param_2[6] >> (ulong)uVar8 & 0xff) << (ulong)(uVar25 & 0x1f)
                                 | uVar31;
                        uVar25 = uVar25 - 8;
                      } while (uVar23 != uVar3);
                    }
                    iVar9 = msm_cci_validate_queue(lVar29,1,uVar28,1);
                    if (-1 < iVar9) {
                      msm_camera_io_w_mb(uVar31,*(long *)(lVar29 + 0x298) + uVar30 + 0x310);
                      uVar5 = *(ushort *)(param_2 + 10);
                      iVar9 = msm_cci_validate_queue(lVar29,1,uVar12,1);
                      if (-1 < iVar9) {
                        msm_camera_io_w_mb((uint)uVar5 << 4 | 10,
                                           *(long *)(lVar29 + 0x298) + uVar30 + 0x310);
                        iVar9 = msm_cci_validate_queue(lVar29,1,uVar12,1);
                        if (-1 < iVar9) {
                          msm_camera_io_w_mb(7,*(long *)(lVar29 + 0x298) + uVar30 + 0x310);
                          uVar15 = msm_camera_io_r_mb(*(long *)(lVar29 + 0x298) +
                                                      (ulong)(uVar12 << 9) + 0x404);
                          msm_camera_io_w_mb(uVar15,*(long *)(lVar29 + 0x298) + (ulong)(uVar12 << 9)
                                                    + 0x400);
                          msm_camera_io_w_mb(1 << (ulong)((uVar12 & 0xf) << 1 | 1),
                                             *(long *)(lVar29 + 0x298) + 8);
                          iVar10 = wait_for_completion_timeout
                                             (lVar29 + 0x318 + uVar28 * 0xe0 + 0x30,0x32);
                          if (iVar10 < 1) {
                            iVar9 = -0x6e;
                            if (iVar10 != 0) {
                              iVar9 = iVar10;
                            }
                            printk(&DAT_ffffff8009a2a78d,s_msm_cci_i2c_read_ffffff8009a2a6eb,0x3b8,
                                   iVar9);
                            msm_cci_flush_queue(lVar29,uVar12);
                            goto LAB_ffffff8008b919a0;
                          }
                          iVar9 = msm_camera_io_r_mb(*(long *)(lVar29 + 0x298) +
                                                     (ulong)(uVar12 << 8) + 0x11c);
                          if (iVar9 != (*(ushort *)(param_2 + 10) >> 2) + 1) {
                            printk(&DAT_ffffff8009a2a7bb,s_msm_cci_i2c_read_ffffff8009a2a6eb,0x3c4,
                                   iVar9);
                            memset(*(undefined8 *)(param_2 + 8),0,(short)param_2[10]);
                            goto LAB_ffffff8008b9199c;
                          }
                          bVar1 = false;
                          uVar28 = 0;
                          do {
                            uVar11 = msm_camera_io_r_mb(*(long *)(lVar29 + 0x298) +
                                                        (ulong)(uVar12 << 8) + 0x118);
                            uVar5 = *(ushort *)(param_2 + 10);
                            iVar10 = (int)uVar28;
                            if (iVar10 < (int)(uint)uVar5) {
                              if (bVar1) {
                                *(char *)(*(long *)(param_2 + 8) + (long)iVar10) = (char)uVar11;
                                uVar28 = (ulong)(iVar10 + 1);
                                uVar5 = *(ushort *)(param_2 + 10);
                              }
                              else {
                                bVar1 = true;
                              }
                              iVar10 = (int)uVar28;
                              if (iVar10 < (int)(uint)uVar5) {
                                lVar20 = (long)iVar10;
                                *(char *)(*(long *)(param_2 + 8) + lVar20) =
                                     (char)((uint)uVar11 >> 8);
                                uVar28 = lVar20 + 1;
                                if ((int)uVar28 < (int)(uint)*(ushort *)(param_2 + 10)) {
                                  uVar30 = lVar20 + 2;
                                  *(char *)(*(long *)(param_2 + 8) + uVar28) =
                                       (char)((uint)uVar11 >> 0x10);
                                  if ((int)uVar30 < (int)(uint)*(ushort *)(param_2 + 10)) {
                                    uVar28 = (ulong)(iVar10 + 3);
                                    *(char *)(*(long *)(param_2 + 8) + uVar30) =
                                         (char)((uint)uVar11 >> 0x18);
                                  }
                                  else {
                                    uVar28 = uVar30 & 0xffffffff;
                                  }
                                }
                                else {
                                  uVar28 = uVar28 & 0xffffffff;
                                }
                              }
                            }
                            iVar9 = iVar9 + -1;
                          } while (0 < iVar9);
                          iVar9 = 0;
                          goto LAB_ffffff8008b91328;
                        }
                      }
                    }
                    goto LAB_ffffff8008b918f8;
                  }
                }
                else {
                  puVar13 = &DAT_ffffff8009a2a754;
                  uVar15 = 0x367;
LAB_ffffff8008b91324:
                  printk(puVar13,s_msm_cci_i2c_read_ffffff8009a2a6eb,uVar15);
                }
LAB_ffffff8008b91328:
                mutex_unlock(lVar19);
                if (uVar27 < 0xd) goto switchD_ffffff8008b909bc_caseD_9;
                uVar26 = uVar26 - 0xc;
                uVar27 = (uint)uVar26;
                uVar5 = 0xc;
                if (uVar27 < 0xd) {
                  uVar5 = uVar26;
                }
                *(ushort *)(param_2 + 10) = uVar5;
                param_2[6] = param_2[6] + 0xc;
                *(long *)(param_2 + 8) = *(long *)(param_2 + 8) + 0xc;
                uVar12 = *(uint *)(*(long *)(param_2 + 2) + 0x10);
              }
              printk(&DAT_ffffff8009a2a6cc,s_msm_cci_i2c_read_ffffff8009a2a6eb,0x349,uVar12);
              iVar9 = -0x16;
LAB_ffffff8008b919a8:
              printk(&DAT_ffffff8009a2a6b6,s_msm_cci_i2c_read_bytes_ffffff8009a2a61c,0x417,iVar9);
              break;
            }
            iVar9 = 0x40a;
            puVar13 = (undefined *)0xffffff8009a2a69c;
          }
          else {
            iVar9 = 0x403;
            puVar13 = &DAT_ffffff8009a2a67b;
          }
        }
        else {
          puVar13 = &DAT_ffffff8009a2a660;
        }
      }
      pcVar14 = s_msm_cci_i2c_read_bytes_ffffff8009a2a61c;
      goto LAB_ffffff8008b90e78;
    }
    puVar13 = &DAT_ffffff8009a2a601;
    uVar15 = 0x3ef;
    pcVar14 = s_msm_cci_i2c_read_bytes_ffffff8009a2a61c;
    plVar16 = param_1;
LAB_ffffff8008b90c1c:
    printk(puVar13,pcVar14,uVar15,plVar16,param_2);
LAB_ffffff8008b90e7c:
    iVar9 = -0x16;
    break;
  case 6:
  case 7:
  case 8:
  case 10:
  case 0xb:
    plVar16 = (long *)param_1[0x1d];
    if ((param_2 == (int *)0x0) || (plVar16 == (long *)0x0)) {
      puVar13 = &DAT_ffffff8009a2a270;
      uVar15 = 0x649;
      pcVar14 = s_msm_cci_write_ffffff8009a2a8ae;
      goto LAB_ffffff8008b90c1c;
    }
    iVar9 = (int)plVar16[0x55];
    if (iVar9 != 0) {
      puVar13 = &DAT_ffffff8009a2a660;
      pcVar14 = s_msm_cci_write_ffffff8009a2a8ae;
LAB_ffffff8008b90e78:
      printk(puVar13,pcVar14,iVar9);
      goto LAB_ffffff8008b90e7c;
    }
    uVar28 = (ulong)*(uint *)(*(long *)(param_2 + 2) + 0x10);
    if (1 < *(uint *)(*(long *)(param_2 + 2) + 0x10)) {
      puVar13 = &DAT_ffffff8009a2a67b;
      iVar9 = 0x656;
      pcVar14 = s_msm_cci_write_ffffff8009a2a8ae;
      goto LAB_ffffff8008b90e78;
    }
    iVar9 = -0x203;
    switch(param_2[4]) {
    case 6:
    case 7:
      plVar2 = plVar16 + uVar28 * 0x1c + 0x6d;
      iVar9 = mutex_trylock(plVar2);
      if (iVar9 == 0) {
        plVar16 = plVar16 + uVar28 * 0x1c + 0x71;
        iVar9 = mutex_trylock(plVar16);
        if (iVar9 == 0) {
          mutex_lock(plVar2);
          uVar15 = 0;
          plVar16 = plVar2;
        }
        else {
          uVar15 = 1;
        }
      }
      else {
        uVar15 = 0;
        plVar16 = plVar2;
      }
      uVar17 = 0;
      break;
    case 8:
      uVar15 = 0;
      uVar17 = 0;
      goto LAB_ffffff8008b90ed4;
    default:
      goto switchD_ffffff8008b909bc_caseD_9;
    case 10:
      uVar15 = 1;
      uVar17 = 1;
LAB_ffffff8008b90ed4:
      iVar9 = msm_cci_i2c_write_async(param_1,param_2,uVar15,uVar17);
      goto switchD_ffffff8008b909bc_caseD_9;
    case 0xb:
      plVar16 = plVar16 + uVar28 * 0x1c + 0x71;
      mutex_lock(plVar16);
      uVar15 = 1;
      uVar17 = 1;
    }
    iVar9 = msm_cci_i2c_write(param_1,param_2,uVar15,uVar17);
    mutex_unlock(plVar16);
    break;
  case 9:
    break;
  }
switchD_ffffff8008b909bc_caseD_9:
  *param_2 = iVar9;
  return iVar9;
}


// ===== msm_cci_set_clk_param @ ffffff8008b919c8

undefined8 msm_cci_set_clk_param(long param_1,long param_2)

{
  undefined2 *puVar1;
  long lVar2;
  uint uVar3;
  uint uVar4;
  ulong uVar5;
  long lVar6;
  
  uVar3 = *(uint *)(*(long *)(param_2 + 8) + 0xc);
  uVar5 = (ulong)uVar3;
  if (3 < uVar3) {
    printk(&DAT_ffffff8009a2a7e4,s_msm_cci_set_clk_param_ffffff8009a2a807,0x7a,uVar3);
    return 0xffffffea;
  }
  uVar4 = *(uint *)(*(long *)(param_2 + 8) + 0x10);
  lVar2 = param_1 + (ulong)uVar4 * 4;
  if (*(uint *)(lVar2 + 0x4d8) == uVar3) {
    return 0;
  }
  puVar1 = (undefined2 *)(param_1 + uVar5 * 0x18 + 0x4e0);
  if (uVar4 == 1) {
    lVar6 = param_1 + uVar5 * 0x18;
    msm_camera_io_w_mb(CONCAT22(*puVar1,*(undefined2 *)(lVar6 + 0x4e2)),
                       *(long *)(param_1 + 0x298) + 0x200);
    msm_camera_io_w_mb(CONCAT22(*(undefined2 *)(lVar6 + 0x4e4),*(undefined2 *)(lVar6 + 0x4e6)),
                       *(long *)(param_1 + 0x298) + 0x204);
    msm_camera_io_w_mb(CONCAT22(*(undefined2 *)(lVar6 + 0x4e8),*(undefined2 *)(lVar6 + 0x4ea)),
                       *(long *)(param_1 + 0x298) + 0x208);
    msm_camera_io_w_mb(*(undefined2 *)(lVar6 + 0x4ec),*(long *)(param_1 + 0x298) + 0x20c);
    uVar4 = (uint)*(byte *)(lVar6 + 0x4ef) << 4 | (uint)*(byte *)(lVar6 + 0x4ee) << 8 |
            (uint)*(byte *)(lVar6 + 0x4f0);
    lVar6 = *(long *)(param_1 + 0x298) + 0x210;
  }
  else {
    if (uVar4 != 0) goto LAB_ffffff8008b91b50;
    lVar6 = param_1 + uVar5 * 0x18;
    msm_camera_io_w_mb(CONCAT22(*puVar1,*(undefined2 *)(lVar6 + 0x4e2)),
                       *(long *)(param_1 + 0x298) + 0x100);
    msm_camera_io_w_mb(CONCAT22(*(undefined2 *)(lVar6 + 0x4e4),*(undefined2 *)(lVar6 + 0x4e6)),
                       *(long *)(param_1 + 0x298) + 0x104);
    msm_camera_io_w_mb(CONCAT22(*(undefined2 *)(lVar6 + 0x4e8),*(undefined2 *)(lVar6 + 0x4ea)),
                       *(long *)(param_1 + 0x298) + 0x108);
    msm_camera_io_w_mb(*(undefined2 *)(lVar6 + 0x4ec),*(long *)(param_1 + 0x298) + 0x10c);
    uVar4 = (uint)*(byte *)(lVar6 + 0x4ef) << 4 | (uint)*(byte *)(lVar6 + 0x4ee) << 8 |
            (uint)*(byte *)(lVar6 + 0x4f0);
    lVar6 = *(long *)(param_1 + 0x298) + 0x110;
  }
  msm_camera_io_w_mb(uVar4,lVar6);
LAB_ffffff8008b91b50:
  *(uint *)(lVar2 + 0x4d8) = uVar3;
  return 0;
}


