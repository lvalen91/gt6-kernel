package com.szchoiceway.atmosphere.util;

import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class AtmosphereUtil {
    private static AtmosphereUtil atmosphereUtil;
    private int color;

    private AtmosphereUtil() {
    }

    public static synchronized AtmosphereUtil getInstance() {
        if (atmosphereUtil == null) {
            atmosphereUtil = new AtmosphereUtil();
        }
        return atmosphereUtil;
    }

    public void setAtmosphereColor(int color) {
        this.color = color;
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = 15;
        bArr[3] = (byte) color;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }

    public void setBrightness(int brightness) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = 14;
        bArr[3] = (byte) brightness;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }

    private void SendCmdLstToCanbus(CanApp mApp, byte[] czData) {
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
        Log.i(FragmentCanBase.TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        if (mApp != null) {
            try {
                if (mApp.getEvtService() != null) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }
}
