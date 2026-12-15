/* lt9211c_resolution_show @ 0xffffff8008bc5110 body ffffff8008bc5110-ffffff8008bc51cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong lt9211c_resolution_show(undefined8 param_1,undefined8 param_2,char *param_3)

{
  char cVar1;
  ulong uVar2;
  char acStack_90 [104];
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  acStack_90[0x60] = '\0';
  acStack_90[0x61] = '\0';
  acStack_90[0x62] = '\0';
  acStack_90[99] = '\0';
  acStack_90[0x50] = '\0';
  acStack_90[0x51] = '\0';
  acStack_90[0x52] = '\0';
  acStack_90[0x53] = '\0';
  acStack_90[0x54] = '\0';
  acStack_90[0x55] = '\0';
  acStack_90[0x56] = '\0';
  acStack_90[0x57] = '\0';
  acStack_90[0x58] = '\0';
  acStack_90[0x59] = '\0';
  acStack_90[0x5a] = '\0';
  acStack_90[0x5b] = '\0';
  acStack_90[0x5c] = '\0';
  acStack_90[0x5d] = '\0';
  acStack_90[0x5e] = '\0';
  acStack_90[0x5f] = '\0';
  acStack_90[0x40] = '\0';
  acStack_90[0x41] = '\0';
  acStack_90[0x42] = '\0';
  acStack_90[0x43] = '\0';
  acStack_90[0x44] = '\0';
  acStack_90[0x45] = '\0';
  acStack_90[0x46] = '\0';
  acStack_90[0x47] = '\0';
  acStack_90[0x48] = '\0';
  acStack_90[0x49] = '\0';
  acStack_90[0x4a] = '\0';
  acStack_90[0x4b] = '\0';
  acStack_90[0x4c] = '\0';
  acStack_90[0x4d] = '\0';
  acStack_90[0x4e] = '\0';
  acStack_90[0x4f] = '\0';
  acStack_90[0x30] = '\0';
  acStack_90[0x31] = '\0';
  acStack_90[0x32] = '\0';
  acStack_90[0x33] = '\0';
  acStack_90[0x34] = '\0';
  acStack_90[0x35] = '\0';
  acStack_90[0x36] = '\0';
  acStack_90[0x37] = '\0';
  acStack_90[0x38] = '\0';
  acStack_90[0x39] = '\0';
  acStack_90[0x3a] = '\0';
  acStack_90[0x3b] = '\0';
  acStack_90[0x3c] = '\0';
  acStack_90[0x3d] = '\0';
  acStack_90[0x3e] = '\0';
  acStack_90[0x3f] = '\0';
  acStack_90[0x20] = '\0';
  acStack_90[0x21] = '\0';
  acStack_90[0x22] = '\0';
  acStack_90[0x23] = '\0';
  acStack_90[0x24] = '\0';
  acStack_90[0x25] = '\0';
  acStack_90[0x26] = '\0';
  acStack_90[0x27] = '\0';
  acStack_90[0x28] = '\0';
  acStack_90[0x29] = '\0';
  acStack_90[0x2a] = '\0';
  acStack_90[0x2b] = '\0';
  acStack_90[0x2c] = '\0';
  acStack_90[0x2d] = '\0';
  acStack_90[0x2e] = '\0';
  acStack_90[0x2f] = '\0';
  acStack_90[0x10] = '\0';
  acStack_90[0x11] = '\0';
  acStack_90[0x12] = '\0';
  acStack_90[0x13] = '\0';
  acStack_90[0x14] = '\0';
  acStack_90[0x15] = '\0';
  acStack_90[0x16] = '\0';
  acStack_90[0x17] = '\0';
  acStack_90[0x18] = '\0';
  acStack_90[0x19] = '\0';
  acStack_90[0x1a] = '\0';
  acStack_90[0x1b] = '\0';
  acStack_90[0x1c] = '\0';
  acStack_90[0x1d] = '\0';
  acStack_90[0x1e] = '\0';
  acStack_90[0x1f] = '\0';
  acStack_90[0] = '\0';
  acStack_90[1] = '\0';
  acStack_90[2] = '\0';
  acStack_90[3] = '\0';
  acStack_90[4] = '\0';
  acStack_90[5] = '\0';
  acStack_90[6] = '\0';
  acStack_90[7] = '\0';
  acStack_90[8] = '\0';
  acStack_90[9] = '\0';
  acStack_90[10] = '\0';
  acStack_90[0xb] = '\0';
  acStack_90[0xc] = '\0';
  acStack_90[0xd] = '\0';
  acStack_90[0xe] = '\0';
  acStack_90[0xf] = '\0';
  memset(acStack_90,0,100);
  sprintf(acStack_90,(char *)0xffffff8009a33ce2,(ulong)(ushort)g_mstLt9211cVideoTiming._6_2_,
          (ulong)(ushort)g_mstLt9211cVideoTiming._16_2_,(ulong)g_mstLt9211cVideoTiming[0x1b],
          (ulong)g_mstLt9211cVideoTiming[0x1a]);
  uVar2 = strlen(acStack_90);
  cVar1 = strncpy(param_3,acStack_90,(long)(int)uVar2);
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(cVar1);
  }
  return (long)(int)uVar2;
}


