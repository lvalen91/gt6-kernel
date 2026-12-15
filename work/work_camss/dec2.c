// ===== csid_probe @ ffffff8008b9d230

int csid_probe(long param_1)

{
  long *plVar1;
  uint uVar2;
  int iVar3;
  long *plVar4;
  long lVar5;
  undefined8 uVar6;
  undefined4 uVar7;
  undefined *puVar8;
  undefined4 uStack_4c;
  long lStack_48;
  
  lStack_48 = __stack_chk_guard;
  uStack_4c = 0;
  plVar4 = (long *)kmem_cache_alloc_trace(DAT_ffffff8009add640,0x14080c0,0x330);
  uVar6 = DAT_ffffff8009add630;
  if (plVar4 == (long *)0x0) {
    iVar3 = -0xc;
    goto LAB_ffffff8008b9d5c0;
  }
  *(undefined4 *)(plVar4 + 0x3e) = 0;
  plVar4[0x38] = 0;
  lVar5 = kmem_cache_alloc_trace(uVar6,0x14080c0,0xb0);
  plVar4[0x38] = lVar5;
  if (lVar5 == 0) {
    kfree(plVar4);
    iVar3 = -0xc;
    goto LAB_ffffff8008b9d5c0;
  }
  plVar1 = plVar4 + 1;
  v4l2_subdev_init(plVar1,&msm_csid_subdev_ops);
  plVar4[0x1e] = (long)plVar4;
  *(long **)(param_1 + 0xa8) = plVar1;
  __mutex_init(plVar4 + 0x2e,s__new_csid_dev_>mutex_ffffff8009a2c837,&csid_probe___key);
  if (*(long *)(param_1 + 0x288) == 0) {
LAB_ffffff8008b9d32c:
    iVar3 = msm_camera_get_clk_info(param_1,plVar4 + 0x3c,plVar4 + 0x3b,plVar4 + 0x3a);
    if (iVar3 < 0) {
      puVar8 = &DAT_ffffff8009a2c8bc;
    }
    else {
      iVar3 = msm_camera_get_dt_vreg_data
                        (*(undefined8 *)(param_1 + 0x288),plVar4 + 0x3f,plVar4 + 0x45);
      if (-1 < iVar3) {
        uVar2 = *(uint *)(plVar4 + 0x45);
        if (5 < uVar2) {
          printk(&DAT_ffffff8009a2a1f7,s_csid_probe_ffffff8009a2c86f,uVar2,5);
          iVar3 = -0xe;
          goto LAB_ffffff8008b9d5b0;
        }
        lVar5 = msm_camera_get_reg_base(param_1,&DAT_ffffff8009a2c832,1);
        plVar4[0x2d] = lVar5;
        if (lVar5 == 0) {
          printk(&DAT_ffffff8009a2a187,s_csid_probe_ffffff8009a2c86f);
          iVar3 = -0x13;
        }
        else {
          lVar5 = msm_camera_get_irq(param_1,&DAT_ffffff8009a2c832);
          plVar4[0x2b] = lVar5;
          if (lVar5 == 0) {
            printk(&DAT_ffffff8009a2a19f,s_csid_probe_ffffff8009a2c86f);
            iVar3 = -0x13;
          }
          else {
            *plVar4 = param_1;
            plVar4[0x17] = (long)&msm_csid_internal_ops;
            *(uint *)((long)plVar4 + 0xa4) = *(uint *)((long)plVar4 + 0xa4) | 4;
            snprintf(plVar4 + 0x19,0x20,&DAT_ffffff8009a2c82e);
            media_entity_pads_init(plVar1,0,0);
            *(undefined4 *)((long)plVar4 + 0x34) = 0x10f0d;
            *(undefined4 *)(plVar4 + 0x28) = 0x20005;
            msm_sd_register(plVar1);
            msm_cam_copy_v4l2_subdev_fops(&msm_csid_v4l2_subdev_fops);
            *(undefined **)(plVar4[0x20] + 0x1a8) = &msm_csid_v4l2_subdev_fops;
            DAT_ffffff800a2df260 = msm_csid_subdev_fops_ioctl32;
            iVar3 = msm_camera_register_irq
                              (param_1,plVar4[0x2b],msm_csid_irq,1,&DAT_ffffff8009a2c832,plVar4);
            if (iVar3 < 0) {
              puVar8 = &DAT_ffffff8009a2a1b7;
            }
            else {
              iVar3 = msm_camera_enable_irq(plVar4[0x2b],0);
              if (-1 < iVar3) {
                iVar3 = of_device_is_compatible
                                  (*(undefined8 *)(*plVar4 + 0x288),
                                   s_qcom_csid_v2_0_ffffff8009a2c8fd);
                if (iVar3 == 0) {
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v2_2_ffffff8009a2c90c);
                  if (iVar3 != 0) {
                    memcpy(plVar4[0x38],&csid_v2_2,0xa4);
                    lVar5 = plVar4[0x38];
                    uVar7 = 0x2001000;
                    puVar8 = &csid_lane_assign_v2_2;
                    goto LAB_ffffff8008b9d6ac;
                  }
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v3_0_ffffff8009a2c91b);
                  if (iVar3 != 0) {
                    memcpy(plVar4[0x38],&csid_v3_0,0xa4);
                    lVar5 = plVar4[0x38];
                    uVar7 = 0x30000000;
LAB_ffffff8008b9d6a4:
                    puVar8 = &csid_lane_assign_v3_0;
                    goto LAB_ffffff8008b9d6ac;
                  }
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v4_0_ffffff8009a2c92a);
                  if (iVar3 != 0) {
                    memcpy(plVar4[0x38],&csid_v3_0,0xa4);
                    lVar5 = plVar4[0x38];
                    uVar7 = 0x40000000;
                    goto LAB_ffffff8008b9d6a4;
                  }
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v3_1_ffffff8009a2c939);
                  if (iVar3 != 0) {
                    memcpy(plVar4[0x38],&csid_v3_1,0xa4);
                    lVar5 = plVar4[0x38];
                    uVar7 = 0x30010000;
                    puVar8 = &csid_lane_assign_v3_1;
                    goto LAB_ffffff8008b9d6ac;
                  }
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v3_2_ffffff8009a2c948);
                  if (iVar3 != 0) {
                    memcpy(plVar4[0x38],&csid_v3_2,0xa4);
                    lVar5 = plVar4[0x38];
                    uVar7 = 0x30020000;
                    puVar8 = &csid_lane_assign_v3_2;
                    goto LAB_ffffff8008b9d6ac;
                  }
                  iVar3 = of_device_is_compatible
                                    (*(undefined8 *)(*plVar4 + 0x288),
                                     s_qcom_csid_v3_4_1_ffffff8009a2c957);
                  if (iVar3 == 0) {
                    iVar3 = of_device_is_compatible
                                      (*(undefined8 *)(*plVar4 + 0x288),
                                       s_qcom_csid_v3_4_2_ffffff8009a2c968);
                    if (iVar3 == 0) {
                      iVar3 = of_device_is_compatible
                                        (*(undefined8 *)(*plVar4 + 0x288),
                                         s_qcom_csid_v3_4_3_ffffff8009a2c979);
                      if (iVar3 == 0) {
                        iVar3 = of_device_is_compatible
                                          (*(undefined8 *)(*plVar4 + 0x288),
                                           s_qcom_csid_v3_6_0_ffffff8009a2c98a);
                        if (iVar3 == 0) {
                          iVar3 = of_device_is_compatible
                                            (*(undefined8 *)(*plVar4 + 0x288),
                                             s_qcom_csid_v3_5_ffffff8009a2c99b);
                          if (iVar3 == 0) {
                            iVar3 = of_device_is_compatible
                                              (*(undefined8 *)(*plVar4 + 0x288),
                                               s_qcom_csid_v5_0_ffffff8009a2c9aa);
                            if (iVar3 == 0) {
                              iVar3 = of_device_is_compatible
                                                (*(undefined8 *)(*plVar4 + 0x288),
                                                 s_qcom_csid_v3_5_1_ffffff8009a2c9b9);
                              if (iVar3 == 0) {
                                printk(&DAT_ffffff8009a2c9ca,s_csid_probe_ffffff8009a2c86f,0x649,
                                       *(undefined4 *)((long)plVar4 + 0x1b4));
                                iVar3 = -0x16;
                                goto LAB_ffffff8008b9d590;
                              }
                              memcpy(plVar4[0x38],&csid_v3_5_1,0xa4);
                              lVar5 = plVar4[0x38];
                              uVar7 = 0x30050001;
                              puVar8 = &csid_lane_assign_v3_5_1;
                            }
                            else {
                              memcpy(plVar4[0x38],&csid_v3_5,0xa4);
                              lVar5 = plVar4[0x38];
                              uVar7 = 0x50000000;
                              puVar8 = &csid_lane_assign_v3_5;
                            }
                          }
                          else {
                            memcpy(plVar4[0x38],&csid_v3_5,0xa4);
                            lVar5 = plVar4[0x38];
                            uVar7 = 0x30050000;
                            puVar8 = &csid_lane_assign_v3_5;
                          }
                          goto LAB_ffffff8008b9d6ac;
                        }
                        memcpy(plVar4[0x38],&csid_v3_6_0,0xa4);
                        lVar5 = plVar4[0x38];
                        *(undefined4 *)((long)plVar4 + 0x1b4) = 0x30060000;
                        puVar8 = &csid_lane_assign_v3_6_0;
                        goto LAB_ffffff8008b9d788;
                      }
                      memcpy(plVar4[0x38],&csid_v3_4_3,0xa4);
                      lVar5 = plVar4[0x38];
                      uVar7 = 0x30040003;
                      puVar8 = &csid_lane_assign_v3_4_3;
                    }
                    else {
                      memcpy(plVar4[0x38],&csid_v3_4_2,0xa4);
                      lVar5 = plVar4[0x38];
                      uVar7 = 0x30040002;
                      puVar8 = &csid_lane_assign_v3_4_2;
                    }
                    *(undefined4 *)((long)plVar4 + 0x1b4) = uVar7;
                    *(undefined **)(lVar5 + 0xa8) = puVar8;
                  }
                  else {
                    memcpy(plVar4[0x38],&csid_v3_4_1,0xa4);
                    lVar5 = plVar4[0x38];
                    *(undefined4 *)((long)plVar4 + 0x1b4) = 0x30040001;
                    puVar8 = &csid_lane_assign_v3_4_1;
LAB_ffffff8008b9d788:
                    *(undefined **)(lVar5 + 0xa8) = puVar8;
                  }
                }
                else {
                  memcpy(plVar4[0x38],&csid_v2_0,0xa4);
                  lVar5 = plVar4[0x38];
                  uVar7 = 0x2000011;
                  puVar8 = &csid_lane_assign_v2_0;
LAB_ffffff8008b9d6ac:
                  *(undefined **)(lVar5 + 0xa8) = puVar8;
                  *(undefined4 *)((long)plVar4 + 0x1b4) = uVar7;
                }
                iVar3 = 0;
                *(undefined4 *)(plVar4 + 0x37) = 1;
                goto LAB_ffffff8008b9d5c0;
              }
              puVar8 = &DAT_ffffff8009a2c8e1;
            }
            printk(puVar8,s_csid_probe_ffffff8009a2c86f);
            iVar3 = -0x10;
          }
