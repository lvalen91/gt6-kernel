package com.szchoiceway.eventcenter.manager;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.RemoteException;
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
public class ZXWZlinkManage {
    public static final String ACTION_CARPLAY_MESSAGE = "com.szchoiceway.zxwlink";
    public static final String EXTRA_CARPLAY_ARTIST = "artist";
    public static final String EXTRA_CARPLAY_CMD = "command";
    public static final String EXTRA_CARPLAY_DURATION = "duration";
    public static final String EXTRA_CARPLAY_MESSAGE = "status";
    public static final String EXTRA_CARPLAY_PHONE_MODE = "phoneMode";
    public static final String EXTRA_CARPLAY_PHONE_TYPE = "phoneType";
    public static final String EXTRA_CARPLAY_POSITION = "position";
    public static final String EXTRA_CARPLAY_TITLE = "title";
    public static final int KEYCODE_HOME_PAGE = 1508;
    public static final int KEYCODE_LEFT_TURN = 1501;
    public static final int KEYCODE_REQUESTUI_MAP = 1504;
    public static final int KEYCODE_REQUESTUI_MUSIC = 1506;
    public static final int KEYCODE_REQUESTUI_NOWPLAYING = 1507;
    public static final int KEYCODE_REQUESTUI_PHONECALL = 1505;
    public static final int KEYCODE_RIGHT_TURN = 1502;
    public static final int KEYCODE_SPEECH_ON = 1500;
    private static final String TAG = "ZXWZlinkManage";
    public static final String ZXW_LINK_DISABLE_FEATURES = "persist.zxwlink.disable.features";
    public static final String ZXW_PHONELINK_TYPE = "zj.phonelink.type";
    private Callback mCallBack;
    private EventService mContext;
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();
    public boolean mIsHiCarConnected = false;
    public boolean mIsHiCarCalled = false;
    public boolean mPlayStatus = false;
    private boolean mFirstSetVolume = true;
    private int mVolume = -1;
    private String mTitle = "";
    private String mArtist = "";
    public int carPlayCallState = 0;
    public boolean mCarPlayMainPageShow = false;
    public ICallbackfn.Stub mCarPlayCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.manager.ZXWZlinkManage.1
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
        }
    };

    public interface Callback {
        void onCarPlayMicStateChanged(int i);

        void onHiCarMicStateChanged(int i);
    }

    public ZXWZlinkManage(EventService eventService) {
        this.mContext = eventService;
        Log.i(TAG, "ZXWZlinkManage mContext: " + this.mContext);
        setZlinkFunctionDisable();
        registerReceiver();
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (this.mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.szchoiceway.zxwlink");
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
    }

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.szchoiceway.zxwlink")) {
                String stringExtra = intent.getStringExtra("status");
                String stringExtra2 = intent.getStringExtra("command");
                String stringExtra3 = intent.getStringExtra("phoneMode");
                String stringExtra4 = intent.getStringExtra("phoneType");
                String stringExtra5 = intent.getStringExtra(ZXWZlinkManage.EXTRA_CARPLAY_TITLE);
                String stringExtra6 = intent.getStringExtra(ZXWZlinkManage.EXTRA_CARPLAY_ARTIST);
                Log.d(ZXWZlinkManage.TAG, "Carplay strStatus " + stringExtra);
                Log.d(ZXWZlinkManage.TAG, "Carplay strCommand " + stringExtra2);
                Log.d(ZXWZlinkManage.TAG, "Carplay strPhoneMode " + stringExtra3);
                Log.d(ZXWZlinkManage.TAG, "Carplay strPhoneType " + stringExtra4);
                Log.d(ZXWZlinkManage.TAG, "Carplay title " + stringExtra5 + ", artist: " + stringExtra6);
                ZXWZlinkManage.this.handleCarPlayStatus(stringExtra, stringExtra3, stringExtra5, stringExtra6);
                ZXWZlinkManage.this.handleCarPlayCommand(stringExtra2);
            }
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }

    public void handleCarPlayStatus(String str, String str2, String str3, String str4) {
        if ("MAIN_PAGE_SHOW".equals(str)) {
            this.mCarPlayMainPageShow = true;
            this.mContext.sendCarPlayCallStateToMcu(this.carPlayCallState);
            return;
        }
        if ("MAIN_PAGE_HIDDEN".equals(str)) {
            this.mCarPlayMainPageShow = false;
            return;
        }
        if ("EXIT".equals(str)) {
            return;
        }
        if ("CONNECTED".equals(str)) {
            Log.i(TAG, "handleCarPlayStatus phoneMode: " + str2);
            if (!"carplay_wireless".equals(str2)) {
                "carplay_wired".equals(str2);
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
            this.carPlayCallState = 1;
            this.mContext.sendCarPlayCallStateToMcu(1);
            this.mContext.sendLetterTelephoneState((byte) 4);
            this.mContext.setCarPlayCallStatus(true);
            setCarplayPhoneStatus(true);
            this.mContext.disableStandyMode();
            this.mContext.disableBlackScreen();
            return;
        }
        if ("PHONE_CALL_OFF".equals(str)) {
            this.carPlayCallState = 0;
            this.mContext.sendCarPlayCallStateToMcu(0);
            EventService eventService = this.mContext;
            eventService.sendLetterTelephoneState((byte) eventService.GetBTStatus());
            this.mContext.setCarPlayCallStatus(false);
            setCarplayPhoneStatus(false);
            return;
        }
        if ("MAIN_AUDIO_START".equals(str)) {
            onStartCarPlayMode();
            this.mPlayStatus = true;
            this.mTitle = str3;
            this.mArtist = str4;
            setCarPlayValidModeInfor(true, str3, str4);
            return;
        }
        if ("MAIN_AUDIO_STOP".equals(str)) {
            this.mPlayStatus = false;
            this.mTitle = str3;
            this.mArtist = str4;
            setCarPlayValidModeInfor(false, str3, str4);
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
            if (this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false)) {
                this.mVolume = audioManager.getStreamVolume(3);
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

    public boolean getCarPlayPlayStatus() {
        return this.mPlayStatus;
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
        Log.i(TAG, "onStartCarPlayMode mCarPlayMainPageShow: " + this.mCarPlayMainPageShow);
        Log.i(TAG, "onStartCarPlayMode getCarPlayConnectStatus: " + this.mContext.getCarPlayConnectStatus());
        if (this.mCarPlayMainPageShow && this.mContext.getCarPlayConnectStatus() && this.mContext.getValidMode() != EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
            this.mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue(), this.mCarPlayCallback);
            this.mContext.sendMode(EventUtils.eSrcMode.SRC_CARPLAY, true);
            this.mContext.sendPlayState(true);
        }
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
        if ("hicar_wireless".equals(recordValue) || "hicar_wired".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, EventUtils.ZXW_HICAR_PACKAGE_NAME, EventUtils.ZXW_HICAR_CLASS_NAME);
        } else if ("auto_wired".equals(recordValue) || "auto_wireless".equals(recordValue)) {
            EventUtils.startActivityIfNotRuning(context, EventUtils.ZXW_ANDROID_AUTO_PACKAGE_NAME, EventUtils.ZXW_ANDROID_AUTO_CLASS_NAME);
        } else {
            EventUtils.startActivityIfNotRuning(context, "com.szchoiceway.zxwlink", EventUtils.ZXW_CARPLAY_CLASS_NAME);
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

    private void notifySysZjPhoneMicState(boolean z) {
        Log.i(TAG, "notifySysZjPhoneMicState state: " + z);
        String str = SystemProperties.get("sys.bluetooth.role", "");
        if (z) {
            EventUtils.sendCarPlayPhoneStatusBroadcastEvt(this.mContext, 1);
            if ("dual".equals(str)) {
                return;
            }
            SystemProperties.set("vendor.audio.hu.aec", "true");
            return;
        }
        if (!"dual".equals(str)) {
            SystemProperties.set("vendor.audio.hu.aec", "false");
        }
        EventUtils.sendCarPlayPhoneStatusBroadcastEvt(this.mContext, 0);
    }

    public void setZlinkFunctionDisable() {
        int recordInteger = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SET_CARPLAY_WIRED_ENABLE, 0);
        Log.i(TAG, "setZlinkFunctionDisable iCarplayWiredEnable: " + recordInteger);
        String str = recordInteger == 0 ? "ldyzqrce" : "dyzqrce";
        if (Build.MODEL.contains("rk3562_t")) {
            str = "wlabdyqhice";
        }
        String str2 = SystemProperties.get(ZXW_LINK_DISABLE_FEATURES, "");
        Log.i(TAG, "setZlinkFunctionDisable strDisable: " + str + ", strDisableOld: " + str2);
        if (str2.equals(str)) {
            return;
        }
        SystemProperties.set(ZXW_LINK_DISABLE_FEATURES, str);
        EventUtils.killProcess("com.szchoiceway.zxwlink", this.mContext);
        EventUtils.killProcess(EventUtils.ZXW_ANDROID_AUTO_PACKAGE_NAME, this.mContext);
    }

    public void setDisplayIconShowHide(long j) {
        this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZXWZlinkManage.2
            @Override // java.lang.Runnable
            public void run() {
                new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZXWZlinkManage.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ZXWZlinkManage.this.setZlinkFunctionDisable();
                    }
                }).start();
            }
        }, j);
    }

    public void setCarPlayValidModeInfor(boolean z, String str, String str2) {
        String str3 = SystemProperties.get(ZXW_PHONELINK_TYPE, "");
        Log.i(TAG, "setCarPlayValidModeInfor strZlinkType: " + str3);
        if (str3 != null && this.mContext.getCarPlayConnectStatus() && this.mContext.getValidMode() == EventUtils.eSrcMode.SRC_CARPLAY.getIntValue()) {
            if (str3 == null || str3.length() != 0) {
                if (!"hicar_wireless".equals(str3) && !"hicar_wired".equals(str3) && !"auto_wireless".equals(str3) && !"auto_wired".equals(str3) && !"airplay_wireless".equals(str3) && !"airplay_wired".equals(str3)) {
                    "dlna_wireless".equals(str3);
                }
                if (this.mContext.getCustomerType() == 53) {
                    EventApp.getOrientation();
                }
                if ((str != null && str.length() != 0) || (str2 != null && str2.length() != 0)) {
                    if (str == null) {
                        str = "";
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    this.mContext.setValidModeInfor(str, str2, z);
                    return;
                }
                this.mContext.setValidModeInfor("", "", z);
            }
        }
    }

    public void sendNightMode(boolean z) {
        if (z) {
            this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.zxwlink.action.OUT_DARK_START"), UserHandle.ALL);
        } else {
            this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.zxwlink.action.OUT_DARK_STOP"), UserHandle.ALL);
        }
    }

    public void sendAccStatus(boolean z) {
        if (z) {
            this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.zxwlink.action.POWER_ON"), UserHandle.ALL);
        } else {
            this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.zxwlink.action.POWER_OFF"), UserHandle.ALL);
        }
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

    public void sendKeyCodeToCarplay(int i) {
        Log.i(TAG, "sendKeyCodeToCarplay keyCode: " + i);
        Intent intent = new Intent("com.szchoiceway.zxwlink");
        intent.putExtra("command", "REQ_SPEC_FUNC_CMD");
        intent.putExtra("specFuncCode", i);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void setBackcarStartMuteState(Context context, boolean z) {
        Log.d(TAG, "setBackcarStartMuteState bBreak: " + z);
        Intent intent = new Intent("com.szchoiceway.zxwlink.action.BACKCAR_START");
        intent.putExtra("audio_break", z);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void setBackcarEndState(Context context) {
        Log.d(TAG, "setBackcarEndState: ");
        context.sendBroadcastAsUser(new Intent("com.szchoiceway.zxwlink.action.BACKCAR_STOP"), UserHandle.ALL);
    }
}
