package com.szchoiceway.canbus.GMOld;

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
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGMCarSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentGMCarSet";
    public static stBackRadarInfo m_GmstBackRadarInfo = new stBackRadarInfo();
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    public static stCarSpeedSignal m_stCarSpeedSignal = new stCarSpeedSignal();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private int mWidth = 0;
    private int mHeight = 0;
    private boolean bAnjiStarOnOff = false;
    private int iCadillacCarType = 0;
    private int mJunyueYear = 0;
    private View mReCD = null;
    private int mOldMode = -1;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMCarSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentGMCarSet.this.GetstBasicInfo();
            FragmentGMCarSet.this.OnRefreshCarSetInofo();
        }
    };
    StringBuffer sbTime = new StringBuffer();
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMCarSet.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentGMCarSet.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentGMCarSet.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentGMCarSet.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentGMCarSet.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentGMCarSet.this.mhandler.sendMessage(messageObtainMessage2);
            }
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
        if (this.mLogoType == 310 && this.mJunyueYear == 2) {
            stopConntectService();
            SendCmdLstToCanbus(new byte[]{-25, 1, 3});
        }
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMCarSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentGMCarSet.TAG, "Thread run");
                    if (FragmentGMCarSet.this.mLogoType == 310 && FragmentGMCarSet.this.mJunyueYear == 2) {
                        FragmentGMCarSet.this.startConnectService();
                    }
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            sendQToCanKePaQi((byte) 104);
            sendQToCanKePaQi((byte) 105);
            sendQToCanKePaQi((byte) 50);
        } else {
            sendQToCan((byte) 5, (byte) 0);
            sendQToCan((byte) 6, (byte) 0);
            sendQToCan((byte) 7, (byte) 0);
            sendQToCan((byte) 10, (byte) 0);
            sendQToCan((byte) 12, (byte) 0);
            sendQToCan((byte) 13, (byte) 0);
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        this.bAnjiStarOnOff = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_ANJI_STAR_KEY, this.bAnjiStarOnOff);
        this.iCadillacCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CADILLAC_CAR_TYPE_KEY, this.iCadillacCarType);
        this.mJunyueYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_LJY_YEAR_KEY, this.mJunyueYear);
        Log.i(str, "onCreateView: mLogoType = " + this.mLogoType);
        if (this.mUINumber == 7) {
            this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_set_kw, (ViewGroup) null);
        } else if (this.mLogoType == 194 || this.mLogoType == 295 || this.mLogoType == 195) {
            this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_set_kepaqi, (ViewGroup) null);
        } else if (this.mApp.getmCustomerType() == 53) {
            this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_item_siyi, (ViewGroup) null);
        } else {
            int i = this.iCadillacCarType;
            if ((i == 4 || i == 5) && (this.mLogoType == 7 || this.mLogoType == 8)) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_item_cts, (ViewGroup) null);
            } else if (this.mAirSupplierID == 1 && (this.mLogoType == 309 || this.mLogoType == 310)) {
                if (this.mLogoType == 309) {
                    this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_gm_console_item_laojunyue_lo, (ViewGroup) null);
                } else {
                    this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_gm_console_item_laojunyue, (ViewGroup) null);
                }
            } else if (this.iCadillacCarType == 3 && this.mLogoType == 7) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_item_hi, (ViewGroup) null);
            } else if (this.mAirSupplierID == 21 && ((this.mCarType == 8 || this.mCarType == 7) && this.mCarYear == 0)) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_ats_console_item_oudi, (ViewGroup) null);
            } else if (this.mAirSupplierID == 18 && this.mLogoType == 221) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_item_td, (ViewGroup) null);
            } else if (this.mAirSupplierID == 14 && (this.mCarType == 309 || this.mCarType == 310)) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_set_14, (ViewGroup) null);
            } else {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_gm_console_set, (ViewGroup) null);
            }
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
        View viewFindViewById2;
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26, R.id.BtnPrev_ZhongkongSet27, R.id.BtnNext_ZhongkongSet27, R.id.BtnPrev_ZhongkongSet28, R.id.BtnNext_ZhongkongSet28, R.id.BtnPrev_ZhongkongSet29, R.id.BtnNext_ZhongkongSet29, R.id.BtnPrev_ZhongkongSet30, R.id.BtnNext_ZhongkongSet30, R.id.BtnPrev_ZhongkongSet31, R.id.BtnNext_ZhongkongSet31, R.id.BtnPrev_ZhongkongSet32, R.id.BtnNext_ZhongkongSet32, R.id.BtnPrev_ZhongkongSet33, R.id.BtnNext_ZhongkongSet33, R.id.BtnPrev_ZhongkongSet34, R.id.BtnNext_ZhongkongSet34, R.id.BtnPrev_ZhongkongSet35, R.id.BtnNext_ZhongkongSet35, R.id.BtnPrev_ZhongkongSet36, R.id.BtnNext_ZhongkongSet36, R.id.BtnPrev_ZhongkongSet37, R.id.BtnNext_ZhongkongSet37, R.id.BtnPrev_ZhongkongSet38, R.id.BtnNext_ZhongkongSet38, R.id.BtnPrev_ZhongkongSet39, R.id.BtnNext_ZhongkongSet39, R.id.BtnPrev_ZhongkongSet40, R.id.BtnNext_ZhongkongSet40, R.id.BtnPrev_ZhongkongSet41, R.id.BtnNext_ZhongkongSet41, R.id.BtnPrev_ZhongkongSet42, R.id.BtnNext_ZhongkongSet42, R.id.BtnPrev_ZhongkongSet43, R.id.BtnNext_ZhongkongSet43, R.id.BtnPrev_ZhongkongSet44, R.id.BtnNext_ZhongkongSet44, R.id.BtnPrev_ZhongkongSet45, R.id.BtnNext_ZhongkongSet45, R.id.BtnPrev_ZhongkongSet46, R.id.BtnNext_ZhongkongSet46, R.id.BtnPrev_ZhongkongSet47, R.id.BtnNext_ZhongkongSet47, R.id.BtnPrev_ZhongkongSet48, R.id.BtnNext_ZhongkongSet48, R.id.BtnPrev_ZhongkongSet49, R.id.BtnNext_ZhongkongSet49, R.id.BtnPrev_ZhongkongSet50, R.id.BtnNext_ZhongkongSet50, R.id.BtnPrev_ZhongkongSet51, R.id.BtnNext_ZhongkongSet51, R.id.BtnPrev_ZhongkongSet52, R.id.BtnNext_ZhongkongSet52, R.id.BtnPrev_ZhongkongSet53, R.id.BtnNext_ZhongkongSet53, R.id.BtnPrev_ZhongkongSet54, R.id.BtnNext_ZhongkongSet54, R.id.BtnPrev_ZhongkongSet55, R.id.BtnNext_ZhongkongSet55, R.id.BtnPrev_ZhongkongSet56, R.id.BtnNext_ZhongkongSet56, R.id.BtnPrev_ZhongkongSet57, R.id.BtnNext_ZhongkongSet57, R.id.BtnPrev_ZhongkongSet58, R.id.BtnNext_ZhongkongSet58, R.id.BtnPrev_ZhongkongSet59, R.id.BtnNext_ZhongkongSet59, R.id.BtnPrev_Anji_Star, R.id.BtnNext_Anji_Star, R.id.btnReset, R.id.btnMode, R.id.BtnPrev_AutoLockOffCar, R.id.BtnNext_AutoLockOffCar, R.id.BtnPrev_Malibu_Zhong, R.id.BtnNext_Malibu_Zhong, R.id.BtnChuDie, R.id.btnZhongKong, R.id.BtnPrev_Automatic_wiper_set, R.id.BtnNext_Automatic_wiper_set, R.id.BtnPrev_Flank_blind_zone_alarm, R.id.BtnNext_Flank_blind_zone_alarm, R.id.BtnPrev_LeftRightHandTraffic, R.id.BtnNext_LeftRightHandTraffic, R.id.BtnPrev_AdaptiveForwardLighting, R.id.BtnNext_AdaptiveForwardLighting, R.id.BtnPrev_AutoMirrorFolding, R.id.BtnNext_AutoMirrorFolding, R.id.BtnPrev_ReverseTiltMirror, R.id.BtnNext_ReverseTiltMirror, R.id.BtnPrev_EasyExitDriverSeat, R.id.BtnNext_EasyExitDriverSeat, R.id.BtnPrev_AutoMemoryRecall, R.id.BtnNext_AutoMemoryRecall, R.id.BtnPrev_RearSeatReminder, R.id.BtnNext_RearSeatReminder, R.id.BtnPrev_RemoteWindowControl, R.id.BtnNext_RemoteWindowControl, R.id.BtnPrev_HandsFreeLiftgateControl, R.id.BtnNext_HandsFreeLiftgateControl, R.id.BtnPrev_AdaptiveHeadlight, R.id.BtnNext_AdaptiveHeadlight, R.id.BtnPrev_Movement_steering, R.id.BtnNext_Movement_steering, R.id.BtnPrev_Rear_vehicle_passes_warning, R.id.BtnNext_Rear_vehicle_passes_warning, R.id.BtnPrev_Lane_change_warning, R.id.BtnNext_Lane_change_warning, R.id.BtnPrev_AlertType, R.id.BtnNext_AlertType, R.id.BtnPrev_ForwardCollisionSystem, R.id.BtnNext_ForwardCollisionSystem, R.id.BtnPrev_RemoteClimate, R.id.BtnNext_RemoteClimate, R.id.BtnPrev_RemoteRealClimate, R.id.BtnNext_RemoteRealClimate, R.id.BtnPrev_RemoteStartAutoCoolSeats, R.id.BtnNext_RemoteStartAutoCoolSeats, R.id.BtnPrev_RemoteStartAutoHeatSeats, R.id.BtnNext_RemoteStartAutoHeatSeats, R.id.BtnPrev_TemperatureUnit, R.id.BtnNext_TemperatureUnit, R.id.BtnPrev_ElevatedIdle, R.id.BtnNext_ElevatedIdle, R.id.BtnPrev_AdaptiveCruiseStartAlert, R.id.BtnNext_AdaptiveCruiseStartAlert};
        for (int i = 0; i < 178; i++) {
            View viewFindViewById3 = view.findViewById(iArr[i]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(this);
            }
        }
        if (this.mLogoType == 139 && (viewFindViewById2 = view.findViewById(R.id.ShowMalibuCarType)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        for (int i2 = 0; i2 < 178; i2++) {
            View viewFindViewById4 = view.findViewById(iArr[i2]);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(this);
            }
        }
        this.mReCD = view.findViewById(R.id.reCD);
        if (this.iCadillacCarType == 4 && (this.mLogoType == 7 || this.mLogoType == 8)) {
            View viewFindViewById5 = view.findViewById(R.id.reAmp);
            View viewFindViewById6 = view.findViewById(R.id.reCtsAdd);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
            }
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
        }
        if (this.mLogoType == 310 && this.mJunyueYear == 2 && (viewFindViewById = view.findViewById(R.id.liJunyueAdd)) != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        int i;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String str;
        String string24;
        String string25;
        String string26;
        String str2;
        String string27;
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String string33;
        String string34;
        String string35;
        String str3;
        String str4;
        String string36;
        String string37;
        String string38;
        String string39;
        String string40;
        String string41;
        String string42;
        String string43;
        String string44;
        String string45;
        String string46;
        String string47;
        String string48;
        String string49;
        String string50;
        String string51;
        String string52;
        String string53;
        String string54;
        String string55;
        String string56;
        byte mainVolval;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i = this.iCadillacCarType) == 4 || i == 5)) {
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[0] == 0) {
                string = getString(R.string.lb_light_off);
            } else {
                string = getString(R.string.lb_light_on);
            }
            WgtSetText(R.id.ZhongkongSet0, string);
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 0) {
                string = getString(R.string.lb_off);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 1) {
                string = "10 s";
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 2) {
                string = "30 s";
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 3) {
                string = "2 Min";
            }
            WgtSetText(R.id.ZhongkongSet1, string);
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[3] == 0) {
                string2 = getString(R.string.lb_switch_to_p);
            } else {
                string2 = getString(R.string.lb_when_start);
            }
            WgtSetText(R.id.ZhongkongSet3, string2);
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 0) {
                string2 = getString(R.string.lb_off);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 1) {
                string2 = getString(R.string.lb_open_driver_door);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 2) {
                string2 = getString(R.string.lb_open_all_door);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 3) {
                string2 = getString(R.string.lb_p_open_all_door);
            }
            WgtSetText(R.id.ZhongkongSet4, string2);
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[6] == 0) {
                string3 = getString(R.string.lb_light_did_not_flash);
            } else {
                string3 = getString(R.string.lb_lamp_flickering);
            }
            WgtSetText(R.id.ZhongkongSet6, string3);
            if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 0) {
                string3 = getString(R.string.lb_lamp_flickering);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 1) {
                string3 = getString(R.string.lb_lightflick_and_beep);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 2) {
                string3 = getString(R.string.lb_beep_s);
            } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 3) {
                string3 = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet7, string3);
            if (m_GmstBackRadarInfo.bNoKeyLockDoor) {
                string4 = getString(R.string.lb_on);
            } else {
                string4 = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet34, string4);
            if (m_GmstBackRadarInfo.bNoKeyOpenDoor) {
                string5 = getString(R.string.lb_driver_door);
            } else {
                string5 = getString(R.string.lb_all_doors);
            }
            WgtSetText(R.id.ZhongkongSet35, string5);
            if (m_GmstBackRadarInfo.bSoundVolume) {
                string6 = getString(R.string.lbl_big);
            } else {
                string6 = getString(R.string.lbl_normal);
            }
            WgtSetText(R.id.ZhongkongSet36, string6);
            if (m_GmstBackRadarInfo.bEasyExitBoot) {
                string7 = getString(R.string.lb_button_on_the_door);
            } else {
                string7 = getString(R.string.lb_button_or_auto);
            }
            WgtSetText(R.id.ZhongkongSet37, string7);
            int i2 = m_GmstBackRadarInfo.bEasyExitSetup;
            if (i2 == 0) {
                string7 = getString(R.string.lb_off);
            } else if (i2 == 1) {
                string7 = getString(R.string.lb_joystick_or_wheel);
            } else if (i2 == 2) {
                string7 = getString(R.string.lb_all);
            }
            WgtSetText(R.id.ZhongkongSet38, string7);
            WgtSetText(R.id.ZhongkongSet26, m_GmstBackRadarInfo.bVolume + "");
            WgtSetText(R.id.ZhongkongSet27, (m_GmstBackRadarInfo.bFRBalance - 15) + "");
            WgtSetText(R.id.ZhongkongSet28, (m_GmstBackRadarInfo.bRLBalance - 15) + "");
            WgtSetText(R.id.ZhongkongSet29, (m_GmstBackRadarInfo.bBass - 12) + "");
            WgtSetText(R.id.ZhongkongSet30, (m_GmstBackRadarInfo.bMid - 12) + "");
            String string57 = (m_GmstBackRadarInfo.bTreble - 12) + "";
            WgtSetText(R.id.ZhongkongSet31, string57);
            int i3 = m_GmstBackRadarInfo.bSoundUseLocation;
            if (i3 == 0) {
                string57 = getString(R.string.lb_sound_normal);
            } else if (i3 == 1) {
                string57 = getString(R.string.lb_sound_driver);
            } else if (i3 == 2) {
                string57 = getString(R.string.lb_sound_rear_seat);
            } else if (i3 == 3) {
                string57 = getString(R.string.lb_sound_center);
            }
            WgtSetText(R.id.ZhongkongSet32, string57);
            if (m_GmstBackRadarInfo.bAutoVolumeSet) {
                string8 = getString(R.string.lb_on);
            } else {
                string8 = getString(R.string.lb_off);
            }
            WgtSetText(R.id.ZhongkongSet33, string8);
            return;
        }
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[0] == 0) {
            string9 = getString(R.string.lb_off);
        } else {
            string9 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet0, string9);
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            string9 = (m_stCarWarnVolVal.averageSpeed & 255) + "KM/H";
            WgtSetText(R.id.ZhongkongSet0, string9);
            Log.i(TAG, "m_stCarWarnVolVal.averageSpeed = " + m_stCarWarnVolVal.averageSpeed);
        }
        String str5 = TAG;
        Log.i(str5, "m_stZhongKongItemVal.byZhongKongItemVal = " + this.m_stZhongKongItemVal.byZhongKongItemVal[1]);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 0) {
            string9 = getString(R.string.lb_off);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 1) {
            string9 = "30 Seconds";
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 2) {
            string9 = "60 Seconds";
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[1] == 3) {
            string9 = "120 Seconds";
        }
        WgtSetText(R.id.ZhongkongSet1, string9);
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            String str6 = (m_stCarWarnVolVal.remainderRange & SupportMenu.USER_MASK) + "KM";
            Log.i(str5, "m_stCarWarnVolVal.averageSpeed = " + m_stCarWarnVolVal.remainderRange);
            WgtSetText(R.id.ZhongkongSet1, str6);
        }
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[2] == 0) {
            string10 = getString(R.string.lb_off);
        } else {
            string10 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet2, string10);
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            String str7 = ((m_stCarWarnVolVal.averageOil & 255) * 0.1f) + "L/100KM";
            if (m_stCarWarnVolVal.averageOil == 0) {
                str7 = "--.-L/100KM";
            } else if (m_stCarWarnVolVal.averageOil == 255) {
                str7 = "99.9L/100KM";
            }
            WgtSetText(R.id.ZhongkongSet2, str7);
        }
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[3] == 0) {
            string11 = getString(R.string.lb_off);
        } else {
            string11 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet3, string11);
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            string11 = (m_stCarWarnVolVal.m_iElapsedTimeHour & 255) + " h : " + (m_stCarWarnVolVal.m_iElapsedTimeMin & 255) + " m";
            WgtSetText(R.id.ZhongkongSet3, string11);
        }
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 0) {
            string11 = getString(R.string.lb_off);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 1) {
            string11 = getString(R.string.lb_driver_door);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[4] == 2) {
            string11 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.ZhongkongSet4, string11);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[5] == 0) {
            string12 = getString(R.string.lb_off);
        } else {
            string12 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet5, string12);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[6] == 0) {
            string13 = getString(R.string.lb_off);
        } else {
            string13 = this.mAirSupplierID == 12 ? "Flash Lights" : getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet6, string13);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 0) {
            string13 = getString(R.string.lbl_only_light);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 1) {
            string13 = getString(R.string.lbl_light_speaker);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 2) {
            string13 = getString(R.string.lbl_only_speaker);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[7] == 3) {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet7, string13);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[8] == 0) {
            string14 = getString(R.string.lb_driver_door);
        } else {
            string14 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.ZhongkongSet8, string14);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[9] == 0) {
            string15 = getString(R.string.lb_off);
        } else {
            string15 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet9, string15);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[10] == 0) {
            string16 = getString(R.string.lb_off);
        } else {
            string16 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet10, string16);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[11] == 0) {
            string17 = getString(R.string.lb_all_doors);
        } else {
            string17 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.ZhongkongSet11, string17);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[12] == 0) {
            string18 = getString(R.string.lb_off);
        } else {
            string18 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet12, string18);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[13] == 0) {
            string19 = getString(R.string.lb_off);
        } else {
            string19 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet13, string19);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[14] == 0) {
            string20 = getString(R.string.lb_off);
        } else {
            string20 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet14, string20);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[15] == 0) {
            string20 = getString(R.string.lbl_low);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[15] == 1) {
            string20 = getString(R.string.lbl_medium);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[15] == 2) {
            string20 = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet15, string20);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[16] == 0) {
            string20 = getString(R.string.lb_off);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[16] == 1) {
            string20 = getString(R.string.lbl_low_sentivity);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[16] == 2) {
            string20 = getString(R.string.lbl_hi_sentivity);
        }
        WgtSetText(R.id.ZhongkongSet16, string20);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[17] == 0) {
            string20 = getString(R.string.lbl_unified_set);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[17] == 1) {
            string20 = getString(R.string.lbl_partitioning_setup);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[17] == 2) {
            string20 = getString(R.string.lbl_last_setting);
        }
        WgtSetText(R.id.ZhongkongSet17, string20);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[18] == 0) {
            string21 = getString(R.string.lb_off);
        } else {
            string21 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet18, string21);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[19] == 0) {
            string22 = getString(R.string.lb_off);
        } else {
            string22 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet19, string22);
        if (this.mLogoType == 310 && this.mJunyueYear == 2) {
            int i4 = this.m_stZhongKongItemVal.byZhongKongItemVal[20];
            if (i4 == 1) {
                string23 = getString(R.string.lbl_driver_and_passenger);
            } else if (i4 == 2) {
                string23 = getString(R.string.lbl_driver);
            } else {
                string23 = getString(R.string.lb_off);
            }
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[20] == 0) {
            string23 = getString(R.string.lb_off);
        } else {
            string23 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet20, string23);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[21] == 0) {
            string23 = getString(R.string.lb_off);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[21] == 1) {
            string23 = getString(R.string.lb_on);
        } else if (this.m_stZhongKongItemVal.byZhongKongItemVal[21] == 2) {
            string23 = getString(R.string.lbl_last_setting);
        }
        WgtSetText(R.id.ZhongkongSet21, string23);
        switch (this.m_stZhongKongItemVal.byZhongKongItemVal[22]) {
            case 0:
                str = "Chinese";
                break;
            case 1:
                str = "English";
                break;
            case 2:
                str = "Deutsch";
                break;
            case 3:
                str = "Italiano";
                break;
            case 4:
                str = "Francais";
                break;
            case 5:
                str = "Svenska";
                break;
            case 6:
                str = "Espanol";
                break;
            case 7:
                str = "Nederlands";
                break;
            case 8:
                str = "Portugues";
                break;
            case 9:
                str = "Norsk";
                break;
            case 10:
                str = "Suomi";
                break;
            case 11:
                str = "Dansk";
                break;
            case 12:
                str = "Polski";
                break;
            case 13:
                str = "Turkce";
                break;
            case 14:
                str = "Arabic";
                break;
            case 15:
                str = "Pyccknn";
                break;
            default:
                str = "Chinese";
                break;
        }
        WgtSetText(R.id.ZhongkongSet25, str);
        if (this.m_stZhongKongItemVal.byZhongKongItemVal[23] == 0) {
            if (this.mAirSupplierID == 14 && (this.mCarType == 309 || this.mCarType == 310)) {
                string24 = getString(R.string.lbl_standard_brake);
            } else {
                string24 = getString(R.string.lbl_advanced_brake);
            }
        } else if (this.mAirSupplierID == 14 && (this.mCarType == 309 || this.mCarType == 310)) {
            string24 = getString(R.string.lbl_advanced_brake);
        } else {
            string24 = getString(R.string.lbl_standard_brake);
        }
        WgtSetText(R.id.ZhongkongSet26, string24);
        if (this.mAirSupplierID == 12) {
            if (m_GmstBackRadarInfo.iBackRadarOn == 1) {
                string25 = getString(R.string.lb_on);
            } else if (m_GmstBackRadarInfo.iBackRadarOn == 2) {
                string25 = getString(R.string.lbl_follow_stalls_open);
            } else {
                string25 = getString(R.string.lb_off);
            }
        } else if (m_GmstBackRadarInfo.bBackRadarSwitchOn) {
            string25 = getString(R.string.lb_on);
        } else {
            string25 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet22, string25);
        WgtSetText(R.id.ZhongkongSet23, this.m_stZhongKongItemVal.iVolVal + "");
        WgtSetText(R.id.ZhongkongSet24, m_stCarSpeedSignal.iSpeedVal + " km/h");
        if (this.bAnjiStarOnOff) {
            string26 = getString(R.string.lb_on);
        } else {
            string26 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAnji_Star, string26);
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            if (m_stCarWarnVolVal.m_iInstantaneousFuelConsumption_unit == 1) {
                str2 = ((m_stCarWarnVolVal.m_iInstantaneousFuelConsumption & SupportMenu.USER_MASK) * 0.1f) + " L/100KM";
            } else {
                str2 = ((m_stCarWarnVolVal.m_iInstantaneousFuelConsumption & SupportMenu.USER_MASK) * 0.1f) + " L/H";
            }
            WgtSetText(R.id.KePaQi_ZhongkongSet0, str2);
            WgtSetText(R.id.KePaQi_ZhongkongSet1, (m_stCarWarnVolVal.m_iCurrentMileage & SupportMenu.USER_MASK) + " KM");
            WgtSetText(R.id.KePaQi_ZhongkongSet2, m_stCarWarnVolVal.m_iEngineCoolantTemperature + " ℃");
            WgtSetText(R.id.KePaQi_ZhongkongSet3, m_stCarWarnVolVal.m_iBatteryCapacity + " %");
            WgtSetText(R.id.KePaQi_ZhongkongSet4, m_stCarWarnVolVal.m_iThrottlePercentage + " %");
            WgtSetText(R.id.KePaQi_ZhongkongSet5, m_stCarWarnVolVal.m_iRearDriveRatio + " %");
            WgtSetText(R.id.KePaQi_ZhongkongSet6, m_stCarWarnVolVal.m_iOilLevel + " %");
        }
        if (m_GmstBackRadarInfo.bAutoHoming) {
            string27 = getString(R.string.lb_on);
        } else {
            string27 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet39, string27);
        if (this.mLogoType == 310 && this.mJunyueYear == 2) {
            int i5 = m_GmstBackRadarInfo.bReverseTiltMirror;
            if (i5 == 1) {
                string28 = getString(R.string.lbl_driver_and_passenger);
            } else if (i5 == 2) {
                string28 = getString(R.string.lbl_driver);
            } else if (i5 == 3) {
                string28 = getString(R.string.lbl_passenger);
            } else {
                string28 = getString(R.string.lb_off);
            }
        } else if (m_GmstBackRadarInfo.bBackcarMirror) {
            string28 = getString(R.string.lb_on);
        } else {
            string28 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet40, string28);
        if (m_GmstBackRadarInfo.bAutoKeyDiscren) {
            string29 = getString(R.string.lb_on);
        } else {
            string29 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet41, string29);
        if (m_GmstBackRadarInfo.bFoldMirror) {
            string30 = getString(R.string.lb_on);
        } else {
            string30 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet42, string30);
        if (m_GmstBackRadarInfo.bRemoteStartAutoSeatCold) {
            string31 = getString(R.string.lb_on);
        } else {
            string31 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet43, string31);
        int i6 = m_GmstBackRadarInfo.bSmartNearLockSetting;
        if (i6 == 0) {
            string31 = getString(R.string.lb_off);
        } else if (i6 == 1) {
            string31 = getString(R.string.lb_on);
        } else if (i6 == 2) {
            string31 = getString(R.string.lbl_speaker_when_open_lock);
        }
        WgtSetText(R.id.ZhongkongSet44, string31);
        int i7 = m_GmstBackRadarInfo.iRemoteStartAutoSeatCold;
        if (i7 == 1) {
            string32 = getString(R.string.lbl_driver_and_passenger);
        } else if (i7 == 2) {
            string32 = getString(R.string.lbl_driver);
        } else {
            string32 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet45, string32);
        int i8 = m_GmstBackRadarInfo.bCallMemory;
        if (i8 == 1) {
            string33 = getString(R.string.lbl_open_when_the_driver_door_opens);
        } else if (i8 == 2) {
            string33 = getString(R.string.lbl_open_up);
        } else {
            string33 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet46, string33);
        if (this.mCustomerType == 13 && this.mLogoType == 310 && this.mJunyueYear == 2) {
            try {
                mainVolval = (this.mApp == null || this.mApp.getEvtService() == null) ? (byte) 0 : this.mApp.getEvtService().getMainVolval();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            Log.i(TAG, "OnRefreshCarSetInofo:volume ==  " + ((int) mainVolval));
            string34 = ((int) mainVolval) + "";
            WgtSetText(R.id.ZhongkongSet47, string34);
        } else {
            string34 = m_GmstBackRadarInfo.bCarVolume + "";
            WgtSetText(R.id.ZhongkongSet47, string34);
        }
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iAutoSeatHeat == 1) {
                string34 = getString(R.string.lb_on);
            } else if (this.m_stZhongKongItemVal.iAutoSeatHeat == 0) {
                string34 = getString(R.string.lb_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet48, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iRemoteRelockDoor == 1) {
                string34 = getString(R.string.lb_on);
            } else if (this.m_stZhongKongItemVal.iRemoteRelockDoor == 0) {
                string34 = getString(R.string.lb_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet49, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iAutoCollisionPreventionPreparation == 0) {
                string34 = getString(R.string.lbl_close);
            } else if (this.m_stZhongKongItemVal.iAutoCollisionPreventionPreparation == 1) {
                string34 = getString(R.string.lbl_warning);
            } else if (this.m_stZhongKongItemVal.iAutoCollisionPreventionPreparation == 2) {
                string34 = getString(R.string.lbl_brake_and_warning);
            }
        }
        WgtSetText(R.id.ZhongkongSet50, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.bCarStatusNotification) {
                string34 = getString(R.string.lbl_on);
            } else {
                string34 = getString(R.string.lbl_close);
            }
        }
        WgtSetText(R.id.ZhongkongSet51, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iFrontPedestrianDetection == 0) {
                string34 = getString(R.string.lbl_close);
            } else if (this.m_stZhongKongItemVal.iFrontPedestrianDetection == 1) {
                string34 = getString(R.string.lbl_warning);
            } else if (this.m_stZhongKongItemVal.iFrontPedestrianDetection == 2) {
                string34 = getString(R.string.lbl_brake_and_warning);
            }
        }
        WgtSetText(R.id.ZhongkongSet52, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iCallMemory == 1) {
                string34 = getString(R.string.lbl_on);
            } else if (this.m_stZhongKongItemVal.iCallMemory == 0) {
                string34 = getString(R.string.lbl_close);
            }
        }
        WgtSetText(R.id.ZhongkongSet53, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iEasyExitSeats == 1) {
                string34 = getString(R.string.lbl_on);
            } else if (this.m_stZhongKongItemVal.iEasyExitSeats == 0) {
                string34 = getString(R.string.lbl_close);
            }
        }
        WgtSetText(R.id.ZhongkongSet54, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iAutoParkBrake == 0) {
                string34 = getString(R.string.lbl_long_term_automatic_parking_brake);
            } else if (this.m_stZhongKongItemVal.iAutoParkBrake == 1) {
                string34 = getString(R.string.lbl_short_term_automatic_parking_brake);
            }
        }
        WgtSetText(R.id.ZhongkongSet55, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.bReverseAssistMirror) {
                string34 = getString(R.string.lbl_on);
            } else {
                string34 = getString(R.string.lbl_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet56, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.bEasyExitDriverKey) {
                string34 = getString(R.string.lbl_on);
            } else {
                string34 = getString(R.string.lbl_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet57, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.bSeatMemoOn) {
                string34 = getString(R.string.lbl_on);
            } else {
                string34 = getString(R.string.lbl_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet58, string34);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.bSeatMemoOff) {
                string34 = getString(R.string.lbl_on);
            } else {
                string34 = getString(R.string.lbl_off);
            }
        }
        WgtSetText(R.id.ZhongkongSet59, string34);
        if (this.mAirSupplierID == 12) {
            if (this.m_stZhongKongItemVal.iAutoLockOffCar == 0) {
                string34 = getString(R.string.lb_off);
            } else if (this.m_stZhongKongItemVal.iAutoLockOffCar == 1) {
                string34 = "With Horn Chirp";
            } else if (this.m_stZhongKongItemVal.iAutoLockOffCar == 2) {
                string34 = getString(R.string.lb_on);
            }
        } else if (this.m_stZhongKongItemVal.iAutoLockOffCar == 0) {
            string34 = getString(R.string.lb_off);
        } else if (this.m_stZhongKongItemVal.iAutoLockOffCar == 1) {
            string34 = getString(R.string.lb_on);
        } else if (this.m_stZhongKongItemVal.iAutoLockOffCar == 2) {
            string34 = getString(R.string.lb_beep_s_enable);
        }
        WgtSetText(R.id.TvAutoLockOffCar, string34);
        if (this.mProvider != null ? this.mProvider.getRecordBoolean(SysProviderOpt.SYS_MALIBU_XL_ZHONG, false) : false) {
            string35 = getString(R.string.lb_on);
        } else {
            string35 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMalibu_Zhong, string35);
        int i9 = m_GmstBackRadarInfo.iMode;
        if (i9 == 0) {
            str3 = "MEDIA OFF";
        } else if (i9 == 1) {
            str3 = "RADIO";
        } else if (i9 != 2) {
            str3 = i9 != 3 ? "OTHERS" : "AUX";
        } else {
            str3 = "CD";
        }
        WgtSetText(R.id.tvMode, str3);
        if ((m_GmstBackRadarInfo.iCurNum & 255) == 255) {
            str4 = getString(R.string.lbl_current_track) + "--";
        } else {
            str4 = getString(R.string.lbl_current_track) + (m_GmstBackRadarInfo.iCurNum & 255);
        }
        WgtSetText(R.id.tvCurNum, str4);
        if (this.sbTime.length() > 0) {
            StringBuffer stringBuffer = this.sbTime;
            stringBuffer.delete(0, stringBuffer.length());
        }
        if ((m_GmstBackRadarInfo.iCurMin & 255) == 255) {
            this.sbTime.append("--");
        } else if ((m_GmstBackRadarInfo.iCurMin & 255) < 10) {
            this.sbTime.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            this.sbTime.append(m_GmstBackRadarInfo.iCurMin & 255);
        } else {
            this.sbTime.append(m_GmstBackRadarInfo.iCurMin & 255);
        }
        this.sbTime.append(":");
        if ((m_GmstBackRadarInfo.iCurSec & 255) == 255) {
            this.sbTime.append("--");
        } else if ((m_GmstBackRadarInfo.iCurSec & 255) < 10) {
            this.sbTime.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            this.sbTime.append(255 & m_GmstBackRadarInfo.iCurSec);
        } else {
            this.sbTime.append(255 & m_GmstBackRadarInfo.iCurSec);
        }
        WgtSetText(R.id.tvTime, this.sbTime.toString());
        if (this.m_stZhongKongItemVal.iAutomatic_wiper_setting == 1) {
            string36 = getString(R.string.lb_on);
        } else {
            string36 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutomatic_wiper_set, string36);
        if (this.m_stZhongKongItemVal.iFlank_blind_zone_alarm == 1) {
            string37 = getString(R.string.lb_on);
        } else {
            string37 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFlank_blind_zone_alarm, string37);
        WgtSetText(R.id.TvLeftRightHandTraffic, this.m_stZhongKongItemVal.bLeftRightHandTraffic ? "Right-Hand Traffic" : "Left-Hand Traffic");
        WgtSetText(R.id.TvAdaptiveForwardLighting, this.m_stZhongKongItemVal.bAdaptiveForwardLighting ? "Intelligent Distrbution" : "Corner and Bend Lighting");
        if (this.m_stZhongKongItemVal.bAutoMirrorFolding) {
            string38 = getString(R.string.lb_on);
        } else {
            string38 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoMirrorFolding, string38);
        if (this.m_stZhongKongItemVal.bReverseTiltMirror) {
            string39 = getString(R.string.lb_on);
        } else {
            string39 = getString(R.string.lb_off);
        }
        if ((this.mLogoType == 220 && this.mAirSupplierID == 12) || (this.mAirSupplierID == 14 && (this.mCarType == 309 || this.mCarType == 310))) {
            int i10 = this.m_stZhongKongItemVal.iReverseTiltMirror;
            if (i10 == 1) {
                string39 = getString(R.string.lbl_driver_and_passenger);
            } else if (i10 == 2) {
                string39 = getString(R.string.lbl_driver);
            } else if (i10 == 3) {
                string39 = getString(R.string.lbl_passenger);
            } else {
                string39 = getString(R.string.lb_off);
            }
        }
        WgtSetText(R.id.TvReverseTiltMirror, string39);
        if (this.m_stZhongKongItemVal.bEasyExitDriverSeat) {
            string40 = getString(R.string.lb_on);
        } else {
            string40 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvEasyExitDriverSeat, string40);
        if (this.m_stZhongKongItemVal.bAutoMemoryRecall) {
            string41 = getString(R.string.lb_on);
        } else {
            string41 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoMemoryRecall, string41);
        if (this.m_stZhongKongItemVal.bRearSeatReminder) {
            string42 = getString(R.string.lb_on);
        } else {
            string42 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearSeatReminder, string42);
        if (this.m_stZhongKongItemVal.bRemoteWindowControl) {
            string43 = getString(R.string.lb_on);
        } else {
            string43 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRemoteWindowControl, string43);
        if (this.m_stZhongKongItemVal.iHandsFreeLiftgateControl == 1) {
            string44 = "On-open and close";
        } else {
            string44 = this.m_stZhongKongItemVal.iHandsFreeLiftgateControl == 2 ? "On-open only" : getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHandsFreeLiftgateControl, string44);
        if (this.mAirSupplierID == 14 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            if (this.m_stZhongKongItemVal.iMovement_steering == 1) {
                string56 = getString(R.string.lbl_on);
            } else {
                string56 = getString(R.string.lbl_off);
            }
            WgtSetText(R.id.TvMovement_steering, string56);
        }
        if (this.m_stZhongKongItemVal.iAdaptiveHeadlight == 1) {
            string45 = getString(R.string.lbl_corners_and_corners);
        } else if (this.m_stZhongKongItemVal.iAdaptiveHeadlight == 2) {
            string45 = getString(R.string.lbl_intelligent_lighting);
        } else {
            string45 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAdaptiveHeadlight, string45);
        if (this.m_stZhongKongItemVal.iMovement_steering == 1) {
            string46 = getString(R.string.lb_on);
        } else {
            string46 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMovement_steering, string46);
        if (this.m_stZhongKongItemVal.iRear_vehicle_passes_warning == 1) {
            string47 = getString(R.string.lb_on);
        } else {
            string47 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRear_vehicle_passes_warning, string47);
        if (this.m_stZhongKongItemVal.iLane_change_warning == 1) {
            string48 = getString(R.string.lb_on);
        } else {
            string48 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLane_change_warning, string48);
        WgtSetText(R.id.TvAlertType, this.m_stZhongKongItemVal.iAlertType == 1 ? "Safety Alert Seat" : "Beeps");
        if (this.m_stZhongKongItemVal.iForwardCollisionSystem == 1) {
            string49 = "Alert";
        } else {
            string49 = this.m_stZhongKongItemVal.iForwardCollisionSystem == 2 ? "Alert and Brake" : getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvForwardCollisionSystem, string49);
        WgtSetText(R.id.TvRemoteClimate, this.m_stZhongKongItemVal.iRemoteClimate == 1 ? "Last Setting" : "Auto");
        if (this.m_stZhongKongItemVal.iRemoteRealClimate == 1) {
            string50 = "Dual";
        } else {
            string50 = this.m_stZhongKongItemVal.iRemoteRealClimate == 2 ? "Last Setting" : getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRemoteRealClimate, string50);
        if (this.m_stZhongKongItemVal.iRemoteStartAutoCoolSeats == 1) {
            string51 = getString(R.string.lb_on);
        } else {
            string51 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRemoteStartAutoCoolSeats, string51);
        if (this.m_stZhongKongItemVal.iRemoteStartAutoHeatSeats == 1) {
            string52 = getString(R.string.lb_on);
        } else {
            string52 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRemoteStartAutoHeatSeats, string52);
        if (this.m_stZhongKongItemVal.iTemperatureUnit == 1) {
            string53 = getString(R.string.lbl_china_degrees);
        } else {
            string53 = getString(R.string.lbl_celsius);
        }
        WgtSetText(R.id.TvTemperatureUnit, string53);
        if (this.m_stZhongKongItemVal.iElevatedIdle == 1) {
            string54 = getString(R.string.lb_on);
        } else {
            string54 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvElevatedIdle, string54);
        if (this.m_stZhongKongItemVal.iAdaptiveCruiseStartAlert == 1) {
            string55 = getString(R.string.lb_on);
        } else {
            string55 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAdaptiveCruiseStartAlert, string55);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 21 && ((this.mCarType == 8 || this.mCarType == 7) && this.mCarYear == 0)) {
            return;
        }
        this.m_stZhongKongItemVal = GMCanService.GetstZhongKongItemVal();
        m_stBasicInfo = GMCanService.GetStCarSetItem();
        m_stCarWarnVolVal = GMCanService.GetWranVolValInfoItem();
        m_GmstBackRadarInfo = GMCanService.GetstBackRadarInfo();
        m_stCarSpeedSignal = GMCanService.GetstCarSpeedSignal();
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        if (this.mAirSupplierID == 12) {
            byte[] bArr = {-112, 1, 51};
            bArr[2] = byItem;
            SendCmdLstToCanbus(bArr);
        } else {
            byte[] bArr2 = {-112, 2, 51, 1};
            bArr2[2] = byItem;
            bArr2[3] = byCmd;
            SendCmdLstToCanbus(bArr2);
        }
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void sendQToCanKePaQi(byte byItem) {
        byte[] bArr = {-112, 1, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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
            if (Build.VERSION.SDK_INT >= 25) {
                int i4 = this.iCadillacCarType;
                if ((i4 == 3 || i4 == 4 || i4 == 5) && (this.mLogoType == 7 || this.mLogoType == 8)) {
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
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:398:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:403:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:404:0x091d  */
    /* JADX WARN: Code duplicated, block: B:405:0x093b  */
    /* JADX WARN: Code duplicated, block: B:406:0x0959  */
    /* JADX WARN: Code duplicated, block: B:672:0x0ec3  */
    /* JADX WARN: Code duplicated, block: B:675:0x0ed6  */
    /* JADX WARN: Code duplicated, block: B:677:0x0edf  */
    /* JADX WARN: Code duplicated, block: B:680:0x0ef2  */
    /* JADX WARN: Code duplicated, block: B:702:0x0f6b  */
    /* JADX WARN: Code duplicated, block: B:705:0x0f7e  */
    /* JADX WARN: Code duplicated, block: B:707:0x0f87  */
    /* JADX WARN: Code duplicated, block: B:717:0x0fb2  */
    /* JADX WARN: Code duplicated, block: B:726:0x0fd9  */
    /* JADX WARN: Code duplicated, block: B:728:0x0fdf  */
    /* JADX WARN: Code duplicated, block: B:734:0x0ff0  */
    /* JADX WARN: Code duplicated, block: B:755:0x106a  */
    /* JADX WARN: Code duplicated, block: B:762:0x108d  */
    /* JADX WARN: Code duplicated, block: B:765:0x1096  */
    /* JADX WARN: Code duplicated, block: B:768:0x10a7  */
    /* JADX WARN: Code duplicated, block: B:781:0x10c9  */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0c9e, code lost:
    
        r0 = 1;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r18) {
        /*
            Method dump skipped, instruction units count: 6774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.szchoiceway.canbus.GMOld.FragmentGMCarSet.onClick(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
        } catch (Exception e) {
            Log.e(TAG, "startConnectService error " + e.toString());
        }
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }
}
