package com.szchoiceway.model;

import android.util.Log;
import com.szchoiceway.canbus.CarAirState;

/* JADX INFO: loaded from: classes.dex */
public class AirUIRefreshModel {
    private static final String TAG = "AirUIRefreshModel";
    public static boolean bFirstRecAir = true;
    private static AirUIRefreshModel mInstance = new AirUIRefreshModel();
    private int mCustomerType = 0;
    public boolean bAirOnOld = false;
    public boolean bRearOnOld = false;
    public boolean bAcMaxOld = false;
    public boolean bFunDirectHeadOld = false;
    public boolean bFunDirectLevelOld = false;
    public boolean bFunDirectFootOld = false;

    private AirUIRefreshModel() {
    }

    public static AirUIRefreshModel getInstance() {
        return mInstance;
    }

    public boolean onCarAirChangeShowSiyi(CarAirState mCarSirState, int iCustomerType, int iCarType, int mAirSupplierID, int mWith, int mHeight) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Log.i(TAG, "onCarAirChangeShowSiyi iCustomerType: " + iCustomerType);
        this.mCustomerType = iCustomerType;
        boolean z5 = false;
        if (iCustomerType != 53) {
            return false;
        }
        if (iCarType != 161 && iCarType != 162 && iCarType != 45 && iCarType != 46 && iCarType != 282 && iCarType != 220 && iCarType != 277) {
            return false;
        }
        if ((mWith == 768 && mHeight == 1024) || (iCarType == 277 && mWith == 1200 && mHeight == 1920)) {
            if (bFirstRecAir) {
                bFirstRecAir = false;
            }
            if (this.bAirOnOld != mCarSirState.bAirOn) {
                this.bAirOnOld = mCarSirState.bAirOn;
                z = true;
            } else {
                z = false;
            }
            if (this.bRearOnOld != mCarSirState.bRearOn) {
                this.bRearOnOld = mCarSirState.bRearOn;
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.bAcMaxOld != mCarSirState.bAcMax) {
                this.bAcMaxOld = mCarSirState.bAcMax;
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.bFunDirectHeadOld != mCarSirState.bFunDirectHead) {
                this.bFunDirectHeadOld = mCarSirState.bFunDirectHead;
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.bFunDirectLevelOld != mCarSirState.bFunDirectLevel) {
                this.bFunDirectLevelOld = mCarSirState.bFunDirectLevel;
                z4 = true;
            }
            if (this.bFunDirectFootOld != mCarSirState.bFunDirectFoot) {
                this.bFunDirectFootOld = mCarSirState.bFunDirectFoot;
                z4 = true;
            }
            if (iCarType != 220 && iCarType != 277) {
                if (iCarType == 45 || iCarType == 46) {
                    if (mAirSupplierID != 26) {
                        z = false;
                        z4 = false;
                    }
                    z3 = false;
                } else {
                    z = false;
                }
            }
            z5 = z || z2 || z3 || z4;
            Log.i(TAG, "onCarAirChangeShowSiyi ret: " + z5);
        }
        return z5;
    }
}
