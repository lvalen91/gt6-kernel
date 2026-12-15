/* Drv_MipiTx_DcsPktWrite @ 0xffffff8008bbc6f0/*Drv_MipiTx_DcsPktWrite*/ body ffffff8008bbc6f0-ffffff8008bbc84f */

void Drv_MipiTx_DcsPktWrite(uint param_1,uint param_2,undefined1 *param_3)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa0,0);
  if ((param_2 & 0xff) == 2) {
    if ((param_1 & 0xff) == 0x29) {
      HDMI_WriteI2C_Byte(0x9a,0xe1);
      HDMI_WriteI2C_Byte(0x99,8);
      HDMI_WriteI2C_Byte(0x98,0x29);
      HDMI_WriteI2C_Byte(0x98,2);
      param_1 = 0;
    }
    else {
      HDMI_WriteI2C_Byte(0x9a,0xc1);
      HDMI_WriteI2C_Byte(0x99,4);
    }
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,*param_3);
    HDMI_WriteI2C_Byte(0x98,param_3[1]);
  }
  else {
    HDMI_WriteI2C_Byte(0x9a,0xe1);
    HDMI_WriteI2C_Byte(0x99,param_2 + 6);
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,param_2);
    HDMI_WriteI2C_Byte(0x98,0);
    if ((param_2 & 0xff) != 0) {
      uVar1 = 0;
      do {
        HDMI_WriteI2C_Byte(0x98,*param_3);
        uVar1 = uVar1 + 1;
        param_3 = param_3 + 1;
      } while ((uVar1 & 0xff) != (param_2 & 0xff));
    }
  }
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xab,0);
  return;
}


