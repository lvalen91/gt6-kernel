package com.szchoiceway.canbus.BENZ;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CarAirStruct {
    public static final String TAG = "CarAirStruct";
    public boolean bAirOn = false;
    public boolean bAcOn = false;
    public boolean bOutCircleOn = false;
    public boolean bBigAutoOn = false;
    public boolean bSmallAutoOn = false;
    public boolean bDualOn = false;
    public boolean bMaxFrontOn = false;
    public boolean bFrontHotOn = false;
    public boolean bRearOn = false;
    public boolean bFunDirectHead = false;
    public boolean bFunDirectLevel = false;
    public boolean bFunDirectFoot = false;
    public boolean bRequestShowAirInfo = false;
    public boolean bAcMax = false;
    public int byFunStrength = 0;
    public int m_byLeftTemp = 0;
    public int m_byRighTemp = 0;
    public boolean bAirRest = false;
    public int byLeftHotLevel = 0;
    public int byRightHotLevel = 0;
    public int byLeftColdLevel = 0;
    public int byRightColdLevel = 0;
    public int m_byTempUnit = 0;
    public int m_iWheelTrackData = 0;
    public byte[] mAirData = new byte[12];
    public byte[] m_stBackRadarInfo = new byte[4];
    public byte[] m_stHeadRadarInfo = new byte[4];
    public byte[] m_stBackRadarInfoOld = null;
    public byte[] m_stHeadRadarInfoOld = null;

    public CarAirStruct() {
        Log.i("CarAirStruct", "***CarAirStruct***");
    }
}
