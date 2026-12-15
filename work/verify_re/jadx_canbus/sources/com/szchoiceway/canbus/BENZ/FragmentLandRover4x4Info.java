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
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.GyroUtil;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRover4x4Info extends FragmentCanBase implements View.OnClickListener, View.OnLongClickListener {
    public static final String TAG = "FragmentLandRover4x4Info";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private DayNightImageButton btnIcon1;
    private DayNightImageButton btnIcon2;
    private DayNightImageButton btnIcon3;
    private DayNightImageButton btnIcon3_2;
    private DayNightImageButton btnIcon4;
    private DayNightImageButton btnIcon5;
    private CheckBox chAfterSuo;
    private CheckBox chCenterSuo;
    private TextView mGearText;
    private GyroUtil mGyroUtil;
    private ImageView mImageCarXAxis;
    private ImageView mImageCarYAxis;
    private TextView mTVPitch;
    private TextView mTVRoll;
    private TextView spinner;
    private TextView tvAfterSuo;
    private TextView tvCenterSuo;
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private boolean mInitVar = false;
    private boolean isRefresh = false;
    private float mPitch = 0.0f;
    private float mRoll = 0.0f;
    boolean mHasRegist = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRover4x4Info.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 0) {
                if (i == 4096 && FragmentLandRover4x4Info.this.isRefresh) {
                    FragmentLandRover4x4Info.this.GetstBasicInfo();
                    FragmentLandRover4x4Info.this.OnRefreshCarSetInofo();
                    return;
                }
                return;
            }
            FragmentLandRover4x4Info.this.isRefresh = true;
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        initGyroUtil();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        String str = TAG;
        Log.i(str, "onDestroy()");
        try {
            ((CanApp) getContext().getApplicationContext()).removeEventServiceConnectCallback(str);
        } catch (Exception unused) {
        }
        GyroUtil gyroUtil = this.mGyroUtil;
        if (gyroUtil != null) {
            gyroUtil.stopGetData();
        }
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRover4x4Info.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLandRover4x4Info.TAG, "Thread run");
                    FragmentLandRover4x4Info.this.registerReceiver();
                    FragmentLandRover4x4Info.this.sendQToCan((byte) 82);
                    FragmentLandRover4x4Info.this.mhandler.removeMessages(0);
                    FragmentLandRover4x4Info.this.mhandler.sendEmptyMessageDelayed(0, 1000L);
                    FragmentLandRover4x4Info.this.mhandler.removeMessages(4096);
                    FragmentLandRover4x4Info.this.mhandler.sendEmptyMessageDelayed(4096, 2000L);
                }
            }).start();
            this.mInitVar = false;
        } else {
            this.mhandler.removeMessages(4096);
            this.mhandler.sendEmptyMessageDelayed(4096, 0L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_4x4info_td, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
        if (this.mCarType != 292) {
            this.mView.findViewById(R.id.chCenterSuo).setVisibility(8);
            this.mView.findViewById(R.id.chAfterSuo).setVisibility(8);
            this.mView.findViewById(R.id.layIconInfo).setVisibility(8);
            this.mView.findViewById(R.id.tvGear).setVisibility(8);
            this.mView.findViewById(R.id.ibLine).setVisibility(8);
        }
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        this.mGearText = (TextView) view.findViewById(R.id.tvGear);
        this.chCenterSuo = (CheckBox) view.findViewById(R.id.chCenterSuo);
        this.tvCenterSuo = (TextView) view.findViewById(R.id.tvCenterSuo);
        this.chAfterSuo = (CheckBox) view.findViewById(R.id.chAfterSuo);
        this.tvAfterSuo = (TextView) view.findViewById(R.id.tvAfterSuo);
        this.btnIcon3_2 = (DayNightImageButton) view.findViewById(R.id.btnIcon3_2);
        this.btnIcon3 = (DayNightImageButton) view.findViewById(R.id.btnIcon3);
        this.spinner = (TextView) view.findViewById(R.id.spinner);
        this.btnIcon2 = (DayNightImageButton) view.findViewById(R.id.btnIcon2);
        this.btnIcon4 = (DayNightImageButton) view.findViewById(R.id.btnIcon4);
        this.btnIcon5 = (DayNightImageButton) view.findViewById(R.id.btnIcon5);
        this.btnIcon1 = (DayNightImageButton) view.findViewById(R.id.btnIcon1);
        this.mImageCarXAxis = (ImageView) view.findViewById(R.id.ImgGyroViewX);
        this.mImageCarYAxis = (ImageView) view.findViewById(R.id.ImgGyroViewY);
        this.mImageCarXAxis.setOnLongClickListener(this);
        this.mImageCarYAxis.setOnLongClickListener(this);
        this.mTVPitch = (TextView) view.findViewById(R.id.tvGyroViewY);
        this.mTVRoll = (TextView) view.findViewById(R.id.tvGyroViewX);
        if (this.mCarYear <= 3) {
            this.mImageCarXAxis.setImageResource(R.drawable.chwy_ui4_4x4_checemian);
            this.mImageCarYAxis.setImageResource(R.drawable.chwy_ui4_4x4_chewei);
        } else {
            this.mImageCarXAxis.setImageResource(R.drawable.chwy_ui4_4x4_checemian_yundong);
            this.mImageCarYAxis.setImageResource(R.drawable.chwy_ui4_4x4_chewei_yundong);
        }
        if (this.mCarType != 292) {
            this.mImageCarXAxis.setImageResource(R.drawable.ft_lkss_cemian);
            this.mImageCarYAxis.setImageResource(R.drawable.ft_lkss_chewei);
        }
        if (this.mCarType == 243 || this.mCarType == 242) {
            this.mImageCarXAxis.setImageResource(R.drawable.ft_a_checemian);
            this.mImageCarYAxis.setImageResource(R.drawable.ft_a_chewei);
        }
        onRefreshView();
        OnRefreshCarSetInofo();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        switch (v.getId()) {
            case R.id.ImgGyroViewX /* -1609956186 */:
            case R.id.ImgGyroViewY /* -1609956185 */:
                GyroUtil gyroUtil = this.mGyroUtil;
                if (gyroUtil != null) {
                    gyroUtil.resetGyro();
                }
                break;
        }
        return true;
    }

    void registerReceiver() {
        if (this.mHasRegist) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(CanUtils.CAN_WHEEL_TRACK_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
        this.mHasRegist = true;
    }

    public void unregisterReceiver() {
        if (this.mHasRegist) {
            getContext().unregisterReceiver(this.mModule);
            this.mHasRegist = false;
        }
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentLandRover4x4Info.this.mhandler.sendMessage(FragmentLandRover4x4Info.this.mhandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals(CanUtils.CAN_WHEEL_TRACK_EVT)) {
                FragmentLandRover4x4Info.this.GetstBasicInfo();
                FragmentLandRover4x4Info.this.onRefreshView();
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT")) {
                int i2 = 0;
                byte intExtra = (byte) intent.getIntExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", 0);
                boolean z = (intExtra & 128) > 0;
                int i3 = intExtra & 127;
                if (i3 >= 0) {
                    i2 = i3 > 38 ? 38 : i3;
                }
                if (z) {
                    i = i2 / 2;
                } else {
                    i = (-i2) / 2;
                }
                FragmentLandRover4x4Info.this.onRefreshView(z, Math.abs(i));
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void onRefreshView() {
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ImgSteereWheel);
        if (imageView != null) {
            if (m_stBasicInfo.isLeftWheel) {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_left_info);
            } else {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_right_info);
            }
            int i = m_stBasicInfo.mWheelReal / 27;
            if (i > 19) {
                i = 19;
            }
            imageView.setImageLevel(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(boolean isLeftWheel, int mWheelReal) {
        Log.e(TAG, "isLeftWheel =" + isLeftWheel + ",mWheelReal=" + mWheelReal);
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ImgSteereWheel);
        if (imageView != null) {
            if (isLeftWheel) {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_left_info);
            } else {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_right_info);
            }
            imageView.setImageLevel(mWheelReal);
        }
    }

    public void OnRefreshCarSetInofo() {
        String str = TAG;
        Log.i(str, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null || getContext() == null) {
            return;
        }
        if (this.mGearText != null) {
            if (m_stBasicInfo.iGear == 0) {
                this.mGearText.setText("P");
            } else if (m_stBasicInfo.iGear <= 6) {
                this.mGearText.setText(String.valueOf(m_stBasicInfo.iGear));
            } else if (m_stBasicInfo.iGear == 7) {
                this.mGearText.setText("R");
            } else if (m_stBasicInfo.iGear == 8) {
                this.mGearText.setText("D");
            } else if (m_stBasicInfo.iGear == 9) {
                this.mGearText.setText("M");
            } else if (m_stBasicInfo.iGear == 10) {
                this.mGearText.setText("S");
            } else if (m_stBasicInfo.iGear == 11) {
                this.mGearText.setText("N");
            }
        }
        if (this.chCenterSuo != null) {
            if (m_stBasicInfo.iCenterDifferentialLock == 0) {
                this.chCenterSuo.setChecked(false);
                TextView textView = this.tvCenterSuo;
                if (textView != null) {
                    textView.setText("");
                }
            } else {
                TextView textView2 = this.tvCenterSuo;
                if (textView2 != null) {
                    textView2.setText(m_stBasicInfo.iCenterDifferentialLock + "");
                }
                this.chCenterSuo.setChecked(true);
            }
        }
        if (this.chAfterSuo != null) {
            if (m_stBasicInfo.iRearDifferentialLock == 0) {
                this.chAfterSuo.setChecked(false);
                TextView textView3 = this.tvAfterSuo;
                if (textView3 != null) {
                    textView3.setText("");
                }
            } else {
                TextView textView4 = this.tvAfterSuo;
                if (textView4 != null) {
                    textView4.setText(m_stBasicInfo.iRearDifferentialLock + "");
                }
                this.chAfterSuo.setChecked(true);
            }
        }
        Log.e(str, "m_stBasicInfo.iLow_High_Gear=" + m_stBasicInfo.iLow_High_Gear);
        if (this.btnIcon3 != null && this.btnIcon3_2 != null) {
            if (m_stBasicInfo.iLow_High_Gear == 0) {
                this.btnIcon3.setVisibility(8);
                this.btnIcon3_2.setVisibility(8);
            } else if (m_stBasicInfo.iLow_High_Gear == 2) {
                this.btnIcon3.setVisibility(0);
                this.btnIcon3_2.setVisibility(8);
            } else if (m_stBasicInfo.iLow_High_Gear == 1) {
                this.btnIcon3.setVisibility(8);
                this.btnIcon3_2.setVisibility(0);
            }
        }
        int i = m_stBasicInfo.iAirSuspensionMode;
        Log.i(str, "OnRefreshCarSetInofo: airSuspensionMode=" + i);
        DayNightImageButton dayNightImageButton = this.btnIcon1;
        if (dayNightImageButton == null || this.btnIcon2 == null || this.btnIcon4 == null || this.btnIcon5 == null) {
            return;
        }
        if (i == 0) {
            dayNightImageButton.onBtnSelect(true);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 1) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(true);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 2) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(true);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 3) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(true);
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

    private void initGyroUtil() {
        if (this.mGyroUtil == null) {
            Log.i(TAG, "initGyroUtil: ");
            this.mGyroUtil = new GyroUtil();
        }
        this.mGyroUtil.setGyroCallback(new GyroUtil.GyroCallback() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRover4x4Info.3
            @Override // com.szchoiceway.utils.GyroUtil.GyroCallback
            public void refreshGyroUI(int x, int xValue, int y, int yValue) {
                Log.i(FragmentLandRover4x4Info.TAG, "refreshGyroUI: " + Thread.currentThread().getId());
                if (FragmentLandRover4x4Info.this.mGyroUtil != null && FragmentLandRover4x4Info.this.mImageCarXAxis != null && FragmentLandRover4x4Info.this.mImageCarYAxis != null) {
                    FragmentLandRover4x4Info.this.mGyroUtil.startRotationAnimation(FragmentLandRover4x4Info.this.mImageCarXAxis, x, xValue);
                    FragmentLandRover4x4Info.this.mGyroUtil.startRotationAnimation(FragmentLandRover4x4Info.this.mImageCarYAxis, y, yValue);
                }
                if (FragmentLandRover4x4Info.this.mTVRoll != null) {
                    FragmentLandRover4x4Info.this.mTVRoll.setText(xValue + "°");
                }
                if (FragmentLandRover4x4Info.this.mTVPitch != null) {
                    FragmentLandRover4x4Info.this.mTVPitch.setText(yValue + "°");
                }
            }
        });
        ((CanApp) getContext().getApplicationContext()).addEventServiceConnectCallback(TAG, new CanApp.EventServiceConnectCallback() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRover4x4Info.4
            @Override // com.szchoiceway.canbus.CanApp.EventServiceConnectCallback
            public void connected() {
                if (FragmentLandRover4x4Info.this.mGyroUtil != null) {
                    FragmentLandRover4x4Info.this.mGyroUtil.init(FragmentLandRover4x4Info.this.getContext(), ((CanApp) FragmentLandRover4x4Info.this.getContext().getApplicationContext()).getEvtService());
                    FragmentLandRover4x4Info.this.mGyroUtil.startGetData();
                }
            }

            @Override // com.szchoiceway.canbus.CanApp.EventServiceConnectCallback
            public void disConnected() {
                try {
                    ((CanApp) FragmentLandRover4x4Info.this.getContext().getApplicationContext()).getEvtService();
                } catch (Exception unused) {
                }
            }
        });
        this.mGyroUtil.init(getContext(), ((CanApp) getContext().getApplicationContext()).getEvtService());
        this.mGyroUtil.startGetData();
    }
}
