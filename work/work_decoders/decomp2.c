/////// ffffff8008bb1560 reset_pr2000 body=ffffff8008bb1560-ffffff8008bb1560

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void reset_pr2000(void)

{
  undefined8 uVar1;
  
  printk(0xffffff8009a30f16);
  if (0 < _pr2000_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
    msleep(0x32);
    uVar1 = gpio_to_desc(_pr2000_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,0);
    msleep(100);
    uVar1 = gpio_to_desc(_pr2000_reset_gpio);
    gpiod_set_raw_value_cansleep(uVar1,1);
    msleep(0x32);
    printk(0xffffff8009a30f2b);
  }
  _signal_value = 0;
  _last_valid_signal = 0;
  user_setting_signal = 0;
  user_setting_signal_bak = 0;
  is_first_init = 0;
  return;
}


/////// ffffff8008bb1610 pr2000_read_btye body=ffffff8008bb1610-ffffff8008bb1610

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 pr2000_read_btye(uint param_1,undefined1 *param_2)

{
  undefined4 uVar1;
  
  mutex_lock(&i2c_operation);
  uVar1 = icci_smbus_read_byte_data(_g_ctrl,param_1,param_2);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,param_1 & 0xff,*param_2);
  }
  return uVar1;
}


/////// ffffff8008bb1690 pr2000_write_byte body=ffffff8008bb1690-ffffff8008bb1690

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined4 pr2000_write_byte(undefined4 param_1,undefined4 param_2)

{
  undefined4 uVar1;
  
  mutex_lock(&i2c_operation);
  uVar1 = icci_smbus_write_byte_data(_g_ctrl,param_1,param_2);
  mutex_unlock(&i2c_operation);
  return uVar1;
}


/////// ffffff8008bb16f0 char2hex body=ffffff8008bb16f0-ffffff8008bb16f0

int char2hex(byte param_1)

{
  uint uVar1;
  int iVar2;
  
  uVar1 = (uint)param_1;
  if ((byte)(param_1 - 0x30) < 10) {
    return uVar1 - 0x30;
  }
  if ((byte)(param_1 + 0x9f) < 6) {
    return uVar1 - 0x57;
  }
  iVar2 = uVar1 - 0x37;
  if (0x19 < (byte)(param_1 + 0xbf)) {
    iVar2 = 0;
  }
  return iVar2;
}


/////// ffffff8008bb1748 read_cbsh body=ffffff8008bb1748-ffffff8008bb1748

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void read_cbsh(void)

{
  uint uVar1;
  uint uStack_2c;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  if (_g_ctrl == 0) {
    uVar1 = 0;
  }
  else {
    mutex_lock(&i2c_operation);
    icci_smbus_write_byte_data(_g_ctrl,0xff,1);
    mutex_unlock(&i2c_operation);
    icci_smbus_read_bytes_data(_g_ctrl,0x20,&uStack_2c,4);
    uVar1 = (uStack_2c & 0xff00ff00) >> 8 | (uStack_2c & 0xff00ff) << 8;
    uVar1 = uVar1 >> 0x10 | uVar1 << 0x10;
  }
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar1);
  }
  return;
}


/////// ffffff8008bb17e8 write_cbsh body=ffffff8008bb17e8-ffffff8008bb17e8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void write_cbsh(undefined8 param_1)

{
  undefined2 uStack_28;
  undefined1 uStack_26;
  undefined1 uStack_25;
  undefined1 uStack_24;
  undefined1 uStack_23;
  undefined1 uStack_22;
  undefined1 uStack_21;
  undefined1 uStack_20;
  undefined1 uStack_1f;
  undefined2 uStack_1e;
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  uStack_28 = 0x1ff;
  uStack_26 = 0x20;
  uStack_24 = 0x21;
  uStack_25 = (undefined1)((ulong)param_1 >> 0x18);
  uStack_23 = (undefined1)((ulong)param_1 >> 0x10);
  uStack_20 = 0x23;
  uStack_22 = 0x22;
  uStack_21 = (undefined1)((ulong)param_1 >> 8);
  uStack_1f = (undefined1)param_1;
  uStack_1e = 0xffff;
  if (((int)param_1 != 0) && (_g_ctrl != 0)) {
    i2c_write_array(&uStack_28);
  }
  if (___stack_chk_guard != lStack_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb1888 i2c_write_array body=ffffff8008bb1888-ffffff8008bb1888

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void i2c_write_array(long param_1)

{
  byte bVar1;
  int iVar2;
  long lVar3;
  uint uVar4;
  uint uVar5;
  ulong uVar6;
  ushort *puVar7;
  byte *pbVar8;
  long lStack_50;
  undefined2 uStack_48;
  undefined8 uStack_44;
  undefined2 uStack_3c;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (_g_ctrl != 0) {
    uVar4 = 0;
    uVar6 = 0;
    while( true ) {
      uVar5 = (uint)uVar6;
      if ((*(char *)(param_1 + (-(uVar6 >> 0x1f) & 0xfffffffe00000000 | uVar6 << 1)) == -1) &&
         (*(char *)(param_1 + (long)(int)uVar5 * 2 + 1) == -1)) break;
      uVar6 = (ulong)(uVar5 + 1);
      uVar4 = uVar4 + 8;
    }
    uStack_48 = (undefined2)uVar6;
    lVar3 = __kmalloc(uVar4 & 0x7fff8,0x14080c0);
    if (lVar3 == 0) {
      kfree();
    }
    else {
      if ((uVar6 & 0xffff) != 0) {
        uVar6 = 0;
        puVar7 = (ushort *)(lVar3 + 2);
        pbVar8 = (byte *)(param_1 + 1);
        do {
          uVar6 = uVar6 + 1;
          bVar1 = *pbVar8;
          puVar7[-1] = (ushort)pbVar8[-1];
          *puVar7 = (ushort)bVar1;
          puVar7 = puVar7 + 4;
          pbVar8 = pbVar8 + 2;
        } while (uVar6 != (uVar5 & 0xffff));
      }
      uStack_44 = 0x100000001;
      uStack_3c = 2;
      lStack_50 = lVar3;
      mutex_lock(&i2c_operation);
      init_cci_i2c_dev(_g_ctrl);
      iVar2 = (**(code **)(**(long **)(_g_ctrl + 0xb60) + 0x20))
                        (*(long **)(_g_ctrl + 0xb60),&lStack_50);
      if (iVar2 < 0) {
        release_cci_i2c_dev(_g_ctrl);
      }
      mutex_unlock(&i2c_operation);
      kfree(lVar3);
      printk(0xffffff8009a3179d);
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb19e0 myatoi body=ffffff8008bb19e0-ffffff8008bb19e0

int myatoi(byte *param_1,int param_2)

{
  byte bVar1;
  int iVar2;
  
  bVar1 = *param_1;
  iVar2 = 0;
  if (bVar1 != 0) {
    iVar2 = bVar1 - 0x30;
  }
  param_2 = param_2 + -1;
  if (param_2 != 0) {
    if (bVar1 != 0) {
      param_1 = param_1 + 1;
    }
    do {
      if (*param_1 != 0) {
        iVar2 = (uint)*param_1 + iVar2 * 10 + -0x30;
        param_1 = param_1 + 1;
      }
      param_2 = param_2 + -1;
    } while (param_2 != 0);
  }
  return iVar2;
}


/////// ffffff8008bb1a30 init_sensor_pr2000 body=ffffff8008bb1a30-ffffff8008bb1a30

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void init_sensor_pr2000(long *param_1)

{
  long lVar1;
  int iVar2;
  
  lVar1 = *param_1 + 0x20;
  printk(0xffffff8009a30f69);
  _g_ctrl = param_1;
  iVar2 = sysfs_create_file_ns(lVar1,&dev_attr_pr2000,0);
  if (iVar2 < 0) {
    kobject_del(lVar1);
  }
  iVar2 = sysfs_create_file_ns(lVar1,&dev_attr_camera_cbsh,0);
  if (iVar2 < 0) {
    kobject_del(lVar1);
  }
  return;
}


/////// ffffff8008bb1aa8 dump_reg_array body=ffffff8008bb1aa8-ffffff8008bb1aa8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void dump_reg_array(void)

{
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  printk(0xffffff8009a30f8a);
  printk(0xffffff8009a30fcc);
  dump_reg = '\x01';
  mutex_lock(&i2c_operation);
  icci_smbus_write_byte_data(_g_ctrl,0xff,0);
  mutex_unlock(&i2c_operation);
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,7,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,7,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,9,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,9,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,10,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,10,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xf,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xf,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x10,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x10,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x11,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x11,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x12,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x12,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x13,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x13,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x14,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x14,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x15,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x15,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x16,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x16,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x40,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x40,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x41,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x41,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x42,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x42,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x43,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x43,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x47,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x47,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x48,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x48,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x49,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x49,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x80,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x80,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x81,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x81,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x82,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x82,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x84,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x84,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x86,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x86,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x87,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x87,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x90,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x90,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x91,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x91,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x92,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x92,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x94,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x94,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x95,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x95,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x96,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x96,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa7,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa7,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd9,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd9,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xda,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xda,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xea,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xea,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xeb,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xeb,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xf1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xf1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xf2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xf2,auStack_3c[0]);
  }
  printk(0xffffff8009a30fd6);
  mutex_lock(&i2c_operation);
  icci_smbus_write_byte_data(_g_ctrl,0xff,1);
  mutex_unlock(&i2c_operation);
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,7,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,7,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,9,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,9,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,10,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,10,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xd,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xd,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xe,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xe,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xf,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xf,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x10,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x10,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x11,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x11,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x12,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x12,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x13,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x13,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x14,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x14,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x15,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x15,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x16,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x16,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x17,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x17,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x18,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x18,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x19,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x19,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x1f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x1f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x20,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x20,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x21,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x21,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x22,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x22,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x23,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x23,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x24,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x24,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x25,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x25,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x26,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x26,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x27,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x27,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x28,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x28,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x29,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x29,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x2f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x2f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x30,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x30,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x31,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x31,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x32,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x32,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x33,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x33,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x34,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x34,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x35,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x35,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x36,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x36,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x37,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x37,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x38,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x38,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x39,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x39,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x3f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x3f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x40,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x40,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x41,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x41,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x42,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x42,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x43,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x43,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x44,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x44,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x45,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x45,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x46,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x46,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x47,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x47,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x48,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x48,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x49,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x49,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x50,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x50,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x51,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x51,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x52,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x52,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x53,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x53,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x54,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x54,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x55,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x55,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x70,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x70,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x71,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x71,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x72,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x72,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x73,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x73,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x74,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x74,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x75,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x75,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x76,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x76,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x77,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x77,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x78,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x78,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x79,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x79,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x7f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x7f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x80,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x80,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x81,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x81,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x82,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x82,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x83,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x83,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x84,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x84,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x85,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x85,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x86,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x86,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x87,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x87,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x88,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x88,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x89,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x89,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x8f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x8f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x90,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x90,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x91,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x91,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x92,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x92,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x93,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x93,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x94,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x94,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x95,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x95,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x96,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x96,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x97,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x97,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x98,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x98,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x99,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x99,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9a,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9a,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9b,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9b,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9c,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9c,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9d,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9d,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9e,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x9f,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x9f,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa7,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa7,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xa9,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xa9,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xaa,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xaa,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xab,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xab,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xac,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xac,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xad,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xad,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xae,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xae,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xaf,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xaf,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb3,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb4,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb4,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb5,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb5,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb6,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb6,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb7,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb7,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb8,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb8,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xb9,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xb9,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xba,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xba,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xbb,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xbb,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xbc,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xbc,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xbd,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xbd,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xbe,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xbe,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xbf,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xbf,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc0,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc0,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc1,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc1,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc2,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc2,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0xc3,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0xc3,auStack_3c[0]);
  }
  printk(0xffffff8009a30fe0);
  mutex_lock(&i2c_operation);
  icci_smbus_write_byte_data(_g_ctrl,0xff,0);
  mutex_unlock(&i2c_operation);
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x47,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x47,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x40,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x40,auStack_3c[0]);
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0x4e,auStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0x4e,auStack_3c[0]);
  }
  dump_reg = 0;
  printk(0xffffff8009a30ffa);
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb5fb8 get_pr2000_signal body=ffffff8008bb5fb8-ffffff8008bb5fb8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void get_pr2000_signal(void)

