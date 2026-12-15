package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentRZCRX5Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentRZCRX5Set";
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    private View mView = null;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentRZCRX5Set.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentRZCRX5Set.this.GetstBasicInfo();
            FragmentRZCRX5Set.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 66);
        sendQToCan((byte) 65);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_rwrx5_console_rzc, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.btnResetTpms, R.id.btnResetCarSet};
        for (int i = 0; i < 12; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 1, 1});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 2, 1});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 1, 3, 1});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 1, 4, 1});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i = m_stBasicInfo.iTurnToFeel + 1;
                if (i > 2) {
                    i = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 3, (byte) i});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 1, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 2, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 1, 3, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 1, 4, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i2 = m_stBasicInfo.iTurnToFeel - 1;
                if (i2 < 0) {
                    i2 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 3, (byte) i2});
                break;
            case R.id.btnResetCarSet /* -1609954497 */:
                TextView textView = (TextView) this.mView.findViewById(R.id.tvResetCarSet);
                if (textView != null) {
                    textView.setTextColor(-7829368);
                }
                SendCmdLstToCanbus(new byte[]{-58, 3, 3, 1, 0});
                break;
            case R.id.btnResetTpms /* -1609954493 */:
                TextView textView2 = (TextView) this.mView.findViewById(R.id.tvResetTpms);
                if (textView2 != null) {
                    textView2.setTextColor(-7829368);
                }
                SendCmdLstToCanbus(new byte[]{-58, 3, 4, 1, 1});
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
        m_stBasicInfo = RZCRongWeiRX5Can.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        getString(R.string.lb_off);
        if (m_stBasicInfo.bFollowGohome) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        if (m_stBasicInfo.bSearchCarIndi) {
            string2 = getString(R.string.lbl_light_speaker);
        } else {
            string2 = getString(R.string.lbl_only_light);
        }
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (m_stBasicInfo.bRemoteUnlockMode) {
            string3 = getString(R.string.lbl_only_drivers_door);
        } else {
            string3 = getString(R.string.lbl_all_the_doors);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (m_stBasicInfo.bSmartUnlockNear) {
            string4 = getString(R.string.lbl_only_drivers_door);
        } else {
            string4 = getString(R.string.lbl_all_the_doors);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        int i = m_stBasicInfo.iTurnToFeel;
        if (i == 1) {
            string5 = getString(R.string.lbl_comfortable);
        } else if (i == 2) {
            string5 = getString(R.string.lb_sport);
        } else {
            string5 = getString(R.string.lb_sound_normal);
        }
        WgtSetText(R.id.ZhongkongSet4, string5);
        TextView textView = (TextView) this.mView.findViewById(R.id.tvResetTpms);
        if (textView != null) {
            if (m_stBasicInfo.bResetTPMS) {
                textView.setTextColor(-7829368);
            } else {
                textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvResetCarSet);
        if (textView2 != null) {
            if (m_stBasicInfo.bResetSet) {
                textView2.setTextColor(-7829368);
            } else {
                textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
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

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 66};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
