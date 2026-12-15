package com.szchoiceway.canbus.FocusCanbus;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordXPSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentFordXPSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static final int[] StrOpenCloseList = {R.string.lb_off, R.string.lb_on};
    private View mView = null;
    private boolean mInitVar = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordXPSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentFordXPSet.this.GetstBasicInfoInfo();
            FragmentFordXPSet.this.OnRefreshCarSetInofo();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordXPSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFordXPSet.TAG, "Thread run");
                    byte[] bArr = {-112, 2, 36, 0};
                    FragmentFordXPSet.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 37;
                    FragmentFordXPSet.this.SendCmdLstToCanbus(bArr);
                    FragmentFordXPSet.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_xp_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnPrevDistanceUnits, R.id.btnNextDistanceUnits, R.id.btnPrevRadarAssistState, R.id.btnNextRadarAssistState};
        for (int i = 0; i < 4; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnNextDistanceUnits /* -1609954678 */:
                byte[] bArr = {-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 14};
                if (m_stBasicInfo.byMileageUnit == 1) {
                    bArr[3] = 14;
                } else {
                    bArr[3] = 15;
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnNextRadarAssistState /* -1609954662 */:
            case R.id.btnPrevRadarAssistState /* -1609954571 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 21});
                break;
            case R.id.btnPrevDistanceUnits /* -1609954587 */:
                byte[] bArr2 = {-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 14};
                if (m_stBasicInfo.byMileageUnit == 1) {
                    bArr2[3] = 14;
                } else {
                    bArr2[3] = 15;
                }
                SendCmdLstToCanbus(bArr2);
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = FordXPCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        WgtSetText(R.id.TvDistanceUnits, m_stBasicInfo.byMileageUnit == 1 ? "MILE" : "KM");
        WgtSetText(R.id.TvRadarAssistState, getString(m_stBasicInfo.bRadarAssistDisabledState ? R.string.lb_on : R.string.lb_off));
        boolean z = m_stBasicInfo.bLightInfoOn;
        int[] iArr = StrOpenCloseList;
        WgtSetText(R.id.tvStatusItemName0, getString(iArr[z ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName1, getString(iArr[m_stBasicInfo.bPassengerairbagOn ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName2, getString(iArr[m_stBasicInfo.bCarKeyOn ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName3, getString(m_stBasicInfo.bKeyVolOFF ? R.string.lbl_volume_half : R.string.lbl_volume_no_limit));
        WgtSetText(R.id.tvStatusItemName4, getString(m_stBasicInfo.bKeyMuteOn ? R.string.lbl_mute : R.string.lbl_unmute));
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
        this.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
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
