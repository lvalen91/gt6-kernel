/* lt9211c_resume @ 0xffffff8008bc3718/*lt9211c_resume*/ body ffffff8008bc3718-ffffff8008bc3757 */

undefined8 lt9211c_resume(void)

{
  Mod_LT9211C_Resume();
  printk((char *)0xffffff8009a3396c/*<KERN_3>"%s +++"*/,0xffffff8009a33975/*"reset_lt9211c"*/);
  is_first_init = 0;
  printk((char *)0xffffff8009a33940/*<KERN_3>"==========lt9211c_resume================\n"*/);
  return 0;
}


