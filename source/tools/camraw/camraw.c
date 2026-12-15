/* camraw: dump raw AIS frames via the unit's libais_fibo_carcam.so (same path as libais_camera.so open_camera @0x1020fc).
 * Layouts derived from decompilation (update13-2 / unit libs pulled 2026-12-10):
 *  fibo_carcam_init(struct{int dev_idx; void* cb@8})            libais_fibo_carcam.so @0x102014
 *  fibo_carcam_ioctl(h, cmd, param, size)                       @0x102354
 *    cmd0 size4   : inputs_num
 *    cmd1 size0x10: {int input_idx; u64 hndl@8} open (ais_open + set event cb/mask 7)
 *    cmd2 size8   : {u64 hndl} close
 *    cmd3 size0x48: {int input_idx; int param; int v0; int v1; ...} set param (param 1 = resolution)
 *    cmd4 size0x48: get param
 *    cmd5 size8   : {u64 hndl} alloc 4 GraphicBuffer + ais_s_buffers + ais_start
 *    cmd6 size8   : {u64 hndl} ais_stop + free buffers
 *  cb(ccam_h, event, qcarcam_hndl, 8): event 1 = frame ready                      @0x103880
 *  ais_get_frame(hndl, frame_info[0x28], timeout_ns, flags)     libais_client.so @0x109688
 *    frame_info: idx@0 flags@4 seq_no@8 timestamp@0x10 timestamp_system@0x18 field_type@0x20
 *  buffer table in ccam handle: size = ((int*)h)[in*0x18+idx*6+0x203], ptr = *(void**)&((int*)h)[in*0x18+idx*6+0x204]
 *  ais_query_inputs(buf, n, &ret) entries 0x140 bytes           libais_client.so @0x107ca0
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
#include <dlfcn.h>
#include <unistd.h>
#include <pthread.h>
#include <time.h>

typedef void *(*init_t)(void *);
typedef int (*ioctl_t)(void *, int, void *, int);
typedef int (*deinit_t)(void *);
typedef int (*query_t)(void *, unsigned, unsigned *);
typedef int (*getframe_t)(void *, void *, uint64_t, unsigned);
typedef int (*relframe_t)(void *, int);
typedef int (*gparam_t)(void *, int, void *);

static ioctl_t f_ioctl; static getframe_t f_get; static relframe_t f_rel;
static void *g_h; static void *g_cam; static int g_in;
static int g_want = 10, g_got = 0, g_skip = 5, g_seen = 0;
static size_t g_keep = 0;
static uint8_t **g_data; static uint8_t (*g_info)[0x28]; static int *g_size; static void **g_ptr;
static struct timespec *g_ts;
static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER; static pthread_cond_t cv = PTHREAD_COND_INITIALIZER;
static int g_events[8];

static int cb(void *h, int ev, void *hndl, int sz) {
  (void)sz;
  if (ev >= 0 && ev < 8) g_events[ev]++;
  if (ev != 1 || hndl != g_cam) return 0;
  uint8_t fi[0x28]; memset(fi, 0, sizeof fi);
  int rc = f_get(hndl, fi, 500000000ULL, 0);
  if (rc) { fprintf(stderr, "ais_get_frame rc=%d\n", rc); return 0; }
  int idx = *(int *)fi;
  int *p = (int *)h;
  int size = p[g_in * 0x18 + idx * 6 + 0x203];
  void *ptr = *(void **)&p[g_in * 0x18 + idx * 6 + 0x204];
  pthread_mutex_lock(&mu);
  if (g_seen++ >= g_skip && g_got < g_want) {
    int n = g_got;
    size_t keep = (n == 0 || g_keep == 0 || g_keep > (size_t)size) ? (size_t)size : g_keep;
    clock_gettime(CLOCK_MONOTONIC, &g_ts[n]);
    memcpy(g_info[n], fi, 0x28); g_size[n] = size; g_ptr[n] = ptr;
    g_data[n] = malloc(keep);
    if (g_data[n]) memcpy(g_data[n], ptr, keep);
    g_got++;
    if (g_got >= g_want) pthread_cond_signal(&cv);
  }
  pthread_mutex_unlock(&mu);
  rc = f_rel(hndl, idx);
  if (rc) fprintf(stderr, "ais_release_frame rc=%d\n", rc);
  return 0;
}

static void hexdump(const uint8_t *b, size_t n) {
  for (size_t i = 0; i < n; i += 16) {
    printf("  %04zx:", i);
    for (size_t j = i; j < i + 16 && j < n; j++) printf(" %02x", b[j]);
    printf("  ");
    for (size_t j = i; j < i + 16 && j < n; j++) putchar(b[j] >= 32 && b[j] < 127 ? b[j] : '.');
    putchar('\n');
  }
}

int main(int argc, char **argv) {
  int dev = argc > 1 ? atoi(argv[1]) : 1;
  g_in = argc > 2 ? atoi(argv[2]) : 0;
  g_want = argc > 3 ? atoi(argv[3]) : 10;
  g_keep = argc > 4 ? strtoul(argv[4], 0, 0) : 0;   /* bytes kept for frames >0; frame 0 always full buffer */
  const char *out = argc > 5 ? argv[5] : "/data/local/tmp/camraw";
  int query_only = argc > 6 && !strcmp(argv[6], "query");
  setvbuf(stdout, 0, _IONBF, 0);

  void *L = dlopen("libais_fibo_carcam.so", RTLD_NOW | RTLD_GLOBAL);
  if (!L) { printf("dlopen fibo: %s\n", dlerror()); return 1; }
  void *C = dlopen("libais_client.so", RTLD_NOW | RTLD_GLOBAL);
  if (!C) { printf("dlopen client: %s\n", dlerror()); return 1; }
  init_t f_init = (init_t)dlsym(L, "fibo_carcam_init");
  f_ioctl = (ioctl_t)dlsym(L, "fibo_carcam_ioctl");
  deinit_t f_deinit = (deinit_t)dlsym(L, "fibo_carcam_deinit");
  query_t f_query = (query_t)dlsym(C, "ais_query_inputs");
  gparam_t f_gparam = (gparam_t)dlsym(C, "ais_g_param");
  f_get = (getframe_t)dlsym(C, "ais_get_frame"); f_rel = (relframe_t)dlsym(C, "ais_release_frame");
  if (!f_init || !f_ioctl || !f_deinit || !f_query || !f_get || !f_rel) { printf("dlsym failed\n"); return 1; }

  struct { int dev_idx; int pad; void *cb; } ip = { dev, 0, (void *)cb };
  g_h = f_init(&ip);
  printf("fibo_carcam_init(dev_idx=%d) = %p\n", dev, g_h);
  if (!g_h) return 2;

  unsigned n = 0; int rc = f_query(0, 0, &n);
  printf("ais_query_inputs(NULL,0) rc=%d n=%u\n", rc, n);
  static uint8_t q[16 * 0x140];
  for (int pass = 0; pass < 2; pass++) {
    memset(q, 0, sizeof q);
    if (pass == 1) for (int i = 0; i < 16; i++) *(int *)(q + i * 0x140) = dev;
    unsigned m = 0; rc = f_query(q, 16, &m);
    printf("ais_query_inputs(buf,16) first_int=%d rc=%d ret=%u\n", pass ? dev : 0, rc, m);
    for (unsigned i = 0; i < m && i < 16; i++) {
      uint8_t *e = q + i * 0x140;
      printf(" entry %u: w0=%d w1=%d\n", i, *(int *)e, *(int *)(e + 4));
      size_t last = 0x140; while (last > 16 && e[last - 1] == 0) last--;
      hexdump(e, (last + 15) & ~15u);
    }
  }
  int inputs = 0; rc = f_ioctl(g_h, 0, &inputs, 4);
  printf("ioctl0 inputs_num rc=0x%08x n=%d\n", rc, inputs);
  { int *p = (int *)g_h; printf("ccam map: dev_idx=%d inputs=%d desc[0..4]=%d %d %d %d %d\n", p[0xe], p[0xf], p[0x10], p[0x11], p[0x12], p[0x13], p[0x14]); }
  if (query_only) { f_deinit(g_h); return 0; }

  g_data = calloc(g_want, sizeof *g_data); g_info = calloc(g_want, 0x28); g_size = calloc(g_want, sizeof(int));
  g_ptr = calloc(g_want, sizeof(void *)); g_ts = calloc(g_want, sizeof *g_ts);

  struct { int idx; int pad; void *hndl; } op = { g_in, 0, 0 };
  rc = f_ioctl(g_h, 1, &op, 0x10);
  printf("ioctl1 open input_idx=%d rc=0x%08x hndl=%p\n", g_in, rc, op.hndl);
  if (rc) { f_deinit(g_h); return 3; }
  g_cam = op.hndl;

  int pr[0x12]; memset(pr, 0, sizeof pr); pr[0] = g_in; pr[1] = 1;
  rc = f_ioctl(g_h, 3, pr, 0x48); printf("ioctl3 set res(0,0) rc=0x%08x\n", rc);
  memset(pr, 0, sizeof pr); pr[0] = g_in; pr[1] = 1;
  rc = f_ioctl(g_h, 4, pr, 0x48); printf("ioctl4 get res rc=0x%08x w=%d h=%d\n", rc, pr[2], pr[3]);
  int W = pr[2], H = pr[3];
  static const int ids[] = {3,4,5,6,7,8,9,0x11,0x12,0x13};
  if (f_gparam) for (unsigned k = 0; k < sizeof ids / sizeof *ids; k++) {
    int id = ids[k]; uint8_t v[0x200]; memset(v, 0, sizeof v);
    int r = f_gparam(g_cam, id, v);
    printf("ais_g_param(%d) rc=%d : %08x %08x %08x %08x\n", id, r, *(unsigned *)v, *(unsigned *)(v + 4), *(unsigned *)(v + 8), *(unsigned *)(v + 12));
  }

  void *hp = g_cam;
  rc = f_ioctl(g_h, 5, &hp, 8); printf("ioctl5 start rc=0x%08x\n", rc);
  if (rc == 0) {
    { int *p = (int *)g_h; printf("s_buffers: color_fmt=0x%08x n_buffers=%d flags=%d; buf0 planes: w=%d h=%d stride=%d size=%d fd=%ld n_planes=%d\n",
        p[g_in * 6 + 0x2c], p[g_in * 6 + 0x30], p[g_in * 6 + 0x31],
        p[(g_in * 0x140 + 0x128) / 4], p[(g_in * 0x140 + 0x12c) / 4], p[(g_in * 0x140 + 0x130) / 4], p[(g_in * 0x140 + 0x134) / 4],
        *(long *)&p[(g_in * 0x140 + 0x138) / 4], p[(g_in * 0x140 + 0x170) / 4]); }
    struct timespec dl; clock_gettime(CLOCK_REALTIME, &dl); dl.tv_sec += 8;
    pthread_mutex_lock(&mu);
    while (g_got < g_want) if (pthread_cond_timedwait(&cv, &mu, &dl)) break;
    g_skip = 1 << 30;
    pthread_mutex_unlock(&mu);
    rc = f_ioctl(g_h, 6, &hp, 8); printf("ioctl6 stop rc=0x%08x\n", rc);
  }
  rc = f_ioctl(g_h, 2, &hp, 8); printf("ioctl2 close rc=0x%08x\n", rc);
  rc = f_deinit(g_h); printf("deinit rc=0x%08x\n", rc);
  printf("events: frame_ready=%d input_signal=%d error=%d ; frames seen=%d captured=%d\n", g_events[1], g_events[2], g_events[4], g_seen, g_got);

  char path[512]; snprintf(path, sizeof path, "%s_meta.tsv", out);
  FILE *m = fopen(path, "w");
  if (m) fprintf(m, "frame\tdev_idx\tinput_idx\tw\th\tbuf_idx\tflags\tseq_no\ttimestamp\ttimestamp_system\tfield_type\tbuf_size\tbytes_dumped\tclock_monotonic_ns\tframe_info_hex\n");
  for (int i = 0; i < g_got; i++) {
    uint8_t *fi = g_info[i];
    size_t keep = (i == 0 || g_keep == 0 || g_keep > (size_t)g_size[i]) ? (size_t)g_size[i] : g_keep;
    snprintf(path, sizeof path, "%s_f%02d.raw", out, i);
    FILE *f = fopen(path, "w"); size_t w = 0;
    if (f && g_data[i]) { w = fwrite(g_data[i], 1, keep, f); fclose(f); }
    if (m) {
      fprintf(m, "%d\t%d\t%d\t%d\t%d\t%d\t0x%x\t%u\t%llu\t%llu\t%u\t%d\t%zu\t%lld\t", i, dev, g_in, W, H, *(int *)fi, *(unsigned *)(fi + 4), *(unsigned *)(fi + 8),
              (unsigned long long)*(uint64_t *)(fi + 0x10), (unsigned long long)*(uint64_t *)(fi + 0x18), *(unsigned *)(fi + 0x20), g_size[i], w,
              (long long)g_ts[i].tv_sec * 1000000000LL + g_ts[i].tv_nsec);
      for (int k = 0; k < 0x28; k++) fprintf(m, "%02x", fi[k]);
      fputc('\n', m);
    }
  }
  if (m) fclose(m);
  return 0;
}
