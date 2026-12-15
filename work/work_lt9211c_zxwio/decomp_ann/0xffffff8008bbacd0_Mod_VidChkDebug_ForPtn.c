/* Mod_VidChkDebug_ForPtn @ 0xffffff8008bbacd0/*Mod_VidChkDebug_ForPtn*/ body ffffff8008bbacd0-ffffff8008bbb12b */

void Mod_VidChkDebug_ForPtn(void)

{
  ushort uVar1;
  undefined1 uVar2;
  undefined1 uVar3;
  undefined1 uVar4;
  short sVar5;
  ushort uVar6;
  ushort uVar7;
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
  undefined8 uVar21;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x3f,3);
  Ocm_Timer0_Delay1ms(100);
  uVar8 = Drv_VideChk_FrmRt_Get();
  uVar8 = uVar8 & 0xff;
  printk(0xffffff8009a3220f/*<KERN_3>"ucframerate: %d\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar2 = HDMI_ReadI2C_Byte(0x4f);
  uVar9 = HDMI_ReadI2C_Byte(0x52);
  uVar10 = HDMI_ReadI2C_Byte(0x53);
  uVar11 = HDMI_ReadI2C_Byte(0x50);
  uVar12 = HDMI_ReadI2C_Byte(0x51);
  uVar3 = HDMI_ReadI2C_Byte(0x57);
  uVar4 = HDMI_ReadI2C_Byte(0x5b);
  uVar13 = HDMI_ReadI2C_Byte(0x54);
  uVar14 = HDMI_ReadI2C_Byte(0x55);
  uVar15 = HDMI_ReadI2C_Byte(0x58);
  uVar16 = HDMI_ReadI2C_Byte(0x59);
  uVar17 = HDMI_ReadI2C_Byte(0x62);
  uVar18 = HDMI_ReadI2C_Byte(99);
  uVar19 = HDMI_ReadI2C_Byte(0x60);
  uVar20 = HDMI_ReadI2C_Byte(0x61);
  sVar5 = HDMI_ReadI2C_Byte(0x5e);
  uVar6 = HDMI_ReadI2C_Byte(0x5f);
  uVar6 = uVar6 & 0xff;
  uVar1 = sVar5 << 8;
  sVar5 = HDMI_ReadI2C_Byte(0x5c);
  uVar7 = HDMI_ReadI2C_Byte(0x5d);
  uVar7 = uVar7 & 0xff | sVar5 << 8;
  printk(0xffffff8009a32222/*<KERN_3>"sync_polarity = 0x%02x\n"*/,uVar2);
  if ((uVar7 == uRamffffff800a14dd88) && (uRamffffff800a14dd92 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a3223c/*<KERN_3>"Video Pattern Set pattern_440x1920_60Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14ddca) && (uRamffffff800a14ddd4 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32267/*<KERN_3>"Video Pattern Set pattern_768x1024_50Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14ddb4) && (uRamffffff800a14ddbe == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32292/*<KERN_3>"Video Pattern Set pattern_800x480_60Hz_1\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dd9e) && (uRamffffff800a14dda8 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a322be/*<KERN_3>"Video Pattern Set pattern_800x480_60Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dd5c) && (uRamffffff800a14dd66 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a322e8/*<KERN_3>"Video Pattern Set pattern_720x288_50Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dc80) && (uRamffffff800a14dc8a == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32312/*<KERN_3>"Video Pattern Set 640x480\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dc96) && (uRamffffff800a14dca0 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a3232f/*<KERN_3>"Video Pattern Set 720x480_60Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dcac) && (uRamffffff800a14dcb6 == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32351/*<KERN_3>"Video Pattern Set 1280x720_60Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dcc2) && (uRamffffff800a14dccc == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32374/*<KERN_3>"Video Pattern Set 1920x720_60Hz\n"*/;
  }
  else if ((uVar7 == uRamffffff800a14dcee) && (uRamffffff800a14dcf8 == (uVar6 | uVar1))) {
    if (((int)(bRamffffff800a14dd12 - 3) < (int)uVar8) && (uVar8 < bRamffffff800a14dd12 + 3)) {
      uVar21 = 0xffffff8009a32397/*<KERN_3>"Video Pattern Set 1920x1080_90Hz\n"*/;
    }
    else {
      uVar21 = 0xffffff8009a323bb/*<KERN_3>"Video Pattern Set 1920x1080_100Hz\n"*/;
      if (bRamffffff800a14dd28 + 3 <= uVar8 || (int)uVar8 <= (int)(bRamffffff800a14dd28 - 3)) {
        uVar21 = 0xffffff8009a323e0/*<KERN_3>"Video Pattern Set 1920x1080_60Hz\n"*/;
      }
    }
  }
  else if ((uVar7 == uRamffffff800a14dd30) && (uRamffffff800a14dd3a == (uVar6 | uVar1))) {
    uVar21 = 0xffffff8009a32404/*<KERN_3>"Video Pattern Set 2560x1440_60Hz\n"*/;
  }
  else {
    uVar21 = 0xffffff8009a32428/*<KERN_3>"Video Pattern Set 3840x2160_30Hz\n"*/;
    if ((uVar6 | uVar1) != uRamffffff800a14dd50 || uVar7 != uRamffffff800a14dd46) {
      uVar21 = 0xffffff8009a3244c/*<KERN_3>"No Video Set\n"*/;
    }
  }
  printk(uVar21);
  printk(0xffffff8009a3245c/*<KERN_3>"hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n"*/,uVar16 & 0xff | (uVar15 & 0xff) << 8,
         uVar12 & 0xff | (uVar11 & 0xff) << 8,uVar14 & 0xff | (uVar13 & 0xff) << 8,uVar7,
         uVar20 & 0xff | (uVar19 & 0xff) << 8);
  printk(0xffffff8009a3248b/*<KERN_3>"vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n"*/,uVar4,uVar10 & 0xff | (uVar9 & 0xff) << 8,uVar3,uVar6 | uVar1,
         uVar18 & 0xff | (uVar17 & 0xff) << 8);
  return;
}


