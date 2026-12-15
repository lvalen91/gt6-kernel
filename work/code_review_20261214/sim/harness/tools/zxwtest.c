// SPDX-License-Identifier: GPL-2.0
/*
 * zxwtest: TEST-ONLY user space tool for the zxw-io simulation.
 * Build (static): gcc -static -O2 -Wall -o zxwtest zxwtest.c
 *
 * zxwtest events <frames>  create a uinput multitouch source (INPUT_PROP_DIRECT),
 *                          feed frames, read the TouchScreenZXW evdev node and
 *                          /dev/zxw_io, check the values, print the latency
 *                          (CLOCK_MONOTONIC, source write -> TouchScreenZXW SYN).
 * zxwtest source <seconds>  create the uinput source only and send one frame
 *                          each 10 ms for <seconds> (for probe/remove cycles).
 * zxwtest uevent           write /sys/touch_type/uevent_point and read the
 *                          KOBJ_CHANGE uevent on NETLINK_KOBJECT_UEVENT.
 * Each check prints "CHECK <name> PASS|FAILED <detail>".
 */
#include <dirent.h>
#include <errno.h>
#include <fcntl.h>
#include <linux/input.h>
#include <linux/netlink.h>
#include <linux/uinput.h>
#include <poll.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/ioctl.h>
#include <sys/socket.h>
#include <time.h>
#include <unistd.h>

static int fails;

static void check(const char *name, int ok, const char *fmt, long a, long b)
{
	printf("CHECK %s %s ", name, ok ? "PASS" : "FAILED");
	printf(fmt, a, b);
	printf("\n");
	if (!ok)
		fails++;
}

static int64_t now_ns(void)
{
	struct timespec ts;

	clock_gettime(CLOCK_MONOTONIC, &ts);
	return (int64_t)ts.tv_sec * 1000000000LL + ts.tv_nsec;
}

static int open_by_name(const char *want)
{
	char path[128], name[128];
	struct dirent *e;
	DIR *d = opendir("/sys/class/input");
	int fd = -1;

	if (!d)
		return -1;
	while ((e = readdir(d))) {
		FILE *f;

		if (strncmp(e->d_name, "event", 5))
			continue;
		snprintf(path, sizeof(path), "/sys/class/input/%s/device/name", e->d_name);
		f = fopen(path, "r");
		if (!f)
			continue;
		if (fgets(name, sizeof(name), f)) {
			name[strcspn(name, "\n")] = 0;
			if (!strcmp(name, want)) {
				snprintf(path, sizeof(path), "/dev/input/%s", e->d_name);
				fd = open(path, O_RDONLY | O_NONBLOCK);
			}
		}
		fclose(f);
		if (fd >= 0)
			break;
	}
	closedir(d);
	return fd;
}

static void emit(int fd, int type, int code, int val)
{
	struct input_event ev = { .type = type, .code = code, .value = val };

	if (write(fd, &ev, sizeof(ev)) != sizeof(ev))
		perror("uinput write");
}

static void abs_setup(int fd, int code, int min, int max)
{
	struct uinput_abs_setup a = { .code = code, .absinfo = { .minimum = min, .maximum = max } };

	ioctl(fd, UI_SET_ABSBIT, code);
	ioctl(fd, UI_ABS_SETUP, &a);
}

static int make_source(void)
{
	struct uinput_setup us = { .id = { .bustype = BUS_VIRTUAL, .vendor = 0x6, .product = 0x6 } };
	int fd = open("/dev/uinput", O_WRONLY | O_NONBLOCK);

	if (fd < 0)
		return -1;
	ioctl(fd, UI_SET_EVBIT, EV_SYN);
	ioctl(fd, UI_SET_EVBIT, EV_KEY);
	ioctl(fd, UI_SET_EVBIT, EV_ABS);
	ioctl(fd, UI_SET_KEYBIT, BTN_TOUCH);
	ioctl(fd, UI_SET_KEYBIT, KEY_F1);
	ioctl(fd, UI_SET_KEYBIT, KEY_LEFTMETA);
	ioctl(fd, UI_SET_PROPBIT, INPUT_PROP_DIRECT);
	abs_setup(fd, ABS_MT_SLOT, 0, 9);
	abs_setup(fd, ABS_MT_TRACKING_ID, 0, 65535);
	abs_setup(fd, ABS_MT_POSITION_X, 0, 1919);
	abs_setup(fd, ABS_MT_POSITION_Y, 0, 1919);
	abs_setup(fd, ABS_MT_TOUCH_MAJOR, 0, 255);
	abs_setup(fd, ABS_MT_WIDTH_MAJOR, 0, 255);
	strcpy(us.name, "gt6sim-ts");
	ioctl(fd, UI_DEV_SETUP, &us);
	if (ioctl(fd, UI_DEV_CREATE) < 0)
		return -1;
	return fd;
}

