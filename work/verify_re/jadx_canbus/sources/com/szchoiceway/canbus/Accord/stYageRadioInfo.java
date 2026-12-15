package com.szchoiceway.canbus.Accord;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stYageRadioInfo {
    public static final String TAG = "stYageRadioInfo";
    public byte byStationValid = 0;
    public int byBand = 0;
    public int iFrequency = 0;
    public boolean bStereo = false;
    public boolean bScanOrRefresh = false;
    public boolean bScan = false;
    public boolean bRefresh = false;
    public int iPresetStation = 0;
    public int iCurrentStation = 0;
    public int iTotalStation = 0;

    public static class FrequencyListHolder {
        public String mFrequency;
        public String miCurrentNum;
    }

    public static class PresetStationListHolder {
        public String mPresetFrequency;
        public String mPresetNum;
    }

    public stYageRadioInfo() {
        Log.i(TAG, "***stYageRadioInfo***");
    }
}
