/* zxw_get_touch_mirror @ 0xffffff80088b5f70/*zxw_get_touch_mirror*/ body ffffff80088b5f70-ffffff80088b6203 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_mirror(void)

{
  byte bVar1;
  long lVar2;
  uint uVar3;
  long lVar4;
  undefined1 auVar5 [16];
  
  if (_touch_config == 9) {
    uVar3 = 0;
  }
  else {
    if (_sTouchMirrorWidth == -8) {
      auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce18/*"TouchMirrorWidth"*/,&p_zxw_config_buffer);
      lVar2 = auVar5._0_8_ + -2;
      do {
        lVar4 = lVar2;
        bVar1 = *(byte *)(lVar4 + 2);
        lVar2 = lVar4 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar2 = 0;
      }
      else {
        lVar2 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar2 = strlen(lVar4 + 2,auVar5._8_8_,10);
          bVar1 = *(byte *)(lVar4 + 1 + lVar2);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar2 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sTouchMirrorWidth = simple_strtol(lVar4 + 2,0,lVar2);
    }
    if (_sTouchMirrorHeight == -8) {
      auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce29/*"TouchMirrorHeight"*/,&p_zxw_config_buffer);
      lVar2 = auVar5._0_8_ + -2;
      do {
        lVar4 = lVar2;
        bVar1 = *(byte *)(lVar4 + 2);
        lVar2 = lVar4 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar2 = 0;
      }
      else {
        lVar2 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar2 = strlen(lVar4 + 2,auVar5._8_8_,10);
          bVar1 = *(byte *)(lVar4 + 1 + lVar2);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar2 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sTouchMirrorHeight = simple_strtol(lVar4 + 2,0,lVar2);
    }
    if (_sScreenOrigin == -8) {
      auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce3b/*"ScreenOrigin"*/,&p_zxw_config_buffer);
      lVar2 = auVar5._0_8_ + -2;
      do {
        lVar4 = lVar2;
        bVar1 = *(byte *)(lVar4 + 2);
        lVar2 = lVar4 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar2 = 0;
      }
      else {
        lVar2 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar2 = strlen(lVar4 + 2,auVar5._8_8_,10);
          bVar1 = *(byte *)(lVar4 + 1 + lVar2);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar2 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      _sScreenOrigin = simple_strtol(lVar4 + 2,0,lVar2);
    }
    uVar3 = 0x10000;
    if ((_sScreenOrigin == 1) == (_sTouchMirrorWidth == 0 && (_touch_config | 6) == 7)) {
      uVar3 = 0;
    }
    uVar3 = uVar3 | (_sScreenOrigin == 1) != (_sTouchMirrorHeight == 0 && (_touch_config | 5) == 7);
  }
  return uVar3;
}


