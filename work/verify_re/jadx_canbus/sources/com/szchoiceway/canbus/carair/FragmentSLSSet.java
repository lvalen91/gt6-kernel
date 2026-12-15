package com.szchoiceway.canbus.carair;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSLSSet extends FragmentCanBase implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    public static final String TAG = "FragmentSLSSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private int mCurPageViewRes = 0;
    private boolean mDoorAutoUnlockOnOff = false;
    private boolean mNotKeyUnlockOnOff = false;
    private boolean mLockedAllDoorOnOff = false;
    private boolean mOutsideLightDelayOnOff = false;
    private boolean mRemoteStartOnOff = false;
    private boolean mUserSetOnOff = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.carair.FragmentSLSSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSLSSet.this.GetstBasicInfoInfo();
            FragmentSLSSet.this.refreshUserSet();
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
        this.mHandler.removeCallbacksAndMessages(null);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.carair.FragmentSLSSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSLSSet.TAG, "Thread run");
                    FragmentSLSSet.this.registerReceiver();
                }
            }).start();
            this.mInitVar = false;
        }
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_sls_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.RdbtnLockAndUnLock, R.id.RdbtnRemoteCtrl, R.id.RdbtnLightAndHorn, R.id.RdbtnUserSpecSet, R.id.RdbtnDriverPlace, R.id.btnEditGreetings};
        for (int i = 0; i < 6; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.ChkLightTwinkle, R.id.ChkRemoteStart, R.id.ChkRemoteSeateCtrl, R.id.ChkTwinkleWhenLocked, R.id.ChkLightOnWhenUnlocked, R.id.ChkTrumpetShortWhenUnlocked, R.id.ChkSndWaringWhenKeyInCar, R.id.ChkCoDriverLocked, R.id.ChkRemoteAirCtrl, R.id.ChkOutsideLightDelayOnOff, R.id.ChkRemoteRWnd, R.id.ChkPowerOnCallDvrPos, R.id.ChkRemoteCallDvrPos, R.id.ChkAutoClearDvrPos, R.id.ChkAutoClearWheelPos, R.id.ChkDoorAutoUnlockSwitch, R.id.ChkNotKeyUnlockSwitch, R.id.ChkLockedAllDoor};
        for (int i2 = 0; i2 < 18; i2++) {
            View viewFindViewById2 = view.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        int[] iArr3 = {R.id.RGroupUserSetItem, R.id.RGroupOutsideLightDelayOnOff, R.id.RGroupDriverSet, R.id.RGroupFailureAlarmVol, R.id.RGroupAutoUnlock, R.id.RGroupSndChannel, R.id.RGroupGreetings, R.id.RGroupLanguageSet};
        for (int i3 = 0; i3 < 8; i3++) {
            RadioGroup radioGroup = (RadioGroup) view.findViewById(iArr3[i3]);
            if (radioGroup != null) {
                radioGroup.setOnCheckedChangeListener(this);
            }
        }
        int[] iArr4 = {R.id.RdBtnSetChinese, R.id.RdBtnSetEnglish, R.id.RdBtnSetDriver2, R.id.RdBtnSetDriver1, R.id.RdbtnLoundVol, R.id.RdbtnNormalVol, R.id.RdBtnStandardGreetings, R.id.RdBtnUserGreetings, R.id.RdBtnEffectRear, R.id.RdBtnEffectDriver, R.id.RdBtnEffectCtrpt, R.id.RdBtnEffectNormal, R.id.RdBtnFRCSndChannel, R.id.RdBtnLRSndChannel, R.id.RdbtnLockedWhenCloseAll, R.id.RdbtnDelayLocked, R.id.RdbtnOpenDoorUnlockSelf, R.id.RdbtnOpenDoorUnlockAll, R.id.RdbtnUnlockAllDoorWhenStop, R.id.RdbtnUnlockDriverDoorWhenStop, R.id.RdbtnUnlockAllDoorWhenAccOff, R.id.RdbtnUnlockDriverDoorWhenAccOff, R.id.RdbtnDelay4Min, R.id.RdbtnDelay3Min, R.id.RdbtnDelay2Min, R.id.RdbtnDelay90Sec, R.id.RdbtnDelay30Sec, R.id.RdbtnDelay15Sec, R.id.RdbtnDelay5Sec};
        for (int i4 = 0; i4 < 29; i4++) {
            try {
                View viewFindViewById3 = view.findViewById(iArr4[i4]);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(this);
                }
            } catch (Exception unused) {
            }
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

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                Log.i(FragmentSLSSet.TAG, "****CAN_CAR_DATA_INFO_EVT****");
                FragmentSLSSet.this.mHandler.sendEmptyMessageDelayed(4096, 0L);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = CarSLSConsole.GetstBasicInfo();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            OnChkClick(v);
        }
        int id = v.getId();
        switch (id) {
            case R.id.RdBtnSetChinese /* -1609955962 */:
                sendUserSpecKey(3);
                break;
            case R.id.RdBtnSetEnglish /* -1609955959 */:
                sendUserSpecKey(4);
                break;
            case R.id.RdBtnStandardGreetings /* -1609955957 */:
                sendUserSpecKey(39);
                break;
            case R.id.RdBtnUserGreetings /* -1609955954 */:
                sendUserSpecKey(38);
                break;
            case R.id.btnEditGreetings /* -1609954837 */:
                EventUtils.startActivityIfNotRuning(getContext(), "com.android.atslcarconsole", "com.android.atslcarconsole.GreetingActivity");
                break;
            default:
                switch (id) {
                    case R.id.RdbtnDelay15Sec /* -1609955950 */:
                        sendUserSpecKey(31);
                        break;
                    case R.id.RdbtnDelay2Min /* -1609955949 */:
                        sendUserSpecKey(34);
                        break;
                    case R.id.RdbtnDelay30Sec /* -1609955948 */:
                        sendUserSpecKey(32);
                        break;
                    case R.id.RdbtnDelay3Min /* -1609955947 */:
                        sendUserSpecKey(35);
                        break;
                    case R.id.RdbtnDelay4Min /* -1609955946 */:
                        sendUserSpecKey(36);
                        break;
                    case R.id.RdbtnDelay5Sec /* -1609955945 */:
                        sendUserSpecKey(29);
                        break;
                    case R.id.RdbtnDelay90Sec /* -1609955944 */:
                        sendUserSpecKey(33);
                        break;
                    case R.id.RdbtnDelayLocked /* -1609955943 */:
                        sendUserSpecKey(15);
                        break;
                    default:
                        switch (id) {
                            case R.id.RdbtnLockedWhenCloseAll /* -1609955939 */:
                                sendUserSpecKey(16);
                                break;
                            case R.id.RdbtnLoundVol /* -1609955938 */:
                                sendUserSpecKey(41);
                                break;
                            case R.id.RdbtnNormalVol /* -1609955937 */:
                                sendUserSpecKey(40);
                                break;
                            case R.id.RdbtnOpenDoorUnlockAll /* -1609955936 */:
                                sendUserSpecKey(12);
                                break;
                            case R.id.RdbtnOpenDoorUnlockSelf /* -1609955935 */:
                                sendUserSpecKey(13);
                                break;
                            default:
                                switch (id) {
                                    case R.id.RdbtnUnlockAllDoorWhenAccOff /* -1609955933 */:
                                        sendUserSpecKey(8);
                                        break;
                                    case R.id.RdbtnUnlockAllDoorWhenStop /* -1609955932 */:
                                        sendUserSpecKey(10);
                                        break;
                                    case R.id.RdbtnUnlockDriverDoorWhenAccOff /* -1609955931 */:
                                        sendUserSpecKey(7);
                                        break;
                                    case R.id.RdbtnUnlockDriverDoorWhenStop /* -1609955930 */:
                                        sendUserSpecKey(9);
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    private void OnChkClick(View v) {
        CheckBox checkBox = (CheckBox) v;
        checkBox.setChecked(!checkBox.isChecked());
        int id = v.getId();
        if (id == R.id.ChkPowerOnCallDvrPos) {
            sendUserSpecKey(44);
            return;
        }
        if (id == R.id.RdBtnStandardGreetings) {
            sendUserSpecKey(39);
            return;
        }
        if (id != R.id.RdBtnUserGreetings) {
            switch (id) {
                case R.id.ChkAutoClearDvrPos /* -1609956323 */:
                    sendUserSpecKey(46);
                    break;
                case R.id.ChkAutoClearWheelPos /* -1609956322 */:
                    sendUserSpecKey(47);
                    break;
                default:
                    switch (id) {
                        case R.id.ChkCoDriverLocked /* -1609956319 */:
                            sendUserSpecKey(42);
                            break;
                        case R.id.ChkDoorAutoUnlockSwitch /* -1609956318 */:
                            this.mDoorAutoUnlockOnOff = !this.mDoorAutoUnlockOnOff;
                            sendUserSpecKey(6);
                            checkBox.setChecked(this.mDoorAutoUnlockOnOff);
                            refreshUserSet(true);
                            break;
                        default:
                            switch (id) {
                                case R.id.ChkLightOnWhenUnlocked /* -1609956307 */:
                                    sendUserSpecKey(25);
                                    break;
                                case R.id.ChkLightTwinkle /* -1609956306 */:
                                    sendUserSpecKey(23);
                                    break;
                                case R.id.ChkLockedAllDoor /* -1609956305 */:
                                    this.mLockedAllDoorOnOff = !this.mLockedAllDoorOnOff;
                                    sendUserSpecKey(14);
                                    checkBox.setChecked(this.mLockedAllDoorOnOff);
                                    refreshUserSet(true);
                                    break;
                                case R.id.ChkNotKeyUnlockSwitch /* -1609956304 */:
                                    this.mNotKeyUnlockOnOff = !this.mNotKeyUnlockOnOff;
                                    sendUserSpecKey(11);
                                    checkBox.setChecked(this.mNotKeyUnlockOnOff);
                                    refreshUserSet(true);
                                    break;
                                case R.id.ChkOutsideLightDelayOnOff /* -1609956303 */:
                                    this.mOutsideLightDelayOnOff = !this.mOutsideLightDelayOnOff;
                                    sendUserSpecKey(28);
                                    checkBox.setChecked(this.mOutsideLightDelayOnOff);
                                    refreshUserSet(true);
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.ChkRemoteAirCtrl /* -1609956297 */:
                                            sendUserSpecKey(19);
                                            break;
                                        case R.id.ChkRemoteCallDvrPos /* -1609956296 */:
                                            sendUserSpecKey(45);
                                            break;
                                        case R.id.ChkRemoteRWnd /* -1609956295 */:
                                            sendUserSpecKey(21);
                                            break;
                                        case R.id.ChkRemoteSeateCtrl /* -1609956294 */:
                                            sendUserSpecKey(20);
                                            break;
                                        case R.id.ChkRemoteStart /* -1609956293 */:
                                            this.mRemoteStartOnOff = !this.mRemoteStartOnOff;
                                            sendUserSpecKey(18);
                                            checkBox.setChecked(this.mRemoteStartOnOff);
                                            refreshUserSet(true);
                                            break;
                                        case R.id.ChkSndWaringWhenKeyInCar /* -1609956292 */:
                                            sendUserSpecKey(27);
                                            break;
                                        case R.id.ChkTrumpetShortWhenUnlocked /* -1609956291 */:
                                            sendUserSpecKey(26);
                                            break;
                                        case R.id.ChkTwinkleWhenLocked /* -1609956290 */:
                                            sendUserSpecKey(24);
                                            break;
                                        default:
                                            switch (id) {
                                                case R.id.RdBtnSetChinese /* -1609955962 */:
                                                    sendUserSpecKey(3);
                                                    break;
                                                case R.id.RdBtnSetDriver1 /* -1609955961 */:
                                                    sendUserSpecKey(1);
                                                    break;
                                                case R.id.RdBtnSetDriver2 /* -1609955960 */:
                                                    sendUserSpecKey(2);
                                                    break;
                                                case R.id.RdBtnSetEnglish /* -1609955959 */:
                                                    sendUserSpecKey(4);
                                                    break;
                                                default:
                                                    switch (id) {
                                                        case R.id.RdbtnDelay15Sec /* -1609955950 */:
                                                            sendUserSpecKey(31);
                                                            break;
                                                        case R.id.RdbtnDelay2Min /* -1609955949 */:
                                                            sendUserSpecKey(34);
                                                            break;
                                                        case R.id.RdbtnDelay30Sec /* -1609955948 */:
                                                            sendUserSpecKey(32);
                                                            break;
                                                        case R.id.RdbtnDelay3Min /* -1609955947 */:
                                                            sendUserSpecKey(35);
                                                            break;
                                                        case R.id.RdbtnDelay4Min /* -1609955946 */:
                                                            sendUserSpecKey(36);
                                                            break;
                                                        case R.id.RdbtnDelay5Sec /* -1609955945 */:
                                                            sendUserSpecKey(29);
                                                            break;
                                                        case R.id.RdbtnDelay90Sec /* -1609955944 */:
                                                            sendUserSpecKey(33);
                                                            break;
                                                        case R.id.RdbtnDelayLocked /* -1609955943 */:
                                                            sendUserSpecKey(15);
                                                            break;
                                                        default:
                                                            switch (id) {
                                                                case R.id.RdbtnLockedWhenCloseAll /* -1609955939 */:
                                                                    sendUserSpecKey(16);
                                                                    break;
                                                                case R.id.RdbtnLoundVol /* -1609955938 */:
                                                                    sendUserSpecKey(41);
                                                                    break;
                                                                case R.id.RdbtnNormalVol /* -1609955937 */:
                                                                    sendUserSpecKey(40);
                                                                    break;
                                                                case R.id.RdbtnOpenDoorUnlockAll /* -1609955936 */:
                                                                    sendUserSpecKey(12);
                                                                    break;
                                                                case R.id.RdbtnOpenDoorUnlockSelf /* -1609955935 */:
                                                                    sendUserSpecKey(13);
                                                                    break;
                                                                default:
                                                                    switch (id) {
                                                                        case R.id.RdbtnUnlockAllDoorWhenAccOff /* -1609955933 */:
                                                                            sendUserSpecKey(8);
                                                                            break;
                                                                        case R.id.RdbtnUnlockAllDoorWhenStop /* -1609955932 */:
                                                                            sendUserSpecKey(10);
                                                                            break;
                                                                        case R.id.RdbtnUnlockDriverDoorWhenAccOff /* -1609955931 */:
                                                                            sendUserSpecKey(7);
                                                                            break;
                                                                        case R.id.RdbtnUnlockDriverDoorWhenStop /* -1609955930 */:
                                                                            sendUserSpecKey(9);
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendUserSpecKey(38);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId == R.id.RdbtnRemoteCtrl) {
            sendUserSpecKey(17);
            gotoPage(R.layout.item_sls_remote_ctrl);
        }
        if (checkedId == R.id.RdbtnUserSpecSet) {
            sendUserSpecKey(37);
            gotoPage(R.layout.item_sls_user_set);
            return;
        }
        switch (checkedId) {
            case R.id.RdbtnDriverPlace /* -1609955942 */:
                sendUserSpecKey(43);
                gotoPage(R.layout.item_sls_driver_seat);
                break;
            case R.id.RdbtnLightAndHorn /* -1609955941 */:
                sendUserSpecKey(22);
                gotoPage(R.layout.item_sls_light_horn);
                break;
            case R.id.RdbtnLockAndUnLock /* -1609955940 */:
                sendUserSpecKey(5);
                gotoPage(R.layout.item_sls_lock_unlock);
                break;
        }
    }

    private void gotoPage(int resLayout) {
        if (this.mView == null || getActivity() == null || this.mCurPageViewRes == resLayout) {
            return;
        }
        this.mCurPageViewRes = resLayout;
        View viewFindViewById = this.mView.findViewById(R.id.itemLockUnlock);
        View viewFindViewById2 = this.mView.findViewById(R.id.itemRemoteCtrl);
        View viewFindViewById3 = this.mView.findViewById(R.id.itemLightHorn);
        View viewFindViewById4 = this.mView.findViewById(R.id.itemUserSet);
        View viewFindViewById5 = this.mView.findViewById(R.id.itemDriverSeat);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(8);
        }
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(8);
        }
        if (this.mCurPageViewRes == R.layout.item_sls_lock_unlock && viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.mCurPageViewRes == R.layout.item_sls_remote_ctrl && viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (this.mCurPageViewRes == R.layout.item_sls_light_horn && viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        if (this.mCurPageViewRes == R.layout.item_sls_user_set && viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
        }
        if (this.mCurPageViewRes != R.layout.item_sls_driver_seat || viewFindViewById5 == null) {
            return;
        }
        viewFindViewById5.setVisibility(0);
    }

    void refreshUserSet() {
        refreshUserSet(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void refreshUserSet(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (m_stBasicInfo.mUserData == null || m_stBasicInfo.mUserData.length < 8 || this.mView == null || getActivity() == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.RdBtnSetDriver1);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.RdBtnSetDriver2);
        int i = m_stBasicInfo.mUserData[0] & 255;
        if (i == 0) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
        } else if (i == 1) {
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
        }
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.RdBtnSetEnglish);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.RdBtnSetChinese);
        if ((m_stBasicInfo.mUserData[1] & 2) > 0) {
            if (checkBox4 != null) {
                checkBox4.setChecked(true);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
        } else {
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(true);
            }
        }
        if (this.mCurPageViewRes == R.layout.item_sls_lock_unlock) {
            CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.ChkDoorAutoUnlockSwitch);
            CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.RdbtnUnlockDriverDoorWhenAccOff);
            CheckBox checkBox7 = (CheckBox) this.mView.findViewById(R.id.RdbtnUnlockAllDoorWhenAccOff);
            CheckBox checkBox8 = (CheckBox) this.mView.findViewById(R.id.RdbtnUnlockDriverDoorWhenStop);
            CheckBox checkBox9 = (CheckBox) this.mView.findViewById(R.id.RdbtnUnlockAllDoorWhenStop);
            CheckBox checkBox10 = (CheckBox) this.mView.findViewById(R.id.ChkNotKeyUnlockSwitch);
            CheckBox checkBox11 = (CheckBox) this.mView.findViewById(R.id.RdbtnOpenDoorUnlockAll);
            CheckBox checkBox12 = (CheckBox) this.mView.findViewById(R.id.RdbtnOpenDoorUnlockSelf);
            CheckBox checkBox13 = (CheckBox) this.mView.findViewById(R.id.ChkLockedAllDoor);
            CheckBox checkBox14 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelayLocked);
            CheckBox checkBox15 = (CheckBox) this.mView.findViewById(R.id.RdbtnLockedWhenCloseAll);
            if (!z) {
                if ((m_stBasicInfo.mUserData[1] & 64) > 0) {
                    if (checkBox9 != null) {
                        checkBox9.setChecked(true);
                    }
                    z11 = true;
                } else {
                    if (checkBox9 != null) {
                        checkBox9.setChecked(false);
                    }
                    z11 = false;
                }
                boolean z14 = z11;
                if ((m_stBasicInfo.mUserData[1] & 32) > 0) {
                    if (checkBox8 != null) {
                        checkBox8.setChecked(true);
                    }
                    z14 = true;
                } else if (checkBox8 != null) {
                    checkBox8.setChecked(false);
                    z14 = z11;
                }
                boolean z15 = z14;
                if ((m_stBasicInfo.mUserData[1] & 16) > 0) {
                    if (checkBox7 != null) {
                        checkBox7.setChecked(true);
                    }
                    z15 = true;
                } else if (checkBox7 != null) {
                    checkBox7.setChecked(false);
                    z15 = z14;
                }
                boolean z16 = z15;
                if ((m_stBasicInfo.mUserData[1] & 8) > 0) {
                    if (checkBox6 != null) {
                        checkBox6.setChecked(true);
                    }
                    z16 = true;
                } else if (checkBox6 != null) {
                    checkBox6.setChecked(false);
                    z16 = z15;
                }
                if ((m_stBasicInfo.mUserData[2] & 16) > 0) {
                    if (checkBox15 != null) {
                        checkBox15.setChecked(true);
                    }
                    z12 = true;
                } else {
                    if (checkBox15 != null) {
                        checkBox15.setChecked(false);
                    }
                    z12 = false;
                }
                boolean z17 = z12;
                if ((m_stBasicInfo.mUserData[2] & 8) > 0) {
                    if (checkBox14 != null) {
                        checkBox14.setChecked(true);
                    }
                    z17 = true;
                } else if (checkBox14 != null) {
                    checkBox14.setChecked(false);
                    z17 = z12;
                }
                if ((m_stBasicInfo.mUserData[2] & 2) > 0) {
                    if (checkBox12 != null) {
                        checkBox12.setChecked(true);
                    }
                    z13 = true;
                } else {
                    if (checkBox12 != null) {
                        checkBox12.setChecked(false);
                    }
                    z13 = false;
                }
                boolean z18 = z13;
                if ((m_stBasicInfo.mUserData[2] & 1) > 0) {
                    if (checkBox11 != null) {
                        checkBox11.setChecked(true);
                    }
                    z18 = true;
                } else if (checkBox11 != null) {
                    checkBox11.setChecked(false);
                }
                if (z16) {
                    this.mDoorAutoUnlockOnOff = true;
                }
                if (z18) {
                    this.mNotKeyUnlockOnOff = true;
                }
                if (z17) {
                    this.mLockedAllDoorOnOff = true;
                }
            }
            if (checkBox5 != null) {
                checkBox5.setChecked(this.mDoorAutoUnlockOnOff);
            }
            if (checkBox6 != null) {
                checkBox6.setEnabled(this.mDoorAutoUnlockOnOff);
            }
            if (checkBox7 != null) {
                checkBox7.setEnabled(this.mDoorAutoUnlockOnOff);
            }
            if (checkBox8 != null) {
                checkBox8.setEnabled(this.mDoorAutoUnlockOnOff);
            }
            if (checkBox9 != null) {
                checkBox9.setEnabled(this.mDoorAutoUnlockOnOff);
            }
            if (checkBox10 != null) {
                checkBox10.setChecked(this.mNotKeyUnlockOnOff);
            }
            if (checkBox12 != null) {
                checkBox12.setEnabled(this.mNotKeyUnlockOnOff);
            }
            if (checkBox11 != null) {
                checkBox11.setEnabled(this.mNotKeyUnlockOnOff);
            }
            if (checkBox13 != null) {
                checkBox13.setChecked(this.mLockedAllDoorOnOff);
            }
            if (checkBox15 != null) {
                checkBox15.setEnabled(this.mLockedAllDoorOnOff);
            }
            if (checkBox14 != null) {
                checkBox14.setEnabled(this.mLockedAllDoorOnOff);
            }
        }
        if (this.mCurPageViewRes == R.layout.item_sls_remote_ctrl) {
            CheckBox checkBox16 = (CheckBox) this.mView.findViewById(R.id.ChkRemoteStart);
            CheckBox checkBox17 = (CheckBox) this.mView.findViewById(R.id.ChkRemoteAirCtrl);
            CheckBox checkBox18 = (CheckBox) this.mView.findViewById(R.id.ChkRemoteSeateCtrl);
            CheckBox checkBox19 = (CheckBox) this.mView.findViewById(R.id.ChkRemoteRWnd);
            if (!z) {
                if ((m_stBasicInfo.mUserData[3] & 8) > 0) {
                    if (checkBox19 != null) {
                        checkBox19.setChecked(true);
                    }
                    z8 = true;
                } else {
                    if (checkBox19 != null) {
                        checkBox19.setChecked(false);
                    }
                    z8 = false;
                }
                if ((m_stBasicInfo.mUserData[3] & 4) > 0) {
                    if (checkBox18 != null) {
                        checkBox18.setChecked(true);
                    }
                    z8 = true;
                } else if (checkBox18 != null) {
                    checkBox18.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[3] & 2) > 0) {
                    z9 = true;
                    if (checkBox17 != null) {
                        checkBox17.setChecked(true);
                    }
                    z10 = true;
                } else {
                    z9 = true;
                    if (checkBox17 != null) {
                        checkBox17.setChecked(false);
                    }
                    z10 = z8;
                }
                if (z10) {
                    this.mRemoteStartOnOff = z9;
                }
            }
            if (checkBox16 != null) {
                checkBox16.setChecked(this.mRemoteStartOnOff);
            }
            if (checkBox19 != null) {
                checkBox19.setEnabled(this.mRemoteStartOnOff);
            }
            if (checkBox18 != null) {
                checkBox18.setEnabled(this.mRemoteStartOnOff);
            }
            if (checkBox17 != null) {
                checkBox17.setEnabled(this.mRemoteStartOnOff);
            }
        }
        if (this.mCurPageViewRes == R.layout.item_sls_light_horn) {
            CheckBox checkBox20 = (CheckBox) this.mView.findViewById(R.id.ChkLightTwinkle);
            CheckBox checkBox21 = (CheckBox) this.mView.findViewById(R.id.ChkTwinkleWhenLocked);
            CheckBox checkBox22 = (CheckBox) this.mView.findViewById(R.id.ChkLightOnWhenUnlocked);
            CheckBox checkBox23 = (CheckBox) this.mView.findViewById(R.id.ChkTrumpetShortWhenUnlocked);
            CheckBox checkBox24 = (CheckBox) this.mView.findViewById(R.id.ChkSndWaringWhenKeyInCar);
            CheckBox checkBox25 = (CheckBox) this.mView.findViewById(R.id.ChkOutsideLightDelayOnOff);
            CheckBox checkBox26 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay5Sec);
            CheckBox checkBox27 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay15Sec);
            CheckBox checkBox28 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay30Sec);
            CheckBox checkBox29 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay90Sec);
            CheckBox checkBox30 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay2Min);
            CheckBox checkBox31 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay3Min);
            CheckBox checkBox32 = (CheckBox) this.mView.findViewById(R.id.RdbtnDelay4Min);
            if (!z) {
                if ((m_stBasicInfo.mUserData[4] & 128) > 0) {
                    if (checkBox27 != null) {
                        checkBox27.setChecked(true);
                    }
                    z4 = true;
                } else {
                    if (checkBox27 != null) {
                        checkBox27.setChecked(false);
                    }
                    z4 = false;
                }
                if ((m_stBasicInfo.mUserData[4] & 64) > 0) {
                    if (checkBox26 != null) {
                        checkBox26.setChecked(true);
                    }
                    z4 = true;
                } else if (checkBox26 != null) {
                    checkBox26.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[4] & 16) > 0) {
                    if (checkBox24 != null) {
                        checkBox24.setChecked(true);
                    }
                } else if (checkBox24 != null) {
                    checkBox24.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[4] & 8) > 0) {
                    if (checkBox23 != null) {
                        checkBox23.setChecked(true);
                    }
                } else if (checkBox23 != null) {
                    checkBox23.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[4] & 4) > 0) {
                    if (checkBox22 != null) {
                        checkBox22.setChecked(true);
                    }
                } else if (checkBox22 != null) {
                    checkBox22.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[4] & 2) > 0) {
                    z5 = 1;
                    z5 = 1;
                    if (checkBox21 != null) {
                        checkBox21.setChecked(true);
                    }
                } else {
                    z5 = 1;
                    z5 = 1;
                    if (checkBox21 != null) {
                        checkBox21.setChecked(false);
                    }
                }
                if ((m_stBasicInfo.mUserData[4] & z5) > 0) {
                    if (checkBox20 != null) {
                        checkBox20.setChecked(z5);
                    }
                } else if (checkBox20 != null) {
                    checkBox20.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[5] & 16) > 0) {
                    if (checkBox32 != null) {
                        checkBox32.setChecked(true);
                    }
                    z6 = true;
                } else {
                    if (checkBox32 != null) {
                        checkBox32.setChecked(false);
                    }
                    z6 = z4;
                }
                if ((m_stBasicInfo.mUserData[5] & 8) > 0) {
                    if (checkBox31 != null) {
                        checkBox31.setChecked(true);
                    }
                    z6 = true;
                } else if (checkBox31 != null) {
                    checkBox31.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[5] & 4) > 0) {
                    if (checkBox30 != null) {
                        checkBox30.setChecked(true);
                    }
                    z6 = true;
                } else if (checkBox30 != null) {
                    checkBox30.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[5] & 2) > 0) {
                    if (checkBox29 != null) {
                        checkBox29.setChecked(true);
                    }
                    z6 = true;
                } else if (checkBox29 != null) {
                    checkBox29.setChecked(false);
                }
                if ((m_stBasicInfo.mUserData[5] & 1) > 0) {
                    if (checkBox28 != null) {
                        checkBox28.setChecked(true);
                    }
                    z7 = true;
                } else {
                    if (checkBox28 != null) {
                        checkBox28.setChecked(false);
                    }
                    z7 = z6;
                }
                if (z7) {
                    this.mOutsideLightDelayOnOff = true;
                }
            }
            if (checkBox25 != null) {
                checkBox25.setChecked(this.mOutsideLightDelayOnOff);
            }
            if (checkBox28 != null) {
                checkBox28.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox29 != null) {
                checkBox29.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox30 != null) {
                checkBox30.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox31 != null) {
                checkBox31.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox32 != null) {
                checkBox32.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox26 != null) {
                checkBox26.setEnabled(this.mOutsideLightDelayOnOff);
            }
            if (checkBox27 != null) {
                checkBox27.setEnabled(this.mOutsideLightDelayOnOff);
            }
        }
        if (this.mCurPageViewRes == R.layout.item_sls_user_set) {
            CheckBox checkBox33 = (CheckBox) this.mView.findViewById(R.id.RdBtnUserGreetings);
            CheckBox checkBox34 = (CheckBox) this.mView.findViewById(R.id.RdBtnStandardGreetings);
            CheckBox checkBox35 = (CheckBox) this.mView.findViewById(R.id.RdbtnNormalVol);
            CheckBox checkBox36 = (CheckBox) this.mView.findViewById(R.id.RdbtnLoundVol);
            CheckBox checkBox37 = (CheckBox) this.mView.findViewById(R.id.ChkCoDriverLocked);
            if ((m_stBasicInfo.mUserData[6] & 16) > 0) {
                if (checkBox37 != null) {
                    checkBox37.setChecked(true);
                }
            } else if (checkBox37 != null) {
                checkBox37.setChecked(false);
            }
            if ((m_stBasicInfo.mUserData[6] & 8) > 0) {
                if (checkBox36 != null) {
                    checkBox36.setChecked(true);
                }
            } else if (checkBox36 != null) {
                checkBox36.setChecked(false);
            }
            if ((m_stBasicInfo.mUserData[6] & 4) > 0) {
                if (checkBox35 != null) {
                    checkBox35.setChecked(true);
                }
            } else if (checkBox35 != null) {
                checkBox35.setChecked(false);
            }
            if ((m_stBasicInfo.mUserData[6] & 2) > 0) {
                z3 = 1;
                z3 = 1;
                if (checkBox34 != null) {
                    checkBox34.setChecked(true);
                }
            } else {
                z3 = 1;
                z3 = 1;
                if (checkBox34 != null) {
                    checkBox34.setChecked(false);
                }
            }
            if ((m_stBasicInfo.mUserData[6] & z3) > 0) {
                if (checkBox33 != null) {
                    checkBox33.setChecked(z3);
                }
            } else if (checkBox33 != null) {
                checkBox33.setChecked(false);
            }
        }
        if (this.mCurPageViewRes == R.layout.item_sls_driver_seat) {
            CheckBox checkBox38 = (CheckBox) this.mView.findViewById(R.id.ChkPowerOnCallDvrPos);
            CheckBox checkBox39 = (CheckBox) this.mView.findViewById(R.id.ChkRemoteCallDvrPos);
            CheckBox checkBox40 = (CheckBox) this.mView.findViewById(R.id.ChkAutoClearDvrPos);
            CheckBox checkBox41 = (CheckBox) this.mView.findViewById(R.id.ChkAutoClearWheelPos);
            if ((m_stBasicInfo.mUserData[7] & 8) > 0) {
                if (checkBox41 != null) {
                    checkBox41.setChecked(true);
                }
            } else if (checkBox41 != null) {
                checkBox41.setChecked(false);
            }
            if ((4 & m_stBasicInfo.mUserData[7]) > 0) {
                if (checkBox40 != null) {
                    checkBox40.setChecked(true);
                }
            } else if (checkBox40 != null) {
                checkBox40.setChecked(false);
            }
            if ((m_stBasicInfo.mUserData[7] & 2) > 0) {
                z2 = 1;
                z2 = 1;
                if (checkBox39 != null) {
                    checkBox39.setChecked(true);
                }
            } else {
                z2 = 1;
                z2 = 1;
                if (checkBox39 != null) {
                    checkBox39.setChecked(false);
                }
            }
            if ((m_stBasicInfo.mUserData[7] & z2) > 0) {
                if (checkBox38 != null) {
                    checkBox38.setChecked(z2);
                }
            } else if (checkBox38 != null) {
                checkBox38.setChecked(false);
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

    public void sendUserSpecKey(int key) {
        Log.i(TAG, "sendUserSpecKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -127;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        if (getContext() != null) {
            getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }
}
