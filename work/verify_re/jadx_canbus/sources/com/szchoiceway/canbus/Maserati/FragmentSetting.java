package com.szchoiceway.canbus.Maserati;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.SeekBar;
import com.szchoiceway.CarType.FragmentBase;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSetting extends FragmentBase implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static SeekBar brightness;
    public static SeekBar color;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView;
    private RadioButton atmosphereOff = null;
    private RadioButton atmosphereOn = null;
    int iData1 = m_stBasicInfo.iBrightness;
    int iData2 = m_stBasicInfo.iColorLevel;
    int iData3 = m_stBasicInfo.iLightPower;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.FragmentSetting.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSetting.this.GetstBasicInfo();
            FragmentSetting.this.onRefreshBtnStatus();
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
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // com.szchoiceway.CarType.FragmentBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        SendCmdLstToCanbus(new byte[]{-112, 2, 124, 2});
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_setting_zm, (ViewGroup) null);
        this.atmosphereOff = (RadioButton) viewInflate.findViewById(R.id.atmosphere_off);
        this.atmosphereOn = (RadioButton) viewInflate.findViewById(R.id.atmosphere_on);
        color = (SeekBar) viewInflate.findViewById(R.id.color);
        brightness = (SeekBar) viewInflate.findViewById(R.id.brightness);
        color.setOnSeekBarChangeListener(this);
        brightness.setOnSeekBarChangeListener(this);
        brightness.setProgress(m_stBasicInfo.iBrightness);
        color.setProgress(m_stBasicInfo.iColorLevel);
        int[] iArr = {R.id.atmosphere_off, R.id.atmosphere_on};
        for (int i = 0; i < 2; i++) {
            viewInflate.findViewById(iArr[i]).setOnClickListener(this);
        }
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.atmosphere_off /* -1609955120 */:
                m_stBasicInfo.iLightPower = 0;
                break;
            case R.id.atmosphere_on /* -1609955119 */:
                m_stBasicInfo.iLightPower = 1;
                break;
        }
        sendBrightnessData();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser) {
            int id = seekBar.getId();
            if (id == R.id.brightness) {
                m_stBasicInfo.iBrightness = brightness.getProgress();
                sendBrightnessData();
            } else {
                if (id != R.id.color) {
                    return;
                }
                m_stBasicInfo.iColorLevel = color.getProgress();
                sendColorModeData();
            }
        }
    }

    public void sendColorModeData() {
        int i = m_stBasicInfo.iColorLevel;
        this.iData2 = i;
        SendCmdLstToCanbus(new byte[]{-115, 7, 1, (byte) i, (byte) i, (byte) i, (byte) i, (byte) i, (byte) i});
    }

    public void sendBrightnessData() {
        this.iData1 = m_stBasicInfo.iBrightness;
        int i = m_stBasicInfo.iLightPower;
        this.iData3 = i;
        int i2 = (i << 6) & 255;
        this.iData3 = i2;
        int i3 = this.iData1;
        SendCmdLstToCanbus(new byte[]{-115, 4, 0, (byte) i2, (byte) i3, (byte) i3});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCCorvetteCan.GetstBasicInfo1();
        } else {
            m_stBasicInfo = LZMaseratiCan.GetstBasicInfo();
        }
    }

    public void onRefreshBtnStatus() {
        int[] iArr = {R.id.atmosphere_off, R.id.atmosphere_on};
        int i = 0;
        while (true) {
            if (i <= 1) {
                if (this.mView != null) {
                    Log.i("TAG", "GetstBasicInfo:m_stBasicInfo.iLightPower== " + m_stBasicInfo.iLightPower);
                    this.mView.findViewById(iArr[i]).setSelected(i == m_stBasicInfo.iLightPower);
                }
                i++;
            } else {
                brightness.setProgress(m_stBasicInfo.iBrightness);
                color.setProgress(m_stBasicInfo.iColorLevel);
                Log.i("TAG", "GetstBasicInfo:m_stBasicInfo.iBrightness== " + m_stBasicInfo.iBrightness);
                return;
            }
        }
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