{
  int iVar1;
  undefined4 uVar2;
  byte abStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (channal_bak != vin_channel) {
    channal_bak = vin_channel;
    msleep(0x28);
  }
  mutex_lock(&i2c_operation);
  iVar1 = icci_smbus_write_byte_data(_g_ctrl,0xff,0);
  mutex_unlock(&i2c_operation);
  if (iVar1 < 0) {
LAB_ffffff8008bb60fc:
    uVar2 = 0;
    goto code_r0xffffff8008bb6100;
  }
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,1,abStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,1,abStack_3c[0]);
  }
  if (abStack_3c[0] == 0) goto LAB_ffffff8008bb60fc;
  mutex_lock(&i2c_operation);
  icci_smbus_read_byte_data(_g_ctrl,0,abStack_3c);
  mutex_unlock(&i2c_operation);
  if (dump_reg == '\x01') {
    printk(0xffffff8009a30f3f,0,abStack_3c[0]);
  }
  switch(abStack_3c[0] & 7) {
  case 0:
    uVar2 = 1;
    goto code_r0xffffff8008bb6100;
  case 1:
    uVar2 = 2;
    goto code_r0xffffff8008bb6100;
  case 2:
    if ((abStack_3c[0] & 0x30) == 0) {
      uVar2 = 3;
      goto code_r0xffffff8008bb6100;
    }
    if ((abStack_3c[0] & 0x30) == 0x30) {
      uVar2 = 5;
      goto code_r0xffffff8008bb6100;
    }
    uVar2 = 7;
    break;
  case 3:
    if ((abStack_3c[0] & 0x30) == 0) {
      uVar2 = 4;
      goto code_r0xffffff8008bb6100;
    }
    uVar2 = 6;
    break;
  default:
    goto LAB_ffffff8008bb60fc;
  }
  if ((abStack_3c[0] & 0x30) != 0x10) {
    uVar2 = 0;
  }
code_r0xffffff8008bb6100:
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar2);
  }
  return;
}


/////// ffffff8008bb6180 fresh_camera_param body=ffffff8008bb6180-ffffff8008bb6180

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void fresh_camera_param(void)

{
  undefined8 uVar1;
  undefined *puVar2;
  undefined2 uStack_38;
  undefined1 uStack_36;
  undefined1 uStack_35;
  undefined1 uStack_34;
  undefined1 uStack_33;
  undefined1 uStack_32;
  undefined1 uStack_31;
  undefined1 uStack_30;
  undefined1 uStack_2f;
  undefined2 uStack_2e;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  if (_g_ctrl == 0) goto LAB_ffffff8008bb6330;
  switch(user_setting_signal) {
  case 0:
    switch(_signal_value) {
    case 1:
      uVar1 = 0xffffff8009a31431;
      goto code_r0xffffff8008bb6210;
    case 2:
      uVar1 = 0xffffff8009a31372;
      goto code_r0xffffff8008bb6228;
    case 3:
      uVar1 = 0xffffff8009a312e2;
      goto code_r0xffffff8008bb6240;
    case 4:
      uVar1 = 0xffffff8009a31299;
      goto code_r0xffffff8008bb6258;
    case 5:
      uVar1 = 0xffffff8009a313f0;
      goto code_r0xffffff8008bb6270;
    case 6:
      uVar1 = 0xffffff8009a31472;
      goto code_r0xffffff8008bb6288;
    case 7:
      uVar1 = 0xffffff8009a3132a;
      goto code_r0xffffff8008bb62a0;
    case 8:
      uVar1 = 0xffffff8009a313b0;
      goto code_r0xffffff8008bb62b8;
    }
    goto LAB_ffffff8008bb62c8;
  case 1:
    uVar1 = 0xffffff8009a31203;
code_r0xffffff8008bb6210:
    printk(uVar1);
    puVar2 = &NTSC_480I_25HZ;
    break;
  case 2:
    uVar1 = 0xffffff8009a31177;
code_r0xffffff8008bb6228:
    printk(uVar1);
    puVar2 = &PAL_576I_25HZ;
    break;
  case 3:
    uVar1 = 0xffffff8009a3108a;
code_r0xffffff8008bb6240:
    printk(uVar1);
    puVar2 = &AHD_720P_25HZ;
    break;
  case 4:
    uVar1 = 0xffffff8009a3103a;
code_r0xffffff8008bb6258:
    printk(uVar1);
    puVar2 = &AHD_1080P_25HZ;
    break;
  case 5:
    uVar1 = 0xffffff8009a31128;
code_r0xffffff8008bb6270:
    printk(uVar1);
    puVar2 = &AHD_720P_60HZ;
    break;
  case 6:
    uVar1 = 0xffffff8009a31249;
code_r0xffffff8008bb6288:
    printk(uVar1);
    puVar2 = &AHD_1080P_30HZ;
    break;
  case 7:
    uVar1 = 0xffffff8009a310d9;
code_r0xffffff8008bb62a0:
    printk(uVar1);
    puVar2 = &AHD_720P_30HZ;
    break;
  case 8:
    uVar1 = 0xffffff8009a311bc;
code_r0xffffff8008bb62b8:
    printk(uVar1);
    puVar2 = &PAL60_480I_60HZ;
    break;
  default:
    goto LAB_ffffff8008bb62c8;
  }
  i2c_write_array(puVar2);
LAB_ffffff8008bb62c8:
  uStack_36 = 0x20;
  uStack_38 = 0x1ff;
  uStack_34 = 0x21;
  uStack_30 = 0x23;
  uStack_32 = 0x22;
  uStack_33 = (undefined1)((uint)_g_cbsh >> 0x10);
  uStack_35 = (undefined1)((uint)_g_cbsh >> 0x18);
  uStack_2f = (undefined1)_g_cbsh;
  uStack_31 = (undefined1)((uint)_g_cbsh >> 8);
  uStack_2e = 0xffff;
  if ((_g_cbsh != 0) && (_g_ctrl != 0)) {
    i2c_write_array(&uStack_38);
  }
LAB_ffffff8008bb6330:
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb63b0 check_pr2000_signal body=ffffff8008bb63b0-ffffff8008bb63b0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint check_pr2000_signal(void)

{
  uint uVar1;
  undefined *puVar2;
  undefined8 uVar3;
  undefined2 uStack_58;
  undefined1 uStack_56;
  undefined1 uStack_55;
  undefined1 uStack_54;
  undefined1 uStack_53;
  undefined1 uStack_52;
  undefined1 uStack_51;
  undefined1 uStack_50;
  undefined1 uStack_4f;
  undefined2 uStack_4e;
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  if ((is_first_init & 1) == 0) {
    i2c_write_array(&REG_INIT_ARRAY);
    is_first_init = 1;
    msleep(0x1e);
  }
  uVar1 = (uint)user_setting_signal;
  if (user_setting_signal == 0) {
    uVar1 = get_pr2000_signal();
    if (uVar1 != _signal_value) {
      msleep(0x1e);
      mutex_lock(&i2c_operation);
      icci_smbus_write_byte_data(_g_ctrl,0xff,0);
      mutex_unlock(&i2c_operation);
      mutex_lock(&i2c_operation);
      icci_smbus_write_byte_data(_g_ctrl,0x11,0);
      mutex_unlock(&i2c_operation);
      uVar1 = get_pr2000_signal();
      if (uVar1 != 0) {
        mutex_lock(&i2c_operation);
        icci_smbus_write_byte_data(_g_ctrl,0xff,0);
        mutex_unlock(&i2c_operation);
        mutex_lock(&i2c_operation);
        icci_smbus_write_byte_data(_g_ctrl,0x11,7);
        mutex_unlock(&i2c_operation);
      }
    }
  }
  else {
    _last_valid_signal = (uint)user_setting_signal;
  }
  if (uVar1 == _signal_value) {
    if (_check_pr2000_signal_check_count < 3) {
      _check_pr2000_signal_check_count = _check_pr2000_signal_check_count + 1;
    }
    else if (_check_pr2000_signal_check_count == 3) {
      _check_pr2000_signal_check_count = 4;
      switch(uVar1) {
      case 1:
        uVar3 = 0xffffff8009a3161c;
        break;
      case 2:
        uVar3 = 0xffffff8009a31637;
        break;
      case 3:
        uVar3 = 0xffffff8009a3166d;
        break;
      case 4:
        uVar3 = 0xffffff8009a316b5;
        break;
      case 5:
        uVar3 = 0xffffff8009a316da;
        break;
      case 6:
        uVar3 = 0xffffff8009a316fe;
        break;
      case 7:
        uVar3 = 0xffffff8009a31691;
        break;
      case 8:
        uVar3 = 0xffffff8009a31651;
        break;
      default:
        uVar3 = 0xffffff8009a31723;
      }
      printk(uVar3);
    }
    goto LAB_ffffff8008bb672c;
  }
  printk(0xffffff8009a314b4,uVar1,_signal_value,_last_valid_signal);
  _signal_value = uVar1;
  if ((user_setting_signal == 0) && (uVar1 != _last_valid_signal)) {
    if (uVar1 != 0) {
      _last_valid_signal = uVar1;
      switch(uVar1) {
      case 1:
        printk(0xffffff8009a315d4);
        puVar2 = &NTSC_480I_25HZ;
        break;
      case 2:
        printk(0xffffff8009a3156e);
        puVar2 = &PAL_576I_25HZ;
        break;
      case 3:
        printk(0xffffff8009a3151e);
        puVar2 = &AHD_720P_25HZ;
        break;
      case 4:
        printk(0xffffff8009a314fc);
        puVar2 = &AHD_1080P_25HZ;
        break;
      case 5:
        printk(0xffffff8009a315ac);
        puVar2 = &AHD_720P_60HZ;
        break;
      case 6:
        printk(0xffffff8009a315f3);
        puVar2 = &AHD_1080P_30HZ;
        break;
      case 7:
        printk(0xffffff8009a31546);
        puVar2 = &AHD_720P_30HZ;
        break;
      case 8:
        printk(0xffffff8009a3158c);
        puVar2 = &PAL60_480I_60HZ;
        break;
      default:
        goto LAB_ffffff8008bb6654;
      }
      i2c_write_array(puVar2);
    }
LAB_ffffff8008bb6654:
    uStack_56 = 0x20;
    uStack_58 = 0x1ff;
    uStack_54 = 0x21;
    uStack_50 = 0x23;
    uStack_52 = 0x22;
    uStack_53 = (undefined1)((uint)_g_cbsh >> 0x10);
    uStack_55 = (undefined1)((uint)_g_cbsh >> 0x18);
    uStack_4f = (undefined1)_g_cbsh;
    uStack_51 = (undefined1)((uint)_g_cbsh >> 8);
    uStack_4e = 0xffff;
    if ((_g_cbsh != 0) && (_g_ctrl != 0)) {
      i2c_write_array(&uStack_58);
    }
  }
  _check_pr2000_signal_check_count = 0;
LAB_ffffff8008bb672c:
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar1;
}


/////// ffffff8008bb6760 zxw_pr2000_suspend body=ffffff8008bb6760-ffffff8008bb6760

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_pr2000_suspend(void)

{
  undefined8 uVar1;
  
  if (0 < _pr2000_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,0);
  }
  _signal_value = 0;
  user_setting_signal = 0;
  user_setting_signal_bak = 0;
  printk(0xffffff8009a3173e);
  return 0;
}


