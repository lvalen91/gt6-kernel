/* Mod_VidChkDebug_ForPtn @ 0xffffff8008bbacd0/*Mod_VidChkDebug_ForPtn*/ body ffffff8008bbacd0-ffffff8008bbb12b */

int Mod_VidChkDebug_ForPtn(void)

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
  int iVar18;
  uint uVar19;
  uint uVar20;
  uint uVar21;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x3f,3);
  Ocm_Timer0_Delay1ms(100);
  uVar2 = Drv_VideChk_FrmRt_Get();
  uVar2 = uVar2 & 0xff;
  printk((char *)0xffffff8009a3220f/*<KERN_3>"ucframerate: %d\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar3 = HDMI_ReadI2C_Byte(0x4f);
  uVar4 = HDMI_ReadI2C_Byte(0x52);
  uVar5 = HDMI_ReadI2C_Byte(0x53);
  uVar6 = HDMI_ReadI2C_Byte(0x50);
  uVar7 = HDMI_ReadI2C_Byte(0x51);
  uVar8 = HDMI_ReadI2C_Byte(0x57);
  uVar9 = HDMI_ReadI2C_Byte(0x5b);
  uVar10 = HDMI_ReadI2C_Byte(0x54);
  uVar11 = HDMI_ReadI2C_Byte(0x55);
  uVar12 = HDMI_ReadI2C_Byte(0x58);
  uVar13 = HDMI_ReadI2C_Byte(0x59);
  uVar14 = HDMI_ReadI2C_Byte(0x62);
  uVar15 = HDMI_ReadI2C_Byte(99);
  uVar16 = HDMI_ReadI2C_Byte(0x60);
  uVar17 = HDMI_ReadI2C_Byte(0x61);
  iVar18 = HDMI_ReadI2C_Byte(0x5e);
  uVar19 = HDMI_ReadI2C_Byte(0x5f);
  uVar19 = uVar19 & 0xff;
  uVar1 = iVar18 << 8;
  uVar20 = HDMI_ReadI2C_Byte(0x5c);
  uVar21 = HDMI_ReadI2C_Byte(0x5d);
  uVar20 = uVar21 & 0xff | (uVar20 & 0xff) << 8;
  printk((char *)0xffffff8009a32222/*<KERN_3>"sync_polarity = 0x%02x\n"*/,(ulong)(uVar3 & 0xff));
  if ((uVar20 == uRamffffff800a14dd88) && ((uint)uRamffffff800a14dd92 == (uVar19 | uVar1 & 0xffff)))
  {
    fmt = (char *)0xffffff8009a3223c/*<KERN_3>"Video Pattern Set pattern_440x1920_60Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14ddca) &&
          ((uint)uRamffffff800a14ddd4 == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32267/*<KERN_3>"Video Pattern Set pattern_768x1024_50Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14ddb4) &&
          ((uint)uRamffffff800a14ddbe == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32292/*<KERN_3>"Video Pattern Set pattern_800x480_60Hz_1\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dd9e) &&
          ((uint)uRamffffff800a14dda8 == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a322be/*<KERN_3>"Video Pattern Set pattern_800x480_60Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dd5c) &&
          ((uint)uRamffffff800a14dd66 == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a322e8/*<KERN_3>"Video Pattern Set pattern_720x288_50Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dc80) &&
          ((uint)uRamffffff800a14dc8a == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32312/*<KERN_3>"Video Pattern Set 640x480\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dc96) &&
          ((uint)uRamffffff800a14dca0 == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a3232f/*<KERN_3>"Video Pattern Set 720x480_60Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dcac) &&
          ((uint)uRamffffff800a14dcb6 == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32351/*<KERN_3>"Video Pattern Set 1280x720_60Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dcc2) &&
          ((uint)uRamffffff800a14dccc == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32374/*<KERN_3>"Video Pattern Set 1920x720_60Hz\n"*/;
  }
  else if ((uVar20 == uRamffffff800a14dcee) &&
          ((uint)uRamffffff800a14dcf8 == (uVar19 | uVar1 & 0xffff))) {
    if (((int)(bRamffffff800a14dd12 - 3) < (int)uVar2) && (uVar2 < bRamffffff800a14dd12 + 3)) {
      fmt = (char *)0xffffff8009a32397/*<KERN_3>"Video Pattern Set 1920x1080_90Hz\n"*/;
    }
    else {
      fmt = (char *)0xffffff8009a323bb/*<KERN_3>"Video Pattern Set 1920x1080_100Hz\n"*/;
      if (bRamffffff800a14dd28 + 3 <= uVar2 || (int)uVar2 <= (int)(bRamffffff800a14dd28 - 3)) {
        fmt = (char *)0xffffff8009a323e0/*<KERN_3>"Video Pattern Set 1920x1080_60Hz\n"*/;
      }
    }
  }
  else if ((uVar20 == uRamffffff800a14dd30) &&
          ((uint)uRamffffff800a14dd3a == (uVar19 | uVar1 & 0xffff))) {
    fmt = (char *)0xffffff8009a32404/*<KERN_3>"Video Pattern Set 2560x1440_60Hz\n"*/;
  }
  else {
    fmt = (char *)0xffffff8009a32428/*<KERN_3>"Video Pattern Set 3840x2160_30Hz\n"*/;
    if ((uVar19 | uVar1 & 0xffff) != (uint)uRamffffff800a14dd50 || uVar20 != uRamffffff800a14dd46) {
      fmt = (char *)0xffffff8009a3244c/*<KERN_3>"No Video Set\n"*/;
    }
  }
  printk(fmt);
  printk((char *)0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,(ulong)(uVar13 & 0xff | (uVar12 & 0xff) << 8),
         (ulong)(uVar7 & 0xff | (uVar6 & 0xff) << 8),(ulong)(uVar11 & 0xff | (uVar10 & 0xff) << 8),
         (ulong)uVar20,(ulong)(uVar17 & 0xff | (uVar16 & 0xff) << 8));
  iVar18 = printk((char *)0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,(ulong)(uVar9 & 0xff),
                  (ulong)(uVar5 & 0xff | (uVar4 & 0xff) << 8),(ulong)(uVar8 & 0xff),
                  (ulong)(uVar19 | uVar1 & 0xffff),(ulong)(uVar15 & 0xff | (uVar14 & 0xff) << 8));
  return iVar18;
}


