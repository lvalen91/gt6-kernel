package com.szchoiceway.canbus.GMOld;

import android.media.AudioManager;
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
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentOneStarInfo extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentOneStarInfo";
    public static stNaviCurSectionInfo m_stNaviCurSectionInfo = new stNaviCurSectionInfo();
    public static stNaviTravalIndirectionInfo m_stNaviTravalIndirectionInfo = new stNaviTravalIndirectionInfo();
    public static stOneStarTelPhoneInfo m_stOneStarTelPhoneInfo = new stOneStarTelPhoneInfo();
    private View mView = null;
    private boolean mInitVar = false;
    public StringBuffer m_InputstrTelNum = new StringBuffer();
    private AudioManager mAudioManager = null;
    private final Object mFocusLock = new Object();
    private boolean mPlaybackDelayed = false;
    private boolean mAndroidAudioMngStandard = true;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentOneStarInfo.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentOneStarInfo.this.GetstBasicInfo();
            FragmentOneStarInfo.this.OnRefreshCarSetInofo();
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.GMOld.FragmentOneStarInfo.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentOneStarInfo.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentOneStarInfo.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentOneStarInfo.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentOneStarInfo.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentOneStarInfo.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.GMOld.FragmentOneStarInfo.4
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentOneStarInfo.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange != -1) {
                if (focusChange == 1 && FragmentOneStarInfo.this.mPlaybackDelayed) {
                    FragmentOneStarInfo.this.startConnectService();
                    return;
                }
                return;
            }
            if (FragmentOneStarInfo.this.getActivity() != null) {
                FragmentOneStarInfo.this.getActivity().finish();
            }
        }
    };

    public int GetIntFromChar(char c) {
        if (c == '#') {
            return 11;
        }
        if (c == '*') {
            return 10;
        }
        switch (c) {
            case '0':
            default:
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mAudioManager = (AudioManager) getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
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
        abandonAudioFocus();
        if (this.mCustomerType != 2 || (this.mLogoType != 73 && this.mLogoType != 74 && this.mLogoType != 75 && this.mLogoType != 21 && this.mLogoType != 23)) {
            stopConntectService();
        }
        if (this.mLogoType == 310 && this.mCarYear == 2) {
            SendCmdLstToCanbus(new byte[]{-25, 1, 3});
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.FragmentOneStarInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentOneStarInfo.TAG, "Thread run");
                    if (FragmentOneStarInfo.this.mCustomerType != 2 || (FragmentOneStarInfo.this.mLogoType != 73 && FragmentOneStarInfo.this.mLogoType != 74 && FragmentOneStarInfo.this.mLogoType != 75 && FragmentOneStarInfo.this.mLogoType != 21 && FragmentOneStarInfo.this.mLogoType != 23)) {
                        FragmentOneStarInfo.this.requestAudioFocus(EventUtils.CARTYPE_Xtrail_OLD);
                    }
                    if (FragmentOneStarInfo.this.mLogoType == 310 && FragmentOneStarInfo.this.mCarYear == 2) {
                        FragmentOneStarInfo.this.SendCmdLstToCanbus(new byte[]{-25, 1, 3});
                    }
                }
            }).start();
            this.mInitVar = false;
        } else if (this.mCustomerType != 2 || (this.mLogoType != 73 && this.mLogoType != 74 && this.mLogoType != 75 && this.mLogoType != 21 && this.mLogoType != 23)) {
            startConnectService();
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        Log.i(str, "onCreateView: mLogoType = " + this.mLogoType);
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_gm_car_infor_main, (ViewGroup) null);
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
        int[] iArr = {R.id.ImgQuitOneStar, R.id.ImgOpenOneStar, R.id.ImgPickUp, R.id.ImgHungUp, R.id.ImgOneStarDial, R.id.KeyNum0, R.id.KeyNum1, R.id.KeyNum2, R.id.KeyNum3, R.id.KeyNum4, R.id.KeyNum5, R.id.KeyNum6, R.id.KeyNum7, R.id.KeyNum8, R.id.KeyNum9, R.id.KeyNumXing, R.id.KeyNumJing, R.id.KeyClear, R.id.btnLampOn, R.id.btnLampOff};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        if (this.mLogoType == 139 && (viewFindViewById = view.findViewById(R.id.ShowMalibuCarType)) != null) {
            viewFindViewById.setVisibility(0);
        }
        for (int i2 = 0; i2 < 20; i2++) {
            View viewFindViewById3 = view.findViewById(iArr[i2]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.ImgHungUp /* -1609956183 */:
                SendCmdLstToCanbus(new byte[]{-123, 1, 3});
                break;
            case R.id.ImgOneStarDial /* -1609956171 */:
                byte[] bArr = {-122, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                String string = this.m_InputstrTelNum.toString();
                for (int i = 0; i < this.m_InputstrTelNum.length(); i++) {
                    if (this.m_InputstrTelNum.charAt(i) == '*') {
                        string = string.replace('*', 'a');
                    } else if (this.m_InputstrTelNum.charAt(i) == '#') {
                        string = string.replace('#', 'b');
                    }
                }
                byte[] bArrStr2Bcd = str2Bcd(string + 'F');
                if (bArrStr2Bcd.length <= 10) {
                    ArrayCopyUtil.arraycopy(bArrStr2Bcd, 0, bArr, 2, bArrStr2Bcd.length);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.ImgQuitOneStar /* -1609956162 */:
                SendCmdLstToCanbus(new byte[]{-123, 1, 0});
                break;
            case R.id.KeyClear /* -1609956093 */:
                if (this.m_InputstrTelNum.length() > 0) {
                    StringBuffer stringBuffer = this.m_InputstrTelNum;
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                WgtSetText(R.id.ImgInputNum, this.m_InputstrTelNum.toString());
                break;
            default:
                switch (id) {
                    case R.id.ImgOpenOneStar /* -1609956167 */:
                        SendCmdLstToCanbus(new byte[]{-123, 1, 1});
                        break;
                    case R.id.ImgPickUp /* -1609956166 */:
                        SendCmdLstToCanbus(new byte[]{-123, 1, 2});
                        break;
                    default:
                        switch (id) {
                            case R.id.KeyNum0 /* -1609956088 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -128});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(0));
                                break;
                            case R.id.KeyNum1 /* -1609956087 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -127});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(1));
                                break;
                            case R.id.KeyNum2 /* -1609956086 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, EventUtils.CMD_DISC_AUTO_IN});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(2));
                                break;
                            case R.id.KeyNum3 /* -1609956085 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, EventUtils.CMD_SYS_RTC_TIME});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(3));
                                break;
                            case R.id.KeyNum4 /* -1609956084 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -124});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(4));
                                break;
                            case R.id.KeyNum5 /* -1609956083 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -123});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(5));
                                break;
                            case R.id.KeyNum6 /* -1609956082 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -122});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(6));
                                break;
                            case R.id.KeyNum7 /* -1609956081 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, EventUtils.MCU_KEY_CAR_INDEX8});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(7));
                                break;
                            case R.id.KeyNum8 /* -1609956080 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -120});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(8));
                                break;
                            case R.id.KeyNum9 /* -1609956079 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, -119});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(9));
                                break;
                            case R.id.KeyNumJing /* -1609956078 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, EventUtils.MCU_KEY_SPLIT_SCREEN});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(11));
                                break;
                            case R.id.KeyNumXing /* -1609956077 */:
                                SendCmdLstToCanbus(new byte[]{-123, 1, EventUtils.MCU_KEY_CAR_Gauges});
                                this.m_InputstrTelNum.toString();
                                WgtSetText(R.id.ImgInputNum, InputNum(10));
                                break;
                        }
                        break;
                }
                break;
        }
        OnRefreshCarSetInofo();
    }

    byte[] str2Bcd(String asc) {
        int i;
        int i2;
        int i3;
        int i4;
        int length = asc.length();
        if (length % 2 != 0) {
            asc = asc + "F";
            length = asc.length();
        }
        Log.d(TAG, "asc: === " + asc.toString());
        byte[] bArr = new byte[length];
        if (length >= 2) {
            length /= 2;
        }
        byte[] bArr2 = new byte[length];
        byte[] bytes = asc.getBytes();
        for (int i5 = 0; i5 < asc.length() / 2; i5++) {
            int i6 = i5 * 2;
            if (bytes[i6] >= 48 && bytes[i6] <= 57) {
                i2 = bytes[i6] - 48;
            } else {
                if (bytes[i6] >= 97 && bytes[i6] <= 122) {
                    i = bytes[i6] - 97;
                } else {
                    i = bytes[i6] - 65;
                }
                i2 = i + 10;
            }
            int i7 = i6 + 1;
            if (bytes[i7] >= 48 && bytes[i7] <= 57) {
                i4 = bytes[i7] - 48;
            } else {
                if (bytes[i7] >= 97 && bytes[i7] <= 122) {
                    i3 = bytes[i7] - 97;
                } else {
                    i3 = bytes[i7] - 65;
                }
                i4 = i3 + 10;
            }
            bArr2[i5] = (byte) ((i2 << 4) + i4);
            System.out.format("%02X\n", Byte.valueOf(bArr2[i5]));
        }
        return bArr2;
    }

    public String InputNum(int iNum) {
        switch (iNum) {
            case 0:
                this.m_InputstrTelNum.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                break;
            case 1:
                this.m_InputstrTelNum.append(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                break;
            case 2:
                this.m_InputstrTelNum.append(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                break;
            case 3:
                this.m_InputstrTelNum.append("3");
                break;
            case 4:
                this.m_InputstrTelNum.append("4");
                break;
            case 5:
                this.m_InputstrTelNum.append("5");
                break;
            case 6:
                this.m_InputstrTelNum.append("6");
                break;
            case 7:
                this.m_InputstrTelNum.append("7");
                break;
            case 8:
                this.m_InputstrTelNum.append("8");
                break;
            case 9:
                this.m_InputstrTelNum.append("9");
                break;
            case 10:
                this.m_InputstrTelNum.append("*");
                break;
            case 11:
                this.m_InputstrTelNum.append("#");
                break;
        }
        return this.m_InputstrTelNum.toString();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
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

    public void OnRefreshCarSetInofo() {
        String string;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int i = m_stOneStarTelPhoneInfo.byOneStarStatus;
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
        WgtSetText(R.id.ImgOneStarTelInfo, m_stOneStarTelPhoneInfo.wcOneStarTelPhoneInfo);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 21 && ((this.mCarType == 8 || this.mCarType == 7) && this.mCarYear == 0)) {
            return;
        }
        m_stNaviCurSectionInfo = GMCanService.GetstNaviCurSectionInfo();
        m_stNaviTravalIndirectionInfo = GMCanService.GetstNaviTravalIndirectionInfo();
        m_stOneStarTelPhoneInfo = GMCanService.GetstOneStarTelPhoneInfo();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAudioFocus(int delayMs) {
        if (this.mAndroidAudioMngStandard) {
            int iRequestAudioFocus = this.mAudioManager.requestAudioFocus(this.mNewVerAudioFocusListener, 3, 1);
            Log.i(TAG, "status = " + iRequestAudioFocus);
            if (iRequestAudioFocus == 0) {
                if (getActivity() != null) {
                    getActivity().finish();
                    return;
                }
                return;
            } else if (iRequestAudioFocus == 2) {
                this.mPlaybackDelayed = true;
                return;
            } else {
                if (iRequestAudioFocus == 1) {
                    startConnectService();
                    return;
                }
                return;
            }
        }
        startConnectService();
    }

    private void abandonAudioFocus() {
        AudioManager audioManager;
        if (!this.mAndroidAudioMngStandard || (audioManager = this.mAudioManager) == null) {
            return;
        }
        audioManager.abandonAudioFocus(this.mNewVerAudioFocusListener);
    }
}
