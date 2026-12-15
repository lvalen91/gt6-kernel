/* Drv_MipiLsClk_Check @ 0xffffff8008bbea30 body ffffff8008bbea30-ffffff8008bbea5f */

void Drv_MipiLsClk_Check(void)

{
  ulong uVar1;
  
  Drv_System_FmClk_Get(0x18);
  uVar1 = Drv_System_FmClk_Get(8);
  printk((char *)0xffffff8009a32c10,uVar1 & 0xffffffff,uVar1 & 0xffffffff);
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


