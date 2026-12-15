package com.szchoiceway.canbus.Jeep;

import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.siyi.FragmentJeep;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepPitchRoll_wyd extends FragmentJeep {
    private ImageView mImageCarXAxis;
    private ImageView mImageCarYAxis;
    private TextView mTVPitch;
    private TextView mTVRoll;
    private SteerModule mModule = new SteerModule();
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepPitchRoll_wyd.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepPitchRoll_wyd.this.OnRefreshXPCarSetInofo();
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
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
        return inflater.inflate(R.layout.fragment_jeep_pitch_roll, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mImageCarXAxis = (ImageView) view.findViewById(R.id.ImPitch);
        this.mImageCarYAxis = (ImageView) view.findViewById(R.id.ImRoll);
        this.mTVPitch = (TextView) view.findViewById(R.id.tvPitch);
        this.mTVRoll = (TextView) view.findViewById(R.id.tvRoll);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class SteerModule extends BroadcastReceiver {
        SteerModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepPitchRoll_wyd.this.mHandler.sendMessage(FragmentJeepPitchRoll_wyd.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        TextView textView = this.mTVRoll;
        if (textView != null) {
            textView.setText(m_stBasicInfo.roll + "°");
        }
        TextView textView2 = this.mTVPitch;
        if (textView2 != null) {
            textView2.setText(m_stBasicInfo.pitch + "°");
        }
        ImageView imageView = this.mImageCarYAxis;
        if (imageView != null) {
            startRotationAnimation(imageView, m_stBasicInfo.roll, 800L);
        }
        ImageView imageView2 = this.mImageCarXAxis;
        if (imageView2 != null) {
            startRotationAnimation(imageView2, -m_stBasicInfo.pitch, 800L);
        }
    }

    private void startRotationAnimation(View rotationView, float degree, long duration) {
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
}
