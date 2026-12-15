/* Drv_LvdsRxVidFmt_Set @ 0xffffff8008bbcf18/*Drv_LvdsRxVidFmt_Set*/ body ffffff8008bbcf18-ffffff8008bbd293 */

ulong Drv_LvdsRxVidFmt_Set(void)

{
  char cVar1;
  uint uVar2;
  uint uVar3;
  char *pcVar4;
  char *unaff_x19;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  if (cRamffffff800a2df856 == '\x01') {
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    uVar2 = uVar2 | 0x40;
    unaff_x19 = (char *)0xffffff8009a328f9/*<KERN_3>"Data Format: JEIDA\n"*/;
LAB_ffffff8008bbcf78:
    HDMI_WriteI2C_Byte(0x11,uVar2);
    printk(unaff_x19);
  }
  else if (cRamffffff800a2df856 == '\0') {
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    uVar2 = uVar2 & 0xffffffbf;
    unaff_x19 = (char *)0xffffff80099a01b4/*<KERN_3>"Data Format: VESA\n"*/;
    goto LAB_ffffff8008bbcf78;
  }
  if (cRamffffff800a2df853 == '\0') {
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar2 | 0x20;
    unaff_x19 = (char *)0xffffff8009a3291d/*<KERN_3>"Mode: de\n"*/;
  }
  else {
    if (cRamffffff800a2df853 != '\x01') goto LAB_ffffff8008bbcfd4;
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar2 & 0xffffffdf;
    unaff_x19 = (char *)0xffffff8009a3290f/*<KERN_3>"Mode: sync\n"*/;
  }
  HDMI_WriteI2C_Byte(0x1f,uVar2);
  printk(unaff_x19);
LAB_ffffff8008bbcfd4:
  if (cRamffffff800a2df857 == '\x01') {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    HDMI_WriteI2C_Byte(0x11,uVar2 | 0x40);
    unaff_x19 = (char *)0x5;
    HDMI_WriteI2C_Byte(0x2d,5);
    HDMI_WriteI2C_Byte(0x2e,5);
    printk((char *)0xffffff8009a32952/*<KERN_3>"ColorSpace: YUV422\n"*/);
    if (cRamffffff800a2df858 == '\x01') {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 & 0x1f);
      printk((char *)0xffffff80099a01dc/*<KERN_3>"ColorDepth: 8Bit\n"*/);
      cVar1 = cRamffffff800a2df852;
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      if (cVar1 == '\x01') {
        HDMI_WriteI2C_Byte(0x16,uVar2 & 0x1f);
        pcVar4 = (char *)0xffffff8009a32968/*<KERN_3>"LaneNum: 5Lane\n"*/;
      }
      else {
        HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffa0);
        pcVar4 = (char *)0xffffff8009a3297a/*<KERN_3>"LaneNum: 4Lane\n"*/;
      }
      printk(pcVar4);
      unaff_x19 = (char *)0x6;
    }
  }
  else if (cRamffffff800a2df857 == '\0') {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    printk((char *)0xffffff80099a01c9/*<KERN_3>"ColorSpace: RGB\n"*/);
    if (cRamffffff800a2df858 == '\x02') {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffc0);
      printk((char *)0xffffff8009a3293d/*<KERN_3>"ColorDepth: 10Bit\n"*/);
      unaff_x19 = (char *)0x4;
    }
    else if (cRamffffff800a2df858 == '\x01') {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffff80);
      printk((char *)0xffffff80099a01dc/*<KERN_3>"ColorDepth: 8Bit\n"*/);
      unaff_x19 = (char *)0x3;
    }
    else if (cRamffffff800a2df858 == '\0') {
      uVar2 = HDMI_ReadI2C_Byte(0x11);
      HDMI_WriteI2C_Byte(0x11,uVar2 | 0x40);
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffff80);
      printk((char *)0xffffff8009a32929/*<KERN_3>"ColorDepth: 6Bit\n"*/);
      unaff_x19 = (char *)0x0;
    }
  }
  if (cRamffffff800a2df855 == '\x01') {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    HDMI_WriteI2C_Byte(0x11,uVar2 & 0xffffffbf);
    uVar2 = HDMI_ReadI2C_Byte(0x16);
    HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffa0);
    uVar2 = HDMI_ReadI2C_Byte(0x34);
    HDMI_WriteI2C_Byte(0x34,uVar2 & 0xfffffffb);
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    HDMI_WriteI2C_Byte(0x1f,uVar2 | 0x20);
    printk((char *)0xffffff8009a3298c/*<KERN_3>"Lvds Sync Code Mode: Internal\n"*/);
    cVar1 = cRamffffff800a2df854;
    uVar3 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar3 | 0x40;
    if (cVar1 != '\x01') {
      uVar2 = uVar3 & 0xffffffbf;
    }
    pcVar4 = (char *)0xffffff8009a329ad/*<KERN_3>"Lvds Video Format: Interlaced\n"*/;
    if (cVar1 != '\x01') {
      pcVar4 = (char *)0xffffff8009a329ce/*<KERN_3>"Lvds Video Format: Progressive\n"*/;
    }
    HDMI_WriteI2C_Byte(0x1f,uVar2);
    printk(pcVar4);
    cVar1 = cRamffffff800a2df85a;
    uVar3 = HDMI_ReadI2C_Byte(0x34);
    uVar2 = uVar3 | 1;
    if (cVar1 != '\x01') {
      uVar2 = uVar3 & 0xfffffffe;
    }
    pcVar4 = (char *)0xffffff8009a329f0/*<KERN_3>"Lvds Sync Code Send: respectively.\n"*/;
    if (cVar1 != '\x01') {
      pcVar4 = (char *)0xffffff8009a32a16/*<KERN_3>"Lvds Sync Code Send: Non-respectively.\n"*/;
    }
    HDMI_WriteI2C_Byte(0x34,uVar2);
    printk(pcVar4);
  }
  return (ulong)unaff_x19 & 0xffffffff;
}


