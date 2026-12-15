package com.szchoiceway.canbus.BENZ;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BgPorscheCayenneCan extends BaseCanNew {
    public static final byte CAN_CDC_PLAY_INFO_CMD = 49;
    public static final byte CAN_CDC_STATUS_INFO_CMD = 50;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_OIL_OUTSIDETEMP_CMD = 2;
    public static final byte CAN_PWR_AMP_INFO_CMD = 64;
    public static final byte CAN_VERSION_CMD = 113;
    public static final byte CAN_WHEEL_TRACK_CMD = 5;
    private static final int SEND_LINK_KEY = 4352;
    private static final String TAG = "BgPorscheCayenneCan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 8248;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    double gpsBearOld;
    private int iLeftTempVal;
    private int iOusideTempOld;
    int iOutsideTmpBK;
    public int[] iRadarArray;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private int miValidMode;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[12];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_camry_low;
    }

    public BgPorscheCayenneCan(Context context) {
        super(context);
        this.mRightLightOn = false;
        this.mLeftLightOn = false;
        this.mShowRearAir = false;
        this.bSimple360Switch = false;
        this.outsideTempOld = "--";
        this.mIsManualAir = false;
        this.iLeftTempVal = -1;
        this.iRightTempVal = -1;
        this.mlytHighLanderRearAir = null;
        this.m_byRearLeftTemp = 0;
        this.iRadarArray = new int[5];
        this.iOutsideTmpBK = 0;
        this.iOusideTempOld = -1;
        this.miValidMode = -1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BgPorscheCayenneCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    BgPorscheCayenneCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    BgPorscheCayenneCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != BgPorscheCayenneCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i != 4352) {
                        if (i != BgPorscheCayenneCan.WHAT_SEND_ARM_SYS_TIME_EVT) {
                            return;
                        }
                        BgPorscheCayenneCan.this.sendSysRTCTimerToCan();
                        return;
                    } else {
                        BgPorscheCayenneCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                        BgPorscheCayenneCan.this.mHandler.removeMessages(4352);
                        BgPorscheCayenneCan.this.mHandler.sendEmptyMessageDelayed(4352, 8000L);
                        return;
                    }
                }
                if (BgPorscheCayenneCan.this.bFirstPowerOn) {
                    BgPorscheCayenneCan.this.bFirstPowerOn = false;
                    BgPorscheCayenneCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    BgPorscheCayenneCan.this.SendCmdLstToCanbus(new byte[]{-122, 1, 1});
                    BgPorscheCayenneCan.this.sendQToCan((byte) 49, (byte) 0);
                    BgPorscheCayenneCan.this.sendQToCan((byte) 50, (byte) 0);
                    BgPorscheCayenneCan.this.sendQToCan((byte) 64, (byte) 0);
                    BgPorscheCayenneCan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 1});
                    BgPorscheCayenneCan.this.LoadCanSndSet();
                }
            }
        };
        this.gpsBearOld = -1.0d;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 10;
        iArr[2] = 40;
        iArr[3] = 90;
        iArr[4] = 110;
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4352, 2000L);
        Log.i(TAG, "***onCreate****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            bFirstRecVWAir = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bAccAnimStatus = true;
            return;
        }
        this.bAccAnimStatus = false;
        mbyDoorData = (byte) 0;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(11);
        bArr[3] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 10);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 0);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 0);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 0);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 0);
            m_stBasicInfo.byMuteOn = this.mProvider.getRecordInteger(SysProviderOpt.SET_MUTE_ON_CAN, 0);
            m_stBasicInfo.byLoopbacksoundVal = this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 1);
            m_stBasicInfo.byAudioPilot = this.mProvider.getRecordInteger(SysProviderOpt.SET_AUDIO_PILOT_CAN, 1);
        }
        byte[] bArr = {-123, 2, 1, 0};
        bArr[3] = (byte) m_stBasicInfo.iMainVol;
        SendCmdLstToCanbus(bArr);
        bArr[2] = 2;
        bArr[3] = (byte) m_stBasicInfo.iBassVol;
        SendCmdLstToCanbus(bArr);
        bArr[2] = 3;
        bArr[3] = (byte) m_stBasicInfo.iBassVol;
        SendCmdLstToCanbus(bArr);
        bArr[2] = 4;
        bArr[3] = (byte) m_stBasicInfo.iBALVol;
        SendCmdLstToCanbus(bArr);
        bArr[2] = 5;
        bArr[3] = (byte) m_stBasicInfo.iFADVol;
        SendCmdLstToCanbus(bArr);
        bArr[2] = 6;
        bArr[3] = (byte) (m_stBasicInfo.byMuteOn == 1 ? 1 : 0);
        SendCmdLstToCanbus(bArr);
        bArr[2] = 7;
        bArr[3] = (byte) (m_stBasicInfo.byLoopbacksoundVal == 1 ? 1 : 0);
        SendCmdLstToCanbus(bArr);
        bArr[2] = 9;
        bArr[3] = (byte) (m_stBasicInfo.byAudioPilot == 1 ? 1 : 0);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.BgPorscheCayenneCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BgPorscheCayenneCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BgPorscheCayenneCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BgPorscheCayenneCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BgPorscheCayenneCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleOilOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanPwrAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 113) {
                                OnHandleCanVersionCmd(bydata);
                            } else if (b == 49) {
                                OnHandleCanCDCPlayInfoCmd(bydata);
                            } else {
                                if (b != 50) {
                                    return;
                                }
                                OnHandleCanCDCStatusInfoCmd(bydata);
                            }
                        }

                        public void OnHandleCanCDCPlayInfoCmd(byte[] bydata) {
                            Log.i(BgPorscheCayenneCan.TAG, "OnHandleCanCDCPlayInfoCmd: " + EventUtils.bytesToHexString(bydata));
                        }

                        public void OnHandleCanCDCStatusInfoCmd(byte[] bydata) {
                            Log.i(BgPorscheCayenneCan.TAG, "OnHandleCanCDCStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(BgPorscheCayenneCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            BgPorscheCayenneCan.m_stBasicInfo.iMainVol = bydata[3] & 255;
                            BgPorscheCayenneCan.m_stBasicInfo.iBassVol = bydata[4] & 255;
                            BgPorscheCayenneCan.m_stBasicInfo.iTrebleVol = bydata[5] & 255;
                            BgPorscheCayenneCan.m_stBasicInfo.iBALVol = bydata[6] & 255;
                            BgPorscheCayenneCan.m_stBasicInfo.iFADVol = bydata[7] & 255;
                            BgPorscheCayenneCan.m_stBasicInfo.byMuteOn = (bydata[8] & 8) >> 3;
                            BgPorscheCayenneCan.m_stBasicInfo.byLoopbacksoundVal = (bydata[8] & 4) >> 2;
                            BgPorscheCayenneCan.m_stBasicInfo.byAudioPilot = bydata[8] & 1;
                            BgPorscheCayenneCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleOilOutSideTempCmd(byte[] bydata) {
                            BgPorscheCayenneCan.m_stBasicInfo.iOilMile = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = (bydata[5] & 128) > 0 ? 32768 - ((bydata[6] & 255) | ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) : ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            if (BgPorscheCayenneCan.this.iOusideTempOld != i) {
                                BgPorscheCayenneCan.this.iOusideTempOld = i;
                                String strLoadTempText = EventUtils.LoadTempText(BgPorscheCayenneCan.this.mContext, String.format("%.1f°C", Float.valueOf((float) (((double) i) / 10.0d))), BgPorscheCayenneCan.this.mbTmpUnitC);
                                Log.i(BgPorscheCayenneCan.TAG, "iOutsideTemp = " + strLoadTempText);
                                Intent intent = new Intent(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_STR);
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                BgPorscheCayenneCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            BgPorscheCayenneCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCanNew.m_iWheelTrackData;
                            if ((BaseCanNew.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (int) (((double) (BaseCanNew.m_iWheelTrackData - 128)) / 1.3d);
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((int) (((double) i) / 1.3d), 7);
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(BgPorscheCayenneCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(BgPorscheCayenneCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        }
                                        if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 12;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 4) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 5) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(BgPorscheCayenneCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                BgPorscheCayenneCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            Log.i(BgPorscheCayenneCan.TAG, "OnHandleCanVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = bydata.length > 11 ? ((int) bydata[3]) + "" + ((int) bydata[4]) + "" + (((bydata[5] / 16) * 10) + (bydata[5] % 16)) + "-" + (((bydata[6] / 16) * 10) + (bydata[6] % 16)) + "-" + (((bydata[7] / 16) * 10) + (bydata[7] % 16)) + "V" + ((int) bydata[9]) + ((int) bydata[10]) + ((int) bydata[11]) : "";
                            Log.i(BgPorscheCayenneCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopProcessCmdThread() {
        if (this.mProcessHandler != null) {
            this.mProcessHandler.sendEmptyMessage(256);
        }
    }

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        return languageEnv != null && languageEnv.trim().equals("zh-CN");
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

    public static int getmCurLamp() {
        return mCurLamp;
    }

    public void setmCurLamp(int mCurLamp2) {
        mCurLamp = mCurLamp2;
    }

    public static byte[] getmSeatData() {
        return mSeatData;
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendRadioInfo(int mode) {
        if (mApp == null || mApp.getEvtService() == null || mode != 1) {
            return;
        }
        try {
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 4, 0, 0, 0, -1};
            if (((byte) mApp.getEvtService().getRadioBand()) <= 2) {
                bArr[2] = 1;
                int radioFreq = mApp.getEvtService().getRadioFreq() / 10;
                bArr[3] = (byte) ((radioFreq >> 8) & 255);
                bArr[4] = (byte) (radioFreq & 255);
            } else {
                bArr[2] = 2;
                bArr[3] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[4] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendMediaInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            int validMode = mApp.getEvtService().getValidMode();
            if (validMode == 11 || validMode == 10) {
                byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 4, 0, 0, 0, -1};
                int validCurTrack = mApp.getEvtService().getValidCurTrack() + 1;
                mApp.getEvtService().getValidTotTrack();
                getSecFromPosition(mApp.getEvtService().getValidCurTime());
                getMinFromPosition(mApp.getEvtService().getValidCurTime());
                bArr[2] = 4;
                bArr[3] = (byte) ((validCurTrack >> 8) & 255);
                bArr[4] = (byte) (validCurTrack & 255);
                SendCmdLstToCanbus(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            SendModeInfo(this.miValidMode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 4, 9, -1, -1, -1});
            return;
        }
        if (iMode == 1 || iMode == 10 || iMode == 11) {
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 4, 10, -1, -1, -1});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 4, 10, -1, -1, -1});
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 4, 11, -1, -1, -1});
        } else {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 4, 9, -1, -1, -1});
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void onHandleGpsEvent(double gpsBear) {
        if (this.gpsBearOld != gpsBear) {
            this.gpsBearOld = gpsBear;
            byte[] bArr = {-58, 2, 16, 0};
            if (gpsBear == 0.0d || gpsBear == 360.0d) {
                bArr[3] = 1;
            } else if (gpsBear > 0.0d && gpsBear < 90.0d) {
                bArr[3] = 2;
            } else if (gpsBear == 90.0d) {
                bArr[3] = 3;
            } else if (gpsBear > 90.0d && gpsBear < 180.0d) {
                bArr[3] = 4;
            } else if (gpsBear == 180.0d) {
                bArr[3] = 5;
            } else if (gpsBear > 180.0d && gpsBear < 270.0d) {
                bArr[3] = 6;
            } else if (gpsBear == 270.0d) {
                bArr[3] = 7;
            } else if (gpsBear <= 270.0d || gpsBear >= 360.0d) {
                bArr[3] = 0;
            } else {
                bArr[3] = 8;
            }
            SendCmdLstToCanbus(bArr);
        }
    }
}