LAB_ffffff8008b9d590:
          msm_camera_put_reg_base(param_1,plVar4[0x2d],&DAT_ffffff8009a2c832,1);
        }
        kfree(plVar4[0x3f]);
        goto LAB_ffffff8008b9d5b0;
      }
      puVar8 = &DAT_ffffff8009a2c3f5;
    }
    printk(puVar8,s_csid_probe_ffffff8009a2c86f);
    iVar3 = -0xe;
  }
  else {
    iVar3 = of_property_read_variable_u32_array
                      (*(long *)(param_1 + 0x288),s_cell_index_ffffff80099374c2,param_1 + 8,1,0);
    if (iVar3 < 0) {
      puVar8 = &DAT_ffffff8009a2c84c;
      uVar6 = 0x5a4;
    }
    else {
      iVar3 = of_property_read_variable_u32_array
                        (*(undefined8 *)(param_1 + 0x288),s_qcom_csi_vdd_voltage_ffffff8009a2c87a,
                         &uStack_4c,1,0);
      if (-1 < iVar3) {
        DAT_ffffff800a14a778 = uStack_4c;
        DAT_ffffff800a14a77c = uStack_4c;
        goto LAB_ffffff8008b9d32c;
      }
      puVar8 = &DAT_ffffff8009a2c88f;
      uVar6 = 0x5ad;
    }
    printk(puVar8,s_csid_probe_ffffff8009a2c86f,uVar6);
  }
