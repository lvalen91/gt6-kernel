package com.szchoiceway.canbus.Jeep;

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
import com.szchoiceway.canbus.FengTian.CamryCan;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXfyDaqieSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXfyDaqieSet";
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mDodgeRamYear = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentXfyDaqieSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXfyDaqieSet.this.GetstBasicInfo();
            FragmentXfyDaqieSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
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
        this.mhandler.removeCallbacksAndMessages(null);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentXfyDaqieSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXfyDaqieSet.TAG, "Thread run");
                    FragmentXfyDaqieSet.this.GetstBasicInfo();
                    FragmentXfyDaqieSet.this.OnRefreshCarSetInofo();
                    FragmentXfyDaqieSet.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
        sendQToCan((byte) 38, (byte) 0);
        sendQToCan((byte) 65, (byte) 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        Log.i(str, "mLogoType = " + this.mLogoType + ", mCarType = " + this.mCarType);
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_daqie_set_xfy, (ViewGroup) null);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-124, 2, 0, 0};
        int id = v.getId();
        if (id == R.id.BtnNext_LanguageSet) {
            byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 5, 0};
            if (m_stBasicInfo.byLanSet < 6) {
                com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.byLanSet = (byte) (stbasicinfo.byLanSet + 1);
            }
            bArr2[3] = m_stBasicInfo.byLanSet;
            SendCmdLstToCanbus(bArr2);
        }
        if (id == R.id.BtnPrev_LanguageSet) {
            byte[] bArr3 = {EventUtils.CMD_SYS_RTC_TIME, 2, 5, 0};
            if (m_stBasicInfo.byLanSet > 0) {
                com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.byLanSet = (byte) (stbasicinfo2.byLanSet - 1);
            }
            bArr3[3] = m_stBasicInfo.byLanSet;
            SendCmdLstToCanbus(bArr3);
            return;
        }
        switch (id) {
            case R.id.BtnNext_AmpSet1 /* -1609957164 */:
                int i = m_stBasicInfo.iBass;
                if (i < 20) {
                    i++;
                }
                bArr[2] = 4;
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet2 /* -1609957163 */:
                int i2 = m_stBasicInfo.iMiddle;
                if (i2 < 20) {
                    i2++;
                }
                bArr[2] = 6;
                bArr[3] = (byte) i2;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet3 /* -1609957162 */:
                int i3 = m_stBasicInfo.iTreble;
                if (i3 < 20) {
                    i3++;
                }
                bArr[2] = 5;
                bArr[3] = (byte) i3;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet4 /* -1609957161 */:
                int i4 = m_stBasicInfo.iFader;
                if (i4 < 20) {
                    i4++;
                }
                bArr[2] = 1;
                bArr[3] = (byte) i4;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet5 /* -1609957160 */:
                int i5 = m_stBasicInfo.iBalance;
                if (i5 < 20) {
                    i5++;
                }
                bArr[2] = 2;
                bArr[3] = (byte) i5;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet6 /* -1609957159 */:
                int i6 = m_stBasicInfo.iVolume;
                if (i6 < 38) {
                    i6++;
                }
                bArr[2] = 7;
                bArr[3] = (byte) i6;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AmpSet7 /* -1609957158 */:
                int i7 = m_stBasicInfo.iMuteSwitch;
                if (i7 < 1) {
                    i7++;
                }
                bArr[2] = 10;
                bArr[3] = (byte) i7;
                SendCmdLstToCanbus(bArr);
                break;
            default:
                switch (id) {
                    case R.id.BtnPrev_AmpSet1 /* -1609956693 */:
                        int i8 = m_stBasicInfo.iBass;
                        if (i8 > 0) {
                            i8--;
                        }
                        bArr[2] = 4;
                        bArr[3] = (byte) i8;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet2 /* -1609956692 */:
                        int i9 = m_stBasicInfo.iMiddle;
                        if (i9 > 0) {
                            i9--;
                        }
                        bArr[2] = 6;
                        bArr[3] = (byte) i9;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet3 /* -1609956691 */:
                        int i10 = m_stBasicInfo.iTreble;
                        if (i10 > 0) {
                            i10--;
                        }
                        bArr[2] = 5;
                        bArr[3] = (byte) i10;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet4 /* -1609956690 */:
                        int i11 = m_stBasicInfo.iFader;
                        if (i11 > 0) {
                            i11--;
                        }
                        bArr[2] = 1;
                        bArr[3] = (byte) i11;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet5 /* -1609956689 */:
                        int i12 = m_stBasicInfo.iBalance;
                        if (i12 > 0) {
                            i12--;
                        }
                        bArr[2] = 2;
                        bArr[3] = (byte) i12;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet6 /* -1609956688 */:
                        int i13 = m_stBasicInfo.iVolume;
                        if (i13 > 0) {
                            i13--;
                        }
                        bArr[2] = 7;
                        bArr[3] = (byte) i13;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.BtnPrev_AmpSet7 /* -1609956687 */:
                        int i14 = m_stBasicInfo.iMuteSwitch;
                        if (i14 > 0) {
                            i14--;
                        }
                        bArr[2] = 10;
                        bArr[3] = (byte) i14;
                        SendCmdLstToCanbus(bArr);
                        break;
                }
                break;
        }
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_LanguageSet, R.id.BtnNext_LanguageSet, R.id.BtnPrev_AmpSet1, R.id.BtnNext_AmpSet1, R.id.BtnPrev_AmpSet2, R.id.BtnNext_AmpSet2, R.id.BtnPrev_AmpSet3, R.id.BtnNext_AmpSet3, R.id.BtnPrev_AmpSet4, R.id.BtnNext_AmpSet4, R.id.BtnPrev_AmpSet5, R.id.BtnNext_AmpSet5, R.id.BtnPrev_AmpSet6, R.id.BtnNext_AmpSet6, R.id.BtnPrev_AmpSet7, R.id.BtnNext_AmpSet7};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        OnRefreshCarSetInofo();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void SetPicID(int iResID, int iPicID) {
        ImageView imageView;
        View view = this.mView;
        if (view == null || (imageView = (ImageView) view.findViewById(iResID)) == null) {
            return;
        }
        imageView.setBackgroundResource(iPicID);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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

    private String size2string(long size, float f) {
        return new DecimalFormat("0.00").format(size * f);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String string;
        if (getActivity() == null || this.mView == null) {
            return;
        }
        switch (m_stBasicInfo.byLanSet) {
            case 0:
                str = "English";
                break;
            case 1:
                str = "中文";
                break;
            case 2:
                str = "Français";
                break;
            case 3:
                str = "Italiana";
                break;
            case 4:
                str = "Deutsch";
                break;
            case 5:
                str = "Español";
                break;
            case 6:
                str = "Nederlands";
                break;
            default:
                str = "";
                break;
        }
        WgtSetText(R.id.tvLanguageSet, str);
        WgtSetText(R.id.tvAmpSet1, (m_stBasicInfo.iBass - 10) + "");
        WgtSetText(R.id.tvAmpSet2, (m_stBasicInfo.iMiddle - 10) + "");
        WgtSetText(R.id.tvAmpSet3, (m_stBasicInfo.iTreble - 10) + "");
        WgtSetText(R.id.tvAmpSet4, (m_stBasicInfo.iFader - 10) + "");
        WgtSetText(R.id.tvAmpSet5, (m_stBasicInfo.iBalance - 10) + "");
        WgtSetText(R.id.tvAmpSet6, m_stBasicInfo.iVolume + "");
        if (m_stBasicInfo.iMuteSwitch == 1) {
            string = getString(R.string.lbl_mute);
        } else {
            string = getString(R.string.lbl_unmute);
        }
        WgtSetText(R.id.tvAmpSet7, string);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = CamryCan.GetstBasicInfo();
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
}
