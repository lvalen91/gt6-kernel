package com.szchoiceway.canbus.Jeep;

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
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentKwJcuvSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentKwJcuvSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentKwJcuvSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentKwJcuvSet.this.GetstBasicInfoInfo();
            FragmentKwJcuvSet.this.OnRefreshXPCarSetInofo();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentKwJcuvSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentKwJcuvSet.TAG, "Thread run");
                    FragmentKwJcuvSet.this.SendCmdLstToCanbus(new byte[]{-112, 1, 23});
                    FragmentKwJcuvSet.this.SendCmdLstToCanbus(new byte[]{-112, 1, 88});
                    FragmentKwJcuvSet.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_dodge_jcuv_set_kw, (ViewGroup) null);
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
        int[] iArr = {R.id.BtnPrev_RearScreen, R.id.BtnNext_RearScreen, R.id.BtnPrev_RearDisplay, R.id.BtnNext_RearDisplay, R.id.BtnPrev_ZhongkongSet44, R.id.BtnNext_ZhongkongSet44, R.id.BtnPrev_ZhongkongSet45, R.id.BtnNext_ZhongkongSet45, R.id.BtnPrev_ZhongkongSet46, R.id.BtnNext_ZhongkongSet46, R.id.BtnPrev_ZhongkongSet47, R.id.BtnNext_ZhongkongSet47, R.id.BtnPrev_ZhongkongSet48, R.id.BtnNext_ZhongkongSet48, R.id.BtnPrev_ZhongkongSet49, R.id.BtnNext_ZhongkongSet49, R.id.BtnPrev_ZhongkongSet50, R.id.BtnNext_ZhongkongSet50, R.id.BtnPrev_ZhongkongSet51, R.id.BtnNext_ZhongkongSet51, R.id.BtnPrev_ZhongkongSet52, R.id.BtnNext_ZhongkongSet52, R.id.BtnPrev_ZhongkongSet53, R.id.BtnNext_ZhongkongSet53};
        for (int i = 0; i < 24; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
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
            case R.id.BtnNext_RearDisplay /* -1609956998 */:
            case R.id.BtnPrev_RearDisplay /* -1609956532 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bRearDisplay = !stbasicinfo.bRearDisplay;
                SendCmdLstToCanbus(new byte[]{-40, 2, 2, m_stBasicInfo.bRearDisplay ? (byte) 1 : (byte) 0});
                break;
            case R.id.BtnNext_RearScreen /* -1609956995 */:
            case R.id.BtnPrev_RearScreen /* -1609956529 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bRearScreen = !stbasicinfo2.bRearScreen;
                SendCmdLstToCanbus(new byte[]{-40, 2, 1, m_stBasicInfo.bRearScreen ? (byte) 1 : (byte) 0});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_ZhongkongSet44 /* -1609956889 */:
                        m_stBasicInfo.iVolume++;
                        if (m_stBasicInfo.iVolume > 38) {
                            m_stBasicInfo.iVolume = 38;
                        }
                        SendXPAmpToCan((byte) 2, m_stBasicInfo.iVolume);
                        break;
                    case R.id.BtnNext_ZhongkongSet45 /* -1609956888 */:
                        m_stBasicInfo.iBalance++;
                        if (m_stBasicInfo.iBalance > 19) {
                            m_stBasicInfo.iBalance = 19;
                        }
                        SendXPAmpToCan((byte) 4, m_stBasicInfo.iBalance);
                        break;
                    case R.id.BtnNext_ZhongkongSet46 /* -1609956887 */:
                        m_stBasicInfo.iFader++;
                        if (m_stBasicInfo.iFader > 19) {
                            m_stBasicInfo.iFader = 19;
                        }
                        SendXPAmpToCan((byte) 3, m_stBasicInfo.iFader);
                        break;
                    case R.id.BtnNext_ZhongkongSet47 /* -1609956886 */:
                        m_stBasicInfo.iBass++;
                        if (m_stBasicInfo.iBass > 19) {
                            m_stBasicInfo.iBass = 19;
                        }
                        SendXPAmpToCan((byte) 5, m_stBasicInfo.iBass);
                        break;
                    case R.id.BtnNext_ZhongkongSet48 /* -1609956885 */:
                        m_stBasicInfo.iMiddle++;
                        if (m_stBasicInfo.iMiddle > 19) {
                            m_stBasicInfo.iMiddle = 19;
                        }
                        SendXPAmpToCan((byte) 7, m_stBasicInfo.iMiddle);
                        break;
                    case R.id.BtnNext_ZhongkongSet49 /* -1609956884 */:
                        m_stBasicInfo.iTreble++;
                        if (m_stBasicInfo.iTreble > 19) {
                            m_stBasicInfo.iTreble = 19;
                        }
                        SendXPAmpToCan((byte) 6, m_stBasicInfo.iTreble);
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet51 /* -1609956881 */:
                                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                                stbasicinfo3.bySpeed = (byte) (stbasicinfo3.bySpeed + 1);
                                if (m_stBasicInfo.bySpeed > 3) {
                                    m_stBasicInfo.bySpeed = (byte) 0;
                                }
                                SendXPAmpToCan((byte) 9, m_stBasicInfo.bySpeed);
                                break;
                            case R.id.BtnNext_ZhongkongSet52 /* -1609956880 */:
                                if (m_stBasicInfo.bSurround_Sound) {
                                    SendXPAmpToCan((byte) 10, 0);
                                } else {
                                    SendXPAmpToCan((byte) 10, 1);
                                }
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnPrev_ZhongkongSet44 /* -1609956424 */:
                                        m_stBasicInfo.iVolume--;
                                        if (m_stBasicInfo.iVolume < 0) {
                                            m_stBasicInfo.iVolume = 0;
                                        }
                                        SendXPAmpToCan((byte) 2, m_stBasicInfo.iVolume);
                                        break;
                                    case R.id.BtnPrev_ZhongkongSet45 /* -1609956423 */:
                                        m_stBasicInfo.iBalance--;
                                        if (m_stBasicInfo.iBalance < 1) {
                                            m_stBasicInfo.iBalance = 1;
                                        }
                                        SendXPAmpToCan((byte) 4, m_stBasicInfo.iBalance);
                                        break;
                                    case R.id.BtnPrev_ZhongkongSet46 /* -1609956422 */:
                                        m_stBasicInfo.iFader--;
                                        if (m_stBasicInfo.iFader < 1) {
                                            m_stBasicInfo.iFader = 1;
                                        }
                                        SendXPAmpToCan((byte) 3, m_stBasicInfo.iFader);
                                        break;
                                    case R.id.BtnPrev_ZhongkongSet47 /* -1609956421 */:
                                        m_stBasicInfo.iBass--;
                                        if (m_stBasicInfo.iBass < 1) {
                                            m_stBasicInfo.iBass = 1;
                                        }
                                        SendXPAmpToCan((byte) 5, m_stBasicInfo.iBass);
                                        break;
                                    case R.id.BtnPrev_ZhongkongSet48 /* -1609956420 */:
                                        m_stBasicInfo.iMiddle--;
                                        if (m_stBasicInfo.iMiddle < 1) {
                                            m_stBasicInfo.iMiddle = 1;
                                        }
                                        SendXPAmpToCan((byte) 7, m_stBasicInfo.iMiddle);
                                        break;
                                    case R.id.BtnPrev_ZhongkongSet49 /* -1609956419 */:
                                        m_stBasicInfo.iTreble--;
                                        if (m_stBasicInfo.iTreble < 1) {
                                            m_stBasicInfo.iTreble = 1;
                                        }
                                        SendXPAmpToCan((byte) 6, m_stBasicInfo.iTreble);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnPrev_ZhongkongSet51 /* -1609956416 */:
                                                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                                                stbasicinfo4.bySpeed = (byte) (stbasicinfo4.bySpeed - 1);
                                                if (m_stBasicInfo.bySpeed < 0) {
                                                    m_stBasicInfo.bySpeed = (byte) 3;
                                                }
                                                SendXPAmpToCan((byte) 9, m_stBasicInfo.bySpeed);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet52 /* -1609956415 */:
                                                if (m_stBasicInfo.bSurround_Sound) {
                                                    SendXPAmpToCan((byte) 10, 0);
                                                } else {
                                                    stBasicInfo stbasicinfo5 = m_stBasicInfo;
                                                    stbasicinfo5.bSurround_Sound = !stbasicinfo5.bSurround_Sound;
                                                    SendXPAmpToCan((byte) 10, 1);
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentKwJcuvSet.this.mhandler.sendMessage(FragmentKwJcuvSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = DodgeJcuvKwCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void SendXPAmpToCan(byte a, int b) {
        byte[] bArr = {-124, 2, 1, 1};
        bArr[2] = a;
        bArr[3] = (byte) b;
        SendCmdLstToCanbus(bArr);
    }

    public void OnRefreshXPCarSetInofo() {
        String string;
        String string2;
        String str;
        String str2;
        String string3;
        String string4;
        String string5;
        Log.d(TAG, "****OnRefreshXPCarSetInofo***");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bRearScreen) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearScreen, string);
        if (m_stBasicInfo.bRearDisplay) {
            string2 = getString(R.string.lbl_front_video);
        } else {
            string2 = getString(R.string.lbl_rear_aux);
        }
        WgtSetText(R.id.TvRearDisplay, string2);
        WgtSetText(R.id.ZhongkongSet44, m_stBasicInfo.iVolume + "");
        if (m_stBasicInfo.iBalance <= 9) {
            str = "L" + Math.abs(m_stBasicInfo.iBalance - 10);
        } else {
            str = "R" + (m_stBasicInfo.iBalance - 10);
        }
        WgtSetText(R.id.ZhongkongSet45, str);
        if (m_stBasicInfo.iFader <= 9) {
            str2 = "F" + Math.abs(m_stBasicInfo.iFader - 10);
        } else {
            str2 = "R" + (m_stBasicInfo.iFader - 10);
        }
        WgtSetText(R.id.ZhongkongSet46, str2);
        WgtSetText(R.id.ZhongkongSet47, (m_stBasicInfo.iBass - 10) + "");
        WgtSetText(R.id.ZhongkongSet48, (m_stBasicInfo.iMiddle - 10) + "");
        WgtSetText(R.id.ZhongkongSet49, (m_stBasicInfo.iTreble - 10) + "");
        if (m_stBasicInfo.bAmp) {
            string3 = getString(R.string.lb_have);
        } else {
            string3 = getString(R.string.lb_no_have);
        }
        WgtSetText(R.id.ZhongkongSet50, string3);
        String string6 = ((int) m_stBasicInfo.bySpeed) + "";
        if (m_stBasicInfo.bySpeed == 0) {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet51, string6);
        if (!m_stBasicInfo.bSurround_Sound) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet52, string4);
        if (!m_stBasicInfo.bAmplifier) {
            string5 = getString(R.string.lb_off);
        } else {
            string5 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet53, string5);
    }
}
