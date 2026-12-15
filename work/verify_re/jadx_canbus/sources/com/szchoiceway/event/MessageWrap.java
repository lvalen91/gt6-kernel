package com.szchoiceway.event;

/* JADX INFO: loaded from: classes.dex */
public class MessageWrap {
    public final byte[] bydata;
    public final String message;

    public static MessageWrap getInstance(String message) {
        return new MessageWrap(message, null);
    }

    public static MessageWrap getInstance(String message, byte[] bydata) {
        return new MessageWrap(message, bydata);
    }

    private MessageWrap(String message, byte[] bydata) {
        this.message = message;
        this.bydata = bydata;
    }
}
