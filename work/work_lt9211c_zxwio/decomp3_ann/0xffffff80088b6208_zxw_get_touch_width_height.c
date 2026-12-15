/* zxw_get_touch_width_height @ 0xffffff80088b6208/*zxw_get_touch_width_height*/ body ffffff80088b6208-ffffff80088b654b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_width_height(void)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  uint uVar5;
  long lVar6;
  
  iVar2 = zxw_get_touch_initialized();
  if (iVar2 == 0) {
    uVar5 = 0x4380780;
  }
  else {
    if (_sTouchWidth == 0xfffffff8) {
      lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bcdf7/*"TouchWidth"*/,&p_zxw_config_buffer);
      lVar3 = lVar3 + -2;
      do {
        lVar6 = lVar3;
        bVar1 = *(byte *)(lVar6 + 2);
        lVar3 = lVar6 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar4 = strlen((char *)(lVar6 + 2));
          bVar1 = *(byte *)(lVar6 + 1 + uVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar5 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar3 = simple_strtol((char *)(lVar6 + 2),(char **)0x0,uVar5);
      _sTouchWidth = (uint)lVar3;
    }
    if (_sTouchHeight == 0xfffffff8) {
      lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce02/*"TouchHeight"*/,&p_zxw_config_buffer);
      lVar3 = lVar3 + -2;
      do {
        lVar6 = lVar3;
        bVar1 = *(byte *)(lVar6 + 2);
        lVar3 = lVar6 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar4 = strlen((char *)(lVar6 + 2));
          bVar1 = *(byte *)(lVar6 + 1 + uVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar5 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar3 = simple_strtol((char *)(lVar6 + 2),(char **)0x0,uVar5);
      _sTouchHeight = (uint)lVar3;
    }
    if (_sScreenWidth == 0xfffffff8) {
      lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971d4/*"ScreenWidth"*/,&p_zxw_config_buffer);
      lVar3 = lVar3 + -2;
      do {
        lVar6 = lVar3;
        bVar1 = *(byte *)(lVar6 + 2);
        lVar3 = lVar6 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar4 = strlen((char *)(lVar6 + 2));
          bVar1 = *(byte *)(lVar6 + 1 + uVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar5 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar3 = simple_strtol((char *)(lVar6 + 2),(char **)0x0,uVar5);
      _sScreenWidth = (uint)lVar3;
    }
    if (_sScreenHeight == 0xfffffff8) {
      lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971e0/*"ScreenHeight"*/,&p_zxw_config_buffer);
      lVar3 = lVar3 + -2;
      do {
        lVar6 = lVar3;
        bVar1 = *(byte *)(lVar6 + 2);
        lVar3 = lVar6 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar4 = strlen((char *)(lVar6 + 2));
          bVar1 = *(byte *)(lVar6 + 1 + uVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar5 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar3 = simple_strtol((char *)(lVar6 + 2),(char **)0x0,uVar5);
      _sScreenHeight = (uint)lVar3;
    }
    if ((int)_sScreenWidth < 1) {
      _sScreenWidth = 0x500;
    }
    if ((int)_sScreenHeight < 1) {
      _sScreenHeight = 0x2d0;
    }
    if ((_sTouchWidth == 0) &&
       (_sTouchWidth = _sScreenWidth, (int)_sScreenHeight <= (int)_sScreenWidth)) {
      _sTouchWidth = _sScreenHeight;
    }
    if ((_sTouchHeight == 0) &&
       (_sTouchHeight = _sScreenHeight, (int)_sScreenHeight <= (int)_sScreenWidth)) {
      _sTouchHeight = _sScreenWidth;
    }
    uVar5 = _sTouchHeight | _sTouchWidth << 0x10;
  }
  return uVar5;
}


