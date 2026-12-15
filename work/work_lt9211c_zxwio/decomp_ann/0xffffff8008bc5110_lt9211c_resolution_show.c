/* lt9211c_resolution_show @ 0xffffff8008bc5110/*lt9211c_resolution_show*/ body ffffff8008bc5110-ffffff8008bc51cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

long lt9211c_resolution_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  int iVar1;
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
  memset(&uStack_90,0,100);
  sprintf(&uStack_90,0xffffff8009a33ce2/*"%d,%d,%d,%d"*/,uRamffffff800a2df832,uRamffffff800a2df83c,
          uRamffffff800a2df847,uRamffffff800a2df846);
  iVar1 = strlen(&uStack_90);
  strncpy(param_3,&uStack_90,(long)iVar1);
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return (long)iVar1;
}


