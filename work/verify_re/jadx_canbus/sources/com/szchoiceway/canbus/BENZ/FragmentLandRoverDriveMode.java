package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverDriveMode extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLandRoverDriveMode";
    private static final int WHAT_REFRESH_UI1 = 21828;
    private static final int WHAT_REFRESH_UI2 = 21829;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private byte[] speed = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverDriveMode.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                FragmentLandRoverDriveMode.this.GetstBasicInfo();
                if (msg.obj != null) {
                    FragmentLandRoverDriveMode.this.speed = (byte[]) msg.obj;
                }
                FragmentLandRoverDriveMode.this.OnRefreshCarSetInofo();
                return;
            }
            if (i == FragmentLandRoverDriveMode.WHAT_REFRESH_UI1) {
                FragmentLandRoverDriveMode.this.GetstBasicInfo();
                FragmentLandRoverDriveMode.this.OnRefreshCarSetInof();
            } else {
                if (i != FragmentLandRoverDriveMode.WHAT_REFRESH_UI2) {
                    return;
                }
                FragmentLandRoverDriveMode.this.GetstBasicInfo();
                FragmentLandRoverDriveMode.this.OnRefreshCarSetInof2();
            }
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
        sendQToCan((byte) 82);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_drive_style_td, (ViewGroup) null, false);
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
        ImageView imageView = (ImageView) view.findViewById(R.id.ivCar);
        if (this.mCarYear <= 3) {
            imageView.setImageResource(R.drawable.chwy_ui4_drivestyle_che);
        } else {
            imageView.setImageResource(R.drawable.chwy_ui4_che_menu_yundong);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intentFilter.addAction(CanUtils.CAN_CAR_ECO_DRIVE_MODE);
        intentFilter.addAction(CanUtils.CAN_CAR_TIRP_INFO);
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
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentLandRoverDriveMode.this.mhandler.sendMessage(FragmentLandRoverDriveMode.this.mhandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO")) {
                Message.obtain(FragmentLandRoverDriveMode.this.mhandler, 4096, intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA")).sendToTarget();
                return;
            }
            if (action.equals(CanUtils.CAN_CAR_ECO_DRIVE_MODE)) {
                FragmentLandRoverDriveMode.this.mhandler.sendMessage(FragmentLandRoverDriveMode.this.mhandler.obtainMessage(FragmentLandRoverDriveMode.WHAT_REFRESH_UI1, null));
            } else if (action.equals(CanUtils.CAN_CAR_TIRP_INFO)) {
                FragmentLandRoverDriveMode.this.mhandler.sendMessage(FragmentLandRoverDriveMode.this.mhandler.obtainMessage(FragmentLandRoverDriveMode.WHAT_REFRESH_UI2, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInof2() {
        String str;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        DayNightTextView dayNightTextView = (DayNightTextView) this.mView.findViewById(R.id.tvEconomy);
        String str2 = "";
        if (m_stBasicInfo.mFuelUnit == 0) {
            str = "mpg";
        } else if (m_stBasicInfo.mFuelUnit == 1) {
            str = "mpl";
        } else if (m_stBasicInfo.mFuelUnit == 2) {
            str = "km/l";
        } else {
            str = m_stBasicInfo.mFuelUnit == 3 ? "L/100KM" : "";
        }
        if (m_stBasicInfo.mTripFuel < 0.0f || m_stBasicInfo.mTripFuel > 99.0f) {
            if (dayNightTextView != null) {
                dayNightTextView.setText("--" + str);
            }
        } else if (dayNightTextView != null) {
            dayNightTextView.setText(m_stBasicInfo.mTripFuel + str);
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) this.mView.findViewById(R.id.tvSpeed);
        if (m_stBasicInfo.mTripSpeed >= 509 || m_stBasicInfo.mTripSpeed <= 0) {
            if (dayNightTextView2 != null) {
                dayNightTextView2.setText("--");
            }
        } else if (dayNightTextView2 != null) {
            StringBuilder sbAppend = new StringBuilder().append(m_stBasicInfo.mTripSpeed);
            if (m_stBasicInfo.mSpeedUnit == 0) {
                str2 = "km/h";
            } else if (m_stBasicInfo.mSpeedUnit == 1) {
                str2 = "mph";
            }
            dayNightTextView2.setText(sbAppend.append(str2).toString());
        }
        DayNightTextView dayNightTextView3 = (DayNightTextView) this.mView.findViewById(R.id.tvDrivingScore);
        if (m_stBasicInfo.mTripDriveMode1 < 0 || m_stBasicInfo.mTripDriveMode1 > 100) {
            if (dayNightTextView3 != null) {
                dayNightTextView3.setText("--%");
            }
        } else if (dayNightTextView3 != null) {
            dayNightTextView3.setText(m_stBasicInfo.mTripDriveMode1 + "%");
        }
        DayNightTextView dayNightTextView4 = (DayNightTextView) this.mView.findViewById(R.id.tvDuration);
        if (m_stBasicInfo.mTripTimerStop > 4194302 || m_stBasicInfo.mTripTimerStop <= 0) {
            if (dayNightTextView4 != null) {
                dayNightTextView4.setText("--");
            }
        } else if (dayNightTextView4 != null) {
            dayNightTextView4.setText((m_stBasicInfo.mTripTimerStop / EventUtils.CARTYPE_JiLi_EC7) + ":" + ((m_stBasicInfo.mTripTimerStop % EventUtils.CARTYPE_JiLi_EC7) / 60) + ":" + ((m_stBasicInfo.mTripTimerStop % EventUtils.CARTYPE_JiLi_EC7) % 60));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInof() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.mDriveModeDisplayMode == 1) {
            DayNightTextView dayNightTextView = (DayNightTextView) this.mView.findViewById(R.id.tvShache);
            if (m_stBasicInfo.mTripAcceleratorSVal < 1.0f || m_stBasicInfo.mTripAcceleratorSVal > 5.0f) {
                if (dayNightTextView != null) {
                    dayNightTextView.setText("--");
                }
            } else if (dayNightTextView != null) {
                dayNightTextView.setText(m_stBasicInfo.mTripAcceleratorSVal + "");
            }
            DayNightTextView dayNightTextView2 = (DayNightTextView) this.mView.findViewById(R.id.tvYibiao);
            if (m_stBasicInfo.mTripAverageSVal < 1.0f || m_stBasicInfo.mTripAverageSVal > 5.0f) {
                if (dayNightTextView2 != null) {
                    dayNightTextView2.setText("--");
                }
            } else if (dayNightTextView2 != null) {
                dayNightTextView2.setText(m_stBasicInfo.mTripAverageSVal + "");
            }
            DayNightTextView dayNightTextView3 = (DayNightTextView) this.mView.findViewById(R.id.tvShoushajiance);
            if (m_stBasicInfo.mTripBrakeSVal < 1.0f || m_stBasicInfo.mTripBrakeSVal > 5.0f) {
                if (dayNightTextView3 != null) {
                    dayNightTextView3.setText("--");
                    return;
                }
                return;
            } else {
                if (dayNightTextView3 != null) {
                    dayNightTextView3.setText(m_stBasicInfo.mTripBrakeSVal + "");
                    return;
                }
                return;
            }
        }
        if (m_stBasicInfo.mDriveModeDisplayMode == 0) {
            DayNightTextView dayNightTextView4 = (DayNightTextView) this.mView.findViewById(R.id.tvShache);
            if (m_stBasicInfo.mJourneyAcceleratorVal < 1.0f || m_stBasicInfo.mJourneyAcceleratorVal > 5.0f) {
                if (dayNightTextView4 != null) {
                    dayNightTextView4.setText("--");
                }
            } else if (dayNightTextView4 != null) {
                dayNightTextView4.setText(m_stBasicInfo.mJourneyAcceleratorVal + "");
            }
            DayNightTextView dayNightTextView5 = (DayNightTextView) this.mView.findViewById(R.id.tvYibiao);
            if (m_stBasicInfo.mTripAverageVal < 1.0f || m_stBasicInfo.mTripAverageVal > 5.0f) {
                if (dayNightTextView5 != null) {
                    dayNightTextView5.setText("--");
                }
            } else if (dayNightTextView5 != null) {
                dayNightTextView5.setText(m_stBasicInfo.mTripAverageVal + "");
            }
            DayNightTextView dayNightTextView6 = (DayNightTextView) this.mView.findViewById(R.id.tvShoushajiance);
            if (m_stBasicInfo.mTripBrakeVal < 1.0f || m_stBasicInfo.mTripBrakeVal > 5.0f) {
                if (dayNightTextView6 != null) {
                    dayNightTextView6.setText("--");
                }
            } else if (dayNightTextView6 != null) {
                dayNightTextView6.setText(m_stBasicInfo.mTripBrakeVal + "");
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        DayNightTextView dayNightTextView = (DayNightTextView) this.mView.findViewById(R.id.tvdDistance);
        if (dayNightTextView != null) {
            dayNightTextView.setText(m_stBasicInfo.iTotalMile + "km");
        }
        DayNightTextView dayNightTextView2 = (DayNightTextView) this.mView.findViewById(R.id.tvcDistance);
        if (dayNightTextView2 != null) {
            dayNightTextView2.setText(m_stBasicInfo.iOilMile + "km");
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

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }
}
