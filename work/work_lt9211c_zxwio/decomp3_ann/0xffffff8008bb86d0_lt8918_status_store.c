/* lt8918_status_store @ 0xffffff8008bb86d0/*lt8918_status_store*/ body ffffff8008bb86d0-ffffff8008bb89c3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8
lt8918_status_store(undefined8 param_1,undefined8 param_2,byte *param_3,undefined8 param_4)

{
  byte bVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  int iVar7;
  uint uVar8;
  
  if (_g_lt8918_ctrl != 0) {
    iVar2 = printk((char *)0xffffff8009a31b99/*<KERN_3>"lt8918_status_store : %s \n"*/,param_3);
    bVar1 = *param_3;
    switch(bVar1) {
    case 0x30:
      vdInit_LT8918L_State();
      break;
    case 0x32:
      vdLT8918L_Video_check();
      break;
    case 0x33:
      FlagNormalMode = 1;
      printk((char *)0xffffff8009a31bb6/*<KERN_3>"============FlagNormalMode = 0 ============\n"*/);
      break;
    case 0x34:
      FlagNormalMode = 0;
      printk((char *)0xffffff8009a31be5/*<KERN_3>"============FlagNormalMode = 1 ============\n"*/);
      break;
    case 0x68:
      uVar6 = 0;
      iVar7 = 0;
      iVar2 = 1;
      do {
        uVar8 = (uint)bVar1;
        if ((uVar8 - 0x30 & 0xff) < 10) {
          iVar7 = (iVar7 + uVar8) * 10 + -0x1e0;
        }
        else if (uVar8 == 0x2c) {
          if (uVar6 < 9) {
            iVar7 = iVar7 / 10;
            switch(uVar6) {
            case 0:
              _timing = iVar7;
              break;
            case 1:
              iRamffffff800a14d0fc = iVar7;
              break;
            case 2:
              iRamffffff800a14d100 = iVar7;
              break;
            case 3:
              iRamffffff800a14d104 = iVar7;
              break;
            case 4:
              iRamffffff800a14d10c = iVar7;
              break;
            case 5:
              iRamffffff800a14d110 = iVar7;
              break;
            case 6:
              iRamffffff800a14d114 = iVar7;
              break;
            case 7:
              iRamffffff800a14d118 = iVar7;
              break;
            case 8:
            }
          }
          iVar7 = 0;
          uVar6 = uVar6 + 1;
        }
        bVar1 = param_3[iVar2];
        iVar2 = iVar2 + 1;
      } while (bVar1 != 0);
      iRamffffff800a14d108 =
           iRamffffff800a14d0fc + _timing + iRamffffff800a14d100 + iRamffffff800a14d104;
      _rd_dly = (short)(iVar7 / 10);
      iRamffffff800a14d11c =
           iRamffffff800a14d110 + iRamffffff800a14d10c + iRamffffff800a14d114 + iRamffffff800a14d118
      ;
      iVar2 = printk((char *)0xffffff8009a31c14/*<KERN_3>"timing:hfp %d, hs %d, hbp %d, hact %d, htotal %d,\nvfp %d, vs %d, vbp %d, vact %d, vtotal %d, rd_dly %d\n"*/);
      vdInit_LT8918L_State(iVar2);
      break;
    case 0x72:
      bVar1 = param_3[1];
      uVar6 = bVar1 - 0x30;
      if (9 < uVar6) {
        uVar8 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar6 = uVar8 - 0x57;
        }
        else {
          uVar6 = uVar8 - 0x37;
          if (0x19 < uVar8 - 0x41) {
            uVar6 = 0;
          }
        }
      }
      bVar1 = param_3[2];
      uVar8 = bVar1 - 0x30;
      if (9 < uVar8) {
        uVar3 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar8 = uVar3 - 0x57;
        }
        else {
          uVar8 = uVar3 - 0x37;
          if (0x19 < uVar3 - 0x41) {
            uVar8 = 0;
          }
        }
      }
      bVar1 = param_3[3];
      uVar3 = bVar1 - 0x30;
      if (9 < uVar3) {
        uVar4 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar3 = uVar4 - 0x57;
        }
        else {
          uVar3 = uVar4 - 0x37;
          if (0x19 < uVar4 - 0x41) {
            uVar3 = 0;
          }
        }
      }
      bVar1 = param_3[4];
      uVar4 = bVar1 - 0x30;
      if (9 < uVar4) {
        uVar5 = (uint)bVar1;
        if (bVar1 - 0x61 < 6) {
          uVar4 = uVar5 - 0x57;
        }
        else {
          uVar4 = uVar5 - 0x37;
          if (0x19 < uVar5 - 0x41) {
            uVar4 = 0;
          }
        }
      }
      _rd_dly = (short)uVar6 * 0x1000 + (short)uVar8 * 0x100 + (short)uVar3 * 0x10 + (short)uVar4;
      break;
    case 0x73:
      reset_camera2(iVar2);
    }
  }
  return param_4;
}


