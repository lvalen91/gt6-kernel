/* Drv_TtlRxMapping_Set @ 0xffffff8008bc1a00/*Drv_TtlRxMapping_Set*/ body ffffff8008bc1a00-ffffff8008bc1e33 */

ulong Drv_TtlRxMapping_Set(void)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  char *pcVar4;
  undefined1 uVar5;
  
  uVar3 = HDMI_WriteI2C_Byte(0xff,0x85);
  uVar5 = uRamffffff800a2df84f;
  switch(uRamffffff800a2df84f) {
  case 0:
    HDMI_WriteI2C_Byte(0xc5,0x70);
    printk((char *)0xffffff8009a33037/*<KERN_3>"TTLRx Input Mode:    RGB888\n"*/);
    uVar2 = printk((char *)0xffffff8009a33056/*<KERN_3>"TTL Rx FORMAT:    RGB_8Bit\n"*/);
    uRamffffff800a2df7a3 = 3;
    return (ulong)uVar2;
  case 1:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    printk((char *)0xffffff8009a33074/*<KERN_3>"TTLRx Input Mode:    RBG666\n"*/);
    printk((char *)0xffffff8009a33093/*<KERN_3>"TTL Rx FORMAT:    RGB_6Bit\n"*/);
    uVar2 = HDMI_ReadI2C_Byte(0xc4);
    uVar1 = HDMI_ReadI2C_Byte(0xc5);
    uVar2 = printk((char *)0xffffff8009a330b1/*<KERN_3>"TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x \n"*/,(ulong)(uVar2 & 0xff),(ulong)(uVar1 & 0xff));
    uRamffffff800a2df7a3 = 0;
    return (ulong)uVar2;
  case 2:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    uVar2 = printk((char *)0xffffff8009a330da/*<KERN_3>"TTLRx Input Mode:    RGB565\n"*/);
    uRamffffff800a2df7a3 = 0;
    return (ulong)uVar2;
  case 3:
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar2 = printk((char *)0xffffff8009a330f9/*<KERN_3>"TTLRx Input Mode:    YCBCR444\n"*/);
    uRamffffff800a2df7a3 = 7;
    return (ulong)uVar2;
  case 4:
    pcVar4 = (char *)0xffffff8009a3311a/*<KERN_3>"TTLRx Input Mode:    YCBCR422_8BIT\n"*/;
    break;
  case 5:
    pcVar4 = (char *)0xffffff8009a33140/*<KERN_3>"TTLRx Input Mode:    YCBCR422_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 6:
    pcVar4 = (char *)0xffffff8009a33167/*<KERN_3>"TTLRx Input Mode:    YCBCR422_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 7:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a3318e/*<KERN_3>"TTLRx Input Mode:    YCBCR422_16BIT\n"*/;
    break;
  case 8:
    HDMI_WriteI2C_Byte(0xc4,2);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = (char *)0xffffff8009a331b5/*<KERN_3>"TTLRx Input Mode:    YCBCR422_20BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 9:
    HDMI_WriteI2C_Byte(0xc4,1);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = (char *)0xffffff8009a331dc/*<KERN_3>"TTLRx Input Mode:    YCBCR422_24BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 6);
    HDMI_WriteI2C_Byte(0xc5,0);
    HDMI_WriteI2C_Byte(200,0x44);
    HDMI_WriteI2C_Byte(0xcb,0x20);
    pcVar4 = (char *)0xffffff8009a33203/*<KERN_3>"TTLRx Input Mode:    BT656_8BIT\n"*/;
    break;
  case 0xb:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = (char *)0xffffff8009a33226/*<KERN_3>"TTLRx Input Mode:    BT656_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0xc:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = (char *)0xffffff8009a3324a/*<KERN_3>"TTLRx Input Mode:    BT656_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0xd:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a3326e/*<KERN_3>"TTLRx Input Mode:    BT1120_8BIT\n"*/;
    break;
  case 0xe:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = (char *)0xffffff8009a33292/*<KERN_3>"TTLRx Input Mode:    BT1120_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0xf:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = (char *)0xffffff8009a332b7/*<KERN_3>"TTLRx Input Mode:    BT1120_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0x10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 7);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a332dc/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_16BIT\n"*/;
    break;
  case 0x11:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a33304/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_20BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0x12:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a3332c/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_24BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0x13:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 5);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a33354/*<KERN_3>"TTLRx Input Mode:    BT1120_16BIT\n"*/;
    break;
  case 0x14:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a33379/*<KERN_3>"TTLRx Input Mode:    BT1120_20BIT\n"*/;
code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/:
    uVar2 = printk(pcVar4);
    uRamffffff800a2df7a3 = 8;
    return (ulong)uVar2;
  case 0x15:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a3339e/*<KERN_3>"TTLRx Input Mode:    BT1120_24BIT\n"*/;
code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/:
    uVar2 = printk(pcVar4);
    uVar3 = (ulong)uVar2;
    uVar5 = 9;
  default:
    goto LAB_ffffff8008bc1e1c;
  }
  uVar2 = printk(pcVar4);
  uVar3 = (ulong)uVar2;
  uVar5 = 6;
LAB_ffffff8008bc1e1c:
  uRamffffff800a2df7a3 = uVar5;
  return uVar3;
}


