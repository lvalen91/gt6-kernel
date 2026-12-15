/* zxw_get_touch_swap @ 0xffffff80088b5e60/*zxw_get_touch_swap*/ body ffffff80088b5e60-ffffff80088b5f6b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_swap(void)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  long lVar5;
  long lVar6;
  undefined1 auVar7 [16];
  
  iVar2 = _touch_config;
  iVar3 = zxw_get_touch_initialized();
  if (iVar3 == 0) {
    uVar4 = 1;
  }
  else {
    if (_sTouchSwap == 0xfffffff8) {
      auVar7 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce0e/*"TouchSwap"*/,&p_zxw_config_buffer);
      lVar5 = auVar7._0_8_ + -2;
      do {
        lVar6 = lVar5;
        bVar1 = *(byte *)(lVar6 + 2);
        lVar5 = lVar6 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar5 = 0;
      }
      else {
        lVar5 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar5 = strlen(lVar6 + 2,auVar7._8_8_,10);
          bVar1 = *(byte *)(lVar6 + 1 + lVar5);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar5 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sTouchSwap = simple_strtol(lVar6 + 2,0,lVar5);
    }
    if (_touch_config == 9) {
      uVar4 = 0;
    }
    else {
      uVar4 = (uint)(3 < iVar2);
      if (_sTouchSwap != 0) {
        uVar4 = _sTouchSwap;
      }
    }
  }
  return uVar4;
}


