package com.szchoiceway.eventcenter.manager;

import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class McuEncodeManage {
    private static final String TAG = "McuEncodeManage";
    private static McuEncodeManage instance;
    private EventService mContext;

    public static McuEncodeManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (McuEncodeManage.class) {
                if (instance == null) {
                    instance = new McuEncodeManage(eventService);
                }
            }
        }
        return instance;
    }

    public McuEncodeManage(EventService eventService) {
        this.mContext = eventService;
    }

    public void setEncode1FunCtion(int i) {
        EventService eventService = this.mContext;
        if (eventService == null) {
            return;
        }
        int recordInteger = eventService.getSysProviderOpt().getRecordInteger(SysProviderOpt.SET_MCU_ENCODE1_FUNCTION_KEY, 0);
        Log.i(TAG, "setEncode1FunCtion iEncode1: " + recordInteger + ", iKey: " + i);
        if (recordInteger == 1) {
            if (i == 160) {
                this.mContext.ProcessCanKey(2);
                return;
            } else {
                if (i != 161) {
                    return;
                }
                this.mContext.ProcessCanKey(3);
                return;
            }
        }
        if (i == 160) {
            this.mContext.sendSystemKey(0);
        } else {
            if (i != 161) {
                return;
            }
            this.mContext.sendSystemKey(1);
        }
    }

    public void setEncode2FunCtion(int i) {
        EventService eventService = this.mContext;
        if (eventService == null) {
            return;
        }
        int recordInteger = eventService.getSysProviderOpt().getRecordInteger(SysProviderOpt.SET_MCU_ENCODE2_FUNCTION_KEY, 1);
        Log.i(TAG, "setEncode2FunCtion iEncode2: " + recordInteger + ", iKey: " + i);
        if (recordInteger == 1) {
            if (i == 162) {
                this.mContext.ProcessCanKey(2);
                return;
            } else {
                if (i != 163) {
                    return;
                }
                this.mContext.ProcessCanKey(3);
                return;
            }
        }
        if (i == 162) {
            this.mContext.sendSystemKey(0);
        } else {
            if (i != 163) {
                return;
            }
            this.mContext.sendSystemKey(1);
        }
    }
}
