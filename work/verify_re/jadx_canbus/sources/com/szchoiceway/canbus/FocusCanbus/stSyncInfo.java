package com.szchoiceway.canbus.FocusCanbus;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stSyncInfo {
    public static final String TAG = "stSyncInfo";
    public int bAudioState;
    public boolean bAutoBTCalling;
    public boolean bBTCalling;
    public boolean bBTConneted;
    public boolean bDeviceInPlaying;
    public boolean bInCallTime;
    public boolean bIsInitiativeCheckIn;
    public int bSYNCState;
    public boolean bShowNumPane;
    public boolean bShowShortMessage;
    public boolean bSyncAutoVoiceWorking;
    public boolean bSyncMediaCanUse;
    public boolean bSyncModuleExist;
    public boolean bSyncVoiceWorking;
    public int byLanIdx;
    public int byMediaAudioMode;
    public int byPhoneBatteryLevel;
    public int byPhoneSignalLevel;
    public int bySyncCurWorkMode;
    public String wcSyncSrtUpStr = "";
    public String wcSyncSrtDownStr = "";
    public String wcSyncSrtShortStr = "";

    public stSyncInfo() {
        Log.i(TAG, "***stSyncInfo***");
    }
}
