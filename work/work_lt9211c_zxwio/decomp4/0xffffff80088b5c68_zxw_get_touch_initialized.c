/* zxw_get_touch_initialized @ 0xffffff80088b5c68 body ffffff80088b5c68-ffffff80088b5e5f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_get_touch_initialized(void)

{
  byte bVar1;
  long lVar2;
  ulong uVar3;
  uint uVar4;
  long lVar5;
  
  if (_sPrivdata2 != -8) {
    return;
  }
  lVar2 = GetIniKeyString(0xffffff80099971bf,0xffffff80099bcded,&p_zxw_config_buffer);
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
  if ((int)lVar2 == 0) {
    lVar2 = GetIniKeyString(0xffffff80099971bf,0xffffff80099bcdf7,&p_zxw_config_buffer);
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
    if ((int)lVar2 == 0) {
      lVar2 = GetIniKeyString(0xffffff80099971bf,0xffffff80099bce02,&p_zxw_config_buffer);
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
      _sPrivdata2 = (uint)((int)lVar2 != 0);
      return;
    }
  }
  _sPrivdata2 = 1;
  return;
}


