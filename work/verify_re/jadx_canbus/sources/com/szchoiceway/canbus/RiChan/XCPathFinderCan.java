package com.szchoiceway.canbus.RiChan;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class XCPathFinderCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 2;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AMP_INFO_CMD = 9;
    public static final byte CAN_CAR_AVM_INFO_CMD = 82;
    public static final byte CAN_CAR_CD_INFO_CMD = 7;
    public static final byte CAN_CAR_CD_STATUS_CMD = 6;
    public static final byte CAN_CAR_CD_TEXT_CMD = 8;
    public static final byte CAN_CAR_OIL_INFO_CMD = 107;
    public static final byte CAN_CAR_RADIO_INFO_CMD = 4;
    public static final byte CAN_CAR_RADIO_STATUS_CMD = 3;
    public static final byte CAN_CAR_RADIO_TEXT_CMD = 5;
    public static final byte CAN_CAR_SOURCE_CMD = 16;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 106;
    public static final byte CAN_CAR_VOL_INFO_CMD = 10;
    public static final byte CAN_ENGINE_SPEED_CMD = 104;
    public static final byte CAN_KEY_CMD = 17;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final String TAG = "XCPathFinderCan";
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
    protected Toast mTip;
    public int m_byRearLeftTemp;
    private View mlytHighLanderRearAir;
    private String outsideTempOld;
    private String sOutsideTempOld;
    private static byte[] mAirDataold = new byte[7];
    private static byte[] mAirRearDataold = new byte[7];
    private static byte[] mAirData = new byte[7];
    private static byte[] mSeatData = new byte[14];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static boolean bFirstRecVWAir = true;
    private static byte[] mAirVWData = new byte[10];
    private static byte[] mAirVWDataold = new byte[10];
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_air_pathfinder_hi_xc;
    }

    public XCPathFinderCan(Context context) {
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
        this.mTip = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCPathFinderCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XCPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    XCPathFinderCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != XCPathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                XCPathFinderCan.this.mHandler.removeMessages(XCPathFinderCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                if (XCPathFinderCan.this.bFirstPowerOn) {
                    XCPathFinderCan.this.bFirstPowerOn = false;
                    XCPathFinderCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XCPathFinderCan.this.sendQToCan((byte) 2);
                    XCPathFinderCan.this.sendQToCan((byte) 3);
                    XCPathFinderCan.this.sendQToCan((byte) 4);
                    XCPathFinderCan.this.sendQToCan((byte) 5);
                    XCPathFinderCan.this.sendQToCan((byte) 6);
                    XCPathFinderCan.this.sendQToCan((byte) 7);
                    XCPathFinderCan.this.sendQToCan((byte) 8);
                    XCPathFinderCan.this.sendQToCan((byte) 9);
                    XCPathFinderCan.this.sendQToCan((byte) 10);
                    XCPathFinderCan.this.sendQToCan((byte) 16);
                    XCPathFinderCan.this.sendQToCan((byte) 36);
                    XCPathFinderCan.this.sendQToCan((byte) 107);
                    XCPathFinderCan.this.sendQToCan((byte) 127);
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
    public void initView() {
        super.initView();
        displayView(120, false);
        displayView(121, false);
    }

    public void sendQToCan(byte byItem) {
        SendCmdLstToCanbus(new byte[]{-1, 1, byItem});
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XCPathFinderCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XCPathFinderCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCPathFinderCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XCPathFinderCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XCPathFinderCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 16) {
                                OnHandleCanCarSourceCmd(bydata);
                                return;
                            }
                            if (b == 17) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCarAVMInfoCmd(bydata);
                                return;
                            }
                            if (b == 104) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 106) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b != 107) {
                                switch (b) {
                                    case 2:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 3:
                                        OnHandleCarRadioStatusCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCarRadioInfoCmd(bydata);
                                        break;
                                    case 5:
                                        OnHandleCarRadioTextCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCarCDStatusCmd(bydata);
                                        break;
                                    case 7:
                                        OnHandleCarCDInfoCmd(bydata);
                                        break;
                                    case 8:
                                        OnHandleCarCDTextCmd(bydata);
                                        break;
                                    case 9:
                                        OnHandleCarAmpInfoCmd(bydata);
                                        break;
                                    case 10:
                                        OnHandleCarVolInfoCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCarOilInfoCmd(bydata);
                        }

                        public void OnHandleCarOilInfoCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarOilInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCPathFinderCan.m_stBasicInfo.iTotalDistance = ((bydata[6] << 24) | (bydata[5] << 16) | (bydata[4] << 8) | bydata[3]) & (-1);
                            XCPathFinderCan.m_stBasicInfo.iMileagemay = ((bydata[8] << 8) | bydata[7]) & SupportMenu.USER_MASK;
                            XCPathFinderCan.m_stBasicInfo.iAveragefuelconsumption = (bydata[9] | (bydata[10] << 8)) & SupportMenu.USER_MASK;
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            XCPathFinderCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            XCPathFinderCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) XCPathFinderCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XCPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCarAVMInfoCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarAVMInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            if ((bydata[3] & 128) <= 0 && (bydata[3] & 64) <= 0) {
                                Log.i(XCPathFinderCan.TAG, "TurnLight Off: ");
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                            } else if ((bydata[3] & 128) > 0) {
                                Log.i(XCPathFinderCan.TAG, "TurnLight Right On: ");
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                            } else {
                                Log.i(XCPathFinderCan.TAG, "TurnLight Left On: ");
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 16);
                            }
                            XCPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSourceCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCanCarSourceCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 7;
                            if (i == 1) {
                                startAc("com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio");
                            } else {
                                if (i != 2) {
                                    return;
                                }
                                startAc("com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD");
                            }
                        }

                        public void startAc(String fragment) {
                            Intent intent = new Intent("android.intent.action.MAIN");
                            intent.addCategory("android.intent.category.LAUNCHER");
                            intent.putExtra("FragmentPageNum", fragment);
                            intent.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
                            intent.setFlags(335544320);
                            try {
                                XCPathFinderCan.this.mContext.startActivity(intent);
                            } catch (Exception unused) {
                            }
                        }

                        public void OnHandleCarVolInfoCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarVolInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            XCPathFinderCan.this.showTipString("Car Vol: " + XCPathFinderCan.this.bcdToStr(bydata[3] & 127));
                        }

                        public void OnHandleCarCDTextCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarCDTextCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCPathFinderCan.TAG, "strCDText: " + str);
                            XCPathFinderCan.m_stBasicInfo.mStrCDText = str;
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarCDInfoCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarCDInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            XCPathFinderCan.m_stBasicInfo.iCurDiscNum = bydata[3] & 255;
                            XCPathFinderCan.m_stBasicInfo.iCurTrackNum = bydata[4] & 255;
                            XCPathFinderCan.m_stBasicInfo.iCurMin = bydata[5] & 255;
                            XCPathFinderCan.m_stBasicInfo.iCurSec = bydata[6] & 255;
                            XCPathFinderCan.m_stBasicInfo.iCDPlayState = bydata[7] & 255;
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarCDStatusCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarCDStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 6) {
                                return;
                            }
                            XCPathFinderCan.m_stBasicInfo.bFolder = (bydata[3] & 128) > 0;
                            XCPathFinderCan.m_stBasicInfo.bWma = (bydata[3] & 64) > 0;
                            XCPathFinderCan.m_stBasicInfo.bMp3 = (bydata[3] & 32) > 0;
                            XCPathFinderCan.m_stBasicInfo.bCDScan = (bydata[3] & 16) > 0;
                            XCPathFinderCan.m_stBasicInfo.bCDTxtShow = (bydata[3] & 8) > 0;
                            XCPathFinderCan.m_stBasicInfo.iPlayMode = bydata[3] & 7;
                            XCPathFinderCan.m_stBasicInfo.iDisc1Status = (bydata[4] >> 6) & 3;
                            XCPathFinderCan.m_stBasicInfo.iDisc2Status = (bydata[4] >> 4) & 3;
                            XCPathFinderCan.m_stBasicInfo.iDisc3Status = (bydata[4] >> 2) & 3;
                            XCPathFinderCan.m_stBasicInfo.iDisc4Status = bydata[4] & 3;
                            XCPathFinderCan.m_stBasicInfo.iDisc5Status = (bydata[5] >> 6) & 3;
                            XCPathFinderCan.m_stBasicInfo.iDisc6Status = (bydata[5] >> 4) & 3;
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarRadioTextCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarRadioTextCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCPathFinderCan.TAG, "strRadioText: " + str);
                            XCPathFinderCan.m_stBasicInfo.mStrRadioText = str;
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarRadioInfoCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 7) {
                                return;
                            }
                            XCPathFinderCan.m_stBasicInfo.byBand = bydata[3] & 255;
                            XCPathFinderCan.m_stBasicInfo.iPresetStation = bydata[4] & 255;
                            XCPathFinderCan.m_stBasicInfo.iFrequency = (bydata[6] & 255) | ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarRadioStatusCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarRadioStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bRds = true;
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bRds = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bRadioScan = true;
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bRadioScan = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bSt = true;
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bSt = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bAutoP = true;
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bAutoP = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bRadioTxtShow = true;
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bRadioTxtShow = false;
                            }
                            XCPathFinderCan.this.notifyToRefreshConsole();
                        }

                        public void OnHandleCarAmpInfoCmd(byte[] bydata) {
                            String str;
                            Log.i(XCPathFinderCan.TAG, "OnHandleCarApmInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            XCPathFinderCan.m_stBasicInfo.bVOLUME = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                XCPathFinderCan.m_stBasicInfo.bBASS = -(((255 - bydata[4]) + 1) & 255);
                            } else {
                                XCPathFinderCan.m_stBasicInfo.bBASS = bydata[4] & 255;
                            }
                            int i = (bydata[3] >> 5) & 7;
                            int i2 = bydata[3] & 31;
                            if (i == 1) {
                                str = "Bass: " + (i2 - 7);
                            } else if (i == 2) {
                                str = "Treble: " + (i2 - 7);
                            } else if (i == 3) {
                                int i3 = i2 - 7;
                                if (i3 > 0) {
                                    str = "Fade: F" + i3;
                                } else {
                                    str = i3 < 0 ? "Fade: R" + (7 - i2) : "Fade: 0";
                                }
                            } else if (i == 4) {
                                int i4 = i2 - 7;
                                if (i4 > 0) {
                                    str = "Balance: R" + i4;
                                } else {
                                    str = i4 < 0 ? "Balance: L" + (7 - i2) : "Balance: 0";
                                }
                            } else if (i != 5) {
                                str = "";
                            } else {
                                str = i2 == 1 ? "Beep: ON" : "Beep: OFF";
                            }
                            XCPathFinderCan.this.showTipString(str);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XCPathFinderCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                Log.i(XCPathFinderCan.TAG, "right ===  " + i);
                                iBIT_ON = BaseCanNew.BIT_ON(((SupportMenu.USER_MASK - i) + 1) / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO;
                            }
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] != 0) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XCPathFinderCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            }
                            if (bydata[3] != 0) {
                                BaseCanNew.receive_can_key_time = 0;
                                if (BaseCanNew.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCanNew.iCanCar_button <= 255) {
                                        if (BaseCanNew.iCanCar_button == 1) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 2) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        }
                                        BaseCanNew.iCanCar_button = 0;
                                    }
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XCPathFinderCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XCPathFinderCan.this.sendBroadcastCanKeyExtra(XCPathFinderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "OnHandleCanBasicCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4);
                            }
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XCPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(XCPathFinderCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            XCPathFinderCan.this.mCarAirState.byFunStrength = (bydata[5] >> 3) & 7;
                            boolean z = false;
                            if (XCPathFinderCan.this.mCarAirState.byFunStrength == 0) {
                                XCPathFinderCan.this.mCarAirState.bAirOn = false;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bAirOn = true;
                            }
                            XCPathFinderCan.this.mCarAirState.bFunDirectHead = false;
                            XCPathFinderCan.this.mCarAirState.bFunDirectLevel = false;
                            XCPathFinderCan.this.mCarAirState.bFunDirectFoot = false;
                            int i = bydata[5] & 7;
                            if (i == 1) {
                                XCPathFinderCan.this.mCarAirState.bFunDirectLevel = true;
                            } else if (i == 2) {
                                XCPathFinderCan.this.mCarAirState.bFunDirectLevel = true;
                                XCPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 3) {
                                XCPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 4) {
                                XCPathFinderCan.this.mCarAirState.bFunDirectHead = true;
                                XCPathFinderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else if (i == 5) {
                                XCPathFinderCan.this.mCarAirState.bFunDirectHead = true;
                            }
                            if ((bydata[6] & 1) > 0) {
                                XCPathFinderCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[6] & 2) > 0) {
                                XCPathFinderCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if (((bydata[6] >> 2) & 3) == 2) {
                                XCPathFinderCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                XCPathFinderCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                XCPathFinderCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[6] & 16) > 0) {
                                XCPathFinderCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XCPathFinderCan.this.mCarAirState.bDualOn = false;
                            }
                            switchAirTemp(bydata[3] & 255, bydata[4] & 255);
                            if (!Arrays.equals(XCPathFinderCan.mAirDataold, bydata)) {
                                ArrayCopyUtil.arraycopy(bydata, 0, XCPathFinderCan.mAirDataold, 0, 7);
                                z = true;
                            }
                            Log.i(XCPathFinderCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                XCPathFinderCan.this.mBaseHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp) {
                            String strLoadTempText = EventUtils.LoadTempText(XCPathFinderCan.this.mContext, (leftTemp == 0 || leftTemp < 1 || leftTemp > 29) ? "" : ((((double) leftTemp) * 0.5d) + 17.5d) + "°C", XCPathFinderCan.this.mbTmpUnitC);
                            if (!XCPathFinderCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            XCPathFinderCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            XCPathFinderCan.this.mCarAirState.m_byRighTemp = XCPathFinderCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(XCPathFinderCan.this.mContext, (rightTemp == 0 || rightTemp < 1 || rightTemp > 29) ? "" : ((((double) rightTemp) * 0.5d) + 17.5d) + "°C", XCPathFinderCan.this.mbTmpUnitC) : "";
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            XCPathFinderCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) XCPathFinderCan.this.iCarSpeed, XCPathFinderCan.this.byEngineSpeedH, XCPathFinderCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XCPathFinderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCPathFinderCan.TAG, "strCanVer: " + str);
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
        switch (key) {
            case 0:
                sendCarAirKey(1);
                break;
            case 1:
                sendCarAirKey(20);
                break;
            case 2:
                sendCarAirKey(21);
                break;
            case 3:
                sendCarAirKey(9);
                break;
            case 4:
                sendCarAirKey(10);
                break;
            case 5:
                sendCarAirKey(11);
                break;
            case 6:
                sendCarAirKey(12);
                break;
            case 7:
                sendCarAirKey(2);
                break;
            case 8:
                sendCarAirKey(16);
                break;
            case 9:
                sendCarAirKey(39);
                break;
            case 10:
                sendCarAirKey(8);
                break;
            case 12:
                sendCarAirKey(35);
                break;
            case 15:
                sendCarAirKey(38);
                break;
            case 16:
                sendCarAirKey(4);
                break;
            case 21:
                sendCarAirKey(17);
                break;
            case 22:
                sendCarAirKey(17);
                break;
            case 23:
                sendCarAirKey(17);
                break;
            case 24:
                sendCarAirKey(17);
                break;
        }
    }

    public void sendCarAirKey(int ikey) {
        Log.i(TAG, "sendCarAirKey ikey = " + ikey);
        byte[] bArr = new byte[6];
        bArr[0] = 51;
        bArr[1] = 4;
        bArr[2] = (byte) ikey;
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 0;
        SendCmdLstToCanbus(bArr);
        mVWAirkeyState = !mVWAirkeyState;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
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
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void showTipString(String mStr) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        if (mStr.length() == 0) {
            return;
        }
        this.mTip = Toast.makeText(this.mContext, mStr, 1);
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        int height = windowManager != null ? windowManager.getDefaultDisplay().getHeight() / 4 : 50;
        if (this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            this.mTip.setGravity(48, 0, height - 30);
        } else {
            this.mTip.setGravity(48, 0, (height * 3) - 30);
        }
        this.mTip.show();
    }

    public String bcdToStr(int bytes) {
        StringBuilder sb = new StringBuilder("");
        String hexString = Integer.toHexString(bytes & 255);
        if (hexString.length() < 2) {
            sb.append(0);
        }
        sb.append(hexString);
        return sb.toString();
    }
}
