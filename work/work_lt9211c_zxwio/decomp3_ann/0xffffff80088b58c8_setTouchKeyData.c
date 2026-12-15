/* setTouchKeyData @ 0xffffff80088b58c8/*setTouchKeyData*/ body ffffff80088b58c8-ffffff80088b594f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void setTouchKeyData(uint param_1,int param_2,uint param_3)

{
  if ((param_1 == 0) && ((int)_touchkey_value < 0)) {
    return;
  }
  _touchkey_value = _touchkey_value | 0x80000000;
  if (param_1 != 0) {
    _touchkey_value = param_3 | param_2 << 0x10;
  }
  if (_touch_debug == 8) {
    printk((char *)0xffffff80099bcdaa/*<KERN_3>"state=%d tmp_X=%d tmp_Y=%d 0x%x\n"*/,(ulong)param_1);
  }
  _touchkey_state = 1;
  __wake_up_sync(&get_key_value,1,1);
  return;
}


