/* lt9211c_store @ 0xffffff8008bc39b0/*lt9211c_store*/ body ffffff8008bc39b0-ffffff8008bc3bef */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong lt9211c_store(undefined8 param_1,undefined8 param_2,char *param_3,ulong param_4)

{
  int iVar1;
  undefined8 uVar2;
  char cVar3;
  undefined1 auStack_40 [4];
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  printk(0xffffff8009a33ab3/*<KERN_3>"%s input char count: %d\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,param_4);
  switch(*param_3) {
  case 'c':
    break;
  case 'r':
    printk(0xffffff8009a3396c/*<KERN_3>"%s +++"*/,0xffffff8009a33975/*"reset_lt9211c"*/);
    is_first_init = 0;
    break;
  case 's':
    printk(0xffffff8009a33adc/*<KERN_3>"%s input char count: %d, 0x%02x\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,param_4,
           (uint)(byte)param_3[2] + (uint)(byte)param_3[1] * 0x10 + -0x330);
    if ((((_g_lt9211c_ctrl == 0) ||
         (icci_smbus_write_byte_data(_g_lt9211c_ctrl,0xff,0x85), _g_lt9211c_ctrl == 0)) ||
        (icci_smbus_write_byte_data(_g_lt9211c_ctrl,0xc4,0), _g_lt9211c_ctrl == 0)) ||
       (icci_smbus_write_byte_data
                  (_g_lt9211c_ctrl,0xc5,
                   (uint)(byte)param_3[2] + (uint)(byte)param_3[1] * 0x10 + -0x30),
       _g_lt9211c_ctrl == 0)) {
      auStack_40[0] = 0;
code_r0xffffff8008bc3b38/*lt9211c_store+0x188*/:
      auStack_3c[0] = 0;
    }
    else {
      icci_smbus_read_byte_data(_g_lt9211c_ctrl,0xc4,auStack_40);
      if (_g_lt9211c_ctrl == 0) goto code_r0xffffff8008bc3b38/*lt9211c_store+0x188*/;
      icci_smbus_read_byte_data(_g_lt9211c_ctrl,0xc5,auStack_3c);
    }
    printk(0xffffff8009a33aff/*<KERN_3>"TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x "*/,auStack_40[0],auStack_3c[0]);
    break;
  case 'v':
    if (param_4 < 2) break;
    if (param_4 == 2) {
      cVar3 = param_3[1];
code_r0xffffff8008bc3b6c/*lt9211c_store+0x1bc*/:
      cVar3 = cVar3 + -0x30;
    }
    else {
      cVar3 = param_3[1] + -0x30;
      if (param_4 == 3) {
        cVar3 = param_3[2] + cVar3 * '\n';
        goto code_r0xffffff8008bc3b6c/*lt9211c_store+0x1bc*/;
      }
    }
    printk(0xffffff8009a33b27/*<KERN_3>"%s user_setting_signal : %d, user_setting_signal_bak : %d\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,cVar3,0);
    iVar1 = update_lt9211c(param_3,param_4,1);
    if (iVar1 == 0) break;
    printk(0xffffff8009a33b64/*<KERN_3>"==========lt9211c dummy setup and fresh================\n"*/);
    uVar2 = 1;
    goto LAB_ffffff8008bc3bb8;
  default:
    if (*param_3 == '0') {
      Mod_LT9211C_ChipID_Read();
      break;
    }
  case 'd':
  case 'e':
  case 'f':
  case 'g':
  case 'h':
  case 'i':
  case 'j':
  case 'k':
  case 'l':
  case 'm':
  case 'n':
  case 'o':
  case 'p':
  case 'q':
  case 't':
  case 'u':
    iVar1 = update_lt9211c(param_3,param_4,0);
    if (iVar1 != 0) {
      printk(0xffffff8009a33b9f/*<KERN_3>"==========lt9211c setup and fresh================\n"*/);
      uVar2 = 0;
LAB_ffffff8008bc3bb8:
      setup_camera_param(param_3,param_4,uVar2);
      fresh_camera_param();
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_4;
}


