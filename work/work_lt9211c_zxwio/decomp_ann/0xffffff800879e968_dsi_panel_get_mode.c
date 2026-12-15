/* dsi_panel_get_mode @ 0xffffff800879e968/*dsi_panel_get_mode*/ body ffffff800879e968-ffffff800879fda3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int dsi_panel_get_mode(long param_1,int param_2,uint *param_3,uint param_4)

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
  undefined4 uVar12;
  undefined4 uVar13;
  undefined4 uVar14;
  undefined4 uVar15;
  undefined4 uVar16;
  byte bVar17;
  int iVar18;
  uint uVar19;
  undefined4 *puVar20;
  long lVar21;
  long lVar22;
  uint *puVar23;
  uint *puVar24;
  undefined8 uVar25;
  undefined8 uVar26;
  long lVar27;
  undefined8 *puVar28;
  long lVar29;
  ulong uVar30;
  uint uVar31;
  undefined4 *puVar32;
  int iVar33;
  undefined8 *puVar34;
  ulong uVar35;
  long lVar36;
  int iVar37;
  uint uVar38;
  long lVar39;
  byte *pbVar40;
  undefined4 uStack_94;
  ulong uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined4 uStack_78;
  undefined4 uStack_74;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  if ((param_1 == 0) || (param_3 == (uint *)0x0)) {
    printk(0xffffff800999ad31/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid params\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xeed);
    iVar18 = -0x16;
    goto LAB_ffffff800879eb58;
  }
  mutex_lock(param_1 + 0x340);
  plVar2 = (long *)(param_1 + 0x5a0);
  puVar20 = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add640,0x14080c0,0x370);
  *(undefined4 **)(param_3 + 0x20) = puVar20;
  if (puVar20 == (undefined4 *)0x0) {
    lVar39 = 0;
    iVar18 = -0xc;
  }
  else {
    lVar21 = (**(code **)(param_1 + 0x5e0))(*(undefined8 *)(param_1 + 0x5a0),0xffffff800999aedd/*"qcom,mdss-dsi-display-timings"*/);
    if (lVar21 == 0) {
      printk(0xffffff800999aefb/*<KERN_3>"msm-dsi-panel:[%s:%d] no display timing nodes defined\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xeff);
    }
    else {
      iVar18 = (**(code **)(param_1 + 0x5e8))();
      if ((iVar18 != 0) && (iVar18 < 6)) {
        lVar39 = *(long *)(param_1 + 0x5a0);
        lVar22 = (**(code **)(param_1 + 0x5f8))(lVar21,0);
        if (lVar22 == 0) {
          iVar18 = 0;
        }
        else {
          puVar3 = (undefined8 *)(param_1 + 0x5c0);
          iVar18 = 0;
          puVar4 = param_3 + 0xe;
          iVar37 = 0;
          puVar5 = param_3 + 0xb;
          puVar6 = param_3 + 6;
          puVar7 = param_3 + 7;
          puVar8 = param_3 + 9;
          puVar9 = param_3 + 8;
          do {
            if (iVar37 == param_2) {
              *plVar2 = lVar22;
              uStack_90 = 0;
              uStack_94 = 0;
              uVar19 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b98c/*"FrameRate"*/);
              uStack_78 = 0;
              uStack_88 = 0;
              uStack_80 = 0;
              puVar23 = (uint *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,8);
              puVar24 = (uint *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,8);
              uVar26 = _saved_command_line;
              uVar25 = strlen(_saved_command_line);
              _cmdline_panel_size = strnstr(uVar26,0xffffff800999da37/*"panel_size="*/,uVar25);
              if ((((_cmdline_panel_size != 0) &&
                   (strncpy(&uStack_88,_cmdline_panel_size,0x14), puVar23 != (uint *)0x0)) &&
                  (puVar24 != (uint *)0x0)) && ((byte)uStack_88 != 0)) {
                iVar18 = 0;
                pbVar40 = (byte *)&uStack_88;
                bVar17 = (byte)uStack_88;
                do {
                  if ((byte)(bVar17 - 0x30) < 10) {
                    uVar38 = 0;
                    do {
                      uVar31 = (uint)bVar17;
                      pbVar40 = pbVar40 + 1;
                      bVar17 = *pbVar40;
                      uVar38 = (uVar38 * 10 + uVar31) - 0x30;
                    } while (bVar17 - 0x30 < 10);
                    printk(0xffffff800999df51/*"NO%d:%d\n"*/,iVar18 + 1,uVar38);
                    if (iVar18 == 0) {
                      iVar18 = 1;
                      *puVar23 = uVar38;
                    }
                    else if (iVar18 == 1) {
                      *puVar24 = uVar38;
                      iVar18 = 2;
                    }
                    else {
                      iVar18 = iVar18 + 1;
                    }
                  }
                  else {
                    pbVar40 = pbVar40 + 1;
                  }
                  bVar17 = *pbVar40;
                } while (bVar17 != 0);
              }
              lVar36 = *(long *)(param_3 + 0x20);
              iVar18 = (**(code **)(param_1 + 0x5b8))
                                 (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999da43/*"qcom,mdss-dsi-panel-clockrate"*/,&uStack_90);
              if (iVar18 == -0x4b) {
                uStack_90 = 0;
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999da43/*"qcom,mdss-dsi-panel-clockrate"*/,&uStack_90);
              }
              uVar35 = uStack_90;
              if (iVar18 != 0) {
                uVar35 = 0;
              }
              *(ulong *)(param_3 + 0xc) = uVar35;
              *(ulong *)(*(long *)(param_3 + 0x20) + 0x260) = uVar35;
              iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999da61/*"qcom,mdss-mdp-transfer-time-us"*/,puVar4);
              if (iVar18 == 0) {
                uVar38 = *puVar4;
              }
              else {
                uVar38 = 14000;
                *puVar4 = 14000;
              }
              *(uint *)(*(long *)(param_3 + 0x20) + 600) = uVar38;
              iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999da80/*"qcom,mdss-dsi-overlap-pixels"*/,&uStack_94);
              uVar10 = uStack_94;
              if (iVar18 != 0) {
                uVar10 = 0;
              }
              *(undefined4 *)(lVar36 + 0x268) = uVar10;
              if (uVar19 < 0x1f) {
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999da9d/*"qcom,mdss-dsi-panel-framerate"*/,puVar5);
                if (iVar18 == 0) goto LAB_ffffff800879ee3c;
                uVar26 = 0xffffff800999dabb/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-framerate, rc=%d\n"*/;
                uVar25 = 0x3df;
