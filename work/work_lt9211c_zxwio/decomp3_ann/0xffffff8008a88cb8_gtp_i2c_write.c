/* gtp_i2c_write @ 0xffffff8008a88cb8/*gtp_i2c_write*/ body ffffff8008a88cb8-ffffff8008a88e03 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong gtp_i2c_write(long param_1,ushort *param_2,int param_3)

{
  int iVar1;
  uint uVar2;
  ulong uVar3;
  undefined2 uStack_58;
  undefined2 uStack_56;
  undefined2 uStack_54;
  ushort *puStack_50;
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  iVar1 = zxw_get_touch_type();
  if (iVar1 == 6) {
    uVar3 = 0;
  }
  else {
    uStack_58 = *(undefined2 *)(param_1 + 2);
    uStack_56 = 0;
    uVar3 = 1;
    uStack_54 = (short)param_3;
    puStack_50 = param_2;
    iVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_58,1);
    if (iVar1 != 1) {
      uVar3 = 1;
      iVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_58,1);
      if (iVar1 != 1) {
        uVar3 = 1;
        iVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_58,1);
        if (iVar1 != 1) {
          uVar3 = 1;
          iVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_58,1);
          if (iVar1 != 1) {
            uVar3 = 1;
            uVar2 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_58,1);
            if (uVar2 != 1) {
              uVar3 = (ulong)uVar2;
              printk((char *)0xffffff80099f096d/*"<<-GTP-ERROR->> I2C Write: 0x%04X, %d bytes failed, errcode: %d! Process reset.\n"*/,
                     (ulong)(((*param_2 & 0xff00) << 8 | (uint)*param_2 << 0x18) >> 0x10),
                     (ulong)(param_3 - 2),uVar3);
              gtp_reset_guitar(param_1,10);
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
  return uVar3;
}


