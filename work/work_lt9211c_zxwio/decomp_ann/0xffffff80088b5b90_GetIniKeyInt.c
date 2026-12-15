/* GetIniKeyInt @ 0xffffff80088b5b90/*GetIniKeyInt*/ body ffffff80088b5b90-ffffff80088b5c33 */

void GetIniKeyInt(undefined8 param_1,undefined8 param_2)

{
  byte bVar1;
  long lVar2;
  long lVar3;
  undefined1 auVar4 [16];
  
  auVar4 = GetIniKeyString(param_1,param_2,&p_zxw_config_buffer);
  lVar2 = auVar4._0_8_ + -2;
  do {
    lVar3 = lVar2;
    bVar1 = *(byte *)(lVar3 + 2);
    lVar2 = lVar3 + 1;
  } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
  if (bVar1 == 0) {
    lVar2 = 0;
  }
  else {
    lVar2 = 10;
    if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
      lVar2 = strlen(lVar3 + 2,auVar4._8_8_,10);
      bVar1 = *(byte *)(lVar3 + 1 + lVar2);
      if (((&_ctype)[bVar1] & 1) != 0) {
        bVar1 = bVar1 + 0x20;
      }
      lVar2 = (ulong)(bVar1 == 0x68) << 4;
    }
  }
  simple_strtol(lVar3 + 2,0,lVar2);
  return;
}


