/* lt9211c_probe @ 0xffffff8008bc3758/*lt9211c_probe*/ body ffffff8008bc3758-ffffff8008bc385f */

undefined8 lt9211c_probe(undefined8 param_1)

{
  int iVar1;
  void *kobj;
  
  kobject_create_and_add((char *)0xffffff8009a30aee/*"lt9211"*/,(void *)0x0);
  iVar1 = sysfs_create_file_ns(kobj,&dev_attr_lt9211,(void *)0x0);
  if (iVar1 < 0) {
    kobject_del(kobj);
  }
  iVar1 = sysfs_create_file_ns(kobj,&dev_attr_lt9211_resolution,(void *)0x0);
  if (iVar1 < 0) {
    kobject_del(kobj);
  }
  iVar1 = sysfs_create_file_ns(kobj,&dev_attr_lt9211_status,(void *)0x0);
  if (iVar1 < 0) {
    kobject_del(kobj);
  }
  memset(&g_mstLt9211cVideoTiming,0,0x38);
  Mod_LT9211C_System_Init(param_1);
  Mod_LT9211C_Reset();
  __mutex_init(&lt9211c_i2c_operation,0xffffff8009a33993/*"&lt9211c_i2c_operation"*/,&lt9211c_probe___key);
  __mutex_init(&lt9211c_file_operation,0xffffff8009a339aa/*"&lt9211c_file_operation"*/,&lt9211c_probe___key_11);
  memset(&buf_bak,0,300);
  printk((char *)0xffffff8009a339c2/*<KERN_3>"==========lt9211c_probe================\n"*/);
  return 0;
}


