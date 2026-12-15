package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverNew4x4Info extends FragmentCanBase implements Handler.Callback {
    private DayNightImageButton btnIcon1;
    private DayNightImageButton btnIcon2;
    private DayNightImageButton btnIcon3;
    private DayNightImageButton btnIcon3_2;
    private DayNightImageButton btnIcon4;
    private DayNightImageButton btnIcon5;
    private CheckBox chAfterSuo;
    private CheckBox chCenterSuo;
    private Handler handler;
    private TextView mGearText;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverNew4x4Info.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            FragmentLandRoverNew4x4Info.this.handler.sendEmptyMessage(4096);
            if (intent.getAction().equals("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT")) {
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
                FragmentLandRoverNew4x4Info.this.onRefreshView(z, Math.abs(i));
            }
        }
    };
    private View mView;
    private TextView tvAfterSuo;
    private TextView tvCenterSuo;

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(boolean isLeftWheel, int mWheelReal) {
        Log.e(TAG, "isLeftWheel =" + isLeftWheel + ",mWheelReal=" + mWheelReal);
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ivWheelRead);
        if (imageView != null) {
            if (isLeftWheel) {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_left_info);
            } else {
                imageView.setImageResource(R.drawable.chwy_ui4_wheel_right_info);
            }
            imageView.setImageLevel(mWheelReal);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler(Looper.getMainLooper(), this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_landrover_4x4info_td_new, container, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mGearText = (TextView) view.findViewById(R.id.tvGear);
        this.chCenterSuo = (CheckBox) view.findViewById(R.id.chCenterSuo);
        this.tvCenterSuo = (TextView) view.findViewById(R.id.tvCenterSuo);
        this.chAfterSuo = (CheckBox) view.findViewById(R.id.chAfterSuo);
        this.tvAfterSuo = (TextView) view.findViewById(R.id.tvAfterSuo);
        this.btnIcon3_2 = (DayNightImageButton) view.findViewById(R.id.btnIcon3_2);
        this.btnIcon3 = (DayNightImageButton) view.findViewById(R.id.btnIcon3);
        this.btnIcon2 = (DayNightImageButton) view.findViewById(R.id.btnIcon2);
        this.btnIcon4 = (DayNightImageButton) view.findViewById(R.id.btnIcon4);
        this.btnIcon5 = (DayNightImageButton) view.findViewById(R.id.btnIcon5);
        this.btnIcon1 = (DayNightImageButton) view.findViewById(R.id.btnIcon1);
        registerReceiver();
        onRefreshView();
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT");
        getContext().registerReceiver(this.mReceiver, intentFilter);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 4096) {
            return false;
        }
        onRefreshView();
        return false;
    }

    private void onRefreshView() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        stBasicInfo stbasicinfoGetstBasicInfo = TDLandRoverCan.GetstBasicInfo();
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ivOneLun);
        if (imageView != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.topMargin = stbasicinfoGetstBasicInfo.iTire1iDistance;
            imageView.setLayoutParams(layoutParams);
            Log.i(TAG, "onRefreshView: top=" + layoutParams.topMargin);
        }
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.ivTwoLun);
        if (imageView2 != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) imageView2.getLayoutParams();
            layoutParams2.topMargin = stbasicinfoGetstBasicInfo.iTire2iDistance;
            imageView2.setLayoutParams(layoutParams2);
        }
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.ivThirdLun);
        if (imageView3 != null) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) imageView3.getLayoutParams();
            layoutParams3.topMargin = stbasicinfoGetstBasicInfo.iTire3iDistance;
            imageView3.setLayoutParams(layoutParams3);
            Log.i(TAG, "onRefreshView: top=" + layoutParams3.topMargin);
        }
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.ivFourLun);
        if (imageView4 != null) {
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) imageView4.getLayoutParams();
            layoutParams4.topMargin = stbasicinfoGetstBasicInfo.iTire4iDistance;
            imageView4.setLayoutParams(layoutParams4);
        }
        if (this.mGearText != null) {
            if (stbasicinfoGetstBasicInfo.iGear == 0) {
                this.mGearText.setText("P");
            } else if (stbasicinfoGetstBasicInfo.iGear <= 6) {
                this.mGearText.setText(String.valueOf(stbasicinfoGetstBasicInfo.iGear));
            } else if (stbasicinfoGetstBasicInfo.iGear == 7) {
                this.mGearText.setText("R");
            } else if (stbasicinfoGetstBasicInfo.iGear == 8) {
                this.mGearText.setText("D");
            } else if (stbasicinfoGetstBasicInfo.iGear == 9) {
                this.mGearText.setText("M");
            } else if (stbasicinfoGetstBasicInfo.iGear == 10) {
                this.mGearText.setText("S");
            } else if (stbasicinfoGetstBasicInfo.iGear == 11) {
                this.mGearText.setText("N");
            }
        }
        if (this.chCenterSuo != null) {
            if (stbasicinfoGetstBasicInfo.iCenterDifferentialLock == 0) {
                this.chCenterSuo.setChecked(false);
                TextView textView = this.tvCenterSuo;
                if (textView != null) {
                    textView.setText("");
                }
            } else {
                TextView textView2 = this.tvCenterSuo;
                if (textView2 != null) {
                    textView2.setText(stbasicinfoGetstBasicInfo.iCenterDifferentialLock + "");
                }
                this.chCenterSuo.setChecked(true);
            }
        }
        if (this.chAfterSuo != null) {
            if (stbasicinfoGetstBasicInfo.iRearDifferentialLock == 0) {
                this.chAfterSuo.setChecked(false);
                TextView textView3 = this.tvAfterSuo;
                if (textView3 != null) {
                    textView3.setText("");
                }
            } else {
                TextView textView4 = this.tvAfterSuo;
                if (textView4 != null) {
                    textView4.setText(stbasicinfoGetstBasicInfo.iRearDifferentialLock + "");
                }
                this.chAfterSuo.setChecked(true);
            }
        }
        Log.e(TAG, "m_stBasicInfo.iLow_High_Gear=" + stbasicinfoGetstBasicInfo.iLow_High_Gear);
        if (this.btnIcon3 != null && this.btnIcon3_2 != null) {
            if (stbasicinfoGetstBasicInfo.iLow_High_Gear == 0) {
                this.btnIcon3.setVisibility(8);
                this.btnIcon3_2.setVisibility(8);
            } else if (stbasicinfoGetstBasicInfo.iLow_High_Gear == 2) {
                this.btnIcon3.setVisibility(0);
                this.btnIcon3_2.setVisibility(8);
            } else if (stbasicinfoGetstBasicInfo.iLow_High_Gear == 1) {
                this.btnIcon3.setVisibility(8);
                this.btnIcon3_2.setVisibility(0);
            }
        }
        int i = stbasicinfoGetstBasicInfo.iAirSuspensionMode;
        Log.i(TAG, "OnRefreshCarSetInofo: airSuspensionMode=" + i);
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
}
