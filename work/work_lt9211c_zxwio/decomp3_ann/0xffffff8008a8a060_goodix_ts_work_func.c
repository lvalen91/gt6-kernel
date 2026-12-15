/* goodix_ts_work_func @ 0xffffff8008a8a060/*goodix_ts_work_func*/ body ffffff8008a8a060-ffffff8008a8a35f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void goodix_ts_work_func(ulong param_1)

{
  byte bVar1;
  uint uVar2;
  ushort uVar3;
  bool bVar4;
  uint uVar5;
  ulong uVar6;
  undefined8 uVar7;
  long lVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  int iVar12;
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
  
  lVar8 = param_1 - 0x58;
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
    uVar6 = screen_hx_touch_process(_i2c_connect_client,lVar8);
  }
  else {
    uVar6 = param_1;
    if (*(char *)(param_1 + 0x2f) != '\0') goto LAB_ffffff8008a8a118;
    uVar6 = gtp_i2c_read(*(undefined8 *)(param_1 - 0x50),abStack_98,0xc);
    if ((int)uVar6 < 0) {
      uVar5 = printk((char *)0xffffff80099f0edf/*"<<-GTP-ERROR->> I2C transfer error. errno:%d\n \n"*/,uVar6 & 0xffffffff);
      uVar6 = (ulong)uVar5;
    }
    else if (abStack_98[2] != '\0') {
      if (((char)abStack_98[2] < '\0') && (uVar5 = (int)(char)abStack_98[2] & 0xf, uVar5 < 6)) {
        uVar9 = uVar5 * 8;
        if (1 < uVar5) {
          uStack_a8 = 0;
          uStack_a0 = 0;
          uStack_b8 = 0;
          uStack_b0 = 0;
          uStack_c0 = 0x5881;
          gtp_i2c_read(*(undefined8 *)(param_1 - 0x50),&uStack_c0,uVar9 - 6);
          memcpy(abStack_98 + 0xc,(void *)((ulong)&uStack_c0 | 2),(long)(int)(uVar9 - 8));
        }
        bVar1 = abStack_98[(ulong)uVar9 | 3];
        if (goodix_ts_work_func_pre_key == 0 && bVar1 == 0) {
          bVar4 = _goodix_ts_work_func_pre_touch != 0;
        }
        else {
          if (bVar1 == 0) {
            iVar12 = -1;
          }
          else {
            iVar12 = (uint)bVar1 * 3000;
          }
          setTouchKeyData(bVar1 != 0,iVar12,iVar12);
          bVar4 = false;
          uVar5 = 0;
          _goodix_ts_work_func_pre_touch = 0;
        }
        goodix_ts_work_func_pre_key = bVar1;
        if ((uVar5 != 0) || (bVar4)) {
          uVar11 = 0;
          iVar12 = 0;
          uVar9 = 0;
          uVar6 = (ulong)abStack_98 | 3;
          uVar10 = 0;
          if (uVar5 != 0) {
            uVar10 = abStack_98[3] & 0xf;
          }
          uVar13 = 0;
          if (uVar5 != 0) {
            uVar13 = 1 << (ulong)(abStack_98[3] & 0xf);
          }
          do {
            uVar2 = 1 << (ulong)(uVar9 & 0x1f);
            uVar3 = (ushort)uVar2;
            if ((uVar13 & uVar2 & 0xffff) == 0) {
              gtp_touch_key(lVar8,uVar10,0xffffffff,0xffffffff,0xffffffff,uVar9);
              _goodix_ts_work_func_pre_touch = _goodix_ts_work_func_pre_touch & (uVar3 ^ 0xffff);
            }
            else {
              gtp_touch_key(lVar8,uVar10,*(undefined2 *)(uVar6 + (long)(iVar12 + 1)),
                            *(undefined2 *)(uVar6 + (long)(iVar12 + 3)),
                            *(undefined2 *)(uVar6 + (long)(iVar12 + 5)),uVar9);
              uVar11 = uVar11 + 1;
              _goodix_ts_work_func_pre_touch = _goodix_ts_work_func_pre_touch | uVar3;
              if ((uVar11 & 0xff) < uVar5) {
                iVar12 = iVar12 + 8;
                uVar10 = *(byte *)(uVar6 + (long)iVar12) & 0xf;
                uVar13 = uVar13 | 1 << (ulong)uVar10;
              }
            }
            uVar9 = uVar9 + 1;
          } while (uVar9 != 5);
        }
        uVar6 = input_event(*(undefined8 *)(param_1 - 0x48),0,0,0);
      }
      if (*(char *)(param_1 + 0x31) == '\0') {
        uVar6 = gtp_i2c_write(*(undefined8 *)(param_1 - 0x50),&uStack_c4,3);
      }
    }
  }
  if (*(int *)(param_1 + 0x24) != 0) {
    uVar7 = _raw_spin_lock_irqsave(lVar8);
    if (*(int *)(param_1 + 0x20) != 0) {
      enable_irq(*(undefined4 *)(*(long *)(param_1 - 0x50) + 0x318));
      *(undefined4 *)(param_1 + 0x20) = 0;
    }
    uVar6 = _raw_spin_unlock_irqrestore(lVar8,uVar7);
  }
LAB_ffffff8008a8a118:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar6);
  }
  return;
}


