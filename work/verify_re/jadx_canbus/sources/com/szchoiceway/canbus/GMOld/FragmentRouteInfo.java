package com.szchoiceway.canbus.GMOld;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
public class FragmentRouteInfo extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentRouteInfo";
    public static stNaviCurSectionInfo m_stNaviCurSectionInfo = new stNaviCurSectionInfo();
    public static stNaviTravalIndirectionInfo m_stNaviTravalIndirectionInfo = new stNaviTravalIndirectionInfo();
    public static stOneStarTelPhoneInfo m_stOneStarTelPhoneInfo = new stOneStarTelPhoneInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private final int[] ids = {R.drawable.gm0, R.drawable.gm1, R.drawable.gm2, R.drawable.gm3, R.drawable.gm4, R.drawable.gm5, R.drawable.gm6, R.drawable.gm7, R.drawable.gm8, R.drawable.gm9, R.drawable.gm10, R.drawable.gm11, R.drawable.gm12, R.drawable.gm13, R.drawable.gm14, R.drawable.gm15, R.drawable.gm16, R.drawable.gm17, R.drawable.gm18, R.drawable.gm19, R.drawable.gm20, R.drawable.gm21, R.drawable.gm22, R.drawable.gm23, R.drawable.gm24, R.drawable.gm25, R.drawable.gm26, R.drawable.gm27, R.drawable.gm28, R.drawable.gm29, R.drawable.gm30, R.drawable.gm31, R.drawable.gm32};
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentRouteInfo.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentRouteInfo.this.GetstBasicInfo();
            FragmentRouteInfo.this.OnRefreshCarSetInofo();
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.FragmentRouteInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentRouteInfo.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        Log.i(str, "onCreateView: mLogoType = " + this.mLogoType);
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_gm_route_info_main, (ViewGroup) null);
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
        int[] iArr = {R.id.ImgRepeatMessage, R.id.ImgLinePreview, R.id.ImgPrevNaviMessage, R.id.ImgNextNaviMessage, R.id.ImgDestInfo, R.id.ImgRouteUpdate, R.id.ImgCancelNavi};
        for (int i = 0; i < 7; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgCancelNavi /* -1609956209 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 6, 0});
                break;
            case R.id.ImgDestInfo /* -1609956196 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 4, 0});
                break;
            case R.id.ImgLinePreview /* -1609956176 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 1, 0});
                break;
            case R.id.ImgNextNaviMessage /* -1609956173 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 3, 0});
                break;
            case R.id.ImgPrevNaviMessage /* -1609956163 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 2, 0});
                break;
            case R.id.ImgRepeatMessage /* -1609956161 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 0, 0});
                break;
            case R.id.ImgRouteUpdate /* -1609956159 */:
                SendCmdLstToCanbus(new byte[]{-119, 2, 5, 0});
                break;
        }
        OnRefreshCarSetInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void SetPicID(int iResID, int iPicID) {
        ImageView imageView;
        if (this.mView == null || getActivity() == null || (imageView = (ImageView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        imageView.setBackgroundResource(iPicID);
    }

    public void OnRefreshCarSetInofo() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stNaviTravalIndirectionInfo.byDirectPicID >= 0 && m_stNaviTravalIndirectionInfo.byDirectPicID <= 32) {
            SetPicID(R.id.ImgRouteDirectPic, this.ids[m_stNaviTravalIndirectionInfo.byDirectPicID]);
        }
        WgtSetText(R.id.ImgDstInfo, m_stNaviCurSectionInfo.wcSectionInfo);
        WgtSetText(R.id.ImgNormalInfo, m_stNaviCurSectionInfo.wcNormalSectionInfo);
        String str = String.format("%.3f", Float.valueOf(m_stNaviTravalIndirectionInfo.dwCurRemainMile * 0.001f)) + " KM";
        if (m_stNaviTravalIndirectionInfo.dwCurRemainMile == 16777215) {
            str = "--";
        }
        WgtSetText(R.id.ImgFromNextSection, str);
        String str2 = m_stNaviTravalIndirectionInfo.dwTotalMile != 16777215 ? String.format("%.3f", Float.valueOf(m_stNaviTravalIndirectionInfo.dwTotalMile * 0.001f)) + " KM" : "--";
        WgtSetText(R.id.ImgTotalTravel, str2);
        int i = m_stOneStarTelPhoneInfo.byOneStarStatus;
        if (i == 0) {
            str2 = "OneStar 系统关闭";
        } else if (i == 1) {
            str2 = "OneStar 系统开启";
        } else if (i == 2) {
            str2 = "有电话输入";
        } else if (i == 3) {
            str2 = "正在拨号";
        } else if (i == 4) {
            str2 = "电话已接通";
        }
        WgtSetText(R.id.ImgOneStarStatusInfo, str2);
        WgtSetText(R.id.ImgOneStarTelInfo, m_stOneStarTelPhoneInfo.wcOneStarTelPhoneInfo);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stNaviCurSectionInfo = GMCanService.GetstNaviCurSectionInfo();
        m_stNaviTravalIndirectionInfo = GMCanService.GetstNaviTravalIndirectionInfo();
        m_stOneStarTelPhoneInfo = GMCanService.GetstOneStarTelPhoneInfo();
    }

    public void WgtSetViewShow(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                if ((this.mCarYear == 3 || this.mCarYear == 4 || this.mCarYear == 5) && (this.mLogoType == 7 || this.mLogoType == 8)) {
                    bArr = new byte[length + 1];
                    bArr[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
                } else {
                    bArr = new byte[length + 2];
                    bArr[0] = 13;
                    bArr[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
                }
                this.mApp.getEvtService().sendCanbusData(bArr);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
