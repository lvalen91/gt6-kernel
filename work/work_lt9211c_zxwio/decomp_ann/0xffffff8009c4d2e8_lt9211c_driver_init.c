/* lt9211c_driver_init @ 0xffffff8009c4d2e8/*lt9211c_driver_init*/ body ffffff8009c4d2e8-ffffff8009c4d307 */

void lt9211c_driver_init(void)

{
  i2c_register_driver(0,&lt9211c_driver);
  return;
}


