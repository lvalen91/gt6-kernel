/* icci_smbus_read_byte_data @ 0xffffff8008bb8b90/*icci_smbus_read_byte_data*/ body ffffff8008bb8b90-ffffff8008bb8cfb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int icci_smbus_read_byte_data(void *ctrl,uchar reg,uchar *val)

{
  uint uVar1;
  long *plVar2;
  ulong uVar3;
  int iVar4;
  uchar auStack_3c [4];
  long lStack_38;
  
  lStack_38 = ___stack_chk_guard;
  if (ctrl == (void *)0x0) {
    iVar4 = -2;
    plVar2 = (long *)0x0;
  }
  else {
    plVar2 = *(long **)((long)ctrl + 0xb60);
    if (*(int *)((long)ctrl + 0x10) == 1) {
      if (*(long *)(*(long *)plVar2[2] + 0xe8) == 0) {
        printk((char *)0xffffff8009a31c8c/*<KERN_3>"%s get cci_dev failed\n"*/,0xffffff8009a31ca5/*"init_cci_i2c_dev"*/);
      }
      else if (*(int *)(*(long *)(*(long *)plVar2[2] + 0xe8) + 0x2a8) != 0) {
        uVar3 = (**(code **)(*plVar2 + 0x38))(plVar2,0);
        printk((char *)0xffffff8009a31cb6/*<KERN_3>"%s cci_init rc = %d\n"*/,0xffffff8009a31ca5/*"init_cci_i2c_dev"*/,uVar3 & 0xffffffff);
      }
      plVar2 = (long *)msm_camera_cci_i2c_read(*(undefined8 *)((long)ctrl + 0xb60),reg,auStack_3c,1)
      ;
      iVar4 = (int)plVar2;
      if (iVar4 < 0) {
        plVar2 = *(long **)((long)ctrl + 0xb60);
        if (*(long *)(*(long *)plVar2[2] + 0xe8) == 0) {
          uVar1 = printk((char *)0xffffff8009a31c8c/*<KERN_3>"%s get cci_dev failed\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/);
          plVar2 = (long *)(ulong)uVar1;
        }
        else if (*(int *)(*(long *)(*(long *)plVar2[2] + 0xe8) + 0x2a8) == 0) {
          uVar3 = (**(code **)(*plVar2 + 0x38))(plVar2,1);
          uVar1 = printk((char *)0xffffff8009a31ce1/*<KERN_3>"%s cci release rc = %d\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/,uVar3 & 0xffffffff);
          plVar2 = (long *)(ulong)uVar1;
        }
      }
    }
    else {
      plVar2 = (long *)msm_camera_qup_i2c_read(plVar2,reg,auStack_3c,1);
      iVar4 = (int)plVar2;
    }
    *val = auStack_3c[0];
  }
  if (___stack_chk_guard != lStack_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(plVar2);
  }
  return iVar4;
}


