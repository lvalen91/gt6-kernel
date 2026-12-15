/* zxw_get_touch_initialized @ 0xffffff80088b5c68/*zxw_get_touch_initialized*/ body ffffff80088b5c68-ffffff80088b5e5f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_get_touch_initialized(void)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  long lVar4;
  undefined1 auVar5 [16];
  
  if (_sPrivdata2 != -8) {
    return;
  }
  auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bcded/*"TouchType"*/,&p_zxw_config_buffer);
  lVar3 = auVar5._0_8_ + -2;
  do {
    lVar4 = lVar3;
    bVar1 = *(byte *)(lVar4 + 2);
    lVar3 = lVar4 + 1;
  } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
  if (bVar1 == 0) {
    lVar3 = 0;
  }
  else {
    lVar3 = 10;
    if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
      lVar3 = strlen(lVar4 + 2,auVar5._8_8_,10);
      bVar1 = *(byte *)(lVar4 + 1 + lVar3);
      if (((&_ctype)[bVar1] & 1) != 0) {
        bVar1 = bVar1 + 0x20;
      }
      lVar3 = (ulong)(bVar1 == 0x68) << 4;
    }
  }
  iVar2 = simple_strtol(lVar4 + 2,0,lVar3);
  if (iVar2 == 0) {
    auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bcdf7/*"TouchWidth"*/,&p_zxw_config_buffer);
    lVar3 = auVar5._0_8_ + -2;
    do {
      lVar4 = lVar3;
      bVar1 = *(byte *)(lVar4 + 2);
      lVar3 = lVar4 + 1;
    } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
    if (bVar1 == 0) {
      lVar3 = 0;
    }
    else {
      lVar3 = 10;
      if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
        lVar3 = strlen(lVar4 + 2,auVar5._8_8_,10);
        bVar1 = *(byte *)(lVar4 + 1 + lVar3);
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar3 = (ulong)(bVar1 == 0x68) << 4;
      }
    }
    iVar2 = simple_strtol(lVar4 + 2,0,lVar3);
    if (iVar2 == 0) {
      auVar5 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bce02/*"TouchHeight"*/,&p_zxw_config_buffer);
      lVar3 = auVar5._0_8_ + -2;
      do {
        lVar4 = lVar3;
        bVar1 = *(byte *)(lVar4 + 2);
        lVar3 = lVar4 + 1;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if (bVar1 == 0) {
        lVar3 = 0;
      }
      else {
        lVar3 = 10;
        if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
          lVar3 = strlen(lVar4 + 2,auVar5._8_8_,10);
          bVar1 = *(byte *)(lVar4 + 1 + lVar3);
          if (((&_ctype)[bVar1] & 1) != 0) {
            bVar1 = bVar1 + 0x20;
          }
          lVar3 = (ulong)(bVar1 == 0x68) << 4;
        }
      }
      iVar2 = simple_strtol(lVar4 + 2,0,lVar3);
      _sPrivdata2 = (uint)(iVar2 != 0);
      return;
    }
  }
  _sPrivdata2 = 1;
  return;
}


