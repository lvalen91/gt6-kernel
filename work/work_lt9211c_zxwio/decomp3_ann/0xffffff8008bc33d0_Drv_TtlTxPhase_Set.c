/* Drv_TtlTxPhase_Set @ 0xffffff8008bc33d0/*Drv_TtlTxPhase_Set*/ body ffffff8008bc33d0-ffffff8008bc3463 */

void Drv_TtlTxPhase_Set(undefined8 param_1,ulong param_2)

{
  uint uVar1;
  undefined8 uVar2;
  
  if (cRamffffff800a2df848 == '\x02') {
    if (cRamffffff800a2df859 == '\0') goto LAB_ffffff8008bc341c;
    if (cRamffffff800a2df859 != '\x01') goto LAB_ffffff8008bc3428;
LAB_ffffff8008bc3414:
    uVar2 = 0x10;
  }
  else {
    if (cRamffffff800a2df848 != '\b') {
      if (cRamffffff800a2df848 != '\x05') goto LAB_ffffff8008bc3428;
      goto LAB_ffffff8008bc3414;
    }
LAB_ffffff8008bc341c:
    uVar2 = 0x1a;
  }
  param_2 = Drv_System_FmClk_Get(uVar2);
  param_2 = param_2 & 0xffffffff;
LAB_ffffff8008bc3428:
  printk((char *)0xffffff8009a321fe/*<KERN_3>"pclk_khz: %ld\n"*/,param_2);
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x65);
  HDMI_WriteI2C_Byte(0x65,uVar1 | 0x30);
  return;
}


