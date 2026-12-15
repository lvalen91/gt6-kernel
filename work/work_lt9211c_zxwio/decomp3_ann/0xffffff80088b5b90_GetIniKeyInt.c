/* GetIniKeyInt @ 0xffffff80088b5b90/*GetIniKeyInt*/ body ffffff80088b5b90-ffffff80088b5c33 */

void GetIniKeyInt(undefined8 param_1,undefined8 param_2)

{
  byte bVar1;
  long lVar2;
  ulong uVar3;
  uint base;
  long lVar4;
  
  lVar2 = GetIniKeyString(param_1,param_2,&p_zxw_config_buffer);
  lVar2 = lVar2 + -2;
  do {
    lVar4 = lVar2;
    bVar1 = *(byte *)(lVar4 + 2);
    lVar2 = lVar4 + 1;
  } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
  if (bVar1 == 0) {
    base = 0;
  }
  else {
    base = 10;
    if ((bVar1 != 0x2b) && (bVar1 != 0x2d)) {
      uVar3 = strlen((char *)(lVar4 + 2));
      bVar1 = *(byte *)(lVar4 + 1 + uVar3);
      if (((&_ctype)[bVar1] & 1) != 0) {
        bVar1 = bVar1 + 0x20;
      }
      base = (uint)(bVar1 == 0x68) << 4;
    }
  }
  simple_strtol((char *)(lVar4 + 2),(char **)0x0,base);
  return;
}


