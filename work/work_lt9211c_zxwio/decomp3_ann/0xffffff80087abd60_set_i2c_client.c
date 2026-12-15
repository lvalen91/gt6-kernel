/* set_i2c_client @ 0xffffff80087abd60/*set_i2c_client*/ body ffffff80087abd60-ffffff80087abd9f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void set_i2c_client(long param_1)

{
  long lVar1;
  
  lVar1 = devm_kmalloc(param_1 + 0x20,0x330,0x14080c0);
  _g_client = 0;
  if (lVar1 != 0) {
    _g_client = param_1;
  }
  return;
}


