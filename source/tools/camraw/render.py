#!/usr/bin/env python3
# render.py <raw_dir> <out_dir> : UYVY field buffers (stride 1440) -> PNG renders
# run: python3 -I render.py ...
import sys, os, glob
import numpy as np
from PIL import Image
W, STRIDE, HDECL, HFIELD = 720, 1440, 576, 288

def load(path, rows=HDECL):
    d = np.fromfile(path, dtype=np.uint8, count=STRIDE * rows).reshape(rows, STRIDE)
    return d

def yuv(d):
    u = d[:, 0::4].astype(np.float32); y = d[:, 1::2].astype(np.float32); v = d[:, 2::4].astype(np.float32)
    return y, u, v

def rgb(d, full=False):
    y, u, v = yuv(d)
    u = np.repeat(u, 2, axis=1) - 128; v = np.repeat(v, 2, axis=1) - 128
    if full: yy = y; k = 1.0
    else: yy = (y - 16) * 255 / 219; k = 255 / 224
    r = yy + 1.402 * v * k; g = yy - (0.344136 * u + 0.714136 * v) * k; b = yy + 1.772 * u * k
    return np.clip(np.stack([r, g, b], -1) + 0.5, 0, 255).astype(np.uint8)

def weave(top, bot):
    o = np.empty((HDECL, STRIDE), np.uint8); o[0::2] = top[:HFIELD]; o[1::2] = bot[:HFIELD]; return o

def app_filter(wv):
    # libais_core.so copy_data2 @0x10fa60: even lines copied; odd line n = clip((2*c[n] - c[n-2] - c[n+2] + 4*(c[n-1]+c[n+1]) + 4) >> 3)
    # (first odd line uses line 0 as c[n-2]; last odd line handled by tail loop with same taps on available lines)
    s = wv.astype(np.int32); o = wv.copy()
    for n in range(1, HDECL - 1, 2):
        pm = s[n - 2] if n >= 3 else s[0]
        pp = s[n + 2] if n + 2 < HDECL else s[n]
        o[n] = np.clip((2 * s[n] - pm - pp + 4 * (s[n - 1] + s[n + 1]) + 4) >> 3, 0, 255)
    return o

if __name__ == '__main__':
    src, out = sys.argv[1], sys.argv[2]
    os.makedirs(out, exist_ok=True)
    files = sorted(glob.glob(os.path.join(src, '*_f[0-9][0-9].raw')))
    bufs = [load(f) for f in files]
    for i, b in enumerate(bufs):
        Image.fromarray(rgb(b)).save(os.path.join(out, 'buffer720x576_f%02d.png' % i))       # declared geometry, as delivered
        Image.fromarray(rgb(b[:HFIELD])).save(os.path.join(out, 'field720x288_f%02d.png' % i))  # populated rows only
        Image.fromarray(np.clip(yuv(b[:HFIELD])[0], 0, 255).astype(np.uint8)).save(os.path.join(out, 'fieldY_f%02d.png' % i))
    for i in range(len(bufs) - 1):
        a, b = bufs[i], bufs[i + 1]
        Image.fromarray(rgb(weave(a, b))).save(os.path.join(out, 'weave_f%02d_top_f%02d_bottom.png' % (i, i + 1)))
        Image.fromarray(rgb(weave(b, a))).save(os.path.join(out, 'weave_f%02d_top_f%02d_bottom.png' % (i + 1, i)))
        Image.fromarray(rgb(app_filter(weave(a, b)))).save(os.path.join(out, 'appfilter_f%02d_top_f%02d_bottom.png' % (i, i + 1)))
        Image.fromarray(rgb(app_filter(weave(b, a)))).save(os.path.join(out, 'appfilter_f%02d_top_f%02d_bottom.png' % (i + 1, i)))
