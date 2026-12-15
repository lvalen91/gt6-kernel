
void FUN_00008460(undefined8 *param_1)

{
  uint uVar1;
  uint uVar2;
  undefined4 uVar3;
  bool bVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  ulong uVar9;
  undefined8 uVar10;
  undefined4 uVar11;
  undefined4 uVar12;
  int iVar13;
  int iVar14;
  int iVar15;
  uint uVar16;
  uint uVar17;
  undefined1 local_6c [4];
  byte local_68 [4];
  char local_64 [4];
  
  uVar5 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenChip");
  local_64[0] = (char)uVar5;
  uVar16 = (uint)uVar5;
  uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenBitDepth");
  bVar4 = (int)uVar6 == 0;
  uVar6 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"PanelType");
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenWidth");
  iVar14 = (int)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenHeight");
  iVar15 = (int)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"FrameRate");
  uVar11 = (undefined4)uVar7;
  uVar7 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"isLandScreen");
  uVar8 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"EDPDriveStrength");
  local_68[0] = 0;
  uVar3 = (undefined4)uVar8;
  uVar8 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"ScreenOrigin");
  uVar9 = FUN_00012fa0((byte *)"zxw_Config",(byte *)"NDebug");
  uVar1 = uVar16 & 0xff;
  local_6c[0] = (undefined1)uVar9;
  DAT_000d10e0 = uVar1;
  FUN_00008124();
  if ((uVar16 & 0xfc) != 100) {
    uVar10 = FUN_00007e28();
    if ((int)uVar10 != 0) {
      return;
    }
    FUN_00010d3c(3000);
  }
  iVar13 = (int)uVar6;
  uVar17 = (uint)bVar4;
  if ((uVar5 & 0xff) != 0) {
    FUN_000081fc();
    FUN_00008398();
    uVar2 = uVar16 & 0xff;
    DAT_000d10c4 = uVar1;
    DAT_000d10c8 = iVar13;
    DAT_000d10cc = iVar14;
    DAT_000d10d0 = iVar15;
    DAT_000d10d4 = uVar17;
    DAT_000d10d8 = uVar11;
    DAT_000d10dc = uVar3;
    switch(uVar2) {
    case 1:
switchD_000085ec_caseD_1:
      FUN_00008c50(param_1,iVar13,iVar14,iVar15);
      break;
    case 2:
      goto switchD_000085ec_caseD_2;
    case 3:
switchD_000085ec_caseD_3:
      uVar12 = 0x702;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1869]
      ;
LAB_000087b0:
      *(undefined4 *)(param_1 + 1) = uVar12;
      break;
    case 4:
switchD_000085ec_caseD_4:
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2156]
      ;
      *(undefined4 *)(param_1 + 1) = 0xb04;
      break;
    case 5:
switchD_000085ec_caseD_5:
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2202]
      ;
      *(undefined4 *)(param_1 + 1) = 0xa8a;
      break;
    case 6:
switchD_000085ec_caseD_6:
      FUN_0000ac18(param_1,iVar13,iVar14,iVar15);
      break;
    case 7:
switchD_000085ec_caseD_7:
      uVar10 = FUN_0000ab2c((ulong)bVar4,iVar13);
      if (-1 < (int)uVar10) {
        if ((uVar16 & 0xff) == 7) {
          FUN_0000ad08(param_1,iVar13,iVar14,iVar15);
        }
        else {
          FUN_0000ac18(param_1,iVar13,iVar14,iVar15);
          local_64[0] = '\x06';
        }
        break;
      }
      switch(uVar16 & 0xff) {
      case 1:
        goto switchD_000085ec_caseD_1;
      case 2:
        goto switchD_00008a44_caseD_2;
      case 3:
        goto switchD_000085ec_caseD_3;
      case 4:
        goto switchD_000085ec_caseD_4;
      case 5:
        goto switchD_000085ec_caseD_5;
      case 6:
        goto switchD_000085ec_caseD_6;
      case 7:
        FUN_0000ad08(param_1,iVar13,iVar14,iVar15);
        break;
      default:
        goto switchD_000085ec_caseD_16;
      }
    case 8:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2158]
      ;
      *(undefined4 *)(param_1 + 1) = 0x9c5;
      break;
    case 9:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1881]
      ;
      *(undefined4 *)(param_1 + 1) = 0x710;
      break;
    case 10:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2160]
      ;
      *(undefined4 *)(param_1 + 1) = 0x9b9;
      break;
    case 0xb:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2148]
      ;
      *(undefined4 *)(param_1 + 1) = 0xa11;
      break;
    case 0xc:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2202]
      ;
      *(undefined4 *)(param_1 + 1) = 0xdc8;
      break;
    case 0xd:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>8394icVideo</PanelName>\n<PanelDescription>8201ic video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizonta ...[TRUNC len2184]
      ;
      *(undefined4 *)(param_1 + 1) = 0x138f;
      break;
    case 0xe:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2155]
      ;
      *(undefined4 *)(param_1 + 1) = 0xc6c;
      break;
    case 0xf:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1866]
      ;
      *(undefined4 *)(param_1 + 1) = 0x6ff;
      break;
    case 0x10:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1838]
      ;
      *(undefined4 *)(param_1 + 1) = 0x6e7;
      break;
    case 0x11:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2159]
      ;
      *(undefined4 *)(param_1 + 1) = 0xad7;
      break;
    case 0x12:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len2158]
      ;
      *(undefined4 *)(param_1 + 1) = 0x9c5;
      break;
    case 0x13:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1878]
      ;
      *(undefined4 *)(param_1 + 1) = 0x70d;
      break;
    case 0x14:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1881]
      ;
      *(undefined4 *)(param_1 + 1) = 0x710;
      break;
    case 0x15:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1896]
      ;
      *(undefined4 *)(param_1 + 1) = 0x71d;
      break;
    case 0x17:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      DAT_0005648c = FUN_00008f70();
      if (DAT_0005648c != -1) {
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1908]
        ;
        *(undefined4 *)(param_1 + 1) = 0x72e;
        break;
      }
    case 0x16:
    case 0x18:
    case 0x19:
    case 0x1a:
    case 0x1b:
    case 0x1c:
    case 0x1d:
    case 0x1e:
    case 0x1f:
    case 0x20:
    case 0x21:
    case 0x22:
    case 0x23:
    case 0x24:
    case 0x25:
    case 0x26:
