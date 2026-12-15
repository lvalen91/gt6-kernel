/* Lt9211c_Drv_MipiRx_VidChkDebug @ 0xffffff8008bbfd50/*Lt9211c_Drv_MipiRx_VidChkDebug*/ body ffffff8008bbfd50-ffffff8008bbfecf */

int Lt9211c_Drv_MipiRx_VidChkDebug(void)

{
  uint uVar1;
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
  int iVar19;
  
  Ocm_Timer0_Delay1ms(100);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x52);
  uVar2 = HDMI_ReadI2C_Byte(0x53);
  uVar3 = HDMI_ReadI2C_Byte(0x50);
  uVar4 = HDMI_ReadI2C_Byte(0x51);
  uVar5 = HDMI_ReadI2C_Byte(0x57);
  uVar6 = HDMI_ReadI2C_Byte(0x5b);
  uVar7 = HDMI_ReadI2C_Byte(0x54);
  uVar8 = HDMI_ReadI2C_Byte(0x55);
  uVar9 = HDMI_ReadI2C_Byte(0x58);
  uVar10 = HDMI_ReadI2C_Byte(0x59);
  uVar11 = HDMI_ReadI2C_Byte(0x62);
  uVar12 = HDMI_ReadI2C_Byte(99);
  uVar13 = HDMI_ReadI2C_Byte(0x60);
  uVar14 = HDMI_ReadI2C_Byte(0x61);
  uVar15 = HDMI_ReadI2C_Byte(0x5e);
  uVar16 = HDMI_ReadI2C_Byte(0x5f);
  uVar17 = HDMI_ReadI2C_Byte(0x5c);
  uVar18 = HDMI_ReadI2C_Byte(0x5d);
  printk((char *)0xffffff8009a32cca/*<KERN_3>"mipi input hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)(uVar10 & 0xff | (uVar9 & 0xff) << 8),
         (ulong)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(ulong)(uVar8 & 0xff | (uVar7 & 0xff) << 8),
         (ulong)(uVar18 & 0xff | (uVar17 & 0xff) << 8),(ulong)(uVar14 & 0xff | (uVar13 & 0xff) << 8)
        );
  iVar19 = printk((char *)0xffffff8009a32d04/*<KERN_3>"mipi input vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)(uVar6 & 0xff),
                  (ulong)(uVar2 & 0xff | (uVar1 & 0xff) << 8),(ulong)(uVar5 & 0xff),
                  (ulong)(uVar16 & 0xff | (uVar15 & 0xff) << 8),
                  (ulong)(uVar12 & 0xff | (uVar11 & 0xff) << 8));
  return iVar19;
}


