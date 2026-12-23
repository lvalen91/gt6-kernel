#!/usr/bin/env python3
"""Compare a Sahara PK_HASH with SHA-256/384 of several encodings of each given DER certificate.

Usage: pkhash_check.py <pk_hash_hex> <cert.der>...
"""
import hashlib
import sys

from cryptography import x509
from cryptography.hazmat.primitives import serialization

target = sys.argv[1].lower()
for path in sys.argv[2:]:
    der = open(path, 'rb').read()
    c = x509.load_der_x509_certificate(der)
    pub = c.public_key()
    forms = {
        'der': der,
        'tbs': c.tbs_certificate_bytes,
        'spki': pub.public_bytes(serialization.Encoding.DER, serialization.PublicFormat.SubjectPublicKeyInfo),
        'pkcs1': pub.public_bytes(serialization.Encoding.DER, serialization.PublicFormat.PKCS1),
        'modulus': pub.public_numbers().n.to_bytes((pub.key_size + 7) // 8, 'big'),
    }
    for form, b in forms.items():
        for alg in ('sha256', 'sha384'):
            v = hashlib.new(alg, b).hexdigest()
            print('%s\t%s\t%s\t%s\t%s' % (path.split('/')[-1], form, alg, v, 'MATCH' if v == target else 'no'))
