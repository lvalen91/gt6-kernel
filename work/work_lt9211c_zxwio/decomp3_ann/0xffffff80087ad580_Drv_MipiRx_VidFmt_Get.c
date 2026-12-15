/* Drv_MipiRx_VidFmt_Get @ 0xffffff80087ad580/*Drv_MipiRx_VidFmt_Get*/ body ffffff80087ad580-ffffff80087ad617 */

undefined8 Drv_MipiRx_VidFmt_Get(byte param_1)

{
  undefined8 uVar1;
  
  uVar1 = 1;
  switch(param_1) {
  case 1:
  case 0xe:
    uVar1 = 7;
    break;
  case 2:
    uVar1 = 8;
    break;
  case 3:
    uVar1 = 6;
    break;
  case 4:
    uVar1 = 2;
    break;
  case 5:
    uVar1 = 3;
    break;
  case 6:
    uVar1 = 9;
    break;
  case 8:
    uVar1 = 0;
  }
  printk((char *)0xffffff80099a006d/*<KERN_3>"MipiRx Input Format: %s\n"*/,*(undefined8 *)(&g_szStrRxFormat + (ulong)param_1 * 8));
  return uVar1;
}


