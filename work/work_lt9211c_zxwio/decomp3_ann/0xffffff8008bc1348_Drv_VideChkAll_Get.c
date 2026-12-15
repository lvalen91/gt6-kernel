/* Drv_VideChkAll_Get @ 0xffffff8008bc1348/*Drv_VideChkAll_Get*/ body ffffff8008bc1348-ffffff8008bc15bb */

int Drv_VideChkAll_Get(ushort *param_1)

{
  byte bVar1;
  short sVar2;
  ushort uVar3;
  int iVar4;
  char cVar5;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xb,0x7f);
  HDMI_WriteI2C_Byte(0xb,0xff);
  Ocm_Timer0_Delay1ms(0x1e);
  HDMI_WriteI2C_Byte(0xff,0x86);
  cVar5 = '\0';
  do {
    Ocm_Timer0_Delay1ms(0x14);
    sVar2 = HDMI_ReadI2C_Byte(0x60);
    uVar3 = HDMI_ReadI2C_Byte(0x61);
    param_1[4] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5c);
    uVar3 = HDMI_ReadI2C_Byte(0x5d);
    param_1[3] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x58);
    uVar3 = HDMI_ReadI2C_Byte(0x59);
    *param_1 = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x50);
    uVar3 = HDMI_ReadI2C_Byte(0x51);
    param_1[1] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x54);
    uVar3 = HDMI_ReadI2C_Byte(0x55);
    param_1[2] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x62);
    uVar3 = HDMI_ReadI2C_Byte(99);
    param_1[9] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5e);
    uVar3 = HDMI_ReadI2C_Byte(0x5f);
    param_1[8] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5a);
    uVar3 = HDMI_ReadI2C_Byte(0x5b);
    param_1[5] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x52);
    uVar3 = HDMI_ReadI2C_Byte(0x53);
    param_1[6] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x56);
    uVar3 = HDMI_ReadI2C_Byte(0x57);
    param_1[7] = uVar3 & 0xff | sVar2 << 8;
    bVar1 = HDMI_ReadI2C_Byte(0x4f);
    *(byte *)((long)param_1 + 0x19) = bVar1 & 1;
    bVar1 = HDMI_ReadI2C_Byte(0x4f);
    *(byte *)(param_1 + 0xd) = bVar1 & 2;
    printk((char *)0xffffff8009a32e8f/*<KERN_3>"usHfp, usHs, usHbp, usHact, usHtotal = %d %d %d %d %d\n"*/,(ulong)*param_1,(ulong)param_1[1],(ulong)param_1[2],
           (ulong)param_1[3],(ulong)param_1[4]);
    iVar4 = printk((char *)0xffffff8009a32ec8/*<KERN_3>"usVfp, usVs, usVbp, usVact, usVtotal = %d %d %d %d %d\n"*/,(ulong)param_1[5],(ulong)param_1[6],(ulong)param_1[7],
                   (ulong)param_1[8],(ulong)param_1[9]);
    if (cVar5 == '1') {
      if (param_1[3] != uRamffffff800a2df832) goto LAB_ffffff8008bc1594;
      break;
    }
    cVar5 = cVar5 + '\x01';
  } while ((param_1[3] != uRamffffff800a2df832) || (param_1[8] != uRamffffff800a2df83c));
  if (param_1[8] != uRamffffff800a2df83c) {
LAB_ffffff8008bc1594:
    iVar4 = printk((char *)0xffffff8009a32f01/*<KERN_3>"TtlTx, Video Check Unlocked!!!\n"*/);
  }
  return iVar4;
}


