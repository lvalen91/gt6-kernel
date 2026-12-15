/* update_lt9211c @ 0xffffff8008bc3d38/*update_lt9211c*/ body ffffff8008bc3d38-ffffff8008bc3e27 */

byte update_lt9211c(void *param_1,ulong param_2,int param_3)

{
  byte bVar1;
  int iVar2;
  ulong uVar3;
  
  uVar3 = strlen(&buf_bak);
  printk((char *)0xffffff8009a33bd4/*<KERN_3>"%s +++, buf[%d] = %s, buf_bak[%d] = %s."*/,0xffffff8009a33bfe/*"update_lt9211c"*/,param_2,param_1,uVar3,&buf_bak);
  iVar2 = memcmp(param_1,&buf_bak,param_2);
  if (iVar2 != 0) {
    printk((char *)0xffffff8009a33c0d/*<KERN_3>"%s, buf Not equal buf_bak."*/,0xffffff8009a33bfe/*"update_lt9211c"*/);
  }
  printk((char *)0xffffff8009a3396c/*<KERN_3>"%s +++"*/,0xffffff8009a33975/*"reset_lt9211c"*/);
  is_first_init = 0;
  memset(&buf_bak,0,300);
  memcpy(&buf_bak,param_1,param_2);
  bVar1 = is_first_init ^ 0xff;
  is_first_init = 1;
  return param_3 != 0 | bVar1 & 1;
}


