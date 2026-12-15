/* zxw_debug_init @ 0xffffff8008084538 body ffffff8008084538-ffffff80080845c3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void zxw_debug_init(undefined8 param_1)

{
  char cVar1;
  long lVar2;
  long lVar3;
  
  lVar2 = strstr(param_1,0xffffff80098e642c);
  if (lVar2 == 0) {
    printk(0xffffff80098e646f,param_1);
  }
  else {
    lVar3 = strlen(0xffffff80098e6437);
    cVar1 = *(char *)(lVar2 + lVar3);
    printk(0xffffff80098e6443,cVar1);
    if (cVar1 == '1') {
      _zxw_no_debug = 1;
    }
    else if (cVar1 == '0') {
      _zxw_no_debug = 0;
    }
  }
  return;
}


