import hashlib, sys
from cryptography import x509
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import padding
p, certp = sys.argv[1], sys.argv[2]
d = open(p, 'rb').read()
h = d[0x1000:0x1000 + 0x1a38]
sig = h[0x138:0x238]
pub = x509.load_der_x509_certificate(open(certp, 'rb').read()).public_key()
cands = {
    'hdr+meta+hashes': h[0:0x138],
    'meta+hashes': h[0x30:0x138],
    'hashes': h[0xa8:0x138],
    'hdr+hashes': h[0:0x30] + h[0xa8:0x138],
}
for name, data in cands.items():
    for hname, halg in (('sha384', hashes.SHA384()), ('sha256', hashes.SHA256())):
        for salt in (padding.PSS.DIGEST_LENGTH, padding.PSS.MAX_LENGTH, 32, 48):
            try:
                pub.verify(sig, data, padding.PSS(mgf=padding.MGF1(halg), salt_length=salt), halg)
                print('PSS OK', name, hname, salt)
            except Exception:
                pass
        try:
            pub.verify(sig, data, padding.PKCS1v15(), halg)
            print('PKCS1 OK', name, hname)
        except Exception:
            pass
print('done')