/////// ffffff8008bb67b8 zxw_pr2000_resume body=ffffff8008bb67b8-ffffff8008bb67b8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_pr2000_resume(void)

{
  undefined8 uVar1;
  
  if (0 < _pr2000_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value_cansleep(uVar1,1);
  }
  reset_pr2000();
  _signal_value = 0;
  _last_valid_signal = 0;
  is_first_init = 0;
  msleep(0x32);
  printk(0xffffff8009a3176e);
  return 0;
}


/////// ffffff8008bb6818 pr2000_show body=ffffff8008bb6818-ffffff8008bb6818

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 pr2000_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  if (_g_ctrl == 0) {
    printk(0xffffff8009a317c1);
    uVar1 = 0;
  }
  else {
    mutex_lock(&file_operation);
    if (_signal_overflow_value == 0) {
      if (_sof_freeze == 0) {
        check_pr2000_signal();
        sprintf(param_3,0xffffff8009ad0153,_signal_value);
      }
      else {
        printk(0xffffff8009a3180c);
        sprintf(param_3,0xffffff8009ad0153,0);
        _sof_freeze = 0;
      }
    }
    else {
      printk(0xffffff8009a317d7);
      sprintf(param_3,0xffffff8009ad0153,0x65);
      _signal_overflow_value = 0;
    }
    mutex_unlock(&file_operation);
    uVar1 = strlen(param_3);
  }
  return uVar1;
}


/////// ffffff8008bb68f8 pr2000_store body=ffffff8008bb68f8-ffffff8008bb68f8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong pr2000_store(undefined8 param_1,undefined8 param_2,byte *param_3,ulong param_4)

{
  byte bVar1;
  char cVar2;
  byte bVar3;
  undefined1 uVar4;
  undefined8 uVar5;
  uint uVar6;
  uint uVar7;
  undefined4 uVar8;
  uint uVar9;
  uint uVar10;
  
  mutex_lock(&file_operation);
  printk(0xffffff8009a31836,param_4);
  bVar3 = g_reg_addr;
  bVar1 = *param_3;
  uVar9 = bVar1 - 0x61;
  switch(uVar9) {
  case 0:
    bVar1 = param_3[1];
    uVar9 = bVar1 - 0x30;
    if (9 < uVar9) {
      uVar6 = (uint)bVar1;
      if (bVar1 - 0x61 < 6) {
        uVar9 = uVar6 - 0x57;
      }
      else {
        uVar9 = uVar6 - 0x37;
        if (0x19 < uVar6 - 0x41) {
          uVar9 = 0;
        }
      }
    }
    bVar1 = param_3[2];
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
    uVar6 = uVar6 + uVar9 * 0x10;
    g_reg_addr = (byte)uVar6;
    printk(0xffffff8009a3185b,uVar6 & 0xff);
    break;
  default:
    uVar6 = bVar1 - 0x30;
    if (9 < uVar6) {
      uVar7 = (uint)bVar1;
      if (uVar9 < 6) {
        uVar6 = uVar7 - 0x57;
      }
      else {
        uVar6 = uVar7 - 0x37;
        if (0x19 < uVar7 - 0x41) {
          uVar6 = 0;
        }
      }
    }
    bVar1 = param_3[1];
    uVar7 = bVar1 - 0x30;
    if (9 < uVar7) {
      uVar9 = (uint)bVar1;
      if (bVar1 - 0x61 < 6) {
        uVar7 = uVar9 - 0x57;
      }
      else {
        uVar7 = uVar9 - 0x37;
        if (0x19 < uVar9 - 0x41) {
          uVar7 = 0;
        }
      }
    }
    uVar7 = uVar7 + uVar6 * 0x10;
    mutex_lock(&i2c_operation);
    uVar4 = icci_smbus_write_byte_data(_g_ctrl,bVar3,uVar7);
    mutex_unlock(&i2c_operation);
    uVar6 = (uint)g_reg_addr;
    uVar5 = 0xffffff8009a318df;
    goto LAB_ffffff8008bb6cc0;
  case 2:
    if (1 < param_4) {
      vin_channel = param_3[1] - 0x30;
      mutex_lock(&i2c_operation);
      icci_smbus_write_byte_data(_g_ctrl,0xff,0);
      mutex_unlock(&i2c_operation);
      cVar2 = vin_channel;
      mutex_lock(&i2c_operation);
      uVar8 = 0x23;
      if (cVar2 != '\x01') {
        uVar8 = 0x21;
      }
      icci_smbus_write_byte_data(_g_ctrl,0x14,uVar8);
      mutex_unlock(&i2c_operation);
    }
    printk(0xffffff8009a31895,vin_channel);
    break;
  case 0x11:
    reset_pr2000();
    break;
  case 0x12:
    dump_reg_array();
    break;
  case 0x15:
    if (1 < param_4) {
      user_setting_signal = param_3[1] - 0x30;
      if (user_setting_signal_bak != (byte)(param_3[1] - 0x30)) {
        user_setting_signal_bak = user_setting_signal;
        fresh_camera_param();
      }
      printk(0xffffff8009a31879,user_setting_signal);
    }
    break;
  case 0x16:
    bVar1 = param_3[1];
    uVar9 = bVar1 - 0x30;
    if (9 < uVar9) {
      uVar6 = (uint)bVar1;
      if (bVar1 - 0x61 < 6) {
        uVar9 = uVar6 - 0x57;
      }
      else {
        uVar9 = uVar6 - 0x37;
        if (0x19 < uVar6 - 0x41) {
          uVar9 = 0;
        }
      }
    }
    bVar1 = param_3[2];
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
    bVar1 = param_3[4];
    uVar6 = uVar6 + uVar9 * 0x10;
    uVar9 = bVar1 - 0x30;
    if (9 < uVar9) {
      uVar7 = (uint)bVar1;
      if (bVar1 - 0x61 < 6) {
        uVar9 = uVar7 - 0x57;
      }
      else {
        uVar9 = uVar7 - 0x37;
        if (0x19 < uVar7 - 0x41) {
          uVar9 = 0;
        }
      }
    }
    bVar1 = param_3[5];
    uVar7 = bVar1 - 0x30;
    if (9 < uVar7) {
      uVar10 = (uint)bVar1;
      if (bVar1 - 0x61 < 6) {
        uVar7 = uVar10 - 0x57;
      }
      else {
        uVar7 = uVar10 - 0x37;
        if (0x19 < uVar10 - 0x41) {
          uVar7 = 0;
        }
      }
    }
    uVar7 = uVar7 + uVar9 * 0x10;
    mutex_lock(&i2c_operation);
    icci_smbus_write_byte_data(_g_ctrl,0xff,1);
    mutex_unlock(&i2c_operation);
    mutex_lock(&i2c_operation);
    uVar4 = icci_smbus_write_byte_data(_g_ctrl,uVar6,uVar7);
    mutex_unlock(&i2c_operation);
    uVar6 = uVar6 & 0xff;
    uVar5 = 0xffffff8009a318a9;
LAB_ffffff8008bb6cc0:
    printk(uVar5,uVar6,uVar7 & 0xff,uVar4);
  }
  mutex_unlock(&file_operation);
  return param_4;
}


/////// ffffff8008bb6ce8 camera_cbsh_show body=ffffff8008bb6ce8-ffffff8008bb6ce8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void camera_cbsh_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  uint uVar1;
  uint uStack_3c;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (_g_ctrl == 0) {
    _g_cbsh = 0;
  }
  else {
    mutex_lock(&i2c_operation);
    icci_smbus_write_byte_data(_g_ctrl,0xff,1);
    mutex_unlock(&i2c_operation);
    icci_smbus_read_bytes_data(_g_ctrl,0x20,&uStack_3c,4);
    uVar1 = (uStack_3c & 0xff00ff00) >> 8 | (uStack_3c & 0xff00ff) << 8;
    _g_cbsh = uVar1 >> 0x10 | uVar1 << 0x10;
  }
  sprintf(param_3,0xffffff8009a7f19e);
  printk(0xffffff8009a31917,_g_cbsh);
  strlen(param_3);
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb6dc0 camera_cbsh_store body=ffffff8008bb6dc0-ffffff8008bb6dc0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong camera_cbsh_store(undefined8 param_1,undefined8 param_2,byte *param_3,ulong param_4)

