// SPDX-License-Identifier: GPL-2.0
/*
 * gt6min_init: /init for the GT6-CAR minimal recovery_a test image.
 *
 * Build: static aarch64, with the kernel nolibc (tools/include/nolibc).
 *
 * What this program does:
 *  1. Mounts proc, sysfs, devtmpfs and pstore (RAM only).
 *  2. Writes a banner and the kernel version to /dev/kmsg and /dev/tty0.
 *  3. Lists /sys/block (no loop, nbd, ram, zram) and each block device
 *     with its partition name.
 *     It reads sysfs only. It does not open a block device.
 *  4. Lists the pstore files of the previous boot and shows the end of
 *     the previous console and pmsg records on /dev/tty0.
 *  5. Writes one marker line to /dev/pmsg0.
 *  6. For 120 s: writes a pin-finder line to /dev/ttyMSM0 each 200 ms
 *     and a countdown to /dev/tty0 each 1 s. It never reads the UART.
 *  7. Calls reboot(LINUX_REBOOT_CMD_RESTART).
 *
 * This program does not mount a block device and does not write to a
 * block device or to a partition.
 */

#define WINDOW_S	120
#define TICK_MS		200
#define TICKS_PER_S	(1000 / TICK_MS)
#define BANNER_EVERY	25	/* UART banner each 25 ticks (5 s) */

/* Kernel struct termios (asm-generic layout, arm64). */
struct k_termios {
	unsigned int c_iflag;
	unsigned int c_oflag;
	unsigned int c_cflag;
	unsigned int c_lflag;
	unsigned char c_line;
	unsigned char c_cc[19];
};

#define K_TCGETS	0x5401
#define K_TCSETS	0x5402
#define K_CBAUD		0010017
#define K_B115200	0010002
#define K_CSIZE		0000060
#define K_CS8		0000060
#define K_CSTOPB	0000100
#define K_CREAD		0000200
#define K_PARENB	0000400
#define K_CLOCAL	0004000
#define K_CRTSCTS	020000000000

static int fd_kmsg = -1;
static int fd_tty0 = -1;
static int fd_uart = -1;
static struct utsname uts;

static void put(int fd, const char *s)
{
	if (fd >= 0)
		write(fd, s, strlen(s));
}

/* One log line: to /dev/kmsg (console, ramoops) with a "gt6min: " prefix. */
static void logk(const char *s)
{
	char buf[512];

	snprintf(buf, sizeof(buf), "<5>gt6min: %s\n", s);
	put(fd_kmsg, buf);
}

static void read_small(const char *path, char *out, int len)
{
	int fd, n;

	out[0] = '\0';
	fd = open(path, O_RDONLY);
	if (fd < 0)
		return;
	n = read(fd, out, len - 1);
	close(fd);
	if (n < 0)
		n = 0;
	out[n] = '\0';
	while (n > 0 && (out[n - 1] == '\n' || out[n - 1] == ' '))
		out[--n] = '\0';
}

/* Find "KEY=value" in a uevent text. Copy the value to out. */
static void uevent_get(const char *ue, const char *key, char *out, int len)
{
	int kl = strlen(key);
	const char *p = ue;

	out[0] = '\0';
	while (*p) {
		if (strncmp(p, key, kl) == 0 && p[kl] == '=') {
			int i = 0;

			p += kl + 1;
			while (*p && *p != '\n' && i < len - 1)
				out[i++] = *p++;
			out[i] = '\0';
			return;
		}
		while (*p && *p != '\n')
			p++;
		if (*p)
			p++;
	}
}

static void banner(void)
{
	char buf[256];

	logk("GT6-CAR minimal Linux test image (recovery_a)");
	snprintf(buf, sizeof(buf), "kernel %s %s %s", uts.release, uts.version, uts.machine);
	logk(buf);
	logk("No partition is mounted. No block device is written.");
	snprintf(buf, sizeof(buf), "The unit restarts after %d s.", WINDOW_S);
	logk(buf);

	put(fd_tty0, "\n==== GT6-CAR minimal Linux test (recovery_a) ====\n");
	snprintf(buf, sizeof(buf), "kernel %s %s\n", uts.release, uts.version);
	put(fd_tty0, buf);
}

