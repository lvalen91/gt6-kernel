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
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTDFordSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTDFordSet";
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private int bAirBag = 1;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentTDFordSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTDFordSet.this.GetstBasicInfoInfo();
            FragmentTDFordSet.this.OnRefreshCarSetInofo();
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
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentTDFordSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentTDFordSet.TAG, "Thread run");
                    FragmentTDFordSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_set_console_td, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_distance_unit, R.id.BtnNext_distance_unit, R.id.BtnPrev_lan_setting, R.id.BtnNext_lan_setting, R.id.btnPrevAirBag, R.id.btnNextAirBag};
        for (int i = 0; i < 6; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.layout_airbag);
        if (viewFindViewById2 != null) {
            if (this.mAirSupplierID == 10 || this.mAirSupplierID == 22) {
                viewFindViewById2.setVisibility(0);
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
        this.bAirBag = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnNext_distance_unit /* -1609956849 */:
            case R.id.BtnPrev_distance_unit /* -1609956384 */:
                stBasicInfo stbasicinfo = this.m_stBasicInfo;
                stbasicinfo.bMileUnit = !stbasicinfo.bMileUnit;
                sendCarSet(EventUtils.CARTYPE_Yema_Mid, this.m_stBasicInfo.bMileUnit ? 15 : 14);
                break;
            case R.id.BtnNext_lan_setting /* -1609956848 */:
                int i = this.m_stBasicInfo.iLanguage + 1;
                if (i > 3) {
                    i = 3;
                }
                sendCarSet(EventUtils.CARTYPE_LKSS, i);
                break;
            case R.id.BtnPrev_lan_setting /* -1609956383 */:
                int i2 = this.m_stBasicInfo.iLanguage - 1;
                sendCarSet(EventUtils.CARTYPE_LKSS, i2 >= 1 ? i2 : 1);
                break;
            case R.id.btnNextAirBag /* -1609954684 */:
                int i3 = this.bAirBag + 1;
                this.bAirBag = i3;
                if (i3 > 2) {
                    this.bAirBag = 2;
                }
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnPrevAirBag /* -1609954593 */:
                int i4 = this.bAirBag - 1;
                this.bAirBag = i4;
                if (i4 < 0) {
                    this.bAirBag = 0;
                }
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag + "");
                OnRefreshCarSetInofo();
                break;
        }
    }

    private void sendCarSet(int key, int value) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) value;
        SendCmdLstToCanbus(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        getContext().sendBroadcast(intent);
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
                FragmentTDFordSet.this.mhandler.sendMessage(FragmentTDFordSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        this.m_stBasicInfo = TDFordCan.GetstBasicInfo();
    }

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String string;
        if (getActivity() == null || this.mView == null) {
            return;
        }
        WgtSetText(R.id.Tvdistance_unit, this.m_stBasicInfo.bMileUnit ? "mile" : "Km");
        if (this.m_stBasicInfo.iLanguage == 1) {
            str = "简体中文";
        } else {
            str = this.m_stBasicInfo.iLanguage == 3 ? "Tiếng Việt" : "English";
        }
        WgtSetText(R.id.Tvlan_setting, str);
        int i = this.bAirBag;
        if (i == 1) {
            string = getString(R.string.lbl_airbag) + "-1";
        } else if (i == 2) {
            string = getString(R.string.lbl_airbag) + "-2";
        } else {
            string = getString(R.string.lbl_Invalid);
        }
        WgtSetText(R.id.TvAirBag, string);
    }
}
