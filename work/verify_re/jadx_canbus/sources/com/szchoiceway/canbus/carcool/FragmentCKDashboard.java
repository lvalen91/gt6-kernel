package com.szchoiceway.canbus.carcool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.FpmView;
import com.szchoiceway.view.SpeedBoardView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCKDashboard extends FragmentCanBase {
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.carcool.FragmentCKDashboard.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            FragmentCKDashboard.this.mHandler.obtainMessage(0, intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA")).sendToTarget();
        }
    };
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.carcool.FragmentCKDashboard.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            FragmentCKDashboard.this.onRefreshView((byte[]) msg.obj);
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ck_dashboard, container, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(byte[] param) {
        if (getActivity() == null || getView() == null) {
            return;
        }
        SpeedBoardView speedBoardView = (SpeedBoardView) getView().findViewById(R.id.speedView);
        if (speedBoardView != null) {
            speedBoardView.setSpeed(param[0] & 255);
        }
        TextView textView = (TextView) getView().findViewById(R.id.tvSpeed);
        if (textView != null) {
            textView.setText(String.valueOf(param[0] & 255));
        }
        FpmView fpmView = (FpmView) getView().findViewById(R.id.fpmView);
        if (fpmView != null) {
            fpmView.setValue(((param[1] & 255) << 8) + (param[2] & 255));
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        registerReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getContext().unregisterReceiver(this.receiver);
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        getContext().registerReceiver(this.receiver, intentFilter);
    }
}
