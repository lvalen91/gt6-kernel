package com.szchoiceway.canbus.Maserati;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.szchoiceway.CarType.FragmentBase;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentColor extends FragmentBase implements View.OnClickListener {
    public static final String TAG = "FragmentColor";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView;
    private RelativeLayout huximoshi = null;
    private RelativeLayout baoshanmoshi = null;
    private RelativeLayout huixingtuoweimoshi = null;
    private SysProviderOpt sysProviderOpt = null;
    int iData1 = m_stBasicInfo.iSoundSensorSensitivity;
    int iData2 = m_stBasicInfo.iMode2Color;
    int iData3_1 = m_stBasicInfo.iBreatheMode;
    int iData3_2 = m_stBasicInfo.iBurstMode;
    int iData3_3 = m_stBasicInfo.iCometTailMode;
    int iData4 = m_stBasicInfo.iSpeed;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.FragmentColor.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentColor.this.GetstBasicInfo();
            FragmentColor.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.CarType.FragmentBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // com.szchoiceway.CarType.FragmentBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        SendCmdLstToCanbus(new byte[]{-112, 2, 124, 2});
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.sysProviderOpt = new SysProviderOpt(getContext());
        View viewInflate = inflater.inflate(R.layout.fragment_color_zm, (ViewGroup) null);
        this.huximoshi = (RelativeLayout) viewInflate.findViewById(R.id.huximoshi);
        this.baoshanmoshi = (RelativeLayout) viewInflate.findViewById(R.id.baoshanmoshi);
        this.huixingtuoweimoshi = (RelativeLayout) viewInflate.findViewById(R.id.huixingtuoweimoshi);
        int[] iArr = {R.id.oneColor, R.id.automatic, R.id.breath, R.id.burstFlashing, R.id.happy, R.id.leisurely, R.id.sport, R.id.moxuan, R.id.huancai, R.id.mocai, R.id.quancaipiaodong, R.id.quancaigundong, R.id.huixingtuowei, R.id.qicaitiaobian, R.id.chunnuanhuakai, R.id.xiarihailan, R.id.qiutiantonghua, R.id.kaimugundong, R.id.dongjiliange, R.id.yinyuelvdong, R.id.pinpulvdong, R.id.caihonglvdong, R.id.caisejianbian, R.id.hongsejianbian, R.id.huangsejianbian, R.id.lvsejianbian, R.id.qingsejianbian, R.id.lansejianbian, R.id.zisejianbian, R.id.caisebaoshan, R.id.hongsebaoshan, R.id.huangsebaoshan, R.id.lvsebaoshan, R.id.qingsebaoshan, R.id.lansebaoshan, R.id.zisebaoshan, R.id.baisebaoshan, R.id.wuxiao, R.id.red, R.id.yellow, R.id.green, R.id.lightBlue, R.id.blue, R.id.pink, R.id.white};
        for (int i = 0; i < 45; i++) {
            viewInflate.findViewById(iArr[i]).setOnClickListener(this);
        }
        this.mView = viewInflate;
        return viewInflate;
    }

    private void noSee() {
        this.huximoshi.setVisibility(8);
        this.baoshanmoshi.setVisibility(8);
        this.huixingtuoweimoshi.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.automatic /* -1609955114 */:
                m_stBasicInfo.iMode2Color = 1;
                break;
            case R.id.baisebaoshan /* -1609955099 */:
                m_stBasicInfo.iBurstMode = 7;
                break;
            case R.id.blue /* -1609955084 */:
                m_stBasicInfo.iCometTailMode = 5;
                break;
            case R.id.breath /* -1609955074 */:
                m_stBasicInfo.iMode2Color = 2;
                break;
            case R.id.burstFlashing /* -1609954319 */:
                m_stBasicInfo.iMode2Color = 3;
                break;
            case R.id.caihonglvdong /* -1609954317 */:
                m_stBasicInfo.iMode2Color = 21;
                break;
            case R.id.caisebaoshan /* -1609954316 */:
                m_stBasicInfo.iBurstMode = 0;
                break;
            case R.id.caisejianbian /* -1609954315 */:
                m_stBasicInfo.iBreatheMode = 0;
                break;
            case R.id.chunnuanhuakai /* -1609954126 */:
                m_stBasicInfo.iMode2Color = 15;
                break;
            case R.id.dongjiliange /* -1609954058 */:
                m_stBasicInfo.iMode2Color = 18;
                break;
            case R.id.green /* -1609953992 */:
                m_stBasicInfo.iCometTailMode = 3;
                break;
            case R.id.happy /* -1609953946 */:
                m_stBasicInfo.iMode2Color = 4;
                break;
            case R.id.hongsebaoshan /* -1609953940 */:
                m_stBasicInfo.iBurstMode = 1;
                break;
            case R.id.hongsejianbian /* -1609953939 */:
                m_stBasicInfo.iBreatheMode = 1;
                break;
            case R.id.huancai /* -1609953936 */:
                m_stBasicInfo.iMode2Color = 8;
                break;
            case R.id.huangsebaoshan /* -1609953935 */:
                m_stBasicInfo.iBurstMode = 2;
                break;
            case R.id.huangsejianbian /* -1609953934 */:
                m_stBasicInfo.iBreatheMode = 2;
                break;
            case R.id.huixingtuowei /* -1609953932 */:
                m_stBasicInfo.iMode2Color = 13;
                break;
            case R.id.kaimugundong /* -1609953619 */:
                m_stBasicInfo.iMode2Color = 11;
                break;
            case R.id.lansebaoshan /* -1609953614 */:
                m_stBasicInfo.iBurstMode = 5;
                break;
            case R.id.lansejianbian /* -1609953613 */:
                m_stBasicInfo.iBreatheMode = 5;
                break;
            case R.id.leisurely /* -1609953503 */:
                m_stBasicInfo.iMode2Color = 5;
                break;
            case R.id.lightBlue /* -1609953470 */:
                m_stBasicInfo.iCometTailMode = 4;
                break;
            case R.id.lvsebaoshan /* -1609953407 */:
                m_stBasicInfo.iBurstMode = 3;
                break;
            case R.id.lvsejianbian /* -1609953406 */:
                m_stBasicInfo.iBreatheMode = 3;
                break;
            case R.id.mocai /* -1609953355 */:
                m_stBasicInfo.iMode2Color = 9;
                break;
            case R.id.moxuan /* -1609953346 */:
                m_stBasicInfo.iMode2Color = 7;
                break;
            case R.id.oneColor /* -1609953301 */:
                m_stBasicInfo.iMode2Color = 0;
                break;
            case R.id.pink /* -1609953283 */:
                m_stBasicInfo.iCometTailMode = 6;
                break;
            case R.id.pinpulvdong /* -1609953282 */:
                m_stBasicInfo.iMode2Color = 20;
                break;
            case R.id.qicaitiaobian /* -1609953268 */:
                m_stBasicInfo.iMode2Color = 14;
                break;
            case R.id.qingsebaoshan /* -1609953267 */:
                m_stBasicInfo.iBurstMode = 4;
                break;
            case R.id.qingsejianbian /* -1609953266 */:
                m_stBasicInfo.iBreatheMode = 4;
                break;
            case R.id.qiutiantonghua /* -1609953265 */:
                m_stBasicInfo.iMode2Color = 17;
                break;
            case R.id.quancaigundong /* -1609953264 */:
                m_stBasicInfo.iMode2Color = 12;
                break;
            case R.id.quancaipiaodong /* -1609953263 */:
                m_stBasicInfo.iMode2Color = 10;
                break;
            case R.id.red /* -1609953015 */:
                m_stBasicInfo.iCometTailMode = 1;
                break;
            case R.id.sport /* -1609952825 */:
                m_stBasicInfo.iMode2Color = 6;
                break;
            case R.id.white /* -1609952068 */:
                m_stBasicInfo.iCometTailMode = 7;
                break;
            case R.id.wuxiao /* -1609952062 */:
                m_stBasicInfo.iCometTailMode = 0;
                break;
            case R.id.xiarihailan /* -1609952059 */:
                m_stBasicInfo.iMode2Color = 16;
                break;
            case R.id.yellow /* -1609952057 */:
                m_stBasicInfo.iCometTailMode = 2;
                break;
            case R.id.yinyuelvdong /* -1609952056 */:
                m_stBasicInfo.iMode2Color = 19;
                break;
            case R.id.zisebaoshan /* -1609952043 */:
                m_stBasicInfo.iBurstMode = 6;
                break;
            case R.id.zisejianbian /* -1609952042 */:
                m_stBasicInfo.iBreatheMode = 6;
                break;
        }
        sendColorModeData();
        Log.i(TAG, "onClick: iData2 == " + this.iData2);
    }

    public void sendColorModeData() {
        this.iData1 = m_stBasicInfo.iSoundSensorSensitivity;
        this.iData2 = m_stBasicInfo.iMode2Color;
        this.iData3_1 = m_stBasicInfo.iBreatheMode;
        this.iData3_2 = m_stBasicInfo.iBurstMode;
        this.iData3_3 = m_stBasicInfo.iCometTailMode;
        int i = m_stBasicInfo.iSpeed;
        this.iData4 = i;
        int i2 = this.iData2;
        if (i2 == 2) {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i2, (byte) this.iData3_1, (byte) i});
        } else if (i2 == 3) {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i2, (byte) this.iData3_2, (byte) i});
        } else {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i2, (byte) this.iData3_3, (byte) i});
        }
    }

    public void onRefreshBtnStatus() {
        int[] iArr = {R.id.oneColor, R.id.automatic, R.id.breath, R.id.burstFlashing, R.id.happy, R.id.leisurely, R.id.sport, R.id.moxuan, R.id.huancai, R.id.mocai, R.id.quancaipiaodong, R.id.kaimugundong, R.id.quancaigundong, R.id.huixingtuowei, R.id.qicaitiaobian, R.id.chunnuanhuakai, R.id.xiarihailan, R.id.qiutiantonghua, R.id.dongjiliange, R.id.yinyuelvdong, R.id.pinpulvdong, R.id.caihonglvdong};
        int i = 0;
        while (true) {
            if (i > 21) {
                break;
            }
            View view = this.mView;
            if (view != null) {
                View viewFindViewById = view.findViewById(iArr[i]);
                Log.i(TAG, "onRefreshBtnStatus: m_stBasicInfo.iMode2Color = " + m_stBasicInfo.iMode2Color);
                viewFindViewById.setSelected(i == m_stBasicInfo.iMode2Color);
            }
            i++;
        }
        int[] iArr2 = {R.id.caisejianbian, R.id.hongsejianbian, R.id.huangsejianbian, R.id.lvsejianbian, R.id.qingsejianbian, R.id.lansejianbian, R.id.zisejianbian};
        int i2 = 0;
        while (i2 <= 6) {
            View view2 = this.mView;
            if (view2 != null) {
                view2.findViewById(iArr2[i2]).setSelected(i2 == m_stBasicInfo.iBreatheMode);
            }
            i2++;
        }
        int[] iArr3 = {R.id.caisebaoshan, R.id.hongsebaoshan, R.id.huangsebaoshan, R.id.lvsebaoshan, R.id.qingsebaoshan, R.id.lansebaoshan, R.id.zisebaoshan, R.id.baisebaoshan};
        int i3 = 0;
        while (i3 <= 7) {
            View view3 = this.mView;
            if (view3 != null) {
                view3.findViewById(iArr3[i3]).setSelected(i3 == m_stBasicInfo.iBurstMode);
            }
            i3++;
        }
        int[] iArr4 = {R.id.wuxiao, R.id.red, R.id.yellow, R.id.green, R.id.lightBlue, R.id.blue, R.id.pink, R.id.white};
        int i4 = 0;
        while (i4 <= 7) {
            View view4 = this.mView;
            if (view4 != null) {
                view4.findViewById(iArr4[i4]).setSelected(i4 == m_stBasicInfo.iCometTailMode);
            }
            i4++;
        }
        if (m_stBasicInfo.iMode2Color == 2) {
            this.huximoshi.setVisibility(0);
            this.baoshanmoshi.setVisibility(8);
            this.huixingtuoweimoshi.setVisibility(8);
        } else if (m_stBasicInfo.iMode2Color == 3) {
            this.huximoshi.setVisibility(8);
            this.baoshanmoshi.setVisibility(0);
            this.huixingtuoweimoshi.setVisibility(8);
        } else {
            if (m_stBasicInfo.iMode2Color == 13) {
                this.huximoshi.setVisibility(8);
                this.baoshanmoshi.setVisibility(8);
                this.huixingtuoweimoshi.setVisibility(0);
                return;
            }
            noSee();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCCorvetteCan.GetstBasicInfo1();
        } else {
            m_stBasicInfo = LZMaseratiCan.GetstBasicInfo();
        }
    }

    public void OnRefreshCarSetInofo() {
        onRefreshBtnStatus();
    }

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
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
