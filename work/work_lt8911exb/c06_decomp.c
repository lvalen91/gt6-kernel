//==== i2c_read @ ffffff80087a3598 body=[[ffffff80087a3598, ffffff80087a3598]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void i2c_read(long param_1,undefined1 param_2)

{
  undefined1 uVar1;
  undefined4 uVar2;
  uint uVar3;
  ulong uVar4;
  undefined1 extraout_w1;
  byte abStack_a0 [4];
  undefined1 auStack_9c [4];
  undefined2 uStack_98;
  undefined4 uStack_96;
  undefined1 *puStack_90;
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  long lStack_78;
  undefined1 **ppuStack_70;
  code *pcStack_68;
  undefined1 auStack_5c [4];
  long lStack_58;
  undefined1 *puStack_50;
  undefined8 uStack_48;
  byte abStack_40 [4];
  undefined1 auStack_3c [4];
  undefined2 uStack_38;
  undefined4 uStack_36;
  undefined1 *puStack_30;
  undefined2 uStack_28;
  undefined4 uStack_26;
  undefined1 *puStack_20;
  undefined8 uStack_18;
  
  uVar4 = 0xffffffff;
  uStack_18 = ___stack_chk_guard;
  if ((param_1 != 0) && (_lt8911exb_active != 0)) {
    puStack_30 = auStack_3c;
    uStack_38 = *(undefined2 *)(param_1 + 2);
    uStack_36 = 0x10000;
    uStack_26 = 0x10001;
    auStack_3c[0] = param_2;
    uStack_28 = uStack_38;
    puStack_20 = abStack_40;
    uVar4 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_38,2);
    if (-1 < (int)uVar4) {
      uVar4 = (ulong)abStack_40[0];
    }
  }
  if (___stack_chk_guard == uStack_18) {
    return;
  }
  uVar2 = __stack_chk_fail(uVar4);
  uStack_48 = 0xffffff80087a3634;
  lStack_58 = ___stack_chk_guard;
  auStack_5c[0] = extraout_w1;
  puStack_50 = auStack_3c + 0x2c;
  if (_g_client != 0) {
    i2c_write(_g_client,uVar2,auStack_5c);
  }
  if (___stack_chk_guard == lStack_58) {
    return;
  }
  uVar1 = __stack_chk_fail();
  pcStack_68 = LT8911EXB_IIC_Read_byte;
  lStack_78 = ___stack_chk_guard;
  ppuStack_70 = &puStack_50;
  if (_g_client == 0) {
    uVar3 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar3 = 0xffffffff;
    }
    else {
      uStack_98 = *(undefined2 *)(_g_client + 2);
      uStack_96 = 0x10000;
      puStack_90 = auStack_9c;
      uStack_86 = 0x10001;
      auStack_9c[0] = uVar1;
      uStack_88 = uStack_98;
      puStack_80 = abStack_a0;
      uVar3 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_98,2);
      if (-1 < (int)uVar3) {
        uVar3 = (uint)abStack_a0[0];
      }
    }
    uVar3 = uVar3 & ((int)uVar3 >> 0x1f ^ 0xffffffffU);
  }
  if (___stack_chk_guard == lStack_78) {
    return;
  }
  __stack_chk_fail(uVar3);
  msleep();
  return;
}


//==== LT8911EXB_IIC_Write_byte @ ffffff80087a3638 body=[[ffffff80087a3638, ffffff80087a3638]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_IIC_Write_byte(undefined4 param_1,undefined1 param_2)

{
  undefined1 *puVar1;
  undefined1 uVar2;
  uint uVar3;
  byte abStack_60 [4];
  undefined1 auStack_5c [4];
  undefined2 uStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  undefined2 uStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  long lStack_38;
  undefined1 *puStack_30;
  code *pcStack_28;
  undefined1 auStack_1c [4];
  undefined8 uStack_18;
  
  puVar1 = auStack_1c + 0xc;
  uStack_18 = ___stack_chk_guard;
  auStack_1c[0] = param_2;
  if (_g_client != 0) {
    i2c_write(_g_client,param_1,auStack_1c);
  }
  if (___stack_chk_guard == uStack_18) {
    return;
  }
  uVar2 = __stack_chk_fail();
  pcStack_28 = LT8911EXB_IIC_Read_byte;
  lStack_38 = ___stack_chk_guard;
  puStack_30 = puVar1;
  if (_g_client == 0) {
    uVar3 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar3 = 0xffffffff;
    }
    else {
      uStack_58 = *(undefined2 *)(_g_client + 2);
      uStack_56 = 0x10000;
      puStack_50 = auStack_5c;
      uStack_46 = 0x10001;
      auStack_5c[0] = uVar2;
      uStack_48 = uStack_58;
      puStack_40 = abStack_60;
      uVar3 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
      if (-1 < (int)uVar3) {
        uVar3 = (uint)abStack_60[0];
      }
    }
    uVar3 = uVar3 & ((int)uVar3 >> 0x1f ^ 0xffffffffU);
  }
  if (___stack_chk_guard == lStack_38) {
    return;
  }
  __stack_chk_fail(uVar3);
  msleep();
  return;
}


//==== LT8911EXB_IIC_Read_byte @ ffffff80087a3698 body=[[ffffff80087a3698, ffffff80087a3698]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_IIC_Read_byte(undefined1 param_1)

{
  uint uVar1;
  byte abStack_40 [4];
  undefined1 auStack_3c [4];
  undefined2 uStack_38;
  undefined4 uStack_36;
  undefined1 *puStack_30;
  undefined2 uStack_28;
  undefined4 uStack_26;
  undefined1 *puStack_20;
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  if (_g_client == 0) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_38 = *(undefined2 *)(_g_client + 2);
      uStack_36 = 0x10000;
      puStack_30 = auStack_3c;
      uStack_26 = 0x10001;
      auStack_3c[0] = param_1;
      uStack_28 = uStack_38;
      puStack_20 = abStack_40;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_38,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_40[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  if (___stack_chk_guard == lStack_18) {
    return;
  }
  __stack_chk_fail(uVar1);
  msleep();
  return;
}


//==== Delay_ms @ ffffff80087a3748 body=[[ffffff80087a3748, ffffff80087a3748]]

void Delay_ms(void)

{
  msleep();
  return;
}


//==== Debug_DispNum @ ffffff80087a3760 body=[[ffffff80087a3760, ffffff80087a3760]]

void Debug_DispNum(undefined4 param_1)

{
  printk(0xffffff800999f5cc,param_1);
  return;
}


//==== Debug_DispStrNum @ ffffff80087a3780 body=[[ffffff80087a3780, ffffff80087a3780]]

void Debug_DispStrNum(undefined8 param_1,undefined4 param_2)

{
  printk(0xffffff800999f5d1,param_1,param_2);
  return;
}


//==== LT8911EX_ChipID @ ffffff80087a37a8 body=[[ffffff80087a37a8, ffffff80087a37a8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EX_ChipID(void)

{
  uint uVar1;
  byte abStack_50 [4];
  undefined1 auStack_4c [4];
  undefined2 uStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined2 uStack_38;
  undefined4 uStack_36;
  undefined1 *puStack_30;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  uStack_48 = CONCAT11(uStack_48._1_1_,0x81);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_48);
    uStack_48 = CONCAT11(uStack_48._1_1_,0x7f);
    if (_g_client != 0) {
      i2c_write(_g_client,8,&uStack_48);
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_48 = *(undefined2 *)(_g_client + 2);
          auStack_4c[0] = 0;
          uStack_46 = 0x10000;
          puStack_40 = auStack_4c;
          uStack_36 = 0x10001;
          uStack_38 = uStack_48;
          puStack_30 = abStack_50;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_48,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_50[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
        goto LAB_ffffff80087a3870;
      }
    }
  }
  uVar1 = 0;
LAB_ffffff80087a3870:
  printk(0xffffff800999f5d1,0xffffff800999f5d9,uVar1);
  if (_g_client == 0) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_48 = *(undefined2 *)(_g_client + 2);
      auStack_4c[0] = 1;
      puStack_40 = auStack_4c;
      uStack_46 = 0x10000;
      uStack_36 = 0x10001;
      uStack_38 = uStack_48;
      puStack_30 = abStack_50;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_48,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_50[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f5d1,0xffffff80099fb72f,uVar1);
  if (_g_client == 0) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_48 = *(undefined2 *)(_g_client + 2);
      auStack_4c[0] = 2;
      puStack_40 = auStack_4c;
      uStack_46 = 0x10000;
      uStack_36 = 0x10001;
      uStack_38 = uStack_48;
      puStack_30 = abStack_50;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_48,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_50[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f5d1,0xffffff80099fb72f,uVar1);
  if (___stack_chk_guard == lStack_28) {
    return;
  }
  __stack_chk_fail();
  return;
}


//==== LT8911EXB_read_edid @ ffffff80087a39c0 body=[[ffffff80087a39c0, ffffff80087a39c0]]

void LT8911EXB_read_edid(void)

{
  return;
}


//==== LT8911EXB_MIPI_Video_Timing @ ffffff80087a39c8 body=[[ffffff80087a39c8, ffffff80087a39c8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_MIPI_Video_Timing(void)

{
  undefined1 uVar1;
  byte bVar2;
  int iVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  undefined8 uVar7;
  ulong uVar8;
  ulong uVar9;
  ulong uVar10;
  undefined8 uVar11;
  ulong uVar12;
  char cVar13;
  ulong uVar14;
  undefined1 auVar15 [16];
  byte abStack_3d0 [4];
  undefined1 auStack_3cc [4];
  undefined2 uStack_3c8;
  undefined4 uStack_3c6;
  undefined1 *puStack_3c0;
  undefined2 uStack_3b8;
  undefined4 uStack_3b6;
  undefined1 *puStack_3b0;
  long lStack_3a8;
  undefined8 *****pppppuStack_3a0;
  code *pcStack_398;
  undefined8 uStack_390;
  undefined8 uStack_388;
  undefined1 auStack_37c [4];
  long lStack_378;
  undefined8 *****pppppuStack_370;
  code *pcStack_368;
  undefined8 uStack_360;
  ulong uStack_358;
  undefined8 uStack_350;
  ulong uStack_348;
  byte abStack_340 [4];
  undefined1 auStack_33c [4];
  undefined2 uStack_338;
  undefined4 uStack_336;
  undefined1 *puStack_330;
  short sStack_328;
  undefined4 uStack_326;
  undefined1 *puStack_320;
  long lStack_318;
  undefined8 *****pppppuStack_310;
  undefined8 uStack_308;
  undefined8 uStack_300;
  undefined8 uStack_2f8;
  undefined8 uStack_2f0;
  undefined8 uStack_2e8;
  byte abStack_2e0 [4];
  undefined1 auStack_2dc [4];
  undefined2 uStack_2d8;
  undefined4 uStack_2d6;
  undefined1 *puStack_2d0;
  undefined2 uStack_2c8;
  undefined4 uStack_2c6;
  undefined1 *puStack_2c0;
  long lStack_2b8;
  undefined8 *****pppppuStack_2b0;
  code *pcStack_2a8;
  undefined8 uStack_2a0;
  undefined8 uStack_298;
  undefined8 uStack_290;
  ulong uStack_288;
  undefined8 uStack_280;
  undefined8 uStack_278;
  undefined8 uStack_270;
  undefined8 uStack_268;
  undefined8 uStack_260;
  ulong uStack_258;
  undefined1 auStack_24c [4];
  long lStack_248;
  undefined8 *****pppppuStack_240;
  code *pcStack_238;
  undefined8 uStack_230;
  undefined8 uStack_228;
  undefined8 uStack_220;
  ulong uStack_218;
  byte abStack_210 [4];
  undefined1 auStack_20c [4];
  undefined2 uStack_208;
  undefined4 uStack_206;
  undefined1 *puStack_200;
  ushort uStack_1f8;
  undefined4 uStack_1f6;
  undefined1 *puStack_1f0;
  long lStack_1e8;
  long ****pppplStack_1e0;
  code *pcStack_1d8;
  undefined8 uStack_1d0;
  ulong uStack_1c0;
  ulong uStack_1b8;
  undefined1 auStack_1b0 [4];
  undefined1 auStack_1ac [4];
  undefined2 uStack_1a8;
  undefined4 uStack_1a6;
  undefined1 *puStack_1a0;
  short sStack_198;
  undefined4 uStack_196;
  undefined1 *puStack_190;
  long lStack_188;
  undefined1 ****ppppuStack_180;
  undefined8 uStack_178;
  undefined8 uStack_170;
  undefined8 uStack_160;
  ulong uStack_158;
  byte abStack_150 [4];
  undefined1 auStack_14c [4];
  undefined2 uStack_148;
  undefined4 uStack_146;
  undefined1 *puStack_140;
  undefined2 uStack_138;
  undefined4 uStack_136;
  undefined1 *puStack_130;
  long lStack_128;
  undefined1 ***pppuStack_120;
  code *pcStack_118;
  undefined8 uStack_110;
  undefined8 uStack_108;
  undefined8 uStack_100;
  undefined8 uStack_f8;
  byte abStack_f0 [4];
  undefined1 auStack_ec [4];
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  short sStack_d8;
  undefined4 uStack_d6;
  undefined1 *puStack_d0;
  long lStack_c8;
  undefined1 **ppuStack_c0;
  code *pcStack_b8;
  char acStack_5c [4];
  long lStack_58;
  undefined1 *puStack_50;
  code *pcStack_48;
  undefined8 uStack_40;
  undefined8 uStack_38;
  undefined1 auStack_2c [4];
  undefined8 uStack_28;
  
  uStack_28 = ___stack_chk_guard;
  auStack_2c[0] = 0xd0;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_2c);
  }
  iVar6 = _MIPI_Timing[9];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xd,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[9];
  if (_g_client != 0) {
    i2c_write(_g_client,0xe,auStack_2c);
  }
  iVar6 = _MIPI_Timing[8];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xf,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[8];
  if (_g_client != 0) {
    i2c_write(_g_client,0x10,auStack_2c);
  }
  iVar6 = _MIPI_Timing[4];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x11,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x12,auStack_2c);
  }
  iVar6 = _MIPI_Timing[3];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x13,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x14,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[6];
  if (_g_client != 0) {
    i2c_write(_g_client,0x15,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[1];
  if (_g_client != 0) {
    i2c_write(_g_client,0x16,auStack_2c);
  }
  iVar6 = _MIPI_Timing[5];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x17,auStack_2c);
  }
  auStack_2c[0] = (undefined1)_MIPI_Timing[5];
  if (_g_client != 0) {
    i2c_write(_g_client,0x18,auStack_2c);
  }
  iVar6 = *_MIPI_Timing;
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  auStack_2c[0] = (undefined1)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x19,auStack_2c);
  }
  auStack_2c[0] = (undefined1)*_MIPI_Timing;
  if (_g_client != 0) {
    i2c_write(_g_client,0x1a,auStack_2c);
  }
  if (___stack_chk_guard == uStack_28) {
    return;
  }
  __stack_chk_fail();
  pcStack_48 = LT8911EXB_eDP_Video_cfg;
  uStack_40 = 0xffffff800a2b0000;
  uStack_38 = 0xffffff800a2b0000;
  lStack_58 = ___stack_chk_guard;
  acStack_5c[0] = -0x58;
  puStack_50 = auStack_2c + 0xc;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,acStack_5c);
    acStack_5c[0] = -0x78;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2d,acStack_5c);
    }
  }
  iVar6 = _MIPI_Timing[4];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_5c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,5,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[4];
  if (_g_client != 0) {
    i2c_write(_g_client,6,acStack_5c);
  }
  iVar3 = _MIPI_Timing[2] + _MIPI_Timing[1];
  iVar6 = iVar3 + 0xff;
  if (-1 < iVar3) {
    iVar6 = iVar3;
  }
  acStack_5c[0] = (char)((uint)iVar6 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,7,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[2] + (char)_MIPI_Timing[1];
  if (_g_client != 0) {
    i2c_write(_g_client,8,acStack_5c);
  }
  iVar6 = _MIPI_Timing[1];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_5c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,9,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[1];
  if (_g_client != 0) {
    i2c_write(_g_client,10,acStack_5c);
  }
  iVar6 = _MIPI_Timing[3];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_5c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xb,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[3];
  if (_g_client != 0) {
    i2c_write(_g_client,0xc,acStack_5c);
  }
  iVar6 = _MIPI_Timing[9];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_5c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xd,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[9];
  if (_g_client != 0) {
    i2c_write(_g_client,0xe,acStack_5c);
  }
  iVar3 = _MIPI_Timing[7] + _MIPI_Timing[6];
  iVar6 = iVar3 + 0xff;
  if (-1 < iVar3) {
    iVar6 = iVar3;
  }
  acStack_5c[0] = (char)((uint)iVar6 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x11,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[7] + (char)_MIPI_Timing[6];
  if (_g_client != 0) {
    i2c_write(_g_client,0x12,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[6];
  if (_g_client != 0) {
    i2c_write(_g_client,0x14,acStack_5c);
  }
  iVar6 = _MIPI_Timing[8];
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_5c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x15,acStack_5c);
  }
  acStack_5c[0] = (char)_MIPI_Timing[8];
  if (_g_client != 0) {
    i2c_write(_g_client,0x16,acStack_5c);
  }
  if (___stack_chk_guard == lStack_58) {
    return;
  }
  __stack_chk_fail();
  pcStack_b8 = LT8911EXB_init;
  lStack_c8 = ___stack_chk_guard;
  ppuStack_c0 = &puStack_50;
  iVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
  uStack_e8._0_1_ = 0x81;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x7f;
    if (_g_client == 0) {
LAB_ffffff80087a4278:
      uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
LAB_ffffff80087a427c:
    }
    else {
      i2c_write(_g_client,8,&uStack_e8);
      uStack_e8._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,0x49,&uStack_e8);
        uStack_e8._0_1_ = 0x82;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_e8);
        uStack_e8._0_1_ = 0xe;
        if (_g_client == 0) goto LAB_ffffff80087a42bc;
        i2c_write(_g_client,0x5a,&uStack_e8);
        uStack_e8._0_1_ = 0x81;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_e8);
        uStack_e8._0_1_ = 6;
        if (_g_client != 0) {
          i2c_write(_g_client,5,&uStack_e8);
          uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
          if (_g_client == 0) goto LAB_ffffff80087a427c;
          i2c_write(_g_client,0x43,&uStack_e8);
          uStack_e8._0_1_ = 0x1f;
          if (_g_client != 0) {
            i2c_write(_g_client,0x44,&uStack_e8);
            uStack_e8._0_1_ = 0xf7;
            if (_g_client != 0) {
              i2c_write(_g_client,0x45,&uStack_e8);
              uStack_e8._0_1_ = 0xf6;
              if (_g_client != 0) {
                i2c_write(_g_client,0x46,&uStack_e8);
                uStack_e8._0_1_ = 0x7f;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x49,&uStack_e8);
                  uStack_e8._0_1_ = 0x82;
                  if (_g_client != 0) {
                    i2c_write(_g_client,0xff,&uStack_e8);
                    uStack_e8._0_1_ = 0x33;
                    if (_g_client != 0) {
                      i2c_write(_g_client,0x12,&uStack_e8);
                      uStack_e8._0_1_ = 0x82;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0xff,&uStack_e8);
                        uStack_e8._0_1_ = 0x51;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0x32,&uStack_e8);
                          uStack_e8._0_1_ = 0x22;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0x35,&uStack_e8);
                            uStack_e8._0_1_ = 0x77;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0x3a,&uStack_e8);
                              uStack_e8._0_1_ = 0x77;
                              if (_g_client != 0) {
                                i2c_write(_g_client,0x3b,&uStack_e8);
                                uStack_e8._0_1_ = 0xc;
                                if (_g_client != 0) {
                                  i2c_write(_g_client,0x4c,&uStack_e8);
                                  uStack_e8._0_1_ = 0;
                                  if (_g_client != 0) {
                                    i2c_write(_g_client,0x4d,&uStack_e8);
                                    uStack_e8._0_1_ = 0x82;
                                    if (_g_client != 0) {
                                      i2c_write(_g_client,0xff,&uStack_e8);
                                      uStack_e8._0_1_ = 0x40;
                                      if (_g_client != 0) {
                                        i2c_write(_g_client,0x6a,&uStack_e8);
                                        uStack_e8._0_1_ = 0x40;
                                        if (_g_client != 0) {
                                          i2c_write(_g_client,0x6b,&uStack_e8);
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
  uVar4 = _MIPI_Timing[10];
  if ((int)uVar4 < 0x2260) {
    uStack_e8._0_1_ = 0x82;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_e8);
    }
    iVar6 = 8;
  }
  else {
    uStack_e8._0_1_ = 0x81;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_e8);
    }
    iVar6 = 4;
  }
  uStack_e8._0_1_ = 0x85;
  uVar1 = (undefined1)((ulong)(iVar6 * (uVar4 & 0xffff)) / 0x9c4);
  if (_g_client == 0) {
LAB_ffffff80087a4724:
    uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
LAB_ffffff80087a4730:
    goto LAB_ffffff80087a4800;
  }
  i2c_write(_g_client,0xff,&uStack_e8);
  uStack_e8._0_1_ = 0x31;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xa9,&uStack_e8);
  uStack_e8._0_1_ = 0x17;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xaa,&uStack_e8);
  uStack_e8._0_1_ = 0xba;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xab,&uStack_e8);
  uStack_e8._0_1_ = 0xe1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xac,&uStack_e8);
  uStack_e8._0_1_ = 0x47;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xad,&uStack_e8);
  uStack_e8._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xae,&uStack_e8);
  uStack_e8._0_1_ = 0x11;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xae,&uStack_e8);
  uStack_e8._0_1_ = 0x85;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xff,&uStack_e8);
  uStack_e8._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xc0,&uStack_e8);
  uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0xb0,&uStack_e8);
  uStack_e8._0_1_ = 0xd0;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xff,&uStack_e8);
  uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0,&uStack_e8);
  uStack_e8._0_1_ = 8;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,2,&uStack_e8);
  uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,8,&uStack_e8);
  uStack_e8._0_1_ = 0x80;
  if (_g_client == 0) {
LAB_ffffff80087a4800:
    uStack_e8._0_1_ = uVar1;
  }
  else {
    i2c_write(_g_client,0xc,&uStack_e8);
    uStack_e8._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1c,&uStack_e8);
    uStack_e8._0_1_ = 0x70;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x24,&uStack_e8);
    uStack_e8._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x31,&uStack_e8);
    uStack_e8._0_1_ = 0x90;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x25,&uStack_e8);
    uStack_e8._0_1_ = 0x3a;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2a,&uStack_e8);
    uStack_e8._0_1_ = 0x4f;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x21,&uStack_e8);
    uStack_e8._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x22,&uStack_e8);
    uStack_e8._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,10,&uStack_e8);
    uStack_e8._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x38,&uStack_e8);
    uStack_e8._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x39,&uStack_e8);
    uStack_e8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3a,&uStack_e8);
    uStack_e8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3b,&uStack_e8);
    uStack_e8._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3f,&uStack_e8);
    uStack_e8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x40,&uStack_e8);
    uStack_e8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x41,&uStack_e8);
    uStack_e8._0_1_ = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x42,&uStack_e8);
    uStack_e8._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1e,&uStack_e8);
    uStack_e8._0_1_ = 0xf0;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x23,&uStack_e8);
    uStack_e8._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2b,&uStack_e8);
    uStack_e8._0_1_ = uVar1;
    if (_g_client != 0) {
      i2c_write(_g_client,0x26,&uStack_e8);
    }
  }
  LT8911EXB_MIPI_Video_Timing();
  uStack_e8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a4920:
    uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x7b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_e8);
    uStack_e8._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_e8);
    uStack_e8._0_1_ = 0x87;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x31;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x19,&uStack_e8);
    uStack_e8._0_1_ = 0x1b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x1a,&uStack_e8);
    uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1b,&uStack_e8);
      uStack_e8 = uStack_e8 & 0xff00;
      if (_g_client != 0) {
        i2c_write(_g_client,0x1c,&uStack_e8);
        uStack_e8 = CONCAT11(uStack_e8._1_1_,0x82);
        if (_g_client != 0) {
          i2c_write(_g_client,0xff,&uStack_e8);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_e8 = uStack_e8 & 0xff00, _g_client != 0)) {
    i2c_write(_g_client,9,&uStack_e8);
  }
  uStack_e8._0_1_ = 0x42;
  bVar2 = uStack_e8._1_1_;
  if (_g_client == 0) {
LAB_ffffff80087a4adc:
    uStack_e8._1_1_ = bVar2;
  }
  else {
    i2c_write(_g_client,2,&uStack_e8);
    bVar2 = uStack_e8._1_1_;
    uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_e8);
    uStack_e8._0_1_ = 1;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_e8);
    uStack_e8._0_1_ = 0x1b;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,10,&uStack_e8);
    uStack_e8._0_1_ = 0x2a;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,4,&uStack_e8);
    uStack_e8._0_1_ = 0x87;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x10;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xc,&uStack_e8);
    uStack_e8._0_1_ = 0x81;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0xfc;
    bVar2 = uStack_e8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,9,&uStack_e8);
    uStack_e8._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_e8);
      uStack_e8._0_1_ = 0x87;
      if (_g_client != 0) {
        i2c_write(_g_client,0xff,&uStack_e8);
        uStack_e8._0_1_ = 0x11;
        if (_g_client != 0) {
          i2c_write(_g_client,0xc,&uStack_e8);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_e8._0_1_ = 0x87, _g_client != 0)) {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x83;
    if (_g_client != 0) {
      i2c_write(_g_client,0x13,&uStack_e8);
      uStack_e8._0_1_ = 0x41;
      if (_g_client != 0) {
        i2c_write(_g_client,0x14,&uStack_e8);
        uStack_e8._0_1_ = 10;
        if (_g_client != 0) {
          i2c_write(_g_client,0x16,&uStack_e8);
          uStack_e8._0_1_ = 10;
          if (_g_client != 0) {
            i2c_write(_g_client,0x18,&uStack_e8);
            uStack_e8._0_1_ = 0x33;
            if (_g_client != 0) {
              i2c_write(_g_client,0x19,&uStack_e8);
            }
          }
        }
      }
    }
  }
  uStack_e8 = CONCAT11(uStack_e8._1_1_,0x87);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_e8);
  }
  uVar14 = 0;
  uVar7 = 5;
  uVar11 = 9;
  do {
    msleep(5);
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_e8 = *(short *)(_g_client + 2);
      auStack_ec[0] = 0x37;
      uStack_e6 = 0x10000;
      puStack_e0 = auStack_ec;
      uStack_d6 = 0x10001;
      sStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_f0[0];
      }
      if ((0 < (int)uVar4) && ((uVar4 >> 1 & 1) != 0)) {
        printk(0xffffff800999f5ee);
        uStack_e8._0_1_ = 0x87;
        if (_g_client != 0) {
          uVar11 = 0xffffff800a2b0000;
          i2c_write(_g_client,0xff,&uStack_e8);
          uVar7 = 0x36;
          uStack_e8._0_1_ = 0x36;
          if (_g_client != 0) {
            i2c_write(_g_client,0x1a,&uStack_e8);
            uStack_e8._0_1_ = 0x82;
            if (_g_client != 0) {
              i2c_write(_g_client,0xff,&uStack_e8);
              uStack_e8._0_1_ = 0x36;
              if (_g_client != 0) {
                i2c_write(_g_client,10,&uStack_e8);
                uStack_e8 = CONCAT11(uStack_e8._1_1_,0x3a);
                if (_g_client != 0) {
                  i2c_write(_g_client,4,&uStack_e8);
                }
                break;
              }
            }
          }
        }
        uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
        break;
      }
    }
    printk(0xffffff800999f607);
    uStack_e8._0_1_ = 0x81;
    if (_g_client == 0) {
LAB_ffffff80087a4d34:
      uStack_e8 = CONCAT11(uStack_e8._1_1_,0x11);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_e8);
      uStack_e8._0_1_ = 0xfc;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_e8);
      uStack_e8._0_1_ = 0xfd;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_e8);
      uStack_e8._0_1_ = 0x87;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xff,&uStack_e8);
      uStack_e8._0_1_ = 0x10;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xc,&uStack_e8);
      uStack_e8 = CONCAT11(uStack_e8._1_1_,0x11);
      if (_g_client != 0) {
        i2c_write(_g_client,0xc,&uStack_e8);
      }
    }
    uVar4 = (int)uVar14 + 1;
    uVar14 = (ulong)uVar4;
  } while ((uVar4 & 0xff) != 5);
  uStack_e8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5034:
    uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
LAB_ffffff80087a5038:
    goto LAB_ffffff80087a50a8;
  }
  uVar7 = 0xff;
  i2c_write(_g_client,0xff,&uStack_e8);
  uStack_e8._0_1_ = 0xfe;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,7,&uStack_e8);
  uStack_e8._0_1_ = 0xff;
  if (_g_client == 0) goto LAB_ffffff80087a5034;
  i2c_write(_g_client,7,&uStack_e8);
  uStack_e8._0_1_ = 0xfc;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,10,&uStack_e8);
  uStack_e8._0_1_ = 0xfe;
  if (_g_client == 0) goto LAB_ffffff80087a5034;
  i2c_write(_g_client,10,&uStack_e8);
  uVar7 = 0x82;
  uStack_e8._0_1_ = 0x82;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,0xff,&uStack_e8);
  uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a5038;
  i2c_write(_g_client,0x11,&uStack_e8);
  uStack_e8._0_1_ = 0x10;
  if (_g_client == 0) {
LAB_ffffff80087a50a8:
    uStack_e8 = CONCAT11(uStack_e8._1_1_,0x80);
  }
  else {
    i2c_write(_g_client,0x13,&uStack_e8);
    uStack_e8._0_1_ = 0xc;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_e8);
    uStack_e8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_e8);
    uStack_e8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x13,&uStack_e8);
    uStack_e8._0_1_ = 0x82;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x35;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xe,&uStack_e8);
    uStack_e8._0_1_ = 0xa8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_e8);
    uVar7 = 0x10;
    uStack_e8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x27,&uStack_e8);
    uStack_e8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x17,&uStack_e8);
    uStack_e8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x18,&uStack_e8);
    uStack_e8._0_1_ = 0xa0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0,&uStack_e8);
    uStack_e8 = CONCAT11(uStack_e8._1_1_,0x80);
    if (_g_client != 0) {
      i2c_write(_g_client,1,&uStack_e8);
    }
  }
  if (___stack_chk_guard == lStack_c8) {
    return;
  }
  __stack_chk_fail();
  pcStack_118 = LT8911EXB_video_check;
  uStack_110 = 0xffffff800a0d6000;
  uStack_108 = 0xffffff800999f607;
  lStack_128 = ___stack_chk_guard;
  uStack_148._0_1_ = 0x85;
  pppuStack_120 = &ppuStack_c0;
  uStack_100 = uVar11;
  uStack_f8 = uVar7;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_148);
    uStack_148._0_1_ = 0;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1d,&uStack_148);
      uStack_148._0_1_ = 0xf7;
      if (_g_client != 0) {
        i2c_write(_g_client,0x40,&uStack_148);
        uStack_148._0_1_ = 0x30;
        if (_g_client != 0) {
          i2c_write(_g_client,0x41,&uStack_148);
        }
      }
    }
  }
  if (ScrambleMode == '\0') {
    uStack_148._0_1_ = 2;
  }
  else {
    uStack_148._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_148);
  }
  uStack_148._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5248:
    uStack_148 = CONCAT11(uStack_148._1_1_,0x85);
  }
  else {
    i2c_write(_g_client,0xff,&uStack_148);
    uStack_148._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_148);
    uStack_148._0_1_ = 0xfd;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_148);
    uStack_148 = CONCAT11(uStack_148._1_1_,0x85);
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_148);
    }
  }
  msleep(200);
  if ((_g_client == 0) || (_lt8911exb_active == 0)) {
LAB_ffffff80087a5338:
    printk(0xffffff800999f644);
    if (_g_client != 0) goto LAB_ffffff80087a534c;
LAB_ffffff80087a5538:
    uVar4 = 0;
    uVar8 = _g_client;
  }
  else {
    uStack_148 = *(undefined2 *)(_g_client + 2);
    auStack_14c[0] = 0x50;
    puStack_140 = auStack_14c;
    uStack_146 = 0x10000;
    uStack_136 = 0x10001;
    uStack_138 = uStack_148;
    puStack_130 = abStack_150;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_150[0];
    }
    if (((int)uVar4 < 1) || ((uVar4 & 0xff) != 3)) goto LAB_ffffff80087a5338;
    if (_g_client == 0) {
      uVar4 = 0;
LAB_ffffff80087a548c:
      uVar5 = 0;
      uVar4 = (uVar4 & 0xff) << 0x10;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_148 = *(undefined2 *)(_g_client + 2);
        auStack_14c[0] = 0x4d;
        puStack_140 = auStack_14c;
        uStack_146 = 0x10000;
        uStack_136 = 0x10001;
        uStack_138 = uStack_148;
        puStack_130 = abStack_150;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_150[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      if (_g_client == 0) goto LAB_ffffff80087a548c;
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_148 = *(undefined2 *)(_g_client + 2);
        auStack_14c[0] = 0x4e;
        puStack_140 = auStack_14c;
        uStack_146 = 0x10000;
        uStack_136 = 0x10001;
        uStack_138 = uStack_148;
        puStack_130 = abStack_150;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_150[0];
        }
      }
      uVar4 = (uVar4 & 0xff) << 0x10 | (uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar5 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar5 = 0xffffffff;
        }
        else {
          uStack_148 = *(undefined2 *)(_g_client + 2);
          auStack_14c[0] = 0x4f;
          puStack_140 = auStack_14c;
          uStack_146 = 0x10000;
          uStack_136 = 0x10001;
          uStack_138 = uStack_148;
          puStack_130 = abStack_150;
          uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
          if (-1 < (int)uVar5) {
            uVar5 = (uint)abStack_150[0];
          }
        }
        uVar5 = uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU);
      }
    }
    printk(0xffffff800999f622);
    printk(0xffffff800999f5cc,uVar4 | uVar5);
    if (_g_client == 0) goto LAB_ffffff80087a5538;
