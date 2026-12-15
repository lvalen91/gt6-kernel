package com.szchoiceway.canbus.RiChan;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XCRichanTEANACan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 5;
    public static final byte CAN_AIR_REAR_INFO_CMD = 6;
    public static final byte CAN_BASIC_INFO_CMD = 4;
    public static final byte CAN_CAR_AMP_INFO_CMD = 19;
    public static final byte CAN_CAR_CONTROL_INFO_CMD = 48;
    public static final byte CAN_CAR_MILE_INFO_CMD = 51;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 11;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_PANEL_KEY_CMD = 2;
    public static final byte CAN_VERSION_CMD = 113;
    public static final byte CAN_WHEEL_INFO_CMD = 9;
    private static final String TAG = "XCRichanTEANACan";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_REQUEST_SPEED_ENGINH_INFO_EVT = 4232;
    private static final int WHAT_REQUEST_SPEED_INFO_EVT = 4240;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static int mCurLamp;
    private boolean bSimple360Switch;
    private int iLeftTempVal;
    int iOutsideTmpBK;
    private int iRightTempVal;
    private Handler mHandler;
    private boolean mIsManualAir;
    private boolean mLeftLightOn;
    private boolean mRightLightOn;
    private boolean mShowRearAir;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private String sOutsideTempOld;
    private static byte[] mAirDataold = new byte[10];
    private static byte[] mAirRearDataold = new byte[10];
    private static byte[] mAirData = new byte[10];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];

    public XCRichanTEANACan(Context context) {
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
        this.iOutsideTmpBK = 0;
        this.sOutsideTempOld = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCRichanTEANACan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XCRichanTEANACan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    XCRichanTEANACan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i == XCRichanTEANACan.WHAT_SEND_CAN_SYS_TIME_EVT && XCRichanTEANACan.this.bFirstPowerOn) {
                    XCRichanTEANACan.this.bFirstPowerOn = false;
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 4});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 5});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 6});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 19});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 48});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 51});
                    XCRichanTEANACan.this.SendCmdLstToCanbus(new byte[]{-15, 1, 113});
                }
            }
        };
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_ENGINH_INFO_EVT, 800L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_SPEED_INFO_EVT, 800L);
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
    public int getAirLayoutId() {
        return this.mCarType == 251 ? R.layout.activity_air_pathfinder_hi_xc : R.layout.activity_air_camry_low;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    public void sendQToCan(byte byItem, byte byItemArgument) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byItemArgument;
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XCRichanTEANACan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XCRichanTEANACan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCRichanTEANACan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XCRichanTEANACan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XCRichanTEANACan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleCanPanelKeyCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanAirCmd(bydata);
                                return;
                            }
                            if (b == 6) {
                                OnHandleCanAirRearCmd(bydata);
                                return;
                            }
                            if (b == 9) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 11) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 19) {
                                OnHandleCarAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanControlCmd(bydata);
                            } else if (b == 51) {
                                OnHandleCanMileInfoCmd(bydata);
                            } else {
                                if (b != 113) {
                                    return;
                                }
                                OnHandleCanVersionCmd(bydata);
                            }
                        }

                        public void OnHandleCanMileInfoCmd(byte[] bydata) {
                            XCRichanTEANACan.m_stBasicInfo.iMileagemay = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            XCRichanTEANACan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanControlCmd(byte[] bydata) {
                            Log.i(XCRichanTEANACan.TAG, "OnHandleCanControlCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bAutoInteriorIllumination = true;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bAutoInteriorIllumination = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bSpeedSensingWiperInterval = true;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bSpeedSensingWiperInterval = false;
                            }
                            XCRichanTEANACan.m_stBasicInfo.iLightSensitivity = (bydata[3] >> 5) & 3;
                            if ((bydata[3] & 8) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bIntelligentKeyLockUnlock = true;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bIntelligentKeyLockUnlock = false;
                            }
                            XCRichanTEANACan.m_stBasicInfo.iLightOffdelay = bydata[4] & 15;
                            XCRichanTEANACan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(XCRichanTEANACan.TAG, "OnHandleAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            XCRichanTEANACan.m_stBasicInfo.bVOLUME = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bBASS = (bydata[4] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bBASS = bydata[4] & 255;
                            }
                            if ((bydata[5] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bTREBLE = (bydata[5] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bTREBLE = bydata[5] & 255;
                            }
                            if ((bydata[6] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bBAL = (bydata[6] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bBAL = bydata[6] & 255;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bFAD = (bydata[7] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bFAD = bydata[7] & 255;
                            }
                            if ((bydata[8] & 128) > 0) {
                                XCRichanTEANACan.m_stBasicInfo.bSurroundVolume = (bydata[8] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanTEANACan.m_stBasicInfo.bSurroundVolume = bydata[8] & 255;
                            }
                            XCRichanTEANACan.m_stBasicInfo.bBOSECenterpoint = (bydata[9] & 128) > 0;
                            XCRichanTEANACan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[9] & 3;
                            XCRichanTEANACan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanAirRearCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if (XCRichanTEANACan.this.mCarType == 251) {
                                XCRichanTEANACan.this.mCarAirState.bRearMaxFanLevel = 5;
                            }
                            XCRichanTEANACan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            if ((bydata[4] & 64) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            int i = bydata[5] & 255;
                            String str = "";
                            if (i != 0 && i >= 1 && i <= 29) {
                                str = ((((double) (i - 1)) * 0.5d) + 18.0d) + "°C";
                            }
                            XCRichanTEANACan.this.mCarAirState.m_byRearLeftTemp = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), str, XCRichanTEANACan.this.mbTmpUnitC);
                            boolean z = false;
                            for (int i2 = 0; i2 < 6; i2++) {
                                if (bydata[i2] != XCRichanTEANACan.mAirRearDataold[i2]) {
                                    z = true;
                                }
                                XCRichanTEANACan.mAirRearDataold[i2] = bydata[i2];
                            }
                            if (z) {
                                XCRichanTEANACan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void OnHandleCanPanelKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XCRichanTEANACan.TAG, "Panel iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 37;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 38;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 39;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 40;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 41;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 42;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 105;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 12;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 13) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 1;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 16 || BaseCanNew.iCanCar_button == 17 || BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 0;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCanCar_button == 48) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 18;
                            } else if (BaseCanNew.iCanCar_button == 49) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 19;
                            } else if (BaseCanNew.iCanCar_button == 50) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 3;
                            } else if (BaseCanNew.iCanCar_button == 51) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.g_byKeyVal = 2;
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XCRichanTEANACan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XCRichanTEANACan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCanNew.m_iWheelTrackData;
                            if ((BaseCanNew.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (127 - (255 - BaseCanNew.m_iWheelTrackData)) / 3;
                            } else {
                                iBIT_ON = BaseCanNew.BIT_ON((127 - BaseCanNew.m_iWheelTrackData) / 3, 7);
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(XCRichanTEANACan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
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
                                    Log.i(XCRichanTEANACan.TAG, "OnHandleCanKeyCmd iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 18;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 19;
                                        } else if (BaseCanNew.iCanCar_button == 3) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 4) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 5) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 22;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCanNew.receive_can_key_time++;
                                if (BaseCanNew.iCanCar_button == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 18;
                                } else if (BaseCanNew.iCanCar_button == 2) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCanNew.g_byKeyVal = 19;
                                } else if (BaseCanNew.iCanCar_button == 7) {
                                    if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 0;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 3) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 7;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 4) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XCRichanTEANACan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XCRichanTEANACan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[4] & 252);
                            BaseCanNew.mbyDoorData = (byte) (BaseCanNew.mbyDoorData & 248);
                            if ((bydata[4] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[4] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if ((bydata[4] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[4] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[4] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            Log.i(XCRichanTEANACan.TAG, "mbyDoorData: " + ((int) BaseCanNew.mbyDoorData));
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XCRichanTEANACan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            Log.i(XCRichanTEANACan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bAcOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bDualOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bRearOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCRichanTEANACan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bOutCircleOn = false;
                            }
                            XCRichanTEANACan.this.mCarAirState.bFunDirectHead = false;
                            XCRichanTEANACan.this.mCarAirState.bFunDirectLevel = false;
                            XCRichanTEANACan.this.mCarAirState.bFunDirectFoot = false;
                            int i = (bydata[4] & 240) >> 4;
                            if (i == 1) {
                                XCRichanTEANACan.this.mCarAirState.bFunDirectLevel = true;
                            } else if (i == 2) {
                                XCRichanTEANACan.this.mCarAirState.bFunDirectLevel = true;
                                XCRichanTEANACan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 3) {
                                XCRichanTEANACan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 4) {
                                XCRichanTEANACan.this.mCarAirState.bFunDirectHead = true;
                                XCRichanTEANACan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 5) {
                                XCRichanTEANACan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bFunDirectHead = false;
                                XCRichanTEANACan.this.mCarAirState.bFunDirectLevel = false;
                                XCRichanTEANACan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XCRichanTEANACan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (XCRichanTEANACan.this.mCarAirState.byFunStrength > 0) {
                                XCRichanTEANACan.this.mCarAirState.bAirOn = true;
                            } else {
                                XCRichanTEANACan.this.mCarAirState.bAirOn = false;
                            }
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            int i2 = bydata[7] & 255;
                            if ((bydata[7] & 128) > 0) {
                                str = (i2 + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i2 + "℃";
                            }
                            if (!XCRichanTEANACan.this.sOutsideTempOld.equals(str)) {
                                XCRichanTEANACan.this.sOutsideTempOld = str;
                                String strLoadTempText = EventUtils.LoadTempText(XCRichanTEANACan.this.mContext, str, XCRichanTEANACan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                XCRichanTEANACan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            boolean z = false;
                            for (int i3 = 0; i3 < 9; i3++) {
                                if (bydata[i3] != XCRichanTEANACan.mAirDataold[i3]) {
                                    z = true;
                                }
                                XCRichanTEANACan.mAirDataold[i3] = bydata[i3];
                            }
                            if (z) {
                                XCRichanTEANACan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String str = (leftTemp == 0 || leftTemp < 1 || leftTemp > 29) ? "" : ((((double) (leftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                            if (!XCRichanTEANACan.this.mCarAirState.bAirOn) {
                                str = "";
                            }
                            XCRichanTEANACan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(XCRichanTEANACan.this.mContext, str, XCRichanTEANACan.this.mbTmpUnitC);
                            XCRichanTEANACan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(XCRichanTEANACan.this.mContext, XCRichanTEANACan.this.mCarAirState.bAirOn ? (rightTemp == 0 || rightTemp < 1 || rightTemp > 29) ? "" : ((((double) (rightTemp - 1)) * 0.5d) + 18.0d) + "°C" : "", XCRichanTEANACan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            Log.i(XCRichanTEANACan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCRichanTEANACan.this.iCarSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            int i = (bydata[5] & 255) * 100;
                            XCRichanTEANACan.this.byEngineSpeedH = (byte) ((i >> 8) & 255);
                            XCRichanTEANACan.this.byEngineSpeedL = (byte) (i & 255);
                            byte[] bArr = {(byte) XCRichanTEANACan.this.iCarSpeed, XCRichanTEANACan.this.byEngineSpeedH, XCRichanTEANACan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XCRichanTEANACan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCRichanTEANACan.TAG, "strCanVer: " + str);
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
    public void btnClickEvent(int key) {
        if (key == 10) {
            setCarAirKey(7, 1);
            setCarAirKey(7, 0);
            return;
        }
        if (key == 12) {
            if (this.mCarAirState.bOutCircleOn) {
                setCarAirKey(3, 1);
                setCarAirKey(3, 0);
                return;
            } else {
                setCarAirKey(2, 1);
                setCarAirKey(2, 0);
                return;
            }
        }
        if (key == 21) {
            setCarAirKey(8, 1);
            setCarAirKey(8, 0);
            return;
        }
        if (key == 15) {
            setCarAirKey(5, 1);
            setCarAirKey(5, 0);
            return;
        }
        if (key == 16) {
            setCarAirKey(6, 1);
            setCarAirKey(6, 0);
            return;
        }
        if (key == 100) {
            setCarRearAirKey(0, 1);
            setCarRearAirKey(0, 0);
            return;
        }
        if (key != 101) {
            switch (key) {
                case 0:
                    setCarAirKey(0, 1);
                    setCarAirKey(0, 0);
                    break;
                case 1:
                    setCarAirKey(10, 1);
                    setCarAirKey(10, 0);
                    break;
                case 2:
                    setCarAirKey(9, 1);
                    setCarAirKey(9, 0);
                    break;
                case 3:
                    setCarAirKey(12, 1);
                    setCarAirKey(12, 0);
                    break;
                case 4:
                    setCarAirKey(11, 1);
                    setCarAirKey(11, 0);
                    break;
                case 5:
                    setCarAirKey(14, 1);
                    setCarAirKey(14, 0);
                    break;
                case 6:
                    setCarAirKey(13, 1);
                    setCarAirKey(13, 0);
                    break;
                case 7:
                    setCarAirKey(4, 1);
                    setCarAirKey(4, 0);
                    break;
                case 8:
                    setCarAirKey(1, 1);
                    setCarAirKey(1, 0);
                    break;
                default:
                    switch (key) {
                        case 28:
                            setCarRearAirKey(10, 1);
                            setCarRearAirKey(10, 0);
                            break;
                        case 29:
                            setCarRearAirKey(9, 1);
                            setCarRearAirKey(9, 0);
                            break;
                        case 30:
                            setCarRearAirKey(12, 1);
                            setCarRearAirKey(12, 0);
                            break;
                        case 31:
                            setCarRearAirKey(11, 1);
                            setCarRearAirKey(11, 0);
                            break;
                    }
                    break;
            }
            return;
        }
        setCarRearAirKey(4, 1);
        setCarRearAirKey(4, 0);
    }

    public void setCarAirKey(int iKey, int iStatus) {
        byte[] bArr = {-107, 2, 1, 1};
        bArr[2] = (byte) iKey;
        bArr[3] = (byte) iStatus;
        SendCmdLstToCanbus(bArr);
    }

    public void setCarRearAirKey(int iKey, int iStatus) {
        byte[] bArr = {-106, 2, 1, 1};
        bArr[2] = (byte) iKey;
        bArr[3] = (byte) iStatus;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
        byte mainVolval = 0;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mainVolval = mApp.getEvtService().getMainVolval();
                mApp.getEvtService().IsMuteOn();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (mainVolval > 30) {
            mainVolval = 30;
        }
        byte[] bArr = {-113, 3, 1, 0, 0};
        bArr[3] = mainVolval;
        SendCmdLstToCanbus(bArr);
    }
}
