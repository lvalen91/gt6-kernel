/* Drv_MipiLsClk_Check @ 0xffffff8008bbea30/*Drv_MipiLsClk_Check*/ body ffffff8008bbea30-ffffff8008bbea5f */

void Drv_MipiLsClk_Check(void)

{
  undefined4 uVar1;
  
  Drv_System_FmClk_Get(0x18);
  uVar1 = Drv_System_FmClk_Get(8);
  printk(0xffffff8009a32c10/*<KERN_3>"RX byte Clk: %ld, Tx byte Clk: %ld\n"*/,uVar1,uVar1);
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}


