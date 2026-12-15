/* zxw_get_touch_width_height @ 0xffffff80088b6208/*zxw_get_touch_width_height*/ body ffffff80088b6208-ffffff80088b654b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_width_height(void)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  long lVar4;
  long lVar5;
  undefined1 auVar6 [16];
  
  iVar3 = zxw_get_touch_initialized();
  if (iVar3 == 0) {
    uVar2 = 0x4380780;
  }
  else {
    if (_sTouchWidth == 0xfffffff8) {
      auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bcdf7/*"TouchWidth"*/,&p_zxw_config_buffer);
      lVar4 = auVar6._0_8_ + -2;
      do {
        lVar5 = lVar4;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar4 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar4 = 0;
      }
      else {
        lVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar4 = strlen(lVar5 + 2,auVar6._8_8_,10);
          bVar1 = *(byte *)(lVar5 + 1 + lVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar4 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sTouchWidth = simple_strtol(lVar5 + 2,0,lVar4);
    }
    if (_sTouchHeight == 0xfffffff8) {
      auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce02/*"TouchHeight"*/,&p_zxw_config_buffer);
      lVar4 = auVar6._0_8_ + -2;
      do {
        lVar5 = lVar4;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar4 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar4 = 0;
      }
      else {
        lVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar4 = strlen(lVar5 + 2,auVar6._8_8_,10);
          bVar1 = *(byte *)(lVar5 + 1 + lVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar4 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sTouchHeight = simple_strtol(lVar5 + 2,0,lVar4);
    }
    if (_sScreenWidth == 0xfffffff8) {
      auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971d4/*"ScreenWidth"*/,&p_zxw_config_buffer);
      lVar4 = auVar6._0_8_ + -2;
      do {
        lVar5 = lVar4;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar4 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar4 = 0;
      }
      else {
        lVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar4 = strlen(lVar5 + 2,auVar6._8_8_,10);
          bVar1 = *(byte *)(lVar5 + 1 + lVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar4 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sScreenWidth = simple_strtol(lVar5 + 2,0,lVar4);
    }
    if (_sScreenHeight == 0xfffffff8) {
      auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971e0/*"ScreenHeight"*/,&p_zxw_config_buffer);
      lVar4 = auVar6._0_8_ + -2;
      do {
        lVar5 = lVar4;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar4 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar4 = 0;
      }
      else {
        lVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar4 = strlen(lVar5 + 2,auVar6._8_8_,10);
          bVar1 = *(byte *)(lVar5 + 1 + lVar4);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar4 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sScreenHeight = simple_strtol(lVar5 + 2,0,lVar4);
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
    uVar2 = _sTouchHeight | _sTouchWidth << 0x10;
  }
  return uVar2;
}


