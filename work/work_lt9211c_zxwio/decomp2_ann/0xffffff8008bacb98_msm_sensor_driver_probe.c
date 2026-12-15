/* msm_sensor_driver_probe @ 0xffffff8008bacb98/*msm_sensor_driver_probe*/ body ffffff8008bacb98-ffffff8008badeef */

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
    printk(0xffffff8009a30017/*<KERN_3>"failed: slave_info %pK"*/,0);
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
      printk(0xffffff8009a30030/*<KERN_3>"failed: no memory for slave_info32 %pK\n"*/,0);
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
              printk(0xffffff8009a300d9/*<KERN_3>"%s:%d: sensor id info copy failed\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x39b);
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
      printk(0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/);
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
    printk(0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/);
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
        printk(0xffffff8009a300d9/*<KERN_3>"%s:%d: sensor id info copy failed\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x3de);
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
          printk(0xffffff8009a301bc/*<KERN_3>"failed: s_ctrl %pK for camera_id %d"*/,0);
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
              printk(0xffffff8009a30208/*<KERN_3>"slot %d sensor, sensor_id:[0x%x : 0x%x], sensor_name:[%s : %s]\n"*/,*(undefined4 *)(lVar14 + 0xa0),
                     *(undefined2 *)(lVar14 + 0xb2),
                     *(undefined2 *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2),lVar14);
              if ((*(short *)(lVar14 + 0xb2) ==
                   *(short *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2)) &&
                 (iVar11 = strcmp(lVar14), iVar11 == 0)) {
                printk(0xffffff8009a3024a/*<KERN_3>"slot%d: sensor name: %s sensor id%d already probed\n"*/,*(undefined4 *)(lVar14 + 0xa0),lVar14,
                       *(undefined2 *)(*(long *)(*(long *)(lVar15 + 0x18) + 0x138) + 0xb2));
                msm_sensor_fill_sensor_info(lVar15,param_2,param_3);
                iVar11 = 0;
              }
              else {
                printk(0xffffff8009a30280/*<KERN_3>"slot %d has some other sensor\n"*/,*(undefined4 *)(lVar14 + 0xa0));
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
                      lVar21 = of_get_property(lVar29,0xffffff8009a2b46c/*"qcom,eeprom-src"*/,&uStack_e0);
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
                            lVar21 = of_parse_phandle(lVar29,0xffffff8009a2b46c/*"qcom,eeprom-src"*/,iVar30);
                            if (lVar21 == 0) {
                              printk(0xffffff8009a30466/*<KERN_3>"eeprom src node NULL\n"*/);
                            }
                            else {
                              iVar11 = of_property_read_string(lVar21,0xffffff8009a2db62/*"qcom,eeprom-name"*/,&uStack_d8)
                              ;
                              if (iVar11 < 0) {
                                printk(0xffffff8009a3047e/*<KERN_3>"%s:%d Eeprom userspace probe for %s\n"*/,0xffffff8009a304a5/*"msm_sensor_fill_eeprom_subdevid_by_name"*/,0xe2,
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
                                                   (lVar21,0xffffff80099374c2/*"cell-index"*/,(long)&uStack_e0 + 4,1
                                                    ,0);
                                if (-1 < iVar11) {
                                  iVar11 = 0;
                                  *(undefined4 *)(lVar32 + 0x30) = uStack_e0._4_4_;
                                  break;
                                }
                                printk(0xffffff8009a304cd/*<KERN_3>"%s qcom,eeprom cell index %d, rc %d\n"*/,0xffffff8009a304a5/*"msm_sensor_fill_eeprom_subdevid_by_name"*/,uStack_e0._4_4_,iVar11)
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
                  printk(0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x4bb);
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
                       (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b42d/*"qcom,actuator-src"*/,0), lVar29 != 0)) {
                      iVar11 = of_property_read_variable_u32_array
                                         (lVar29,0xffffff80099374c2/*"cell-index"*/,&uStack_d8,1,0);
                      if (iVar11 < 0) {
                        printk(0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a304f4/*"msm_sensor_fill_actuator_subdevid_by_name"*/,0x125);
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
                      lVar29 = of_parse_phandle(lVar29,0xffffff8009a3051e/*"qcom,laserled-src"*/,0);
                      if (lVar29 != 0) {
                        iVar11 = of_property_read_variable_u32_array
                                           (lVar29,0xffffff80099374c2/*"cell-index"*/,&uStack_d8,1,0);
                        if (iVar11 < 0) {
                          printk(0xffffff8009a30530/*<KERN_3>"%s cell index not found %d\n"*/,0xffffff8009a3054e/*"msm_sensor_fill_laser_led_subdevid_by_name"*/,0x14e);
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
                           (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b45f/*"qcom,ois-src"*/,0), lVar29 != 0)) {
                          iVar11 = of_property_read_variable_u32_array
                                             (lVar29,0xffffff80099374c2/*"cell-index"*/,&uStack_d8,1,0);
                          if (iVar11 < 0) {
                            printk(0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a30579/*"msm_sensor_fill_ois_subdevid_by_name"*/,0x1a6);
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
                               (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b491/*"qcom,led-flash-src"*/,0), lVar29 != 0)
                               ) {
                              iVar11 = of_property_read_variable_u32_array
                                                 (lVar29,0xffffff80099374c2/*"cell-index"*/,&uStack_d8,1,0);
                              if (iVar11 < 0) {
                                printk(0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a3059e/*"msm_sensor_fill_flash_subdevid_by_name"*/,0x178);
                                goto LAB_ffffff8008badc4c;
                              }
                              *(undefined4 *)(lVar32 + 0x34) = (undefined4)uStack_d8;
                            }
                            iVar11 = (**(code **)(*(long *)(lVar15 + 0xb80) + 0x18))();
                            if (iVar11 < 0) {
                              uVar16 = 0xffffff8009a3034e/*<KERN_3>"%s power up failed"*/;
                              lVar15 = lVar14;
                              goto LAB_ffffff8008badb28;
                            }
                            printk(0xffffff8009a30363/*<KERN_3>"%s probe succeeded"*/,lVar14);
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
                                printk(0xffffff8009a30378/*<KERN_3>"failed: camera creat v4l2 rc %d"*/,iVar11);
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
                            uVar16 = 0xffffff8009a3039a/*<KERN_3>"%s Fill slave info failed"*/;
                            lVar15 = lVar14;
                            goto LAB_ffffff8008badb10;
                          }
                        }
LAB_ffffff8008badc4c:
                        uVar16 = 0x4d4;
                      }
                    }
                  }
                  printk(0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,uVar16);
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
                      uVar16 = 0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/;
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
                            printk(0xffffff8009a30445/*<KERN_3>"Generating power_down_setting\n"*/);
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
                                uVar16 = 0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/;
                                goto LAB_ffffff8008badb38;
                              }
                              iVar11 = 0;
                            }
                            else {
                              iVar11 = msm_sensor_get_pw_settings_compat(puVar19,uVar31,uVar24);
                              if (iVar11 < 0) {
                                uVar16 = 0xffffff8009a302a1/*<KERN_3>"failed"*/;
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
                              goto joined_r0xffffff8008bad9c8/*msm_sensor_driver_probe+0xe30*/;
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
joined_r0xffffff8008bad9c8/*msm_sensor_driver_probe+0xe30*/:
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
                                uVar16 = 0xffffff8009a302e3/*<KERN_3>"failed: msm_camera_get_dt_power_setting_data rc %d"*/;
                              }
                              else {
                                lVar29 = *(long *)(lVar15 + 0x18);
                                iVar11 = msm_camera_fill_vreg_params
                                                   (*(undefined8 *)(lVar29 + 0xe0),
                                                    *(undefined4 *)(lVar29 + 0xe8),
                                                    *(undefined8 *)(lVar29 + 200),
                                                    *(undefined2 *)(lVar29 + 0xd0));
                                if (-1 < iVar11) goto LAB_ffffff8008bad364;
                                uVar16 = 0xffffff8009a30318/*<KERN_3>"failed: msm_camera_fill_vreg_params for PDOWN rc %d"*/;
                              }
                              printk(uVar16,iVar11);
                              goto LAB_ffffff8008bad78c;
                            }
                            lVar15 = 0;
                            uVar16 = 0xffffff8009a302ca/*<KERN_3>"failed: cci_client %pK"*/;
