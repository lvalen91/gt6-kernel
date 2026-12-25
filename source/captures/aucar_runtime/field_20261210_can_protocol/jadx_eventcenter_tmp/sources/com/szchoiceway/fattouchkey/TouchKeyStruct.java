package com.szchoiceway.fattouchkey;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class TouchKeyStruct {
    public static final String TAG = "TouchKeyStruct";
    public int iKeyPosType = 0;
    public Rect KeyRt = new Rect(0, 0, 0, 0);
    public int iLearnStatus = 0;

    public TouchKeyStruct() {
        Log.i(TAG, "***TouchKeyStruct***");
    }
}
