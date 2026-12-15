/* dsi_display_dev_probe @ 0xffffff8008790ed0/*dsi_display_dev_probe*/ body ffffff8008790ed0-ffffff8008792603 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int dsi_display_dev_probe(long param_1)

{
  long *plVar1;
  bool bVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  undefined4 uVar9;
  uint uVar10;
  uint uVar11;
  char *pcVar12;
  long *plVar13;
  long lVar14;
  long lVar15;
  long lVar16;
  char *pcVar17;
  void *desc;
  undefined8 uVar18;
  long *plVar19;
  ulong uVar20;
  long lVar21;
  ulong *puVar22;
  ulong uVar23;
  undefined8 uVar24;
  int iVar25;
  undefined8 uStack_78;
  char *pcStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  if ((param_1 == 0) || (*(long *)(param_1 + 0x288) == 0)) {
    uVar6 = printk((char *)0xffffff8009995754/*<KERN_3>"msm-dsi-display:[%s] pdev not found\n"*/,0xffffff800999577b/*"dsi_display_dev_probe"*/);
    uVar20 = (ulong)uVar6;
    iVar3 = -0x13;
    goto LAB_ffffff8008791060;
  }
  pcVar12 = (char *)of_get_property(*(long *)(param_1 + 0x288),0xffffff80099576c1/*"label"*/,0);
  pcVar17 = (char *)0xffffff8009995791/*"primary"*/;
  if (pcVar12 != (char *)0x0) {
    pcVar17 = pcVar12;
  }
  iVar3 = strcmp(pcVar17,(char *)0xffffff8009995791/*"primary"*/);
  uVar20 = (ulong)(iVar3 != 0);
  plVar13 = (long *)devm_kmalloc(param_1 + 0x10,0xad0,0x14080c0);
  if (plVar13 == (long *)0x0) {
    iVar3 = -0xc;
    uVar20 = 0;
    goto LAB_ffffff8008791060;
  }
  uVar24 = *(undefined8 *)(param_1 + 0x288);
  iVar4 = of_count_phandle_with_args(uVar24,0xffffff8009995726/*"qcom,dsi-display-list"*/,0);
  if (iVar4 < 1) {
    pcVar12 = (char *)0x0;
    lVar14 = 0;
  }
  else {
    iVar25 = 0;
    do {
      lVar14 = of_parse_phandle(uVar24,0xffffff8009995726/*"qcom,dsi-display-list"*/,iVar25);
      pcVar12 = (char *)of_get_property(lVar14,0xffffff80099576c1/*"label"*/,0);
      if (pcVar12 == (char *)0x0) {
        printk((char *)0xffffff8009995799/*<KERN_3>"msm-dsi-display:[%s] display name not defined\n"*/,0xffffff800999577b/*"dsi_display_dev_probe"*/);
      }
      else if (*(char *)(uVar20 * 0x228 + -0x7ff5f29a58) == '\0') {
        lVar21 = of_find_property(lVar14,0xffffff800999573c/*"qcom,dsi-display-active"*/,0);
        if (lVar21 != 0) goto LAB_ffffff80087910c0;
      }
      else {
        iVar5 = strcmp(&boot_displays + uVar20 * 0x228,pcVar12);
        if (iVar5 == 0) goto LAB_ffffff80087910c0;
      }
      iVar25 = iVar25 + 1;
    } while (iVar25 != iVar4);
    lVar14 = 0;
  }
LAB_ffffff80087910c0:
  uVar24 = *(undefined8 *)(param_1 + 0x288);
  plVar13[6] = (long)pcVar17;
  plVar13[0x21] = lVar14;
  pcVar17 = &dsi_display_secondary;
  if (iVar3 == 0) {
    pcVar17 = &dsi_display_primary;
  }
  plVar13[4] = (long)pcVar12;
  *plVar13 = param_1;
  *(undefined8 *)(uVar20 * 0x228 + -0x7ff5f29a50) = uVar24;
  *(long **)(uVar20 * 0x228 + -0x7ff5f29a40) = plVar13;
  plVar13[0x158] = (long)(&boot_displays + uVar20 * 0x228);
  uStack_78 = 0xffffffffffffffff;
  pcStack_70 = (char *)0xffffffffffffffff;
  uVar20 = strlen(pcVar17);
  lVar14 = strnstr(pcVar17,0xffffff8009996fe8/*":swte"*/,uVar20);
  if (lVar14 != 0) {
    *(undefined1 *)((long)plVar13 + 0x49) = 1;
  }
  uVar20 = strlen(pcVar17);
  lVar14 = strnstr(pcVar17,0xffffff8009996fee/*":config"*/,uVar20);
  if (lVar14 != 0) {
    uVar20 = strlen((char *)0xffffff8009996fee/*":config"*/);
    iVar3 = kstrtoll(lVar14 + uVar20,10,&pcStack_70);
    if (iVar3 == 0) {
      uVar20 = strlen(pcVar17);
      lVar14 = strnstr(pcVar17,0xffffff8009997030/*":timing"*/,uVar20);
      if (lVar14 != 0) {
        uVar20 = strlen((char *)0xffffff8009997030/*":timing"*/);
        iVar3 = kstrtoll(lVar14 + uVar20,10,&uStack_78);
        if (iVar3 != 0) {
          printk((char *)0xffffff8009997038/*<KERN_3>"msm-dsi-display:[%s] invalid timing index override: %s. resetting both timing and config\n"*/,0xffffff8009996fc5/*"dsi_display_parse_cmdline_topology"*/,pcVar17);
          pcStack_70 = (char *)0xffffffffffffffff;
        }
      }
    }
    else {
      printk((char *)0xffffff8009996ff6/*<KERN_3>"msm-dsi-display:[%s] invalid config index override: %s\n"*/,0xffffff8009996fc5/*"dsi_display_parse_cmdline_topology"*/,pcVar17);
    }
  }
  *(long **)(param_1 + 0xa8) = plVar13;
  *(int *)(plVar13 + 0x134) = (int)pcStack_70;
  *(int *)((long)plVar13 + 0x9a4) = (int)uStack_78;
  iVar3 = sysfs_create_file_ns((void *)(param_1 + 0x20),&dev_attr_panel_status,(void *)0x0);
  if (iVar3 < 0) {
    kobject_del((void *)(param_1 + 0x20));
  }
  plVar1 = plVar13 + 10;
  lVar14 = *plVar13;
  __mutex_init(plVar1,0xffffff80099970a1/*"&display->display_lock"*/,&dsi_display_init___key);
  if (plVar13[0x21] == 0) goto LAB_ffffff8008792388;
  mutex_lock(plVar1);
  lVar15 = of_get_property(plVar13[0x21],0xffffff800997423a/*"qcom,display-type"*/,0);
  lVar21 = -0x7ff664ffc4;
  if (lVar15 != 0) {
    lVar21 = lVar15;
  }
  plVar13[0x157] = 0;
  plVar13[5] = lVar21;
  uVar6 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  uVar7 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971d4/*"ScreenWidth"*/);
  uVar8 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971e0/*"ScreenHeight"*/);
  lVar21 = plVar13[0x21];
  uVar24 = *(undefined8 *)(*plVar13 + 0x288);
  printk((char *)0xffffff80099971ed/*<KERN_3>"msm-dsi-display:[%s] %s panel_chip_type : %d PanelType : %d W : %d H : %d\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/,(ulong)_panel_chip_type,
         (ulong)uVar6,(ulong)uVar7,(ulong)uVar8);
  if ((uVar8 != 0 || uVar7 != 0) || _panel_chip_type != 0) {
    if (plVar13[0x156] != 0) goto LAB_ffffff80087912c8;
LAB_ffffff8008791448:
    uVar10 = of_property_count_elems_of_size(plVar13[0x21],0xffffff800999724f/*"qcom,dsi-ctrl-num"*/,4);
    *(uint *)(plVar13 + 0x13) = uVar10;
    if (plVar13[0x156] != 0) {
      uVar11 = 0xffffffed;
      if (uVar10 == 0) goto LAB_ffffff80087914b0;
LAB_ffffff800879149c:
      if (uVar11 != uVar10) {
        pcVar17 = (char *)0xffffff800999728c/*<KERN_3>"msm-dsi-display:[%s] different ctrl and phy counts\n"*/;
        goto LAB_ffffff800879198c;
      }
      goto LAB_ffffff80087912d0;
    }
    uVar11 = of_property_count_elems_of_size(plVar13[0x21],0xffffff800999724f/*"qcom,dsi-ctrl-num"*/,4);
    if ((uVar11 != 0) && (uVar10 = *(uint *)(plVar13 + 0x13), uVar10 != 0))
    goto LAB_ffffff800879149c;
