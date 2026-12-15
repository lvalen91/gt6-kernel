/* gt9xx_virtual_exchange_store @ 0xffffff80088b79a0/*gt9xx_virtual_exchange_store*/ body ffffff80088b79a0-ffffff80088b7a4f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8
gt9xx_virtual_exchange_store(undefined8 param_1,undefined8 param_2,char *param_3,undefined8 param_4)

{
  int iVar1;
  uint uStack_2c;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  iVar1 = sscanf(param_3,(char *)0xffffff80099da78c/*"%d"*/,&uStack_2c);
  if (iVar1 == 1) {
    printk((char *)0xffffff80099bd52d/*a6xx_gmu_dtcm_registers+0xc59d*/,0xffffff80099bd550/*"gt9xx_virtual_exchange_store"*/,(ulong)uStack_2c);
    _gt9xx_key_exchange_enable = (uint)(uStack_2c != 0);
    iVar1 = printk((char *)0xffffff80099bd56d/*a6xx_gmu_dtcm_registers+0xc5dd*/,0xffffff80099bd550/*"gt9xx_virtual_exchange_store"*/);
  }
  else {
    param_4 = 0xffffffffffffffea;
  }
  if (___stack_chk_guard != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar1);
  }
  return param_4;
}


