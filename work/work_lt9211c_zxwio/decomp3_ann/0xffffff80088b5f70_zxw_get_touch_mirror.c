/* zxw_get_touch_mirror @ 0xffffff80088b5f70/*zxw_get_touch_mirror*/ body ffffff80088b5f70-ffffff80088b6203 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint zxw_get_touch_mirror(void)

{
  byte bVar1;
  long lVar2;
  ulong uVar3;
  uint uVar4;
  long lVar5;
  
  if (_touch_config == 9) {
    uVar4 = 0;
  }
  else {
    if (_sTouchMirrorWidth == -8) {
      lVar2 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce18/*"TouchMirrorWidth"*/,&p_zxw_config_buffer);
      lVar2 = lVar2 + -2;
      do {
        lVar5 = lVar2;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar2 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar4 = 0;
      }
      else {
        uVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar3 = strlen((char *)(lVar5 + 2));
          bVar1 = *(byte *)(lVar5 + 1 + uVar3);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar4 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar2 = simple_strtol((char *)(lVar5 + 2),(char **)0x0,uVar4);
      _sTouchMirrorWidth = (int)lVar2;
    }
    if (_sTouchMirrorHeight == -8) {
      lVar2 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce29/*"TouchMirrorHeight"*/,&p_zxw_config_buffer);
      lVar2 = lVar2 + -2;
      do {
        lVar5 = lVar2;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar2 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar4 = 0;
      }
      else {
        uVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar3 = strlen((char *)(lVar5 + 2));
          bVar1 = *(byte *)(lVar5 + 1 + uVar3);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar4 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar2 = simple_strtol((char *)(lVar5 + 2),(char **)0x0,uVar4);
      _sTouchMirrorHeight = (int)lVar2;
    }
    if (_sScreenOrigin == -8) {
      lVar2 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce3b/*"ScreenOrigin"*/,&p_zxw_config_buffer);
      lVar2 = lVar2 + -2;
      do {
        lVar5 = lVar2;
        bVar1 = *(byte *)(lVar5 + 2);
        lVar2 = lVar5 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        uVar4 = 0;
      }
      else {
        uVar4 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          uVar3 = strlen((char *)(lVar5 + 2));
          bVar1 = *(byte *)(lVar5 + 1 + uVar3);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          uVar4 = (uint)(bVar1 == 0x68) << 4;
        }
      }
      lVar2 = simple_strtol((char *)(lVar5 + 2),(char **)0x0,uVar4);
      _sScreenOrigin = (int)lVar2;
    }
    uVar4 = 0x10000;
    if ((_sScreenOrigin == 1) == (_sTouchMirrorWidth == 0 && (_touch_config | 6) == 7)) {
      uVar4 = 0;
    }
    uVar4 = uVar4 | (_sScreenOrigin == 1) != (_sTouchMirrorHeight == 0 && (_touch_config | 5) == 7);
  }
  return uVar4;
}


