/* parse_chip_cmd_lines @ 0xffffff8009c4d090/*parse_chip_cmd_lines*/ body ffffff8009c4d090-ffffff8009c4d0f3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 parse_chip_cmd_lines(undefined8 param_1)

{
  long lVar1;
  char acStack_7c [100];
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  strcpy(acStack_7c,param_1);
  lVar1 = simple_strtol(acStack_7c,(char **)0x0,10);
  _panel_chip_type = (undefined4)lVar1;
  if (___stack_chk_guard != lStack_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


