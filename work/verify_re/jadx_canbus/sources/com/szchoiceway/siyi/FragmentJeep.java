package com.szchoiceway.siyi;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Jeep.SPJeepCan;
import com.szchoiceway.canbus.Jeep.stBasicInfo;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentJeep extends FragmentCanBase {
    public static final String FRAGMENT_TAG_AUDIO = "audio";
    public static final String FRAGMENT_TAG_AUX_SWITCHES = "aux_switches";
    public static final String FRAGMENT_TAG_BRAKE = "brake";
    public static final String FRAGMENT_TAG_COMPASS = "compass";
    public static final String FRAGMENT_TAG_DOOR_LOCK = "door";
    public static final String FRAGMENT_TAG_ENGINE_Off = "engine_off";
    public static final String FRAGMENT_TAG_ESAVING = "esaving";
    public static final String FRAGMENT_TAG_LANGUAGE = "language";
    public static final String FRAGMENT_TAG_LIGHTS = "lights";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String FRAGMENT_TAG_MIRROR_WIPER = "mirror_wiper";
    public static final String FRAGMENT_TAG_OTHER = "other";
    public static final String FRAGMENT_TAG_RAW_THEME = "raw_theme";
    public static final String FRAGMENT_TAG_SAFETY_DRVING = "safety_driving";
    public static final String FRAGMENT_TAG_SUSPENSION = "suspension";
    public static final String FRAGMENT_TAG_SWC = "swc";
    public static final String FRAGMENT_TAG_TRAILER_BRAKE = "trailer_brake";
    public static final String FRAGMENT_TAG_UNITS = "units";
    public static final String TAG = "FragmentJeep";
    public static final int WHAT_INIT_UI = 0;
    public static stBasicInfo m_stBasicInfo = SPJeepCan.GetstBasicInfo();

    public abstract void OnRefreshXPCarSetInofo();

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstancestate) {
        super.onCreate(savedInstancestate);
    }

    public void SendXPAmpToCan(byte a, int b) {
        byte[] bArr = {-124, 2, 1, 1};
        bArr[2] = a;
        bArr[3] = (byte) b;
        SendCmdLstToCanbus(bArr);
        SaveSiyiCanSndSet();
    }

    public void sendCarSetInfo(int cmd, int key) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) key});
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (this.mCustomerType == 13 && this.mUINumber == 126) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void LoadSiyiCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.bySpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    public void SaveSiyiCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + ((int) m_stBasicInfo.bySpeed));
            if (m_stBasicInfo.bSurround_Sound) {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            } else {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        }
    }
}