static void list_sys_block(void)
{
	char line[256];
	struct dirent ent, *res;
	DIR *d;
	int n = 0;

	logk("/sys/block:");
	d = opendir("/sys/block");
	if (!d) {
		logk("cannot open /sys/block");
		return;
	}
	while (readdir_r(d, &ent, &res) == 0 && res) {
		char path[160], size[32];

		if (ent.d_name[0] == '.')
			continue;
		/* Virtual disks (loop, nbd, ram, zram) fill the screen. Skip them. */
		if (strncmp(ent.d_name, "loop", 4) == 0 || strncmp(ent.d_name, "nbd", 3) == 0 ||
		    strncmp(ent.d_name, "ram", 3) == 0 || strncmp(ent.d_name, "zram", 4) == 0)
			continue;
		snprintf(path, sizeof(path), "/sys/block/%s/size", ent.d_name);
		read_small(path, size, sizeof(size));
		snprintf(line, sizeof(line), "  disk %s sectors=%s", ent.d_name, size);
		logk(line);
		n++;
	}
	closedir(d);
	snprintf(line, sizeof(line), "/sys/block entries: %d", n);
	logk(line);
}

static void list_partitions(void)
{
	char line[256];
	struct dirent ent, *res;
	DIR *d;
	int n = 0;

	logk("block devices with partition names (sysfs only):");
	d = opendir("/sys/class/block");
	if (!d) {
		logk("cannot open /sys/class/block");
		return;
	}
	while (readdir_r(d, &ent, &res) == 0 && res) {
		char path[160], ue[512], pname[64], size[32];

		if (ent.d_name[0] == '.')
			continue;
		snprintf(path, sizeof(path), "/sys/class/block/%s/uevent", ent.d_name);
		read_small(path, ue, sizeof(ue));
		uevent_get(ue, "PARTNAME", pname, sizeof(pname));
		if (!pname[0])
			continue;
		snprintf(path, sizeof(path), "/sys/class/block/%s/size", ent.d_name);
		read_small(path, size, sizeof(size));
		snprintf(line, sizeof(line), "  %s %s sectors=%s", ent.d_name, pname, size);
		logk(line);
		n++;
	}
	closedir(d);
	snprintf(line, sizeof(line), "named partitions: %d", n);
	logk(line);
	snprintf(line, sizeof(line), "UFS partitions found: %d\n", n);
	put(fd_tty0, line);
}

static void list_pstore(void)
{
	char line[256];
	struct dirent ent, *res;
	DIR *d;
	int n = 0;

	if (mount("pstore", "/sys/fs/pstore", "pstore", 0, NULL) < 0) {
		logk("pstore mount failed");
		put(fd_tty0, "pstore: mount failed\n");
		return;
	}
	d = opendir("/sys/fs/pstore");
	if (!d)
		return;
	while (readdir_r(d, &ent, &res) == 0 && res) {
		if (ent.d_name[0] == '.')
			continue;
		snprintf(line, sizeof(line), "pstore from the previous boot: %s", ent.d_name);
		logk(line);
		n++;
	}
	closedir(d);
	snprintf(line, sizeof(line), "pstore files from the previous boot: %d\n", n);
	logk(line);
	put(fd_tty0, line);
}

/*
 * Stock Android and TWRP v4 (4.14.190-perf, CONFIG_PSTORE not set) cannot
 * read ramoops. Thus show the end of the previous records on tty0 only.
 * The text does not go to /dev/kmsg, so the new record does not grow.
 */
static void show_pstore_tail(const char *name, int tail)
{
	static char buf[4096];
	char path[96], hdr[160];
	int fd, n, total = 0;

	snprintf(path, sizeof(path), "/sys/fs/pstore/%s", name);
	fd = open(path, O_RDONLY);
	if (fd < 0)
		return;
	/* Keep the last "tail" bytes of the file in buf (ring copy). */
	for (;;) {
		char chunk[1024];
		char *src = chunk;

		n = read(fd, chunk, sizeof(chunk));
		if (n <= 0)
			break;
		if (n > tail) {
			/* Keep only the last "tail" bytes of this chunk. */
			src = chunk + (n - tail);
			n = tail;
		}
		if (total + n > tail) {
			int drop = total + n - tail;

			memmove(buf, buf + drop, total - drop);
			total -= drop;
		}
		memcpy(buf + total, src, n);
		total += n;
	}
	close(fd);
	snprintf(hdr, sizeof(hdr), "\n---- previous boot: end of %s (%d bytes) ----\n", name, total);
	put(fd_tty0, hdr);
	if (fd_tty0 >= 0 && total > 0)
		write(fd_tty0, buf, total);
	put(fd_tty0, "\n---- end of previous record ----\n");
}

