/* gt9xx_virtual_keys_register @ 0xffffff80088b7928/*gt9xx_virtual_keys_register*/ body ffffff80088b7928-ffffff80088b796b */

void gt9xx_virtual_keys_register(undefined8 param_1,undefined8 param_2,void *param_3)

{
  ulong n;
  
  n = strlen(&virtual_key_maps);
  memcpy(param_3,&virtual_key_maps,n);
  strlen(&virtual_key_maps);
  return;
}


