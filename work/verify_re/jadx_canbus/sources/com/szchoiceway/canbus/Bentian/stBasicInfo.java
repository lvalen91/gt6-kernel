package com.szchoiceway.canbus.Bentian;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public int m_byCanDeviceStatus;
    public int m_byCanDeviceStyte;
    public int m_bySiYuFolder;
    public int m_bySiYuMin;
    public int m_bySiYuPlayPercent;
    public int m_bySiYuSec;
    public int m_iSiYuCurTrack;
    public int m_iSiYuTotTrack;
    public boolean bDoorFLeftOn = false;
    public boolean bDoorFRightOn = false;
    public boolean bDoorRLeftOn = false;
    public boolean bDoorRRightOn = false;
    public boolean bBCMCoverOn = false;
    public boolean bFrontCoverOn = false;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
