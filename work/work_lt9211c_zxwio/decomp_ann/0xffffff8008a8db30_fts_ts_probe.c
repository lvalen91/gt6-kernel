/* fts_ts_probe @ 0xffffff8008a8db30/*fts_ts_probe*/ body ffffff8008a8db30-ffffff8008a8eaf7 */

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
  printk(0xffffff80099f311a/*<KERN_6>"[FTS_TS/I]%s:Touch Screen(I2C BUS) driver prboe...\n"*/,0xffffff80099f3150/*"fts_ts_probe"*/);
  uVar8 = (**(code **)(*(long *)(*(long *)(param_1 + 0x18) + 0x10) + 0x10))();
  if ((uVar8 & 1) == 0) {
    printk(0xffffff80099f315d/*<KERN_3>"[FTS_TS/E]%s:I2C not supported\n"*/,0xffffff80099f3150/*"fts_ts_probe"*/);
    iVar4 = -0x13;
    goto LAB_ffffff8008a8e2e8;
  }
  plVar9 = (long *)kmem_cache_alloc_trace(uRamffffff8009add640,0x14080c0,0x398);
  if (plVar9 == (long *)0x0) {
    printk(0xffffff80099f317f/*<KERN_3>"[FTS_TS/E]%s:allocate memory for fts_data fail\n"*/,0xffffff80099f3150/*"fts_ts_probe"*/);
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
    printk(0xffffff80099f3229/*<KERN_3>"[FTS_TS/E]%s:Touch Screen Configed is NOT focal!!!\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
LAB_ffffff8008a8dc1c:
    printk(0xffffff80099f31e9/*<KERN_6>"[FTS_TS/I]%s:Touch Screen(I2C BUS) driver prboe successfully\n"*/,0xffffff80099f3150/*"fts_ts_probe"*/);
    iVar4 = 0;
    goto LAB_ffffff8008a8e2e8;
  }
  printk(0xffffff80099f2f04/*"[FTS_TS]%s: Enter\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
  printk(0xffffff80099f3272/*<KERN_6>"[FTS_TS/I]%s:%s\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/,0xffffff80099f3285/*"Focaltech V3.4 20211214"*/);
  puVar10 = (undefined4 *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x5c);
  plVar9[5] = (long)puVar10;
  if (puVar10 == (undefined4 *)0x0) {
    printk(0xffffff80099f329d/*<KERN_3>"[FTS_TS/E]%s:allocate memory for platform_data fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
    iVar4 = -0xc;
  }
  else {
    lVar16 = plVar9[2];
    lVar15 = *(long *)(lVar16 + 0x278);
    if (lVar15 == 0) {
      if (*(long *)(lVar16 + 0x90) == 0) {
        printk(0xffffff80099f32d4/*<KERN_3>"[FTS_TS/E]%s:platform_data is null\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
        iVar4 = -0x13;
        goto LAB_ffffff8008a8e2cc;
      }
      memcpy(puVar10,*(long *)(lVar16 + 0x90),0x5c);
    }
    else {
      uStack_80 = 0;
      printk(0xffffff80099f2f04/*"[FTS_TS]%s: Enter\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
      uVar17 = *(undefined8 *)(lVar16 + 0x278);
      uStack_78 = 0;
      uStack_70 = 0;
      lVar16 = of_find_property(uVar17,0xffffff80099f3578/*"focaltech,display-coords"*/,0);
      if ((lVar16 == 0) || (*(long *)(lVar16 + 0x10) == 0)) {
LAB_ffffff8008a8dddc:
        printk(0xffffff80099f3591/*<KERN_3>"[FTS_TS/E]%s:Unable to get display-coords\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
      }
      else {
        if (*(int *)(lVar16 + 8) >> 2 != 4) {
          printk(0xffffff80099f37ca/*<KERN_3>"[FTS_TS/E]%s:invalid:%s, size:%d\n"*/,0xffffff80099f37ee/*"fts_get_dt_coords"*/,0xffffff80099f3578/*"focaltech,display-coords"*/);
          goto LAB_ffffff8008a8dddc;
        }
        iVar4 = of_property_read_variable_u32_array(uVar17,0xffffff80099f3578/*"focaltech,display-coords"*/,&uStack_78,4,0);
        if (iVar4 < 0) {
          printk(0xffffff80099f3800/*<KERN_3>"[FTS_TS/E]%s:Unable to read %s, please check dts\n"*/,0xffffff80099f37ee/*"fts_get_dt_coords"*/,0xffffff80099f3578/*"focaltech,display-coords"*/);
          *(undefined8 *)(puVar10 + 0x12) = 0x500000002d0;
          *(undefined8 *)(puVar10 + 0x14) = 0;
          goto LAB_ffffff8008a8dddc;
        }
        puVar10[0x14] = (undefined4)uStack_78;
        puVar10[0x15] = uStack_78._4_4_;
        puVar10[0x12] = (undefined4)uStack_70;
        puVar10[0x13] = uStack_70._4_4_;
        printk(0xffffff80099f3834/*<KERN_6>"[FTS_TS/I]%s:display x(%d %d) y(%d %d)\n"*/,0xffffff80099f37ee/*"fts_get_dt_coords"*/);
      }
      lVar16 = of_find_property(lVar15,0xffffff80099f35be/*"focaltech,have-key"*/,0);
      *(bool *)(puVar10 + 4) = lVar16 != 0;
      if (lVar16 != 0) {
        puVar12 = puVar10 + 5;
        iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f35d1/*"focaltech,key-number"*/,puVar12,1,0);
        if (iVar4 < 0) {
          printk(0xffffff80099f35e6/*<KERN_3>"[FTS_TS/E]%s:Key number undefined!\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
        }
        iVar4 = of_property_read_variable_u32_array
                          (lVar15,0xffffff80099f360c/*"focaltech,keys"*/,puVar10 + 6,puVar10[5],0);
        if (iVar4 < 0) {
          printk(0xffffff80099f361b/*<KERN_3>"[FTS_TS/E]%s:Keys undefined!\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
          uVar6 = *puVar12;
        }
        else {
          uVar6 = *puVar12;
          if (4 < uVar6) {
            uVar6 = 4;
            *puVar12 = 4;
          }
        }
        iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f363b/*"focaltech,key-x-coords"*/,puVar10 + 0xe,uVar6,0)
        ;
        if (iVar4 < 0) {
          printk(0xffffff80099f3652/*<KERN_3>"[FTS_TS/E]%s:Key Y Coords undefined!\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
        }
        iVar4 = of_property_read_variable_u32_array
                          (lVar15,0xffffff80099f367a/*"focaltech,key-y-coords"*/,puVar10 + 10,puVar10[5],0);
        if (iVar4 < 0) {
          printk(0xffffff80099f3691/*<KERN_3>"[FTS_TS/E]%s:Key X Coords undefined!\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
        }
        printk(0xffffff80099f36b9/*<KERN_6>"[FTS_TS/I]%s:VK Number:%d, key:(%d,%d,%d), coords:(%d,%d),(%d,%d),(%d,%d)\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/,puVar10[5],puVar10[6],puVar10[7],puVar10[8],
               puVar10[0xe],puVar10[10],puVar10[0xf],puVar10[0xb],puVar10[0x10],puVar10[0xc]);
      }
      uVar5 = of_get_named_gpio_flags(lVar15,0xffffff80099f3706/*"focaltech,reset-gpio"*/,0,puVar10 + 3);
      puVar10[2] = uVar5;
      uVar5 = of_get_named_gpio_flags(lVar15,0xffffff80099f371b/*"focaltech,irq-gpio"*/,0,puVar10 + 1);
      *puVar10 = uVar5;
      iVar4 = of_property_read_variable_u32_array(lVar15,0xffffff80099f372e/*"focaltech,max-touch-number"*/,&uStack_80,1,0);
      if (iVar4 < 0) {
        printk(0xffffff80099f3749/*<KERN_3>"[FTS_TS/E]%s:Unable to get max-touch-number, please check dts\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/);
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
      printk(0xffffff80099f378a/*<KERN_6>"[FTS_TS/I]%s:max touch number:%d, irq gpio:%d, reset gpio:%d\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/,uVar6,*puVar10,puVar10[2]);
      printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f356b/*"fts_parse_dt"*/,0x68e);
    }
    lVar15 = __alloc_workqueue_key(0xffffff80099076bc/*"%s"*/,0xe000a,1,0,0,0xffffff80099f32fa/*"fts_wq"*/);
    plVar9[10] = lVar15;
    if (lVar15 == 0) {
      printk(0xffffff80099f3301/*<KERN_3>"[FTS_TS/E]%s:create fts workqueue fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
    }
    *(undefined4 *)(plVar9 + 0x36) = 0;
    __mutex_init(plVar9 + 0x37,0xffffff80099f332b/*"&ts_data->report_mutex"*/,&fts_ts_probe_entry___key);
    __mutex_init(plVar9 + 0x3b,0xffffff80099f3342/*"&ts_data->bus_lock"*/,&fts_ts_probe_entry___key_29);
    __init_waitqueue_head(plVar9 + 0x2b,0xffffff80099f3355/*"&ts_data->ts_waitqueue"*/,&fts_ts_probe_entry___key_31);
    iVar4 = fts_bus_init(plVar9);
    if (iVar4 == 0) {
      lVar15 = plVar9[5];
      printk(0xffffff80099f2f04/*"[FTS_TS]%s: Enter\n"*/,0xffffff80099f385e/*"fts_input_init"*/);
      puVar11 = (undefined8 *)input_allocate_device();
      if (puVar11 == (undefined8 *)0x0) {
        printk(0xffffff80099f386d/*<KERN_3>"[FTS_TS/E]%s:Failed to allocate memory for input device\n"*/,0xffffff80099f385e/*"fts_input_init"*/);
        iVar4 = -0xc;
LAB_ffffff8008a8e264:
        printk(0xffffff80099f3390/*<KERN_3>"[FTS_TS/E]%s:input initialize fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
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
           (printk(0xffffff80099f38a8/*<KERN_6>"[FTS_TS/I]%s:set key capabilities\n"*/,0xffffff80099f385e/*"fts_input_init"*/), *(int *)(lVar15 + 0x14) != 0)) {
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
          printk(0xffffff80099f38cd/*<KERN_3>"[FTS_TS/E]%s:Input device registration failed\n"*/,0xffffff80099f385e/*"fts_input_init"*/);
          puVar11[0x57] = 0;
          input_free_device(puVar11);
          goto LAB_ffffff8008a8e264;
        }
        plVar9[3] = (long)puVar11;
        printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f385e/*"fts_input_init"*/,0x4cd);
        lVar15 = kmem_cache_alloc_trace(uRamffffff8009add650,0x14080c0,0x1000);
        plVar9[0x69] = lVar15;
        if (lVar15 == 0) {
          printk(0xffffff80099f38fe/*<KERN_3>"[FTS_TS/E]%s:failed to alloc memory for touch buf\n"*/,0xffffff80099f3933/*"fts_buffer_init"*/);
          printk(0xffffff80099f33b6/*<KERN_3>"[FTS_TS/E]%s:buffer init fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
          iVar4 = -0xc;
        }
        else {
          *(undefined1 *)((long)plVar9 + 0x217) = 0;
          *(undefined4 *)((long)plVar9 + 0x344) = 0xf;
          *(undefined8 *)((long)plVar9 + 0x35c) = 0;
          printk(0xffffff80099f2f04/*"[FTS_TS]%s: Enter\n"*/,0xffffff80099f3943/*"fts_gpio_configure"*/);
          puVar12 = (uint *)plVar9[5];
          if (*puVar12 < 0x500) {
            iVar4 = gpio_request(*puVar12,0xffffff80099f3956/*"fts_irq_gpio"*/);
            if (iVar4 == 0) {
              gpio_to_desc(*(undefined4 *)plVar9[5]);
              iVar4 = gpiod_direction_input();
              if (iVar4 == 0) {
                puVar12 = (uint *)plVar9[5];
                goto LAB_ffffff8008a8e410;
              }
              uVar17 = 0xffffff80099f3991/*<KERN_3>"[FTS_TS/E]%s:[GPIO]set_direction for irq gpio failed\n"*/;
LAB_ffffff8008a8e438:
              printk(uVar17,0xffffff80099f3943/*"fts_gpio_configure"*/);
LAB_ffffff8008a8e444:
              if (*(uint *)plVar9[5] < 0x500) {
                gpio_free();
              }
            }
            else {
              printk(0xffffff80099f3963/*<KERN_3>"[FTS_TS/E]%s:[GPIO]irq gpio request failed\n"*/,0xffffff80099f3943/*"fts_gpio_configure"*/);
            }
            printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f3943/*"fts_gpio_configure"*/,0x617);
            printk(0xffffff80099f33d7/*<KERN_3>"[FTS_TS/E]%s:configure the gpios fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
          }
          else {
LAB_ffffff8008a8e410:
            if (puVar12[2] < 0x500) {
              iVar4 = gpio_request(puVar12[2],0xffffff80099f39c9/*"fts_reset_gpio"*/);
              if (iVar4 != 0) {
                uVar17 = 0xffffff80099f39d8/*<KERN_3>"[FTS_TS/E]%s:[GPIO]reset gpio request failed\n"*/;
                goto LAB_ffffff8008a8e438;
              }
              uVar17 = gpio_to_desc(*(undefined4 *)(plVar9[5] + 8));
              iVar4 = gpiod_direction_output_raw(uVar17,1);
              if (iVar4 != 0) {
                printk(0xffffff80099f3a08/*<KERN_3>"[FTS_TS/E]%s:[GPIO]set_direction for reset gpio failed\n"*/,0xffffff80099f3943/*"fts_gpio_configure"*/);
                if (*(uint *)(plVar9[5] + 8) < 0x500) {
                  gpio_free();
                }
                goto LAB_ffffff8008a8e444;
              }
            }
            printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f3943/*"fts_gpio_configure"*/,0x60d);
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
                printk(0xffffff80099f3c74/*<KERN_6>"[FTS_TS/I]%s:verify id:0x%02x%02x\n"*/,0xffffff80099f3c61/*"fts_get_chip_types"*/,(char)uStack_7c,uStack_7c._1_1_);
                if ((cVar2 == -0x7e) && (cVar3 == '\x03')) {
                  psVar14 = (short *)0xffffff80095e64b0/*"!"*/;
                }
                else {
                  uVar6 = (uint)CONCAT11(cVar2,cVar3);
                  memset(puVar11,0,0x12);
                  if (uVar6 - 0x820a < 2) {
                    psVar14 = (short *)0xffffff80095e64b0/*"!"*/;
                  }
                  else {
                    psVar14 = (short *)0xffffff80095e64b0/*"!"*/;
                    if (uVar6 != 0) {
                      psVar14 = (short *)0xffffff80095e64ba/*"!"*/;
                      if ((cVar2 == -0x7e) && (cVar3 == '\x04')) goto LAB_ffffff8008a8e700;
                      memset(puVar11,0,0x12);
                      if (uVar6 != 0) {
                        printk(0xffffff80099f3adb/*"[FTS_TS]%s:TP not ready, read:0x%02x%02x\n"*/,0xffffff80099f3a74/*"fts_get_ic_information"*/,(char)uStack_7c,uStack_7c._1_1_
                              );
                        uVar17 = 0xffffff80099f3b05/*"[FTS_TS]%s:**NOTREAD*****ret******chip_id[0]********chip_id[1]*******:%d,%x,%x\n"*/;
                        iVar7 = -0x3d;
                        goto LAB_ffffff8008a8e570;
                      }
                      psVar14 = (short *)0xffffff80095e64ba/*"!"*/;
                    }
                  }
                  printk(0xffffff80099f3ccb/*"[FTS_TS]%s:cid:%x==%x\n"*/,0xffffff80099f3cbd/*"fts_match_cid"*/,uVar6,uVar6);
                  printk(0xffffff80099f3c99/*<KERN_6>"[FTS_TS/I]%s:match cid,type:0x%x\n"*/,0xffffff80099f3cbd/*"fts_match_cid"*/,0x21);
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
                  printk(0xffffff80099f3c99/*<KERN_6>"[FTS_TS/I]%s:match cid,type:0x%x\n"*/,0xffffff80099f3cbd/*"fts_match_cid"*/,0x21);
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
              printk(0xffffff80099f3a42/*"[FTS_TS]%s:chip id read invalid, read:0x%02x%02x\n"*/,0xffffff80099f3a74/*"fts_get_ic_information"*/,(char)uStack_7c,uStack_7c._1_1_);
              uVar17 = 0xffffff80099f3a8b/*"[FTS_TS]%s:**INVALID*****ret******chip_id[0]********chip_id[1]*******:%d,%x,%x\n"*/;
LAB_ffffff8008a8e570:
              printk(uVar17,0xffffff80099f3a74/*"fts_get_ic_information"*/,iVar7,(char)uStack_7c,uStack_7c._1_1_);
              iVar4 = iVar4 + 1;
              msleep(5);
              iVar18 = iVar18 + 5;
            } while (iVar4 != 5);
            printk(0xffffff80099f3b55/*<KERN_6>"[FTS_TS/I]%s:fw is invalid, need read boot id\n"*/,0xffffff80099f3a74/*"fts_get_ic_information"*/);
            if (*(char *)((long)plVar9 + 0x31) != '\0') {
              fts_hid2std();
            }
            uStack_80 = uStack_80 & 0xffff0000;
            uStack_78 = CONCAT44(uStack_78._4_4_,0xaa55);
            iVar4 = fts_write(&uStack_78,2);
            if (iVar4 < 0) {
              printk(0xffffff80099f3ce2/*<KERN_3>"[FTS_TS/E]%s:start cmd write fail\n"*/,0xffffff80099f3d07/*"fts_read_bootid"*/);
LAB_ffffff8008a8ea28:
              uVar17 = 0xffffff80099f3b86/*<KERN_3>"[FTS_TS/E]%s:read boot id fail\n"*/;
LAB_ffffff8008a8ea30:
              printk(uVar17,0xffffff80099f3a74/*"fts_get_ic_information"*/);
              uVar17 = 0xffffff80099f3400/*<KERN_3>"[FTS_TS/E]%s:not focal IC, unregister driver\n"*/;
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
                printk(0xffffff80099f3d17/*<KERN_3>"[FTS_TS/E]%s:read boot id fail,read:0x%02x%02x\n"*/,0xffffff80099f3d07/*"fts_read_bootid"*/,(char)uStack_80,uStack_80._1_1_);
                iVar4 = -5;
                goto LAB_ffffff8008a8ea28;
              }
              uStack_7c = (undefined2)uStack_80;
              printk(0xffffff80099f3c74/*<KERN_6>"[FTS_TS/I]%s:verify id:0x%02x%02x\n"*/,0xffffff80099f3c61/*"fts_get_chip_types"*/,uStack_80 & 0xff,uStack_80._1_1_);
              if ((cVar2 != -0x7e) || ((cVar3 != -0x5f && (cVar3 != '\x01')))) {
                iVar4 = -0x3d;
                uVar17 = 0xffffff80099f3ba8/*<KERN_3>"[FTS_TS/E]%s:can't get ic informaton\n"*/;
                goto LAB_ffffff8008a8ea30;
              }
              memset(puVar11,0,0x12);
              printk(0xffffff80099f3c99/*<KERN_6>"[FTS_TS/I]%s:match cid,type:0x%x\n"*/,0xffffff80099f3cbd/*"fts_match_cid"*/,0x21);
              uVar13 = uRamffffff80095e64d4;
              uVar17 = uRamffffff80095e64cc;
              *puVar11 = uRamffffff80095e64c4;
              *(undefined8 *)((long)plVar9 + 0x44) = uVar17;
              *(undefined2 *)((long)plVar9 + 0x4c) = uVar13;
              uVar13 = uRamffffff80095e64b8;
              *(undefined8 *)((long)plVar9 + 0x32) = uRamffffff80095e64b0;
              *(undefined2 *)((long)plVar9 + 0x3a) = uVar13;
              printk(0xffffff80099f3bd0/*"[FTS_TS]%s:*******ret******chip_id[0]********chip_id[1]*******:%d,%x,%x\n"*/,0xffffff80099f3a74/*"fts_get_ic_information"*/,0,(char)uStack_7c,uStack_7c._1_1_);
LAB_ffffff8008a8e8a0:
              printk(0xffffff80099f3c19/*<KERN_6>"[FTS_TS/I]%s:get ic information, chip id = 0x%02x%02x(cid type=0x%x)\n"*/,0xffffff80099f3a74/*"fts_get_ic_information"*/,*(undefined1 *)((long)plVar9 + 0x34),
                     *(undefined1 *)((long)plVar9 + 0x35),*(undefined2 *)((long)plVar9 + 0x3c));
              iVar4 = fts_create_apk_debug_channel(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f3430/*<KERN_3>"[FTS_TS/E]%s:create apk debug node fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              iVar4 = fts_create_sysfs(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f345b/*<KERN_3>"[FTS_TS/E]%s:create sysfs node fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              iVar4 = fts_point_report_check_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f3482/*<KERN_3>"[FTS_TS/E]%s:init point report check fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              iVar4 = fts_ex_mode_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34af/*<KERN_3>"[FTS_TS/E]%s:init glove/cover/charger fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              iVar4 = fts_gesture_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34dd/*<KERN_3>"[FTS_TS/E]%s:init gesture fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              iVar4 = fts_esdcheck_init(plVar9);
              if (iVar4 != 0) {
                printk(0xffffff80099f34ff/*<KERN_3>"[FTS_TS/E]%s:init esd check fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
              }
              puVar10 = (undefined4 *)plVar9[5];
              gpio_to_desc(*puVar10);
              uVar5 = gpiod_to_irq();
              *(undefined4 *)(plVar9 + 0x40) = uVar5;
              puVar10[1] = 0x2002;
              printk(0xffffff80099f3d49/*<KERN_6>"[FTS_TS/I]%s:irq:%d, flag:%x\n"*/,0xffffff80099f3d69/*"fts_irq_registration"*/,(int)plVar9[0x40]);
              iVar4 = request_threaded_irq
                                ((int)plVar9[0x40],0,fts_irq_handler,puVar10[1],0xffffff80099f3113/*"fts_ts"*/,
                                 plVar9);
              if (iVar4 == 0) {
                iVar4 = fts_fwupg_init(plVar9);
                if (iVar4 != 0) {
                  printk(0xffffff80099f3546/*<KERN_3>"[FTS_TS/E]%s:init fw upgrade fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
                }
                if (plVar9[10] != 0) {
                  plVar9[0x27] = 0xfffffffe0;
                  plVar9[0x28] = (long)(plVar9 + 0x28);
                  plVar9[0x29] = (long)(plVar9 + 0x28);
                  plVar9[0x2a] = (long)fts_resume_work;
                }
                zxw_set_touch_type(2);
                printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/,0x802);
                goto LAB_ffffff8008a8dc1c;
              }
              uVar17 = 0xffffff80099f3523/*<KERN_3>"[FTS_TS/E]%s:request irq failed\n"*/;
            }
            printk(uVar17,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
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
      printk(0xffffff80099f336c/*<KERN_3>"[FTS_TS/E]%s:bus initialize fail\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/);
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
    printk(0xffffff80099f2f2d/*"[FTS_TS]%s: Exit(%d)\n"*/,0xffffff80099f325f/*"fts_ts_probe_entry"*/,0x81d);
  }
LAB_ffffff8008a8e2cc:
  printk(0xffffff80099f31b1/*<KERN_3>"[FTS_TS/E]%s:Touch Screen(I2C BUS) driver probe fail\n"*/,0xffffff80099f3150/*"fts_ts_probe"*/);
  kfree(plVar9);
LAB_ffffff8008a8e2e8:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


