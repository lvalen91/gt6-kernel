/* icci_smbus_write_byte_data @ 0xffffff8008bb8e40/*icci_smbus_write_byte_data*/ body ffffff8008bb8e40-ffffff8008bb8f77 */

int icci_smbus_write_byte_data(long param_1,undefined1 param_2,undefined1 param_3)

{
  undefined4 uVar1;
  int iVar2;
  long *plVar3;
  
  if (param_1 == 0) {
    iVar2 = -2;
  }
  else {
    plVar3 = *(long **)(param_1 + 0xb60);
    if (*(int *)(param_1 + 0x10) == 1) {
      if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
        printk(0xffffff8009a31c8c/*<KERN_3>"%s get cci_dev failed\n"*/,0xffffff8009a31ca5/*"init_cci_i2c_dev"*/);
      }
      else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) != 0) {
        uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,0);
        printk(0xffffff8009a31cb6/*<KERN_3>"%s cci_init rc = %d\n"*/,0xffffff8009a31ca5/*"init_cci_i2c_dev"*/,uVar1);
      }
      iVar2 = msm_camera_cci_i2c_write(*(undefined8 *)(param_1 + 0xb60),param_2,param_3,1);
      if (iVar2 < 0) {
        plVar3 = *(long **)(param_1 + 0xb60);
        if (*(long *)(*(long *)plVar3[2] + 0xe8) == 0) {
          printk(0xffffff8009a31c8c/*<KERN_3>"%s get cci_dev failed\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/);
        }
        else if (*(int *)(*(long *)(*(long *)plVar3[2] + 0xe8) + 0x2a8) == 0) {
          uVar1 = (**(code **)(*plVar3 + 0x38))(plVar3,1);
          printk(0xffffff8009a31ce1/*<KERN_3>"%s cci release rc = %d\n"*/,0xffffff8009a31ccd/*"release_cci_i2c_dev"*/,uVar1);
        }
      }
    }
    else {
      iVar2 = msm_camera_qup_i2c_write(plVar3,param_2,param_3,1);
    }
  }
  return iVar2;
}


