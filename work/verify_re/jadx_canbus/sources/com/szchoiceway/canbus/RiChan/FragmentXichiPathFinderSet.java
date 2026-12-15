package com.szchoiceway.canbus.RiChan;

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
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiPathFinderSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiPathFinderSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXichiPathFinderSet.this.GetstBasicInfoInfo();
            FragmentXichiPathFinderSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        if (this.mAirSupplierID == 21) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, 1});
        } else {
            SendCmdLstToCanbus(new byte[]{-1, 1, 107});
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 21) {
            this.mView = inflater.inflate(R.layout.fragment_pathfinder_set_oudi, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_pathfinder_set_xc, (ViewGroup) null, false);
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
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnNext_ZhongkongSet5};
        for (int i = 0; i < 11; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked = !stbasicinfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked;
                byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 1, 1};
                bArr[3] = m_stBasicInfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                int i = m_stBasicInfo.bAutomaticLampSensitivityAdjustment + 1;
                if (i > 4) {
                    i = 4;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                int i2 = m_stBasicInfo.bAutomaticLightingTimeSetting + 1;
                if (i2 > 7) {
                    i2 = 7;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i2});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bSelectiveUnlock = !stbasicinfo2.bSelectiveUnlock;
                byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 4, 1};
                bArr2[3] = m_stBasicInfo.bSelectiveUnlock ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bSmartKeyUnlockFunction = !stbasicinfo3.bSmartKeyUnlockFunction;
                byte[] bArr3 = {EventUtils.CMD_SYS_RTC_TIME, 2, 5, 1};
                bArr3[3] = m_stBasicInfo.bSmartKeyUnlockFunction ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, -1, 1});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                int i3 = m_stBasicInfo.bAutomaticLampSensitivityAdjustment - 1;
                if (i3 < 1) {
                    i3 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i3});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                int i4 = m_stBasicInfo.bAutomaticLightingTimeSetting - 1;
                if (i4 < 0) {
                    i4 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i4});
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 21) {
            m_stBasicInfo = OudiPathFinderCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = XCPathFinderCan.GetstBasicInfo();
        }
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String str;
        String string3;
        String string4;
        WgtSetText(R.id.TvTotalDistance, m_stBasicInfo.iTotalDistance + " KM");
        WgtSetText(R.id.TvMileagemay, m_stBasicInfo.iMileagemay + " KM");
        WgtSetText(R.id.TvAveragefuel, String.format("%.1f L/100km", Double.valueOf(((double) m_stBasicInfo.iAveragefuelconsumption) * 0.1d)));
        if (this.mAirSupplierID == 21) {
            WgtSetText(R.id.TvRechargeMileage, m_stBasicInfo.byMileageUnit == 1 ? String.format("%.1f mile", Double.valueOf(((double) m_stBasicInfo.iMileagemay) * 0.1d)) : String.format("%.1f km", Double.valueOf(((double) m_stBasicInfo.iMileagemay) * 0.1d)));
            WgtSetText(R.id.TvCurful, m_stBasicInfo.sInstantaneousFuel);
            if (m_stBasicInfo.bDoorUnLockLightsAutoOpen) {
                string = getString(R.string.lb_on);
            } else {
                string = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet0, string);
            if (m_stBasicInfo.bAutomaticLampSensitivityAdjustment == 4) {
                string2 = getString(R.string.lbl_car_tishiqi_4);
            } else if (m_stBasicInfo.bAutomaticLampSensitivityAdjustment == 3) {
                string2 = getString(R.string.lbl_car_tishiqi_3);
            } else if (m_stBasicInfo.bAutomaticLampSensitivityAdjustment == 2) {
                string2 = getString(R.string.lbl_car_tishiqi_2);
            } else {
                string2 = getString(R.string.lbl_car_tishiqi_1);
            }
            WgtSetText(R.id.ZhongkongSet1, string2);
            switch (m_stBasicInfo.bAutomaticLightingTimeSetting) {
                case 1:
                    str = "30s";
                    break;
                case 2:
                    str = "45s";
                    break;
                case 3:
                    str = "60s";
                    break;
                case 4:
                    str = "90s";
                    break;
                case 5:
                    str = "120s";
                    break;
                case 6:
                    str = "150s";
                    break;
                case 7:
                    str = "180s";
                    break;
                default:
                    str = "0s";
                    break;
            }
            WgtSetText(R.id.ZhongkongSet2, str);
            if (m_stBasicInfo.bSelectiveUnlock) {
                string3 = getString(R.string.lb_on);
            } else {
                string3 = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet3, string3);
            if (m_stBasicInfo.bSmartKeyUnlockFunction) {
                string4 = getString(R.string.lb_on);
            } else {
                string4 = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet4, string4);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus = " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
