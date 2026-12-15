/* dsi_panel_enable @ 0xffffff80087a10e0/*dsi_panel_enable*/ body ffffff80087a10e0-ffffff80087a126f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int dsi_panel_enable(undefined8 *param_1)

{
  int iVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  int iVar5;
  
  iVar1 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff800999b82e/*"ScreenBitDepth"*/);
  uVar2 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  uVar3 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971d4/*"ScreenWidth"*/);
  uVar4 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971e0/*"ScreenHeight"*/);
  if (param_1 == (undefined8 *)0x0) {
    printk(0xffffff800999b4a4/*<KERN_3>"msm-dsi-panel:[%s:%d] Invalid params\n"*/,0xffffff800999b83d/*"dsi_panel_enable"*/,0x115f);
    iVar5 = -0x16;
  }
  else {
    mutex_lock(param_1 + 0x68);
    iVar5 = dsi_panel_tx_cmd_set(param_1,1);
    if (iVar5 == 0) {
      *(undefined1 *)(param_1 + 0xc4) = 1;
    }
    else {
      printk(0xffffff800999b84e/*<KERN_3>"msm-dsi-panel:[%s:%d] [%s] failed to send DSI_CMD_SET_ON cmds, rc=%d\n"*/,0xffffff800999b83d/*"dsi_panel_enable"*/,0x1168,*param_1,iVar5);
    }
    if ((iVar1 == 0) && (iVar5 = dsi_panel_tx_cmd_set(param_1,0x17), iVar5 != 0)) {
      printk(0xffffff800999b896/*<KERN_3>"msm-dsi-panel:[%s:%d] [%s] failed to send DSI_CMD_SET_8BIT_ON cmds, rc=%d\n"*/,0xffffff800999b83d/*"dsi_panel_enable"*/,0x1170,*param_1,iVar5);
    }
    mutex_unlock(param_1 + 0x68);
    InitGM8775(iVar1 == 0,uVar2,uVar3,uVar4);
    InitLt8912b(_panel_chip_type,uVar2);
    printk(0xffffff800999b8e3/*<KERN_3>"msm-dsi-panel:[%s:%d] =============dsi_panel_enable===============\n"*/,0xffffff800999b83d/*"dsi_panel_enable"*/,0x1177);
  }
  return iVar5;
}


