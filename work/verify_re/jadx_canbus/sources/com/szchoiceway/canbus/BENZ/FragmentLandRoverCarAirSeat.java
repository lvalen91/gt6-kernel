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
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverCarAirSeat extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLandRoverCarAirSeat";
    public static CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverCarAirSeat.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLandRoverCarAirSeat.this.GetCarAirState();
            FragmentLandRoverCarAirSeat.this.OnRefreshCarSetInofo();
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
        return inflater.inflate(R.layout.fragment_landrover_air_seat_td, (ViewGroup) null, false);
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
        int[] iArr = {R.id.chkFrontSeatControl, R.id.chkRearSeatControl, R.id.btnLeftSeatPower, R.id.btnLeftSeatAdd, R.id.btnLeftSeatSub, R.id.chkLeftSeatMidHotCold, R.id.chkLeftSeatDownHotCold, R.id.chkRightSeatMidHotCold, R.id.chkRightSeatDownHotCold, R.id.btnRightSeatPower, R.id.btnRightSeatAdd, R.id.btnRightSeatSub, R.id.btnLeftRearSeatPower, R.id.btnLeftRearSeatAdd, R.id.btnLeftRearSeatSub, R.id.chkLeftRearSeatMidHotCold, R.id.chkLeftRearSeatDownHotCold, R.id.chkRightRearSeatMidHotCold, R.id.chkRightRearSeatDownHotCold, R.id.btnRightRearSeatPower, R.id.btnRightRearSeatAdd, R.id.btnRightRearSeatSub, R.id.rlLeftSeatMidHotCold, R.id.rlLeftSeatDownHotCold, R.id.rlRightSeatDownHotCold, R.id.rlRightSeatMidHotCold};
        for (int i = 0; i < 26; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        setCarAirControlInfoShow(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.btnLeftRearSeatAdd /* -1609954736 */:
                sendCarAirKey(61, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(61, 0);
                break;
            case R.id.btnLeftRearSeatPower /* -1609954735 */:
                sendCarAirKey(92, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(92, 0);
                break;
            case R.id.btnLeftRearSeatSub /* -1609954734 */:
                sendCarAirKey(62, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(62, 0);
                break;
            case R.id.btnLeftSeatAdd /* -1609954733 */:
                sendCarAirKey(49, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(49, 0);
                break;
            case R.id.btnLeftSeatPower /* -1609954729 */:
                sendCarAirKey(90, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(90, 0);
                break;
            case R.id.btnLeftSeatSub /* -1609954728 */:
                sendCarAirKey(50, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(50, 0);
                break;
            case R.id.btnRightRearSeatAdd /* -1609954475 */:
                sendCarAirKey(67, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(67, 0);
                break;
            case R.id.btnRightRearSeatPower /* -1609954474 */:
                sendCarAirKey(93, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(93, 0);
                break;
            case R.id.btnRightRearSeatSub /* -1609954473 */:
                sendCarAirKey(68, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(68, 0);
                break;
            case R.id.btnRightSeatAdd /* -1609954472 */:
                sendCarAirKey(55, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(55, 0);
                break;
            case R.id.btnRightSeatPower /* -1609954468 */:
                sendCarAirKey(91, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(91, 0);
                break;
            case R.id.btnRightSeatSub /* -1609954467 */:
                sendCarAirKey(56, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(56, 0);
                break;
            case R.id.chkFrontSeatControl /* -1609954225 */:
                setCarAirControlInfoShow(true);
                break;
            case R.id.chkLeftRearSeatDownHotCold /* -1609954210 */:
                sendCarAirKey(63, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(63, 0);
                break;
            case R.id.chkLeftRearSeatMidHotCold /* -1609954209 */:
                sendCarAirKey(63, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(63, 0);
                break;
            case R.id.chkLeftSeatDownHotCold /* -1609954205 */:
                sendCarAirKey(51, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(51, 0);
                break;
            case R.id.chkLeftSeatMidHotCold /* -1609954203 */:
                sendCarAirKey(51, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(51, 0);
                break;
            case R.id.chkRearSeatControl /* -1609954177 */:
                setCarAirControlInfoShow(false);
                break;
            case R.id.chkRightRearSeatDownHotCold /* -1609954167 */:
                sendCarAirKey(69, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(69, 0);
                break;
            case R.id.chkRightRearSeatMidHotCold /* -1609954166 */:
                sendCarAirKey(69, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(69, 0);
                break;
            case R.id.chkRightSeatDownHotCold /* -1609954164 */:
                sendCarAirKey(57, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(57, 0);
                break;
            case R.id.chkRightSeatMidHotCold /* -1609954162 */:
                sendCarAirKey(57, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(57, 0);
                break;
            case R.id.rlLeftSeatDownHotCold /* -1609952981 */:
                WgtSetCheckBox(R.id.chkLeftSeatDownHotCold, !((CheckBox) this.mView.findViewById(R.id.chkLeftSeatDownHotCold)).isChecked());
                sendCarAirKey(51, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(51, 0);
                break;
            case R.id.rlLeftSeatMidHotCold /* -1609952980 */:
                WgtSetCheckBox(R.id.chkLeftSeatMidHotCold, !((CheckBox) this.mView.findViewById(R.id.chkLeftSeatMidHotCold)).isChecked());
                sendCarAirKey(51, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(51, 0);
                break;
            case R.id.rlRightSeatDownHotCold /* -1609952976 */:
                WgtSetCheckBox(R.id.chkRightSeatDownHotCold, !((CheckBox) this.mView.findViewById(R.id.chkRightSeatDownHotCold)).isChecked());
                sendCarAirKey(57, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(57, 0);
                break;
            case R.id.rlRightSeatMidHotCold /* -1609952975 */:
                WgtSetCheckBox(R.id.chkRightSeatMidHotCold, !((CheckBox) this.mView.findViewById(R.id.chkRightSeatMidHotCold)).isChecked());
                sendCarAirKey(57, 1);
                SystemClock.sleep(10L);
                sendCarAirKey(57, 0);
                break;
        }
    }

    public void sendCarAirKey(int key, int data) {
        SendCmdLstToCanbus(new byte[]{-32, 2, (byte) key, (byte) data});
    }

    public void setCarAirControlInfoShow(boolean bShow) {
        WgtSetShowHide(R.id.lytFrontSeatControlInfo, bShow);
        WgtSetShowHide(R.id.lytRearSeatControlInfo, !bShow);
        WgtSetCheckBox(R.id.chkFrontSeatControl, bShow);
        WgtSetCheckBox(R.id.chkRearSeatControl, !bShow);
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
                FragmentLandRoverCarAirSeat.this.mhandler.sendMessage(FragmentLandRoverCarAirSeat.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetCarAirState() {
        mCarAirState = TDLandRoverCan.GetCarAirState();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x026c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x026e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0271  */
    /* JADX WARN: Code duplicated, block: B:110:0x0279  */
    /* JADX WARN: Code duplicated, block: B:111:0x0282  */
    /* JADX WARN: Code duplicated, block: B:112:0x028b  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:139:0x030f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0315  */
    /* JADX WARN: Code duplicated, block: B:147:0x032d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0345  */
    /* JADX WARN: Code duplicated, block: B:157:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0353  */
    /* JADX WARN: Code duplicated, block: B:161:0x0377  */
    /* JADX WARN: Code duplicated, block: B:163:0x037d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0395  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:183:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:185:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:197:0x0401  */
    /* JADX WARN: Code duplicated, block: B:201:0x040d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x040f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0424 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0426  */
    /* JADX WARN: Code duplicated, block: B:208:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x042c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0435  */
    /* JADX WARN: Code duplicated, block: B:212:0x043f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0448  */
    /* JADX WARN: Code duplicated, block: B:217:0x0463 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0465  */
    /* JADX WARN: Code duplicated, block: B:220:0x0468 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x046a  */
    /* JADX WARN: Code duplicated, block: B:222:0x046c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0478  */
    /* JADX WARN: Code duplicated, block: B:224:0x0485  */
    /* JADX WARN: Code duplicated, block: B:225:0x048e  */
    /* JADX WARN: Code duplicated, block: B:229:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:237:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:243:0x04db  */
    /* JADX WARN: Code duplicated, block: B:247:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:249:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:252:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:254:0x0501  */
    /* JADX WARN: Code duplicated, block: B:260:0x051a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0533  */
    /* JADX WARN: Code duplicated, block: B:270:0x0540  */
    /* JADX WARN: Code duplicated, block: B:272:0x0543  */
    /* JADX WARN: Code duplicated, block: B:275:0x0553  */
    /* JADX WARN: Code duplicated, block: B:277:0x0559  */
    /* JADX WARN: Code duplicated, block: B:283:0x0572  */
    /* JADX WARN: Code duplicated, block: B:289:0x058b  */
    /* JADX WARN: Code duplicated, block: B:293:0x0598  */
    /* JADX WARN: Code duplicated, block: B:295:0x059b  */
    /* JADX WARN: Code duplicated, block: B:298:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:300:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:306:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:312:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:316:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:318:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:321:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[RETURN, SYNTHETIC] */
    public void OnRefreshCarSetInofo() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        ImageView imageView;
        ImageView imageView2;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        ImageView imageView3;
        ImageView imageView4;
        int i2;
        boolean z5;
        boolean z6;
        int i3;
        boolean z7;
        boolean z8;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        ImageView imageView8;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnLeftSeatPower);
        boolean z9 = mCarAirState.bLeftSeatHotLevel > 0 || mCarAirState.byLeftColdLevel > 0;
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(z9);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRightSeatPower);
        boolean z10 = mCarAirState.bRightSeatHotLevel > 0 || mCarAirState.byRightColdLevel > 0;
        if (dayNightImageBtnDrawable2 != null) {
            dayNightImageBtnDrawable2.onBtnSelect(z10);
        }
        DayNightTextView dayNightTextView = (DayNightTextView) this.mView.findViewById(R.id.tvLeftSeatVal);
        if (mCarAirState.bLeftSeatHotLevel == 0 && mCarAirState.byLeftColdLevel == 0) {
            if (dayNightTextView != null) {
                dayNightTextView.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        } else if (mCarAirState.bLeftSeatHotLevel > 0) {
            if (dayNightTextView != null) {
                dayNightTextView.setText("+" + mCarAirState.bLeftSeatHotLevel);
            }
        } else if (dayNightTextView != null) {
            dayNightTextView.setText("-" + mCarAirState.byLeftColdLevel);
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) this.mView.findViewById(R.id.tvRightSeatVal);
        if (mCarAirState.bRightSeatHotLevel == 0 && mCarAirState.byRightColdLevel == 0) {
            if (dayNightTextView2 != null) {
                dayNightTextView2.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        } else if (mCarAirState.bRightSeatHotLevel > 0) {
            if (dayNightTextView2 != null) {
                dayNightTextView2.setText("+" + mCarAirState.bRightSeatHotLevel);
            }
        } else if (dayNightTextView2 != null) {
            dayNightTextView2.setText("-" + mCarAirState.byRightColdLevel);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnLeftRearSeatPower);
        boolean z11 = mCarAirState.bRearLeftSeatheatLevel > 0 || mCarAirState.bRearLeftSeatColdLevel > 0;
        if (dayNightImageBtnDrawable3 != null) {
            dayNightImageBtnDrawable3.onBtnSelect(z11);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRightRearSeatPower);
        boolean z12 = mCarAirState.bRearRightSeatheatLevel > 0 || mCarAirState.bRearRightSeatColdLevel > 0;
        if (dayNightImageBtnDrawable4 != null) {
            dayNightImageBtnDrawable4.onBtnSelect(z12);
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) this.mView.findViewById(R.id.tvLeftRearSeatVal);
        if (mCarAirState.bRearLeftSeatheatLevel == 0 && mCarAirState.bRearLeftSeatColdLevel == 0) {
            if (dayNightTextView3 != null) {
                dayNightTextView3.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        } else if (mCarAirState.bRearLeftSeatheatLevel > 0) {
            if (dayNightTextView3 != null) {
                dayNightTextView3.setText("+" + mCarAirState.bRearLeftSeatheatLevel);
            }
        } else if (dayNightTextView3 != null) {
            dayNightTextView3.setText("-" + mCarAirState.bRearLeftSeatColdLevel);
        }
        DayNightTextView dayNightTextView4 = (DayNightTextView) this.mView.findViewById(R.id.tvRightRearSeatVal);
        if (mCarAirState.bRearRightSeatheatLevel == 0 && mCarAirState.bRearRightSeatColdLevel == 0) {
            if (dayNightTextView4 != null) {
                dayNightTextView4.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        } else if (mCarAirState.bRearRightSeatheatLevel > 0) {
            if (dayNightTextView4 != null) {
                dayNightTextView4.setText("+" + mCarAirState.bRearRightSeatheatLevel);
            }
        } else if (dayNightTextView4 != null) {
            dayNightTextView4.setText("-" + mCarAirState.bRearRightSeatColdLevel);
        }
        WgtSetShowHide(R.id.chkLeftSeatMidHotCold, true);
        WgtSetShowHide(R.id.rlLeftSeatMidHotCold, true);
        WgtSetShowHide(R.id.chkLeftSeatDownHotCold, true);
        WgtSetShowHide(R.id.rlLeftSeatDownHotCold, true);
        int i4 = mCarAirState.bLeftSeatHips;
        if (i4 == 0) {
            WgtSetShowHide(R.id.chkLeftSeatMidHotCold, false);
            WgtSetShowHide(R.id.rlLeftSeatMidHotCold, false);
            WgtSetShowHide(R.id.chkLeftSeatDownHotCold, false);
            WgtSetShowHide(R.id.rlLeftSeatDownHotCold, false);
        } else {
            if (i4 == 1) {
                WgtSetCheckBox(R.id.chkLeftSeatMidHotCold, false);
                WgtSetCheckBox(R.id.chkLeftSeatDownHotCold, true);
                z = false;
                z2 = true;
            } else if (i4 != 2) {
                if (i4 == 3) {
                    WgtSetCheckBox(R.id.chkLeftSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkLeftSeatDownHotCold, true);
                    z = true;
                }
                z2 = z;
            } else {
                WgtSetCheckBox(R.id.chkLeftSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkLeftSeatDownHotCold, false);
                z2 = false;
                z = true;
            }
            WgtSetShowHide(R.id.chkRightSeatMidHotCold, true);
            WgtSetShowHide(R.id.rlRightSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkRightSeatDownHotCold, true);
            WgtSetShowHide(R.id.rlRightSeatDownHotCold, true);
            i = mCarAirState.bRightSeatHips;
            if (i != 0) {
                WgtSetShowHide(R.id.chkRightSeatMidHotCold, false);
                WgtSetShowHide(R.id.rlRightSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkRightSeatDownHotCold, false);
                WgtSetShowHide(R.id.rlRightSeatDownHotCold, false);
            } else {
                if (i != 1) {
                    WgtSetCheckBox(R.id.chkRightSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkRightSeatDownHotCold, true);
                    z3 = false;
                    z4 = true;
                } else if (i != 2) {
                    if (i != 3) {
                        WgtSetCheckBox(R.id.chkRightSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightSeatDownHotCold, true);
                        z3 = true;
                    }
                    z4 = z3;
                } else {
                    WgtSetCheckBox(R.id.chkRightSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightSeatDownHotCold, false);
                    z4 = false;
                    z3 = true;
                }
                iArr = new int[]{R.drawable.chwy_ui4_air_zuokaobeijiare_1, R.drawable.chwy_ui4_air_zuokaobeijiare_2, R.drawable.chwy_ui4_air_zuokaobeijiare_3};
                iArr2 = new int[]{R.drawable.chwy_ui4_air_zuokaobeizhileng_1, R.drawable.chwy_ui4_air_zuokaobeizhileng_2, R.drawable.chwy_ui4_air_zuokaobeizhileng_3};
                iArr3 = new int[]{R.drawable.chwy_ui4_air_zuopigujiare_1, R.drawable.chwy_ui4_air_zuopigujiare_2, R.drawable.chwy_ui4_air_zuopigujiare_3};
                iArr4 = new int[]{R.drawable.chwy_ui4_air_zuopiguzhileng_1, R.drawable.chwy_ui4_air_zuopiguzhileng_2, R.drawable.chwy_ui4_air_zuopiguzhileng_3};
                imageView = (ImageView) this.mView.findViewById(R.id.vwLeftSeatMidHotCold);
                if (z) {
                    if (mCarAirState.bLeftSeatHotLevel > 0 && mCarAirState.bLeftSeatHotLevel <= 3 && imageView != null) {
                        imageView.setBackgroundResource(iArr[mCarAirState.bLeftSeatHotLevel - 1]);
                    }
                    if (mCarAirState.byLeftColdLevel > 0 && mCarAirState.byLeftColdLevel <= 3 && imageView != null) {
                        imageView.setBackgroundResource(iArr2[mCarAirState.byLeftColdLevel - 1]);
                    }
                    if (mCarAirState.bLeftSeatHotLevel == 0 && mCarAirState.byLeftColdLevel == 0 && imageView != null) {
                        imageView.setBackground(null);
                    }
                } else if (imageView != null) {
                    imageView.setBackground(null);
                }
                imageView2 = (ImageView) this.mView.findViewById(R.id.vwLeftSeatDownHotCold);
                if (z2) {
                    if (mCarAirState.bLeftSeatHotLevel > 0 && mCarAirState.bLeftSeatHotLevel <= 3 && imageView2 != null) {
                        imageView2.setBackgroundResource(iArr3[mCarAirState.bLeftSeatHotLevel - 1]);
                    }
                    if (mCarAirState.byLeftColdLevel > 0 && mCarAirState.byLeftColdLevel <= 3 && imageView2 != null) {
                        imageView2.setBackgroundResource(iArr4[mCarAirState.byLeftColdLevel - 1]);
                    }
                    if (mCarAirState.bLeftSeatHotLevel == 0 && mCarAirState.byLeftColdLevel == 0 && imageView2 != null) {
                        imageView2.setBackground(null);
                    }
                } else if (imageView2 != null) {
                    imageView2.setBackground(null);
                }
                iArr5 = new int[]{R.drawable.chwy_ui4_air_youkaobeijiare_1, R.drawable.chwy_ui4_air_youkaobeijiare_2, R.drawable.chwy_ui4_air_youkaobeijiare_3};
                iArr6 = new int[]{R.drawable.chwy_ui4_air_youkaobeizhileng_1, R.drawable.chwy_ui4_air_youkaobeizhileng_2, R.drawable.chwy_ui4_air_youkaobeizhileng_3};
                iArr7 = new int[]{R.drawable.chwy_ui4_air_youpigujiare_1, R.drawable.chwy_ui4_air_youpigujiare_2, R.drawable.chwy_ui4_air_youpigujiare_3};
                iArr8 = new int[]{R.drawable.chwy_ui4_air_youpiguzhileng_1, R.drawable.chwy_ui4_air_youpiguzhileng_2, R.drawable.chwy_ui4_air_youpiguzhileng_3};
                imageView3 = (ImageView) this.mView.findViewById(R.id.vwRightSeatMidHotCold);
                if (z3) {
                    if (mCarAirState.bRightSeatHotLevel > 0 && mCarAirState.bRightSeatHotLevel <= 3 && imageView3 != null) {
                        imageView3.setBackgroundResource(iArr5[mCarAirState.bRightSeatHotLevel - 1]);
                    }
                    if (mCarAirState.byRightColdLevel > 0 && mCarAirState.byRightColdLevel <= 3 && imageView3 != null) {
                        imageView3.setBackgroundResource(iArr6[mCarAirState.byRightColdLevel - 1]);
                    }
                    if (mCarAirState.bRightSeatHotLevel == 0 && mCarAirState.byRightColdLevel == 0 && imageView3 != null) {
                        imageView3.setBackground(null);
                    }
                } else if (imageView3 != null) {
                    imageView3.setBackground(null);
                }
                imageView4 = (ImageView) this.mView.findViewById(R.id.vwRightSeatDownHotCold);
                if (z4) {
                    if (mCarAirState.bRightSeatHotLevel > 0 && mCarAirState.bRightSeatHotLevel <= 3 && imageView4 != null) {
                        imageView4.setBackgroundResource(iArr7[mCarAirState.bRightSeatHotLevel - 1]);
                    }
                    if (mCarAirState.byRightColdLevel > 0 && mCarAirState.byRightColdLevel <= 3 && imageView4 != null) {
                        imageView4.setBackgroundResource(iArr8[mCarAirState.byRightColdLevel - 1]);
                    }
                    if (mCarAirState.bRightSeatHotLevel == 0 && mCarAirState.byRightColdLevel == 0 && imageView4 != null) {
                        imageView4.setBackground(null);
                    }
                } else if (imageView4 != null) {
                    imageView4.setBackground(null);
                }
                WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, true);
                WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, true);
                i2 = mCarAirState.bRearLeftSeatHips;
                if (i2 != 0) {
                    WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, false);
                    WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, false);
                } else {
                    if (i2 != 1) {
                        z6 = false;
                        WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, false);
                        WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                        z5 = true;
                    } else if (i2 != 2) {
                        WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, false);
                        z5 = false;
                        z6 = true;
                    } else if (i2 != 3) {
                        WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                        z5 = true;
                        z6 = true;
                    }
                    WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
                    i3 = mCarAirState.bRearRightSeatHips;
                    if (i3 != 0) {
                        z7 = false;
                        WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                        WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
                    } else {
                        if (i3 != 1) {
                            z7 = false;
                            WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                            WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                            z8 = true;
                        } else if (i3 != 2) {
                            WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                            WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                            z8 = false;
                            z7 = true;
                        } else if (i3 != 3) {
                            z7 = false;
                        } else {
                            WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                            WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                            z8 = true;
                            z7 = true;
                        }
                        imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                        if (z6) {
                            if (mCarAirState.bRearLeftSeatheatLevel > 0 && mCarAirState.bRearLeftSeatheatLevel <= 3 && imageView5 != null) {
                                imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                            }
                            if (mCarAirState.bRearLeftSeatColdLevel > 0 && mCarAirState.bRearLeftSeatColdLevel <= 3 && imageView5 != null) {
                                imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                            }
                            if (mCarAirState.bRearLeftSeatheatLevel == 0 && mCarAirState.bRearLeftSeatColdLevel == 0 && imageView5 != null) {
                                imageView5.setBackground(null);
                            }
                        } else if (imageView5 != null) {
                            imageView5.setBackground(null);
                        }
                        imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                        if (z5) {
                            if (mCarAirState.bRearLeftSeatheatLevel > 0 && mCarAirState.bRearLeftSeatheatLevel <= 3 && imageView6 != null) {
                                imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                            }
                            if (mCarAirState.bRearLeftSeatColdLevel > 0 && mCarAirState.bRearLeftSeatColdLevel <= 3 && imageView6 != null) {
                                imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                            }
                            if (mCarAirState.bRearLeftSeatheatLevel == 0 && mCarAirState.bRearLeftSeatColdLevel == 0 && imageView6 != null) {
                                imageView6.setBackground(null);
                            }
                        } else if (imageView6 != null) {
                            imageView6.setBackground(null);
                        }
                        imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                        if (z7) {
                            if (mCarAirState.bRearRightSeatheatLevel > 0 && mCarAirState.bRearRightSeatheatLevel <= 3 && imageView7 != null) {
                                imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                            }
                            if (mCarAirState.bRearRightSeatColdLevel > 0 && mCarAirState.bRearRightSeatColdLevel <= 3 && imageView7 != null) {
                                imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                            }
                            if (mCarAirState.bRearRightSeatheatLevel == 0 && mCarAirState.bRearRightSeatColdLevel == 0 && imageView7 != null) {
                                imageView7.setBackground(null);
                            }
                        } else if (imageView7 != null) {
                            imageView7.setBackground(null);
                        }
                        imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                        if (z8) {
                            if (imageView8 != null) {
                                imageView8.setBackground(null);
                            }
                        }
                        if (mCarAirState.bRearRightSeatheatLevel > 0 && mCarAirState.bRearRightSeatheatLevel <= 3 && imageView8 != null) {
                            imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0 && mCarAirState.bRearRightSeatColdLevel <= 3 && imageView8 != null) {
                            imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0 || mCarAirState.bRearRightSeatColdLevel != 0 || imageView8 == null) {
                            return;
                        }
                        imageView8.setBackground(null);
                        return;
                    }
                    z8 = z7;
                    imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                    if (z6) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView5.setBackground(null);
                        }
                    } else if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                    if (z5) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView6.setBackground(null);
                        }
                    } else if (imageView6 != null) {
                        imageView6.setBackground(null);
                    }
                    imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                    if (z7) {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                            imageView7.setBackground(null);
                        }
                    } else if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                    if (z8) {
                        if (imageView8 != null) {
                            imageView8.setBackground(null);
                        }
                    } else {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        }
                    }
                }
                z5 = false;
                z6 = false;
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
                i3 = mCarAirState.bRearRightSeatHips;
                if (i3 != 0) {
                    z7 = false;
                    WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
                } else {
                    if (i3 != 1) {
                        z7 = false;
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                    } else if (i3 != 2) {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                        z8 = false;
                        z7 = true;
                    } else if (i3 != 3) {
                        z7 = false;
                    } else {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                        z7 = true;
                    }
                    imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                    if (z6) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView5.setBackground(null);
                        }
                    } else if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                    if (z5) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView6.setBackground(null);
                        }
                    } else if (imageView6 != null) {
                        imageView6.setBackground(null);
                    }
                    imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                    if (z7) {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                            imageView7.setBackground(null);
                        }
                    } else if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                    if (z8) {
                        if (imageView8 != null) {
                            imageView8.setBackground(null);
                        }
                    } else {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        }
                    }
                }
                z8 = z7;
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z3 = false;
            z4 = z3;
            iArr = new int[]{R.drawable.chwy_ui4_air_zuokaobeijiare_1, R.drawable.chwy_ui4_air_zuokaobeijiare_2, R.drawable.chwy_ui4_air_zuokaobeijiare_3};
            iArr2 = new int[]{R.drawable.chwy_ui4_air_zuokaobeizhileng_1, R.drawable.chwy_ui4_air_zuokaobeizhileng_2, R.drawable.chwy_ui4_air_zuokaobeizhileng_3};
            iArr3 = new int[]{R.drawable.chwy_ui4_air_zuopigujiare_1, R.drawable.chwy_ui4_air_zuopigujiare_2, R.drawable.chwy_ui4_air_zuopigujiare_3};
            iArr4 = new int[]{R.drawable.chwy_ui4_air_zuopiguzhileng_1, R.drawable.chwy_ui4_air_zuopiguzhileng_2, R.drawable.chwy_ui4_air_zuopiguzhileng_3};
            imageView = (ImageView) this.mView.findViewById(R.id.vwLeftSeatMidHotCold);
            if (z) {
                if (mCarAirState.bLeftSeatHotLevel > 0) {
                    imageView.setBackgroundResource(iArr[mCarAirState.bLeftSeatHotLevel - 1]);
                }
                if (mCarAirState.byLeftColdLevel > 0) {
                    imageView.setBackgroundResource(iArr2[mCarAirState.byLeftColdLevel - 1]);
                }
                if (mCarAirState.bLeftSeatHotLevel == 0) {
                    imageView.setBackground(null);
                }
            } else if (imageView != null) {
                imageView.setBackground(null);
            }
            imageView2 = (ImageView) this.mView.findViewById(R.id.vwLeftSeatDownHotCold);
            if (z2) {
                if (mCarAirState.bLeftSeatHotLevel > 0) {
                    imageView2.setBackgroundResource(iArr3[mCarAirState.bLeftSeatHotLevel - 1]);
                }
                if (mCarAirState.byLeftColdLevel > 0) {
                    imageView2.setBackgroundResource(iArr4[mCarAirState.byLeftColdLevel - 1]);
                }
                if (mCarAirState.bLeftSeatHotLevel == 0) {
                    imageView2.setBackground(null);
                }
            } else if (imageView2 != null) {
                imageView2.setBackground(null);
            }
            iArr5 = new int[]{R.drawable.chwy_ui4_air_youkaobeijiare_1, R.drawable.chwy_ui4_air_youkaobeijiare_2, R.drawable.chwy_ui4_air_youkaobeijiare_3};
            iArr6 = new int[]{R.drawable.chwy_ui4_air_youkaobeizhileng_1, R.drawable.chwy_ui4_air_youkaobeizhileng_2, R.drawable.chwy_ui4_air_youkaobeizhileng_3};
            iArr7 = new int[]{R.drawable.chwy_ui4_air_youpigujiare_1, R.drawable.chwy_ui4_air_youpigujiare_2, R.drawable.chwy_ui4_air_youpigujiare_3};
            iArr8 = new int[]{R.drawable.chwy_ui4_air_youpiguzhileng_1, R.drawable.chwy_ui4_air_youpiguzhileng_2, R.drawable.chwy_ui4_air_youpiguzhileng_3};
            imageView3 = (ImageView) this.mView.findViewById(R.id.vwRightSeatMidHotCold);
            if (z3) {
                if (mCarAirState.bRightSeatHotLevel > 0) {
                    imageView3.setBackgroundResource(iArr5[mCarAirState.bRightSeatHotLevel - 1]);
                }
                if (mCarAirState.byRightColdLevel > 0) {
                    imageView3.setBackgroundResource(iArr6[mCarAirState.byRightColdLevel - 1]);
                }
                if (mCarAirState.bRightSeatHotLevel == 0) {
                    imageView3.setBackground(null);
                }
            } else if (imageView3 != null) {
                imageView3.setBackground(null);
            }
            imageView4 = (ImageView) this.mView.findViewById(R.id.vwRightSeatDownHotCold);
            if (z4) {
                if (mCarAirState.bRightSeatHotLevel > 0) {
                    imageView4.setBackgroundResource(iArr7[mCarAirState.bRightSeatHotLevel - 1]);
                }
                if (mCarAirState.byRightColdLevel > 0) {
                    imageView4.setBackgroundResource(iArr8[mCarAirState.byRightColdLevel - 1]);
                }
                if (mCarAirState.bRightSeatHotLevel == 0) {
                    imageView4.setBackground(null);
                }
            } else if (imageView4 != null) {
                imageView4.setBackground(null);
            }
            WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, true);
            i2 = mCarAirState.bRearLeftSeatHips;
            if (i2 != 0) {
                WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, false);
            } else {
                if (i2 != 1) {
                    z6 = false;
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                    z5 = true;
                } else if (i2 != 2) {
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, false);
                    z5 = false;
                    z6 = true;
                } else if (i2 != 3) {
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                    z5 = true;
                    z6 = true;
                }
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
                i3 = mCarAirState.bRearRightSeatHips;
                if (i3 != 0) {
                    z7 = false;
                    WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
                } else {
                    if (i3 != 1) {
                        z7 = false;
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                    } else if (i3 != 2) {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                        z8 = false;
                        z7 = true;
                    } else if (i3 != 3) {
                        z7 = false;
                    } else {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                        z7 = true;
                    }
                    imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                    if (z6) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView5.setBackground(null);
                        }
                    } else if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                    if (z5) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView6.setBackground(null);
                        }
                    } else if (imageView6 != null) {
                        imageView6.setBackground(null);
                    }
                    imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                    if (z7) {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                            imageView7.setBackground(null);
                        }
                    } else if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                    if (z8) {
                        if (imageView8 != null) {
                            imageView8.setBackground(null);
                        }
                    } else {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        }
                    }
                }
                z8 = z7;
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z5 = false;
            z6 = false;
            WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
            i3 = mCarAirState.bRearRightSeatHips;
            if (i3 != 0) {
                z7 = false;
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
            } else {
                if (i3 != 1) {
                    z7 = false;
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                } else if (i3 != 2) {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                    z8 = false;
                    z7 = true;
                } else if (i3 != 3) {
                    z7 = false;
                } else {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                    z7 = true;
                }
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z8 = z7;
            imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
            if (z6) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView5.setBackground(null);
                }
            } else if (imageView5 != null) {
                imageView5.setBackground(null);
            }
            imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
            if (z5) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView6.setBackground(null);
                }
            } else if (imageView6 != null) {
                imageView6.setBackground(null);
            }
            imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
            if (z7) {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    imageView7.setBackground(null);
                }
            } else if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
            if (z8) {
                if (imageView8 != null) {
                    imageView8.setBackground(null);
                }
            } else {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                }
            }
        }
        z = false;
        z2 = z;
        WgtSetShowHide(R.id.chkRightSeatMidHotCold, true);
        WgtSetShowHide(R.id.rlRightSeatMidHotCold, true);
        WgtSetShowHide(R.id.chkRightSeatDownHotCold, true);
        WgtSetShowHide(R.id.rlRightSeatDownHotCold, true);
        i = mCarAirState.bRightSeatHips;
        if (i != 0) {
            WgtSetShowHide(R.id.chkRightSeatMidHotCold, false);
            WgtSetShowHide(R.id.rlRightSeatMidHotCold, false);
            WgtSetShowHide(R.id.chkRightSeatDownHotCold, false);
            WgtSetShowHide(R.id.rlRightSeatDownHotCold, false);
        } else {
            if (i != 1) {
                WgtSetCheckBox(R.id.chkRightSeatMidHotCold, false);
                WgtSetCheckBox(R.id.chkRightSeatDownHotCold, true);
                z3 = false;
                z4 = true;
            } else if (i != 2) {
                if (i != 3) {
                    WgtSetCheckBox(R.id.chkRightSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightSeatDownHotCold, true);
                    z3 = true;
                }
                z4 = z3;
            } else {
                WgtSetCheckBox(R.id.chkRightSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkRightSeatDownHotCold, false);
                z4 = false;
                z3 = true;
            }
            iArr = new int[]{R.drawable.chwy_ui4_air_zuokaobeijiare_1, R.drawable.chwy_ui4_air_zuokaobeijiare_2, R.drawable.chwy_ui4_air_zuokaobeijiare_3};
            iArr2 = new int[]{R.drawable.chwy_ui4_air_zuokaobeizhileng_1, R.drawable.chwy_ui4_air_zuokaobeizhileng_2, R.drawable.chwy_ui4_air_zuokaobeizhileng_3};
            iArr3 = new int[]{R.drawable.chwy_ui4_air_zuopigujiare_1, R.drawable.chwy_ui4_air_zuopigujiare_2, R.drawable.chwy_ui4_air_zuopigujiare_3};
            iArr4 = new int[]{R.drawable.chwy_ui4_air_zuopiguzhileng_1, R.drawable.chwy_ui4_air_zuopiguzhileng_2, R.drawable.chwy_ui4_air_zuopiguzhileng_3};
            imageView = (ImageView) this.mView.findViewById(R.id.vwLeftSeatMidHotCold);
            if (z) {
                if (mCarAirState.bLeftSeatHotLevel > 0) {
                    imageView.setBackgroundResource(iArr[mCarAirState.bLeftSeatHotLevel - 1]);
                }
                if (mCarAirState.byLeftColdLevel > 0) {
                    imageView.setBackgroundResource(iArr2[mCarAirState.byLeftColdLevel - 1]);
                }
                if (mCarAirState.bLeftSeatHotLevel == 0) {
                    imageView.setBackground(null);
                }
            } else if (imageView != null) {
                imageView.setBackground(null);
            }
            imageView2 = (ImageView) this.mView.findViewById(R.id.vwLeftSeatDownHotCold);
            if (z2) {
                if (mCarAirState.bLeftSeatHotLevel > 0) {
                    imageView2.setBackgroundResource(iArr3[mCarAirState.bLeftSeatHotLevel - 1]);
                }
                if (mCarAirState.byLeftColdLevel > 0) {
                    imageView2.setBackgroundResource(iArr4[mCarAirState.byLeftColdLevel - 1]);
                }
                if (mCarAirState.bLeftSeatHotLevel == 0) {
                    imageView2.setBackground(null);
                }
            } else if (imageView2 != null) {
                imageView2.setBackground(null);
            }
            iArr5 = new int[]{R.drawable.chwy_ui4_air_youkaobeijiare_1, R.drawable.chwy_ui4_air_youkaobeijiare_2, R.drawable.chwy_ui4_air_youkaobeijiare_3};
            iArr6 = new int[]{R.drawable.chwy_ui4_air_youkaobeizhileng_1, R.drawable.chwy_ui4_air_youkaobeizhileng_2, R.drawable.chwy_ui4_air_youkaobeizhileng_3};
            iArr7 = new int[]{R.drawable.chwy_ui4_air_youpigujiare_1, R.drawable.chwy_ui4_air_youpigujiare_2, R.drawable.chwy_ui4_air_youpigujiare_3};
            iArr8 = new int[]{R.drawable.chwy_ui4_air_youpiguzhileng_1, R.drawable.chwy_ui4_air_youpiguzhileng_2, R.drawable.chwy_ui4_air_youpiguzhileng_3};
            imageView3 = (ImageView) this.mView.findViewById(R.id.vwRightSeatMidHotCold);
            if (z3) {
                if (mCarAirState.bRightSeatHotLevel > 0) {
                    imageView3.setBackgroundResource(iArr5[mCarAirState.bRightSeatHotLevel - 1]);
                }
                if (mCarAirState.byRightColdLevel > 0) {
                    imageView3.setBackgroundResource(iArr6[mCarAirState.byRightColdLevel - 1]);
                }
                if (mCarAirState.bRightSeatHotLevel == 0) {
                    imageView3.setBackground(null);
                }
            } else if (imageView3 != null) {
                imageView3.setBackground(null);
            }
            imageView4 = (ImageView) this.mView.findViewById(R.id.vwRightSeatDownHotCold);
            if (z4) {
                if (mCarAirState.bRightSeatHotLevel > 0) {
                    imageView4.setBackgroundResource(iArr7[mCarAirState.bRightSeatHotLevel - 1]);
                }
                if (mCarAirState.byRightColdLevel > 0) {
                    imageView4.setBackgroundResource(iArr8[mCarAirState.byRightColdLevel - 1]);
                }
                if (mCarAirState.bRightSeatHotLevel == 0) {
                    imageView4.setBackground(null);
                }
            } else if (imageView4 != null) {
                imageView4.setBackground(null);
            }
            WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, true);
            i2 = mCarAirState.bRearLeftSeatHips;
            if (i2 != 0) {
                WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, false);
            } else {
                if (i2 != 1) {
                    z6 = false;
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                    z5 = true;
                } else if (i2 != 2) {
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, false);
                    z5 = false;
                    z6 = true;
                } else if (i2 != 3) {
                    WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                    z5 = true;
                    z6 = true;
                }
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
                i3 = mCarAirState.bRearRightSeatHips;
                if (i3 != 0) {
                    z7 = false;
                    WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
                } else {
                    if (i3 != 1) {
                        z7 = false;
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                    } else if (i3 != 2) {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                        z8 = false;
                        z7 = true;
                    } else if (i3 != 3) {
                        z7 = false;
                    } else {
                        WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                        WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                        z8 = true;
                        z7 = true;
                    }
                    imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                    if (z6) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView5.setBackground(null);
                        }
                    } else if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                    if (z5) {
                        if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                            imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                            imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                            imageView6.setBackground(null);
                        }
                    } else if (imageView6 != null) {
                        imageView6.setBackground(null);
                    }
                    imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                    if (z7) {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                            imageView7.setBackground(null);
                        }
                    } else if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                    if (z8) {
                        if (imageView8 != null) {
                            imageView8.setBackground(null);
                        }
                    } else {
                        if (mCarAirState.bRearRightSeatheatLevel > 0) {
                            imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatColdLevel > 0) {
                            imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                        }
                        if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        }
                    }
                }
                z8 = z7;
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z5 = false;
            z6 = false;
            WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
            i3 = mCarAirState.bRearRightSeatHips;
            if (i3 != 0) {
                z7 = false;
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
            } else {
                if (i3 != 1) {
                    z7 = false;
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                } else if (i3 != 2) {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                    z8 = false;
                    z7 = true;
                } else if (i3 != 3) {
                    z7 = false;
                } else {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                    z7 = true;
                }
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z8 = z7;
            imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
            if (z6) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView5.setBackground(null);
                }
            } else if (imageView5 != null) {
                imageView5.setBackground(null);
            }
            imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
            if (z5) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView6.setBackground(null);
                }
            } else if (imageView6 != null) {
                imageView6.setBackground(null);
            }
            imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
            if (z7) {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    imageView7.setBackground(null);
                }
            } else if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
            if (z8) {
                if (imageView8 != null) {
                    imageView8.setBackground(null);
                }
            } else {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                }
            }
        }
        z3 = false;
        z4 = z3;
        iArr = new int[]{R.drawable.chwy_ui4_air_zuokaobeijiare_1, R.drawable.chwy_ui4_air_zuokaobeijiare_2, R.drawable.chwy_ui4_air_zuokaobeijiare_3};
        iArr2 = new int[]{R.drawable.chwy_ui4_air_zuokaobeizhileng_1, R.drawable.chwy_ui4_air_zuokaobeizhileng_2, R.drawable.chwy_ui4_air_zuokaobeizhileng_3};
        iArr3 = new int[]{R.drawable.chwy_ui4_air_zuopigujiare_1, R.drawable.chwy_ui4_air_zuopigujiare_2, R.drawable.chwy_ui4_air_zuopigujiare_3};
        iArr4 = new int[]{R.drawable.chwy_ui4_air_zuopiguzhileng_1, R.drawable.chwy_ui4_air_zuopiguzhileng_2, R.drawable.chwy_ui4_air_zuopiguzhileng_3};
        imageView = (ImageView) this.mView.findViewById(R.id.vwLeftSeatMidHotCold);
        if (z) {
            if (mCarAirState.bLeftSeatHotLevel > 0) {
                imageView.setBackgroundResource(iArr[mCarAirState.bLeftSeatHotLevel - 1]);
            }
            if (mCarAirState.byLeftColdLevel > 0) {
                imageView.setBackgroundResource(iArr2[mCarAirState.byLeftColdLevel - 1]);
            }
            if (mCarAirState.bLeftSeatHotLevel == 0) {
                imageView.setBackground(null);
            }
        } else if (imageView != null) {
            imageView.setBackground(null);
        }
        imageView2 = (ImageView) this.mView.findViewById(R.id.vwLeftSeatDownHotCold);
        if (z2) {
            if (mCarAirState.bLeftSeatHotLevel > 0) {
                imageView2.setBackgroundResource(iArr3[mCarAirState.bLeftSeatHotLevel - 1]);
            }
            if (mCarAirState.byLeftColdLevel > 0) {
                imageView2.setBackgroundResource(iArr4[mCarAirState.byLeftColdLevel - 1]);
            }
            if (mCarAirState.bLeftSeatHotLevel == 0) {
                imageView2.setBackground(null);
            }
        } else if (imageView2 != null) {
            imageView2.setBackground(null);
        }
        iArr5 = new int[]{R.drawable.chwy_ui4_air_youkaobeijiare_1, R.drawable.chwy_ui4_air_youkaobeijiare_2, R.drawable.chwy_ui4_air_youkaobeijiare_3};
        iArr6 = new int[]{R.drawable.chwy_ui4_air_youkaobeizhileng_1, R.drawable.chwy_ui4_air_youkaobeizhileng_2, R.drawable.chwy_ui4_air_youkaobeizhileng_3};
        iArr7 = new int[]{R.drawable.chwy_ui4_air_youpigujiare_1, R.drawable.chwy_ui4_air_youpigujiare_2, R.drawable.chwy_ui4_air_youpigujiare_3};
        iArr8 = new int[]{R.drawable.chwy_ui4_air_youpiguzhileng_1, R.drawable.chwy_ui4_air_youpiguzhileng_2, R.drawable.chwy_ui4_air_youpiguzhileng_3};
        imageView3 = (ImageView) this.mView.findViewById(R.id.vwRightSeatMidHotCold);
        if (z3) {
            if (mCarAirState.bRightSeatHotLevel > 0) {
                imageView3.setBackgroundResource(iArr5[mCarAirState.bRightSeatHotLevel - 1]);
            }
            if (mCarAirState.byRightColdLevel > 0) {
                imageView3.setBackgroundResource(iArr6[mCarAirState.byRightColdLevel - 1]);
            }
            if (mCarAirState.bRightSeatHotLevel == 0) {
                imageView3.setBackground(null);
            }
        } else if (imageView3 != null) {
            imageView3.setBackground(null);
        }
        imageView4 = (ImageView) this.mView.findViewById(R.id.vwRightSeatDownHotCold);
        if (z4) {
            if (mCarAirState.bRightSeatHotLevel > 0) {
                imageView4.setBackgroundResource(iArr7[mCarAirState.bRightSeatHotLevel - 1]);
            }
            if (mCarAirState.byRightColdLevel > 0) {
                imageView4.setBackgroundResource(iArr8[mCarAirState.byRightColdLevel - 1]);
            }
            if (mCarAirState.bRightSeatHotLevel == 0) {
                imageView4.setBackground(null);
            }
        } else if (imageView4 != null) {
            imageView4.setBackground(null);
        }
        WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, true);
        WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, true);
        i2 = mCarAirState.bRearLeftSeatHips;
        if (i2 != 0) {
            WgtSetShowHide(R.id.chkLeftRearSeatMidHotCold, false);
            WgtSetShowHide(R.id.chkLeftRearSeatDownHotCold, false);
        } else {
            if (i2 != 1) {
                z6 = false;
                WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, false);
                WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                z5 = true;
            } else if (i2 != 2) {
                WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, false);
                z5 = false;
                z6 = true;
            } else if (i2 != 3) {
                WgtSetCheckBox(R.id.chkLeftRearSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkLeftRearSeatDownHotCold, true);
                z5 = true;
                z6 = true;
            }
            WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
            WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
            i3 = mCarAirState.bRearRightSeatHips;
            if (i3 != 0) {
                z7 = false;
                WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
                WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
            } else {
                if (i3 != 1) {
                    z7 = false;
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                } else if (i3 != 2) {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                    z8 = false;
                    z7 = true;
                } else if (i3 != 3) {
                    z7 = false;
                } else {
                    WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                    WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                    z8 = true;
                    z7 = true;
                }
                imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
                if (z6) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView5.setBackground(null);
                    }
                } else if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
                if (z5) {
                    if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                        imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                        imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                        imageView6.setBackground(null);
                    }
                } else if (imageView6 != null) {
                    imageView6.setBackground(null);
                }
                imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
                if (z7) {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                        imageView7.setBackground(null);
                    }
                } else if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
                if (z8) {
                    if (imageView8 != null) {
                        imageView8.setBackground(null);
                    }
                } else {
                    if (mCarAirState.bRearRightSeatheatLevel > 0) {
                        imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatColdLevel > 0) {
                        imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                    }
                    if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    }
                }
            }
            z8 = z7;
            imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
            if (z6) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView5.setBackground(null);
                }
            } else if (imageView5 != null) {
                imageView5.setBackground(null);
            }
            imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
            if (z5) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView6.setBackground(null);
                }
            } else if (imageView6 != null) {
                imageView6.setBackground(null);
            }
            imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
            if (z7) {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    imageView7.setBackground(null);
                }
            } else if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
            if (z8) {
                if (imageView8 != null) {
                    imageView8.setBackground(null);
                }
            } else {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                }
            }
        }
        z5 = false;
        z6 = false;
        WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, true);
        WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, true);
        i3 = mCarAirState.bRearRightSeatHips;
        if (i3 != 0) {
            z7 = false;
            WgtSetShowHide(R.id.chkRightRearSeatMidHotCold, false);
            WgtSetShowHide(R.id.chkRightRearSeatDownHotCold, false);
        } else {
            if (i3 != 1) {
                z7 = false;
                WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, false);
                WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                z8 = true;
            } else if (i3 != 2) {
                WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, false);
                z8 = false;
                z7 = true;
            } else if (i3 != 3) {
                z7 = false;
            } else {
                WgtSetCheckBox(R.id.chkRightRearSeatMidHotCold, true);
                WgtSetCheckBox(R.id.chkRightRearSeatDownHotCold, true);
                z8 = true;
                z7 = true;
            }
            imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
            if (z6) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView5.setBackground(null);
                }
            } else if (imageView5 != null) {
                imageView5.setBackground(null);
            }
            imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
            if (z5) {
                if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                    imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                    imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                    imageView6.setBackground(null);
                }
            } else if (imageView6 != null) {
                imageView6.setBackground(null);
            }
            imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
            if (z7) {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                    imageView7.setBackground(null);
                }
            } else if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
            if (z8) {
                if (imageView8 != null) {
                    imageView8.setBackground(null);
                }
            } else {
                if (mCarAirState.bRearRightSeatheatLevel > 0) {
                    imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatColdLevel > 0) {
                    imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
                }
                if (mCarAirState.bRearRightSeatheatLevel == 0) {
                }
            }
        }
        z8 = z7;
        imageView5 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatMidHotCold);
        if (z6) {
            if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                imageView5.setBackgroundResource(iArr[mCarAirState.bRearLeftSeatheatLevel - 1]);
            }
            if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                imageView5.setBackgroundResource(iArr2[mCarAirState.bRearLeftSeatColdLevel - 1]);
            }
            if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                imageView5.setBackground(null);
            }
        } else if (imageView5 != null) {
            imageView5.setBackground(null);
        }
        imageView6 = (ImageView) this.mView.findViewById(R.id.vwLeftRearSeatDownHotCold);
        if (z5) {
            if (mCarAirState.bRearLeftSeatheatLevel > 0) {
                imageView6.setBackgroundResource(iArr3[mCarAirState.bRearLeftSeatheatLevel - 1]);
            }
            if (mCarAirState.bRearLeftSeatColdLevel > 0) {
                imageView6.setBackgroundResource(iArr4[mCarAirState.bRearLeftSeatColdLevel - 1]);
            }
            if (mCarAirState.bRearLeftSeatheatLevel == 0) {
                imageView6.setBackground(null);
            }
        } else if (imageView6 != null) {
            imageView6.setBackground(null);
        }
        imageView7 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatMidHotCold);
        if (z7) {
            if (mCarAirState.bRearRightSeatheatLevel > 0) {
                imageView7.setBackgroundResource(iArr5[mCarAirState.bRearRightSeatheatLevel - 1]);
            }
            if (mCarAirState.bRearRightSeatColdLevel > 0) {
                imageView7.setBackgroundResource(iArr6[mCarAirState.bRearRightSeatColdLevel - 1]);
            }
            if (mCarAirState.bRearRightSeatheatLevel == 0) {
                imageView7.setBackground(null);
            }
        } else if (imageView7 != null) {
            imageView7.setBackground(null);
        }
        imageView8 = (ImageView) this.mView.findViewById(R.id.vwRightRearSeatDownHotCold);
        if (z8) {
            if (imageView8 != null) {
                imageView8.setBackground(null);
            }
        } else {
            if (mCarAirState.bRearRightSeatheatLevel > 0) {
                imageView8.setBackgroundResource(iArr7[mCarAirState.bRearRightSeatheatLevel - 1]);
            }
            if (mCarAirState.bRearRightSeatColdLevel > 0) {
                imageView8.setBackgroundResource(iArr8[mCarAirState.bRearRightSeatColdLevel - 1]);
            }
            if (mCarAirState.bRearRightSeatheatLevel == 0) {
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

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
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
