/* init_lt8911exb @ 0xffffff80087a8ee0/*init_lt8911exb*/ body ffffff80087a8ee0-ffffff80087a909f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void init_lt8911exb(int param_1,int param_2,undefined8 param_3,int param_4,int param_5)

{
  int iVar1;
  byte bVar2;
  int iVar3;
  undefined8 uVar4;
  
  iVar3 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  if (_lt8911_probe_success != 0) {
    if (param_5 - 1U < 9) {
      Level = (char)param_5 + '\x02';
    }
    if ((param_1 == 0x780) && (param_2 == 0x4b0)) {
      if (iVar3 == 0xc) {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV1_1920x1200;
      }
      else {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV2_1920x1200;
        if (iVar3 != 0xd) {
          _MIPI_Timing = &MIPI_Timing_1920x1200;
        }
      }
    }
    else {
      msleep(500);
      _MIPI_Timing = &MIPI_Timing_1920x1080;
    }
    iVar1 = _chip_reset_gpio;
    iVar3 = 0x3c;
    if (0xe < param_4) {
      iVar3 = param_4;
    }
    *(int *)(_MIPI_Timing + 0x28) = (*(int *)(_MIPI_Timing + 0x28) * iVar3) / 0x3c;
    if (-1 < iVar1) {
      uVar4 = gpio_to_desc();
      gpiod_set_raw_value(uVar4,0);
      msleep(100);
      uVar4 = gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value(uVar4,1);
      msleep(100);
    }
    LT8911EXB_eDP_Video_cfg();
    LT8911EXB_init();
    bVar2 = DpcdRead(0x10a);
    Read_DPCD010A = bVar2 & 1;
    printk(0xffffff800999f921/*<KERN_3>"\r\n"*/);
    printk(0xffffff800999f5d1/*<KERN_3>"%s%d\n"*/,0xffffff800999f926/*"\r\nDPCD010Ah:%x,"*/,Read_DPCD010A);
    ScrambleMode = Read_DPCD010A != 0;
    LT8911EX_link_train();
    LT8911EX_TxSwingPreSet();
    LT8911EXB_LinkTrainResultCheck();
    LT8911EX_link_train_result();
    LT8911EXB_video_check();
    PCR_Status();
    printk(0xffffff800999f962/*<KERN_3>"===============init_lt8911exb==============\n"*/);
  }
  return;
}