LAB_ffffff8008b9d5b0:
  kfree(plVar4[0x38]);
  kfree(plVar4);
LAB_ffffff8008b9d5c0:
  if (__stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


// ===== msm_csid_init @ ffffff8008b9e7a8

int msm_csid_init(long *param_1,undefined4 *param_2)

{
  long *plVar1;
  long *plVar2;
  int iVar3;
  undefined4 uVar4;
  int iVar5;
  undefined *puVar6;
  undefined8 uVar7;
  
  if (param_2 == (undefined4 *)0x0) {
    puVar6 = &DAT_ffffff8009a2ca68;
    uVar7 = 0x2b4;
  }
  else {
    *(undefined4 *)(param_1 + 0x65) = 0;
    param_1[0x39] = 0;
    if ((int)param_1[0x37] != 0) {
      iVar3 = cam_config_ahb_clk(0,0,1,1);
      if (iVar3 < 0) {
        puVar6 = &DAT_ffffff8009a2a2a5;
      }
      else {
        printk(&DAT_ffffff8009a2caae,s_msm_csid_init_ffffff8009a2ca83,
               *(undefined4 *)(param_1[0x38] + 0x84));
        plVar1 = param_1 + 0x40;
        iVar3 = msm_camera_config_vreg
                          (*param_1 + 0x10,param_1[0x3f],(int)param_1[0x45],0,0,plVar1,1);
        if (iVar3 < 0) {
          printk(&DAT_ffffff8009a2cac9,s_msm_csid_init_ffffff8009a2ca83,0x2d0);
        }
        else {
          plVar2 = param_1 + 0x2c;
          iVar3 = msm_camera_config_vreg(*param_1 + 0x10,&csid_vreg_info,1,0,0,plVar2,1);
          if (iVar3 < 0) {
            printk(&DAT_ffffff8009a2caea,s_msm_csid_init_ffffff8009a2ca83);
          }
          else {
            iVar3 = msm_camera_enable_vreg
                              (*param_1 + 0x10,param_1[0x3f],(int)param_1[0x45],0,0,plVar1,1);
            if (iVar3 < 0) {
              printk(&DAT_ffffff8009a2cb05,s_msm_csid_init_ffffff8009a2ca83,0x2e0);
            }
            else {
              iVar3 = msm_camera_enable_vreg(*param_1 + 0x10,&csid_vreg_info,1,0,0,plVar2,1);
              if (iVar3 < 0) {
                printk(&DAT_ffffff8009a2cb26,s_msm_csid_init_ffffff8009a2ca83);
              }
              else {
                iVar3 = msm_camera_clk_enable
                                  (*param_1 + 0x10,param_1[0x3c],param_1[0x3b],(int)param_1[0x3a],1)
                ;
                if (iVar3 < 0) {
                  printk(&DAT_ffffff8009a2cb45,s_msm_csid_init_ffffff8009a2ca83,0x2f0);
                }
                else {
                  uVar4 = msm_camera_tz_r(param_1[0x2d],*(undefined4 *)param_1[0x38],
                                          *(undefined4 *)(*param_1 + 8));
                  *(undefined4 *)(param_1 + 0x36) = uVar4;
                  *param_2 = uVar4;
                  *(undefined4 *)(param_1 + 100) = 0;
                  *(undefined1 *)((long)param_1 + 0x22c) = 0;
                  *(undefined4 *)(param_1 + 0x32) = 0;
                  __init_waitqueue_head
                            (param_1 + 0x33,s__x_>wait_ffffff80098ec351,&__init_completion___key);
                  iVar3 = msm_camera_tz_is_secured(*(undefined4 *)(*param_1 + 8));
                  if (iVar3 == 0) {
                    iVar3 = msm_camera_enable_irq(param_1[0x2b],1);
                    if (iVar3 < 0) {
                      printk(&DAT_ffffff8009a2a386,s_msm_csid_init_ffffff8009a2ca83);
                    }
                  }
                  else {
                    msm_camera_enable_irq(param_1[0x2b],0);
                  }
                  iVar3 = msm_csid_reset(param_1);
                  if (-1 < iVar3) {
                    *(undefined4 *)(param_1 + 0x37) = 0;
                    return iVar3;
                  }
                  printk(&DAT_ffffff8009a2cb62,s_msm_csid_init_ffffff8009a2ca83,0x30e);
                  msm_camera_enable_irq(param_1[0x2b],0);
                  msm_camera_clk_enable
                            (*param_1 + 0x10,param_1[0x3c],param_1[0x3b],(int)param_1[0x3a],0);
                }
                msm_camera_enable_vreg(*param_1 + 0x10,&csid_vreg_info,1,0,0,plVar2,0);
              }
              msm_camera_enable_vreg(*param_1 + 0x10,param_1[0x3f],(int)param_1[0x45],0,0,plVar1,0);
            }
            msm_camera_config_vreg(*param_1 + 0x10,&csid_vreg_info,1,0,0,plVar2,0);
          }
          msm_camera_config_vreg(*param_1 + 0x10,param_1[0x3f],(int)param_1[0x45],0,0,plVar1,0);
        }
        iVar5 = cam_config_ahb_clk(0,0,1,0);
        if (-1 < iVar5) {
          return iVar3;
        }
        puVar6 = &DAT_ffffff8009a2cb81;
      }
      printk(puVar6,s_msm_csid_init_ffffff8009a2ca83);
      return iVar3;
    }
    puVar6 = &DAT_ffffff8009a2ca91;
    uVar7 = 0;
  }
  printk(puVar6,s_msm_csid_init_ffffff8009a2ca83,uVar7);
  return -0x16;
}


// ===== ispif_probe @ ffffff8008bf6be8

/* WARNING: Removing unreachable block (ram,0xffffff8008bf737c) */

int ispif_probe(long *param_1)

{
  long *plVar1;
  long *plVar2;
  undefined1 auVar3 [16];
  undefined4 uVar4;
  code *pcVar5;
  int iVar6;
  int iVar7;
  long *plVar8;
  undefined8 uVar9;
  long lVar10;
  ulong uVar11;
  undefined8 uVar12;
  long lVar13;
  undefined8 *puVar14;
  undefined8 *puVar15;
  uint uVar16;
  long lVar17;
  int iVar18;
  long lStack_80;
  long lStack_78;
  undefined4 uStack_70;
  uint uStack_6c;
  long lStack_68;
  
  lStack_68 = __stack_chk_guard;
  plVar8 = (long *)kmem_cache_alloc_trace(DAT_ffffff8009add640,0x14080c0,0x2b8);
  if (plVar8 == (long *)0x0) {
    iVar6 = -0xc;
    goto LAB_ffffff8008bf7214;
  }
  if (param_1[0x51] != 0) {
    of_property_read_variable_u32_array(param_1[0x51],s_cell_index_ffffff80099374c2,param_1 + 1,1,0)
    ;
    iVar6 = of_property_read_variable_u32_array
                      (param_1[0x51],s_qcom_num_isps_ffffff8009a3ba14,plVar8 + 0x4c,1,0);
    if (iVar6 < 0) {
      *(undefined4 *)(plVar8 + 0x4c) = 1;
    }
  }
  lVar17 = param_1[0x51];
  iVar7 = of_property_read_string_helper(lVar17,s_qcom_vdd_names_ffffff8009a28c4f,0,0,0);
  if (iVar7 == 0) {
    printk(&DAT_ffffff8009a3ba60,s_msm_ispif_get_regulator_info_ffffff8009a3ba7b);
    iVar6 = -0x16;
  }
  else {
    if (4 < iVar7) {
                    /* WARNING: Does not return */
      pcVar5 = (code *)SoftwareBreakpoint(0x800,0xffffff8008bf7408);
      (*pcVar5)();
    }
    *(undefined4 *)(plVar8 + 0x55) = 0;
    *(undefined4 *)(plVar8 + 0x52) = 0;
    if (0 < iVar7) {
      plVar1 = plVar8 + 0x55;
      plVar2 = plVar8 + 0x52;
      iVar18 = 0;
      do {
        iVar6 = of_property_read_string_helper
                          (lVar17,s_qcom_vdd_names_ffffff8009a28c4f,&uStack_70,1,iVar18);
        if (iVar6 < 0) {
          printk(&DAT_ffffff8009a3bab4,s_msm_ispif_get_regulator_info_ffffff8009a3ba7b,iVar18);
LAB_ffffff8008bf6e54:
          if (0 < (int)*plVar1) {
            lVar17 = 0;
            do {
              regulator_put(plVar8[lVar17 + 0x53]);
              plVar8[lVar17 + 0x53] = 0;
              lVar17 = lVar17 + 1;
            } while (lVar17 < (int)*plVar1);
          }
          if (0 < (int)*plVar2) {
            lVar17 = 0;
            do {
              regulator_put(plVar8[lVar17 + 0x50]);
              plVar8[lVar17 + 0x50] = 0;
              lVar17 = lVar17 + 1;
            } while (lVar17 < (int)*plVar2);
          }
          *(int *)plVar2 = 0;
          *(int *)plVar1 = 0;
          if (-1 < iVar6) break;
          goto LAB_ffffff8008bf720c;
        }
        uVar12 = CONCAT44(uStack_6c,uStack_70);
        uVar9 = strlen(uVar12);
        lVar10 = strnstr(uVar12,&DAT_ffffff8009a3b8e6,uVar9);
        uVar16 = uStack_6c;
        uVar4 = uStack_70;
        iVar6 = (int)*plVar1;
        if (lVar10 == 0) {
          if (1 < iVar6) {
                    /* WARNING: Does not return */
            pcVar5 = (code *)SoftwareBreakpoint(0x800,0xffffff8008bf6e08);
            (*pcVar5)();
          }
          lVar10 = plVar8[0x52];
          uVar11 = regulator_get(param_1 + 2,CONCAT44(uStack_6c,uStack_70));
          plVar8[(long)(int)lVar10 + 0x50] = uVar11;
          if ((uVar11 == 0) || (0xfffffffffffff000 < uVar11)) {
            iVar7 = (int)uVar11;
            lVar17 = (long)(int)lVar10 + 0x50;
LAB_ffffff8008bf6e30:
            iVar6 = -0x16;
            if (iVar7 != 0) {
              iVar6 = (int)uVar11;
            }
            printk(&DAT_ffffff8009a3baf1,s___get_vdd_ffffff8009a3bb13,CONCAT44(uVar16,uVar4),iVar6);
            plVar8[lVar17] = 0;
            goto LAB_ffffff8008bf6e54;
          }
          *(int *)plVar2 = (int)*plVar2 + 1;
        }
        else {
          if (1 < iVar6) {
                    /* WARNING: Does not return */
            pcVar5 = (code *)SoftwareBreakpoint(0x800,0xffffff8008bf6df0);
            (*pcVar5)();
          }
          uVar11 = regulator_get(param_1 + 2,CONCAT44(uStack_6c,uStack_70));
          plVar8[(long)iVar6 + 0x53] = uVar11;
          if ((uVar11 == 0) || (0xfffffffffffff000 < uVar11)) {
            lVar17 = (long)iVar6 + 0x53;
            iVar7 = (int)uVar11;
            goto LAB_ffffff8008bf6e30;
          }
          *(int *)plVar1 = (int)*plVar1 + 1;
        }
        iVar18 = iVar18 + 1;
      } while (iVar18 != iVar7);
    }
    iVar6 = msm_camera_get_clk_info(param_1,&lStack_80,&lStack_78,&uStack_70);
    if (iVar6 == 0) {
      uVar11 = CONCAT44(uStack_6c,uStack_70);
      if (uStack_6c >> 0x1d == 0) {
        lVar17 = __kmalloc(uVar11 << 3,0x14080c0);
        uVar11 = CONCAT44(uStack_6c,uStack_70);
      }
      else {
        lVar17 = 0;
      }
      lVar10 = 0;
      auVar3._8_8_ = 0;
      auVar3._0_8_ = uVar11;
      if (((SUB168(auVar3 * ZEXT816(0x18),8) == 0) &&
          (lVar10 = __kmalloc(uVar11 * 0x18,0x14080c0), lVar17 != 0)) && (lVar10 != 0)) {
        if (CONCAT44(uStack_6c,uStack_70) == 0) {
          iVar6 = 0;
          uVar16 = 0;
        }
        else {
          uVar16 = 0;
          iVar7 = 0;
          uVar11 = 0;
          iVar6 = 1;
          do {
            uVar9 = *(undefined8 *)(lStack_80 + uVar11 * 0x18);
            uVar12 = strlen(uVar9);
            lVar13 = strnstr(uVar9,&DAT_ffffff8009953380,uVar12);
            if (lVar13 != 0) {
              puVar15 = (undefined8 *)(lVar10 + (long)iVar7 * 0x18);
              uVar16 = uVar16 + 1;
              puVar14 = (undefined8 *)(lStack_80 + uVar11 * 0x18);
              uVar12 = puVar14[1];
              uVar9 = puVar14[2];
              *puVar15 = *puVar14;
              puVar15[1] = uVar12;
              puVar15[2] = uVar9;
              *(undefined8 *)(lVar17 + (long)iVar7 * 8) = *(undefined8 *)(lStack_78 + uVar11 * 8);
              iVar7 = iVar7 + 1;
            }
            uVar11 = (ulong)iVar6;
            iVar6 = iVar6 + 1;
          } while (uVar11 < CONCAT44(uStack_6c,uStack_70));
          iVar6 = 0;
          if (CONCAT44(uStack_6c,uStack_70) != 0) {
            uVar11 = 0;
            iVar18 = 1;
            do {
              uVar9 = *(undefined8 *)(lStack_80 + uVar11 * 0x18);
              uVar12 = strlen(uVar9);
              lVar13 = strnstr(uVar9,&DAT_ffffff8009953380,uVar12);
              if (lVar13 == 0) {
                puVar15 = (undefined8 *)(lVar10 + (long)iVar7 * 0x18);
                iVar6 = iVar6 + 1;
                puVar14 = (undefined8 *)(lStack_80 + uVar11 * 0x18);
                uVar12 = puVar14[1];
                uVar9 = puVar14[2];
                *puVar15 = *puVar14;
                puVar15[1] = uVar12;
                puVar15[2] = uVar9;
                *(undefined8 *)(lVar17 + (long)iVar7 * 8) = *(undefined8 *)(lStack_78 + uVar11 * 8);
                iVar7 = iVar7 + 1;
              }
              uVar11 = (ulong)iVar18;
              iVar18 = iVar18 + 1;
            } while (uVar11 < CONCAT44(uStack_6c,uStack_70));
            if (CONCAT44(uStack_6c,uStack_70) != 0) {
              uVar11 = 0;
              iVar7 = 1;
              do {
                puVar14 = (undefined8 *)(lVar10 + uVar11 * 0x18);
                puVar15 = (undefined8 *)(lStack_80 + uVar11 * 0x18);
                uVar12 = puVar14[2];
                uVar9 = *puVar14;
                puVar15[1] = puVar14[1];
                puVar15[2] = uVar12;
                *puVar15 = uVar9;
                *(undefined8 *)(lStack_78 + uVar11 * 8) = *(undefined8 *)(lVar17 + uVar11 * 8);
                uVar11 = (ulong)iVar7;
                iVar7 = iVar7 + 1;
              } while (uVar11 < CONCAT44(uStack_6c,uStack_70));
            }
          }
        }
        kfree(lVar10);
        kfree(lVar17);
        *(uint *)((long)plVar8 + 0x264) = uVar16;
        *(int *)(plVar8 + 0x4d) = iVar6;
        plVar8[0x3f] = lStack_78;
        plVar8[0x40] = lStack_80;
        plVar8[0x41] = lStack_78 + (ulong)uVar16 * 8;
        plVar8[0x42] = lStack_80 + (ulong)uVar16 * 0x18;
        goto LAB_ffffff8008bf6ee8;
      }
      kfree(lVar10);
      kfree(lVar17);
      msm_camera_put_clk_info(param_1,&lStack_80,&lStack_78,uStack_70);
LAB_ffffff8008bf6fe4:
      printk(&DAT_ffffff8009a3ba22,s_ispif_probe_ffffff8009a3ba46);
      iVar6 = -0xe;
    }
    else {
      if (iVar6 < 0) goto LAB_ffffff8008bf6fe4;
LAB_ffffff8008bf6ee8:
      __mutex_init(plVar8 + 0x2e,s__ispif_>mutex_ffffff8009a3ba52,&ispif_probe___key);
      lVar17 = msm_camera_get_reg_base(param_1,s_ispif_ffffff8009a3ba0e,1);
      plVar8[0x2c] = lVar17;
      if (lVar17 == 0) {
        iVar6 = -0xc;
      }
      else {
        lVar17 = msm_camera_get_irq(param_1,s_ispif_ffffff8009a3ba0e);
        plVar8[0x2b] = lVar17;
        if ((lVar17 == 0) ||
           (iVar6 = msm_camera_register_irq
                              (param_1,lVar17,msm_io_ispif_irq,1,s_ispif_ffffff8009a3ba0e,plVar8),
           iVar6 != 0)) {
          iVar6 = -0x13;
        }
        else {
          iVar6 = msm_camera_enable_irq(plVar8[0x2b],0);
          if (iVar6 == 0) {
            plVar1 = plVar8 + 1;
            *plVar8 = (long)param_1;
            v4l2_subdev_init(plVar1,&msm_ispif_subdev_ops);
            plVar8[0x17] = (long)&msm_ispif_internal_ops;
            *(uint *)((long)plVar8 + 0xa4) = *(uint *)((long)plVar8 + 0xa4) | 4;
            snprintf(plVar8 + 0x19,0x20,&DAT_ffffff8009a3ba0a);
            plVar8[0x1e] = (long)plVar8;
            param_1[0x15] = (long)plVar1;
            media_entity_pads_init(plVar1,0,0);
            lVar17 = *param_1;
            *(undefined4 *)(plVar8 + 0x28) = 0x10001;
            *(undefined4 *)((long)plVar8 + 0x34) = 0x10f02;
            plVar8[5] = lVar17;
            iVar6 = msm_sd_register(plVar1);
            if (iVar6 == 0) {
              msm_cam_copy_v4l2_subdev_fops(&msm_ispif_v4l2_subdev_fops);
              DAT_ffffff800a3065d0 = msm_ispif_subdev_fops_ioctl;
              DAT_ffffff800a3065d8 = msm_ispif_subdev_fops_ioctl;
              *(undefined **)(plVar8[0x20] + 0x1a8) = &msm_ispif_v4l2_subdev_fops;
              *(undefined4 *)(plVar8 + 0x3b) = 1;
              *(undefined4 *)((long)plVar8 + 0x19c) = 0;
              *(undefined4 *)(plVar8 + 0x43) = 0;
              __init_waitqueue_head
                        (plVar8 + 0x44,s__x_>wait_ffffff80098ec351,&__init_completion___key);
              *(undefined4 *)(plVar8 + 0x47) = 0;
              __init_waitqueue_head
                        (plVar8 + 0x48,s__x_>wait_ffffff80098ec351,&__init_completion___key);
              *(undefined4 *)(plVar8 + 0x4b) = 0;
              *(undefined4 *)((long)plVar8 + 0x25c) = 0;
              goto LAB_ffffff8008bf7214;
            }
            printk(&DAT_ffffff8009a3b47e,s_ispif_probe_ffffff8009a3ba46,iVar6);
          }
          msm_camera_unregister_irq(param_1,plVar8[0x2b],plVar8);
        }
        msm_camera_put_reg_base(param_1,plVar8[0x2c],s_ispif_ffffff8009a3ba0e,1);
      }
      msm_camera_put_clk_info
                (param_1,plVar8 + 0x40,plVar8 + 0x3f,
                 (int)plVar8[0x4d] + *(int *)((long)plVar8 + 0x264));
    }
    if (0 < (int)plVar8[0x52]) {
      lVar17 = 0;
      do {
        regulator_put(plVar8[lVar17 + 0x50]);
        plVar8[lVar17 + 0x50] = 0;
        lVar17 = lVar17 + 1;
      } while (lVar17 < (int)plVar8[0x52]);
    }
    if (0 < (int)plVar8[0x55]) {
      lVar17 = 0;
      do {
        regulator_put(plVar8[lVar17 + 0x53]);
        plVar8[lVar17 + 0x53] = 0;
        lVar17 = lVar17 + 1;
      } while (lVar17 < (int)plVar8[0x55]);
    }
  }
LAB_ffffff8008bf720c:
  kfree(plVar8);
LAB_ffffff8008bf7214:
  if (__stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar6;
}


// ===== msm_ispif_reset_hw @ ffffff8008bf9ab8

uint msm_ispif_reset_hw(long *param_1)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  undefined *puVar4;
  long *plVar5;
  uint uVar6;
  ulong uVar7;
  
  uVar2 = *(uint *)(param_1 + 0x55);
  *(undefined4 *)((long)param_1 + 0x26c) = 0;
  if (0 < (int)uVar2) {
    uVar7 = 0;
    plVar5 = param_1 + 0x53;
    uVar6 = 0xffffffff;
LAB_ffffff8008bf9aec:
    uVar1 = regulator_enable(*plVar5);
    if (uVar1 == 0) goto code_r0xffffff8008bf9af8;
    printk(&DAT_ffffff8009a3c0b0,s_msm_ispif_set_regulators_ffffff8009a3c097);
    if ((int)uVar7 != 0) {
      do {
        regulator_disable(param_1[(ulong)uVar6 + 0x53]);
        uVar6 = uVar6 - 1;
      } while (-1 < (int)uVar6);
    }
    if ((int)uVar1 < 0) {
      return uVar1;
    }
  }
LAB_ffffff8008bf9b44:
  uVar2 = msm_camera_clk_enable(*param_1 + 0x10,param_1[0x42],param_1[0x41],(int)param_1[0x4d],1);
  if ((int)uVar2 < 0) {
    printk(&DAT_ffffff8009a3c108,s_msm_ispif_reset_hw_ffffff8009a3c12e,uVar2);
    return uVar2;
  }
  *(undefined4 *)((long)param_1 + 0x26c) = 1;
  memset((long)param_1 + 0x2ac,0,8);
  *(undefined4 *)(param_1 + 0x4b) = 1;
  msm_camera_io_w(0xfe7f1fff,param_1[0x2c] + 8);
  lVar3 = wait_for_completion_interruptible_timeout(param_1 + 0x43,0x32);
  if (lVar3 < 1) {
    puVar4 = &DAT_ffffff8009a3c013;
LAB_ffffff8008bf9c98:
    printk(puVar4,s_msm_ispif_reset_hw_ffffff8009a3c12e);
    uVar2 = 0xffffff92;
  }
  else {
    if (1 < *(uint *)(param_1 + 0x4c)) {
      *(undefined4 *)((long)param_1 + 0x25c) = 1;
      msm_camera_io_w(0xfc7f1ff9,param_1[0x2c] + 0xc);
      lVar3 = wait_for_completion_interruptible_timeout(param_1 + 0x47,0x32);
      if (lVar3 < 1) {
        puVar4 = &DAT_ffffff8009a3c032;
        goto LAB_ffffff8008bf9c98;
      }
    }
    if ((uVar2 == 0) && (*(int *)((long)param_1 + 0x26c) == 1)) {
      uVar2 = msm_camera_clk_enable
                        (*param_1 + 0x10,param_1[0x42],param_1[0x41],(int)param_1[0x4d],0);
    }
    if (uVar2 == 0) {
      uVar6 = *(uint *)(param_1 + 0x55);
      if ((int)uVar6 < 1) {
        uVar2 = 0;
      }
      else {
        uVar2 = 0;
        uVar7 = 0;
        plVar5 = param_1 + 0x53;
        do {
          uVar1 = regulator_disable(*plVar5);
          uVar7 = uVar7 + 1;
          uVar2 = uVar1 | uVar2;
          plVar5 = plVar5 + 1;
        } while (uVar7 != uVar6);
        if (uVar2 != 0) {
          printk(&DAT_ffffff8009a3c077,s_msm_ispif_set_regulators_ffffff8009a3c097);
        }
      }
    }
  }
  return uVar2;
code_r0xffffff8008bf9af8:
  uVar7 = uVar7 + 1;
  uVar6 = uVar6 + 1;
  plVar5 = plVar5 + 1;
  if (uVar7 == uVar2) goto LAB_ffffff8008bf9b44;
  goto LAB_ffffff8008bf9aec;
}


// ===== vfe_probe @ ffffff8008bf68a0

undefined8 vfe_probe(long param_1)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined *puVar4;
  undefined8 *puVar5;
  uint uVar6;
  long lVar7;
  undefined8 uVar8;
  ulong uVar9;
  undefined8 uStack_78;
  undefined2 uStack_70;
  long lStack_68;
  
  lStack_68 = __stack_chk_guard;
  uStack_70 = 0;
  uStack_78 = 0;
  plVar1 = (long *)kmem_cache_alloc_trace(DAT_ffffff8009add628,0x14080c0,0x28);
  if (plVar1 == (long *)0x0) {
    uVar8 = 0xfffffff4;
  }
  else {
    lVar2 = kmem_cache_alloc_trace(DAT_ffffff8009add628,0x14080c0,0x20);
    plVar1[4] = lVar2;
    if (lVar2 == 0) {
      uVar8 = 0xfffffff4;
LAB_ffffff8008bf6ba0:
      kfree(plVar1);
    }
    else {
      *(undefined4 **)(lVar2 + 0x18) = &vfe_common_data;
      __mutex_init(&DAT_ffffff800a2e7558,s__vfe_common_data_vfe_common_mute_ffffff8009a3b8ea,
                   &vfe_probe___key);
      lVar2 = 0;
      lVar7 = -0x7ff5d1a2aa;
      vfe_common_data = 0;
      DAT_ffffff800a2e7580 = 0;
      DAT_ffffff800a2e2fa4 = 0;
      DAT_ffffff800a2e329c = 0;
      DAT_ffffff800a2e3594 = 0;
      DAT_ffffff800a2e388c = 0;
      DAT_ffffff800a2e3b84 = 0;
      DAT_ffffff800a2e3e7c = 0;
      DAT_ffffff800a2e4174 = 0;
      DAT_ffffff800a2e446c = 0;
      DAT_ffffff800a2e4764 = 0;
      DAT_ffffff800a2e4a5c = 0;
      DAT_ffffff800a2e4d54 = 0;
      DAT_ffffff800a2e504c = 0;
      DAT_ffffff800a2e5344 = 0;
      DAT_ffffff800a2e563c = 0;
      DAT_ffffff800a2e5934 = 0;
      DAT_ffffff800a2e5c2c = 0;
      do {
        *(undefined4 *)(lVar7 + -2) = 0;
        lVar2 = lVar2 + 1;
        lVar7 = lVar7 + 0xd0;
      } while (lVar2 != 0x1e);
      DAT_ffffff800a2e7d18 = &DAT_ffffff800a2e7d18;
      DAT_ffffff800a2e7d20 = &DAT_ffffff800a2e7d18;
      tasklet_init(&DAT_ffffff800a2e7d28,msm_isp_do_tasklet,&DAT_ffffff800a2e7d10);
      DAT_ffffff800a2e7d10 = 0;
      DAT_ffffff800a2f1fd8 = &DAT_ffffff800a2f1fd8;
      DAT_ffffff800a2f1fe0 = &DAT_ffffff800a2f1fd8;
      tasklet_init(&DAT_ffffff800a2f1fe8,msm_isp_do_tasklet,&DAT_ffffff800a2f1fd0);
      DAT_ffffff800a2f1fd0 = 0;
      DAT_ffffff800a2fc298 = &DAT_ffffff800a2fc298;
      DAT_ffffff800a2fc2a0 = &DAT_ffffff800a2fc298;
      tasklet_init(&DAT_ffffff800a2fc2a8,msm_isp_do_tasklet,&DAT_ffffff800a2fc290);
      DAT_ffffff800a2fc290 = 0;
      of_property_read_variable_u32_array
                (*(undefined8 *)(param_1 + 0x288),s_num_child_ffffff8009a3b90c,
                 (uint *)((long)plVar1 + 0xc),1,0);
      uVar6 = 0;
      if (*(int *)((long)plVar1 + 0xc) != 0) {
        uVar9 = 0;
        do {
          snprintf(&uStack_78,10,s_qcom_vfe_d_ffffff8009a3b916,uVar9 & 0xffffffff);
          plVar3 = (long *)of_find_node_by_name(0,&uStack_78);
          if (plVar3 == (long *)0x0) {
            puVar4 = &DAT_ffffff8009a3b921;
            puVar5 = &uStack_78;
LAB_ffffff8008bf6b68:
            printk(puVar4,s_vfe_probe_ffffff8009a3b94b,puVar5);
            uVar8 = 0;
LAB_ffffff8008bf6b98:
            kfree(plVar1[4]);
            goto LAB_ffffff8008bf6ba0;
          }
          lVar2 = of_find_device_by_node();
          if (lVar2 == 0) {
            puVar5 = (undefined8 *)*plVar3;
            puVar4 = &DAT_ffffff8009a3b955;
            goto LAB_ffffff8008bf6b68;
          }
          plVar1[uVar9 + 2] = lVar2;
          lVar7 = *(long *)(plVar1[4] + 0x18);
          *(long *)(lVar2 + 0xa0) = lVar7;
          if (*(long *)(lVar2 + 0xa8) == 0) {
            puVar4 = &DAT_ffffff8009a3b97c;
LAB_ffffff8008bf6b88:
            printk(puVar4,s_vfe_set_common_data_ffffff8009a3b99d);
            uVar8 = 0xffffffff;
            goto LAB_ffffff8008bf6b98;
          }
          plVar3 = *(long **)(*(long *)(lVar2 + 0xa8) + 0xe8);
          if (plVar3 == (long *)0x0) {
            puVar4 = &DAT_ffffff8009a3b9b1;
            goto LAB_ffffff8008bf6b88;
          }
          plVar3[1] = lVar7;
          *(undefined **)(lVar7 + 8) = &dualvfe;
          uVar9 = uVar9 + 1;
          *(long **)(*(long *)(plVar3[1] + 8) + (long)*(int *)(*plVar3 + 8) * 8 + 0x38) =
               plVar3 + 0x57;
          *(long **)(*(long *)(plVar3[1] + 8) + (long)*(int *)(*plVar3 + 8) * 8 + 0x28) =
               plVar3 + 0x9d;
          *(long **)(*(long *)(plVar3[1] + 8) + (long)*(int *)(*plVar3 + 8) * 8) = plVar3;
          uVar6 = *(uint *)((long)plVar1 + 0xc);
        } while (uVar9 < uVar6);
      }
      uVar8 = 0;
      *(uint *)(plVar1 + 1) = uVar6;
      *plVar1 = param_1;
    }
  }
  if (__stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar8;
}


// ===== msm_csiphy_cphy_irq_config @ ffffff8008b9d008

void msm_csiphy_cphy_irq_config(long param_1)

{
  long lVar1;
  uint uVar2;
  long lVar3;
  
  lVar3 = *(long *)(param_1 + 0x298);
  lVar1 = *(long *)(param_1 + 0x2d8);
  if (*(char *)(param_1 + 0x59c) == '\0') {
    msm_camera_io_w(*(undefined4 *)(lVar1 + 0x19c),lVar3 + (ulong)*(uint *)(lVar1 + 0x198));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1a4),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1a0));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1ac),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1a8));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1b4),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1b0));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1bc),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1b8));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1c4),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1c0));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1cc),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1c8));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1d4),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1d0));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1dc),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1d8));
    msm_camera_io_w(*(undefined4 *)(*(long *)(param_1 + 0x2d8) + 0x1e4),
                    lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1e0));
    uVar2 = *(uint *)(*(long *)(param_1 + 0x2d8) + 0x1ec);
    lVar3 = lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x1e8);
  }
  else {
    uVar2 = (uint)*(ushort *)(lVar1 + 0x6e4);
    msm_camera_io_w(uVar2,lVar3 + (ulong)*(uint *)(lVar1 + 0x6e0));
    msm_camera_io_w(uVar2,lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x6e0) + 4);
    msm_camera_io_w(uVar2,lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x6e0) + 8);
    msm_camera_io_w(uVar2,lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x6e0) + 0xc);
    msm_camera_io_w(uVar2,lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x6e8));
    lVar3 = lVar3 + (ulong)*(uint *)(*(long *)(param_1 + 0x2d8) + 0x6e8) + 4;
  }
  msm_camera_io_w(uVar2,lVar3);
  return;
}


