package com.szchoiceway;

import android.hardware.SerialPort;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ZXWSerialPort extends SerialPort {
    public void open(String str, int i) {
        try {
            super.open(str, i);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
