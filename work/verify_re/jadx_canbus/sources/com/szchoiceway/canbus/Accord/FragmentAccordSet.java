package com.szchoiceway.canbus.Accord;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAccordSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentAccordSet";
    private static final int WHAT_CENTER_CONSOLE = 1;
    private static final int WHAT_FUEL_CONSUMPTION = 2;
    private static final String[] StrOutTempList = {"-3℃", "-2℃", "-1℃", "0℃", "+1℃", "+2℃", "+3℃"};
    private static final String[] StrMilSwitchList = {"与加油联动", "手动", "关闭点火开关时联动"};
    private static final String[] StrOpenCloseList = {"打开", "关闭"};
    private static final String[] StrTimeList0 = {"15秒", "30秒", "60秒"};
    private static final String[] StrTimeList1 = {"0秒", "15秒", "30秒", "60秒"};
    private static final String[] StrTimeList2 = {"30秒", "60秒", "90秒"};
    private static final String[] StrAutoLightList = {"最低", "低", "中等", "高", "最高"};
    private static final String[] StrKeyRemoteUnlock = {"驾驶员车门", "所有车门"};
    private static final String[] StrAutoDoorUnlock = {"打开驾驶室门时，所有车门解锁", "换挡至P挡时，所有车门解锁", "熄火时，所有车门解锁"};
    private static final String[] StrAutoDoorLock = {"车速感应", "P挡切换至非P挡", "关闭"};
    private static final String[] StrKeylessVolume = {"低", "高"};
    public static stYageSetInfo m_stCarSetStatus = new stYageSetInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int[] mConsoleSetLst = new int[14];
    public stYouhaolichengInfoIdx1 m_stYouhaolichengInfoIdx1 = new stYouhaolichengInfoIdx1();
    public stYouhaolichengInfoIdx2 m_stYouhaolichengInfoIdx2 = new stYouhaolichengInfoIdx2();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            char c;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            int i = msg.what;
            if (i == 1) {
                byte[] bArr = (byte[]) msg.obj;
                if (bArr == null || bArr.length < 2 || FragmentAccordSet.this.mView == null) {
                    return;
                }
                int i2 = (bArr[0] & 224) >> 5;
                TextView textView = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName0);
                if (textView == null || i2 < 0 || i2 >= FragmentAccordSet.StrOutTempList.length) {
                    c = 0;
                } else {
                    c = 0;
                    FragmentAccordSet.this.mConsoleSetLst[0] = i2;
                    textView.setText(FragmentAccordSet.StrOutTempList[i2]);
                }
                int i3 = (bArr[c] & 24) >> 3;
                TextView textView2 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName1);
                if (textView2 != null && i3 >= 0 && i3 < FragmentAccordSet.StrMilSwitchList.length) {
                    FragmentAccordSet.this.mConsoleSetLst[1] = i3;
                    textView2.setText(FragmentAccordSet.StrMilSwitchList[i3]);
                }
                int i4 = (bArr[0] & 6) >> 1;
                TextView textView3 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName2);
                if (textView3 != null && i4 >= 0 && i4 < FragmentAccordSet.StrMilSwitchList.length) {
                    FragmentAccordSet.this.mConsoleSetLst[2] = i4;
                    textView3.setText(FragmentAccordSet.StrMilSwitchList[i4]);
                }
                int i5 = bArr[0] & 1;
                TextView textView4 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName3);
                if (textView4 != null && i5 >= 0 && i5 < FragmentAccordSet.StrOpenCloseList.length) {
                    FragmentAccordSet.this.mConsoleSetLst[3] = i5;
                    textView4.setText(FragmentAccordSet.StrOpenCloseList[i5]);
                }
                int i6 = (bArr[0] & 192) >> 6;
                if (i6 > 0) {
                    i6--;
                }
                TextView textView5 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName6);
                if (textView5 != null && i6 >= 0 && i6 < FragmentAccordSet.StrTimeList0.length) {
                    FragmentAccordSet.this.mConsoleSetLst[6] = i6;
                    textView5.setText(FragmentAccordSet.StrTimeList0[i6]);
                }
                int i7 = (bArr[0] & 48) >> 4;
                TextView textView6 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName7);
                if (textView6 != null && i7 >= 0 && i7 < FragmentAccordSet.StrTimeList0.length) {
                    FragmentAccordSet.this.mConsoleSetLst[7] = i7;
                    textView6.setText(FragmentAccordSet.StrTimeList0[i7]);
                }
                int i8 = (bArr[0] & 8) >> 3;
                TextView textView7 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName9);
                if (textView7 != null && i8 >= 0 && i8 < FragmentAccordSet.StrOpenCloseList.length) {
                    FragmentAccordSet.this.mConsoleSetLst[9] = i8;
                    textView7.setText(FragmentAccordSet.StrOpenCloseList[i8]);
                }
                int i9 = (bArr[0] & 6) >> 1;
                TextView textView8 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvItemName11);
                if (textView8 == null || i9 < 0 || i9 >= FragmentAccordSet.StrTimeList2.length) {
                    return;
                }
                FragmentAccordSet.this.mConsoleSetLst[11] = i9;
                textView8.setText(FragmentAccordSet.StrTimeList2[i9]);
                return;
            }
            if (i != 2) {
                if (i != 4096) {
                    return;
                }
                FragmentAccordSet.this.GetstYouhaolichengInfoIdx1();
                FragmentAccordSet.this.GetstYouhaolichengInfoIdx2();
                FragmentAccordSet.this.GetstYageSetInfo();
                FragmentAccordSet.this.OnRefreshCarSetInofo();
                return;
            }
            byte[] bArr2 = (byte[]) msg.obj;
            if (bArr2 == null || bArr2.length < 9) {
                return;
            }
            int i10 = (((bArr2[0] & 255) << 8) | (bArr2[1] & 255)) & SupportMenu.USER_MASK;
            String str7 = " mpg";
            String str8 = "";
            if ((i10 & 32768) > 0) {
                int i11 = (i10 & 24576) >> 13;
                if (i11 == 3) {
                    str2 = " L/100KM";
                } else {
                    str2 = i11 == 1 ? " mpg" : " KM/L";
                }
                int i12 = i10 & 1023;
                str = i12 == 1023 ? "--.-" : String.format("%.1f", Float.valueOf(i12 / 10.0f));
            } else {
                str = "";
                str2 = str;
            }
            TextView textView9 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvConsumtioninfor0);
            if (textView9 != null) {
                textView9.setText(str + str2);
            }
            int i13 = (((bArr2[2] & 255) << 8) | (bArr2[3] & 255)) & SupportMenu.USER_MASK;
            if ((i13 & 32768) > 0) {
                int i14 = (i13 & 24576) >> 13;
                if (i14 == 3) {
                    str4 = " L/100KM";
                } else {
                    str4 = i14 == 1 ? " mpg" : " KM/L";
                }
                int i15 = i13 & 1023;
                str3 = i15 == 1023 ? "--.-" : String.format("%.1f", Float.valueOf(i15 / 10.0f));
            } else {
                str3 = "";
                str4 = str3;
            }
            TextView textView10 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvConsumtioninfor1);
            if (textView10 != null) {
                textView10.setText(str3 + str4);
            }
            int i16 = (((bArr2[4] & 255) << 8) | (bArr2[5] & 255)) & SupportMenu.USER_MASK;
            if ((i16 & 32768) > 0) {
                str6 = (i16 & 16384) > 0 ? " Mile" : " KM";
                int i17 = i16 & 2047;
                str5 = i17 == 2047 ? "--.-" : "" + i17;
            } else {
                str5 = "";
                str6 = str5;
            }
            TextView textView11 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvConsumtioninfor2);
            if (textView11 != null) {
                textView11.setText(str5 + str6);
            }
            int i18 = bArr2[6] & 255;
            if ((i18 & 128) > 0) {
                int i19 = (i18 & 96) >> 5;
                if (i19 == 3) {
                    str7 = " L/100KM";
                } else if (i19 != 1) {
                    str7 = " KM/L";
                }
                str8 = "" + (i18 & 31);
            } else {
                str7 = "";
            }
            TextView textView12 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvConsumtioninfor3);
            if (textView12 != null) {
                textView12.setText(str8 + str7);
            }
            int i20 = ((bArr2[8] & 255) | ((bArr2[7] & 255) << 8)) & SupportMenu.USER_MASK;
            String str9 = (i20 & 32768) > 0 ? " Mile" : " KM";
            int i21 = i20 & 2047;
            String str10 = i21 != 2047 ? String.format("%.1f", Float.valueOf(i21 / 10.0f)) : "--.-";
            TextView textView13 = (TextView) FragmentAccordSet.this.mView.findViewById(R.id.tvConsumtioninfor4);
            if (textView13 != null) {
                textView13.setText(str10 + str9);
            }
        }
    };
    protected Toast mTip = null;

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
        sendQToCan((byte) 51, (byte) 1);
        sendQToCan((byte) 51, (byte) 2);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentAccordSet.TAG, "Thread run");
                    FragmentAccordSet.this.SendCmdLstToCanbus(new byte[]{-112, 2, 50, 0});
                    FragmentAccordSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 18 && (this.mCarType == 9 || this.mCarType == 13 || this.mCarType == 10)) {
            this.mView = inflater.inflate(R.layout.fragment_yage_console_item_td, (ViewGroup) null, false);
        } else if (this.mCarType == 10) {
            this.mView = inflater.inflate(R.layout.fragment_yage_console_item_lo, (ViewGroup) null, false);
        } else if (this.mCarType == 13 || this.mCarType == 9 || this.mCarType == 58) {
            this.mView = inflater.inflate(R.layout.fragment_yage_console_item, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnChangePrev0, R.id.btnChangePrev1, R.id.btnChangePrev2, R.id.btnChangePrev3, R.id.btnChangePrev4, R.id.btnChangePrev5, R.id.btnChangePrev6, R.id.btnChangePrev7, R.id.btnChangePrev8, R.id.btnChangePrev9, R.id.btnChangePrev10, R.id.btnChangePrev11, R.id.btnChangePrev12, R.id.btnChangePrev13, R.id.btnChangeNext0, R.id.btnChangeNext1, R.id.btnChangeNext2, R.id.btnChangeNext3, R.id.btnChangeNext4, R.id.btnChangeNext5, R.id.btnChangeNext6, R.id.btnChangeNext7, R.id.btnChangeNext8, R.id.btnChangeNext9, R.id.btnChangeNext10, R.id.btnChangeNext11, R.id.btnChangeNext12, R.id.btnChangeNext13, R.id.btnTpmsCalibration, R.id.btnFactoryReset, R.id.btnMaintenanceReset, R.id.btnChangePrev18, R.id.btnChangeNext18, R.id.btnPrevHeadUpWarning, R.id.btnNextHeadUpWarning, R.id.btnPrevTrafficSystem, R.id.btnNextTrafficSystem, R.id.btnPrevDriverAttentionMonitor, R.id.btnNextDriverAttentionMonitor, R.id.btnPrevReverseStorageMode, R.id.btnNextReverseStorageMode, R.id.btnPrevFrontViewAfterBackCarExit, R.id.btnNextFrontViewAfterBackCarExit, R.id.btnPrevLaneKeepAssistStopped, R.id.btnNextLaneKeepAssistStopped, R.id.btnPrevMoveUpdownSeatPosition, R.id.btnNextMoveUpdownSeatPosition, R.id.btnPrevLaneDeviationsuppressionSystem, R.id.btnNextLaneDeviationsuppressionSystem, R.id.btnPrevSmartEntrytoneVolume, R.id.btnNextSmartEntrytoneVolume, R.id.btnPrevSmartEntrytone, R.id.btnNextSmartEntrytone, R.id.btnReverseTonePrev, R.id.btnReverseToneNext, R.id.btnPrevFrontWarningDistance, R.id.btnNextFrontWarningDistance, R.id.btnPrevACCFrontAscertainTone, R.id.btnNextACCFrontAscertainTone, R.id.btnPrevDrivestyle, R.id.btnNextDrivestyle, R.id.btnPrevAutoInCarLightSensitivity, R.id.btnNextAutoInCarLightSensitivity, R.id.btnPrevAutoHeadlightOnWithWiperOn, R.id.btnNextAutoHeadlightOnWithWiperOn, R.id.btnPrevRemoteStartSystem, R.id.btnNextRemoteStartSystem, R.id.btnPrevWalkAwayAutoLock, R.id.btnNextWalkAwayAutoLock, R.id.btnPrevLanguage, R.id.btnNextLanguage};
        for (int i = 0; i < 71; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        updateDisplayText();
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    void updateDisplayText() {
        String[] strArr = StrMilSwitchList;
        strArr[0] = ((Object) getText(R.string.lbl_link_with_refueling)) + "";
        strArr[1] = ((Object) getText(R.string.lbl_link_with_lighter)) + "";
        strArr[2] = ((Object) getText(R.string.lbl_manual_operation)) + "";
        if (this.mCarType == 337) {
            String[] strArr2 = StrOpenCloseList;
            strArr2[1] = ((Object) getText(R.string.lb_on)) + "";
            strArr2[0] = ((Object) getText(R.string.lb_off)) + "";
        } else {
            String[] strArr3 = StrOpenCloseList;
            strArr3[0] = ((Object) getText(R.string.lb_on)) + "";
            strArr3[1] = ((Object) getText(R.string.lb_off)) + "";
        }
        String[] strArr4 = StrTimeList0;
        strArr4[0] = "15" + ((Object) getText(R.string.lbl_second));
        strArr4[1] = "30" + ((Object) getText(R.string.lbl_second));
        strArr4[2] = "60" + ((Object) getText(R.string.lbl_second));
        String[] strArr5 = StrTimeList1;
        strArr5[0] = AtmosphereMainActivity.FRAGMENT_COLOR_PAGE + ((Object) getText(R.string.lbl_second));
        strArr5[1] = "15" + ((Object) getText(R.string.lbl_second));
        strArr5[2] = "30" + ((Object) getText(R.string.lbl_second));
        strArr5[3] = "60" + ((Object) getText(R.string.lbl_second));
        String[] strArr6 = StrTimeList2;
        strArr6[0] = "30" + ((Object) getText(R.string.lbl_second));
        strArr6[1] = "60" + ((Object) getText(R.string.lbl_second));
        strArr6[2] = "90" + ((Object) getText(R.string.lbl_second));
        String[] strArr7 = StrAutoLightList;
        strArr7[0] = ((Object) getText(R.string.lbl_lowest)) + "";
        strArr7[1] = ((Object) getText(R.string.lbl_low)) + "";
        strArr7[2] = ((Object) getText(R.string.lbl_medium)) + "";
        strArr7[3] = ((Object) getText(R.string.lbl_hi)) + "";
        strArr7[4] = ((Object) getText(R.string.lbl_most)) + "";
        String[] strArr8 = StrKeyRemoteUnlock;
        strArr8[0] = ((Object) getText(R.string.lbl_drivers_door)) + "";
        strArr8[1] = ((Object) getText(R.string.lb_all_doors)) + "";
        String[] strArr9 = StrAutoDoorUnlock;
        strArr9[0] = ((Object) getText(R.string.lbl_opening_drivers_door)) + "";
        strArr9[1] = ((Object) getText(R.string.lbl_shift_to_p)) + "";
        strArr9[2] = ((Object) getText(R.string.lbl_flameout)) + "";
        String[] strArr10 = StrAutoDoorLock;
        strArr10[0] = ((Object) getText(R.string.lbl_carspeed_indication)) + "";
        strArr10[1] = ((Object) getText(R.string.lbl_shift_p_to_non_p)) + "";
        strArr10[2] = ((Object) getText(R.string.lb_off)) + "";
        String[] strArr11 = StrKeylessVolume;
        strArr11[0] = ((Object) getText(R.string.lbl_lo)) + "";
        strArr11[1] = ((Object) getText(R.string.lbl_hi)) + "";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnChangeNext0 /* -1609954983 */:
                int[] iArr = this.mConsoleSetLst;
                if (iArr[0] < 6) {
                    iArr[0] = iArr[0] + 1;
                } else {
                    iArr[0] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(0, (byte) 1, StrOutTempList[this.mConsoleSetLst[0]]);
                } else {
                    setConsolItemInfor(0, (byte) 0, StrOutTempList[this.mConsoleSetLst[0]]);
                }
                break;
            case R.id.btnChangeNext1 /* -1609954982 */:
                int[] iArr2 = this.mConsoleSetLst;
                if (iArr2[1] < 2) {
                    iArr2[1] = iArr2[1] + 1;
                } else {
                    iArr2[1] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(1, (byte) 1, StrMilSwitchList[this.mConsoleSetLst[1]]);
                } else {
                    setConsolItemInfor(1, (byte) 2, StrMilSwitchList[this.mConsoleSetLst[1]]);
                }
                break;
            case R.id.btnChangeNext10 /* -1609954981 */:
                int[] iArr3 = this.mConsoleSetLst;
                if (iArr3[10] == 0) {
                    iArr3[10] = 1;
                } else {
                    iArr3[10] = 0;
                }
                setConsolItemInfor(10, (byte) 9, StrKeyRemoteUnlock[iArr3[10]]);
                break;
            case R.id.btnChangeNext11 /* -1609954980 */:
                int[] iArr4 = this.mConsoleSetLst;
                if (iArr4[11] < 0) {
                    iArr4[11] = 2;
                } else if (iArr4[11] == 2) {
                    iArr4[11] = 0;
                } else {
                    iArr4[11] = iArr4[11] + 1;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(11, (byte) 3, StrTimeList2[this.mConsoleSetLst[11]]);
                } else {
                    setConsolItemInfor(11, (byte) 11, StrTimeList2[this.mConsoleSetLst[11]]);
                }
                break;
            case R.id.btnChangeNext12 /* -1609954979 */:
                int[] iArr5 = this.mConsoleSetLst;
                if (iArr5[12] < 2) {
                    iArr5[12] = iArr5[12] + 1;
                } else {
                    iArr5[12] = 0;
                }
                setConsolItemInfor(12, (byte) 8, StrAutoDoorUnlock[iArr5[12]]);
                break;
            case R.id.btnChangeNext13 /* -1609954978 */:
                int[] iArr6 = this.mConsoleSetLst;
                if (iArr6[13] < 2) {
                    iArr6[13] = iArr6[13] + 1;
                } else {
                    iArr6[13] = 0;
                }
                setConsolItemInfor(13, (byte) 7, StrAutoDoorLock[iArr6[13]]);
                break;
            case R.id.btnChangeNext18 /* -1609954973 */:
                byte[] bArr = {-58, 2, 18, 0};
                m_stCarSetStatus.iAdjustAlarmVolume++;
                if (m_stCarSetStatus.iAdjustAlarmVolume < 0) {
                    m_stCarSetStatus.iAdjustAlarmVolume = 0;
                } else if (m_stCarSetStatus.iAdjustAlarmVolume > 2) {
                    m_stCarSetStatus.iAdjustAlarmVolume = 2;
                }
                bArr[3] = (byte) m_stCarSetStatus.iAdjustAlarmVolume;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNext2 /* -1609954971 */:
                int[] iArr7 = this.mConsoleSetLst;
                if (iArr7[2] < 2) {
                    iArr7[2] = iArr7[2] + 1;
                } else {
                    iArr7[2] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(2, (byte) 2, StrMilSwitchList[this.mConsoleSetLst[2]]);
                } else {
                    setConsolItemInfor(2, (byte) 3, StrMilSwitchList[this.mConsoleSetLst[2]]);
                }
                break;
            case R.id.btnChangeNext3 /* -1609954960 */:
                int[] iArr8 = this.mConsoleSetLst;
                if (iArr8[3] == 0) {
                    iArr8[3] = 1;
                } else {
                    iArr8[3] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(3, (byte) 3, StrOpenCloseList[this.mConsoleSetLst[3]]);
                } else {
                    setConsolItemInfor(3, (byte) 1, StrOpenCloseList[this.mConsoleSetLst[3]]);
                }
                break;
            case R.id.btnChangeNext4 /* -1609954951 */:
                int[] iArr9 = this.mConsoleSetLst;
                if (iArr9[4] == 0) {
                    iArr9[4] = 1;
                } else {
                    iArr9[4] = 0;
                }
                setConsolItemInfor(4, (byte) 12, StrKeylessVolume[iArr9[4]]);
                break;
            case R.id.btnChangeNext5 /* -1609954950 */:
                int[] iArr10 = this.mConsoleSetLst;
                if (iArr10[5] == 0) {
                    iArr10[5] = 1;
                } else {
                    iArr10[5] = 0;
                }
                setConsolItemInfor(5, (byte) 13, StrOpenCloseList[iArr10[5]]);
                break;
            case R.id.btnChangeNext6 /* -1609954949 */:
                int[] iArr11 = this.mConsoleSetLst;
                if (iArr11[6] < 2) {
                    iArr11[6] = iArr11[6] + 1;
                } else {
                    iArr11[6] = 0;
                }
                setConsolItemInfor(6, (byte) 4, StrTimeList0[iArr11[6]]);
                break;
            case R.id.btnChangeNext7 /* -1609954948 */:
                int[] iArr12 = this.mConsoleSetLst;
                if (iArr12[7] < 3) {
                    iArr12[7] = iArr12[7] + 1;
                } else {
                    iArr12[7] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(7, (byte) 2, StrTimeList1[this.mConsoleSetLst[7]]);
                } else {
                    setConsolItemInfor(7, (byte) 5, StrTimeList1[this.mConsoleSetLst[7]]);
                }
                break;
            case R.id.btnChangeNext8 /* -1609954947 */:
                int[] iArr13 = this.mConsoleSetLst;
                if (iArr13[8] < 4) {
                    iArr13[8] = iArr13[8] + 1;
                } else {
                    iArr13[8] = 0;
                }
                setConsolItemInfor(8, (byte) 6, StrAutoLightList[iArr13[8]]);
                break;
            case R.id.btnChangeNext9 /* -1609954946 */:
                int[] iArr14 = this.mConsoleSetLst;
                if (iArr14[9] == 0) {
                    iArr14[9] = 1;
                } else {
                    iArr14[9] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(9, (byte) 4, StrOpenCloseList[this.mConsoleSetLst[9]]);
                } else {
                    setConsolItemInfor(9, (byte) 10, StrOpenCloseList[this.mConsoleSetLst[9]]);
                }
                break;
            case R.id.btnChangePrev0 /* -1609954928 */:
                int[] iArr15 = this.mConsoleSetLst;
                if (iArr15[0] > 0) {
                    iArr15[0] = iArr15[0] - 1;
                } else {
                    iArr15[0] = 6;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(0, (byte) 1, StrOutTempList[this.mConsoleSetLst[0]]);
                } else {
                    setConsolItemInfor(0, (byte) 0, StrOutTempList[this.mConsoleSetLst[0]]);
                }
                break;
            case R.id.btnChangePrev1 /* -1609954927 */:
                int[] iArr16 = this.mConsoleSetLst;
                if (iArr16[1] > 0) {
                    iArr16[1] = iArr16[1] - 1;
                } else {
                    iArr16[1] = 2;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(1, (byte) 1, StrMilSwitchList[this.mConsoleSetLst[1]]);
                } else {
                    setConsolItemInfor(1, (byte) 2, StrMilSwitchList[this.mConsoleSetLst[1]]);
                }
                break;
            case R.id.btnChangePrev10 /* -1609954926 */:
                int[] iArr17 = this.mConsoleSetLst;
                if (iArr17[10] == 0) {
                    iArr17[10] = 1;
                } else {
                    iArr17[10] = 0;
                }
                setConsolItemInfor(10, (byte) 9, StrKeyRemoteUnlock[iArr17[10]]);
                break;
            case R.id.btnChangePrev11 /* -1609954925 */:
                int[] iArr18 = this.mConsoleSetLst;
                if (iArr18[11] < 0 || iArr18[11] == 0) {
                    iArr18[11] = 2;
                } else {
                    iArr18[11] = iArr18[11] - 1;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(11, (byte) 3, StrTimeList2[this.mConsoleSetLst[11]]);
                } else {
                    setConsolItemInfor(11, (byte) 11, StrTimeList2[this.mConsoleSetLst[11]]);
                }
                break;
            case R.id.btnChangePrev12 /* -1609954924 */:
                int[] iArr19 = this.mConsoleSetLst;
                if (iArr19[12] > 0) {
                    iArr19[12] = iArr19[12] - 1;
                } else {
                    iArr19[12] = 2;
                }
                setConsolItemInfor(12, (byte) 8, StrAutoDoorUnlock[iArr19[12]]);
                break;
            case R.id.btnChangePrev13 /* -1609954923 */:
                int[] iArr20 = this.mConsoleSetLst;
                if (iArr20[13] > 0) {
                    iArr20[13] = iArr20[13] - 1;
                } else {
                    iArr20[13] = 2;
                }
                setConsolItemInfor(13, (byte) 7, StrAutoDoorLock[iArr20[13]]);
                break;
            case R.id.btnChangePrev18 /* -1609954918 */:
                byte[] bArr2 = {-58, 2, 18, 0};
                m_stCarSetStatus.iAdjustAlarmVolume--;
                if (m_stCarSetStatus.iAdjustAlarmVolume < 0) {
                    m_stCarSetStatus.iAdjustAlarmVolume = 0;
                } else if (m_stCarSetStatus.iAdjustAlarmVolume > 2) {
                    m_stCarSetStatus.iAdjustAlarmVolume = 2;
                }
                bArr2[3] = (byte) m_stCarSetStatus.iAdjustAlarmVolume;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.btnChangePrev2 /* -1609954916 */:
                int[] iArr21 = this.mConsoleSetLst;
                if (iArr21[2] > 0) {
                    iArr21[2] = iArr21[2] - 1;
                } else {
                    iArr21[2] = 2;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(2, (byte) 2, StrMilSwitchList[this.mConsoleSetLst[2]]);
                } else {
                    setConsolItemInfor(2, (byte) 3, StrMilSwitchList[this.mConsoleSetLst[2]]);
                }
                break;
            case R.id.btnChangePrev3 /* -1609954905 */:
                int[] iArr22 = this.mConsoleSetLst;
                if (iArr22[3] == 0) {
                    iArr22[3] = 1;
                } else {
                    iArr22[3] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(3, (byte) 3, StrOpenCloseList[this.mConsoleSetLst[3]]);
                } else {
                    setConsolItemInfor(3, (byte) 1, StrOpenCloseList[this.mConsoleSetLst[3]]);
                }
                break;
            case R.id.btnChangePrev4 /* -1609954896 */:
                int[] iArr23 = this.mConsoleSetLst;
                if (iArr23[4] == 0) {
                    iArr23[4] = 1;
                } else {
                    iArr23[4] = 0;
                }
                setConsolItemInfor(4, (byte) 12, StrKeylessVolume[iArr23[4]]);
                break;
            case R.id.btnChangePrev5 /* -1609954895 */:
                int[] iArr24 = this.mConsoleSetLst;
                if (iArr24[5] == 0) {
                    iArr24[5] = 1;
                } else {
                    iArr24[5] = 0;
                }
                setConsolItemInfor(5, (byte) 13, StrOpenCloseList[iArr24[5]]);
                break;
            case R.id.btnChangePrev6 /* -1609954894 */:
                int[] iArr25 = this.mConsoleSetLst;
                if (iArr25[6] < 0 || iArr25[6] == 0) {
                    iArr25[6] = 2;
                } else {
                    iArr25[6] = iArr25[6] - 1;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(6, (byte) 1, StrTimeList0[this.mConsoleSetLst[6]]);
                } else {
                    setConsolItemInfor(6, (byte) 4, StrTimeList0[this.mConsoleSetLst[6]]);
                }
                break;
            case R.id.btnChangePrev7 /* -1609954893 */:
                int[] iArr26 = this.mConsoleSetLst;
                if (iArr26[7] > 0) {
                    iArr26[7] = iArr26[7] - 1;
                } else {
                    iArr26[7] = 3;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(7, (byte) 2, StrTimeList1[this.mConsoleSetLst[7]]);
                } else {
                    setConsolItemInfor(7, (byte) 5, StrTimeList1[this.mConsoleSetLst[7]]);
                }
                break;
            case R.id.btnChangePrev8 /* -1609954892 */:
                int[] iArr27 = this.mConsoleSetLst;
                if (iArr27[8] > 0) {
                    iArr27[8] = iArr27[8] - 1;
                } else {
                    iArr27[8] = 4;
                }
                setConsolItemInfor(8, (byte) 6, StrAutoLightList[iArr27[8]]);
                break;
            case R.id.btnChangePrev9 /* -1609954891 */:
                int[] iArr28 = this.mConsoleSetLst;
                if (iArr28[9] == 0) {
                    iArr28[9] = 1;
                } else {
                    iArr28[9] = 0;
                }
                if (this.mCarType == 58) {
                    setConsolItemInfor(9, (byte) 4, StrOpenCloseList[this.mConsoleSetLst[9]]);
                } else {
                    setConsolItemInfor(9, (byte) 10, StrOpenCloseList[this.mConsoleSetLst[9]]);
                }
                break;
            case R.id.btnFactoryReset /* -1609954821 */:
                if (this.mCarType == 58) {
                    SendCmdLstToCanbus_daojun(new byte[]{110, 2, 3, 0});
                } else {
                    sendConsoleCmd((byte) 15, (byte) 0);
                }
                break;
            case R.id.btnMaintenanceReset /* -1609954714 */:
                sendConsoleCmd((byte) 14, (byte) 0);
                break;
            case R.id.btnNextACCFrontAscertainTone /* -1609954685 */:
            case R.id.btnPrevACCFrontAscertainTone /* -1609954594 */:
                stYageSetInfo styagesetinfo = m_stCarSetStatus;
                styagesetinfo.bACCFrontAscertainTone = !styagesetinfo.bACCFrontAscertainTone;
                byte[] bArr3 = {-58, 2, 32, 0};
                bArr3[3] = m_stCarSetStatus.bACCFrontAscertainTone ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.btnNextAutoHeadlightOnWithWiperOn /* -1609954681 */:
            case R.id.btnPrevAutoHeadlightOnWithWiperOn /* -1609954590 */:
                stYageSetInfo styagesetinfo2 = m_stCarSetStatus;
                styagesetinfo2.bAutoHeadlightOnWithWiperOn = !styagesetinfo2.bAutoHeadlightOnWithWiperOn;
                byte[] bArr4 = {-58, 2, 28, 0};
                bArr4[3] = m_stCarSetStatus.bAutoHeadlightOnWithWiperOn ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.btnNextAutoInCarLightSensitivity /* -1609954680 */:
                int i = m_stCarSetStatus.iAutoInteriorIlluminationSensitivity + 1;
                if (i > 4) {
                    i = 4;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 27, (byte) i});
                break;
            case R.id.btnNextDriverAttentionMonitor /* -1609954677 */:
                int i2 = m_stCarSetStatus.iDriverAttentionMonitor + 1;
                if (i2 > 2) {
                    i2 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 41, (byte) i2});
                break;
            case R.id.btnNextDrivestyle /* -1609954676 */:
            case R.id.btnPrevDrivestyle /* -1609954585 */:
                stYageSetInfo styagesetinfo3 = m_stCarSetStatus;
                styagesetinfo3.bDrivestyle = !styagesetinfo3.bDrivestyle;
                byte[] bArr5 = {-58, 2, 39, 0};
                bArr5[3] = m_stCarSetStatus.bDrivestyle ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.btnNextFrontViewAfterBackCarExit /* -1609954672 */:
            case R.id.btnPrevFrontViewAfterBackCarExit /* -1609954581 */:
                stYageSetInfo styagesetinfo4 = m_stCarSetStatus;
                styagesetinfo4.bFrontViewAfterBackCarExit = !styagesetinfo4.bFrontViewAfterBackCarExit;
                byte[] bArr6 = {-58, 2, 52, 0};
                bArr6[3] = m_stCarSetStatus.bFrontViewAfterBackCarExit ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.btnNextFrontWarningDistance /* -1609954669 */:
                int i3 = m_stCarSetStatus.iSetFrontWarningDistance + 1;
                if (i3 > 2) {
                    i3 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 31, (byte) i3});
                break;
            case R.id.btnNextHeadUpWarning /* -1609954668 */:
            case R.id.btnPrevHeadUpWarning /* -1609954577 */:
                stYageSetInfo styagesetinfo5 = m_stCarSetStatus;
                styagesetinfo5.bHeadUpWarning = !styagesetinfo5.bHeadUpWarning;
                byte[] bArr7 = {-58, 2, 44, 0};
                bArr7[3] = m_stCarSetStatus.bHeadUpWarning ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.btnNextLaneDeviationsuppressionSystem /* -1609954666 */:
                int i4 = m_stCarSetStatus.iLaneDeviationsuppressionSystem + 1;
                if (i4 > 3) {
                    i4 = 3;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 48, (byte) i4});
                break;
            case R.id.btnNextLaneKeepAssistStopped /* -1609954665 */:
            case R.id.btnPrevLaneKeepAssistStopped /* -1609954574 */:
                stYageSetInfo styagesetinfo6 = m_stCarSetStatus;
                styagesetinfo6.bLaneKeepAssistSystemTemporarilyStopped = !styagesetinfo6.bLaneKeepAssistSystemTemporarilyStopped;
                byte[] bArr8 = {-58, 2, 47, 0};
                bArr8[3] = m_stCarSetStatus.bLaneKeepAssistSystemTemporarilyStopped ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.btnNextLanguage /* -1609954664 */:
            case R.id.btnPrevLanguage /* -1609954573 */:
                byte[] bArr9 = {-58, 2, 85, 0};
                if (m_stCarSetStatus.iLanIdx == 1) {
                    bArr9[3] = 0;
                    m_stCarSetStatus.iLanIdx = 0;
                } else {
                    bArr9[3] = 1;
                    m_stCarSetStatus.iLanIdx = 1;
                }
                SendCmdLstToCanbus(bArr9);
                OnRefreshCarSetInofo();
                break;
            case R.id.btnNextMoveUpdownSeatPosition /* -1609954663 */:
            case R.id.btnPrevMoveUpdownSeatPosition /* -1609954572 */:
                stYageSetInfo styagesetinfo7 = m_stCarSetStatus;
                styagesetinfo7.bMoveUpdownSeatPosition = !styagesetinfo7.bMoveUpdownSeatPosition;
                byte[] bArr10 = {-58, 2, 49, 0};
                bArr10[3] = m_stCarSetStatus.bMoveUpdownSeatPosition ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr10);
                break;
            case R.id.btnNextRemoteStartSystem /* -1609954661 */:
            case R.id.btnPrevRemoteStartSystem /* -1609954570 */:
                stYageSetInfo styagesetinfo8 = m_stCarSetStatus;
                styagesetinfo8.bRemoteStartSystemOnOff = !styagesetinfo8.bRemoteStartSystemOnOff;
                byte[] bArr11 = {-58, 2, 24, 0};
                bArr11[3] = m_stCarSetStatus.bRemoteStartSystemOnOff ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr11);
                break;
            case R.id.btnNextReverseStorageMode /* -1609954660 */:
            case R.id.btnPrevReverseStorageMode /* -1609954569 */:
                stYageSetInfo styagesetinfo9 = m_stCarSetStatus;
                styagesetinfo9.bReverseStorageMode = !styagesetinfo9.bReverseStorageMode;
                byte[] bArr12 = {-58, 2, 53, 0};
                bArr12[3] = m_stCarSetStatus.bReverseStorageMode ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr12);
                break;
            case R.id.btnNextSmartEntrytone /* -1609954657 */:
            case R.id.btnPrevSmartEntrytone /* -1609954566 */:
                stYageSetInfo styagesetinfo10 = m_stCarSetStatus;
                styagesetinfo10.bSmartEntrytone = !styagesetinfo10.bSmartEntrytone;
                byte[] bArr13 = {-58, 2, 51, 0};
                bArr13[3] = m_stCarSetStatus.bSmartEntrytone ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr13);
                break;
            case R.id.btnNextSmartEntrytoneVolume /* -1609954656 */:
            case R.id.btnPrevSmartEntrytoneVolume /* -1609954565 */:
                stYageSetInfo styagesetinfo11 = m_stCarSetStatus;
                styagesetinfo11.bSmartEntrytoneVolume = !styagesetinfo11.bSmartEntrytoneVolume;
                byte[] bArr14 = {-58, 2, 50, 0};
                bArr14[3] = m_stCarSetStatus.bSmartEntrytoneVolume ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr14);
                break;
            case R.id.btnNextTrafficSystem /* -1609954649 */:
            case R.id.btnPrevTrafficSystem /* -1609954558 */:
                stYageSetInfo styagesetinfo12 = m_stCarSetStatus;
                styagesetinfo12.bTrafficSignRecognitionSystem = !styagesetinfo12.bTrafficSignRecognitionSystem;
                byte[] bArr15 = {-58, 2, 45, 0};
                bArr15[3] = m_stCarSetStatus.bTrafficSignRecognitionSystem ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr15);
                break;
            case R.id.btnNextWalkAwayAutoLock /* -1609954648 */:
            case R.id.btnPrevWalkAwayAutoLock /* -1609954557 */:
                stYageSetInfo styagesetinfo13 = m_stCarSetStatus;
                styagesetinfo13.bWalkAwayAutoLock = !styagesetinfo13.bWalkAwayAutoLock;
                byte[] bArr16 = {-58, 2, 23, 0};
                bArr16[3] = m_stCarSetStatus.bWalkAwayAutoLock ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr16);
                break;
            case R.id.btnPrevAutoInCarLightSensitivity /* -1609954589 */:
                int i5 = m_stCarSetStatus.iAutoInteriorIlluminationSensitivity - 1;
                if (i5 < 0) {
                    i5 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 27, (byte) i5});
                break;
            case R.id.btnPrevDriverAttentionMonitor /* -1609954586 */:
                int i6 = m_stCarSetStatus.iDriverAttentionMonitor - 1;
                if (i6 < 0) {
                    i6 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 41, (byte) i6});
                break;
            case R.id.btnPrevFrontWarningDistance /* -1609954578 */:
                int i7 = m_stCarSetStatus.iSetFrontWarningDistance - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 31, (byte) i7});
                break;
            case R.id.btnPrevLaneDeviationsuppressionSystem /* -1609954575 */:
                int i8 = m_stCarSetStatus.iLaneDeviationsuppressionSystem - 1;
                if (i8 < 0) {
                    i8 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 48, (byte) i8});
                break;
            case R.id.btnReverseToneNext /* -1609954489 */:
            case R.id.btnReverseTonePrev /* -1609954488 */:
                stYageSetInfo styagesetinfo14 = m_stCarSetStatus;
                styagesetinfo14.bReversetone = !styagesetinfo14.bReversetone;
                byte[] bArr17 = {-58, 2, 36, 0};
                bArr17[3] = m_stCarSetStatus.bReversetone ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr17);
                break;
            case R.id.btnTpmsCalibration /* -1609954401 */:
                sendConsoleCmd((byte) 17, (byte) 0);
                showTipString(R.string.lbl_is_the_calibration);
                break;
        }
    }

    private void setConsolItemInfor(int itemIdx, byte cmd, String str) {
        if (this.mCarType != 58) {
            sendConsoleCmd(cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 0) {
            sendConsoleCmd_daojun((byte) 109, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 1) {
            sendConsoleCmd_daojun((byte) 122, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 2) {
            sendConsoleCmd_daojun((byte) 106, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 3) {
            sendConsoleCmd_daojun((byte) 106, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 6) {
            sendConsoleCmd_daojun((byte) 108, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
            return;
        }
        if (itemIdx == 7) {
            sendConsoleCmd_daojun((byte) 108, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
        } else if (itemIdx == 9) {
            sendConsoleCmd_daojun((byte) 106, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
        } else {
            if (itemIdx != 11) {
                return;
            }
            sendConsoleCmd_daojun((byte) 106, cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstYouhaolichengInfoIdx1() {
        this.m_stYouhaolichengInfoIdx1 = YageCan.GetstYouhaolichengInfoIdx1();
    }

    public void GetstYouhaolichengInfoIdx2() {
        this.m_stYouhaolichengInfoIdx2 = YageCan.GetstYouhaolichengInfoIdx2();
    }

    public void GetstYageSetInfo() {
        m_stCarSetStatus = YageCan.GetstYageSetInfo();
    }

    public void sendConsoleCmd(byte cmd, byte val) {
        if (this.mCarType == 58) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{-58, 2, cmd, val});
    }

    public void sendConsoleCmd_daojun(byte ItemCmd, byte cmd, byte val) {
        byte[] bArr = new byte[4];
        bArr[0] = ItemCmd;
        bArr[1] = 2;
        bArr[2] = cmd;
        if (ItemCmd == 106 && cmd == 3) {
            bArr[3] = (byte) (val + 1);
        } else {
            bArr[3] = val;
        }
        SendCmdLstToCanbus_daojun(bArr);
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
        getContext().sendBroadcast(intent);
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
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendCmdLstToCanbus_daojun(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 3;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        for (int i = 0; i < czData.length; i++) {
            bArr[i + 2] = czData[i];
        }
        byte b = 0;
        for (int i2 = 2; i2 < czData.length + 2; i2++) {
            b = (byte) (b + bArr[i2]);
        }
        bArr[czData.length + 2] = (byte) ((b - 1) & 255);
        Log.i(TAG, "SendCmdLstToCanbus_daojun: " + EventUtils.bytesToHexString(bArr));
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

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        String str8 = TAG;
        Log.i(str8, "****OnRefreshCarSetInofo****");
        String str9 = this.m_stYouhaolichengInfoIdx1.byJishiYouHao + "";
        int i = this.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei;
        if (i == 0) {
            str9 = this.m_stYouhaolichengInfoIdx1.byJishiYouHao + " MPG";
        } else if (i == 1) {
            str9 = this.m_stYouhaolichengInfoIdx1.byJishiYouHao + " KM/L";
        } else if (i == 2) {
            str9 = this.m_stYouhaolichengInfoIdx1.byJishiYouHao + " L/100KM";
        } else if (i == 3) {
            str9 = this.m_stYouhaolichengInfoIdx1.byJishiYouHao + " L/KM";
        }
        if (this.m_stYouhaolichengInfoIdx1.byJishiYouHao == 255) {
            str9 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor1, str9);
        int i2 = this.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei;
        if (i2 == 0) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao, 0.1f) + " MPG";
        } else if (i2 == 1) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao, 0.1f) + " KM/L";
        } else if (i2 == 2) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao, 0.1f) + " L/100KM";
        } else if (i2 == 3) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao, 0.1f) + " L/KM";
        }
        if (this.m_stYouhaolichengInfoIdx1.iDangqianPinjunYouhao == 65535) {
            str9 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor2, str9);
        int i3 = this.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei;
        if (i3 == 0) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao, 0.1f) + " MPG";
        } else if (i3 == 1) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao, 0.1f) + " KM/L";
        } else if (i3 == 2) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao, 0.1f) + " L/100KM";
        } else if (i3 == 3) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao, 0.1f) + " L/KM";
        }
        if (this.m_stYouhaolichengInfoIdx1.iLishipingjunYouhao == 65535) {
            str9 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor3, str9);
        int i4 = this.m_stYouhaolichengInfoIdx1.byDangqianlishiYouhaodanwei;
        if (i4 == 0) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iPingjunYouhao, 0.1f) + " MPG";
        } else if (i4 == 1) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iPingjunYouhao, 0.1f) + " KM/L";
        } else if (i4 == 2) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iPingjunYouhao, 0.1f) + " L/100KM";
        } else if (i4 == 3) {
            str9 = size2string(this.m_stYouhaolichengInfoIdx1.iPingjunYouhao, 0.1f) + " L/KM";
        }
        if (this.m_stYouhaolichengInfoIdx1.iPingjunYouhao == 65535) {
            str9 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor5, str9);
        if (this.m_stYouhaolichengInfoIdx1.byTripDangwei == 0) {
            str = size2string(this.m_stYouhaolichengInfoIdx1.iTrip, 0.1f) + " KM";
        } else {
            str = size2string(this.m_stYouhaolichengInfoIdx1.iTrip, 0.1f) + " MIL";
        }
        if (this.m_stYouhaolichengInfoIdx1.iTrip == 16777215 || this.m_stYouhaolichengInfoIdx1.iTrip == 130815) {
            str = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor4, str);
        if (this.m_stYouhaolichengInfoIdx1.byTripDangwei == 0) {
            str2 = this.m_stYouhaolichengInfoIdx1.iXuhangjuli + " KM";
        } else {
            str2 = this.m_stYouhaolichengInfoIdx1.iXuhangjuli + " MIL";
        }
        if (this.m_stYouhaolichengInfoIdx1.iXuhangjuli == 65535) {
            str2 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor0, str2);
        if (this.m_stYouhaolichengInfoIdx2.byTripDangwei == 0) {
            str3 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstTripaRecord, 0.1f) + " KM";
        } else {
            str3 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstTripaRecord, 0.1f) + " MIL";
        }
        Log.i("iThreeTripaRecord", "iFirstTripaRecord === " + this.m_stYouhaolichengInfoIdx2.iFirstTripaRecord);
        if (this.m_stYouhaolichengInfoIdx2.iFirstTripaRecord == 16777215) {
            str3 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor6, str3);
        if (this.m_stYouhaolichengInfoIdx2.byTripDangwei == 0) {
            str5 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondTripaRecord, 0.1f) + " KM";
            str4 = " MIL";
        } else {
            str4 = " MIL";
            str5 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondTripaRecord, 0.1f) + str4;
        }
        Log.i("iThreeTripaRecord", "iSecondTripaRecord === " + this.m_stYouhaolichengInfoIdx2.iSecondTripaRecord);
        if (this.m_stYouhaolichengInfoIdx2.iSecondTripaRecord == 16777215) {
            str5 = "--.-";
        }
        WgtSetText(R.id.tvConsumtioninfor8, str5);
        if (this.m_stYouhaolichengInfoIdx2.byTripDangwei == 0) {
            str6 = size2string(this.m_stYouhaolichengInfoIdx2.iThreeTripaRecord, 0.1f) + " KM";
        } else {
            str6 = size2string(this.m_stYouhaolichengInfoIdx2.iThreeTripaRecord, 0.1f) + str4;
        }
        Log.i("iThreeTripaRecord", "iThreeTripaRecord === " + this.m_stYouhaolichengInfoIdx2.iThreeTripaRecord);
        String str10 = this.m_stYouhaolichengInfoIdx2.iThreeTripaRecord != 16777215 ? str6 : "--.-";
        WgtSetText(R.id.tvConsumtioninfor10, str10);
        Log.i(str8, "ImgFirstPingjunYouhaoVal byDangqianlishiYouhaodanwei: Evt 222== " + this.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei);
        int i5 = this.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei;
        if (i5 == 0) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal, 0.1f) + " MPG";
            Log.i(str8, "StrTmp Evt 0== " + str10);
        } else if (i5 == 1) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal, 0.1f) + " KM/L";
            Log.i(str8, "StrTmp Evt 1== " + str10);
        } else if (i5 == 2) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal, 0.1f) + " L/100KM";
            Log.i(str8, "StrTmp Evt 2== " + str10);
        } else if (i5 == 3) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal, 0.1f) + " L/KM";
            Log.i(str8, "StrTmp Evt 3== " + str10);
        }
        if (this.m_stYouhaolichengInfoIdx2.iFirstPingjunYouhaoVal == 65535) {
            str10 = "--.- L/100KM";
        }
        Log.i(str8, "StrTmp Evt 222== " + str10);
        WgtSetText(R.id.tvConsumtioninfor7, str10);
        Log.i(str8, "*******StrTmp Evt 222******== " + str10);
        int i6 = this.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei;
        if (i6 == 0) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal, 0.1f) + " MPG";
        } else if (i6 == 1) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal, 0.1f) + " KM/L";
        } else if (i6 == 2) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal, 0.1f) + " L/100KM";
        } else if (i6 == 3) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal, 0.1f) + " L/KM";
        }
        if (this.m_stYouhaolichengInfoIdx2.iSecondtPingjunYouhaoVal == 65535) {
            str10 = "--.- L/100KM";
        }
        WgtSetText(R.id.tvConsumtioninfor9, str10);
        Log.i(str8, "m_stYouhaolichengInfoIdx2: Evt 222== " + this.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei);
        int i7 = this.m_stYouhaolichengInfoIdx2.byDangqianlishiYouhaodanwei;
        if (i7 == 0) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal, 0.1f) + " MPG";
        } else if (i7 == 1) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal, 0.1f) + " KM/L";
        } else if (i7 == 2) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal, 0.1f) + " L/100KM";
        } else if (i7 == 3) {
            str10 = size2string(this.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal, 0.1f) + " L/KM";
        }
        WgtSetText(R.id.tvConsumtioninfor11, this.m_stYouhaolichengInfoIdx2.iThreetPingjunYouhaoVal != 65535 ? str10 : "--.- L/100KM");
        int i8 = m_stCarSetStatus.byAjustOutSideTemp;
        TextView textView = (TextView) this.mView.findViewById(R.id.tvItemName0);
        if (textView != null && i8 >= 0) {
            String[] strArr = StrOutTempList;
            if (i8 < strArr.length) {
                this.mConsoleSetLst[0] = i8;
                textView.setText(strArr[i8]);
            }
        }
        int i9 = m_stCarSetStatus.byTripAResetTiming;
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvItemName1);
        if (textView2 != null && i9 >= 0) {
            String[] strArr2 = StrMilSwitchList;
            if (i9 < strArr2.length) {
                this.mConsoleSetLst[1] = i9;
                textView2.setText(strArr2[i9]);
            }
        }
        int i10 = m_stCarSetStatus.byTripBResetTiming;
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvItemName2);
        if (textView3 != null && i10 >= 0) {
            String[] strArr3 = StrMilSwitchList;
            if (i10 < strArr3.length) {
                this.mConsoleSetLst[2] = i10;
                textView3.setText(strArr3[i10]);
            }
        }
        int i11 = m_stCarSetStatus.byFuelbacklight;
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvItemName3);
        if (textView4 != null && i11 >= 0) {
            String[] strArr4 = StrOpenCloseList;
            if (i11 < strArr4.length) {
                this.mConsoleSetLst[3] = i11;
                textView4.setText(strArr4[i11]);
            }
        }
        int i12 = m_stCarSetStatus.byKeylessaccessbeepvolume;
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvItemName4);
        if (textView5 != null && i12 >= 0) {
            String[] strArr5 = StrKeylessVolume;
            if (i12 < strArr5.length) {
                this.mConsoleSetLst[4] = i12;
                textView5.setText(strArr5[i12]);
            }
        }
        int i13 = m_stCarSetStatus.byKeylessaccessbeep;
        TextView textView6 = (TextView) this.mView.findViewById(R.id.tvItemName5);
        if (textView6 != null && i13 >= 0) {
            String[] strArr6 = StrOpenCloseList;
            if (i13 < strArr6.length) {
                this.mConsoleSetLst[5] = i13;
                textView6.setText(strArr6[i13]);
            }
        }
        int i14 = m_stCarSetStatus.byInteriorLightDimmingTime;
        TextView textView7 = (TextView) this.mView.findViewById(R.id.tvItemName6);
        if (textView7 != null && i14 >= 0) {
            String[] strArr7 = StrTimeList0;
            if (i14 < strArr7.length) {
                this.mConsoleSetLst[6] = i14;
                textView7.setText(strArr7[i14]);
            }
        }
        int i15 = m_stCarSetStatus.byHeadLightautoofftime;
        TextView textView8 = (TextView) this.mView.findViewById(R.id.tvItemName7);
        if (textView8 != null && i15 >= 0) {
            String[] strArr8 = StrTimeList1;
            if (i15 < strArr8.length) {
                this.mConsoleSetLst[7] = i15;
                textView8.setText(strArr8[i15]);
            }
        }
        int i16 = m_stCarSetStatus.byAutolightSensitivity;
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvItemName8);
        if (textView9 != null && i16 >= 0) {
            String[] strArr9 = StrAutoLightList;
            if (i16 < strArr9.length) {
                this.mConsoleSetLst[8] = i16;
                textView9.setText(strArr9[i16]);
            }
        }
        int i17 = m_stCarSetStatus.byKeylesslockanswerback;
        TextView textView10 = (TextView) this.mView.findViewById(R.id.tvItemName9);
        if (textView10 != null && i17 >= 0) {
            String[] strArr10 = StrOpenCloseList;
            if (i17 < strArr10.length) {
                this.mConsoleSetLst[9] = i17;
                textView10.setText(strArr10[i17]);
            }
        }
        int i18 = m_stCarSetStatus.byKeyandremoteunlockmode;
        TextView textView11 = (TextView) this.mView.findViewById(R.id.tvItemName10);
        if (textView11 != null && i18 >= 0) {
            String[] strArr11 = StrKeyRemoteUnlock;
            if (i18 < strArr11.length) {
                this.mConsoleSetLst[10] = i18;
                textView11.setText(strArr11[i18]);
            }
        }
        int i19 = m_stCarSetStatus.bySecurityrelocktimer;
        TextView textView12 = (TextView) this.mView.findViewById(R.id.tvItemName11);
        if (textView12 != null && i19 >= 0) {
            String[] strArr12 = StrTimeList2;
            if (i19 < strArr12.length) {
                this.mConsoleSetLst[11] = i19;
                textView12.setText(strArr12[i19]);
            }
        }
        int i20 = m_stCarSetStatus.byAutoDoorUnLockWith;
        TextView textView13 = (TextView) this.mView.findViewById(R.id.tvItemName12);
        if (textView13 != null && i20 >= 0) {
            String[] strArr13 = StrAutoDoorUnlock;
            if (i20 < strArr13.length) {
                this.mConsoleSetLst[12] = i20;
                textView13.setText(strArr13[i20]);
            }
        }
        int i21 = m_stCarSetStatus.byAutoDoorLockWith;
        TextView textView14 = (TextView) this.mView.findViewById(R.id.tvItemName13);
        if (textView14 != null && i21 >= 0) {
            String[] strArr14 = StrAutoDoorLock;
            if (i21 < strArr14.length) {
                this.mConsoleSetLst[13] = i21;
                textView14.setText(strArr14[i21]);
            }
        }
        if (m_stCarSetStatus.iAdjustAlarmVolume == 1) {
            str7 = "min";
        } else {
            str7 = m_stCarSetStatus.iAdjustAlarmVolume == 2 ? "low" : "high";
        }
        WgtSetText(R.id.tvItemName18, str7);
        if (m_stCarSetStatus.bHeadUpWarning) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHeadUpWarning, string);
        if (m_stCarSetStatus.bTrafficSignRecognitionSystem) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTrafficSystem, string2);
        if (m_stCarSetStatus.iDriverAttentionMonitor == 1) {
            string3 = getString(R.string.lbl_tactile_warning);
        } else if (m_stCarSetStatus.iDriverAttentionMonitor == 2) {
            string3 = getString(R.string.lbl_tactile_audible_warning);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDriverAttentionMonitor, string3);
        if (m_stCarSetStatus.bReverseStorageMode) {
            string4 = getString(R.string.lbl_wide_area_mode);
        } else {
            string4 = getString(R.string.lbl_narrow_area_mode);
        }
        WgtSetText(R.id.TvReverseStorageMode, string4);
        if (m_stCarSetStatus.bFrontViewAfterBackCarExit) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontViewAfterBackCarExit, string5);
        if (m_stCarSetStatus.bLaneKeepAssistSystemTemporarilyStopped) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLaneKeepAssistStopped, string6);
        if (m_stCarSetStatus.bMoveUpdownSeatPosition) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMoveUpdownSeatPosition, string7);
        if (m_stCarSetStatus.iLaneDeviationsuppressionSystem == 1) {
            string8 = getString(R.string.lb_late);
        } else if (m_stCarSetStatus.iLaneDeviationsuppressionSystem == 2) {
            string8 = getString(R.string.lbl_warning_only);
        } else if (m_stCarSetStatus.iLaneDeviationsuppressionSystem == 3) {
            string8 = getString(R.string.lb_early);
        } else {
            string8 = getString(R.string.lb_normal);
        }
        WgtSetText(R.id.TvLaneDeviationsuppressionSystem, string8);
        if (m_stCarSetStatus.bSmartEntrytoneVolume) {
            string9 = getString(R.string.lbl_hight);
        } else {
            string9 = getString(R.string.lbl_low);
        }
        WgtSetText(R.id.TvSmartEntrytoneVolume, string9);
        if (m_stCarSetStatus.bSmartEntrytone) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSmartEntrytone, string10);
        if (m_stCarSetStatus.bReversetone) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvReverseTone, string11);
        if (m_stCarSetStatus.iSetFrontWarningDistance == 1) {
            string12 = getString(R.string.lbl_mi);
        } else if (m_stCarSetStatus.iSetFrontWarningDistance == 2) {
            string12 = getString(R.string.lb_near);
        } else {
            string12 = getString(R.string.lb_far);
        }
        WgtSetText(R.id.TvFrontWarningDistance, string12);
        if (m_stCarSetStatus.bACCFrontAscertainTone) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvACCFrontAscertainTone, string13);
        if (m_stCarSetStatus.bDrivestyle) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDrivestyle, string14);
        if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 1) {
            string15 = getString(R.string.lbl_low);
        } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 2) {
            string15 = getString(R.string.lbl_medium);
        } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 3) {
            string15 = getString(R.string.lbl_hi);
        } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 4) {
            string15 = getString(R.string.lbl_most);
        } else {
            string15 = getString(R.string.lbl_lowest);
        }
        WgtSetText(R.id.TvAutoInCarLightSensitivity, string15);
        if (m_stCarSetStatus.bAutoHeadlightOnWithWiperOn) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoHeadlightOnWithWiperOn, string16);
        if (m_stCarSetStatus.bRemoteStartSystemOnOff) {
            string17 = getString(R.string.lb_on);
        } else {
            string17 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRemoteStartSystem, string17);
        if (m_stCarSetStatus.bWalkAwayAutoLock) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvWalkAwayAutoLock, string18);
        WgtSetText(R.id.TvLanguage, m_stCarSetStatus.iLanIdx == 0 ? "中文" : "English");
    }

    public void showTipString(int resId) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(getContext(), resId, 0);
        this.mTip = toastMakeText;
        toastMakeText.setGravity(17, 0, 0);
        this.mTip.setDuration(1);
        this.mTip.show();
    }
}
