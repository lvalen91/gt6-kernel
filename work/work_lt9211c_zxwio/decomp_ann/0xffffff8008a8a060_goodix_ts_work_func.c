/* goodix_ts_work_func @ 0xffffff8008a8a060/*goodix_ts_work_func*/ body ffffff8008a8a060-ffffff8008a8a35f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void goodix_ts_work_func(long param_1)

{
  byte bVar1;
  uint uVar2;
  ushort uVar3;
  bool bVar4;
  int iVar5;
  undefined8 uVar6;
  long lVar7;
  uint uVar8;
  uint uVar9;
  ulong uVar10;
  uint uVar11;
  uint uVar12;
  uint uVar13;
  undefined2 uStack_c4;
  undefined1 uStack_c2;
  undefined8 uStack_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  byte abStack_98 [48];
  long lStack_68;
  
  lVar7 = param_1 + -0x58;
  lStack_68 = ___stack_chk_guard;
  uStack_c2 = 0;
  uStack_c4 = 0x4e81;
  abStack_98[0x28] = 0;
  abStack_98[0x29] = 0;
  abStack_98[0x2a] = 0;
  abStack_98[0x2b] = 0;
  abStack_98[0x18] = 0;
  abStack_98[0x19] = 0;
  abStack_98[0x1a] = 0;
  abStack_98[0x1b] = 0;
  abStack_98[0x1c] = 0;
  abStack_98[0x1d] = 0;
  abStack_98[0x1e] = 0;
  abStack_98[0x1f] = 0;
  abStack_98[0x20] = 0;
  abStack_98[0x21] = 0;
  abStack_98[0x22] = 0;
  abStack_98[0x23] = 0;
  abStack_98[0x24] = 0;
  abStack_98[0x25] = 0;
  abStack_98[0x26] = 0;
  abStack_98[0x27] = 0;
  abStack_98[8] = 0;
  abStack_98[9] = 0;
  abStack_98[10] = 0;
  abStack_98[0xb] = 0;
  abStack_98[0xc] = 0;
  abStack_98[0xd] = 0;
  abStack_98[0xe] = 0;
  abStack_98[0xf] = 0;
  abStack_98[0x10] = 0;
  abStack_98[0x11] = 0;
  abStack_98[0x12] = 0;
  abStack_98[0x13] = 0;
  abStack_98[0x14] = 0;
  abStack_98[0x15] = 0;
  abStack_98[0x16] = 0;
  abStack_98[0x17] = 0;
  abStack_98[0] = 0x81;
  abStack_98[1] = 0x4e;
  abStack_98[2] = 0;
  abStack_98[3] = 0;
  abStack_98[4] = 0;
  abStack_98[5] = 0;
  abStack_98[6] = 0;
  abStack_98[7] = 0;
  if (_screen_touch_hx == 1) {
    screen_hx_touch_process(_i2c_connect_client,lVar7);
  }
  else {
    if (*(char *)(param_1 + 0x2f) != '\0') goto LAB_ffffff8008a8a118;
    iVar5 = gtp_i2c_read(*(undefined8 *)(param_1 + -0x50),abStack_98,0xc);
    if (iVar5 < 0) {
      printk(0xffffff80099f0edf/*"<<-GTP-ERROR->> I2C transfer error. errno:%d\n \n"*/,iVar5);
    }
    else if (abStack_98[2] != '\0') {
      if (((char)abStack_98[2] < '\0') && (uVar11 = (int)(char)abStack_98[2] & 0xf, uVar11 < 6)) {
        uVar8 = uVar11 * 8;
        if (1 < uVar11) {
          uStack_a8 = 0;
          uStack_a0 = 0;
          uStack_b8 = 0;
          uStack_b0 = 0;
          uStack_c0 = 0x5881;
          gtp_i2c_read(*(undefined8 *)(param_1 + -0x50),&uStack_c0,uVar8 - 6);
          memcpy(abStack_98 + 0xc,(ulong)&uStack_c0 | 2,(long)(int)(uVar8 - 8));
        }
        bVar1 = abStack_98[(ulong)uVar8 | 3];
        if (goodix_ts_work_func_pre_key == 0 && bVar1 == 0) {
          bVar4 = _goodix_ts_work_func_pre_touch != 0;
        }
        else {
          if (bVar1 == 0) {
            iVar5 = -1;
          }
          else {
            iVar5 = (uint)bVar1 * 3000;
          }
          setTouchKeyData(bVar1 != 0,iVar5,iVar5);
          bVar4 = false;
          uVar11 = 0;
          _goodix_ts_work_func_pre_touch = 0;
        }
        goodix_ts_work_func_pre_key = bVar1;
        if ((uVar11 != 0) || (bVar4)) {
          uVar12 = 0;
          iVar5 = 0;
          uVar8 = 0;
          uVar10 = (ulong)abStack_98 | 3;
          uVar9 = 0;
          if (uVar11 != 0) {
            uVar9 = abStack_98[3] & 0xf;
          }
          uVar13 = 0;
          if (uVar11 != 0) {
            uVar13 = 1 << (ulong)(abStack_98[3] & 0xf);
          }
          do {
            uVar2 = 1 << (ulong)(uVar8 & 0x1f);
            uVar3 = (ushort)uVar2;
            if ((uVar13 & uVar2 & 0xffff) == 0) {
              gtp_touch_key(lVar7,uVar9,0xffffffff,0xffffffff,0xffffffff,uVar8);
              _goodix_ts_work_func_pre_touch = _goodix_ts_work_func_pre_touch & (uVar3 ^ 0xffff);
            }
            else {
              gtp_touch_key(lVar7,uVar9,*(undefined2 *)(uVar10 + (long)(iVar5 + 1)),
                            *(undefined2 *)(uVar10 + (long)(iVar5 + 3)),
                            *(undefined2 *)(uVar10 + (long)(iVar5 + 5)),uVar8);
              uVar12 = uVar12 + 1;
              _goodix_ts_work_func_pre_touch = _goodix_ts_work_func_pre_touch | uVar3;
              if ((uVar12 & 0xff) < uVar11) {
                iVar5 = iVar5 + 8;
                uVar9 = *(byte *)(uVar10 + (long)iVar5) & 0xf;
                uVar13 = uVar13 | 1 << (ulong)uVar9;
              }
            }
            uVar8 = uVar8 + 1;
          } while (uVar8 != 5);
        }
        input_event(*(undefined8 *)(param_1 + -0x48),0,0,0);
      }
      if (*(char *)(param_1 + 0x31) == '\0') {
        gtp_i2c_write(*(undefined8 *)(param_1 + -0x50),&uStack_c4,3);
      }
    }
  }
  if (*(int *)(param_1 + 0x24) != 0) {
    uVar6 = _raw_spin_lock_irqsave(lVar7);
    if (*(int *)(param_1 + 0x20) != 0) {
      enable_irq(*(undefined4 *)(*(long *)(param_1 + -0x50) + 0x318));
      *(undefined4 *)(param_1 + 0x20) = 0;
    }
    _raw_spin_unlock_irqrestore(lVar7,uVar6);
  }
LAB_ffffff8008a8a118:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


