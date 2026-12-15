import zipfile,sys,os
pat=[b'ais_camera',b'_xs9922b',b'fibo_carcam',b'sensor360',b'ais_server']
for root in sys.argv[1:]:
    for dp,dn,fn in os.walk(root):
        for f in fn:
            if not f.endswith('.apk'): continue
            p=os.path.join(dp,f)
            try:
                z=zipfile.ZipFile(p)
                for n in z.namelist():
                    if n.endswith(('.dex','.so','.xml','.properties')) or 'lib/' in n:
                        try: b=z.read(n)
                        except Exception: continue
                        hits=[x.decode() for x in pat if x in b]
                        if hits: print(p,n,hits)
            except Exception as e: pass
