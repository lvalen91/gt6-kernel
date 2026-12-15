/* zxw_debug_init @ 0xffffff8008084538/*zxw_debug_init*/ body ffffff8008084538-ffffff80080845c3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int zxw_debug_init(undefined8 param_1)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  
  lVar3 = strstr(param_1,0xffffff80098e642c/*"ZXWNoDebug"*/);
  if (lVar3 == 0) {
    iVar2 = printk((char *)0xffffff80098e646f/*"==========zxw_debug_init CAN'T find ZXWNoDebug option in : %s"*/,param_1);
  }
  else {
    uVar4 = strlen((char *)0xffffff80098e6437/*"ZXWNoDebug="*/);
    bVar1 = *(byte *)(lVar3 + uVar4);
    iVar2 = printk((char *)0xffffff80098e6443/*"==========zxw_debug_init:%c===============\n"*/,(ulong)bVar1);
    if (bVar1 == 0x31) {
      _zxw_no_debug = 1;
    }
    else if (bVar1 == 0x30) {
      _zxw_no_debug = 0;
    }
  }
  return iVar2;
}


