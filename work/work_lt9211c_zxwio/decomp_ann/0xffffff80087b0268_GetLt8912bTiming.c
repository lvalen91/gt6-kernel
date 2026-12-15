/* GetLt8912bTiming @ 0xffffff80087b0268/*GetLt8912bTiming*/ body ffffff80087b0268-ffffff80087b06c7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 GetLt8912bTiming(void)

{
  long *plVar1;
  long *plVar2;
  uint uVar3;
  int iVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  long lVar7;
  long *plVar8;
  int iVar9;
  byte *pbVar10;
  int iVar11;
  uint uVar12;
  long *plVar13;
  ulong uVar14;
  double dVar15;
  int aiStack_168 [4];
  int iStack_158;
  int iStack_154;
  int iStack_150;
  int iStack_14c;
  undefined4 uStack_148;
  undefined4 uStack_144;
  undefined4 uStack_140;
  uint uStack_13c;
  int iStack_138;
  uint uStack_134;
  long alStack_130 [26];
  
  alStack_130[0x19] = ___stack_chk_guard;
  alStack_130[0x17] = 0;
  alStack_130[0x18] = 0;
  alStack_130[0x15] = 0;
  alStack_130[0x16] = 0;
  alStack_130[0x13] = 0;
  alStack_130[0x14] = 0;
  alStack_130[0x11] = 0;
  alStack_130[0x12] = 0;
  alStack_130[0xf] = 0;
  alStack_130[0x10] = 0;
  alStack_130[0xd] = 0;
  alStack_130[0xe] = 0;
  alStack_130[0xb] = 0;
  alStack_130[0xc] = 0;
  alStack_130[9] = 0;
  alStack_130[10] = 0;
  alStack_130[7] = 0;
  alStack_130[8] = 0;
  alStack_130[5] = 0;
  alStack_130[6] = 0;
  alStack_130[3] = 0;
  alStack_130[4] = 0;
  alStack_130[1] = 0;
  alStack_130[2] = 0;
  alStack_130[0] = 0;
  uVar5 = GetIniStringbyKey(0xffffff80099971bf/*"zxw_Config"*/,0xffffff80099a03ce/*"PanelTiming"*/);
  iVar4 = strcmp(uVar5,0xffffff8009ad6769/*""*/);
  if (iVar4 == 0) {
    uVar6 = 0xffffff80099a03da/*<KERN_3>"lt8912b resolution, buf is NULL. buf : %s failed!\n"*/;
  }
  else {
    memset(aiStack_168,0,0x38);
    memset(alStack_130,0,200);
    uVar6 = strlen(uVar5);
    memcpy(alStack_130,uVar5,uVar6);
    memset(&gTokenizer,0,0x328);
    lVar7 = strlen(alStack_130);
    plVar1 = (long *)((long)alStack_130 + lVar7);
    if (alStack_130 < plVar1) {
      uVar12 = 0;
      plVar13 = alStack_130;
      do {
        plVar8 = (long *)memchr(plVar13,0x2c,(long)plVar1 - (long)plVar13);
        plVar2 = plVar1;
        if (plVar8 != (long *)0x0) {
          plVar2 = plVar8;
        }
        if ((int)uVar12 < 0x32) {
          lVar7 = (long)(int)uVar12;
          uVar12 = uVar12 + 1;
          *(long **)(lVar7 * 0x10 + -0x7ff5d4f238) = plVar13;
          *(long **)(lVar7 * 0x10 + -0x7ff5d4f230) = plVar2;
        }
        if (plVar2 < plVar1) {
          plVar2 = (long *)((long)plVar2 + 1);
        }
        plVar13 = plVar2;
      } while (plVar2 < plVar1);
      _gTokenizer = uVar12;
      if (0 < (int)uVar12) {
        printk(0xffffff80099a040f/*<KERN_3>"lt8912b resolution, %s number = %d\n"*/,0xffffff80099a0435/*"GetLt8912bTiming"*/,uVar12);
        uVar14 = 0;
        uVar5 = 0xffffffff;
        do {
          _gToken = (byte *)0xffffff8009ad6769/*""*/;
          pbRamffffff800a2b10f0 = (byte *)0xffffff8009ad6769/*""*/;
          if ((long)uVar14 < (long)(int)_gTokenizer) {
            _gToken = *(byte **)(uVar14 * 0x10 + -0x7ff5d4f238);
            pbRamffffff800a2b10f0 = *(byte **)(uVar14 * 0x10 + -0x7ff5d4f230);
          }
          iVar4 = strcmp(_gToken,0xffffff8009ad6769/*""*/);
          if (iVar4 == 0) goto LAB_ffffff80087b04c8;
          iVar4 = (int)_gToken;
          iVar11 = (int)pbRamffffff800a2b10f0;
          if (iVar11 == iVar4) {
LAB_ffffff80087b0414:
            iVar9 = -1;
          }
          else if (iVar11 - iVar4 < 1) {
            iVar9 = 0;
          }
          else {
            iVar9 = 0;
            iVar4 = (iVar11 - iVar4) + 1;
            pbVar10 = _gToken;
            do {
              if (((pbRamffffff800a2b10f0 <= pbVar10) || (uVar3 = *pbVar10 - 0x30, 9 < uVar3)) ||
                 (9 < uVar3)) goto LAB_ffffff80087b0414;
              iVar9 = uVar3 + iVar9 * 10;
              pbVar10 = pbVar10 + 1;
              iVar4 = iVar4 + -1;
            } while (1 < iVar4);
          }
          aiStack_168[uVar14] = iVar9;
          uVar14 = uVar14 + 1;
        } while (uVar14 != uVar12);
        _gMDPActiveTiming = (undefined2)aiStack_168[0];
        dVar15 = (double)NEON_ucvtf((ulong)uStack_13c);
        uRamffffff800a2b1100 = (undefined2)aiStack_168[2];
        uRamffffff800a2b10fe = (undefined2)aiStack_168[3];
        uRamffffff800a2b1108 = (undefined2)uStack_148;
        uRamffffff800a2b10fa = (undefined2)aiStack_168[1];
        uRamffffff800a2b10fc = (undefined2)iStack_158;
        uRamffffff800a2b1106 = (undefined2)iStack_154;
        uRamffffff800a2b1104 = (undefined2)iStack_150;
        uRamffffff800a2b1102 = (undefined2)iStack_14c;
        uRamffffff800a2b110a = (undefined2)uStack_144;
        uRamffffff800a2b110c = (undefined2)uStack_140;
        iVar4 = (int)((dVar15 / (double)(uint)(aiStack_168[2] + aiStack_168[0] + aiStack_168[3] +
                                              iStack_158)) /
                      (double)(uint)(iStack_154 + aiStack_168[1] + iStack_150 + iStack_14c) + 0.5);
        iRamffffff800a2b1110 = iVar4;
        if (0x46 < iVar4 - 0x1eU) {
          printk(0xffffff80099a0446/*<KERN_3>"lt8912b resolution, %s gMDPActiveTiming.RefreshRate = %d\n"*/,0xffffff80099a0435/*"GetLt8912bTiming"*/,iVar4);
          iRamffffff800a2b1110 = 0x3c;
        }
        iRamffffff800a2b1114 = iStack_138;
        if (3 < iStack_138 - 1U) {
          printk(0xffffff80099a0482/*<KERN_3>"lt8912b resolution, %s gMDPActiveTiming.lane = %d\n"*/,0xffffff80099a0435/*"GetLt8912bTiming"*/);
          iRamffffff800a2b1114 = 4;
        }
        uRamffffff800a2b1118 = uStack_134;
        if (1 < uStack_134) {
          printk(0xffffff80099a04b7/*<KERN_3>"lt8912b resolution, %s gMDPActiveTiming.MipiOrHdmi = %d\n"*/,0xffffff80099a0435/*"GetLt8912bTiming"*/);
          uRamffffff800a2b1118 = 1;
        }
        printk(0xffffff80099a04f2/*<KERN_3>"lt8912b resolution : Width=%d, Height=%d, HFP=%d, HBP=%d, HPW=%d, VFP=%d, VBP=%d, VPW=%d, DP=%d, HP=%d, VP=%d, Pclk=%d, lane=%d, MipiOrHdmi=%d, RefreshRate=%d\n"*/,aiStack_168[0],aiStack_168[1],aiStack_168[2],aiStack_168[3],
               iStack_158,iStack_154,iStack_150,iStack_14c,uStack_148,uStack_144,uStack_140,
               uStack_13c,iStack_138,uStack_134,iVar4);
        uVar5 = 1;
        _MIPI_Timing = (short)aiStack_168[0];
        _gUpdateActiveTimingFlg = 1;
        sRamffffff800a0d7226 = (short)aiStack_168[1];
        sRamffffff800a0d722c = (short)aiStack_168[3];
        sRamffffff800a0d7232 = (short)iStack_150;
        sRamffffff800a0d722e = (short)iStack_158;
        sRamffffff800a0d7228 =
             (short)aiStack_168[2] + _MIPI_Timing + sRamffffff800a0d722c + sRamffffff800a0d722e;
        sRamffffff800a0d7230 = (short)iStack_14c;
        sRamffffff800a0d722a =
             (short)iStack_154 + sRamffffff800a0d7226 + sRamffffff800a0d7232 + sRamffffff800a0d7230;
        goto LAB_ffffff80087b04c8;
      }
    }
    else {
      _gTokenizer = 0;
    }
    uVar6 = 0xffffff80099a0594/*<KERN_3>"lt8912b resolution, %s fail.\n"*/;
    uVar5 = 0xffffff80099a0435/*"GetLt8912bTiming"*/;
  }
  printk(uVar6,uVar5);
  uVar5 = 0xffffffff;
LAB_ffffff80087b04c8:
  if (___stack_chk_guard != alStack_130[0x19]) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}


