package com.szchoiceway.canbus.Bentian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class FragmentHondaSiyu16Setting extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentHondaSiyu16Setting";
    private static final int WHAT_CENTER_CONSOLE = 1;
    private static final int WHAT_FUEL_CONSUMPTION = 2;
    public static stYageSetInfo m_stCarSetStatus = new stYageSetInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private String[] StrOutTempList = {"-3℃", "-2℃", "-1℃", "0℃", "+1℃", "+2℃", "+3℃"};
    private String[] StrMilSwitchList = {"与加油联动", "关闭点火开关时联动", "手动"};
    private String[] StrOpenCloseList = {"打开", "关闭"};
    private String[] StrTimeList0 = {"15秒", "30秒", "60秒"};
    private String[] StrTimeList1 = {"0秒", "15秒", "30秒", "60秒"};
    private String[] StrTimeList2 = {"30秒", "60秒", "90秒"};
    private String[] StrAutoLightList = {"最低", "低", "中等", "高", "最高"};
    private String[] StrKeyRemoteUnlock = {"驾驶员车门", "所有车门"};
    private String[] StrAutoDoorUnlock = {"打开驾驶室门时，所有车门解锁", "换挡至P挡时，所有车门解锁", "熄火时，所有车门解锁"};
    private String[] StrAutoDoorLock = {"车速感应", "P挡切换至非P挡", "关闭"};
    private String[] StrKeylessVolume = {"低", "高"};
    private int[] mConsoleSetLst = new int[32];
    public stYouhaolichengInfoIdx1 m_stYouhaolichengInfoIdx1 = new stYouhaolichengInfoIdx1();
    public stYouhaolichengInfoIdx2 m_stYouhaolichengInfoIdx2 = new stYouhaolichengInfoIdx2();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyu16Setting.2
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
                if (bArr == null || bArr.length < 2 || FragmentHondaSiyu16Setting.this.mView == null || FragmentHondaSiyu16Setting.this.getActivity() == null) {
                    return;
                }
                int i2 = (bArr[0] & 224) >> 5;
                TextView textView = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName0);
                if (textView == null || i2 < 0 || i2 >= FragmentHondaSiyu16Setting.this.StrOutTempList.length) {
                    c = 0;
                } else {
                    c = 0;
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[0] = i2;
                    textView.setText(FragmentHondaSiyu16Setting.this.StrOutTempList[i2]);
                }
                int i3 = (bArr[c] & 24) >> 3;
                TextView textView2 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName1);
                if (textView2 != null && i3 >= 0 && i3 < FragmentHondaSiyu16Setting.this.StrMilSwitchList.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[1] = i3;
                    textView2.setText(FragmentHondaSiyu16Setting.this.StrMilSwitchList[i3]);
                }
                int i4 = (bArr[0] & 6) >> 1;
                TextView textView3 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName2);
                if (textView3 != null && i4 >= 0 && i4 < FragmentHondaSiyu16Setting.this.StrMilSwitchList.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[2] = i4;
                    textView3.setText(FragmentHondaSiyu16Setting.this.StrMilSwitchList[i4]);
                }
                int i5 = bArr[0] & 1;
                TextView textView4 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName3);
                if (textView4 != null && i5 >= 0 && i5 < FragmentHondaSiyu16Setting.this.StrOpenCloseList.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[3] = i5;
                    textView4.setText(FragmentHondaSiyu16Setting.this.StrOpenCloseList[i5]);
                }
                int i6 = (bArr[0] & 192) >> 6;
                if (i6 > 0) {
                    i6--;
                }
                TextView textView5 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName6);
                if (textView5 != null && i6 >= 0 && i6 < FragmentHondaSiyu16Setting.this.StrTimeList0.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[6] = i6;
                    textView5.setText(FragmentHondaSiyu16Setting.this.StrTimeList0[i6]);
                }
                int i7 = (bArr[0] & 48) >> 4;
                TextView textView6 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName7);
                if (textView6 != null && i7 >= 0 && i7 < FragmentHondaSiyu16Setting.this.StrTimeList0.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[7] = i7;
                    textView6.setText(FragmentHondaSiyu16Setting.this.StrTimeList0[i7]);
                }
                int i8 = (bArr[0] & 8) >> 3;
                TextView textView7 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName9);
                if (textView7 != null && i8 >= 0 && i8 < FragmentHondaSiyu16Setting.this.StrOpenCloseList.length) {
                    FragmentHondaSiyu16Setting.this.mConsoleSetLst[9] = i8;
                    textView7.setText(FragmentHondaSiyu16Setting.this.StrOpenCloseList[i8]);
                }
                int i9 = (bArr[0] & 6) >> 1;
                TextView textView8 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvItemName11);
                if (textView8 == null || i9 < 0 || i9 >= FragmentHondaSiyu16Setting.this.StrTimeList2.length) {
                    return;
                }
                FragmentHondaSiyu16Setting.this.mConsoleSetLst[11] = i9;
                textView8.setText(FragmentHondaSiyu16Setting.this.StrTimeList2[i9]);
                return;
            }
            if (i != 2) {
                if (i != 4096) {
                    return;
                }
                FragmentHondaSiyu16Setting.this.GetstYouhaolichengInfoIdx1();
                FragmentHondaSiyu16Setting.this.GetstYouhaolichengInfoIdx2();
                FragmentHondaSiyu16Setting.this.GetstYageSetInfo();
                FragmentHondaSiyu16Setting.this.OnRefreshCarSetInofo();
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
            TextView textView9 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvConsumtioninfor0);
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
            TextView textView10 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvConsumtioninfor1);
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
            TextView textView11 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvConsumtioninfor2);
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
            TextView textView12 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvConsumtioninfor3);
            if (textView12 != null) {
                textView12.setText(str8 + str7);
            }
            int i20 = ((bArr2[8] & 255) | ((bArr2[7] & 255) << 8)) & SupportMenu.USER_MASK;
            String str9 = (i20 & 32768) > 0 ? " Mile" : " KM";
            int i21 = i20 & 2047;
            String str10 = i21 != 2047 ? String.format("%.1f", Float.valueOf(i21 / 10.0f)) : "--.-";
            TextView textView13 = (TextView) FragmentHondaSiyu16Setting.this.mView.findViewById(R.id.tvConsumtioninfor4);
            if (textView13 != null) {
                textView13.setText(str10 + str9);
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyu16Setting.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentHondaSiyu16Setting.TAG, "Thread run");
                    FragmentHondaSiyu16Setting.this.registerReceiver();
                    FragmentHondaSiyu16Setting.this.sendQToCan((byte) 51, (byte) 1);
                    FragmentHondaSiyu16Setting.this.sendQToCan((byte) 51, (byte) 2);
                    FragmentHondaSiyu16Setting.this.SendCmdLstToCanbus(new byte[]{-112, 2, 50, 0});
                    FragmentHondaSiyu16Setting.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mCarType == 337) {
            this.mView = inflater.inflate(R.layout.fragment_guandao_console, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_siyu2016_console, (ViewGroup) null, false);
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
        if (this.mCarType == 337) {
            String[] strArr = this.StrOpenCloseList;
            strArr[0] = "关闭";
            strArr[1] = "打开";
        }
        updateDisplayText();
        int[] iArr = {R.id.btnChangePrev0, R.id.btnChangePrev1, R.id.btnChangePrev2, R.id.btnChangePrev3, R.id.btnChangePrev4, R.id.btnChangePrev5, R.id.btnChangePrev6, R.id.btnChangePrev7, R.id.btnChangePrev8, R.id.btnChangePrev9, R.id.btnChangePrev10, R.id.btnChangePrev11, R.id.btnChangePrev12, R.id.btnChangePrev13, R.id.btnChangePrev14, R.id.btnChangePrev13, R.id.btnChangePrev13, R.id.btnChangePrev13, R.id.btnChangePrev13, R.id.btnChangePrev13, R.id.btnChangePrev15, R.id.btnChangePrev16, R.id.btnChangePrev17, R.id.btnChangePrev18, R.id.btnChangePrev19, R.id.btnChangePrev20, R.id.btnChangePrev21, R.id.btnChangePrev22, R.id.btnChangePrev23, R.id.btnChangePrev24, R.id.btnChangePrev25, R.id.btnChangePrev26, R.id.btnChangePrev27, R.id.btnChangePrev28, R.id.btnChangePrev29, R.id.btnChangePrev30, R.id.btnChangePrev31, R.id.btnChangePrev32, R.id.btnChangeNext0, R.id.btnChangeNext1, R.id.btnChangeNext2, R.id.btnChangeNext3, R.id.btnChangeNext4, R.id.btnChangeNext5, R.id.btnChangeNext6, R.id.btnChangeNext7, R.id.btnChangeNext8, R.id.btnChangeNext9, R.id.btnChangeNext10, R.id.btnChangeNext11, R.id.btnChangeNext12, R.id.btnChangeNext13, R.id.btnChangeNext14, R.id.btnChangeNext15, R.id.btnChangeNext16, R.id.btnChangeNext17, R.id.btnChangeNext18, R.id.btnChangeNext19, R.id.btnChangeNext20, R.id.btnChangeNext21, R.id.btnChangeNext22, R.id.btnChangeNext23, R.id.btnChangeNext24, R.id.btnChangeNext25, R.id.btnChangeNext26, R.id.btnChangeNext27, R.id.btnChangeNext28, R.id.btnChangeNext29, R.id.btnChangeNext30, R.id.btnChangeNext31, R.id.btnChangeNext32, R.id.btnTpmsCalibration, R.id.btnFactoryReset, R.id.btnResetMaintenanceInfo, R.id.btnChangeNext33, R.id.btnChangeNext34, R.id.btnChangeNext35, R.id.btnChangeNext36, R.id.btnChangeNext37, R.id.btnChangePrev33, R.id.btnChangePrev34, R.id.btnChangePrev35, R.id.btnChangePrev35, R.id.btnChangePrev36, R.id.btnChangePrev37};
        for (int i = 0; i < 85; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    void updateDisplayText() {
        this.StrMilSwitchList[0] = ((Object) getText(R.string.lbl_link_with_refueling)) + "";
        this.StrMilSwitchList[1] = ((Object) getText(R.string.lbl_link_with_lighter)) + "";
        this.StrMilSwitchList[2] = ((Object) getText(R.string.lbl_manual_operation)) + "";
        if (this.mCarType == 337) {
            this.StrOpenCloseList[1] = ((Object) getText(R.string.lb_on)) + "";
            this.StrOpenCloseList[0] = ((Object) getText(R.string.lb_off)) + "";
        } else {
            this.StrOpenCloseList[0] = ((Object) getText(R.string.lb_on)) + "";
            this.StrOpenCloseList[1] = ((Object) getText(R.string.lb_off)) + "";
        }
        this.StrTimeList0[0] = "15" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList0[1] = "30" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList0[2] = "60" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList1[0] = AtmosphereMainActivity.FRAGMENT_COLOR_PAGE + ((Object) getText(R.string.lbl_second));
        this.StrTimeList1[1] = "15" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList1[2] = "30" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList1[3] = "60" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList2[0] = "30" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList2[1] = "60" + ((Object) getText(R.string.lbl_second));
        this.StrTimeList2[2] = "90" + ((Object) getText(R.string.lbl_second));
        this.StrAutoLightList[0] = ((Object) getText(R.string.lbl_lowest)) + "";
        this.StrAutoLightList[1] = ((Object) getText(R.string.lbl_low)) + "";
        this.StrAutoLightList[2] = ((Object) getText(R.string.lbl_medium)) + "";
        this.StrAutoLightList[3] = ((Object) getText(R.string.lbl_hi)) + "";
        this.StrAutoLightList[4] = ((Object) getText(R.string.lbl_most)) + "";
        this.StrKeyRemoteUnlock[0] = ((Object) getText(R.string.lbl_drivers_door)) + "";
        this.StrKeyRemoteUnlock[1] = ((Object) getText(R.string.lb_all_doors)) + "";
        this.StrAutoDoorUnlock[0] = ((Object) getText(R.string.lbl_opening_drivers_door)) + "";
        this.StrAutoDoorUnlock[1] = ((Object) getText(R.string.lbl_shift_to_p)) + "";
        this.StrAutoDoorUnlock[2] = ((Object) getText(R.string.lbl_flameout)) + "";
        this.StrAutoDoorLock[0] = ((Object) getText(R.string.lbl_carspeed_indication)) + "";
        this.StrAutoDoorLock[1] = ((Object) getText(R.string.lbl_shift_p_to_non_p)) + "";
        this.StrAutoDoorLock[2] = ((Object) getText(R.string.lb_off)) + "";
        this.StrKeylessVolume[0] = ((Object) getText(R.string.lbl_lo)) + "";
        this.StrKeylessVolume[1] = ((Object) getText(R.string.lbl_hi)) + "";
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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
        int id = v.getId();
        if (id != R.id.btnFactoryReset) {
            if (id != R.id.btnResetMaintenanceInfo) {
                if (id == R.id.btnTpmsCalibration) {
                    sendConsoleCmd((byte) 17, (byte) 1);
                } else {
                    switch (id) {
                        case R.id.btnChangeNext0 /* -1609954983 */:
                            int[] iArr = this.mConsoleSetLst;
                            if (iArr[0] < 6) {
                                iArr[0] = iArr[0] + 1;
                            } else {
                                iArr[0] = 0;
                            }
                            if (this.mCarType == 58) {
                                setConsolItemInfor(0, (byte) 1, this.StrOutTempList[this.mConsoleSetLst[0]]);
                            } else {
                                setConsolItemInfor(0, (byte) 0, this.StrOutTempList[this.mConsoleSetLst[0]]);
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
                                setConsolItemInfor(1, (byte) 1, this.StrMilSwitchList[this.mConsoleSetLst[1]]);
                            } else {
                                setConsolItemInfor(1, (byte) 2, this.StrMilSwitchList[this.mConsoleSetLst[1]]);
                            }
                            break;
                        case R.id.btnChangeNext10 /* -1609954981 */:
                            int[] iArr3 = this.mConsoleSetLst;
                            if (iArr3[10] == 0) {
                                iArr3[10] = 1;
                            } else {
                                iArr3[10] = 0;
                            }
                            setConsolItemInfor(10, (byte) 9, this.StrKeyRemoteUnlock[iArr3[10]]);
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
                                setConsolItemInfor(11, (byte) 3, this.StrTimeList2[this.mConsoleSetLst[11]]);
                            } else {
                                setConsolItemInfor(11, (byte) 11, this.StrTimeList2[this.mConsoleSetLst[11]]);
                            }
                            break;
                        case R.id.btnChangeNext12 /* -1609954979 */:
                            int[] iArr5 = this.mConsoleSetLst;
                            if (iArr5[12] < 2) {
                                iArr5[12] = iArr5[12] + 1;
                            } else {
                                iArr5[12] = 0;
                            }
                            setConsolItemInfor(12, (byte) 8, this.StrAutoDoorUnlock[iArr5[12]]);
                            break;
                        case R.id.btnChangeNext13 /* -1609954978 */:
                            int[] iArr6 = this.mConsoleSetLst;
                            if (iArr6[13] < 2) {
                                iArr6[13] = iArr6[13] + 1;
                            } else {
                                iArr6[13] = 0;
                            }
                            setConsolItemInfor(13, (byte) 7, this.StrAutoDoorLock[iArr6[13]]);
                            break;
                        case R.id.btnChangeNext14 /* -1609954977 */:
                            byte[] bArr = {-58, 2, 24, 0};
                            if (m_stCarSetStatus.bRemoteStartSystemOnOff) {
                                bArr[3] = 0;
                                m_stCarSetStatus.bRemoteStartSystemOnOff = false;
                            } else {
                                bArr[3] = 1;
                                m_stCarSetStatus.bRemoteStartSystemOnOff = true;
                            }
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNext15 /* -1609954976 */:
                            byte[] bArr2 = {-58, 2, 25, 0};
                            if (m_stCarSetStatus.bDoorUnlockMode) {
                                bArr2[3] = 0;
                                m_stCarSetStatus.bDoorUnlockMode = false;
                            } else {
                                bArr2[3] = 1;
                                m_stCarSetStatus.bDoorUnlockMode = true;
                            }
                            SendCmdLstToCanbus(bArr2);
                            break;
                        case R.id.btnChangeNext16 /* -1609954975 */:
                            byte[] bArr3 = {-58, 2, 26, 0};
                            if (m_stCarSetStatus.bKeylessAccessLightFlash) {
                                bArr3[3] = 0;
                                m_stCarSetStatus.bKeylessAccessLightFlash = false;
                            } else {
                                bArr3[3] = 1;
                                m_stCarSetStatus.bKeylessAccessLightFlash = true;
                            }
                            SendCmdLstToCanbus(bArr3);
                            break;
                        case R.id.btnChangeNext17 /* -1609954974 */:
                            byte[] bArr4 = {-58, 2, 27, 0};
                            m_stCarSetStatus.iAutoInteriorIlluminationSensitivity++;
                            if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity < 0) {
                                m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = 0;
                            } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity > 4) {
                                m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = 4;
                            }
                            bArr4[3] = (byte) m_stCarSetStatus.iAutoInteriorIlluminationSensitivity;
                            SendCmdLstToCanbus(bArr4);
                            break;
                        case R.id.btnChangeNext18 /* -1609954973 */:
                            byte[] bArr5 = {-58, 2, 18, 0};
                            m_stCarSetStatus.iAdjustAlarmVolume++;
                            if (m_stCarSetStatus.iAdjustAlarmVolume < 0) {
                                m_stCarSetStatus.iAdjustAlarmVolume = 0;
                            } else if (m_stCarSetStatus.iAdjustAlarmVolume > 2) {
                                m_stCarSetStatus.iAdjustAlarmVolume = 2;
                            }
                            bArr5[3] = (byte) m_stCarSetStatus.iAdjustAlarmVolume;
                            SendCmdLstToCanbus(bArr5);
                            break;
                        case R.id.btnChangeNext19 /* -1609954972 */:
                            byte[] bArr6 = {-58, 2, 19, 0};
                            if (m_stCarSetStatus.bFuelEfficiencyBacklight) {
                                bArr6[3] = 0;
                                m_stCarSetStatus.bFuelEfficiencyBacklight = false;
                            } else {
                                bArr6[3] = 1;
                                m_stCarSetStatus.bFuelEfficiencyBacklight = true;
                            }
                            SendCmdLstToCanbus(bArr6);
                            break;
                        case R.id.btnChangeNext2 /* -1609954971 */:
                            int[] iArr7 = this.mConsoleSetLst;
                            if (iArr7[2] < 2) {
                                iArr7[2] = iArr7[2] + 1;
                            } else {
                                iArr7[2] = 0;
                            }
                            if (this.mCarType == 58) {
                                setConsolItemInfor(2, (byte) 2, this.StrMilSwitchList[this.mConsoleSetLst[2]]);
                            } else {
                                setConsolItemInfor(2, (byte) 3, this.StrMilSwitchList[this.mConsoleSetLst[2]]);
                            }
                            break;
                        case R.id.btnChangeNext20 /* -1609954970 */:
                            byte[] bArr7 = {-58, 2, 20, 0};
                            if (m_stCarSetStatus.bNewMessageNotifications) {
                                bArr7[3] = 0;
                                m_stCarSetStatus.bNewMessageNotifications = false;
                            } else {
                                bArr7[3] = 1;
                                m_stCarSetStatus.bNewMessageNotifications = true;
                            }
                            SendCmdLstToCanbus(bArr7);
                            break;
                        case R.id.btnChangeNext21 /* -1609954969 */:
                            byte[] bArr8 = {-58, 2, 21, 0};
                            if (m_stCarSetStatus.bSpeedDistanceUnits) {
                                bArr8[3] = 0;
                                m_stCarSetStatus.bSpeedDistanceUnits = false;
                            } else {
                                bArr8[3] = 1;
                                m_stCarSetStatus.bSpeedDistanceUnits = true;
                            }
                            SendCmdLstToCanbus(bArr8);
                            break;
                        case R.id.btnChangeNext22 /* -1609954968 */:
                            byte[] bArr9 = {-58, 2, 22, 0};
                            if (m_stCarSetStatus.bTachometor) {
                                bArr9[3] = 0;
                                m_stCarSetStatus.bTachometor = false;
                            } else {
                                bArr9[3] = 1;
                                m_stCarSetStatus.bTachometor = true;
                            }
                            SendCmdLstToCanbus(bArr9);
                            break;
                        case R.id.btnChangeNext23 /* -1609954967 */:
                            byte[] bArr10 = {-58, 2, 23, 0};
                            if (m_stCarSetStatus.bWalkAwayAutoLock) {
                                bArr10[3] = 0;
                                m_stCarSetStatus.bWalkAwayAutoLock = false;
                            } else {
                                bArr10[3] = 1;
                                m_stCarSetStatus.bWalkAwayAutoLock = true;
                            }
                            SendCmdLstToCanbus(bArr10);
                            break;
                        case R.id.btnChangeNext24 /* -1609954966 */:
                            byte[] bArr11 = {-58, 2, 28, 0};
                            if (m_stCarSetStatus.bAutoHeadlightOnWithWiperOn) {
                                bArr11[3] = 0;
                                m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = false;
                            } else {
                                bArr11[3] = 1;
                                m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = true;
                            }
                            SendCmdLstToCanbus(bArr11);
                            break;
                        case R.id.btnChangeNext25 /* -1609954965 */:
                            byte[] bArr12 = {-58, 2, 30, 0};
                            if (m_stCarSetStatus.bVolumeVoiceAlarmSystem) {
                                bArr12[3] = 0;
                                m_stCarSetStatus.bVolumeVoiceAlarmSystem = false;
                            } else {
                                bArr12[3] = 1;
                                m_stCarSetStatus.bVolumeVoiceAlarmSystem = true;
                            }
                            SendCmdLstToCanbus(bArr12);
                            break;
                        case R.id.btnChangeNext26 /* -1609954964 */:
                            byte[] bArr13 = {-58, 2, 29, 0};
                            if (m_stCarSetStatus.bEnergySavingAutomaticStart) {
                                bArr13[3] = 0;
                                m_stCarSetStatus.bEnergySavingAutomaticStart = false;
                            } else {
                                bArr13[3] = 1;
                                m_stCarSetStatus.bEnergySavingAutomaticStart = true;
                            }
                            SendCmdLstToCanbus(bArr13);
                            break;
                        case R.id.btnChangeNext27 /* -1609954963 */:
                            byte[] bArr14 = {-58, 2, 32, 0};
                            if (m_stCarSetStatus.bACCFrontAscertainTone) {
                                bArr14[3] = 0;
                                m_stCarSetStatus.bACCFrontAscertainTone = false;
                            } else {
                                bArr14[3] = 1;
                                m_stCarSetStatus.bACCFrontAscertainTone = true;
                            }
                            SendCmdLstToCanbus(bArr14);
                            break;
                        case R.id.btnChangeNext28 /* -1609954962 */:
                            byte[] bArr15 = {-58, 2, 33, 0};
                            if (m_stCarSetStatus.bPauseLKASTone) {
                                bArr15[3] = 0;
                                m_stCarSetStatus.bPauseLKASTone = false;
                            } else {
                                bArr15[3] = 1;
                                m_stCarSetStatus.bPauseLKASTone = true;
                            }
                            SendCmdLstToCanbus(bArr15);
                            break;
                        case R.id.btnChangeNext29 /* -1609954961 */:
                            byte[] bArr16 = {-58, 2, 31, 0};
                            m_stCarSetStatus.iSetFrontWarningDistance++;
                            if (m_stCarSetStatus.iSetFrontWarningDistance < 0) {
                                m_stCarSetStatus.iSetFrontWarningDistance = 0;
                            } else if (m_stCarSetStatus.iSetFrontWarningDistance > 2) {
                                m_stCarSetStatus.iSetFrontWarningDistance = 2;
                            }
                            bArr16[3] = (byte) m_stCarSetStatus.iSetFrontWarningDistance;
                            SendCmdLstToCanbus(bArr16);
                            break;
                        case R.id.btnChangeNext3 /* -1609954960 */:
                            int[] iArr8 = this.mConsoleSetLst;
                            if (iArr8[3] == 0) {
                                iArr8[3] = 1;
                            } else {
                                iArr8[3] = 0;
                            }
                            if (this.mCarType == 58) {
                                setConsolItemInfor(3, (byte) 3, this.StrOpenCloseList[this.mConsoleSetLst[3]]);
                            } else {
                                setConsolItemInfor(3, (byte) 1, this.StrOpenCloseList[this.mConsoleSetLst[3]]);
                            }
                            break;
                        case R.id.btnChangeNext30 /* -1609954959 */:
                            byte[] bArr17 = {-58, 2, 34, 0};
                            m_stCarSetStatus.iMinorLaneSystemSettings++;
                            if (m_stCarSetStatus.iMinorLaneSystemSettings < 0) {
                                m_stCarSetStatus.iMinorLaneSystemSettings = 0;
                            } else if (m_stCarSetStatus.iMinorLaneSystemSettings > 2) {
                                m_stCarSetStatus.iMinorLaneSystemSettings = 2;
                            }
                            bArr17[3] = (byte) m_stCarSetStatus.iMinorLaneSystemSettings;
                            SendCmdLstToCanbus(bArr17);
                            break;
                        case R.id.btnChangeNext31 /* -1609954958 */:
                            byte[] bArr18 = {-58, 2, 35, 0};
                            if (m_stCarSetStatus.Speedtips) {
                                bArr18[3] = 0;
                                m_stCarSetStatus.Speedtips = false;
                            } else {
                                bArr18[3] = 1;
                                m_stCarSetStatus.Speedtips = true;
                            }
                            SendCmdLstToCanbus(bArr18);
                            break;
                        case R.id.btnChangeNext32 /* -1609954957 */:
                            byte[] bArr19 = {-58, 2, 85, 0};
                            if (m_stCarSetStatus.iLanIdx == 1) {
                                bArr19[3] = 0;
                                m_stCarSetStatus.iLanIdx = 0;
                            } else {
                                bArr19[3] = 1;
                                m_stCarSetStatus.iLanIdx = 1;
                            }
                            SendCmdLstToCanbus(bArr19);
                            break;
                        case R.id.btnChangeNext33 /* -1609954956 */:
                            byte[] bArr20 = {-58, 2, 36, 0};
                            if (m_stCarSetStatus.WearningBack) {
                                bArr20[3] = 0;
                                m_stCarSetStatus.WearningBack = false;
                            } else {
                                bArr20[3] = 1;
                                m_stCarSetStatus.WearningBack = true;
                            }
                            SendCmdLstToCanbus(bArr20);
                            break;
                        case R.id.btnChangeNext34 /* -1609954955 */:
                            byte[] bArr21 = {-58, 2, 37, 0};
                            if (m_stCarSetStatus.RemteControl) {
                                bArr21[3] = 0;
                                m_stCarSetStatus.RemteControl = false;
                            } else {
                                bArr21[3] = 1;
                                m_stCarSetStatus.RemteControl = true;
                            }
                            SendCmdLstToCanbus(bArr21);
                            break;
                        case R.id.btnChangeNext35 /* -1609954954 */:
                            byte[] bArr22 = {-58, 2, 38, 0};
                            if (m_stCarSetStatus.HandShank) {
                                bArr22[3] = 0;
                                m_stCarSetStatus.HandShank = false;
                            } else {
                                bArr22[3] = 1;
                                m_stCarSetStatus.HandShank = true;
                            }
                            SendCmdLstToCanbus(bArr22);
                            break;
                        case R.id.btnChangeNext36 /* -1609954953 */:
                            byte[] bArr23 = {-58, 2, 39, 0};
                            if (m_stCarSetStatus.drivestyle) {
                                bArr23[3] = 0;
                                m_stCarSetStatus.drivestyle = false;
                            } else {
                                bArr23[3] = 1;
                                m_stCarSetStatus.drivestyle = true;
                            }
                            SendCmdLstToCanbus(bArr23);
                            break;
                        case R.id.btnChangeNext37 /* -1609954952 */:
                            byte[] bArr24 = {-58, 2, 40, 0};
                            if (m_stCarSetStatus.inOutSeat) {
                                bArr24[3] = 0;
                                m_stCarSetStatus.inOutSeat = false;
                            } else {
                                bArr24[3] = 1;
                                m_stCarSetStatus.inOutSeat = true;
                            }
                            SendCmdLstToCanbus(bArr24);
                            break;
                        case R.id.btnChangeNext4 /* -1609954951 */:
                            int[] iArr9 = this.mConsoleSetLst;
                            if (iArr9[4] == 0) {
                                iArr9[4] = 1;
                            } else {
                                iArr9[4] = 0;
                            }
                            if (this.mCarType == 337) {
                                setConsolItemInfor(4, (byte) 30, this.StrKeylessVolume[this.mConsoleSetLst[4]]);
                            } else {
                                setConsolItemInfor(4, (byte) 12, this.StrKeylessVolume[this.mConsoleSetLst[4]]);
                            }
                            break;
                        case R.id.btnChangeNext5 /* -1609954950 */:
                            int[] iArr10 = this.mConsoleSetLst;
                            if (iArr10[5] == 0) {
                                iArr10[5] = 1;
                            } else {
                                iArr10[5] = 0;
                            }
                            setConsolItemInfor(5, (byte) 13, this.StrOpenCloseList[iArr10[5]]);
                            break;
                        case R.id.btnChangeNext6 /* -1609954949 */:
                            int[] iArr11 = this.mConsoleSetLst;
                            if (iArr11[6] < 1) {
                                iArr11[6] = 2;
                            } else if (iArr11[6] == 3) {
                                iArr11[6] = 1;
                            } else {
                                iArr11[6] = iArr11[6] + 1;
                            }
                            setConsolItemInfor(6, (byte) 4, this.StrTimeList0[iArr11[6] - 1]);
                            break;
                        case R.id.btnChangeNext7 /* -1609954948 */:
                            int[] iArr12 = this.mConsoleSetLst;
                            if (iArr12[7] < 3) {
                                iArr12[7] = iArr12[7] + 1;
                            } else {
                                iArr12[7] = 0;
                            }
                            if (this.mCarType == 58) {
                                setConsolItemInfor(7, (byte) 2, this.StrTimeList1[this.mConsoleSetLst[7]]);
                            } else {
                                setConsolItemInfor(7, (byte) 5, this.StrTimeList1[this.mConsoleSetLst[7]]);
                            }
                            break;
                        case R.id.btnChangeNext8 /* -1609954947 */:
                            int[] iArr13 = this.mConsoleSetLst;
                            if (iArr13[8] < 4) {
                                iArr13[8] = iArr13[8] + 1;
                            } else {
                                iArr13[8] = 0;
                            }
                            setConsolItemInfor(8, (byte) 6, this.StrAutoLightList[iArr13[8]]);
                            break;
                        case R.id.btnChangeNext9 /* -1609954946 */:
                            int[] iArr14 = this.mConsoleSetLst;
                            if (iArr14[9] == 0) {
                                iArr14[9] = 1;
                            } else {
                                iArr14[9] = 0;
                            }
                            if (this.mCarType == 58) {
                                setConsolItemInfor(9, (byte) 4, this.StrOpenCloseList[this.mConsoleSetLst[9]]);
                            } else {
                                setConsolItemInfor(9, (byte) 10, this.StrOpenCloseList[this.mConsoleSetLst[9]]);
                            }
                            break;
                        default:
                            switch (id) {
                                case R.id.btnChangePrev0 /* -1609954928 */:
                                    int[] iArr15 = this.mConsoleSetLst;
                                    if (iArr15[0] > 0) {
                                        iArr15[0] = iArr15[0] - 1;
                                    } else {
                                        iArr15[0] = 6;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(0, (byte) 1, this.StrOutTempList[this.mConsoleSetLst[0]]);
                                    } else {
                                        setConsolItemInfor(0, (byte) 0, this.StrOutTempList[this.mConsoleSetLst[0]]);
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
                                        setConsolItemInfor(1, (byte) 1, this.StrMilSwitchList[this.mConsoleSetLst[1]]);
                                    } else {
                                        setConsolItemInfor(1, (byte) 2, this.StrMilSwitchList[this.mConsoleSetLst[1]]);
                                    }
                                    break;
                                case R.id.btnChangePrev10 /* -1609954926 */:
                                    int[] iArr17 = this.mConsoleSetLst;
                                    if (iArr17[10] == 0) {
                                        iArr17[10] = 1;
                                    } else {
                                        iArr17[10] = 0;
                                    }
                                    setConsolItemInfor(10, (byte) 9, this.StrKeyRemoteUnlock[iArr17[10]]);
                                    break;
                                case R.id.btnChangePrev11 /* -1609954925 */:
                                    int[] iArr18 = this.mConsoleSetLst;
                                    if (iArr18[11] < 0 || iArr18[11] == 0) {
                                        iArr18[11] = 2;
                                    } else {
                                        iArr18[11] = iArr18[11] - 1;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(11, (byte) 3, this.StrTimeList2[this.mConsoleSetLst[11]]);
                                    } else {
                                        setConsolItemInfor(11, (byte) 11, this.StrTimeList2[this.mConsoleSetLst[11]]);
                                    }
                                    break;
                                case R.id.btnChangePrev12 /* -1609954924 */:
                                    int[] iArr19 = this.mConsoleSetLst;
                                    if (iArr19[12] > 0) {
                                        iArr19[12] = iArr19[12] - 1;
                                    } else {
                                        iArr19[12] = 2;
                                    }
                                    setConsolItemInfor(12, (byte) 8, this.StrAutoDoorUnlock[iArr19[12]]);
                                    break;
                                case R.id.btnChangePrev13 /* -1609954923 */:
                                    int[] iArr20 = this.mConsoleSetLst;
                                    if (iArr20[13] > 0) {
                                        iArr20[13] = iArr20[13] - 1;
                                    } else {
                                        iArr20[13] = 2;
                                    }
                                    setConsolItemInfor(13, (byte) 7, this.StrAutoDoorLock[iArr20[13]]);
                                    break;
                                case R.id.btnChangePrev14 /* -1609954922 */:
                                    byte[] bArr25 = {-58, 2, 24, 0};
                                    if (m_stCarSetStatus.bRemoteStartSystemOnOff) {
                                        bArr25[3] = 0;
                                        m_stCarSetStatus.bRemoteStartSystemOnOff = false;
                                    } else {
                                        bArr25[3] = 1;
                                        m_stCarSetStatus.bRemoteStartSystemOnOff = true;
                                    }
                                    SendCmdLstToCanbus(bArr25);
                                    break;
                                case R.id.btnChangePrev15 /* -1609954921 */:
                                    byte[] bArr26 = {-58, 2, 25, 0};
                                    if (m_stCarSetStatus.bDoorUnlockMode) {
                                        bArr26[3] = 0;
                                        m_stCarSetStatus.bDoorUnlockMode = false;
                                    } else {
                                        bArr26[3] = 1;
                                        m_stCarSetStatus.bDoorUnlockMode = true;
                                    }
                                    SendCmdLstToCanbus(bArr26);
                                    break;
                                case R.id.btnChangePrev16 /* -1609954920 */:
                                    byte[] bArr27 = {-58, 2, 26, 0};
                                    if (m_stCarSetStatus.bKeylessAccessLightFlash) {
                                        bArr27[3] = 0;
                                        m_stCarSetStatus.bKeylessAccessLightFlash = false;
                                    } else {
                                        bArr27[3] = 1;
                                        m_stCarSetStatus.bKeylessAccessLightFlash = true;
                                    }
                                    SendCmdLstToCanbus(bArr27);
                                    break;
                                case R.id.btnChangePrev17 /* -1609954919 */:
                                    byte[] bArr28 = {-58, 2, 27, 0};
                                    m_stCarSetStatus.iAutoInteriorIlluminationSensitivity--;
                                    if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity < 0) {
                                        m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = 0;
                                    } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity > 4) {
                                        m_stCarSetStatus.iAutoInteriorIlluminationSensitivity = 4;
                                    }
                                    bArr28[3] = (byte) m_stCarSetStatus.iAutoInteriorIlluminationSensitivity;
                                    SendCmdLstToCanbus(bArr28);
                                    break;
                                case R.id.btnChangePrev18 /* -1609954918 */:
                                    byte[] bArr29 = {-58, 2, 18, 0};
                                    m_stCarSetStatus.iAdjustAlarmVolume--;
                                    if (m_stCarSetStatus.iAdjustAlarmVolume < 0) {
                                        m_stCarSetStatus.iAdjustAlarmVolume = 0;
                                    } else if (m_stCarSetStatus.iAdjustAlarmVolume > 2) {
                                        m_stCarSetStatus.iAdjustAlarmVolume = 2;
                                    }
                                    bArr29[3] = (byte) m_stCarSetStatus.iAdjustAlarmVolume;
                                    SendCmdLstToCanbus(bArr29);
                                    break;
                                case R.id.btnChangePrev19 /* -1609954917 */:
                                    byte[] bArr30 = {-58, 2, 19, 0};
                                    if (m_stCarSetStatus.bFuelEfficiencyBacklight) {
                                        bArr30[3] = 0;
                                        m_stCarSetStatus.bFuelEfficiencyBacklight = false;
                                    } else {
                                        bArr30[3] = 1;
                                        m_stCarSetStatus.bFuelEfficiencyBacklight = true;
                                    }
                                    SendCmdLstToCanbus(bArr30);
                                    break;
                                case R.id.btnChangePrev2 /* -1609954916 */:
                                    int[] iArr21 = this.mConsoleSetLst;
                                    if (iArr21[2] > 0) {
                                        iArr21[2] = iArr21[2] - 1;
                                    } else {
                                        iArr21[2] = 2;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(2, (byte) 2, this.StrMilSwitchList[this.mConsoleSetLst[2]]);
                                    } else {
                                        setConsolItemInfor(2, (byte) 3, this.StrMilSwitchList[this.mConsoleSetLst[2]]);
                                    }
                                    break;
                                case R.id.btnChangePrev20 /* -1609954915 */:
                                    byte[] bArr31 = {-58, 2, 20, 0};
                                    if (m_stCarSetStatus.bNewMessageNotifications) {
                                        bArr31[3] = 0;
                                        m_stCarSetStatus.bNewMessageNotifications = false;
                                    } else {
                                        bArr31[3] = 1;
                                        m_stCarSetStatus.bNewMessageNotifications = true;
                                    }
                                    SendCmdLstToCanbus(bArr31);
                                    break;
                                case R.id.btnChangePrev21 /* -1609954914 */:
                                    byte[] bArr32 = {-58, 2, 21, 0};
                                    if (m_stCarSetStatus.bSpeedDistanceUnits) {
                                        bArr32[3] = 0;
                                        m_stCarSetStatus.bSpeedDistanceUnits = false;
                                    } else {
                                        bArr32[3] = 1;
                                        m_stCarSetStatus.bSpeedDistanceUnits = true;
                                    }
                                    SendCmdLstToCanbus(bArr32);
                                    break;
                                case R.id.btnChangePrev22 /* -1609954913 */:
                                    byte[] bArr33 = {-58, 2, 22, 0};
                                    if (m_stCarSetStatus.bTachometor) {
                                        bArr33[3] = 0;
                                        m_stCarSetStatus.bTachometor = false;
                                    } else {
                                        bArr33[3] = 1;
                                        m_stCarSetStatus.bTachometor = true;
                                    }
                                    SendCmdLstToCanbus(bArr33);
                                    break;
                                case R.id.btnChangePrev23 /* -1609954912 */:
                                    byte[] bArr34 = {-58, 2, 23, 0};
                                    if (m_stCarSetStatus.bWalkAwayAutoLock) {
                                        bArr34[3] = 0;
                                        m_stCarSetStatus.bWalkAwayAutoLock = false;
                                    } else {
                                        bArr34[3] = 1;
                                        m_stCarSetStatus.bWalkAwayAutoLock = true;
                                    }
                                    SendCmdLstToCanbus(bArr34);
                                    break;
                                case R.id.btnChangePrev24 /* -1609954911 */:
                                    byte[] bArr35 = {-58, 2, 28, 0};
                                    if (m_stCarSetStatus.bAutoHeadlightOnWithWiperOn) {
                                        bArr35[3] = 0;
                                        m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = false;
                                    } else {
                                        bArr35[3] = 1;
                                        m_stCarSetStatus.bAutoHeadlightOnWithWiperOn = true;
                                    }
                                    SendCmdLstToCanbus(bArr35);
                                    break;
                                case R.id.btnChangePrev25 /* -1609954910 */:
                                    byte[] bArr36 = {-58, 2, 30, 0};
                                    if (m_stCarSetStatus.bVolumeVoiceAlarmSystem) {
                                        bArr36[3] = 0;
                                        m_stCarSetStatus.bVolumeVoiceAlarmSystem = false;
                                    } else {
                                        bArr36[3] = 1;
                                        m_stCarSetStatus.bVolumeVoiceAlarmSystem = true;
                                    }
                                    SendCmdLstToCanbus(bArr36);
                                    break;
                                case R.id.btnChangePrev26 /* -1609954909 */:
                                    byte[] bArr37 = {-58, 2, 29, 0};
                                    if (m_stCarSetStatus.bEnergySavingAutomaticStart) {
                                        bArr37[3] = 0;
                                        m_stCarSetStatus.bEnergySavingAutomaticStart = false;
                                    } else {
                                        bArr37[3] = 1;
                                        m_stCarSetStatus.bEnergySavingAutomaticStart = true;
                                    }
                                    SendCmdLstToCanbus(bArr37);
                                    break;
                                case R.id.btnChangePrev27 /* -1609954908 */:
                                    byte[] bArr38 = {-58, 2, 32, 0};
                                    if (m_stCarSetStatus.bACCFrontAscertainTone) {
                                        bArr38[3] = 0;
                                        m_stCarSetStatus.bACCFrontAscertainTone = false;
                                    } else {
                                        bArr38[3] = 1;
                                        m_stCarSetStatus.bACCFrontAscertainTone = true;
                                    }
                                    SendCmdLstToCanbus(bArr38);
                                    break;
                                case R.id.btnChangePrev28 /* -1609954907 */:
                                    byte[] bArr39 = {-58, 2, 33, 0};
                                    if (m_stCarSetStatus.bPauseLKASTone) {
                                        bArr39[3] = 0;
                                        m_stCarSetStatus.bPauseLKASTone = false;
                                    } else {
                                        bArr39[3] = 1;
                                        m_stCarSetStatus.bPauseLKASTone = true;
                                    }
                                    SendCmdLstToCanbus(bArr39);
                                    break;
                                case R.id.btnChangePrev29 /* -1609954906 */:
                                    byte[] bArr40 = {-58, 2, 31, 0};
                                    m_stCarSetStatus.iSetFrontWarningDistance--;
                                    if (m_stCarSetStatus.iSetFrontWarningDistance < 0) {
                                        m_stCarSetStatus.iSetFrontWarningDistance = 0;
                                    } else if (m_stCarSetStatus.iSetFrontWarningDistance > 2) {
                                        m_stCarSetStatus.iSetFrontWarningDistance = 2;
                                    }
                                    bArr40[3] = (byte) m_stCarSetStatus.iSetFrontWarningDistance;
                                    SendCmdLstToCanbus(bArr40);
                                    break;
                                case R.id.btnChangePrev3 /* -1609954905 */:
                                    int[] iArr22 = this.mConsoleSetLst;
                                    if (iArr22[3] == 0) {
                                        iArr22[3] = 1;
                                    } else {
                                        iArr22[3] = 0;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(3, (byte) 3, this.StrOpenCloseList[this.mConsoleSetLst[3]]);
                                    } else {
                                        setConsolItemInfor(3, (byte) 1, this.StrOpenCloseList[this.mConsoleSetLst[3]]);
                                    }
                                    break;
                                case R.id.btnChangePrev30 /* -1609954904 */:
                                    byte[] bArr41 = {-58, 2, 34, 0};
                                    m_stCarSetStatus.iMinorLaneSystemSettings--;
                                    if (m_stCarSetStatus.iMinorLaneSystemSettings < 0) {
                                        m_stCarSetStatus.iMinorLaneSystemSettings = 0;
                                    } else if (m_stCarSetStatus.iMinorLaneSystemSettings > 2) {
                                        m_stCarSetStatus.iMinorLaneSystemSettings = 2;
                                    }
                                    bArr41[3] = (byte) m_stCarSetStatus.iMinorLaneSystemSettings;
                                    SendCmdLstToCanbus(bArr41);
                                    break;
                                case R.id.btnChangePrev31 /* -1609954903 */:
                                    byte[] bArr42 = {-58, 2, 35, 0};
                                    if (m_stCarSetStatus.Speedtips) {
                                        bArr42[3] = 0;
                                        m_stCarSetStatus.Speedtips = false;
                                    } else {
                                        bArr42[3] = 1;
                                        m_stCarSetStatus.Speedtips = true;
                                    }
                                    SendCmdLstToCanbus(bArr42);
                                    break;
                                case R.id.btnChangePrev32 /* -1609954902 */:
                                    byte[] bArr43 = {-58, 2, 85, 0};
                                    if (m_stCarSetStatus.iLanIdx == 1) {
                                        bArr43[3] = 0;
                                        m_stCarSetStatus.iLanIdx = 0;
                                    } else {
                                        bArr43[3] = 1;
                                        m_stCarSetStatus.iLanIdx = 1;
                                    }
                                    SendCmdLstToCanbus(bArr43);
                                    break;
                                case R.id.btnChangePrev33 /* -1609954901 */:
                                    byte[] bArr44 = {-58, 2, 36, 0};
                                    if (m_stCarSetStatus.WearningBack) {
                                        bArr44[3] = 0;
                                        m_stCarSetStatus.WearningBack = false;
                                    } else {
                                        bArr44[3] = 1;
                                        m_stCarSetStatus.WearningBack = true;
                                    }
                                    SendCmdLstToCanbus(bArr44);
                                    break;
                                case R.id.btnChangePrev34 /* -1609954900 */:
                                    byte[] bArr45 = {-58, 2, 37, 0};
                                    if (m_stCarSetStatus.RemteControl) {
                                        bArr45[3] = 0;
                                        m_stCarSetStatus.RemteControl = false;
                                    } else {
                                        bArr45[3] = 1;
                                        m_stCarSetStatus.RemteControl = true;
                                    }
                                    SendCmdLstToCanbus(bArr45);
                                    break;
                                case R.id.btnChangePrev35 /* -1609954899 */:
                                    byte[] bArr46 = {-58, 2, 38, 0};
                                    if (m_stCarSetStatus.HandShank) {
                                        bArr46[3] = 0;
                                        m_stCarSetStatus.HandShank = false;
                                    } else {
                                        bArr46[3] = 1;
                                        m_stCarSetStatus.HandShank = true;
                                    }
                                    SendCmdLstToCanbus(bArr46);
                                    break;
                                case R.id.btnChangePrev36 /* -1609954898 */:
                                    byte[] bArr47 = {-58, 2, 39, 0};
                                    if (m_stCarSetStatus.drivestyle) {
                                        bArr47[3] = 0;
                                        m_stCarSetStatus.drivestyle = false;
                                    } else {
                                        bArr47[3] = 1;
                                        m_stCarSetStatus.drivestyle = true;
                                    }
                                    SendCmdLstToCanbus(bArr47);
                                    break;
                                case R.id.btnChangePrev37 /* -1609954897 */:
                                    byte[] bArr48 = {-58, 2, 40, 0};
                                    if (m_stCarSetStatus.inOutSeat) {
                                        bArr48[3] = 0;
                                        m_stCarSetStatus.inOutSeat = false;
                                    } else {
                                        bArr48[3] = 1;
                                        m_stCarSetStatus.inOutSeat = true;
                                    }
                                    SendCmdLstToCanbus(bArr48);
                                    break;
                                case R.id.btnChangePrev4 /* -1609954896 */:
                                    int[] iArr23 = this.mConsoleSetLst;
                                    if (iArr23[4] == 0) {
                                        iArr23[4] = 1;
                                    } else {
                                        iArr23[4] = 0;
                                    }
                                    if (this.mCarType == 337) {
                                        setConsolItemInfor(4, (byte) 30, this.StrKeylessVolume[this.mConsoleSetLst[4]]);
                                    } else {
                                        setConsolItemInfor(4, (byte) 12, this.StrKeylessVolume[this.mConsoleSetLst[4]]);
                                    }
                                    break;
                                case R.id.btnChangePrev5 /* -1609954895 */:
                                    int[] iArr24 = this.mConsoleSetLst;
                                    if (iArr24[5] == 0) {
                                        iArr24[5] = 1;
                                    } else {
                                        iArr24[5] = 0;
                                    }
                                    setConsolItemInfor(5, (byte) 13, this.StrOpenCloseList[iArr24[5]]);
                                    break;
                                case R.id.btnChangePrev6 /* -1609954894 */:
                                    int[] iArr25 = this.mConsoleSetLst;
                                    if (iArr25[6] < 0 || iArr25[6] == 0) {
                                        iArr25[6] = 2;
                                    } else {
                                        iArr25[6] = iArr25[6] - 1;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(6, (byte) 1, this.StrTimeList0[this.mConsoleSetLst[6]]);
                                    } else {
                                        setConsolItemInfor(6, (byte) 4, this.StrTimeList0[this.mConsoleSetLst[6]]);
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
                                        setConsolItemInfor(7, (byte) 2, this.StrTimeList1[this.mConsoleSetLst[7]]);
                                    } else {
                                        setConsolItemInfor(7, (byte) 5, this.StrTimeList1[this.mConsoleSetLst[7]]);
                                    }
                                    break;
                                case R.id.btnChangePrev8 /* -1609954892 */:
                                    int[] iArr27 = this.mConsoleSetLst;
                                    if (iArr27[8] > 0) {
                                        iArr27[8] = iArr27[8] - 1;
                                    } else {
                                        iArr27[8] = 4;
                                    }
                                    setConsolItemInfor(8, (byte) 6, this.StrAutoLightList[iArr27[8]]);
                                    break;
                                case R.id.btnChangePrev9 /* -1609954891 */:
                                    int[] iArr28 = this.mConsoleSetLst;
                                    if (iArr28[9] == 0) {
                                        iArr28[9] = 1;
                                    } else {
                                        iArr28[9] = 0;
                                    }
                                    if (this.mCarType == 58) {
                                        setConsolItemInfor(9, (byte) 4, this.StrOpenCloseList[this.mConsoleSetLst[9]]);
                                    } else {
                                        setConsolItemInfor(9, (byte) 10, this.StrOpenCloseList[this.mConsoleSetLst[9]]);
                                    }
                                    break;
                            }
                            break;
                    }
                }
            } else {
                SendCmdLstToCanbus(new byte[]{-58, 2, 14, 0});
            }
        } else if (this.mCarType == 58) {
            SendCmdLstToCanbus_daojun(new byte[]{110, 2, 3, 0});
        } else {
            sendConsoleCmd((byte) 15, (byte) 1);
        }
        OnRefreshCarSetInofo();
    }

    private void setConsolItemInfor(int itemIdx, byte cmd, String str) {
        View view;
        if (getActivity() == null || (view = this.mView) == null) {
            return;
        }
        int[] iArr = {R.id.tvItemName0, R.id.tvItemName1, R.id.tvItemName2, R.id.tvItemName3, R.id.tvItemName4, R.id.tvItemName5, R.id.tvItemName6, R.id.tvItemName7, R.id.tvItemName8, R.id.tvItemName9, R.id.tvItemName10, R.id.tvItemName11, R.id.tvItemName12, R.id.tvItemName13};
        if (itemIdx >= 0 && itemIdx < 14) {
            ((TextView) view.findViewById(iArr[itemIdx])).setText(str);
        }
        sendConsoleCmd(cmd, (byte) (this.mConsoleSetLst[itemIdx] & 255));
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
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentHondaSiyu16Setting.TAG, "****action**** = " + action);
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                Log.i(FragmentHondaSiyu16Setting.TAG, "****CAN_CAR_DATA_INFO_EVT****");
                FragmentHondaSiyu16Setting.this.mhandler.sendMessage(FragmentHondaSiyu16Setting.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstYouhaolichengInfoIdx1() {
        this.m_stYouhaolichengInfoIdx1 = SiyuCan.GetstYouhaolichengInfoIdx1();
    }

    public void GetstYouhaolichengInfoIdx2() {
        this.m_stYouhaolichengInfoIdx2 = SiyuCan.GetstYouhaolichengInfoIdx2();
    }

    public void GetstYageSetInfo() {
        m_stCarSetStatus = SiyuCan.GetstYageSetInfo();
    }

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(iResID)) == null) {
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
        String str8 = TAG;
        Log.i(str8, "****OnRefreshCarSetInofo****");
        if (getActivity() == null || this.mView == null) {
            return;
        }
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
            String[] strArr = this.StrOutTempList;
            if (i8 < strArr.length) {
                this.mConsoleSetLst[0] = i8;
                textView.setText(strArr[i8]);
            }
        }
        int i9 = m_stCarSetStatus.byTripAResetTiming;
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvItemName1);
        if (textView2 != null && i9 >= 0) {
            String[] strArr2 = this.StrMilSwitchList;
            if (i9 < strArr2.length) {
                this.mConsoleSetLst[1] = i9;
                textView2.setText(strArr2[i9]);
            }
        }
        int i10 = m_stCarSetStatus.byTripBResetTiming;
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvItemName2);
        if (textView3 != null && i10 >= 0) {
            String[] strArr3 = this.StrMilSwitchList;
            if (i10 < strArr3.length) {
                this.mConsoleSetLst[2] = i10;
                textView3.setText(strArr3[i10]);
            }
        }
        int i11 = m_stCarSetStatus.byFuelbacklight;
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvItemName3);
        if (textView4 != null && i11 >= 0) {
            String[] strArr4 = this.StrOpenCloseList;
            if (i11 < strArr4.length) {
                this.mConsoleSetLst[3] = i11;
                textView4.setText(strArr4[i11]);
            }
        }
        int i12 = m_stCarSetStatus.byKeylessaccessbeepvolume;
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvItemName4);
        if (textView5 != null && i12 >= 0) {
            String[] strArr5 = this.StrKeylessVolume;
            if (i12 < strArr5.length) {
                this.mConsoleSetLst[4] = i12;
                textView5.setText(strArr5[i12]);
            }
        }
        int i13 = m_stCarSetStatus.byKeylessaccessbeep;
        TextView textView6 = (TextView) this.mView.findViewById(R.id.tvItemName5);
        if (textView6 != null && i13 >= 0) {
            String[] strArr6 = this.StrOpenCloseList;
            if (i13 < strArr6.length) {
                this.mConsoleSetLst[5] = i13;
                textView6.setText(strArr6[i13]);
            }
        }
        int i14 = m_stCarSetStatus.byInteriorLightDimmingTime;
        TextView textView7 = (TextView) this.mView.findViewById(R.id.tvItemName6);
        if (textView7 != null && i14 >= 0) {
            String[] strArr7 = this.StrTimeList0;
            if (i14 < strArr7.length) {
                this.mConsoleSetLst[6] = i14;
                textView7.setText(strArr7[i14]);
            }
        }
        int i15 = m_stCarSetStatus.byHeadLightautoofftime;
        TextView textView8 = (TextView) this.mView.findViewById(R.id.tvItemName7);
        if (textView8 != null && i15 >= 0) {
            String[] strArr8 = this.StrTimeList1;
            if (i15 < strArr8.length) {
                this.mConsoleSetLst[7] = i15;
                textView8.setText(strArr8[i15]);
            }
        }
        int i16 = m_stCarSetStatus.byAutolightSensitivity;
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvItemName8);
        if (textView9 != null && i16 >= 0) {
            String[] strArr9 = this.StrAutoLightList;
            if (i16 < strArr9.length) {
                this.mConsoleSetLst[8] = i16;
                textView9.setText(strArr9[i16]);
            }
        }
        int i17 = m_stCarSetStatus.byKeylesslockanswerback;
        TextView textView10 = (TextView) this.mView.findViewById(R.id.tvItemName9);
        if (textView10 != null && i17 >= 0) {
            String[] strArr10 = this.StrOpenCloseList;
            if (i17 < strArr10.length) {
                this.mConsoleSetLst[9] = i17;
                textView10.setText(strArr10[i17]);
            }
        }
        int i18 = m_stCarSetStatus.byKeyandremoteunlockmode;
        TextView textView11 = (TextView) this.mView.findViewById(R.id.tvItemName10);
        if (textView11 != null && i18 >= 0) {
            String[] strArr11 = this.StrKeyRemoteUnlock;
            if (i18 < strArr11.length) {
                this.mConsoleSetLst[10] = i18;
                textView11.setText(strArr11[i18]);
            }
        }
        int i19 = m_stCarSetStatus.bySecurityrelocktimer;
        TextView textView12 = (TextView) this.mView.findViewById(R.id.tvItemName11);
        if (textView12 != null && i19 >= 0) {
            String[] strArr12 = this.StrTimeList2;
            if (i19 < strArr12.length) {
                this.mConsoleSetLst[11] = i19;
                textView12.setText(strArr12[i19]);
            }
        }
        int i20 = m_stCarSetStatus.byAutoDoorUnLockWith;
        TextView textView13 = (TextView) this.mView.findViewById(R.id.tvItemName12);
        if (textView13 != null && i20 >= 0) {
            String[] strArr13 = this.StrAutoDoorUnlock;
            if (i20 < strArr13.length) {
                this.mConsoleSetLst[12] = i20;
                textView13.setText(strArr13[i20]);
            }
        }
        int i21 = m_stCarSetStatus.byAutoDoorLockWith;
        TextView textView14 = (TextView) this.mView.findViewById(R.id.tvItemName13);
        if (textView14 != null && i21 >= 0) {
            String[] strArr14 = this.StrAutoDoorLock;
            if (i21 < strArr14.length) {
                this.mConsoleSetLst[13] = i21;
                textView14.setText(strArr14[i21]);
            }
        }
        WgtSetText(R.id.tvItemName14, m_stCarSetStatus.bRemoteStartSystemOnOff ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName15, m_stCarSetStatus.bDoorUnlockMode ? "driver door" : "all doors");
        WgtSetText(R.id.tvItemName16, m_stCarSetStatus.bKeylessAccessLightFlash ? "ON" : "OFF");
        String str11 = "min";
        String str12 = "mid";
        if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 1) {
            str7 = "low";
        } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 2) {
            str7 = "mid";
        } else if (m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 3) {
            str7 = "high";
        } else {
            str7 = m_stCarSetStatus.iAutoInteriorIlluminationSensitivity == 4 ? "max" : "min";
        }
        WgtSetText(R.id.tvItemName17, str7);
        if (m_stCarSetStatus.iAdjustAlarmVolume != 1) {
            str11 = m_stCarSetStatus.iAdjustAlarmVolume == 2 ? "low" : "high";
        }
        WgtSetText(R.id.tvItemName18, str11);
        WgtSetText(R.id.tvItemName19, m_stCarSetStatus.bFuelEfficiencyBacklight ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName20, m_stCarSetStatus.bNewMessageNotifications ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName21, m_stCarSetStatus.bSpeedDistanceUnits ? "mph miles" : "km/h km");
        WgtSetText(R.id.tvItemName22, m_stCarSetStatus.bTachometor ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName23, m_stCarSetStatus.bWalkAwayAutoLock ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName24, m_stCarSetStatus.bAutoHeadlightOnWithWiperOn ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName25, m_stCarSetStatus.bVolumeVoiceAlarmSystem ? "high" : "low");
        WgtSetText(R.id.tvItemName26, m_stCarSetStatus.bEnergySavingAutomaticStart ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName27, m_stCarSetStatus.bACCFrontAscertainTone ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName28, m_stCarSetStatus.bPauseLKASTone ? "ON" : "OFF");
        if (m_stCarSetStatus.iSetFrontWarningDistance != 1) {
            str12 = m_stCarSetStatus.iSetFrontWarningDistance == 2 ? "near" : "far";
        }
        WgtSetText(R.id.tvItemName29, str12);
        if (m_stCarSetStatus.iMinorLaneSystemSettings == 1) {
            string = getString(R.string.lbl_wide);
        } else if (m_stCarSetStatus.iMinorLaneSystemSettings == 2) {
            string = getString(R.string.lbl_warning_only);
        } else {
            string = getString(R.string.lbl_middle);
        }
        WgtSetText(R.id.tvItemName30, string);
        WgtSetText(R.id.tvItemName31, m_stCarSetStatus.Speedtips ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName32, m_stCarSetStatus.iLanIdx == 0 ? "中文" : "English");
        WgtSetText(R.id.tvItemName33, m_stCarSetStatus.WearningBack ? "ON" : "OFF");
        if (m_stCarSetStatus.RemteControl) {
            string2 = getString(R.string.lbl_unlock);
        } else {
            string2 = getString(R.string.lbl_anytime);
        }
        WgtSetText(R.id.tvItemName34, string2);
        WgtSetText(R.id.tvItemName35, m_stCarSetStatus.HandShank ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName36, m_stCarSetStatus.drivestyle ? "ON" : "OFF");
        WgtSetText(R.id.tvItemName37, m_stCarSetStatus.inOutSeat ? "ON" : "OFF");
    }
}
