/* LT8911EXB_init @ 0xffffff80087a3f40/*LT8911EXB_init*/ body ffffff80087a3f40-ffffff80087a50ef */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_init(void)

{
  undefined1 uVar1;
  byte bVar2;
  int iVar3;
  uint uVar4;
  int iVar5;
  char cVar6;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  short sStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  iVar3 = GetIniKeyInt(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099971ca/*"PanelType"*/);
  uStack_88._0_1_ = 0x81;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x7f;
    if (_g_client == 0) {
LAB_ffffff80087a4278:
      uStack_88 = (ushort)uStack_88._1_1_ << 8;
LAB_ffffff80087a427c:
    }
    else {
      i2c_write(_g_client,8,&uStack_88);
      uStack_88._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,0x49,&uStack_88);
        uStack_88._0_1_ = 0x82;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_88);
        uStack_88._0_1_ = 0xe;
        if (_g_client == 0) goto LAB_ffffff80087a42bc;
        i2c_write(_g_client,0x5a,&uStack_88);
        uStack_88._0_1_ = 0x81;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_88);
        uStack_88._0_1_ = 6;
        if (_g_client != 0) {
          i2c_write(_g_client,5,&uStack_88);
          uStack_88 = (ushort)uStack_88._1_1_ << 8;
          if (_g_client == 0) goto LAB_ffffff80087a427c;
          i2c_write(_g_client,0x43,&uStack_88);
          uStack_88._0_1_ = 0x1f;
          if (_g_client != 0) {
            i2c_write(_g_client,0x44,&uStack_88);
            uStack_88._0_1_ = 0xf7;
            if (_g_client != 0) {
              i2c_write(_g_client,0x45,&uStack_88);
              uStack_88._0_1_ = 0xf6;
              if (_g_client != 0) {
                i2c_write(_g_client,0x46,&uStack_88);
                uStack_88._0_1_ = 0x7f;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x49,&uStack_88);
                  uStack_88._0_1_ = 0x82;
                  if (_g_client != 0) {
                    i2c_write(_g_client,0xff,&uStack_88);
                    uStack_88._0_1_ = 0x33;
                    if (_g_client != 0) {
                      i2c_write(_g_client,0x12,&uStack_88);
                      uStack_88._0_1_ = 0x82;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0xff,&uStack_88);
                        uStack_88._0_1_ = 0x51;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0x32,&uStack_88);
                          uStack_88._0_1_ = 0x22;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0x35,&uStack_88);
                            uStack_88._0_1_ = 0x77;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0x3a,&uStack_88);
                              uStack_88._0_1_ = 0x77;
                              if (_g_client != 0) {
                                i2c_write(_g_client,0x3b,&uStack_88);
                                uStack_88._0_1_ = 0xc;
                                if (_g_client != 0) {
                                  i2c_write(_g_client,0x4c,&uStack_88);
                                  uStack_88._0_1_ = 0;
                                  if (_g_client != 0) {
                                    i2c_write(_g_client,0x4d,&uStack_88);
                                    uStack_88._0_1_ = 0x82;
                                    if (_g_client != 0) {
                                      i2c_write(_g_client,0xff,&uStack_88);
                                      uStack_88._0_1_ = 0x40;
                                      if (_g_client != 0) {
                                        i2c_write(_g_client,0x6a,&uStack_88);
                                        uStack_88._0_1_ = 0x40;
                                        if (_g_client != 0) {
                                          i2c_write(_g_client,0x6b,&uStack_88);
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
LAB_ffffff80087a42bc:
  uVar4 = *(uint *)(_MIPI_Timing + 0x28);
  if ((int)uVar4 < 0x2260) {
    uStack_88._0_1_ = 0x82;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_88);
    }
    iVar5 = 8;
  }
  else {
    uStack_88._0_1_ = 0x81;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_88);
    }
    iVar5 = 4;
  }
  uStack_88._0_1_ = 0x85;
  uVar1 = (undefined1)((ulong)(iVar5 * (uVar4 & 0xffff)) / 0x9c4);
  if (_g_client == 0) {
LAB_ffffff80087a4724:
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
LAB_ffffff80087a4730:
    goto LAB_ffffff80087a4800;
  }
  i2c_write(_g_client,0xff,&uStack_88);
  uStack_88._0_1_ = 0x31;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xa9,&uStack_88);
  uStack_88._0_1_ = 0x17;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xaa,&uStack_88);
  uStack_88._0_1_ = 0xba;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xab,&uStack_88);
  uStack_88._0_1_ = 0xe1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xac,&uStack_88);
  uStack_88._0_1_ = 0x47;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xad,&uStack_88);
  uStack_88._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xae,&uStack_88);
  uStack_88._0_1_ = 0x11;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xae,&uStack_88);
  uStack_88._0_1_ = 0x85;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xff,&uStack_88);
  uStack_88._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xc0,&uStack_88);
  uStack_88 = (ushort)uStack_88._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0xb0,&uStack_88);
  uStack_88._0_1_ = 0xd0;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xff,&uStack_88);
  uStack_88 = (ushort)uStack_88._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0,&uStack_88);
  uStack_88._0_1_ = 8;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,2,&uStack_88);
  uStack_88 = (ushort)uStack_88._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,8,&uStack_88);
  uStack_88._0_1_ = 0x80;
  if (_g_client == 0) {
LAB_ffffff80087a4800:
    uStack_88._0_1_ = uVar1;
  }
  else {
    i2c_write(_g_client,0xc,&uStack_88);
    uStack_88._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1c,&uStack_88);
    uStack_88._0_1_ = 0x70;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x24,&uStack_88);
    uStack_88._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x31,&uStack_88);
    uStack_88._0_1_ = 0x90;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x25,&uStack_88);
    uStack_88._0_1_ = 0x3a;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2a,&uStack_88);
    uStack_88._0_1_ = 0x4f;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x21,&uStack_88);
    uStack_88._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x22,&uStack_88);
    uStack_88._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,10,&uStack_88);
    uStack_88._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x38,&uStack_88);
    uStack_88._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x39,&uStack_88);
    uStack_88._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3a,&uStack_88);
    uStack_88._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3b,&uStack_88);
    uStack_88._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3f,&uStack_88);
    uStack_88._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x40,&uStack_88);
    uStack_88._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x41,&uStack_88);
    uStack_88._0_1_ = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x42,&uStack_88);
    uStack_88._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1e,&uStack_88);
    uStack_88._0_1_ = 0xf0;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x23,&uStack_88);
    uStack_88._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2b,&uStack_88);
    uStack_88._0_1_ = uVar1;
    if (_g_client != 0) {
      i2c_write(_g_client,0x26,&uStack_88);
    }
  }
  LT8911EXB_MIPI_Video_Timing();
  uStack_88._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a4920:
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x7b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_88);
    uStack_88._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_88);
    uStack_88._0_1_ = 0x87;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x31;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x19,&uStack_88);
    uStack_88._0_1_ = 0x1b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x1a,&uStack_88);
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1b,&uStack_88);
      uStack_88 = uStack_88 & 0xff00;
      if (_g_client != 0) {
        i2c_write(_g_client,0x1c,&uStack_88);
        uStack_88 = CONCAT11(uStack_88._1_1_,0x82);
        if (_g_client != 0) {
          i2c_write(_g_client,0xff,&uStack_88);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_88 = uStack_88 & 0xff00, _g_client != 0)) {
    i2c_write(_g_client,9,&uStack_88);
  }
  uStack_88._0_1_ = 0x42;
  bVar2 = uStack_88._1_1_;
  if (_g_client == 0) {
LAB_ffffff80087a4adc:
    uStack_88._1_1_ = bVar2;
  }
  else {
    i2c_write(_g_client,2,&uStack_88);
    bVar2 = uStack_88._1_1_;
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_88);
    uStack_88._0_1_ = 1;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_88);
    uStack_88._0_1_ = 0x1b;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,10,&uStack_88);
    uStack_88._0_1_ = 0x2a;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,4,&uStack_88);
    uStack_88._0_1_ = 0x87;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x10;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xc,&uStack_88);
    uStack_88._0_1_ = 0x81;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0xfc;
    bVar2 = uStack_88._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,9,&uStack_88);
    uStack_88._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_88);
      uStack_88._0_1_ = 0x87;
      if (_g_client != 0) {
        i2c_write(_g_client,0xff,&uStack_88);
        uStack_88._0_1_ = 0x11;
        if (_g_client != 0) {
          i2c_write(_g_client,0xc,&uStack_88);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_88._0_1_ = 0x87, _g_client != 0)) {
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x83;
    if (_g_client != 0) {
      i2c_write(_g_client,0x13,&uStack_88);
      uStack_88._0_1_ = 0x41;
      if (_g_client != 0) {
        i2c_write(_g_client,0x14,&uStack_88);
        uStack_88._0_1_ = 10;
        if (_g_client != 0) {
          i2c_write(_g_client,0x16,&uStack_88);
          uStack_88._0_1_ = 10;
          if (_g_client != 0) {
            i2c_write(_g_client,0x18,&uStack_88);
            uStack_88._0_1_ = 0x33;
            if (_g_client != 0) {
              i2c_write(_g_client,0x19,&uStack_88);
            }
          }
        }
      }
    }
  }
  uStack_88 = CONCAT11(uStack_88._1_1_,0x87);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_88);
  }
  cVar6 = '\0';
  do {
    msleep(5);
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_88 = *(short *)(_g_client + 2);
      auStack_8c[0] = 0x37;
      uStack_86 = 0x10000;
      puStack_80 = auStack_8c;
      uStack_76 = 0x10001;
      sStack_78 = uStack_88;
      puStack_70 = abStack_90;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_90[0];
      }
      if ((0 < (int)uVar4) && ((uVar4 >> 1 & 1) != 0)) {
        printk((char *)0xffffff800999f5ee/*<KERN_3>"\r\nLT8911 tx pll locked"*/);
        uStack_88._0_1_ = 0x87;
        if (_g_client != 0) {
          i2c_write(_g_client,0xff,&uStack_88);
          uStack_88._0_1_ = 0x36;
          if (_g_client != 0) {
            i2c_write(_g_client,0x1a,&uStack_88);
            uStack_88._0_1_ = 0x82;
            if (_g_client != 0) {
              i2c_write(_g_client,0xff,&uStack_88);
              uStack_88._0_1_ = 0x36;
              if (_g_client != 0) {
                i2c_write(_g_client,10,&uStack_88);
                uStack_88 = CONCAT11(uStack_88._1_1_,0x3a);
                if (_g_client != 0) {
                  i2c_write(_g_client,4,&uStack_88);
                }
                break;
              }
            }
          }
        }
        uStack_88 = (ushort)uStack_88._1_1_ << 8;
        break;
      }
    }
    printk((char *)0xffffff800999f607/*<KERN_3>"\r\nLT8911 tx pll unlocked"*/);
    uStack_88._0_1_ = 0x81;
    if (_g_client == 0) {
LAB_ffffff80087a4d34:
      uStack_88 = CONCAT11(uStack_88._1_1_,0x11);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_88);
      uStack_88._0_1_ = 0xfc;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_88);
      uStack_88._0_1_ = 0xfd;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_88);
      uStack_88._0_1_ = 0x87;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xff,&uStack_88);
      uStack_88._0_1_ = 0x10;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xc,&uStack_88);
      uStack_88 = CONCAT11(uStack_88._1_1_,0x11);
      if (_g_client != 0) {
        i2c_write(_g_client,0xc,&uStack_88);
      }
    }
    cVar6 = cVar6 + '\x01';
  } while (cVar6 != '\x05');
  uStack_88._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5034:
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
LAB_ffffff80087a5038:
  }
  else {
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,7,&uStack_88);
    uStack_88._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5034;
    i2c_write(_g_client,7,&uStack_88);
    uStack_88._0_1_ = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,10,&uStack_88);
    uStack_88._0_1_ = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5034;
    i2c_write(_g_client,10,&uStack_88);
    uStack_88._0_1_ = 0x82;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_88);
      uStack_88 = (ushort)uStack_88._1_1_ << 8;
      if (_g_client == 0) goto LAB_ffffff80087a5038;
      i2c_write(_g_client,0x11,&uStack_88);
      uStack_88._0_1_ = 0x10;
      if (_g_client != 0) {
        i2c_write(_g_client,0x13,&uStack_88);
        uStack_88._0_1_ = 0xc;
        if (_g_client != 0) {
          i2c_write(_g_client,0x14,&uStack_88);
          uStack_88._0_1_ = 8;
          if (_g_client != 0) {
            i2c_write(_g_client,0x14,&uStack_88);
            uStack_88._0_1_ = 0x20;
            if (_g_client != 0) {
              i2c_write(_g_client,0x13,&uStack_88);
              uStack_88._0_1_ = 0x82;
              if (_g_client != 0) {
                i2c_write(_g_client,0xff,&uStack_88);
                uStack_88._0_1_ = 0x35;
                if (_g_client != 0) {
                  i2c_write(_g_client,0xe,&uStack_88);
                  uStack_88._0_1_ = 0xa8;
                  if (_g_client != 0) {
                    i2c_write(_g_client,0xff,&uStack_88);
                    uStack_88._0_1_ = 0x10;
                    if (_g_client != 0) {
                      i2c_write(_g_client,0x27,&uStack_88);
                      uStack_88._0_1_ = 0x10;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0x17,&uStack_88);
                        uStack_88._0_1_ = 0x20;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0x18,&uStack_88);
                          uStack_88._0_1_ = 0xa0;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0xff,&uStack_88);
                            uStack_88._0_1_ = 0;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0,&uStack_88);
                              uStack_88 = CONCAT11(uStack_88._1_1_,0x80);
                              if (_g_client != 0) {
                                i2c_write(_g_client,1,&uStack_88);
                              }
                              goto LAB_ffffff80087a50b0;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
LAB_ffffff80087a50a8:
  uStack_88 = CONCAT11(uStack_88._1_1_,0x80);
LAB_ffffff80087a50b0:
  if (___stack_chk_guard != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