{
  byte bVar1;
  int iVar2;
  undefined2 uStack_38;
  undefined1 uStack_36;
  undefined1 uStack_35;
  undefined1 uStack_34;
  undefined1 uStack_33;
  undefined1 uStack_32;
  undefined1 uStack_31;
  undefined1 uStack_30;
  undefined1 uStack_2f;
  undefined2 uStack_2e;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  if (param_4 < 2) {
    param_4 = 0;
  }
  else {
    bVar1 = *param_3;
    _g_cbsh = 0;
    if (bVar1 != 0) {
      _g_cbsh = bVar1 - 0x30;
    }
    iVar2 = (int)param_4 + -2;
    if (iVar2 != 0) {
      if (bVar1 != 0) {
        param_3 = param_3 + 1;
      }
      do {
        if (*param_3 != 0) {
          _g_cbsh = (uint)*param_3 + _g_cbsh * 10 + -0x30;
          param_3 = param_3 + 1;
        }
        iVar2 = iVar2 + -1;
      } while (iVar2 != 0);
    }
    uStack_2f = (undefined1)_g_cbsh;
    uStack_38 = 0x1ff;
    uStack_35 = (undefined1)((uint)_g_cbsh >> 0x18);
    uStack_36 = 0x20;
    uStack_33 = (undefined1)((uint)_g_cbsh >> 0x10);
    uStack_34 = 0x21;
    uStack_31 = (undefined1)((uint)_g_cbsh >> 8);
    uStack_30 = 0x23;
    uStack_32 = 0x22;
    uStack_2e = 0xffff;
    if ((_g_cbsh != 0) && (_g_ctrl != 0)) {
      i2c_write_array(&uStack_38);
    }
  }
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_4;
}


/////// ffffff8008bb6ed0 zxw_pr2000_probe body=ffffff8008bb6ed0-ffffff8008bb6ed0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 zxw_pr2000_probe(long param_1)

{
  int iVar1;
  undefined8 uVar2;
  
  uVar2 = kobject_create_and_add(0xffffff8009a3193b,0);
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_camera_status,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  uVar2 = kobject_create_and_add(0xffffff8009a31934,0);
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_pr2000,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_camera_cbsh,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  _pr2000_reset_gpio =
       of_get_named_gpio_flags(*(undefined8 *)(param_1 + 0x288),0xffffff8009a31949,0,0);
  if (0x4ff < _pr2000_reset_gpio) {
    printk(0xffffff80099bd043);
  }
  uVar2 = gpio_to_desc(_pr2000_reset_gpio);
  iVar1 = gpiod_direction_output_raw(uVar2,1);
  if (iVar1 != 0) {
    printk(0xffffff8009a3195b);
    gpio_free(_pr2000_reset_gpio);
    _pr2000_reset_gpio = 0xffffffff;
  }
  __mutex_init(&i2c_operation,0xffffff8009a31989,&zxw_pr2000_probe___key);
  __mutex_init(&file_operation,0xffffff8009a31998,&zxw_pr2000_probe___key_68);
  reset_pr2000();
  printk(0xffffff8009a319a8);
  return 0;
}


/////// ffffff8008bb7028 camera_status_show body=ffffff8008bb7028-ffffff8008bb7028

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void camera_status_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  uint uVar1;
  
  uVar1 = _signal_value;
  if (user_setting_signal != 0) {
    uVar1 = (uint)user_setting_signal;
  }
  sprintf(param_3,0xffffff8009ad0153,uVar1);
  strlen(param_3);
  return;
}


/////// ffffff8008bb7078 camera_status_store body=ffffff8008bb7078-ffffff8008bb7078

undefined8 camera_status_store(void)

{
  undefined8 in_x3;
  
  return in_x3;
}


/////// ffffff8008bb7080 init_sensor_lt8918 body=ffffff8008bb7080-ffffff8008bb7080

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void init_sensor_lt8918(undefined8 param_1)

{
  printk(0xffffff8009a319d6);
  _g_lt8918_ctrl = param_1;
  return;
}


/////// ffffff8008bb70b0 Write_I2C_Byte body=ffffff8008bb70b0-ffffff8008bb70b0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Write_I2C_Byte(undefined4 param_1,undefined4 param_2)

{
  icci_smbus_write_byte_data(_g_lt8918_ctrl,param_1,param_2);
  return;
}


/////// ffffff8008bb70d8 Read_I2C_Byte body=ffffff8008bb70d8-ffffff8008bb70d8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Read_I2C_Byte(undefined4 param_1)

{
  undefined1 uVar1;
  int iVar2;
  undefined1 auStack_1c [4];
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  iVar2 = icci_smbus_read_byte_data(_g_lt8918_ctrl,param_1,auStack_1c);
  uVar1 = 0;
  if (-1 < iVar2) {
    uVar1 = auStack_1c[0];
  }
  if (___stack_chk_guard != lStack_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar1);
  }
  return;
}


/////// ffffff8008bb7138 vdSet_Reg_Bank body=ffffff8008bb7138-ffffff8008bb7138

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdSet_Reg_Bank(undefined4 param_1)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,param_1);
  return;
}


/////// ffffff8008bb7170 vdLT8918L_I2c_Enable body=ffffff8008bb7170-ffffff8008bb7170

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_I2c_Enable(void)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xee,1);
  return;
}


/////// ffffff8008bb71b8 vdLT8918L_CheckID body=ffffff8008bb71b8-ffffff8008bb71b8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

bool vdLT8918L_CheckID(void)

{
  char cVar1;
  char cVar2;
  int iVar3;
  char acStack_40 [4];
  char acStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0,acStack_40);
  cVar1 = '\0';
  if (-1 < iVar3) {
    cVar1 = acStack_40[0];
  }
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,1,acStack_3c);
  cVar2 = '\0';
  if (-1 < iVar3) {
    cVar2 = acStack_3c[0];
  }
  printk(0xffffff8009a319f7);
  printk(0xffffff800999f5cc,cVar1);
  printk(0xffffff800999f5cc,cVar2);
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return cVar1 == '\x16' && cVar2 == '\x03';
}


/////// ffffff8008bb72a0 vdLT8918L_DesscPll_Init body=ffffff8008bb72a0-ffffff8008bb72a0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_DesscPll_Init(void)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x70);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x38,0);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xa1,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xa5,0xea);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xa9,0x91);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xaa,0x47);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xab,0xae);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xac,0x14);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xad,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xad,2);
  return;
}


/////// ffffff8008bb7388 vdLT8918L_TxPll_Output_Config body=ffffff8008bb7388-ffffff8008bb7388

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_TxPll_Output_Config(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  undefined4 uVar5;
  uint uVar6;
  byte abStack_54 [4];
  byte abStack_50 [4];
  byte abStack_4c [4];
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x38,0x16);
  uVar5 = 0x10;
  if (FlagNormalMode == '\0') {
    uVar5 = 0xc;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,uVar5);
  msleep(0x1e);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x30,abStack_54);
  iVar4 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x31,abStack_50);
  uVar1 = 0;
  if (-1 < iVar3) {
    uVar1 = (abStack_54[0] & 0xf) << 0x10;
  }
  uVar2 = 0;
  if (-1 < iVar4) {
    uVar2 = (uint)abStack_50[0] << 8;
  }
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x32,abStack_4c);
  uVar6 = 0;
  if (-1 < iVar3) {
    uVar6 = (uint)abStack_4c[0];
  }
  uVar1 = (uVar2 | uVar1 | uVar6) / 1000 + 5 & 0xff;
  printk(0xffffff8009a31a0d);
  printk(0xffffff800999f5cc,uVar1);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x70);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x30,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x31,0x2c);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,(uVar1 << 4) / 0x19 - 2);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x34,2);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x24,0x44);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x23,0x2f);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x23,0xaf);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x23,0x9f);
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb75b0 vdLT8918L_PtnData_Config body=ffffff8008bb75b0-ffffff8008bb75b0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_PtnData_Config(void)

{
  int iVar1;
  
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xbe,0xc0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xbf,2);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc0,0xff);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc1,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc2,iRamffffff800a14d100 + iRamffffff800a14d0fc);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc3,iRamffffff800a14d114 + iRamffffff800a14d110);
  iVar1 = iRamffffff800a14d104 + 0xff;
  if (-1 < iRamffffff800a14d104) {
    iVar1 = iRamffffff800a14d104;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc4,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc5,iRamffffff800a14d104);
  iVar1 = iRamffffff800a14d118 + 0xff;
  if (-1 < iRamffffff800a14d118) {
    iVar1 = iRamffffff800a14d118;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc6,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,199,iRamffffff800a14d118);
  iVar1 = iRamffffff800a14d108 + 0xff;
  if (-1 < iRamffffff800a14d108) {
    iVar1 = iRamffffff800a14d108;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,200,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc9,iRamffffff800a14d108);
  iVar1 = iRamffffff800a14d11c + 0xff;
  if (-1 < iRamffffff800a14d11c) {
    iVar1 = iRamffffff800a14d11c;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xca,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xcb,iRamffffff800a14d11c);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xcc,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xcd,iRamffffff800a14d0fc);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xce,iRamffffff800a14d110);
  return;
}


/////// ffffff8008bb7748 vdLT8918L_TxDPhy_Config body=ffffff8008bb7748-ffffff8008bb7748

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_TxDPhy_Config(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  uint uVar5;
  ulong uVar6;
  int iVar7;
  byte abStack_74 [4];
  byte abStack_70 [4];
  byte abStack_6c [4];
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,9);
  msleep(0x1e);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x30,abStack_74);
  iVar4 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x31,abStack_70);
  uVar1 = 0;
  if (-1 < iVar3) {
    uVar1 = (abStack_74[0] & 0xf) << 0x10;
  }
  uVar2 = 0;
  if (-1 < iVar4) {
    uVar2 = (uint)abStack_70[0] << 8;
  }
  iVar3 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x32,abStack_6c);
  uVar5 = 0;
  if (-1 < iVar3) {
    uVar5 = (uint)abStack_6c[0];
  }
  uVar5 = uVar2 | uVar1 | uVar5;
  printk(0xffffff8009a31a1e);
  printk(0xffffff800999f5cc,uVar5);
  uVar6 = (ulong)uVar5 / 1000 & 0xff;
  iVar3 = (int)(uVar6 / 0x12) + 2;
  iVar4 = (int)(uVar6 / 0x14) + 1;
  iVar7 = (int)(uVar6 / 0xc);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x83);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x40,0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x41,iVar7 + 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x42,iVar7 + 1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x43,uVar6 / 0x19);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x44,uVar6 / 5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x46,iVar4);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x47,iVar3);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x48,(int)(uVar6 / 10) + 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x4a,(int)(uVar6 / 6) + iVar3 + iVar4 + 1);
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb79a8 vdLT8918L_MLRX_Init body=ffffff8008bb79a8-ffffff8008bb79a8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_MLRX_Init(void)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x70);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,1,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,3,0x48);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,4,0xa2);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xc,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x13,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x18,0x50);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x38,0xb0);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1c,0x41);
  return;
}


/////// ffffff8008bb7a60 vdLT8918L_Input_Config body=ffffff8008bb7a60-ffffff8008bb7a60

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_Input_Config(void)

