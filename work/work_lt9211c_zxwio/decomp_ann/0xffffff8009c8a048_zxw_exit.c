/* zxw_exit @ 0xffffff8009c8a048/*zxw_exit*/ body ffffff8009c8a048-ffffff8009c8a063 */

void zxw_exit(void)

{
  misc_deregister(&zxw_io_device);
  return;
}


