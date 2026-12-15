/* HDMI_ReadI2C_Byte @ 0xffffff8008bc35c0/*HDMI_ReadI2C_Byte*/ body ffffff8008bc35c0-ffffff8008bc3623 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void HDMI_ReadI2C_Byte(uchar param_1)

{
  uchar auStack_1c [4];
  long lStack_18;
  
  lStack_18 = ___stack_chk_guard;
  if (_g_lt9211c_ctrl == (void *)0x0) {
    auStack_1c[0] = '\0';
  }
  else {
    icci_smbus_read_byte_data(_g_lt9211c_ctrl,param_1,auStack_1c);
  }
  if (___stack_chk_guard != lStack_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(auStack_1c[0]);
  }
  return;
}