LAB_ffffff80087a534c:
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_148 = *(undefined2 *)(_g_client + 2);
      auStack_14c[0] = 0x76;
      puStack_140 = auStack_14c;
      uStack_146 = 0x10000;
      uStack_136 = 0x10001;
      uStack_138 = uStack_148;
      puStack_130 = abStack_150;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_150[0];
      }
    }
    uVar4 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar8 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_148 = *(undefined2 *)(_g_client + 2);
        auStack_14c[0] = 0x77;
        puStack_140 = auStack_14c;
        uStack_146 = 0x10000;
        uStack_136 = 0x10001;
        uStack_138 = uStack_148;
        puStack_130 = abStack_150;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_150[0];
        }
      }
      uVar8 = (ulong)(uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU));
    }
  }
  printk(0xffffff800999f667);
  printk(0xffffff800999f5cc,(uint)uVar8 | uVar4);
  uStack_148 = CONCAT11(uStack_148._1_1_,0xd0);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_148);
    if (_g_client == 0) {
      uVar5 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_148 = *(undefined2 *)(_g_client + 2);
        auStack_14c[0] = 0x82;
        puStack_140 = auStack_14c;
        uStack_146 = 0x10000;
        uStack_136 = 0x10001;
        uStack_138 = uStack_148;
        puStack_130 = abStack_150;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_150[0];
        }
      }
      uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_148 = *(undefined2 *)(_g_client + 2);
          auStack_14c[0] = 0x83;
          puStack_140 = auStack_14c;
          uStack_146 = 0x10000;
          uStack_136 = 0x10001;
          uStack_138 = uStack_148;
          puStack_130 = abStack_150;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_150[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  printk(0xffffff800999f683);
  printk(0xffffff800999f5cc,(ulong)(uVar4 | uVar5) / 3);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_148 = *(undefined2 *)(_g_client + 2);
      auStack_14c[0] = 0x85;
      uStack_146 = 0x10000;
      puStack_140 = auStack_14c;
      uStack_136 = 0x10001;
      uStack_138 = uStack_148;
      puStack_130 = abStack_150;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_150[0];
      }
    }
    uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_148 = *(undefined2 *)(_g_client + 2);
        auStack_14c[0] = 0x86;
        puStack_140 = auStack_14c;
        uStack_146 = 0x10000;
        uStack_136 = 0x10001;
        uStack_138 = uStack_148;
        puStack_130 = abStack_150;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_150[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
    }
  }
  uVar8 = (ulong)(uVar4 | uVar5);
  printk(0xffffff800999f6ab);
  printk(0xffffff800999f5cc,uVar8);
  if (___stack_chk_guard == lStack_128) {
    return;
  }
  auVar15 = __stack_chk_fail();
  uStack_178 = 0xffffff80087a57b4;
  uStack_170 = 0x85;
  uStack_160 = 0xffffff800a2b0000;
  uVar7 = 0xffffff800a2b0000;
  uVar9 = auVar15._8_8_ & 0xffffffff;
  uVar12 = auVar15._0_8_ & 0xffffffff;
  lStack_188 = ___stack_chk_guard;
  uStack_1a8._0_1_ = 0xa6;
  ppppuStack_180 = &pppuStack_120;
  uStack_158 = uVar8;
  if (_g_client == 0) {
    uVar8 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_1a8);
    uVar8 = _g_client;
  }
  uStack_1a8._0_1_ = auVar15[2] & 0xf | 0x80;
  uVar10 = 0;
  if (uVar8 != 0) {
    i2c_write(uVar8,0x2b,&uStack_1a8);
    uVar10 = _g_client;
  }
  uStack_1a8._0_1_ = auVar15[1];
  if (uVar10 == 0) {
LAB_ffffff80087a58b8:
    uStack_1a8 = (ushort)uStack_1a8._1_1_ << 8;
  }
  else {
    i2c_write(uVar10,0x2b,&uStack_1a8);
    uStack_1a8._0_1_ = (byte)uVar12;
    if (_g_client == 0) goto LAB_ffffff80087a58b8;
    i2c_write(_g_client,0x2b,&uStack_1a8);
    uStack_1a8._0_1_ = 0;
    if ((_g_client == 0) || (i2c_write(_g_client,0x2b,&uStack_1a8), _g_client == 0))
    goto LAB_ffffff80087a58b8;
    uStack_1a8._0_1_ = (char)uVar9;
    i2c_write(_g_client,0x2b,&uStack_1a8);
    uStack_1a8 = (ushort)uStack_1a8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_1a8);
    }
  }
  msleep(0x14);
  if ((_g_client != 0) && (_lt8911exb_active != 0)) {
    uStack_1a8 = *(short *)(_g_client + 2);
    auStack_1ac[0] = 0x25;
    puStack_1a0 = auStack_1ac;
    uStack_1a6 = 0x10000;
    uStack_196 = 0x10001;
    sStack_198 = uStack_1a8;
    puStack_190 = auStack_1b0;
    i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1a8,2);
  }
  if (___stack_chk_guard == lStack_188) {
    return;
  }
  uVar8 = __stack_chk_fail();
  pcStack_1d8 = DpcdRead;
  uStack_1d0 = 0xffffff800a2b0000;
  uVar10 = uVar8 & 0xffffffff;
  lStack_1e8 = ___stack_chk_guard;
  uStack_208._0_1_ = 0xac;
  pppplStack_1e0 = (long ****)&ppppuStack_180;
  uStack_1c0 = uVar12;
  uStack_1b8 = uVar9;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    uVar9 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_208);
    uStack_208._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_208);
    uVar7 = 0xa6;
    uStack_208._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_208);
    uStack_208._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_208);
    uStack_208._0_1_ = 0xa6;
    uVar9 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_208);
      uVar9 = _g_client;
    }
  }
  uStack_208._0_1_ = (byte)(uVar8 >> 0x10) & 0xf | 0x90;
  uVar12 = 0;
  if (uVar9 != 0) {
    i2c_write(uVar9,0x2b,&uStack_208);
    uVar12 = _g_client;
  }
  uStack_208._0_1_ = (byte)(uVar8 >> 8);
  if (uVar12 == 0) {
LAB_ffffff80087a5aa8:
    uStack_208 = (ushort)uStack_208._1_1_ << 8;
  }
  else {
    i2c_write(uVar12,0x2b,&uStack_208);
    uStack_208._0_1_ = (byte)uVar10;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_208);
    uStack_208._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_208);
    uStack_208 = (ushort)uStack_208._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_208);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_208 = uStack_208 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  uVar10 = 0xffffff800a0d6000;
  if (_lt8911exb_active == 0) {
    uVar4 = 0xffffffff;
  }
  else {
    uStack_208 = *(ushort *)(_g_client + 2);
    auStack_20c[0] = 0x25;
    puStack_200 = auStack_20c;
    uStack_206 = 0x10000;
    uStack_1f6 = 0x10001;
    uStack_1f8 = uStack_208;
    puStack_1f0 = abStack_210;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_208,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_210[0];
    }
  }
  if (((int)uVar4 < 1) || ((uVar4 & 0xf) != 0xc)) {
    uStack_208 = CONCAT11(uStack_208._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      uVar10 = 0xff;
      i2c_write(_g_client,0xff,&uStack_208);
      uStack_208 = CONCAT11(uStack_208._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_208);
      uStack_208._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_208);
        uStack_208._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_208);
          uStack_208 = CONCAT11(uStack_208._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_208);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_208 = CONCAT11(uStack_208._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar4 = 0;
  }
  else {
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_208 = *(ushort *)(_g_client + 2);
        auStack_20c[0] = 0x39;
        puStack_200 = auStack_20c;
        uStack_206 = 0x10000;
        uStack_1f6 = 0x10001;
        uStack_1f8 = uStack_208;
        puStack_1f0 = abStack_210;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_208,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_210[0];
        }
      }
      uVar4 = 0;
      if ((0 < (int)uVar5) && ((uVar5 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_208 = *(ushort *)(_g_client + 2);
            auStack_20c[0] = 0x2b;
            puStack_200 = auStack_20c;
            uStack_206 = 0x10000;
            uStack_1f6 = 0x10001;
            uStack_1f8 = uStack_208;
            puStack_1f0 = abStack_210;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_208,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar4 = 0;
            }
            else {
              uStack_208 = *(ushort *)(_g_client + 2);
              auStack_20c[0] = 0x2b;
              puStack_200 = auStack_20c;
              uStack_206 = 0x10000;
              uStack_1f6 = 0x10001;
              uStack_1f8 = uStack_208;
              puStack_1f0 = abStack_210;
              uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_208,2);
              if (-1 < (int)uVar4) {
                uVar4 = (uint)abStack_210[0];
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == lStack_1e8) {
    return;
  }
  __stack_chk_fail(uVar4);
  pcStack_238 = LT8911EX_link_train;
  uStack_230 = 0xffffff800a0d6000;
  uStack_220 = 0xffffff800a2b0000;
  lStack_248 = ___stack_chk_guard;
  auStack_24c[0] = 0x85;
  pppppuStack_240 = &pppplStack_1e0;
  uStack_228 = uVar7;
  uStack_218 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_24c);
  }
  if (ScrambleMode == '\0') {
    auStack_24c[0] = 2;
  }
  else {
    auStack_24c[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_24c);
  }
  auStack_24c[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_24c[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_24c);
    auStack_24c[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_24c);
    auStack_24c[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_24c);
    auStack_24c[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_24c);
    auStack_24c[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 0xff;
    i2c_write(_g_client,0xff,auStack_24c);
    auStack_24c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_24c);
    auStack_24c[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_24c);
    auStack_24c[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_24c);
    auStack_24c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 10;
    i2c_write(_g_client,10,auStack_24c);
    auStack_24c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_24c);
    auStack_24c[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_24c);
    auStack_24c[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_24c);
    auStack_24c[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_24c);
    auStack_24c[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_24c);
    auStack_24c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_24c);
    auStack_24c[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_24c);
    }
  }
  if (___stack_chk_guard == lStack_248) {
    return;
  }
  __stack_chk_fail();
  pcStack_2a8 = LT8911EX_link_train_result;
  uStack_2a0 = 0x11;
  uStack_298 = 0x10;
  uStack_290 = 0xfd;
  uStack_280 = 0xffffff800a2b0000;
  uStack_278 = 0xffffff800a2b0000;
  uStack_270 = 0xac;
  uStack_268 = 0xffffff800a2b0000;
  uStack_260 = 0x85;
  lStack_2b8 = ___stack_chk_guard;
  uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0xac);
  pppppuStack_2b0 = &pppppuStack_240;
  uStack_288 = uVar14;
  uStack_258 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_2d8);
  }
  cVar13 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_2d8 = *(undefined2 *)(_g_client + 2);
      auStack_2dc[0] = 0x82;
      uStack_2d6 = 0x10000;
      uStack_2c6 = 0x10001;
      puStack_2d0 = auStack_2dc;
      uStack_2c8 = uStack_2d8;
      puStack_2c0 = abStack_2e0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
      if ((int)uVar4 < 0) {
        if (0 < (int)uVar4) goto LAB_ffffff80087a6130;
      }
      else {
        uVar4 = (uint)abStack_2e0[0];
        if (abStack_2e0[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar4 >> 5 & 1) != 0) {
            uVar7 = 0xffffff800999f6c5;
            if ((uVar4 & 0x1f) != 0x1e) {
              uVar7 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar7);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_2d8 = *(undefined2 *)(_g_client + 2);
                auStack_2dc[0] = 0x83;
                puStack_2d0 = auStack_2dc;
                uStack_2d6 = 0x10000;
                uStack_2c6 = 0x10001;
                uStack_2c8 = uStack_2d8;
                puStack_2c0 = abStack_2e0;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_2e0[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar4);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_2d8 = *(undefined2 *)(_g_client + 2);
                auStack_2dc[0] = 0x84;
                puStack_2d0 = auStack_2dc;
                uStack_2d6 = 0x10000;
                uStack_2c6 = 0x10001;
                uStack_2c8 = uStack_2d8;
                puStack_2c0 = abStack_2e0;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_2e0[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar4);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar13 = cVar13 + '\x01';
  } while (cVar13 != '\n');
  if (___stack_chk_guard == lStack_2b8) {
    return;
  }
  __stack_chk_fail();
  uStack_308 = 0xffffff80087a629c;
  uStack_300 = 0xffffff800a0d6000;
  uStack_2f8 = 0xffffff800a2b0000;
  uStack_2f0 = 0xffffff800999f727;
  uStack_2e8 = 100;
  lStack_318 = ___stack_chk_guard;
  uStack_338._0_1_ = 0x85;
  pppppuStack_310 = &pppppuStack_2b0;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_338);
  }
  if (ScrambleMode == '\0') {
    uStack_338._0_1_ = 2;
  }
  else {
    uStack_338._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_338);
  }
  uStack_338._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_338._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_338);
    uStack_338._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_338);
    uStack_338._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_338);
    }
  }
  msleep(0x32);
  uStack_338 = CONCAT11(uStack_338._1_1_,0x85);
  if (_g_client == 0) {
    uVar14 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_338);
    if (_g_client == 0) {
      uVar14 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_338 = *(short *)(_g_client + 2);
        auStack_33c[0] = 0x76;
        puStack_330 = auStack_33c;
        uStack_336 = 0x10000;
        uStack_326 = 0x10001;
        sStack_328 = uStack_338;
        puStack_320 = abStack_340;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_338,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_340[0];
        }
      }
      uVar14 = (ulong)((uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_338 = *(short *)(_g_client + 2);
          auStack_33c[0] = 0x77;
          puStack_330 = auStack_33c;
          uStack_336 = 0x10000;
          uStack_326 = 0x10001;
          sStack_328 = uStack_338;
          puStack_320 = abStack_340;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_338,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_340[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar4 = uVar4 | (uint)uVar14;
  if ((_MIPI_Timing[9] + -5 < (int)uVar4) && ((int)uVar4 < _MIPI_Timing[9] + 5)) {
    uVar14 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_338._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_338 = CONCAT11(uStack_338._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_338);
        uStack_338._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_338);
        uStack_338._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_338);
        uStack_338._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_338);
        uStack_338 = CONCAT11(uStack_338._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_338);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_338._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_338 = (ushort)uStack_338._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_338);
      uStack_338 = CONCAT11(uStack_338._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_338);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_338 = CONCAT11(uStack_338._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_338), _g_client == 0)) {
    uVar8 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_338 = *(short *)(_g_client + 2);
      auStack_33c[0] = 0x87;
      puStack_330 = auStack_33c;
      uStack_336 = 0x10000;
      uStack_326 = 0x10001;
      sStack_328 = uStack_338;
      puStack_320 = abStack_340;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_338,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_340[0];
      }
    }
    uVar8 = (ulong)(uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar8);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar8 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_318) {
    return;
  }
  __stack_chk_fail();
  pcStack_368 = LT8911EX_TxSwingPreSet;
  uStack_360 = 0xffffff800a0d6000;
  uStack_350 = 0xffffff800999f762;
  lStack_378 = ___stack_chk_guard;
  auStack_37c[0] = 0x82;
  pppppuStack_370 = &pppppuStack_310;
  uStack_358 = uVar14;
  uStack_348 = uVar8;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_37c);
  }
  uVar14 = (ulong)Level;
  auStack_37c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_37c);
    uVar14 = (ulong)Level;
  }
  auStack_37c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_37c);
    auStack_37c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_37c);
      auStack_37c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_37c);
      }
    }
  }
  uVar14 = (ulong)Level;
  auStack_37c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_37c);
    uVar14 = (ulong)Level;
  }
  auStack_37c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_37c);
    auStack_37c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_37c);
      auStack_37c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_37c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_37c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_378) {
    return;
  }
  __stack_chk_fail();
  pcStack_398 = PCR_Status;
  uStack_390 = 0xffffff800a0d6000;
  uStack_388 = 0xffffff800a2b0000;
  lStack_3a8 = ___stack_chk_guard;
  uStack_3c8 = CONCAT11(uStack_3c8._1_1_,0xd0);
  pppppuStack_3a0 = &pppppuStack_370;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_3c8), _g_client == 0)) {
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_3c8 = *(undefined2 *)(_g_client + 2);
      auStack_3cc[0] = 0x87;
      puStack_3c0 = auStack_3cc;
      uStack_3c6 = 0x10000;
      uStack_3b6 = 0x10001;
      uStack_3b8 = uStack_3c8;
      puStack_3b0 = abStack_3d0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_3c8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_3d0[0];
      }
    }
    uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar4);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar4 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_3a8) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar7 = gpio_to_desc();
    gpiod_set_raw_value(uVar7,0);
    msleep(100);
    uVar7 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar7,1);
    msleep(100);
  }
  return;
}


//==== LT8911EXB_eDP_Video_cfg @ ffffff80087a3c50 body=[[ffffff80087a3c50, ffffff80087a3c50]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_eDP_Video_cfg(void)

{
  undefined1 uVar1;
  byte bVar2;
  int iVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  undefined8 uVar7;
  ulong uVar8;
  ulong uVar9;
  ulong uVar10;
  undefined8 uVar11;
  ulong uVar12;
  char cVar13;
  ulong uVar14;
  undefined1 auVar15 [16];
  byte abStack_3a0 [4];
  undefined1 auStack_39c [4];
  undefined2 uStack_398;
  undefined4 uStack_396;
  undefined1 *puStack_390;
  undefined2 uStack_388;
  undefined4 uStack_386;
  undefined1 *puStack_380;
  long lStack_378;
  undefined8 *****pppppuStack_370;
  code *pcStack_368;
  undefined8 uStack_360;
  undefined8 uStack_358;
  undefined1 auStack_34c [4];
  long lStack_348;
  undefined8 *****pppppuStack_340;
  code *pcStack_338;
  undefined8 uStack_330;
  ulong uStack_328;
  undefined8 uStack_320;
  ulong uStack_318;
  byte abStack_310 [4];
  undefined1 auStack_30c [4];
  undefined2 uStack_308;
  undefined4 uStack_306;
  undefined1 *puStack_300;
  short sStack_2f8;
  undefined4 uStack_2f6;
  undefined1 *puStack_2f0;
  long lStack_2e8;
  undefined8 *****pppppuStack_2e0;
  undefined8 uStack_2d8;
  undefined8 uStack_2d0;
  undefined8 uStack_2c8;
  undefined8 uStack_2c0;
  undefined8 uStack_2b8;
  byte abStack_2b0 [4];
  undefined1 auStack_2ac [4];
  undefined2 uStack_2a8;
  undefined4 uStack_2a6;
  undefined1 *puStack_2a0;
  undefined2 uStack_298;
  undefined4 uStack_296;
  undefined1 *puStack_290;
  long lStack_288;
  undefined8 *****pppppuStack_280;
  code *pcStack_278;
  undefined8 uStack_270;
  undefined8 uStack_268;
  undefined8 uStack_260;
  ulong uStack_258;
  undefined8 uStack_250;
  undefined8 uStack_248;
  undefined8 uStack_240;
  undefined8 uStack_238;
  undefined8 uStack_230;
  ulong uStack_228;
  undefined1 auStack_21c [4];
  long lStack_218;
  long ****pppplStack_210;
  code *pcStack_208;
  undefined8 uStack_200;
  undefined8 uStack_1f8;
  undefined8 uStack_1f0;
  ulong uStack_1e8;
  byte abStack_1e0 [4];
  undefined1 auStack_1dc [4];
  undefined2 uStack_1d8;
  undefined4 uStack_1d6;
  undefined1 *puStack_1d0;
  ushort uStack_1c8;
  undefined4 uStack_1c6;
  undefined1 *puStack_1c0;
  long lStack_1b8;
  char ****ppppcStack_1b0;
  code *pcStack_1a8;
  undefined8 uStack_1a0;
  ulong uStack_190;
  ulong uStack_188;
  undefined1 auStack_180 [4];
  undefined1 auStack_17c [4];
  undefined2 uStack_178;
  undefined4 uStack_176;
  undefined1 *puStack_170;
  short sStack_168;
  undefined4 uStack_166;
  undefined1 *puStack_160;
  long lStack_158;
  char ***pppcStack_150;
  undefined8 uStack_148;
  undefined8 uStack_140;
  undefined8 uStack_130;
  ulong uStack_128;
  byte abStack_120 [4];
  undefined1 auStack_11c [4];
  undefined2 uStack_118;
  undefined4 uStack_116;
  undefined1 *puStack_110;
  undefined2 uStack_108;
  undefined4 uStack_106;
  undefined1 *puStack_100;
  long lStack_f8;
  char **ppcStack_f0;
  code *pcStack_e8;
  undefined8 uStack_e0;
  undefined8 uStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  byte abStack_c0 [4];
  undefined1 auStack_bc [4];
  undefined2 uStack_b8;
  undefined4 uStack_b6;
  undefined1 *puStack_b0;
  short sStack_a8;
  undefined4 uStack_a6;
  undefined1 *puStack_a0;
  long lStack_98;
  char *pcStack_90;
  code *pcStack_88;
  char acStack_2c [4];
  undefined8 uStack_28;
  
  uStack_28 = ___stack_chk_guard;
  acStack_2c[0] = -0x58;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,acStack_2c);
    acStack_2c[0] = -0x78;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2d,acStack_2c);
    }
  }
  iVar6 = *(int *)(_MIPI_Timing + 0x10);
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_2c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,5,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 0x10);
  if (_g_client != 0) {
    i2c_write(_g_client,6,acStack_2c);
  }
  iVar3 = *(int *)(_MIPI_Timing + 8) + *(int *)(_MIPI_Timing + 4);
  iVar6 = iVar3 + 0xff;
  if (-1 < iVar3) {
    iVar6 = iVar3;
  }
  acStack_2c[0] = (char)((uint)iVar6 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,7,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 8) + (char)*(undefined4 *)(_MIPI_Timing + 4);
  if (_g_client != 0) {
    i2c_write(_g_client,8,acStack_2c);
  }
  iVar6 = *(int *)(_MIPI_Timing + 4);
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_2c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,9,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 4);
  if (_g_client != 0) {
    i2c_write(_g_client,10,acStack_2c);
  }
  iVar6 = *(int *)(_MIPI_Timing + 0xc);
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_2c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xb,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 0xc);
  if (_g_client != 0) {
    i2c_write(_g_client,0xc,acStack_2c);
  }
  iVar6 = *(int *)(_MIPI_Timing + 0x24);
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_2c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0xd,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 0x24);
  if (_g_client != 0) {
    i2c_write(_g_client,0xe,acStack_2c);
  }
  iVar3 = *(int *)(_MIPI_Timing + 0x1c) + *(int *)(_MIPI_Timing + 0x18);
  iVar6 = iVar3 + 0xff;
  if (-1 < iVar3) {
    iVar6 = iVar3;
  }
  acStack_2c[0] = (char)((uint)iVar6 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x11,acStack_2c);
  }
  acStack_2c[0] =
       (char)*(undefined4 *)(_MIPI_Timing + 0x1c) + (char)*(undefined4 *)(_MIPI_Timing + 0x18);
  if (_g_client != 0) {
    i2c_write(_g_client,0x12,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 0x18);
  if (_g_client != 0) {
    i2c_write(_g_client,0x14,acStack_2c);
  }
  iVar6 = *(int *)(_MIPI_Timing + 0x20);
  iVar3 = iVar6 + 0xff;
  if (-1 < iVar6) {
    iVar3 = iVar6;
  }
  acStack_2c[0] = (char)((uint)iVar3 >> 8);
  if (_g_client != 0) {
    i2c_write(_g_client,0x15,acStack_2c);
  }
  acStack_2c[0] = (char)*(undefined4 *)(_MIPI_Timing + 0x20);
  if (_g_client != 0) {
    i2c_write(_g_client,0x16,acStack_2c);
  }
  if (___stack_chk_guard == uStack_28) {
    return;
  }
  __stack_chk_fail();
  pcStack_88 = LT8911EXB_init;
  lStack_98 = ___stack_chk_guard;
  pcStack_90 = acStack_2c + 0xc;
  iVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
  uStack_b8._0_1_ = 0x81;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x7f;
    if (_g_client == 0) {
LAB_ffffff80087a4278:
      uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
LAB_ffffff80087a427c:
    }
    else {
      i2c_write(_g_client,8,&uStack_b8);
      uStack_b8._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,0x49,&uStack_b8);
        uStack_b8._0_1_ = 0x82;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_b8);
        uStack_b8._0_1_ = 0xe;
        if (_g_client == 0) goto LAB_ffffff80087a42bc;
        i2c_write(_g_client,0x5a,&uStack_b8);
        uStack_b8._0_1_ = 0x81;
        if (_g_client == 0) goto LAB_ffffff80087a4278;
        i2c_write(_g_client,0xff,&uStack_b8);
        uStack_b8._0_1_ = 6;
        if (_g_client != 0) {
          i2c_write(_g_client,5,&uStack_b8);
          uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
          if (_g_client == 0) goto LAB_ffffff80087a427c;
          i2c_write(_g_client,0x43,&uStack_b8);
          uStack_b8._0_1_ = 0x1f;
          if (_g_client != 0) {
            i2c_write(_g_client,0x44,&uStack_b8);
            uStack_b8._0_1_ = 0xf7;
            if (_g_client != 0) {
              i2c_write(_g_client,0x45,&uStack_b8);
              uStack_b8._0_1_ = 0xf6;
              if (_g_client != 0) {
                i2c_write(_g_client,0x46,&uStack_b8);
                uStack_b8._0_1_ = 0x7f;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x49,&uStack_b8);
                  uStack_b8._0_1_ = 0x82;
                  if (_g_client != 0) {
                    i2c_write(_g_client,0xff,&uStack_b8);
                    uStack_b8._0_1_ = 0x33;
                    if (_g_client != 0) {
                      i2c_write(_g_client,0x12,&uStack_b8);
                      uStack_b8._0_1_ = 0x82;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0xff,&uStack_b8);
                        uStack_b8._0_1_ = 0x51;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0x32,&uStack_b8);
                          uStack_b8._0_1_ = 0x22;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0x35,&uStack_b8);
                            uStack_b8._0_1_ = 0x77;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0x3a,&uStack_b8);
                              uStack_b8._0_1_ = 0x77;
                              if (_g_client != 0) {
                                i2c_write(_g_client,0x3b,&uStack_b8);
                                uStack_b8._0_1_ = 0xc;
                                if (_g_client != 0) {
                                  i2c_write(_g_client,0x4c,&uStack_b8);
                                  uStack_b8._0_1_ = 0;
                                  if (_g_client != 0) {
                                    i2c_write(_g_client,0x4d,&uStack_b8);
                                    uStack_b8._0_1_ = 0x82;
                                    if (_g_client != 0) {
                                      i2c_write(_g_client,0xff,&uStack_b8);
                                      uStack_b8._0_1_ = 0x40;
                                      if (_g_client != 0) {
                                        i2c_write(_g_client,0x6a,&uStack_b8);
                                        uStack_b8._0_1_ = 0x40;
                                        if (_g_client != 0) {
                                          i2c_write(_g_client,0x6b,&uStack_b8);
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
    uStack_b8._0_1_ = 0x82;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_b8);
    }
    iVar6 = 8;
  }
  else {
    uStack_b8._0_1_ = 0x81;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_b8);
    }
    iVar6 = 4;
  }
  uStack_b8._0_1_ = 0x85;
  uVar1 = (undefined1)((ulong)(iVar6 * (uVar4 & 0xffff)) / 0x9c4);
  if (_g_client == 0) {
LAB_ffffff80087a4724:
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
LAB_ffffff80087a4730:
    goto LAB_ffffff80087a4800;
  }
  i2c_write(_g_client,0xff,&uStack_b8);
  uStack_b8._0_1_ = 0x31;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xa9,&uStack_b8);
  uStack_b8._0_1_ = 0x17;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xaa,&uStack_b8);
  uStack_b8._0_1_ = 0xba;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xab,&uStack_b8);
  uStack_b8._0_1_ = 0xe1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xac,&uStack_b8);
  uStack_b8._0_1_ = 0x47;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xad,&uStack_b8);
  uStack_b8._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xae,&uStack_b8);
  uStack_b8._0_1_ = 0x11;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xae,&uStack_b8);
  uStack_b8._0_1_ = 0x85;
  if (_g_client == 0) goto LAB_ffffff80087a4724;
  i2c_write(_g_client,0xff,&uStack_b8);
  uStack_b8._0_1_ = 1;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xc0,&uStack_b8);
  uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0xb0,&uStack_b8);
  uStack_b8._0_1_ = 0xd0;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,0xff,&uStack_b8);
  uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,0,&uStack_b8);
  uStack_b8._0_1_ = 8;
  if (_g_client == 0) goto LAB_ffffff80087a4800;
  i2c_write(_g_client,2,&uStack_b8);
  uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a4730;
  i2c_write(_g_client,8,&uStack_b8);
  uStack_b8._0_1_ = 0x80;
  if (_g_client == 0) {
LAB_ffffff80087a4800:
    uStack_b8._0_1_ = uVar1;
  }
  else {
    i2c_write(_g_client,0xc,&uStack_b8);
    uStack_b8._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1c,&uStack_b8);
    uStack_b8._0_1_ = 0x70;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x24,&uStack_b8);
    uStack_b8._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x31,&uStack_b8);
    uStack_b8._0_1_ = 0x90;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x25,&uStack_b8);
    uStack_b8._0_1_ = 0x3a;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2a,&uStack_b8);
    uStack_b8._0_1_ = 0x4f;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x21,&uStack_b8);
    uStack_b8._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x22,&uStack_b8);
    uStack_b8._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,10,&uStack_b8);
    uStack_b8._0_1_ = 2;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x38,&uStack_b8);
    uStack_b8._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x39,&uStack_b8);
    uStack_b8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3a,&uStack_b8);
    uStack_b8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3b,&uStack_b8);
    uStack_b8._0_1_ = 4;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x3f,&uStack_b8);
    uStack_b8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x40,&uStack_b8);
    uStack_b8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x41,&uStack_b8);
    uStack_b8._0_1_ = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x42,&uStack_b8);
    uStack_b8._0_1_ = 10;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x1e,&uStack_b8);
    uStack_b8._0_1_ = 0xf0;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x23,&uStack_b8);
    uStack_b8._0_1_ = 0x80;
    if (_g_client == 0) goto LAB_ffffff80087a4800;
    i2c_write(_g_client,0x2b,&uStack_b8);
    uStack_b8._0_1_ = uVar1;
    if (_g_client != 0) {
      i2c_write(_g_client,0x26,&uStack_b8);
    }
  }
  LT8911EXB_MIPI_Video_Timing();
  uStack_b8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a4920:
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x7b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_b8);
    uStack_b8._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,3,&uStack_b8);
    uStack_b8._0_1_ = 0x87;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x31;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x19,&uStack_b8);
    uStack_b8._0_1_ = 0x1b;
    if (_g_client == 0) goto LAB_ffffff80087a4920;
    i2c_write(_g_client,0x1a,&uStack_b8);
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1b,&uStack_b8);
      uStack_b8 = uStack_b8 & 0xff00;
      if (_g_client != 0) {
        i2c_write(_g_client,0x1c,&uStack_b8);
        uStack_b8 = CONCAT11(uStack_b8._1_1_,0x82);
        if (_g_client != 0) {
          i2c_write(_g_client,0xff,&uStack_b8);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_b8 = uStack_b8 & 0xff00, _g_client != 0)) {
    i2c_write(_g_client,9,&uStack_b8);
  }
  uStack_b8._0_1_ = 0x42;
  bVar2 = uStack_b8._1_1_;
  if (_g_client == 0) {
LAB_ffffff80087a4adc:
    uStack_b8._1_1_ = bVar2;
  }
  else {
    i2c_write(_g_client,2,&uStack_b8);
    bVar2 = uStack_b8._1_1_;
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_b8);
    uStack_b8._0_1_ = 1;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,3,&uStack_b8);
    uStack_b8._0_1_ = 0x1b;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,10,&uStack_b8);
    uStack_b8._0_1_ = 0x2a;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,4,&uStack_b8);
    uStack_b8._0_1_ = 0x87;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x10;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xc,&uStack_b8);
    uStack_b8._0_1_ = 0x81;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0xfc;
    bVar2 = uStack_b8._1_1_;
    if (_g_client == 0) goto LAB_ffffff80087a4adc;
    i2c_write(_g_client,9,&uStack_b8);
    uStack_b8._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_b8);
      uStack_b8._0_1_ = 0x87;
      if (_g_client != 0) {
        i2c_write(_g_client,0xff,&uStack_b8);
        uStack_b8._0_1_ = 0x11;
        if (_g_client != 0) {
          i2c_write(_g_client,0xc,&uStack_b8);
        }
      }
    }
  }
  if ((iVar3 != 0xc) && (uStack_b8._0_1_ = 0x87, _g_client != 0)) {
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x83;
    if (_g_client != 0) {
      i2c_write(_g_client,0x13,&uStack_b8);
      uStack_b8._0_1_ = 0x41;
      if (_g_client != 0) {
        i2c_write(_g_client,0x14,&uStack_b8);
        uStack_b8._0_1_ = 10;
        if (_g_client != 0) {
          i2c_write(_g_client,0x16,&uStack_b8);
          uStack_b8._0_1_ = 10;
          if (_g_client != 0) {
            i2c_write(_g_client,0x18,&uStack_b8);
            uStack_b8._0_1_ = 0x33;
            if (_g_client != 0) {
              i2c_write(_g_client,0x19,&uStack_b8);
            }
          }
        }
      }
    }
  }
  uStack_b8 = CONCAT11(uStack_b8._1_1_,0x87);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_b8);
  }
  uVar14 = 0;
  uVar7 = 5;
  uVar11 = 9;
  do {
    msleep(5);
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_b8 = *(short *)(_g_client + 2);
      auStack_bc[0] = 0x37;
      uStack_b6 = 0x10000;
      puStack_b0 = auStack_bc;
      uStack_a6 = 0x10001;
      sStack_a8 = uStack_b8;
      puStack_a0 = abStack_c0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_c0[0];
      }
      if ((0 < (int)uVar4) && ((uVar4 >> 1 & 1) != 0)) {
        printk(0xffffff800999f5ee);
        uStack_b8._0_1_ = 0x87;
        if (_g_client != 0) {
          uVar11 = 0xffffff800a2b0000;
          i2c_write(_g_client,0xff,&uStack_b8);
          uVar7 = 0x36;
          uStack_b8._0_1_ = 0x36;
          if (_g_client != 0) {
            i2c_write(_g_client,0x1a,&uStack_b8);
            uStack_b8._0_1_ = 0x82;
            if (_g_client != 0) {
              i2c_write(_g_client,0xff,&uStack_b8);
              uStack_b8._0_1_ = 0x36;
              if (_g_client != 0) {
                i2c_write(_g_client,10,&uStack_b8);
                uStack_b8 = CONCAT11(uStack_b8._1_1_,0x3a);
                if (_g_client != 0) {
                  i2c_write(_g_client,4,&uStack_b8);
                }
                break;
              }
            }
          }
        }
        uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
        break;
      }
    }
    printk(0xffffff800999f607);
    uStack_b8._0_1_ = 0x81;
    if (_g_client == 0) {
LAB_ffffff80087a4d34:
      uStack_b8 = CONCAT11(uStack_b8._1_1_,0x11);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_b8);
      uStack_b8._0_1_ = 0xfc;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_b8);
      uStack_b8._0_1_ = 0xfd;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,9,&uStack_b8);
      uStack_b8._0_1_ = 0x87;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xff,&uStack_b8);
      uStack_b8._0_1_ = 0x10;
      if (_g_client == 0) goto LAB_ffffff80087a4d34;
      i2c_write(_g_client,0xc,&uStack_b8);
      uStack_b8 = CONCAT11(uStack_b8._1_1_,0x11);
      if (_g_client != 0) {
        i2c_write(_g_client,0xc,&uStack_b8);
      }
    }
    uVar4 = (int)uVar14 + 1;
    uVar14 = (ulong)uVar4;
  } while ((uVar4 & 0xff) != 5);
  uStack_b8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5034:
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
LAB_ffffff80087a5038:
    goto LAB_ffffff80087a50a8;
  }
  uVar7 = 0xff;
  i2c_write(_g_client,0xff,&uStack_b8);
  uStack_b8._0_1_ = 0xfe;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,7,&uStack_b8);
  uStack_b8._0_1_ = 0xff;
  if (_g_client == 0) goto LAB_ffffff80087a5034;
  i2c_write(_g_client,7,&uStack_b8);
  uStack_b8._0_1_ = 0xfc;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,10,&uStack_b8);
  uStack_b8._0_1_ = 0xfe;
  if (_g_client == 0) goto LAB_ffffff80087a5034;
  i2c_write(_g_client,10,&uStack_b8);
  uVar7 = 0x82;
  uStack_b8._0_1_ = 0x82;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,0xff,&uStack_b8);
  uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a5038;
  i2c_write(_g_client,0x11,&uStack_b8);
  uStack_b8._0_1_ = 0x10;
  if (_g_client == 0) {
LAB_ffffff80087a50a8:
    uStack_b8 = CONCAT11(uStack_b8._1_1_,0x80);
  }
  else {
    i2c_write(_g_client,0x13,&uStack_b8);
    uStack_b8._0_1_ = 0xc;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_b8);
    uStack_b8._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_b8);
    uStack_b8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x13,&uStack_b8);
    uStack_b8._0_1_ = 0x82;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x35;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xe,&uStack_b8);
    uStack_b8._0_1_ = 0xa8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_b8);
    uVar7 = 0x10;
    uStack_b8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x27,&uStack_b8);
    uStack_b8._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x17,&uStack_b8);
    uStack_b8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x18,&uStack_b8);
    uStack_b8._0_1_ = 0xa0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0,&uStack_b8);
    uStack_b8 = CONCAT11(uStack_b8._1_1_,0x80);
    if (_g_client != 0) {
      i2c_write(_g_client,1,&uStack_b8);
    }
  }
  if (___stack_chk_guard == lStack_98) {
    return;
  }
  __stack_chk_fail();
  pcStack_e8 = LT8911EXB_video_check;
  uStack_e0 = 0xffffff800a0d6000;
  uStack_d8 = 0xffffff800999f607;
  lStack_f8 = ___stack_chk_guard;
  uStack_118._0_1_ = 0x85;
  ppcStack_f0 = &pcStack_90;
  uStack_d0 = uVar11;
  uStack_c8 = uVar7;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_118);
    uStack_118._0_1_ = 0;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1d,&uStack_118);
      uStack_118._0_1_ = 0xf7;
      if (_g_client != 0) {
        i2c_write(_g_client,0x40,&uStack_118);
        uStack_118._0_1_ = 0x30;
        if (_g_client != 0) {
          i2c_write(_g_client,0x41,&uStack_118);
        }
      }
    }
  }
  if (ScrambleMode == '\0') {
    uStack_118._0_1_ = 2;
  }
  else {
    uStack_118._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_118);
  }
  uStack_118._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5248:
    uStack_118 = CONCAT11(uStack_118._1_1_,0x85);
  }
  else {
    i2c_write(_g_client,0xff,&uStack_118);
    uStack_118._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_118);
    uStack_118._0_1_ = 0xfd;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_118);
    uStack_118 = CONCAT11(uStack_118._1_1_,0x85);
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_118);
    }
  }
  msleep(200);
  if ((_g_client == 0) || (_lt8911exb_active == 0)) {
LAB_ffffff80087a5338:
    printk(0xffffff800999f644);
    if (_g_client != 0) goto LAB_ffffff80087a534c;
LAB_ffffff80087a5538:
    uVar4 = 0;
    uVar8 = _g_client;
  }
  else {
    uStack_118 = *(undefined2 *)(_g_client + 2);
    auStack_11c[0] = 0x50;
    puStack_110 = auStack_11c;
    uStack_116 = 0x10000;
    uStack_106 = 0x10001;
    uStack_108 = uStack_118;
    puStack_100 = abStack_120;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_120[0];
    }
    if (((int)uVar4 < 1) || ((uVar4 & 0xff) != 3)) goto LAB_ffffff80087a5338;
    if (_g_client == 0) {
      uVar4 = 0;
LAB_ffffff80087a548c:
      uVar5 = 0;
      uVar4 = (uVar4 & 0xff) << 0x10;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(_g_client + 2);
        auStack_11c[0] = 0x4d;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_120[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      if (_g_client == 0) goto LAB_ffffff80087a548c;
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(_g_client + 2);
        auStack_11c[0] = 0x4e;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_120[0];
        }
      }
      uVar4 = (uVar4 & 0xff) << 0x10 | (uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar5 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar5 = 0xffffffff;
        }
        else {
          uStack_118 = *(undefined2 *)(_g_client + 2);
          auStack_11c[0] = 0x4f;
          puStack_110 = auStack_11c;
          uStack_116 = 0x10000;
          uStack_106 = 0x10001;
          uStack_108 = uStack_118;
          puStack_100 = abStack_120;
          uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
          if (-1 < (int)uVar5) {
            uVar5 = (uint)abStack_120[0];
          }
        }
        uVar5 = uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU);
      }
    }
    printk(0xffffff800999f622);
    printk(0xffffff800999f5cc,uVar4 | uVar5);
    if (_g_client == 0) goto LAB_ffffff80087a5538;
