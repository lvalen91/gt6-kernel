/* dsi_display_dev_probe @ 0xffffff8008790ed0 body ffffff8008790ed0-ffffff8008792603 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int dsi_display_dev_probe(long param_1)

{
  long *plVar1;
  undefined *puVar2;
  bool bVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  int iVar7;
  undefined4 uVar8;
  uint uVar9;
  uint uVar10;
  long lVar11;
  long *plVar12;
  long lVar13;
  long lVar14;
  long lVar15;
  undefined8 uVar16;
  long *plVar17;
  ulong uVar18;
  ulong *puVar19;
  ulong uVar20;
  undefined8 uVar21;
  undefined8 uStack_78;
  ulong uStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  if ((param_1 == 0) || (*(long *)(param_1 + 0x288) == 0)) {
    printk(0xffffff8009995754,0xffffff800999577b);
    iVar4 = -0x13;
    goto LAB_ffffff8008791060;
  }
  lVar11 = of_get_property(*(long *)(param_1 + 0x288),0xffffff80099576c1,0);
  lVar14 = -0x7ff666a86f;
  if (lVar11 != 0) {
    lVar14 = lVar11;
  }
  iVar4 = strcmp(lVar14);
  uVar18 = (ulong)(iVar4 != 0);
  plVar12 = (long *)devm_kmalloc(param_1 + 0x10,0xad0,0x14080c0);
  if (plVar12 == (long *)0x0) {
    iVar4 = -0xc;
    goto LAB_ffffff8008791060;
  }
  uVar21 = *(undefined8 *)(param_1 + 0x288);
  iVar5 = of_count_phandle_with_args(uVar21,0xffffff8009995726,0);
  if (iVar5 < 1) {
    lVar13 = 0;
    lVar11 = 0;
  }
  else {
    iVar7 = 0;
    do {
      lVar11 = of_parse_phandle(uVar21,0xffffff8009995726,iVar7);
      lVar13 = of_get_property(lVar11,0xffffff80099576c1,0);
      if (lVar13 == 0) {
        printk(0xffffff8009995799,0xffffff800999577b);
      }
      else if (*(char *)(uVar18 * 0x228 + -0x7ff5f29a58) == '\0') {
        lVar15 = of_find_property(lVar11,0xffffff800999573c,0);
        if (lVar15 != 0) goto LAB_ffffff80087910c0;
      }
      else {
        iVar6 = strcmp(&boot_displays + uVar18 * 0x228,lVar13);
        if (iVar6 == 0) goto LAB_ffffff80087910c0;
      }
      iVar7 = iVar7 + 1;
    } while (iVar7 != iVar5);
    lVar11 = 0;
  }
LAB_ffffff80087910c0:
  uVar21 = *(undefined8 *)(param_1 + 0x288);
  plVar12[6] = lVar14;
  plVar12[0x21] = lVar11;
  puVar2 = &dsi_display_secondary;
  if (iVar4 == 0) {
    puVar2 = &dsi_display_primary;
  }
  plVar12[4] = lVar13;
  *plVar12 = param_1;
  *(undefined8 *)(uVar18 * 0x228 + -0x7ff5f29a50) = uVar21;
  *(long **)(uVar18 * 0x228 + -0x7ff5f29a40) = plVar12;
  plVar12[0x158] = (long)(&boot_displays + uVar18 * 0x228);
  uStack_78 = 0xffffffffffffffff;
  uStack_70 = 0xffffffffffffffff;
  uVar21 = strlen(puVar2);
  lVar14 = strnstr(puVar2,0xffffff8009996fe8,uVar21);
  if (lVar14 != 0) {
    *(undefined1 *)((long)plVar12 + 0x49) = 1;
  }
  uVar21 = strlen(puVar2);
  lVar14 = strnstr(puVar2,0xffffff8009996fee,uVar21);
  if (lVar14 != 0) {
    lVar11 = strlen(0xffffff8009996fee);
    iVar4 = kstrtoll(lVar14 + lVar11,10,&uStack_70);
    if (iVar4 == 0) {
      uVar21 = strlen(puVar2);
      lVar14 = strnstr(puVar2,0xffffff8009997030,uVar21);
      if (lVar14 != 0) {
        lVar11 = strlen(0xffffff8009997030);
        iVar4 = kstrtoll(lVar14 + lVar11,10,&uStack_78);
        if (iVar4 != 0) {
          printk(0xffffff8009997038,0xffffff8009996fc5,puVar2);
          uStack_70 = 0xffffffffffffffff;
        }
      }
    }
    else {
      printk(0xffffff8009996ff6,0xffffff8009996fc5,puVar2);
    }
  }
  *(long **)(param_1 + 0xa8) = plVar12;
  *(int *)(plVar12 + 0x134) = (int)uStack_70;
  *(int *)((long)plVar12 + 0x9a4) = (int)uStack_78;
  iVar4 = sysfs_create_file_ns(param_1 + 0x20,&dev_attr_panel_status,0);
  if (iVar4 < 0) {
    kobject_del(param_1 + 0x20);
  }
  plVar1 = plVar12 + 10;
  lVar14 = *plVar12;
  __mutex_init(plVar1,0xffffff80099970a1,&dsi_display_init___key);
  if (plVar12[0x21] == 0) goto LAB_ffffff8008792388;
  mutex_lock(plVar1);
  lVar13 = of_get_property(plVar12[0x21],0xffffff800997423a,0);
  lVar11 = -0x7ff664ffc4;
  if (lVar13 != 0) {
    lVar11 = lVar13;
  }
  plVar12[0x157] = 0;
  plVar12[5] = lVar11;
  iVar4 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
  iVar5 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971d4);
  iVar7 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971e0);
  lVar11 = plVar12[0x21];
  uVar21 = *(undefined8 *)(*plVar12 + 0x288);
  printk(0xffffff80099971ed,0xffffff800999723a,0xffffff800999723a,_panel_chip_type,iVar4,iVar5,iVar7
        );
  if ((iVar7 != 0 || iVar5 != 0) || _panel_chip_type != 0) {
    if (plVar12[0x156] != 0) goto LAB_ffffff80087912c8;
LAB_ffffff8008791448:
    uVar10 = of_property_count_elems_of_size(plVar12[0x21],0xffffff800999724f,4);
    *(uint *)(plVar12 + 0x13) = uVar10;
    if (plVar12[0x156] != 0) {
      uVar9 = 0xffffffed;
      if (uVar10 == 0) goto LAB_ffffff80087914b0;
LAB_ffffff800879149c:
      if (uVar9 != uVar10) {
        uVar21 = 0xffffff800999728c;
        goto LAB_ffffff800879198c;
      }
      goto LAB_ffffff80087912d0;
    }
    uVar9 = of_property_count_elems_of_size(plVar12[0x21],0xffffff800999724f,4);
    if ((uVar9 != 0) && (uVar10 = *(uint *)(plVar12 + 0x13), uVar10 != 0))
    goto LAB_ffffff800879149c;
LAB_ffffff80087914b0:
    uVar21 = 0xffffff8009997261;
    goto LAB_ffffff800879198c;
  }
  iVar5 = 0x780;
  iVar7 = 0x438;
  _panel_chip_type = 0;
  if (plVar12[0x156] == 0) goto LAB_ffffff8008791448;
LAB_ffffff80087912c8:
  uVar10 = 0xffffffed;
  *(undefined4 *)(plVar12 + 0x13) = 0xffffffed;
LAB_ffffff80087912d0:
  lVar13 = 0;
  plVar17 = plVar12 + 0x18;
  do {
    uVar8 = dsi_display_get_phandle_index(plVar12,0xffffff800999724f,uVar10,lVar13);
    lVar15 = of_parse_phandle(uVar21,0xffffff80099972c2,uVar8);
    plVar17[-3] = lVar15;
    uVar8 = dsi_display_get_phandle_index(plVar12,0xffffff80099972d0,(int)plVar12[0x13],lVar13);
    lVar15 = of_parse_phandle(uVar21,0xffffff80099972e1,uVar8);
    *plVar17 = lVar15;
    if (lVar13 != 0) break;
    uVar10 = *(uint *)(plVar12 + 0x13);
    lVar13 = 1;
    plVar17 = plVar17 + 6;
  } while (1 < uVar10);
  switch(_panel_chip_type) {
  case 0:
    if ((iVar7 != 0x4b0) || (iVar5 != 0x780)) {
      uVar16 = 0xffffff8009997373;
      goto code_r0xffffff8008791678;
    }
    if (iVar4 == 0xd) {
      uVar16 = 0xffffff8009997306;
    }
    else {
      if (iVar4 != 0xc) {
        lVar11 = of_parse_phandle(lVar11,0xffffff800999731e,0);
        plVar12[0x22] = lVar11;
        printk(0xffffff8009997332,0xffffff800999723a);
        goto code_r0xffffff80087918f4;
      }
      uVar16 = 0xffffff80099972ee;
    }
LAB_ffffff80087915f0:
    lVar11 = of_parse_phandle(lVar11,uVar16,0);
    goto LAB_ffffff80087918f0;
  case 1:
    switch(iVar4) {
    case 1:
      uVar16 = 0xffffff80099973c5;
      break;
    case 2:
      uVar16 = 0xffffff80099973df;
      break;
    case 3:
      uVar16 = 0xffffff80099973fc;
      break;
    case 4:
      uVar16 = 0xffffff8009997419;
      break;
    default:
      if ((iVar7 == 800) && (iVar5 == 0x500)) {
        uVar16 = 0xffffff8009997446;
      }
      else if ((iVar7 == 0x2d0) && (iVar5 == 0x780)) {
        uVar16 = 0xffffff8009997459;
      }
      else if (iVar4 == 0x12) {
        uVar16 = 0xffffff800999746d;
      }
      else if ((iVar7 == 0x41a) && (iVar5 == 0x578)) {
        uVar16 = 0xffffff8009997484;
      }
      else {
        uVar16 = 0xffffff800999749a;
      }
      lVar11 = of_parse_phandle(lVar11,uVar16,0);
      plVar12[0x22] = lVar11;
      goto code_r0xffffff80087918f4;
    case 6:
      uVar16 = 0xffffff800999742f;
    }
code_r0xffffff8008791678:
    lVar11 = of_parse_phandle(lVar11,uVar16,0);
    goto LAB_ffffff80087918f0;
  default:
    if ((_panel_chip_type | 1) == 7) {
      if (iVar4 == 1) {
        uVar16 = 0xffffff80099974ac;
      }
      else if ((iVar7 == 0x1e0) && (iVar5 == 0x500)) {
        uVar16 = 0xffffff80099974c4;
      }
      else {
        if (iVar4 != 5) {
          if (_panel_chip_type == 7) {
            uVar16 = 0xffffff80099974ee;
          }
          else {
            uVar16 = 0xffffff80099974f3;
          }
          goto LAB_ffffff80087915f0;
        }
        uVar16 = 0xffffff80099974d4;
      }
      goto LAB_ffffff80087918e0;
    }
    switch(_panel_chip_type) {
    case 2:
      if ((iVar7 == 800) && (iVar5 == 0x500)) {
        uVar16 = 0xffffff8009997503;
        break;
      }
      if ((iVar7 == 0x1e0) && (iVar5 == 0x500)) {
        uVar16 = 0xffffff8009997514;
        break;
      }
      if ((iVar7 == 600) && (iVar5 == 0x400)) {
        if (iVar4 == 0xf) {
          uVar16 = 0xffffff8009997525;
        }
        else {
          printk(0xffffff800999753c,0xffffff800999723a);
          uVar16 = 0xffffff800999757a;
        }
      }
      else if ((iVar7 == 0x2d0) && (iVar5 == 0x500)) {
        if (iVar4 == 0x10) {
          uVar16 = 0xffffff80099975e0;
        }
        else if (iVar4 == 7) {
          printk(0xffffff800999758b,0xffffff800999723a);
          uVar16 = 0xffffff80099975cc;
        }
        else {
          printk(0xffffff8009997600,0xffffff800999723a);
          uVar16 = 0xffffff800999763e;
        }
      }
      else if (iVar4 == 0x11) {
        uVar16 = 0xffffff8009997668;
      }
      else if (iVar4 == 1) {
        uVar16 = 0xffffff800999764f;
      }
      else {
        uVar16 = 0xffffff8009997681;
      }
      lVar11 = of_parse_phandle(lVar11,uVar16,0);
      goto code_r0xffffff8008791578;
    default:
      if ((iVar7 == 800) && (iVar5 == 0x500)) {
        uVar16 = 0xffffff8009997446;
      }
      else if (iVar4 == 1) {
        uVar16 = 0xffffff8009997657;
      }
      else {
        uVar16 = 0xffffff800999749a;
      }
      break;
    case 9:
      uVar16 = 0xffffff8009997730;
      break;
    case 10:
      uVar16 = 0xffffff8009997759;
      break;
    case 0xb:
      uVar16 = 0xffffff8009997768;
      break;
    case 0xc:
      uVar16 = 0xffffff8009997780;
      break;
    case 0xd:
      uVar16 = 0xffffff800999779a;
      break;
    case 0xe:
      uVar16 = 0xffffff80099977b3;
      break;
    case 0xf:
      uVar16 = 0xffffff80099977cc;
      break;
    case 0x10:
      uVar16 = 0xffffff80099977e6;
      break;
    case 0x11:
      uVar16 = 0xffffff80099977fa;
      break;
    case 0x12:
      uVar16 = 0xffffff8009997817;
      break;
    case 0x13:
      uVar16 = 0xffffff8009997830;
      break;
    case 0x14:
      printk(0xffffff8009997850,0xffffff800999723a);
      uVar16 = 0xffffff800999789d;
      break;
    case 0x15:
      uVar16 = 0xffffff80099978bd;
      break;
    case 0x16:
      uVar16 = 0xffffff80099978d7;
      break;
    case 0x17:
      uVar16 = 0xffffff80099978f7;
      break;
    case 0x27:
      switch(iVar4) {
      case 0x2d:
        uVar16 = 0xffffff80099976ac;
        break;
      case 0x2e:
        uVar16 = 0xffffff80099976c3;
        break;
      case 0x2f:
        uVar16 = 0xffffff80099976d9;
        break;
      case 0x30:
        uVar16 = 0xffffff80099976ef;
        break;
      case 0x31:
        uVar16 = 0xffffff8009997705;
        break;
      case 0x32:
        uVar16 = 0xffffff800999771b;
        break;
      case 0x33:
        GetLt8912bTiming();
        uVar16 = 0xffffff8009997692;
        break;
      default:
        goto code_r0xffffff80087918f4;
      }
      goto LAB_ffffff80087915f0;
    case 0x56:
      uVar16 = 0xffffff8009997912;
      break;
    case 100:
    case 0x65:
    case 0x66:
      uVar16 = 0xffffff8009997373;
      break;
    case 0x67:
      uVar16 = 0xffffff8009997747;
    }
LAB_ffffff80087918e0:
    lVar11 = of_parse_phandle(lVar11,uVar16,0);
LAB_ffffff80087918f0:
    plVar12[0x22] = lVar11;
    goto code_r0xffffff80087918f4;
  case 3:
    uVar16 = 0xffffff8009997382;
    break;
  case 4:
    uVar16 = 0xffffff800999738f;
    break;
  case 5:
    uVar16 = 0xffffff80099973b1;
    break;
  case 8:
    uVar16 = 0xffffff80099973a0;
  }
  lVar11 = of_parse_phandle(lVar11,uVar16,0);
code_r0xffffff8008791578:
  plVar12[0x22] = lVar11;
code_r0xffffff80087918f4:
  if (plVar12[0x22] == 0) {
    uVar21 = 0xffffff8009997927;
LAB_ffffff800879198c:
    printk(uVar21,0xffffff800999723a);
    lVar14 = plVar12[4];
    uVar21 = 0xffffff8009997145;
    uVar18 = 0xffffffed;
LAB_ffffff8008792348:
    printk(uVar21,0xffffff800999712f,lVar14,uVar18 & 0xffffffff);
    mutex_unlock(plVar1);
    uVar21 = 0xffffff80099970b8;
    uVar18 = uVar18 & 0xffffffff;
LAB_ffffff80087923b4:
    printk(uVar21,0xffffff80099970ea,uVar18);
  }
  else {
    lVar11 = *plVar12;
    uStack_70 = uStack_70 & 0xffffffff00000000;
    if (lVar11 == 0) {
      printk(0xffffff800999798a,0xffffff80099979ba);
    }
    else {
      uVar8 = of_get_named_gpio_flags(*(undefined8 *)(lVar11 + 0x288),0xffffff80099979d4,0,0);
      *(undefined4 *)(plVar12 + 0xe) = uVar8;
      _dp_power = of_get_named_gpio_flags(*(undefined8 *)(lVar11 + 0x288),0xffffff80099979ea,0,0);
      if (0x4ff < _dp_power) {
        printk(0xffffff8009997a02,_dp_power);
      }
      if (((plVar12[0x156] != 0) ||
          (iVar5 = of_property_read_variable_u32_array
                             (*(undefined8 *)(lVar11 + 0x288),0xffffff8009997a1c,&uStack_70,1,0),
          iVar5 < 0)) || (uVar10 = (uint)uStack_70, 2 < (uint)uStack_70)) {
        printk(0xffffff8009997a31,0xffffff80099979ba);
        uStack_70 = uStack_70 & 0xffffffff00000000;
        uVar10 = 0;
      }
      *(uint *)(plVar12 + 0x159) = uVar10;
    }
    lVar11 = of_graph_get_remote_node(uVar21,0,0);
    plVar12[0x25] = lVar11;
    if (lVar11 != 0) {
      lVar11 = of_graph_get_remote_node(uVar21,0,1);
      plVar12[0x33] = lVar11;
      if (lVar11 != 0) {
        lVar11 = of_graph_get_remote_node(uVar21,0,2);
        plVar12[0x41] = lVar11;
        if (lVar11 != 0) {
          lVar11 = of_graph_get_remote_node(uVar21,0,3);
          plVar12[0x4f] = lVar11;
          if (lVar11 != 0) {
            lVar11 = of_graph_get_remote_node(uVar21,0,4);
            plVar12[0x5d] = lVar11;
            if (lVar11 != 0) {
              lVar11 = of_graph_get_remote_node(uVar21,0,5);
              plVar12[0x6b] = lVar11;
              if (lVar11 != 0) {
                lVar11 = of_graph_get_remote_node(uVar21,0,6);
                plVar12[0x79] = lVar11;
                if (lVar11 != 0) {
                  lVar11 = of_graph_get_remote_node(uVar21,0,7);
                  plVar12[0x87] = lVar11;
                  if (lVar11 != 0) {
                    lVar11 = of_graph_get_remote_node(uVar21,0,8);
                    plVar12[0x95] = lVar11;
                    if (lVar11 != 0) {
                      lVar11 = of_graph_get_remote_node(uVar21,0,9);
                      plVar12[0xa3] = lVar11;
                      if (lVar11 != 0) {
                        lVar11 = of_graph_get_remote_node(uVar21,0,10);
                        plVar12[0xb1] = lVar11;
                        if (lVar11 != 0) {
                          lVar11 = of_graph_get_remote_node(uVar21,0,0xb);
                          plVar12[0xbf] = lVar11;
                          if (lVar11 != 0) {
                            lVar11 = of_graph_get_remote_node(uVar21,0,0xc);
                            plVar12[0xcd] = lVar11;
                            if (lVar11 != 0) {
                              lVar11 = of_graph_get_remote_node(uVar21,0,0xd);
                              plVar12[0xdb] = lVar11;
                              if (lVar11 != 0) {
                                lVar11 = of_graph_get_remote_node(uVar21,0,0xe);
                                plVar12[0xe9] = lVar11;
                                if (lVar11 != 0) {
                                  lVar11 = of_graph_get_remote_node(uVar21,0,0xf);
                                  plVar12[0xf7] = lVar11;
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    printk(0xffffff8009997957,0xffffff800999723a,0xffffff800999723a,iVar4);
    if ((int)plVar12[0x13] == 0) {
      iVar4 = 0;
    }
    else {
      iVar5 = 0;
      puVar19 = (ulong *)(plVar12 + 0x14);
      do {
        uVar18 = dsi_ctrl_get(puVar19[1]);
        *puVar19 = uVar18;
        if ((uVar18 == 0) || (0xfffffffffffff000 < uVar18)) {
          printk(0xffffff8009997a68,0xffffff8009997aa4,uVar18 & 0xffffffff);
          *puVar19 = 0;
          goto LAB_ffffff80087922fc;
        }
        uVar18 = dsi_phy_get(puVar19[4]);
        puVar19[3] = uVar18;
        if ((uVar18 == 0) || (0xfffffffffffff000 < uVar18)) {
          printk(0xffffff8009997ab9,0xffffff8009997aa4,uVar18 & 0xffffffff);
          dsi_ctrl_put(*puVar19);
          puVar19[3] = 0;
          goto LAB_ffffff80087922fc;
        }
        iVar4 = iVar5 + 1;
        if (iVar5 != 0) break;
        puVar19 = puVar19 + 6;
        iVar5 = 1;
      } while (1 < *(uint *)(plVar12 + 0x13));
    }
    iVar5 = iVar4;
    uVar18 = dsi_panel_get(*plVar12 + 0x10,plVar12[0x22],plVar12[0x23],plVar12[6],
                           (int)plVar12[0x134]);
    plVar12[0x20] = uVar18;
    if ((uVar18 == 0) || (0xfffffffffffff000 < uVar18)) {
      printk(0xffffff8009997af5,0xffffff8009997aa4,uVar18 & 0xffffffff);
      plVar12[0x20] = 0;
LAB_ffffff80087922fc:
      uVar10 = iVar5 - 1;
      if (-1 < (int)uVar10) {
        lVar11 = (ulong)uVar10 + 1;
        plVar17 = plVar12 + (ulong)uVar10 * 6 + 0x17;
        do {
          dsi_ctrl_put(plVar17[-3]);
          dsi_phy_put(*plVar17);
          lVar11 = lVar11 + -1;
          plVar17 = plVar17 + -6;
        } while (0 < lVar11);
      }
      if ((int)uVar18 != 0) {
        lVar14 = plVar12[4];
        uVar21 = 0xffffff800999717c;
        goto LAB_ffffff8008792348;
      }
    }
    else {
      if ((int)plVar12[0x13] == 0) {
        uVar20 = 0;
      }
      else {
        bVar3 = false;
        plVar17 = plVar12 + 0x17;
        uVar20 = 1;
        while( true ) {
          lVar11 = *plVar17;
          *(undefined1 *)(lVar11 + 0x291) = *(undefined1 *)(uVar18 + 0x3dc);
          *(undefined4 *)(lVar11 + 0x294) = *(undefined4 *)(plVar12[0x20] + 0x3e0);
          if ((bVar3) || (*(uint *)(plVar12 + 0x13) <= uVar20)) break;
          uVar18 = plVar12[0x20];
          bVar3 = true;
          uVar20 = uVar20 + 1;
          plVar17 = plVar17 + 6;
        }
      }
      iVar5 = (int)uVar20;
      uVar10 = of_property_read_variable_u8_array
                         (*(undefined8 *)(*plVar12 + 0x288),0xffffff8009997b7d,&uStack_70,4,0);
      uVar10 = uVar10 & (int)uVar10 >> 0x1f;
      if (uVar10 == 0x16) {
        lVar11 = of_get_property(*(undefined8 *)(*plVar12 + 0x288),0xffffff8009997b8e,0);
        if (lVar11 == 0) goto LAB_ffffff8008791e18;
        iVar4 = strcmp(lVar11,0xffffff8009997b9c);
        if (iVar4 == 0) {
          lVar11 = 0x108040200000001;
        }
        else {
          iVar4 = strcmp(lVar11,0xffffff8009997baa);
          if (iVar4 == 0) {
            lVar11 = 0x201080400000002;
          }
          else {
            iVar4 = strcmp(lVar11,0xffffff8009997bb8);
            if (iVar4 == 0) {
              lVar11 = 0x402010800000003;
            }
            else {
              iVar4 = strcmp(lVar11,0xffffff8009997bc6);
              if (iVar4 == 0) {
                lVar11 = 0x204080100000004;
              }
              else {
                iVar4 = strcmp(lVar11,0xffffff8009997bd4);
                if (iVar4 == 0) {
                  lVar11 = 0x408010200000005;
                }
                else {
                  iVar4 = strcmp(lVar11,0xffffff8009997be2);
                  if (iVar4 == 0) {
                    lVar11 = 0x801020400000006;
                  }
                  else {
                    iVar4 = strcmp(lVar11,0xffffff8009997bf0);
                    if (iVar4 != 0) {
                      printk(0xffffff8009997bfe,0xffffff8009997b62,0xffffff8009997b62,lVar11);
                      goto LAB_ffffff8008791e18;
                    }
                    lVar11 = 0x102040800000007;
                  }
                }
              }
            }
          }
        }
LAB_ffffff8008791e20:
        plVar12[0x133] = lVar11;
      }
      else {
        if (uVar10 != 0) {
LAB_ffffff8008791e18:
          lVar11 = 0x804020100000000;
          goto LAB_ffffff8008791e20;
        }
        *(char *)((long)plVar12 + 0x99c) = (char)(1L << (uStack_70 & 0x3f));
        *(char *)((long)plVar12 + 0x99d) = (char)(1L << (uStack_70 >> 8 & 0x3f));
        *(char *)((long)plVar12 + 0x99e) = (char)(1L << (uStack_70 >> 0x10 & 0x3f));
        *(char *)((long)plVar12 + 0x99f) = (char)(1L << (uStack_70 >> 0x18 & 0x3f));
      }
      lVar11 = plVar12[0x20];
      if (plVar12[0x156] == 0) {
        iVar4 = of_property_read_string_helper(plVar12[0x21],0xffffff8009997d11,0,0,0);
      }
      else {
        iVar4 = -0x13;
      }
      uVar18 = devm_clk_get(*plVar12 + 0x10,0xffffff8009941a44);
      if ((uVar18 != 0) && (uVar18 < 0xfffffffffffff001)) {
        plVar12[0x113] = uVar18;
        plVar12[0x112] = uVar18;
      }
      if (0 < iVar4) {
        iVar7 = 0;
        do {
          if (plVar12[0x156] == 0) {
            of_property_read_string_helper(plVar12[0x21],0xffffff8009997d11,&uStack_70,1,iVar7);
          }
          uVar18 = devm_clk_get(*plVar12 + 0x10,uStack_70);
          if ((uVar18 == 0) || (0xfffffffffffff000 < uVar18)) {
            printk(0xffffff8009997cc9,0xffffff8009997cf9,uStack_70,uVar18 & 0xffffffff);
            uVar20 = uStack_70;
            uVar21 = strlen(uStack_70);
            lVar13 = strnstr(uVar20,0xffffff8009997c67,uVar21);
            uVar20 = uStack_70;
            if (lVar13 == 0) {
              uVar21 = strlen(uStack_70);
              lVar13 = strnstr(uVar20,0xffffff8009997c70,uVar21);
              uVar20 = uStack_70;
              if (lVar13 == 0) {
                uVar21 = strlen(uStack_70);
                lVar13 = strnstr(uVar20,0xffffff8009997c7a,uVar21);
                uVar20 = uStack_70;
                if (lVar13 == 0) {
                  uVar21 = strlen(uStack_70);
                  lVar13 = strnstr(uVar20,0xffffff8009997c84,uVar21);
                  uVar20 = uStack_70;
                  if (lVar13 == 0) {
                    if ((*(char *)(lVar11 + 0x440) != '\0') &&
                       (*(int *)(plVar12[0x20] + 0x414) == 0)) {
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997c54,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 != 0) {
                        plVar12[0x108] = 0;
                      }
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997c5d,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 != 0) {
                        plVar12[0x109] = 0;
                      }
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997c8f,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 != 0) {
                        plVar12[0x10e] = 0;
                      }
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997c9b,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 != 0) {
                        plVar12[0x10f] = 0;
                      }
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997ca8,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 != 0) {
                        plVar12[0x110] = 0;
                      }
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997cb8,uVar21);
                      if (lVar13 != 0) {
                        plVar12[0x111] = 0;
                      }
                      *(undefined1 *)(lVar11 + 0x440) = 0;
                    }
                    goto LAB_ffffff80087920c8;
                  }
                  plVar12[0x10d] = 0;
                }
                else {
                  plVar12[0x10c] = 0;
                }
              }
              else {
                plVar12[0x10b] = 0;
              }
            }
            else {
              plVar12[0x10a] = 0;
            }
            dsi_display_clocks_deinit(plVar12);
            if ((int)uVar18 != 0) {
              printk(0xffffff8009997b28,0xffffff8009997aa4,uVar18 & 0xffffffff);
              goto LAB_ffffff80087922fc;
            }
            break;
          }
LAB_ffffff80087920c8:
          uVar20 = uStack_70;
          uVar21 = strlen(uStack_70);
          lVar13 = strnstr(uVar20,0xffffff8009997c54,uVar21);
          uVar20 = uStack_70;
          if (lVar13 == 0) {
            uVar21 = strlen(uStack_70);
            lVar13 = strnstr(uVar20,0xffffff8009997c5d,uVar21);
            uVar20 = uStack_70;
            if (lVar13 == 0) {
              uVar21 = strlen(uStack_70);
              lVar13 = strnstr(uVar20,0xffffff8009997c7a,uVar21);
              uVar20 = uStack_70;
              if (lVar13 == 0) {
                uVar21 = strlen(uStack_70);
                lVar13 = strnstr(uVar20,0xffffff8009997c84,uVar21);
                uVar20 = uStack_70;
                if (lVar13 == 0) {
                  uVar21 = strlen(uStack_70);
                  lVar13 = strnstr(uVar20,0xffffff8009997c67,uVar21);
                  uVar20 = uStack_70;
                  if (lVar13 == 0) {
                    uVar21 = strlen(uStack_70);
                    lVar13 = strnstr(uVar20,0xffffff8009997c70,uVar21);
                    uVar20 = uStack_70;
                    if (lVar13 == 0) {
                      uVar21 = strlen(uStack_70);
                      lVar13 = strnstr(uVar20,0xffffff8009997c8f,uVar21);
                      uVar20 = uStack_70;
                      if (lVar13 == 0) {
                        uVar21 = strlen(uStack_70);
                        lVar13 = strnstr(uVar20,0xffffff8009997c9b,uVar21);
                        uVar20 = uStack_70;
                        if (lVar13 == 0) {
                          uVar21 = strlen(uStack_70);
                          lVar13 = strnstr(uVar20,0xffffff8009997ca8,uVar21);
                          uVar20 = uStack_70;
                          if (lVar13 == 0) {
                            uVar21 = strlen(uStack_70);
                            lVar13 = strnstr(uVar20,0xffffff8009997cb8,uVar21);
                            if (lVar13 != 0) {
                              plVar12[0x111] = uVar18;
                            }
                          }
                          else {
                            plVar12[0x110] = uVar18;
                          }
                        }
                        else {
                          plVar12[0x10f] = uVar18;
                        }
                      }
                      else {
                        plVar12[0x10e] = uVar18;
                      }
                    }
                    else {
                      plVar12[0x10b] = uVar18;
                    }
                  }
                  else {
                    plVar12[0x10a] = uVar18;
                  }
                }
                else {
                  plVar12[0x10d] = uVar18;
                }
              }
              else {
                plVar12[0x10c] = uVar18;
              }
            }
            else {
              plVar12[0x109] = uVar18;
            }
          }
          else {
            plVar12[0x108] = uVar18;
          }
          iVar7 = iVar7 + 1;
        } while (iVar7 != iVar4);
      }
    }
    mutex_unlock(plVar1);
LAB_ffffff8008792388:
    uVar10 = component_add(lVar14 + 0x10,&dsi_display_comp_ops);
    if (uVar10 != 0) {
      uVar18 = (ulong)uVar10;
      uVar21 = 0xffffff80099970fb;
      goto LAB_ffffff80087923b4;
    }
  }
  printk(0xffffff80099957ca,0xffffff800999577b,_dp_power);
  iVar4 = gpio_request(_dp_power,0xffffff80099957ee);
  if (iVar4 < 0) {
    printk(0xffffff80099957f6,0xffffff800999577b);
    if (_dp_power < 0x500) {
      gpio_free();
    }
  }
  else {
    printk(0xffffff8009995825,0xffffff800999577b);
    uVar21 = gpio_to_desc(_dp_power);
    gpiod_direction_output_raw(uVar21,1);
    if (iVar4 != 0) {
      devm_kfree(param_1 + 0x10,plVar12);
    }
  }
LAB_ffffff8008791060:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar4;
}


