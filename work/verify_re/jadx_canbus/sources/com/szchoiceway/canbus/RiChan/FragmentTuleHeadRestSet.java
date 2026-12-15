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
public class FragmentTuleHeadRestSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTuleHeadRestSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleHeadRestSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTuleHeadRestSet.this.GetstBasicInfo();
            FragmentTuleHeadRestSet.this.OnRefreshCarSetInofo();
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
        byte[] bArr = {-112, 2, 114, 0};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        SendCmdLstToCanbus(bArr);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_headrestset, (ViewGroup) null, false);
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
        View viewFindViewById;
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26};
        for (int i = 0; i < 14; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        if ((this.mCustomerType == 4 || this.mCustomerType == 61) && (viewFindViewById = view.findViewById(R.id.headrestAdd)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x010e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0112  */
    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0124  */
    /* JADX WARN: Code duplicated, block: B:39:0x0128  */
    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{56, 2, 1, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{56, 1, 1});
                }
                break;
            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                if (this.mAirSupplierID == 5) {
                    SendCmdLstToCanbus(new byte[]{56, 2, 2, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{56, 1, 2});
                }
                break;
            case R.id.BtnNext_ZhongkongSet22 /* -1609956915 */:
                m_stBasicInfo.bLeftReardisplaySource++;
                if (m_stBasicInfo.bLeftReardisplaySource > 2) {
                    m_stBasicInfo.bLeftReardisplaySource = 2;
                }
                SendCmdLstToCanbus(new byte[]{56, 2, 3, (byte) m_stBasicInfo.bLeftReardisplaySource});
                break;
            case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                m_stBasicInfo.bRightReardisplaySource++;
                if (m_stBasicInfo.bRightReardisplaySource > 2) {
                    m_stBasicInfo.bRightReardisplaySource = 2;
                }
                SendCmdLstToCanbus(new byte[]{56, 2, 4, (byte) m_stBasicInfo.bRightReardisplaySource});
                break;
            case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                m_stBasicInfo.bRearAudioControl++;
                if (m_stBasicInfo.bRearAudioControl > 2) {
                    m_stBasicInfo.bRearAudioControl = 2;
                }
                SendCmdLstToCanbus(new byte[]{56, 2, 5, (byte) m_stBasicInfo.bRearAudioControl});
                break;
            case R.id.BtnNext_ZhongkongSet25 /* -1609956912 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 6, 1});
                break;
            case R.id.BtnNext_ZhongkongSet26 /* -1609956911 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 8, 0});
                break;
            default:
                switch (id) {
                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                        if (this.mAirSupplierID == 5) {
                            SendCmdLstToCanbus(new byte[]{56, 2, 1, 0});
                        } else {
                            SendCmdLstToCanbus(new byte[]{56, 1, 1});
                        }
                        break;
                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                        if (this.mAirSupplierID == 5) {
                            SendCmdLstToCanbus(new byte[]{56, 2, 2, 0});
                        } else {
                            SendCmdLstToCanbus(new byte[]{56, 1, 2});
                        }
                        break;
                    case R.id.BtnPrev_ZhongkongSet22 /* -1609956450 */:
                        m_stBasicInfo.bLeftReardisplaySource--;
                        if (m_stBasicInfo.bLeftReardisplaySource < 0) {
                            m_stBasicInfo.bLeftReardisplaySource = 0;
                        }
                        SendCmdLstToCanbus(new byte[]{56, 2, 3, (byte) m_stBasicInfo.bLeftReardisplaySource});
                        break;
                    case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                        m_stBasicInfo.bRightReardisplaySource--;
                        if (m_stBasicInfo.bRightReardisplaySource < 0) {
                            m_stBasicInfo.bRightReardisplaySource = 0;
                        }
                        SendCmdLstToCanbus(new byte[]{56, 2, 4, (byte) m_stBasicInfo.bRightReardisplaySource});
                        break;
                    case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                        m_stBasicInfo.bRearAudioControl--;
                        if (m_stBasicInfo.bRearAudioControl < 0) {
                            m_stBasicInfo.bRearAudioControl = 0;
                        }
                        SendCmdLstToCanbus(new byte[]{56, 2, 5, (byte) m_stBasicInfo.bRearAudioControl});
                        break;
                    case R.id.BtnPrev_ZhongkongSet25 /* -1609956447 */:
                        SendCmdLstToCanbus(new byte[]{56, 2, 6, 0});
                        break;
                    case R.id.BtnPrev_ZhongkongSet26 /* -1609956446 */:
                        SendCmdLstToCanbus(new byte[]{56, 2, 8, 0});
                        break;
                }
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
        m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        if (m_stBasicInfo.bLeftheadrestshow) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet20, string);
        if (m_stBasicInfo.bRightheadrestdisplay) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet21, string2);
        int i = m_stBasicInfo.bLeftReardisplaySource;
        String str = "HDMI";
        if (i == 0) {
            string2 = "DVD";
        } else if (i == 1) {
            string2 = "USB";
        } else if (i == 2) {
            string2 = "HDMI";
        }
        WgtSetText(R.id.ZhongkongSet22, string2);
        int i2 = m_stBasicInfo.bRightReardisplaySource;
        if (i2 == 0) {
            str = "DVD";
        } else if (i2 == 1) {
            str = "USB";
        } else if (i2 != 2) {
            str = string2;
        }
        WgtSetText(R.id.ZhongkongSet23, str);
        int i3 = m_stBasicInfo.bRearAudioControl;
        if (i3 == 0) {
            str = "Headphone Only";
        } else if (i3 == 1) {
            str = "Listen to Audio From Left Display";
        } else if (i3 == 2) {
            str = "Listen to Audio From Right Display";
        }
        WgtSetText(R.id.ZhongkongSet24, str);
        if (m_stBasicInfo.bRearMute) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet25, string3);
        Log.i(TAG, "OnRefreshCarSetInofo:bRemoteControlLock " + m_stBasicInfo.bRemoteControlLock);
        if (m_stBasicInfo.bRemoteControlLock) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet26, string4);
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
