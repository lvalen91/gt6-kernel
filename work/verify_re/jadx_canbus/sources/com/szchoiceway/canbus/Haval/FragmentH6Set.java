package com.szchoiceway.canbus.Haval;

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
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentH6Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentH6Set";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Haval.FragmentH6Set.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentH6Set.this.GetstBasicInfo();
            FragmentH6Set.this.OnRefreshCarSetInofo();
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
        if (this.mAirSupplierID == 18) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, 0});
        } else {
            SendCmdLstToCanbus(new byte[]{-112, 2, 38, 0});
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Haval.FragmentH6Set.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentH6Set.TAG, "Thread run");
                    FragmentH6Set.this.registerReceiver();
                    FragmentH6Set.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 18) {
            this.mView = inflater.inflate(R.layout.fragment_h6_console_td, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_h6_console, (ViewGroup) null, false);
        }
        return this.mView;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        View viewFindViewById;
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_BackCarEnd, R.id.BtnNext_BackCarEnd};
        for (int i = 0; i < 14; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        if (this.mLogoType != 2130 || (viewFindViewById = view.findViewById(R.id.coopleAdd)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_BackCarEnd /* -1609957116 */:
            case R.id.BtnPrev_BackCarEnd /* -1609956645 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bRightViewAfterReversing = !stbasicinfo.bRightViewAfterReversing;
                byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, -16, 1};
                bArr[3] = m_stBasicInfo.bRightViewAfterReversing ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                if (this.mAirSupplierID == 5) {
                    int i = m_stBasicInfo.iFollowGohomeDelayTime + 1;
                    if (i > 3) {
                        i = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i});
                } else if (this.mAirSupplierID == 18) {
                    int i2 = m_stBasicInfo.iFollowGohomeDelayTime + 1;
                    if (i2 > 3) {
                        i2 = 3;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 1, (byte) i2});
                } else {
                    int i3 = m_stBasicInfo.iFollowGohomeDelayTime + 1;
                    if (i3 > 4) {
                        i3 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 6, (byte) i3});
                }
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                if (this.mAirSupplierID == 5) {
                    int i4 = m_stBasicInfo.iDomeLightDelayTimeSet + 1;
                    if (i4 > 3) {
                        i4 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i4});
                } else if (this.mAirSupplierID == 18) {
                    int i5 = m_stBasicInfo.iDomeLightDelayTimeSet + 1;
                    if (i5 > 3) {
                        i5 = 3;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 0, (byte) i5});
                } else {
                    int i6 = m_stBasicInfo.iDomeLightDelayTimeSet + 1;
                    if (i6 > 4) {
                        i6 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 5, (byte) i6});
                }
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                if (this.mAirSupplierID == 5) {
                    int i7 = m_stBasicInfo.iSavingElecSet + 1;
                    if (i7 > 2) {
                        i7 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i7});
                } else if (this.mAirSupplierID == 18) {
                    int i8 = m_stBasicInfo.iSavingElecSet + 1;
                    if (i8 > 2) {
                        i8 = 2;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, (byte) i8});
                } else {
                    int i9 = m_stBasicInfo.iSavingElecSet + 1;
                    if (i9 > 3) {
                        i9 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 7, (byte) i9});
                }
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, 1});
                }
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, 1});
                }
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, 1});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                if (this.mAirSupplierID == 5) {
                    int i10 = m_stBasicInfo.iFollowGohomeDelayTime - 1;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i10});
                } else if (this.mAirSupplierID == 18) {
                    int i11 = m_stBasicInfo.iFollowGohomeDelayTime - 1;
                    if (i11 < 0) {
                        i11 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 1, (byte) i11});
                } else {
                    int i12 = m_stBasicInfo.iFollowGohomeDelayTime - 1;
                    if (i12 < 1) {
                        i12 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 6, (byte) i12});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                if (this.mAirSupplierID == 5) {
                    int i13 = m_stBasicInfo.iDomeLightDelayTimeSet - 1;
                    if (i13 < 0) {
                        i13 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i13});
                } else if (this.mAirSupplierID == 18) {
                    int i14 = m_stBasicInfo.iDomeLightDelayTimeSet - 1;
                    if (i14 < 0) {
                        i14 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 0, (byte) i14});
                } else {
                    int i15 = m_stBasicInfo.iDomeLightDelayTimeSet - 1;
                    if (i15 < 1) {
                        i15 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 5, (byte) i15});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                if (this.mAirSupplierID == 5) {
                    int i16 = m_stBasicInfo.iSavingElecSet - 1;
                    if (i16 < 0) {
                        i16 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i16});
                } else if (this.mAirSupplierID == 18) {
                    int i17 = m_stBasicInfo.iSavingElecSet - 1;
                    if (i17 < 0) {
                        i17 = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, (byte) i17});
                } else {
                    int i18 = m_stBasicInfo.iSavingElecSet - 1;
                    if (i18 < 1) {
                        i18 = 1;
                    }
                    SendCmdLstToCanbus_wc(new byte[]{2, 108, 7, (byte) i18});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, 0});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, 0});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, 0});
                }
                break;
        }
        if (this.mAirSupplierID != 18) {
            OnRefreshCarSetInofo();
        }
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

    public void SendCmdLstToCanbus_wc(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        for (int i = 0; i < czData.length; i++) {
            bArr[i + 2] = czData[i];
        }
        byte b = 0;
        for (int i2 = 2; i2 < czData.length + 2; i2++) {
            b = (byte) (b + bArr[i2]);
        }
        bArr[czData.length + 2] = (byte) ((b - 1) & 255);
        Log.i(TAG, "SendCmdLstToCanbus_wc: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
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
                FragmentH6Set.this.mhandler.sendMessage(FragmentH6Set.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    /* JADX WARN: Code duplicated, block: B:96:0x017d  */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2 = "3 S";
        String string3 = "30 min";
        String string4 = "20 S";
        String string5 = "3 min";
        if (this.mAirSupplierID == 5) {
            getString(R.string.lbl_Invalid);
            int i = m_stBasicInfo.iFollowGohomeDelayTime;
            if (i == 0) {
                string5 = "30 S";
            } else if (i == 1) {
                string5 = "1 min";
            } else if (i == 2) {
                string5 = "2 min";
            } else if (i != 3) {
                string5 = getString(R.string.lbl_Invalid);
            }
            WgtSetText(R.id.ZhongkongSet0, string5);
            int i2 = m_stBasicInfo.iDomeLightDelayTimeSet;
            if (i2 != 0) {
                if (i2 == 1) {
                    string2 = "10 S";
                } else if (i2 != 2) {
                    string2 = i2 != 3 ? getString(R.string.lbl_Invalid) : "30 S";
                } else {
                    string2 = "20 S";
                }
            }
            WgtSetText(R.id.ZhongkongSet1, string2);
            int i3 = m_stBasicInfo.iSavingElecSet;
            if (i3 == 0) {
                string3 = "10 min";
            } else if (i3 == 1) {
                string3 = "20 min";
            } else if (i3 != 2) {
                string3 = getString(R.string.lbl_Invalid);
            }
            WgtSetText(R.id.ZhongkongSet2, string3);
            int i4 = m_stBasicInfo.iTuoCheGou;
            if (i4 == 0) {
                string3 = getString(R.string.lb_off);
            } else if (i4 == 1) {
                string3 = getString(R.string.lb_on);
            }
            WgtSetText(R.id.ZhongkongSet3, string3);
            int i5 = m_stBasicInfo.iLight;
            if (i5 == 0) {
                string3 = getString(R.string.lbl_Asian_model);
            } else if (i5 == 1) {
                string3 = getString(R.string.lbl_European_model);
            }
            WgtSetText(R.id.ZhongkongSet4, string3);
            int i6 = m_stBasicInfo.iLanguage;
            if (i6 == 0) {
                string3 = getString(R.string.lbl_english);
            } else if (i6 == 1) {
                string3 = getString(R.string.lbl_chinese);
            }
            WgtSetText(R.id.ZhongkongSet5, string3);
            return;
        }
        if (this.mAirSupplierID == 18) {
            getString(R.string.lbl_Invalid);
            int i7 = m_stBasicInfo.iFollowGohomeDelayTime;
            if (i7 == 0) {
                string5 = "30 S";
            } else if (i7 == 1) {
                string5 = "1 min";
            } else if (i7 == 2) {
                string5 = "2 min";
            } else if (i7 != 3) {
                string5 = getString(R.string.lbl_Invalid);
            }
            WgtSetText(R.id.ZhongkongSet0, string5);
            int i8 = m_stBasicInfo.iDomeLightDelayTimeSet;
            if (i8 != 0) {
                if (i8 == 1) {
                    string2 = "10 S";
                } else if (i8 != 2) {
                    string2 = i8 != 3 ? getString(R.string.lbl_Invalid) : "60 S";
                } else {
                    string2 = "20 S";
                }
            }
            WgtSetText(R.id.ZhongkongSet1, string2);
            int i9 = m_stBasicInfo.iSavingElecSet;
            if (i9 == 0) {
                string3 = "10 min";
            } else if (i9 == 1) {
                string3 = "20 min";
            } else if (i9 != 2) {
                string3 = getString(R.string.lbl_Invalid);
            }
            WgtSetText(R.id.ZhongkongSet2, string3);
            if (m_stBasicInfo.bRightViewAfterReversing) {
                string = getString(R.string.lb_on);
            } else {
                string = getString(R.string.lb_off);
            }
            WgtSetText(R.id.TvBackCarEnd, string);
            return;
        }
        getString(R.string.lbl_Invalid);
        int i10 = m_stBasicInfo.iFollowGohomeDelayTime;
        if (i10 == 1) {
            string5 = "30 S";
        } else if (i10 == 2) {
            string5 = "1 min";
        } else if (i10 == 3) {
            string5 = "2 min";
        } else if (i10 != 4) {
            string5 = getString(R.string.lbl_Invalid);
        }
        WgtSetText(R.id.ZhongkongSet0, string5);
        int i11 = m_stBasicInfo.iDomeLightDelayTimeSet;
        if (i11 == 1) {
            string4 = "30 S";
        } else if (i11 == 2) {
            string4 = "10 S";
        } else if (i11 != 3) {
            if (i11 != 4) {
                string4 = getString(R.string.lbl_Invalid);
            } else {
                string4 = "30 S";
            }
        }
        WgtSetText(R.id.ZhongkongSet1, string4);
        int i12 = m_stBasicInfo.iSavingElecSet;
        if (i12 == 1) {
            string3 = "10 min";
        } else if (i12 == 2) {
            string3 = "20 min";
        } else if (i12 != 3) {
            string3 = getString(R.string.lbl_Invalid);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 5) {
            return;
        }
        if (this.mAirSupplierID == 18) {
            m_stBasicInfo = TDH6Service.GetstBasicInfo();
        } else {
            m_stBasicInfo = H6Service.GetstBasicInfo();
        }
    }
}
