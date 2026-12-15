/* dsi_panel_get_mode @ 0xffffff800879e968/*dsi_panel_get_mode*/ body ffffff800879e968-ffffff800879fda3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong dsi_panel_get_mode(long param_1,int param_2,uint *param_3,uint param_4)

{
  int iVar1;
  long *plVar2;
  undefined8 *puVar3;
  uint *puVar4;
  uint *puVar5;
  uint *puVar6;
  uint *puVar7;
  uint *puVar8;
  uint *puVar9;
  undefined4 uVar10;
  int iVar11;
  uint uVar12;
  uint uVar13;
  byte bVar14;
  int iVar15;
  uint uVar16;
  int iVar17;
  uint uVar18;
  undefined4 *puVar19;
  long lVar20;
  long lVar21;
  uint *puVar22;
  uint *puVar23;
  char *pcVar24;
  undefined8 *puVar25;
  long lVar26;
  long lVar27;
  ulong uVar28;
  undefined8 uVar29;
  uint uVar30;
  int iVar31;
  undefined4 *puVar32;
  undefined8 *puVar33;
  ulong uVar34;
  long lVar35;
  uint uVar36;
  long lVar37;
  byte *pbVar38;
  undefined4 uStack_94;
  ulong uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  uint uStack_78;
  undefined4 uStack_74;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  if ((param_1 == 0) || (param_3 == (uint *)0x0)) {
    uVar16 = printk((char *)0xffffff800999ad31/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid params\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xeed);
    uVar28 = (ulong)uVar16;
    uVar34 = 0xffffffea;
    goto LAB_ffffff800879eb58;
  }
  mutex_lock(param_1 + 0x340);
  plVar2 = (long *)(param_1 + 0x5a0);
  puVar19 = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add640,0x14080c0,0x370);
  *(undefined4 **)(param_3 + 0x20) = puVar19;
  if (puVar19 == (undefined4 *)0x0) {
    lVar37 = 0;
    uVar34 = 0xfffffff4;
  }
  else {
    lVar20 = (**(code **)(param_1 + 0x5e0))(*(undefined8 *)(param_1 + 0x5a0),0xffffff800999aedd/*"qcom,mdss-dsi-display-timings"*/);
    if (lVar20 == 0) {
      printk((char *)0xffffff800999aefb/*<KERN_3>"msm-dsi-panel:[%s:%d] no display timing nodes defined\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xeff);
    }
    else {
      iVar15 = (**(code **)(param_1 + 0x5e8))();
      if ((iVar15 != 0) && (iVar15 < 6)) {
        lVar37 = *(long *)(param_1 + 0x5a0);
        lVar21 = (**(code **)(param_1 + 0x5f8))(lVar20,0);
        if (lVar21 == 0) {
          uVar34 = 0;
        }
        else {
          puVar3 = (undefined8 *)(param_1 + 0x5c0);
          uVar34 = 0;
          puVar4 = param_3 + 0xe;
          iVar15 = 0;
          puVar5 = param_3 + 0xb;
          puVar6 = param_3 + 6;
          puVar7 = param_3 + 7;
          puVar8 = param_3 + 9;
          puVar9 = param_3 + 8;
          do {
            if (iVar15 == param_2) {
              *plVar2 = lVar21;
              uStack_90 = 0;
              uStack_94 = 0;
              uVar16 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b98c/*"FrameRate"*/);
              uStack_78 = 0;
              uStack_88 = 0;
              uStack_80 = 0;
              puVar22 = (uint *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,8);
              puVar23 = (uint *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,8);
              pcVar24 = _saved_command_line;
              uVar34 = strlen(_saved_command_line);
              _cmdline_panel_size = (char *)strnstr(pcVar24,0xffffff800999da37/*"panel_size="*/,uVar34);
              if ((((_cmdline_panel_size != (char *)0x0) &&
                   (strncpy((char *)&uStack_88,_cmdline_panel_size,0x14), puVar22 != (uint *)0x0))
                  && (puVar23 != (uint *)0x0)) && ((byte)uStack_88 != 0)) {
                uVar18 = 0;
                pbVar38 = (byte *)&uStack_88;
                bVar14 = (byte)uStack_88;
                do {
                  if ((byte)(bVar14 - 0x30) < 10) {
                    uVar36 = 0;
                    do {
                      uVar30 = (uint)bVar14;
                      pbVar38 = pbVar38 + 1;
                      bVar14 = *pbVar38;
                      uVar36 = (uVar36 * 10 + uVar30) - 0x30;
                    } while (bVar14 - 0x30 < 10);
                    printk((char *)0xffffff800999df51/*"NO%d:%d\n"*/,(ulong)(uVar18 + 1),(ulong)uVar36);
                    if (uVar18 == 0) {
                      uVar18 = 1;
                      *puVar22 = uVar36;
                    }
                    else if (uVar18 == 1) {
                      *puVar23 = uVar36;
                      uVar18 = 2;
                    }
                    else {
                      uVar18 = uVar18 + 1;
                    }
                  }
                  else {
                    pbVar38 = pbVar38 + 1;
                  }
                  bVar14 = *pbVar38;
                } while (bVar14 != 0);
              }
              lVar35 = *(long *)(param_3 + 0x20);
              iVar17 = (**(code **)(param_1 + 0x5b8))
                                 (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999da43/*"qcom,mdss-dsi-panel-clockrate"*/,&uStack_90);
              if (iVar17 == -0x4b) {
                uStack_90 = 0;
                iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999da43/*"qcom,mdss-dsi-panel-clockrate"*/,&uStack_90);
              }
              uVar34 = uStack_90;
              if (iVar17 != 0) {
                uVar34 = 0;
              }
              *(ulong *)(param_3 + 0xc) = uVar34;
              *(ulong *)(*(long *)(param_3 + 0x20) + 0x260) = uVar34;
              iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999da61/*"qcom,mdss-mdp-transfer-time-us"*/,puVar4);
              if (iVar17 == 0) {
                uVar18 = *puVar4;
              }
              else {
                uVar18 = 14000;
                *puVar4 = 14000;
              }
              *(uint *)(*(long *)(param_3 + 0x20) + 600) = uVar18;
              iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999da80/*"qcom,mdss-dsi-overlap-pixels"*/,&uStack_94);
              uVar10 = uStack_94;
              if (iVar17 != 0) {
                uVar10 = 0;
              }
              *(undefined4 *)(lVar35 + 0x268) = uVar10;
              if (uVar16 < 0x1f) {
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999da9d/*"qcom,mdss-dsi-panel-framerate"*/,puVar5);
                if (uVar16 == 0) goto LAB_ffffff800879ee3c;
                uVar34 = (ulong)uVar16;
                pcVar24 = (char *)0xffffff800999dabb/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-framerate, rc=%d\n"*/;
                uVar29 = 0x3df;
