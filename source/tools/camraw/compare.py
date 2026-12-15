#!/usr/bin/env python3
# compare.py <raw_dir> <screencap.png> <out_dir> : metrics raw AIS fields vs app screenshot
# run: python3 -I compare.py ...   (imports render.py from same dir when run with -I: path added explicitly)
import sys, os, glob
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np
from PIL import Image
from render import load, yuv, weave, app_filter, W, HFIELD

VIEW_W, VIEW_H = 1080, 786          # CameraCarView onTouch log: "..., 1080, 786"
FA = slice(16, 278); CA = slice(8, 704)      # active picture window inside a field (rows 0..14 and 280..287, cols 716..719 are non-picture)
WA = slice(32, 556)                           # same window in woven 576-line frame
SA = slice(24, 548)                           # same window in app 566-line buffer (weave rows 8..573)
SCA = (slice(34, 760), slice(12, 1056))       # same window in 1080x786 view
ROW0, ROW1 = 8, 574                 # libais_camera.so uyvy_to_nv12 @0x103a34 / surface_display_init @0x102cdc (height-10)

def lap_var(y):
    y = y.astype(np.float64)
    l = -4 * y[1:-1, 1:-1] + y[:-2, 1:-1] + y[2:, 1:-1] + y[1:-1, :-2] + y[1:-1, 2:]
    return float(l.var())
def hgrad2(y):
    y = y.astype(np.float64); return float(((y[:, 2:] - 2 * y[:, 1:-1] + y[:, :-2]) ** 2).mean())
def vgrad2(y):
    y = y.astype(np.float64); return float(((y[2:] - 2 * y[1:-1] + y[:-2]) ** 2).mean())
def rowdiff(y):
    y = y.astype(np.float64); return float(np.abs(y[1:] - y[:-1]).mean())
def comb(y):
    # comb metric: mean |y[n] - (y[n-1]+y[n+1])/2| ; weave with inter-field mismatch raises it
    y = y.astype(np.float64); return float(np.abs(y[1:-1] - 0.5 * (y[:-2] + y[2:])).mean())
def resize(a, w, h):
    return np.asarray(Image.fromarray(a.astype(np.float32), 'F').resize((w, h), Image.BILINEAR))
def spectrum_cut(y, db):
    # horizontal amplitude spectrum averaged over rows; highest freq (cycles/px) where level >= peak(non-DC)+db
    y = y.astype(np.float64); y = y - y.mean(axis=1, keepdims=True)
    win = np.hanning(y.shape[1])
    s = np.abs(np.fft.rfft(y * win, axis=1)).mean(axis=0)
    f = np.fft.rfftfreq(y.shape[1])
    ref = s[1:6].max(); lvl = 20 * np.log10(s / ref + 1e-12)
    idx = np.where(lvl >= db)[0]
    floor = float(np.median(lvl[int(len(lvl) * 0.9):]))
    hi = float((s[f >= 0.25] ** 2).sum() / (s[1:] ** 2).sum())
    return float(f[idx.max()]), floor, hi
