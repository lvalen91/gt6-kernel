package com.szchoiceway.siyi;

import android.animation.ObjectAnimator;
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
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Jeep.SPJeepCan;
import com.szchoiceway.canbus.Jeep.stBasicInfo;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepDashboard extends FragmentCanBase {
    private static final int MSG_CAR_CAN_INFOR = 9;
    public static stBasicInfo m_stBasicInfo = SPJeepCan.GetstBasicInfo();
    public static float rotateSpeed = 2000.0f;
    private DashboardModule mModule = new DashboardModule();
    private ImageView vwRotateSpeedPont = null;
    private ImageView vwRunSpeedPont = null;
    private TextView mSpeedUnit = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepDashboard.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            byte[] bArr;
            float f;
            if (msg.what == 9 && (bArr = (byte[]) msg.obj) != null && bArr.length == 3) {
                int i = 0;
                int i2 = bArr[0] & 255;
                FragmentJeepDashboard.rotateSpeed = (bArr[2] & 255) | ((bArr[1] & 255) << 8);
                if (FragmentJeepDashboard.rotateSpeed < 0.0f) {
                    FragmentJeepDashboard.rotateSpeed = 0.0f;
                } else if (FragmentJeepDashboard.rotateSpeed > 9000.0f) {
                    FragmentJeepDashboard.rotateSpeed = 9000.0f;
                }
                int i3 = ((int) ((FragmentJeepDashboard.rotateSpeed / 1000.0f) * 30.0f)) - 135;
                if (FragmentJeepDashboard.this.vwRotateSpeedPont != null) {
                    FragmentJeepDashboard fragmentJeepDashboard = FragmentJeepDashboard.this;
                    fragmentJeepDashboard.startRotationAnimation(fragmentJeepDashboard.vwRotateSpeedPont, i3, 800L);
                }
                if (i2 >= 0) {
                    i = i2 > 290 ? 290 : i2;
                }
                if (FragmentJeepDashboard.m_stBasicInfo.iSpeed == 0) {
                    if (FragmentJeepDashboard.this.mSpeedUnit != null) {
                        FragmentJeepDashboard.this.mSpeedUnit.setText("km/h");
                    }
                    f = i;
                } else {
                    if (FragmentJeepDashboard.this.mSpeedUnit != null) {
                        FragmentJeepDashboard.this.mSpeedUnit.setText("mph");
                    }
                    f = i * 0.62f;
                }
                int i4 = ((int) (f * 1.5f)) - 135;
                Log.i(FragmentCanBase.TAG, "handleMessage: runSpeed==" + ((int) (i * 0.62f)));
                if (FragmentJeepDashboard.this.vwRunSpeedPont != null) {
                    FragmentJeepDashboard fragmentJeepDashboard2 = FragmentJeepDashboard.this;
                    fragmentJeepDashboard2.startRotationAnimation(fragmentJeepDashboard2.vwRunSpeedPont, i4, 800L);
                }
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_dashboard, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.vwRotateSpeedPont = (ImageView) getActivity().findViewById(R.id.vwRotateSpeedPont);
        this.vwRunSpeedPont = (ImageView) getActivity().findViewById(R.id.vwRunSpeedPont);
        this.mSpeedUnit = (TextView) getActivity().findViewById(R.id.tvSpeedUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRotationAnimation(View rotationView, float degree, long duration) {
        if (rotationView == null) {
            return;
        }
        if (rotationView.getTag() != null) {
            ((ObjectAnimator) rotationView.getTag()).cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rotationView, "rotation", rotationView.getRotation(), degree);
        rotationView.setTag(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.start();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class DashboardModule extends BroadcastReceiver {
        DashboardModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO")) {
                Log.i(FragmentCanBase.TAG, "onReceive: MCU_CAR_CAN_INFO == com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA");
                if (byteArrayExtra == null || byteArrayExtra.length <= 0) {
                    return;
                }
                Message messageObtainMessage = FragmentJeepDashboard.this.mHandler.obtainMessage();
                messageObtainMessage.what = 9;
                messageObtainMessage.obj = byteArrayExtra;
                FragmentJeepDashboard.this.mHandler.sendMessage(messageObtainMessage);
            }
        }
    }
}
