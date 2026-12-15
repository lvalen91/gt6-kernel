package com.szchoiceway.canbus.Maserati;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.CarType.FragmentBase;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentHomePage extends FragmentBase implements SeekBar.OnSeekBarChangeListener {
    private static final String TAG = "FragmentHomePage";
    public static int data1 = 0;
    public static int data4 = 1;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static SeekBar sensitivity;
    public static SeekBar speed;
    public TextView mEdition = null;
    int iData1 = m_stBasicInfo.iSoundSensorSensitivity;
    int iData2 = m_stBasicInfo.iMode2Color;
    int iData3_1 = m_stBasicInfo.iBreatheMode;
    int iData3_2 = m_stBasicInfo.iBurstMode;
    int iData3_3 = m_stBasicInfo.iCometTailMode;
    int iData4 = m_stBasicInfo.iSpeed;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.FragmentHomePage.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentHomePage.this.GetstBasicInfo();
            FragmentHomePage.this.OnRefreshCarSetInofo();
        }
    };

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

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
        sendEditionData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_homepage_zm, (ViewGroup) null);
        sensitivity = (SeekBar) viewInflate.findViewById(R.id.sensitivity);
        speed = (SeekBar) viewInflate.findViewById(R.id.speed);
        this.mEdition = (TextView) viewInflate.findViewById(R.id.edition);
        sensitivity.setOnSeekBarChangeListener(this);
        speed.setOnSeekBarChangeListener(this);
        return viewInflate;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser) {
            int id = seekBar.getId();
            if (id == R.id.sensitivity) {
                m_stBasicInfo.iSoundSensorSensitivity = progress;
            } else if (id == R.id.speed) {
                m_stBasicInfo.iSpeed = progress;
            }
            sendColorModeData();
        }
        Log.i(TAG, "onProgressChanged: iSpeed == " + m_stBasicInfo.iSpeed);
    }

    public void sendColorModeData() {
        int i = m_stBasicInfo.iSoundSensorSensitivity;
        this.iData1 = i;
        this.iData1 = (i << 4) & 255;
        this.iData2 = m_stBasicInfo.iMode2Color;
        this.iData3_1 = m_stBasicInfo.iBreatheMode;
        this.iData3_2 = m_stBasicInfo.iBurstMode;
        this.iData3_3 = m_stBasicInfo.iCometTailMode;
        int i2 = m_stBasicInfo.iSpeed;
        this.iData4 = i2;
        int i3 = this.iData2;
        if (i3 == 2) {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i3, (byte) this.iData3_1, (byte) i2});
        } else if (i3 == 3) {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i3, (byte) this.iData3_2, (byte) i2});
        } else {
            SendCmdLstToCanbus(new byte[]{-115, 5, 2, (byte) this.iData1, (byte) i3, (byte) this.iData3_3, (byte) i2});
        }
    }

    public void sendEditionData() {
        SendCmdLstToCanbus(new byte[]{-112, 2, 124, -113});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void OnRefreshCarSetInofo() {
        onRefreshBtnStatus();
    }

    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCCorvetteCan.GetstBasicInfo1();
        } else {
            m_stBasicInfo = LZMaseratiCan.GetstBasicInfo();
        }
    }

    public void onRefreshBtnStatus() {
        sensitivity.setProgress(m_stBasicInfo.iSoundSensorSensitivity);
        speed.setProgress(m_stBasicInfo.iSpeed);
        this.mEdition.setText(m_stBasicInfo.iEdition);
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
