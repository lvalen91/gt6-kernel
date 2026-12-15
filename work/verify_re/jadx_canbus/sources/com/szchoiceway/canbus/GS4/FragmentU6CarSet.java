package com.szchoiceway.canbus.GS4;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentU6CarSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentU6CarSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mU6ShowSpeed = 1;
    private int mFrontRadarVol = 1;
    private int mCarSideAssistSysSeCurity = 1;
    private int mU6LeftRightSigh = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GS4.FragmentU6CarSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentU6CarSet.this.GetstBasicInfo();
            FragmentU6CarSet.this.OnRefreshCarSetInofo();
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GS4.FragmentU6CarSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentU6CarSet.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        this.mU6ShowSpeed = this.mProvider.getRecordInteger(SysProviderOpt.SYS_U6_SHOW_SPEED, this.mU6ShowSpeed);
        this.mFrontRadarVol = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FRONT_RADAR_VOL, this.mFrontRadarVol);
        this.mCarSideAssistSysSeCurity = this.mProvider.getRecordInteger(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, this.mCarSideAssistSysSeCurity);
        this.mU6LeftRightSigh = this.mProvider.getRecordInteger(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, this.mU6LeftRightSigh);
        Log.i(str, "onCreateView: mLogoType = " + this.mLogoType);
        if (this.mCarType != 82) {
            int i = this.mCarType;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_u6_console_set, (ViewGroup) null);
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
        int[] iArr = {R.id.BtnPrev0, R.id.BtnNext0, R.id.BtnPrev1, R.id.BtnNext1, R.id.BtnPrev2, R.id.BtnNext2, R.id.BtnPrev3, R.id.BtnNext3};
        for (int i = 0; i < 8; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnNext0 /* -1609957317 */:
                int i = this.mU6ShowSpeed;
                if (i == 1) {
                    this.mU6ShowSpeed = 0;
                } else if (i == 0) {
                    this.mU6ShowSpeed = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnNext1 /* -1609957316 */:
                int i2 = this.mFrontRadarVol;
                if (i2 == 1) {
                    this.mFrontRadarVol = 0;
                } else if (i2 == 0) {
                    this.mFrontRadarVol = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnNext2 /* -1609957305 */:
                int i3 = this.mCarSideAssistSysSeCurity;
                if (i3 == 1) {
                    this.mCarSideAssistSysSeCurity = 0;
                } else if (i3 == 0) {
                    this.mCarSideAssistSysSeCurity = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnNext3 /* -1609957298 */:
                int i4 = this.mU6LeftRightSigh;
                if (i4 == 1) {
                    this.mU6LeftRightSigh = 0;
                } else if (i4 == 0) {
                    this.mU6LeftRightSigh = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnPrev0 /* -1609956841 */:
                int i5 = this.mU6ShowSpeed;
                if (i5 == 1) {
                    this.mU6ShowSpeed = 0;
                } else if (i5 == 0) {
                    this.mU6ShowSpeed = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnPrev1 /* -1609956840 */:
                int i6 = this.mFrontRadarVol;
                if (i6 == 1) {
                    this.mFrontRadarVol = 0;
                } else if (i6 == 0) {
                    this.mFrontRadarVol = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnPrev2 /* -1609956829 */:
                int i7 = this.mCarSideAssistSysSeCurity;
                if (i7 == 1) {
                    this.mCarSideAssistSysSeCurity = 0;
                } else if (i7 == 0) {
                    this.mCarSideAssistSysSeCurity = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
            case R.id.BtnPrev3 /* -1609956822 */:
                int i8 = this.mU6LeftRightSigh;
                if (i8 == 1) {
                    this.mU6LeftRightSigh = 0;
                } else if (i8 == 0) {
                    this.mU6LeftRightSigh = 1;
                }
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_SHOW_SPEED, "" + this.mU6ShowSpeed);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_FRONT_RADAR_VOL, "" + this.mFrontRadarVol);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_Car_Side_Assist_Sys_SeCurity, "" + this.mCarSideAssistSysSeCurity);
                    this.mProvider.updateRecord(SysProviderOpt.SYS_U6_LEFT_RIGHT_SIGH, "" + this.mU6LeftRightSigh);
                }
                SendSetParm();
                break;
        }
        OnRefreshCarSetInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        if (this.mView == null) {
            return;
        }
        int i = this.mU6ShowSpeed;
        if (i != 0 && i == 1) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvU6ShowSpeed, string);
        int i2 = this.mFrontRadarVol;
        if (i2 == 1) {
            string2 = getString(R.string.lb_on);
        } else if (i2 == 0) {
            string2 = getString(R.string.lb_off);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontRadarVol, string2);
        int i3 = this.mCarSideAssistSysSeCurity;
        if (i3 == 1) {
            string3 = getString(R.string.lb_on);
        } else if (i3 == 0) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCarSideAssistSysSeCurity, string3);
        int i4 = this.mU6LeftRightSigh;
        if (i4 == 1) {
            string4 = getString(R.string.lb_on);
        } else if (i4 == 0) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLeftRightSwitch, string4);
    }

    public void SendSetParm() {
        int iBIT_OFF;
        int iBIT_OFF2;
        int iBIT_OFF3;
        int iBIT_OFF4;
        if (this.mU6ShowSpeed == 1) {
            iBIT_OFF = BIT_ON(0, 7);
        } else {
            iBIT_OFF = BIT_OFF(0, 7);
        }
        if (this.mFrontRadarVol == 1) {
            iBIT_OFF2 = BIT_ON(iBIT_OFF, 6);
        } else {
            iBIT_OFF2 = BIT_OFF(iBIT_OFF, 6);
        }
        if (this.mCarSideAssistSysSeCurity == 1) {
            iBIT_OFF3 = BIT_ON(iBIT_OFF2, 5);
        } else {
            iBIT_OFF3 = BIT_OFF(iBIT_OFF2, 5);
        }
        if (this.mU6LeftRightSigh == 1) {
            iBIT_OFF4 = BIT_ON(iBIT_OFF3, 4);
        } else {
            iBIT_OFF4 = BIT_OFF(iBIT_OFF3, 4);
        }
        byte[] bArr = {-124, 1, 0};
        bArr[2] = (byte) iBIT_OFF4;
        SendCmdLstToCanbus(bArr);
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
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    for (int i4 = 0; i4 < length; i4++) {
                        bArr2[i4 + 2] = bArr[i4];
                    }
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "SendCmdLstToCanbus : " + EventUtils.bytesToHexString(bArr));
    }
}
