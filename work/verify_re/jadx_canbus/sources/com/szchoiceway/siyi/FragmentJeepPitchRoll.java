package com.szchoiceway.siyi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepPitchRoll extends FragmentCanBase implements View.OnLongClickListener {
    private com.szchoiceway.view.CarMonitor mCarMonitor;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepPitchRoll.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    };
    private ImageView mImageCarXAxis;
    private ImageView mImageCarYAxis;
    private TextView mTVPitch;
    private TextView mTVRoll;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        CarMonitors carMonitors = new CarMonitors();
        this.mCarMonitor = carMonitors;
        carMonitors.initData(getContext());
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
        this.mImageCarXAxis.setOnLongClickListener(this);
        this.mImageCarYAxis.setOnLongClickListener(this);
        this.mTVPitch = (TextView) view.findViewById(R.id.tvPitch);
        this.mTVRoll = (TextView) view.findViewById(R.id.tvRoll);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        com.szchoiceway.view.CarMonitor carMonitor;
        int id = v.getId();
        if ((id != R.id.ImPitch && id != R.id.ImRoll) || (carMonitor = this.mCarMonitor) == null) {
            return true;
        }
        carMonitor.reset();
        return true;
    }

    private class CarMonitors extends com.szchoiceway.view.CarMonitor {
        private CarMonitors() {
        }

        @Override // com.szchoiceway.view.CarMonitor
        public void rotateCarByX(Animation anim) {
            if (FragmentJeepPitchRoll.this.mImageCarYAxis != null) {
                FragmentJeepPitchRoll.this.mImageCarYAxis.startAnimation(anim);
            }
        }

        @Override // com.szchoiceway.view.CarMonitor
        public void setCarXDegree(float degree) {
            if (FragmentJeepPitchRoll.this.mTVRoll != null) {
                FragmentJeepPitchRoll.this.mTVRoll.setText(((int) degree) + "°");
            }
        }

        @Override // com.szchoiceway.view.CarMonitor
        public void rotateCarByY(Animation anim) {
            if (FragmentJeepPitchRoll.this.mImageCarXAxis != null) {
                FragmentJeepPitchRoll.this.mImageCarXAxis.startAnimation(anim);
            }
        }

        @Override // com.szchoiceway.view.CarMonitor
        public void setCarYDegree(float degree) {
            if (FragmentJeepPitchRoll.this.mTVPitch != null) {
                FragmentJeepPitchRoll.this.mTVPitch.setText(((int) degree) + "°");
            }
        }
    }
}
