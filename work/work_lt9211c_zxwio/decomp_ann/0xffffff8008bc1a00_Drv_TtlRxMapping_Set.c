/* Drv_TtlRxMapping_Set @ 0xffffff8008bc1a00/*Drv_TtlRxMapping_Set*/ body ffffff8008bc1a00-ffffff8008bc1e33 */

void Drv_TtlRxMapping_Set(void)

{
  undefined1 uVar1;
  undefined1 uVar2;
  uint uVar3;
  undefined8 uVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = uRamffffff800a2df84f;
  switch(uRamffffff800a2df84f) {
  case 0:
    HDMI_WriteI2C_Byte(0xc5,0x70);
    printk(0xffffff8009a33037/*<KERN_3>"TTLRx Input Mode:    RGB888\n"*/);
    printk(0xffffff8009a33056/*<KERN_3>"TTL Rx FORMAT:    RGB_8Bit\n"*/);
    uRamffffff800a2df7a3 = 3;
    return;
  case 1:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    printk(0xffffff8009a33074/*<KERN_3>"TTLRx Input Mode:    RBG666\n"*/);
    printk(0xffffff8009a33093/*<KERN_3>"TTL Rx FORMAT:    RGB_6Bit\n"*/);
    uVar1 = HDMI_ReadI2C_Byte(0xc4);
    uVar2 = HDMI_ReadI2C_Byte(0xc5);
    printk(0xffffff8009a330b1/*<KERN_3>"TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x \n"*/,uVar1,uVar2);
    uRamffffff800a2df7a3 = 0;
    return;
  case 2:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    printk(0xffffff8009a330da/*<KERN_3>"TTLRx Input Mode:    RGB565\n"*/);
    uRamffffff800a2df7a3 = 0;
    return;
  case 3:
    HDMI_WriteI2C_Byte(0xc5,0);
    printk(0xffffff8009a330f9/*<KERN_3>"TTLRx Input Mode:    YCBCR444\n"*/);
    uRamffffff800a2df7a3 = 7;
    return;
  case 4:
    uVar4 = 0xffffff8009a3311a/*<KERN_3>"TTLRx Input Mode:    YCBCR422_8BIT\n"*/;
    break;
  case 5:
    uVar4 = 0xffffff8009a33140/*<KERN_3>"TTLRx Input Mode:    YCBCR422_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 6:
    uVar4 = 0xffffff8009a33167/*<KERN_3>"TTLRx Input Mode:    YCBCR422_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 7:
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar4 = 0xffffff8009a3318e/*<KERN_3>"TTLRx Input Mode:    YCBCR422_16BIT\n"*/;
    break;
  case 8:
    HDMI_WriteI2C_Byte(0xc4,2);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    uVar4 = 0xffffff8009a331b5/*<KERN_3>"TTLRx Input Mode:    YCBCR422_20BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 9:
    HDMI_WriteI2C_Byte(0xc4,1);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    uVar4 = 0xffffff8009a331dc/*<KERN_3>"TTLRx Input Mode:    YCBCR422_24BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 10:
    uVar3 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar3 | 6);
    HDMI_WriteI2C_Byte(0xc5,0);
    HDMI_WriteI2C_Byte(200,0x44);
    HDMI_WriteI2C_Byte(0xcb,0x20);
    uVar4 = 0xffffff8009a33203/*<KERN_3>"TTLRx Input Mode:    BT656_8BIT\n"*/;
    break;
  case 0xb:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    uVar4 = 0xffffff8009a33226/*<KERN_3>"TTLRx Input Mode:    BT656_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0xc:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    uVar4 = 0xffffff8009a3324a/*<KERN_3>"TTLRx Input Mode:    BT656_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0xd:
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar4 = 0xffffff8009a3326e/*<KERN_3>"TTLRx Input Mode:    BT1120_8BIT\n"*/;
    break;
  case 0xe:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    uVar4 = 0xffffff8009a33292/*<KERN_3>"TTLRx Input Mode:    BT1120_10BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0xf:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    uVar4 = 0xffffff8009a332b7/*<KERN_3>"TTLRx Input Mode:    BT1120_12BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0x10:
    uVar3 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar3 | 7);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar4 = 0xffffff8009a332dc/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_16BIT\n"*/;
    break;
  case 0x11:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    uVar4 = 0xffffff8009a33304/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_20BIT\n"*/;
    goto code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/;
  case 0x12:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    uVar4 = 0xffffff8009a3332c/*<KERN_3>"TTLRx Input Mode:    BTA_T1004_24BIT\n"*/;
    goto code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/;
  case 0x13:
    uVar3 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar3 | 5);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar4 = 0xffffff8009a33354/*<KERN_3>"TTLRx Input Mode:    BT1120_16BIT\n"*/;
    break;
  case 0x14:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    uVar4 = 0xffffff8009a33379/*<KERN_3>"TTLRx Input Mode:    BT1120_20BIT\n"*/;
code_r0xffffff8008bc1d94/*Drv_TtlRxMapping_Set+0x394*/:
    printk(uVar4);
    uRamffffff800a2df7a3 = 8;
    return;
  case 0x15:
    uVar3 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar3 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    uVar4 = 0xffffff8009a3339e/*<KERN_3>"TTLRx Input Mode:    BT1120_24BIT\n"*/;
code_r0xffffff8008bc1dcc/*Drv_TtlRxMapping_Set+0x3cc*/:
    printk(uVar4);
    uVar1 = 9;
  default:
    goto LAB_ffffff8008bc1e1c;
  }
  printk(uVar4);
  uVar1 = 6;
LAB_ffffff8008bc1e1c:
  uRamffffff800a2df7a3 = uVar1;
  return;
}


