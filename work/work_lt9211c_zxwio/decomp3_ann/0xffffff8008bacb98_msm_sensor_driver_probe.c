/* msm_sensor_driver_probe @ 0xffffff8008bacb98/*msm_sensor_driver_probe*/ body ffffff8008bacb98-ffffff8008badeef */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong msm_sensor_driver_probe(ulong param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined4 uVar3;
  uint uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  char cVar7;
  ushort uVar8;
  undefined2 uVar9;
  undefined2 uVar10;
  bool bVar11;
  int iVar12;
  int iVar13;
  uint uVar14;
  char *s;
  ulong uVar15;
  undefined8 *puVar16;
  ulong uVar17;
  long lVar18;
  ulong uVar19;
  undefined2 *puVar20;
  char *pcVar21;
  char *pcVar22;
  undefined8 uVar23;
  ulong uVar24;
  ulong uVar25;
  ulong uVar26;
  undefined8 *puVar27;
  undefined8 *puVar28;
  long lVar29;
  long lVar30;
  ulong uVar31;
  long lVar32;
  undefined8 uStack_e0;
  char *pcStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 uStack_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  if (param_1 == 0) {
    uVar14 = printk((char *)0xffffff8009a30017/*<KERN_3>"failed: slave_info %pK"*/,0);
    uVar24 = (ulong)uVar14;
    uVar15 = 0xffffffea;
    goto LAB_ffffff8008bad008;
  }
  s = (char *)kmem_cache_alloc_trace(uRamffffff8009add650,0x14080c0,0xac8);
  if (s == (char *)0x0) {
    uVar15 = 0xfffffff4;
    uVar24 = 0;
    goto LAB_ffffff8008bad008;
  }
  puVar27 = (undefined8 *)sp_el0;
  if (((uint)*puVar27 >> 0x16 & 1) != 0) {
    lVar30 = kmem_cache_alloc_trace(uRamffffff8009add648,0x14080c0,0x634);
    if (lVar30 == 0) {
      printk((char *)0xffffff8009a30030/*<KERN_3>"failed: no memory for slave_info32 %pK\n"*/,0);
LAB_ffffff8008bacff4:
      uVar15 = 0xfffffff4;
    }
    else {
      uVar24 = (long)(param_1 << 8) >> 8;
      if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
         (uVar15 = param_1, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
        uVar15 = param_1 & uVar24;
      }
      bVar11 = 0xfffffffffffff9cb < uVar15;
      uVar15 = uVar15 + 0x634;
      uVar31 = 0;
      if (!bVar11 || uVar15 == 0) {
        uVar31 = puVar27[8];
      }
      if (bVar11) {
        uVar15 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar15,~uVar31) || CARRY8(uVar15 + ~uVar31,(ulong)bVar11)) &&
          uVar15 != uVar31 + !bVar11) {
        uVar24 = 0x634;
      }
      else {
        if ((param_1 & uVar24 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
          param_1 = 0;
        }
        uVar24 = __arch_copy_from_user(lVar30,param_1,0x634);
        if (uVar24 == 0) {
          strlcpy(s + 0x40,lVar30 + 0x40,0x20);
          strlcpy(s + 0x20,lVar30 + 0x20,0x20);
          strlcpy(s,lVar30,0x20);
          strlcpy(s + 0x60,lVar30 + 0x60,0x20);
          strlcpy(s + 0x80,lVar30 + 0x80,0x20);
          uVar6 = *(undefined4 *)(lVar30 + 0xac);
          uVar3 = *(undefined4 *)(lVar30 + 0xa0);
          uVar9 = *(undefined2 *)(lVar30 + 0xb0);
          *(undefined4 *)(s + 0xa8) = *(undefined4 *)(lVar30 + 0xa8);
          *(undefined4 *)(s + 0xac) = uVar6;
          *(undefined4 *)(s + 0xa0) = uVar3;
          uVar5 = *(undefined4 *)(lVar30 + 0xb2);
          uVar8 = *(ushort *)(lVar30 + 0xbc);
          *(undefined2 *)(s + 0xb0) = uVar9;
          uVar6 = *(undefined4 *)(lVar30 + 0xc0);
          uVar3 = *(undefined4 *)(lVar30 + 0xc4);
          uVar9 = *(undefined2 *)(lVar30 + 200);
          *(undefined4 *)(s + 0xb2) = uVar5;
          *(undefined4 *)(s + 0xc4) = uVar6;
          *(undefined4 *)(s + 200) = uVar3;
          *(undefined2 *)(s + 0xcc) = uVar9;
          *(ushort *)(s + 0xc0) = uVar8;
          if ((ushort)(uVar8 - 1) < 0x2000) {
            lVar29 = __kmalloc((ulong)uVar8 << 3,0x14080c0);
            if (lVar29 == 0) {
              kfree(lVar30);
              goto LAB_ffffff8008bacff4;
            }
            uVar25 = (ulong)*(ushort *)(s + 0xc0);
            uVar31 = (ulong)*(uint *)(lVar30 + 0xb8);
            uVar26 = uVar25 * 8;
            __check_object_size(lVar29,uVar26,0);
            bVar11 = CARRY8(uVar31,uVar26);
            uVar24 = uVar31 + uVar26;
            uVar15 = 0;
            if (!bVar11 || uVar24 == 0) {
              uVar15 = puVar27[8];
            }
            if (bVar11) {
              uVar24 = 0xffffffffffffffff;
            }
            uVar17 = uVar26;
            if (!CARRY8(uVar24,~uVar15) && !CARRY8(uVar24 + ~uVar15,(ulong)bVar11) ||
                uVar24 == uVar15 + !bVar11) {
              if ((uVar31 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
                uVar31 = 0;
              }
              uVar25 = __arch_copy_from_user(lVar29,uVar31,uVar26);
              uVar17 = uVar25;
            }
            if (uVar25 != 0) {
              memset((void *)(lVar29 + (uVar26 - uVar17)),0,uVar17);
              printk((char *)0xffffff8009a300d9/*<KERN_3>"%s:%d: sensor id info copy failed\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x39b);
              kfree(lVar29);
              goto LAB_ffffff8008bad660;
            }
            *(long *)(s + 0xb8) = lVar29;
          }
          else {
            s[0xb8] = '\0';
            s[0xb9] = '\0';
            s[0xba] = '\0';
            s[0xbb] = '\0';
            s[0xbc] = '\0';
            s[0xbd] = '\0';
            s[0xbe] = '\0';
            s[0xbf] = '\0';
          }
          uVar23 = *(undefined8 *)(lVar30 + 0x620);
          uVar9 = *(undefined2 *)(lVar30 + 0xa4);
          uVar6 = *(undefined4 *)(lVar30 + 0x628);
          *(undefined2 *)(s + 0x5b8) = *(undefined2 *)(lVar30 + 0x370);
          uVar14 = *(uint *)(lVar30 + 0x614);
          *(undefined2 *)(s + 0xa4) = uVar9;
          *(undefined8 *)(s + 0xab4) = uVar23;
          cVar7 = *(char *)(lVar30 + 0x630);
          uVar9 = *(undefined2 *)(lVar30 + 0x618);
          *(undefined4 *)(s + 0xabc) = uVar6;
          uVar4 = *(uint *)(lVar30 + 0x36c);
          uVar6 = *(undefined4 *)(lVar30 + 0x62c);
          *(undefined2 *)(s + 0xaa8) = uVar9;
          *(ulong *)(s + 0xaa0) = (ulong)uVar14;
          *(ulong *)(s + 0x5b0) = (ulong)uVar4;
          *(undefined4 *)(s + 0xac0) = uVar6;
          s[0xac4] = cVar7 != '\0';
          kfree(lVar30);
          goto LAB_ffffff8008bacf3c;
        }
      }
      memset((void *)((lVar30 - uVar24) + 0x634),0,uVar24);
      printk((char *)0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/);
LAB_ffffff8008bad660:
      kfree(lVar30);
      uVar15 = 0xfffffff2;
    }
    goto LAB_ffffff8008bacff8;
  }
  if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
     (uVar24 = param_1, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
    uVar24 = param_1 & (long)(param_1 << 8) >> 8;
  }
  bVar11 = 0xfffffffffffff537 < uVar24;
  uVar24 = uVar24 + 0xac8;
  uVar15 = 0;
  if (!bVar11 || uVar24 == 0) {
    uVar15 = puVar27[8];
  }
  if (bVar11) {
    uVar24 = 0xffffffffffffffff;
  }
  if ((CARRY8(uVar24,~uVar15) || CARRY8(uVar24 + ~uVar15,(ulong)bVar11)) &&
      uVar24 != uVar15 + !bVar11) {
    uVar24 = 0xac8;
LAB_ffffff8008bad4c8:
    memset(s + (0xac8 - uVar24),0,uVar24);
    printk((char *)0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/);
    uVar15 = 0xfffffff2;
  }
  else {
    if ((param_1 & (long)(param_1 << 8) >> 8 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
      param_1 = 0;
    }
    uVar24 = __arch_copy_from_user(s,param_1,0xac8);
    if (uVar24 != 0) goto LAB_ffffff8008bad4c8;
    if ((ushort)(*(ushort *)(s + 0xc0) - 1) < 0x2000) {
      lVar30 = __kmalloc((ulong)*(ushort *)(s + 0xc0) << 3,0x14080c0);
      if (lVar30 == 0) goto LAB_ffffff8008bacff4;
      uVar31 = (ulong)*(ushort *)(s + 0xc0);
      uVar15 = *(ulong *)(s + 0xb8);
      uVar25 = uVar31 * 8;
      __check_object_size(lVar30,uVar25,0);
      uVar24 = (long)(uVar15 << 8) >> 8;
      if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
         (uVar26 = uVar15, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
        uVar26 = uVar15 & uVar24;
      }
      bVar11 = CARRY8(uVar26,uVar25);
      uVar26 = uVar26 + uVar25;
      uVar17 = 0;
      if (!bVar11 || uVar26 == 0) {
        uVar17 = puVar27[8];
      }
      if (bVar11) {
        uVar26 = 0xffffffffffffffff;
      }
      uVar19 = uVar25;
      if (!CARRY8(uVar26,~uVar17) && !CARRY8(uVar26 + ~uVar17,(ulong)bVar11) ||
          uVar26 == uVar17 + !bVar11) {
        if ((uVar15 & uVar24 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
          uVar15 = 0;
        }
        uVar31 = __arch_copy_from_user(lVar30,uVar15,uVar25);
        uVar19 = uVar31;
      }
      if (uVar31 != 0) {
        memset((void *)(lVar30 + (uVar25 - uVar19)),0,uVar19);
        printk((char *)0xffffff8009a300d9/*<KERN_3>"%s:%d: sensor id info copy failed\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x3de);
        goto LAB_ffffff8008bad660;
      }
      *(long *)(s + 0xb8) = lVar30;
    }
    else {
      s[0xb8] = '\0';
      s[0xb9] = '\0';
      s[0xba] = '\0';
      s[0xbb] = '\0';
      s[0xbc] = '\0';
      s[0xbd] = '\0';
      s[0xbe] = '\0';
      s[0xbf] = '\0';
    }
LAB_ffffff8008bacf3c:
    uVar24 = strlen(s);
    if (uVar24 < 0x20) {
      uVar24 = strlen(s + 0x20);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar24 = strlen(s + 0x40);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar24 = strlen(s + 0x60);
      if (0x1f < uVar24) goto LAB_ffffff8008bacf88;
      uVar14 = *(uint *)(s + 0xa0);
      if (uVar14 < 0xc) {
        lVar30 = *(long *)(&g_sctrl + (ulong)uVar14 * 8);
        if (lVar30 == 0) {
          printk((char *)0xffffff8009a301bc/*<KERN_3>"failed: s_ctrl %pK for camera_id %d"*/,0);
          uVar15 = 0xffffffea;
        }
        else {
          uVar8 = *(ushort *)(s + 0xb2);
          if (uVar8 < 0x2000) {
            if (uVar8 == 0x3e1) {
              if ((lt9211_probe_times & 1) == 0) {
                init_sensor_lt9211(lVar30);
              }
              lt9211_probe_times = 1;
            }
            else if (uVar8 == 0x1603) {
              if ((lt8918_probe_times & 1) == 0) {
                init_sensor_lt8918(lVar30);
              }
              lt8918_probe_times = 1;
            }
          }
          else if (uVar8 == 0x9999) {
            if ((xs9922b_probe_times & 1) == 0) {
              init_sensor_xs9922b(lVar30);
            }
            xs9922b_probe_times = 1;
          }
          else if (uVar8 == 0x2000) {
            if ((pr2000_probe_times & 1) == 0) {
              init_sensor_pr2000(lVar30);
            }
            pr2000_probe_times = 1;
          }
          lVar29 = *(long *)(lVar30 + 0x18);
          if (*(int *)(lVar29 + 0x78) < 1) {
LAB_ffffff8008bad1a4:
            if (*(char *)(lVar30 + 0xbac) == '\x01') {
              printk((char *)0xffffff8009a30208/*<KERN_3>"slot %d sensor, sensor_id:[0x%x : 0x%x], sensor_name:[%s : %s]\n"*/,(ulong)*(uint *)(s + 0xa0),
                     (ulong)*(ushort *)(s + 0xb2),
                     (ulong)*(ushort *)(*(long *)(*(long *)(lVar30 + 0x18) + 0x138) + 0xb2),s);
              pcVar22 = *(char **)(*(long *)(lVar30 + 0x18) + 0x138);
              if ((*(short *)(s + 0xb2) == *(short *)(pcVar22 + 0xb2)) &&
                 (iVar12 = strcmp(s,pcVar22), iVar12 == 0)) {
                printk((char *)0xffffff8009a3024a/*<KERN_3>"slot%d: sensor name: %s sensor id%d already probed\n"*/,(ulong)*(uint *)(s + 0xa0),s,
                       (ulong)*(ushort *)(*(long *)(*(long *)(lVar30 + 0x18) + 0x138) + 0xb2));
                msm_sensor_fill_sensor_info(lVar30,param_2,param_3);
                uVar15 = 0;
              }
              else {
                printk((char *)0xffffff8009a30280/*<KERN_3>"slot %d has some other sensor\n"*/,(ulong)*(uint *)(s + 0xa0));
                uVar15 = 0;
              }
            }
            else {
              uVar8 = *(ushort *)(s + 0x5b8);
              uVar24 = (ulong)uVar8;
              if (uVar24 == 0) {
                if (*(short *)(s + 0xa4) != 0) {
                  uVar24 = 0;
                  goto LAB_ffffff8008bad2f0;
                }
                puVar20 = (undefined2 *)0x0;
                *(undefined1 *)(lVar30 + 0xbc8) = 1;
LAB_ffffff8008bad364:
                uVar15 = 0xffffffea;
                **(undefined8 **)(lVar30 + 0x18) = s;
                *(char **)(*(long *)(lVar30 + 0x18) + 8) = s + 0x20;
                *(char **)(*(long *)(lVar30 + 0x18) + 0x10) = s + 0x40;
                *(char **)(*(long *)(lVar30 + 0x18) + 0x18) = s + 0x60;
                *(char **)(*(long *)(lVar30 + 0x18) + 0x20) = s + 0x80;
                lVar29 = *(long *)(lVar30 + 3000);
                uStack_e0 = 0;
                if ((lVar29 != 0) &&
                   (pcVar22 = *(char **)(*(long *)(lVar30 + 0x18) + 8), pcVar22 != (char *)0x0)) {
                  uVar24 = strlen(pcVar22);
                  if ((uint)uVar24 < 0x20) {
                    lVar32 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                    *(undefined4 *)(lVar32 + 0x30) = 0xffffffff;
                    if ((uint)uVar24 == 0) {
LAB_ffffff8008bad724:
                      uVar15 = 0;
                    }
                    else {
                      lVar18 = of_get_property(lVar29,0xffffff8009a2b46c/*"qcom,eeprom-src"*/,&uStack_e0);
                      uVar15 = 0;
                      if (lVar18 != 0) {
                        iVar12 = (int)uStack_e0;
                        if ((int)uStack_e0 != 0) {
                          uStack_e0 = CONCAT44(uStack_e0._4_4_,(int)uStack_e0 >> 2);
                          if (iVar12 < 4) goto LAB_ffffff8008bad724;
                          uVar15 = 0;
                          iVar12 = 0;
                          do {
                            pcStack_d8 = (char *)0x0;
                            lVar18 = of_parse_phandle(lVar29,0xffffff8009a2b46c/*"qcom,eeprom-src"*/,iVar12);
                            if (lVar18 == 0) {
                              printk((char *)0xffffff8009a30466/*<KERN_3>"eeprom src node NULL\n"*/);
                            }
                            else {
                              uVar14 = of_property_read_string
                                                 (lVar18,0xffffff8009a2db62/*"qcom,eeprom-name"*/,&pcStack_d8);
                              if ((int)uVar14 < 0) {
                                printk((char *)0xffffff8009a3047e/*<KERN_3>"%s:%d Eeprom userspace probe for %s\n"*/,0xffffff8009a304a5/*"msm_sensor_fill_eeprom_subdevid_by_name"*/,0xe2,
                                       *(undefined8 *)(*(long *)(lVar30 + 0x18) + 8));
                                if ((int)uStack_e0 < 2) {
                                  bVar11 = true;
                                  goto LAB_ffffff8008bad5ec;
                                }
LAB_ffffff8008bad630:
                                uVar15 = 0xffffffea;
                                break;
                              }
                              uVar15 = (ulong)uVar14;
                              iVar13 = strcmp(pcStack_d8,*(char **)(*(long *)(lVar30 + 0x18) + 8));
                              if (iVar13 == 0) {
                                bVar11 = false;
LAB_ffffff8008bad5ec:
                                uVar14 = of_property_read_variable_u32_array
                                                   (lVar18,0xffffff80099374c2/*"cell-index"*/,(long)&uStack_e0 + 4,1
                                                    ,0);
                                if (-1 < (int)uVar14) {
                                  uVar15 = 0;
                                  *(uint *)(lVar32 + 0x30) = uStack_e0._4_4_;
                                  break;
                                }
                                uVar15 = (ulong)uVar14;
                                printk((char *)0xffffff8009a304cd/*<KERN_3>"%s qcom,eeprom cell index %d, rc %d\n"*/,0xffffff8009a304a5/*"msm_sensor_fill_eeprom_subdevid_by_name"*/,
                                       (ulong)uStack_e0._4_4_,uVar15);
                                if (bVar11) goto LAB_ffffff8008bad630;
                              }
                            }
                            iVar12 = iVar12 + 1;
                          } while (iVar12 < (int)uStack_e0);
                        }
                      }
                    }
                  }
                  else {
                    uVar15 = 0xffffffea;
                  }
                }
                if ((int)uVar15 < 0) {
                  printk((char *)0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,0x4bb);
                }
                else {
                  lVar29 = *(long *)(lVar30 + 3000);
                  pcStack_d8 = (char *)((ulong)pcStack_d8 & 0xffffffff00000000);
                  if ((lVar29 == 0) ||
                     (pcVar22 = *(char **)(*(long *)(lVar30 + 0x18) + 0x10), pcVar22 == (char *)0x0)
                     ) {
LAB_ffffff8008bad754:
                    uVar23 = 0x4c3;
                  }
                  else {
                    uVar24 = strlen(pcVar22);
                    if (0x1f < (uint)uVar24) goto LAB_ffffff8008bad754;
                    lVar32 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                    *(undefined4 *)(lVar32 + 0x2c) = 0xffffffff;
                    if (((uint)uVar24 != 0) &&
                       (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b42d/*"qcom,actuator-src"*/,0), lVar29 != 0)) {
                      iVar12 = of_property_read_variable_u32_array
                                         (lVar29,0xffffff80099374c2/*"cell-index"*/,&pcStack_d8,1,0);
                      if (iVar12 < 0) {
                        printk((char *)0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a304f4/*"msm_sensor_fill_actuator_subdevid_by_name"*/,0x125);
                        goto LAB_ffffff8008bad754;
                      }
                      *(undefined4 *)(lVar32 + 0x2c) = pcStack_d8._0_4_;
                    }
                    pcStack_d8 = (char *)((ulong)pcStack_d8 & 0xffffffff00000000);
                    lVar29 = *(long *)(lVar30 + 3000);
                    if (lVar29 == 0) {
LAB_ffffff8008badbb0:
                      uVar23 = 0x4c8;
                    }
                    else {
                      lVar32 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                      *(undefined4 *)(lVar32 + 0x5c) = 0xffffffff;
                      lVar29 = of_parse_phandle(lVar29,0xffffff8009a3051e/*"qcom,laserled-src"*/,0);
                      if (lVar29 != 0) {
                        iVar12 = of_property_read_variable_u32_array
                                           (lVar29,0xffffff80099374c2/*"cell-index"*/,&pcStack_d8,1,0);
                        if (iVar12 < 0) {
                          printk((char *)0xffffff8009a30530/*<KERN_3>"%s cell index not found %d\n"*/,0xffffff8009a3054e/*"msm_sensor_fill_laser_led_subdevid_by_name"*/,0x14e);
                          goto LAB_ffffff8008badbb0;
                        }
                        *(undefined4 *)(lVar32 + 0x5c) = pcStack_d8._0_4_;
                      }
                      pcStack_d8 = (char *)((ulong)pcStack_d8 & 0xffffffff00000000);
                      lVar29 = *(long *)(lVar30 + 3000);
                      if ((lVar29 != 0) &&
                         (pcVar22 = *(char **)(*(long *)(lVar30 + 0x18) + 0x18),
                         pcVar22 != (char *)0x0)) {
                        uVar24 = strlen(pcVar22);
                        if ((uint)uVar24 < 0x20) {
                          lVar32 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                          *(undefined4 *)(lVar32 + 0x4c) = 0xffffffff;
                          if (((uint)uVar24 != 0) &&
                             (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b45f/*"qcom,ois-src"*/,0), lVar29 != 0))
                          {
                            iVar12 = of_property_read_variable_u32_array
                                               (lVar29,0xffffff80099374c2/*"cell-index"*/,&pcStack_d8,1,0);
                            if (iVar12 < 0) {
                              printk((char *)0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a30579/*"msm_sensor_fill_ois_subdevid_by_name"*/,0x1a6);
                              goto LAB_ffffff8008bad86c;
                            }
                            *(undefined4 *)(lVar32 + 0x4c) = pcStack_d8._0_4_;
                          }
                          pcStack_d8 = (char *)((ulong)pcStack_d8 & 0xffffffff00000000);
                          lVar29 = *(long *)(lVar30 + 3000);
                          if ((lVar29 != 0) && (*(long *)(*(long *)(lVar30 + 0x18) + 0x20) != 0)) {
                            lVar32 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                            *(undefined4 *)(lVar32 + 0x34) = 0xffffffff;
                            uVar24 = strlen(*(char **)(*(long *)(lVar30 + 0x18) + 0x20));
                            if ((uint)uVar24 < 0x20) {
                              if (((uint)uVar24 != 0) &&
                                 (lVar29 = of_parse_phandle(lVar29,0xffffff8009a2b491/*"qcom,led-flash-src"*/,0),
                                 lVar29 != 0)) {
                                iVar12 = of_property_read_variable_u32_array
                                                   (lVar29,0xffffff80099374c2/*"cell-index"*/,&pcStack_d8,1,0);
                                if (iVar12 < 0) {
                                  printk((char *)0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a3059e/*"msm_sensor_fill_flash_subdevid_by_name"*/,0x178);
                                  goto LAB_ffffff8008badc4c;
                                }
                                *(undefined4 *)(lVar32 + 0x34) = pcStack_d8._0_4_;
                              }
                              uVar14 = (**(code **)(*(long *)(lVar30 + 0xb80) + 0x18))();
                              if ((int)uVar14 < 0) {
                                uVar15 = (ulong)uVar14;
                                pcVar21 = (char *)0xffffff8009a3034e/*<KERN_3>"%s power up failed"*/;
                                pcVar22 = s;
                                goto LAB_ffffff8008badb28;
                              }
                              printk((char *)0xffffff8009a30363/*<KERN_3>"%s probe succeeded"*/,s);
                              iVar12 = _zxw_camera_config;
                              *(char *)(lVar30 + 0xbd0) = s[0xac4];
                              if (iVar12 == 0) {
                                if (*(int *)(lVar30 + 0x10) == 1) {
                                  uVar14 = msm_sensor_driver_create_v4l_subdev(lVar30);
                                }
                                else {
                                  uVar14 = msm_sensor_driver_create_i2c_v4l_subdev(lVar30);
                                }
                                uVar15 = (ulong)uVar14;
                                if ((int)uVar14 < 0) {
                                  printk((char *)0xffffff8009a30378/*<KERN_3>"failed: camera creat v4l2 rc %d"*/,uVar15);
                                  (**(code **)(*(long *)(lVar30 + 0xb80) + 0x10))();
                                  goto LAB_ffffff8008bad78c;
                                }
                              }
                              (**(code **)(*(long *)(lVar30 + 0xb80) + 0x10))(lVar30);
                              lVar29 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                              if (lVar29 != 0) {
                                if (*(int *)(s + 0xab8) != 0x101) {
                                  *(int *)(lVar29 + 0xa8) = *(int *)(s + 0xab8);
                                }
                                if (*(uint *)(s + 0xabc) < 0x168) {
                                  *(uint *)(lVar29 + 0xa0) = *(uint *)(s + 0xabc);
                                  *(undefined1 *)(lVar29 + 0x9c) = 1;
                                }
                                if (*(int *)(s + 0xab4) != 4) {
                                  *(int *)(lVar29 + 0xa4) = *(int *)(s + 0xab4);
                                }
                                lVar29 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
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
                                uVar14 = 0x2000001;
                                lVar29 = *(long *)(*(long *)(lVar30 + 0x18) + 0xa0);
                                if (*(int *)(s + 0xac0) != 1) {
                                  uVar14 = 1;
                                }
                                *(ulong *)(lVar30 + 0xa38) =
                                     (ulong)(uint)(*(int *)(lVar30 + 0xbcc) << 0x1a) & 0x4000000 |
                                     (ulong)uVar14 | (ulong)(uint)(*(int *)(lVar29 + 0xa8) << 0x10)
                                     | (ulong)(((uint)((ulong)(*(uint *)(lVar29 + 0xa0) >> 1) *
                                                       0xb60b60b7 >> 0x20) & 0x1fffffe0) << 3);
                                *(char **)(*(long *)(lVar30 + 0x18) + 0x138) = s;
                                uVar24 = msm_sensor_fill_sensor_info(lVar30,param_2,param_3);
                                uVar15 = 0;
                                *(undefined1 *)(lVar30 + 0xbac) = 1;
                                goto LAB_ffffff8008bad008;
                              }
                              pcVar21 = (char *)0xffffff8009a3039a/*<KERN_3>"%s Fill slave info failed"*/;
                              pcVar22 = s;
                              goto LAB_ffffff8008badb10;
                            }
                          }
LAB_ffffff8008badc4c:
                          uVar23 = 0x4d4;
                          goto LAB_ffffff8008bad75c;
                        }
                      }
LAB_ffffff8008bad86c:
                      uVar23 = 0x4ce;
                    }
                  }
LAB_ffffff8008bad75c:
                  printk((char *)0xffffff8009a2acb9/*<KERN_3>"%s failed %d\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,uVar23);
                  uVar15 = 0xffffffea;
                }
LAB_ffffff8008bad78c:
                kfree(puVar20);
              }
              else {
                if (uVar8 - 1 < 0xc) {
                  lVar29 = *(long *)(lVar30 + 0x18);
                  uVar15 = uVar24 * 0x68;
                  puVar16 = (undefined8 *)__kmalloc(uVar15,0x14080c0);
                  if (puVar16 != (undefined8 *)0x0) {
                    if (((uint)*puVar27 >> 0x16 & 1) == 0) {
                      uVar31 = *(ulong *)(s + 0x5b0);
                      __check_object_size(puVar16,uVar15,0);
                      uVar24 = (long)(uVar31 << 8) >> 8;
                      if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
                         (uVar25 = uVar31, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
                        uVar25 = uVar31 & uVar24;
                      }
                      bVar11 = CARRY8(uVar25,uVar15);
                      uVar25 = uVar25 + uVar15;
                      uVar26 = 0;
                      if (!bVar11 || uVar25 == 0) {
                        uVar26 = puVar27[8];
                      }
                      if (bVar11) {
                        uVar25 = 0xffffffffffffffff;
                      }
                      uVar17 = uVar15;
                      if (!CARRY8(uVar25,~uVar26) && !CARRY8(uVar25 + ~uVar26,(ulong)bVar11) ||
                          uVar25 == uVar26 + !bVar11) {
                        if ((uVar31 & uVar24 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
                          uVar31 = 0;
                        }
                        uVar17 = __arch_copy_from_user(puVar16,uVar31);
                        if (uVar17 == 0) goto LAB_ffffff8008bad3dc;
                      }
LAB_ffffff8008bad2c8:
                      memset((void *)((long)puVar16 + (uVar15 - uVar17)),0,uVar17);
                      pcVar22 = (char *)0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/;
                    }
                    else {
                      iVar12 = msm_sensor_get_pw_settings_compat
                                         (puVar16,*(undefined8 *)(s + 0x5b0),(uint)uVar8);
                      if (-1 < iVar12) {
LAB_ffffff8008bad3dc:
                        *(undefined8 **)(lVar29 + 0xb8) = puVar16;
                        *(ushort *)(lVar29 + 0xc0) = uVar8;
                        uVar24 = (ulong)*(ushort *)(s + 0xaa8);
                        if ((*(ushort *)(s + 0xaa8) - 1 < 0xc) ||
                           (uVar24 = (ulong)*(ushort *)(s + 0x5b8), *(ushort *)(s + 0x5b8) < 0xd)) {
                          uVar15 = uVar24 * 0x68;
                          puVar16 = (undefined8 *)__kmalloc(uVar15,0x14080c0);
                          if (puVar16 == (undefined8 *)0x0) goto LAB_ffffff8008bad300;
                          uVar31 = *(ulong *)(s + 0xaa0);
                          if (uVar31 == 0) {
                            uVar31 = *(ulong *)(s + 0x5b0);
                            printk((char *)0xffffff8009a30445/*<KERN_3>"Generating power_down_setting\n"*/);
                            if (((uint)*puVar27 >> 0x16 & 1) == 0) {
                              __check_object_size(puVar16,uVar15,0);
                              uVar25 = (long)(uVar31 << 8) >> 8;
                              if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
                                 (uVar26 = uVar31, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
                                uVar26 = uVar31 & uVar25;
                              }
                              bVar11 = CARRY8(uVar26,uVar15);
                              uVar26 = uVar26 + uVar15;
                              uVar17 = 0;
                              if (!bVar11 || uVar26 == 0) {
                                uVar17 = puVar27[8];
                              }
                              if (bVar11) {
                                uVar26 = 0xffffffffffffffff;
                              }
                              uVar19 = uVar15;
                              if (!CARRY8(uVar26,~uVar17) && !CARRY8(uVar26 + ~uVar17,(ulong)bVar11)
                                  || uVar26 == uVar17 + !bVar11) {
                                if ((uVar31 & uVar25 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
                                  uVar31 = 0;
                                }
                                uVar19 = __arch_copy_from_user(puVar16,uVar31,uVar15);
                              }
                              if (uVar19 != 0) {
                                memset((void *)((long)puVar16 + (uVar15 - uVar19)),0,uVar19);
                                pcVar22 = (char *)0xffffff8009a3005a/*<KERN_3>"failed: copy_from_user"*/;
                                goto LAB_ffffff8008badb38;
                              }
                              uVar15 = 0;
                            }
                            else {
                              uVar31 = msm_sensor_get_pw_settings_compat(puVar16,uVar31,uVar24);
                              uVar15 = uVar31 & 0xffffffff;
                              if ((int)uVar31 < 0) {
                                pcVar22 = (char *)0xffffff8009a302a1/*<KERN_3>"failed"*/;
LAB_ffffff8008badb38:
                                printk(pcVar22);
                                goto LAB_ffffff8008badb3c;
                              }
                            }
                            if ((int)(uVar24 >> 1) != 0) {
                              uVar31 = 0;
                              lVar32 = uVar24 << 0x20;
                              puVar27 = puVar16;
                              do {
                                lVar32 = lVar32 + -0x100000000;
                                pcStack_d8 = (char *)*puVar27;
                                uStack_d0 = puVar27[1];
                                uVar31 = uVar31 + 1;
                                uStack_b8 = puVar27[4];
                                uStack_b0 = puVar27[5];
                                uStack_c8 = puVar27[2];
                                uStack_c0 = puVar27[3];
                                uStack_90 = puVar27[9];
                                puVar28 = puVar16 + (lVar32 >> 0x20) * 0xd;
                                uStack_a8 = puVar27[6];
                                uStack_a0 = puVar27[7];
                                uStack_98 = puVar27[8];
                                uStack_78 = puVar27[0xc];
                                *puVar27 = *puVar28;
                                uVar1 = puVar28[2];
                                uStack_88 = puVar27[10];
                                uStack_80 = puVar27[0xb];
                                uVar23 = puVar28[3];
                                uVar2 = puVar28[4];
                                puVar27[1] = puVar28[1];
                                puVar27[2] = uVar1;
                                puVar27[3] = uVar23;
                                puVar27[4] = uVar2;
                                uVar1 = puVar28[8];
                                uVar23 = puVar28[5];
                                uVar2 = puVar28[6];
                                puVar27[7] = puVar28[7];
                                puVar27[8] = uVar1;
                                puVar27[5] = uVar23;
                                puVar27[6] = uVar2;
                                uVar1 = puVar28[0xc];
                                uVar23 = puVar28[9];
                                uVar2 = puVar28[10];
                                puVar27[0xb] = puVar28[0xb];
                                puVar27[0xc] = uVar1;
                                puVar27[9] = uVar23;
                                puVar27[10] = uVar2;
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
                                *puVar28 = pcStack_d8;
                                puVar28[1] = uStack_d0;
                              } while (uVar31 != uVar24 >> 1);
                              iVar12 = (int)uVar15;
                              goto joined_r0xffffff8008bad9c8/*msm_sensor_driver_probe+0xe30*/;
                            }
                          }
                          else if (((uint)*puVar27 >> 0x16 & 1) == 0) {
                            __check_object_size(puVar16,uVar15,0);
                            uVar25 = (long)(uVar31 << 8) >> 8;
                            if (((*(byte *)((long)puVar27 + 0x6e) >> 5 & 1) != 0) ||
                               (uVar26 = uVar31, ((uint)*puVar27 >> 0x18 & 1) != 0)) {
                              uVar26 = uVar31 & uVar25;
                            }
                            bVar11 = CARRY8(uVar26,uVar15);
                            uVar26 = uVar26 + uVar15;
                            uVar19 = 0;
                            if (!bVar11 || uVar26 == 0) {
                              uVar19 = puVar27[8];
                            }
                            if (bVar11) {
                              uVar26 = 0xffffffffffffffff;
                            }
                            uVar17 = uVar15;
                            if (!CARRY8(uVar26,~uVar19) && !CARRY8(uVar26 + ~uVar19,(ulong)bVar11)
                                || uVar26 == uVar19 + !bVar11) {
                              if ((uVar31 & uVar25 & (puVar27[8] ^ 0xffffffffffffffff)) != 0) {
                                uVar31 = 0;
                              }
                              uVar17 = __arch_copy_from_user(puVar16,uVar31,uVar15);
                            }
                            if (uVar17 != 0) goto LAB_ffffff8008bad2c8;
                            uVar15 = 0;
                          }
                          else {
                            uVar31 = msm_sensor_get_pw_settings_compat(puVar16,uVar31,uVar24);
                            uVar15 = uVar31 & 0xffffffff;
                            iVar12 = (int)uVar31;
joined_r0xffffff8008bad9c8/*msm_sensor_driver_probe+0xe30*/:
                            if (iVar12 < 0) goto LAB_ffffff8008badb3c;
                          }
                          uVar23 = uRamffffff8009add628;
                          *(undefined8 **)(lVar29 + 200) = puVar16;
                          *(short *)(lVar29 + 0xd0) = (short)uVar24;
                          puVar20 = (undefined2 *)kmem_cache_alloc_trace(uVar23,0x14080c0,0x10);
                          if (puVar20 == (undefined2 *)0x0) goto LAB_ffffff8008bacff8;
                          *(undefined2 **)(*(long *)(lVar30 + 0x18) + 0x80) = puVar20;
                          uVar9 = *(undefined2 *)(s + 0xa4);
                          uVar10 = *(undefined2 *)(s + 0xb0);
                          uVar6 = *(undefined4 *)(s + 0xb2);
                          *(char **)(puVar20 + 4) = s + 0xb8;
                          *puVar20 = uVar9;
                          puVar20[1] = uVar10;
                          *(undefined4 *)(puVar20 + 2) = uVar6;
                          if (*(long *)(lVar30 + 0xb60) == 0) {
                            pcVar22 = (char *)0x0;
                            pcVar21 = (char *)0xffffff8009a302aa/*<KERN_3>"failed: sensor_i2c_client %pK"*/;
LAB_ffffff8008badb10:
                            printk(pcVar21,pcVar22);
                            uVar15 = 0xffffffea;
                          }
                          else {
                            *(undefined4 *)(*(long *)(lVar30 + 0xb60) + 0x20) =
                                 *(undefined4 *)(s + 0xac);
                            lVar29 = *(long *)(lVar30 + 0xb60);
                            if (*(long *)(lVar29 + 8) != 0) {
                              *(undefined2 *)(*(long *)(lVar29 + 8) + 2) = *puVar20;
                              lVar29 = *(long *)(lVar30 + 0xb60);
                            }
                            lVar29 = *(long *)(lVar29 + 0x10);
                            if (lVar29 != 0) {
                              *(undefined4 *)(lVar29 + 0x10) = *(undefined4 *)(lVar30 + 0xb58);
                              uVar8 = *(ushort *)(s + 0xa4);
                              *(undefined4 *)(lVar29 + 0x1c) = 3;
                              *(ushort *)(lVar29 + 0x14) = uVar8 >> 1;
                              *(undefined4 *)(lVar29 + 0xc) = *(undefined4 *)(s + 0xa8);
                              lVar29 = *(long *)(lVar30 + 0x18);
                              uVar14 = msm_camera_fill_vreg_params
                                                 (*(undefined8 *)(lVar29 + 0xe0),
                                                  *(undefined4 *)(lVar29 + 0xe8),
                                                  *(undefined8 *)(lVar29 + 0xb8),
                                                  *(undefined2 *)(lVar29 + 0xc0));
                              if ((int)uVar14 < 0) {
                                pcVar22 = (char *)0xffffff8009a302e3/*<KERN_3>"failed: msm_camera_get_dt_power_setting_data rc %d"*/;
                              }
                              else {
                                lVar29 = *(long *)(lVar30 + 0x18);
                                uVar14 = msm_camera_fill_vreg_params
                                                   (*(undefined8 *)(lVar29 + 0xe0),
                                                    *(undefined4 *)(lVar29 + 0xe8),
                                                    *(undefined8 *)(lVar29 + 200),
                                                    *(undefined2 *)(lVar29 + 0xd0));
                                if (-1 < (int)uVar14) goto LAB_ffffff8008bad364;
                                pcVar22 = (char *)0xffffff8009a30318/*<KERN_3>"failed: msm_camera_fill_vreg_params for PDOWN rc %d"*/;
                              }
                              uVar15 = (ulong)uVar14;
                              printk(pcVar22,uVar15);
                              goto LAB_ffffff8008bad78c;
                            }
                            pcVar22 = (char *)0x0;
                            pcVar21 = (char *)0xffffff8009a302ca/*<KERN_3>"failed: cci_client %pK"*/;
LAB_ffffff8008badb28:
                            printk(pcVar21,pcVar22);
                          }
                          goto LAB_ffffff8008bad78c;
                        }
                        pcVar22 = (char *)0xffffff8009a30426/*<KERN_3>"failed: invalid size_down %d"*/;
                        goto LAB_ffffff8008bad2fc;
                      }
LAB_ffffff8008badb3c:
                      pcVar22 = (char *)0xffffff8009a302a1/*<KERN_3>"failed"*/;
                    }
                    printk(pcVar22);
                    kfree(puVar16);
                  }
                }
                else {
LAB_ffffff8008bad2f0:
                  pcVar22 = (char *)0xffffff8009a303df/*<KERN_3>"failed: invalid power_setting size_up = %d\n"*/;
LAB_ffffff8008bad2fc:
                  printk(pcVar22,uVar24);
                }
LAB_ffffff8008bad300:
                printk((char *)0xffffff8009a302a1/*<KERN_3>"failed"*/);
                printk((char *)0xffffff8009a302a1/*<KERN_3>"failed"*/);
                uVar15 = 0xffffffea;
              }
            }
          }
          else {
            lVar32 = 0;
            do {
              iVar12 = strcmp(*(char **)(lVar29 + 0x28 + lVar32 * 8),s);
              if (iVar12 == 0) goto LAB_ffffff8008bad1a4;
              lVar32 = lVar32 + 1;
            } while (lVar32 < *(int *)(lVar29 + 0x78));
            printk((char *)0xffffff8009a301e2/*<KERN_3>"%s:%s is not support on this board\n"*/,0xffffff8009a300fe/*"msm_sensor_driver_probe"*/,s);
            uVar15 = 0;
          }
        }
      }
      else {
        printk((char *)0xffffff8009a30196/*<KERN_3>"failed: invalid camera id %d max %d"*/,(ulong)uVar14,0xc);
        uVar15 = 0xffffffea;
      }
    }
    else {
LAB_ffffff8008bacf88:
      printk((char *)0xffffff8009a30116/*<KERN_3>"failed: name len greater than 32.\n"*/);
      uVar24 = strlen(s);
      uVar15 = strlen(s + 0x20);
      printk((char *)0xffffff8009a3013b/*<KERN_3>"sensor name len:%zu, eeprom name len: %zu.\n"*/,uVar24,uVar15);
      uVar24 = strlen(s + 0x40);
      uVar15 = strlen(s + 0x60);
      printk((char *)0xffffff8009a30169/*<KERN_3>"actuator name len: %zu, ois name len:%zu.\n"*/,uVar24,uVar15);
      uVar15 = 0xffffffea;
    }
  }
LAB_ffffff8008bacff8:
  kfree(*(undefined8 *)(s + 0xb8));
  uVar24 = kfree(s);
LAB_ffffff8008bad008:
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar24);
  }
  return uVar15;
}


