/* Drv_TtlRxMapping_Set @ 0xffffff8008bc1a00 body ffffff8008bc1a00-ffffff8008bc1e33 */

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
    printk((char *)0xffffff8009a33037);
    uVar2 = printk((char *)0xffffff8009a33056);
    uRamffffff800a2df7a3 = 3;
    return (ulong)uVar2;
  case 1:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    printk((char *)0xffffff8009a33074);
    printk((char *)0xffffff8009a33093);
    uVar2 = HDMI_ReadI2C_Byte(0xc4);
    uVar1 = HDMI_ReadI2C_Byte(0xc5);
    uVar2 = printk((char *)0xffffff8009a330b1,(ulong)(uVar2 & 0xff),(ulong)(uVar1 & 0xff));
    uRamffffff800a2df7a3 = 0;
    return (ulong)uVar2;
  case 2:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    uVar2 = printk((char *)0xffffff8009a330da);
    uRamffffff800a2df7a3 = 0;
    return (ulong)uVar2;
  case 3:
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar2 = printk((char *)0xffffff8009a330f9);
    uRamffffff800a2df7a3 = 7;
    return (ulong)uVar2;
  case 4:
    pcVar4 = (char *)0xffffff8009a3311a;
    break;
  case 5:
    pcVar4 = (char *)0xffffff8009a33140;
    goto code_r0xffffff8008bc1d94;
  case 6:
    pcVar4 = (char *)0xffffff8009a33167;
    goto code_r0xffffff8008bc1dcc;
  case 7:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a3318e;
    break;
  case 8:
    HDMI_WriteI2C_Byte(0xc4,2);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = (char *)0xffffff8009a331b5;
    goto code_r0xffffff8008bc1d94;
  case 9:
    HDMI_WriteI2C_Byte(0xc4,1);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = (char *)0xffffff8009a331dc;
    goto code_r0xffffff8008bc1dcc;
  case 10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 6);
    HDMI_WriteI2C_Byte(0xc5,0);
    HDMI_WriteI2C_Byte(200,0x44);
    HDMI_WriteI2C_Byte(0xcb,0x20);
    pcVar4 = (char *)0xffffff8009a33203;
    break;
  case 0xb:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = (char *)0xffffff8009a33226;
    goto code_r0xffffff8008bc1d94;
  case 0xc:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = (char *)0xffffff8009a3324a;
    goto code_r0xffffff8008bc1dcc;
  case 0xd:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a3326e;
    break;
  case 0xe:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = (char *)0xffffff8009a33292;
    goto code_r0xffffff8008bc1d94;
  case 0xf:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = (char *)0xffffff8009a332b7;
    goto code_r0xffffff8008bc1dcc;
  case 0x10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 7);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a332dc;
    break;
  case 0x11:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a33304;
    goto code_r0xffffff8008bc1d94;
  case 0x12:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a3332c;
    goto code_r0xffffff8008bc1dcc;
  case 0x13:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 5);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = (char *)0xffffff8009a33354;
    break;
  case 0x14:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a33379;
code_r0xffffff8008bc1d94:
    uVar2 = printk(pcVar4);
    uRamffffff800a2df7a3 = 8;
    return (ulong)uVar2;
  case 0x15:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = (char *)0xffffff8009a3339e;
code_r0xffffff8008bc1dcc:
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


