package com.szchoiceway.canbus.CanParase;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.nio.ByteBuffer;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class FordCanParase implements OnCanParaseListener {
    public static final int HANDLER_RADAR_DATA = 248;
    public static byte SLS_AM1 = 0;
    public static byte SLS_AM2 = 1;
    public static byte SLS_BT = 0;
    public static byte SLS_CD = 5;
    public static byte SLS_FM1 = 2;
    public static byte SLS_FM2 = 3;
    public static byte SLS_FM3 = 4;
    public static byte SLS_MOVIE = 7;
    public static byte SLS_MUSIC = 6;
    public static byte SLS_OTHER = 9;
    private static final String TAG = "FordCanParase";
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_SEND_RTC_TIMER = 20481;
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    public static final String ZXW_SHOW_DOOR_PASSWORD_EVT = "com.szchoiceway.ZXW_SHOW_DOOR_PASSWORD_EVT";
    private static CanApp mApp;
    public static byte mbyDoorData;
    private VWCanBoxReceiver mAirBoxModule;
    public AuthorMsg mAuthorMsg;
    private int mCarType;
    private int mCustomerType;
    private boolean mF150AmpOn;
    public HeadlightMsg mHeadlightMsg;
    public HeadlightMsg_2 mHeadlightMsg2;
    public HeadlightMsg_3 mHeadlightMsg3;
    private int mLogoType;
    public PlugInRadar mPlugInRadar;
    private SysProviderOpt mProvider;
    private boolean mSpecialEdition;
    private Context mSrv;
    protected boolean mbExitRecThread = false;
    protected Handler mProcessHandler = null;
    private ByteBuffer bufAirData = ByteBuffer.wrap(new byte[512]);
    private boolean mInRightAuxMode = false;
    byte[] mAirData = new byte[9];
    byte[] mAirDataold = new byte[9];
    private byte mCarLastKey = 0;
    private long mCarKeyTickCount = 0;
    boolean mInBackcarMode = false;
    private boolean isShowRadar = false;
    private boolean mInAirBoxUpgradeMode = false;
    private int mRightLightOff = 0;
    private int iAirDataNum = 0;
    private int iDriveModeOld = -1;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.FordCanParase.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 242) {
                if (FordCanParase.this.mSrv != null) {
                    Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                    intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    FordCanParase.this.mSrv.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                return;
            }
            if (i == 245) {
                Message messageObtainMessage = obtainMessage(245);
                byte b = (byte) (msg.arg1 & 255);
                messageObtainMessage.arg1 = b;
                if (b == 18) {
                    Log.i(FordCanParase.TAG, "EventUtils.MCU_KEY_VOL_ADD");
                    FordCanParase.sendBroadcastCanKeyExtra(FordCanParase.this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                    sendMessageDelayed(messageObtainMessage, 900L);
                    return;
                } else {
                    if (b != 19) {
                        return;
                    }
                    Log.i(FordCanParase.TAG, "EventUtils.MCU_KEY_VOL_SUB");
                    FordCanParase.sendBroadcastCanKeyExtra(FordCanParase.this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                    sendMessageDelayed(messageObtainMessage, 900L);
                    return;
                }
            }
            if (i == 4146) {
                if (FordCanParase.this.mSrv != null) {
                    Intent intent2 = new Intent(EventUtils.MCU_CAR_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, FordCanParase.mbyDoorData);
                    FordCanParase.this.mSrv.sendBroadcastAsUser(intent2, UserHandle.ALL);
                }
                FordCanParase.this.mhandler.removeMessages(4146);
                FordCanParase.this.mhandler.sendEmptyMessageDelayed(4146, 2000L);
                return;
            }
            if (i == FordCanParase.WHAT_SEND_RTC_TIMER) {
                if (FordCanParase.this.mCarType == 90 || FordCanParase.this.mCarType == 91 || FordCanParase.this.mCarType == 184 || FordCanParase.this.mCarType == 185 || FordCanParase.this.mCarType == 289) {
                    FordCanParase.this.sendRTCTimer();
                    sendEmptyMessageDelayed(FordCanParase.WHAT_SEND_RTC_TIMER, 5000L);
                    return;
                }
                return;
            }
            if (i == 247) {
                try {
                    if (FordCanParase.mApp == null || FordCanParase.mApp.getEvtService() == null) {
                        return;
                    }
                    FordCanParase.mApp.getEvtService().notifyModeKeyEvt(msg.arg1);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (i != 248) {
                return;
            }
            if ((FordCanParase.this.mCarType != 52 && FordCanParase.this.mCarType != 1240) || FordCanParase.mApp == null || FordCanParase.mApp.getEvtService() == null) {
                return;
            }
            try {
                if (FordCanParase.mApp.getEvtService().IsBackCarConneted() || FordCanParase.this.mPlugInRadar == null) {
                    return;
                }
                FordCanParase.this.mPlugInRadar.setRadarData((byte[]) msg.obj);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    };
    private boolean mFirstTimer = true;
    private boolean isXFYCanVerRec = false;

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void refreshCanInfor() {
    }

    public FordCanParase(Context srv) {
        this.mSrv = null;
        this.mAirBoxModule = null;
        this.mSpecialEdition = false;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mHeadlightMsg = null;
        this.mHeadlightMsg2 = null;
        this.mHeadlightMsg3 = null;
        this.mAuthorMsg = null;
        this.mPlugInRadar = null;
        this.mF150AmpOn = false;
        this.mSrv = srv;
        mApp = (CanApp) srv.getApplicationContext();
        this.mHeadlightMsg = new HeadlightMsg(this.mSrv);
        this.mHeadlightMsg2 = new HeadlightMsg_2(this.mSrv);
        this.mHeadlightMsg3 = new HeadlightMsg_3(this.mSrv);
        this.mAuthorMsg = new AuthorMsg(this.mSrv);
        this.mAirBoxModule = new VWCanBoxReceiver();
        startProcessCmdThread();
        CanApp canApp = mApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            this.mCarType = provider.getRecordInteger("Sys_CarType", this.mCarType);
            this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
            this.mSpecialEdition = this.mProvider.getRecordBoolean(SysProviderOpt.SET_SPECIAL_EDITION_KEY, this.mSpecialEdition);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            this.mF150AmpOn = this.mProvider.getRecordBoolean("Sys_f150_amp", this.mF150AmpOn);
        }
        Log.i(TAG, "mLogoType = " + this.mLogoType);
        int i = this.mCarType;
        if (i == 52 || i == 1240) {
            this.mPlugInRadar = new PlugInRadar(this.mSrv);
        }
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void initCanInfor() {
        this.mhandler.sendEmptyMessageDelayed(WHAT_SEND_RTC_TIMER, 2000L);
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

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public boolean isInRightAuxMode() {
        return this.mInRightAuxMode;
    }

    @Override // com.szchoiceway.canbus.CanParase.OnCanParaseListener
    public void recCanData(byte[] bydata) {
        if (bydata.length >= 2) {
            this.bufAirData.put(bydata, 1, bydata.length - 1);
            this.bufAirData.flip();
            int i = -1;
            int iPosition = 0;
            boolean z = false;
            boolean z2 = false;
            int iPosition2 = 0;
            while (this.bufAirData.hasRemaining()) {
                int i2 = this.bufAirData.get() & 255;
                if (i2 == 255) {
                    if (!z && !z2) {
                        z2 = false;
                        z = true;
                    } else if (!z && !z2) {
                        z = false;
                    } else if (!z2 && iPosition2 + 2 == this.bufAirData.position()) {
                        i = i2;
                    } else if (i < 0 && this.bufAirData.position() == iPosition2 + i + 3) {
                        iPosition = this.bufAirData.position();
                        int iLimit = this.bufAirData.limit();
                        this.bufAirData.position(iPosition2);
                        this.bufAirData.limit(iPosition);
                        int iRemaining = this.bufAirData.remaining();
                        byte[] bArr = new byte[iRemaining];
                        this.bufAirData.get(bArr, 0, iRemaining);
                        parseCmdEvt(bArr);
                        this.bufAirData.position(iPosition);
                        this.bufAirData.limit(iLimit);
                        i = -1;
                        z = false;
                        z2 = false;
                        iPosition2 = iPosition;
                    }
                } else if (i2 == 85 && z && !z2) {
                    iPosition2 = this.bufAirData.position();
                    z2 = true;
                } else {
                    if (!z) {
                    }
                    if (!z2) {
                    }
                    if (i < 0) {
                    }
                }
            }
            this.bufAirData.position(iPosition);
            this.bufAirData.compact();
            this.mbExitRecThread = true;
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
            Log.i(TAG, "checkSum sum = 0x" + Integer.toHexString(b));
            if (b == byData[byData.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void parseCmdEvt(byte[] bybuf) {
        if (!checkSum(bybuf)) {
            Log.i(TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
            return;
        }
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(bybuf[1], bybuf));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanParase.FordCanParase.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    FordCanParase.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.FordCanParase.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                FordCanParase.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                FordCanParase.this.parseAirCmdEvt(bArr);
                            } catch (Exception e) {
                                Log.i(FordCanParase.TAG, "processCmd error: " + e.toString());
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopProcessCmdThread() {
        Handler handler = this.mProcessHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:158:0x04aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:167:0x04c6 A[ADDED_TO_REGION, REMOVE, RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:184:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:186:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:189:0x0500  */
    /* JADX WARN: Code duplicated, block: B:301:0x0506 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04a4, code lost:
    
        if (r0 != 31) goto L191;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseAirCmdEvt(byte[] r17) {
        /*
            Method dump skipped, instruction units count: 1897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.szchoiceway.canbus.CanParase.FordCanParase.parseAirCmdEvt(byte[]):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:129:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:576:0x0920  */
    /* JADX WARN: Code duplicated, block: B:577:0x0922  */
    /* JADX WARN: Code duplicated, block: B:581:0x0939  */
    /* JADX WARN: Code duplicated, block: B:584:0x0953 A[Catch: RemoteException -> 0x098f, TryCatch #10 {RemoteException -> 0x098f, blocks: (B:582:0x094f, B:584:0x0953, B:586:0x0959, B:590:0x0989), top: B:621:0x094f }] */
    /* JADX WARN: Code duplicated, block: B:588:0x0986 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:590:0x0989 A[Catch: RemoteException -> 0x098f, TRY_LEAVE, TryCatch #10 {RemoteException -> 0x098f, blocks: (B:582:0x094f, B:584:0x0953, B:586:0x0959, B:590:0x0989), top: B:621:0x094f }] */
    protected void onCanKeyEvent(byte key) {
        int i;
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        CanApp canApp;
        int i9 = key & 255;
        Log.i(TAG, "onCanKeyEvent === " + i9);
        if (i9 != 0) {
            Log.i(TAG, "onCanKeyEvent === 0000000 " + i9);
            if (key != this.mCarLastKey) {
                Log.i(TAG, "onCanKeyEvent === 111111 " + i9);
                this.mCarLastKey = (byte) 0;
                this.mhandler.removeMessages(245);
            } else {
                Log.i(TAG, "onCanKeyEvent === 222222 " + i9);
            }
        }
        Log.i(TAG, "onCanKeyEvent === 3333333 " + i9 + "----mCarLastKey" + ((int) this.mCarLastKey));
        int i10 = 3;
        switch (i9) {
            case 0:
                byte b2 = this.mCarLastKey;
                if (b2 == 18) {
                    Log.i(TAG, "mhandler.removeMessages(EventUtils.HANDLER_CAN_VOL_EVENT);");
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                } else if (b2 == 19) {
                    Log.i(TAG, "mhandler.removeMessages(EventUtils.HANDLER_CAN_VOL_EVENT);");
                    this.mhandler.removeMessages(245);
                    this.mCarLastKey = (byte) 0;
                } else {
                    if (SystemClock.elapsedRealtime() - this.mCarKeyTickCount < 950 && this.mCarLastKey != 0) {
                        this.mhandler.removeMessages(247);
                        byte b3 = this.mCarLastKey;
                        if (b3 != 1) {
                            i = 2;
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 != 4) {
                                        if (b3 != 6) {
                                            if (b3 != 7) {
                                                if (b3 != 13) {
                                                    if (b3 != 14) {
                                                        if (b3 != 42) {
                                                            switch (b3) {
                                                                case 16:
                                                                    i2 = 36;
                                                                    break;
                                                                case 17:
                                                                    i2 = 37;
                                                                    break;
                                                                case 18:
                                                                    i2 = 38;
                                                                    break;
                                                                case 19:
                                                                    i2 = 39;
                                                                    break;
                                                                case 20:
                                                                    i2 = 40;
                                                                    break;
                                                                case 21:
                                                                    i2 = 41;
                                                                    break;
                                                                case 22:
                                                                    i2 = 42;
                                                                    break;
                                                                case 23:
                                                                    i2 = 43;
                                                                    break;
                                                                case 24:
                                                                    i2 = 44;
                                                                    break;
                                                                case 25:
                                                                    i2 = 45;
                                                                    break;
                                                                case 26:
                                                                    i2 = -74;
                                                                    break;
                                                                case 27:
                                                                    i2 = -73;
                                                                    break;
                                                                default:
                                                                    switch (b3) {
                                                                        case 32:
                                                                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                                                                            break;
                                                                        case 33:
                                                                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                                                                            break;
                                                                        case 34:
                                                                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 116);
                                                                            break;
                                                                        case 35:
                                                                            int i11 = this.mLogoType;
                                                                            if (i11 == 35 || i11 == 33 || i11 == 34 || i11 == 37 || i11 == 36) {
                                                                                this.mSrv.sendBroadcast(new Intent(EventUtils.TXZ_TRIGGERRECORD_BUTTON_KEYWORDS));
                                                                            } else {
                                                                                Log.i(TAG, "***MCU_KEY_POWER***");
                                                                                b = 0;
                                                                                i2 = 1;
                                                                            }
                                                                            break;
                                                                        case 36:
                                                                            int i12 = this.mLogoType;
                                                                            if (i12 == 35 || i12 == 33 || i12 == 34 || i12 == 37 || i12 == 36) {
                                                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                                                                            } else {
                                                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                                                                            }
                                                                            break;
                                                                        case 37:
                                                                            int i13 = this.mLogoType;
                                                                            if (i13 == 35 || i13 == 33 || i13 == 34 || i13 == 37 || i13 == 36) {
                                                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 85);
                                                                            } else {
                                                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                                                            }
                                                                            break;
                                                                        case 38:
                                                                            int i14 = this.mLogoType;
                                                                            if (i14 == 35 || i14 == 33 || i14 == 34 || i14 == 37 || i14 == 36) {
                                                                                postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                                                                            } else {
                                                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                                                                            }
                                                                            break;
                                                                        case 39:
                                                                            int i15 = this.mCarType;
                                                                            if (i15 == 52 || i15 == 51) {
                                                                                EventUtils.startActivityIfNotRuning(this.mSrv.getApplicationContext(), "com.szchoiceway.canbus", EventUtils.PSA408_CRUISE_SPEED_CLASS_NAME);
                                                                            } else {
                                                                                int i16 = this.mLogoType;
                                                                                if (i16 == 33 || i16 == 36) {
                                                                                    try {
                                                                                        Intent intent = new Intent();
                                                                                        intent.addCategory("android.intent.category.LAUNCHER");
                                                                                        Intent intent2 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                                                                                        intent2.putExtra("GotoPageNum", 5);
                                                                                        this.mSrv.sendBroadcast(intent2);
                                                                                        intent.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                                                                                        Bundle bundle = new Bundle();
                                                                                        bundle.putInt("GotoPageNum", 5);
                                                                                        intent.putExtras(bundle);
                                                                                        intent.setFlags(270532608);
                                                                                        this.mSrv.startActivity(intent);
                                                                                    } catch (Exception unused) {
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    postRunModeActivity(EventUtils.eSrcMode.SRC_CARAIR.getIntValue());
                                                                                }
                                                                            }
                                                                            break;
                                                                        default:
                                                                            switch (b3) {
                                                                                case 49:
                                                                                    Log.i(TAG, "***RADIO_FM***");
                                                                                    try {
                                                                                        CanApp canApp2 = mApp;
                                                                                        if (canApp2 != null && canApp2.getEvtService() != null) {
                                                                                            if (mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                                                                postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                                                                            } else {
                                                                                                mApp.getEvtService().sendRadioKey(30);
                                                                                            }
                                                                                        }
                                                                                    } catch (RemoteException e) {
                                                                                        e.printStackTrace();
                                                                                    }
                                                                                    break;
                                                                                case 50:
                                                                                    Log.i(TAG, "***TAPE***");
                                                                                    break;
                                                                                case 51:
                                                                                    Log.i(TAG, "***DISC***");
                                                                                    break;
                                                                                case 52:
                                                                                    Log.i(TAG, "***RADIO_AMS***");
                                                                                    try {
                                                                                        CanApp canApp3 = mApp;
                                                                                        if (canApp3 != null && canApp3.getEvtService() != null) {
                                                                                            if (mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                                                                postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                                                                            } else {
                                                                                                mApp.getEvtService().sendRadioKey(18);
                                                                                            }
                                                                                        }
                                                                                    } catch (RemoteException e2) {
                                                                                        e2.printStackTrace();
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            Log.i(TAG, "***RADIO_AM***");
                                                            int i17 = this.mCarType;
                                                            if (i17 == 52 || i17 == 51) {
                                                                EventUtils.startActivityIfNotRuning(this.mSrv.getApplicationContext(), "com.szchoiceway.canbus", EventUtils.BIAOZHI408_CONSOLE_CLASS_NAME);
                                                                this.mSrv.sendBroadcast(new Intent("C4L_MEM_KEY_ACTION"));
                                                            } else {
                                                                try {
                                                                    CanApp canApp4 = mApp;
                                                                    if (canApp4 != null && canApp4.getEvtService() != null) {
                                                                        if (mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                                                            postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                                                                        } else {
                                                                            mApp.getEvtService().sendRadioKey(31);
                                                                        }
                                                                    }
                                                                } catch (RemoteException e3) {
                                                                    e3.printStackTrace();
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        b = 0;
                                                        i2 = 0;
                                                    } else {
                                                        if (this.mLogoType == 330 || (i4 = this.mCarType) == 161 || i4 == 250 || i4 == 162) {
                                                            Log.i(TAG, "onCanKeyEvent: mSpecialEdition111111");
                                                            i2 = 23;
                                                        } else {
                                                            i2 = 22;
                                                        }
                                                        int i18 = this.mCarType;
                                                        if (i18 == 89 || i18 == 88 || i18 == 94 || i18 == 95 || i18 == 248) {
                                                            try {
                                                                CanApp canApp5 = mApp;
                                                                if (canApp5 != null && canApp5.getEvtService() != null && mApp.getEvtService().GetBTStatus() < 3) {
                                                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                                                                }
                                                            } catch (RemoteException e4) {
                                                                e4.printStackTrace();
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    i2 = (this.mLogoType == 330 || (i3 = this.mCarType) == 161 || i3 == 250 || i3 == 162) ? 22 : 23;
                                                    int i19 = this.mCarType;
                                                    if (i19 == 91 || i19 == 90) {
                                                        try {
                                                            CanApp canApp6 = mApp;
                                                            if (canApp6 != null && canApp6.getEvtService() != null && (mApp.getEvtService().GetBTStatus() == 6 || mApp.getEvtService().GetBTStatus() == 4)) {
                                                                i2 = 22;
                                                            }
                                                        } catch (RemoteException e5) {
                                                            e5.printStackTrace();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        b = 0;
                                    } else {
                                        int i20 = this.mCarType;
                                        if (i20 != 7 && i20 != 8) {
                                            if (!this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true)) {
                                            }
                                        }
                                    }
                                    b = 0;
                                } else {
                                    Log.i(TAG, "onCanKeyEvent:CAN_FORD_LEFTRIGHT_KEY " + this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true));
                                    int i21 = this.mCarType;
                                    if (i21 != 7 && i21 != 8 && !this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true)) {
                                    }
                                }
                                b = 0;
                            } else {
                                int i22 = this.mLogoType;
                                i2 = (i22 == 35 || i22 == 33 || i22 == 34 || i22 == 37 || i22 == 36) ? 3 : 26;
                                b = 0;
                            }
                        } else {
                            i = 2;
                            int i23 = this.mLogoType;
                            i2 = (i23 == 35 || i23 == 33 || i23 == 34 || i23 == 37 || i23 == 36) ? i : 25;
                            b = 0;
                        }
                        this.mCarLastKey = b;
                        if (i2 != 0) {
                            if (i2 == 23 || i2 == 22) {
                                Log.i(TAG, "onCanKeyEvent:11111 GetBTStatus" + i2);
                                try {
                                    CanApp canApp7 = mApp;
                                    if (canApp7 != null && canApp7.getEvtService() != null) {
                                        Log.i(TAG, "onCanKeyEvent: 11111GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                        if (mApp.getEvtService().GetBTStatus() != 6 || i2 != 23) {
                                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i2);
                                            break;
                                        }
                                    }
                                } catch (RemoteException e6) {
                                    e6.printStackTrace();
                                }
                            } else if (i2 == 31 || i2 == 30 || i2 == 18 || i2 == 1) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i2);
                            } else {
                                Message messageObtainMessage = this.mhandler.obtainMessage(247);
                                messageObtainMessage.arg1 = i2;
                                this.mhandler.sendMessage(messageObtainMessage);
                            }
                        }
                    }
                    this.mCarLastKey = (byte) 0;
                }
                break;
            case 1:
            case 31:
                if (i9 != 31 || ((i5 = this.mCarType) != 89 && i5 != 88 && i5 != 94 && i5 != 95 && i5 != 248)) {
                    if (i9 != 1 || this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_UPDOWN_KEY, true)) {
                        if (!this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_WHEEL_KEEP_DOWN, true)) {
                            if (this.mCarLastKey == 0) {
                                int i24 = this.mLogoType;
                                if (i24 == 35 || i24 == 33 || i24 == 34 || i24 == 37 || i24 == 36) {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                                } else {
                                    this.mCarLastKey = (byte) 18;
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                                }
                            }
                        } else {
                            int i25 = this.mLogoType;
                            if (i25 == 35 || i25 == 33 || i25 == 34 || i25 == 37 || i25 == 36) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 2);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 18);
                                this.mCarLastKey = (byte) 18;
                                Message messageObtainMessage2 = this.mhandler.obtainMessage(245);
                                messageObtainMessage2.arg1 = this.mCarLastKey;
                                this.mhandler.removeMessages(245);
                                this.mhandler.sendMessageDelayed(messageObtainMessage2, 800L);
                            }
                        }
                    }
                }
                break;
            case 2:
            case 30:
                if (i9 != 30 || ((i6 = this.mCarType) != 89 && i6 != 88 && i6 != 94 && i6 != 95 && i6 != 248)) {
                    if (i9 == 2) {
                        z = true;
                        if (!this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_UPDOWN_KEY, true)) {
                        }
                    } else {
                        z = true;
                    }
                    if (!this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_WHEEL_KEEP_DOWN, z)) {
                        if (this.mCarLastKey == 0) {
                            int i26 = this.mLogoType;
                            if (i26 == 35 || i26 == 33 || i26 == 34 || i26 == 37 || i26 == 36) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                                this.mCarLastKey = (byte) 19;
                            }
                        }
                    } else {
                        int i27 = this.mLogoType;
                        if (i27 == 35 || i27 == 33 || i27 == 34 || i27 == 37 || i27 == 36) {
                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                        } else {
                            this.mCarLastKey = (byte) 19;
                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 19);
                            Message messageObtainMessage3 = this.mhandler.obtainMessage(245);
                            messageObtainMessage3.arg1 = this.mCarLastKey;
                            this.mhandler.removeMessages(245);
                            this.mhandler.sendMessageDelayed(messageObtainMessage3, 800L);
                        }
                    }
                }
                break;
            case 3:
                Log.i(TAG, "onCanKeyEvent: MCU_KEY_RF" + this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true));
                int i28 = this.mCarType;
                if (i28 != 7 && i28 != 8 && !this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true)) {
                }
                i10 = 8;
                if (i10 != 0) {
                    if (i10 != 23 || i10 == 22) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        try {
                            canApp = mApp;
                            if (canApp != null && canApp.getEvtService() != null) {
                                Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                if (mApp.getEvtService().GetBTStatus() == 6 || i10 != 23) {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                    break;
                                }
                            }
                        } catch (RemoteException e7) {
                            e7.printStackTrace();
                        }
                    } else {
                        Message messageObtainMessage4 = this.mhandler.obtainMessage(247);
                        messageObtainMessage4.arg1 = i10;
                        this.mhandler.sendMessageDelayed(messageObtainMessage4, 1000L);
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 4:
                int i29 = this.mLogoType;
                if (i29 == 35 || i29 == 33 || i29 == 34 || i29 == 37 || i29 == 36) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 3);
                } else {
                    int i30 = this.mCarType;
                    if (i30 != 7 && i30 != 8 && !this.mProvider.getRecordBoolean(SysProviderOpt.CAN_FORD_LEFTRIGHT_KEY, true)) {
                    }
                    i10 = 7;
                    if (i10 != 0) {
                        if (i10 != 23) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                            canApp = mApp;
                            if (canApp != null) {
                                Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                if (mApp.getEvtService().GetBTStatus() == 6) {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                } else {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                }
                            }
                        } else {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                            canApp = mApp;
                            if (canApp != null) {
                                Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                if (mApp.getEvtService().GetBTStatus() == 6) {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                } else {
                                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                }
                            }
                        }
                    }
                    this.mCarLastKey = (byte) i9;
                    Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                    this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                }
                break;
            case 5:
                int i31 = this.mLogoType;
                if (i31 == 35 || i31 == 33 || i31 == 34 || i31 == 37 || i31 == 36) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                } else {
                    postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                }
                break;
            case 6:
                Log.i(TAG, "Seek+");
                int i32 = this.mCarType;
                if (i32 == 161 || i32 == 250 || i32 == 162) {
                    i10 = 2;
                } else {
                    try {
                        CanApp canApp8 = mApp;
                        if (canApp8 != null && canApp8.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                            try {
                                EventUtils.sendKeyEventBroadcast(this.mSrv, 22);
                                Log.i(TAG, "Seek+ EventUtils.MCU_KEY_HANGUP");
                            } catch (RemoteException e8) {
                                e = e8;
                                i10 = 0;
                                e.printStackTrace();
                                if (i10 != 0) {
                                    if (i10 != 23) {
                                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                                        canApp = mApp;
                                        if (canApp != null) {
                                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            } else {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            }
                                        }
                                    } else {
                                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                                        canApp = mApp;
                                        if (canApp != null) {
                                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            } else {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            }
                                        }
                                    }
                                    break;
                                }
                                this.mCarLastKey = (byte) i9;
                                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                                return;
                            }
                        }
                        i10 = 7;
                    } catch (RemoteException e9) {
                        e = e9;
                        i10 = 7;
                    }
                }
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 7:
                Log.i(TAG, "Seek-");
                int i33 = this.mCarType;
                if (i33 != 161 && i33 != 250 && i33 != 162) {
                    try {
                        CanApp canApp9 = mApp;
                        if (canApp9 != null && canApp9.getEvtService() != null && (mApp.getEvtService().GetBTStatus() > 3 || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue())) {
                            try {
                                EventUtils.sendKeyEventBroadcast(this.mSrv, 23);
                                Log.i(TAG, "Seek- EventUtils.MCU_KEY_TALK");
                            } catch (RemoteException e10) {
                                e = e10;
                                i10 = 0;
                                e.printStackTrace();
                                if (i10 != 0) {
                                    if (i10 != 23) {
                                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                                        canApp = mApp;
                                        if (canApp != null) {
                                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            } else {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            }
                                        }
                                    } else {
                                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                                        canApp = mApp;
                                        if (canApp != null) {
                                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            } else {
                                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                                            }
                                        }
                                    }
                                    break;
                                }
                                this.mCarLastKey = (byte) i9;
                                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                                return;
                            }
                        }
                        i10 = 8;
                    } catch (RemoteException e11) {
                        e = e11;
                        i10 = 8;
                    }
                }
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 8:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                break;
            case 9:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 51);
                break;
            case 10:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 73);
                break;
            case 11:
            case 12:
            case 15:
            case 40:
            case 41:
            default:
                i10 = 0;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 13:
                if (this.mLogoType == 330 || (i7 = this.mCarType) == 161 || i7 == 250 || i7 == 162) {
                    i10 = 22;
                } else {
                    i10 = 23;
                }
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 14:
                if (this.mLogoType == 330 || (i8 = this.mCarType) == 161 || i8 == 250 || i8 == 162) {
                    Log.i(TAG, "onCanKeyEvent: mSpecialEdition222222");
                    i10 = 23;
                } else {
                    i10 = 22;
                }
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 16:
                i10 = 36;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 17:
                i10 = 64;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 18:
                i10 = 65;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 19:
                i10 = 66;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 20:
                i10 = 67;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 21:
                i10 = 68;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 22:
                i10 = 69;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 23:
                i10 = 43;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 24:
                i10 = 44;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 25:
                i10 = 45;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 26:
                i10 = -74;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 27:
                i10 = -73;
                if (i10 != 0) {
                    if (i10 != 23) {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    } else {
                        Log.i(TAG, "onCanKeyEvent: GetBTStatus" + i10);
                        canApp = mApp;
                        if (canApp != null) {
                            Log.i(TAG, "onCanKeyEvent: GetBTStatus" + mApp.getEvtService().GetBTStatus());
                            if (mApp.getEvtService().GetBTStatus() == 6) {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            } else {
                                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", i10);
                            }
                        }
                    }
                }
                this.mCarLastKey = (byte) i9;
                Log.i(TAG, "onCanKeyEvent: mCarLastKey" + ((int) this.mCarLastKey));
                this.mCarKeyTickCount = SystemClock.elapsedRealtime();
                break;
            case 28:
                postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                break;
            case 29:
                try {
                    CanApp canApp10 = mApp;
                    if (canApp10 != null && canApp10.getEvtService() != null) {
                        if (mApp.getEvtService().GetBTStatus() <= 3) {
                            postRunModeActivity(EventUtils.eSrcMode.SRC_BT.getIntValue());
                        } else if (mApp.getEvtService().GetBTStatus() == 5) {
                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                        } else if (mApp.getEvtService().GetBTStatus() == 4 || mApp.getEvtService().GetBTStatus() == 6) {
                            sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                        }
                    }
                } catch (RemoteException e12) {
                    e12.printStackTrace();
                    return;
                }
                break;
            case 32:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 17);
                break;
            case 33:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                break;
            case 34:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 116);
                break;
            case 35:
                int i34 = this.mLogoType;
                if (i34 == 35 || i34 == 33 || i34 == 34 || i34 == 37 || i34 == 36) {
                    this.mSrv.sendBroadcast(new Intent(EventUtils.TXZ_TRIGGERRECORD_BUTTON_KEYWORDS));
                }
                break;
            case 36:
                sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 16);
                break;
            case 37:
                int i35 = this.mLogoType;
                if (i35 == 35 || i35 == 33 || i35 == 34 || i35 == 37 || i35 == 36) {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 85);
                } else {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                }
                break;
            case 38:
                int i36 = this.mLogoType;
                if (i36 == 35 || i36 == 33 || i36 == 34 || i36 == 37 || i36 == 36) {
                    postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
                } else {
                    sendBroadcastCanKeyExtra(this.mSrv, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 9);
                }
                break;
            case 39:
                int i37 = this.mCarType;
                if (i37 == 52 || i37 == 51) {
                    EventUtils.startActivityIfNotRuning(this.mSrv.getApplicationContext(), "com.szchoiceway.canbus", EventUtils.PSA408_CRUISE_SPEED_CLASS_NAME);
                } else {
                    int i38 = this.mLogoType;
                    if (i38 == 33 || i38 == 36) {
                        try {
                            Intent intent3 = new Intent();
                            intent3.addCategory("android.intent.category.LAUNCHER");
                            Intent intent4 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                            intent4.putExtra("GotoPageNum", 5);
                            this.mSrv.sendBroadcast(intent4);
                            intent3.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("GotoPageNum", 5);
                            intent3.putExtras(bundle2);
                            intent3.setFlags(270532608);
                            this.mSrv.startActivity(intent3);
                        } catch (Exception unused2) {
                            return;
                        }
                    } else {
                        postRunModeActivity(EventUtils.eSrcMode.SRC_CARAIR.getIntValue());
                    }
                }
                break;
            case 42:
                int i39 = this.mCarType;
                if (i39 == 52 || i39 == 51) {
                    EventUtils.startActivityIfNotRuning(this.mSrv.getApplicationContext(), "com.szchoiceway.canbus", EventUtils.BIAOZHI408_CONSOLE_CLASS_NAME);
                    this.mSrv.sendBroadcast(new Intent("C4L_MEM_KEY_ACTION"));
                } else {
                    try {
                        CanApp canApp11 = mApp;
                        if (canApp11 != null && canApp11.getEvtService() != null) {
                            if (mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                                postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                            } else {
                                mApp.getEvtService().sendRadioKey(31);
                            }
                        }
                    } catch (RemoteException e13) {
                        e13.printStackTrace();
                        return;
                    }
                }
                break;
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
    }

    public void sendSLSDeviceState(byte disc, byte usb, byte usb2, byte bt) {
        byte[] bArr = new byte[9];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -111;
        bArr[3] = 4;
        bArr[4] = disc;
        bArr[5] = usb;
        bArr[6] = usb2;
        bArr[7] = bt;
        bArr[8] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7]);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendCurSourceState(byte source) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -110;
        bArr[3] = 1;
        bArr[4] = source;
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendAzimuthDegree(double degree) {
        byte b;
        if ((degree >= 0.0d && degree <= 22.5d) || degree >= 337.5d) {
            b = 3;
        } else if (degree > 22.5d && degree <= 67.5d) {
            b = 5;
        } else if (degree > 67.5d && degree <= 112.5d) {
            b = 0;
        } else if (degree > 112.5d && degree <= 157.5d) {
            b = 4;
        } else if (degree > 157.5d && degree <= 202.5d) {
            b = 1;
        } else if (degree > 202.5d && degree <= 247.5d) {
            b = 6;
        } else if (degree > 247.5d && degree <= 292.5d) {
            b = 2;
        } else if (degree <= 292.5d || degree >= 337.5d) {
            return;
        } else {
            b = 7;
        }
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -123;
        bArr[3] = 1;
        bArr[4] = b;
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendRTCTimer() {
        byte[] bArr = new byte[11];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -120;
        bArr[3] = 6;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        bArr[4] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[5] = (byte) (i2 + 1);
        bArr[6] = (byte) i3;
        bArr[7] = (byte) i4;
        bArr[8] = (byte) i5;
        bArr[9] = (byte) i6;
        bArr[10] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8] + bArr[9]);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[13];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 11);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void recAirData(byte[] bydata) {
        String str;
        CanApp canApp;
        Log.i("recAirData", "recAirData: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null || bydata.length <= 2) {
            return;
        }
        boolean z = true;
        if (bydata[1] == 85 && bydata.length >= 10) {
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
                this.mFirstTimer = false;
                ArrayCopyUtil.arraycopy(bydata, 3, this.mAirData, 0, 6);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_AIR_INFO, this.mAirData);
                EventUtils.sendAirInfoBroadcast(this.mSrv, EventUtils.MCU_CAR_CANBUS_AIR_INFO, this.mAirData);
                return;
            }
            return;
        }
        if (bydata[1] == 97 && bydata.length >= 10) {
            if (this.isXFYCanVerRec) {
                return;
            }
            this.mProvider.updateRecord(SysProviderOpt.CAN_XFY_AIR_BOX_VER, String.format("Old 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255)));
            this.isXFYCanVerRec = true;
            return;
        }
        if (bydata[1] == 87 && bydata.length >= 9) {
            String str2 = "cyt" + String.format("%02d %02d 20%02d.%02d.%02d v1.%02d", Integer.valueOf(bydata[3] & 255), Integer.valueOf(bydata[4] & 255), Integer.valueOf(bydata[5] & 255), Integer.valueOf(bydata[6] & 255), Integer.valueOf(bydata[7] & 255), Integer.valueOf(bydata[8] & 255));
            Log.i(TAG, "strMcuVer: " + str2);
            if (str2 == null || (canApp = mApp) == null || canApp.getEvtService() == null) {
                return;
            }
            try {
                mApp.getEvtService().SetCanVer2(str2);
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        if (bydata[1] == 46 && bydata[2] == 87 && bydata.length >= 9) {
            Log.i(TAG, "recAirDatastrMcuVer: " + EventUtils.bytesToHexString(bydata));
            if (bydata[3] == 5) {
                str = "MAGOTAN-" + ((int) bydata[5]) + "-" + ((int) bydata[6]) + "-V" + ((int) bydata[7]);
            } else {
                cytCarType(bydata[4], bydata[5]);
                str = bydata.length >= 10 ? "cyt-" + ((int) bydata[6]) + "-" + ((int) bydata[7]) + "-" + ((int) bydata[8]) + "-V" + ((int) bydata[9]) : "";
            }
            Log.i(TAG, "strMcuVer: " + str);
            if (str != null) {
                try {
                    CanApp canApp2 = mApp;
                    if (canApp2 == null || canApp2.getEvtService() == null) {
                        return;
                    }
                    mApp.getEvtService().SetCanVer2(str);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public boolean isAirBoxUpgradeMode() {
        return this.mInAirBoxUpgradeMode;
    }

    protected void startReceiveThread() {
        this.mbExitRecThread = false;
    }

    public void stopReceiveThread() {
        this.mbExitRecThread = true;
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
            intentFilter.addAction(FordCanParase.ZXW_SHOW_DOOR_PASSWORD_EVT);
            this.register = true;
            if (FordCanParase.this.mSrv != null) {
                FordCanParase.this.mSrv.registerReceiver(this, intentFilter);
            }
        }

        public void unregisterReceiver() {
            if (this.register) {
                if (FordCanParase.this.mSrv != null) {
                    FordCanParase.this.mSrv.unregisterReceiver(this);
                }
                this.register = false;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_CAN_ATADATA)) {
                try {
                    if (FordCanParase.mApp != null && FordCanParase.mApp.getEvtService() != null && FordCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr = new byte[byteArrayExtra.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra, 0, bArr, 0, byteArrayExtra.length - 1);
                if (FordCanParase.this.mCarType == 30 || FordCanParase.this.mCarType == 31) {
                    FordCanParase.this.recCanData(bArr);
                    return;
                } else {
                    FordCanParase.this.recAirData(bArr);
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                try {
                    if (FordCanParase.mApp != null && FordCanParase.mApp.getEvtService() != null && FordCanParase.mApp.getEvtService().isCanUpgradeMode()) {
                        return;
                    }
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                byte[] bArr2 = new byte[byteArrayExtra2.length - 1];
                ArrayCopyUtil.arraycopy(byteArrayExtra2, 0, bArr2, 0, byteArrayExtra2.length - 1);
                FordCanParase.this.recCanData(bArr2);
                return;
            }
            if (action.equals(FordCanParase.ZXW_SHOW_DOOR_PASSWORD_EVT)) {
                Log.i(FordCanParase.TAG, "ZXW_SHOW_DOOR_PASSWORD_EVT = ");
            }
        }
    }

    public String cytCarType(byte a, byte b) {
        StringBuffer stringBuffer = new StringBuffer();
        if (a == 1) {
            stringBuffer.append("VW");
            stringBuffer.append("-");
            switch (b) {
                case 1:
                    stringBuffer.append("MAGOTAN");
                    break;
                case 2:
                    stringBuffer.append("LANGYI");
                    break;
                case 3:
                    stringBuffer.append("GOLF7-manual");
                    break;
                case 4:
                    stringBuffer.append("SUTENG-manual");
                    break;
                case 5:
                    stringBuffer.append("GOLF7-auto");
                    break;
                case 6:
                    stringBuffer.append("MAGOTAN-17");
                    break;
            }
        } else if (a == 2) {
            stringBuffer.append("Toyota");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("CAMRY");
            } else if (b == 2) {
                stringBuffer.append("RUIZHI");
            } else if (b == 3) {
                stringBuffer.append("PULADUO");
            } else if (b == 4) {
                stringBuffer.append("KALUOLA");
            } else if (b == 5) {
                stringBuffer.append("LANKU");
            }
        } else if (a == 3) {
            stringBuffer.append("Ford");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("XinMeng");
            } else if (b == 2) {
                stringBuffer.append("RuiJie");
            } else if (b == 3) {
                stringBuffer.append("ZhiSheng");
            } else if (b == 4) {
                stringBuffer.append("YeMa");
            } else if (b == 5) {
                stringBuffer.append("F150");
            }
        } else if (a == 4) {
            stringBuffer.append("Nissan");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("XiaoKe");
            }
        } else if (a == 5) {
            stringBuffer.append("Honda");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("SiYu");
            } else if (b == 2) {
                stringBuffer.append("NewSiYu");
            } else if (b == 3) {
                stringBuffer.append("YaGe9");
            }
        } else if (a == 7) {
            stringBuffer.append("Haval");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("H2");
            } else if (b == 2) {
                stringBuffer.append("H6Sport");
            } else if (b == 3) {
                stringBuffer.append("H6");
            }
        } else if (a == 8) {
            stringBuffer.append("Kia");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("K3-manual");
            } else if (b == 2) {
                stringBuffer.append("K3-auto");
            }
        } else if (a == 17) {
            stringBuffer.append("Leiluo");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("KeleiJia");
            }
        } else if (a == 18) {
            stringBuffer.append("YeMa");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("T70");
            }
        } else if (a != 48) {
            switch (a) {
                case 10:
                    stringBuffer.append("Jeep");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("DaQie");
                    }
                    break;
                case 11:
                    stringBuffer.append("Subaru");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("Slr");
                    }
                    break;
                case 12:
                    stringBuffer.append("SanLing");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("OuLanDe");
                    }
                    break;
                case 13:
                    stringBuffer.append("Luxgen");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("U6");
                    }
                    break;
                case 14:
                    stringBuffer.append("WeiWang");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("S50");
                    }
                    break;
                case 15:
                    stringBuffer.append("Citroen");
                    stringBuffer.append("-");
                    if (b == 1) {
                        stringBuffer.append("C3-XR");
                    }
                    break;
                default:
                    stringBuffer.append("");
                    break;
            }
        } else {
            stringBuffer.append("FuDi");
            stringBuffer.append("-");
            if (b == 1) {
                stringBuffer.append("LanFu");
            }
        }
        return stringBuffer.toString();
    }

    public void postRunModeActivity(int mode) {
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        Context context = this.mSrv;
        if (context != null) {
            context.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public static void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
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
        CanApp canApp = mApp;
        if (canApp == null || canApp.getEvtService() == null) {
            return;
        }
        try {
            mApp.getEvtService().sendCanbusUpgradeData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