LAB_ffffff80087a534c:
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_118 = *(undefined2 *)(_g_client + 2);
      auStack_11c[0] = 0x76;
      puStack_110 = auStack_11c;
      uStack_116 = 0x10000;
      uStack_106 = 0x10001;
      uStack_108 = uStack_118;
      puStack_100 = abStack_120;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_120[0];
      }
    }
    uVar4 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar8 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(_g_client + 2);
        auStack_11c[0] = 0x77;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_120[0];
        }
      }
      uVar8 = (ulong)(uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU));
    }
  }
  printk(0xffffff800999f667);
  printk(0xffffff800999f5cc,(uint)uVar8 | uVar4);
  uStack_118 = CONCAT11(uStack_118._1_1_,0xd0);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_118);
    if (_g_client == 0) {
      uVar5 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(_g_client + 2);
        auStack_11c[0] = 0x82;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_120[0];
        }
      }
      uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_118 = *(undefined2 *)(_g_client + 2);
          auStack_11c[0] = 0x83;
          puStack_110 = auStack_11c;
          uStack_116 = 0x10000;
          uStack_106 = 0x10001;
          uStack_108 = uStack_118;
          puStack_100 = abStack_120;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_120[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  printk(0xffffff800999f683);
  printk(0xffffff800999f5cc,(ulong)(uVar4 | uVar5) / 3);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_118 = *(undefined2 *)(_g_client + 2);
      auStack_11c[0] = 0x85;
      uStack_116 = 0x10000;
      puStack_110 = auStack_11c;
      uStack_106 = 0x10001;
      uStack_108 = uStack_118;
      puStack_100 = abStack_120;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_120[0];
      }
    }
    uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(_g_client + 2);
        auStack_11c[0] = 0x86;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_120[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
    }
  }
  uVar8 = (ulong)(uVar4 | uVar5);
  printk(0xffffff800999f6ab);
  printk(0xffffff800999f5cc,uVar8);
  if (___stack_chk_guard == lStack_f8) {
    return;
  }
  auVar15 = __stack_chk_fail();
  uStack_148 = 0xffffff80087a57b4;
  uStack_140 = 0x85;
  uStack_130 = 0xffffff800a2b0000;
  uVar7 = 0xffffff800a2b0000;
  uVar9 = auVar15._8_8_ & 0xffffffff;
  uVar12 = auVar15._0_8_ & 0xffffffff;
  lStack_158 = ___stack_chk_guard;
  uStack_178._0_1_ = 0xa6;
  pppcStack_150 = &ppcStack_f0;
  uStack_128 = uVar8;
  if (_g_client == 0) {
    uVar8 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_178);
    uVar8 = _g_client;
  }
  uStack_178._0_1_ = auVar15[2] & 0xf | 0x80;
  uVar10 = 0;
  if (uVar8 != 0) {
    i2c_write(uVar8,0x2b,&uStack_178);
    uVar10 = _g_client;
  }
  uStack_178._0_1_ = auVar15[1];
  if (uVar10 == 0) {
LAB_ffffff80087a58b8:
    uStack_178 = (ushort)uStack_178._1_1_ << 8;
  }
  else {
    i2c_write(uVar10,0x2b,&uStack_178);
    uStack_178._0_1_ = (byte)uVar12;
    if (_g_client == 0) goto LAB_ffffff80087a58b8;
    i2c_write(_g_client,0x2b,&uStack_178);
    uStack_178._0_1_ = 0;
    if ((_g_client == 0) || (i2c_write(_g_client,0x2b,&uStack_178), _g_client == 0))
    goto LAB_ffffff80087a58b8;
    uStack_178._0_1_ = (char)uVar9;
    i2c_write(_g_client,0x2b,&uStack_178);
    uStack_178 = (ushort)uStack_178._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_178);
    }
  }
  msleep(0x14);
  if ((_g_client != 0) && (_lt8911exb_active != 0)) {
    uStack_178 = *(short *)(_g_client + 2);
    auStack_17c[0] = 0x25;
    puStack_170 = auStack_17c;
    uStack_176 = 0x10000;
    uStack_166 = 0x10001;
    sStack_168 = uStack_178;
    puStack_160 = auStack_180;
    i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_178,2);
  }
  if (___stack_chk_guard == lStack_158) {
    return;
  }
  uVar8 = __stack_chk_fail();
  pcStack_1a8 = DpcdRead;
  uStack_1a0 = 0xffffff800a2b0000;
  uVar10 = uVar8 & 0xffffffff;
  lStack_1b8 = ___stack_chk_guard;
  uStack_1d8._0_1_ = 0xac;
  ppppcStack_1b0 = &pppcStack_150;
  uStack_190 = uVar12;
  uStack_188 = uVar9;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    uVar9 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_1d8);
    uStack_1d8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_1d8);
    uVar7 = 0xa6;
    uStack_1d8._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_1d8);
    uStack_1d8._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_1d8);
    uStack_1d8._0_1_ = 0xa6;
    uVar9 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_1d8);
      uVar9 = _g_client;
    }
  }
  uStack_1d8._0_1_ = (byte)(uVar8 >> 0x10) & 0xf | 0x90;
  uVar12 = 0;
  if (uVar9 != 0) {
    i2c_write(uVar9,0x2b,&uStack_1d8);
    uVar12 = _g_client;
  }
  uStack_1d8._0_1_ = (byte)(uVar8 >> 8);
  if (uVar12 == 0) {
LAB_ffffff80087a5aa8:
    uStack_1d8 = (ushort)uStack_1d8._1_1_ << 8;
  }
  else {
    i2c_write(uVar12,0x2b,&uStack_1d8);
    uStack_1d8._0_1_ = (byte)uVar10;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_1d8);
    uStack_1d8._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_1d8);
    uStack_1d8 = (ushort)uStack_1d8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_1d8);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_1d8 = uStack_1d8 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  uVar10 = 0xffffff800a0d6000;
  if (_lt8911exb_active == 0) {
    uVar4 = 0xffffffff;
  }
  else {
    uStack_1d8 = *(ushort *)(_g_client + 2);
    auStack_1dc[0] = 0x25;
    puStack_1d0 = auStack_1dc;
    uStack_1d6 = 0x10000;
    uStack_1c6 = 0x10001;
    uStack_1c8 = uStack_1d8;
    puStack_1c0 = abStack_1e0;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1d8,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_1e0[0];
    }
  }
  if (((int)uVar4 < 1) || ((uVar4 & 0xf) != 0xc)) {
    uStack_1d8 = CONCAT11(uStack_1d8._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      uVar10 = 0xff;
      i2c_write(_g_client,0xff,&uStack_1d8);
      uStack_1d8 = CONCAT11(uStack_1d8._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_1d8);
      uStack_1d8._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_1d8);
        uStack_1d8._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_1d8);
          uStack_1d8 = CONCAT11(uStack_1d8._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_1d8);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_1d8 = CONCAT11(uStack_1d8._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar4 = 0;
  }
  else {
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_1d8 = *(ushort *)(_g_client + 2);
        auStack_1dc[0] = 0x39;
        puStack_1d0 = auStack_1dc;
        uStack_1d6 = 0x10000;
        uStack_1c6 = 0x10001;
        uStack_1c8 = uStack_1d8;
        puStack_1c0 = abStack_1e0;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1d8,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_1e0[0];
        }
      }
      uVar4 = 0;
      if ((0 < (int)uVar5) && ((uVar5 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_1d8 = *(ushort *)(_g_client + 2);
            auStack_1dc[0] = 0x2b;
            puStack_1d0 = auStack_1dc;
            uStack_1d6 = 0x10000;
            uStack_1c6 = 0x10001;
            uStack_1c8 = uStack_1d8;
            puStack_1c0 = abStack_1e0;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1d8,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar4 = 0;
            }
            else {
              uStack_1d8 = *(ushort *)(_g_client + 2);
              auStack_1dc[0] = 0x2b;
              puStack_1d0 = auStack_1dc;
              uStack_1d6 = 0x10000;
              uStack_1c6 = 0x10001;
              uStack_1c8 = uStack_1d8;
              puStack_1c0 = abStack_1e0;
              uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1d8,2);
              if (-1 < (int)uVar4) {
                uVar4 = (uint)abStack_1e0[0];
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == lStack_1b8) {
    return;
  }
  __stack_chk_fail(uVar4);
  pcStack_208 = LT8911EX_link_train;
  uStack_200 = 0xffffff800a0d6000;
  uStack_1f0 = 0xffffff800a2b0000;
  lStack_218 = ___stack_chk_guard;
  auStack_21c[0] = 0x85;
  pppplStack_210 = (long ****)&ppppcStack_1b0;
  uStack_1f8 = uVar7;
  uStack_1e8 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_21c);
  }
  if (ScrambleMode == '\0') {
    auStack_21c[0] = 2;
  }
  else {
    auStack_21c[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_21c);
  }
  auStack_21c[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_21c[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_21c);
    auStack_21c[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_21c);
    auStack_21c[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_21c);
    auStack_21c[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_21c);
    auStack_21c[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 0xff;
    i2c_write(_g_client,0xff,auStack_21c);
    auStack_21c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_21c);
    auStack_21c[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_21c);
    auStack_21c[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_21c);
    auStack_21c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 10;
    i2c_write(_g_client,10,auStack_21c);
    auStack_21c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_21c);
    auStack_21c[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_21c);
    auStack_21c[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_21c);
    auStack_21c[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_21c);
    auStack_21c[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_21c);
    auStack_21c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_21c);
    auStack_21c[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_21c);
    }
  }
  if (___stack_chk_guard == lStack_218) {
    return;
  }
  __stack_chk_fail();
  pcStack_278 = LT8911EX_link_train_result;
  uStack_270 = 0x11;
  uStack_268 = 0x10;
  uStack_260 = 0xfd;
  uStack_250 = 0xffffff800a2b0000;
  uStack_248 = 0xffffff800a2b0000;
  uStack_240 = 0xac;
  uStack_238 = 0xffffff800a2b0000;
  uStack_230 = 0x85;
  lStack_288 = ___stack_chk_guard;
  uStack_2a8 = CONCAT11(uStack_2a8._1_1_,0xac);
  pppppuStack_280 = &pppplStack_210;
  uStack_258 = uVar14;
  uStack_228 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_2a8);
  }
  cVar13 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_2a8 = *(undefined2 *)(_g_client + 2);
      auStack_2ac[0] = 0x82;
      uStack_2a6 = 0x10000;
      uStack_296 = 0x10001;
      puStack_2a0 = auStack_2ac;
      uStack_298 = uStack_2a8;
      puStack_290 = abStack_2b0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2a8,2);
      if ((int)uVar4 < 0) {
        if (0 < (int)uVar4) goto LAB_ffffff80087a6130;
      }
      else {
        uVar4 = (uint)abStack_2b0[0];
        if (abStack_2b0[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar4 >> 5 & 1) != 0) {
            uVar7 = 0xffffff800999f6c5;
            if ((uVar4 & 0x1f) != 0x1e) {
              uVar7 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar7);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_2a8 = *(undefined2 *)(_g_client + 2);
                auStack_2ac[0] = 0x83;
                puStack_2a0 = auStack_2ac;
                uStack_2a6 = 0x10000;
                uStack_296 = 0x10001;
                uStack_298 = uStack_2a8;
                puStack_290 = abStack_2b0;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2a8,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_2b0[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar4);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_2a8 = *(undefined2 *)(_g_client + 2);
                auStack_2ac[0] = 0x84;
                puStack_2a0 = auStack_2ac;
                uStack_2a6 = 0x10000;
                uStack_296 = 0x10001;
                uStack_298 = uStack_2a8;
                puStack_290 = abStack_2b0;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2a8,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_2b0[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar4);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar13 = cVar13 + '\x01';
  } while (cVar13 != '\n');
  if (___stack_chk_guard == lStack_288) {
    return;
  }
  __stack_chk_fail();
  uStack_2d8 = 0xffffff80087a629c;
  uStack_2d0 = 0xffffff800a0d6000;
  uStack_2c8 = 0xffffff800a2b0000;
  uStack_2c0 = 0xffffff800999f727;
  uStack_2b8 = 100;
  lStack_2e8 = ___stack_chk_guard;
  uStack_308._0_1_ = 0x85;
  pppppuStack_2e0 = &pppppuStack_280;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_308);
  }
  if (ScrambleMode == '\0') {
    uStack_308._0_1_ = 2;
  }
  else {
    uStack_308._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_308);
  }
  uStack_308._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_308._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_308);
    uStack_308._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_308);
    uStack_308._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_308);
    }
  }
  msleep(0x32);
  uStack_308 = CONCAT11(uStack_308._1_1_,0x85);
  if (_g_client == 0) {
    uVar14 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_308);
    if (_g_client == 0) {
      uVar14 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_308 = *(short *)(_g_client + 2);
        auStack_30c[0] = 0x76;
        puStack_300 = auStack_30c;
        uStack_306 = 0x10000;
        uStack_2f6 = 0x10001;
        sStack_2f8 = uStack_308;
        puStack_2f0 = abStack_310;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_308,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_310[0];
        }
      }
      uVar14 = (ulong)((uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_308 = *(short *)(_g_client + 2);
          auStack_30c[0] = 0x77;
          puStack_300 = auStack_30c;
          uStack_306 = 0x10000;
          uStack_2f6 = 0x10001;
          sStack_2f8 = uStack_308;
          puStack_2f0 = abStack_310;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_308,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_310[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar4 = uVar4 | (uint)uVar14;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar4) &&
     ((int)uVar4 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar14 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_308._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_308 = CONCAT11(uStack_308._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_308);
        uStack_308._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_308);
        uStack_308._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_308);
        uStack_308._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_308);
        uStack_308 = CONCAT11(uStack_308._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_308);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_308._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_308 = (ushort)uStack_308._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_308);
      uStack_308 = CONCAT11(uStack_308._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_308);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_308 = CONCAT11(uStack_308._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_308), _g_client == 0)) {
    uVar8 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_308 = *(short *)(_g_client + 2);
      auStack_30c[0] = 0x87;
      puStack_300 = auStack_30c;
      uStack_306 = 0x10000;
      uStack_2f6 = 0x10001;
      sStack_2f8 = uStack_308;
      puStack_2f0 = abStack_310;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_308,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_310[0];
      }
    }
    uVar8 = (ulong)(uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar8);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar8 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_2e8) {
    return;
  }
  __stack_chk_fail();
  pcStack_338 = LT8911EX_TxSwingPreSet;
  uStack_330 = 0xffffff800a0d6000;
  uStack_320 = 0xffffff800999f762;
  lStack_348 = ___stack_chk_guard;
  auStack_34c[0] = 0x82;
  pppppuStack_340 = &pppppuStack_2e0;
  uStack_328 = uVar14;
  uStack_318 = uVar8;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_34c);
  }
  uVar14 = (ulong)Level;
  auStack_34c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_34c);
    uVar14 = (ulong)Level;
  }
  auStack_34c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_34c);
    auStack_34c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_34c);
      auStack_34c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_34c);
      }
    }
  }
  uVar14 = (ulong)Level;
  auStack_34c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_34c);
    uVar14 = (ulong)Level;
  }
  auStack_34c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_34c);
    auStack_34c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_34c);
      auStack_34c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_34c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_34c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_348) {
    return;
  }
  __stack_chk_fail();
  pcStack_368 = PCR_Status;
  uStack_360 = 0xffffff800a0d6000;
  uStack_358 = 0xffffff800a2b0000;
  lStack_378 = ___stack_chk_guard;
  uStack_398 = CONCAT11(uStack_398._1_1_,0xd0);
  pppppuStack_370 = &pppppuStack_340;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_398), _g_client == 0)) {
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_398 = *(undefined2 *)(_g_client + 2);
      auStack_39c[0] = 0x87;
      puStack_390 = auStack_39c;
      uStack_396 = 0x10000;
      uStack_386 = 0x10001;
      uStack_388 = uStack_398;
      puStack_380 = abStack_3a0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_398,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_3a0[0];
      }
    }
    uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar4);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar4 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_378) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar7 = gpio_to_desc();
    gpiod_set_raw_value(uVar7,0);
    msleep(100);
    uVar7 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar7,1);
    msleep(100);
  }
  return;
}


//==== LT8911EXB_init @ ffffff80087a3f40 body=[[ffffff80087a3f40, ffffff80087a3f40]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_init(void)

{
  undefined1 uVar1;
  byte bVar2;
  int iVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  undefined8 uVar7;
  ulong uVar8;
  ulong uVar9;
  ulong uVar10;
  undefined8 uVar11;
  ulong uVar12;
  char cVar13;
  ulong uVar14;
  undefined1 auVar15 [16];
  byte abStack_370 [4];
  undefined1 auStack_36c [4];
  undefined2 uStack_368;
  undefined4 uStack_366;
  undefined1 *puStack_360;
  undefined2 uStack_358;
  undefined4 uStack_356;
  undefined1 *puStack_350;
  long lStack_348;
  undefined8 *****pppppuStack_340;
  code *pcStack_338;
  undefined8 uStack_330;
  undefined8 uStack_328;
  undefined1 auStack_31c [4];
  long lStack_318;
  undefined8 *****pppppuStack_310;
  code *pcStack_308;
  undefined8 uStack_300;
  ulong uStack_2f8;
  undefined8 uStack_2f0;
  ulong uStack_2e8;
  byte abStack_2e0 [4];
  undefined1 auStack_2dc [4];
  undefined2 uStack_2d8;
  undefined4 uStack_2d6;
  undefined1 *puStack_2d0;
  short sStack_2c8;
  undefined4 uStack_2c6;
  undefined1 *puStack_2c0;
  long lStack_2b8;
  undefined8 *****pppppuStack_2b0;
  undefined8 uStack_2a8;
  undefined8 uStack_2a0;
  undefined8 uStack_298;
  undefined8 uStack_290;
  undefined8 uStack_288;
  byte abStack_280 [4];
  undefined1 auStack_27c [4];
  undefined2 uStack_278;
  undefined4 uStack_276;
  undefined1 *puStack_270;
  undefined2 uStack_268;
  undefined4 uStack_266;
  undefined1 *puStack_260;
  long lStack_258;
  long ****pppplStack_250;
  code *pcStack_248;
  undefined8 uStack_240;
  undefined8 uStack_238;
  undefined8 uStack_230;
  ulong uStack_228;
  undefined8 uStack_220;
  undefined8 uStack_218;
  undefined8 uStack_210;
  undefined8 uStack_208;
  undefined8 uStack_200;
  ulong uStack_1f8;
  undefined1 auStack_1ec [4];
  long lStack_1e8;
  undefined1 ****ppppuStack_1e0;
  code *pcStack_1d8;
  undefined8 uStack_1d0;
  undefined8 uStack_1c8;
  undefined8 uStack_1c0;
  ulong uStack_1b8;
  byte abStack_1b0 [4];
  undefined1 auStack_1ac [4];
  undefined2 uStack_1a8;
  undefined4 uStack_1a6;
  undefined1 *puStack_1a0;
  ushort uStack_198;
  undefined4 uStack_196;
  undefined1 *puStack_190;
  long lStack_188;
  undefined1 ***pppuStack_180;
  code *pcStack_178;
  undefined8 uStack_170;
  ulong uStack_160;
  ulong uStack_158;
  undefined1 auStack_150 [4];
  undefined1 auStack_14c [4];
  undefined2 uStack_148;
  undefined4 uStack_146;
  undefined1 *puStack_140;
  short sStack_138;
  undefined4 uStack_136;
  undefined1 *puStack_130;
  long lStack_128;
  undefined1 **ppuStack_120;
  undefined8 uStack_118;
  undefined8 uStack_110;
  undefined8 uStack_100;
  ulong uStack_f8;
  byte abStack_f0 [4];
  undefined1 auStack_ec [4];
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  undefined2 uStack_d8;
  undefined4 uStack_d6;
  undefined1 *puStack_d0;
  long lStack_c8;
  undefined1 *puStack_c0;
  code *pcStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  short sStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  undefined8 uStack_68;
  
  uStack_68 = ___stack_chk_guard;
  iVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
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
    iVar6 = 8;
  }
  else {
    uStack_88._0_1_ = 0x81;
    if (_g_client != 0) {
      i2c_write(_g_client,0x6e,&uStack_88);
    }
    iVar6 = 4;
  }
  uStack_88._0_1_ = 0x85;
  uVar1 = (undefined1)((ulong)(iVar6 * (uVar4 & 0xffff)) / 0x9c4);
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
  uVar14 = 0;
  uVar7 = 5;
  uVar11 = 9;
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
        printk(0xffffff800999f5ee);
        uStack_88._0_1_ = 0x87;
        if (_g_client != 0) {
          uVar11 = 0xffffff800a2b0000;
          i2c_write(_g_client,0xff,&uStack_88);
          uVar7 = 0x36;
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
    printk(0xffffff800999f607);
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
    uVar4 = (int)uVar14 + 1;
    uVar14 = (ulong)uVar4;
  } while ((uVar4 & 0xff) != 5);
  uStack_88._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5034:
    uStack_88 = (ushort)uStack_88._1_1_ << 8;
LAB_ffffff80087a5038:
    goto LAB_ffffff80087a50a8;
  }
  uVar7 = 0xff;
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
  uVar7 = 0x82;
  uStack_88._0_1_ = 0x82;
  if (_g_client == 0) goto LAB_ffffff80087a50a8;
  i2c_write(_g_client,0xff,&uStack_88);
  uStack_88 = (ushort)uStack_88._1_1_ << 8;
  if (_g_client == 0) goto LAB_ffffff80087a5038;
  i2c_write(_g_client,0x11,&uStack_88);
  uStack_88._0_1_ = 0x10;
  if (_g_client == 0) {
LAB_ffffff80087a50a8:
    uStack_88 = CONCAT11(uStack_88._1_1_,0x80);
  }
  else {
    i2c_write(_g_client,0x13,&uStack_88);
    uStack_88._0_1_ = 0xc;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_88);
    uStack_88._0_1_ = 8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x14,&uStack_88);
    uStack_88._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x13,&uStack_88);
    uStack_88._0_1_ = 0x82;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0x35;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xe,&uStack_88);
    uStack_88._0_1_ = 0xa8;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_88);
    uVar7 = 0x10;
    uStack_88._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x27,&uStack_88);
    uStack_88._0_1_ = 0x10;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x17,&uStack_88);
    uStack_88._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0x18,&uStack_88);
    uStack_88._0_1_ = 0xa0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0xff,&uStack_88);
    uStack_88._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a50a8;
    i2c_write(_g_client,0,&uStack_88);
    uStack_88 = CONCAT11(uStack_88._1_1_,0x80);
    if (_g_client != 0) {
      i2c_write(_g_client,1,&uStack_88);
    }
  }
  if (___stack_chk_guard == uStack_68) {
    return;
  }
  __stack_chk_fail();
  pcStack_b8 = LT8911EXB_video_check;
  uStack_b0 = 0xffffff800a0d6000;
  uStack_a8 = 0xffffff800999f607;
  lStack_c8 = ___stack_chk_guard;
  uStack_e8._0_1_ = 0x85;
  puStack_c0 = auStack_8c + 0x2c;
  uStack_a0 = uVar11;
  uStack_98 = uVar7;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1d,&uStack_e8);
      uStack_e8._0_1_ = 0xf7;
      if (_g_client != 0) {
        i2c_write(_g_client,0x40,&uStack_e8);
        uStack_e8._0_1_ = 0x30;
        if (_g_client != 0) {
          i2c_write(_g_client,0x41,&uStack_e8);
        }
      }
    }
  }
  if (ScrambleMode == '\0') {
    uStack_e8._0_1_ = 2;
  }
  else {
    uStack_e8._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_e8);
  }
  uStack_e8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5248:
    uStack_e8 = CONCAT11(uStack_e8._1_1_,0x85);
  }
  else {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_e8);
    uStack_e8._0_1_ = 0xfd;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_e8);
    uStack_e8 = CONCAT11(uStack_e8._1_1_,0x85);
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_e8);
    }
  }
  msleep(200);
  if ((_g_client == 0) || (_lt8911exb_active == 0)) {
LAB_ffffff80087a5338:
    printk(0xffffff800999f644);
    if (_g_client != 0) goto LAB_ffffff80087a534c;
LAB_ffffff80087a5538:
    uVar4 = 0;
    uVar8 = _g_client;
  }
  else {
    uStack_e8 = *(undefined2 *)(_g_client + 2);
    auStack_ec[0] = 0x50;
    puStack_e0 = auStack_ec;
    uStack_e6 = 0x10000;
    uStack_d6 = 0x10001;
    uStack_d8 = uStack_e8;
    puStack_d0 = abStack_f0;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_f0[0];
    }
    if (((int)uVar4 < 1) || ((uVar4 & 0xff) != 3)) goto LAB_ffffff80087a5338;
    if (_g_client == 0) {
      uVar4 = 0;
LAB_ffffff80087a548c:
      uVar5 = 0;
      uVar4 = (uVar4 & 0xff) << 0x10;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_e8 = *(undefined2 *)(_g_client + 2);
        auStack_ec[0] = 0x4d;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        uStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_f0[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      if (_g_client == 0) goto LAB_ffffff80087a548c;
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_e8 = *(undefined2 *)(_g_client + 2);
        auStack_ec[0] = 0x4e;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        uStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_f0[0];
        }
      }
      uVar4 = (uVar4 & 0xff) << 0x10 | (uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar5 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar5 = 0xffffffff;
        }
        else {
          uStack_e8 = *(undefined2 *)(_g_client + 2);
          auStack_ec[0] = 0x4f;
          puStack_e0 = auStack_ec;
          uStack_e6 = 0x10000;
          uStack_d6 = 0x10001;
          uStack_d8 = uStack_e8;
          puStack_d0 = abStack_f0;
          uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
          if (-1 < (int)uVar5) {
            uVar5 = (uint)abStack_f0[0];
          }
        }
        uVar5 = uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU);
      }
    }
    printk(0xffffff800999f622);
    printk(0xffffff800999f5cc,uVar4 | uVar5);
    if (_g_client == 0) goto LAB_ffffff80087a5538;
