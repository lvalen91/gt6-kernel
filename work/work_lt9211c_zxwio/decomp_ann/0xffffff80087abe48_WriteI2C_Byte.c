/* WriteI2C_Byte @ 0xffffff80087abe48/*WriteI2C_Byte*/ body ffffff80087abe48-ffffff80087abf3b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void WriteI2C_Byte(ushort param_1,undefined1 param_2,undefined1 param_3)

{
  int iVar1;
  int iVar2;
  long lVar3;
  undefined2 uStack_50;
  undefined4 uStack_4e;
  long lStack_48;
  undefined1 auStack_40 [4];
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  auStack_40[0] = param_3;
  auStack_3c[0] = param_2;
  lVar3 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,2);
  iVar2 = 0;
  if ((lVar3 != 0) && (_g_client != 0)) {
    *(ushort *)(_g_client + 2) = param_1 & 0xff;
    memcpy(lVar3,auStack_3c,1);
    memcpy(lVar3 + 1,auStack_40,1);
    uStack_50 = *(undefined2 *)(_g_client + 2);
    uStack_4e = 0x20000;
    lStack_48 = lVar3;
    iVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_50,1);
    kfree(lVar3);
    iVar2 = 4;
    if (iVar1 != 1) {
      iVar2 = iVar1;
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2);
  }
  return;
}


