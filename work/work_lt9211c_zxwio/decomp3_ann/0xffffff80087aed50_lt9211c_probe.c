/* lt9211c_probe @ 0xffffff80087aed50/*lt9211c_probe*/ body ffffff80087aed50-ffffff80087aedbb */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 lt9211c_probe(long param_1)

{
  ulong uVar1;
  undefined8 uVar2;
  long lVar3;
  
  if (_panel_chip_type == 0x17) {
    set_i2c_client();
    lVar3 = *(long *)(param_1 + 0x20);
    uVar1 = (**(code **)(*(long *)(lVar3 + -0x60) + 0x10))(lVar3 + -0x70);
    if ((uVar1 & 1) == 0) {
      dev_err((long *)(param_1 + 0x20),0xffffff800999fa5d/*"I2C/SMBus block functionality not supported!\n"*/);
      uVar2 = 0xffffffed;
    }
    else {
      uVar2 = 0;
    }
  }
  else {
    uVar2 = 0xffffffff;
  }
  return uVar2;
}


