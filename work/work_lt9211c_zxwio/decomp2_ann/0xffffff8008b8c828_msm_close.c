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
  long lVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  long lVar12;
  long *plVar13;
  long *plVar14;
  undefined8 *puVar15;
  long *plVar16;
  long *plVar17;
  long *plVar18;
  undefined1 auStack_100 [8];
  undefined4 auStack_f8 [2];
  undefined4 uStack_f0;
  undefined4 uStack_98;
  long lStack_70;
  
  lStack_70 = ___stack_chk_guard;
  lVar8 = video_devdata();
  lVar8 = *(long *)(lVar8 + 0x250);
  printk(0xffffff8009a29aa8/*<KERN_3>"zxw_camera_test: %s, %d"*/,0xffffff8009a29ac2/*"msm_close"*/,0x420);
  if (_zxw_camera_config != 1) {
    mutex_lock(&ordered_sd_mtx);
    if (((long *)(_msm_v4l2_dev + 0x10) != *(long **)(_msm_v4l2_dev + 0x10)) &&
       (puVar15 = _ordered_sd_list, _ordered_sd_list != (undefined8 *)&ordered_sd_list)) {
      do {
        puVar6 = puVar15 + -0x28;
        if ((puVar6 != (undefined8 *)0x0) && (lVar12 = *(long *)puVar15[-0x13], lVar12 != 0)) {
          if (*(code **)(lVar12 + 0x30) != (code *)0x0) {
            (**(code **)(lVar12 + 0x30))(puVar6,0xc00856dd,auStack_100);
            lVar12 = *(long *)puVar15[-0x13];
            if (lVar12 == 0) goto LAB_ffffff8008b8c8cc;
          }
          if (*(code **)(lVar12 + 0x50) != (code *)0x0) {
            (**(code **)(lVar12 + 0x50))(puVar6,0);
          }
        }
LAB_ffffff8008b8c8cc:
        puVar15 = (undefined8 *)*puVar15;
      } while (puVar15 != (undefined8 *)&ordered_sd_list);
    }
    mutex_unlock(&ordered_sd_mtx);
    printk(0xffffff8009a29acc/*<KERN_6>"%s: remove request"*/,0xffffff8009a29ae1/*"msm_pm_qos_remove_request"*/);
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
    plVar17 = _msm_session_q;
    plVar1 = _msm_session_q + 2;
    uVar9 = _raw_spin_lock_irqsave(plVar1);
    plVar16 = (long *)*plVar17;
    if (plVar17 != plVar16) {
      for (; plVar16 != plVar17; plVar16 = (long *)*plVar16) {
        if (plVar16 != (long *)0x0) {
          uStack_98 = 7;
          auStack_f8[0] = 0x8002000;
          uStack_f0 = 0x800000c;
          v4l2_event_queue(plVar16[3],auStack_f8);
        }
      }
    }
    _raw_spin_unlock_irqrestore(plVar1,uVar9);
    plVar16 = _msm_session_q;
    plVar1 = _msm_session_q + 2;
    uVar9 = _raw_spin_lock_irqsave();
    plVar17 = (long *)*plVar16;
    if (plVar16 != plVar17 && plVar17 != plVar16) {
      do {
        if (plVar17 != (long *)0x0) {
          uVar10 = _raw_spin_lock_irqsave(plVar17 + 0xb);
          plVar18 = plVar17 + 9;
          plVar14 = (long *)*plVar18;
          if ((plVar18 != plVar14) && (plVar14 != plVar18)) {
            plVar2 = plVar17 + 5;
            plVar3 = plVar17 + 7;
            do {
              uVar11 = _raw_spin_lock_irqsave(plVar3);
              plVar13 = (long *)*plVar2;
              if (plVar2 != plVar13 && plVar13 != plVar2) {
                do {
                  if ((int)plVar13[10] == (int)plVar14[2]) {
                    _raw_spin_unlock_irqrestore(plVar3,uVar11);
                    if (plVar13 == (long *)0x0) goto LAB_ffffff8008b8cb80;
                    uVar11 = _raw_spin_lock_irqsave(plVar3);
                    complete(plVar13 + 6);
                    break;
                  }
                  plVar13 = (long *)*plVar13;
                } while (plVar13 != plVar2);
              }
              _raw_spin_unlock_irqrestore(plVar3,uVar11);
LAB_ffffff8008b8cb80:
              plVar14 = (long *)*plVar14;
            } while (plVar14 != plVar18);
          }
          _raw_spin_unlock_irqrestore(plVar17 + 0xb,uVar10);
        }
        plVar17 = (long *)*plVar17;
      } while (plVar17 != plVar16);
    }
    _raw_spin_unlock_irqrestore(plVar1,uVar9);
    uVar9 = _raw_spin_lock_irqsave(&msm_eventq_lock);
    _msm_eventq = 0;
    _raw_spin_unlock_irqrestore(&msm_eventq_lock,uVar9);
    v4l2_fh_release(param_1);
    uVar9 = _raw_spin_lock_irqsave(&msm_pid_lock);
    put_pid(_msm_pid);
    _msm_pid = 0;
    _raw_spin_unlock_irqrestore(&msm_pid_lock,uVar9);
    *(undefined4 *)(lVar8 + 8) = 0;
  }
  if (___stack_chk_guard != lStack_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0;
}


