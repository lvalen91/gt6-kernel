/* ReadI2C_Byte @ 0xffffff80087abda0/*ReadI2C_Byte*/ body ffffff80087abda0-ffffff80087abe47 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void ReadI2C_Byte(ushort param_1,undefined1 param_2)

{
  int iVar1;
  undefined1 auStack_40 [4];
  undefined1 auStack_3c [4];
  undefined2 uStack_38;
  undefined4 uStack_36;
  undefined1 *puStack_30;
  undefined2 uStack_28;
  undefined4 uStack_26;
  undefined1 *puStack_20;
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  if (_g_client != 0) {
    *(ushort *)(_g_client + 2) = param_1 & 0xff;
    puStack_30 = auStack_3c;
    uStack_38 = *(undefined2 *)(_g_client + 2);
    uStack_36 = 0x10000;
    uStack_28 = *(undefined2 *)(_g_client + 2);
    uStack_26 = 0x10001;
    auStack_3c[0] = param_2;
    puStack_20 = auStack_40;
    iVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_38,2);
    if (-1 < iVar1) goto LAB_ffffff80087abe24;
  }
  auStack_40[0] = 0;
LAB_ffffff80087abe24:
  if (___stack_chk_guard != lStack_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(auStack_40[0]);
  }
  return;
}


