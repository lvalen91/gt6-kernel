/* icci_smbus_write_byte_data @ 0xffffff8008bb8e40/*icci_smbus_write_byte_data*/ body ffffff8008bb8e40-ffffff8008bb8f77 */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int icci_smbus_write_byte_data(void *ctrl,uchar reg,uchar val)

{
  int iVar1;
  long *plVar2;
  ulong uVar3;
  
  if (ctrl == (void *)0x0) {
    iVar1 = -2;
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
      iVar1 = msm_camera_cci_i2c_write(*(undefined8 *)((long)ctrl + 0xb60),reg,val,1);
      if (iVar1 < 0) {
        plVar2 = *(long **)((long)ctrl + 0xb60);
        if (*(long *)(*(long *)plVar2[2] + 0xe8) == 0) {
          printk((char *)0xffffff8009a31c8c/*<KERN_3>"%s get cci_dev failed\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/);
        }
        else if (*(int *)(*(long *)(*(long *)plVar2[2] + 0xe8) + 0x2a8) == 0) {
          uVar3 = (**(code **)(*plVar2 + 0x38))(plVar2,1);
          printk((char *)0xffffff8009a31ce1/*<KERN_3>"%s cci release rc = %d\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/,uVar3 & 0xffffffff);
        }
      }
    }
    else {
      iVar1 = msm_camera_qup_i2c_write(plVar2,reg,val,1);
    }
  }
  return iVar1;
}