LAB_ffffff80087a534c:
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_e8 = *(undefined2 *)(_g_client + 2);
      auStack_ec[0] = 0x76;
      puStack_e0 = auStack_ec;
      uStack_e6 = 0x10000;
      uStack_d6 = 0x10001;
      uStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_f0[0];
      }
    }
    uVar4 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar8 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_e8 = *(undefined2 *)(_g_client + 2);
        auStack_ec[0] = 0x77;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        uStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_f0[0];
        }
      }
      uVar8 = (ulong)(uVar5 & ((int)uVar5 >> 0x1f ^ 0xffffffffU));
    }
  }
  printk(0xffffff800999f667);
  printk(0xffffff800999f5cc,(uint)uVar8 | uVar4);
  uStack_e8 = CONCAT11(uStack_e8._1_1_,0xd0);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_e8);
    if (_g_client == 0) {
      uVar5 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_e8 = *(undefined2 *)(_g_client + 2);
        auStack_ec[0] = 0x82;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        uStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_f0[0];
        }
      }
      uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_e8 = *(undefined2 *)(_g_client + 2);
          auStack_ec[0] = 0x83;
          puStack_e0 = auStack_ec;
          uStack_e6 = 0x10000;
          uStack_d6 = 0x10001;
          uStack_d8 = uStack_e8;
          puStack_d0 = abStack_f0;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_f0[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  printk(0xffffff800999f683);
  printk(0xffffff800999f5cc,(ulong)(uVar4 | uVar5) / 3);
  if (_g_client == 0) {
    uVar5 = 0;
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_e8 = *(undefined2 *)(_g_client + 2);
      auStack_ec[0] = 0x85;
      uStack_e6 = 0x10000;
      puStack_e0 = auStack_ec;
      uStack_d6 = 0x10001;
      uStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_f0[0];
      }
    }
    uVar5 = (uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_e8 = *(undefined2 *)(_g_client + 2);
        auStack_ec[0] = 0x86;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        uStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_f0[0];
        }
      }
      uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
    }
  }
  uVar8 = (ulong)(uVar4 | uVar5);
  printk(0xffffff800999f6ab);
  printk(0xffffff800999f5cc,uVar8);
  if (___stack_chk_guard == lStack_c8) {
    return;
  }
  auVar15 = __stack_chk_fail();
  uStack_118 = 0xffffff80087a57b4;
  uStack_110 = 0x85;
  uStack_100 = 0xffffff800a2b0000;
  uVar7 = 0xffffff800a2b0000;
  uVar9 = auVar15._8_8_ & 0xffffffff;
  uVar12 = auVar15._0_8_ & 0xffffffff;
  lStack_128 = ___stack_chk_guard;
  uStack_148._0_1_ = 0xa6;
  ppuStack_120 = &puStack_c0;
  uStack_f8 = uVar8;
  if (_g_client == 0) {
    uVar8 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_148);
    uVar8 = _g_client;
  }
  uStack_148._0_1_ = auVar15[2] & 0xf | 0x80;
  uVar10 = 0;
  if (uVar8 != 0) {
    i2c_write(uVar8,0x2b,&uStack_148);
    uVar10 = _g_client;
  }
  uStack_148._0_1_ = auVar15[1];
  if (uVar10 == 0) {
LAB_ffffff80087a58b8:
    uStack_148 = (ushort)uStack_148._1_1_ << 8;
  }
  else {
    i2c_write(uVar10,0x2b,&uStack_148);
    uStack_148._0_1_ = (byte)uVar12;
    if (_g_client == 0) goto LAB_ffffff80087a58b8;
    i2c_write(_g_client,0x2b,&uStack_148);
    uStack_148._0_1_ = 0;
    if ((_g_client == 0) || (i2c_write(_g_client,0x2b,&uStack_148), _g_client == 0))
    goto LAB_ffffff80087a58b8;
    uStack_148._0_1_ = (char)uVar9;
    i2c_write(_g_client,0x2b,&uStack_148);
    uStack_148 = (ushort)uStack_148._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_148);
    }
  }
  msleep(0x14);
  if ((_g_client != 0) && (_lt8911exb_active != 0)) {
    uStack_148 = *(short *)(_g_client + 2);
    auStack_14c[0] = 0x25;
    puStack_140 = auStack_14c;
    uStack_146 = 0x10000;
    uStack_136 = 0x10001;
    sStack_138 = uStack_148;
    puStack_130 = auStack_150;
    i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_148,2);
  }
  if (___stack_chk_guard == lStack_128) {
    return;
  }
  uVar8 = __stack_chk_fail();
  pcStack_178 = DpcdRead;
  uStack_170 = 0xffffff800a2b0000;
  uVar10 = uVar8 & 0xffffffff;
  lStack_188 = ___stack_chk_guard;
  uStack_1a8._0_1_ = 0xac;
  pppuStack_180 = &ppuStack_120;
  uStack_160 = uVar12;
  uStack_158 = uVar9;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    uVar9 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_1a8);
    uStack_1a8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_1a8);
    uVar7 = 0xa6;
    uStack_1a8._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_1a8);
    uStack_1a8._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_1a8);
    uStack_1a8._0_1_ = 0xa6;
    uVar9 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_1a8);
      uVar9 = _g_client;
    }
  }
  uStack_1a8._0_1_ = (byte)(uVar8 >> 0x10) & 0xf | 0x90;
  uVar12 = 0;
  if (uVar9 != 0) {
    i2c_write(uVar9,0x2b,&uStack_1a8);
    uVar12 = _g_client;
  }
  uStack_1a8._0_1_ = (byte)(uVar8 >> 8);
  if (uVar12 == 0) {
LAB_ffffff80087a5aa8:
    uStack_1a8 = (ushort)uStack_1a8._1_1_ << 8;
  }
  else {
    i2c_write(uVar12,0x2b,&uStack_1a8);
    uStack_1a8._0_1_ = (byte)uVar10;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_1a8);
    uStack_1a8._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_1a8);
    uStack_1a8 = (ushort)uStack_1a8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_1a8);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_1a8 = uStack_1a8 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  uVar10 = 0xffffff800a0d6000;
  if (_lt8911exb_active == 0) {
    uVar4 = 0xffffffff;
  }
  else {
    uStack_1a8 = *(ushort *)(_g_client + 2);
    auStack_1ac[0] = 0x25;
    puStack_1a0 = auStack_1ac;
    uStack_1a6 = 0x10000;
    uStack_196 = 0x10001;
    uStack_198 = uStack_1a8;
    puStack_190 = abStack_1b0;
    uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1a8,2);
    if (-1 < (int)uVar4) {
      uVar4 = (uint)abStack_1b0[0];
    }
  }
  if (((int)uVar4 < 1) || ((uVar4 & 0xf) != 0xc)) {
    uStack_1a8 = CONCAT11(uStack_1a8._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      uVar10 = 0xff;
      i2c_write(_g_client,0xff,&uStack_1a8);
      uStack_1a8 = CONCAT11(uStack_1a8._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_1a8);
      uStack_1a8._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_1a8);
        uStack_1a8._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_1a8);
          uStack_1a8 = CONCAT11(uStack_1a8._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_1a8);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_1a8 = CONCAT11(uStack_1a8._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar4 = 0;
  }
  else {
    uVar4 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_1a8 = *(ushort *)(_g_client + 2);
        auStack_1ac[0] = 0x39;
        puStack_1a0 = auStack_1ac;
        uStack_1a6 = 0x10000;
        uStack_196 = 0x10001;
        uStack_198 = uStack_1a8;
        puStack_190 = abStack_1b0;
        uVar5 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1a8,2);
        if (-1 < (int)uVar5) {
          uVar5 = (uint)abStack_1b0[0];
        }
      }
      uVar4 = 0;
      if ((0 < (int)uVar5) && ((uVar5 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_1a8 = *(ushort *)(_g_client + 2);
            auStack_1ac[0] = 0x2b;
            puStack_1a0 = auStack_1ac;
            uStack_1a6 = 0x10000;
            uStack_196 = 0x10001;
            uStack_198 = uStack_1a8;
            puStack_190 = abStack_1b0;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1a8,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar4 = 0;
            }
            else {
              uStack_1a8 = *(ushort *)(_g_client + 2);
              auStack_1ac[0] = 0x2b;
              puStack_1a0 = auStack_1ac;
              uStack_1a6 = 0x10000;
              uStack_196 = 0x10001;
              uStack_198 = uStack_1a8;
              puStack_190 = abStack_1b0;
              uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1a8,2);
              if (-1 < (int)uVar4) {
                uVar4 = (uint)abStack_1b0[0];
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == lStack_188) {
    return;
  }
  __stack_chk_fail(uVar4);
  pcStack_1d8 = LT8911EX_link_train;
  uStack_1d0 = 0xffffff800a0d6000;
  uStack_1c0 = 0xffffff800a2b0000;
  lStack_1e8 = ___stack_chk_guard;
  auStack_1ec[0] = 0x85;
  ppppuStack_1e0 = &pppuStack_180;
  uStack_1c8 = uVar7;
  uStack_1b8 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_1ec);
  }
  if (ScrambleMode == '\0') {
    auStack_1ec[0] = 2;
  }
  else {
    auStack_1ec[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_1ec);
  }
  auStack_1ec[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_1ec[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_1ec);
    auStack_1ec[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_1ec);
    auStack_1ec[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_1ec);
    auStack_1ec[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_1ec);
    auStack_1ec[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 0xff;
    i2c_write(_g_client,0xff,auStack_1ec);
    auStack_1ec[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_1ec);
    auStack_1ec[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_1ec);
    auStack_1ec[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_1ec);
    auStack_1ec[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    uVar10 = 10;
    i2c_write(_g_client,10,auStack_1ec);
    auStack_1ec[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_1ec);
    auStack_1ec[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_1ec);
    auStack_1ec[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_1ec);
    auStack_1ec[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_1ec);
    auStack_1ec[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_1ec);
    auStack_1ec[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_1ec);
    auStack_1ec[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_1ec);
    }
  }
  if (___stack_chk_guard == lStack_1e8) {
    return;
  }
  __stack_chk_fail();
  pcStack_248 = LT8911EX_link_train_result;
  uStack_240 = 0x11;
  uStack_238 = 0x10;
  uStack_230 = 0xfd;
  uStack_220 = 0xffffff800a2b0000;
  uStack_218 = 0xffffff800a2b0000;
  uStack_210 = 0xac;
  uStack_208 = 0xffffff800a2b0000;
  uStack_200 = 0x85;
  lStack_258 = ___stack_chk_guard;
  uStack_278 = CONCAT11(uStack_278._1_1_,0xac);
  pppplStack_250 = (long ****)&ppppuStack_1e0;
  uStack_228 = uVar14;
  uStack_1f8 = uVar10;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_278);
  }
  cVar13 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_278 = *(undefined2 *)(_g_client + 2);
      auStack_27c[0] = 0x82;
      uStack_276 = 0x10000;
      uStack_266 = 0x10001;
      puStack_270 = auStack_27c;
      uStack_268 = uStack_278;
      puStack_260 = abStack_280;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_278,2);
      if ((int)uVar4 < 0) {
        if (0 < (int)uVar4) goto LAB_ffffff80087a6130;
      }
      else {
        uVar4 = (uint)abStack_280[0];
        if (abStack_280[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar4 >> 5 & 1) != 0) {
            uVar7 = 0xffffff800999f6c5;
            if ((uVar4 & 0x1f) != 0x1e) {
              uVar7 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar7);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_278 = *(undefined2 *)(_g_client + 2);
                auStack_27c[0] = 0x83;
                puStack_270 = auStack_27c;
                uStack_276 = 0x10000;
                uStack_266 = 0x10001;
                uStack_268 = uStack_278;
                puStack_260 = abStack_280;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_278,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_280[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar4);
            if (_g_client == 0) {
              uVar4 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar4 = 0xffffffff;
              }
              else {
                uStack_278 = *(undefined2 *)(_g_client + 2);
                auStack_27c[0] = 0x84;
                puStack_270 = auStack_27c;
                uStack_276 = 0x10000;
                uStack_266 = 0x10001;
                uStack_268 = uStack_278;
                puStack_260 = abStack_280;
                uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_278,2);
                if (-1 < (int)uVar4) {
                  uVar4 = (uint)abStack_280[0];
                }
              }
              uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar4);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar13 = cVar13 + '\x01';
  } while (cVar13 != '\n');
  if (___stack_chk_guard == lStack_258) {
    return;
  }
  __stack_chk_fail();
  uStack_2a8 = 0xffffff80087a629c;
  uStack_2a0 = 0xffffff800a0d6000;
  uStack_298 = 0xffffff800a2b0000;
  uStack_290 = 0xffffff800999f727;
  uStack_288 = 100;
  lStack_2b8 = ___stack_chk_guard;
  uStack_2d8._0_1_ = 0x85;
  pppppuStack_2b0 = &pppplStack_250;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_2d8);
  }
  if (ScrambleMode == '\0') {
    uStack_2d8._0_1_ = 2;
  }
  else {
    uStack_2d8._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_2d8);
  }
  uStack_2d8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_2d8._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_2d8);
    uStack_2d8._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_2d8);
    uStack_2d8._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_2d8);
    }
  }
  msleep(0x32);
  uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0x85);
  if (_g_client == 0) {
    uVar14 = 0;
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_2d8);
    if (_g_client == 0) {
      uVar14 = 0;
      uVar4 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar4 = 0xffffffff;
      }
      else {
        uStack_2d8 = *(short *)(_g_client + 2);
        auStack_2dc[0] = 0x76;
        puStack_2d0 = auStack_2dc;
        uStack_2d6 = 0x10000;
        uStack_2c6 = 0x10001;
        sStack_2c8 = uStack_2d8;
        puStack_2c0 = abStack_2e0;
        uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
        if (-1 < (int)uVar4) {
          uVar4 = (uint)abStack_2e0[0];
        }
      }
      uVar14 = (ulong)((uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar4 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar4 = 0xffffffff;
        }
        else {
          uStack_2d8 = *(short *)(_g_client + 2);
          auStack_2dc[0] = 0x77;
          puStack_2d0 = auStack_2dc;
          uStack_2d6 = 0x10000;
          uStack_2c6 = 0x10001;
          sStack_2c8 = uStack_2d8;
          puStack_2c0 = abStack_2e0;
          uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
          if (-1 < (int)uVar4) {
            uVar4 = (uint)abStack_2e0[0];
          }
        }
        uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar4 = uVar4 | (uint)uVar14;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar4) &&
     ((int)uVar4 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar14 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_2d8._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_2d8);
        uStack_2d8._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_2d8);
        uStack_2d8._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_2d8);
        uStack_2d8._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_2d8);
        uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_2d8);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_2d8._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_2d8 = (ushort)uStack_2d8._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_2d8);
      uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_2d8);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_2d8), _g_client == 0)) {
    uVar8 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_2d8 = *(short *)(_g_client + 2);
      auStack_2dc[0] = 0x87;
      puStack_2d0 = auStack_2dc;
      uStack_2d6 = 0x10000;
      uStack_2c6 = 0x10001;
      sStack_2c8 = uStack_2d8;
      puStack_2c0 = abStack_2e0;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_2e0[0];
      }
    }
    uVar8 = (ulong)(uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar8);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar8 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_2b8) {
    return;
  }
  __stack_chk_fail();
  pcStack_308 = LT8911EX_TxSwingPreSet;
  uStack_300 = 0xffffff800a0d6000;
  uStack_2f0 = 0xffffff800999f762;
  lStack_318 = ___stack_chk_guard;
  auStack_31c[0] = 0x82;
  pppppuStack_310 = &pppppuStack_2b0;
  uStack_2f8 = uVar14;
  uStack_2e8 = uVar8;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_31c);
  }
  uVar14 = (ulong)Level;
  auStack_31c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_31c);
    uVar14 = (ulong)Level;
  }
  auStack_31c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_31c);
    auStack_31c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_31c);
      auStack_31c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_31c);
      }
    }
  }
  uVar14 = (ulong)Level;
  auStack_31c[0] = (&Swing_Setting1)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_31c);
    uVar14 = (ulong)Level;
  }
  auStack_31c[0] = (&Swing_Setting2)[uVar14];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_31c);
    auStack_31c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_31c);
      auStack_31c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_31c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_31c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_318) {
    return;
  }
  __stack_chk_fail();
  pcStack_338 = PCR_Status;
  uStack_330 = 0xffffff800a0d6000;
  uStack_328 = 0xffffff800a2b0000;
  lStack_348 = ___stack_chk_guard;
  uStack_368 = CONCAT11(uStack_368._1_1_,0xd0);
  pppppuStack_340 = &pppppuStack_310;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_368), _g_client == 0)) {
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar4 = 0xffffffff;
    }
    else {
      uStack_368 = *(undefined2 *)(_g_client + 2);
      auStack_36c[0] = 0x87;
      puStack_360 = auStack_36c;
      uStack_366 = 0x10000;
      uStack_356 = 0x10001;
      uStack_358 = uStack_368;
      puStack_350 = abStack_370;
      uVar4 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_368,2);
      if (-1 < (int)uVar4) {
        uVar4 = (uint)abStack_370[0];
      }
    }
    uVar4 = uVar4 & ((int)uVar4 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar4);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar4 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_348) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar7 = gpio_to_desc();
    gpiod_set_raw_value(uVar7,0);
    msleep(100);
    uVar7 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar7,1);
    msleep(100);
  }
  return;
}


//==== LT8911EXB_video_check @ ffffff80087a50f0 body=[[ffffff80087a50f0, ffffff80087a50f0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_video_check(void)

{
  uint uVar1;
  uint uVar2;
  ulong uVar3;
  ulong uVar4;
  ulong uVar5;
  ulong uVar6;
  undefined8 uVar7;
  char cVar8;
  undefined1 auVar9 [16];
  byte abStack_2e0 [4];
  undefined1 auStack_2dc [4];
  undefined2 uStack_2d8;
  undefined4 uStack_2d6;
  undefined1 *puStack_2d0;
  undefined2 uStack_2c8;
  undefined4 uStack_2c6;
  undefined1 *puStack_2c0;
  long lStack_2b8;
  undefined8 *****pppppuStack_2b0;
  code *pcStack_2a8;
  undefined8 uStack_2a0;
  undefined8 uStack_298;
  undefined1 auStack_28c [4];
  long lStack_288;
  undefined8 *****pppppuStack_280;
  code *pcStack_278;
  undefined8 uStack_270;
  ulong uStack_268;
  undefined8 uStack_260;
  ulong uStack_258;
  byte abStack_250 [4];
  undefined1 auStack_24c [4];
  undefined2 uStack_248;
  undefined4 uStack_246;
  undefined1 *puStack_240;
  short sStack_238;
  undefined4 uStack_236;
  undefined1 *puStack_230;
  long lStack_228;
  long ****pppplStack_220;
  undefined8 uStack_218;
  undefined8 uStack_210;
  undefined8 uStack_208;
  undefined8 uStack_200;
  undefined8 uStack_1f8;
  byte abStack_1f0 [4];
  undefined1 auStack_1ec [4];
  undefined2 uStack_1e8;
  undefined4 uStack_1e6;
  undefined1 *puStack_1e0;
  undefined2 uStack_1d8;
  undefined4 uStack_1d6;
  undefined1 *puStack_1d0;
  long lStack_1c8;
  undefined1 ****ppppuStack_1c0;
  code *pcStack_1b8;
  undefined1 auStack_15c [4];
  long lStack_158;
  undefined1 ***pppuStack_150;
  code *pcStack_148;
  undefined8 uStack_140;
  undefined8 uStack_138;
  undefined8 uStack_130;
  ulong uStack_128;
  byte abStack_120 [4];
  undefined1 auStack_11c [4];
  undefined2 uStack_118;
  undefined4 uStack_116;
  undefined1 *puStack_110;
  ushort uStack_108;
  undefined4 uStack_106;
  undefined1 *puStack_100;
  long lStack_f8;
  undefined1 **ppuStack_f0;
  code *pcStack_e8;
  undefined8 uStack_e0;
  ulong uStack_d0;
  ulong uStack_c8;
  undefined1 auStack_c0 [4];
  undefined1 auStack_bc [4];
  undefined2 uStack_b8;
  undefined4 uStack_b6;
  undefined1 *puStack_b0;
  short sStack_a8;
  undefined4 uStack_a6;
  undefined1 *puStack_a0;
  long lStack_98;
  undefined1 *puStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_70;
  ulong uStack_68;
  byte abStack_60 [4];
  undefined1 auStack_5c [4];
  undefined2 uStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  undefined2 uStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined8 uStack_38;
  
  uStack_38 = ___stack_chk_guard;
  uStack_58._0_1_ = 0x85;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_58);
    uStack_58._0_1_ = 0;
    if (_g_client != 0) {
      i2c_write(_g_client,0x1d,&uStack_58);
      uStack_58._0_1_ = 0xf7;
      if (_g_client != 0) {
        i2c_write(_g_client,0x40,&uStack_58);
        uStack_58._0_1_ = 0x30;
        if (_g_client != 0) {
          i2c_write(_g_client,0x41,&uStack_58);
        }
      }
    }
  }
  if (ScrambleMode == '\0') {
    uStack_58._0_1_ = 2;
  }
  else {
    uStack_58._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_58);
  }
  uStack_58._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a5248:
    uStack_58 = CONCAT11(uStack_58._1_1_,0x85);
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    uStack_58._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_58);
    uStack_58._0_1_ = 0xfd;
    if (_g_client == 0) goto LAB_ffffff80087a5248;
    i2c_write(_g_client,9,&uStack_58);
    uStack_58 = CONCAT11(uStack_58._1_1_,0x85);
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_58);
    }
  }
  msleep(200);
  if ((_g_client == 0) || (_lt8911exb_active == 0)) {
LAB_ffffff80087a5338:
    printk(0xffffff800999f644);
    if (_g_client != 0) goto LAB_ffffff80087a534c;
LAB_ffffff80087a5538:
    uVar1 = 0;
    uVar3 = _g_client;
  }
  else {
    uStack_58 = *(undefined2 *)(_g_client + 2);
    auStack_5c[0] = 0x50;
    puStack_50 = auStack_5c;
    uStack_56 = 0x10000;
    uStack_46 = 0x10001;
    uStack_48 = uStack_58;
    puStack_40 = abStack_60;
    uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
    if (-1 < (int)uVar1) {
      uVar1 = (uint)abStack_60[0];
    }
    if (((int)uVar1 < 1) || ((uVar1 & 0xff) != 3)) goto LAB_ffffff80087a5338;
    if (_g_client == 0) {
      uVar1 = 0;
LAB_ffffff80087a548c:
      uVar2 = 0;
      uVar1 = (uVar1 & 0xff) << 0x10;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_58 = *(undefined2 *)(_g_client + 2);
        auStack_5c[0] = 0x4d;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_60[0];
        }
      }
      uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      if (_g_client == 0) goto LAB_ffffff80087a548c;
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_58 = *(undefined2 *)(_g_client + 2);
        auStack_5c[0] = 0x4e;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_60[0];
        }
      }
      uVar1 = (uVar1 & 0xff) << 0x10 | (uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar2 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar2 = 0xffffffff;
        }
        else {
          uStack_58 = *(undefined2 *)(_g_client + 2);
          auStack_5c[0] = 0x4f;
          puStack_50 = auStack_5c;
          uStack_56 = 0x10000;
          uStack_46 = 0x10001;
          uStack_48 = uStack_58;
          puStack_40 = abStack_60;
          uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
          if (-1 < (int)uVar2) {
            uVar2 = (uint)abStack_60[0];
          }
        }
        uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
      }
    }
    printk(0xffffff800999f622);
    printk(0xffffff800999f5cc,uVar1 | uVar2);
    if (_g_client == 0) goto LAB_ffffff80087a5538;
LAB_ffffff80087a534c:
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_58 = *(undefined2 *)(_g_client + 2);
      auStack_5c[0] = 0x76;
      puStack_50 = auStack_5c;
      uStack_56 = 0x10000;
      uStack_46 = 0x10001;
      uStack_48 = uStack_58;
      puStack_40 = abStack_60;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_60[0];
      }
    }
    uVar1 = (uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar3 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_58 = *(undefined2 *)(_g_client + 2);
        auStack_5c[0] = 0x77;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_60[0];
        }
      }
      uVar3 = (ulong)(uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU));
    }
  }
  printk(0xffffff800999f667);
  printk(0xffffff800999f5cc,(uint)uVar3 | uVar1);
  uStack_58 = CONCAT11(uStack_58._1_1_,0xd0);
  if (_g_client == 0) {
    uVar2 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    if (_g_client == 0) {
      uVar2 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_58 = *(undefined2 *)(_g_client + 2);
        auStack_5c[0] = 0x82;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_60[0];
        }
      }
      uVar2 = (uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_58 = *(undefined2 *)(_g_client + 2);
          auStack_5c[0] = 0x83;
          puStack_50 = auStack_5c;
          uStack_56 = 0x10000;
          uStack_46 = 0x10001;
          uStack_48 = uStack_58;
          puStack_40 = abStack_60;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_60[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  printk(0xffffff800999f683);
  printk(0xffffff800999f5cc,(ulong)(uVar1 | uVar2) / 3);
  if (_g_client == 0) {
    uVar2 = 0;
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_58 = *(undefined2 *)(_g_client + 2);
      auStack_5c[0] = 0x85;
      uStack_56 = 0x10000;
      puStack_50 = auStack_5c;
      uStack_46 = 0x10001;
      uStack_48 = uStack_58;
      puStack_40 = abStack_60;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_60[0];
      }
    }
    uVar2 = (uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar1 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_58 = *(undefined2 *)(_g_client + 2);
        auStack_5c[0] = 0x86;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_60[0];
        }
      }
      uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
    }
  }
  uVar3 = (ulong)(uVar1 | uVar2);
  printk(0xffffff800999f6ab);
  printk(0xffffff800999f5cc,uVar3);
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  auVar9 = __stack_chk_fail();
  uStack_88 = 0xffffff80087a57b4;
  uStack_80 = 0x85;
  uStack_70 = 0xffffff800a2b0000;
  uVar7 = 0xffffff800a2b0000;
  uVar4 = auVar9._8_8_ & 0xffffffff;
  uVar6 = auVar9._0_8_ & 0xffffffff;
  lStack_98 = ___stack_chk_guard;
  uStack_b8._0_1_ = 0xa6;
  puStack_90 = auStack_5c + 0x2c;
  uStack_68 = uVar3;
  if (_g_client == 0) {
    uVar3 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_b8);
    uVar3 = _g_client;
  }
  uStack_b8._0_1_ = auVar9[2] & 0xf | 0x80;
  uVar5 = 0;
  if (uVar3 != 0) {
    i2c_write(uVar3,0x2b,&uStack_b8);
    uVar5 = _g_client;
  }
  uStack_b8._0_1_ = auVar9[1];
  if (uVar5 == 0) {
LAB_ffffff80087a58b8:
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  }
  else {
    i2c_write(uVar5,0x2b,&uStack_b8);
    uStack_b8._0_1_ = (byte)uVar6;
    if (_g_client == 0) goto LAB_ffffff80087a58b8;
    i2c_write(_g_client,0x2b,&uStack_b8);
    uStack_b8._0_1_ = 0;
    if ((_g_client == 0) || (i2c_write(_g_client,0x2b,&uStack_b8), _g_client == 0))
    goto LAB_ffffff80087a58b8;
    uStack_b8._0_1_ = (char)uVar4;
    i2c_write(_g_client,0x2b,&uStack_b8);
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_b8);
    }
  }
  msleep(0x14);
  if ((_g_client != 0) && (_lt8911exb_active != 0)) {
    uStack_b8 = *(short *)(_g_client + 2);
    auStack_bc[0] = 0x25;
    puStack_b0 = auStack_bc;
    uStack_b6 = 0x10000;
    uStack_a6 = 0x10001;
    sStack_a8 = uStack_b8;
    puStack_a0 = auStack_c0;
    i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
  }
  if (___stack_chk_guard == lStack_98) {
    return;
  }
  uVar3 = __stack_chk_fail();
  pcStack_e8 = DpcdRead;
  uStack_e0 = 0xffffff800a2b0000;
  uVar5 = uVar3 & 0xffffffff;
  lStack_f8 = ___stack_chk_guard;
  uStack_118._0_1_ = 0xac;
  ppuStack_f0 = &puStack_90;
  uStack_d0 = uVar6;
  uStack_c8 = uVar4;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    uVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_118);
    uStack_118._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_118);
    uVar7 = 0xa6;
    uStack_118._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_118);
    uStack_118._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_118);
    uStack_118._0_1_ = 0xa6;
    uVar4 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_118);
      uVar4 = _g_client;
    }
  }
  uStack_118._0_1_ = (byte)(uVar3 >> 0x10) & 0xf | 0x90;
  uVar6 = 0;
  if (uVar4 != 0) {
    i2c_write(uVar4,0x2b,&uStack_118);
    uVar6 = _g_client;
  }
  uStack_118._0_1_ = (byte)(uVar3 >> 8);
  if (uVar6 == 0) {
LAB_ffffff80087a5aa8:
    uStack_118 = (ushort)uStack_118._1_1_ << 8;
  }
  else {
    i2c_write(uVar6,0x2b,&uStack_118);
    uStack_118._0_1_ = (byte)uVar5;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_118);
    uStack_118._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_118);
    uStack_118 = (ushort)uStack_118._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_118);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_118 = uStack_118 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  uVar5 = 0xffffff800a0d6000;
  if (_lt8911exb_active == 0) {
    uVar1 = 0xffffffff;
  }
  else {
    uStack_118 = *(ushort *)(_g_client + 2);
    auStack_11c[0] = 0x25;
    puStack_110 = auStack_11c;
    uStack_116 = 0x10000;
    uStack_106 = 0x10001;
    uStack_108 = uStack_118;
    puStack_100 = abStack_120;
    uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
    if (-1 < (int)uVar1) {
      uVar1 = (uint)abStack_120[0];
    }
  }
  if (((int)uVar1 < 1) || ((uVar1 & 0xf) != 0xc)) {
    uStack_118 = CONCAT11(uStack_118._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      uVar5 = 0xff;
      i2c_write(_g_client,0xff,&uStack_118);
      uStack_118 = CONCAT11(uStack_118._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_118);
      uStack_118._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_118);
        uStack_118._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_118);
          uStack_118 = CONCAT11(uStack_118._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_118);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_118 = CONCAT11(uStack_118._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar1 = 0;
  }
  else {
    uVar1 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_118 = *(ushort *)(_g_client + 2);
        auStack_11c[0] = 0x39;
        puStack_110 = auStack_11c;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_120[0];
        }
      }
      uVar1 = 0;
      if ((0 < (int)uVar2) && ((uVar2 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_118 = *(ushort *)(_g_client + 2);
            auStack_11c[0] = 0x2b;
            puStack_110 = auStack_11c;
            uStack_116 = 0x10000;
            uStack_106 = 0x10001;
            uStack_108 = uStack_118;
            puStack_100 = abStack_120;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar1 = 0;
            }
            else {
              uStack_118 = *(ushort *)(_g_client + 2);
              auStack_11c[0] = 0x2b;
              puStack_110 = auStack_11c;
              uStack_116 = 0x10000;
              uStack_106 = 0x10001;
              uStack_108 = uStack_118;
              puStack_100 = abStack_120;
              uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_118,2);
              if (-1 < (int)uVar1) {
                uVar1 = (uint)abStack_120[0];
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == lStack_f8) {
    return;
  }
  __stack_chk_fail(uVar1);
  pcStack_148 = LT8911EX_link_train;
  uStack_140 = 0xffffff800a0d6000;
  uStack_130 = 0xffffff800a2b0000;
  lStack_158 = ___stack_chk_guard;
  auStack_15c[0] = 0x85;
  pppuStack_150 = &ppuStack_f0;
  uStack_138 = uVar7;
  uStack_128 = uVar5;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_15c);
  }
  if (ScrambleMode == '\0') {
    auStack_15c[0] = 2;
  }
  else {
    auStack_15c[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_15c);
  }
  auStack_15c[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_15c[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_15c);
    auStack_15c[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_15c);
    auStack_15c[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_15c);
    auStack_15c[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_15c);
    auStack_15c[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_15c);
    auStack_15c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_15c);
    auStack_15c[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_15c);
    auStack_15c[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_15c);
    auStack_15c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_15c);
    auStack_15c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_15c);
    auStack_15c[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_15c);
    auStack_15c[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_15c);
    auStack_15c[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_15c);
    auStack_15c[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_15c);
    auStack_15c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_15c);
    auStack_15c[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_15c);
    }
  }
  if (___stack_chk_guard == lStack_158) {
    return;
  }
  __stack_chk_fail();
  pcStack_1b8 = LT8911EX_link_train_result;
  lStack_1c8 = ___stack_chk_guard;
  uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0xac);
  ppppuStack_1c0 = &pppuStack_150;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_1e8);
  }
  cVar8 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_1e8 = *(undefined2 *)(_g_client + 2);
      auStack_1ec[0] = 0x82;
      uStack_1e6 = 0x10000;
      uStack_1d6 = 0x10001;
      puStack_1e0 = auStack_1ec;
      uStack_1d8 = uStack_1e8;
      puStack_1d0 = abStack_1f0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
      if ((int)uVar1 < 0) {
        if (0 < (int)uVar1) goto LAB_ffffff80087a6130;
      }
      else {
        uVar1 = (uint)abStack_1f0[0];
        if (abStack_1f0[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar1 >> 5 & 1) != 0) {
            uVar7 = 0xffffff800999f6c5;
            if ((uVar1 & 0x1f) != 0x1e) {
              uVar7 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar7);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_1e8 = *(undefined2 *)(_g_client + 2);
                auStack_1ec[0] = 0x83;
                puStack_1e0 = auStack_1ec;
                uStack_1e6 = 0x10000;
                uStack_1d6 = 0x10001;
                uStack_1d8 = uStack_1e8;
                puStack_1d0 = abStack_1f0;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_1f0[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar1);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_1e8 = *(undefined2 *)(_g_client + 2);
                auStack_1ec[0] = 0x84;
                puStack_1e0 = auStack_1ec;
                uStack_1e6 = 0x10000;
                uStack_1d6 = 0x10001;
                uStack_1d8 = uStack_1e8;
                puStack_1d0 = abStack_1f0;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_1f0[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar1);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar8 = cVar8 + '\x01';
  } while (cVar8 != '\n');
  if (___stack_chk_guard == lStack_1c8) {
    return;
  }
  __stack_chk_fail();
  uStack_218 = 0xffffff80087a629c;
  uStack_210 = 0xffffff800a0d6000;
  uStack_208 = 0xffffff800a2b0000;
  uStack_200 = 0xffffff800999f727;
  uStack_1f8 = 100;
  lStack_228 = ___stack_chk_guard;
  uStack_248._0_1_ = 0x85;
  pppplStack_220 = (long ****)&ppppuStack_1c0;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_248);
  }
  if (ScrambleMode == '\0') {
    uStack_248._0_1_ = 2;
  }
  else {
    uStack_248._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_248);
  }
  uStack_248._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_248._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_248);
    uStack_248._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_248);
    uStack_248._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_248);
    }
  }
  msleep(0x32);
  uStack_248 = CONCAT11(uStack_248._1_1_,0x85);
  if (_g_client == 0) {
    uVar3 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_248);
    if (_g_client == 0) {
      uVar3 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_248 = *(short *)(_g_client + 2);
        auStack_24c[0] = 0x76;
        puStack_240 = auStack_24c;
        uStack_246 = 0x10000;
        uStack_236 = 0x10001;
        sStack_238 = uStack_248;
        puStack_230 = abStack_250;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_248,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_250[0];
        }
      }
      uVar3 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_248 = *(short *)(_g_client + 2);
          auStack_24c[0] = 0x77;
          puStack_240 = auStack_24c;
          uStack_246 = 0x10000;
          uStack_236 = 0x10001;
          sStack_238 = uStack_248;
          puStack_230 = abStack_250;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_248,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_250[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar3;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar3 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_248._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_248 = CONCAT11(uStack_248._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_248);
        uStack_248._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_248);
        uStack_248._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_248);
        uStack_248._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_248);
        uStack_248 = CONCAT11(uStack_248._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_248);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_248._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_248 = (ushort)uStack_248._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_248);
      uStack_248 = CONCAT11(uStack_248._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_248);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_248 = CONCAT11(uStack_248._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_248), _g_client == 0)) {
    uVar4 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_248 = *(short *)(_g_client + 2);
      auStack_24c[0] = 0x87;
      puStack_240 = auStack_24c;
      uStack_246 = 0x10000;
      uStack_236 = 0x10001;
      sStack_238 = uStack_248;
      puStack_230 = abStack_250;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_248,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_250[0];
      }
    }
    uVar4 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar4);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar4 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_228) {
    return;
  }
  __stack_chk_fail();
  pcStack_278 = LT8911EX_TxSwingPreSet;
  uStack_270 = 0xffffff800a0d6000;
  uStack_260 = 0xffffff800999f762;
  lStack_288 = ___stack_chk_guard;
  auStack_28c[0] = 0x82;
  pppppuStack_280 = &pppplStack_220;
  uStack_268 = uVar3;
  uStack_258 = uVar4;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_28c);
  }
  uVar3 = (ulong)Level;
  auStack_28c[0] = (&Swing_Setting1)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_28c);
    uVar3 = (ulong)Level;
  }
  auStack_28c[0] = (&Swing_Setting2)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_28c);
    auStack_28c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_28c);
      auStack_28c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_28c);
      }
    }
  }
  uVar3 = (ulong)Level;
  auStack_28c[0] = (&Swing_Setting1)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_28c);
    uVar3 = (ulong)Level;
  }
  auStack_28c[0] = (&Swing_Setting2)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_28c);
    auStack_28c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_28c);
      auStack_28c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_28c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_28c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_288) {
    return;
  }
  __stack_chk_fail();
  pcStack_2a8 = PCR_Status;
  uStack_2a0 = 0xffffff800a0d6000;
  uStack_298 = 0xffffff800a2b0000;
  lStack_2b8 = ___stack_chk_guard;
  uStack_2d8 = CONCAT11(uStack_2d8._1_1_,0xd0);
  pppppuStack_2b0 = &pppppuStack_280;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_2d8), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_2d8 = *(undefined2 *)(_g_client + 2);
      auStack_2dc[0] = 0x87;
      puStack_2d0 = auStack_2dc;
      uStack_2d6 = 0x10000;
      uStack_2c6 = 0x10001;
      uStack_2c8 = uStack_2d8;
      puStack_2c0 = abStack_2e0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_2d8,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_2e0[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar7 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar7 = 0xffffff800999f768;
  }
  printk(uVar7);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_2b8) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar7 = gpio_to_desc();
    gpiod_set_raw_value(uVar7,0);
    msleep(100);
    uVar7 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar7,1);
    msleep(100);
  }
  return;
}


