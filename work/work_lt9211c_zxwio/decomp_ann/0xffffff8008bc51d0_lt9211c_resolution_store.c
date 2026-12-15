/* lt9211c_resolution_store @ 0xffffff8008bc51d0/*lt9211c_resolution_store*/ body ffffff8008bc51d0-ffffff8008bc52d3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8
lt9211c_resolution_store
          (undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  int iVar1;
  undefined8 uVar2;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined8 uStack_40;
  undefined8 uStack_38;
  undefined4 uStack_30;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  uStack_30 = 0;
  uStack_40 = 0;
  uStack_38 = 0;
  uStack_50 = 0;
  uStack_48 = 0;
  uStack_60 = 0;
  uStack_58 = 0;
  uStack_70 = 0;
  uStack_68 = 0;
  uStack_80 = 0;
  uStack_78 = 0;
  uStack_90 = 0;
  uStack_88 = 0;
  memcpy(&uStack_90,param_3,param_4);
  iVar1 = strcmp(0xffffff8009a33cee/*"StreamOn"*/,param_3);
  if (iVar1 == 0) {
    if ((0xc < bRamffffff800a2df848) || ((1 << (ulong)(bRamffffff800a2df848 & 0x1f) & 0x1092U) == 0)
       ) goto LAB_ffffff8008bc52a8;
    uVar2 = 1;
  }
  else {
    iVar1 = strcmp(0xffffff8009a33cf7/*"StreamOff"*/,param_3);
    if (((iVar1 != 0) || (0xc < bRamffffff800a2df848)) ||
       ((1 << (ulong)(bRamffffff800a2df848 & 0x1f) & 0x1092U) == 0)) goto LAB_ffffff8008bc52a8;
    uVar2 = 0;
  }
  Mod_LT9211C_MipiTx_Enable(uVar2);
LAB_ffffff8008bc52a8:
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_4;
}


