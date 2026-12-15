/* Mod_MipiRx_StateHandler @ 0xffffff8008bba2a8/*Mod_MipiRx_StateHandler*/ body ffffff8008bba2a8-ffffff8008bba407 */

void Mod_MipiRx_StateHandler(void)

{
  char cVar1;
  ulong uVar2;
  undefined8 uVar3;
  
  switch(uRamffffff800a2df7a4) {
  case 1:
    memset(&g_stMipiRxPcrPara,0,0xc);
    memset(&g_stLt9211cMipiRxVidTiming_Get,0,0x12);
    uVar3 = 2;
    break;
  case 2:
    Lt9211c_Drv_MipiRx_Phy_PowerOn();
    Lt9211c_Drv_MipiRx_Clk_Sel();
    Drv_System_VidChkClk_Src_Sel(3);
    Drv_System_VidChk_Src_Sel(5);
    Drv_System_ActRx_Sel(1);
    Lt9211c_Drv_MipiRx_Input_Sel();
    Lt9211c_Drv_MipiRx_Lane_Set();
code_r0xffffff8008bba3f4/*"`"*/:
    uVar3 = 3;
    break;
  case 3:
    cVar1 = Lt9211c_Drv_MipiRx_VideTiming_Get();
    if (cVar1 != '\x01') {
      return;
    }
    uRamffffff800a2df7a3 = Lt9211c_Drv_MipiRx_VideFmt_Get(uRamffffff800a2df802);
    cVar1 = Lt9211c_Drv_MipiRx_VideTiming_Sel();
    if (cVar1 == '\x01') {
      uVar3 = 4;
    }
    else {
      printk(0xffffff80099a00ae/*<KERN_3>"No Video Timing Matched\n"*/);
      uVar3 = 2;
    }
    break;
  case 4:
    Lt9211c_Drv_MipiRx_DesscPll_Setup();
    cVar1 = Lt9211c_Drv_MipiRx_PcrCalib();
    if (cVar1 != '\x01') goto code_r0xffffff8008bba3f4/*"`"*/;
    printk(0xffffff8009a32137/*<KERN_3>"LT9211C pcr stable\n"*/);
    Drv_System_VidChkClk_Src_Sel(1);
    Drv_System_VidChk_Src_Sel(1);
    uVar3 = 5;
    break;
  case 5:
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar2 = HDMI_ReadI2C_Byte(0x40);
    if ((uVar2 & 1) == 0) {
      return;
    }
    printk(0xffffff80099a00f9/*<KERN_3>"Video Check Stable\n"*/);
    Drv_Csc_Set();
    Lt9211c_Drv_MipiRx_VidChkDebug();
    (*pcRamffffff800a2df7a8)(1);
    uVar3 = 6;
    break;
  default:
    goto LAB_ffffff8008bba3fc;
  }
  Mod_SystemRx_SetState(uVar3);
LAB_ffffff8008bba3fc:
  return;
}


