/* fts_input_report_b @ 0xffffff8008a8f500/*fts_input_report_b*/ body ffffff8008a8f500-ffffff8008a8fa7b */

void fts_input_report_b(long param_1,long param_2)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  undefined4 uVar6;
  undefined8 uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  long lVar11;
  long lVar12;
  uint *puVar13;
  uint *puVar14;
  long lVar15;
  uint uVar16;
  bool bVar17;
  uint *puVar18;
  uint *puVar19;
  undefined8 uVar20;
  uint uStack_78;
  uint uStack_74;
  uint uStack_64;
  
  lVar11 = *(long *)(param_1 + 0x28);
  uStack_64 = *(uint *)(param_1 + 0x354);
  uVar20 = *(undefined8 *)(param_1 + 0x18);
  uVar2 = *(uint *)(lVar11 + 0x58);
  uStack_78 = zxw_get_touch_swap();
  uVar4 = zxw_get_touch_mirror();
  if (*(int *)(param_1 + 0x350) < 1) {
    bVar17 = false;
    uStack_74 = 0;
  }
  else {
    bVar17 = false;
    lVar15 = 0;
    uStack_74 = 0;
    do {
      puVar19 = (uint *)(param_2 + lVar15 * 0x18);
      uVar16 = *puVar19;
      puVar14 = puVar19 + 1;
      uVar9 = *puVar14;
      lVar12 = *(long *)(param_1 + 0x28);
      if ((*(char *)(lVar12 + 0x10) != '\0') && (*(uint *)(lVar12 + 0x14) != 0)) {
        uVar8 = 0;
        do {
          iVar5 = *(int *)(lVar12 + (long)(int)uVar8 * 4 + 0x38);
          if ((iVar5 + -10 <= (int)uVar16 && (int)uVar16 <= iVar5 + 10) &&
             (lVar1 = lVar12 + (long)(int)uVar8 * 4,
             *(int *)(lVar1 + 0x28) + -10 <= (int)uVar9 && (int)uVar9 <= *(int *)(lVar1 + 0x28) + 10
             )) {
            iVar5 = *(int *)(param_2 + lVar15 * 0x18 + 0xc);
            if ((iVar5 == 0) || (iVar5 == 2)) {
              uVar10 = *(uint *)(param_1 + 0x358);
              uVar3 = 1 << (ulong)(uVar8 & 0x1f);
              if ((uVar10 & uVar3) != 0) {
                if (iVar5 == 1) goto LAB_ffffff8008a8f8cc;
                goto LAB_ffffff8008a8f89c;
              }
              input_event(*(undefined8 *)(param_1 + 0x18),1,*(undefined4 *)(lVar1 + 0x18),1);
              uVar7 = 0xffffff80099f418d/*"[FTS_TS]%s:Key%d(%d,%d) DOWN!\n"*/;
              uVar3 = *(uint *)(param_1 + 0x358) | uVar3;
            }
            else {
              if (iVar5 != 1) goto LAB_ffffff8008a8f89c;
              uVar10 = *(uint *)(param_1 + 0x358);
LAB_ffffff8008a8f8cc:
              uVar3 = 1 << (ulong)(uVar8 & 0x1f);
              if ((uVar10 & uVar3) == 0) goto LAB_ffffff8008a8f89c;
              input_event(*(undefined8 *)(param_1 + 0x18),1,*(undefined4 *)(lVar1 + 0x18),0);
              uVar7 = 0xffffff80099f41c1/*"[FTS_TS]%s:Key%d(%d,%d) Up!\n"*/;
              uVar3 = *(uint *)(param_1 + 0x358) & (uVar3 ^ 0xffffffff);
            }
            *(uint *)(param_1 + 0x358) = uVar3;
            printk(uVar7,0xffffff80099f41ac/*"fts_input_report_key"*/,uVar8,uVar16,uVar9);
            goto LAB_ffffff8008a8f89c;
          }
          uVar8 = uVar8 + 1;
        } while (uVar8 != *(uint *)(lVar12 + 0x14));
      }
      puVar18 = (uint *)(param_2 + lVar15 * 0x18 + 0xc);
      if ((*puVar18 | 2) == 2) {
        lVar12 = param_2 + lVar15 * 0x18;
        puVar13 = (uint *)(lVar12 + 0x10);
        input_event(uVar20,3,0x2f,*puVar13);
        input_mt_report_slot_state(uVar20,0,1);
        input_event(uVar20,3,0x3a,*(undefined4 *)(lVar12 + 8));
        input_event(uVar20,3,0x30,*(undefined4 *)(lVar12 + 0x14));
        iVar5 = zxw_get_touch_debug();
        if (iVar5 == 8) {
          printk(0xffffff80099f40ae/*<KERN_3>"%s Pre ID:%d, X:%d, Y:%d, W:%d\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/,*puVar13,*puVar19,*puVar14);
        }
        uVar16 = *puVar19;
        uVar9 = *puVar14;
        if (uStack_78 == 0) {
          if (0xffff < uVar4) {
            if (uVar16 <= *(uint *)(lVar11 + 0x48)) {
              uVar16 = *(uint *)(lVar11 + 0x48) - uVar16;
            }
          }
          uVar8 = uVar9;
          if ((uVar4 & 0xff) != 0) {
            if (uVar9 <= *(uint *)(lVar11 + 0x4c)) {
              uVar9 = *(uint *)(lVar11 + 0x4c) - uVar9;
            }
            uVar8 = uVar9;
          }
          uStack_78 = 0;
          uVar9 = uVar8;
        }
        else {
          if (0xffff < uVar4) {
            if (uVar16 <= *(uint *)(lVar11 + 0x4c)) {
              uVar16 = *(uint *)(lVar11 + 0x4c) - uVar16;
            }
          }
          uVar8 = uVar16;
          uStack_78 = uVar16;
          if ((uVar4 & 0xff) == 0) {
            uVar16 = uVar9;
          }
          else {
            uVar16 = uVar9;
            if (uVar9 <= *(uint *)(lVar11 + 0x48)) {
              uVar16 = *(uint *)(lVar11 + 0x48) - uVar9;
            }
          }
        }
        input_event(uVar9,uVar20,3,0x35,uVar16);
        input_event(uVar20,3,0x36,uVar8);
        iVar5 = zxw_get_touch_debug();
        if (iVar5 == 8) {
          uVar9 = *puVar13;
          uVar6 = zxw_get_touch_swap();
          printk(0xffffff80099f40e3/*<KERN_3>"%s After ID:%d, swap_x_y : %d x_max : %d y_max : %d X:%d, Y:%d, W:%d\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/,uVar9,uVar6,*(undefined4 *)(lVar11 + 0x48),
                 *(undefined4 *)(lVar11 + 0x4c),uVar16,uVar8);
        }
        uVar16 = 1 << (ulong)(*puVar13 & 0x1f);
        uStack_74 = uVar16 | uStack_74;
        uStack_64 = uVar16 | uStack_64;
        if ((1 < *(int *)(param_1 + 0x204)) || ((*(int *)(param_1 + 0x204) == 1 && (*puVar18 == 0)))
           ) {
          printk(0xffffff80099f412b/*"[FTS_TS]%s:[B]P%d(%d, %d)[p:%d,tm:%d] DOWN!\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/,*puVar13,*puVar19,*puVar14,
                 *(undefined4 *)(lVar12 + 8),*(undefined4 *)(lVar12 + 0x14));
        }
LAB_ffffff8008a8f894:
        bVar17 = true;
      }
      else {
        lVar12 = param_2 + lVar15 * 0x18;
        input_event(uVar20,3,0x2f,*(undefined4 *)(lVar12 + 0x10));
        input_mt_report_slot_state(uVar20,0,0);
        bVar17 = true;
        uStack_64 = uStack_64 & (1 << (ulong)(*(uint *)(lVar12 + 0x10) & 0x1f) ^ 0xffffffffU);
        if (0 < *(int *)(param_1 + 0x204)) {
          printk(0xffffff80099f4158/*"[FTS_TS]%s:[B]P%d UP!\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/);
          goto LAB_ffffff8008a8f894;
        }
      }
LAB_ffffff8008a8f89c:
      lVar15 = lVar15 + 1;
    } while (lVar15 < *(int *)(param_1 + 0x350));
  }
  if ((uVar2 != 0) && ((uStack_74 ^ uStack_64) != 0)) {
    uVar4 = 0;
    do {
      if (((uStack_74 ^ uStack_64) >> (ulong)(uVar4 & 0x1f) & 1) != 0) {
        if (0 < *(int *)(param_1 + 0x204)) {
          printk(0xffffff80099f4158/*"[FTS_TS]%s:[B]P%d UP!\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/,uVar4);
        }
        input_event(uVar20,3,0x2f,uVar4);
        input_mt_report_slot_state(uVar20,0,0);
      }
      uVar4 = uVar4 + 1;
    } while (uVar4 != uVar2);
  }
  if (uStack_74 == 0) {
    if (bVar17) {
      if (*(int *)(param_1 + 0x354) != 0) goto LAB_ffffff8008a8f998;
    }
    else {
      if (*(int *)(param_1 + 0x354) == 0) goto LAB_ffffff8008a8f9cc;
LAB_ffffff8008a8f998:
      if (0 < *(int *)(param_1 + 0x204)) {
        printk(0xffffff80099f416f/*"[FTS_TS]%s:[B]Points All Up!\n"*/,0xffffff80099f40d0/*"fts_input_report_b"*/);
      }
    }
    uVar7 = 0;
  }
  else {
    uVar7 = 1;
  }
  input_event(uVar20,1,0x14a,uVar7);
LAB_ffffff8008a8f9cc:
  *(uint *)(param_1 + 0x354) = uStack_74;
  input_event(uVar20,0,0,0);
  return;
}


