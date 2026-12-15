import sys,struct
IN='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
secs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
a=int(sys.argv[1],16); n=int(sys.argv[2]) if len(sys.argv)>2 else 16
f=open(IN,'rb')
for va,off,sz in secs:
    if va<=a<va+sz:
        f.seek(off+a-va); d=f.read(n); print(d.hex(' ')); 
        if n%4==0: print([struct.unpack('<i',d[i:i+4])[0] for i in range(0,n,4)])
        break
else: print('not in file (bss?)')
