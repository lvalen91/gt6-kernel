package com.szchoiceway.canbus.carcool;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightView;

/* JADX INFO: loaded from: classes.dex */
public class DoorActivity extends Activity {
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.carcool.DoorActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 0) {
                DoorActivity.this.onRefreshView(CarCoolCanbus.getStBasicInfo());
            } else {
                DoorActivity.this.finish();
            }
        }
    };
    protected BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.carcool.DoorActivity.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.ACTION_ATSL_CAMERA_INFO)) {
                DoorActivity.this.finish();
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_door_carcool);
        this.mHandler.sendEmptyMessage(0);
        registerReceiver(this.receiver, new IntentFilter(EventUtils.ACTION_ATSL_CAMERA_INFO));
        findViewById(R.id.car).setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.carcool.DoorActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DoorActivity.this.finish();
            }
        });
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mHandler.sendEmptyMessage(0);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.gravity = 17;
        getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(stBasicInfo stBasicInfo) {
        Log.e("DoorActivity", "onRefreshView===");
        DayNightView dayNightView = (DayNightView) findViewById(R.id.imgMinLeftFrontDoor);
        if (dayNightView != null) {
            if (stBasicInfo.leftFrontDoor == 1) {
                dayNightView.setVisibility(0);
            } else {
                dayNightView.setVisibility(4);
            }
        }
        DayNightView dayNightView2 = (DayNightView) findViewById(R.id.imgMinLeftRearDoor);
        if (dayNightView2 != null) {
            if (stBasicInfo.leftRearDoor == 1) {
                dayNightView2.setVisibility(0);
            } else {
                dayNightView2.setVisibility(4);
            }
        }
        DayNightView dayNightView3 = (DayNightView) findViewById(R.id.imgMinRightFrontDoor);
        if (dayNightView3 != null) {
            if (stBasicInfo.rightFrontDoor == 1) {
                dayNightView3.setVisibility(0);
            } else {
                dayNightView3.setVisibility(4);
            }
        }
        DayNightView dayNightView4 = (DayNightView) findViewById(R.id.imgMinRightRearDoor);
        if (dayNightView4 != null) {
            if (stBasicInfo.rightRearDoor == 1) {
                dayNightView4.setVisibility(0);
            } else {
                dayNightView4.setVisibility(4);
            }
        }
        DayNightView dayNightView5 = (DayNightView) findViewById(R.id.imgMinTailDoor);
        if (dayNightView5 != null) {
            if (stBasicInfo.rearTrunk == 1) {
                dayNightView5.setVisibility(0);
            } else {
                dayNightView5.setVisibility(4);
            }
        }
        if (stBasicInfo.rightFrontDoor == 1 || stBasicInfo.leftFrontDoor == 1 || stBasicInfo.leftRearDoor == 1 || stBasicInfo.rightRearDoor == 1 || stBasicInfo.rearTrunk == 1) {
            return;
        }
        this.mHandler.removeMessages(18);
        this.mHandler.sendEmptyMessageDelayed(18, 2000L);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mHandler.removeCallbacksAndMessages(null);
        unregisterReceiver(this.receiver);
    }
}
