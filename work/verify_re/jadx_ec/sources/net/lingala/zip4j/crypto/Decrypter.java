package net.lingala.zip4j.crypto;

import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes.dex */
public interface Decrypter {
    int decryptData(byte[] bArr, int i, int i2) throws ZipException;
}