def edge_widths(y, n=200, half=12, thr=40):
    # 10-90% rise width (px) of the n strongest horizontal edges, median
    y = y.astype(np.float64)
    g = np.abs(y[:, 2:] - y[:, :-2])
    g[:, :half + 2] = 0; g[:, -half - 2:] = 0
    flat = np.argsort(g, axis=None)[::-1]
    ws = []; used = set()
    for k in flat[:n * 30]:
        r, c = divmod(int(k), g.shape[1]); c += 1
        if (r, c // 6) in used: continue
        used.add((r, c // 6))
        p = y[r, c - half:c + half + 1]
        lo, hi = p[:3].mean(), p[-3:].mean()
        if abs(hi - lo) < thr: continue
        q = (p - lo) / (hi - lo)
        xs = np.arange(len(q))
        try:
            a = xs[q >= 0.1][0]; b = xs[q >= 0.9][0]
            # linear interpolation of crossings
            def cross(t):
                i = int(np.where(q >= t)[0][0])
                if i == 0: return 0.0
                return (i - 1) + (t - q[i - 1]) / (q[i] - q[i - 1])
            ws.append(cross(0.9) - cross(0.1))
        except Exception: pass
        if len(ws) >= n: break
    return (float(np.median(ws)), len(ws)) if ws else (float('nan'), 0)
def flat_noise(y, bs=16):
    y = y.astype(np.float64); d = y[:, 2:] - 2 * y[:, 1:-1] + y[:, :-2]
    H, Wd = d.shape; v = [d[r:r + bs, c:c + bs].std() / np.sqrt(6) for r in range(0, H - bs, bs) for c in range(0, Wd - bs, bs)]
    v = np.sort(v); return float(np.mean(v[:max(1, len(v) // 4)]))
def flat_noise_old(y, bs=16):
    # spatial noise estimate: median over blocks of robust sd of horizontal 2nd difference / sqrt(6), lowest-quartile-gradient blocks
    y = y.astype(np.float64); d = y[:, 2:] - 2 * y[:, 1:-1] + y[:, :-2]
    H, Wd = d.shape; v = []
    for r in range(0, H - bs, bs):
        for c in range(0, Wd - bs, bs):
            b = d[r:r + bs, c:c + bs]; v.append(1.4826 * np.median(np.abs(b - np.median(b))) / np.sqrt(6))
    v = np.sort(v); return float(np.median(v[:max(1, len(v) // 4)]))
def blockiness(y, p=8):
    y = y.astype(np.float64); d = np.abs(y[:, 1:] - y[:, :-1]).mean(axis=0)
    on = d[p - 1::p].mean(); off = np.delete(d, np.arange(p - 1, len(d), p)).mean()
    return float(on / off)
def pct(a, ps): return [float(x) for x in np.percentile(a, ps)]

def app_sim(top, bot):
    f = app_filter(weave(top, bot))[ROW0:ROW1]
    y, u, v = yuv(f)
    u2 = (u[0::2] + u[1::2]) / 2; v2 = (v[0::2] + v[1::2]) / 2     # NV21 chroma: mean of 2 frame lines (uyvy_to_nv12)
    return y, u2, v2

if __name__ == '__main__':
    src, shot, out = sys.argv[1], sys.argv[2], sys.argv[3]
    files = sorted(glob.glob(os.path.join(src, '*_f[0-9][0-9].raw')))
    B = [load(f) for f in files]
    F = [b[:HFIELD] for b in B]
    Y = [yuv(f)[0] for f in F]; U = [yuv(f)[1] for f in F]; V = [yuv(f)[2] for f in F]
    rows = []
    def add(metric, raw, sc, note): rows.append((metric, raw, sc, note))

    im = np.asarray(Image.open(shot).convert('RGB')).astype(np.float64)
    luma = 0.299 * im[..., 0] + 0.587 * im[..., 1] + 0.114 * im[..., 2]
    # locate view: best y offset + field order + mirror by correlation with simulated pipeline
    best = None
    sims = {}
    for i in range(0, len(F) - 1):
        for order in ('top=f%02d,bottom=f%02d' % (i, i + 1), 'top=f%02d,bottom=f%02d' % (i + 1, i)):
            a, b = (F[i], F[i + 1]) if order.startswith('top=f%02d' % i) else (F[i + 1], F[i])
            y, u2, v2 = app_sim(a, b)
            ys = resize(y, VIEW_W, VIEW_H)
            sims[order] = (y, u2, v2, ys)
    def hp(a): return a[1:-1] - 0.5 * (a[:-2] + a[2:])
    for k0 in list(sims)[:2]:                       # both field orders of the first pair
        for mirror in (0, 1):
            ys = sims[k0][3][:, ::-1] if mirror else sims[k0][3]
            for y0 in range(200, 260):
                sc = luma[y0:y0 + VIEW_H, :VIEW_W]
                c = np.corrcoef(hp(ys)[SCA].ravel(), hp(sc)[SCA].ravel())[0, 1]
                if best is None or c > best[0]: best = (c, y0, mirror)
    c0, y0, mirror = best
    scY = luma[y0:y0 + VIEW_H, :VIEW_W]
    scRGB = im[y0:y0 + VIEW_H, :VIEW_W]
    Image.fromarray(scRGB.astype(np.uint8)).save(os.path.join(out, 'screencap_view_crop.png'))
    add('view_location_in_screencap', '-', 'x=0 y=%d w=%d h=%d mirror=%d corr=%.4f' % (y0, VIEW_W, VIEW_H, mirror, c0), 'argmax vertical-highpass corr(sim, screencap luma) over y=200..259, mirror 0/1, both field orders')
    # field order displayed by app: high-pass vertical correlation
    oc = {}
    for k, (y, u2, v2, ys) in sims.items():
        ys2 = ys[:, ::-1] if mirror else ys
        oc[k] = (float(np.corrcoef(ys2[SCA].ravel(), scY[SCA].ravel())[0, 1]),
                 float(np.corrcoef(hp(ys2)[SCA].ravel(), hp(scY)[SCA].ravel())[0, 1]))
    kbest = max(oc, key=lambda k: oc[k][1])
    par = {}
    for k, v in oc.items():
        t = int(k[5:7]); par.setdefault('top=even_capture_idx' if t % 2 == 0 else 'top=odd_capture_idx', []).append(v)
    for k, v in par.items():
        add('corr(sim_%s, screencap)' % k, '-', 'luma %.4f ; vertical-highpass %.4f' % (np.mean([x[0] for x in v]), np.mean([x[1] for x in v])), 'mean over %d field pairs; screencap taken ~10 s after raw capture' % len(v))
    ysim, u2sim, v2sim, ysim_s = sims[kbest]
    if mirror: ysim_s = ysim_s[:, ::-1]

    # ---- geometry
    add('non-picture area inside populated rows', 'field rows 0..14 and 280..287 (VBI/blank content), cols 716..719 black', 'top ~30 view rows show the same non-picture lines (app crops only woven rows 0..7 and 574..575)', 'row/col means of raw field; see png/field720x288_f00.png')
    add('resolution_populated', '720x288 per AIS frame (rows 0..287 of declared 720x576; rows 288..575 = 0x00)', '%dx%d view' % (VIEW_W, VIEW_H), 'raw: UYVY 8-bit, stride 1440; all %d frames' % len(F))
    add('frame_interval_ms', '%.2f' % float(np.mean(np.diff([int(l.split('\t')[8]) for l in open(glob.glob(os.path.join(src, '*_meta.tsv'))[0]).read().strip().split('\n')[1:]])) / 1e6), '-', 'AIS frame_info.timestamp delta mean')
    add('scaling', '1.0', 'x %.4f (720->%d), y %.4f (566->%d) ; y vs single field (283 lines) %.4f' % (VIEW_W / 720, VIEW_W, VIEW_H / 566, VIEW_H, VIEW_H / 283), 'app surface buffer 720x566 (logcat "fibo 111 buf->height=566")')
    # ---- interlace
    intra = np.mean([rowdiff(y[FA, CA]) for y in Y])
    wA = np.mean([rowdiff(yuv(weave(F[i], F[i + 1]))[0][WA, CA]) for i in range(0, len(F) - 1, 2)])
    wB = np.mean([rowdiff(yuv(weave(F[i + 1], F[i]))[0][WA, CA]) for i in range(0, len(F) - 1, 2)])
    wA2 = np.mean([rowdiff(yuv(weave(F[i], F[i + 1]))[0][WA, CA]) for i in range(1, len(F) - 1, 2)])
    wB2 = np.mean([rowdiff(yuv(weave(F[i + 1], F[i]))[0][WA, CA]) for i in range(1, len(F) - 1, 2)])
    add('mean|Y[n]-Y[n+1]| adjacent lines', 'single field %.3f ; weave top=even_idx %.3f / top=odd_idx(next) %.3f ; pairs starting odd idx: top=odd %.3f / top=even(next) %.3f' % (intra, wA, wB, wA2, wB2), 'screencap %.3f (at 786 rows) ; screencap resized to 566 rows %.3f' % (rowdiff(scY[SCA]), rowdiff(resize(scY, 720, 566)[SA, CA])), 'lower weave value = spatially correct field order')
    cA = np.mean([comb(yuv(weave(F[i], F[i + 1]))[0][WA, CA]) for i in range(0, len(F) - 1, 2)])
    cB = np.mean([comb(yuv(weave(F[i + 1], F[i]))[0][WA, CA]) for i in range(0, len(F) - 1, 2)])
    cf = np.mean([comb(y[FA, CA]) for y in Y])
    cs = comb(ysim[SA, CA])
    add('comb metric mean|Y[n]-(Y[n-1]+Y[n+1])/2|', 'single field %.3f ; weave top=even_idx %.3f ; weave top=odd_idx %.3f ; app filter sim (%s) %.3f' % (cf, cA, cB, kbest, cs), 'screencap resized 720x566: %.3f' % comb(resize(scY, 720, 566)[SA, CA]), 'app filter = libais_core.so copy_data2 @0x10fa60')
    same = np.mean([np.abs(Y[i][FA, CA] - Y[i + 2][FA, CA]).mean() for i in range(len(Y) - 2)])
    adj = np.mean([np.abs(Y[i][FA, CA] - Y[i + 1][FA, CA]).mean() for i in range(len(Y) - 1)])
    add('mean|Y| field-to-field difference', 'same parity (i,i+2) %.3f ; adjacent (i,i+1) %.3f' % (same, adj), '-', 'adjacent > same parity => consecutive AIS frames are alternating interlace fields (spatial half-line offset)')
    # ---- sharpness
    yf = Y[0][FA, CA]
    yw = yuv(weave(F[0], F[1]) if kbest.startswith('top=f00') else weave(F[1], F[0]))[0][WA, CA]
    ysim_full, ysim_s_full, scY_full = ysim, ysim_s, scY
    sc566 = resize(scY, 720, 566)[SA, CA]; ysim = ysim[SA, CA]; ysim_s = ysim_s[SCA]; scY = scY[SCA]; scRGB = scRGB[SCA]
    add('variance of Laplacian (Y, 3x3)', 'field: %.2f ; weave: %.2f ; app-filter sim: %.2f ; app-filter sim resized to view: %.2f' % (lap_var(yf), lap_var(yw), lap_var(ysim), lap_var(ysim_s)), 'screencap view: %.2f ; screencap resized to 720x566 grid: %.2f' % (lap_var(scY), lap_var(sc566)), 'active window only; screencap luma = 0.299R+0.587G+0.114B; level scale differs (see levels)')
    add('horizontal 2nd-difference energy (Y)', 'field: %.2f ; app-filter sim 720x566: %.2f ; sim resized 1080: %.2f' % (hgrad2(yf), hgrad2(ysim), hgrad2(ysim_s)), 'screencap 1080x786: %.2f ; resized 720x566: %.2f' % (hgrad2(scY), hgrad2(sc566)), '-')
    add('vertical 2nd-difference energy (Y)', 'field: %.2f ; weave 566: %.2f ; app-filter sim 566: %.2f ; sim resized 786: %.2f' % (vgrad2(yf), vgrad2(yw), vgrad2(ysim), vgrad2(ysim_s)), 'screencap 786: %.2f ; resized 566: %.2f' % (vgrad2(scY), vgrad2(sc566)), '-')
    ew, n1 = edge_widths(yf); es, n2 = edge_widths(scY, half=18)
    add('median 10-90% horizontal edge width, strongest Y edges', '%.2f px of 720 (n=%d)' % (ew, n1), '%.2f px of 1080 = %.2f px of 720 (n=%d)' % (es, es / 1.5, n2), 'edges with |step|>=40 codes')
    fc, fl, hi = spectrum_cut(yf, -40); fc2, fl2, hi2 = spectrum_cut(scY, -40)
    add('horizontal Y spectrum: highest f at >= -40 dB re low-freq peak', '%.3f cycles/px of 720 ; hf floor %.1f dB ; energy fraction f>=0.25: %.5f' % (fc, fl, hi), '%.3f cycles/px of 1080 = %.3f cycles/px of 720 ; hf floor %.1f dB' % (fc2, fc2 * 1.5, fl2), 'row-averaged |FFT|, Hann window')
    # ---- chroma
    uf = U[0][FA, 4:352]; vf = V[0][FA, 4:352]
    ewu, nu = edge_widths(uf, half=10, thr=20); ewv, nv = edge_widths(vf, half=10, thr=20)
    fcu, flu, hiu = spectrum_cut(uf, -40); fcv, flv, hiv = spectrum_cut(vf, -40)
    cb = -0.168736 * scRGB[..., 0] - 0.331264 * scRGB[..., 1] + 0.5 * scRGB[..., 2]; cr = 0.5 * scRGB[..., 0] - 0.418688 * scRGB[..., 1] - 0.081312 * scRGB[..., 2]
    ecb, ncb = edge_widths(cb + 128, half=30, thr=20); ecr, ncr = edge_widths(cr + 128, half=30, thr=20)
    add('chroma sample grid', '360x288 per field (4:2:2 UYVY)', '360x283 per displayed frame (NV21 4:2:0: mean of 2 adjacent woven lines = 2 fields)', 'libais_camera.so uyvy_to_nv12 @0x103a34')
    add('median 10-90% horizontal chroma edge width', 'U %.2f / V %.2f chroma samples of 360 (n=%d/%d) = %.2f / %.2f px of 720' % (ewu, ewv, nu, nv, ewu * 2, ewv * 2), 'Cb %.2f / Cr %.2f px of 1080 (n=%d/%d) = %.2f / %.2f px of 720' % (ecb, ecr, ncb, ncr, ecb / 1.5, ecr / 1.5), 'edges with |step|>=20 codes')
    add('horizontal chroma spectrum: highest f at >= -40 dB', 'U %.3f / V %.3f cycles per chroma sample (360/line)' % (fcu, fcv), '-', '-')
    # ---- noise
    reg = (slice(60, 140), slice(200, 520))   # road/snow area of field
    tn = np.mean([(Y[i][reg] - Y[i + 2][reg]).std() / np.sqrt(2) for i in range(len(Y) - 2)])
    tnu = np.mean([(U[i][reg[0], slice(100, 260)] - U[i + 2][reg[0], slice(100, 260)]).std() / np.sqrt(2) for i in range(len(Y) - 2)])
    tnv = np.mean([(V[i][reg[0], slice(100, 260)] - V[i + 2][reg[0], slice(100, 260)]).std() / np.sqrt(2) for i in range(len(Y) - 2)])
    add('temporal noise sd, same-parity fields (i,i+2)/sqrt2, region rows 60..139 cols 200..519', 'Y %.2f ; U %.2f ; V %.2f codes' % (tn, tnu, tnv), 'not measured (single matched screencap)', 'includes any scene motion')
    add('spatial noise estimate (robust sd of horizontal 2nd diff /sqrt6, flattest quartile of 16x16 blocks)', 'field Y %.2f ; app-filter sim Y %.2f' % (flat_noise(yf), flat_noise(ysim)), 'screencap luma %.2f' % flat_noise(scY), '-')
    add('8-px blockiness ratio (col-boundary |dY| / other)', 'field %.3f' % blockiness(yf), 'screencap %.3f' % blockiness(scY), '1.0 = no 8-px block structure')
    # ---- levels
    act = np.concatenate([y[FA, CA].ravel() for y in Y])
    p = pct(act, [0, 0.1, 1, 50, 99, 99.9, 100])
    add('Y levels min/p0.1/p1/p50/p99/p99.9/max', '/'.join('%.0f' % x for x in p), '/'.join('%.0f' % x for x in pct(scY, [0, 0.1, 1, 50, 99, 99.9, 100])), 'raw: field rows 16..277 cols 8..703, all fields; screencap: same window')
    add('fraction Y>=235 / Y>=250 / Y<=16', '%.4f / %.4f / %.4f' % ((act >= 235).mean(), (act >= 250).mean(), (act <= 16).mean()), 'luma>=250: %.4f ; any channel==255: %.4f ; luma<=16: %.4f' % ((scY >= 250).mean(), (scRGB.max(axis=2) >= 255).mean(), (scY <= 16).mean()), '-')
    hist = np.bincount(act.astype(np.int64), minlength=256)
    add('raw Y histogram top codes (code:count)', ' '.join('%d:%d' % (c, hist[c]) for c in range(228, 256) if hist[c]), '-', 'all fields')
    uu = np.concatenate([u[FA, 4:352].ravel() for u in U]); vv = np.concatenate([v[FA, 4:352].ravel() for v in V])
    add('U / V min..max (mean)', 'U %d..%d (%.1f) ; V %d..%d (%.1f)' % (uu.min(), uu.max(), uu.mean(), vv.min(), vv.max(), vv.mean()), '-', '-')
    xs_ = ysim_s[::2, ::2].ravel(); A = np.vstack([xs_, np.ones(xs_.size)]).T
    m = (xs_ < 225)
    a, b = np.linalg.lstsq(A[m], scY[::2, ::2].ravel()[m], rcond=None)[0]
    add('linear fit screencap_luma = a*Y_raw + b (Y_raw<225)', '-', 'a=%.4f b=%.2f' % (a, b), 'limited->full expansion would be a=1.164 b=-18.6; identity a=1 b=0')
    with open(os.path.join(out, 'comparison.tsv'), 'w') as f:
        f.write('metric\traw\tscreencap\tnote\n')
        for r in rows: f.write('\t'.join(str(x) for x in r) + '\n')
    for r in rows: print(' | '.join(str(x) for x in r))
    # side-by-side crops
    def tile(a): return np.clip(a, 0, 255).astype(np.uint8)
    x0, yv = 560, 200
    c_sc = tile(scY_full[yv:yv + 300, x0:x0 + 450]); c_sim = tile(ysim_s_full[yv:yv + 300, x0:x0 + 450] * a + b)
    c_f = tile(resize(Y[0][ROW0 // 2:ROW1 // 2], VIEW_W, VIEW_H)[yv:yv + 300, x0:x0 + 450] * a + b)
    Image.fromarray(np.hstack([c_f, c_sim, c_sc])).save(os.path.join(out, 'crop_field_vs_appsim_vs_screencap_Y.png'))