LAB_ffffff800879f130:
                printk(pcVar24,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar29,uVar34);
                if ((int)uVar34 == 0) goto LAB_ffffff800879f13c;
                uVar29 = 0xf15;
                pcVar24 = (char *)0xffffff800999afe2/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel timing, rc=%d\n"*/;
              }
              else {
                *puVar5 = uVar16;
LAB_ffffff800879ee3c:
                uVar16 = *puVar22;
                if ((((int)uVar16 < 0x781) && (puVar22 != (uint *)0x0)) &&
                   ((0 < (int)uVar16 && (_cmdline_panel_size != (char *)0x0)))) {
                  *param_3 = uVar16;
                  pcVar24 = (char *)0xffffff800999dbbc/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use dynamic panel width(%d)\n"*/;
                  uVar29 = 0x3f7;
                }
                else {
                  uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999db1f/*"qcom,mdss-dsi-panel-width"*/,param_3);
                  if (uVar16 != 0) {
                    uVar34 = (ulong)uVar16;
                    pcVar24 = (char *)0xffffff800999db39/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-width, rc=%d\n"*/;
                    uVar29 = 0x3f1;
                    goto LAB_ffffff800879f130;
                  }
                  uVar16 = *param_3;
                  pcVar24 = (char *)0xffffff800999db82/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use defaul panel width(%d)\n"*/;
                  uVar29 = 0x3f4;
                }
                printk(pcVar24,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar29,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar29,(ulong)uVar16);
                _zxw_width = *param_3;
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dbf7/*"qcom,mdss-dsi-h-front-porch"*/,param_3 + 3);
                if (uVar16 != 0) {
                  uVar34 = (ulong)uVar16;
                  pcVar24 = (char *)0xffffff800999dc13/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-front-porch, rc=%d\n"*/;
                  uVar29 = 0x401;
                  goto LAB_ffffff800879f130;
                }
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dc5e/*"qcom,mdss-dsi-h-back-porch"*/,param_3 + 1);
                if (uVar16 != 0) {
                  uVar34 = (ulong)uVar16;
                  pcVar24 = (char *)0xffffff800999dc79/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-back-porch, rc=%d\n"*/;
                  uVar29 = 0x40a;
                  goto LAB_ffffff800879f130;
                }
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dcc3/*"qcom,mdss-dsi-h-pulse-width"*/,param_3 + 2);
                if (uVar16 != 0) {
                  uVar34 = (ulong)uVar16;
                  pcVar24 = (char *)0xffffff800999dcdf/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-pulse-width, rc=%d\n"*/;
                  uVar29 = 0x413;
                  goto LAB_ffffff800879f130;
                }
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dd2a/*"qcom,mdss-dsi-h-sync-skew"*/,param_3 + 4);
                if (uVar16 != 0) {
                  printk((char *)0xffffff800999dd44/*<KERN_3>"msm-dsi-panel:[%s:%d] qcom,mdss-dsi-h-sync-skew is not defined, rc=%d\n"*/,0xffffff800999db08/*"dsi_panel_parse_timing"*/,0x41a,(ulong)uVar16);
                }
                uVar16 = *puVar23;
                if ((((int)uVar16 < 0x781) && (puVar23 != (uint *)0x0)) &&
                   ((0 < (int)uVar16 && (_cmdline_panel_size != (char *)0x0)))) {
                  pcVar24 = (char *)0xffffff800999de2d/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use dynamic panel height(%d)\n"*/;
                  uVar29 = 0x433;
                  *puVar6 = uVar16;
                }
                else {
                  uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dd8d/*"qcom,mdss-dsi-panel-height"*/,puVar6);
                  if (uVar16 != 0) {
                    uVar34 = (ulong)uVar16;
                    pcVar24 = (char *)0xffffff800999dda8/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-height, rc=%d\n"*/;
                    uVar29 = 0x42d;
                    goto LAB_ffffff800879f130;
                  }
                  uVar16 = *puVar6;
                  pcVar24 = (char *)0xffffff800999ddf2/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use defaul panel height(%d)\n"*/;
                  uVar29 = 0x430;
                }
                printk(pcVar24,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar29,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar29,(ulong)uVar16);
                _zxw_height = *puVar6;
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999de69/*"qcom,mdss-dsi-v-back-porch"*/,puVar7);
                if (uVar16 != 0) {
                  uVar34 = (ulong)uVar16;
                  pcVar24 = (char *)0xffffff800999de84/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-back-porch, rc=%d\n"*/;
                  uVar29 = 0x43c;
                  goto LAB_ffffff800879f130;
                }
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999dece/*"qcom,mdss-dsi-v-front-porch"*/,puVar8);
                if (uVar16 != 0) {
                  uVar34 = (ulong)uVar16;
                  pcVar24 = (char *)0xffffff800999de84/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-back-porch, rc=%d\n"*/;
                  uVar29 = 0x444;
                  goto LAB_ffffff800879f130;
                }
                uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999deea/*"qcom,mdss-dsi-v-pulse-width"*/,puVar9);
                uVar34 = (ulong)uVar16;
                if (uVar16 != 0) {
                  pcVar24 = (char *)0xffffff800999df06/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-pulse-width, rc=%d\n"*/;
                  uVar29 = 0x44c;
                  goto LAB_ffffff800879f130;
                }
                UpdateLt8912bTiming(param_3);
