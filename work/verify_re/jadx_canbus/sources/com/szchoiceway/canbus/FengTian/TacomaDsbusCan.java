package com.szchoiceway.canbus.FengTian;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class TacomaDsbusCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 41;
    private static final String TAG = "TacomaDsbusCan";
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private Handler mHandler;
    protected Handler mProcessHandler;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static byte[] mAirDataold = new byte[11];
    private static byte[] mAirDataoldWithRear = new byte[20];

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return R.layout.activity_main_tacoma_xp_siyi_lo;
    }

    public TacomaDsbusCan(Context context) {
        super(context);
        this.mProcessHandler = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.TacomaDsbusCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TacomaDsbusCan.this.refreshAirUI();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    TacomaDsbusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == TacomaDsbusCan.WHAT_SEND_CAN_SYS_TIME_EVT && TacomaDsbusCan.this.bFirstPowerOn) {
                    TacomaDsbusCan.this.bFirstPowerOn = false;
                    TacomaDsbusCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 1, 0};
                    if (TacomaDsbusCan.this.mCarType == 277) {
                        if (TacomaDsbusCan.this.mCarYear == 1) {
                            bArr[2] = 0;
                        } else {
                            bArr[2] = 1;
                        }
                    }
                    TacomaDsbusCan.this.SendCmdLstToCanbus(bArr);
                    TacomaDsbusCan.this.sendQToCan((byte) 48, (byte) 0);
                    SystemClock.sleep(5L);
                    TacomaDsbusCan.this.sendQToCan((byte) 41, (byte) 0);
                }
            }
        };
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            this.bAccAnimStatus = true;
            this.mHandler.removeMessages(WHAT_SEND_CAN_SYS_TIME_EVT);
            this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3000L);
            return;
        }
        this.bAccAnimStatus = false;
        mbyDoorData = (byte) 0;
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        View viewFindViewById = this.mCarAirView.findViewById(R.id.btnWheelHot);
        View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftSeatHot);
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnLeftSeatCold);
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightSeatHot);
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.btnRightSeatCold);
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
        boolean recordBoolean2 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
        boolean recordBoolean3 = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(recordBoolean ? 0 : 4);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(recordBoolean3 ? 0 : 8);
        }
        View viewFindViewById6 = this.mCarAirView.findViewById(R.id.vwLeftSeatHot);
        View viewFindViewById7 = this.mCarAirView.findViewById(R.id.vwLeftSeatCold);
        View viewFindViewById8 = this.mCarAirView.findViewById(R.id.vwRightSeatHot);
        View viewFindViewById9 = this.mCarAirView.findViewById(R.id.vwRightSeatCold);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(recordBoolean2 ? 0 : 8);
        }
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(recordBoolean3 ? 0 : 8);
        }
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(recordBoolean3 ? 0 : 8);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
        Log.i(TAG, "onStartActivity = " + iMode);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***TACOMA DSBUS processCmd***: " + EventUtils.bytesToHexString(byData));
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        Log.i(TAG, "v.getId() key =" + key);
        byte[] bArr = {-58, 2, -84, 0};
        if (key == 8) {
            bArr[3] = 2;
        } else if (key == 9) {
            bArr[3] = 4;
        } else if (key == 12) {
            bArr[3] = 3;
        } else if (key == 21) {
            bArr[3] = 7;
        } else if (key == 15) {
            bArr[3] = 5;
        } else if (key != 16) {
            switch (key) {
                case 0:
                    bArr[3] = 1;
                    break;
                case 1:
                    bArr[3] = 40;
                    break;
                case 2:
                    bArr[3] = 39;
                    break;
                case 3:
                    bArr[3] = 36;
                    break;
                case 4:
                    bArr[3] = 35;
                    break;
                case 5:
                    bArr[3] = 38;
                    break;
                case 6:
                    bArr[3] = 37;
                    break;
            }
        } else {
            bArr[3] = 6;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.TacomaDsbusCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TacomaDsbusCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.TacomaDsbusCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TacomaDsbusCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TacomaDsbusCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            if (bydata[1] != 41) {
                                return;
                            }
                            OnHandleCanAirCmd(bydata);
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(TacomaDsbusCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            Log.e(TacomaDsbusCan.TAG, "OnHandleCanAirCmd: bydata.length = " + bydata.length);
                            if ((bydata[3] & 128) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if (TacomaDsbusCan.this.mCarType == 277 && TacomaDsbusCan.this.mCarYear == 1) {
                                TacomaDsbusCan.this.mCarAirState.bSmallAutoHide = true;
                                TacomaDsbusCan.this.mCarAirState.bDualHide = true;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            TacomaDsbusCan.this.mCarAirState.byFunStrength = bydata[4] & 7;
                            TacomaDsbusCan.this.mCarAirState.byMaxFunStrengthStall = 4;
                            setCanAirTempInfo(bydata[5] & 255, bydata[6] & 255);
                            if ((bydata[7] & 128) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[7] & 64) > 0) {
                                TacomaDsbusCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TacomaDsbusCan.this.mCarAirState.bRearOn = false;
                            }
                            TacomaDsbusCan.this.mHandler.sendEmptyMessage(4096);
                            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TacomaDsbusCan.this.mCarAirState);
                            TacomaDsbusCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void setCanAirTempInfo(int iLeft, int iRight) {
                            String string;
                            String string2;
                            if (iLeft == 0) {
                                string = TacomaDsbusCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 255) {
                                string = TacomaDsbusCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (iLeft < 1 || iLeft > 254) ? "" : (((double) iLeft) * 0.5d) + "°C";
                            }
                            String strLoadTempText = EventUtils.LoadTempText(TacomaDsbusCan.this.mContext, string, TacomaDsbusCan.this.mbTmpUnitC);
                            if (!TacomaDsbusCan.this.mCarAirState.bAirOn) {
                                strLoadTempText = "";
                            }
                            TacomaDsbusCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight == 0) {
                                string2 = TacomaDsbusCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iRight == 255) {
                                string2 = TacomaDsbusCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (iRight < 1 || iRight > 254) ? "" : (((double) iRight) * 0.5d) + "°C";
                            }
                            TacomaDsbusCan.this.mCarAirState.m_byRighTemp = TacomaDsbusCan.this.mCarAirState.bAirOn ? EventUtils.LoadTempText(TacomaDsbusCan.this.mContext, string2, TacomaDsbusCan.this.mbTmpUnitC) : "";
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void SendCmdLstToCanbus(byte[] czData) {
        SendCmdLstToCanbus(czData, false);
    }

    public void SendCmdLstToCanbus(byte[] czData, boolean mIsWXSP) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        if (mIsWXSP) {
            bArr = new byte[length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
        } else {
            bArr = new byte[length + 1];
            bArr[0] = 48;
            ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
        }
        try {
            if (mApp == null || mApp.getEvtService() == null || bArr == null) {
                return;
            }
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
            mApp.getEvtService().sendCanbusData(bArr);
            mApp.setOutputData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 1, 41};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void OnStartActivity() {
        Log.i(TAG, "OnStartActivity mCarType = " + this.mCarType + ", mLogoType = " + this.mLogoType);
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.TOYOTA_CAR_CLASS_NAME);
    }
}
