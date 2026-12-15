// SPDX-License-Identifier: GPL-2.0
/* TEST ONLY: print CLOCK_MONOTONIC in ns (busybox date has no %N). gcc -static -O2 */
#include <stdio.h>
#include <time.h>
int main(void)
{
	struct timespec ts;

	clock_gettime(CLOCK_MONOTONIC, &ts);
	printf("%lld\n", (long long)ts.tv_sec * 1000000000LL + ts.tv_nsec);
	return 0;
}
