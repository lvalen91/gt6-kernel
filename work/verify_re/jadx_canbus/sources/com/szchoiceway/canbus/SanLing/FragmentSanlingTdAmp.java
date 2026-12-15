package com.szchoiceway.canbus.SanLing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSanlingTdAmp extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    public static final String TAG = "FragmentSanlingTdAmp";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingTdAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSanlingTdAmp.this.GetstBasicInfo();
            FragmentSanlingTdAmp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        sendQToCan((byte) 23, (byte) 0);
        sendQToCan((byte) 112, (byte) 0);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingTdAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSanlingTdAmp.TAG, "Thread run");
                    FragmentSanlingTdAmp.this.registerReceiver();
                    FragmentSanlingTdAmp.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_outlander_amp_td, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8, R.id.item9, R.id.item10, R.id.item11, R.id.item12, R.id.item13, R.id.item14};
        for (int i = 0; i < 14; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) view.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
        int[] iArr2 = {R.id.btnInitializeBAL, R.id.btnInitializeEQ, R.id.btnInitializeALL};
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById = view.findViewById(iArr2[i2]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        int i;
        byte[] bArr = {-124, 2, 1, 0};
        int id = view.getId();
        if (id == R.id.item2) {
            int i2 = this.m_stBasicInfo.bBAL - 1;
            i = i2 >= 0 ? i2 : 0;
            bArr[2] = 2;
            bArr[3] = (byte) i;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item3) {
            switch (id) {
                case R.id.item1 /* -1609953734 */:
                    int i3 = this.m_stBasicInfo.bFAD - 1;
                    i = i3 >= 0 ? i3 : 0;
                    bArr[2] = 1;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item10 /* -1609953733 */:
                    int i4 = this.m_stBasicInfo.bSurroundType - 1;
                    i = i4 >= 0 ? i4 : 0;
                    bArr[2] = 10;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item11 /* -1609953732 */:
                    int i5 = this.m_stBasicInfo.bListeningPosition - 1;
                    i = i5 >= 0 ? i5 : 0;
                    bArr[2] = 11;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item12 /* -1609953731 */:
                    int i6 = this.m_stBasicInfo.bPrimidiaHD - 1;
                    i = i6 >= 0 ? i6 : 0;
                    bArr[2] = 12;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item13 /* -1609953730 */:
                    int i7 = this.m_stBasicInfo.bSCV - 1;
                    i = i7 >= 0 ? i7 : 0;
                    bArr[2] = 13;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item14 /* -1609953729 */:
                    int i8 = this.m_stBasicInfo.bDolbyVolume - 1;
                    i = i8 >= 0 ? i8 : 0;
                    bArr[2] = 14;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.item4 /* -1609953705 */:
                            int i9 = this.m_stBasicInfo.bBASS - 1;
                            if (i9 < 2) {
                                i9 = 2;
                            }
                            bArr[2] = 4;
                            bArr[3] = (byte) i9;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item5 /* -1609953704 */:
                            int i10 = this.m_stBasicInfo.bTRE - 1;
                            if (i10 < 2) {
                                i10 = 2;
                            }
                            bArr[2] = 5;
                            bArr[3] = (byte) i10;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item6 /* -1609953703 */:
                            int i11 = this.m_stBasicInfo.bMID - 1;
                            if (i11 < 2) {
                                i11 = 2;
                            }
                            bArr[2] = 6;
                            bArr[3] = (byte) i11;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item7 /* -1609953702 */:
                            int i12 = this.m_stBasicInfo.bPUNCH - 1;
                            if (i12 < 2) {
                                i12 = 2;
                            }
                            bArr[2] = 7;
                            bArr[3] = (byte) i12;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item8 /* -1609953701 */:
                            int i13 = this.m_stBasicInfo.bVOL - 1;
                            i = i13 >= 0 ? i13 : 0;
                            bArr[2] = 8;
                            bArr[3] = (byte) i;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item9 /* -1609953700 */:
                            bArr[2] = 9;
                            bArr[3] = 0;
                            SendCmdLstToCanbus(bArr);
                            break;
                    }
                    break;
            }
            return;
        }
        int i14 = this.m_stBasicInfo.bEQUALIZER - 1;
        i = i14 >= 0 ? i14 : 0;
        bArr[2] = 3;
        bArr[3] = (byte) i;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        int i;
        int i2;
        byte[] bArr = {-124, 2, 1, 0};
        int id = view.getId();
        if (id == R.id.item2) {
            int i3 = this.m_stBasicInfo.bBAL + 1;
            i = i3 <= 22 ? i3 : 22;
            bArr[2] = 2;
            bArr[3] = (byte) i;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item3) {
            switch (id) {
                case R.id.item1 /* -1609953734 */:
                    int i4 = this.m_stBasicInfo.bFAD + 1;
                    i = i4 <= 22 ? i4 : 22;
                    bArr[2] = 1;
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item10 /* -1609953733 */:
                    int i5 = this.m_stBasicInfo.bSurroundType + 1;
                    if (i5 > 2) {
                        i5 = 2;
                    }
                    bArr[2] = 10;
                    bArr[3] = (byte) i5;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item11 /* -1609953732 */:
                    int i6 = this.m_stBasicInfo.bListeningPosition + 1;
                    if (i6 > 2) {
                        i6 = 2;
                    }
                    bArr[2] = 11;
                    bArr[3] = (byte) i6;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item12 /* -1609953731 */:
                    int i7 = this.m_stBasicInfo.bPrimidiaHD + 1;
                    if (i7 > 2) {
                        i7 = 2;
                    }
                    bArr[2] = 12;
                    bArr[3] = (byte) i7;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item13 /* -1609953730 */:
                    int i8 = this.m_stBasicInfo.bSCV + 1;
                    if (i8 > 3) {
                        i8 = 3;
                    }
                    bArr[2] = 13;
                    bArr[3] = (byte) i8;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item14 /* -1609953729 */:
                    int i9 = this.m_stBasicInfo.bDolbyVolume + 1;
                    if (i9 > 3) {
                        i9 = 3;
                    }
                    bArr[2] = 14;
                    bArr[3] = (byte) i9;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.item4 /* -1609953705 */:
                            int i10 = this.m_stBasicInfo.bBASS + 1;
                            i2 = i10 <= 12 ? i10 : 12;
                            bArr[2] = 4;
                            bArr[3] = (byte) i2;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item5 /* -1609953704 */:
                            int i11 = this.m_stBasicInfo.bTRE + 1;
                            i2 = i11 <= 12 ? i11 : 12;
                            bArr[2] = 5;
                            bArr[3] = (byte) i2;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item6 /* -1609953703 */:
                            int i12 = this.m_stBasicInfo.bMID + 1;
                            i2 = i12 <= 12 ? i12 : 12;
                            bArr[2] = 6;
                            bArr[3] = (byte) i2;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item7 /* -1609953702 */:
                            int i13 = this.m_stBasicInfo.bPUNCH + 1;
                            int i14 = i13 <= 8 ? i13 : 8;
                            bArr[2] = 7;
                            bArr[3] = (byte) i14;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item8 /* -1609953701 */:
                            int i15 = this.m_stBasicInfo.bVOL + 1;
                            if (i15 > 45) {
                                i15 = 45;
                            }
                            bArr[2] = 8;
                            bArr[3] = (byte) i15;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item9 /* -1609953700 */:
                            bArr[2] = 9;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                    }
                    break;
            }
            return;
        }
        int i16 = this.m_stBasicInfo.bEQUALIZER + 1;
        int i17 = i16 <= 4 ? i16 : 4;
        bArr[2] = 3;
        bArr[3] = (byte) i17;
        SendCmdLstToCanbus(bArr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnInitializeALL /* -1609954763 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 18, 0});
                break;
            case R.id.btnInitializeBAL /* -1609954762 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 16, 0});
                break;
            case R.id.btnInitializeEQ /* -1609954761 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 17, 0});
                break;
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentSanlingTdAmp.this.mhandler.sendMessage(FragmentSanlingTdAmp.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        CustomCanbusItemView customCanbusItemView;
        if (this.mView == null || getActivity() == null || (customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        customCanbusItemView.setContentText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i = this.m_stBasicInfo.bFAD - 11;
        String str6 = AtmosphereMainActivity.FRAGMENT_COLOR_PAGE;
        if (i < 0) {
            str = "F" + Math.abs(i);
        } else {
            str = i == 0 ? AtmosphereMainActivity.FRAGMENT_COLOR_PAGE : "R" + i;
        }
        WgtSetText(R.id.item1, str);
        int i2 = this.m_stBasicInfo.bBAL - 11;
        if (i2 < 0) {
            str6 = "F" + Math.abs(i2);
        } else if (i2 != 0) {
            str6 = "R" + i2;
        }
        WgtSetText(R.id.item2, str6);
        int i3 = this.m_stBasicInfo.bEQUALIZER;
        if (i3 == 0) {
            str6 = "ROCK";
        } else if (i3 == 1) {
            str6 = "POP";
        } else if (i3 == 2) {
            str6 = "HIPHOP";
        } else if (i3 == 3) {
            str6 = "JAZZ";
        } else if (i3 == 4) {
            str6 = "NORMAL";
        }
        WgtSetText(R.id.item3, str6);
        if (this.m_stBasicInfo.bBASS - 7 > 0) {
            str2 = "+" + (this.m_stBasicInfo.bBASS - 7);
        } else {
            str2 = "" + (this.m_stBasicInfo.bBASS - 7);
        }
        WgtSetText(R.id.item4, str2);
        if (this.m_stBasicInfo.bTRE - 7 > 0) {
            str3 = "+" + (this.m_stBasicInfo.bTRE - 7);
        } else {
            str3 = "" + (this.m_stBasicInfo.bTRE - 7);
        }
        WgtSetText(R.id.item5, str3);
        if (this.m_stBasicInfo.bMID - 7 > 0) {
            str4 = "+" + (this.m_stBasicInfo.bMID - 7);
        } else {
            str4 = "" + (this.m_stBasicInfo.bMID - 7);
        }
        WgtSetText(R.id.item6, str4);
        if (this.m_stBasicInfo.bPUNCH - 5 > 0) {
            str5 = "+" + (this.m_stBasicInfo.bPUNCH - 5);
        } else {
            str5 = "" + (this.m_stBasicInfo.bPUNCH - 5);
        }
        WgtSetText(R.id.item7, str5);
        WgtSetText(R.id.item8, "" + this.m_stBasicInfo.bVOL);
        String str7 = "OFF";
        String str8 = this.m_stBasicInfo.bAMPState ? "ON" : "OFF";
        WgtSetText(R.id.item9, str8);
        int i4 = this.m_stBasicInfo.bSurroundType;
        if (i4 == 0) {
            str8 = "OFF";
        } else if (i4 == 1) {
            str8 = "DTS Neural";
        } else if (i4 == 2) {
            str8 = "PREMIDIA WIDE";
        }
        WgtSetText(R.id.item10, str8);
        int i5 = this.m_stBasicInfo.bListeningPosition;
        if (i5 == 0) {
            str8 = "ALL";
        } else if (i5 == 1) {
            str8 = "Front";
        } else if (i5 == 2) {
            str8 = "Driver";
        }
        WgtSetText(R.id.item11, str8);
        int i6 = this.m_stBasicInfo.bPrimidiaHD;
        if (i6 == 0) {
            str8 = "OFF";
        } else if (i6 == 1) {
            str8 = "LOW";
        } else if (i6 == 2) {
            str8 = "HIGH";
        }
        WgtSetText(R.id.item12, str8);
        int i7 = this.m_stBasicInfo.bSCV;
        if (i7 == 0) {
            str8 = "OFF";
        } else if (i7 == 1) {
            str8 = "LOW";
        } else if (i7 == 2) {
            str8 = "MID";
        } else if (i7 == 3) {
            str8 = "HIGH";
        }
        WgtSetText(R.id.item13, str8);
        int i8 = this.m_stBasicInfo.bDolbyVolume;
        if (i8 != 0) {
            if (i8 == 1) {
                str7 = "LOW";
            } else if (i8 != 2) {
                str7 = i8 != 3 ? str8 : "HIGH";
            } else {
                str7 = "MID";
            }
        }
        WgtSetText(R.id.item14, str7);
        WgtSetText(R.id.item15, this.m_stBasicInfo.strInstantaneousFuelConsumption);
        WgtSetText(R.id.item16, this.m_stBasicInfo.strAverageFuelConsumption);
        WgtSetText(R.id.item17, this.m_stBasicInfo.strContinuousMileage);
        WgtSetText(R.id.item18, this.m_stBasicInfo.strDrivenDistance);
        WgtSetText(R.id.item19, this.m_stBasicInfo.strAverageSpeed);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        this.m_stBasicInfo = TdPajeroCan.GetstBasicInfo();
    }
}
