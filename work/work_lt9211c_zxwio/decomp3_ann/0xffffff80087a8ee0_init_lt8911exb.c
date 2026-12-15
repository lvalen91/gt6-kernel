/* init_lt8911exb @ 0xffffff80087a8ee0/*init_lt8911exb*/ body ffffff80087a8ee0-ffffff80087a909f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong init_lt8911exb(int param_1,int param_2,undefined8 param_3,int param_4,int param_5)

{
  byte bVar1;
  int iVar2;
  uint uVar3;
  ulong uVar4;
  
  uVar4 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  if (_lt8911_probe_success != 0) {
    if (param_5 - 1U < 9) {
      Level = (char)param_5 + '\x02';
    }
    if ((param_1 == 0x780) && (param_2 == 0x4b0)) {
      if ((int)uVar4 == 0xc) {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV1_1920x1200;
      }
      else {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV2_1920x1200;
        if ((int)uVar4 != 0xd) {
          _MIPI_Timing = &MIPI_Timing_1920x1200;
        }
      }
    }
    else {
      msleep(500);
      _MIPI_Timing = &MIPI_Timing_1920x1080;
    }
    uVar3 = _chip_reset_gpio;
    iVar2 = 0x3c;
    if (0xe < param_4) {
      iVar2 = param_4;
    }
    *(int *)(_MIPI_Timing + 0x28) = (*(int *)(_MIPI_Timing + 0x28) * iVar2) / 0x3c;
    if (-1 < (int)uVar3) {
      gpio_to_desc(uVar3);
      gpiod_set_raw_value();
      msleep(100);
      gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value();
      msleep(100);
    }
    LT8911EXB_eDP_Video_cfg();
    LT8911EXB_init();
    bVar1 = DpcdRead(0x10a);
    Read_DPCD010A = bVar1 & 1;
    printk((char *)0xffffff800999f921/*<KERN_3>"\r\n"*/);
    iVar2 = printk((char *)0xffffff800999f5d1/*<KERN_3>"%s%d\n"*/,0xffffff800999f926/*"\r\nDPCD010Ah:%x,"*/,(ulong)Read_DPCD010A);
    ScrambleMode = Read_DPCD010A != 0;
    LT8911EX_link_train(iVar2);
    LT8911EX_TxSwingPreSet();
    LT8911EXB_LinkTrainResultCheck();
    LT8911EX_link_train_result();
    LT8911EXB_video_check();
    PCR_Status();
    uVar3 = printk((char *)0xffffff800999f962/*<KERN_3>"===============init_lt8911exb==============\n"*/);
    uVar4 = (ulong)uVar3;
  }
  return uVar4;
}