{
  int iVar1;
  int iVar2;
  
  msleep(5);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,2,0);
  msleep(100);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,0x2d);
  printk(0xffffff8009a31a34);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,3,0x30);
  iVar1 = iRamffffff800a14d100 + iRamffffff800a14d0fc;
  iVar2 = iVar1 + 0xff;
  if (-1 < iVar1) {
    iVar2 = iVar1;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x16,iVar2 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x17,iRamffffff800a14d100 + iRamffffff800a14d0fc);
  iVar1 = iRamffffff800a14d114 + iRamffffff800a14d110;
  iVar2 = iVar1 + 0xff;
  if (-1 < iVar1) {
    iVar2 = iVar1;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x18,iVar2 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x19,iRamffffff800a14d114 + iRamffffff800a14d110);
  iVar1 = iRamffffff800a14d104 + 0xff;
  if (-1 < iRamffffff800a14d104) {
    iVar1 = iRamffffff800a14d104;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1a,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1b,iRamffffff800a14d104);
  iVar1 = iRamffffff800a14d118 + 0xff;
  if (-1 < iRamffffff800a14d118) {
    iVar1 = iRamffffff800a14d118;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1c,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1d,iRamffffff800a14d118);
  return;
}


/////// ffffff8008bb7bf0 vdLT8918L_TxPrtcl_Config body=ffffff8008bb7bf0-ffffff8008bb7bf0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_TxPrtcl_Config(void)

{
  int iVar1;
  
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x83);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x12,rd_dly_1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x13,rd_dly);
  printk(0xffffff8009a31a4f,_rd_dly);
  iVar1 = iRamffffff800a14d118 + 0xff;
  if (-1 < iRamffffff800a14d118) {
    iVar1 = iRamffffff800a14d118;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x16,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x17,iRamffffff800a14d118);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x19,1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1a,1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1b,1);
  iVar1 = iRamffffff800a14d104 + 0xff;
  if (-1 < iRamffffff800a14d104) {
    iVar1 = iRamffffff800a14d104;
  }
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1c,iVar1 >> 8);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1d,iRamffffff800a14d104);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x10,0x58);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x1f,4);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x11,0x2c);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x14,iRamffffff800a14d114 + iRamffffff800a14d110 + -1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x15,1);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x18,0);
  printk(0xffffff8009a31a72);
  printk(0xffffff8009a31a8a);
  printk(0xffffff800999f5cc,_timing);
  printk(0xffffff800999f5cc,uRamffffff800a14d0fc);
  printk(0xffffff800999f5cc,uRamffffff800a14d100);
  printk(0xffffff800999f5cc,iRamffffff800a14d104);
  printk(0xffffff800999f5cc,uRamffffff800a14d108);
  printk(0xffffff8009a31aac);
  printk(0xffffff800999f5cc,uRamffffff800a14d10c);
  printk(0xffffff800999f5cc,iRamffffff800a14d110);
  printk(0xffffff800999f5cc,iRamffffff800a14d114);
  printk(0xffffff800999f5cc,iRamffffff800a14d118);
  printk(0xffffff800999f5cc,uRamffffff800a14d11c);
  return;
}


/////// ffffff8008bb7e00 vdLT8918L_Loop body=ffffff8008bb7e00-ffffff8008bb7e00

void vdLT8918L_Loop(void)

{
  vdLT8918L_TxPrtcl_Config();
  msleep(100);
  return;
}


/////// ffffff8008bb7e20 vdLT8918L_Video_check body=ffffff8008bb7e20-ffffff8008bb7e20

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_Video_check(void)

{
  byte bVar1;
  byte bVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  byte bVar9;
  byte bVar10;
  int iVar11;
  int iVar12;
  int iVar13;
  int iVar14;
  uint uVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  uint uVar19;
  uint uVar20;
  uint uVar21;
  uint uVar22;
  byte abStack_6c [4];
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  printk(0xffffff8009a31ace);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x38,0x12);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,0xc);
  msleep(100);
  iVar11 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x30,abStack_6c);
  uVar15 = (uint)abStack_6c[0];
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x31,abStack_6c);
  uVar3 = 0;
  if (-1 < iVar11) {
    uVar3 = (uVar15 & 0xf) << 0x10;
  }
  uVar15 = 0;
  if (-1 < iVar12) {
    uVar15 = (uint)abStack_6c[0] << 8;
  }
  iVar11 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x32,abStack_6c);
  uVar16 = 0;
  if (-1 < iVar11) {
    uVar16 = (uint)abStack_6c[0];
  }
  printk(0xffffff8009a31b04);
  printk(0xffffff800999f5cc,uVar15 | uVar3 | uVar16);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x33,0x2d);
  msleep(100);
  iVar11 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x30,abStack_6c);
  uVar15 = (uint)abStack_6c[0];
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x31,abStack_6c);
  uVar3 = 0;
  if (-1 < iVar11) {
    uVar3 = (uVar15 & 0xf) << 0x10;
  }
  uVar15 = 0;
  if (-1 < iVar12) {
    uVar15 = (uint)abStack_6c[0] << 8;
  }
  iVar11 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x32,abStack_6c);
  uVar16 = 0;
  if (-1 < iVar11) {
    uVar16 = (uint)abStack_6c[0];
  }
  printk(0xffffff8009a31b1a);
  printk(0xffffff800999f5cc,uVar15 | uVar3 | uVar16);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar11 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x42,abStack_6c);
  bVar2 = abStack_6c[0];
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4e,abStack_6c);
  uVar3 = 0;
  if (-1 < iVar12) {
    uVar3 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4f,abStack_6c);
  uVar15 = 0;
  if (-1 < iVar12) {
    uVar15 = (uint)abStack_6c[0];
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4c,abStack_6c);
  uVar16 = 0;
  if (-1 < iVar12) {
    uVar16 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4d,abStack_6c);
  uVar17 = 0;
  if (-1 < iVar12) {
    uVar17 = (uint)abStack_6c[0];
  }
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x52,abStack_6c);
  uVar4 = 0;
  if (-1 < iVar12) {
    uVar4 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x53,abStack_6c);
  uVar18 = 0;
  if (-1 < iVar12) {
    uVar18 = (uint)abStack_6c[0];
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x50,abStack_6c);
  uVar5 = 0;
  if (-1 < iVar12) {
    uVar5 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x51,abStack_6c);
  uVar19 = 0;
  if (-1 < iVar12) {
    uVar19 = (uint)abStack_6c[0];
  }
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x44,abStack_6c);
  uVar6 = 0;
  if (-1 < iVar12) {
    uVar6 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x45,abStack_6c);
  uVar20 = 0;
  if (-1 < iVar12) {
    uVar20 = (uint)abStack_6c[0];
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x48,abStack_6c);
  uVar7 = 0;
  if (-1 < iVar12) {
    uVar7 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x49,abStack_6c);
  uVar21 = 0;
  if (-1 < iVar12) {
    uVar21 = (uint)abStack_6c[0];
  }
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x80);
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4a,abStack_6c);
  uVar8 = 0;
  if (-1 < iVar12) {
    uVar8 = (abStack_6c[0] & 0xf) << 8;
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x4b,abStack_6c);
  uVar22 = 0;
  if (-1 < iVar12) {
    uVar22 = (uint)abStack_6c[0];
  }
  iVar12 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x43,abStack_6c);
  bVar9 = abStack_6c[0];
  iVar13 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x46,abStack_6c);
  bVar10 = abStack_6c[0];
  iVar14 = icci_smbus_read_byte_data(_g_lt8918_ctrl,0x47,abStack_6c);
  bVar1 = 0;
  if (-1 < iVar11) {
    bVar1 = bVar2;
  }
  printk(0xffffff8009a31b2c,bVar1);
  printk(0xffffff8009a31a8a);
  printk(0xffffff800999f5cc,uVar22 | uVar8);
  printk(0xffffff800999f5cc,uVar20 | uVar6);
  printk(0xffffff800999f5cc,uVar21 | uVar7);
  printk(0xffffff800999f5cc,uVar18 | uVar4);
  printk(0xffffff800999f5cc,uVar15 | uVar3);
  printk(0xffffff8009a31aac);
  bVar2 = 0;
  if (-1 < iVar14) {
    bVar2 = abStack_6c[0];
  }
  printk(0xffffff800999f5cc,bVar2);
  bVar2 = 0;
  if (-1 < iVar12) {
    bVar2 = bVar9;
  }
  printk(0xffffff800999f5cc,bVar2);
  bVar2 = 0;
  if (-1 < iVar13) {
    bVar2 = bVar10;
  }
  printk(0xffffff800999f5cc,bVar2);
  printk(0xffffff800999f5cc,uVar19 | uVar5);
  printk(0xffffff800999f5cc,uVar17 | uVar16);
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


/////// ffffff8008bb8380 vdLT8918L_Normal_Mode body=ffffff8008bb8380-ffffff8008bb8380

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_Normal_Mode(void)

{
  vdLT8918L_MLRX_Init();
  vdLT8918L_Input_Config();
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x10,0);
  msleep(5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x10,0xff);
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0);
  msleep(5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0xff);
  vdLT8918L_Video_check();
  vdLT8918L_TxPll_Output_Config();
  vdLT8918L_TxDPhy_Config();
  vdLT8918L_TxPrtcl_Config();
  return;
}


/////// ffffff8008bb8448 vdLT8918L_RX_Reset body=ffffff8008bb8448-ffffff8008bb8448

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_RX_Reset(void)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x10,0);
  msleep(5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0x10,0xff);
  return;
}


/////// ffffff8008bb84a8 vdLT8918L_TX_DPHY_Logic_Reset body=ffffff8008bb84a8-ffffff8008bb84a8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_TX_DPHY_Logic_Reset(void)

{
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0);
  msleep(5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0xff);
  return;
}


/////// ffffff8008bb8508 vdLT8918L_Pattern_Mode body=ffffff8008bb8508-ffffff8008bb8508

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdLT8918L_Pattern_Mode(void)

{
  vdLT8918L_DesscPll_Init();
  vdLT8918L_TxPll_Output_Config();
  vdLT8918L_PtnData_Config();
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0);
  msleep(5);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xd,0xff);
  vdLT8918L_TxDPhy_Config();
  vdLT8918L_TxPrtcl_Config();
  return;
}


/////// ffffff8008bb8580 vdInit_LT8918L_State body=ffffff8008bb8580-ffffff8008bb8580

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void vdInit_LT8918L_State(void)

{
  int iVar1;
  
  msleep(10);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xff,0x60);
  icci_smbus_write_byte_data(_g_lt8918_ctrl,0xee,1);
  iVar1 = vdLT8918L_CheckID();
  if (iVar1 != 0) {
    msleep(5);
    if ((FlagNormalMode & 1) == 0) {
      printk(0xffffff8009a31b43);
      vdLT8918L_Normal_Mode();
    }
    else {
      printk(0xffffff8009a31b53);
      vdLT8918L_Pattern_Mode();
    }
  }
  return;
}


