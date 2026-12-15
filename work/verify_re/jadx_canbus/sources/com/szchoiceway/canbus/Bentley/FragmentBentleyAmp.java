package com.szchoiceway.canbus.Bentley;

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
public class FragmentBentleyAmp extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBentleyAmp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyAmp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleyAmp.this.GetstBasicInfo();
            FragmentBentleyAmp.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 23);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_bentley_amp, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10};
        for (int i = 0; i < 22; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                int i2 = m_stBasicInfo.iFADVol + 1;
                i = i2 <= 19 ? i2 : 19;
                m_stBasicInfo.iFADVol = i;
                SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                int i3 = m_stBasicInfo.iBALVol + 1;
                i = i3 <= 19 ? i3 : 19;
                m_stBasicInfo.iBALVol = i;
                SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 8, -86});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                int i4 = m_stBasicInfo.byASLVal + 1;
                if (i4 > 3) {
                    i4 = 3;
                }
                m_stBasicInfo.byASLVal = i4;
                SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) i4});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                int i5 = m_stBasicInfo.iBassVol + 1;
                i = i5 <= 19 ? i5 : 19;
                m_stBasicInfo.iBassVol = i;
                SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i6 = m_stBasicInfo.iTrebleVol + 1;
                i = i6 <= 19 ? i6 : 19;
                m_stBasicInfo.iTrebleVol = i;
                SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                int i7 = m_stBasicInfo.iMiddleVol + 1;
                i = i7 <= 19 ? i7 : 19;
                m_stBasicInfo.iMiddleVol = i;
                SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i8 = m_stBasicInfo.iMainVol + 1;
                if (i8 > 38) {
                    i8 = 38;
                }
                m_stBasicInfo.iMainVol = i8;
                SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) i8});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i9 = m_stBasicInfo.byAMPPwrOnoff + 1;
                if (i9 > 1) {
                    i9 = 0;
                }
                m_stBasicInfo.byAMPPwrOnoff = i9;
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i9});
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                int i10 = m_stBasicInfo.byLoopbacksoundVal + 1;
                if (i10 > 1) {
                    i10 = 0;
                }
                m_stBasicInfo.byLoopbacksoundVal = i10;
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i10});
                break;
            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                int i11 = m_stBasicInfo.byOriginalAMPNode + 1;
                if (i11 > 1) {
                    i11 = 1;
                }
                m_stBasicInfo.byOriginalAMPNode = i11;
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i11});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                int i12 = m_stBasicInfo.iFADVol - 1;
                if (i12 < 1) {
                    i12 = 1;
                }
                m_stBasicInfo.iFADVol = i12;
                SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) i12});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                int i13 = m_stBasicInfo.iBALVol - 1;
                if (i13 < 1) {
                    i13 = 1;
                }
                m_stBasicInfo.iBALVol = i13;
                SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) i13});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                int i14 = m_stBasicInfo.byASLVal - 1;
                if (i14 < 0) {
                    i14 = 0;
                }
                m_stBasicInfo.byASLVal = i14;
                Log.i(TAG, "byItemVal == " + i14);
                SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) i14});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                int i15 = m_stBasicInfo.iBassVol - 1;
                if (i15 < 1) {
                    i15 = 1;
                }
                m_stBasicInfo.iBassVol = i15;
                SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) i15});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i16 = m_stBasicInfo.iTrebleVol - 1;
                if (i16 < 1) {
                    i16 = 1;
                }
                m_stBasicInfo.iTrebleVol = i16;
                SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) i16});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                int i17 = m_stBasicInfo.iMiddleVol - 1;
                if (i17 < 1) {
                    i17 = 1;
                }
                m_stBasicInfo.iMiddleVol = i17;
                SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) i17});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i18 = m_stBasicInfo.iMainVol - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                m_stBasicInfo.iMainVol = i18;
                SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) i18});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i19 = m_stBasicInfo.byAMPPwrOnoff - 1;
                if (i19 < 0) {
                    i19 = 1;
                }
                m_stBasicInfo.byAMPPwrOnoff = i19;
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i19});
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                int i20 = m_stBasicInfo.byLoopbacksoundVal - 1;
                if (i20 < 0) {
                    i20 = 1;
                }
                m_stBasicInfo.byLoopbacksoundVal = i20;
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i20});
                break;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                int i21 = m_stBasicInfo.byOriginalAMPNode - 1;
                if (i21 < 0) {
                    i21 = 0;
                }
                m_stBasicInfo.byOriginalAMPNode = i21;
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i21});
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String string;
        String string2;
        String string3;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getContext() == null || getActivity() == null) {
            return;
        }
        int i = m_stBasicInfo.iFADVol - 10;
        if (i == 0) {
            str = i + "";
        } else if (i > 0) {
            str = "R" + i;
        } else {
            str = "F" + i;
        }
        WgtSetText(R.id.ZhongkongSet0, str);
        int i2 = m_stBasicInfo.iBALVol - 10;
        if (i2 == 0) {
            str2 = i2 + "";
        } else if (i2 > 0) {
            str2 = "R" + i2;
        } else {
            str2 = "L" + i2;
        }
        WgtSetText(R.id.ZhongkongSet1, str2);
        WgtSetText(R.id.ZhongkongSet2, m_stBasicInfo.byASLVal == 0 ? "OFF" : m_stBasicInfo.byASLVal + "");
        WgtSetText(R.id.ZhongkongSet3, (m_stBasicInfo.iBassVol - 10) + "");
        WgtSetText(R.id.ZhongkongSet4, (m_stBasicInfo.iTrebleVol - 10) + "");
        WgtSetText(R.id.ZhongkongSet5, (m_stBasicInfo.iMiddleVol - 10) + "");
        WgtSetText(R.id.ZhongkongSet6, m_stBasicInfo.iMainVol + "");
        if (m_stBasicInfo.byAMPPwrOnoff == 0) {
            string = getString(R.string.lb_power_off);
        } else {
            string = getString(R.string.lb_power_on);
        }
        WgtSetText(R.id.ZhongkongSet7, string);
        if (m_stBasicInfo.byLoopbacksoundVal == 0) {
            string2 = getString(R.string.lb_off);
        } else {
            string2 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet8, string2);
        if (m_stBasicInfo.byOriginalAMPNode == 0) {
            string3 = getString(R.string.lb_no_have);
        } else {
            string3 = getString(R.string.lb_have);
        }
        WgtSetText(R.id.ZhongkongSet9, string3);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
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
}
