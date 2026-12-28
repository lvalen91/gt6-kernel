# Keep-alive on SocketCAN: send 0x122#4402000000000000 every 100 ms, log all RX
# frames (VIN data masked), write stats every 60 s. Port of
# source/hardware/aucar_bench/can_wake/keepalive.py for a Linux host.
# Usage: keepalive_socketcan.py <channel> <seconds> <log> [full_rx_seconds]
# seconds <= 0 runs without end. RX frames are logged for full_rx_seconds
# (default: all), then only the 60 s stats.
import sys, time
import can

ch, dur, logp = sys.argv[1], float(sys.argv[2]), sys.argv[3]
full_rx = float(sys.argv[4]) if len(sys.argv) > 4 else float('inf')
if dur <= 0:
    dur = float('inf')
MSG = can.Message(arbitration_id=0x122, data=bytes.fromhex('4402000000000000'), is_extended_id=False)
log = open(logp, 'a', buffering=1)


def wlog(s):
    log.write(s + '\n')


def mask(key, d, vinmask):
    if key == 0x3E0:
        return b'\xAA' * len(d)
    if len(d) >= 5 and (d[1:4] in (b'\x62\xf1\x90', b'\x62\xf1\xa0') or d[2:5] in (b'\x62\xf1\x90', b'\x62\xf1\xa0')):
        vinmask.add(key)
        return d[:5] + b'\xAA' * (len(d) - 5)
    if key in vinmask and d and (d[0] >> 4) == 2:
        return d[:1] + b'\xAA' * (len(d) - 1)
    return d


wlog(f'# start {time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())} channel {ch} '
     f'TX 0x122#4402000000000000 every 100 ms for {dur} s')
bus = can.Bus(interface='socketcan', channel=ch, receive_own_messages=False)
t0 = time.time(); nxt = t0; nstat = t0 + 60
tx = txerr = rx = 0; ids = {}; vinmask = set(); last_rx = None
while time.time() - t0 < dur:
    now = time.time()
    if now >= nxt:
        try:
            bus.send(MSG, timeout=0.01); tx += 1
        except can.CanError as e:
            txerr += 1
            if txerr < 20 or txerr % 100 == 0:
                wlog(f'# txerr {now - t0:.1f} {e!r}')
        nxt += 0.1
        if nxt < now:
            nxt = now + 0.1
    m = bus.recv(0.005)
    while m:
        if m.arbitration_id != 0x122 or m.is_error_frame:
            d = mask(m.arbitration_id, bytes(m.data), vinmask)
            rx += 1; ids[m.arbitration_id] = ids.get(m.arbitration_id, 0) + 1
            if last_rx is None:
                wlog(f'# first RX at {time.time() - t0:.1f}s')
            last_rx = time.time()
            idh = f'{m.arbitration_id:08X}' if m.is_extended_id else f'{m.arbitration_id:03X}'
            if time.time() - t0 < full_rx:
                wlog(f"{time.time() - t0:10.4f} {'E' if m.is_error_frame else '-'} {idh}#{d.hex()}")
        m = bus.recv(0.0)
    if now >= nstat:
        nstat = now + 60
        wlog(f'# stat {now - t0:.0f}s tx {tx} txerr {txerr} rx {rx} ids {len(ids)}')
bus.shutdown()
wlog(f'# end tx {tx} txerr {txerr} rx {rx} ids ' +
     ' '.join(f'{i:03X}:{n}' for i, n in sorted(ids.items())))
