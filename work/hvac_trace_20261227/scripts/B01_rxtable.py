import struct,sys
d=open(sys.argv[1],'rb').read(); B=0x08001000
# find words equal to handler|1 for known HVAC IDs, then print the table around them
for i in range(0,len(d)-8,2):
    a,b=struct.unpack_from('<II',d,i)
    if a==0x30E and (b&0xFFF00001)==0x08000001:
        print('pair at 0x%08x: id 0x%x handler 0x%08x'%(B+i,a,b))
        # dump table: step 8
        j=i
        while j>=8 and struct.unpack_from('<I',d,j-8)[0]<0x800 and (struct.unpack_from('<I',d,j-4)[0]&0xFFF00000)==0x08000000: j-=8
        k=j
        while True:
            x,y=struct.unpack_from('<II',d,k)
            if x>=0x800 or (y&0xFFF00000)!=0x08000000: break
            print('  0x%08x id 0x%03x -> 0x%08x'%(B+k,x,y)); k+=8
