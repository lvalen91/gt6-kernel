/* fts_ts_probe @ 0xffffff8008a8db30 body ffffff8008a8db30-ffffff8008a8eaf7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int fts_ts_probe(long param_1)

{
  uint *puVar1;
  short sVar2;
  byte bVar3;
  byte bVar4;
  uint uVar5;
  int iVar6;
  undefined4 uVar7;
  uint extraout_var;
  ulong uVar8;
  long *plVar9;
  uint *puVar10;
  undefined8 *puVar11;
  void *desc;
  char *pcVar12;
  void *desc_00;
  long lVar13;
  undefined2 uVar14;
  short *psVar15;
  void *np;
  long lVar16;
  undefined8 uVar17;
  int iVar18;
  undefined4 uStack_80;
  undefined2 uStack_7c;
  undefined8 uStack_78;
  undefined8 uStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  printk((char *)0xffffff80099f311a,0xffffff80099f3150);
  uVar8 = (**(code **)(*(long *)(*(long *)(param_1 + 0x18) + 0x10) + 0x10))();
  if ((uVar8 & 1) == 0) {
    uVar5 = printk((char *)0xffffff80099f315d,0xffffff80099f3150);
    uVar8 = (ulong)uVar5;
    iVar6 = -0x13;
    goto LAB_ffffff8008a8e2e8;
  }
  plVar9 = (long *)kmem_cache_alloc_trace(uRamffffff8009add640,0x14080c0,0x398);
  if (plVar9 == (long *)0x0) {
    uVar5 = printk((char *)0xffffff80099f317f,0xffffff80099f3150);
    uVar8 = (ulong)uVar5;
    iVar6 = -0xc;
    goto LAB_ffffff8008a8e2e8;
  }
  *plVar9 = param_1;
  _fts_data = plVar9;
  plVar9[2] = param_1 + 0x20;
  *(undefined8 *)((long)plVar9 + 0x204) = 1;
  *(undefined4 *)(plVar9 + 0x70) = 1;
  *(long **)(param_1 + 0xb8) = plVar9;
  iVar6 = zxw_get_touch_type();
  if ((iVar6 != 2) && (iVar6 = zxw_get_touch_type(), iVar6 != 0)) {
    printk((char *)0xffffff80099f3229,0xffffff80099f325f);
LAB_ffffff8008a8dc1c:
    uVar5 = printk((char *)0xffffff80099f31e9,0xffffff80099f3150);
    uVar8 = (ulong)uVar5;
    iVar6 = 0;
    goto LAB_ffffff8008a8e2e8;
  }
  printk((char *)0xffffff80099f2f04,0xffffff80099f325f);
  printk((char *)0xffffff80099f3272,0xffffff80099f325f,0xffffff80099f3285);
  puVar10 = (uint *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x5c);
  plVar9[5] = (long)puVar10;
  if (puVar10 == (uint *)0x0) {
    printk((char *)0xffffff80099f329d,0xffffff80099f325f);
    iVar6 = -0xc;
  }
  else {
    lVar16 = plVar9[2];
    np = *(void **)(lVar16 + 0x278);
    if (np == (void *)0x0) {
      if (*(void **)(lVar16 + 0x90) == (void *)0x0) {
        printk((char *)0xffffff80099f32d4,0xffffff80099f325f);
        iVar6 = -0x13;
        goto LAB_ffffff8008a8e2cc;
      }
      memcpy(puVar10,*(void **)(lVar16 + 0x90),0x5c);
    }
    else {
      uStack_80 = 0;
      printk((char *)0xffffff80099f2f04,0xffffff80099f356b);
      uVar17 = *(undefined8 *)(lVar16 + 0x278);
      uStack_78 = 0;
      uStack_70 = 0;
      lVar16 = of_find_property(uVar17,0xffffff80099f3578,0);
      if ((lVar16 == 0) || (*(long *)(lVar16 + 0x10) == 0)) {
LAB_ffffff8008a8dddc:
        printk((char *)0xffffff80099f3591,0xffffff80099f356b);
      }
      else {
        if (*(int *)(lVar16 + 8) >> 2 != 4) {
          printk((char *)0xffffff80099f37ca,0xffffff80099f37ee,0xffffff80099f3578);
          goto LAB_ffffff8008a8dddc;
        }
        iVar6 = of_property_read_variable_u32_array(uVar17,0xffffff80099f3578,&uStack_78,4,0);
        if (iVar6 < 0) {
          printk((char *)0xffffff80099f3800,0xffffff80099f37ee,0xffffff80099f3578);
          puVar10[0x12] = 0x2d0;
          puVar10[0x13] = 0x500;
          puVar10[0x14] = 0;
          puVar10[0x15] = 0;
          goto LAB_ffffff8008a8dddc;
        }
        puVar10[0x14] = (uint)uStack_78;
        puVar10[0x15] = uStack_78._4_4_;
        puVar10[0x12] = (uint)uStack_70;
        puVar10[0x13] = uStack_70._4_4_;
        printk((char *)0xffffff80099f3834,0xffffff80099f37ee);
      }
      lVar16 = of_find_property(np,0xffffff80099f35be,0);
      *(bool *)(puVar10 + 4) = lVar16 != 0;
      if (lVar16 != 0) {
        puVar1 = puVar10 + 5;
        iVar6 = of_property_read_variable_u32_array(np,0xffffff80099f35d1,puVar1,1,0);
        if (iVar6 < 0) {
          printk((char *)0xffffff80099f35e6,0xffffff80099f356b);
        }
        iVar6 = of_property_read_variable_u32_array(np,0xffffff80099f360c,puVar10 + 6,puVar10[5],0);
        if (iVar6 < 0) {
          printk((char *)0xffffff80099f361b,0xffffff80099f356b);
          uVar5 = *puVar1;
        }
        else {
          uVar5 = *puVar1;
          if (4 < uVar5) {
            uVar5 = 4;
            *puVar1 = 4;
          }
        }
        iVar6 = of_property_read_variable_u32_array(np,0xffffff80099f363b,puVar10 + 0xe,uVar5,0);
        if (iVar6 < 0) {
          printk((char *)0xffffff80099f3652,0xffffff80099f356b);
        }
        iVar6 = of_property_read_variable_u32_array(np,0xffffff80099f367a,puVar10 + 10,puVar10[5],0)
        ;
        if (iVar6 < 0) {
          printk((char *)0xffffff80099f3691,0xffffff80099f356b);
        }
        printk((char *)0xffffff80099f36b9,0xffffff80099f356b,(ulong)puVar10[5],(ulong)puVar10[6],
               (ulong)puVar10[7],(ulong)puVar10[8],(ulong)puVar10[0xe],(ulong)puVar10[10],
               puVar10[0xf],puVar10[0xb],puVar10[0x10],puVar10[0xc]);
      }
      uVar5 = of_get_named_gpio_flags(np,(char *)0xffffff80099f3706,0,puVar10 + 3);
      puVar10[2] = uVar5;
      uVar5 = of_get_named_gpio_flags(np,(char *)0xffffff80099f371b,0,puVar10 + 1);
      *puVar10 = uVar5;
      iVar6 = of_property_read_variable_u32_array(np,0xffffff80099f372e,&uStack_80,1,0);
      if (iVar6 < 0) {
        printk((char *)0xffffff80099f3749,0xffffff80099f356b);
        uVar8 = 10;
      }
      else {
        uVar5 = uStack_80;
        if (9 < uStack_80) {
          uVar5 = 10;
        }
        if (uVar5 < 3) {
          uVar5 = 2;
        }
        uVar8 = (ulong)uVar5;
      }
      puVar10[0x16] = (uint)uVar8;
      printk((char *)0xffffff80099f378a,0xffffff80099f356b,uVar8,(ulong)*puVar10,(ulong)puVar10[2]);
      printk((char *)0xffffff80099f2f2d,0xffffff80099f356b,0x68e);
    }
    lVar16 = __alloc_workqueue_key(0xffffff80099076bc,0xe000a,1,0,0,0xffffff80099f32fa);
    plVar9[10] = lVar16;
    if (lVar16 == 0) {
      printk((char *)0xffffff80099f3301,0xffffff80099f325f);
    }
    *(undefined4 *)(plVar9 + 0x36) = 0;
    __mutex_init(plVar9 + 0x37,0xffffff80099f332b,&fts_ts_probe_entry___key);
    __mutex_init(plVar9 + 0x3b,0xffffff80099f3342,&fts_ts_probe_entry___key_29);
    __init_waitqueue_head(plVar9 + 0x2b,0xffffff80099f3355,&fts_ts_probe_entry___key_31);
    iVar6 = fts_bus_init(plVar9);
    if (iVar6 == 0) {
      lVar16 = plVar9[5];
      iVar6 = printk((char *)0xffffff80099f2f04,0xffffff80099f385e);
      puVar11 = (undefined8 *)input_allocate_device(iVar6);
      if (puVar11 == (undefined8 *)0x0) {
        printk((char *)0xffffff80099f386d,0xffffff80099f385e);
        iVar6 = -0xc;
LAB_ffffff8008a8e264:
        printk((char *)0xffffff80099f3390,0xffffff80099f325f);
        lVar16 = plVar9[10];
      }
      else {
        uVar17 = zxw_get_touch_dev_name();
        *puVar11 = uVar17;
        uVar14 = 0x18;
        if ((int)plVar9[0x70] != 1) {
          uVar14 = 0x1c;
        }
        *(undefined2 *)(puVar11 + 3) = uVar14;
        lVar13 = plVar9[2];
        puVar11[0x57] = plVar9;
        puVar11[5] = puVar11[5] | 0xb;
        puVar11[0xb] = puVar11[0xb] | 0x400;
        puVar11[0x44] = lVar13;
        puVar11[4] = puVar11[4] | 2;
        if ((*(char *)(lVar16 + 0x10) != '\0') &&
           (printk((char *)0xffffff80099f38a8,0xffffff80099f385e), *(int *)(lVar16 + 0x14) != 0)) {
          uVar5 = 0;
          do {
            input_set_capability(puVar11,1,*(undefined4 *)(lVar16 + (long)(int)uVar5 * 4 + 0x18));
            uVar5 = uVar5 + 1;
          } while (uVar5 < *(uint *)(lVar16 + 0x14));
        }
        input_mt_init_slots(puVar11,*(undefined4 *)(lVar16 + 0x58),2);
        zxw_get_touch_width_height();
        *(uint *)(lVar16 + 0x48) = extraout_var & 0xffff;
        uVar5 = zxw_get_touch_width_height();
        *(uint *)(lVar16 + 0x4c) = uVar5 & 0xffff;
        input_set_abs_params
                  (puVar11,0x35,*(undefined4 *)(lVar16 + 0x50),*(undefined4 *)(lVar16 + 0x48),0,0);
        input_set_abs_params
                  (puVar11,0x36,*(undefined4 *)(lVar16 + 0x54),*(undefined4 *)(lVar16 + 0x4c),0,0);
        input_set_abs_params(puVar11,0x30,0,0xff,0,0);
        input_set_abs_params(puVar11,0x3a,0,0xff,0,0);
        iVar6 = input_register_device(puVar11);
        if (iVar6 != 0) {
          printk((char *)0xffffff80099f38cd,0xffffff80099f385e);
          puVar11[0x57] = 0;
          input_free_device(puVar11);
          goto LAB_ffffff8008a8e264;
        }
        plVar9[3] = (long)puVar11;
        printk((char *)0xffffff80099f2f2d,0xffffff80099f385e,0x4cd);
        lVar16 = kmem_cache_alloc_trace(uRamffffff8009add650,0x14080c0,0x1000);
        plVar9[0x69] = lVar16;
        if (lVar16 == 0) {
          printk((char *)0xffffff80099f38fe,0xffffff80099f3933);
          printk((char *)0xffffff80099f33b6,0xffffff80099f325f);
          iVar6 = -0xc;
        }
        else {
          *(undefined1 *)((long)plVar9 + 0x217) = 0;
          *(undefined4 *)((long)plVar9 + 0x344) = 0xf;
          *(undefined8 *)((long)plVar9 + 0x35c) = 0;
          printk((char *)0xffffff80099f2f04,0xffffff80099f3943);
          puVar10 = (uint *)plVar9[5];
          if (*puVar10 < 0x500) {
            iVar6 = gpio_request(*puVar10,0xffffff80099f3956);
            if (iVar6 == 0) {
              gpio_to_desc(*(uint *)plVar9[5]);
              iVar6 = gpiod_direction_input(desc);
              if (iVar6 == 0) {
                puVar10 = (uint *)plVar9[5];
                goto LAB_ffffff8008a8e410;
              }
              pcVar12 = (char *)0xffffff80099f3991;
LAB_ffffff8008a8e438:
              printk(pcVar12,0xffffff80099f3943);
LAB_ffffff8008a8e444:
              if (*(uint *)plVar9[5] < 0x500) {
                gpio_free();
              }
            }
            else {
              printk((char *)0xffffff80099f3963,0xffffff80099f3943);
            }
            printk((char *)0xffffff80099f2f2d,0xffffff80099f3943,0x617);
            printk((char *)0xffffff80099f33d7,0xffffff80099f325f);
          }
          else {
LAB_ffffff8008a8e410:
            if (puVar10[2] < 0x500) {
              iVar6 = gpio_request(puVar10[2],0xffffff80099f39c9);
              if (iVar6 != 0) {
                pcVar12 = (char *)0xffffff80099f39d8;
                goto LAB_ffffff8008a8e438;
              }
              gpio_to_desc(*(uint *)(plVar9[5] + 8));
              iVar6 = gpiod_direction_output_raw(desc_00,1);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f3a08,0xffffff80099f3943);
                if (*(uint *)(plVar9[5] + 8) < 0x500) {
                  gpio_free();
                }
                goto LAB_ffffff8008a8e444;
              }
            }
            printk((char *)0xffffff80099f2f2d,0xffffff80099f3943,0x60d);
            iVar18 = 0;
            iVar6 = 0;
            puVar11 = (undefined8 *)((long)plVar9 + 0x3c);
            uStack_7c = 0;
            *(undefined2 *)(plVar9 + 6) = 1;
            do {
              fts_read_reg(0xa3,&uStack_7c);
              uVar5 = fts_read_reg(0x9f,(ulong)&uStack_7c | 1);
              bVar3 = (byte)uStack_7c;
              uVar8 = (ulong)uVar5;
              bVar4 = uStack_7c._1_1_;
              if (((-1 < (int)uVar5) && ((byte)uStack_7c != 0)) && (uStack_7c._1_1_ != 0)) {
                printk((char *)0xffffff80099f3c74,0xffffff80099f3c61,(ulong)(uint)(byte)uStack_7c,
                       (ulong)(uint)uStack_7c._1_1_);
                if ((bVar3 == 0x82) && (bVar4 == 3)) {
                  psVar15 = (short *)0xffffff80095e64b0;
                }
                else {
                  uVar5 = (uint)CONCAT11(bVar3,bVar4);
                  memset(puVar11,0,0x12);
                  if (uVar5 - 0x820a < 2) {
                    psVar15 = (short *)0xffffff80095e64b0;
                  }
                  else {
                    psVar15 = (short *)0xffffff80095e64b0;
                    if (uVar5 != 0) {
                      psVar15 = (short *)0xffffff80095e64ba;
                      if ((bVar3 == 0x82) && (bVar4 == 4)) goto LAB_ffffff8008a8e700;
                      memset(puVar11,0,0x12);
                      if (uVar5 != 0) {
                        printk((char *)0xffffff80099f3adb,0xffffff80099f3a74,(ulong)(byte)uStack_7c,
                               (ulong)uStack_7c._1_1_);
                        pcVar12 = (char *)0xffffff80099f3b05;
                        uVar8 = 0xffffffc3;
                        goto LAB_ffffff8008a8e570;
                      }
                      psVar15 = (short *)0xffffff80095e64ba;
                    }
                  }
                  printk((char *)0xffffff80099f3ccb,0xffffff80099f3cbd,(ulong)uVar5,(ulong)uVar5);
                  printk((char *)0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
                  uVar14 = uRamffffff80095e64d4;
                  uVar17 = uRamffffff80095e64cc;
                  *puVar11 = uRamffffff80095e64c4;
                  *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
                  *(undefined2 *)((long)plVar9 + 0x4c) = uVar14;
                }
LAB_ffffff8008a8e700:
                sVar2 = *psVar15;
                memset(puVar11,0,0x12);
                if (sVar2 == 0x21) {
                  printk((char *)0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
                  uVar14 = uRamffffff80095e64d4;
                  uVar17 = uRamffffff80095e64cc;
                  *puVar11 = uRamffffff80095e64c4;
                  *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
                  *(undefined2 *)((long)plVar9 + 0x4c) = uVar14;
                }
                uVar17 = *(undefined8 *)psVar15;
                *(short *)((long)plVar9 + 0x3a) = psVar15[4];
                *(undefined8 *)((long)plVar9 + 0x32) = uVar17;
                if (iVar18 < 0x15) goto LAB_ffffff8008a8e8a0;
                break;
              }
              printk((char *)0xffffff80099f3a42,0xffffff80099f3a74,(ulong)(byte)uStack_7c,
                     (ulong)uStack_7c._1_1_);
              pcVar12 = (char *)0xffffff80099f3a8b;
LAB_ffffff8008a8e570:
              printk(pcVar12,0xffffff80099f3a74,uVar8,(ulong)(byte)uStack_7c,(ulong)uStack_7c._1_1_)
              ;
              iVar6 = iVar6 + 1;
              msleep(5);
              iVar18 = iVar18 + 5;
            } while (iVar6 != 5);
            iVar6 = printk((char *)0xffffff80099f3b55,0xffffff80099f3a74);
            if (*(char *)((long)plVar9 + 0x31) != '\0') {
              fts_hid2std(iVar6);
            }
            uStack_80 = uStack_80 & 0xffff0000;
            uStack_78 = CONCAT44(uStack_78._4_4_,0xaa55);
            iVar6 = fts_write(&uStack_78,2);
            if (iVar6 < 0) {
              printk((char *)0xffffff80099f3ce2,0xffffff80099f3d07);
LAB_ffffff8008a8ea28:
              pcVar12 = (char *)0xffffff80099f3b86;
LAB_ffffff8008a8ea30:
              printk(pcVar12,0xffffff80099f3a74);
              pcVar12 = (char *)0xffffff80099f3400;
            }
            else {
              msleep(0xc);
              uStack_78 = CONCAT44(uStack_78._4_4_,0x90);
              uVar7 = 4;
              if ((char)plVar9[6] != '\0') {
                uVar7 = 1;
              }
              iVar6 = fts_read(&uStack_78,uVar7,&uStack_80,2);
              bVar3 = (byte)uStack_80;
              bVar4 = uStack_80._1_1_;
              if (((iVar6 < 0) || ((uStack_80 & 0xff) == 0)) || (uStack_80._1_1_ == 0)) {
                printk((char *)0xffffff80099f3d17,0xffffff80099f3d07,(ulong)(byte)uStack_80,
                       (ulong)uStack_80._1_1_);
                iVar6 = -5;
                goto LAB_ffffff8008a8ea28;
              }
              uStack_7c = (undefined2)uStack_80;
              printk((char *)0xffffff80099f3c74,0xffffff80099f3c61,(ulong)(uStack_80 & 0xff),
                     (ulong)(uint)uStack_80._1_1_);
              if ((bVar3 != 0x82) || ((bVar4 != 0xa1 && (bVar4 != 1)))) {
                iVar6 = -0x3d;
                pcVar12 = (char *)0xffffff80099f3ba8;
                goto LAB_ffffff8008a8ea30;
              }
              memset(puVar11,0,0x12);
              printk((char *)0xffffff80099f3c99,0xffffff80099f3cbd,0x21);
              uVar14 = uRamffffff80095e64d4;
              uVar17 = uRamffffff80095e64cc;
              *puVar11 = uRamffffff80095e64c4;
              *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
              *(undefined2 *)((long)plVar9 + 0x4c) = uVar14;
              uVar14 = uRamffffff80095e64b8;
              *(undefined8 *)((long)plVar9 + 0x32) = uRamffffff80095e64b0;
              *(undefined2 *)((long)plVar9 + 0x3a) = uVar14;
              printk((char *)0xffffff80099f3bd0,0xffffff80099f3a74,0,(ulong)(byte)uStack_7c,
                     (ulong)uStack_7c._1_1_);
LAB_ffffff8008a8e8a0:
              printk((char *)0xffffff80099f3c19,0xffffff80099f3a74,
                     (ulong)*(byte *)((long)plVar9 + 0x34),(ulong)*(byte *)((long)plVar9 + 0x35),
                     (ulong)*(ushort *)((long)plVar9 + 0x3c));
              iVar6 = fts_create_apk_debug_channel(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f3430,0xffffff80099f325f);
              }
              iVar6 = fts_create_sysfs(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f345b,0xffffff80099f325f);
              }
              iVar6 = fts_point_report_check_init(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f3482,0xffffff80099f325f);
              }
              iVar6 = fts_ex_mode_init(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f34af,0xffffff80099f325f);
              }
              iVar6 = fts_gesture_init(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f34dd,0xffffff80099f325f);
              }
              iVar6 = fts_esdcheck_init(plVar9);
              if (iVar6 != 0) {
                printk((char *)0xffffff80099f34ff,0xffffff80099f325f);
              }
              puVar10 = (uint *)plVar9[5];
              gpio_to_desc(*puVar10);
              uVar7 = gpiod_to_irq();
              *(undefined4 *)(plVar9 + 0x40) = uVar7;
              puVar10[1] = 0x2002;
              printk((char *)0xffffff80099f3d49,0xffffff80099f3d69,(ulong)*(uint *)(plVar9 + 0x40));
              iVar6 = request_threaded_irq
                                ((int)plVar9[0x40],0,fts_irq_handler,puVar10[1],0xffffff80099f3113,
                                 plVar9);
              if (iVar6 == 0) {
                iVar6 = fts_fwupg_init(plVar9);
                if (iVar6 != 0) {
                  printk((char *)0xffffff80099f3546,0xffffff80099f325f);
                }
                if (plVar9[10] != 0) {
                  plVar9[0x27] = 0xfffffffe0;
                  plVar9[0x28] = (long)(plVar9 + 0x28);
                  plVar9[0x29] = (long)(plVar9 + 0x28);
                  plVar9[0x2a] = (long)fts_resume_work;
                }
                zxw_set_touch_type(2);
                printk((char *)0xffffff80099f2f2d,0xffffff80099f325f,0x802);
                goto LAB_ffffff8008a8dc1c;
              }
              pcVar12 = (char *)0xffffff80099f3523;
            }
            printk(pcVar12,0xffffff80099f325f);
            puVar10 = (uint *)plVar9[5];
            if (puVar10[2] < 0x500) {
              gpio_free();
              puVar10 = (uint *)plVar9[5];
            }
            if (*puVar10 < 0x500) {
              gpio_free();
            }
          }
          if (plVar9[0x69] != 0) {
            kfree();
            plVar9[0x69] = 0;
          }
        }
        input_unregister_device(plVar9[3]);
        lVar16 = plVar9[10];
      }
      if (lVar16 != 0) {
        destroy_workqueue();
      }
    }
    else {
      printk((char *)0xffffff80099f336c,0xffffff80099f325f);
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
    printk((char *)0xffffff80099f2f2d,0xffffff80099f325f,0x81d);
  }
LAB_ffffff8008a8e2cc:
  printk((char *)0xffffff80099f31b1,0xffffff80099f3150);
  uVar8 = kfree(plVar9);
LAB_ffffff8008a8e2e8:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar8);
  }
  return iVar6;
}


