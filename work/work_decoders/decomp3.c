/////// ffffff80088b57e0 reset_camera2 body=ffffff80088b57e0-ffffff80088b57e0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void reset_camera2(void)

{
  undefined8 uVar1;
  
  if (0 < _camera2_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
    msleep(100);
    uVar1 = gpio_to_desc(_camera2_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,1);
    msleep(100);
  }
  return;
}


/////// ffffff8008b92ed8 msm_camera_cci_i2c_read body=ffffff8008b92ed8-ffffff8008b92ed8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint msm_camera_cci_i2c_read(long param_1,undefined4 param_2,ushort *param_3,int param_4)

{
  ushort uVar1;
  int iVar2;
  uint uVar3;
  long lVar4;
  code *pcVar5;
  uint auStack_78 [2];
  long *plStack_70;
  undefined4 uStack_68;
  undefined4 uStack_60;
  int iStack_5c;
  byte *pbStack_58;
  undefined2 uStack_50;
  byte bStack_48;
  undefined1 uStack_47;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  uVar3 = 0xfffffff2;
  if ((param_4 - 1U < 2) && (iVar2 = *(int *)(param_1 + 0x20), iVar2 - 1U < 3)) {
    plStack_70 = *(long **)(param_1 + 0x10);
    pbStack_58 = &bStack_48;
    uStack_50 = (undefined2)param_4;
    uStack_68 = 5;
    lVar4 = *plStack_70;
    uStack_60 = param_2;
    iStack_5c = iVar2;
    if (lVar4 == 0) {
      uVar3 = 0xffffffed;
    }
    else if ((**(long **)(lVar4 + 0xa8) == 0) ||
            (pcVar5 = *(code **)(**(long **)(lVar4 + 0xa8) + 0x30), pcVar5 == (code *)0x0)) {
      uVar3 = 0xfffffdfd;
    }
    else {
      uVar3 = (*pcVar5)(lVar4,0xc00856d7,auStack_78);
      if (-1 < (int)uVar3) {
        uVar1 = (ushort)bStack_48;
        if (param_4 != 1) {
          uVar1 = CONCAT11(bStack_48,uStack_47);
        }
        *param_3 = uVar1;
        uVar3 = auStack_78[0];
        goto LAB_ffffff8008b92fbc;
      }
    }
    printk(0xffffff8009a2ad14,0xffffff8009a2ad2b,0x2f,uVar3);
  }
LAB_ffffff8008b92fbc:
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar3;
}


/////// ffffff8008b93138 msm_camera_cci_i2c_write body=ffffff8008b93138-ffffff8008b93138

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint msm_camera_cci_i2c_write(long param_1,undefined2 param_2,undefined2 param_3,int param_4)

{
  int iVar1;
  uint uVar2;
  long lVar3;
  code *pcVar4;
  undefined2 uStack_60;
  undefined2 uStack_5e;
  undefined4 uStack_5c;
  uint auStack_58 [2];
  long *plStack_50;
  undefined4 uStack_48;
  undefined1 *puStack_40;
  undefined2 uStack_38;
  int iStack_34;
  int iStack_30;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  iVar1 = *(int *)(param_1 + 0x20);
  if ((iVar1 - 1U | param_4 - 1U) < 2) {
    plStack_50 = *(long **)(param_1 + 0x10);
    uStack_48 = 6;
    uStack_5c = 0;
    uStack_38 = 1;
    lVar3 = *plStack_50;
    uStack_60 = param_2;
    uStack_5e = param_3;
    iStack_34 = iVar1;
    iStack_30 = param_4;
    if (lVar3 == 0) {
      uVar2 = 0xffffffed;
      puStack_40 = (undefined1 *)&uStack_60;
    }
    else if ((**(long **)(lVar3 + 0xa8) == 0) ||
            (pcVar4 = *(code **)(**(long **)(lVar3 + 0xa8) + 0x30), pcVar4 == (code *)0x0)) {
      uVar2 = 0xfffffdfd;
      puStack_40 = (undefined1 *)&uStack_60;
    }
    else {
      puStack_40 = (undefined1 *)&uStack_60;
      uVar2 = (*pcVar4)(lVar3,0xc00856d7,auStack_58);
      if (-1 < (int)uVar2) {
        uVar2 = auStack_58[0];
        goto LAB_ffffff8008b93208;
      }
    }
    printk(0xffffff8009a2ad14,0xffffff8009a2ad43,0x86,uVar2);
  }
  else {
    uVar2 = 0xfffffff2;
  }
LAB_ffffff8008b93208:
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar2;
}


/////// ffffff8008b94428 msm_camera_qup_i2c_read body=ffffff8008b94428-ffffff8008b94428

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int msm_camera_qup_i2c_read(long param_1,uint param_2,ushort *param_3,uint param_4)

