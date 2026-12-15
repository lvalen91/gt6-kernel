package com.szchoiceway.canbus.RiChan;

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
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentInfiniteESQAMP extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentInfiniteESQAMP";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentInfiniteESQAMP.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentInfiniteESQAMP.this.GetstBasicInfo();
            FragmentInfiniteESQAMP.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_infinite_esq_amp, (ViewGroup) null, false);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCRichanCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = TDRichanCan.GetstBasicInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.bVOLUME + "");
        WgtSetText(R.id.ZhongkongSet1, m_stBasicInfo.bBASS + "");
        WgtSetText(R.id.ZhongkongSet2, m_stBasicInfo.bTREBLE + "");
        WgtSetText(R.id.ZhongkongSet3, m_stBasicInfo.bBAL + "");
        WgtSetText(R.id.ZhongkongSet4, m_stBasicInfo.bFAD + "");
        WgtSetText(R.id.ZhongkongSet5, m_stBasicInfo.bSpeedCompensatedVolume + "");
        if (m_stBasicInfo.bBOSECenterpoint) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet6, string);
        WgtSetText(R.id.ZhongkongSet7, m_stBasicInfo.bSurroundVolume + "");
        if (m_stBasicInfo.bDriverSeatSoundField) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet8, string2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 33, 33});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, 33});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 35, 33});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 36, 33});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, 33});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, 33});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, 1});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 40, 33});
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 41, 1});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 33, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 35, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 36, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 40, 49});
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 41, 0});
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
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
