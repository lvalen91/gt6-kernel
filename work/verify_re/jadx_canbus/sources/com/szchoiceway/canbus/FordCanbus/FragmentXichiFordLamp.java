package com.szchoiceway.canbus.FordCanbus;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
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
public class FragmentXichiFordLamp extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiFordLamp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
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
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentXichiFordLamp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXichiFordLamp.this.GetstBasicInfoInfo();
            FragmentXichiFordLamp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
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
        sendQToCan((byte) 7);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-15, 1, 1};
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
        if (view == null || view == null) {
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
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.ChkLampBlue /* -1609956314 */:
                sendCarInfor(6);
                break;
            case R.id.ChkLampGreen /* -1609956313 */:
                sendCarInfor(5);
                break;
            case R.id.ChkLampIceBlue /* -1609956312 */:
                sendCarInfor(1);
                break;
            case R.id.ChkLampOrange /* -1609956311 */:
                sendCarInfor(2);
                break;
            case R.id.ChkLampPurple /* -1609956310 */:
                sendCarInfor(7);
                break;
            case R.id.ChkLampRed /* -1609956309 */:
                sendCarInfor(4);
                break;
            case R.id.ChkLampSoftBlue /* -1609956308 */:
                sendCarInfor(3);
                break;
        }
    }

    public void sendCarInfor(int lamp) {
        Log.i(TAG, "sendCarInfor:" + lamp);
        byte[] bArr = {-105, 2, 97, 0};
        bArr[3] = (byte) lamp;
        SendCmdLstToCanbus(bArr);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = XinChiFordCan.GetstBasicInfo();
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
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }
}
