package com.szchoiceway.eventcenter;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.eventcenter.AccEvent.Utils;
import com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar;
import com.szchoiceway.eventcenter.manager.ZXWZlinkManage;
import com.szchoiceway.eventcenter.manager.ZlinkManage;
import com.szchoiceway.eventcenter.utils.ThreadUtil;

/* JADX INFO: loaded from: classes.dex */
public class EvtModel extends BroadcastReceiver {
    public static final String ACTION_3RD_MUSIC_APK_START = "com.szchoiceway.ACTION_3RD_MUSIC_APK_START";
    public static final String ACTION_CARPLAY_DISABLE_AP = "com.zjinnova.zlink.action.DISABLE_AP";
    public static final String ACTION_CARPLAY_ENABLE_AP = "com.zjinnova.zlink.action.ENABLE_AP";
    private static final String ACTION_CLD_VOICE_PROTOCOL = "android.NaviOne.voiceprotocol";
    public static final String ACTION_CONFIG_GET_DATA = "com.szchoiceway.eventcenter.GET_DATA_REQ";
    public static final String ACTION_CONFIG_RESPONSE_DATA = "com.szchoiceway.eventcenter.GET_DATA_RES";
    public static final String ACTION_CONFIG_WRITE_DATA = "com.szchoiceway.eventcenter.WRITE_DATA";
    public static final String ACTION_DABPLAYER_MESSAGE = "com.ex.dabplayer.pad";
    private static final String ACTION_MORE_SETTINGS = "com.szchoiceway.NaviSettings.MoreSetting";
    private static final String ACTION_NAVI_BACKGROUND = "com.mxnavi.mxnavi.CMD_NAVI_BACKGROUND";
    private static final String ACTION_NAVI_STOPPED = "com.mxnavi.mxnavi.CMD_NAVI_STOPPED";
    public static final String ACTION_SETTINGS_FACTORY_RESET = "com.android.settings.action.FactoryReset";
    public static final String ACTION_SHOW_HIDE_NAV_BAR = "com.szchoiceway.ACTION_SHOW_HIDE_NAV_BAR";
    public static final String ACTION_SYSTEMUI_TO_APP_DATA = "android.systemui.toapp.data";
    public static final String ACTION_SYSTEM_REBOOT = "com.szchoiceway.eventcenter.action.Reboot";
    public static final String ACTION_TEST_RADAR = "com.szchoiceway.ACTION_TEST_RADAR";
    public static final String BROADCAST_APP_QUIT = "net.easyconn.app.quit";
    public static final String BROADCAST_BT_A2DP_ACQUIRE = "net.easyconn.a2dp.acquire";
    public static final String BROADCAST_BT_A2DP_RELEASE = "net.easyconn.a2dp.release";
    public static final String BROADCAST_BT_CHECKSTATUS = "net.easyconn.bt.checkstatus";
    public static final String BROADCAST_BT_CONNECT = "net.easyconn.bt.connect";
    public static final String BROADCAST_BT_CONNECTED = "net.easyconn.bt.connected";
    public static final String BROADCAST_BT_NOT_CONNECTED = "net.easyconn.bt.notconnected";
    public static final String BROADCAST_BT_OPENED = "net.easyconn.bt.opened";
    public static final String BROADCAST_CHANGE_MODE = "net.easyconn.app.changemode";
    public static final String BROADCAST_CONNECTION_BREAK = "net.easyconn.connection.break";
    public static final String BROADCAST_EASYCONN_OPEN = "net.easyconn.app.open";
    public static final String BROADCAST_EASYCONN_RESUME = "net.easyconn.app.resume";
    public static final String BROADCAST_MIUDRIVE_A2DP_ACQUIRE = "com.didi365.showscreen.a2dp.acquire";
    public static final String BROADCAST_MIUDRIVE_A2DP_RELEASE = "com.didi365.showscreen.a2dp.release";
    public static final String BROADCAST_MIUDRIVE_ADD_VOL = "com.didi365.miudrive.navi.action.add_volume";
    public static final String BROADCAST_MIUDRIVE_CLOSE_VOICE = "com.yecon.action.closevoice";
    public static final String BROADCAST_MIUDRIVE_ONPAUSE = "com.didi365.miudrive.navi.main.onPause";
    public static final String BROADCAST_MIUDRIVE_ONRESUME = "com.didi365.miudrive.navi.main.onResume";
    public static final String BROADCAST_MIUDRIVE_ONSTATR = "com.didi365.miudrive.navi.main.onStart";
    public static final String BROADCAST_MIUDRIVE_ONSTOP = "com.didi365.miudrive.navi.main.onStop";
    public static final String BROADCAST_MIUDRIVE_OPEN_VOICE = "com.yecon.action.openvoice";
    public static final String BROADCAST_MIUDRIVE_SUB_VOL = "com.didi365.miudrive.navi.action.abate_volume";
    public static final String BROADCAST_RADIO_FREQUENCY_EVENT = "com.szchoiceway.radio.frequency";
    public static final String BROADCAST_RADIO_FREQUENCY_EVENT_EXTRA = "com.szchoiceway.radio.frequency_extra";
    public static final String EXTRA_CARPLAY_DATA_KEY = "key";
    public static final String EXTRA_CARPLAY_DATA_VALUE = "value";
    public static final String EXTRA_CONFIG_DATA_KEY = "key";
    public static final String EXTRA_CONFIG_DATA_VALUE = "value";
    public static final String EXTRA_DABPLAYER_STATE = "state";
    public static final String HBCP_HANGUP_EVENT = "com.szchoiceway.btsuite.HBCP_HANGUP_EVENT";
    public static final String MIUDRIVE_DEVICE_CONNECTED = "com.didi365.miudrive.navi.usb_connected";
    public static final String MIUDRIVE_DEVICE_DISCONNECTED = "com.didi365.miudrive.navi.usb_disconnect";
    private static final String TAG = "EvtModel";
    public static final String TXZ_TO_TXZ_KILLPROCESS = "com.txznet.TXZSDKDemo.TXZ_TO_TXZ_KILLPROCESS";
    public static final String TXZ_TO_TXZ_KILLPROCESS_EXTRA = "com.txznet.TXZSDKDemo.TXZ_TO_TXZ_KILLPROCESS_EXTRA";
    public static final String ZXW_ARM_UPGRADE = "com.zxw.upgrade";
    public static final String ZXW_MUSIC_PLAYFILE_EVT = "com.choiceway.musicplayer.ZXW_MUSIC_PLAYFILE_EVT";
    public static final String ZXW_MUSIC_PLAYFILE_EVT_EXTRA = "com.szchoiceway.musicplayer.ZXW_MUSIC_PLAYFILE_EVT_EXTRA";
    public static final String ZXW_MUSIC_PLAYINFOR_TYPE = "com.choiceway.musicplayer.ZXW_MUSIC_PLAYINFOR_TYPE";
    public static final String ZXW_MUSIC_PLAY_ALBUM_EVT = "com.choiceway.musicplayer.ZXW_MUSIC_PLAY_ALBUM_NAME_EVT";
    public static final String ZXW_MUSIC_PLAY_ALBUM_EVT_EXTRA = "com.szchoiceway.musicplayer.ZXW_MUSIC_PLAY_ALBUM_NAME_EVT_EXTRA";
    public static final String ZXW_MUSIC_PLAY_ARTIST_EVT = "com.choiceway.musicplayer.ZXW_MUSIC_PLAY_ARTIST_NAME_EVT";
    public static final String ZXW_MUSIC_PLAY_ARTIST_EVT_EXTRA = "com.szchoiceway.musicplayer.ZXW_MUSIC_PLAY_ARTIST_NAME_EVT_EXTRA";
    public static final String ZXW_MUSIC_PLAY_SONG_EVT = "com.choiceway.musicplayer.ZXW_MUSIC_PLAY_SONG_NAME_EVT";
    public static final String ZXW_MUSIC_PLAY_SONG_EVT_EXTRA = "com.szchoiceway.musicplayer.ZXW_MUSIC_PLAY_SONG_NAME_EVT_EXTRA";
    public static final String ZXW_RELOAD_TOUCH_KEY_CFG = "com.choiceway.FatUtils.ZXW_RELOAD_TOUCH_KEY_CFG";
    public static final String ZXW_TOUCH_LEARN_ID = "com.choiceway.FatUtils.ZXW_TOUCH_LEARN_ID";
    public static final String ZXW_TOUCH_LEARN_ID_EXTRA = "com.choiceway.FatUtils.ZXW_TOUCH_LEARN_ID_EXTRA";
    private static CarAirState mCarAirState;
    protected static EventService mContext;
    private static int mVolume;
    protected boolean register = false;
    protected boolean isBackupEnable = true;
    protected long mPostTickCount = 0;
    private String ZXW_REVERSE_BLACK_STATE = "com.szchoiceway.EventCenter.REVERSE.BlackState";
    private String EXTRA_BLACK_STATE = "Extra_Black_State";
    private String EXTRA_REVERSE_START = "Extra_Reverse_Start";
    private String ACTION_REVERSE_ON_TEST = "android.intent.action.REVERSE_ON_TEST";
    private String ACTION_REVERSE_OVER_TEST = "android.intent.action.REVERSE_OVER_TEST";
    private String ACTION_TOUCH_CALIBRATION = "com.szchoiceway.eventcenter.touch_calibration";
    private String ACTION_SWITCH_SPLITSCREEN = "com.szchoiceway.eventcenter.switch_Splitscreen";
    private String ACTION_SWITCH_HOME = "com.szchoiceway.eventcenter.switch_Home";
    private String ACTION_MCU_VCOM_AVDD_MESSAGE = "com.szchoiceway.eventcenter.MCU_VCOM_AVDD_MESSAGE";
    public Runnable navRunable = new Runnable() { // from class: com.szchoiceway.eventcenter.EvtModel.2
        @Override // java.lang.Runnable
        public void run() {
            EvtModel.mContext.showNavToolBar(EvtModel.mContext.mTopClassName, EvtModel.mContext.mIsInMultiWindowMode, EvtModel.mContext.mVideoFull);
        }
    };
    public Runnable navOptionRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.EvtModel.3
        @Override // java.lang.Runnable
        public void run() {
            EvtModel.mContext.mEventHandler.removeCallbacks(EvtModel.this.navRunable);
            EvtModel.mContext.mEventHandler.postDelayed(EvtModel.this.navRunable, CustomStatusbar.time);
            EvtModel.mContext.setNavTimeHideFlag(false);
        }
    };
    private boolean isPhoneLinkA2dp = false;
    private ICallbackfn.Stub mPhoneLinkCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.EvtModel.4
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
            if (i != 4097) {
                return;
            }
            EvtModel.this.isPhoneLinkA2dp = false;
            if (i3 == EventUtils.eSrcMode.SRC_BT.getIntValue() || i3 == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                return;
            }
            EvtModel.mContext.sendBroadcast(new Intent(EvtModel.BROADCAST_CHANGE_MODE), EventUtils.PERMISSION_CHOICEWAY_BROADCAST);
        }
    };
    private ICallbackfn.Stub mCarPlayCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.EvtModel.5
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
            if (i == 4097 && !EvtModel.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CARAUTO_RADIO_RUNNING, false)) {
                ZlinkManage.setCarPlayMuteState(EvtModel.mContext, true);
            }
        }
    };
    private ICallbackfn.Stub mDABCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.EvtModel.6
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
        }
    };
    private ICallbackfn.Stub mCarMediaCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.eventcenter.EvtModel.7
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return true;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
            if (i != 4098) {
                return;
            }
            Log.i(EvtModel.TAG, "EVENT_KEY_EVENT lParam = " + i3);
            if (i3 == 2) {
                if (EvtModel.mContext != null) {
                    EvtModel.mContext.sendKeyDownUpSync(87);
                }
            } else if (i3 == 3) {
                if (EvtModel.mContext != null) {
                    EvtModel.mContext.sendKeyDownUpSync(88);
                }
            } else if (i3 == 6 && EvtModel.mContext != null) {
                EvtModel.mContext.sendKeyDownUpSync(85);
            }
        }
    };

    public EvtModel(EventService eventService) {
        mContext = eventService;
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
            intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
            intentFilter.addAction(EventUtils.HBCP_EVT_AV_STATUS);
            intentFilter.addAction(EventUtils.ACTION_MCU_CMD_EVENT);
            intentFilter.addAction(EventUtils.ACTION_CHANGE_MODE_EVENT);
            intentFilter.addAction("android.intent.action.DATE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            intentFilter.addAction(ACTION_NAVI_BACKGROUND);
            intentFilter.addAction(ACTION_NAVI_STOPPED);
            intentFilter.addAction(EventUtils.ACTION_NAVI_START_PLAY_SOUND);
            intentFilter.addAction(EventUtils.ACTION_NAVI_STOP_PLAY_SOUND);
            intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
            intentFilter.addAction(ACTION_SYSTEMUI_TO_APP_DATA);
            intentFilter.addAction(BROADCAST_MIUDRIVE_ONSTATR);
            intentFilter.addAction(BROADCAST_MIUDRIVE_ONRESUME);
            intentFilter.addAction(BROADCAST_MIUDRIVE_ONPAUSE);
            intentFilter.addAction(BROADCAST_MIUDRIVE_ONSTOP);
            intentFilter.addAction(BROADCAST_MIUDRIVE_A2DP_ACQUIRE);
            intentFilter.addAction(BROADCAST_MIUDRIVE_A2DP_RELEASE);
            intentFilter.addAction(BROADCAST_MIUDRIVE_ADD_VOL);
            intentFilter.addAction(BROADCAST_MIUDRIVE_SUB_VOL);
            intentFilter.addAction(MIUDRIVE_DEVICE_CONNECTED);
            intentFilter.addAction(MIUDRIVE_DEVICE_DISCONNECTED);
            intentFilter.addAction(BROADCAST_EASYCONN_OPEN);
            intentFilter.addAction(BROADCAST_EASYCONN_RESUME);
            intentFilter.addAction(BROADCAST_BT_CHECKSTATUS);
            intentFilter.addAction(BROADCAST_BT_A2DP_ACQUIRE);
            intentFilter.addAction(BROADCAST_BT_A2DP_RELEASE);
            intentFilter.addAction(BROADCAST_APP_QUIT);
            intentFilter.addAction(BROADCAST_BT_CONNECT);
            intentFilter.addAction(ACTION_CARPLAY_ENABLE_AP);
            intentFilter.addAction(ACTION_CARPLAY_DISABLE_AP);
            intentFilter.addAction(ACTION_CONFIG_WRITE_DATA);
            intentFilter.addAction(ACTION_CONFIG_GET_DATA);
            intentFilter.addAction(EventUtils.ZXW_CAN_KEY_EVT);
            intentFilter.addAction(EventUtils.ACTION_SHOW_BOOT_LOGO);
            intentFilter.addAction(EventUtils.ZXW_CAN_WHEEL_TRACK_EVT);
            intentFilter.addAction(EventUtils.MCU_CAR_CAN_RADAR_INFO);
            intentFilter.addAction(EventUtils.CAR_RIGHT_SIGH_EVT);
            intentFilter.addAction(EventUtils.ZXW_CAN_AIR_DATA_EVT);
            intentFilter.addAction(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT);
            intentFilter.addAction(EventUtils.CAN_BASIC_EVT);
            intentFilter.addAction(EventUtils.ZXW_SYS_KEY_EVT);
            intentFilter.addAction(EventUtils.ACTION_CUR_PLAYER_STATE);
            intentFilter.addAction(HBCP_HANGUP_EVENT);
            intentFilter.addAction(EventUtils.ACTION_NAVIONE_NAVI2CCS);
            intentFilter.addAction(ACTION_CLD_VOICE_PROTOCOL);
            intentFilter.addAction(BROADCAST_RADIO_FREQUENCY_EVENT);
            intentFilter.addAction(ZXW_MUSIC_PLAYFILE_EVT);
            intentFilter.addAction(ZXW_MUSIC_PLAY_SONG_EVT);
            intentFilter.addAction(ZXW_MUSIC_PLAY_ARTIST_EVT);
            intentFilter.addAction(ZXW_MUSIC_PLAY_ALBUM_EVT);
            intentFilter.addAction(EventUtils.ACTION_UNISOUND_VOICE_START);
            intentFilter.addAction(EventUtils.ACTION_UNISOUND_VOICE_END);
            intentFilter.addAction(ACTION_3RD_MUSIC_APK_START);
            intentFilter.addAction(ACTION_TEST_RADAR);
            intentFilter.addAction(ZXW_TOUCH_LEARN_ID);
            intentFilter.addAction(ZXW_RELOAD_TOUCH_KEY_CFG);
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
            intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
            intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NAME);
            intentFilter.addAction(EventUtils.MCU_CAR_CAN_PLUG_IN_RADAR_INFO);
            intentFilter.addAction(EventUtils.ACTION_DVR_NOTIFY_CURMODE);
            intentFilter.addAction(TXZ_TO_TXZ_KILLPROCESS);
            intentFilter.addAction(EventUtils.RESQ_DVR_STATUS_ACTION);
            intentFilter.addAction(this.ZXW_REVERSE_BLACK_STATE);
            intentFilter.addAction(this.ACTION_REVERSE_ON_TEST);
            intentFilter.addAction(this.ACTION_REVERSE_OVER_TEST);
            intentFilter.addAction(ACTION_SHOW_HIDE_NAV_BAR);
            intentFilter.addAction("com.szchoiceway.test.name");
            intentFilter.addAction("com.szchoiceway.test.pos");
            intentFilter.addAction("com.szchoiceway.eventccenter.RecetnActivity.Resume");
            intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intentFilter.addAction(EventUtils.CAR_TULE_AVM_EVT);
            intentFilter.addAction(ZXW_ARM_UPGRADE);
            intentFilter.addAction("com.szchoiceway.SEND_CAR_DOOR_CMD");
            intentFilter.addAction(EventUtils.CAR_AUTOMATIC_PARKING);
            intentFilter.addAction(EventUtils.ZXW_CAN_XBS_INF_360_EVT);
            intentFilter.addAction(EventUtils.CAR_MAIN_VOL_EVT);
            intentFilter.addAction("com.szchoiceway.eventcenter.testbroadcast");
            intentFilter.addAction("com.szchoiceway.eventcenter.debug");
            intentFilter.addAction(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
            intentFilter.addAction(this.ACTION_TOUCH_CALIBRATION);
            intentFilter.addAction(this.ACTION_SWITCH_SPLITSCREEN);
            intentFilter.addAction(this.ACTION_SWITCH_HOME);
            intentFilter.addAction(EventUtils.ZXW_ACTION_TULE_360_EVT);
            intentFilter.addAction(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
            intentFilter.addAction(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT);
            intentFilter.addAction(EventUtils.CAR_TULE_XFY360_EVT);
            intentFilter.addAction(ACTION_SETTINGS_FACTORY_RESET);
            intentFilter.addAction(EventUtils.ACTION_LAUNCHER_KEY_CTRL);
            intentFilter.addAction(ACTION_MORE_SETTINGS);
            intentFilter.addAction("com.choiceway.dsp.action.SendDataToMcu");
            intentFilter.addAction(EventUtils.CAR_RICHAN_QIJUN19_360_EVT);
            intentFilter.addAction(EventUtils.ZXW_ACTION_CAR_360_EVT);
            intentFilter.addAction(EventUtils.ANIMATINO_STATE_EVT);
            intentFilter.addAction("com.linkswell.sxmradio.app");
            intentFilter.addAction(ACTION_DABPLAYER_MESSAGE);
            intentFilter.addAction("android.intent.action.WALLPAPER_CHANGED");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("com.szchoiceway.action.readdata");
            intentFilter.addAction("com.szchoiceway.eventcenter.Resert");
            intentFilter.addAction("com.szchoiceway.eventcenter.SHOW_NAV_BAR");
            intentFilter.addAction(EventUtils.IS_360CAMERA_START);
            intentFilter.addAction("android.net.wifi.WIFI_AP_STATE_CHANGED");
            intentFilter.addAction(EventUtils.SIDEBAR_FUNCTION_ACTION);
            intentFilter.addAction(EventUtils.ZXW_ACTION_USB_CAMERA);
            intentFilter.addAction(EventUtils.ACTION_HIDE_RIGHT_UI);
            intentFilter.addAction(EventUtils.ACTION_SHOW_RIGHT_UI);
            intentFilter.addAction(EventUtils.ACTION_START_SERVICE);
            intentFilter.addAction("com.szchoiceway.photoreader.activity.finsh");
            intentFilter.addAction(ACTION_SYSTEM_REBOOT);
            intentFilter.addAction(this.ACTION_MCU_VCOM_AVDD_MESSAGE);
            intentFilter.addAction(EventUtils.ACTION_KILL_THIRD_APP);
            intentFilter.addAction(EventUtils.ACTION_SHOW_TASK_LIST);
            intentFilter.addAction(EventUtils.ZXW_ACTION_CHANGE_BRIGHTNESS_SYSTEM);
            intentFilter.addAction(EventUtils.ZXW_ACTION_NOTIFICATION_CLICK_MUTE);
            intentFilter.addAction(EventUtils.ACTION_LAUNCHER_TO_EVENTCENTER_UIMODE_EVENT);
            intentFilter.addAction(EventUtils.ZXW_ACTION_REBOOT_SYS_REBOOT);
            intentFilter.addAction(EventUtils.ACTION_BT_MEDIA_BUTTON);
            intentFilter.addAction(EventUtils.CKLH_NAV_OPTION);
            intentFilter.addAction(EventUtils.ACTION_BACKCAR_MEDIA);
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            mContext.registerReceiver(this, intentFilter);
            this.register = true;
        }
        DebugLog.i(TAG, "registerReceiver");
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = mContext) != null) {
            eventService.unregisterReceiver(this);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        EventService eventService;
        EventService eventService2;
        EventService eventService3;
        EventService eventService4;
        String action = intent.getAction();
        Log.e(TAG, action + "------action");
        int i = 0;
        if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
            Log.e(TAG, intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME) + "------");
            int intExtra = intent.getIntExtra(EventUtils.INTENT_EXTRA_INT_KEYNAME, 0);
            EventService eventService5 = mContext;
            if (eventService5 != null) {
                if (intExtra >= 0 && intExtra <= 7) {
                    eventService5.sendBTState((byte) (intExtra & 255));
                }
                if (intExtra >= 4) {
                    mContext.disableStandyMode();
                    mContext.disableBlackScreen();
                    return;
                }
                return;
            }
            return;
        }
        if (action.equals("android.intent.action.DATE_CHANGED") || action.equals("android.intent.action.TIME_SET") || action.equals("android.intent.action.TIMEZONE_CHANGED") || action.equals("android.intent.action.TIME_TICK")) {
            EventService eventService6 = mContext;
            if (eventService6 != null) {
                eventService6.sendRTCTimer();
                return;
            }
            return;
        }
        if (action.equals(EventUtils.ACTION_MCU_CMD_EVENT)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.MCU_CMD_DATA);
            int intExtra2 = intent.getIntExtra(EventUtils.VW_KEY_DATA, 0);
            Log.d(TAG, "VW_KEY_DATA " + intExtra2);
            if (intExtra2 != 0 && (eventService4 = mContext) != null) {
                if (eventService4.getCanCarType() == 73 || mContext.getCanCarType() == 74 || mContext.getCanCarType() == 75) {
                    if (mContext.getAirSupplierID() == 4) {
                        mContext.sendNewSylphyAirKey(intExtra2);
                    } else {
                        mContext.sendCamryAirKey(intExtra2);
                    }
                } else {
                    mContext.sendVWAirKey(intExtra2);
                }
            }
            if (byteArrayExtra == null || byteArrayExtra.length <= 0 || (eventService3 = mContext) == null) {
                return;
            }
            eventService3.sendCmdData(byteArrayExtra);
            return;
        }
        String stringExtra = "";
        if (action.equals(EventUtils.HBCP_EVT_AV_STATUS)) {
            int intExtra3 = intent.getIntExtra(EventUtils.INTENT_EXTRA_INT_KEYNAME, 0);
            String stringExtra2 = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
            stringExtra = stringExtra2 != null ? stringExtra2 : "";
            Log.i(TAG, ZXWZlinkManage.EXTRA_CARPLAY_TITLE + stringExtra + "  val==  " + intExtra3);
            mContext.sendBTAVState(intExtra3, stringExtra);
            return;
        }
        if (action.equals(EventUtils.ACTION_CHANGE_MODE_EVENT)) {
            mContext.postRunModeActivity(intent.getIntExtra(EventUtils.ACTION_MODE_DATA, 0));
            return;
        }
        if (action.equals(EventUtils.ACTION_NAVI_START_PLAY_SOUND)) {
            DebugLog.i(TAG, "ACTION_NAVI_START_PLAY_SOUND");
            mContext.notifyNavPlaySoundEvent(true);
            return;
        }
        if (action.equals(EventUtils.ACTION_NAVI_STOP_PLAY_SOUND)) {
            DebugLog.i(TAG, "ACTION_NAVI_STOP_PLAY_SOUND");
            mContext.notifyNavPlaySoundEvent(false);
            return;
        }
        if (action.equals("android.intent.action.LOCALE_CHANGED")) {
            EventService eventService7 = mContext;
            if (eventService7 != null) {
                eventService7.sendBroadcast(new Intent(EventUtils.ACTION_LOCALE_CHANGED));
                mContext.onLocalChange();
                return;
            }
            return;
        }
        if (action.equals(BROADCAST_BT_CHECKSTATUS)) {
            DebugLog.i(TAG, "........... BROADCAST_BT_CHECKSTATUS ...........");
            if (mContext.GetBTStatus() >= 3) {
                Intent intent2 = new Intent();
                intent2.setAction(BROADCAST_BT_CONNECTED);
                context.sendBroadcast(intent2);
                return;
            } else {
                Intent intent3 = new Intent();
                intent3.setAction(BROADCAST_BT_OPENED);
                context.sendBroadcast(intent3);
                return;
            }
        }
        if (action.equals(BROADCAST_EASYCONN_OPEN) || action.equals(BROADCAST_MIUDRIVE_ONSTATR)) {
            DebugLog.i(TAG, "........... BROADCAST_EASYCONN_OPEN ...........");
            mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue(), this.mPhoneLinkCallback);
            mContext.sendMode(this.isPhoneLinkA2dp ? EventUtils.eSrcMode.SRC_BTMUSIC : EventUtils.eSrcMode.SRC_MUSIC, true);
            mContext.sendPlayState(true);
            return;
        }
        if (action.equals(BROADCAST_EASYCONN_RESUME) || action.equals(BROADCAST_MIUDRIVE_ONRESUME)) {
            DebugLog.i(TAG, "........... BROADCAST_EASYCONN_RESUME ...........");
            mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue(), this.mPhoneLinkCallback);
            mContext.sendMode(this.isPhoneLinkA2dp ? EventUtils.eSrcMode.SRC_BTMUSIC : EventUtils.eSrcMode.SRC_MUSIC, true);
            mContext.sendPlayState(true);
            return;
        }
        if (action.equals(BROADCAST_BT_A2DP_ACQUIRE) || action.equals(BROADCAST_MIUDRIVE_A2DP_ACQUIRE)) {
            DebugLog.i(TAG, "........... BROADCAST_BT_A2DP_ACQUIRE ...........");
            mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue(), this.mPhoneLinkCallback);
            mContext.sendMode(EventUtils.eSrcMode.SRC_BTMUSIC, true);
            mContext.sendPlayState(true);
            this.isPhoneLinkA2dp = true;
            return;
        }
        if (action.equals(BROADCAST_BT_A2DP_RELEASE) || action.equals(BROADCAST_MIUDRIVE_A2DP_RELEASE)) {
            DebugLog.i(TAG, "........... BROADCAST_BT_A2DP_RELEASE ...........");
            mContext.exitCurMode(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue());
            mContext.sendBroadcastAsUser(new Intent(BROADCAST_CHANGE_MODE), UserHandle.ALL);
            if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_PHONELINK.getIntValue()) {
                mContext.sendMode(EventUtils.eSrcMode.SRC_MUSIC, true);
            }
            this.isPhoneLinkA2dp = false;
            mContext.sendPlayState(true);
            return;
        }
        if (action.equals(ACTION_CARPLAY_ENABLE_AP)) {
            Log.i(TAG, "onReceive: ACTION_CARPLAY_ENABLE_AP");
            Utils.setWifiApEnable(mContext, true);
            return;
        }
        if (action.equals(ACTION_CARPLAY_DISABLE_AP)) {
            Log.i(TAG, "onReceive: ACTION_CARPLAY_DISABLE_AP");
            Utils.setWifiApEnable(mContext, false);
            return;
        }
        if (action.equals(ACTION_CONFIG_WRITE_DATA)) {
            String stringExtra3 = intent.getStringExtra("key");
            String stringExtra4 = intent.getStringExtra("value");
            if (stringExtra3 != null && stringExtra4 != null) {
                mContext.setOSConfig(stringExtra3, stringExtra4);
                return;
            } else {
                mContext.saveOSCfg();
                return;
            }
        }
        if (action.equals(ACTION_CONFIG_GET_DATA)) {
            String stringExtra5 = intent.getStringExtra("key");
            String oSConfig = mContext.getOSConfig(stringExtra5);
            Intent intent4 = new Intent(ACTION_CONFIG_RESPONSE_DATA);
            intent4.putExtra("key", stringExtra5);
            intent4.putExtra("value", oSConfig);
            mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
            return;
        }
        if (action.equals(BROADCAST_APP_QUIT)) {
            mContext.exitCurMode(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue());
            return;
        }
        if (action.equals(EventUtils.ACTION_CUR_PLAYER_STATE)) {
            return;
        }
        if (action.equals(EventUtils.ZXW_CAN_KEY_EVT)) {
            int intExtra4 = intent.getIntExtra(EventUtils.ZXW_CAN_KEY_EVT_EXTRA, 0);
            Log.i(TAG, "iCanKey = " + intExtra4);
            if (intExtra4 == 85) {
                mContext.preProcessKeyEvt(intExtra4);
                return;
            }
            if (intExtra4 == 6) {
                mContext.delaySendPausePlayKey();
                return;
            }
            if (intExtra4 == 3 || intExtra4 == 2 || intExtra4 == 8 || intExtra4 == 7) {
                intExtra4 = getUpAndDownCanKey(intExtra4);
            }
            if (intExtra4 == 19 || intExtra4 == 18) {
                intExtra4 = getVolAddSubCanKey(intExtra4);
            }
            mContext.ProcessCanKey(intExtra4);
            return;
        }
        if (action.equals(EventUtils.ZXW_CAN_AIR_DATA_EVT)) {
            return;
        }
        if (action.equals(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT)) {
            intent.getIntExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA, 0);
            String stringExtra6 = intent.getStringExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR);
            if (stringExtra6 != null && stringExtra6.length() > 0) {
                stringExtra = stringExtra6;
            }
            Log.i(TAG, "strTemp = " + stringExtra + ", strCanTmp = " + stringExtra6);
            mContext.setOutSideTemp(stringExtra);
            return;
        }
        if (action.equals(EventUtils.CAN_BASIC_EVT)) {
            return;
        }
        if (action.equals(EventUtils.MCU_CAR_CAN_RADAR_INFO)) {
            if (mContext.getIsPlugInRadar()) {
                return;
            }
            byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_CAN_DATA);
            EventService eventService8 = mContext;
            if (eventService8 != null) {
                eventService8.SetRadarData(byteArrayExtra2);
                return;
            }
            return;
        }
        if (action.equals(EventUtils.ZXW_CAN_WHEEL_TRACK_EVT)) {
            if (mContext != null) {
                mContext.SetWheelTrackData((byte) intent.getIntExtra(EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA, 0));
                return;
            }
            return;
        }
        if (action.equals(EventUtils.ZXW_SYS_KEY_EVT)) {
            int intExtra5 = intent.getIntExtra(EventUtils.ZXW_SYS_EXTRA, 0);
            Log.i(TAG, "SysKey = " + intExtra5);
            if (intExtra5 == 6) {
                mContext.delaySendPausePlayKey();
                return;
            } else {
                mContext.preProcessKeyEvt(intExtra5);
                return;
            }
        }
        if (action.equals(HBCP_HANGUP_EVENT)) {
            mContext.preProcessKeyEvt(22);
            return;
        }
        if (action.equals(ACTION_CLD_VOICE_PROTOCOL)) {
            String stringExtra7 = intent.getStringExtra("VOICEPROTOCOL");
            DebugLog.i(TAG, "ACTION_CLD_VOICE_PROTOCOL cmd = " + stringExtra7);
            if (stringExtra7 != null) {
                if (stringExtra7.equals("play")) {
                    mContext.notifyNavPlaySoundEvent(true);
                    return;
                } else {
                    if (stringExtra7.equals("stop")) {
                        mContext.notifyNavPlaySoundEvent(false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            if (action.equals(BROADCAST_RADIO_FREQUENCY_EVENT)) {
                DebugLog.i(TAG, "BROADCAST_RADIO_FREQUENCY_EVENT");
                if (mContext.getCanCarType() == 15 || mContext.getCanCarType() == 16 || mContext.getCanCarType() == 17 || mContext.getCanCarType() == 18 || mContext.getCanCarType() == 7 || mContext.getCanCarType() == 8 || mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    return;
                }
                float floatExtra = intent.getFloatExtra(BROADCAST_RADIO_FREQUENCY_EVENT_EXTRA, 0.0f);
                Intent intent5 = new Intent();
                intent5.addCategory("android.intent.category.LAUNCHER");
                intent5.setComponent(new ComponentName(mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedRadioPackage_KEY), mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedRadioplayerClass_KEY)));
                intent5.setFlags(270532608);
                intent5.putExtra(BROADCAST_RADIO_FREQUENCY_EVENT_EXTRA, floatExtra);
                DebugLog.i(TAG, "BROADCAST_RADIO_FREQUENCY_EVENT: " + floatExtra);
                mContext.startActivity(intent5);
                return;
            }
            if (action.equals(ZXW_MUSIC_PLAYFILE_EVT) || action.equals(ZXW_MUSIC_PLAY_SONG_EVT) || action.equals(ZXW_MUSIC_PLAY_ARTIST_EVT) || action.equals(ZXW_MUSIC_PLAY_ALBUM_EVT)) {
                DebugLog.i(TAG, "ZXW_MUSIC_PLAY Voice Evt");
                if (mContext.getValidMode() != EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
                    if (action.equals(ZXW_MUSIC_PLAYFILE_EVT)) {
                        stringExtra = intent.getStringExtra(ZXW_MUSIC_PLAYFILE_EVT_EXTRA);
                        i = 99;
                    } else if (action.equals(ZXW_MUSIC_PLAY_SONG_EVT)) {
                        stringExtra = intent.getStringExtra(ZXW_MUSIC_PLAY_SONG_EVT_EXTRA);
                    } else if (action.equals(ZXW_MUSIC_PLAY_ARTIST_EVT)) {
                        stringExtra = intent.getStringExtra(ZXW_MUSIC_PLAY_ARTIST_EVT_EXTRA);
                        i = 1;
                    } else if (action.equals(ZXW_MUSIC_PLAY_ALBUM_EVT)) {
                        stringExtra = intent.getStringExtra(ZXW_MUSIC_PLAY_ALBUM_EVT_EXTRA);
                        i = 2;
                    } else {
                        i = -1;
                    }
                    if (i >= 0 && stringExtra != null && stringExtra.length() > 0) {
                        Intent intent6 = new Intent();
                        intent6.addCategory("android.intent.category.LAUNCHER");
                        intent6.setComponent(new ComponentName(mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedMusicplayerPackage_KEY), mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedMusicplayerClass_KEY)));
                        intent6.setFlags(270532608);
                        intent6.putExtra(ZXW_MUSIC_PLAYFILE_EVT, stringExtra);
                        intent6.putExtra(ZXW_MUSIC_PLAYINFOR_TYPE, i);
                        mContext.startActivity(intent6);
                        return;
                    }
                    Intent intent7 = new Intent();
                    intent7.addCategory("android.intent.category.LAUNCHER");
                    intent7.setComponent(new ComponentName(mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedMusicplayerPackage_KEY), mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_CustomizedMusicplayerClass_KEY)));
                    intent7.setFlags(270532608);
                    mContext.startActivity(intent7);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_UNISOUND_VOICE_START)) {
                DebugLog.i(TAG, "ACTION_UNISOUND_VOICE_START");
                mContext.sendVoiceState(true);
                return;
            }
            if (action.equals(EventUtils.ACTION_UNISOUND_VOICE_END)) {
                DebugLog.i(TAG, "ACTION_UNISOUND_VOICE_END");
                mContext.sendVoiceState(false);
                return;
            }
            if (action.equals(ACTION_3RD_MUSIC_APK_START)) {
                mContext.start3RdMusicApkActivity(intent.getStringExtra("packagename"));
                return;
            }
            if (action.equals(ZXW_TOUCH_LEARN_ID)) {
                int intExtra6 = intent.getIntExtra(ZXW_TOUCH_LEARN_ID_EXTRA, -1);
                Log.i(TAG, "iTouchKey = " + intExtra6);
                Log.i(TAG, "Touch Key id = " + intExtra6);
                EventService eventService9 = mContext;
                if (eventService9 != null) {
                    if (intExtra6 == -1) {
                        eventService9.SetInTouchLearnMode(false, -1);
                        return;
                    } else {
                        eventService9.SetInTouchLearnMode(true, intExtra6);
                        return;
                    }
                }
                return;
            }
            if (action.equals(ZXW_RELOAD_TOUCH_KEY_CFG)) {
                Log.i(TAG, "<<<<Reload Touch Key cfg>>>>");
                EventService eventService10 = mContext;
                if (eventService10 != null) {
                    eventService10.loadTouchConfig();
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED") || action.equals("android.intent.action.PACKAGE_CHANGED")) {
                String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                DebugLog.i(TAG, "packageName = " + schemeSpecificPart);
                if (schemeSpecificPart.equals(EventUtils.FILE_MANAGER_PACKAGE_NAME)) {
                    DebugLog.i(TAG, "result = " + EventUtils.execCommand("pm", "uninstall", EventUtils.FILE_MANAGER_PACKAGE_NAME));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra8 = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                mContext.upDateBTContractNum(stringExtra8 != null ? stringExtra8 : "");
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NAME)) {
                String stringExtra9 = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                mContext.upDateBTContractName(stringExtra9 != null ? stringExtra9 : "");
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CAN_PLUG_IN_RADAR_INFO)) {
                if (mContext.getIsPlugInRadar()) {
                    byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.CAR_CAN_DATA);
                    EventService eventService11 = mContext;
                    if (eventService11 != null) {
                        eventService11.SetRadarData(byteArrayExtra3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_DVR_NOTIFY_CURMODE)) {
                return;
            }
            if (action.equals(TXZ_TO_TXZ_KILLPROCESS)) {
                String stringExtra10 = intent.getStringExtra(TXZ_TO_TXZ_KILLPROCESS_EXTRA);
                DebugLog.i(TAG, "strPackageName = " + stringExtra10);
                if (stringExtra10 != null) {
                    EventUtils.killProcess(stringExtra10, mContext);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.RESQ_DVR_STATUS_ACTION)) {
                DebugLog.d(TAG, "RESQ_DVR_STATUS_ACTION " + intent.getIntExtra("status", 0));
                return;
            }
            if (action.equals(this.ACTION_REVERSE_ON_TEST)) {
                mContext.mEventHandler.sendEmptyMessage(250);
                return;
            }
            if (action.equals(this.ACTION_REVERSE_OVER_TEST)) {
                mContext.mEventHandler.sendEmptyMessage(251);
                return;
            }
            if (action.equals(this.ZXW_REVERSE_BLACK_STATE)) {
                int intExtra7 = intent.getIntExtra(this.EXTRA_BLACK_STATE, 0);
                int intExtra8 = intent.getIntExtra(this.EXTRA_REVERSE_START, 0);
                EventService eventService12 = mContext;
                if (eventService12 != null) {
                    eventService12.recSofiaReverseBlackState(intExtra7, intExtra8);
                    return;
                }
                return;
            }
            if (action.equals(ACTION_SHOW_HIDE_NAV_BAR)) {
                intent.getIntExtra("showState", 0);
                DebugLog.i(TAG, "ACTION_SHOW_HIDE_NAV_BAR = " + intent.getIntExtra("showState", 0));
                return;
            }
            if (action.equals("com.szchoiceway.test.name")) {
                String stringExtra11 = intent.getStringExtra("param");
                SystemProperties.set("sys.szchoiceway.tvout.name", stringExtra11);
                DebugLog.d(TAG, "sys.szchoiceway.tvout.name + " + stringExtra11);
                return;
            }
            if (action.equals("com.szchoiceway.test.pos")) {
                String stringExtra12 = intent.getStringExtra("param");
                SystemProperties.set("sys.szchoiceway.tvout.pos", stringExtra12);
                DebugLog.d(TAG, "sys.szchoiceway.tvout.pos + " + stringExtra12);
                return;
            }
            if (action.equals("com.szchoiceway.eventccenter.RecetnActivity.Resume")) {
                return;
            }
            if (action.equals(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT)) {
                mCarAirState = (CarAirState) intent.getParcelableExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO);
                return;
            }
            if (action.equals(EventUtils.CAR_RIGHT_SIGH_EVT)) {
                if (mContext != null) {
                    int intExtra9 = intent.getIntExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                    if (mContext.getCanCarType() == 10 || mContext.getCanCarType() == 9 || mContext.getCanCarType() == 55 || mContext.getCanCarType() == 56 || mContext.getCanCarType() == 2600 || mContext.getCanCarType() == 2700 || mContext.getCanCarType() == 1710 || mContext.getCanCarType() == 1700) {
                        mContext.SetRightSighDataAccrod(intExtra9);
                        return;
                    } else {
                        mContext.SetRightSighData((byte) intExtra9);
                        return;
                    }
                }
                return;
            }
            if (action.equals(EventUtils.CAR_TULE_AVM_EVT)) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra(EventUtils.CAR_TULE_AVM_EVT_TRA);
                if (byteArrayExtra4 == null || (eventService2 = mContext) == null) {
                    return;
                }
                eventService2.SendTuleCarAVMInfo(byteArrayExtra4);
                return;
            }
            if (action.equals(ZXW_ARM_UPGRADE)) {
                EventService eventService13 = mContext;
                if (eventService13 != null) {
                    eventService13.SendARMUpgrade(1);
                    mContext.SendARMUpgrade(1);
                    mContext.SendARMUpgrade(1);
                    return;
                }
                return;
            }
            if (action.equals("com.szchoiceway.SEND_CAR_DOOR_CMD")) {
                Log.d(TAG, "com.szchoiceway.SEND_CAR_DOOR_CMD");
                EventService eventService14 = mContext;
                if (eventService14 != null) {
                    eventService14.sendATAData(intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.CAR_AUTOMATIC_PARKING)) {
                intent.getByteArrayExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO);
                mContext.IsBackCarConneted();
                return;
            }
            if (action.equals(EventUtils.ZXW_CAN_XBS_INF_360_EVT)) {
                intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                return;
            }
            if (action.equals(EventUtils.CAR_MAIN_VOL_EVT)) {
                int intExtra10 = intent.getIntExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, 0);
                intent.getIntExtra(EventUtils.CAR_MAIN_VOL_MAX_EVT_TRA, 0);
                mVolume = intExtra10;
                return;
            }
            if (action.equals(BROADCAST_MIUDRIVE_ADD_VOL)) {
                mContext.ProcessCanKey(18);
                return;
            }
            if (action.equals(BROADCAST_MIUDRIVE_SUB_VOL)) {
                mContext.ProcessCanKey(19);
                return;
            }
            if (action.equals(MIUDRIVE_DEVICE_CONNECTED)) {
                SystemProperties.set("sys.carbit.tun", "on_miud");
                Log.i(TAG, "onReceive: MIUDRIVE_DEVICE_CONNECTED");
                return;
            }
            if (action.equals(MIUDRIVE_DEVICE_DISCONNECTED)) {
                SystemProperties.set("sys.carbit.tun", "false");
                Log.i(TAG, "onReceive: MIUDRIVE_DEVICE_DISCONNECTED");
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.testbroadcast")) {
                Intent intent8 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                Bundle bundle = new Bundle();
                bundle.putParcelable(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, intent.getParcelableExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO));
                intent8.putExtras(bundle);
                mContext.sendBroadcastAsUser(intent8, UserHandle.CURRENT);
                return;
            }
            if (action.equals(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT)) {
                intent.getIntExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, 0);
                intent.getIntExtra(EventUtils.CAR_RADAR_BEEP_EVT_TRA, 0);
                EventService eventService15 = mContext;
                if (eventService15 != null) {
                    eventService15.getBackcarEvt();
                    return;
                }
                return;
            }
            if (action.equals(ACTION_SYSTEMUI_TO_APP_DATA)) {
                int intExtra11 = intent.getIntExtra("yinliangzhi", -1);
                int intExtra12 = intent.getIntExtra("guanji", -1);
                int intExtra13 = intent.getIntExtra("jingyin", -1);
                if (intExtra12 == 1) {
                    mContext.onPowerClicked(true);
                }
                if (intExtra11 >= 0 && intExtra11 <= 40) {
                    if (mContext.getResources().getConfiguration().getLayoutDirection() == 1) {
                        intExtra11 = 40 - intExtra11;
                    }
                    mContext.sendVolState(false, intExtra11);
                }
                if (intExtra13 != -1) {
                    mContext.sendSystemKey(12);
                    return;
                }
                return;
            }
            if (action.equals(this.ACTION_TOUCH_CALIBRATION)) {
                Log.i(TAG, "onReceive: ACTION_TOUCH_CALIBRATION");
                mContext.getBackcarEvt().showCalibrationWnd();
                return;
            }
            if (action.equals(this.ACTION_SWITCH_SPLITSCREEN)) {
                if (SystemClock.elapsedRealtime() - this.mPostTickCount < 3000) {
                    return;
                }
                this.mPostTickCount = SystemClock.elapsedRealtime();
                Log.i(TAG, "onReceive: ACTION_SWITCH_SPLITSCREEN");
                return;
            }
            if (action.equals(this.ACTION_SWITCH_HOME)) {
                if (SystemClock.elapsedRealtime() - this.mPostTickCount < 1000) {
                    return;
                }
                this.mPostTickCount = SystemClock.elapsedRealtime();
                Log.i(TAG, "onReceive: ACTION_SWITCH_HOME");
                mContext.androidHome();
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_TULE_360_EVT)) {
                intent.getByteArrayExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_XP_F150_360_EVT)) {
                intent.getByteArrayExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT)) {
                mContext.refreshF150AirbagLight(intent.getByteArrayExtra(EventUtils.ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA));
                return;
            }
            if (action.equals(EventUtils.CAR_TULE_XFY360_EVT)) {
                intent.getByteArrayExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA);
                return;
            }
            if (action.equals(ACTION_SETTINGS_FACTORY_RESET)) {
                if (this.isBackupEnable) {
                    mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.eventcenter.action.BackupFinished"), UserHandle.ALL);
                    this.isBackupEnable = false;
                }
                mContext.sendSoftWareReboot();
                return;
            }
            if (action.equals(EventUtils.ACTION_LAUNCHER_KEY_CTRL)) {
                mContext.startLauncherCtrl(intent);
                return;
            }
            if (action.equals(EventUtils.SIDEBAR_FUNCTION_ACTION)) {
                mContext.startSidebarFunctionCtrl(intent);
                return;
            }
            if (action.equals(ACTION_MORE_SETTINGS)) {
                if (mContext.getCustomerType() == 1) {
                    Intent intent9 = new Intent(EventUtils.NAV_SET_GOTO_PAGE);
                    intent9.putExtra("ShowPassword", true);
                    mContext.sendBroadcastAsUser(intent9, UserHandle.ALL, EventUtils.PERMISSION_CHOICEWAY_BROADCAST);
                    Intent intent10 = new Intent("android.intent.action.MAIN");
                    intent10.addCategory("android.intent.category.LAUNCHER");
                    intent10.putExtra("ShowPassword", true);
                    intent10.setComponent(new ComponentName(EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.SET_MODE_CLASS_NAME));
                    intent10.setFlags(335544320);
                    mContext.startActivity(intent10);
                    return;
                }
                Intent intent11 = new Intent("android.intent.action.MAIN");
                intent11.addCategory("android.intent.category.LAUNCHER");
                intent11.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings"));
                intent11.setFlags(270532608);
                mContext.startActivity(intent11);
                return;
            }
            if (action.equals("com.choiceway.dsp.action.SendDataToMcu")) {
                byte[] byteArrayExtra5 = intent.getByteArrayExtra("dsp_data");
                if (byteArrayExtra5 == null || byteArrayExtra5.length <= 0 || (eventService = mContext) == null) {
                    return;
                }
                eventService.sendCmdData(byteArrayExtra5);
                return;
            }
            if (action.equals(EventUtils.CAR_RICHAN_QIJUN19_360_EVT)) {
                intent.getByteArrayExtra(EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_CAR_360_EVT)) {
                intent.getByteArrayExtra(EventUtils.ZXW_ACTION_CAR_360_EVT_DATA);
                return;
            }
            if (action.equals(EventUtils.ACTION_SHOW_BOOT_LOGO)) {
                Log.d(TAG, "ACTION_SHOW_BOOT_LOGO");
                if (mContext.getBackcarEvt() != null) {
                    mContext.preProcessKeyEvt(21);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ANIMATINO_STATE_EVT)) {
                mContext.setTuleInstrumentPanelAnimationState(intent.getBooleanExtra(EventUtils.ANIMATINO_STATE_EVT_EXTRA, false));
                return;
            }
            if (action.equals("com.linkswell.sxmradio.app")) {
                int intExtra14 = intent.getIntExtra("fmstate", -1);
                int intExtra15 = intent.getIntExtra("Reset", -1);
                Log.i(TAG, "ifmstate = " + intExtra14 + ", iReset = " + intExtra15 + ", iShutdown = " + intent.getIntExtra("Shutdown", -1));
                if (intExtra14 == 1) {
                    mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_NONE.getIntValue(), this.mCarMediaCallback);
                    mContext.sendMode(EventUtils.eSrcMode.SRC_AUX, true);
                } else if (intExtra14 == 0) {
                    mContext.exitCurMode(EventUtils.eSrcMode.SRC_NONE.getIntValue());
                }
                if (intExtra15 != -1) {
                    mContext.sendXMReset(intExtra15);
                    return;
                }
                return;
            }
            if (action.equals(ACTION_DABPLAYER_MESSAGE)) {
                String stringExtra13 = intent.getStringExtra(EXTRA_DABPLAYER_STATE);
                Log.d(TAG, "state " + stringExtra13);
                handleDABState(stringExtra13);
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.debug")) {
                DebugLog.enableLog(true);
                return;
            }
            if (action.equals("android.intent.action.WALLPAPER_CHANGED")) {
                ThreadUtil.runInUiThread(new Runnable() { // from class: com.szchoiceway.eventcenter.EvtModel.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EvtModel.mContext.onWallpaperChanged();
                    }
                }, 3000L);
                return;
            }
            if (action.equals("android.intent.action.SCREEN_OFF")) {
                Log.i(TAG, "onReceive: android.intent.action.SCREEN_OFF");
                return;
            }
            if (action.equals("android.intent.action.SCREEN_ON")) {
                Log.i(TAG, "onReceive: android.intent.action.SCREEN_ON");
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.SHOW_NAV_BAR")) {
                int intExtra16 = intent.getIntExtra("SHOW_NAV_BAR_EXTRA", 1);
                Log.i(TAG, "onReceive:SHOW_NAV_BAR_EXTRA value= " + intExtra16);
                if (mContext.getUINumber() == 108) {
                    if (intExtra16 < 3) {
                        return;
                    }
                } else if (intExtra16 != 2 && intExtra16 != 1) {
                    return;
                }
                EventService eventService16 = mContext;
                if (eventService16 instanceof EventService) {
                    eventService16.controlToolNavibar(true);
                    mContext.controlToolStatusbar(true);
                    mContext.controlToolNavibar2(false);
                    mContext.controlToolStatusbar2(false);
                    mContext.controlTouchAssistant(false);
                    mContext.mEventHandler.removeCallbacks(this.navRunable);
                    mContext.mEventHandler.postDelayed(this.navRunable, CustomStatusbar.time);
                    return;
                }
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.Resert")) {
                Process.killProcess(Process.myPid());
                return;
            }
            if (action.equals(EventUtils.IS_360CAMERA_START)) {
                mContext.mEventHandler.sendEmptyMessage(EventService.IS_360CAMERA_START);
                return;
            }
            if ("android.net.wifi.WIFI_AP_STATE_CHANGED".equals(action)) {
                int intExtra17 = intent.getIntExtra("wifi_state", 0);
                if (intExtra17 == 13) {
                    Log.d(TAG, "open wifi ap");
                    mContext.mSysProviderOpt.updateRecord(SysProviderOpt.ZXW_ACTION_WIFI_AP_SWITCH, "1");
                }
                if (intExtra17 == 11) {
                    Log.d(TAG, "close wifi ap mAccOpenState = " + mContext.mAccOpenState);
                    if (mContext.mAccOpenState) {
                        mContext.mSysProviderOpt.updateRecord(SysProviderOpt.ZXW_ACTION_WIFI_AP_SWITCH, "0");
                        return;
                    }
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_USB_CAMERA)) {
                mContext.sendUsbData(intent.getByteArrayExtra(EventUtils.ZXW_ACTION_USB_CAMERA_DATA));
                return;
            }
            if (action.equals(EventUtils.ACTION_HIDE_RIGHT_UI)) {
                mContext.setRightShow(false);
                mContext.controlRightView(false);
                return;
            }
            if (action.equals(EventUtils.ACTION_SHOW_RIGHT_UI)) {
                mContext.setRightShow(true);
                mContext.controlRightView(true);
                return;
            }
            if (action.equals(EventUtils.ACTION_START_SERVICE)) {
                mContext.onStartService(intent.getStringExtra(EventUtils.EXTRA_SERVICE_PACKAGENAME), intent.getStringExtra(EventUtils.EXTRA_SERVICE_NAME));
                return;
            }
            if (action.equals("com.szchoiceway.photoreader.activity.finsh")) {
                mContext.mEventHandler.removeMessages(EventUtils.HANDLER_SHOW_DEMOMODE_EVT);
                mContext.mEventHandler.sendEmptyMessageDelayed(EventUtils.HANDLER_SHOW_DEMOMODE_EVT, 10000L);
                return;
            }
            if (action.equals(ACTION_SYSTEM_REBOOT)) {
                Log.i(TAG, "onReceive ACTION_SYSTEM_REBOOT: ");
                mContext.rebootService();
                return;
            }
            if (action.equals(this.ACTION_MCU_VCOM_AVDD_MESSAGE)) {
                Log.i(TAG, "onReceive ACTION_MCU_VCOM_AVDD_MESSAGE: ");
                mContext.mEventHandler.removeMessages(EventUtils.HANDLER_SHOW_MCU_VCOM_AVDD_EVT);
                mContext.mEventHandler.sendEmptyMessageDelayed(EventUtils.HANDLER_SHOW_MCU_VCOM_AVDD_EVT, 0L);
                return;
            }
            if (action.equals(EventUtils.ACTION_KILL_THIRD_APP)) {
                Log.i(TAG, "onReceive ACTION_KILL_THIRD_APP: ");
                mContext.mEventHandler.removeMessages(EventUtils.HANDLER_KILL_THIRD_APP_EVT);
                mContext.mEventHandler.sendEmptyMessageDelayed(EventUtils.HANDLER_KILL_THIRD_APP_EVT, 0L);
                return;
            }
            if (action.equals(EventUtils.ACTION_SHOW_TASK_LIST)) {
                Log.i(TAG, "onReceive ACTION_SHOW_TASK_LIST: ");
                mContext.onShowRecentTaskList();
                return;
            }
            if (EventUtils.ZXW_ACTION_CHANGE_BRIGHTNESS_SYSTEM.equals(action)) {
                mContext.mEventHandler.sendMessage(mContext.mEventHandler.obtainMessage(EventUtils.HANDLER_SYS_TO_APP_CHANGE_BRIGHTESS_EVT, Integer.valueOf(intent.getIntExtra(EventUtils.ZXW_ACTION_CHANGE_BRIGHTNESS_EXTRA, 50))));
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_NOTIFICATION_CLICK_MUTE)) {
                Log.i(TAG, "onReceive ZXW_ACTION_NOTIFICATION_CLICK_MUTE: ");
                mContext.ProcessCanKey(51);
                return;
            }
            if (action.equals(EventUtils.ACTION_LAUNCHER_TO_EVENTCENTER_UIMODE_EVENT)) {
                int intExtra18 = intent.getIntExtra(EventUtils.EXTRA_DAY_NIGHT_UIMODE, 0);
                Log.i(TAG, "onReceive ACTION_LAUNCHER_TO_EVENTCENTER_UIMODE_EVENT iUIMode: " + intExtra18);
                mContext.setDayNightMode(intExtra18);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_REBOOT_SYS_REBOOT)) {
                Log.i(TAG, "onReceive ZXW_ACTION_REBOOT_SYS_REBOOT: ");
                mContext.rebootService();
                return;
            }
            if (action.equals(EventUtils.ACTION_BT_MEDIA_BUTTON)) {
                int intExtra19 = intent.getIntExtra(EventUtils.EXTRA_SYS_KEY_CODE, 0);
                Log.i(TAG, "onReceive ACTION_BT_MEDIA_BUTTON keyCode: " + intExtra19);
                sendSysBtMediaButton(intExtra19);
                return;
            }
            if (action.equals(EventUtils.CKLH_NAV_OPTION)) {
                mContext.setNavTimeHideFlag(true);
                mContext.mEventHandler.removeCallbacks(this.navOptionRunnable);
                mContext.mEventHandler.postDelayed(this.navOptionRunnable, CustomStatusbar.time);
            } else {
                if (action.equals(EventUtils.ACTION_BACKCAR_MEDIA)) {
                    BackcarEvent backcarEvt = mContext.getBackcarEvt();
                    if (backcarEvt != null) {
                        backcarEvt.refreshBackcarEvent();
                        return;
                    }
                    return;
                }
                if (action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                    Log.i(TAG, "onReceive ACTION_USB_DEVICE_ATTACHED: ");
                    mContext.onUSBDeviceAttached();
                } else if (action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                    Log.i(TAG, "onReceive ACTION_USB_DEVICE_DETACHED: ");
                    mContext.onUSBDeviceDetached();
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void refreshCarAirState() {
        if (mCarAirState == null) {
            return;
        }
        Log.i(TAG, "refreshCarAirState()");
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        Bundle bundle = new Bundle();
        bundle.putParcelable(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, mCarAirState);
        intent.putExtras(bundle);
        EventService eventService = mContext;
        if (eventService != null) {
            eventService.sendBroadcastAsUser(intent, UserHandle.CURRENT);
        }
    }

    public static void refreshVolume() {
        Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
        Bundle bundle = new Bundle();
        bundle.putInt(EventUtils.CAR_MAIN_VOL_EVT_TRA, mVolume);
        intent.putExtras(bundle);
        EventService eventService = mContext;
        if (eventService != null) {
            eventService.sendBroadcastAsUser(intent, UserHandle.CURRENT);
        }
    }

    private void handleDABState(String str) {
        if ("enter".equals(str)) {
            mContext.setCurModeCallback(EventUtils.eSrcMode.SRC_DAB.getIntValue(), this.mDABCallback);
            mContext.sendMode(EventUtils.eSrcMode.SRC_DAB, true);
            mContext.sendPlayState(true);
        } else if ("exit".equals(str)) {
            mContext.exitCurMode(EventUtils.eSrcMode.SRC_DAB.getIntValue());
        }
    }

    public void sendSysBtMediaButton(int i) {
        int i2;
        Log.i(TAG, "sendSysBtMediaButton keyCode: " + i);
        if (i == 87) {
            i2 = 2;
        } else if (i == 88) {
            i2 = 3;
        } else if (i == 127) {
            i2 = EventUtils.CARTYPE_BENZ_GLS;
        } else {
            i2 = i == 126 ? 4 : 0;
        }
        if (i2 != 0) {
            mContext.preProcessKeyEvt(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0 == 1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r0 == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r0 == 1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r0 == 1) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getUpAndDownCanKey(int r7) {
        /*
            r6 = this;
            com.szchoiceway.eventcenter.EventService r0 = com.szchoiceway.eventcenter.EvtModel.mContext
            com.szchoiceway.eventcenter.SysProviderOpt r0 = r0.getSysProviderOpt()
            java.lang.String r1 = "Sys_updownset"
            r2 = 0
            int r0 = r0.getRecordInteger(r1, r2)
            r1 = 8
            r2 = 7
            r3 = 3
            r4 = 2
            r5 = 1
            if (r7 == r4) goto L28
            if (r7 == r3) goto L25
            if (r7 == r2) goto L1f
            if (r7 == r1) goto L1c
            goto L2d
        L1c:
            if (r0 != r5) goto L21
            goto L23
        L1f:
            if (r0 != r5) goto L23
        L21:
            r7 = r1
            goto L2d
        L23:
            r7 = r2
            goto L2d
        L25:
            if (r0 != r5) goto L2a
            goto L2c
        L28:
            if (r0 != r5) goto L2c
        L2a:
            r7 = r3
            goto L2d
        L2c:
            r7 = r4
        L2d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.szchoiceway.eventcenter.EvtModel.getUpAndDownCanKey(int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        return 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r0 == 1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getVolAddSubCanKey(int r5) {
        /*
            r4 = this;
            com.szchoiceway.eventcenter.EventService r0 = com.szchoiceway.eventcenter.EvtModel.mContext
            com.szchoiceway.eventcenter.SysProviderOpt r0 = r0.getSysProviderOpt()
            java.lang.String r1 = "Sys_addsubset"
            r2 = 0
            int r0 = r0.getRecordInteger(r1, r2)
            r1 = 1
            r2 = 19
            r3 = 18
            if (r5 == r3) goto L1a
            if (r5 == r2) goto L17
            goto L1f
        L17:
            if (r0 != r1) goto L1c
            goto L1e
        L1a:
            if (r0 != r1) goto L1e
        L1c:
            r5 = r2
            goto L1f
        L1e:
            r5 = r3
        L1f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.szchoiceway.eventcenter.EvtModel.getVolAddSubCanKey(int):int");
    }
}
