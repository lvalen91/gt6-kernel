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
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFocusSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentFocusSet";
    private static final int[] StrOpenCloseList = {R.string.lb_off, R.string.lb_on};
    private static final int[] StrTurnFlashTimer = {R.string.lbl_blink_once, R.string.lbl_blink_three_times};
    private static final int[] StrCurrentsoundmode = {R.string.lb_off, R.string.lbl_low_speed, R.string.lbl_intermediate_speed, R.string.lbl_fast_speed, R.string.lbl_auto};
    private static final String[] StrUnit = {"KM", "MILE"};
    public static stFocusSetInfo m_stCarSetStatus = new stFocusSetInfo();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int[] mConsoleSetLst = new int[14];
    private int eControlCmdID_TEMP_UNIT = -96;
    private int eControlCmdID_SYNC = -95;
    private int eControlCmdID_PANNEL_LED = -94;
    private int eControlCmdID_CAR_SET = -93;
    private int eControlCmdID_LAN_SET = -92;
    private int eControlCmdID_AIR_KEY = -84;
    private int eControlCmdID_AIR_FUN = -83;
    private int eControlCmdID_AIR_COOL_HEAT = -82;
    private int eControlCmdID_AJUST_LEFT_TEMP = -86;
    private int eControlCmdID_AJUST_RIGHT_TEMP = -85;
    private int eControlCmdID_SEAT_HEAT = -87;
    private byte[] byLan = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 18, 22, 23, 27, 28};
    private int iLanSet = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentFocusSet.this.GetstFocusSetInfo();
            FragmentFocusSet.this.GetstBasicInfoInfo();
            FragmentFocusSet.this.OnRefreshCarSetInofo();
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
        getCenterConsoleInfor();
        SendCmdLstToCanbus(new byte[]{-112, 2, 50, 0});
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFocusSet.TAG, "Thread run");
                    FragmentFocusSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 12 && this.mCarYear == 1 && this.mCarType == 11) {
            this.mView = inflater.inflate(R.layout.fragment_focus_set_main_fiesta, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_focus_set_main, (ViewGroup) null, false);
        }
        return this.mView;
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
        int[] iArr = {R.id.btnChangePrev0, R.id.btnChangePrev1, R.id.btnChangePrev2, R.id.btnChangePrev3, R.id.btnChangePrev4, R.id.btnChangePrev5, R.id.btnChangeNext0, R.id.btnChangeNext1, R.id.btnChangeNext2, R.id.btnChangeNext3, R.id.btnChangeNext4, R.id.btnChangeNext5, R.id.btnChangePrevAmbientLight, R.id.btnChangeNextAmbientLight, R.id.BtnPrev_LanguangeSet, R.id.BtnNext_LanguangeSet};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    private void getCenterConsoleInfor() {
        byte[] bArr = new byte[5];
        bArr[0] = 46;
        bArr[1] = -15;
        bArr[2] = 1;
        bArr[3] = 3;
        bArr[4] = (byte) (bArr[1] + bArr[2] + bArr[3]);
        sendCanbusData(bArr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnNext_LanguangeSet /* -1609957038 */:
                setLanSet(true);
                break;
            case R.id.BtnPrev_LanguangeSet /* -1609956572 */:
                setLanSet(false);
                break;
            case R.id.btnChangeNext0 /* -1609954983 */:
                if (!m_stBasicInfo.bTractionControlSystemOn) {
                    this.mConsoleSetLst[0] = 0;
                } else {
                    this.mConsoleSetLst[0] = 1;
                }
                if (this.mConsoleSetLst[0] == 1) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 2);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 1);
                }
                break;
            case R.id.btnChangeNext1 /* -1609954982 */:
                if (m_stBasicInfo.bTurnlightsFlashThreeOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 3);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 4);
                }
                break;
            case R.id.btnChangeNext2 /* -1609954971 */:
                if (m_stBasicInfo.bMessageBeepOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 5);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 6);
                }
                break;
            case R.id.btnChangeNext3 /* -1609954960 */:
                if (m_stBasicInfo.bWarningBeepOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 7);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 8);
                }
                break;
            case R.id.btnChangeNext4 /* -1609954951 */:
                if (m_stBasicInfo.byCurrentsoundmode < 4) {
                    stBasicInfo stbasicinfo = m_stBasicInfo;
                    stbasicinfo.byCurrentsoundmode = (byte) (stbasicinfo.byCurrentsoundmode + 1);
                } else {
                    m_stBasicInfo.byCurrentsoundmode = (byte) 0;
                }
                sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) (m_stBasicInfo.byCurrentsoundmode + 9));
                break;
            case R.id.btnChangeNext5 /* -1609954950 */:
                if (m_stBasicInfo.byMileageUnit == 1) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 14);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 15);
                }
                break;
            case R.id.btnChangeNextAmbientLight /* -1609954945 */:
            case R.id.btnChangePrevAmbientLight /* -1609954890 */:
                if (m_stBasicInfo.bAMbientLight) {
                    sendConsoleCmd((byte) -88, (byte) 0);
                } else {
                    sendConsoleCmd((byte) -88, (byte) 1);
                }
                break;
            case R.id.btnChangePrev0 /* -1609954928 */:
                if (m_stBasicInfo.bTractionControlSystemOn) {
                    this.mConsoleSetLst[0] = 0;
                } else {
                    this.mConsoleSetLst[0] = 1;
                }
                int[] iArr = this.mConsoleSetLst;
                if (iArr[0] == 0) {
                    iArr[0] = 1;
                } else {
                    iArr[0] = 0;
                }
                if (iArr[0] == 1) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 2);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 1);
                }
                break;
            case R.id.btnChangePrev1 /* -1609954927 */:
                if (m_stBasicInfo.bTurnlightsFlashThreeOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 3);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 4);
                }
                break;
            case R.id.btnChangePrev2 /* -1609954916 */:
                if (m_stBasicInfo.bMessageBeepOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 5);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 6);
                }
                break;
            case R.id.btnChangePrev3 /* -1609954905 */:
                if (m_stBasicInfo.bWarningBeepOn) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 7);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 8);
                }
                break;
            case R.id.btnChangePrev4 /* -1609954896 */:
                if (m_stBasicInfo.byCurrentsoundmode > 0) {
                    stBasicInfo stbasicinfo2 = m_stBasicInfo;
                    stbasicinfo2.byCurrentsoundmode = (byte) (stbasicinfo2.byCurrentsoundmode - 1);
                } else {
                    m_stBasicInfo.byCurrentsoundmode = (byte) 4;
                }
                sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) (m_stBasicInfo.byCurrentsoundmode + 9));
                break;
            case R.id.btnChangePrev5 /* -1609954895 */:
                if (m_stBasicInfo.byMileageUnit == 1) {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 14);
                } else {
                    sendConsoleCmd((byte) this.eControlCmdID_CAR_SET, (byte) 15);
                }
                break;
        }
    }

    public void setLanSet(boolean bLan) {
        byte[] bArr = this.byLan;
        int length = bArr.length;
        if (bLan) {
            int i = this.iLanSet + 1;
            this.iLanSet = i;
            int i2 = length - 1;
            if (i > i2) {
                this.iLanSet = i2;
            }
        } else {
            int i3 = this.iLanSet - 1;
            this.iLanSet = i3;
            if (i3 < 0) {
                this.iLanSet = 0;
            }
        }
        sendConsoleCmd((byte) this.eControlCmdID_LAN_SET, bArr[this.iLanSet]);
    }

    public void sendConsoleCmd(byte cmd, byte val) {
        SendCmdLstToCanbus(new byte[]{-58, 2, cmd, val});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstFocusSetInfo() {
        m_stCarSetStatus = FocusCan.GetstFocusSetInfo();
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = FocusCan.GetstBasicInfoInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    public void OnRefreshCarSetInofo() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        ?? r0 = m_stBasicInfo.bTractionControlSystemOn;
        TextView textView = (TextView) this.mView.findViewById(R.id.tvItemName0);
        if (textView != null && r0 >= 0) {
            int[] iArr = StrOpenCloseList;
            if (r0 < iArr.length) {
                this.mConsoleSetLst[0] = r0 == true ? 1 : 0;
                textView.setText(getString(iArr[r0 == true ? 1 : 0]));
            }
        }
        ?? r1 = m_stBasicInfo.bTurnlightsFlashThreeOn;
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvItemName1);
        if (textView2 != null && r1 >= 0) {
            int[] iArr2 = StrTurnFlashTimer;
            if (r1 < iArr2.length) {
                this.mConsoleSetLst[1] = r1 == true ? 1 : 0;
                textView2.setText(getString(iArr2[r1 == true ? 1 : 0]));
            }
        }
        ?? r2 = m_stBasicInfo.bMessageBeepOn;
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvItemName2);
        if (textView3 != null && r2 >= 0) {
            int[] iArr3 = StrOpenCloseList;
            if (r2 < iArr3.length) {
                this.mConsoleSetLst[2] = r2 == true ? 1 : 0;
                textView3.setText(getString(iArr3[r2 == true ? 1 : 0]));
            }
        }
        ?? r3 = m_stBasicInfo.bWarningBeepOn;
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvItemName3);
        if (textView4 != null && r3 >= 0) {
            int[] iArr4 = StrOpenCloseList;
            if (r3 < iArr4.length) {
                this.mConsoleSetLst[3] = r3 == true ? 1 : 0;
                textView4.setText(getString(iArr4[r3 == true ? 1 : 0]));
            }
        }
        byte b = m_stBasicInfo.byCurrentsoundmode;
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvItemName4);
        if (textView5 != null && b >= 0) {
            int[] iArr5 = StrCurrentsoundmode;
            if (b < iArr5.length) {
                this.mConsoleSetLst[4] = b;
                textView5.setText(iArr5[b]);
            }
        }
        byte b2 = m_stBasicInfo.byMileageUnit;
        TextView textView6 = (TextView) this.mView.findViewById(R.id.tvItemName5);
        if (textView6 != null && b2 >= 0) {
            String[] strArr = StrUnit;
            if (b2 < strArr.length) {
                this.mConsoleSetLst[5] = b2;
                textView6.setText(strArr[b2]);
            }
        }
        boolean z = m_stBasicInfo.bLightInfoOn;
        int[] iArr6 = StrOpenCloseList;
        WgtSetText(R.id.tvStatusItemName0, getString(iArr6[z ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName1, getString(iArr6[m_stBasicInfo.bPassengerairbagOn ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName2, getString(iArr6[m_stBasicInfo.bCarKeyOn ? 1 : 0]));
        WgtSetText(R.id.tvStatusItemName3, getString(m_stBasicInfo.bKeyVolOFF ? R.string.lbl_volume_half : R.string.lbl_volume_no_limit));
        WgtSetText(R.id.tvStatusItemName4, getString(m_stBasicInfo.bKeyMuteOn ? R.string.lbl_unmute : R.string.lbl_mute));
        WgtSetText(R.id.tvStatusItemName5, ((int) m_stBasicInfo.byPercentofEngineNotHot) + "%");
        WgtSetText(R.id.tvStatusItemName6, getString(m_stBasicInfo.bShowEngineNotHot ? R.string.lbl_show : R.string.lbl_do_not_show));
        WgtSetText(R.id.tvStatusItemName7, ((int) m_stBasicInfo.bySaveModeofTravelplan) + "");
        WgtSetText(R.id.tvStatusItemName8, ((int) m_stBasicInfo.bySaveModeofCarSpeep) + "");
        WgtSetText(R.id.tvStatusItemName9, getString(m_stBasicInfo.bLightAutoAjust ? R.string.lbl_auto : R.string.lbl_manual_operation));
        WgtSetText(R.id.tvItemNameAmbientLight, getString(iArr6[m_stBasicInfo.bAMbientLight ? 1 : 0]));
        byte b3 = m_stBasicInfo.byLanSet;
        String str = "简体中文";
        if (b3 == 14) {
            str = "Polska";
        } else if (b3 == 18) {
            str = "Sverige";
        } else if (b3 == 22) {
            str = "Portugal";
        } else if (b3 == 23) {
            str = "Portugal (Brazil)";
        } else if (b3 != 27) {
            if (b3 != 28) {
                switch (b3) {
                    case 2:
                        str = "English";
                        break;
                    case 3:
                        str = "American English";
                        break;
                    case 4:
                        str = "Deutsch";
                        break;
                    case 5:
                        str = "Italia";
                        break;
                    case 6:
                        str = "France";
                        break;
                    case 7:
                        str = "French (US version)";
                        break;
                    case 8:
                        str = "España";
                        break;
                    case 9:
                        str = "Spanish (US version)";
                        break;
                    case 10:
                        str = "Türkiye";
                        break;
                    case 11:
                        str = "русский";
                        break;
                    case 12:
                        str = "Nederlands";
                        break;
                }
            } else {
                str = "繁體中文";
            }
        }
        WgtSetText(R.id.TvLanguangeSet, str);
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
