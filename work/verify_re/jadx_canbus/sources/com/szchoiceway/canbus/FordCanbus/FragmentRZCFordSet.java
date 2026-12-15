package com.szchoiceway.canbus.FordCanbus;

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
import android.widget.TextView;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentRZCFordSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentRZCFordSet";
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentRZCFordSet.this.GetstBasicInfoInfo();
            FragmentRZCFordSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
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
        String str = TAG;
        Log.d(str, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentRZCFordSet.TAG, "Thread run");
                    FragmentRZCFordSet.this.SendCmdLstToCanbus(new byte[]{-112, 2, 72, 0});
                    FragmentRZCFordSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_ford_set_console_f150_rzc, (ViewGroup) null);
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
        int[] iArr = {R.id.btnChangePrev0, R.id.btnChangePrev1, R.id.btnChangePrev2, R.id.btnChangePrev3, R.id.btnChangePrev4, R.id.btnChangePrev5, R.id.btnChangePrev6, R.id.btnChangeNext0, R.id.btnChangeNext1, R.id.btnChangeNext2, R.id.btnChangeNext3, R.id.btnChangeNext4, R.id.btnChangeNext5, R.id.btnChangeNext6, R.id.btnAttenuationPrev, R.id.btnAttenuationNext, R.id.btnFullrangePrev, R.id.btnFullrangeNext, R.id.btnCurVolPrev, R.id.btnCurVolNext, R.id.btnReset};
        for (int i = 0; i < 21; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnAttenuationNext /* -1609955036 */:
                int i = m_stBasicInfo.bAttenuate + 1;
                sendConsoleCmd(3, i <= 14 ? i : 14);
                break;
            case R.id.btnAttenuationPrev /* -1609955035 */:
                int i2 = m_stBasicInfo.bAttenuate - 1;
                sendConsoleCmd(3, i2 >= 0 ? i2 : 0);
                break;
            case R.id.btnChangeNext0 /* -1609954983 */:
                int i3 = m_stBasicInfo.bBASS + 1;
                sendConsoleCmd(2, i3 <= 14 ? i3 : 14);
                break;
            case R.id.btnChangeNext1 /* -1609954982 */:
                int i4 = m_stBasicInfo.bMIDDLE + 1;
                sendConsoleCmd(1, i4 <= 14 ? i4 : 14);
                break;
            case R.id.btnChangeNext2 /* -1609954971 */:
                int i5 = m_stBasicInfo.bTREBLE + 1;
                sendConsoleCmd(0, i5 <= 14 ? i5 : 14);
                break;
            case R.id.btnChangeNext3 /* -1609954960 */:
                int i6 = m_stBasicInfo.bFAD + 1;
                sendConsoleCmd(4, i6 <= 14 ? i6 : 14);
                break;
            case R.id.btnChangeNext4 /* -1609954951 */:
                int i7 = m_stBasicInfo.bBAL + 1;
                break;
            case R.id.btnChangeNext5 /* -1609954950 */:
                int i8 = m_stBasicInfo.bSpeedCompensatedVolume + 1;
                sendConsoleCmd(5, i8 <= 3 ? i8 : 3);
                break;
            case R.id.btnChangeNext6 /* -1609954949 */:
                int i9 = m_stBasicInfo.bSoundMode + 1;
                sendConsoleCmd(6, i9 <= 1 ? i9 : 1);
                break;
            case R.id.btnChangePrev0 /* -1609954928 */:
                int i10 = m_stBasicInfo.bBASS - 1;
                sendConsoleCmd(2, i10 >= 0 ? i10 : 0);
                break;
            case R.id.btnChangePrev1 /* -1609954927 */:
                int i11 = m_stBasicInfo.bMIDDLE - 1;
                sendConsoleCmd(1, i11 >= 0 ? i11 : 0);
                break;
            case R.id.btnChangePrev2 /* -1609954916 */:
                int i12 = m_stBasicInfo.bTREBLE - 1;
                if (i12 < 0) {
                    i12 = 0;
                }
                sendConsoleCmd(0, i12);
                break;
            case R.id.btnChangePrev3 /* -1609954905 */:
                int i13 = m_stBasicInfo.bFAD - 1;
                sendConsoleCmd(4, i13 >= 0 ? i13 : 0);
                break;
            case R.id.btnChangePrev4 /* -1609954896 */:
                int i14 = m_stBasicInfo.bBAL - 1;
                break;
            case R.id.btnChangePrev5 /* -1609954895 */:
                int i15 = m_stBasicInfo.bSpeedCompensatedVolume - 1;
                sendConsoleCmd(5, i15 >= 0 ? i15 : 0);
                break;
            case R.id.btnChangePrev6 /* -1609954894 */:
                int i16 = m_stBasicInfo.bSoundMode - 1;
                sendConsoleCmd(6, i16 >= 0 ? i16 : 0);
                break;
            case R.id.btnCurVolNext /* -1609954863 */:
                int i17 = m_stBasicInfo.bVOLUME + 1;
                if (i17 > 30) {
                    i17 = 30;
                }
                sendCurVolCmd(i17);
                break;
            case R.id.btnCurVolPrev /* -1609954862 */:
                int i18 = m_stBasicInfo.bVOLUME - 1;
                sendCurVolCmd(i18 >= 0 ? i18 : 0);
                break;
            case R.id.btnFullrangeNext /* -1609954792 */:
                int i19 = m_stBasicInfo.bComprehensive + 1;
                sendConsoleCmd(7, i19 <= 2 ? i19 : 2);
                break;
            case R.id.btnFullrangePrev /* -1609954791 */:
                int i20 = m_stBasicInfo.bComprehensive - 1;
                sendConsoleCmd(7, i20 >= 0 ? i20 : 0);
                break;
            case R.id.btnReset /* -1609954501 */:
                sendConsoleCmd(255, 0);
                break;
        }
    }

    public void sendConsoleCmd(int cmd, int val) {
        SendCmdLstToCanbus(new byte[]{-61, 2, (byte) cmd, (byte) val});
    }

    public void sendCurVolCmd(int val) {
        SendCmdLstToCanbus(new byte[]{Golf7CanService.CAN_GOLF7_TIMER_INFO, 1, (byte) val});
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
                FragmentRZCFordSet.this.mhandler.sendMessage(FragmentRZCFordSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = RZCFordCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bBASS < 7) {
            str = (m_stBasicInfo.bBASS - 7) + "";
        } else {
            str = "+" + (m_stBasicInfo.bBASS - 7);
        }
        WgtSetText(R.id.tvItemName0, str);
        if (m_stBasicInfo.bMIDDLE < 7) {
            str2 = (m_stBasicInfo.bMIDDLE - 7) + "";
        } else {
            str2 = "+" + (m_stBasicInfo.bMIDDLE - 7);
        }
        WgtSetText(R.id.tvItemName1, str2);
        if (m_stBasicInfo.bTREBLE < 7) {
            str3 = (m_stBasicInfo.bTREBLE - 7) + "";
        } else {
            str3 = "+" + (m_stBasicInfo.bTREBLE - 7);
        }
        WgtSetText(R.id.tvItemName2, str3);
        if (m_stBasicInfo.bFAD < 7) {
            str4 = (m_stBasicInfo.bFAD - 7) + "";
        } else {
            str4 = "+" + (m_stBasicInfo.bFAD - 7);
        }
        WgtSetText(R.id.tvItemName3, str4);
        if (m_stBasicInfo.bBAL < 7) {
            str5 = (m_stBasicInfo.bBAL - 7) + "";
        } else {
            str5 = "+" + (m_stBasicInfo.bBAL - 7);
        }
        WgtSetText(R.id.tvItemName4, str5);
        int i = m_stBasicInfo.bSpeedCompensatedVolume;
        if (i == 1) {
            str6 = "low";
        } else if (i != 2) {
            str6 = i != 3 ? "off" : "high";
        } else {
            str6 = "medium";
        }
        WgtSetText(R.id.tvItemName5, str6);
        WgtSetText(R.id.tvItemName6, m_stBasicInfo.bSoundMode != 1 ? "stereo" : "surround");
        if (m_stBasicInfo.bAttenuate < 7) {
            str7 = (m_stBasicInfo.bAttenuate - 7) + "";
        } else {
            str7 = "+" + (m_stBasicInfo.bAttenuate - 7);
        }
        WgtSetText(R.id.TvAttenuation, str7);
        int i2 = m_stBasicInfo.bComprehensive;
        if (i2 != 1) {
            str8 = i2 != 2 ? "Whole car" : "Driving side";
        } else {
            str8 = "Back seat";
        }
        WgtSetText(R.id.TvFullrange, str8);
        WgtSetText(R.id.TvCurVol, m_stBasicInfo.bVOLUME + "");
    }
}
