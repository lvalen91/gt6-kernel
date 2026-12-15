package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class BuickCanParase implements OnCanParaseListener {
    private static final int DT_AIR_INFOR = 3;
    private static final int DT_AIR_SEAT_COLD_INFOR = 19;
    private static final int DT_BASE_INFOR = 36;
    private static final int DT_CAN_VERSION = 48;
    private static final int DT_CAR_SPEED = 11;
    private static final int DT_CAR_TYPE_INFOR = 96;
    private static final int DT_ENGINE_SPEED = 20;
    private static final int DT_F_RADAR_INFOR = 35;
    private static final int DT_KEY_INFOR = 1;
    private static final int DT_LIGHT_INFOR = 4;
    private static final int DT_RADAR_ONOFF = 7;
    private static final int DT_REAR_KEY_INFOR = 98;
    private static final int DT_R_RADAR_INFOR = 34;
    private static final int DT_TURN_LIGHT = 21;
    private static final int DT_WHEEL_DEGREE = 38;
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
    private static final String TAG = "BuickCanParase";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_GET_WHEEL_DATA = 1280;
    private static final int WHAT_KEY_UP = 1539;
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    private static int g_byKeyVal;
    private static int iCAN_RECE_BUTTON_FLAG;
    private static int iCanCar_button;
    private static CanApp mApp;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    private static int receive_can_key_time;
    private int mAirSupplierID;
    private BuickCanReceiver mBuickModule;
    private int mCarType;
    private int mCustomerType;
    private int mICadillacCarType;
    private int mLogoType;
    private SysProviderOpt mProvider;
    private Context mSrv;
    ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    byte[] mRadarData = new byte[9];
    byte[] mAirData = new byte[8];
    byte[] mAirDataold = new byte[8];
    boolean mRadarOnOff = false;
    byte[] mSpeedData = new byte[3];
    boolean mInBackcarMode = false;
    private int iAirDataNum = 0;
    private int iOusideTemp = 0;
    private int iOusideTempbk = 0;
    private boolean mInRightAuxMode = false;
    private int mWheelKeyCount = 0;
    private boolean mGetVersionSuccess = false;
    private boolean mUseCanBusMode = false;
    private boolean keyHasProcess = false;
    private long mCurTick = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.BuickCanParase.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 236) {
                removeMessages(236);
                BuickCanParase.this.refreshCanInfor();
                sendEmptyMessageDelayed(236, 8000L);
                if (BuickCanParase.this.mGetVersionSuccess) {
                    return;
                }
                BuickCanParase.this.getCanData(48);
                return;
            }
            if (i == 242) {
                if (BuickCanParase.this.mSrv != null) {
                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    BuickCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                return;
            }
            if (i == 1280) {
                BuickCanParase.this.mhandler.removeMessages(1280);
                try {
                    if (BuickCanParase.mApp != null && BuickCanParase.mApp.getEvtService() != null && BuickCanParase.mApp.getEvtService().IsBackCarConneted()) {
                        BuickCanParase.this.getCanData(38);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                BuickCanParase.this.mhandler.sendEmptyMessageDelayed(1280, 300L);
                return;
            }
            if (i == BuickCanParase.WHAT_KEY_UP) {
                BuickCanParase.this.sendCarKey(msg.arg1, (byte) 0);
                return;
            }
            if (i != 4146) {
                return;
            }
            if (BuickCanParase.this.mSrv != null) {
                Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent2.putExtra(EventUtils.CAR_DOOR_DATA, BuickCanParase.mbyDoorData);
                BuickCanParase.this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
            }
            BuickCanParase.this.mhandler.removeMessages(4146);
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    private void onRadarOnOffEvt(byte[] byData) {
    }

    public BuickCanParase(Context srv) {
        this.mSrv = null;
        this.mBuickModule = null;
        this.mICadillacCarType = 0;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mAirSupplierID = 0;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
        this.mBuickModule = new BuickCanReceiver();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            this.mCarType = provider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
            this.mICadillacCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CADILLAC_CAR_TYPE_KEY, this.mICadillacCarType);
        }
        int i = this.mCarType;
        if (i == 15 || i == 16 || i == 17 || i == 18 || i == 176 || i == 177) {
            this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        this.mhandler.sendEmptyMessageDelayed(1280, 100L);
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        Log.i(TAG, "initCanInfor");
        BuickCanReceiver buickCanReceiver = this.mBuickModule;
        if (buickCanReceiver != null) {
            buickCanReceiver.registerReceiver();
        }
        int i = this.mCarType;
        if (i == 1460 || i == 1470) {
            this.mUseCanBusMode = true;
        } else if ((i == 15 || i == 16 || i == 17 || i == 18 || i == 176 || i == 177) && this.mCustomerType == 12) {
            this.mUseCanBusMode = true;
        }
        getCanData(4);
        getCanData(3);
        getCanData(19);
        getCanData(36);
        getCanData(48);
        this.mhandler.sendEmptyMessageDelayed(236, 8000L);
        getCanData(96);
        int i2 = this.mCarType;
        if (i2 == 15) {
            setCarTypeInfor(0, (byte) 0);
        } else if (i2 == 16) {
            setCarTypeInfor(0, (byte) 1);
        } else if (i2 == 17) {
            setCarTypeInfor(1, (byte) 0);
        } else if (i2 == 18) {
            setCarTypeInfor(1, (byte) 1);
        } else if (i2 == 1460) {
            setCarTypeInfor(6);
        } else if (i2 == 1470) {
            setCarTypeInfor(7);
        } else if (i2 == 176) {
            setCarTypeInfor(80, (byte) 0);
        } else if (i2 == 177) {
            setCarTypeInfor(80, (byte) 1);
        }
        getCanData(48);
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void uninCanInfor() {
        BuickCanReceiver buickCanReceiver = this.mBuickModule;
        if (buickCanReceiver != null) {
            buickCanReceiver.unregisterReceiver();
        }
        this.mBuickModule = null;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return this.mInRightAuxMode;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
        getCanData(3);
        getCanData(19);
        getCanData(36);
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            byte b = -1;
            int iPosition = 0;
            boolean z = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b2 = this.bufAirData.get();
                if ((b2 & 255) == 46 && !z) {
                    iPosition2 = this.bufAirData.position();
                    z = true;
                } else if (z && iPosition2 + 2 == this.bufAirData.position()) {
                    b = b2;
                } else if (b >= 0 && this.bufAirData.position() == iPosition2 + b + 3) {
                    iPosition = this.bufAirData.position();
                    int iLimit = this.bufAirData.limit();
                    this.bufAirData.position(iPosition2);
                    this.bufAirData.limit(iPosition);
                    int iRemaining = this.bufAirData.remaining();
                    byte[] bArr = new byte[iRemaining];
                    this.bufAirData.get(bArr, 0, iRemaining);
                    if (checksum(bArr)) {
                        parseCmdEvt(bArr);
                    }
                    this.bufAirData.position(iPosition);
                    this.bufAirData.limit(iLimit);
                    b = -1;
                    z = false;
                    iPosition2 = iPosition;
                }
            }
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            if (this.bufAirData.remaining() < 256) {
                this.bufAirData.clear();
            }
        }
    }

    private boolean checksum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 0; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (((byte) (b ^ 255)) == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    private void parseCmdEvt(byte[] byData) {
        int i;
        int i2 = byData[0] & 255;
        if (i2 == 1) {
            int i3 = this.mLogoType;
            if ((i3 == 7 || i3 == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
                onCadillacKeyInfoEvt(byData);
                return;
            } else {
                onKeyInforEvt(byData);
                return;
            }
        }
        if (i2 == 3) {
            onAirInforEvt(byData);
            return;
        }
        if (i2 == 11) {
            onCarSpeedEvt(byData);
            return;
        }
        if (i2 == 38) {
            onWheelDegreeEvt(byData);
            return;
        }
        if (i2 == 48) {
            onCanVersion(byData);
            return;
        }
        if (i2 == 96) {
            onCarTypeEvt(byData);
            return;
        }
        if (i2 != 98) {
            switch (i2) {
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
                    switch (i2) {
                        case 34:
                            onRearRadarInforEvt(byData);
                            break;
                        case 35:
                            onFrontRadarInforEvt(byData);
                            break;
                        case 36:
                            onBaseInforEvt(byData);
                            break;
                        default:
                            if (this.mUseCanBusMode) {
                                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAR_PARSE_CMD, byData);
                            } else {
                                int i4 = this.mLogoType;
                                if (i4 == 7 || i4 == 8) {
                                    int i5 = this.mICadillacCarType;
                                    if (i5 == 3 || i5 == 4 || i5 == 5) {
                                        EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_MSG_CAR_PARSE_CMD, byData);
                                    }
                                }
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        onRearKeyEvt(byData);
    }

    private void onRearKeyEvt(byte[] byData) {
        if (byData.length >= 4) {
            Log.i("onRearKeyEvt", "key: " + EventUtils.bytesToHexString(byData));
            if (byData[3] == 1) {
                this.mWheelKeyCount = 0;
                this.keyHasProcess = false;
            }
            if (byData[3] == 2) {
                this.mWheelKeyCount++;
            }
            if (byData[3] == 0 || this.mWheelKeyCount >= 3) {
                if (this.keyHasProcess) {
                    this.mWheelKeyCount = 0;
                    return;
                }
                this.keyHasProcess = true;
                if (this.mWheelKeyCount >= 3) {
                    byte b = byData[2];
                    if (b == 4) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 8);
                    } else if (b == 5) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 7);
                    }
                } else {
                    byte b2 = byData[2];
                    if (b2 == 1) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                    } else if (b2 == 2) {
                        this.mhandler.post(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.BuickCanParase.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (BuickCanParase.this.mSrv != null) {
                                    BuickCanParase buickCanParase = BuickCanParase.this;
                                    buickCanParase.sendBroadcastCanKeyExtra(buickCanParase.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 1);
                                }
                            }
                        });
                    } else if (b2 == 3) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                    } else if (b2 == 4) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                    } else if (b2 == 5) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                    }
                }
                this.mWheelKeyCount = 0;
            }
        }
    }

    private void onCarTypeEvt(byte[] byData) {
        Log.i(TAG, "onCarTypeEvt:" + EventUtils.bytesToHexString(byData));
    }

    private void onCadillacKeyInfoEvt(byte[] bydata) {
        if (bydata[3] == 1) {
            iCAN_RECE_BUTTON_FLAG = 0;
            receive_can_key_time = 0;
            if (bydata[2] != 0) {
                iCanCar_button = bydata[2] & 255;
                Log.i(TAG, "iCanCar_button == " + iCanCar_button);
                iCAN_RECE_BUTTON_FLAG = 1;
                return;
            }
            return;
        }
        if (bydata[3] == 0) {
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                int i = iCanCar_button;
                if (i <= 255) {
                    if (i == 1) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                    } else if (i == 2) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                    } else if (i == 3) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                    } else if (i == 4) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                    } else if (i == 5) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                    } else if (i == 6) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                    } else if (i == 7) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                    }
                    iCanCar_button = 0;
                }
            }
        }
    }

    private void onKeyInforEvt(byte[] byData) {
        if (byData.length >= 4) {
            Log.i(TAG, "onKeyInforEvt key: " + EventUtils.bytesToHexString(byData));
            if (byData[3] == 1) {
                this.mWheelKeyCount = 0;
                this.keyHasProcess = false;
            }
            if (byData[3] == 2) {
                this.mWheelKeyCount++;
            }
            if (this.mUseCanBusMode && (byData[3] == 1 || byData[3] == 2)) {
                byte b = byData[2];
                if (b == 1) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                } else if (b == 2) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                }
            }
            if (byData[3] == 0 || this.mWheelKeyCount >= 3) {
                if (this.keyHasProcess) {
                    this.mWheelKeyCount = 0;
                    return;
                }
                this.keyHasProcess = true;
                if (this.mWheelKeyCount >= 3) {
                    byte b2 = byData[2];
                    if (b2 == 3) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 7);
                    } else if (b2 == 4) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 8);
                    }
                } else {
                    byte b3 = byData[2];
                    if (b3 == 3) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                    } else if (b3 == 4) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                    } else if (b3 != 5) {
                        if (b3 == 6) {
                            try {
                                CanApp canApp = mApp;
                                if (canApp != null && canApp.getEvtService() != null) {
                                    if (mApp.getEvtService().GetBTStatus() >= 4) {
                                        EventUtils.sendKeyEventBroadcast(this.mSrv, 23);
                                    } else if (mApp.getEvtService().GetBTStatus() <= 3 && this.mUseCanBusMode) {
                                        postRunModeActivity(EventUtils.eSrcMode.SRC_BT_ONLY.getIntValue());
                                    }
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        } else if (b3 == 7) {
                            try {
                                CanApp canApp2 = mApp;
                                if (canApp2 != null && canApp2.getEvtService() != null) {
                                    if (mApp.getEvtService().GetBTStatus() >= 4) {
                                        EventUtils.sendKeyEventBroadcast(this.mSrv, 22);
                                    } else {
                                        int i = this.mCarType;
                                        if (i != 176 && i != 177) {
                                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                                        }
                                    }
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }
                    } else if (this.mUseCanBusMode) {
                        sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                    }
                }
                this.mWheelKeyCount = 0;
            }
        }
    }

    private void onAirInforEvt(byte[] byData) {
        if (byData.length >= 9) {
            boolean z = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData, 0, 7);
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
            int i = this.iAirDataNum + 1;
            this.iAirDataNum = i;
            if (i < 7 || !Arrays.equals(this.mAirData, this.mAirDataold)) {
                ArrayCopyUtil.arraycopy(this.mAirData, 0, this.mAirDataold, 0, 8);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
            }
            byte b = this.mAirData[5];
            this.iOusideTemp = b;
            if (b != this.iOusideTempbk) {
                this.iOusideTempbk = b;
                z = true;
            }
            if (z) {
                sendBroadcastCanDataExtra(this.mSrv, "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT", "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", b);
            }
        }
    }

    private void OnAirSeatColdEvt(byte[] byData) {
        if (byData.length >= 3) {
            byte[] bArr = this.mAirData;
            bArr[7] = byData[2];
            EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, bArr);
            int i = this.iAirDataNum + 1;
            this.iAirDataNum = i;
            if (i < 7 || !Arrays.equals(this.mAirData, this.mAirDataold)) {
                ArrayCopyUtil.arraycopy(this.mAirData, 0, this.mAirDataold, 0, 8);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
            }
        }
    }

    private void onCarSpeedEvt(byte[] byData) {
        if (byData.length >= 5) {
            int i = ((byData[3] & 255) | ((byData[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) / 16;
            if (i > 255) {
                i = 255;
            }
            this.mSpeedData[0] = (byte) (i & 255);
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
            intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
            this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void onEngineSpeedEvt(byte[] byData) {
        if (byData.length >= 5) {
            byte[] bArr = this.mSpeedData;
            bArr[1] = byData[2];
            bArr[2] = byData[3];
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
            intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
            this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void onTurnLightEvt(byte[] byData) {
        if (byData.length >= 3) {
            byData[2] = (byte) (3 & byData[2]);
            if (byData[2] == 2) {
                if (this.mInRightAuxMode) {
                    return;
                }
                this.mInRightAuxMode = true;
                this.mhandler.removeMessages(242);
                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                return;
            }
            if (this.mInRightAuxMode) {
                this.mInRightAuxMode = false;
                this.mhandler.removeMessages(242);
                this.mhandler.sendEmptyMessageDelayed(242, 0L);
            }
        }
    }

    private void onRearRadarInforEvt(byte[] byData) {
        byte[] bArr;
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null && !mApp.getEvtService().IsBackCarConneted()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr2 = {-1, 11, 31, 41, 51, 61, 81, 111};
        if (byData.length >= 6) {
            byte[] bArr3 = this.mRadarData;
            bArr3[0] = 0;
            bArr3[5] = byData[2];
            bArr3[6] = byData[3];
            bArr3[7] = byData[4];
            bArr3[8] = byData[5];
            int i = 0;
            while (true) {
                bArr = this.mRadarData;
                if (i >= bArr.length) {
                    break;
                }
                if (bArr[i] > 0) {
                    bArr[0] = 1;
                    break;
                }
                i++;
            }
            if (bArr[5] > 7) {
                bArr[5] = 7;
            }
            bArr[5] = bArr2[bArr[5]];
            if (bArr[6] > 7) {
                bArr[6] = 7;
            }
            bArr[6] = bArr2[bArr[6]];
            if (bArr[7] > 7) {
                bArr[7] = 7;
            }
            bArr[7] = bArr2[bArr[7]];
            if (bArr[8] > 7) {
                bArr[8] = 7;
            }
            bArr[8] = bArr2[bArr[8]];
            Context context = this.mSrv;
            if (context != null) {
                EventUtils.sendBroadcastRadar(context, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
        }
    }

    private void onFrontRadarInforEvt(byte[] byData) {
        byte[] bArr;
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null && !mApp.getEvtService().IsBackCarConneted()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr2 = {-1, 11, 31, 41, 51, 61, 81, 111};
        if (byData.length >= 6) {
            byte[] bArr3 = this.mRadarData;
            bArr3[0] = 0;
            bArr3[1] = byData[2];
            bArr3[2] = byData[3];
            bArr3[3] = byData[4];
            bArr3[4] = byData[5];
            int i = 0;
            while (true) {
                bArr = this.mRadarData;
                if (i >= bArr.length) {
                    break;
                }
                if (bArr[i] > 0) {
                    bArr[0] = 1;
                    break;
                }
                i++;
            }
            if (bArr[1] > 7) {
                bArr[1] = 7;
            }
            bArr[1] = bArr2[bArr[1]];
            if (bArr[2] > 7) {
                bArr[2] = 7;
            }
            bArr[2] = bArr2[bArr[2]];
            if (bArr[3] > 7) {
                bArr[3] = 7;
            }
            bArr[3] = bArr2[bArr[3]];
            if (bArr[4] > 7) {
                bArr[4] = 7;
            }
            bArr[4] = bArr2[bArr[4]];
            Context context = this.mSrv;
            if (context != null) {
                EventUtils.sendBroadcastRadar(context, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
        }
    }

    private void onBaseInforEvt(byte[] byData) {
        if (byData.length >= 2) {
            boolean z = (byData[2] & 128) > 0;
            boolean z2 = (byData[2] & 64) > 0;
            boolean z3 = (byData[2] & 32) > 0;
            boolean z4 = (byData[2] & 16) > 0;
            boolean z5 = (byData[2] & 8) > 0;
            boolean z6 = (byData[3] & 128) > 0;
            if (z2) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 7) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 7) & 255);
            }
            if (z) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 6) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 6) & 255);
            }
            if (z4) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 5) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 5) & 255);
            }
            if (z3) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 4) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 4) & 255);
            }
            if (z5) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 3) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 3) & 255);
            }
            if (z6) {
                mbyDoorData = (byte) (BIT_ON(mbyDoorData, 2) & 255);
            } else {
                mbyDoorData = (byte) (BIT_OFF(mbyDoorData, 2) & 255);
            }
            byte b = mbyDoorDataOld;
            byte b2 = mbyDoorData;
            if (b != b2) {
                mbyDoorDataOld = b2;
                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
                this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
        }
    }

    private void onCanVersion(byte[] byData) {
        Log.i(TAG, "onCanVersion = " + EventUtils.bytesToHexString(byData));
        if (byData.length >= 4) {
            String str = new String(byData, 2, byData.length - 3);
            Log.i(TAG, "can Ver: " + str);
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                try {
                    mApp.getEvtService().SetCanVer(str);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            this.mGetVersionSuccess = true;
        }
    }

    private void onWheelDegreeEvt(byte[] byData) {
        if (byData.length >= 4) {
            short s = (short) (((short) (((byData[3] & 255) << 8) | (byData[2] & 255))) / 195);
            Log.i(TAG, "onWheelDegreeEvt wheelDegree = " + (s & 255));
            byte b = (byte) (s < 0 ? -s : s | 128);
            Log.i(TAG, "onWheelDegreeEvt wheelDegree = " + ((int) b));
            sendBroadcastCanDataExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", b & 255);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        if (byData != null && byData.length > 0) {
            byte[] bArr = this.mAirData;
            ArrayCopyUtil.arraycopy(bArr, 0, byData, 0, Math.min(byData.length, bArr.length));
        }
        return this.mAirData;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
        this.mInBackcarMode = enable;
        if (enable) {
            this.mhandler.sendEmptyMessage(1280);
        } else {
            this.mhandler.removeMessages(1280);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCanData(int dataCmd) {
        int i = this.mCarType;
        if (i == 47 || i == 48 || i == 332 || i == 331 || this.mAirSupplierID == 12) {
            return;
        }
        byte[] bArr = new byte[5];
        bArr[0] = 46;
        bArr[1] = -112;
        bArr[2] = 1;
        bArr[3] = (byte) (dataCmd & 255);
        bArr[4] = (byte) (((bArr[1] + bArr[2]) + bArr[3]) ^ 255);
        sendCanbusData(bArr);
    }

    private void setCarTypeInfor(int carType) {
        setCarTypeInfor(carType, (byte) 0);
    }

    private void setCarTypeInfor(int carType, byte byHiLow) {
        Log.i(TAG, "setCarTypeInfor: " + carType);
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -30;
        bArr[2] = 2;
        bArr[3] = (byte) (carType & 255);
        bArr[4] = byHiLow;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendRadioInfor(int bandNum, int tuneNum, int curFreq) {
        byte[] bArr = new byte[8];
        bArr[0] = 46;
        bArr[1] = Golf7CanService.CAN_GOLF7_TIMER_INFO;
        bArr[2] = 4;
        bArr[3] = 1;
        if (bandNum != 0) {
            if (bandNum == 1 || bandNum == 2) {
                bArr[3] = 2;
            } else {
                bArr[3] = 16;
            }
        }
        bArr[4] = (byte) (curFreq & 255);
        bArr[5] = (byte) ((curFreq >> 8) & 255);
        bArr[6] = (byte) tuneNum;
        bArr[7] = (byte) ((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendSrcInfor(byte source, byte mediaType) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -64;
        bArr[2] = 2;
        bArr[3] = source;
        bArr[4] = mediaType;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendMediaInfor(byte mediaType) {
        byte[] bArr = new byte[10];
        bArr[0] = 46;
        bArr[1] = -61;
        bArr[2] = 6;
        bArr[3] = mediaType;
        bArr[4] = 0;
        bArr[5] = 0;
        bArr[6] = 0;
        bArr[7] = 0;
        bArr[8] = 0;
        bArr[9] = (byte) ((((((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) + bArr[5]) + bArr[6]) + bArr[7]) + bArr[8]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendCarKey(int key) {
        sendCarKey(key, (byte) 1);
        Message messageObtainMessage = this.mhandler.obtainMessage();
        messageObtainMessage.what = WHAT_KEY_UP;
        messageObtainMessage.arg1 = key;
        this.mhandler.sendMessageDelayed(messageObtainMessage, 150L);
    }

    public void sendCarKey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -31;
        bArr[2] = 2;
        bArr[3] = (byte) (key & 255);
        bArr[4] = keyState;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        int i;
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                int i2 = this.mLogoType;
                if ((i2 == 7 || i2 == 8) && ((i = this.mICadillacCarType) == 3 || i == 4 || i == 5)) {
                    if (Build.VERSION.SDK_INT >= 25) {
                        byte[] bArr = new byte[byData.length + 1];
                        bArr[0] = 48;
                        ArrayCopyUtil.arraycopy(byData, 0, bArr, 1, byData.length);
                        mApp.getEvtService().sendCanbusData(bArr);
                    } else {
                        mApp.getEvtService().sendCanbusData(byData);
                    }
                } else if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[byData.length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(byData, 0, bArr2, 2, byData.length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(byData);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private class BuickCanReceiver extends BroadcastReceiver {
        private boolean register;

        private BuickCanReceiver() {
            this.register = false;
        }

        public void registerReceiver() {
            if (this.register) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            this.register = true;
            if (BuickCanParase.this.mSrv != null) {
                BuickCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (BuickCanParase.this.mSrv != null) {
                    BuickCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        private byte[] hexStrByte2Byte(byte[] hexBytes) {
            if (hexBytes == null) {
                return null;
            }
            int length = (hexBytes.length / 2) - 1;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((("0123456789ABCDEF".indexOf(hexBytes[i2 + 1]) * 16) + "0123456789ABCDEF".indexOf(hexBytes[i2 + 2])) & 255);
            }
            return bArr;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (BuickCanParase.mApp != null && BuickCanParase.mApp.getEvtService() != null && BuickCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(BuickCanParase.TAG, "MCU_MSG_CAN_ATADATA***: " + EventUtils.bytesToHexString(byteArrayExtra));
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                if (BuickCanParase.this.mLogoType == 7 || BuickCanParase.this.mLogoType == 8) {
                    if (BuickCanParase.this.mICadillacCarType == 3 || BuickCanParase.this.mICadillacCarType == 4 || BuickCanParase.this.mICadillacCarType == 5) {
                        BuickCanParase.this.recCanData(bArr);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (BuickCanParase.mApp == null || BuickCanParase.mApp.getEvtService() == null || BuickCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void postRunModeActivity(int mode) {
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        Context context = this.mSrv;
        if (context != null) {
            context.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
