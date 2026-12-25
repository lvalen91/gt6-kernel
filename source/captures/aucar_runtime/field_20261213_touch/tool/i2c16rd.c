/* i2c16rd BUS ADDR REG16 LEN : one combined I2C transfer (write 2-byte register, repeated start, read LEN). Read only. */
#include <stdio.h>
#include <stdlib.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/ioctl.h>
#include <linux/i2c.h>
#include <linux/i2c-dev.h>
int main(int c,char**v){ if(c<5){fprintf(stderr,"usage\n");return 2;}
 char p[32]; snprintf(p,sizeof p,"/dev/i2c-%s",v[1]); int fd=open(p,O_RDWR); if(fd<0){perror("open");return 1;}
 unsigned a=strtoul(v[2],0,0), r=strtoul(v[3],0,0), n=strtoul(v[4],0,0); if(n>256)n=256;
 unsigned char w[2]={r>>8,r&0xff}, b[256];
 struct i2c_msg m[2]={{a,0,2,w},{a,I2C_M_RD,(unsigned short)n,b}}; struct i2c_rdwr_ioctl_data d={m,2};
 if(ioctl(fd,I2C_RDWR,&d)<0){perror("I2C_RDWR");return 1;}
 printf("0x%04x:",r); for(unsigned i=0;i<n;i++)printf(" %02x",b[i]); printf("\n"); return 0;}
