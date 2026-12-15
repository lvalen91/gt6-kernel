package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.Chevrolet.stBasicInfo;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentDoorWindowLock extends FragmentCanBase implements View.OnTouchListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentDoorWindowLock.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentDoorWindowLock.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
    boolean send = false;
    boolean press = false;
    boolean bCentralLocking = false;
    boolean bWindowLock = false;
    boolean bTrunkOn = false;
    boolean bLongPressMicrosControlWindow = false;
    boolean bLongPressKeyControlWindow = false;
    boolean bRainyAutoClosWindow = false;
    boolean bLockAutoCloseWindow = false;
    boolean bAutoLockDurDriving = false;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sendQToCan((byte) 50);
        sendQToCan((byte) 49);
        sendQToCan((byte) 37);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_door_window_lock, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        int[] iArr = {R.id.tvCenterLock, R.id.tvWindowLock, R.id.tvTrunk, R.id.RdBtnLongPressMicros, R.id.RdBtnLongPressKey, R.id.RdBtnRainyAutoClosWindow, R.id.RdBtnLockAutoCloseWindow, R.id.RdBtnAutoLockDurDriving};
        for (int i = 0; i < 8; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.send = true;
            this.press = true;
            switch (v.getId()) {
                case R.id.RdBtnAutoLockDurDriving /* -1609955988 */:
                    this.data0 = (byte) 62;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLockAutoCloseWindow /* -1609955974 */:
                    this.data0 = (byte) 61;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLongPressKey /* -1609955971 */:
                    this.data0 = (byte) 59;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLongPressMicros /* -1609955970 */:
                    this.data0 = (byte) 58;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnRainyAutoClosWindow /* -1609955965 */:
                    this.data0 = (byte) 60;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvCenterLock /* -1609952623 */:
                    this.data0 = (byte) 56;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvTrunk /* -1609952250 */:
                    this.data0 = (byte) 53;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvWindowLock /* -1609952238 */:
                    this.data0 = (byte) 57;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
            }
            SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
            return true;
        }
        if (action == 1) {
            this.press = false;
            switch (v.getId()) {
                case R.id.RdBtnAutoLockDurDriving /* -1609955988 */:
                    this.send = true;
                    this.data0 = (byte) 62;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLockAutoCloseWindow /* -1609955974 */:
                    this.send = true;
                    this.data0 = (byte) 61;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLongPressKey /* -1609955971 */:
                    this.data0 = (byte) 59;
                    this.send = true;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnLongPressMicros /* -1609955970 */:
                    this.send = true;
                    this.data0 = (byte) 58;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.RdBtnRainyAutoClosWindow /* -1609955965 */:
                    this.send = true;
                    this.data0 = (byte) 60;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvCenterLock /* -1609952623 */:
                    this.send = true;
                    this.data0 = (byte) 56;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvTrunk /* -1609952250 */:
                    this.send = true;
                    this.data0 = (byte) 53;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvWindowLock /* -1609952238 */:
                    this.send = true;
                    this.data0 = (byte) 57;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
            }
            if (this.send) {
                SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
            }
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = XCCorvetteCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        boolean z;
        boolean z2;
        if (getActivity() == null) {
            return;
        }
        WgtVisibility(R.id.imgTrunk, 8);
        WgtVisibility(R.id.imgNormalLock, 0);
        WgtVisibility(R.id.imgCentralLock, 8);
        WgtVisibility(R.id.imgWindow, 8);
        WgtVisibility(R.id.rlyWindows, 8);
        WgtVisibility(R.id.imgRightUp, 8);
        WgtVisibility(R.id.imgRightDown, 8);
        WgtVisibility(R.id.imgLeftDown, 8);
        WgtVisibility(R.id.imgLeftUp, 8);
        WgtSetSelect(R.id.tvCenterLock, m_stBasicInfo.bCentralLocking);
        WgtSetSelect(R.id.tvWindowLock, m_stBasicInfo.bWindowLock);
        boolean z3 = true;
        if (m_stBasicInfo.bTrunkOn) {
            WgtVisibility(R.id.imgTrunk, 0);
            WgtVisibility(R.id.imgCentralLock, 8);
            WgtVisibility(R.id.imgWindow, 8);
            WgtVisibility(R.id.rlyWindows, 8);
            WgtVisibility(R.id.imgNormalLock, 8);
            z = true;
        } else {
            WgtVisibility(R.id.imgTrunk, 8);
            z = false;
        }
        WgtSetSelect(R.id.tvTrunk, z);
        if (m_stBasicInfo.bLongPressMicrosControlWindow) {
            WgtVisibility(R.id.imgRightDown, 0);
            WgtVisibility(R.id.imgLeftUp, 0);
            z2 = true;
        } else {
            z2 = false;
        }
        WgtSetCheck(R.id.RdBtnLongPressMicros, z2);
        WgtSetCheck(R.id.RdBtnLongPressKey, m_stBasicInfo.bLongPressKeyControlWindow);
        if (m_stBasicInfo.bRainyAutoClosWindow) {
            WgtVisibility(R.id.imgRightUp, 0);
            WgtVisibility(R.id.imgLeftUp, 0);
        } else {
            z3 = false;
        }
        WgtSetCheck(R.id.RdBtnRainyAutoClosWindow, z3);
        WgtSetCheck(R.id.RdBtnLockAutoCloseWindow, m_stBasicInfo.bLockAutoCloseWindow);
        WgtSetCheck(R.id.RdBtnAutoLockDurDriving, m_stBasicInfo.bAutoLockDurDriving);
        if (this.bCentralLocking != m_stBasicInfo.bCentralLocking) {
            WgtVisibility(R.id.imgCentralLock, 0);
            WgtVisibility(R.id.imgWindow, 8);
            WgtVisibility(R.id.imgNormalLock, 8);
            WgtVisibility(R.id.rlyWindows, 8);
        }
        if (this.bWindowLock != m_stBasicInfo.bWindowLock) {
            WgtVisibility(R.id.imgCentralLock, 8);
            WgtVisibility(R.id.imgWindow, 0);
            WgtVisibility(R.id.imgNormalLock, 8);
            WgtVisibility(R.id.rlyWindows, 8);
        }
        if (this.bLongPressMicrosControlWindow != m_stBasicInfo.bLongPressMicrosControlWindow || this.bLongPressKeyControlWindow != m_stBasicInfo.bLongPressKeyControlWindow || this.bRainyAutoClosWindow != m_stBasicInfo.bRainyAutoClosWindow || this.bLockAutoCloseWindow != m_stBasicInfo.bLockAutoCloseWindow || this.bAutoLockDurDriving != m_stBasicInfo.bAutoLockDurDriving) {
            WgtVisibility(R.id.imgTrunk, 8);
            WgtVisibility(R.id.imgCentralLock, 8);
            WgtVisibility(R.id.imgWindow, 8);
            WgtVisibility(R.id.imgNormalLock, 8);
            WgtVisibility(R.id.rlyWindows, 0);
        }
        this.bCentralLocking = m_stBasicInfo.bCentralLocking;
        this.bWindowLock = m_stBasicInfo.bWindowLock;
        this.bTrunkOn = m_stBasicInfo.bTrunkOn;
        this.bLongPressMicrosControlWindow = m_stBasicInfo.bLongPressMicrosControlWindow;
        this.bLongPressKeyControlWindow = m_stBasicInfo.bLongPressKeyControlWindow;
        this.bRainyAutoClosWindow = m_stBasicInfo.bRainyAutoClosWindow;
        this.bLockAutoCloseWindow = m_stBasicInfo.bLockAutoCloseWindow;
        this.bAutoLockDurDriving = m_stBasicInfo.bAutoLockDurDriving;
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 50};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void WgtSetSelect(int iResID, boolean TextStr) {
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setSelected(TextStr);
    }

    public void WgtSetPress(int iResID, boolean TextStr) {
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setPressed(TextStr);
    }

    public void WgtSetCheck(int iResID, boolean TextStr) {
        RadioButton radioButton;
        if (getActivity() == null || (radioButton = (RadioButton) getView().findViewById(iResID)) == null) {
            return;
        }
        radioButton.setChecked(TextStr);
    }

    public void WgtVisibility(int iResID, int Visibility) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(Visibility);
    }
}