//==== DpcdWrite @ ffffff80087a57b8 body=[[ffffff80087a57b8, ffffff80087a57b8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void DpcdWrite(uint param_1,ulong param_2)

{
  uint uVar1;
  uint uVar2;
  undefined8 uVar3;
  long lVar4;
  long lVar5;
  ulong uVar6;
  ulong uVar7;
  char cVar8;
  byte abStack_280 [4];
  undefined1 auStack_27c [4];
  undefined2 uStack_278;
  undefined4 uStack_276;
  undefined1 *puStack_270;
  undefined2 uStack_268;
  undefined4 uStack_266;
  undefined1 *puStack_260;
  long lStack_258;
  undefined8 *****pppppuStack_250;
  code *pcStack_248;
  undefined8 uStack_240;
  undefined8 uStack_238;
  undefined1 auStack_22c [4];
  long lStack_228;
  long ****pppplStack_220;
  code *pcStack_218;
  undefined8 uStack_210;
  ulong uStack_208;
  undefined8 uStack_200;
  ulong uStack_1f8;
  byte abStack_1f0 [4];
  undefined1 auStack_1ec [4];
  undefined2 uStack_1e8;
  undefined4 uStack_1e6;
  undefined1 *puStack_1e0;
  short sStack_1d8;
  undefined4 uStack_1d6;
  undefined1 *puStack_1d0;
  long lStack_1c8;
  undefined1 ****ppppuStack_1c0;
  undefined8 uStack_1b8;
  undefined8 uStack_1b0;
  undefined8 uStack_1a8;
  undefined8 uStack_1a0;
  undefined8 uStack_198;
  byte abStack_190 [4];
  undefined1 auStack_18c [4];
  undefined2 uStack_188;
  undefined4 uStack_186;
  undefined1 *puStack_180;
  undefined2 uStack_178;
  undefined4 uStack_176;
  undefined1 *puStack_170;
  long lStack_168;
  undefined1 ***pppuStack_160;
  code *pcStack_158;
  undefined1 auStack_fc [4];
  long lStack_f8;
  undefined1 **ppuStack_f0;
  code *pcStack_e8;
  byte abStack_c0 [4];
  undefined1 auStack_bc [4];
  undefined2 uStack_b8;
  undefined4 uStack_b6;
  undefined1 *puStack_b0;
  ushort uStack_a8;
  undefined4 uStack_a6;
  undefined1 *puStack_a0;
  long lStack_98;
  undefined1 *puStack_90;
  code *pcStack_88;
  undefined8 uStack_80;
  ulong uStack_70;
  ulong uStack_68;
  undefined1 auStack_60 [4];
  undefined1 auStack_5c [4];
  undefined2 uStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  short sStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined8 uStack_38;
  
  param_2 = param_2 & 0xffffffff;
  uStack_38 = ___stack_chk_guard;
  uStack_58._0_1_ = 0xa6;
  if (_g_client == 0) {
    lVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    lVar4 = _g_client;
  }
  uStack_58._0_1_ = (byte)(param_1 >> 0x10) & 0xf | 0x80;
  lVar5 = 0;
  if (lVar4 != 0) {
    i2c_write(lVar4,0x2b,&uStack_58);
    lVar5 = _g_client;
  }
  uStack_58._0_1_ = (byte)(param_1 >> 8);
  if (lVar5 == 0) {
LAB_ffffff80087a58b8:
    uStack_58 = (ushort)uStack_58._1_1_ << 8;
  }
  else {
    i2c_write(lVar5,0x2b,&uStack_58);
    uStack_58._0_1_ = (byte)param_1;
    if (_g_client == 0) goto LAB_ffffff80087a58b8;
    i2c_write(_g_client,0x2b,&uStack_58);
    uStack_58._0_1_ = 0;
    if ((_g_client == 0) || (i2c_write(_g_client,0x2b,&uStack_58), _g_client == 0))
    goto LAB_ffffff80087a58b8;
    uStack_58._0_1_ = (char)param_2;
    i2c_write(_g_client,0x2b,&uStack_58);
    uStack_58 = (ushort)uStack_58._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_58);
    }
  }
  msleep(0x14);
  if ((_g_client != 0) && (_lt8911exb_active != 0)) {
    uStack_58 = *(short *)(_g_client + 2);
    auStack_5c[0] = 0x25;
    puStack_50 = auStack_5c;
    uStack_56 = 0x10000;
    uStack_46 = 0x10001;
    sStack_48 = uStack_58;
    puStack_40 = auStack_60;
    i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
  }
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  uVar3 = __stack_chk_fail();
  pcStack_88 = DpcdRead;
  uStack_80 = 0xffffff800a2b0000;
  lStack_98 = ___stack_chk_guard;
  uStack_b8._0_1_ = 0xac;
  puStack_90 = auStack_5c + 0x2c;
  uStack_70 = (ulong)param_1;
  uStack_68 = param_2;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    lVar4 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_b8);
    uStack_b8._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_b8);
    uStack_b8._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_b8);
    uStack_b8._0_1_ = 0xa6;
    lVar4 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_b8);
      lVar4 = _g_client;
    }
  }
  uStack_b8._0_1_ = (byte)((ulong)uVar3 >> 0x10) & 0xf | 0x90;
  lVar5 = 0;
  if (lVar4 != 0) {
    i2c_write(lVar4,0x2b,&uStack_b8);
    lVar5 = _g_client;
  }
  uStack_b8._0_1_ = (byte)((ulong)uVar3 >> 8);
  if ((lVar5 == 0) || (i2c_write(lVar5,0x2b,&uStack_b8), _g_client == 0)) {
LAB_ffffff80087a5aa8:
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
  }
  else {
    uStack_b8._0_1_ = (char)uVar3;
    i2c_write(_g_client,0x2b,&uStack_b8);
    uStack_b8._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_b8);
    uStack_b8 = (ushort)uStack_b8._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_b8);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_b8 = uStack_b8 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  if (_lt8911exb_active == 0) {
    uVar1 = 0xffffffff;
  }
  else {
    uStack_b8 = *(ushort *)(_g_client + 2);
    auStack_bc[0] = 0x25;
    puStack_b0 = auStack_bc;
    uStack_b6 = 0x10000;
    uStack_a6 = 0x10001;
    uStack_a8 = uStack_b8;
    puStack_a0 = abStack_c0;
    uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
    if (-1 < (int)uVar1) {
      uVar1 = (uint)abStack_c0[0];
    }
  }
  if (((int)uVar1 < 1) || ((uVar1 & 0xf) != 0xc)) {
    uStack_b8 = CONCAT11(uStack_b8._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      i2c_write(_g_client,0xff,&uStack_b8);
      uStack_b8 = CONCAT11(uStack_b8._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_b8);
      uStack_b8._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_b8);
        uStack_b8._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_b8);
          uStack_b8 = CONCAT11(uStack_b8._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_b8);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_b8 = CONCAT11(uStack_b8._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar1 = 0;
  }
  else {
    uVar1 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_b8 = *(ushort *)(_g_client + 2);
        auStack_bc[0] = 0x39;
        puStack_b0 = auStack_bc;
        uStack_b6 = 0x10000;
        uStack_a6 = 0x10001;
        uStack_a8 = uStack_b8;
        puStack_a0 = abStack_c0;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_c0[0];
        }
      }
      uVar1 = 0;
      if ((0 < (int)uVar2) && ((uVar2 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_b8 = *(ushort *)(_g_client + 2);
            auStack_bc[0] = 0x2b;
            puStack_b0 = auStack_bc;
            uStack_b6 = 0x10000;
            uStack_a6 = 0x10001;
            uStack_a8 = uStack_b8;
            puStack_a0 = abStack_c0;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar1 = 0;
            }
            else {
              uStack_b8 = *(ushort *)(_g_client + 2);
              auStack_bc[0] = 0x2b;
              puStack_b0 = auStack_bc;
              uStack_b6 = 0x10000;
              uStack_a6 = 0x10001;
              uStack_a8 = uStack_b8;
              puStack_a0 = abStack_c0;
              uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_b8,2);
              if (-1 < (int)uVar1) {
                uVar1 = (uint)abStack_c0[0];
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == lStack_98) {
    return;
  }
  __stack_chk_fail(uVar1);
  pcStack_e8 = LT8911EX_link_train;
  lStack_f8 = ___stack_chk_guard;
  auStack_fc[0] = 0x85;
  ppuStack_f0 = &puStack_90;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_fc);
  }
  if (ScrambleMode == '\0') {
    auStack_fc[0] = 2;
  }
  else {
    auStack_fc[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_fc);
  }
  auStack_fc[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_fc[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_fc);
    auStack_fc[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_fc);
    auStack_fc[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_fc);
    auStack_fc[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_fc);
    auStack_fc[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_fc);
    auStack_fc[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_fc);
    auStack_fc[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_fc);
    auStack_fc[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_fc);
    auStack_fc[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_fc);
    auStack_fc[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_fc);
    auStack_fc[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_fc);
    auStack_fc[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_fc);
    auStack_fc[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_fc);
    auStack_fc[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_fc);
    auStack_fc[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_fc);
    auStack_fc[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_fc);
    }
  }
  if (___stack_chk_guard == lStack_f8) {
    return;
  }
  __stack_chk_fail();
  pcStack_158 = LT8911EX_link_train_result;
  lStack_168 = ___stack_chk_guard;
  uStack_188 = CONCAT11(uStack_188._1_1_,0xac);
  pppuStack_160 = &ppuStack_f0;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_188);
  }
  cVar8 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_188 = *(undefined2 *)(_g_client + 2);
      auStack_18c[0] = 0x82;
      uStack_186 = 0x10000;
      uStack_176 = 0x10001;
      puStack_180 = auStack_18c;
      uStack_178 = uStack_188;
      puStack_170 = abStack_190;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
      if ((int)uVar1 < 0) {
        if (0 < (int)uVar1) goto LAB_ffffff80087a6130;
      }
      else {
        uVar1 = (uint)abStack_190[0];
        if (abStack_190[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar1 >> 5 & 1) != 0) {
            uVar3 = 0xffffff800999f6c5;
            if ((uVar1 & 0x1f) != 0x1e) {
              uVar3 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar3);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_188 = *(undefined2 *)(_g_client + 2);
                auStack_18c[0] = 0x83;
                puStack_180 = auStack_18c;
                uStack_186 = 0x10000;
                uStack_176 = 0x10001;
                uStack_178 = uStack_188;
                puStack_170 = abStack_190;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_190[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar1);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_188 = *(undefined2 *)(_g_client + 2);
                auStack_18c[0] = 0x84;
                puStack_180 = auStack_18c;
                uStack_186 = 0x10000;
                uStack_176 = 0x10001;
                uStack_178 = uStack_188;
                puStack_170 = abStack_190;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_190[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar1);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar8 = cVar8 + '\x01';
  } while (cVar8 != '\n');
  if (___stack_chk_guard == lStack_168) {
    return;
  }
  __stack_chk_fail();
  uStack_1b8 = 0xffffff80087a629c;
  uStack_1b0 = 0xffffff800a0d6000;
  uStack_1a8 = 0xffffff800a2b0000;
  uStack_1a0 = 0xffffff800999f727;
  uStack_198 = 100;
  lStack_1c8 = ___stack_chk_guard;
  uStack_1e8._0_1_ = 0x85;
  ppppuStack_1c0 = &pppuStack_160;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_1e8);
  }
  if (ScrambleMode == '\0') {
    uStack_1e8._0_1_ = 2;
  }
  else {
    uStack_1e8._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_1e8);
  }
  uStack_1e8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_1e8._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_1e8);
    uStack_1e8._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_1e8);
    uStack_1e8._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_1e8);
    }
  }
  msleep(0x32);
  uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0x85);
  if (_g_client == 0) {
    uVar7 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_1e8);
    if (_g_client == 0) {
      uVar7 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_1e8 = *(short *)(_g_client + 2);
        auStack_1ec[0] = 0x76;
        puStack_1e0 = auStack_1ec;
        uStack_1e6 = 0x10000;
        uStack_1d6 = 0x10001;
        sStack_1d8 = uStack_1e8;
        puStack_1d0 = abStack_1f0;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_1f0[0];
        }
      }
      uVar7 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_1e8 = *(short *)(_g_client + 2);
          auStack_1ec[0] = 0x77;
          puStack_1e0 = auStack_1ec;
          uStack_1e6 = 0x10000;
          uStack_1d6 = 0x10001;
          sStack_1d8 = uStack_1e8;
          puStack_1d0 = abStack_1f0;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_1f0[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar7;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar7 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_1e8._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_1e8);
        uStack_1e8._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_1e8);
        uStack_1e8._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_1e8);
        uStack_1e8._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_1e8);
        uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_1e8);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_1e8._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_1e8 = (ushort)uStack_1e8._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_1e8);
      uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_1e8);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_1e8 = CONCAT11(uStack_1e8._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_1e8), _g_client == 0)) {
    uVar6 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_1e8 = *(short *)(_g_client + 2);
      auStack_1ec[0] = 0x87;
      puStack_1e0 = auStack_1ec;
      uStack_1e6 = 0x10000;
      uStack_1d6 = 0x10001;
      sStack_1d8 = uStack_1e8;
      puStack_1d0 = abStack_1f0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1e8,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_1f0[0];
      }
    }
    uVar6 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar6);
  printk(0xffffff800999f762);
  uVar3 = 0xffffff800999f77d;
  if ((uVar6 & 0x10) != 0) {
    uVar3 = 0xffffff800999f768;
  }
  printk(uVar3);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_1c8) {
    return;
  }
  __stack_chk_fail();
  pcStack_218 = LT8911EX_TxSwingPreSet;
  uStack_210 = 0xffffff800a0d6000;
  uStack_200 = 0xffffff800999f762;
  lStack_228 = ___stack_chk_guard;
  auStack_22c[0] = 0x82;
  pppplStack_220 = (long ****)&ppppuStack_1c0;
  uStack_208 = uVar7;
  uStack_1f8 = uVar6;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_22c);
  }
  uVar7 = (ulong)Level;
  auStack_22c[0] = (&Swing_Setting1)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_22c);
    uVar7 = (ulong)Level;
  }
  auStack_22c[0] = (&Swing_Setting2)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_22c);
    auStack_22c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_22c);
      auStack_22c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_22c);
      }
    }
  }
  uVar7 = (ulong)Level;
  auStack_22c[0] = (&Swing_Setting1)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_22c);
    uVar7 = (ulong)Level;
  }
  auStack_22c[0] = (&Swing_Setting2)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_22c);
    auStack_22c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_22c);
      auStack_22c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_22c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_22c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_228) {
    return;
  }
  __stack_chk_fail();
  pcStack_248 = PCR_Status;
  uStack_240 = 0xffffff800a0d6000;
  uStack_238 = 0xffffff800a2b0000;
  lStack_258 = ___stack_chk_guard;
  uStack_278 = CONCAT11(uStack_278._1_1_,0xd0);
  pppppuStack_250 = &pppplStack_220;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_278), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_278 = *(undefined2 *)(_g_client + 2);
      auStack_27c[0] = 0x87;
      puStack_270 = auStack_27c;
      uStack_276 = 0x10000;
      uStack_266 = 0x10001;
      uStack_268 = uStack_278;
      puStack_260 = abStack_280;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_278,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_280[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar3 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar3 = 0xffffff800999f768;
  }
  printk(uVar3);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_258) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar3 = gpio_to_desc();
    gpiod_set_raw_value(uVar3,0);
    msleep(100);
    uVar3 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar3,1);
    msleep(100);
  }
  return;
}


//==== DpcdRead @ ffffff80087a5948 body=[[ffffff80087a5948, ffffff80087a5948]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void DpcdRead(undefined4 param_1)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  long lVar4;
  undefined8 uVar5;
  ulong uVar6;
  ulong uVar7;
  char cVar8;
  byte abStack_220 [4];
  undefined1 auStack_21c [4];
  undefined2 uStack_218;
  undefined4 uStack_216;
  undefined1 *puStack_210;
  undefined2 uStack_208;
  undefined4 uStack_206;
  undefined1 *puStack_200;
  long lStack_1f8;
  long ****pppplStack_1f0;
  code *pcStack_1e8;
  undefined8 uStack_1e0;
  undefined8 uStack_1d8;
  undefined1 auStack_1cc [4];
  long lStack_1c8;
  undefined1 ****ppppuStack_1c0;
  code *pcStack_1b8;
  undefined8 uStack_1b0;
  ulong uStack_1a8;
  undefined8 uStack_1a0;
  ulong uStack_198;
  byte abStack_190 [4];
  undefined1 auStack_18c [4];
  undefined2 uStack_188;
  undefined4 uStack_186;
  undefined1 *puStack_180;
  short sStack_178;
  undefined4 uStack_176;
  undefined1 *puStack_170;
  long lStack_168;
  undefined1 ***pppuStack_160;
  undefined8 uStack_158;
  undefined8 uStack_150;
  undefined8 uStack_148;
  undefined8 uStack_140;
  undefined8 uStack_138;
  byte abStack_130 [4];
  undefined1 auStack_12c [4];
  undefined2 uStack_128;
  undefined4 uStack_126;
  undefined1 *puStack_120;
  undefined2 uStack_118;
  undefined4 uStack_116;
  undefined1 *puStack_110;
  long lStack_108;
  undefined1 **ppuStack_100;
  code *pcStack_f8;
  undefined1 auStack_9c [4];
  long lStack_98;
  undefined1 *puStack_90;
  code *pcStack_88;
  byte abStack_60 [4];
  undefined1 auStack_5c [4];
  undefined2 uStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  ushort uStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined8 uStack_38;
  
  uStack_38 = ___stack_chk_guard;
  uStack_58._0_1_ = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5a14:
    lVar3 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    uStack_58._0_1_ = 0x20;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0,&uStack_58);
    uStack_58._0_1_ = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0xff,&uStack_58);
    uStack_58._0_1_ = 1;
    if (_g_client == 0) goto LAB_ffffff80087a5a14;
    i2c_write(_g_client,0x2a,&uStack_58);
    uStack_58._0_1_ = 0xa6;
    lVar3 = _g_client;
    if (_g_client != 0) {
      i2c_write(_g_client,0xff,&uStack_58);
      lVar3 = _g_client;
    }
  }
  uStack_58._0_1_ = (byte)((uint)param_1 >> 0x10) & 0xf | 0x90;
  lVar4 = 0;
  if (lVar3 != 0) {
    i2c_write(lVar3,0x2b,&uStack_58);
    lVar4 = _g_client;
  }
  uStack_58._0_1_ = (byte)((uint)param_1 >> 8);
  if (lVar4 == 0) {
LAB_ffffff80087a5aa8:
    uStack_58 = (ushort)uStack_58._1_1_ << 8;
  }
  else {
    i2c_write(lVar4,0x2b,&uStack_58);
    uStack_58._0_1_ = (byte)param_1;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_58);
    uStack_58._0_1_ = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5aa8;
    i2c_write(_g_client,0x2b,&uStack_58);
    uStack_58 = (ushort)uStack_58._1_1_ << 8;
    if (_g_client != 0) {
      i2c_write(_g_client,0x2c,&uStack_58);
    }
  }
  msleep(0x32);
  if (_g_client == 0) {
    uStack_58 = uStack_58 & 0xff00;
    goto LAB_ffffff80087a5c34;
  }
  if (_lt8911exb_active == 0) {
    uVar1 = 0xffffffff;
  }
  else {
    uStack_58 = *(ushort *)(_g_client + 2);
    auStack_5c[0] = 0x25;
    puStack_50 = auStack_5c;
    uStack_56 = 0x10000;
    uStack_46 = 0x10001;
    uStack_48 = uStack_58;
    puStack_40 = abStack_60;
    uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
    if (-1 < (int)uVar1) {
      uVar1 = (uint)abStack_60[0];
    }
  }
  if (((int)uVar1 < 1) || ((uVar1 & 0xf) != 0xc)) {
    uStack_58 = CONCAT11(uStack_58._1_1_,0x81);
    if (_g_client == 0) {
LAB_ffffff80087a5c34:
    }
    else {
      i2c_write(_g_client,0xff,&uStack_58);
      uStack_58 = CONCAT11(uStack_58._1_1_,0xfe);
      if (_g_client == 0) goto LAB_ffffff80087a5c34;
      i2c_write(_g_client,7,&uStack_58);
      uStack_58._0_1_ = 0xff;
      if (_g_client != 0) {
        i2c_write(_g_client,7,&uStack_58);
        uStack_58._0_1_ = 0xfc;
        if (_g_client != 0) {
          i2c_write(_g_client,10,&uStack_58);
          uStack_58 = CONCAT11(uStack_58._1_1_,0xfe);
          if (_g_client != 0) {
            i2c_write(_g_client,10,&uStack_58);
          }
          goto LAB_ffffff80087a5c40;
        }
      }
    }
    uStack_58 = CONCAT11(uStack_58._1_1_,0xfe);
LAB_ffffff80087a5c40:
    uVar1 = 0;
  }
  else {
    uVar1 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_58 = *(ushort *)(_g_client + 2);
        auStack_5c[0] = 0x39;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        uStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_60[0];
        }
      }
      uVar1 = 0;
      if ((0 < (int)uVar2) && ((uVar2 & 0xff) == 0x22)) {
        if (_g_client != 0) {
          if (_lt8911exb_active != 0) {
            uStack_58 = *(ushort *)(_g_client + 2);
            auStack_5c[0] = 0x2b;
            puStack_50 = auStack_5c;
            uStack_56 = 0x10000;
            uStack_46 = 0x10001;
            uStack_48 = uStack_58;
            puStack_40 = abStack_60;
            i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
          }
          if (_g_client != 0) {
            if (_lt8911exb_active == 0) {
              uVar1 = 0;
            }
            else {
              uStack_58 = *(ushort *)(_g_client + 2);
              auStack_5c[0] = 0x2b;
              puStack_50 = auStack_5c;
              uStack_56 = 0x10000;
              uStack_46 = 0x10001;
              uStack_48 = uStack_58;
              puStack_40 = abStack_60;
              uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
              if (-1 < (int)uVar1) {
                uVar1 = (uint)abStack_60[0];
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            goto LAB_ffffff80087a5c44;
          }
        }
        goto LAB_ffffff80087a5c40;
      }
    }
  }
LAB_ffffff80087a5c44:
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  __stack_chk_fail(uVar1);
  pcStack_88 = LT8911EX_link_train;
  lStack_98 = ___stack_chk_guard;
  auStack_9c[0] = 0x85;
  puStack_90 = auStack_5c + 0x2c;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_9c);
  }
  if (ScrambleMode == '\0') {
    auStack_9c[0] = 2;
  }
  else {
    auStack_9c[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_9c);
  }
  auStack_9c[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_9c[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_9c);
    auStack_9c[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_9c);
    auStack_9c[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_9c);
    auStack_9c[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_9c);
    auStack_9c[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_9c);
    auStack_9c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_9c);
    auStack_9c[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_9c);
    auStack_9c[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_9c);
    auStack_9c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_9c);
    auStack_9c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_9c);
    auStack_9c[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_9c);
    auStack_9c[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_9c);
    auStack_9c[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_9c);
    auStack_9c[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_9c);
    auStack_9c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_9c);
    auStack_9c[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_9c);
    }
  }
  if (___stack_chk_guard == lStack_98) {
    return;
  }
  __stack_chk_fail();
  pcStack_f8 = LT8911EX_link_train_result;
  lStack_108 = ___stack_chk_guard;
  uStack_128 = CONCAT11(uStack_128._1_1_,0xac);
  ppuStack_100 = &puStack_90;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_128);
  }
  cVar8 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_128 = *(undefined2 *)(_g_client + 2);
      auStack_12c[0] = 0x82;
      uStack_126 = 0x10000;
      uStack_116 = 0x10001;
      puStack_120 = auStack_12c;
      uStack_118 = uStack_128;
      puStack_110 = abStack_130;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
      if ((int)uVar1 < 0) {
        if (0 < (int)uVar1) goto LAB_ffffff80087a6130;
      }
      else {
        uVar1 = (uint)abStack_130[0];
        if (abStack_130[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar1 >> 5 & 1) != 0) {
            uVar5 = 0xffffff800999f6c5;
            if ((uVar1 & 0x1f) != 0x1e) {
              uVar5 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar5);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_128 = *(undefined2 *)(_g_client + 2);
                auStack_12c[0] = 0x83;
                puStack_120 = auStack_12c;
                uStack_126 = 0x10000;
                uStack_116 = 0x10001;
                uStack_118 = uStack_128;
                puStack_110 = abStack_130;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_130[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar1);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_128 = *(undefined2 *)(_g_client + 2);
                auStack_12c[0] = 0x84;
                puStack_120 = auStack_12c;
                uStack_126 = 0x10000;
                uStack_116 = 0x10001;
                uStack_118 = uStack_128;
                puStack_110 = abStack_130;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_130[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar1);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar8 = cVar8 + '\x01';
  } while (cVar8 != '\n');
  if (___stack_chk_guard == lStack_108) {
    return;
  }
  __stack_chk_fail();
  uStack_158 = 0xffffff80087a629c;
  uStack_150 = 0xffffff800a0d6000;
  uStack_148 = 0xffffff800a2b0000;
  uStack_140 = 0xffffff800999f727;
  uStack_138 = 100;
  lStack_168 = ___stack_chk_guard;
  uStack_188._0_1_ = 0x85;
  pppuStack_160 = &ppuStack_100;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_188);
  }
  if (ScrambleMode == '\0') {
    uStack_188._0_1_ = 2;
  }
  else {
    uStack_188._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_188);
  }
  uStack_188._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_188._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_188);
    uStack_188._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_188);
    uStack_188._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_188);
    }
  }
  msleep(0x32);
  uStack_188 = CONCAT11(uStack_188._1_1_,0x85);
  if (_g_client == 0) {
    uVar7 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_188);
    if (_g_client == 0) {
      uVar7 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_188 = *(short *)(_g_client + 2);
        auStack_18c[0] = 0x76;
        puStack_180 = auStack_18c;
        uStack_186 = 0x10000;
        uStack_176 = 0x10001;
        sStack_178 = uStack_188;
        puStack_170 = abStack_190;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_190[0];
        }
      }
      uVar7 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_188 = *(short *)(_g_client + 2);
          auStack_18c[0] = 0x77;
          puStack_180 = auStack_18c;
          uStack_186 = 0x10000;
          uStack_176 = 0x10001;
          sStack_178 = uStack_188;
          puStack_170 = abStack_190;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_190[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar7;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar7 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_188._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_188 = CONCAT11(uStack_188._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_188);
        uStack_188._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_188);
        uStack_188._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_188);
        uStack_188._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_188);
        uStack_188 = CONCAT11(uStack_188._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_188);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_188._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_188 = (ushort)uStack_188._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_188);
      uStack_188 = CONCAT11(uStack_188._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_188);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_188 = CONCAT11(uStack_188._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_188), _g_client == 0)) {
    uVar6 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_188 = *(short *)(_g_client + 2);
      auStack_18c[0] = 0x87;
      puStack_180 = auStack_18c;
      uStack_186 = 0x10000;
      uStack_176 = 0x10001;
      sStack_178 = uStack_188;
      puStack_170 = abStack_190;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_188,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_190[0];
      }
    }
    uVar6 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar6);
  printk(0xffffff800999f762);
  uVar5 = 0xffffff800999f77d;
  if ((uVar6 & 0x10) != 0) {
    uVar5 = 0xffffff800999f768;
  }
  printk(uVar5);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_168) {
    return;
  }
  __stack_chk_fail();
  pcStack_1b8 = LT8911EX_TxSwingPreSet;
  uStack_1b0 = 0xffffff800a0d6000;
  uStack_1a0 = 0xffffff800999f762;
  lStack_1c8 = ___stack_chk_guard;
  auStack_1cc[0] = 0x82;
  ppppuStack_1c0 = &pppuStack_160;
  uStack_1a8 = uVar7;
  uStack_198 = uVar6;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_1cc);
  }
  uVar7 = (ulong)Level;
  auStack_1cc[0] = (&Swing_Setting1)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_1cc);
    uVar7 = (ulong)Level;
  }
  auStack_1cc[0] = (&Swing_Setting2)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_1cc);
    auStack_1cc[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_1cc);
      auStack_1cc[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_1cc);
      }
    }
  }
  uVar7 = (ulong)Level;
  auStack_1cc[0] = (&Swing_Setting1)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_1cc);
    uVar7 = (ulong)Level;
  }
  auStack_1cc[0] = (&Swing_Setting2)[uVar7];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_1cc);
    auStack_1cc[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_1cc);
      auStack_1cc[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_1cc);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_1cc[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_1c8) {
    return;
  }
  __stack_chk_fail();
  pcStack_1e8 = PCR_Status;
  uStack_1e0 = 0xffffff800a0d6000;
  uStack_1d8 = 0xffffff800a2b0000;
  lStack_1f8 = ___stack_chk_guard;
  uStack_218 = CONCAT11(uStack_218._1_1_,0xd0);
  pppplStack_1f0 = (long ****)&ppppuStack_1c0;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_218), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_218 = *(undefined2 *)(_g_client + 2);
      auStack_21c[0] = 0x87;
      puStack_210 = auStack_21c;
      uStack_216 = 0x10000;
      uStack_206 = 0x10001;
      uStack_208 = uStack_218;
      puStack_200 = abStack_220;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_218,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_220[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar5 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar5 = 0xffffff800999f768;
  }
  printk(uVar5);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_1f8) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar5 = gpio_to_desc();
    gpiod_set_raw_value(uVar5,0);
    msleep(100);
    uVar5 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar5,1);
    msleep(100);
  }
  return;
}