LAB_ffffff8008badb28:
                            printk(uVar16,lVar15);
                            goto LAB_ffffff8008bad78c;
                          }
                          lVar15 = 0;
                          uVar16 = 0xffffff8009a302aa/*<KERN_3>"failed: sensor_i2c_client %pK"*/;
LAB_ffffff8008badb10:
                          printk(uVar16,lVar15);
                          iVar11 = -0x16;
                          goto LAB_ffffff8008bad78c;
                        }
                        uVar16 = 0xffffff8009a30426/*<KERN_3>"failed: invalid size_down %d"*/;
                        goto LAB_ffffff8008bad2fc;
                      }
LAB_ffffff8008badb3c:
                      uVar16 = 0xffffff8009a302a1/*<KERN_3>"failed"*/;
                    }
                    printk(uVar16);
                    kfree(puVar19);
                  }
                }
                else {
LAB_ffffff8008bad2f0:
                  uVar16 = 0xffffff8009a303df/*<KERN_3>"failed: invalid power_setting size_up = %d\n"*/;
LAB_ffffff8008bad2fc:
                  printk(uVar16,uVar24);
                }
LAB_ffffff8008bad300:
                printk(0xffffff8009a302a1/*<KERN_3>"failed"*/);
                printk(0xffffff8009a302a1/*<KERN_3>"failed"*/);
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
            printk(0xffffff8009a301e2/*<KERN_3>"%s:%s is not support on this board\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,lVar14);
            iVar11 = 0;
          }
        }
      }
      else {
        printk(0xffffff8009a30196/*<KERN_3>"failed: invalid camera id %d max %d"*/,uVar12,0xc);
        iVar11 = -0x16;
      }
    }
    else {
LAB_ffffff8008bacf88:
      printk(0xffffff8009a30116/*<KERN_3>"failed: name len greater than 32.\n"*/);
      uVar16 = strlen(lVar14);
      uVar17 = strlen(lVar14 + 0x20);
      printk(0xffffff8009a3013b/*<KERN_3>"sensor name len:%zu, eeprom name len: %zu.\n"*/,uVar16,uVar17);
      uVar16 = strlen(lVar14 + 0x40);
      uVar17 = strlen(lVar14 + 0x60);
      printk(0xffffff8009a30169/*<KERN_3>"actuator name len: %zu, ois name len:%zu.\n"*/,uVar16,uVar17);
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


