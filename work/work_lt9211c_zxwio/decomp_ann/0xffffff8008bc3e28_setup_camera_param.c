/* setup_camera_param @ 0xffffff8008bc3e28/*setup_camera_param*/ body ffffff8008bc3e28-ffffff8008bc510f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void setup_camera_param(long param_1,long param_2,int param_3)

{
  byte bVar1;
  char cVar2;
  undefined1 uVar3;
  uint uVar4;
  short sVar5;
  short sVar6;
  int iVar7;
  int iVar8;
  int iVar9;
  byte *pbVar10;
  ulong uVar11;
  ulong uVar12;
  char cVar13;
  short sVar14;
  long lVar15;
  byte **ppbVar16;
  long lVar17;
  undefined1 *puStack_570;
  byte *apbStack_568 [4];
  byte *pbStack_548;
  byte *pbStack_540;
  byte *pbStack_538;
  byte *pbStack_530;
  char *pcStack_520;
  char *pcStack_518;
  byte *pbStack_510;
  char *pcStack_508;
  char *pcStack_500;
  char *pcStack_4f8;
  char *pcStack_4f0;
  char *pcStack_4e8;
  char *pcStack_4e0;
  char *pcStack_4d8;
  char *pcStack_4d0;
  char *pcStack_4c8;
  char *pcStack_4c0;
  char *pcStack_4b8;
  char *pcStack_4b0;
  char *pcStack_4a8;
  char *pcStack_4a0;
  char *pcStack_498;
  char *pcStack_490;
  char *pcStack_488;
  char *pcStack_480;
  char *pcStack_478;
  char *pcStack_470;
  char *pcStack_468;
  undefined1 auStack_248 [512];
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  if (param_3 == 0) {
    memset(auStack_248,0,0x200);
    memset(apbStack_568,0,800);
    memset(auStack_248,0,0x200);
    lVar15 = param_2 + -1;
    lVar17 = param_2 + -2;
    printk(0xffffff8009a33c2a/*<KERN_3>"param : count=%d, buf[%d]=0x%02x, buf[%d]=0x%02x, %s\n"*/,param_2,lVar15,*(undefined1 *)(param_1 + lVar15),lVar17,
           *(undefined1 *)(param_1 + lVar17),param_1);
    if ((*(char *)(param_1 + lVar15) == '\r') || (*(char *)(param_1 + lVar15) == '\n')) {
      if ((*(char *)(param_1 + lVar17) == '\r') ||
         (param_2 = lVar15, *(char *)(param_1 + lVar17) == '\n')) {
        param_2 = lVar17;
      }
      printk(0xffffff8009a33c62/*<KERN_3>"param : count=%d\n"*/,param_2);
    }
    memcpy(auStack_248,param_1,param_2);
    puStack_570 = auStack_248;
    pbVar10 = (byte *)strsep(&puStack_570,0xffffff8009a284c1/*","*/);
    if (pbVar10 != (byte *)0x0) {
      iVar9 = 0;
      ppbVar16 = apbStack_568;
      do {
        *ppbVar16 = pbVar10;
        iVar9 = iVar9 + 1;
        pbVar10 = (byte *)strsep(&puStack_570,0xffffff8009a284c1/*","*/);
        ppbVar16 = ppbVar16 + 1;
      } while (pbVar10 != (byte *)0x0);
      if (iVar9 != 0) {
        iVar7 = strlen(apbStack_568[0]);
        bVar1 = *apbStack_568[0];
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            apbStack_568[0] = apbStack_568[0] + 1;
          }
          do {
            bVar1 = *apbStack_568[0];
            if (bVar1 != 0) {
              apbStack_568[0] = apbStack_568[0] + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        _g_mstLt9211cVideoTiming = CONCAT26(sVar14,_g_mstLt9211cVideoTiming);
        iVar7 = strlen(apbStack_568[1]);
        bVar1 = *apbStack_568[1];
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            apbStack_568[1] = apbStack_568[1] + 1;
          }
          do {
            bVar1 = *apbStack_568[1];
            if (bVar1 != 0) {
              apbStack_568[1] = apbStack_568[1] + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df83c = CONCAT62(uRamffffff800a2df83c._2_6_,sVar14);
        iVar7 = strlen(apbStack_568[2]);
        bVar1 = *apbStack_568[2];
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            apbStack_568[2] = apbStack_568[2] + 1;
          }
          do {
            bVar1 = *apbStack_568[2];
            if (bVar1 != 0) {
              apbStack_568[2] = apbStack_568[2] + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        _g_mstLt9211cVideoTiming = CONCAT62(g_mstLt9211cVideoTiming_2,sVar14);
        iVar7 = strlen(apbStack_568[3]);
        bVar1 = *apbStack_568[3];
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            apbStack_568[3] = apbStack_568[3] + 1;
          }
          do {
            bVar1 = *apbStack_568[3];
            if (bVar1 != 0) {
              apbStack_568[3] = apbStack_568[3] + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        _g_mstLt9211cVideoTiming = CONCAT22(sVar14,_g_mstLt9211cVideoTiming);
        iVar7 = strlen(pbStack_548);
        bVar1 = *pbStack_548;
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            pbStack_548 = pbStack_548 + 1;
          }
          do {
            bVar1 = *pbStack_548;
            if (bVar1 != 0) {
              pbStack_548 = pbStack_548 + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        sVar6 = (short)g_mstLt9211cVideoTiming_2;
        sVar5 = _g_mstLt9211cVideoTiming + sVar14;
        _g_mstLt9211cVideoTiming = CONCAT24(sVar14,_g_mstLt9211cVideoTiming);
        uRamffffff800a2df834 =
             CONCAT62(uRamffffff800a2df834._2_6_,sVar5 + sVar6 + g_mstLt9211cVideoTiming_2._4_2_);
        iVar7 = strlen(pbStack_540);
        bVar1 = *pbStack_540;
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            pbStack_540 = pbStack_540 + 1;
          }
          do {
            bVar1 = *pbStack_540;
            if (bVar1 != 0) {
              pbStack_540 = pbStack_540 + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df834._0_4_ = CONCAT22(sVar14,(ushort)uRamffffff800a2df834);
        iVar7 = strlen(pbStack_538);
        bVar1 = *pbStack_538;
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            pbStack_538 = pbStack_538 + 1;
          }
          do {
            bVar1 = *pbStack_538;
            if (bVar1 != 0) {
              pbStack_538 = pbStack_538 + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df834._0_6_ = CONCAT24(sVar14,(undefined4)uRamffffff800a2df834);
        iVar7 = strlen(pbStack_530);
        bVar1 = *pbStack_530;
        sVar14 = 0;
        if (bVar1 != 0) {
          sVar14 = bVar1 - 0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (bVar1 != 0) {
            pbStack_530 = pbStack_530 + 1;
          }
          do {
            bVar1 = *pbStack_530;
            if (bVar1 != 0) {
              pbStack_530 = pbStack_530 + 1;
              sVar14 = (ushort)bVar1 + sVar14 * 10 + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        sVar6 = uRamffffff800a2df834._4_2_;
        sVar5 = uRamffffff800a2df834._2_2_ + sVar14;
        uRamffffff800a2df834 = CONCAT26(sVar14,(undefined6)uRamffffff800a2df834);
        uRamffffff800a2df83c._0_4_ =
             CONCAT22(sVar5 + sVar6 + (short)uRamffffff800a2df83c,(short)uRamffffff800a2df83c);
        iVar7 = strlen(pcStack_520);
        cVar2 = *pcStack_520;
        cVar13 = '\0';
        if (cVar2 != '\0') {
          cVar13 = cVar2 + -0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (cVar2 != '\0') {
            pcStack_520 = pcStack_520 + 1;
          }
          do {
            cVar2 = *pcStack_520;
            if (cVar2 != '\0') {
              pcStack_520 = pcStack_520 + 1;
              cVar13 = cVar2 + cVar13 * '\n' + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df844 = CONCAT11(uRamffffff800a2df844._1_1_,cVar13);
        iVar7 = strlen(pcStack_518);
        cVar2 = *pcStack_518;
        cVar13 = '\0';
        if (cVar2 != '\0') {
          cVar13 = cVar2 + -0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (cVar2 != '\0') {
            pcStack_518 = pcStack_518 + 1;
          }
          do {
            cVar2 = *pcStack_518;
            if (cVar2 != '\0') {
              pcStack_518 = pcStack_518 + 1;
              cVar13 = cVar2 + cVar13 * '\n' + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df844 = CONCAT11(cVar13,(undefined1)uRamffffff800a2df844);
        iVar8 = strlen(pbStack_510);
        bVar1 = *pbStack_510;
        iVar7 = 0;
        if (bVar1 != 0) {
          iVar7 = bVar1 - 0x30;
        }
        iVar8 = iVar8 + -1;
        if (iVar8 != 0) {
          if (bVar1 != 0) {
            pbStack_510 = pbStack_510 + 1;
          }
          do {
            if (*pbStack_510 != 0) {
              iVar7 = (uint)*pbStack_510 + iVar7 * 10 + -0x30;
              pbStack_510 = pbStack_510 + 1;
            }
            iVar8 = iVar8 + -1;
          } while (iVar8 != 0);
        }
        uRamffffff800a2df83c = CONCAT44(iVar7,(undefined4)uRamffffff800a2df83c);
        iVar7 = strlen(pcStack_508);
        cVar13 = *pcStack_508;
        cRamffffff800a2df846 = '\0';
        if (cVar13 != '\0') {
          cRamffffff800a2df846 = cVar13 + -0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (cVar13 != '\0') {
            pcStack_508 = pcStack_508 + 1;
          }
          do {
            cVar13 = *pcStack_508;
            if (cVar13 != '\0') {
              pcStack_508 = pcStack_508 + 1;
              cRamffffff800a2df846 = cVar13 + cRamffffff800a2df846 * '\n' + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uVar4 = 0;
        if ((ushort)uRamffffff800a2df834 != 0) {
          uVar4 = uRamffffff800a2df83c._4_4_ / (ushort)uRamffffff800a2df834;
        }
        uVar3 = 0;
        if (uRamffffff800a2df83c._2_2_ != 0) {
          uVar3 = (undefined1)(uVar4 / uRamffffff800a2df83c._2_2_);
        }
        uRamffffff800a2df847 = CONCAT71(uRamffffff800a2df847._1_7_,uVar3);
        iVar7 = strlen(pcStack_500);
        cVar2 = *pcStack_500;
        cVar13 = '\0';
        if (cVar2 != '\0') {
          cVar13 = cVar2 + -0x30;
        }
        iVar7 = iVar7 + -1;
        if (iVar7 != 0) {
          if (cVar2 != '\0') {
            pcStack_500 = pcStack_500 + 1;
          }
          do {
            cVar2 = *pcStack_500;
            if (cVar2 != '\0') {
              pcStack_500 = pcStack_500 + 1;
              cVar13 = cVar2 + cVar13 * '\n' + -0x30;
            }
            iVar7 = iVar7 + -1;
          } while (iVar7 != 0);
        }
        uRamffffff800a2df847._0_2_ = CONCAT11(cVar13,(undefined1)uRamffffff800a2df847);
        if (cVar13 == '\f' || cVar13 == '\a') {
          if (iVar9 == 0x1b) {
            iVar9 = strlen(pcStack_4f8);
            cVar2 = *pcStack_4f8;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4f8 = pcStack_4f8 + 1;
              }
              do {
                cVar2 = *pcStack_4f8;
                if (cVar2 != '\0') {
                  pcStack_4f8 = pcStack_4f8 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847._0_3_ = CONCAT12(cVar13,(undefined2)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4f0);
            cVar2 = *pcStack_4f0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4f0 = pcStack_4f0 + 1;
              }
              do {
                cVar2 = *pcStack_4f0;
                if (cVar2 != '\0') {
                  pcStack_4f0 = pcStack_4f0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847._0_4_ = CONCAT13(cVar13,(undefined3)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4e8);
            cVar2 = *pcStack_4e8;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4e8 = pcStack_4e8 + 1;
              }
              do {
                cVar2 = *pcStack_4e8;
                if (cVar2 != '\0') {
                  pcStack_4e8 = pcStack_4e8 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847._0_5_ = CONCAT14(cVar13,(undefined4)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4e0);
            cVar2 = *pcStack_4e0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4e0 = pcStack_4e0 + 1;
              }
              do {
                cVar2 = *pcStack_4e0;
                if (cVar2 != '\0') {
                  pcStack_4e0 = pcStack_4e0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847._0_6_ = CONCAT15(cVar13,(undefined5)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4d8);
            cVar2 = *pcStack_4d8;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4d8 = pcStack_4d8 + 1;
              }
              do {
                cVar2 = *pcStack_4d8;
                if (cVar2 != '\0') {
                  pcStack_4d8 = pcStack_4d8 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847._0_7_ = CONCAT16(cVar13,(undefined6)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4d0);
            cVar2 = *pcStack_4d0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4d0 = pcStack_4d0 + 1;
              }
              do {
                cVar2 = *pcStack_4d0;
                if (cVar2 != '\0') {
                  pcStack_4d0 = pcStack_4d0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df847 = CONCAT17(cVar13,(undefined7)uRamffffff800a2df847);
            iVar9 = strlen(pcStack_4c8);
            cVar13 = *pcStack_4c8;
            cRamffffff800a2df84f = '\0';
            if (cVar13 != '\0') {
              cRamffffff800a2df84f = cVar13 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar13 != '\0') {
                pcStack_4c8 = pcStack_4c8 + 1;
              }
              do {
                cVar13 = *pcStack_4c8;
                if (cVar13 != '\0') {
                  pcStack_4c8 = pcStack_4c8 + 1;
                  cRamffffff800a2df84f = cVar13 + cRamffffff800a2df84f * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            iVar9 = strlen(pcStack_4c0);
            cVar2 = *pcStack_4c0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4c0 = pcStack_4c0 + 1;
              }
              do {
                cVar2 = *pcStack_4c0;
                if (cVar2 != '\0') {
                  pcStack_4c0 = pcStack_4c0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df85c = CONCAT31(uRamffffff800a2df85c._1_3_,cVar13);
            iVar9 = strlen(pcStack_4b8);
            cVar2 = *pcStack_4b8;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4b8 = pcStack_4b8 + 1;
              }
              do {
                cVar2 = *pcStack_4b8;
                if (cVar2 != '\0') {
                  pcStack_4b8 = pcStack_4b8 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df85c._0_2_ = CONCAT11(cVar13,(undefined1)uRamffffff800a2df85c);
            iVar9 = strlen(pcStack_4b0);
            cVar2 = *pcStack_4b0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4b0 = pcStack_4b0 + 1;
              }
              do {
                cVar2 = *pcStack_4b0;
                if (cVar2 != '\0') {
                  pcStack_4b0 = pcStack_4b0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df85c._0_3_ = CONCAT12(cVar13,(undefined2)uRamffffff800a2df85c);
            iVar9 = strlen(pcStack_4a8);
            cVar2 = *pcStack_4a8;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4a8 = pcStack_4a8 + 1;
              }
              do {
                cVar2 = *pcStack_4a8;
                if (cVar2 != '\0') {
                  pcStack_4a8 = pcStack_4a8 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df85c = CONCAT13(cVar13,(undefined3)uRamffffff800a2df85c);
            iVar9 = strlen(pcStack_4a0);
            cVar2 = *pcStack_4a0;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_4a0 = pcStack_4a0 + 1;
              }
              do {
                cVar2 = *pcStack_4a0;
                if (cVar2 != '\0') {
                  pcStack_4a0 = pcStack_4a0 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            uRamffffff800a2df860 = CONCAT11(uRamffffff800a2df860._1_1_,cVar13);
            iVar9 = strlen(pcStack_498);
            cVar2 = *pcStack_498;
            cVar13 = '\0';
            if (cVar2 != '\0') {
              cVar13 = cVar2 + -0x30;
            }
            iVar9 = iVar9 + -1;
            if (iVar9 != 0) {
              if (cVar2 != '\0') {
                pcStack_498 = pcStack_498 + 1;
              }
              do {
                cVar2 = *pcStack_498;
                if (cVar2 != '\0') {
                  pcStack_498 = pcStack_498 + 1;
                  cVar13 = cVar2 + cVar13 * '\n' + -0x30;
                }
                iVar9 = iVar9 + -1;
              } while (iVar9 != 0);
            }
            goto LAB_ffffff8008bc50e8;
          }
        }
        else if ((cVar13 == '\x01') && (iVar9 == 0x21)) {
          iVar9 = strlen(pcStack_4f8);
          cVar13 = *pcStack_4f8;
          cRamffffff800a2df850 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df850 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4f8 = pcStack_4f8 + 1;
            }
            do {
              cVar13 = *pcStack_4f8;
              if (cVar13 != '\0') {
                pcStack_4f8 = pcStack_4f8 + 1;
                cRamffffff800a2df850 = cVar13 + cRamffffff800a2df850 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4f0);
          cVar13 = *pcStack_4f0;
          cRamffffff800a2df851 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df851 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4f0 = pcStack_4f0 + 1;
            }
            do {
              cVar13 = *pcStack_4f0;
              if (cVar13 != '\0') {
                pcStack_4f0 = pcStack_4f0 + 1;
                cRamffffff800a2df851 = cVar13 + cRamffffff800a2df851 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4e8);
          cVar13 = *pcStack_4e8;
          cRamffffff800a2df852 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df852 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4e8 = pcStack_4e8 + 1;
            }
            do {
              cVar13 = *pcStack_4e8;
              if (cVar13 != '\0') {
                pcStack_4e8 = pcStack_4e8 + 1;
                cRamffffff800a2df852 = cVar13 + cRamffffff800a2df852 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4e0);
          cVar13 = *pcStack_4e0;
          cRamffffff800a2df853 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df853 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4e0 = pcStack_4e0 + 1;
            }
            do {
              cVar13 = *pcStack_4e0;
              if (cVar13 != '\0') {
                pcStack_4e0 = pcStack_4e0 + 1;
                cRamffffff800a2df853 = cVar13 + cRamffffff800a2df853 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4d8);
          cVar13 = *pcStack_4d8;
          cRamffffff800a2df854 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df854 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4d8 = pcStack_4d8 + 1;
            }
            do {
              cVar13 = *pcStack_4d8;
              if (cVar13 != '\0') {
                pcStack_4d8 = pcStack_4d8 + 1;
                cRamffffff800a2df854 = cVar13 + cRamffffff800a2df854 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4d0);
          cVar2 = *pcStack_4d0;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_4d0 = pcStack_4d0 + 1;
            }
            do {
              cVar2 = *pcStack_4d0;
              if (cVar2 != '\0') {
                pcStack_4d0 = pcStack_4d0 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df847._0_7_ = CONCAT16(cVar13,(undefined6)uRamffffff800a2df847);
          iVar9 = strlen(pcStack_4c8);
          cVar13 = *pcStack_4c8;
          cRamffffff800a2df855 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df855 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4c8 = pcStack_4c8 + 1;
            }
            do {
              cVar13 = *pcStack_4c8;
              if (cVar13 != '\0') {
                pcStack_4c8 = pcStack_4c8 + 1;
                cRamffffff800a2df855 = cVar13 + cRamffffff800a2df855 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4c0);
          cVar13 = *pcStack_4c0;
          cRamffffff800a2df856 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df856 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4c0 = pcStack_4c0 + 1;
            }
            do {
              cVar13 = *pcStack_4c0;
              if (cVar13 != '\0') {
                pcStack_4c0 = pcStack_4c0 + 1;
                cRamffffff800a2df856 = cVar13 + cRamffffff800a2df856 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4b8);
          cVar13 = *pcStack_4b8;
          cRamffffff800a2df857 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df857 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4b8 = pcStack_4b8 + 1;
            }
            do {
              cVar13 = *pcStack_4b8;
              if (cVar13 != '\0') {
                pcStack_4b8 = pcStack_4b8 + 1;
                cRamffffff800a2df857 = cVar13 + cRamffffff800a2df857 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4b0);
          cVar13 = *pcStack_4b0;
          cRamffffff800a2df858 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df858 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4b0 = pcStack_4b0 + 1;
            }
            do {
              cVar13 = *pcStack_4b0;
              if (cVar13 != '\0') {
                pcStack_4b0 = pcStack_4b0 + 1;
                cRamffffff800a2df858 = cVar13 + cRamffffff800a2df858 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4a8);
          cVar13 = *pcStack_4a8;
          cRamffffff800a2df859 = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df859 = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4a8 = pcStack_4a8 + 1;
            }
            do {
              cVar13 = *pcStack_4a8;
              if (cVar13 != '\0') {
                pcStack_4a8 = pcStack_4a8 + 1;
                cRamffffff800a2df859 = cVar13 + cRamffffff800a2df859 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_4a0);
          cVar13 = *pcStack_4a0;
          cRamffffff800a2df85a = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df85a = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_4a0 = pcStack_4a0 + 1;
            }
            do {
              cVar13 = *pcStack_4a0;
              if (cVar13 != '\0') {
                pcStack_4a0 = pcStack_4a0 + 1;
                cRamffffff800a2df85a = cVar13 + cRamffffff800a2df85a * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_498);
          cVar13 = *pcStack_498;
          cRamffffff800a2df85b = '\0';
          if (cVar13 != '\0') {
            cRamffffff800a2df85b = cVar13 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar13 != '\0') {
              pcStack_498 = pcStack_498 + 1;
            }
            do {
              cVar13 = *pcStack_498;
              if (cVar13 != '\0') {
                pcStack_498 = pcStack_498 + 1;
                cRamffffff800a2df85b = cVar13 + cRamffffff800a2df85b * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          iVar9 = strlen(pcStack_490);
          cVar2 = *pcStack_490;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_490 = pcStack_490 + 1;
            }
            do {
              cVar2 = *pcStack_490;
              if (cVar2 != '\0') {
                pcStack_490 = pcStack_490 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df85c = CONCAT31(uRamffffff800a2df85c._1_3_,cVar13);
          iVar9 = strlen(pcStack_488);
          cVar2 = *pcStack_488;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_488 = pcStack_488 + 1;
            }
            do {
              cVar2 = *pcStack_488;
              if (cVar2 != '\0') {
                pcStack_488 = pcStack_488 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df85c._0_2_ = CONCAT11(cVar13,(undefined1)uRamffffff800a2df85c);
          iVar9 = strlen(pcStack_480);
          cVar2 = *pcStack_480;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_480 = pcStack_480 + 1;
            }
            do {
              cVar2 = *pcStack_480;
              if (cVar2 != '\0') {
                pcStack_480 = pcStack_480 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df85c._0_3_ = CONCAT12(cVar13,(undefined2)uRamffffff800a2df85c);
          iVar9 = strlen(pcStack_478);
          cVar2 = *pcStack_478;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_478 = pcStack_478 + 1;
            }
            do {
              cVar2 = *pcStack_478;
              if (cVar2 != '\0') {
                pcStack_478 = pcStack_478 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df85c = CONCAT13(cVar13,(undefined3)uRamffffff800a2df85c);
          iVar9 = strlen(pcStack_470);
          cVar2 = *pcStack_470;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_470 = pcStack_470 + 1;
            }
            do {
              cVar2 = *pcStack_470;
              if (cVar2 != '\0') {
                pcStack_470 = pcStack_470 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
          uRamffffff800a2df860 = CONCAT11(uRamffffff800a2df860._1_1_,cVar13);
          iVar9 = strlen(pcStack_468);
          cVar2 = *pcStack_468;
          cVar13 = '\0';
          if (cVar2 != '\0') {
            cVar13 = cVar2 + -0x30;
          }
          iVar9 = iVar9 + -1;
          if (iVar9 != 0) {
            if (cVar2 != '\0') {
              pcStack_468 = pcStack_468 + 1;
            }
            do {
              cVar2 = *pcStack_468;
              if (cVar2 != '\0') {
                pcStack_468 = pcStack_468 + 1;
                cVar13 = cVar2 + cVar13 * '\n' + -0x30;
              }
              iVar9 = iVar9 + -1;
            } while (iVar9 != 0);
          }
LAB_ffffff8008bc50e8:
          uRamffffff800a2df860 = CONCAT11(cVar13,(undefined1)uRamffffff800a2df860);
          g_Lt9211cProbe = 1;
        }
        uVar11 = uRamffffff800a2df83c & 0xffff;
        uVar12 = uRamffffff800a2df847 & 0xff;
        goto LAB_ffffff8008bc3ee0;
      }
    }
    printk(0xffffff8009a33c76/*<KERN_3>"%s param : number=%d\n"*/,0xffffff8009a33c8e/*"setup_camera_param"*/,0);
  }
  else {
    _g_mstLt9211cVideoTiming = 0x3c0003c000a0018;
    uRamffffff800a2df834 = 0x2000a0021041e;
    g_mstLt9211cVideoTiming_2._4_2_ = 0x3c0;
    uRamffffff800a2df83c = 0x295006802ad0280;
    cRamffffff800a2df84f = '\n';
    uRamffffff800a2df847 = 0x1000105000c3c;
    uVar11 = 0x280;
    uVar12 = 0x3c;
    uRamffffff800a2df844 = 0x101;
    uRamffffff800a2df85c = 0x10201;
    uRamffffff800a2df860 = 0x601;
    g_Lt9211cProbe = 1;
    cRamffffff800a2df846 = '\x01';
LAB_ffffff8008bc3ee0:
    printk(0xffffff8009a33ca1/*<KERN_3>"%s Hact=%d, Vact=%d, FrameRate=%d, Lane=%d.\n"*/,0xffffff8009a33c8e/*"setup_camera_param"*/,g_mstLt9211cVideoTiming_2._4_2_,uVar11,uVar12,
           cRamffffff800a2df846);
    if ((uRamffffff800a2df847._1_1_ == '\f') || (uRamffffff800a2df847._1_1_ == '\a')) {
      _g_stTtlRxResolution = _g_mstLt9211cVideoTiming;
      uRamffffff800a14de7a = g_mstLt9211cVideoTiming_2._2_2_;
      uRamffffff800a14de7c = (short)g_mstLt9211cVideoTiming_2;
      uRamffffff800a14de7e = g_mstLt9211cVideoTiming_2._4_2_;
      uRamffffff800a14de80 = (undefined4)uRamffffff800a2df834;
      uRamffffff800a14de84 = uRamffffff800a2df834._6_2_;
      uRamffffff800a14de86 = uRamffffff800a2df834._4_2_;
      uRamffffff800a14de88 = (short)uRamffffff800a2df83c;
      uRamffffff800a14de8a = uRamffffff800a2df83c._2_2_;
    }
    else if (uRamffffff800a2df847._1_1_ == '\x01') {
      _g_stLvdsRxVidTiming = _g_mstLt9211cVideoTiming;
      uRamffffff800a14dde2 = g_mstLt9211cVideoTiming_2._2_2_;
      uRamffffff800a14dde4 = (short)g_mstLt9211cVideoTiming_2;
      uRamffffff800a14ddec = uRamffffff800a2df834._6_2_;
      uRamffffff800a14dde6 = g_mstLt9211cVideoTiming_2._4_2_;
      uRamffffff800a14dde8 = (undefined4)uRamffffff800a2df834;
      uRamffffff800a14ddee = uRamffffff800a2df834._4_2_;
      uRamffffff800a14ddf0 = (undefined4)uRamffffff800a2df83c;
      uRamffffff800a14ddf4 = uRamffffff800a2df83c._4_4_;
      uRamffffff800a14ddf8 = (undefined1)uRamffffff800a2df847;
    }
  }
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


