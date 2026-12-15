package com.szchoiceway.canbus.FengTian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAirFanMode extends FragmentCanBase implements View.OnClickListener {
    private static final int CLOSE_AIR_MODE = 144;
    private static final int REFRESH_WHAT_UI = 21828;
    public static final String TAG = "FragmentAirFanMode";
    private DayNightImageBtnDrawable btnRearSeatPower;
    private CarAirState carAirState;
    private View view;
    private boolean autoClose = false;
    private boolean isFront = true;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.FengTian.FragmentAirFanMode.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT.equals(intent.getAction())) {
                FragmentAirFanMode.this.carAirState = (CarAirState) intent.getParcelableExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO);
                FragmentAirFanMode.this.handler.removeMessages(FragmentAirFanMode.REFRESH_WHAT_UI);
                Message.obtain(FragmentAirFanMode.this.handler, FragmentAirFanMode.REFRESH_WHAT_UI, FragmentAirFanMode.this.carAirState).sendToTarget();
                return;
            }
            if ("com.szchoiceway.canbus.CLOSE_AIR_FAN_MODE".equals(intent.getAction()) && FragmentAirFanMode.this.autoClose) {
                FragmentAirFanMode.this.handler.removeMessages(144);
                FragmentAirFanMode.this.handler.sendEmptyMessageDelayed(144, 10000L);
            }
        }
    };
    private Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.FengTian.FragmentAirFanMode.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            int i = msg.what;
            if (i != 144) {
                if (i != FragmentAirFanMode.REFRESH_WHAT_UI) {
                    return;
                }
                FragmentAirFanMode.this.onRefreshView((CarAirState) msg.obj);
            } else if (FragmentAirFanMode.this.getActivity() != null) {
                FragmentAirFanMode.this.getActivity().finish();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(CarAirState carAirState) {
        if (this.view == null || getActivity() == null || carAirState == null) {
            return;
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.view.findViewById(R.id.btnRearSeatPower);
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(carAirState.bAirOn);
        }
        DayNightImageButton dayNightImageButton = (DayNightImageButton) this.view.findViewById(R.id.ibAC);
        if (dayNightImageButton != null) {
            dayNightImageButton.onBtnSelect(carAirState.bAcOn);
        }
        DayNightImageButton dayNightImageButton2 = (DayNightImageButton) this.view.findViewById(R.id.ibRear);
        Log.e("FragmentAirFanMode", "carAirState.bRearOn=" + carAirState.bRearOn);
        if (dayNightImageButton2 != null) {
            dayNightImageButton2.onBtnSelect(carAirState.bRearLock);
        }
        DayNightImageButton dayNightImageButton3 = (DayNightImageButton) this.view.findViewById(R.id.ibhuafen);
        Log.e("FragmentAirFanMode", "carAirState.bNanoeOn=" + carAirState.bNanoeOn);
        if (dayNightImageButton3 != null) {
            dayNightImageButton3.onBtnSelect(carAirState.bHuaFenOn);
        }
        DayNightImageButton dayNightImageButton4 = (DayNightImageButton) this.view.findViewById(R.id.ibAuto);
        if (dayNightImageButton4 != null) {
            dayNightImageButton4.onBtnSelect(carAirState.bSmallAutoOn);
            dayNightImageButton4.setVisibility(carAirState.bSmallAutoHide ? 8 : 0);
        }
        DayNightImageButton dayNightImageButton5 = (DayNightImageButton) this.view.findViewById(R.id.ibFourZone);
        if (dayNightImageButton5 != null) {
            dayNightImageButton5.onBtnSelect(carAirState.bDualOn);
            dayNightImageButton5.setVisibility(carAirState.bDualHide ? 8 : 0);
        }
        DayNightImageButton dayNightImageButton6 = (DayNightImageButton) this.view.findViewById(R.id.ibRearWindow);
        if (dayNightImageButton6 != null) {
            dayNightImageButton6.onBtnSelect(carAirState.bRearOn);
        }
        DayNightImageButton dayNightImageButton7 = (DayNightImageButton) this.view.findViewById(R.id.ibLeftRightSwing);
        Log.e("FragmentAirFanMode", "carAirState.bAutoBaiDong=" + carAirState.bAutoBaiDong);
        if (dayNightImageButton7 != null) {
            dayNightImageButton7.onBtnSelect(carAirState.bAutoBaiDong);
        }
        DayNightImageButton dayNightImageButton8 = (DayNightImageButton) this.view.findViewById(R.id.ibcirculation);
        Log.e("FragmentAirFanMode", "carAirState.bAQSInCircle=" + carAirState.bAQSInCircle + ",mCarAirState.bOutCircleOn=" + carAirState.bOutCircleOn);
        if (dayNightImageButton8 != null) {
            dayNightImageButton8.onBtnSelect(carAirState.bOutCircleOn);
        }
        DayNightImageButton dayNightImageButton9 = (DayNightImageButton) this.view.findViewById(R.id.btnRWnd);
        if (dayNightImageButton9 != null) {
            dayNightImageButton9.onBtnSelect(carAirState.bMaxFrontOn);
        }
        ImageView imageView = (ImageView) this.view.findViewById(R.id.ImgSteereWheel);
        DayNightTextView dayNightTextView = (DayNightTextView) this.view.findViewById(R.id.tvLeftTempVal);
        DayNightTextView dayNightTextView2 = (DayNightTextView) this.view.findViewById(R.id.tvRightTempVal);
        CheckBox checkBox = (CheckBox) this.view.findViewById(R.id.cbLeftTop);
        CheckBox checkBox2 = (CheckBox) this.view.findViewById(R.id.cbLeftCenter);
        CheckBox checkBox3 = (CheckBox) this.view.findViewById(R.id.chkRearFanMid);
        CheckBox checkBox4 = (CheckBox) this.view.findViewById(R.id.cbRightTop);
        CheckBox checkBox5 = (CheckBox) this.view.findViewById(R.id.cbRightCenter);
        CheckBox checkBox6 = (CheckBox) this.view.findViewById(R.id.chkRearRightFanMid);
        if (this.isFront) {
            if (imageView != null) {
                imageView.setImageLevel(carAirState.byFunStrength);
            }
            if (dayNightTextView != null) {
                dayNightTextView.setText(carAirState.m_byLeftTemp);
            }
            if (dayNightTextView2 != null) {
                dayNightTextView2.setText(carAirState.m_byRighTemp);
            }
            if (checkBox != null) {
                checkBox.setChecked(carAirState.bFunDirectHead);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(carAirState.bFunDirectLevel);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(carAirState.bFunDirectFoot);
            }
            if (this.mCarType == 23 || this.mCarType == 21) {
                if (checkBox4 != null) {
                    checkBox4.setChecked(carAirState.bFunDirectHead);
                }
                if (checkBox5 != null) {
                    checkBox5.setChecked(carAirState.bFunDirectLevel);
                }
                if (checkBox6 != null) {
                    checkBox6.setChecked(carAirState.bFunDirectFoot);
                    return;
                }
                return;
            }
            if (checkBox4 != null) {
                checkBox4.setChecked(carAirState.bFunDirectHeadRight);
            }
            if (checkBox5 != null) {
                checkBox5.setChecked(carAirState.bFunDirectLevelRight);
            }
            if (checkBox6 != null) {
                checkBox6.setChecked(carAirState.bFunDirectFootRight);
                return;
            }
            return;
        }
        Log.e("carAirState", "carAirState.m_byRearLeftTemp=" + carAirState.m_byRearLeftTemp);
        Log.e("carAirState", "carAirState.m_byRearRighTemp=" + carAirState.m_byRearRighTemp);
        if (imageView != null) {
            imageView.setImageLevel(carAirState.byRearFunStrength);
        }
        if (dayNightTextView != null) {
            dayNightTextView.setText(carAirState.m_byRearLeftTemp);
        }
        if (dayNightTextView2 != null) {
            dayNightTextView2.setText(carAirState.m_byRearRighTemp);
        }
        if (checkBox != null) {
            checkBox.setChecked(carAirState.bRearFunDirectHead);
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(carAirState.bRearFunDirectLevel);
        }
        if (checkBox3 != null) {
            checkBox3.setChecked(carAirState.bRearFunDirectFoot);
        }
        if (checkBox4 != null) {
            checkBox4.setChecked(carAirState.bRearFunDirectHead_Right);
        }
        if (checkBox5 != null) {
            checkBox5.setChecked(carAirState.bRearFunDirectLevel_Right);
        }
        if (checkBox6 != null) {
            checkBox6.setChecked(carAirState.bRearFunDirectFoot_Right);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sendQToCan((byte) 40, (byte) 0);
        Log.i(TAG, "onResume: ");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mUINumber == 127) {
            return inflater.inflate(R.layout.fragment_air_fanmode_1600x720, container, false);
        }
        if (this.mUINumber == 126) {
            return inflater.inflate(R.layout.fragment_air_fanmode_nav, container, false);
        }
        return inflater.inflate(R.layout.fragment_air_fanmode, container, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.view = view;
        this.btnRearSeatPower = (DayNightImageBtnDrawable) view.findViewById(R.id.btnRearSeatPower);
        setViewListener();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intentFilter.addAction("com.szchoiceway.canbus.CLOSE_AIR_FAN_MODE");
        if (getContext() != null) {
            getContext().registerReceiver(this.receiver, intentFilter);
        }
        Intent intent = new Intent(EventUtils.ACTION_CAR_AIR_DATA_REQUEST);
        if (getContext() != null) {
            getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
        WgtCheckBox(R.id.chkFrontSeatControl);
        this.isFront = true;
        if (getArguments() != null) {
            this.autoClose = getArguments().getBoolean("autoClose");
        }
        if (this.autoClose) {
            this.handler.removeMessages(144);
            this.handler.sendEmptyMessageDelayed(144, 10000L);
        }
        Log.i(TAG, "onViewCreated: ");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.handler.removeCallbacks(null);
        if (getContext() != null) {
            getContext().unregisterReceiver(this.receiver);
        }
        Log.i(TAG, "onDestroyView: ");
    }

    private void setViewListener() {
        int[] iArr = {R.id.chkFrontSeatControl, R.id.chkRearSeatControl, R.id.btnRearSeatPower, R.id.cbLeftCenter, R.id.cbRightCenter, R.id.cbLeftTop, R.id.cbRightTop, R.id.chkRearRightFanMid, R.id.chkRearFanMid, R.id.ivbtnJian, R.id.ivbtnJia, R.id.btnLeftTempAdd, R.id.btnLeftTempSub, R.id.btnRightTempAdd, R.id.btnRightTempSub, R.id.ibAuto, R.id.ibAC, R.id.ibhuafen, R.id.btnRWnd, R.id.ibcirculation, R.id.ibLeftRightSwing, R.id.ibFourZone, R.id.ibRear, R.id.ibRearWindow};
        for (int i = 0; i < 24; i++) {
            this.view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.autoClose) {
            this.handler.removeMessages(144);
            this.handler.sendEmptyMessageDelayed(144, 10000L);
        }
        switch (v.getId()) {
            case R.id.btnLeftTempAdd /* -1609954727 */:
                if (this.isFront) {
                    sendCarAirKey(3);
                } else {
                    sendCarKey(39);
                }
                break;
            case R.id.btnLeftTempSub /* -1609954726 */:
                if (this.isFront) {
                    sendCarAirKey(4);
                } else {
                    sendCarKey(38);
                }
                break;
            case R.id.btnRWnd /* -1609954545 */:
                sendCarAirKey(15);
                break;
            case R.id.btnRearSeatPower /* -1609954504 */:
                DayNightImageBtnDrawable dayNightImageBtnDrawable = this.btnRearSeatPower;
                dayNightImageBtnDrawable.onBtnSelect(!dayNightImageBtnDrawable.isSelected());
                sendCarAirKey(0);
                break;
            case R.id.btnRightTempAdd /* -1609954466 */:
                if (this.isFront) {
                    sendCarAirKey(5);
                } else {
                    sendCarKey(66);
                }
                break;
            case R.id.btnRightTempSub /* -1609954465 */:
                if (this.isFront) {
                    sendCarAirKey(6);
                } else {
                    sendCarKey(65);
                }
                break;
            case R.id.cbLeftCenter /* -1609954306 */:
            case R.id.cbLeftTop /* -1609954305 */:
            case R.id.chkRearFanMid /* -1609954185 */:
                if (this.isFront) {
                    sendCarAirKey(23);
                }
                break;
            case R.id.cbRightCenter /* -1609954304 */:
            case R.id.cbRightTop /* -1609954303 */:
            case R.id.chkRearRightFanMid /* -1609954178 */:
                if (this.isFront) {
                    if (this.mCarType == 23 || this.mCarType == 21) {
                        sendCarAirKey(23);
                    } else {
                        sendCarKey(69);
                    }
                }
                break;
            case R.id.chkFrontSeatControl /* -1609954225 */:
                WgtCheckBox(R.id.chkFrontSeatControl);
                WgtEnable(R.id.cbLeftTop, true);
                WgtEnable(R.id.cbRightTop, true);
                WgtEnable(R.id.cbRightCenter, true);
                WgtEnable(R.id.cbLeftCenter, true);
                WgtEnable(R.id.chkRearFanMid, true);
                WgtEnable(R.id.chkRearRightFanMid, true);
                WgtShowHide(R.id.llTool, true);
                this.isFront = true;
                onRefreshView(this.carAirState);
                break;
            case R.id.chkRearSeatControl /* -1609954177 */:
                WgtCheckBox(R.id.chkRearSeatControl);
                WgtEnable(R.id.cbLeftTop, false);
                WgtEnable(R.id.cbRightTop, false);
                WgtEnable(R.id.cbRightCenter, false);
                WgtEnable(R.id.cbLeftCenter, false);
                WgtEnable(R.id.chkRearFanMid, false);
                WgtEnable(R.id.chkRearRightFanMid, false);
                WgtShowHide(R.id.llTool, false);
                this.isFront = false;
                onRefreshView(this.carAirState);
                break;
            case R.id.ibAC /* -1609953929 */:
                sendCarAirKey(8);
                break;
            case R.id.ibAuto /* -1609953927 */:
                sendCarAirKey(7);
                break;
            case R.id.ibFourZone /* -1609953924 */:
                sendCarAirKey(10);
                break;
            case R.id.ibLeftRightSwing /* -1609953919 */:
                sendCarAirKey(48);
                break;
            case R.id.ibRear /* -1609953917 */:
                sendCarAirKey(11);
                break;
            case R.id.ibRearWindow /* -1609953916 */:
                sendCarAirKey(16);
                break;
            case R.id.ibcirculation /* -1609953912 */:
                sendCarAirKey(12);
                break;
            case R.id.ibhuafen /* -1609953911 */:
                sendCarAirKey(34);
                break;
            case R.id.ivbtnJia /* -1609953637 */:
                if (this.isFront) {
                    sendCarAirKey(1);
                } else {
                    sendCarKey(41);
                }
                break;
            case R.id.ivbtnJian /* -1609953636 */:
                if (this.isFront) {
                    sendCarAirKey(2);
                } else {
                    sendCarKey(40);
                }
                break;
        }
    }

    private void WgtEnable(int id, boolean enable) {
        this.view.findViewById(id).setEnabled(enable);
    }

    private void WgtShowHide(int id, boolean enable) {
        this.view.findViewById(id).setVisibility(enable ? 0 : 8);
    }

    private void WgtCheckBox(int resId) {
        int[] iArr = {R.id.chkFrontSeatControl, R.id.chkRearSeatControl};
        for (int i = 0; i < 2; i++) {
            CheckBox checkBox = (CheckBox) this.view.findViewById(iArr[i]);
            if (iArr[i] == resId) {
                checkBox.setChecked(true);
            } else {
                checkBox.setChecked(false);
            }
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 40, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void sendCarKey(int key) {
        byte[] bArr = {-32, 2, 0, 1};
        byte b = (byte) key;
        bArr[2] = b;
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(30L);
        byte[] bArr2 = {-32, 2, 0, 0};
        bArr2[2] = b;
        SendCmdLstToCanbus(bArr2);
    }

    protected void sendCarAirKey(int key) {
        Log.i(TAG, "sendCarAirKey key = " + key);
        if (key != -1) {
            Intent intent = new Intent("CAR_AIR_KEY_KEY");
            intent.putExtra("car_key_value", key);
            if (getContext() != null) {
                getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
            }
        }
    }
}
