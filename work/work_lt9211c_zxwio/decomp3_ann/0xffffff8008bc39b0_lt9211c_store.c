/* lt9211c_store @ 0xffffff8008bc39b0/*lt9211c_store*/ body ffffff8008bc39b0-ffffff8008bc3bef */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong lt9211c_store(undefined8 param_1,undefined8 param_2,char *param_3,ulong param_4)

{
  uint uVar1;
  ulong uVar2;
  undefined8 uVar3;
  ulong uVar4;
  byte abStack_40 [4];
  byte abStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  uVar1 = printk((char *)0xffffff8009a33ab3/*<KERN_3>"%s input char count: %d\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,param_4);
  uVar2 = (ulong)uVar1;
  switch(*param_3) {
  case 'c':
    break;
  case 'r':
    uVar1 = printk((char *)0xffffff8009a3396c/*<KERN_3>"%s +++"*/,0xffffff8009a33975/*"reset_lt9211c"*/);
    uVar2 = (ulong)uVar1;
    is_first_init = 0;
    break;
  case 's':
    printk((char *)0xffffff8009a33adc/*<KERN_3>"%s input char count: %d, 0x%02x\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,param_4,
           (ulong)(((uint)(byte)param_3[2] + (uint)(byte)param_3[1] * 0x10) - 0x330));
    if ((((_g_lt9211c_ctrl == (void *)0x0) ||
         (icci_smbus_write_byte_data(_g_lt9211c_ctrl,0xff,0x85), _g_lt9211c_ctrl == (void *)0x0)) ||
        (icci_smbus_write_byte_data(_g_lt9211c_ctrl,0xc4,'\0'), _g_lt9211c_ctrl == (void *)0x0)) ||
       (icci_smbus_write_byte_data(_g_lt9211c_ctrl,0xc5,param_3[2] + param_3[1] * '\x10' + 0xd0),
       _g_lt9211c_ctrl == (void *)0x0)) {
      uVar2 = 0;
code_r0xffffff8008bc3b38/*lt9211c_store+0x188*/:
      uVar4 = 0;
    }
    else {
      icci_smbus_read_byte_data(_g_lt9211c_ctrl,0xc4,abStack_40);
      uVar2 = (ulong)abStack_40[0];
      if (_g_lt9211c_ctrl == (void *)0x0) goto code_r0xffffff8008bc3b38/*lt9211c_store+0x188*/;
      icci_smbus_read_byte_data(_g_lt9211c_ctrl,0xc5,abStack_3c);
      uVar4 = (ulong)abStack_3c[0];
    }
    uVar1 = printk((char *)0xffffff8009a33aff/*<KERN_3>"TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x "*/,uVar2,uVar4);
    uVar2 = (ulong)uVar1;
    break;
  case 'v':
    if (param_4 < 2) break;
    if (param_4 == 2) {
      uVar1 = (uint)(byte)param_3[1];
code_r0xffffff8008bc3b6c/*lt9211c_store+0x1bc*/:
      uVar1 = uVar1 - 0x30;
    }
    else {
      uVar1 = (byte)param_3[1] - 0x30;
      if (param_4 == 3) {
        uVar1 = (uint)(byte)param_3[2] + uVar1 * 10;
        goto code_r0xffffff8008bc3b6c/*lt9211c_store+0x1bc*/;
      }
    }
    printk((char *)0xffffff8009a33b27/*<KERN_3>"%s user_setting_signal : %d, user_setting_signal_bak : %d\n"*/,0xffffff8009a33ace/*"lt9211c_store"*/,(ulong)(uVar1 & 0xff),0);
    uVar2 = update_lt9211c(param_3,param_4,1);
    if ((int)uVar2 == 0) break;
    printk((char *)0xffffff8009a33b64/*<KERN_3>"==========lt9211c dummy setup and fresh================\n"*/);
    uVar3 = 1;
    goto LAB_ffffff8008bc3bb8;
  default:
    if (*param_3 == '0') {
      uVar2 = Mod_LT9211C_ChipID_Read(uVar2);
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
    uVar2 = update_lt9211c(param_3,param_4,0);
    if ((int)uVar2 != 0) {
      printk((char *)0xffffff8009a33b9f/*<KERN_3>"==========lt9211c setup and fresh================\n"*/);
      uVar3 = 0;
LAB_ffffff8008bc3bb8:
      setup_camera_param(param_3,param_4,uVar3);
      uVar2 = fresh_camera_param();
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar2);
  }
  return param_4;
}