static void write_pmsg_marker(void)
{
	char buf[256];
	int fd = open("/dev/pmsg0", O_WRONLY);

	if (fd < 0) {
		logk("cannot open /dev/pmsg0");
		return;
	}
	snprintf(buf, sizeof(buf), "GT6MIN-PMSG-MARKER kernel=%s window=%ds\n",
		 uts.release, WINDOW_S);
	put(fd, buf);
	close(fd);
	logk("pmsg marker written to /dev/pmsg0");
}

/* Set 115200 8N1, no flow control, raw output. Do not enable read use. */
static void uart_setup(void)
{
	struct k_termios t;

	fd_uart = open("/dev/ttyMSM0", O_WRONLY | O_NOCTTY | O_NONBLOCK);
	if (fd_uart < 0) {
		logk("cannot open /dev/ttyMSM0");
		return;
	}
	if (ioctl(fd_uart, K_TCGETS, &t) == 0) {
		t.c_cflag &= ~(K_CBAUD | K_CSIZE | K_CSTOPB | K_PARENB | K_CRTSCTS);
		t.c_cflag |= K_B115200 | K_CS8 | K_CLOCAL;
		t.c_oflag = 0;
		if (ioctl(fd_uart, K_TCSETS, &t) != 0)
			logk("ttyMSM0 TCSETS failed");
	} else {
		logk("ttyMSM0 TCGETS failed");
	}
	logk("UART pin-finder pattern on /dev/ttyMSM0 each 200 ms");
}

static void uart_banner(void)
{
	char buf[256];

	put(fd_uart, "\r\nGT6-CAR minimal Linux test (recovery_a)\r\n");
	snprintf(buf, sizeof(buf), "kernel %s %s\r\n", uts.release, uts.version);
	put(fd_uart, buf);
}

int main(int argc, char **argv)
{
	char buf[128];
	unsigned int tick, total = WINDOW_S * TICKS_PER_S;

	(void)argc;
	(void)argv;

	mkdir("/proc", 0755);
	mkdir("/sys", 0755);
	mkdir("/dev", 0755);
	mount("proc", "/proc", "proc", 0, NULL);
	mount("sysfs", "/sys", "sysfs", 0, NULL);
	mount("devtmpfs", "/dev", "devtmpfs", 0, NULL);

	fd_kmsg = open("/dev/kmsg", O_WRONLY);
	fd_tty0 = open("/dev/tty0", O_WRONLY | O_NOCTTY);
	uname(&uts);

	banner();
	list_sys_block();
	list_partitions();
	list_pstore();
	show_pstore_tail("pmsg-ramoops-0", 512);
	show_pstore_tail("console-ramoops-0", 2048);
	write_pmsg_marker();
	uart_setup();

	/* Final summary stays on the screen, under the kernel log. */
	put(fd_tty0, "\n==== GT6-CAR minimal Linux test: init is running ====\n");
	snprintf(buf, sizeof(buf), "kernel %s\n", uts.release);
	put(fd_tty0, buf);

	for (tick = 0; tick < total; tick++) {
		if (tick % BANNER_EVERY == 0)
			uart_banner();
		snprintf(buf, sizeof(buf), "GT6-UART-TEST 115200 8N1 #%u\r\n", tick);
		put(fd_uart, buf);
		if (tick % TICKS_PER_S == 0) {
			snprintf(buf, sizeof(buf), "\rRestart in %3u s ", (total - tick) / TICKS_PER_S);
			put(fd_tty0, buf);
		}
		msleep(TICK_MS);
	}

	logk("120 s window ends. Restart now (LINUX_REBOOT_CMD_RESTART).");
	put(fd_tty0, "\nRestart now.\n");
	reboot(LINUX_REBOOT_CMD_RESTART);

	/* reboot() does not return on success. Stay here if it fails. */
	logk("reboot() failed");
	for (;;)
		sleep(60);
	return 0;
}
