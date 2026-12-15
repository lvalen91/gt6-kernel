/* msm_sensor_driver_parse @ 0xffffff8008bae618/*msm_sensor_driver_parse*/ body ffffff8008bae618-ffffff8008baeab7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong msm_sensor_driver_parse(long param_1)

{
  long *plVar1;
  uint uVar2;
  int iVar3;
  long lVar4;
  char *fmt;
  undefined8 uVar5;
  ulong uVar6;
  long lVar7;
  uint uStack_5c;
  long lStack_58;
  
  lStack_58 = ___stack_chk_guard;
  lVar4 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x28);
  *(long *)(param_1 + 0xb60) = lVar4;
  if (lVar4 == 0) {
    uVar6 = 0xfffffff4;
    goto LAB_ffffff8008bae758;
  }
  lVar4 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x20);
  *(long *)(param_1 + 8) = lVar4;
  if (lVar4 == 0) {
    uVar6 = 0xfffffff4;
  }
  else {
    uVar5 = *(undefined8 *)(param_1 + 3000);
    lVar4 = kmem_cache_alloc_trace(uRamffffff8009add638,0x14080c0,0x140);
    *(long *)(param_1 + 0x18) = lVar4;
    if (lVar4 == 0) {
      uVar6 = 0xfffffff4;
LAB_ffffff8008bae738:
      printk((char *)0xffffff8009a30680/*<KERN_3>"failed: rc %d"*/,uVar6);
    }
    else {
      uVar2 = of_property_read_variable_u32_array(uVar5,0xffffff80099374c2/*"cell-index"*/,&uStack_5c,1,0);
      if ((int)uVar2 < 0) {
        uVar6 = (ulong)uVar2;
        printk((char *)0xffffff8009a30722/*<KERN_3>"failed: cell-index rc %d"*/,uVar6);
LAB_ffffff8008bae730:
        kfree(lVar4);
        goto LAB_ffffff8008bae738;
      }
      if (3 < uStack_5c) {
        fmt = (char *)0xffffff8009a3073d/*<KERN_3>"failed: cell-index %d"*/;
LAB_ffffff8008bae728:
        printk(fmt);
        uVar6 = 0xffffffea;
        goto LAB_ffffff8008bae730;
      }
      *(uint *)(param_1 + 0xbb0) = uStack_5c;
      if (*(long *)(&g_sctrl + (ulong)uStack_5c * 8) != 0) {
        fmt = (char *)0xffffff8009a30755/*<KERN_3>"failed: sctrl already filled for cell_id %d"*/;
        goto LAB_ffffff8008bae728;
      }
      uVar2 = of_property_read_string_helper(uVar5,0xffffff8009a30783/*"qcom,special-support-sensors"*/,0,0,0);
      uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
      if (9 < (int)uVar2) {
        uVar2 = 10;
      }
      *(uint *)(lVar4 + 0x78) = uVar2;
      if (uVar2 != 0) {
        uVar6 = 0;
        lVar7 = lVar4 + 0x28;
        do {
          iVar3 = of_property_read_string_helper
                            (uVar5,0xffffff8009a30783/*"qcom,special-support-sensors"*/,lVar7,1,uVar6 & 0xffffffff);
          if (iVar3 < 0) {
            *(undefined4 *)(lVar4 + 0x78) = 0;
            break;
          }
          uVar6 = uVar6 + 1;
          lVar7 = lVar7 + 8;
        } while ((long)uVar6 < (long)*(int *)(lVar4 + 0x78));
      }
      plVar1 = (long *)(lVar4 + 0xa0);
      uVar2 = msm_sensor_get_sub_module_index(uVar5,plVar1);
      if ((int)uVar2 < 0) {
        uVar6 = (ulong)uVar2;
        printk((char *)0xffffff8009a302a1/*<KERN_3>"failed"*/);
        goto LAB_ffffff8008bae730;
      }
      uVar2 = msm_camera_get_dt_vreg_data(uVar5,(undefined8 *)(lVar4 + 0xe0),lVar4 + 0xe8);
      if ((int)uVar2 < 0) {
        uVar6 = (ulong)uVar2;
        printk((char *)0xffffff8009a307a0/*<KERN_3>"failed: msm_camera_get_dt_vreg_data rc %d"*/,uVar6);
LAB_ffffff8008bae910:
        kfree(*plVar1);
        goto LAB_ffffff8008bae730;
      }
      uVar2 = msm_sensor_driver_get_gpio_data(lVar4 + 0xd8,uVar5);
      if ((int)uVar2 < 0) {
        uVar6 = (ulong)uVar2;
        printk((char *)0xffffff8009a307cc/*<KERN_3>"failed: msm_sensor_driver_get_gpio_data rc %d"*/,uVar6);
        kfree(*(undefined8 *)(lVar4 + 0xe0));
        goto LAB_ffffff8008bae910;
      }
      iVar3 = of_property_read_variable_u32_array
                        (uVar5,0xffffff8009a307fc/*"qcom,secure"*/,(undefined4 *)(param_1 + 0xbcc),1,0);
      if (iVar3 < 0) {
        *(undefined4 *)(param_1 + 0xbcc) = 0;
      }
      iVar3 = of_property_read_variable_u32_array
                        (uVar5,0xffffff8009a2cf44/*"qcom,cci-master"*/,(undefined4 *)(param_1 + 0xb58),1,0);
      if (iVar3 < 0) {
        *(undefined4 *)(param_1 + 0xb58) = 0;
      }
      iVar3 = of_property_read_variable_u32_array(uVar5,0xffffff8009a30808/*"qcom,mount-angle"*/,*plVar1 + 0xa0,1,0);
      if (iVar3 < 0) {
        *(undefined1 *)(*plVar1 + 0x9c) = 0;
        *(undefined4 *)(*plVar1 + 0xa0) = 0;
      }
      else {
        *(undefined1 *)(*plVar1 + 0x9c) = 1;
      }
      iVar3 = of_property_read_variable_u32_array(uVar5,0xffffff8009a30819/*"qcom,sensor-position"*/,*plVar1 + 0xa8,1,0);
      if (iVar3 < 0) {
        *(undefined4 *)(*plVar1 + 0xa8) = 0x101;
      }
      iVar3 = of_property_read_variable_u32_array(uVar5,0xffffff8009a3082e/*"qcom,sensor-mode"*/,*plVar1 + 0xa4,1,0);
      if (iVar3 < 0) {
        *(undefined4 *)(*plVar1 + 0xa4) = 4;
      }
      of_property_read_string(uVar5,0xffffff8009a3083f/*"qcom,vdd-cx-name"*/,lVar4 + 0xa8);
      lVar4 = of_find_property(uVar5,0xffffff8009a30850/*"qcom,mclk-23880000"*/,0);
      *(uint *)(param_1 + 0xbc4) = (uint)(lVar4 != 0);
      __mutex_init(*(undefined8 *)(param_1 + 8),0xffffff8009a30690/*"s_ctrl->msm_sensor_mutex"*/,&msm_sensor_driver_parse___key);
      *(undefined1 *)(param_1 + 0xb70) = 1;
      *(undefined **)(param_1 + 0xb68) = &msm_sensor_driver_subdev_info;
      uVar2 = msm_sensor_init_default_params(param_1);
      uVar6 = (ulong)uVar2;
      if (-1 < (int)uVar2) {
        if (_zxw_camera_config == 1) {
          printk((char *)0xffffff8009a29aa8/*<KERN_3>"zxw_camera_test: %s, %d"*/,0xffffff8009a306d8/*"msm_sensor_driver_parse"*/,0x5f0);
          __mutex_init(param_1 + 0xbd8,0xffffff8009a306f0/*"&s_ctrl->s_init.imutex"*/,&msm_sensor_driver_parse___key_54);
          __init_waitqueue_head
                    (param_1 + 0xd50,0xffffff8009a30707/*"&s_ctrl->s_init.state_wait"*/,&msm_sensor_driver_parse___key_56);
        }
        *(long *)(&g_sctrl + (ulong)*(uint *)(param_1 + 0xbb0) * 8) = param_1;
        goto LAB_ffffff8008bae758;
      }
      printk((char *)0xffffff8009a306a9/*<KERN_3>"failed: msm_sensor_init_default_params rc %d"*/,uVar6);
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
  return uVar6;
}


