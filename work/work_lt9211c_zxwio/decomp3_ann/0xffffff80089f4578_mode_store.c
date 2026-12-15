/* mode_store @ 0xffffff80089f4578/*mode_store*/ body ffffff80089f4578-ffffff80089f460b */

undefined8 mode_store(long param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  ulong uVar1;
  long lVar2;
  
  lVar2 = *(long *)(param_1 + 0x98);
  uVar1 = sysfs_streq(param_3,0xffffff80099e5cad/*"peripheral"*/);
  if ((uVar1 & 1) == 0) {
    uVar1 = sysfs_streq(param_3,0xffffff80099ec408/*"host"*/);
    *(undefined1 *)(lVar2 + 0x37c) = 0;
    if ((uVar1 & 1) == 0) {
      *(undefined4 *)(lVar2 + 0x380) = 1;
    }
    else {
      *(undefined4 *)(lVar2 + 0x380) = 0;
      set_usb_hub_switch(1);
    }
  }
  else {
    *(undefined1 *)(lVar2 + 0x37c) = 1;
    *(undefined4 *)(lVar2 + 0x380) = 1;
    set_usb_hub_switch(0);
  }
  dwc3_ext_event_notify(lVar2);
  return param_4;
}


