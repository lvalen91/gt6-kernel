package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverCarAirFanMode extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLandRoverCarAirFanMode";
    public static CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private boolean isFlag;
    private boolean isFrontSeat;
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverCarAirFanMode.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLandRoverCarAirFanMode.this.GetCarAirState();
            FragmentLandRoverCarAirFanMode.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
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
        Log.i(TAG, "onResume()");
        super.onResume();
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_airfanmode_td, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.chkFrontSeatControl, R.id.chkRearSeatControl, R.id.btnSeatPower, R.id.chkFwndDefost, R.id.btnRearSeatPower, R.id.chkFanMid, R.id.chkRightFanMid, R.id.chkFanDown, R.id.chkRightFanDown, R.id.chkSeatDual, R.id.btnSeatPurify, R.id.btnIon, R.id.chkRearFwndDefost, R.id.chkRearFanMid, R.id.chkRearRightFanMid, R.id.chkRearFanDown, R.id.chkRearRightFanDown, R.id.btnRearLock, R.id.ivbtnJia, R.id.ivbtnJian, R.id.btnLeftTempAdd, R.id.btnLeftTempSub, R.id.btnRightTempAdd, R.id.btnRightTempSub, R.id.chkRearAuto, R.id.tvSetting};
        for (int i = 0; i < 26; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        setCarAirControlInfoShow(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.btnIon /* -1609954760 */:
            case R.id.btnSeatPurify /* -1609954452 */:
                sendCarAirKey(112);
                break;
            case R.id.btnLeftTempAdd /* -1609954727 */:
                sendCarAirKey(21);
                break;
            case R.id.btnLeftTempSub /* -1609954726 */:
                sendCarAirKey(22);
                break;
            case R.id.btnRearLock /* -1609954522 */:
                sendCarAirKey(12);
                break;
            case R.id.btnRearSeatPower /* -1609954504 */:
                sendCarAirKey(2);
                break;
            case R.id.btnRightTempAdd /* -1609954466 */:
                sendCarAirKey(23);
                break;
            case R.id.btnRightTempSub /* -1609954465 */:
                sendCarAirKey(24);
                break;
            case R.id.btnSeatPower /* -1609954453 */:
                sendCarAirKey(1);
                break;
            case R.id.chkFanDown /* -1609954237 */:
                sendCarAirKey(36);
                break;
            case R.id.chkFanMid /* -1609954236 */:
                sendCarAirKey(35);
                break;
            case R.id.chkFrontSeatControl /* -1609954225 */:
                setCarAirControlInfoShow(true);
                break;
            case R.id.chkFwndDefost /* -1609954220 */:
                sendCarAirKey(33);
                break;
            case R.id.chkRearAuto /* -1609954189 */:
                sendCarAirKey(8);
                break;
            case R.id.chkRearFanDown /* -1609954186 */:
                sendCarAirKey(42);
                break;
            case R.id.chkRearFanMid /* -1609954185 */:
                sendCarAirKey(41);
                break;
            case R.id.chkRearRightFanDown /* -1609954179 */:
                sendCarAirKey(45);
                break;
            case R.id.chkRearRightFanMid /* -1609954178 */:
                sendCarAirKey(44);
                break;
            case R.id.chkRearSeatControl /* -1609954177 */:
                setCarAirControlInfoShow(false);
                break;
            case R.id.chkRightFanDown /* -1609954169 */:
                sendCarAirKey(39);
                break;
            case R.id.chkRightFanMid /* -1609954168 */:
                sendCarAirKey(38);
                break;
            case R.id.chkSeatDual /* -1609954157 */:
                sendCarAirKey(3);
                break;
            case R.id.ivbtnJia /* -1609953637 */:
                if (this.isFrontSeat) {
                    sendCarAirKey(25);
                } else {
                    sendCarAirKey(27);
                }
                break;
            case R.id.ivbtnJian /* -1609953636 */:
                if (this.isFrontSeat) {
                    sendCarAirKey(26);
                } else {
                    sendCarAirKey(28);
                }
                break;
            case R.id.tvSetting /* -1609952311 */:
                Intent intent = new Intent(getContext(), (Class<?>) AirSettingMainActivity.class);
                intent.putExtra("FragmentPageNum", "Land_Air_Setting");
                startActivity(intent);
                break;
        }
    }

    public void setCarAirControlInfoShow(boolean bShow) {
        this.isFrontSeat = bShow;
        Log.e("FragmentLandRoverCarAirFanMode", "setCarAirControlInfoShow----" + bShow);
        WgtSetShowHide(R.id.lytFrontSeatControlInfo, bShow);
        WgtSetShowHide(R.id.lytRearSeatControlInfo, !bShow);
        WgtSetShowHide(R.id.chkRearAuto, !bShow);
        WgtSetShowHide(R.id.rlRightBottom, bShow);
        WgtSetShowHide(R.id.rlRightTop, bShow);
        WgtSetShowHide(R.id.ivRightRen, bShow);
        WgtSetShowHide(R.id.vRearSpace, bShow);
        WgtSetShowHide(R.id.ll, !bShow);
        WgtSetShowHide(R.id.llRight, !bShow);
        WgtSetShowHide(R.id.rl_fun, !bShow);
        WgtSetCheckBox(R.id.chkFrontSeatControl, bShow);
        WgtSetCheckBox(R.id.chkRearSeatControl, !bShow);
    }

    public void sendCarAirKey(int key) {
        byte[] bArr = {-32, 2, 0, 1};
        byte b = (byte) key;
        bArr[2] = b;
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(100L);
        byte[] bArr2 = {-32, 2, 0, 0};
        bArr2[2] = b;
        SendCmdLstToCanbus(bArr2);
    }

    public void sendCarAuto() {
        byte[] bArr = {-32, 2, 0, 0};
        bArr[2] = 49;
        if (this.isFlag) {
            bArr[3] = 0;
            this.isFlag = false;
        } else {
            bArr[3] = 1;
            this.isFlag = true;
        }
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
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
            if (intent.getAction().equals(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT)) {
                FragmentLandRoverCarAirFanMode.this.mhandler.sendMessage(FragmentLandRoverCarAirFanMode.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetCarAirState() {
        mCarAirState = TDLandRoverCan.GetCarAirState();
    }

    public void OnRefreshCarSetInofo() {
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnSeatPower);
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(mCarAirState.bAirOn);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRearSeatPower);
        if (dayNightImageBtnDrawable2 != null) {
            dayNightImageBtnDrawable2.onBtnSelect(mCarAirState.bRearAirOn);
        }
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkFwndDefost);
        if (checkBox != null) {
            checkBox.setChecked(mCarAirState.bFunDirectHead);
        }
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkFanMid);
        if (checkBox2 != null) {
            checkBox2.setChecked(mCarAirState.bFunDirectLevel);
        }
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chkRightFanMid);
        if (checkBox3 != null) {
            checkBox3.setChecked(mCarAirState.bFunDirectLevel_Right);
        }
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkFanDown);
        if (checkBox4 != null) {
            checkBox4.setChecked(mCarAirState.bFunDirectFoot);
        }
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkRightFanDown);
        if (checkBox5 != null) {
            checkBox5.setChecked(mCarAirState.bFunDirectFoot_Right);
        }
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chkSeatDual);
        if (checkBox6 != null) {
            checkBox6.setChecked(mCarAirState.bDualOn);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnSeatPurify);
        if (dayNightImageBtnDrawable3 != null) {
            dayNightImageBtnDrawable3.onBtnSelect(mCarAirState.bNanoeOn);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnIon);
        if (dayNightImageBtnDrawable4 != null) {
            dayNightImageBtnDrawable4.onBtnSelect(mCarAirState.bNanoeOn);
        }
        CheckBox checkBox7 = (CheckBox) this.mView.findViewById(R.id.chkRearFwndDefost);
        if (checkBox7 != null) {
            checkBox7.setChecked(mCarAirState.bRearFunDirectHead);
        }
        CheckBox checkBox8 = (CheckBox) this.mView.findViewById(R.id.chkRearFanMid);
        if (checkBox8 != null) {
            checkBox8.setChecked(mCarAirState.bRearFunDirectLevel);
        }
        CheckBox checkBox9 = (CheckBox) this.mView.findViewById(R.id.chkRearRightFanMid);
        if (checkBox9 != null) {
            checkBox9.setChecked(mCarAirState.bRearFunDirectLevel_Right);
        }
        CheckBox checkBox10 = (CheckBox) this.mView.findViewById(R.id.chkRearFanDown);
        if (checkBox10 != null) {
            checkBox10.setChecked(mCarAirState.bRearFunDirectFoot);
        }
        CheckBox checkBox11 = (CheckBox) this.mView.findViewById(R.id.chkRearRightFanDown);
        if (checkBox11 != null) {
            checkBox11.setChecked(mCarAirState.bRearFunDirectFoot_Right);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable5 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRearLock);
        if (dayNightImageBtnDrawable5 != null) {
            dayNightImageBtnDrawable5.onBtnSelect(mCarAirState.bRearLock);
        }
        CheckBox checkBox12 = (CheckBox) this.mView.findViewById(R.id.chkRearAuto);
        if (checkBox12 != null) {
            checkBox12.setChecked(mCarAirState.bRearAutoOn);
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.tvLeftTempVal);
        if (textView != null) {
            textView.setText(mCarAirState.m_byRearLeftTemp);
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvRightTempVal);
        if (textView2 != null) {
            textView2.setText(mCarAirState.m_byRearRighTemp);
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tv_dang);
        if (textView3 != null) {
            textView3.setText(mCarAirState.byRearFunStrength + "");
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        View viewFindViewById = this.mView.findViewById(iResID);
        Log.e("FragmentLandRoverCarAirFanMode", bShow + "==");
        if (viewFindViewById != null) {
            if (bShow) {
                Log.e("FragmentLandRoverCarAirFanMode", "bShow = true");
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(8);
                Log.e("FragmentLandRoverCarAirFanMode", "bShow = false");
            }
        }
    }

    public void WgtSetCheckBox(int iResID, boolean checked) {
        CheckBox checkBox;
        if (this.mView == null || getActivity() == null || (checkBox = (CheckBox) this.mView.findViewById(iResID)) == null) {
            return;
        }
        checkBox.setChecked(checked);
    }
}
