package com.szchoiceway.canbus.GMOld;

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
import android.os.UserHandle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.MainActivity;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.model.AirUIRefreshModel;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class GMCanService extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 3;
    public static final byte CAN_BACKCAR_SWITCH_INFO_CMD = 7;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_SET_CMD = 68;
    public static final byte CAN_CAR_CD_INFO = 106;
    private static final byte CAN_CAR_ONSTAR_WIFI_XP_INFO = 31;
    public static final byte CAN_CAR_PANNEL_KEY_CMD = 2;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 11;
    public static final byte CAN_CAR_VOLUME_INFO = 105;
    public static final byte CAN_CTS_CAR_SET = 99;
    public static final byte CAN_CTS_GONGFANG_INFO = 103;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEPAQI_ENGINE_SPEED_INFO_CMD = 20;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_LAN_SETTING_CMD = 12;
    public static final byte CAN_LEFT_RIGHT_SEATCOLD_CMD = 19;
    public static final byte CAN_NAVI_CUR_SECTION_INFO_CMD = 14;
    public static final byte CAN_NAVI_TRAVAL_INDIRECTION_INFO_CMD = 15;
    public static final byte CAN_ONESTAR_STATUS_INFO_CMD = 9;
    public static final byte CAN_ONESTAR_TELPHONE_INFO_CMD = 8;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_REAR_AIR_INFO_CMD = 69;
    public static final byte CAN_TPMS_INFO_CMD = 101;
    public static final byte CAN_TPMS_INFO_CMD_XP = 51;
    public static final byte CAN_TURN_RIGHT_INFO = 21;
    public static final byte CAN_VEHICLE_AIR_CONTROL_INFO_CMD = 5;
    public static final byte CAN_VEHICLE_CMD = 67;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 6;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD2 = 10;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD3 = 104;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD4 = 97;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 50;
    public static final byte CAN_VEHICLE_INFO_CMD = 49;
    public static final byte CAN_VEHICLE_SET_ACK_CMD = -48;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WARN_VOL_STATUS_CMD = 13;
    public static final byte CAN_WHEEL_TRACK_CMD = 38;
    private static final int DT_ENGINE_SPEED = 20;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "GMCanService";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AIR_REAR_DATA = 4152;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4160;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CD_CHANGE_MODE_STATE = 8738;
    private static final int WHAT_SHOW_CD_STATE = 4104;
    private static final int WHAT_SHOW_WND = 4099;
    private static final int WHAT_WHEEL_TRACK_DATA = 4153;
    private boolean bRightSighOn;
    public int iAirMode;
    public int iHostBtnKey;
    private int iOusideTempbk;
    public int iRearAirMode;
    byte[] mAirRearData;
    byte[] mAirRearDataOld;
    private BuickDJClickEvent mBuickDjEvt;
    private BuickClickEvent mBuickEvt;
    private BuickXPClickEvent mBuickXpEvt;
    private Handler mHandler;
    private int mICadillacCarType;
    private int mJunyueYear;
    protected SysInforModule mModel;
    private int mOldMode;
    private int mSendNum;
    private boolean mShowRearAir;
    private int mSilveradoType;
    private boolean mSiriState;
    protected boolean mbExitRecThread;
    private int miValidMode;
    private RelativeLayout mlytTahoeRearAir;
    private static Object mObject = new Object();
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static stOutSideInfo m_stOutSideInfo = new stOutSideInfo();
    public static stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    public static stCarSpeedSignal m_stCarSpeedSignal = new stCarSpeedSignal();
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    public static stNaviCurSectionInfo m_stNaviCurSectionInfo = new stNaviCurSectionInfo();
    public static stNaviTravalIndirectionInfo m_stNaviTravalIndirectionInfo = new stNaviTravalIndirectionInfo();
    public static stOneStarTelPhoneInfo m_stOneStarTelPhoneInfo = new stOneStarTelPhoneInfo();
    public static stBackRadarInfo m_GmstBackRadarInfo = new stBackRadarInfo();
    public static byte mbyTurnRightData = 0;
    public static byte mbyTurnRightDataOld = 0;
    private static final String[] gmStrAirTempList = {"17.0℃", "18.0℃", "19.0℃", "20.0℃", "21.0℃", "22.0℃", "23.0℃", "24.0℃", "25.0℃", "26.0℃", "27.0℃", "28.0℃", "29.0℃", "30.0℃", "31.0℃"};
    private static byte[] mAirDataold = new byte[9];
    private static byte[] mAirDataoldTen = new byte[10];

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$4908(GMCanService gMCanService) {
        int i = gMCanService.mSendNum;
        gMCanService.mSendNum = i + 1;
        return i;
    }

    public GMCanService(Context context) {
        int i;
        super(context);
        this.mBuickEvt = new BuickClickEvent();
        this.mBuickXpEvt = new BuickXPClickEvent();
        this.mBuickDjEvt = new BuickDJClickEvent();
        this.mICadillacCarType = 0;
        this.bRightSighOn = false;
        this.mJunyueYear = 0;
        this.mSendNum = 0;
        this.miValidMode = 0;
        this.mOldMode = -1;
        this.iAirMode = 0;
        this.iRearAirMode = 0;
        this.mAirRearData = new byte[4];
        this.mAirRearDataOld = new byte[4];
        this.mlytTahoeRearAir = null;
        this.mSilveradoType = 0;
        this.mSiriState = false;
        this.mModel = new SysInforModule();
        this.mbExitRecThread = false;
        this.iOusideTempbk = 0;
        this.mShowRearAir = false;
        this.iHostBtnKey = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.GMCanService.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i2 = msg.what;
                if (i2 == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        GMCanService.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        GMCanService.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i2 == 4096) {
                    if (GMCanService.this.mAirSupplierID == 20 && (GMCanService.this.mLogoType == 194 || GMCanService.this.mLogoType == 195)) {
                        GMCanService.this.OnRefreshCanAirDaojunInfo();
                        return;
                    }
                    if (GMCanService.this.mCarType == 15 || GMCanService.this.mCarType == 16 || GMCanService.this.mCarType == 17 || GMCanService.this.mCarType == 18 || GMCanService.this.mCarType == 1470 || GMCanService.this.mCarType == 1460 || GMCanService.this.mCarType == 318 || GMCanService.this.mCarType == 176 || GMCanService.this.mCarType == 177) {
                        byte[] bArr = (byte[]) msg.obj;
                        GMCanService.this.printOutAirData(bArr);
                        GMCanService.this.refreshBuickAirInfor(bArr);
                        GMCanService.this.OnRefreshCanAirInfo();
                        return;
                    }
                    GMCanService.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i2 == 4099) {
                    GMCanService.this.showCarAirWnd();
                    return;
                }
                if (i2 == 4101) {
                    View view = GMCanService.this.mCarAirView;
                    return;
                }
                if (i2 == GMCanService.WHAT_SHOW_CD_STATE) {
                    if (GMCanService.m_GmstBackRadarInfo.iMode == 2) {
                        EventUtils.startActivityIfNotRuning(GMCanService.this.mContext, "com.szchoiceway.canbus", EventUtils.CRUZE_OLD_CONSOLE_SET_CLASS_NAME);
                        return;
                    }
                    return;
                }
                if (i2 == 4160) {
                    if (GMCanService.this.mAirSupplierID == 14) {
                        GMCanService.this.sendSysRTCTimerToCan();
                    }
                    GMCanService.this.mHandler.removeMessages(4160);
                    return;
                }
                if (i2 == GMCanService.WHAT_SEND_CD_CHANGE_MODE_STATE) {
                    try {
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                            GMCanService.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                            Log.i(GMCanService.TAG, "****iValidMode**** == " + GMCanService.this.miValidMode);
                            if (GMCanService.this.miValidMode == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                GMCanService.this.mOldMode = 2;
                                GMCanService.this.SendCmdLstToCanbus(new byte[]{-25, 1, 2});
                            } else {
                                GMCanService.this.mOldMode = 3;
                                GMCanService.this.SendCmdLstToCanbus(new byte[]{-25, 1, 3});
                            }
                        }
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (i2 == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    GMCanService.this.mHandler.removeMessages(4146);
                    GMCanService.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                    if (GMCanService.this.mAirSupplierID != 12) {
                        GMCanService.this.sendQToCan((byte) 104, (byte) 0);
                        return;
                    }
                    return;
                }
                if (i2 != GMCanService.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    if (i2 == 4152) {
                        GMCanService.this.refreshCarRearAirInfor((byte[]) msg.obj);
                        return;
                    }
                    if (i2 != 4153) {
                        return;
                    }
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        GMCanService.this.mHandler.removeMessages(4153);
                        GMCanService.this.mHandler.sendEmptyMessageDelayed(4153, 2000L);
                        return;
                    }
                    try {
                        if (!BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                            GMCanService.this.mHandler.removeMessages(4153);
                            GMCanService.this.mHandler.sendEmptyMessageDelayed(4153, 2000L);
                        } else {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 38});
                            GMCanService.this.mHandler.removeMessages(4153);
                            GMCanService.this.mHandler.sendEmptyMessageDelayed(4153, 200L);
                        }
                        return;
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                if (GMCanService.this.mSendNum < 10) {
                    GMCanService.this.sendQToCan((byte) 48, (byte) 0);
                    GMCanService.access$4908(GMCanService.this);
                }
                if (GMCanService.this.bFirstPowerOn) {
                    GMCanService.this.bFirstPowerOn = false;
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    GMCanService.this.sendQToCan((byte) 3, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 48, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 6, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 7, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 10, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 13, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 99, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 102, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 103, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 106, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 31, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 51, (byte) 0);
                    if (GMCanService.this.mCarType == 49) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 3});
                        Log.e(GMCanService.TAG, "malibu hhhhhhhhh");
                    } else if (GMCanService.this.mCarType == 50) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 2});
                        Log.e(GMCanService.TAG, "malibu lllllllll");
                    } else if (GMCanService.this.mLogoType == 57) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 64});
                        Log.e(GMCanService.TAG, "malibu CARTYPE_MALIBU_H_H");
                    } else if (GMCanService.this.mCarType == 107) {
                        if (GMCanService.this.mLogoType == 139) {
                            if (GMCanService.this.mProvider != null ? GMCanService.this.mProvider.getRecordBoolean(SysProviderOpt.SYS_MALIBU_XL_ZHONG, false) : false) {
                                GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 2, 19, 0});
                            } else {
                                GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 2, 18, 0});
                            }
                        } else {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 15});
                        }
                    } else if (GMCanService.this.mCarType == 108) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 14});
                    } else if (GMCanService.this.mLogoType == 110) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 9});
                        Log.e(GMCanService.TAG, " CARTYPE_yinglang_HI_NEW");
                    } else if (GMCanService.this.mLogoType == 109) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 8});
                        Log.e(GMCanService.TAG, " CARTYPE_yinglang_LO_NEW");
                    } else if (GMCanService.this.mLogoType == 177) {
                        if (GMCanService.this.mCustomerType != 4) {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 13});
                        }
                        Log.e(GMCanService.TAG, " CARTYPE_WEILANG_HI");
                    } else if (GMCanService.this.mLogoType == 176) {
                        if (GMCanService.this.mCustomerType != 4) {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 12});
                        }
                        Log.e(GMCanService.TAG, " CARTYPE_WEILANG_LO");
                    } else if (GMCanService.this.mCarType == 20 || GMCanService.this.mCarType == 306 || GMCanService.this.mCarType == 105 || GMCanService.this.mCarType == 106) {
                        if (GMCanService.this.mAirSupplierID == 1 && (GMCanService.this.mLogoType == 310 || GMCanService.this.mLogoType == 309)) {
                            byte[] bArr2 = {-30, 1, 22};
                            if (GMCanService.this.mLogoType == 310) {
                                if (GMCanService.this.mJunyueYear == 2) {
                                    bArr2[2] = 21;
                                } else {
                                    bArr2[2] = 23;
                                }
                                GMCanService.this.SendCmdLstToCanbus(bArr2);
                            } else if (GMCanService.this.mLogoType == 309) {
                                bArr2[2] = 22;
                                GMCanService.this.SendCmdLstToCanbus(bArr2);
                            }
                        } else if (GMCanService.this.mLogoType == 155 || GMCanService.this.mLogoType == 156) {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 0});
                        } else {
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 1});
                            Log.e(GMCanService.TAG, "CRUZE lllllllll");
                        }
                    } else if (GMCanService.this.mCarType == 66) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 4});
                        Log.e(GMCanService.TAG, "laojun lololo");
                    } else if (GMCanService.this.mCarType == 67) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 5});
                        Log.e(GMCanService.TAG, "laojun hhhhhhhhh");
                    } else if ((GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) && GMCanService.this.mICadillacCarType == 3) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 1, 7});
                        Log.e(GMCanService.TAG, "laojun hhhhhhhhh");
                    } else if (GMCanService.this.mLogoType == 220) {
                        if (GMCanService.this.mAirSupplierID == 12) {
                            byte[] bArr3 = {-54, 1, 0};
                            if (GMCanService.this.mSilveradoType == 0) {
                                bArr3[2] = 1;
                            }
                            GMCanService.this.SendCmdLstToCanbus(bArr3);
                        }
                    } else if (GMCanService.this.mAirSupplierID == 14 && (GMCanService.this.mCarType == 310 || GMCanService.this.mCarType == 309)) {
                        byte[] bArr4 = {-30, 1, 22};
                        if (GMCanService.this.mLogoType == 310) {
                            bArr4[2] = 23;
                        } else if (GMCanService.this.mLogoType == 309) {
                            bArr4[2] = 22;
                        }
                        GMCanService.this.SendCmdLstToCanbus(bArr4);
                    }
                    if (GMCanService.this.mCustomerType == 4 && GMCanService.this.mLogoType == 134) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-30, 2, 81, 0});
                        GMCanService.this.sendQToCan((byte) 20, (byte) 0);
                    }
                    Log.e(GMCanService.TAG, "****** sendQToCan ******TEMP");
                    if (GMCanService.this.mLogoType == 195 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 194) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-28, 1, 3});
                    }
                }
                if (GMCanService.this.mAirSupplierID == 11 && GMCanService.this.mCarType == 20) {
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-1, 1, 33});
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-1, 1, 34});
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-1, 1, 127});
                    return;
                }
                if ((GMCanService.this.mLogoType != 7 && GMCanService.this.mLogoType != 8) || (GMCanService.this.mICadillacCarType != 3 && GMCanService.this.mICadillacCarType != 4 && GMCanService.this.mICadillacCarType != 5)) {
                    GMCanService.this.sendQToCan((byte) 38, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 11, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 49, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 50, (byte) 0);
                    GMCanService.this.sendQToCan((byte) 36, (byte) 0);
                }
                if (GMCanService.this.mAirSupplierID == 12) {
                    GMCanService.this.sendQToCan((byte) 3, (byte) 0);
                }
                GMCanService.this.mHandler.removeMessages(GMCanService.WHAT_SEND_CAN_SYS_TIME_EVT);
                GMCanService.this.mHandler.sendEmptyMessageDelayed(GMCanService.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
            }
        };
        this.mICadillacCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CADILLAC_CAR_TYPE_KEY, this.mICadillacCarType);
        this.mJunyueYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_LJY_YEAR_KEY, this.mJunyueYear);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", this.mUINumber);
        this.mSilveradoType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SUOLUODE_SCREEN_TYPE, this.mSilveradoType);
        this.mShowRearAir = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_AIR, this.mShowRearAir);
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        if ((this.mLogoType != 7 && this.mLogoType != 8) || ((i = this.mICadillacCarType) != 3 && i != 4 && i != 5)) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
            this.mHandler.sendEmptyMessageDelayed(4153, 2000L);
        }
        Log.i(TAG, "***GMCanService****");
        Log.e(TAG, "GMCanService: mJunyueYear= " + this.mJunyueYear);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            mAirDataold = new byte[9];
            mAirDataoldTen = new byte[10];
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 500L);
            this.bAccAnimStatus = true;
            return;
        }
        this.bAccAnimStatus = false;
        mbyDoorData = (byte) 0;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(byData));
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            if (this.mCustomerType == 53) {
                setAirDelayTimeOut();
            } else {
                this.mBaseHandler.removeMessages(4097);
                this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            }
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

    private void initCarAirWnd() {
        int i;
        if (this.mCarType == 50) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main_malibu);
        } else if (this.mCarType == 49 || this.mLogoType == 57) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_old_regal_with_seathot);
        } else if (this.mCarType == 105 || this.mCarType == 106) {
            if (this.mLogoType == 155 || this.mLogoType == 156) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_with_seathot);
            } else if (this.mLogoType == 310 || this.mLogoType == 309) {
                if (this.mLogoType == 309) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_laojunyue_with_seathot_bnr);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_air_laojunyue_with_seathot_bnr_hi);
                }
            } else if (this.mLogoType == 105) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low_09);
            } else if (this.mLogoType == 106) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_cruze_2017_hi);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.airuize_activity_air_main);
            }
        } else if (this.mCarType == 20) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main);
        } else if (this.mCarType == 306) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main_low);
        } else if (this.mCarType == 176 || this.mCarType == 177) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main);
        } else if (this.mCarType == 66) {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_old_regal_with_seathot);
        } else if (this.mCarType == 67) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_laojunwei_air_hi);
        } else if (this.mCarType == 110 || this.mCarType == 109) {
            if (this.mLogoType == 195 || this.mLogoType == 194) {
                if (this.mAirSupplierID == 20) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_chevrolet_captiva_air_daojun);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_chevrolet_captiva_air);
                }
            } else if (this.mLogoType == 295) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_chevrolet_captiva_air_mid);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main_yinglang_occar);
            }
        } else if (this.mCarType == 107 || this.mCarType == 108) {
            if (this.mCarType == 108 && this.mAirSupplierID == 5) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low_09);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main);
            }
        } else if (this.mCarType == 220) {
            Log.e(TAG, "initCarAirWnd: enter");
            if (this.mAirSupplierID == 12) {
                if (this.mUINumber == 137) {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_silverado_xp_siyi_ui4);
                } else {
                    this.mCarAirView = setCarAirWnd(R.layout.activity_main_silverado_xp_siyi);
                }
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_main_silverado_xp);
            }
        } else if (this.mLogoType == 221) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_colorado_td);
        } else if (this.mLogoType == 224) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_main_tahoe_xp);
        } else if (this.mAirSupplierID == 21 && (this.mCarType == 8 || this.mCarType == 7)) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_main_ats_oudi);
        } else if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
            this.mCarAirView = setCarAirWnd(R.layout.srx_main_hi);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.gm_activity_air_main);
        }
        initMalibuView();
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 2, 1, 1};
        if (iMode == 1) {
            bArr[2] = 1;
            bArr[3] = 1;
        } else if (iMode == 40) {
            bArr[2] = 7;
            bArr[3] = 48;
        } else if (iMode == 6) {
            bArr[2] = 5;
            bArr[3] = 64;
        } else if (iMode == 7) {
            bArr[2] = 11;
            bArr[3] = 64;
        } else if (iMode == 10 || iMode == 11) {
            bArr[2] = 12;
            bArr[3] = 48;
        }
        SendCmdLstToCanbus(bArr);
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-64, 8, 1, 1, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[4] = (byte) (radioBand + 1);
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            } else {
                if (radioBand == 3) {
                    bArr[4] = 17;
                } else {
                    bArr[4] = 18;
                }
                bArr[5] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioNum() + 1);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 5) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 6, 18});
            try {
                Thread.sleep(100L);
                return;
            } catch (Exception e) {
                Log.e(TAG, "SendMediaInfo error " + e.toString());
                return;
            }
        }
        if (iMode == 3) {
            SendCmdLstToCanbus(new byte[]{-64, 2, 8, 19});
            try {
                Thread.sleep(100L);
            } catch (Exception e2) {
                Log.e(TAG, "SendMediaInfo error " + e2.toString());
            }
        }
    }

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.ACTION_NAVI_START_PLAY_SOUND);
        intentFilter.addAction(EventUtils.ACTION_NAVI_STOP_PLAY_SOUND);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.MCU_MSG_CAR_PARSE_CMD);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAR_PARSE_CMD)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                int length = byteArrayExtra2.length + 3;
                byte[] bArr = new byte[length];
                bArr[0] = -90;
                bArr[1] = 46;
                ArrayCopyUtil.arraycopy(byteArrayExtra2, 0, bArr, 2, byteArrayExtra2.length);
                Log.i(GMCanService.TAG, "onReceive:bydata2 " + EventUtils.bytesToHexString(bArr));
                if (GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) {
                    if (GMCanService.this.mICadillacCarType == 3 || GMCanService.this.mICadillacCarType == 4 || GMCanService.this.mICadillacCarType == 5) {
                        GMCanService.this.bufArray.put(bArr, 1, length - 2);
                        GMCanService.this.bufArray.flip();
                        int i = -1;
                        int iPosition = 0;
                        char c = 0;
                        int iPosition2 = 0;
                        while (GMCanService.this.bufArray.hasRemaining()) {
                            byte b = GMCanService.this.bufArray.get();
                            if (c == 0 && b == 46) {
                                iPosition2 = GMCanService.this.bufArray.position();
                            } else if (c == 1 && b == 46) {
                                iPosition2 = GMCanService.this.bufArray.position();
                            } else if (c == 1 && b != 46) {
                                c = 2;
                            } else if (c == 2) {
                                i = b & 255;
                                c = 3;
                            } else if (i >= 0 && c == 3 && GMCanService.this.bufArray.position() == iPosition2 + i + 3) {
                                iPosition = GMCanService.this.bufArray.position();
                                int iLimit = GMCanService.this.bufArray.limit();
                                GMCanService.this.bufArray.position(iPosition2 - 1);
                                GMCanService.this.bufArray.limit(iPosition);
                                int iRemaining = GMCanService.this.bufArray.remaining();
                                byte[] bArr2 = new byte[iRemaining];
                                GMCanService.this.bufArray.get(bArr2, 0, iRemaining);
                                parseCmdEvt(bArr2);
                                GMCanService.this.bufArray.position(iPosition);
                                GMCanService.this.bufArray.limit(iLimit);
                                i = -1;
                                iPosition2 = iPosition;
                                c = 0;
                            }
                            c = 1;
                        }
                        GMCanService.this.bufArray.position(iPosition);
                        GMCanService.this.bufArray.compact();
                        GMCanService.this.mbExitRecThread = true;
                        if (GMCanService.this.bufArray.remaining() < 256) {
                            GMCanService.this.bufArray.clear();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                if (((GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) && (GMCanService.this.mICadillacCarType == 3 || GMCanService.this.mICadillacCarType == 4 || GMCanService.this.mICadillacCarType == 5)) || !GMCanService.this.mIsCarAirShow || (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) == null) {
                    return;
                }
                GMCanService.this.mHandler.sendMessage(GMCanService.this.mHandler.obtainMessage(4096, byteArrayExtra));
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra3 != null) {
                    Log.i(GMCanService.TAG, "onReceive :" + EventUtils.bytesToHexString(byteArrayExtra3));
                    GMCanService.this.mHandler.sendMessage(GMCanService.this.mHandler.obtainMessage(4096, byteArrayExtra3));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                GMCanService.this.mBaseHandler.removeMessages(4097);
                GMCanService.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(GMCanService.TAG, "onReceive WHAT_SHOW_WND");
                GMCanService.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                GMCanService.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                GMCanService.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                GMCanService.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                GMCanService.this.mHandler.sendEmptyMessage(GMCanService.WHAT_SEND_CD_CHANGE_MODE_STATE);
                return;
            }
            if (action.equals(EventUtils.ACTION_NAVI_START_PLAY_SOUND)) {
                GMCanService.this.mOldMode = GMCanService.m_GmstBackRadarInfo.iMode;
                if (GMCanService.m_GmstBackRadarInfo.iMode != 3) {
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-25, 1, 3});
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_NAVI_STOP_PLAY_SOUND)) {
                if (GMCanService.this.mOldMode == 2) {
                    GMCanService.this.SendCmdLstToCanbus(new byte[]{-25, 1, 2});
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(GMCanService.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if (byteExtra != 1 && byteExtra != 2) {
                    if (byteExtra == 0) {
                        if ((GMCanService.this.mLogoType == 309 || GMCanService.this.mLogoType == 310) && GMCanService.this.mJunyueYear == 2 && GMCanService.this.iHostBtnKey != 3) {
                            if (GMCanService.this.iHostBtnKey == 2) {
                                if (BaseCan.mApp != null) {
                                    GMCanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 247);
                                    return;
                                }
                                return;
                            }
                            GMCanService.this.SendCmdLstToCanbus(new byte[]{-27, 2, (byte) GMCanService.this.iHostBtnKey, 0});
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (intExtra == 2) {
                    GMCanService.this.iHostBtnKey = 1;
                } else if (intExtra == 3) {
                    GMCanService.this.iHostBtnKey = 0;
                } else if (intExtra == 4) {
                    GMCanService.this.iHostBtnKey = 2;
                } else if (intExtra == 1) {
                    GMCanService.this.iHostBtnKey = 3;
                }
                if (byteExtra == 1) {
                    if ((GMCanService.this.mLogoType == 309 || GMCanService.this.mLogoType == 310) && GMCanService.this.mJunyueYear == 2 && GMCanService.this.iHostBtnKey != 3) {
                        GMCanService.this.SendCmdLstToCanbus(new byte[]{-27, 2, (byte) GMCanService.this.iHostBtnKey, 1});
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(GMCanService.TAG, "onReceive Intent.ACTION_TIME_TICK");
                GMCanService.this.mHandler.sendEmptyMessageDelayed(4160, 0L);
                return;
            }
            if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(GMCanService.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                GMCanService.this.mHandler.sendEmptyMessageDelayed(4160, 0L);
                return;
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if (EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra)) {
                    Log.i(GMCanService.TAG, EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY);
                    if (GMCanService.this.mIsCarAirShow) {
                        GMCanService.this.mBaseHandler.removeMessages(4097);
                        GMCanService.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                }
            }
        }

        public boolean checkSum(byte[] byData) {
            if (byData != null && byData.length >= 2) {
                byte b = 0;
                for (int i = 1; i < byData.length - 1; i++) {
                    b = (byte) (b + byData[i]);
                }
                if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                    return true;
                }
            }
            return false;
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(GMCanService.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
                return;
            }
            try {
                if (GMCanService.this.mProcessHandler != null) {
                    GMCanService.this.mProcessHandler.sendMessage(GMCanService.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.GMCanService.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    GMCanService.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.GMCanService.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                GMCanService.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            GMCanService.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(GMCanService.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -48) {
                                OnHandleCanCarSetStatusACKCmd(bydata);
                                return;
                            }
                            if (b == 31) {
                                OnHandleCanCarOnstarWifiInforCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 97) {
                                if (GMCanService.this.mLogoType == 155 || GMCanService.this.mLogoType == 156) {
                                    OnHandleCanSafetyBeltInfoCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCarControlValuesCmd2(bydata);
                                    return;
                                }
                            }
                            if (b == 99) {
                                OnHandleCTSCarSetInfo(bydata);
                                return;
                            }
                            if (b == 101) {
                                OnHandleCanKePaQiTPMSInfoCmd(bydata);
                                return;
                            }
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 2) {
                                OnHandleCanCarPannelKeyCmd(bydata);
                                return;
                            }
                            if (b != 3) {
                                switch (b) {
                                    case 5:
                                        OnHandleCanVehicleAirControlInfoCmd(bydata);
                                        break;
                                    case 6:
                                        OnHandleCanVehicleControlSetCmd(bydata);
                                        break;
                                    case 7:
                                        OnHandleCanRadarSwitchInfoCmd(bydata);
                                        break;
                                    case 8:
                                        OnHandleCanOneStarTelPhoneInfoCmd(bydata);
                                        break;
                                    case 9:
                                        OnHandleCanOneStarStatusInfoCmd(bydata);
                                        break;
                                    case 10:
                                        OnHandleCanVehicleControlSetCmd2(bydata);
                                        break;
                                    case 11:
                                        OnHandleCanCarSpeedInfoCmd(bydata);
                                        break;
                                    case 12:
                                        OnHandleCanLanSetInfo(bydata);
                                        break;
                                    case 13:
                                        OnHandleCanWarnVolStatusCmd(bydata);
                                        break;
                                    case 14:
                                        OnHandleCanNaviCurSectionInfoCmd(bydata);
                                        break;
                                    case 15:
                                        OnHandleCanNaviTravalIndirectionInfoCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 19:
                                                OnHandleCanLeftRightSeatColdCmd(bydata);
                                                break;
                                            case 20:
                                                OnHandleCanCarEngineSpeedInfoCmd(bydata);
                                                break;
                                            case 21:
                                                if (GMCanService.this.mLogoType == 155 || GMCanService.this.mLogoType == 156) {
                                                    OnHandleCanTurnRightInfoCmd(bydata);
                                                } else {
                                                    OnHandleCarControlTurnLight(bydata);
                                                }
                                                break;
                                            default:
                                                switch (b) {
                                                    case 34:
                                                        OnHandleCanBackRadarInfoCmd(bydata);
                                                        break;
                                                    case 35:
                                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                                        break;
                                                    case 36:
                                                        OnHandleCanBasicStatusCmd(bydata);
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case 48:
                                                                OnHandleCanVersionCmd(bydata);
                                                                break;
                                                            case 49:
                                                                OnHandleCanCarVehicleInfoCmd(bydata);
                                                                break;
                                                            case 50:
                                                                OnHandleCanCarEngineSpeedCmd(bydata);
                                                                break;
                                                            case 51:
                                                                OnHandleCanTPMSInfoCmdXP(bydata);
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case 67:
                                                                        OnHandleCanVehicleCmd(bydata);
                                                                        break;
                                                                    case 68:
                                                                        OnHandleCarAirSetEvt(bydata);
                                                                        break;
                                                                    case 69:
                                                                        OnHandleCarAirRearInforEvt(bydata);
                                                                        break;
                                                                    default:
                                                                        switch (b) {
                                                                            case 103:
                                                                                OnHandleCTSGongFangInfoCmd(bydata);
                                                                                break;
                                                                            case 104:
                                                                                OnHandleCarControlValuesCmd(bydata);
                                                                                break;
                                                                            case 105:
                                                                                if (GMCanService.this.mLogoType == 194 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 195) {
                                                                                    OnHandleCanConsoleInfor4Cmd(bydata);
                                                                                } else {
                                                                                    OnHandleCanCarVolumeInfo(bydata);
                                                                                }
                                                                                break;
                                                                            case 106:
                                                                                OnHandleCanCarCDInfo(bydata);
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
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
                            if (GMCanService.this.mAirSupplierID == 20 && (GMCanService.this.mLogoType == 194 || GMCanService.this.mLogoType == 195)) {
                                OnHandleCanAirDaojunCmd(bydata);
                            } else {
                                OnHandleCanAirCmd(bydata);
                            }
                        }

                        public void OnHandleCanTPMSInfoCmdXP(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanTPMSInfoCmdXP: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            GMCanService.m_stBasicInfo.m_byFLTmpsData = ((bydata[3] & 255) * 256) + (bydata[4] & 255);
                            GMCanService.m_stBasicInfo.m_byFRTmpsData = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            GMCanService.m_stBasicInfo.m_byRLTmpsData = ((bydata[7] & 255) * 256) + (bydata[8] & 255);
                            GMCanService.m_stBasicInfo.m_byRRTmpsData = ((bydata[9] & 255) * 256) + (bydata[10] & 255);
                            GMCanService.m_stBasicInfo.m_byFLTmpsStatus = bydata[13] & 7;
                            GMCanService.m_stBasicInfo.m_byFRTmpsStatus = bydata[14] & 7;
                            GMCanService.m_stBasicInfo.m_byRLTmpsStatus = bydata[15] & 7;
                            GMCanService.m_stBasicInfo.m_byRRTmpsStatus = bydata[16] & 7;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarOnstarWifiInforCmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanCarOnstarWifiInforCmd: " + EventUtils.bytesToHexString(bydata));
                            try {
                                String str = new String(bydata, 3, bydata.length - 4, "GB2312");
                                Log.i(GMCanService.TAG, "strWifiNetworkName = " + str);
                                GMCanService.m_stOneStarTelPhoneInfo.strWirelessNetwork = str;
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanKePaQiTPMSInfoCmd(byte[] bydata) {
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                GMCanService.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                GMCanService.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                GMCanService.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                GMCanService.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            GMCanService.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            GMCanService.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            GMCanService.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            GMCanService.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            GMCanService.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            GMCanService.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanConsoleInfor4Cmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanConsoleInfor4Cmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            GMCanService.m_stCarWarnVolVal.m_iEngineCoolantTemperature = (bydata[4] & 255) - 40;
                            GMCanService.m_stCarWarnVolVal.m_iBatteryCapacity = bydata[5] & 255;
                            GMCanService.m_stCarWarnVolVal.m_iThrottlePercentage = bydata[6] & 255;
                            GMCanService.m_stCarWarnVolVal.m_iRearDriveRatio = bydata[7] & 255;
                            GMCanService.m_stCarWarnVolVal.m_iOilLevel = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanCarEngineSpeedInfoCmd(byte[] bydata) {
                            GMCanService.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            GMCanService.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) GMCanService.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        private void OnHandleCarAirSetEvt(byte[] byData) {
                            Log.i(GMCanService.TAG, "OnHandleCarAirSetEvt: " + EventUtils.bytesToHexString(byData));
                            GMCanService.m_stZhongKongItemVal.iRemoteStartAutoHeatSeats = (byData[3] & 128) >> 7;
                            GMCanService.m_stZhongKongItemVal.iRemoteStartAutoCoolSeats = (byData[3] & 64) >> 6;
                            GMCanService.m_stZhongKongItemVal.iRemoteClimate = (byData[3] & 32) >> 5;
                            GMCanService.m_stZhongKongItemVal.iRemoteRealClimate = (byData[3] & 24) >> 3;
                            GMCanService.m_stZhongKongItemVal.iElevatedIdle = (byData[3] & 4) >> 2;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        private void OnHandleCarAirRearInforEvt(byte[] byData) {
                            Log.i(GMCanService.TAG, "OnHandleCarAirRearInforEvt: " + EventUtils.bytesToHexString(byData));
                            if (byData.length >= 7) {
                                boolean z = false;
                                ArrayCopyUtil.arraycopy(byData, 3, GMCanService.this.mAirRearData, 0, 4);
                                if (!Arrays.equals(GMCanService.this.mAirRearData, GMCanService.this.mAirRearDataOld)) {
                                    ArrayCopyUtil.arraycopy(GMCanService.this.mAirRearData, 0, GMCanService.this.mAirRearDataOld, 0, 4);
                                    z = true;
                                }
                                if (z) {
                                    GMCanService.this.mHandler.sendMessage(GMCanService.this.mHandler.obtainMessage(4152, GMCanService.this.mAirRearData));
                                }
                            }
                        }

                        public void OnHandleCanCarCDInfo(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanCarCDInfo: " + EventUtils.bytesToHexString(bydata));
                            GMCanService.m_GmstBackRadarInfo.iMode = bydata[3] & 255;
                            if (bydata[3] == 2) {
                                if (bydata.length < 7) {
                                    return;
                                }
                                GMCanService.m_GmstBackRadarInfo.iCurNum = bydata[5] & 255;
                                GMCanService.m_GmstBackRadarInfo.iCurMin = bydata[6] & 255;
                                GMCanService.m_GmstBackRadarInfo.iCurSec = bydata[7] & 255;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.iCurNum = 255;
                                GMCanService.m_GmstBackRadarInfo.iCurMin = 255;
                                GMCanService.m_GmstBackRadarInfo.iCurSec = 255;
                            }
                            GMCanService.this.mHandler.removeMessages(GMCanService.WHAT_SHOW_CD_STATE);
                            GMCanService.this.mHandler.sendEmptyMessageDelayed(GMCanService.WHAT_SHOW_CD_STATE, 1500L);
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanCarVolumeInfo(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanCarVolumeInfo: " + EventUtils.bytesToHexString(bydata));
                            GMCanService.m_GmstBackRadarInfo.bCarVolume = bydata[3] & 255;
                            if (GMCanService.this.mCustomerType == 13 && GMCanService.this.mLogoType == 310 && GMCanService.this.mJunyueYear == 2) {
                                Intent intent = new Intent("CarVolumeJunYue");
                                intent.putExtra("CarVolume_info", GMCanService.m_GmstBackRadarInfo.bCarVolume);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(GMCanService.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else if (GMCanService.this.mCarType != 110 && GMCanService.this.mAirSupplierID == 1 && ((GMCanService.this.mLogoType == 309 || GMCanService.this.mLogoType == 310) && GMCanService.this.mJunyueYear == 2 && GMCanService.this.mLogoType == 310)) {
                                                        return;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 116;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (GMCanService.this.mCarType == 220 && GMCanService.this.mAirSupplierID == 12) {
                                                        if (BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                            BaseCan.g_byKeyVal = 22;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 23;
                                                        }
                                                    } else if (BaseCan.mApp.getEvtService().GetBTStatus() != 6) {
                                                        if (GMCanService.this.mJunyueYear == 2 && GMCanService.this.mLogoType == 310) {
                                                            return;
                                                        } else {
                                                            BaseCan.g_byKeyVal = 17;
                                                        }
                                                    } else {
                                                        BaseCan.g_byKeyVal = 22;
                                                    }
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            if (GMCanService.this.mAirSupplierID == 14) {
                                                BaseCan.g_byKeyVal = 7;
                                            } else {
                                                BaseCan.g_byKeyVal = 23;
                                            }
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            if (GMCanService.this.mAirSupplierID == 14) {
                                                BaseCan.g_byKeyVal = 8;
                                            } else {
                                                BaseCan.g_byKeyVal = 23;
                                            }
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            if (GMCanService.this.mAirSupplierID == 14) {
                                                BaseCan.g_byKeyVal = 6;
                                            } else {
                                                BaseCan.g_byKeyVal = 23;
                                            }
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 247;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 24) {
                                            BaseCan.g_byKeyVal = 6;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 2) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 7) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 17;
                                    }
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 4) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else if (BaseCan.iCanCar_button == 6) {
                                    if (BaseCan.receive_can_key_time == 4) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 116;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCan.mApp != null) {
                                GMCanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarPannelKeyCmd(byte[] bydata) {
                            int i;
                            Log.i(GMCanService.TAG, "OnHandleCanCarPannelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(GMCanService.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    Log.i(GMCanService.TAG, "bydata[3] = : " + ((int) bydata[3]));
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                    if (bydata[3] == 23 || bydata[3] == 24 || bydata[3] == 52 || bydata[3] == 53 || bydata[3] == 84) {
                                        BaseCan.receive_can_key_time = 0;
                                        if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                            BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                            if (BaseCan.iCanCar_button == 23) {
                                                BaseCan.g_byKeyVal = 18;
                                            } else if (BaseCan.iCanCar_button == 24) {
                                                BaseCan.g_byKeyVal = 19;
                                            } else if (BaseCan.iCanCar_button == 52) {
                                                BaseCan.g_byKeyVal = 2;
                                            } else if (BaseCan.iCanCar_button == 53) {
                                                BaseCan.g_byKeyVal = 3;
                                            } else if (BaseCan.iCanCar_button == 84) {
                                                BaseCan.g_byKeyVal = 242;
                                            }
                                        }
                                    }
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 1;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 59;
                                        } else {
                                            if (BaseCan.iCanCar_button == 6) {
                                                BaseCan.g_byKeyVal = 9;
                                            } else {
                                                if (BaseCan.iCanCar_button == 7) {
                                                    BaseCan.g_byKeyVal = 14;
                                                } else if (BaseCan.iCanCar_button == 8) {
                                                    BaseCan.g_byKeyVal = 57;
                                                } else if (BaseCan.iCanCar_button == 9) {
                                                    BaseCan.g_byKeyVal = 17;
                                                } else if (BaseCan.iCanCar_button == 10) {
                                                    BaseCan.g_byKeyVal = 37;
                                                } else if (BaseCan.iCanCar_button == 11) {
                                                    BaseCan.g_byKeyVal = 38;
                                                } else if (BaseCan.iCanCar_button == 12) {
                                                    BaseCan.g_byKeyVal = 39;
                                                } else if (BaseCan.iCanCar_button == 13) {
                                                    BaseCan.g_byKeyVal = 40;
                                                } else if (BaseCan.iCanCar_button == 14) {
                                                    BaseCan.g_byKeyVal = 41;
                                                } else if (BaseCan.iCanCar_button == 15) {
                                                    BaseCan.g_byKeyVal = 42;
                                                } else if (BaseCan.iCanCar_button == 16) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else if (BaseCan.iCanCar_button == 17) {
                                                    BaseCan.g_byKeyVal = 15;
                                                } else if (BaseCan.iCanCar_button == 18) {
                                                    BaseCan.g_byKeyVal = 20;
                                                } else if (BaseCan.iCanCar_button == 19) {
                                                    BaseCan.g_byKeyVal = 73;
                                                } else if (BaseCan.iCanCar_button == 20) {
                                                    BaseCan.g_byKeyVal = 102;
                                                } else if (BaseCan.iCanCar_button == 21) {
                                                    if (GMCanService.this.mAirSupplierID == 14) {
                                                        BaseCan.g_byKeyVal = 9;
                                                    }
                                                } else if (BaseCan.iCanCar_button == 22) {
                                                    BaseCan.g_byKeyVal = 28;
                                                } else if (BaseCan.iCanCar_button == 23) {
                                                    BaseCan.g_byKeyVal = 18;
                                                } else if (BaseCan.iCanCar_button == 24) {
                                                    BaseCan.g_byKeyVal = 19;
                                                } else if (BaseCan.iCanCar_button == 25) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 26) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 27) {
                                                    BaseCan.g_byKeyVal = 6;
                                                } else if (BaseCan.iCanCar_button == 28) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 29) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 52) {
                                                    BaseCan.g_byKeyVal = 2;
                                                } else if (BaseCan.iCanCar_button == 53) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 64) {
                                                    if (GMCanService.this.mAirSupplierID == 14) {
                                                        BaseCan.g_byKeyVal = 105;
                                                    }
                                                } else if (BaseCan.iCanCar_button == 65) {
                                                    BaseCan.g_byKeyVal = 110;
                                                } else if (BaseCan.iCanCar_button == 66) {
                                                    BaseCan.g_byKeyVal = 9;
                                                } else if (BaseCan.iCanCar_button == 67) {
                                                    BaseCan.g_byKeyVal = 55;
                                                } else if (BaseCan.iCanCar_button == 68 || BaseCan.iCanCar_button == 80) {
                                                    BaseCan.g_byKeyVal = 9;
                                                } else if (BaseCan.iCanCar_button == 81) {
                                                    BaseCan.g_byKeyVal = 16;
                                                } else if (BaseCan.iCanCar_button == 84) {
                                                    BaseCan.g_byKeyVal = 242;
                                                } else if (BaseCan.iCanCar_button == 96) {
                                                    EventUtils.startCanbusActivityPage(GMCanService.this.mContext, "GM_ONE_STAR_INFO");
                                                } else if (BaseCan.iCanCar_button == 97) {
                                                    BaseCan.g_byKeyVal = 9;
                                                } else if (BaseCan.iCanCar_button == 98) {
                                                    GMCanService.this.mContext.startActivityAsUser(new Intent(GMCanService.this.getContext(), (Class<?>) MainActivity.class), UserHandle.CURRENT);
                                                } else if (BaseCan.iCanCar_button == 99) {
                                                    BaseCan.g_byKeyVal = 116;
                                                }
                                                i = 0;
                                            }
                                            BaseCan.iCanCar_button = i;
                                        }
                                        i = 0;
                                        BaseCan.iCanCar_button = i;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 23) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 24) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 7) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 17;
                                    }
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 4) {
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
                            Log.i(GMCanService.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                GMCanService.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanVehicleAirControlInfoCmd(byte[] lpCmdData) {
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[15] = (lpCmdData[3] >> 6) & 3;
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[16] = (lpCmdData[3] >> 4) & 3;
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[17] = (lpCmdData[3] >> 2) & 3;
                            if ((lpCmdData[3] & 2) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[18] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[18] = 0;
                            }
                            if ((lpCmdData[3] & 1) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[19] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[19] = 0;
                            }
                            if (GMCanService.this.mLogoType == 310 && GMCanService.this.mJunyueYear == 2 && GMCanService.this.mAirSupplierID == 1) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[20] = (lpCmdData[4] >> 4) & 3;
                                if ((lpCmdData[5] & 64) > 0) {
                                    GMCanService.m_GmstBackRadarInfo.iRemoteStartAutoSeatCold = (lpCmdData[5] >> 4) & 3;
                                } else {
                                    GMCanService.m_GmstBackRadarInfo.iRemoteStartAutoSeatCold = 0;
                                }
                            } else if ((lpCmdData[4] & 8) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[20] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[20] = 0;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                GMCanService.m_stZhongKongItemVal.iAutoSeatHeat = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.iAutoSeatHeat = 0;
                            }
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[21] = lpCmdData[4] & 3;
                            if (GMCanService.this.mICadillacCarType == 3 && GMCanService.this.mLogoType == 7) {
                                if ((lpCmdData[4] & 4) > 0) {
                                    GMCanService.m_GmstBackRadarInfo.bRemoteStartAutoSeatCold = true;
                                } else {
                                    GMCanService.m_GmstBackRadarInfo.bRemoteStartAutoSeatCold = false;
                                }
                                EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] lpCmdData) {
                            Log.i(GMCanService.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            if ((lpCmdData[3] & 128) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[0] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[0] = 0;
                            }
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[1] = (lpCmdData[3] >> 5) & 3;
                            if ((lpCmdData[3] & 16) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[2] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[2] = 0;
                            }
                            if ((lpCmdData[3] & 8) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[3] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[3] = 0;
                            }
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[4] = (lpCmdData[3] >> 1) & 3;
                            if ((lpCmdData[3] & 1) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[5] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[5] = 0;
                            }
                            if ((lpCmdData[4] & 128) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[6] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[6] = 0;
                            }
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[7] = 3 & (lpCmdData[4] >> 5);
                            if ((lpCmdData[4] & 16) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[8] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[8] = 0;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[9] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[9] = 0;
                            }
                            if ((lpCmdData[4] & 4) > 0) {
                                GMCanService.m_stZhongKongItemVal.iRemoteRelockDoor = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.iRemoteRelockDoor = 0;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[10] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[10] = 0;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanRadarSwitchInfoCmd(byte[] lpCmdData) {
                            Log.i(GMCanService.TAG, "OnHandleCanRadarSwitchInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            if ((lpCmdData[3] & 1) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bBackRadarSwitchOn = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bBackRadarSwitchOn = false;
                            }
                            Log.i(GMCanService.TAG, "m_GmstBackRadarInfo.bBackRadarSwitchOn = " + GMCanService.m_GmstBackRadarInfo.bBackRadarSwitchOn);
                            if (GMCanService.this.mAirSupplierID == 12) {
                                GMCanService.m_GmstBackRadarInfo.iBackRadarOn = lpCmdData[3] & 3;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0127. Please report as an issue. */
                        public void OnHandleCanOneStarTelPhoneInfoCmd(byte[] lpCmdData) {
                            String str;
                            int i = 0;
                            String str2 = "";
                            boolean z = false;
                            while (i < lpCmdData[2] && !z) {
                                int i2 = i + 3;
                                byte b = (byte) ((lpCmdData[i2] & 240) >>> 4);
                                boolean z2 = z;
                                int i3 = i;
                                if (b != 15) {
                                    switch (b) {
                                        case 0:
                                            str2 = str2 + AtmosphereMainActivity.FRAGMENT_COLOR_PAGE;
                                            break;
                                        case 1:
                                            str2 = str2 + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
                                            break;
                                        case 2:
                                            str2 = str2 + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
                                            break;
                                        case 3:
                                            str2 = str2 + "3";
                                            break;
                                        case 4:
                                            str2 = str2 + "4";
                                            break;
                                        case 5:
                                            str2 = str2 + "5";
                                            break;
                                        case 6:
                                            str2 = str2 + "6";
                                            break;
                                        case 7:
                                            str2 = str2 + "7";
                                            break;
                                        case 8:
                                            str2 = str2 + "8";
                                            break;
                                        case 9:
                                            str2 = str2 + "9";
                                            break;
                                        case 10:
                                            str2 = str2 + "*";
                                            break;
                                        case 11:
                                            str2 = str2 + "#";
                                            break;
                                    }
                                } else {
                                    z2 = true;
                                }
                                if (!z2) {
                                    byte b2 = (byte) (lpCmdData[i2] & 15);
                                    if (b2 != 15) {
                                        switch (b2) {
                                            case 0:
                                                str = str2 + AtmosphereMainActivity.FRAGMENT_COLOR_PAGE;
                                                str2 = str;
                                                break;
                                            case 1:
                                                str = str2 + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
                                                str2 = str;
                                                break;
                                            case 2:
                                                str = str2 + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
                                                str2 = str;
                                                break;
                                            case 3:
                                                str = str2 + "3";
                                                str2 = str;
                                                break;
                                            case 4:
                                                str = str2 + "4";
                                                str2 = str;
                                                break;
                                            case 5:
                                                str = str2 + "5";
                                                str2 = str;
                                                break;
                                            case 6:
                                                str = str2 + "6";
                                                str2 = str;
                                                break;
                                            case 7:
                                                str = str2 + "7";
                                                str2 = str;
                                                break;
                                            case 8:
                                                str = str2 + "8";
                                                str2 = str;
                                                break;
                                            case 9:
                                                str = str2 + "9";
                                                str2 = str;
                                                break;
                                            case 10:
                                                str = str2 + "*";
                                                str2 = str;
                                                break;
                                            case 11:
                                                str = str2 + "#";
                                                str2 = str;
                                                break;
                                        }
                                        z = z2;
                                    } else {
                                        z = true;
                                    }
                                    if (!z) {
                                        i = i3 + 1;
                                    }
                                }
                                Log.i(GMCanService.TAG, "StrTmp: " + str2);
                                GMCanService.m_stOneStarTelPhoneInfo.wcOneStarTelPhoneInfo = str2;
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            }
                            Log.i(GMCanService.TAG, "StrTmp: " + str2);
                            GMCanService.m_stOneStarTelPhoneInfo.wcOneStarTelPhoneInfo = str2;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanOneStarStatusInfoCmd(byte[] lpCmdData) {
                            Log.i(GMCanService.TAG, "OnHandleCanOneStarStatusInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            GMCanService.m_stOneStarTelPhoneInfo.byOneStarStatus = lpCmdData[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (GMCanService.m_stOneStarTelPhoneInfo.byOneStarStatus >= 1) {
                                EventUtils.startCanbusActivityPage(GMCanService.this.mContext, "GM_ONE_STAR_INFO");
                            }
                        }

                        public void OnHandleCarControlValuesCmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanVehicleControlSetCmd3: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            GMCanService.m_stCarWarnVolVal.remainderRange = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            GMCanService.m_stCarWarnVolVal.averageSpeed = bydata[3];
                            GMCanService.m_stCarWarnVolVal.averageOil = bydata[6];
                            GMCanService.m_stCarWarnVolVal.m_iElapsedTimeHour = bydata[7];
                            GMCanService.m_stCarWarnVolVal.m_iElapsedTimeMin = bydata[8];
                            if (bydata.length > 10) {
                                GMCanService.m_stCarWarnVolVal.m_iCurrentMileage = ((bydata[9] & 255) * 256) + (bydata[10] & 255);
                            }
                            Log.i(GMCanService.TAG, "OnHandleCanVehicleControlSetCmd3: m_stCarWarnVolVal.remainderRange===" + GMCanService.m_stCarWarnVolVal.remainderRange);
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCarControlValuesCmd2(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanVehicleControlSetCmd3: " + EventUtils.bytesToHexString(bydata));
                            Log.i(GMCanService.TAG, "OnHandleCanVehicleControlSetCmd3: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] > 1) {
                                GMCanService.m_stBasicInfo.byDriverBeltStatus = (byte) 1;
                            } else {
                                GMCanService.m_stBasicInfo.byDriverBeltStatus = (byte) 0;
                            }
                            if (bydata[3] > 2) {
                                GMCanService.m_stBasicInfo.byCopilotBeltStatus = (byte) 1;
                            } else {
                                GMCanService.m_stBasicInfo.byCopilotBeltStatus = (byte) 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                Intent intent = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent.putExtra(EventUtils.CAR_BASIC_DATA, 16);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            } else {
                                Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent2.putExtra(EventUtils.CAR_BASIC_DATA, 0);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                            if ((bydata[3] & 1) > 0) {
                                Intent intent3 = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent3.putExtra(EventUtils.CAR_BASIC_DATA, 10);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                            } else {
                                Intent intent4 = new Intent(EventUtils.CAN_BASIC_EVT);
                                intent4.putExtra(EventUtils.CAR_BASIC_DATA, 1);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCarControlTurnLight(byte[] bydata) {
                            GMCanService.mbyTurnRightData = (byte) (bydata[6] & 192);
                            if ((bydata[3] & 2) > 0) {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_ON(GMCanService.mbyTurnRightData, 7);
                            } else {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 7);
                            }
                            if ((bydata[3] & 1) > 0) {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 6);
                            } else {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 6);
                            }
                            if (GMCanService.mbyTurnRightDataOld != GMCanService.mbyTurnRightData) {
                                GMCanService.mbyTurnRightDataOld = GMCanService.mbyTurnRightData;
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) GMCanService.mbyTurnRightData);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVehicleControlSetCmd2(byte[] lpCmdData) {
                            if ((lpCmdData[3] & 128) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[11] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[11] = 0;
                            }
                            if ((lpCmdData[3] & 64) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[12] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[12] = 0;
                            }
                            if ((lpCmdData[3] & 32) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[13] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[13] = 0;
                            }
                            if ((lpCmdData[3] & 16) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[14] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[14] = 0;
                            }
                            GMCanService.m_stZhongKongItemVal.iAutomatic_wiper_setting = (lpCmdData[3] & 8) >> 3;
                            GMCanService.m_stZhongKongItemVal.iFlank_blind_zone_alarm = (lpCmdData[3] & 4) >> 2;
                            GMCanService.m_stZhongKongItemVal.iAutoLockOffCar = lpCmdData[3] & 3;
                            if (lpCmdData.length > 5) {
                                if (GMCanService.this.mAirSupplierID == 14 && (GMCanService.this.mCarType == 309 || GMCanService.this.mCarType == 310)) {
                                    GMCanService.m_stZhongKongItemVal.iAutoCollisionPreventionPreparation = (lpCmdData[4] >> 6) & 3;
                                    if ((lpCmdData[4] & 32) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bCarStatusNotification = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bCarStatusNotification = false;
                                    }
                                    if ((lpCmdData[4] & 16) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iAutomatic_wiper_setting = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iAutomatic_wiper_setting = 0;
                                    }
                                    if ((lpCmdData[4] & 8) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bRemoteWindowControl = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bRemoteWindowControl = false;
                                    }
                                    if ((lpCmdData[4] & 4) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iAlertType = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iAlertType = 0;
                                    }
                                    GMCanService.m_stZhongKongItemVal.iFrontPedestrianDetection = lpCmdData[4] & 3;
                                    if ((lpCmdData[5] & 128) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iRear_vehicle_passes_warning = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iRear_vehicle_passes_warning = 0;
                                    }
                                    if ((lpCmdData[5] & 64) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iLane_change_warning = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iLane_change_warning = 0;
                                    }
                                    if ((lpCmdData[5] & 32) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iCallMemory = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iCallMemory = 0;
                                    }
                                    if ((lpCmdData[5] & 32) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iCallMemory = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iCallMemory = 0;
                                    }
                                    if ((lpCmdData[5] & 16) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iEasyExitSeats = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iEasyExitSeats = 0;
                                    }
                                    GMCanService.m_stZhongKongItemVal.iReverseTiltMirror = (lpCmdData[5] & 12) >> 2;
                                    if ((lpCmdData[5] & 2) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bAutoMirrorFolding = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bAutoMirrorFolding = false;
                                    }
                                    if ((lpCmdData[5] & 1) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iAutoParkBrake = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iAutoParkBrake = 0;
                                    }
                                    if ((lpCmdData[6] & 128) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bLeftRightHandTraffic = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bLeftRightHandTraffic = false;
                                    }
                                    if ((lpCmdData[6] & 64) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bAdaptiveForwardLighting = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bAdaptiveForwardLighting = false;
                                    }
                                    if ((lpCmdData[6] & 32) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bReverseAssistMirror = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bReverseAssistMirror = false;
                                    }
                                    if ((lpCmdData[6] & 16) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverSeat = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverSeat = false;
                                    }
                                    if ((lpCmdData[6] & 8) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverKey = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverKey = false;
                                    }
                                    if ((lpCmdData[6] & 4) > 0) {
                                        GMCanService.m_stZhongKongItemVal.iMovement_steering = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.iMovement_steering = 0;
                                    }
                                    GMCanService.m_stZhongKongItemVal.iAdaptiveHeadlight = lpCmdData[6] & 3;
                                } else {
                                    if ((lpCmdData[4] & 128) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bLeftRightHandTraffic = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bLeftRightHandTraffic = false;
                                    }
                                    if ((lpCmdData[4] & 64) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bAdaptiveForwardLighting = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bAdaptiveForwardLighting = false;
                                    }
                                    if ((lpCmdData[4] & 32) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bAutoMirrorFolding = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bAutoMirrorFolding = false;
                                    }
                                    if ((lpCmdData[4] & 16) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bReverseTiltMirror = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bReverseTiltMirror = false;
                                    }
                                    if ((lpCmdData[4] & 8) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverSeat = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bEasyExitDriverSeat = false;
                                    }
                                    if ((lpCmdData[4] & 4) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bAutoMemoryRecall = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bAutoMemoryRecall = false;
                                    }
                                    GMCanService.m_stZhongKongItemVal.iReverseTiltMirror = (lpCmdData[5] & 48) >> 4;
                                    if ((lpCmdData[5] & 8) > 0) {
                                        GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[23] = 1;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[23] = 0;
                                    }
                                    if ((lpCmdData[5] & 4) > 0) {
                                        GMCanService.m_stZhongKongItemVal.bRemoteWindowControl = true;
                                    } else {
                                        GMCanService.m_stZhongKongItemVal.bRemoteWindowControl = false;
                                    }
                                    if (GMCanService.this.mAirSupplierID == 1 || GMCanService.this.mAirSupplierID == 18) {
                                        if ((lpCmdData[5] & 1) > 0) {
                                            GMCanService.m_stZhongKongItemVal.bCarStatusNotification = true;
                                        } else {
                                            GMCanService.m_stZhongKongItemVal.bCarStatusNotification = false;
                                        }
                                    }
                                }
                            }
                            if (GMCanService.this.mAirSupplierID == 12 && lpCmdData.length > 5) {
                                if ((lpCmdData[5] & 128) > 0) {
                                    GMCanService.m_stZhongKongItemVal.bRearSeatReminder = true;
                                } else {
                                    GMCanService.m_stZhongKongItemVal.bRearSeatReminder = false;
                                }
                                GMCanService.m_stZhongKongItemVal.iAdaptiveCruiseStartAlert = (lpCmdData[5] & 64) >> 6;
                                GMCanService.m_stZhongKongItemVal.iHandsFreeLiftgateControl = lpCmdData[5] & 3;
                                GMCanService.m_stZhongKongItemVal.iAdaptiveHeadlight = (lpCmdData[6] & 192) >> 6;
                                GMCanService.m_stZhongKongItemVal.iMovement_steering = (lpCmdData[6] & 32) >> 5;
                                GMCanService.m_stZhongKongItemVal.iRear_vehicle_passes_warning = (lpCmdData[6] & 16) >> 4;
                                GMCanService.m_stZhongKongItemVal.iLane_change_warning = (lpCmdData[6] & 8) >> 3;
                                GMCanService.m_stZhongKongItemVal.iAlertType = (lpCmdData[6] & 4) >> 2;
                                GMCanService.m_stZhongKongItemVal.iForwardCollisionSystem = lpCmdData[6] & 3;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (GMCanService.this.mAirSupplierID != 1 || (GMCanService.this.mLogoType != 309 && GMCanService.this.mLogoType != 310)) {
                                if (GMCanService.this.mICadillacCarType == 3 && GMCanService.this.mLogoType == 7) {
                                    GMCanService.m_GmstBackRadarInfo.bSmartNearLockSetting = 3 & lpCmdData[3];
                                    if ((lpCmdData[4] & 32) > 0) {
                                        GMCanService.m_GmstBackRadarInfo.bFoldMirror = true;
                                    } else {
                                        GMCanService.m_GmstBackRadarInfo.bFoldMirror = false;
                                    }
                                    if ((lpCmdData[4] & 16) > 0) {
                                        GMCanService.m_GmstBackRadarInfo.bBackcarMirror = true;
                                    } else {
                                        GMCanService.m_GmstBackRadarInfo.bBackcarMirror = false;
                                    }
                                    if ((lpCmdData[4] & 4) > 0) {
                                        GMCanService.m_GmstBackRadarInfo.bAutoKeyDiscren = true;
                                    } else {
                                        GMCanService.m_GmstBackRadarInfo.bAutoKeyDiscren = false;
                                    }
                                    if ((lpCmdData[4] & 8) > 0) {
                                        GMCanService.m_GmstBackRadarInfo.bAutoHoming = true;
                                    } else {
                                        GMCanService.m_GmstBackRadarInfo.bAutoHoming = false;
                                    }
                                    EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                                    return;
                                }
                                return;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bFoldMirror = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bFoldMirror = false;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bBackcarMirror = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bBackcarMirror = false;
                            }
                            if ((lpCmdData[4] & 4) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bAutoKeyDiscren = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bAutoKeyDiscren = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bAutoHoming = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bAutoHoming = false;
                            }
                            GMCanService.m_GmstBackRadarInfo.bReverseTiltMirror = (lpCmdData[5] >> 4) & 3;
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            if ((GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) && (GMCanService.this.mICadillacCarType == 3 || GMCanService.this.mICadillacCarType == 4 || GMCanService.this.mICadillacCarType == 5)) {
                                return;
                            }
                            GMCanService gMCanService = GMCanService.this;
                            stCarSpeedSignal stcarspeedsignal = GMCanService.m_stCarSpeedSignal;
                            int i = (((lpCmdData[3] & 255) * 256) + (lpCmdData[4] & 255)) / 16;
                            stcarspeedsignal.iSpeedVal = i;
                            gMCanService.iCarSpeed = i;
                            Log.e(GMCanService.TAG, "OnHandleCanCarSpeedInfoCmd: " + GMCanService.this.iCarSpeed);
                            byte[] bArr = {(byte) GMCanService.this.iCarSpeed, GMCanService.this.byEngineSpeedH, GMCanService.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (GMCanService.this.mAirSupplierID == 1) {
                                if (GMCanService.this.mLogoType == 309 || GMCanService.this.mLogoType == 310) {
                                    EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                                }
                            }
                        }

                        public void OnHandleCanLanSetInfo(byte[] lpCmdData) {
                            GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[22] = lpCmdData[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanWarnVolStatusCmd(byte[] lpCmdData) {
                            GMCanService.m_stZhongKongItemVal.iVolVal = lpCmdData[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanNaviCurSectionInfoCmd(byte[] lpCmdData) {
                            GMCanService.m_stNaviCurSectionInfo.byStrType = lpCmdData[3] & 255;
                            if (GMCanService.m_stNaviCurSectionInfo.byStrType == 1) {
                                try {
                                    GMCanService.m_stNaviCurSectionInfo.wcSectionInfo = new String(lpCmdData, 4, lpCmdData[2] - 1, "GB2312");
                                    Log.i(GMCanService.TAG, "m_stNaviCurSectionInfo.wcSectionInfo: " + GMCanService.m_stNaviCurSectionInfo.wcSectionInfo);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            } else {
                                try {
                                    GMCanService.m_stNaviCurSectionInfo.wcNormalSectionInfo = new String(lpCmdData, 4, lpCmdData[2] - 1, "GB2312");
                                    Log.i(GMCanService.TAG, "m_stNaviCurSectionInfo.wcNormalSectionInfo: " + GMCanService.m_stNaviCurSectionInfo.wcNormalSectionInfo);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanNaviTravalIndirectionInfoCmd(byte[] lpCmdData) {
                            GMCanService.m_stNaviTravalIndirectionInfo.byDirectPicID = lpCmdData[3] & 255;
                            GMCanService.m_stNaviTravalIndirectionInfo.dwCurRemainMile = ((lpCmdData[6] & 255) << 16) + ((lpCmdData[5] & 255) << 8) + (lpCmdData[4] & 255);
                            GMCanService.m_stNaviTravalIndirectionInfo.dwTotalMile = ((lpCmdData[9] & 255) << 16) + ((lpCmdData[8] & 255) << 8) + (lpCmdData[7] & 255);
                            GMCanService.m_stNaviTravalIndirectionInfo.byCurPercent = lpCmdData[10] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanLeftRightSeatColdCmd(byte[] lpCmdData) {
                            GMCanService.this.mCarAirState.byLeftColdLevel = (lpCmdData[3] & 240) >> 4;
                            GMCanService.this.mCarAirState.byRightColdLevel = lpCmdData[3] & 15;
                            GMCanService.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            boolean z;
                            boolean z2;
                            Log.i(GMCanService.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            if (GMCanService.this.mLogoType == 194) {
                                return;
                            }
                            boolean z3 = true;
                            if ((bydata[3] & 128) > 0) {
                                GMCanService.this.mCarAirState.bAirOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                GMCanService.this.mCarAirState.bAcOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                GMCanService.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                GMCanService.this.mCarAirState.bRearOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                GMCanService.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                GMCanService.this.mCarAirState.bAQSInCircle = false;
                            }
                            GMCanService.this.mCarAirState.byFunStrength = bydata[3] & 7;
                            if (GMCanService.this.mAirSupplierID == 12) {
                                if ((bydata[4] & 128) > 0) {
                                    GMCanService.this.mCarAirState.m_byTempUnit = 1;
                                } else {
                                    GMCanService.this.mCarAirState.m_byTempUnit = 0;
                                }
                                GMCanService.m_stZhongKongItemVal.iTemperatureUnit = GMCanService.this.mCarAirState.m_byTempUnit;
                                GMCanService.this.mbTmpUnitC = GMCanService.this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", GMCanService.this.mbTmpUnitC);
                                GMCanService.this.mCarAirState.bTempLevel = true;
                            }
                            if ((bydata[4] & 64) > 0) {
                                GMCanService.this.mCarAirState.bECOOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bECOOn = false;
                            }
                            if (GMCanService.this.mAirSupplierID == 12 && GMCanService.this.mCustomerType == 53) {
                                if ((bydata[4] & 32) > 0) {
                                    GMCanService.this.mCarAirState.bDualOn = false;
                                } else {
                                    GMCanService.this.mCarAirState.bDualOn = true;
                                }
                            } else if ((bydata[4] & 32) > 0) {
                                GMCanService.this.mCarAirState.bDualOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                GMCanService.this.mCarAirState.byFunStrength = 8;
                                GMCanService.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            GMCanService.this.mCarAirState.byAirMode = bydata[4] & 15;
                            if (GMCanService.this.mLogoType == 195 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 194) {
                                switch (GMCanService.this.mCarAirState.byAirMode) {
                                    case 1:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 2:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = true;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 3:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 4:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 5:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 6:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 7:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 8:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 9:
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                }
                            } else {
                                switch (GMCanService.this.mCarAirState.byAirMode) {
                                    case 1:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = true;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 2:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = true;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 3:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 4:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 5:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = false;
                                        break;
                                    case 6:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 7:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = false;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 8:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = false;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 9:
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        GMCanService.this.mCarAirState.bMaxFrontOn = false;
                                        GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                        GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                        GMCanService.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                }
                            }
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            GMCanService.this.mCarAirState.bLeftSeatHotLevel = (bydata[7] & 240) >> 4;
                            GMCanService.this.mCarAirState.bRightSeatHotLevel = bydata[7] & 15;
                            GMCanService.m_stOutSideInfo.iOusideTemp = bydata[8] & 255;
                            if ((GMCanService.m_stOutSideInfo.iOusideTemp & 128) > 0) {
                                str = ((GMCanService.m_stOutSideInfo.iOusideTemp - 255) - 1) + "°C";
                            } else {
                                str = GMCanService.m_stOutSideInfo.iOusideTemp + "℃";
                            }
                            String strLoadTempOutsideText = EventUtils.LoadTempOutsideText(BaseCan.mApp.getApplicationContext(), str, GMCanService.this.mbTmpUnitC);
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempOutsideText);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            if (GMCanService.m_stOutSideInfo.iOusideTemp != GMCanService.this.iOusideTempbk) {
                                GMCanService.this.iOusideTempbk = GMCanService.m_stOutSideInfo.iOusideTemp;
                                z = true;
                            } else {
                                z = false;
                            }
                            if (bydata == null || bydata.length < 11) {
                                z2 = false;
                                for (int i = 0; i < 8; i++) {
                                    if (i != 8) {
                                        if (bydata[i] != GMCanService.mAirDataold[i]) {
                                            z2 = true;
                                        }
                                        GMCanService.mAirDataold[i] = bydata[i];
                                    }
                                }
                            } else {
                                if (GMCanService.this.mLogoType != 308 && GMCanService.this.mLogoType != 63 && GMCanService.this.mLogoType != 107 && GMCanService.this.mLogoType != 108 && GMCanService.this.mLogoType != 109 && GMCanService.this.mLogoType != 110) {
                                    if ((bydata[9] & 1) > 0) {
                                        GMCanService.this.mCarAirState.bSmallAutoOn = true;
                                    } else {
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                    }
                                    if (GMCanService.this.mAirSupplierID == 14) {
                                        if ((3 & bydata[9]) > 1) {
                                            GMCanService.this.mCarAirState.bAcAuto = true;
                                        } else {
                                            GMCanService.this.mCarAirState.bAcAuto = false;
                                        }
                                        if ((bydata[9] & 31) > 16) {
                                            GMCanService.this.mCarAirState.bSmallAutoOn = true;
                                        } else {
                                            GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                        }
                                    }
                                }
                                if (GMCanService.this.mLogoType == 194 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 195) {
                                    if ((bydata[9] & 128) > 0) {
                                        GMCanService.this.mCarAirState.bSmallAutoOn = true;
                                    } else {
                                        GMCanService.this.mCarAirState.bSmallAutoOn = false;
                                    }
                                }
                                z2 = false;
                                for (int i2 = 0; i2 < 10; i2++) {
                                    if (i2 != 8) {
                                        if (bydata[i2] != GMCanService.mAirDataoldTen[i2]) {
                                            z2 = true;
                                        }
                                        GMCanService.mAirDataoldTen[i2] = bydata[i2];
                                    }
                                }
                            }
                            if (GMCanService.this.mAirSupplierID == 12 && GMCanService.this.mCarType == 220 && GMCanService.this.mCarYear == 0) {
                                GMCanService.this.mCarAirState.bSmallAutoHide = true;
                            }
                            if (z2) {
                                if (!GMCanService.this.mCarAirState.bAirOn) {
                                    GMCanService.this.mCarAirState.m_byRighTemp = "";
                                    GMCanService.this.mCarAirState.m_byLeftTemp = "";
                                }
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, GMCanService.this.mCarAirState);
                                if (GMCanService.this.mContext != null) {
                                    GMCanService.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                }
                                if (GMCanService.this.mCarType == 20 || GMCanService.this.mCarType == 306 || GMCanService.this.mCarType == 176 || GMCanService.this.mCarType == 177 || GMCanService.this.mCarType == 63 || GMCanService.this.mCarType == 107 || GMCanService.this.mCarType == 108 || GMCanService.this.mCarType == 109 || GMCanService.this.mCarType == 110 || GMCanService.this.mCarType == 105 || GMCanService.this.mCarType == 106 || GMCanService.this.mCarType == 307 || GMCanService.this.mCarType == 66 || GMCanService.this.mCarType == 67 || (((BaseCan.mApp.getmCustomerType() == 2 && (GMCanService.this.mUINumber == 71 || GMCanService.this.mUINumber == 103)) || BaseCan.mApp.getmCustomerType() == 53) && GMCanService.this.mCarType == 220)) {
                                    if (GMCanService.this.mCustomerType != 1 || (GMCanService.this.mCarType != 107 && GMCanService.this.mCarType != 108)) {
                                        if (BaseCan.bFirstRecAir) {
                                            BaseCan.bFirstRecAir = false;
                                        } else if (!GMCanService.this.mCarAirState.bSmallAutoOn && AirUIRefreshModel.getInstance().onCarAirChangeShowSiyi(GMCanService.this.mCarAirState, GMCanService.this.mCustomerType, GMCanService.this.mCarType, GMCanService.this.mAirSupplierID, GMCanService.this.mWidthPixels, GMCanService.this.mHeightPixels)) {
                                            int delayTimeOut = GMCanService.this.getDelayTimeOut();
                                            Log.i(GMCanService.TAG, "iDelayTime: " + delayTimeOut);
                                            if (delayTimeOut != 0) {
                                                GMCanService.this.mHandler.sendEmptyMessage(4099);
                                            }
                                        }
                                    }
                                    GMCanService.this.mHandler.sendEmptyMessage(4096);
                                } else {
                                    if (GMCanService.this.mAirSupplierID == 21 && ((GMCanService.this.mCarType == 8 || GMCanService.this.mCarType == 7) && BaseCan.bFirstRecAir)) {
                                        BaseCan.bFirstRecAir = false;
                                    }
                                    GMCanService.this.mHandler.sendEmptyMessage(4096);
                                }
                            } else {
                                z3 = z;
                            }
                            if ((z2 || z3) && GMCanService.this.mAirSupplierID == 12) {
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:112:0x0296  */
                        /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
                        /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String str;
                            String string2 = "32.0°C";
                            String string3 = "";
                            if (GMCanService.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 0) {
                                    string = GMCanService.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp != 255) {
                                    switch (leftTemp) {
                                        case 29:
                                            string = "16.0°C";
                                            break;
                                        case 30:
                                            string = GMCanService.this.mContext.getString(R.string.lbl_hi);
                                            break;
                                        case 31:
                                            string = "16.5°C";
                                            break;
                                        case 32:
                                            string = "15.0°C";
                                            break;
                                        case 33:
                                            string = "15.5°C";
                                            break;
                                        case 34:
                                            string = "31.0°C";
                                            break;
                                        case 35:
                                            string = "31.5°C";
                                            break;
                                        case 36:
                                            string = "32.0°C";
                                            break;
                                        default:
                                            if (GMCanService.this.mCarType != 105 || GMCanService.this.mLogoType == 155) {
                                                string = ((((double) (leftTemp - 1)) * 0.5d) + 17.0d) + "°C";
                                            } else if (leftTemp < 19 && leftTemp >= 4) {
                                                string = GMCanService.gmStrAirTempList[leftTemp - 4];
                                            } else {
                                                string = "";
                                            }
                                            break;
                                    }
                                } else {
                                    string = "";
                                }
                                if (GMCanService.this.mAirSupplierID != 12 && BaseCan.mApp != null) {
                                    string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, GMCanService.this.mbTmpUnitC);
                                }
                            } else if (leftTemp == 0) {
                                string = GMCanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 30 || leftTemp == 254) {
                                string = GMCanService.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = leftTemp != 255 ? leftTemp + "°F" : "";
                            }
                            GMCanService.this.mCarAirState.m_byLeftTemp = string;
                            if (GMCanService.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 0) {
                                    string2 = GMCanService.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp != 255) {
                                    switch (rightTemp) {
                                        case 29:
                                            string2 = "16.0°C";
                                            break;
                                        case 30:
                                            string2 = GMCanService.this.mContext.getString(R.string.lbl_hi);
                                            break;
                                        case 31:
                                            string2 = "16.5°C";
                                            break;
                                        case 32:
                                            string2 = "15.0°C";
                                            break;
                                        case 33:
                                            string2 = "15.5°C";
                                            break;
                                        case 34:
                                            string2 = "31.0°C";
                                            break;
                                        case 35:
                                            string2 = "31.5°C";
                                            break;
                                        case 36:
                                            break;
                                        default:
                                            if (GMCanService.this.mCarType != 105 || GMCanService.this.mLogoType == 155) {
                                                string2 = ((((double) (rightTemp - 1)) * 0.5d) + 17.0d) + "°C";
                                            } else if (rightTemp < 19 && rightTemp >= 4) {
                                                string2 = GMCanService.gmStrAirTempList[rightTemp - 4];
                                            } else {
                                                string2 = "";
                                            }
                                            break;
                                    }
                                } else {
                                    string2 = "";
                                }
                                string3 = (GMCanService.this.mAirSupplierID == 12 || BaseCan.mApp == null) ? string2 : EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, GMCanService.this.mbTmpUnitC);
                            } else if (rightTemp == 0) {
                                string3 = GMCanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 30 || rightTemp == 254) {
                                string3 = GMCanService.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp != 255) {
                                string3 = rightTemp + "°F";
                            }
                            if (GMCanService.this.mCarType == 50 || GMCanService.this.mCarType == 49 || GMCanService.this.mCarType == 105 || GMCanService.this.mCarType == 108 || GMCanService.this.mLogoType == 295) {
                                if (GMCanService.this.mLogoType == 155) {
                                    str = string3;
                                } else {
                                    str = GMCanService.this.mCarAirState.m_byLeftTemp;
                                }
                            } else if (GMCanService.this.mCarType == 20 || GMCanService.this.mCarType == 307) {
                                str = GMCanService.this.mCarAirState.m_byLeftTemp;
                            } else if ((GMCanService.this.mCarType == 109 || GMCanService.this.mCarType == 110) && GMCanService.this.mLogoType != 195) {
                                str = GMCanService.this.mCarAirState.m_byLeftTemp;
                            } else {
                                str = string3;
                            }
                            GMCanService.this.mCarAirState.m_byRighTemp = str;
                        }

                        public void OnHandleCanAirDaojunCmd(byte[] bydata) {
                            boolean z;
                            Log.i(GMCanService.TAG, "OnHandleCanAirCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                GMCanService.this.mCarAirState.bAirOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                GMCanService.this.mCarAirState.bAcOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                GMCanService.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                GMCanService.this.mCarAirState.bRearOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                GMCanService.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                GMCanService.this.mCarAirState.bAQSInCircle = false;
                            }
                            GMCanService.this.mCarAirState.byFunStrength = bydata[3] & 7;
                            if ((bydata[4] & 32) > 0) {
                                GMCanService.this.mCarAirState.bDualOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                GMCanService.this.mCarAirState.byFunStrength = 8;
                                GMCanService.this.mCarAirState.byMaxFunStrengthStall = 8;
                            }
                            GMCanService.this.mCarAirState.bSmallAutoOn = false;
                            GMCanService.this.mCarAirState.bMaxFrontOn = false;
                            GMCanService.this.mCarAirState.bFunDirectFoot = false;
                            GMCanService.this.mCarAirState.bFunDirectLevel = false;
                            GMCanService.this.mCarAirState.bFunDirectHead = false;
                            GMCanService.this.mCarAirState.byAirMode = bydata[4] & 15;
                            switch (GMCanService.this.mCarAirState.byAirMode) {
                                case 1:
                                    GMCanService.this.mCarAirState.bSmallAutoOn = true;
                                    break;
                                case 2:
                                    GMCanService.this.mCarAirState.bMaxFrontOn = true;
                                    break;
                                case 3:
                                    GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                    break;
                                case 4:
                                    GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                    GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 5:
                                    GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                    break;
                                case 6:
                                    GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                    GMCanService.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 7:
                                    GMCanService.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 8:
                                    GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                    GMCanService.this.mCarAirState.bFunDirectHead = true;
                                    break;
                                case 9:
                                    GMCanService.this.mCarAirState.bFunDirectFoot = true;
                                    GMCanService.this.mCarAirState.bFunDirectLevel = true;
                                    GMCanService.this.mCarAirState.bFunDirectHead = true;
                                    break;
                            }
                            setAirTempDaojun(bydata[5] & 255, bydata[6] & 255);
                            GMCanService.this.mCarAirState.bLeftSeatHotLevel = (bydata[7] & 240) >> 4;
                            GMCanService.this.mCarAirState.bRightSeatHotLevel = bydata[7] & 15;
                            GMCanService.m_stOutSideInfo.iOusideTemp = bydata[8];
                            if (GMCanService.m_stOutSideInfo.iOusideTemp != GMCanService.this.iOusideTempbk) {
                                GMCanService.this.iOusideTempbk = GMCanService.m_stOutSideInfo.iOusideTemp;
                                z = true;
                            } else {
                                z = false;
                            }
                            if ((bydata[9] & 1) > 0) {
                                GMCanService.this.mCarAirState.bFanAuto = true;
                            } else {
                                GMCanService.this.mCarAirState.bFanAuto = false;
                            }
                            if ((4 & bydata[9]) > 0) {
                                GMCanService.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                GMCanService.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if (GMCanService.this.mLogoType == 194 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 195) {
                                GMCanService.this.mCarAirState.bMaxFrontOnHide = true;
                            }
                            boolean z2 = false;
                            for (int i = 0; i < 10; i++) {
                                if (i != 8) {
                                    if (bydata[i] != GMCanService.mAirDataoldTen[i]) {
                                        z2 = true;
                                    }
                                    GMCanService.mAirDataoldTen[i] = bydata[i];
                                }
                            }
                            if (z2) {
                                GMCanService.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, GMCanService.this.mCarAirState);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (z) {
                                BaseCan.sendBroadcastCanDataExtra(GMCanService.this.mContext, "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT", "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", GMCanService.m_stOutSideInfo.iOusideTemp);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:48:0x0123  */
                        public void setAirTempDaojun(int leftAirData, int rightAirData) {
                            String str;
                            String string;
                            String string2 = "32.0°C";
                            if (leftAirData == 0) {
                                str = "";
                                string = GMCanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftAirData != 255) {
                                switch (leftAirData) {
                                    case 29:
                                        str = "";
                                        string = "16.0°C";
                                        break;
                                    case 30:
                                        str = "";
                                        string = GMCanService.this.mContext.getString(R.string.lbl_hi);
                                        break;
                                    case 31:
                                        str = "";
                                        string = "16.5°C";
                                        break;
                                    case 32:
                                        str = "";
                                        string = "15.0°C";
                                        break;
                                    case 33:
                                        str = "";
                                        string = "15.5°C";
                                        break;
                                    case 34:
                                        str = "";
                                        string = "31.0°C";
                                        break;
                                    case 35:
                                        str = "";
                                        string = "31.5°C";
                                        break;
                                    case 36:
                                        str = "";
                                        string = "32.0°C";
                                        break;
                                    default:
                                        if (GMCanService.this.mLogoType != 194) {
                                            str = "";
                                            string = ((((double) (leftAirData - 1)) * 0.5d) + 17.0d) + "°C";
                                        } else if (leftAirData <= 15 && leftAirData >= 1) {
                                            string = GMCanService.gmStrAirTempList[leftAirData - 1];
                                            str = "";
                                        } else {
                                            string = "";
                                            str = string;
                                        }
                                        break;
                                }
                            } else {
                                str = "";
                                string = str;
                            }
                            if (BaseCan.mApp != null) {
                                string = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, GMCanService.this.mbTmpUnitC);
                            }
                            if (!GMCanService.this.mCarAirState.bAirOn) {
                                string = str;
                            }
                            GMCanService.this.mCarAirState.m_byLeftTemp = string;
                            if (rightAirData == 0) {
                                string2 = GMCanService.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightAirData != 255) {
                                switch (rightAirData) {
                                    case 29:
                                        string2 = "16.0°C";
                                        break;
                                    case 30:
                                        string2 = GMCanService.this.mContext.getString(R.string.lbl_hi);
                                        break;
                                    case 31:
                                        string2 = "16.5°C";
                                        break;
                                    case 32:
                                        string2 = "15.0°C";
                                        break;
                                    case 33:
                                        string2 = "15.5°C";
                                        break;
                                    case 34:
                                        string2 = "31.0°C";
                                        break;
                                    case 35:
                                        string2 = "31.5°C";
                                        break;
                                    case 36:
                                        break;
                                    default:
                                        if (GMCanService.this.mLogoType != 194) {
                                            string2 = ((((double) (rightAirData - 1)) * 0.5d) + 17.0d) + "°C";
                                        } else if (rightAirData <= 15 && rightAirData >= 1) {
                                            string2 = GMCanService.gmStrAirTempList[rightAirData - 1];
                                        } else {
                                            string2 = str;
                                        }
                                        break;
                                }
                            } else {
                                string2 = str;
                            }
                            if (BaseCan.mApp != null) {
                                string2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, GMCanService.this.mbTmpUnitC);
                            }
                            GMCanService.this.mCarAirState.m_byRighTemp = !GMCanService.this.mCarAirState.bAirOn ? str : string2;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 248);
                            if ((bydata[3] & 64) > 0) {
                                GMCanService.m_stBasicInfo.bDoorFLeftOn = true;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                GMCanService.m_stBasicInfo.bDoorFLeftOn = false;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if ((bydata[3] & 128) > 0) {
                                GMCanService.m_stBasicInfo.bDoorFRightOn = true;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                GMCanService.m_stBasicInfo.bDoorFRightOn = false;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (Build.VERSION.SDK_INT == 25 && GMCanService.this.bYouTai) {
                                if ((bydata[3] & 128) > 0) {
                                    GMCanService.m_stBasicInfo.bDoorFLeftOn = true;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                                } else {
                                    GMCanService.m_stBasicInfo.bDoorFLeftOn = false;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                                }
                                if ((bydata[3] & 64) > 0) {
                                    GMCanService.m_stBasicInfo.bDoorFRightOn = true;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                                } else {
                                    GMCanService.m_stBasicInfo.bDoorFRightOn = false;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                                }
                            }
                            if ((bydata[3] & 16) > 0) {
                                GMCanService.m_stBasicInfo.bDoorRLeftOn = true;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                GMCanService.m_stBasicInfo.bDoorRLeftOn = false;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if ((bydata[3] & 32) > 0) {
                                GMCanService.m_stBasicInfo.bDoorRRightOn = true;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                GMCanService.m_stBasicInfo.bDoorRRightOn = false;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if ((bydata[3] & 8) > 0) {
                                GMCanService.m_stBasicInfo.bBCMCoverOn = true;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                GMCanService.m_stBasicInfo.bBCMCoverOn = false;
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (GMCanService.this.mCarType != 20 && GMCanService.this.mCarType != 306) {
                                if ((bydata[4] & 128) > 0) {
                                    GMCanService.m_stBasicInfo.bFrontCoverOn = true;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                                } else {
                                    GMCanService.m_stBasicInfo.bFrontCoverOn = false;
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                                }
                            }
                            BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCan.m_stBackRadarInfo, 0, 4);
                            Log.i(GMCanService.TAG, "Back Radar :" + EventUtils.bytesToHexString(BaseCan.m_stBackRadarInfo));
                            byte[] bArr = new byte[9];
                            bArr[0] = 1;
                            bArr[1] = (byte) (BaseCan.m_stHeadRadarInfo[0] * 22);
                            bArr[2] = (byte) (BaseCan.m_stHeadRadarInfo[1] * 22);
                            bArr[3] = (byte) (BaseCan.m_stHeadRadarInfo[2] * 22);
                            bArr[4] = (byte) (BaseCan.m_stHeadRadarInfo[3] * 22);
                            bArr[5] = (byte) (BaseCan.m_stBackRadarInfo[0] * 22);
                            bArr[6] = (byte) (BaseCan.m_stBackRadarInfo[1] * 22);
                            bArr[7] = (byte) (BaseCan.m_stBackRadarInfo[2] * 22);
                            bArr[8] = (byte) (BaseCan.m_stBackRadarInfo[3] * 22);
                            for (int i = 1; i < 9; i++) {
                                if (bArr[i] == 0) {
                                    bArr[i] = -96;
                                }
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(GMCanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanFrontRadarInfoCmd: Evt");
                            ArrayCopyUtil.arraycopy(bydata, 3, BaseCan.m_stHeadRadarInfo, 0, 4);
                            byte[] bArr = new byte[9];
                            bArr[0] = 1;
                            bArr[1] = (byte) (BaseCan.m_stHeadRadarInfo[0] * 22);
                            bArr[2] = (byte) (BaseCan.m_stHeadRadarInfo[1] * 22);
                            bArr[3] = (byte) (BaseCan.m_stHeadRadarInfo[2] * 22);
                            bArr[4] = (byte) (BaseCan.m_stHeadRadarInfo[3] * 22);
                            bArr[5] = (byte) (BaseCan.m_stBackRadarInfo[0] * 22);
                            bArr[6] = (byte) (BaseCan.m_stBackRadarInfo[1] * 22);
                            bArr[7] = (byte) (BaseCan.m_stBackRadarInfo[2] * 22);
                            bArr[8] = (byte) (BaseCan.m_stBackRadarInfo[3] * 22);
                            for (int i = 1; i < 9; i++) {
                                if (bArr[i] == 0) {
                                    bArr[i] = -96;
                                }
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                EventUtils.sendBroadcastRadar(GMCanService.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = (SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_FORD_TAURUS_hi;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / EventUtils.CARTYPE_FORD_TAURUS_hi, 7);
                            }
                            int i2 = iBIT_ON & 255;
                            GMCanService.this.iWheelTrackTmp = i2;
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(GMCanService.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", i2);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSetStatusACKCmd(byte[] bydata) {
                            byte b = bydata[3];
                            byte b2 = bydata[4];
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            GMCanService.m_stOutSideInfo.iOusideTemp = bydata[3];
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT", "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", GMCanService.m_stOutSideInfo.iOusideTemp);
                            }
                        }

                        public void OnHandleCanCarVehicleInfoCmd(byte[] bydata) {
                            if (GMCanService.this.mCarType != 306) {
                                int i = GMCanService.this.mCarType;
                            }
                            if (GMCanService.this.mLogoType == 156 || GMCanService.this.mLogoType == 155) {
                                byte b = bydata[5];
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", (int) b);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            GMCanService.mbyTurnRightData = (byte) (bydata[6] & 192);
                            if ((bydata[6] & 64) > 0) {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_ON(GMCanService.mbyTurnRightData, 7);
                            } else {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 7);
                            }
                            if ((bydata[6] & 128) > 0) {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 6);
                            } else {
                                GMCanService.mbyTurnRightData = (byte) BaseCan.BIT_OFF(GMCanService.mbyTurnRightData, 6);
                            }
                            if (GMCanService.mbyTurnRightDataOld != GMCanService.mbyTurnRightData) {
                                GMCanService.mbyTurnRightDataOld = GMCanService.mbyTurnRightData;
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) GMCanService.mbyTurnRightData);
                                GMCanService.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            if ((GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) && (GMCanService.this.mICadillacCarType == 3 || GMCanService.this.mICadillacCarType == 4 || GMCanService.this.mICadillacCarType == 5)) {
                                return;
                            }
                            if (GMCanService.this.mAirSupplierID != 20 && (GMCanService.this.mLogoType == 195 || GMCanService.this.mLogoType == 295 || GMCanService.this.mLogoType == 194)) {
                                if (bydata.length < 8) {
                                    return;
                                }
                                GMCanService.m_stCarWarnVolVal.m_iInstantaneousFuelConsumption = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                                if ((bydata[8] & 128) > 0) {
                                    GMCanService.m_stCarWarnVolVal.m_iInstantaneousFuelConsumption_unit = 1;
                                } else {
                                    GMCanService.m_stCarWarnVolVal.m_iInstantaneousFuelConsumption_unit = 0;
                                }
                                EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                                return;
                            }
                            GMCanService.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            GMCanService.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) GMCanService.this.iCarSpeed, bydata[3], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleCmd(byte[] lpCmdData) {
                            Log.e(GMCanService.TAG, "OnHandleCanVehicleCmd: lpCmdData = " + EventUtils.bytesToHexString(lpCmdData));
                            if ((lpCmdData[3] & 128) > 0) {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[23] = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.byZhongKongItemVal[23] = 0;
                            }
                            if ((lpCmdData[3] & 64) > 0) {
                                GMCanService.m_stZhongKongItemVal.iAdaptiveCruiseStartAlert = 1;
                            } else {
                                GMCanService.m_stZhongKongItemVal.iAdaptiveCruiseStartAlert = 0;
                            }
                            if ((lpCmdData[3] & 32) > 0) {
                                GMCanService.m_stZhongKongItemVal.bRearSeatReminder = true;
                            } else {
                                GMCanService.m_stZhongKongItemVal.bRearSeatReminder = false;
                            }
                            Log.e(GMCanService.TAG, "OnHandleCanVehicleCmd: 上车座椅记忆 = " + ((lpCmdData[5] >> 6) & 3));
                            Log.e(GMCanService.TAG, "OnHandleCanVehicleCmd: 下车座椅记忆 = " + ((lpCmdData[5] >> 4) & 3));
                            if (((lpCmdData[5] >> 6) & 3) > 0) {
                                GMCanService.m_stZhongKongItemVal.bSeatMemoOn = true;
                            } else {
                                GMCanService.m_stZhongKongItemVal.bSeatMemoOn = false;
                            }
                            if (((lpCmdData[5] >> 4) & 3) > 0) {
                                GMCanService.m_stZhongKongItemVal.bSeatMemoOff = true;
                            } else {
                                GMCanService.m_stZhongKongItemVal.bSeatMemoOff = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(GMCanService.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTurnRightInfoCmd(byte[] bydata) {
                            if (bydata[3] == 2) {
                                GMCanService.this.bRightSighOn = true;
                            } else {
                                GMCanService.this.bRightSighOn = false;
                            }
                            int i = GMCanService.this.bRightSighOn ? 128 : 0;
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                            GMCanService.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSafetyBeltInfoCmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCanSafetyBeltInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            new Intent(EventUtils.CAN_BASIC_EVT).putExtra(EventUtils.CAR_BASIC_DATA, (int) b);
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(GMCanService.this.mContext, EventUtils.CAN_BASIC_EVT, EventUtils.CAR_BASIC_DATA, b);
                            }
                        }

                        public void OnHandleCTSCarSetInfo(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCTSCarSetInfo: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 5) {
                                return;
                            }
                            if (GMCanService.this.mAirSupplierID == 18 || GMCanService.this.mAirSupplierID == 1) {
                                GMCanService.m_stZhongKongItemVal.iAdaptiveCruiseStartAlert = (bydata[4] & 128) >> 7;
                                if ((bydata[4] & 64) > 0) {
                                    GMCanService.m_stZhongKongItemVal.bRearSeatReminder = true;
                                } else {
                                    GMCanService.m_stZhongKongItemVal.bRearSeatReminder = false;
                                }
                                GMCanService.m_stZhongKongItemVal.iAlertType = (bydata[4] & 32) >> 5;
                                GMCanService.m_stZhongKongItemVal.iForwardCollisionSystem = (bydata[4] & 24) >> 3;
                                GMCanService.m_stZhongKongItemVal.iLane_change_warning = (bydata[4] & 4) >> 2;
                                GMCanService.m_stZhongKongItemVal.iRear_vehicle_passes_warning = bydata[4] & 1;
                            }
                            if ((bydata[5] & 128) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bNoKeyLockDoor = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bNoKeyLockDoor = false;
                            }
                            if ((bydata[5] & 64) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bNoKeyOpenDoor = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bNoKeyOpenDoor = false;
                            }
                            if ((bydata[5] & 32) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bSoundVolume = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bSoundVolume = false;
                            }
                            if ((bydata[5] & 16) > 0) {
                                GMCanService.m_GmstBackRadarInfo.bEasyExitBoot = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bEasyExitBoot = false;
                            }
                            GMCanService.m_GmstBackRadarInfo.bEasyExitSetup = (bydata[5] & 12) >> 2;
                            if (GMCanService.this.mLogoType == 310 && GMCanService.this.mJunyueYear == 2 && GMCanService.this.mAirSupplierID == 1) {
                                GMCanService.m_GmstBackRadarInfo.bCallMemory = (bydata[5] >> 6) & 3;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
                        }

                        public void OnHandleCTSGongFangInfoCmd(byte[] bydata) {
                            Log.i(GMCanService.TAG, "OnHandleCTSGongFangInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata == null || bydata.length < 10) {
                                return;
                            }
                            GMCanService.m_GmstBackRadarInfo.bVolume = bydata[3];
                            GMCanService.m_GmstBackRadarInfo.bFRBalance = bydata[4];
                            GMCanService.m_GmstBackRadarInfo.bRLBalance = bydata[5];
                            GMCanService.m_GmstBackRadarInfo.bBass = bydata[6];
                            GMCanService.m_GmstBackRadarInfo.bMid = bydata[7];
                            GMCanService.m_GmstBackRadarInfo.bTreble = bydata[8];
                            GMCanService.m_GmstBackRadarInfo.bSoundUseLocation = bydata[9];
                            if (bydata[10] == 1) {
                                GMCanService.m_GmstBackRadarInfo.bAutoVolumeSet = true;
                            } else {
                                GMCanService.m_GmstBackRadarInfo.bAutoVolumeSet = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance(CanUtils.CAN_CAR_SET_ACK_EVT));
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

    public void sendSysRTCTimerToCan() {
        if (this.mAirSupplierID == 14) {
            byte[] bArr = {-119, 3, 0, 0, 0};
            Calendar calendar = Calendar.getInstance();
            bArr[2] = (byte) calendar.get(11);
            bArr[3] = (byte) calendar.get(12);
            if (DateFormat.is24HourFormat(this.mContext)) {
                bArr[4] = 0;
            } else {
                bArr[4] = 1;
            }
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = {EventUtils.MCU_KEY_RAIDO_BND, 4, 0, 0, 0, 0};
        Calendar calendar2 = Calendar.getInstance();
        bArr2[4] = (byte) calendar2.get(11);
        bArr2[5] = (byte) calendar2.get(12);
        SendCmdLstToCanbus(bArr2);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        if (this.mLogoType == 195 || this.mLogoType == 295 || this.mLogoType == 194) {
            return;
        }
        if (this.mAirSupplierID == 12) {
            if (mApp != null && mApp.getEvtService() != null) {
                try {
                    if (mApp.getEvtService().IsBackCarConneted()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            byte[] bArr = {-112, 1, 51};
            bArr[2] = byItem;
            SendCmdLstToCanbus(bArr);
            return;
        }
        byte[] bArr2 = {-112, 2, 51, 1};
        bArr2[2] = byItem;
        bArr2[3] = byCmd;
        SendCmdLstToCanbus(bArr2);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public static CarAirStruct GetstCarAirStruct() {
        return mCarAirStruct;
    }

    public static stBasicInfo GetStCarSetItem() {
        return m_stBasicInfo;
    }

    public static stCarWarnVolVal GetWranVolValInfoItem() {
        return m_stCarWarnVolVal;
    }

    public static stOutSideInfo GetstOutSideInfo() {
        return m_stOutSideInfo;
    }

    public static stZhongKongItemVal GetstZhongKongItemVal() {
        return m_stZhongKongItemVal;
    }

    public static stNaviCurSectionInfo GetstNaviCurSectionInfo() {
        return m_stNaviCurSectionInfo;
    }

    public static stNaviTravalIndirectionInfo GetstNaviTravalIndirectionInfo() {
        return m_stNaviTravalIndirectionInfo;
    }

    public static stOneStarTelPhoneInfo GetstOneStarTelPhoneInfo() {
        return m_stOneStarTelPhoneInfo;
    }

    public static stBackRadarInfo GetstBackRadarInfo() {
        return m_GmstBackRadarInfo;
    }

    public static stCarSpeedSignal GetstCarSpeedSignal() {
        return m_stCarSpeedSignal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x026b  */
    /* JADX WARN: Code duplicated, block: B:180:0x033c  */
    public void refreshBuickAirInfor(byte[] bydata) {
        boolean z;
        boolean z2;
        String string;
        char c;
        int i;
        int i2;
        if (bydata == null || bydata.length == 0) {
            return;
        }
        if (bydata != null && bydata.length >= 7) {
            if ((bydata[0] & 128) > 0) {
                this.mCarAirState.bAirOn = true;
                z = true;
            } else {
                this.mCarAirState.bAirOn = false;
                z = false;
            }
            if (z && (bydata[0] & 64) > 0) {
                this.mCarAirState.bAcOn = true;
            } else {
                this.mCarAirState.bAcOn = false;
            }
            if ((bydata[0] & 16) > 0) {
                this.mCarAirState.bRearOn = true;
            } else {
                this.mCarAirState.bRearOn = false;
            }
            if (z && (bydata[6] & 2) > 0) {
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
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bAQSInCircle = false;
            }
            byte b = (byte) (bydata[0] & 7);
            if ((bydata[1] & 16) > 0) {
                b = (byte) (b | 8);
            }
            if (!z) {
                b = 0;
            }
            this.mCarAirState.bFunStrengthAuto = false;
            if ((bydata[6] & 1) > 0) {
                this.mCarAirState.bFunStrengthAuto = true;
            } else if (b == 0) {
                this.mCarAirState.byFunStrength = 0;
            } else {
                this.mCarAirState.byFunStrength = b & 255;
            }
            if (z && (bydata[1] & 32) > 0) {
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
            }
            byte b2 = (byte) (bydata[1] & 15);
            if (b2 != 2) {
                this.mCarAirState.bMaxFrontOn = false;
            }
            this.mCarAirState.bFanDirection = false;
            switch (b2) {
                case 0:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 1:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    this.mCarAirState.bFanDirection = true;
                    z2 = true;
                    break;
                case 2:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    this.mCarAirState.bMaxFrontOn = true;
                    z2 = false;
                    break;
                case 3:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 4:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 5:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 6:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 7:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = false;
                    z2 = false;
                    break;
                case 8:
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                case 9:
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                    z2 = false;
                    break;
                default:
                    z2 = false;
                    break;
            }
            if (this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 318) {
                if (z && z2 && (bydata[6] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
            } else if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i2 = this.mICadillacCarType) == 3 || i2 == 4 || i2 == 5)) {
                if (z && z2 && (bydata[6] & 1) > 0) {
                    this.mCarAirState.bSmallAutoOn = true;
                } else {
                    this.mCarAirState.bSmallAutoOn = false;
                }
            }
            if (!z) {
                bydata[2] = -1;
            }
            int i3 = bydata[2] & 255;
            String string2 = "15.5°C";
            if (this.mCarType == 17 || this.mCarType == 18) {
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
            } else if (i3 == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i3 != 255) {
                switch (i3) {
                    case 29:
                        string = "16.0°C";
                        break;
                    case 30:
                        string = this.mContext.getString(R.string.lbl_hi);
                        break;
                    case 31:
                        string = "16.5°C";
                        break;
                    case 32:
                        string = "15.0°C";
                        break;
                    case 33:
                        string = "15.5°C";
                        break;
                    case 34:
                        string = "31.0°C";
                        break;
                    case 35:
                        string = "31.5°C";
                        break;
                    default:
                        if (i3 >= 1 && i3 <= 28) {
                            int i5 = (i3 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                            string = Integer.toString(i5 / 10) + "." + Integer.toString(i5 % 10) + "°C";
                        } else {
                            string = "";
                        }
                        break;
                }
            } else {
                string = "";
            }
            String strLoadTempText = EventUtils.LoadTempText(this.mContext, string, this.mbTmpUnitC);
            this.mCarAirState.m_byLeftTemp = strLoadTempText;
            if ((this.mCarType == 17 || this.mCarType == 18) && this.mCustomerType != 4) {
                this.mCarAirState.m_byRighTemp = strLoadTempText;
            }
            if (z) {
                c = 3;
            } else {
                c = 3;
                bydata[3] = -1;
            }
            int i6 = bydata[c] & 255;
            if (i6 == 0) {
                string2 = this.mContext.getString(R.string.lbl_lo);
            } else if (i6 != 255) {
                switch (i6) {
                    case 29:
                        string2 = "16.0°C";
                        break;
                    case 30:
                        string2 = this.mContext.getString(R.string.lbl_hi);
                        break;
                    case 31:
                        string2 = "16.5°C";
                        break;
                    case 32:
                        string2 = "15.0°C";
                        break;
                    case 33:
                        break;
                    case 34:
                        string2 = "31.0°C";
                        break;
                    case 35:
                        string2 = "31.5°C";
                        break;
                    default:
                        if (i6 >= 1 && i6 <= 28) {
                            int i7 = (i6 * 5) + EventUtils.CARTYPE_LKSS_ES240;
                            string2 = Integer.toString(i7 / 10) + "." + Integer.toString(i7 % 10) + "°C";
                        } else {
                            string2 = "";
                        }
                        break;
                }
            } else {
                string2 = "";
            }
            String strLoadTempText2 = EventUtils.LoadTempText(this.mContext, string2, this.mbTmpUnitC);
            if (this.mCarType != 17 && this.mCarType != 18) {
                this.mCarAirState.m_byRighTemp = strLoadTempText2;
                i = 4;
            } else {
                i = 4;
                if (this.mCustomerType == 4) {
                    this.mCarAirState.m_byRighTemp = strLoadTempText2;
                }
            }
            this.mCarAirState.bLeftSeatHotLevel = (bydata[i] & 255) >> i;
            this.mCarAirState.bRightSeatHotLevel = bydata[i] & 15;
            this.mCarAirState.byLeftColdLevel = (255 & bydata[7]) >> i;
            this.mCarAirState.byRightColdLevel = bydata[7] & 15;
        }
        if (!this.mCarAirState.bAirOn) {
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

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        if (this.mCarAirView == null) {
            return;
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnCarInnerLoop);
        if (imageButton != null) {
            if (this.mAirSupplierID == 1 && (this.mLogoType == 309 || this.mLogoType == 310)) {
                if (this.mCarAirState.bAQSInCircle) {
                    imageButton.setImageLevel(2);
                } else {
                    imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                }
            } else if (this.mAirSupplierID == 12 && this.mCarType == 220) {
                if ((mApp.getmCustomerType() == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || mApp.getmCustomerType() == 53) {
                    if (this.mCarAirState.bAQSInCircle) {
                        imageButton.setImageLevel(2);
                    } else {
                        imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                    }
                } else if (this.mCarAirState.bAQSInCircle) {
                    imageButton.setImageLevel(2);
                } else {
                    imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
                }
            } else if (this.mCarAirState.bAQSInCircle) {
                imageButton.setImageLevel(2);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bOutCircleOn ? 1 : 0);
            }
        }
        if (this.mCarAirState.bAQSInCircle) {
            setAirBtnColor(R.id.btnCarInnerLoop, true);
        } else {
            setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        }
        setAirBtnColor(R.id.btnCarOutsideLoop, !this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        CheckBox checkBox = (CheckBox) this.mCarAirView.findViewById(R.id.chkManIcon);
        if (this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectFoot) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
        } else if (checkBox != null) {
            checkBox.setChecked(false);
        }
        if (this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownUp, true);
            if (this.mAirSupplierID == 12 && this.mCarType == 220) {
                setAirBtnColor(R.id.btnFanDown, false);
                setAirBtnColor(R.id.btnFWndDefrost, false);
            }
        } else {
            setAirBtnColor(R.id.btnDownUp, false);
        }
        if (this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownMid, true);
            if (this.mAirSupplierID == 12 && this.mCarType == 220) {
                setAirBtnColor(R.id.btnFanMid, false);
                setAirBtnColor(R.id.btnFanDown, false);
            }
        } else {
            setAirBtnColor(R.id.btnDownMid, false);
        }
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
        boolean z4 = z3;
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectLevelRight) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectLevelRight;
            z4 = true;
        }
        boolean z5 = z4;
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectFootRight) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectFootRight;
            z5 = true;
        }
        boolean z6 = z5;
        if (this.bFunFootOld != this.mCarAirState.bFunDirectHeadRight) {
            this.bFunFootOld = this.mCarAirState.bFunDirectHeadRight;
            z6 = true;
        }
        if (z6) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton2 != null) {
            if (imageButton2 instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton2).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton2.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
        setAirBtnColor(R.id.btnECOMode, this.mCarAirState.bECOOn);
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
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
            textView4.setText("" + i4);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        Log.i(TAG, "setAirFanLevel: " + level);
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (this.mCarAirState.byMaxFunStrengthStall == 8 && horizonSeekBar != null) {
            horizonSeekBar.setMax(8);
        }
        if (this.mLogoType == 106 || this.mLogoType == 105) {
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(8);
            }
        } else if (this.mLogoType == 194 || this.mLogoType == 295 || this.mLogoType == 195) {
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(8);
            }
        } else if (this.mCarType == 108 && this.mAirSupplierID == 5 && horizonSeekBar != null) {
            horizonSeekBar.setMax(6);
        }
        if (level >= 9 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void refreshCarRearAirInfor(byte[] bArr) {
        String string;
        String strLoadTempText;
        if (this.mCarAirView == null || bArr == null || bArr.length < 4) {
            return;
        }
        if ((bArr[2] & 128) > 0) {
            this.mCarAirState.bRearAirOn = true;
        } else {
            this.mCarAirState.bRearAirOn = false;
        }
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton != null) {
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bRearAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
            }
        }
        if ((bArr[2] & 64) > 0) {
            this.mCarAirState.bRearRearLock = true;
        } else {
            this.mCarAirState.bRearRearLock = false;
        }
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        int i = (bArr[1] & 240) >> 4;
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar != null) {
            horizonSeekBar.setMax(6);
            horizonSeekBar.setDrawText("" + i);
            if (i == 15) {
                horizonSeekBar.setDrawText("A");
            }
            horizonSeekBar.setProgress(i);
        }
        this.mCarAirState.bRearAutoOn = false;
        this.mCarAirState.bRearFunDirectLevel = false;
        this.mCarAirState.bRearFunDirectFoot = false;
        boolean z = bArr[1] & 15;
        if (z == 1) {
            this.mCarAirState.bRearAutoOn = true;
        } else if (z == 2) {
            this.mCarAirState.bRearFunDirectLevel = true;
        } else if (z == 3) {
            this.mCarAirState.bRearFunDirectLevel = true;
            this.mCarAirState.bRearFunDirectFoot = true;
        } else if (z == 4) {
            this.mCarAirState.bRearFunDirectFoot = true;
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        int i2 = bArr[0] & 255;
        if (this.mCarAirState.m_byTempUnit != 1) {
            if (i2 == 0) {
                string = this.mContext.getString(R.string.lbl_lo);
            } else if (i2 == 254) {
                string = this.mContext.getString(R.string.lbl_hi);
            } else if (i2 != 255) {
                int i3 = i2 * 5;
                string = Integer.toString(i3 / 10) + "." + Integer.toString(i3 % 10) + "°C";
            } else {
                string = "";
            }
            strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
        } else if (i2 == 0) {
            strLoadTempText = this.mContext.getString(R.string.lbl_lo);
        } else if (i2 == 254) {
            strLoadTempText = this.mContext.getString(R.string.lbl_hi);
        } else {
            strLoadTempText = i2 != 255 ? i2 + "°F" : "";
        }
        String str = this.mCarAirState.bRearAirOn ? strLoadTempText : "";
        this.mCarAirState.m_byRearLeftTemp = str;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        if (tempView != null) {
            tempView.setText(str);
        }
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvRearLeftTemp);
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void OnRefreshCanAirDaojunInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirDaojunInfo()");
        if (this.mCarAirView == null) {
            return;
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        if (this.mCarAirState.bFunDirectHead && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownUp, true);
        } else {
            setAirBtnColor(R.id.btnDownUp, false);
        }
        if (this.mCarAirState.bFunDirectLevel && this.mCarAirState.bFunDirectFoot) {
            setAirBtnColor(R.id.btnDownMid, true);
        } else {
            setAirBtnColor(R.id.btnDownMid, false);
        }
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
        boolean z4 = z3;
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectLevelRight) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectLevelRight;
            z4 = true;
        }
        boolean z5 = z4;
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectFootRight) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectFootRight;
            z5 = true;
        }
        boolean z6 = z5;
        if (this.bFunFootOld != this.mCarAirState.bFunDirectHeadRight) {
            this.bFunFootOld = this.mCarAirState.bFunDirectHeadRight;
            z6 = true;
        }
        if (z6) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            if (imageButton instanceof DayNightImageButton) {
                ((DayNightImageButton) imageButton).onBtnSelect(this.mCarAirState.bAirOn);
            } else {
                imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
            }
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnSync, !this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSInCircle);
        setAirBtnColor(R.id.btnECO, this.mCarAirState.bECOOn);
        setAirFanLevel(this.mCarAirState.byFunStrength);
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
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 == 0) {
            if (textView4 != null) {
                textView4.setText("");
            }
        } else if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
            textView4.setText("" + i4);
        }
    }

    class BuickClickEvent implements View.OnClickListener, View.OnTouchListener {
        BuickClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:29:0x0052  */
        /* JADX WARN: Code duplicated, block: B:31:0x005d  */
        /* JADX WARN: Code duplicated, block: B:32:0x007e  */
        /* JADX WARN: Code duplicated, block: B:34:0x0084  */
        /* JADX WARN: Code duplicated, block: B:36:0x008f  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i2 = 10;
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i2;
                            messageObtainMessage.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i2 = 9;
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage2 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i2;
                            messageObtainMessage2.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage3 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i2;
                            messageObtainMessage3.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i2 = 2;
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage4 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i2;
                            messageObtainMessage4.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnModeAdd /* -1609954698 */:
                    i2 = 37;
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage5 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i2;
                            messageObtainMessage5.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    i2 = 38;
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage6 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i2;
                            messageObtainMessage6.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (GMCanService.this.mCarType != 17 && GMCanService.this.mCarType != 50 && GMCanService.this.mCarType != 49) {
                        i = 5;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage7 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage7.what = 508;
                            messageObtainMessage7.arg1 = i2;
                            messageObtainMessage7.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage7, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (GMCanService.this.mCarType == 17 || GMCanService.this.mCarType == 50 || GMCanService.this.mCarType == 49) {
                        i2 = 2;
                    } else {
                        i = 4;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage8 = GMCanService.this.mHandler.obtainMessage();
                            messageObtainMessage8.what = 508;
                            messageObtainMessage8.arg1 = i2;
                            messageObtainMessage8.arg2 = 2;
                            GMCanService.this.mHandler.sendMessageDelayed(messageObtainMessage8, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        GMCanService.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int i = 2;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    GMCanService.this.sendBuickAirkey(23, (byte) 1);
                    GMCanService.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    GMCanService.this.sendBuickAirkey(24, (byte) 1);
                    GMCanService.this.sendBuickAirkey(24, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    if ((GMCanService.this.mLogoType == 7 || GMCanService.this.mLogoType == 8) && (GMCanService.this.mICadillacCarType == 3 || GMCanService.this.mICadillacCarType == 4 || GMCanService.this.mICadillacCarType == 5)) {
                        if (GMCanService.this.mCarAirState.bAQSInCircle) {
                            GMCanService.this.sendBuickAirkey(25, (byte) 1);
                            GMCanService.this.sendBuickAirkey(25, (byte) 0);
                        }
                    } else {
                        GMCanService.this.sendBuickAirkey(27, (byte) 1);
                        GMCanService.this.sendBuickAirkey(27, (byte) 0);
                    }
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    GMCanService.this.sendBuickAirkey(25, (byte) 1);
                    GMCanService.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    GMCanService.this.sendBuickAirkey(21, (byte) 1);
                    GMCanService.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    GMCanService.this.sendBuickAirkey(25, (byte) 1);
                    GMCanService.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnCarOutsideLoop /* -1609954991 */:
                    GMCanService.this.sendBuickAirkey(35, (byte) 1);
                    GMCanService.this.sendBuickAirkey(35, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    GMCanService.this.sendBuickAirkey(33, (byte) 1);
                    GMCanService.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    GMCanService.this.sendBuickAirkey(32, (byte) 1);
                    GMCanService.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    GMCanService.this.sendBuickAirkey(16, (byte) 1);
                    GMCanService.this.sendBuickAirkey(16, (byte) 0);
                    Log.i(GMCanService.TAG, "onClick: btndual");
                    break;
                case R.id.btnECO /* -1609954841 */:
                    GMCanService.this.sendBuickAirkey(28, (byte) 1);
                    GMCanService.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (GMCanService.this.mlytTahoeRearAir != null) {
                        if (GMCanService.this.mlytTahoeRearAir.getVisibility() == 8) {
                            GMCanService.this.WgtSetShowHide(R.id.btnRearAir, false);
                            if (GMCanService.this.mCustomerType != 53) {
                                GMCanService.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                                GMCanService.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            }
                            GMCanService.this.mlytTahoeRearAir.setVisibility(0);
                        } else {
                            GMCanService.this.WgtSetShowHide(R.id.btnRearAir, true);
                            if (GMCanService.this.mCustomerType != 53) {
                                GMCanService.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                                GMCanService.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            }
                            GMCanService.this.mlytTahoeRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (GMCanService.this.mCarType == 105 || GMCanService.this.mCarType == 106) {
                        GMCanService.this.sendBuickAirkey(18, (byte) 1);
                        GMCanService.this.sendBuickAirkey(18, (byte) 0);
                    } else {
                        GMCanService.this.sendBuickAirkey(6, (byte) 1);
                        GMCanService.this.sendBuickAirkey(6, (byte) 0);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    GMCanService.this.sendBuickAirkey(19, (byte) 1);
                    GMCanService.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    GMCanService.this.sendBuickAirkey(10, (byte) 1);
                    GMCanService.this.sendBuickAirkey(10, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    GMCanService.this.sendBuickAirkey(8, (byte) 1);
                    GMCanService.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    GMCanService.this.sendBuickAirkey(7, (byte) 1);
                    GMCanService.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GMCanService.this.sendBuickAirkey(9, (byte) 1);
                    GMCanService.this.sendBuickAirkey(9, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GMCanService.this.sendBuickAirkey(3, (byte) 1);
                    GMCanService.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GMCanService.this.sendBuickAirkey(2, (byte) 1);
                    GMCanService.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    GMCanService.this.sendBuickAirkey(12, (byte) 1);
                    GMCanService.this.sendBuickAirkey(12, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    GMCanService.this.sendBuickAirkey(11, (byte) 1);
                    GMCanService.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (GMCanService.this.iAirMode == 1) {
                        GMCanService.this.iAirMode = 2;
                        GMCanService.this.sendBuickAirkey(8, (byte) 1);
                        GMCanService.this.sendBuickAirkey(8, (byte) 0);
                    } else if (GMCanService.this.iAirMode == 2) {
                        GMCanService.this.iAirMode = 3;
                        GMCanService.this.sendBuickAirkey(32, (byte) 1);
                        GMCanService.this.sendBuickAirkey(32, (byte) 0);
                    } else if (GMCanService.this.iAirMode == 3) {
                        GMCanService.this.iAirMode = 0;
                        GMCanService.this.sendBuickAirkey(33, (byte) 1);
                        GMCanService.this.sendBuickAirkey(33, (byte) 0);
                    } else {
                        GMCanService.this.iAirMode = 1;
                        GMCanService.this.sendBuickAirkey(7, (byte) 1);
                        GMCanService.this.sendBuickAirkey(7, (byte) 0);
                    }
                    break;
                case R.id.btnModeAdd /* -1609954698 */:
                    GMCanService.this.sendBuickAirkey(37, (byte) 1);
                    GMCanService.this.sendBuickAirkey(37, (byte) 0);
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    GMCanService.this.sendBuickAirkey(38, (byte) 1);
                    GMCanService.this.sendBuickAirkey(38, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    GMCanService.this.sendBuickAirkey(1, (byte) 1);
                    GMCanService.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    GMCanService.this.sendBuickAirkey(20, (byte) 1);
                    GMCanService.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (GMCanService.this.mCarType != 17 && GMCanService.this.mCarType != 50 && GMCanService.this.mCarType != 49) {
                        i2 = 5;
                    }
                    GMCanService.this.sendBuickAirkey(i2, (byte) 1);
                    GMCanService.this.sendBuickAirkey(i2, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (GMCanService.this.mCarType != 17 && GMCanService.this.mCarType != 50 && GMCanService.this.mCarType != 49) {
                        i = 4;
                    }
                    GMCanService.this.sendBuickAirkey(i, (byte) 1);
                    GMCanService.this.sendBuickAirkey(i, (byte) 0);
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    GMCanService.this.sendBuickAirkey(14, (byte) 1);
                    GMCanService.this.sendBuickAirkey(14, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    GMCanService.this.sendBuickAirkey(13, (byte) 1);
                    GMCanService.this.sendBuickAirkey(13, (byte) 0);
                    break;
            }
        }
    }

    class BuickXPClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        BuickXPClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 1);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 2);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 3);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 9);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 10);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                case R.id.btnSync /* -1609954411 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 13);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (GMCanService.this.mlytTahoeRearAir != null) {
                        if (GMCanService.this.mlytTahoeRearAir.getVisibility() == 8) {
                            GMCanService.this.WgtSetShowHide(R.id.btnRearAir, false);
                            if (GMCanService.this.mCustomerType != 53) {
                                GMCanService.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                                GMCanService.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            }
                            GMCanService.this.mlytTahoeRearAir.setVisibility(0);
                        } else {
                            GMCanService.this.WgtSetShowHide(R.id.btnRearAir, true);
                            if (GMCanService.this.mCustomerType != 53) {
                                GMCanService.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                                GMCanService.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            }
                            GMCanService.this.mlytTahoeRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 12);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 22);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 6);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 11);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 8);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 7);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 4);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 5);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (GMCanService.this.iAirMode == 1) {
                        GMCanService.this.iAirMode = 2;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 9);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else if (GMCanService.this.iAirMode == 2) {
                        GMCanService.this.iAirMode = 3;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 10);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else if (GMCanService.this.iAirMode == 3) {
                        GMCanService.this.iAirMode = 4;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 11);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else if (GMCanService.this.iAirMode == 4) {
                        GMCanService.this.iAirMode = 0;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 12);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else {
                        GMCanService.this.iAirMode = 1;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 8);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    }
                    break;
                case R.id.btnModeAdd /* -1609954698 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 1);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 1);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 24);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 23);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearAuto /* -1609954536 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 104);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 99);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearFanDown /* -1609954530 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 103);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearFanMid /* -1609954529 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 101);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 100);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 97);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 98);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearManIcon /* -1609954521 */:
                    if (GMCanService.this.iRearAirMode == 1) {
                        GMCanService.this.iRearAirMode = 2;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 102);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else if (GMCanService.this.iRearAirMode == 2) {
                        GMCanService.this.iRearAirMode = 0;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 103);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    } else {
                        GMCanService.this.iRearAirMode = 1;
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 101);
                        GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    }
                    break;
                case R.id.btnRearPower /* -1609954518 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 105);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 106);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 20);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 21);
                    GMCanService.this.sendBuickXpAirKey(7, (byte) 0);
                    break;
            }
        }
    }

    class BuickDJClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        BuickDJClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    GMCanService.this.sendBuickDaojunAirKey(1);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    GMCanService.this.sendBuickDaojunAirKey(2);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    GMCanService.this.sendBuickDaojunAirKey(6);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    GMCanService.this.sendBuickDaojunAirKey(7);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    GMCanService.this.sendBuickDaojunAirKey(4);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    GMCanService.this.sendBuickDaojunAirKey(5);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (GMCanService.this.iAirMode == 1) {
                        GMCanService.this.iAirMode = 2;
                    } else if (GMCanService.this.iAirMode == 2) {
                        GMCanService.this.iAirMode = 3;
                    } else if (GMCanService.this.iAirMode == 3) {
                        GMCanService.this.iAirMode = 0;
                    } else {
                        GMCanService.this.iAirMode = 1;
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    GMCanService.this.sendBuickDaojunAirKey(4);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    GMCanService.this.sendBuickDaojunAirKey(5);
                    break;
            }
        }
    }

    void sendBuickAirkey(int key, byte keyState) {
        int i;
        byte[] bArr;
        if (this.mCarType == 20 || this.mCarType == 306 || this.mCarType == 176 || this.mCarType == 177) {
            return;
        }
        byte[] bArr2 = new byte[6];
        bArr2[0] = 46;
        bArr2[1] = -32;
        bArr2[2] = 2;
        bArr2[3] = (byte) (key & 255);
        bArr2[4] = keyState;
        bArr2[5] = (byte) ((((bArr2[1] + bArr2[2]) + bArr2[3]) + bArr2[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            if ((this.mLogoType == 7 || this.mLogoType == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
                bArr = new byte[7];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, 6);
            } else {
                bArr = new byte[8];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, 6);
            }
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void sendBuickCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendBuickXpAirKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = EventUtils.CMD_DISC_AUTO_IN;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        Log.i(TAG, "sendBuickXpAirKey bydata: " + EventUtils.bytesToHexString(bArr));
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendBuickDaojunAirKey(int key) {
        Log.i(TAG, "sendBuickDaojunAirKey key = " + key);
        byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 2, 7, (byte) key};
        SendCmdLstToCanbus(bArr);
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }

    private void initMalibuView() {
        Log.i(TAG, "initMalibuView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnRearLock, R.id.btnHuafen, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnFWndHot, R.id.btnAQS, R.id.btnCarOutsideLoop, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnDownMid, R.id.btnDownUp, R.id.btnManIcon, R.id.btnManIconSub, R.id.btnBaiDong, R.id.btnAutoStartStop, R.id.btnESP, R.id.btnSnowMode, R.id.btnRunMode, R.id.btnNanoe, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRearAir, R.id.btnExitRearAir, R.id.btnRearRearLock, R.id.btnRearAuto, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnRearPower, R.id.btnRearManIcon, R.id.btnSync};
        for (int i = 0; i < 41; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (this.mAirSupplierID == 12) {
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.mBuickXpEvt);
                }
            } else if (this.mAirSupplierID == 20) {
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.mBuickDjEvt);
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mBuickEvt);
            }
        }
        if (this.mAirSupplierID == 12 && this.mCarType == 220 && this.mCarYear == 0) {
            int[] iArr2 = {R.id.btnAuto, R.id.btnDual, R.id.btnSync};
            for (int i2 = 0; i2 < 3; i2++) {
                View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            }
        }
        this.mlytTahoeRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytTahoeRearAir);
        int[] iArr3 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub};
        for (int i3 = 0; i3 < 10; i3++) {
            View viewFindViewById3 = this.mCarAirView.findViewById(iArr3[i3]);
            if (viewFindViewById3 != null) {
                if (this.mAirSupplierID == 12) {
                    viewFindViewById3.setOnClickListener(this.mBuickXpEvt);
                } else if (this.mAirSupplierID == 20) {
                    viewFindViewById3.setOnClickListener(this.mBuickDjEvt);
                } else {
                    viewFindViewById3.setOnClickListener(this.mBuickEvt);
                }
            }
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById4.setOnTouchListener(this);
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnRearAir);
        if (this.mShowRearAir) {
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            WgtSetShowHide(R.id.btnRearAir, true);
            WgtSetShowHide(R.id.tvFrontSeatControl, true);
            WgtSetShowHide(R.id.layout_FrontClimate, true);
            WgtSetShowHide(R.id.layout_RearClimate, true);
        }
        if (this.mCustomerType == 1 && ((this.mCarType == 109 || this.mCarType == 110) && this.mProvider != null)) {
            onSendAmbientLightInofo(this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AMBIENT_LIGHT_KEY, false), this.mProvider.getRecordInteger(SysProviderOpt.SYS_AMBIENT_LIGHT_VAULE_KEY, 0));
        }
        if (this.mCustomerType == 53 && this.mAirSupplierID == 12 && this.mCarType == 220 && this.mCarYear == 0) {
            this.mCarAirState.bSmallAutoHide = true;
            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void onSendAmbientLightInofo(boolean bAmbient, int iLightVaule) {
        Log.i(TAG, "bAmbient = " + bAmbient);
        Log.i(TAG, "iLightVaule = " + iLightVaule);
        if (bAmbient) {
            SendButtonIR((byte) 6);
            switch (iLightVaule) {
                case 0:
                    SendButtonIR((byte) 9);
                    break;
                case 1:
                    SendButtonIR((byte) 13);
                    break;
                case 2:
                    SendButtonIR((byte) 21);
                    break;
                case 3:
                    SendButtonIR((byte) 25);
                    break;
                case 4:
                    SendButtonIR((byte) 8);
                    break;
                case 5:
                    SendButtonIR((byte) 14);
                    break;
                case 6:
                    SendButtonIR((byte) 20);
                    break;
                case 7:
                    SendButtonIR((byte) 24);
                    break;
                case 8:
                    SendButtonIR((byte) 10);
                    break;
                case 9:
                    SendButtonIR((byte) 15);
                    break;
                case 10:
                    SendButtonIR((byte) 22);
                    break;
                case 11:
                    SendButtonIR((byte) 26);
                    break;
                case 12:
                    SendButtonIR((byte) 11);
                    break;
                case 14:
                    SendButtonIR((byte) 23);
                    break;
                case 15:
                    SendButtonIR((byte) 27);
                    break;
            }
            return;
        }
        SendButtonIR((byte) 7);
    }

    public void SendButtonIR(byte byIRKey) {
        Log.i(TAG, "SendButtonIR byIRKey = " + ((int) byIRKey));
        byte[] bArr = {65, 0, byIRKey};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
