/* zxw_get_touch_rotation @ 0xffffff80088b6670/*zxw_get_touch_rotation*/ body ffffff80088b6670-ffffff80088b68af */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int zxw_get_touch_rotation(void)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  long lVar4;
  long lVar5;
  undefined1 auVar6 [16];
  
  auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce48/*"isLandScreen"*/,&p_zxw_config_buffer);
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
  iVar2 = simple_strtol(lVar5 + 2,0,lVar4);
  if (_sRotation == -8) {
    auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce55/*"ScreenRotation"*/,&p_zxw_config_buffer);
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
    iVar3 = simple_strtol(lVar5 + 2,0,lVar4);
    _sRotation = (iVar3 / 0x5a) % 4;
  }
  if (_sRotEnable == -8) {
    auVar6 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce64/*"rotation_support"*/,&p_zxw_config_buffer);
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
    _sRotEnable = simple_strtol(lVar5 + 2,0,lVar4);
  }
  iVar3 = _sRotation;
  if (_sRotEnable != 1 || iVar2 == 0) {
    iVar3 = 0;
  }
  return iVar3;
}


