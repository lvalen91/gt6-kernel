/* Drv_MipiRptTx_SkewCali @ 0xffffff8008bbefb8/*Drv_MipiRptTx_SkewCali*/ body ffffff8008bbefb8-ffffff8008bbf213 */

void Drv_MipiRptTx_SkewCali(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  HDMI_WriteI2C_Byte(0x32,0x42);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,0x32);
  Drv_MipiRptTx_PllCali();
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0xd7);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4d,0x50);
  HDMI_WriteI2C_Byte(0x52,0x50);
  HDMI_WriteI2C_Byte(0x7e,0xaa);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(200,8);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa4,0x10);
  HDMI_WriteI2C_Byte(0xa5,10);
  HDMI_WriteI2C_Byte(0xa6,0x14);
  HDMI_WriteI2C_Byte(0xa7,0x2a);
  HDMI_WriteI2C_Byte(0xa9,0x1a);
  HDMI_WriteI2C_Byte(0x8a,0x18);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0xff);
  HDMI_WriteI2C_Byte(0xad,0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4d,0x20);
  HDMI_WriteI2C_Byte(0x52,0x20);
  return;
}


