/* Lt9211c_Drv_MipiRx_VideFmt_Get @ 0xffffff8008bbfb70/*Lt9211c_Drv_MipiRx_VideFmt_Get*/ body ffffff8008bbfb70-ffffff8008bbfbff */

ulong Lt9211c_Drv_MipiRx_VideFmt_Get(ulong param_1)

{
  ulong uVar1;
  
  uVar1 = 8;
  switch((uint)param_1 & 0xff) {
  case 1:
  case 7:
  case 9:
  case 0xb:
  case 0xc:
  case 0xd:
  case 0xe:
    break;
  case 2:
    uVar1 = 9;
    break;
  case 3:
    uVar1 = 6;
    break;
  case 4:
  case 5:
    uVar1 = param_1 & 0xffffffff;
    break;
  case 6:
    uVar1 = 10;
    break;
  case 8:
    uVar1 = 0;
    break;
  default:
    uVar1 = 3;
  }
  printk((char *)0xffffff80099a006d/*<KERN_3>"MipiRx Input Format: %s\n"*/,*(undefined8 *)(&g_szLt9211cStrRxFormat + (param_1 & 0xff) * 8))
  ;
  return uVar1;
}


