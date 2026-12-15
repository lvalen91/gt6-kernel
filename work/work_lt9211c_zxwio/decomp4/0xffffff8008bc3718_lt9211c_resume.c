/* lt9211c_resume @ 0xffffff8008bc3718 body ffffff8008bc3718-ffffff8008bc3757 */

undefined8 lt9211c_resume(void)

{
  Mod_LT9211C_Resume();
  printk((char *)0xffffff8009a3396c,0xffffff8009a33975);
  is_first_init = 0;
  printk((char *)0xffffff8009a33940);
  return 0;
}


