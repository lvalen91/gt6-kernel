/* xs9922b_store @ 0xffffff8008bb99d0/*xs9922b_store*/ body ffffff8008bb99d0-ffffff8008bb9bd3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 xs9922b_store(ulong param_1,undefined8 param_2,char *param_3,undefined8 param_4)

{
  byte bVar1;
  uint uVar2;
  undefined8 uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  undefined1 auStack_2c [4];
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  switch(*param_3) {
  case '0':
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x40f0,auStack_2c);
    uVar3 = 0x40f1;
    goto code_r0xffffff8008bb9ab8/*xs9922b_store+0xe8*/;
  case '1':
    reset_camera2();
    uVar2 = printk((char *)0xffffff8009a32018/*<KERN_3>"======init_sensor_xs9922b= write RESET_REG_ARRAY\n"*/);
    param_1 = (ulong)uVar2;
    break;
  case '2':
    printk((char *)0xffffff8009a3204c/*<KERN_3>"======init_sensor_xs9922b= write INIT0_REG_ARRAY\n"*/);
    param_1 = xs9922b_i2c_write_array(&INIT0_REG_ARRAY,_g_xs9922b_ctrl);
    break;
  case '3':
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x1000,auStack_2c);
    uVar3 = 0x1e10;
code_r0xffffff8008bb9ab8/*xs9922b_store+0xe8*/:
    param_1 = xs9922b_read_byte_data(_g_xs9922b_ctrl,uVar3,auStack_2c);
    break;
  default:
    if (*param_3 == 'r') {
      bVar1 = param_3[1];
      uVar2 = bVar1 - 0x30;
      if (9 < uVar2) {
        uVar4 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar2 = uVar4 - 0x57;
        }
        else {
          uVar2 = uVar4 - 0x37;
          if (0x19 < uVar4 - 0x41) {
            uVar2 = 0;
          }
        }
      }
      bVar1 = param_3[2];
      uVar4 = bVar1 - 0x30;
      if (9 < uVar4) {
        uVar5 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar4 = uVar5 - 0x57;
        }
        else {
          uVar4 = uVar5 - 0x37;
          if (0x19 < uVar5 - 0x41) {
            uVar4 = 0;
          }
        }
      }
      bVar1 = param_3[3];
      uVar5 = bVar1 - 0x30;
      if (9 < uVar5) {
        uVar6 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar5 = uVar6 - 0x57;
        }
        else {
          uVar5 = uVar6 - 0x37;
          if (0x19 < uVar6 - 0x41) {
            uVar5 = 0;
          }
        }
      }
      bVar1 = param_3[4];
      uVar6 = bVar1 - 0x30;
      if (9 < uVar6) {
        uVar7 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar6 = uVar7 - 0x57;
        }
        else {
          uVar6 = uVar7 - 0x37;
          if (0x19 < uVar7 - 0x41) {
            uVar6 = 0;
          }
        }
      }
      uVar6 = uVar2 * 0x1000 + uVar4 * 0x100 + uVar5 * 0x10 + uVar6;
      xs9922b_read_byte_data(_g_xs9922b_ctrl,uVar6,auStack_2c);
      uVar2 = printk((char *)0xffffff8009a32080/*<KERN_3>" sensor_xs9922b read reg:%x, data:%x\n"*/,(ulong)(uVar6 & 0xffff),auStack_2c);
      param_1 = (ulong)uVar2;
    }
  }
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(param_1);
  }
  return param_4;
}


