/* msm_close @ 0xffffff8008b8c828/*msm_close*/ body ffffff8008b8c828-ffffff8008b8cb93 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 msm_close(undefined8 param_1)

{
  long *plVar1;
  long *plVar2;
  long *plVar3;
  char cVar4;
  bool bVar5;
  undefined8 *puVar6;
  int iVar7;
  uint uVar8;
  long lVar9;
  undefined8 uVar10;
  ulong uVar11;
  undefined8 uVar12;
  undefined8 uVar13;
  long lVar14;
  long *plVar15;
  long *plVar16;
  undefined8 *puVar17;
  long *plVar18;
  long *plVar19;
  long *plVar20;
  undefined1 auStack_100 [8];
  undefined4 auStack_f8 [2];
  undefined4 uStack_f0;
  undefined4 uStack_98;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  lVar9 = video_devdata();
  lVar9 = *(long *)(lVar9 + 0x250);
  uVar8 = printk((char *)0xffffff8009a29aa8/*<KERN_3>"zxw_camera_test: %s, %d"*/,0xffffff8009a29ac2/*"msm_close"*/,0x420);
  uVar11 = (ulong)uVar8;
  if (_zxw_camera_config != 1) {
    mutex_lock(&ordered_sd_mtx);
    if (((long *)(_msm_v4l2_dev + 0x10) != *(long **)(_msm_v4l2_dev + 0x10)) &&
       (puVar17 = _ordered_sd_list, _ordered_sd_list != (undefined8 *)&ordered_sd_list)) {
      do {
        puVar6 = puVar17 + -0x28;
        if ((puVar6 != (undefined8 *)0x0) && (lVar14 = *(long *)puVar17[-0x13], lVar14 != 0)) {
          if (*(code **)(lVar14 + 0x30) != (code *)0x0) {
            (**(code **)(lVar14 + 0x30))(puVar6,0xc00856dd,auStack_100);
            lVar14 = *(long *)puVar17[-0x13];
            if (lVar14 == 0) goto LAB_ffffff8008b8c8cc;
          }
          if (*(code **)(lVar14 + 0x50) != (code *)0x0) {
            (**(code **)(lVar14 + 0x50))(puVar6,0);
          }
        }
LAB_ffffff8008b8c8cc:
        puVar17 = (undefined8 *)*puVar17;
      } while (puVar17 != (undefined8 *)&ordered_sd_list);
    }
    mutex_unlock(&ordered_sd_mtx);
    printk((char *)0xffffff8009a29acc/*<KERN_6>"%s: remove request"*/,0xffffff8009a29ae1/*"msm_pm_qos_remove_request"*/);
    Hint_Prefetch(0xffffff800a2df060/*qos_add_request_done*/,2,0,1);
    do {
      iVar7 = _qos_add_request_done;
      if (_qos_add_request_done != 1) goto LAB_ffffff8008b8c970;
      cVar4 = '\x01';
      bVar5 = (bool)ExclusiveMonitorPass(0xffffff800a2df060/*qos_add_request_done*/,0x10);
      if (bVar5) {
        _qos_add_request_done = 0;
        cVar4 = ExclusiveMonitorsStatus();
      }
    } while (cVar4 != '\0');
    DataMemoryBarrier(2,3);
LAB_ffffff8008b8c970:
    if (iVar7 != 0) {
      pm_qos_remove_request(&msm_v4l2_pm_qos_request);
    }
    plVar19 = _msm_session_q;
    plVar1 = _msm_session_q + 2;
    uVar10 = _raw_spin_lock_irqsave(plVar1);
    plVar18 = (long *)*plVar19;
    if (plVar19 != plVar18) {
      for (; plVar18 != plVar19; plVar18 = (long *)*plVar18) {
        if (plVar18 != (long *)0x0) {
          uStack_98 = 7;
          auStack_f8[0] = 0x8002000;
          uStack_f0 = 0x800000c;
          v4l2_event_queue(plVar18[3],auStack_f8);
        }
      }
    }
    _raw_spin_unlock_irqrestore(plVar1,uVar10);
    plVar18 = _msm_session_q;
    plVar1 = _msm_session_q + 2;
    uVar10 = _raw_spin_lock_irqsave();
    plVar19 = (long *)*plVar18;
    if (plVar18 != plVar19 && plVar19 != plVar18) {
      do {
        if (plVar19 != (long *)0x0) {
          uVar12 = _raw_spin_lock_irqsave(plVar19 + 0xb);
          plVar20 = plVar19 + 9;
          plVar16 = (long *)*plVar20;
          if ((plVar20 != plVar16) && (plVar16 != plVar20)) {
            plVar2 = plVar19 + 5;
            plVar3 = plVar19 + 7;
            do {
              uVar13 = _raw_spin_lock_irqsave(plVar3);
              plVar15 = (long *)*plVar2;
              if (plVar2 != plVar15 && plVar15 != plVar2) {
                do {
                  if ((int)plVar15[10] == (int)plVar16[2]) {
                    _raw_spin_unlock_irqrestore(plVar3,uVar13);
                    if (plVar15 == (long *)0x0) goto LAB_ffffff8008b8cb80;
                    uVar13 = _raw_spin_lock_irqsave(plVar3);
                    complete(plVar15 + 6);
                    break;
                  }
                  plVar15 = (long *)*plVar15;
                } while (plVar15 != plVar2);
              }
              _raw_spin_unlock_irqrestore(plVar3,uVar13);
LAB_ffffff8008b8cb80:
              plVar16 = (long *)*plVar16;
            } while (plVar16 != plVar20);
          }
          _raw_spin_unlock_irqrestore(plVar19 + 0xb,uVar12);
        }
        plVar19 = (long *)*plVar19;
      } while (plVar19 != plVar18);
    }
    _raw_spin_unlock_irqrestore(plVar1,uVar10);
    uVar10 = _raw_spin_lock_irqsave(&msm_eventq_lock);
    _msm_eventq = 0;
    _raw_spin_unlock_irqrestore(&msm_eventq_lock,uVar10);
    v4l2_fh_release(param_1);
    uVar10 = _raw_spin_lock_irqsave(&msm_pid_lock);
    put_pid(_msm_pid);
    _msm_pid = 0;
    uVar11 = _raw_spin_unlock_irqrestore(&msm_pid_lock,uVar10);
    *(undefined4 *)(lVar9 + 8) = 0;
  }
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar11);
  }
  return 0;
}


