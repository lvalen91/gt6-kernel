/* Drv_MipiTx_PhyTimingParaSet @ 0xffffff8008bc0710 body ffffff8008bc0710-ffffff8008bc08d3 */

int Drv_MipiTx_PhyTimingParaSet(char *param_1,byte *param_2)

{
  uint uVar1;
  ulong uVar2;
  char cVar3;
  int iVar4;
  ulong uVar5;
  byte bVar6;
  int iVar7;
  
  uVar5 = Drv_System_FmClk_Get(9);
  uVar2 = uVar5 & 0xffffffff;
  printk((char *)0xffffff8009a32e7e,uVar2 / 1000);
  iVar4 = (int)(uVar2 / 1000);
  iVar7 = (int)(uVar2 / 1000);
  uVar1 = (iVar7 + iVar4 * 2) * 2;
  bVar6 = (byte)(uVar1 / 100);
  cRamffffff800a2df785 = '\x02';
  cVar3 = (char)((uint)(iVar4 * 8 - iVar7) / 100);
  param_2[3] = bVar6 + 1;
  param_2[4] = bVar6;
  param_2[5] = cVar3 + 4;
  param_2[2] = cVar3 + 7;
  if (*param_1 == '\0') {
    *param_2 = (byte)((ulong)uVar1 / 0x19);
    param_2[6] = (byte)((uVar5 & 0xffffffff) / 10000);
  }
  else {
    bVar6 = 5;
    if (*(uint *)(param_1 + 8) < 0x1cfde1) {
      bVar6 = (byte)(uVar1 / 0x19);
    }
    *param_2 = bVar6;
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
  printk((char *)0xffffff8009a32599,(ulong)param_2[2]);
  printk((char *)0xffffff8009a325b6,(ulong)*param_2);
  printk((char *)0xffffff8009a325d3,(ulong)param_2[3]);
  printk((char *)0xffffff8009a325f0,(ulong)param_2[4]);
  printk((char *)0xffffff8009a3260d,(ulong)param_2[5]);
  iVar4 = printk((char *)0xffffff8009a3262a,(ulong)param_2[6]);
  return iVar4;
}


