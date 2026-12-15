package com.szchoiceway.eventbus;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class MessageSerialReadWrap {
    public final ByteBuffer mBufArray;

    public static MessageSerialReadWrap getInstance(ByteBuffer byteBuffer) {
        return new MessageSerialReadWrap(byteBuffer);
    }

    private MessageSerialReadWrap(ByteBuffer byteBuffer) {
        this.mBufArray = byteBuffer;
    }
}