//==== LT8911EX_link_train @ ffffff80087a5d60 body=[[ffffff80087a5d60, ffffff80087a5d60]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EX_link_train(void)

{
  uint uVar1;
  undefined8 uVar2;
  ulong uVar3;
  ulong uVar4;
  char cVar5;
  byte abStack_1c0 [4];
  undefined1 auStack_1bc [4];
  undefined2 uStack_1b8;
  undefined4 uStack_1b6;
  undefined1 *puStack_1b0;
  undefined2 uStack_1a8;
  undefined4 uStack_1a6;
  undefined1 *puStack_1a0;
  long lStack_198;
  undefined1 ****ppppuStack_190;
  code *pcStack_188;
  undefined8 uStack_180;
  undefined8 uStack_178;
  undefined1 auStack_16c [4];
  long lStack_168;
  undefined1 ***pppuStack_160;
  code *pcStack_158;
  undefined8 uStack_150;
  ulong uStack_148;
  undefined8 uStack_140;
  ulong uStack_138;
  byte abStack_130 [4];
  undefined1 auStack_12c [4];
  undefined2 uStack_128;
  undefined4 uStack_126;
  undefined1 *puStack_120;
  short sStack_118;
  undefined4 uStack_116;
  undefined1 *puStack_110;
  long lStack_108;
  undefined1 **ppuStack_100;
  undefined8 uStack_f8;
  undefined8 uStack_f0;
  undefined8 uStack_e8;
  undefined8 uStack_e0;
  undefined8 uStack_d8;
  byte abStack_d0 [4];
  undefined1 auStack_cc [4];
  undefined2 uStack_c8;
  undefined4 uStack_c6;
  undefined1 *puStack_c0;
  undefined2 uStack_b8;
  undefined4 uStack_b6;
  undefined1 *puStack_b0;
  long lStack_a8;
  undefined1 *puStack_a0;
  code *pcStack_98;
  undefined1 auStack_3c [4];
  undefined8 uStack_38;
  
  uStack_38 = ___stack_chk_guard;
  auStack_3c[0] = 0x85;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_3c);
  }
  if (ScrambleMode == '\0') {
    auStack_3c[0] = 2;
  }
  else {
    auStack_3c[0] = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,auStack_3c);
  }
  auStack_3c[0] = 0xac;
  if (_g_client == 0) {
LAB_ffffff80087a5fec:
    auStack_3c[0] = 0xc5;
  }
  else {
    i2c_write(_g_client,0xff,auStack_3c);
    auStack_3c[0] = 0x60;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_3c);
    auStack_3c[0] = 0xa6;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_3c);
    auStack_3c[0] = 0;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x2a,auStack_3c);
    auStack_3c[0] = 0x81;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_3c);
    auStack_3c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_3c);
    auStack_3c[0] = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,7,auStack_3c);
    auStack_3c[0] = 0xfc;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_3c);
    auStack_3c[0] = 0xfe;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,10,auStack_3c);
    auStack_3c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_3c);
    auStack_3c[0] = 2;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0x1a,auStack_3c);
    auStack_3c[0] = 0xac;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xff,auStack_3c);
    auStack_3c[0] = 100;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0,auStack_3c);
    auStack_3c[0] = 10;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,1,auStack_3c);
    auStack_3c[0] = 0x85;
    if (_g_client == 0) goto LAB_ffffff80087a5fec;
    i2c_write(_g_client,0xc,auStack_3c);
    auStack_3c[0] = 0xc5;
    if (_g_client != 0) {
      i2c_write(_g_client,0xc,auStack_3c);
    }
  }
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  __stack_chk_fail();
  pcStack_98 = LT8911EX_link_train_result;
  lStack_a8 = ___stack_chk_guard;
  uStack_c8 = CONCAT11(uStack_c8._1_1_,0xac);
  puStack_a0 = auStack_3c + 0xc;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_c8);
  }
  cVar5 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_c8 = *(undefined2 *)(_g_client + 2);
      auStack_cc[0] = 0x82;
      uStack_c6 = 0x10000;
      uStack_b6 = 0x10001;
      puStack_c0 = auStack_cc;
      uStack_b8 = uStack_c8;
      puStack_b0 = abStack_d0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_c8,2);
      if ((int)uVar1 < 0) {
        if (0 < (int)uVar1) goto LAB_ffffff80087a6130;
      }
      else {
        uVar1 = (uint)abStack_d0[0];
        if (abStack_d0[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar1 >> 5 & 1) != 0) {
            uVar2 = 0xffffff800999f6c5;
            if ((uVar1 & 0x1f) != 0x1e) {
              uVar2 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar2);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_c8 = *(undefined2 *)(_g_client + 2);
                auStack_cc[0] = 0x83;
                puStack_c0 = auStack_cc;
                uStack_c6 = 0x10000;
                uStack_b6 = 0x10001;
                uStack_b8 = uStack_c8;
                puStack_b0 = abStack_d0;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_c8,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_d0[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar1);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_c8 = *(undefined2 *)(_g_client + 2);
                auStack_cc[0] = 0x84;
                puStack_c0 = auStack_cc;
                uStack_c6 = 0x10000;
                uStack_b6 = 0x10001;
                uStack_b8 = uStack_c8;
                puStack_b0 = abStack_d0;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_c8,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_d0[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar1);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar5 = cVar5 + '\x01';
  } while (cVar5 != '\n');
  if (___stack_chk_guard == lStack_a8) {
    return;
  }
  __stack_chk_fail();
  uStack_f8 = 0xffffff80087a629c;
  uStack_f0 = 0xffffff800a0d6000;
  uStack_e8 = 0xffffff800a2b0000;
  uStack_e0 = 0xffffff800999f727;
  uStack_d8 = 100;
  lStack_108 = ___stack_chk_guard;
  uStack_128._0_1_ = 0x85;
  ppuStack_100 = &puStack_a0;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_128);
  }
  if (ScrambleMode == '\0') {
    uStack_128._0_1_ = 2;
  }
  else {
    uStack_128._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_128);
  }
  uStack_128._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_128._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_128);
    uStack_128._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_128);
    uStack_128._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_128);
    }
  }
  msleep(0x32);
  uStack_128 = CONCAT11(uStack_128._1_1_,0x85);
  if (_g_client == 0) {
    uVar4 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_128);
    if (_g_client == 0) {
      uVar4 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_128 = *(short *)(_g_client + 2);
        auStack_12c[0] = 0x76;
        puStack_120 = auStack_12c;
        uStack_126 = 0x10000;
        uStack_116 = 0x10001;
        sStack_118 = uStack_128;
        puStack_110 = abStack_130;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_130[0];
        }
      }
      uVar4 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_128 = *(short *)(_g_client + 2);
          auStack_12c[0] = 0x77;
          puStack_120 = auStack_12c;
          uStack_126 = 0x10000;
          uStack_116 = 0x10001;
          sStack_118 = uStack_128;
          puStack_110 = abStack_130;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_130[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar4;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar4 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_128._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_128 = CONCAT11(uStack_128._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_128);
        uStack_128._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_128);
        uStack_128._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_128);
        uStack_128._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_128);
        uStack_128 = CONCAT11(uStack_128._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_128);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_128._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_128 = (ushort)uStack_128._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_128);
      uStack_128 = CONCAT11(uStack_128._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_128);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_128 = CONCAT11(uStack_128._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_128), _g_client == 0)) {
    uVar3 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_128 = *(short *)(_g_client + 2);
      auStack_12c[0] = 0x87;
      puStack_120 = auStack_12c;
      uStack_126 = 0x10000;
      uStack_116 = 0x10001;
      sStack_118 = uStack_128;
      puStack_110 = abStack_130;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_128,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_130[0];
      }
    }
    uVar3 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar3);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar3 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_108) {
    return;
  }
  __stack_chk_fail();
  pcStack_158 = LT8911EX_TxSwingPreSet;
  uStack_150 = 0xffffff800a0d6000;
  uStack_140 = 0xffffff800999f762;
  lStack_168 = ___stack_chk_guard;
  auStack_16c[0] = 0x82;
  pppuStack_160 = &ppuStack_100;
  uStack_148 = uVar4;
  uStack_138 = uVar3;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_16c);
  }
  uVar4 = (ulong)Level;
  auStack_16c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_16c);
    uVar4 = (ulong)Level;
  }
  auStack_16c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_16c);
    auStack_16c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_16c);
      auStack_16c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_16c);
      }
    }
  }
  uVar4 = (ulong)Level;
  auStack_16c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_16c);
    uVar4 = (ulong)Level;
  }
  auStack_16c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_16c);
    auStack_16c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_16c);
      auStack_16c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_16c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_16c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_168) {
    return;
  }
  __stack_chk_fail();
  pcStack_188 = PCR_Status;
  uStack_180 = 0xffffff800a0d6000;
  uStack_178 = 0xffffff800a2b0000;
  lStack_198 = ___stack_chk_guard;
  uStack_1b8 = CONCAT11(uStack_1b8._1_1_,0xd0);
  ppppuStack_190 = &pppuStack_160;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_1b8), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_1b8 = *(undefined2 *)(_g_client + 2);
      auStack_1bc[0] = 0x87;
      puStack_1b0 = auStack_1bc;
      uStack_1b6 = 0x10000;
      uStack_1a6 = 0x10001;
      uStack_1a8 = uStack_1b8;
      puStack_1a0 = abStack_1c0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_1b8,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_1c0[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_198) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar2 = gpio_to_desc();
    gpiod_set_raw_value(uVar2,0);
    msleep(100);
    uVar2 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar2,1);
    msleep(100);
  }
  return;
}


//==== LT8911EX_link_train_result @ ffffff80087a6028 body=[[ffffff80087a6028, ffffff80087a6028]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EX_link_train_result(void)

{
  uint uVar1;
  undefined8 uVar2;
  ulong uVar3;
  ulong uVar4;
  char cVar5;
  byte abStack_180 [4];
  undefined1 auStack_17c [4];
  undefined2 uStack_178;
  undefined4 uStack_176;
  undefined1 *puStack_170;
  undefined2 uStack_168;
  undefined4 uStack_166;
  undefined1 *puStack_160;
  long lStack_158;
  undefined1 ***pppuStack_150;
  code *pcStack_148;
  undefined8 uStack_140;
  undefined8 uStack_138;
  undefined1 auStack_12c [4];
  long lStack_128;
  undefined1 **ppuStack_120;
  code *pcStack_118;
  undefined8 uStack_110;
  ulong uStack_108;
  undefined8 uStack_100;
  ulong uStack_f8;
  byte abStack_f0 [4];
  undefined1 auStack_ec [4];
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  short sStack_d8;
  undefined4 uStack_d6;
  undefined1 *puStack_d0;
  long lStack_c8;
  undefined1 *puStack_c0;
  undefined8 uStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  undefined2 uStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  undefined8 uStack_68;
  
  uStack_68 = ___stack_chk_guard;
  uStack_88 = CONCAT11(uStack_88._1_1_,0xac);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_88);
  }
  cVar5 = '\0';
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_88 = *(undefined2 *)(_g_client + 2);
      auStack_8c[0] = 0x82;
      uStack_86 = 0x10000;
      uStack_76 = 0x10001;
      puStack_80 = auStack_8c;
      uStack_78 = uStack_88;
      puStack_70 = abStack_90;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
      if ((int)uVar1 < 0) {
        if (0 < (int)uVar1) goto LAB_ffffff80087a6130;
      }
      else {
        uVar1 = (uint)abStack_90[0];
        if (abStack_90[0] != 0) {
LAB_ffffff80087a6130:
          if ((uVar1 >> 5 & 1) != 0) {
            uVar2 = 0xffffff800999f6c5;
            if ((uVar1 & 0x1f) != 0x1e) {
              uVar2 = 0xffffff800999f6e3;
            }
            printk(0xffffff800999f5d1,uVar2);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_88 = *(undefined2 *)(_g_client + 2);
                auStack_8c[0] = 0x83;
                puStack_80 = auStack_8c;
                uStack_86 = 0x10000;
                uStack_76 = 0x10001;
                uStack_78 = uStack_88;
                puStack_70 = abStack_90;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_90[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar1);
            if (_g_client == 0) {
              uVar1 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar1 = 0xffffffff;
              }
              else {
                uStack_88 = *(undefined2 *)(_g_client + 2);
                auStack_8c[0] = 0x84;
                puStack_80 = auStack_8c;
                uStack_86 = 0x10000;
                uStack_76 = 0x10001;
                uStack_78 = uStack_88;
                puStack_70 = abStack_90;
                uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
                if (-1 < (int)uVar1) {
                  uVar1 = (uint)abStack_90[0];
                }
              }
              uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f712,uVar1);
            break;
          }
        }
      }
    }
    printk(0xffffff800999f727);
    msleep(100);
    cVar5 = cVar5 + '\x01';
  } while (cVar5 != '\n');
  if (___stack_chk_guard == uStack_68) {
    return;
  }
  __stack_chk_fail();
  uStack_b8 = 0xffffff80087a629c;
  uStack_b0 = 0xffffff800a0d6000;
  uStack_a8 = 0xffffff800a2b0000;
  uStack_a0 = 0xffffff800999f727;
  uStack_98 = 100;
  lStack_c8 = ___stack_chk_guard;
  uStack_e8._0_1_ = 0x85;
  puStack_c0 = auStack_8c + 0x2c;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_e8);
  }
  if (ScrambleMode == '\0') {
    uStack_e8._0_1_ = 2;
  }
  else {
    uStack_e8._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_e8);
  }
  uStack_e8._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_e8._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_e8);
    uStack_e8._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_e8);
    uStack_e8._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_e8);
    }
  }
  msleep(0x32);
  uStack_e8 = CONCAT11(uStack_e8._1_1_,0x85);
  if (_g_client == 0) {
    uVar4 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_e8);
    if (_g_client == 0) {
      uVar4 = 0;
      uVar1 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_e8 = *(short *)(_g_client + 2);
        auStack_ec[0] = 0x76;
        puStack_e0 = auStack_ec;
        uStack_e6 = 0x10000;
        uStack_d6 = 0x10001;
        sStack_d8 = uStack_e8;
        puStack_d0 = abStack_f0;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_f0[0];
        }
      }
      uVar4 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_e8 = *(short *)(_g_client + 2);
          auStack_ec[0] = 0x77;
          puStack_e0 = auStack_ec;
          uStack_e6 = 0x10000;
          uStack_d6 = 0x10001;
          sStack_d8 = uStack_e8;
          puStack_d0 = abStack_f0;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_f0[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar4;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar4 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_e8._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_e8 = CONCAT11(uStack_e8._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_e8);
        uStack_e8._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_e8);
        uStack_e8._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_e8);
        uStack_e8._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_e8);
        uStack_e8 = CONCAT11(uStack_e8._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_e8);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_e8._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_e8 = (ushort)uStack_e8._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_e8);
      uStack_e8 = CONCAT11(uStack_e8._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_e8);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_e8 = CONCAT11(uStack_e8._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_e8), _g_client == 0)) {
    uVar3 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_e8 = *(short *)(_g_client + 2);
      auStack_ec[0] = 0x87;
      puStack_e0 = auStack_ec;
      uStack_e6 = 0x10000;
      uStack_d6 = 0x10001;
      sStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_f0[0];
      }
    }
    uVar3 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar3);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar3 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_c8) {
    return;
  }
  __stack_chk_fail();
  pcStack_118 = LT8911EX_TxSwingPreSet;
  uStack_110 = 0xffffff800a0d6000;
  uStack_100 = 0xffffff800999f762;
  lStack_128 = ___stack_chk_guard;
  auStack_12c[0] = 0x82;
  ppuStack_120 = &puStack_c0;
  uStack_108 = uVar4;
  uStack_f8 = uVar3;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_12c);
  }
  uVar4 = (ulong)Level;
  auStack_12c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_12c);
    uVar4 = (ulong)Level;
  }
  auStack_12c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_12c);
    auStack_12c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_12c);
      auStack_12c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_12c);
      }
    }
  }
  uVar4 = (ulong)Level;
  auStack_12c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_12c);
    uVar4 = (ulong)Level;
  }
  auStack_12c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_12c);
    auStack_12c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_12c);
      auStack_12c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_12c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_12c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_128) {
    return;
  }
  __stack_chk_fail();
  pcStack_148 = PCR_Status;
  uStack_140 = 0xffffff800a0d6000;
  uStack_138 = 0xffffff800a2b0000;
  lStack_158 = ___stack_chk_guard;
  uStack_178 = CONCAT11(uStack_178._1_1_,0xd0);
  pppuStack_150 = &ppuStack_120;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_178), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_178 = *(undefined2 *)(_g_client + 2);
      auStack_17c[0] = 0x87;
      puStack_170 = auStack_17c;
      uStack_176 = 0x10000;
      uStack_166 = 0x10001;
      uStack_168 = uStack_178;
      puStack_160 = abStack_180;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_178,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_180[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_158) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar2 = gpio_to_desc();
    gpiod_set_raw_value(uVar2,0);
    msleep(100);
    uVar2 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar2,1);
    msleep(100);
  }
  return;
}


//==== LT8911EXB_MainLoop @ ffffff80087a62a0 body=[[ffffff80087a62a0, ffffff80087a62a0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EXB_MainLoop(void)

{
  uint uVar1;
  undefined8 uVar2;
  ulong uVar3;
  ulong uVar4;
  undefined8 unaff_x22;
  byte abStack_f0 [4];
  undefined1 auStack_ec [4];
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  undefined2 uStack_d8;
  undefined4 uStack_d6;
  undefined1 *puStack_d0;
  long lStack_c8;
  undefined1 **ppuStack_c0;
  code *pcStack_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined1 auStack_9c [4];
  long lStack_98;
  undefined1 *puStack_90;
  code *pcStack_88;
  undefined8 uStack_80;
  ulong uStack_78;
  undefined8 uStack_70;
  ulong uStack_68;
  byte abStack_60 [4];
  undefined1 auStack_5c [4];
  undefined2 uStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  short sStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined8 uStack_38;
  
  uStack_38 = ___stack_chk_guard;
  uStack_58._0_1_ = 0x85;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_58);
  }
  if (ScrambleMode == '\0') {
    uStack_58._0_1_ = 2;
  }
  else {
    uStack_58._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_58);
  }
  uStack_58._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6360:
    uStack_58._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    uStack_58._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6360;
    i2c_write(_g_client,9,&uStack_58);
    uStack_58._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_58);
    }
  }
  msleep(0x32);
  uStack_58 = CONCAT11(uStack_58._1_1_,0x85);
  if (_g_client == 0) {
    uVar4 = 0;
    uVar1 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_58);
    if (_g_client == 0) {
      uVar4 = 0;
      uVar1 = 0;
    }
    else {
      unaff_x22 = 0xffffff800a0d6000;
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_58 = *(short *)(_g_client + 2);
        auStack_5c[0] = 0x76;
        puStack_50 = auStack_5c;
        uStack_56 = 0x10000;
        uStack_46 = 0x10001;
        sStack_48 = uStack_58;
        puStack_40 = abStack_60;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_60[0];
        }
      }
      uVar4 = (ulong)((uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU) & 0xff) << 8);
      uVar1 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar1 = 0xffffffff;
        }
        else {
          uStack_58 = *(short *)(_g_client + 2);
          auStack_5c[0] = 0x77;
          puStack_50 = auStack_5c;
          uStack_56 = 0x10000;
          uStack_46 = 0x10001;
          sStack_48 = uStack_58;
          puStack_40 = abStack_60;
          uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
          if (-1 < (int)uVar1) {
            uVar1 = (uint)abStack_60[0];
          }
        }
        uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar1 = uVar1 | (uint)uVar4;
  if ((*(int *)(_MIPI_Timing + 0x24) + -5 < (int)uVar1) &&
     ((int)uVar1 < *(int *)(_MIPI_Timing + 0x24) + 5)) {
    uVar4 = 0xffffff800a2b0000;
    if (flag_mipi_on == '\0') {
      uStack_58._0_1_ = 0x81;
      if (_g_client == 0) {
LAB_ffffff80087a65a8:
        uStack_58 = CONCAT11(uStack_58._1_1_,0x88);
      }
      else {
        i2c_write(_g_client,0xff,&uStack_58);
        uStack_58._0_1_ = 0x7b;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_58);
        uStack_58._0_1_ = 0xff;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,3,&uStack_58);
        uStack_58._0_1_ = 0xa8;
        if (_g_client == 0) goto LAB_ffffff80087a65a8;
        i2c_write(_g_client,0xff,&uStack_58);
        uStack_58 = CONCAT11(uStack_58._1_1_,0x88);
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,&uStack_58);
        }
      }
      flag_mipi_on = '\x01';
      printk(0xffffff800999f742);
    }
  }
  else {
    uStack_58._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_58 = (ushort)uStack_58._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_58);
      uStack_58 = CONCAT11(uStack_58._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_58);
      }
    }
    flag_mipi_on = '\0';
  }
  uStack_58 = CONCAT11(uStack_58._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_58), _g_client == 0)) {
    uVar3 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_58 = *(short *)(_g_client + 2);
      auStack_5c[0] = 0x87;
      puStack_50 = auStack_5c;
      uStack_56 = 0x10000;
      uStack_46 = 0x10001;
      sStack_48 = uStack_58;
      puStack_40 = abStack_60;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_58,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_60[0];
      }
    }
    uVar3 = (ulong)(uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU));
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar3);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar3 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  __stack_chk_fail();
  pcStack_88 = LT8911EX_TxSwingPreSet;
  uStack_70 = 0xffffff800999f762;
  lStack_98 = ___stack_chk_guard;
  auStack_9c[0] = 0x82;
  puStack_90 = auStack_5c + 0x2c;
  uStack_80 = unaff_x22;
  uStack_78 = uVar4;
  uStack_68 = uVar3;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_9c);
  }
  uVar4 = (ulong)Level;
  auStack_9c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_9c);
    uVar4 = (ulong)Level;
  }
  auStack_9c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_9c);
    auStack_9c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_9c);
      auStack_9c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_9c);
      }
    }
  }
  uVar4 = (ulong)Level;
  auStack_9c[0] = (&Swing_Setting1)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_9c);
    uVar4 = (ulong)Level;
  }
  auStack_9c[0] = (&Swing_Setting2)[uVar4];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_9c);
    auStack_9c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_9c);
      auStack_9c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_9c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_9c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == lStack_98) {
    return;
  }
  __stack_chk_fail();
  pcStack_b8 = PCR_Status;
  uStack_b0 = 0xffffff800a0d6000;
  uStack_a8 = 0xffffff800a2b0000;
  lStack_c8 = ___stack_chk_guard;
  uStack_e8 = CONCAT11(uStack_e8._1_1_,0xd0);
  ppuStack_c0 = &puStack_90;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_e8), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_e8 = *(undefined2 *)(_g_client + 2);
      auStack_ec[0] = 0x87;
      puStack_e0 = auStack_ec;
      uStack_e6 = 0x10000;
      uStack_d6 = 0x10001;
      uStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_f0[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_c8) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar2 = gpio_to_desc();
    gpiod_set_raw_value(uVar2,0);
    msleep(100);
    uVar2 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar2,1);
    msleep(100);
  }
  return;
}


//==== LT8911EX_TxSwingPreSet @ ffffff80087a66d8 body=[[ffffff80087a66d8, ffffff80087a66d8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void LT8911EX_TxSwingPreSet(void)

{
  uint uVar1;
  undefined8 uVar2;
  ulong uVar3;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  undefined2 uStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  long lStack_68;
  undefined1 *puStack_60;
  code *pcStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  undefined1 auStack_3c [4];
  undefined8 uStack_38;
  
  uStack_38 = ___stack_chk_guard;
  auStack_3c[0] = 0x82;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_3c);
  }
  uVar3 = (ulong)Level;
  auStack_3c[0] = (&Swing_Setting1)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x22,auStack_3c);
    uVar3 = (ulong)Level;
  }
  auStack_3c[0] = (&Swing_Setting2)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x23,auStack_3c);
    auStack_3c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x24,auStack_3c);
      auStack_3c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x25,auStack_3c);
      }
    }
  }
  uVar3 = (ulong)Level;
  auStack_3c[0] = (&Swing_Setting1)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x26,auStack_3c);
    uVar3 = (ulong)Level;
  }
  auStack_3c[0] = (&Swing_Setting2)[uVar3];
  if (_g_client != 0) {
    i2c_write(_g_client,0x27,auStack_3c);
    auStack_3c[0] = 0x80;
    if (_g_client != 0) {
      i2c_write(_g_client,0x28,auStack_3c);
      auStack_3c[0] = 0;
      if (_g_client != 0) {
        i2c_write(_g_client,0x29,auStack_3c);
      }
      goto LAB_ffffff80087a6824;
    }
  }
  auStack_3c[0] = 0;
LAB_ffffff80087a6824:
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  __stack_chk_fail();
  pcStack_58 = PCR_Status;
  uStack_50 = 0xffffff800a0d6000;
  uStack_48 = 0xffffff800a2b0000;
  lStack_68 = ___stack_chk_guard;
  uStack_88 = CONCAT11(uStack_88._1_1_,0xd0);
  puStack_60 = auStack_3c + 0xc;
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_88), _g_client == 0)) {
    uVar1 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar1 = 0xffffffff;
    }
    else {
      uStack_88 = *(undefined2 *)(_g_client + 2);
      auStack_8c[0] = 0x87;
      puStack_80 = auStack_8c;
      uStack_86 = 0x10000;
      uStack_76 = 0x10001;
      uStack_78 = uStack_88;
      puStack_70 = abStack_90;
      uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
      if (-1 < (int)uVar1) {
        uVar1 = (uint)abStack_90[0];
      }
    }
    uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_68) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar2 = gpio_to_desc();
    gpiod_set_raw_value(uVar2,0);
    msleep(100);
    uVar2 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar2,1);
    msleep(100);
  }
  return;
}


//==== PCR_Status @ ffffff80087a6850 body=[[ffffff80087a6850, ffffff80087a6850]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void PCR_Status(void)

{
  uint uVar1;
  undefined8 uVar2;
  byte abStack_50 [4];
  undefined1 auStack_4c [4];
  undefined2 uStack_48;
  undefined4 uStack_46;
  undefined1 *puStack_40;
  undefined2 uStack_38;
  undefined4 uStack_36;
  undefined1 *puStack_30;
  long lStack_28;
  
  lStack_28 = ___stack_chk_guard;
  uStack_48 = CONCAT11(uStack_48._1_1_,0xd0);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_48);
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_48 = *(undefined2 *)(_g_client + 2);
        auStack_4c[0] = 0x87;
        puStack_40 = auStack_4c;
        uStack_46 = 0x10000;
        uStack_36 = 0x10001;
        uStack_38 = uStack_48;
        puStack_30 = abStack_50;
        uVar1 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_48,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_50[0];
        }
      }
      uVar1 = uVar1 & ((int)uVar1 >> 0x1f ^ 0xffffffffU);
      goto LAB_ffffff80087a6900;
    }
  }
  uVar1 = 0;
LAB_ffffff80087a6900:
  printk(0xffffff800999f794);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar1);
  printk(0xffffff800999f762);
  uVar2 = 0xffffff800999f77d;
  if ((uVar1 & 0x10) != 0) {
    uVar2 = 0xffffff800999f768;
  }
  printk(uVar2);
  printk(0xffffff800999f762);
  if (___stack_chk_guard == lStack_28) {
    return;
  }
  __stack_chk_fail();
  if (-1 < _chip_reset_gpio) {
    uVar2 = gpio_to_desc();
    gpiod_set_raw_value(uVar2,0);
    msleep(100);
    uVar2 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar2,1);
    msleep(100);
  }
  return;
}


//==== Reset_LT8911EXB @ ffffff80087a6980 body=[[ffffff80087a6980, ffffff80087a6980]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Reset_LT8911EXB(void)

{
  undefined8 uVar1;
  
  if (-1 < _chip_reset_gpio) {
    uVar1 = gpio_to_desc();
    gpiod_set_raw_value(uVar1,0);
    msleep(100);
    uVar1 = gpio_to_desc(_chip_reset_gpio);
    gpiod_set_raw_value(uVar1,1);
    msleep(100);
  }
  return;
}


//==== LT8911_MainLoop @ ffffff80087a69d8 body=[[ffffff80087a69d8, ffffff80087a69d8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong LT8911_MainLoop(void)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  ulong uVar4;
  long lVar5;
  uint uVar6;
  int iVar7;
  byte abStack_190 [4];
  undefined1 auStack_18c [4];
  undefined2 uStack_188;
  undefined4 uStack_186;
  undefined1 *puStack_180;
  undefined2 uStack_178;
  undefined4 uStack_176;
  undefined1 *puStack_170;
  long lStack_168;
  undefined1 **ppuStack_160;
  undefined8 uStack_158;
  undefined8 uStack_150;
  undefined1 *puStack_148;
  undefined8 uStack_140;
  undefined8 uStack_138;
  undefined8 uStack_130;
  ulong uStack_128;
  undefined1 *puStack_120;
  undefined8 uStack_118;
  undefined8 uStack_110;
  undefined8 uStack_108;
  byte abStack_100 [4];
  undefined1 auStack_fc [4];
  undefined2 uStack_f8;
  undefined4 uStack_f6;
  undefined1 *puStack_f0;
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  long lStack_d8;
  undefined1 *puStack_d0;
  code *pcStack_c8;
  byte abStack_70 [4];
  undefined1 auStack_6c [4];
  undefined2 uStack_68;
  undefined4 uStack_66;
  undefined1 *puStack_60;
  short sStack_58;
  undefined4 uStack_56;
  undefined1 *puStack_50;
  undefined8 uStack_48;
  
  uStack_48 = ___stack_chk_guard;
  uStack_68._0_1_ = 0x85;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_68);
  }
  if (ScrambleMode == '\0') {
    uStack_68._0_1_ = 2;
  }
  else {
    uStack_68._0_1_ = 0x82;
  }
  if (_g_client != 0) {
    i2c_write(_g_client,0xa1,&uStack_68);
  }
  uStack_68._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6a9c:
    uStack_68._0_1_ = 0xfd;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_68);
    uStack_68._0_1_ = 0x7d;
    if (_g_client == 0) goto LAB_ffffff80087a6a9c;
    i2c_write(_g_client,9,&uStack_68);
    uStack_68._0_1_ = 0xfd;
    if (_g_client != 0) {
      i2c_write(_g_client,9,&uStack_68);
    }
  }
  msleep(0x32);
  uStack_68 = CONCAT11(uStack_68._1_1_,0xd0);
  if (_g_client == 0) {
    uVar6 = 0;
    uVar2 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_68);
    if (_g_client == 0) {
      uVar6 = 0;
      uVar2 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_68 = *(short *)(_g_client + 2);
        auStack_6c[0] = 0x82;
        puStack_60 = auStack_6c;
        uStack_66 = 0x10000;
        uStack_56 = 0x10001;
        sStack_58 = uStack_68;
        puStack_50 = abStack_70;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_70[0];
        }
      }
      uVar6 = (uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU)) << 8;
      uVar2 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar2 = 0xffffffff;
        }
        else {
          uStack_68 = *(short *)(_g_client + 2);
          auStack_6c[0] = 0x83;
          puStack_60 = auStack_6c;
          uStack_66 = 0x10000;
          uStack_56 = 0x10001;
          sStack_58 = uStack_68;
          puStack_50 = abStack_70;
          uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
          if (-1 < (int)uVar2) {
            uVar2 = (uint)abStack_70[0];
          }
        }
        uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  printk(0xffffff800999f7a5);
  printk(0xffffff800999f5cc,(ulong)((uVar2 | uVar6) & 0xffff) / 3);
  printk(0xffffff800999f762);
  if (_g_client == 0) {
    uVar6 = 0;
    uVar2 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar2 = 0xffffffff;
    }
    else {
      uStack_68 = *(short *)(_g_client + 2);
      auStack_6c[0] = 0x85;
      uStack_66 = 0x10000;
      puStack_60 = auStack_6c;
      uStack_56 = 0x10001;
      sStack_58 = uStack_68;
      puStack_50 = abStack_70;
      uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
      if (-1 < (int)uVar2) {
        uVar2 = (uint)abStack_70[0];
      }
    }
    uVar6 = (uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
    uVar2 = 0;
    if (_g_client != 0) {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_68 = *(short *)(_g_client + 2);
        auStack_6c[0] = 0x86;
        puStack_60 = auStack_6c;
        uStack_66 = 0x10000;
        uStack_56 = 0x10001;
        sStack_58 = uStack_68;
        puStack_50 = abStack_70;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_70[0];
        }
      }
      uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
    }
  }
  printk(0xffffff800999f7c0);
  printk(0xffffff800999f5cc,uVar2 | uVar6);
  printk(0xffffff800999f762);
  uStack_68 = CONCAT11(uStack_68._1_1_,0x85);
  if (_g_client == 0) {
    uVar6 = 0;
    uVar2 = 0;
  }
  else {
    i2c_write(_g_client,0xff,&uStack_68);
    if (_g_client == 0) {
      uVar6 = 0;
      uVar2 = 0;
    }
    else {
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_68 = *(short *)(_g_client + 2);
        auStack_6c[0] = 0x76;
        puStack_60 = auStack_6c;
        uStack_66 = 0x10000;
        uStack_56 = 0x10001;
        sStack_58 = uStack_68;
        puStack_50 = abStack_70;
        uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_70[0];
        }
      }
      uVar6 = (uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU) & 0xff) << 8;
      uVar2 = 0;
      if (_g_client != 0) {
        if (_lt8911exb_active == 0) {
          uVar2 = 0xffffffff;
        }
        else {
          uStack_68 = *(short *)(_g_client + 2);
          auStack_6c[0] = 0x77;
          puStack_60 = auStack_6c;
          uStack_66 = 0x10000;
          uStack_56 = 0x10001;
          sStack_58 = uStack_68;
          puStack_50 = abStack_70;
          uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
          if (-1 < (int)uVar2) {
            uVar2 = (uint)abStack_70[0];
          }
        }
        uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
      }
    }
  }
  uVar2 = uVar2 | uVar6;
  printk(0xffffff800999f667);
  printk(0xffffff800999f5cc,uVar2);
  printk(0xffffff800999f762);
  if (((int)uVar2 <= *(int *)(_MIPI_Timing + 0x24) + -5) ||
     (*(int *)(_MIPI_Timing + 0x24) + 5 <= (int)uVar2)) {
    uStack_68._0_1_ = 0xa8;
    if (_g_client == 0) {
      uStack_68 = (ushort)uStack_68._1_1_ << 8;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_68);
      uStack_68 = CONCAT11(uStack_68._1_1_,0x8c);
      if (_g_client != 0) {
        i2c_write(_g_client,0x2d,&uStack_68);
      }
    }
    flag_mipi_on = '\0';
    goto LAB_ffffff80087a6f70;
  }
  if (flag_mipi_on != '\0') goto LAB_ffffff80087a6f70;
  uStack_68._0_1_ = 0x81;
  if (_g_client == 0) {
LAB_ffffff80087a6f54:
    uStack_68 = CONCAT11(uStack_68._1_1_,0x88);
  }
  else {
    i2c_write(_g_client,0xff,&uStack_68);
    uStack_68._0_1_ = 0x7b;
    if (_g_client == 0) goto LAB_ffffff80087a6f54;
    i2c_write(_g_client,3,&uStack_68);
    uStack_68._0_1_ = 0xff;
    if (_g_client == 0) goto LAB_ffffff80087a6f54;
    i2c_write(_g_client,3,&uStack_68);
    uStack_68._0_1_ = 0xa8;
    if (_g_client == 0) goto LAB_ffffff80087a6f54;
    i2c_write(_g_client,0xff,&uStack_68);
    uStack_68 = CONCAT11(uStack_68._1_1_,0x88);
    if (_g_client != 0) {
      i2c_write(_g_client,0x2d,&uStack_68);
    }
  }
  flag_mipi_on = '\x01';
  printk(0xffffff800999f742);