LAB_ffffff800879f130:
                printk(uVar26,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar25,iVar18);
                if (iVar18 == 0) goto LAB_ffffff800879f13c;
                uVar25 = 0xf15;
                uVar26 = 0xffffff800999afe2/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel timing, rc=%d\n"*/;
              }
              else {
                *puVar5 = uVar19;
LAB_ffffff800879ee3c:
                uVar19 = *puVar23;
                if ((((int)uVar19 < 0x781) && (puVar23 != (uint *)0x0)) &&
                   ((0 < (int)uVar19 && (_cmdline_panel_size != 0)))) {
                  *param_3 = uVar19;
                  uVar26 = 0xffffff800999dbbc/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use dynamic panel width(%d)\n"*/;
                  uVar25 = 0x3f7;
                }
                else {
                  iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999db1f/*"qcom,mdss-dsi-panel-width"*/,param_3);
                  if (iVar18 != 0) {
                    uVar26 = 0xffffff800999db39/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-width, rc=%d\n"*/;
                    uVar25 = 0x3f1;
                    goto LAB_ffffff800879f130;
                  }
                  uVar19 = *param_3;
                  uVar26 = 0xffffff800999db82/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use defaul panel width(%d)\n"*/;
                  uVar25 = 0x3f4;
                }
                printk(uVar26,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar25,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar25,uVar19);
                _zxw_width = *param_3;
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dbf7/*"qcom,mdss-dsi-h-front-porch"*/,param_3 + 3);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999dc13/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-front-porch, rc=%d\n"*/;
                  uVar25 = 0x401;
                  goto LAB_ffffff800879f130;
                }
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dc5e/*"qcom,mdss-dsi-h-back-porch"*/,param_3 + 1);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999dc79/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-back-porch, rc=%d\n"*/;
                  uVar25 = 0x40a;
                  goto LAB_ffffff800879f130;
                }
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dcc3/*"qcom,mdss-dsi-h-pulse-width"*/,param_3 + 2);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999dcdf/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-h-pulse-width, rc=%d\n"*/;
                  uVar25 = 0x413;
                  goto LAB_ffffff800879f130;
                }
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dd2a/*"qcom,mdss-dsi-h-sync-skew"*/,param_3 + 4);
                if (iVar18 != 0) {
                  printk(0xffffff800999dd44/*<KERN_3>"msm-dsi-panel:[%s:%d] qcom,mdss-dsi-h-sync-skew is not defined, rc=%d\n"*/,0xffffff800999db08/*"dsi_panel_parse_timing"*/,0x41a,iVar18);
                }
                uVar19 = *puVar24;
                if ((((int)uVar19 < 0x781) && (puVar24 != (uint *)0x0)) &&
                   ((0 < (int)uVar19 && (_cmdline_panel_size != 0)))) {
                  uVar26 = 0xffffff800999de2d/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use dynamic panel height(%d)\n"*/;
                  uVar25 = 0x433;
                  *puVar6 = uVar19;
                }
                else {
                  iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dd8d/*"qcom,mdss-dsi-panel-height"*/,puVar6);
                  if (iVar18 != 0) {
                    uVar26 = 0xffffff800999dda8/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-panel-height, rc=%d\n"*/;
                    uVar25 = 0x42d;
                    goto LAB_ffffff800879f130;
                  }
                  uVar19 = *puVar6;
                  uVar26 = 0xffffff800999ddf2/*<KERN_3>"msm-dsi-panel:[%s:%d] %s:%d,use defaul panel height(%d)\n"*/;
                  uVar25 = 0x430;
                }
                printk(uVar26,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar25,0xffffff800999db08/*"dsi_panel_parse_timing"*/,uVar25,uVar19);
                _zxw_height = *puVar6;
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999de69/*"qcom,mdss-dsi-v-back-porch"*/,puVar7);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999de84/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-back-porch, rc=%d\n"*/;
                  uVar25 = 0x43c;
                  goto LAB_ffffff800879f130;
                }
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dece/*"qcom,mdss-dsi-v-front-porch"*/,puVar8);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999de84/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-back-porch, rc=%d\n"*/;
                  uVar25 = 0x444;
                  goto LAB_ffffff800879f130;
                }
                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999deea/*"qcom,mdss-dsi-v-pulse-width"*/,puVar9);
                if (iVar18 != 0) {
                  uVar26 = 0xffffff800999df06/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to read qcom,mdss-dsi-v-pulse-width, rc=%d\n"*/;
                  uVar25 = 0x44c;
                  goto LAB_ffffff800879f130;
                }
                UpdateLt8912bTiming(param_3);
