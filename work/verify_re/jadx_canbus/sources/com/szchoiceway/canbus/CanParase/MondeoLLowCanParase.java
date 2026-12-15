package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class MondeoLLowCanParase extends BaseCanNew implements OnCanParaseListener {
    private static final int DT_AIR_INFOR = 115;
    private static final int DT_CAR_INFOR = 114;
    private static final int DT_CAR_LIGHT = 24;
    private static final int DT_RADAR_INFOR = 66;
    private static final int DT_SPEED_INFOR = 19;
    private static final int DT_VER_INOFOR = 97;
    private static final int DT_XFY_AIR_INFOR = 85;
    private static final String TAG = "MondeoLLowCanParase";
    public static final int VW_CAN_MODE_AM1 = 4;
    public static final int VW_CAN_MODE_AM2 = 5;
    public static final int VW_CAN_MODE_AUX = 12;
    public static final int VW_CAN_MODE_CAMERA = 16;
    public static final int VW_CAN_MODE_CD = 6;
    public static final int VW_CAN_MODE_DVB = 20;
    public static final int VW_CAN_MODE_DVD = 7;
    public static final int VW_CAN_MODE_DVDC = 15;
    public static final int VW_CAN_MODE_FM1 = 1;
    public static final int VW_CAN_MODE_FM2 = 2;
    public static final int VW_CAN_MODE_FM3 = 3;
    public static final int VW_CAN_MODE_IPOD = 11;
    public static final int VW_CAN_MODE_MCARD = 14;
    public static final int VW_CAN_MODE_NAVI = 9;
    public static final int VW_CAN_MODE_OBDII = 18;
    public static final int VW_CAN_MODE_OFF = 0;
    public static final int VW_CAN_MODE_PHONE = 10;
    public static final int VW_CAN_MODE_RADIO_DISK = 32;
    public static final int VW_CAN_MODE_RADIO_USB1 = 33;
    public static final int VW_CAN_MODE_RADIO_USB2 = 34;
    public static final int VW_CAN_MODE_TPMS = 17;
    public static final int VW_CAN_MODE_TV = 8;
    public static final int VW_CAN_MODE_USB = 13;
    public static final int VW_CAN_MODE_XM = 19;
    private ByteBuffer bufAirData;
    private ByteBuffer bufCanData;
    private boolean isXFYCanBox;
    private boolean isXFYCanVerRec;
    private VWCanBoxReceiver mAirBoxModule;
    byte[] mAirData;
    private long mCarKeyTickCount;
    private byte mCarLastKey;
    private int mCarType;
    private long mCurTick;
    private int mCustomerType;
    byte mDoorState;
    private boolean mFirstTimer;
    private boolean mInAirBoxUpgradeMode;
    boolean mInBackcarMode;
    private boolean mInRightAuxMode;
    private int mLogoType;
    private SysProviderOpt mProvider;
    boolean mRadarOnOff;
    byte[] mSpeedData;
    private boolean mVWAirkeyState;
    private Handler mhandler;

    private void onRadarInforEvt(byte[] byData) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void enableBackcarMode(boolean enable) {
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    public MondeoLLowCanParase(Context context) {
        super(context);
        this.mAirData = new byte[8];
        this.bufCanData = ByteBuffer.wrap(new byte[512]);
        this.bufAirData = ByteBuffer.wrap(new byte[512]);
        this.mInRightAuxMode = false;
        this.mRadarOnOff = false;
        this.mSpeedData = new byte[3];
        this.mDoorState = (byte) 0;
        this.mInAirBoxUpgradeMode = false;
        this.mAirBoxModule = null;
        this.isXFYCanBox = false;
        this.isXFYCanVerRec = false;
        this.mCarLastKey = (byte) 0;
        this.mCarKeyTickCount = 0L;
        this.mInBackcarMode = false;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mFirstTimer = true;
        this.mCurTick = 0L;
        this.mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.MondeoLLowCanParase.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 242) {
                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    MondeoLLowCanParase.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i != 245) {
                    if (i != 247) {
                        return;
                    }
                    MondeoLLowCanParase mondeoLLowCanParase = MondeoLLowCanParase.this;
                    mondeoLLowCanParase.sendBroadcastCanKeyExtra(mondeoLLowCanParase.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", msg.arg1);
                    return;
                }
                Message messageObtainMessage = obtainMessage(245);
                byte b = (byte) (msg.arg1 & 255);
                messageObtainMessage.arg1 = b;
                if (b == 18) {
                    MondeoLLowCanParase mondeoLLowCanParase2 = MondeoLLowCanParase.this;
                    mondeoLLowCanParase2.sendBroadcastCanKeyExtra(mondeoLLowCanParase2.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                    sendMessageDelayed(messageObtainMessage, 100L);
                } else {
                    if (b != 19) {
                        return;
                    }
                    MondeoLLowCanParase mondeoLLowCanParase3 = MondeoLLowCanParase.this;
                    mondeoLLowCanParase3.sendBroadcastCanKeyExtra(mondeoLLowCanParase3.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                    sendMessageDelayed(messageObtainMessage, 100L);
                }
            }
        };
        this.mVWAirkeyState = true;
        this.mAirBoxModule = new VWCanBoxReceiver();
        if (mApp != null) {
            SysProviderOpt provider = mApp.getProvider();
            this.mProvider = provider;
            provider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, "");
            this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.registerReceiver();
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void uninCanInfor() {
        VWCanBoxReceiver vWCanBoxReceiver = this.mAirBoxModule;
        if (vWCanBoxReceiver != null) {
            vWCanBoxReceiver.unregisterReceiver();
        }
    }

    public boolean isAirBoxUpgradeMode() {
        return this.mInAirBoxUpgradeMode;
    }

    public void enableXFYCanBox(boolean enable) {
        this.isXFYCanBox = enable;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            byte b = -1;
            int iPosition = 0;
            boolean z = false;
            boolean z2 = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                byte b2 = this.bufAirData.get();
                int i = b2 & 255;
                if (i == 255) {
                    if (!z && !z2) {
                        z2 = false;
                        z = true;
                    } else if (!z && !z2) {
                        z = false;
                    } else if (!z2 && iPosition2 + 2 == this.bufAirData.position()) {
                        b = b2;
                    } else if (b < 0 && this.bufAirData.position() == iPosition2 + b + 3) {
                        iPosition = this.bufAirData.position();
                        int iLimit = this.bufAirData.limit();
                        this.bufAirData.position(iPosition2);
                        this.bufAirData.limit(iPosition);
                        int iRemaining = this.bufAirData.remaining();
                        byte[] bArr = new byte[iRemaining];
                        this.bufAirData.get(bArr, 0, iRemaining);
                        if (checkSum(bArr)) {
                            parseCmdEvt(bArr);
                        }
                        this.bufAirData.position(iPosition);
                        this.bufAirData.limit(iLimit);
                        b = -1;
                        z = false;
                        z2 = false;
                        iPosition2 = iPosition;
                    }
                } else if (i == 85 && z && !z2) {
                    iPosition2 = this.bufAirData.position();
                    z2 = true;
                } else {
                    if (!z) {
                    }
                    if (!z2) {
                    }
                    if (b < 0) {
                    }
                }
            }
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            if (this.bufAirData.remaining() < 256) {
                this.bufAirData.clear();
            }
        }
    }

    private boolean checkSum(byte[] byData) {
        if (byData != null && byData.length >= 2) {
            byte b = 0;
            for (int i = 0; i < byData.length - 1; i++) {
                b = (byte) (b + byData[i]);
            }
            if (b == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void recAirData(byte[] bydata) {
        Log.i(TAG, "recAirData: " + EventUtils.bytesToHexString(bydata));
        Log.i(TAG, "mInAirBoxUpgradeMode: " + this.mInAirBoxUpgradeMode + ", isXFYCanBox " + this.isXFYCanBox);
        if (this.isXFYCanBox) {
            recCanData(bydata);
            return;
        }
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        boolean z = true;
        if (bydata[1] != 85 || bydata.length < 11) {
            if (bydata[1] != 97 || bydata.length < 10 || this.isXFYCanVerRec) {
                return;
            }
            this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
            this.isXFYCanVerRec = true;
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 6) {
                z = false;
                break;
            } else if (bydata[i + 3] != this.mAirData[i]) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            Log.i("recAirData", "recAirData:1 " + EventUtils.bytesToHexString(bydata));
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 8);
            parseCytAir(this.mAirData);
        }
    }

    private void parseCytAir(byte[] bydata) {
        String string;
        String string2;
        Log.i(TAG, "OnHandleCYTCarAirInfo: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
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
        if (this.mCarType == 68) {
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
        this.mCarAirState.byLeftColdLevel = (bydata[3] & 12) >> 2;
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
        if (this.mCarType == 133) {
            this.mCarAirState.bDualHide = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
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
        if ((bydata[4] & 8) > 0) {
            this.mCarAirState.bOutCircleOn = true;
        } else {
            this.mCarAirState.bOutCircleOn = false;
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
            this.mCarAirState.bSmallAutoOn = false;
            this.mCarAirState.bFunDirectHead = false;
            this.mCarAirState.bFunDirectLevel = false;
            this.mCarAirState.bFunDirectFoot = false;
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        if (this.mBaseHandler != null) {
            this.mBaseHandler.sendEmptyMessage(4096);
        }
    }

    private void parseCmdEvt(byte[] byData) {
        if (byData.length < 2) {
            return;
        }
        int i = byData[0] & 255;
        if (i == 0) {
            if (byData.length >= 6) {
                try {
                    if (mApp != null && mApp.getEvtService() != null && !mApp.getEvtService().IsBackCarConneted()) {
                        if ((byData[2] & 128 & 255) > 0) {
                            if (!this.mInRightAuxMode) {
                                this.mInRightAuxMode = true;
                                this.mhandler.removeMessages(242);
                                Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) byData[2]);
                                this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        } else if (this.mInRightAuxMode) {
                            this.mInRightAuxMode = false;
                            this.mhandler.removeMessages(242);
                            int i2 = this.mCarType;
                            if (i2 == 7 || i2 == 7) {
                                this.mhandler.sendEmptyMessageDelayed(242, 0L);
                            } else {
                                this.mhandler.sendEmptyMessageDelayed(242, 2000L);
                            }
                        }
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] bArr = {byData[4], byData[5], byData[6]};
                Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                return;
            }
            return;
        }
        if (i == 21) {
            if (byData.length >= 12) {
                byte[] bArr2 = new byte[9];
                ArrayCopyUtil.arraycopy(byData, 2, bArr2, 0, 9);
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr2);
                return;
            }
            return;
        }
        if (i != 41) {
            switch (i) {
                case 32:
                    if (byData.length > 2) {
                        Intent intent3 = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
                        intent3.putExtra(EventUtils.CAR_DOOR_DATA, byData[2]);
                        this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                    }
                    break;
                case 33:
                    if (byData.length >= 3) {
                        onCanKeyEvent((byte) (byData[2] & 255));
                    }
                    break;
                case 34:
                    if (byData.length >= 4) {
                        String str = "" + ((int) byData[2]) + "-" + ((int) byData[3]);
                        if (mApp != null && mApp.getEvtService() != null) {
                            try {
                                mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                                return;
                            }
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", byData[2] & 255);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x0274  */
    /* JADX WARN: Code duplicated, block: B:147:0x0276  */
    /* JADX WARN: Code duplicated, block: B:151:0x027c  */
    /* JADX WARN: Code duplicated, block: B:158:0x029e  */
    /* JADX WARN: Code duplicated, block: B:179:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    protected void onCanKeyEvent(byte key) {
        int i;
        byte b;
        int i2 = key & 255;
        if (i2 != 0) {
            this.mCarLastKey = (byte) 0;
            this.mhandler.removeMessages(245);
        }
        int i3 = 3;
        switch (i2) {
            case 0:
                byte b2 = this.mCarLastKey;
                if (b2 == 18) {
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                    break;
                } else if (b2 == 19) {
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                    break;
                } else if (SystemClock.elapsedRealtime() - this.mCarKeyTickCount < 950 && this.mCarLastKey != 0) {
                    this.mhandler.removeMessages(247);
                    byte b3 = this.mCarLastKey;
                    if (b3 == 1) {
                        i = 3;
                        b = 0;
                    } else if (b3 == 2) {
                        i = 2;
                        b = 0;
                    } else if (b3 == 3) {
                        i = 3;
                        b = 0;
                    } else if (b3 == 4) {
                        i = 2;
                        b = 0;
                    } else {
                        if (b3 == 6) {
                            try {
                                if (mApp != null && mApp.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                                    try {
                                        EventUtils.sendKeyEventBroadcast(this.mContext, 22);
                                    } catch (RemoteException e) {
                                        e = e;
                                        i = 0;
                                        e.printStackTrace();
                                        b = 0;
                                        this.mCarLastKey = b;
                                        if (i != 0) {
                                            Message messageObtainMessage = this.mhandler.obtainMessage(247);
                                            messageObtainMessage.arg1 = i;
                                            this.mhandler.sendMessage(messageObtainMessage);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i = 2;
                            } catch (RemoteException e2) {
                                e = e2;
                                i = 2;
                            }
                            break;
                        } else if (b3 == 7) {
                            try {
                                if (mApp != null && mApp.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                                    try {
                                        EventUtils.sendKeyEventBroadcast(this.mContext, 23);
                                    } catch (RemoteException e3) {
                                        e = e3;
                                        i = 0;
                                        e.printStackTrace();
                                        b = 0;
                                        this.mCarLastKey = b;
                                        if (i != 0) {
                                            Message messageObtainMessage2 = this.mhandler.obtainMessage(247);
                                            messageObtainMessage2.arg1 = i;
                                            this.mhandler.sendMessage(messageObtainMessage2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i = 3;
                            } catch (RemoteException e4) {
                                e = e4;
                                i = 3;
                            }
                            break;
                        } else if (b3 == 13) {
                            b = 0;
                            i = 22;
                        } else if (b3 == 14) {
                            b = 0;
                            i = 23;
                        } else if (b3 == 33) {
                            i = 9;
                        } else if (b3 != 34) {
                            switch (b3) {
                                case 16:
                                    b = 0;
                                    i = 36;
                                    break;
                                case 17:
                                    i = 37;
                                    break;
                                case 18:
                                    i = 38;
                                    break;
                                case 19:
                                    i = 39;
                                    break;
                                case 20:
                                    i = 40;
                                    break;
                                case 21:
                                    i = 41;
                                    break;
                                case 22:
                                    i = 42;
                                    break;
                                case 23:
                                    b = 0;
                                    i = 43;
                                    break;
                                case 24:
                                    b = 0;
                                    i = 44;
                                    break;
                                case 25:
                                    b = 0;
                                    i = 45;
                                    break;
                                case 26:
                                    b = 0;
                                    i = -74;
                                    break;
                                case 27:
                                    b = 0;
                                    i = -73;
                                    break;
                                default:
                                    b = 0;
                                    i = 0;
                                    break;
                            }
                        } else {
                            b = 0;
                            i = 23;
                        }
                        b = 0;
                    }
                    this.mCarLastKey = b;
                    if (i != 0) {
                        Message messageObtainMessage3 = this.mhandler.obtainMessage(247);
                        messageObtainMessage3.arg1 = i;
                        this.mhandler.sendMessage(messageObtainMessage3);
                    }
                }
                break;
            case 1:
                if (i3 != 0) {
                    Message messageObtainMessage4 = this.mhandler.obtainMessage(247);
                    messageObtainMessage4.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage4, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 2:
                i3 = 2;
                if (i3 != 0) {
                    Message messageObtainMessage5 = this.mhandler.obtainMessage(247);
                    messageObtainMessage5.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage5, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 3:
                Log.i(TAG, "left+");
                if (i3 != 0) {
                    Message messageObtainMessage6 = this.mhandler.obtainMessage(247);
                    messageObtainMessage6.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage6, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 4:
                Log.i(TAG, "right+");
                i3 = 2;
                if (i3 != 0) {
                    Message messageObtainMessage7 = this.mhandler.obtainMessage(247);
                    messageObtainMessage7.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage7, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 5:
            case 11:
            case 12:
            case 15:
            default:
                i3 = 0;
                if (i3 != 0) {
                    Message messageObtainMessage8 = this.mhandler.obtainMessage(247);
                    messageObtainMessage8.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage8, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 6:
                Log.i(TAG, "Seek+");
                try {
                    if (mApp != null && mApp.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                        try {
                            EventUtils.sendKeyEventBroadcast(this.mContext, 22);
                            Log.i(TAG, "Seek+ EventUtils.MCU_KEY_HANGUP");
                        } catch (RemoteException e5) {
                            e = e5;
                            i3 = 0;
                            e.printStackTrace();
                            if (i3 != 0) {
                                Message messageObtainMessage9 = this.mhandler.obtainMessage(247);
                                messageObtainMessage9.arg1 = i3;
                                this.mhandler.sendMessageDelayed(messageObtainMessage9, 1000L);
                            }
                            this.mCarLastKey = (byte) i2;
                            this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                            return;
                        }
                    } else {
                        i3 = 7;
                        if (i3 != 0) {
                            Message messageObtainMessage10 = this.mhandler.obtainMessage(247);
                            messageObtainMessage10.arg1 = i3;
                            this.mhandler.sendMessageDelayed(messageObtainMessage10, 1000L);
                        }
                        this.mCarLastKey = (byte) i2;
                        this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                    }
                } catch (RemoteException e6) {
                    e = e6;
                    i3 = 7;
                }
                break;
            case 7:
                Log.i(TAG, "Seek-");
                try {
                    if (mApp != null && mApp.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                        try {
                            EventUtils.sendKeyEventBroadcast(this.mContext, 23);
                            Log.i(TAG, "Seek- EventUtils.MCU_KEY_TALK");
                        } catch (RemoteException e7) {
                            e = e7;
                            i3 = 0;
                            e.printStackTrace();
                            if (i3 != 0) {
                                Message messageObtainMessage11 = this.mhandler.obtainMessage(247);
                                messageObtainMessage11.arg1 = i3;
                                this.mhandler.sendMessageDelayed(messageObtainMessage11, 1000L);
                            }
                            this.mCarLastKey = (byte) i2;
                            this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                            return;
                        }
                    } else {
                        i3 = 8;
                        if (i3 != 0) {
                            Message messageObtainMessage12 = this.mhandler.obtainMessage(247);
                            messageObtainMessage12.arg1 = i3;
                            this.mhandler.sendMessageDelayed(messageObtainMessage12, 1000L);
                        }
                        this.mCarLastKey = (byte) i2;
                        this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                    }
                } catch (RemoteException e8) {
                    e = e8;
                    i3 = 8;
                }
                break;
            case 8:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                break;
            case 9:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 51);
                break;
            case 10:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 73);
                break;
            case 13:
                i3 = 23;
                if (i3 != 0) {
                    Message messageObtainMessage13 = this.mhandler.obtainMessage(247);
                    messageObtainMessage13.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage13, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 14:
                i3 = 22;
                if (i3 != 0) {
                    Message messageObtainMessage14 = this.mhandler.obtainMessage(247);
                    messageObtainMessage14.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage14, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 16:
                i3 = 36;
                if (i3 != 0) {
                    Message messageObtainMessage15 = this.mhandler.obtainMessage(247);
                    messageObtainMessage15.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage15, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 17:
                i3 = 64;
                if (i3 != 0) {
                    Message messageObtainMessage16 = this.mhandler.obtainMessage(247);
                    messageObtainMessage16.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage16, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 18:
                i3 = 65;
                if (i3 != 0) {
                    Message messageObtainMessage17 = this.mhandler.obtainMessage(247);
                    messageObtainMessage17.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage17, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 19:
                i3 = 66;
                if (i3 != 0) {
                    Message messageObtainMessage18 = this.mhandler.obtainMessage(247);
                    messageObtainMessage18.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage18, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 20:
                i3 = 67;
                if (i3 != 0) {
                    Message messageObtainMessage19 = this.mhandler.obtainMessage(247);
                    messageObtainMessage19.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage19, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 21:
                i3 = 68;
                if (i3 != 0) {
                    Message messageObtainMessage110 = this.mhandler.obtainMessage(247);
                    messageObtainMessage110.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage110, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 22:
                i3 = 69;
                if (i3 != 0) {
                    Message messageObtainMessage111 = this.mhandler.obtainMessage(247);
                    messageObtainMessage111.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage111, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 23:
                i3 = 43;
                if (i3 != 0) {
                    Message messageObtainMessage112 = this.mhandler.obtainMessage(247);
                    messageObtainMessage112.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage112, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 24:
                i3 = 44;
                if (i3 != 0) {
                    Message messageObtainMessage113 = this.mhandler.obtainMessage(247);
                    messageObtainMessage113.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage113, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 25:
                i3 = 45;
                if (i3 != 0) {
                    Message messageObtainMessage114 = this.mhandler.obtainMessage(247);
                    messageObtainMessage114.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage114, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 26:
                i3 = -74;
                if (i3 != 0) {
                    Message messageObtainMessage115 = this.mhandler.obtainMessage(247);
                    messageObtainMessage115.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage115, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 27:
                i3 = -73;
                if (i3 != 0) {
                    Message messageObtainMessage116 = this.mhandler.obtainMessage(247);
                    messageObtainMessage116.arg1 = i3;
                    this.mhandler.sendMessageDelayed(messageObtainMessage116, 1000L);
                }
                this.mCarLastKey = (byte) i2;
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 28:
                postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                break;
            case 29:
                postRunModeActivity(EventUtils.eSrcMode.SRC_BT.getIntValue());
                break;
            case 30:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                this.mCarLastKey = (byte) 19;
                Message messageObtainMessage20 = this.mhandler.obtainMessage(245);
                messageObtainMessage20.arg1 = this.mCarLastKey;
                this.mhandler.removeMessages(245);
                this.mhandler.sendMessageDelayed(messageObtainMessage20, 400L);
                Log.i(TAG, "0x1F- MCU_KEY_VOL_SUB");
                break;
            case 31:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                this.mCarLastKey = (byte) 18;
                Message messageObtainMessage21 = this.mhandler.obtainMessage(245);
                messageObtainMessage21.arg1 = this.mCarLastKey;
                this.mhandler.removeMessages(245);
                this.mhandler.sendMessageDelayed(messageObtainMessage21, 400L);
                Log.i(TAG, "0x1F- MCU_KEY_VOL_ADD");
                break;
            case 32:
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                break;
        }
    }

    private void onVerInforEvt(byte[] byData) {
        if (this.isXFYCanVerRec) {
            return;
        }
        this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("New 20%02d.%02d.%02d v1.%02d", Integer.valueOf(byData[3] & 255), Integer.valueOf(byData[4] & 255), Integer.valueOf(byData[5] & 255), Integer.valueOf(byData[6] & 255)));
        this.isXFYCanVerRec = true;
    }

    private void onXFYCarAirInforEvt(byte[] byData) {
        boolean z;
        if (byData == null || byData.length < 10) {
            return;
        }
        int i = 0;
        while (true) {
            z = true;
            if (i >= 6) {
                z = false;
                break;
            } else {
                if (byData[i + 2] != this.mAirData[i]) {
                    if (i == 5) {
                        break;
                    } else {
                        break;
                    }
                }
                i++;
            }
        }
        if (z) {
            this.mFirstTimer = false;
            ArrayCopyUtil.arraycopy(byData, 2, this.mAirData, 0, 7);
            EventUtils.sendAirInfoBroadcast(this.mContext, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
        }
    }

    private void onCarInforEvt(byte[] byData) {
        byte b;
        int i;
        int i2;
        if (byData.length >= 16) {
            Log.i("onCarInforEvt", EventUtils.bytesToHexString(byData));
            this.mSpeedData[0] = (byte) (byData[3] & 255);
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
            intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            byte b2 = byData[4];
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 != 6) {
                                if (b2 != 8) {
                                    if (b2 == 9 && SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                                        this.mCurTick = SystemClock.elapsedRealtime();
                                    }
                                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                                    sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                                    this.mCurTick = SystemClock.elapsedRealtime();
                                }
                            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                this.mCurTick = SystemClock.elapsedRealtime();
                            }
                        } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                            this.mCurTick = SystemClock.elapsedRealtime();
                        }
                    } else if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                    sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                    this.mCurTick = SystemClock.elapsedRealtime();
                }
            } else if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                this.mCurTick = SystemClock.elapsedRealtime();
            }
            if ((byData[6] & 255) == 0 && (byData[7] & 255) == 0) {
                b = 0;
            } else {
                if ((byData[6] & 255) != 0) {
                    byte b3 = byData[6];
                    b = (byte) (((byte) ((((b3 & 255) <= 120 ? b3 : (byte) 120) & 255) / 3)) | 128);
                } else {
                    byte b4 = byData[7];
                    b = (byte) (((b4 & 255) <= 120 ? b4 : (byte) 120) / 3);
                }
            }
            Log.i("onCarInforEvt", "wheel = " + ((int) b));
            try {
                if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().IsBackCarConneted()) {
                    sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", b);
                }
                while (true) {
                    if (i >= 8) {
                        i2 = 0;
                        break;
                    }
                    int i3 = i + 8;
                    if ((byData[i3] & 255) > 0 && (byData[i3] & 255) < 255) {
                        i2 = 1;
                        break;
                    }
                    i++;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            i = 0;
            byte[] bArr = {(byte) i2, byData[12], byData[13], byData[14], byData[15], byData[8], byData[9], byData[10], byData[11]};
            try {
                if (mApp == null || mApp.getEvtService() == null || !mApp.getEvtService().IsBackCarConneted()) {
                    return;
                }
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void onAirInforEvt(byte[] byData) {
        Log.i("onAirInforEvt", "" + EventUtils.bytesToHexString(byData));
        SysProviderOpt sysProviderOpt = this.mProvider;
        boolean recordBoolean = sysProviderOpt != null ? sysProviderOpt.getRecordBoolean(SysProviderOpt.SET_DOOR_TIP_KEY, true) : true;
        if (byData.length < 10 || !recordBoolean) {
            return;
        }
        byte b = (byData[9] & 64) > 0 ? (byte) 16 : (byte) 0;
        if ((byData[9] & 128) > 0) {
            b = (byte) (b | 8);
        }
        if ((byData[9] & 32) > 0) {
            b = (byte) (b | 4);
        }
        if ((byData[9] & 16) > 0) {
            b = (byte) (b | 2);
        }
        if ((byData[9] & 8) > 0) {
            b = (byte) (b | 1);
        }
        if ((byData[9] & 4) > 0) {
            b = (byte) (b | 32);
        }
        if (this.mDoorState != b) {
            this.mDoorState = b;
            Intent intent = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
            intent.putExtra(EventUtils.CAR_DOOR_DATA, b);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private void onCarSpeedEvt(byte[] byData) {
        if (byData.length < 12) {
            return;
        }
        byte[] bArr = this.mSpeedData;
        bArr[1] = byData[10];
        bArr[2] = byData[11];
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", this.mSpeedData);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void onCarLightEvt(byte[] byData) {
        Log.i("onCarLightEvt", "" + EventUtils.bytesToHexString(byData));
        if (byData.length < 10) {
            return;
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().IsBackCarConneted()) {
                if ((byData[3] & 128) > 0) {
                    if (!this.mInRightAuxMode) {
                        this.mInRightAuxMode = true;
                        this.mhandler.removeMessages(242);
                        Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                        intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) byData[3]);
                        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    }
                } else if (this.mInRightAuxMode) {
                    this.mInRightAuxMode = false;
                    this.mhandler.removeMessages(242);
                    Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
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

    public void sendVWCanData(byte[] bydata) {
        byte[] bArr;
        int length = bydata.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = -86;
        bArr2[1] = 85;
        bArr2[2] = (byte) (bydata.length - 1);
        byte b = bArr2[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr2[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr2[length - 1] = (byte) ((b & 255) - 1);
        if (this.isXFYCanBox) {
            int i2 = length + 1;
            bArr = new byte[i2];
            bArr[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, i2);
        } else {
            int i3 = length + 2;
            bArr = new byte[i3];
            bArr[0] = 13;
            bArr[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, i3);
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private class VWCanBoxReceiver extends BroadcastReceiver {
        private boolean register;

        private VWCanBoxReceiver() {
            this.register = false;
        }

        public void registerReceiver() {
            if (this.register) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ATADATA);
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
            this.register = true;
            if (MondeoLLowCanParase.this.mContext != null) {
                MondeoLLowCanParase.this.mContext.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (MondeoLLowCanParase.this.mContext != null) {
                    MondeoLLowCanParase.this.mContext.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                MondeoLLowCanParase.this.recAirData(bArr);
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr2 = new byte[byteArrayExtra2.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra2, 0, bArr2, 0, byteArrayExtra2.length - 1);
                MondeoLLowCanParase.this.recCanData(bArr2);
            }
        }
    }

    public void postRunModeActivity(int mode) {
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        if (this.mContext != null) {
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendAirBoxData(byte[] data) {
        byte[] bArr = new byte[data.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(data, 0, bArr, 1, data.length);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().sendCanbusUpgradeData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public int getAirLayoutId() {
        return this.mCarType == 133 ? R.layout.edgellow_activity_air_main : R.layout.mondeollow_activity_air_main;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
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
                int i = this.mCarType;
                if (i == 68 || i == 133) {
                    sendVWAirKey(9);
                } else {
                    sendVWAirKey(11);
                }
                break;
            case 6:
                int i2 = this.mCarType;
                if (i2 == 68 || i2 == 133) {
                    sendVWAirKey(10);
                } else {
                    sendVWAirKey(12);
                }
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
                sendVWAirKey(8);
                break;
            case 12:
                sendVWAirKey(35);
                break;
            case 15:
                sendVWAirKey(38);
                break;
            case 16:
                sendVWAirKey(4);
                break;
            case 17:
                sendVWAirKey(45);
                break;
            case 18:
                sendVWAirKey(13);
                break;
            case 19:
                sendVWAirKey(46);
                break;
            case 20:
                sendVWAirKey(14);
                break;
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
    }

    void sendVWAirKey(int key) {
        if (Build.VERSION.SDK_INT >= 25) {
            sendMondeoLLowAirKey(key);
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendMondeoLLowAirKey(int key) {
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().isCanUpgradeMode()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        boolean z = this.mVWAirkeyState;
        bArr[4] = (byte) (z ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        int i = this.mCarType;
        if (i == 68 || i == 133) {
            bArr[6] = 19;
        } else {
            bArr[6] = 19;
        }
        bArr[7] = -86;
        this.mVWAirkeyState = !z;
        if (mApp != null && mApp.getEvtService() != null) {
            try {
                mApp.getEvtService().sendCanbusData(bArr);
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                mApp.getEvtService().sendCanbusData(bArr);
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                mApp.getEvtService().sendCanbusData(bArr);
            } catch (RemoteException e4) {
                e4.printStackTrace();
            }
        }
        Log.i("sendMondeoLLowAirKey", "" + EventUtils.bytesToHexString(bArr));
    }
}
