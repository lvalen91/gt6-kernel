/* Drv_LvdsRx_VidChkDebug @ 0xffffff8008bbd720/*Drv_LvdsRx_VidChkDebug*/ body ffffff8008bbd720-ffffff8008bbd90b */

int Drv_LvdsRx_VidChkDebug(void)

{
  char cVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  uint uVar19;
  uint uVar20;
  int iVar21;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  cVar1 = cRamffffff800a2df850;
  uVar2 = HDMI_ReadI2C_Byte(0x2a);
  uVar3 = uVar2 | 0x40;
  if (cVar1 != '\x01') {
    uVar3 = uVar2 & 0xffffffbf;
  }
  HDMI_WriteI2C_Byte(0x2a,uVar3);
  Ocm_Timer0_Delay1ms(100);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar3 = HDMI_ReadI2C_Byte(0x4f);
  uVar2 = HDMI_ReadI2C_Byte(0x52);
  uVar4 = HDMI_ReadI2C_Byte(0x53);
  uVar5 = HDMI_ReadI2C_Byte(0x50);
  uVar6 = HDMI_ReadI2C_Byte(0x51);
  uVar7 = HDMI_ReadI2C_Byte(0x57);
  uVar8 = HDMI_ReadI2C_Byte(0x5b);
  uVar9 = HDMI_ReadI2C_Byte(0x54);
  uVar10 = HDMI_ReadI2C_Byte(0x55);
  uVar11 = HDMI_ReadI2C_Byte(0x58);
  uVar12 = HDMI_ReadI2C_Byte(0x59);
  uVar13 = HDMI_ReadI2C_Byte(0x62);
  uVar14 = HDMI_ReadI2C_Byte(99);
  uVar15 = HDMI_ReadI2C_Byte(0x60);
  uVar16 = HDMI_ReadI2C_Byte(0x61);
  uVar17 = HDMI_ReadI2C_Byte(0x5e);
  uVar18 = HDMI_ReadI2C_Byte(0x5f);
  uVar19 = HDMI_ReadI2C_Byte(0x5c);
  uVar20 = HDMI_ReadI2C_Byte(0x5d);
  printk((char *)0xffffff8009a32222/*<KERN_3>"sync_polarity = 0x%02x\n"*/,(ulong)(uVar3 & 0xff));
  printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)(uVar12 & 0xff | (uVar11 & 0xff) << 8),
         (ulong)(uVar6 & 0xff | (uVar5 & 0xff) << 8),(ulong)(uVar10 & 0xff | (uVar9 & 0xff) << 8),
         (ulong)(uVar20 & 0xff | (uVar19 & 0xff) << 8),(ulong)(uVar16 & 0xff | (uVar15 & 0xff) << 8)
        );
  iVar21 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)(uVar8 & 0xff),
                  (ulong)(uVar4 & 0xff | (uVar2 & 0xff) << 8),(ulong)(uVar7 & 0xff),
                  (ulong)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                  (ulong)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
  return iVar21;
}


