package com.szchoiceway.canbus.FordCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentRZCFordLamp extends FragmentCanBase implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static final String TAG = "FragmentRZCFordLamp";
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();
    SeekBar mLightSeekBar;
    private consoleModule mModule = new consoleModule();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private CheckBox mChkLampIceBlue = null;
    private CheckBox mChkLampOrange = null;
    private CheckBox mChkLampSoftBlue = null;
    private CheckBox mChkLampRed = null;
    private CheckBox mChkLampGreen = null;
    private CheckBox mChkLampBlue = null;
    private CheckBox mChkLampPurple = null;
    private int iLamp = 0;
    private int mLight_Progress = 50;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordLamp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentRZCFordLamp.this.GetstBasicInfoInfo();
            FragmentRZCFordLamp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        unregisterReceiver();
        this.mhandler.removeCallbacksAndMessages(null);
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
        sendQToCan((byte) 97);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 97, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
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
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_carair_lamp, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.ChkLampIceBlue);
        this.mChkLampIceBlue = checkBox;
        if (checkBox != null) {
            checkBox.setOnClickListener(this);
        }
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.ChkLampOrange);
        this.mChkLampOrange = checkBox2;
        if (checkBox2 != null) {
            checkBox2.setOnClickListener(this);
        }
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.ChkLampSoftBlue);
        this.mChkLampSoftBlue = checkBox3;
        if (checkBox3 != null) {
            checkBox3.setOnClickListener(this);
        }
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.ChkLampRed);
        this.mChkLampRed = checkBox4;
        if (checkBox4 != null) {
            checkBox4.setOnClickListener(this);
        }
        CheckBox checkBox5 = (CheckBox) view.findViewById(R.id.ChkLampGreen);
        this.mChkLampGreen = checkBox5;
        if (checkBox5 != null) {
            checkBox5.setOnClickListener(this);
        }
        CheckBox checkBox6 = (CheckBox) view.findViewById(R.id.ChkLampBlue);
        this.mChkLampBlue = checkBox6;
        if (checkBox6 != null) {
            checkBox6.setOnClickListener(this);
        }
        CheckBox checkBox7 = (CheckBox) view.findViewById(R.id.ChkLampPurple);
        this.mChkLampPurple = checkBox7;
        if (checkBox7 != null) {
            checkBox7.setOnClickListener(this);
        }
        int[] iArr = {R.id.LED_LightDown, R.id.LED_LightUp};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mLight_Progress = m_stBasicInfo.iAMbientLight;
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.LightSeekBar);
        this.mLightSeekBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
            this.mLightSeekBar.setProgress(this.mLight_Progress);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = view.getId();
        switch (id) {
            case R.id.ChkLampBlue /* -1609956314 */:
                this.iLamp = 6;
                break;
            case R.id.ChkLampGreen /* -1609956313 */:
                this.iLamp = 5;
                break;
            case R.id.ChkLampIceBlue /* -1609956312 */:
                this.iLamp = 1;
                break;
            case R.id.ChkLampOrange /* -1609956311 */:
                this.iLamp = 2;
                break;
            case R.id.ChkLampPurple /* -1609956310 */:
                this.iLamp = 7;
                break;
            case R.id.ChkLampRed /* -1609956309 */:
                this.iLamp = 4;
                break;
            case R.id.ChkLampSoftBlue /* -1609956308 */:
                this.iLamp = 3;
                break;
            default:
                switch (id) {
                    case R.id.LED_LightDown /* -1609956069 */:
                        int i = m_stBasicInfo.iAMbientLight;
                        this.mLight_Progress = i;
                        if (i > 0) {
                            this.mLight_Progress = i - 5;
                        }
                        if (this.mLight_Progress < 0) {
                            this.mLight_Progress = 0;
                        }
                        SeekBar seekBar = this.mLightSeekBar;
                        if (seekBar != null) {
                            seekBar.setProgress(this.mLight_Progress);
                        }
                        break;
                    case R.id.LED_LightUp /* -1609956068 */:
                        int i2 = m_stBasicInfo.iAMbientLight;
                        this.mLight_Progress = i2;
                        if (i2 < 100) {
                            this.mLight_Progress = i2 + 5;
                        }
                        if (this.mLight_Progress > 100) {
                            this.mLight_Progress = 100;
                        }
                        SeekBar seekBar2 = this.mLightSeekBar;
                        if (seekBar2 != null) {
                            seekBar2.setProgress(this.mLight_Progress);
                        }
                        break;
                }
                break;
        }
        sendCarInfor(this.iLamp, this.mLight_Progress);
    }

    public void sendCarInfor(int lamp, int light) {
        Log.i(TAG, "sendCarInfor lamp = " + lamp + ", light = " + light);
        byte[] bArr = {-59, 2, 0, 0};
        bArr[2] = (byte) lamp;
        bArr[3] = (byte) light;
        SendCmdLstToCanbus(bArr);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentRZCFordLamp.this.mhandler.sendMessage(FragmentRZCFordLamp.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = RZCFordCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        CheckBox checkBox = this.mChkLampIceBlue;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        CheckBox checkBox2 = this.mChkLampOrange;
        if (checkBox2 != null) {
            checkBox2.setChecked(false);
        }
        CheckBox checkBox3 = this.mChkLampSoftBlue;
        if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        CheckBox checkBox4 = this.mChkLampRed;
        if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        CheckBox checkBox5 = this.mChkLampGreen;
        if (checkBox5 != null) {
            checkBox5.setChecked(false);
        }
        CheckBox checkBox6 = this.mChkLampBlue;
        if (checkBox6 != null) {
            checkBox6.setChecked(false);
        }
        CheckBox checkBox7 = this.mChkLampPurple;
        if (checkBox7 != null) {
            checkBox7.setChecked(false);
        }
        this.iLamp = m_stBasicInfo.iLamp;
        this.mProvider.updateRecord(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, m_stBasicInfo.iLamp + "");
        switch (m_stBasicInfo.iLamp) {
            case 1:
                CheckBox checkBox8 = this.mChkLampIceBlue;
                if (checkBox8 != null) {
                    checkBox8.setChecked(true);
                }
                break;
            case 2:
                CheckBox checkBox9 = this.mChkLampOrange;
                if (checkBox9 != null) {
                    checkBox9.setChecked(true);
                }
                break;
            case 3:
                CheckBox checkBox10 = this.mChkLampSoftBlue;
                if (checkBox10 != null) {
                    checkBox10.setChecked(true);
                }
                break;
            case 4:
                CheckBox checkBox11 = this.mChkLampRed;
                if (checkBox11 != null) {
                    checkBox11.setChecked(true);
                }
                break;
            case 5:
                CheckBox checkBox12 = this.mChkLampGreen;
                if (checkBox12 != null) {
                    checkBox12.setChecked(true);
                }
                break;
            case 6:
                CheckBox checkBox13 = this.mChkLampBlue;
                if (checkBox13 != null) {
                    checkBox13.setChecked(true);
                }
                break;
            case 7:
                CheckBox checkBox14 = this.mChkLampPurple;
                if (checkBox14 != null) {
                    checkBox14.setChecked(true);
                }
                break;
        }
        int i = m_stBasicInfo.iAMbientLight;
        this.mLight_Progress = i;
        SeekBar seekBar = this.mLightSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(i);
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

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser && seekBar.getId() == R.id.LightSeekBar) {
            this.mLight_Progress = progress;
            sendCarInfor(this.iLamp, progress);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Log.i(TAG, "onStopTrackingTouch progress = " + seekBar.getProgress());
        if (seekBar.getId() != R.id.LightSeekBar) {
            return;
        }
        sendCarInfor(this.iLamp, this.mLight_Progress);
    }
}