/* Read the vdev until SYN_REPORT or timeout. Keep the last X/Y/slot/id values. */
struct frame {
	int x, y, slot, id, orient, n;
	int64_t t_ns;
};

static int read_frame(int fd, struct frame *fr, int timeout_ms)
{
	struct input_event ev;
	struct pollfd p = { .fd = fd, .events = POLLIN };

	memset(fr, 0, sizeof(*fr));
	fr->x = fr->y = fr->slot = fr->id = -2;
	for (;;) {
		if (poll(&p, 1, timeout_ms) <= 0)
			return -1;
		while (read(fd, &ev, sizeof(ev)) == sizeof(ev)) {
			fr->n++;
			if (ev.type == EV_ABS && ev.code == ABS_MT_POSITION_X)
				fr->x = ev.value;
			if (ev.type == EV_ABS && ev.code == ABS_MT_POSITION_Y)
				fr->y = ev.value;
			if (ev.type == EV_ABS && ev.code == ABS_MT_SLOT)
				fr->slot = ev.value;
			if (ev.type == EV_ABS && ev.code == ABS_MT_TRACKING_ID)
				fr->id = ev.value;
			if (ev.type == EV_ABS && ev.code == ABS_MT_ORIENTATION)
				fr->orient = ev.value;
			if (ev.type == EV_SYN && ev.code == SYN_REPORT) {
				fr->t_ns = (int64_t)ev.input_event_sec * 1000000000LL +
					   ev.input_event_usec * 1000LL;
				return 0;
			}
		}
	}
}

static int read_word(int fd, uint32_t *w, int timeout_ms)
{
	struct pollfd p = { .fd = fd, .events = POLLIN };

	if (poll(&p, 1, timeout_ms) <= 0)
		return -1;
	return read(fd, w, 4) == 4 ? 0 : -1;
}

static void touch(int fd, int slot, int id, int x, int y)
{
	emit(fd, EV_ABS, ABS_MT_SLOT, slot);
	emit(fd, EV_ABS, ABS_MT_TRACKING_ID, id);
	if (id >= 0) {
		emit(fd, EV_ABS, ABS_MT_POSITION_X, x);
		emit(fd, EV_ABS, ABS_MT_POSITION_Y, y);
		emit(fd, EV_ABS, ABS_MT_TOUCH_MAJOR, 20);
	}
}

static int cmp64(const void *a, const void *b)
{
	int64_t x = *(const int64_t *)a, y = *(const int64_t *)b;

	return x < y ? -1 : x > y;
}