LAB_ffffff80087a6f70:
  uStack_68 = CONCAT11(uStack_68._1_1_,0xd0);
  if ((_g_client == 0) || (i2c_write(_g_client,0xff,&uStack_68), _g_client == 0)) {
    uVar2 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar2 = 0xffffffff;
    }
    else {
      uStack_68 = *(short *)(_g_client + 2);
      auStack_6c[0] = 0x87;
      puStack_60 = auStack_6c;
      uStack_66 = 0x10000;
      uStack_56 = 0x10001;
      sStack_58 = uStack_68;
      puStack_50 = abStack_70;
      uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_68,2);
      if (-1 < (int)uVar2) {
        uVar2 = (uint)abStack_70[0];
      }
    }
    uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
  }
  printk(0xffffff800999f750);
  printk(0xffffff800999f5d1,0xffffff8009990049,uVar2);
  printk(0xffffff800999f762);
  uVar1 = 0xffffff800999f77d;
  if ((uVar2 & 0x10) != 0) {
    uVar1 = 0xffffff800999f768;
  }
  printk(uVar1);
  uVar3 = printk(0xffffff800999f762);
  if (___stack_chk_guard == uStack_48) {
    return uVar3;
  }
  __stack_chk_fail();
  pcStack_c8 = LT8911EXB_LinkTrainResultCheck;
  lStack_d8 = ___stack_chk_guard;
  uStack_f8 = CONCAT11(uStack_f8._1_1_,0xac);
  puStack_d0 = auStack_6c + 0x2c;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_f8);
  }
  uVar3 = 0;
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_f8 = *(undefined2 *)(_g_client + 2);
      auStack_fc[0] = 0x82;
      uStack_f6 = 0x10000;
      uStack_e6 = 0x10001;
      puStack_f0 = auStack_fc;
      uStack_e8 = uStack_f8;
      puStack_e0 = abStack_100;
      uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_f8,2);
      if ((int)uVar2 < 0) {
        if (0 < (int)uVar2) goto LAB_ffffff80087a7100;
      }
      else {
        uVar2 = (uint)abStack_100[0];
        if (abStack_100[0] != 0) {
LAB_ffffff80087a7100:
          if ((uVar2 >> 5 & 1) != 0) {
            if ((uVar2 & 0x1f) == 0x1e) {
              printk(0xffffff800999f5d1,0xffffff800999f7cd);
            }
            else {
              printk(0xffffff800999f5d1,0xffffff800999f7ea);
              uStack_f8._0_1_ = 0xac;
              if (_g_client == 0) {
LAB_ffffff80087a724c:
                uStack_f8._0_1_ = 0x81;
              }
              else {
                i2c_write(_g_client,0xff,&uStack_f8);
                uStack_f8._0_1_ = 0;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,0,&uStack_f8);
                uStack_f8._0_1_ = 10;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,1,&uStack_f8);
                uStack_f8._0_1_ = 0x80;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,0x14,&uStack_f8);
                uStack_f8._0_1_ = 0x81;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x14,&uStack_f8);
                }
              }
              msleep(0x32);
              uStack_f8._0_1_ = 0x84;
              if (_g_client != 0) {
                i2c_write(_g_client,0x14,&uStack_f8);
              }
              msleep(0x32);
              uStack_f8 = CONCAT11(uStack_f8._1_1_,0xc0);
              if (_g_client != 0) {
                i2c_write(_g_client,0x14,&uStack_f8);
              }
            }
            if (_g_client == 0) {
              uVar2 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar2 = 0xffffffff;
              }
              else {
                uStack_f8 = *(undefined2 *)(_g_client + 2);
                auStack_fc[0] = 0x83;
                puStack_f0 = auStack_fc;
                uStack_f6 = 0x10000;
                uStack_e6 = 0x10001;
                uStack_e8 = uStack_f8;
                puStack_e0 = abStack_100;
                uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_f8,2);
                if (-1 < (int)uVar2) {
                  uVar2 = (uint)abStack_100[0];
                }
              }
              uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar2);
            if (_g_client == 0) {
              uVar2 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar2 = 0xffffffff;
              }
              else {
                uStack_f8 = *(undefined2 *)(_g_client + 2);
                auStack_fc[0] = 0x84;
                puStack_f0 = auStack_fc;
                uStack_f6 = 0x10000;
                uStack_e6 = 0x10001;
                uStack_e8 = uStack_f8;
                puStack_e0 = abStack_100;
                uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_f8,2);
                if (-1 < (int)uVar2) {
                  uVar2 = (uint)abStack_100[0];
                }
              }
              uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
            }
            uVar4 = printk(0xffffff800999f5d1,0xffffff800999f712,uVar2);
            break;
          }
        }
      }
    }
    uVar4 = msleep(100);
    uVar2 = (int)uVar3 + 1;
    uVar3 = (ulong)uVar2;
  } while ((uVar2 & 0xff) != 10);
  if (___stack_chk_guard == lStack_d8) {
    return uVar4;
  }
  lVar5 = __stack_chk_fail();
  uStack_158 = 0xffffff80087a73dc;
  uStack_150 = 0x10001;
  uStack_140 = 0x10000;
  uStack_138 = 0x82;
  uStack_130 = 0xffffffff;
  uStack_118 = 0xffffff800a0d6000;
  uStack_110 = 0xffffff800a2b0000;
  uStack_108 = 100;
  lStack_168 = ___stack_chk_guard;
  ppuStack_160 = &puStack_d0;
  puStack_148 = auStack_fc;
  uStack_128 = uVar3;
  if (lVar5 == 0) {
    uStack_188._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_188._0_1_ = 0x7f;
      puStack_120 = abStack_100;
    }
    else {
      puStack_120 = abStack_100;
      i2c_write(_g_client,0xff,&uStack_188);
      uStack_188._0_1_ = 0x7f;
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_188);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    dev_err(0x20,0xffffff800999f8be,1,0xffffffff);
    msleep(0x14);
    uStack_188._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_188 = CONCAT11(uStack_188._1_1_,0x7f);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_188);
      uStack_188 = CONCAT11(uStack_188._1_1_,0x7f);
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_188);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    uVar3 = 0xffffffff;
    dev_err(0x20,0xffffff800999f8be,2,0xffffffff);
    msleep(0x14);
  }
  else {
    iVar7 = 1;
    puStack_120 = abStack_100;
    do {
      uStack_188._0_1_ = 0x81;
      if (_g_client == 0) {
        uStack_188 = CONCAT11(uStack_188._1_1_,0x7f);
        if (_lt8911exb_active == 0) goto LAB_ffffff80087a74c0;
LAB_ffffff80087a7474:
        uStack_188 = *(undefined2 *)(lVar5 + 2);
        auStack_18c[0] = 0;
        uStack_186 = 0x10000;
        uStack_176 = 0x10001;
        puStack_180 = auStack_18c;
        uStack_178 = uStack_188;
        puStack_170 = abStack_190;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar5 + 0x18),&uStack_188,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_190[0];
        }
      }
      else {
        i2c_write(_g_client,0xff,&uStack_188);
        uStack_188 = CONCAT11(uStack_188._1_1_,0x7f);
        if (_g_client != 0) {
          i2c_write(_g_client,8,&uStack_188);
        }
        if (_lt8911exb_active != 0) goto LAB_ffffff80087a7474;
LAB_ffffff80087a74c0:
        uVar2 = 0xffffffff;
      }
      printk(0xffffff800999f804,uVar2 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_188 = *(undefined2 *)(lVar5 + 2);
        uStack_186 = 0x10000;
        auStack_18c[0] = 1;
        uStack_176 = 0x10001;
        puStack_180 = auStack_18c;
        uStack_178 = uStack_188;
        puStack_170 = abStack_190;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar5 + 0x18),&uStack_188,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_190[0];
        }
      }
      printk(0xffffff800999f842,uVar2 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar3 = 0xffffffff;
      }
      else {
        uStack_188 = *(undefined2 *)(lVar5 + 2);
        uStack_186 = 0x10000;
        auStack_18c[0] = 2;
        uStack_176 = 0x10001;
        puStack_180 = auStack_18c;
        uStack_178 = uStack_188;
        puStack_170 = abStack_190;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar5 + 0x18),&uStack_188,2);
        if ((int)uVar2 < 0) {
          uVar3 = (ulong)uVar2;
        }
        else {
          uVar3 = (ulong)abStack_190[0];
        }
      }
      printk(0xffffff800999f880,(uint)uVar3 & 0xff);
      if (0 < (int)(uint)uVar3) {
        uVar3 = 0;
        break;
      }
      dev_err(lVar5 + 0x20,0xffffff800999f8be,iVar7,uVar3);
      msleep(0x14);
      iVar7 = iVar7 + 1;
    } while (iVar7 != 3);
  }
  if (___stack_chk_guard == lStack_168) {
    return uVar3;
  }
  __stack_chk_fail();
  _lt8911exb_active = 0;
  printk(0xffffff800999f8de);
  return 0;
}


//==== LT8911EXB_LinkTrainResultCheck @ ffffff80087a7080 body=[[ffffff80087a7080, ffffff80087a7080]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulong LT8911EXB_LinkTrainResultCheck(void)

{
  undefined1 *puVar1;
  uint uVar2;
  ulong uVar3;
  long lVar4;
  ulong uVar5;
  int iVar6;
  byte abStack_120 [4];
  undefined1 auStack_11c [4];
  undefined2 uStack_118;
  undefined4 uStack_116;
  undefined1 *puStack_110;
  undefined2 uStack_108;
  undefined4 uStack_106;
  undefined1 *puStack_100;
  long lStack_f8;
  undefined1 *puStack_f0;
  undefined8 uStack_e8;
  undefined8 uStack_e0;
  undefined1 *puStack_d8;
  undefined8 uStack_d0;
  undefined8 uStack_c8;
  undefined8 uStack_c0;
  ulong uStack_b8;
  undefined1 *puStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 uStack_98;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  undefined2 uStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  undefined8 uStack_68;
  
  puVar1 = auStack_8c + 0x2c;
  uStack_68 = ___stack_chk_guard;
  uStack_88 = CONCAT11(uStack_88._1_1_,0xac);
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,&uStack_88);
  }
  uVar5 = 0;
  do {
    if ((_g_client != 0) && (_lt8911exb_active != 0)) {
      uStack_88 = *(undefined2 *)(_g_client + 2);
      auStack_8c[0] = 0x82;
      uStack_86 = 0x10000;
      uStack_76 = 0x10001;
      puStack_80 = auStack_8c;
      uStack_78 = uStack_88;
      puStack_70 = abStack_90;
      uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
      if ((int)uVar2 < 0) {
        if (0 < (int)uVar2) goto LAB_ffffff80087a7100;
      }
      else {
        uVar2 = (uint)abStack_90[0];
        if (abStack_90[0] != 0) {
LAB_ffffff80087a7100:
          if ((uVar2 >> 5 & 1) != 0) {
            if ((uVar2 & 0x1f) == 0x1e) {
              printk(0xffffff800999f5d1,0xffffff800999f7cd);
            }
            else {
              printk(0xffffff800999f5d1,0xffffff800999f7ea);
              uStack_88._0_1_ = 0xac;
              if (_g_client == 0) {
LAB_ffffff80087a724c:
                uStack_88._0_1_ = 0x81;
              }
              else {
                i2c_write(_g_client,0xff,&uStack_88);
                uStack_88._0_1_ = 0;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,0,&uStack_88);
                uStack_88._0_1_ = 10;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,1,&uStack_88);
                uStack_88._0_1_ = 0x80;
                if (_g_client == 0) goto LAB_ffffff80087a724c;
                i2c_write(_g_client,0x14,&uStack_88);
                uStack_88._0_1_ = 0x81;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x14,&uStack_88);
                }
              }
              msleep(0x32);
              uStack_88._0_1_ = 0x84;
              if (_g_client != 0) {
                i2c_write(_g_client,0x14,&uStack_88);
              }
              msleep(0x32);
              uStack_88 = CONCAT11(uStack_88._1_1_,0xc0);
              if (_g_client != 0) {
                i2c_write(_g_client,0x14,&uStack_88);
              }
            }
            if (_g_client == 0) {
              uVar2 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar2 = 0xffffffff;
              }
              else {
                uStack_88 = *(undefined2 *)(_g_client + 2);
                auStack_8c[0] = 0x83;
                puStack_80 = auStack_8c;
                uStack_86 = 0x10000;
                uStack_76 = 0x10001;
                uStack_78 = uStack_88;
                puStack_70 = abStack_90;
                uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
                if (-1 < (int)uVar2) {
                  uVar2 = (uint)abStack_90[0];
                }
              }
              uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
            }
            printk(0xffffff800999f5d1,0xffffff800999f6fe,uVar2);
            if (_g_client == 0) {
              uVar2 = 0;
            }
            else {
              if (_lt8911exb_active == 0) {
                uVar2 = 0xffffffff;
              }
              else {
                uStack_88 = *(undefined2 *)(_g_client + 2);
                auStack_8c[0] = 0x84;
                puStack_80 = auStack_8c;
                uStack_86 = 0x10000;
                uStack_76 = 0x10001;
                uStack_78 = uStack_88;
                puStack_70 = abStack_90;
                uVar2 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_88,2);
                if (-1 < (int)uVar2) {
                  uVar2 = (uint)abStack_90[0];
                }
              }
              uVar2 = uVar2 & ((int)uVar2 >> 0x1f ^ 0xffffffffU);
            }
            uVar3 = printk(0xffffff800999f5d1,0xffffff800999f712,uVar2);
            break;
          }
        }
      }
    }
    uVar3 = msleep(100);
    uVar2 = (int)uVar5 + 1;
    uVar5 = (ulong)uVar2;
  } while ((uVar2 & 0xff) != 10);
  if (___stack_chk_guard == uStack_68) {
    return uVar3;
  }
  lVar4 = __stack_chk_fail();
  uStack_e8 = 0xffffff80087a73dc;
  uStack_e0 = 0x10001;
  uStack_d0 = 0x10000;
  uStack_c8 = 0x82;
  uStack_c0 = 0xffffffff;
  uStack_a8 = 0xffffff800a0d6000;
  uStack_a0 = 0xffffff800a2b0000;
  uStack_98 = 100;
  lStack_f8 = ___stack_chk_guard;
  puStack_f0 = puVar1;
  puStack_d8 = auStack_8c;
  uStack_b8 = uVar5;
  if (lVar4 == 0) {
    uStack_118._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_118._0_1_ = 0x7f;
      puStack_b0 = abStack_90;
    }
    else {
      puStack_b0 = abStack_90;
      i2c_write(_g_client,0xff,&uStack_118);
      uStack_118._0_1_ = 0x7f;
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_118);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    dev_err(0x20,0xffffff800999f8be,1,0xffffffff);
    msleep(0x14);
    uStack_118._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_118 = CONCAT11(uStack_118._1_1_,0x7f);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_118);
      uStack_118 = CONCAT11(uStack_118._1_1_,0x7f);
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_118);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    uVar5 = 0xffffffff;
    dev_err(0x20,0xffffff800999f8be,2,0xffffffff);
    msleep(0x14);
  }
  else {
    iVar6 = 1;
    puStack_b0 = abStack_90;
    do {
      uStack_118._0_1_ = 0x81;
      if (_g_client == 0) {
        uStack_118 = CONCAT11(uStack_118._1_1_,0x7f);
        if (_lt8911exb_active != 0) goto LAB_ffffff80087a7474;
LAB_ffffff80087a74c0:
        uVar2 = 0xffffffff;
      }
      else {
        i2c_write(_g_client,0xff,&uStack_118);
        uStack_118 = CONCAT11(uStack_118._1_1_,0x7f);
        if (_g_client != 0) {
          i2c_write(_g_client,8,&uStack_118);
        }
        if (_lt8911exb_active == 0) goto LAB_ffffff80087a74c0;
LAB_ffffff80087a7474:
        uStack_118 = *(undefined2 *)(lVar4 + 2);
        auStack_11c[0] = 0;
        uStack_116 = 0x10000;
        uStack_106 = 0x10001;
        puStack_110 = auStack_11c;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar4 + 0x18),&uStack_118,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_120[0];
        }
      }
      printk(0xffffff800999f804,uVar2 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar2 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(lVar4 + 2);
        uStack_116 = 0x10000;
        auStack_11c[0] = 1;
        uStack_106 = 0x10001;
        puStack_110 = auStack_11c;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar4 + 0x18),&uStack_118,2);
        if (-1 < (int)uVar2) {
          uVar2 = (uint)abStack_120[0];
        }
      }
      printk(0xffffff800999f842,uVar2 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar5 = 0xffffffff;
      }
      else {
        uStack_118 = *(undefined2 *)(lVar4 + 2);
        uStack_116 = 0x10000;
        auStack_11c[0] = 2;
        uStack_106 = 0x10001;
        puStack_110 = auStack_11c;
        uStack_108 = uStack_118;
        puStack_100 = abStack_120;
        uVar2 = i2c_transfer(*(undefined8 *)(lVar4 + 0x18),&uStack_118,2);
        if ((int)uVar2 < 0) {
          uVar5 = (ulong)uVar2;
        }
        else {
          uVar5 = (ulong)abStack_120[0];
        }
      }
      printk(0xffffff800999f880,(uint)uVar5 & 0xff);
      if (0 < (int)(uint)uVar5) {
        uVar5 = 0;
        break;
      }
      dev_err(lVar4 + 0x20,0xffffff800999f8be,iVar6,uVar5);
      msleep(0x14);
      iVar6 = iVar6 + 1;
    } while (iVar6 != 3);
  }
  if (___stack_chk_guard == lStack_f8) {
    return uVar5;
  }
  __stack_chk_fail();
  _lt8911exb_active = 0;
  printk(0xffffff800999f8de);
  return 0;
}


//==== lt8911exb_i2c_test @ ffffff80087a73e0 body=[[ffffff80087a73e0, ffffff80087a73e0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

uint lt8911exb_i2c_test(long param_1)

{
  uint uVar1;
  int iVar2;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  undefined2 uStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  if (param_1 == 0) {
    uStack_88._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_88._0_1_ = 0x7f;
    }
    else {
      i2c_write(_g_client,0xff,&uStack_88);
      uStack_88._0_1_ = 0x7f;
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_88);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    dev_err(0x20,0xffffff800999f8be,1,0xffffffff);
    msleep(0x14);
    uStack_88._0_1_ = 0x81;
    if (_g_client == 0) {
      uStack_88 = CONCAT11(uStack_88._1_1_,0x7f);
    }
    else {
      i2c_write(_g_client,0xff,&uStack_88);
      uStack_88 = CONCAT11(uStack_88._1_1_,0x7f);
      if (_g_client != 0) {
        i2c_write(_g_client,8,&uStack_88);
      }
    }
    printk(0xffffff800999f804,0xff);
    printk(0xffffff800999f842,0xff);
    printk(0xffffff800999f880,0xff);
    uVar1 = 0xffffffff;
    dev_err(0x20,0xffffff800999f8be,2,0xffffffff);
    msleep(0x14);
  }
  else {
    iVar2 = 1;
    do {
      uStack_88._0_1_ = 0x81;
      if (_g_client == 0) {
        uStack_88 = CONCAT11(uStack_88._1_1_,0x7f);
        if (_lt8911exb_active == 0) goto LAB_ffffff80087a74c0;
LAB_ffffff80087a7474:
        uStack_88 = *(undefined2 *)(param_1 + 2);
        auStack_8c[0] = 0;
        uStack_86 = 0x10000;
        uStack_76 = 0x10001;
        puStack_80 = auStack_8c;
        uStack_78 = uStack_88;
        puStack_70 = abStack_90;
        uVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_88,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_90[0];
        }
      }
      else {
        i2c_write(_g_client,0xff,&uStack_88);
        uStack_88 = CONCAT11(uStack_88._1_1_,0x7f);
        if (_g_client != 0) {
          i2c_write(_g_client,8,&uStack_88);
        }
        if (_lt8911exb_active != 0) goto LAB_ffffff80087a7474;
LAB_ffffff80087a74c0:
        uVar1 = 0xffffffff;
      }
      printk(0xffffff800999f804,uVar1 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_88 = *(undefined2 *)(param_1 + 2);
        uStack_86 = 0x10000;
        auStack_8c[0] = 1;
        uStack_76 = 0x10001;
        puStack_80 = auStack_8c;
        uStack_78 = uStack_88;
        puStack_70 = abStack_90;
        uVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_88,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_90[0];
        }
      }
      printk(0xffffff800999f842,uVar1 & 0xff);
      if (_lt8911exb_active == 0) {
        uVar1 = 0xffffffff;
      }
      else {
        uStack_88 = *(undefined2 *)(param_1 + 2);
        uStack_86 = 0x10000;
        auStack_8c[0] = 2;
        uStack_76 = 0x10001;
        puStack_80 = auStack_8c;
        uStack_78 = uStack_88;
        puStack_70 = abStack_90;
        uVar1 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_88,2);
        if (-1 < (int)uVar1) {
          uVar1 = (uint)abStack_90[0];
        }
      }
      printk(0xffffff800999f880,uVar1 & 0xff);
      if (0 < (int)uVar1) {
        uVar1 = 0;
        break;
      }
      dev_err(param_1 + 0x20,0xffffff800999f8be,iVar2,uVar1);
      msleep(0x14);
      iVar2 = iVar2 + 1;
    } while (iVar2 != 3);
  }
  if (___stack_chk_guard == lStack_68) {
    return uVar1;
  }
  __stack_chk_fail();
  _lt8911exb_active = 0;
  printk(0xffffff800999f8de);
  return 0;
}


//==== lt8911exb_pm_suspend @ ffffff80087a7740 body=[[ffffff80087a7740, ffffff80087a7740]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8911exb_pm_suspend(void)

{
  _lt8911exb_active = 0;
  printk(0xffffff800999f8de);
  return 0;
}


//==== lt8911exb_pm_resume @ ffffff80087a7768 body=[[ffffff80087a7768, ffffff80087a7768]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8911exb_pm_resume(void)

{
  _lt8911exb_active = 1;
  printk(0xffffff800999f900);
  return 0;
}


//==== test_lcd_1080p @ ffffff80087a7798 body=[[ffffff80087a7798, ffffff80087a7798]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void test_lcd_1080p(void)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  undefined8 uVar4;
  int extraout_w1;
  int in_w3;
  int in_w4;
  undefined1 auStack_6c [4];
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  auStack_6c[0] = 0x81;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_6c);
    auStack_6c[0] = 0x7f;
    if (_g_client != 0) {
      i2c_write(_g_client,8,auStack_6c);
      auStack_6c[0] = 0xa8;
      if (_g_client != 0) {
        i2c_write(_g_client,0xff,auStack_6c);
        auStack_6c[0] = 0x88;
        if (_g_client != 0) {
          i2c_write(_g_client,0x2d,auStack_6c);
          auStack_6c[0] = 8;
          if (_g_client != 0) {
            i2c_write(_g_client,5,auStack_6c);
            auStack_6c[0] = 0x98;
            if (_g_client != 0) {
              i2c_write(_g_client,6,auStack_6c);
              auStack_6c[0] = 0;
              if (_g_client != 0) {
                i2c_write(_g_client,7,auStack_6c);
                auStack_6c[0] = 0xc0;
                if (_g_client != 0) {
                  i2c_write(_g_client,8,auStack_6c);
                  auStack_6c[0] = 0;
                  if (_g_client != 0) {
                    i2c_write(_g_client,9,auStack_6c);
                    auStack_6c[0] = 0x2c;
                    if (_g_client != 0) {
                      i2c_write(_g_client,10,auStack_6c);
                      auStack_6c[0] = 7;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0xb,auStack_6c);
                        auStack_6c[0] = 0x80;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0xc,auStack_6c);
                          auStack_6c[0] = 4;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0xd,auStack_6c);
                            auStack_6c[0] = 0x65;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0xe,auStack_6c);
                              auStack_6c[0] = 0;
                              if (_g_client != 0) {
                                i2c_write(_g_client,0x11,auStack_6c);
                                auStack_6c[0] = 0x29;
                                if (_g_client != 0) {
                                  i2c_write(_g_client,0x12,auStack_6c);
                                  auStack_6c[0] = 5;
                                  if (_g_client != 0) {
                                    i2c_write(_g_client,0x14,auStack_6c);
                                    auStack_6c[0] = 4;
                                    if (_g_client != 0) {
                                      i2c_write(_g_client,0x15,auStack_6c);
                                      auStack_6c[0] = 0x38;
                                      if (_g_client != 0) {
                                        i2c_write(_g_client,0x16,auStack_6c);
                                        auStack_6c[0] = 0x81;
                                        if (_g_client != 0) {
                                          i2c_write(_g_client,0xff,auStack_6c);
                                          auStack_6c[0] = 0x7f;
                                          if (_g_client != 0) {
                                            i2c_write(_g_client,8,auStack_6c);
                                            auStack_6c[0] = 0xff;
                                            if (_g_client != 0) {
                                              i2c_write(_g_client,0x49,auStack_6c);
                                              auStack_6c[0] = 0x82;
                                              if (_g_client != 0) {
                                                i2c_write(_g_client,0xff,auStack_6c);
                                                auStack_6c[0] = 0xe;
                                                if (_g_client != 0) {
                                                  i2c_write(_g_client,0x5a,auStack_6c);
                                                  auStack_6c[0] = 0x81;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 6;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,5,auStack_6c);
                                                      auStack_6c[0] = 0;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x43,auStack_6c);
                                                        auStack_6c[0] = 0x1f;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x44,auStack_6c);
                                                          auStack_6c[0] = 0xf7;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x45,auStack_6c);
                                                            auStack_6c[0] = 0xf6;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x46,auStack_6c);
                                                              auStack_6c[0] = 0x7f;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x49,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x82;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xff,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x33;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x12,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x82;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0xff,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x51;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x32,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x22;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x35,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x77;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x3a
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x77;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x3b,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0xc;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x4c,auStack_6c);
                                                    auStack_6c[0] = 0;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x4d,auStack_6c);
                                                      auStack_6c[0] = 0x82;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xff,auStack_6c);
                                                        auStack_6c[0] = 0x40;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x6a,auStack_6c);
                                                          auStack_6c[0] = 0x40;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x6b,auStack_6c);
                                                            auStack_6c[0] = 0x82;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x6e,auStack_6c);
                                                              auStack_6c[0] = 0x81;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x6e,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x85;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xff,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x31;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xa9,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x17;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0xaa,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0xba;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xab,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xe1;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xac,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x47;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xad
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 1;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xae,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x11;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xae,auStack_6c);
                                                    auStack_6c[0] = 0x85;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xff,auStack_6c);
                                                      auStack_6c[0] = 1;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xc0,auStack_6c);
                                                        auStack_6c[0] = 0;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xb0,auStack_6c);
                                                          auStack_6c[0] = 0xd0;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0xff,auStack_6c);
                                                            auStack_6c[0] = 0;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0,auStack_6c);
                                                              auStack_6c[0] = 8;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,2,auStack_6c);
                                                                auStack_6c[0] = 0;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,8,auStack_6c);
                                                                  auStack_6c[0] = 0x80;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xc,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x80;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x1c,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x70;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x24,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 10;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x31,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 2;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,10,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 2;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x38,
                                                  auStack_6c);
                                                  auStack_6c[0] = 4;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x39,auStack_6c);
                                                    auStack_6c[0] = 8;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x3a,auStack_6c);
                                                      auStack_6c[0] = 0x10;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x3b,auStack_6c);
                                                        auStack_6c[0] = 4;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x3f,auStack_6c);
                                                          auStack_6c[0] = 8;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x40,auStack_6c);
                                                            auStack_6c[0] = 0x10;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x41,auStack_6c);
                                                              auStack_6c[0] = 0x60;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x42,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 10;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x1e,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0xf0;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x23,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x80;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x2b,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x17;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x26,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xd0;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 4;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xd,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 0x65;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xe,
                                                  auStack_6c);
                                                  auStack_6c[0] = 4;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xf,auStack_6c);
                                                    auStack_6c[0] = 0x38;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x10,auStack_6c);
                                                      auStack_6c[0] = 8;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x11,auStack_6c);
                                                        auStack_6c[0] = 0x98;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x12,auStack_6c);
                                                          auStack_6c[0] = 7;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x13,auStack_6c);
                                                            auStack_6c[0] = 0x80;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x14,auStack_6c);
                                                              auStack_6c[0] = 5;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x15,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x2c;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x16,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x17,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 4;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x18,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x19,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x58;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x1a,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x81;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xff
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x7b;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,3,
                                                                                        auStack_6c);
                                                                              auStack_6c[0] = 0xff;
                                                                              if (_g_client != 0) {
                                                                                i2c_write(_g_client,
                                                                                          3,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x87;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 0x31;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x19,auStack_6c);
                                                      auStack_6c[0] = 0x82;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xff,auStack_6c);
                                                        auStack_6c[0] = 0x42;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,2,auStack_6c);
                                                          auStack_6c[0] = 0;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,3,auStack_6c);
                                                            auStack_6c[0] = 1;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,3,auStack_6c);
                                                              auStack_6c[0] = 0x87;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0xff,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x10;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xc,auStack_6c
                                                                           );
                                                                  auStack_6c[0] = 0x81;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xff,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0xfc;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,9,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0xfd;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,9,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x87;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x11;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xc,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 0x87;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xff,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x83;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x13,auStack_6c);
                                                    auStack_6c[0] = 0x41;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x14,auStack_6c);
                                                      auStack_6c[0] = 10;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x16,auStack_6c);
                                                        auStack_6c[0] = 10;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x18,auStack_6c);
                                                          auStack_6c[0] = 0x33;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x19,auStack_6c);
                                                            auStack_6c[0] = 0x82;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xff,auStack_6c);
                                                              auStack_6c[0] = 0;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x11,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x10;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x13,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0xc;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x14,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 8;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x14,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x20;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x13,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x82;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x35;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xe,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 0x10;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x27,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0xa8;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 0x10;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x17,auStack_6c);
                                                      auStack_6c[0] = 0x20;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x18,auStack_6c);
                                                        auStack_6c[0] = 0xa0;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 8;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0,auStack_6c);
                                                            auStack_6c[0] = 0;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,1,auStack_6c);
                                                              auStack_6c[0] = 0x85;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0xff,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 2;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xa1,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0xac;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xff,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x20;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0xa6;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xff,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 1;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x2a,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x80;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x2b
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 1;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x2b,
                                                  auStack_6c);
                                                  auStack_6c[0] = 10;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x2b,auStack_6c);
                                                    auStack_6c[0] = 0;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x2b,auStack_6c);
                                                      auStack_6c[0] = 0;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x2b,auStack_6c);
                                                        auStack_6c[0] = 0;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x2c,auStack_6c);
                                                          auStack_6c[0] = 0xa6;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0xff,auStack_6c);
                                                            auStack_6c[0] = 1;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x25,auStack_6c);
                                                              auStack_6c[0] = 0xac;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0xff,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x60;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0,auStack_6c);
                                                                  auStack_6c[0] = 0xa6;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xff,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x2a,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x81;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xff,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xfe;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,7,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0xff;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,7,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 0xfc;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,10
                                                                                        ,auStack_6c)
                                                                              ;
                                                                              auStack_6c[0] = 0xfe;
                                                                              if (_g_client != 0) {
                                                                                i2c_write(_g_client,
                                                                                          10,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x85;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 2;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x1a,auStack_6c);
                                                      auStack_6c[0] = 0xac;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xff,auStack_6c);
                                                        auStack_6c[0] = 100;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0,auStack_6c);
                                                          auStack_6c[0] = 10;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,1,auStack_6c);
                                                            auStack_6c[0] = 0x85;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xc,auStack_6c);
                                                              auStack_6c[0] = 0xc5;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0xc,auStack_6c);
                                                                auStack_6c[0] = 0x82;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xff,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x82;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x22,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x23,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x80;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x24,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x25,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x82;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x26
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x27,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x80;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x28,auStack_6c);
                                                    auStack_6c[0] = 0;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x29,auStack_6c);
                                                    }
                                                    goto LAB_ffffff80087a8e38;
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
              }
            }
          }
        }
      }
    }
  }
  auStack_6c[0] = 0;
