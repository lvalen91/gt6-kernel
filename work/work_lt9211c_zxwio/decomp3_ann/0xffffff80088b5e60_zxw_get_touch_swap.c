/* zxw_get_touch_swap @ 0xffffff80088b5e60/*zxw_get_touch_swap*/ body ffffff80088b5e60-ffffff80088b5f6b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_swap(void)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  long lVar4;
  ulong uVar5;
  uint uVar6;
  long lVar7;
  
  iVar2 = _touch_config;
  iVar3 = zxw_get_touch_initialized();
  if (iVar3 == 0) {
    uVar6 = 1;
  }
  else {
    if (_sTouchSwap == 0xfffffff8) {
      lVar4 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce0e/*"TouchSwap"*/,&p_zxw_config_buffer);
      lVar4 = lVar4 + -2;
      do {
        lVar7 = lVar4;
        bVar1 = *(byte *)(lVar7 + 2);
        lVar4 = lVar7 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar6 = 0;
      }
      else {
        uVar6 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar5 = strlen((char *)(lVar7 + 2));
          bVar1 = *(byte *)(lVar7 + 1 + uVar5);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar6 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar4 = simple_strtol((char *)(lVar7 + 2),(char **)0x0,uVar6);
      _sTouchSwap = (uint)lVar4;
    }
    if (_touch_config == 9) {
      uVar6 = 0;
    }
    else {
      uVar6 = (uint)(3 < iVar2);
      if (_sTouchSwap != 0) {
        uVar6 = _sTouchSwap;
      }
    }
  }
  return uVar6;
}


