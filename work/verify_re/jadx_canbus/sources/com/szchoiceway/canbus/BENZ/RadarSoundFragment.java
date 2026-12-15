package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class RadarSoundFragment extends BaseFragment implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
    private static final int REFRESH_WHAT_UI = 530;
    private SeekBar mDaySeekBar;
    private int radarSound;
    private TextView tvDayLightValue;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.RadarSoundFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (EventUtils.ZXW_TD_LANDROVER_ACTION_CAR_RADAR_EVT.equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("radarSound", 0);
                Message messageObtain = Message.obtain();
                messageObtain.what = RadarSoundFragment.REFRESH_WHAT_UI;
                messageObtain.arg1 = intExtra;
                RadarSoundFragment.this.handler.removeMessages(RadarSoundFragment.REFRESH_WHAT_UI);
                RadarSoundFragment.this.handler.sendMessage(messageObtain);
            }
        }
    };
    private Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.BENZ.RadarSoundFragment.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != RadarSoundFragment.REFRESH_WHAT_UI) {
                return;
            }
            RadarSoundFragment.this.refreshView(msg.arg1);
        }
    };

    @Override // com.szchoiceway.atmosphere.base.BaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_radar_sound;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshView(int radarSound) {
        this.radarSound = radarSound;
        if (this.tvDayLightValue == null || this.mDaySeekBar == null || getActivity() == null || radarSound == this.mDaySeekBar.getProgress()) {
            return;
        }
        this.mDaySeekBar.setOnSeekBarChangeListener(null);
        this.mDaySeekBar.setProgress(radarSound);
        this.mDaySeekBar.setOnSeekBarChangeListener(this);
        TextView textView = this.tvDayLightValue;
        if (textView != null) {
            textView.setText(radarSound + "");
        }
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mDaySeekBar = (SeekBar) view.findViewById(R.id.seekDay);
        this.tvDayLightValue = (TextView) view.findViewById(R.id.tvDayLightValue);
        SeekBar seekBar = this.mDaySeekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
        }
        view.findViewById(R.id.btnDaySub).setOnClickListener(this);
        view.findViewById(R.id.btnDayAdd).setOnClickListener(this);
        getContext().registerReceiver(this.mReceiver, new IntentFilter(EventUtils.ZXW_TD_LANDROVER_ACTION_CAR_RADAR_EVT));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getContext().unregisterReceiver(this.mReceiver);
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (progress == 0) {
            SendCmdLstToCanbus(CanApp.getInstance(), new byte[]{-58, 2, 17, 0});
            return;
        }
        SendCmdLstToCanbus(CanApp.getInstance(), new byte[]{-58, 2, 17, 1});
        SystemClock.sleep(50L);
        byte[] bArr = {-58, 2, 18, 0};
        bArr[3] = (byte) progress;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnDayAdd /* -1609954854 */:
                if (this.radarSound <= 10) {
                    SendCmdLstToCanbus(CanApp.getInstance(), new byte[]{-58, 2, 17, 1});
                    SystemClock.sleep(50L);
                    byte[] bArr = {-58, 2, 18, 0};
                    bArr[3] = (byte) (this.radarSound + 1);
                    SendCmdLstToCanbus(CanApp.getInstance(), bArr);
                    break;
                }
                break;
            case R.id.btnDaySub /* -1609954853 */:
                if (this.radarSound >= 0) {
                    SendCmdLstToCanbus(CanApp.getInstance(), new byte[]{-58, 2, 17, 1});
                    SystemClock.sleep(50L);
                    byte[] bArr2 = {-58, 2, 18, 0};
                    bArr2[3] = (byte) (this.radarSound - 1);
                    SendCmdLstToCanbus(CanApp.getInstance(), bArr2);
                    break;
                }
                break;
        }
    }
}