LAB_ffffff80087a8e38:
  bVar1 = DpcdRead(0x10a);
  Read_DPCD010A = bVar1 & 1;
  printk(0xffffff800999f921);
  printk(0xffffff800999f5d1,0xffffff800999f926,Read_DPCD010A);
  ScrambleMode = Read_DPCD010A != 0;
  LT8911EX_link_train();
  LT8911EXB_LinkTrainResultCheck();
  LT8911EX_link_train_result();
  LT8911EXB_video_check();
  PCR_Status();
  printk(0xffffff800999f936);
  if (___stack_chk_guard == lStack_68) {
    return;
  }
  iVar2 = __stack_chk_fail();
  iVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
  if (_lt8911_probe_success != 0) {
    if (in_w4 - 1U < 9) {
      Level = (char)in_w4 + '\x02';
    }
    if ((iVar2 == 0x780) && (extraout_w1 == 0x4b0)) {
      if (iVar3 == 0xc) {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV1_1920x1200;
      }
      else {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV2_1920x1200;
        if (iVar3 != 0xd) {
          _MIPI_Timing = &MIPI_Timing_1920x1200;
        }
      }
    }
    else {
      msleep(500);
      _MIPI_Timing = &MIPI_Timing_1920x1080;
    }
    iVar3 = _chip_reset_gpio;
    iVar2 = 0x3c;
    if (0xe < in_w3) {
      iVar2 = in_w3;
    }
    *(int *)(_MIPI_Timing + 0x28) = (*(int *)(_MIPI_Timing + 0x28) * iVar2) / 0x3c;
    if (-1 < iVar3) {
      uVar4 = gpio_to_desc();
      gpiod_set_raw_value(uVar4,0);
      msleep(100);
      uVar4 = gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value(uVar4,1);
      msleep(100);
    }
    LT8911EXB_eDP_Video_cfg();
    LT8911EXB_init();
    bVar1 = DpcdRead(0x10a);
    Read_DPCD010A = bVar1 & 1;
    printk(0xffffff800999f921);
    printk(0xffffff800999f5d1,0xffffff800999f926,Read_DPCD010A);
    ScrambleMode = Read_DPCD010A != 0;
    LT8911EX_link_train();
    LT8911EX_TxSwingPreSet();
    LT8911EXB_LinkTrainResultCheck();
    LT8911EX_link_train_result();
    LT8911EXB_video_check();
    PCR_Status();
    printk(0xffffff800999f962);
  }
  return;
}


//==== init_lt8911exb @ ffffff80087a8ee0 body=[[ffffff80087a8ee0, ffffff80087a8ee0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void init_lt8911exb(int param_1,int param_2,undefined8 param_3,int param_4,int param_5)

{
  int iVar1;
  byte bVar2;
  int iVar3;
  undefined8 uVar4;
  
  iVar3 = GetIniKeyInt(0xffffff80099971bf,0xffffff80099971ca);
  if (_lt8911_probe_success != 0) {
    if (param_5 - 1U < 9) {
      Level = (char)param_5 + '\x02';
    }
    if ((param_1 == 0x780) && (param_2 == 0x4b0)) {
      if (iVar3 == 0xc) {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV1_1920x1200;
      }
      else {
        msleep(500);
        _MIPI_Timing = &MIPI_Timing_kw_NV2_1920x1200;
        if (iVar3 != 0xd) {
          _MIPI_Timing = &MIPI_Timing_1920x1200;
        }
      }
    }
    else {
      msleep(500);
      _MIPI_Timing = &MIPI_Timing_1920x1080;
    }
    iVar1 = _chip_reset_gpio;
    iVar3 = 0x3c;
    if (0xe < param_4) {
      iVar3 = param_4;
    }
    *(int *)(_MIPI_Timing + 0x28) = (*(int *)(_MIPI_Timing + 0x28) * iVar3) / 0x3c;
    if (-1 < iVar1) {
      uVar4 = gpio_to_desc();
      gpiod_set_raw_value(uVar4,0);
      msleep(100);
      uVar4 = gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value(uVar4,1);
      msleep(100);
    }
    LT8911EXB_eDP_Video_cfg();
    LT8911EXB_init();
    bVar2 = DpcdRead(0x10a);
    Read_DPCD010A = bVar2 & 1;
    printk(0xffffff800999f921);
    printk(0xffffff800999f5d1,0xffffff800999f926,Read_DPCD010A);
    ScrambleMode = Read_DPCD010A != 0;
    LT8911EX_link_train();
    LT8911EX_TxSwingPreSet();
    LT8911EXB_LinkTrainResultCheck();
    LT8911EX_link_train_result();
    LT8911EXB_video_check();
    PCR_Status();
    printk(0xffffff800999f962);
  }
  return;
}


//==== test_lcd @ ffffff80087a90a0 body=[[ffffff80087a90a0, ffffff80087a90a0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined * test_lcd(void)

{
  byte bVar1;
  undefined *puVar2;
  int iVar3;
  undefined1 auVar4 [12];
  undefined1 auStack_6c [4];
  long lStack_68;
  
  lStack_68 = ___stack_chk_guard;
  auStack_6c[0] = 0x81;
  if (_g_client != 0) {
    i2c_write(_g_client,0xff,auStack_6c);
    auStack_6c[0] = 0x7f;
    if (_g_client != 0) {
      i2c_write(_g_client,8,auStack_6c);
      auStack_6c[0] = 0xd0;
      if (_g_client != 0) {
        i2c_write(_g_client,0xff,auStack_6c);
        auStack_6c[0] = 4;
        if (_g_client != 0) {
          i2c_write(_g_client,0xd,auStack_6c);
          auStack_6c[0] = 0x65;
          if (_g_client != 0) {
            i2c_write(_g_client,0xe,auStack_6c);
            auStack_6c[0] = 4;
            if (_g_client != 0) {
              i2c_write(_g_client,0xf,auStack_6c);
              auStack_6c[0] = 0x38;
              if (_g_client != 0) {
                i2c_write(_g_client,0x10,auStack_6c);
                auStack_6c[0] = 8;
                if (_g_client != 0) {
                  i2c_write(_g_client,0x11,auStack_6c);
                  auStack_6c[0] = 0x98;
                  if (_g_client != 0) {
                    i2c_write(_g_client,0x12,auStack_6c);
                    auStack_6c[0] = 7;
                    if (_g_client != 0) {
                      i2c_write(_g_client,0x13,auStack_6c);
                      auStack_6c[0] = 0x80;
                      if (_g_client != 0) {
                        i2c_write(_g_client,0x14,auStack_6c);
                        auStack_6c[0] = 5;
                        if (_g_client != 0) {
                          i2c_write(_g_client,0x15,auStack_6c);
                          auStack_6c[0] = 0x2c;
                          if (_g_client != 0) {
                            i2c_write(_g_client,0x16,auStack_6c);
                            auStack_6c[0] = 0;
                            if (_g_client != 0) {
                              i2c_write(_g_client,0x17,auStack_6c);
                              auStack_6c[0] = 4;
                              if (_g_client != 0) {
                                i2c_write(_g_client,0x18,auStack_6c);
                                auStack_6c[0] = 0;
                                if (_g_client != 0) {
                                  i2c_write(_g_client,0x19,auStack_6c);
                                  auStack_6c[0] = 0x58;
                                  if (_g_client != 0) {
                                    i2c_write(_g_client,0x1a,auStack_6c);
                                    auStack_6c[0] = 0xa8;
                                    if (_g_client != 0) {
                                      i2c_write(_g_client,0xff,auStack_6c);
                                      auStack_6c[0] = 0x88;
                                      if (_g_client != 0) {
                                        i2c_write(_g_client,0x2d,auStack_6c);
                                        auStack_6c[0] = 8;
                                        if (_g_client != 0) {
                                          i2c_write(_g_client,5,auStack_6c);
                                          auStack_6c[0] = 0x98;
                                          if (_g_client != 0) {
                                            i2c_write(_g_client,6,auStack_6c);
                                            auStack_6c[0] = 0;
                                            if (_g_client != 0) {
                                              i2c_write(_g_client,7,auStack_6c);
                                              auStack_6c[0] = 0xc0;
                                              if (_g_client != 0) {
                                                i2c_write(_g_client,8,auStack_6c);
                                                auStack_6c[0] = 0;
                                                if (_g_client != 0) {
                                                  i2c_write(_g_client,9,auStack_6c);
                                                  auStack_6c[0] = 0x2c;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,10,auStack_6c);
                                                    auStack_6c[0] = 7;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xb,auStack_6c);
                                                      auStack_6c[0] = 0x80;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xc,auStack_6c);
                                                        auStack_6c[0] = 4;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xd,auStack_6c);
                                                          auStack_6c[0] = 0x65;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0xe,auStack_6c);
                                                            auStack_6c[0] = 0;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x11,auStack_6c);
                                                              auStack_6c[0] = 0x29;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x12,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 5;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x14,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 4;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x15,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x38;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x16,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x81;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xff,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xff;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x49,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x82;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xff
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0xe;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x5a,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x81;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 6;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,5,auStack_6c);
                                                      auStack_6c[0] = 0;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x43,auStack_6c);
                                                        auStack_6c[0] = 0x1f;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x44,auStack_6c);
                                                          auStack_6c[0] = 0xf7;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x45,auStack_6c);
                                                            auStack_6c[0] = 0xf6;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x46,auStack_6c);
                                                              auStack_6c[0] = 0x7f;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x49,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x82;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xff,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x33;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x12,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x82;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0xff,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x51;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x32,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x22;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x35,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0xc;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x4c
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x4d,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x77;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x3a,auStack_6c);
                                                    auStack_6c[0] = 0x77;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x3b,auStack_6c);
                                                      auStack_6c[0] = 0x82;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xff,auStack_6c);
                                                        auStack_6c[0] = 0x40;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x6a,auStack_6c);
                                                          auStack_6c[0] = 0x40;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x6b,auStack_6c);
                                                            auStack_6c[0] = 0x81;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x6e,auStack_6c);
                                                              auStack_6c[0] = 0x85;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0xff,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x31;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xa9,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x17;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xaa,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0xba;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0xab,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0xe1;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xac,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x47;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xad,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 1;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xae
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x11;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xae,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x85;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 1;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xc0,auStack_6c);
                                                      auStack_6c[0] = 0;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0xb0,auStack_6c);
                                                        auStack_6c[0] = 0xd0;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 0;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0,auStack_6c);
                                                            auStack_6c[0] = 8;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,2,auStack_6c);
                                                              auStack_6c[0] = 0;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,8,auStack_6c);
                                                                auStack_6c[0] = 0x80;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0xc,auStack_6c
                                                                           );
                                                                  auStack_6c[0] = 0x80;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x1c,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x70;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x24,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 10;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x31,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x90;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x25,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x3a;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x2a
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x4f;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x21,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0xff;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x22,auStack_6c);
                                                    auStack_6c[0] = 2;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,10,auStack_6c);
                                                      auStack_6c[0] = 2;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x38,auStack_6c);
                                                        auStack_6c[0] = 4;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x39,auStack_6c);
                                                          auStack_6c[0] = 8;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x3a,auStack_6c);
                                                            auStack_6c[0] = 0x10;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x3b,auStack_6c);
                                                              auStack_6c[0] = 4;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x3f,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 8;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x40,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x10;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x41,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x60;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x42,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 1;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x1e,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x80;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x23,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x80;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x2b
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x97;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x26,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x81;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 0x7b;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,3,auStack_6c);
                                                      auStack_6c[0] = 0xff;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,3,auStack_6c);
                                                        auStack_6c[0] = 0x87;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 0x31;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x19,auStack_6c);
                                                            auStack_6c[0] = 0x36;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x1a,auStack_6c);
                                                              auStack_6c[0] = 0;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x1b,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x1c,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x82;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0xff,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x42;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,2,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,3,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 1;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,3,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0x87;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xff
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x10;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xc,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x81;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xff,auStack_6c);
                                                    auStack_6c[0] = 0xfc;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,9,auStack_6c);
                                                      auStack_6c[0] = 0xfd;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,9,auStack_6c);
                                                        auStack_6c[0] = 0x87;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 0x11;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0xc,auStack_6c);
                                                            auStack_6c[0] = 0x87;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xff,auStack_6c);
                                                              auStack_6c[0] = 0x83;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x13,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x41;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x14,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 10;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x16,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 10;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x18,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x33;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x19,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0x82;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x11
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x10;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x13,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0xc;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x14,auStack_6c);
                                                    auStack_6c[0] = 8;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x14,auStack_6c);
                                                      auStack_6c[0] = 0x20;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x13,auStack_6c);
                                                        auStack_6c[0] = 0x82;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 0x25;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0xe,auStack_6c);
                                                            auStack_6c[0] = 0xa8;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xff,auStack_6c);
                                                              auStack_6c[0] = 0x50;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x24,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x70;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x25,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0x50;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x27,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0x10;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x17,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x20;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x18,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xa0;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 8;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0,
                                                                                      auStack_6c);
                                                                            auStack_6c[0] = 0;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,1,
                                                                                        auStack_6c);
                                                                              auStack_6c[0] = 0x85;
                                                                              if (_g_client != 0) {
                                                                                i2c_write(_g_client,
                                                                                          0xff,
                                                  auStack_6c);
                                                  auStack_6c[0] = 2;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xa1,auStack_6c);
                                                    auStack_6c[0] = 0xac;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xff,auStack_6c);
                                                      auStack_6c[0] = 0x20;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0,auStack_6c);
                                                        auStack_6c[0] = 0xa6;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 1;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x2a,auStack_6c);
                                                            auStack_6c[0] = 0x80;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0x2b,auStack_6c);
                                                              auStack_6c[0] = 1;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x2b,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 10;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x2b,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 0;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x2b,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x2b,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x2c,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0xa6;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0xff,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 1;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x25
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0x80;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0x2b,
                                                  auStack_6c);
                                                  auStack_6c[0] = 1;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x2b,auStack_6c);
                                                    auStack_6c[0] = 2;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0x2b,auStack_6c);
                                                      auStack_6c[0] = 0;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0x2b,auStack_6c);
                                                        auStack_6c[0] = 0;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0x2b,auStack_6c);
                                                          auStack_6c[0] = 0;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x2c,auStack_6c);
                                                            auStack_6c[0] = 0xa6;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xff,auStack_6c);
                                                              auStack_6c[0] = 1;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,0x25,auStack_6c)
                                                                ;
                                                                auStack_6c[0] = 0x80;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,0x2b,
                                                                            auStack_6c);
                                                                  auStack_6c[0] = 1;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,0x2b,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 10;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,0x2b,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0x2b,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 0;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x2b,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0x2c
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 0xa6;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,
                                                                                        0xff,
                                                  auStack_6c);
                                                  auStack_6c[0] = 1;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0x25,auStack_6c);
                                                    auStack_6c[0] = 0xac;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xff,auStack_6c);
                                                      auStack_6c[0] = 0x60;
                                                      if (_g_client != 0) {
                                                        i2c_write(_g_client,0,auStack_6c);
                                                        auStack_6c[0] = 0xa6;
                                                        if (_g_client != 0) {
                                                          i2c_write(_g_client,0xff,auStack_6c);
                                                          auStack_6c[0] = 0;
                                                          if (_g_client != 0) {
                                                            i2c_write(_g_client,0x2a,auStack_6c);
                                                            auStack_6c[0] = 0x81;
                                                            if (_g_client != 0) {
                                                              i2c_write(_g_client,0xff,auStack_6c);
                                                              auStack_6c[0] = 0xfe;
                                                              if (_g_client != 0) {
                                                                i2c_write(_g_client,7,auStack_6c);
                                                                auStack_6c[0] = 0xff;
                                                                if (_g_client != 0) {
                                                                  i2c_write(_g_client,7,auStack_6c);
                                                                  auStack_6c[0] = 0xfc;
                                                                  if (_g_client != 0) {
                                                                    i2c_write(_g_client,10,
                                                                              auStack_6c);
                                                                    auStack_6c[0] = 0xfe;
                                                                    if (_g_client != 0) {
                                                                      i2c_write(_g_client,10,
                                                                                auStack_6c);
                                                                      auStack_6c[0] = 0x85;
                                                                      if (_g_client != 0) {
                                                                        i2c_write(_g_client,0xff,
                                                                                  auStack_6c);
                                                                        auStack_6c[0] = 2;
                                                                        if (_g_client != 0) {
                                                                          i2c_write(_g_client,0x1a,
                                                                                    auStack_6c);
                                                                          auStack_6c[0] = 0xac;
                                                                          if (_g_client != 0) {
                                                                            i2c_write(_g_client,0xff
                                                                                      ,auStack_6c);
                                                                            auStack_6c[0] = 100;
                                                                            if (_g_client != 0) {
                                                                              i2c_write(_g_client,0,
                                                                                        auStack_6c);
                                                                              auStack_6c[0] = 10;
                                                                              if (_g_client != 0) {
                                                                                i2c_write(_g_client,
                                                                                          1,
                                                  auStack_6c);
                                                  auStack_6c[0] = 0x85;
                                                  if (_g_client != 0) {
                                                    i2c_write(_g_client,0xc,auStack_6c);
                                                    auStack_6c[0] = 0xc5;
                                                    if (_g_client != 0) {
                                                      i2c_write(_g_client,0xc,auStack_6c);
                                                    }
                                                    goto LAB_ffffff80087aa8ec;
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
  }
  auStack_6c[0] = 0xc5;
LAB_ffffff80087aa8ec:
  bVar1 = DpcdRead(0x10a);
  Read_DPCD010A = bVar1 & 1;
  printk(0xffffff800999f921);
  printk(0xffffff800999f5d1,0xffffff800999f926,Read_DPCD010A);
  ScrambleMode = Read_DPCD010A != 0;
  LT8911EX_link_train();
  LT8911EXB_LinkTrainResultCheck();
  LT8911EX_link_train_result();
  LT8911EXB_video_check();
  PCR_Status();
  puVar2 = (undefined *)printk(0xffffff800999f991);
  if (___stack_chk_guard == lStack_68) {
    return puVar2;
  }
  auVar4 = __stack_chk_fail();
  iVar3 = 0;
  do {
    bVar1 = *(byte *)(auVar4._0_8_ + (long)_splitstr_index);
    if ((uint)bVar1 == (auVar4._8_4_ & 0xff)) {
      if (iVar3 != 0) break;
    }
    else {
      if (bVar1 == 0) {
        if (iVar3 == 0) {
          _splitstr_index = 0;
          return (undefined *)0x0;
        }
        break;
      }
      (&splitstr_ret)[iVar3] = bVar1;
      iVar3 = iVar3 + 1;
    }
    _splitstr_index = _splitstr_index + 1;
  } while (iVar3 < 99);
  (&splitstr_ret)[iVar3] = 0;
  return &splitstr_ret;
}


//==== splitstr @ ffffff80087aa990 body=[[ffffff80087aa990, ffffff80087aa990]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined * splitstr(long param_1,char param_2)

{
  char cVar1;
  int iVar2;
  
  iVar2 = 0;
  do {
    cVar1 = *(char *)(param_1 + _splitstr_index);
    if (cVar1 == param_2) {
      if (iVar2 != 0) break;
    }
    else {
      if (cVar1 == '\0') {
        if (iVar2 == 0) {
          _splitstr_index = 0;
          return (undefined *)0x0;
        }
        break;
      }
      (&splitstr_ret)[iVar2] = cVar1;
      iVar2 = iVar2 + 1;
    }
    _splitstr_index = _splitstr_index + 1;
  } while (iVar2 < 99);
  (&splitstr_ret)[iVar2] = 0;
  return &splitstr_ret;
}


//==== get_timing @ ffffff80087aa9f8 body=[[ffffff80087aa9f8, ffffff80087aa9f8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void get_timing(long param_1,undefined8 param_2)

{
  byte bVar1;
  char cVar2;
  undefined4 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 extraout_x1;
  undefined8 extraout_x1_00;
  long lVar6;
  int iVar7;
  byte *pbVar8;
  byte *pbVar9;
  int iVar10;
  
  iVar10 = 0;
  do {
    iVar7 = 0;
    do {
      cVar2 = *(char *)(param_1 + _splitstr_index);
      if (cVar2 == ',') {
        if (iVar7 != 0) break;
      }
      else {
        if (cVar2 == '\0') {
          if (iVar7 == 0) {
            _splitstr_index = 0;
            return;
          }
          break;
        }
        (&splitstr_ret)[iVar7] = cVar2;
        iVar7 = iVar7 + 1;
      }
      _splitstr_index = _splitstr_index + 1;
    } while (iVar7 < 99);
    (&splitstr_ret)[iVar7] = 0;
    pbVar8 = &splitstr_ret;
    do {
      pbVar9 = pbVar8;
      pbVar8 = pbVar9 + 1;
      bVar1 = *pbVar9;
    } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
    lVar6 = 10;
    if ((bVar1 != 0x2d) && (bVar1 != 0x2b)) {
      if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9,param_2,10);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
    }
    uVar3 = simple_strtoul(pbVar8,0,lVar6);
    param_2 = extraout_x1_00;
    switch(iVar10) {
    case 0:
      *_MIPI_Timing = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9b7;
      break;
    case 1:
      _MIPI_Timing[1] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9c4;
      break;
    case 2:
      _MIPI_Timing[2] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9d0;
      break;
    case 3:
      _MIPI_Timing[3] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9dd;
      break;
    case 4:
      _MIPI_Timing[4] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9eb;
      break;
    case 5:
      _MIPI_Timing[5] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999f9fb;
      break;
    case 6:
      _MIPI_Timing[6] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999fa08;
      break;
    case 7:
      _MIPI_Timing[7] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999fa14;
      break;
    case 8:
      _MIPI_Timing[8] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999fa21;
      break;
    case 9:
      _MIPI_Timing[9] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999fa2f;
      break;
    case 10:
      _MIPI_Timing[10] = uVar3;
      pbVar8 = &splitstr_ret;
      do {
        pbVar9 = pbVar8;
        pbVar8 = pbVar9 + 1;
        bVar1 = *pbVar9;
      } while (((byte)(&_ctype)[bVar1] >> 5 & 1) != 0);
      if ((bVar1 == 0x2d) || (bVar1 == 0x2b)) {
        lVar6 = 10;
      }
      else if (bVar1 == 0) {
        lVar6 = 0;
        pbVar8 = pbVar9;
      }
      else {
        lVar6 = strlen(pbVar9);
        bVar1 = pbVar8[lVar6 + -2];
        if (((&_ctype)[bVar1] & 1) != 0) {
          bVar1 = bVar1 + 0x20;
        }
        lVar6 = (ulong)(bVar1 == 0x68) << 4;
        pbVar8 = pbVar9;
      }
      uVar4 = simple_strtoul(pbVar8,0,lVar6);
      uVar5 = 0xffffff800999fa3f;
      break;
    default:
      goto LAB_ffffff80087aaa64;
    }
    printk(uVar5,uVar4);
    param_2 = extraout_x1;
LAB_ffffff80087aaa64:
    iVar10 = iVar10 + 1;
  } while( true );
}


//==== lt8911exb_probe @ ffffff80087ab1a0 body=[[ffffff80087ab1a0, ffffff80087ab1a0]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8911exb_probe(long param_1)

{
  int iVar1;
  undefined8 uVar2;
  long lVar3;
  ulong uVar4;
  
  uVar2 = kobject_create_and_add(0xffffff800999fa53,0);
  if (_panel_chip_type == 0) {
    lVar3 = devm_kmalloc(param_1 + 0x20,0x330,0x14080c0);
    if (lVar3 == 0) {
      uVar2 = 0xfffffff4;
      _g_client = 0;
    }
    else {
      _g_client = param_1;
      uVar4 = (**(code **)(*(long *)(*(long *)(param_1 + 0x20) + -0x60) + 0x10))
                        (*(long *)(param_1 + 0x20) + -0x70);
      if ((uVar4 & 1) == 0) {
        dev_err(param_1 + 0x20,0xffffff800999fa5d);
        uVar2 = 0xffffffed;
      }
      else {
        printk(0xffffff800999fa8b,*(undefined2 *)(param_1 + 2));
        iVar1 = lt8911exb_i2c_test(param_1);
        if (iVar1 == 0) {
          iVar1 = sysfs_create_file_ns(uVar2,&dev_attr_lt8911exb,0);
          if (iVar1 < 0) {
            kobject_del(uVar2);
          }
          _lt8911_probe_success = 1;
          printk(0xffffff800999fab1,iVar1);
          uVar2 = 0;
        }
        else {
          uVar2 = 0xffffffea;
        }
      }
    }
  }
  else {
    uVar2 = 0xffffffff;
  }
  return uVar2;
}


//==== lt8911exb_remove @ ffffff80087ab2b8 body=[[ffffff80087ab2b8, ffffff80087ab2b8]]

undefined8 lt8911exb_remove(void)

{
  printk(0xffffff800999fad2);
  return 0;
}


//==== lt8911exb_show @ ffffff80087ab2d8 body=[[ffffff80087ab2d8, ffffff80087ab2d8]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8911exb_show(void)

{
  printk(0xffffff800999faf0,*(undefined4 *)(_MIPI_Timing + 0x24));
  return 1;
}


//==== lt8911exb_store @ ffffff80087ab308 body=[[ffffff80087ab308, ffffff80087ab308]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt8911exb_store(undefined8 param_1,undefined8 param_2,char *param_3,undefined8 param_4)

{
  char cVar1;
  undefined8 uVar2;
  
  cVar1 = *param_3;
  if (cVar1 == 'b') {
    get_timing(param_3 + 1);
  }
  else if (cVar1 == '1') {
    if (-1 < _chip_reset_gpio) {
      uVar2 = gpio_to_desc();
      gpiod_set_raw_value(uVar2,0);
      msleep(100);
      uVar2 = gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value(uVar2,1);
      msleep(100);
    }
    test_lcd_1080p();
  }
  else if (cVar1 == '0') {
    if (-1 < _chip_reset_gpio) {
      uVar2 = gpio_to_desc();
      gpiod_set_raw_value(uVar2,0);
      msleep(100);
      uVar2 = gpio_to_desc(_chip_reset_gpio);
      gpiod_set_raw_value(uVar2,1);
      msleep(100);
    }
    test_lcd();
  }
  printk(0xffffff800999faff,param_3);
  return param_4;
}


//==== delay1ms @ ffffff80087ab3f0 body=[[ffffff80087ab3f0, ffffff80087ab3f0]]

void delay1ms(void)

{
  msleep();
  return;
}


//==== lt8911exb_driver_init @ ffffff8009c4d268 body=[[ffffff8009c4d268, ffffff8009c4d268]]

void lt8911exb_driver_init(void)

{
  i2c_register_driver(0,&lt8911exb_driver);
  return;
}


//==== lt8911exb_driver_exit @ ffffff8009c89800 body=[[ffffff8009c89800, ffffff8009c89800]]

void lt8911exb_driver_exit(void)

{
  i2c_del_driver(&lt8911exb_driver);
  return;
}


//==== i2c_write @ ffffff80087a3498 body=[[ffffff80087a3498, ffffff80087a3498]]

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void i2c_write(long param_1,undefined1 param_2,undefined8 param_3)

{
  undefined1 *puVar1;
  undefined1 uVar2;
  int iVar3;
  int iVar4;
  undefined4 uVar5;
  uint uVar6;
  long lVar7;
  ulong uVar8;
  undefined1 extraout_w1;
  undefined1 extraout_w1_00;
  byte abStack_f0 [4];
  undefined1 auStack_ec [4];
  undefined2 uStack_e8;
  undefined4 uStack_e6;
  undefined1 *puStack_e0;
  undefined2 uStack_d8;
  undefined4 uStack_d6;
  undefined1 *puStack_d0;
  long lStack_c8;
  undefined1 ***pppuStack_c0;
  code *pcStack_b8;
  undefined1 auStack_ac [4];
  long lStack_a8;
  undefined1 **ppuStack_a0;
  undefined8 uStack_98;
  byte abStack_90 [4];
  undefined1 auStack_8c [4];
  undefined2 uStack_88;
  undefined4 uStack_86;
  undefined1 *puStack_80;
  undefined2 uStack_78;
  undefined4 uStack_76;
  undefined1 *puStack_70;
  long lStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  undefined2 uStack_50;
  undefined4 uStack_4e;
  long lStack_48;
  undefined1 auStack_3c [4];
  undefined8 uStack_38;
  
  puVar1 = auStack_3c + 0xc;
  uStack_38 = ___stack_chk_guard;
  auStack_3c[0] = param_2;
  lVar7 = kmem_cache_alloc_trace(uRamffffff8009add628,0x14000c0,2);
  if (_lt8911exb_active != 0) {
    if (lVar7 == 0) {
      iVar4 = -0xc;
      goto LAB_ffffff80087a3568;
    }
    if (param_1 != 0) {
      memcpy(lVar7,auStack_3c,1);
      memcpy(lVar7 + 1,param_3,1);
      uStack_50 = *(undefined2 *)(param_1 + 2);
      uStack_4e = 0x20000;
      lStack_48 = lVar7;
      iVar3 = i2c_transfer(*(undefined8 *)(param_1 + 0x18),&uStack_50,1);
      kfree(lVar7);
      iVar4 = 4;
      if (iVar3 != 1) {
        iVar4 = iVar3;
      }
      goto LAB_ffffff80087a3568;
    }
  }
  iVar4 = -1;
LAB_ffffff80087a3568:
  if (___stack_chk_guard == uStack_38) {
    return;
  }
  lVar7 = __stack_chk_fail(iVar4);
  uStack_58 = 0xffffff80087a3594;
  uVar8 = 0xffffffff;
  lStack_68 = ___stack_chk_guard;
  puStack_60 = puVar1;
  if ((lVar7 != 0) && (_lt8911exb_active != 0)) {
    puStack_80 = auStack_8c;
    uStack_88 = *(undefined2 *)(lVar7 + 2);
    uStack_86 = 0x10000;
    uStack_76 = 0x10001;
    auStack_8c[0] = extraout_w1;
    uStack_78 = uStack_88;
    puStack_70 = abStack_90;
    uVar8 = i2c_transfer(*(undefined8 *)(lVar7 + 0x18),&uStack_88,2);
    if (-1 < (int)uVar8) {
      uVar8 = (ulong)abStack_90[0];
    }
  }
  if (___stack_chk_guard == lStack_68) {
    return;
  }
  uVar5 = __stack_chk_fail(uVar8);
  uStack_98 = 0xffffff80087a3634;
  lStack_a8 = ___stack_chk_guard;
  auStack_ac[0] = extraout_w1_00;
  ppuStack_a0 = &puStack_60;
  if (_g_client != 0) {
    i2c_write(_g_client,uVar5,auStack_ac);
  }
  if (___stack_chk_guard == lStack_a8) {
    return;
  }
  uVar2 = __stack_chk_fail();
  pcStack_b8 = LT8911EXB_IIC_Read_byte;
  lStack_c8 = ___stack_chk_guard;
  pppuStack_c0 = &ppuStack_a0;
  if (_g_client == 0) {
    uVar6 = 0;
  }
  else {
    if (_lt8911exb_active == 0) {
      uVar6 = 0xffffffff;
    }
    else {
      uStack_e8 = *(undefined2 *)(_g_client + 2);
      uStack_e6 = 0x10000;
      puStack_e0 = auStack_ec;
      uStack_d6 = 0x10001;
      auStack_ec[0] = uVar2;
      uStack_d8 = uStack_e8;
      puStack_d0 = abStack_f0;
      uVar6 = i2c_transfer(*(undefined8 *)(_g_client + 0x18),&uStack_e8,2);
      if (-1 < (int)uVar6) {
        uVar6 = (uint)abStack_f0[0];
      }
    }
    uVar6 = uVar6 & ((int)uVar6 >> 0x1f ^ 0xffffffffU);
  }
  if (___stack_chk_guard == lStack_c8) {
    return;
  }
  __stack_chk_fail(uVar6);
  msleep();
  return;
}


