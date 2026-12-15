package com.szchoiceway.canbus.GMC;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;

/* JADX INFO: loaded from: classes.dex */
public class GMCXPCan extends BaseCanNew {
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_ONESTAR_STATUS_INFO_CMD = 57;
    public static final byte CAN_OUTSIDE_TEMP_CMD = 39;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int DT_ENGINE_SPEED = 22;
    private static final String TAG = "GMCXPCan";
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_ONSTAR_INFO_EVT = 6281;
    private static final int WHAT_WHEEL_TRACK_DATA = 4153;
    AlertDialog.Builder builder;
    AlertDialog mDialog;
    private Handler mHandler;
    private ICallbackfn.Stub mModeCallback;
    private int miValidMode;
    private String sOutsideTempOld;

    public GMCXPCan(Context context) {
        super(context);
        this.miValidMode = 0;
        this.sOutsideTempOld = "";
        this.builder = null;
        this.mDialog = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.GMC.GMCXPCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                boolean z;
                int i = msg.what;
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    GMCXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == GMCXPCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    GMCXPCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    if (GMCXPCan.this.bFirstPowerOn) {
                        GMCXPCan.this.bFirstPowerOn = false;
                        GMCXPCan.this.sendQToCan((byte) 22, (byte) 0);
                        GMCXPCan.this.sendQToCan((byte) 48, (byte) 0);
                        GMCXPCan.this.sendQToCan((byte) 39, (byte) 0);
                        Log.e(GMCXPCan.TAG, "****** sendQToCan ******TEMP");
                        return;
                    }
                    return;
                }
                if (i == 4153) {
                    if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                        GMCXPCan.this.mHandler.removeMessages(4153);
                        GMCXPCan.this.mHandler.sendEmptyMessageDelayed(4153, 3000L);
                        return;
                    }
                    try {
                        if (!BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                            GMCXPCan.this.mHandler.removeMessages(4153);
                            GMCXPCan.this.mHandler.sendEmptyMessageDelayed(4153, 3000L);
                        } else {
                            GMCXPCan.this.sendQToCan((byte) 41, (byte) 0);
                            GMCXPCan.this.mHandler.removeMessages(4153);
                            GMCXPCan.this.mHandler.sendEmptyMessageDelayed(4153, 200L);
                        }
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (i != GMCXPCan.WHAT_SHOW_ONSTAR_INFO_EVT) {
                    return;
                }
                int i2 = ((byte[]) msg.obj)[3] & 255;
                Log.i(GMCXPCan.TAG, "onstarState = " + i2);
                String string = GMCXPCan.this.mContext.getString(R.string.lb_one_star_sys_off);
                if (i2 == 1) {
                    string = GMCXPCan.this.mContext.getString(R.string.lb_one_star_sys_on);
                    z = true;
                } else {
                    z = false;
                }
                if (GMCXPCan.this.mDialog != null) {
                    GMCXPCan.this.mDialog.getWindow().setType(2006);
                    GMCXPCan.this.mDialog.setCanceledOnTouchOutside(false);
                    GMCXPCan.this.mDialog.setTitle(string);
                    try {
                        if (i2 != 1) {
                            if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                BaseCanNew.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
                            }
                        } else if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                            BaseCanNew.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), GMCXPCan.this.mModeCallback);
                            BaseCanNew.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                        }
                    } catch (Exception unused) {
                    }
                    if (z) {
                        GMCXPCan.this.mDialog.show();
                    } else {
                        GMCXPCan.this.mDialog.cancel();
                    }
                }
            }
        };
        this.mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.GMC.GMCXPCan.3
            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public boolean checkIsActive() throws RemoteException {
                return false;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            }
        };
        startProcessCmdThread();
        AlertDialog.Builder builder = new AlertDialog.Builder(mApp);
        this.builder = builder;
        if (builder != null) {
            this.mDialog = builder.create();
        }
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4153, 2000L);
        Log.i(TAG, "***GMCXPCan****");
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
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            this.bAccAnimStatus = true;
            return;
        }
        this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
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

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMC.GMCXPCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    GMCXPCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.GMC.GMCXPCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                GMCXPCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(GMCXPCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanCarEngineSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 39) {
                                OnHandleCanOutSideTempCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                            } else if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                            } else {
                                if (b != 57) {
                                    return;
                                }
                                OnHandleCanOneStarStatusInfoCmd(bydata);
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(GMCXPCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 18) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 19) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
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
                                } else if (BaseCanNew.iCanCar_button == 19) {
                                    if (BaseCanNew.receive_can_key_time == 3) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCanNew.g_byKeyVal = 8;
                                    }
                                } else if (BaseCanNew.iCanCar_button == 20) {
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
                            if (BaseCanNew.mApp != null) {
                                GMCXPCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarEngineSpeedInfoCmd(byte[] bydata) {
                            GMCXPCan.this.iCarSpeed = ((bydata[4] & 65280) + (bydata[3] & 255)) / 16;
                            byte[] bArr = {(byte) GMCXPCan.this.iCarSpeed, GMCXPCan.this.byEngineSpeedH, GMCXPCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            GMCXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 64) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if ((bydata[3] & 128) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if ((bydata[3] & 16) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if ((bydata[3] & 32) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if ((bydata[3] & 8) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if ((bydata[3] & 4) > 0) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                            GMCXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanOutSideTempCmd(byte[] bydata) {
                            String strLoadTempText;
                            String str;
                            Log.i(GMCXPCan.TAG, "OnHandleCanOutSideTempCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = bydata[4] & 1;
                            int i2 = bydata[3] & 255;
                            if (i == 0) {
                                if ((bydata[4] & 2) > 0) {
                                    str = "-" + ((255 - i2) + 1) + "℃";
                                } else {
                                    str = i2 + "℃";
                                }
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, GMCXPCan.this.mbTmpUnitC);
                            } else if ((bydata[4] & 2) > 0) {
                                strLoadTempText = "-" + i2 + "°F";
                            } else {
                                strLoadTempText = i2 + "°F";
                            }
                            if (GMCXPCan.this.sOutsideTempOld.equals(strLoadTempText)) {
                                return;
                            }
                            GMCXPCan.this.sOutsideTempOld = strLoadTempText;
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            GMCXPCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & SupportMenu.USER_MASK;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON((SupportMenu.USER_MASK - BaseCanNew.m_iWheelTrackData) / EventUtils.CARTYPE_LKSS_GS300, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_LKSS_GS300;
                            }
                            if (BaseCanNew.mApp != null) {
                                BaseCanNew.sendBroadcastCanDataExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(GMCXPCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanOneStarStatusInfoCmd(byte[] bydata) {
                            Log.i(GMCXPCan.TAG, "OnHandleCanOneStarStatusInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 48, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }
}