switchD_000085ec_caseD_16:
      local_64[0] = '\x01';
      FUN_00008c50(param_1,iVar13,iVar14,iVar15);
      break;
    case 0x27:
      DAT_000d10c4 = uVar1;
      DAT_000d10c8 = iVar13;
      DAT_000d10cc = iVar14;
      DAT_000d10d0 = iVar15;
      DAT_000d10d4 = uVar17;
      DAT_000d10d8 = uVar11;
      DAT_000d10dc = uVar3;
      FUN_0000be60(param_1,iVar13);
      local_64[0] = '\'';
      break;
    default:
      switch(uVar2) {
      case 100:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1787]
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b7;
        break;
      case 0x65:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1786]
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b6;
        break;
      case 0x66:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1786]
        ;
        *(undefined4 *)(param_1 + 1) = 0x6b6;
        break;
      case 0x67:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1756]
        ;
        *(undefined4 *)(param_1 + 1) = 0x699;
        break;
      default:
        DAT_000d10c4 = uVar1;
        DAT_000d10c8 = iVar13;
        DAT_000d10cc = iVar14;
        DAT_000d10d0 = iVar15;
        DAT_000d10d4 = uVar17;
        DAT_000d10d8 = uVar11;
        DAT_000d10dc = uVar3;
        if (uVar2 != 0x56) goto switchD_000085ec_caseD_16;
        uVar12 = 0x6ec;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1845]
        ;
        goto LAB_000087b0;
      }
    }
LAB_00008af4:
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: ChipType, %d, panel_type, %d\n");
    (**(code **)(DAT_000d0d40 + 0x58))(L"MipiConventerChip",&DAT_00056038,3,1,local_64);
    if ((iVar14 < iVar15) && ((int)uVar7 == 0)) {
      local_68[0] = 0;
    }
    else {
      local_68[0] = 3;
      if ((int)uVar7 != 0) {
        local_68[0] = 0;
      }
    }
    if ((int)uVar8 != 0) {
      local_68[0] = local_68[0] + 2;
    }
    local_68[0] = local_68[0] & 3;
    if (local_64[0] == 'g') {
      local_68[0] = 0;
    }
    (**(code **)(DAT_000d0d40 + 0x58))(L"ScreenRotation",&DAT_00056038,3,1,local_68);
    (**(code **)(DAT_000d0d40 + 0x58))(L"NDebug",&DAT_00056038,3,1,local_6c);
    FUN_00003660(0x80000000,(byte *)"NDebug : %d\n");
    FUN_00003660(0x80000000,(byte *)"DisplayDxe: ChipType, %d, panel_type, %d isLandScreen, %d \n");
    return;
  }
  FUN_00008398();
  DAT_000d10c4 = uVar1;
  DAT_000d10c8 = iVar13;
  DAT_000d10cc = iVar14;
  DAT_000d10d0 = iVar15;
  DAT_000d10d4 = uVar17;
  DAT_000d10d8 = uVar11;
  DAT_000d10dc = uVar3;
  uVar6 = FUN_00007b9c();
  if (-1 < (int)uVar6) {
    local_64[0] = '\0';
    if (iVar15 == 0 && iVar14 == 0) {
      iVar15 = 0x438;
      iVar14 = 0x780;
    }
    else if ((iVar14 == 0x780) && (iVar15 == 0x4b0)) {
      if (iVar13 == 0xc) {
        uVar11 = 0x6ed;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1846]
        ;
      }
      else if (iVar13 == 0xd) {
        uVar11 = 0x6ec;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1845]
        ;
      }
      else {
        uVar11 = 0x6ea;
        *param_1 = 
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horiz ...[TRUNC len1843]
        ;
      }
      *(undefined4 *)(param_1 + 1) = uVar11;
      iVar14 = 0x780;
      iVar15 = 0x4b0;
      goto LAB_00008af4;
    }
    if (((iVar13 == 0x50) && (iVar14 == 0x780)) && (iVar15 == 0x438)) {
      iVar14 = 0x780;
      *param_1 = 
      "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<PanelName>CM546B1Video</PanelName>\n<PanelDescription>CM546B1 video mode dsi truly panel</PanelDescription>\n<Group id=\"Active Timing\">\n <Horizon ...[TRUNC len1844]
      ;
      *(undefined4 *)(param_1 + 1) = 0x6ed;
    }
    goto LAB_00008af4;
  }
switchD_000085ec_caseD_2:
  uVar10 = FUN_00008ef4();
  if (-1 < (int)uVar10) {
    local_64[0] = '\x02';
    FUN_00008d70(param_1,iVar13,iVar14,iVar15);
    goto LAB_00008af4;
  }
  if ((uVar16 & 0xff) == 2) {
switchD_00008a44_caseD_2:
    FUN_00008d70(param_1,iVar13,iVar14,iVar15);
    goto LAB_00008af4;
  }
  if ((uVar16 & 0xff) != 1) {
    if ((uVar5 & 0xff) == 0) goto switchD_000085ec_caseD_7;
    goto switchD_000085ec_caseD_16;
  }
  goto switchD_000085ec_caseD_1;
}


