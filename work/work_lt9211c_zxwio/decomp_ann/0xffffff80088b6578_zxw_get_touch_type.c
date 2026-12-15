/* zxw_get_touch_type @ 0xffffff80088b6578/*zxw_get_touch_type*/ body ffffff80088b6578-ffffff80088b664b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_get_touch_type(void)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  long lVar4;
  undefined1 auVar5 [16];
  
  iVar2 = zxw_get_touch_initialized();
  if (iVar2 == 0) {
    _touch_type = 1;
  }
  else {
    if (_touch_type != 0) {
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
    _touch_type = simple_strtol(lVar4 + 2,0,lVar3);
  }
  return;
}


