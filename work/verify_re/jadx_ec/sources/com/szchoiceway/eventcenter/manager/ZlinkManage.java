package com.szchoiceway.eventcenter.manager;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class ZlinkManage {
    public static final String ACTION_CARPLAY_GET_DATA = "com.zjinnova.zlink.GET_DATA_REQ";
    public static final String ACTION_CARPLAY_MESSAGE = "com.zjinnova.zlink";
    public static final String ACTION_CARPLAY_RESPONSE_DATA = "com.zjinnova.zlink.GET_DATA_RES";
    public static final String ACTION_CARPLAY_WRITE_DATA = "com.zjinnova.zlink.WRITE_DATA";
    public static final String ACTION_HUAWEI_HICAR_MESSAGE = "com.huawei.hicar";
    public static final String EXTRA_CARPLAY_CMD = "command";
    public static final String EXTRA_CARPLAY_DATA_KEY = "key";
    public static final String EXTRA_CARPLAY_DATA_VALUE = "value";
    public static final String EXTRA_CARPLAY_MESSAGE = "status";
    public static final String EXTRA_CARPLAY_PHONE_MODE = "phoneMode";
    public static final String EXTRA_CARPLAY_PHONE_TYPE = "phoneType";
    public static final String EXTRA_HICAR_MESSAGE = "status";
    public static final int KEYCODE_HOME_PAGE = 1508;
    public static final int KEYCODE_LEFT_TURN = 1501;
    public static final int KEYCODE_REQUESTUI_MAP = 1504;
    public static final int KEYCODE_REQUESTUI_MUSIC = 1506;
    public static final int KEYCODE_REQUESTUI_NOWPLAYING = 1507;
    public static final int KEYCODE_REQUESTUI_PHONECALL = 1505;
    public static final int KEYCODE_RIGHT_TURN = 1502;
    public static final int KEYCODE_SPEECH_ON = 1500;
    private static final String TAG = "ZlinkManage";
    private Callback mCallBack;
    private EventService mContext;
    private ReadThread mReadThread;
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();
    public boolean mIsHiCarConnected = false;
    public boolean mIsHiCarCalled = false;
    public boolean mPlayStatus = false;
    private boolean mFirstSetVolume = true;
    private int mVolume = -1;
    public int carPlayCallState = 0;
    public boolean mCarPlayMainPageShow = false;
    public ICallbackfn.Stub mCarPlayCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.manager.ZlinkManage.1
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
            if (i == 4097 && !ZlinkManage.this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CARAUTO_RADIO_RUNNING, false)) {
                ZlinkManage.setCarPlayMuteState(ZlinkManage.this.mContext, true);
            }
        }
    };
    public ICallbackfn.Stub mHiCarCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.manager.ZlinkManage.2
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
            if (i == 4097 && !ZlinkManage.this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CARAUTO_RADIO_RUNNING, false)) {
                ZlinkManage.setCarPlayMuteState(ZlinkManage.this.mContext, true);
            }
        }
    };

    public interface Callback {
        void onCarPlayMicStateChanged(int i);

        void onHiCarMicStateChanged(int i);
    }

    public ZlinkManage(EventService eventService) {
        this.mContext = eventService;
        Log.i(TAG, "ZlinkManage mContext: " + this.mContext);
        setZlinkFunctionDisable();
        registerReceiver();
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (this.mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.zjinnova.zlink");
            intentFilter.addAction(ACTION_CARPLAY_WRITE_DATA);
            intentFilter.addAction(ACTION_CARPLAY_GET_DATA);
            intentFilter.addAction("com.huawei.hicar");
            this.mContext.registerReceiver(this.mModel, intentFilter);
            this.register = true;
        }
        Log.i(TAG, "registerReceiver");
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = this.mContext) != null) {
            eventService.unregisterReceiver(this.mModel);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }

    public void onDestroy() {
        unregisterReceiver();
        ReadThread readThread = this.mReadThread;
        if (readThread != null) {
            readThread.stopThread();
            this.mReadThread = null;
        }
    }

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            String action = intent.getAction();
            if (action.equals("com.zjinnova.zlink")) {
                String stringExtra = intent.getStringExtra("status");
                String stringExtra2 = intent.getStringExtra("command");
                String stringExtra3 = intent.getStringExtra("phoneMode");
                String stringExtra4 = intent.getStringExtra("phoneType");
                Log.d(ZlinkManage.TAG, "Carplay strStatus " + stringExtra);
                Log.d(ZlinkManage.TAG, "Carplay strCommand " + stringExtra2);
                Log.d(ZlinkManage.TAG, "Carplay strPhoneMode " + stringExtra3);
                Log.d(ZlinkManage.TAG, "Carplay strPhoneType " + stringExtra4);
                ZlinkManage.this.handleCarPlayStatus(stringExtra, stringExtra3);
                ZlinkManage.this.handleCarPlayCommand(stringExtra2);
                return;
            }
            if (action.equals(ZlinkManage.ACTION_CARPLAY_WRITE_DATA)) {
                String stringExtra5 = intent.getStringExtra("key");
                String stringExtra6 = intent.getStringExtra("value");
                Log.i(ZlinkManage.TAG, "onReceive strKey: " + stringExtra5 + ", strVal = " + stringExtra6);
                if (stringExtra5 == null || stringExtra6 == null) {
                    ZlinkManage.this.mContext.saveOSCfg();
                    return;
                } else {
                    ZlinkManage.this.mContext.setOSConfig(stringExtra5, stringExtra6);
                    return;
                }
            }
            if (action.equals(ZlinkManage.ACTION_CARPLAY_GET_DATA)) {
                String stringExtra7 = intent.getStringExtra("key");
                String oSConfig = ZlinkManage.this.mContext.getOSConfig(stringExtra7);
                Intent intent2 = new Intent(ZlinkManage.ACTION_CARPLAY_RESPONSE_DATA);
                intent2.putExtra("key", stringExtra7);
                intent2.putExtra("value", oSConfig);
                ZlinkManage.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                return;
            }
            if (action.equals("com.huawei.hicar")) {
                String stringExtra8 = intent.getStringExtra("status");
                Log.i(ZlinkManage.TAG, "onReceive: hicar ---- status = " + stringExtra8);
                ZlinkManage.this.onSetHiCarStatus(stringExtra8);
            }
        }
    }

    public void sendNightMode(boolean z) {
        if (z) {
            this.mContext.sendBroadcastAsUser(new Intent("com.zjinnova.zlink.action.OUT_DARK_START"), UserHandle.ALL);
            SystemProperties.set("rw.out.dark", "1");
        } else {
            this.mContext.sendBroadcastAsUser(new Intent("com.zjinnova.zlink.action.OUT_DARK_STOP"), UserHandle.ALL);
            SystemProperties.set("rw.out.dark", "0");
        }
    }

    public void sendAccStatus(boolean z) {
        if (z) {
            this.mContext.sendBroadcastAsUser(new Intent("com.zjinnova.zlink.action.POWER_ON"), UserHandle.ALL);
        } else {
            this.mContext.sendBroadcastAsUser(new Intent("com.zjinnova.zlink.action.POWER_OFF"), UserHandle.ALL);
            sendZlinkDisConnect();
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }

    public void handleCarPlayStatus(String str, String str2) {
        if ("MAIN_PAGE_SHOW".equals(str)) {
            this.mCarPlayMainPageShow = true;
            this.mContext.sendBroadcastAsUser(new Intent("com.zjinnova.zlink"), UserHandle.ALL);
            setCarPlayMuteState(this.mContext, false);
            if (Build.VERSION.SDK_INT <= 27) {
                Intent intent = new Intent("com.incarmedia.record");
                intent.putExtra("isrecord", 0);
                this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
            }
            this.mContext.sendCarPlayCallStateToMcu(this.carPlayCallState);
            setCarPlayValidModeInfor(this.mPlayStatus);
            return;
        }
        if ("MAIN_PAGE_HIDDEN".equals(str)) {
            if (Build.VERSION.SDK_INT <= 27) {
                Intent intent2 = new Intent("com.incarmedia.record");
                intent2.putExtra("isrecord", 1);
                this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
            }
            this.mCarPlayMainPageShow = false;
            return;
        }
        if ("EXIT".equals(str)) {
            if (this.mContext.getValidMode() == EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
                this.mContext.exitCurMode(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue());
                return;
            }
            return;
        }
        if ("CONNECTED".equals(str)) {
            Log.i(TAG, "handleCarPlayStatus phoneMode: " + str2);
            if (("carplay_wireless".equals(str2) || "carplay_wired".equals(str2)) && this.mReadThread == null) {
                ReadThread readThread = new ReadThread();
                this.mReadThread = readThread;
                readThread.start();
            }
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_ZXW_ZJ_PHONELINK_TYPE_KEY, str2);
            this.mContext.setCarPlayConnectStatus(true);
            this.mContext.setCarPlayCallStatus(false);
            if (this.carPlayCallState == 1) {
                this.carPlayCallState = 0;
                setCarplayPhoneStatus(false);
                return;
            }
            return;
        }
        if ("DISCONNECT".equals(str)) {
            this.mContext.setCarPlayConnectStatus(false);
            this.mContext.setCarPlayCallStatus(false);
            ReadThread readThread2 = this.mReadThread;
            if (readThread2 != null) {
                readThread2.stopThread();
                this.mReadThread = null;
            }
            if (this.carPlayCallState == 1) {
                this.carPlayCallState = 0;
                setCarplayPhoneStatus(false);
            }
            if (this.mContext.getValidMode() == EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
                if (this.mContext.mSysAccState || this.mContext.mAccStatusConnected) {
                    this.mContext.exitCurMode(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue());
                    return;
                }
                return;
            }
            return;
        }
        if ("PHONE_CALL_ON".equals(str)) {
            Intent intent3 = new Intent();
            intent3.setAction("AUTONAVI_STANDARD_BROADCAST_RECV");
            intent3.putExtra("KEY_TYPE", 10047);
            intent3.putExtra("EXTRA_CASUAL_MUTE", 1);
            this.mContext.sendBroadcast(intent3);
            this.carPlayCallState = 1;
            this.mContext.sendCarPlayCallStateToMcu(1);
            this.mContext.setCarPlayCallStatus(true);
            if (!"auto_wireless".equals(str2) && !"auto_wired".equals(str2)) {
                this.mContext.sendLetterTelephoneState((byte) 4);
                setCarplayPhoneStatus(true);
            }
            this.mContext.disableStandyMode();
            this.mContext.disableBlackScreen();
            return;
        }
        if ("PHONE_CALL_OFF".equals(str)) {
            Intent intent4 = new Intent();
            intent4.setAction("AUTONAVI_STANDARD_BROADCAST_RECV");
            intent4.putExtra("KEY_TYPE", 10047);
            intent4.putExtra("EXTRA_CASUAL_MUTE", 0);
            this.mContext.sendBroadcast(intent4);
            this.carPlayCallState = 0;
            this.mContext.sendCarPlayCallStateToMcu(0);
            EventService eventService = this.mContext;
            eventService.sendLetterTelephoneState((byte) eventService.GetBTStatus());
            this.mContext.setCarPlayCallStatus(false);
            if ("auto_wireless".equals(str2) || "auto_wired".equals(str2)) {
                return;
            }
            setCarplayPhoneStatus(false);
            return;
        }
        if ("MAIN_AUDIO_START".equals(str)) {
            onStartCarPlayMode();
            this.mPlayStatus = true;
            setCarPlayValidModeInfor(true);
        } else if ("MAIN_AUDIO_STOP".equals(str)) {
            this.mPlayStatus = false;
            setCarPlayValidModeInfor(false);
        }
    }

    public void setCarplayPhoneStatus(boolean z) {
        AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
        if (z) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (this.mFirstSetVolume) {
                this.mFirstSetVolume = false;
                this.mVolume = streamMaxVolume;
            }
            audioManager.setStreamVolume(3, 0, 0);
            audioManager.adjustStreamVolume(3, -100, 0);
            audioManager.setStreamVolume(4, 0, 0);
            audioManager.adjustStreamVolume(4, -100, 0);
        } else {
            audioManager.adjustStreamVolume(3, 100, 0);
            audioManager.adjustStreamVolume(4, 100, 0);
            int i = this.mVolume;
            if (i > 0) {
                audioManager.setStreamVolume(3, i, 0);
                audioManager.setStreamVolume(4, audioManager.getStreamMaxVolume(4), 0);
                this.mVolume = -1;
            }
            this.mFirstSetVolume = true;
        }
        this.mContext.setSystemBtAndCarplayCallStatus(z);
    }

    public int getCarPlayCallState() {
        return this.carPlayCallState;
    }

    public void handleCarPlayCommand(String str) {
        Callback callback;
        Callback callback2;
        if ("REQ_OS_AUDIO_FOCUS".equals(str) || "ACTION_ZJ_PHONEFOUND".equals(str) || "ACTION_ZJ_IPODFOUND".equals(str)) {
            return;
        }
        if ("CMD_MIC_START".equals(str)) {
            String recordValue = this.mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SYS_ZXW_ZJ_PHONELINK_TYPE_KEY, "");
            Log.i(TAG, "handleCarPlayCommand CMD_MIC_START mZlinkType: " + recordValue);
            if ("hicar_wireless".equals(recordValue) || "hicar_wired".equals(recordValue) || "auto_wireless".equals(recordValue) || "auto_wired".equals(recordValue) || (callback2 = this.mCallBack) == null) {
                return;
            }
            callback2.onCarPlayMicStateChanged(1);
            return;
        }
        if ("CMD_MIC_STOP".equals(str)) {
            String recordValue2 = this.mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SYS_ZXW_ZJ_PHONELINK_TYPE_KEY, "");
            Log.i(TAG, "handleCarPlayCommand CMD_MIC_STOP mZlinkType: " + recordValue2);
            if ("hicar_wireless".equals(recordValue2) || "hicar_wired".equals(recordValue2) || "auto_wireless".equals(recordValue2) || "auto_wired".equals(recordValue2) || (callback = this.mCallBack) == null) {
                return;
            }
            callback.onCarPlayMicStateChanged(0);
        }
    }

    public void onStartCarPlayMode() {
        if (this.mCarPlayMainPageShow && getCarPlayCallState() == 0) {
            this.mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue(), this.mCarPlayCallback);
            this.mContext.sendMode(EventUtils.eSrcMode.SRC_CARPLAY, false);
            this.mContext.sendPlayState(true);
        }
    }

    public void onSetHiCarStatus(String str) {
        Callback callback;
        Log.i(TAG, "onSetHiCarStatus: status = " + str);
        if ("MAIN_PAGE_SHOW".equals(str)) {
            this.mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue(), this.mHiCarCallback);
            this.mContext.sendMode(EventUtils.eSrcMode.SRC_CARPLAY, true);
            this.mContext.sendPlayState(true);
            this.mContext.setValidModeInfor("", "HiCar", true);
            return;
        }
        if ("MAIN_PAGE_HIDDEN".equals(str)) {
            return;
        }
        if ("CONNECTED".equals(str)) {
            this.mContext.setCarPlayConnectStatus(true);
            setHiCarConnectStatus(true);
            return;
        }
        if ("DISCONNECT".equals(str)) {
            this.mContext.setCarPlayConnectStatus(false);
            setHiCarConnectStatus(false);
            String str2 = SystemProperties.get(ZXWZlinkManage.ZXW_PHONELINK_TYPE, "");
            Log.i(TAG, "onSetHiCarStatus strZlinkType: " + str2);
            if ("hicar_wireless".equals(str2)) {
                SystemProperties.set(ZXWZlinkManage.ZXW_PHONELINK_TYPE, "");
                return;
            }
            return;
        }
        if ("HUAWEI_PHONE_CALL_ON".equals(str)) {
            Intent intent = new Intent();
            intent.setAction("AUTONAVI_STANDARD_BROADCAST_RECV");
            intent.putExtra("KEY_TYPE", 10047);
            intent.putExtra("EXTRA_CASUAL_MUTE", 1);
            setHiCarCallStatus(true);
            this.mContext.sendBroadcast(intent);
            this.mContext.sendLetterTelephoneState((byte) 4);
            return;
        }
        if ("HUAWEI_PHONE_CALL_OFF".equals(str)) {
            Intent intent2 = new Intent();
            intent2.setAction("AUTONAVI_STANDARD_BROADCAST_RECV");
            intent2.putExtra("KEY_TYPE", 10047);
            intent2.putExtra("EXTRA_CASUAL_MUTE", 0);
            setHiCarCallStatus(false);
            this.mContext.sendBroadcast(intent2);
            EventService eventService = this.mContext;
            eventService.sendLetterTelephoneState((byte) eventService.GetBTStatus());
            return;
        }
        if ("EVENT_DEVICE_MIC_REQUEST".equals(str)) {
            Callback callback2 = this.mCallBack;
            if (callback2 != null) {
                callback2.onHiCarMicStateChanged(1);
                return;
            }
            return;
        }
        if (!"EVENT_DEVICE_MIC_RELEASE".equals(str) || (callback = this.mCallBack) == null) {
            return;
        }
        callback.onHiCarMicStateChanged(0);
    }

    public static void setCarPlayMuteState(Context context, boolean z) {
        Log.d(TAG, "setCarPlayMuteState " + z);
        Intent intent = new Intent("com.zjinnova.zlink");
        if (z) {
            intent.putExtra("command", "SILENT");
        } else {
            intent.putExtra("command", "SILENT_BREAK");
        }
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void startCarPlayService(Context context, boolean z) {
        Log.d(TAG, "startCarPlayService " + z);
        Intent intent = new Intent("com.zjinnova.zlink");
        if (z) {
            intent.setFlags(32);
            intent.putExtra("command", "ACTION_ENTER");
        } else {
            intent.putExtra("command", "ACTION_EXIT");
        }
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void setHiCarConnectStatus(boolean z) {
        Log.i(TAG, "setHiCarConnectStatus: isConnect = " + z);
        this.mIsHiCarConnected = z;
        SystemProperties.set("Sys_HiCar_Connect_Status", z ? "1" : "0");
    }

    public boolean getHiCarConnected() {
        return this.mIsHiCarConnected;
    }

    public void setHiCarCallStatus(boolean z) {
        Log.i(TAG, "setHiCarCallStatus: isCalled = " + z);
        this.mIsHiCarCalled = z;
    }

    public boolean getHiCarCalled() {
        return this.mIsHiCarCalled;
    }

    public static void startZlinkMainActivity(Context context, String str, String str2) {
        Log.i(TAG, "startZlinkMainActivity page: " + str + ", feature = " + str2);
        Intent intent = new Intent();
        intent.setAction("zjinnova.android.intent.action.ZLINK_MAIN");
        intent.putExtra("page", str);
        intent.putExtra("feature", str2);
        context.startActivity(intent);
    }

    public void startZlinkActivity(Context context) {
        String recordValue = this.mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SYS_ZXW_ZJ_PHONELINK_TYPE_KEY, "");
        Log.i(TAG, "startZlinkActivity mZlinkType: " + recordValue);
        int i = SystemProperties.getInt("Sys_HiCar_Connect_Status", 0);
        Log.i(TAG, "startZlinkActivity iHiCarStatus: " + i);
        if (i == 1 || "hicar_wireless".equals(recordValue) || "hicar_wired".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, "com.zjinnova.zlink", EventUtils.HICAR_MODE_CONNECTED_CLASS_NAME);
            return;
        }
        if ("auto_wired".equals(recordValue) || "auto_wireless".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, "com.zjinnova.zlink", EventUtils.ANDROID_AUTO_MODE_CONNECTED_CLASS_NAME);
            return;
        }
        if ("airplay_wired".equals(recordValue) || "airplay_wireless".equals(recordValue) || "android_mirror_wired".equals(recordValue) || "android_mirror_wireless".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, "com.zjinnova.zlink", EventUtils.MIRROR_MODE_CONNECTED_CLASS_NAME);
        } else if ("dlna_wired".equals(recordValue) || "dlna_wireless".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, "com.zjinnova.zlink", EventUtils.DLNA_MODE_CONNECTED_CLASS_NAME);
        } else {
            EventUtils.startActivityIfNotRuning(context, "com.zjinnova.zlink", EventUtils.CARPLAY_MODE_CONNECTED_CLASS_NAME);
        }
    }

    public void displayIcon(boolean z, String str, String str2) {
        Log.i(TAG, "displayIcon hide: " + z + ", packageNeme = " + str);
        Log.i(TAG, "displayIcon hide: " + z + ", className = " + str2);
        try {
            this.mContext.getPackageManager().setComponentEnabledSetting(new ComponentName(str, str2), z ? 2 : 1, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private class ReadThread extends Thread {
        boolean running = true;
        private boolean bZj_MicStatus = false;

        public ReadThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (this.running) {
                try {
                    boolean z = SystemProperties.getBoolean("vendor.audio.hu.mic", false);
                    if (this.bZj_MicStatus != z) {
                        this.bZj_MicStatus = z;
                        ZlinkManage.this.notifySysZjPhoneMicState(z);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                SystemClock.sleep(300L);
            }
        }

        public void stopThread() {
            this.running = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySysZjPhoneMicState(boolean z) {
        Log.i(TAG, "notifySysZjPhoneMicState state: " + z);
        String str = SystemProperties.get("sys.bluetooth.role", "");
        if (z) {
            EventUtils.sendCarPlayPhoneStatusBroadcastEvt(this.mContext, 1);
            if ("device".equals(str)) {
                SystemProperties.set("vendor.audio.hu.aec", "true");
                return;
            }
            return;
        }
        if ("device".equals(str)) {
            SystemProperties.set("vendor.audio.hu.aec", "false");
        }
        EventUtils.sendCarPlayPhoneStatusBroadcastEvt(this.mContext, 0);
    }

    public void setZlinkFunctionDisable() {
        if (this.mContext.getUINumber() == 330) {
            SystemProperties.set("rw.zlink.disable.features", "dyzqrhice");
        } else if (this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_HUAWEI_HICAR_KEY, 1) == 1) {
            SystemProperties.set("rw.zlink.disable.features", "ldyzqrce");
        } else {
            SystemProperties.set("rw.zlink.disable.features", "ldyzqrhice");
        }
        EventUtils.killProcess("com.zjinnova.zlink", this.mContext);
    }

    public void setDisplayIconShowHide(long j) {
        this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZlinkManage.3
            @Override // java.lang.Runnable
            public void run() {
                new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZlinkManage.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ZlinkManage.this.setZlinkFunctionDisable();
                        try {
                            Log.i(ZlinkManage.TAG, "startService zlink Service");
                            Intent intent = new Intent();
                            intent.setPackage("com.zjinnova.zlink");
                            intent.setAction("zjinnova.android.intent.action.ZLINK_SERVICE");
                            ZlinkManage.this.mContext.startService(intent);
                        } catch (Exception unused) {
                        }
                    }
                }).start();
            }
        }, j);
    }

    public void setCarPlayValidModeInfor(boolean z) {
        String str;
        String str2 = SystemProperties.get(ZXWZlinkManage.ZXW_PHONELINK_TYPE, "");
        Log.i(TAG, "setCarPlayValidModeInfor strZlinkType: " + str2);
        if (str2 == null || this.mContext.getValidMode() != EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
            return;
        }
        if (str2 == null || str2.length() != 0) {
            if ("hicar_wireless".equals(str2) || "hicar_wired".equals(str2)) {
                str = "HUAWEI HiCar";
            } else if ("auto_wireless".equals(str2) || "auto_wired".equals(str2)) {
                str = "Android Auto";
            } else if ("airplay_wireless".equals(str2) || "airplay_wired".equals(str2)) {
                str = "Airplay";
            } else {
                str = "dlna_wireless".equals(str2) ? "DLNA" : "Carplay";
            }
            if (this.mContext.getCustomerType() == 53 && EventApp.getOrientation() == 1) {
                str = "PhoneLink";
            }
            this.mContext.setValidModeInfor(str, "", z);
        }
    }

    private void sendKeyCodeToCarplay(int i) {
        Intent intent = new Intent();
        intent.setAction("com.zjinnova.zlink");
        intent.putExtra("command", "REQ_SPEC_FUNC_CMD");
        intent.putExtra("specFuncCode", i);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendZlinkDisConnect() {
        this.mContext.sendBroadcast(new Intent("com.zjinnova.zlink.action.DISCONNECT"));
    }
}
