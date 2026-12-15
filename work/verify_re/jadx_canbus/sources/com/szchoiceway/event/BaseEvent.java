package com.szchoiceway.event;

/* JADX INFO: loaded from: classes.dex */
public class BaseEvent {
    public static final String CANBUS_QUICT_STATE_SAVE = "CANBUS_QUICT_STATE_SAVE";
    private String action;
    private Object dataEvent;

    public BaseEvent(String action, Object dataEvent) {
        this.action = action;
        this.dataEvent = dataEvent;
    }

    public BaseEvent(String action) {
        this.action = action;
    }

    public String getAction() {
        return this.action;
    }

    public Object getDataEvent() {
        return this.dataEvent;
    }
}
