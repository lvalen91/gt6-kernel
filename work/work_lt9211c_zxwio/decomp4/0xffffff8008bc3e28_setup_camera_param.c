/* setup_camera_param @ 0xffffff8008bc3e28 body ffffff8008bc3e28-ffffff8008bc510f */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void setup_camera_param(void *param_1,ulong param_2,int param_3)

{
  char cVar1;
  uint uVar2;
  short sVar3;
  undefined2 uVar4;
  byte bVar5;
  int iVar6;
  byte *pbVar7;
  ulong uVar8;
  ulong uVar9;
  ulong uVar10;
  ulong uVar11;
  short sVar12;
  int iVar13;
  int iVar14;
  byte **ppbVar15;
  char *pcStack_570;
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
  char acStack_248 [512];
  long lStack_48;
  
  lStack_48 = ___stack_chk_guard;
  if (param_3 == 0) {
    memset(acStack_248,0,0x200);
    memset(apbStack_568,0,800);
    memset(acStack_248,0,0x200);
    uVar8 = param_2 - 1;
    uVar9 = param_2 - 2;
    printk((char *)0xffffff8009a33c2a,param_2,uVar8,(ulong)*(byte *)((long)param_1 + uVar8),uVar9,
           (ulong)*(byte *)((long)param_1 + uVar9),param_1);
    if ((*(char *)((long)param_1 + uVar8) == '\r') || (*(char *)((long)param_1 + uVar8) == '\n')) {
      if ((*(char *)((long)param_1 + uVar9) == '\r') ||
         (param_2 = uVar8, *(char *)((long)param_1 + uVar9) == '\n')) {
        param_2 = uVar9;
      }
      printk((char *)0xffffff8009a33c62,param_2);
    }
    memcpy(acStack_248,param_1,param_2);
    pcStack_570 = acStack_248;
    bVar5 = strsep(&pcStack_570,(char *)0xffffff8009a284c1);
    pbVar7 = (byte *)(ulong)bVar5;
    if (pbVar7 != (byte *)0x0) {
      iVar6 = 0;
      ppbVar15 = apbStack_568;
      do {
        *ppbVar15 = pbVar7;
        iVar6 = iVar6 + 1;
        bVar5 = strsep(&pcStack_570,(char *)0xffffff8009a284c1);
        pbVar7 = (byte *)(ulong)bVar5;
        ppbVar15 = ppbVar15 + 1;
      } while (pbVar7 != (byte *)0x0);
      if (iVar6 != 0) {
        uVar8 = strlen((char *)apbStack_568[0]);
        bVar5 = *apbStack_568[0];
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            apbStack_568[0] = apbStack_568[0] + 1;
          }
          do {
            bVar5 = *apbStack_568[0];
            if (bVar5 != 0) {
              apbStack_568[0] = apbStack_568[0] + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[6] = (char)sVar12;
        g_mstLt9211cVideoTiming[7] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)apbStack_568[1]);
        bVar5 = *apbStack_568[1];
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            apbStack_568[1] = apbStack_568[1] + 1;
          }
          do {
            bVar5 = *apbStack_568[1];
            if (bVar5 != 0) {
              apbStack_568[1] = apbStack_568[1] + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0x10] = (char)sVar12;
        g_mstLt9211cVideoTiming[0x11] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)apbStack_568[2]);
        bVar5 = *apbStack_568[2];
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            apbStack_568[2] = apbStack_568[2] + 1;
          }
          do {
            bVar5 = *apbStack_568[2];
            if (bVar5 != 0) {
              apbStack_568[2] = apbStack_568[2] + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0] = (char)sVar12;
        g_mstLt9211cVideoTiming[1] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)apbStack_568[3]);
        bVar5 = *apbStack_568[3];
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            apbStack_568[3] = apbStack_568[3] + 1;
          }
          do {
            bVar5 = *apbStack_568[3];
            if (bVar5 != 0) {
              apbStack_568[3] = apbStack_568[3] + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[2] = (char)sVar12;
        g_mstLt9211cVideoTiming[3] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)pbStack_548);
        bVar5 = *pbStack_548;
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            pbStack_548 = pbStack_548 + 1;
          }
          do {
            bVar5 = *pbStack_548;
            if (bVar5 != 0) {
              pbStack_548 = pbStack_548 + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        uVar4 = g_mstLt9211cVideoTiming._2_2_;
        sVar3 = g_mstLt9211cVideoTiming._0_2_ + sVar12;
        g_mstLt9211cVideoTiming[4] = (char)sVar12;
        g_mstLt9211cVideoTiming[5] = (char)((ushort)sVar12 >> 8);
        g_mstLt9211cVideoTiming._8_2_ = sVar3 + uVar4 + g_mstLt9211cVideoTiming._6_2_;
        uVar8 = strlen((char *)pbStack_540);
        bVar5 = *pbStack_540;
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            pbStack_540 = pbStack_540 + 1;
          }
          do {
            bVar5 = *pbStack_540;
            if (bVar5 != 0) {
              pbStack_540 = pbStack_540 + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[10] = (char)sVar12;
        g_mstLt9211cVideoTiming[0xb] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)pbStack_538);
        bVar5 = *pbStack_538;
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            pbStack_538 = pbStack_538 + 1;
          }
          do {
            bVar5 = *pbStack_538;
            if (bVar5 != 0) {
              pbStack_538 = pbStack_538 + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0xc] = (char)sVar12;
        g_mstLt9211cVideoTiming[0xd] = (char)((ushort)sVar12 >> 8);
        uVar8 = strlen((char *)pbStack_530);
        bVar5 = *pbStack_530;
        sVar12 = 0;
        if (bVar5 != 0) {
          sVar12 = bVar5 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (bVar5 != 0) {
            pbStack_530 = pbStack_530 + 1;
          }
          do {
            bVar5 = *pbStack_530;
            if (bVar5 != 0) {
              pbStack_530 = pbStack_530 + 1;
              sVar12 = (ushort)bVar5 + sVar12 * 10 + -0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        uVar4 = g_mstLt9211cVideoTiming._12_2_;
        sVar3 = g_mstLt9211cVideoTiming._10_2_ + sVar12;
        g_mstLt9211cVideoTiming[0xe] = (char)sVar12;
        g_mstLt9211cVideoTiming[0xf] = (char)((ushort)sVar12 >> 8);
        g_mstLt9211cVideoTiming._18_2_ = sVar3 + uVar4 + g_mstLt9211cVideoTiming._16_2_;
        uVar8 = strlen(pcStack_520);
        cVar1 = *pcStack_520;
        bVar5 = 0;
        if (cVar1 != '\0') {
          bVar5 = cVar1 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (cVar1 != '\0') {
            pcStack_520 = pcStack_520 + 1;
          }
          do {
            cVar1 = *pcStack_520;
            if (cVar1 != '\0') {
              pcStack_520 = pcStack_520 + 1;
              bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0x18] = bVar5;
        uVar8 = strlen(pcStack_518);
        cVar1 = *pcStack_518;
        bVar5 = 0;
        if (cVar1 != '\0') {
          bVar5 = cVar1 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (cVar1 != '\0') {
            pcStack_518 = pcStack_518 + 1;
          }
          do {
            cVar1 = *pcStack_518;
            if (cVar1 != '\0') {
              pcStack_518 = pcStack_518 + 1;
              bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0x19] = bVar5;
        uVar8 = strlen((char *)pbStack_510);
        bVar5 = *pbStack_510;
        iVar13 = 0;
        if (bVar5 != 0) {
          iVar13 = bVar5 - 0x30;
        }
        iVar14 = (int)uVar8 + -1;
        if (iVar14 != 0) {
          if (bVar5 != 0) {
            pbStack_510 = pbStack_510 + 1;
          }
          do {
            if (*pbStack_510 != 0) {
              iVar13 = (uint)*pbStack_510 + iVar13 * 10 + -0x30;
              pbStack_510 = pbStack_510 + 1;
            }
            iVar14 = iVar14 + -1;
          } while (iVar14 != 0);
        }
        g_mstLt9211cVideoTiming[0x14] = (char)iVar13;
        g_mstLt9211cVideoTiming[0x15] = (char)((uint)iVar13 >> 8);
        g_mstLt9211cVideoTiming[0x16] = (char)((uint)iVar13 >> 0x10);
        g_mstLt9211cVideoTiming[0x17] = (char)((uint)iVar13 >> 0x18);
        uVar8 = strlen(pcStack_508);
        cVar1 = *pcStack_508;
        g_mstLt9211cVideoTiming[0x1a] = 0;
        if (cVar1 != '\0') {
          g_mstLt9211cVideoTiming[0x1a] = cVar1 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (cVar1 != '\0') {
            pcStack_508 = pcStack_508 + 1;
          }
          do {
            cVar1 = *pcStack_508;
            if (cVar1 != '\0') {
              pcStack_508 = pcStack_508 + 1;
              g_mstLt9211cVideoTiming[0x1a] = (cVar1 + g_mstLt9211cVideoTiming[0x1a] * '\n') - 0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        uVar2 = 0;
        if ((ushort)g_mstLt9211cVideoTiming._8_2_ != 0) {
          uVar2 = (uint)g_mstLt9211cVideoTiming._20_4_ / (uint)(ushort)g_mstLt9211cVideoTiming._8_2_
          ;
        }
        bVar5 = 0;
        if ((ushort)g_mstLt9211cVideoTiming._18_2_ != 0) {
          bVar5 = (byte)(uVar2 / (ushort)g_mstLt9211cVideoTiming._18_2_);
        }
        g_mstLt9211cVideoTiming[0x1b] = bVar5;
        uVar8 = strlen(pcStack_500);
        cVar1 = *pcStack_500;
        bVar5 = 0;
        if (cVar1 != '\0') {
          bVar5 = cVar1 - 0x30;
        }
        iVar13 = (int)uVar8 + -1;
        if (iVar13 != 0) {
          if (cVar1 != '\0') {
            pcStack_500 = pcStack_500 + 1;
          }
          do {
            cVar1 = *pcStack_500;
            if (cVar1 != '\0') {
              pcStack_500 = pcStack_500 + 1;
              bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
            }
            iVar13 = iVar13 + -1;
          } while (iVar13 != 0);
        }
        g_mstLt9211cVideoTiming[0x1c] = bVar5;
        if (bVar5 == 0xc || bVar5 == 7) {
          if (iVar6 == 0x1b) {
            uVar8 = strlen(pcStack_4f8);
            cVar1 = *pcStack_4f8;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4f8 = pcStack_4f8 + 1;
              }
              do {
                cVar1 = *pcStack_4f8;
                if (cVar1 != '\0') {
                  pcStack_4f8 = pcStack_4f8 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x1d] = bVar5;
            uVar8 = strlen(pcStack_4f0);
            cVar1 = *pcStack_4f0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4f0 = pcStack_4f0 + 1;
              }
              do {
                cVar1 = *pcStack_4f0;
                if (cVar1 != '\0') {
                  pcStack_4f0 = pcStack_4f0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x1e] = bVar5;
            uVar8 = strlen(pcStack_4e8);
            cVar1 = *pcStack_4e8;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4e8 = pcStack_4e8 + 1;
              }
              do {
                cVar1 = *pcStack_4e8;
                if (cVar1 != '\0') {
                  pcStack_4e8 = pcStack_4e8 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x1f] = bVar5;
            uVar8 = strlen(pcStack_4e0);
            cVar1 = *pcStack_4e0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4e0 = pcStack_4e0 + 1;
              }
              do {
                cVar1 = *pcStack_4e0;
                if (cVar1 != '\0') {
                  pcStack_4e0 = pcStack_4e0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x20] = bVar5;
            uVar8 = strlen(pcStack_4d8);
            cVar1 = *pcStack_4d8;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4d8 = pcStack_4d8 + 1;
              }
              do {
                cVar1 = *pcStack_4d8;
                if (cVar1 != '\0') {
                  pcStack_4d8 = pcStack_4d8 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x21] = bVar5;
            uVar8 = strlen(pcStack_4d0);
            cVar1 = *pcStack_4d0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4d0 = pcStack_4d0 + 1;
              }
              do {
                cVar1 = *pcStack_4d0;
                if (cVar1 != '\0') {
                  pcStack_4d0 = pcStack_4d0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x22] = bVar5;
            uVar8 = strlen(pcStack_4c8);
            cVar1 = *pcStack_4c8;
            g_mstLt9211cVideoTiming[0x23] = 0;
            if (cVar1 != '\0') {
              g_mstLt9211cVideoTiming[0x23] = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4c8 = pcStack_4c8 + 1;
              }
              do {
                cVar1 = *pcStack_4c8;
                if (cVar1 != '\0') {
                  pcStack_4c8 = pcStack_4c8 + 1;
                  g_mstLt9211cVideoTiming[0x23] =
                       (cVar1 + g_mstLt9211cVideoTiming[0x23] * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            uVar8 = strlen(pcStack_4c0);
            cVar1 = *pcStack_4c0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4c0 = pcStack_4c0 + 1;
              }
              do {
                cVar1 = *pcStack_4c0;
                if (cVar1 != '\0') {
                  pcStack_4c0 = pcStack_4c0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x30] = bVar5;
            uVar8 = strlen(pcStack_4b8);
            cVar1 = *pcStack_4b8;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4b8 = pcStack_4b8 + 1;
              }
              do {
                cVar1 = *pcStack_4b8;
                if (cVar1 != '\0') {
                  pcStack_4b8 = pcStack_4b8 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x31] = bVar5;
            uVar8 = strlen(pcStack_4b0);
            cVar1 = *pcStack_4b0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4b0 = pcStack_4b0 + 1;
              }
              do {
                cVar1 = *pcStack_4b0;
                if (cVar1 != '\0') {
                  pcStack_4b0 = pcStack_4b0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x32] = bVar5;
            uVar8 = strlen(pcStack_4a8);
            cVar1 = *pcStack_4a8;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4a8 = pcStack_4a8 + 1;
              }
              do {
                cVar1 = *pcStack_4a8;
                if (cVar1 != '\0') {
                  pcStack_4a8 = pcStack_4a8 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x33] = bVar5;
            uVar8 = strlen(pcStack_4a0);
            cVar1 = *pcStack_4a0;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_4a0 = pcStack_4a0 + 1;
              }
              do {
                cVar1 = *pcStack_4a0;
                if (cVar1 != '\0') {
                  pcStack_4a0 = pcStack_4a0 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            g_mstLt9211cVideoTiming[0x34] = bVar5;
            uVar8 = strlen(pcStack_498);
            cVar1 = *pcStack_498;
            bVar5 = 0;
            if (cVar1 != '\0') {
              bVar5 = cVar1 - 0x30;
            }
            iVar6 = (int)uVar8 + -1;
            if (iVar6 != 0) {
              if (cVar1 != '\0') {
                pcStack_498 = pcStack_498 + 1;
              }
              do {
                cVar1 = *pcStack_498;
                if (cVar1 != '\0') {
                  pcStack_498 = pcStack_498 + 1;
                  bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
                }
                iVar6 = iVar6 + -1;
              } while (iVar6 != 0);
            }
            goto LAB_ffffff8008bc50e8;
          }
        }
        else if ((bVar5 == 1) && (iVar6 == 0x21)) {
          uVar8 = strlen(pcStack_4f8);
          cVar1 = *pcStack_4f8;
          g_mstLt9211cVideoTiming[0x24] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x24] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4f8 = pcStack_4f8 + 1;
            }
            do {
              cVar1 = *pcStack_4f8;
              if (cVar1 != '\0') {
                pcStack_4f8 = pcStack_4f8 + 1;
                g_mstLt9211cVideoTiming[0x24] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x24] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4f0);
          cVar1 = *pcStack_4f0;
          g_mstLt9211cVideoTiming[0x25] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x25] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4f0 = pcStack_4f0 + 1;
            }
            do {
              cVar1 = *pcStack_4f0;
              if (cVar1 != '\0') {
                pcStack_4f0 = pcStack_4f0 + 1;
                g_mstLt9211cVideoTiming[0x25] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x25] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4e8);
          cVar1 = *pcStack_4e8;
          g_mstLt9211cVideoTiming[0x26] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x26] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4e8 = pcStack_4e8 + 1;
            }
            do {
              cVar1 = *pcStack_4e8;
              if (cVar1 != '\0') {
                pcStack_4e8 = pcStack_4e8 + 1;
                g_mstLt9211cVideoTiming[0x26] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x26] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4e0);
          cVar1 = *pcStack_4e0;
          g_mstLt9211cVideoTiming[0x27] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x27] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4e0 = pcStack_4e0 + 1;
            }
            do {
              cVar1 = *pcStack_4e0;
              if (cVar1 != '\0') {
                pcStack_4e0 = pcStack_4e0 + 1;
                g_mstLt9211cVideoTiming[0x27] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x27] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4d8);
          cVar1 = *pcStack_4d8;
          g_mstLt9211cVideoTiming[0x28] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x28] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4d8 = pcStack_4d8 + 1;
            }
            do {
              cVar1 = *pcStack_4d8;
              if (cVar1 != '\0') {
                pcStack_4d8 = pcStack_4d8 + 1;
                g_mstLt9211cVideoTiming[0x28] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x28] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4d0);
          cVar1 = *pcStack_4d0;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4d0 = pcStack_4d0 + 1;
            }
            do {
              cVar1 = *pcStack_4d0;
              if (cVar1 != '\0') {
                pcStack_4d0 = pcStack_4d0 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x21] = bVar5;
          uVar8 = strlen(pcStack_4c8);
          cVar1 = *pcStack_4c8;
          g_mstLt9211cVideoTiming[0x29] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x29] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4c8 = pcStack_4c8 + 1;
            }
            do {
              cVar1 = *pcStack_4c8;
              if (cVar1 != '\0') {
                pcStack_4c8 = pcStack_4c8 + 1;
                g_mstLt9211cVideoTiming[0x29] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x29] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4c0);
          cVar1 = *pcStack_4c0;
          g_mstLt9211cVideoTiming[0x2a] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2a] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4c0 = pcStack_4c0 + 1;
            }
            do {
              cVar1 = *pcStack_4c0;
              if (cVar1 != '\0') {
                pcStack_4c0 = pcStack_4c0 + 1;
                g_mstLt9211cVideoTiming[0x2a] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2a] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4b8);
          cVar1 = *pcStack_4b8;
          g_mstLt9211cVideoTiming[0x2b] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2b] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4b8 = pcStack_4b8 + 1;
            }
            do {
              cVar1 = *pcStack_4b8;
              if (cVar1 != '\0') {
                pcStack_4b8 = pcStack_4b8 + 1;
                g_mstLt9211cVideoTiming[0x2b] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2b] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4b0);
          cVar1 = *pcStack_4b0;
          g_mstLt9211cVideoTiming[0x2c] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2c] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4b0 = pcStack_4b0 + 1;
            }
            do {
              cVar1 = *pcStack_4b0;
              if (cVar1 != '\0') {
                pcStack_4b0 = pcStack_4b0 + 1;
                g_mstLt9211cVideoTiming[0x2c] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2c] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4a8);
          cVar1 = *pcStack_4a8;
          g_mstLt9211cVideoTiming[0x2d] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2d] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4a8 = pcStack_4a8 + 1;
            }
            do {
              cVar1 = *pcStack_4a8;
              if (cVar1 != '\0') {
                pcStack_4a8 = pcStack_4a8 + 1;
                g_mstLt9211cVideoTiming[0x2d] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2d] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_4a0);
          cVar1 = *pcStack_4a0;
          g_mstLt9211cVideoTiming[0x2e] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2e] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_4a0 = pcStack_4a0 + 1;
            }
            do {
              cVar1 = *pcStack_4a0;
              if (cVar1 != '\0') {
                pcStack_4a0 = pcStack_4a0 + 1;
                g_mstLt9211cVideoTiming[0x2e] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2e] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_498);
          cVar1 = *pcStack_498;
          g_mstLt9211cVideoTiming[0x2f] = 0;
          if (cVar1 != '\0') {
            g_mstLt9211cVideoTiming[0x2f] = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_498 = pcStack_498 + 1;
            }
            do {
              cVar1 = *pcStack_498;
              if (cVar1 != '\0') {
                pcStack_498 = pcStack_498 + 1;
                g_mstLt9211cVideoTiming[0x2f] =
                     (cVar1 + g_mstLt9211cVideoTiming[0x2f] * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          uVar8 = strlen(pcStack_490);
          cVar1 = *pcStack_490;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_490 = pcStack_490 + 1;
            }
            do {
              cVar1 = *pcStack_490;
              if (cVar1 != '\0') {
                pcStack_490 = pcStack_490 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x30] = bVar5;
          uVar8 = strlen(pcStack_488);
          cVar1 = *pcStack_488;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_488 = pcStack_488 + 1;
            }
            do {
              cVar1 = *pcStack_488;
              if (cVar1 != '\0') {
                pcStack_488 = pcStack_488 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x31] = bVar5;
          uVar8 = strlen(pcStack_480);
          cVar1 = *pcStack_480;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_480 = pcStack_480 + 1;
            }
            do {
              cVar1 = *pcStack_480;
              if (cVar1 != '\0') {
                pcStack_480 = pcStack_480 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x32] = bVar5;
          uVar8 = strlen(pcStack_478);
          cVar1 = *pcStack_478;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_478 = pcStack_478 + 1;
            }
            do {
              cVar1 = *pcStack_478;
              if (cVar1 != '\0') {
                pcStack_478 = pcStack_478 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x33] = bVar5;
          uVar8 = strlen(pcStack_470);
          cVar1 = *pcStack_470;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_470 = pcStack_470 + 1;
            }
            do {
              cVar1 = *pcStack_470;
              if (cVar1 != '\0') {
                pcStack_470 = pcStack_470 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
          g_mstLt9211cVideoTiming[0x34] = bVar5;
          uVar8 = strlen(pcStack_468);
          cVar1 = *pcStack_468;
          bVar5 = 0;
          if (cVar1 != '\0') {
            bVar5 = cVar1 - 0x30;
          }
          iVar6 = (int)uVar8 + -1;
          if (iVar6 != 0) {
            if (cVar1 != '\0') {
              pcStack_468 = pcStack_468 + 1;
            }
            do {
              cVar1 = *pcStack_468;
              if (cVar1 != '\0') {
                pcStack_468 = pcStack_468 + 1;
                bVar5 = (cVar1 + bVar5 * '\n') - 0x30;
              }
              iVar6 = iVar6 + -1;
            } while (iVar6 != 0);
          }
LAB_ffffff8008bc50e8:
          g_mstLt9211cVideoTiming[0x35] = bVar5;
          g_Lt9211cProbe = 1;
        }
        uVar8 = (ulong)g_mstLt9211cVideoTiming._0_8_ >> 0x30;
        uVar9 = g_mstLt9211cVideoTiming._16_8_ & 0xffff;
        uVar10 = (ulong)g_mstLt9211cVideoTiming[0x1b];
        uVar11 = (ulong)g_mstLt9211cVideoTiming[0x1a];
        goto LAB_ffffff8008bc3ee0;
      }
    }
    iVar6 = printk((char *)0xffffff8009a33c76,0xffffff8009a33c8e,0);
  }
  else {
    uVar11 = 1;
    g_mstLt9211cVideoTiming[0] = 0x18;
    g_mstLt9211cVideoTiming[1] = 0;
    g_mstLt9211cVideoTiming[2] = 10;
    g_mstLt9211cVideoTiming[3] = 0;
    g_mstLt9211cVideoTiming[4] = 0x3c;
    g_mstLt9211cVideoTiming[5] = 0;
    g_mstLt9211cVideoTiming[6] = 0xc0;
    g_mstLt9211cVideoTiming[7] = 3;
    g_mstLt9211cVideoTiming[8] = 0x1e;
    g_mstLt9211cVideoTiming[9] = 4;
    g_mstLt9211cVideoTiming[10] = 0x21;
    g_mstLt9211cVideoTiming[0xb] = 0;
    g_mstLt9211cVideoTiming[0xc] = 10;
    g_mstLt9211cVideoTiming[0xd] = 0;
    g_mstLt9211cVideoTiming[0xe] = 2;
    g_mstLt9211cVideoTiming[0xf] = 0;
    uVar8 = 0x3c0;
    g_mstLt9211cVideoTiming[0x10] = 0x80;
    g_mstLt9211cVideoTiming[0x11] = 2;
    g_mstLt9211cVideoTiming[0x12] = 0xad;
    g_mstLt9211cVideoTiming[0x13] = 2;
    g_mstLt9211cVideoTiming[0x14] = 0x68;
    g_mstLt9211cVideoTiming[0x15] = 0;
    g_mstLt9211cVideoTiming[0x16] = 0x95;
    g_mstLt9211cVideoTiming[0x17] = 2;
    g_mstLt9211cVideoTiming[0x23] = 10;
    g_mstLt9211cVideoTiming[0x1b] = 0x3c;
    g_mstLt9211cVideoTiming[0x1c] = 0xc;
    g_mstLt9211cVideoTiming[0x1d] = 0;
    g_mstLt9211cVideoTiming[0x1e] = 5;
    g_mstLt9211cVideoTiming[0x1f] = 1;
    g_mstLt9211cVideoTiming[0x20] = 0;
    g_mstLt9211cVideoTiming[0x21] = 1;
    g_mstLt9211cVideoTiming[0x22] = 0;
    uVar9 = 0x280;
    uVar10 = 0x3c;
    g_mstLt9211cVideoTiming[0x18] = 1;
    g_mstLt9211cVideoTiming[0x19] = 1;
    g_mstLt9211cVideoTiming[0x30] = 1;
    g_mstLt9211cVideoTiming[0x31] = 2;
    g_mstLt9211cVideoTiming[0x32] = 1;
    g_mstLt9211cVideoTiming[0x33] = 0;
    g_mstLt9211cVideoTiming[0x34] = 1;
    g_mstLt9211cVideoTiming[0x35] = 6;
    g_Lt9211cProbe = 1;
    g_mstLt9211cVideoTiming[0x1a] = 1;
LAB_ffffff8008bc3ee0:
    iVar6 = printk((char *)0xffffff8009a33ca1,0xffffff8009a33c8e,uVar8,uVar9,uVar10,uVar11);
    if ((g_mstLt9211cVideoTiming[0x1c] == 0xc) || (g_mstLt9211cVideoTiming[0x1c] == 7)) {
      g_stTtlRxResolution[0] = g_mstLt9211cVideoTiming[0];
      g_stTtlRxResolution[1] = g_mstLt9211cVideoTiming[1];
      g_stTtlRxResolution[2] = g_mstLt9211cVideoTiming[4];
      g_stTtlRxResolution[3] = g_mstLt9211cVideoTiming[5];
      g_stTtlRxResolution[4] = g_mstLt9211cVideoTiming[2];
      g_stTtlRxResolution[5] = g_mstLt9211cVideoTiming[3];
      g_stTtlRxResolution[6] = g_mstLt9211cVideoTiming[6];
      g_stTtlRxResolution[7] = g_mstLt9211cVideoTiming[7];
      g_stTtlRxResolution[8] = g_mstLt9211cVideoTiming[8];
      g_stTtlRxResolution[9] = g_mstLt9211cVideoTiming[9];
      g_stTtlRxResolution[10] = g_mstLt9211cVideoTiming[10];
      g_stTtlRxResolution[0xb] = g_mstLt9211cVideoTiming[0xb];
      g_stTtlRxResolution[0xc] = g_mstLt9211cVideoTiming[0xe];
      g_stTtlRxResolution[0xd] = g_mstLt9211cVideoTiming[0xf];
      g_stTtlRxResolution[0xe] = g_mstLt9211cVideoTiming[0xc];
      g_stTtlRxResolution[0xf] = g_mstLt9211cVideoTiming[0xd];
      g_stTtlRxResolution[0x10] = g_mstLt9211cVideoTiming[0x10];
      g_stTtlRxResolution[0x11] = g_mstLt9211cVideoTiming[0x11];
      g_stTtlRxResolution[0x12] = g_mstLt9211cVideoTiming[0x12];
      g_stTtlRxResolution[0x13] = g_mstLt9211cVideoTiming[0x13];
    }
    else if (g_mstLt9211cVideoTiming[0x1c] == 1) {
      g_stLvdsRxVidTiming[0] = g_mstLt9211cVideoTiming[0];
      g_stLvdsRxVidTiming[1] = g_mstLt9211cVideoTiming[1];
      g_stLvdsRxVidTiming[2] = g_mstLt9211cVideoTiming[4];
      g_stLvdsRxVidTiming[3] = g_mstLt9211cVideoTiming[5];
      g_stLvdsRxVidTiming[4] = g_mstLt9211cVideoTiming[2];
      g_stLvdsRxVidTiming[5] = g_mstLt9211cVideoTiming[3];
      g_stLvdsRxVidTiming[0xc] = g_mstLt9211cVideoTiming[0xe];
      g_stLvdsRxVidTiming[0xd] = g_mstLt9211cVideoTiming[0xf];
      g_stLvdsRxVidTiming[6] = g_mstLt9211cVideoTiming[6];
      g_stLvdsRxVidTiming[7] = g_mstLt9211cVideoTiming[7];
      g_stLvdsRxVidTiming[8] = g_mstLt9211cVideoTiming[8];
      g_stLvdsRxVidTiming[9] = g_mstLt9211cVideoTiming[9];
      g_stLvdsRxVidTiming[10] = g_mstLt9211cVideoTiming[10];
      g_stLvdsRxVidTiming[0xb] = g_mstLt9211cVideoTiming[0xb];
      g_stLvdsRxVidTiming[0xe] = g_mstLt9211cVideoTiming[0xc];
      g_stLvdsRxVidTiming[0xf] = g_mstLt9211cVideoTiming[0xd];
      g_stLvdsRxVidTiming[0x10] = g_mstLt9211cVideoTiming[0x10];
      g_stLvdsRxVidTiming[0x11] = g_mstLt9211cVideoTiming[0x11];
      g_stLvdsRxVidTiming[0x12] = g_mstLt9211cVideoTiming[0x12];
      g_stLvdsRxVidTiming[0x13] = g_mstLt9211cVideoTiming[0x13];
      g_stLvdsRxVidTiming[0x14] = g_mstLt9211cVideoTiming[0x14];
      g_stLvdsRxVidTiming[0x15] = g_mstLt9211cVideoTiming[0x15];
      g_stLvdsRxVidTiming[0x16] = g_mstLt9211cVideoTiming[0x16];
      g_stLvdsRxVidTiming[0x17] = g_mstLt9211cVideoTiming[0x17];
      g_stLvdsRxVidTiming[0x18] = g_mstLt9211cVideoTiming[0x1b];
    }
  }
  if (___stack_chk_guard != lStack_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar6);
  }
  return;
}


