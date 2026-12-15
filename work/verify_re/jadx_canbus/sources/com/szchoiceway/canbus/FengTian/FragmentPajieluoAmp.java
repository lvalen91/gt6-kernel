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
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentPajieluoAmp extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    public static final String TAG = "FragmentPajieluoAmp";
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentPajieluoAmp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentPajieluoAmp.this.GetstBasicInfo();
            FragmentPajieluoAmp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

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
        if (this.mAirSupplierID == 12) {
            sendQToCan((byte) 23, (byte) 0);
        } else {
            sendQToCan((byte) 65, (byte) 0);
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_pajieluo_amp_xp_xfy, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        initView(view);
    }

    private void initView(View view) {
        if (this.mView != null) {
            int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8, R.id.item9, R.id.item10, R.id.item11, R.id.item12, R.id.item13, R.id.item14};
            for (int i = 0; i < 14; i++) {
                CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iArr[i]);
                if (customCanbusItemView != null) {
                    customCanbusItemView.setOnCustomerItemClickListener(this);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = CamryCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = TAG;
        Log.i(str6, "OnRefreshCarSetInofo ****");
        int i = m_stBasicInfo.iFader - 11;
        String str7 = AtmosphereMainActivity.FRAGMENT_COLOR_PAGE;
        if (i < 0) {
            str = "-F" + Math.abs(i);
        } else {
            str = i == 0 ? AtmosphereMainActivity.FRAGMENT_COLOR_PAGE : "+R" + i;
        }
        WgtSetText(R.id.item1, str);
        int i2 = m_stBasicInfo.iBalance - 11;
        if (i2 < 0) {
            str7 = "-F" + Math.abs(i2);
        } else if (i2 != 0) {
            str7 = "+R" + i2;
        }
        WgtSetText(R.id.item2, str7);
        int i3 = m_stBasicInfo.bEqualizer;
        if (i3 == 0) {
            str7 = "ROCK";
        } else if (i3 == 1) {
            str7 = "POP";
        } else if (i3 == 2) {
            str7 = "HIPHOP";
        } else if (i3 == 3) {
            str7 = "JAZZ";
        } else if (i3 == 4) {
            str7 = "NORMAL";
        }
        WgtSetText(R.id.item3, str7);
        if (m_stBasicInfo.iBass - 7 > 0) {
            str2 = "+" + (m_stBasicInfo.iBass - 7);
        } else {
            str2 = "" + (m_stBasicInfo.iBass - 7);
        }
        WgtSetText(R.id.item4, str2);
        Log.i(str6, "OnRefreshCarSetInofo m_stBasicInfo.iTreble = " + m_stBasicInfo.iTreble);
        if (m_stBasicInfo.iTreble - 7 > 0) {
            str3 = "+" + (m_stBasicInfo.iTreble - 7);
        } else {
            str3 = "" + (m_stBasicInfo.iTreble - 7);
        }
        WgtSetText(R.id.item5, str3);
        if (m_stBasicInfo.iMiddle - 7 > 0) {
            str4 = "+" + (m_stBasicInfo.iMiddle - 7);
        } else {
            str4 = "" + (m_stBasicInfo.iMiddle - 7);
        }
        WgtSetText(R.id.item6, str4);
        if (m_stBasicInfo.bPunch - 5 > 0) {
            str5 = "+" + (m_stBasicInfo.bPunch - 5);
        } else {
            str5 = "" + (m_stBasicInfo.bPunch - 5);
        }
        WgtSetText(R.id.item7, str5);
        WgtSetText(R.id.item8, "" + m_stBasicInfo.iVolume);
        String str8 = "OFF";
        String str9 = m_stBasicInfo.bAmplifier ? "ON" : "OFF";
        WgtSetText(R.id.item9, str9);
        int i4 = m_stBasicInfo.bSurroundType;
        if (i4 == 0) {
            str9 = "OFF";
        } else if (i4 == 1) {
            str9 = "DTS Neural";
        } else if (i4 == 2) {
            str9 = "PREMIDIA WIDE";
        }
        WgtSetText(R.id.item10, str9);
        int i5 = m_stBasicInfo.bListeningPosition;
        if (i5 == 0) {
            str9 = "ALL";
        } else if (i5 == 1) {
            str9 = "Front";
        } else if (i5 == 2) {
            str9 = "Driver";
        }
        WgtSetText(R.id.item11, str9);
        int i6 = m_stBasicInfo.bPremidiaHD;
        if (i6 == 0) {
            str9 = "OFF";
        } else if (i6 == 1) {
            str9 = "LOW";
        } else if (i6 == 2) {
            str9 = "HIGH";
        }
        WgtSetText(R.id.item12, str9);
        int i7 = m_stBasicInfo.bSCV;
        if (i7 == 0) {
            str9 = "OFF";
        } else if (i7 == 1) {
            str9 = "LOW";
        } else if (i7 == 2) {
            str9 = "MID";
        } else if (i7 == 3) {
            str9 = "HIGH";
        }
        WgtSetText(R.id.item13, str9);
        int i8 = m_stBasicInfo.bDolbyVolume;
        if (i8 != 0) {
            if (i8 == 1) {
                str8 = "LOW";
            } else if (i8 != 2) {
                str8 = i8 != 3 ? str9 : "HIGH";
            } else {
                str8 = "MID";
            }
        }
        WgtSetText(R.id.item14, str8);
    }

    public void WgtSetText(int iResID, String TextStr) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (viewFindViewById instanceof CustomCanbusItemView) {
            ((CustomCanbusItemView) viewFindViewById).setContentText(TextStr);
        } else if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setText(TextStr);
        }
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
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

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        if (languageEnv != null) {
            return languageEnv.trim().equals("zh-CN") || languageEnv.trim().equals("zh-TW");
        }
        return false;
    }

    private String getLanguageEnv() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                return "zh-CN";
            }
            return "tw".equals(lowerCase) ? "zh-TW" : language;
        }
        if (!"pt".equals(language)) {
            return language;
        }
        if ("br".equals(lowerCase)) {
            return "pt-BR";
        }
        return "pt".equals(lowerCase) ? "pt-PT" : language;
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        byte[] bArr = {-124, 2, 1, 0};
        int id = view.getId();
        if (id == R.id.item2) {
            m_stBasicInfo.iBalance--;
            if (m_stBasicInfo.iBalance < 0) {
                m_stBasicInfo.iBalance = 0;
            }
            bArr[2] = 2;
            bArr[3] = (byte) m_stBasicInfo.iBalance;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item3) {
            switch (id) {
                case R.id.item1 /* -1609953734 */:
                    m_stBasicInfo.iFader--;
                    if (m_stBasicInfo.iFader < 0) {
                        m_stBasicInfo.iFader = 0;
                    }
                    bArr[2] = 1;
                    bArr[3] = (byte) m_stBasicInfo.iFader;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item10 /* -1609953733 */:
                    m_stBasicInfo.bSurroundType--;
                    if (m_stBasicInfo.bSurroundType < 0) {
                        m_stBasicInfo.bSurroundType = 0;
                    }
                    bArr[2] = 10;
                    bArr[3] = (byte) m_stBasicInfo.bSurroundType;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item11 /* -1609953732 */:
                    m_stBasicInfo.bListeningPosition--;
                    if (m_stBasicInfo.bListeningPosition < 0) {
                        m_stBasicInfo.bListeningPosition = 0;
                    }
                    bArr[2] = 11;
                    bArr[3] = (byte) m_stBasicInfo.bListeningPosition;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item12 /* -1609953731 */:
                    m_stBasicInfo.bPremidiaHD--;
                    if (m_stBasicInfo.bPremidiaHD < 0) {
                        m_stBasicInfo.bPremidiaHD = 0;
                    }
                    bArr[2] = 12;
                    bArr[3] = (byte) m_stBasicInfo.bPremidiaHD;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item13 /* -1609953730 */:
                    m_stBasicInfo.bSCV--;
                    if (m_stBasicInfo.bSCV < 0) {
                        m_stBasicInfo.bSCV = 0;
                    }
                    bArr[2] = 13;
                    bArr[3] = (byte) m_stBasicInfo.bSCV;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item14 /* -1609953729 */:
                    m_stBasicInfo.bDolbyVolume--;
                    if (m_stBasicInfo.bDolbyVolume < 0) {
                        m_stBasicInfo.bDolbyVolume = 0;
                    }
                    bArr[2] = 14;
                    bArr[3] = (byte) m_stBasicInfo.bDolbyVolume;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.item4 /* -1609953705 */:
                            m_stBasicInfo.iBass--;
                            if (m_stBasicInfo.iBass < 2) {
                                m_stBasicInfo.iBass = 2;
                            }
                            bArr[2] = 4;
                            bArr[3] = (byte) m_stBasicInfo.iBass;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item5 /* -1609953704 */:
                            m_stBasicInfo.iTreble--;
                            if (m_stBasicInfo.iTreble < 2) {
                                m_stBasicInfo.iTreble = 2;
                            }
                            bArr[2] = 5;
                            bArr[3] = (byte) m_stBasicInfo.iTreble;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item6 /* -1609953703 */:
                            m_stBasicInfo.iMiddle--;
                            if (m_stBasicInfo.iMiddle < 2) {
                                m_stBasicInfo.iMiddle = 2;
                            }
                            bArr[2] = 6;
                            bArr[3] = (byte) m_stBasicInfo.iMiddle;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item7 /* -1609953702 */:
                            m_stBasicInfo.bPunch--;
                            if (m_stBasicInfo.bPunch < 2) {
                                m_stBasicInfo.bPunch = 2;
                            }
                            bArr[2] = 7;
                            bArr[3] = (byte) m_stBasicInfo.bPunch;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item8 /* -1609953701 */:
                            m_stBasicInfo.iVolume--;
                            if (m_stBasicInfo.iVolume < 0) {
                                m_stBasicInfo.iVolume = 0;
                            }
                            bArr[2] = 8;
                            bArr[3] = (byte) m_stBasicInfo.iVolume;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item9 /* -1609953700 */:
                            bArr[2] = 9;
                            bArr[3] = 0;
                            SendCmdLstToCanbus(bArr);
                            break;
                    }
                    break;
            }
            return;
        }
        m_stBasicInfo.bEqualizer--;
        if (m_stBasicInfo.bEqualizer < 0) {
            m_stBasicInfo.bEqualizer = 0;
        }
        bArr[2] = 3;
        bArr[3] = (byte) m_stBasicInfo.bEqualizer;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-124, 2, 1, 0};
        int id = view.getId();
        if (id == R.id.item2) {
            m_stBasicInfo.iBalance++;
            if (m_stBasicInfo.iBalance > 22) {
                m_stBasicInfo.iBalance = 22;
            }
            bArr[2] = 2;
            bArr[3] = (byte) m_stBasicInfo.iBalance;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item3) {
            switch (id) {
                case R.id.item1 /* -1609953734 */:
                    m_stBasicInfo.iFader++;
                    if (m_stBasicInfo.iFader > 22) {
                        m_stBasicInfo.iFader = 22;
                    }
                    bArr[2] = 1;
                    bArr[3] = (byte) m_stBasicInfo.iFader;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item10 /* -1609953733 */:
                    m_stBasicInfo.bSurroundType++;
                    if (m_stBasicInfo.bSurroundType > 2) {
                        m_stBasicInfo.bSurroundType = 2;
                    }
                    bArr[2] = 10;
                    bArr[3] = (byte) m_stBasicInfo.bSurroundType;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item11 /* -1609953732 */:
                    m_stBasicInfo.bListeningPosition++;
                    if (m_stBasicInfo.bListeningPosition > 2) {
                        m_stBasicInfo.bListeningPosition = 2;
                    }
                    bArr[2] = 11;
                    bArr[3] = (byte) m_stBasicInfo.bListeningPosition;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item12 /* -1609953731 */:
                    m_stBasicInfo.bPremidiaHD++;
                    if (m_stBasicInfo.bPremidiaHD > 2) {
                        m_stBasicInfo.bPremidiaHD = 2;
                    }
                    bArr[2] = 12;
                    bArr[3] = (byte) m_stBasicInfo.bPremidiaHD;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item13 /* -1609953730 */:
                    m_stBasicInfo.bSCV++;
                    if (m_stBasicInfo.bSCV > 3) {
                        m_stBasicInfo.bSCV = 3;
                    }
                    bArr[2] = 13;
                    bArr[3] = (byte) m_stBasicInfo.bSCV;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.item14 /* -1609953729 */:
                    m_stBasicInfo.bDolbyVolume++;
                    if (m_stBasicInfo.bDolbyVolume > 3) {
                        m_stBasicInfo.bDolbyVolume = 3;
                    }
                    bArr[2] = 14;
                    bArr[3] = (byte) m_stBasicInfo.bDolbyVolume;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.item4 /* -1609953705 */:
                            m_stBasicInfo.iBass++;
                            if (m_stBasicInfo.iBass > 12) {
                                m_stBasicInfo.iBass = 12;
                            }
                            bArr[2] = 4;
                            bArr[3] = (byte) m_stBasicInfo.iBass;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item5 /* -1609953704 */:
                            m_stBasicInfo.iTreble++;
                            if (m_stBasicInfo.iTreble > 12) {
                                m_stBasicInfo.iTreble = 12;
                            }
                            bArr[2] = 5;
                            bArr[3] = (byte) m_stBasicInfo.iTreble;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item6 /* -1609953703 */:
                            m_stBasicInfo.iMiddle++;
                            if (m_stBasicInfo.iMiddle > 12) {
                                m_stBasicInfo.iMiddle = 12;
                            }
                            bArr[2] = 6;
                            bArr[3] = (byte) m_stBasicInfo.iMiddle;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item7 /* -1609953702 */:
                            m_stBasicInfo.bPunch++;
                            if (m_stBasicInfo.bPunch > 8) {
                                m_stBasicInfo.bPunch = 8;
                            }
                            bArr[2] = 7;
                            bArr[3] = (byte) m_stBasicInfo.bPunch;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item8 /* -1609953701 */:
                            m_stBasicInfo.iVolume++;
                            if (m_stBasicInfo.iVolume > 45) {
                                m_stBasicInfo.iVolume = 45;
                            }
                            bArr[2] = 8;
                            bArr[3] = (byte) m_stBasicInfo.iVolume;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.item9 /* -1609953700 */:
                            bArr[2] = 9;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                    }
                    break;
            }
            return;
        }
        m_stBasicInfo.bEqualizer++;
        if (m_stBasicInfo.bEqualizer > 4) {
            m_stBasicInfo.bEqualizer = 4;
        }
        bArr[2] = 3;
        bArr[3] = (byte) m_stBasicInfo.bEqualizer;
        SendCmdLstToCanbus(bArr);
    }
}
