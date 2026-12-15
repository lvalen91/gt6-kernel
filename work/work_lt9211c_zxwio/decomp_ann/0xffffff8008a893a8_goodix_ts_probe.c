/* goodix_ts_probe @ 0xffffff8008a893a8/*goodix_ts_probe*/ body ffffff8008a893a8-ffffff8008a89e03 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int goodix_ts_probe(long param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  bool bVar5;
  char cVar6;
  byte bVar7;
  ushort uVar8;
  undefined2 uVar9;
  int iVar10;
  int iVar11;
  undefined4 uVar12;
  uint uVar13;
  uint extraout_var_01;
  undefined2 extraout_var;
  ulong uVar14;
  undefined4 *puVar15;
  undefined2 extraout_var_00;
  undefined8 uVar16;
  ushort uVar17;
  uint uVar18;
  uint uVar19;
  long lVar20;
  undefined4 *puVar21;
  undefined4 *puVar22;
  undefined1 auStack_7c [4];
  undefined1 auStack_78 [4];
  undefined1 auStack_74 [4];
  ulong uStack_70;
  undefined1 auStack_64 [4];
  undefined1 auStack_60 [4];
  undefined1 auStack_5c [4];
  long lStack_58;
  
  lStack_58 = ___stack_chk_guard;
  lVar20 = *(long *)(param_1 + 0x298);
  iVar10 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099f0a99/*"ScreenChip"*/);
  printk(0xffffff80099f0aa4/*"<<-GTP-ERROR->> GTP Driver Version: %s\n"*/,0xffffff80099f0acc/*"V2.2<2014/01/14>"*/);
  printk(0xffffff80099f0add/*"<<-GTP-ERROR->> ZXW GTP I2C Address: 0x%02x\n"*/,*(undefined2 *)(param_1 + 2));
  iVar11 = zxw_get_touch_type();
  if (iVar11 == 6) {
    _g_ts = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add638,0x14080c0,0x108);
    memset(_g_ts,0,0x108);
    zxw_get_touch_width_height();
    *(undefined2 *)(_g_ts + 0x20) = extraout_var;
    uVar8 = zxw_get_touch_width_height();
    puVar15 = _g_ts;
    uVar17 = *(ushort *)(_g_ts + 0x20);
    *(ushort *)((long)_g_ts + 0x82) = uVar8;
    if (uVar8 < uVar17) {
      *(ushort *)(puVar15 + 0x20) = uVar8;
      *(ushort *)((long)puVar15 + 0x82) = uVar17;
    }
    gtp_request_input_dev(param_1);
    printk(0xffffff80099f0b0a/*"<<-GTP-ERROR->> Virtual GTP abs_x_max : %d abs_y_max : %d\n"*/,*(undefined2 *)(_g_ts + 0x20),*(undefined2 *)((long)_g_ts + 0x82));
  }
  else {
    iVar11 = zxw_get_touch_type();
    if (((iVar11 == 1) || (iVar11 = zxw_get_touch_type(), iVar11 == 4)) ||
       (iVar11 = zxw_get_touch_type(), iVar11 == 0x65)) {
      iVar11 = zxw_get_touch_type();
      if ((iVar11 != 4) || (*(short *)(param_1 + 2) == 0x5d)) {
        printk(0xffffff80099f0b89/*<KERN_3>"%s() start\n"*/,0xffffff80099f0b97/*"goodix_ts_probe"*/);
        iVar11 = zxw_get_touch_type();
        if (iVar11 == 0x65) {
          _screen_touch_hx = is_hx_screen_touch();
        }
        printk(0xffffff80099f0ba7/*<KERN_3>"dscreen_touch_hx:%d\n"*/,_screen_touch_hx);
        _i2c_connect_client = param_1;
        uVar14 = (**(code **)(*(long *)(*(long *)(param_1 + 0x18) + 0x10) + 0x10))();
        if ((uVar14 & 1) == 0) {
          printk(0xffffff80099f0bbe/*"<<-GTP-ERROR->> I2C check functionality failed.\n"*/);
          iVar11 = -0x13;
          goto LAB_ffffff8008a894a8;
        }
        puVar15 = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add638,0x14080c0,0x108);
        if (puVar15 == (undefined4 *)0x0) {
          printk(0xffffff80099f0bef/*"<<-GTP-ERROR->> Alloc GFP_KERNEL memory failed.\n"*/);
          iVar11 = -0xc;
          goto LAB_ffffff8008a894a8;
        }
        memset(puVar15,0,0x108);
        if (lVar20 == 0) {
          uVar16 = 0xffffff80099f0c20/*"no device tree\n"*/;
        }
        else {
          iVar11 = of_property_read_variable_u32_array(lVar20,0xffffff80099f0c30/*"tp-size"*/,auStack_7c,1,0);
          if (-1 < iVar11) {
            uVar12 = of_get_named_gpio_flags(lVar20,0xffffff80099f0c4a/*"touch-gpio"*/,0,puVar15 + 0x3e);
            puVar21 = puVar15 + 0x37;
            *puVar21 = uVar12;
            uVar12 = of_get_named_gpio_flags(lVar20,0xffffff80099f3710/*"reset-gpio"*/,0,auStack_74);
            puVar22 = puVar15 + 0x39;
            *puVar22 = uVar12;
            uVar12 = of_get_named_gpio_flags(lVar20,0xffffff80099f0c55/*"power-gpio"*/,0,auStack_78);
            puVar15[0x38] = uVar12;
            iVar11 = of_property_read_variable_u32_array(lVar20,0xffffff80099f0c60/*"max-x"*/,auStack_7c,1,0);
            if (-1 < iVar11) {
              iVar11 = of_property_read_variable_u32_array(lVar20,0xffffff80099f0c66/*"max-y"*/,auStack_7c,1,0)
              ;
              if (iVar11 < 0) {
                uVar16 = 0xffffff80099f0c6c/*"no max-y defined\n"*/;
                goto LAB_ffffff8008a898fc;
              }
              *(undefined1 *)(puVar15 + 0x3c) = 0;
              *(undefined8 *)(puVar15 + 0x16) = 0xfffffffe0;
              *(undefined4 **)(puVar15 + 0x18) = puVar15 + 0x18;
              uVar12 = puVar15[0x39];
              *(undefined4 **)(puVar15 + 0x1a) = puVar15 + 0x18;
              *(code **)(puVar15 + 0x1c) = goodix_ts_work_func;
              *(long *)(puVar15 + 2) = param_1;
              *puVar15 = 0;
              *(undefined4 **)(param_1 + 0xb8) = puVar15;
              *(undefined1 *)((long)puVar15 + 0x89) = 0;
              iVar11 = gpio_request(uVar12,0xffffff80099f0f0f/*"GTP_RST_PORT"*/);
              if (iVar11 < 0) {
                printk(0xffffff80099f0f1c/*"<<-GTP-ERROR->> 2Failed to request GPIO:%d, ERRNO:%d\n"*/,*puVar22,iVar11);
LAB_ffffff8008a89944:
                gpio_free(*puVar22);
                iVar11 = -0x13;
LAB_ffffff8008a89950:
                printk(0xffffff80099f0c7e/*"<<-GTP-ERROR->> GTP request IO port failed.\n"*/);
              }
              else {
                iVar11 = gpio_request(*puVar21,0xffffff80099f0f52/*"GTP_INT_IRQ"*/);
                if (iVar11 < 0) {
                  printk(0xffffff80099f0f5e/*"<<-GTP-ERROR->> 3Failed to request GPIO:%d, ERRNO:%d\n"*/,*puVar21,iVar11);
                  puVar22 = puVar21;
                  goto LAB_ffffff8008a89944;
                }
                gpio_to_desc(*puVar21);
                gpiod_direction_input();
                gpio_to_desc(puVar15[0x39]);
                gpiod_direction_input();
                gtp_reset_guitar(*(undefined8 *)(puVar15 + 2),0x14);
                gpio_to_desc(puVar15[0x37]);
                gpiod_direction_input();
                iVar11 = (int)(char)iVar11;
                if (iVar11 < 0) goto LAB_ffffff8008a89950;
                if (iVar10 == 0x17) {
                  msleep(500);
                }
                iVar10 = zxw_get_touch_type();
                if (iVar10 == 0x65) {
LAB_ffffff8008a89784:
                  bVar7 = zxw_get_touch_rotation();
                  zxw_get_touch_width_height();
                  uVar13 = zxw_get_touch_width_height();
                  *(undefined1 *)((long)puVar15 + 0x8a) = 0xf0;
                  if ((*(short *)(puVar15 + 0x20) == 0) && (*(short *)((long)puVar15 + 0x82) == 0))
                  {
                    iVar10 = gtp_i2c_read_dbl_check
                                       (*(undefined8 *)(puVar15 + 2),0x8146,&uStack_70,1);
                    if (((iVar10 == 1) &&
                        (((iVar10 = gtp_i2c_read_dbl_check
                                              (*(undefined8 *)(puVar15 + 2),0x8147,auStack_5c,1),
                          iVar10 == 1 &&
                          (iVar10 = gtp_i2c_read_dbl_check
                                              (*(undefined8 *)(puVar15 + 2),0x8148,auStack_60,1),
                          iVar10 == 1)) &&
                         (iVar10 = gtp_i2c_read_dbl_check
                                             (*(undefined8 *)(puVar15 + 2),0x8149,auStack_64,1),
                         iVar10 == 1)))) &&
                       (iVar10 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/), iVar10 == 0x50
                       )) {
                      printk(0xffffff80099f0fc5/*"<<-GTP-ERROR->> x_low : 0x%x x_high : 0x%x y_low : 0x%x y_high : 0x%x\n"*/,uStack_70 & 0xff,auStack_5c[0],auStack_60[0],
                             auStack_64[0]);
                      *(ushort *)(puVar15 + 0x20) = CONCAT11(auStack_5c[0],(undefined1)uStack_70);
                      *(ushort *)((long)puVar15 + 0x82) = CONCAT11(auStack_64[0],auStack_60[0]);
                      printk(0xffffff80099f100c/*<KERN_3>"register  ts->abs_x_max : %d, register ts->abs_y_max : %d\n"*/);
                      uVar17 = *(ushort *)(puVar15 + 0x20);
                      uVar8 = *(ushort *)((long)puVar15 + 0x82);
                      uVar18 = (uint)uVar8;
                      uVar19 = (uint)uVar17;
                      if (uVar19 < uVar8) {
                        if ((extraout_var_01 & 0xffff) <= (uVar13 & 0xffff))
                        goto LAB_ffffff8008a898a8;
LAB_ffffff8008a89c80:
                        *(ushort *)(puVar15 + 0x20) = uVar8;
                        *(ushort *)((long)puVar15 + 0x82) = uVar17;
                      }
                      else {
                        if ((extraout_var_01 & 0xffff) < (uVar13 & 0xffff))
                        goto LAB_ffffff8008a89c80;
LAB_ffffff8008a898a8:
                        uVar19 = uVar18;
                        uVar18 = (uint)uVar17;
                      }
                      uVar13 = uVar18;
                      if ((bVar7 | 2) == 3) {
                        *(short *)(puVar15 + 0x20) = (short)uVar19;
                        *(short *)((long)puVar15 + 0x82) = (short)uVar18;
                        uVar13 = uVar19;
                        uVar19 = uVar18;
                      }
                      uVar18 = 0x400;
                      if (0x31 < uVar13 - 0x401) {
                        uVar18 = uVar13;
                      }
                      uVar1 = uVar18 - 0x439 & 0xffff;
                      uVar2 = 0x438;
                      if (0x4f < uVar1) {
                        uVar2 = uVar18;
                      }
                      uVar18 = 0x500;
                      if (0x7f < (uVar2 - 0x501 & 0xffff)) {
                        uVar18 = uVar2;
                      }
                      if (((uVar13 - 0x401 < 0x32) || (uVar1 < 0x50)) ||
                         (((uVar2 - 0x501 & 0xffff) < 0x80 || ((uVar18 - 0x781 & 0xffff) < 0x100))))
                      {
                        uVar9 = 0x780;
                        if (0xff < (uVar18 - 0x781 & 0xffff)) {
                          uVar9 = (short)uVar18;
                        }
                        *(undefined2 *)(puVar15 + 0x20) = uVar9;
                      }
                      uVar13 = 0x1e0;
                      if (0x31 < uVar19 - 0x1e1) {
                        uVar13 = uVar19;
                      }
                      uVar18 = uVar13 - 0x21d & 0xffff;
                      uVar1 = 0x21c;
                      if (0x31 < uVar18) {
                        uVar1 = uVar13;
                      }
                      uVar13 = 600;
                      if (0x3b < (uVar1 - 0x259 & 0xffff)) {
                        uVar13 = uVar1;
                      }
                      uVar2 = 0x2d0;
                      if (0x2c < (uVar13 - 0x2d1 & 0xffff)) {
                        uVar2 = uVar13;
                      }
                      uVar3 = 0x438;
                      if (0x3b < (uVar2 - 0x439 & 0xffff)) {
                        uVar3 = uVar2;
                      }
                      uVar4 = 0x4b0;
                      if (0x45 < (uVar3 - 0x4b1 & 0xffff)) {
                        uVar4 = uVar3;
                      }
                      if (((uVar19 - 0x1e1 < 0x32) || (uVar18 < 0x32)) ||
                         (((uVar1 - 0x259 & 0xffff) < 0x3c ||
                          (((((uVar13 - 0x2d1 & 0xffff) < 0x2d || ((uVar2 - 0x439 & 0xffff) < 0x3c))
                            || ((uVar3 - 0x4b1 & 0xffff) < 0x46)) ||
                           ((uVar4 - 0x5a1 & 0xffff) < 0x80)))))) {
                        uVar17 = 0x5a0;
                        if (0x7f < (uVar4 - 0x5a1 & 0xffff)) {
                          uVar17 = (ushort)uVar4;
                        }
                        goto LAB_ffffff8008a89a34;
                      }
                    }
                    else {
                      zxw_get_touch_width_height();
                      *(undefined2 *)(puVar15 + 0x20) = extraout_var_00;
                      uVar9 = zxw_get_touch_width_height();
                      *(undefined2 *)((long)puVar15 + 0x82) = uVar9;
                      printk(0xffffff80099f0fc5/*"<<-GTP-ERROR->> x_low : 0x%x x_high : 0x%x y_low : 0x%x y_high : 0x%x\n"*/,uStack_70 & 0xff,auStack_5c[0],auStack_60[0],
                             auStack_64[0]);
                      printk(0xffffff80099f1049/*<KERN_3>"abs_x_max0 = %d,abs_y_max=%d\n"*/,*(undefined2 *)(puVar15 + 0x20),
                             *(undefined2 *)((long)puVar15 + 0x82));
                      uVar17 = *(ushort *)(puVar15 + 0x20);
                      if (*(ushort *)((long)puVar15 + 0x82) < uVar17) {
                        *(ushort *)(puVar15 + 0x20) = *(ushort *)((long)puVar15 + 0x82);
LAB_ffffff8008a89a34:
                        *(ushort *)((long)puVar15 + 0x82) = uVar17;
                      }
                    }
                    uVar8 = uRamffffff800a11edd3;
                    uVar17 = uRamffffff800a11edd1;
                    _touchscreen_width = (uint)uRamffffff800a11edd1;
                    bVar5 = 0x800 < _touchscreen_width;
                    uVar13 = (uint)uRamffffff800a11edd3;
                    _touchscreen_height = uVar13;
                    *(byte *)((long)puVar15 + 0x85) = bRamffffff800a11edd6 & 3;
                    if (bVar5) {
                      uVar17 = 0;
                      _touchscreen_width = 0;
                    }
                    if (0x800 < uVar13) {
                      uVar8 = 0;
                      _touchscreen_height = 0;
                    }
                    printk(0xffffff80099f1069/*<KERN_3>"touchscreen_width = %d,touchscreen_height=%d\n"*/,uVar17,uVar8);
                    printk(0xffffff80099f1099/*<KERN_3>"abs_x_max = %d,abs_y_max=%d\n"*/,*(undefined2 *)(puVar15 + 0x20),
                           *(undefined2 *)((long)puVar15 + 0x82));
                  }
                  msleep(10);
                  _gt91xx_config_proc = proc_create(0xffffff80099f0d0f/*"gt9xx_config"*/,0x1b6,0,&config_proc_ops);
                  uVar16 = 0xffffff80099f0d1c/*<KERN_3>"create_proc_entry %s failed\n"*/;
                  if (_gt91xx_config_proc != 0) {
                    uVar16 = 0xffffff80099f0d3b/*<KERN_3>"create proc entry %s success"*/;
                  }
                  printk(uVar16,0xffffff80099f0d0f/*"gt9xx_config"*/);
                  cVar6 = gtp_request_input_dev(param_1,puVar15);
                  if (cVar6 < '\0') {
                    printk(0xffffff80099f0d5a/*"<<-GTP-ERROR->> GTP request input dev failed\n"*/);
                  }
                  gpio_to_desc(puVar15[0x37]);
                  iVar10 = gpiod_to_irq();
                  puVar15[0x36] = iVar10;
                  if (iVar10 == 0) {
                    printk(0xffffff80099f118b/*"<<-GTP-ERROR->>    ts->irq  error \n\n"*/);
                    iVar10 = 1;
LAB_ffffff8008a89b90:
                    printk(0xffffff80099f11b0/*"<<-GTP-ERROR->> Request IRQ failed!ERRNO:%d.\n"*/,iVar10);
                    gpio_to_desc(puVar15[0x37]);
                    gpiod_direction_input();
                    gpio_free(puVar15[0x37]);
                    hrtimer_init(puVar15 + 6,1,1);
                    *(code **)(puVar15 + 0x10) = goodix_ts_timer_handler;
                    hrtimer_start_range_ns(puVar15 + 6,1000000000,0,1);
                    if (puVar15[0x1f] != 0) goto LAB_ffffff8008a89c34;
                  }
                  else {
                    *(int *)(*(long *)(puVar15 + 2) + 0x318) = iVar10;
                    iVar10 = devm_request_threaded_irq
                                       (*(long *)(puVar15 + 2) + 0x20,puVar15[0x36],0,
                                        goodix_ts_irq_handler,*(ulong *)(puVar15 + 0x3e) | 0x2080,
                                        *(long *)(puVar15 + 2) + 4,puVar15);
                    if (iVar10 != 0) {
                      printk(0xffffff80099f1159/*"<<-GTP-ERROR->> Cannot allocate ts INT!ERRNO:%d\n\n"*/,iVar10);
                      goto LAB_ffffff8008a89b90;
                    }
                    uVar16 = _raw_spin_lock_irqsave(puVar15);
                    if (puVar15[0x1e] == 0) {
                      puVar15[0x1e] = 1;
                      disable_irq_nosync(*(undefined4 *)(*(long *)(puVar15 + 2) + 0x318));
                    }
                    _raw_spin_unlock_irqrestore(puVar15,uVar16);
                    puVar15[0x1f] = 1;
LAB_ffffff8008a89c34:
                    uVar16 = _raw_spin_lock_irqsave(puVar15);
                    if (puVar15[0x1e] != 0) {
                      enable_irq(*(undefined4 *)(*(long *)(puVar15 + 2) + 0x318));
                      puVar15[0x1e] = 0;
                    }
                    _raw_spin_unlock_irqrestore(puVar15,uVar16);
                  }
                  _g_ts = puVar15;
                  zxw_set_touch_type(1);
                  goto LAB_ffffff8008a894a4;
                }
                cVar6 = gtp_i2c_test(param_1);
                if (cVar6 < '\0') {
                  *(undefined2 *)(param_1 + 2) = 0x5d;
                  printk(0xffffff80099f0cab/*<KERN_3>"client->addr:0x%02X\n"*/);
                }
                cVar6 = gtp_i2c_test(param_1);
                if (cVar6 < '\0') {
                  printk(0xffffff80099f0cc2/*<KERN_3>"<%s>_%d    I2C communication ERROR!\n"*/,0xffffff80099f0b97/*"goodix_ts_probe"*/,0xd2f);
                }
                else {
                  uStack_70 = 0x4081;
                  iVar11 = gtp_i2c_read(param_1,&uStack_70,8);
                  if (-1 < iVar11) goto LAB_ffffff8008a89784;
                  printk(0xffffff80099f0a45/*"<<-GTP-ERROR->> GTP read version failed\n"*/);
                  printk(0xffffff80099f0ce9/*"<<-GTP-ERROR->> Read version failed.\n"*/);
                }
                printk(0xffffff80099f0d88/*<KERN_3>"   <%s>_%d  prob error !!!!!!!!!!!!!!!\n"*/,0xffffff80099f0b97/*"goodix_ts_probe"*/,0xd7a);
                fb_unregister_client(puVar15 + 0x24);
                gpio_free(puVar15[0x39]);
                gpio_free(puVar15[0x37]);
              }
              fb_unregister_client(puVar15 + 0x24);
              kfree(puVar15);
              goto LAB_ffffff8008a894a8;
            }
          }
          uVar16 = 0xffffff80099f0c38/*"no max-x defined\n"*/;
        }
LAB_ffffff8008a898fc:
        dev_err(param_1 + 0x20,uVar16);
        iVar11 = -0x16;
        goto LAB_ffffff8008a894a8;
      }
      printk(0xffffff80099f0b6e/*<KERN_3>"Touch Screen NOT KSW !!!"*/);
    }
    else {
      printk(0xffffff80099f0b45/*<KERN_3>"Touch Screen Configed is NOT goodix!!!"*/);
    }
  }
LAB_ffffff8008a894a4:
  iVar11 = 0;
LAB_ffffff8008a894a8:
  if (___stack_chk_guard != lStack_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar11;
}


