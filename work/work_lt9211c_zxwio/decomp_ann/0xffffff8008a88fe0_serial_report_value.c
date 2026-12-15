/* serial_report_value @ 0xffffff8008a88fe0/*serial_report_value*/ body ffffff8008a88fe0-ffffff8008a890f3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void serial_report_value(undefined4 param_1,uint param_2,uint param_3)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  if ((param_3 & param_2) == 0xffffffff) {
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x2f,param_1);
    uVar1 = 0x39;
    uVar2 = 0xffffffff;
  }
  else {
    if ((int)param_2 < 0) {
      param_2 = 1;
    }
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x2f,param_1);
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x39,param_1);
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x35,param_2);
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x36,param_3);
    input_event(*(undefined8 *)(_g_ts + 0x10),3,0x30,1);
    uVar1 = 0x32;
    uVar2 = 1;
  }
  input_event(*(undefined8 *)(_g_ts + 0x10),3,uVar1,uVar2);
  input_event(*(undefined8 *)(_g_ts + 0x10),0,0,0);
  return;
}


