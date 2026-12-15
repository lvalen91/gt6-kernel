/* lt9211c_driver_exit @ 0xffffff8009c898c8/*lt9211c_driver_exit*/ body ffffff8009c898c8-ffffff8009c898e3 */

void lt9211c_driver_exit(void)

{
  i2c_del_driver(&lt9211c_driver);
  return;
}


