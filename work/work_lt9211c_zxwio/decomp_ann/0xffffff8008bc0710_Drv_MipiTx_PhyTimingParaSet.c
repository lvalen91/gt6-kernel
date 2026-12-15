/* Drv_MipiTx_PhyTimingParaSet @ 0xffffff8008bc0710/*Drv_MipiTx_PhyTimingParaSet*/ body ffffff8008bc0710-ffffff8008bc08d3 */

void Drv_MipiTx_PhyTimingParaSet(char *param_1,undefined1 *param_2)

{
  uint uVar1;
  ulong uVar2;
  char cVar3;
  char cVar4;
  ulong uVar5;
  undefined1 uVar6;
  int iVar7;
  int iVar8;
  
  uVar5 = Drv_System_FmClk_Get(9);
  uVar2 = uVar5 & 0xffffffff;
  printk(0xffffff8009a32e7e/*<KERN_3>"byteclk: %ldM\n"*/,uVar2 / 1000);
  iVar7 = (int)(uVar2 / 1000);
  iVar8 = (int)(uVar2 / 1000);
  uVar1 = (iVar8 + iVar7 * 2) * 2;
  cVar3 = (char)(uVar1 / 100);
  cRamffffff800a2df785 = '\x02';
  cVar4 = (char)((uint)(iVar7 * 8 - iVar8) / 100);
  param_2[3] = cVar3 + '\x01';
  param_2[4] = cVar3;
  param_2[5] = cVar4 + '\x04';
  param_2[2] = cVar4 + '\a';
  if (*param_1 == '\0') {
    *param_2 = (char)((ulong)uVar1 / 0x19);
    param_2[6] = (char)((uVar5 & 0xffffffff) / 10000);
  }
  else {
    uVar6 = 5;
    if (*(uint *)(param_1 + 8) < 0x1cfde1) {
      uVar6 = (undefined1)(uVar1 / 0x19);
    }
    *param_2 = uVar6;
    param_2[6] = cRamffffff800a2df788 + cRamffffff800a2df787 + g_stMipiTxDPhy + cRamffffff800a2df785
    ;
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x8a,param_2[6]);
  HDMI_WriteI2C_Byte(0xa4,param_2[3]);
  HDMI_WriteI2C_Byte(0xa5,param_2[4]);
  HDMI_WriteI2C_Byte(0xa6,param_2[5]);
  HDMI_WriteI2C_Byte(0xa7,*param_2);
  HDMI_WriteI2C_Byte(0xa9,param_2[2]);
  printk(0xffffff8009a32599/*<KERN_3>"ck_post (0xD4A9) = 0x%02x\n"*/,param_2[2]);
  printk(0xffffff8009a325b6/*<KERN_3>"ck_zero (0xD4A7) = 0x%02x\n"*/,*param_2);
  printk(0xffffff8009a325d3/*<KERN_3>"hs_lpx  (0xD4A4) = 0x%02x\n"*/,param_2[3]);
  printk(0xffffff8009a325f0/*<KERN_3>"hs_prep (0xD4A5) = 0x%02x\n"*/,param_2[4]);
  printk(0xffffff8009a3260d/*<KERN_3>"hs_trail(0xD4A6) = 0x%02x\n"*/,param_2[5]);
  printk(0xffffff8009a3262a/*<KERN_3>"hs_rqst (0xD48A) = 0x%02x\n"*/,param_2[6]);
  return;
}


