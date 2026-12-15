/* Drv_MipiRx_PcrCali @ 0xffffff80087acca0/*Drv_MipiRx_PcrCali*/ body ffffff80087acca0-ffffff80087acf3b */

bool Drv_MipiRx_PcrCali(void)

{
  bool bVar1;
  byte bVar2;
  uchar val;
  int iVar3;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\n','\x02');
  WriteI2C_Byte('-','\x1e','Q');
  WriteI2C_Byte('-','#',0x80);
  WriteI2C_Byte('-','$','p');
  WriteI2C_Byte('-','%',0x80);
  WriteI2C_Byte('-','*','\x10');
  WriteI2C_Byte('-','!','O');
  WriteI2C_Byte('-','\"',0xf0);
  WriteI2C_Byte('-','8','\x04');
  WriteI2C_Byte('-','9','\b');
  WriteI2C_Byte('-',':','\x10');
  WriteI2C_Byte('-',';',' ');
  WriteI2C_Byte('-','?','\x04');
  WriteI2C_Byte('-','@','\b');
  WriteI2C_Byte('-','A','\x10');
  WriteI2C_Byte('-','B',' ');
  WriteI2C_Byte('-','+',0xa0);
  val = '`';
  if (0x55e < uRamffffff800a2b0d64 >> 5) {
    val = '@';
  }
  WriteI2C_Byte('-','\f',val);
  WriteI2C_Byte('-','\x1b','\0');
  WriteI2C_Byte('-','\x1c',val);
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\t',0xdb);
  WriteI2C_Byte('-','\t',0xdf);
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\b',0x80);
  WriteI2C_Byte('-','\b','\0');
  msleep(10);
  iVar3 = 0;
  do {
    msleep(100);
    bVar2 = ReadI2C_Byte('-',0x94);
    printk((char *)0xffffff800999ff28/*<KERN_3>"PCR unstable M = 0x%02x\n"*/,(ulong)(bVar2 & 0x7f));
    if (iVar3 == 0x13) break;
    iVar3 = iVar3 + 1;
    bVar2 = ReadI2C_Byte('-',0x87);
  } while ((~bVar2 & 0x18) != 0);
  bVar2 = ReadI2C_Byte('-',0x87);
  bVar1 = (~bVar2 & 0x18) != 0;
  if (bVar1) {
    printk((char *)0xffffff800999ff43/*<KERN_3>"LT9211 pcr unstable\n"*/);
  }
  return !bVar1;
}


