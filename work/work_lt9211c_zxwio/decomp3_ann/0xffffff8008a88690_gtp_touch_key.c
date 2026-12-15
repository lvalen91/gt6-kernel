/* gtp_touch_key @ 0xffffff8008a88690/*gtp_touch_key*/ body ffffff8008a88690-ffffff8008a88a7f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong gtp_touch_key(long param_1,ulong param_2,uint param_3,uint param_4,uint param_5,uint param_6)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  
  uVar5 = (ulong)param_6;
  uVar8 = (ulong)param_4;
  uVar6 = (ulong)param_3;
  uVar1 = zxw_get_touch_swap();
  uVar2 = zxw_get_touch_mirror();
  iVar3 = zxw_get_touch_config();
  iVar4 = zxw_get_touch_debug();
  if (iVar4 == 8) {
    printk((char *)0xffffff80099f09ff/*<KERN_3>"Pre ID:%d,  swap_x_y : %d max_x : %d, max_y : %d, X:%d, Y:%d, W:%d\n"*/,param_2 & 0xffffffff,(ulong)uVar1,
           (ulong)*(ushort *)(param_1 + 0x80),(ulong)*(ushort *)(param_1 + 0x82),uVar6,uVar8,
           (ulong)param_5);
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
      uVar5 = input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
    }
    else {
      input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,param_6);
      uVar5 = input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
      if (param_6 != 0) {
        return uVar5;
      }
    }
    if (param_3 == 0xffffffff) {
      uVar5 = setTouchKeyData(0,0xffffffff,0xffffffff);
      _TmpValue = 5;
    }
    else {
      _TmpValue = _TmpValue + 1;
      if (4 < _TmpValue) {
        _TmpValue = 0;
        uVar5 = setTouchKeyData(1,uVar6,uVar8);
      }
    }
    return uVar5;
  }
  if (((param_3 == 0xffffffff) || (param_4 == 0xffffffff)) || (param_5 == 0xffffffff)) {
    if (param_6 == 0 && ((gtp_touch_key_down_status ^ 1) & 1) == 0) {
      gtp_touch_key_down_status = 0;
    }
    input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,uVar5);
    uVar6 = input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,0xffffffff);
    return uVar6;
  }
  if ((param_6 == 0) && (gtp_touch_key_down_status != 1)) {
    gtp_touch_key_down_status = 1;
    setTouchKeyData(1,0xffff,0xffff);
  }
  if (iVar3 == 9) {
    zxw_set_touch_point(param_4 | param_3 << 0x10);
  }
  if (uVar1 == 0) {
    if (uVar2 >= 0x10000) {
      if ((int)param_3 <= (int)(uint)*(ushort *)(param_1 + 0x80)) {
        param_3 = *(ushort *)(param_1 + 0x80) - param_3;
      }
      uVar6 = (ulong)param_3;
    }
    if ((uVar2 & 0xff) == 0) {
      uVar7 = uVar8;
    }
    else {
      if ((int)param_4 <= (int)(uint)*(ushort *)(param_1 + 0x82)) {
        param_4 = *(ushort *)(param_1 + 0x82) - param_4;
      }
      uVar7 = (ulong)param_4;
    }
  }
  else {
    if (uVar2 >= 0x10000) {
      if ((int)param_3 <= (int)(uint)*(ushort *)(param_1 + 0x82)) {
        param_3 = *(ushort *)(param_1 + 0x82) - param_3;
      }
      uVar6 = (ulong)param_3;
    }
    uVar7 = uVar6;
    if ((uVar2 & 0xff) == 0) {
      uVar6 = uVar8;
    }
    else {
      if ((int)param_4 <= (int)(uint)*(ushort *)(param_1 + 0x80)) {
        param_4 = *(ushort *)(param_1 + 0x80) - param_4;
      }
      uVar6 = (ulong)param_4;
    }
  }
  uVar1 = (uint)*(ushort *)(param_1 + 0x80);
  if ((((int)(uint)*(ushort *)(param_1 + 0x80) < (int)uVar6) ||
      ((int)(uint)*(ushort *)(param_1 + 0x82) < (int)uVar7)) &&
     (_TmpValue = _TmpValue + 1, 4 < _TmpValue)) {
    _TmpValue = 0;
    setTouchKeyData(1,uVar6,uVar7);
    uVar1 = (uint)*(ushort *)(param_1 + 0x80);
  }
  if (((int)uVar1 < (int)uVar6) || ((int)(uint)*(ushort *)(param_1 + 0x82) < (int)uVar7)) {
    input_event(*(undefined8 *)(param_1 + 0x10),3,0x34,*(ushort *)(param_1 + 0x82) <= uVar1);
    uVar7 = 0;
    uVar6 = 0;
  }
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x2f,uVar5);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x39,uVar5);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x35,uVar6);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x36,uVar7);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x30,param_5);
  input_event(*(undefined8 *)(param_1 + 0x10),3,0x32,(ulong)param_5);
  uVar8 = zxw_get_touch_debug();
  if ((int)uVar8 == 8) {
    uVar1 = printk((char *)0xffffff80099f0a6e/*<KERN_3>"After ID:%d, X:%d, Y:%d, W:%d\n"*/,uVar5,uVar6,uVar7,(ulong)param_5);
    return (ulong)uVar1;
  }
  return uVar8;
}


