/* dsi_panel_post_enable @ 0xffffff80087a1270/*dsi_panel_post_enable*/ body ffffff80087a1270-ffffff80087a13cb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int dsi_panel_post_enable(undefined8 *param_1)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  
  if (param_1 == (undefined8 *)0x0) {
    printk(0xffffff800999ad31/*<KERN_3>"msm-dsi-panel:[%s:%d] invalid params\n"*/,0xffffff800999b929/*"dsi_panel_post_enable"*/,0x1182);
    iVar1 = -0x16;
  }
  else {
    mutex_lock(param_1 + 0x68);
    iVar1 = dsi_panel_tx_cmd_set(param_1,2);
    if (iVar1 == 0) {
      if (_first_init == 0) {
        iVar2 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b82e/*"ScreenBitDepth"*/);
        uVar3 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971d4/*"ScreenWidth"*/);
        uVar4 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971e0/*"ScreenHeight"*/);
        uVar5 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b98c/*"FrameRate"*/);
        uVar6 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b996/*"EDPDriveStrength"*/);
        init_lt8911exb(uVar3,uVar4,iVar2 != 0,uVar5,uVar6);
        lt9211d_mipi2lvds_init();
      }
      else {
        _first_init = 0;
      }
      printk(0xffffff800999b9a7/*<KERN_3>"msm-dsi-panel:[%s:%d] =============dsi_panel_post_enable===============\n"*/,0xffffff800999b929/*"dsi_panel_post_enable"*/,0x119e);
    }
    else {
      printk(0xffffff800999b93f/*<KERN_3>"msm-dsi-panel:[%s:%d] [%s] failed to send DSI_CMD_SET_POST_ON cmds, rc=%d\n"*/,0xffffff800999b929/*"dsi_panel_post_enable"*/,0x118b,*param_1,iVar1);
    }
    mutex_unlock(param_1 + 0x68);
  }
  return iVar1;
}


