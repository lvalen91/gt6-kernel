package com.szchoiceway.canbus.FocusCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FocusXBSCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_AIR_REAR_INFO_CMD = 4;
    public static final byte CAN_BASIC_INFO_CMD = 9;
    public static final byte CAN_CAR_SOUND_INFO_CMD = 10;
    public static final byte CAN_CAR_SOURCE_INFO_CMD = 20;
    public static final byte CAN_CAR_STATUS_INFO1_CMD = 7;
    public static final byte CAN_CAR_STATUS_INFO2_CMD = 8;
    public static final byte CAN_CAR_TPMS_STATUS_INFO_CMD = 19;
    public static final byte CAN_FRONT_BACK_RADAR_INFO_CMD = 5;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_MSG_SCREEN_INFO1_CMD = 33;
    public static final byte CAN_MSG_SCREEN_INFO2_CMD = 34;
    public static final byte CAN_MSG_SCREEN_INFO3_CMD = 35;
    public static final byte CAN_MSG_SCREEN_INFO4_CMD = 36;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 50;
    public static final byte CAN_VERSION_CMD = 127;
    public static final byte CAN_VERSION_CMD2 = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 6;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final int EVENT_SEND_KEEPUP = 4160;
    private static final String TAG = "FocusXBSCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_DATA = 4152;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_REQUEST_VERSION_EVT = 4162;
    private static final int WHAT_Refresh_AIR_DATA = 4153;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private boolean bCarSpeedUnitkmh;
    private boolean bPower;
    private boolean bPowerWakeUp;
    int downUpState;
    public int iHostBtnKey;
    private int iMainVolOld;
    private int iOusideTempOld;
    public int[] iRadarArray;
    private FocusClickEvent mFocusEvt;
    private Handler mHandler;
    protected CanBusModule mModel;
    int mScreenHeight;
    int mScreenWidth;
    private boolean mVWAirkeyState;
    private VWClickEvent mVWClickEvt;
    int mX;
    int mXpos;
    int mY;
    int mYpos;
    private View mlytRearAir;
    public static byte[] mAirData = new byte[12];
    private static byte[] mAirDataold = new byte[12];
    public static byte[] mAirRearData = new byte[8];
    private static byte[] mAirRearDataold = new byte[8];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static long mCurTick = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public FocusXBSCan(Context context) {
        super(context);
        this.iRadarArray = new int[12];
        this.mModel = new CanBusModule();
        this.mFocusEvt = new FocusClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iHostBtnKey = 0;
        this.iOusideTempOld = 0;
        this.iMainVolOld = -1;
        this.bPower = false;
        this.bPowerWakeUp = false;
        this.bCarSpeedUnitkmh = true;
        this.mlytRearAir = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusXBSCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    int i2 = messageObtainMessage.arg2;
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                int validMode = 0;
                if (i == 4160) {
                    if (FocusXBSCan.this.bPower && FocusXBSCan.this.iHostBtnKey == 3) {
                        FocusXBSCan.this.bPower = false;
                        FocusXBSCan.this.bPowerWakeUp = true;
                    }
                    FocusXBSCan focusXBSCan = FocusXBSCan.this;
                    focusXBSCan.sendFocuskey(focusXBSCan.iHostBtnKey, (byte) 0);
                    return;
                }
                if (i == FocusXBSCan.WHAT_REQUEST_VERSION_EVT) {
                    if (FocusXBSCan.this.mCarType == 45 || FocusXBSCan.this.mCarType == 161 || ((FocusXBSCan.this.mCarType == 46 && FocusXBSCan.this.bYouTai) || (FocusXBSCan.this.mCarYear == 3 && FocusXBSCan.this.mCarType == 4))) {
                        FocusXBSCan.this.sendVWAirKey(7);
                        FocusXBSCan.this.mHandler.removeMessages(FocusXBSCan.WHAT_REQUEST_VERSION_EVT);
                        FocusXBSCan.this.mHandler.sendEmptyMessageDelayed(FocusXBSCan.WHAT_REQUEST_VERSION_EVT, 10000L);
                        return;
                    }
                    return;
                }
                if (i == 4096) {
                    if (FocusXBSCan.this.mCarType == 45 || ((FocusXBSCan.this.mCarType == 46 && FocusXBSCan.this.bYouTai) || (FocusXBSCan.this.mCarYear == 3 && FocusXBSCan.this.mCarType == 4))) {
                        if (FocusXBSCan.this.mCarYear == 4 || FocusXBSCan.this.mCarYear == 5) {
                            FocusXBSCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                        byte[] bArr = (byte[]) msg.obj;
                        if (bArr != null) {
                            FocusXBSCan.this.refreshFocusAirInfor(bArr);
                            FocusXBSCan.this.OnRefreshCanAirInfo();
                            return;
                        } else {
                            FocusXBSCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                    }
                    if ((FocusXBSCan.this.mCarYear == 7 || FocusXBSCan.this.mCarYear == 8) && FocusXBSCan.this.mCarType == 161) {
                        byte[] bArr2 = (byte[]) msg.obj;
                        if (bArr2 != null) {
                            FocusXBSCan.this.refreshFordF150AirInfor(bArr2);
                            FocusXBSCan.this.OnRefreshCanAirInfo();
                            return;
                        } else {
                            FocusXBSCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                    }
                    FocusXBSCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(FocusXBSCan.TAG, "WHAT_AUTO_EXIT");
                    FocusXBSCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    if ((BaseCan.mbyDoorData != BaseCan.mbyDoorDataOld ? 1 : 0) != 0) {
                        BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                    }
                    if (BaseCan.mbyDoorData != 0) {
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                        FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    }
                    FocusXBSCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != FocusXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i == 4152) {
                        FocusXBSCan.this.OnRefreshRearCanAirInfo();
                        return;
                    }
                    if (i == 4153) {
                        try {
                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                validMode = BaseCan.mApp.getEvtService().getValidMode();
                                Log.i(FocusXBSCan.TAG, "****iValidMode**** == " + validMode);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        if ((FocusXBSCan.this.mCarYear == 7 || FocusXBSCan.this.mCarYear == 8) && FocusXBSCan.this.mCarType == 161) {
                            if (validMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FocusXBSCan.this.mCarAirState);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                return;
                            }
                            return;
                        }
                        if (FocusXBSCan.this.mCarType == 45) {
                            if ((FocusXBSCan.this.mCarYear == 4 || FocusXBSCan.this.mCarYear == 5) && validMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                                Intent intent3 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent3.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FocusXBSCan.this.mCarAirState);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    switch (i) {
                        case 4099:
                            FocusXBSCan.this.showCarAirWnd();
                            break;
                        case 4100:
                            FocusXBSCan.this.checkTopActivtyChange();
                            break;
                        case 4101:
                            View view = FocusXBSCan.this.mCarAirView;
                            break;
                    }
                    return;
                }
                byte[] bArr3 = {-127, 1, 1};
                FocusXBSCan.this.SendCmdLstToCanbus(bArr3);
                FocusXBSCan.this.SendCmdLstToCanbus(bArr3);
                bArr3[2] = 1;
                FocusXBSCan.this.SendCmdLstToCanbus(bArr3);
                FocusXBSCan.this.SendCmdLstToCanbus(bArr3);
                FocusXBSCan.this.mHandler.removeMessages(FocusXBSCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                int recordInteger = FocusXBSCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_MANUAL_AUTO_DUAL_ZONE_SET_KEY, 0);
                int recordInteger2 = FocusXBSCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_CONDITIONING_TYPE_KEY, 0);
                Log.i(FocusXBSCan.TAG, "iAirDualZone iAirType = " + recordInteger + " | " + recordInteger2);
                if (FocusXBSCan.this.mCarType == 161) {
                    byte[] bArr4 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr4[2] = 0;
                    } else if (FocusXBSCan.this.mCarYear == 1 || FocusXBSCan.this.mCarYear == 2) {
                        bArr4[2] = 2;
                    } else if (FocusXBSCan.this.mCarYear == 3 || FocusXBSCan.this.mCarYear == 4) {
                        bArr4[2] = 4;
                    } else if (FocusXBSCan.this.mCarYear == 5) {
                        bArr4[2] = 24;
                    } else if (FocusXBSCan.this.mCarYear == 6) {
                        bArr4[2] = 26;
                    } else if (FocusXBSCan.this.mCarYear == 7 || FocusXBSCan.this.mCarYear == 8) {
                        bArr4[2] = 64;
                    }
                    bArr4[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr4);
                } else if (FocusXBSCan.this.mCarType == 162) {
                    byte[] bArr5 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr5[2] = 1;
                    } else if (FocusXBSCan.this.mCarYear == 1 || FocusXBSCan.this.mCarYear == 2) {
                        bArr5[2] = 3;
                    } else if (FocusXBSCan.this.mCarYear == 3) {
                        bArr5[2] = 5;
                    } else if (FocusXBSCan.this.mCarYear == 5) {
                        bArr5[2] = 25;
                    } else if (FocusXBSCan.this.mCarYear == 6) {
                        bArr5[2] = 27;
                    } else if (FocusXBSCan.this.mCarYear == 7) {
                        bArr5[2] = 81;
                    } else if (FocusXBSCan.this.mCarYear == 8) {
                        bArr5[2] = 80;
                    }
                    bArr5[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr5);
                } else if (FocusXBSCan.this.mCarType == 46) {
                    byte[] bArr6 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr6[2] = 9;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr6[2] = 11;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr6[2] = 13;
                    } else if (FocusXBSCan.this.mCarYear == 4) {
                        bArr6[2] = 81;
                    } else if (FocusXBSCan.this.mCarYear == 5) {
                        bArr6[2] = 80;
                    }
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr6);
                    bArr6[3] = (byte) ((recordInteger << 4) | recordInteger2);
                } else if (FocusXBSCan.this.mCarType == 45) {
                    byte[] bArr7 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr7[2] = 8;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr7[2] = 10;
                    } else if (FocusXBSCan.this.mCarYear == 2 || FocusXBSCan.this.mCarYear == 3) {
                        bArr7[2] = 12;
                    } else if (FocusXBSCan.this.mCarYear == 4) {
                        bArr7[2] = 81;
                    } else if (FocusXBSCan.this.mCarYear == 5) {
                        bArr7[2] = 80;
                    }
                    bArr7[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr7);
                } else if (FocusXBSCan.this.mCarType == 11) {
                    byte[] bArr8 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr8[2] = 7;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr8[2] = 15;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr8[2] = 17;
                    }
                    bArr8[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr8);
                } else if (FocusXBSCan.this.mCarType == 12) {
                    byte[] bArr9 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr9[2] = 6;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr9[2] = 14;
                    } else if (FocusXBSCan.this.mCarYear == 2 || FocusXBSCan.this.mCarYear == 3) {
                        bArr9[2] = 16;
                    } else if (FocusXBSCan.this.mCarYear == 4) {
                        bArr9[2] = 45;
                    }
                    bArr9[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr9);
                } else if (FocusXBSCan.this.mCarType == 185) {
                    byte[] bArr10 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr10[2] = 19;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr10[2] = 21;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr10[2] = 23;
                    } else if (FocusXBSCan.this.mCarYear == 4) {
                        bArr10[2] = 46;
                    }
                    bArr10[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr10);
                } else if (FocusXBSCan.this.mCarType == 184) {
                    byte[] bArr11 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr11[2] = 18;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr11[2] = 20;
                    } else if (FocusXBSCan.this.mCarYear == 2 || FocusXBSCan.this.mCarYear == 3) {
                        bArr11[2] = 22;
                    }
                    bArr11[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr11);
                } else if (FocusXBSCan.this.mCarType == 3) {
                    byte[] bArr12 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr12[2] = 33;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr12[2] = 35;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr12[2] = 37;
                    }
                    bArr12[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr12);
                } else if (FocusXBSCan.this.mCarType == 4) {
                    byte[] bArr13 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr13[2] = 32;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr13[2] = 34;
                    } else if (FocusXBSCan.this.mCarYear == 2 || FocusXBSCan.this.mCarYear == 3) {
                        bArr13[2] = 36;
                    }
                    bArr13[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr13);
                } else if (FocusXBSCan.this.mCarType == 238) {
                    byte[] bArr14 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr14[2] = 39;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr14[2] = 41;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr14[2] = 43;
                    }
                    bArr14[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr14);
                } else if (FocusXBSCan.this.mCarType == 237) {
                    byte[] bArr15 = {-115, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 0) {
                        bArr15[2] = 38;
                    } else if (FocusXBSCan.this.mCarYear == 1) {
                        bArr15[2] = 40;
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr15[2] = 42;
                    } else if (FocusXBSCan.this.mCarYear == 3) {
                        bArr15[2] = 44;
                    }
                    bArr15[3] = (byte) ((recordInteger << 4) | recordInteger2);
                    FocusXBSCan.this.SendCmdLstToCanbus(bArr15);
                }
                byte[] bArr16 = {-114, 2, 0, 0};
                if (FocusXBSCan.this.mProvider.getRecordInteger(SysProviderOpt.SET_CAR_TOUCH_ORIGIN_KEY, 0) == 1) {
                    bArr16[2] = 1;
                } else {
                    bArr16[2] = 0;
                }
                FocusXBSCan.this.SendCmdLstToCanbus(bArr16);
                if (FocusXBSCan.this.mCarType == 161 || FocusXBSCan.this.mCarType == 162) {
                    byte[] bArr17 = {-114, 2, 0, 0};
                    if (FocusXBSCan.this.mCarYear == 1) {
                        bArr17[2] = 0;
                        FocusXBSCan.this.SendCmdLstToCanbus(bArr17);
                    } else if (FocusXBSCan.this.mCarYear == 2) {
                        bArr17[2] = 1;
                        FocusXBSCan.this.SendCmdLstToCanbus(bArr17);
                    }
                }
                FocusXBSCan.this.sendQToCan((byte) 127, (byte) 0);
                FocusXBSCan.this.sendQToCan((byte) 9, (byte) 0);
                FocusXBSCan.this.sendQToCan((byte) 10, (byte) 0);
                FocusXBSCan.this.sendQToCan((byte) 3, (byte) 0);
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null || Build.VERSION.SDK_INT < 25 || FocusXBSCan.this.mProvider.getRecordInteger("Sys_Last_Mode", 0) == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue() || BaseCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        return;
                    }
                    if (FocusXBSCan.this.mCarType == 11 || FocusXBSCan.this.mCarType == 162 || FocusXBSCan.this.mCarType == 161 || FocusXBSCan.this.mCarType == 46 || FocusXBSCan.this.mCarType == 45 || FocusXBSCan.this.mCarType == 38 || FocusXBSCan.this.mCarType == 39 || FocusXBSCan.this.mCarType == 185 || FocusXBSCan.this.mCarType == 184 || FocusXBSCan.this.mCarType == 3 || FocusXBSCan.this.mCarType == 4 || FocusXBSCan.this.mCarType == 238 || FocusXBSCan.this.mCarType == 237) {
                        FocusXBSCan.this.sendFocusSoucekey(4);
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        };
        this.mVWAirkeyState = true;
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 10;
        iArr[2] = 20;
        iArr[3] = 30;
        iArr[4] = 40;
        iArr[5] = 50;
        iArr[6] = 60;
        iArr[7] = 70;
        iArr[8] = 80;
        iArr[9] = 100;
        iArr[10] = 120;
        iArr[11] = 160;
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3500L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_VERSION_EVT, 2000L);
        Log.i(TAG, "***FocusXBSCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        if (newConfig.screenHeightDp != this.mConfiguration.screenHeightDp || newConfig.screenWidthDp != this.mConfiguration.screenWidthDp) {
            Log.d(TAG, "onConfigurationChanged" + newConfig);
        }
        if (!this.mConfiguration.equals(newConfig)) {
            this.mConfiguration = new Configuration(newConfig);
        }
        Log.d(TAG, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            this.bAccAnimStatus = true;
            hideCarAirWnd();
            initCarAirWnd();
            this.mHandler.sendEmptyMessage(4096);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            return false;
        }
        if (event.getAction() == 0) {
            if (this.mBtnDelLongClick != null) {
                this.mBtnDelLongClick.exitThread();
                this.mBtnDelLongClick = null;
            }
            this.mBtnDelLongClick = new EventUtils.LongClickThread();
            this.mBtnDelLongClick.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        if (this.mBtnDelLongClick != null) {
            return this.mBtnDelLongClick.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    private void initCarAirWnd() {
        if (this.mCarType == 45) {
            if (this.mCarYear == 4 || this.mCarYear == 5) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_low);
            }
        } else if ((this.mCarYear == 7 || this.mCarYear == 8) && this.mCarType == 161) {
            if (this.mCarYear == 7) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
            }
        } else if (this.mCarYear == 3 && this.mCarType == 4) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_low);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_focus_hi_seathot);
        }
        initFocusView();
    }

    private void initFocusView() {
        Log.i(TAG, "initFocusView()");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnManIcon, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnAutoStartStop, R.id.btnRearPower, R.id.btnRearLock, R.id.btnWheelHot, R.id.btnRearAuto};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        int i = 0;
        for (int i2 = 23; i < i2; i2 = 23) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (this.mCarType == 45 || (((this.mCarYear == 7 || this.mCarYear == 8) && this.mCarType == 161) || (this.mCarYear == 3 && this.mCarType == 4))) {
                    if (this.mCarType == 45 && (this.mCarYear == 4 || this.mCarYear == 5)) {
                        viewFindViewById.setOnClickListener(this.mFocusEvt);
                    } else {
                        viewFindViewById.setOnClickListener(this.mVWClickEvt);
                    }
                } else if (this.mCarType == 46 && this.bYouTai) {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mFocusEvt);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < 10; i3++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i3]);
            if (viewFindViewById2 != null) {
                if (this.mCarType == 45 || (((this.mCarYear == 7 || this.mCarYear == 8) && this.mCarType == 161) || (this.mCarYear == 3 && this.mCarType == 4))) {
                    if (this.mCarType == 45 && (this.mCarYear == 4 || this.mCarYear == 5)) {
                        viewFindViewById2.setOnClickListener(this.mFocusEvt);
                    } else {
                        viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                    }
                } else if (this.mCarType == 46 && this.bYouTai) {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mFocusEvt);
                }
            }
        }
        this.mlytRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        if (this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237) {
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.layFrontFanShow, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bFirstPowerOn = true;
        } else {
            mbyDoorData = (byte) 0;
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mCarAirView == null || (viewFindViewById = this.mCarAirView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class CanBusModule extends BroadcastReceiver {
        public CanBusModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    FocusXBSCan.this.mHandler.sendMessage(FocusXBSCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(FocusXBSCan.TAG, "onReceive WHAT_SHOW_WND");
                FocusXBSCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(FocusXBSCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                FocusXBSCan.this.mHandler.removeMessages(FocusXBSCan.WHAT_CAN_CAR_CONSOLE_EVT);
                FocusXBSCan.this.mHandler.sendEmptyMessage(FocusXBSCan.WHAT_CAN_CAR_CONSOLE_EVT);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                FocusXBSCan.this.mX = intent.getIntExtra("xx", 0);
                FocusXBSCan.this.mY = intent.getIntExtra("yy", 0);
                FocusXBSCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                FocusXBSCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                FocusXBSCan.this.downUpState = intent.getIntExtra("State", 0);
                FocusXBSCan focusXBSCan = FocusXBSCan.this;
                focusXBSCan.mXpos = (int) (((((double) focusXBSCan.mX) * 1.0d) / ((double) FocusXBSCan.this.mScreenWidth)) * 800.0d);
                FocusXBSCan focusXBSCan2 = FocusXBSCan.this;
                focusXBSCan2.mYpos = (int) (((((double) focusXBSCan2.mY) * 1.0d) / ((double) FocusXBSCan.this.mScreenHeight)) * 480.0d);
                FocusXBSCan focusXBSCan3 = FocusXBSCan.this;
                focusXBSCan3.sendTouchPos(focusXBSCan3.mXpos, FocusXBSCan.this.mYpos, FocusXBSCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(FocusXBSCan.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if (byteExtra == 1 || byteExtra == 2) {
                    if (SystemClock.elapsedRealtime() - FocusXBSCan.mCurTick > 200) {
                        long unused = FocusXBSCan.mCurTick = SystemClock.elapsedRealtime();
                    } else if (intExtra != 1) {
                        return;
                    }
                    if (intExtra == 2) {
                        FocusXBSCan.this.iHostBtnKey = 1;
                    } else if (intExtra == 3) {
                        FocusXBSCan.this.iHostBtnKey = 2;
                    } else if (intExtra == 4) {
                        FocusXBSCan.this.iHostBtnKey = 0;
                    } else if (intExtra == 1) {
                        if (byteExtra == 2) {
                            FocusXBSCan.this.bPower = true;
                            FocusXBSCan.this.iHostBtnKey = 3;
                        } else {
                            FocusXBSCan.this.bPower = false;
                            FocusXBSCan.this.iHostBtnKey = 0;
                        }
                        if (FocusXBSCan.this.bPowerWakeUp) {
                            FocusXBSCan.this.bPowerWakeUp = false;
                            FocusXBSCan.this.iHostBtnKey = 3;
                        }
                    }
                    if (byteExtra != 1) {
                        if (byteExtra == 2 && FocusXBSCan.this.bPower && FocusXBSCan.this.iHostBtnKey == 3) {
                            FocusXBSCan focusXBSCan4 = FocusXBSCan.this;
                            focusXBSCan4.sendFocuskey(focusXBSCan4.iHostBtnKey, (byte) 1);
                            return;
                        }
                        return;
                    }
                    FocusXBSCan focusXBSCan5 = FocusXBSCan.this;
                    focusXBSCan5.sendFocuskey(focusXBSCan5.iHostBtnKey, (byte) 1);
                    FocusXBSCan.this.mHandler.removeMessages(4160);
                    FocusXBSCan.this.mHandler.sendEmptyMessageDelayed(4160, 80L);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                FocusXBSCan.this.mHandler.removeMessages(4153);
                FocusXBSCan.this.mHandler.sendEmptyMessageDelayed(4153, 2000L);
            }
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-1, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusXBSCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FocusXBSCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FocusXBSCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FocusXBSCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            FocusXBSCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(FocusXBSCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd2(bydata);
                                return;
                            }
                            if (b == 127) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 19) {
                                OnHandleCanTpmsInfoCmd(bydata);
                                return;
                            }
                            if (b != 20) {
                                switch (b) {
                                    case 3:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 4:
                                        OnHandleCanRearAirCmd(bydata);
                                        break;
                                    case 5:
                                        OnHandleCanFrontBackRadarInfoCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    case 7:
                                        OnHandleCanCarStatusInfo1Cmd(bydata);
                                        break;
                                    case 8:
                                        OnHandleCanCarStatusInfo2Cmd(bydata);
                                        break;
                                    case 9:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 10:
                                        OnHandleCanSoundInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 33:
                                                OnHandleCanScreenInfo1Cmd(bydata);
                                                break;
                                            case 34:
                                                OnHandleCanScreenInfo2Cmd(bydata);
                                                break;
                                            case 35:
                                                OnHandleCanScreenInfo3Cmd(bydata);
                                                break;
                                            case 36:
                                                OnHandleCanScreenInfo4Cmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarSourceInfoCmd(bydata);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(FocusXBSCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 0;
                                            EventUtils.startActivityIfNotRuning(FocusXBSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() >= 4 || BaseCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 0;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() >= 4 || BaseCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
                                                        BaseCan.g_byKeyVal = 22;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 0;
                                                    }
                                                } catch (RemoteException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 6 || BaseCan.iCanCar_button == 7 || BaseCan.iCanCar_button == 8 || BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 0;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else {
                                            int i = BaseCan.iCanCar_button;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 7) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 8) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 2) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(FocusXBSCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            FocusXBSCan.this.sendBroadcastCanKeyExtra(FocusXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String string;
                            String string2;
                            int i;
                            String string3;
                            String string4;
                            if ((FocusXBSCan.this.mCarType != 45 && ((FocusXBSCan.this.mCarType != 46 || !FocusXBSCan.this.bYouTai) && (FocusXBSCan.this.mCarYear != 3 || FocusXBSCan.this.mCarType != 4))) || FocusXBSCan.this.mCarYear == 4 || FocusXBSCan.this.mCarYear == 5) {
                                Log.i(FocusXBSCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                                boolean z = true;
                                if ((bydata[3] & 128) > 0) {
                                    FocusXBSCan.this.mCarAirState.bAirOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bAirOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    FocusXBSCan.this.mCarAirState.bAcOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bAcOn = false;
                                }
                                if ((bydata[3] & 16) > 0) {
                                    FocusXBSCan.this.mCarAirState.bSmallAutoOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bSmallAutoOn = false;
                                }
                                if ((bydata[3] & 4) > 0) {
                                    FocusXBSCan.this.mCarAirState.bRearOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bRearOn = false;
                                }
                                if ((bydata[3] & 2) > 0) {
                                    FocusXBSCan.this.mCarAirState.bDualOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bDualOn = false;
                                }
                                if ((bydata[3] & 1) > 0) {
                                    FocusXBSCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bOutCircleOn = false;
                                }
                                if ((bydata[4] & 128) > 0) {
                                    FocusXBSCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bAcMax = false;
                                }
                                if ((bydata[4] & 64) > 0) {
                                    FocusXBSCan.this.mCarAirState.bMaxFrontOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bMaxFrontOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    FocusXBSCan.this.mCarAirState.bBigAutoOn = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bBigAutoOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    FocusXBSCan.this.mCarAirState.bWheelHeat = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bWheelHeat = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    FocusXBSCan.this.mCarAirState.bFunDirectHead = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bFunDirectHead = false;
                                }
                                if ((bydata[4] & 2) > 0) {
                                    FocusXBSCan.this.mCarAirState.bFunDirectLevel = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bFunDirectLevel = false;
                                }
                                if ((bydata[4] & 1) > 0) {
                                    FocusXBSCan.this.mCarAirState.bFunDirectFoot = true;
                                } else {
                                    FocusXBSCan.this.mCarAirState.bFunDirectFoot = false;
                                }
                                FocusXBSCan.this.mCarAirState.byFunStrength = bydata[5] & 15;
                                FocusXBSCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[6] & 240) >> 4;
                                FocusXBSCan.this.mCarAirState.bRightSeatHotLevel = bydata[6] & 15;
                                FocusXBSCan.this.mCarAirState.byLeftColdLevel = (bydata[7] & 240) >> 4;
                                FocusXBSCan.this.mCarAirState.byRightColdLevel = bydata[7] & 15;
                                if (bydata.length > 11) {
                                    int i2 = (bydata[11] & 128) >> 7;
                                    FocusXBSCan.this.mCarAirState.m_byTempUnit = i2;
                                    FocusXBSCan.this.mbTmpUnitC = FocusXBSCan.this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", FocusXBSCan.this.mbTmpUnitC);
                                    FocusXBSCan.this.bCarSpeedUnitkmh = FocusXBSCan.this.mProvider.getRecordBoolean("Sys_Car_Speed_Unit", true);
                                    if (i2 == 0) {
                                        if (!FocusXBSCan.this.mbTmpUnitC) {
                                            FocusXBSCan.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                            FocusXBSCan.this.mbTmpUnitC = true;
                                        }
                                        if (!FocusXBSCan.this.bCarSpeedUnitkmh) {
                                            FocusXBSCan.this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                            FocusXBSCan.this.bCarSpeedUnitkmh = true;
                                        }
                                    } else {
                                        if (FocusXBSCan.this.mbTmpUnitC) {
                                            FocusXBSCan.this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                            FocusXBSCan.this.mbTmpUnitC = false;
                                        }
                                        if (FocusXBSCan.this.bCarSpeedUnitkmh) {
                                            FocusXBSCan.this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                            FocusXBSCan.this.bCarSpeedUnitkmh = false;
                                        }
                                    }
                                }
                                int i3 = bydata[8] & 255;
                                if (FocusXBSCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (i3 == 0) {
                                        string4 = FocusXBSCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (i3 != 127) {
                                        string4 = i3 != 255 ? (((double) i3) * 0.5d) + "°C" : FocusXBSCan.this.mContext.getString(R.string.lbl_hi);
                                    } else {
                                        string4 = "";
                                    }
                                    string = EventUtils.LoadTempText(FocusXBSCan.this.mContext, string4, FocusXBSCan.this.mbTmpUnitC);
                                } else if (i3 == 0) {
                                    string = FocusXBSCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i3 != 127) {
                                    string = i3 != 255 ? i3 + "°F" : FocusXBSCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string = "";
                                }
                                FocusXBSCan.this.mCarAirState.m_byLeftTemp = string;
                                int i4 = bydata[9] & 255;
                                if (FocusXBSCan.this.mCarAirState.m_byTempUnit == 0) {
                                    if (i4 == 0) {
                                        string3 = FocusXBSCan.this.mContext.getString(R.string.lbl_lo);
                                    } else if (i4 != 127) {
                                        string3 = i4 != 255 ? (((double) i4) * 0.5d) + "°C" : FocusXBSCan.this.mContext.getString(R.string.lbl_hi);
                                    } else {
                                        string3 = "";
                                    }
                                    string2 = EventUtils.LoadTempText(FocusXBSCan.this.mContext, string3, FocusXBSCan.this.mbTmpUnitC);
                                } else if (i4 == 0) {
                                    string2 = FocusXBSCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (i4 != 127) {
                                    string2 = i4 != 255 ? i4 + "°F" : FocusXBSCan.this.mContext.getString(R.string.lbl_hi);
                                } else {
                                    string2 = "";
                                }
                                FocusXBSCan.this.mCarAirState.m_byRighTemp = string2;
                                if (!FocusXBSCan.this.mCarAirState.bAirOn) {
                                    FocusXBSCan.this.mCarAirState.bMaxFrontOn = false;
                                    FocusXBSCan.this.mCarAirState.bAcMax = false;
                                    FocusXBSCan.this.mCarAirState.bAcOn = false;
                                    FocusXBSCan.this.mCarAirState.m_byRighTemp = "";
                                    FocusXBSCan.this.mCarAirState.m_byLeftTemp = "";
                                }
                                ArrayCopyUtil.arraycopy(bydata, 0, FocusXBSCan.mAirDataold, 0, 12);
                                if (Arrays.equals(FocusXBSCan.mAirData, FocusXBSCan.mAirDataold)) {
                                    z = false;
                                } else {
                                    ArrayCopyUtil.arraycopy(FocusXBSCan.mAirDataold, 0, FocusXBSCan.mAirData, 0, 12);
                                }
                                if (BaseCan.bFirstRecAir) {
                                    BaseCan.bFirstRecAir = false;
                                }
                                EventUtils.sendAirInfoBroadcast(FocusXBSCan.this.mContext, EventUtils.MCU_CAR_AIR_INFO, bydata);
                                if (z) {
                                    FocusXBSCan.this.mHandler.sendEmptyMessage(4096);
                                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, FocusXBSCan.this.mCarAirState);
                                    if (BaseCan.mApp != null) {
                                        BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                                    }
                                }
                                if (bydata.length <= 10 || FocusXBSCan.this.iOusideTempOld == (i = ((bydata[10] & 255) / 2) - 40)) {
                                    return;
                                }
                                FocusXBSCan.this.iOusideTempOld = i;
                                Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent2.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanRearAirCmd(byte[] bydata) {
                            boolean z = true;
                            if ((bydata[3] & 64) > 0) {
                                FocusXBSCan.this.mCarAirState.bRearAirOn = true;
                            } else {
                                FocusXBSCan.this.mCarAirState.bRearAirOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                FocusXBSCan.this.mCarAirState.bRearLock = true;
                            } else {
                                FocusXBSCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                FocusXBSCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                FocusXBSCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            FocusXBSCan.this.mCarAirState.byRearFunStrength = bydata[3] & 15;
                            int i = bydata[5] & 255;
                            if (i == 0) {
                                FocusXBSCan.this.mCarAirState.m_byRearLeftTemp = "";
                            } else {
                                FocusXBSCan.this.mCarAirState.m_byRearLeftTemp = i + "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, FocusXBSCan.mAirRearData, 0, 8);
                            if (Arrays.equals(FocusXBSCan.mAirRearData, FocusXBSCan.mAirRearDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(FocusXBSCan.mAirRearData, 0, FocusXBSCan.mAirRearDataold, 0, 8);
                            }
                            if (z) {
                                FocusXBSCan.this.mHandler.sendEmptyMessage(4152);
                            }
                        }

                        public void OnHandleCanFrontBackRadarInfoCmd(byte[] bydata) {
                            for (int i = 0; i < 4; i++) {
                                int i2 = i + 5;
                                if (bydata[i2] >= 0 && bydata[i2] <= FocusXBSCan.this.iRadarArray.length) {
                                    BaseCan.m_stHeadRadarInfo[i] = (byte) FocusXBSCan.this.iRadarArray[bydata[i2]];
                                }
                            }
                            for (int i3 = 0; i3 < 4; i3++) {
                                int i4 = i3 + 9;
                                if (bydata[i4] >= 0 && bydata[i4] <= FocusXBSCan.this.iRadarArray.length) {
                                    BaseCan.m_stBackRadarInfo[i3] = (byte) FocusXBSCan.this.iRadarArray[bydata[i4]];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(FocusXBSCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(FocusXBSCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 242;
                                Log.i(FocusXBSCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 242, 7);
                                Log.i(FocusXBSCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            BaseCan.sendBroadcastCanDataExtra(FocusXBSCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanCarStatusInfo1Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanCarStatusInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 17) {
                                return;
                            }
                            FocusXBSCan.m_stBasicInfo.iAmbientTemp = bydata[3] & 255;
                            FocusXBSCan.m_stBasicInfo.iTankairTemp = bydata[4] & 255;
                            FocusXBSCan.m_stBasicInfo.iRemainingoil = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            FocusXBSCan.m_stBasicInfo.iTotalmileage = ((bydata[7] << 16) & 16711680) | ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            FocusXBSCan.m_stBasicInfo.iBatteryvoltage = bydata[10] & 255;
                            FocusXBSCan.m_stBasicInfo.iFaultCodeInfo = bydata[11] & 255;
                            FocusXBSCan.m_stBasicInfo.iMILLightMileage = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            FocusXBSCan.m_stBasicInfo.iFaultCodeClearedMileage = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            FocusXBSCan.m_stBasicInfo.iRuntimeStartup = (bydata[17] & 255) | ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarStatusInfo2Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanCarStatusInfo2Cmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            FocusXBSCan.this.iCarSpeed = (byte) (bydata[3] & 255);
                            FocusXBSCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            FocusXBSCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr = {(byte) FocusXBSCan.this.iCarSpeed, FocusXBSCan.this.byEngineSpeedH, FocusXBSCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            FocusXBSCan.m_stBasicInfo.iEngineloadrate = bydata[6] & 255;
                            FocusXBSCan.m_stBasicInfo.iEnginecoolantTemp = bydata[7] & 255;
                            FocusXBSCan.m_stBasicInfo.iShorttermfuelcorrection = bydata[8] & 255;
                            FocusXBSCan.m_stBasicInfo.iLongtermfuelcorrection = bydata[9] & 255;
                            FocusXBSCan.m_stBasicInfo.iThrottleposition = bydata[10] & 255;
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] lpCmdData) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            Log.i(FocusXBSCan.TAG, "OnHandleCanBasicStatusCmd: " + FocusXBSCan.this.bYouTai);
                            BaseCan.mbyDoorData = (byte) (lpCmdData[3] & 252);
                            int i = Build.VERSION.SDK_INT;
                            if ((lpCmdData[3] & 64) > 0) {
                                FocusXBSCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((lpCmdData[3] & 128) > 0) {
                                FocusXBSCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((lpCmdData[3] & 32) > 0) {
                                FocusXBSCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((lpCmdData[3] & 16) > 0) {
                                FocusXBSCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((lpCmdData[3] & 8) > 0) {
                                FocusXBSCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((lpCmdData[3] & 4) > 0) {
                                FocusXBSCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                FocusXBSCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (FocusXBSCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (FocusXBSCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (FocusXBSCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (FocusXBSCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (FocusXBSCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (FocusXBSCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (lpCmdData.length > 4) {
                                int i2 = (lpCmdData[4] & 2) > 0 ? 1 : 0;
                                if ((lpCmdData[4] & 1) > 0) {
                                    i2 = 3;
                                }
                                FocusXBSCan.this.mProvider.updateRecord(SysProviderOpt.SYS_PASSENGERON_AIRBAG_LIGHT_KEY, i2 + "");
                                byte[] bArr = {46, 0, 5, 0, (byte) (lpCmdData[4] & 3)};
                                Intent intent2 = new Intent(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
                                intent2.putExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA, bArr);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanSoundInfoCmd(byte[] bydata) {
                            int i;
                            Log.i(FocusXBSCan.TAG, "OnHandleCanSoundInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length >= 9 && FocusXBSCan.this.iMainVolOld != (i = bydata[8] & 255)) {
                                FocusXBSCan.this.iMainVolOld = i;
                                Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                                intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, bydata[8] & 255);
                                FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanTpmsInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            FocusXBSCan.m_stBasicInfo.iTirePressure[0] = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            FocusXBSCan.m_stBasicInfo.iTirePressure[1] = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            FocusXBSCan.m_stBasicInfo.iTirePressure[2] = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            FocusXBSCan.m_stBasicInfo.iTirePressure[3] = (bydata[10] & 255) | ((bydata[9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarSourceInfoCmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanCarSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1) {
                                EventUtils.startActivityIfNotRuning(FocusXBSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                return;
                            }
                            if ((bydata[3] & 255) == 2) {
                                EventUtils.startActivityIfNotRuning(FocusXBSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                return;
                            }
                            if ((bydata[3] & 255) == 3) {
                                EventUtils.startActivityIfNotRuning(FocusXBSCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            } else {
                                if ((bydata[3] & 255) == 4 || (bydata[3] & 255) == 5) {
                                    return;
                                }
                                byte b = bydata[3];
                            }
                        }

                        public void OnHandleCanScreenInfo1Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanScreenInfo1Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO);
                            intent.putExtra(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO1_DATA, bydata);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanScreenInfo2Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanScreenInfo2Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO);
                            intent.putExtra(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO2_DATA, bydata);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanScreenInfo3Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanScreenInfo3Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO);
                            intent.putExtra(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO3_DATA, bydata);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanScreenInfo4Cmd(byte[] bydata) {
                            Log.i(FocusXBSCan.TAG, "OnHandleCanScreenInfo4Cmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO);
                            intent.putExtra(EventUtils.ACTION_XBS_SMALL_SCREEN_INFO4_DATA, bydata);
                            FocusXBSCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FocusXBSCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanVersionCmd2(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(FocusXBSCan.TAG, "strCanVer2: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer2(str);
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

    class FocusClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        FocusClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FocusXBSCan.this.sendFocusAirkey(2, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(2, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FocusXBSCan.this.sendFocusAirkey(4, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(4, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FocusXBSCan.this.sendFocusAirkey(23, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(23, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FocusXBSCan.this.sendFocusAirkey(3, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(3, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FocusXBSCan.this.sendFocusAirkey(24, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(24, (byte) 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (FocusXBSCan.this.mlytRearAir != null) {
                        if (FocusXBSCan.this.mlytRearAir.getVisibility() == 8) {
                            FocusXBSCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            FocusXBSCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            FocusXBSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            FocusXBSCan.this.mlytRearAir.setVisibility(0);
                        } else {
                            FocusXBSCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            FocusXBSCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            FocusXBSCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            FocusXBSCan.this.mlytRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FocusXBSCan.this.sendFocusAirkey(8, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(8, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    FocusXBSCan.this.sendFocusAirkey(11, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(11, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FocusXBSCan.this.sendFocusAirkey(32, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(32, (byte) 0);
                    FocusXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FocusXBSCan.this.sendFocusAirkey(10, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(10, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FocusXBSCan.this.sendFocusAirkey(9, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(9, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FocusXBSCan.this.sendFocusAirkey(33, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(33, (byte) 0);
                    FocusXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FocusXBSCan.this.sendFocusAirkey(13, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(13, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FocusXBSCan.this.sendFocusAirkey(12, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    FocusXBSCan.this.sendFocusAirkey(28, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(28, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    FocusXBSCan.this.sendFocusAirkey(27, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(27, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    FocusXBSCan.this.sendFocusAirkey(7, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(7, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FocusXBSCan.this.sendFocusAirkey(1, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FocusXBSCan.this.sendFocusAirkey(6, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(6, (byte) 0);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    FocusXBSCan.this.sendFocusAirkey(39, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(39, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    FocusXBSCan.this.sendFocusAirkey(22, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(22, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    FocusXBSCan.this.sendFocusAirkey(21, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(21, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    FocusXBSCan.this.sendFocusAirkey(20, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    FocusXBSCan.this.sendFocusAirkey(19, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(19, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    FocusXBSCan.this.sendFocusAirkey(18, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(18, (byte) 0);
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    FocusXBSCan.this.sendFocusAirkey(17, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(17, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FocusXBSCan.this.sendFocusAirkey(15, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(15, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FocusXBSCan.this.sendFocusAirkey(14, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(14, (byte) 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    FocusXBSCan.this.sendFocusAirkey(30, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(30, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    FocusXBSCan.this.sendFocusAirkey(29, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(29, (byte) 0);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FocusXBSCan.this.sendFocusAirkey(31, (byte) 1);
                    FocusXBSCan.this.sendFocusAirkey(31, (byte) 0);
                    break;
            }
        }
    }

    void sendFocusAirkey(int key, byte keyState) {
        if (keyState == 1) {
            return;
        }
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = EventUtils.CMD_SYS_RTC_TIME;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendFocusSoucekey(int iMode) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -124;
        bArr[2] = 2;
        bArr[3] = (byte) (iMode & 255);
        bArr[4] = 0;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (FocusXBSCan.this.mBtnDelLongClick != null) {
                    FocusXBSCan.this.mBtnDelLongClick.exitThread();
                    FocusXBSCan.this.mBtnDelLongClick = null;
                }
                FocusXBSCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                FocusXBSCan.this.mBtnDelLongClick.setView(v, this, this);
                FocusXBSCan.this.mBtnDelLongClick.start();
                FocusXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (FocusXBSCan.this.mBtnDelLongClick != null) {
                return FocusXBSCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(FocusXBSCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    FocusXBSCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    FocusXBSCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    FocusXBSCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    FocusXBSCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    FocusXBSCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    FocusXBSCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (FocusXBSCan.this.mCarType == 161) {
                        FocusXBSCan.this.sendVWAirKey(3);
                    } else {
                        FocusXBSCan.this.sendVWAirKey(38);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    FocusXBSCan.this.sendVWAirKey(20);
                    FocusXBSCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    FocusXBSCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    FocusXBSCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FocusXBSCan.this.sendVWAirKey(21);
                    FocusXBSCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    FocusXBSCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FocusXBSCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FocusXBSCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    FocusXBSCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    FocusXBSCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    FocusXBSCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    FocusXBSCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    FocusXBSCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FocusXBSCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FocusXBSCan.this.sendVWAirKey(12);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    FocusXBSCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    FocusXBSCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    FocusXBSCan.this.sendVWAirKey(61);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    FocusXBSCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    FocusXBSCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    FocusXBSCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    FocusXBSCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    FocusXBSCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    FocusXBSCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        sendCamryAirKey(key);
    }

    public void sendCamryAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        if (this.mCarType == 46) {
            if (this.bYouTai) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (this.mCarType == 161) {
            if (this.mCarYear == 8) {
                bArr[6] = 1;
            } else {
                bArr[6] = 2;
            }
        } else if (this.bYouTai) {
            bArr[6] = 19;
        } else {
            bArr[6] = 17;
        }
        bArr[7] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
            }
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f4  */
    public void OnRefreshCanAirInfo() {
        boolean z;
        if (this.mCarAirView == null) {
            return;
        }
        Log.i(TAG, "OnRefreshCanAirInfo");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z2 = true;
        }
        boolean z3 = z2;
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
            z3 = true;
        }
        if (z3) {
            setAirWindModeAnimStart(0);
        }
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvFanAuto);
        if (this.mCarAirState.bBigAutoOn) {
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i == 0) {
            if (textView2 != null) {
                textView2.setText("");
            }
        } else if (i == 1 || i == 2 || i == 3 || i == 4) {
            if (textView2 != null) {
                textView2.setText("" + i);
            }
        } else if (i == 15) {
            if (textView2 != null) {
                textView2.setText("");
            }
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 == 0) {
            if (textView3 != null) {
                textView3.setText("");
            }
        } else if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            if (textView3 != null) {
                textView3.setText("" + i2);
            }
        } else if (i2 == 15) {
            if (textView3 != null) {
                textView3.setText("");
            }
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            if (textView4 != null) {
                textView4.setText("" + i3);
            }
        } else if (i3 == 15) {
            if (textView4 != null) {
                textView4.setText("");
            }
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView5 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if (i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) {
                if (textView5 != null) {
                    textView5.setText("" + i4);
                    return;
                }
                return;
            } else if (i4 != 15) {
                return;
            }
        }
        if (textView5 != null) {
            textView5.setText("");
        }
    }

    private void setAirFanLevel(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (this.mCarType == 161 && this.mCarYear == 8) {
            horizonSeekBar.setMax(4);
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFocusAirInfor(byte[] bydata) {
        String string;
        String string2;
        Log.i(TAG, "******refreshFocusAirInfor*****: " + EventUtils.bytesToHexString(bydata));
        if (bydata.length <= 0) {
            return;
        }
        int i = bydata[0] & 255;
        if (i == 0 || i == 255) {
            string = "";
        } else if (i == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        if (this.mCarType == 45) {
            i3 = bydata[0] & 255;
        }
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 <= 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 >= 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        int i5 = bydata[2] & 15;
        this.mCarAirState.byFunStrength = i5;
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
            case 0:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 1:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 2:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 3:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 6:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 7:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
        }
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if (this.mCarType == 45) {
            this.mCarAirState.bDualOn = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bMaxFrontOn = false;
            this.mCarAirState.bHuaFenOn = false;
            this.mCarAirState.bAcMax = false;
            this.mCarAirState.bDualOn = false;
            this.mCarAirState.bAcOn = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFordF150AirInfor(byte[] bydata) {
        String string;
        String string2;
        int i = bydata[0] & 255;
        if (i == 0 || i == 255) {
            string = "";
        } else if (i == 16) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 80) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i2 = i * 5;
            string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
        }
        this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        int i3 = bydata[1] & 255;
        if (i3 == 0 || i3 == 255) {
            string2 = "";
        } else if (i3 == 16) {
            string2 = this.mContext.getString(R.string.lbl_lo);
        } else if (i3 == 80) {
            string2 = this.mContext.getString(R.string.lbl_hi);
        } else {
            int i4 = i3 * 5;
            string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
        }
        this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        int i5 = bydata[2] & 15;
        if (i5 >= 0 && i5 <= 7) {
            this.mCarAirState.byFunStrength = i5;
        }
        if (this.mCarType == 161 && this.mCarYear == 8) {
            this.mCarAirState.byMaxFunStrengthStall = 4;
            this.mCarAirState.bSmallAutoHide = true;
            this.mCarAirState.bDualHide = true;
        }
        if (i5 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
            case 0:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 1:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 2:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 3:
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 6:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                break;
            case 7:
                this.mCarAirState.bFunDirectHead = true;
                this.mCarAirState.bFunDirectLevel = true;
                this.mCarAirState.bFunDirectFoot = true;
                break;
        }
        this.mCarAirState.bLeftSeatHotLevel = bydata[3] & 3;
        this.mCarAirState.bRightSeatHotLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void OnRefreshRearCanAirInfo() {
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        String str = this.mCarAirState.m_byRearLeftTemp;
        if (textView != null) {
            textView.setText(str);
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
    }

    private void setRearAirFanLevel(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        Log.i(TAG, "setRearAirFanLevel: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    void sendTouchPos(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = EventUtils.MCU_KEY_RAIDO_BND;
        bArr[2] = 5;
        bArr[3] = (byte) downUpState;
        bArr[4] = (byte) ((x & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[5] = (byte) (x & 255);
        bArr[6] = (byte) ((y & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[7] = (byte) (y & 255);
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[11];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
                mApp.getEvtService().sendCanbusData(bArr2);
            } else {
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendFocuskey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = EventUtils.CMD_DISC_AUTO_IN;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[8];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                mApp.getEvtService().sendCanbusData(bArr2);
            } else {
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