{
  uint uVar1;
  int iVar2;
  ushort *puVar3;
  ushort uVar4;
  ushort auStack_68 [4];
  ushort *puStack_60;
  ushort uStack_58;
  undefined2 uStack_56;
  undefined2 uStack_54;
  ushort *puStack_50;
  long lStack_48;
  
  iVar2 = -0xe;
  lStack_48 = ___stack_chk_guard;
  uVar1 = *(uint *)(param_1 + 0x20);
  if ((uVar1 <= ~param_4) && ((uVar1 - 1 | param_4 - 1) < 2)) {
    puVar3 = (ushort *)__kmalloc(uVar1 + param_4,0x14080c0);
    if (puVar3 == (ushort *)0x0) {
      iVar2 = -0xc;
    }
    else {
      iVar2 = *(int *)(param_1 + 0x20);
      if (iVar2 == 2) {
        *puVar3 = (ushort)(param_2 >> 8) & 0xff | (ushort)((param_2 & 0xff00ff) << 8);
      }
      else if (iVar2 == 1) {
        *(byte *)puVar3 = (byte)param_2;
      }
      auStack_68[2] = (ushort)iVar2;
      auStack_68[0] = *(ushort *)(*(long *)(param_1 + 8) + 2) >> 1;
      auStack_68[1] = 0;
      uStack_56 = 1;
      uStack_54 = (undefined2)param_4;
      puStack_60 = puVar3;
      uStack_58 = auStack_68[0];
      puStack_50 = puVar3;
      iVar2 = i2c_transfer(*(undefined8 *)(*(long *)(param_1 + 8) + 0x18),auStack_68,2);
      if (-1 < iVar2) {
        uVar4 = (ushort)(byte)*puVar3;
        if (param_4 != 1) {
          uVar4 = CONCAT11((byte)*puVar3,*(byte *)((long)puVar3 + 1));
        }
        *param_3 = uVar4;
      }
      kfree(puVar3);
    }
  }
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


/////// ffffff8008b946d0 msm_camera_qup_i2c_write body=ffffff8008b946d0-ffffff8008b946d0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 msm_camera_qup_i2c_write(long param_1,uint param_2,uint param_3,int param_4)

{
  undefined4 uVar1;
  ushort *puVar2;
  ulong uVar3;
  ushort auStack_58 [4];
  ushort *puStack_50;
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  if (1 < (*(int *)(param_1 + 0x20) - 1U | param_4 - 1U)) {
    uVar1 = 0xfffffff2;
    goto LAB_ffffff8008b947e8;
  }
  puVar2 = (ushort *)__kmalloc(*(int *)(param_1 + 0x20) + param_4,0x14080c0);
  if (puVar2 == (ushort *)0x0) {
    uVar1 = 0xfffffff4;
    goto LAB_ffffff8008b947e8;
  }
  if (*(int *)(param_1 + 0x20) == 2) {
    uVar3 = 2;
    *puVar2 = (ushort)(param_2 >> 8) & 0xff | (ushort)((param_2 & 0xff00ff) << 8);
joined_r0xffffff8008b9477c:
    if (param_4 != 2) goto LAB_ffffff8008b94780;
LAB_ffffff8008b947a0:
    *(ushort *)((long)puVar2 + uVar3) =
         (ushort)(param_3 >> 8) & 0xff | (ushort)((param_3 & 0xff00ff) << 8);
    uVar3 = (ulong)((int)uVar3 + 2);
  }
  else {
    if (*(int *)(param_1 + 0x20) != 1) {
      uVar3 = 0;
      goto joined_r0xffffff8008b9477c;
    }
    *(char *)puVar2 = (char)param_2;
    uVar3 = 1;
    if (param_4 == 2) {
      uVar3 = 1;
      goto LAB_ffffff8008b947a0;
    }
LAB_ffffff8008b94780:
    if (param_4 == 1) {
      *(char *)((long)puVar2 + uVar3) = (char)param_3;
      uVar3 = (ulong)((int)uVar3 + 1);
    }
  }
  auStack_58[1] = 0;
  auStack_58[2] = (ushort)uVar3;
  auStack_58[0] = *(ushort *)(*(long *)(param_1 + 8) + 2) >> 1;
  puStack_50 = puVar2;
  uVar1 = i2c_transfer(*(undefined8 *)(*(long *)(param_1 + 8) + 0x18),auStack_58,1);
  kfree(puVar2);
LAB_ffffff8008b947e8:
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar1;
}


/////// ffffff8008bacb98 msm_sensor_driver_probe body=ffffff8008bacb98-ffffff8008bacb98

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int msm_sensor_driver_probe(ulong param_1,undefined8 param_2,undefined8 param_3)

{
  undefined4 uVar1;
  uint uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  char cVar5;
  ushort uVar6;
  undefined2 uVar7;
  undefined2 uVar8;
  undefined8 *puVar9;
  bool bVar10;
  int iVar11;
  uint uVar12;
  int iVar13;
  long lVar14;
  long lVar15;
  undefined8 uVar16;
  undefined8 uVar17;
  ulong uVar18;
  ulong *puVar19;
  ulong uVar20;
  long lVar21;
  ulong uVar22;
  undefined2 *puVar23;
  ulong uVar24;
  ulong uVar25;
  ulong uVar26;
  ulong *puVar27;
  ulong *puVar28;
  long lVar29;
  int iVar30;
  ulong uVar31;
  long lVar32;
  undefined8 uStack_e0;
  ulong uStack_d8;
  ulong uStack_d0;
  ulong uStack_c8;
  ulong uStack_c0;
  ulong uStack_b8;
  ulong uStack_b0;
  ulong uStack_a8;
  ulong uStack_a0;
  ulong uStack_98;
  ulong uStack_90;
  ulong uStack_88;
  ulong uStack_80;
  ulong uStack_78;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  if (param_1 == 0) {
    printk(0xffffff8009a30017,0);
    iVar11 = -0x16;
    goto LAB_ffffff8008bad008;
  }
  lVar14 = kmem_cache_alloc_trace(uRamffffff8009add650,0x14080c0,0xac8);
  if (lVar14 == 0) {
    iVar11 = -0xc;
    goto LAB_ffffff8008bad008;
  }
  puVar9 = (undefined8 *)sp_el0;
  if (((uint)*puVar9 >> 0x16 & 1) != 0) {
    lVar15 = kmem_cache_alloc_trace(uRamffffff8009add648,0x14080c0,0x634);
    if (lVar15 == 0) {
      printk(0xffffff8009a30030,0);
LAB_ffffff8008bacff4:
      iVar11 = -0xc;
    }
    else {
      uVar24 = (long)(param_1 << 8) >> 8;
      if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
         (uVar18 = param_1, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
        uVar18 = param_1 & uVar24;
      }
      bVar10 = 0xfffffffffffff9cb < uVar18;
      uVar18 = uVar18 + 0x634;
      uVar31 = 0;
      if (!bVar10 || uVar18 == 0) {
        uVar31 = puVar9[8];
      }
      if (bVar10) {
        uVar18 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar18,~uVar31) || CARRY8(uVar18 + ~uVar31,(ulong)bVar10)) &&
          uVar18 != uVar31 + !bVar10) {
        lVar29 = 0x634;
      }
      else {
        if ((param_1 & uVar24 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
          param_1 = 0;
        }
        lVar29 = __arch_copy_from_user(lVar15,param_1,0x634);
        if (lVar29 == 0) {
          strlcpy(lVar14 + 0x40,lVar15 + 0x40,0x20);
          strlcpy(lVar14 + 0x20,lVar15 + 0x20,0x20);
          strlcpy(lVar14,lVar15,0x20);
          strlcpy(lVar14 + 0x60,lVar15 + 0x60,0x20);
          strlcpy(lVar14 + 0x80,lVar15 + 0x80,0x20);
          uVar4 = *(undefined4 *)(lVar15 + 0xac);
          uVar1 = *(undefined4 *)(lVar15 + 0xa0);
          uVar7 = *(undefined2 *)(lVar15 + 0xb0);
          *(undefined4 *)(lVar14 + 0xa8) = *(undefined4 *)(lVar15 + 0xa8);
          *(undefined4 *)(lVar14 + 0xac) = uVar4;
          *(undefined4 *)(lVar14 + 0xa0) = uVar1;
          uVar3 = *(undefined4 *)(lVar15 + 0xb2);
          uVar6 = *(ushort *)(lVar15 + 0xbc);
          *(undefined2 *)(lVar14 + 0xb0) = uVar7;
          uVar4 = *(undefined4 *)(lVar15 + 0xc0);
          uVar1 = *(undefined4 *)(lVar15 + 0xc4);
          uVar7 = *(undefined2 *)(lVar15 + 200);
          *(undefined4 *)(lVar14 + 0xb2) = uVar3;
          *(undefined4 *)(lVar14 + 0xc4) = uVar4;
          *(undefined4 *)(lVar14 + 200) = uVar1;
          *(undefined2 *)(lVar14 + 0xcc) = uVar7;
          *(ushort *)(lVar14 + 0xc0) = uVar6;
          if ((ushort)(uVar6 - 1) < 0x2000) {
            lVar29 = __kmalloc((ulong)uVar6 << 3,0x14080c0);
            if (lVar29 == 0) {
              kfree(lVar15);
              goto LAB_ffffff8008bacff4;
            }
            uVar25 = (ulong)*(ushort *)(lVar14 + 0xc0);
            uVar31 = (ulong)*(uint *)(lVar15 + 0xb8);
            uVar26 = uVar25 * 8;
            __check_object_size(lVar29,uVar26,0);
            bVar10 = CARRY8(uVar31,uVar26);
            uVar24 = uVar31 + uVar26;
            uVar18 = 0;
            if (!bVar10 || uVar24 == 0) {
              uVar18 = puVar9[8];
            }
            if (bVar10) {
              uVar24 = 0xffffffffffffffff;
            }
            uVar20 = uVar26;
            if (!CARRY8(uVar24,~uVar18) && !CARRY8(uVar24 + ~uVar18,(ulong)bVar10) ||
                uVar24 == uVar18 + !bVar10) {
              if ((uVar31 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
                uVar31 = 0;
              }
              uVar25 = __arch_copy_from_user(lVar29,uVar31,uVar26);
              uVar20 = uVar25;
            }
            if (uVar25 != 0) {
              memset(lVar29 + (uVar26 - uVar20),0);
              printk(0xffffff8009a300d9,0xffffff8009a300fe,0x39b);
              kfree(lVar29);
              goto LAB_ffffff8008bad660;
            }
            *(long *)(lVar14 + 0xb8) = lVar29;
          }
          else {
            *(undefined8 *)(lVar14 + 0xb8) = 0;
          }
          uVar16 = *(undefined8 *)(lVar15 + 0x620);
          uVar7 = *(undefined2 *)(lVar15 + 0xa4);
          uVar4 = *(undefined4 *)(lVar15 + 0x628);
          *(undefined2 *)(lVar14 + 0x5b8) = *(undefined2 *)(lVar15 + 0x370);
          uVar12 = *(uint *)(lVar15 + 0x614);
          *(undefined2 *)(lVar14 + 0xa4) = uVar7;
          *(undefined8 *)(lVar14 + 0xab4) = uVar16;
          cVar5 = *(char *)(lVar15 + 0x630);
          uVar7 = *(undefined2 *)(lVar15 + 0x618);
          *(undefined4 *)(lVar14 + 0xabc) = uVar4;
          uVar2 = *(uint *)(lVar15 + 0x36c);
          uVar4 = *(undefined4 *)(lVar15 + 0x62c);
          *(undefined2 *)(lVar14 + 0xaa8) = uVar7;
          *(ulong *)(lVar14 + 0xaa0) = (ulong)uVar12;
          *(ulong *)(lVar14 + 0x5b0) = (ulong)uVar2;
          *(undefined4 *)(lVar14 + 0xac0) = uVar4;
          *(bool *)(lVar14 + 0xac4) = cVar5 != '\0';
          kfree(lVar15);
          goto LAB_ffffff8008bacf3c;
        }
      }
      memset((lVar15 - lVar29) + 0x634,0);
      printk(0xffffff8009a3005a);
LAB_ffffff8008bad660:
      kfree(lVar15);
      iVar11 = -0xe;
    }
    goto LAB_ffffff8008bacff8;
  }
  if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
     (uVar24 = param_1, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
    uVar24 = param_1 & (long)(param_1 << 8) >> 8;
  }
  bVar10 = 0xfffffffffffff537 < uVar24;
  uVar24 = uVar24 + 0xac8;
  uVar18 = 0;
  if (!bVar10 || uVar24 == 0) {
    uVar18 = puVar9[8];
  }
  if (bVar10) {
    uVar24 = 0xffffffffffffffff;
  }
  if ((CARRY8(uVar24,~uVar18) || CARRY8(uVar24 + ~uVar18,(ulong)bVar10)) &&
      uVar24 != uVar18 + !bVar10) {
    lVar15 = 0xac8;
LAB_ffffff8008bad4c8:
    memset((lVar14 - lVar15) + 0xac8,0);
    printk(0xffffff8009a3005a);
    iVar11 = -0xe;
  }
  else {
    if ((param_1 & (long)(param_1 << 8) >> 8 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
      param_1 = 0;
    }
    lVar15 = __arch_copy_from_user(lVar14,param_1,0xac8);
    if (lVar15 != 0) goto LAB_ffffff8008bad4c8;
    if ((ushort)(*(ushort *)(lVar14 + 0xc0) - 1) < 0x2000) {
      lVar15 = __kmalloc((ulong)*(ushort *)(lVar14 + 0xc0) << 3,0x14080c0);
      if (lVar15 == 0) goto LAB_ffffff8008bacff4;
      uVar31 = (ulong)*(ushort *)(lVar14 + 0xc0);
      uVar18 = *(ulong *)(lVar14 + 0xb8);
      uVar25 = uVar31 * 8;
      __check_object_size(lVar15,uVar25,0);
      uVar24 = (long)(uVar18 << 8) >> 8;
      if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
         (uVar26 = uVar18, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
        uVar26 = uVar18 & uVar24;
      }
      bVar10 = CARRY8(uVar26,uVar25);
      uVar26 = uVar26 + uVar25;
      uVar20 = 0;
      if (!bVar10 || uVar26 == 0) {
        uVar20 = puVar9[8];
      }
      if (bVar10) {
        uVar26 = 0xffffffffffffffff;
      }
      uVar22 = uVar25;
      if (!CARRY8(uVar26,~uVar20) && !CARRY8(uVar26 + ~uVar20,(ulong)bVar10) ||
          uVar26 == uVar20 + !bVar10) {
        if ((uVar18 & uVar24 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
          uVar18 = 0;
        }
        uVar31 = __arch_copy_from_user(lVar15,uVar18,uVar25);
        uVar22 = uVar31;
      }
      if (uVar31 != 0) {
        memset(lVar15 + (uVar25 - uVar22),0);
        printk(0xffffff8009a300d9,0xffffff8009a300fe,0x3de);
        goto LAB_ffffff8008bad660;
      }
      *(long *)(lVar14 + 0xb8) = lVar15;
    }
    else {
      *(undefined8 *)(lVar14 + 0xb8) = 0;
    }
LAB_ffffff8008bacf3c:
    uVar24 = strlen(lVar14);
    if (uVar24 < 0x20) {
      uVar24 = strlen(lVar14 + 0x20);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar24 = strlen(lVar14 + 0x40);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar24 = strlen(lVar14 + 0x60);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar12 = *(uint *)(lVar14 + 0xa0);
      if (uVar12 < 0xc) {
        lVar15 = *(long *)(&g_sctrl + (ulong)uVar12 * 8);
        if (lVar15 == 0) {
          printk(0xffffff8009a301bc,0);
          iVar11 = -0x16;
        }
        else {
          uVar6 = *(ushort *)(lVar14 + 0xb2);
          if (uVar6 < 0x2000) {
            if (uVar6 == 0x3e1) {
              if ((lt9211_probe_times & 1) == 0) {
                init_sensor_lt9211(lVar15);
              }
              lt9211_probe_times = 1;
            }
            else if (uVar6 == 0x1603) {
              if ((lt8918_probe_times & 1) == 0) {
                init_sensor_lt8918(lVar15);
              }
              lt8918_probe_times = 1;
            }
          }
          else if (uVar6 == 0x9999) {
            if ((xs9922b_probe_times & 1) == 0) {
              init_sensor_xs9922b(lVar15);
            }
            xs9922b_probe_times = 1;
          }
          else if (uVar6 == 0x2000) {
            if ((pr2000_probe_times & 1) == 0) {
              init_sensor_pr2000(lVar15);
            }
            pr2000_probe_times = 1;
          }
          lVar29 = *(long *)(lVar15 + 0x18);
          if (*(int *)(lVar29 + 0x78) < 1) {
LAB_ffffff8008bad1a4:
            if (*(char *)(lVar15 + 0xbac) == '\x01') {
              printk(0xffffff8009a30208,*(undefined4 *)(lVar14 + 0xa0),
                     *(undefined2 *)(lVar14 + 0xb2),
                     *(undefined2 *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2),lVar14);
              if ((*(short *)(lVar14 + 0xb2) ==
                   *(short *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2)) &&
                 (iVar11 = strcmp(lVar14), iVar11 == 0)) {
                printk(0xffffff8009a3024a,*(undefined4 *)(lVar14 + 0xa0),lVar14,
                       *(undefined2 *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2));
                msm_sensor_fill_sensor_info(lVar15,param_2,param_3);
                iVar11 = 0;
              }
              else {
                printk(0xffffff8009a30280,*(undefined4 *)(lVar14 + 0xa0));
                iVar11 = 0;
              }
            }
            else {
              uVar6 = *(ushort *)(lVar14 + 0x5b8);
              uVar24 = (ulong)uVar6;
              if (uVar24 == 0) {
                if (*(short *)(lVar14 + 0xa4) != 0) {
                  uVar24 = 0;
                  goto LAB_ffffff8008bad2f0;
                }
                puVar23 = (undefined2 *)0x0;
                *(undefined1 *)(lVar15 + 0xbc8) = 1;
LAB_ffffff8008bad364:
                iVar11 = -0x16;
                **(long **)(lVar15 + 0x18) = lVar14;
                *(long *)(*(long *)(lVar15 + 0x18) + 8) = lVar14 + 0x20;
                *(long *)(*(long *)(lVar15 + 0x18) + 0x10) = lVar14 + 0x40;
                *(long *)(*(long *)(lVar15 + 0x18) + 0x18) = lVar14 + 0x60;
                *(long *)(*(long *)(lVar15 + 0x18) + 0x20) = lVar14 + 0x80;
                lVar29 = *(long *)(lVar15 + 3000);
                uStack_e0 = 0;
                if ((lVar29 != 0) && (*(long *)(*(long *)(lVar15 + 0x18) + 8) != 0)) {
                  uVar12 = strlen();
                  if (uVar12 < 0x20) {
                    lVar32 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                    *(undefined4 *)(lVar32 + 0x30) = 0xffffffff;
                    if (uVar12 == 0) {
LAB_ffffff8008bad724:
                      iVar11 = 0;
                    }
                    else {
                      lVar21 = of_get_property(lVar29,0xffffff8009a2b46c,&uStack_e0);
                      iVar11 = 0;
                      if (lVar21 != 0) {
                        iVar30 = (int)uStack_e0;
                        if ((int)uStack_e0 != 0) {
                          uStack_e0 = CONCAT44(uStack_e0._4_4_,(int)uStack_e0 >> 2);
                          if (iVar30 < 4) goto LAB_ffffff8008bad724;
                          iVar11 = 0;
                          iVar30 = 0;
                          do {
                            uStack_d8 = 0;
                            lVar21 = of_parse_phandle(lVar29,0xffffff8009a2b46c,iVar30);
                            if (lVar21 == 0) {
                              printk(0xffffff8009a30466);
                            }
                            else {
                              iVar11 = of_property_read_string(lVar21,0xffffff8009a2db62,&uStack_d8)
                              ;
                              if (iVar11 < 0) {
                                printk(0xffffff8009a3047e,0xffffff8009a304a5,0xe2,
                                       *(undefined8 *)(*(long *)(lVar15 + 0x18) + 8));
                                if ((int)uStack_e0 < 2) {
                                  bVar10 = true;
                                  goto LAB_ffffff8008bad5ec;
                                }
LAB_ffffff8008bad630:
                                iVar11 = -0x16;
                                break;
                              }
                              iVar13 = strcmp(uStack_d8,
                                              *(undefined8 *)(*(long *)(lVar15 + 0x18) + 8));
                              if (iVar13 == 0) {
                                bVar10 = false;
LAB_ffffff8008bad5ec:
                                iVar11 = of_property_read_variable_u32_array
                                                   (lVar21,0xffffff80099374c2,(long)&uStack_e0 + 4,1
                                                    ,0);
                                if (-1 < iVar11) {
                                  iVar11 = 0;
                                  *(undefined4 *)(lVar32 + 0x30) = uStack_e0._4_4_;
                                  break;
                                }
                                printk(0xffffff8009a304cd,0xffffff8009a304a5,uStack_e0._4_4_,iVar11)
                                ;
                                if (bVar10) goto LAB_ffffff8008bad630;
                              }
                            }
                            iVar30 = iVar30 + 1;
                          } while (iVar30 < (int)uStack_e0);
                        }
                      }
                    }
                  }
                  else {
                    iVar11 = -0x16;
                  }
                }
                if (iVar11 < 0) {
                  printk(0xffffff8009a2acb9,0xffffff8009a300fe,0x4bb);
                }
                else {
                  lVar29 = *(long *)(lVar15 + 3000);
                  uStack_d8 = uStack_d8 & 0xffffffff00000000;
                  if (((lVar29 == 0) || (*(long *)(*(long *)(lVar15 + 0x18) + 0x10) == 0)) ||
                     (uVar12 = strlen(), 0x1f < uVar12)) {
LAB_ffffff8008bad754:
                    uVar16 = 0x4c3;
                  }
                  else {
                    lVar32 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                    *(undefined4 *)(lVar32 + 0x2c) = 0xffffffff;
                    if ((uVar12 != 0) &&
                       (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b42d,0), lVar29 != 0)) {
                      iVar11 = of_property_read_variable_u32_array
                                         (lVar29,0xffffff80099374c2,&uStack_d8,1,0);
                      if (iVar11 < 0) {
                        printk(0xffffff8009a2acb9,0xffffff8009a304f4,0x125);
                        goto LAB_ffffff8008bad754;
                      }
                      *(undefined4 *)(lVar32 + 0x2c) = (undefined4)uStack_d8;
                    }
                    uStack_d8 = uStack_d8 & 0xffffffff00000000;
                    lVar29 = *(long *)(lVar15 + 3000);
                    if (lVar29 == 0) {
LAB_ffffff8008badbb0:
                      uVar16 = 0x4c8;
                    }
                    else {
                      lVar32 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                      *(undefined4 *)(lVar32 + 0x5c) = 0xffffffff;
                      lVar29 = of_parse_phandle(lVar29,0xffffff8009a3051e,0);
                      if (lVar29 != 0) {
                        iVar11 = of_property_read_variable_u32_array
                                           (lVar29,0xffffff80099374c2,&uStack_d8,1,0);
                        if (iVar11 < 0) {
                          printk(0xffffff8009a30530,0xffffff8009a3054e,0x14e);
                          goto LAB_ffffff8008badbb0;
                        }
                        *(undefined4 *)(lVar32 + 0x5c) = (undefined4)uStack_d8;
                      }
                      uStack_d8 = uStack_d8 & 0xffffffff00000000;
                      lVar29 = *(long *)(lVar15 + 3000);
                      if (((lVar29 == 0) || (*(long *)(*(long *)(lVar15 + 0x18) + 0x18) == 0)) ||
                         (uVar12 = strlen(), 0x1f < uVar12)) {
LAB_ffffff8008bad86c:
                        uVar16 = 0x4ce;
                      }
                      else {
                        lVar32 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                        *(undefined4 *)(lVar32 + 0x4c) = 0xffffffff;
                        if ((uVar12 != 0) &&
                           (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b45f,0), lVar29 != 0)) {
                          iVar11 = of_property_read_variable_u32_array
                                             (lVar29,0xffffff80099374c2,&uStack_d8,1,0);
                          if (iVar11 < 0) {
                            printk(0xffffff8009a2acb9,0xffffff8009a30579,0x1a6);
                            goto LAB_ffffff8008bad86c;
                          }
                          *(undefined4 *)(lVar32 + 0x4c) = (undefined4)uStack_d8;
                        }
                        uStack_d8 = uStack_d8 & 0xffffffff00000000;
                        lVar29 = *(long *)(lVar15 + 3000);
                        if ((lVar29 != 0) && (*(long *)(*(long *)(lVar15 + 0x18) + 0x20) != 0)) {
                          lVar32 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                          *(undefined4 *)(lVar32 + 0x34) = 0xffffffff;
                          uVar12 = strlen(*(undefined8 *)(*(long *)(lVar15 + 0x18) + 0x20));
                          if (uVar12 < 0x20) {
                            if ((uVar12 != 0) &&
                               (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b491,0), lVar29 != 0)
                               ) {
                              iVar11 = of_property_read_variable_u32_array
                                                 (lVar29,0xffffff80099374c2,&uStack_d8,1,0);
                              if (iVar11 < 0) {
                                printk(0xffffff8009a2acb9,0xffffff8009a3059e,0x178);
                                goto LAB_ffffff8008badc4c;
                              }
                              *(undefined4 *)(lVar32 + 0x34) = (undefined4)uStack_d8;
                            }
                            iVar11 = (**(code **)(*(long *)(lVar15 + 0xb80) + 0x18))();
                            if (iVar11 < 0) {
                              uVar16 = 0xffffff8009a3034e;
                              lVar15 = lVar14;
                              goto LAB_ffffff8008badb28;
                            }
                            printk(0xffffff8009a30363,lVar14);
                            iVar11 = _zxw_camera_config;
                            *(undefined1 *)(lVar15 + 0xbd0) = *(undefined1 *)(lVar14 + 0xac4);
                            if (iVar11 == 0) {
                              if (*(int *)(lVar15 + 0x10) == 1) {
                                iVar11 = msm_sensor_driver_create_v4l_subdev(lVar15);
                              }
                              else {
                                iVar11 = msm_sensor_driver_create_i2c_v4l_subdev(lVar15);
                              }
                              if (iVar11 < 0) {
                                printk(0xffffff8009a30378,iVar11);
                                (**(code **)(*(long *)(lVar15 + 0xb80) + 0x10))();
                                goto LAB_ffffff8008bad78c;
                              }
                            }
                            (**(code **)(*(long *)(lVar15 + 0xb80) + 0x10))(lVar15);
                            lVar29 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                            if (lVar29 != 0) {
                              if (*(int *)(lVar14 + 0xab8) != 0x101) {
                                *(int *)(lVar29 + 0xa8) = *(int *)(lVar14 + 0xab8);
                              }
                              if (*(uint *)(lVar14 + 0xabc) < 0x168) {
                                *(uint *)(lVar29 + 0xa0) = *(uint *)(lVar14 + 0xabc);
                                *(undefined1 *)(lVar29 + 0x9c) = 1;
                              }
                              if (*(int *)(lVar14 + 0xab4) != 4) {
                                *(int *)(lVar29 + 0xa4) = *(int *)(lVar14 + 0xab4);
                              }
                              lVar29 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                              if (*(int *)(lVar29 + 0xa8) == 0x101) {
                                *(undefined4 *)(lVar29 + 0xa8) = 0;
                              }
                              if (*(int *)(lVar29 + 0xa4) == 4) {
                                *(undefined4 *)(lVar29 + 0xa4) = 1;
                              }
                              if (0x167 < *(uint *)(lVar29 + 0xa0)) {
                                *(undefined4 *)(lVar29 + 0xa0) = 0;
                                *(undefined1 *)(lVar29 + 0x9c) = 1;
                              }
                              uVar12 = 0x2000001;
                              lVar29 = *(long *)(*(long *)(lVar15 + 0x18) + 0xa0);
                              if (*(int *)(lVar14 + 0xac0) != 1) {
                                uVar12 = 1;
                              }
                              *(ulong *)(lVar15 + 0xa38) =
                                   (ulong)(uint)(*(int *)(lVar15 + 0xbcc) << 0x1a) & 0x4000000 |
                                   (ulong)uVar12 | (ulong)(uint)(*(int *)(lVar29 + 0xa8) << 0x10) |
                                   (ulong)(((uint)((ulong)(*(uint *)(lVar29 + 0xa0) >> 1) *
                                                   0xb60b60b7 >> 0x20) & 0x1fffffe0) << 3);
                              *(long *)(*(long *)(lVar15 + 0x18) + 0x138) = lVar14;
                              msm_sensor_fill_sensor_info(lVar15,param_2,param_3);
                              iVar11 = 0;
                              *(undefined1 *)(lVar15 + 0xbac) = 1;
                              goto LAB_ffffff8008bad008;
                            }
                            uVar16 = 0xffffff8009a3039a;
                            lVar15 = lVar14;
                            goto LAB_ffffff8008badb10;
                          }
                        }
LAB_ffffff8008badc4c:
                        uVar16 = 0x4d4;
                      }
                    }
                  }
                  printk(0xffffff8009a2acb9,0xffffff8009a300fe,uVar16);
                  iVar11 = -0x16;
                }
LAB_ffffff8008bad78c:
                kfree(puVar23);
              }
              else {
                if (uVar6 - 1 < 0xc) {
                  lVar29 = *(long *)(lVar15 + 0x18);
                  uVar18 = uVar24 * 0x68;
                  puVar19 = (ulong *)__kmalloc(uVar18,0x14080c0);
                  if (puVar19 != (ulong *)0x0) {
                    if (((uint)*puVar9 >> 0x16 & 1) == 0) {
                      uVar31 = *(ulong *)(lVar14 + 0x5b0);
                      __check_object_size(puVar19,uVar18,0);
                      uVar24 = (long)(uVar31 << 8) >> 8;
                      if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
                         (uVar25 = uVar31, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
                        uVar25 = uVar31 & uVar24;
                      }
                      bVar10 = CARRY8(uVar25,uVar18);
                      uVar25 = uVar25 + uVar18;
                      uVar26 = 0;
                      if (!bVar10 || uVar25 == 0) {
                        uVar26 = puVar9[8];
                      }
                      if (bVar10) {
                        uVar25 = 0xffffffffffffffff;
                      }
                      uVar20 = uVar18;
                      if (!CARRY8(uVar25,~uVar26) && !CARRY8(uVar25 + ~uVar26,(ulong)bVar10) ||
                          uVar25 == uVar26 + !bVar10) {
                        if ((uVar31 & uVar24 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
                          uVar31 = 0;
                        }
                        uVar20 = __arch_copy_from_user(puVar19,uVar31);
                        if (uVar20 == 0) goto LAB_ffffff8008bad3dc;
                      }
LAB_ffffff8008bad2c8:
                      memset((long)puVar19 + (uVar18 - uVar20),0);
                      uVar16 = 0xffffff8009a3005a;
                    }
                    else {
                      iVar11 = msm_sensor_get_pw_settings_compat
                                         (puVar19,*(undefined8 *)(lVar14 + 0x5b0),(uint)uVar6);
                      if (-1 < iVar11) {
LAB_ffffff8008bad3dc:
                        *(ulong **)(lVar29 + 0xb8) = puVar19;
                        *(ushort *)(lVar29 + 0xc0) = uVar6;
                        uVar24 = (ulong)*(ushort *)(lVar14 + 0xaa8);
                        if ((*(ushort *)(lVar14 + 0xaa8) - 1 < 0xc) ||
                           (uVar24 = (ulong)*(ushort *)(lVar14 + 0x5b8),
                           *(ushort *)(lVar14 + 0x5b8) < 0xd)) {
                          uVar18 = uVar24 * 0x68;
                          puVar19 = (ulong *)__kmalloc(uVar18,0x14080c0);
                          if (puVar19 == (ulong *)0x0) goto LAB_ffffff8008bad300;
                          uVar31 = *(ulong *)(lVar14 + 0xaa0);
                          if (uVar31 == 0) {
                            uVar31 = *(ulong *)(lVar14 + 0x5b0);
                            printk(0xffffff8009a30445);
                            if (((uint)*puVar9 >> 0x16 & 1) == 0) {
                              __check_object_size(puVar19,uVar18,0);
                              uVar25 = (long)(uVar31 << 8) >> 8;
                              if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
                                 (uVar26 = uVar31, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
                                uVar26 = uVar31 & uVar25;
                              }
                              bVar10 = CARRY8(uVar26,uVar18);
                              uVar26 = uVar26 + uVar18;
                              uVar20 = 0;
                              if (!bVar10 || uVar26 == 0) {
                                uVar20 = puVar9[8];
                              }
                              if (bVar10) {
                                uVar26 = 0xffffffffffffffff;
                              }
                              uVar22 = uVar18;
                              if (!CARRY8(uVar26,~uVar20) && !CARRY8(uVar26 + ~uVar20,(ulong)bVar10)
                                  || uVar26 == uVar20 + !bVar10) {
                                if ((uVar31 & uVar25 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
                                  uVar31 = 0;
                                }
                                uVar22 = __arch_copy_from_user(puVar19,uVar31,uVar18);
                              }
                              if (uVar22 != 0) {
                                memset((long)puVar19 + (uVar18 - uVar22),0);
                                uVar16 = 0xffffff8009a3005a;
                                goto LAB_ffffff8008badb38;
                              }
                              iVar11 = 0;
                            }
                            else {
                              iVar11 = msm_sensor_get_pw_settings_compat(puVar19,uVar31,uVar24);
                              if (iVar11 < 0) {
                                uVar16 = 0xffffff8009a302a1;
LAB_ffffff8008badb38:
                                printk(uVar16);
                                goto LAB_ffffff8008badb3c;
                              }
                            }
                            if ((int)(uVar24 >> 1) != 0) {
                              uVar18 = 0;
                              lVar32 = uVar24 << 0x20;
                              puVar27 = puVar19;
                              do {
                                lVar32 = lVar32 + -0x100000000;
                                uStack_d8 = *puVar27;
                                uStack_d0 = puVar27[1];
                                uVar18 = uVar18 + 1;
                                uStack_b8 = puVar27[4];
                                uStack_b0 = puVar27[5];
                                uStack_c8 = puVar27[2];
                                uStack_c0 = puVar27[3];
                                uStack_90 = puVar27[9];
                                puVar28 = puVar19 + (lVar32 >> 0x20) * 0xd;
                                uStack_a8 = puVar27[6];
                                uStack_a0 = puVar27[7];
                                uStack_98 = puVar27[8];
                                uStack_78 = puVar27[0xc];
                                *puVar27 = *puVar28;
                                uVar25 = puVar28[2];
                                uStack_88 = puVar27[10];
                                uStack_80 = puVar27[0xb];
                                uVar31 = puVar28[3];
                                uVar26 = puVar28[4];
                                puVar27[1] = puVar28[1];
                                puVar27[2] = uVar25;
                                puVar27[3] = uVar31;
                                puVar27[4] = uVar26;
                                uVar25 = puVar28[8];
                                uVar31 = puVar28[5];
                                uVar26 = puVar28[6];
                                puVar27[7] = puVar28[7];
                                puVar27[8] = uVar25;
                                puVar27[5] = uVar31;
                                puVar27[6] = uVar26;
                                uVar25 = puVar28[0xc];
                                uVar31 = puVar28[9];
                                uVar26 = puVar28[10];
                                puVar27[0xb] = puVar28[0xb];
                                puVar27[0xc] = uVar25;
                                puVar27[9] = uVar31;
                                puVar27[10] = uVar26;
                                puVar27 = puVar27 + 0xd;
                                puVar28[10] = uStack_88;
                                puVar28[0xb] = uStack_80;
                                puVar28[6] = uStack_a8;
                                puVar28[7] = uStack_a0;
                                puVar28[0xc] = uStack_78;
                                puVar28[8] = uStack_98;
                                puVar28[9] = uStack_90;
                                puVar28[2] = uStack_c8;
                                puVar28[3] = uStack_c0;
                                puVar28[4] = uStack_b8;
                                puVar28[5] = uStack_b0;
                                *puVar28 = uStack_d8;
                                puVar28[1] = uStack_d0;
                              } while (uVar18 != uVar24 >> 1);
                              goto joined_r0xffffff8008bad9c8;
                            }
                          }
                          else if (((uint)*puVar9 >> 0x16 & 1) == 0) {
                            __check_object_size(puVar19,uVar18,0);
                            uVar25 = (long)(uVar31 << 8) >> 8;
                            if (((*(byte *)((long)puVar9 + 0x6e) >> 5 & 1) != 0) ||
                               (uVar26 = uVar31, ((uint)*puVar9 >> 0x18 & 1) != 0)) {
                              uVar26 = uVar31 & uVar25;
                            }
                            bVar10 = CARRY8(uVar26,uVar18);
                            uVar26 = uVar26 + uVar18;
                            uVar22 = 0;
                            if (!bVar10 || uVar26 == 0) {
                              uVar22 = puVar9[8];
                            }
                            if (bVar10) {
                              uVar26 = 0xffffffffffffffff;
                            }
                            uVar20 = uVar18;
                            if (!CARRY8(uVar26,~uVar22) && !CARRY8(uVar26 + ~uVar22,(ulong)bVar10)
                                || uVar26 == uVar22 + !bVar10) {
                              if ((uVar31 & uVar25 & (puVar9[8] ^ 0xffffffffffffffff)) != 0) {
                                uVar31 = 0;
                              }
                              uVar20 = __arch_copy_from_user(puVar19,uVar31,uVar18);
                            }
                            if (uVar20 != 0) goto LAB_ffffff8008bad2c8;
                            iVar11 = 0;
                          }
                          else {
                            iVar11 = msm_sensor_get_pw_settings_compat(puVar19,uVar31,uVar24);
joined_r0xffffff8008bad9c8:
                            if (iVar11 < 0) goto LAB_ffffff8008badb3c;
                          }
                          uVar16 = uRamffffff8009add628;
                          *(ulong **)(lVar29 + 200) = puVar19;
                          *(short *)(lVar29 + 0xd0) = (short)uVar24;
                          puVar23 = (undefined2 *)kmem_cache_alloc_trace(uVar16,0x14080c0,0x10);
                          if (puVar23 == (undefined2 *)0x0) goto LAB_ffffff8008bacff8;
                          *(undefined2 **)(*(long *)(lVar15 + 0x18) + 0x80) = puVar23;
                          uVar7 = *(undefined2 *)(lVar14 + 0xa4);
                          uVar8 = *(undefined2 *)(lVar14 + 0xb0);
                          uVar4 = *(undefined4 *)(lVar14 + 0xb2);
                          *(long *)(puVar23 + 4) = lVar14 + 0xb8;
                          *puVar23 = uVar7;
                          puVar23[1] = uVar8;
                          *(undefined4 *)(puVar23 + 2) = uVar4;
                          if (*(long *)(lVar15 + 0xb60) != 0) {
                            *(undefined4 *)(*(long *)(lVar15 + 0xb60) + 0x20) =
                                 *(undefined4 *)(lVar14 + 0xac);
                            lVar29 = *(long *)(lVar15 + 0xb60);
                            if (*(long *)(lVar29 + 8) != 0) {
                              *(undefined2 *)(*(long *)(lVar29 + 8) + 2) = *puVar23;
                              lVar29 = *(long *)(lVar15 + 0xb60);
                            }
                            lVar29 = *(long *)(lVar29 + 0x10);
                            if (lVar29 != 0) {
                              *(undefined4 *)(lVar29 + 0x10) = *(undefined4 *)(lVar15 + 0xb58);
                              uVar6 = *(ushort *)(lVar14 + 0xa4);
                              *(undefined4 *)(lVar29 + 0x1c) = 3;
                              *(ushort *)(lVar29 + 0x14) = uVar6 >> 1;
                              *(undefined4 *)(lVar29 + 0xc) = *(undefined4 *)(lVar14 + 0xa8);
                              lVar29 = *(long *)(lVar15 + 0x18);
                              iVar11 = msm_camera_fill_vreg_params
                                                 (*(undefined8 *)(lVar29 + 0xe0),
                                                  *(undefined4 *)(lVar29 + 0xe8),
                                                  *(undefined8 *)(lVar29 + 0xb8),
                                                  *(undefined2 *)(lVar29 + 0xc0));
                              if (iVar11 < 0) {
                                uVar16 = 0xffffff8009a302e3;
                              }
                              else {
                                lVar29 = *(long *)(lVar15 + 0x18);
                                iVar11 = msm_camera_fill_vreg_params
                                                   (*(undefined8 *)(lVar29 + 0xe0),
                                                    *(undefined4 *)(lVar29 + 0xe8),
                                                    *(undefined8 *)(lVar29 + 200),
                                                    *(undefined2 *)(lVar29 + 0xd0));
                                if (-1 < iVar11) goto LAB_ffffff8008bad364;
                                uVar16 = 0xffffff8009a30318;
                              }
                              printk(uVar16,iVar11);
                              goto LAB_ffffff8008bad78c;
                            }
                            lVar15 = 0;
                            uVar16 = 0xffffff8009a302ca;
LAB_ffffff8008badb28:
                            printk(uVar16,lVar15);
                            goto LAB_ffffff8008bad78c;
                          }
                          lVar15 = 0;
                          uVar16 = 0xffffff8009a302aa;
LAB_ffffff8008badb10:
                          printk(uVar16,lVar15);
                          iVar11 = -0x16;
                          goto LAB_ffffff8008bad78c;
                        }
                        uVar16 = 0xffffff8009a30426;
                        goto LAB_ffffff8008bad2fc;
                      }
LAB_ffffff8008badb3c:
                      uVar16 = 0xffffff8009a302a1;
                    }
                    printk(uVar16);
                    kfree(puVar19);
                  }
                }
                else {
LAB_ffffff8008bad2f0:
                  uVar16 = 0xffffff8009a303df;
LAB_ffffff8008bad2fc:
                  printk(uVar16,uVar24);
                }
LAB_ffffff8008bad300:
                printk(0xffffff8009a302a1);
                printk(0xffffff8009a302a1);
                iVar11 = -0x16;
              }
            }
          }
          else {
            lVar32 = 0;
            do {
              iVar11 = strcmp(*(undefined8 *)(lVar29 + 0x28 + lVar32 * 8),lVar14);
              if (iVar11 == 0) goto LAB_ffffff8008bad1a4;
              lVar32 = lVar32 + 1;
            } while (lVar32 < *(int *)(lVar29 + 0x78));
            printk(0xffffff8009a301e2,0xffffff8009a300fe,lVar14);
            iVar11 = 0;
          }
        }
      }
      else {
        printk(0xffffff8009a30196,uVar12,0xc);
        iVar11 = -0x16;
      }
    }
    else {
LAB_ffffff8008bacf88:
      printk(0xffffff8009a30116);
      uVar16 = strlen(lVar14);
      uVar17 = strlen(lVar14 + 0x20);
      printk(0xffffff8009a3013b,uVar16,uVar17);
      uVar16 = strlen(lVar14 + 0x40);
      uVar17 = strlen(lVar14 + 0x60);
      printk(0xffffff8009a30169,uVar16,uVar17);
      iVar11 = -0x16;
    }
  }
LAB_ffffff8008bacff8:
  kfree(*(undefined8 *)(lVar14 + 0xb8));
  kfree(lVar14);
LAB_ffffff8008bad008:
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar11;
}


/////// ffffff8008bae618 msm_sensor_driver_parse body=ffffff8008bae618-ffffff8008bae618

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int msm_sensor_driver_parse(long param_1)

{
  long *plVar1;
  int iVar2;
  uint uVar3;
  long lVar4;
  undefined8 uVar5;
  ulong uVar6;
  long lVar7;
  uint uStack_5c;
  long lStack_58;
  
  lStack_58 = ___stack_chk_guard;
  lVar4 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x28);
  *(long *)(param_1 + 0xb60) = lVar4;
  if (lVar4 == 0) {
    iVar2 = -0xc;
    goto LAB_ffffff8008bae758;
  }
  lVar4 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x20);
  *(long *)(param_1 + 8) = lVar4;
  if (lVar4 == 0) {
    iVar2 = -0xc;
  }
  else {
    uVar5 = *(undefined8 *)(param_1 + 3000);
    lVar4 = kmem_cache_alloc_trace(uRamffffff8009add638,0x14080c0,0x140);
    *(long *)(param_1 + 0x18) = lVar4;
    if (lVar4 == 0) {
      iVar2 = -0xc;
LAB_ffffff8008bae738:
      printk(0xffffff8009a30680,iVar2);
    }
    else {
      iVar2 = of_property_read_variable_u32_array(uVar5,0xffffff80099374c2,&uStack_5c,1,0);
      if (iVar2 < 0) {
        printk(0xffffff8009a30722,iVar2);
LAB_ffffff8008bae730:
        kfree(lVar4);
        goto LAB_ffffff8008bae738;
      }
      if (3 < uStack_5c) {
        uVar5 = 0xffffff8009a3073d;
LAB_ffffff8008bae728:
        printk(uVar5);
        iVar2 = -0x16;
        goto LAB_ffffff8008bae730;
      }
      *(uint *)(param_1 + 0xbb0) = uStack_5c;
      if (*(long *)(&g_sctrl + (ulong)uStack_5c * 8) != 0) {
        uVar5 = 0xffffff8009a30755;
        goto LAB_ffffff8008bae728;
      }
      uVar3 = of_property_read_string_helper(uVar5,0xffffff8009a30783,0,0,0);
      uVar3 = uVar3 & ((int)uVar3 >> 0x1f ^ 0xffffffffU);
      if (9 < (int)uVar3) {
        uVar3 = 10;
      }
      *(uint *)(lVar4 + 0x78) = uVar3;
      if (uVar3 != 0) {
        uVar6 = 0;
        lVar7 = lVar4 + 0x28;
        do {
          iVar2 = of_property_read_string_helper
                            (uVar5,0xffffff8009a30783,lVar7,1,uVar6 & 0xffffffff);
          if (iVar2 < 0) {
            *(undefined4 *)(lVar4 + 0x78) = 0;
            break;
          }
          uVar6 = uVar6 + 1;
          lVar7 = lVar7 + 8;
        } while ((long)uVar6 < (long)*(int *)(lVar4 + 0x78));
      }
      plVar1 = (long *)(lVar4 + 0xa0);
      iVar2 = msm_sensor_get_sub_module_index(uVar5,plVar1);
      if (iVar2 < 0) {
        printk(0xffffff8009a302a1);
        goto LAB_ffffff8008bae730;
      }
      iVar2 = msm_camera_get_dt_vreg_data(uVar5,(undefined8 *)(lVar4 + 0xe0),lVar4 + 0xe8);
      if (iVar2 < 0) {
        printk(0xffffff8009a307a0,iVar2);
LAB_ffffff8008bae910:
        kfree(*plVar1);
        goto LAB_ffffff8008bae730;
      }
      iVar2 = msm_sensor_driver_get_gpio_data(lVar4 + 0xd8,uVar5);
      if (iVar2 < 0) {
        printk(0xffffff8009a307cc,iVar2);
        kfree(*(undefined8 *)(lVar4 + 0xe0));
        goto LAB_ffffff8008bae910;
      }
      iVar2 = of_property_read_variable_u32_array
                        (uVar5,0xffffff8009a307fc,(undefined4 *)(param_1 + 0xbcc),1,0);
      if (iVar2 < 0) {
        *(undefined4 *)(param_1 + 0xbcc) = 0;
      }
      iVar2 = of_property_read_variable_u32_array
                        (uVar5,0xffffff8009a2cf44,(undefined4 *)(param_1 + 0xb58),1,0);
      if (iVar2 < 0) {
        *(undefined4 *)(param_1 + 0xb58) = 0;
      }
      iVar2 = of_property_read_variable_u32_array(uVar5,0xffffff8009a30808,*plVar1 + 0xa0,1,0);
      if (iVar2 < 0) {
        *(undefined1 *)(*plVar1 + 0x9c) = 0;
        *(undefined4 *)(*plVar1 + 0xa0) = 0;
      }
      else {
        *(undefined1 *)(*plVar1 + 0x9c) = 1;
      }
      iVar2 = of_property_read_variable_u32_array(uVar5,0xffffff8009a30819,*plVar1 + 0xa8,1,0);
      if (iVar2 < 0) {
        *(undefined4 *)(*plVar1 + 0xa8) = 0x101;
      }
      iVar2 = of_property_read_variable_u32_array(uVar5,0xffffff8009a3082e,*plVar1 + 0xa4,1,0);
      if (iVar2 < 0) {
        *(undefined4 *)(*plVar1 + 0xa4) = 4;
      }
      of_property_read_string(uVar5,0xffffff8009a3083f,lVar4 + 0xa8);
      lVar4 = of_find_property(uVar5,0xffffff8009a30850,0);
      *(uint *)(param_1 + 0xbc4) = (uint)(lVar4 != 0);
      __mutex_init(*(undefined8 *)(param_1 + 8),0xffffff8009a30690,&msm_sensor_driver_parse___key);
      *(undefined1 *)(param_1 + 0xb70) = 1;
      *(undefined **)(param_1 + 0xb68) = &msm_sensor_driver_subdev_info;
      iVar2 = msm_sensor_init_default_params(param_1);
      if (-1 < iVar2) {
        if (_zxw_camera_config == 1) {
          printk(0xffffff8009a29aa8,0xffffff8009a306d8,0x5f0);
          __mutex_init(param_1 + 0xbd8,0xffffff8009a306f0,&msm_sensor_driver_parse___key_54);
          __init_waitqueue_head
                    (param_1 + 0xd50,0xffffff8009a30707,&msm_sensor_driver_parse___key_56);
        }
        *(long *)(&g_sctrl + (ulong)*(uint *)(param_1 + 0xbb0) * 8) = param_1;
        goto LAB_ffffff8008bae758;
      }
      printk(0xffffff8009a306a9,iVar2);
      kfree(*(undefined8 *)(*(long *)(*(long *)(param_1 + 0x18) + 0xd8) + 0x50));
      kfree(*(undefined8 *)(*(long *)(*(long *)(param_1 + 0x18) + 0xd8) + 0x20));
      kfree(*(undefined8 *)(*(long *)(param_1 + 0x18) + 0xd8));
      kfree(*(undefined8 *)(*(long *)(param_1 + 0x18) + 0xe0));
      kfree(*(undefined8 *)(param_1 + 0x18));
    }
    kfree(*(undefined8 *)(param_1 + 8));
  }
  kfree(*(undefined8 *)(param_1 + 0xb60));
LAB_ffffff8008bae758:
  if (___stack_chk_guard != lStack_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


/////// ffffff8008baee28 msm_sensor_power_up body=ffffff8008baee28-ffffff8008baee28

int msm_sensor_power_up(long param_1)

{
  long *plVar1;
  int iVar2;
  long *plVar3;
  long *plVar4;
  code *pcVar5;
  ulong uVar6;
  long lVar7;
  
  if (param_1 == 0) {
    printk(0xffffff8009a30a51,0xffffff8009a30a66,0xa3,0);
    return -0x16;
  }
  if (*(char *)(param_1 + 0xbc8) != '\0') {
    return 0;
  }
  plVar3 = *(long **)(param_1 + 0x18);
  lVar7 = *(long *)(param_1 + 0xb60);
  plVar1 = plVar3 + 0x16;
  if ((((plVar1 == (long *)0x0) || (lVar7 == 0)) || (plVar3[0x10] == 0)) || (*plVar3 == 0)) {
    printk(0xffffff8009a30a7a,0xffffff8009a30a66,0xb3,plVar1,lVar7);
    return -0x16;
  }
  if ((*(int *)(param_1 + 0xbc4) != 0) && ((ulong)*(ushort *)(plVar3 + 0x18) != 0)) {
    uVar6 = 0;
    plVar4 = (long *)(plVar3[0x17] + 8);
    do {
      if (((int)plVar4[-1] == 0) && (*(short *)((long)plVar4 + -4) == 0)) {
        if (*plVar4 == 24000000) {
          *plVar4 = 0x16c6140;
        }
        break;
      }
      uVar6 = uVar6 + 1;
      plVar4 = plVar4 + 0xd;
    } while (uVar6 != *(ushort *)(plVar3 + 0x18));
  }
  if (*(int *)(param_1 + 0xbcc) != 0) {
    iVar2 = msm_camera_tz_i2c_power_up(lVar7);
    if (iVar2 < 0) {
      return iVar2;
    }
    **(undefined8 **)(param_1 + 0xb60) = &msm_sensor_secure_func_tbl;
  }
  iVar2 = msm_camera_power_up(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
  if (-1 < iVar2) {
    pcVar5 = *(code **)(*(long *)(param_1 + 0xb80) + 0x20);
    if (pcVar5 == (code *)0x0) {
      iVar2 = msm_sensor_match_id(param_1);
    }
    else {
      iVar2 = (*pcVar5)(param_1);
    }
    if (-1 < iVar2) {
      return iVar2;
    }
    printk(0xffffff8009a30c72,0xffffff8009a30c91,0x666,iVar2);
    msm_camera_power_down(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
    msleep(0x14);
    if (*(int *)(param_1 + 0xbcc) != 0) {
      iVar2 = msm_camera_tz_i2c_power_up(lVar7);
      if (iVar2 < 0) {
        return iVar2;
      }
      **(undefined8 **)(param_1 + 0xb60) = &msm_sensor_secure_func_tbl;
    }
    iVar2 = msm_camera_power_up(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
    if (-1 < iVar2) {
      pcVar5 = *(code **)(*(long *)(param_1 + 0xb80) + 0x20);
      if (pcVar5 == (code *)0x0) {
        iVar2 = msm_sensor_match_id(param_1);
      }
      else {
        iVar2 = (*pcVar5)(param_1);
      }
      if (-1 < iVar2) {
        return iVar2;
      }
      printk(0xffffff8009a30c72,0xffffff8009a30c91,0x666,iVar2);
      msm_camera_power_down(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
      msleep(0x14);
      if (*(int *)(param_1 + 0xbcc) != 0) {
        iVar2 = msm_camera_tz_i2c_power_up(lVar7);
        if (iVar2 < 0) {
          return iVar2;
        }
        **(undefined8 **)(param_1 + 0xb60) = &msm_sensor_secure_func_tbl;
      }
      iVar2 = msm_camera_power_up(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
      if (-1 < iVar2) {
        pcVar5 = *(code **)(*(long *)(param_1 + 0xb80) + 0x20);
        if (pcVar5 == (code *)0x0) {
          iVar2 = msm_sensor_match_id(param_1);
        }
        else {
          iVar2 = (*pcVar5)(param_1);
        }
        if (iVar2 < 0) {
          printk(0xffffff8009a30c72,0xffffff8009a30c91,0x666,iVar2);
          msm_camera_power_down(plVar1,*(undefined4 *)(param_1 + 0x10),lVar7);
          msleep(0x14);
          return iVar2;
        }
        return iVar2;
      }
    }
  }
  return iVar2;
}


/////// ffffff8008baf160 Get_zhong body=ffffff8008baf160-ffffff8008baf160

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 Get_zhong(void)

{
  return _ais_camera_i2c_client;
}


/////// ffffff8008baf170 msm_sensor_match_id body=ffffff8008baf170-ffffff8008baf170

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int msm_sensor_match_id(long param_1)

{
  uint uVar1;
  ushort uVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  uint uVar6;
  long lVar7;
  long lVar8;
  undefined8 *puVar9;
  ushort auStack_5c [2];
  long lStack_58;
  
  lStack_58 = ___stack_chk_guard;
  auStack_5c[0] = 0;
  if (param_1 == 0) {
    printk(0xffffff8009a30a51,0xffffff8009a30a9b,0x11d,0);
    iVar4 = -0x16;
  }
  else {
    puVar9 = *(undefined8 **)(param_1 + 0xb60);
    lVar8 = (*(long **)(param_1 + 0x18))[0x10];
    lVar7 = **(long **)(param_1 + 0x18);
    if ((puVar9 == (undefined8 *)0x0) || (lVar8 == 0 || lVar7 == 0)) {
      printk(0xffffff8009a30aaf,0xffffff8009a30a9b,0x127,puVar9,lVar8,lVar7);
      iVar4 = -0x16;
    }
    else {
      iVar4 = strcmp(0xffffff8009a30acc,lVar7);
      if (((iVar4 == 0) || (iVar4 = strcmp(0xffffff8009a30ad5,lVar7), iVar4 == 0)) ||
         (iVar4 = strcmp(0xffffff8009a30ade,lVar7), iVar4 == 0)) {
        iVar4 = 0;
        if (xs9922b0_match == '\0') {
          iVar4 = -0x16;
        }
      }
      else if ((((pr2000_match == '\x01') && (iVar4 = strcmp(0xffffff8009a30ae7,lVar7), iVar4 == 0))
               || ((_lt8918_match != 0 && (iVar4 = strcmp(0xffffff8009a31b68,lVar7), iVar4 == 0))))
              || ((lt9211_match == '\x01' && (iVar4 = strcmp(0xffffff8009a30aee,lVar7), iVar4 == 0))
                 )) {
        iVar4 = 0;
      }
      else {
        if (((*(long *)(lVar8 + 8) != 0) && (*(short *)(*(long *)(lVar8 + 8) + 8) != 0)) &&
           (iVar4 = (**(code **)(**(long **)(param_1 + 0xb60) + 0x20))(), iVar4 < 0)) {
          printk(0xffffff8009a30af5);
        }
        printk(0xffffff8009a30b1a,lVar7,*(undefined2 *)(lVar8 + 4),*(undefined2 *)(lVar8 + 2));
        iVar4 = strcmp(0xffffff8009a31b68,lVar7);
        if (iVar4 == 0) {
          iVar4 = (**(code **)(**(long **)(param_1 + 0xb60) + 0x20))
                            (*(long **)(param_1 + 0xb60),&lt8918_probe_setting);
          if (iVar4 < 0) {
            printk(0xffffff8009a30af5);
          }
          printk(0xffffff8009a30b3e,iVar4);
        }
        _ais_camera_i2c_client = puVar9;
        iVar4 = strcmp(0xffffff8009a30aee,lVar7);
        if (iVar4 == 0) {
          printk(0xffffff8009a30b67);
          iVar4 = 0;
        }
        else {
          iVar4 = (**(code **)*puVar9)(puVar9,*(undefined2 *)(lVar8 + 2),auStack_5c,2);
          if (iVar4 < 0) {
            printk(0xffffff8009a30b76,0xffffff8009a30a9b,lVar7);
            goto LAB_ffffff8008baf424;
          }
          printk(0xffffff8009a30b90,0xffffff8009a30a9b,auStack_5c[0],*(undefined2 *)(lVar8 + 4));
          uVar2 = *(ushort *)(*(long *)(*(long *)(param_1 + 0x18) + 0x80) + 6);
          uVar6 = (uint)uVar2;
          if (uVar6 == 0) {
            uVar6 = ~(uint)uVar2;
          }
          uVar1 = uVar6 & auStack_5c[0];
          uVar6 = (uVar6 & -uVar6) - 1;
          uVar3 = uVar6 & 0xffff;
          while (uVar3 != 0) {
            uVar1 = uVar1 >> 1;
            uVar6 = (int)(uVar6 << 0x10) >> 0x11;
            uVar3 = uVar6;
          }
          if (uVar1 != *(ushort *)(lVar8 + 4)) {
            printk(0xffffff8009a30bb7,0xffffff8009a30a9b);
            iVar4 = -0x13;
            goto LAB_ffffff8008baf424;
          }
        }
        iVar5 = strcmp(0xffffff8009a30bda,lVar7);
        if (iVar5 == 0) {
          xs9922b0_match = '\x01';
        }
        iVar5 = strcmp(0xffffff8009a31b68,lVar7);
        if (iVar5 == 0) {
          _lt8918_match = 1;
        }
        iVar5 = strcmp(0xffffff8009a30ae7,lVar7);
        if (iVar5 == 0) {
          pr2000_match = '\x01';
        }
        iVar5 = strcmp(0xffffff8009a30aee,lVar7);
        if (iVar5 == 0) {
          lt9211_match = '\x01';
        }
      }
    }
  }
LAB_ffffff8008baf424:
  if (___stack_chk_guard != lStack_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


/////// ffffff8008bb1500 msm_sensor_power body=ffffff8008bb1500-ffffff8008bb1500

undefined8 msm_sensor_power(long param_1,int param_2)

{
  mutex_lock(*(undefined8 *)(param_1 + -0xa00));
  if ((param_2 == 0) && (*(int *)(param_1 + 0x1a0) == 1)) {
    (**(code **)(*(long *)(param_1 + 0x178) + 0x10))(param_1 + -0xa08);
    *(undefined4 *)(param_1 + 0x1a0) = 0;
  }
  mutex_unlock(*(undefined8 *)(param_1 + -0xa00));
  return 0;
}


