package com.szchoiceway.eventcenter.manager;

import android.os.SystemProperties;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.model.SysBaseBandModel;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class UcloudLinkManage {
    private static final String TAG = "UcloudLinkManage";
    private static UcloudLinkManage instance;
    private EventService mContext;
    private SysProviderOpt mProvider;

    public static UcloudLinkManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (UcloudLinkManage.class) {
                if (instance == null) {
                    instance = new UcloudLinkManage(eventService);
                }
            }
        }
        return instance;
    }

    public UcloudLinkManage(EventService eventService) {
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
    }

    public void setDisableUcloudLinkApk() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.UcloudLinkManage.1
            @Override // java.lang.Runnable
            public void run() {
                if (SysBaseBandModel.getUcloudLink()) {
                    int recordInteger = UcloudLinkManage.this.mProvider.getRecordInteger(SysProviderOpt.SYS_UCLOUD_LINK_KEY, 1);
                    Log.i(UcloudLinkManage.TAG, "setDisableUcloudLinkApk iUcloudLink: " + recordInteger);
                    if (recordInteger == 1) {
                        int i = SystemProperties.getInt("persist.sys.start.ucloudlink.cloud.sim", 0);
                        Log.i(UcloudLinkManage.TAG, "setDisableUcloudLinkApk iCloudSimFlag: " + i);
                        if (i == 0) {
                            SystemProperties.set("persist.sys.start.ucloudlink.cloud.sim", "1");
                            SystemProperties.set("persist.sys.glocalme.netmode", recordInteger == 1 ? "1" : "2");
                        }
                        UcloudLinkManage.this.runCmd("pm enable com.ucloudlink.uservice");
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        UcloudLinkManage.this.runCmd("pm enable com.ucloudlink.cloudsim");
                        Log.i(UcloudLinkManage.TAG, "setDisableUcloudLinkApk UcloudLinkStatus: " + SystemProperties.get("persist.sys.glocalme.netmode"));
                        return;
                    }
                    SystemProperties.set("persist.sys.glocalme.netmode", recordInteger == 1 ? "1" : "2");
                    SystemProperties.set("persist.sys.start.ucloudlink.cloud.sim", "0");
                    UcloudLinkManage.this.runCmd("pm disable com.ucloudlink.uservice");
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    UcloudLinkManage.this.runCmd("pm disable com.ucloudlink.cloudsim");
                    return;
                }
                SystemProperties.set("persist.sys.glocalme.netmode", "2");
                SystemProperties.set("persist.sys.start.ucloudlink.cloud.sim", "0");
                UcloudLinkManage.this.runCmd("pm disable com.ucloudlink.uservice");
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                UcloudLinkManage.this.runCmd("pm disable com.ucloudlink.cloudsim");
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runCmd(String str) {
        Log.i(TAG, "runCmd cmds: " + str);
        try {
            Runtime.getRuntime().exec(str);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
