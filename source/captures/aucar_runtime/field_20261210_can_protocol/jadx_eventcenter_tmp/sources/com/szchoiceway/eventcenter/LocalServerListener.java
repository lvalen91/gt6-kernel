package com.szchoiceway.eventcenter;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LocalServerListener {
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.LocalServerListener.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = message.getData().getString("DATA");
            if (string == null) {
            }
            String[] paramArray = SocketUtils.getParamArray(SocketUtils.ONCLICK_EVENT, string);
            String str = paramArray[0];
            Log.d("LocalServerListener", "sendMessageToServer " + message);
            Log.d("LocalServerListener", "keyName " + str);
            Log.d("LocalServerListener", "mService " + LocalServerListener.this.mService);
            boolean zEquals = paramArray[1].equals("true");
            str.hashCode();
            switch (str) {
                case "OpenScreen":
                    LocalServerListener.this.mService.openBlackStandbyScreen();
                    break;
                case "btnPlayNext":
                    LocalServerListener.this.mService.preProcessKeyEvt(2);
                    break;
                case "btnPlayPrev":
                    LocalServerListener.this.mService.preProcessKeyEvt(3);
                    break;
                case "btn360CAM":
                    LocalServerListener.this.mService.processBtn360Cam();
                    break;
                case "chkLightLevel":
                    LocalServerListener.this.mService.updateLightLevel();
                    break;
                case "liVol":
                    LocalServerListener.this.mService.showVolBar();
                    break;
                case "btnExit":
                    LocalServerListener.this.mService.androidReturn();
                    break;
                case "btnHome":
                    LocalServerListener.this.mService.androidHome();
                    break;
                case "btnHangup":
                    LocalServerListener.this.mService.preProcessKeyEvt(22);
                    break;
                case "btnListen":
                    LocalServerListener.this.mService.preProcessKeyEvt(23);
                    break;
                case "BtnBlackScreen":
                    if (LocalServerListener.this.mService.getcustomerType() != 13 || (LocalServerListener.this.mService.getCanCarType() != 178 && LocalServerListener.this.mService.getCanCarType() != 179)) {
                        LocalServerListener.this.mService.setSysBlackScreenState(true);
                        LocalServerListener.this.mService.updateBLLevel();
                        break;
                    } else {
                        Intent intent = new Intent();
                        intent.addCategory("android.intent.category.LAUNCHER");
                        intent.setComponent(new ComponentName("com.szchoiceway.instrumentpanelanimaition", "com.szchoiceway.instrumentpanelanimaition.MainActivity"));
                        intent.setFlags(270532608);
                        if (LocalServerListener.this.mService.getPackageManager().resolveActivity(intent, 0) != null) {
                            Intent intent2 = new Intent("com.szchoiceway.instrumentpanelanimaition.InstrumentPannelAnimService");
                            intent2.setPackage("com.szchoiceway.instrumentpanelanimaition");
                            LocalServerListener.this.mService.startService(intent2);
                        } else {
                            LocalServerListener.this.mService.setSysBlackScreenState(true ^ LocalServerListener.this.mService.getSysBlackScreenState());
                            LocalServerListener.this.mService.updateBLLevel();
                        }
                        break;
                    }
                    break;
                case "btnVolAdd":
                    LocalServerListener.this.mService.sendSystemKey(0);
                    break;
                case "btnVolSub":
                    LocalServerListener.this.mService.sendSystemKey(1);
                    break;
                case "chkBLLevel":
                    LocalServerListener.this.mService.ProccessDIMKey();
                    LocalServerListener.this.mService.updateBLLevel();
                    break;
                case "btnStartStop":
                    LocalServerListener.this.mService.sendStartStopKey();
                    break;
                case "ChkMuteIcon":
                    if (LocalServerListener.this.mService.getcustomerType() != 53 || !LocalServerListener.this.mService.getSysBlackScreenState()) {
                        LocalServerListener.this.mService.sendSystemKey(12);
                        break;
                    } else {
                        LocalServerListener.this.mService.setSysBlackScreenState(false);
                        break;
                    }
                    break;
                case "btnPlayPause":
                    LocalServerListener.this.mService.preProcessKeyEvt(6);
                    break;
                case "btnEject":
                    LocalServerListener.this.mService.sendSystemKey(zEquals ? 16 : 15);
                    break;
                case "btnPower":
                    LocalServerListener.this.mService.onPowerClicked(zEquals);
                    break;
            }
        }
    };
    private EventService mService;

    private void onViewClick(String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        Bundle bundle = new Bundle();
        bundle.putString("DATA", str);
        messageObtainMessage.setData(bundle);
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void onDataReceive(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str.startsWith(SocketUtils.ONCLICK_EVENT)) {
            onViewClick(str);
        } else if (str.startsWith(SocketUtils.MSG_REFRESH_ALL_SIGNAL_VIEWS)) {
            this.mService.refreshSignalCluster();
        } else if (str.startsWith(SocketUtils.MSG_ADJUST_BACKLIGHT)) {
            this.mService.adjustBLLevel(Integer.parseInt(str.split(":")[1]));
        }
    }

    public void setEventCenter(EventService eventService) {
        this.mService = eventService;
    }
}
