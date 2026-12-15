/* gtp_i2c_read @ 0xffffff8008a88a80/*gtp_i2c_read*/ body ffffff8008a88a80-ffffff8008a88be7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int gtp_i2c_read(long param_1,ushort *param_2,int param_3)

{
  int iVar1;
  int iVar2;
  undefined2 uStack_68;
  undefined4 uStack_66;
  ushort *puStack_60;
  undefined2 uStack_58;
  undefined2 uStack_56;
  undefined2 uStack_54;
  ushort *puStack_50;
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  iVar1 = zxw_get_touch_type();
  if (iVar1 == 6) {
    iVar1 = 0;
  }
  else {
    uStack_68 = *(undefined2 *)(param_1 + 2);
    uStack_66 = 0x20000;
    puStack_50 = param_2 + 1;
    uStack_56 = 1;
    uStack_54 = (undefined2)(param_3 + -2);
    puStack_60 = param_2;
    uStack_58 = uStack_68;
    iVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_68,2);
    iVar1 = 2;
    if (iVar2 != 2) {
      iVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_68,2);
      iVar1 = 2;
      if (iVar2 != 2) {
        iVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_68,2);
        iVar1 = 2;
        if (iVar2 != 2) {
          iVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_68,2);
          iVar1 = 2;
          if (iVar2 != 2) {
            iVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_68,2);
            iVar1 = 2;
            if (iVar2 != 2) {
              printk(0xffffff80099f091d/*"<<-GTP-ERROR->> I2C Read: 0x%04X, %d bytes failed, errcode: %d! Process reset.\n"*/,((*param_2 & 0xff00) << 8 | (uint)*param_2 << 0x18) >> 0x10,
                     param_3 + -2,iVar2);
              gtp_reset_guitar(param_1,10);
              iVar1 = iVar2;
            }
          }
        }
      }
    }
  }
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar1;
}