LAB_ffffff800879f13c:
                lVar35 = *(long *)(param_3 + 0x20);
                if (lVar35 == 0) {
LAB_ffffff800879fd78:
                  uVar34 = 0xffffffea;
                }
                else {
                  *(undefined1 *)(lVar35 + 0x348) = 0;
                  pcVar24 = (char *)(**(code **)(param_1 + 0x5b0))
                                              (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999df5a/*"qcom,compression-mode"*/,0
                                              );
                  if ((pcVar24 == (char *)0x0) ||
                     (iVar17 = strcmp(pcVar24,(char *)0xffffff800998c31e/*"dsc"*/), iVar17 != 0)) {
                    if (*(char *)(lVar35 + 0x348) != '\0') goto LAB_ffffff800879f188;
                    goto LAB_ffffff800879f414;
                  }
                  *(undefined1 *)(lVar35 + 0x348) = 1;
LAB_ffffff800879f188:
                  iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999df70/*"qcom,mdss-dsc-version"*/,&uStack_88);
                  if (iVar17 == 0) {
                    *(char *)(lVar35 + 0x278) = (char)uStack_88;
                    if (((uint)uStack_88 & 0xff) == 0x11) goto LAB_ffffff800879f1c8;
                    uVar29 = 0xaff;
                    pcVar24 = (char *)0xffffff800999df86/*<KERN_3>"msm-dsi-panel:[%s:%d] %s: DSC version:%d not supported\n"*/;
LAB_ffffff800879fd68:
                    printk(pcVar24,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,uVar29,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/);
                    goto LAB_ffffff800879fd78;
                  }
                  *(undefined1 *)(lVar35 + 0x278) = 0x11;