static int do_events(int frames)
{
	int src, vdev, zio, clk = CLOCK_MONOTONIC, i;
	struct frame fr;
	uint32_t w;
	int64_t *lat, t0;
	struct input_absinfo ai;

	src = make_source();
	if (src < 0) {
		perror("uinput");
		return 2;
	}
	sleep(1);
	vdev = open_by_name("TouchScreenZXW");
	zio = open("/dev/zxw_io", O_RDWR | O_NONBLOCK);
	check("open_vdev_and_dev", vdev >= 0 && zio >= 0, "vdev=%ld zxw_io=%ld", vdev, zio);
	if (vdev < 0 || zio < 0)
		return 2;
	ioctl(vdev, EVIOCSCLOCKID, &clk);

	/* Ranges of the live unit: 08_touch_input.txt (X 0..1080, Y 0..1920, slot 0..15) */
	ioctl(vdev, EVIOCGABS(ABS_MT_POSITION_X), &ai);
	check("abs_x_range", ai.minimum == 0 && ai.maximum == 1080, "min=%ld max=%ld", ai.minimum, ai.maximum);
	ioctl(vdev, EVIOCGABS(ABS_MT_POSITION_Y), &ai);
	check("abs_y_range", ai.minimum == 0 && ai.maximum == 1920, "min=%ld max=%ld", ai.minimum, ai.maximum);
	ioctl(vdev, EVIOCGABS(ABS_MT_SLOT), &ai);
	check("abs_slot_range", ai.minimum == 0 && ai.maximum == 15, "min=%ld max=%ld", ai.minimum, ai.maximum);
	ioctl(vdev, EVIOCGABS(ABS_MT_ORIENTATION), &ai);
	check("abs_orient_range", ai.minimum == 0 && ai.maximum == 1, "min=%ld max=%ld", ai.minimum, ai.maximum);

	/* 1. first contact: on-screen frame and /dev/zxw_io word 0xffffffff (zxw-io.c:697-701) */
	touch(src, 0, 100, 500, 900);
	emit(src, EV_SYN, SYN_REPORT, 0);
	check("frame_first", read_frame(vdev, &fr, 2000) == 0 && fr.x == 500 && fr.y == 900,
	      "x=%ld y=%ld", fr.x, fr.y);
	check("word_first_beep", read_word(zio, &w, 2000) == 0 && w == 0xffffffffu, "word=0x%lx %ld",
	      (long)w, 0);

	/* 2. latency: move the contact "frames" times */
	lat = calloc(frames, sizeof(*lat));
	for (i = 0; i < frames; i++) {
		int x = 100 + (i * 7) % 900, y = 100 + (i * 13) % 1700;

		t0 = now_ns();
		touch(src, 0, 100, x, y);
		emit(src, EV_SYN, SYN_REPORT, 0);
		if (read_frame(vdev, &fr, 2000) || fr.x != x || fr.y != y) {
			check("frame_move", 0, "i=%ld x=%ld", i, fr.x);
			break;
		}
		lat[i] = fr.t_ns - t0;
	}
	if (i == frames) {
		qsort(lat, frames, sizeof(*lat), cmp64);
		check("frame_move", 1, "frames=%ld %ld", frames, 0);
		printf("LATENCY_NS n=%d min=%lld p50=%lld p99=%lld max=%lld\n", frames,
		       (long long)lat[0], (long long)lat[frames / 2],
		       (long long)lat[frames * 99 / 100], (long long)lat[frames - 1]);
	}

	/* 3. release: TRACKING_ID -1 and word with bit 31 */
	touch(src, 0, -1, 0, 0);
	emit(src, EV_SYN, SYN_REPORT, 0);
	check("frame_release", read_frame(vdev, &fr, 2000) == 0 && fr.id == -1, "id=%ld %ld", fr.id, 0);
	/* The last word is 0xffffffff (bit 31 set): set_key_data(0) adds no word (zxw-io.c:507-510) */
	check("word_release_none", read_word(zio, &w, 500) != 0, "word=0x%lx %ld", (long)w, 0);

	/* 4. touch key KEY_F1 -> keys bit 1 -> word (6000 << 16 | 6000) (zxw-io.c:770-775, 898-906) */
	emit(src, EV_KEY, KEY_F1, 1);
	emit(src, EV_SYN, SYN_REPORT, 0);
	check("word_key_f1", read_word(zio, &w, 2000) == 0 && w == ((6000u << 16) | 6000u),
	      "word=0x%lx expect=0x%lx", (long)w, (long)((6000u << 16) | 6000u));
	emit(src, EV_KEY, KEY_F1, 0);
	emit(src, EV_SYN, SYN_REPORT, 0);
	check("word_key_release", read_word(zio, &w, 2000) == 0 && (w & 0x80000000u), "word=0x%lx %ld", (long)w, 0);
	while (read_frame(vdev, &fr, 200) == 0)
		;

	/* 5. off-screen contact X 1500 > abs_x_max 1080: a key word each 5th frame (zxw-io.c:734-743) */
	{
		int words = 0, zero_seen = 0;
		uint32_t last = 0;

		/* y changes in each frame: the input core drops repeated values */
		for (i = 0; i < 10; i++) {
			touch(src, 0, 101, 1500, 700 + i);
			emit(src, EV_SYN, SYN_REPORT, 0);
			if (read_frame(vdev, &fr, 1000) == 0 && fr.x == 0 && fr.y == 0)
				zero_seen = 1;
		}
		while (read_word(zio, &w, 300) == 0) {
			words++;
			last = w;
		}
		/*
		 * /dev/zxw_io keeps one word (zxw-io.c:511-517), so the read after the
		 * loop gets the last word only. The divider of 5 (zxw-io.c:734-738) gives
		 * words at frames 1 and 6, so the last word is (1500, 705).
		 */
		check("offscreen_key_words", words == 1 && last == ((1500u << 16) | 705u),
		      "words=%ld last=0x%lx", words, (long)last);
		check("offscreen_pos_zero", zero_seen, "zero_seen=%ld %ld", zero_seen, 0);
	}
	touch(src, 0, -1, 0, 0);
	emit(src, EV_SYN, SYN_REPORT, 0);
	while (read_frame(vdev, &fr, 300) == 0)
		;
	while (read_word(zio, &w, 100) == 0)
		;

	/* 6. write() to /dev/zxw_io: slot 1 contact at (300, 400) (zxw-io.c:586-613) */
	w = (1u << 29) | (300u << 16) | 400u;
	check("dev_write", write(zio, &w, 4) == 4, "ret %ld %ld", 4, 0);
	check("dev_write_frame", read_frame(vdev, &fr, 2000) == 0 && fr.slot == 1 && fr.x == 300 && fr.y == 400,
	      "slot=%ld x=%ld", fr.slot, fr.x);
	w = 0x80000000u | (1u << 29);
	write(zio, &w, 4);
	check("dev_write_release", read_frame(vdev, &fr, 2000) == 0 && fr.id == -1, "id=%ld %ld", fr.id, 0);
	check("dev_short_write", write(zio, &w, 2) < 0 && errno == EINVAL, "errno=%ld %ld", errno, 0);
	check("dev_ioctl_enotty", ioctl(zio, 0x1234, 0) < 0 && errno == ENOTTY, "errno=%ld %ld", errno, 0);

	/* 7. burst: 200 frames without a read (ring of 16 drops the oldest frames) */
	t0 = now_ns();
	for (i = 0; i < 200; i++) {
		touch(src, i % 5, 200 + i % 5, 100 + i, 100 + i);
		emit(src, EV_SYN, SYN_REPORT, 0);
	}
	printf("BURST_NS 200 frames written in %lld ns\n", (long long)(now_ns() - t0));
	usleep(500000);
	i = 0;
	while (read_frame(vdev, &fr, 300) == 0)
		i++;
	check("burst_no_hang", i > 0, "vdev frames read=%ld %ld", i, 0);
	for (i = 0; i < 5; i++)
		touch(src, i, -1, 0, 0);
	emit(src, EV_SYN, SYN_REPORT, 0);

	ioctl(src, UI_DEV_DESTROY);
	close(src);
	usleep(300000);
	close(vdev);
	close(zio);
	printf("FAILS %d\n", fails);
	return fails ? 1 : 0;
}