/////// ffffff8008bb8608 lt8918_suspend body=ffffff8008bb8608-ffffff8008bb8608

undefined8 lt8918_suspend(void)

{
  return 0;
}


/////// ffffff8008bb8610 lt8918_resume body=ffffff8008bb8610-ffffff8008bb8610

undefined8 lt8918_resume(void)

{
  return 0;
}


/////// ffffff8008bb8618 lt8918_probe body=ffffff8008bb8618-ffffff8008bb8618

undefined8 lt8918_probe(void)

{
  int iVar1;
  undefined8 uVar2;
  
  uVar2 = kobject_create_and_add(0xffffff8009a31b68,0);
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_lt8918,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_lt8918_signal,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  printk(0xffffff8009a31b6f);
  return 0;
}


/////// ffffff8008bb8690 lt8918_status_show body=ffffff8008bb8690-ffffff8008bb8690

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void lt8918_status_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  sprintf(param_3,0xffffff8009ad0153,_lt8918_match);
  strlen(param_3);
  return;
}


/////// ffffff8008bb86d0 lt8918_status_store body=ffffff8008bb86d0-ffffff8008bb86d0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8
lt8918_status_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  byte bVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  int iVar7;
  uint uVar8;
  
  if (_g_lt8918_ctrl != 0) {
    printk(0xffffff8009a31b99,param_3);
    bVar1 = *param_3;
    switch(bVar1) {
    case 0x30:
      vdInit_LT8918L_State();
      break;
    case 0x32:
      vdLT8918L_Video_check();
      break;
    case 0x33:
      FlagNormalMode = 1;
      printk(0xffffff8009a31bb6);
      break;
    case 0x34:
      FlagNormalMode = 0;
      printk(0xffffff8009a31be5);
      break;
    case 0x68:
      uVar5 = 0;
      iVar7 = 0;
      iVar6 = 1;
      do {
        uVar8 = (uint)bVar1;
        if ((uVar8 - 0x30 & 0xff) < 10) {
          iVar7 = (iVar7 + uVar8) * 10 + -0x1e0;
        }
        else if (uVar8 == 0x2c) {
          if (uVar5 < 9) {
            iVar7 = iVar7 / 10;
            switch(uVar5) {
            case 0:
              _timing = iVar7;
              break;
            case 1:
              iRamffffff800a14d0fc = iVar7;
              break;
            case 2:
              iRamffffff800a14d100 = iVar7;
              break;
            case 3:
              iRamffffff800a14d104 = iVar7;
              break;
            case 4:
              iRamffffff800a14d10c = iVar7;
              break;
            case 5:
              iRamffffff800a14d110 = iVar7;
              break;
            case 6:
              iRamffffff800a14d114 = iVar7;
              break;
            case 7:
              iRamffffff800a14d118 = iVar7;
              break;
            case 8:
            }
          }
          iVar7 = 0;
          uVar5 = uVar5 + 1;
        }
        bVar1 = param_3[iVar6];
        iVar6 = iVar6 + 1;
      } while (bVar1 != 0);
      iRamffffff800a14d108 =
           iRamffffff800a14d0fc + _timing + iRamffffff800a14d100 + iRamffffff800a14d104;
      _rd_dly = (short)(iVar7 / 10);
      iRamffffff800a14d11c =
           iRamffffff800a14d110 + iRamffffff800a14d10c + iRamffffff800a14d114 + iRamffffff800a14d118
      ;
      printk(0xffffff8009a31c14);
      vdInit_LT8918L_State();
      break;
    case 0x72:
      bVar1 = param_3[1];
      uVar5 = bVar1 - 0x30;
      if (9 < uVar5) {
        uVar8 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar5 = uVar8 - 0x57;
        }
        else {
          uVar5 = uVar8 - 0x37;
          if (0x19 < uVar8 - 0x41) {
            uVar5 = 0;
          }
        }
      }
      bVar1 = param_3[2];
      uVar8 = bVar1 - 0x30;
      if (9 < uVar8) {
        uVar2 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar8 = uVar2 - 0x57;
        }
        else {
          uVar8 = uVar2 - 0x37;
          if (0x19 < uVar2 - 0x41) {
            uVar8 = 0;
          }
        }
      }
      bVar1 = param_3[3];
      uVar2 = bVar1 - 0x30;
      if (9 < uVar2) {
        uVar3 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar2 = uVar3 - 0x57;
        }
        else {
          uVar2 = uVar3 - 0x37;
          if (0x19 < uVar3 - 0x41) {
            uVar2 = 0;
          }
        }
      }
      bVar1 = param_3[4];
      uVar3 = bVar1 - 0x30;
      if (9 < uVar3) {
        uVar4 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar3 = uVar4 - 0x57;
        }
        else {
          uVar3 = uVar4 - 0x37;
          if (0x19 < uVar4 - 0x41) {
            uVar3 = 0;
          }
        }
      }
      _rd_dly = (short)uVar5 * 0x1000 + (short)uVar8 * 0x100 + (short)uVar2 * 0x10 + (short)uVar3;
      break;
    case 0x73:
      reset_camera2();
    }
  }
  return param_4;
}


/////// ffffff8008bb89c8 lt8918_signal_show body=ffffff8008bb89c8-ffffff8008bb89c8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8918_signal_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  if (_g_lt8918_ctrl == 0) {
    uVar1 = 0;
  }
  else {
    mutex_lock(&file_operation);
    if (_sof_freeze_lt8918 == 0) {
      if (_signal_overflow_value_lt8918 == 0) {
        sprintf(param_3,0xffffff8009ad0153,1);
      }
      else {
        sprintf(param_3,0xffffff8009ad0153,0);
        _signal_overflow_value_lt8918 = 0;
      }
    }
    else {
      sprintf(param_3,0xffffff8009ad0153,0);
      _sof_freeze_lt8918 = 0;
    }
    mutex_unlock(&file_operation);
    uVar1 = strlen(param_3);
  }
  return uVar1;
}


/////// ffffff8008bb8a80 lt8918_signal_store body=ffffff8008bb8a80-ffffff8008bb8a80

void lt8918_signal_store(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  strlen(param_3);
  return;
}


/////// ffffff8008bb8a98 init_cci_i2c_dev body=ffffff8008bb8a98-ffffff8008bb8a98

void init_cci_i2c_dev(long param_1)

{
  undefined4 uVar1;
  long *plVar2;
  
  if (param_1 != 0) {
    plVar2 = *(long **)(param_1 + 0xb60);
    if (*(long *)(*(long *)plVar2[2] + 0xe8) == 0) {
      printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
      return;
    }
    if (*(int *)(*(long *)(*(long *)plVar2[2] + 0xe8) + 0x2a8) != 0) {
      uVar1 = (**(code **)(*plVar2 + 0x38))(plVar2,0);
      printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
    }
  }
  return;
}


/////// ffffff8008bb8b10 release_cci_i2c_dev body=ffffff8008bb8b10-ffffff8008bb8b10

void release_cci_i2c_dev(long param_1)

{
  undefined4 uVar1;
  long *plVar2;
  
  if (param_1 != 0) {
    plVar2 = *(long **)(param_1 + 0xb60);
    if (*(long *)(*(long *)plVar2[2] + 0xe8) == 0) {
      printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
      return;
    }
    if (*(int *)(*(long *)(*(long *)plVar2[2] + 0xe8) + 0x2a8) == 0) {
      uVar1 = (**(code **)(*plVar2 + 0x38))(plVar2,1);
      printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
      return;
    }
  }
  return;
}


/////// ffffff8008bb8b90 icci_smbus_read_byte_data body=ffffff8008bb8b90-ffffff8008bb8b90

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int icci_smbus_read_byte_data(long param_1,undefined1 param_2,undefined1 *param_3)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(int *)(param_1 + 0x10) == 1) {
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
        printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
      }
      iVar2 = msm_camera_cci_i2c_read(*(undefined8 *)(param_1 + 0xb60),param_2,auStack_3c,1);
      if (iVar2 < 0) {
        plVar3 = *(long **)(param_1 + 0xb60);
        if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
          printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
        }
        else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
          uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
          printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
        }
      }
    }
    else {
      iVar2 = msm_camera_qup_i2c_read(plVar3,param_2,auStack_3c,1);
    }
    *param_3 = auStack_3c[0];
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


/////// ffffff8008bb8d00 icci_smbus_read_bytes_data body=ffffff8008bb8d00-ffffff8008bb8d00

int icci_smbus_read_bytes_data
              (long param_1,undefined1 param_2,undefined8 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(int *)(param_1 + 0x10) == 1) {
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
        printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
      }
      iVar2 = msm_camera_cci_i2c_read_seq(*(undefined8 *)(param_1 + 0xb60),param_2,param_3,param_4);
      if (iVar2 < 0) {
        plVar3 = *(long **)(param_1 + 0xb60);
        if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
          printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
        }
        else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
          uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
          printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
        }
      }
    }
    else {
      iVar2 = msm_camera_qup_i2c_read_seq(plVar3,param_2,param_3,param_4);
    }
  }
  return iVar2;
}


/////// ffffff8008bb8e40 icci_smbus_write_byte_data body=ffffff8008bb8e40-ffffff8008bb8e40

int icci_smbus_write_byte_data(long param_1,undefined1 param_2,undefined1 param_3)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(int *)(param_1 + 0x10) == 1) {
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
        printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
      }
      iVar2 = msm_camera_cci_i2c_write(*(undefined8 *)(param_1 + 0xb60),param_2,param_3,1);
      if (iVar2 < 0) {
        plVar3 = *(long **)(param_1 + 0xb60);
        if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
          printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
        }
        else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
          uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
          printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
        }
      }
    }
    else {
      iVar2 = msm_camera_qup_i2c_write(plVar3,param_2,param_3,1);
    }
  }
  return iVar2;
}


/////// ffffff8008bb8f78 xs9922b_read_byte_data body=ffffff8008bb8f78-ffffff8008bb8f78

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int xs9922b_read_byte_data(long param_1,undefined2 param_2,undefined1 *param_3)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
      printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
    }
    else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
      uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
      printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
    }
    iVar2 = msm_camera_cci_i2c_read(*(undefined8 *)(param_1 + 0xb60),param_2,auStack_3c,1);
    if (iVar2 < 0) {
      plVar3 = *(long **)(param_1 + 0xb60);
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
        printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
      }
    }
    *param_3 = auStack_3c[0];
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar2;
}


/////// ffffff8008bb90c0 xs9922b_write_byte_data body=ffffff8008bb90c0-ffffff8008bb90c0

