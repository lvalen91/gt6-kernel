/* dsi_panel_post_enable @ 0xffffff80087a1270 body ffffff80087a1270-ffffff80087a13cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong dsi_panel_post_enable(undefined8 *param_1)

{
  uint uVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  ulong uVar7;
  
  if (param_1 == (undefined8 *)0x0) {
    printk((char *)0xffffff800999ad31,0xffffff800999b929,0x1182);
    uVar7 = 0xffffffea;
  }
  else {
    mutex_lock(param_1 + 0x68);
    uVar1 = dsi_panel_tx_cmd_set(param_1,2);
    uVar7 = (ulong)uVar1;
    if (uVar1 == 0) {
      if (_first_init == 0) {
        iVar2 = GetIniKeyInt(0xffffff80099971bf,0xffffff800999b82e);
        uVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971d4);
        uVar4 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971e0);
        uVar5 = GetIniKeyInt(0xffffff80099971bf,0xffffff800999b98c);
        uVar6 = GetIniKeyInt(0xffffff80099971bf,0xffffff800999b996);
        init_lt8911exb(uVar3,uVar4,iVar2 != 0,uVar5,uVar6);
        lt9211d_mipi2lvds_init();
      }
      else {
        _first_init = 0;
      }
      printk((char *)0xffffff800999b9a7,0xffffff800999b929,0x119e);
    }
    else {
      printk((char *)0xffffff800999b93f,0xffffff800999b929,0x118b,*param_1,uVar7);
    }
    mutex_unlock(param_1 + 0x68);
  }
  return uVar7;
}