LAB_ffffff80087914b0:
    pcVar17 = (char *)0xffffff8009997261/*<KERN_3>"msm-dsi-display:[%s] no ctrl/phys found\n"*/;
    goto LAB_ffffff800879198c;
  }
  uVar7 = 0x780;
  uVar8 = 0x438;
  _panel_chip_type = 0;
  if (plVar13[0x156] == 0) goto LAB_ffffff8008791448;
LAB_ffffff80087912c8:
  uVar10 = 0xffffffed;
  *(undefined4 *)(plVar13 + 0x13) = 0xffffffed;
LAB_ffffff80087912d0:
  lVar15 = 0;
  plVar19 = plVar13 + 0x18;
  do {
    uVar9 = dsi_display_get_phandle_index(plVar13,0xffffff800999724f/*"qcom,dsi-ctrl-num"*/,uVar10,lVar15);
    lVar16 = of_parse_phandle(uVar24,0xffffff80099972c2/*"qcom,dsi-ctrl"*/,uVar9);
    plVar19[-3] = lVar16;
    uVar9 = dsi_display_get_phandle_index(plVar13,0xffffff80099972d0/*"qcom,dsi-phy-num"*/,(int)plVar13[0x13],lVar15);
    lVar16 = of_parse_phandle(uVar24,0xffffff80099972e1/*"qcom,dsi-phy"*/,uVar9);
    *plVar19 = lVar16;
    if (lVar15 != 0) break;
    uVar10 = *(uint *)(plVar13 + 0x13);
    lVar15 = 1;
    plVar19 = plVar19 + 6;
  } while (1 < uVar10);
  switch(_panel_chip_type) {
  case 0:
    if ((uVar8 != 0x4b0) || (uVar7 != 0x780)) {
      uVar18 = 0xffffff8009997373/*"qcom,dsi-panel"*/;
      goto code_r0xffffff8008791678/*dsi_display_dev_probe+0x7a8*/;
    }
    if (uVar6 == 0xd) {
      uVar18 = 0xffffff8009997306/*"lt8911exb_NV2,1920x1200"*/;
    }
    else {
      if (uVar6 != 0xc) {
        lVar21 = of_parse_phandle(lVar21,0xffffff800999731e/*"lt8911exb,1920x1200"*/,0);
        plVar13[0x22] = lVar21;
        printk((char *)0xffffff8009997332/*<KERN_3>"msm-dsi-display:[%s] Panel device present lt8911exb,1920x1200\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/);
        goto code_r0xffffff80087918f4/*dsi_display_dev_probe+0xa24*/;
      }
      uVar18 = 0xffffff80099972ee/*"lt8911exb_NV1,1920x1200"*/;
    }
LAB_ffffff80087915f0:
    lVar21 = of_parse_phandle(lVar21,uVar18,0);
    goto LAB_ffffff80087918f0;
  case 1:
    switch(uVar6) {
    case 1:
      uVar18 = 0xffffff80099973c5/*"tc358775_sanxing,1024x768"*/;
      break;
    case 2:
      uVar18 = 0xffffff80099973df/*"tc358775_dual_lvds,1920x1080"*/;
      break;
    case 3:
      uVar18 = 0xffffff80099973fc/*"tc358775_dual_lvds,1200x1600"*/;
      break;
    case 4:
      uVar18 = 0xffffff8009997419/*"tc358775_boe,1024x768"*/;
      break;
    default:
      if ((uVar8 == 800) && (uVar7 == 0x500)) {
        uVar18 = 0xffffff8009997446/*"qunchuang,1280x800"*/;
      }
      else if ((uVar8 == 0x2d0) && (uVar7 == 0x780)) {
        uVar18 = 0xffffff8009997459/*"linglutong,1920x720"*/;
      }
      else if (uVar6 == 0x12) {
        uVar18 = 0xffffff800999746d/*"tc358775_cusp,1024x768"*/;
      }
      else if ((uVar8 == 0x41a) && (uVar7 == 0x578)) {
        uVar18 = 0xffffff8009997484/*"kw_tc358775,1400x1050"*/;
      }
      else {
        uVar18 = 0xffffff800999749a/*"tc358775,1024x768"*/;
      }
      lVar21 = of_parse_phandle(lVar21,uVar18,0);
      plVar13[0x22] = lVar21;
      goto code_r0xffffff80087918f4/*dsi_display_dev_probe+0xa24*/;
    case 6:
      uVar18 = 0xffffff800999742f/*"chwy_tc358775,1280x800"*/;
    }
code_r0xffffff8008791678/*dsi_display_dev_probe+0x7a8*/:
    lVar21 = of_parse_phandle(lVar21,uVar18,0);
    goto LAB_ffffff80087918f0;
  default:
    if ((_panel_chip_type | 1) == 7) {
      if (uVar6 == 1) {
        uVar18 = 0xffffff80099974ac/*"gm8775_sanxing,1024x768"*/;
      }
      else if ((uVar8 == 0x1e0) && (uVar7 == 0x500)) {
        uVar18 = 0xffffff80099974c4/*"gm8775,1280x480"*/;
      }
      else {
        if (uVar6 != 5) {
          if (_panel_chip_type == 7) {
            uVar18 = 0xffffff80099974ee/*"chwy_gm8775,1024x768"*/;
          }
          else {
            uVar18 = 0xffffff80099974f3/*"gm8775,1024x768"*/;
          }
          goto LAB_ffffff80087915f0;
        }
        uVar18 = 0xffffff80099974d4/*"gm8775_dual_lvds,1920x720"*/;
      }
      goto LAB_ffffff80087918e0;
    }
    switch(_panel_chip_type) {
    case 2:
      if ((uVar8 == 800) && (uVar7 == 0x500)) {
        uVar18 = 0xffffff8009997503/*"icn6202,1280x800"*/;
        break;
      }
      if ((uVar8 == 0x1e0) && (uVar7 == 0x500)) {
        uVar18 = 0xffffff8009997514/*"icn6202,1280x480"*/;
        break;
      }
      if ((uVar8 == 600) && (uVar7 == 0x400)) {
        if (uVar6 == 0xf) {
          uVar18 = 0xffffff8009997525/*"icn6202_cheku,1024x600"*/;
        }
        else {
          printk((char *)0xffffff800999753c/*<KERN_3>"msm-dsi-display:[%s] Panel device present icn6202,1024x600\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/);
          uVar18 = 0xffffff800999757a/*"icn6202,1024x600"*/;
        }
      }
      else if ((uVar8 == 0x2d0) && (uVar7 == 0x500)) {
        if (uVar6 == 0x10) {
          uVar18 = 0xffffff80099975e0/*"icn6202_zm_CLAA080WK07,1280x720"*/;
        }
        else if (uVar6 == 7) {
          printk((char *)0xffffff800999758b/*<KERN_3>"msm-dsi-display:[%s] Panel device present icn6202_zm,1280x720\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/);
          uVar18 = 0xffffff80099975cc/*"icn6202_zm,1280x720"*/;
        }
        else {
          printk((char *)0xffffff8009997600/*<KERN_3>"msm-dsi-display:[%s] Panel device present icn6202,1280x720\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/);
          uVar18 = 0xffffff800999763e/*"icn6202,1280x720"*/;
        }
      }
      else if (uVar6 == 0x11) {
        uVar18 = 0xffffff8009997668/*"icn6202_zhenyun,1024x768"*/;
      }
      else if (uVar6 == 1) {
        uVar18 = 0xffffff800999764f/*"icn6202_sanxing,1024x768"*/;
      }
      else {
        uVar18 = 0xffffff8009997681/*"icn6202,1024x768"*/;
      }
      lVar21 = of_parse_phandle(lVar21,uVar18,0);
      goto code_r0xffffff8008791578/*dsi_display_dev_probe+0x6a8*/;
    default:
      if ((uVar8 == 800) && (uVar7 == 0x500)) {
        uVar18 = 0xffffff8009997446/*"qunchuang,1280x800"*/;
      }
      else if (uVar6 == 1) {
        uVar18 = 0xffffff8009997657/*"sanxing,1024x768"*/;
      }
      else {
        uVar18 = 0xffffff800999749a/*"tc358775,1024x768"*/;
      }
      break;
    case 9:
      uVar18 = 0xffffff8009997730/*"boe_dual_lvds,1920x720"*/;
      break;
    case 10:
      uVar18 = 0xffffff8009997759/*"sanoz,720x1280"*/;
      break;
    case 0xb:
      uVar18 = 0xffffff8009997768/*"yuntang_ic8394,768x1024"*/;
      break;
    case 0xc:
      uVar18 = 0xffffff8009997780/*"yuntang_jd9366ab,768x1024"*/;
      break;
    case 0xd:
      uVar18 = 0xffffff800999779a/*"yuntang_8201IC,1200x1920"*/;
      break;
    case 0xe:
      uVar18 = 0xffffff80099977b3/*"icHC83102E_chwy,720x1920"*/;
      break;
    case 0xf:
      uVar18 = 0xffffff80099977cc/*"icJD9365DA_SATOZ,800x1280"*/;
      break;
    case 0x10:
      uVar18 = 0xffffff80099977e6/*"mipi_SATOZ,1024x600"*/;
      break;
    case 0x11:
      uVar18 = 0xffffff80099977fa/*"mipi_SATOZ_icFL7705,720x1280"*/;
      break;
    case 0x12:
      uVar18 = 0xffffff8009997817/*"LCNL9707AC_mipi,720x1600"*/;
      break;
    case 0x13:
      uVar18 = 0xffffff8009997830/*"gm8775_cheku_dual_lvds,1920x720"*/;
      break;
    case 0x14:
      printk((char *)0xffffff8009997850/*<KERN_3>"msm-dsi-display:[%s] Panel device present gm8775_cheku_iov1_lvds,1920x720\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/);
      uVar18 = 0xffffff800999789d/*"gm8775_cheku_iov1_lvds,1920x720"*/;
      break;
    case 0x15:
      uVar18 = 0xffffff80099978bd/*"mipi_1024x600_gb,1024x600"*/;
      break;
    case 0x16:
      uVar18 = 0xffffff80099978d7/*"gm8775_cheku_dual_lvds,1920x860"*/;
      break;
    case 0x17:
      uVar18 = 0xffffff80099978f7/*"lt9211_1440x1920,1440x1920"*/;
      break;
    case 0x27:
      switch(uVar6) {
      case 0x2d:
        uVar18 = 0xffffff80099976ac/*"lt8912b_hdmi,1920x1080"*/;
        break;
      case 0x2e:
        uVar18 = 0xffffff80099976c3/*"lt8912b_hdmi,1920x720"*/;
        break;
      case 0x2f:
        uVar18 = 0xffffff80099976d9/*"lt8912b_hdmi,1280x768"*/;
        break;
      case 0x30:
        uVar18 = 0xffffff80099976ef/*"lt8912b_hdmi,1280x720"*/;
        break;
      case 0x31:
        uVar18 = 0xffffff8009997705/*"lt8912b_hdmi,1280x480"*/;
        break;
      case 0x32:
        uVar18 = 0xffffff800999771b/*"lt8912b_hdmi,800x480"*/;
        break;
      case 0x33:
        GetLt8912bTiming();
        uVar18 = 0xffffff8009997692/*"lt8912b_hdmi,widthxheight"*/;
        break;
      default:
        goto code_r0xffffff80087918f4/*dsi_display_dev_probe+0xa24*/;
      }
      goto LAB_ffffff80087915f0;
    case 0x56:
      uVar18 = 0xffffff8009997912/*"lt9711_wyd,2160x1440"*/;
      break;
    case 100:
    case 0x65:
    case 0x66:
      uVar18 = 0xffffff8009997373/*"qcom,dsi-panel"*/;
      break;
    case 0x67:
      uVar18 = 0xffffff8009997747/*"xny_boe,1280x1920"*/;
    }
LAB_ffffff80087918e0:
    lVar21 = of_parse_phandle(lVar21,uVar18,0);
LAB_ffffff80087918f0:
    plVar13[0x22] = lVar21;
    goto code_r0xffffff80087918f4/*dsi_display_dev_probe+0xa24*/;
  case 3:
    uVar18 = 0xffffff8009997382/*"jmy,768x1024"*/;
    break;
  case 4:
    uVar18 = 0xffffff800999738f/*"yuntang,768x1024"*/;
    break;
  case 5:
    uVar18 = 0xffffff80099973b1/*"youchuang,1200x1600"*/;
    break;
  case 8:
    uVar18 = 0xffffff80099973a0/*"yuntang,720x1600"*/;
  }
  lVar21 = of_parse_phandle(lVar21,uVar18,0);
code_r0xffffff8008791578/*dsi_display_dev_probe+0x6a8*/:
  plVar13[0x22] = lVar21;
code_r0xffffff80087918f4/*dsi_display_dev_probe+0xa24*/:
  if (plVar13[0x22] == 0) {
    pcVar17 = (char *)0xffffff8009997927/*<KERN_3>"msm-dsi-display:[%s] No Panel device present\n"*/;
LAB_ffffff800879198c:
    printk(pcVar17,0xffffff800999723a/*"dsi_display_parse_dt"*/);
    lVar14 = plVar13[4];
    pcVar17 = (char *)0xffffff8009997145/*<KERN_3>"msm-dsi-display:[%s] [%s] failed to parse dt, rc=%d\n"*/;
    uVar20 = 0xffffffed;
LAB_ffffff8008792348:
    printk(pcVar17,0xffffff800999712f/*"_dsi_display_dev_init"*/,lVar14,uVar20 & 0xffffffff);
    mutex_unlock(plVar1);
    pcVar17 = (char *)0xffffff80099970b8/*<KERN_3>"msm-dsi-display:[%s] device init failed, rc=%d\n"*/;
    uVar20 = uVar20 & 0xffffffff;
LAB_ffffff80087923b4:
    printk(pcVar17,0xffffff80099970ea/*"dsi_display_init"*/,uVar20);
  }
  else {
    lVar21 = *plVar13;
    pcStack_70 = (char *)((ulong)pcStack_70 & 0xffffffff00000000);
    if (lVar21 == 0) {
      printk((char *)0xffffff800999798a/*<KERN_3>"msm-dsi-display:[%s] Inavlid platform device\n"*/,0xffffff80099979ba/*"dsi_display_parse_te_data"*/);
    }
    else {
      iVar3 = of_get_named_gpio_flags
                        (*(void **)(lVar21 + 0x288),(char *)0xffffff80099979d4/*"qcom,platform-te-gpio"*/,0,(void *)0x0);
      *(int *)(plVar13 + 0xe) = iVar3;
      _dp_power = of_get_named_gpio_flags
                            (*(void **)(lVar21 + 0x288),(char *)0xffffff80099979ea/*"qcom,dp-power-pmic-gpio"*/,0,(void *)0x0);
      if (0x4ff < _dp_power) {
        printk((char *)0xffffff8009997a02/*"Invalid GPIO, dp_power:%d"*/,(ulong)_dp_power);
      }
      if (((plVar13[0x156] != 0) ||
          (iVar3 = of_property_read_variable_u32_array
                             (*(undefined8 *)(lVar21 + 0x288),0xffffff8009997a1c/*"qcom,panel-te-source"*/,&pcStack_70,1,0),
          iVar3 < 0)) || (uVar7 = (uint)pcStack_70, 2 < (uint)pcStack_70)) {
        printk((char *)0xffffff8009997a31/*<KERN_3>"msm-dsi-display:[%s] invalid vsync source selection\n"*/,0xffffff80099979ba/*"dsi_display_parse_te_data"*/);
        pcStack_70 = (char *)((ulong)pcStack_70 & 0xffffffff00000000);
        uVar7 = 0;
      }
      *(uint *)(plVar13 + 0x159) = uVar7;
    }
    lVar21 = of_graph_get_remote_node(uVar24,0,0);
    plVar13[0x25] = lVar21;
    if (lVar21 != 0) {
      lVar21 = of_graph_get_remote_node(uVar24,0,1);
      plVar13[0x33] = lVar21;
      if (lVar21 != 0) {
        lVar21 = of_graph_get_remote_node(uVar24,0,2);
        plVar13[0x41] = lVar21;
        if (lVar21 != 0) {
          lVar21 = of_graph_get_remote_node(uVar24,0,3);
          plVar13[0x4f] = lVar21;
          if (lVar21 != 0) {
            lVar21 = of_graph_get_remote_node(uVar24,0,4);
            plVar13[0x5d] = lVar21;
            if (lVar21 != 0) {
              lVar21 = of_graph_get_remote_node(uVar24,0,5);
              plVar13[0x6b] = lVar21;
              if (lVar21 != 0) {
                lVar21 = of_graph_get_remote_node(uVar24,0,6);
                plVar13[0x79] = lVar21;
                if (lVar21 != 0) {
                  lVar21 = of_graph_get_remote_node(uVar24,0,7);
                  plVar13[0x87] = lVar21;
                  if (lVar21 != 0) {
                    lVar21 = of_graph_get_remote_node(uVar24,0,8);
                    plVar13[0x95] = lVar21;
                    if (lVar21 != 0) {
                      lVar21 = of_graph_get_remote_node(uVar24,0,9);
                      plVar13[0xa3] = lVar21;
                      if (lVar21 != 0) {
                        lVar21 = of_graph_get_remote_node(uVar24,0,10);
                        plVar13[0xb1] = lVar21;
                        if (lVar21 != 0) {
                          lVar21 = of_graph_get_remote_node(uVar24,0,0xb);
                          plVar13[0xbf] = lVar21;
                          if (lVar21 != 0) {
                            lVar21 = of_graph_get_remote_node(uVar24,0,0xc);
                            plVar13[0xcd] = lVar21;
                            if (lVar21 != 0) {
                              lVar21 = of_graph_get_remote_node(uVar24,0,0xd);
                              plVar13[0xdb] = lVar21;
                              if (lVar21 != 0) {
                                lVar21 = of_graph_get_remote_node(uVar24,0,0xe);
                                plVar13[0xe9] = lVar21;
                                if (lVar21 != 0) {
                                  lVar21 = of_graph_get_remote_node(uVar24,0,0xf);
                                  plVar13[0xf7] = lVar21;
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
    printk((char *)0xffffff8009997957/*<KERN_3>"msm-dsi-display:[%s] %s panel_type : %d Success\n"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/,0xffffff800999723a/*"dsi_display_parse_dt"*/,(ulong)uVar6);
    if ((int)plVar13[0x13] == 0) {
      iVar3 = 0;
    }
    else {
      iVar4 = 0;
      puVar22 = (ulong *)(plVar13 + 0x14);
      do {
        uVar20 = dsi_ctrl_get(puVar22[1]);
        *puVar22 = uVar20;
        if ((uVar20 == 0) || (0xfffffffffffff000 < uVar20)) {
          printk((char *)0xffffff8009997a68/*<KERN_3>"msm-dsi-display:[%s] failed to get dsi controller, rc=%d\n"*/,0xffffff8009997aa4/*"dsi_display_res_init"*/,uVar20 & 0xffffffff);
          *puVar22 = 0;
          goto LAB_ffffff80087922fc;
        }
        uVar20 = dsi_phy_get(puVar22[4]);
        puVar22[3] = uVar20;
        if ((uVar20 == 0) || (0xfffffffffffff000 < uVar20)) {
          printk((char *)0xffffff8009997ab9/*<KERN_3>"msm-dsi-display:[%s] failed to get phy controller, rc=%d\n"*/,0xffffff8009997aa4/*"dsi_display_res_init"*/,uVar20 & 0xffffffff);
          dsi_ctrl_put(*puVar22);
          puVar22[3] = 0;
          goto LAB_ffffff80087922fc;
        }
        iVar3 = iVar4 + 1;
        if (iVar4 != 0) break;
        puVar22 = puVar22 + 6;
        iVar4 = 1;
      } while (1 < *(uint *)(plVar13 + 0x13));
    }
    iVar4 = iVar3;
    uVar20 = dsi_panel_get(*plVar13 + 0x10,plVar13[0x22],plVar13[0x23],plVar13[6],
                           (int)plVar13[0x134]);
    plVar13[0x20] = uVar20;
    if ((uVar20 == 0) || (0xfffffffffffff000 < uVar20)) {
      printk((char *)0xffffff8009997af5/*<KERN_3>"msm-dsi-display:[%s] failed to get panel, rc=%d\n"*/,0xffffff8009997aa4/*"dsi_display_res_init"*/,uVar20 & 0xffffffff);
      plVar13[0x20] = 0;
LAB_ffffff80087922fc:
      uVar6 = iVar4 - 1;
      if (-1 < (int)uVar6) {
        lVar21 = (ulong)uVar6 + 1;
        plVar19 = plVar13 + (ulong)uVar6 * 6 + 0x17;
        do {
          dsi_ctrl_put(plVar19[-3]);
          dsi_phy_put(*plVar19);
          lVar21 = lVar21 + -1;
          plVar19 = plVar19 + -6;
        } while (0 < lVar21);
      }
      if ((int)uVar20 != 0) {
        lVar14 = plVar13[4];
        pcVar17 = (char *)0xffffff800999717c/*<KERN_3>"msm-dsi-display:[%s] [%s] failed to initialize resources, rc=%d\n"*/;
        goto LAB_ffffff8008792348;
      }
    }
    else {
      if ((int)plVar13[0x13] == 0) {
        uVar23 = 0;
      }
      else {
        bVar2 = false;
        plVar19 = plVar13 + 0x17;
        uVar23 = 1;
        while( true ) {
          lVar21 = *plVar19;
          *(undefined1 *)(lVar21 + 0x291) = *(undefined1 *)(uVar20 + 0x3dc);
          *(undefined4 *)(lVar21 + 0x294) = *(undefined4 *)(plVar13[0x20] + 0x3e0);
          if ((bVar2) || (*(uint *)(plVar13 + 0x13) <= uVar23)) break;
          uVar20 = plVar13[0x20];
          bVar2 = true;
          uVar23 = uVar23 + 1;
          plVar19 = plVar19 + 6;
        }
      }
      iVar4 = (int)uVar23;
      uVar6 = of_property_read_variable_u8_array
                        (*(undefined8 *)(*plVar13 + 0x288),0xffffff8009997b7d/*"qcom,lane-map-v2"*/,&pcStack_70,4,0);
      uVar6 = uVar6 & (int)uVar6 >> 0x1f;
      if (uVar6 == 0x16) {
        pcVar17 = (char *)of_get_property(*(undefined8 *)(*plVar13 + 0x288),0xffffff8009997b8e/*"qcom,lane-map"*/,0);
        if (pcVar17 == (char *)0x0) goto LAB_ffffff8008791e18;
        iVar3 = strcmp(pcVar17,(char *)0xffffff8009997b9c/*"lane_map_3012"*/);
        if (iVar3 == 0) {
          lVar21 = 0x108040200000001;
        }
        else {
          iVar3 = strcmp(pcVar17,(char *)0xffffff8009997baa/*"lane_map_2301"*/);
          if (iVar3 == 0) {
            lVar21 = 0x201080400000002;
          }
          else {
            iVar3 = strcmp(pcVar17,(char *)0xffffff8009997bb8/*"lane_map_1230"*/);
            if (iVar3 == 0) {
              lVar21 = 0x402010800000003;
            }
            else {
              iVar3 = strcmp(pcVar17,(char *)0xffffff8009997bc6/*"lane_map_0321"*/);
              if (iVar3 == 0) {
                lVar21 = 0x204080100000004;
              }
              else {
                iVar3 = strcmp(pcVar17,(char *)0xffffff8009997bd4/*"lane_map_1032"*/);
                if (iVar3 == 0) {
                  lVar21 = 0x408010200000005;
                }
                else {
                  iVar3 = strcmp(pcVar17,(char *)0xffffff8009997be2/*"lane_map_2103"*/);
                  if (iVar3 == 0) {
                    lVar21 = 0x801020400000006;
                  }
                  else {
                    iVar3 = strcmp(pcVar17,(char *)0xffffff8009997bf0/*"lane_map_3210"*/);
                    if (iVar3 != 0) {
                      printk((char *)0xffffff8009997bfe/*<KERN_4>"msm-dsi-display:[%s] %s: invalid lane map %s specified. defaulting to lane_map0123\n"*/,0xffffff8009997b62/*"dsi_display_parse_lane_map"*/,0xffffff8009997b62/*"dsi_display_parse_lane_map"*/,
                             pcVar17);
                      goto LAB_ffffff8008791e18;
                    }
                    lVar21 = 0x102040800000007;
                  }
                }
              }
            }
          }
        }
LAB_ffffff8008791e20:
        plVar13[0x133] = lVar21;
      }
      else {
        if (uVar6 != 0) {
LAB_ffffff8008791e18:
          lVar21 = 0x804020100000000;
          goto LAB_ffffff8008791e20;
        }
        *(char *)((long)plVar13 + 0x99c) = (char)(1L << ((ulong)pcStack_70 & 0x3f));
        *(char *)((long)plVar13 + 0x99d) = (char)(1L << ((ulong)pcStack_70 >> 8 & 0x3f));
        *(char *)((long)plVar13 + 0x99e) = (char)(1L << ((ulong)pcStack_70 >> 0x10 & 0x3f));
        *(char *)((long)plVar13 + 0x99f) = (char)(1L << ((ulong)pcStack_70 >> 0x18 & 0x3f));
      }
      lVar21 = plVar13[0x20];
      if (plVar13[0x156] == 0) {
        iVar3 = of_property_read_string_helper(plVar13[0x21],0xffffff8009997d11/*"qcom,dsi-select-clocks"*/,0,0,0);
      }
      else {
        iVar3 = -0x13;
      }
      uVar20 = devm_clk_get(*plVar13 + 0x10,0xffffff8009941a44/*"xo_clk"*/);
      if ((uVar20 != 0) && (uVar20 < 0xfffffffffffff001)) {
        plVar13[0x113] = uVar20;
        plVar13[0x112] = uVar20;
      }
      if (0 < iVar3) {
        iVar25 = 0;
        do {
          if (plVar13[0x156] == 0) {
            of_property_read_string_helper(plVar13[0x21],0xffffff8009997d11/*"qcom,dsi-select-clocks"*/,&pcStack_70,1,iVar25);
          }
          uVar20 = devm_clk_get(*plVar13 + 0x10,pcStack_70);
          if ((uVar20 == 0) || (0xfffffffffffff000 < uVar20)) {
            printk((char *)0xffffff8009997cc9/*<KERN_3>"msm-dsi-display:[%s] failed to get %s, rc=%d\n"*/,0xffffff8009997cf9/*"dsi_display_clocks_init"*/,pcStack_70,uVar20 & 0xffffffff);
            pcVar17 = pcStack_70;
            uVar23 = strlen(pcStack_70);
            lVar15 = strnstr(pcVar17,0xffffff8009997c67/*"mux_byte"*/,uVar23);
            pcVar17 = pcStack_70;
            if (lVar15 == 0) {
              uVar23 = strlen(pcStack_70);
              lVar15 = strnstr(pcVar17,0xffffff8009997c70/*"mux_pixel"*/,uVar23);
              pcVar17 = pcStack_70;
              if (lVar15 == 0) {
                uVar23 = strlen(pcStack_70);
                lVar15 = strnstr(pcVar17,0xffffff8009997c7a/*"cphy_byte"*/,uVar23);
                pcVar17 = pcStack_70;
                if (lVar15 == 0) {
                  uVar23 = strlen(pcStack_70);
                  lVar15 = strnstr(pcVar17,0xffffff8009997c84/*"cphy_pixel"*/,uVar23);
                  pcVar17 = pcStack_70;
                  if (lVar15 == 0) {
                    if ((*(char *)(lVar21 + 0x440) != '\0') &&
                       (*(int *)(plVar13[0x20] + 0x414) == 0)) {
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997c54/*"src_byte"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 != 0) {
                        plVar13[0x108] = 0;
                      }
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997c5d/*"src_pixel"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 != 0) {
                        plVar13[0x109] = 0;
                      }
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997c8f/*"shadow_byte"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 != 0) {
                        plVar13[0x10e] = 0;
                      }
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997c9b/*"shadow_pixel"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 != 0) {
                        plVar13[0x10f] = 0;
                      }
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997ca8/*"shadow_cphybyte"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 != 0) {
                        plVar13[0x110] = 0;
                      }
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997cb8/*"shadow_cphypixel"*/,uVar23);
                      if (lVar15 != 0) {
                        plVar13[0x111] = 0;
                      }
                      *(undefined1 *)(lVar21 + 0x440) = 0;
                    }
                    goto LAB_ffffff80087920c8;
                  }
                  plVar13[0x10d] = 0;
                }
                else {
                  plVar13[0x10c] = 0;
                }
              }
              else {
                plVar13[0x10b] = 0;
              }
            }
            else {
              plVar13[0x10a] = 0;
            }
            dsi_display_clocks_deinit(plVar13);
            if ((int)uVar20 != 0) {
              printk((char *)0xffffff8009997b28/*<KERN_3>"msm-dsi-display:[%s] Failed to parse clock data, rc=%d\n"*/,0xffffff8009997aa4/*"dsi_display_res_init"*/,uVar20 & 0xffffffff);
              goto LAB_ffffff80087922fc;
            }
            break;
          }
LAB_ffffff80087920c8:
          pcVar17 = pcStack_70;
          uVar23 = strlen(pcStack_70);
          lVar15 = strnstr(pcVar17,0xffffff8009997c54/*"src_byte"*/,uVar23);
          pcVar17 = pcStack_70;
          if (lVar15 == 0) {
            uVar23 = strlen(pcStack_70);
            lVar15 = strnstr(pcVar17,0xffffff8009997c5d/*"src_pixel"*/,uVar23);
            pcVar17 = pcStack_70;
            if (lVar15 == 0) {
              uVar23 = strlen(pcStack_70);
              lVar15 = strnstr(pcVar17,0xffffff8009997c7a/*"cphy_byte"*/,uVar23);
              pcVar17 = pcStack_70;
              if (lVar15 == 0) {
                uVar23 = strlen(pcStack_70);
                lVar15 = strnstr(pcVar17,0xffffff8009997c84/*"cphy_pixel"*/,uVar23);
                pcVar17 = pcStack_70;
                if (lVar15 == 0) {
                  uVar23 = strlen(pcStack_70);
                  lVar15 = strnstr(pcVar17,0xffffff8009997c67/*"mux_byte"*/,uVar23);
                  pcVar17 = pcStack_70;
                  if (lVar15 == 0) {
                    uVar23 = strlen(pcStack_70);
                    lVar15 = strnstr(pcVar17,0xffffff8009997c70/*"mux_pixel"*/,uVar23);
                    pcVar17 = pcStack_70;
                    if (lVar15 == 0) {
                      uVar23 = strlen(pcStack_70);
                      lVar15 = strnstr(pcVar17,0xffffff8009997c8f/*"shadow_byte"*/,uVar23);
                      pcVar17 = pcStack_70;
                      if (lVar15 == 0) {
                        uVar23 = strlen(pcStack_70);
                        lVar15 = strnstr(pcVar17,0xffffff8009997c9b/*"shadow_pixel"*/,uVar23);
                        pcVar17 = pcStack_70;
                        if (lVar15 == 0) {
                          uVar23 = strlen(pcStack_70);
                          lVar15 = strnstr(pcVar17,0xffffff8009997ca8/*"shadow_cphybyte"*/,uVar23);
                          pcVar17 = pcStack_70;
                          if (lVar15 == 0) {
                            uVar23 = strlen(pcStack_70);
                            lVar15 = strnstr(pcVar17,0xffffff8009997cb8/*"shadow_cphypixel"*/,uVar23);
                            if (lVar15 != 0) {
                              plVar13[0x111] = uVar20;
                            }
                          }
                          else {
                            plVar13[0x110] = uVar20;
                          }
                        }
                        else {
                          plVar13[0x10f] = uVar20;
                        }
                      }
                      else {
                        plVar13[0x10e] = uVar20;
                      }
                    }
                    else {
                      plVar13[0x10b] = uVar20;
                    }
                  }
                  else {
                    plVar13[0x10a] = uVar20;
                  }
                }
                else {
                  plVar13[0x10d] = uVar20;
                }
              }
              else {
                plVar13[0x10c] = uVar20;
              }
            }
            else {
              plVar13[0x109] = uVar20;
            }
          }
          else {
            plVar13[0x108] = uVar20;
          }
          iVar25 = iVar25 + 1;
        } while (iVar25 != iVar3);
      }
    }
    mutex_unlock(plVar1);
LAB_ffffff8008792388:
    uVar6 = component_add(lVar14 + 0x10,&dsi_display_comp_ops);
    if (uVar6 != 0) {
      uVar20 = (ulong)uVar6;
      pcVar17 = (char *)0xffffff80099970fb/*<KERN_3>"msm-dsi-display:[%s] component add failed, rc=%d\n"*/;
      goto LAB_ffffff80087923b4;
    }
  }
  printk((char *)0xffffff80099957ca/*<KERN_3>"msm-dsi-display:[%s] dp_power=%d\n"*/,0xffffff800999577b/*"dsi_display_dev_probe"*/,(ulong)_dp_power);
  iVar3 = gpio_request(_dp_power,0xffffff80099957ee/*"dppower"*/);
  if (iVar3 < 0) {
    printk((char *)0xffffff80099957f6/*<KERN_3>"msm-dsi-display:[%s] dp_power request failed"*/,0xffffff800999577b/*"dsi_display_dev_probe"*/);
    uVar20 = (ulong)_dp_power;
    if (_dp_power < 0x500) {
      uVar20 = gpio_free();
    }
  }
  else {
    printk((char *)0xffffff8009995825/*<KERN_3>"msm-dsi-display:[%s] dp_power request sucess\n"*/,0xffffff800999577b/*"dsi_display_dev_probe"*/);
    gpio_to_desc(_dp_power);
    uVar6 = gpiod_direction_output_raw(desc,1);
    uVar20 = (ulong)uVar6;
    if (iVar3 != 0) {
      uVar20 = devm_kfree(param_1 + 0x10,plVar13);
    }
  }
LAB_ffffff8008791060:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar20);
  }
  return iVar3;
}


