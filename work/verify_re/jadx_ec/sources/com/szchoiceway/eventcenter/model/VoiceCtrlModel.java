package com.szchoiceway.eventcenter.model;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import com.szchoiceway.eventcenter.CameraUtil;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.manager.ZlinkManage;
import com.szchoiceway.eventcenter.utils.ChUIUtil;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VoiceCtrlModel {
    public static final String ACTION_VOICE_CTRL = "com.szchoiceway.ACTION_VOICE_CTRL";
    public static final String EXTRA_VOICE_KEY_WORD = "VoiceKeyWord";
    public static final String EXTRA_VOICE_PARAM = "VoiceParam";
    private static final String TAG = "VoiceCtrlModel";
    protected static EventService mContext;
    private CameraUtil cameraUtil;
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();
    protected long mPostSplitScreenTickCount = 0;

    public VoiceCtrlModel(EventService eventService) {
        mContext = eventService;
        registerReceiver();
        this.cameraUtil = new CameraUtil(mContext);
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.szchoiceway.ACTION_VOICE_CTRL");
            mContext.registerReceiver(this.mModel, intentFilter);
            this.register = true;
        }
        Log.i(TAG, "registerReceiver");
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = mContext) != null) {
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
            if (intent.getAction().equals("com.szchoiceway.ACTION_VOICE_CTRL")) {
                try {
                    VoiceCtrlModel.this.startVoiceCtrl(intent);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void startVoiceCtrl(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra("VoiceKeyWord");
        float floatExtra = intent.getFloatExtra("VoiceParam", 0.0f);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        Log.i(TAG, "startVoiceCtrl: " + stringExtra);
        if (stringExtra.startsWith("停止音乐") || stringExtra.startsWith("音乐停止") || stringExtra.startsWith("停止") || stringExtra.startsWith("关闭音乐") || stringExtra.startsWith("退出音乐")) {
            str = TAG;
            if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_MUSIC.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_MOVIE.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                Message messageObtainMessage = mContext.mEventHandler.obtainMessage();
                messageObtainMessage.what = 247;
                messageObtainMessage.arg1 = 511;
                mContext.mEventHandler.sendMessageDelayed(messageObtainMessage, 500L);
            } else {
                Message messageObtainMessage2 = mContext.mEventHandler.obtainMessage();
                messageObtainMessage2.what = 247;
                messageObtainMessage2.arg1 = 85;
                mContext.mEventHandler.sendMessageDelayed(messageObtainMessage2, 3000L);
            }
        } else {
            boolean zEquals = stringExtra.equals("音乐暂停");
            str = TAG;
            if (zEquals || stringExtra.equals("暂停音乐") || stringExtra.equals("暂停") || stringExtra.equals("暂停视频")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_MUSIC.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_MOVIE.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                    Message messageObtainMessage3 = mContext.mEventHandler.obtainMessage();
                    messageObtainMessage3.what = 247;
                    messageObtainMessage3.arg1 = -75;
                    mContext.mEventHandler.sendMessageDelayed(messageObtainMessage3, 0L);
                } else {
                    mContext.notifyModeKeyEvt(EventUtils.CARTYPE_BENZ_GLS);
                    mContext.sendMediaKey(127);
                }
            } else if (stringExtra.startsWith("播放音乐") || stringExtra.startsWith("音乐播放") || stringExtra.startsWith("继续播放") || stringExtra.startsWith("播放视频")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_MUSIC.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_MOVIE.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BT.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
                    Message messageObtainMessage4 = mContext.mEventHandler.obtainMessage();
                    messageObtainMessage4.what = 247;
                    messageObtainMessage4.arg1 = 4;
                    mContext.mEventHandler.sendMessageDelayed(messageObtainMessage4, 500L);
                } else {
                    mContext.notifyModeKeyEvt(4);
                    mContext.sendMediaKey(126);
                }
            } else if (stringExtra.startsWith("上一曲") || stringExtra.startsWith("上一首")) {
                mContext.notifyModeKeyEvt(3);
                mContext.sendMediaKey(88);
            } else if (stringExtra.startsWith("下一曲") || stringExtra.startsWith("下一首")) {
                mContext.notifyModeKeyEvt(2);
                mContext.sendMediaKey(87);
            } else if (stringExtra.startsWith("播放")) {
                mContext.notifyModeKeyEvt(4);
                mContext.sendMediaKey(126);
            } else if (stringExtra.equals("暂停")) {
                mContext.notifyModeKeyEvt(EventUtils.CARTYPE_BENZ_GLS);
                mContext.sendMediaKey(127);
            } else if (stringExtra.startsWith("切换模式")) {
                mContext.switchMode();
            } else if (stringExtra.startsWith("搜索收音") || stringExtra.startsWith("搜索") || stringExtra.startsWith("收音搜索") || stringExtra.startsWith("搜索广播电台") || stringExtra.startsWith("搜索电台")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    mContext.notifyModeKeyEvt(12);
                }
            } else if (stringExtra.startsWith("浏览收音") || stringExtra.startsWith("浏览") || stringExtra.startsWith("收音浏览")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    mContext.notifyModeKeyEvt(13);
                }
            } else if (stringExtra.startsWith("向上搜索") || stringExtra.startsWith("向后搜索")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    mContext.notifyModeKeyEvt(8);
                }
            } else if (stringExtra.startsWith("向下搜索") || stringExtra.startsWith("向前搜索")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    mContext.notifyModeKeyEvt(7);
                }
            } else if (stringExtra.startsWith("音效") || stringExtra.startsWith("打开音效") || stringExtra.startsWith("打开EQ") || stringExtra.startsWith("打开dsp")) {
                mContext.processMcuKeyEq();
            } else if (stringExtra.startsWith("任务列表") || stringExtra.startsWith("打开任务列表")) {
                mContext.onShowRecentTaskList();
            } else if (stringExtra.startsWith("常用设置") || stringExtra.startsWith("打开常用设置")) {
                mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_SETUP.getIntValue());
            } else if (stringExtra.startsWith("更多设置") || stringExtra.startsWith("打开更多设置")) {
                try {
                    Intent intent2 = new Intent("android.intent.action.MAIN");
                    intent2.addCategory("android.intent.category.LAUNCHER");
                    intent2.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings"));
                    intent2.setFlags(270532608);
                    mContext.startActivity(intent2);
                } catch (Exception unused) {
                }
            } else if (stringExtra.startsWith("行车记录仪") || stringExtra.startsWith("打开行车记录仪") || stringExtra.startsWith("打开新车记录仪") || stringExtra.startsWith("新车记录仪")) {
                mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_DVR.getIntValue());
            } else if (stringExtra.startsWith("打开声音") || stringExtra.startsWith("声音打开") || stringExtra.startsWith("取消静音")) {
                if (mContext.IsMuteOn()) {
                    mContext.sendSystemKey(12);
                }
            } else if (stringExtra.startsWith("关闭声音") || stringExtra.startsWith("声音关闭") || stringExtra.startsWith("静音")) {
                if (!mContext.IsMuteOn()) {
                    mContext.sendSystemKey(12);
                }
            } else if (stringExtra.startsWith("音量加到") || stringExtra.startsWith("音量调到") || stringExtra.startsWith("音量减到")) {
                int i = (int) floatExtra;
                if (i < 0) {
                    i = 0;
                } else if (i > 40) {
                    i = 40;
                }
                EventService eventService = mContext;
                eventService.sendVolState(eventService.IsMuteOn(), i);
            } else if (stringExtra.startsWith("返回主页") || stringExtra.startsWith("返回主界面") || stringExtra.startsWith("返回主页")) {
                mContext.androidHome();
            } else if (stringExtra.equals("播放蓝牙音乐") || stringExtra.equals("打开蓝牙音乐")) {
                mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue());
            } else if (stringExtra.startsWith("打开中控")) {
                mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_CARCONSOLE.getIntValue());
            } else if (stringExtra.equals("打开屏幕")) {
                if (mContext.getSysStandyModeState()) {
                    mContext.setSysStandyMode(false);
                    return;
                } else if (mContext.getSysBlackScreenState()) {
                    mContext.setSysBlackScreenState(false);
                    return;
                }
            } else if (stringExtra.equals("关闭屏幕")) {
                if (!mContext.getSysBlackScreenState()) {
                    mContext.setSysBlackScreenState(true);
                }
            } else if (stringExtra.startsWith("浏览器") || stringExtra.startsWith("打开浏览器")) {
                mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_EXPLORER.getIntValue());
            } else if (stringExtra.startsWith("关闭音效") || stringExtra.startsWith("关闭EQ") || stringExtra.startsWith("关闭eq") || stringExtra.startsWith("关闭dsp")) {
                List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) mContext.getSystemService("activity")).getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0 && (runningTasks.get(0).topActivity.getClassName().equals(EventUtils.SET_MODE_CLASS_NAME) || runningTasks.get(0).topActivity.getClassName().equals(ChUIUtil.DSP_CLASS_NAME) || runningTasks.get(0).topActivity.getClassName().equals("com.choiceway.dsp.MainActivity_one") || runningTasks.get(0).topActivity.getClassName().equals("com.choiceway.dsp.MainActivity_Two") || runningTasks.get(0).topActivity.getClassName().equals("com.choiceway.dsp.MainActivity_Siyi3"))) {
                    Message messageObtainMessage5 = mContext.mEventHandler.obtainMessage();
                    messageObtainMessage5.what = 247;
                    messageObtainMessage5.arg1 = 85;
                    mContext.mEventHandler.sendMessageDelayed(messageObtainMessage5, 1000L);
                }
            } else if (stringExtra.equals("awake")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
                    mContext.sendVoiceState(true);
                }
            } else if (stringExtra.equals("asleep")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue() || mContext.getValidMode() == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
                    mContext.sendVoiceState(false);
                }
            } else if (stringExtra.equals("地图半屏")) {
                mContext.halfScreenNavEvent();
            } else if (stringExtra.equals("地图全屏")) {
                mContext.fullscreenNavEvent();
            } else if (stringExtra.equals("打开360") || stringExtra.equals("打开全景")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 3, -5});
                }
                if (mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_LVDS_360_ENABLE, false)) {
                    if (mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CAR_360_START_METHODS, false)) {
                        mContext.open360DeviceCBB();
                        mContext.open360Device(true);
                        try {
                            Thread.sleep(20L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        mContext.open360DeviceCBB();
                        mContext.open360Device(true);
                        return;
                    }
                    EventUtils.startActivityIfNotRuning(mContext, "com.szchoiceway.navigation", "com.szchoiceway.navigation.BackActivity");
                    return;
                }
                CameraUtil cameraUtil = this.cameraUtil;
                if (cameraUtil != null) {
                    cameraUtil.send360SpeechBroadcast("avmOpen");
                }
            } else if (stringExtra.equals("关闭360") || stringExtra.equals("关闭全景")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 2, -5});
                }
                mContext.open360Device(false);
                CameraUtil cameraUtil2 = this.cameraUtil;
                if (cameraUtil2 != null) {
                    cameraUtil2.send360SpeechBroadcast("avmClose");
                }
            } else if (stringExtra.equals("打开前视") || stringExtra.equals("打开前录")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 5, -5});
                }
                if (mContext.get360Protocol() == 1 || mContext.get360Protocol() == 4) {
                    mContext.switchCamera(1);
                } else if (mContext.get360Protocol() == 3) {
                    mContext.opendIR360Device(5);
                } else {
                    mContext.switchCamera(17);
                }
                CameraUtil cameraUtil3 = this.cameraUtil;
                if (cameraUtil3 != null) {
                    cameraUtil3.send360SpeechBroadcast("frontView");
                }
            } else if (stringExtra.equals("打开左视") || stringExtra.equals("打开左录")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 7, -5});
                }
                if (mContext.get360Protocol() == 1 || mContext.get360Protocol() == 4) {
                    mContext.switchCamera(3);
                } else if (mContext.get360Protocol() == 3) {
                    mContext.opendIR360Device(7);
                } else {
                    mContext.switchCamera(19);
                }
                CameraUtil cameraUtil4 = this.cameraUtil;
                if (cameraUtil4 != null) {
                    cameraUtil4.send360SpeechBroadcast("leftView");
                }
            } else if (stringExtra.equals("打开右视") || stringExtra.equals("打开右录")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 8, -5});
                }
                if (mContext.get360Protocol() == 1 || mContext.get360Protocol() == 4) {
                    mContext.switchCamera(4);
                } else if (mContext.get360Protocol() == 3) {
                    mContext.opendIR360Device(8);
                } else {
                    mContext.switchCamera(20);
                }
                CameraUtil cameraUtil5 = this.cameraUtil;
                if (cameraUtil5 != null) {
                    cameraUtil5.send360SpeechBroadcast("rightView");
                }
            } else if (stringExtra.equals("打开后视") || stringExtra.equals("打开后录")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 6, -5});
                }
                if (mContext.get360Protocol() == 1 || mContext.get360Protocol() == 4) {
                    mContext.switchCamera(2);
                } else if (mContext.get360Protocol() == 3) {
                    mContext.opendIR360Device(6);
                } else {
                    mContext.switchCamera(18);
                }
                CameraUtil cameraUtil6 = this.cameraUtil;
                if (cameraUtil6 != null) {
                    cameraUtil6.send360SpeechBroadcast("rearView");
                }
            } else if (stringExtra.equals("打开窄道模式")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 0, -1, 19, -5});
                }
                CameraUtil cameraUtil7 = this.cameraUtil;
                if (cameraUtil7 != null) {
                    cameraUtil7.send360SpeechBroadcast("narrowView");
                }
            } else if (stringExtra.equals("打开旋转一周")) {
                CameraUtil cameraUtil8 = this.cameraUtil;
                if (cameraUtil8 != null) {
                    cameraUtil8.send360SpeechBroadcast("avmAround");
                }
            } else if (stringExtra.equals("打开流媒体")) {
                if (mContext.getCustomerType() == 13) {
                    mContext.sendCmdData(new byte[]{65, 2, -3, 7, -8});
                }
            } else if (stringExtra.equals("调节背光")) {
                mContext.adjustBLLevel((int) floatExtra);
            } else if (stringExtra.equals("最大亮度")) {
                mContext.adjustBLLevel(20);
            } else if (stringExtra.equals("最小亮度")) {
                mContext.adjustBLLevel(1);
            } else if (stringExtra.equals("关闭中控")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_CARCONSOLE.getIntValue()) {
                    mContext.notifyValidModeEvt(4097, 0, EventUtils.eSrcMode.SRC_NONE.getIntValue(), null, null);
                } else {
                    List<ActivityManager.RunningTaskInfo> runningTasks2 = ((ActivityManager) mContext.getSystemService("activity")).getRunningTasks(1);
                    if (runningTasks2 != null && runningTasks2.size() > 0 && runningTasks2.get(0).topActivity.getClassName().equals("com.szchoiceway.canbus.MainActivity")) {
                        Message messageObtainMessage6 = mContext.mEventHandler.obtainMessage();
                        messageObtainMessage6.what = 247;
                        messageObtainMessage6.arg1 = 85;
                        mContext.mEventHandler.sendMessageDelayed(messageObtainMessage6, 0L);
                    }
                }
            } else if (stringExtra.equals("打开空调") || stringExtra.equals("关闭空调") || stringExtra.equals("调高温度") || stringExtra.equals("温度调高") || stringExtra.equals("调低温度") || stringExtra.equals("温度降低") || stringExtra.equals("调高风速") || stringExtra.equals("风速加大") || stringExtra.equals("调低风速") || stringExtra.equals("风速减小") || stringExtra.equals("最大风速") || stringExtra.equals("最小风速") || stringExtra.equals("打开AC") || stringExtra.equals("关闭AC") || stringExtra.equals("打开内循环") || stringExtra.equals("关闭内循环")) {
                EventUtils.sendAirCtrlEvt(mContext, stringExtra, 0.0f);
            } else if (stringExtra.startsWith("关闭相册")) {
                EventUtils.killProcess(EventUtils.PICTURE_MODE_PACKAGE_NAME, mContext);
            } else if (stringExtra.startsWith("关闭手机互联") || stringExtra.startsWith("关闭屏幕镜像")) {
                if (mContext.getValidMode() == EventUtils.eSrcMode.SRC_PHONELINK.getIntValue()) {
                    EventUtils.killProcess(EventUtils.PHONEAPP_MODE_PACKAGE_NAME, mContext);
                }
            } else if (stringExtra.startsWith("关闭浏览器")) {
                EventUtils.killProcess(EventUtils.EXPLORER_MODE_PACKAGE_NAME, mContext);
            } else if (stringExtra.startsWith("关闭资源管理")) {
                EventUtils.killProcess(EventUtils.getFileManagerPackageName(mContext.getUINumber()), mContext);
            } else if (stringExtra.startsWith("关闭在线音乐")) {
                EventUtils.killProcess("cn.kuwo.kwmusiccar", mContext);
            } else if (stringExtra.startsWith("关闭导航")) {
                EventUtils.killProcess(mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_NavPackageName_KEY), mContext);
            }
        }
        if (stringExtra.startsWith("打开音乐")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_MUSIC.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开视频")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_MOVIE.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开相册")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_PIC.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开收音")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开导航")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_GPS.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开AUX")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_AUX.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开DVR")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_DVR.getIntValue());
            return;
        }
        if (stringExtra.equals("打开蓝牙") || stringExtra.equals("打开蓝牙电话")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_BT.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开TV") || stringExtra.startsWith("打开电视")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_TV.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开设置") || stringExtra.startsWith("打开系统设置")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_SETUP.getIntValue());
            return;
        }
        if (stringExtra.startsWith("关闭设置") || stringExtra.startsWith("关闭系统设置")) {
            EventUtils.killProcess(EventUtils.SET_MODE_PACKAGE_NAME, mContext);
            return;
        }
        if (stringExtra.startsWith("打开CarPlay") || stringExtra.startsWith("打开Car Auto") || stringExtra.startsWith("打开Android Auto")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_CARPLAY.getIntValue());
            return;
        }
        if (stringExtra.startsWith("关闭CarPlay") || stringExtra.startsWith("关闭Car Auto") || stringExtra.startsWith("关闭Android Auto")) {
            ZlinkManage.startCarPlayService(mContext, false);
            EventUtils.killProcess("com.zjinnova.zlink", mContext);
            return;
        }
        if (stringExtra.startsWith("打开手机互联") || stringExtra.startsWith("打开屏幕镜像")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_PHONELINK.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开浏览器")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_EXPLORER.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开应用列表")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_APPLIST.getIntValue());
            return;
        }
        if (stringExtra.startsWith("关闭应用列表")) {
            mContext.androidHome();
            return;
        }
        if (stringExtra.startsWith("打开资源管理")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_FILE_MANAGER.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开中控")) {
            mContext.postRunModeActivity(EventUtils.eSrcMode.SRC_CARCONSOLE.getIntValue());
            return;
        }
        if (stringExtra.startsWith("打开空调")) {
            return;
        }
        if (stringExtra.startsWith("打开在线音乐")) {
            EventUtils.startActivityIfNotRuning(mContext, "cn.kuwo.kwmusiccar", "cn.kuwo.kwmusiccar.WelcomeActivity");
            return;
        }
        if (stringExtra.startsWith("打开WIFI") || stringExtra.startsWith("打开wifi")) {
            EventUtils.setWifiMode(mContext, true);
            mContext.gotoSystemSetting("android.settings.WIFI_SETTINGS");
            return;
        }
        if (stringExtra.startsWith("关闭WIFI") || stringExtra.startsWith("关闭wifi")) {
            EventUtils.setWifiMode(mContext, false);
            return;
        }
        if (stringExtra.startsWith("增大亮度") || stringExtra.equals("调亮屏幕")) {
            int recordInteger = mContext.getSysProviderOpt().getRecordInteger("Set_Day_Light", 0) + 2;
            mContext.adjustBLLevel(recordInteger <= 20 ? recordInteger : 20);
            return;
        }
        if (stringExtra.startsWith("降低亮度") || stringExtra.equals("调暗屏幕")) {
            int recordInteger2 = mContext.getSysProviderOpt().getRecordInteger("Set_Day_Light", 0) - 2;
            mContext.adjustBLLevel(recordInteger2 >= 0 ? recordInteger2 : 0);
            return;
        }
        if (stringExtra.startsWith("增大音量")) {
            byte mainVolval = mContext.getMainVolval();
            Log.i(str, "iVol = " + ((int) mainVolval));
            int i2 = mainVolval + 2;
            int i3 = i2 > 40 ? 40 : i2;
            EventService eventService2 = mContext;
            eventService2.sendVolState(eventService2.IsMuteOn(), i3);
            return;
        }
        String str2 = str;
        if (stringExtra.startsWith("减小音量") || stringExtra.startsWith("调小音量")) {
            int mainVolval2 = mContext.getMainVolval() - 2;
            int i4 = mainVolval2 >= 0 ? mainVolval2 : 0;
            EventService eventService3 = mContext;
            eventService3.sendVolState(eventService3.IsMuteOn(), i4);
            return;
        }
        if (stringExtra.startsWith("关闭行车记录仪")) {
            if (mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_USB_DVR_KEY, false) && EventUtils.checkActivityIsRuning(mContext, EventUtils.USB_DVR_PACKAGE_NAME)) {
                mContext.androidHome();
                return;
            }
            return;
        }
        if (stringExtra.startsWith("返回")) {
            mContext.androidHome();
            return;
        }
        if (stringExtra.startsWith("接听电话")) {
            mContext.notifyValidModeEvt(4098, 0, 23, null, null);
            return;
        }
        if (stringExtra.startsWith("挂断电话")) {
            mContext.notifyValidModeEvt(4098, 0, 22, null, null);
            return;
        }
        if (stringExtra.startsWith("打开蓝牙设置")) {
            mContext.gotoSystemSetting("android.settings.BLUETOOTH_SETTINGS");
            return;
        }
        if (stringExtra.startsWith("关闭蓝牙设置")) {
            if ("com.android.settings".equals(EventUtils.getTopPackageName(mContext))) {
                EventUtils.killProcess("com.android.settings", mContext);
                return;
            }
            return;
        }
        if (stringExtra.startsWith("上下屏切换")) {
            Log.i(str2, "strVoiceKeyWord = 上下屏切换");
            if (SystemClock.elapsedRealtime() - this.mPostSplitScreenTickCount < 2000) {
                return;
            }
            this.mPostSplitScreenTickCount = SystemClock.elapsedRealtime();
            mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SWITCH_SPLITSCREEN), UserHandle.ALL);
            return;
        }
        if (stringExtra.startsWith("打开分屏") || stringExtra.startsWith("进入分屏")) {
            if (Build.VERSION.SDK_INT <= 29) {
                mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SPLITSCREEN), UserHandle.ALL);
                return;
            } else {
                mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_LAUNCHER3_SPLITSCREEN), UserHandle.ALL);
                return;
            }
        }
        if (stringExtra.startsWith("取消分屏") || stringExtra.startsWith("关闭分屏")) {
            if (Build.VERSION.SDK_INT <= 29) {
                Intent intent3 = new Intent(EventUtils.ACTION_DISMISS_SPLITSCREEN);
                intent3.putExtra("mode", true);
                mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                return;
            }
            mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_LAUNCHER3_EXIT_SPLITSCREEN), UserHandle.ALL);
        }
    }
}
