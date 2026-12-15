package com.szchoiceway.canbus.GMOld;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BuickCanService extends BaseCanNew {
    private static final int CAN_ORIGINAL_CAR_INFO_CMD_TD = 94;
    private static final int DT_AIR2_INFOR = 41;
    private static final int DT_AIR_INFOR = 3;
    private static final int DT_AIR_SEAT_COLD_INFOR = 19;
    private static final int DT_BASE_INFOR = 36;
    private static final int DT_CAN_DASHBORD_INFO = 54;
    private static final int DT_CAN_VEHICLE_INFO = 49;
    private static final int DT_CAN_VERSION = 48;
    private static final int DT_CAR_SPEED = 11;
    private static final int DT_CAR_TYPE_INFOR = 96;
    private static final int DT_ENGINE_SPEED = 20;
    private static final int DT_F_RADAR_INFOR = 35;
    private static final int DT_KEY_INFOR = 1;
    private static final int DT_LIGHT_INFOR = 4;
    private static final int DT_RADAR_ONOFF = 7;
    private static final int DT_REAR_AIR_INFOR = 40;
    private static final int DT_REAR_KEY_INFOR = 98;
    private static final int DT_R_RADAR_INFOR = 34;
    private static final int DT_TURN_LIGHT = 21;
    private static final int DT_WHEEL_DEGREE = 38;
    public static final int HANDLER_ATSL_KEY_UP_EVENT = 235;
    public static final int HANDLER_REFRESH_CAN_INFOR = 236;
    public static final byte MDT_AUX_OTHER = 48;
    public static final byte MDT_DVD_VDO = 33;
    public static final byte MDT_ENHANCED_ADO = 17;
    public static final byte MDT_FILE_BASED_VDO = 32;
    public static final byte MDT_IPOD = 18;
    public static final byte MDT_OTHER_VDO = 34;
    public static final byte MDT_PHONE = 64;
    public static final byte MDT_SIMPLE_ADO = 16;
    public static final byte MDT_TUNER = 1;
    public static final byte MDT_USB_ADO = 19;
    public static final byte SRC_AUX = 7;
    public static final byte SRC_CDC = 13;
    public static final byte SRC_DISC = 2;
    public static final byte SRC_DVBT = 10;
    public static final byte SRC_IPOD = 6;
    public static final byte SRC_NAVI = 4;
    public static final byte SRC_OFF = 0;
    public static final byte SRC_OTHER = 12;
    public static final byte SRC_PHONE = 5;
    public static final byte SRC_PHONE_A2DP = 11;
    public static final byte SRC_SD = 9;
    public static final byte SRC_TUNER = 1;
    public static final byte SRC_TV = 3;
    public static final byte SRC_USB = 8;
    protected static final String TAG = "BuickCanService";
    private static final int WHAT_AIR2_DATA = 4153;
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_DATA = 4152;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_GET_WHEEL_DATA = 1280;
    private static final int WHAT_KEY_UP = 1539;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SHOW_WND = 4099;
    private static boolean bGolf7Enable = false;
    private boolean autoSwitch;
    private boolean bAndroidSwitch;
    private boolean bCarSpeedUnitkmh;
    private boolean bTempUinitC;
    int downUpState;
    public int iHostBtnKey;
    private int iOutsideTmpBK;
    private int lastMode;
    byte[] mAir2Data;
    byte[] mAir2DataOld;
    byte[] mAirData;
    byte[] mAirDataOld;
    byte[] mAirRearData;
    byte[] mAirRearDataOld;
    private boolean mGetVersionSuccess;
    private Handler mHandler;
    private boolean mIsSpeakingMode;
    protected SysInforModule mModel;
    byte[] mRadarData;
    boolean mRadarOnOff;
    int mScreenHeight;
    int mScreenWidth;
    byte[] mSpeedData;
    private String mTopClassName;
    private String mTopPackageName;
    private boolean mUseCanBusMode;
    private int mWheelKeyCount;
    int mX;
    int mXpos;
    int mY;
    int mYpos;

    void registerReceiver() {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void unregisterReceiver() {
    }

    static /* synthetic */ int access$1308(BuickCanService buickCanService) {
        int i = buickCanService.mWheelKeyCount;
        buickCanService.mWheelKeyCount = i + 1;
        return i;
    }

    public BuickCanService(Context context) {
        super(context);
        this.mRadarData = new byte[9];
        this.mAirData = new byte[8];
        this.mAirDataOld = new byte[9];
        this.mAirRearData = new byte[4];
        this.mAirRearDataOld = new byte[4];
        this.mAir2Data = new byte[7];
        this.mAir2DataOld = new byte[7];
        this.mRadarOnOff = false;
        this.mSpeedData = new byte[3];
        this.mWheelKeyCount = 0;
        this.mGetVersionSuccess = false;
        this.mUseCanBusMode = false;
        this.mModel = new SysInforModule();
        this.bCarSpeedUnitkmh = true;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.iOutsideTmpBK = 0;
        this.lastMode = 99;
        this.autoSwitch = false;
        this.bAndroidSwitch = false;
        this.mTopPackageName = "";
        this.mTopClassName = "";
        this.bTempUinitC = true;
        this.mIsSpeakingMode = false;
        this.iHostBtnKey = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.BuickCanService.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int recordInteger;
                int i = message.what;
                if (i == 235) {
                    BuickCanService.this.sendCarKey(0);
                    return;
                }
                if (i != 236) {
                    if (i == 1280) {
                        removeMessages(1280);
                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    BuickCanService.this.getCanData(38);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                        sendEmptyMessageDelayed(1280, 300L);
                        return;
                    }
                    if (i == BuickCanService.WHAT_KEY_UP) {
                        BuickCanService.this.sendBuickCarKey(message.arg1, (byte) 0);
                        return;
                    }
                    if (i == 4096) {
                        byte[] bArr = (byte[]) message.obj;
                        if (BuickCanService.this.mCarType == 15 || BuickCanService.this.mCarType == 16 || BuickCanService.this.mCarType == 17 || BuickCanService.this.mCarType == 18 || BuickCanService.this.mCarType == 1470 || BuickCanService.this.mCarType == 1460 || BuickCanService.this.mCarType == 176 || BuickCanService.this.mCarType == 177) {
                            BuickCanService.this.refreshBuickAirInfor(bArr);
                        } else {
                            BuickCanService.this.refreshCarAirInfor(bArr);
                        }
                        BuickCanService.this.refreshAirUI();
                        return;
                    }
                    if (i == 4098) {
                        BuickCanService.this.sendAirKey(0);
                        return;
                    }
                    if (i == 4102) {
                        if (BuickCanService.this.mLogoType == 220 || BuickCanService.this.mLogoType == 349 || BuickCanService.this.mLogoType == 353 || BuickCanService.this.mLogoType == 221 || BuickCanService.this.mLogoType == 224 || BuickCanService.this.mLogoType == 257 || BuickCanService.this.mLogoType == 258 || BuickCanService.this.mLogoType == 259 || BuickCanService.this.mLogoType == 260) {
                            return;
                        }
                        BuickCanService buickCanService = BuickCanService.this;
                        buickCanService.upgradeBTState(buickCanService.mBTConnectState);
                        return;
                    }
                    switch (i) {
                        case BuickCanService.WHAT_CAN_CAR_CONSOLE_EVT /* 4151 */:
                            Log.i(BuickCanService.TAG, "msg.arg1 = " + message.arg1);
                            BuickCanService.this.OnStartActivity(message.arg1);
                            break;
                        case 4152:
                            BuickCanService.this.refreshCarRearAirInfor((byte[]) message.obj);
                            BuickCanService.this.refreshAirUI();
                            break;
                        case 4153:
                            BuickCanService.this.refreshCarAir2Infor((byte[]) message.obj);
                            BuickCanService.this.refreshAirUI();
                            break;
                    }
                    return;
                }
                if (BuickCanService.this.bFirstPowerOn) {
                    BuickCanService.this.bFirstPowerOn = false;
                    BuickCanService.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    if (BuickCanService.this.mAirSupplierID == 18) {
                        if (Build.VERSION.SDK_INT >= 27) {
                            recordInteger = BuickCanService.this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0);
                        } else {
                            recordInteger = !BuickCanService.this.mProvider.getRecordBoolean("Sys_Backcar_type_key_set", false) ? 1 : 0;
                        }
                        byte[] bArr2 = {-18, 2, 3, 0};
                        if (recordInteger == 0 || recordInteger == 4) {
                            bArr2[3] = 0;
                        } else {
                            bArr2[3] = 1;
                        }
                        BuickCanService.this.SendCmdLstToCanbus(bArr2);
                    }
                }
                removeMessages(236);
                BuickCanService.this.getCanData(3);
                BuickCanService.this.getCanData(19);
                BuickCanService.this.getCanData(36);
                sendEmptyMessageDelayed(236, 8000L);
                if (!BuickCanService.this.mGetVersionSuccess) {
                    BuickCanService.this.getCanData(48);
                }
                if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 15) {
                    BuickCanService.this.setCarTypeInfor(0, (byte) 0);
                } else if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 16) {
                    if (BaseCanNew.mApp.getLogoType() == 220) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 1);
                        } else if (BuickCanService.this.mCarYear == 2) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 2);
                        } else if (BuickCanService.this.mCarYear == 3) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 3);
                        } else if (BuickCanService.this.mCarYear == 4) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 4);
                        } else if (BuickCanService.this.mCarYear == 5) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 5);
                        } else if (BuickCanService.this.mCarYear == 6) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 6);
                        } else if (BuickCanService.this.mCarYear == 7) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 7);
                        } else if (BuickCanService.this.mCarYear == 8 || BuickCanService.this.mCarYear == 11) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 8);
                        } else if (BuickCanService.this.mCarYear == 9 || BuickCanService.this.mCarYear == 12) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 9);
                        } else if (BuickCanService.this.mCarYear == 10) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 10);
                        } else {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 0);
                        }
                    } else if (BaseCanNew.mApp.getLogoType() == 349) {
                        if (BuickCanService.this.mCarYear == 3) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 20);
                        } else if (BuickCanService.this.mCarYear == 2) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 16);
                        } else if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 18);
                        } else {
                            BuickCanService.this.setCarTypeInfor(84, (byte) 19);
                        }
                    } else if (BuickCanService.this.mLogoType == 353) {
                        if (BuickCanService.this.mCarYear == 3) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 20);
                        } else if (BuickCanService.this.mCarYear == 2) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 16);
                        } else if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 18);
                        } else {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 19);
                        }
                    } else if (BuickCanService.this.mLogoType == 221) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 1);
                        } else if (BuickCanService.this.mCarYear == 2) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 2);
                        } else if (BuickCanService.this.mCarYear == 3) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 3);
                        } else if (BuickCanService.this.mCarYear == 4) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 4);
                        } else if (BuickCanService.this.mCarYear == 5) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 5);
                        } else if (BuickCanService.this.mCarYear == 6) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 6);
                        } else if (BuickCanService.this.mCarYear == 7) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 7);
                        } else if (BuickCanService.this.mCarYear == 8) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 8);
                        } else if (BuickCanService.this.mCarYear == 9) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 9);
                        } else if (BuickCanService.this.mCarYear == 10) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 10);
                        } else if (BuickCanService.this.mCarYear == 11) {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 11);
                        } else {
                            BuickCanService.this.setCarTypeInfor(85, (byte) 0);
                        }
                    } else if (BuickCanService.this.mLogoType == 224) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 1);
                        } else if (BuickCanService.this.mCarYear == 2) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 2);
                        } else if (BuickCanService.this.mCarYear == 3) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 3);
                        } else if (BuickCanService.this.mCarYear == 4) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 4);
                        } else if (BuickCanService.this.mCarYear == 5) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 5);
                        } else if (BuickCanService.this.mCarYear == 6) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 6);
                        } else if (BuickCanService.this.mCarYear == 7) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 7);
                        } else if (BuickCanService.this.mCarYear == 8) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 8);
                        } else if (BuickCanService.this.mCarYear == 9) {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 9);
                        } else {
                            BuickCanService.this.setCarTypeInfor(87, (byte) 0);
                        }
                    } else if (BuickCanService.this.mLogoType == 257) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(88, (byte) 1);
                        } else {
                            BuickCanService.this.setCarTypeInfor(88, (byte) 0);
                        }
                    } else if (BuickCanService.this.mLogoType == 258) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(89, (byte) 1);
                        } else {
                            BuickCanService.this.setCarTypeInfor(89, (byte) 0);
                        }
                    } else if (BuickCanService.this.mLogoType == 259) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(90, (byte) 1);
                        } else {
                            BuickCanService.this.setCarTypeInfor(90, (byte) 0);
                        }
                    } else if (BuickCanService.this.mLogoType != 260) {
                        BuickCanService.this.setCarTypeInfor(0, (byte) 1);
                    } else if (BuickCanService.this.mCarYear == 1) {
                        BuickCanService.this.setCarTypeInfor(91, (byte) 1);
                    } else {
                        BuickCanService.this.setCarTypeInfor(91, (byte) 0);
                    }
                } else if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 17) {
                    BuickCanService.this.setCarTypeInfor(1, (byte) 0);
                } else if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 18) {
                    if (BaseCanNew.mApp.getLogoType() == 140) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(97, (byte) 1);
                        } else {
                            BuickCanService.this.setCarTypeInfor(19);
                        }
                    } else if (BaseCanNew.mApp.getLogoType() == 134) {
                        if (BuickCanService.this.mCarYear == 1) {
                            BuickCanService.this.setCarTypeInfor(96, (byte) 0);
                        } else {
                            BuickCanService.this.setCarTypeInfor(81, (byte) 0);
                        }
                    } else if (BaseCanNew.mApp.getLogoType() != 135) {
                        BuickCanService.this.setCarTypeInfor(1, (byte) 1);
                    } else if (BuickCanService.this.mCarYear == 1) {
                        BuickCanService.this.setCarTypeInfor(96, (byte) 1);
                    } else {
                        BuickCanService.this.setCarTypeInfor(81, (byte) 1);
                    }
                } else if (BaseCanNew.mApp.getCanCarType() == 1460) {
                    BuickCanService.this.setCarTypeInfor(6);
                } else if (BaseCanNew.mApp.getCanCarType() == 1470) {
                    BuickCanService.this.setCarTypeInfor(7);
                } else if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 176) {
                    BuickCanService.this.setCarTypeInfor(80, (byte) 0);
                } else if (BaseCanNew.mApp.getmCustomerType() == 4 && BaseCanNew.mApp.getCanCarType() == 177) {
                    BuickCanService.this.setCarTypeInfor(80, (byte) 1);
                } else if (BuickCanService.this.mAirSupplierID == 18 && BuickCanService.this.mLogoType == 221) {
                    BuickCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 0});
                }
                if (BaseCanNew.mApp.getLogoType() == 220 || BuickCanService.this.mLogoType == 349 || BuickCanService.this.mLogoType == 353 || BuickCanService.this.mLogoType == 221) {
                    if (BuickCanService.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_DUAL_KEY, true)) {
                        BuickCanService.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, 1});
                    } else {
                        BuickCanService.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, 0});
                    }
                }
                if (BuickCanService.this.mLogoType == 220 || BuickCanService.this.mLogoType == 349 || BuickCanService.this.mLogoType == 353 || BuickCanService.this.mLogoType == 224) {
                    int recordInteger2 = BuickCanService.this.mProvider.getRecordInteger(SysProviderOpt.SYS_LEFT_KNOB_FUNCTION_KEY, 0);
                    int recordInteger3 = BuickCanService.this.mProvider.getRecordInteger(SysProviderOpt.SYS_RIGHT_KNOB_FUNCTION_KEY, 0);
                    boolean recordBoolean = BuickCanService.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false);
                    Log.i(BuickCanService.TAG, "iLeft = " + recordInteger2 + ", iRight = " + recordInteger3);
                    BuickCanService.this.SendCmdLstToCanbus(new byte[]{-28, 4, (byte) recordInteger2, (byte) recordInteger3, recordBoolean ? (byte) 1 : (byte) 0, 0});
                }
            }
        };
        registerReceiver();
        startProcessCmdThread();
        if (mApp.getCanCarType() == 1460 || mApp.getCanCarType() == 1470) {
            this.mUseCanBusMode = true;
        } else if ((mApp.getCanCarType() == 15 || mApp.getCanCarType() == 16 || mApp.getCanCarType() == 17 || mApp.getCanCarType() == 18 || mApp.getCanCarType() == 176 || mApp.getCanCarType() == 177) && mApp.getmCustomerType() == 12) {
            this.mUseCanBusMode = true;
        }
        getCanData(4);
        getCanData(3);
        getCanData(19);
        getCanData(36);
        getCanData(48);
        this.mHandler.sendEmptyMessageDelayed(236, 3000L);
        getCanData(96);
        getCanData(48);
        if (this.mCustomerType == 4 && (this.mLogoType == 220 || this.mLogoType == 349 || this.mLogoType == 353 || this.mLogoType == 221 || this.mLogoType == 224 || this.mLogoType == 257 || this.mLogoType == 258 || this.mLogoType == 259 || this.mLogoType == 260)) {
            int i = Build.VERSION.SDK_INT;
        }
        Log.i(TAG, "***BuickCanService****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        if (this.mProcessHandler != null) {
            this.mProcessHandler.removeCallbacks(null);
            this.mProcessHandler.removeCallbacksAndMessages(null);
            this.mProcessHandler = null;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(null);
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            this.mHandler.removeMessages(236);
            this.mHandler.sendEmptyMessageDelayed(236, 2000L);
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
        Log.i(TAG, "BuickCanService: mCarYear = " + this.mCarYear);
        if (this.mCarType == 91 || this.mCarType == 90) {
            return R.layout.explorer_main_hi;
        }
        if (this.mCarType == 1470 || this.mCarType == 1460) {
            return R.layout.srx_main_hi;
        }
        if (this.mCarType == 3 || this.mCarType == 5 || this.mCarType == 16 || this.mCarType == 177) {
            if (this.mLogoType == 220 || this.mLogoType == 221) {
                return (this.mCarYear == 0 || this.mCarYear == 2 || this.mCarYear == 4 || this.mCarYear == 6 || this.mCarYear == 8 || this.mCarYear == 10) ? R.layout.activity_main_silverado_lo : R.layout.activity_main_silverado_hi;
            }
            if (this.mLogoType == 349 || this.mLogoType == 353) {
                return R.layout.activity_main_silverado_hi_22;
            }
            if (this.mLogoType == 224) {
                return (this.mCarYear == 0 || this.mCarYear == 2 || this.mCarYear == 4 || this.mCarYear == 6 || this.mCarYear == 8) ? R.layout.activity_main_tahoe_lo : R.layout.activity_main_tahoe_hi;
            }
            if (this.mLogoType == 257 || this.mLogoType == 258 || this.mLogoType == 260) {
                return R.layout.activity_main_silverado_hi;
            }
            return this.mLogoType == 259 ? R.layout.activity_main_gm_e : R.layout.activity_main_hi;
        }
        if (this.mCarType == 18 && this.mCustomerType == 4) {
            return R.layout.activity_main_hi_cruze;
        }
        if (this.mCarType == 8) {
            return R.layout.atsl_main;
        }
        return this.mCarType == 7 ? R.layout.atsl_main_hi : R.layout.activity_main_air;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        if (this.mCarType == 7 || this.mCarType == 8 || this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18 || this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 176 || this.mCarType == 177) {
            return;
        }
        if (this.mCarType == 19) {
            initVWView();
        } else {
            initCanView();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (this.mCarType == 7 || this.mCarType == 8) {
            btnAtsClickEvt(key);
            return;
        }
        if (this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18 || this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 176 || this.mCarType == 177) {
            btnBuickClickEvt(key);
        } else if (this.mCarType == 19) {
            btnVWClickEvt(key);
        } else {
            btnClickEvt(key);
        }
    }

    private void initVWView() {
        Log.i(TAG, "initView");
        bGolf7Enable = this.mProvider.getRecordBoolean(SysProviderOpt.CAN_GOLF7_ENABLE, bGolf7Enable);
    }

    private void initCanView() {
        Log.i(TAG, "initCanView");
        if (this.mCarType == 5 || this.mCarType == 6 || this.mCarType == 91 || this.mCarType == 90 || this.mLogoType == 20 || this.mLogoType == 184 || this.mLogoType == 185 || this.mLogoType == 200 || this.mCarType == 289) {
            displayView(120, true);
            displayView(121, true);
        }
    }

    public void btnClickEvt(int key) {
        if (key == 12) {
            sendAirKey(25);
            return;
        }
        if (key == 37) {
            sendAirKey(34);
            return;
        }
        if (key == 49) {
            sendAirKey(42);
            return;
        }
        if (key != 62) {
            if (key == 100) {
                sendAirKey(29);
                return;
            }
            switch (key) {
                case 0:
                    sendAirKey(1);
                    break;
                case 1:
                    Log.i(TAG, "btnFanAdd");
                    sendAirKey(10);
                    break;
                case 2:
                    Log.i(TAG, "btnFanSub");
                    sendAirKey(9);
                    break;
                case 3:
                    sendAirKey(3);
                    break;
                case 4:
                    sendAirKey(2);
                    break;
                case 5:
                    sendAirKey(5);
                    break;
                case 6:
                    sendAirKey(4);
                    break;
                case 7:
                    sendAirKey(21);
                    break;
                case 8:
                    sendAirKey(23);
                    break;
                case 9:
                    sendAirKey(24);
                    break;
                case 10:
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendAirKey(19);
                            break;
                        case 16:
                            sendAirKey(20);
                            break;
                        case 17:
                            sendAirKey(12);
                            break;
                        case 18:
                            sendAirKey(11);
                            break;
                        case 19:
                            sendAirKey(14);
                            break;
                        case 20:
                            sendAirKey(13);
                            break;
                        default:
                            switch (key) {
                                case 22:
                                    sendAirKey(18);
                                    break;
                                case 23:
                                    sendAirKey(7);
                                    break;
                                case 24:
                                    sendAirKey(8);
                                    break;
                                case 25:
                                    sendAirKey(6);
                                    break;
                                default:
                                    switch (key) {
                                        case 27:
                                            sendAirKey(33);
                                            break;
                                        case 28:
                                            sendAirKey(27);
                                            break;
                                        case 29:
                                            sendAirKey(28);
                                            break;
                                        case 30:
                                            sendAirKey(30);
                                            break;
                                        case 31:
                                            sendAirKey(31);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendAirKey(16);
    }

    public void btnAtsClickEvt(int key) {
        if (key != 10) {
            if (key == 12) {
                sendAirKey(25);
                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                return;
            }
            if (key != 62) {
                if (key == 122) {
                    sendAirKey(7);
                    return;
                }
                if (key == 123) {
                    sendAirKey(8);
                    return;
                }
                switch (key) {
                    case 0:
                        sendAirKey(1);
                        this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    case 1:
                        sendAirKey(10);
                        break;
                    case 2:
                        sendAirKey(9);
                        break;
                    case 3:
                        sendAirKey(3);
                        break;
                    case 4:
                        sendAirKey(2);
                        break;
                    case 5:
                        sendAirKey(5);
                        break;
                    case 6:
                        sendAirKey(4);
                        break;
                    case 7:
                        sendAirKey(21);
                        this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    case 8:
                        sendAirKey(23);
                        this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                        break;
                    default:
                        switch (key) {
                            case 15:
                                sendAirKey(19);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                            case 16:
                                sendAirKey(20);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                            case 17:
                                sendAirKey(12);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                            case 18:
                                sendAirKey(11);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                            case 19:
                                sendAirKey(14);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                            case 20:
                                sendAirKey(13);
                                this.mHandler.sendEmptyMessageDelayed(4098, 300L);
                                break;
                        }
                        break;
                }
            }
        }
        sendAirKey(16);
        this.mHandler.sendEmptyMessageDelayed(4098, 300L);
    }

    public void btnBuickClickEvt(int key) {
        Log.i(TAG, "btnBuickClickEvt: key = " + key);
        if (key != 62) {
            if (key == 104) {
                sendBuickAirkey(70, (byte) 1);
                sendBuickAirkey(70, (byte) 0);
                return;
            }
            if (key == 100) {
                sendBuickAirkey(64, (byte) 1);
                sendBuickAirkey(64, (byte) 0);
                return;
            }
            if (key == 101) {
                sendBuickAirkey(65, (byte) 1);
                sendBuickAirkey(65, (byte) 0);
                return;
            }
            if (key == 122) {
                sendBuickAirkey(38, (byte) 1);
                sendBuickAirkey(38, (byte) 0);
                return;
            }
            if (key == 123) {
                sendBuickAirkey(37, (byte) 1);
                sendBuickAirkey(37, (byte) 0);
                return;
            }
            switch (key) {
                case 0:
                    sendBuickAirkey(1, (byte) 1);
                    sendBuickAirkey(1, (byte) 0);
                    break;
                case 1:
                    sendBuickAirkey(10, (byte) 1);
                    sendBuickAirkey(10, (byte) 0);
                    break;
                case 2:
                    sendBuickAirkey(9, (byte) 1);
                    sendBuickAirkey(9, (byte) 0);
                    break;
                case 3:
                    sendBuickAirkey(3, (byte) 1);
                    sendBuickAirkey(3, (byte) 0);
                    break;
                case 4:
                    sendBuickAirkey(2, (byte) 1);
                    sendBuickAirkey(2, (byte) 0);
                    break;
                case 5:
                    sendBuickAirkey(5, (byte) 1);
                    sendBuickAirkey(5, (byte) 0);
                    break;
                case 6:
                    sendBuickAirkey(4, (byte) 1);
                    sendBuickAirkey(4, (byte) 0);
                    break;
                case 7:
                    sendBuickAirkey(21, (byte) 1);
                    sendBuickAirkey(21, (byte) 0);
                    break;
                case 8:
                    sendBuickAirkey(23, (byte) 1);
                    sendBuickAirkey(23, (byte) 0);
                    break;
                case 9:
                    sendBuickAirkey(24, (byte) 1);
                    sendBuickAirkey(24, (byte) 0);
                    break;
                case 10:
                    break;
                default:
                    switch (key) {
                        case 12:
                            if (this.mCarType == 1470 || this.mCarType == 1460) {
                                sendBuickAirkey(34, (byte) 1);
                                sendBuickAirkey(25, (byte) 0);
                            } else {
                                sendBuickAirkey(25, (byte) 1);
                                sendBuickAirkey(25, (byte) 0);
                            }
                            break;
                        case 13:
                            sendBuickAirkey(35, (byte) 1);
                            sendBuickAirkey(35, (byte) 0);
                            break;
                        case 14:
                            sendBuickAirkey(49, (byte) 1);
                            sendBuickAirkey(49, (byte) 0);
                            break;
                        case 15:
                            sendBuickAirkey(19, (byte) 1);
                            sendBuickAirkey(19, (byte) 0);
                            break;
                        case 16:
                            sendBuickAirkey(20, (byte) 1);
                            sendBuickAirkey(20, (byte) 0);
                            break;
                        case 17:
                            sendBuickAirkey(12, (byte) 1);
                            sendBuickAirkey(12, (byte) 0);
                            break;
                        case 18:
                            sendBuickAirkey(11, (byte) 1);
                            sendBuickAirkey(11, (byte) 0);
                            break;
                        case 19:
                            sendBuickAirkey(14, (byte) 1);
                            sendBuickAirkey(14, (byte) 0);
                            break;
                        case 20:
                            sendBuickAirkey(13, (byte) 1);
                            sendBuickAirkey(13, (byte) 0);
                            break;
                        case 21:
                            sendBuickAirkey(36, (byte) 1);
                            sendBuickAirkey(36, (byte) 0);
                            break;
                        case 22:
                            sendBuickAirkey(18, (byte) 1);
                            sendBuickAirkey(18, (byte) 0);
                            break;
                        case 23:
                            sendBuickAirkey(7, (byte) 1);
                            sendBuickAirkey(7, (byte) 0);
                            break;
                        case 24:
                            sendBuickAirkey(8, (byte) 1);
                            sendBuickAirkey(8, (byte) 0);
                            break;
                        case 25:
                            sendBuickAirkey(81, (byte) 1);
                            sendBuickAirkey(81, (byte) 0);
                            break;
                        default:
                            switch (key) {
                                case 27:
                                    sendBuickAirkey(80, (byte) 1);
                                    sendBuickAirkey(80, (byte) 0);
                                    break;
                                case 28:
                                    sendBuickAirkey(66, (byte) 1);
                                    sendBuickAirkey(66, (byte) 0);
                                    break;
                                case 29:
                                    sendBuickAirkey(67, (byte) 1);
                                    sendBuickAirkey(67, (byte) 0);
                                    break;
                                case 30:
                                    sendBuickAirkey(68, (byte) 1);
                                    sendBuickAirkey(68, (byte) 0);
                                    break;
                                case 31:
                                    sendBuickAirkey(69, (byte) 1);
                                    sendBuickAirkey(69, (byte) 0);
                                    break;
                                default:
                                    switch (key) {
                                        case 50:
                                            sendBuickAirkey(73, (byte) 1);
                                            sendBuickAirkey(73, (byte) 0);
                                            break;
                                        case 51:
                                            sendBuickAirkey(50, (byte) 1);
                                            sendBuickAirkey(50, (byte) 0);
                                            break;
                                        case 52:
                                            sendBuickAirkey(51, (byte) 1);
                                            sendBuickAirkey(51, (byte) 0);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        sendBuickAirkey(16, (byte) 1);
        sendBuickAirkey(16, (byte) 0);
    }

    public void btnVWClickEvt(int key) {
        Log.i(TAG, "btnVWClickEvt: key = " + key);
        if (key == 12) {
            sendVWAirKey(35);
            return;
        }
        if (key == 18) {
            sendVWAirKey(13);
            return;
        }
        if (key == 20) {
            sendVWAirKey(14);
            return;
        }
        if (key != 49) {
            if (key != 62) {
                if (key == 15) {
                    sendVWAirKey(38);
                    return;
                }
                if (key != 16) {
                    switch (key) {
                        case 0:
                            sendVWAirKey(1);
                            break;
                        case 1:
                            sendVWAirKey(20);
                            break;
                        case 2:
                            sendVWAirKey(21);
                            break;
                        case 3:
                            sendVWAirKey(9);
                            break;
                        case 4:
                            sendVWAirKey(10);
                            break;
                        case 5:
                            sendVWAirKey(11);
                            break;
                        case 6:
                            sendVWAirKey(12);
                            break;
                        case 7:
                            sendVWAirKey(2);
                            break;
                        case 8:
                            sendVWAirKey(16);
                            break;
                        case 9:
                            sendVWAirKey(39);
                            break;
                        case 10:
                            break;
                        default:
                            switch (key) {
                                case 22:
                                    sendVWAirKey(3);
                                    break;
                                case 23:
                                    sendVWAirKey(29);
                                    break;
                                case 24:
                                    sendVWAirKey(31);
                                    break;
                            }
                            break;
                    }
                    return;
                }
                sendVWAirKey(4);
                return;
            }
            sendVWAirKey(8);
            return;
        }
        sendVWAirKey(37);
    }

    public void upgradeBTState(int state) {
        boolean z = (state & 255) >= 4;
        if (z != this.mIsSpeakingMode) {
            this.mIsSpeakingMode = z;
            if (this.mCarType == 7 || this.mCarType == 8 || this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18 || this.mCarType == 176 || this.mCarType == 177) {
                if (this.mCarType == 176 || this.mCarType == 177) {
                    if (this.mCustomerType == 4) {
                        sendBuickCarKey(8, (byte) 1);
                        Message messageObtainMessage = this.mHandler.obtainMessage();
                        messageObtainMessage.what = WHAT_KEY_UP;
                        messageObtainMessage.arg1 = 8;
                        this.mHandler.sendMessageDelayed(messageObtainMessage, 150L);
                        return;
                    }
                    return;
                }
                if ((this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18) && this.mCustomerType == 4) {
                    if (this.mIsSpeakingMode) {
                        sendBuickCarKey(8, (byte) 1);
                        Message messageObtainMessage2 = this.mHandler.obtainMessage();
                        messageObtainMessage2.what = WHAT_KEY_UP;
                        messageObtainMessage2.arg1 = 8;
                        this.mHandler.sendMessageDelayed(messageObtainMessage2, 150L);
                        return;
                    }
                    sendBuickCarKey(9, (byte) 1);
                    Message messageObtainMessage3 = this.mHandler.obtainMessage();
                    messageObtainMessage3.what = WHAT_KEY_UP;
                    messageObtainMessage3.arg1 = 9;
                    this.mHandler.sendMessageDelayed(messageObtainMessage3, 150L);
                    return;
                }
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                try {
                    if (this.mIsSpeakingMode && mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                        if (this.mCarType == 7 || this.mCarType == 8) {
                            sendCarKey(8);
                            this.mHandler.sendEmptyMessageDelayed(235, 200L);
                        } else {
                            sendBuickCarKey(8, (byte) 1);
                            Message messageObtainMessage4 = this.mHandler.obtainMessage();
                            messageObtainMessage4.what = WHAT_KEY_UP;
                            messageObtainMessage4.arg1 = 8;
                            this.mHandler.sendMessageDelayed(messageObtainMessage4, 150L);
                        }
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendBackcarInfoToCan() {
        if (this.mAirSupplierID == 18 && this.mLogoType == 221) {
            if (this.mProvider.getRecordInteger("Sys_Backcar_type_key_set", 0) == 0) {
                SendCmdLstToCanbus(new byte[]{-18, 3, 2, 0, 1});
            } else {
                SendCmdLstToCanbus(new byte[]{-18, 3, 2, 0, 2});
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int iKey, int ikeyState) {
        Log.i(TAG, "handleMCUButtonKeyEvent iKey ikeyState = " + iKey + " | " + ikeyState);
        if (ikeyState != 1 && ikeyState != 2) {
            if (ikeyState == 0) {
                if (this.mAirSupplierID == 18) {
                    SendCmdLstToCanbus(new byte[]{-18, 2, 4, (byte) this.iHostBtnKey});
                    this.iHostBtnKey = 0;
                    return;
                } else {
                    sendBuickCarKey(this.iHostBtnKey, (byte) 0);
                    return;
                }
            }
            return;
        }
        if (this.mAirSupplierID == 18) {
            if (iKey == 2) {
                this.iHostBtnKey = 1;
                return;
            } else {
                if (iKey == 3) {
                    this.iHostBtnKey = 2;
                    return;
                }
                return;
            }
        }
        if (iKey == 2) {
            if ((this.mLogoType == 220 || this.mLogoType == 221) && ((this.mCarYear == 2 || this.mCarYear == 3) && this.mUpDownSet == 1)) {
                this.iHostBtnKey = 5;
            } else {
                this.iHostBtnKey = 12;
            }
        } else if (iKey == 3) {
            if ((this.mLogoType == 220 || this.mLogoType == 221) && ((this.mCarYear == 2 || this.mCarYear == 3) && this.mUpDownSet == 1)) {
                this.iHostBtnKey = 4;
            } else {
                this.iHostBtnKey = 11;
            }
        } else if (iKey == 4 || iKey == 1) {
            this.iHostBtnKey = 1;
        }
        if (ikeyState == 1) {
            sendBuickCarKey(this.iHostBtnKey, (byte) 1);
        } else if (ikeyState == 2) {
            sendBuickCarKey(this.iHostBtnKey, (byte) 2);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleSendTouchPosEvent(Intent intent) {
        this.mX = intent.getIntExtra("xx", 0);
        this.mY = intent.getIntExtra("yy", 0);
        this.mScreenWidth = intent.getIntExtra("Width", 0);
        this.mScreenHeight = intent.getIntExtra("Height", 0);
        this.downUpState = intent.getIntExtra("State", 0);
        if (this.mAirSupplierID == 18 && this.mLogoType == 221) {
            int i = (int) (((((double) this.mX) * 1.0d) / ((double) this.mScreenWidth)) * 255.0d);
            this.mXpos = i;
            int i2 = (int) (((((double) this.mY) * 1.0d) / ((double) this.mScreenHeight)) * 255.0d);
            this.mYpos = i2;
            sendTouchPosTDFord(i, i2, this.downUpState);
            return;
        }
        int i3 = (int) (((((double) this.mX) * 1.0d) / ((double) this.mScreenWidth)) * 800.0d);
        this.mXpos = i3;
        int i4 = (int) (((((double) this.mY) * 1.0d) / ((double) this.mScreenHeight)) * 480.0d);
        this.mYpos = i4;
        sendBuickTouchPos(i3, i4, this.downUpState);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                BuickCanService.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                BuickCanService.this.mHandler.sendEmptyMessage(4102);
            } else if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(BuickCanService.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                int intExtra = intent.getIntExtra("MODE", 0);
                Log.i(BuickCanService.TAG, "iMode = " + intExtra);
                Message messageObtainMessage = BuickCanService.this.mHandler.obtainMessage();
                messageObtainMessage.what = BuickCanService.WHAT_CAN_CAR_CONSOLE_EVT;
                messageObtainMessage.arg1 = intExtra;
                BuickCanService.this.mHandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.BuickCanService.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BuickCanService.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.BuickCanService.1.1
                        int oilPressure = SupportMenu.USER_MASK;
                        int oilTempVal = 255;
                        int transVal = 255;
                        int coolantVal = 255;
                        private boolean keyHasProcess = false;

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                BuickCanService.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            BuickCanService.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(BuickCanService.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] byData) {
                            byte b = byData[1];
                            if (b == 1) {
                                onKeyInforEvt(byData);
                                return;
                            }
                            if (b == 3) {
                                onAirInforEvt(byData);
                                return;
                            }
                            if (b == 11) {
                                onCarSpeedEvt(byData);
                                return;
                            }
                            if (b == 38) {
                                onWheelDegreeEvt(byData);
                                return;
                            }
                            if (b == 54) {
                                OnHandleCanDashboardInfoCmd(byData);
                                return;
                            }
                            if (b == 94) {
                                OnHandleCanOriginalCarInfoCmd(byData);
                                return;
                            }
                            if (b == 96) {
                                onCarTypeEvt(byData);
                                return;
                            }
                            if (b == 98) {
                                onRearKeyEvt(byData);
                                return;
                            }
                            if (b == 40) {
                                onAirRearInforEvt(byData);
                                return;
                            }
                            if (b == 41) {
                                onAir2InforEvt(byData);
                                return;
                            }
                            if (b == 48) {
                                onCanVersion(byData);
                                return;
                            }
                            if (b != 49) {
                                switch (b) {
                                    case 19:
                                        OnAirSeatColdEvt(byData);
                                        break;
                                    case 20:
                                        onEngineSpeedEvt(byData);
                                        break;
                                    case 21:
                                        onTurnLightEvt(byData);
                                        break;
                                    default:
                                        switch (b) {
                                            case 34:
                                                onRearRadarInforEvt(byData);
                                                break;
                                            case 35:
                                                onFrontRadarInforEvt(byData);
                                                break;
                                            case 36:
                                                onBaseInforEvt(byData);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            onCanCarVehicleInfoEvt(byData);
                        }

                        public void OnHandleCanDashboardInfoCmd(byte[] bydata) {
                            Log.i(BuickCanService.TAG, "OnHandleCanDashboardInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            this.oilPressure = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            this.oilTempVal = bydata[5] & 255;
                            this.transVal = bydata[6] & 255;
                            this.coolantVal = bydata[7] & 255;
                            sendDashboardInfo();
                        }

                        public void sendDashboardInfo() {
                            String str;
                            String str2;
                            String str3;
                            String str4 = "--";
                            if (this.oilPressure == 65535) {
                                str = "--";
                            } else if (BuickCanService.this.bTempUinitC) {
                                str = this.oilPressure + "kPa";
                            } else {
                                str = (this.oilPressure / 10.0f) + "PSI";
                            }
                            BuickCanService.this.mDashboardInfo.setOilPressure(str);
                            DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
                            if (this.oilTempVal == 255) {
                                str2 = "--";
                            } else if (BuickCanService.this.bTempUinitC) {
                                str2 = decimalFormat.format(this.oilTempVal - 40) + "°C";
                            } else {
                                str2 = decimalFormat.format((int) (((this.oilTempVal - 40) * 1.8f) + 32.0f)) + "°F";
                            }
                            BuickCanService.this.mDashboardInfo.setOilTemp(str2);
                            if (this.transVal == 255) {
                                str3 = "--";
                            } else if (BuickCanService.this.bTempUinitC) {
                                str3 = decimalFormat.format(this.transVal - 40) + "°C";
                            } else {
                                str3 = decimalFormat.format((int) (((this.transVal - 40) * 1.8f) + 32.0f)) + "°F";
                            }
                            BuickCanService.this.mDashboardInfo.setTransTemp(str3);
                            if (this.coolantVal != 255) {
                                if (BuickCanService.this.bTempUinitC) {
                                    str4 = decimalFormat.format(this.coolantVal - 40) + "°C";
                                } else {
                                    str4 = decimalFormat.format((int) (((this.coolantVal - 40) * 1.8f) + 32.0f)) + "°F";
                                }
                            }
                            BuickCanService.this.mDashboardInfo.setWaterTemp(str4);
                            BuickCanService.this.sendDashboard(BuickCanService.this.mDashboardInfo);
                        }

                        public void OnHandleCanOriginalCarInfoCmd(byte[] bydata) {
                            Log.i(BuickCanService.TAG, "OnHandleCanOriginalCarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[3] & 255;
                            if (i == 1) {
                                int i2 = ((bydata[4] >> 7) & 1) != 1 ? bydata[5] & 255 : 0;
                                Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                                intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i2);
                                BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            if (i != 2) {
                                return;
                            }
                            try {
                                if ((BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) ? false : BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    return;
                                }
                                if ((bydata[4] & 255) == 1) {
                                    if (!BuickCanService.this.autoSwitch) {
                                        BuickCanService.this.lastMode = BaseCanNew.mApp.getEvtService().getValidMode();
                                        BuickCanService.this.autoSwitch = true;
                                        BuickCanService.this.getCurrTopPackageName();
                                        Log.i(BuickCanService.TAG, "mTopPackageName = " + BuickCanService.this.mTopPackageName);
                                        Log.i(BuickCanService.TAG, "mTopClassName = " + BuickCanService.this.mTopClassName);
                                    }
                                    BuickCanService.this.bAndroidSwitch = true;
                                    EventUtils.startActivityIfNotRuning(BaseCanNew.mApp, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                    return;
                                }
                                if ((bydata[4] & 255) == 2) {
                                    Log.i(BuickCanService.TAG, "OnHandleCanVideoSwitchCmd: lastMode     " + BuickCanService.this.lastMode);
                                    if (BuickCanService.this.autoSwitch) {
                                        if (BuickCanService.this.mTopPackageName != null && BuickCanService.this.mTopClassName != null && BuickCanService.this.mTopPackageName.length() > 0 && BuickCanService.this.mTopClassName.length() > 0) {
                                            EventUtils.startActivityIfNotRuning(BuickCanService.this.mContext, BuickCanService.this.mTopPackageName, BuickCanService.this.mTopClassName);
                                        }
                                    } else {
                                        BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                    }
                                    BuickCanService.this.autoSwitch = false;
                                    BuickCanService.this.bAndroidSwitch = false;
                                    return;
                                }
                                if ((bydata[4] & 255) == 0) {
                                    if (BuickCanService.this.autoSwitch && BuickCanService.this.mTopPackageName != null && BuickCanService.this.mTopClassName != null && BuickCanService.this.mTopPackageName.length() > 0 && BuickCanService.this.mTopClassName.length() > 0) {
                                        EventUtils.startActivityIfNotRuning(BuickCanService.this.mContext, BuickCanService.this.mTopPackageName, BuickCanService.this.mTopClassName);
                                    }
                                    BuickCanService.this.mTopPackageName = "";
                                    BuickCanService.this.mTopClassName = "";
                                    BuickCanService.this.autoSwitch = false;
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        private void onCanCarVehicleInfoEvt(byte[] byData) {
                            String str;
                            if (BuickCanService.this.iOutsideTmpBK != (byData[5] & 255)) {
                                BuickCanService.this.iOutsideTmpBK = byData[5] & 255;
                                if ((byData[5] & 128) > 0) {
                                    str = "-" + (byData[5] & 127) + "°C";
                                } else {
                                    str = (byData[5] & 127) + "°C";
                                }
                                String strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), str, BuickCanService.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        private void onRearKeyEvt(byte[] byData) {
                            if (byData.length >= 5) {
                                Log.i("onRearKeyEvt", "key: " + EventUtils.bytesToHexString(byData));
                                if (byData[4] == 1) {
                                    BuickCanService.this.mWheelKeyCount = 0;
                                    this.keyHasProcess = false;
                                }
                                if (byData[4] == 2) {
                                    BuickCanService.access$1308(BuickCanService.this);
                                }
                                if (byData[4] == 0 || BuickCanService.this.mWheelKeyCount >= 3) {
                                    if (this.keyHasProcess) {
                                        BuickCanService.this.mWheelKeyCount = 0;
                                        return;
                                    }
                                    this.keyHasProcess = true;
                                    if (BuickCanService.this.mWheelKeyCount >= 3) {
                                        byte b = byData[3];
                                        if (b == 4) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 8);
                                        } else if (b == 5) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 7);
                                        }
                                    } else {
                                        byte b2 = byData[3];
                                        if (b2 == 1) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                                        } else if (b2 == 2) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 1);
                                        } else if (b2 == 3) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                        } else if (b2 == 4) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                                        } else if (b2 == 5) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BuickCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                                        }
                                    }
                                    BuickCanService.this.mWheelKeyCount = 0;
                                }
                            }
                        }

                        private void onCarTypeEvt(byte[] byData) {
                            Log.i(BuickCanService.TAG, "onCarTypeEvt:" + EventUtils.bytesToHexString(byData));
                        }

                        private void onKeyInforEvt(byte[] byData) {
                            if (byData.length >= 5) {
                                Log.i(BuickCanService.TAG, "onKeyInforEvt key: " + EventUtils.bytesToHexString(byData));
                                if (byData[4] == 1) {
                                    BuickCanService.this.mWheelKeyCount = 0;
                                    this.keyHasProcess = false;
                                }
                                if (byData[4] == 2) {
                                    BuickCanService.access$1308(BuickCanService.this);
                                }
                                if (BuickCanService.this.mUseCanBusMode && (byData[4] == 1 || byData[4] == 2)) {
                                    byte b = byData[3];
                                    if (b == 1) {
                                        if (BaseCanNew.mApp != null) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                                        }
                                    } else if (b == 2 && BaseCanNew.mApp != null) {
                                        BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                                    }
                                }
                                if (byData[4] == 0 || BuickCanService.this.mWheelKeyCount >= 3) {
                                    if (this.keyHasProcess) {
                                        BuickCanService.this.mWheelKeyCount = 0;
                                        return;
                                    }
                                    this.keyHasProcess = true;
                                    if (BuickCanService.this.mWheelKeyCount >= 3) {
                                        byte b2 = byData[3];
                                        if (b2 != 3) {
                                            if (b2 == 4 && BaseCanNew.mApp != null) {
                                                BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 8);
                                            }
                                        } else if (BaseCanNew.mApp != null) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 7);
                                        }
                                    } else {
                                        byte b3 = byData[3];
                                        if (b3 == -128) {
                                            EventUtils.startActivityIfNotRuning(BuickCanService.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                                        } else if (b3 != 3) {
                                            if (b3 != 4) {
                                                if (b3 != 5) {
                                                    if (b3 == 6) {
                                                        if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                            try {
                                                                if (BaseCanNew.mApp.getEvtService().GetBTStatus() >= 4) {
                                                                    BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                                                } else if (BaseCanNew.mApp.getEvtService().GetBTStatus() <= 3) {
                                                                    if (BuickCanService.this.mUseCanBusMode) {
                                                                        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
                                                                        intent.putExtra(EventUtils.ACTION_MODE_DATA, EventUtils.eSrcMode.SRC_BT_ONLY.getIntValue());
                                                                        BuickCanService.this.mContext.sendBroadcast(intent);
                                                                    } else {
                                                                        BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 116);
                                                                    }
                                                                }
                                                            } catch (RemoteException e) {
                                                                e.printStackTrace();
                                                            }
                                                        }
                                                    } else if (b3 == 7 && BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                                        try {
                                                            if (BaseCanNew.mApp.getEvtService().GetBTStatus() >= 4) {
                                                                BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                                            } else if (BuickCanService.this.mCarType != 176 && BuickCanService.this.mCarType != 177) {
                                                                BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                                                            }
                                                        } catch (RemoteException e2) {
                                                            e2.printStackTrace();
                                                        }
                                                    }
                                                } else if (BuickCanService.this.mUseCanBusMode && BaseCanNew.mApp != null) {
                                                    BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                                                }
                                            } else if (BaseCanNew.mApp != null) {
                                                BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                                            }
                                        } else if (BaseCanNew.mApp != null) {
                                            BuickCanService.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                                        }
                                    }
                                    BuickCanService.this.mWheelKeyCount = 0;
                                }
                            }
                        }

                        private void onAirInforEvt(byte[] byData) {
                            String str;
                            if (byData.length >= 9) {
                                ArrayCopyUtil.arraycopy(byData, 3, BuickCanService.this.mAirData, 0, 7);
                                if (BaseCanNew.mApp.getLogoType() == 140 || BaseCanNew.mApp.getLogoType() == 134 || BaseCanNew.mApp.getLogoType() == 135) {
                                    boolean z = false;
                                    for (int i = 0; i < 8; i++) {
                                        if (i != 8) {
                                            if (byData[i] != BuickCanService.this.mAirDataOld[i]) {
                                                z = true;
                                            }
                                            BuickCanService.this.mAirDataOld[i] = byData[i];
                                        }
                                    }
                                    if (BaseCanNew.bFirstRecAir) {
                                        BaseCanNew.bFirstRecAir = false;
                                        z = false;
                                    }
                                    Log.i(BuickCanService.TAG, "brefreshUI = " + z);
                                    if (z) {
                                        BuickCanService.this.mBaseHandler.sendEmptyMessage(4099);
                                    }
                                }
                                int i2 = (byData[9] & 4) >> 2;
                                if ((i2 == 0) != BuickCanService.this.bTempUinitC) {
                                    BuickCanService.this.bTempUinitC = i2 == 0;
                                    sendDashboardInfo();
                                }
                                if (BuickCanService.this.iOutsideTmpBK != (byData[8] & 255)) {
                                    BuickCanService.this.iOutsideTmpBK = byData[8] & 255;
                                    if (i2 == 1) {
                                        str = ((byData[8] & 255) - 40) + "°F";
                                    } else {
                                        str = ((byData[8] & 255) - 40) + "°C";
                                    }
                                    if ((byData[8] & 255) == 128 || (byData[8] & 255) == 255) {
                                        str = "--";
                                    }
                                    Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                    intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, str);
                                    BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                BuickCanService.this.mHandler.sendMessage(BuickCanService.this.mHandler.obtainMessage(4096, BuickCanService.this.mAirData));
                            }
                        }

                        private void onAirRearInforEvt(byte[] byData) {
                            Log.i(BuickCanService.TAG, "onAirRearInforEvt: " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 7) {
                                boolean z = false;
                                ArrayCopyUtil.arraycopy(byData, 3, BuickCanService.this.mAirRearData, 0, 4);
                                if (!Arrays.equals(BuickCanService.this.mAirRearData, BuickCanService.this.mAirRearDataOld)) {
                                    ArrayCopyUtil.arraycopy(BuickCanService.this.mAirRearData, 0, BuickCanService.this.mAirRearDataOld, 0, 4);
                                    z = true;
                                }
                                if (z) {
                                    BuickCanService.this.mHandler.sendMessage(BuickCanService.this.mHandler.obtainMessage(4152, BuickCanService.this.mAirRearData));
                                }
                            }
                        }

                        public void onAir2InforEvt(byte[] byData) {
                            Log.i(BuickCanService.TAG, "onAir2InforEvt: " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 4) {
                                boolean z = false;
                                ArrayCopyUtil.arraycopy(byData, 3, BuickCanService.this.mAir2Data, 0, 4);
                                if (!Arrays.equals(BuickCanService.this.mAir2Data, BuickCanService.this.mAir2DataOld)) {
                                    ArrayCopyUtil.arraycopy(BuickCanService.this.mAir2Data, 0, BuickCanService.this.mAir2DataOld, 0, 4);
                                    z = true;
                                }
                                if (z) {
                                    BuickCanService.this.mHandler.sendMessage(BuickCanService.this.mHandler.obtainMessage(4153, BuickCanService.this.mAir2Data));
                                }
                            }
                        }

                        private void OnAirSeatColdEvt(byte[] byData) {
                            if (byData.length >= 3) {
                                BuickCanService.this.mAirData[7] = byData[3];
                                BuickCanService.this.mHandler.sendMessage(BuickCanService.this.mHandler.obtainMessage(4096, BuickCanService.this.mAirData));
                            }
                        }

                        private void onCarSpeedEvt(byte[] byData) {
                            if (byData.length >= 5) {
                                int i = ((byData[4] & 255) | ((byData[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 16;
                                if (i > 255) {
                                    i = 255;
                                }
                                BuickCanService.this.mSpeedData[0] = (byte) (i & 255);
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", BuickCanService.this.mSpeedData);
                                BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        private void onEngineSpeedEvt(byte[] byData) {
                            if (byData.length >= 5) {
                                BuickCanService.this.mSpeedData[1] = byData[3];
                                BuickCanService.this.mSpeedData[2] = byData[4];
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", BuickCanService.this.mSpeedData);
                                BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        private void onTurnLightEvt(byte[] byData) {
                            if (byData.length >= 4) {
                                byData[3] = (byte) (byData[3] & 3);
                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                    try {
                                        if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                            return;
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                                if (byData[3] == 2) {
                                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                } else {
                                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    BuickCanService.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                            }
                        }

                        private void onRearRadarInforEvt(byte[] byData) {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    if (!BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        return;
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                            byte[] bArr = {-1, 11, 31, 41, 51, 61, 81, 111};
                            if (byData.length >= 6) {
                                BuickCanService.this.mRadarData[0] = 0;
                                BuickCanService.this.mRadarData[5] = byData[3];
                                BuickCanService.this.mRadarData[6] = byData[4];
                                BuickCanService.this.mRadarData[7] = byData[5];
                                BuickCanService.this.mRadarData[8] = byData[6];
                                for (int i = 0; i < BuickCanService.this.mRadarData.length; i++) {
                                    if (BuickCanService.this.mRadarData[i] > 0) {
                                        BuickCanService.this.mRadarData[0] = 1;
                                        break;
                                    }
                                }
                                if (BuickCanService.this.mRadarData[5] > 7) {
                                    BuickCanService.this.mRadarData[5] = 7;
                                }
                                BuickCanService.this.mRadarData[5] = bArr[BuickCanService.this.mRadarData[5]];
                                if (BuickCanService.this.mRadarData[6] > 7) {
                                    BuickCanService.this.mRadarData[6] = 7;
                                }
                                BuickCanService.this.mRadarData[6] = bArr[BuickCanService.this.mRadarData[6]];
                                if (BuickCanService.this.mRadarData[7] > 7) {
                                    BuickCanService.this.mRadarData[7] = 7;
                                }
                                BuickCanService.this.mRadarData[7] = bArr[BuickCanService.this.mRadarData[7]];
                                if (BuickCanService.this.mRadarData[8] > 7) {
                                    BuickCanService.this.mRadarData[8] = 7;
                                }
                                BuickCanService.this.mRadarData[8] = bArr[BuickCanService.this.mRadarData[8]];
                                EventUtils.sendBroadcastRadar(BuickCanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, BuickCanService.this.mRadarData);
                            }
                        }

                        private void onFrontRadarInforEvt(byte[] byData) {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                try {
                                    if (!BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                        return;
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                            byte[] bArr = {-1, 11, 31, 41, 51, 61, 81, 111};
                            if (byData.length >= 6) {
                                BuickCanService.this.mRadarData[0] = 0;
                                BuickCanService.this.mRadarData[1] = byData[3];
                                BuickCanService.this.mRadarData[2] = byData[4];
                                BuickCanService.this.mRadarData[3] = byData[5];
                                BuickCanService.this.mRadarData[4] = byData[6];
                                for (int i = 0; i < BuickCanService.this.mRadarData.length; i++) {
                                    if (BuickCanService.this.mRadarData[i] > 0) {
                                        BuickCanService.this.mRadarData[0] = 1;
                                        break;
                                    }
                                }
                                if (BuickCanService.this.mRadarData[1] > 7) {
                                    BuickCanService.this.mRadarData[1] = 7;
                                }
                                BuickCanService.this.mRadarData[1] = bArr[BuickCanService.this.mRadarData[1]];
                                if (BuickCanService.this.mRadarData[2] > 7) {
                                    BuickCanService.this.mRadarData[2] = 7;
                                }
                                BuickCanService.this.mRadarData[2] = bArr[BuickCanService.this.mRadarData[2]];
                                if (BuickCanService.this.mRadarData[3] > 7) {
                                    BuickCanService.this.mRadarData[3] = 7;
                                }
                                BuickCanService.this.mRadarData[3] = bArr[BuickCanService.this.mRadarData[3]];
                                if (BuickCanService.this.mRadarData[4] > 7) {
                                    BuickCanService.this.mRadarData[4] = 7;
                                }
                                BuickCanService.this.mRadarData[4] = bArr[BuickCanService.this.mRadarData[4]];
                                EventUtils.sendBroadcastRadar(BuickCanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, BuickCanService.this.mRadarData);
                            }
                        }

                        private void onBaseInforEvt(byte[] byData) {
                            if (byData.length >= 4) {
                                byte b = (byData[3] & 128) > 0 ? (byte) 8 : (byte) 0;
                                if ((byData[3] & 64) > 0) {
                                    b = (byte) (b | 16);
                                }
                                if ((byData[3] & 32) > 0) {
                                    b = (byte) (b | 2);
                                }
                                if ((byData[3] & 16) > 0) {
                                    b = (byte) (b | 4);
                                }
                                if ((byData[3] & 8) > 0) {
                                    b = (byte) (b | 1);
                                }
                                Intent intent = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, b);
                                BuickCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        private void onCanVersion(byte[] byData) {
                            Log.i(BuickCanService.TAG, "onCanVersion = " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 19) {
                                String str = new String(byData, 3, byData.length - 4);
                                Log.i(BuickCanService.TAG, "can Ver: " + str);
                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null) {
                                    try {
                                        BaseCanNew.mApp.getEvtService().SetCanVer(str);
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                                BuickCanService.this.mGetVersionSuccess = true;
                            }
                        }

                        private void onWheelDegreeEvt(byte[] byData) {
                            if (byData.length >= 5) {
                                short s = (short) (((short) (((byData[4] & 255) << 8) | (byData[3] & 255))) / 195);
                                Log.i(BuickCanService.TAG, "onWheelDegreeEvt wheelDegree = " + (s & 255));
                                byte b = (byte) (s < 0 ? -s : s | 128);
                                Log.i(BuickCanService.TAG, "onWheelDegreeEvt wheelDegree = " + ((int) b));
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", b & 255);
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendAck() {
        byte[] bArr = {-1};
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[3];
                bArr2[0] = 13;
                bArr2[1] = 8;
                for (int i = 0; i < 1; i++) {
                    bArr2[i + 2] = bArr[i];
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x0269  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e8  */
    public void refreshCarAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String string2;
        if (bydata != null) {
            if (bydata.length >= 7) {
                if ((bydata[1] & 128) > 0) {
                    this.mCarAirState.bAirOn = true;
                    z = true;
                } else {
                    this.mCarAirState.bAirOn = true;
                    z = false;
                }
                if (((byte) (bydata[0] & 3)) == 1) {
                    this.mCarAirState.bOutCircleOn = true;
                } else {
                    this.mCarAirState.bOutCircleOn = false;
                }
                if ((bydata[0] & 4) > 0) {
                    this.mCarAirState.bWheelHeat = true;
                } else {
                    this.mCarAirState.bWheelHeat = false;
                }
                if (z && (bydata[0] & 8) > 0) {
                    this.mCarAirState.bFunDirectHead = true;
                } else {
                    this.mCarAirState.bFunDirectHead = false;
                }
                if (z && (bydata[0] & 16) > 0) {
                    this.mCarAirState.bMaxFrontOn = true;
                } else {
                    this.mCarAirState.bMaxFrontOn = false;
                }
                if (z) {
                    byte b = bydata[0];
                }
                boolean z2 = (bydata[0] & 64) <= 0;
                boolean z3 = (bydata[0] & 128) <= 0;
                if ((bydata[1] & 64) > 0) {
                    this.mCarAirState.bRearAirOn = true;
                } else {
                    this.mCarAirState.bRearAirOn = false;
                }
                if ((bydata[1] & 32) > 0) {
                    this.mCarAirState.bRearOn = true;
                } else {
                    this.mCarAirState.bRearOn = false;
                }
                if (z && (bydata[1] & 16) > 0) {
                    this.mCarAirState.bAcMax = true;
                } else {
                    this.mCarAirState.bAcMax = false;
                }
                if (z && (bydata[1] & 8) > 0) {
                    this.mCarAirState.bDualOn = true;
                } else {
                    this.mCarAirState.bDualOn = false;
                }
                if (z && (bydata[1] & 4) > 0) {
                    this.mCarAirState.bRearLock = true;
                } else {
                    this.mCarAirState.bRearLock = false;
                }
                if (z && (bydata[1] & 2) > 0) {
                    this.mCarAirState.bAcOn = true;
                } else {
                    this.mCarAirState.bAcOn = false;
                }
                if (z && (bydata[1] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                    this.mCarAirState.bFunStrengthAuto = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                    this.mCarAirState.bFunStrengthAuto = false;
                }
                if (!z) {
                    bydata[2] = 0;
                }
                if (this.mCarType == 7 || this.mCarType == 8) {
                    byte b2 = (byte) (bydata[2] & 15);
                    if (b2 == 15) {
                        this.mCarAirState.bFanAuto = true;
                    } else {
                        this.mCarAirState.bFanAuto = false;
                        this.mCarAirState.byFunStrength = b2 & 255;
                    }
                    if (b2 == 0) {
                        this.mCarAirState.bAirOn = true;
                    } else {
                        this.mCarAirState.bAirOn = false;
                    }
                } else {
                    this.mCarAirState.byFunStrength = ((byte) (bydata[2] & 7)) & 255;
                    this.mCarAirState.bFanAuto = false;
                    if ((bydata[2] & 8) > 0) {
                        this.mCarAirState.bFanAuto = true;
                    }
                }
                this.mCarAirState.bFanDirection = false;
                byte b3 = (byte) ((bydata[2] >> 4) & 15);
                switch (b3) {
                    case 0:
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = false;
                        break;
                    case 1:
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 2:
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = false;
                        break;
                    case 3:
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 4:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = false;
                        break;
                    case 5:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 6:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = false;
                        break;
                    case 7:
                        this.mCarAirState.bFunDirectHead = true;
                        this.mCarAirState.bFunDirectLevel = true;
                        this.mCarAirState.bFunDirectFoot = true;
                        break;
                    case 8:
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = false;
                        this.mCarAirState.bFanDirection = true;
                        break;
                }
                this.mCarAirState.bFunDirectHeadFoot = false;
                this.mCarAirState.bFunDirectLevelFoot = false;
                if (b3 == 3) {
                    this.mCarAirState.bFunDirectLevelFoot = true;
                } else if (b3 == 5) {
                    this.mCarAirState.bFunDirectHeadFoot = true;
                }
                if (!z) {
                    bydata[3] = 0;
                }
                int i = bydata[3] & 255;
                if (i != 0) {
                    switch (i) {
                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                            string = this.mContext.getString(R.string.lbl_auto);
                            break;
                        case EventUtils.CARTYPE_TITAN /* 254 */:
                            string = this.mContext.getString(R.string.lbl_lo);
                            break;
                        case 255:
                            string = this.mContext.getString(R.string.lbl_hi);
                            break;
                        default:
                            if (i >= 1 && i <= 240) {
                                int i2 = i * 5;
                                if (i <= 59) {
                                    string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                                } else {
                                    string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°F";
                                }
                            } else {
                                string = "";
                            }
                            break;
                    }
                } else {
                    string = "";
                }
                this.mCarAirState.m_byLeftTemp = string;
                if (!z) {
                    bydata[4] = 0;
                }
                int i3 = bydata[4] & 255;
                if (i3 != 0) {
                    switch (i3) {
                        case EventUtils.CARTYPE_LEXUS_LX5700 /* 253 */:
                            string2 = this.mContext.getString(R.string.lbl_auto);
                            break;
                        case EventUtils.CARTYPE_TITAN /* 254 */:
                            string2 = this.mContext.getString(R.string.lbl_lo);
                            break;
                        case 255:
                            string2 = this.mContext.getString(R.string.lbl_hi);
                            break;
                        default:
                            if (i3 >= 1 && i3 <= 240) {
                                int i4 = i3 * 5;
                                if (i3 <= 59) {
                                    string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                                } else {
                                    string2 = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°F";
                                }
                            } else {
                                string2 = "";
                            }
                            break;
                    }
                } else {
                    string2 = "";
                }
                this.mCarAirState.m_byRighTemp = string2;
                if (!this.mCarAirState.bAirOn) {
                    this.mCarAirState.m_byLeftTemp = "";
                    this.mCarAirState.m_byRighTemp = "";
                }
                int i5 = bydata[5] & 15;
                if (i5 >= 0 && i5 < 4) {
                    if (z2) {
                        this.mCarAirState.bLeftSeatHotLevel = i5;
                        this.mCarAirState.byLeftColdLevel = 0;
                    } else {
                        this.mCarAirState.bLeftSeatHotLevel = 0;
                        this.mCarAirState.byLeftColdLevel = i5;
                    }
                }
                int i6 = (bydata[5] >> 4) & 15;
                if (i6 >= 0 && i6 < 4) {
                    if (z3) {
                        this.mCarAirState.bRightSeatHotLevel = i6;
                        this.mCarAirState.byRightColdLevel = 0;
                    } else {
                        this.mCarAirState.bRightSeatHotLevel = 0;
                        this.mCarAirState.byRightColdLevel = i6;
                    }
                }
            }
            if (bydata.length >= 8) {
                this.mCarAirState.byRearFunStrength = 15 & bydata[7];
                String[] strArr = {"", "-4", "-3", "-2", "-1", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE, "+1", "+2", "+3", "+4"};
                int i7 = (bydata[7] & 240) >> 4;
                if (i7 < 0 || i7 >= 10) {
                    return;
                }
                this.mCarAirState.m_byRearLeftTemp = strArr[i7];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCarAir2Infor(byte[] bydata) {
        Log.i(TAG, "refreshCarAir2Infor: " + EventUtils.bytesToHexString(bydata));
        if (this.mCarAirView == null || bydata == null || bydata.length < 4) {
            return;
        }
        int i = (bydata[0] & 255) >> 4;
        int i2 = bydata[0] & 15;
        this.mCarAirState.iLeftSeatBackHot = i;
        this.mCarAirState.iRightSeatBackHot = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCarRearAirInfor(byte[] bydata) {
        if (this.mCarAirView == null || bydata == null || bydata.length < 4) {
            return;
        }
        if ((bydata[0] & 128) > 0) {
            if (this.mlytHighLanderRearAir != null && this.mlytHighLanderRearAir.getVisibility() == 8) {
                displayView(120, true);
                displayView(121, true);
            }
        } else {
            displayView(120, false);
            displayView(121, false);
        }
        if ((bydata[0] & 64) > 0) {
            this.mCarAirState.bRearAirOn = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
        }
        if ((bydata[0] & 32) > 0) {
            this.mCarAirState.bRearLock = true;
            this.mCarAirState.bRearRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
            this.mCarAirState.bRearRearLock = false;
        }
        if ((bydata[0] & 16) > 0) {
            this.mCarAirState.bRearAutoOn = true;
        } else {
            this.mCarAirState.bRearAutoOn = false;
        }
        this.mCarAirState.byRearFunStrength = bydata[0] & 15;
        this.mCarAirState.bRearMaxFanLevel = 6;
        if ((bydata[0] & 16) > 0) {
            this.mCarAirState.bRearMaxFanLevel = 16;
        }
        this.mCarAirState.bRearFanDirection = false;
        this.mCarAirState.bRearFunDirectHead = false;
        this.mCarAirState.bRearFunDirectLevel = false;
        this.mCarAirState.bRearFunDirectFoot = false;
        switch (bydata[1] & 15) {
            case 1:
                this.mCarAirState.bRearFanDirection = true;
                break;
            case 2:
                this.mCarAirState.bRearFunDirectHead = true;
                break;
            case 3:
                this.mCarAirState.bRearFunDirectFoot = true;
                break;
            case 4:
                this.mCarAirState.bRearFunDirectLevel = true;
                this.mCarAirState.bRearFunDirectFoot = true;
                break;
            case 5:
                this.mCarAirState.bRearFunDirectLevel = true;
                break;
            case 6:
                this.mCarAirState.bRearFunDirectHead = true;
                this.mCarAirState.bRearFunDirectLevel = true;
                break;
            case 7:
                this.mCarAirState.bRearFunDirectHead = true;
                break;
            case 8:
                this.mCarAirState.bRearFunDirectHead = true;
                this.mCarAirState.bRearFunDirectFoot = true;
                break;
            case 9:
                this.mCarAirState.bRearFunDirectHead = true;
                this.mCarAirState.bRearFunDirectLevel = true;
                this.mCarAirState.bRearFunDirectFoot = true;
                break;
        }
        int i = bydata[2] & 255;
        String string = "";
        if ((bydata[3] & 4) <= 0) {
            if (i != 0) {
                if (i != 255) {
                    switch (i) {
                        case 29:
                            string = "16°C";
                            break;
                        case 30:
                            string = this.mContext.getString(R.string.lbl_hi);
                            break;
                        case 31:
                            string = "16.5°C";
                            break;
                        case 32:
                            string = "15°C";
                            break;
                        case 33:
                            string = "15.5°C";
                            break;
                        case 34:
                            string = "31°C";
                            break;
                        case 35:
                            string = "31.5°C";
                            break;
                        case 36:
                            string = "32°C";
                            break;
                        default:
                            if (i >= 1 && i <= 28) {
                                int i2 = (i * 5) + EventUtils.CARTYPE_LKSS_ES240;
                                string = Integer.toString(i2 / 10) + "." + Integer.toString(i2 % 10) + "°C";
                            }
                            break;
                    }
                }
            } else {
                string = this.mContext.getString(R.string.lbl_lo);
            }
            string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        } else if (i == 0) {
            string = this.mContext.getString(R.string.lbl_lo);
        } else if (i == 30) {
            string = this.mContext.getString(R.string.lbl_hi);
        } else if (i != 255 && i >= 59 && i <= 90) {
            string = i + "°F";
        }
        this.mCarAirState.m_byRearLeftTemp = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCanData(int dataCmd) {
        if (mApp.getCanCarType() == 47 || mApp.getCanCarType() == 48) {
            return;
        }
        byte[] bArr = new byte[5];
        bArr[0] = 46;
        bArr[1] = -112;
        bArr[2] = 1;
        bArr[3] = (byte) (dataCmd & 255);
        bArr[4] = (byte) (((bArr[1] + bArr[2]) + bArr[3]) ^ 255);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[7];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 5; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCarTypeInfor(int carType) {
        setCarTypeInfor(carType, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCarTypeInfor(int carType, byte byHiLow) {
        Log.i(TAG, "setCarTypeInfor: " + carType);
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -30;
        bArr[2] = 2;
        bArr[3] = (byte) (carType & 255);
        bArr[4] = byHiLow;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 6; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    void sendAirKey(int key) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -115;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 6; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void sendCarKey(int key) {
        Log.i(TAG, "sendCarKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -113;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 6; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -32;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 6; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        if (Build.VERSION.SDK_INT >= 25) {
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            for (int i = 0; i < 6; i++) {
                bArr2[i + 2] = bArr[i];
            }
            try {
                if (mApp == null || mApp.getEvtService() == null) {
                    return;
                }
                mApp.getEvtService().sendCanbusData(bArr2);
                mApp.setOutputData(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    void sendVWAirKey(int key) {
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:154:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:196:0x0387  */
    /* JADX WARN: Code duplicated, block: B:226:0x042d  */
    public void refreshBuickAirInfor(byte[] bydata) {
        boolean z;
        String string;
        String string2;
        String string3;
        if (bydata != null && bydata.length >= 7) {
            if ((bydata[0] & 128) > 0) {
                this.mCarAirState.bAirOn = true;
            } else {
                this.mCarAirState.bAirOn = false;
            }
            if ((bydata[0] & 64) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if (this.mLogoType != 220 && this.mLogoType != 349 && this.mLogoType != 353 && this.mLogoType != 221 && this.mLogoType != 224 && this.mLogoType != 257 && this.mLogoType != 258 && this.mLogoType != 259) {
                int i = this.mLogoType;
            }
            if ((bydata[0] & 16) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if ((bydata[6] & 2) > 0) {
                this.mCarAirState.bSmallAutoOn = true;
            } else {
                this.mCarAirState.bSmallAutoOn = false;
            }
            if ((bydata[0] & 32) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
            if ((bydata[0] & 8) > 0) {
                this.mCarAirState.bAQSInCircle = true;
            } else {
                this.mCarAirState.bAQSInCircle = false;
            }
            byte b = (byte) (bydata[0] & 7);
            this.mCarAirState.byMaxFunStrengthStall = 7;
            if ((bydata[1] & 16) > 0) {
                b = (byte) (b | 8);
                this.mCarAirState.byMaxFunStrengthStall = 8;
            }
            if ((bydata[6] & 1) > 0) {
                this.mCarAirState.bFanAuto = true;
                this.mCarAirState.bFunStrengthAuto = true;
                this.mCarAirState.byFunStrength = b & 255;
            } else if (b == 0) {
                this.mCarAirState.bFanAuto = false;
                this.mCarAirState.bFunStrengthAuto = false;
                this.mCarAirState.byFunStrength = 0;
            } else {
                this.mCarAirState.bFanAuto = false;
                this.mCarAirState.bFunStrengthAuto = false;
                this.mCarAirState.byFunStrength = b & 255;
            }
            if ((bydata[1] & 32) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
            if ((bydata[1] & 64) > 0) {
                this.mCarAirState.bECOOn = true;
            } else {
                this.mCarAirState.bECOOn = false;
            }
            byte b2 = (byte) (bydata[1] & 15);
            if (b2 != 2) {
                this.mCarAirState.bMaxFrontOn = false;
            }
            if (this.mLogoType == 220 || this.mLogoType == 349 || this.mLogoType == 353 || this.mLogoType == 221 || this.mLogoType == 224 || this.mLogoType == 257 || this.mLogoType == 258 || this.mLogoType == 259 || this.mLogoType == 260) {
                this.mCarAirState.bSmallAutoOn = false;
            }
            switch (b2) {
                case 0:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z = false;
                    break;
                case 1:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    if (this.mLogoType == 220 || this.mLogoType == 349 || this.mLogoType == 353 || this.mLogoType == 221 || this.mLogoType == 224 || this.mLogoType == 257 || this.mLogoType == 258 || this.mLogoType == 259 || this.mLogoType == 260) {
                        this.mCarAirState.bSmallAutoOn = true;
                    }
                    z = true;
                    break;
                case 2:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    this.mCarAirState.bMaxFrontOn = true;
                    z = false;
                    break;
                case 3:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z = false;
                    break;
                case 4:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z = false;
                    break;
                case 5:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z = false;
                    break;
                case 6:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z = false;
                    break;
                case 7:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z = false;
                    break;
                case 8:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z = false;
                    break;
                case 9:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (this.mCarType == 1470 || this.mCarType == 1460) {
                if (z && (bydata[6] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
            }
            int i2 = (bydata[6] & 4) >> 2;
            if (this.mCustomerType == 4) {
                this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
                this.bCarSpeedUnitkmh = this.mProvider.getRecordBoolean("Sys_Car_Speed_Unit", true);
                if (i2 == 0) {
                    if (!this.mbTmpUnitC) {
                        this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                    }
                    if (!this.bCarSpeedUnitkmh) {
                        this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                    }
                } else {
                    if (this.mbTmpUnitC) {
                        this.mProvider.updateRecord("Sys_Tmp_Unit_set", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                    }
                    if (this.bCarSpeedUnitkmh) {
                        this.mProvider.updateRecord("Sys_Car_Speed_Unit", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                    }
                }
            }
            int i3 = bydata[2] & 255;
            String string4 = "31°C";
            if (this.mCarType == 18) {
                if (this.mCustomerType == 4) {
                    if (i3 == 0) {
                        string = this.mContext.getString(R.string.lbl_lo);
                    } else if (i3 != 255) {
                        switch (i3) {
                            case 29:
                                string = "16°C";
                                break;
                            case 30:
                                string = this.mContext.getString(R.string.lbl_hi);
                                break;
                            case 31:
                                string = "16.5°C";
                                break;
                            case 32:
                                string = "15°C";
                                break;
                            case 33:
                                string = "15.5°C";
                                break;
                            case 34:
                                string = "31°C";
                                break;
                            default:
                                if (i3 >= 1 && i3 <= 28) {
                                    int i4 = (i3 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                                    string = Integer.toString(i4 / 10) + "." + Integer.toString(i4 % 10) + "°C";
                                } else {
                                    string = "";
                                }
                                break;
                        }
                    } else {
                        string = "";
                    }
                } else if (i3 == 0) {
                    string = this.mContext.getString(R.string.lbl_lo);
                } else if (i3 != 30) {
                    switch (i3) {
                        case 4:
                            string = "17°C";
                            break;
                        case 5:
                            string = "18°C";
                            break;
                        case 6:
                            string = "19°C";
                            break;
                        case 7:
                            string = "20°C";
                            break;
                        case 8:
                            string = "21°C";
                            break;
                        case 9:
                            string = "22°C";
                            break;
                        case 10:
                            string = "23°C";
                            break;
                        case 11:
                            string = "24°C";
                            break;
                        case 12:
                            string = "25°C";
                            break;
                        case 13:
                            string = "26°C";
                            break;
                        case 14:
                            string = "27°C";
                            break;
                        case 15:
                            string = "28°C";
                            break;
                        case 16:
                            string = "29°C";
                            break;
                        case 17:
                            string = "30°C";
                            break;
                        case 18:
                            string = "31°C";
                            break;
                        default:
                            string = "";
                            break;
                    }
                } else {
                    string = this.mContext.getString(R.string.lbl_hi);
                }
            } else if (i2 == 0) {
                if (i3 == 0) {
                    string2 = this.mContext.getString(R.string.lbl_lo);
                } else if (i3 != 255) {
                    switch (i3) {
                        case 29:
                            string2 = "16°C";
                            break;
                        case 30:
                            string2 = this.mContext.getString(R.string.lbl_hi);
                            break;
                        case 31:
                            string2 = "16.5°C";
                            break;
                        case 32:
                            string2 = "15°C";
                            break;
                        case 33:
                            string2 = "15.5°C";
                            break;
                        case 34:
                            string2 = "31°C";
                            break;
                        default:
                            if (i3 >= 1 && i3 <= 28) {
                                int i5 = (i3 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                                string2 = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                            } else {
                                string2 = "";
                            }
                            break;
                    }
                } else {
                    string2 = "";
                }
                string = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            } else if (i3 == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i3 == 30) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else {
                string = i3 != 255 ? i3 + "°F" : "";
            }
            this.mCarAirState.m_byLeftTemp = string;
            if (this.mCarType == 18 && this.mCustomerType != 4) {
                this.mCarAirState.m_byRighTemp = string;
            }
            int i6 = bydata[3] & 255;
            if (i2 == 0) {
                if (i6 == 0) {
                    string4 = this.mContext.getString(R.string.lbl_lo);
                } else if (i6 != 255) {
                    switch (i6) {
                        case 29:
                            string4 = "16°C";
                            break;
                        case 30:
                            string4 = this.mContext.getString(R.string.lbl_hi);
                            break;
                        case 31:
                            string4 = "16.5°C";
                            break;
                        case 32:
                            string4 = "15°C";
                            break;
                        case 33:
                            string4 = "15.5°C";
                            break;
                        case 34:
                            break;
                        default:
                            if (i6 >= 1 && i6 <= 28) {
                                int i7 = (i6 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                                string4 = Integer.toString(i7 / 10) + "." + Integer.toString(i7 % 10) + "°C";
                            } else {
                                string4 = "";
                            }
                            break;
                    }
                } else {
                    string4 = "";
                }
                string3 = EventUtils.LoadTempText(mApp.getApplicationContext(), string4, this.mbTmpUnitC);
            } else if (i6 == 0) {
                string3 = this.mContext.getString(R.string.lbl_lo);
            } else if (i6 == 30) {
                string3 = this.mContext.getString(R.string.lbl_hi);
            } else {
                string3 = i6 != 255 ? i6 + "°F" : "";
            }
            if (this.mCarType != 18 || this.mCustomerType == 4) {
                this.mCarAirState.m_byRighTemp = string3;
            }
            int i8 = (bydata[4] & 255) >> 4;
            int i9 = bydata[4] & 15;
            this.mCarAirState.bLeftSeatHotLevel = i8;
            this.mCarAirState.bRightSeatHotLevel = i9;
            int i10 = (bydata[7] & 255) >> 4;
            int i11 = bydata[7] & 15;
            this.mCarAirState.byLeftColdLevel = i10;
            this.mCarAirState.byRightColdLevel = i11;
        }
        if (this.mCarAirState.bAirOn) {
            return;
        }
        this.mCarAirState.bAcMax = false;
        this.mCarAirState.bDualOn = false;
        this.mCarAirState.bAcOn = false;
        this.mCarAirState.bECOOn = false;
        this.mCarAirState.m_byRighTemp = "";
        this.mCarAirState.m_byLeftTemp = "";
    }

    public void OnStartActivity(int iMode) {
        if (this.mCustomerType == 4 && (this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18)) {
            EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
            return;
        }
        if (this.mAirSupplierID == 18 && this.mLogoType == 221) {
            if (this.mCarYear == 1) {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", "com.szchoiceway.canbus.GMOld.GM_CarInfor_MainActivity");
            } else if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                SendCmdLstToCanbus(new byte[]{-18, 3, 2, 2, 1});
                startActivityIfNotRuning(iMode, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
            } else {
                EventUtils.startActivityIfNotRuning(this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
            }
        }
    }

    void sendBuickTouchPos(int x, int y, int downUpState) {
        Log.i(TAG, "sendBuickTouchPos(" + x + "," + y + ")");
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = -29;
        bArr[2] = 5;
        bArr[3] = (byte) (downUpState >= 1 ? 1 : 0);
        bArr[5] = (byte) ((x >> 8) & 255);
        bArr[4] = (byte) (x & 255);
        bArr[7] = (byte) ((y >> 8) & 255);
        bArr[6] = (byte) (y & 255);
        bArr[8] = (byte) (((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) ^ 255);
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[11];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 9);
                    mApp.getEvtService().sendCanbusData(bArr2);
                    mApp.setOutputData(bArr);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendTouchPosTDFord(int x, int y, int touchState) {
        SendCmdLstToCanbus(new byte[]{-18, 6, 1, (byte) (x & 255), (byte) (y & 255), 0, 0, (byte) (touchState << 4)});
    }

    public void getCurrTopPackageName() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(10);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return;
        }
        ComponentName componentName = runningTasks.get(0).topActivity;
        this.mTopPackageName = componentName.getPackageName();
        this.mTopClassName = componentName.getClassName();
    }

    public void startActivityIfNotRuning(int mMode, String packageName, String className) {
        if (packageName == null || className == null) {
            return;
        }
        ComponentName componentName = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1).get(0).topActivity;
        if (componentName.getClassName().equals(className) && componentName.getPackageName().equals(packageName)) {
            return;
        }
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(packageName, className));
        Bundle bundle = new Bundle();
        bundle.putInt("mSrcMode", mMode);
        intent.putExtras(bundle);
        intent.setFlags(270532608);
        if (Build.VERSION.SDK_INT >= 25) {
            try {
                this.mContext.startActivityAsUser(intent, UserHandle.CURRENT);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.mContext.startActivity(intent);
    }
}
