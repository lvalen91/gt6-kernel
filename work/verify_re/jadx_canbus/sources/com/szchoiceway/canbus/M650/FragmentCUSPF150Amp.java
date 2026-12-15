package com.szchoiceway.canbus.M650;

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
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCUSPF150Amp extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentCUSPF150Amp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.M650.FragmentCUSPF150Amp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCUSPF150Amp.this.GetstBasicInfo();
            FragmentCUSPF150Amp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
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
        SendCmdLstToCanbus(new byte[]{-109, 2, -116, 0});
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.M650.FragmentCUSPF150Amp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentCUSPF150Amp.TAG, "Thread run");
                    FragmentCUSPF150Amp.this.registerReceiver();
                    FragmentCUSPF150Amp.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_m650_f150_amp, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8};
        for (int i = 0; i < 18; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 34, 33});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                byte[] bArr = {EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 42, 33};
                SendCmdLstToCanbus(bArr);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 35, 33});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 37, 33});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 36, 33});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 46, 33});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 47, 33});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i = m_stBasicInfo.iLanguage + 1;
                int i2 = i <= 4 ? i : 4;
                SendCmdLstToCanbus(new byte[]{-16, 1, (byte) i2});
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_LANGUAGE_KEY, "" + i2);
                OnRefreshCarSetInofo();
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                SendCmdLstToCanbus(new byte[]{-15, 1, 1});
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_TEMP_UNIT_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                OnRefreshCarSetInofo();
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 34, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 42, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 35, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 37, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 36, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 46, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 47, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i3 = m_stBasicInfo.iLanguage - 1;
                if (i3 < 0) {
                    i3 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-16, 1, (byte) i3});
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_LANGUAGE_KEY, "" + i3);
                OnRefreshCarSetInofo();
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                SendCmdLstToCanbus(new byte[]{-15, 1, 0});
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_TEMP_UNIT_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                OnRefreshCarSetInofo();
                break;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentCUSPF150Amp.this.mhandler.sendMessage(FragmentCUSPF150Amp.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void SetPicID(int iResID, int iPicID) {
        ImageView imageView;
        if (this.mView == null || getActivity() == null || (imageView = (ImageView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        imageView.setBackgroundResource(iPicID);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void OnRefreshCarSetInofo() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        m_stBasicInfo.iLanguage = this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_LANGUAGE_KEY, 0);
        m_stBasicInfo.iTempUnit = this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_TEMP_UNIT_KEY, 0);
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iBass + "");
        WgtSetText(R.id.ZhongkongSet1, m_stBasicInfo.iMiddle + "");
        WgtSetText(R.id.ZhongkongSet2, m_stBasicInfo.iTreble + "");
        WgtSetText(R.id.ZhongkongSet3, m_stBasicInfo.iBalanceFR + "");
        String string = m_stBasicInfo.iBalanceLR + "";
        WgtSetText(R.id.ZhongkongSet4, string);
        int i = m_stBasicInfo.iDspOccupancy;
        if (i == 0) {
            string = getString(R.string.lbl_all);
        } else if (i == 1) {
            string = getString(R.string.lb_sound_driver);
        }
        WgtSetText(R.id.ZhongkongSet5, string);
        int i2 = m_stBasicInfo.iAdaptiveVolume;
        if (i2 == 0) {
            string = getString(R.string.lb_off);
        } else if (i2 == 1) {
            string = getString(R.string.lbl_low);
        } else if (i2 == 2) {
            string = getString(R.string.lbl_middle);
        } else if (i2 == 3) {
            string = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet6, string);
        int i3 = m_stBasicInfo.iLanguage;
        if (i3 == 0) {
            string = "中文";
        } else if (i3 == 1) {
            string = "English";
        } else if (i3 == 2) {
            string = "العربية";
        } else if (i3 == 3) {
            string = "Français";
        } else if (i3 == 4) {
            string = "Other";
        }
        WgtSetText(R.id.ZhongkongSet7, string);
        int i4 = m_stBasicInfo.iTempUnit;
        if (i4 == 0) {
            string = "℃";
        } else if (i4 == 1) {
            string = "℉";
        }
        WgtSetText(R.id.ZhongkongSet8, string);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = M650CUSPCan.GetstBasicInfo();
    }
}
