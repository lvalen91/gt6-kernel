# Send one shell command on a tty (ACM or UART) and print the reply.
# Usage: acm_cmd.py <tty> <timeout_s> <command>
import os, sys, termios, time, select
tty, tmo, cmd = sys.argv[1], float(sys.argv[2]), sys.argv[3]
fd = os.open(tty, os.O_RDWR | os.O_NOCTTY | os.O_NONBLOCK)
a = termios.tcgetattr(fd)
a[0] = 0; a[1] = 0; a[2] = termios.CS8 | termios.CREAD | termios.CLOCAL; a[3] = 0
a[4] = a[5] = termios.B115200; a[6][termios.VMIN] = 0; a[6][termios.VTIME] = 0
termios.tcsetattr(fd, termios.TCSANOW, a)
time.sleep(0.2)
while select.select([fd], [], [], 0.2)[0]:
    os.read(fd, 65536)
mark = 'END_%d' % int(time.time() * 1000)
os.write(fd, (cmd + '; echo ' + mark + '\n').encode())
out = b''; t0 = time.time()
while time.time() - t0 < tmo:
    if select.select([fd], [], [], 0.3)[0]:
        out += os.read(fd, 65536)
        # The shell echoes the command line, which also holds the marker.
        # Stop only at a line that is the marker alone (the echo output).
        norm = out.replace(b'\r', b'')
        if ('\n' + mark + '\n').encode() in norm:
            break
txt = out.decode('utf-8', 'backslashreplace').replace('\r', '')
lines = txt.split('\n')
# drop the echoed command line
print('\n'.join(l for l in lines if mark not in l and '[6n' not in l))
