/* zxw_get_touch_type @ 0xffffff80088b6578/*zxw_get_touch_type*/ body ffffff80088b6578-ffffff80088b664b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_get_touch_type(void)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  uint base;
  long lVar5;
  
  iVar2 = zxw_get_touch_initialized();
  if (iVar2 == 0) {
    _touch_type = 1;
  }
  else {
    if (_touch_type != 0) {
      return;
    }
    lVar3 = GetIniKeyString(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099bcded/*"TouchType"*/,&p_zxw_config_buffer);
    lVar3 = lVar3 + -2;
    do {
      lVar5 = lVar3;
      bVar1 = *(byte *)(lVar5 + 2);
      lVar3 = lVar5 + 1;
    } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
    if (bVar1 == 0) {
      base = 0;
    }
    else {
      base = 10;
      if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
        uVar4 = strlen((char *)(lVar5 + 2));
        bVar1 = *(byte *)(lVar5 + 1 + uVar4);
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        base = (uint)(bVar1 == 0x68) << 4;
      }
    }
    lVar3 = simple_strtol((char *)(lVar5 + 2),(char **)0x0,base);
    _touch_type = (int)lVar3;
  }
  return;
}


