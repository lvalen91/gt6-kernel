/* fts_ts_probe @ 0xffffff8008a8db30 body ffffff8008a8db30-ffffff8008a8eaf7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int fts_ts_probe(long param_1)

{
  short sVar1;
  char cVar2;
  char cVar3;
  int iVar4;
  undefined4 uVar5;
  uint uVar6;
  int iVar7;
  uint extraout_var;
  ulong uVar8;
  long *plVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  uint *puVar12;
  undefined2 uVar13;
  short *psVar14;
  long lVar15;
  long lVar16;
  undefined8 uVar17;
  int iVar18;
  undefined4 uStack_80;
  undefined2 uStack_7c;
  undefined8 uStack_78;
  undefined8 uStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  printk(0xffffff80099f311a,0xffffff80099f3150);
  uVar8 = (**(code **)(*(long *)(*(long *)(param_1 + 0x18) + 0x10) + 0x10))();
  if ((uVar8 & 1) == 0) {
    printk(0xffffff80099f315d,0xffffff80099f3150);
    iVar4 = -0x13;
    goto LAB_ffffff8008a8e2e8;
  }
  plVar9 = (long *)kmem_cache_alloc_trace(uRamffffff8009add640,0x14080c0,0x398);
  if (plVar9 == (long *)0x0) {
    printk(0xffffff80099f317f,0xffffff80099f3150);
    iVar4 = -0xc;
    goto LAB_ffffff8008a8e2e8;
  }
  *plVar9 = param_1;
  _fts_data = plVar9;
  plVar9[2] = param_1 + 0x20;
  *(undefined8 *)((long)plVar9 + 0x204) = 1;
  *(undefined4 *)(plVar9 + 0x70) = 1;
  *(long **)(param_1 + 0xb8) = plVar9;
  iVar4 = zxw_get_touch_type();
  if ((iVar4 != 2) && (iVar4 = zxw_get_touch_type(), iVar4 != 0)) {
    printk(0xffffff80099f3229,0xffffff80099f325f);
LAB_ffffff8008a8dc1c:
    printk(0xffffff80099f31e9,0xffffff80099f3150);
    iVar4 = 0;
    goto LAB_ffffff8008a8e2e8;
  }
  printk(0xffffff80099f2f04,0xffffff80099f325f);
  printk(0xffffff80099f3272,0xffffff80099f325f,0xffffff80099f3285);
  puVar10 = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x5c);
  plVar9[5] = (long)puVar10;
  if (puVar10 == (undefined4 *)0x0) {
    printk(0xffffff80099f329d,0xffffff80099f325f);
    iVar4 = -0xc;
  }
  else {
    lVar16 = plVar9[2];
    lVar15 = *(long *)(lVar16 + 0x278);
    if (lVar15 == 0) {
      if (*(long *)(lVar16 + 0x90) == 0) {
        printk(0xffffff80099f32d4,0xffffff80099f325f);
        iVar4 = -0x13;
        goto LAB_ffffff8008a8e2cc;
      }
      memcpy(puVar10,*(long *)(lVar16 + 0x90),0x5c);
    }
    else {
      uStack_80 = 0;
      printk(0xffffff80099f2f04,0xffffff80099f356b);
      uVar17 = *(undefined8 *)(lVar16 + 0x278);
      uStack_78 = 0;
      uStack_70 = 0;
      lVar16 = of_find_property(uVar17,0xffffff80099f3578,0);
      if ((lVar16 == 0) || (*(long *)(lVar16 + 0x10) == 0)) {
LAB_ffffff8008a8dddc:
        printk(0xffffff80099f3591,0xffffff80099f356b);
      }
      else {
        if (*(int *)(lVar16 + 8) >> 2 != 4) {
          printk(0xffffff80099f37ca,0xffffff80099f37ee,0xffffff80099f3578);
          goto LAB_ffffff8008a8dddc;
        }
        iVar4 = of_property_read_variable_u32_array(uVar17,0xffffff80099f3578,&uStack_78,4,0);
        if (iVar4 < 0) {
          printk(0xffffff80099f3800,0xffffff80099f37ee,0xffffff80099f3578);
          *(undefined8 *)(puVar10 + 0x12) = 0x500000002d0;
          *(undefined8 *)(puVar10 + 0x14) = 0;
          goto LAB_ffffff8008a8dddc;
        }
        puVar10[0x14] = (undefined4)uStack_78;
        puVar10[0x15] = uStack_78._4_4_;
        puVar10[0x12] = (undefined4)uStack_70;
        puVar10[0x13] = uStack_70._4_4_;
        printk(0xffffff80099f3834,0xffffff80099f37ee);
      }
      lVar16 = of_find_property(lVar15,0xffffff80099f35be,0);
      *(bool *)(puVar10 + 4) = lVar16 != 0;
      if (lVar16 != 0) {
        puVar12 = puVar10 + 5;
        iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f35d1,puVar12,1,0);
        if (iVar4 < 0) {
          printk(0xffffff80099f35e6,0xffffff80099f356b);
        }
        iVar4 = of_property_read_variable_u32_array
                          (lVar15,0xffffff80099f360c,puVar10 + 6,puVar10[5],0);
        if (iVar4 < 0) {
          printk(0xffffff80099f361b,0xffffff80099f356b);
          uVar6 = *puVar12;
        }
        else {
          uVar6 = *puVar12;
          if (4 < uVar6) {
            uVar6 = 4;
            *puVar12 = 4;
          }
        }
        iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f363b,puVar10 + 0xe,uVar6,0)
        ;
        if (iVar4 < 0) {
          printk(0xffffff80099f3652,0xffffff80099f356b);
        }
        iVar4 = of_property_read_variable_u32_array
                          (lVar15,0xffffff80099f367a,puVar10 + 10,puVar10[5],0);
        if (iVar4 < 0) {
          printk(0xffffff80099f3691,0xffffff80099f356b);
        }
        printk(0xffffff80099f36b9,0xffffff80099f356b,puVar10[5],puVar10[6],puVar10[7],puVar10[8],
               puVar10[0xe],puVar10[10],puVar10[0xf],puVar10[0xb],puVar10[0x10],puVar10[0xc]);
      }
      uVar5 = of_get_named_gpio_flags(lVar15,0xffffff80099f3706,0,puVar10 + 3);
      puVar10[2] = uVar5;
      uVar5 = of_get_named_gpio_flags(lVar15,0xffffff80099f371b,0,puVar10 + 1);
      *puVar10 = uVar5;
      iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f372e,&uStack_80,1,0);
      if (iVar4 < 0) {
        printk(0xffffff80099f3749,0xffffff80099f356b);
        uVar6 = 10;
      }
      else {
        uVar6 = uStack_80;
        if (9 < uStack_80) {
          uVar6 = 10;
        }
        if (uVar6 < 3) {
          uVar6 = 2;
        }
      }
      puVar10[0x16] = uVar6;
      printk(0xffffff80099f378a,0xffffff80099f356b,uVar6,*puVar10,puVar10[2]);
      printk(0xffffff80099f2f2d,0xffffff80099f356b,0x68e);
    }
    lVar15 = __alloc_workqueue_key(0xffffff80099076bc,0xe000a,1,0,0,0xffffff80099f32fa);
    plVar9[10] = lVar15;
    if (lVar15 == 0) {
      printk(0xffffff80099f3301,0xffffff80099f325f);
    }
    *(undefined4 *)(plVar9 + 0x36) = 0;
    __mutex_init(plVar9 + 0x37,0xffffff80099f332b,&fts_ts_probe_entry___key);
    __mutex_init(plVar9 + 0x3b,0xffffff80099f3342,&fts_ts_probe_entry___key_29);
    __init_waitqueue_head(plVar9 + 0x2b,0xffffff80099f3355,&fts_ts_probe_entry___key_31);
    iVar4 = fts_bus_init(plVar9);
    if (iVar4 == 0) {
      lVar15 = plVar9[5];
      printk(0xffffff80099f2f04,0xffffff80099f385e);
      puVar11 = (undefined8 *)input_allocate_device();
      if (puVar11 == (undefined8 *)0x0) {
        printk(0xffffff80099f386d,0xffffff80099f385e);
        iVar4 = -0xc;
LAB_ffffff8008a8e264:
        printk(0xffffff80099f3390,0xffffff80099f325f);
        lVar15 = plVar9[10];
      }
      else {
        uVar17 = zxw_get_touch_dev_name();
        *puVar11 = uVar17;
        uVar13 = 0x18;
        if ((int)plVar9[0x70] != 1) {
          uVar13 = 0x1c;
        }
        *(undefined2 *)(puVar11 + 3) = uVar13;
        lVar16 = plVar9[2];
        puVar11[0x57] = plVar9;
        puVar11[5] = puVar11[5] | 0xb;
        puVar11[0xb] = puVar11[0xb] | 0x400;
        puVar11[0x44] = lVar16;
        puVar11[4] = puVar11[4] | 2;
        if ((*(char *)(lVar15 + 0x10) != '\0') &&
           (printk(0xffffff80099f38a8,0xffffff80099f385e), *(int *)(lVar15 + 0x14) != 0)) {
          uVar6 = 0;
          do {
            input_set_capability(puVar11,1,*(undefined4 *)(lVar15 + (long)(int)uVar6 * 4 + 0x18));
            uVar6 = uVar6 + 1;
          } while (uVar6 < *(uint *)(lVar15 + 0x14));
        }
        input_mt_init_slots(puVar11,*(undefined4 *)(lVar15 + 0x58),2);
        zxw_get_touch_width_height();
        *(uint *)(lVar15 + 0x48) = extraout_var & 0xffff;
        uVar6 = zxw_get_touch_width_height();
        *(uint *)(lVar15 + 0x4c) = uVar6 & 0xffff;
        input_set_abs_params
                  (puVar11,0x35,*(undefined4 *)(lVar15 + 0x50),*(undefined4 *)(lVar15 + 0x48),0,0);
        input_set_abs_params
                  (puVar11,0x36,*(undefined4 *)(lVar15 + 0x54),*(undefined4 *)(lVar15 + 0x4c),0,0);
        input_set_abs_params(puVar11,0x30,0,0xff,0,0);
        input_set_abs_params(puVar11,0x3a,0,0xff,0,0);
        iVar4 = input_register_device(puVar11);
        if (iVar4 != 0) {
          printk(0xffffff80099f38cd,0xffffff80099f385e);
          puVar11[0x57] = 0;
          input_free_device(puVar11);
          goto LAB_ffffff8008a8e264;
        }
        plVar9[3] = (long)puVar11;
        printk(0xffffff80099f2f2d,0xffffff80099f385e,0x4cd);
        lVar15 = kmem_cache_alloc_trace(uRamffffff8009add650,0x14080c0,0x1000);
        plVar9[0x69] = lVar15;
        if (lVar15 == 0) {
          printk(0xffffff80099f38fe,0xffffff80099f3933);
          printk(0xffffff80099f33b6,0xffffff80099f325f);
          iVar4 = -0xc;
        }
        else {
          *(undefined1 *)((long)plVar9 + 0x217) = 0;
          *(undefined4 *)((long)plVar9 + 0x344) = 0xf;
          *(undefined8 *)((long)plVar9 + 0x35c) = 0;
          printk(0xffffff80099f2f04,0xffffff80099f3943);
          puVar12 = (uint *)plVar9[5];
          if (*puVar12 < 0x500) {
            iVar4 = gpio_request(*puVar12,0xffffff80099f3956);
            if (iVar4 == 0) {
              gpio_to_desc(*(undefined4 *)plVar9[5]);
              iVar4 = gpiod_direction_input();
              if (iVar4 == 0) {
                puVar12 = (uint *)plVar9[5];
                goto LAB_ffffff8008a8e410;
              }
              uVar17 = 0xffffff80099f3991;
LAB_ffffff8008a8e438:
              printk(uVar17,0xffffff80099f3943);
LAB_ffffff8008a8e444:
              if (*(uint *)plVar9[5] < 0x500) {
                gpio_free();
              }
            }
            else {
              printk(0xffffff80099f3963,0xffffff80099f3943);
            }
            printk(0xffffff80099f2f2d,0xffffff80099f3943,0x617);
            printk(0xffffff80099f33d7,0xffffff80099f325f);
          }
          else {
LAB_ffffff8008a8e410:
            if (puVar12[2] < 0x500) {
              iVar4 = gpio_request(puVar12[2],0xffffff80099f39c9);
              if (iVar4 != 0) {
                uVar17 = 0xffffff80099f39d8;
                goto LAB_ffffff8008a8e438;
              }
              uVar17 = gpio_to_desc(*(undefined4 *)(plVar9[5] + 8));
              iVar4 = gpiod_direction_output_raw(uVar17,1);
              if (iVar4 != 0) {
                printk(0xffffff80099f3a08,0xffffff80099f3943);
                if (*(uint *)(plVar9[5] + 8) < 0x500) {
                  gpio_free();
                }
                goto LAB_ffffff8008a8e444;
              }
            }
            printk(0xffffff80099f2f2d,0xffffff80099f3943,0x60d);
            iVar18 = 0;
            iVar4 = 0;
            puVar11 = (undefined8 *)((long)plVar9 + 0x3c);
            uStack_7c = 0;
            *(undefined2 *)(plVar9 + 6) = 1;
            do {
              fts_read_reg(0xa3,&uStack_7c);
              iVar7 = fts_read_reg(0x9f,(ulong)&uStack_7c | 1);
              cVar2 = (char)uStack_7c;
              cVar3 = uStack_7c._1_1_;
              if (((-1 < iVar7) && ((char)uStack_7c != '\0')) && (uStack_7c._1_1_ != '\0')) {
                printk(0xffffff80099f3c74,0xffffff80099f3c61,(char)uStack_7c,uStack_7c._1_1_);
                if ((cVar2 == -0x7e) && (cVar3 == '\x03')) {
                  psVar14 = (short *)0xffffff80095e64b0;
                }
                else {
                  uVar6 = (uint)CONCAT11(cVar2,cVar3);
                  memset(puVar11,0,0x12);
                  if (uVar6 - 0x820a < 2) {
                    psVar14 = (short *)0xffffff80095e64b0;
                  }
                  else {
                    psVar14 = (short *)0xffffff80095e64b0;
                    if (uVar6 != 0) {
                      psVar14 = (short *)0xffffff80095e64ba;
                      if ((cVar2 == -0x7e) && (cVar3 == '\x04')) goto LAB_ffffff8008a8e700;
                      memset(puVar11,0,0x12);
                      if (uVar6 != 0) {
                        printk(0xffffff80099f3adb,0xffffff80099f3a74,(char)uStack_7c,uStack_7c._1_1_
                              );
                        uVar17 = 0xffffff80099f3b05;
                        iVar7 = -0x3d;
                        goto LAB_ffffff8008a8e570;
                      }
                      psVar14 = (short *)0xffffff80095e64ba;
                    }
                  }
                  printk(0xffffff80099f3ccb,0xffffff80099f3cbd,uVar6,uVar6);
                  printk(0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
                  uVar13 = uRamffffff80095e64d4;
                  uVar17 = uRamffffff80095e64cc;
                  *puVar11 = uRamffffff80095e64c4;
                  *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
                  *(undefined2 *)((long)plVar9 + 0x4c) = uVar13;
                }
LAB_ffffff8008a8e700:
                sVar1 = *psVar14;
                memset(puVar11,0,0x12);
                if (sVar1 == 0x21) {
                  printk(0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
                  uVar13 = uRamffffff80095e64d4;
                  uVar17 = uRamffffff80095e64cc;
                  *puVar11 = uRamffffff80095e64c4;
                  *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
                  *(undefined2 *)((long)plVar9 + 0x4c) = uVar13;
                }
                uVar17 = *(undefined8 *)psVar14;
                *(short *)((long)plVar9 + 0x3a) = psVar14[4];
                *(undefined8 *)((long)plVar9 + 0x32) = uVar17;
                if (iVar18 < 0x15) goto LAB_ffffff8008a8e8a0;
                break;
              }
              printk(0xffffff80099f3a42,0xffffff80099f3a74,(char)uStack_7c,uStack_7c._1_1_);
              uVar17 = 0xffffff80099f3a8b;
LAB_ffffff8008a8e570:
              printk(uVar17,0xffffff80099f3a74,iVar7,(char)uStack_7c,uStack_7c._1_1_);
              iVar4 = iVar4 + 1;
              msleep(5);
              iVar18 = iVar18 + 5;
            } while (iVar4 != 5);
            printk(0xffffff80099f3b55,0xffffff80099f3a74);
            if (*(char *)((long)plVar9 + 0x31) != '\0') {
              fts_hid2std();
            }
            uStack_80 = uStack_80 & 0xffff0000;
            uStack_78 = CONCAT44(uStack_78._4_4_,0xaa55);
            iVar4 = fts_write(&uStack_78,2);
            if (iVar4 < 0) {
              printk(0xffffff80099f3ce2,0xffffff80099f3d07);
LAB_ffffff8008a8ea28:
              uVar17 = 0xffffff80099f3b86;
LAB_ffffff8008a8ea30:
              printk(uVar17,0xffffff80099f3a74);
              uVar17 = 0xffffff80099f3400;
            }
            else {
              msleep(0xc);
              uStack_78 = CONCAT44(uStack_78._4_4_,0x90);
              uVar5 = 4;
              if ((char)plVar9[6] != '\0') {
                uVar5 = 1;
              }
              iVar4 = fts_read(&uStack_78,uVar5,&uStack_80,2);
              cVar2 = (char)uStack_80;
              cVar3 = uStack_80._1_1_;
              if (((iVar4 < 0) || ((uStack_80 & 0xff) == 0)) || (uStack_80._1_1_ == '\0')) {
                printk(0xffffff80099f3d17,0xffffff80099f3d07,(char)uStack_80,uStack_80._1_1_);
                iVar4 = -5;
                goto LAB_ffffff8008a8ea28;
              }
              uStack_7c = (undefined2)uStack_80;
              printk(0xffffff80099f3c74,0xffffff80099f3c61,uStack_80 & 0xff,uStack_80._1_1_);
              if ((cVar2 != -0x7e) || ((cVar3 != -0x5f && (cVar3 != '\x01')))) {
                iVar4 = -0x3d;
                uVar17 = 0xffffff80099f3ba8;
                goto LAB_ffffff8008a8ea30;
              }
              memset(puVar11,0,0x12);
              printk(0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
              uVar13 = uRamffffff80095e64d4;
              uVar17 = uRamffffff80095e64cc;
              *puVar11 = uRamffffff80095e64c4;
              *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
              *(undefined2 *)((long)plVar9 + 0x4c) = uVar13;
              uVar13 = uRamffffff80095e64b8;
              *(undefined8 *)((long)plVar9 + 0x32) = uRamffffff80095e64b0;
              *(undefined2 *)((long)plVar9 + 0x3a) = uVar13;
              printk(0xffffff80099f3bd0,0xffffff80099f3a74,0,(char)uStack_7c,uStack_7c._1_1_);
LAB_ffffff8008a8e8a0:
              printk(0xffffff80099f3c19,0xffffff80099f3a74,*(undefined1 *)((long)plVar9 + 0x34),
                     *(undefined1 *)((long)plVar9 + 0x35),*(undefined2 *)((long)plVar9 + 0x3c));
              iVar4 = fts_create_apk_debug_channel(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f3430,0xffffff80099f325f);
              }
              iVar4 = fts_create_sysfs(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f345b,0xffffff80099f325f);
              }
              iVar4 = fts_point_report_check_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f3482,0xffffff80099f325f);
              }
              iVar4 = fts_ex_mode_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34af,0xffffff80099f325f);
              }
              iVar4 = fts_gesture_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34dd,0xffffff80099f325f);
              }
              iVar4 = fts_esdcheck_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34ff,0xffffff80099f325f);
              }
              puVar10 = (undefined4 *)plVar9[5];
              gpio_to_desc(*puVar10);
              uVar5 = gpiod_to_irq();
              *(undefined4 *)(plVar9 + 0x40) = uVar5;
              puVar10[1] = 0x2002;
              printk(0xffffff80099f3d49,0xffffff80099f3d69,(int)plVar9[0x40]);
              iVar4 = request_threaded_irq
                                ((int)plVar9[0x40],0,fts_irq_handler,puVar10[1],0xffffff80099f3113,
                                 plVar9);
              if (iVar4 == 0) {
                iVar4 = fts_fwupg_init(plVar9);
                if (iVar4 != 0) {
                  printk(0xffffff80099f3546,0xffffff80099f325f);
                }
                if (plVar9[10] != 0) {
                  plVar9[0x27] = 0xfffffffe0;
                  plVar9[0x28] = (long)(plVar9 + 0x28);
                  plVar9[0x29] = (long)(plVar9 + 0x28);
                  plVar9[0x2a] = (long)fts_resume_work;
                }
                zxw_set_touch_type(2);
                printk(0xffffff80099f2f2d,0xffffff80099f325f,0x802);
                goto LAB_ffffff8008a8dc1c;
              }
              uVar17 = 0xffffff80099f3523;
            }
            printk(uVar17,0xffffff80099f325f);
            puVar12 = (uint *)plVar9[5];
            if (puVar12[2] < 0x500) {
              gpio_free();
              puVar12 = (uint *)plVar9[5];
            }
            if (*puVar12 < 0x500) {
              gpio_free();
            }
          }
          if (plVar9[0x69] != 0) {
            kfree();
            plVar9[0x69] = 0;
          }
        }
        input_unregister_device(plVar9[3]);
        lVar15 = plVar9[10];
      }
      if (lVar15 != 0) {
        destroy_workqueue();
      }
    }
    else {
      printk(0xffffff80099f336c,0xffffff80099f325f);
    }
    if (plVar9[0x6e] != 0) {
      kfree();
      plVar9[0x6e] = 0;
    }
    if (plVar9[0x6f] != 0) {
      kfree();
      plVar9[0x6f] = 0;
    }
    if (plVar9[5] != 0) {
      kfree();
      plVar9[5] = 0;
    }
    printk(0xffffff80099f2f2d,0xffffff80099f325f,0x81d);
  }
LAB_ffffff8008a8e2cc:
  printk(0xffffff80099f31b1,0xffffff80099f3150);
  kfree(plVar9);
LAB_ffffff8008a8e2e8:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