LAB_ffffff800879f1c8:
                  iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999dfdb/*"qcom,mdss-dsc-scr-version"*/,&uStack_88);
                  if (iVar17 == 0) {
                    *(char *)(lVar35 + 0x279) = (char)uStack_88;
                    if (1 < ((uint)uStack_88 & 0xff)) {
                      uVar29 = 0xb0e;
                      pcVar24 = (char *)0xffffff800999dff5/*<KERN_3>"msm-dsi-panel:[%s:%d] %s: DSC scr version:%d not supported\n"*/;
                      goto LAB_ffffff800879fd68;
                    }
                  }
                  else {
                    *(undefined1 *)(lVar35 + 0x279) = 0;
                  }
                  uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999e033/*"qcom,mdss-dsc-slice-height"*/,&uStack_88);
                  if (uVar16 == 0) {
                    *(uint *)(lVar35 + 0x284) = (uint)uStack_88;
                    uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999e092/*"qcom,mdss-dsc-slice-width"*/,&uStack_88);
                    if (uVar16 == 0) {
                      *(uint *)(lVar35 + 0x288) = (uint)uStack_88;
                      uVar16 = *param_3;
                      iVar17 = 0;
                      if ((uint)uStack_88 != 0) {
                        iVar17 = (int)uVar16 / (int)(uint)uStack_88;
                      }
                      if (uVar16 != iVar17 * (uint)uStack_88) {
                        printk((char *)0xffffff800999e0ef/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid slice width for the intf width:%d slice width:%d\n"*/,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,0xb25,(ulong)uVar16);
                        goto LAB_ffffff800879fd78;
                      }
                      *(uint *)(lVar35 + 0x280) = uVar16;
                      *(uint *)(lVar35 + 0x27c) = *puVar6;
                      uVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e141/*"qcom,mdss-dsc-slice-per-pkt"*/,&uStack_88);
                      if (uVar18 == 0) {
                        if (1 < (uint)uStack_88 - 1) {
                          printk((char *)0xffffff800999e1a2/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid dsc slice-per-pkt:%d\n"*/,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,0xb32);
LAB_ffffff800879f414:
                          uVar16 = (**(code **)(param_1 + 0x600))
                                             (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999e2c8/*"qcom,display-topology"*/);
                          if ((((int)uVar16 < 1) || (0xf < (int)uVar16)) || (uVar16 % 3 != 0)) {
                            uVar34 = 0xffffffea;
                            printk((char *)0xffffff800999e2de/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid topology list for the panel, rc = %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xb91,0xffffffea);
                          }
                          else {
                            puVar25 = (undefined8 *)__kmalloc((ulong)uVar16 << 2,0x14080c0);
                            if (puVar25 == (undefined8 *)0x0) {
                              uVar34 = 0xfffffff4;
                            }
                            else {
                              uVar18 = (**(code **)(param_1 + 0x5d0))
                                                 (*(undefined8 *)(param_1 + 0x5a0),
                                                  0xffffff800999e2c8/*"qcom,display-topology"*/,puVar25,(ulong)uVar16);
                              if (uVar18 == 0) {
                                uVar18 = uVar16 & 0xff;
                                lVar35 = __kmalloc(((ulong)uVar18 / 3) * 0xc,0x14080c0);
                                if (lVar35 == 0) {
                                  uVar34 = 0xfffffff4;
                                }
                                else {
                                  if (2 < (uVar16 & 0xff)) {
                                    uVar34 = 0;
                                    puVar32 = (undefined4 *)(lVar35 + 8);
                                    puVar33 = puVar25;
                                    do {
                                      uVar29 = *puVar33;
                                      uVar34 = uVar34 + 1;
                                      uVar10 = *(undefined4 *)(puVar33 + 1);
                                      puVar33 = (undefined8 *)((long)puVar33 + 0xc);
                                      *(undefined8 *)(puVar32 + -2) = uVar29;
                                      *puVar32 = uVar10;
                                      puVar32 = puVar32 + 3;
                                    } while (uVar34 < (ulong)uVar18 / 3);
                                  }
                                  if (((int)param_4 < 0) || (uVar18 / 3 <= param_4)) {
                                    uVar16 = (*(code *)*puVar3)(*plVar2,0xffffff800999e3d2/*"qcom,default-topology-index"*/,
                                                                &uStack_88);
                                    if (uVar16 == 0) {
                                      if ((uint)uStack_88 < uVar18 / 3) {
                                        puVar22 = (uint *)(lVar35 + (uStack_88 & 0xffffffff) * 0xc);
                                        printk((char *)0xffffff800999e47a/*<KERN_6>"msm-dsi-panel:[%s:%d] default topology: lm: %d comp_enc:%d intf: %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xbcb,
                                               (ulong)*puVar22,(ulong)puVar22[1],(ulong)puVar22[2]);
                                        uVar16 = (uint)uStack_88;
                                        goto LAB_ffffff800879f57c;
                                      }
                                      pcVar24 = (char *)0xffffff800999e42d/*<KERN_3>"msm-dsi-panel:[%s:%d] default topology is specified is not valid, rc = %d\n"*/;
                                      uVar29 = 0xbc4;
                                      uVar34 = 0xffffffea;
                                    }
                                    else {
                                      uVar34 = (ulong)uVar16;
                                      pcVar24 = (char *)0xffffff800999e3ee/*<KERN_3>"msm-dsi-panel:[%s:%d] no default topology selected, rc = %d\n"*/;
                                      uVar29 = 0xbbd;
                                    }
                                    printk(pcVar24,0xffffff800999e324/*"dsi_panel_parse_topology"*/,uVar29,uVar34);
                                  }
                                  else {
                                    puVar22 = (uint *)(lVar35 + (ulong)param_4 * 0xc);
                                    printk((char *)0xffffff800999e385/*<KERN_6>"msm-dsi-panel:[%s:%d] override topology: cfg:%d lm:%d comp_enc:%d intf:%d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xbb5,
                                           (ulong)param_4,(ulong)*puVar22,(ulong)puVar22[1],
                                           (ulong)puVar22[2]);
                                    uStack_88 = CONCAT44(uStack_88._4_4_,param_4);
                                    uVar16 = param_4;
LAB_ffffff800879f57c:
                                    memcpy(puVar19 + 0x9b,(void *)(lVar35 + (ulong)uVar16 * 0xc),0xc
                                          );
                                    uVar34 = 0;
                                  }
                                  kfree(lVar35);
                                }
                              }
                              else {
                                uVar34 = (ulong)uVar18;
                                printk((char *)0xffffff800999e33d/*<KERN_3>"msm-dsi-panel:[%s:%d] unable to read the display topologies, rc = %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xb9e,uVar34);
                              }
                              kfree(puVar25);
                              if ((int)uVar34 == 0) {
                                uVar34 = 0;
                                puVar32 = puVar19;
                                do {
                                  *puVar32 = (int)uVar34;
                                  puVar32[2] = 0;
                                  if (uVar34 == 0x11) {
                                    lVar35 = kmem_cache_alloc_trace
                                                       (uRamffffff8009add628,0x14080c0,0x38);
                                    *(long *)(puVar19 + 0x6a) = lVar35;
                                    if (lVar35 == 0) {
                                      printk((char *)0xffffff800999e4da/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to allocate cmd set %d, rc = %d\n"*/,0xffffff800999e4c1/*"dsi_panel_parse_cmd_sets"*/,0x84d,
                                             0x11,0xfffffff4);
                                      puVar19[0x67] = 0;
                                    }
                                    else {
                                      puVar32[2] = 1;
                                      puVar19[0x67] = 0;
                                    }
                                  }
                                  else {
                                    dsi_panel_parse_cmd_sets_sub(puVar32,uVar34 & 0xffffffff,plVar2)
                                    ;
                                  }
                                  uVar34 = uVar34 + 1;
                                  puVar32 = puVar32 + 6;
                                } while (uVar34 != 0x18);
                                lVar35 = *(long *)(param_3 + 0x20);
                                uStack_88 = 0;
                                iVar17 = (**(code **)(param_1 + 0x5d0))
                                                   (*(undefined8 *)(param_1 + 0x5a0),
                                                    0xffffff800999e51a/*"qcom,mdss-dsi-panel-jitter"*/,&uStack_88,2);
                                if (iVar17 == 0) {
                                  uVar16 = 0;
                                  if (uStack_88._4_4_ != 0) {
                                    uVar16 = (uint)uStack_88 / uStack_88._4_4_;
                                  }
                                  if (9 < (ulong)uVar16 - 1) goto LAB_ffffff800879f738;
                                  *(uint *)(lVar35 + 0x24c) = (uint)uStack_88;
                                  *(uint *)(lVar35 + 0x250) = uStack_88._4_4_;
                                }
                                else {
LAB_ffffff800879f738:
                                  *(undefined8 *)(lVar35 + 0x24c) = 0x100000002;
                                }
                                puVar22 = (uint *)(lVar35 + 0x254);
                                iVar17 = (*(code *)*puVar3)(*plVar2,0xffffff800999e535/*"qcom,mdss-dsi-panel-prefill-lines"*/,puVar22);
                                if (iVar17 == 0) {
                                  uVar16 = 0x19;
                                  if (*puVar7 + *puVar6 + *puVar9 + *puVar8 <= *puVar22)
                                  goto LAB_ffffff800879f7c4;
                                }
                                else {
                                  uVar16 = *puVar9 + *puVar7 + *puVar8;
LAB_ffffff800879f7c4:
                                  *puVar22 = uVar16;
                                }
                                lVar35 = *(long *)(param_3 + 0x20);
                                if (lVar35 == 0) {
LAB_ffffff800879fc94:
                                  uVar29 = 0xf34;
                                  pcVar24 = (char *)0xffffff800999b099/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel phy timings, rc=%d\n"*/;
                                  uVar34 = 0xffffffea;
                                  goto LAB_ffffff800879fd88;
                                }
                                iVar17 = *(int *)(param_1 + 0x414);
                                lVar26 = (**(code **)(param_1 + 0x5b0))
                                                   (*(undefined8 *)(param_1 + 0x5a0),
                                                    0xffffff800999e557/*"qcom,mdss-dsi-panel-phy-timings"*/,&uStack_88);
                                if (lVar26 != 0) {
                                  lVar27 = __kmalloc((uStack_88 & 0xffffffff) << 2,0x14080c0);
                                  *(long *)(lVar35 + 0x240) = lVar27;
                                  if (lVar27 == 0) goto LAB_ffffff800879fc94;
                                  if ((uint)uStack_88 == 0) {
                                    iVar31 = 0;
                                  }
                                  else {
                                    uVar34 = 0;
                                    while( true ) {
                                      *(uint *)(lVar27 + uVar34 * 4) =
                                           (uint)*(byte *)(lVar26 + uVar34);
                                      uVar34 = uVar34 + 1;
                                      iVar31 = (uint)uStack_88;
                                      if ((uStack_88 & 0xffffffff) <= uVar34) break;
                                      lVar27 = *(long *)(lVar35 + 0x240);
                                    }
                                  }
                                  *(int *)(lVar35 + 0x248) = iVar31;
                                }
                                if (iVar17 == 1) {
                                  if (((char)param_3[0x10] == '\0') ||
                                     (*(long *)(param_3 + 0x12) == 0)) {
                                    uVar34 = (ulong)*param_3;
                                  }
                                  else {
                                    uVar34 = (ulong)*(int *)(*(long *)(param_3 + 0x12) + 0x28);
                                  }
                                  uVar16 = *puVar6;
                                  uVar18 = 0;
                                  if (*(uint *)(lVar35 + 600) != 0) {
                                    uVar18 = 1000000 / *(uint *)(lVar35 + 600);
                                  }
                                }
                                else {
                                  if (((char)param_3[0x10] == '\0') ||
                                     (*(long *)(param_3 + 0x12) == 0)) {
                                    uVar34 = (ulong)*param_3;
                                  }
                                  else {
                                    uVar34 = (ulong)*(int *)(*(long *)(param_3 + 0x12) + 0x28);
                                  }
                                  uVar16 = *puVar7 + *puVar6 + *puVar9 + *puVar8;
                                  uVar18 = *puVar5;
                                  uVar34 = uVar34 + param_3[1] + (ulong)param_3[2] +
                                           (ulong)param_3[3];
                                }
                                lVar35 = *(long *)(param_3 + 0x20);
                                param_3[0x1c] =
                                     (uint)(((ulong)uVar16 * (ulong)uVar18 * uVar34) / 1000);
                                if (lVar35 == 0) {
                                  printk((char *)0xffffff800999e577/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid arguments\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc0f);
                                  uVar34 = 0xffffffea;
LAB_ffffff800879fb70:
                                  printk((char *)0xffffff800999b0db/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to partial update caps, rc=%d\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf3a,uVar34)
                                  ;
                                }
                                else {
                                  memset((void *)(lVar35 + 0x34c),0,0x20);
                                  pcVar24 = (char *)(**(code **)(param_1 + 0x5b0))
                                                              (*(undefined8 *)(param_1 + 0x5a0),
                                                               0xffffff800999e5c6/*"qcom,partial-update-enabled"*/,0);
                                  if (pcVar24 == (char *)0x0) {
                                    printk((char *)0xffffff800999e641/*<KERN_6>"msm-dsi-panel:[%s:%d] partial update disabled as the property is not set\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc25);
                                    uVar34 = 0;
                                  }
                                  else {
                                    iVar17 = strcmp(pcVar24,(char *)0xffffff800999e5e2/*"dual_roi"*/);
                                    if (iVar17 == 0) {
                                      *(undefined4 *)(lVar35 + 0x350) = 2;
LAB_ffffff800879f9fc:
                                      bVar14 = (**(code **)(param_1 + 0x5c8))
                                                         (*(undefined8 *)(param_1 + 0x5a0),
                                                          0xffffff800999e68d/*"qcom,partial-update-roi-merge"*/);
                                      *(byte *)(lVar35 + 0x34d) = bVar14 & 1;
                                      *(bool *)(lVar35 + 0x34c) = *(int *)(lVar35 + 0x350) != 0;
                                      printk((char *)0xffffff800999e6ab/*<KERN_6>"msm-dsi-panel:[%s:%d] partial update num_rois=%d enabled=%d\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc2f);
                                      if (*(char *)(lVar35 + 0x34c) != '\0') {
                                        uStack_90 = uStack_90 & 0xffffffff00000000;
                                        memset((void *)(lVar35 + 0x354),0,0x18);
                                        lVar26 = (**(code **)(param_1 + 0x5f0))
                                                           (*(undefined8 *)(param_1 + 0x5a0),
                                                            0xffffff800999e6ea/*"qcom,panel-roi-alignment"*/,&uStack_90);
                                        iVar17 = (int)uStack_90 >> 2;
                                        uStack_90 = CONCAT44(uStack_90._4_4_,iVar17);
                                        if (lVar26 == 0) {
                                          printk((char *)0xffffff800999e703/*<KERN_3>"msm-dsi-panel:[%s:%d] panel roi alignment not found\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,0xbe8
                                                );
LAB_ffffff800879fb0c:
                                          uVar34 = 0xffffffea;
                                        }
                                        else {
                                          if (iVar17 != 6) {
                                            printk((char *)0xffffff800999e758/*<KERN_3>"msm-dsi-panel:[%s:%d] incorrect roi alignment len %d\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,
                                                   0xbeb);
                                            goto LAB_ffffff800879fb0c;
                                          }
                                          uVar16 = (**(code **)(param_1 + 0x5d0))
                                                             (*(undefined8 *)(param_1 + 0x5a0),
                                                              0xffffff800999e6ea/*"qcom,panel-roi-alignment"*/,&uStack_88,6);
                                          uVar34 = (ulong)uVar16;
                                          if (uVar16 == 0) {
                                            *(uint *)(lVar35 + 0x354) = (uint)uStack_88;
                                            *(uint *)(lVar35 + 0x35c) = uStack_88._4_4_;
                                            *(uint *)(lVar35 + 0x358) = (uint)uStack_80;
                                            *(uint *)(lVar35 + 0x360) = uStack_80._4_4_;
                                            *(uint *)(lVar35 + 0x364) = uStack_78;
                                            *(undefined4 *)(lVar35 + 0x368) = uStack_74;
                                            uVar18 = (uint)uStack_88;
                                            uVar36 = (uint)uStack_80;
                                            uVar30 = uStack_88._4_4_;
                                            uVar12 = uStack_80._4_4_;
                                            uVar13 = uStack_78;
                                            uVar10 = uStack_74;
                                          }
                                          else {
                                            uVar18 = *(uint *)(lVar35 + 0x354);
                                            uVar36 = *(uint *)(lVar35 + 0x358);
                                            uVar30 = *(uint *)(lVar35 + 0x35c);
                                            uVar12 = *(uint *)(lVar35 + 0x360);
                                            uVar13 = *(uint *)(lVar35 + 0x364);
                                            uVar10 = *(undefined4 *)(lVar35 + 0x368);
                                          }
                                          printk((char *)0xffffff800999e790/*<KERN_6>"msm-dsi-panel:[%s:%d] roi alignment: [%d, %d, %d, %d, %d, %d]\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,0xc01
                                                 ,(ulong)uVar18,(ulong)uVar36,(ulong)uVar30,
                                                 (ulong)uVar12,(ulong)uVar13,uVar10);
                                          if (uVar16 == 0) goto LAB_ffffff800879fb8c;
                                        }
                                        memset((void *)(lVar35 + 0x34c),0,0x20);
                                        goto LAB_ffffff800879fb70;
                                      }
                                    }
                                    else {
                                      iVar17 = strcmp(pcVar24,(char *)0xffffff800999e5eb/*"single_roi"*/);
                                      if (iVar17 == 0) {
                                        *(undefined4 *)(lVar35 + 0x350) = 1;
                                        goto LAB_ffffff800879f9fc;
                                      }
                                      printk((char *)0xffffff800999e5f6/*<KERN_6>"msm-dsi-panel:[%s:%d] invalid value for qcom,partial-update-enabled: %s\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc21,
                                             pcVar24);
                                    }
                                    uVar34 = 0;
                                  }
                                }
LAB_ffffff800879fb8c:
                                if ((*(char *)(puVar19 + 0xd2) != '\0') ||
                                   (*(char *)(puVar19 + 0xd3) != '\0')) {
                                  puVar19[0x9a] = 0;
                                }
                                if (*(char *)(param_1 + 0x418) == '\0') {
LAB_ffffff800879fc34:
                                  uVar16 = *(uint *)(param_1 + 0x414);
                                  param_3[0x1d] = uVar16;
                                  if (uVar16 != 0) goto LAB_ffffff800879eba8;
                                }
                                else {
                                  if (*(long *)(param_3 + 0x20) == 0) {
                                    printk((char *)0xffffff800999e577/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid arguments\n"*/,0xffffff800999e7d1/*"dsi_panel_parse_panel_mode_caps"*/,0xc41);
LAB_ffffff800879fc14:
                                    printk((char *)0xffffff800999b119/*<KERN_3>"msm-dsi-panel:[%s:%d] PMS: failed to parse panel mode\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf46);
                                    uVar34 = 0;
                                    goto LAB_ffffff800879fc34;
                                  }
                                  uVar34 = (**(code **)(param_1 + 0x5c8))
                                                     (*(undefined8 *)(param_1 + 0x5a0),
                                                      0xffffff800999af6f/*"qcom,mdss-dsi-video-mode"*/);
                                  uVar28 = (**(code **)(param_1 + 0x5c8))
                                                     (*(undefined8 *)(param_1 + 0x5a0),
                                                      0xffffff800999af88/*"qcom,mdss-dsi-cmd-mode"*/);
                                  if ((uVar28 & 1) != 0) {
                                    uVar34 = 0;
                                    param_3[0x1d] = 1;
                                    goto LAB_ffffff800879eba8;
                                  }
                                  if ((uVar34 & 1) == 0) goto LAB_ffffff800879fc14;
                                  uVar34 = 0;
                                  param_3[0x1d] = 0;
                                }
                                *(undefined4 *)(*(long *)(param_3 + 0x20) + 600) = 0;
                                goto LAB_ffffff800879eba8;
                              }
                            }
                          }
                          uVar29 = 0xf22;
                          pcVar24 = (char *)0xffffff800999b05a/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel topology, rc=%d\n"*/;
                          goto LAB_ffffff800879fd88;
                        }
                        *(uint *)(lVar35 + 0x2b8) = (uint)uStack_88;
                        uVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e1d8/*"qcom,mdss-dsc-bit-per-component"*/,&uStack_88);
                        if (uVar18 == 0) {
                          *(uint *)(lVar35 + 0x2b0) = (uint)uStack_88;
                          uVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e241/*"qcom,mdss-dsc-bit-per-pixel"*/,&uStack_88);
                          if (uVar18 == 0) {
                            *(uint *)(lVar35 + 0x2ac) = (uint)uStack_88;
                            bVar14 = (**(code **)(param_1 + 0x5c8))
                                               (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999e2a2/*"qcom,mdss-dsc-block-prediction-enable"*/)
                            ;
                            iVar17 = *(int *)(lVar35 + 0x288);
                            *(byte *)(lVar35 + 0x2c0) = bVar14 & 1;
                            iVar31 = 0;
                            if (iVar17 != 0) {
                              iVar31 = (int)(iVar17 + (uVar16 - 1)) / iVar17;
                            }
                            *(int *)(lVar35 + 0x2a4) = iVar31;
                            dsi_dsc_populate_static_param(lVar35 + 0x278);
                            iVar17 = *(int *)(lVar35 + 0x288);
                            if (((iVar17 == 0) || ((int)uVar16 < iVar17)) ||
                               (iVar31 = *(int *)(lVar35 + 0x2b8), iVar31 == 0)) {
                              printk((char *)0xffffff800999a872/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid input, intf_width=%d slice_width=%d\n"*/,0xffffff800999a8b7/*"dsi_dsc_pclk_param_calc"*/,0x9f5,
                                     (ulong)uVar16);
                            }
                            else {
                              iVar11 = 0;
                              if (iVar17 != 0) {
                                iVar11 = (int)(iVar17 + (uVar16 - 1)) / iVar17;
                              }
                              iVar17 = *(int *)(lVar35 + 0x2ac) * iVar17;
                              if (iVar11 < iVar31) {
                                iVar31 = 1;
                              }
                              iVar1 = iVar17 + 7;
                              iVar17 = iVar17 + 0xe;
                              if (-1 < iVar1) {
                                iVar17 = iVar1;
                              }
                              iVar17 = iVar17 >> 3;
                              iVar1 = 0;
                              if (iVar31 != 0) {
                                iVar1 = iVar11 / iVar31;
                              }
                              *(int *)(lVar35 + 0x294) = iVar17;
                              *(int *)(lVar35 + 0x290) = iVar1;
                              *(int *)(lVar35 + 0x298) = iVar17 * iVar31;
                              *(int *)(lVar35 + 0x2a0) = (iVar17 * iVar11 + 2) / 3;
                              *(int *)(lVar35 + 0x29c) = (iVar17 * iVar11) % 3;
                            }
                            *(long *)(param_3 + 0x12) = lVar35 + 0x278;
                            *(undefined1 *)(param_3 + 0x10) = 1;
                            goto LAB_ffffff800879f414;
                          }
                          uVar34 = (ulong)uVar18;
                          pcVar24 = (char *)0xffffff800999e25d/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-bit-per-pixel\n"*/;
                          uVar29 = 0xb42;
                        }
                        else {
                          uVar34 = (ulong)uVar18;
                          pcVar24 = (char *)0xffffff800999e1f8/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-bit-per-component\n"*/;
                          uVar29 = 0xb3a;
                        }
                      }
                      else {
                        uVar34 = (ulong)uVar18;
                        pcVar24 = (char *)0xffffff800999e15d/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-per-pkt\n"*/;
                        uVar29 = 0xb2f;
                      }
                    }
                    else {
                      uVar34 = (ulong)uVar16;
                      pcVar24 = (char *)0xffffff800999e0ac/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-width\n"*/;
                      uVar29 = 0xb1d;
                    }
                  }
                  else {
                    uVar34 = (ulong)uVar16;
                    pcVar24 = (char *)0xffffff800999e04e/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-height\n"*/;
                    uVar29 = 0xb16;
                  }
                  printk(pcVar24,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,uVar29);
                }
                uVar29 = 0xf1b;
                pcVar24 = (char *)0xffffff800999b01f/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse dsc params, rc=%d\n"*/;
              }
LAB_ffffff800879fd88:
              printk(pcVar24,0xffffff800999afcf/*"dsi_panel_get_mode"*/,uVar29,uVar34);
              goto LAB_ffffff800879eb40;
            }
LAB_ffffff800879eba8:
            iVar15 = iVar15 + 1;
            lVar21 = (**(code **)(param_1 + 0x5f8))(lVar20,lVar21);
          } while (lVar21 != 0);
        }
        goto LAB_ffffff800879eb4c;
      }
      printk((char *)0xffffff800999af34/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid count of timing nodes: %d\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf06);
    }
    lVar37 = 0;
    uVar34 = 0xffffffea;
LAB_ffffff800879eb40:
    kfree(*(undefined8 *)(param_3 + 0x20));
    param_3[0x20] = 0;
    param_3[0x21] = 0;
  }
LAB_ffffff800879eb4c:
  *plVar2 = lVar37;
  uVar28 = mutex_unlock(param_1 + 0x340);
LAB_ffffff800879eb58:
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar28);
  }
  return uVar34;
}


