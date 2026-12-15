package com.szchoiceway.canbus.Chevrolet;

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
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLZCamaroOnStar extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLZCamaroOnStar";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.FragmentLZCamaroOnStar.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                FragmentLZCamaroOnStar.this.GetCarSetInfo();
                FragmentLZCamaroOnStar.this.OnRefreshCarSetInofo();
            } else {
                if (i != 4097) {
                    return;
                }
                Log.i(FragmentLZCamaroOnStar.TAG, "EventUtils.EVENT_MODE_CHANGE");
                if (FragmentLZCamaroOnStar.this.getActivity() != null) {
                    FragmentLZCamaroOnStar.this.getActivity().finish();
                }
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Chevrolet.FragmentLZCamaroOnStar.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentLZCamaroOnStar.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentLZCamaroOnStar.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentLZCamaroOnStar.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentLZCamaroOnStar.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentLZCamaroOnStar.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        stopConntectService();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chevrolet.FragmentLZCamaroOnStar.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLZCamaroOnStar.TAG, "Thread run");
                    FragmentLZCamaroOnStar.this.startConnectService();
                }
            }).start();
            this.mInitVar = false;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_camaro_onestar_infor, (ViewGroup) null);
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
        int[] iArr = {R.id.ImgQuitOneStar, R.id.ImgOpenOneStar, R.id.ImgPickUp, R.id.ImgHungUp};
        for (int i = 0; i < 4; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgHungUp /* -1609956183 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 0, 3});
                break;
            case R.id.ImgOpenOneStar /* -1609956167 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 0, 1});
                break;
            case R.id.ImgPickUp /* -1609956166 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 0, 2});
                break;
            case R.id.ImgQuitOneStar /* -1609956162 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 0, 0});
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
        } catch (Exception e) {
            Log.e(TAG, "startConnectService error " + e.toString());
        }
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "stopConntectService error " + e.toString());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int i = this.m_stBasicInfo.byOneStarStatus;
        if (i == 0) {
            string = getString(R.string.lb_one_star_sys_off);
        } else if (i == 1) {
            string = getString(R.string.lb_one_star_sys_on);
        } else if (i == 2) {
            string = getString(R.string.lbl_tele_incoming);
        } else if (i == 3) {
            string = getString(R.string.lbl_dialing);
        } else {
            string = i != 4 ? "OFF" : getString(R.string.lbl_tele_on);
        }
        WgtSetText(R.id.ImgOneStarStatusInfo, string);
    }

    public void GetCarSetInfo() {
        this.m_stBasicInfo = CamaroLZCan.GetstBasicInfo();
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
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
