package com.szchoiceway.canbus;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.szchoiceway.canbus.FengTian.stBasicInfo;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCanBase extends Fragment {
    public static final String TAG = "FragmentCanBase";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    protected CanApp mApp;
    protected int mCustomerType;
    protected int mHeightPixels;
    protected SysProviderOpt mProvider;
    protected int mUINumber;
    protected int mWidthPixels;
    MainActivity mainActivity = null;
    CarAirActivity mCarAirActivity = null;
    protected int mCarType = 0;
    protected int mLogoType = 0;
    protected int mCarYear = 0;
    protected int mAirSupplierID = 0;
    public boolean bYouTai = false;
    protected boolean mIsPortrait = true;
    protected boolean mInit = true;

    public void GetstBasicInfo() {
    }

    public void NotifyServiceConntected(IEventService service) {
    }

    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CanApp canApp = (CanApp) getActivity().getApplication();
        this.mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mUINumber = this.mApp.getmUINumber();
        this.mLogoType = this.mApp.getLogoType();
        this.mCarType = this.mApp.getCanCarType();
        this.mAirSupplierID = this.mApp.getAirSupplierID();
        this.mCustomerType = this.mApp.getmCustomerType();
        this.mCarYear = this.mApp.getCarYear();
        this.bYouTai = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidthPixels = displayMetrics.widthPixels;
        this.mHeightPixels = displayMetrics.heightPixels;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInit) {
            this.mInit = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        if (view != null) {
            view.setClickable(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            this.mainActivity = (MainActivity) activity;
        } else if (activity instanceof CarAirActivity) {
            this.mCarAirActivity = (CarAirActivity) activity;
        }
    }

    public MainActivity getMainActivity() {
        return this.mainActivity;
    }

    public void showHideView(boolean show) {
        MainActivity mainActivity = this.mainActivity;
        if (mainActivity != null) {
            mainActivity.onBackPressed();
        }
    }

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
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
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
            this.mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    protected boolean getToyotaCarType() {
        int i;
        int i2;
        int i3 = this.mCarType;
        if (i3 != 23 && i3 != 21 && i3 != 22 && i3 != 169 && i3 != 168 && i3 != 167 && i3 != 166 && i3 != 25 && i3 != 24 && i3 != 43 && i3 != 42 && i3 != 74 && i3 != 73 && i3 != 75 && (i = this.mLogoType) != 255 && i != 239 && i != 174 && i != 175 && i3 != 80 && i3 != 81 && i != 223 && i != 226 && i != 227 && i != 84 && i != 85 && i != 44 && i3 != 180 && i3 != 84 && i3 != 85 && i3 != 240 && i3 != 252 && i3 != 249 && i3 != 241 && i3 != 243 && i3 != 242 && i3 != 234 && i3 != 233 && (((i2 = this.mAirSupplierID) != 17 || (i3 != 269 && i3 != 272)) && i3 != 279 && i3 != 267 && i3 != 277 && i3 != 164 && i3 != 165 && i3 != 272 && i3 != 269 && i3 != 285 && i != 192 && i != 193 && i3 != 182 && i3 != 183 && i3 != 222 && i3 != 136 && i3 != 138 && i3 != 137 && i3 != 231 && i3 != 246 && ((i2 != 11 || i3 != 72) && (i2 != 8 || (i3 != 202 && i3 != 201 && i3 != 216))))) {
            if (i2 != 0) {
                return false;
            }
            if (i3 != 31 && i3 != 30) {
                return false;
            }
        }
        return (this.mAirSupplierID == 6 && this.mLogoType == 160) ? false : true;
    }
}
