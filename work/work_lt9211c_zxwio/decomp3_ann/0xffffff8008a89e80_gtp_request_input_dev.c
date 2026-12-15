/* gtp_request_input_dev @ 0xffffff8008a89e80/*gtp_request_input_dev*/ body ffffff8008a89e80-ffffff8008a8a05f */

undefined8 gtp_request_input_dev(long param_1,long param_2)

{
  char cVar1;
  long lVar2;
  undefined8 uVar3;
  
  lVar2 = devm_input_allocate_device(param_1 + 0x20);
  *(long *)(param_2 + 0x10) = lVar2;
  if (lVar2 == 0) {
    printk((char *)0xffffff80099f0db2/*"<<-GTP-ERROR->> Failed to allocate input device.\n"*/);
    uVar3 = 0xf4;
  }
  else {
    *(undefined8 *)(lVar2 + 0x28) = 0xb;
    input_mt_init_slots(*(undefined8 *)(param_2 + 0x10),0x10,0);
    *(ulong *)(*(long *)(param_2 + 0x10) + 0x20) = *(ulong *)(*(long *)(param_2 + 0x10) + 0x20) | 2;
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x35,0,*(undefined2 *)(param_2 + 0x80),0,0)
    ;
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x36,0,*(undefined2 *)(param_2 + 0x82),0,0)
    ;
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x32,0,0xff,0,0);
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x30,0,0xff,0,0);
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x39,0,0xff,0,0);
    input_set_abs_params(*(undefined8 *)(param_2 + 0x10),0x34,0,1,0,0);
    uVar3 = zxw_get_touch_dev_name();
    **(undefined8 **)(param_2 + 0x10) = uVar3;
    *(undefined8 *)(*(long *)(param_2 + 0x10) + 8) = 0xffffff80099f0de4/*"input/ts"*/;
    *(undefined2 *)(*(long *)(param_2 + 0x10) + 0x18) = 0x18;
    *(undefined2 *)(*(long *)(param_2 + 0x10) + 0x1a) = 0xdead;
    *(undefined2 *)(*(long *)(param_2 + 0x10) + 0x1c) = 0xbeef;
    *(undefined2 *)(*(long *)(param_2 + 0x10) + 0x1e) = 0x28bb;
    cVar1 = input_register_device(*(undefined8 *)(param_2 + 0x10));
    if (cVar1 == '\0') {
      *(code **)(param_2 + 0xa8) = goodix_ts_early_suspend;
      *(code **)(param_2 + 0xb0) = goodix_ts_early_resume;
      memset((void *)(param_2 + 0x90),0,0x18);
      *(code **)(param_2 + 0x90) = gsl_drm_notifier_callback;
      __mutex_init(param_2 + 0xb8,0xffffff80099f0ece/*"&tp->ops_lock"*/,&tp_register_fb___key);
      msm_drm_register_client((void *)(param_2 + 0x90));
      uVar3 = 0;
    }
    else {
      printk((char *)0xffffff80099f0ded/*"<<-GTP-ERROR->> Register %s input device failed\n"*/,**(undefined8 **)(param_2 + 0x10));
      uVar3 = 0xed;
    }
  }
  return uVar3;
}