static int do_uevent(void)
{
	struct sockaddr_nl sa = { .nl_family = AF_NETLINK, .nl_groups = 1 };
	char buf[4096];
	int s, fd, n, found = 0;
	struct pollfd p;

	s = socket(AF_NETLINK, SOCK_DGRAM, NETLINK_KOBJECT_UEVENT);
	if (s < 0 || bind(s, (struct sockaddr *)&sa, sizeof(sa)) < 0) {
		perror("netlink");
		return 2;
	}
	fd = open("/sys/touch_type/uevent_point", O_WRONLY);
	check("uevent_write", fd >= 0 && write(fd, "GT6SIM=1,B=2\n", 13) == 13, "fd=%ld %ld", fd, 0);
	close(fd);
	p.fd = s;
	p.events = POLLIN;
	while (poll(&p, 1, 2000) > 0) {
		n = recv(s, buf, sizeof(buf) - 1, 0);
		if (n <= 0)
			break;
		buf[n] = 0;
		if (strstr(buf, "change@") && strstr(buf, "zxw_io")) {
			int i;

			for (i = 0; i < n; i++)
				if (!buf[i])
					buf[i] = '|';
			printf("UEVENT %s\n", buf);
			found = 1;
			break;
		}
	}
	check("uevent_change", found, "found=%ld %ld", found, 0);
	fd = open("/sys/touch_type/uevent_point", O_WRONLY);
	n = write(fd, "bad value", 9);
	check("uevent_reject_space", n < 0 && errno == EINVAL, "ret=%ld errno=%ld", n, errno);
	n = write(fd, "=1", 2);
	check("uevent_reject_nokey", n < 0 && errno == EINVAL, "ret=%ld errno=%ld", n, errno);
	memset(buf, 'A', 300);
	buf[300] = '=';
	n = write(fd, buf, 302);
	check("uevent_reject_long", n < 0 && errno == EINVAL, "ret=%ld errno=%ld", n, errno);
	close(fd);
	printf("FAILS %d\n", fails);
	return fails ? 1 : 0;
}

static int do_source(int seconds)
{
	int src = make_source(), i;

	if (src < 0)
		return 2;
	for (i = 0; i < seconds * 100; i++) {
		touch(src, i % 3, 300 + i % 3, 100 + i % 900, 100 + i % 1700);
		emit(src, EV_SYN, SYN_REPORT, 0);
		usleep(10000);
	}
	ioctl(src, UI_DEV_DESTROY);
	close(src);
	return 0;
}

int main(int argc, char **argv)
{
	setvbuf(stdout, NULL, _IOLBF, 0);
	if (argc >= 2 && !strcmp(argv[1], "events"))
		return do_events(argc >= 3 ? atoi(argv[2]) : 500);
	if (argc >= 3 && !strcmp(argv[1], "source"))
		return do_source(atoi(argv[2]));
	if (argc >= 2 && !strcmp(argv[1], "uevent"))
		return do_uevent();
	fprintf(stderr, "usage: zxwtest events <frames> | uevent\n");
	return 2;
}