int xs9922b_write_byte_data(long param_1,undefined2 param_2,undefined1 param_3)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
      printk(0xffffff8009a31c8c,0xffffff8009a31ca5);
    }
    else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
      uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
      printk(0xffffff8009a31cb6,0xffffff8009a31ca5,uVar1);
    }
    iVar2 = msm_camera_cci_i2c_write(*(undefined8 *)(param_1 + 0xb60),param_2,param_3,1);
    if (iVar2 < 0) {
      plVar3 = *(long **)(param_1 + 0xb60);
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c,0xffffff8009a31ccd);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
        printk(0xffffff8009a31ce1,0xffffff8009a31ccd,uVar1);
      }
    }
  }
  return iVar2;
}


/////// ffffff8008bb91d8 xs9922b_i2c_write_array body=ffffff8008bb91d8-ffffff8008bb91d8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int xs9922b_i2c_write_array(long param_1,long param_2)

{
  byte bVar1;
  ushort uVar2;
  int iVar3;
  long lVar4;
  uint uVar5;
  uint uVar6;
  ulong uVar7;
  ushort *puVar8;
  byte *pbVar9;
  long lStack_50;
  undefined2 uStack_48;
  undefined8 uStack_44;
  undefined2 uStack_3c;
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (param_2 == 0) {
    iVar3 = -2;
  }
  else {
    mutex_lock(&xs9922b_i2c_operation);
    uVar5 = 0;
    uVar7 = 0;
    while( true ) {
      uVar6 = (uint)uVar7;
      if ((*(short *)(param_1 + (-(uVar7 >> 0x1f) & 0xfffffffc00000000 | uVar7 << 2)) == -1) &&
         (*(char *)(param_1 + (long)(int)uVar6 * 4 + 2) == -1)) break;
      uVar7 = (ulong)(uVar6 + 1);
      uVar5 = uVar5 + 8;
    }
    uStack_48 = (undefined2)uVar7;
    lVar4 = __kmalloc(uVar5 & 0x7fff8,0x14080c0);
    if (lVar4 == 0) {
      kfree();
      iVar3 = -0xc;
    }
    else {
      if ((uVar7 & 0xffff) != 0) {
        uVar7 = 0;
        puVar8 = (ushort *)(lVar4 + 2);
        pbVar9 = (byte *)(param_1 + 3);
        do {
          uVar2 = *(ushort *)(pbVar9 + -3);
          uVar7 = uVar7 + 1;
          bVar1 = pbVar9[-1];
          *(uint *)(puVar8 + 1) = (uint)*pbVar9;
          puVar8[-1] = uVar2;
          *puVar8 = (ushort)bVar1;
          puVar8 = puVar8 + 4;
          pbVar9 = pbVar9 + 4;
        } while (uVar7 != (uVar6 & 0xffff));
      }
      uStack_3c = 0x3c;
      uStack_44 = 0x100000002;
      lStack_50 = lVar4;
      init_cci_i2c_dev(param_2);
      iVar3 = (**(code **)(**(long **)(param_2 + 0xb60) + 0x20))
                        (*(long **)(param_2 + 0xb60),&lStack_50);
      if (iVar3 < 0) {
        release_cci_i2c_dev(param_2);
      }
      mutex_unlock(&xs9922b_i2c_operation);
      kfree(lVar4);
    }
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return iVar3;
}


/////// ffffff8008bb9340 init_sensor_xs9922b body=ffffff8008bb9340-ffffff8008bb9340

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void init_sensor_xs9922b(undefined8 param_1)

{
  printk(0xffffff8009a31cfb);
  _g_xs9922b_ctrl = param_1;
  return;
}


/////// ffffff8008bb9370 xs9922b_read body=ffffff8008bb9370-ffffff8008bb9370

undefined8 xs9922b_read(void)

{
  printk(0xffffff8009a31dfb);
  return 0;
}


/////// ffffff8008bb9390 xs9922b_write body=ffffff8008bb9390-ffffff8008bb9390

undefined8 xs9922b_write(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  printk(0xffffff8009a31e1c);
  return param_3;
}


/////// ffffff8008bb93c0 xs9922b_ioctl body=ffffff8008bb93c0-ffffff8008bb93c0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 xs9922b_ioctl(undefined8 param_1,uint param_2,ulong param_3)

{
  undefined8 *puVar1;
  bool bVar2;
  int iVar3;
  undefined8 uVar4;
  long lVar5;
  ulong uVar6;
  ulong uVar7;
  undefined2 uStack_40;
  undefined1 uStack_3e;
  undefined1 auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  printk(0xffffff8009a31e3e);
  if ((param_2 >> 8 & 0xff) == 0x78) {
    if (2 < (param_2 & 0xff)) {
      uVar4 = 0xffffff8009a31e84;
      goto LAB_ffffff8008bb9420;
    }
    if ((param_2 >> 0x1e & 1) == 0) {
      if ((int)param_2 < 0) {
        puVar1 = (undefined8 *)sp_el0;
        uVar7 = (ulong)(param_2 >> 0x10 & 0x3fff);
        if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
           (uVar6 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
          uVar6 = param_3 & (long)(param_3 << 8) >> 8;
        }
        bVar2 = CARRY8(uVar6,uVar7);
        uVar6 = uVar6 + uVar7;
        uVar7 = 0;
        if (!bVar2 || uVar6 == 0) {
          uVar7 = puVar1[8];
        }
        if (bVar2) {
          uVar6 = 0xffffffffffffffff;
        }
        uVar4 = 0xfffffffffffffff2;
        if ((CARRY8(uVar6,~uVar7) || CARRY8(uVar6 + ~uVar7,(ulong)bVar2)) && uVar6 != uVar7 + !bVar2
           ) goto LAB_ffffff8008bb9430;
        goto LAB_ffffff8008bb94f8;
      }
      goto LAB_ffffff8008bb9464;
    }
    puVar1 = (undefined8 *)sp_el0;
    uVar7 = (ulong)(param_2 >> 0x10 & 0x3fff);
    if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
       (uVar6 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
      uVar6 = param_3 & (long)(param_3 << 8) >> 8;
    }
    bVar2 = CARRY8(uVar6,uVar7);
    uVar6 = uVar6 + uVar7;
    uVar7 = 0;
    if (!bVar2 || uVar6 == 0) {
      uVar7 = puVar1[8];
    }
    if (bVar2) {
      uVar6 = 0xffffffffffffffff;
    }
    uVar4 = 0xfffffffffffffff2;
    if ((CARRY8(uVar6,~uVar7) || CARRY8(uVar6 + ~uVar7,(ulong)bVar2)) && uVar6 != uVar7 + !bVar2)
    goto LAB_ffffff8008bb9430;
LAB_ffffff8008bb94f8:
    if (param_2 == 0x40017802) {
      puVar1 = (undefined8 *)sp_el0;
      if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
         (uVar7 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
        uVar7 = param_3 & (long)(param_3 << 8) >> 8;
      }
      bVar2 = 0xfffffffffffffffb < uVar7;
      uVar7 = uVar7 + 4;
      uVar6 = 0;
      if (!bVar2 || uVar7 == 0) {
        uVar6 = puVar1[8];
      }
      if (bVar2) {
        uVar7 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar7,~uVar6) || CARRY8(uVar7 + ~uVar6,(ulong)bVar2)) && uVar7 != uVar6 + !bVar2)
      {
        lVar5 = 4;
LAB_ffffff8008bb9730:
        memset(auStack_3c + -lVar5,0,lVar5);
      }
      else {
        if ((param_3 & (long)(param_3 << 8) >> 8 & (puVar1[8] ^ 0xffffffffffffffff)) != 0) {
          param_3 = 0;
        }
        lVar5 = __arch_copy_from_user(&uStack_40,param_3,4);
        if (lVar5 != 0) goto LAB_ffffff8008bb9730;
      }
      uVar4 = 0xffffffffffffffe7;
      if ((int)lVar5 != 0) {
        uVar4 = 0xfffffffffffffff2;
      }
      goto LAB_ffffff8008bb9430;
    }
    if (param_2 == 0x40017801) {
      puVar1 = (undefined8 *)sp_el0;
      if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
         (uVar7 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
        uVar7 = param_3 & (long)(param_3 << 8) >> 8;
      }
      bVar2 = 0xfffffffffffffffb < uVar7;
      uVar7 = uVar7 + 4;
      uVar6 = 0;
      if (!bVar2 || uVar7 == 0) {
        uVar6 = puVar1[8];
      }
      if (bVar2) {
        uVar7 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar7,~uVar6) || CARRY8(uVar7 + ~uVar6,(ulong)bVar2)) && uVar7 != uVar6 + !bVar2)
      {
        lVar5 = 4;
LAB_ffffff8008bb9758:
        memset(auStack_3c + -lVar5,0,lVar5);
        if ((int)lVar5 != 0) goto LAB_ffffff8008bb9464;
      }
      else {
        if ((param_3 & (long)(param_3 << 8) >> 8 & (puVar1[8] ^ 0xffffffffffffffff)) != 0) {
          param_3 = 0;
        }
        lVar5 = __arch_copy_from_user(&uStack_40,param_3,4);
        if (lVar5 != 0) goto LAB_ffffff8008bb9758;
      }
      xs9922b_write_byte_data(_g_xs9922b_ctrl,uStack_40,uStack_3e);
LAB_ffffff8008bb96f8:
      uVar4 = 0;
      goto LAB_ffffff8008bb9430;
    }
    if (param_2 == 0x80017800) {
      puVar1 = (undefined8 *)sp_el0;
      if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
         (uVar7 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
        uVar7 = param_3 & (long)(param_3 << 8) >> 8;
      }
      bVar2 = 0xfffffffffffffffb < uVar7;
      uVar7 = uVar7 + 4;
      uVar6 = 0;
      if (!bVar2 || uVar7 == 0) {
        uVar6 = puVar1[8];
      }
      if (bVar2) {
        uVar7 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar7,~uVar6) || CARRY8(uVar7 + ~uVar6,(ulong)bVar2)) && uVar7 != uVar6 + !bVar2)
      {
        lVar5 = 4;
LAB_ffffff8008bb970c:
        memset(auStack_3c + -lVar5,0,lVar5);
        if ((int)lVar5 != 0) goto LAB_ffffff8008bb9464;
      }
      else {
        uVar7 = param_3;
        if ((param_3 & (long)(param_3 << 8) >> 8 & (puVar1[8] ^ 0xffffffffffffffff)) != 0) {
          uVar7 = 0;
        }
        lVar5 = __arch_copy_from_user(&uStack_40,uVar7,4);
        if (lVar5 != 0) goto LAB_ffffff8008bb970c;
      }
      xs9922b_read_byte_data(_g_xs9922b_ctrl,uStack_40,(ulong)&uStack_40 | 2);
      if (((*(byte *)((long)puVar1 + 0x6e) >> 5 & 1) != 0) ||
         (uVar7 = param_3, ((uint)*puVar1 >> 0x18 & 1) != 0)) {
        uVar7 = param_3 & (long)(param_3 << 8) >> 8;
      }
      bVar2 = 0xfffffffffffffffb < uVar7;
      uVar7 = uVar7 + 4;
      uVar6 = 0;
      if (!bVar2 || uVar7 == 0) {
        uVar6 = puVar1[8];
      }
      if (bVar2) {
        uVar7 = 0xffffffffffffffff;
      }
      if ((CARRY8(uVar7,~uVar6) || CARRY8(uVar7 + ~uVar6,(ulong)bVar2)) && uVar7 != uVar6 + !bVar2)
      {
LAB_ffffff8008bb9464:
        uVar4 = 0xfffffffffffffff2;
        goto LAB_ffffff8008bb9430;
      }
      if ((param_3 & (long)(param_3 << 8) >> 8 & (puVar1[8] ^ 0xffffffffffffffff)) != 0) {
        param_3 = 0;
      }
      iVar3 = __arch_copy_to_user(param_3,&uStack_40,4);
      if (iVar3 != 0) goto LAB_ffffff8008bb9464;
      goto LAB_ffffff8008bb96f8;
    }
  }
  else {
    uVar4 = 0xffffff8009a31e58;
LAB_ffffff8008bb9420:
    printk(uVar4,0xffffff8009a31e76);
  }
  uVar4 = 0xffffffffffffffe7;
