/* Drv_LvdsRx_SelfTimingSet @ 0xffffff8008bbd298/*Drv_LvdsRx_SelfTimingSet*/ body ffffff8008bbd298-ffffff8008bbd387 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int Drv_LvdsRx_SelfTimingSet(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  HDMI_WriteI2C_Byte(0x20,g_stLvdsRxVidTiming_1);
  HDMI_WriteI2C_Byte(0x21,g_stLvdsRxVidTiming);
  HDMI_WriteI2C_Byte(0x22,uRamffffff800a14dde2._1_1_);
  HDMI_WriteI2C_Byte(0x23,(undefined1)uRamffffff800a14dde2);
  HDMI_WriteI2C_Byte(0x24,uRamffffff800a14dde8._1_1_);
  HDMI_WriteI2C_Byte(0x25,(undefined1)uRamffffff800a14dde8);
  HDMI_WriteI2C_Byte(0x26,uRamffffff800a14ddea._1_1_);
  HDMI_WriteI2C_Byte(0x27,(undefined1)uRamffffff800a14ddea);
  HDMI_WriteI2C_Byte(0x28,uRamffffff800a14ddec._1_1_);
  HDMI_WriteI2C_Byte(0x29,(undefined1)uRamffffff800a14ddec);
  printk((char *)0xffffff8009a32a40/*<KERN_3>"timing set:\n"*/);
  printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)_g_stLvdsRxVidTiming,(ulong)uRamffffff800a14dde2,
         (ulong)uRamffffff800a14dde4,(ulong)uRamffffff800a14dde6,(ulong)uRamffffff800a14dde8);
  iVar1 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)uRamffffff800a14ddea,(ulong)uRamffffff800a14ddec,
                 (ulong)uRamffffff800a14ddee,(ulong)uRamffffff800a14ddf0,(ulong)uRamffffff800a14ddf2
                );
  return iVar1;
}


