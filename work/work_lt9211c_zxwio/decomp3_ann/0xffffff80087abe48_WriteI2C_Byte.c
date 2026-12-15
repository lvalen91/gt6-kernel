/* WriteI2C_Byte @ 0xffffff80087abe48/*WriteI2C_Byte*/ body ffffff80087abe48-ffffff80087abf3b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int WriteI2C_Byte(uchar addr,uchar reg,uchar val)

{
  int iVar1;
  int iVar2;
  void *d;
  undefined2 uStack_50;
  undefined4 uStack_4e;
  void *pvStack_48;
  uchar auStack_40 [4];
  uchar auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  auStack_40[0] = val;
  auStack_3c[0] = reg;
  d = (void *)kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,2);
  iVar2 = 0;
  if ((d != (void *)0x0) && (_g_client != 0)) {
    *(ushort *)(_g_client + 2) = (ushort)addr;
    memcpy(d,auStack_3c,1);
    memcpy((void *)((long)d + 1),auStack_40,1);
    uStack_50 = *(undefined2 *)(_g_client + 2);
    uStack_4e = 0x20000;
    pvStack_48 = d;
    iVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_50,1);
    kfree(d);
    iVar2 = 4;
    if (iVar1 != 1) {
      iVar2 = iVar1;
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


