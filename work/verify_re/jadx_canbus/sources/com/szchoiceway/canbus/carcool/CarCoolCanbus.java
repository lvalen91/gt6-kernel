package com.szchoiceway.canbus.carcool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanParase.OnCanParaseListener;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CarCoolCanbus extends BroadcastReceiver implements OnCanParaseListener {
    private static final byte CAN_AIR_INFO = 19;
    private static final byte CAN_CAR_INFO = 56;
    private static final byte CAN_CTRL_INFO = 33;
    private static final byte CAN_DOOR2_INFO = 32;
    private static final byte CAN_DOOR_INFO = 0;
    private static final byte CAN_RADAR_INFO = 21;
    private static final byte CAN_TRIP_INFO = 48;
    private static final byte CAN_VERSION_INFO = 34;
    private static final byte CAN_WHEEL_INFO = 41;
    public static final String FUEL_ACTION = "com.szchoiceway.canbus.CanUtils.CAN_CAR_ECO_DRIVE_MODE_TO_CUSTOMERUI";
    private static final int PARSER_CANBUS = 2231;
    public static final String RANGE_ACTION = "com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO";
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 2222;
    private int byRightData;
    private CanApp mApp;
    private int mCarType;
    private Context mContext;
    private int mFindYear;
    private int mJugualYear;
    private int mLandRoverYear;
    private int mShengxingYear;
    private boolean oldHaMan;
    private static final stBasicInfo stBasicInfo = new stBasicInfo();
    private static final String TAG = CarCoolCanbus.class.getSimpleName();
    private byte mbyDoorDataOld = 0;
    private boolean isShowDoor = false;
    private boolean trnLeft = false;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.carcool.CarCoolCanbus.1
        /* JADX WARN: Code duplicated, block: B:111:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:26:0x0080  */
        /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i;
            if (msg.what == CarCoolCanbus.PARSER_CANBUS) {
                CarCoolCanbus.this.parserCmd((byte[]) msg.obj);
                return;
            }
            if (msg.what == CarCoolCanbus.WHAT_SEND_CAN_SYS_TIME_EVT) {
                byte[] bArr = {13, 8, -1, 85, -114, 1, 0, 0};
                boolean z = true;
                if (CarCoolCanbus.this.mCarType != 343) {
                    i = 0;
                } else if (CarCoolCanbus.this.mLandRoverYear == 0) {
                    i = 36;
                } else if (CarCoolCanbus.this.mLandRoverYear == 1) {
                    i = 0;
                } else if (CarCoolCanbus.this.mLandRoverYear == 2) {
                    i = 37;
                } else if (CarCoolCanbus.this.mLandRoverYear == 3) {
                    i = 40;
                } else if (CarCoolCanbus.this.mLandRoverYear == 4) {
                    i = 38;
                } else if (CarCoolCanbus.this.mLandRoverYear == 5) {
                    i = 39;
                } else if (CarCoolCanbus.this.mLandRoverYear == 6) {
                    i = 52;
                } else if (CarCoolCanbus.this.mLandRoverYear == 7) {
                    i = 50;
                } else if (CarCoolCanbus.this.mLandRoverYear == 8) {
                    i = 51;
                } else if (CarCoolCanbus.this.mLandRoverYear == 9) {
                    i = 55;
                } else if (CarCoolCanbus.this.mLandRoverYear == 10) {
                    i = 42;
                } else if (CarCoolCanbus.this.mLandRoverYear == 11) {
                    i = 35;
                } else if (CarCoolCanbus.this.mLandRoverYear == 12) {
                    i = 63;
                } else if (CarCoolCanbus.this.mLandRoverYear == 13) {
                    i = 68;
                } else if (CarCoolCanbus.this.mLandRoverYear == 14) {
                    i = 39;
                } else if (CarCoolCanbus.this.mLandRoverYear == 15) {
                    i = 44;
                } else if (CarCoolCanbus.this.mLandRoverYear == 16) {
                    i = 47;
                } else if (CarCoolCanbus.this.mLandRoverYear == 17) {
                    i = 48;
                } else if (CarCoolCanbus.this.mLandRoverYear == 18) {
                    i = 49;
                } else if (CarCoolCanbus.this.mLandRoverYear == 19) {
                    i = 53;
                } else if (CarCoolCanbus.this.mLandRoverYear == 20) {
                    i = 58;
                } else if (CarCoolCanbus.this.mLandRoverYear == 21) {
                    i = 41;
                } else if (CarCoolCanbus.this.mLandRoverYear == 22) {
                    i = 66;
                } else if (CarCoolCanbus.this.mLandRoverYear == 23) {
                    i = 65;
                } else if (CarCoolCanbus.this.mLandRoverYear == 24) {
                    i = 64;
                } else if (CarCoolCanbus.this.mLandRoverYear == 25) {
                    i = 69;
                } else if (CarCoolCanbus.this.mLandRoverYear == 26) {
                    i = 70;
                } else if (CarCoolCanbus.this.mLandRoverYear == 27) {
                    i = 71;
                } else if (CarCoolCanbus.this.mLandRoverYear == 28) {
                    i = 72;
                } else if (CarCoolCanbus.this.mLandRoverYear == 29) {
                    i = 74;
                } else if (CarCoolCanbus.this.mLandRoverYear == 30) {
                    i = 75;
                } else if (CarCoolCanbus.this.mLandRoverYear == 31) {
                    i = 76;
                } else if (CarCoolCanbus.this.mLandRoverYear == 32) {
                    i = 77;
                } else if (CarCoolCanbus.this.mLandRoverYear == 33) {
                    i = 35;
                } else {
                    i = 0;
                }
                CarCoolCanbus carCoolCanbus = CarCoolCanbus.this;
                if (carCoolCanbus.mLandRoverYear != 29 && CarCoolCanbus.this.mLandRoverYear != 30 && CarCoolCanbus.this.mLandRoverYear != 31) {
                    z = false;
                }
                carCoolCanbus.updateHaMan(z);
                bArr[6] = (byte) i;
                bArr[7] = (byte) (bArr[4] + bArr[5] + bArr[6]);
                Log.e("SendCmdLstToCanbus", CarCoolCanbus.bytesToHexStringEx(bArr, ","));
                Log.e("SendCmdLstToCanbus====", "发送车型给协议------------------");
                CarCoolCanbus.this.SendCmdLstToCanbus(bArr);
                CarCoolCanbus.this.mHandler.sendEmptyMessageDelayed(CarCoolCanbus.WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            }
        }
    };
    private int keyVal = -1;
    private int angle = 0;
    private byte[] radarArray = new byte[9];
    private byte[] radarArrayOld = new byte[9];
    private int[] currentRadar = {1, 30, 50, 80, 100, 120, EventUtils.CarTYPE_MALIBU_XL_HI, EventUtils.CARTYPE_K5_HI};
    private int iGear = -1;
    int mLightData = 0;

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public byte[] getAirData(int dataType, byte[] byData) {
        return new byte[0];
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void uninCanInfor() {
    }

    public CarCoolCanbus(Context context) {
        this.mContext = context;
        CanApp canApp = (CanApp) context.getApplicationContext();
        this.mApp = canApp;
        this.mCarType = canApp.getCanCarType();
        this.mJugualYear = this.mApp.getProvider().getRecordInteger("Sys_JUGUAL_Car_Type_Key", 0);
        this.mLandRoverYear = this.mApp.getProvider().getRecordInteger("Sys_CarInfor_ID", 0);
        this.mFindYear = this.mApp.getProvider().getRecordInteger("Sys_Find_Car_Type_Key", 0);
        this.mShengxingYear = this.mApp.getProvider().getRecordInteger("Sys_Shenxing_Car_Type_Key", 0);
        this.oldHaMan = this.mApp.getProvider().getRecordBoolean(SysProviderOpt.SYS_HAMAN_SETTING, false);
        this.mHandler.sendEmptyMessage(WHAT_SEND_CAN_SYS_TIME_EVT);
    }

    public static stBasicInfo getStBasicInfo() {
        return stBasicInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHaMan(boolean haman) {
        if (haman == this.oldHaMan) {
            return;
        }
        try {
            this.mApp.getEvtService().changeSetup(SysProviderOpt.SYS_HAMAN_SETTING, haman ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            this.oldHaMan = haman;
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendCmdLstToCanbus(byte[] byCmdLstzs) {
        try {
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().sendCanbusData(byCmdLstzs);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parserCmd(byte[] data) {
        Log.e("parserCmd", EventUtils.bytesToHexString(data));
        if (data.length < 3) {
            return;
        }
        byte b = data[2];
        if (b == 0) {
            parserCanDoorInfo(data);
            return;
        }
        if (b == 19) {
            parserCanAirInfo(data);
            return;
        }
        if (b == 21) {
            parserCanRadarInfo(data);
            return;
        }
        if (b == 41) {
            parserCanWheelInfo(data);
            return;
        }
        if (b != 48) {
            switch (b) {
                case 32:
                    parserCanDoor2Info(data);
                    break;
                case 33:
                    parserCanCtrlInfo(data);
                    break;
                case 34:
                    parserCanVersion(data);
                    break;
            }
            return;
        }
        parserCanTripInfo(data);
    }

    private void parserCanTripInfo(byte[] data) {
        Log.e("parserCanTripInfo", bytesToHexStringEx(data, ","));
        if (data == null || data.length < 17) {
            return;
        }
        try {
            stBasicInfo stbasicinfo = stBasicInfo;
            stbasicinfo.range = ((data[10] & 255) << 8) + (data[11] & 255);
            stbasicinfo.avgFuel = ((data[6] & 255) << 8) + (data[7] & 255);
            stbasicinfo.fuel = ((data[4] & 255) << 8) + (data[5] & 255);
            stbasicinfo.avgSpeed = ((data[8] & 255) << 8) + (data[9] & 255);
            stbasicinfo.curRange = ((data[12] & 255) << 16) + ((data[13] & 255) << 8) + (data[14] & 255);
            stbasicinfo.totalRange = ((data[15] & 255) << 16) + ((data[16] & 255) << 8) + (data[17] & 255);
            Log.e("parserCanTripInfo", "range=" + stbasicinfo.range + ",avgFuel=" + stbasicinfo.avgFuel + ",fuel=" + stbasicinfo.fuel + ",totalRange=" + stbasicinfo.totalRange + ",curRange=" + stbasicinfo.curRange);
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO");
            intent.putExtra("CrusingRange", stbasicinfo.range);
            intent.putExtra("totalRange", stbasicinfo.totalRange);
            intent.putExtra("avgSpeed", stbasicinfo.avgSpeed);
            intent.putExtra("curRange", Float.valueOf(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.curRange / 10.0f))));
            intent.putExtra("byUnitType", 2);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            Intent intent2 = new Intent("com.szchoiceway.canbus.CanUtils.CAN_CAR_ECO_DRIVE_MODE_TO_CUSTOMERUI");
            intent2.putExtra("tripFuel", Float.parseFloat(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.avgFuel / 10.0f))));
            intent2.putExtra("fuel", Float.parseFloat(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.fuel / 10.0f))));
            intent2.putExtra("fuelUnit", 3);
            this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void parserCanCtrlInfo(byte[] data) {
        int i;
        Log.e("parserCanCtrlInfo", bytesToHexStringEx(data, ","));
        if (data.length < 5) {
            return;
        }
        if (data[4] == 1) {
            this.keyVal = 2;
        } else if (data[4] == 2) {
            this.keyVal = 3;
        } else if (data[4] == 3) {
            this.keyVal = 24;
        } else if (data[4] == 4) {
            this.keyVal = 27;
        } else if (data[4] == 6) {
            this.keyVal = 2;
        } else if (data[4] == 7) {
            this.keyVal = 3;
        } else if (data[4] == 8) {
            this.keyVal = 9;
        } else if (data[4] == 9) {
            this.keyVal = 51;
        } else if (data[4] == 13) {
            this.keyVal = 23;
        } else if (data[4] == 14) {
            this.keyVal = 22;
        } else if (data[4] == 45) {
            this.keyVal = 1;
        } else if (data[4] == 46) {
            this.keyVal = 55;
        } else if (data[4] == 47) {
            this.keyVal = 242;
        } else if (data[4] == 32) {
            this.keyVal = 17;
        } else if (data[4] == 40 || data[4] == 41) {
            this.keyVal = 114;
        } else if (data[4] == 29) {
            this.keyVal = 23;
        }
        if (data[4] != 0 || (i = this.keyVal) == -1) {
            return;
        }
        this.mApp.sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i);
        this.keyVal = -1;
    }

    private void parserCanDoor2Info(byte[] data) {
        int iBIT_OFF;
        int iBIT_OFF2;
        int iBIT_OFF3;
        int iBIT_OFF4;
        int iBIT_OFF5;
        if (SysProviderOpt.createInstantProvider(this.mContext).getRecordBoolean("Sys_set_show_door_state", false)) {
            Log.e("parserCanDoor2Info", bytesToHexStringEx(data, ","));
            if (data.length < 5) {
                return;
            }
            stBasicInfo stbasicinfo = stBasicInfo;
            stbasicinfo.rightRearDoor = (data[4] >>> 1) & 1;
            stbasicinfo.leftRearDoor = (data[4] >>> 2) & 1;
            stbasicinfo.leftFrontDoor = (data[4] >>> 4) & 1;
            stbasicinfo.rightFrontDoor = (data[4] >>> 3) & 1;
            stbasicinfo.rearTrunk = data[4] & 1;
            Log.e("parserCanDoor2Info", stbasicinfo.rearTrunk + "===" + stbasicinfo.rightRearDoor + "===" + stbasicinfo.leftRearDoor + "====" + stbasicinfo.leftFrontDoor + "====" + stbasicinfo.rightFrontDoor);
            if (stbasicinfo.leftFrontDoor == 1) {
                iBIT_OFF = BaseCan.BIT_ON(0, 7);
            } else {
                iBIT_OFF = BaseCan.BIT_OFF(0, 7);
            }
            byte b = (byte) (iBIT_OFF & 255);
            if (stbasicinfo.rightFrontDoor == 1) {
                iBIT_OFF2 = BaseCan.BIT_ON(b, 6);
            } else {
                iBIT_OFF2 = BaseCan.BIT_OFF(b, 6);
            }
            byte b2 = (byte) (iBIT_OFF2 & 255);
            if (stbasicinfo.leftRearDoor == 1) {
                iBIT_OFF3 = BaseCan.BIT_ON(b2, 5);
            } else {
                iBIT_OFF3 = BaseCan.BIT_OFF(b2, 5);
            }
            byte b3 = (byte) (iBIT_OFF3 & 255);
            if (stbasicinfo.rightRearDoor == 1) {
                iBIT_OFF4 = BaseCan.BIT_ON(b3, 4);
            } else {
                iBIT_OFF4 = BaseCan.BIT_OFF(b3, 4);
            }
            byte b4 = (byte) (iBIT_OFF4 & 255);
            if (stbasicinfo.rearTrunk == 1) {
                iBIT_OFF5 = BaseCan.BIT_ON(b4, 3);
            } else {
                iBIT_OFF5 = BaseCan.BIT_OFF(b4, 3);
            }
            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, (byte) (iBIT_OFF5 & 255));
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            if (this.mbyDoorDataOld == data[4] || this.isShowDoor) {
                return;
            }
            this.mbyDoorDataOld = data[4];
            Intent intent2 = new Intent(this.mContext, (Class<?>) DoorActivity.class);
            intent2.setFlags(268435456);
            this.mContext.startActivity(intent2);
        }
    }

    private void parserCanCarInfo(byte[] data) {
        if (data.length < 7) {
            return;
        }
        stBasicInfo stbasicinfo = stBasicInfo;
        stbasicinfo.rearTrunk = (data[4] >>> 3) & 1;
        stbasicinfo.leftBelt = (data[4] >>> 2) & 1;
        stbasicinfo.frontCover = (data[4] >>> 1) & 1;
        stbasicinfo.rightBelt = data[4] & 1;
        stbasicinfo.rearWiper = (data[5] >>> 7) & 1;
        stbasicinfo.lowFuel = (data[5] >>> 5) & 1;
        stbasicinfo.parkAid = (data[6] >>> 4) & 1;
        stbasicinfo.parkRadar = (data[6] >>> 3) & 1;
        stbasicinfo.backCarState = (data[6] >>> 2) & 1;
        stbasicinfo.pGearState = (data[6] >>> 1) & 1;
        stbasicinfo.smallLampState = data[6] & 1;
        Log.e("parserCanCarInfo", stbasicinfo.leftFrontDoor + "============" + ((int) data[4]) + "======" + ((int) this.mbyDoorDataOld));
        if (this.mbyDoorDataOld != data[4]) {
            this.mbyDoorDataOld = data[4];
            Intent intent = new Intent(this.mContext, (Class<?>) DoorActivity.class);
            intent.setFlags(268435456);
            this.mContext.startActivity(intent);
        }
    }

    private void parserCanWheelInfo(byte[] data) {
        int iBIT_ON;
        if (data.length < 5) {
            return;
        }
        stBasicInfo stbasicinfo = stBasicInfo;
        stbasicinfo.isLeftWheel = ((data[4] >>> 7) & 1) == 0;
        stbasicinfo.isRearWheel = data[4] & 127;
        if (stbasicinfo.isLeftWheel) {
            iBIT_ON = stbasicinfo.isRearWheel;
        } else {
            iBIT_ON = BaseCan.BIT_ON(stbasicinfo.isRearWheel, 7);
        }
        if (this.angle != iBIT_ON) {
            this.angle = iBIT_ON;
            Log.e("parserCanWheelInfo", "angle=" + this.angle);
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            BaseCan.sendBroadcastCanDataExtra(this.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
        }
    }

    public void parserCanRadarInfo(byte[] data) {
        Log.e("parserCanRadarInfo", bytesToHexStringEx(data, ","));
        if (data.length < 13) {
            return;
        }
        if (data[5] >= 0 && data[5] <= 7) {
            this.radarArray[1] = (byte) this.currentRadar[data[5]];
        }
        if (data[6] >= 0 && data[6] <= 7) {
            this.radarArray[2] = (byte) this.currentRadar[data[6]];
        }
        if (data[7] >= 0 && data[7] <= 7) {
            this.radarArray[3] = (byte) this.currentRadar[data[7]];
        }
        if (data[8] >= 0 && data[8] <= 7) {
            this.radarArray[4] = (byte) this.currentRadar[data[8]];
        }
        if (data[9] >= 0 && data[9] <= 7) {
            this.radarArray[5] = (byte) this.currentRadar[data[9]];
        }
        if (data[10] >= 0 && data[10] <= 7) {
            this.radarArray[6] = (byte) this.currentRadar[data[10]];
        }
        if (data[11] >= 0 && data[11] <= 7) {
            this.radarArray[7] = (byte) this.currentRadar[data[11]];
        }
        if (data[12] >= 0 && data[12] <= 7) {
            this.radarArray[8] = (byte) this.currentRadar[data[12]];
        }
        if (Arrays.equals(this.radarArrayOld, this.radarArray)) {
            return;
        }
        byte[] bArr = this.radarArray;
        ArrayCopyUtil.arraycopy(bArr, 0, this.radarArrayOld, 0, bArr.length);
        EventUtils.sendBroadcastRadar(this.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, this.radarArray);
    }

    private void parserCanDoorInfo(byte[] data) {
        Log.e("parserCanDoorInfo", bytesToHexStringEx(data, ","));
        if (data.length > 4) {
            stBasicInfo stbasicinfo = stBasicInfo;
            stbasicinfo.isOneTimeMode = data[4] & 1;
            stbasicinfo.isACCState = (data[4] >>> 1) & 1;
            stbasicinfo.isHandbrake = (data[4] >>> 4) & 1;
            stbasicinfo.isBigLamp = (data[4] >>> 5) & 1;
            stbasicinfo.isLeftLamp = (data[4] >>> 6) & 1;
            stbasicinfo.isRightLamp = (data[4] >>> 7) & 1;
        }
        if (data.length > 5) {
            stBasicInfo.btnbrightness = data[5] & 255;
        }
        if (data.length > 6) {
            stBasicInfo.carSpeed = data[6] & 255;
        }
        if (data.length > 8) {
            stBasicInfo.carFpmVal = ((data[7] & 255) << 8) + (data[8] & 255);
        }
        if (data.length > 10) {
            stBasicInfo.iGear = data[10] & 255;
        }
        StringBuilder sb = new StringBuilder();
        stBasicInfo stbasicinfo2 = stBasicInfo;
        Log.e("iGear====", sb.append(stbasicinfo2.iGear).append("====").toString());
        if (data.length > 12) {
            stbasicinfo2.parkRadar = data[12] & 1;
            stbasicinfo2.parkfuzu = (data[12] >>> 1) & 1;
        }
        if (this.iGear != stbasicinfo2.iGear) {
            this.iGear = stbasicinfo2.iGear;
            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT");
            intent.putExtra("iGear", stbasicinfo2.iGear);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
        this.byRightData = 0;
        if (stbasicinfo2.isRightLamp == 1) {
            Log.i(TAG, "TurnLight Right On: ");
            this.byRightData = (byte) (this.byRightData | 128);
        } else {
            Log.i(TAG, "TurnLight Right Off: ");
        }
        if (stbasicinfo2.isLeftLamp == 1) {
            Log.i(TAG, "TurnLight Left On: ");
            this.byRightData = (byte) (this.byRightData | 64);
        } else {
            Log.i(TAG, "TurnLight Left Off: ");
        }
        BaseCan.sendBroadcastCanDataExtra(this.mContext, EventUtils.CAR_RIGHT_SIGH_EVT, EventUtils.CAR_RIGHT_SIGH_EVT_TRA, this.byRightData);
        if (this.mLandRoverYear != 29) {
            Intent intent2 = new Intent(EventUtils.ACTION_ASTL_POCHE);
            intent2.putExtra("fuzhu", stbasicinfo2.parkfuzu);
            intent2.putExtra("radar", stbasicinfo2.parkRadar);
            this.mContext.sendBroadcast(intent2);
        }
        sendSpeedInfo();
    }

    public void sendSpeedInfo() {
        stBasicInfo stbasicinfo = stBasicInfo;
        BaseCan.sendBroadcastCanDataExtra(this.mContext, "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO", "EventUtils.CAR_CAN_DATA", new byte[]{(byte) stbasicinfo.carSpeed, (byte) (stbasicinfo.carFpmVal >>> 8), (byte) (stbasicinfo.carFpmVal & 255)});
    }

    private void parserCanAirInfo(byte[] data) {
        if (data.length < 15) {
            return;
        }
        stBasicInfo stbasicinfo = stBasicInfo;
        stbasicinfo.airRearCirculation = data[4] & 3;
        stbasicinfo.airheatedwheel = (data[4] >>> 2) & 1;
        stbasicinfo.airFrontWindow = (data[4] >>> 3) & 1;
        stbasicinfo.airFrontWindowStrong = (data[4] >>> 4) & 1;
        stbasicinfo.airanio = (data[4] >>> 5) & 1;
        stbasicinfo.airLeftseat = (data[4] >>> 6) & 1;
        stbasicinfo.airRightseat = (data[4] >>> 7) & 1;
        stbasicinfo.airAuto = data[5] & 1;
        stbasicinfo.airac = (data[5] >>> 1) & 1;
        stbasicinfo.airRearAC = (data[5] >>> 2) & 1;
        stbasicinfo.airdual = (data[5] >>> 3) & 1;
        stbasicinfo.airwinmax = (data[5] >>> 4) & 1;
        stbasicinfo.airRearDefrost = (data[5] >>> 5) & 1;
        stbasicinfo.airRearAir = (data[5] >>> 6) & 1;
        stbasicinfo.airAir = (data[5] >>> 7) & 1;
        stbasicinfo.airsupplyMode = (data[6] >>> 4) & 15;
        stbasicinfo.airsupplyGrade = data[6] & 15;
        stbasicinfo.airLeftTemperature = data[7] & 255;
        stbasicinfo.airRightTemperature = data[8] & 255;
        stbasicinfo.airLeftSeatHeat = data[9] & 15;
        stbasicinfo.airRightSeatHeat = (data[9] >>> 4) & 15;
        stbasicinfo.airDoorTemp = ((data[10] >>> 7) & 1) == 1 ? (data[10] << 2) & 255 : -((data[10] << 2) & 255);
        stbasicinfo.airRearStrong = data[11] & 15;
        stbasicinfo.airRearTempSub = 15 & (data[11] >>> 4);
        stbasicinfo.airStrong = data[12] & 255;
        stbasicinfo.airPTC = data[13] & 255;
        this.mContext.sendBroadcastAsUser(new Intent(CanUtils.CAN_CAR_AIR_INFO_EVT), UserHandle.ALL);
    }

    private void parserCanVersion(byte[] data) {
        if (data == null || data.length < 5) {
            return;
        }
        try {
            String str = new String(data, 4, data.length - 5);
            Log.i(TAG, "strCanVer: " + str);
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().SetCanVer(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.ACTION_MCU_CMD_EVENT);
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        intentFilter.addAction(EventUtils.ACTION_ATSL_CAMERA_INFO);
        intentFilter.addAction(EventUtils.ACTION_ATSL_CAMERA_INFO_SHOW);
        intentFilter.addAction(EventUtils.ACTION_BOCHE_RADAR_INFO);
        intentFilter.addAction(EventUtils.ACTION_REQUEST_DASHBOARD_INFOR_EVT);
        CanApp.getInstance().registerReceiver(this, intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
            return;
        }
        if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
            byte[] bArr = new byte[byteArrayExtra.length - 1];
            ArrayCopyUtil.arraycopy(byteArrayExtra, 1, bArr, 0, byteArrayExtra.length - 1);
            Message messageObtain = Message.obtain();
            messageObtain.what = PARSER_CANBUS;
            messageObtain.obj = bArr;
            this.mHandler.sendMessage(messageObtain);
            return;
        }
        if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
            setAccSleepStatus(intent.getIntExtra("ACC_Status", 0));
            return;
        }
        if (action.equals(EventUtils.ACTION_ATSL_CAMERA_INFO_SHOW)) {
            this.isShowDoor = false;
            return;
        }
        if (action.equals(EventUtils.ACTION_ATSL_CAMERA_INFO)) {
            this.isShowDoor = true;
            return;
        }
        if (action.equals(EventUtils.ACTION_BOCHE_RADAR_INFO)) {
            SendCmdLstToCanbus(new byte[]{-1, 85, -122, 2, (byte) intent.getIntExtra("on", 0), (byte) intent.getIntExtra("info", 0)});
            return;
        }
        if (action.equals(EventUtils.ACTION_REQUEST_DASHBOARD_INFOR_EVT)) {
            Log.i(TAG, "onReceive ACTION_REQUEST_DASHBOARD_INFOR_EVT: ");
            Intent intent2 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT");
            stBasicInfo stbasicinfo = stBasicInfo;
            intent2.putExtra("iGear", stbasicinfo.iGear);
            this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
            Intent intent3 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO");
            intent3.putExtra("CrusingRange", stbasicinfo.range);
            intent3.putExtra("totalRange", stbasicinfo.totalRange);
            intent3.putExtra("avgSpeed", stbasicinfo.avgSpeed);
            intent3.putExtra("curRange", Float.parseFloat(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.curRange / 10.0f))));
            intent3.putExtra("byUnitType", 2);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            Intent intent4 = new Intent("com.szchoiceway.canbus.CanUtils.CAN_CAR_ECO_DRIVE_MODE_TO_CUSTOMERUI");
            intent4.putExtra("tripFuel", Float.parseFloat(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.avgFuel / 10.0f))));
            intent4.putExtra("fuel", Float.parseFloat(String.format(Locale.CHINESE, "%.1f", Float.valueOf(stbasicinfo.fuel / 10.0f))));
            intent4.putExtra("fuelUnit", 3);
            this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
        }
    }

    private void setAccSleepStatus(int iAccSleepStatus) {
        if (iAccSleepStatus == 1) {
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 8000L);
        } else {
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String bytesToHexStringEx(byte[] src, String splite) {
        StringBuilder sb = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }
        for (byte b : src) {
            String hexString = Integer.toHexString(b & 255);
            sb.append("0x");
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + splite);
        }
        return sb.toString();
    }

    public static void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void openRightCamera(boolean open) {
        if (open) {
            this.mLightData = BaseCan.BIT_ON(this.mLightData, 7);
        } else {
            this.mLightData = BaseCan.BIT_OFF(this.mLightData, 7);
        }
        BaseCan.sendBroadcastCanDataExtra(this.mContext, EventUtils.CAR_RIGHT_SIGH_EVT, EventUtils.CAR_RIGHT_SIGH_EVT_TRA, this.mLightData);
    }

    public void openLeftCamera(boolean open) {
        if (open) {
            this.mLightData = BaseCan.BIT_ON(this.mLightData, 6);
        } else {
            this.mLightData = BaseCan.BIT_OFF(this.mLightData, 6);
        }
        BaseCan.sendBroadcastCanDataExtra(this.mContext, EventUtils.CAR_RIGHT_SIGH_EVT, EventUtils.CAR_RIGHT_SIGH_EVT_TRA, this.mLightData);
    }
}
