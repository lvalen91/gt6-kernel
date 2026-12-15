#include <stddef.h>
#include "/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/vendor/ais_camera/ais_sensor_iface.h"
_Static_assert(sizeof(struct camera_i2c_reg_array)==8,"a");
_Static_assert(offsetof(struct camera_i2c_reg_setting,size)==8,"b");
_Static_assert(offsetof(struct camera_i2c_reg_setting,addr_type)==0xc,"c");
_Static_assert(offsetof(struct camera_i2c_reg_setting,delay)==0x14,"d");
_Static_assert(offsetof(struct ais_slave_write_cfg,slave_addr)==0x18,"e");
_Static_assert(sizeof(struct sensor_platform_func_table)==56,"f");
int main(void){return 0;}