LAB_ffffff800879f13c:
                lVar36 = *(long *)(param_3 + 0x20);
                if (lVar36 == 0) {
LAB_ffffff800879fd78:
                  iVar18 = -0x16;
                }
                else {
                  *(undefined1 *)(lVar36 + 0x348) = 0;
                  lVar27 = (**(code **)(param_1 + 0x5b0))
                                     (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999df5a/*"qcom,compression-mode"*/,0);
                  if ((lVar27 == 0) || (iVar18 = strcmp(lVar27,0xffffff800998c31e/*"dsc"*/), iVar18 != 0)) {
                    if (*(char *)(lVar36 + 0x348) != '\0') goto LAB_ffffff800879f188;
                    goto LAB_ffffff800879f414;
                  }
                  *(undefined1 *)(lVar36 + 0x348) = 1;
LAB_ffffff800879f188:
                  iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999df70/*"qcom,mdss-dsc-version"*/,&uStack_88);
                  if (iVar18 == 0) {
                    *(char *)(lVar36 + 0x278) = (char)uStack_88;
                    if (((uint)uStack_88 & 0xff) == 0x11) goto LAB_ffffff800879f1c8;
                    uVar25 = 0xaff;
                    uVar26 = 0xffffff800999df86/*<KERN_3>"msm-dsi-panel:[%s:%d] %s: DSC version:%d not supported\n"*/;
LAB_ffffff800879fd68:
                    printk(uVar26,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,uVar25,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/);
                    goto LAB_ffffff800879fd78;
                  }
                  *(undefined1 *)(lVar36 + 0x278) = 0x11;
