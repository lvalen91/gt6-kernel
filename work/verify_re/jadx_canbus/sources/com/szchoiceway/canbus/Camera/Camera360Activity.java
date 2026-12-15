package com.szchoiceway.canbus.Camera;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class Camera360Activity extends AppCompatActivity {
    private static String TAG = "Camera360Activity";
    private boolean mInitVar = false;
    private CanApp mApp = null;
    private SysProviderOpt mProvider = null;
    private int mCarType = 0;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCarType = this.mApp.getCanCarType();
        this.mLogoType = this.mApp.getLogoType();
        this.mCustomerType = this.mApp.getmCustomerType();
        this.mAirSupplierID = this.mApp.getAirSupplierID();
        this.mInitVar = true;
        processBtn360Cam();
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Camera.Camera360Activity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(Camera360Activity.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.i(TAG, "onDestroy");
        super.onDestroy();
    }

    public void processBtn360Cam() {
        Log.i(TAG, "processBtn360Cam mCarType = " + this.mCarType);
        int i = this.mLogoType;
        if (i == 32 || i == 31 || i == 40) {
            Log.i(TAG, "onClick: btn360Cam");
            if (this.mAirSupplierID == 23) {
                SendCmdLstToCanbus(new byte[]{-58, 2, 2, 1});
                return;
            }
            try {
                byte[] bArr = {48, -1, 85, -101, 1, 10, -90};
                CanApp canApp = this.mApp;
                if (canApp == null || canApp.getEvtService() == null) {
                    return;
                }
                this.mApp.getEvtService().sendCanbusData(bArr);
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        int i2 = this.mCarType;
        if ((i2 == 276 || i2 == 41 || i2 == 265 || i2 == 271) && this.mAirSupplierID == 18) {
            SendCmdLstToCanbus(new byte[]{-28, 2, 36, 0});
        }
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
