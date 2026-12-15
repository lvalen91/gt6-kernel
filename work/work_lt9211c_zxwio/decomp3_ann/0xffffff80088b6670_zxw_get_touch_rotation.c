/* zxw_get_touch_rotation @ 0xffffff80088b6670/*zxw_get_touch_rotation*/ body ffffff80088b6670-ffffff80088b68af */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int zxw_get_touch_rotation(void)

{
  int iVar1;
  byte bVar2;
  long lVar3;
  ulong uVar4;
  long lVar5;
  uint uVar6;
  long lVar7;
  
  lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce48/*"isLandScreen"*/,&p_zxw_config_buffer);
  lVar3 = lVar3 + -2;
  do {
    lVar5 = lVar3;
    bVar2 = *(byte *)(lVar5 + 2);
    lVar3 = lVar5 + 1;
  } while (((byte)(&_ctype)[bVar2] >> 5 & 1) != 0);
  if (bVar2 == 0) {
    uVar6 = 0;
  }
  else {
    uVar6 = 10;
    if ((bVar2 != 0x2b) && (bVar2 != 0x2d)) {
      uVar4 = strlen((char *)(lVar5 + 2));
      bVar2 = *(byte *)(lVar5 + 1 + uVar4);
      if (((&_ctype)[bVar2] & 1) != 0) {
        bVar2 = bVar2 + 0x20;
      }
      uVar6 = (uint)(bVar2 == 0x68) << 4;
    }
  }
  lVar3 = simple_strtol((char *)(lVar5 + 2),(char **)0x0,uVar6);
  if (_sRotation == -8) {
    lVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce55/*"ScreenRotation"*/,&p_zxw_config_buffer);
    lVar5 = lVar5 + -2;
    do {
      lVar7 = lVar5;
      bVar2 = *(byte *)(lVar7 + 2);
      lVar5 = lVar7 + 1;
    } while (((byte)(&_ctype)[bVar2] >> 5 & 1) != 0);
    if (bVar2 == 0) {
      uVar6 = 0;
    }
    else {
      uVar6 = 10;
      if ((bVar2 != 0x2b) && (bVar2 != 0x2d)) {
        uVar4 = strlen((char *)(lVar7 + 2));
        bVar2 = *(byte *)(lVar7 + 1 + uVar4);
        if (((&_ctype)[bVar2] & 1) != 0) {
          bVar2 = bVar2 + 0x20;
        }
        uVar6 = (uint)(bVar2 == 0x68) << 4;
      }
    }
    lVar5 = simple_strtol((char *)(lVar7 + 2),(char **)0x0,uVar6);
    _sRotation = ((int)lVar5 / 0x5a) % 4;
  }
  if (_sRotEnable == -8) {
    lVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce64/*"rotation_support"*/,&p_zxw_config_buffer);
    lVar5 = lVar5 + -2;
    do {
      lVar7 = lVar5;
      bVar2 = *(byte *)(lVar7 + 2);
      lVar5 = lVar7 + 1;
    } while (((byte)(&_ctype)[bVar2] >> 5 & 1) != 0);
    if (bVar2 == 0) {
      uVar6 = 0;
    }
    else {
      uVar6 = 10;
      if ((bVar2 != 0x2b) && (bVar2 != 0x2d)) {
        uVar4 = strlen((char *)(lVar7 + 2));
        bVar2 = *(byte *)(lVar7 + 1 + uVar4);
        if (((&_ctype)[bVar2] & 1) != 0) {
          bVar2 = bVar2 + 0x20;
        }
        uVar6 = (uint)(bVar2 == 0x68) << 4;
      }
    }
    lVar5 = simple_strtol((char *)(lVar7 + 2),(char **)0x0,uVar6);
    _sRotEnable = (int)lVar5;
  }
  iVar1 = _sRotation;
  if (_sRotEnable != 1 || (int)lVar3 == 0) {
    iVar1 = 0;
  }
  return iVar1;
}