LAB_ffffff800879f1c8:
                  iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999dfdb/*"qcom,mdss-dsc-scr-version"*/,&uStack_88);
                  if (iVar18 == 0) {
                    *(char *)(lVar36 + 0x279) = (char)uStack_88;
                    if (1 < ((uint)uStack_88 & 0xff)) {
                      uVar25 = 0xb0e;
                      uVar26 = 0xffffff800999dff5/*<KERN_3>"msm-dsi-panel:[%s:%d] %s: DSC scr version:%d not supported\n"*/;
                      goto LAB_ffffff800879fd68;
                    }
                  }
                  else {
                    *(undefined1 *)(lVar36 + 0x279) = 0;
                  }
                  iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e033/*"qcom,mdss-dsc-slice-height"*/,&uStack_88);
                  if (iVar18 == 0) {
                    *(uint *)(lVar36 + 0x284) = (uint)uStack_88;
                    iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e092/*"qcom,mdss-dsc-slice-width"*/,&uStack_88);
                    if (iVar18 == 0) {
                      *(uint *)(lVar36 + 0x288) = (uint)uStack_88;
                      uVar19 = *param_3;
                      iVar18 = 0;
                      if ((uint)uStack_88 != 0) {
                        iVar18 = (int)uVar19 / (int)(uint)uStack_88;
                      }
                      if (uVar19 != iVar18 * (uint)uStack_88) {
                        printk(0xffffff800999e0ef/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid slice width for the intf width:%d slice width:%d\n"*/,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,0xb25,uVar19);
                        goto LAB_ffffff800879fd78;
                      }
                      *(uint *)(lVar36 + 0x280) = uVar19;
                      *(uint *)(lVar36 + 0x27c) = *puVar6;
                      iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e141/*"qcom,mdss-dsc-slice-per-pkt"*/,&uStack_88);
                      if (iVar18 == 0) {
                        if (1 < (uint)uStack_88 - 1) {
                          printk(0xffffff800999e1a2/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid dsc slice-per-pkt:%d\n"*/,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,0xb32);
LAB_ffffff800879f414:
                          uVar19 = (**(code **)(param_1 + 0x600))
                                             (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999e2c8/*"qcom,display-topology"*/);
                          if ((((int)uVar19 < 1) || (0xf < (int)uVar19)) || (uVar19 % 3 != 0)) {
                            iVar18 = -0x16;
                            printk(0xffffff800999e2de/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid topology list for the panel, rc = %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xb91,0xffffffea);
                          }
                          else {
                            puVar28 = (undefined8 *)__kmalloc((ulong)uVar19 << 2,0x14080c0);
                            if (puVar28 == (undefined8 *)0x0) {
                              iVar18 = -0xc;
                            }
                            else {
                              iVar18 = (**(code **)(param_1 + 0x5d0))
                                                 (*(undefined8 *)(param_1 + 0x5a0),
                                                  0xffffff800999e2c8/*"qcom,display-topology"*/,puVar28,(ulong)uVar19);
                              if (iVar18 == 0) {
                                uVar38 = uVar19 & 0xff;
                                lVar36 = __kmalloc(((ulong)uVar38 / 3) * 0xc,0x14080c0);
                                if (lVar36 == 0) {
                                  iVar18 = -0xc;
                                }
                                else {
                                  if (2 < (uVar19 & 0xff)) {
                                    uVar35 = 0;
                                    puVar32 = (undefined4 *)(lVar36 + 8);
                                    puVar34 = puVar28;
                                    do {
                                      uVar26 = *puVar34;
                                      uVar35 = uVar35 + 1;
                                      uVar10 = *(undefined4 *)(puVar34 + 1);
                                      puVar34 = (undefined8 *)((long)puVar34 + 0xc);
                                      *(undefined8 *)(puVar32 + -2) = uVar26;
                                      *puVar32 = uVar10;
                                      puVar32 = puVar32 + 3;
                                    } while (uVar35 < (ulong)uVar38 / 3);
                                  }
                                  if (((int)param_4 < 0) || (uVar38 / 3 <= param_4)) {
                                    iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e3d2/*"qcom,default-topology-index"*/,
                                                                &uStack_88);
                                    if (iVar18 == 0) {
                                      if ((uint)uStack_88 < uVar38 / 3) {
                                        puVar32 = (undefined4 *)
                                                  (lVar36 + (uStack_88 & 0xffffffff) * 0xc);
                                        printk(0xffffff800999e47a/*<KERN_6>"msm-dsi-panel:[%s:%d] default topology: lm: %d comp_enc:%d intf: %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xbcb,*puVar32,
                                               puVar32[1],puVar32[2]);
                                        uVar19 = (uint)uStack_88;
                                        goto LAB_ffffff800879f57c;
                                      }
                                      uVar26 = 0xffffff800999e42d/*<KERN_3>"msm-dsi-panel:[%s:%d] default topology is specified is not valid, rc = %d\n"*/;
                                      uVar25 = 0xbc4;
                                      iVar18 = -0x16;
                                    }
                                    else {
                                      uVar26 = 0xffffff800999e3ee/*<KERN_3>"msm-dsi-panel:[%s:%d] no default topology selected, rc = %d\n"*/;
                                      uVar25 = 0xbbd;
                                    }
                                    printk(uVar26,0xffffff800999e324/*"dsi_panel_parse_topology"*/,uVar25,iVar18);
                                  }
                                  else {
                                    puVar32 = (undefined4 *)(lVar36 + (ulong)param_4 * 0xc);
                                    printk(0xffffff800999e385/*<KERN_6>"msm-dsi-panel:[%s:%d] override topology: cfg:%d lm:%d comp_enc:%d intf:%d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xbb5,param_4,
                                           *puVar32,puVar32[1],puVar32[2]);
                                    uStack_88 = CONCAT44(uStack_88._4_4_,param_4);
                                    uVar19 = param_4;
LAB_ffffff800879f57c:
                                    memcpy(puVar20 + 0x9b,lVar36 + (ulong)uVar19 * 0xc,0xc);
                                    iVar18 = 0;
                                  }
                                  kfree(lVar36);
                                }
                              }
                              else {
                                printk(0xffffff800999e33d/*<KERN_3>"msm-dsi-panel:[%s:%d] unable to read the display topologies, rc = %d\n"*/,0xffffff800999e324/*"dsi_panel_parse_topology"*/,0xb9e,iVar18);
                              }
                              kfree(puVar28);
                              if (iVar18 == 0) {
                                uVar35 = 0;
                                puVar32 = puVar20;
                                do {
                                  *puVar32 = (int)uVar35;
                                  puVar32[2] = 0;
                                  if (uVar35 == 0x11) {
                                    lVar36 = kmem_cache_alloc_trace
                                                       (uRamffffff8009add628,0x14080c0,0x38);
                                    *(long *)(puVar20 + 0x6a) = lVar36;
                                    if (lVar36 == 0) {
                                      printk(0xffffff800999e4da/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to allocate cmd set %d, rc = %d\n"*/,0xffffff800999e4c1/*"dsi_panel_parse_cmd_sets"*/,0x84d,0x11,
                                             0xfffffff4);
                                      puVar20[0x67] = 0;
                                    }
                                    else {
                                      puVar32[2] = 1;
                                      puVar20[0x67] = 0;
                                    }
                                  }
                                  else {
                                    dsi_panel_parse_cmd_sets_sub(puVar32,uVar35 & 0xffffffff,plVar2)
                                    ;
                                  }
                                  uVar35 = uVar35 + 1;
                                  puVar32 = puVar32 + 6;
                                } while (uVar35 != 0x18);
                                lVar36 = *(long *)(param_3 + 0x20);
                                uStack_88 = 0;
                                iVar18 = (**(code **)(param_1 + 0x5d0))
                                                   (*(undefined8 *)(param_1 + 0x5a0),
                                                    0xffffff800999e51a/*"qcom,mdss-dsi-panel-jitter"*/,&uStack_88,2);
                                if (iVar18 == 0) {
                                  uVar19 = 0;
                                  if (uStack_88._4_4_ != 0) {
                                    uVar19 = (uint)uStack_88 / uStack_88._4_4_;
                                  }
                                  if (9 < (ulong)uVar19 - 1) goto LAB_ffffff800879f738;
                                  *(uint *)(lVar36 + 0x24c) = (uint)uStack_88;
                                  *(uint *)(lVar36 + 0x250) = uStack_88._4_4_;
                                }
                                else {
LAB_ffffff800879f738:
                                  *(undefined8 *)(lVar36 + 0x24c) = 0x100000002;
                                }
                                puVar23 = (uint *)(lVar36 + 0x254);
                                iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e535/*"qcom,mdss-dsi-panel-prefill-lines"*/,puVar23);
                                if (iVar18 == 0) {
                                  uVar19 = 0x19;
                                  if (*puVar7 + *puVar6 + *puVar9 + *puVar8 <= *puVar23)
                                  goto LAB_ffffff800879f7c4;
                                }
                                else {
                                  uVar19 = *puVar9 + *puVar7 + *puVar8;
LAB_ffffff800879f7c4:
                                  *puVar23 = uVar19;
                                }
                                lVar36 = *(long *)(param_3 + 0x20);
                                if (lVar36 == 0) {
LAB_ffffff800879fc94:
                                  uVar25 = 0xf34;
                                  uVar26 = 0xffffff800999b099/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel phy timings, rc=%d\n"*/;
                                  iVar18 = -0x16;
                                  goto LAB_ffffff800879fd88;
                                }
                                iVar18 = *(int *)(param_1 + 0x414);
                                lVar27 = (**(code **)(param_1 + 0x5b0))
                                                   (*(undefined8 *)(param_1 + 0x5a0),
                                                    0xffffff800999e557/*"qcom,mdss-dsi-panel-phy-timings"*/,&uStack_88);
                                if (lVar27 != 0) {
                                  lVar29 = __kmalloc((uStack_88 & 0xffffffff) << 2,0x14080c0);
                                  *(long *)(lVar36 + 0x240) = lVar29;
                                  if (lVar29 == 0) goto LAB_ffffff800879fc94;
                                  if ((uint)uStack_88 == 0) {
                                    iVar33 = 0;
                                  }
                                  else {
                                    uVar35 = 0;
                                    while( true ) {
                                      *(uint *)(lVar29 + uVar35 * 4) =
                                           (uint)*(byte *)(lVar27 + uVar35);
                                      uVar35 = uVar35 + 1;
                                      iVar33 = (uint)uStack_88;
                                      if ((uStack_88 & 0xffffffff) <= uVar35) break;
                                      lVar29 = *(long *)(lVar36 + 0x240);
                                    }
                                  }
                                  *(int *)(lVar36 + 0x248) = iVar33;
                                }
                                if (iVar18 == 1) {
                                  if (((char)param_3[0x10] == '\0') ||
                                     (*(long *)(param_3 + 0x12) == 0)) {
                                    uVar35 = (ulong)*param_3;
                                  }
                                  else {
                                    uVar35 = (ulong)*(int *)(*(long *)(param_3 + 0x12) + 0x28);
                                  }
                                  uVar19 = *puVar6;
                                  uVar38 = 0;
                                  if (*(uint *)(lVar36 + 600) != 0) {
                                    uVar38 = 1000000 / *(uint *)(lVar36 + 600);
                                  }
                                }
                                else {
                                  if (((char)param_3[0x10] == '\0') ||
                                     (*(long *)(param_3 + 0x12) == 0)) {
                                    uVar35 = (ulong)*param_3;
                                  }
                                  else {
                                    uVar35 = (ulong)*(int *)(*(long *)(param_3 + 0x12) + 0x28);
                                  }
                                  uVar19 = *puVar7 + *puVar6 + *puVar9 + *puVar8;
                                  uVar38 = *puVar5;
                                  uVar35 = uVar35 + param_3[1] + (ulong)param_3[2] +
                                           (ulong)param_3[3];
                                }
                                lVar36 = *(long *)(param_3 + 0x20);
                                param_3[0x1c] =
                                     (uint)(((ulong)uVar19 * (ulong)uVar38 * uVar35) / 1000);
                                if (lVar36 == 0) {
                                  printk(0xffffff800999e577/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid arguments\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc0f);
                                  iVar18 = -0x16;
LAB_ffffff800879fb70:
                                  printk(0xffffff800999b0db/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to partial update caps, rc=%d\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf3a,iVar18);
                                }
                                else {
                                  memset(lVar36 + 0x34c,0,0x20);
                                  lVar27 = (**(code **)(param_1 + 0x5b0))
                                                     (*(undefined8 *)(param_1 + 0x5a0),
                                                      0xffffff800999e5c6/*"qcom,partial-update-enabled"*/,0);
                                  if (lVar27 == 0) {
                                    printk(0xffffff800999e641/*<KERN_6>"msm-dsi-panel:[%s:%d] partial update disabled as the property is not set\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc25);
                                    iVar18 = 0;
                                  }
                                  else {
                                    iVar18 = strcmp(lVar27,0xffffff800999e5e2/*"dual_roi"*/);
                                    if (iVar18 == 0) {
                                      *(undefined4 *)(lVar36 + 0x350) = 2;
LAB_ffffff800879f9fc:
                                      bVar17 = (**(code **)(param_1 + 0x5c8))
                                                         (*(undefined8 *)(param_1 + 0x5a0),
                                                          0xffffff800999e68d/*"qcom,partial-update-roi-merge"*/);
                                      *(byte *)(lVar36 + 0x34d) = bVar17 & 1;
                                      *(bool *)(lVar36 + 0x34c) = *(int *)(lVar36 + 0x350) != 0;
                                      printk(0xffffff800999e6ab/*<KERN_6>"msm-dsi-panel:[%s:%d] partial update num_rois=%d enabled=%d\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc2f);
                                      if (*(char *)(lVar36 + 0x34c) != '\0') {
                                        uStack_90 = uStack_90 & 0xffffffff00000000;
                                        memset(lVar36 + 0x354,0,0x18);
                                        lVar27 = (**(code **)(param_1 + 0x5f0))
                                                           (*(undefined8 *)(param_1 + 0x5a0),
                                                            0xffffff800999e6ea/*"qcom,panel-roi-alignment"*/,&uStack_90);
                                        iVar18 = (int)uStack_90 >> 2;
                                        uStack_90 = CONCAT44(uStack_90._4_4_,iVar18);
                                        if (lVar27 == 0) {
                                          printk(0xffffff800999e703/*<KERN_3>"msm-dsi-panel:[%s:%d] panel roi alignment not found\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,0xbe8);
LAB_ffffff800879fb0c:
                                          iVar18 = -0x16;
                                        }
                                        else {
                                          if (iVar18 != 6) {
                                            printk(0xffffff800999e758/*<KERN_3>"msm-dsi-panel:[%s:%d] incorrect roi alignment len %d\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,0xbeb);
                                            goto LAB_ffffff800879fb0c;
                                          }
                                          iVar18 = (**(code **)(param_1 + 0x5d0))
                                                             (*(undefined8 *)(param_1 + 0x5a0),
                                                              0xffffff800999e6ea/*"qcom,panel-roi-alignment"*/,&uStack_88,6);
                                          if (iVar18 == 0) {
                                            *(uint *)(lVar36 + 0x354) = (uint)uStack_88;
                                            *(uint *)(lVar36 + 0x35c) = uStack_88._4_4_;
                                            *(undefined4 *)(lVar36 + 0x358) = (undefined4)uStack_80;
                                            *(undefined4 *)(lVar36 + 0x360) = uStack_80._4_4_;
                                            *(undefined4 *)(lVar36 + 0x364) = uStack_78;
                                            *(undefined4 *)(lVar36 + 0x368) = uStack_74;
                                            uVar10 = (uint)uStack_88;
                                            uVar12 = (undefined4)uStack_80;
                                            uVar13 = uStack_88._4_4_;
                                            uVar14 = uStack_80._4_4_;
                                            uVar15 = uStack_78;
                                            uVar16 = uStack_74;
                                          }
                                          else {
                                            uVar10 = *(undefined4 *)(lVar36 + 0x354);
                                            uVar12 = *(undefined4 *)(lVar36 + 0x358);
                                            uVar13 = *(undefined4 *)(lVar36 + 0x35c);
                                            uVar14 = *(undefined4 *)(lVar36 + 0x360);
                                            uVar15 = *(undefined4 *)(lVar36 + 0x364);
                                            uVar16 = *(undefined4 *)(lVar36 + 0x368);
                                          }
                                          printk(0xffffff800999e790/*<KERN_6>"msm-dsi-panel:[%s:%d] roi alignment: [%d, %d, %d, %d, %d, %d]\n"*/,0xffffff800999e73a/*"dsi_panel_parse_roi_alignment"*/,0xc01,uVar10,
                                                 uVar12,uVar13,uVar14,uVar15,uVar16);
                                          if (iVar18 == 0) goto LAB_ffffff800879fb8c;
                                        }
                                        memset(lVar36 + 0x34c,0,0x20);
                                        goto LAB_ffffff800879fb70;
                                      }
                                    }
                                    else {
                                      iVar18 = strcmp(lVar27,0xffffff800999e5eb/*"single_roi"*/);
                                      if (iVar18 == 0) {
                                        *(undefined4 *)(lVar36 + 0x350) = 1;
                                        goto LAB_ffffff800879f9fc;
                                      }
                                      printk(0xffffff800999e5f6/*<KERN_6>"msm-dsi-panel:[%s:%d] invalid value for qcom,partial-update-enabled: %s\n"*/,0xffffff800999e5a2/*"dsi_panel_parse_partial_update_caps"*/,0xc21,lVar27);
                                    }
                                    iVar18 = 0;
                                  }
                                }
LAB_ffffff800879fb8c:
                                if ((*(char *)(puVar20 + 0xd2) != '\0') ||
                                   (*(char *)(puVar20 + 0xd3) != '\0')) {
                                  puVar20[0x9a] = 0;
                                }
                                if (*(char *)(param_1 + 0x418) == '\0') {
LAB_ffffff800879fc34:
                                  uVar19 = *(uint *)(param_1 + 0x414);
                                  param_3[0x1d] = uVar19;
                                  if (uVar19 != 0) goto LAB_ffffff800879eba8;
                                }
                                else {
                                  if (*(long *)(param_3 + 0x20) == 0) {
                                    printk(0xffffff800999e577/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid arguments\n"*/,0xffffff800999e7d1/*"dsi_panel_parse_panel_mode_caps"*/,0xc41);
LAB_ffffff800879fc14:
                                    printk(0xffffff800999b119/*<KERN_3>"msm-dsi-panel:[%s:%d] PMS: failed to parse panel mode\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf46);
                                    iVar18 = 0;
                                    goto LAB_ffffff800879fc34;
                                  }
                                  uVar35 = (**(code **)(param_1 + 0x5c8))
                                                     (*(undefined8 *)(param_1 + 0x5a0),
                                                      0xffffff800999af6f/*"qcom,mdss-dsi-video-mode"*/);
                                  uVar30 = (**(code **)(param_1 + 0x5c8))
                                                     (*(undefined8 *)(param_1 + 0x5a0),
                                                      0xffffff800999af88/*"qcom,mdss-dsi-cmd-mode"*/);
                                  if ((uVar30 & 1) != 0) {
                                    iVar18 = 0;
                                    param_3[0x1d] = 1;
                                    goto LAB_ffffff800879eba8;
                                  }
                                  if ((uVar35 & 1) == 0) goto LAB_ffffff800879fc14;
                                  iVar18 = 0;
                                  param_3[0x1d] = 0;
                                }
                                *(undefined4 *)(*(long *)(param_3 + 0x20) + 600) = 0;
                                goto LAB_ffffff800879eba8;
                              }
                            }
                          }
                          uVar25 = 0xf22;
                          uVar26 = 0xffffff800999b05a/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse panel topology, rc=%d\n"*/;
                          goto LAB_ffffff800879fd88;
                        }
                        *(uint *)(lVar36 + 0x2b8) = (uint)uStack_88;
                        iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e1d8/*"qcom,mdss-dsc-bit-per-component"*/,&uStack_88);
                        if (iVar18 == 0) {
                          *(uint *)(lVar36 + 0x2b0) = (uint)uStack_88;
                          iVar18 = (*(code *)*puVar3)(*plVar2,0xffffff800999e241/*"qcom,mdss-dsc-bit-per-pixel"*/,&uStack_88);
                          if (iVar18 == 0) {
                            *(uint *)(lVar36 + 0x2ac) = (uint)uStack_88;
                            bVar17 = (**(code **)(param_1 + 0x5c8))
                                               (*(undefined8 *)(param_1 + 0x5a0),0xffffff800999e2a2/*"qcom,mdss-dsc-block-prediction-enable"*/)
                            ;
                            iVar18 = *(int *)(lVar36 + 0x288);
                            *(byte *)(lVar36 + 0x2c0) = bVar17 & 1;
                            iVar33 = 0;
                            if (iVar18 != 0) {
                              iVar33 = (int)(iVar18 + (uVar19 - 1)) / iVar18;
                            }
                            *(int *)(lVar36 + 0x2a4) = iVar33;
                            dsi_dsc_populate_static_param(lVar36 + 0x278);
                            iVar18 = *(int *)(lVar36 + 0x288);
                            if (((iVar18 == 0) || ((int)uVar19 < iVar18)) ||
                               (iVar33 = *(int *)(lVar36 + 0x2b8), iVar33 == 0)) {
                              printk(0xffffff800999a872/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid input, intf_width=%d slice_width=%d\n"*/,0xffffff800999a8b7/*"dsi_dsc_pclk_param_calc"*/,0x9f5,uVar19);
                            }
                            else {
                              iVar11 = 0;
                              if (iVar18 != 0) {
                                iVar11 = (int)(iVar18 + (uVar19 - 1)) / iVar18;
                              }
                              iVar18 = *(int *)(lVar36 + 0x2ac) * iVar18;
                              if (iVar11 < iVar33) {
                                iVar33 = 1;
                              }
                              iVar1 = iVar18 + 7;
                              iVar18 = iVar18 + 0xe;
                              if (-1 < iVar1) {
                                iVar18 = iVar1;
                              }
                              iVar18 = iVar18 >> 3;
                              iVar1 = 0;
                              if (iVar33 != 0) {
                                iVar1 = iVar11 / iVar33;
                              }
                              *(int *)(lVar36 + 0x294) = iVar18;
                              *(int *)(lVar36 + 0x290) = iVar1;
                              *(int *)(lVar36 + 0x298) = iVar18 * iVar33;
                              *(int *)(lVar36 + 0x2a0) = (iVar18 * iVar11 + 2) / 3;
                              *(int *)(lVar36 + 0x29c) = (iVar18 * iVar11) % 3;
                            }
                            *(long *)(param_3 + 0x12) = lVar36 + 0x278;
                            *(undefined1 *)(param_3 + 0x10) = 1;
                            goto LAB_ffffff800879f414;
                          }
                          uVar26 = 0xffffff800999e25d/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-bit-per-pixel\n"*/;
                          uVar25 = 0xb42;
                        }
                        else {
                          uVar26 = 0xffffff800999e1f8/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-bit-per-component\n"*/;
                          uVar25 = 0xb3a;
                        }
                      }
                      else {
                        uVar26 = 0xffffff800999e15d/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-per-pkt\n"*/;
                        uVar25 = 0xb2f;
                      }
                    }
                    else {
                      uVar26 = 0xffffff800999e0ac/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-width\n"*/;
                      uVar25 = 0xb1d;
                    }
                  }
                  else {
                    uVar26 = 0xffffff800999e04e/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse qcom,mdss-dsc-slice-height\n"*/;
                    uVar25 = 0xb16;
                  }
                  printk(uVar26,0xffffff800999dfc0/*"dsi_panel_parse_dsc_params"*/,uVar25);
                }
                uVar25 = 0xf1b;
                uVar26 = 0xffffff800999b01f/*<KERN_3>"msm-dsi-panel:[%s:%d] failed to parse dsc params, rc=%d\n"*/;
              }
LAB_ffffff800879fd88:
              printk(uVar26,0xffffff800999afcf/*"dsi_panel_get_mode"*/,uVar25,iVar18);
              goto LAB_ffffff800879eb40;
            }
LAB_ffffff800879eba8:
            iVar37 = iVar37 + 1;
            lVar22 = (**(code **)(param_1 + 0x5f8))(lVar21,lVar22);
          } while (lVar22 != 0);
        }
        goto LAB_ffffff800879eb4c;
      }
      printk(0xffffff800999af34/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid count of timing nodes: %d\n"*/,0xffffff800999afcf/*"dsi_panel_get_mode"*/,0xf06);
    }
    lVar39 = 0;
    iVar18 = -0x16;
LAB_ffffff800879eb40:
    kfree(*(undefined8 *)(param_3 + 0x20));
    param_3[0x20] = 0;
    param_3[0x21] = 0;
  }
LAB_ffffff800879eb4c:
  *plVar2 = lVar39;
  mutex_unlock(param_1 + 0x340);
LAB_ffffff800879eb58:
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar18;
}


