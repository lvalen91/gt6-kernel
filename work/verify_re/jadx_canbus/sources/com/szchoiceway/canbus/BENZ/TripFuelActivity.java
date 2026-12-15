package com.szchoiceway.canbus.BENZ;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class TripFuelActivity extends Activity implements View.OnClickListener {
    private static final String TAG = "TripFuelActivity";
    private stBasicInfo mStBasicInfo;
    private String title;
    private CarSetModule mModule = new CarSetModule();
    private int mUINumber = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.TripFuelActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            TripFuelActivity.this.onRefreshView();
        }
    };

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(CanUtils.CAN_CAR_TIRP_INFO)) {
                TripFuelActivity.this.mhandler.sendMessage(TripFuelActivity.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mUINumber = ((CanApp) getApplication()).getmUINumber();
        Log.i(TAG, "onCreate:mUINumber =  " + this.mUINumber);
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        setContentView(R.layout.dialog_trip_fuel);
        this.title = getIntent().getStringExtra("title");
        onRefreshView();
        registerReceiver();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(CanUtils.CAN_CAR_TIRP_INFO);
        registerReceiver(this.mModule, intentFilter);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.mModule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView() {
        this.mStBasicInfo = TDLandRoverCan.GetstBasicInfo();
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvTitle);
        if (AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(this.title)) {
            if (this.mStBasicInfo.mDay3 < 0 || this.mStBasicInfo.mDay3 > 31 || this.mStBasicInfo.mMouth3 < 0 || this.mStBasicInfo.mMouth3 > 12 || this.mStBasicInfo.mHour3 > 24 || this.mStBasicInfo.mHour3 < 0 || this.mStBasicInfo.mMinth3 > 60 || this.mStBasicInfo.mMinth3 < 0 || this.mStBasicInfo.mYear3 < 0 || this.mStBasicInfo.mYear3 > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_1, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(getString(R.string.lbl_journey_1, new Object[]{((int) this.mStBasicInfo.mDay3) + "/" + ((int) this.mStBasicInfo.mMouth3) + "/" + this.mStBasicInfo.mYear3 + "," + ((int) this.mStBasicInfo.mHour3) + ":" + ((int) this.mStBasicInfo.mMinth3)}));
            }
            initTrip1View();
        } else if (AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE.equals(this.title)) {
            if (this.mStBasicInfo.mDay4 < 0 || this.mStBasicInfo.mDay4 > 31 || this.mStBasicInfo.mMouth4 < 0 || this.mStBasicInfo.mMouth4 > 12 || this.mStBasicInfo.mHour4 > 24 || this.mStBasicInfo.mHour4 < 0 || this.mStBasicInfo.mMinth4 > 60 || this.mStBasicInfo.mMinth4 < 0 || this.mStBasicInfo.mYear4 < 0 || this.mStBasicInfo.mYear4 > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_2, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(String.format(getString(R.string.lbl_journey_2), ((int) this.mStBasicInfo.mDay4) + "/" + ((int) this.mStBasicInfo.mMouth4) + "/" + this.mStBasicInfo.mYear4 + "," + ((int) this.mStBasicInfo.mHour4) + ":" + ((int) this.mStBasicInfo.mMinth4)));
            }
            initTrip2View();
        } else if ("3".equals(this.title)) {
            if (this.mStBasicInfo.mDay5 < 0 || this.mStBasicInfo.mDay5 > 31 || this.mStBasicInfo.mMouth5 < 0 || this.mStBasicInfo.mMouth5 > 12 || this.mStBasicInfo.mHour5 > 24 || this.mStBasicInfo.mHour5 < 0 || this.mStBasicInfo.mMinth5 > 60 || this.mStBasicInfo.mMinth5 < 0 || this.mStBasicInfo.mYear5 < 0 || this.mStBasicInfo.mYear5 > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_3, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(String.format(getString(R.string.lbl_journey_3), ((int) this.mStBasicInfo.mDay5) + "/" + ((int) this.mStBasicInfo.mMouth5) + "/" + this.mStBasicInfo.mYear5 + "," + ((int) this.mStBasicInfo.mHour5) + ":" + ((int) this.mStBasicInfo.mMinth5)));
            }
            initTrip3View();
        } else if ("优".equals(this.title)) {
            if (this.mStBasicInfo.mDay < 0 || this.mStBasicInfo.mDay > 31 || this.mStBasicInfo.mMouth < 0 || this.mStBasicInfo.mMouth > 12 || this.mStBasicInfo.mHour > 24 || this.mStBasicInfo.mHour < 0 || this.mStBasicInfo.mMinth > 60 || this.mStBasicInfo.mMinth < 0 || this.mStBasicInfo.mYear < 0 || this.mStBasicInfo.mYear > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_optimal, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(getString(R.string.lbl_journey_optimal, new Object[]{((int) this.mStBasicInfo.mDay) + "/" + ((int) this.mStBasicInfo.mMouth) + "/" + this.mStBasicInfo.mYear + "," + ((int) this.mStBasicInfo.mHour) + ":" + ((int) this.mStBasicInfo.mMinth)}));
            }
            initTripYouView();
        } else if ("A".equals(this.title)) {
            if (this.mStBasicInfo.mDay1 < 0 || this.mStBasicInfo.mDay1 > 31 || this.mStBasicInfo.mMouth1 < 0 || this.mStBasicInfo.mMouth1 > 12 || this.mStBasicInfo.mHour1 > 24 || this.mStBasicInfo.mHour1 < 0 || this.mStBasicInfo.mMinth1 > 60 || this.mStBasicInfo.mMinth1 < 0 || this.mStBasicInfo.mYear1 < 0 || this.mStBasicInfo.mYear1 > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_a, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(getString(R.string.lbl_journey_a, new Object[]{((int) this.mStBasicInfo.mDay1) + "/" + ((int) this.mStBasicInfo.mMouth1) + "/" + this.mStBasicInfo.mYear1 + "," + ((int) this.mStBasicInfo.mHour1) + ":" + ((int) this.mStBasicInfo.mMinth1)}));
            }
            TextView textView = (TextView) findViewById(R.id.tvDel);
            if (textView != null) {
                textView.setText(getString(R.string.lbl_clear_jouA));
            }
            initTripAView();
        } else if ("B".equals(this.title)) {
            if (this.mStBasicInfo.mDay2 < 0 || this.mStBasicInfo.mDay2 > 31 || this.mStBasicInfo.mMouth2 < 0 || this.mStBasicInfo.mMouth2 > 12 || this.mStBasicInfo.mHour2 > 24 || this.mStBasicInfo.mHour2 < 0 || this.mStBasicInfo.mMinth2 > 60 || this.mStBasicInfo.mMinth2 < 0 || this.mStBasicInfo.mYear2 < 0 || this.mStBasicInfo.mYear2 > 2137) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText(getString(R.string.lbl_journey_b, new Object[]{"--"}));
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(getString(R.string.lbl_journey_b, new Object[]{((int) this.mStBasicInfo.mDay2) + "/" + ((int) this.mStBasicInfo.mMouth2) + "/" + this.mStBasicInfo.mYear2 + "," + ((int) this.mStBasicInfo.mHour2) + ":" + ((int) this.mStBasicInfo.mMinth2)}));
            }
            TextView textView2 = (TextView) findViewById(R.id.tvDel);
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_clear_jouB));
            }
            initTripBView();
        } else if ("本".equals(this.title)) {
            if (dayNightTextView != null) {
                dayNightTextView.setText(R.string.lbl_journey_current);
            }
            initTripBenView();
            TextView textView3 = (TextView) findViewById(R.id.tvDel);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        View viewFindViewById = findViewById(R.id.tvQuick);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        View viewFindViewById2 = findViewById(R.id.tvDel);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
    }

    private void initTripBenView() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance >= 0.0f && this.mStBasicInfo.mTirpDistance <= 26214.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed > 0 && this.mStBasicInfo.mTripSpeed <= 509) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuel <= 99.9d && this.mStBasicInfo.mTripFuel > 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuel + "";
                if (this.mStBasicInfo.mFuelUnit == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop > 4194302 || this.mStBasicInfo.mTripTimerStop < 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal1 >= 1.0f && this.mStBasicInfo.mTripAverageVal1 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal1);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal1 >= 1.0d && this.mStBasicInfo.mTripBrakeVal1 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal1);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTripBView() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance3 >= 0.0f && this.mStBasicInfo.mTirpDistance3 <= 26214.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance3 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit3 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit3 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed3 > 0 && this.mStBasicInfo.mTripSpeed3 <= 509) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed3 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit3 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit3 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuelB <= 99.9d && this.mStBasicInfo.mTripFuelB >= 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuelB + "";
                if (this.mStBasicInfo.mFuelUnit3 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit3 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit3 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit3 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit3 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit3 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop3 > 4194302 || this.mStBasicInfo.mTripTimerStop3 <= 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop3 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop3 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop3 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal3 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal3 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal3);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal4 >= 1.0f && this.mStBasicInfo.mTripAverageVal4 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal4);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal4 >= 1.0d && this.mStBasicInfo.mTripBrakeVal4 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal4);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTripAView() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance2 >= 0.0f && this.mStBasicInfo.mTirpDistance2 <= 26214.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance2 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit2 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit2 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed2 >= 0 && this.mStBasicInfo.mTripSpeed2 <= 509) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed2 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit2 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit2 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuelA > 0.0f && this.mStBasicInfo.mTripFuelA <= 999.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuelA + "";
                if (this.mStBasicInfo.mFuelUnit2 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit2 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit2 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit2 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit2 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit2 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop2 > 4194302 || this.mStBasicInfo.mTripTimerStop2 < 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop2 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop2 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop2 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal2 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal2 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal2);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal3 >= 1.0f && this.mStBasicInfo.mTripAverageVal3 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal3);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal3 >= 1.0d && this.mStBasicInfo.mTripBrakeVal3 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal3);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTripYouView() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance1 >= 0.0f && this.mStBasicInfo.mTirpDistance1 <= 26214.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance1 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit1 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit1 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed1 >= 0 && this.mStBasicInfo.mTripSpeed1 <= 509) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed1 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit1 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit1 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuel2 <= 99.9d && this.mStBasicInfo.mTripFuel2 >= 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuel2 + "";
                if (this.mStBasicInfo.mFuelUnit1 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit1 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit1 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit1 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit1 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit1 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop1 > 4194302 || this.mStBasicInfo.mTripTimerStop1 < 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop1 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop1 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop1 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal1 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal1 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal1);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal2 >= 1.0f && this.mStBasicInfo.mTripAverageVal2 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal2);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal2 >= 1.0d && this.mStBasicInfo.mTripBrakeVal2 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal2);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTrip3View() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance6 <= 26214.0f && this.mStBasicInfo.mTirpDistance6 >= 0.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance6 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit6 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit6 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed6 <= 509 && this.mStBasicInfo.mTripSpeed6 >= 0) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed6 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit6 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit6 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuel7 <= 99.9d && this.mStBasicInfo.mTripFuel7 >= 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuel7 + "";
                if (this.mStBasicInfo.mFuelUnit6 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit6 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit6 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit6 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit6 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit6 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop6 > 4194302 || this.mStBasicInfo.mTripTimerStop6 < 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop6 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop6 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop6 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal6 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal6 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal6);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal7 >= 1.0f && this.mStBasicInfo.mTripAverageVal7 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal7);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal7 >= 1.0d && this.mStBasicInfo.mTripBrakeVal7 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal7);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTrip1View() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance4 <= 26214.0f && this.mStBasicInfo.mTirpDistance4 >= 0.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance4 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit4 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit4 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed4 <= 509 && this.mStBasicInfo.mTripSpeed4 >= 0) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed4 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit4 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit4 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuel5 <= 99.9d && this.mStBasicInfo.mTripFuel5 >= 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuel5 + "";
                if (this.mStBasicInfo.mFuelUnit4 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit4 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit4 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit4 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit4 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit4 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop4 <= 4194302) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop4 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop4 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop4 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal4 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal4 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal4);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal5 >= 1.0f && this.mStBasicInfo.mTripAverageVal5 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal5);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal5 >= 1.0d && this.mStBasicInfo.mTripBrakeVal5 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal5);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    private void initTrip2View() {
        TextView textView = (TextView) findViewById(R.id.tvDistance);
        if (textView != null) {
            if (this.mStBasicInfo.mTirpDistance5 <= 26214.0f && this.mStBasicInfo.mTirpDistance5 >= 0.0f) {
                Object[] objArr = new Object[2];
                objArr[0] = this.mStBasicInfo.mTirpDistance5 + "";
                objArr[1] = this.mStBasicInfo.mDistanceUnit5 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "--";
                objArr2[1] = this.mStBasicInfo.mDistanceUnit5 != 0 ? getString(R.string.lbl_mile_unit) : "km";
                textView.setText(getString(R.string.lbl_distance, objArr2));
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.tvSpeed);
        if (textView2 != null) {
            if (this.mStBasicInfo.mTripSpeed5 <= 509 && this.mStBasicInfo.mTripSpeed5 >= 0) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this.mStBasicInfo.mTripSpeed5 + "";
                objArr3[1] = this.mStBasicInfo.mSpeedUnit5 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr3));
            } else {
                Object[] objArr4 = new Object[2];
                objArr4[0] = "--";
                objArr4[1] = this.mStBasicInfo.mSpeedUnit5 != 0 ? "mph" : "km/h";
                textView2.setText(getString(R.string.lbl_sum_speed, objArr4));
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFuel);
        if (textView3 != null) {
            String str = "L/100KM";
            if (this.mStBasicInfo.mTripFuel6 <= 99.9d && this.mStBasicInfo.mTripFuel6 >= 0.0f) {
                Object[] objArr5 = new Object[2];
                objArr5[0] = this.mStBasicInfo.mTripFuel6 + "";
                if (this.mStBasicInfo.mFuelUnit5 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit5 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit5 == 2) {
                    str = "km/l";
                }
                objArr5[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr5));
            } else {
                Log.e(TAG, "mStBasicInfo.mFuelUnit6=" + this.mStBasicInfo.mFuelUnit6);
                Object[] objArr6 = new Object[2];
                objArr6[0] = "--";
                if (this.mStBasicInfo.mFuelUnit5 == 0) {
                    str = "mpg";
                } else if (this.mStBasicInfo.mFuelUnit5 == 1) {
                    str = "mpl";
                } else if (this.mStBasicInfo.mFuelUnit5 == 2) {
                    str = "km/l";
                }
                objArr6[1] = str;
                textView3.setText(getString(R.string.lbl_sum_fuel, objArr6));
            }
        }
        TextView textView4 = (TextView) findViewById(R.id.tvTimer);
        if (textView4 != null) {
            if (this.mStBasicInfo.mTripTimerStop5 > 4194302 || this.mStBasicInfo.mTripTimerStop5 < 0) {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{"--:--:--"}));
            } else {
                textView4.setText(getString(R.string.lbl_stoptimer, new Object[]{(this.mStBasicInfo.mTripTimerStop5 / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((this.mStBasicInfo.mTripTimerStop5 % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((this.mStBasicInfo.mTripTimerStop5 % EventUtils.CARTYPE_JiLi_EC7) % 60)}));
            }
        }
        DayNightTextView dayNightTextView = (DayNightTextView) findViewById(R.id.tvShache);
        if (dayNightTextView != null) {
            if (this.mStBasicInfo.mTripAcceleratorVal5 >= 1.0f && this.mStBasicInfo.mTripAcceleratorVal5 <= 5.0f) {
                dayNightTextView.setText("" + this.mStBasicInfo.mTripAcceleratorVal5);
            } else {
                dayNightTextView.setText("--");
            }
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) findViewById(R.id.tvYibiao);
        if (dayNightTextView2 != null) {
            if (this.mStBasicInfo.mTripAverageVal6 >= 1.0f && this.mStBasicInfo.mTripAverageVal6 <= 5.0f) {
                dayNightTextView2.setText("" + this.mStBasicInfo.mTripAverageVal6);
            } else {
                dayNightTextView2.setText("--");
            }
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) findViewById(R.id.tvShoushajiance);
        if (dayNightTextView3 != null) {
            if (this.mStBasicInfo.mTripBrakeVal6 >= 1.0d && this.mStBasicInfo.mTripBrakeVal6 <= 5.0f) {
                dayNightTextView3.setText("" + this.mStBasicInfo.mTripBrakeVal6);
            } else {
                dayNightTextView3.setText("--");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.tvDel) {
            sendCmdToCanbus();
            finish();
        } else {
            if (id != R.id.tvQuick) {
                return;
            }
            finish();
        }
    }

    private void sendCmdToCanbus() {
        if (AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(this.title) || AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE.equals(this.title) || "3".equals(this.title) || "优".equals(this.title)) {
            sendCarKey(4);
        } else if ("A".equals(this.title)) {
            sendCarKey(2);
        } else if ("B".equals(this.title)) {
            sendCarKey(3);
        }
    }

    private void sendCarKey(int key) {
        byte[] bArr = {-48, 2, 0, 1};
        byte b = (byte) key;
        bArr[2] = b;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
        SystemClock.sleep(100L);
        byte[] bArr2 = {-48, 2, 0, 0};
        bArr2[2] = b;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr2);
    }

    public void SendCmdLstToCanbus(CanApp mApp, byte[] czData) {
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
        if (mApp != null) {
            try {
                if (mApp.getEvtService() != null) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
