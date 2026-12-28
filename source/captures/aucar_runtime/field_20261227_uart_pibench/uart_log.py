# Raw UART logger: 115200 8N1, no flow control. Writes the raw bytes to <raw>
# and a timestamped text copy (one line per received line or 0.5 s gap) to <txt>.
# Usage: uart_log.py <tty> <baud> <raw> <txt>
import os, sys, termios, time, select

tty, baud, rawp, txtp = sys.argv[1], int(sys.argv[2]), sys.argv[3], sys.argv[4]
B = {9600: termios.B9600, 115200: termios.B115200, 921600: termios.B921600}[baud]
fd = os.open(tty, os.O_RDONLY | os.O_NOCTTY | os.O_NONBLOCK)
a = termios.tcgetattr(fd)
a[0] = 0; a[1] = 0
a[2] = termios.CS8 | termios.CREAD | termios.CLOCAL
a[3] = 0; a[4] = B; a[5] = B
a[6][termios.VMIN] = 0; a[6][termios.VTIME] = 0
termios.tcsetattr(fd, termios.TCSANOW, a)
termios.tcflush(fd, termios.TCIFLUSH)
raw = open(rawp, 'ab', buffering=0)
txt = open(txtp, 'a', buffering=1)
t0 = time.time(); buf = b''; last = time.time(); total = 0
txt.write(f'# start {time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())} {tty} {baud} 8N1\n')


def flush():
    global buf
    if buf:
        txt.write(f'{time.time() - t0:10.3f} {buf.decode("utf-8", "backslashreplace").rstrip()}\n')
        buf = b''


while True:
    r, _, _ = select.select([fd], [], [], 0.5)
    if r:
        d = os.read(fd, 4096)
        if d:
            if total == 0:
                txt.write(f'# first bytes at {time.time() - t0:.3f}s\n')
            total += len(d); raw.write(d); buf += d; last = time.time()
            while b'\n' in buf:
                line, buf = buf.split(b'\n', 1)
                txt.write(f'{time.time() - t0:10.3f} {line.decode("utf-8", "backslashreplace").rstrip()}\n')
    elif time.time() - last > 0.5:
        flush()
