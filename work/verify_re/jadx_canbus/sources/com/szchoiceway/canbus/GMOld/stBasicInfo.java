package com.szchoiceway.canbus.GMOld;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public boolean bDoorFLeftOn = false;
    public boolean bDoorFRightOn = false;
    public boolean bDoorRLeftOn = false;
    public boolean bDoorRRightOn = false;
    public boolean bBCMCoverOn = false;
    public boolean bFrontCoverOn = false;
    public byte byDriverBeltStatus = 0;
    public byte byCopilotBeltStatus = 0;
    public byte byTrunLightStatus = 0;
    public int m_bTPMSShowStyle = 0;
    public int m_bHaveTPMS = 0;
    public int m_bSpareHaveTPMS = 0;
    public int m_byTPMSUnit = 255;
    public int m_byFLTmpsData = 255;
    public int m_byFRTmpsData = 255;
    public int m_byRLTmpsData = 255;
    public int m_byRRTmpsData = 255;
    public int m_bySpareTmpsData = 255;
    public int m_byFLTmpsStatus = 0;
    public int m_byFRTmpsStatus = 0;
    public int m_byRLTmpsStatus = 0;
    public int m_byRRTmpsStatus = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