LAB_ffffff8008bb9430:
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}


/////// ffffff8008bb9780 xs9922b_open body=ffffff8008bb9780-ffffff8008bb9780

undefined8 xs9922b_open(void)

{
  printk(0xffffff8009a31ea7);
  return 0;
}


/////// ffffff8008bb97a0 xs9922b_release body=ffffff8008bb97a0-ffffff8008bb97a0

undefined8 xs9922b_release(void)

{
  printk(0xffffff8009a31ec8);
  return 0;
}


/////// ffffff8008bb97c0 xs9922b_probe body=ffffff8008bb97c0-ffffff8008bb97c0

undefined8 xs9922b_probe(void)

{
  int iVar1;
  undefined8 uVar2;
  
  uVar2 = kobject_create_and_add(0xffffff8009a31ef0,0);
  iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_xs9922b,0);
  if (iVar1 < 0) {
    kobject_del(uVar2);
  }
  __mutex_init(&xs9922b_i2c_operation,0xffffff8009a31ef8,&xs9922b_probe___key);
  printk(0xffffff8009a31f0f);
  return 0;
}


/////// ffffff8008bb9838 xs9922b_show body=ffffff8008bb9838-ffffff8008bb9838

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void xs9922b_show(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  uint uVar1;
  undefined1 uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  undefined8 uVar7;
  undefined1 auStack_4c [4];
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  if (_g_xs9922b_ctrl == 0) {
    printk(0xffffff8009a31f3a);
    uVar7 = 0;
  }
  else {
    xs9922b_read_byte_data(_g_xs9922b_ctrl,1,auStack_4c);
    uVar2 = auStack_4c[0];
    uVar3 = get_sensor_signal_type(auStack_4c[0]);
    printk(0xffffff8009a31f60,uVar2);
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x1001,auStack_4c);
    uVar2 = auStack_4c[0];
    uVar4 = get_sensor_signal_type(auStack_4c[0]);
    printk(0xffffff8009a31f8e,uVar2);
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x2001,auStack_4c);
    uVar2 = auStack_4c[0];
    uVar5 = get_sensor_signal_type(auStack_4c[0]);
    printk(0xffffff8009a31fbc,uVar2);
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x3001,auStack_4c);
    uVar6 = get_sensor_signal_type(auStack_4c[0]);
    printk(0xffffff8009a31fea,auStack_4c[0]);
    if (((((uVar3 != uVar4) || (uVar5 != uVar6)) || (6 < uVar3)) || (uVar5 != uVar3)) &&
       (uVar1 = uVar3 - 1, uVar3 = 7,
       ((5 < uVar6 - 1 || 5 < uVar5 - 1) || 5 < uVar4 - 1) || 5 < uVar1)) {
      uVar3 = 8;
    }
    sprintf(param_3,0xffffff8009ad0153,uVar3);
    uVar7 = strlen(param_3);
  }
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar7);
  }
  return;
}


/////// ffffff8008bb99d0 xs9922b_store body=ffffff8008bb99d0-ffffff8008bb99d0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 xs9922b_store(undefined8 param_1,undefined8 param_2,char *param_3,undefined8 param_4)

{
  byte bVar1;
  undefined8 uVar2;
  uint uVar3;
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
    uVar2 = 0x40f1;
    goto code_r0xffffff8008bb9ab8;
  case '1':
    reset_camera2();
    printk(0xffffff8009a32018);
    break;
  case '2':
    printk(0xffffff8009a3204c);
    xs9922b_i2c_write_array(&INIT0_REG_ARRAY,_g_xs9922b_ctrl);
    break;
  case '3':
    xs9922b_read_byte_data(_g_xs9922b_ctrl,0x1000,auStack_2c);
    uVar2 = 0x1e10;
code_r0xffffff8008bb9ab8:
    xs9922b_read_byte_data(_g_xs9922b_ctrl,uVar2,auStack_2c);
    break;
  default:
    if (*param_3 == 'r') {
      bVar1 = param_3[1];
      uVar3 = bVar1 - 0x30;
      if (9 < uVar3) {
        uVar4 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar3 = uVar4 - 0x57;
        }
        else {
          uVar3 = uVar4 - 0x37;
          if (0x19 < uVar4 - 0x41) {
            uVar3 = 0;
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
      uVar6 = uVar3 * 0x1000 + uVar4 * 0x100 + uVar5 * 0x10 + uVar6;
      xs9922b_read_byte_data(_g_xs9922b_ctrl,uVar6,auStack_2c);
      printk(0xffffff8009a32080,uVar6 & 0xffff,auStack_2c);
    }
  }
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_4;
}


/////// ffffff8008bb9bd8 get_sensor_signal_type body=ffffff8008bb9bd8-ffffff8008bb9bd8

undefined8 get_sensor_signal_type(undefined4 param_1)

{
  undefined8 uVar1;
  
  uVar1 = 1;
  switch(param_1) {
  case 0x40:
  case 0x80:
    goto code_r0xffffff8008bb9c24;
  case 0x41:
  case 0x81:
    return 2;
  case 0x42:
  case 0x82:
    return 3;
  case 0x43:
  case 0x83:
    return 4;
  case 0x44:
  case 0x84:
    return 5;
  case 0x45:
  case 0x85:
    uVar1 = 6;
code_r0xffffff8008bb9c24:
    return uVar1;
  default:
    return 0;
  }
}


/////// ffffff8009c5dda8 zxw_pr2000_init body=ffffff8009c5dda8-ffffff8009c5dda8

void zxw_pr2000_init(void)

{
  __platform_driver_register(&pr2000_driver,0);
  return;
}


/////// ffffff8009c5ddc8 lt8918_init body=ffffff8009c5ddc8-ffffff8009c5ddc8

void lt8918_init(void)

{
  __platform_driver_register(&lt8918_driver,0);
  return;
}


/////// ffffff8009c5dde8 xs9922b_init body=ffffff8009c5dde8-ffffff8009c5dde8

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong xs9922b_init(void)

{
  undefined4 *puVar1;
  long lVar2;
  undefined4 uVar3;
  uint uVar4;
  uint *puVar5;
  ulong uVar6;
  
  _my_hello_dev = kmem_cache_alloc_trace(uRamffffff8009add628,0x14080c0,0x78);
  uVar3 = _NUMBER_OF_DEVICES;
  if (_my_hello_dev == 0) {
    printk(0xffffff8009a31d1d,0xffffff8009a31d33);
    uVar6 = 0xfffffff4;
  }
  else {
    puVar5 = (uint *)(_my_hello_dev + 8);
    *puVar5 = _XS9922B_MINOR | _XS9922B_MAJOR << 0x14;
    uVar4 = alloc_chrdev_region(puVar5,0,uVar3,0xffffff8009a31ef0);
    _XS9922B_MAJOR = *(uint *)(_my_hello_dev + 8) >> 0x14;
    if (uVar4 == 0) {
      printk(0xffffff8009a31d62);
      cdev_init(_my_hello_dev + 0x10,&xs9922b_fops);
      puVar1 = (undefined4 *)(_my_hello_dev + 8);
      lVar2 = _my_hello_dev + 0x10;
      *(undefined8 *)(_my_hello_dev + 0x50) = 0;
      uVar4 = cdev_add(lVar2,*puVar1,1);
      if (uVar4 == 0) {
        printk(0xffffff8009a31d88);
        uVar6 = __class_create(0,0xffffff8009a31da9,&xs9922b_init___key);
        _my_class = uVar6;
        if (uVar6 < 0xfffffffffffff001) {
          uVar6 = device_create(uVar6,0,*(undefined4 *)(_my_hello_dev + 8),0,0xffffff8009a31dd5,0);
          if (uVar6 < 0xfffffffffffff001) {
            uVar6 = __platform_driver_register(&xs9922b_driver,0);
            uVar6 = uVar6 & 0xffffffff;
            goto LAB_ffffff8009c5dfbc;
          }
          printk(0xffffff8009a31ddf,0xffffff8009a31d33);
          device_destroy(_my_class,*(undefined4 *)(_my_hello_dev + 8));
        }
        else {
          printk(0xffffff8009a31dba,0xffffff8009a31d33);
        }
        cdev_del(_my_hello_dev + 0x10);
      }
      else {
        uVar6 = (ulong)uVar4;
        printk(0xffffff8009a31d71,0xffffff8009a31d33);
      }
      unregister_chrdev_region(*(undefined4 *)(_my_hello_dev + 8),1);
    }
    else {
      uVar6 = (ulong)uVar4;
      printk(0xffffff8009a31d40,0xffffff8009a31d33);
    }
    kfree(_my_hello_dev);
  }
LAB_ffffff8009c5dfbc:
  return uVar6 & 0xffffffff;
}


/////// ffffff8009c8cab0 zxw_pr2000_exit body=ffffff8009c8cab0-ffffff8009c8cab0

void zxw_pr2000_exit(void)

{
  return;
}


/////// ffffff8009c8cab8 lt8918_exit body=ffffff8009c8cab8-ffffff8009c8cab8

void lt8918_exit(void)

{
  return;
}


/////// ffffff8009c8cac0 xs9922b_exit body=ffffff8009c8cac0-ffffff8009c8cac0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void xs9922b_exit(void)

{
  cdev_del(_my_hello_dev + 0x10);
  unregister_chrdev_region(*(undefined4 *)(_my_hello_dev + 8),1);
  device_destroy(_my_class,*(undefined4 *)(_my_hello_dev + 8));
  class_destroy(_my_class);
  return;
}


