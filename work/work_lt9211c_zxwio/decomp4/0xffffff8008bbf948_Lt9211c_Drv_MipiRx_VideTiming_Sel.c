/* Lt9211c_Drv_MipiRx_VideTiming_Sel @ 0xffffff8008bbf948 body ffffff8008bbf948-ffffff8008bbfa8b */

undefined8 Lt9211c_Drv_MipiRx_VideTiming_Sel(ulong param_1)

{
  byte bVar1;
  undefined2 uVar2;
  undefined2 uVar3;
  undefined2 uVar4;
  undefined2 uVar5;
  uint uVar6;
  byte *pbVar7;
  long lVar8;
  
  lVar8 = 0;
  pbVar7 = (byte *)0xffffff80095ff348;
  do {
    uVar4 = g_stLt9211cMipiRxVidTiming_Get._4_2_;
    uVar2 = g_stLt9211cMipiRxVidTiming_Get._2_2_;
    if ((g_stLt9211cMipiRxVidTiming_Get._2_2_ == *(short *)(pbVar7 + -4)) &&
       (g_stLt9211cMipiRxVidTiming_Get._4_2_ == *(short *)(pbVar7 + 6))) {
      g_stLt9211cMipiRxVidTiming_Get[8] = Drv_VideChk_FrmRt_Get(param_1);
      uVar6 = printk((char *)0xffffff8009a32c9b,(ulong)g_stLt9211cMipiRxVidTiming_Get[8]);
      uVar5 = g_stLt9211cMipiRxVidTiming_Get._4_2_;
      uVar3 = g_stLt9211cMipiRxVidTiming_Get._2_2_;
      param_1 = (ulong)uVar6;
      bVar1 = pbVar7[10];
      if (((int)(bVar1 - 3) < (int)(uint)g_stLt9211cMipiRxVidTiming_Get[8]) &&
         ((uint)g_stLt9211cMipiRxVidTiming_Get[8] < bVar1 + 3)) {
        g_stmRxVidTiming._18_2_ = *(undefined2 *)(pbVar7 + 8);
        g_stmRxVidTiming._12_2_ = *(undefined2 *)(pbVar7 + 2);
        g_stmRxVidTiming._10_2_ = *(undefined2 *)pbVar7;
        g_stmRxVidTiming._8_2_ = *(undefined2 *)(pbVar7 + -2);
        g_stmRxVidTiming._14_2_ = *(undefined2 *)(pbVar7 + 4);
        g_stmRxVidTiming._2_2_ = *(undefined2 *)(pbVar7 + -8);
        g_stmRxVidTiming._0_2_ = *(undefined2 *)(pbVar7 + -10);
        g_stmRxVidTiming._4_2_ = *(undefined2 *)(pbVar7 + -6);
        g_stLt9211cMipiRxVidTiming_Get[4] = (byte)uVar4;
        g_stLt9211cMipiRxVidTiming_Get[5] = SUB21(uVar4,1);
        g_stmRxVidTiming[0x10] = g_stLt9211cMipiRxVidTiming_Get[4];
        g_stmRxVidTiming[0x11] = g_stLt9211cMipiRxVidTiming_Get[5];
        g_stLt9211cMipiRxVidTiming_Get[2] = (byte)uVar2;
        g_stLt9211cMipiRxVidTiming_Get[3] = SUB21(uVar2,1);
        g_stmRxVidTiming[6] = g_stLt9211cMipiRxVidTiming_Get[2];
        g_stmRxVidTiming[7] = g_stLt9211cMipiRxVidTiming_Get[3];
        g_stmRxVidTiming._20_4_ =
             ((uint)(ushort)g_stmRxVidTiming._18_2_ * (uint)bVar1 *
             (uint)(ushort)g_stmRxVidTiming._8_2_) / 1000;
        g_stLt9211cMipiRxVidTiming_Get._2_2_ = uVar3;
        g_stLt9211cMipiRxVidTiming_Get._4_2_ = uVar5;
        Lt9211c_Drv_MipiRx_VideTiming_Set();
        printk((char *)0xffffff8009a32cad,(ulong)(ushort)g_stmRxVidTiming._6_2_,
               (ulong)(ushort)g_stmRxVidTiming._16_2_,(ulong)g_stLt9211cMipiRxVidTiming_Get[8]);
        return 1;
      }
    }
    lVar8 = lVar8 + 1;
    pbVar7 = pbVar7 + 0x16;
    if (lVar8 == 0x17) {
      return 0;
    }
  } while( true );
}


