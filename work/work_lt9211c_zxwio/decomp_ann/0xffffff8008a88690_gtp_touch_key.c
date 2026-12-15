/* gtp_touch_key @ 0xffffff8008a88690/*gtp_touch_key*/ body ffffff8008a88690-ffffff8008a88a7f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void gtp_touch_key(long param_1,undefined4 param_2,uint param_3,uint param_4,int param_5,int param_6
                  )

{
  int iVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  uint uVar5;
  
  iVar1 = zxw_get_touch_swap();
  uVar2 = zxw_get_touch_mirror();
  iVar3 = zxw_get_touch_config();
  iVar4 = zxw_get_touch_debug();
  if (iVar4 == 8) {
    printk(0xffffff80099f09ff/*<KERN_3>"Pre ID:%d,  swap_x_y : %d max_x : %d, max_y : %d, X:%d, Y:%d, W:%d\n"*/,param_2,iVar1,*(undefined2 *)(param_1 + 0x80),
           *(undefined2 *)(param_1 + 0x82),param_3,param_4,param_5);
  }
  iVar4 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  if ((((iVar4 == 0x50) &&
       ((((int)(param_4 | param_3) < 0 || ((int)(uint)*(ushort *)(param_1 + 0x82) < (int)param_3))
        || ((int)(uint)*(ushort *)(param_1 + 0x80) < (int)param_4)))) ||
      ((int)(param_4 | param_3) < 0)) ||
     ((((int)(uint)*(ushort *)(param_1 + 0x82) < (int)param_3 &&
       ((int)(uint)*(ushort *)(param_1 + 0x80) < (int)param_3)) ||
      (((int)(uint)*(ushort *)(param_1 + 0x82) < (int)param_4 &&
       ((int)(uint)*(ushort *)(param_1 + 0x80) < (int)param_4)))))) {
    if ((param_6 == 0) && (gtp_touch_key_down_status != 0)) {
      gtp_touch_key_down_status = 0;
      input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,0);
      input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
    }
    else {
      input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,param_6);
      input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
      if (param_6 != 0) {
        return;
      }
    }
    if (param_3 == 0xffffffff) {
      setTouchKeyData(0,0xffffffff,0xffffffff);
      _TmpValue = 5;
    }
    else {
      _TmpValue = _TmpValue + 1;
      if (4 < _TmpValue) {
        _TmpValue = 0;
        setTouchKeyData(1,param_3,param_4);
      }
    }
    return;
  }
  if (((param_3 == 0xffffffff) || (param_4 == 0xffffffff)) || (param_5 == -1)) {
    if (param_6 == 0 && ((gtp_touch_key_down_status ^ 1) & 1) == 0) {
      gtp_touch_key_down_status = 0;
    }
    input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,param_6);
    input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
    return;
  }
  if ((param_6 == 0) && (gtp_touch_key_down_status != 1)) {
    gtp_touch_key_down_status = 1;
    setTouchKeyData(1,0xffff,0xffff);
  }
  if (iVar3 == 9) {
    zxw_set_touch_point(param_4 | param_3 << 0x10);
  }
  if (iVar1 == 0) {
    if (uVar2 < 0x10000) {
      uVar5 = param_3;
    }
    else {
      if ((int)param_3 <= (int)(uint)*(ushort *)(param_1 + 0x80)) {
        param_3 = *(ushort *)(param_1 + 0x80) - param_3;
      }
      uVar5 = param_3;
    }
    if ((uVar2 & 0xff) != 0) {
      if ((int)param_4 <= (int)(uint)*(ushort *)(param_1 + 0x82)) {
        param_4 = *(ushort *)(param_1 + 0x82) - param_4;
      }
    }
  }
  else {
    if (uVar2 >= 0x10000) {
      if ((int)param_3 <= (int)(uint)*(ushort *)(param_1 + 0x82)) {
        param_3 = *(ushort *)(param_1 + 0x82) - param_3;
      }
    }
    if ((uVar2 & 0xff) == 0) {
      uVar5 = param_4;
      param_4 = param_3;
    }
    else {
      if ((int)param_4 <= (int)(uint)*(ushort *)(param_1 + 0x80)) {
        param_4 = *(ushort *)(param_1 + 0x80) - param_4;
      }
      uVar5 = param_4;
      param_4 = param_3;
    }
  }
  uVar2 = (uint)*(ushort *)(param_1 + 0x80);
  if ((((int)(uint)*(ushort *)(param_1 + 0x80) < (int)uVar5) ||
      ((int)(uint)*(ushort *)(param_1 + 0x82) < (int)param_4)) &&
     (_TmpValue = _TmpValue + 1, 4 < _TmpValue)) {
    _TmpValue = 0;
    setTouchKeyData(1,uVar5,param_4);
    uVar2 = (uint)*(ushort *)(param_1 + 0x80);
  }
  if (((int)uVar2 < (int)uVar5) || ((int)(uint)*(ushort *)(param_1 + 0x82) < (int)param_4)) {
    input_event(*(undefined8 *)(param_1 + 0x10),3,0x34,*(ushort *)(param_1 + 0x82) <= uVar2);
    param_4 = 0;
    uVar5 = 0;
  }
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,param_6);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,param_6);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x35,uVar5);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x36,param_4);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x30,param_5);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x32,param_5);
  iVar1 = zxw_get_touch_debug();
  if (iVar1 == 8) {
    printk(0xffffff80099f0a6e/*<KERN_3>"After ID:%d, X:%d, Y:%d, W:%d\n"*/,param_6,uVar5,param_4,param_5);
    return;
  }
  return;
}


